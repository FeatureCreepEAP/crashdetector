package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;

class PruebaContrasteGUI {

	@Test
	void ajustaTextoDeBotonCuandoCoincideConElFondoPersonalizado() throws Exception {
		String aparienciaAnterior = UIManager.getLookAndFeel().getClass().getName();
		try {
			UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
			JButton boton = new JButton("Prueba");
			CrashDetectorGUI.estilizarBoton(boton, Color.WHITE, Color.WHITE);

			assertTrue(contraste(boton.getForeground(), boton.getBackground()) >= 4.5,
					"El texto del botón debe contrastar con el fondo");

			JPanel fondoOscuroParaBoton = new JPanel();
			fondoOscuroParaBoton.setBackground(Color.BLACK);
			JButton botonNoOpaco = new JButton("Prueba");
			botonNoOpaco.setOpaque(false);
			botonNoOpaco.setBackground(Color.WHITE);
			botonNoOpaco.setForeground(Color.WHITE);
			fondoOscuroParaBoton.add(botonNoOpaco);
			CrashDetectorGUI.corregirContraste(botonNoOpaco);
			assertTrue(contraste(botonNoOpaco.getForeground(), botonNoOpaco.getBackground()) >= 4.5,
					"El texto del botón debe contrastar con su fondo pintado aunque no sea opaco");

			JComboBox<String> combo = new JComboBox<String>(new String[] { "Opción" });
			Object bordeAnterior = combo.getBorder();
			CrashDetectorGUI.estilizarComboBox(combo, Color.BLACK, Color.BLACK);
			assertTrue(combo.isOpaque(), "El combo debe pintar su propio fondo");
			assertTrue(combo.getBorder() != bordeAnterior, "El combo debe tener un borde visible");
			assertTrue(contraste(combo.getForeground(), combo.getBackground()) >= 4.5,
					"El texto del combo debe contrastar con el fondo");

			JPanel panelComboSinFondo = new JPanel();
			panelComboSinFondo.setBackground(Color.WHITE);
			JComboBox<String> comboSinFondo = new JComboBox<String>(new String[] { "Opción" });
			comboSinFondo.setOpaque(false);
			comboSinFondo.setBackground(new Color(0, 0, 0, 0));
			panelComboSinFondo.add(comboSinFondo);
			CrashDetectorGUI.corregirContraste(comboSinFondo);
			assertTrue(comboSinFondo.isOpaque(), "El combo sin fondo debe hacerse opaco");
			assertTrue(Color.WHITE.equals(comboSinFondo.getBackground()), "El combo debe heredar un fondo visible");
			assertTrue(comboSinFondo.getBorder() != null, "El combo debe recibir un borde visible");

			JTabbedPane pestanas = new JTabbedPane();
			pestanas.addTab("Pestaña", new JPanel());
			CrashDetectorGUI.estilizarPestanas(pestanas, Color.BLACK, Color.BLACK);
			assertTrue(contraste(pestanas.getForegroundAt(0), pestanas.getBackgroundAt(0)) >= 4.5,
					"El texto de cada pestaña debe contrastar con el fondo");

			JTabbedPane pestanasDepmap = new JTabbedPane();
			pestanasDepmap.addTab("Mapa", new JPanel());
			CrashDetectorGUI.asegurarContrasteEnPestanas(pestanasDepmap, Color.BLACK, Color.BLACK);
			assertTrue(pestanasDepmap.getTabComponentAt(0) instanceof JLabel,
					"La pestaña del DepMap debe usar una etiqueta que pinte su texto explícitamente");
			JLabel etiquetaPestana = (JLabel) pestanasDepmap.getTabComponentAt(0);
			assertTrue("Mapa".equals(etiquetaPestana.getText()), "La etiqueta debe conservar el título de la pestaña");
			assertTrue(etiquetaPestana.isOpaque(), "La etiqueta debe pintar un fondo de pestaña explícito");
			assertTrue(contraste(etiquetaPestana.getForeground(), etiquetaPestana.getBackground()) >= 4.5,
					"El texto de la pestaña debe contrastar con el fondo que pinta");

			JPanel fondoClaro = new JPanel();
			fondoClaro.setBackground(Color.WHITE);
			JLabel textoClaro = new JLabel("Texto");
			textoClaro.setForeground(Color.WHITE);
			fondoClaro.add(textoClaro);
			CrashDetectorGUI.corregirContraste(fondoClaro);
			assertTrue(contraste(textoClaro.getForeground(), fondoClaro.getBackground()) >= 4.5,
					"El texto anidado debe contrastar con el fondo visible");

			JPanel fondoOscuro = new JPanel();
			fondoOscuro.setBackground(Color.BLACK);
			JLabel textoBlanco = new JLabel("Tema oscuro");
			textoBlanco.setForeground(Color.WHITE);
			fondoOscuro.add(textoBlanco);
			CrashDetectorGUI.corregirContraste(fondoOscuro);
			assertTrue(Color.WHITE.equals(textoBlanco.getForeground()), "Debe conservar el texto claro legible del tema oscuro");

			JTable tabla = new JTable(1, 1);
			tabla.setBackground(Color.WHITE);
			tabla.setForeground(Color.WHITE);
			tabla.setSelectionBackground(Color.WHITE);
			tabla.setSelectionForeground(Color.WHITE);
			CrashDetectorGUI.corregirContraste(tabla);
			assertTrue(contraste(tabla.getForeground(), tabla.getBackground()) >= 4.5,
					"El texto de tabla debe contrastar con el fondo");
			assertTrue(contraste(tabla.getSelectionForeground(), tabla.getSelectionBackground()) >= 4.5,
					"El texto seleccionado debe contrastar con la selección");

			JList<String> lista = new JList<String>(new String[] { "Prueba" });
			lista.setBackground(Color.WHITE);
			lista.setForeground(Color.WHITE);
			lista.setSelectionBackground(Color.WHITE);
			lista.setSelectionForeground(Color.WHITE);
			CrashDetectorGUI.corregirContraste(lista);
			assertTrue(contraste(lista.getForeground(), lista.getBackground()) >= 4.5,
					"El texto de lista debe contrastar con el fondo");
			assertTrue(contraste(lista.getSelectionForeground(), lista.getSelectionBackground()) >= 4.5,
					"El texto seleccionado debe contrastar con la selección");
		} finally {
			UIManager.setLookAndFeel(aparienciaAnterior);
		}
	}

	private double contraste(Color primero, Color segundo) {
		double luminanciaPrimero = luminancia(primero);
		double luminanciaSegundo = luminancia(segundo);
		double clara = Math.max(luminanciaPrimero, luminanciaSegundo);
		double oscura = Math.min(luminanciaPrimero, luminanciaSegundo);
		return (clara + 0.05) / (oscura + 0.05);
	}

	private double luminancia(Color color) {
		return 0.2126 * canal(color.getRed()) + 0.7152 * canal(color.getGreen()) + 0.0722 * canal(color.getBlue());
	}

	private double canal(int valor) {
		double normalizado = valor / 255.0;
		return normalizado <= 0.04045 ? normalizado / 12.92 : Math.pow((normalizado + 0.055) / 1.055, 2.4);
	}
}