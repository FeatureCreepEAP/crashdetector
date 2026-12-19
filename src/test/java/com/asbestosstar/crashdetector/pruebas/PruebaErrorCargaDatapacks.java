package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaDatapacks;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaDatapacks" },
		nota = "Cubre fallos fatales genéricos durante la carga de datapacks")
class PruebaErrorCargaDatapacks {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElFalloQueCancelaElArranque() throws IOException {
		String linea = "[main/WARN]: Failed to load datapacks, can't proceed with server load";
		ErrorCargaDatapacks verificacion = new ErrorCargaDatapacks();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("datapacks"));
	}

	@Test
	void ignoraMensajesQueNoConfirmanElAbortoDelServidor() throws IOException {
		String linea = "[main/INFO]: Datapack reload completed with warnings";
		ErrorCargaDatapacks verificacion = new ErrorCargaDatapacks();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadDocumentacionYSeveridadFatal() {
		ErrorCargaDatapacks verificacion = new ErrorCargaDatapacks();

		assertEquals("error_carga_datapacks", verificacion.id());
		assertEquals("minecraft/ErrorCargaDatapacks.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/DatapackLoadingError.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ErrorCargaDatapacks);
		assertEquals(Criticalidad.FATAL, verificacion.nivel_de_criticalidad());
	}
}