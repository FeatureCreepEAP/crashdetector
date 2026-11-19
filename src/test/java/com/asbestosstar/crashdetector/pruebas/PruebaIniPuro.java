package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ini.Ini;
import com.asbestosstar.crashdetector.config.ini.IniPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del motor INI en Java puro (sin dependencias externas).
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.ini.IniPuro" },
		nota = "Cubre secciones, claves globales, comentarios, comillas, escritura y errores del motor INI puro.")
class PruebaIniPuro {

	private static final String NL = String.valueOf((char) 10);
	private static final String Q = String.valueOf((char) 34);
	private static final String B = String.valueOf((char) 92);

	private final IniPuro motor = new IniPuro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void nombreDelMotor() {
		assertEquals("ini-puro", motor.nombre());
	}

	@Test
	void leerSeccionesYClaves() {
		Ini.Nodo raiz = motor.leer("[a]" + NL + "k=v" + NL + "n:5" + NL + "[b]" + NL + "x=1");
		assertEquals(Arrays.asList("a", "b"), raiz.secciones());
		assertEquals(Arrays.asList("k", "n"), raiz.obtenerSeccion("a").claves());
		assertEquals("v", raiz.obtenerSeccion("a").obtener("k").comoCadena());
		assertEquals("5", raiz.obtenerSeccion("a").obtener("n").comoCadena());
		assertEquals("1", raiz.obtenerSeccion("b").obtener("x").comoCadena());
	}

	@Test
	void clavesGlobalesVanEnSeccionVacia() {
		Ini.Nodo raiz = motor.leer("g=1" + NL + "[s]" + NL + "x=2");
		assertEquals(Arrays.asList("", "s"), raiz.secciones());
		assertEquals("1", raiz.obtenerSeccion("").obtener("g").comoCadena());
	}

	@Test
	void comentariosYEspaciosSeIgnoran() {
		String texto = "; comentario" + NL + "# otro" + NL + NL + "[ a ]" + NL + "  k  =  v  " + NL;
		Ini.Nodo raiz = motor.leer(texto);
		assertEquals(Arrays.asList("a"), raiz.secciones());
		assertEquals(Arrays.asList("k"), raiz.obtenerSeccion("a").claves());
		assertEquals("v", raiz.obtenerSeccion("a").obtener("k").comoCadena());
	}

	@Test
	void separadorSoloElPrimero() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "url=http://x/y" + NL + "k=a=b" + NL + "p=a;b");
		assertEquals("http://x/y", raiz.obtenerSeccion("s").obtener("url").comoCadena());
		assertEquals("a=b", raiz.obtenerSeccion("s").obtener("k").comoCadena());
		assertEquals("a;b", raiz.obtenerSeccion("s").obtener("p").comoCadena());
	}

	@Test
	void seccionesRepetidasSeFusionan() {
		Ini.Nodo raiz = motor.leer("[a]" + NL + "x=1" + NL + "[a]" + NL + "y=2");
		assertEquals(Arrays.asList("a"), raiz.secciones());
		assertEquals(Arrays.asList("x", "y"), raiz.obtenerSeccion("a").claves());
	}

	@Test
	void valorEntreComillasConEscapes() {
		String texto = "[s]" + NL + "k=" + Q + " a" + B + "nb" + B + Q + "c" + B + B + " " + Q;
		Ini.Nodo raiz = motor.leer(texto);
		String esperado = " a" + NL + "b" + Q + "c" + B + " ";
		assertEquals(esperado, raiz.obtenerSeccion("s").obtener("k").comoCadena());
	}

	@Test
	void claveSinValorDaNulo() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "solo");
		assertEquals(Arrays.asList("solo"), raiz.obtenerSeccion("s").claves());
		assertNull(raiz.obtenerSeccion("s").obtener("solo").comoCadena());
		assertEquals("[s]" + NL + "solo" + NL, raiz.escribir());
	}

	@Test
	void errorSeccionSinCerrar() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer("[abc"));
	}

	@Test
	void errorClaveVacia() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer("[s]" + NL + "=v"));
	}

	@Test
	void errorTextoNulo() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(null));
	}

	@Test
	void crearPonerYObtener() {
		Ini.Nodo raiz = motor.crear();
		assertTrue(raiz.secciones().isEmpty());
		raiz.obtenerSeccion("s").obtener("k").poner("v");
		assertEquals(Arrays.asList("s"), raiz.secciones());
		assertEquals("v", raiz.obtenerSeccion("s").obtener("k").comoCadena());
		assertNull(raiz.obtenerSeccion("s").obtener("otra").comoCadena());
	}

	@Test
	void eliminarClave() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "a=1" + NL + "b=2");
		assertTrue(raiz.obtenerSeccion("s").eliminar("a"));
		assertFalse(raiz.obtenerSeccion("s").eliminar("a"));
		assertEquals(Arrays.asList("b"), raiz.obtenerSeccion("s").claves());
	}

	@Test
	void ponerSobreSeccionFalla() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "a=1");
		assertThrows(IllegalStateException.class, () -> raiz.obtenerSeccion("s").poner("x"));
	}

	@Test
	void eliminarSobreClaveFalla() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "a=1");
		assertThrows(IllegalStateException.class, () -> raiz.obtenerSeccion("s").obtener("a").eliminar("x"));
	}

	@Test
	void escribirOrdenaGlobalesYSecciones() {
		Ini.Nodo raiz = motor.leer("[a]" + NL + "x=1" + NL + "g=0" + NL + "[b]" + NL + "y=2");
		assertEquals("[a]" + NL + "x=1" + NL + "g=0" + NL + NL + "[b]" + NL + "y=2" + NL, raiz.escribir());
		Ini.Nodo conGlobal = motor.leer("g=1" + NL + "[s]" + NL + "x=2");
		assertEquals("g=1" + NL + NL + "[s]" + NL + "x=2" + NL, conGlobal.escribir());
	}

	@Test
	void escribirPonePorComillasLosValoresEspeciales() {
		Ini.Nodo raiz = motor.crear();
		raiz.obtenerSeccion("s").obtener("k").poner("a" + NL + "b");
		assertEquals("[s]" + NL + "k=" + Q + "a" + B + "nb" + Q + NL, raiz.escribir());
	}

	@Test
	void idaYVueltaConValoresEspeciales() {
		String[] valores = { " a" + NL + "b" + Q + "c" + B + " ", ";x", "#y", "a" + (char) 9 + "b", "normal", "" };
		for (String v : valores) {
			Ini.Nodo raiz = motor.crear();
			raiz.obtenerSeccion("s").obtener("k").poner(v);
			Ini.Nodo leido = motor.leer(raiz.escribir());
			assertEquals(v, leido.obtenerSeccion("s").obtener("k").comoCadena());
		}
	}

	@Test
	void conversionesNumericasYBooleanas() {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "i=42" + NL + "l=9000000000" + NL + "d=2.5" + NL + "b=true");
		Ini.Nodo s = raiz.obtenerSeccion("s");
		assertEquals(42, s.obtener("i").comoEntero());
		assertEquals(9000000000L, s.obtener("l").comoLargo());
		assertEquals(2.5, s.obtener("d").comoDouble(), 0.0);
		assertTrue(s.obtener("b").comoBooleano());
	}

	@Test
	void bytesUtf8() throws Exception {
		Ini.Nodo raiz = motor.leer("[s]" + NL + "k=" + (char) 241);
		assertEquals(raiz.escribir(), new String(raiz.aBytesUtf8(), "UTF-8"));
	}
}
