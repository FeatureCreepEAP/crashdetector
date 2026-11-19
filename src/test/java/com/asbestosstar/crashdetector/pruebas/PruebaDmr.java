package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.dmr.Dmr;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema DMR (JBoss Dynamic Model Representation).
 * DMR es un formato específico de JBoss para representar modelos de configuración.
 * Cubre el motor disponible: JBoss DMR.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.dmr.Dmr",
		"com.asbestosstar.crashdetector.config.dmr.DmrJBoss" },
		nota = "Cubre parseo, escritura y conversiones de DMR. Prueba el motor JBoss.")
class PruebaDmr {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Dmr.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor DMR disponible");
	}

	@Test
	void crearObjeto() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
	}

	@Test
	void leerDmrSimple() throws Exception {
		String dmr = "\"valor\"";
		Json.Nodo nodo = Dmr.leer(dmr);
		assertNotNull(nodo);
	}

	@Test
	void leerJsonDesdeBytes() throws Exception {
		String json = "{\"clave\":\"valor\"}";
		byte[] bytes = Dmr.escribirBytes(Dmr.leerJson(json));
		Json.Nodo nodo = Dmr.leerBytes(bytes);
		assertNotNull(nodo);
	}

	@Test
	void escribirDmr() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("campo").poner("valor");
		
		String dmr = Dmr.escribir(obj);
		assertNotNull(dmr);
	}

	@Test
	void escribirJSON() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("nombre").poner("test");
		
		String json = Dmr.escribirJson(obj);
		assertNotNull(json);
		assertTrue(json.contains("nombre") || json.contains("test"));
	}

	@Test
	void escribirBytes() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("datos").poner("binarios");
		
		byte[] bytes = Dmr.escribirBytes(obj);
		assertNotNull(bytes);
		assertTrue(bytes.length > 0);
	}

	@Test
	void leerJsonDesdeString() throws Exception {
		String json = "{\"x\":1,\"y\":2}";
		Json.Nodo nodo = Dmr.leerJson(json);
		assertNotNull(nodo);
	}

	@Test
	void roundTripJSON() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("campo1").poner("valor1");
		obj.obtener("campo2").poner("valor2");
		
		String json = Dmr.escribirJson(obj);
		Json.Nodo obj2 = Dmr.leerJson(json);
		assertNotNull(obj2);
	}

	@Test
	void roundTripDMR() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("test").poner("dato");
		
		String dmr = Dmr.escribir(obj);
		Json.Nodo obj2 = Dmr.leer(dmr);
		assertNotNull(obj2);
	}

	@Test
	void roundTripBytes() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("binario").poner("test");
		
		byte[] bytes = Dmr.escribirBytes(obj);
		Json.Nodo obj2 = Dmr.leerBytes(bytes);
		assertNotNull(obj2);
	}

	@Test
	void estructura() throws Exception {
		Json.Nodo obj = Dmr.crearObjeto();
		obj.obtener("nivel1").poner("valor1");
		
		String dmr = Dmr.escribir(obj);
		String json = Dmr.escribirJson(obj);
		
		assertNotNull(dmr);
		assertNotNull(json);
	}
}


