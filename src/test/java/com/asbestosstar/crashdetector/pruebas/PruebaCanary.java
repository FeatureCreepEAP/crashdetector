package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.cargador.CargadorCanary;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el cargador Canary y sus metodos de parseo.
 * Cubre parseo del formato .inf de CanaryMod.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.cargador.CargadorCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorComandoCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorPluginInvalidoCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorConsistenciaHookCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorBaseDeDatosCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorDependenciaPluginCanary",
		"com.asbestosstar.crashdetector.analizador.apps.minecraft.AdvertenciaEjecucionHookCanary" },
		nota = "Cubre parseo de campos en archivos Canary.inf")
class PruebaCanary {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	// ==================== parsearIdModCanary ====================

	@Test
	void parsearIdModCanaryConNombreValido() throws Exception {
		String inf = "name=mi-plugin-canary\nversion=1.0.0";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertFalse(ids.isEmpty());
		assertEquals("mi-plugin-canary", ids.get(0));
	}

	@Test
	void parsearIdModCanaryConDospuntos() throws Exception {
		String inf = "name: canary-mod\nversion: 2.0.0";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("canary-mod", ids.get(0));
	}

	@Test
	void parsearIdModCanarySinNombre() throws Exception {
		String inf = "version=1.0.0\nmain-class=MyPlugin";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModCanaryNombreVacio() throws Exception {
		String inf = "name=\nversion=1.0.0";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertEquals(0, ids.size());
	}

	@Test
	void parsearIdModCanaryConEspacios() throws Exception {
		String inf = "  name  =  spaced-plugin  \nversion=1.0";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("spaced-plugin", ids.get(0));
	}

	@Test
	void parsearIdModCanaryConComentario() throws Exception {
		String inf = "name=plugin # comentario\nversion=1.0.0";
		java.util.List<String> ids = CargadorCanary.parsearIdModCanary(inf);
		assertNotNull(ids);
		assertEquals(1, ids.size());
		assertEquals("plugin", ids.get(0));
	}

	// ==================== parsearVersionModCanary ====================

	@Test
	void parsearVersionModCanaryConVersionValida() throws Exception {
		String inf = "name=plugin\nversion=1.2.3";
		String version = CargadorCanary.parsearVersionModCanary(inf);
		assertNotNull(version);
		assertEquals("1.2.3", version);
	}

	@Test
	void parsearVersionModCanarySinVersion() throws Exception {
		String inf = "name=plugin\nmain-class=MyClass";
		String version = CargadorCanary.parsearVersionModCanary(inf);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModCanaryVersionVacia() throws Exception {
		String inf = "version=\nname=plugin";
		String version = CargadorCanary.parsearVersionModCanary(inf);
		assertNotNull(version);
		assertEquals("", version);
	}

	@Test
	void parsearVersionModCanaryConDospuntos() throws Exception {
		String inf = "version: 2.0.1";
		String version = CargadorCanary.parsearVersionModCanary(inf);
		assertNotNull(version);
		assertEquals("2.0.1", version);
	}

	// ==================== parsearMainModCanary ====================

	@Test
	void parsearMainModCanaryConMainClassValido() throws Exception {
		String inf = "main-class=net.canarymod.MyPlugin\nname=plugin";
		String main = CargadorCanary.parsearMainModCanary(inf);
		assertNotNull(main);
		assertEquals("net.canarymod.MyPlugin", main);
	}

	@Test
	void parsearMainModCanaryConMain() throws Exception {
		String inf = "main=com.example.Plugin\nname=plugin";
		String main = CargadorCanary.parsearMainModCanary(inf);
		assertNotNull(main);
		assertEquals("com.example.Plugin", main);
	}

	@Test
	void parsearMainModCanarySinMain() throws Exception {
		String inf = "name=plugin\nversion=1.0.0";
		String main = CargadorCanary.parsearMainModCanary(inf);
		assertNotNull(main);
		assertEquals("", main);
	}

	// ==================== parsearLifecycleCanary ====================

	@Test
	void parsearLifecycleCanaryConLanguage() throws Exception {
		String inf = "language=java\nname=plugin";
		String lifecycle = CargadorCanary.parsearLifecycleCanary(inf);
		assertNotNull(lifecycle);
		assertEquals("java", lifecycle);
	}

	@Test
	void parsearLifecycleCanaryConLifecycle() throws Exception {
		String inf = "lifecycle=java\nname=plugin";
		String lifecycle = CargadorCanary.parsearLifecycleCanary(inf);
		assertNotNull(lifecycle);
		assertEquals("java", lifecycle);
	}

	@Test
	void parsearLifecycleCanarySinLifecycle() throws Exception {
		String inf = "name=plugin\nversion=1.0.0";
		String lifecycle = CargadorCanary.parsearLifecycleCanary(inf);
		assertNotNull(lifecycle);
		assertEquals("", lifecycle);
	}

	// ==================== parsearDependenciasCanary ====================

	@Test
	void parsearDependenciasCanaryConDependencies() throws Exception {
		String inf = "dependencies=dep1,dep2,dep3\nname=plugin";
		java.util.List<String> deps = CargadorCanary.parsearDependenciasCanary(inf);
		assertNotNull(deps);
		assertEquals(3, deps.size());
		assertTrue(deps.contains("dep1"));
		assertTrue(deps.contains("dep2"));
		assertTrue(deps.contains("dep3"));
	}

	@Test
	void parsearDependenciasCanaryConDepends() throws Exception {
		String inf = "depends=modA,modB\nname=plugin";
		java.util.List<String> deps = CargadorCanary.parsearDependenciasCanary(inf);
		assertNotNull(deps);
		assertEquals(2, deps.size());
		assertTrue(deps.contains("modA"));
		assertTrue(deps.contains("modB"));
	}

	@Test
	void parsearDependenciasCanarySinDependencias() throws Exception {
		String inf = "name=plugin\nversion=1.0.0";
		java.util.List<String> deps = CargadorCanary.parsearDependenciasCanary(inf);
		assertNotNull(deps);
		assertEquals(0, deps.size());
	}

	@Test
	void parsearDependenciasCanaryConEspacios() throws Exception {
		String inf = "dependencies= dep1 , dep2 , dep3 \nname=plugin";
		java.util.List<String> deps = CargadorCanary.parsearDependenciasCanary(inf);
		assertNotNull(deps);
		assertEquals(3, deps.size());
		assertTrue(deps.contains("dep1"));
		assertTrue(deps.contains("dep2"));
		assertTrue(deps.contains("dep3"));
	}

	@Test
	void parsearDependenciasCanarySinDuplicados() throws Exception {
		String inf = "dependencies=dep,dep,dep\nname=plugin";
		java.util.List<String> deps = CargadorCanary.parsearDependenciasCanary(inf);
		assertNotNull(deps);
		assertEquals(1, deps.size());
	}
}
