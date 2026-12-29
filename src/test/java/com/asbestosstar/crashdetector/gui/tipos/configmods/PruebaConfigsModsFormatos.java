package com.asbestosstar.crashdetector.gui.tipos.configmods;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.Properties;

import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.gui.tipos.configmods.EditorPorFormato.Vista;

class PruebaConfigsModsFormatos {
	@Test
	void todosLosEjemplosSeAbrenConElLectorDelEditor() throws Exception {
		for (EjemplosConfigMods ejemplo : EjemplosConfigMods.values()) {
			assertNotNull(ConfigsModsGUI.leerDatos(ejemplo.extension, ejemplo.datos(), true), ejemplo.toString());
		}
		Properties propiedades = (Properties) ConfigsModsGUI.leerDatos("properties",
				EjemplosConfigMods.PROPIEDADES.datos(), true);
		assertEquals("español", propiedades.getProperty("interfaz.idioma"));
	}

	@Test
	void lasExtensionesAlternativasSonCompatiblesConLosEjemplos() throws Exception {
		comprobarAlias(EjemplosConfigMods.YAML, "yml");
		comprobarAlias(EjemplosConfigMods.INI, "cfg");
		comprobarAlias(EjemplosConfigMods.HOCON, "conf");
		comprobarAlias(EjemplosConfigMods.NBT, "dat");
	}

	private void comprobarAlias(EjemplosConfigMods ejemplo, String alias) throws Exception {
		byte[] datos = ejemplo.datos();
		assertEquals(ConfigsModsGUI.leerDatos(ejemplo.extension, datos, true).getClass(),
				ConfigsModsGUI.leerDatos(alias, datos, true).getClass());
		assertEquals(EditorPorFormato.vista(ejemplo.extension), EditorPorFormato.vista(alias));
	}

	@Test
	void asignaUnaVistaALasFamiliasDeFormatos() {
		assertEquals(Vista.OBJETOS, EditorPorFormato.vista("json"));
		assertEquals(Vista.OBJETOS, EditorPorFormato.vista("json5"));
		assertEquals(Vista.BLOQUES, EditorPorFormato.vista("yaml"));
		assertEquals(Vista.BLOQUES, EditorPorFormato.vista("yml"));
		assertEquals(Vista.TABLAS, EditorPorFormato.vista("toml"));
		assertEquals(Vista.SECCIONES, EditorPorFormato.vista("ini"));
		assertEquals(Vista.RUTAS, EditorPorFormato.vista("hocon"));
		assertEquals(Vista.ETIQUETAS, EditorPorFormato.vista("xml"));
		assertEquals(Vista.COMPUESTOS, EditorPorFormato.vista("nbt"));
		assertEquals(Vista.PROPIEDADES, EditorPorFormato.vista("properties"));
	}

	@Test
	void elDibujoEsTranslucidoYNoSeMueveAlDesplazarLaVista() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			BufferedImage imagen = new BufferedImage(20, 20, BufferedImage.TYPE_INT_RGB);
			Graphics2D graficos = imagen.createGraphics();
			graficos.setColor(Color.RED);
			graficos.fillRect(0, 0, 20, 20);
			graficos.dispose();
			EditorPorFormato.DesenhoEditor fondo = new EditorPorFormato.DesenhoEditor(imagen);
			fondo.setSize(200, 160);
			fondo.setBackground(Color.WHITE);
			fondo.setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
			JPanel contenido = new JPanel();
			contenido.setOpaque(false);
			fondo.setView(contenido);
			contenido.setSize(200, 400);
			int antes = pintar(fondo);
			assertNotEquals(Color.WHITE.getRGB(), antes);
			assertNotEquals(Color.RED.getRGB(), antes);
			fondo.setViewPosition(new Point(0, 80));
			assertEquals(new Point(0, 80), fondo.getViewPosition());
			assertEquals(antes, pintar(fondo));
		});
	}

	private int pintar(JViewport fondo) {
		BufferedImage salida = new BufferedImage(200, 160, BufferedImage.TYPE_INT_RGB);
		Graphics2D graficos = salida.createGraphics();
		fondo.paint(graficos);
		graficos.dispose();
		assertEquals(Color.WHITE.getRGB(), salida.getRGB(5, 5));
		return salida.getRGB(175, 130);
	}
}
