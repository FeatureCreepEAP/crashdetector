package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json5.Json5Motor;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor JSON5.
 * Valida características específicas de JSON5: comentarios, trailing commas, comillas simples.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json5.Json5Motor" },
		nota = "Cubre características específicas de JSON5: comentarios, comillas simples, trailing commas.")
class PruebaJson5Motor {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		Json5Motor json5 = new Json5Motor();
		String nombre = json5.nombre();
		assertNotNull(nombre);
		assertFalse(nombre.isEmpty());
	}

	@Test
	void leerJsonConComentarios() throws Exception {
		Json5Motor json5 = new Json5Motor();
		// JSON5 soporta comentarios de línea
		String json5str = "{\n\t// Comentario\n\t\"clave\": \"valor\"\n}";
		Json.Nodo nodo = json5.leer(json5str);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsonConComillasSimples() throws Exception {
		Json5Motor json5 = new Json5Motor();
		// JSON5 permite comillas simples
		String json5str = "{'nombre': 'test'}";
		Json.Nodo nodo = json5.leer(json5str);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsonConTrailingComma() throws Exception {
		Json5Motor json5 = new Json5Motor();
		// JSON5 permite trailing commas en arreglos
		String json5str = "[1, 2, 3,]";
		Json.Nodo arr = json5.leer(json5str);
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
		assertEquals(3, arr.tamano());
	}

	@Test
	void crearObjeto() throws Exception {
		Json5Motor json5 = new Json5Motor();
		Json.Nodo obj = json5.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
	}

	@Test
	void crearArreglo() throws Exception {
		Json5Motor json5 = new Json5Motor();
		Json.Nodo arr = json5.leer("[]");
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
	}

	@Test
	void ponerYObtener() throws Exception {
		Json5Motor json5 = new Json5Motor();
		Json.Nodo obj = json5.crearObjeto();
		
		obj.obtener("clave1").poner("valor1");
		obj.obtener("clave2").poner(42);
		
		assertEquals("valor1", obj.obtener("clave1").comoCadena());
		assertEquals(42, obj.obtener("clave2").comoEntero());
	}

	@Test
	void agregarAArreglo() throws Exception {
		Json5Motor json5 = new Json5Motor();
		Json.Nodo arr = json5.leer("[]");
		
		arr.agregar("item1");
		arr.agregar("item2");
		arr.agregar("item3");
		
		assertEquals(3, arr.tamano());
	}

	@Test
	void eliminarClave() throws Exception {
		Json5Motor json5 = new Json5Motor();
		String json5str = "{\"x\": 1, \"y\": 2}";
		Json.Nodo obj = json5.leer(json5str);
		
		assertTrue(obj.eliminar("x"));
		assertEquals(1, obj.claves().size());
	}

	@Test
	void obtenerClaves() throws Exception {
		Json5Motor json5 = new Json5Motor();
		String json5str = "{\"a\": 1, \"b\": 2, \"c\": 3}";
		Json.Nodo obj = json5.leer(json5str);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(3, claves.size());
	}

	@Test
	void escribirJson5() throws Exception {
		Json5Motor json5 = new Json5Motor();
		Json.Nodo obj = json5.crearObjeto();
		obj.obtener("config").poner("test");
		
		String resultado = json5.escribir(obj);
		assertNotNull(resultado);
		assertTrue(resultado.contains("config"));
	}

	@Test
	void convertirTipos() throws Exception {
		Json5Motor json5 = new Json5Motor();
		String json5str = "{\"int\": 100, \"float\": 2.71, \"bool\": true}";
		Json.Nodo obj = json5.leer(json5str);
		
		assertEquals(100, obj.obtener("int").comoEntero());
		double d = obj.obtener("float").comoDouble();
		assertTrue(Math.abs(d - 2.71) < 0.01);
		assertTrue(obj.obtener("bool").comoBooleano());
	}

}
