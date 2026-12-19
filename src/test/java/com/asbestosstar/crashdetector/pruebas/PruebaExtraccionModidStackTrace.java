package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.analizador.VerificacionDeStackTrace;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.VerificacionDeStackTrace" },
		nota = "Cubre la atribución de modids en métodos Mixin generados")
class PruebaExtraccionModidStackTrace {

	@Test
	void extraeElModidTrasElHandleMixinGenerado() {
		String linea = "at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.redirect$zgi000$bigwater$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)";

		assertEquals("bigwater", VerificacionDeStackTrace.extraerModidDeLinea(linea));
	}

	@Test
	void aceptaDigitosHexadecimalesEnElContadorDelHandle() {
		String linea = "at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.redirect$zgi00a$bigwater$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)";

		assertEquals("bigwater", VerificacionDeStackTrace.extraerModidDeLinea(linea));
	}

	@Test
	void noConfundeElHandleConUnModidCuandoNoHaySegmentoDeMod() {
		String linea = "at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.handler$zgi000$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)";

		assertNull(VerificacionDeStackTrace.extraerModidDeLinea(linea));
	}

	@Test
	void noInterpretaComoModidUnHandleConFormatoNoGenerado() {
		String linea = "at knot//net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer.redirect$bigwater$abc123$writeSideQuadRedirect(DefaultFluidRenderer.java:1636)";

		assertNull(VerificacionDeStackTrace.extraerModidDeLinea(linea));
	}
}