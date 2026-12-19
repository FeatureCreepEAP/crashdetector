package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ConflictoIncompatibilidadBigWaterSodium;
import com.asbestosstar.crashdetector.analizador.general.ErrorMetodoInexistente;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ConflictoIncompatibilidadBigWaterSodium" },
		nota = "Cubre el conflicto concreto BigWater/Sodium, falsos positivos y prioridad frente a NoSuchMethodError")
class PruebaConflictoBigWaterSodium {

	private static final String[] TRAZO_CONFLICTO = {
			"java.lang.RuntimeException: Exception thrown while executing job",
			"Caused by: java.lang.NoSuchMethodError: 'float net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView.getTexU(int)'",
			"at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.writeFlatQuad(DefaultFluidRenderer.java:1656)",
			"at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.redirect$zgi000$bigwater$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)",
			"at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.render(DefaultFluidRenderer.java:755)" };

	@BeforeEach
	void prepararIdioma() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElNoSuchMethodDeSodiumCausadoPorElHandlerDeBigWater() throws Exception {
		ConflictoIncompatibilidadBigWaterSodium verificacion = verificar(TRAZO_CONFLICTO);

		assertTrue(verificacion.activado());
		assertTrue(verificacion.mensaje().contains("BigWater"));
		assertTrue(verificacion.mensaje().contains("Sodium"));
		assertTrue(verificacion.mensaje().contains("getTexU(int)"));
	}

	@Test
	void ignoraOtrosNoSuchMethodAunqueElTrazoPasePorSodium() throws Exception {
		ConflictoIncompatibilidadBigWaterSodium verificacion = verificar(
				"java.lang.NoSuchMethodError: 'float net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView.getTexU(int)'",
				"at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.writeFlatQuad(DefaultFluidRenderer.java:1656)",
				"at example.other.Mod.redirect$abc123$othermod$render(Mod.java:10)");

		assertFalse(verificacion.activado());
	}

	@Test
	void ignoraElHandlerDeBigWaterCuandoLaFallaEsOtroMetodo() throws Exception {
		ConflictoIncompatibilidadBigWaterSodium verificacion = verificar(
				"java.lang.NoSuchMethodError: 'float net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView.getTexV(int)'",
				"at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.redirect$zgi000$bigwater$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)");

		assertFalse(verificacion.activado());
	}

	@Test
	void tieneMayorPrioridadQueElDiagnosticoGenericoDeMetodoInexistente() {
		assertTrue(new ConflictoIncompatibilidadBigWaterSodium().prioridad()
				> new ErrorMetodoInexistente().prioridad());
	}

	@Test
	void incluyeDocumentacionBilingue() {
		Map<String, String> docs = new ConflictoIncompatibilidadBigWaterSodium().docs().DOCS;
		assertNotNull(getClass().getResource("/docs/espanol/" + docs.get("es")));
		assertNotNull(getClass().getResource("/docs/ingles/" + docs.get("en")));
	}

	private ConflictoIncompatibilidadBigWaterSodium verificar(String... lineas) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(lineas);
		ConflictoIncompatibilidadBigWaterSodium verificacion = new ConflictoIncompatibilidadBigWaterSodium();
		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}
		return verificacion;
	}
}