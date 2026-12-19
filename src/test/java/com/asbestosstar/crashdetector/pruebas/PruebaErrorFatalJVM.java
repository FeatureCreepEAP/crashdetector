package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorFatalJVM;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorFatalJVM" },
		nota = "Cubre la detección genérica de informes fatales de la JVM")
class PruebaErrorFatalJVM {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElEncabezadoFatalDelReporteNativo() throws IOException {
		String linea = "# A fatal error has been detected by the Java Runtime Environment:";
		ErrorFatalJVM verificacion = new ErrorFatalJVM();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().toLowerCase().contains("fatal"));
	}

	@Test
	void ignoraLineasNormalesDeInicio() throws IOException {
		String linea = "[main/INFO]: Starting the integrated server";
		ErrorFatalJVM verificacion = new ErrorFatalJVM();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadDocumentacionYSeveridadFatal() {
		ErrorFatalJVM verificacion = new ErrorFatalJVM();

		assertEquals("error_fatal_jvm", verificacion.id());
		assertEquals("minecraft/ErrorFatalJVM.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/FatalJvmError.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ErrorFatalJVM);
		assertEquals(Criticalidad.FATAL, verificacion.nivel_de_criticalidad());
	}
}