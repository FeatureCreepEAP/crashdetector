package com.asbestosstar.crashdetector.gui.tipos;

import java.awt.AlphaComposite;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.File;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JViewport;
import javax.swing.table.DefaultTableCellRenderer;

/** Ilustración fija detrás del contenido, sin ocupar espacio de diseño. */
public final class FondoSelectorDeLanzadores extends JViewport {
	private static final long serialVersionUID = 1L;
	private ImageIcon ilustracion;

	private FondoSelectorDeLanzadores(File archivo, String recurso) {
		establecerIlustracion(archivo, recurso);
		setScrollMode(SIMPLE_SCROLL_MODE);
	}

	/** Recarga la ilustración sin sustituir el visor ni su contenido. */
	public void establecerIlustracion(File archivo, String recurso) {
		ImageIcon icono = archivo != null && archivo.isFile() ? new ImageIcon(archivo.getAbsolutePath()) : null;
		URL alternativa = FondoSelectorDeLanzadores.class.getResource(recurso);
		this.ilustracion = (icono == null || icono.getIconWidth() <= 0) && alternativa != null
				? new ImageIcon(alternativa) : icono;
		repaint();
	}

	public static JScrollPane crear(JTable tabla, File archivo, String recurso) {
		tabla.setOpaque(false);
		if (tabla.getDefaultRenderer(Object.class) instanceof DefaultTableCellRenderer.UIResource) {
			tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
				private static final long serialVersionUID = 1L;

				@Override
				public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
						boolean enfocado, int fila, int columna) {
					super.getTableCellRendererComponent(tabla, valor, seleccionado, enfocado, fila, columna);
					setOpaque(seleccionado);
					return this;
				}
			});
		}
		return crear((JComponent) tabla, archivo, recurso);
	}

	public static JScrollPane crear(JComponent contenido, File archivo, String recurso) {
		contenido.setOpaque(false);
		FondoSelectorDeLanzadores fondo = new FondoSelectorDeLanzadores(archivo, recurso);
		fondo.setView(contenido);
		JScrollPane desplazamiento = new JScrollPane();
		desplazamiento.setViewport(fondo);
		return desplazamiento;
	}

	/** Descripción que ajusta su altura al ancho disponible en el encabezado. */
	public static JTextArea crearDescripcion(String texto) {
		JTextArea descripcion = new JTextArea(texto) {
			private static final long serialVersionUID = 1L;

			@Override
			public Dimension getPreferredSize() {
				if (getParent() != null && getParent().getWidth() > 0) {
					int ancho = getParent().getWidth() - getParent().getInsets().left - getParent().getInsets().right;
					if (ancho > 0) {
						getUI().getRootView(this).setSize(Math.max(1, ancho - getInsets().left - getInsets().right),
								Integer.MAX_VALUE);
					}
				}
				return super.getPreferredSize();
			}
		};
		descripcion.setEditable(false);
		descripcion.setLineWrap(true);
		descripcion.setWrapStyleWord(true);
		descripcion.setOpaque(false);
		return descripcion;
	}

	@Override
	protected void paintComponent(Graphics graficos) {
		super.paintComponent(graficos);
		if (ilustracion == null || ilustracion.getIconWidth() <= 0 || ilustracion.getIconHeight() <= 0) {
			return;
		}
		double escala = Math.min(Math.min(220d, getWidth() - 16d) / ilustracion.getIconWidth(),
				(getHeight() - 16d) / ilustracion.getIconHeight());
		if (escala <= 0) {
			return;
		}
		int ancho = (int) (ilustracion.getIconWidth() * escala);
		int alto = (int) (ilustracion.getIconHeight() * escala);
		Graphics2D copia = (Graphics2D) graficos.create();
		try {
			copia.setComposite(AlphaComposite.SrcOver.derive(0.22f));
			copia.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
			copia.drawImage(ilustracion.getImage(), getWidth() - ancho - 8, getHeight() - alto - 8,
					ancho, alto, this);
		} finally {
			copia.dispose();
		}
	}
}
