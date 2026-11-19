package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.toml.Toml;
import com.asbestosstar.crashdetector.config.toml.TomlPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del motor TOML en Java puro (sin dependencias externas).
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.toml.TomlPuro" },
		nota = "Cubre escalares, tablas, arreglos, cadenas, numeros, fechas, escritura, ida y vuelta y errores del motor TOML puro.")
class PruebaTomlPuro {

	private static final String NL = String.valueOf((char) 10);
	private static final String Q = String.valueOf((char) 34);
	private static final String B = String.valueOf((char) 92);
	private static final String AB = "[";
	private static final String CE = "]";

	private final TomlPuro motor = new TomlPuro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void nombreDelMotor() {
		assertEquals("toml-puro", motor.nombre());
	}

	@Test
	void leerEscalaresBasicos() {
		Toml.Nodo n = motor.leer("a = 1" + NL + "b = " + Q + "hola" + Q + NL + "c = true" + NL + "d = 1.5");
		assertEquals(Arrays.asList("a", "b", "c", "d"), n.claves());
		assertEquals(1L, n.obtener("a").comoLargo());
		assertEquals("hola", n.obtener("b").comoCadena());
		assertTrue(n.obtener("c").comoBooleano());
		assertEquals(1.5, n.obtener("d").comoDouble(), 0.0);
	}

	@Test
	void comentariosSeIgnoran() {
		Toml.Nodo n = motor.leer("# cabecera" + NL + "a = 1 # final" + NL + NL + "b = " + Q + "x # no" + Q);
		assertEquals(1, n.obtener("a").comoEntero());
		assertEquals("x # no", n.obtener("b").comoCadena());
	}

	@Test
	void tablasYTablasAnidadas() {
		Toml.Nodo n = motor.leer(AB + "servidor" + CE + NL + "puerto = 80" + NL + AB + "servidor.ssl" + CE + NL + "activo = true");
		assertEquals(80, n.obtener("servidor").obtener("puerto").comoEntero());
		assertTrue(n.obtener("servidor").obtener("ssl").obtener("activo").comoBooleano());
	}

	@Test
	void clavesConPuntos() {
		Toml.Nodo n = motor.leer("a.b.c = 5");
		assertEquals(5, n.obtener("a").obtener("b").obtener("c").comoEntero());
	}

	@Test
	void clavesEntreComillas() {
		Toml.Nodo n = motor.leer(Q + "mi clave" + Q + " = 3");
		assertEquals(3, n.obtener("mi clave").comoEntero());
	}

	@Test
	void arreglosDeTablas() {
		Toml.Nodo n = motor.leer(AB + AB + "mod" + CE + CE + NL + "id = 1" + NL + AB + AB + "mod" + CE + CE + NL + "id = 2");
		Toml.Nodo mods = n.obtener("mod");
		assertTrue(mods.esArreglo());
		assertEquals(2, mods.tamano());
		assertEquals(1, mods.en(0).obtener("id").comoEntero());
		assertEquals(2, mods.en(1).obtener("id").comoEntero());
	}

	@Test
	void tablaEnLinea() {
		Toml.Nodo n = motor.leer("p = { x = 1, y = 2 }");
		assertTrue(n.obtener("p").esObjeto());
		assertEquals(2, n.obtener("p").obtener("y").comoEntero());
	}

	@Test
	void arregloSimpleConComaFinal() {
		Toml.Nodo n = motor.leer("a = " + AB + "1, 2, 3," + CE);
		assertTrue(n.obtener("a").esArreglo());
		assertEquals(3, n.obtener("a").tamano());
		assertEquals(3, n.obtener("a").en(2).comoEntero());
	}

	@Test
	void arregloMultilinea() {
		Toml.Nodo n = motor.leer("a = " + AB + NL + "  1, # uno" + NL + "  2" + NL + CE);
		assertEquals(2, n.obtener("a").tamano());
	}

	@Test
	void cadenaLiteral() {
		Toml.Nodo n = motor.leer("r = 'C:" + B + "dir'");
		assertEquals("C:" + B + "dir", n.obtener("r").comoCadena());
	}

	@Test
	void cadenaConEscapes() {
		Toml.Nodo n = motor.leer("s = " + Q + "a" + B + "nb" + B + "tc" + B + Q + "d" + B + B + "e" + B + "u0041" + Q);
		assertEquals("a" + NL + "b" + (char) 9 + "c" + Q + "d" + B + "eA", n.obtener("s").comoCadena());
	}

	@Test
	void cadenaMultilineaBasica() {
		String q3 = Q + Q + Q;
		Toml.Nodo n = motor.leer("s = " + q3 + NL + "uno" + NL + "dos" + q3);
		assertEquals("uno" + NL + "dos", n.obtener("s").comoCadena());
	}

