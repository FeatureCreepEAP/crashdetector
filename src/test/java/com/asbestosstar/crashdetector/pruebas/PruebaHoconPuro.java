package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Map;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.hocon.Hocon;
import com.asbestosstar.crashdetector.config.hocon.HoconPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del motor HOCON de Java puro (sin dependencias).
 * Se usa el motor directamente, sin pasar por la seleccion de la fachada.
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.hocon.HoconPuro" },
		nota = "Cubre lectura, escritura, rutas, fusion, anexado y errores del motor HOCON puro.")
class PruebaHoconPuro {

	private static final char NL = (char) 10;
	private static final char B = (char) 92;

	private final HoconPuro motor = new HoconPuro();

	@Test
	void sustitucionDeRuta() {
		Hocon.Nodo n = leer("a { b = 5 }", "c = ${a.b}");
		assertEquals(5, n.obtener("c").comoEntero());
	}

	@Test
	void sustitucionOpcionalAusenteNoDefineClave() {
		Hocon.Nodo n = leer("a = 1", "b = ${?nada}");
		assertEquals(Arrays.asList("a"), n.claves());
	}

	@Test
	void sustitucionHaciaObjeto() {
		Hocon.Nodo n = leer("o { x = 1 }", "p = ${o}");
		assertEquals(1, n.obtener("p").obtener("x").comoEntero());
	}

	@Test
	void sustitucionHaciaArreglo() {
		Hocon.Nodo n = leer("l = [1, 2]", "m = ${l}");
		assertEquals(2, ((List<?>) n.obtener("m").interno).size());
	}

	@Test
	void autorreferenciaConcatenaAlValorPrevio() {
		Hocon.Nodo n = leer("path = '/bin'", "path = ${path}':/x'");
		assertEquals("/bin:/x", n.obtener("path").comoCadena());
	}

	@Test
	void autorreferenciaOpcionalSinValorPrevio() {
		Hocon.Nodo n = leer("path = ${?path}':/x'");
		assertEquals(":/x", n.obtener("path").comoCadena());
	}

	@Test
	void concatenacionDeCadenas() {
		Hocon.Nodo n = leer("a = foo", "b = ${a} bar");
		assertEquals("foo bar", n.obtener("b").comoCadena());
	}

	@Test
	void concatenacionDeArreglosYObjetos() {
		Hocon.Nodo n = leer("a = [1]", "b = [2]", "c = ${a} ${b}", "o { x = 1 }", "p = ${o} { y = 2 }");
		assertEquals(2, ((List<?>) n.obtener("c").interno).size());
		assertEquals(Arrays.asList("x", "y"), n.obtener("p").claves());
	}

	@Test
	void fusionProfundaDeObjetos() {
		Hocon.Nodo n = leer("a { b { c = 1 } }", "a { b { d = 2 } }");
		assertEquals(Arrays.asList("c", "d"), n.obtener("a").obtener("b").claves());
	}

	@Test
	void variableDeEntornoComoRespaldo() {
		String valor = System.getenv("PATH");
		if (valor == null) {
			return;
		}
		Hocon.Nodo n = leer("a = ${PATH}");
		assertEquals(valor, n.obtener("a").comoCadena());
	}

	@Test
	void claveDefinidaTienePrioridadSobreEntorno() {
		Hocon.Nodo n = leer("PATH = 'mio'", "a = ${PATH}");
		assertEquals("mio", n.obtener("a").comoCadena());
	}

	@Test
	void anexarAListaExistente() {
		Hocon.Nodo n = leer("l = [1]", "l += 2");
		assertEquals(2, ((List<?>) n.obtener("l").interno).size());
	}

	@Test
	void anexarSinValorPrevio() {
		Hocon.Nodo n = leer("l += 1");
		assertEquals(1, ((List<?>) n.obtener("l").interno).size());
	}

