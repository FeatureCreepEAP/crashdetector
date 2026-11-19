package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.cargador.CargadorBukkit;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el cargador Bukkit y sus metodos de parseo YAML.
 * Cubre parseo de plugin.yml y paper-plugin.yml.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.cargador.CargadorBukkit" },
		nota = "Cubre parseo de campos en archivos YAML de Bukkit y Paper")
class PruebaBukkit {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	// ==================== parsearIdModBukkit ====================

	@Test
	void parsearIdModBukkitConNombreValido() throws Exception {
		String yaml = "name: mi-plugin-bukkit\nversion: 1.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("mi-plugin-bukkit", ids.get(0));
	}

	@Test
	void parsearIdModBukkitSinEspacios() throws Exception {
		String yaml = "name: bukkit-mod\nversion: 2.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("bukkit-mod", ids.get(0));
	}

	@Test
	void parsearIdModBukkitConEspaciosEnYAML() throws Exception {
		String yaml = "  name  :  spaced-plugin  \nversion: 2.5";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("spaced-plugin", ids.get(0));
	}

	@Test
	void parsearIdModBukkitSinNombre() throws Exception {
		String yaml = "version: 1.0.0\nmain: MyPlugin";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModBukkitNombreVacio() throws Exception {
		String yaml = "name: ''\nversion: 1.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModBukkitConComillas() throws Exception {
		String yaml = "name: \"my-quoted-plugin\"\nversion: 1.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("my-quoted-plugin", ids.get(0));
	}

	@Test
	void parsearIdModBukkitConComillasSimples() throws Exception {
		String yaml = "name: 'simple-quoted'\nversion: 1.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("simple-quoted", ids.get(0));
	}

	@Test
	void parsearIdModBukkitConComentario() throws Exception {
		String yaml = "name: plugin # esto es un comentario\nversion: 1.0.0";
		java.util.List<String> ids = CargadorBukkit.parsearIdModBukkit(yaml);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("plugin", ids.get(0));
	}

	// ==================== parsearVersionModBukkit ====================

	@Test
	void parsearVersionModBukkitConVersionValida() throws Exception {
		String yaml = "name: plugin\nversion: 1.2.3";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("1.2.3", version);
	}

	@Test
	void parsearVersionModBukkitSinVersion() throws Exception {
		String yaml = "name: plugin\nmain: MyClass";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModBukkitVersionVacia() throws Exception {
		String yaml = "version: ''\nname: plugin";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModBukkitConEspacios() throws Exception {
		String yaml = "version:   2.0.1   ";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("2.0.1", version);
	}

	@Test
	void parsearVersionModBukkitConComillas() throws Exception {
		String yaml = "version: \"1.5.2\"";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("1.5.2", version);
	}

	@Test
	void parsearVersionModBukkitConComentario() throws Exception {
		String yaml = "version: 2.1.0 # version actual";
		String version = CargadorBukkit.parsearVersionModBukkit(yaml);
		assertNotNull(version);
		assertEquals("2.1.0", version);
	}

	// ==================== parsearMainModBukkit ====================

	@Test
	void parsearMainModBukkitConMainValido() throws Exception {
		String yaml = "main: net.bukkit.MyPlugin\nname: plugin";
		String main = CargadorBukkit.parsearMainModBukkit(yaml);
		assertNotNull(main);
		assertEquals("net.bukkit.MyPlugin", main);
	}

	@Test
	void parsearMainModBukkitSinMain() throws Exception {
		String yaml = "name: plugin\nversion: 1.0.0";
		String main = CargadorBukkit.parsearMainModBukkit(yaml);
		assertNotNull(main);
		assertEquals("", main);
	}

	@Test
	void parsearMainModBukkitConComillas() throws Exception {
		String yaml = "main: \"org.example.PluginClass\"";
		String main = CargadorBukkit.parsearMainModBukkit(yaml);
		assertNotNull(main);
		assertEquals("org.example.PluginClass", main);
	}

	@Test
	void parsearMainModBukkitMainVacio() throws Exception {
		String yaml = "main: ''\nname: plugin";
		String main = CargadorBukkit.parsearMainModBukkit(yaml);
		assertNotNull(main);
		assertEquals("", main);
	}

	@Test
	void parsearMainModBukkitConEspacios() throws Exception {
		String yaml = "main:   com.package.MainClass   ";
		String main = CargadorBukkit.parsearMainModBukkit(yaml);
		assertNotNull(main);
		assertEquals("com.package.MainClass", main);
	}
}
