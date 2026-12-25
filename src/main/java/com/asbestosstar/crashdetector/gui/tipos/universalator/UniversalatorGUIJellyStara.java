package com.asbestosstar.crashdetector.gui.tipos.universalator;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JViewport;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;

/**
 * Tema JellyStara para Universalator.
 */
public class UniversalatorGUIJellyStara extends UniversalatorGUI {

	private static final long serialVersionUID = 1L;
	public static final String ID = "jelly_stara";

	private final ConfigColor colorFondo = ConfigColor.de("gui.universalator.jelly.fondo", new Color(243, 248, 255));
	private final ConfigColor colorPanel = ConfigColor.de("gui.universalator.jelly.panel", new Color(229, 238, 255));
	private final ConfigColor colorTexto = ConfigColor.de("gui.universalator.jelly.texto", new Color(43, 52, 76));
	private final ConfigColor colorAcento = ConfigColor.de("gui.universalator.jelly.acento", new Color(104, 129, 255));
	private final ConfigColor colorBorde = ConfigColor.de("gui.universalator.jelly.borde", new Color(175, 193, 244));
	private final ConfigColor colorAdvertencia = ConfigColor.de("gui.universalator.jelly.advertencia",
			new Color(160, 74, 74));
	private final ConfigColor colorExito = ConfigColor.de("gui.universalator.jelly.exito", new Color(61, 132, 102));
	private final ConfigColor colorSeleccion = ConfigColor.de("gui.universalator.jelly.seleccion",
			new Color(214, 222, 255));

	@Override
	public String id() {
		return ID;
	}

	@Override
	void construirInterfaz() {
		super.construirInterfaz();
		java.net.URL recurso = getClass().getResource("/imagenes/jelly_stara.png");
		java.io.File archivo = Statics.carpeta == null ? null
				: Statics.carpeta.resolve("imagenes/jelly_stara.png").toFile();
		ImageIcon icono = archivo != null && archivo.isFile() ? new ImageIcon(archivo.getPath()) : null;
		if ((icono == null || icono.getIconWidth() <= 0) && recurso != null) {
			icono = new ImageIcon(recurso);
		}
		desplazamientoReporte.setViewport(new VisorJelly(icono == null ? null : icono.getImage()));
		desplazamientoReporte.setViewportView(areaReporte);
	}

	@Override
	public void recargarApariencia() {
		actualizarTextos();
		if (panelRaiz == null) {
			return;
		}
		Color fondo = colorFondo.obtener();
		Color panel = colorPanel.obtener();
		Color texto = colorTexto.obtener();
		Color borde = colorBorde.obtener();
		aplicarTema(panelRaiz, fondo, panel, texto, borde);
		etiquetaTitulo.setForeground(colorAcento.obtener().darker());
		etiquetaEstado.setForeground(colorExito.obtener().darker());
		areaReporte.setSelectedTextColor(texto);
		areaReporte.setSelectionColor(colorSeleccion.obtener());
		listaResultados.setSelectionBackground(colorSeleccion.obtener());
		listaResultados.setSelectionForeground(texto);
		estilizarBoton(botonEscanear, colorAcento.obtener(), texto, borde);
		estilizarBoton(botonEliminar, panel, colorAdvertencia.obtener(), borde);
		CrashDetectorGUI.corregirContraste(panelRaiz);
	}

	private void estilizarBoton(JButton boton, Color fondo, Color texto, Color borde) {
		CrashDetectorGUI.estilizarBoton(boton, fondo, texto);
		boton.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borde),
				BorderFactory.createEmptyBorder(6, 12, 6, 12)));
	}

	private void aplicarTema(Component componente, Color fondo, Color panel, Color texto, Color borde) {
		if (componente instanceof JPanel || componente instanceof JSplitPane) {
			componente.setBackground(fondo);
		} else if (componente instanceof JViewport || componente instanceof JList || componente == areaReporte) {
			componente.setBackground(panel);
		}
		if (componente instanceof JLabel || componente instanceof JList || componente instanceof JTextArea) {
			componente.setForeground(texto);
		}
		if (componente instanceof JScrollPane) {
			((JScrollPane) componente).setBorder(BorderFactory.createLineBorder(borde));
		}
		if (componente instanceof Container) {
			for (Component hijo : ((Container) componente).getComponents()) {
				aplicarTema(hijo, fondo, panel, texto, borde);
			}
		}
	}

	/** Pinta la ilustración debajo del texto sin cambiar el área desplazable. */
	static final class VisorJelly extends JViewport {
		private static final long serialVersionUID = 1L;
		private final Image imagen;

		VisorJelly(Image imagen) {
			this.imagen = imagen;
			setScrollMode(SIMPLE_SCROLL_MODE);
		}

		@Override
		protected void paintComponent(Graphics graficos) {
			super.paintComponent(graficos);
			if (imagen == null || imagen.getWidth(this) <= 0 || imagen.getHeight(this) <= 0) {
				return;
			}
			double escala = Math.min(Math.min(235.0, Math.max(0, getWidth() * 0.53 - 12)) / imagen.getWidth(this),
					Math.min(310.0, Math.max(0, getHeight() - 24.0)) / imagen.getHeight(this));
			int ancho = (int) (imagen.getWidth(this) * escala);
			int alto = (int) (imagen.getHeight(this) * escala);
			Graphics2D capa = (Graphics2D) graficos.create();
			try {
				capa.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
				capa.setComposite(AlphaComposite.SrcOver.derive(0.26f));
				capa.drawImage(imagen, getWidth() - ancho - 12, getHeight() - alto - 12, ancho, alto, this);
			} finally {
				capa.dispose();
			}
		}
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> elementos = new ArrayList<ElementoConfig>();
		colorFondo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("fondo"));
		colorPanel.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("panel"));
		colorTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("texto"));
		colorAcento.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("acento"));
		colorBorde.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("borde"));
		colorAdvertencia.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("advertencia"));
		colorExito.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("exito"));
		colorSeleccion.establecerNombreParaMostrar(() -> MonitorDePID.idioma.universalatorColor("seleccion"));
		elementos.add(colorFondo);
		elementos.add(colorPanel);
		elementos.add(colorTexto);
		elementos.add(colorAcento);
		elementos.add(colorBorde);
		elementos.add(colorAdvertencia);
		elementos.add(colorExito);
		elementos.add(colorSeleccion);
		return elementos;
	}
}
