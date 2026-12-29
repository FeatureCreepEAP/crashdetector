package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaDependenciaModFabric;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaDependenciaModFabric" },
		nota = "Cubre incompatibilidades fatales de un mod con la versión instalada de Minecraft")
class PruebaProblemaDependenciaModFabric {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaVersionExactaDeMinecraftIncompatible() throws IOException {
		String linea = " - Mod 'No More Join Leave Message - Implementation' (nomorejoinleavemessage_impl) 2.0.0 "
				+ "requires version 1.19.2 of 'Minecraft' (minecraft), but only the wrong version is present: 26.4!";
		ProblemaDependenciaModFabric verificacion = new ProblemaDependenciaModFabric();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("nomorejoinleavemessage_impl"));
		assertTrue(verificacion.mensaje().contains("1.19.2"));
		assertTrue(verificacion.mensaje().contains("26.4"));
	}

	@Test
	void ofreceBusquedaWaifuCuandoFaltaUnaDependencia() throws IOException {
		String linea = " - Mod 'Ejemplo' (ejemplo) 1.0.0 requires version 2.0.0 or later of emi, which is missing!";
		ProblemaDependenciaModFabric verificacion = new ProblemaDependenciaModFabric();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertTrue(verificacion.activado());
		assertTrue(tieneBusquedaWaifu(verificacion));
	}

	private boolean tieneBusquedaWaifu(ProblemaDependenciaModFabric verificacion) {
		String etiqueta = MonitorDePID.idioma.neoforgeWaifuBuscarDependencias();
		return verificacion.solucion().componentes.stream()
				.map(componente -> componente.crearComponente(() -> false))
				.anyMatch(componente -> componente instanceof javax.swing.JButton
						&& etiqueta.equals(((javax.swing.JButton) componente).getText()));
	}

	@Test
	void ignoraLineasDeVersionesSinConflicto() throws IOException {
		String linea = "[main/INFO]: Loading mod example for Minecraft 26.4";
		ProblemaDependenciaModFabric verificacion = new ProblemaDependenciaModFabric();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadDocumentacionYSeveridadFatal() {
		ProblemaDependenciaModFabric verificacion = new ProblemaDependenciaModFabric();

		assertEquals("dependencia_mod_fabric", verificacion.id());
		assertEquals("minecraft/ProblemaDependenciaModFabric.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/FabricModDependencyIssue.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ProblemaDependenciaModFabric);
		assertEquals(Criticalidad.FATAL, verificacion.nivel_de_criticalidad());
	}
}