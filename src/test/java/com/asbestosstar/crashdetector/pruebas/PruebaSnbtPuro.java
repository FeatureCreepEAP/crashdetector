package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.snbt.SnbtPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del analizador y escritor SNBT en Java puro.
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.snbt.SnbtPuro" },
		nota = "Cubre sufijos, arreglos tipados, comillas, listas, errores y ida y vuelta de SNBT.")
class PruebaSnbtPuro {

	private static final char BARRA = (char) 92;

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Cambia las comillas simples por dobles para escribir SNBT sin escapes. */
	private static String j(String texto) {
		return texto.replace((char) 39, (char) 34);
	}

	@Test
	void sufijosNumericos() {
		assertEquals(Byte.valueOf((byte) 5), SnbtPuro.analizar("5b"));
		assertEquals(Byte.valueOf((byte) 5), SnbtPuro.analizar("5B"));
		assertEquals(Short.valueOf((short) 300), SnbtPuro.analizar("300s"));
		assertEquals(Integer.valueOf(70000), SnbtPuro.analizar("70000"));
		assertEquals(Integer.valueOf(-3), SnbtPuro.analizar("-3"));
		assertEquals(Long.valueOf(5000000000L), SnbtPuro.analizar("5000000000L"));
		assertEquals(Float.valueOf(1.5f), SnbtPuro.analizar("1.5f"));
		assertEquals(Double.valueOf(2.25d), SnbtPuro.analizar("2.25d"));
		assertEquals(Double.valueOf(2.5d), SnbtPuro.analizar("2.5"));
		assertEquals(Double.valueOf(1000d), SnbtPuro.analizar("1e3"));
	}

	@Test
	void booleanosSonBytes() {
		assertEquals(Byte.valueOf((byte) 1), SnbtPuro.analizar("true"));
		assertEquals(Byte.valueOf((byte) 0), SnbtPuro.analizar("false"));
	}

	@Test
	void fueraDeRangoEsCadena() {
		assertEquals("300b", SnbtPuro.analizar("300b"));
		assertEquals("hola", SnbtPuro.analizar("hola"));
	}

	@Test
	void arreglosTipados() {
		assertArrayEquals(new byte[] { 1, 2 }, (byte[]) SnbtPuro.analizar("[B;1b,2b]"));
		assertArrayEquals(new int[] { 1, 2, 3 }, (int[]) SnbtPuro.analizar("[I;1,2,3]"));
		assertArrayEquals(new long[] { 1L, 2L }, (long[]) SnbtPuro.analizar("[L;1L,2L]"));
		assertArrayEquals(new int[0], (int[]) SnbtPuro.analizar("[I;]"));
		assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar("[B;1.5f]"));
	}

	@Test
	void listasHomogeneas() {
		Object v = SnbtPuro.analizar("[1,2,3]");
		assertTrue(v instanceof List);
		assertEquals(3, ((List<?>) v).size());
		assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar("[1,2b]"));
		assertEquals(0, ((List<?>) SnbtPuro.analizar("[]")).size());
	}

	@Test
	void sufijosEnMayusculasYMinusculas() {
		assertEquals(Short.valueOf((short) 7), SnbtPuro.analizar("7S"));
		assertEquals(Long.valueOf(9L), SnbtPuro.analizar("9l"));
		assertEquals(Float.valueOf(2.5f), SnbtPuro.analizar("2.5F"));
		assertEquals(Float.valueOf(2.5f), SnbtPuro.analizar("2.5f"));
		assertEquals(Double.valueOf(2.5d), SnbtPuro.analizar("2.5D"));
		assertEquals(Double.valueOf(2.5d), SnbtPuro.analizar("2.5"));
		assertEquals(Byte.valueOf((byte) -5), SnbtPuro.analizar("-5b"));
	}

	@Test
	void numerosConExponente() {
		assertEquals(Double.valueOf(1000d), SnbtPuro.analizar("1e3"));
		assertEquals(Double.valueOf(1500d), SnbtPuro.analizar("1.5E3"));
		assertEquals(Double.valueOf(-0.025d), SnbtPuro.analizar("-2.5e-2d"));
	}

	@Test
	void booleanosSeLeenComoBytes() {
		assertEquals(Byte.valueOf((byte) 1), SnbtPuro.analizar("true"));
		assertEquals(Byte.valueOf((byte) 0), SnbtPuro.analizar("false"));
		assertEquals(Byte.valueOf((byte) 0), SnbtPuro.analizar("FALSE"));
	}

	@Test
	void cadenasConDistintasComillas() {
		assertEquals("abc", SnbtPuro.analizar(j("'abc'")));
		assertEquals("abc", SnbtPuro.analizar("\"abc\""));
		assertEquals("hola", SnbtPuro.analizar("hola"));
		assertEquals("", SnbtPuro.analizar(j("''")));
	}

	@Test
	void escapesEnCadenas() {
		assertEquals("a" + (char) 10 + "b", SnbtPuro.analizar(j("'a" + BARRA + "nb'")));
		assertEquals("A", SnbtPuro.analizar(j("'" + BARRA + "x41'")));
		assertEquals(String.valueOf((char) 0xE9), SnbtPuro.analizar(j("'" + BARRA + "u00e9'")));
		assertEquals(String.valueOf(BARRA), SnbtPuro.analizar(j("'" + BARRA + BARRA + "'")));
		assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar(j("'" + BARRA + "q'")));
	}

	@Test
	void clavesSinComillasYConComillas() {
		Map<?, ?> m = (Map<?, ?>) SnbtPuro.analizar(j("{a:1,'b c':2}"));
		assertEquals(Integer.valueOf(1), m.get("a"));
		assertEquals(Integer.valueOf(2), m.get("b c"));
	}

	// FIN_PARTE_1
}
