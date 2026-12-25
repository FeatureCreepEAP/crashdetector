package com.asbestosstar.crashdetector;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.DefaultConfiguration;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.core.layout.PatternLayout;
import org.junit.jupiter.api.Test;

class PruebaRecuperacionDeCaptura {

	private static final String NOMBRE_CAPTURA = "CrashDetectorFileAppender";

	@Test
	void conservaLosFlujosSinRegistroYEnviaSoloLoQueReenvian() throws Exception {
		String ejecutable = System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java";
		File java = new File(new File(System.getProperty("java.home"), "bin"), ejecutable);
		Process proceso = new ProcessBuilder(java.getPath(), "-cp", System.getProperty("java.class.path"),
				PruebaRecuperacionDeCaptura.class.getName()).inheritIO().start();
		try {
			assertTrue(proceso.waitFor(20, TimeUnit.SECONDS), "La JVM de prueba no terminó");
			assertEquals(0, proceso.exitValue());
		} finally {
			proceso.destroyForcibly();
		}
	}

	// Ejecutado en una JVM separada para no cambiar los flujos de las demás pruebas.
	public static void main(String[] argumentos) throws Exception {
		PrintStream diagnostico = System.err;
		try {
			probarFlujos();
		} catch (Throwable fallo) {
			fallo.printStackTrace(diagnostico);
			System.exit(1);
		}
	}

	private static void probarFlujos() throws Exception {
		CountDownLatch recibido = new CountDownLatch(1);
		ByteArrayOutputStream captura = new ByteArrayOutputStream() {
			@Override
			public synchronized void write(byte[] datos, int inicio, int longitud) {
				super.write(datos, inicio, longitud);
				if ("fin_de_prueba\n".equals(new String(datos, inicio, longitud, StandardCharsets.UTF_8))) {
					recibido.countDown();
				}
			}
		};
		ByteArrayOutputStream consola = new ByteArrayOutputStream();
		System.setOut(new PrintStream(consola));
		System.setErr(new PrintStream(consola));
		MonitorDePID.flujoHaciaMonitor = captura;
		ProxySysOutSysErr.init();
		PrintStream salidaCapturada = System.out;
		PrintStream errorCapturado = System.err;
		PrintStream salidaDelMod = new FlujoDelMod(salidaCapturada, "salida");
		PrintStream errorDelMod = new FlujoDelMod(errorCapturado, "error");
		System.setOut(salidaDelMod);
		System.setErr(errorDelMod);
		ProxySysOutSysErr.init();
		assertSame(salidaDelMod, System.out);
		assertSame(errorDelMod, System.err);
		System.out.println("mensaje");
		System.err.println("mensaje");
		System.err.println("filtrado");

		ByteArrayOutputStream salidaSeparada = new ByteArrayOutputStream();
		ByteArrayOutputStream errorSeparado = new ByteArrayOutputStream();
		PrintStream sustitutoSalida = new PrintStream(salidaSeparada);
		PrintStream sustitutoError = new PrintStream(errorSeparado);
		System.setOut(sustitutoSalida);
		System.setErr(sustitutoError);
		ProxySysOutSysErr.init();
		assertSame(sustitutoSalida, System.out);
		assertSame(sustitutoError, System.err);
		System.out.println("solo_salida_del_mod");
		System.err.println("solo_error_del_mod");
		salidaCapturada.println("fin_de_prueba");
		assertTrue(recibido.await(5, TimeUnit.SECONDS), "No llegó la última línea al destino en vivo");
		assertEquals("solo_salida_del_mod" + System.lineSeparator(), salidaSeparada.toString());
		assertEquals("solo_error_del_mod" + System.lineSeparator(), errorSeparado.toString());
		assertTrue(consola.toString().contains("salida: mensaje"));
		assertTrue(consola.toString().contains("error: mensaje"));
		List<String> lineas = Arrays.asList(captura.toString("UTF-8").split("\n"));
		assertEquals(1, Collections.frequency(lineas, "salida: mensaje"));
		assertEquals(1, Collections.frequency(lineas, "error: mensaje"));
		assertEquals(0, Collections.frequency(lineas, "error: filtrado"));
		assertEquals(0, Collections.frequency(lineas, "solo_salida_del_mod"));
		assertEquals(0, Collections.frequency(lineas, "solo_error_del_mod"));
	}

	private static final class FlujoDelMod extends PrintStream {
		private final String prefijo;

