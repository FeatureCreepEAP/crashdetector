package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas del motor JSON en Java puro, sin dependencias externas.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.json.JsonPuro"}, nota = "Lector y escritor JSON en Java puro")
class PruebaJsonPuro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;

	private final JsonPuro motor = new JsonPuro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Convierte comillas simples en dobles para escribir JSON legible en las pruebas. */
	private static String j(String texto) {
		return texto.replace('\'', COMILLA);
	}

	private Json.Nodo leer(String texto) {
		return motor.leer(j(texto));
	}

	@Test
	void nombreDelMotor() throws Exception {
		assertEquals("json-puro", motor.nombre());
	}

	@Test
	void leerObjetoSimple() throws Exception {
		Json.Nodo n = leer("{'a':1,'b':'x','c':true,'d':null}");
		assertTrue(n.esObjeto());
		assertEquals(Arrays.asList("a", "b", "c", "d"), n.claves());
		assertEquals(1, n.obtener("a").comoEntero());
		assertEquals("x", n.obtener("b").comoCadena());
		assertTrue(n.obtener("c").comoBooleano());
		assertNull(n.obtener("d").comoCadena());
	}

	@Test
	void leerYEscribirAnidadoConservaElOrden() throws Exception {
		String original = j("{'z':[1,2,{'b':null}],'a':'x','m':{'k':false}}");
		Json.Nodo n = motor.leer(original);
		assertEquals(original, motor.escribir(n));
	}

	@Test
	void toleraEspaciosYSaltosDeLinea() throws Exception {
		Json.Nodo n = leer(" \n\t{ 'a' : [ 1 , 2 ] }\r\n ");
		assertEquals(2, n.obtener("a").tamano());
		assertEquals(2, n.obtener("a").en(1).comoEntero());
	}

	@Test
	void leerEscapesDeCadena() throws Exception {
		String json = "'a" + BARRA + "nb" + BARRA + "u0041" + BARRA + COMILLA + BARRA + BARRA + BARRA + "/'";
		Json.Nodo n = motor.leer(j(json));
		assertEquals("a" + (char) 10 + "bA" + COMILLA + BARRA + "/", n.comoCadena());
	}

	@Test
	void escribirEscapaCaracteresEspeciales() throws Exception {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("k").poner("a" + COMILLA + "b" + (char) 10 + "c" + BARRA + (char) 1);
		String esperado = j("{'k':'a") + BARRA + COMILLA + "b" + BARRA + "nc" + BARRA + BARRA + BARRA + "u0001" + j("'}");
		assertEquals(esperado, motor.escribir(n));
	}

	@Test
	void leerNumeros() throws Exception {
		Json.Nodo n = leer("[1,-2,3.5,1e3,12345678901234567890,0]");
		assertEquals(1L, n.en(0).comoLargo());
		assertEquals(-2, n.en(1).comoEntero());
		assertEquals(3.5, n.en(2).comoDouble(), 0.0);
		assertEquals(1000.0, n.en(3).comoDouble(), 0.0);
		assertTrue(n.en(4).interno instanceof BigInteger);
		assertEquals(0, n.en(5).comoEntero());
	}

	private void rechaza(String texto) {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(j(texto)), texto);
	}

	@Test
	void rechazaNumerosInvalidos() throws Exception {
		String[] casos = {"[01]", "[-]", "[1.]", "[1e]", "[+1]", "[.5]", "[1e+]"};
		for (String caso : casos) {
			rechaza(caso);
		}
	}

	@Test
	void rechazaJsonMalFormado() throws Exception {
		String[] casos = {"[1,]", "{", "[", "{'a'}", "{'a':}", "{'a':1,}", "{a:1}", "'abc", "[1] x", "{} {}", "", "   ", "nul", "tru", "[1 2]"};
		for (String caso : casos) {
			rechaza(caso);
		}
	}

	@Test
	void rechazaEscapesInvalidos() throws Exception {
		rechaza("'a" + BARRA + "x'");
		rechaza("'a" + BARRA + "u12'");
		rechaza("'a" + BARRA + "u12zz'");
		rechaza("'a" + BARRA);
		rechaza("'a" + (char) 10 + "b'");
	}

	@Test
	void textoNuloEsInvalido() throws Exception {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(null));
	}

	@Test
	void limiteDeProfundidad() throws Exception {
		StringBuilder abre = new StringBuilder();
		StringBuilder cierra = new StringBuilder();
		for (int i = 0; i < 600; i++) {
			abre.append('[');
			cierra.append(']');
		}
		rechaza(abre.toString() + cierra.toString());
		StringBuilder abre2 = new StringBuilder();
		StringBuilder cierra2 = new StringBuilder();
		for (int i = 0; i < 100; i++) {
			abre2.append('[');
			cierra2.append(']');
		}
		assertTrue(motor.leer(abre2.toString() + cierra2.toString()).esArreglo());
	}

	@Test
	void leerLiteralesYValoresSueltos() throws Exception {
		assertTrue(motor.leer("true").comoBooleano());
		assertFalse(motor.leer("false").comoBooleano());
		assertNull(motor.leer("null").comoCadena());
		assertEquals(42, motor.leer("42").comoEntero());
		assertEquals("hola", leer("'hola'").comoCadena());
	}

	@Test
	void ponerValoresYEscribir() throws Exception {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		n.obtener("b").poner("x");
		n.obtener("c").poner(true);
		n.obtener("d").poner(2.5);
		n.obtener("e").poner(5L);
		assertEquals(j("{'a':1,'b':'x','c':true,'d':2.5,'e':5}"), motor.escribir(n));
	}

	@Test
	void agregarEnArreglo() throws Exception {
		Json.Nodo arr = motor.leer("[]");
		arr.agregar(1);
		arr.agregar("a");
		arr.agregar(false);
		assertEquals(3, arr.tamano());
		assertEquals(j("[1,'a',false]"), motor.escribir(arr));
	}

	@Test
	void eliminarClaves() throws Exception {
		Json.Nodo n = leer("{'a':1,'b':2}");
		assertTrue(n.eliminar("a"));
		assertFalse(n.eliminar("zz"));
		assertEquals(Arrays.asList("b"), n.claves());
	}

	@Test
	void obtenerAnidadoCreaObjetosIntermedios() throws Exception {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("x").obtener("y").poner(1);
		assertEquals(j("{'x':{'y':1}}"), motor.escribir(n));
	}

	@Test
	void sustituirUnValorExistente() throws Exception {
		Json.Nodo n = leer("{'a':1}");
		n.obtener("a").poner("nuevo");
		assertEquals(j("{'a':'nuevo'}"), motor.escribir(n));
	}

	@Test
	void operacionesConTipoIncorrectoLanzanExcepcion() throws Exception {
		assertThrows(IllegalStateException.class, () -> leer("[1]").obtener("a"));
		assertThrows(IllegalStateException.class, () -> leer("{}").en(0));
		assertThrows(IllegalStateException.class, () -> leer("{}").agregar(1));
		assertThrows(IndexOutOfBoundsException.class, () -> leer("[1]").en(5));
		assertThrows(IllegalStateException.class, () -> leer("'x'").comoEntero());
		assertThrows(IllegalStateException.class, () -> leer("'x'").comoDouble());
		assertThrows(IllegalStateException.class, () -> leer("1").comoBooleano());
	}

	@Test
	void comoCadenaDeUnObjetoEsJson() throws Exception {
		assertEquals(j("{'a':[1,2]}"), leer("{'a':[1,2]}").comoCadena());
	}

	@Test
	void valoresNoFinitosSeEscribenComoNulo() throws Exception {
		Json.Nodo arr = motor.leer("[]");
		arr.agregar(Double.NaN);
		arr.agregar(Double.POSITIVE_INFINITY);
		assertEquals("[null,null]", motor.escribir(arr));
	}

	@Test
	void conservaUnicode() throws Exception {
		String texto = "caf" + (char) 0xe9 + " " + (char) 0x4e2d;
		Json.Nodo n = motor.leer(COMILLA + texto + COMILLA);
		assertEquals(texto, n.comoCadena());
		assertEquals(texto, motor.leer(motor.escribir(n)).comoCadena());
	}

	@Test
	void estructurasVaciasYBytes() throws Exception {
		assertEquals("{}", motor.escribir(motor.leer("{}")));
		assertEquals("[]", motor.escribir(motor.leer("[]")));
		Json.Nodo n = leer("{'k':'v'}");
		assertEquals(j("{'k':'v'}"), new String(n.aBytesUtf8(), "UTF-8"));
		assertNotNull(n.escribir());
	}

	// PLACEHOLDER_PRUEBAS_JSON_PURO
}
