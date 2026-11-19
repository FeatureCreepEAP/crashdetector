package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de JSON (parseo, escritura y conversiones).
 * Cubre los motores disponibles: Gson, JBoss DMR y json-simple.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json.Json",
		"com.asbestosstar.crashdetector.config.json.JsonGson",
		"com.asbestosstar.crashdetector.config.json.JsonDMR",
		"com.asbestosstar.crashdetector.config.json.JsonSimple" },
		nota = "Cubre parseo, escritura y conversiones de JSON. Prueba todos los motores disponibles.")
class PruebaJson {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Json.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber al menos un motor JSON disponible");
	}

	@Test
	void leerObjeto() throws Exception {
		String json = "{\"clave\":\"valor\"}";  
		Json.Nodo nodo = Json.leer(json);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerArreglo() throws Exception {
		String json = "[1,2,3]";
		Json.Nodo nodo = Json.leer(json);
		assertNotNull(nodo);
		assertTrue(nodo.esArreglo());
		assertEquals(3, nodo.tamano());
	}

	@Test
	void crearYEscribirObjeto() throws Exception {
		Json.Nodo obj = Json.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
		
		obj.obtener("nombre").poner("test");
		String json = Json.escribir(obj);
		assertNotNull(json);
		assertTrue(json.contains("nombre"));
		assertTrue(json.contains("test"));
	}

	@Test
	void obtenerClave() throws Exception {
		String json = "{\"nombre\":\"Juan\",\"edad\":30}";
		Json.Nodo nodo = Json.leer(json);
		
		Json.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Juan", nombre.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Json.Nodo obj = Json.crearObjeto();
		obj.obtener("clave").poner("valor");
		
		Json.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void eliminarClave() throws Exception {
		String json = "{\"a\":1,\"b\":2}";
		Json.Nodo obj = Json.leer(json);
		
		assertTrue(obj.eliminar("a"));
		assertFalse(obj.eliminar("inexistente"));
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(1, claves.size());
	}

	@Test
	void obtenerClaves() throws Exception {
		String json = "{\"x\":1,\"y\":2,\"z\":3}";
		Json.Nodo obj = Json.leer(json);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(3, claves.size());
		assertTrue(claves.contains("x"));
		assertTrue(claves.contains("y"));
		assertTrue(claves.contains("z"));
	}

	@Test
	void agregarAArreglo() throws Exception {
		Json.Nodo arr = Json.leer("[1,2]");
		assertNotNull(arr);
		assertEquals(2, arr.tamano());
		
		arr.agregar(3);
		assertEquals(3, arr.tamano());
	}

	@Test
	void obtenerPorIndice() throws Exception {
		String json = "[\"a\",\"b\",\"c\"]";
		Json.Nodo arr = Json.leer(json);
		
		Json.Nodo primer = arr.en(0);
		assertNotNull(primer);
		assertEquals("a", primer.comoCadena());
		
		Json.Nodo tercero = arr.en(2);
		assertNotNull(tercero);
		assertEquals("c", tercero.comoCadena());
	}

	@Test
	void tamanoArreglo() throws Exception {
		String json = "[1,2,3,4,5]";
		Json.Nodo arr = Json.leer(json);
		assertEquals(5, arr.tamano());
	}

	@Test
	void convertirAEntero() throws Exception {
		String json = "{\"valor\":42}";
		Json.Nodo obj = Json.leer(json);
		Json.Nodo valor = obj.obtener("valor");
		
		assertEquals(42, valor.comoEntero());
	}

	@Test
	void convertirADouble() throws Exception {
		String json = "{\"decimal\":3.14}";
		Json.Nodo obj = Json.leer(json);
		Json.Nodo valor = obj.obtener("decimal");
		
		double d = valor.comoDouble();
		assertTrue(Math.abs(d - 3.14) < 0.01);
	}

	@Test
	void convertirABooleano() throws Exception {
		String json = "{\"si\":true,\"no\":false}";
		Json.Nodo obj = Json.leer(json);
		
		assertTrue(obj.obtener("si").comoBooleano());
		assertFalse(obj.obtener("no").comoBooleano());
	}

	@Test
	void convertirACadena() throws Exception {
		String json = "{\"texto\":\"hola mundo\"}";
		Json.Nodo obj = Json.leer(json);
		Json.Nodo texto = obj.obtener("texto");
		
		assertEquals("hola mundo", texto.comoCadena());
	}

	@Test
	void objetoAnidado() throws Exception {
		String json = "{\"persona\":{\"nombre\":\"Ana\",\"edad\":25}}";
		Json.Nodo obj = Json.leer(json);
		Json.Nodo persona = obj.obtener("persona");
		
		assertNotNull(persona);
		assertTrue(persona.esObjeto());
		assertEquals("Ana", persona.obtener("nombre").comoCadena());
		assertEquals(25, persona.obtener("edad").comoEntero());
	}
}
