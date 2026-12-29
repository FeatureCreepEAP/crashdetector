package com.asbestosstar.crashdetector.config.hocon;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * Motor HOCON de Java puro (compatible con Java 8) y sin dependencias externas.
 * Se registra con la prioridad mas baja: solo se usa si no hay otro motor.
 * <p>
 * Sigue la especificacion HOCON de Typesafe Config: raiz con o sin llaves, cadenas sin
 * comillas, con comillas y triples, rutas con puntos, comentarios (# y //), separadores
 * (coma o salto de linea, coma final), fusion de objetos y sobrescritura de claves,
 * concatenacion de valores (cadenas, listas y objetos), sustituciones con la sintaxis
 * dolar-llave y dolar-llave-interrogacion (incluida la autorreferencia, el respaldo
 * en variables de entorno y la deteccion de ciclos), anexado con +=, e include
 * (archivo, url, classpath, required y heuristica por extension).
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaHoconPuro" })
public class HoconPuro implements Hocon.Motor {

	@Override
	public String nombre() {
		return "hocon-puro";
	}

	@Override
	public Hocon.Nodo leer(String texto) {
		if (texto == null) {
			throw new IllegalArgumentException("El texto HOCON es nulo");
		}
		return new Hocon.Nodo(interpretar(texto, null), this);
	}

	/** Lee un archivo HOCON; los include relativos se resuelven desde su carpeta. */
	public Hocon.Nodo leerArchivo(File archivo) throws IOException {
		String texto = new String(Files.readAllBytes(archivo.toPath()), StandardCharsets.UTF_8);
		File carpeta = archivo.getAbsoluteFile().getParentFile();
		return new Hocon.Nodo(interpretar(texto, carpeta), this);
	}

	static Object interpretar(String texto, File carpetaBase) {
		Valor raiz = new Analizador(texto, carpetaBase, new ArrayList<String>(), 0).analizarDocumento();
		return new Resolutor(raiz).resolverRaiz();
	}

	@Override
	public Hocon.Nodo crear() {
		return new Hocon.Nodo(new LinkedHashMap<String, Object>(), this);
	}

	@Override
	public String escribir(Hocon.Nodo nodo) {
		return Escritor.escribir(nodo.interno, new Opciones());
	}

	/** Escribe con opciones: estilo JSON, sangria y comentario de cabecera. */
	public String escribir(Hocon.Nodo nodo, Opciones opciones) {
		return Escritor.escribir(nodo.interno, opciones);
	}

	/** Escribe en un estilo compatible con JSON estricto. */
	public String escribirJson(Hocon.Nodo nodo) {
		Opciones opciones = new Opciones();
		opciones.json = true;
		return Escritor.escribir(nodo.interno, opciones);
	}

	/** Opciones de escritura. */
	public static final class Opciones {
		/** Si es verdadero se emite JSON estricto en vez de HOCON. */
		public boolean json = false;
		/** Espacios por nivel de sangria. */
		public int sangria = 2;
		/** Comentario de cabecera (solo en estilo HOCON); admite varias lineas. */
		public String comentario = null;
	}

	@Override
	public List<String> claves(Hocon.Nodo nodo) {
		List<String> claves = new ArrayList<String>();
		if (nodo.interno instanceof Map) {
			for (Object k : ((Map<?, ?>) nodo.interno).keySet()) {
				claves.add(String.valueOf(k));
			}
		}
		return claves;
	}

	@Override
	public Hocon.Nodo obtener(Hocon.Nodo nodo, String clave) {
		Object hijo = null;
		if (nodo.interno instanceof Map) {
			hijo = ((Map<?, ?>) nodo.interno).get(clave);
		}
		return new Hocon.Nodo(hijo, this, nodo, clave);
	}

	@Override
	public int cantidadDeElementos(Hocon.Nodo nodo) {
		return nodo.interno instanceof List ? ((List<?>) nodo.interno).size() : -1;
	}

	@Override
	public Hocon.Nodo en(Hocon.Nodo nodo, int indice) {
		return new Hocon.Nodo(((List<?>) nodo.interno).get(indice), this, nodo.interno, Integer.toString(indice));
	}

	@Override
	@SuppressWarnings("unchecked")
	public Hocon.Nodo poner(Hocon.Nodo nodo, Object valor) {
		Object v = convertir(valor);
		nodo.interno = v;
		if (nodo.padre instanceof Hocon.Nodo) {
			asegurarMapa((Hocon.Nodo) nodo.padre).put(nodo.clave, v);
		} else if (nodo.padre instanceof List) {
			((List<Object>) nodo.padre).set(Integer.parseInt(nodo.clave), v);
		}
		return nodo;
	}

	@Override
	public String comoCadena(Hocon.Nodo nodo) {
		Object v = nodo.interno;
		if (v == null) {
			return null;
		}
		if (v instanceof Map || v instanceof List) {
			return Escritor.escribir(v, new Opciones());
		}
		return String.valueOf(v);
	}

	private static Object convertir(Object valor) {
		if (valor == null || valor instanceof String || valor instanceof Boolean || valor instanceof Long
				|| valor instanceof Double || valor instanceof Map || valor instanceof List
				|| valor instanceof BigInteger) {
			return valor;
		}
		if (valor instanceof Hocon.Nodo) {
			return ((Hocon.Nodo) valor).interno;
		}
		if (valor instanceof Integer || valor instanceof Short || valor instanceof Byte) {
			return Long.valueOf(((Number) valor).longValue());
		}
		if (valor instanceof Float) {
			return Double.valueOf(((Number) valor).doubleValue());
		}
		return String.valueOf(valor);
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Object> asegurarMapa(Hocon.Nodo nodo) {
		if (nodo.interno instanceof Map) {
			return (Map<String, Object>) nodo.interno;
		}
		Map<String, Object> mapa = new LinkedHashMap<String, Object>();
		nodo.interno = mapa;
		if (nodo.padre instanceof Hocon.Nodo) {
			asegurarMapa((Hocon.Nodo) nodo.padre).put(nodo.clave, mapa);
		}
		return mapa;
	}

	/** Valor sin resolver del arbol sintactico. */
	abstract static class Valor {
	}

	/** Campo de un objeto: ruta de claves, modo anexar (+=) y valor. */
	static final class Campo {
		final List<String> ruta;
		final boolean anexar;
		final Valor valor;

		Campo(List<String> ruta, boolean anexar, Valor valor) {
			this.ruta = ruta;
			this.anexar = anexar;
			this.valor = valor;
		}
	}

	/** Objeto sin resolver. */
	static final class VObjeto extends Valor {
		final List<Campo> campos = new ArrayList<Campo>();
	}

	/** Lista sin resolver. */
	static final class VLista extends Valor {
		final List<Valor> elementos = new ArrayList<Valor>();
	}

	/** Literal escalar con su texto original. */
	static final class VLiteral extends Valor {
		final Object valor;
		final String texto;
		final boolean espacio;

		VLiteral(Object valor, String texto, boolean espacio) {
			this.valor = valor;
			this.texto = texto;
			this.espacio = espacio;
		}
	}

	/** Sustitucion ${ruta} o ${?ruta}. */
	static final class VSust extends Valor {
		final List<String> ruta;
		final boolean opcional;
		final String lugar;

		VSust(List<String> ruta, boolean opcional, String lugar) {
			this.ruta = ruta;
			this.opcional = opcional;
			this.lugar = lugar;
		}

		String nombre() {
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < ruta.size(); i++) {
				if (i > 0) {
					sb.append('.');
				}
				sb.append(ruta.get(i));
			}
			return sb.toString();
		}
	}

	/** Concatenacion de varios valores. */
	static final class VConcat extends Valor {
		final List<Valor> partes;

		VConcat(List<Valor> partes) {
			this.partes = partes;
		}
	}

	static final char B = (char) 92;
	static final char Q = (char) 34;
	static final char LF = (char) 10;
	static final String TRIPLE = "" + Q + Q + Q;
	/** Caracteres que no pueden aparecer en texto sin comillas. */
	static final String PROHIBIDOS = "${}[]:=,+#^?!@*&" + (char) 96 + B + Q;

	/** Analizador sintactico de HOCON: produce un arbol sin resolver. */
	static final class Analizador {
		private final String t;
		private final int n;
		private final File base;
		private final List<String> pila;
		private final int profundidad;
		private int p = 0;

		Analizador(String texto, File base, List<String> pila, int profundidad) {
			this.t = texto == null ? "" : texto;
			this.n = this.t.length();
			this.base = base;
			this.pila = pila;
			this.profundidad = profundidad;
		}

		String lugar(int pos) {
			int linea = 1;
			int columna = 1;
			for (int i = 0; i < pos && i < n; i++) {
				if (t.charAt(i) == LF) {
					linea++;
					columna = 1;
				} else {
					columna++;
				}
			}
			return "linea " + linea + ", columna " + columna;
		}

		IllegalArgumentException error(String mensaje) {
			return error(mensaje, p);
		}

		IllegalArgumentException error(String mensaje, int pos) {
			return new IllegalArgumentException("Error HOCON en " + lugar(pos) + ": " + mensaje);
		}

		static boolean esEspacio(char c) {
			return c != LF && (Character.isWhitespace(c) || c == (char) 160 || c == (char) 0xFEFF);
		}

		/** Salta espacios horizontales y devuelve el texto saltado. */
		String saltarEspacios() {
			int ini = p;
			while (p < n && esEspacio(t.charAt(p))) {
				p++;
			}
			return t.substring(ini, p);
		}

		boolean enComentario() {
			return p < n && (t.charAt(p) == '#' || t.startsWith("//", p));
		}

		void saltarComentario() {
			if (enComentario()) {
				while (p < n && t.charAt(p) != LF) {
					p++;
				}
			}
		}

		/** Salta espacios, saltos de linea y comentarios. */
		void saltarTodo() {
			while (p < n) {
				char c = t.charAt(p);
				if (c == LF || esEspacio(c)) {
					p++;
				} else if (enComentario()) {
					saltarComentario();
				} else {
					break;
				}
			}
		}

		Valor analizarDocumento() {
			if (n > 0 && t.charAt(0) == (char) 0xFEFF) {
				p = 1;
			}
			saltarTodo();
			Valor raiz;
			if (p < n && t.charAt(p) == '{') {
				raiz = objeto();
			} else if (p < n && t.charAt(p) == '[') {
				raiz = lista();
			} else {
				VObjeto cuerpoRaiz = new VObjeto();
				cuerpo(cuerpoRaiz, (char) 0);
				return cuerpoRaiz;
			}
			saltarTodo();
			if (p < n) {
				throw error("contenido inesperado tras el valor raiz");
			}
			return raiz;
		}

		VObjeto objeto() {
			int ini = p;
			p++;
			VObjeto objeto = new VObjeto();
			cuerpo(objeto, '}');
			if (p >= n || t.charAt(p) != '}') {
				throw error("falta '}' para cerrar el objeto abierto", ini);
			}
			p++;
			return objeto;
		}

		VLista lista() {
			int ini = p;
			p++;
			VLista lista = new VLista();
			while (true) {
				saltarTodo();
				if (p >= n) {
					throw error("falta ']' para cerrar la lista abierta", ini);
				}
				char c = t.charAt(p);
				if (c == ']') {
					p++;
					return lista;
				}
				if (c == ',') {
					throw error("coma inesperada en la lista");
				}
				Valor v = valor();
				if (v == null) {
					throw error("elemento de lista no valido");
				}
				lista.elementos.add(v);
				saltarEspacios();
				saltarComentario();
				if (p >= n) {
					throw error("falta ']' para cerrar la lista abierta", ini);
				}
				c = t.charAt(p);
				if (c == ',') {
					p++;
				} else if (c != LF && c != ']') {
					throw error("se esperaba ',' o ']' tras el elemento");
				}
			}
		}

		/** Analiza los campos de un objeto hasta el cierre (sin consumirlo) o el fin del texto. */
		void cuerpo(VObjeto objeto, char cierre) {
			while (true) {
				saltarTodo();
				if (p >= n) {
					return;
				}
				char c = t.charAt(p);
				if (cierre != 0 && c == cierre) {
					return;
				}
				if (c == ',') {
					throw error("coma inesperada");
				}
				if (c == '}' || c == ']') {
					throw error("caracter inesperado '" + c + "'");
				}
				if (!incluirSiCorresponde(objeto)) {
					campo(objeto);
				}
				saltarEspacios();
				saltarComentario();
				if (p >= n) {
					return;
				}
				c = t.charAt(p);
				if (c == ',') {
					p++;
				} else if (c == LF || c == (char) 13) {
					continue;
				} else if (cierre != 0 && c == cierre) {
					return;
				} else {
					throw error("se esperaba ',' o un salto de linea tras el valor");
				}
			}
		}

		void campo(VObjeto objeto) {
			List<String> ruta = clave();
			boolean anexar = false;
			saltarEspacios();
			if (p >= n) {
				throw error("falta el valor de la clave");
			}
			char c = t.charAt(p);
			if (c == ':' || c == '=') {
				p++;
				saltarTodo();
			} else if (c == '+' && p + 1 < n && t.charAt(p + 1) == '=') {
				p += 2;
				anexar = true;
				saltarTodo();
			} else if (c != '{') {
				throw error("se esperaba ':', '=' o '{' tras la clave");
			}
			Valor v = valor();
			if (v == null) {
				throw error("falta el valor de la clave");
			}
			objeto.campos.add(new Campo(ruta, anexar, v));
		}

		/** Lee una expresion de ruta (clave) y devuelve sus segmentos. */
		List<String> clave() {
			List<String> ruta = new ArrayList<String>();
			StringBuilder seg = new StringBuilder();
			StringBuilder espera = new StringBuilder();
			boolean haySeg = false;
			while (p < n) {
				char c = t.charAt(p);
				if (c == Q) {
					if (haySeg) {
						seg.append(espera);
					}
					espera.setLength(0);
					seg.append(cadenaComillas());
					haySeg = true;
				} else if (c == '.') {
					if (!haySeg) {
						throw error("segmento vacio en la clave");
					}
					ruta.add(seg.toString());
					seg.setLength(0);
					espera.setLength(0);
					haySeg = false;
					p++;
				} else if (esEspacio(c)) {
					espera.append(c);
					p++;
				} else if (c == LF || c == (char) 13 || PROHIBIDOS.indexOf(c) >= 0 || t.startsWith("//", p)) {
					break;
				} else {
					if (haySeg) {
						seg.append(espera);
					}
					espera.setLength(0);
					seg.append(c);
					haySeg = true;
					p++;
				}
			}
			if (!haySeg) {
				throw error("se esperaba una clave");
			}
			ruta.add(seg.toString());
			return ruta;
		}

		boolean empiezaEnvoltura(int q) {
			return t.startsWith("file(", q) || t.startsWith("url(", q) || t.startsWith("classpath(", q) || t.startsWith("required(", q);
		}

		void esperar(char c) {
			saltarEspacios();
			if (p >= n || t.charAt(p) != c) {
				throw error("se esperaba '" + c + "'");
			}
			p++;
		}

		/** Lee una cadena entre comillas; el cursor esta en la comilla de apertura. */
		String cadenaComillas() {
			int inicio = p;
			p++;
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (p >= n) {
					throw error("cadena sin cerrar", inicio);
				}
				char c = t.charAt(p);
				if (c == Q) {
					p++;
					return sb.toString();
				}
				if (c == LF) {
					throw error("cadena sin cerrar", inicio);
				}
				if (c != B) {
					sb.append(c);
					p++;
					continue;
				}
				p++;
				if (p >= n) {
					throw error("cadena sin cerrar", inicio);
				}
				char e = t.charAt(p);
				if (e == Q || e == B || e == '/') {
					sb.append(e);
				} else if (e == 'n') {
					sb.append(LF);
				} else if (e == 'r') {
					sb.append((char) 13);
				} else if (e == 't') {
					sb.append((char) 9);
				} else if (e == 'b') {
					sb.append((char) 8);
				} else if (e == 'f') {
					sb.append((char) 12);
				} else if (e == 'u') {
					if (p + 4 >= n) {
						throw error("escape unicode incompleto", p);
					}
					try {
						sb.append((char) Integer.parseInt(t.substring(p + 1, p + 5), 16));
					} catch (NumberFormatException ex) {
						throw error("escape unicode invalido", p);
					}
					p += 4;
				} else {
					throw error("escape invalido en la cadena", p - 1);
				}
				p++;
			}
		}

		/** Procesa una directiva include si el cursor esta sobre una. */
		boolean incluirSiCorresponde(VObjeto objeto) {
			if (!t.startsWith("include", p)) {
				return false;
			}
			int q = p + 7;
			if (q >= n || !esEspacio(t.charAt(q))) {
				return false;
			}
			while (q < n && esEspacio(t.charAt(q))) {
				q++;
			}
			if (q >= n || !(t.charAt(q) == Q || empiezaEnvoltura(q))) {
				return false;
			}
			int inicio = p;
			p = q;
			boolean requerido = false;
			String tipo = null;
			int abiertos = 0;
			if (t.startsWith("required(", p)) {
				requerido = true;
				p += 9;
				abiertos++;
				saltarEspacios();
			}
			String[] tipos = new String[] { "file", "url", "classpath" };
			for (String k : tipos) {
				if (t.startsWith(k + "(", p)) {
					tipo = k;
					p += k.length() + 1;
					abiertos++;
					saltarEspacios();
					break;
				}
			}
			if (p >= n || t.charAt(p) != Q) {
				throw error("se esperaba una cadena con el nombre del include");
			}
			String nombre = cadenaComillas();
			for (int i = 0; i < abiertos; i++) {
				esperar(')');
			}
			incluir(objeto, nombre, tipo, requerido, inicio);
			return true;
		}

		/** Carga el recurso incluido y anade sus campos al objeto actual. */
		void incluir(VObjeto objeto, String nombre, String tipo, boolean requerido, int inicio) {
			if (profundidad >= 50) {
				throw error("include demasiado profundo", inicio);
			}
			String[] nombres;
			if (nombre.endsWith(".conf") || nombre.endsWith(".json") || nombre.endsWith(".properties")) {
				nombres = new String[] { nombre };
			} else {
				nombres = new String[] { nombre + ".properties", nombre + ".json", nombre + ".conf" };
			}
			boolean alguno = false;
			for (String nom : nombres) {
				String[] ident = new String[2];
				String texto = obtenerTexto(tipo, nom, ident);
				if (texto == null) {
					continue;
				}
				alguno = true;
				if (pila.contains(ident[0])) {
					throw error("include circular: " + ident[0], inicio);
				}
				List<String> nuevaPila = new ArrayList<String>(pila);
				nuevaPila.add(ident[0]);
				VObjeto incluido;
				if (nom.endsWith(".properties")) {
					incluido = desdePropiedades(texto, inicio);
				} else {
					File nb = ident[1] == null ? null : new File(ident[1]);
					Valor raiz;
					try {
						raiz = new Analizador(texto, nb, nuevaPila, profundidad + 1).analizarDocumento();
					} catch (IllegalArgumentException e) {
						throw error("en el include " + nom + ": " + e.getMessage(), inicio);
					}
					if (!(raiz instanceof VObjeto)) {
						throw error("el include debe contener un objeto", inicio);
					}
					incluido = (VObjeto) raiz;
				}
				objeto.campos.addAll(incluido.campos);
			}
			if (!alguno && requerido) {
				throw error("include requerido no encontrado: " + nombre, inicio);
			}
		}

		VObjeto desdePropiedades(String texto, int inicio) {
			Properties props = new Properties();
			try {
				props.load(new StringReader(texto));
			} catch (IOException e) {
				throw error("propiedades invalidas: " + e.getMessage(), inicio);
			}
			List<String> claves = new ArrayList<String>(props.stringPropertyNames());
			Collections.sort(claves);
			VObjeto res = new VObjeto();
			for (String k : claves) {
				List<String> ruta = new ArrayList<String>();
				int ini = 0;
				int punto;
				while ((punto = k.indexOf('.', ini)) >= 0) {
					ruta.add(k.substring(ini, punto));
					ini = punto + 1;
				}
				ruta.add(k.substring(ini));
				String v = props.getProperty(k);
				res.campos.add(new Campo(ruta, false, new VLiteral(v, v, false)));
			}
			return res;
		}

		/** Lee un flujo completo como UTF-8 y lo cierra. */
		static String leerFlujo(InputStream in) throws IOException {
			try {
				java.io.ByteArrayOutputStream sal = new java.io.ByteArrayOutputStream();
				byte[] buf = new byte[4096];
				int k;
				while ((k = in.read(buf)) >= 0) {
					sal.write(buf, 0, k);
				}
				return new String(sal.toByteArray(), StandardCharsets.UTF_8);
			} finally {
				in.close();
			}
		}

		String desdeClasspath(String nombre, String[] ident) throws IOException {
			String recurso = nombre.startsWith("/") ? nombre.substring(1) : nombre;
			InputStream in = null;
			ClassLoader cl = Thread.currentThread().getContextClassLoader();
			if (cl != null) {
				in = cl.getResourceAsStream(recurso);
			}
			if (in == null && HoconPuro.class.getClassLoader() != null) {
				in = HoconPuro.class.getClassLoader().getResourceAsStream(recurso);
			}
			if (in == null) {
				return null;
			}
			ident[0] = "classpath:" + recurso;
			ident[1] = null;
			return leerFlujo(in);
		}

		/** Obtiene el texto de un include; devuelve null si no existe. */
		String obtenerTexto(String tipo, String nombre, String[] ident) {
			try {
				if ("classpath".equals(tipo)) {
					return desdeClasspath(nombre, ident);
				}
				if ("url".equals(tipo) || nombre.startsWith("http:") || nombre.startsWith("https:") || nombre.startsWith("file:")) {
					URL url = new URL(nombre);
					URLConnection con = url.openConnection();
					con.setConnectTimeout(5000);
					con.setReadTimeout(5000);
					ident[0] = url.toString();
					ident[1] = null;
					return leerFlujo(con.getInputStream());
				}
				File f = new File(nombre);
				if (!f.isAbsolute() && base != null) {
					File dir = base.isDirectory() ? base : base.getParentFile();
					if (dir != null) {
						f = new File(dir, nombre);
					}
				}
				if (f.isFile()) {
					File canonico = f.getCanonicalFile();
					ident[0] = canonico.getPath();
					File padre = canonico.getParentFile();
					ident[1] = padre == null ? null : padre.getPath();
					return new String(Files.readAllBytes(canonico.toPath()), StandardCharsets.UTF_8);
				}
				if (tipo == null) {
					return desdeClasspath(nombre, ident);
				}
				return null;
			} catch (IOException e) {
				return null;
			}
		}

		boolean enFin() {
			char c = t.charAt(p);
			return c == LF || c == ',' || c == '}' || c == ']' || c == '#' || t.startsWith("//", p);
		}

		/** Lee un valor, que puede ser una concatenacion de varias partes. Devuelve null si no hay ninguna. */
		Valor valor() {
			List<Valor> partes = new ArrayList<Valor>();
			while (true) {
				String hueco = saltarEspacios();
				if (p >= n || enFin()) {
					break;
				}
				if (!partes.isEmpty() && hueco.length() > 0) {
					partes.add(new VLiteral(" ", " ", true));
				}
				partes.add(parte());
			}
			if (partes.isEmpty()) {
				return null;
			}
			if (partes.size() == 1) {
				return partes.get(0);
			}
			return new VConcat(partes);
		}

		Valor parte() {
			char c = t.charAt(p);
			if (c == '{') {
				return objeto();
			}
			if (c == '[') {
				return lista();
			}
			if (c == Q) {
				return cadena();
			}
			if (c == '$' && t.startsWith("${", p)) {
				return sustitucion();
			}
			return token();
		}

		/** Lee una cadena entre comillas simples o triples. */
		Valor cadena() {
			if (t.startsWith(TRIPLE, p)) {
				int ini = p + 3;
				int fin = t.indexOf(TRIPLE, ini);
				if (fin < 0) {
					throw error("cadena de comillas triples sin cerrar");
				}
				while (fin + 3 < n && t.charAt(fin + 3) == Q) {
					fin++;
				}
				String s = t.substring(ini, fin);
				p = fin + 3;
				return new VLiteral(s, s, false);
			}
			String s = cadenaComillas();
			return new VLiteral(s, s, false);
		}

		/** Lee una sustitucion con la forma dolar-llave o dolar-llave-interrogacion. */
		Valor sustitucion() {
			int inicio = p;
			p += 2;
			boolean opcional = false;
			if (p < n && t.charAt(p) == '?') {
				opcional = true;
				p++;
			}
			saltarEspacios();
			List<String> ruta = clave();
			esperar('}');
			return new VSust(ruta, opcional, lugar(inicio));
		}

		/** Lee un texto sin comillas: booleano, nulo, numero o cadena. */
		Valor token() {
			int inicio = p;
			StringBuilder sb = new StringBuilder();
			while (p < n) {
				char c = t.charAt(p);
				if (esEspacio(c) || c == LF || t.startsWith("//", p)) {
					break;
				}
				if (PROHIBIDOS.indexOf(c) >= 0 && !(c == '+' && permiteMas(sb))) {
					break;
				}
				sb.append(c);
				p++;
			}
			if (p == inicio) {
				throw error("caracter inesperado '" + t.charAt(p) + "'");
			}
			String s = sb.toString();
			if (s.equals("true")) {
				return new VLiteral(Boolean.TRUE, s, false);
			}
			if (s.equals("false")) {
				return new VLiteral(Boolean.FALSE, s, false);
			}
			if (s.equals("null")) {
				return new VLiteral(null, s, false);
			}
			Object num = numero(s);
			return new VLiteral(num != null ? num : s, s, false);
		}

		/** Indica si un signo mas es parte del exponente de un numero. */
		static boolean permiteMas(StringBuilder sb) {
			int l = sb.length();
			if (l < 2 || (sb.charAt(l - 1) != 'e' && sb.charAt(l - 1) != 'E')) {
				return false;
			}
			boolean digito = false;
			for (int i = 0; i < l - 1; i++) {
				char c = sb.charAt(i);
				if (c >= '0' && c <= '9') {
					digito = true;
				} else if (c != '.' && c != '-') {
					return false;
				}
			}
			return digito;
		}

		/** Intenta interpretar un texto como numero; devuelve null si no lo es. */
		static Object numero(String s) {
			char c0 = s.charAt(0);
			if (!(c0 >= '0' && c0 <= '9') && c0 != '-') {
				return null;
			}
			boolean entero = true;
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if ("0123456789eE+-.".indexOf(c) < 0) {
					return null;
				}
				if (c == '.' || c == 'e' || c == 'E') {
					entero = false;
				}
			}
			try {
				if (entero) {
					try {
						return Long.valueOf(Long.parseLong(s));
					} catch (NumberFormatException e) {
						return new BigInteger(s);
					}
				}
				return Double.valueOf(Double.parseDouble(s));
			} catch (NumberFormatException e) {
				return null;
			}
		}
	}

	/** Resuelve sustituciones, concatenaciones y fusiones de un arbol sintactico. */
	static final class Resolutor {
		static final Object INDEFINIDO = new Object();
		static final List<String> SIN_RUTA = Collections.emptyList();

		/** Capa objeto: asocia cada clave con su lista ordenada de capas. */
		static final class CObjeto {
			final LinkedHashMap<String, List<Object>> hijos = new LinkedHashMap<String, List<Object>>();
		}

		/** Valor ya evaluado que actua como capa (resultado de una sustitucion). */
		static final class Fijo {
			final Object valor;

			Fijo(Object valor) {
				this.valor = valor;
			}
		}

		final Valor raiz;
		final List<Object> capasRaiz = new ArrayList<Object>();
		final List<Valor> pila = new ArrayList<Valor>();

		Resolutor(Valor raiz) {
			this.raiz = raiz;
		}

		Object resolverRaiz() {
			if (raiz instanceof VObjeto) {
				capasRaiz.add(construir((VObjeto) raiz, SIN_RUTA));
				Object r = evaluarCapas(capasRaiz, false);
				return r == INDEFINIDO ? new LinkedHashMap<String, Object>() : r;
			}
			Object r = evaluarValor(raiz);
			return r == INDEFINIDO ? null : r;
		}

		CObjeto construir(VObjeto objeto, List<String> prefijo) {
			CObjeto destino = new CObjeto();
			for (Campo campo : objeto.campos) {
				incorporar(destino, prefijo, campo);
			}
			return destino;
		}

		List<Object> capasDe(CObjeto o, String clave) {
			List<Object> l = o.hijos.get(clave);
			if (l == null) {
				l = new ArrayList<Object>();
				o.hijos.put(clave, l);
			}
			return l;
		}

		/** Devuelve el objeto superior de la clave, creando una capa objeto nueva si hace falta. */
		CObjeto objetoSuperior(CObjeto padre, String clave) {
			List<Object> capas = capasDe(padre, clave);
			if (!capas.isEmpty() && capas.get(capas.size() - 1) instanceof CObjeto) {
				return (CObjeto) capas.get(capas.size() - 1);
			}
			CObjeto nuevo = new CObjeto();
			capas.add(nuevo);
			return nuevo;
		}

		/** Incorpora un campo (con su ruta de puntos) en la capa objeto de destino. */
		void incorporar(CObjeto destino, List<String> prefijo, Campo campo) {
			CObjeto actual = destino;
			List<String> abs = new ArrayList<String>(prefijo);
			List<String> ruta = campo.ruta;
			for (int i = 0; i < ruta.size() - 1; i++) {
				abs.add(ruta.get(i));
				actual = objetoSuperior(actual, ruta.get(i));
			}
			String ultima = ruta.get(ruta.size() - 1);
			abs.add(ultima);
			Valor v = campo.valor;
			if (campo.anexar) {
				VLista l = new VLista();
				l.elementos.add(v);
				List<Valor> ps = new ArrayList<Valor>();
				ps.add(new VSust(new ArrayList<String>(abs), true, ""));
				ps.add(l);
				v = new VConcat(ps);
			}
			List<Object> capas = capasDe(actual, ultima);
			if (v instanceof VObjeto) {
				CObjeto tope = null;
				if (!capas.isEmpty() && capas.get(capas.size() - 1) instanceof CObjeto) {
					tope = (CObjeto) capas.get(capas.size() - 1);
				} else {
					tope = new CObjeto();
					capas.add(tope);
				}
				for (Campo c : ((VObjeto) v).campos) {
					incorporar(tope, abs, c);
				}
			} else {
				capas.add(v);
			}
		}

		RuntimeException ciclo(Valor v) {
			String nombre = v instanceof VSust ? " en ${" + ((VSust) v).nombre() + "}" : "";
			return new IllegalArgumentException("Ciclo de sustituciones detectado" + nombre);
		}

		boolean enPila(Object capa) {
			for (int i = 0; i < pila.size(); i++) {
				if (pila.get(i) == capa) {
					return true;
				}
			}
			return false;
		}

		/** Indica si una concatenacion contiene, directa o indirectamente, el valor dado como parte. */
		static boolean contiene(Valor contenedor, Valor buscado) {
			if (!(contenedor instanceof VConcat)) {
				return false;
			}
			for (Valor p : ((VConcat) contenedor).partes) {
				if (p == buscado || contiene(p, buscado)) {
					return true;
				}
			}
			return false;
		}

		/** Cantidad de capas visibles: las que estan por debajo de la capa que se evalua (autorreferencia). */
		int limiteAuto(List<Object> capas) {
			if (pila.isEmpty()) {
				return capas.size();
			}
			Valor tope = pila.get(pila.size() - 1);
			for (int i = 0; i < capas.size(); i++) {
				Object c = capas.get(i);
				if (c instanceof Valor && enPila(c)) {
					if (c == tope || contiene((Valor) c, tope)) {
						return i;
					}
					throw ciclo((Valor) c);
				}
			}
			return capas.size();
		}

		/** Capas del hijo "clave" a partir de las capas de un objeto. */
		@SuppressWarnings("unchecked")
		List<Object> descender(List<Object> capas, String clave) {
			int lim = limiteAuto(capas);
			List<Object> sal = new ArrayList<Object>();
			for (int i = 0; i < lim; i++) {
				Object c = capas.get(i);
				if (c instanceof CObjeto) {
					List<Object> h = ((CObjeto) c).hijos.get(clave);
					if (h != null) {
						sal.addAll(h);
					}
				} else if (c instanceof VLiteral || c instanceof VLista) {
					sal.clear();
				} else {
					Object r = c instanceof Fijo ? ((Fijo) c).valor : evaluarMarcado((Valor) c);
					if (r instanceof Map) {
						Map<String, Object> m = (Map<String, Object>) r;
						if (m.containsKey(clave)) {
							sal.add(new Fijo(m.get(clave)));
						}
					} else if (r != INDEFINIDO) {
						sal.clear();
					}
				}
			}
			return sal;
		}

		/** Evalua una lista de capas: gana la capa superior; los objetos se fusionan. */
		@SuppressWarnings("unchecked")
		Object evaluarCapas(List<Object> capas, boolean restringir) {
			int lim = restringir ? limiteAuto(capas) : capas.size();
			List<Map<String, Object>> aportes = new ArrayList<Map<String, Object>>();
			for (int i = lim - 1; i >= 0; i--) {
				Object c = capas.get(i);
				Object r;
				if (c instanceof CObjeto) {
					r = evaluarObjeto((CObjeto) c);
				} else if (c instanceof Fijo) {
					r = ((Fijo) c).valor;
				} else {
					r = evaluarMarcado((Valor) c);
				}
				if (r == INDEFINIDO) {
					continue;
				}
				if (r instanceof Map) {
					aportes.add((Map<String, Object>) r);
					continue;
				}
				if (aportes.isEmpty()) {
					return r;
				}
				break;
			}
			if (aportes.isEmpty()) {
				return INDEFINIDO;
			}
			Map<String, Object> res = new LinkedHashMap<String, Object>();
			for (int i = aportes.size() - 1; i >= 0; i--) {
				fusionarEn(res, aportes.get(i));
			}
			return res;
		}

		Map<String, Object> evaluarObjeto(CObjeto o) {
			Map<String, Object> m = new LinkedHashMap<String, Object>();
			for (Map.Entry<String, List<Object>> e : o.hijos.entrySet()) {
				Object r = evaluarCapas(e.getValue(), false);
				if (r != INDEFINIDO) {
					m.put(e.getKey(), r);
				}
			}
			return m;
		}

		/** Fusion profunda: los valores de origen ganan sobre los de destino. */
		@SuppressWarnings("unchecked")
		static void fusionarEn(Map<String, Object> destino, Map<String, Object> origen) {
			for (Map.Entry<String, Object> e : origen.entrySet()) {
				Object previo = destino.get(e.getKey());
				Object nuevo = e.getValue();
				if (previo instanceof Map && nuevo instanceof Map) {
					Map<String, Object> m = new LinkedHashMap<String, Object>((Map<String, Object>) previo);
					fusionarEn(m, (Map<String, Object>) nuevo);
					destino.put(e.getKey(), m);
				} else {
					destino.put(e.getKey(), nuevo);
				}
			}
		}

		Object evaluarMarcado(Valor v) {
			if (enPila(v)) {
				throw ciclo(v);
			}
			pila.add(v);
			try {
				return evaluarValor(v);
			} finally {
				pila.remove(pila.size() - 1);
			}
		}

		/** Evalua un valor sin resolver a su valor final. */
		Object evaluarValor(Valor v) {
			if (v instanceof VLiteral) {
				return ((VLiteral) v).valor;
			}
			if (v instanceof VLista) {
				List<Object> sal = new ArrayList<Object>();
				for (Valor e : ((VLista) v).elementos) {
					Object r = evaluarValor(e);
					if (r != INDEFINIDO) {
						sal.add(r);
					}
				}
				return sal;
			}
			if (v instanceof VObjeto) {
				List<Object> capas = new ArrayList<Object>();
				capas.add(construir((VObjeto) v, SIN_RUTA));
				Object r = evaluarCapas(capas, false);
				return r == INDEFINIDO ? new LinkedHashMap<String, Object>() : r;
			}
			if (v instanceof VSust) {
				return resolverSust((VSust) v);
			}
			return concatenar((VConcat) v);
		}

		/** Resuelve una sustitucion contra la raiz; si no existe, prueba el entorno. */
		Object resolverSust(VSust s) {
			List<Object> capas = new ArrayList<Object>(capasRaiz);
			for (String clave : s.ruta) {
				capas = descender(capas, clave);
				if (capas.isEmpty()) {
					break;
				}
			}
			Object r = capas.isEmpty() ? INDEFINIDO : evaluarCapas(capas, true);
			if (r == INDEFINIDO) {
				String entorno = System.getenv(s.nombre());
				if (entorno != null) {
					r = entorno;
				}
			}
			if (r == INDEFINIDO) {
				if (s.opcional) {
					return INDEFINIDO;
				}
				throw new IllegalArgumentException("Error HOCON en " + s.lugar + ": no se pudo resolver ${" + s.nombre() + "}");
			}
			return copiar(r);
		}

		/** Evalua una concatenacion: objetos se fusionan, listas se unen y escalares se unen como texto. */
		Object concatenar(VConcat c) {
			List<Object> valores = new ArrayList<Object>();
			List<String> textos = new ArrayList<String>();
			List<Boolean> espacios = new ArrayList<Boolean>();
			int reales = 0;
			for (Valor parte : c.partes) {
				if (parte instanceof VLiteral && ((VLiteral) parte).espacio) {
					valores.add(((VLiteral) parte).valor);
					textos.add(((VLiteral) parte).texto);
					espacios.add(Boolean.TRUE);
					continue;
				}
				Object r;
				if (parte instanceof VSust || parte instanceof VConcat) {
					r = evaluarMarcado(parte);
				} else {
					r = evaluarValor(parte);
				}
				if (r == INDEFINIDO) {
					continue;
				}
				valores.add(r);
				textos.add(parte instanceof VLiteral ? ((VLiteral) parte).texto : null);
				espacios.add(Boolean.FALSE);
				reales++;
			}
			if (reales == 0) {
				return INDEFINIDO;
			}
			int mapas = 0;
			int listas = 0;
			for (int i = 0; i < valores.size(); i++) {
				if (espacios.get(i).booleanValue()) {
					continue;
				}
				if (valores.get(i) instanceof Map) {
					mapas++;
				} else if (valores.get(i) instanceof List) {
					listas++;
				}
			}
			if (reales == 1) {
				for (int i = 0; i < valores.size(); i++) {
					if (!espacios.get(i).booleanValue()) {
						return valores.get(i);
					}
				}
			}
			return unir(valores, textos, espacios, reales, mapas, listas);
		}

		@SuppressWarnings("unchecked")
		Object unir(List<Object> valores, List<String> textos, List<Boolean> espacios, int reales, int mapas, int listas) {
			if (mapas == reales) {
				Map<String, Object> m = new LinkedHashMap<String, Object>();
				for (int i = 0; i < valores.size(); i++) {
					if (!espacios.get(i).booleanValue()) {
						fusionarEn(m, (Map<String, Object>) valores.get(i));
					}
				}
				return m;
			}
			if (listas == reales) {
				List<Object> l = new ArrayList<Object>();
				for (int i = 0; i < valores.size(); i++) {
					if (!espacios.get(i).booleanValue()) {
						l.addAll((List<Object>) valores.get(i));
					}
				}
				return l;
			}
			if (mapas > 0 || listas > 0) {
				throw new IllegalArgumentException("Error HOCON: no se pueden concatenar objetos o listas con otros tipos de valor");
			}
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < valores.size(); i++) {
				Object v = valores.get(i);
				if (textos.get(i) != null) {
					sb.append(textos.get(i));
				} else if (v == null) {
					sb.append("null");
				} else {
					sb.append(String.valueOf(v));
				}
			}
			return sb.toString();
		}

		/** Copia profunda de mapas y listas. */
		@SuppressWarnings("unchecked")
		static Object copiar(Object o) {
			if (o instanceof Map) {
				Map<String, Object> m = new LinkedHashMap<String, Object>();
				for (Map.Entry<String, Object> e : ((Map<String, Object>) o).entrySet()) {
					m.put(e.getKey(), copiar(e.getValue()));
				}
				return m;
			}
			if (o instanceof List) {
				List<Object> l = new ArrayList<Object>();
				for (Object e : (List<Object>) o) {
					l.add(copiar(e));
				}
				return l;
			}
			return o;
		}
	}

	/** Escritor de HOCON o de JSON estricto, controlado por {@link Opciones}. */
	static final class Escritor {
		private static final char B = (char) 92;
		private static final char Q = (char) 34;
		private static final char LF = (char) 10;

		static String escribir(Object raiz, Opciones opciones) {
			Opciones o = opciones != null ? opciones : new Opciones();
			StringBuilder sb = new StringBuilder();
			if (o.json) {
				escribirJson(sb, raiz, 0, o);
				sb.append(LF);
				return sb.toString();
			}
			if (o.comentario != null) {
				for (String linea : o.comentario.split(String.valueOf(LF), -1)) {
					sb.append("# ").append(linea).append(LF);
				}
			}
			if (raiz instanceof Map) {
				escribirCuerpo(sb, (Map<?, ?>) raiz, 0, o);
			} else if (raiz != null) {
				sb.append(enLinea(raiz)).append(LF);
			}
			return sb.toString();
		}

		private static void sangria(StringBuilder sb, int nivel, Opciones o) {
			int total = nivel * Math.max(o.sangria, 0);
			for (int i = 0; i < total; i++) {
				sb.append(' ');
			}
		}

		private static void escribirCuerpo(StringBuilder sb, Map<?, ?> mapa, int nivel, Opciones o) {
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				sangria(sb, nivel, o);
				sb.append(clave(String.valueOf(e.getKey())));
				Object v = e.getValue();
				if (v instanceof Map && !((Map<?, ?>) v).isEmpty()) {
					sb.append(" {").append(LF);
					escribirCuerpo(sb, (Map<?, ?>) v, nivel + 1, o);
					sangria(sb, nivel, o);
					sb.append('}').append(LF);
				} else {
					sb.append(" = ").append(enLinea(v)).append(LF);
				}
			}
		}

		private static String enLinea(Object v) {
			if (v == null) {
				return "null";
			}
			if (v instanceof String) {
				return comillas((String) v);
			}
			if (v instanceof Map) {
				Map<?, ?> m = (Map<?, ?>) v;
				if (m.isEmpty()) {
					return "{}";
				}
				StringBuilder sb = new StringBuilder("{ ");
				boolean primero = true;
				for (Map.Entry<?, ?> e : m.entrySet()) {
					if (!primero) {
						sb.append(", ");
					}
					primero = false;
					sb.append(clave(String.valueOf(e.getKey()))).append(" = ").append(enLinea(e.getValue()));
				}
				return sb.append(" }").toString();
			}
			if (v instanceof List) {
				StringBuilder sb = new StringBuilder("[");
				boolean primero = true;
				for (Object o : (List<?>) v) {
					if (!primero) {
						sb.append(", ");
					}
					primero = false;
					sb.append(enLinea(o));
				}
				return sb.append(']').toString();
			}
			if (v instanceof Double || v instanceof Float) {
				double d = ((Number) v).doubleValue();
				if (Double.isNaN(d) || Double.isInfinite(d)) {
					return comillas(String.valueOf(v));
				}
			}
			if (v instanceof Number || v instanceof Boolean) {
				return String.valueOf(v);
			}
			return comillas(String.valueOf(v));
		}

		private static void escribirJson(StringBuilder sb, Object v, int nivel, Opciones o) {
			boolean bonito = o.sangria > 0;
			if (v instanceof Map) {
				Map<?, ?> m = (Map<?, ?>) v;
				if (m.isEmpty()) {
					sb.append("{}");
					return;
				}
				sb.append('{');
				boolean primero = true;
				for (Map.Entry<?, ?> e : m.entrySet()) {
					if (!primero) {
						sb.append(',');
					}
					primero = false;
					if (bonito) {
						sb.append(LF);
						sangria(sb, nivel + 1, o);
					}
					sb.append(comillas(String.valueOf(e.getKey()))).append(bonito ? ": " : ":");
					escribirJson(sb, e.getValue(), nivel + 1, o);
				}
				if (bonito) {
					sb.append(LF);
					sangria(sb, nivel, o);
				}
				sb.append('}');
			} else if (v instanceof List) {
				List<?> l = (List<?>) v;
				if (l.isEmpty()) {
					sb.append("[]");
					return;
				}
				sb.append('[');
				boolean primero = true;
				for (Object x : l) {
					if (!primero) {
						sb.append(',');
					}
					primero = false;
					if (bonito) {
						sb.append(LF);
						sangria(sb, nivel + 1, o);
					}
					escribirJson(sb, x, nivel + 1, o);
				}
				if (bonito) {
					sb.append(LF);
					sangria(sb, nivel, o);
				}
				sb.append(']');
			} else {
				sb.append(enLinea(v));
			}
		}

		private static String clave(String k) {
			boolean simple = !k.isEmpty();
			for (int i = 0; simple && i < k.length(); i++) {
				char c = k.charAt(i);
				simple = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-';
			}
			return simple ? k : comillas(k);
		}

		private static String comillas(String s) {
			StringBuilder sb = new StringBuilder();
			sb.append(Q);
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if (c == Q || c == B) {
					sb.append(B).append(c);
				} else if (c == LF) {
					sb.append(B).append('n');
				} else if (c == (char) 13) {
					sb.append(B).append('r');
				} else if (c == (char) 9) {
					sb.append(B).append('t');
				} else if (c < 32) {
					sb.append(B).append('u').append(String.format("%04x", Integer.valueOf(c)));
				} else {
					sb.append(c);
				}
			}
			sb.append(Q);
			return sb.toString();
		}
	}
}
