package com.asbestosstar.crashdetector.gui.tipos.compartir;

import java.awt.BorderLayout;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import java.net.URL;
import java.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.WindowConstants;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.ConfigMundial;
import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.GeneradorDeInformacion;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.api_sito_registro.APIdeSitioDeRegistro;
import com.asbestosstar.crashdetector.api_sito_registro.DemasiadoGrande;
import com.asbestosstar.crashdetector.api_sito_registro.ErrorConPublicar;
import com.asbestosstar.crashdetector.api_sito_registro.LimteDeTasa;
import com.asbestosstar.crashdetector.api_sito_registro.NoAPIdeRegistro;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.elementos.ElementoOverlayCarga;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.gui.tipos.canario.CanarioDeOrdenJudicialGUI1984;
import com.asbestosstar.crashdetector.gui.tipos.lfpdppp.LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUI;
import com.asbestosstar.crashdetector.gui.tipos.lfpdppp.LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos;

public class DialogoCompartirMomoseNina extends DialogoCompartir {

	public static final String ID = "dialogo_compartir_momose_nina";

	static {
		GUIS.put(ID, DialogoCompartirMomoseNina::new);
	}

	private final ConfigColor colorFondo = ConfigColor.de("dialogo.compartir.momose_nina.fondo",
			new Color(239, 189, 211));
	private final ConfigColor colorPanel = ConfigColor.de("dialogo.compartir.momose_nina.panel",
			new Color(248, 218, 231));
	private final ConfigColor colorPanelSecundario = ConfigColor.de("dialogo.compartir.momose_nina.panel_secundario",
			new Color(255, 255, 255));
	private final ConfigColor colorTexto = ConfigColor.de("dialogo.compartir.momose_nina.texto",
			new Color(52, 34, 47));
	private final ConfigColor colorSubtexto = ConfigColor.de("dialogo.compartir.momose_nina.subtexto",
			new Color(81, 53, 72));
	private final ConfigColor colorAcento = ConfigColor.de("dialogo.compartir.momose_nina.acento",
			new Color(204, 227, 181));
	private final ConfigColor colorAcentoSuave = ConfigColor.de("dialogo.compartir.momose_nina.acento_suave",
			new Color(230, 242, 217));
	private final ConfigColor colorBorde = ConfigColor.de("dialogo.compartir.momose_nina.borde",
			new Color(162, 112, 139));
	private final ConfigColor colorBotonSecundario = ConfigColor.de("dialogo.compartir.momose_nina.boton_secundario",
			new Color(250, 238, 244));
	private final ConfigColor colorCampo = ConfigColor.de("dialogo.compartir.momose_nina.campo",
			new Color(255, 255, 255));

	private JPanel panelCabecera;
	private JPanel panelAcciones;
	private JPanel panelContenido;
	private JScrollPane desplazamiento;
	private JPanel panelResultado;
	private JPanel panelSeccionLogs;
	private JPanel panelSeccionPrivacidad;
	private JPanel panelFilasLogs;
	private JButton botonToggleLogs;
	private JButton botonTogglePrivacidad;
	private JTextArea textoResumen;
	private ElementoOverlayCarga overlayCarga;

	private JPanel contenidoLogs;
	private JPanel contenidoPrivacidad;
	private boolean logsExpandidos = false;
	private boolean privacidadExpandida = false;
	private boolean consentimientoTemporal = false;

	private final List<FilaLog> filasLogs = new ArrayList<FilaLog>();

	@Override
	public String id() {
		return ID;
	}

	@Override
	public void preperar(Instant instant) {
		this.instant = instant;
		setTitle(MonitorDePID.idioma.botonDeCompartirInforme());
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());

		inicializarModeloInterno();

		panelPrincipal = new JPanel(new BorderLayout(12, 12));
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

		panelCabecera = construirCabecera();
		panelAcciones = construirPanelAccionesPrincipales();
		panelContenido = new JPanel(new BorderLayout());
		panelContenido.setOpaque(false);

		panelSeccionLogs = construirSeccionLogs();
		panelSeccionPrivacidad = construirSeccionPrivacidad();
		panelResultado = construirPanelResultado();

		JPanel cuerpo = new JPanel();
		cuerpo.setOpaque(false);
		cuerpo.setLayout(new BoxLayout(cuerpo, BoxLayout.Y_AXIS));
		cuerpo.add(panelAcciones);
		cuerpo.add(Box.createVerticalStrut(10));
		cuerpo.add(panelSeccionLogs);
		cuerpo.add(Box.createVerticalStrut(10));
		cuerpo.add(panelSeccionPrivacidad);
		cuerpo.add(Box.createVerticalStrut(10));
		cuerpo.add(panelResultado);

		panelContenido.add(cuerpo, BorderLayout.NORTH);

