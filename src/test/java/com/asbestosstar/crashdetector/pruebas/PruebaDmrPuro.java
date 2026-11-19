package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.dmr.DmrPuro;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas del motor DMR en Java puro, sin dependencias externas.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.dmr.DmrPuro"}, nota = "Lector y escritor DMR en Java puro, texto y binario")
class PruebaDmrPuro {

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char APOSTROFE = (char) 39;

	private final DmrPuro motor = new DmrPuro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Los apostrofes se vuelven comillas dobles. */
	private static String j(String texto) {
		return texto.replace(APOSTROFE, COMILLA);
	}

	private Json.Nodo leer(String texto) {
		return motor.leer(j(texto));
	}

	@Test
	void nombreDelMotor() {
		assertEquals("dmr-puro", motor.nombre());
	}

	@Test
	void crearObjetoDevuelveObjetoVacio() {
		Json.Nodo obj = motor.crearObjeto();
		assertTrue(obj.esObjeto());
		assertEquals("{}", motor.escribir(obj));
	}

	@Test
	void leerObjetoSimple() {
		Json.Nodo n = leer("{'a' => 1, 'b' => 'x'}");
		assertTrue(n.esObjeto());
		assertEquals(1L, n.obtener("a").comoLargo());
		assertEquals("x", n.obtener("b").comoCadena());
	}

	@Test
	void leerListaSimple() {
		Json.Nodo n = leer("[1, 2, 3]");
		assertTrue(n.esArreglo());
		assertEquals(3, n.tamano());
		assertEquals(2, n.en(1).comoEntero());
	}

	@Test
	void leerBooleanos() {
		Json.Nodo n = leer("{'t' => true, 'f' => false}");
		assertTrue(n.obtener("t").comoBooleano());
		assertEquals(false, n.obtener("f").comoBooleano());
	}

	@Test
	void leerUndefinedComoNulo() {
		assertNull(leer("undefined").interno);
	}

	@Test
	void leerLongConSufijo() {
		Json.Nodo n = leer("{'n' => 5000000000L, 'm' => 7L}");
		assertEquals(5000000000L, n.obtener("n").comoLargo());
		assertEquals(7L, n.obtener("m").comoLargo());
	}

	@Test
	void leerDouble() {
		assertEquals(1.5, leer("{'d' => 1.5}").obtener("d").comoDouble(), 0.0);
	}

	@Test
	void leerBigInteger() {
		Json.Nodo n = leer("big integer 123456789012345678901234567890");
		assertEquals(new BigInteger("123456789012345678901234567890"), n.interno);
	}

	@Test
	void leerBigDecimal() {
		assertEquals(new BigDecimal("1.25"), leer("big decimal 1.25").interno);
	}

	@Test
	void leerExpression() {
		assertEquals("abc", leer("expression 'abc'").interno);
	}

	@Test
	void leerPropiedad() {
		Json.Nodo n = leer("('clave' => 5)");
		assertTrue(n.esObjeto());
		assertEquals(5L, n.obtener("clave").comoLargo());
	}

	@Test
	void leerEscapesDeCadena() {
		String texto = "'a" + BARRA + "nb" + BARRA + "t" + BARRA + COMILLA + "c" + BARRA + BARRA + "'";
		Json.Nodo n = motor.leer(j(texto));
		assertEquals("a" + (char) 10 + "b" + (char) 9 + COMILLA + "c" + BARRA, n.interno);
	}

	@Test
	void leerEscapeUnicode() {
		assertEquals("A", leer("'" + BARRA + "u0041'").interno);
	}

	@Test
	void escribirUsaFlechaDeDmr() {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		String texto = motor.escribir(n);
		assertTrue(texto.contains("=>"));
		assertTrue(texto.contains(COMILLA + "a" + COMILLA));
	}

	@Test
	void escribirObjetoYListaVacios() {
		assertEquals("{}", motor.escribir(motor.crearObjeto()).trim());
		assertEquals("[]", motor.escribir(leer("[]")).trim());
	}

	@Test
	void escribirNuloComoUndefined() {
		String texto = motor.escribir(leer("{'a' => undefined}"));
		assertTrue(texto.contains("undefined"));
	}

	@Test
	void escribirBigIntegerYSufijoLong() {
		String texto = motor.escribir(leer("{'a' => big integer 99999999999999999999, 'b' => 5000000000L}"));
		assertTrue(texto.contains("big integer 99999999999999999999"));
		assertTrue(texto.contains("5000000000L"));
	}

