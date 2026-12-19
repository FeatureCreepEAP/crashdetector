package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Analizador;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.AdvertenciaCongelamientoVisceral;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.AdvertenciaCongelamientoVisceral" },
		nota = "Cubre la detección del aviso de congelamiento de Visceral y sus descartes")
class PruebaAdvertenciaCongelamientoVisceral {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void detectaElErrorDeCongelamientoDeVisceralYConservaSuDuracion() throws Exception {
		String linea = "[Visceral freeze watch/WARN]: Visceral freeze watch: no frame drawn for 8.4 s. Where the game is (please send this log):";
		AdvertenciaCongelamientoVisceral verificacion = new AdvertenciaCongelamientoVisceral();
		verificar(verificacion, linea);

		assertTrue(verificacion.activado());
		assertEquals(Criticalidad.ERROR, verificacion.nivel_de_criticalidad());
		assertTrue(verificacion.nombre().contains("Visceral"));
		assertTrue(verificacion.nombre().contains("error"));
		assertTrue(verificacion.mensaje().contains("8.4 s"));
		assertTrue(verificacion.mensaje().contains("color:#"));
	}

	@Test
	void explicaElImpactoSinIncluirPilasDeHilosNiLineasCrudas() throws Exception {
		String[] lineas = {
				"[17:44:58] [Visceral freeze watch/WARN]: Visceral freeze watch: no frame drawn for 8.4 s. Where the game is (please send this log):",
				"  \"Render thread\" RUNNABLE",
				"    at java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock.unlock:unknown",
				"  \"Server thread\" RUNNABLE",
				"    at java.util.concurrent.locks.LockSupport.parkNanos:unknown",
				"[17:44:59] [Render thread/INFO]: Frame rendering resumed"
		};
		AdvertenciaCongelamientoVisceral verificacion = new AdvertenciaCongelamientoVisceral();
		verificar(verificacion, lineas);

		assertTrue(verificacion.mensaje().contains("no pudo completar"));
		assertFalse(verificacion.mensaje().contains("Render thread"));
		assertFalse(verificacion.mensaje().contains("ReentrantReadWriteLock"));
		assertFalse(verificacion.mensaje().contains("Server thread"));
		assertFalse(verificacion.mensaje().contains("LockSupport"));
		assertFalse(verificacion.mensaje().contains("Frame rendering resumed"));
	}

	@Test
	void noActivaConMencionesGenericasDeCongelamiento() throws Exception {
		String[] lineas = {
				"[Render thread/WARN]: A frame was delayed; no frame drawn for 8.4 s.",
				"[Visceral/INFO]: Freeze watch is enabled for diagnostics.",
				"[Visceral freeze watch/WARN]: A frame was drawn successfully."
		};

		for (String linea : lineas) {
			AdvertenciaCongelamientoVisceral verificacion = new AdvertenciaCongelamientoVisceral();
			verificar(verificacion, linea);
			assertFalse(verificacion.activado(), linea);
		}
	}

	@Test
	void mensajeSoloIncluyeUnaDuracionAnalizadaYNoElTextoCrudoDelRegistro() throws Exception {
		AdvertenciaCongelamientoVisceral verificacion = new AdvertenciaCongelamientoVisceral();
		verificar(verificacion, "[Visceral freeze watch/WARN]: Visceral freeze watch: no frame drawn for <8 s.");

		assertFalse(verificacion.mensaje().contains("<8 s."));
		assertFalse(verificacion.mensaje().contains("<p>Detalle del registro:"));
	}

	@Test
	void documentacionBilingueEstaEnlazada() {
		AdvertenciaCongelamientoVisceral verificacion = new AdvertenciaCongelamientoVisceral();
		assertEquals("minecraft/AdvertenciaCongelamientoVisceral.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/VisceralFreezeWatch.md", verificacion.docs().DOCS.get("en"));
		assertNotNull(getClass().getResource("/docs/espanol/minecraft/AdvertenciaCongelamientoVisceral.md"));
		assertNotNull(getClass().getResource("/docs/ingles/minecraft/VisceralFreezeWatch.md"));
	}

	@Test
	void verificacionEstaRegistradaEnElAnalizador() {
		assertTrue(Analizador.verificaciones.stream().anyMatch(AdvertenciaCongelamientoVisceral.class::isInstance));
	}

	private void verificar(Verificaciones verificacion, String... lineas) throws Exception {
		Consola consola = ConsolaPrueba.crearConLineas(lineas);
		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i + 1);
		}
	}
}