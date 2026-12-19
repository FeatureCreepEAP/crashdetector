package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalMCForge112;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalMCForgeModerno;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorClasesModsMCForgeInconsistentes;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCicloDependenciasMCForge;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorDependenciasFaltantesMCForge112;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorLicenciaModMCForgeFaltante;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorLimiteCaracteristicaMCForge;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorModsDuplicadosMCForge112;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorTomlModMCForgeInvalido;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorVersionMinecraftMCForge112;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorVersionProveedorLenguajeMCForge;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.idioma.Espanol;

/** Pruebas de fallos fatales de Forge 1.12 y Forge moderno. */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalMCForge112",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorVersionMinecraftMCForge112",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorDependenciasFaltantesMCForge112",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorModsDuplicadosMCForge112",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCicloDependenciasMCForge",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalMCForgeModerno",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorLimiteCaracteristicaMCForge",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorTomlModMCForgeInvalido",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorClasesModsMCForgeInconsistentes",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorVersionProveedorLenguajeMCForge",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorLicenciaModMCForgeFaltante" },
		nota = "Cubre fallos fatales de Forge clásico y moderno, nombres responsables, falsos positivos y documentación")
class PruebaErroresFatalesMCForge {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaLosErroresFatalesDeForge112() throws Exception {
		afirmarActiva(new ErrorVersionMinecraftMCForge112(),
				new String[] { "net.minecraftforge.fml.common.WrongMinecraftVersionException: legacy_mod requires Minecraft 1.12.2" },
				"legacy_mod");
		afirmarActiva(new ErrorDependenciasFaltantesMCForge112(),
				new String[] { "net.minecraftforge.fml.common.MissingModsException: legacy_mod requires dependency_mod" },
				"legacy_mod", "dependency_mod");
		afirmarActiva(new ErrorModsDuplicadosMCForge112(), new String[] { "Duplicate Mods: [legacy_mod]" },
				"legacy_mod");
		afirmarActiva(new ErrorCargaFatalMCForge112(),
				new String[] { "A custom exception was thrown by a mod, the game will now halt: legacy_mod" }, "legacy_mod");
	}

	@Test
	void detectaCiclosDeForge112YModernoYMuestraLosMods() throws Exception {
		afirmarActiva(new ErrorCicloDependenciasMCForge(),
				new String[] { "net.minecraftforge.fml.common.toposort.ModSortingException: A dependency cycle was detected" },
				"ModSortingException");

		Verificaciones moderno = verificar(new ErrorCicloDependenciasMCForge(), new String[] {
				"Mod Sorting failed - Detected Cycles:", "Cycle:", "Mod: alpha AFTER beta", "Mod: beta AFTER alpha" });
		assertTrue(moderno.activado());
		assertTrue(moderno.mensaje().contains("alpha"), moderno.mensaje());
		assertTrue(moderno.mensaje().contains("beta"), moderno.mensaje());
	}

	@Test
	void detectaLosFallosFatalesDeValidacionDeForgeModerno() throws Exception {
		afirmarActiva(new ErrorLimiteCaracteristicaMCForge(),
				new String[] { "Failed to validate feature bounds for mods: [Bound[modInfo=feature_mod]]" }, "feature_mod");
		afirmarActiva(new ErrorTomlModMCForgeInvalido(),
				new String[] { "Mod candidate /mods/BrokenMod.jar contains a corrupt or misconfigured toml: <invalid>" },
				"BrokenMod.jar", "&lt;invalid&gt;");
		afirmarActiva(new ErrorClasesModsMCForgeInconsistentes(), new String[] {
				"The following classes are missing, but are reported in the mods.toml: [example.BrokenMod]" },
				"example.BrokenMod");
		afirmarActiva(new ErrorVersionProveedorLenguajeMCForge(),
				new String[] { "Missing language javafml version [24,] wanted by old_mod.jar, found 23" }, "old_mod.jar");
		afirmarActiva(new ErrorLicenciaModMCForgeFaltante(),
				new String[] { "Missing License Information in file /mods/NoLicense.jar" }, "NoLicense.jar");
	}

