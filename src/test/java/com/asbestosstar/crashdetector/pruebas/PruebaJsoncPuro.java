package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.config.jsonc.JsoncPuro;

/**
 * Pruebas del analizador y escritor JSONC en Java puro, sin dependencias externas.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.jsonc.JsoncPuro"}, nota = "Analizador y escritor JSONC en Java puro")
class PruebaJsoncPuro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char NL = (char) 10;
	private static final char TAB = (char) 9;

	/** Convierte comillas simples en dobles para escribir JSON legible en las pruebas. */
	private static String j(String texto) {
		return texto.replace('\'', COMILLA);
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Object> mapa(Object o) {
		return (Map<String, Object>) o;
	}

	@SuppressWarnings("unchecked")
	private static List<Object> lista(Object o) {
		return (List<Object>) o;
	}

	@Test
	void analizarObjetoSimple() {
		Map<String, Object> m = mapa(JsoncPuro.analizar(j("{'a':1,'b':'x','c':true,'d':null}")));
		assertEquals(Arrays.asList("a", "b", "c", "d"), new ArrayList<String>(m.keySet()));
		assertEquals(Long.valueOf(1), m.get("a"));
		assertEquals("x", m.get("b"));
		assertEquals(Boolean.TRUE, m.get("c"));
		assertTrue(m.containsKey("d"));
		assertNull(m.get("d"));
	}

	@Test
	void comentarioDeLinea() {
		String texto = "// cabecera" + NL + j("{'a':1, // uno") + NL + j("'b':2} // fin");
		Map<String, Object> m = mapa(JsoncPuro.analizar(texto));
		assertEquals(Long.valueOf(1), m.get("a"));
		assertEquals(Long.valueOf(2), m.get("b"));
	}

	@Test
	void comentarioDeLineaConRetornoDeCarro() {
		String texto = "// x" + (char) 13 + (char) 10 + "[1]";
		assertEquals(Arrays.asList(Long.valueOf(1)), lista(JsoncPuro.analizar(texto)));
	}

	@Test
	void comentarioDeBloque() {
		Object o = JsoncPuro.analizar(j("/* ini */ {'a' /* medio */ : /* otro */ 1} /* fin */"));
		assertEquals(Long.valueOf(1), mapa(o).get("a"));
	}

	// PENDIENTE_PRUEBAS
}
