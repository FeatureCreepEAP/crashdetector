package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalNeoForge;
import com.asbestosstar.crashdetector.idioma.Espanol;

/** Pruebas de los informes fatales de carga de NeoForge. */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalNeoForge" },
		nota = "Cubre fallos fatales de NeoForge, extracción de mods y documentación")
class PruebaErrorCargaFatalNeoForge {

	@BeforeEach
	void prepararIdioma() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaInformeFatalYExtraeLosModsIndicados() throws Exception {
		ErrorCargaFatalNeoForge verificacion = verificar("-- Mod loading issue for: broken_mod --",
				"Failure message: invalid metadata",
				"-- Mod loading issue for: another-mod --", "-- Mod loading issue for: broken_mod --");

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("broken_mod"), verificacion.mensaje());
		assertTrue(verificacion.mensaje().contains("another-mod"), verificacion.mensaje());
	}

	@Test
	void ignoraResumenesDeCargaSinElErrorEspecificoDelMod() throws Exception {
		ErrorCargaFatalNeoForge verificacion = verificar("Mod loading failures have occurred; consult the issue messages",
				"net.neoforged.fml.ModLoadingException: Mod loading has failed");

		assertFalse(verificacion.activado());
	}

	@Test
	void ignoraAdvertenciasDeCargaSinMarcadoresFatales() throws Exception {
		ErrorCargaFatalNeoForge verificacion = verificar("Mods loaded with 2 warning(s)",
				"A mod loading issue was reported for an optional feature",
				"net.neoforged.fml.ModLoadingException: exception shown in a handled diagnostic");

		assertFalse(verificacion.activado());
	}

	@Test
	void incluyeDocumentacionBilingue() {
		Map<String, String> docs = new ErrorCargaFatalNeoForge().docs().DOCS;
		assertNotNull(docs.get("es"));
		assertNotNull(docs.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/" + docs.get("es")));
		assertNotNull(getClass().getResource("/docs/ingles/" + docs.get("en")));
	}

	private ErrorCargaFatalNeoForge verificar(String... lineas) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(lineas);
		ErrorCargaFatalNeoForge verificacion = new ErrorCargaFatalNeoForge();
		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}
		return verificacion;
	}
}