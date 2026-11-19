package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json5.Json5;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de JSON5 (parseo y escritura).
 * Cubre el formato JSON5 con soporte para comentarios y sintaxis flexible.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json5.Json5" },
		nota = "Cubre parseo y escritura de JSON5. Prueba el motor json5-java.")
class PruebaJson5 {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Json5.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor JSON5 disponible");
	}

	@Test
	void leerObjetoJson5() throws Exception {
		String json5 = "{clave: 'valor'}";
		Json.Nodo nodo = Json5.leer(json5);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerObjetoConComentarios() throws Exception {
		String json5 = "{\n" +
				"\t// comentario de linea\n" +
				"\tclave: 'valor',\n" +
				"\t/* comentario de bloque */\n" +
				"\totra: 42\n" +
				"}";
		Json.Nodo nodo = Json5.leer(json5);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void crearYEscribir() throws Exception {
		Json.Nodo obj = Json5.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
		
		obj.obtener("nombre").poner("test");
		String json5 = Json5.escribir(obj);
		assertNotNull(json5);
		assertTrue(json5.contains("nombre"));
	}

	@Test
	void obtenerClaveJson5() throws Exception {
		String json5 = "{nombre: 'Juan', edad: 30}";
		Json.Nodo nodo = Json5.leer(json5);
		
		Json.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Juan", nombre.comoCadena());
	}

	@Test
	void ponerClaveJson5() throws Exception {
		Json.Nodo obj = Json5.crearObjeto();
		obj.obtener("clave").poner("valor");
		
		Json.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void leerArregloJson5() throws Exception {
		String json5 = "[1, 2, 3, 'cuatro']";
		Json.Nodo nodo = Json5.leer(json5);
		assertNotNull(nodo);
		assertTrue(nodo.esArreglo());
		assertEquals(4, nodo.tamano());
	}

	@Test
	void convertirAEnteroJson5() throws Exception {
		String json5 = "{valor: 42}";
		Json.Nodo obj = Json5.leer(json5);
		Json.Nodo valor = obj.obtener("valor");
		
		assertEquals(42, valor.comoEntero());
	}

	@Test
	void convertirADoubleJson5() throws Exception {
		String json5 = "{decimal: 3.14}";
		Json.Nodo obj = Json5.leer(json5);
		Json.Nodo valor = obj.obtener("decimal");
		
		double d = valor.comoDouble();
		assertTrue(Math.abs(d - 3.14) < 0.01);
	}

	@Test
	void convertirABooleanoJson5() throws Exception {
		String json5 = "{si: true, no: false}";
		Json.Nodo obj = Json5.leer(json5);
		
		assertTrue(obj.obtener("si").comoBooleano());
		assertFalse(obj.obtener("no").comoBooleano());
	}


}
