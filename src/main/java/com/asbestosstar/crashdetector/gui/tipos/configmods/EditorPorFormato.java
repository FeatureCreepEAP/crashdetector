package com.asbestosstar.crashdetector.gui.tipos.configmods;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeSelectionModel;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.EntradaConfig;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.GrupoConfig;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.FilaConfig;

final class EditorPorFormato extends JPanel {
	private static final long serialVersionUID = 1L;

	enum Vista { OBJETOS, BLOQUES, TABLAS, SECCIONES, RUTAS, ETIQUETAS, COMPUESTOS, PROPIEDADES }

	private final JTable valores;
	private final javax.swing.table.TableCellEditor editorNormal;

	private final class EditorDeBloque extends javax.swing.AbstractCellEditor
			implements javax.swing.table.TableCellEditor {
		private static final long serialVersionUID = 1L;
		private EntradaConfig entrada;


		@Override
		public java.awt.Component getTableCellEditorComponent(JTable tabla, Object valor,
				boolean elegido, int fila, int columna) {
			entrada = (EntradaConfig) valor;
			if (!(entrada.editor instanceof javax.swing.JTextArea)) {
				return entrada.editor;
			}
			javax.swing.JTextArea area = (javax.swing.JTextArea) entrada.editor;
			area.setBackground(tabla.getBackground());
			area.setForeground(tabla.getForeground());
			area.getInputMap().put(javax.swing.KeyStroke.getKeyStroke("control ENTER"), "confirmar");
			area.getActionMap().put("confirmar", new javax.swing.AbstractAction() {
				private static final long serialVersionUID = 1L;
				@Override
				public void actionPerformed(java.awt.event.ActionEvent evento) {
					stopCellEditing();
				}
			});
			return new JScrollPane(area);
		}

		@Override
		public boolean stopCellEditing() {
			return ConfigsModsGUI.confirmarEditor(entrada.editor) && super.stopCellEditing();
		}

		@Override
		public Object getCellEditorValue() {
			return entrada;
		}
	}
	private final Runnable actualizar;
	private final JLabel formato = new JLabel();
	private JScrollPane navegador;
	private GrupoConfig seleccionado;
	private GrupoConfig listaRaiz;
	private GrupoConfig objetoRaiz;
	private java.util.function.Consumer<GrupoConfig> crearSubnodo = grupo -> { };
	private String extension;
	private boolean filtrando;
	private java.util.function.Consumer<GrupoConfig> seleccionarEnNavegador = grupo -> { };
	private final JButton abrir = new JButton();
	private final JButton agregar = new JButton();
	private final JButton quitar = new JButton();
	private java.util.function.BiConsumer<GrupoConfig, Integer> editarLista = (grupo, indice) -> { };
	private final JButton subir = new JButton("↑");
	private Vista vistaActual = Vista.PROPIEDADES;

