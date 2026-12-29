package com.asbestosstar.crashdetector.gui;

import com.asbestosstar.crashdetector.Statics;

import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Desktop;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.event.ContainerEvent;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.HyperlinkEvent;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.gui.tipos.cfr.CfrBase;
import com.asbestosstar.crashdetector.gui.tipos.cfr.CfrSakuraRiddle;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosGUI;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosStudyJuche;
import com.asbestosstar.crashdetector.gui.tipos.lectador.LectadorDeConsolasGUI;
import com.asbestosstar.crashdetector.gui.tipos.lectador.LectadorDeConsolasHoloTalk;
import com.asbestosstar.crashdetector.gui.tipos.quickfix.ElementoQuickFixDemonSlayers;
import com.asbestosstar.crashdetector.gui.tipos.quickfix.QuickFixGUI;

public interface CrashDetectorGUI {

	/**
	 * Multimap con ID de TIPO, no ID de GUI individual pero el tipo con un etrar de
	 * Mapa con la ID de la GUI y un Supplier con la GUI
	 */
	// public static MultiMap<String,Map.Entry<String,Supplier<CrashDetectorGUI>>>
	// GUIS = new MultiMap<>();

	/**
	 * Una ID para la GUI
	 * 
	 * @return
	 */
	public String id();

	/**
	 * Tipo de GUI
	 * 
	 * @return
	 */
	public TipoGUI tipo();

	/**
	 * Solo para actualizando aparencia, no para contenido
	 */
	public void recargarApariencia();

	/**
	 * Completa recargar
	 */
	public default void recargar() {
		MonitorDePID.recargar(false, null);
		recargarApariencia();
	}

	/**
	 * Si un usario puede editar la aparencia en la GUI
	 * 
	 * @return
	 */
	public default boolean puedeEditarApariencia() {
		return true;
	}

	public default LinkedHashMap<String, String> mapaParaComboBoxIdiomas() {
		return Idioma.mapaParaComboBoxIdiomas();
	}

	public static String obtenerCodigoIdioma(String nombreIdioma) {
		return Idioma.codigoDesdeNombreVisible(nombreIdioma);
	}

	public default String nombreDeIdiomaDesdeCodigo(String codigoActual) {
		return Idioma.nombreDeIdiomaDesdeCodigo(codigoActual);
	}

	public static void abrirDirectorioEnExplorador() {
		File directorio = Statics.CARPETA_DE_APP;

		if (directorio.exists() && directorio.isDirectory()) {
			try {
				Desktop.getDesktop().open(directorio);
			} catch (IOException e) {
				CrashDetectorLogger.logException(e);
			}
		}
	}

	public static boolean esMac() {
		return System.getProperty("os.name").toLowerCase().contains("mac");
	}

	/**
	 * Instala una comprobación de contraste para todas las ventanas Swing.
	 */
	public static void instalarAjusteDeContraste() {
		if (GraphicsEnvironment.isHeadless()) {
			return;
		}
		RegistroDeAjusteDeContraste.ajustarColoresDeSeleccion();
		RegistroDeAjusteDeContraste.instalar();
	}

