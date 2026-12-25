package com.asbestosstar.crashdetector.gui.tipos.universalator;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.elementos.BotonDeBarraLateralDerecha;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.universalator.EscanerUniversalator;
import com.asbestosstar.crashdetector.universalator.ResultadoEscaneoUniversalator;

/**
 * GUI base inspirada en Universalator para detectar mods del lado cliente.
 */
public abstract class UniversalatorGUI extends JFrame implements BotonDeBarraLateralDerecha {

	private static final long serialVersionUID = 1L;

	public static final Map<String, Supplier<UniversalatorGUI>> GUIS = new HashMap<String, Supplier<UniversalatorGUI>>();

	protected JLabel etiquetaTitulo;
	protected JTextArea areaDescripcion;
	protected JLabel etiquetaEstado;

	protected JButton botonEscanear;
	protected JButton botonEliminar;
	protected JScrollPane desplazamientoReporte;
	protected DefaultListModel<ResultadoEscaneoUniversalator> modeloResultados;
	protected JList<ResultadoEscaneoUniversalator> listaResultados;
	protected JTextArea areaReporte;

	protected JPanel panelRaiz;
	protected JPanel panelCabecera;
	protected JPanel panelBotones;
	protected JPanel panelResultados;

	protected final EscanerUniversalator escaner = new EscanerUniversalator();
	protected List<ResultadoEscaneoUniversalator> resultados = new ArrayList<ResultadoEscaneoUniversalator>();

	private boolean inicializada;
	private boolean escaneoCompleto;
	private boolean errorEscaneo;
	private boolean moviendo;
	private JLabel etiquetaResultados;
	private JLabel etiquetaReporte;
	private JProgressBar progreso;
	private SwingWorker<List<ResultadoEscaneoUniversalator>, Void> worker;

	@Override
	public final void init() {
		if (inicializada) {
			recargarApariencia();
			setVisible(true);
			toFront();
			requestFocus();
			return;
		}

		inicializada = true;
		construirInterfaz();
		recargarApariencia();
		setVisible(true);
	}