	EditorPorFormato(JTable valores, Runnable actualizar, Image imagen) {
		super(new BorderLayout(8, 6));
		this.valores = valores;
		this.editorNormal = valores.getColumnModel().getColumn(2).getCellEditor();
		this.actualizar = actualizar;
		abrir.setEnabled(false);
		subir.setEnabled(false);
		subir.addActionListener(e -> {
			if (seleccionado != null) seleccionarEnNavegador.accept(seleccionado.padre);
		});
		abrir.addActionListener(e -> abrirFila(valores.getSelectedRow()));
		agregar.addActionListener(e -> {
			GrupoConfig lista = listaParaAgregar();
			if (filtrando || !confirmarEdicion()) return;
			GrupoConfig objeto = objetoParaAgregar();
			if (objeto != null) {
				crearSubnodo.accept(objeto);
			} else if (puedeAgregar(lista)) {
				if (lista != seleccionado) abrirGrupo(lista);
				editarLista.accept(lista, -1);
			}
		});
		quitar.addActionListener(e -> {
			if (filtrando || seleccionado == null || seleccionado.nodoLista == null || !confirmarEdicion()) return;
			int indice = indiceSeleccionado();
			if (indice >= 0) editarLista.accept(seleccionado, indice);
		});
		valores.getSelectionModel().addListSelectionListener(e -> {
			abrir.setEnabled(grupoDeFila(valores.getSelectedRow()) != null);
			actualizarAccionesDeLista();
		});
		actualizarAccionesDeLista();
		valores.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent evento) {
				if (evento.getClickCount() == 2 && javax.swing.SwingUtilities.isLeftMouseButton(evento)) {
					abrirFila(valores.rowAtPoint(evento.getPoint()));
				}
			}
		});
		valores.setOpaque(false);
		javax.swing.table.DefaultTableCellRenderer renderizador = new javax.swing.table.DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public java.awt.Component getTableCellRendererComponent(JTable tabla, Object valor,
					boolean elegido, boolean foco, int fila, int columna) {
				Object texto = valor;
				if (valor instanceof EntradaConfig) {
					EntradaConfig entrada = (EntradaConfig) valor;
					JComponent campo = entrada.editor;
					if (campo instanceof javax.swing.text.JTextComponent) {
						texto = ((javax.swing.text.JTextComponent) campo).getText();
					} else if (campo instanceof javax.swing.JCheckBox) {
						texto = ((javax.swing.JCheckBox) campo).isSelected() ? "☑" : "☐";
					} else if (campo instanceof javax.swing.JSpinner) {
						texto = ((javax.swing.JSpinner) campo).getValue();
					} else {
						texto = entrada.valor;
					}
				}
				super.getTableCellRendererComponent(tabla, texto, elegido, foco, fila, columna);
				putClientProperty("html.disable", Boolean.TRUE);
				setOpaque(elegido);
				return this;
			}
		};
		for (int columna = 0; columna < valores.getColumnCount(); columna++) {
			valores.getColumnModel().getColumn(columna).setCellRenderer(renderizador);
		}
		valores.setFillsViewportHeight(false);
		JScrollPane desplazamiento = new JScrollPane();
		DesenhoEditor fondo = new DesenhoEditor(imagen);
		fondo.setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
		fondo.setView(valores);
		desplazamiento.setViewport(fondo);
		JPanel cabecera = new JPanel(new BorderLayout(8, 0));
		formato.putClientProperty("html.disable", Boolean.TRUE);
		cabecera.add(formato, BorderLayout.CENTER);
		JPanel acciones = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.TRAILING, 4, 0));
		acciones.add(subir);
		acciones.add(abrir);
		cabecera.add(acciones, BorderLayout.EAST);
		JPanel accionesDeLista = new JPanel(new java.awt.GridLayout(1, 2, 4, 0));
		accionesDeLista.add(agregar);
		accionesDeLista.add(quitar);
		JPanel controles = new JPanel(new BorderLayout(0, 4));
		controles.add(cabecera, BorderLayout.NORTH);
		controles.add(accionesDeLista, BorderLayout.CENTER);
		add(controles, BorderLayout.NORTH);
		add(desplazamiento, BorderLayout.CENTER);
		actualizarEtiquetasDeLista();
	}

	void alEditarLista(java.util.function.BiConsumer<GrupoConfig, Integer> accion) {
		editarLista = accion;
	}

	void alCrearSubnodo(java.util.function.Consumer<GrupoConfig> accion) {
		crearSubnodo = accion;
	}

	private GrupoConfig objetoParaAgregar() {
		GrupoConfig grupo = seleccionado == null ? objetoRaiz : seleccionado;
		return !filtrando && grupo != null && grupo.nodoObjeto != null ? grupo : null;
	}

	void abrirGrupo(GrupoConfig grupo) {
		seleccionarEnNavegador.accept(grupo);
	}

	void establecerFiltroActivo(boolean filtrando) {
		this.filtrando = filtrando;
		actualizarAccionesDeLista();
	}

	private GrupoConfig listaParaAgregar() {
		if (seleccionado != null && seleccionado.nodoLista != null) return seleccionado;
		return grupoDeFila(valores.getSelectedRow());
	}

	private boolean puedeAgregar(GrupoConfig lista) {
		return !filtrando && lista != null && lista.nodoLista != null
				&& (!(lista.nodoLista instanceof com.asbestosstar.crashdetector.config.nbt.Nbt.Nodo)
						|| lista.hijos.isEmpty() || lista.hijos.get(0) instanceof EntradaConfig
						&& !((EntradaConfig) lista.hijos.get(0)).soloLectura);
	}

	void actualizarAccionesDeLista() {
		boolean lista = seleccionado != null && seleccionado.nodoLista != null;
		agregar.setEnabled(objetoParaAgregar() != null || puedeAgregar(listaParaAgregar()));
		quitar.setEnabled(lista && !filtrando && indiceSeleccionado() >= 0);
	}

	private boolean confirmarEdicion() {
		return !valores.isEditing() || valores.getCellEditor().stopCellEditing();
	}

	private int indiceSeleccionado() {
		int fila = valores.getSelectedRow();
		return seleccionado == null || fila < 0 ? -1 : seleccionado.hijos.indexOf(valores.getValueAt(fila, 2));
	}

	static Vista vista(String extension) {
		if (extension == null) {
			return Vista.PROPIEDADES;
		}
		switch (extension) {
		case "json": case "jsonc": case "json5": case "dmr": return Vista.OBJETOS;
		case "yaml": case "yml": return Vista.BLOQUES;
		case "toml": return Vista.TABLAS;
		case "ini": case "cfg": return Vista.SECCIONES;
		case "conf": case "hocon": return Vista.RUTAS;
		case "xml": return Vista.ETIQUETAS;
		case "nbt": case "snbt": case "dat": return Vista.COMPUESTOS;
		default: return Vista.PROPIEDADES;
		}
	}

	void mostrar(String extension, List<GrupoConfig> grupos) {
		if (navegador != null) {
			remove(navegador);
			navegador = null;
		}
		seleccionado = null;
		listaRaiz = null;
		objetoRaiz = null;
		for (GrupoConfig grupo : grupos) {
			if (grupo.padre == null && grupo.rutaOriginal.isEmpty()) {
				if (grupo.nodoLista != null) listaRaiz = grupo;
				if (grupo.nodoObjeto != null) objetoRaiz = grupo;
			}
		}
		this.extension = extension;
		seleccionarEnNavegador = grupo -> { };
		Vista vista = vista(extension);
		vistaActual = vista;
		if (!grupos.isEmpty() && vista != Vista.PROPIEDADES) {
			switch (vista) {
			case TABLAS: case SECCIONES: case RUTAS:
				navegador = crearLista(grupos, vista);
				break;
			default:
				navegador = crearArbol(grupos, vista);
			}
			navegador.setPreferredSize(new Dimension(168, 190));
			add(navegador, BorderLayout.WEST);
		}
		if (listaRaiz != null && navegador != null) abrirGrupo(listaRaiz);
		actualizarColumnas();
		revalidate();
		repaint();
	}

	private GrupoConfig grupoDeFila(int fila) {
		Object valor = fila < 0 || fila >= valores.getRowCount() ? null : valores.getValueAt(fila, 2);
		return valor instanceof GrupoConfig ? (GrupoConfig) valor : null;
	}

	private void abrirFila(int fila) {
		GrupoConfig grupo = grupoDeFila(fila);
		if (grupo != null) {
			seleccionarEnNavegador.accept(grupo);
		}
	}

	private void actualizarEtiquetasDeLista() {
		agregar.setText("+ " + MonitorDePID.idioma.nuevo());
		agregar.setToolTipText(agregar.getText());
		quitar.setText("− " + MonitorDePID.idioma.eliminar());
		quitar.setToolTipText(quitar.getText());
	}

	private void actualizarColumnas() {
		abrir.setText(MonitorDePID.idioma.abrirConfig());
		actualizarEtiquetasDeLista();
		actualizarAccionesDeLista();
		subir.setEnabled(seleccionado != null && seleccionado != listaRaiz);
		subir.getAccessibleContext().setAccessibleName(MonitorDePID.idioma.rutaConfig());
		formato.setText(extension == null ? "" : extension.toUpperCase(Locale.ROOT) + " — "
				+ (seleccionado == null ? MonitorDePID.idioma.rutaConfig() : seleccionado.ruta));
		valores.getColumnModel().getColumn(2).setCellEditor(
				vistaActual == Vista.BLOQUES ? new EditorDeBloque() : editorNormal);
		boolean lista = seleccionado != null && seleccionado.lista;
		javax.swing.table.TableColumn clave = valores.getColumnModel().getColumn(0);
		javax.swing.table.TableColumn tipo = valores.getColumnModel().getColumn(1);
		clave.setHeaderValue(lista ? "[ ]" : MonitorDePID.idioma.claveConfig());
		clave.setMaxWidth(lista ? 120 : Integer.MAX_VALUE);
		clave.setPreferredWidth(lista ? 86 : 250);
		tipo.setMinWidth(0);
		tipo.setMaxWidth(vistaActual == Vista.SECCIONES || vistaActual == Vista.PROPIEDADES ? 0 : 110);
		tipo.setPreferredWidth(90);
		tipo.setHeaderValue(MonitorDePID.idioma.tipoConfig());
		valores.getColumnModel().getColumn(2).setHeaderValue(MonitorDePID.idioma.valorConfig());
		valores.setRowHeight(vistaActual == Vista.BLOQUES ? 62 : 32);
		valores.getTableHeader().repaint();
	}

	List<FilaConfig> filasVisibles(List<FilaConfig> raiz) {
		return seleccionado == null ? raiz : seleccionado.hijos;
	}

	String rutaVisible(EntradaConfig entrada) {
		return seleccionado == null ? entrada.ruta : rutaRelativa(seleccionado, entrada.ruta, vistaActual);
	}

	String etiquetaVisible(GrupoConfig grupo) {
		return etiqueta(vistaActual, grupo, rutaDeGrupo(grupo, vistaActual));
	}

	private static String rutaDeGrupo(GrupoConfig grupo, Vista vista) {
		return grupo.padre == null ? grupo.nombre : rutaRelativa(grupo.padre, grupo.rutaOriginal, vista);
	}

	static String rutaRelativa(GrupoConfig grupo, String ruta, Vista vista) {
		String nombre = grupo.nombreDeHijo(ruta);
		return grupo.lista && vista == Vista.BLOQUES ? "- " + nombre : nombre;
	}

	private JScrollPane crearArbol(List<GrupoConfig> grupos, Vista vista) {
		DefaultMutableTreeNode raiz = new DefaultMutableTreeNode(MonitorDePID.idioma.rutaConfig());
		Map<GrupoConfig, DefaultMutableTreeNode> ramas = new IdentityHashMap<>();
		for (GrupoConfig grupo : grupos) {
			DefaultMutableTreeNode rama = new DefaultMutableTreeNode(grupo);
			ramas.getOrDefault(grupo.padre, raiz).add(rama);
			ramas.put(grupo, rama);
		}
		JTree arbol = new JTree(raiz);
		arbol.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		arbol.setShowsRootHandles(true);
		arbol.setCellRenderer(new javax.swing.tree.DefaultTreeCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public java.awt.Component getTreeCellRendererComponent(JTree arbol, Object valor, boolean elegido,
					boolean abierto, boolean hoja, int fila, boolean foco) {
				super.getTreeCellRendererComponent(arbol, valor, elegido, abierto, hoja, fila, foco);
				Object objeto = ((DefaultMutableTreeNode) valor).getUserObject();
				if (objeto instanceof GrupoConfig) {
					GrupoConfig grupo = (GrupoConfig) objeto;
					setText(etiqueta(vista, grupo, rutaDeGrupo(grupo, vista)));
				}
				return this;
			}
		});
		arbol.setSelectionRow(0);
		arbol.addTreeSelectionListener(e -> {
			DefaultMutableTreeNode rama = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
			Object objeto = rama == null ? null : rama.getUserObject();
			if (!seleccionar(objeto instanceof GrupoConfig ? (GrupoConfig) objeto : null)) {
				DefaultMutableTreeNode anterior = seleccionado == null ? raiz : ramas.get(seleccionado);
				arbol.setSelectionPath(new javax.swing.tree.TreePath(anterior.getPath()));
			}
		});
		seleccionarEnNavegador = grupo -> {
			javax.swing.tree.TreePath ruta = new javax.swing.tree.TreePath((grupo == null ? raiz : ramas.get(grupo)).getPath());
			arbol.setSelectionPath(ruta);
			if (grupo == seleccionado) {
				arbol.scrollPathToVisible(ruta);
			}
		};
		if (arbol.getRowCount() > 1) {
			arbol.expandRow(1);
		}
		return new JScrollPane(arbol);
	}

	private JScrollPane crearLista(List<GrupoConfig> grupos, Vista vista) {
		DefaultListModel<String> etiquetas = new DefaultListModel<>();
		etiquetas.addElement(MonitorDePID.idioma.rutaConfig());
		for (GrupoConfig grupo : grupos) {
			etiquetas.addElement(etiqueta(vista, grupo, grupo.ruta));
		}
		JList<String> lista = new JList<>(etiquetas);
		lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		lista.setSelectedIndex(0);
		lista.addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				int indice = lista.getSelectedIndex() - 1;
				if (!seleccionar(indice < 0 ? null : grupos.get(indice))) {
					lista.setSelectedIndex(grupos.indexOf(seleccionado) + 1);
				}
			}
		});
		seleccionarEnNavegador = grupo -> lista.setSelectedIndex(grupos.indexOf(grupo) + 1);
		return new JScrollPane(lista);
	}

	private static String etiqueta(Vista vista, GrupoConfig grupo, String ruta) {
		switch (vista) {
		case BLOQUES: return ruta.startsWith("- ") ? ruta : ruta + ":";
		case TABLAS: return grupo.lista ? "[[" + ruta + "]]" : "[" + ruta + "]";
		case SECCIONES: return "[" + ruta + "]";
		case ETIQUETAS: return "<" + ruta + ">";
		case COMPUESTOS: return ruta + (grupo.lista ? " [ ]" : " { }");
		case OBJETOS: return ruta + (grupo.rutaOriginal.isEmpty() && grupo.lista ? "" : grupo.lista ? " [ ]" : " { }");
		default: return ruta;
		}
	}

	private boolean seleccionar(GrupoConfig grupo) {
		if (grupo == null) grupo = listaRaiz;
		if (grupo == seleccionado) {
			return true;
		}
		if (valores.isEditing() && !valores.getCellEditor().stopCellEditing()) {
			return false;
		}
		seleccionado = grupo;
		actualizarColumnas();
		actualizar.run();
		return true;
	}

	static final class DesenhoEditor extends JViewport {
		private static final long serialVersionUID = 1L;
		private final Image imagen;

		DesenhoEditor(Image imagen) {
			this.imagen = imagen;
			setOpaque(true);
		}

		@Override
		protected void paintComponent(Graphics graficos) {
			// El fondo debe pintarse incluso si la apariencia nativa no pinta el JViewport.
			graficos.setColor(getBackground());
			graficos.fillRect(0, 0, getWidth(), getHeight());
			if (imagen == null || imagen.getWidth(this) <= 0 || imagen.getHeight(this) <= 0) {
				return;
			}
			double escala = Math.min(Math.max(0, getWidth() - 24) * 0.52 / imagen.getWidth(this),
				Math.max(0, getHeight() - 24) * 0.80 / imagen.getHeight(this));
			int ancho = (int) (imagen.getWidth(this) * escala);
			int alto = (int) (imagen.getHeight(this) * escala);
			Graphics2D copia = (Graphics2D) graficos.create();
			try {
				copia.setComposite(AlphaComposite.SrcOver.derive(0.22f));
				copia.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
				copia.drawImage(imagen, getWidth() - ancho - 12, getHeight() - alto - 12, ancho, alto, this);
			} finally {
				copia.dispose();
			}
		}
	}
}
