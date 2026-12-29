package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ConfigBoolean;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.elementos.BotonDeBarraLateralDerecha;
import com.asbestosstar.crashdetector.gui.elementos.ElementoOverlayCarga;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.Campo;
import com.asbestosstar.crashdetector.waifu.ConsultasWaifu;
import com.asbestosstar.crashdetector.waifu.WaifuAPI;
import com.asbestosstar.crashdetector.waifu.VersionIndexadaWaifu;

/**
 * GUI funcional para explorar NeoForge Waifu.
 *
 * Esta clase contiene la lógica, los componentes y la ejecución de consultas.
 * La apariencia concreta se mantiene en una implementación separada para seguir
 * el patrón de TipoGUI usado por CrashDetector.
 */
public abstract class NeoForgeWaifuGUI extends JFrame implements CrashDetectorGUI, BotonDeBarraLateralDerecha {

	private static final long serialVersionUID = 1L;

	public static final Map<String, Supplier<NeoForgeWaifuGUI>> GUIS = new java.util.HashMap<String, Supplier<NeoForgeWaifuGUI>>();

	public final ConfigBoolean mostrarEditorAvanzado = ConfigBoolean.de("gui.neoforge_waifu.mostrar_editor_avanzado",
			false);

	public JPanel panelRaiz;
	public JPanel panelCabecera;
	public JPanel panelTrabajo;
	public JPanel panelControles;
	public JPanel panelConsultaAvanzada;
	public JPanel panelBotones;

	public JLabel etiquetaTitulo;
	public JLabel etiquetaTipoConsulta;
	public JLabel etiquetaVariables;
	public JLabel etiquetaOperacion;
	public JLabel etiquetaConsulta;

	public JTextArea areaDescripcion;
	public JComboBox<String> comboConsulta;
	public JTextArea areaVariables;
	public JTextField campoOperacion;
	public JTextArea areaConsulta;
	public JTextArea areaResultados;

	public JCheckBox checkEditorAvanzado;
	public JButton botonEjecutar;
	public JButton botonCopiar;
	public JButton botonCerrar;

	public JScrollPane scrollVariables;
	public JScrollPane scrollConsulta;
	public JScrollPane scrollResultados;
	protected JTabbedPane pestanasResultados;
	protected JTable tablaResultados;
	private JScrollPane scrollVisual;
	private ElementoOverlayCarga overlayCarga;
	private JLabel avisoConsulta;

	private JPanel panelSuperiorConsultas;
	private JPanel panelModos;
	private JSplitPane divisor;
	private Color fondoFormulario;
	private Color fondoEntrada;
	private Color textoFormulario;
	private JPanel panelGuiado;
	private JComboBox<String> comboAvanzado;
	private final Map<Campo, JTextField> camposGuiados = new EnumMap<>(Campo.class);
	private final Map<String, Map<Campo, String>> borradoresGuiados = new java.util.HashMap<>();
	private String idGuiadoAnterior;
	private List<VersionIndexadaWaifu> versionesIndexadas;
	private SelectorVersionWaifu selectorVersion;

	protected NeoForgeWaifuGUI() {
		mostrarEditorAvanzado
				.establecerNombreParaMostrar(() -> MonitorDePID.idioma.neoforgeWaifuMostrarEditorAvanzado());
	}

	@Override
	public final TipoGUI<NeoForgeWaifuGUI> tipo() {
		return TipoGUI.NEOFORGE_WAIFU;
	}

	private String idsSolucionRapida;

	/** Abre el formulario con los IDs del diagnóstico, sin ejecutar la consulta. */
	public final void abrirBusquedaDeDependencias(String ids) {
		idsSolucionRapida = ids;
		init();
	}

	@Override
	public void init() {
		configurarVentana();
		construirInterfaz();
		aplicarApariencia();
		setVisible(true);
		cargarVersionesIndexadas();
	}

	/**
	 * Configura solamente propiedades funcionales de la ventana.
	 */
	protected void configurarVentana() {
		setTitle(MonitorDePID.idioma.neoforgeWaifuTitulo());
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(1040, 760);
		setMinimumSize(new Dimension(820, 620));
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
	}

