package com.asbestosstar.crashdetector.gui.tipos.quickfix;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JViewport;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;

/** Ventana de soluciones rápidas con una ilustración fija detrás de la lista. */
public class PanelQuickFixDemonSlayers extends TodosQuickFixesGUI {

	private static final long serialVersionUID = 1L;
	public static final String ID = "demonslayers";

	private final ConfigColor colorFondo = ConfigColor.de("quickfix.demonslayers.color.fondo",
			new Color(18, 18, 18));
	private final ConfigColor colorSeparador = ConfigColor.de("quickfix.demonslayers.color.separador",
			new Color(120, 30, 30));
	private final ConfigColor colorTextoInfo = ConfigColor.de("quickfix.demonslayers.color.textoInfo",
			new Color(210, 210, 210));

	private JLabel etiquetaSinSoluciones;

	public PanelQuickFixDemonSlayers() {
		configurarVentanaBase();
		Rectangle espacio = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
		setSize(Math.min(1000, espacio.width), Math.min(740, espacio.height));
		setLocationRelativeTo(null);
		inicializarUI();
	}

	private void inicializarUI() {
		panelContenedor = new JPanel();
		panelContenedor.setLayout(new BoxLayout(panelContenedor, BoxLayout.Y_AXIS));
		panelContenedor.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panelContenedor.setOpaque(false);

		JPanel vista = new JPanel(new BorderLayout());
		vista.setOpaque(false);
		vista.add(panelContenedor, BorderLayout.NORTH);

		JViewport visor = new FondoSoluciones(new ImageIcon(rutaImagenPie()).getImage());
		visor.setView(vista);
		scroll = new JScrollPane();
		scroll.setViewport(visor);
		scroll.setBorder(null);
		scroll.getVerticalScrollBar().setUnitIncrement(16);
		add(scroll, BorderLayout.CENTER);

		etiquetaSinSoluciones = new JLabel(MonitorDePID.idioma.noHaySolucionDisponible());
		etiquetaSinSoluciones.setAlignmentX(JComponent.CENTER_ALIGNMENT);
		etiquetaSinSoluciones.setBorder(BorderFactory.createEmptyBorder(40, 10, 40, 10));
		panelContenedor.add(etiquetaSinSoluciones);

		// La clase base usa el pie para marcar el final de la lista.
		piePanel = new JPanel();
		piePanel.setVisible(false);
		panelContenedor.add(piePanel);
		aplicarApariencia();
	}

	@Override
	protected String rutaImagenPie() {
		return Statics.carpeta.resolve("imagenes/demonslayers.png").toString();
	}

	@Override
	protected void aplicarApariencia() {
		Color fondo = colorFondo.obtener();
		getContentPane().setBackground(fondo);
		scroll.setBackground(fondo);
		scroll.getViewport().setBackground(fondo);
		etiquetaSinSoluciones.setForeground(colorTextoInfo.obtener());
		for (Component componente : panelContenedor.getComponents()) {
			if (componente instanceof JSeparator) {
				componente.setForeground(colorSeparador.obtener());
			}
		}
		repaint();
	}

	@Override
	public void agregarQuickFix(QuickFix solucion) {
		panelContenedor.remove(etiquetaSinSoluciones);
		super.agregarQuickFix(solucion);
		int indiceSeparador = panelContenedor.getComponentCount() - 3;
		if (indiceSeparador >= 0 && panelContenedor.getComponent(indiceSeparador) instanceof JSeparator) {
			panelContenedor.getComponent(indiceSeparador).setForeground(colorSeparador.obtener());
		}
	}

	@Override
	public void limpiar() {
		super.limpiar();
		panelContenedor.add(etiquetaSinSoluciones, 0);
		scroll.getViewport().setViewPosition(new java.awt.Point());
		panelContenedor.revalidate();
		panelContenedor.repaint();
	}

	@Override
	public String id() {
		return ID;
	}

	@Override
	public void init() {
		setVisible(true);
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> lista = new ArrayList<>();
		colorFondo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondo());
		colorSeparador.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorSeparador());
		colorTextoInfo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorTexto());
		lista.add(colorFondo);
		lista.add(colorSeparador);
		lista.add(colorTextoInfo);
		return lista;
	}

	static final class FondoSoluciones extends JViewport {
		private static final long serialVersionUID = 1L;
		private final Image imagen;

		FondoSoluciones(Image imagen) {
			this.imagen = imagen;
			setOpaque(true);
			// El desplazamiento no debe copiar píxeles de la ilustración fija.
			setScrollMode(SIMPLE_SCROLL_MODE);
		}

		@Override
		protected void paintComponent(Graphics graficos) {
			super.paintComponent(graficos);
			int anchoImagen = imagen == null ? -1 : imagen.getWidth(this);
			int altoImagen = imagen == null ? -1 : imagen.getHeight(this);
			if (anchoImagen <= 0 || altoImagen <= 0) {
				return;
			}
			int margen = 16;
			double escala = Math.min(Math.min(280.0, getWidth() - 2.0 * margen) / anchoImagen,
					Math.min(320.0, getHeight() - 2.0 * margen) / altoImagen);
			int ancho = (int) (anchoImagen * escala);
			int alto = (int) (altoImagen * escala);
			if (ancho <= 0 || alto <= 0) {
				return;
			}
			Graphics2D copia = (Graphics2D) graficos.create();
			try {
				copia.setComposite(AlphaComposite.SrcOver.derive(0.22f));
				copia.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
						RenderingHints.VALUE_INTERPOLATION_BILINEAR);
				copia.drawImage(imagen, getWidth() - ancho - margen, getHeight() - alto - margen,
						ancho, alto, this);
			} finally {
				copia.dispose();
			}
		}
	}
}
