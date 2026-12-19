package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModMeddle;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModSnapLoader;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.idioma.Espanol;

/** Pruebas de los errores de carga reportados por Meddle y SnapLoader. */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModMeddle",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModSnapLoader" },
		nota = "Cubre fallos de dependencias, clases de tweak y falsos positivos de Meddle y SnapLoader")
class PruebaMeddleSnapLoader {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void dependenciaMeddleMuestraModYDependencias() throws Exception {
		ErrorCargaModMeddle verificacion = new ErrorCargaModMeddle();
		String linea = "[Meddle] examplemod is missing the following dependencies: baseapi, common";
		verificar(verificacion, linea);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("examplemod"));
		assertTrue(verificacion.mensaje().contains("baseapi, common"));
	}

	@Test
	void meddleDetectaCargaEInicializacionFallidaDeTweak() throws Exception {
		String[] lineas = {
			"[Meddle] Couldn't load tweak class example.missing.Tweak",
			"[Meddle] Couldn't initialize TweakClass class example.broken.Tweak"
		};
		String[] clases = { "example.missing.Tweak", "example.broken.Tweak" };

		for (int i = 0; i < lineas.length; i++) {
			ErrorCargaModMeddle verificacion = new ErrorCargaModMeddle();
			verificar(verificacion, lineas[i]);
			assertTrue(verificacion.activado());
			assertTrue(verificacion.mensaje().contains(clases[i]));
		}
	}

	@Test
	void meddleDetectaFalloDeTransformadorSinAtribuirElLiteralNull() throws Exception {
		ErrorCargaModMeddle verificacion = new ErrorCargaModMeddle();
		verificar(verificacion, "[Meddle] Couldn't load transformer class null");

		assertTrue(verificacion.activado());
		assertFalse(verificacion.mensaje().contains("<code>null</code>"));
	}

	@Test
	void meddleIgnoraErroresSinContextoDeMeddle() throws Exception {
		ErrorCargaModMeddle verificacion = new ErrorCargaModMeddle();
		verificar(verificacion, "[OtherLoader] Couldn't load tweak class example.Broken");
		assertFalse(verificacion.activado());
	}

	@Test
	void snapLoaderDependenciaMuestraModYDependencias() throws Exception {
		ErrorCargaModSnapLoader verificacion = new ErrorCargaModSnapLoader();
		String linea = "[SnapLoader] [ERROR]: examplemod is missing the following dependencies: baseapi";
		verificar(verificacion, linea);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("examplemod"));
		assertTrue(verificacion.mensaje().contains("baseapi"));
	}

	@Test
	void snapLoaderDetectaCargaEInicializacionFallidaDeTweak() throws Exception {
		String[] lineas = {
			"[SnapLoader] [ERROR]: Couldn't load tweak class example.missing.SnapTweak",
			"[SnapLoader] [ERROR]: Couldn't initialize TweakClass class example.broken.SnapTweak"
		};
		String[] clases = { "example.missing.SnapTweak", "example.broken.SnapTweak" };

		for (int i = 0; i < lineas.length; i++) {
			ErrorCargaModSnapLoader verificacion = new ErrorCargaModSnapLoader();
			verificar(verificacion, lineas[i]);
			assertTrue(verificacion.activado());
			assertTrue(verificacion.mensaje().contains(clases[i]));
		}
	}

	@Test
	void snapLoaderIgnoraErroresDeOtrosCargadoresYMensajesInformativos() throws Exception {
		ErrorCargaModSnapLoader verificacion = new ErrorCargaModSnapLoader();
		verificar(verificacion, "[Meddle] Couldn't load tweak class example.Broken");
		verificar(verificacion, "[SnapLoader]: Initializing tweaks");
		assertFalse(verificacion.activado());
	}

	@Test
	void ambasVerificacionesEnlazanDocumentacionBilingue() {
		ErrorCargaModMeddle meddle = new ErrorCargaModMeddle();
		ErrorCargaModSnapLoader snapLoader = new ErrorCargaModSnapLoader();

		assertEquals("minecraft/ErrorCargaModMeddle.md", meddle.docs().DOCS.get("es"));
		assertEquals("minecraft/MeddleModLoadingError.md", meddle.docs().DOCS.get("en"));
		assertEquals("minecraft/ErrorCargaModSnapLoader.md", snapLoader.docs().DOCS.get("es"));
		assertEquals("minecraft/SnapLoaderModLoadingError.md", snapLoader.docs().DOCS.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/ErrorCargaModMeddle.md"));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/MeddleModLoadingError.md"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/ErrorCargaModSnapLoader.md"));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/SnapLoaderModLoadingError.md"));
	}

	private void verificar(Verificaciones verificacion, String linea) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);
	}
}