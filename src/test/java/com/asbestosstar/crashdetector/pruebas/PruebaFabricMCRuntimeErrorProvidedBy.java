package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.FabricMCRuntimeErrorProvidedBy;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.FabricMCRuntimeErrorProvidedBy" },
		nota = "Cubre la detección genérica de errores de inicialización de entrypoints de Fabric y falsos positivos")
class PruebaFabricMCRuntimeErrorProvidedBy {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElModIndicadoEnElErrorRealDeFabric() throws IOException {
		String linea = "[23:12:03] [main/ERROR]: Could not execute entrypoint stage 'server' due to errors, "
				+ "provided by 'midnightlib' at 'eu.midnightdust.lib.config.AutoCommand'!";
		Consola consola = ConsolaPrueba.crearConLineas(linea);
		FabricMCRuntimeErrorProvidedBy verificacion = new FabricMCRuntimeErrorProvidedBy();

		verificacion.verificarPorLinea(consola, linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("midnightlib"));
		assertTrue(verificacion.mensaje().contains("falló al inicializar uno de sus componentes"));
	}

	@Test
	void detectaUnIdDeModGenericoSinUnaReglaEspecifica() throws IOException {
		String linea = "Could not execute entrypoint stage 'server' due to errors, provided by 'mod_de_prueba' "
				+ "at 'ejemplo.Entrada'!";
		Consola consola = ConsolaPrueba.crearConLineas(linea);
		FabricMCRuntimeErrorProvidedBy verificacion = new FabricMCRuntimeErrorProvidedBy();

		verificacion.verificarPorLinea(consola, linea, 1);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("mod_de_prueba"));
	}

	@Test
	void ignoraUnaLineaSinErrorDeEntrypoint() throws IOException {
		String linea = "[main/INFO]: Mod 'mod_de_prueba' inició correctamente.";
		FabricMCRuntimeErrorProvidedBy verificacion = new FabricMCRuntimeErrorProvidedBy();

		verificacion.verificarPorLinea(ConsolaPrueba.crear(), linea, 2);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadYDocumentacionBilingue() {
		FabricMCRuntimeErrorProvidedBy verificacion = new FabricMCRuntimeErrorProvidedBy();

		assertEquals("fabricmc_runtime_error_providedby", verificacion.id());
		assertEquals("minecraft/ErrorEntrypointFabric.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/FabricEntrypointInitializationError.md", verificacion.docs().DOCS.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/ErrorEntrypointFabric.md"));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/FabricEntrypointInitializationError.md"));
		assertTrue(verificacion.nueva() instanceof FabricMCRuntimeErrorProvidedBy);
	}
}