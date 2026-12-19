package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFuncionDatapack;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFuncionDatapack" },
		nota = "Cubre fallos genéricos al cargar funciones de datapacks")
class PruebaErrorCargaFuncionDatapack {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElFalloRealDeCargaDeUnaFuncion() throws IOException {
		String linea = "[00:32:52] [Worker-Main-242/ERROR]: Failed to load function sparrow:movement/hard_landing";
		Consola consola = ConsolaPrueba.crearConLineas(linea);
		ErrorCargaFuncionDatapack verificacion = new ErrorCargaFuncionDatapack();

		assertEquals("Failed to load function", verificacion.patronesRapidos()[0]);
		verificacion.verificarPorLinea(consola, linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("sparrow:movement/hard_landing"));
	}

	@Test
	void ignoraLineasDeCargaCorrecta() throws IOException {
		String linea = "[Server thread/INFO]: Loaded function sparrow:movement/hard_landing";
		ErrorCargaFuncionDatapack verificacion = new ErrorCargaFuncionDatapack();

		verificacion.verificarPorLinea(ConsolaPrueba.crear(), linea, 1);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadYDocumentacionBilingue() {
		ErrorCargaFuncionDatapack verificacion = new ErrorCargaFuncionDatapack();

		assertEquals("error_carga_funcion_datapack", verificacion.id());
		assertEquals("minecraft/ErrorCargaFuncionDatapack.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/DatapackFunctionLoadingError.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ErrorCargaFuncionDatapack);
		assertEquals(Criticalidad.ADVERTENCIA, verificacion.nivel_de_criticalidad());
		assertTrue(verificacion.prioridad() < 850.0f,
				"El aviso debe quedar por debajo de los fallos de carga de datapacks");
	}
}