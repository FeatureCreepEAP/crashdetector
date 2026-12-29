package com.asbestosstar.crashdetector.gui.tipos.configmods;

import java.awt.Color;
import java.awt.Component;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.function.Supplier;

import javax.swing.AbstractCellEditor;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellEditor;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.config.dmr.Dmr;
import com.asbestosstar.crashdetector.config.hocon.Hocon;
import com.asbestosstar.crashdetector.config.ini.Ini;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json5.Json5;
import com.asbestosstar.crashdetector.config.jsonc.Jsonc;
import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.config.snbt.Snbt;
import com.asbestosstar.crashdetector.config.toml.Toml;
import com.asbestosstar.crashdetector.config.yaml.Yaml;
import com.asbestosstar.crashdetector.deps.DescargadorDependenciasMaven;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.elementos.BotonDeBarraLateralDerecha;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;

public abstract class ConfigsModsGUI extends JDialog implements CrashDetectorGUI, BotonDeBarraLateralDerecha {

	public static Map<String, Supplier<ConfigsModsGUI>> GUIS = new java.util.HashMap<String, Supplier<ConfigsModsGUI>>();

	public static final long serialVersionUID = 1L;

	public final List<File> archivosConfigs = new ArrayList<File>();
	public final List<EntradaConfig> entradas = new ArrayList<EntradaConfig>();

	public File archivoActual;
	public Object nodoActual;
	public String extensionActual;

	final List<GrupoConfig> grupos = new ArrayList<>();
	private GrupoConfig grupoActual;
	final List<FilaConfig> filasRaiz = new ArrayList<>();

	interface FilaConfig { }

	private void agregarFila(FilaConfig fila) {
		(grupoActual == null ? filasRaiz : grupoActual.hijos).add(fila);
	}

	static final class GrupoConfig implements FilaConfig {
		final List<FilaConfig> hijos = new ArrayList<>();
		final GrupoConfig padre;
		final String ruta;
		final String rutaOriginal;
		final String nombre;
		final boolean lista;
		Object nodoLista;
		Object nodoObjeto;

		GrupoConfig(GrupoConfig padre, String ruta, String etiquetaRaiz, boolean lista) {
			this.padre = padre;
			this.rutaOriginal = ruta;
			this.ruta = ruta.isEmpty() ? etiquetaRaiz : ruta;
			this.nombre = padre == null ? this.ruta : padre.nombreDeHijo(ruta);
			this.lista = lista;
		}

		String nombreDeHijo(String rutaHijo) {
			if (rutaOriginal.isEmpty()) return rutaHijo;
			if (rutaHijo.startsWith(rutaOriginal + ".")) return rutaHijo.substring(rutaOriginal.length() + 1);
			if (lista && rutaHijo.startsWith(rutaOriginal + "[")) return rutaHijo.substring(rutaOriginal.length());
			return rutaHijo;
		}

		@Override
		public String toString() {
			return ruta;
		}
	}

	private void enGrupo(String ruta, boolean lista, Runnable accion) {
		GrupoConfig anterior = grupoActual;
		GrupoConfig grupo = new GrupoConfig(anterior, ruta, lista ? "[ ]" : extensionActual, lista);
		agregarFila(grupo);
		grupoActual = grupo;
		grupos.add(grupo);
		try {
			accion.run();
		} finally {
			grupoActual = anterior;
		}
	}

	public static class EntradaConfig implements FilaConfig {
		public String ruta;
		public String valor;
		public TipoValor tipo;
		public Object nodo;
		public JComponent editor;
		GrupoConfig grupo;
		boolean soloLectura;
		Class<?> anchoNumerico;
	}

	public enum TipoValor {
		BOOLEANO, ENTERO, LARGO, DECIMAL, TEXTO
	}

	@Override
	public TipoGUI tipo() {
		return TipoGUI.CONFIG_MODS;
	}

	public void buscarConfigsEditables() {
		archivosConfigs.clear();
		buscarEnCarpeta(new File(Statics.CARPETA_DE_APP, "config"));
		buscarEnCarpeta(new File(Statics.CARPETA_DE_APP, "etc"));
		buscarEnCarpeta(new File(Statics.CARPETA_DE_APP, "serverconfig"));
		Collections.sort(archivosConfigs, (a, b) -> a.getPath().compareToIgnoreCase(b.getPath()));
	}

	public void buscarEnCarpeta(File carpeta) {
		if (carpeta == null || !carpeta.exists() || !carpeta.isDirectory()) {
			return;
		}

		File[] archivos = carpeta.listFiles();
		if (archivos == null) {
			return;
		}

		for (File f : archivos) {
			if (f == null) {
				continue;
			}

			if (f.isDirectory()) {
				buscarEnCarpeta(f);
				continue;
			}

			if (esConfigEditable(f)) {
				archivosConfigs.add(f);
			}
		}
	}

