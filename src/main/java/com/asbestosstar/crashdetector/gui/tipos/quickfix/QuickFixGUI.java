package com.asbestosstar.crashdetector.gui.tipos.quickfix;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.imageio.ImageIO;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;

/**
 * Ventana base abstracta (JFrame) para mostrar UN ÚNICO QuickFix.
 * 
 * Ahora es una JFrame independiente, no un JPanel.
 */
public abstract class QuickFixGUI extends JFrame implements CrashDetectorGUI {

	private static final long serialVersionUID = 1L;

	public static Map<String, Supplier<QuickFixGUI>> GUIS = new HashMap<>();

	public QuickFix quickFixActual;
	public Component contenidoPrincipal;

	// ====== Colores configurables ======
	public ConfigColor colorFondo = ConfigColor.de("quickfix_fondo", java.awt.Color.WHITE);
	public ConfigColor colorTexto = ConfigColor.de("quickfix_texto", java.awt.Color.BLACK);
	public ConfigColor colorBorde = ConfigColor.de("quickfix_borde", java.awt.Color.GRAY);
	public ConfigColor colorResaltado = ConfigColor.de("quickfix_resaltado", new java.awt.Color(255, 230, 0));

	// Panel interno que contiene el contenido real (BoxLayout)
	public JPanel panelContenido;
	private final JScrollPane desplazamiento = new JScrollPane();

	public QuickFixGUI() {
		super();
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		this.panelContenido = new JPanel();
		desplazamiento.setViewportView(this.panelContenido);
		desplazamiento.setBorder(null);
		desplazamiento.getVerticalScrollBar().setUnitIncrement(16);
		this.add(desplazamiento, BorderLayout.CENTER);
	}

	/**
	 * Construye y muestra la interfaz para el QuickFix dado.
	 */
	public void constructir(QuickFix fix) {
		if (fix == null) {
			CrashDetectorLogger.log("Advertencia: intento de construir QuickFixGUI con fix nulo");
			return;
		}

		this.quickFixActual = fix;

		// Limpiar panel interno
		this.panelContenido.removeAll();

		// Aplicar apariencia base al panel interno
		aplicarAparienciaBase();

		// Crear contenido específico
		this.contenidoPrincipal = crearContenido(fix);
		if (this.contenidoPrincipal != null) {
			this.panelContenido.add(this.contenidoPrincipal);
		}

		// Aplicar apariencia final
		aplicarApariencia();

		// Conservar el tamaño elegido si se recarga una ventana que ya está abierta.
		if (!isShowing()) {
			Rectangle espacio = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
			pack();
			setSize(Math.min(espacio.width, Math.min(620, Math.max(320, getWidth()))),
					Math.min(espacio.height, Math.min(360, Math.max(120, getHeight()))));
			setLocationRelativeTo(null);
		}
		this.setVisible(true);
	}

	protected final void instalarVisor(JViewport visor) {
		visor.setView(panelContenido);
		desplazamiento.setViewport(visor);
	}

	protected final JViewport obtenerVisor() {
		return desplazamiento.getViewport();
	}

	public QuickFix obtenerQuickFixActual() {
		return this.quickFixActual;
	}

	// ====== Métodos abstractos (igual que antes) ======

	public abstract Component crearContenido(QuickFix fix);

	public abstract void aplicarApariencia();

	public abstract String rutaImagenDecorativa();

	public abstract int[] dimensionesImagenDecorativa();

	/**
	 * Aplica layout y estilo básico al panel interno (NO a la JFrame).
	 */
	public void aplicarAparienciaBase() {
		this.panelContenido.setLayout(new BoxLayout(this.panelContenido, BoxLayout.Y_AXIS));
		this.panelContenido.setOpaque(true);
		this.panelContenido.setBorder(new EmptyBorder(8, 12, 8, 12));
	}

	public JLabel crearEtiquetaImagenEscalada(String ruta, int ancho, int alto) {
		if (ruta == null || ruta.isEmpty())
			return null;
		try {
			File archivo = new File(ruta);
			if (!archivo.exists() || !archivo.isFile())
				return null;
			Image imagenOriginal = ImageIO.read(archivo);
			if (imagenOriginal == null)
				return null;
			Image imagenEscalada = imagenOriginal.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
			JLabel etiqueta = new JLabel(new ImageIcon(imagenEscalada));
			etiqueta.setBorder(new EmptyBorder(4, 0, 4, 0));
			return etiqueta;
		} catch (IOException e) {
			CrashDetectorLogger.log("Error cargando imagen decorativa: " + ruta);
			return null;
		}
	}

	public String formatearTexto(String texto) {
		if (texto == null || texto.trim().isEmpty())
			return "";
		return texto; // HTML ya se maneja en las subclases si se desea
	}

	// ====== CrashDetectorGUI ======

	@Override
	public final void init() {
		CrashDetectorLogger.log("Advertencia: llamada a init() en QuickFixGUI. Usar constructir(QuickFix).");
	}

	@Override
	public void recargarApariencia() {
		if (this.quickFixActual != null) {
			constructir(this.quickFixActual);
		} else {
			aplicarApariencia();
		}
	}

	@Override
	public TipoGUI<QuickFixGUI> tipo() {
		return TipoGUI.QUICKFIX;
	}

	@Override
	public abstract String id();
}