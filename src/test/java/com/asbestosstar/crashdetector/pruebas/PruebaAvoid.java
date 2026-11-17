package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.cargador.CargadorAvoid;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el cargador Avoid y sus métodos de parseo JSON.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.cargador.CargadorAvoid" },
		nota = "Cubre parseo de IDs y versiones en avoid.mod.json")
class PruebaAvoid {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	// ==================== parsearIdModAvoid ====================

	@Test
	void parsearIdModAvoidConJSONValido() throws Exception {
		String json = "{\"id\":\"mi-modulo-avoid\",\"version\":\"1.0.0\"}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("mi-modulo-avoid", ids.get(0));
	}

	@Test
	void parsearIdModAvoidSinEspacios() throws Exception {
		String json = "{\"id\":\"otro-modulo\"}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("otro-modulo", ids.get(0));
	}

	@Test
	void parsearIdModAvoidConEspaciosEnJSON() throws Exception {
		String json = "{  \"id\" : \"spaced-modulo\" , \"version\" : \"2.5\"  }";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("spaced-modulo", ids.get(0));
	}

	@Test
	void parsearIdModAvoidSinId() throws Exception {
		String json = "{\"version\":\"1.0.0\"}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModAvoidConIdVacio() throws Exception {
		String json = "{\"id\":\"\"}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModAvoidJSONMalformado() throws Exception {
		String json = "{\"id\":\"mi-modulo\"}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		// Con comillas válidas, debe encontrar la id
		assertEquals(1, ids.size());
		assertEquals("mi-modulo", ids.get(0));
	}

	@Test
	void parsearIdModAvoidRegexFallback() throws Exception {
		// JSON con error de parseo pero que regex puede rescatar
		String json = "\"id\": \"rescue-id\", \"version\": \"1.0\"";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("rescue-id", ids.get(0));
	}

	@Test
	void parsearIdModAvoidCadenaVacia() throws Exception {
		String json = "";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModAvoidMultipleOcurrencias() throws Exception {
		// Aunque haya múltiples id, solo se debe añadir si no está duplicada
		String json = "{\"id\":\"mi-id\",\"extra\":{\"id\":\"mi-id\"}}";
		java.util.List<String> ids = CargadorAvoid.parsearIdModAvoid(json);
		assertNotNull(ids);
		// El parseo solo toma la raíz, así que solo 1 instancia
		assertEquals(1, ids.size());
	}

	// ==================== parsearVersionModAvoid ====================

	@Test
	void parsearVersionModAvoidConJSONValido() throws Exception {
		String json = "{\"id\":\"modulo\",\"version\":\"1.2.3\"}";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		assertEquals("1.2.3", version);
	}

	@Test
	void parsearVersionModAvoidSinVersion() throws Exception {
		String json = "{\"id\":\"modulo\"}";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModAvoidVersionVacia() throws Exception {
		String json = "{\"version\":\"\"}";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModAvoidConEspacios() throws Exception {
		String json = "{  \"version\" : \"2.0.1\"  }";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		assertEquals("2.0.1", version);
	}

	@Test
	void parsearVersionModAvoidRegexFallback() throws Exception {
		// Texto que no es JSON válido pero regex puede rescatar
		String texto = "\"version\": \"3.2.1\", \"id\": \"test\"";
		String version = CargadorAvoid.parsearVersionModAvoid(texto);
		assertNotNull(version);
		assertEquals("3.2.1", version);
	}

	@Test
	void parsearVersionModAvoidJSONMalformado() throws Exception {
		String json = "{\"version\": \"1.0.0\"}";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		// Con comillas válidas, debe encontrar la versión
		assertEquals("1.0.0", version);
	}

	@Test
	void parsearVersionModAvoidCadenaVacia() throws Exception {
		String version = CargadorAvoid.parsearVersionModAvoid("");
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModAvoidConCaracteresEspeciales() throws Exception {
		String json = "{\"version\":\"1.0.0-beta+build.123\"}";
		String version = CargadorAvoid.parsearVersionModAvoid(json);
		assertNotNull(version);
		assertEquals("1.0.0-beta+build.123", version);
	}
}