		panelPrincipal.add(panelCabecera, BorderLayout.NORTH);
		desplazamiento = new JScrollPane();
		desplazamiento.setBorder(BorderFactory.createEmptyBorder());
		desplazamiento.setViewport(new VisorConIlustracion(cargarImagen()));
		desplazamiento.getVerticalScrollBar().setUnitIncrement(16);
		desplazamiento.setViewportView(panelContenido);
		panelPrincipal.add(desplazamiento, BorderLayout.CENTER);

		add(panelPrincipal, BorderLayout.CENTER);
		inicializarOverlayCarga();

		cargarConsolas();
		reconstruirFilasLogs();
		recargarApariencia();
		pack();
		ajustarAltura(true);
		setLocationRelativeTo(getOwner());
		setVisible(true);
	}

	private void ajustarAltura(boolean inicial) {
		java.awt.GraphicsConfiguration pantalla = getGraphicsConfiguration();
		java.awt.Rectangle zona = pantalla.getBounds();
		Insets margenes = java.awt.Toolkit.getDefaultToolkit().getScreenInsets(pantalla);
		zona.x += margenes.left;
		zona.y += margenes.top;
		zona.width -= margenes.left + margenes.right;
		zona.height -= margenes.top + margenes.bottom;
		int ancho = Math.min(inicial ? 540 : getWidth(), zona.width);
		Insets marco = getInsets();
		Insets relleno = panelPrincipal.getInsets();
		Insets borde = desplazamiento.getInsets();
		int anchoResumen = ancho - marco.left - marco.right - relleno.left - relleno.right
				- panelCabecera.getInsets().left - panelCabecera.getInsets().right;
		textoResumen.setSize(Math.max(1, anchoResumen), Short.MAX_VALUE);
		int alto = panelCabecera.getPreferredSize().height + panelContenido.getPreferredSize().height
				+ marco.top + marco.bottom + relleno.top + relleno.bottom + borde.top + borde.bottom
				+ ((BorderLayout) panelPrincipal.getLayout()).getVgap();
		int altoVisible = Math.min(alto, zona.height);
		setSize(ancho, altoVisible);
		if (!inicial) {
			setLocation(Math.max(zona.x, Math.min(getX(), zona.x + zona.width - ancho)),
					Math.max(zona.y, Math.min(getY(), zona.y + zona.height - altoVisible)));
		}
		validate();
		repaint();
	}

	private void inicializarModeloInterno() {
		modeloTabla = new javax.swing.table.DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Class<?> getColumnClass(int columnIndex) {
				return columnIndex == 0 ? Boolean.class : String.class;
			}
		};
		modeloTabla.addColumn(MonitorDePID.idioma.incluir());
		modeloTabla.addColumn(MonitorDePID.idioma.archivo());
		modeloTabla.addColumn(MonitorDePID.idioma.abrir());
		modeloTabla.addColumn(MonitorDePID.idioma.texto_de_boton_compartir_enlace());
		modeloTabla.addColumn(MonitorDePID.idioma.columna_url());
	}

	private JPanel construirCabecera() {
		JPanel panel = new JPanel(new BorderLayout(12, 12));
		panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

		textoResumen = new JTextArea(MonitorDePID.idioma.resumenCompartirMomoseNina());
		textoResumen.setEditable(false);
		textoResumen.setFocusable(false);
		textoResumen.setLineWrap(true);
		textoResumen.setWrapStyleWord(true);
		textoResumen.setBorder(BorderFactory.createEmptyBorder());
		panel.add(textoResumen, BorderLayout.CENTER);
		return panel;
	}

	private JPanel construirPanelAccionesPrincipales() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setOpaque(false);
		GridBagConstraints posicion = new GridBagConstraints();
		posicion.gridx = 0;
		posicion.weightx = 1;
		posicion.fill = GridBagConstraints.HORIZONTAL;

		botonCompartirTodos = new JButton(MonitorDePID.idioma.botonDeCompartirInforme());
		botonCompartirTodos.addActionListener(e -> ejecutarConConsentimiento(() -> compartirSeleccionadosAsync()));
		ajustarBotonPrincipal(botonCompartirTodos, true);
		posicion.gridy = 0;
		panel.add(botonCompartirTodos, posicion);

		posicion.gridy = 1;
		posicion.insets = new Insets(4, 0, 0, 0);

		botonCompartirInstanciaOModpack = new JButton(MonitorDePID.idioma.texto_de_boton_compartir_instancia_modpack());
		botonCompartirInstanciaOModpack.addActionListener(e -> compartirInstanciaOModpack(e));
		ajustarBotonPrincipal(botonCompartirInstanciaOModpack, false);
		panel.add(botonCompartirInstanciaOModpack, posicion);

		return panel;
	}

	private JPanel construirSeccionLogs() {
		JPanel panel = new JPanel(new BorderLayout(0, 8));
		panel.setOpaque(false);
		panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde.obtener(), 1),
				BorderFactory.createEmptyBorder(8, 8, 8, 8)));

		botonToggleLogs = crearToggleSeccion(MonitorDePID.idioma.registrosIndividualesCompartir(), logsExpandidos, e -> {
			logsExpandidos = !logsExpandidos;
			contenidoLogs.setVisible(logsExpandidos);
			actualizarTextoToggle(botonToggleLogs, MonitorDePID.idioma.registrosIndividualesCompartir(), logsExpandidos);
			ajustarAltura(false);
		});
		panel.add(botonToggleLogs, BorderLayout.NORTH);

		contenidoLogs = new JPanel(new BorderLayout());
		contenidoLogs.setOpaque(false);
		contenidoLogs.setVisible(logsExpandidos);
		panelFilasLogs = new JPanel();
		panelFilasLogs.setOpaque(false);
		panelFilasLogs.setLayout(new BoxLayout(panelFilasLogs, BoxLayout.Y_AXIS));
		contenidoLogs.add(panelFilasLogs, BorderLayout.NORTH);
		panel.add(contenidoLogs, BorderLayout.CENTER);
		return panel;
	}

	private JPanel construirSeccionPrivacidad() {
		JPanel panel = new JPanel(new BorderLayout(0, 8));
		panel.setOpaque(false);
		panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde.obtener(), 1),
				BorderFactory.createEmptyBorder(8, 8, 8, 8)));

		botonTogglePrivacidad = crearToggleSeccion(MonitorDePID.idioma.privacidadConfiguracionCompartir(), privacidadExpandida, e -> {
			privacidadExpandida = !privacidadExpandida;
			contenidoPrivacidad.setVisible(privacidadExpandida);
			actualizarTextoToggle(botonTogglePrivacidad, MonitorDePID.idioma.privacidadConfiguracionCompartir(), privacidadExpandida);
			ajustarAltura(false);
		});
		panel.add(botonTogglePrivacidad, BorderLayout.NORTH);

		contenidoPrivacidad = construirContenidoPrivacidad();
		contenidoPrivacidad.setVisible(privacidadExpandida);
		panel.add(contenidoPrivacidad, BorderLayout.CENTER);
		return panel;
	}

	private JPanel construirContenidoPrivacidad() {
		panelConfig = new JPanel(new GridBagLayout());
		panelConfig.setOpaque(false);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(2, 4, 2, 4);
		gbc.anchor = GridBagConstraints.WEST;
		gbc.fill = GridBagConstraints.HORIZONTAL;

		int y = 0;

		gbc.gridx = 0;
		gbc.gridy = y;
		gbc.weightx = 0;
		panelConfig.add(new JLabel(MonitorDePID.idioma.endpointDeInforme()), gbc);
		gbc.gridx = 1;
		gbc.weightx = 1;
		campoEndpoint = new JTextField(Config.obtenerInstancia().obtenerSitoDeInformes(), 12);
		campoEndpoint.setMinimumSize(new Dimension(0, campoEndpoint.getPreferredSize().height));
		panelConfig.add(campoEndpoint, gbc);
		y++;

		gbc.gridx = 0;
		gbc.gridy = y;
		gbc.weightx = 0;
		panelConfig.add(new JLabel(MonitorDePID.idioma.apiDeLogging()), gbc);
		gbc.gridx = 1;
		gbc.weightx = 1;

		String sitoActual = Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado();
		APIdeSitioDeRegistro apiDef;
		boolean errorApi;
		try {
			apiDef = obtenerAPI();
			errorApi = false;
		} catch (NoAPIdeRegistro e) {
			apiDef = Consola.secure_logger_api;
			sitoActual = "https://securelogger.net/save/log?";
			errorApi = true;
		}

		Map<String, Set<String>> apis = new HashMap<String, Set<String>>();
		for (APIdeSitioDeRegistro api : APIdeSitioDeRegistro.APIS) {
			if (api == null) {
				continue;
			}
			Set<String> sitios = new LinkedHashSet<String>();
			if (api.equals(apiDef) && !errorApi && sitoActual != null) {
				sitios.add(sitoActual);
			}
			sitios.addAll(api.sitiosPorDefecto());
			apis.put(api.nombre(), sitios);
		}

		comboAPI = new SelectorCompacto(apis.keySet().toArray(new String[0]), 180);
		gbc.fill = GridBagConstraints.NONE;
		comboAPI.setSelectedItem(apiDef.nombre());
		panelConfig.add(comboAPI, gbc);
		y++;

		gbc.gridx = 0;
		gbc.gridy = y;
		gbc.weightx = 0;
		panelConfig.add(new JLabel(MonitorDePID.idioma.sitoDeLogging()), gbc);
		gbc.gridx = 1;
		gbc.weightx = 1;
		comboSitioRegistro = new SelectorCompacto(new String[0], 320);
		panelConfig.add(comboSitioRegistro, gbc);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		actualizarComboSitios(apiDef.nombre(), apis.get(apiDef.nombre()), sitoActual);
		comboAPI.addActionListener(e -> {
			String apiSeleccionada = (String) comboAPI.getSelectedItem();
			actualizarComboSitios(apiSeleccionada, apis.get(apiSeleccionada), null);
			actualizarBotonEliminador();
		});
		y++;

		gbc.gridx = 0;
		gbc.gridy = y;
		gbc.gridwidth = 2;
		checkAnonimizar = new JCheckBox(MonitorDePID.idioma.anonimizarRegistros());
		checkAnonimizar.setSelected(ConfigMundial.obtenerInstancia().esAnonimizarRegistros());
		panelConfig.add(checkAnonimizar, gbc);
		y++;

		JPanel filaBotones = new JPanel(new java.awt.GridLayout(0, 1, 0, 4));
		filaBotones.setOpaque(false);
		JButton botonGuardar = new JButton(MonitorDePID.idioma.guardarConfigDeCompartir());
		botonGuardar.addActionListener(e -> guardarConfig());
		filaBotones.add(botonGuardar);

		botonEliminarRegistros = new JButton(MonitorDePID.idioma.eliminarRegistros());
		botonEliminarRegistros.addActionListener(e -> abrirEliminadorDeApiSeleccionada());
		filaBotones.add(botonEliminarRegistros);

		JButton botonConsentimiento = new JButton(MonitorDePID.idioma.consentimientoLFPDPPP());
		botonConsentimiento.addActionListener(e -> mostrarPopupConsentimiento(null));
		filaBotones.add(botonConsentimiento);

		JButton botonCanario = new JButton(MonitorDePID.idioma.buscador_canario_de_orden_label());
		botonCanario.addActionListener(e -> TipoGUI.CANARIO
				.obtenerGUIPredeterminado(CanarioDeOrdenJudicialGUI1984.ID, () -> new CanarioDeOrdenJudicialGUI1984())
				.init());
		filaBotones.add(botonCanario);

		gbc.gridx = 0;
		gbc.gridy = y;
		gbc.gridwidth = 2;
		panelConfig.add(filaBotones, gbc);

		actualizarBotonEliminador();
		return panelConfig;
	}

	private JPanel construirPanelResultado() {
		JPanel panel = new JPanel(new BorderLayout(6, 6));
		panel.setOpaque(false);
		panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde.obtener(), 1),
				BorderFactory.createEmptyBorder(8, 8, 8, 8)));

		JLabel etiqueta = new JLabel(MonitorDePID.idioma.ultimoResultadoCompartir());
		panel.add(etiqueta, BorderLayout.NORTH);

		campoEnlaceReporte = new JTextField();
		campoEnlaceReporte.setEditable(false);
		campoEnlaceReporte.setFocusable(false);
		campoEnlaceReporte.setPreferredSize(new Dimension(100, 30));
		panel.add(campoEnlaceReporte, BorderLayout.CENTER);

		return panel;
	}

	private void reconstruirFilasLogs() {
		filasLogs.clear();
		panelFilasLogs.removeAll();
		for (int i = 0; i < MonitorDePID.consolas.size(); i++) {
			Consola consola = MonitorDePID.consolas.get(i);
			FilaLog fila = new FilaLog(i, consola);
			filasLogs.add(fila);
			if (panelFilasLogs.getComponentCount() > 0) {
				panelFilasLogs.add(Box.createVerticalStrut(4));
			}
			panelFilasLogs.add(fila.panel);
		}
		panelFilasLogs.revalidate();
		panelFilasLogs.repaint();
	}

	private void ejecutarConConsentimiento(Runnable accion) {
		try {
			ConfigMundial cfg = ConfigMundial.obtenerInstancia();
			if (!cfg.obtenerConsentimientoLFPDPPP() && !consentimientoTemporal) {
				mostrarPopupConsentimiento(accion);
				return;
			}
			accion.run();
		} catch (Throwable t) {
			mostrarError(MonitorDePID.idioma.error_inesperado_al_compartir(), t);
		}
	}

	private void mostrarPopupConsentimiento(Runnable despues) {
		try {
			LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUI gui = TipoGUI.LFPDPPP
					.obtenerGUIPredeterminado(
							LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos.ID,
							() -> new LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos());
			gui.setDespuesDeAceptar(() -> {
				consentimientoTemporal = true;
				if (despues != null) {
					SwingUtilities.invokeLater(despues);
				}
			});
			gui.init();
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			mostrarError(MonitorDePID.idioma.error_inesperado(), t);
		}
	}

	private void inicializarOverlayCarga() {
		overlayCarga = new ElementoOverlayCarga();
		getRootPane().setGlassPane(overlayCarga);
		overlayCarga.setVisible(false);
	}

	@Override
	public void setEnviando(boolean enviando) {
		if (!SwingUtilities.isEventDispatchThread()) {
			SwingUtilities.invokeLater(() -> setEnviando(enviando));
			return;
		}

		super.setEnviando(enviando);

		if (botonToggleLogs != null) {
			botonToggleLogs.setEnabled(!enviando);
		}
		if (botonTogglePrivacidad != null) {
			botonTogglePrivacidad.setEnabled(!enviando);
		}

		for (FilaLog fila : filasLogs) {
			fila.incluir.setEnabled(!enviando);
			fila.abrir.setEnabled(!enviando);
			fila.compartir.setEnabled(!enviando);
		}

		if (overlayCarga != null) {
			if (enviando) {
				overlayCarga.recargarContenido();
			}
			overlayCarga.setVisible(enviando);
			overlayCarga.revalidate();
			overlayCarga.repaint();
		}
	}

	private void compartirSeleccionadosAsync() {
		final ArrayList<Consola> seleccionados = new ArrayList<Consola>();
		final ArrayList<Integer> filasSeleccionadas = new ArrayList<Integer>();

		if (modeloTabla != null) {
			for (int i = 0; i < modeloTabla.getRowCount(); i++) {
				if (Boolean.TRUE.equals(modeloTabla.getValueAt(i, 0))) {
					seleccionados.add(MonitorDePID.consolas.get(i));
					filasSeleccionadas.add(Integer.valueOf(i));
				}
			}
		}

		if (seleccionados.isEmpty()) {
			return;
		}

		setEnviando(true);

		new SwingWorker<ResultadoCargaLogs, Void>() {
			@Override
			protected ResultadoCargaLogs doInBackground() throws Exception {
				String enlaceReporte = GeneradorDeInformacion.compartir(seleccionados, instant);
				List<String> enlacesPorFila = new ArrayList<String>(seleccionados.size());

				for (Consola consola : seleccionados) {
					List<String> urls = consola.obtainerEnlaces();
					enlacesPorFila.add(urls == null || urls.isEmpty() ? "" : String.join(" ", urls));
				}

				return new ResultadoCargaLogs(enlaceReporte, filasSeleccionadas, enlacesPorFila);
			}

			@Override
			protected void done() {
				try {
					ResultadoCargaLogs resultado = get();

					if (campoEnlaceReporte != null) {
						campoEnlaceReporte.setText(resultado.enlaceReporte);
					}
					MonitorDePID.enlace = resultado.enlaceReporte;

					for (int i = 0; i < resultado.filas.size(); i++) {
						int filaModelo = resultado.filas.get(i).intValue();
						String enlaces = resultado.enlacesPorFila.get(i);

						if (modeloTabla != null && filaModelo < modeloTabla.getRowCount()) {
							modeloTabla.setValueAt(enlaces, filaModelo, 4);
						}
						if (filaModelo >= 0 && filaModelo < filasLogs.size()) {
							filasLogs.get(filaModelo).enlace.setText(enlaces);
						}
					}

					abrirOCopiarEnlace(resultado.enlaceReporte);
				} catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
					mostrarError(MonitorDePID.idioma.error_inesperado_al_compartir(), ex);
				} catch (ExecutionException ex) {
					mostrarErrorCarga(ex.getCause(), false);
				} finally {
					setEnviando(false);
				}
			}
		}.execute();
	}

	private void compartirLogIndividual(FilaLog fila) {
		ejecutarConConsentimiento(() -> {
			setEnviando(true);

			new SwingWorker<List<String>, Void>() {
				@Override
				protected List<String> doInBackground() throws Exception {
					return fila.consola.obtainerEnlaces();
				}

				@Override
				protected void done() {
					try {
						List<String> urls = get();
						String celda = urls == null || urls.isEmpty() ? "" : String.join("\n", urls);

						fila.enlace.setText(celda);
						if (modeloTabla != null && fila.index < modeloTabla.getRowCount()) {
							modeloTabla.setValueAt(celda, fila.index, 4);
						}
						if (campoEnlaceReporte != null) {
							campoEnlaceReporte.setText(celda);
						}
						if (!celda.isEmpty()) {
							copiarAlPortapapeles(celda);
							mostrarInfo(MonitorDePID.idioma.copiadoAlPortapapeles());
						}
					} catch (InterruptedException ex) {
						Thread.currentThread().interrupt();
						mostrarError(MonitorDePID.idioma.error_inesperado_al_generar_enlaces(), ex);
					} catch (ExecutionException ex) {
						mostrarErrorCarga(ex.getCause(), true);
					} finally {
						setEnviando(false);
					}
				}
			}.execute();
		});
	}

	private void abrirOCopiarEnlace(String enlace) {
		if (enlace == null || enlace.isEmpty()) {
			return;
		}

		try {
			if (Desktop.isDesktopSupported()) {
				Desktop.getDesktop().browse(new URL(enlace).toURI());
			} else {
				copiarAlPortapapeles(enlace);
				mostrarInfo(MonitorDePID.idioma.copiadoAlPortapapeles());
			}
		} catch (Exception ex) {
			copiarAlPortapapeles(enlace);
			mostrarInfo(MonitorDePID.idioma.copiadoAlPortapapeles());
			CrashDetectorLogger.logException(ex);
		}
	}

	private void mostrarErrorCarga(Throwable causa, boolean generandoEnlaces) {
		Throwable error = causa == null ? new IllegalStateException("Error de carga desconocido") : causa;

		if (error instanceof DemasiadoGrande) {
			mostrarError(MonitorDePID.idioma.registroDemasiadoGrande(), error);
		} else if (error instanceof ErrorConPublicar) {
			ErrorConPublicar errorPublicacion = (ErrorConPublicar) error;
			mostrarError(MonitorDePID.idioma.errorConPublicarRegistro(errorPublicacion.problema), errorPublicacion);
		} else if (error instanceof NoAPIdeRegistro) {
			mostrarError(MonitorDePID.idioma.apiDeRegistroNoExiste(), error);
		} else if (error instanceof LimteDeTasa) {
			mostrarError(MonitorDePID.idioma.limite_de_solicitudes(), error);
		} else {
			mostrarError(generandoEnlaces ? MonitorDePID.idioma.error_inesperado_al_generar_enlaces()
					: MonitorDePID.idioma.error_inesperado_al_compartir(), error);
		}
	}

	private static final class ResultadoCargaLogs {
		final String enlaceReporte;
		final List<Integer> filas;
		final List<String> enlacesPorFila;

		ResultadoCargaLogs(String enlaceReporte, List<Integer> filas, List<String> enlacesPorFila) {
			this.enlaceReporte = enlaceReporte;
			this.filas = new ArrayList<Integer>(filas);
			this.enlacesPorFila = new ArrayList<String>(enlacesPorFila);
		}
	}

	private void abrirArchivo(Consola consola) {
		try {
			if (consola == null || consola.archivo == null) {
				return;
			}
			File f = consola.archivo.toFile();
			if (!Desktop.isDesktopSupported()) {
				copiarAlPortapapeles(f.getAbsolutePath());
				mostrarInfo(MonitorDePID.idioma.escritorio_no_soportado_se_copia_ruta());
				return;
			}
			Desktop d = Desktop.getDesktop();
			if (f.exists() && d.isSupported(Desktop.Action.OPEN)) {
				d.open(f);
			} else {
				File parent = f.getParentFile();
				if (parent != null && parent.exists() && d.isSupported(Desktop.Action.OPEN)) {
					d.open(parent);
				} else {
					copiarAlPortapapeles(f.getAbsolutePath());
					mostrarInfo(MonitorDePID.idioma.no_se_pudo_abrir_se_copia_ruta());
				}
			}
		} catch (Throwable t) {
			mostrarError(MonitorDePID.idioma.no_se_pudo_editar_se_copia_ruta(), t);
		}
	}

	private JButton crearToggleSeccion(String titulo, boolean expandido, java.awt.event.ActionListener accion) {
		JButton boton = new JButton();
		actualizarTextoToggle(boton, titulo, expandido);
		boton.setHorizontalAlignment(SwingConstants.LEFT);
		boton.addActionListener(accion);
		return boton;
	}

	private void actualizarTextoToggle(JButton boton, String titulo, boolean expandido) {
		boton.setText((expandido ? "▼ " : "▶ ") + titulo);
	}

	private void ajustarBotonPrincipal(JButton boton, boolean primario) {
		boton.setAlignmentX(Component.LEFT_ALIGNMENT);
		boton.setFont(new Font("SansSerif", Font.BOLD, 14));
		boton.setFocusPainted(false);
		CrashDetectorGUI.estilizarBoton(boton, primario ? colorAcento.obtener() : colorBotonSecundario.obtener(),
				colorTexto.obtener());
		boton.setMaximumSize(boton.getPreferredSize());
	}

	private static JPanel crearFilaBotones() {
		JPanel fila = new JPanel();
		fila.setLayout(new BoxLayout(fila, BoxLayout.X_AXIS));
		fila.setAlignmentX(Component.LEFT_ALIGNMENT);
		return fila;
	}

	private static final class SelectorCompacto extends JComboBox<String> {
		private static final long serialVersionUID = 1L;
		private final int anchoMaximo;

		SelectorCompacto(String[] opciones, int anchoMaximo) {
			super(opciones);
			this.anchoMaximo = anchoMaximo;
			addActionListener(e -> {
				setToolTipText((String) getSelectedItem());
				revalidate();
			});
			setToolTipText((String) getSelectedItem());
		}

		@Override
		public Dimension getPreferredSize() {
			Dimension natural = super.getPreferredSize();
			if (anchoMaximo <= 0 || getFont() == null) {
				return natural;
			}
			String seleccion = (String) getSelectedItem();
			int anchoTexto = seleccion == null ? 0 : getFontMetrics(getFont()).stringWidth(seleccion);
			Insets borde = getInsets();
			int ancho = anchoTexto + borde.left + borde.right + natural.height + 8;
			return new Dimension(Math.min(ancho, anchoMaximo), natural.height);
		}
	}

	private Image cargarImagen() {
		if (Statics.carpeta != null) {
			ImageIcon icono = new ImageIcon(Statics.carpeta.resolve("imagenes/momose_nina.png").toString());
			if (icono.getIconWidth() > 0) {
				return icono.getImage();
			}
		}
		java.net.URL recurso = getClass().getResource("/imagenes/momose_nina.png");
		return recurso == null ? null : new ImageIcon(recurso).getImage();
	}

	private static final class VisorConIlustracion extends JViewport {
		private static final long serialVersionUID = 1L;
		private final Image imagen;

		VisorConIlustracion(Image imagen) {
			this.imagen = imagen;
			setScrollMode(SIMPLE_SCROLL_MODE);
		}

		@Override
		protected void paintComponent(Graphics graficos) {
			super.paintComponent(graficos);
			if (imagen == null) {
				return;
			}
			int anchoImagen = imagen.getWidth(this);
			int altoImagen = imagen.getHeight(this);
			if (anchoImagen <= 0 || altoImagen <= 0 || getWidth() <= 16 || getHeight() <= 16) {
				return;
			}
			double escala = Math.min(Math.min(256, getWidth() - 16) / (double) anchoImagen,
					(getHeight() - 16) / (double) altoImagen);
			int ancho = (int) (anchoImagen * escala);
			int alto = (int) (altoImagen * escala);
			Graphics2D copia = (Graphics2D) graficos.create();
			try {
				copia.setComposite(AlphaComposite.SrcOver.derive(0.27f));
				copia.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
				copia.drawImage(imagen, getWidth() - ancho - 8, getHeight() - alto - 8, ancho, alto, this);
			} finally {
				copia.dispose();
			}
		}
	}

	@Override
	public void recargarApariencia() {
		aplicarRecursivo(panelPrincipal);

		if (panelPrincipal != null) {
			panelPrincipal.setBackground(colorFondo.obtener());
		}
		if (panelCabecera != null) {
			panelCabecera.setBackground(colorFondo.obtener());
		}
		if (panelAcciones != null) {
			panelAcciones.setBackground(colorPanel.obtener());
		}
		if (panelContenido != null) {
			panelContenido.setBackground(colorFondo.obtener());
			desplazamiento.getViewport().setBackground(colorFondo.obtener());
		}
		if (panelResultado != null) {
			panelResultado.setBackground(colorPanel.obtener());
		}
		if (panelSeccionLogs != null) {
			panelSeccionLogs.setBackground(colorPanel.obtener());
		}
		if (panelSeccionPrivacidad != null) {
			panelSeccionPrivacidad.setBackground(colorPanel.obtener());
		}
		if (contenidoLogs != null) {
			contenidoLogs.setBackground(colorPanelSecundario.obtener());
		}
		if (contenidoPrivacidad != null) {
			contenidoPrivacidad.setBackground(colorPanelSecundario.obtener());
		}
		if (panelFilasLogs != null) {
			panelFilasLogs.setBackground(colorPanelSecundario.obtener());
		}
		if (textoResumen != null) {
			textoResumen.setBackground(colorFondo.obtener());
			textoResumen.setForeground(colorSubtexto.obtener());
		}
		if (campoEnlaceReporte != null) {
			campoEnlaceReporte.setBackground(colorCampo.obtener());
			campoEnlaceReporte.setForeground(colorTexto.obtener());
		}
		if (campoEndpoint != null) {
			campoEndpoint.setBackground(colorCampo.obtener());
			campoEndpoint.setForeground(colorTexto.obtener());
		}
		if (comboAPI != null) {
			CrashDetectorGUI.estilizarComboBoxTematico(comboAPI, colorCampo.obtener(), colorTexto.obtener(), true);
		}
		if (comboSitioRegistro != null) {
			CrashDetectorGUI.estilizarComboBoxTematico(comboSitioRegistro, colorCampo.obtener(), colorTexto.obtener(), true);
		}
		if (checkAnonimizar != null) {
			checkAnonimizar.setBackground(colorPanelSecundario.obtener());
			checkAnonimizar.setForeground(colorTexto.obtener());
		}
		for (FilaLog fila : filasLogs) {
			fila.aplicarApariencia();
		}
		if (overlayCarga != null) {
			overlayCarga.recargarContenido();
		}
		estilizarSeccion(botonToggleLogs);
		estilizarSeccion(botonTogglePrivacidad);
		ajustarBotonPrincipal(botonCompartirTodos, true);
		ajustarBotonPrincipal(botonCompartirInstanciaOModpack, false);

		revalidate();
		repaint();
	}

	private void estilizarSeccion(JButton boton) {
		if (boton == null) {
			return;
		}
		boton.setFocusPainted(false);
		boton.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		CrashDetectorGUI.estilizarBoton(boton, colorPanel.obtener(), colorTexto.obtener());
		boton.setContentAreaFilled(false);
		boton.setOpaque(false);
	}

	private void aplicarRecursivo(Component c) {
		if (c == null) {
			return;
		}
		c.setForeground(colorTexto.obtener());
		if (c instanceof JPanel) {
			c.setBackground(colorPanel.obtener());
		}
		if (c instanceof java.awt.Container) {
			for (Component hijo : ((java.awt.Container) c).getComponents()) {
				aplicarRecursivo(hijo);
			}
		}
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> ret = new ArrayList<ElementoConfig>();
		ret.add(colorFondo);
		ret.add(colorPanel);
		ret.add(colorPanelSecundario);
		ret.add(colorTexto);
		ret.add(colorSubtexto);
		ret.add(colorAcento);
		ret.add(colorAcentoSuave);
		ret.add(colorBorde);
		ret.add(colorBotonSecundario);
		ret.add(colorCampo);
		return ret;
	}

	private class FilaLog {
		final int index;
		final Consola consola;
		final JPanel panel;
		final JCheckBox incluir;
		final JLabel nombre;
		final JButton abrir;
		final JButton compartir;
		final JTextField enlace;

		FilaLog(int index, Consola consola) {
			this.index = index;
			this.consola = consola;
			this.panel = new JPanel(new BorderLayout(8, 8));
			this.panel.setOpaque(false);
			this.panel.setBorder(
					BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde.obtener(), 1),
							BorderFactory.createEmptyBorder(8, 8, 8, 8)));

			JPanel izquierda = new JPanel();
			izquierda.setOpaque(false);
			izquierda.setLayout(new BoxLayout(izquierda, BoxLayout.Y_AXIS));
			incluir = new JCheckBox(MonitorDePID.idioma.incluir(), true);
			incluir.addActionListener(e -> {
				if (modeloTabla != null && index < modeloTabla.getRowCount()) {
					modeloTabla.setValueAt(Boolean.valueOf(incluir.isSelected()), index, 0);
				}
			});
			nombre = new JLabel(consola != null && consola.archivo != null && consola.archivo.getFileName() != null
					? consola.archivo.getFileName().toString()
					: "log.txt");
			nombre.setFont(new Font("SansSerif", Font.BOLD, 13));
			izquierda.add(incluir);
			izquierda.add(Box.createVerticalStrut(2));
			izquierda.add(nombre);

			JPanel derecha = new JPanel();
			derecha.setOpaque(false);
			derecha.setLayout(new BoxLayout(derecha, BoxLayout.Y_AXIS));
			JPanel filaBotones = crearFilaBotones();
			filaBotones.setOpaque(false);
			abrir = new JButton(MonitorDePID.idioma.abrir());
			abrir.addActionListener(e -> abrirArchivo(consola));
			compartir = new JButton(MonitorDePID.idioma.texto_de_boton_compartir_enlace());
			compartir.addActionListener(e -> compartirLogIndividual(this));
			filaBotones.add(abrir);
			filaBotones.add(Box.createHorizontalStrut(6));
			filaBotones.add(compartir);
			enlace = new JTextField();
			enlace.setEditable(false);
			enlace.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
			derecha.add(filaBotones);
			derecha.add(Box.createVerticalStrut(6));
			derecha.add(enlace);

			panel.add(izquierda, BorderLayout.WEST);
			panel.add(derecha, BorderLayout.CENTER);
			aplicarApariencia();
		}

		void aplicarApariencia() {
			panel.setBackground(colorPanelSecundario.obtener());
			incluir.setBackground(colorPanelSecundario.obtener());
			incluir.setForeground(colorTexto.obtener());
			nombre.setForeground(colorTexto.obtener());
			enlace.setBackground(colorCampo.obtener());
			enlace.setForeground(colorTexto.obtener());
			for (JButton boton : new JButton[] { abrir, compartir }) {
				boton.setFocusPainted(false);
				if (!esMacOS()) {
					CrashDetectorGUI.estilizarBoton(boton, colorBotonSecundario.obtener(), colorTexto.obtener());
					boton.setOpaque(true);
				}
			}
		}
	}
}