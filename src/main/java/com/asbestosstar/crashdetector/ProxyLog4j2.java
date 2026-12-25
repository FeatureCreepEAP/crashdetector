package com.asbestosstar.crashdetector;

import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.function.Supplier;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.LoggerConfig;

/**
 * Integra Log4j2 con el flujo de captura de ProxySysOutSysErr sin tocar
 * System.out/System.err directamente.
 *
 * IMPORTANTE: llamar a ProxyLog4j2.init() siempre después de
 * ProxySysOutSysErr.init().
 */
public final class ProxyLog4j2 {

	private static final String NOMBRE_APPENDER = "CrashDetectorFileAppender";
	private static final String PATRON_LOG = "[%d{HH:mm:ss}] [%t/%level]: %msg%n";

	private static boolean iniciado;

	private ProxyLog4j2() {
	}

	public static synchronized void init() {
		if (iniciado) {
			return;
		}
		try {
			// Resolver el contexto desde el cargador del juego, no desde el hilo vigilante.
			LoggerContext contexto = (LoggerContext) LogManager.getContext(false);
			Recuperacion recuperacion = new Recuperacion(contexto, () -> ProxySysOutSysErr.flujoSincronizadoSeguro);
			VigilanteDeCaptura.registrar(recuperacion::revisar);
			iniciado = true;
			recuperacion.revisar();
		} catch (RuntimeException | LinkageError fallo) {
			System.err.println("[ProxyLog4j2] Falló inicialización: " + fallo);
		}
	}

	static final class Recuperacion {
		private final LoggerContext contexto;
		private final Supplier<OutputStream> obtenerDestino;
		private Configuration configuracionInstalada;
		private Appender appenderInstalado;

		Recuperacion(LoggerContext contexto, Supplier<OutputStream> obtenerDestino) {
			this.contexto = contexto;
			this.obtenerDestino = obtenerDestino;
		}

		synchronized void revisar() {
			if (!contexto.isStarted()) {
				return;
			}
			OutputStream destino = obtenerDestino.get();
			Configuration configuracion = contexto.getConfiguration();
			if (destino == null || configuracion == null) {
				return;
			}
			LoggerConfig raiz = configuracion.getLoggerConfig(LogManager.ROOT_LOGGER_NAME);
			if (raiz == null) {
				return;
			}
			if (hayAppenderQueConservar(raiz)) {
				return;
			}

			Appender nuevo = appenderInstalado;
			if (nuevo == null || configuracion != configuracionInstalada || !nuevo.isStarted()) {
				Layout<?> formato = crearPatternLayoutCompatible(configuracion, PATRON_LOG);
				if (formato == null) {
					return;
				}
				nuevo = new AppenderFlujoCompatible(NOMBRE_APPENDER, formato, null, false, destino, true);
			}
			if (contexto.getConfiguration() != configuracion || !contexto.isStarted() || hayAppenderQueConservar(raiz)) {
				return;
			}
			// Si solo lo quitaron de la raíz, reutilizar el capturador que sigue activo.
			if (!nuevo.isStarted()) {
				nuevo.start();
			}
			// Desasociar únicamente nuestro appender detenido.
			if (appenderInstalado != null && raiz.getAppenders().get(NOMBRE_APPENDER) == appenderInstalado) {
				raiz.removeAppender(NOMBRE_APPENDER);
			}
			raiz.addAppender(nuevo, Level.ALL, null);
			contexto.updateLoggers();
			configuracionInstalada = configuracion;
			appenderInstalado = nuevo;
		}

		private boolean hayAppenderQueConservar(LoggerConfig raiz) {
			Appender presente = raiz.getAppenders().get(NOMBRE_APPENDER);
			return presente != null && (presente != appenderInstalado || presente.isStarted());
		}
	}

	/**
	 * Crea un PatternLayout compatible probando varias APIs conocidas.
	 */
	@SuppressWarnings("unchecked")
	private static Layout<?> crearPatternLayoutCompatible(Configuration configuracion, String patron) {
		try {
			Class<?> clasePatternLayout = Class.forName("org.apache.logging.log4j.core.layout.PatternLayout");

			// Variante moderna con constructor
			try {
				Method crearConstructor = clasePatternLayout.getMethod("newBuilder");
				Object constructor = crearConstructor.invoke(null);

				Method asignarConfiguracion = constructor.getClass().getMethod("withConfiguration", Configuration.class);
				Method asignarPatron = constructor.getClass().getMethod("withPattern", String.class);
				Method construir = constructor.getClass().getMethod("build");

				asignarConfiguracion.invoke(constructor, configuracion);
				asignarPatron.invoke(constructor, patron);

				Object formato = construir.invoke(constructor);
				if (formato instanceof Layout) {
					return (Layout<?>) formato;
				}
			} catch (Throwable ignorado) {
			}

			// Variante vieja: createLayout(String, Configuration, RegexReplacement, String,
			// String)
			try {
				Class<?> claseReemplazo = Class
						.forName("org.apache.logging.log4j.core.pattern.RegexReplacement");
				Method crearFormato = clasePatternLayout.getMethod("createLayout", String.class, Configuration.class,
						claseReemplazo, String.class, String.class);
				Object formato = crearFormato.invoke(null, patron, configuracion, null, null, null);
				if (formato instanceof Layout) {
					return (Layout<?>) formato;
				}
			} catch (Throwable ignorado) {
			}

			// Variante larga: createLayout(... 9 parámetros ...)
			try {
				Class<?> claseSelectorDePatron = Class.forName("org.apache.logging.log4j.core.layout.PatternSelector");
				Class<?> claseReemplazo = Class
						.forName("org.apache.logging.log4j.core.pattern.RegexReplacement");
				Class<?> claseCodificacion = Class.forName("java.nio.charset.Charset");

				Method crearFormato = clasePatternLayout.getMethod("createLayout", String.class, claseSelectorDePatron,
						Configuration.class, claseReemplazo, claseCodificacion, boolean.class, boolean.class,
						String.class, String.class);

				Object formato = crearFormato.invoke(null, patron, null, configuracion, null, null, Boolean.TRUE,
						Boolean.FALSE, null, null);

				if (formato instanceof Layout) {
					return (Layout<?>) formato;
				}
			} catch (Throwable ignorado) {
			}

			// Último recurso
			try {
				Method crearFormatoPredeterminado = clasePatternLayout.getMethod("createDefaultLayout");
				Object formato = crearFormatoPredeterminado.invoke(null);
				if (formato instanceof Layout) {
					return (Layout<?>) formato;
				}
			} catch (Throwable ignorado) {
			}

		} catch (Throwable t) {
			System.err.println("[ProxyLog4j2] Error creando PatternLayout compatible: " + t);
		}

		return null;
	}
}