		FlujoDelMod(PrintStream delegado, String prefijo) {
			super(delegado);
			this.prefijo = prefijo;
		}

		@Override
		public void println(String texto) {
			if (!"filtrado".equals(texto)) {
				super.println(prefijo + ": " + texto);
			}
		}
	}

	@Test
	void recuperaElAppenderQuitadoYRespetaElSustitutoActivo() {
		try (LoggerContext contexto = new LoggerContext("prueba_de_captura")) {
			contexto.start(new DefaultConfiguration());
			ByteArrayOutputStream captura = new ByteArrayOutputStream();
			ProxyLog4j2.Recuperacion recuperacion = new ProxyLog4j2.Recuperacion(contexto, () -> captura);
			LoggerConfig raiz = contexto.getConfiguration().getRootLogger();
			Appender existente = raiz.getAppenders().values().iterator().next();
			recuperacion.revisar();
			Appender original = raiz.getAppenders().get(NOMBRE_CAPTURA);
			raiz.removeAppender(NOMBRE_CAPTURA);
			recuperacion.revisar();
			assertSame(original, raiz.getAppenders().get(NOMBRE_CAPTURA));

			ByteArrayOutputStream capturaSustituta = new ByteArrayOutputStream();
			Appender sustituto = new AppenderFlujoCompatible(NOMBRE_CAPTURA, PatternLayout.createDefaultLayout(),
					null, false, capturaSustituta, false);
			sustituto.start();
			try {
				raiz.removeAppender(NOMBRE_CAPTURA);
				raiz.addAppender(sustituto, null, null);
				recuperacion.revisar();
				recuperacion.revisar();
				assertSame(sustituto, raiz.getAppenders().get(NOMBRE_CAPTURA));
				assertSame(existente, raiz.getAppenders().get(existente.getName()));
				assertTrue(sustituto.isStarted());
				contexto.getLogger("prueba").error("captura del sustituto");
				assertTrue(capturaSustituta.toString().contains("captura del sustituto"));
				assertEquals(0, captura.size());
				sustituto.stop();
				recuperacion.revisar();
				assertSame(sustituto, raiz.getAppenders().get(NOMBRE_CAPTURA));
				assertFalse(sustituto.isStarted());
			} finally {
				sustituto.stop();
			}
		}
	}

	@Test
	void recuperaUnAppenderDetenidoSinQuitarDeLaRaiz() {
		try (LoggerContext contexto = new LoggerContext("prueba_de_appender_detenido")) {
			contexto.start(new DefaultConfiguration());
			ByteArrayOutputStream captura = new ByteArrayOutputStream();
			ProxyLog4j2.Recuperacion recuperacion = new ProxyLog4j2.Recuperacion(contexto, () -> captura);
			LoggerConfig raiz = contexto.getConfiguration().getRootLogger();
			recuperacion.revisar();
			Appender detenido = raiz.getAppenders().get(NOMBRE_CAPTURA);
			detenido.stop();
			recuperacion.revisar();
			Appender activo = raiz.getAppenders().get(NOMBRE_CAPTURA);
			assertNotSame(detenido, activo);
			assertTrue(activo.isStarted());
			contexto.getLogger("prueba").error("captura tras detener el appender");
			assertTrue(captura.toString().contains("captura tras detener el appender"));
		}
	}

	@Test
	void recuperaLaCapturaTrasReconfigurarLog4j2() {
		try (LoggerContext contexto = new LoggerContext("prueba_de_reconfiguracion")) {
			contexto.start(new DefaultConfiguration());
			ByteArrayOutputStream captura = new ByteArrayOutputStream();
			ProxyLog4j2.Recuperacion recuperacion = new ProxyLog4j2.Recuperacion(contexto, () -> captura);
			recuperacion.revisar();
			Appender anterior = contexto.getConfiguration().getRootLogger().getAppenders().get(NOMBRE_CAPTURA);
			DefaultConfiguration nuevaConfiguracion = new DefaultConfiguration();
			contexto.setConfiguration(nuevaConfiguracion);
			recuperacion.revisar();
			Appender nuevo = nuevaConfiguracion.getRootLogger().getAppenders().get(NOMBRE_CAPTURA);
			assertNotSame(anterior, nuevo);
			assertTrue(nuevo.isStarted());
			contexto.getLogger("prueba").error("captura tras reconfigurar");
			assertTrue(captura.toString().contains("captura tras reconfigurar"));
		}
	}
}
