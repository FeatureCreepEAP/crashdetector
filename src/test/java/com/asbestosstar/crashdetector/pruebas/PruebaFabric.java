package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.cargador.CargadorFabric;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el cargador Fabric y sus metodos de parseo JSON.
 * Cubre tanto fabric.mod.json como quilt.mod.json.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.cargador.CargadorFabric" },
		nota = "Cubre parseo de IDs y versiones en fabric.mod.json y quilt.mod.json")
class PruebaFabric {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	// ==================== parsearIdModFabric ====================

	@Test
	void parsearIdModFabricConJSONValido() throws Exception {
		String json = "{\"id\":\"mi-modulo-fabric\",\"version\":\"1.0.0\"}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("mi-modulo-fabric", ids.get(0));
	}

	@Test
	void parsearIdModFabricSinEspacios() throws Exception {
		String json = "{\"id\":\"fabric-mod\"}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("fabric-mod", ids.get(0));
	}

	@Test
	void parsearIdModFabricConEspaciosEnJSON() throws Exception {
		String json = "{  \"id\" : \"spaced-mod\" , \"version\" : \"2.5\"  }";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("spaced-mod", ids.get(0));
	}

	@Test
	void parsearIdModFabricConProvides() throws Exception {
		String json = "{\"id\":\"main-mod\",\"provides\":[\"dep1\",\"dep2\"]}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(3, ids.size());
		assertTrue(ids.contains("main-mod"));
		assertTrue(ids.contains("dep1"));
		assertTrue(ids.contains("dep2"));
	}

	@Test
	void parsearIdModFabricProveesVacio() throws Exception {
		String json = "{\"id\":\"mod\",\"provides\":[]}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
	}

	@Test
	void parsearIdModFabricSinId() throws Exception {
		String json = "{\"version\":\"1.0.0\"}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModFabricConIdVacio() throws Exception {
		String json = "{\"id\":\"\"}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModFabricRegexFallback() throws Exception {
		String json = "\"id\": \"rescue-id\", \"version\": \"1.0\"";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("rescue-id", ids.get(0));
	}

	@Test
	void parsearIdModFabricSinDuplicados() throws Exception {
		String json = "{\"id\":\"mod\",\"provides\":[\"mod\"]}";
		java.util.List<String> ids = CargadorFabric.parsearIdModFabric(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
	}

	// ==================== parsearVersionModFabric ====================

	@Test
	void parsearVersionModFabricConJSONValido() throws Exception {
		String json = "{\"id\":\"mod\",\"version\":\"1.2.3\"}";
		String version = CargadorFabric.parsearVersionModFabric(json);
		assertNotNull(version);
		assertEquals("1.2.3", version);
	}

	@Test
	void parsearVersionModFabricSinVersion() throws Exception {
		String json = "{\"id\":\"mod\"}";
		String version = CargadorFabric.parsearVersionModFabric(json);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModFabricVersionVacia() throws Exception {
		String json = "{\"version\":\"\"}";
		String version = CargadorFabric.parsearVersionModFabric(json);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModFabricConEspacios() throws Exception {
		String json = "{  \"version\" : \"2.0.1\"  }";
		String version = CargadorFabric.parsearVersionModFabric(json);
		assertNotNull(version);
		assertEquals("2.0.1", version);
	}

	@Test
	void parsearVersionModFabricRegexFallback() throws Exception {
		String texto = "\"version\": \"3.2.1\", \"id\": \"test\"";
		String version = CargadorFabric.parsearVersionModFabric(texto);
		assertNotNull(version);
		assertEquals("3.2.1", version);
	}

	// ==================== parsearIdModQuilt ====================

	@Test
	void parsearIdModQuiltConJSONValido() throws Exception {
		String json = "{\"quilt_loader\":{\"id\":\"quilt-mod\"}}";
		java.util.List<String> ids = CargadorFabric.parsearIdModQuilt(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("quilt-mod", ids.get(0));
	}

	@Test
	void parsearIdModQuiltSinQuiltLoader() throws Exception {
		String json = "{\"id\":\"fabric-mod\"}";
		java.util.List<String> ids = CargadorFabric.parsearIdModQuilt(json);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModQuiltRegexFallback() throws Exception {
		String json = "\"quilt_loader\" : { \"id\" : \"rescue-quilt\" }";
		java.util.List<String> ids = CargadorFabric.parsearIdModQuilt(json);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("rescue-quilt", ids.get(0));
	}

	// ==================== parsearVersionModQuilt ====================

	@Test
	void parsearVersionModQuiltConJSONValido() throws Exception {
		String json = "{\"quilt_loader\":{\"version\":\"1.0.0\"}}";
		String version = CargadorFabric.parsearVersionModQuilt(json);
		assertNotNull(version);
		assertEquals("1.0.0", version);
	}

	@Test
	void parsearVersionModQuiltSinVersion() throws Exception {
		String json = "{\"quilt_loader\":{}}";
		String version = CargadorFabric.parsearVersionModQuilt(json);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModQuiltRegexFallback() throws Exception {
		String json = "\"quilt_loader\" : { \"version\" : \"2.5.0\" }";
		String version = CargadorFabric.parsearVersionModQuilt(json);
		assertNotNull(version);
		assertEquals("2.5.0", version);
	}
}
