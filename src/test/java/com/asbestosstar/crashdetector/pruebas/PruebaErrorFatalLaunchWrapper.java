package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorFatalLaunchWrapper;
import com.asbestosstar.crashdetector.idioma.Espanol;

/** Pruebas de fallos fatales del arranque de LaunchWrapper. */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorFatalLaunchWrapper" },
		nota = "Cubre el fallo de lanzamiento, trazas fatales y la incompatibilidad de classloader")
class PruebaErrorFatalLaunchWrapper {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElFalloFatalDeLanzamiento() throws Exception {
		ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
		verificar(verificacion, "[main/ERROR] [LaunchWrapper]: Unable to launch");

		assertTrue(verificacion.activado());
		assertEquals(Criticalidad.ERROR, verificacion.nivel_de_criticalidad());
		assertTrue(verificacion.nombre().contains("LaunchWrapper"));
	}

	@Test
	void ignoraExcepcionesGenericasAunqueLaTrazaIncluyaLaunchWrapper() throws Exception {
		ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
		Consola consola = ConsolaPrueba.crearConLineas(new String[] {
			"Exception in thread \"main\" java.lang.ExceptionInInitializerError",
			"\tat net.minecraft.launchwrapper.Launch.launch(Launch.java:115)"
		});
		verificacion.verificarPorLinea(consola, "Exception in thread \"main\" java.lang.ExceptionInInitializerError", 1);
		verificacion.verificarPorLinea(consola,
				"\tat net.minecraft.launchwrapper.Launch.launch(Launch.java:115)", 2);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaLaCausaModCuandoApareceDespuesDelMarcadorFatal() throws Exception {
		ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
		String[] lineas = {
			"[main/ERROR] [LaunchWrapper]: Unable to launch",
			"java.lang.reflect.InvocationTargetException",
			"Caused by: com.example.BrokenModException: initialization failed"
		};
		Consola consola = ConsolaPrueba.crearConLineas(lineas);

		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("com.example.BrokenModException"));
	}

	@Test
	void ignoraLaIncompatibilidadDeClassloaderCuandoSoloApareceEnLaTraza() throws Exception {
		ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
		Consola consola = ConsolaPrueba.crearConLineas(new String[] {
			"Exception in thread \"main\" java.lang.ClassCastException: jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to java.net.URLClassLoader",
			"\tat net.minecraft.launchwrapper.Launch.<init>(Launch.java:34)"
		});
		verificacion.verificarPorLinea(consola,
				"Exception in thread \"main\" java.lang.ClassCastException: jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to java.net.URLClassLoader",
				1);
		verificacion.verificarPorLinea(consola,
				"\tat net.minecraft.launchwrapper.Launch.<init>(Launch.java:34)", 2);

		assertFalse(verificacion.activado());
	}

	@Test
	void ignoraErroresDeOtrosLanzadoresYMensajesNoFatales() throws Exception {
		String[] lineas = {
			"[main/ERROR] [OtherLoader]: Unable to launch",
			"[main/INFO] [LaunchWrapper]: Unable to launch was mentioned in a status message",
			"[main/ERROR] [LaunchWrapper]: A critical problem occurred registering the ASM transformer class example.Transformer",
			"[main/INFO] [LaunchWrapper]: Loading tweak class name example.Tweak"
		};

		for (String linea : lineas) {
			ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
			verificar(verificacion, linea);
			assertFalse(verificacion.activado(), linea);
		}
	}

	@Test
	void ignoraMarcosDeLaunchWrapperSinUnaExcepcionFatalDelHiloPrincipal() throws Exception {
		String[][] casos = {
				{ "\tat net.minecraft.launchwrapper.Launch.launch(Launch.java:115)" },
				{ "java.lang.IllegalStateException: unrelated",
						"\tat net.minecraft.launchwrapper.Launch.launch(Launch.java:115)" },
				{ "[main/ERROR] [LaunchWrapper]: java.lang.ClassCastException: AppClassLoader cannot be cast to URLClassLoader",
						"\tat net.minecraft.launchwrapper.Launch.<init>(Launch.java:34)" }
		};

		for (String[] lineas : casos) {
			ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
			Consola consola = ConsolaPrueba.crearConLineas(lineas);
			for (int i = 0; i < lineas.length; i++) {
				verificacion.verificarPorLinea(consola, lineas[i], i + 1);
			}
			assertFalse(verificacion.activado(), String.join(" ", lineas));
		}
	}

	@Test
	void documentacionBilingueEstaEnlazada() {
		ErrorFatalLaunchWrapper verificacion = new ErrorFatalLaunchWrapper();
		assertEquals("minecraft/ErrorFatalLaunchWrapper.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/LaunchWrapperFatalError.md", verificacion.docs().DOCS.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/ErrorFatalLaunchWrapper.md"));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/LaunchWrapperFatalError.md"));
	}

	private void verificar(Verificaciones verificacion, String linea) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);
	}
}