	@Test
	void detectaFallosFatalesEnLasFasesDeCargaModerna() throws Exception {
		afirmarActiva(new ErrorCargaFatalMCForgeModerno(),
				new String[] { "[main/ERROR] [FML/CORE]: Failed to find system mod: broken_system_mod" },
				"broken_system_mod");
	}

	@Test
	void ignoraMensajesInformativosYErroresAjenos() throws Exception {
		String[] noFatales = {
				"Language Provider javafml version is unknown; proceeding in development environment",
				"Mod file optional_mod.jar is missing mods.toml file",
				"java.lang.IllegalStateException: unrelated failure",
				"net.minecraftforge.fml.common.LoaderException: logged diagnostic without a fatal loading report",
				"net.minecraftforge.fml.common.MultipleModsErrored: logged diagnostic without a fatal loading report",
				"net.minecraftforge.fml.loading.LoadingFailedException: logged diagnostic without a fatal loading report",
				"There was a severe problem during mod loading that has caused the game to fail",
				"A fatal exception occurred during the server starting event",
				"A fatal exception occurred during the server about to start event",
				"[main/FATAL] [FML/CORE]: Error during pre-loading phase: multiple errors",
				"[main/FATAL] [FML/CORE]: Failed to initialize mod containers: multiple errors",
				"Encountered non-modloading exceptions!",
				"ERROR DURING MOD LOADING: multiple errors",
				"Loading errors encountered: multiple errors",
				"[17:26:03] [Render thread/FATAL]: Failed to complete lifecycle event CONSTRUCT, 13 errors found",
				"A fatal exception occurred during the client tick event" };
		List<Verificaciones> verificaciones = verificaciones();

		for (Verificaciones verificacion : verificaciones) {
			Verificaciones nueva = verificacion.nueva();
			for (String linea : noFatales) {
				verificar(nueva, new String[] { linea });
			}
			assertFalse(nueva.activado(), nueva.id());
		}
	}

	@Test
	void todasLasVerificacionesTienenDocumentacionBilingue() {
		List<Verificaciones> verificaciones = verificaciones();
		assertEquals(11, verificaciones.size());

		for (Verificaciones verificacion : verificaciones) {
			Map<String, String> docs = verificacion.docs().DOCS;
			assertNotNull(docs.get("es"), verificacion.id());
			assertNotNull(docs.get("en"), verificacion.id());
			assertNotNull(getClass().getResource("/docs/espanol/" + docs.get("es")), verificacion.id());
			assertNotNull(getClass().getResource("/docs/ingles/" + docs.get("en")), verificacion.id());
		}
	}

	private List<Verificaciones> verificaciones() {
		return List.of(new ErrorCargaFatalMCForge112(), new ErrorVersionMinecraftMCForge112(),
				new ErrorDependenciasFaltantesMCForge112(), new ErrorModsDuplicadosMCForge112(),
				new ErrorCicloDependenciasMCForge(), new ErrorCargaFatalMCForgeModerno(),
				new ErrorLimiteCaracteristicaMCForge(), new ErrorTomlModMCForgeInvalido(),
				new ErrorClasesModsMCForgeInconsistentes(), new ErrorVersionProveedorLenguajeMCForge(),
				new ErrorLicenciaModMCForgeFaltante());
	}

	private void afirmarActiva(Verificaciones verificacion, String[] lineas, String... detalles) throws Exception {
		verificacion = verificar(verificacion, lineas);
		assertTrue(verificacion.activado(), verificacion.id());
		for (String detalle : detalles) {
			assertTrue(verificacion.mensaje().contains(detalle), verificacion.mensaje());
		}
	}

	private Verificaciones verificar(Verificaciones verificacion, String[] lineas) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(lineas);
		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}
		return verificacion;
	}
}