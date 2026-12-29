package com.asbestosstar.crashdetector.gui.tipos.configmods;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.config.ConfigBoolean;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;

public class ConfigsModsGUIYunenoms extends ConfigsModsGUI {

	private static final long serialVersionUID = 1L;

	public static final String ID = "yunenoms_config_editor";
	public static File imagen = Statics.carpeta.resolve("imagenes/yunenoms.png").toFile();

	private JTable tablaArchivos;
	private JTable tablaValores;
	private EditorPorFormato editorPorFormato;

	private DefaultTableModel modeloArchivos;
	private boolean actualizandoArchivos;
	private DefaultTableModel modeloValores;

	private JTextField campoBuscar;
	private JComboBox<String> comboTipo;

	private JButton botonAbrir;
	private EjemplosConfigMods ejemploActual;
	private JButton botonGuardar;
	private JButton botonRecargar;
	private JButton botonCerrar;


	private final ConfigBoolean mostrarEjemplos = ConfigBoolean.de("editor_configs_mods.mostrar_ejemplos", false);
	private ConfigColor colorFondo = ConfigColor.de("tema.yunenoms_config.fondo", new Color(205, 238, 246));
	private ConfigColor colorPanel = ConfigColor.de("tema.yunenoms_config.panel", new Color(232, 248, 252));
	private ConfigColor colorTexto = ConfigColor.de("tema.yunenoms_config.texto", new Color(26, 41, 62));
	private ConfigColor colorBoton = ConfigColor.de("tema.yunenoms_config.boton", new Color(70, 180, 205));
	private ConfigColor colorTabla = ConfigColor.de("tema.yunenoms_config.tabla", new Color(244, 253, 255));
	private ConfigColor colorBorde = ConfigColor.de("tema.yunenoms_config.borde", new Color(116, 200, 219));
	private ConfigColor colorAcento = ConfigColor.de("tema.yunenoms_config.acento", new Color(235, 87, 125));

	@Override
	public String id() {
		return ID;
	}

	@Override
	public void init() {
		setTitle(MonitorDePID.idioma.editorConfigsMods());
		setSize(1120, 720);
		setModal(true);
		setLayout(new BorderLayout(8, 8));
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		buscarConfigsEditables();

		add(crearPanelIzquierdo(), BorderLayout.WEST);
		add(crearPanelDerecho(), BorderLayout.CENTER);
		add(crearPanelBotones(), BorderLayout.SOUTH);

		recargarTablaArchivos(null, null);
		recargarApariencia();

		setLocationRelativeTo(null);
		setVisible(true);
	}

	private java.awt.Image cargarImagen() {
		if (imagen != null && imagen.isFile()) {
			ImageIcon icono = new ImageIcon(imagen.getAbsolutePath());
			if (icono.getIconWidth() > 0) {
				return icono.getImage();
			}
		}
		java.net.URL recurso = getClass().getResource("/imagenes/yunenoms.png");
		return recurso == null ? null : new ImageIcon(recurso).getImage();
	}