	/**
	 * Construye la interfaz sin fijar colores.
	 */
	protected void construirInterfaz() {
		panelRaiz = new JPanel(new BorderLayout(10, 10));
		panelRaiz.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

		panelCabecera = new JPanel(new BorderLayout(8, 8));
		etiquetaTitulo = new JLabel(MonitorDePID.idioma.neoforgeWaifuTitulo());
		etiquetaTitulo.setFont(etiquetaTitulo.getFont().deriveFont(Font.BOLD, 22f));

		areaDescripcion = new JTextArea(MonitorDePID.idioma.neoforgeWaifuDescripcion());
		areaDescripcion.setEditable(false);
		areaDescripcion.setLineWrap(true);
		areaDescripcion.setWrapStyleWord(true);
		areaDescripcion.setOpaque(false);

		panelCabecera.add(etiquetaTitulo, BorderLayout.NORTH);
		panelCabecera.add(areaDescripcion, BorderLayout.CENTER);

		panelTrabajo = new JPanel(new BorderLayout(10, 10));

		JPanel panelConsultas = new JPanel(new BorderLayout(8, 8));
		panelControles = crearPanelControles();
		panelConsultaAvanzada = crearPanelConsultaAvanzada();

		JPanel panelVariables = new JPanel(new BorderLayout(4, 4));
		etiquetaVariables = new JLabel(MonitorDePID.idioma.neoforgeWaifuVariablesJson());
		areaVariables = new JTextArea(8, 50);
		areaVariables.setLineWrap(true);
		areaVariables.setWrapStyleWord(true);
		scrollVariables = new JScrollPane(areaVariables);
		panelVariables.add(etiquetaVariables, BorderLayout.NORTH);
		panelVariables.add(scrollVariables, BorderLayout.CENTER);

		panelSuperiorConsultas = new JPanel(new BorderLayout(8, 8));
		panelSuperiorConsultas.add(panelControles, BorderLayout.NORTH);
		panelModos = new JPanel(new CardLayout());
		panelGuiado = new JPanel(new GridBagLayout());
		JPanel envolturaGuiada = new JPanel(new BorderLayout());
		envolturaGuiada.add(panelGuiado, BorderLayout.NORTH);
		panelModos.add(new JScrollPane(envolturaGuiada), "guiada");
		JPanel panelAvanzado = new JPanel(new GridLayout(2, 1, 0, 4));
		panelAvanzado.add(panelVariables);
		panelAvanzado.add(panelConsultaAvanzada);
		panelModos.add(panelAvanzado, "avanzada");
		panelSuperiorConsultas.add(panelModos, BorderLayout.CENTER);

		areaResultados = new JTextArea();
		areaResultados.setEditable(false);
		areaResultados.setLineWrap(true);
		areaResultados.setWrapStyleWord(true);
		scrollResultados = new JScrollPane(areaResultados);
		scrollResultados.setBorder(BorderFactory.createTitledBorder(MonitorDePID.idioma.resultadosDeBusqueda()));

		tablaResultados = new JTable();
		tablaResultados.setAutoCreateRowSorter(true);
		tablaResultados.setFillsViewportHeight(true);
		scrollVisual = new JScrollPane(tablaResultados);
		pestanasResultados = new JTabbedPane();
		pestanasResultados.addTab("JSON", scrollResultados);

		divisor = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelSuperiorConsultas, pestanasResultados);
		divisor.setResizeWeight(0.55);

		panelConsultas.add(divisor, BorderLayout.CENTER);
		panelTrabajo.add(panelConsultas, BorderLayout.CENTER);

		panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
		botonEjecutar = new JButton(MonitorDePID.idioma.neoforgeWaifuEjecutar());
		botonCopiar = new JButton(MonitorDePID.idioma.copiarTodo());
		botonCerrar = new JButton(MonitorDePID.idioma.cerrar());

		botonEjecutar.addActionListener(e -> ejecutarConsulta());
		botonCopiar.addActionListener(e -> copiarResultados());
		botonCerrar.addActionListener(e -> dispose());