	@Test
	void cadenaMultilineaBasicaConBarraFinalDeLinea() {
		String q3 = Q + Q + Q;
		Toml.Nodo n = motor.leer("s = " + q3 + "uno " + B + NL + "   dos" + q3);
		assertEquals("uno dos", n.obtener("s").comoCadena());
	}

	@Test
	void cadenaMultilineaLiteral() {
		String c3 = "'''";
		Toml.Nodo n = motor.leer("s = " + c3 + NL + "a" + B + "nb" + NL + "c" + c3);
		assertEquals("a" + B + "nb" + NL + "c", n.obtener("s").comoCadena());
	}

	@Test
	void enterosEnDistintasBases() {
		Toml.Nodo n = motor.leer("h = 0xFF" + NL + "o = 0o17" + NL + "b = 0b101" + NL + "g = 1_000" + NL + "neg = -7" + NL + "pos = +3");
		assertEquals(255L, n.obtener("h").comoLargo());
		assertEquals(15L, n.obtener("o").comoLargo());
		assertEquals(5L, n.obtener("b").comoLargo());
		assertEquals(1000L, n.obtener("g").comoLargo());
		assertEquals(-7L, n.obtener("neg").comoLargo());
		assertEquals(3L, n.obtener("pos").comoLargo());
		assertEquals(Long.valueOf(255L), n.obtener("h").interno);
	}

	@Test
	void flotantesEspeciales() {
		Toml.Nodo n = motor.leer("a = 1e3" + NL + "b = inf" + NL + "c = -inf" + NL + "d = nan" + NL + "e = 1_000.5");
		assertEquals(1000.0, n.obtener("a").comoDouble(), 0.0);
		assertEquals(Double.POSITIVE_INFINITY, n.obtener("b").comoDouble(), 0.0);
		assertEquals(Double.NEGATIVE_INFINITY, n.obtener("c").comoDouble(), 0.0);
		assertTrue(Double.isNaN(n.obtener("d").comoDouble()));
		assertEquals(1000.5, n.obtener("e").comoDouble(), 0.0);
	}

	@Test
	void booleanos() {
		Toml.Nodo n = motor.leer("a = true" + NL + "b = false");
		assertTrue(n.obtener("a").comoBooleano());
		assertFalse(n.obtener("b").comoBooleano());
	}

	@Test
	void fechasYHoras() {
		Toml.Nodo n = motor.leer("d = 1979-05-27" + NL + "t = 07:32:00");
		assertTrue(n.obtener("d").interno instanceof TomlPuro.FechaHora);
		assertEquals("1979-05-27", n.obtener("d").comoCadena());
		assertEquals("07:32:00", n.obtener("t").comoCadena());
	}

	@Test
	void erroresLanzanExcepcion() {
		assertThrows(IllegalStateException.class, () -> motor.leer(null));
		assertThrows(IllegalStateException.class, () -> motor.leer("a = "));
		assertThrows(IllegalStateException.class, () -> motor.leer("a = " + AB + "1,"));
		assertThrows(IllegalStateException.class, () -> motor.leer("a = " + Q + "abc"));
	}

	@Test
	void operacionesDeFachada() {
		Toml.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		n.obtener("b").poner("x");
		assertEquals(2, n.tamano());
		assertEquals(1, n.obtener("a").comoEntero());
		assertTrue(n.eliminar("a"));
		assertEquals(1, n.tamano());
		Toml.Nodo lista = motor.crearArreglo();
		lista.agregar("u");
		lista.agregar("v");
		assertEquals(2, lista.tamano());
		assertEquals("v", lista.en(1).comoCadena());
		assertThrows(IllegalStateException.class, () -> n.obtener("b").obtener("z"));
		assertThrows(IllegalStateException.class, () -> n.agregar("q"));
	}

	@Test
	void escribirEscalaresExactos() {
		Toml.Nodo n = motor.crearObjeto();
		n.obtener("a").poner(1);
		assertEquals("a = 1" + NL, n.escribir());
	}

	@Test
	void escribirTablaYArregloDeTablas() {
		Toml.Nodo n = motor.leer("x = 1" + NL + AB + "t" + CE + NL + "y = 2" + NL + AB + AB + "p" + CE + CE + NL + "z = 3");
		String s = n.escribir();
		assertTrue(s.startsWith("x = 1" + NL));
		assertTrue(s.contains(AB + "t" + CE + NL + "y = 2" + NL));
		assertTrue(s.contains(AB + AB + "p" + CE + CE + NL + "z = 3" + NL));
	}