	/**
	 * Corrige los colores de texto que no se distinguen del fondo visible.
	 */
	public static void corregirContraste(Component componente) {
		if (componente == null) {
			return;
		}
		if (componente instanceof JComboBox<?>) {
			JComboBox<?> combo = (JComboBox<?>) componente;
			combo.setOpaque(true);
			Color fondoCombo = combo.getBackground();
			if (fondoCombo == null || fondoCombo.getAlpha() == 0) {
				Color fondoPadre = combo.getParent() == null ? null : combo.getParent().getBackground();
				if (fondoPadre == null || fondoPadre.getAlpha() == 0) {
					fondoPadre = UIManager.getColor("ComboBox.background");
				}
				if (fondoPadre == null || fondoPadre.getAlpha() == 0) {
					fondoPadre = Color.WHITE;
				}
				combo.setBackground(fondoPadre);
			}
		}

		if (componente instanceof JTabbedPane) {
			JTabbedPane pestanas = (JTabbedPane) componente;
			if (AspectoTematico.esDelegadoDeSwing(pestanas.getUI())) {
				pestanas.setUI(new AspectoTematico.Pestanas());
			}
		}

		Color fondo = obtenerFondoEfectivo(componente);
		if (componente instanceof JButton) {
			JButton boton = (JButton) componente;
			Color fondoBoton = boton.getBackground();
			if (boton.isContentAreaFilled() && fondoBoton != null && fondoBoton.getAlpha() == 255) {
				fondo = fondoBoton;
			}
		}
		if (fondo != null && componente.isEnabled() && componente.getForeground() != null) {
			componente.setForeground(colorConContraste(fondo, componente.getForeground()));
		}

		if (componente instanceof JComboBox<?>) {
			JComboBox<?> combo = (JComboBox<?>) componente;
			if (!Boolean.TRUE.equals(combo.getClientProperty("crashdetector.combo.outline"))) {
				Color colorBorde = colorConContraste(combo.getBackground(), combo.getForeground());
				if (colorBorde == null) {
					colorBorde = Color.GRAY;
				}
				combo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde),
						combo.getBorder()));
				combo.putClientProperty("crashdetector.combo.outline", Boolean.TRUE);
			}
		}

		if (componente instanceof JTable) {
			JTable tabla = (JTable) componente;
			Color textoSeleccionado = colorConContraste(tabla.getSelectionBackground(), tabla.getSelectionForeground());
			if (textoSeleccionado != null) {
				tabla.setSelectionForeground(textoSeleccionado);
			}
		} else if (componente instanceof JList<?>) {
			JList<?> lista = (JList<?>) componente;
			Color textoSeleccionado = colorConContraste(lista.getSelectionBackground(), lista.getSelectionForeground());
			if (textoSeleccionado != null) {
				lista.setSelectionForeground(textoSeleccionado);
			}
		} else if (componente instanceof JTextComponent) {
			JTextComponent texto = (JTextComponent) componente;
			Color textoSeleccionado = colorConContraste(texto.getSelectionColor(), texto.getSelectedTextColor());
			if (textoSeleccionado != null) {
				texto.setSelectedTextColor(textoSeleccionado);
			}
		}

		if (componente instanceof Container) {
			for (Component hijo : ((Container) componente).getComponents()) {
				corregirContraste(hijo);
			}
		}
	}

	public static Color obtenerFondoEfectivo(Component componente) {
		Component actual = componente;
		while (actual != null) {
			if (!(actual instanceof javax.swing.JComponent) || ((javax.swing.JComponent) actual).isOpaque()) {
				Color fondo = actual.getBackground();
				if (fondo != null) {
					return fondo;
				}
			}
			actual = actual.getParent();
		}
		return null;
	}

	public static Color colorConContraste(Color fondo, Color texto) {
		if (fondo == null || texto == null || calcularContraste(fondo, texto) >= 4.5) {
			return texto;
		}

		return calcularContraste(fondo, Color.BLACK) >= calcularContraste(fondo, Color.WHITE) ? Color.BLACK : Color.WHITE;
	}

	public static double calcularContraste(Color primero, Color segundo) {
		double luminanciaPrimero = calcularLuminancia(primero);
		double luminanciaSegundo = calcularLuminancia(segundo);
		double clara = Math.max(luminanciaPrimero, luminanciaSegundo);
		double oscura = Math.min(luminanciaPrimero, luminanciaSegundo);
		return (clara + 0.05) / (oscura + 0.05);
	}

	public static double calcularLuminancia(Color color) {
		return 0.2126 * normalizarCanal(color.getRed()) + 0.7152 * normalizarCanal(color.getGreen())
				+ 0.0722 * normalizarCanal(color.getBlue());
	}

	public static double normalizarCanal(int valor) {
		double normalizado = valor / 255.0;
		return normalizado <= 0.04045 ? normalizado / 12.92 : Math.pow((normalizado + 0.055) / 1.055, 2.4);
	}

	/** Estila un botón con un pintor que respeta los colores del tema. */
	public static void estilizarBoton(JButton boton, Color fondo, Color texto) {
		if (boton == null) {
			return;
		}
		if (AspectoTematico.esDelegadoDeSwing(boton.getUI())) {
			boton.setUI(new AspectoTematico.Boton());
		}
		if (fondo != null) {
			boton.setBackground(fondo);
		}
		boton.setForeground(colorConContraste(boton.getBackground(), texto != null ? texto : boton.getForeground()));
	}

	/**
	 * Determina si el Look and Feel activo no respeta los colores personalizados
	 * establecidos mediante setBackground/setForeground, por lo que se deben usar
	 * los colores nativos para mantener el contraste correcto.
	 */
	static boolean esLookAndFeelSinColoresPersonalizados() {
		try {
			String lnf = UIManager.getLookAndFeel().getClass().getName().toLowerCase(java.util.Locale.ROOT);
			// GTK3 no respeta colores personalizados en botones
			return lnf.contains(".gtk.") || lnf.contains("gtklookandfeel");
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Estila un botón para que use los colores nativos del Look and Feel.
	 * 
	 * @param boton el botón a estilizar
	 */
	public static void estilizarBotonNativo(JButton boton) {
		if (boton.getUI() instanceof AspectoTematico.Boton) {
			boton.updateUI();
		}
		Color nativeBg = UIManager.getColor("Button.background");
		Color nativeFg = UIManager.getColor("Button.foreground");
		if (nativeBg != null) {
			boton.setBackground(nativeBg);
		}
		if (nativeFg != null) {
			boton.setForeground(colorConContraste(nativeBg, nativeFg));
		}
	}

	/**
	 * Estila un botón de icono sin fondo visible. El botón muestra solo el icono
	 * con el color de texto personalizado, sin área de contenido ni borde.
	 * 
	 * @param boton   el botón a estilizar
	 * @param customFg el color de texto/icono personalizado
	 */
	public static void estilizarBotonIcono(JButton boton, Color customFg) {
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
		boton.setFocusPainted(false);
		boton.setOpaque(false);
		boton.setForeground(customFg);
	}

	/**
	 * Estila una tabla con los colores personalizados.
	 * Si el Look and Feel no acepta colores personalizados (por ejemplo GTK3),
	 * utiliza los colores nativos para evitar conflictos de contraste.
	 * 
	 * @param tabla           la tabla a estilizar
	 * @param customBg        el color de fondo personalizado
	 * @param customFg        el color de texto personalizado
	 * @param customSelection el color de selección personalizado
	 * @param customSelectionFg el color de texto de selección personalizado
	 */
	public static void estilizarTabla(JTable tabla, Color customBg, Color customFg,
			Color customSelection, Color customSelectionFg) {
		if (tabla == null) {
			return;
		}
		if (esLookAndFeelSinColoresPersonalizados()) {
			Color nativeBg = UIManager.getColor("Table.background");
			Color nativeFg = UIManager.getColor("Table.foreground");
			Color nativeSelBg = UIManager.getColor("Table.selectionBackground");
			Color nativeSelFg = UIManager.getColor("Table.selectionForeground");
			if (nativeBg != null) {
				tabla.setBackground(nativeBg);
			}
			if (nativeFg != null) {
				tabla.setForeground(nativeFg);
			}
			if (nativeSelBg != null) {
				tabla.setSelectionBackground(nativeSelBg);
			}
			if (nativeSelFg != null) {
				tabla.setSelectionForeground(nativeSelFg);
			}
		} else {
			tabla.setBackground(customBg);
			tabla.setForeground(colorConContraste(customBg, customFg));
			tabla.setSelectionBackground(customSelection);
			tabla.setSelectionForeground(colorConContraste(customSelection, customSelectionFg));
		}
		corregirContraste(tabla);
	}

	/**
	 * Estila el encabezado de una tabla con los colores personalizados.
	 * Si el Look and Feel no acepta colores personalizados (por ejemplo GTK3),
	 * utiliza los colores nativos para evitar conflictos de contraste.
	 * 
	 * @param header el encabezado de tabla a estilizar
	 * @param customBg el color de fondo personalizado
	 * @param customFg el color de texto personalizado
	 */
	public static void estilizarEncabezadoTabla(JTableHeader header, Color customBg, Color customFg) {
		if (header == null) {
			return;
		}
		if (esLookAndFeelSinColoresPersonalizados()) {
			Color nativeBg = UIManager.getColor("TableHeader.background");
			Color nativeFg = UIManager.getColor("TableHeader.foreground");
			if (nativeBg != null) {
				header.setBackground(nativeBg);
			}
			if (nativeFg != null) {
				header.setForeground(colorConContraste(nativeBg, nativeFg));
			}
		} else {
			header.setBackground(customBg);
			header.setForeground(colorConContraste(customBg, customFg));
		}
		corregirContraste(header);
	}

	/** Estila el encabezado de las pestañas sin cambiar sus componentes personalizados. */
	public static void estilizarPestanas(JTabbedPane pestanas, Color fondo, Color texto) {
		if (pestanas == null) {
			return;
		}
		if (AspectoTematico.esDelegadoDeSwing(pestanas.getUI())) {
			pestanas.setUI(new AspectoTematico.Pestanas());
		}
		fondo = fondo != null ? fondo : pestanas.getBackground();
		pestanas.setBackground(fondo);
		pestanas.setForeground(colorConContraste(fondo, texto != null ? texto : pestanas.getForeground()));
		for (int indice = 0; indice < pestanas.getTabCount(); indice++) {
			pestanas.setBackgroundAt(indice, fondo);
			pestanas.setForegroundAt(indice, pestanas.getForeground());
		}
		corregirContraste(pestanas);
	}

	/** Aplica contraste sin sustituir los encabezados de las pestañas. */
	public static void asegurarContrasteEnPestanas(JTabbedPane pestanas, Color fondo, Color texto) {
		estilizarPestanas(pestanas, fondo, texto);
	}

	/**
	 * Estila un JList con los colores personalizados.
	 * Si el Look and Feel no acepta colores personalizados (por ejemplo GTK3),
	 * utiliza los colores nativos para evitar conflictos de contraste.
	 * 
	 * @param lista la lista a estilizar
	 * @param customBg el color de fondo personalizado
	 * @param customFg el color de texto personalizado
	 * @param customSelection el color de selección personalizado
	 */
	public static void estilizarLista(JList<?> lista, Color customBg, Color customFg, Color customSelection) {
		if (lista == null) {
			return;
		}
		if (esLookAndFeelSinColoresPersonalizados()) {
			Color nativeBg = UIManager.getColor("List.background");
			Color nativeFg = UIManager.getColor("List.foreground");
			Color nativeSelBg = UIManager.getColor("List.selectionBackground");
			Color nativeSelFg = UIManager.getColor("List.selectionForeground");
			if (nativeBg != null) {
				lista.setBackground(nativeBg);
			}
			if (nativeFg != null) {
				lista.setForeground(nativeFg);
			}
			if (nativeSelBg != null) {
				lista.setSelectionBackground(nativeSelBg);
			}
			if (nativeSelFg != null) {
				lista.setSelectionForeground(nativeSelFg);
			}
		} else {
			lista.setBackground(customBg);
			lista.setForeground(colorConContraste(customBg, customFg));
			lista.setSelectionBackground(customSelection);
			lista.setSelectionForeground(colorConContraste(customSelection, customFg));
		}
		corregirContraste(lista);
	}

	/**
	 * Estila un JComboBox con los colores personalizados.
	 * Si el Look and Feel no acepta colores personalizados (por ejemplo GTK3),
	 * utiliza los colores nativos para evitar conflictos de contraste.
	 * 
	 * @param combo el combo box a estilizar
	 * @param customBg el color de fondo personalizado
	 * @param customFg el color de texto personalizado
	 */
	public static void estilizarComboBoxTematico(JComboBox<?> selector, Color fondo, Color texto) {
		estilizarComboBoxTematico(selector, fondo, texto, false);
	}

	/** Permite ver el fondo del panel a través del valor cerrado, sin afectar al menú. */
	public static void estilizarComboBoxTematico(JComboBox<?> selector, Color fondo, Color texto,
			boolean fondoTransparente) {
		if (AspectoTematico.esDelegadoDeSwing(selector.getUI())) {
			selector.setUI(new AspectoTematico.Selector());
		}
		selector.setBackground(fondo);
		selector.setForeground(colorConContraste(fondo, texto));
		if (selector.getUI() instanceof AspectoTematico.Selector) {
			boolean eraTransparente = Boolean.TRUE.equals(selector.getClientProperty("selector_fondo_transparente"));
			selector.putClientProperty("selector_fondo_transparente", fondoTransparente ? Boolean.TRUE : null);
			if (fondoTransparente || eraTransparente) {
				selector.setOpaque(!fondoTransparente);
			}
			((AspectoTematico.Selector) selector.getUI()).actualizarColores();
		}
	}

	public static void estilizarComboBox(JComboBox<?> combo, Color customBg, Color customFg) {
		if (combo == null) {
			return;
		}
		if (esLookAndFeelSinColoresPersonalizados()) {
			Color nativeBg = UIManager.getColor("ComboBox.background");
			Color nativeFg = UIManager.getColor("ComboBox.foreground");
			if (nativeBg != null) {
				combo.setBackground(nativeBg);
			}
			if (nativeFg != null) {
				combo.setForeground(nativeFg);
			}
		} else {
			combo.setBackground(customBg);
			combo.setForeground(colorConContraste(customBg, customFg));
		}
		corregirContraste(combo);
	}

	public default void enlanceEvento(HyperlinkEvent e) {
		if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
			abrirURL(e.getDescription());
		}
	}

	public default void abrirURL(String url) {
		try {
			if (url != null && url.startsWith("lectador://")) {
				CrashDetectorLogger.log(url + " (lectador url)");
				LectadorDeConsolasGUI lectador = TipoGUI.LECTADOR_DE_CONSOLAS.obtenerGUIPredeterminado(
						LectadorDeConsolasHoloTalk.ID, () -> new LectadorDeConsolasHoloTalk());
				lectador.procesarHipervinculo(url);
			} else if (url.startsWith("cfr://")) {
				CrashDetectorLogger.log(url + " (cfr url)");
				CfrBase gui = TipoGUI.CFR.obtenerGUIPredeterminado(CfrSakuraRiddle.ID, CfrSakuraRiddle::new);
				gui.procesarHipervinculo(url);

			}

			else if (url.startsWith("quickfix://")) {
				CrashDetectorLogger.log(url + " (quickfix url)");
				QuickFixGUI gui = TipoGUI.QUICKFIX.obtenerGUIPredeterminado(ElementoQuickFixDemonSlayers.ID,
						ElementoQuickFixDemonSlayers::new);
				gui.constructir(MonitorDePID.analizador.obtenerQuickFixConEnlace(url));

			} else if (url.startsWith("docs://")) {
				CrashDetectorLogger.log(url + " (docs url)");
				LectadorDeDocumentosGUI gui = TipoGUI.DOCS.obtenerGUIPredeterminado(LectadorDeDocumentosStudyJuche.ID,
						() -> new LectadorDeDocumentosStudyJuche());
				gui.init();
				gui.setVisible(true);
				gui.procesarHipervinculo(url);
			}

			else if (url != null) {
				CrashDetectorLogger.log(url);
				Desktop.getDesktop().browse(new java.net.URI(url));
			}
		} catch (Exception ex) {
			CrashDetectorLogger.logException(ex);
		}

	}

	/**
	 * Initialisar GUI. No esta usada en PrincipalGUI
	 */
	public void init();

	/**
	 * Elementos de Configs para elementos incluyendo colores y imagenes y
	 * superpuesta
	 * 
	 * @return
	 */
	public List<ElementoConfig> obtenerElementosConfigs();

}

