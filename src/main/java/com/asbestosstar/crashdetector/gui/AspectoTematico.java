package com.asbestosstar.crashdetector.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Rectangle;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.plaf.BorderUIResource;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.UIResource;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicGraphicsUtils;
import javax.swing.plaf.basic.BasicTabbedPaneUI;

/** Dibuja los controles temáticos sin depender de los pintores nativos. */
final class AspectoTematico {
	private AspectoTematico() {
	}

	static boolean esDelegadoDeSwing(Object delegado) {
		if (delegado == null) {
			return true;
		}
		String clase = delegado.getClass().getName();
		return clase.startsWith("javax.swing.plaf.") || clase.startsWith("com.sun.java.swing.plaf.")
				|| clase.startsWith("com.apple.laf.");
	}

	private static Color fondoOpaco(JComponent componente, Color fondo) {
		if (fondo == null || fondo.getAlpha() != 255) {
			fondo = CrashDetectorGUI.obtenerFondoEfectivo(componente.getParent());
		}
		if (fondo == null || fondo.getAlpha() != 255) {
			fondo = UIManager.getColor("Panel.background");
		}
		return fondo != null && fondo.getAlpha() == 255 ? fondo : Color.WHITE;
	}

	private static Color tinta(Color fondo, Color texto) {
		return CrashDetectorGUI.colorConContraste(fondo,
				texto != null && texto.getAlpha() == 255 ? texto : Color.BLACK);
	}

	private static void asegurarFuente(JComponent componente) {
		if (componente.getFont() == null) {
			Font fuente = UIManager.getFont("Label.font");
			componente.setFont(fuente != null ? fuente : new FontUIResource(Font.DIALOG, Font.PLAIN, 12));
		}
	}

	private static Color mezclar(Color fondo, Color texto, int porcentaje) {
		int base = 100 - porcentaje;
		return new Color((fondo.getRed() * base + texto.getRed() * porcentaje) / 100,
				(fondo.getGreen() * base + texto.getGreen() * porcentaje) / 100,
				(fondo.getBlue() * base + texto.getBlue() * porcentaje) / 100);
	}

	static final class Boton extends BasicButtonUI {
		@Override
		protected void installDefaults(AbstractButton boton) {
			super.installDefaults(boton);
			asegurarFuente(boton);
			Border borde = boton.getBorder();
			if (borde == null || borde instanceof UIResource) {
				Insets espacio = boton.getInsets();
				boton.setBorder(new BorderUIResource(BorderFactory.createEmptyBorder(
						Math.max(3, espacio.top), Math.max(6, espacio.left),
						Math.max(3, espacio.bottom), Math.max(6, espacio.right))));
			}
		}

		private Color fondo(AbstractButton boton) {
			Color fondo = fondoOpaco(boton, boton.isContentAreaFilled() ? boton.getBackground() : null);
			if (boton.isContentAreaFilled() && boton.isEnabled() && boton.getModel().isArmed() && boton.getModel().isPressed()) {
				return mezclar(fondo, tinta(fondo, boton.getForeground()), 18);
			}
			return fondo;
		}

		@Override
		public void update(Graphics lienzo, JComponent componente) {
			AbstractButton boton = (AbstractButton) componente;
			if (boton.isContentAreaFilled()) {
				Color fondo = fondo(boton);
				lienzo.setColor(fondo);
				lienzo.fillRect(0, 0, boton.getWidth(), boton.getHeight());
				if (boton.isBorderPainted() && boton.getBorder() instanceof UIResource) {
					lienzo.setColor(mezclar(fondo, tinta(fondo, boton.getForeground()), boton.isEnabled() ? 65 : 35));
					lienzo.drawRect(0, 0, boton.getWidth() - 1, boton.getHeight() - 1);
					if (boton instanceof javax.swing.JButton && ((javax.swing.JButton) boton).isDefaultButton()) {
						lienzo.drawRect(1, 1, boton.getWidth() - 3, boton.getHeight() - 3);
					}
				}
			}
			paint(lienzo, componente);
		}

		@Override
		protected void paintText(Graphics lienzo, AbstractButton boton, Rectangle area, String texto) {
			Color fondo = fondo(boton);
			Color textoLegible = tinta(fondo, boton.getForeground());
			lienzo.setColor(boton.isEnabled() ? textoLegible : mezclar(fondo, textoLegible, 65));
			BasicGraphicsUtils.drawStringUnderlineCharAt(lienzo, texto, boton.getDisplayedMnemonicIndex(),
					area.x, area.y + lienzo.getFontMetrics().getAscent());
		}

		@Override
		protected void paintFocus(Graphics lienzo, AbstractButton boton, Rectangle vista, Rectangle texto,
				Rectangle icono) {
			lienzo.setColor(tinta(fondo(boton), boton.getForeground()));
			BasicGraphicsUtils.drawDashedRect(lienzo, 3, 3, boton.getWidth() - 6, boton.getHeight() - 6);
		}
	}

	static final class Selector extends BasicComboBoxUI {
		private boolean transparente() {
			return Boolean.TRUE.equals(comboBox.getClientProperty("selector_fondo_transparente"));
		}

		private Color fondoDelValor() {
			return fondoOpaco(comboBox, transparente() ? null : comboBox.getBackground());
		}

		@Override
		protected void installDefaults() {
			super.installDefaults();
			asegurarFuente(comboBox);
			Border borde = comboBox.getBorder();
			if (borde == null || borde instanceof UIResource) {
				comboBox.setBorder(new BorderUIResource(BorderFactory.createEmptyBorder(2, 4, 2, 2)));
			}
		}

