package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.JButton;

import org.junit.jupiter.api.Test;

class PruebaConfigsModsGUIYunenoms {

	private static final String CLASE = "com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUIYunenoms";

	private Class<?> cargar() throws Exception {
		return Class.forName(CLASE, false, PruebaConfigsModsGUIYunenoms.class.getClassLoader());
	}

	@Test
	void laClaseExisteYExtiendeElEditorAbstracto() throws Exception {
		Class<?> c = cargar();
		assertNotNull(c);
		assertEquals("com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI",
				c.getSuperclass().getName());
	}

	@Test
	void yaNoDeclaraElBotonDeDescargaDeDependencias() throws Exception {
		for (Field f : cargar().getDeclaredFields()) {
			assertFalse("botonDescargarDeps".equals(f.getName()), "el campo botonDescargarDeps sigue existiendo");
			assertFalse(f.getType().getSimpleName().contains("DependenciaConfigMods"),
					"campo con tipo de dependencia: " + f.getName());
		}
	}

	@Test
	void soloQuedanLosCuatroBotonesEsperados() throws Exception {
		Set<String> botones = new TreeSet<String>();
		for (Field f : cargar().getDeclaredFields()) {
			if (JButton.class.isAssignableFrom(f.getType())) {
				botones.add(f.getName());
			}
		}
		assertEquals(new TreeSet<String>(
				Arrays.asList("botonAbrir", "botonCerrar", "botonGuardar", "botonRecargar")), botones);
	}

	@Test
	void yaNoDeclaraLosMetodosDeDescarga() throws Exception {
		for (Method m : cargar().getDeclaredMethods()) {
			String n = m.getName();
			assertFalse("accionDescargarDependencias".equals(n), "metodo de descarga presente: " + n);
			assertFalse("actualizarBotonDeps".equals(n), "metodo de descarga presente: " + n);
			assertFalse("descargarTodasLasDependenciasConfigsFaltantes".equals(n),
					"metodo de descarga presente: " + n);
			assertFalse("dependenciasConfigsFaltantesEnCarpetaInstalacion".equals(n),
					"metodo de descarga presente: " + n);
		}
	}

	@Test
	void conservaLaConstanteId() throws Exception {
		Field f = cargar().getDeclaredField("ID");
		assertTrue(Modifier.isStatic(f.getModifiers()));
		assertTrue(Modifier.isFinal(f.getModifiers()));
		assertTrue(Modifier.isPublic(f.getModifiers()));
		assertEquals(String.class, f.getType());
	}

	@Test
	void conservaLosMetodosDelEditor() throws Exception {
		Class<?> c = cargar();
		assertNotNull(c.getDeclaredMethod("id"));
		assertNotNull(c.getDeclaredMethod("init"));
		assertNotNull(c.getDeclaredMethod("recargarApariencia"));
		assertNotNull(c.getDeclaredMethod("obtenerElementosConfigs"));
		assertNotNull(c.getDeclaredMethod("crearPanelBotones"));
	}

	@Test
	void elPanelDeBotonesSigueDevolviendoUnJPanel() throws Exception {
		Method m = cargar().getDeclaredMethod("crearPanelBotones");
		assertEquals(javax.swing.JPanel.class, m.getReturnType());
		assertTrue(Modifier.isPrivate(m.getModifiers()));
	}
}
