package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaModFaltaCaracteristicaJava;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ProblemaModFaltaCaracteristicaJava" },
		nota = "Cubre el aviso del cargador cuando un mod requiere una version de Java distinta a la disponible")
class PruebaProblemaModFaltaCaracteristicaJava {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	private static void analizar(ProblemaModFaltaCaracteristicaJava verificacion, String... lineas)
			throws IOException {
		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(lineas), lineas[lineas.length - 1],
				lineas.length - 1);
	}

	@Test
	void detectaCobblemonConJava25() throws IOException {
		String primera = "[main/ERROR]: Cobblemon (cobblemon) is missing a feature it requires to run";
		String segunda = "                It requires javaVersion 21 or above, and below 21.999999 but 25.0.5 is available";
		ProblemaModFaltaCaracteristicaJava verificacion = new ProblemaModFaltaCaracteristicaJava();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(primera), primera, 0);
		assertFalse(verificacion.activado(), "La primera linea sola no debe activar la verificacion");

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(segunda), segunda, 1);

		assertTrue(verificacion.activado());
		String mensaje = verificacion.mensaje();
		assertTrue(mensaje.contains("Cobblemon"));
		assertTrue(mensaje.contains("cobblemon"));
		assertTrue(mensaje.contains("javaVersion"));
		assertTrue(mensaje.contains("21"));
		assertTrue(mensaje.contains("21.999999"));
		assertTrue(mensaje.contains("25.0.5"));
	}

	@Test
	void losNumerosSonDinamicos() throws IOException {
		String primera = "[main/ERROR]: OtroMod (otro_mod) is missing a feature it requires to run";
		String segunda = "It requires javaVersion 17 or above, and below 17.999999 but 1.8.0_412 is available";
		ProblemaModFaltaCaracteristicaJava verificacion = new ProblemaModFaltaCaracteristicaJava();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(primera), primera, 0);
		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(segunda), segunda, 1);

		assertTrue(verificacion.activado());
		String mensaje = verificacion.mensaje();
		assertTrue(mensaje.contains("OtroMod"));
		assertTrue(mensaje.contains("otro_mod"));
		assertTrue(mensaje.contains("17"));
		assertTrue(mensaje.contains("1.8.0_412"));
		assertFalse(mensaje.contains("25.0.5"), "No debe haber numeros fijos en el mensaje");
	}

	@Test
	void ignoraLineasSinElProblema() throws IOException {
		String linea = "[main/INFO]: Loading mod cobblemon for Minecraft 26.4";
		ProblemaModFaltaCaracteristicaJava verificacion = new ProblemaModFaltaCaracteristicaJava();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void noActivaSiFaltaLaLineaDelMod() throws IOException {
		String linea = "It requires javaVersion 21 or above, and below 21.999999 but 25.0.5 is available";
		ProblemaModFaltaCaracteristicaJava verificacion = new ProblemaModFaltaCaracteristicaJava();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void conservaIdentidadDocumentacionYSeveridadError() {
		ProblemaModFaltaCaracteristicaJava verificacion = new ProblemaModFaltaCaracteristicaJava();

		assertEquals("mod_falta_caracteristica_java", verificacion.id());
		assertEquals("minecraft/ProblemaModFaltaCaracteristicaJava.md", verificacion.docs().DOCS.get("es"));
		assertEquals("minecraft/ModMissingJavaFeatureIssue.md", verificacion.docs().DOCS.get("en"));
		assertTrue(verificacion.nueva() instanceof ProblemaModFaltaCaracteristicaJava);
		assertEquals(Criticalidad.ERROR, verificacion.nivel_de_criticalidad());
	}
}