		overlayCarga = new ElementoOverlayCarga();
		getRootPane().setGlassPane(overlayCarga);
		JComponent notaMascota = crearNotaMascota();
		if (notaMascota != null) {
			panelBotones.add(notaMascota);
		}
		panelBotones.add(botonEjecutar);
		panelBotones.add(botonCopiar);
		panelBotones.add(botonCerrar);

		panelRaiz.add(panelCabecera, BorderLayout.NORTH);
		panelRaiz.add(panelTrabajo, BorderLayout.CENTER);
		avisoConsulta = new JLabel();
		avisoConsulta.setVisible(false);
		JPanel pieConsulta = new JPanel(new BorderLayout(0, 4));
		pieConsulta.setOpaque(false);
		pieConsulta.add(avisoConsulta, BorderLayout.NORTH);
		pieConsulta.add(panelBotones, BorderLayout.SOUTH);
		panelRaiz.add(pieConsulta, BorderLayout.SOUTH);
		overlayCarga.setVisible(false);
		add(panelRaiz, BorderLayout.CENTER);

		cargarTiposConsulta();
	}

	private JPanel crearPanelControles() {
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(2, 2, 2, 6);
		gbc.anchor = GridBagConstraints.WEST;

		etiquetaTipoConsulta = new JLabel(MonitorDePID.idioma.neoforgeWaifuTipoConsulta());
		comboConsulta = new JComboBox<String>();
		comboConsulta.setPreferredSize(new Dimension(260, 30));

		checkEditorAvanzado = new JCheckBox(MonitorDePID.idioma.neoforgeWaifuMostrarEditorAvanzado(),
				idsSolucionRapida == null && mostrarEditorAvanzado.obtener().booleanValue());
		checkEditorAvanzado.setVisible(idsSolucionRapida == null);

		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(etiquetaTipoConsulta, gbc);

		gbc.gridx = 1;
		gbc.weightx = 1.0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		panel.add(comboConsulta, gbc);

		comboAvanzado = new JComboBox<>();
		for (String id : ConsultasWaifu.ids()) {
			comboAvanzado.addItem(id);
		}
		comboAvanzado.setSelectedItem(ConsultasWaifu.ID_RAW);
		comboAvanzado.setPreferredSize(comboConsulta.getPreferredSize());
		panel.add(comboAvanzado, gbc);

		gbc.gridx = 2;
		gbc.weightx = 0.0;
		gbc.fill = GridBagConstraints.NONE;
		panel.add(checkEditorAvanzado, gbc);

		comboConsulta.addActionListener(e -> aplicarConsultaSeleccionada());
		comboAvanzado.addActionListener(e -> cargarPlantillaAvanzada());

		checkEditorAvanzado.addActionListener(e -> {
			try {
				mostrarEditorAvanzado.escribir(Boolean.valueOf(checkEditorAvanzado.isSelected()));
			} catch (Exception ex) {
				CrashDetectorLogger.logException(ex);
			}
			actualizarVisibilidadEditor();
		});

		return panel;
	}

	private JPanel crearPanelConsultaAvanzada() {
		JPanel panel = new JPanel(new BorderLayout(4, 4));

		JPanel filaOperacion = new JPanel(new BorderLayout(6, 0));
		etiquetaOperacion = new JLabel(MonitorDePID.idioma.neoforgeWaifuNombreOperacion());
		campoOperacion = new JTextField();
		filaOperacion.add(etiquetaOperacion, BorderLayout.WEST);
		filaOperacion.add(campoOperacion, BorderLayout.CENTER);

		etiquetaConsulta = new JLabel(MonitorDePID.idioma.neoforgeWaifuConsultaGraphql());
		areaConsulta = new JTextArea(12, 50);
		areaConsulta.setLineWrap(false);
		scrollConsulta = new JScrollPane(areaConsulta);

		JPanel contenido = new JPanel(new BorderLayout(4, 4));
		contenido.add(etiquetaConsulta, BorderLayout.NORTH);
		contenido.add(scrollConsulta, BorderLayout.CENTER);

		panel.add(filaOperacion, BorderLayout.NORTH);
		panel.add(contenido, BorderLayout.CENTER);
		return panel;
	}

	private void cargarTiposConsulta() {
		if (idsSolucionRapida != null) {
			Map<Campo, String> inicial = new EnumMap<>(Campo.class);
			inicial.put(Campo.IDS, idsSolucionRapida);
			borradoresGuiados.put(ConsultasWaifu.ID_MODS_BY_ID, inicial);
			comboConsulta.addItem(ConsultasWaifu.ID_MODS_BY_ID);
			comboConsulta.setEnabled(false);
		} else {
			for (String id : ConsultasGuiadasWaifu.ids()) {
				comboConsulta.addItem(id);
			}
		}
		areaVariables.setText("{}");
		actualizarVisibilidadEditor();
	}

	private void cargarVersionesIndexadas() {
		new SwingWorker<List<VersionIndexadaWaifu>, Void>() {
			@Override
			protected List<VersionIndexadaWaifu> doInBackground() throws Exception {
				return WaifuAPI.obtenerVersionesIndexadas();
			}

			@Override
			protected void done() {
				if (!isDisplayable()) {
					return;
				}
				try {
					versionesIndexadas = get();
					aplicarConsultaSeleccionada();
				} catch (Exception ex) {
					Throwable causa = ex.getCause() == null ? ex : ex.getCause();
					CrashDetectorLogger.logException(causa);
					if (causa instanceof WaifuAPI.LimiteDeSolicitudes) {
						comboConsulta.setToolTipText(MonitorDePID.idioma.neoforgeWaifuLimiteDeSolicitudes());
						if (idsSolucionRapida != null) {
							avisoConsulta.setText(MonitorDePID.idioma.neoforgeWaifuLimiteDeSolicitudes());
						}
					}
				}
			}
		}.execute();
	}

	/** Reconstruye el formulario sin modificar el borrador avanzado. */
	public void aplicarConsultaSeleccionada() {
		String id = (String) comboConsulta.getSelectedItem();
		if (id == null) {
			return;
		}
		if (idGuiadoAnterior != null) {
			borradoresGuiados.put(idGuiadoAnterior, valoresGuiados());
		}
		idGuiadoAnterior = id;
		camposGuiados.clear();
		selectorVersion = null;
		panelGuiado.removeAll();
		Map<Campo, String> borrador = borradoresGuiados.get(id);
		GridBagConstraints restricciones = new GridBagConstraints();
		restricciones.insets = new Insets(3, 6, 3, 6);
		restricciones.anchor = GridBagConstraints.WEST;
		restricciones.gridy = 0;
		List<Campo> campos = ConsultasGuiadasWaifu.campos(id);
		boolean combinar = (versionesIndexadas != null || idsSolucionRapida != null)
				&& campos.contains(Campo.VERSION) && campos.contains(Campo.CARGADOR);
		for (Campo campo : campos) {
			if (combinar && campo == Campo.CARGADOR) {
				continue;
			}
			boolean obligatorio = ConsultasGuiadasWaifu.obligatorio(id, campo)
					|| (idsSolucionRapida != null && (campo == Campo.VERSION || campo == Campo.CARGADOR));
			String nombre = nombreCampo(campo);
			JComponent componente;
			if (combinar && campo == Campo.VERSION) {
				nombre += " / " + nombreCampo(Campo.CARGADOR);
				selectorVersion = new SelectorVersionWaifu(
						versionesIndexadas == null ? java.util.Collections.emptyList() : versionesIndexadas,
						obligatorio, borrador, MonitorDePID.idioma);
				selectorVersion.setEnabled(versionesIndexadas != null && !versionesIndexadas.isEmpty());
				componente = selectorVersion;
			} else {
				JTextField entrada = new JTextField(borrador == null ? "" : borrador.get(campo), 22);
				if (!obligatorio && (campo == Campo.VERSION || campo == Campo.CARGADOR)) {
					entrada.setToolTipText(textoGuiado("En blanco: sin filtro", "Leave blank for no filter"));
				}
				if (campo == Campo.IDS) {
					entrada.setToolTipText(MonitorDePID.idioma.neoforgeWaifuAyudaIds());
				}
				entrada.addActionListener(e -> {
					if (botonEjecutar.isEnabled()) {
						ejecutarConsulta();
					}
				});
				camposGuiados.put(campo, entrada);
				componente = entrada;
			}
			JLabel etiqueta = new JLabel(nombre + (obligatorio ? " *" : ""));
			etiqueta.setLabelFor(componente);
			restricciones.gridx = 0;
			restricciones.weightx = 0;
			restricciones.fill = GridBagConstraints.NONE;
			panelGuiado.add(etiqueta, restricciones);
			restricciones.gridx = 1;
			restricciones.weightx = 1;
			restricciones.fill = GridBagConstraints.HORIZONTAL;
			panelGuiado.add(componente, restricciones);
			restricciones.gridy++;
		}
		if (fondoFormulario != null) {
			aplicarColoresFormulario(panelGuiado);
		}
		panelGuiado.revalidate();
		panelGuiado.repaint();
	}

	/** Aplica la paleta al formulario, sin cambiar las vistas de resultados. */
	protected final void estilizarFormulario(Color fondo, Color entrada, Color texto) {
		fondoFormulario = fondo;
		fondoEntrada = entrada;
		textoFormulario = texto;
		if (panelSuperiorConsultas != null) {
			aplicarColoresFormulario(panelSuperiorConsultas);
			divisor.setBackground(fondo);
		}
		if (avisoConsulta != null) {
			avisoConsulta.setForeground(CrashDetectorGUI.colorConContraste(entrada, texto));
		}
	}

	private void aplicarColoresFormulario(Component componente) {
		if (componente instanceof JComboBox<?>) {
			CrashDetectorGUI.estilizarComboBoxTematico((JComboBox<?>) componente, fondoEntrada, textoFormulario);
			return;
		}
		if (componente instanceof javax.swing.text.JTextComponent) {
			javax.swing.text.JTextComponent entrada = (javax.swing.text.JTextComponent) componente;
			entrada.setBackground(fondoEntrada);
			Color texto = CrashDetectorGUI.colorConContraste(fondoEntrada, textoFormulario);
			entrada.setForeground(texto);
			entrada.setCaretColor(texto);
			entrada.setSelectedTextColor(CrashDetectorGUI.colorConContraste(entrada.getSelectionColor(), texto));
			return;
		}
		if (componente instanceof JPanel || componente instanceof JScrollPane
				|| componente instanceof javax.swing.JViewport || componente instanceof JCheckBox
				|| componente instanceof JLabel) {
			componente.setBackground(fondoFormulario);
			componente.setForeground(CrashDetectorGUI.colorConContraste(fondoFormulario, textoFormulario));
		}
		if (componente instanceof Container && !(componente instanceof javax.swing.JScrollBar)) {
			for (Component interior : ((Container) componente).getComponents()) {
				aplicarColoresFormulario(interior);
			}
		}
	}

	private Map<Campo, String> valoresGuiados() {
		Map<Campo, String> valores = new EnumMap<>(Campo.class);
		camposGuiados.forEach((campo, entrada) -> valores.put(campo, entrada.getText()));
		if (selectorVersion != null) {
			selectorVersion.aplicar(valores);
		}
		return valores;
	}

	private void cargarPlantillaAvanzada() {
		ConsultasWaifu.ConsultaPredefinida consulta = ConsultasWaifu.obtener((String) comboAvanzado.getSelectedItem());
		if (consulta != null && !ConsultasWaifu.ID_RAW.equals(consulta.id)) {
			campoOperacion.setText(consulta.nombreOperacion);
			areaConsulta.setText(consulta.graphql);
			areaVariables.setText(consulta.variablesEjemplo);
			areaConsulta.setCaretPosition(0);
			areaVariables.setCaretPosition(0);
		}
	}

	private static String textoGuiado(String espanol, String ingles) {
		return "en".equals(MonitorDePID.idioma.codigo()) ? ingles : espanol;
	}

	private static String nombreCampo(Campo campo) {
		switch (campo) {
		case CARGADOR: return textoGuiado("Cargador", "Loader");
		case VERSION: return textoGuiado("Versión de Minecraft", "Minecraft version");
		case MOD: return textoGuiado("Nombre del mod", "Mod name");
		case IDS: return "IDs";
		case ID: return "ID";
		case CLASE: return textoGuiado("Clase", "Class");
		case METODO: return textoGuiado("Método", "Method");
		case CAMPO: return textoGuiado("Campo", "Field");
		case ANOTACION: return textoGuiado("Anotación", "Annotation");
		case PAQUETE: return textoGuiado("Paquete", "Package");
		case RECETA: return textoGuiado("Receta", "Recipe");
		case TIPO: return textoGuiado("Tipo de receta", "Recipe type");
		case REGISTRO: return textoGuiado("Registro", "Registry");
		case ETIQUETA: return textoGuiado("Etiqueta", "Tag");
		case ELEMENTO: return textoGuiado("Elemento", "Entry");
		case UBICACION: return textoGuiado("Ubicación", "Location");
		case ARCHIVO: return textoGuiado("Archivo", "File");
		case ENUM: return "Enum";
		case MAPA: return textoGuiado("Mapa de datos", "Data map");
		default: return campo.clave;
		}
	}

	private void actualizarVisibilidadEditor() {
		boolean avanzado = checkEditorAvanzado.isSelected();
		comboConsulta.setVisible(!avanzado);
		comboAvanzado.setVisible(avanzado);
		etiquetaTipoConsulta.setLabelFor(avanzado ? comboAvanzado : comboConsulta);
		((CardLayout) panelModos.getLayout()).show(panelModos, avanzado ? "avanzada" : "guiada");
		panelControles.revalidate();
	}

	/**
	 * Ejecuta la consulta en segundo plano para no bloquear Swing.
	 */
	public void ejecutarConsulta() {
		if (!botonEjecutar.isEnabled()) {
			return;
		}
		mostrarSoloJson();
		avisoConsulta.setVisible(false);
		final String idConsulta = (String) (checkEditorAvanzado.isSelected()
				? comboAvanzado.getSelectedItem() : comboConsulta.getSelectedItem());
		final String consulta;
		final String operacion;
		final String variables;
		final ConsultasGuiadasWaifu.Solicitud solicitud;
		if (checkEditorAvanzado.isSelected()) {
			consulta = areaConsulta.getText();
			operacion = campoOperacion.getText();
			variables = areaVariables.getText();
			solicitud = null;
		} else {
			try {
				Map<Campo, String> valores = valoresGuiados();
				if (idsSolucionRapida != null && (valores.getOrDefault(Campo.VERSION, "").trim().isEmpty()
						|| valores.getOrDefault(Campo.CARGADOR, "").trim().isEmpty())) {
					mostrarAvisoConsulta(MonitorDePID.idioma.neoforgeWaifuElegirVersion());
					JComponent entrada = selectorVersion != null ? selectorVersion : camposGuiados.get(
							valores.getOrDefault(Campo.VERSION, "").trim().isEmpty() ? Campo.VERSION : Campo.CARGADOR);
					if (entrada != null) {
						entrada.requestFocusInWindow();
					}
					return;
				}
				solicitud = ConsultasGuiadasWaifu.preparar(idConsulta, valores);
				consulta = solicitud.graphql;
				operacion = solicitud.operacion;
				variables = solicitud.variablesJson;
			} catch (ConsultasGuiadasWaifu.CampoInvalido ex) {
				String nombre = entradaEsSelector(ex.campo)
						? MonitorDePID.idioma.neoforgeWaifuElegirVersion() : nombreCampo(ex.campo);
				mostrarAvisoConsulta(textoGuiado("Revisa el campo: ", "Check this field: ") + nombre);
				if (ex.campo == Campo.IDS) {
					areaResultados.setText(MonitorDePID.idioma.neoforgeWaifuAyudaIds());
					areaResultados.setCaretPosition(0);
				}
				JComponent entrada = camposGuiados.get(ex.campo);
				if (entrada == null && entradaEsSelector(ex.campo)) {
					entrada = selectorVersion;
				}
				if (entrada != null) {
					entrada.requestFocusInWindow();
				}
				return;
			}
		}

		if (!WaifuAPI.esConsultaGraphQLSoloLectura(consulta)) {
			mostrarAvisoConsulta(MonitorDePID.idioma.neoforgeWaifuSoloLectura());
			return;
		}

		areaResultados.setText(MonitorDePID.idioma.cargando());
		areaResultados.setCaretPosition(0);
		actualizarConsultaEnCurso(true);

		SwingWorker<ResultadosVisualesWaifu, Void> trabajador = new SwingWorker<ResultadosVisualesWaifu, Void>() {
			@Override
			protected ResultadosVisualesWaifu doInBackground() throws Exception {
				return ResultadosVisualesWaifu.leer(idConsulta,
						solicitud != null ? solicitud.ejecutar() : WaifuAPI.ejecutarConsultaGraphQL(consulta, operacion, variables));
			}

			@Override
			protected void done() {
				try {
					ResultadosVisualesWaifu resultado = get();
					areaResultados.setText(resultado.json);
					if (resultado.filas != null) {
						mostrarResultadoVisual(resultado);
					}
					if (WaifuAPI.respuestaConTiempoAgotado(resultado.json)) {
						avisoConsulta.setText(MonitorDePID.idioma.neoforgeWaifuTiempoAgotado());
						avisoConsulta.setVisible(true);
					}
					areaResultados.setCaretPosition(0);
				} catch (Exception ex) {
					Throwable causa = ex.getCause() == null ? ex : ex.getCause();
					areaResultados.setText(MonitorDePID.idioma.error() + ": " + String.valueOf(causa.getMessage()));
					CrashDetectorLogger.logException(causa);
				} finally {
					actualizarConsultaEnCurso(false);
				}
			}
		};

		trabajador.execute();
	}

	private boolean entradaEsSelector(Campo campo) {
		return selectorVersion != null && (campo == Campo.VERSION || campo == Campo.CARGADOR);
	}

	private void mostrarAvisoConsulta(String aviso) {
		avisoConsulta.setText(aviso);
		avisoConsulta.setVisible(true);
		areaResultados.setText(aviso);
		areaResultados.setCaretPosition(0);
	}

	private void actualizarConsultaEnCurso(boolean enCurso) {
		if (enCurso) {
			overlayCarga.recargarContenido();
		}
		overlayCarga.setVisible(enCurso);
		botonCopiar.setEnabled(!enCurso);
		botonEjecutar.setEnabled(!enCurso);
	}

	private void mostrarSoloJson() {
		quitarEnlacesProyectos();
		while (pestanasResultados.getTabCount() > 1) {
			pestanasResultados.removeTabAt(0);
		}
		areaResultados.setText("");
	}

	private final ProyectosVisualesWaifu proyectosVisuales = new ProyectosVisualesWaifu();
	private MouseAdapter ratonProyectos;

	private void quitarEnlacesProyectos() {
		if (ratonProyectos != null) {
			tablaResultados.removeMouseListener(ratonProyectos);
			ratonProyectos = null;
		}
	}

	private void instalarEnlacesProyectos(int columnaMod, int columnaDescargas) {
		tablaResultados.getColumnModel().getColumn(columnaMod).setCellRenderer(new DefaultTableCellRenderer() {
			@Override
			public java.awt.Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
					boolean foco, int fila, int columna) {
				super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);
				Object celda = tabla.getModel().getValueAt(tabla.convertRowIndexToModel(fila), columnaDescargas);
				setIcon(celda instanceof DescargasVisualesWaifu ? ((DescargasVisualesWaifu) celda)
						.iconoMod(proyectosVisuales, tabla::repaint) : null);
				return this;
			}
		});
		javax.swing.table.TableColumn descargas = tablaResultados.getColumnModel().getColumn(columnaDescargas);
		descargas.setCellRenderer(new DescargasVisualesWaifu.Renderizador(proyectosVisuales));
		descargas.setMinWidth(DescargasVisualesWaifu.ANCHO);
		descargas.setMaxWidth(DescargasVisualesWaifu.ANCHO);
		descargas.setPreferredWidth(DescargasVisualesWaifu.ANCHO);
		tablaResultados.setRowHeight(Math.max(tablaResultados.getRowHeight(), 24));
		ratonProyectos = new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				if (!javax.swing.SwingUtilities.isLeftMouseButton(evento) || evento.getClickCount() != 1) {
					return;
				}
				int fila = tablaResultados.rowAtPoint(evento.getPoint());
				int vista = tablaResultados.columnAtPoint(evento.getPoint());
				if (fila < 0 || vista < 0 || tablaResultados.convertColumnIndexToModel(vista) != columnaDescargas) {
					return;
				}
				Object celda = tablaResultados.getValueAt(fila, vista);
				if (celda instanceof DescargasVisualesWaifu) {
					int x = evento.getX() - tablaResultados.getCellRect(fila, vista, false).x;
					ProyectosVisualesWaifu.abrir(((DescargasVisualesWaifu) celda).enlaceEn(proyectosVisuales, x));
				}
			}
		};
		tablaResultados.addMouseListener(ratonProyectos);
	}

	private void mostrarResultadoVisual(ResultadosVisualesWaifu resultado) {
		Object[] columnas = { nombreCampo(Campo.VERSION), nombreCampo(Campo.CARGADOR), nombreCampo(Campo.CLASE),
				nombreCampo(Campo.MOD), "IDs", "DL" };
		boolean detallesMods = resultado.tablaMods && resultado.filas.stream().anyMatch(fila -> fila.length > 2);
		if (resultado.tablaMods) {
			columnas = detallesMods ? new Object[] { nombreCampo(Campo.VERSION), nombreCampo(Campo.CARGADOR),
					nombreCampo(Campo.MOD), textoGuiado("Versión del mod", "Mod version"),
					textoGuiado("Autores", "Authors"), textoGuiado("Licencia", "Licence"), "IDs", "DL", textoGuiado("ID interno", "Internal ID"), "Maven" }
					: new Object[] { nombreCampo(Campo.VERSION), nombreCampo(Campo.CARGADOR) };
		}
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		int columnaDescargas = detallesMods ? 7 : 5;
		for (String[] fila : resultado.filas) {
			modelo.addRow(DescargasVisualesWaifu.combinar(fila, columnaDescargas, detallesMods ? 2 : 3));
		}
		quitarEnlacesProyectos();
		tablaResultados.setModel(modelo);
		if (detallesMods || !resultado.tablaMods) {
			instalarEnlacesProyectos(detallesMods ? 2 : 3, columnaDescargas);
		}
		tablaResultados.setAutoResizeMode(detallesMods ? javax.swing.JTable.AUTO_RESIZE_OFF : javax.swing.JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
		if (detallesMods) {
			tablaResultados.getColumnModel().getColumn(2).setPreferredWidth(200);
			tablaResultados.getColumnModel().getColumn(4).setPreferredWidth(160);
			for (int indice : new int[] {0, 3, 5, 6, 8, 9}) {
				tablaResultados.getColumnModel().getColumn(indice).setPreferredWidth(120);
			}
		}
		JPanel panel = new JPanel(new BorderLayout());
		panel.add(scrollVisual, BorderLayout.CENTER);
		if (resultado.filas.isEmpty() || resultado.parcial || resultado.hayMas) {
			String estado = resultado.parcial
					? textoGuiado("Respuesta parcial; consulta los detalles en JSON.", "Partial response; see JSON for details.")
					: resultado.hayMas
							? textoGuiado("Hay más resultados en WAIFU.", "More results are available on WAIFU.")
							: textoGuiado("No se encontraron coincidencias.", "No matches found.");
			panel.add(new JLabel(estado), BorderLayout.NORTH);
		}
		pestanasResultados.insertTab(MonitorDePID.idioma.resultadosDeBusqueda(), null, panel, null, 0);
		pestanasResultados.setSelectedIndex(0);
	}

	public void copiarResultados() {
		try {
			StringSelection seleccion = new StringSelection(areaResultados.getText());
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion, null);
		} catch (Exception ex) {
			CrashDetectorLogger.logException(ex);
		}
	}

	/**
	 * La variante puede añadir una nota de mascota junto a los botones.
	 */
	protected JComponent crearNotaMascota() {
		return null;
	}

	/**
	 * La implementación decorada aplica ConfigColor y demás apariencia.
	 */
	protected abstract void aplicarApariencia();

	@Override
	public void recargarApariencia() {
		aplicarApariencia();
		repaint();
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> elementos = new ArrayList<ElementoConfig>();
		elementos.add(mostrarEditorAvanzado);
		return elementos;
	}
}
