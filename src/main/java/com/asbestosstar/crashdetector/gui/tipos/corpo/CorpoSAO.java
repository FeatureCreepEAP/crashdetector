package com.asbestosstar.crashdetector.gui.tipos.corpo;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.border.TitledBorder;

import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.elementos.ComboIdiomasConIcono;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;

public class CorpoSAO extends CorpoBase {
	private static final long serialVersionUID = 1L;
	public static String ID = "sao";

	// Configuraciones de color

	// Inicializar configuraciones de color con valores por defecto que coincidan
	// con la imagen
	/*
	 * Paleta por defecto inspirada en la imagen: - Fondo: pared clara/beige
	 * (dominante). - Texto: casi negro (carpeta). - Botones: gris traje (con texto
	 * claro). - Caja de texto: claro (papel/pared) con borde gris. - Enlace/acento:
	 * tono morado del texto de la imagen. - Bordes: gris piedra del muro.
	 */

	private ConfigColor colorFondoVentana = ConfigColor.de("tema.corpo.sao.color.fondo.ventana",
			new Color(212, 204, 198));
	private ConfigColor colorTexto = ConfigColor.de("tema.corpo.sao.color.texto", new Color(29, 30, 35));
	private ConfigColor colorBoton = ConfigColor.de("tema.corpo.sao.color.boton", new Color(124, 119, 119));
	private ConfigColor colorCajaTexto = ConfigColor.de("tema.corpo.sao.color.caja_texto", new Color(236, 230, 226));
	private ConfigColor colorEnlace = ConfigColor.de("tema.corpo.sao.color.enlace", new Color(89, 72, 84));
	private ConfigColor colorBordePanel = ConfigColor.de("tema.corpo.sao.color.borde_panel", new Color(188, 179, 173));

	// Componentes de la interfaz
	private JPanel raizPanel;
	private JScrollPane desplazamiento;
	private JPanel panelConfiguracion;
	private JPanel panelBotones;
	private JComboBox<String> comboIdiomaRespaldo;
	private JCheckBox checkBuscardor;
	private JTextField campoNombreHerramienta;
	private JCheckBox checkCondenarPirata;
	private JButton botonLanzadoresRecomendados;
	private JButton botonLanzadoresDesaconsejados;
	private JButton botonModsRecomendados;
	private JButton botonModsDesaconsejados;
	private JButton botonAntiTamper;
	private JButton botonFirmas;
	private JButton botonDerechosMaranda;
	private JButton botonVerificaciones;
	private JButton botonPoliticaHardware;
	private JPanel panelDerechos;
	private JCheckBox checkSuprimirConsolaCD;
	private JCheckBox checkSuprimirVDST;
	private JCheckBox checkMostrarSelectorAplicacionPrincipal;
	private JCheckBox checkMostrarBotonCDLauncherPrincipal;
	private JCheckBox checkMostrarBotonCDModsPrincipal;
	private JCheckBox checkMostrarBotonIAPrincipal;

	@Override
	public void init() {
		Rectangle areaUtil = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();

		setTitle(MonitorDePID.idioma.configuracionCorporativa());
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(true);
		setMinimumSize(new Dimension(Math.min(380, areaUtil.width), Math.min(280, areaUtil.height)));
		setPreferredSize(new Dimension(Math.min(620, areaUtil.width), Math.min(510, areaUtil.height)));
		setModal(false);

		raizPanel = new JPanel(new BorderLayout(0, 4));
		raizPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

		panelConfiguracion = new JPanel(new GridBagLayout());
		panelConfiguracion.setBorder(
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(colorBordePanel.obtener(), 1),
						MonitorDePID.idioma.configuracionBasica()));

