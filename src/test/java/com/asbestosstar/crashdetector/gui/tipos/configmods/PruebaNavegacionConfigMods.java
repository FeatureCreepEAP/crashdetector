package com.asbestosstar.crashdetector.gui.tipos.configmods;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.EntradaConfig;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.GrupoConfig;

class PruebaNavegacionConfigMods {
	@Test
	void reservaEspacioParaLasAccionesDeListaInclusoSinListaSeleccionada() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			javax.swing.JTable valores = new javax.swing.JTable(0, 3);
			EditorPorFormato editor = new EditorPorFormato(valores, () -> { }, null);
			editor.mostrar("json", java.util.Collections.emptyList());
			editor.setSize(360, 260);
			distribuir(editor);

			javax.swing.JButton agregar = buscarBoton(editor, "+ ");
			javax.swing.JButton quitar = buscarBoton(editor, "− ");
			org.junit.jupiter.api.Assertions.assertNotNull(agregar);
			org.junit.jupiter.api.Assertions.assertNotNull(quitar);
			for (javax.swing.JButton boton : Arrays.asList(agregar, quitar)) {
				java.awt.Rectangle limites = javax.swing.SwingUtilities.convertRectangle(
						boton.getParent(), boton.getBounds(), editor);
				org.junit.jupiter.api.Assertions.assertTrue(boton.isVisible());
				org.junit.jupiter.api.Assertions.assertTrue(limites.width >= boton.getPreferredSize().width);
				org.junit.jupiter.api.Assertions.assertTrue(limites.height >= boton.getPreferredSize().height);
				org.junit.jupiter.api.Assertions.assertTrue(editor.getVisibleRect().contains(limites));
				org.junit.jupiter.api.Assertions.assertFalse(boton.isEnabled());
			}
		});
	}

	private static void distribuir(java.awt.Container contenedor) {
		contenedor.doLayout();
		for (java.awt.Component componente : contenedor.getComponents()) {
			if (componente instanceof java.awt.Container) distribuir((java.awt.Container) componente);
		}
	}

	private static javax.swing.JButton buscarBoton(java.awt.Container contenedor, String prefijo) {
		for (java.awt.Component componente : contenedor.getComponents()) {
			if (componente instanceof javax.swing.JButton) {
				javax.swing.JButton boton = (javax.swing.JButton) componente;
				if (boton.getText() != null && boton.getText().startsWith(prefijo)) return boton;
			}
			if (componente instanceof java.awt.Container) {
				javax.swing.JButton boton = buscarBoton((java.awt.Container) componente, prefijo);
				if (boton != null) return boton;
			}
		}
		return null;
	}

	@Test
	void conservaElOrdenDeFilasMixtasYLaRutaDeCadaNivel() {
		GrupoConfig objeto = new GrupoConfig(null, "reglas", "json", false);
		GrupoConfig lista = new GrupoConfig(objeto, "reglas.filtros", "[ ]", true);
		GrupoConfig subnodo = new GrupoConfig(lista, "reglas.filtros[1]", "json", false);
		EntradaConfig primero = new EntradaConfig();
		primero.ruta = "reglas.filtros[0]";
		EntradaConfig tercero = new EntradaConfig();
		tercero.ruta = "reglas.filtros[2]";
		objeto.hijos.add(lista);
		lista.hijos.addAll(Arrays.asList(primero, subnodo, tercero));

		assertEquals(Arrays.asList(primero, subnodo, tercero), lista.hijos);
		assertSame(lista, subnodo.padre);
		assertSame(objeto, lista.padre);
		assertEquals("filtros", lista.nombre);
		assertEquals("[1]", subnodo.nombre);
		assertEquals("activo", subnodo.nombreDeHijo("reglas.filtros[1].activo"));
		assertEquals("[0]", EditorPorFormato.rutaRelativa(lista, primero.ruta, EditorPorFormato.Vista.OBJETOS));
		assertEquals("- [2]", EditorPorFormato.rutaRelativa(lista, tercero.ruta, EditorPorFormato.Vista.BLOQUES));
		assertEquals("[1]", EditorPorFormato.rutaRelativa(lista, subnodo.ruta, EditorPorFormato.Vista.OBJETOS));
	}
}