	@Test
	void escribirBigDecimalHaceViajeCompleto() {
		Json.Nodo a = leer("{'a' => big decimal 1.25}");
		String texto = motor.escribir(a);
		assertTrue(texto.contains("big decimal"));
		assertEquals(a.interno, motor.leer(texto).interno);
	}

	@Test
	void viajeCompletoTextoNodoTexto() {
		Json.Nodo n1 = leer("{'s' => 'hola', 'n' => 1, 'd' => 2.5, 'b' => true, 'l' => [1, 2, 3], 'o' => {'x' => undefined}}");
		Json.Nodo n2 = motor.leer(motor.escribir(n1));
		assertEquals(n1.interno, n2.interno);
	}

	@Test
	void escribirEscapesHaceViajeCompleto() {
		String valor = "a" + COMILLA + "b" + BARRA + "c" + (char) 10 + "d" + (char) 9;
		Json.Nodo n = motor.crearObjeto();
		n.obtener("k").poner(valor);
		Json.Nodo r = motor.leer(motor.escribir(n));
		assertEquals(valor, r.obtener("k").comoCadena());
	}

	@Test
	void escribirIndentaConCuatroEspacios() {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		String texto = motor.escribir(n);
		assertTrue(texto.indexOf((char) 10) >= 0);
		assertTrue(texto.contains("    " + COMILLA + "a" + COMILLA));
	}

	@Test
	void apiDeNodoPonerAgregarYEscribir() {
		Json.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		n.obtener("b").poner("x");
		assertEquals(motor.escribir(n), n.escribir());
		Json.Nodo lista = leer("[]");
		lista.agregar(1);
		lista.agregar("x");
		assertEquals(2, motor.leer(motor.escribir(lista)).tamano());
	}

	@Test
	void leerCaeEnJsonSiNoEsDmr() {
		Json.Nodo n = leer("{'a': 1}");
		assertEquals(1L, n.obtener("a").comoLargo());
	}

	@Test
	void leerJsonYEscribirJson() {
		Json.Nodo n = motor.leerJson(j("{'a': [1, 2]}"));
		assertEquals(2, n.obtener("a").tamano());
		String json = motor.escribirJson(n);
		assertTrue(json.contains(COMILLA + "a" + COMILLA));
		assertTrue(!json.contains("=>"));
	}

	@Test
	void leerJsonInvalidoLanzaExcepcion() {
		assertThrows(IllegalStateException.class, () -> motor.leerJson("{{{"));
	}

	@Test
	void leerNuloLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(null));
	}

	@Test
	void leerTextoInvalidoLanzaExcepcion() {
		assertThrows(IllegalStateException.class, () -> leer("{'a' => "));
		assertThrows(IllegalStateException.class, () -> leer("{'a' => 1"));
		assertThrows(IllegalStateException.class, () -> leer("[1, 2"));
		assertThrows(IllegalStateException.class, () -> leer("'abc"));
	}

	private Json.Nodo nodoCompleto() {
		return leer("{'s' => 'x', 'l' => 5, 'd' => 1.5, 'b' => false, 'n' => undefined, 'bi' => big integer 99999999999999999999, 'bd' => big decimal 1.25, 'li' => [1, 'a']}");
	}

	@Test
	void binarioHaceViajeCompleto() {
		Json.Nodo n = nodoCompleto();
		byte[] bytes = motor.escribirBytes(n);
		assertEquals('D', bytes[0]);
		assertEquals(1, bytes[4]);
		assertEquals(n.interno, motor.leerBytes(bytes).interno);
	}

	@Test
	void binarioConMagiaIncorrectaFalla() {
		byte[] bytes = motor.escribirBytes(nodoCompleto());
		bytes[0] = 'X';
		final byte[] malos = bytes;
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(malos));
	}

	@Test
	void binarioConVersionIncorrectaFalla() {
		byte[] bytes = motor.escribirBytes(nodoCompleto());
		bytes[4] = 2;
		final byte[] malos = bytes;
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(malos));
	}

	@Test
	void binarioTruncadoFalla() {
		byte[] bytes = motor.escribirBytes(nodoCompleto());
		final byte[] cortos = Arrays.copyOf(bytes, bytes.length - 1);
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(cortos));
	}

	@Test
	void binarioConDatosSobrantesFalla() {
		byte[] bytes = motor.escribirBytes(nodoCompleto());
		final byte[] largos = Arrays.copyOf(bytes, bytes.length + 1);
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(largos));
	}

	@Test
	void binarioNuloOEtiquetaDesconocidaFalla() {
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(null));
		final byte[] raro = new byte[] { 'D', 'M', 'R', 'P', 1, 99 };
		assertThrows(IllegalStateException.class, () -> motor.leerBytes(raro));
	}
}
