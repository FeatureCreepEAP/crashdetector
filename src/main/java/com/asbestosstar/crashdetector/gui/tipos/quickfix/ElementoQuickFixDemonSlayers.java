package com.asbestosstar.crashdetector.gui.tipos.quickfix;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;

/** Ventana independiente con una ilustración fija detrás de la solución. */
public class ElementoQuickFixDemonSlayers extends QuickFixGUI {

	private static final long serialVersionUID = 1L;
	public static final String ID = "demonslayers_elemento";

	public ConfigColor colorFondoDemon = ConfigColor.de("quickfix_demonslayers_fondo", new Color(0x000000));
	public ConfigColor colorTextoDemon = ConfigColor.de("quickfix_demonslayers_texto", new Color(0xFFFFFF));
	public ConfigColor colorBordeDemon = ConfigColor.de("quickfix_demonslayers_borde", new Color(0xFF0000));
	public ConfigColor colorResaltadoDemon = ConfigColor.de("quickfix_demonslayers_resaltado", new Color(0xFFFF00));
	public ConfigColor colorImagenFondo = ConfigColor.de("quickfix_demonslayers_imagen_fondo", new Color(0x1A1A1A));

	public ElementoQuickFixDemonSlayers() {
		super();
		this.setTitle("DemonSlayers");
		instalarVisor(new PanelQuickFixDemonSlayers.FondoSoluciones(
				new ImageIcon(rutaImagenDecorativa()).getImage()));
	}

	@Override
	public Component crearContenido(QuickFix fix) {
		if (fix == null) {
			return crearEtiquetaSinSolucion();
		}

		final int anchoTexto = 540;

		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setOpaque(false);
		panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

		// === Etiqueta (título) ===
		JLabel titulo = new JLabel(formatearHtml(fix.etiqueta, anchoTexto));
		titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
		titulo.setForeground(colorTextoDemon.obtener());
		titulo.setFont(titulo.getFont().deriveFont(14f).deriveFont(java.awt.Font.BOLD));
		panel.add(titulo);

		// === Separador rojo ===
		JPanel separador = new JPanel();
		separador.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 2));
		separador.setOpaque(true);
		separador.setBackground(colorBordeDemon.obtener());
		separador.setAlignmentX(Component.LEFT_ALIGNMENT);
		panel.add(separador);

		// === Componentes adicionales (botones, etiquetas, etc.) ===
		for (QuickFix.ComponenteGUI comp : fix.componentes) {
			JComponent jcomp = comp.crearComponente(() -> fix.tieneMantener);
			jcomp.setAlignmentX(Component.LEFT_ALIGNMENT);

			if (jcomp instanceof JLabel) {
				JLabel lbl = (JLabel) jcomp;
				lbl.setForeground(colorTextoDemon.obtener());
				lbl.setText(formatearHtml(lbl.getText(), anchoTexto));
			}

			panel.add(jcomp);
		}

		return panel;
	}

	private static String formatearHtml(String texto, int ancho) {
		if (texto == null) {
			return "";
		}
		return "<html><body style='width:" + ancho + "px'>" + texto + "</body></html>";
	}

	private JLabel crearEtiquetaSinSolucion() {
		JLabel etiqueta = new JLabel(MonitorDePID.idioma.noHaySolucionDisponible());
		etiqueta.setForeground(colorTextoDemon.obtener());
		return etiqueta;
	}

	@Override
	public void aplicarApariencia() {
		Color fondo = colorFondoDemon.obtener();
		getContentPane().setBackground(fondo);
		obtenerVisor().setBackground(fondo);
		revalidate();
		repaint();
	}

	@Override
	public void aplicarAparienciaBase() {
		super.aplicarAparienciaBase();
		panelContenido.setLayout(new BorderLayout());
		panelContenido.setOpaque(false);
	}

	@Override
	public String rutaImagenDecorativa() {
		return Statics.carpeta.resolve("imagenes/demonslayers.png").toString();
	}

	@Override
	public int[] dimensionesImagenDecorativa() {
		return new int[] { 280, 320 };
	}

	// ====== CrashDetectorGUI ======

	@Override
	public String id() {
		return ID;
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> elementos = new ArrayList<>();
		colorFondoDemon.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondo());
		elementos.add(colorFondoDemon);
		colorTextoDemon.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorTexto());
		elementos.add(colorTextoDemon);
		colorBordeDemon.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBorde());
		elementos.add(colorBordeDemon);
		colorResaltadoDemon.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colResultado());
		elementos.add(colorResaltadoDemon);
		colorImagenFondo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondoVentana());
		elementos.add(colorImagenFondo);
		return elementos;
	}
}