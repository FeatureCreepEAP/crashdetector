package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonSimple;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor JSON Simple.
 * Valida el comportamiento particular de la librería json-simple.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json.JsonSimple" },
		nota = "Cubre casos específicos del motor json-simple: parseo ligero, conversiones.")
class PruebaJsonSimple {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		JsonSimple simple = new JsonSimple();
		String nombre = simple.nombre();
		assertNotNull(nombre);
		assertFalse(nombre.isEmpty());
	}

	@Test
	void leerJsonSimple() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "{\"clave\":\"valor\"}";
		Json.Nodo nodo = simple.leer(json);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerArregloSimple() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "[1,2,3]";
		Json.Nodo arr = simple.leer(json);
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
		assertEquals(3, arr.tamano());
	}

	@Test
	void crearObjeto() throws Exception {
		JsonSimple simple = new JsonSimple();
		Json.Nodo obj = simple.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
	}

	@Test
	void agregarAlArreglo() throws Exception {
		JsonSimple simple = new JsonSimple();
		Json.Nodo arr = simple.leer("[]");
		
		arr.agregar(1);
		arr.agregar(2);
		arr.agregar(3);
		
		assertEquals(3, arr.tamano());
		assertEquals(1, arr.en(0).comoEntero());
		assertEquals(2, arr.en(1).comoEntero());
		assertEquals(3, arr.en(2).comoEntero());
	}

	@Test
	void ponerYObtenerClave() throws Exception {
		JsonSimple simple = new JsonSimple();
		Json.Nodo obj = simple.crearObjeto();
		
		obj.obtener("nombre").poner("Carlos");
		obj.obtener("edad").poner(28);
		
		assertEquals("Carlos", obj.obtener("nombre").comoCadena());
		assertEquals(28, obj.obtener("edad").comoEntero());
	}

	@Test
	void eliminarClave() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "{\"x\":10,\"y\":20}";
		Json.Nodo obj = simple.leer(json);
		
		assertTrue(obj.eliminar("x"));
		assertEquals(1, obj.claves().size());
	}

	@Test
	void obtenerClaves() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "{\"a\":1,\"b\":2,\"c\":3}";
		Json.Nodo obj = simple.leer(json);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(3, claves.size());
	}

	@Test
	void escribirJson() throws Exception {
		JsonSimple simple = new JsonSimple();
		Json.Nodo obj = simple.crearObjeto();
		obj.obtener("test").poner("valor");
		
		String json = simple.escribir(obj);
		assertNotNull(json);
		assertTrue(json.contains("test"));
		assertTrue(json.contains("valor"));
	}

	@Test
	void convertirEnteros() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "{\"valor\":123}";
		Json.Nodo obj = simple.leer(json);
		
		assertEquals(123, obj.obtener("valor").comoEntero());
	}

	@Test
	void convertirBooleanos() throws Exception {
		JsonSimple simple = new JsonSimple();
		String json = "{\"verdadero\":true,\"falso\":false}";
		Json.Nodo obj = simple.leer(json);
		
		assertTrue(obj.obtener("verdadero").comoBooleano());
		assertFalse(obj.obtener("falso").comoBooleano());
	}


}
