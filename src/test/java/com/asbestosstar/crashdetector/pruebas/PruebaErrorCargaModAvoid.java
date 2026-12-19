package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModAvoid;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorDependenciaModAvoid;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorManifiestoModAvoid;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas para fallos fatales de carga de Avoid.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaModAvoid",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorManifiestoModAvoid",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorDependenciaModAvoid" },
		nota = "Cubre fallos fatales de carga de Avoid y falsos positivos no fatales")
class PruebaErrorCargaModAvoid {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaFallosDeManifiesto() throws Exception {
		String[] lineas = {
			"[main/ERROR] (AvoidModDescriber) Failed to read Avoid mod manifest: /mods/mod.jar",
			"[main/ERROR] (AvoidModDescriber) Invalid Avoid mod manifest __schema: 3 [/mods/mod.jar]",
			"java.lang.RuntimeException: Failed to verify Avoid mod signatures: /mods/mod.jar",
			"[main/ERROR] (Avoid) Failed to read mod .jar avoid-manifest [NullPE]: /mods/mod.jar"
		};

		for (String linea : lineas) {
			assertDetectado(new ErrorManifiestoModAvoid(), linea);
		}

		ErrorManifiestoModAvoid verificacion = new ErrorManifiestoModAvoid();
		String linea = "[main/ERROR] (AvoidModDescriber) Failed to read Avoid mod manifest: /mods/example-mod.jar";
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);
		assertTrue(verificacion.mensaje().contains("example-mod.jar"));
	}

	@Test
	void detectaFallosDeCargaDeMods() throws Exception {
		String[] lineas = {
			"[main/ERROR] (Avoid) Failed to enable Avoid mod: /mods/mod.jar",
			"java.lang.RuntimeException: Failed to set Avoid mod metadata: /mods/mod.jar",
			"[main/ERROR] (Avoid) Failed to iterate through classes of a directory mod",
			"[main/ERROR] (Avoid) Failed to construct block (minecraft:stone)",
			"[main/ERROR] (Avoid) Main class of mod must extend AvoidMod: /mods/mod.jar",
			"[main/ERROR] (Avoid) Failed to load class com.example.Mod (example-mod.jar)"
		};

		for (String linea : lineas) {
			assertDetectado(new ErrorCargaModAvoid(), linea);
		}
	}

	@Test
	void detectaDependenciaMavenYExponeElMod() throws Exception {
		String linea = "java.lang.RuntimeException: AvoidLib failed to download maven dependencies (from mirror) for mod: 'example-mod'";
		ErrorDependenciaModAvoid verificacion = new ErrorDependenciaModAvoid();
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("example-mod"));
	}

	@Test
	void noDetectaErroresNoFatalesNiErroresGenericosDeOtrosCargadores() throws Exception {
		String[] lineas = {
			"[main/ERROR] (Avoid) You have 2 addons using the same ID; picking one",
			"[main/ERROR] (Avoid) @AutoBlock requires the annotated type to extend Block",
			"[main/ERROR] (EventManager) Failed to invoke static handler",
			"[main/ERROR] (OtherLoader) Failed to load class com.example.Mod",
			"[main/INFO] (Avoid) Loaded mod example successfully",
			"[main/ERROR] (ItselfLocator) Failed to parse /mods/mod.jar fabric.mod.json",
			"[main/ERROR] (ItselfLocator) Invalid module-info, missing packages [example]",
			"[main/ERROR] (ItselfLocator) Failed to parse /mods/mod.jar module-info",
			"[main/ERROR] (ItselfLocator) Unable to load file \"/mods/mod.jar\" because its mods.toml is requesting an invalid javafml loaderVersion"
		};

		for (String linea : lineas) {
			assertNoDetectado(new ErrorCargaModAvoid(), linea);
			assertNoDetectado(new ErrorManifiestoModAvoid(), linea);
			assertNoDetectado(new ErrorDependenciaModAvoid(), linea);
		}
	}

	@Test
	void reporteEsUnErrorDeCargaDeAvoid() {
		ErrorCargaModAvoid verificacion = new ErrorCargaModAvoid();
		assertEquals(Criticalidad.ERROR, verificacion.nivel_de_criticalidad());
		assertTrue(verificacion.nombre().contains("AvoidLib"));
		assertTrue(verificacion.mensaje().contains("AvoidLib"));
		assertFalse(verificacion.mensaje().contains("ModLoader"));
		assertEquals("minecraft/ErrorCargaModAvoid.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/AvoidModLoadingError.md", verificacion.docs().DOCS.get("en"));
	}

	@Test
	void cadaDiagnosticoTieneDocumentacionPropia() {
		Verificaciones[] verificaciones = {
			new ErrorManifiestoModAvoid(),
			new ErrorCargaModAvoid(),
			new ErrorDependenciaModAvoid()
		};

		for (Verificaciones verificacion : verificaciones) {
			assertTrue(verificacion.docs().DOCS.containsKey("es"), verificacion.id());
			assertTrue(verificacion.docs().DOCS.containsKey("en"), verificacion.id());
			assertNotEquals(verificacion.docs().DOCS.get("es"), verificacion.docs().DOCS.get("en"), verificacion.id());
			assertNotNull(getClass().getClassLoader().getResource("docs/espanol/" + verificacion.docs().DOCS.get("es")),
					verificacion.id() + " (es)");
			assertNotNull(getClass().getClassLoader().getResource("docs/ingles/" + verificacion.docs().DOCS.get("en")),
					verificacion.id() + " (en)");
		}
	}

	private void assertDetectado(Verificaciones verificacion, String linea) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);
		assertTrue(verificacion.activado(), linea);
	}

	private void assertNoDetectado(Verificaciones verificacion, String linea) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(new String[] { linea });
		verificacion.verificarPorLinea(consola, linea, 1);
		assertFalse(verificacion.activado(), linea);
	}
}