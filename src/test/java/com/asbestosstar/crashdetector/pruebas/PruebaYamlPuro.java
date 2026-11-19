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
import com.asbestosstar.crashdetector.config.yaml.Yaml;
import com.asbestosstar.crashdetector.config.yaml.YamlPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del motor YAML en Java puro (sin dependencias externas).
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.yaml.YamlPuro" },
		nota = "Cubre escalares, mapas, listas, estilo de flujo, bloques literales, comentarios, escritura, ida y vuelta y errores del motor YAML puro.")
class PruebaYamlPuro {

	private static final String NL = String.valueOf((char) 10);
	private static final String Q = String.valueOf((char) 34);
	private static final String B = String.valueOf((char) 92);
	private static final String T = String.valueOf((char) 9);

	private final YamlPuro motor = new YamlPuro();

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Une las lineas con salto de linea, sin salto final. */
	private static String unir(String... lineas) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < lineas.length; i++) {
			if (i > 0) {
				sb.append(NL);
			}
			sb.append(lineas[i]);
		}
		return sb.toString();
	}

	@Test
	void nombreDelMotor() {
		assertEquals("yaml-puro", motor.nombre());
	}

	@Test
	void escalaresSeTipan() {
		Yaml.Nodo r = motor.leer(unir("a: 1", "b: hola", "c: true", "d: 1.5", "e: ~", "f: null", "g: False"));
		assertEquals(Integer.valueOf(1), r.obtener("a").interno);
		assertEquals("hola", r.obtener("b").interno);
		assertEquals(Boolean.TRUE, r.obtener("c").interno);
		assertEquals(Double.valueOf(1.5), r.obtener("d").interno);
		assertNull(r.obtener("e").interno);
		assertNull(r.obtener("f").interno);
		assertEquals(Boolean.FALSE, r.obtener("g").interno);
		assertEquals(7, r.claves().size());
	}

	@Test
	void numerosEspeciales() {
		Yaml.Nodo r = motor.leer(unir("a: 12345678901", "b: 123456789012345678901234567890", "c: 0x1F", "d: 0o17",
				"e: -5", "f: 1e3", "g: .inf", "h: -.inf", "i: .nan"));
		assertEquals(Long.valueOf(12345678901L), r.obtener("a").interno);
		assertEquals(new BigInteger("123456789012345678901234567890"), r.obtener("b").interno);
		assertEquals(Integer.valueOf(31), r.obtener("c").interno);
		assertEquals(Integer.valueOf(15), r.obtener("d").interno);
		assertEquals(Integer.valueOf(-5), r.obtener("e").interno);
		assertEquals(Double.valueOf(1000.0), r.obtener("f").interno);
		assertEquals(Double.valueOf(Double.POSITIVE_INFINITY), r.obtener("g").interno);
		assertEquals(Double.valueOf(Double.NEGATIVE_INFINITY), r.obtener("h").interno);
		assertTrue(((Double) r.obtener("i").interno).isNaN());
	}

	@Test
	void textoParecidoANumeroQuedaComoCadena() {
		Yaml.Nodo r = motor.leer(unir("a: 1.2.3", "b: 12abc", "c: 0x", "d: url://x.org:80/p"));
		assertEquals("1.2.3", r.obtener("a").interno);
		assertEquals("12abc", r.obtener("b").interno);
		assertEquals("0x", r.obtener("c").interno);
		assertEquals("url://x.org:80/p", r.obtener("d").interno);
	}

	@Test
	void cadenasEntreComillas() {
		Yaml.Nodo r = motor.leer(unir("a: 'it''s'", "b: " + Q + "x" + B + "ty" + B + "n" + Q, "c: " + Q + "123" + Q,
				"d: 'true'", "e: " + Q + B + "u0041" + B + "x42" + Q, "f: 'x # y'", Q + "a b" + Q + ": 1"));
		assertEquals("it's", r.obtener("a").interno);
		assertEquals("x" + T + "y" + NL, r.obtener("b").interno);
		assertEquals("123", r.obtener("c").interno);
		assertEquals("true", r.obtener("d").interno);
		assertEquals("AB", r.obtener("e").interno);
		assertEquals("x # y", r.obtener("f").interno);
		assertEquals(Integer.valueOf(1), r.obtener("a b").interno);
	}

	@Test
	void mapaAnidado() {
		Yaml.Nodo r = motor.leer(unir("a:", "  b:", "    c: 1", "  d: x", "e: 2"));
		assertEquals(Integer.valueOf(1), r.obtener("a").obtener("b").obtener("c").interno);
		assertEquals("x", r.obtener("a").obtener("d").interno);
		assertEquals(Arrays.asList("a", "e"), r.claves());
	}

	@Test
	void listaEnLaRaiz() {
		Yaml.Nodo r = motor.leer(unir("- 1", "- dos", "- true"));
		assertTrue(r.esArreglo());
		assertEquals(3, r.tamano());
		assertEquals(Integer.valueOf(1), r.en(0).interno);
		assertEquals("dos", r.en(1).interno);
		assertEquals(Boolean.TRUE, r.en(2).interno);
	}

	@Test
	void listaDeMapas() {
		Yaml.Nodo r = motor.leer(unir("l:", "  - a: 1", "    b: 2", "  - a: 3"));
		Yaml.Nodo l = r.obtener("l");
		assertEquals(2, l.tamano());
		assertEquals(Integer.valueOf(2), l.en(0).obtener("b").interno);
		assertEquals(Integer.valueOf(3), l.en(1).obtener("a").interno);
	}

	@Test
	void estiloDeFlujo() {
		Yaml.Nodo r = motor.leer(unir("a: [1, 2, 3]", "b: {x: 1, y: dos}", "c: []", "d: {}"));
		assertEquals(3, r.obtener("a").tamano());
		assertEquals(Integer.valueOf(3), r.obtener("a").en(2).interno);
		assertEquals(Arrays.asList("x", "y"), r.obtener("b").claves());
		assertEquals("dos", r.obtener("b").obtener("y").interno);
		assertTrue(r.obtener("c").esArreglo());
		assertEquals(0, r.obtener("c").tamano());
		assertTrue(r.obtener("d").esObjeto());
	}

	@Test
	void estiloDeFlujoAnidado() {
		Yaml.Nodo r = motor.leer("a: [[1, 2], {k: v}, 'x, y']");
		Yaml.Nodo a = r.obtener("a");
		assertEquals(2, a.en(0).tamano());
		assertEquals("v", a.en(1).obtener("k").interno);
		assertEquals("x, y", a.en(2).interno);
	}

	@Test
	void bloquesLiteralYPlegado() {
		Yaml.Nodo r = motor.leer(unir("t: |", "  l1", "  l2", "p: >", "  a", "  b", "s: |-", "  l1", "  l2", "u: 5"));
		assertEquals("l1" + NL + "l2" + NL, r.obtener("t").interno);
		assertEquals("a b" + NL, r.obtener("p").interno);
		assertEquals("l1" + NL + "l2", r.obtener("s").interno);
		assertEquals(Integer.valueOf(5), r.obtener("u").interno);
	}

	@Test
	void comentariosSeIgnoran() {
		Yaml.Nodo r = motor.leer(unir("# inicio", "a: 1 # fin", "", "b: 2", "# final"));
		assertEquals(Integer.valueOf(1), r.obtener("a").interno);
		assertEquals(Integer.valueOf(2), r.obtener("b").interno);
		assertEquals(2, r.claves().size());
	}

	@Test
	void inicioDeDocumentoSeAcepta() {
		Yaml.Nodo r = motor.leer(unir("---", "a: 1"));
		assertEquals(Integer.valueOf(1), r.obtener("a").interno);
	}

	@Test
	void textoVacioDaObjetoVacio() {
		assertTrue(motor.leer("").esObjeto());
		assertEquals(0, motor.leer(null).tamano());
	}

	@Test
	void erroresDeSintaxis() {
		IllegalStateException e = assertThrows(IllegalStateException.class,
				() -> motor.leer("a: " + Q + "abc"));
		assertNotNull(e.getCause());
		assertTrue(e.getCause().getMessage().contains("linea"));
		assertThrows(IllegalStateException.class, () -> motor.leer(unir("a: &x 1", "b: *x")));
		assertThrows(IllegalStateException.class, () -> motor.leer("a:" + NL + T + "b: 1"));
		assertThrows(IllegalStateException.class, () -> motor.leer(unir("a: 1", "---", "b: 2")));
	}

	@Test
	void operacionesDeNodo() {
		Yaml.Nodo r = motor.leer(unir("a: 1", "b: 2", "l:", "  - x", "  - y"));
		assertTrue(r.esObjeto());
		assertFalse(r.esArreglo());
		assertEquals(Arrays.asList("a", "b", "l"), r.claves());
		assertEquals(3, r.tamano());
		assertTrue(r.eliminar("a"));
		assertFalse(r.eliminar("zz"));
		assertEquals(2, r.obtener("l").tamano());
		assertEquals("y", r.obtener("l").en(1).comoCadena());
		assertNull(r.obtener("no").comoCadena());
	}

	@Test
	void conversionesNumericasYBooleanas() {
		Yaml.Nodo r = motor.leer(unir("n: ' 42 '", "d: 2.5", "b: true", "s: abc"));
		assertEquals(42, r.obtener("n").comoEntero());
		assertEquals(42L, r.obtener("n").comoLargo());
		assertEquals(2.5, r.obtener("d").comoDouble(), 0.0);
		assertTrue(r.obtener("b").comoBooleano());
		assertThrows(NumberFormatException.class, () -> r.obtener("s").comoEntero());
	}

	@Test
	void erroresDeTipoEnNodos() {
		Yaml.Nodo r = motor.leer(unir("a: 1", "l:", "  - x"));
		assertThrows(IllegalStateException.class, () -> r.obtener("a").obtener("x"));
		assertThrows(IllegalStateException.class, () -> r.agregar("x"));
		assertThrows(IllegalStateException.class, () -> r.en(0));
		assertThrows(IllegalStateException.class, () -> r.obtener("l").obtener("x"));
	}

	@Test
	void escribirMapaConLista() {
		Yaml.Nodo r = motor.crearObjeto();
		r.obtener("nombre").poner("x");
		r.obtener("n").poner(5);
		r.obtener("l").agregar("a");
		r.obtener("l").agregar("b");
		assertEquals(unir("nombre: x", "n: 5", "l:", "  - a", "  - b") + NL, motor.escribir(r));
	}

	@Test
	void escribirComillasCuandoHaceFalta() {
		Yaml.Nodo r = motor.crearObjeto();
		r.obtener("a").poner("true");
		r.obtener("b").poner("");
		r.obtener("c").poner("12");
		r.obtener("d").poner("x" + NL + "y");
		r.obtener("e").poner("q" + Q + "z");
		String esperado = unir("a: " + Q + "true" + Q, "b: " + Q + Q, "c: " + Q + "12" + Q,
				"d: " + Q + "x" + B + "ny" + Q, "e: q" + Q + "z") + NL;
		assertEquals(esperado, motor.escribir(r));
	}

	@Test
	void escribirContenedoresVacios() {
		assertEquals("{}" + NL, motor.escribir(motor.crearObjeto()));
		assertEquals("[]" + NL, motor.escribir(motor.crearArreglo()));
		Yaml.Nodo r = motor.crearObjeto();
		r.obtener("a").poner(motor.crearObjeto());
		r.obtener("b").poner(motor.crearArreglo());
		assertEquals(unir("a: {}", "b: []") + NL, motor.escribir(r));
	}

	@Test
	void idaYVueltaConCadenasDificiles() {
		Yaml.Nodo r = motor.crearObjeto();
		String[] valores = { "- z", "k: v", "#x", "a #b", " pad ", "multi" + NL + "linea", "q" + Q + "uote", "it's", "",
				"null", "~", "3.5", "tab" + T + "aqui", "fin:", "[x]", "{y}", "a b" };
		for (int i = 0; i < valores.length; i++) {
			r.obtener("k" + i).poner(valores[i]);
		}
		r.obtener("clave con espacio").poner(1);
		Yaml.Nodo leido = motor.leer(motor.escribir(r));
		assertEquals(r.interno, leido.interno);
	}

	@Test
	void idaYVueltaConEstructurasAnidadas() {
		Yaml.Nodo r = motor.crearObjeto();
		Yaml.Nodo lista = r.obtener("l");
		Yaml.Nodo m = motor.crearObjeto();
		m.obtener("a").poner(1);
		m.obtener("b").poner("x");
		lista.agregar(m);
		lista.agregar(2);
		Yaml.Nodo sub = motor.crearArreglo();
		sub.agregar(1);
		sub.agregar(2);
		lista.agregar(sub);
		lista.agregar(motor.crearArreglo());
		r.obtener("o").obtener("p").obtener("q").poner(true);
		r.obtener("d").poner(2.5);
		r.obtener("n").poner(9876543210L);
		Yaml.Nodo leido = motor.leer(motor.escribir(r));
		assertEquals(r.interno, leido.interno);
	}
}
