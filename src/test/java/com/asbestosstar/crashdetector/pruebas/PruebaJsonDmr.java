package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonDMR;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor JSON DMR (JBoss Dynamic Model Representation).
 * Valida el comportamiento particular de la librería jboss-dmr para JSON.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json.JsonDMR" },
		nota = "Cubre casos específicos del motor DMR: conversión a ModelNode, validación de tipos.")
class PruebaJsonDmr {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		JsonDMR dmr = new JsonDMR();
		String nombre = dmr.nombre();
		assertNotNull(nombre);
		assertFalse(nombre.isEmpty());
	}

	@Test
	void leerJsonConDmr() throws Exception {
		JsonDMR dmr = new JsonDMR();
		String json = "{\"clave\":\"valor\"}";
		Json.Nodo nodo = dmr.leer(json);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerArregloConDmr() throws Exception {
		JsonDMR dmr = new JsonDMR();
		String json = "[10,20,30]";
		Json.Nodo arr = dmr.leer(json);
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
		assertEquals(3, arr.tamano());
	}

	@Test
	void crearObjeto() throws Exception {
		JsonDMR dmr = new JsonDMR();
		Json.Nodo obj = dmr.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
	}

	@Test
	void crearArreglo() throws Exception {
		JsonDMR dmr = new JsonDMR();
		Json.Nodo arr = dmr.leer("[]");
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
	}

	@Test
	void ponerValores() throws Exception {
		JsonDMR dmr = new JsonDMR();
		Json.Nodo obj = dmr.crearObjeto();
		
		obj.obtener("aplicacion").poner("minecraft");
		obj.obtener("version").poner(1);
		obj.obtener("habilitado").poner(true);
		
		assertEquals("minecraft", obj.obtener("aplicacion").comoCadena());
		assertEquals(1, obj.obtener("version").comoEntero());
	}

	@Test
	void agregarAArreglo() throws Exception {
		JsonDMR dmr = new JsonDMR();
		Json.Nodo arr = dmr.leer("[]");
		
		arr.agregar("primer");
		arr.agregar("segundo");
		arr.agregar("tercero");
		
		assertEquals(3, arr.tamano());
	}

	@Test
	void eliminarClave() throws Exception {
		JsonDMR dmr = new JsonDMR();
		String json = "{\"a\":1,\"b\":2}";
		Json.Nodo obj = dmr.leer(json);
		
		assertTrue(obj.eliminar("a"));
		assertEquals(1, obj.claves().size());
	}

	@Test
	void escribirJson() throws Exception {
		JsonDMR dmr = new JsonDMR();
		Json.Nodo obj = dmr.crearObjeto();
		obj.obtener("mensaje").poner("hello");
		
		String json = dmr.escribir(obj);
		assertNotNull(json);
		assertTrue(json.contains("mensaje"));
	}

	@Test
	void estructuraCompleja() throws Exception {
		JsonDMR dmr = new JsonDMR();
		String json = "{\"servidores\":[{\"nombre\":\"srv1\"},{\"nombre\":\"srv2\"}]}";
		Json.Nodo obj = dmr.leer(json);
		
		Json.Nodo servidores = obj.obtener("servidores");
		assertNotNull(servidores);
		assertTrue(servidores.esArreglo());
		assertEquals(2, servidores.tamano());
	}

	@Test
	void convertirTipos() throws Exception {
		JsonDMR dmr = new JsonDMR();
		String json = "{\"int\":42,\"double\":3.14,\"bool\":true,\"str\":\"test\"}";
		Json.Nodo obj = dmr.leer(json);
		
		assertEquals(42, obj.obtener("int").comoEntero());
		double d = obj.obtener("double").comoDouble();
		assertTrue(Math.abs(d - 3.14) < 0.01);
		assertTrue(obj.obtener("bool").comoBooleano());
		assertEquals("test", obj.obtener("str").comoCadena());
	}


}
