package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaModIncompatibleFabric;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaModIncompatibleFabric" },
		nota = "Cubre el formato moderno del resolvedor de incompatibilidades de Fabric")
class PruebaProblemaModIncompatibleFabric {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaLosIdsEntreParentesisEnElReporteDelResolvedor() throws IOException {
		String linea = "[00:55:45] [main/ERROR]: - Mod 'Moonrise' (moonrise) 1.3.0-beta.1+78ac3f2 "
				+ "is incompatible with any version of mod 'ScalableLux' (scalablelux), yet a conflicting version is present: "
				+ "0.3.0-alpha.0.10+26.4!";
		ProblemaModIncompatibleFabric verificacion = new ProblemaModIncompatibleFabric();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("moonrise"));
		assertTrue(verificacion.mensaje().contains("scalablelux"));
	}

	@Test
	void conservaTodosLosParesIncompatiblesSinDuplicarLineasRepetidas() {
		String lineaScalableLux = "- Mod 'Moonrise' (moonrise) 1.3.0-beta.1+78ac3f2 is incompatible with any version "
				+ "of mod 'ScalableLux' (scalablelux), yet a conflicting version is present";
		String lineaC2me = "- Mod 'Moonrise' (moonrise) 1.3.0-beta.1+78ac3f2 is incompatible with any version "
				+ "of mod 'Concurrent Chunk Management Engine' (c2me), yet a conflicting version is present";
		ProblemaModIncompatibleFabric verificacion = new ProblemaModIncompatibleFabric();

		verificacion.verificarPorLinea(null, lineaScalableLux, 0);
		verificacion.verificarPorLinea(null, lineaScalableLux, 1);
		verificacion.verificarPorLinea(null, lineaC2me, 2);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("scalablelux"));
		assertTrue(verificacion.mensaje().contains("c2me"));
		assertEquals(1, verificacion.mensaje().split("scalablelux", -1).length - 1);
	}

	@Test
	void ignoraLineasSinConflictoEntreMods() throws IOException {
		String linea = "[main/INFO]: Loading mod moonrise for Minecraft 26.4";
		ProblemaModIncompatibleFabric verificacion = new ProblemaModIncompatibleFabric();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadDocumentacionYSeveridadFatal() {
		ProblemaModIncompatibleFabric verificacion = new ProblemaModIncompatibleFabric();

		assertEquals("mod_incompatible_fabric", verificacion.id());
		assertEquals("minecraft/ProblemaModIncompatibleFabric.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/FabricModIncompatibilityIssue.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ProblemaModIncompatibleFabric);
		assertEquals(Criticalidad.FATAL, verificacion.nivel_de_criticalidad());
	}
}