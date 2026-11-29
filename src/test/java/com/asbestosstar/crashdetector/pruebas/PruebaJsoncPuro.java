package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.config.jsonc.JsoncPuro;

/**
 * Pruebas del analizador y escritor JSONC en Java puro, sin dependencias externas.
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.jsonc.JsoncPuro" },
		nota = "Cubre objetos, arreglos, comentarios, comas finales, escapes, numeros, errores con posicion, escritura compacta y bonita, e ida y vuelta de JSONC.")
class PruebaJsoncPuro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char NL = (char) 10;
	private static final char TAB = (char) 9;
	private static final char BOM = (char) 0xFEFF;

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

	/** Analiza esperando un error y lo devuelve para inspeccionar linea y columna. */
	private static JsoncPuro.ErrorJsonc error(String texto) {
		return assertThrows(JsoncPuro.ErrorJsonc.class, () -> JsoncPuro.analizar(texto));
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

	@Test
	void comasFinalesEnObjetoYArreglo() {
		assertEquals(Long.valueOf(1), mapa(JsoncPuro.analizar(j("{'a':1,}"))).get("a"));
		assertEquals(Arrays.asList(Long.valueOf(1), Long.valueOf(2)), lista(JsoncPuro.analizar("[1,2,]")));
	}

	@Test
	void objetosYArreglosAnidados() {
		Map<String, Object> raiz = mapa(JsoncPuro.analizar(j("{'a':{'b':[1,{'c':null}]}}")));
		List<Object> b = lista(mapa(raiz.get("a")).get("b"));
		assertEquals(Long.valueOf(1), b.get(0));
		Map<String, Object> c = mapa(b.get(1));
		assertTrue(c.containsKey("c"));
		assertNull(c.get("c"));
	}

	@Test
	void bomAlInicioSeIgnora() {
		assertEquals(Arrays.asList(Long.valueOf(1)), lista(JsoncPuro.analizar(BOM + "[1]")));
		assertEquals(Long.valueOf(1), mapa(JsoncPuro.analizar(BOM + j("{'a':1}"))).get("a"));
	}

	@Test
	void escapesDeCadena() {
		String texto = j("{'a':'x") + BARRA + "n" + BARRA + "t" + BARRA + "u0041" + BARRA + "/" + BARRA + BARRA
				+ BARRA + COMILLA + COMILLA + "}";
		assertEquals("x" + NL + TAB + "A" + "/" + BARRA + COMILLA, mapa(JsoncPuro.analizar(texto)).get("a"));
	}

	@Test
	void escapesDeControl() {
		String texto = j("{'a':'") + BARRA + "b" + BARRA + "f" + BARRA + "r" + COMILLA + "}";
		String esperado = "" + (char) 8 + (char) 12 + (char) 13;
		assertEquals(esperado, mapa(JsoncPuro.analizar(texto)).get("a"));
	}

	@Test
	void caracterDeControlSinEscaparFalla() {
		String texto = "[" + COMILLA + "a" + (char) 1 + "b" + COMILLA + "]";
		assertTrue(error(texto).getMessage().indexOf("Caracter de control sin escapar en la cadena") == 0);
	}

	@Test
	void erroresDeSecuenciaUnicode() {
		assertTrue(error(j("{'a':'") + BARRA + "u0").getMessage()
				.indexOf("Secuencia unicode incompleta") == 0);
		assertTrue(error(j("{'a':'") + BARRA + "uZZZZ" + j("'}")).getMessage()
				.indexOf("Digito hexadecimal invalido en secuencia unicode") == 0);
	}

	@Test
	void secuenciaDeEscapeInvalidaFalla() {
		assertTrue(error(j("{'a':'") + BARRA + "q'}").getMessage()
				.indexOf("Secuencia de escape invalida") == 0);
		assertTrue(error(j("{'a':'x}")).getMessage().indexOf("Cadena sin cerrar") == 0);
	}

	@Test
	void numerosEnterosYDecimales() {
		List<Object> l = lista(JsoncPuro.analizar("[0,-12,1.5,-2.5e-2,5000000000]"));
		assertEquals(Long.valueOf(0), l.get(0));
		assertEquals(Long.valueOf(-12), l.get(1));
		assertEquals(Double.valueOf(1.5), l.get(2));
		assertEquals(Double.valueOf(-2.5e-2), l.get(3));
		assertEquals(Long.valueOf(5000000000L), l.get(4));
	}

	@Test
	void erroresDeNumero() {
		assertTrue(error("1.").getMessage().indexOf("Se esperaban digitos tras el punto decimal") == 0);
		assertTrue(error("1e").getMessage().indexOf("Se esperaban digitos en el exponente") == 0);
	}

	@Test
	void comentarioDeBloqueSinCerrarFalla() {
		assertTrue(error("/* x").getMessage().indexOf("Comentario de bloque sin cerrar") == 0);
	}

	@Test
	void documentoVacioFalla() {
		assertTrue(error("").getMessage().indexOf("Documento vacio") == 0);
		assertTrue(error("  " + NL + "\t").getMessage().indexOf("Documento vacio") == 0);
	}

	@Test
	void textoNuloFalla() {
		assertTrue(error(null).getMessage().indexOf("Texto nulo") == 0);
	}

	@Test
	void contenidoSobranteFalla() {
		assertTrue(error("1 2").getMessage().indexOf("Contenido sobrante") == 0);
		assertTrue(error(j("{} {}")).getMessage().indexOf("Contenido sobrante") == 0);
	}

	@Test
	void erroresDeEstructura() {
		assertTrue(error("{a:1}").getMessage().indexOf("Se esperaba una clave entre comillas") == 0);
		assertTrue(error(j("{'a' 1}")).getMessage().indexOf("Se esperaba ':' tras la clave") == 0);
		assertTrue(error(j("{'a':1 'b':2}")).getMessage().indexOf("Se esperaba ',' o '}'") == 0);
		assertTrue(error(j("{'a':1")).getMessage().indexOf("Objeto sin cerrar") == 0);
		assertTrue(error("[1").getMessage().indexOf("Arreglo sin cerrar") == 0);
		assertTrue(error("[1 2]").getMessage().indexOf("Se esperaba ',' o ']'") == 0);
	}

	@Test
	void erroresLlevanLineaYColumna() {
		JsoncPuro.ErrorJsonc e = error("[" + NL + "1," + NL + "@]");
		assertEquals(3, e.linea());
		assertEquals(1, e.columna());
		assertTrue(e.getMessage().indexOf(" (linea 3, columna 1)") > 0);
	}

	@Test
	void escrituraCompacta() {
		assertEquals("{" + COMILLA + "a" + COMILLA + ":1}",
				JsoncPuro.escribir(JsoncPuro.analizar(j("{'a':1}"))));
		assertEquals("[1,2]", JsoncPuro.escribir(Arrays.asList(Long.valueOf(1), Long.valueOf(2))));
		assertEquals("{}", JsoncPuro.escribir(JsoncPuro.analizar("{}")));
		assertEquals("[]", JsoncPuro.escribir(new ArrayList<Object>()));
		assertEquals("1.0", JsoncPuro.escribir(Double.valueOf(1.0d)));
		assertEquals("null", JsoncPuro.escribir(Double.valueOf(Double.NaN)));
		assertEquals("null", JsoncPuro.escribir(Double.valueOf(Double.POSITIVE_INFINITY)));
	}

	@Test
	void escrituraBonita() {
		String bonito = JsoncPuro.escribir(JsoncPuro.analizar(j("{'a':[1,2],'b':{'c':true}}")), true);
		assertTrue(bonito.indexOf(NL) >= 0);
		assertTrue(bonito.indexOf(TAB) >= 0);
		assertTrue(bonito.indexOf(": ") >= 0);
		Map<String, Object> m = mapa(JsoncPuro.analizar(bonito));
		assertEquals(Arrays.asList(Long.valueOf(1), Long.valueOf(2)), lista(m.get("a")));
		assertEquals(Boolean.TRUE, mapa(m.get("b")).get("c"));
	}

	@Test
	void idaYVuelta() {
		String original = j("{'a':[1,2.5,true,null],'b':{'c':'x'},'d':'y'}");
		String escrito = JsoncPuro.escribir(JsoncPuro.analizar(original));
		assertEquals(original, escrito);
		assertEquals(escrito, JsoncPuro.escribir(JsoncPuro.analizar(escrito)));
	}

}
