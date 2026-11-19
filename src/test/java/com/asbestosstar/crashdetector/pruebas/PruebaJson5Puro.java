package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json5.Json5Puro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas del motor JSON5 en Java puro, sin dependencias externas.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.json5.Json5Puro"}, nota = "Lector JSON5 en Java puro")
class PruebaJson5Puro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char APOSTROFE = (char) 39;

	private final Json5Puro motor = new Json5Puro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Apostrofes se vuelven comillas dobles y la tilde se vuelve un apostrofe real. */
	private static String j(String texto) {
		return texto.replace(APOSTROFE, COMILLA).replace('~', APOSTROFE);
	}

	private Json.Nodo leer(String texto) {
		return motor.leer(j(texto));
	}

	@Test
	void nombreDelMotor() {
		assertTrue(motor.nombre().startsWith("json5-puro-sobre-"));
	}

	@Test
	void ignoraComentarios() {
		Json.Nodo n = leer("// linea" + (char) 10 + "{ /* bloque */ 'a': 1, // fin" + (char) 10 + " 'b': 2 }");
		assertEquals(Arrays.asList("a", "b"), n.claves());
		assertEquals(2, n.obtener("b").comoEntero());
	}

	@Test
	void clavesSinComillas() {
		Json.Nodo n = leer("{ alfa: 1, $beta: 2, _gamma3: 3 }");
		assertEquals(Arrays.asList("alfa", "$beta", "_gamma3"), n.claves());
		assertEquals(3, n.obtener("_gamma3").comoEntero());
	}

	@Test
	void comillasSimples() {
		Json.Nodo n = leer("{ ~a~: ~hola~, b: ~con 'doble'~ }");
		assertEquals("hola", n.obtener("a").comoCadena());
		assertEquals("con " + COMILLA + "doble" + COMILLA, n.obtener("b").comoCadena());
	}

	@Test
	void comasFinales() {
		Json.Nodo n = leer("{ a: [1, 2, 3,], b: 4, }");
		assertEquals(Arrays.asList("a", "b"), n.claves());
		assertTrue(n.obtener("a").esArreglo());
		assertEquals(3, n.obtener("a").tamano());
		assertEquals(3, n.obtener("a").en(2).comoEntero());
	}

	@Test
	void numerosHexadecimalesYConSigno() {
		Json.Nodo n = leer("{ a: 0xFF, b: +1, c: -0x10 }");
		assertEquals(255, n.obtener("a").comoEntero());
		assertEquals(1, n.obtener("b").comoEntero());
		assertEquals(-16, n.obtener("c").comoEntero());
	}

	@Test
	void numerosConPuntoAlBorde() {
		Json.Nodo n = leer("{ a: .5, b: 5., c: 1e2 }");
		assertEquals(0.5, n.obtener("a").comoDouble(), 0.0);
		assertEquals(5, n.obtener("b").comoEntero());
		assertEquals(100.0, n.obtener("c").comoDouble(), 0.0);
	}

	@Test
	void infinitoYNanComoCadenas() {
		Json.Nodo n = leer("{ a: Infinity, b: -Infinity, c: NaN }");
		assertEquals("Infinity", n.obtener("a").comoCadena());
		assertEquals("-Infinity", n.obtener("b").comoCadena());
		assertEquals("NaN", n.obtener("c").comoCadena());
	}

	@Test
	void continuacionDeLineaYEscapes() {
		Json.Nodo n = leer("{ a: ~uno" + BARRA + "\ndos~, b: ~" + BARRA + "x41~, c: ~" + BARRA + "u0042~, d: ~x" + BARRA + "ty~ }");
		assertEquals("unodos", n.obtener("a").comoCadena());
		assertEquals("A", n.obtener("b").comoCadena());
		assertEquals("B", n.obtener("c").comoCadena());
		assertEquals("x" + (char) 9 + "y", n.obtener("d").comoCadena());
	}

	@Test
	void estructurasAnidadas() {
		Json.Nodo n = leer("{ a: { b: [ { c: true }, null ] } }");
		Json.Nodo lista = n.obtener("a").obtener("b");
		assertEquals(2, lista.tamano());
		assertTrue(lista.en(0).obtener("c").comoBooleano());
	}

	@Test
	void documentoVacioONuloDaObjetoVacio() {
		assertTrue(leer("").esObjeto());
		assertTrue(motor.leer(null).esObjeto());
		assertEquals(0, leer("   // nada").claves().size());
	}

	@Test
	void objetoSinCerrarFalla() {
		assertThrows(RuntimeException.class, () -> leer("{ a: 1"));
	}

	@Test
	void numeroInvalidoFalla() {
		assertThrows(RuntimeException.class, () -> leer("{ a: 0x }"));
	}

	@Test
	void profundidadExcesivaFalla() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 600; i++) {
			sb.append('[');
		}
		final String texto = sb.toString();
		assertThrows(RuntimeException.class, () -> motor.leer(texto));
	}

	@Test
	void crearYEscribirObjeto() {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(7);
		String texto = motor.escribir(n);
		assertEquals(7, motor.leer(texto).obtener("a").comoEntero());
	}

	@Test
	void espaciosUnicodeDeJson5() {
		String texto = "" + (char) 0xFEFF + "{ a:" + (char) 0xA0 + "1," + (char) 0x2028 + "b:" + (char) 0x2029 + "2 }";
		Json.Nodo n = leer(texto);
		assertEquals(1, n.obtener("a").comoEntero());
		assertEquals(2, n.obtener("b").comoEntero());
	}

	@Test
	void clavesConEscapeUnicodeYLetrasUnicode() {
		Json.Nodo n = leer("{ " + BARRA + "u0061b: 1, " + (char) 0xF1 + "and" + (char) 0xFA + ": 2 }");
		assertEquals(1, n.obtener("ab").comoEntero());
		assertEquals(2, n.obtener("" + (char) 0xF1 + "and" + (char) 0xFA).comoEntero());
	}

	@Test
	void escapesVerticalRetrocesoFormaYNulo() {
		Json.Nodo n = leer("{ a: ~" + BARRA + "v" + BARRA + "b" + BARRA + "f" + BARRA + "0~ }");
		assertEquals("" + (char) 11 + (char) 8 + (char) 12 + (char) 0, n.obtener("a").comoCadena());
	}

	@Test
	void octalEnCadenaFalla() {
		assertThrows(RuntimeException.class, () -> leer("{ a: ~" + BARRA + "01~ }"));
	}

	@Test
	void ceroInicialEnNumeroFalla() {
		assertThrows(RuntimeException.class, () -> leer("{ a: 01 }"));
	}

	@Test
	void escrituraClavesSinComillasSoloSiEsIdentificador() {
		String s = motor.escribir(leer("{ alfa: 1, 'a-b': 2, '1x': 3, $d: 4 }"));
		assertTrue(s.contains("alfa: 1"));
		assertTrue(s.contains("$d: 4"));
		assertTrue(s.contains(COMILLA + "a-b" + COMILLA + ": 2"));
		assertTrue(s.contains(COMILLA + "1x" + COMILLA + ": 3"));
	}

	@Test
	void escrituraEligeLaComillaConMenosEscapes() {
		String conDobles = motor.escribir(leer("{ a: ~di 'hola'~ }"));
		assertTrue(conDobles.contains("a: " + APOSTROFE + "di " + COMILLA + "hola" + COMILLA + APOSTROFE));
		String conSimple = motor.escribir(leer("{ a: 'it~s' }"));
		assertTrue(conSimple.contains("a: " + COMILLA + "it" + APOSTROFE + "s" + COMILLA));
		String empate = motor.escribir(motor.leer("{ a: " + COMILLA + "x" + BARRA + COMILLA + "y" + APOSTROFE + "z" + COMILLA + " }"));
		assertTrue(empate.contains("a: " + COMILLA + "x" + BARRA + COMILLA + "y" + APOSTROFE + "z" + COMILLA));
	}

	@Test
	void escrituraInfinitoYNanSinComillas() {
		String s = motor.escribir(leer("{ a: Infinity, b: -Infinity, c: NaN }"));
		assertTrue(s.contains("a: Infinity"));
		assertTrue(s.contains("b: -Infinity"));
		assertTrue(s.contains("c: NaN"));
		assertTrue(s.indexOf(COMILLA) < 0 && s.indexOf(APOSTROFE) < 0);
	}

	@Test
	void escrituraIndentadaYCompacta() {
		Json.Nodo n = leer("{ a: [1, 2], b: {} }");
		String s = motor.escribir(n);
		String[] lineas = s.split(String.valueOf((char) 10));
		assertTrue(lineas.length > 3);
		assertEquals("{", lineas[0]);
		assertTrue(Character.isWhitespace(lineas[1].charAt(0)));
		assertEquals("{a:[1,2],b:{}}", motor.escribir(n, ""));
	}

	@Test
	void hexadecimalMayusculasYSignoMasConInfinito() {
		Json.Nodo n = leer("{ a: 0XaB, b: +Infinity, c: +.5e1 }");
		assertEquals(171, n.obtener("a").comoEntero());
		assertEquals(5.0, n.obtener("c").comoDouble(), 0.0);
		assertEquals("Infinity", n.obtener("b").comoCadena());
	}

	@Test
	void escrituraEscapaControlesYSeparadoresUnicode() {
		Json.Nodo n = leer("{ a: 1 }");
		String valor = "x" + (char) 10 + "y" + (char) 0 + "z" + (char) 0x2028 + (char) 1;
		n.obtener("a").poner(valor);
		String s = motor.escribir(n);
		assertTrue(s.contains(BARRA + "n"));
		assertTrue(s.contains(BARRA + "0"));
		assertTrue(s.contains(BARRA + "u2028"));
		assertTrue(s.contains(BARRA + "x01"));
		assertEquals(valor, motor.leer(s).obtener("a").comoCadena());
	}

	@Test
	void idaYVueltaDocumentoComplejo() {
		String nl = String.valueOf((char) 10);
		String texto = "// comentario" + nl + "{ /* bloque */ a: [1, 0x10, ~dos~, 'tres', true, null,]," + nl
				+ " ~b-c~: [Infinity, -Infinity, NaN]," + nl + " d: ~linea1" + BARRA + nl + "linea2~ }";
		Json.Nodo primero = leer(texto);
		String escrito = motor.escribir(primero);
		Json.Nodo segundo = motor.leer(escrito);
		assertEquals(Json.escribir(primero), Json.escribir(segundo));
		assertEquals(escrito, motor.escribir(segundo));
		assertEquals("linea1linea2", segundo.obtener("d").comoCadena());
	}

	@Test
	void comasFinalesEnObjetosYArreglos() {
		Json.Nodo n = leer("{ a: [1, 2,], b: { c: 3, }, }");
		assertEquals(3, n.obtener("b").obtener("c").comoEntero());
	}

	@Test
	void errorIndicaNumeroDeLinea() {
		String nl = String.valueOf((char) 10);
		RuntimeException e = assertThrows(RuntimeException.class, () -> leer("{" + nl + " a: 1," + nl + " b: @ }"));
		assertTrue(e.getMessage().contains("linea 3"), e.getMessage());
	}

	@Test
	void errorLineaConCrLf() {
		String crlf = "" + (char) 13 + (char) 10;
		RuntimeException e = assertThrows(RuntimeException.class, () -> leer("{" + crlf + " a: 1," + crlf + " b: @ }"));
		assertTrue(e.getMessage().contains("linea 3"), e.getMessage());
	}

	@Test
	void escrituraCompactaConComillaForzadaYClavesCitadas() {
		Json.Nodo n = leer("{ a: ~x~, 'b c': 1 }");
		assertEquals("{a:" + APOSTROFE + "x" + APOSTROFE + "," + APOSTROFE + "b c" + APOSTROFE + ":1}", motor.escribir(n, "", APOSTROFE, false));
		assertEquals("{" + COMILLA + "a" + COMILLA + ":" + COMILLA + "x" + COMILLA + "," + COMILLA + "b c" + COMILLA + ":1}", motor.escribir(n, "", COMILLA, true));
	}

	@Test
	void escrituraComillaInvalidaFalla() {
		Json.Nodo n = leer("{}");
		assertThrows(IllegalArgumentException.class, () -> motor.escribir(n, "", 'x', false));
	}

	@Test
	void escrituraPalabraReservadaComoClaveSinComillas() {
		assertEquals("{true:1," + COMILLA + "a b" + COMILLA + ":2}", motor.escribir(leer("{ 'true': 1, 'a b': 2 }"), ""));
	}

	@Test
	void escrituraConSangriaDeTabulador() {
		String nl = String.valueOf((char) 10);
		String tab = String.valueOf((char) 9);
		String esperado = "{" + nl + tab + "a: [" + nl + tab + tab + "1" + nl + tab + "]" + nl + "}";
		assertEquals(esperado, motor.escribir(leer("{ a: [1] }"), tab));
	}

	@Test
	void errorCadenaSinCerrarYComentarioSinCerrar() {
		assertThrows(RuntimeException.class, () -> leer("{ a: ~hola }"));
		assertThrows(RuntimeException.class, () -> leer("{ a: 1 /* sin cerrar }"));
	}
}
