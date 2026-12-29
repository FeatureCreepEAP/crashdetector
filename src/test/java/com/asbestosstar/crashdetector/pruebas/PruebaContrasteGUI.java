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
			JLabel encabezado = new JLabel("Personalizado");
			pestanasDepmap.addTab("Detalle", new JPanel());
			pestanasDepmap.setTabComponentAt(1, encabezado);
			CrashDetectorGUI.asegurarContrasteEnPestanas(pestanasDepmap, Color.BLACK, Color.BLACK);
			assertTrue(pestanasDepmap.getTabComponentAt(0) == null, "No debe introducir un encabezado artificial");
			assertTrue("Mapa".equals(pestanasDepmap.getTitleAt(0)), "Debe conservar el título de la pestaña");
			assertTrue(pestanasDepmap.getTabComponentAt(1) == encabezado, "Debe conservar el encabezado personalizado");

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

	@Test
	void pintaFondosYTextoDeControlesTematicos() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			for (Color fondo : new Color[] { new Color(244, 231, 196), new Color(27, 39, 53) }) {
				JButton boton = new JButton("Texto del botón");
				CrashDetectorGUI.estilizarBoton(boton, fondo, fondo);
				boton.setSize(180, 36);
				java.awt.image.BufferedImage imagen = pintar(boton);
				assertTrue(imagen.getRGB(8, 8) == fondo.getRGB(), "El botón debe pintar el fondo temático");
				assertTrue(contieneTintaLegible(imagen, new java.awt.Rectangle(25, 8, 130, 20), fondo),
						"El texto del botón debe contrastar en la imagen");
				boton.getModel().setArmed(true);
				boton.getModel().setPressed(true);
				assertTrue(pintar(boton).getRGB(8, 8) != fondo.getRGB(), "El botón presionado debe cambiar de fondo");
				boton.setContentAreaFilled(false);
				assertTrue((pintar(boton).getRGB(8, 8) >>> 24) == 0, "El botón sin relleno debe conservar la transparencia");

				JTabbedPane pestanas = new JTabbedPane();
				pestanas.addTab("Primera", new JPanel());
				pestanas.addTab("Segunda", new JPanel());
				CrashDetectorGUI.estilizarPestanas(pestanas, fondo, fondo);
				pestanas.setSize(300, 120);
				for (int seleccion = 0; seleccion < 2; seleccion++) {
					pestanas.setSelectedIndex(seleccion);
					imagen = pintar(pestanas);
					for (int indice = 0; indice < 2; indice++) {
						java.awt.Rectangle limites = pestanas.getBoundsAt(indice);
						assertTrue(imagen.getRGB(limites.x + 3, limites.y + 5) == fondo.getRGB(),
								"La pestaña debe pintar el fondo temático");
						assertTrue(contieneTintaLegible(imagen, new java.awt.Rectangle(limites.x + 4, limites.y + 3,
								limites.width - 8, limites.height - 6), fondo), "El título debe contrastar en la imagen");
					}
					java.awt.Rectangle activa = pestanas.getBoundsAt(seleccion);
					Color indicador = new Color(imagen.getRGB(activa.x + activa.width / 2, activa.y + 1));
					assertTrue(contraste(indicador, fondo) >= 4.5, "La selección debe tener un indicador visible");
				}
			}
		});
	}

	@Test
	void selectorTematicoPintaElValorConIconoDespuesDeRecargarColores() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			JComboBox<String> selector = new JComboBox<>(new String[] { "Automático", "Lanzador" });
			javax.swing.Icon icono = new javax.swing.Icon() {
				@Override
				public int getIconWidth() {
					return 10;
				}

				@Override
				public int getIconHeight() {
					return 10;
				}

				@Override
				public void paintIcon(java.awt.Component componente, java.awt.Graphics lienzo, int x, int y) {
					lienzo.setColor(Color.MAGENTA);
					lienzo.fillRect(x, y, getIconWidth(), getIconHeight());
				}
			};
			javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer() {
				@Override
				public java.awt.Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
						boolean seleccionado, boolean foco) {
					super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
					setIcon("Lanzador".equals(valor) ? icono : null);
					return this;
				}
			};
			selector.setRenderer(renderizador);
			selector.setSelectedIndex(1);
			selector.setSize(200, 36);
			Object apariencia = UIManager.getLookAndFeel();
			for (Color fondo : new Color[] { new Color(67, 33, 101), new Color(224, 202, 245) }) {
				CrashDetectorGUI.estilizarComboBoxTematico(selector, fondo, fondo);
				java.awt.image.BufferedImage imagen = pintar(selector);
				assertTrue(imagen.getRGB(130, 16) == fondo.getRGB(), "El valor cerrado debe usar el fondo del tema activo");
				assertTrue(selector.getRenderer() == renderizador && selector.getSelectedIndex() == 1,
						"El selector debe conservar el renderizador y la selección");
				assertTrue(contieneColor(imagen, Color.MAGENTA), "El icono del valor seleccionado debe seguir visible");
				assertTrue(UIManager.getLookAndFeel() == apariencia, "El estilo debe limitarse al selector");
			}
		});
	}

	@Test
	void selectorTransparenteConservaLaTintaYElFondoDelMenu() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			Color fondoPanel = new Color(245, 194, 215);
			Color fondoMenu = new Color(45, 31, 42);
			javax.swing.JPanel panel = new javax.swing.JPanel();
			panel.setBackground(fondoPanel);
			JComboBox<String> selector = new JComboBox<>(new String[] { "Lanzador", "Automático" });
			javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer();
			selector.setRenderer(renderizador);
			panel.add(selector);
			selector.setSize(200, 36);

			CrashDetectorGUI.estilizarComboBoxTematico(selector, fondoMenu, Color.WHITE, true);
			java.awt.image.BufferedImage imagen = pintar(selector);
			assertTrue(!selector.isOpaque() && (imagen.getRGB(130, 16) >>> 24) == 0,
					"El valor cerrado debe dejar visible la ilustración");
			assertTrue(contieneTintaLegible(imagen, new java.awt.Rectangle(5, 5, 75, 26), fondoPanel),
					"El valor debe contrastar con el panel que queda visible");
			assertTrue(renderizador.isOpaque(), "El renderizador debe recuperar su opacidad");
			javax.swing.plaf.basic.ComboPopup menu = (javax.swing.plaf.basic.ComboPopup) selector.getUI()
					.getAccessibleChild(selector, 0);
			assertTrue(menu.getList().isOpaque() && fondoMenu.equals(menu.getList().getBackground()),
					"El menú abierto debe conservar su fondo opaco");

			CrashDetectorGUI.estilizarComboBoxTematico(selector, fondoMenu, Color.WHITE);
			assertTrue(pintar(selector).getRGB(130, 16) == fondoMenu.getRGB(),
					"El estilo normal debe recuperar el fondo opaco");
		});
	}

	private boolean contieneColor(java.awt.image.BufferedImage imagen, Color color) {
		for (int y = 0; y < imagen.getHeight(); y++) {
			for (int x = 0; x < imagen.getWidth(); x++) {
				if (imagen.getRGB(x, y) == color.getRGB()) {
					return true;
				}
			}
		}
		return false;
	}

	private java.awt.image.BufferedImage pintar(javax.swing.JComponent componente) {
		componente.doLayout();
		java.awt.image.BufferedImage imagen = new java.awt.image.BufferedImage(componente.getWidth(),
				componente.getHeight(), java.awt.image.BufferedImage.TYPE_INT_ARGB);
		java.awt.Graphics2D lienzo = imagen.createGraphics();
		try {
			componente.paint(lienzo);
		} finally {
			lienzo.dispose();
		}
		return imagen;
	}

	private boolean contieneTintaLegible(java.awt.image.BufferedImage imagen, java.awt.Rectangle area, Color fondo) {
		for (int y = area.y; y < area.y + area.height; y++) {
			for (int x = area.x; x < area.x + area.width; x++) {
				Color pixel = new Color(imagen.getRGB(x, y), true);
				if (pixel.getAlpha() == 255 && contraste(pixel, fondo) >= 4.5) {
					return true;
				}
			}
		}
		return false;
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