	public boolean esConfigEditable(File archivo) {
		String ext = extension(archivo);

		if ("properties".equals(ext) || "xml".equals(ext)) {
			return true;
		}

		if ("json".equals(ext) || "jsonc".equals(ext)) {
			return motorDisponible(Json.nombreMotor());
		}

		if ("json5".equals(ext)) {
			return motorDisponible(Json5.nombreMotor());
		}

		if ("yaml".equals(ext) || "yml".equals(ext)) {
			return motorDisponible(Yaml.nombreMotor());
		}

		if ("toml".equals(ext)) {
			return motorDisponible(Toml.nombreMotor());
		}

		if ("ini".equals(ext) || "cfg".equals(ext)) {
			return motorDisponible(Ini.nombreMotor());
		}

		if ("conf".equals(ext) || "hocon".equals(ext)) {
			return motorDisponible(Hocon.nombreMotor());
		}

		if ("dmr".equals(ext)) {
			return motorDisponible(Dmr.nombreMotor());
		}

		if ("nbt".equals(ext) || "dat".equals(ext)) {
			return motorDisponible(Nbt.nombreMotor());
		}

		if ("snbt".equals(ext)) {
			return motorDisponible(Snbt.nombreMotor());
		}

		return false;
	}

	public boolean motorDisponible(String nombre) {
		return nombre != null && !"ninguno".equalsIgnoreCase(nombre);
	}

	public String extension(File archivo) {
		if (archivo == null || archivo.getName() == null) {
			return "";
		}

		String n = archivo.getName().toLowerCase();
		int p = n.lastIndexOf('.');
		if (p < 0 || p >= n.length() - 1) {
			return "";
		}

		return n.substring(p + 1);
	}

	void cargarEjemplo(EjemplosConfigMods ejemplo) throws Exception {
		cargarDatos(null, ejemplo.extension, ejemplo.datos());
	}

	public void cargarArchivo(File archivo) throws Exception {
		if (archivo != null) {
			cargarDatos(archivo, extension(archivo), Files.readAllBytes(archivo.toPath()));
		}
	}