	@Test
	void escribirEscapaCadenas() {
		Toml.Nodo n = motor.crearObjeto();
		n.obtener("a").poner("l1" + NL + "q" + Q + B + "z");
		String s = n.escribir();
		assertTrue(s.contains(B + "n"));
		assertTrue(s.contains(B + Q));
		assertTrue(s.contains(B + B));
		assertEquals("l1" + NL + "q" + Q + B + "z", motor.leer(s).obtener("a").comoCadena());
	}

	@Test
	void idaYVuelta() {
		String origen = "nombre = " + Q + "app" + Q + NL + "n = 5" + NL + "f = 2.5" + NL + "l = " + AB + "1, 2, 3" + CE + NL
				+ AB + "srv" + CE + NL + "host = " + Q + "h" + Q + NL + AB + AB + "srv.p" + CE + CE + NL + "id = 7" + NL;
		Toml.Nodo n = motor.leer(origen);
		Toml.Nodo m = motor.leer(n.escribir());
		assertEquals(n.escribir(), m.escribir());
		assertEquals("app", m.obtener("nombre").comoCadena());
		assertEquals(3, m.obtener("l").tamano());
		assertEquals("h", m.obtener("srv").obtener("host").comoCadena());
		assertEquals(7, m.obtener("srv").obtener("p").en(0).obtener("id").comoEntero());
	}

	@Test
	void arregloRaizSeEscribeComoLista() {
		Toml.Nodo l = motor.crearArreglo();
		l.agregar(1);
		l.agregar(2);
		assertTrue(l.escribir().startsWith("list = " + AB + "1, 2" + CE));
	}

	@Test
	void nombreMotorEstatico() {
		assertTrue(Toml.nombreMotor() != null);
	}

	private static String lin(String... lineas) {
		StringBuilder sb = new StringBuilder();
		for (String l : lineas) {
			sb.append(l).append(NL);
		}
		return sb.toString();
	}

	private void rechaza(String texto) {
		assertThrows(IllegalStateException.class, () -> motor.leer(texto));
	}

	private String mensajeDeError(String texto) {
		try {
			motor.leer(texto);
		} catch (IllegalStateException e) {
			return String.valueOf(e.getMessage());
		}
		return "";
	}

	@Test
	void claveDuplicadaInformaLinea() {
		assertTrue(mensajeDeError(lin("a = 1", "b = 2", "a = 3")).contains("linea 3"));
	}

	@Test
	void tablaRedefinidaInformaLinea() {
		assertTrue(mensajeDeError(lin(AB + "t" + CE, "a = 1", AB + "t" + CE)).contains("linea 3"));
	}

	@Test
	void claveConPuntosRedefinidaEsError() {
		rechaza(lin("a.b = 1", "a = 2"));
		rechaza(lin("a.b = 1", "a.b = 2"));
	}

	@Test
	void tablaEnLineaNoSePuedeExtender() {
		rechaza(lin("a = { x = 1 }", AB + "a.y" + CE));
		rechaza(lin("a = { x = 1 }", "a.z = 2"));
	}

	@Test
	void arregloEstaticoNoSePuedeExtenderComoTablas() {
		rechaza(lin("a = [1]", AB + AB + "a" + CE + CE));
	}

	@Test
	void escapesInvalidosSeRechazan() {
		rechaza("s = " + Q + B + "q" + Q);
		rechaza("s = " + Q + B + "uD800" + Q);
		rechaza("s = " + Q + B + "u12" + Q);
	}

	@Test
	void caracterDeControlEnCadenaSeRechaza() {
		rechaza("s = " + Q + "a" + (char) 1 + "b" + Q);
		rechaza("s = " + Q + "a" + NL + "b" + Q);
	}

	@Test
	void enterosInvalidosSeRechazan() {
		rechaza("a = 012");
		rechaza("a = 1__0");
		rechaza("a = _1");
		rechaza("a = 1_");
		rechaza("a = 0x");
		rechaza("a = +0xFF");
		rechaza("a = 9223372036854775808");
	}

	@Test
	void flotantesInvalidosSeRechazan() {
		rechaza("a = 00.5");
		rechaza("a = 1.");
		rechaza("a = .5");
		rechaza("a = 1e");
		rechaza("a = 1._5");
	}

	@Test
	void fechasYHorasInvalidasSeRechazan() {
		rechaza("a = 2021-02-30");
		rechaza("a = 2021-13-01");
		rechaza("a = 25:00:00");
		rechaza("a = 07:61:00");
		rechaza("a = 2021-02-03T25:00:00Z");
	}

	@Test
	void sintaxisInvalidaSeRechaza() {
		rechaza("a = 1 b = 2");
		rechaza("a 1");
		rechaza("= 1");
		rechaza("a = True");
		rechaza("a = { x = 1, }");
		rechaza("a = " + AB + "1 2" + CE);
	}

