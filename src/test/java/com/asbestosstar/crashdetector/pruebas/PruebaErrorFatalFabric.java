package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCrashMinecraftFabric;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorFatalFabric;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorInicializacionModFabric;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorInicioMinecraftFabric;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorOverridesDependenciasFabric;
import com.asbestosstar.crashdetector.idioma.Espanol;

/** Pruebas de errores fatales distintos informados por Fabric. */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorInicializacionModFabric",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorOverridesDependenciasFabric",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorInicioMinecraftFabric",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCrashMinecraftFabric" },
		nota = "Cubre errores fatales de inicialización, dependencias, inicio y ejecución de Fabric")
class PruebaErrorFatalFabric {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElFalloFatalDeInicializacionYConservaElModExplicito() throws Exception {
		String[] lineas = {
				"[main/ERROR]: A mod crashed on startup!",
				"net.fabricmc.loader.impl.FormattedException: startup failed",
				"Caused by: java.lang.RuntimeException: invalid <metadata>",
				"Mod 'broken_mod' has a fatal error during initialization"
		};
		ErrorFatalFabric verificacion = verificar(new ErrorInicializacionModFabric(), lineas);

		assertTrue(verificacion.activado());
		assertEquals("Fabric: error fatal al inicializar un mod", verificacion.nombre());
		assertTrue(verificacion.mensaje().contains("broken_mod"));
		assertTrue(verificacion.mensaje().contains("&lt;metadata&gt;"));
		assertTrue(verificacion.mensaje().contains("inicializar un mod"));
	}

	@Test
	void cadaMarcadorFatalTieneUnaExplicacionEspecifica() throws Exception {
		ErrorFatalFabric overrides = verificar(new ErrorOverridesDependenciasFabric(),
				"[main/ERROR]: Error parsing dependency overrides!");
		ErrorFatalFabric inicio = verificar(new ErrorInicioMinecraftFabric(), "[main/ERROR]: Failed to start Minecraft!");
		ErrorFatalFabric crash = verificar(new ErrorCrashMinecraftFabric(), "[Render thread/ERROR]: Minecraft has crashed!");

		assertTrue(overrides.mensaje().contains("sobrescrituras de dependencias"));
		assertTrue(inicio.mensaje().contains("punto de entrada de Minecraft"));
		assertTrue(crash.mensaje().contains("durante la ejecución"));
	}

	@Test
	void noAdjuntaCausasQueAparecenAntesDelMarcadorFatal() throws Exception {
		ErrorFatalFabric verificacion = verificar(new ErrorOverridesDependenciasFabric(),
				"Caused by: java.lang.IllegalStateException: unrelated earlier error",
				"[main/ERROR]: Error parsing dependency overrides!",
				"Caused by: org.json.JSONException: malformed override");

		assertTrue(verificacion.activado());
		assertFalse(verificacion.mensaje().contains("unrelated earlier error"));
		assertTrue(verificacion.mensaje().contains("malformed override"));
	}

	@Test
	void noDuplicaElErrorDeEntrypointQueYaTieneUnDiagnosticoPropio() throws Exception {
		ErrorFatalFabric verificacion = verificar(new ErrorInicializacionModFabric(),
				"[main/ERROR]: A mod crashed on startup!",
				"net.fabricmc.loader.api.EntrypointException: Exception while loading entries for entrypoint 'main', provided by 'broken_mod'");

		assertFalse(verificacion.activado());
	}

	@Test
	void ignoraErroresNoFatalesSinElInformeDeArranque() throws Exception {
		ErrorFatalFabric verificacion = verificar(new ErrorInicializacionModFabric(),
				"[main/WARN]: A mod crashed during a recoverable task",
				"net.fabricmc.loader.impl.FormattedException: diagnostic only",
				"java.lang.RuntimeException: diagnostic only");

		assertFalse(verificacion.activado());
	}

	@Test
	void detectaElMarcadorDeErrorDeVersionesAnteriores() throws Exception {
		ErrorFatalFabric verificacion = verificar(new ErrorInicializacionModFabric(),
				"[Fabric Loader/ERROR]: A mod crashed on startup!");

		assertTrue(verificacion.activado());
	}

	@Test
	void documentacionBilingueEstaEnlazada() {
		assertDocs(new ErrorInicializacionModFabric(), "ErrorFatalFabric.md", "FabricFatalStartupError.md");
		assertDocs(new ErrorOverridesDependenciasFabric(), "ErrorOverridesDependenciasFabric.md",
				"FabricDependencyOverridesError.md");
		assertDocs(new ErrorInicioMinecraftFabric(), "ErrorInicioMinecraftFabric.md", "FabricMinecraftLaunchFailure.md");
		assertDocs(new ErrorCrashMinecraftFabric(), "ErrorCrashMinecraftFabric.md", "FabricMinecraftCrashError.md");
	}

	private void assertDocs(ErrorFatalFabric verificacion, String espanol, String ingles) {
		assertEquals("minecraft/" + espanol, verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/" + ingles, verificacion.docs().DOCS.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/" + espanol));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/" + ingles));
	}

	private ErrorFatalFabric verificar(ErrorFatalFabric verificacion, String... lineas) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(lineas);
		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}
		return verificacion;
	}
}