		void actualizarColores() {
			Color fondo = fondoOpaco(comboBox, comboBox.getBackground());
			Color texto = tinta(fondo, comboBox.getForeground());
			Color seleccion = mezclar(fondo, texto, 22);
			listBox.setBackground(fondo);
			listBox.setForeground(texto);
			listBox.setSelectionBackground(seleccion);
			listBox.setSelectionForeground(tinta(seleccion, texto));
		}

		private Color colorTexto(Color fondo) {
			Color texto = tinta(fondo, comboBox.getForeground());
			return comboBox.isEnabled() ? texto : mezclar(fondo, texto, 75);
		}

		@Override
		protected JButton createArrowButton() {
			JButton flecha = new JButton() {
				@Override
				protected void paintComponent(Graphics lienzo) {
					int x = getWidth() / 2;
					int y = getHeight() / 2;
					lienzo.setColor(colorTexto(fondoDelValor()));
					lienzo.fillPolygon(new int[] { x - 4, x + 4, x }, new int[] { y - 2, y - 2, y + 3 }, 3);
				}
			};
			flecha.setName("ComboBox.arrowButton");
			flecha.setBorderPainted(false);
			flecha.setOpaque(false);
			return flecha;
		}

		@Override
		public void update(Graphics lienzo, JComponent componente) {
			Color fondo = fondoDelValor();
			if (!transparente()) {
				lienzo.setColor(fondo);
				lienzo.fillRect(0, 0, componente.getWidth(), componente.getHeight());
			}
			paint(lienzo, componente);
			lienzo.setColor(mezclar(fondo, colorTexto(fondo), 55));
			lienzo.drawRect(0, 0, componente.getWidth() - 1, componente.getHeight() - 1);
			if (comboBox.hasFocus()) {
				BasicGraphicsUtils.drawDashedRect(lienzo, 2, 2, componente.getWidth() - 4, componente.getHeight() - 4);
			}
		}

		@Override
		public void paintCurrentValueBackground(Graphics lienzo, Rectangle area, boolean foco) {
			// El fondo ya se pintó junto con el resto del selector.
		}

		@Override
		public void paintCurrentValue(Graphics lienzo, Rectangle area, boolean foco) {
			java.awt.Component valor = comboBox.getRenderer().getListCellRendererComponent(listBox,
					comboBox.getSelectedItem(), -1, false, false);
			Color fondo = fondoDelValor();
			valor.setFont(comboBox.getFont());
			valor.setBackground(fondo);
			valor.setForeground(colorTexto(fondo));
			JComponent componente = valor instanceof JComponent ? (JComponent) valor : null;
			boolean quitarFondo = transparente() && componente != null && componente.isOpaque();
			if (quitarFondo) {
				componente.setOpaque(false);
			}
			try {
				currentValuePane.paintComponent(lienzo, valor, comboBox, area.x, area.y, area.width, area.height,
						valor instanceof javax.swing.JPanel);
			} finally {
				if (quitarFondo) {
					componente.setOpaque(true);
				}
			}
		}
	}

	static final class Pestanas extends BasicTabbedPaneUI {
		@Override
		protected void installDefaults() {
			super.installDefaults();
			asegurarFuente(tabPane);
		}

		private Color fondo(int indice) {
			return fondoOpaco(tabPane, tabPane.getBackgroundAt(indice));
		}

		@Override
		protected void paintTabBackground(Graphics lienzo, int posicion, int indice, int x, int y,
				int ancho, int alto, boolean seleccionada) {
			lienzo.setColor(fondo(indice));
			lienzo.fillRect(x, y, ancho, alto);
		}

		@Override
		protected void paintText(Graphics lienzo, int posicion, Font fuente, FontMetrics medidas, int indice,
				String titulo, Rectangle area, boolean seleccionada) {
			if (getTextViewForTab(indice) != null) {
				super.paintText(lienzo, posicion, fuente, medidas, indice, titulo, area, seleccionada);
				return;
			}
			Color fondo = fondo(indice);
			Color texto = tinta(fondo, tabPane.getForegroundAt(indice));
			lienzo.setFont(fuente);
			lienzo.setColor(tabPane.isEnabled() && tabPane.isEnabledAt(indice) ? texto : mezclar(fondo, texto, 65));
			BasicGraphicsUtils.drawStringUnderlineCharAt(lienzo, titulo, tabPane.getDisplayedMnemonicIndexAt(indice),
					area.x, area.y + medidas.getAscent());
		}

		@Override
		protected void paintTabBorder(Graphics lienzo, int posicion, int indice, int x, int y,
				int ancho, int alto, boolean seleccionada) {
			Color fondo = fondo(indice);
			Color texto = tinta(fondo, tabPane.getForegroundAt(indice));
			lienzo.setColor(mezclar(fondo, texto, 45));
			lienzo.drawRect(x, y, ancho - 1, alto - 1);
			if (seleccionada) {
				lienzo.setColor(texto);
				switch (posicion) {
				case SwingConstants.LEFT:
					lienzo.fillRect(x, y, 2, alto);
					break;
				case SwingConstants.RIGHT:
					lienzo.fillRect(x + ancho - 2, y, 2, alto);
					break;
				case SwingConstants.BOTTOM:
					lienzo.fillRect(x, y + alto - 2, ancho, 2);
					break;
				default:
					lienzo.fillRect(x, y, ancho, 2);
				}
			}
		}

		@Override
		protected void paintFocusIndicator(Graphics lienzo, int posicion, Rectangle[] limites, int indice,
				Rectangle icono, Rectangle texto, boolean seleccionada) {
			if (tabPane.hasFocus() && indice == getFocusIndex()) {
				Rectangle area = limites[indice];
				lienzo.setColor(tinta(fondo(indice), tabPane.getForegroundAt(indice)));
				BasicGraphicsUtils.drawDashedRect(lienzo, area.x + 3, area.y + 3, area.width - 6, area.height - 6);
			}
		}
	}
}
