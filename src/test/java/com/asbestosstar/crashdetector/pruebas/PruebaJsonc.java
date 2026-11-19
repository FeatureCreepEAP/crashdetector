package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.jsonc.Jsonc;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de JSONC (JSON con Comentarios).
 * Prueba la eliminacion de comentarios y parseo posterior como JSON.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.jsonc.Jsonc" },
		nota = "Cubre parseo de JSONC con eliminacion de comentarios.")
class PruebaJsonc {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Jsonc.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor JSONC disponible");
	}

	@Test
	void leerObjetoJsonc() throws Exception {
		String jsonc = "{\"clave\":\"valor\"}";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsoncConComentariosDeLinea() throws Exception {
		String jsonc = "{\n" +
				"  // esto es un comentario\n" +
				"  \"clave\": \"valor\"\n" +
				"}";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsoncConComentariosDeBloque() throws Exception {
		String jsonc = "{\n" +
				"  /* comentario de bloque */\n" +
				"  \"nombre\": \"Juan\"\n" +
				"}";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsoncComplejoConComas() throws Exception {
		String jsonc = "{\n" +
				"  \"primero\": 1,  // primer valor\n" +
				"  \"segundo\": 2, /* segundo valor */ \n" +
				"  \"tercero\": 3\n" +
				"}";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
		assertEquals(3, nodo.claves().size());
	}

	@Test
	void crearYEscribir() throws Exception {
		Jsonc.Nodo obj = Jsonc.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
		
		obj.obtener("nombre").poner("test");
		String jsonc = Jsonc.escribir(obj);
		assertNotNull(jsonc);
		assertTrue(jsonc.contains("nombre"));
	}

	@Test
	void obtenerClave() throws Exception {
		String jsonc = "{\"nombre\":\"Ana\", \"edad\":25}";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		
		Jsonc.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Ana", nombre.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Jsonc.Nodo obj = Jsonc.crearObjeto();
		obj.obtener("clave").poner("valor");
		
		Jsonc.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void leerArreglo() throws Exception {
		String jsonc = "[1, 2, 3, 4, 5] // arreglo de numeros";
		Jsonc.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esArreglo());
		assertEquals(5, nodo.tamano());
	}

	@Test
	void eliminarClave() throws Exception {
		String jsonc = "{\"a\":1, \"b\":2}";
		Jsonc.Nodo obj = Jsonc.leer(jsonc);
		
		assertTrue(obj.eliminar("a"));
		assertFalse(obj.eliminar("inexistente"));
	}

}
