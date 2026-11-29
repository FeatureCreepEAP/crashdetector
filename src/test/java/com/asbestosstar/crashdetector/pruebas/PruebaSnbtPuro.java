package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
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
		nota = "Cubre sufijos, arreglos tipados, comillas, listas, comas finales, errores con posicion, escritura e ida y vuelta de SNBT.")
class PruebaSnbtPuro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char SIMPLE = (char) 39;
	private static final char NL = (char) 10;

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Cambia las comillas simples por dobles para escribir SNBT sin escapes. */
	private static String j(String texto) {
		return texto.replace(SIMPLE, COMILLA);
	}

	/** Analiza esperando un error de sintaxis y lo devuelve para inspeccionar la posicion. */
	private static SnbtPuro.ErrorSnbt error(String texto) {
		return assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar(texto));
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
		assertEquals(Byte.valueOf((byte) 1), SnbtPuro.analizar("TRUE"));
		assertEquals(Byte.valueOf((byte) 0), SnbtPuro.analizar("FALSE"));
		assertEquals(Byte.valueOf((byte) 1), SnbtPuro.analizar("True"));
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
		assertEquals(Byte.valueOf((byte) -5), SnbtPuro.analizar("-5b"));
	}

	@Test
	void numerosConExponente() {
		assertEquals(Double.valueOf(1000d), SnbtPuro.analizar("1e3"));
		assertEquals(Double.valueOf(1500d), SnbtPuro.analizar("1.5E3"));
		assertEquals(Double.valueOf(-0.025d), SnbtPuro.analizar("-2.5e-2d"));
	}

	@Test
	void cadenasConDistintasComillas() {
		assertEquals("abc", SnbtPuro.analizar(j("'abc'")));
		assertEquals("abc", SnbtPuro.analizar(String.valueOf(COMILLA) + "abc" + COMILLA));
		assertEquals("hola", SnbtPuro.analizar("hola"));
		assertEquals("", SnbtPuro.analizar(j("''")));
	}

	@Test
	void escapesEnCadenas() {
		assertEquals("a" + NL + "b", SnbtPuro.analizar(j("'a" + BARRA + "nb'")));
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

	@Test
	void compuestoAnidado() {
		Map<?, ?> m = (Map<?, ?>) SnbtPuro.analizar(j("{a:{b:[1,2]}}"));
		Map<?, ?> interno = (Map<?, ?>) m.get("a");
		assertEquals(2, ((List<?>) interno.get("b")).size());
		assertEquals(Integer.valueOf(2), ((List<?>) interno.get("b")).get(1));
	}

	@Test
	void comasFinalesPermitidas() {
		assertEquals(2, ((List<?>) SnbtPuro.analizar("[1,2,]")).size());
		assertEquals(Integer.valueOf(1), ((Map<?, ?>) SnbtPuro.analizar(j("{a:1,}"))).get("a"));
	}

	@Test
	void analizarNuloFallaSinErrorSnbt() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> SnbtPuro.analizar(null));
		assertFalse(e instanceof SnbtPuro.ErrorSnbt);
		assertTrue(e.getMessage().contains("no puede ser null"));
	}

	@Test
	void textoVacioFalla() {
		assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar(""));
		assertThrows(SnbtPuro.ErrorSnbt.class, () -> SnbtPuro.analizar("   "));
	}

	@Test
	void contenidoSobranteFalla() {
		assertTrue(error("1 2").getMessage().contains("contenido sobrante tras el valor"));
	}

	@Test
	void cadenaSinCerrarFalla() {
		SnbtPuro.ErrorSnbt e = error(j("'abc"));
		assertTrue(e.getMessage().contains("cadena sin cerrar"));
		assertEquals(1, e.linea());
		assertTrue(e.columna() >= 1);
		assertTrue(e.posicion() >= 0);
	}

	@Test
	void listaSinCerrarFalla() {
		SnbtPuro.ErrorSnbt e = error("[1,2");
		assertTrue(e.getMessage().contains("lista sin cerrar"));
		assertEquals(1, e.linea());
		assertTrue(e.posicion() > 0);
	}

	@Test
	void compuestoSinCerrarFalla() {
		SnbtPuro.ErrorSnbt e = error(j("{a:1"));
		assertTrue(e.getMessage().contains("compuesto sin cerrar"));
		assertEquals(1, e.linea());
		assertTrue(e.posicion() > 0);
	}

	@Test
	void separadorInvalidoEnListaFalla() {
		assertTrue(error("[1 2]").getMessage().contains("se esperaba ',' o ']'"));
	}

	@Test
	void escapeInvalidoReportaPosicion() {
		SnbtPuro.ErrorSnbt e = error(j("'" + BARRA + "z'"));
		assertTrue(e.getMessage().contains("secuencia de escape no valida"));
		assertEquals(1, e.linea());
		assertTrue(e.posicion() >= 0);
	}

	@Test
	void escrituraSufijos() {
		assertEquals("1b", SnbtPuro.escribir(Byte.valueOf((byte) 1), false));
		assertEquals("1s", SnbtPuro.escribir(Short.valueOf((short) 1), false));
		assertEquals("1", SnbtPuro.escribir(Integer.valueOf(1), false));
		assertEquals("1L", SnbtPuro.escribir(Long.valueOf(1L), false));
		assertEquals("1.5f", SnbtPuro.escribir(Float.valueOf(1.5f), false));
		assertEquals("2.5d", SnbtPuro.escribir(Double.valueOf(2.5d), false));
	}

	@Test
	void escrituraArreglosTipados() {
		assertEquals("[B;1b,2b]", SnbtPuro.escribir(new byte[] { 1, 2 }, false));
		assertEquals("[I;1,2]", SnbtPuro.escribir(new int[] { 1, 2 }, false));
		assertEquals("[L;1L,2L]", SnbtPuro.escribir(new long[] { 1L, 2L }, false));
	}

	@Test
	void escrituraCadenas() {
		assertEquals(String.valueOf(COMILLA) + "hola" + COMILLA, SnbtPuro.escribir("hola", false));
		assertEquals(String.valueOf(SIMPLE) + "a" + COMILLA + "b" + SIMPLE,
				SnbtPuro.escribir("a" + COMILLA + "b", false));
	}

	@Test
	void escrituraClaves() {
		Map<String, Object> simple = new LinkedHashMap<String, Object>();
		simple.put("a", Integer.valueOf(1));
		assertEquals("{a:1}", SnbtPuro.escribir(simple, false));
		Map<String, Object> conEspacio = new LinkedHashMap<String, Object>();
		conEspacio.put("b c", Integer.valueOf(2));
		assertEquals(j("{'b c':2}"), SnbtPuro.escribir(conEspacio, false));
	}

	@Test
	void escrituraVacia() {
		assertEquals("[]", SnbtPuro.escribir(new ArrayList<Object>(), false));
		assertEquals("{}", SnbtPuro.escribir(new LinkedHashMap<String, Object>(), false));
	}

	@Test
	void idaYVuelta() {
		Object original = SnbtPuro.analizar(j("{a:1,b:[1,2],c:'x'}"));
		String texto = SnbtPuro.escribir(original, false);
		assertFalse(texto.indexOf(NL) >= 0);
		assertEquals(original, SnbtPuro.analizar(texto));
		assertEquals(texto, SnbtPuro.escribir(SnbtPuro.analizar(texto), false));
	}

	@Test
	void idaYVueltaBonita() {
		Object original = SnbtPuro.analizar(j("{a:1,b:[1,2],c:'x'}"));
		String texto = SnbtPuro.escribir(original, true);
		assertTrue(texto.indexOf(NL) >= 0);
		assertEquals(original, SnbtPuro.analizar(texto));
	}
}