final class RegistroDeAjusteDeContraste {
	private static final String[][] COLORES_DE_SELECCION = {
			{ "ComboBox.selectionBackground", "ComboBox.selectionForeground" },
			{ "List.selectionBackground", "List.selectionForeground" },
			{ "Table.selectionBackground", "Table.selectionForeground" },
			{ "Tree.selectionBackground", "Tree.selectionForeground" }
	};

	private static boolean instalado;

	private RegistroDeAjusteDeContraste() {
	}

	static void ajustarColoresDeSeleccion() {
		for (String[] claves : COLORES_DE_SELECCION) {
			Color fondo = UIManager.getColor(claves[0]);
			Color texto = UIManager.getColor(claves[1]);
			Color textoCorregido = CrashDetectorGUI.colorConContraste(fondo, texto);
			if (texto != null && !texto.equals(textoCorregido)) {
				UIManager.put(claves[1], textoCorregido);
			}
		}
	}

	static synchronized void instalar() {
		if (instalado) {
			return;
		}

		try {
			Toolkit.getDefaultToolkit().addAWTEventListener(evento -> {
				if (evento instanceof WindowEvent && evento.getID() == WindowEvent.WINDOW_OPENED) {
					WindowEvent ventana = (WindowEvent) evento;
					SwingUtilities.invokeLater(() -> CrashDetectorGUI.corregirContraste(ventana.getWindow()));
				} else if (evento instanceof ContainerEvent && evento.getID() == ContainerEvent.COMPONENT_ADDED) {
					ContainerEvent contenedor = (ContainerEvent) evento;
					Component hijo = contenedor.getChild();
					SwingUtilities.invokeLater(() -> CrashDetectorGUI.corregirContraste(hijo));
				}
			}, AWTEvent.WINDOW_EVENT_MASK | AWTEvent.CONTAINER_EVENT_MASK);
			instalado = true;
		} catch (SecurityException e) {
			CrashDetectorLogger.logException(e);
		}
	}
}