	static Object leerDatos(String extension, byte[] datos, boolean ejemplo) throws Exception {
		if ("nbt".equals(extension) || "dat".equals(extension)) {
			return Nbt.leerAuto(datos);
		}
		if ("xml".equals(extension)) {
			return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new java.io.ByteArrayInputStream(datos));
		}
		String texto = new String(datos, StandardCharsets.UTF_8);
		switch (extension) {
		case "json": return Json.leer(texto);
		case "jsonc": return Jsonc.leer(texto);
		case "json5": return Json5.leer(texto);
		case "yaml": case "yml": return Yaml.leer(texto);
		case "toml": return Toml.leer(texto);
		case "ini": case "cfg": return Ini.leer(texto);
		case "conf": case "hocon": return Hocon.leer(texto);
		case "dmr": return Dmr.leer(texto);
		case "snbt": return Snbt.leer(texto);
		case "properties":
			Properties propiedades = new Properties();
			if (ejemplo) {
				propiedades.load(new java.io.StringReader(texto));
			} else {
				propiedades.load(new java.io.ByteArrayInputStream(datos));
			}
			return propiedades;
		default: throw new IllegalStateException(MonitorDePID.idioma.archivoNoSoportado());
		}
	}

	private void cargarDatos(File archivo, String extension, byte[] datos) throws Exception {
		// Analizar antes de sustituir el documento que está abierto.
		Object nodo = "xml".equals(extension) && archivo != null ? leerXml(archivo)
				: leerDatos(extension, datos, archivo == null);
		archivoActual = archivo;
		extensionActual = extension;
		nodoActual = nodo;
		reconstruirFilas();
	}

	void reconstruirFilas() {
		Object nodo = nodoActual;
		entradas.clear();
		grupos.clear();
		filasRaiz.clear();
		if (nodo instanceof Json.Nodo) {
			extraerJson((Json.Nodo) nodo, "");
		} else if (nodo instanceof Yaml.Nodo) {
			extraerYaml((Yaml.Nodo) nodo, "");
		} else if (nodo instanceof Toml.Nodo) {
			extraerToml((Toml.Nodo) nodo, "");
		} else if (nodo instanceof Ini.Nodo) {
			extraerIni((Ini.Nodo) nodo);
		} else if (nodo instanceof Hocon.Nodo) {
			extraerHocon((Hocon.Nodo) nodo, "");
		} else if (nodo instanceof Nbt.Nodo) {
			extraerNbt((Nbt.Nodo) nodo, "");
		} else if (nodo instanceof Properties) {
			extraerProperties((Properties) nodo);
		} else if (nodo instanceof Document) {
			extraerXml(((Document) nodo).getDocumentElement(), "");
		}
		for (EntradaConfig entrada : entradas) {
			entrada.editor = crearEditor(entrada);
		}
	}

	public void guardarArchivoActual() throws Exception {
		if (archivoActual == null || nodoActual == null) {
			throw new IllegalStateException(MonitorDePID.idioma.sinArchivoSeleccionado());
		}

		actualizarValoresDesdeEditores();

		if ("json".equals(extensionActual)) {
			escribirTexto(Json.escribir((Json.Nodo) nodoActual));
		} else if ("jsonc".equals(extensionActual)) {
			escribirTexto(Jsonc.escribir((Json.Nodo) nodoActual));
		} else if ("json5".equals(extensionActual)) {
			escribirTexto(Json5.escribir((Json.Nodo) nodoActual));
		} else if ("yaml".equals(extensionActual) || "yml".equals(extensionActual)) {
			escribirTexto(Yaml.escribir((Yaml.Nodo) nodoActual));
		} else if ("toml".equals(extensionActual)) {
			escribirTexto(Toml.escribir((Toml.Nodo) nodoActual));
		} else if ("ini".equals(extensionActual) || "cfg".equals(extensionActual)) {
			escribirTexto(Ini.escribir((Ini.Nodo) nodoActual));
		} else if ("conf".equals(extensionActual) || "hocon".equals(extensionActual)) {
			escribirTexto(Hocon.escribir((Hocon.Nodo) nodoActual));
		} else if ("dmr".equals(extensionActual)) {
			escribirTexto(Dmr.escribir((Json.Nodo) nodoActual));
		} else if ("snbt".equals(extensionActual)) {
			escribirTexto(Snbt.escribir((Nbt.Nodo) nodoActual));
		} else if ("nbt".equals(extensionActual) || "dat".equals(extensionActual)) {
			Nbt.escribirArchivo((Nbt.Nodo) nodoActual, archivoActual);
		} else if ("properties".equals(extensionActual)) {
			escribirProperties((Properties) nodoActual);
		} else if ("xml".equals(extensionActual)) {
			escribirXml((Document) nodoActual);
		}
	}

	public void escribirTexto(String texto) throws Exception {
		Files.write(archivoActual.toPath(), texto.getBytes(StandardCharsets.UTF_8));
	}

	GrupoConfig crearSubnodo(GrupoConfig padre, String clave, boolean lista) {
		int posicion = grupos.indexOf(padre);
		if (posicion < 0 || !claveDisponible(padre.nodoObjeto, clave)) {
			throw new IllegalArgumentException(MonitorDePID.idioma.claveConfig());
		}
		actualizarValoresDesdeEditores();
		insertarSubnodo(padre.nodoObjeto, clave, lista);
		reconstruirFilas();
		for (FilaConfig fila : grupos.get(posicion).hijos) {
			if (fila instanceof GrupoConfig && clave.equals(((GrupoConfig) fila).nombre)) {
				return (GrupoConfig) fila;
			}
		}
		throw new IllegalStateException(MonitorDePID.idioma.errorGuardandoConfig());
	}

	static boolean claveDisponible(Object nodo, String clave) {
		if (clave == null || clave.trim().isEmpty() || clave.chars().anyMatch(Character::isISOControl)) return false;
		if (nodo instanceof Json.Nodo) return ((Json.Nodo) nodo).esObjeto() && !((Json.Nodo) nodo).claves().contains(clave);
		if (nodo instanceof Yaml.Nodo) return ((Yaml.Nodo) nodo).esObjeto() && !((Yaml.Nodo) nodo).claves().contains(clave);
		if (nodo instanceof Toml.Nodo) return ((Toml.Nodo) nodo).esObjeto() && !((Toml.Nodo) nodo).claves().contains(clave);
		if (nodo instanceof Hocon.Nodo) {
			Hocon.Nodo hocon = (Hocon.Nodo) nodo;
			return hocon.valorOriginal() instanceof java.util.Map && !hocon.claves().contains(clave);
		}
		return nodo instanceof Nbt.Nodo && ((Nbt.Nodo) nodo).esObjeto() && !((Nbt.Nodo) nodo).contiene(clave);
	}

	static void insertarSubnodo(Object nodo, String clave, boolean lista) {
		if (!claveDisponible(nodo, clave)) throw new IllegalArgumentException();
		if (nodo instanceof Json.Nodo) ((Json.Nodo) nodo).crearSubnodo(clave, lista);
		else if (nodo instanceof Yaml.Nodo) ((Yaml.Nodo) nodo).crearSubnodo(clave, lista);
		else if (nodo instanceof Toml.Nodo) ((Toml.Nodo) nodo).crearSubnodo(clave, lista);
		else if (nodo instanceof Hocon.Nodo) ((Hocon.Nodo) nodo).crearSubnodo(clave, lista);
		else ((Nbt.Nodo) nodo).crearSubnodo(clave, lista);
	}

	GrupoConfig editarLista(GrupoConfig grupo, int indice, Object valor) {
		int posicion = grupos.indexOf(grupo);
		if (posicion < 0 || grupo.nodoLista == null || indice < -1 || indice >= grupo.hijos.size()) {
			throw new IllegalArgumentException(MonitorDePID.idioma.lista());
		}
		actualizarValoresDesdeEditores();
		cambiarElementoDeLista(grupo.nodoLista, indice, valor);
		reconstruirFilas();
		return grupos.get(posicion);
	}

	static void cambiarElementoDeLista(Object nodo, int indice, Object valor) {
		if (nodo instanceof Json.Nodo) {
			Json.Nodo lista = (Json.Nodo) nodo;
			if (indice < 0) lista.agregarElemento(valor);
			else lista.quitarElemento(indice);
		} else if (nodo instanceof Yaml.Nodo) {
			Yaml.Nodo lista = (Yaml.Nodo) nodo;
			if (indice < 0) lista.agregarElemento(valor);
			else lista.quitarElemento(indice);
		} else if (nodo instanceof Toml.Nodo) {
			Toml.Nodo lista = (Toml.Nodo) nodo;
			if (indice < 0) lista.agregarElemento(valor);
			else lista.quitarElemento(indice);
		} else if (nodo instanceof Hocon.Nodo) {
			Hocon.Nodo lista = (Hocon.Nodo) nodo;
			if (indice < 0) lista.agregarElemento(valor);
			else lista.quitarElemento(indice);
		} else if (nodo instanceof Nbt.Nodo) {
			Nbt.Nodo lista = (Nbt.Nodo) nodo;
			if (indice < 0) lista.agregarElemento(valor);
			else lista.quitarElemento(indice);
		} else {
			throw new IllegalArgumentException();
		}
	}

	static Object convertirElementoNuevo(TipoValor tipo, Class<?> ancho, String texto) {
		String valor = texto.trim();
		switch (tipo) {
		case TEXTO: return texto;
		case BOOLEANO:
			if ("true".equalsIgnoreCase(valor)) return Boolean.TRUE;
			if ("false".equalsIgnoreCase(valor)) return Boolean.FALSE;
			break;
		case ENTERO:
			if (ancho == Byte.class) return Byte.valueOf(valor);
			if (ancho == Short.class) return Short.valueOf(valor);
			return Integer.valueOf(valor);
		case LARGO: return Long.valueOf(valor);
		case DECIMAL:
			if (ancho == Float.class) {
				Float flotante = Float.valueOf(valor);
				if (Float.isFinite(flotante)) return flotante;
			} else {
				Double doble = Double.valueOf(valor);
				if (Double.isFinite(doble)) return doble;
			}
			break;
		}
		throw new IllegalArgumentException();
	}

	public void actualizarValoresDesdeEditores() {
		for (EntradaConfig e : entradas) {
			if (e.soloLectura) {
				continue;
			}
			String valor = e.valor;
			if (e.editor instanceof JCheckBox) {
				valor = Boolean.toString(((JCheckBox) e.editor).isSelected());
			} else if (e.editor instanceof JSpinner) {
				JSpinner selector = (JSpinner) e.editor;
				try {
					selector.commitEdit();
				} catch (java.text.ParseException excepcion) {
					throw new IllegalArgumentException(e.ruta, excepcion);
				}
				valor = String.valueOf(selector.getValue());
			} else if (e.editor instanceof javax.swing.text.JTextComponent) {
				valor = ((javax.swing.text.JTextComponent) e.editor).getText();
			}
			if (!valor.equals(e.valor)) {
				e.valor = valor;
				aplicarValor(e);
			}
		}
	}

	public void aplicarValor(EntradaConfig e) {
		Object valor = convertirValor(e);
		if (e.nodo instanceof Nbt.Nodo && valor instanceof Number) {
			Number numero = (Number) valor;
			if (e.anchoNumerico == Byte.class) valor = numero.byteValue();
			if (e.anchoNumerico == Short.class) valor = numero.shortValue();
			if (e.anchoNumerico == Float.class) valor = numero.floatValue();
		}

		if (e.nodo instanceof Json.Nodo) {
			((Json.Nodo) e.nodo).ponerValorFlexible(valor);
		} else if (e.nodo instanceof Yaml.Nodo) {
			ponerYaml((Yaml.Nodo) e.nodo, valor);
		} else if (e.nodo instanceof Toml.Nodo) {
			((Toml.Nodo) e.nodo).poner(valor);
		} else if (e.nodo instanceof Ini.Nodo) {
			((Ini.Nodo) e.nodo).poner(String.valueOf(valor));
		} else if (e.nodo instanceof Hocon.Nodo) {
			((Hocon.Nodo) e.nodo).poner(valor);
		} else if (e.nodo instanceof Nbt.Nodo) {
			ponerNbt((Nbt.Nodo) e.nodo, valor);
		} else if (e.nodo instanceof Properties) {
			((Properties) e.nodo).setProperty(e.ruta, String.valueOf(valor));
		} else if (e.nodo instanceof org.w3c.dom.Attr) {
			((org.w3c.dom.Attr) e.nodo).setValue(e.valor);
		} else if (e.nodo instanceof Element) {
			((Element) e.nodo).setTextContent(String.valueOf(valor));
		}
	}

	public void ponerNbt(Nbt.Nodo n, Object valor) {
		if (valor instanceof Byte) {
			n.poner(((Byte) valor).byteValue());
		} else if (valor instanceof Short) {
			n.poner(((Short) valor).shortValue());
		} else if (valor instanceof Float) {
			n.poner(((Float) valor).floatValue());
		} else if (valor instanceof Boolean) {
			n.poner(((Boolean) valor).booleanValue());
		} else if (valor instanceof Integer) {
			n.poner(((Integer) valor).intValue());
		} else if (valor instanceof Long) {
			n.poner(((Long) valor).longValue());
		} else if (valor instanceof Double) {
			n.poner(((Double) valor).doubleValue());
		} else if (valor instanceof Number) {
			n.poner(((Number) valor).doubleValue());
		} else {
			n.poner(valor == null ? "" : String.valueOf(valor));
		}
	}

	public void extraerNbt(Nbt.Nodo nodo, String ruta) {
		if (nodo == null) {
			return;
		}

		if (nodo.esObjeto()) {
			enGrupo(ruta, false, () -> {
				grupoActual.nodoObjeto = nodo;
				for (String k : nodo.claves()) {
					extraerNbt(nodo.obtener(k), unirRuta(ruta, k));
				}
			});
			return;
		}

		if (nodo.esLista()) {
			enGrupo(ruta, true, () -> {
				grupoActual.nodoLista = nodo;
				for (int i = 0; i < nodo.tamano(); i++) {
					extraerNbt(nodo.en(i), ruta + "[" + i + "]");
				}
			});
			return;
		}

		if (nodo.esByteArray() || nodo.esIntArray() || nodo.esLongArray()) {
			// Arrays NBT tipados no son seguros de editar como un solo campo simple.
			// Se muestran como SNBT para referencia.
			agregarEntrada(ruta, nodo.escribirSnbt(), nodo);
			entradas.get(entradas.size() - 1).soloLectura = true;
			return;
		}

		agregarEntrada(ruta, nodo.comoCadena(), nodo);
	}

	public void ponerYaml(Yaml.Nodo n, Object valor) {
		if (valor instanceof Boolean) {
			n.poner(((Boolean) valor).booleanValue());
		} else if (valor instanceof Integer) {
			n.poner(((Integer) valor).intValue());
		} else if (valor instanceof Long) {
			n.poner(((Long) valor).longValue());
		} else if (valor instanceof Double) {
			n.poner(((Double) valor).doubleValue());
		} else if (valor instanceof Number) {
			n.poner(((Number) valor).doubleValue());
		} else {
			n.poner(valor == null ? "" : String.valueOf(valor));
		}
	}

	public Object convertirValor(EntradaConfig e) {
		try {
			if (e.tipo == TipoValor.BOOLEANO) {
				return Boolean.valueOf(e.valor);
			}
			if (e.tipo == TipoValor.ENTERO) {
				return Integer.valueOf(e.valor);
			}
			if (e.tipo == TipoValor.LARGO) {
				return Long.valueOf(e.valor);
			}
			if (e.tipo == TipoValor.DECIMAL) {
				return Double.valueOf(e.valor);
			}
		} catch (Exception ignored) {
		}

		return e.valor == null ? "" : e.valor;
	}

	public JComponent crearEditor(EntradaConfig e) {
		if (e.soloLectura) {
			return new JTextField(e.valor);
		}
		if (e.nodo instanceof Yaml.Nodo && e.tipo == TipoValor.TEXTO) {
			javax.swing.JTextArea area = new javax.swing.JTextArea(e.valor, 3, 20);
			area.setLineWrap(true);
			area.setWrapStyleWord(true);
			return area;
		}
		if (e.tipo == TipoValor.BOOLEANO) {
			JCheckBox c = new JCheckBox();
			c.setSelected(Boolean.parseBoolean(e.valor));
			return c;
		}

		if (e.tipo == TipoValor.ENTERO) {
			int minimo = e.anchoNumerico == Byte.class ? Byte.MIN_VALUE
					: e.anchoNumerico == Short.class ? Short.MIN_VALUE : Integer.MIN_VALUE;
			int maximo = e.anchoNumerico == Byte.class ? Byte.MAX_VALUE
					: e.anchoNumerico == Short.class ? Short.MAX_VALUE : Integer.MAX_VALUE;
			return new JSpinner(new SpinnerNumberModel(parseInt(e.valor), minimo, maximo, 1));
		}

		if (e.tipo == TipoValor.LARGO) {
			return new JSpinner(new SpinnerNumberModel(parseLong(e.valor), Long.MIN_VALUE, Long.MAX_VALUE, 1L));
		}

		if (e.tipo == TipoValor.DECIMAL) {
			return new JSpinner(new SpinnerNumberModel(parseDouble(e.valor), null, null, 0.1D));
		}

		return new JTextField(e.valor == null ? "" : e.valor);
	}

	public int parseInt(String s) {
		try {
			return Integer.parseInt(s);
		} catch (Exception e) {
			return 0;
		}
	}

	public long parseLong(String s) {
		try {
			return Long.parseLong(s);
		} catch (Exception e) {
			return 0L;
		}
	}

	public double parseDouble(String s) {
		try {
			return Double.parseDouble(s);
		} catch (Exception e) {
			return 0D;
		}
	}

	public TipoValor detectarTipo(String valor) {
		if (valor == null) {
			return TipoValor.TEXTO;
		}

		String v = valor.trim();

		if ("true".equalsIgnoreCase(v) || "false".equalsIgnoreCase(v)) {
			return TipoValor.BOOLEANO;
		}

		try {
			Integer.parseInt(v);
			return TipoValor.ENTERO;
		} catch (Exception ignored) {
		}

		try {
			Long.parseLong(v);
			return TipoValor.LARGO;
		} catch (Exception ignored) {
		}

		try {
			Double.parseDouble(v);
			return TipoValor.DECIMAL;
		} catch (Exception ignored) {
		}

		return TipoValor.TEXTO;
	}

	public void agregarEntrada(String ruta, String valor, Object nodo) {
		EntradaConfig e = new EntradaConfig();
		e.ruta = ruta;
		e.valor = valor == null ? "" : valor;
		Object original = e.valor;
		if (nodo instanceof Json.Nodo) original = ((Json.Nodo) nodo).valorOriginal();
		if (nodo instanceof Yaml.Nodo) original = ((Yaml.Nodo) nodo).interno;
		if (nodo instanceof Toml.Nodo) original = ((Toml.Nodo) nodo).interno;
		if (nodo instanceof Hocon.Nodo) original = ((Hocon.Nodo) nodo).valorOriginal();
		if (nodo instanceof Nbt.Nodo) original = ((Nbt.Nodo) nodo).valorOriginal();
		e.tipo = TipoValor.TEXTO;
		if (original instanceof Boolean) {
			e.tipo = TipoValor.BOOLEANO;
			e.valor = original.toString();
		} else if (original instanceof Number) {
			e.valor = original.toString();
			e.tipo = original instanceof Float || original instanceof Double ? TipoValor.DECIMAL
					: original instanceof Long ? TipoValor.LARGO : detectarTipo(e.valor);
			e.soloLectura = e.tipo == TipoValor.TEXTO || (e.tipo == TipoValor.DECIMAL
					&& !Double.isFinite(parseDouble(e.valor)));
			if (original instanceof Byte || original instanceof Short || original instanceof Float) {
				e.anchoNumerico = original.getClass();
			}
		} else {
			e.soloLectura = !(original instanceof String);
		}
		e.nodo = nodo;
		e.grupo = grupoActual;
		entradas.add(e);
		agregarFila(e);
	}

	public void extraerJson(Json.Nodo nodo, String ruta) {
		if (nodo == null) {
			return;
		}

		if (nodo.esObjeto()) {
			enGrupo(ruta, false, () -> {
				grupoActual.nodoObjeto = nodo;
				for (String k : nodo.claves()) {
					extraerJson(nodo.obtener(k), unirRuta(ruta, k));
				}
			});
			return;
		}

		if (nodo.esArreglo()) {
			enGrupo(ruta, true, () -> {
				grupoActual.nodoLista = nodo;
				for (int i = 0; i < nodo.tamano(); i++) {
					extraerJson(nodo.en(i), ruta + "[" + i + "]");
				}
			});
			return;
		}

		agregarEntrada(ruta, nodo.comoCadena(), nodo);
	}

	public void extraerYaml(Yaml.Nodo nodo, String ruta) {
		if (nodo == null) {
			return;
		}

		if (nodo.esObjeto()) {
			enGrupo(ruta, false, () -> {
				grupoActual.nodoObjeto = nodo;
				for (String k : nodo.claves()) {
					extraerYaml(nodo.obtener(k), unirRuta(ruta, k));
				}
			});
			return;
		}

		if (nodo.esArreglo()) {
			enGrupo(ruta, true, () -> {
				grupoActual.nodoLista = nodo;
				for (int i = 0; i < nodo.tamano(); i++) {
					extraerYaml(nodo.en(i), ruta + "[" + i + "]");
				}
			});
			return;
		}

		agregarEntrada(ruta, nodo.comoCadena(), nodo);
	}

	public void extraerToml(Toml.Nodo nodo, String ruta) {
		if (nodo == null) {
			return;
		}

		if (nodo.esObjeto()) {
			enGrupo(ruta, false, () -> {
				grupoActual.nodoObjeto = nodo;
				for (String k : nodo.claves()) {
					extraerToml(nodo.obtener(k), unirRuta(ruta, k));
				}
			});
			return;
		}

		if (nodo.esArreglo()) {
			enGrupo(ruta, true, () -> {
				grupoActual.nodoLista = nodo;
				for (int i = 0; i < nodo.tamano(); i++) {
					extraerToml(nodo.en(i), ruta + "[" + i + "]");
				}
			});
			return;
		}

		agregarEntrada(ruta, nodo.comoCadena(), nodo);
	}

	public void extraerIni(Ini.Nodo raiz) {
		for (String seccion : raiz.secciones()) {
			Ini.Nodo sec = raiz.obtenerSeccion(seccion);
			enGrupo(seccion, false, () -> {
				for (String clave : sec.claves()) {
					Ini.Nodo valor = sec.obtener(clave);
					agregarEntrada(unirRuta(seccion, clave), valor.comoCadena(), valor);
				}
			});
		}
	}

	public void extraerHocon(Hocon.Nodo nodo, String ruta) {
		int cantidad = nodo.cantidadDeElementos();
		if (cantidad >= 0) {
			enGrupo(ruta, true, () -> {
				grupoActual.nodoLista = nodo;
				for (int i = 0; i < cantidad; i++) {
					extraerHocon(nodo.en(i), ruta + "[" + i + "]");
				}
			});
			return;
		}
		List<String> claves = nodo.claves();

		if ((claves != null && !claves.isEmpty()) || nodo.valorOriginal() instanceof java.util.Map) {
			enGrupo(ruta, false, () -> {
				grupoActual.nodoObjeto = nodo;
				for (String k : claves) {
					extraerHocon(nodo.obtener(k), unirRuta(ruta, k));
				}
			});
			return;
		}

		agregarEntrada(ruta, nodo.comoCadena(), nodo);
	}

	public Properties leerProperties(File archivo) throws Exception {
		Properties p = new Properties();
		FileInputStream in = new FileInputStream(archivo);
		try {
			p.load(in);
		} finally {
			in.close();
		}
		return p;
	}

	public void extraerProperties(Properties p) {
		for (String k : p.stringPropertyNames()) {
			agregarEntrada(k, p.getProperty(k), p);
		}
	}

	public void escribirProperties(Properties p) throws Exception {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		p.store(out, MonitorDePID.idioma.editorConfigsMods());
		Files.write(archivoActual.toPath(), out.toByteArray());
	}

	public Document leerXml(File archivo) throws Exception {
		return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(archivo);
	}

	public void extraerXml(Element el, String ruta) {
		String nombre = unirRuta(ruta, el.getNodeName());
		enGrupo(nombre, false, () -> {
			for (int i = 0; i < el.getAttributes().getLength(); i++) {
				org.w3c.dom.Node atributo = el.getAttributes().item(i);
				agregarEntrada(nombre + ".@" + atributo.getNodeName(), atributo.getNodeValue(), atributo);
			}
			boolean tieneHijos = false;
			for (int i = 0; i < el.getChildNodes().getLength(); i++) {
				if (el.getChildNodes().item(i) instanceof Element) {
					tieneHijos = true;
					extraerXml((Element) el.getChildNodes().item(i), nombre);
				}
			}
			if (!tieneHijos) {
				agregarEntrada(nombre, el.getTextContent(), el);
			}
		});
	}

	public void escribirXml(Document doc) throws Exception {
		javax.xml.transform.Transformer t = TransformerFactory.newInstance().newTransformer();
		t.setOutputProperty(OutputKeys.INDENT, "yes");
		t.transform(new DOMSource(doc), new StreamResult(archivoActual));
	}

	public String unirRuta(String a, String b) {
		if (a == null || a.isEmpty()) {
			return b;
		}
		return a + "." + b;
	}

	public void estilizarBoton(javax.swing.JButton b, Color fondo, Color texto, Color borde) {
		if (b == null) {
			return;
		}

		b.setBackground(fondo);
		b.setForeground(texto);
		b.setFocusPainted(false);
		b.setOpaque(true);
		b.setContentAreaFilled(true);
		b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borde, 1),
				BorderFactory.createEmptyBorder(6, 12, 6, 12)));
	}

	public class RenderValorConfig extends DefaultTableCellRenderer {
		private static final long serialVersionUID = 1L;

		@Override
		public Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focus,
				int row, int col) {
			if (value instanceof EntradaConfig) {
				return ((EntradaConfig) value).editor;
			}
			return super.getTableCellRendererComponent(table, value, selected, focus, row, col);
		}
	}

	static boolean confirmarEditor(JComponent editor) {
		if (editor instanceof JSpinner) {
			try {
				((JSpinner) editor).commitEdit();
			} catch (java.text.ParseException ex) {
				editor.getToolkit().beep();
				return false;
			}
		}
		return true;
	}

	public class EditorValorConfig extends AbstractCellEditor implements TableCellEditor {
		private static final long serialVersionUID = 1L;
		private JComponent editorActual;
		private Object entradaActual;

		@Override
		public Component getTableCellEditorComponent(JTable table, Object value, boolean selected, int row, int col) {
			entradaActual = value;
			if (value instanceof EntradaConfig) {
				editorActual = ((EntradaConfig) value).editor;
				return editorActual;
			}
			editorActual = new JTextField(String.valueOf(value));
			return editorActual;
		}

		@Override
		public boolean stopCellEditing() {
			return confirmarEditor(editorActual) && super.stopCellEditing();
		}

		@Override
		public Object getCellEditorValue() {
			return entradaActual;
		}
	}

	public static final File CARPETA_DEPS_CONFIGS = new File(Statics.carpeta_mundial_como_archivo, "deps");

	public static class DependenciaConfigMods {

		public final String groupId;
		public final String artifactId;
		public final String version;

		public DependenciaConfigMods(String groupId, String artifactId, String version) {
			this.groupId = groupId;
			this.artifactId = artifactId;
			this.version = version;
		}

		public String nombreVisible() {
			return groupId + ":" + artifactId + ":" + version;
		}

		public String nombreJar() {
			return artifactId + "-" + version + ".jar";
		}

		public boolean coincideConNombreJar(String nombreArchivo) {
			if (nombreArchivo == null) {
				return false;
			}

			String n = nombreArchivo.trim().toLowerCase();

			return n.equals(nombreJar().toLowerCase()) || n.startsWith((artifactId + "-").toLowerCase());
		}

		public boolean coordenadaValida() {
			return groupId != null && !groupId.trim().isEmpty() && artifactId != null && !artifactId.trim().isEmpty()
					&& version != null && !version.trim().isEmpty();
		}
	}

	/*
	 * Dependencias opcionales usadas por el editor de configs.
	 *
	 * El descargador Maven resolvera tambien las transitivas.
	 */
	public static final List<DependenciaConfigMods> DEPENDENCIAS_CONFIGS_REQUERIDAS = Arrays.asList(
			// JSON
			new DependenciaConfigMods("com.google.code.gson", "gson", "2.10.1"),
			new DependenciaConfigMods("org.jboss", "jboss-dmr", "1.6.1.Final"),
			new DependenciaConfigMods("com.googlecode.json-simple", "json-simple", "1.1.1"),

			// JSON5
			new DependenciaConfigMods("de.marhali", "json5-java", "3.0.0"),

			// YAML
			new DependenciaConfigMods("org.yaml", "snakeyaml", "1.33"),

			// TOML
			new DependenciaConfigMods("com.electronwill.night-config", "toml", "3.6.0"),

			// HOCON
			new DependenciaConfigMods("org.spongepowered", "configurate-hocon", "4.2.0"),

			// INI / CFG / HOCON extra fallback helpers
			new DependenciaConfigMods("org.apache.commons", "commons-configuration2", "2.15.0"),
			new DependenciaConfigMods("org.ini4j", "ini4j", "0.5.4"),

			// NBT / SNBT
			new DependenciaConfigMods("com.github.Querz", "NBT", "6.1"));

	public List<DependenciaConfigMods> dependenciasConfigsFaltantesEnCarpetaInstalacion() {
		List<DependenciaConfigMods> faltantes = new ArrayList<DependenciaConfigMods>();

		List<File> jars = encontrarJarsDepsConfigs();

		for (DependenciaConfigMods dep : DEPENDENCIAS_CONFIGS_REQUERIDAS) {
			boolean encontrada = false;

			for (File jar : jars) {
				if (jar == null || !jar.isFile()) {
					continue;
				}

				if (jar.length() <= 0L) {
					continue;
				}

				if (dep.coincideConNombreJar(jar.getName())) {
					encontrada = true;
					break;
				}
			}

			if (!encontrada) {
				faltantes.add(dep);
			}
		}

		return faltantes;
	}

	public List<File> encontrarJarsDepsConfigs() {
		List<File> ret = new ArrayList<File>();

		if (!CARPETA_DEPS_CONFIGS.exists() || !CARPETA_DEPS_CONFIGS.isDirectory()) {
			return ret;
		}

		File[] archivos = CARPETA_DEPS_CONFIGS.listFiles();

		if (archivos == null) {
			return ret;
		}

		for (File archivo : archivos) {
			if (archivo != null && archivo.isFile() && archivo.getName().toLowerCase().endsWith(".jar")) {
				ret.add(archivo);
			}
		}

		return ret;
	}

	public int descargarTodasLasDependenciasConfigsFaltantes() {
		List<DependenciaConfigMods> faltantes = dependenciasConfigsFaltantesEnCarpetaInstalacion();

		if (faltantes == null || faltantes.isEmpty()) {
			return 0;
		}

		if (!CARPETA_DEPS_CONFIGS.exists()) {
			CARPETA_DEPS_CONFIGS.mkdirs();
		}

		List<DescargadorDependenciasMaven.CoordenadaMaven> coordenadas = new ArrayList<DescargadorDependenciasMaven.CoordenadaMaven>();

		for (DependenciaConfigMods dep : faltantes) {
			if (dep == null || !dep.coordenadaValida()) {
				continue;
			}

			coordenadas.add(new DescargadorDependenciasMaven.CoordenadaMaven(dep.groupId, dep.artifactId, dep.version));
		}

		if (coordenadas.isEmpty()) {
			return 0;
		}

		DescargadorDependenciasMaven.ResultadoDescarga r = DescargadorDependenciasMaven
				.descargarDependencias(coordenadas);

		if (!r.exito) {
			CrashDetectorLogger.log("Error descargando dependencias del editor de configs: " + r.mensaje);
		}

		return contarDependenciasConfigsInstaladas(faltantes);
	}

	public int contarDependenciasConfigsInstaladas(List<DependenciaConfigMods> deps) {
		if (deps == null || deps.isEmpty()) {
			return 0;
		}

		int total = 0;
		List<File> jars = encontrarJarsDepsConfigs();

		for (DependenciaConfigMods dep : deps) {
			if (dep == null) {
				continue;
			}

			for (File jar : jars) {
				if (jar == null || !jar.isFile()) {
					continue;
				}

				if (jar.length() <= 0L) {
					continue;
				}

				if (dep.coincideConNombreJar(jar.getName())) {
					total++;
					break;
				}
			}
		}

		return total;
	}

}