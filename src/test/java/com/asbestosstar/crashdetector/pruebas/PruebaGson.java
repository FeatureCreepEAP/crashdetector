package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonGson;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor JSON Gson.
 * Valida el comportamiento particular de la librería Google Gson.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.json.JsonGson" },
		nota = "Cubre casos específicos del motor Gson: serialización, nulls, tipos anidados.")
class PruebaGson {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		JsonGson gson = new JsonGson();
		String nombre = gson.nombre();
		assertNotNull(nombre);
		assertFalse(nombre.isEmpty());
	}

	@Test
	void leerJsonConNulls() throws Exception {
		JsonGson gson = new JsonGson();
		String json = "{\"clave\":null,\"otro\":\"valor\"}";
		Json.Nodo nodo = gson.leer(json);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void escribirJsonConValoresEspeciales() throws Exception {
		JsonGson gson = new JsonGson();
		Json.Nodo obj = gson.crearObjeto();
		obj.obtener("texto").poner("valor");
		obj.obtener("numero").poner(42);
		obj.obtener("decimal").poner(3.14);
		obj.obtener("booleano").poner(true);
		
		String json = gson.escribir(obj);
		assertNotNull(json);
		assertTrue(json.contains("texto"));
		assertTrue(json.contains("42"));
	}

	@Test
	void crearArregloConGson() throws Exception {
		JsonGson gson = new JsonGson();
		Json.Nodo arr = gson.leer("[]");
		assertNotNull(arr);
		assertTrue(arr.esArreglo());
		
		arr.agregar("primer");
		arr.agregar("segundo");
		arr.agregar(123);
		
		assertEquals(3, arr.tamano());
	}

	@Test
	void roundTripConGson() throws Exception {
		JsonGson gson = new JsonGson();
		String jsonOriginal = "{\"nombre\":\"test\",\"activo\":true,\"puntos\":99}";
		
		Json.Nodo leido = gson.leer(jsonOriginal);
		String reescrito = gson.escribir(leido);
		
		Json.Nodo releido = gson.leer(reescrito);
		assertNotNull(releido);
		assertEquals("test", releido.obtener("nombre").comoCadena());
	}

	@Test
	void obtenerValoresAnidados() throws Exception {
		JsonGson gson = new JsonGson();
		String json = "{\"usuario\":{\"perfil\":{\"edad\":30}}}";
		Json.Nodo nodo = gson.leer(json);
		
		Json.Nodo usuario = nodo.obtener("usuario");
		assertNotNull(usuario);
		Json.Nodo perfil = usuario.obtener("perfil");
		assertNotNull(perfil);
		Json.Nodo edad = perfil.obtener("edad");
		assertEquals(30, edad.comoEntero());
	}

	@Test
	void convertirTiposConGson() throws Exception {
		JsonGson gson = new JsonGson();
		String json = "{\"entero\":42,\"decimal\":3.14159,\"texto\":\"hola\",\"flag\":false}";
		Json.Nodo obj = gson.leer(json);
		
		assertEquals(42, obj.obtener("entero").comoEntero());
		double d = obj.obtener("decimal").comoDouble();
		assertTrue(Math.abs(d - 3.14159) < 0.0001);
		assertEquals("hola", obj.obtener("texto").comoCadena());
		assertFalse(obj.obtener("flag").comoBooleano());
	}

	@Test
	void operacionesEnArreglos() throws Exception {
		JsonGson gson = new JsonGson();
		String json = "[\"a\",\"b\",\"c\"]";
		Json.Nodo arr = gson.leer(json);
		
		assertEquals("a", arr.en(0).comoCadena());
		assertEquals("b", arr.en(1).comoCadena());
		assertEquals("c", arr.en(2).comoCadena());
	}

	@Test
	void borrarClavesObjeto() throws Exception {
		JsonGson gson = new JsonGson();
		String json = "{\"a\":1,\"b\":2,\"c\":3}";
		Json.Nodo obj = gson.leer(json);
		
		assertTrue(obj.eliminar("a"));
		assertEquals(2, obj.claves().size());
		assertFalse(obj.eliminar("inexistente"));
	}


}
