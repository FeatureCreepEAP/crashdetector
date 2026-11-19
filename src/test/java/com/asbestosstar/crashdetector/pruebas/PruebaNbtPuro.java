package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.config.nbt.NbtPuro;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias del motor NBT en Java puro (formato binario, gzip y SNBT).
 */
@PruebaDe(valor = { "com.asbestosstar.crashdetector.config.nbt.NbtPuro" },
		nota = "Cubre el motor NBT en Java puro: binario, gzip, SNBT y API de arbol.")
class PruebaNbtPuro {

	private static final char BARRA = (char) 92;
	private NbtPuro motor;

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
		motor = new NbtPuro();
	}

	/** Cambia las comillas simples por dobles para escribir SNBT sin escapes. */
	private static String j(String texto) {
		return texto.replace((char) 39, (char) 34);
	}

	private Nbt.Nodo ida(Nbt.Nodo nodo, boolean gzip) {
		return motor.leer(motor.escribirBytes(nodo, gzip), gzip);
	}

	private Nbt.Nodo completo() {
		Nbt.Nodo raiz = motor.crearObjeto();
		raiz.poner("b", (byte) 7);
		raiz.poner("s", (short) 300);
		raiz.poner("i", 70000);
		raiz.poner("l", 5000000000L);
		raiz.poner("f", 1.5f);
		raiz.poner("d", 2.25d);
		raiz.poner("t", "hola");
		raiz.obtener("ba").poner(new byte[] { 1, 2, 3 });
		raiz.obtener("ia").poner(new int[] { 4, 5 });
		raiz.obtener("la").poner(new long[] { 6L, 7L });
		return raiz;
	}


	private void verificarCompleto(Nbt.Nodo r) {
		assertEquals((byte) 7, r.obtener("b").comoByte());
		assertEquals((short) 300, r.obtener("s").comoShort());
		assertEquals(70000, r.obtener("i").comoEntero());
		assertEquals(5000000000L, r.obtener("l").comoLargo());
		assertEquals(1.5f, r.obtener("f").comoFloat());
		assertEquals(2.25d, r.obtener("d").comoDouble());
		assertEquals("hola", r.obtener("t").comoCadena());
		assertArrayEquals(new byte[] { 1, 2, 3 }, r.obtener("ba").comoByteArray());
		assertArrayEquals(new int[] { 4, 5 }, r.obtener("ia").comoIntArray());
		assertArrayEquals(new long[] { 6L, 7L }, r.obtener("la").comoLongArray());
	}

	@Test
	void idaYVueltaConGzip() {
		verificarCompleto(ida(completo(), true));
	}

	@Test
	void idaYVueltaSinGzip() {
		verificarCompleto(ida(completo(), false));
	}

	@Test
	void escribirBytesPorDefectoEsGzip() {
		byte[] datos = motor.escribirBytes(completo());
		assertEquals((byte) 0x1F, datos[0]);
		assertEquals((byte) 0x8B, datos[1]);
	}

	@Test
	void escribirBytesSinGzipNoTieneMagia() {
		byte[] datos = motor.escribirBytes(completo(), false);
		assertEquals((byte) 10, datos[0]);
	}

	@Test
	void leerAutoDetectaGzip() {
		verificarCompleto(motor.leerAuto(motor.escribirBytes(completo(), true)));
	}

	@Test
	void leerAutoDetectaSinGzip() {
		verificarCompleto(motor.leerAuto(motor.escribirBytes(completo(), false)));
	}

	@Test
	void compuestoVacioIdaYVuelta() {
		Nbt.Nodo r = ida(motor.crearObjeto(), false);
		assertTrue(r.esObjeto());
		assertEquals(0, r.claves().size());
	}

	@Test
	void anidadosIdaYVuelta() {
		Nbt.Nodo raiz = motor.crearObjeto();
		raiz.obtener("a").obtener("b").poner("c", 42);
		Nbt.Nodo r = ida(raiz, true);
		assertEquals(42, r.obtener("a").obtener("b").obtener("c").comoEntero());
	}

	@Test
	void listaDeCompuestosIdaYVuelta() {
		Nbt.Nodo raiz = motor.crearObjeto();
		Nbt.Nodo lista = raiz.obtener("xs").convertirEnLista();
		Nbt.Nodo e1 = motor.crearObjeto();
		e1.poner("n", 1);
		Nbt.Nodo e2 = motor.crearObjeto();
		e2.poner("n", 2);
		lista.agregar(e1);
		lista.agregar(e2);
		Nbt.Nodo r = ida(raiz, false);
		assertEquals(2, r.obtener("xs").tamano());
		assertEquals(2, r.obtener("xs").en(1).obtener("n").comoEntero());
	}


	@Test
	void archivoTemporalConGzip() throws Exception {
		File f = File.createTempFile("nbtpuro", ".nbt");
		try {
			motor.escribirArchivo(completo(), f);
			verificarCompleto(motor.leerArchivo(f));
		} finally {
			f.delete();
		}
	}

	@Test
	void archivoTemporalSinGzip() throws Exception {
		File f = File.createTempFile("nbtpuro", ".nbt");
		try {
			motor.escribirArchivo(completo(), f, false);
			verificarCompleto(motor.leerArchivo(f));
		} finally {
			f.delete();
		}
	}

	@Test
	void leerNullLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(null));
	}

	@Test
	void leerArchivoNullLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leerArchivo(null));
	}

	@Test
	void leerArchivoInexistenteLanzaExcepcion() {
		File f = new File("/tmp/no_existe_nbtpuro_" + System.nanoTime() + ".nbt");
		assertThrows(IllegalArgumentException.class, () -> motor.leerArchivo(f));
	}

	@Test
	void datosCorruptosLanzanExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leer(new byte[] { 0 }, false));
		assertThrows(IllegalArgumentException.class, () -> motor.leer(new byte[] { 99, 0, 0 }, false));
		assertThrows(IllegalArgumentException.class, () -> motor.leerAuto(new byte[] { 99, 0, 0 }));
	}

	@Test
	void escribirNodoNullLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.escribirBytes(null));
	}

	@Test
	void escribirArchivoNullLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.escribirArchivo(completo(), null));
	}


	@Test
	void snbtEscribeSufijos() {
		Nbt.Nodo r = motor.crearObjeto();
		r.poner("b", (byte) 1);
		r.poner("s", (short) 2);
		r.poner("i", 3);
		r.poner("l", 4L);
		r.poner("f", 1.5f);
		r.poner("d", 1.5d);
		assertEquals("{b:1b,s:2s,i:3,l:4L,f:1.5f,d:1.5d}", r.escribirSnbt());
	}

	@Test
	void snbtEscribeArreglos() {
		Nbt.Nodo r = motor.crearObjeto();
		r.obtener("ba").poner(new byte[] { 1, 2 });
		r.obtener("ia").poner(new int[] { 1, 2 });
		r.obtener("la").poner(new long[] { 1L, 2L });
		assertEquals("{ba:[B;1b,2b],ia:[I;1,2],la:[L;1L,2L]}", r.escribirSnbt());
	}

	@Test
	void snbtEscribeListaYAnidados() {
		Nbt.Nodo lista = motor.crearLista();
		lista.agregar(1);
		lista.agregar(2);
		assertEquals("[1,2]", lista.escribirSnbt());
		Nbt.Nodo r = motor.crearObjeto();
		r.obtener("x").poner("y", 1);
		assertEquals("{x:{y:1}}", r.escribirSnbt());
	}

	@Test
	void snbtEscapaComillasYBarras() {
		char q = (char) 34;
		Nbt.Nodo r = motor.crearObjeto();
		r.poner("t", "a" + q + "b" + BARRA + "c");
		assertEquals("{t:" + q + "a" + BARRA + q + "b" + BARRA + BARRA + "c" + q + "}", r.escribirSnbt());
	}

	@Test
	void snbtCitaClavesConEspacios() {
		Nbt.Nodo r = motor.crearObjeto();
		r.poner("a b", 1);
		assertEquals(j("{'a b':1}"), r.escribirSnbt());
	}

	@Test
	void snbtLeeTiposNumericosYBooleanos() {
		Nbt.Nodo r = motor.leerSnbt("{b:true,c:false,d:5,e:2s,f:1.5f,g:2.5,h:7L,i:3b}");
		assertEquals(1, r.obtener("b").comoByte());
		assertEquals(0, r.obtener("c").comoByte());
		assertEquals(5, r.obtener("d").comoEntero());
		assertEquals(2, r.obtener("e").comoShort());
		assertEquals(1.5f, r.obtener("f").comoFloat());
		assertEquals(2.5d, r.obtener("g").comoDouble());
		assertEquals(7L, r.obtener("h").comoLargo());
		assertEquals(3, r.obtener("i").comoByte());
	}

	@Test
	void snbtLeeCadenasConComillasSimplesYDobles() {
		assertEquals("x", motor.leerSnbt("{a:'x'}").obtener("a").comoCadena());
		assertEquals("x", motor.leerSnbt(j("{a:'x'}")).obtener("a").comoCadena());
		Nbt.Nodo r = motor.leerSnbt(j("{a:'x" + BARRA + "ny'}"));
		assertEquals("x" + (char) 10 + "y", r.obtener("a").comoCadena());
	}

	@Test
	void snbtLeeArreglosYVacios() {
		Nbt.Nodo r = motor.leerSnbt("{x:[B;1b,2b],y:[I;3,4],z:[L;5L,6L]}");
		assertArrayEquals(new byte[] { 1, 2 }, r.obtener("x").comoByteArray());
		assertArrayEquals(new int[] { 3, 4 }, r.obtener("y").comoIntArray());
		assertArrayEquals(new long[] { 5L, 6L }, r.obtener("z").comoLongArray());
		assertTrue(motor.leerSnbt("{}").esObjeto());
		assertEquals(0, motor.leerSnbt("{}").tamano());
		assertTrue(motor.leerSnbt("[]").esLista());
	}

	@Test
	void snbtInvalidoLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt(null));
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt("{a:1} x"));
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt(j("{a:'abc}")));
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt(""));
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt(j("[1,'a']")));
	}

	@Test
	void snbtIdaYVuelta() {
		verificarCompleto(motor.leerSnbt(completo().escribirSnbt()));
	}


	@Test
	void nombreDelMotor() {
		assertEquals("nbt-puro", motor.nombre());
	}

	@Test
	void conversionesComoX() {
		Nbt.Nodo r = motor.leerSnbt(j("{a:5,b:'12',c:1b,d:'true',e:2.5}"));
		assertEquals("5", r.obtener("a").comoCadena());
		assertEquals(12, r.obtener("b").comoEntero());
		assertEquals(12L, r.obtener("b").comoLargo());
		assertEquals("true", r.obtener("c").comoCadena());
		assertTrue(r.obtener("c").comoBooleano());
		assertTrue(r.obtener("d").comoBooleano());
		assertEquals(2.5d, r.obtener("e").comoDouble());
		assertEquals(2, r.obtener("e").comoEntero());
	}

	@Test
	void conversionNumericaInvalidaLanzaExcepcion() {
		Nbt.Nodo r = motor.leerSnbt(j("{t:'hola'}"));
		Nbt.Nodo t = r.obtener("t");
		assertThrows(NumberFormatException.class, () -> t.comoEntero());
	}

	@Test
	void arreglosConTipoIncorrectoLanzanExcepcion() {
		Nbt.Nodo r = motor.leerSnbt("{a:5}");
		Nbt.Nodo a = r.obtener("a");
		assertThrows(IllegalStateException.class, () -> a.comoByteArray());
		assertThrows(IllegalStateException.class, () -> a.comoIntArray());
		assertThrows(IllegalStateException.class, () -> a.comoLongArray());
	}

	@Test
	void clavesContieneYEliminar() {
		Nbt.Nodo r = completo();
		assertEquals(10, r.tamano());
		assertEquals(10, r.claves().size());
		assertTrue(r.contiene("t"));
		assertFalse(r.contiene("zzz"));
		assertTrue(r.eliminar("t"));
		assertFalse(r.contiene("t"));
		assertEquals(9, r.tamano());
		assertFalse(r.eliminar("zzz"));
	}

	@Test
	void obtenerInexistenteCreaCompuestoVacio() {
		Nbt.Nodo r = motor.crearObjeto();
		Nbt.Nodo hijo = r.obtener("nuevo");
		assertTrue(hijo.esObjeto());
		assertTrue(r.contiene("nuevo"));
	}

	@Test
	void listaAgregarYAcceder() {
		Nbt.Nodo lista = motor.crearLista();
		lista.agregar("a");
		lista.agregar("b");
		assertTrue(lista.esLista());
		assertEquals(2, lista.tamano());
		assertEquals("b", lista.en(1).comoCadena());
		assertThrows(IndexOutOfBoundsException.class, () -> lista.en(5));
	}

	@Test
	void listaConTipoDistintoLanzaExcepcion() {
		Nbt.Nodo lista = motor.crearLista();
		lista.agregar(1);
		assertThrows(IllegalStateException.class, () -> lista.agregar("x"));
	}

	@Test
	void operacionesDeTipoIncorrectoLanzanExcepcion() {
		Nbt.Nodo lista = motor.crearLista();
		Nbt.Nodo objeto = motor.crearObjeto();
		assertThrows(IllegalStateException.class, () -> lista.eliminar("x"));
		assertThrows(IllegalStateException.class, () -> objeto.en(0));
		assertFalse(lista.contiene("x"));
		assertEquals(0, lista.claves().size());
	}

	@Test
	void ponerReemplazaElValorEnElPadre() {
		Nbt.Nodo r = motor.leerSnbt("{a:5}");
		Nbt.Nodo a = r.obtener("a");
		motor.poner(a, 9);
		assertEquals(9, r.obtener("a").comoEntero());
	}

	@Test
	void convertirEnObjetoYEnLista() {
		Nbt.Nodo r = motor.leerSnbt("{a:5}");
		Nbt.Nodo a = r.obtener("a");
		a.convertirEnLista();
		assertTrue(r.obtener("a").esLista());
		r.obtener("a").convertirEnObjeto();
		assertTrue(r.obtener("a").esObjeto());
	}

	@Test
	void predicadosDeTipo() {
		Nbt.Nodo r = completo();
		assertTrue(motor.esNumero(r.obtener("i")));
		assertTrue(motor.esCadena(r.obtener("t")));
		assertTrue(motor.esByteArray(r.obtener("ba")));
		assertTrue(motor.esIntArray(r.obtener("ia")));
		assertTrue(motor.esLongArray(r.obtener("la")));
		assertTrue(motor.esObjeto(r));
		assertFalse(motor.esLista(r));
	}

	@Test
	void listaMixtaEnSnbtLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> motor.leerSnbt("[1,'a']"));
	}

	@Test
	void objetoConservaCadenaYListaTamano() {
		Nbt.Nodo lista = motor.crearLista();
		lista.agregar(1);
		Nbt.Nodo r = motor.crearObjeto();
		r.poner("l", "x");
		assertTrue(r.obtener("l").comoCadena().equals("x"));
		assertEquals(1, lista.tamano());
	}
}