	@Test
	void enterosHexOctalYBinario() {
		Toml.Nodo n = motor.leer(lin("a = 0xDEADBEEF", "b = 0xdead_beef", "c = 0o755", "d = 0b1101"));
		assertEquals(0xDEADBEEFL, n.obtener("a").comoLargo());
		assertEquals(0xDEADBEEFL, n.obtener("b").comoLargo());
		assertEquals(493L, n.obtener("c").comoLargo());
		assertEquals(13L, n.obtener("d").comoLargo());
	}

	@Test
	void enterosLimitesYSignos() {
		Toml.Nodo n = motor.leer(lin("a = 9223372036854775807", "b = -9223372036854775808", "c = -0", "d = +0", "e = 1_000", "f = +99"));
		assertEquals(Long.MAX_VALUE, n.obtener("a").comoLargo());
		assertEquals(Long.MIN_VALUE, n.obtener("b").comoLargo());
		assertEquals(0L, n.obtener("c").comoLargo());
		assertEquals(0L, n.obtener("d").comoLargo());
		assertEquals(1000L, n.obtener("e").comoLargo());
		assertEquals(99L, n.obtener("f").comoLargo());
	}

	@Test
	void flotantesInfinitosYNan() {
		Toml.Nodo n = motor.leer(lin("a = inf", "b = +inf", "c = -inf", "d = nan", "e = -nan"));
		assertTrue(n.obtener("a").comoDouble() == Double.POSITIVE_INFINITY);
		assertTrue(n.obtener("b").comoDouble() == Double.POSITIVE_INFINITY);
		assertTrue(n.obtener("c").comoDouble() == Double.NEGATIVE_INFINITY);
		assertTrue(Double.isNaN(n.obtener("d").comoDouble()));
		assertTrue(Double.isNaN(n.obtener("e").comoDouble()));
	}

	@Test
	void flotantesConExponente() {
		Toml.Nodo n = motor.leer(lin("a = 1e-2", "b = 6.626e-34", "c = +1.5", "d = 5e+22", "e = 1_0.2_5"));
		assertEquals(0.01, n.obtener("a").comoDouble(), 0.0);
		assertEquals(6.626e-34, n.obtener("b").comoDouble(), 0.0);
		assertEquals(1.5, n.obtener("c").comoDouble(), 0.0);
		assertEquals(5e22, n.obtener("d").comoDouble(), 0.0);
		assertEquals(10.25, n.obtener("e").comoDouble(), 0.0);
	}

	@Test
	void cadenaConEscapeUnicodeLargo() {
		Toml.Nodo n = motor.leer("s = " + Q + B + "U0001F600" + Q + NL + "t = " + Q + B + "u00E9" + Q);
		assertEquals(new String(Character.toChars(0x1F600)), n.obtener("s").comoCadena());
		assertEquals(String.valueOf((char) 0xE9), n.obtener("t").comoCadena());
	}

	@Test
	void cadenasVacias() {
		Toml.Nodo n = motor.leer("a = " + Q + Q + NL + "b = ''");
		assertEquals("", n.obtener("a").comoCadena());
		assertEquals("", n.obtener("b").comoCadena());
	}

	@Test
	void multilineaBasicaOmiteElPrimerSalto() {
		String q3 = Q + Q + Q;
		Toml.Nodo n = motor.leer("s = " + q3 + NL + "hola" + NL + "mundo" + q3);
		assertEquals("hola" + NL + "mundo", n.obtener("s").comoCadena());
	}

	@Test
	void multilineaBasicaConComillasAlFinal() {
		String q3 = Q + Q + Q;
		assertEquals("a" + Q, motor.leer("s = " + q3 + "a" + q3 + Q).obtener("s").comoCadena());
		assertEquals("a" + Q + Q, motor.leer("s = " + q3 + "a" + q3 + Q + Q).obtener("s").comoCadena());
	}

	@Test
	void multilineaBasicaBarraAlFinalDeLinea() {
		String q3 = Q + Q + Q;
		Toml.Nodo n = motor.leer("s = " + q3 + "a " + B + NL + "   b" + q3);
		assertEquals("a b", n.obtener("s").comoCadena());
	}

	@Test
	void multilineaLiteralNoInterpretaEscapes() {
		Toml.Nodo n = motor.leer("s = '''" + NL + "a" + B + "n" + NL + "b'''");
		assertEquals("a" + B + "n" + NL + "b", n.obtener("s").comoCadena());
	}

	@Test
	void cadenaLiteralConservaBarras() {
		Toml.Nodo n = motor.leer("p = 'C:" + B + "Users" + B + "x'");
		assertEquals("C:" + B + "Users" + B + "x", n.obtener("p").comoCadena());
	}
}
