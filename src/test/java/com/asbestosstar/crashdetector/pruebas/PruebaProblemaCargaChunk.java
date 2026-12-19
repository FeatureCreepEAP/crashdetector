package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaCargaChunk;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaCargaChunk" },
		nota = "Cubre fallos genéricos de generación y carga de chunks")
class PruebaProblemaCargaChunk {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaLaCausaDeChunkNoDisponibleDuranteGeneracion() throws IOException {
		String linea = "Caused by: java.lang.IllegalStateException: Requested chunk unavailable during world generation";
		Consola consola = ConsolaPrueba.crearConLineas(linea);
		ProblemaCargaChunk verificacion = new ProblemaCargaChunk();

		verificacion.verificarPorLinea(consola, linea, 0);

		assertTrue(verificacion.activado());
	}

	@Test
	void conservaLaDeteccionDelEnvoltorioDeGeneracion() throws IOException {
		String linea = "net.minecraft.ReportedException: Exception generating new chunk";
		ProblemaCargaChunk verificacion = new ProblemaCargaChunk();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
	}

	@Test
	void detectaElCicloDeOrdenDeCaracteristicasDuranteLaGeneracion() throws IOException {
		String linea = "java.lang.IllegalStateException: Feature order cycle found, involved sources: [";
		ProblemaCargaChunk verificacion = new ProblemaCargaChunk();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("Feature order cycle found"));
		assertFalse(verificacion.mensaje().contains("FeatureRecycler"));
	}

	@Test
	void ignoraExcepcionesNoRelacionadasConChunks() throws IOException {
		String linea = "Caused by: java.lang.IllegalStateException: Invalid argument type";
		ProblemaCargaChunk verificacion = new ProblemaCargaChunk();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadYDocumentacionBilingue() {
		ProblemaCargaChunk verificacion = new ProblemaCargaChunk();

		assertEquals("carga_chunk", verificacion.id());
		assertEquals("minecraft/ProblemaCargaChunk.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/ChunkLoadingIssue.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ProblemaCargaChunk);
	}
}