	void construirInterfaz() {
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setMinimumSize(new Dimension(680, 440));
		setSize(880, 580);
		setLocationRelativeTo(null);

		panelRaiz = new JPanel(new BorderLayout(0, 12));
		panelRaiz.setBorder(new EmptyBorder(16, 16, 16, 16));
		setContentPane(panelRaiz);
		panelCabecera = new JPanel(new BorderLayout(0, 6));
		etiquetaTitulo = new JLabel();
		etiquetaTitulo.setFont(etiquetaTitulo.getFont().deriveFont(Font.BOLD, 24f));
		areaDescripcion = crearAreaInfo(4);
		panelCabecera.add(etiquetaTitulo, BorderLayout.NORTH);
		panelCabecera.add(areaDescripcion, BorderLayout.CENTER);
		panelRaiz.add(panelCabecera, BorderLayout.NORTH);

		modeloResultados = new DefaultListModel<>();
		listaResultados = new JList<>(modeloResultados);
		listaResultados.setEnabled(false);
		listaResultados.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		listaResultados.setCellRenderer(new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public java.awt.Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
					boolean seleccionado, boolean foco) {
				ResultadoEscaneoUniversalator resultado = (ResultadoEscaneoUniversalator) valor;
				super.getListCellRendererComponent(lista, resultado.getNombre(), indice, seleccionado, foco);
				putClientProperty("html.disable", Boolean.TRUE);
				setText(resultado.getNombre());
				setToolTipText(resultado.getArchivo() == null ? null : resultado.getArchivo().toString());
				return this;
			}
		});
		javax.swing.ToolTipManager.sharedInstance().registerComponent(listaResultados);
		listaResultados.setPrototypeCellValue(new ResultadoEscaneoUniversalator(null, "____________________"));
		areaReporte = crearAreaInfo(0);
		areaReporte.setBorder(new EmptyBorder(10, 12, 10, 12));
		desplazamientoReporte = new JScrollPane(areaReporte);
		etiquetaResultados = new JLabel();
		etiquetaResultados.setLabelFor(listaResultados);
		etiquetaReporte = new JLabel();
		etiquetaReporte.setLabelFor(areaReporte);
		JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
				crearPanelConTitulo(etiquetaResultados, new JScrollPane(listaResultados)),
				crearPanelConTitulo(etiquetaReporte, desplazamientoReporte));
		division.setResizeWeight(0.35);
		division.setDividerLocation(255);
		division.setContinuousLayout(true);
		division.setBorder(BorderFactory.createEmptyBorder());
		panelResultados = new JPanel(new BorderLayout());
		panelResultados.add(division);
		panelRaiz.add(panelResultados, BorderLayout.CENTER);

		panelBotones = new JPanel(new BorderLayout(10, 6));
		botonEscanear = new JButton();
		botonEliminar = new JButton();
		etiquetaEstado = new JLabel();
		progreso = new JProgressBar();
		progreso.setPreferredSize(new Dimension(85, 8));
		JPanel estado = new JPanel(new BorderLayout(8, 0));
		estado.add(etiquetaEstado, BorderLayout.CENTER);
		estado.add(progreso, BorderLayout.LINE_END);
		panelBotones.add(estado, BorderLayout.NORTH);
		panelBotones.add(botonEscanear, BorderLayout.LINE_START);
		panelBotones.add(botonEliminar, BorderLayout.LINE_END);
		panelRaiz.add(panelBotones, BorderLayout.SOUTH);
		botonEscanear.addActionListener(e -> iniciarEscaneo());
		botonEliminar.addActionListener(e -> confirmarMovimiento());
		listaResultados.addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				mostrarDetalle();
				actualizarAcciones();
			}
		});
		getRootPane().setDefaultButton(botonEscanear);
	}

	private JPanel crearPanelConTitulo(JLabel etiqueta, JScrollPane desplazamiento) {
		JPanel panel = new JPanel(new BorderLayout(0, 6));
		etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD));
		panel.add(etiqueta, BorderLayout.NORTH);
		panel.add(desplazamiento, BorderLayout.CENTER);
		return panel;
	}

	private JTextArea crearAreaInfo(int filas) {
		JTextArea area = new JTextArea(filas, 0);
		area.setEditable(false);
		area.setLineWrap(true);
		area.setWrapStyleWord(true);
		area.setOpaque(false);
		area.setBorder(BorderFactory.createEmptyBorder());
		return area;
	}

	protected final void actualizarTextos() {
		setTitle(MonitorDePID.idioma.universalatorTitulo());
		if (etiquetaTitulo == null) {
			return;
		}
		etiquetaTitulo.setText(getTitle());
		areaDescripcion.setText(MonitorDePID.idioma.universalatorDescripcion());
		areaDescripcion.setCaretPosition(0);
		etiquetaResultados.setText(MonitorDePID.idioma.universalatorResultadoTitulo());
		etiquetaReporte.setText(MonitorDePID.idioma.universalatorReporteTitulo());
		botonEscanear.setText(MonitorDePID.idioma.universalatorEscanear());
		botonEliminar.setText(MonitorDePID.idioma.universalatorBotonElegirEliminar());
		mostrarDetalle();
		actualizarAcciones();
	}

	private void actualizarAcciones() {
		boolean ocupado = worker != null || moviendo;
		progreso.setIndeterminate(ocupado);
		progreso.setVisible(ocupado);
		botonEscanear.setEnabled(!ocupado);
		listaResultados.setEnabled(!ocupado && !modeloResultados.isEmpty());
		botonEliminar.setEnabled(listaResultados.isEnabled() && !listaResultados.isSelectionEmpty());
		if (worker != null) {
			etiquetaEstado.setText(MonitorDePID.idioma.universalatorEstadoEscaneando());
		} else if (moviendo) {
			etiquetaEstado.setText(botonEliminar.getText());
		} else if (errorEscaneo) {
			etiquetaEstado.setText(MonitorDePID.idioma.universalatorErrorEscaneo());
		} else if (escaneoCompleto) {
			etiquetaEstado.setText(MonitorDePID.idioma.universalatorResultadoTitulo() + ": " + modeloResultados.size());
		} else {
			etiquetaEstado.setText(MonitorDePID.idioma.universalatorEstadoListo());
		}
	}

	private void iniciarEscaneo() {
		if (worker != null || moviendo) {
			return;
		}
		errorEscaneo = false;
		escaneoCompleto = false;
		worker = new SwingWorker<List<ResultadoEscaneoUniversalator>, Void>() {
			@Override
			protected List<ResultadoEscaneoUniversalator> doInBackground() throws Exception {
				return escaner.escanear();
			}

			@Override
			protected void done() {
				try {
					resultados = get();
					escaneoCompleto = true;
				} catch (Exception excepcion) {
					resultados = new ArrayList<>();
					errorEscaneo = true;
					JOptionPane.showMessageDialog(UniversalatorGUI.this,
							MonitorDePID.idioma.universalatorErrorEscaneo() + "\n" + excepcion.getMessage(),
							getTitle(), JOptionPane.ERROR_MESSAGE);
				} finally {
					worker = null;
					refrescarVista();
				}
			}
		};
		modeloResultados.clear();
		mostrarDetalle();
		actualizarAcciones();
		worker.execute();
	}

	protected void refrescarVista() {
		modeloResultados.clear();
		for (ResultadoEscaneoUniversalator resultado : resultados) {
			modeloResultados.addElement(resultado);
		}
		mostrarDetalle();
		actualizarAcciones();
	}

	private void mostrarDetalle() {
		List<ResultadoEscaneoUniversalator> seleccion = listaResultados.getSelectedValuesList();
		StringBuilder detalle = new StringBuilder();
		if (worker != null) {
			detalle.append(MonitorDePID.idioma.universalatorEstadoEscaneando());
		} else if (errorEscaneo) {
			detalle.append(MonitorDePID.idioma.universalatorErrorEscaneo());
		} else if (escaneoCompleto && modeloResultados.isEmpty()) {
			detalle.append(MonitorDePID.idioma.universalatorSinResultados());
		} else {
			detalle.append(MonitorDePID.idioma.universalatorAdvertenciaSoloCliente());
			for (ResultadoEscaneoUniversalator resultado : seleccion) {
				detalle.append("\n\n").append(resultado.getNombre()).append('\n').append(resultado.getArchivo())
						.append('\n').append(MonitorDePID.idioma.universalatorRazones()).append(": ")
						.append(traducirRazones(resultado));
			}
		}
		areaReporte.setText(detalle.toString());
		areaReporte.setCaretPosition(0);
	}

	private String traducirRazones(ResultadoEscaneoUniversalator resultado) {
		List<String> motivos = new ArrayList<String>();
		for (String codigo : resultado.getRazones()) {
			if (ResultadoEscaneoUniversalator.RAZON_ENTORNO_CLIENTE.equals(codigo)) {
				motivos.add(MonitorDePID.idioma.universalatorRazonEntornoCliente());
			} else if (ResultadoEscaneoUniversalator.RAZON_METADATOS_CLIENTE.equals(codigo)) {
				motivos.add(MonitorDePID.idioma.universalatorRazonMetadatosCliente());
			} else if (ResultadoEscaneoUniversalator.RAZON_HEURISTICA_NOMBRE.equals(codigo)) {
				motivos.add(MonitorDePID.idioma.universalatorRazonHeuristicaNombre());
			} else {
				motivos.add(codigo);
			}
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < motivos.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append(motivos.get(i));
		}
		return sb.toString();
	}

	private void confirmarMovimiento() {
		List<ResultadoEscaneoUniversalator> seleccion = listaResultados.getSelectedValuesList();
		if (seleccion.isEmpty() || worker != null || moviendo) {
			return;
		}
		Path respaldo = Statics.carpeta.resolve("universalator_eliminados");
		JTextArea resumen = crearAreaInfo(0);
		resumen.setText(MonitorDePID.idioma.universalatorConfirmarEliminar() + "\n\n" + respaldo + "\n");
		for (ResultadoEscaneoUniversalator resultado : seleccion) {
			resumen.append("\n" + resultado.getArchivo());
		}
		resumen.setCaretPosition(0);
		JScrollPane desplazamiento = new JScrollPane(resumen);
		desplazamiento.setPreferredSize(new Dimension(480, 225));
		Object[] opciones = { MonitorDePID.idioma.cancelar(), botonEliminar.getText() };
		if (JOptionPane.showOptionDialog(this, desplazamiento, getTitle(), JOptionPane.DEFAULT_OPTION,
				JOptionPane.WARNING_MESSAGE, null, opciones, opciones[0]) != 1) {
			return;
		}
		moviendo = true;
		actualizarAcciones();
		new SwingWorker<Void, Void>() {
			private final List<ResultadoEscaneoUniversalator> movidos = new ArrayList<>();

			@Override
			protected Void doInBackground() throws Exception {
				for (ResultadoEscaneoUniversalator resultado : seleccion) {
					moverARespaldo(resultado.getArchivo(), respaldo);
					movidos.add(resultado);
				}
				return null;
			}

			@Override
			protected void done() {
				String mensaje = MonitorDePID.idioma.universalatorEliminadosExito() + ": " + movidos.size();
				int tipo = JOptionPane.INFORMATION_MESSAGE;
				try {
					get();
				} catch (Exception excepcion) {
					mensaje += "\n" + MonitorDePID.idioma.universalatorErrorEliminar() + "\n" + excepcion.getMessage();
					tipo = JOptionPane.ERROR_MESSAGE;
				} finally {
					resultados.removeAll(movidos);
					moviendo = false;
					refrescarVista();
				}
				JOptionPane.showMessageDialog(UniversalatorGUI.this, mensaje, getTitle(), tipo);
			}
		}.execute();
	}

	static Path moverARespaldo(Path archivo, Path respaldo) throws java.io.IOException {
		if (!Files.isRegularFile(archivo, java.nio.file.LinkOption.NOFOLLOW_LINKS)) {
			throw new java.nio.file.NoSuchFileException(archivo.toString());
		}
		Files.createDirectories(respaldo);
		String nombre = archivo.getFileName().toString();
		for (int indice = 0; ; indice++) {
			Path destino = respaldo.resolve(indice == 0 ? nombre : indice + "_" + nombre);
			try {
				return Files.move(archivo, destino);
			} catch (java.nio.file.FileAlreadyExistsException excepcion) {
				// No sobrescribir un respaldo existente.
			}
		}
	}

	@Override
	public TipoGUI<? extends BotonDeBarraLateralDerecha> tipo() {
		return TipoGUI.UNIVERSALATOR;
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		return new ArrayList<ElementoConfig>();
	}
}