	private JPanel crearPanelIzquierdo() {
		JPanel panel = new JPanel(new BorderLayout(6, 6));
		panel.setPreferredSize(new Dimension(310, 0));
		panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));


		modeloArchivos = new DefaultTableModel(
				new Object[] { MonitorDePID.idioma.rutaConfig(), MonitorDePID.idioma.tipoConfig() }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};

		tablaArchivos = new JTable(modeloArchivos);
		tablaArchivos.setRowHeight(24);
		tablaArchivos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tablaArchivos.getSelectionModel().addListSelectionListener(e -> {
			if (!actualizandoArchivos && !e.getValueIsAdjusting()) {
				seleccionarArchivoDesdeTabla();
			}
		});


		panel.add(new JScrollPane(tablaArchivos), BorderLayout.CENTER);
		return panel;
	}

	private JPanel crearPanelDerecho() {
		JPanel panel = new JPanel(new BorderLayout(6, 6));
		panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

		JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));

		campoBuscar = new JTextField(28);
		campoBuscar.getDocument().addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e) {
				recargarTablaValores();
			}

			public void removeUpdate(DocumentEvent e) {
				recargarTablaValores();
			}

			public void changedUpdate(DocumentEvent e) {
				recargarTablaValores();
			}
		});

		TipoValor[] tipos = TipoValor.values();
		String[] etiquetas = new String[tipos.length + 1];
		etiquetas[0] = MonitorDePID.idioma.todosTiposConfig();
		for (int i = 0; i < tipos.length; i++) {
			etiquetas[i + 1] = etiquetaTipo(tipos[i], MonitorDePID.idioma);
		}
		comboTipo = new JComboBox<>(etiquetas);
		comboTipo.addActionListener(e -> recargarTablaValores());

		filtros.add(new JLabel(MonitorDePID.idioma.buscarConfig()));
		filtros.add(campoBuscar);
		filtros.add(new JLabel(MonitorDePID.idioma.tipoConfig()));
		filtros.add(comboTipo);

		modeloValores = new DefaultTableModel(new Object[] { MonitorDePID.idioma.claveConfig(),
				MonitorDePID.idioma.tipoConfig(), MonitorDePID.idioma.valorConfig() }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int r, int c) {
				return c == 2 && getValueAt(r, c) instanceof EntradaConfig
						&& !((EntradaConfig) getValueAt(r, c)).soloLectura;
			}
		};

		tablaValores = new JTable(modeloValores);
		tablaValores.setRowHeight(32);
		tablaValores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tablaValores.getColumnModel().getColumn(2).setCellEditor(new EditorValorConfig());

		panel.add(filtros, BorderLayout.NORTH);
		editorPorFormato = new EditorPorFormato(tablaValores, this::recargarTablaValores,
				cargarImagen());
		editorPorFormato.alEditarLista(this::editarElementoDeLista);
		editorPorFormato.alCrearSubnodo(this::pedirSubnodo);
		panel.add(editorPorFormato, BorderLayout.CENTER);

		return panel;
	}

	private void pedirSubnodo(GrupoConfig padre) {
		JTextField nombre = new JTextField(24);
		JComboBox<String> tipo = new JComboBox<>(new String[] { "{ }", MonitorDePID.idioma.lista() + " [ ]" });
		Object[] campos = { MonitorDePID.idioma.claveConfig(), nombre, MonitorDePID.idioma.tipoConfig(), tipo };
		while (JOptionPane.showConfirmDialog(this, campos, MonitorDePID.idioma.nuevo(),
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
			String clave = nombre.getText();
			if (!claveDisponible(padre.nodoObjeto, clave)) {
				JOptionPane.showMessageDialog(this, MonitorDePID.idioma.claveSubnodoNoDisponible(),
						MonitorDePID.idioma.error(), JOptionPane.WARNING_MESSAGE);
				continue;
			}
			try {
				GrupoConfig hijo = crearSubnodo(padre, clave, tipo.getSelectedIndex() == 1);
				actualizarVistaDelEditor();
				editorPorFormato.abrirGrupo(hijo);
			} catch (RuntimeException fallo) {
				JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorGuardandoConfig(),
						MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
			}
			return;
		}
	}

	private void editarElementoDeLista(GrupoConfig grupo, int indice) {
		try {
			Object valor = null;
			if (indice < 0) {
				EntradaConfig modelo = grupo.nodoLista instanceof com.asbestosstar.crashdetector.config.nbt.Nbt.Nodo
						&& !grupo.hijos.isEmpty() ? (EntradaConfig) grupo.hijos.get(0) : null;
				valor = pedirElementoNuevo(modelo);
				if (valor == null) return;
			} else {
				JLabel mensaje = new JLabel(MonitorDePID.idioma.eliminarSeleccionado() + " — "
						+ grupo.ruta + " [" + indice + "]");
				mensaje.putClientProperty("html.disable", Boolean.TRUE);
				if (JOptionPane.showConfirmDialog(this, mensaje, MonitorDePID.idioma.confirmar(),
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.OK_OPTION) return;
			}
			GrupoConfig actualizado = editarLista(grupo, indice, valor);
			actualizarVistaDelEditor();
			editorPorFormato.abrirGrupo(actualizado);
			int fila = indice < 0 ? actualizado.hijos.size() - 1 : Math.min(indice, actualizado.hijos.size() - 1);
			if (fila >= 0 && fila < tablaValores.getRowCount()) {
				tablaValores.setRowSelectionInterval(fila, fila);
				tablaValores.scrollRectToVisible(tablaValores.getCellRect(fila, 0, true));
			}
		} catch (RuntimeException fallo) {
			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorGuardandoConfig(),
					MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
		}
	}

	private Object pedirElementoNuevo(EntradaConfig modelo) {
		TipoValor[] tipos = modelo == null ? TipoValor.values() : new TipoValor[] { modelo.tipo };
		String[] etiquetas = new String[tipos.length];
		for (int i = 0; i < tipos.length; i++) etiquetas[i] = etiquetaTipo(tipos[i], MonitorDePID.idioma);
		JComboBox<String> selector = new JComboBox<>(etiquetas);
		selector.setEnabled(modelo == null);
		if (modelo == null) selector.setSelectedIndex(TipoValor.TEXTO.ordinal());
		CrashDetectorGUI.estilizarComboBoxTematico(selector, colorTabla.obtener(), colorTexto.obtener());
		JTextField campo = new JTextField(20);
		javax.swing.JCheckBox booleano = new javax.swing.JCheckBox();
		java.awt.CardLayout tarjetas = new java.awt.CardLayout();
		JPanel control = new JPanel(tarjetas);
		control.add(campo, "texto");
		control.add(booleano, "booleano");
		Runnable cambiarControl = () -> tarjetas.show(control,
				tipos[selector.getSelectedIndex()] == TipoValor.BOOLEANO ? "booleano" : "texto");
		selector.addActionListener(e -> cambiarControl.run());
		cambiarControl.run();
		JLabel tipo = new JLabel(MonitorDePID.idioma.tipoConfig());
		tipo.setLabelFor(selector);
		JLabel valor = new JLabel(MonitorDePID.idioma.valorConfig());
		valor.setLabelFor(campo);
		booleano.getAccessibleContext().setAccessibleName(valor.getText());
		Object[] campos = { tipo, selector, valor, control };
		while (JOptionPane.showConfirmDialog(this, campos, MonitorDePID.idioma.nuevo(),
				JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
			try {
				TipoValor elegido = tipos[selector.getSelectedIndex()];
				return convertirElementoNuevo(elegido, modelo == null ? null : modelo.anchoNumerico,
						elegido == TipoValor.BOOLEANO ? Boolean.toString(booleano.isSelected()) : campo.getText());
			} catch (IllegalArgumentException fallo) {
				JOptionPane.showMessageDialog(this, tipo.getText() + ": " + selector.getSelectedItem(),
						MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
			}
		}
		return null;
	}

	private JPanel crearPanelBotones() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));

		botonAbrir = new JButton(MonitorDePID.idioma.abrirConfig());
		botonGuardar = new JButton(MonitorDePID.idioma.guardarConfig());
		botonRecargar = new JButton(MonitorDePID.idioma.recargarConfig());
		botonCerrar = new JButton(MonitorDePID.idioma.cancelar());

		botonAbrir.addActionListener(e -> seleccionarArchivoDesdeTabla());
		botonGuardar.addActionListener(e -> guardar());
		botonRecargar.addActionListener(e -> recargarTodo());
		botonCerrar.addActionListener(e -> dispose());

		panel.add(botonAbrir);
		panel.add(botonGuardar);
		panel.add(botonRecargar);
		panel.add(botonCerrar);

		return panel;
	}

	private void mostrarEjemplo(EjemplosConfigMods ejemplo) {
		try {
			if (tablaValores.isEditing()) {
				tablaValores.getCellEditor().cancelCellEditing();
			}
			cargarEjemplo(ejemplo);
			ejemploActual = ejemplo;
			campoBuscar.setText("");
			comboTipo.setSelectedIndex(0);
			actualizarVistaDelEditor();
		} catch (Exception ex) {
			limpiarEditor();
			actualizarVistaDelEditor();
			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorCargandoConfig() + ": " + ex.getMessage(),
					MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
		}
	}

	private void recargarTodo() {
		try {
			File seleccionado = archivoActual;
			buscarConfigsEditables();
			recargarTablaArchivos(seleccionado, ejemploActual);

		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorCargandoConfig() + ": " + ex.getMessage(),
					MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
		}
	}

	private void seleccionarArchivoDesdeTabla() {
		int fila = tablaArchivos.getSelectedRow();
		if (fila < 0) {
			return;
		}
		fila = tablaArchivos.convertRowIndexToModel(fila);
		if (fila >= archivosConfigs.size()) {
			mostrarEjemplo(EjemplosConfigMods.values()[fila - archivosConfigs.size()]);
			return;
		}

		try {
			File archivo = archivosConfigs.get(fila);
			cargarEnEditor(archivo);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorCargandoConfig() + ": " + ex.getMessage(),
					MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
		}
	}

	private void guardar() {
		try {
			if (!confirmarCelda()) {
				return;
			}

			guardarArchivoActual();

			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.configGuardada(), MonitorDePID.idioma.informacion(),
					JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, MonitorDePID.idioma.errorGuardandoConfig() + ": " + ex.getMessage(),
					MonitorDePID.idioma.error(), JOptionPane.ERROR_MESSAGE);
		}
	}

	private void recargarTablaArchivos(File seleccionado, EjemplosConfigMods ejemploSeleccionado) {
		actualizandoArchivos = true;
		try {
			modeloArchivos.setRowCount(0);
			for (File archivo : archivosConfigs) {
				modeloArchivos.addRow(new Object[] { archivo.getPath(), extension(archivo) });
			}
			boolean incluirEjemplos = mostrarEjemplos.obtener();
			if (incluirEjemplos) {
				for (EjemplosConfigMods ejemplo : EjemplosConfigMods.values()) {
					modeloArchivos.addRow(new Object[] { MonitorDePID.idioma.ejemplosConfig() + ": " + ejemplo,
							ejemplo.extension });
				}
			}
			if (modeloArchivos.getRowCount() > 0) {
				int fila = incluirEjemplos && ejemploSeleccionado != null
						? archivosConfigs.size() + ejemploSeleccionado.ordinal()
						: Math.max(0, archivosConfigs.indexOf(seleccionado));
				int filaVisible = tablaArchivos.convertRowIndexToView(fila);
				tablaArchivos.setRowSelectionInterval(filaVisible, filaVisible);
				tablaArchivos.scrollRectToVisible(tablaArchivos.getCellRect(filaVisible, 0, true));
			}
		} finally {
			actualizandoArchivos = false;
		}
		if (modeloArchivos.getRowCount() == 0) {
			limpiarEditor();
			editorPorFormato.mostrar(null, grupos);
			recargarTablaValores();
		} else {
			seleccionarArchivoDesdeTabla();
		}
	}

	private void limpiarEditor() {
		if (tablaValores.isEditing()) {
			tablaValores.getCellEditor().cancelCellEditing();
		}
		ejemploActual = null;
		archivoActual = null;
		nodoActual = null;
		extensionActual = null;
		entradas.clear();
		grupos.clear();
		filasRaiz.clear();
		botonGuardar.setEnabled(false);
	}

	private boolean confirmarCelda() {
		return tablaValores == null || !tablaValores.isEditing() || tablaValores.getCellEditor().stopCellEditing();
	}

	static String etiquetaTipo(TipoValor tipo, Idioma idioma) {
		switch (tipo) {
		case BOOLEANO:
			return idioma.tipoBooleanoConfig();
		case ENTERO:
			return idioma.tipoEnteroConfig();
		case LARGO:
			return idioma.tipoEnteroLargoConfig();
		case DECIMAL:
			return idioma.tipoDecimalConfig();
		case TEXTO:
			return idioma.tipoTextoConfig();
		default:
			throw new IllegalArgumentException(tipo.name());
		}
	}

	private void recargarTablaValores() {
		if (modeloValores == null || !confirmarCelda()) {
			return;
		}

		modeloValores.setRowCount(0);

		String buscar = campoBuscar == null ? "" : campoBuscar.getText().trim().toLowerCase(java.util.Locale.ROOT);
		int seleccionTipo = comboTipo == null ? 0 : comboTipo.getSelectedIndex();
		TipoValor tipo = seleccionTipo <= 0 ? null : TipoValor.values()[seleccionTipo - 1];
		boolean filtrar = !buscar.isEmpty() || tipo != null;
		editorPorFormato.establecerFiltroActivo(filtrar);
		Iterable<? extends FilaConfig> filas = filtrar ? entradas : editorPorFormato.filasVisibles(filasRaiz);

		for (FilaConfig fila : filas) {
			if (fila instanceof GrupoConfig) {
				GrupoConfig grupo = (GrupoConfig) fila;
				modeloValores.addRow(new Object[] { editorPorFormato.etiquetaVisible(grupo),
						grupo.lista ? "[ ]" : "", grupo });
				continue;
			}
			EntradaConfig entrada = (EntradaConfig) fila;
			if ((tipo == null || entrada.tipo == tipo) && entrada.ruta.toLowerCase(java.util.Locale.ROOT).contains(buscar)) {
				modeloValores.addRow(new Object[] { filtrar ? entrada.ruta : editorPorFormato.rutaVisible(entrada),
						etiquetaTipo(entrada.tipo, MonitorDePID.idioma), entrada });
			}
		}
	}

	private void cargarEnEditor(File archivo) throws Exception {
		if (tablaValores.isEditing()) {
			tablaValores.getCellEditor().cancelCellEditing();
		}
		try {
			cargarArchivo(archivo);
			ejemploActual = null;
		} catch (Exception fallo) {
			limpiarEditor();
			throw fallo;
		} finally {
			actualizarVistaDelEditor();
		}
	}

	private void actualizarVistaDelEditor() {
		botonGuardar.setEnabled(archivoActual != null);
		editorPorFormato.mostrar(extensionActual, grupos);
		recargarTablaValores();
		recargarApariencia();
	}

	@Override
	public void recargarApariencia() {
		Color fondo = colorFondo.obtener();
		Color panel = colorPanel.obtener();
		Color texto = colorTexto.obtener();
		Color boton = colorBoton.obtener();
		Color tabla = colorTabla.obtener();
		Color borde = colorBorde.obtener();
		Color acento = colorAcento.obtener();

		getContentPane().setBackground(fondo);
		pintar(getContentPane(), fondo, texto);

		estilizarTabla(tablaArchivos, tabla, texto, borde, acento);
		estilizarTabla(tablaValores, tabla, texto, borde, acento);
		if (tablaValores != null && tablaValores.getParent() instanceof javax.swing.JViewport) {
			tablaValores.getParent().setBackground(tablaValores.getBackground());
			tablaValores.setOpaque(false);
		}

		estilizarBoton(botonAbrir, boton, Color.WHITE, borde);
		estilizarBoton(botonGuardar, boton, Color.WHITE, borde);
		estilizarBoton(botonRecargar, boton, Color.WHITE, borde);
		estilizarBoton(botonCerrar, boton, Color.WHITE, borde);

		if (campoBuscar != null) {
			campoBuscar.setBackground(tabla);
			campoBuscar.setForeground(texto);
			campoBuscar.setCaretColor(texto);
			campoBuscar.setBorder(BorderFactory.createLineBorder(borde, 1));
		}

		if (comboTipo != null) {
			CrashDetectorGUI.estilizarComboBoxTematico(comboTipo, tabla, texto);
		}

		revalidate();
		repaint();
	}

	private void pintar(java.awt.Container c, Color fondo, Color texto) {
		c.setBackground(fondo);

		for (java.awt.Component comp : c.getComponents()) {
			comp.setForeground(texto);

			if (comp instanceof JPanel) {
				comp.setBackground(fondo);
			}

			if (comp instanceof JLabel) {
				comp.setForeground(texto);
			}

			if (comp instanceof java.awt.Container) {
				pintar((java.awt.Container) comp, fondo, texto);
			}
		}
	}

	private void estilizarTabla(JTable t, Color fondo, Color texto, Color borde, Color seleccion) {
		if (t == null) {
			return;
		}

		CrashDetectorGUI.estilizarTabla(t, fondo, texto, seleccion, Color.WHITE);
		t.setGridColor(borde);
		t.setFont(new Font(CrashDetectorGUI.esMac() ? "SansSerif" : "Segoe UI", Font.PLAIN, 12));
		CrashDetectorGUI.estilizarEncabezadoTabla(t.getTableHeader(), colorPanel.obtener(), texto);
		t.getTableHeader().setFont(new Font(CrashDetectorGUI.esMac() ? "SansSerif" : "Segoe UI", Font.BOLD, 12));
	}

	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> ret = new ArrayList<ElementoConfig>();

		colorFondo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondo());
		colorPanel.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondo());
		colorTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorTexto());
		colorBoton.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBoton());
		colorTabla.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBordeListas());
		colorBorde.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBorde());
		// colorAcento.establecerNombreParaMostrar(() ->
		// MonitorDePID.idioma.colorAcento());

		mostrarEjemplos.establecerNombreParaMostrar(() -> MonitorDePID.idioma.mostrarEjemplosConfig());

		ret.add(mostrarEjemplos);
		ret.add(colorFondo);
		ret.add(colorPanel);
		ret.add(colorTexto);
		ret.add(colorBoton);
		ret.add(colorTabla);
		ret.add(colorBorde);
		ret.add(colorAcento);

		return ret;
	}
}