		comboIdiomaRespaldo = new ComboIdiomasConIcono(getMapaIdiomas());
		agregarCampo(0, MonitorDePID.idioma.idiomaRespaldo(), comboIdiomaRespaldo);
		checkBuscardor = agregarOpcion(1, MonitorDePID.idioma.buscardorHabilitado());
		campoNombreHerramienta = new JTextField(16);
		agregarCampo(2, MonitorDePID.idioma.nombreHerramienta(), campoNombreHerramienta);
		checkCondenarPirata = agregarOpcion(3, MonitorDePID.idioma.condenarPirateria());
		checkSuprimirConsolaCD = agregarOpcion(4, MonitorDePID.idioma.suprimirConsolaCD());
		checkSuprimirVDST = agregarOpcion(5, MonitorDePID.idioma.suprimirVerificacionDeStacktrazos());
		checkMostrarSelectorAplicacionPrincipal = agregarOpcion(6,
				MonitorDePID.idioma.mostrarSelectorAplicacionPrincipal());
		checkMostrarBotonCDLauncherPrincipal = agregarOpcion(7, MonitorDePID.idioma.mostrarBotonCDLauncherPrincipal());
		checkMostrarBotonCDModsPrincipal = agregarOpcion(8, MonitorDePID.idioma.mostrarBotonCDModsPrincipal());
		checkMostrarBotonIAPrincipal = agregarOpcion(9, MonitorDePID.idioma.mostrarBotonIAPrincipal());

		panelDerechos = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
		panelDerechos.setOpaque(false);
		botonDerechosMaranda = new JButton(MonitorDePID.idioma.derechosMiranda());
		botonDerechosMaranda.setVisible(false);
		panelDerechos.add(botonDerechosMaranda);
		GridBagConstraints restriccionesDerechos = restriccionesFila(10);
		restriccionesDerechos.gridwidth = 2;
		panelConfiguracion.add(panelDerechos, restriccionesDerechos);