	@Test
	void cicloDeSustitucionesLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> leer("a = ${b}", "b = ${a}"));
	}

	@Test
	void sustitucionNoResueltaIncluyeLaRuta() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> leer("a = ${x.y}"));
		assertTrue(e.getMessage().contains("x.y"));
	}

	@Test
	void numerosConUnidadesSonCadenas() {
		Hocon.Nodo n = leer("t = 10s", "m = 512MB");
		assertEquals("10s", n.obtener("t").comoCadena());
		assertEquals("512MB", n.obtener("m").comoCadena());
	}

	@Test
	void comasFinalesPermitidas() {
		Hocon.Nodo n = leer("a = [1, 2, ]", "o { x = 1, y = 2, }");
		assertEquals(2, ((List<?>) n.obtener("a").interno).size());
		assertEquals(Arrays.asList("x", "y"), n.obtener("o").claves());
	}

	@Test
	void marcadoresDeComentarioDentroDeCadenas() {
		Hocon.Nodo n = leer("a = 'x # y'", "b = 'http://z'");
		assertEquals("x # y", n.obtener("a").comoCadena());
		assertEquals("http://z", n.obtener("b").comoCadena());
	}

	/** Crea un directorio temporal unico para las pruebas de include. */
	private static File directorioTemporal() throws java.io.IOException {
		return Files.createTempDirectory("hocon_prueba").toFile();
	}

	/** Escribe un archivo de prueba (aplicando q a su contenido) dentro del directorio dado. */
	private static File escribirArchivo(File dir, String nombre, String... lineas) throws java.io.IOException {
		StringBuilder sb = new StringBuilder();
		for (String l : lineas) {
			sb.append(l).append(NL);
		}
		File f = new File(dir, nombre);
		Files.write(f.toPath(), q(sb.toString()).getBytes(StandardCharsets.UTF_8));
		return f;
	}

	/** Borra los archivos de un directorio temporal y el directorio mismo. */
	private static void borrarDirectorio(File dir) {
		File[] hijos = dir.listFiles();
		if (hijos != null) {
			for (File h : hijos) {
				h.delete();
			}
		}
		dir.delete();
	}

	@Test
	void includeDeArchivoRelativoFusionaObjetos() throws Exception {
		File dir = directorioTemporal();
		try {
			escribirArchivo(dir, "base.conf", "x = 1", "o { a = 1 }");
			File principal = escribirArchivo(dir, "main.conf", "include 'base.conf'", "y = 2", "o { b = 2 }");
			Hocon.Nodo n = motor.leerArchivo(principal);
			assertEquals(1, n.obtener("x").comoEntero());
			assertEquals(2, n.obtener("y").comoEntero());
			assertEquals(1, n.obtener("o").obtener("a").comoEntero());
			assertEquals(2, n.obtener("o").obtener("b").comoEntero());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeConFileYRutaAbsoluta() throws Exception {
		File dir = directorioTemporal();
		try {
			File otro = escribirArchivo(dir, "otro.conf", "z = 7");
			Hocon.Nodo n = leer("include file('" + otro.getAbsolutePath() + "')", "w = 1");
			assertEquals(7, n.obtener("z").comoEntero());
			assertEquals(1, n.obtener("w").comoEntero());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeOpcionalAusenteSeIgnora() {
		Hocon.Nodo n = leer("include 'no_existe_jamas.conf'", "a = 1");
		assertEquals(Arrays.asList("a"), n.claves());
	}

	@Test
	void includeRequeridoAusenteLanzaExcepcion() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> leer("include required(file('no_existe_jamas.conf'))"));
		assertTrue(e.getMessage().contains("include requerido"), e.getMessage());
	}

	@Test
	void includeRequeridoPresenteSeCarga() throws Exception {
		File dir = directorioTemporal();
		try {
			File otro = escribirArchivo(dir, "req.conf", "r = 5");
			Hocon.Nodo n = leer("include required(file('" + otro.getAbsolutePath() + "'))");
			assertEquals(5, n.obtener("r").comoEntero());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeSinExtensionBuscaConf() throws Exception {
		File dir = directorioTemporal();
		try {
			escribirArchivo(dir, "sinext.conf", "s = 3");
			File principal = escribirArchivo(dir, "main.conf", "include 'sinext'");
			assertEquals(3, motor.leerArchivo(principal).obtener("s").comoEntero());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includePropertiesSeConvierteEnObjeto() throws Exception {
		File dir = directorioTemporal();
		try {
			escribirArchivo(dir, "p.properties", "a.b=1", "a.c=hola");
			File principal = escribirArchivo(dir, "main.conf", "include 'p.properties'");
			Hocon.Nodo n = motor.leerArchivo(principal);
			assertEquals(1, n.obtener("a").obtener("b").comoEntero());
			assertEquals("hola", n.obtener("a").obtener("c").comoCadena());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeCircularLanzaExcepcion() throws Exception {
		File dir = directorioTemporal();
		try {
			escribirArchivo(dir, "b.conf", "include 'a.conf'", "y = 1");
			File a = escribirArchivo(dir, "a.conf", "include 'b.conf'", "x = 1");
			IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> motor.leerArchivo(a));
			assertTrue(e.getMessage().contains("circular"), e.getMessage());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeUrlConArchivo() throws Exception {
		File dir = directorioTemporal();
		try {
			File otro = escribirArchivo(dir, "u.conf", "u = 9");
			Hocon.Nodo n = leer("include url('" + otro.toURI().toString() + "')");
			assertEquals(9, n.obtener("u").comoEntero());
		} finally {
			borrarDirectorio(dir);
		}
	}

	@Test
	void includeClasspathUsaElCargadorDeContexto() throws Exception {
		File dir = directorioTemporal();
		ClassLoader previo = Thread.currentThread().getContextClassLoader();
		try (java.net.URLClassLoader cl = new java.net.URLClassLoader(new java.net.URL[] { dir.toURI().toURL() }, previo)) {
			escribirArchivo(dir, "cp_hocon_prueba.conf", "c = 4");
			Thread.currentThread().setContextClassLoader(cl);
			Hocon.Nodo n = leer("include classpath('cp_hocon_prueba.conf')");
			assertEquals(4, n.obtener("c").comoEntero());
		} finally {
			Thread.currentThread().setContextClassLoader(previo);
			borrarDirectorio(dir);
		}
	}

	@Test
	void escribirClavesConEspaciosYPuntosEntreComillas() {
		Hocon.Nodo n = leer("'a.b' = 1", "'x y' = 2");
		assertEquals(q("'a.b' = 1" + NL + "'x y' = 2" + NL), motor.escribir(n));
	}

	@Test
	void escribirMapaVacioComoLlaves() {
		Hocon.Nodo n = leer("a = {}");
		assertEquals("a = {}" + NL, motor.escribir(n));
	}

	@Test
	void escribirConSangriaDeCuatro() {
		Hocon.Nodo n = motor.crear();
		n.obtener("b").obtener("c").poner(1);
		HoconPuro.Opciones o = new HoconPuro.Opciones();
		o.sangria = 4;
		assertEquals("b {" + NL + "    c = 1" + NL + "}" + NL, motor.escribir(n, o));
	}

	@Test
	void escribirComentarioDeCabecera() {
		Hocon.Nodo n = leer("a = 1");
		HoconPuro.Opciones o = new HoconPuro.Opciones();
		o.comentario = "uno" + NL + "dos";
		assertEquals("# uno" + NL + "# dos" + NL + "a = 1" + NL, motor.escribir(n, o));
	}

	@Test
	void escribirEscapaCadenas() {
		Hocon.Nodo n = motor.crear();
		n.obtener("t").poner("a" + (char) 9 + "b" + NL + "c" + B + "d");
		assertEquals(q("t = 'a" + B + "tb" + B + "nc" + B + B + "d'" + NL), motor.escribir(n));
	}

	@Test
	void escribirJsonIndentado() {
		Hocon.Nodo n = leer("a = 1", "b { c = [1, 2] }", "d = 'x'");
		String esperado = q("{" + NL + "  'a': 1," + NL + "  'b': {" + NL + "    'c': [" + NL + "      1," + NL
				+ "      2" + NL + "    ]" + NL + "  }," + NL + "  'd': 'x'" + NL + "}" + NL);
		assertEquals(esperado, motor.escribirJson(n));
	}

	@Test
	void escribirJsonCompactoYVuelveALeer() {
		Hocon.Nodo n = leer("a = 1", "b { c = [1, 2] }");
		HoconPuro.Opciones o = new HoconPuro.Opciones();
		o.json = true;
		o.sangria = 0;
		String json = motor.escribir(n, o);
		assertEquals(q("{'a':1,'b':{'c':[1,2]}}" + NL), json);
		assertEquals(2, ((List<?>) motor.leer(json).obtener("b").obtener("c").interno).size());
	}

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	/** Convierte apostrofes en comillas dobles para escribir el HOCON de prueba sin escapes. */
	private static String q(String s) {
		return s.replace((char) 39, (char) 34);
	}

	private Hocon.Nodo leer(String... lineas) {
		StringBuilder sb = new StringBuilder();
		for (String l : lineas) {
			sb.append(l).append(NL);
		}
		return motor.leer(q(sb.toString()));
	}

	@Test
	void nombreDelMotor() {
		assertEquals("hocon-puro", motor.nombre());
	}

	@Test
	void leerClaveSimple() {
		Hocon.Nodo n = leer("nombre = Juan");
		assertEquals("Juan", n.obtener("nombre").comoCadena());
	}

	@Test
	void leerSeparadorDosPuntosYSinSeparador() {
		Hocon.Nodo n = leer("a : 1", "b { c = 2 }");
		assertEquals(1, n.obtener("a").comoEntero());
		assertEquals(2, n.obtener("b").obtener("c").comoEntero());
	}

	@Test
	void leerRaizConLlaves() {
		Hocon.Nodo n = leer("{ a = 1, b = 2 }");
		assertEquals(Arrays.asList("a", "b"), n.claves());
	}

	@Test
	void leerRutaConPuntos() {
		Hocon.Nodo n = leer("a.b.c = 7");
		assertEquals(7, n.obtener("a").obtener("b").obtener("c").comoEntero());
	}

	@Test
	void leerClaveEntreComillasConPunto() {
		Hocon.Nodo n = leer("'a.b' = 1");
		assertEquals(Arrays.asList("a.b"), n.claves());
	}

	@Test
	void leerTiposPrimitivos() {
		Hocon.Nodo n = leer("i = 42", "d = 3.5", "t = true", "f = false", "x = null", "g = -9");
		assertEquals(42L, n.obtener("i").comoLargo());
		assertEquals(3.5, n.obtener("d").comoDouble(), 0.0);
		assertTrue(n.obtener("t").comoBooleano());
		assertEquals("false", n.obtener("f").comoCadena());
		assertNull(n.obtener("x").comoCadena());
		assertEquals(-9, n.obtener("g").comoEntero());
	}

	@Test
	void leerCadenaSinComillasConEspacios() {
		Hocon.Nodo n = leer("a = hola mundo");
		assertEquals("hola mundo", n.obtener("a").comoCadena());
	}

	@Test
	void leerEscapes() {
		Hocon.Nodo n = leer("a = 'l1" + B + "nl2'", "b = '" + B + "u0041'", "c = 'x" + B + "'y'");
		assertEquals("l1" + NL + "l2", n.obtener("a").comoCadena());
		assertEquals("A", n.obtener("b").comoCadena());
		assertEquals("x" + (char) 34 + "y", n.obtener("c").comoCadena());
	}

	@Test
	void leerCadenaTriple() {
		Hocon.Nodo n = leer("a = '''linea1", "linea2 con 'comillas' '''");
		String esperado = "linea1" + NL + "linea2 con " + (char) 34 + "comillas" + (char) 34 + " ";
		assertEquals(esperado, n.obtener("a").comoCadena());
	}

	@Test
	void leerComentarios() {
		Hocon.Nodo n = leer("# comentario", "a = 1 # al final", "// otro", "b = 2 // y otro");
		assertEquals(1, n.obtener("a").comoEntero());
		assertEquals(2, n.obtener("b").comoEntero());
	}

	@Test
	void leerArreglos() {
		Hocon.Nodo n = leer("a = [1, 2, 3]", "b = [x", "y", "z]", "c = []");
		assertEquals(3, ((List<?>) n.obtener("a").interno).size());
		assertEquals(Arrays.asList("x", "y", "z"), n.obtener("b").interno);
		assertTrue(((List<?>) n.obtener("c").interno).isEmpty());
	}

	@Test
	void leerObjetoEnArreglo() {
		Hocon.Nodo n = leer("a = [ { x = 1 }, { x = 2 } ]");
		List<?> lista = (List<?>) n.obtener("a").interno;
		assertEquals(2, lista.size());
		assertTrue(lista.get(0) instanceof java.util.Map);
	}

	@Test
	void fusionarObjetosRepetidos() {
		Hocon.Nodo n = leer("a { x = 1 }", "a { y = 2 }");
		assertEquals(Arrays.asList("x", "y"), n.obtener("a").claves());
	}

	@Test
	void ultimoValorGana() {
		Hocon.Nodo n = leer("a = 1", "a = 2");
		assertEquals(2, n.obtener("a").comoEntero());
	}

	@Test
	void anexarConMasIgual() {
		Hocon.Nodo n = leer("l += 1", "l += 2");
		assertEquals(2, ((List<?>) n.obtener("l").interno).size());
	}

	@Test
	void claveInexistenteDevuelveNodoVacio() {
		Hocon.Nodo n = leer("a = 1");
		assertNotNull(n.obtener("nada"));
		assertNull(n.obtener("nada").comoCadena());
	}

	@Test
	void sustitucionLanzaExcepcion() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> leer("a = ${b}"));
		assertTrue(e.getMessage().contains("b"), e.getMessage());
	}

	@Test
	void llaveSinCerrarLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> leer("a { b = 1"));
	}

	@Test
	void cadenaSinCerrarLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> leer("a = 'abc"));
	}

	@Test
	void textoNuloLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(null));
	}

	@Test
	void ponerYEscribirExacto() {
		Hocon.Nodo n = motor.crear();
		n.obtener("a").poner(1);
		n.obtener("b").obtener("c").poner("x");
		String esperado = q("a = 1" + NL + "b {" + NL + "  c = 'x'" + NL + "}" + NL);
		assertEquals(esperado, motor.escribir(n));
	}

	@Test
	void ciclaCompletaConEspeciales() {
		Hocon.Nodo n = motor.crear();
		String raro = "a" + (char) 34 + "b" + B + "c" + NL + "d";
		n.obtener("texto").poner(raro);
		n.obtener("clave rara").poner(true);
		n.obtener("lista").poner(Arrays.asList("u", "v"));
		n.obtener("num").poner(1.5);
		Hocon.Nodo r = motor.leer(motor.escribir(n));
		assertEquals(raro, r.obtener("texto").comoCadena());
		assertTrue(r.obtener("clave rara").comoBooleano());
		assertEquals(Arrays.asList("u", "v"), r.obtener("lista").interno);
		assertEquals(1.5, r.obtener("num").comoDouble(), 0.0);
	}

	@Test
	void escribirDesdeNodoLeido() {
		Hocon.Nodo n = leer("a.b = 1", "c = [1, 2]");
		Hocon.Nodo r = motor.leer(n.escribir());
		assertEquals(1, r.obtener("a").obtener("b").comoEntero());
		assertEquals(2, ((List<?>) r.obtener("c").interno).size());
	}
}