		panelBotones = new JPanel(new GridBagLayout());
		panelBotones.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(colorBordePanel.obtener(), 1), MonitorDePID.idioma.funcionalidades()));

		botonLanzadoresRecomendados = agregarAccion(0, MonitorDePID.idioma.lanzadoresRecomendados());
		botonLanzadoresDesaconsejados = agregarAccion(1, MonitorDePID.idioma.lanzadoresDesaconsejados());
		botonModsRecomendados = agregarAccion(2, MonitorDePID.idioma.modsRecomendados());
		botonModsDesaconsejados = agregarAccion(3, MonitorDePID.idioma.modsDesaconsejados());
		botonAntiTamper = agregarAccion(4, MonitorDePID.idioma.antiTamper());
		botonFirmas = agregarAccion(5, TipoGUI.EDITOR_FIRMAS.etiquetaDelBoton());
		botonVerificaciones = agregarAccion(6, TipoGUI.DESHABLICAR_VERIFICACIONES.etiquetaDelBoton());
		botonPoliticaHardware = agregarAccion(7, MonitorDePID.idioma.politicaHardwareBotonCorporativo());

		JPanel contenido = new JPanel(new GridBagLayout());
		contenido.setOpaque(false);
		GridBagConstraints seccion = new GridBagConstraints();
		seccion.gridx = 0;
		seccion.weightx = 1.0;
		seccion.fill = GridBagConstraints.HORIZONTAL;
		seccion.insets = new java.awt.Insets(0, 0, 6, 0);
		seccion.gridy = 0;
		contenido.add(panelConfiguracion, seccion);
		seccion.gridy = 1;
		contenido.add(panelBotones, seccion);
		JPanel alineado = new JPanel(new BorderLayout());
		alineado.setOpaque(false);
		alineado.add(contenido, BorderLayout.NORTH);
		desplazamiento = crearDesplazamiento(alineado);
		raizPanel.add(desplazamiento, BorderLayout.CENTER);
		getContentPane().add(raizPanel);

		aplicarApariencia();
		actualizarValores();
		agregarListeners();

		pack();
		setSize(Math.min(getWidth(), areaUtil.width), Math.min(getHeight(), areaUtil.height));
		setLocation(areaUtil.x + (areaUtil.width - getWidth()) / 2,
				areaUtil.y + (areaUtil.height - getHeight()) / 2);
		this.setVisible(true);
	}

	private GridBagConstraints restriccionesFila(int fila) {
		GridBagConstraints restricciones = new GridBagConstraints();
		restricciones.gridx = 0;
		restricciones.gridy = fila;
		restricciones.weightx = 1.0;
		restricciones.anchor = GridBagConstraints.LINE_START;
		restricciones.insets = new java.awt.Insets(2, 6, 2, 6);
		return restricciones;
	}

	private void agregarCampo(int fila, String texto, javax.swing.JComponent campo) {
		GridBagConstraints restricciones = restriccionesFila(fila);
		restricciones.weightx = 0.0;
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setLabelFor(campo);
		etiqueta.setForeground(colorTexto.obtener());
		panelConfiguracion.add(etiqueta, restricciones);
		restricciones.gridx = 1;
		restricciones.weightx = 1.0;
		panelConfiguracion.add(campo, restricciones);
	}

	private JCheckBox agregarOpcion(int fila, String texto) {
		JCheckBox opcion = new JCheckBox(texto);
		opcion.setOpaque(false);
		GridBagConstraints restricciones = restriccionesFila(fila);
		restricciones.gridwidth = 2;
		panelConfiguracion.add(opcion, restricciones);
		return opcion;
	}

	private JButton agregarAccion(int posicion, String texto) {
		JButton boton = new JButton(texto);
		GridBagConstraints restricciones = restriccionesFila(posicion / 2);
		restricciones.gridx = posicion % 2;
		panelBotones.add(boton, restricciones);
		return boton;
	}

	private JScrollPane crearDesplazamiento(JPanel contenido) {
		ImageIcon icono = new ImageIcon(Statics.carpeta.resolve("imagenes/sao.png").toString());
		JViewport visor = new JViewport() {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics graficos) {
				graficos.setColor(getBackground());
				graficos.fillRect(0, 0, getWidth(), getHeight());
				int anchoOriginal = icono.getIconWidth();
				int altoOriginal = icono.getIconHeight();
				if (anchoOriginal <= 0 || altoOriginal <= 0 || getWidth() <= 16 || getHeight() <= 16) {
					return;
				}
				double escala = Math.min(1.0, Math.min(getWidth() * 0.42 / anchoOriginal,
						getHeight() * 0.78 / altoOriginal));
				int ancho = (int) (anchoOriginal * escala);
				int alto = (int) (altoOriginal * escala);
				Graphics2D dibujo = (Graphics2D) graficos.create();
				try {
					dibujo.setComposite(AlphaComposite.SrcOver.derive(0.40f));
					dibujo.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
							RenderingHints.VALUE_INTERPOLATION_BILINEAR);
					dibujo.drawImage(icono.getImage(), getWidth() - ancho - 8, getHeight() - alto - 8,
							ancho, alto, this);
				} finally {
					dibujo.dispose();
				}
			}
		};
		// No copiar píxeles al desplazar: el fondo queda fijo y solo se mueven los controles.
		visor.setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
		visor.setView(contenido);
		JScrollPane resultado = new JScrollPane();
		resultado.setViewport(visor);
		resultado.setBorder(BorderFactory.createEmptyBorder());
		resultado.getVerticalScrollBar().setUnitIncrement(16);
		return resultado;
	}

	@Override
	public void aplicarApariencia() {
		// Aplicar colores a todos los componentes
		getContentPane().setBackground(colorFondoVentana.obtener());
		raizPanel.setBackground(colorFondoVentana.obtener());

		CrashDetectorGUI.estilizarComboBoxTematico(comboIdiomaRespaldo, colorCajaTexto.obtener(), colorTexto.obtener());
		desplazamiento.getViewport().setBackground(colorFondoVentana.obtener());
		panelConfiguracion.setOpaque(false);
		panelBotones.setOpaque(false);
		panelDerechos.setBackground(colorFondoVentana.obtener());

		checkMostrarSelectorAplicacionPrincipal.setForeground(colorTexto.obtener());
		checkMostrarBotonCDLauncherPrincipal.setForeground(colorTexto.obtener());
		checkMostrarBotonCDModsPrincipal.setForeground(colorTexto.obtener());
		checkMostrarBotonIAPrincipal.setForeground(colorTexto.obtener());

		checkMostrarSelectorAplicacionPrincipal.setBackground(colorFondoVentana.obtener());
		checkMostrarBotonCDLauncherPrincipal.setBackground(colorFondoVentana.obtener());
		checkMostrarBotonCDModsPrincipal.setBackground(colorFondoVentana.obtener());
		checkMostrarBotonIAPrincipal.setBackground(colorFondoVentana.obtener());

		checkMostrarSelectorAplicacionPrincipal.setOpaque(false);
		checkMostrarBotonCDLauncherPrincipal.setOpaque(false);
		checkMostrarBotonCDModsPrincipal.setOpaque(false);
		checkMostrarBotonIAPrincipal.setOpaque(false);

		// Estilizar botones
		estilizarBoton(botonLanzadoresRecomendados);
		estilizarBoton(botonLanzadoresDesaconsejados);
		estilizarBoton(botonModsRecomendados);
		estilizarBoton(botonModsDesaconsejados);
		estilizarBoton(botonAntiTamper);
		estilizarBoton(botonFirmas);
		estilizarBoton(botonDerechosMaranda);
		estilizarBoton(botonVerificaciones);
		estilizarBoton(botonPoliticaHardware);

		// Estilizar campo de texto
		estilizarCampo(campoNombreHerramienta);

		// Actualizar checkboxes
		checkBuscardor.setForeground(colorTexto.obtener());
		checkCondenarPirata.setForeground(colorTexto.obtener());
		checkSuprimirConsolaCD.setForeground(colorTexto.obtener());
		checkSuprimirVDST.setForeground(colorTexto.obtener());

		// Actualizar bordes de los paneles
		TitledBorder configBorder = (TitledBorder) panelConfiguracion.getBorder();
		configBorder.setTitleColor(colorTexto.obtener());
		configBorder.setBorder(BorderFactory.createLineBorder(colorBordePanel.obtener(), 1));

		TitledBorder funcBorder = (TitledBorder) panelBotones.getBorder();
		funcBorder.setTitleColor(colorTexto.obtener());
		funcBorder.setBorder(BorderFactory.createLineBorder(colorBordePanel.obtener(), 1));

		// Forzar repintado
		revalidate();
		repaint();
	}

	@Override
	public String id() {
		return ID;
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> elementos = new ArrayList<>();
		colorFondoVentana.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondoVentana());
		colorTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorTexto());
		colorBoton.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBoton());
		colorCajaTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorCajaTexto());
		colorEnlace.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorEnlace());
		colorBordePanel.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBorde());

		elementos.add(colorFondoVentana);
		elementos.add(colorTexto);
		elementos.add(colorBoton);
		elementos.add(colorCajaTexto);
		elementos.add(colorEnlace);
		elementos.add(colorBordePanel);

		return elementos;
	}

	private void actualizarValores() {
		// Establecer valores iniciales desde la configuración
		comboIdiomaRespaldo.setSelectedItem(Idioma.nombreDeIdiomaDesdeCodigo(obtenerIdiomaRespaldo()));
		checkBuscardor.setSelected(obtenerBuscardorHablicar());
		campoNombreHerramienta.setText(obtenerNombreCD());
		checkCondenarPirata.setSelected(obtenerCondenarPirata());
		checkSuprimirConsolaCD.setSelected(obtenerSuprimirConsolaCD());
		checkSuprimirVDST.setSelected(obtenerSuprimirVerificacionDeStacktrazos());

		checkMostrarSelectorAplicacionPrincipal.setSelected(obtenerMostrarSelectorAplicacionPrincipal());
		checkMostrarBotonCDLauncherPrincipal.setSelected(obtenerMostrarBotonCDLauncherPrincipal());
		checkMostrarBotonCDModsPrincipal.setSelected(obtenerMostrarBotonCDModsPrincipal());
		checkMostrarBotonIAPrincipal.setSelected(obtenerMostrarBotonIAPrincipal());

		// Actualizar visibilidad del botón de derechos Maranda
		botonDerechosMaranda.setVisible(obtenerCondenarPirata());
	}

	private void agregarListeners() {
		// Guardar idioma de respaldo al cambiar
		comboIdiomaRespaldo.addActionListener(e -> {
			String seleccionado = (String) comboIdiomaRespaldo.getSelectedItem();
			String codigo = Idioma.codigoDesdeNombreVisible(seleccionado);

			if (codigo != null) {
				escribirIdiomaRespaldo(codigo);
			}
		});

		// Guardar configuración de Buscardor
		checkBuscardor.addActionListener(e -> {
			escribirBuscardorHablicar(checkBuscardor.isSelected());
		});

		// Guardar nombre de la herramienta
		campoNombreHerramienta.addActionListener(e -> {
			escribirNombreCD(campoNombreHerramienta.getText());
		});

		// Guardar configuración de condenar piratería
		checkCondenarPirata.addActionListener(e -> {
			escribirCondenarPirata(checkCondenarPirata.isSelected());
			botonDerechosMaranda.setVisible(checkCondenarPirata.isSelected());
		});

		// Guardar configuración para suprimir consola CD
		checkSuprimirConsolaCD.addActionListener(e -> {
			escribirSuprimirConsolaCD(checkSuprimirConsolaCD.isSelected());
		});

		// Guardar configuración para suprimir verificación de stacktrazos
		checkSuprimirVDST.addActionListener(e -> {
			escribirSuprimirVerificacionDeStacktrazos(checkSuprimirVDST.isSelected());
		});

		botonLanzadoresRecomendados.addActionListener(e -> {
			abrirLanzeresBuenos(this);
		});

		botonLanzadoresDesaconsejados.addActionListener(e -> {
			abrirLanzeresMalos(this);
		});

		botonModsRecomendados.addActionListener(e -> {
			abrirModsBuenas(this);
		});

		botonModsDesaconsejados.addActionListener(e -> {
			abrirModsMalas(this);
		});

		botonAntiTamper.addActionListener(e -> {
			abrirAntiManipulacion(this);
		});

		botonFirmas.addActionListener(e -> {
			abrirEditorCodice(this);
		});

		botonVerificaciones.addActionListener(e -> {
			abrirVerificaciones(this);
		});

		botonPoliticaHardware.addActionListener(e -> {
			abrirPoliticaHardware(this);
		});

		botonDerechosMaranda.addActionListener(e -> {
			abrirMiranda(this);
		});

		// Guardar configuración del selector de aplicación principal
		checkMostrarSelectorAplicacionPrincipal.addActionListener(e -> {
			escribirMostrarSelectorAplicacionPrincipal(checkMostrarSelectorAplicacionPrincipal.isSelected());
		});

		// Guardar configuración del botón CDLauncher principal
		checkMostrarBotonCDLauncherPrincipal.addActionListener(e -> {
			escribirMostrarBotonCDLauncherPrincipal(checkMostrarBotonCDLauncherPrincipal.isSelected());
		});

		// Guardar configuración del botón CDMods principal
		checkMostrarBotonCDModsPrincipal.addActionListener(e -> {
			escribirMostrarBotonCDModsPrincipal(checkMostrarBotonCDModsPrincipal.isSelected());
		});

		// Guardar configuración del botón IA principal
		checkMostrarBotonIAPrincipal.addActionListener(e -> {
			escribirMostrarBotonIAPrincipal(checkMostrarBotonIAPrincipal.isSelected());
		});

	}

	// Métodos auxiliares para estilización
	private void estilizarBoton(JButton btn) {
		estilizarBoton(btn, 4);
	}

	private void estilizarBoton(JButton btn, int paddingV) {
		btn.setBorder(BorderFactory.createEmptyBorder(paddingV, 8, paddingV, 8));
		CrashDetectorGUI.estilizarBoton(btn, colorBoton.obtener(), Color.WHITE);
	}

	private void estilizarCampo(JTextField campo) {
		campo.setBackground(colorCajaTexto.obtener());
		campo.setForeground(CrashDetectorGUI.colorConContraste(colorCajaTexto.obtener(), colorTexto.obtener()));
		campo.setCaretColor(campo.getForeground());
		campo.setBorder(BorderFactory.createLineBorder(colorBoton.obtener().darker(), 1));
	}

	private java.util.LinkedHashMap<String, String> getMapaIdiomas() {
		return Idioma.mapaParaComboBoxIdiomas();
	}
}