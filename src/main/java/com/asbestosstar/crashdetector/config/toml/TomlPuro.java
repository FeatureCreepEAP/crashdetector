package com.asbestosstar.crashdetector.config.toml;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Motor TOML en Java puro (sin dependencias, compatible con Java 8).
 * Es la opcion de menor prioridad. Representacion interna: Map (tablas),
 * List (arreglos), String, Long, Double, Boolean y FechaHora (fechas TOML
 * conservadas como texto).
 */
@SuppressWarnings("unchecked")
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaTomlPuro" })
public class TomlPuro implements Toml.Motor {

	static final char BARRA = (char) 92;
	static final char Q = (char) 34;
	static final char APOS = (char) 39;
	static final char LF = (char) 10;
	static final char CR = (char) 13;
	static final char TAB = (char) 9;
	static final String TRES_Q = "" + Q + Q + Q;
	static final String TRES_A = "" + APOS + APOS + APOS;

	@Override
	public String nombre() {
		return "toml-puro";
	}

	@Override
	public Toml.Nodo leer(String texto) {
		try {
			if (texto == null) {
				throw new IllegalArgumentException("Texto TOML nulo");
			}
			return new Toml.Nodo(new Lector(texto).leerDocumento(), this);
		} catch (RuntimeException e) {
			throw new IllegalStateException("No se pudo leer TOML: " + e.getMessage(), e);
		}
	}

	@Override
	public Toml.Nodo crearObjeto() {
		return new Toml.Nodo(new LinkedHashMap<String, Object>(), this);
	}

	@Override
	public Toml.Nodo crearArreglo() {
		return new Toml.Nodo(new ArrayList<Object>(), this);
	}

	@Override
	public String escribir(Toml.Nodo nodo) {
		try {
			Object v = nodo.interno;
			if (v instanceof List) {
				Map<String, Object> envoltorio = new LinkedHashMap<String, Object>();
				envoltorio.put("list", v);
				v = envoltorio;
			}
			if (v instanceof Map) {
				StringBuilder sb = new StringBuilder();
				Escritor.escribirTabla(sb, (Map<?, ?>) v, "");
				return sb.toString();
			}
			return String.valueOf(v);
		} catch (RuntimeException e) {
			throw new IllegalStateException("No se pudo escribir TOML", e);
		}
	}

	@Override
	public boolean esObjeto(Toml.Nodo nodo) {
		return nodo.interno instanceof Map;
	}

	@Override
	public boolean esArreglo(Toml.Nodo nodo) {
		return nodo.interno instanceof List;
	}

	@Override
	public List<String> claves(Toml.Nodo objeto) {
		List<String> salida = new ArrayList<String>();
		if (objeto.interno instanceof Map) {
			for (Object k : ((Map<?, ?>) objeto.interno).keySet()) {
				salida.add(String.valueOf(k));
			}
		}
		return salida;
	}

	@Override
	public Toml.Nodo obtener(Toml.Nodo actual, String nombre) {
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<String, Object> mapa = (Map<String, Object>) actual.interno;
		Object valor = mapa.get(nombre);
		if (valor == null) {
			valor = new LinkedHashMap<String, Object>();
			mapa.put(nombre, valor);
		}
		return new Toml.Nodo(valor, this, mapa, nombre, null);
	}

	@Override
	public boolean eliminar(Toml.Nodo actual, String nombre) {
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<String, Object> mapa = (Map<String, Object>) actual.interno;
		boolean existia = mapa.containsKey(nombre);
		mapa.remove(nombre);
		return existia;
	}

	@Override
	public Toml.Nodo poner(Toml.Nodo actual, Object valor) {
		Object nuevo = valor instanceof Toml.Nodo ? ((Toml.Nodo) valor).interno : valor;
		actual.interno = nuevo;
		actualizarPadre(actual, nuevo);
		return actual;
	}

	@Override
	public Toml.Nodo agregar(Toml.Nodo actual, Object valor) {
		if (!(actual.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<Object> lista = (List<Object>) actual.interno;
		Object nuevo = valor instanceof Toml.Nodo ? ((Toml.Nodo) valor).interno : valor;
		lista.add(nuevo);
		return new Toml.Nodo(nuevo, this, lista, null, lista.size() - 1);
	}

	@Override
	public Toml.Nodo agregarNodo(Toml.Nodo actual, Toml.Nodo valorNodo) {
		return agregar(actual, valorNodo.interno);
	}

	@Override
	public int tamano(Toml.Nodo arreglo) {
		if (arreglo.interno instanceof List) {
			return ((List<?>) arreglo.interno).size();
		}
		if (arreglo.interno instanceof Map) {
			return ((Map<?, ?>) arreglo.interno).size();
		}
		return 0;
	}

	@Override
	public Toml.Nodo en(Toml.Nodo arreglo, int indice) {
		if (!(arreglo.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<?> lista = (List<?>) arreglo.interno;
		return new Toml.Nodo(lista.get(indice), this, lista, null, indice);
	}

	@Override
	public String comoCadena(Toml.Nodo nodo) {
		return String.valueOf(nodo.interno);
	}

	@Override
	public int comoEntero(Toml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).intValue();
		}
		return Integer.parseInt(String.valueOf(nodo.interno).trim());
	}

	@Override
	public long comoLargo(Toml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).longValue();
		}
		return Long.parseLong(String.valueOf(nodo.interno).trim());
	}

	@Override
	public boolean comoBooleano(Toml.Nodo nodo) {
		if (nodo.interno instanceof Boolean) {
			return ((Boolean) nodo.interno).booleanValue();
		}
		return Boolean.parseBoolean(String.valueOf(nodo.interno).trim());
	}

	@Override
	public double comoDouble(Toml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).doubleValue();
		}
		return Double.parseDouble(String.valueOf(nodo.interno).trim());
	}

	private void actualizarPadre(Toml.Nodo nodo, Object valor) {
		if (nodo.padre instanceof Map && nodo.claveEnPadre != null) {
			((Map<String, Object>) nodo.padre).put(nodo.claveEnPadre, valor);
		} else if (nodo.padre instanceof List && nodo.indiceEnPadre != null) {
			((List<Object>) nodo.padre).set(nodo.indiceEnPadre, valor);
		}
	}

	/** Fecha u hora TOML conservada como texto. */
	public static final class FechaHora {
		public final String texto;

		public FechaHora(String texto) {
			this.texto = texto;
		}

		@Override
		public String toString() {
			return texto;
		}

		@Override
		public boolean equals(Object otro) {
			return otro instanceof FechaHora && ((FechaHora) otro).texto.equals(texto);
		}

		@Override
		public int hashCode() {
			return texto.hashCode();
		}
	}

	/** Lector (parser) de documentos TOML. */
	static final class Lector {
		private final String s;
		private int p = 0;
		/** Posicion donde empezo la ultima clave leida, para informar la linea correcta en los errores. */
		private int posClave = 0;
		/** Tablas en linea: no admiten ninguna extension posterior. */
		private final Set<Object> enLinea = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>());
		/** Tablas creadas con claves punteadas: no pueden redefinirse con un encabezado. */
		private final Set<Object> punteadas = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>());
		/** Tablas definidas explicitamente con un encabezado. */
		private final Set<Object> definidas = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>());
		/** Arreglos escritos como valor: no admiten tablas de arreglo adicionales. */
		private final Set<Object> estaticos = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>());

		Lector(String s) {
			this.s = s;
		}

		private IllegalArgumentException error(String mensaje) {
			return errorEn(p, mensaje);
		}

		/** Crea un error indicando la linea correspondiente a la posicion dada. */
		private IllegalArgumentException errorEn(int pos, String mensaje) {
			int linea = 1;
			for (int i = 0; i < pos && i < s.length(); i++) {
				if (s.charAt(i) == LF) {
					linea++;
				}
			}
			return new IllegalArgumentException(mensaje + " (linea " + linea + ")");
		}

		Map<String, Object> leerDocumento() {
			Map<String, Object> raiz = new LinkedHashMap<String, Object>();
			Map<String, Object> actual = raiz;
			if (p < s.length() && s.charAt(p) == (char) 0xFEFF) {
				p++;
			}
			while (true) {
				saltarBlancosYLineas();
				if (p >= s.length()) {
					return raiz;
				}
				if (s.charAt(p) == '[') {
					boolean doble = s.startsWith("[[", p);
					p += doble ? 2 : 1;
					List<String> ruta = leerClave();
					esperar(']');
					if (doble) {
						esperar(']');
					}
					actual = doble ? agregarTablaDeArreglo(raiz, ruta) : definirTabla(raiz, ruta);
				} else {
					List<String> ruta = leerClave();
					esperar('=');
					saltarEspacios();
					int posK = posClave;
					Object valor = leerValor();
					posClave = posK;
					asignar(actual, ruta, valor);
				}
				finDeLinea();
			}
		}

		private void esperar(char c) {
			saltarEspacios();
			if (p >= s.length() || s.charAt(p) != c) {
				throw error("Se esperaba " + c);
			}
			p++;
		}

		private void finDeLinea() {
			saltarEspacios();
			if (p < s.length() && s.charAt(p) == '#') {
				saltarComentario();
			}
			if (p >= s.length()) {
				return;
			}
			if (s.charAt(p) == LF) {
				p++;
			} else if (s.charAt(p) == CR && p + 1 < s.length() && s.charAt(p + 1) == LF) {
				p += 2;
			} else {
				throw error("Texto inesperado tras el valor");
			}
		}

		private void saltarEspacios() {
			while (p < s.length() && (s.charAt(p) == ' ' || s.charAt(p) == TAB)) {
				p++;
			}
		}

		private void saltarComentario() {
			while (p < s.length() && s.charAt(p) != LF) {
				p++;
			}
		}

		private void saltarBlancosYLineas() {
			while (p < s.length()) {
				char c = s.charAt(p);
				if (c == ' ' || c == TAB || c == CR || c == LF) {
					p++;
				} else if (c == '#') {
					saltarComentario();
				} else {
					return;
				}
			}
		}

		/**
		 * Desciende por la ruta creando las tablas intermedias que falten.
		 * Si {@code punteado} es verdadero, las tablas creadas se marcan como
		 * definidas por claves punteadas.
		 */
		private Map<String, Object> navegar(Map<String, Object> base, List<String> ruta, boolean punteado) {
			Map<String, Object> m = base;
			for (String k : ruta) {
				Object o = m.get(k);
				if (o == null) {
					Map<String, Object> nuevo = new LinkedHashMap<String, Object>();
					m.put(k, nuevo);
					if (punteado) {
						punteadas.add(nuevo);
					}
					m = nuevo;
				} else if (o instanceof Map) {
					if (enLinea.contains(o)) {
						throw error("No se puede extender la tabla en linea: " + k);
					}
					m = (Map<String, Object>) o;
				} else if (o instanceof List && !estaticos.contains(o) && !((List<?>) o).isEmpty()
						&& ((List<?>) o).get(((List<?>) o).size() - 1) instanceof Map) {
					List<?> l = (List<?>) o;
					m = (Map<String, Object>) l.get(l.size() - 1);
				} else {
					throw error("La clave " + k + " ya tiene un valor que no es una tabla");
				}
			}
			return m;
		}

		private Map<String, Object> agregarTablaDeArreglo(Map<String, Object> raiz, List<String> ruta) {
			Map<String, Object> padre = navegar(raiz, ruta.subList(0, ruta.size() - 1), false);
			String k = ruta.get(ruta.size() - 1);
			Object o = padre.get(k);
			List<Object> lista;
			if (o == null) {
				lista = new ArrayList<Object>();
				padre.put(k, lista);
			} else if (o instanceof List) {
				if (estaticos.contains(o)) {
					throw error("No se puede anadir una tabla a un arreglo estatico: " + k);
				}
				lista = (List<Object>) o;
			} else {
				throw error("La clave " + k + " ya tiene un valor que no es un arreglo");
			}
			Map<String, Object> nueva = new LinkedHashMap<String, Object>();
			lista.add(nueva);
			return nueva;
		}

		/** Procesa un encabezado de tabla {@code [ruta]}: crea o completa la tabla sin redefinirla. */
		private Map<String, Object> definirTabla(Map<String, Object> raiz, List<String> ruta) {
			Map<String, Object> padre = navegar(raiz, ruta.subList(0, ruta.size() - 1), false);
			String k = ruta.get(ruta.size() - 1);
			Object o = padre.get(k);
			Map<String, Object> tabla;
			if (o == null) {
				tabla = new LinkedHashMap<String, Object>();
				padre.put(k, tabla);
			} else if (o instanceof Map) {
				tabla = (Map<String, Object>) o;
				if (definidas.contains(tabla) || punteadas.contains(tabla) || enLinea.contains(tabla)) {
					throw errorEn(posClave, "Tabla redefinida: " + k);
				}
			} else {
				throw error("La clave " + k + " ya tiene un valor que no es una tabla");
			}
			definidas.add(tabla);
			return tabla;
		}

		private void asignar(Map<String, Object> actual, List<String> ruta, Object valor) {
			Map<String, Object> padre = navegar(actual, ruta.subList(0, ruta.size() - 1), true);
			String k = ruta.get(ruta.size() - 1);
			if (padre.containsKey(k)) {
				throw errorEn(posClave, "Clave duplicada: " + k);
			}
			padre.put(k, valor);
		}

		private List<String> leerClave() {
			posClave = p;
			List<String> ruta = new ArrayList<String>();
			while (true) {
				saltarEspacios();
				if (p >= s.length()) {
					throw error("Clave TOML incompleta");
				}
				char c = s.charAt(p);
				if (c == Q) {
					ruta.add(leerBasica());
				} else if (c == APOS) {
					ruta.add(leerLiteral());
				} else {
					int ini = p;
					while (p < s.length() && esCharDeClave(s.charAt(p))) {
						p++;
					}
					if (p == ini) {
						throw error("Clave TOML vacia o invalida");
					}
					ruta.add(s.substring(ini, p));
				}
				saltarEspacios();
				if (p < s.length() && s.charAt(p) == '.') {
					p++;
				} else {
					return ruta;
				}
			}
		}

		private boolean esCharDeClave(char c) {
			return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-';
		}

		private Object leerValor() {
			if (p >= s.length()) {
				throw error("Falta el valor");
			}
			char c = s.charAt(p);
			if (c == Q) {
				return s.startsWith(TRES_Q, p) ? leerBasicaMultilinea() : leerBasica();
			}
			if (c == APOS) {
				return s.startsWith(TRES_A, p) ? leerLiteralMultilinea() : leerLiteral();
			}
			if (c == '[') {
				return leerArreglo();
			}
			if (c == '{') {
				return leerTablaEnLinea();
			}
			return leerEscalar();
		}

		private String leerBasica() {
			p++;
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (p >= s.length() || s.charAt(p) == LF) {
					throw error("Cadena TOML sin cerrar");
				}
				char c = s.charAt(p++);
				if (c == Q) {
					return sb.toString();
				}
				if (c == BARRA) {
					leerEscape(sb);
				} else if (esControl(c)) {
					throw error("Caracter de control no permitido en la cadena");
				} else {
					sb.append(c);
				}
			}
		}

		/** Indica si el caracter es de control no permitido en cadenas (todo menos TAB). */
		private boolean esControl(char c) {
			return (c < 32 && c != TAB) || c == 127;
		}

		/** Valida que un texto no tenga controles; permite LF y CR seguido de LF. */
		private void validarTextoMultilinea(String r) {
			for (int i = 0; i < r.length(); i++) {
				char c = r.charAt(i);
				if (c == LF || (c == CR && i + 1 < r.length() && r.charAt(i + 1) == LF)) {
					continue;
				}
				if (esControl(c)) {
					throw error("Caracter de control no permitido en la cadena");
				}
			}
		}

		/** Lee exactamente n digitos hexadecimales ASCII y devuelve un punto de codigo escalar valido. */
		private int leerHex(int n) {
			if (p + n > s.length()) {
				throw error("Escape unicode incompleto");
			}
			long v = 0;
			for (int i = 0; i < n; i++) {
				char h = s.charAt(p + i);
				int d = h < 128 ? Character.digit(h, 16) : -1;
				if (d < 0) {
					throw error("Escape unicode invalido");
				}
				v = v * 16 + d;
			}
			if (v > 0x10FFFFL || (v >= 0xD800L && v <= 0xDFFFL)) {
				throw error("Escape unicode fuera de rango");
			}
			p += n;
			return (int) v;
		}

		private void leerEscape(StringBuilder sb) {
			if (p >= s.length()) {
				throw error("Escape TOML incompleto");
			}
			char e = s.charAt(p++);
			if (e == 'b') {
				sb.append((char) 8);
			} else if (e == 't') {
				sb.append(TAB);
			} else if (e == 'n') {
				sb.append(LF);
			} else if (e == 'f') {
				sb.append((char) 12);
			} else if (e == 'r') {
				sb.append(CR);
			} else if (e == Q) {
				sb.append(Q);
			} else if (e == BARRA) {
				sb.append(BARRA);
			} else if (e == 'u' || e == 'U') {
				int n = e == 'u' ? 4 : 8;
				sb.appendCodePoint(leerHex(n));
			} else {
				throw error("Escape TOML invalido");
			}
		}

		private String leerLiteral() {
			p++;
			int fin = s.indexOf(APOS, p);
			int salto = s.indexOf(LF, p);
			if (fin < 0 || (salto >= 0 && salto < fin)) {
				throw error("Cadena literal TOML sin cerrar");
			}
			String r = s.substring(p, fin);
			validarTextoMultilinea(r);
			p = fin + 1;
			return r;
		}

		private void saltarPrimerSalto() {
			if (p < s.length() && s.charAt(p) == LF) {
				p++;
			} else if (p + 1 < s.length() && s.charAt(p) == CR && s.charAt(p + 1) == LF) {
				p += 2;
			}
		}

		private String leerBasicaMultilinea() {
			p += 3;
			saltarPrimerSalto();
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (p >= s.length()) {
					throw error("Cadena multilinea sin cerrar");
				}
				char c = s.charAt(p);
				if (c == Q) {
					int n = 0;
					while (p + n < s.length() && s.charAt(p + n) == Q) {
						n++;
					}
					if (n >= 3) {
						if (n > 5) {
							throw error("Demasiadas comillas seguidas");
						}
						for (int i = 0; i < n - 3; i++) {
							sb.append(Q);
						}
						p += n;
						return sb.toString();
					}
					for (int i = 0; i < n; i++) {
						sb.append(Q);
					}
					p += n;
				} else if (c == BARRA) {
					p++;
					int q = p;
					while (q < s.length() && (s.charAt(q) == ' ' || s.charAt(q) == TAB)) {
						q++;
					}
					if (q < s.length() && (s.charAt(q) == LF || s.charAt(q) == CR)) {
						while (q < s.length() && (s.charAt(q) == ' ' || s.charAt(q) == TAB || s.charAt(q) == LF
								|| s.charAt(q) == CR)) {
							q++;
						}
						p = q;
					} else {
						leerEscape(sb);
					}
				} else {
					if (c != LF && esControl(c) && !(c == CR && p + 1 < s.length() && s.charAt(p + 1) == LF)) {
						throw error("Caracter de control no permitido en la cadena");
					}
					sb.append(c);
					p++;
				}
			}
		}

		private String leerLiteralMultilinea() {
			p += 3;
			saltarPrimerSalto();
			int fin = s.indexOf(TRES_A, p);
			if (fin < 0) {
				throw error("Cadena literal multilinea sin cerrar");
			}
			int extra = 0;
			while (extra < 2 && fin + 3 < s.length() && s.charAt(fin + 3) == APOS) {
				fin++;
				extra++;
			}
			String r = s.substring(p, fin);
			validarTextoMultilinea(r);
			p = fin + 3;
			return r;
		}

		private List<Object> leerArreglo() {
			p++;
			List<Object> lista = new ArrayList<Object>();
			estaticos.add(lista);
			while (true) {
				saltarBlancosYLineas();
				if (p >= s.length()) {
					throw error("Arreglo TOML sin cerrar");
				}
				if (s.charAt(p) == ']') {
					p++;
					return lista;
				}
				lista.add(leerValor());
				saltarBlancosYLineas();
				if (p < s.length() && s.charAt(p) == ',') {
					p++;
				} else if (p < s.length() && s.charAt(p) == ']') {
					p++;
					return lista;
				} else {
					throw error("Se esperaba , o ] en el arreglo");
				}
			}
		}

		private Map<String, Object> leerTablaEnLinea() {
			p++;
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			enLinea.add(mapa);
			saltarEspacios();
			if (p < s.length() && s.charAt(p) == '}') {
				p++;
				return mapa;
			}
			while (true) {
				List<String> ruta = leerClave();
				esperar('=');
				saltarEspacios();
				int posK = posClave;
				Object valor = leerValor();
				posClave = posK;
				asignar(mapa, ruta, valor);
				saltarEspacios();
				if (p < s.length() && s.charAt(p) == ',') {
					p++;
					saltarEspacios();
					if (p < s.length() && s.charAt(p) == '}') {
						throw error("No se permite coma final en una tabla en linea");
					}
				} else if (p < s.length() && s.charAt(p) == '}') {
					p++;
					return mapa;
				} else {
					throw error("Se esperaba , o } en la tabla en linea");
				}
			}
		}

		private boolean esFinDeToken(char c) {
			return c == ' ' || c == TAB || c == CR || c == LF || c == ',' || c == ']' || c == '}' || c == '#';
		}

		private Object leerEscalar() {
			int ini = p;
			while (p < s.length() && !esFinDeToken(s.charAt(p))) {
				p++;
			}
			String t = s.substring(ini, p);
			if (t.isEmpty()) {
				throw error("Valor TOML invalido");
			}
			if (t.length() == 10 && t.charAt(4) == '-' && p + 3 < s.length() && s.charAt(p) == ' '
					&& s.charAt(p + 1) >= '0' && s.charAt(p + 1) <= '9' && s.charAt(p + 2) >= '0' && s.charAt(p + 2) <= '9'
					&& s.charAt(p + 3) == ':') {
				int ini2 = ++p;
				while (p < s.length() && !esFinDeToken(s.charAt(p))) {
					p++;
				}
				t = t + " " + s.substring(ini2, p);
			}
			return convertir(t);
		}

		private Object convertir(String t) {
			if (t.equals("true")) {
				return Boolean.TRUE;
			}
			if (t.equals("false")) {
				return Boolean.FALSE;
			}
			if (t.equals("inf") || t.equals("+inf")) {
				return Double.valueOf(Double.POSITIVE_INFINITY);
			}
			if (t.equals("-inf")) {
				return Double.valueOf(Double.NEGATIVE_INFINITY);
			}
			if (t.equals("nan") || t.equals("+nan") || t.equals("-nan")) {
				return Double.valueOf(Double.NaN);
			}
			char c0 = t.charAt(0);
			if (!((c0 >= '0' && c0 <= '9') || c0 == '+' || c0 == '-')) {
				throw error("Valor TOML invalido: " + t);
			}
			Object fh = convertirFechaHora(t);
			if (fh != null) {
				return fh;
			}
			return convertirNumero(t);
		}

		private static final java.util.regex.Pattern PAT_ENTERO = java.util.regex.Pattern.compile("[+-]?(0|[1-9](_?[0-9])*)");
		private static final java.util.regex.Pattern PAT_FLOTANTE = java.util.regex.Pattern
				.compile("[+-]?(0|[1-9](_?[0-9])*)([.][0-9](_?[0-9])*)?([eE][+-]?[0-9](_?[0-9])*)?");
		private static final java.util.regex.Pattern PAT_HEX = java.util.regex.Pattern.compile("0x[0-9A-Fa-f](_?[0-9A-Fa-f])*");
		private static final java.util.regex.Pattern PAT_OCT = java.util.regex.Pattern.compile("0o[0-7](_?[0-7])*");
		private static final java.util.regex.Pattern PAT_BIN = java.util.regex.Pattern.compile("0b[01](_?[01])*");
		private static final java.util.regex.Pattern PAT_FECHA = java.util.regex.Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2}");
		private static final java.util.regex.Pattern PAT_HORA = java.util.regex.Pattern.compile("[0-9]{2}:[0-9]{2}:[0-9]{2}([.][0-9]+)?");

		/** Convierte un entero o flotante TOML estricto; lanza error si no cumple la gramatica. */
		private Object convertirNumero(String t) {
			String n = t.replace("_", "");
			try {
				if (PAT_HEX.matcher(t).matches()) {
					return Long.valueOf(Long.parseLong(n.substring(2), 16));
				}
				if (PAT_OCT.matcher(t).matches()) {
					return Long.valueOf(Long.parseLong(n.substring(2), 8));
				}
				if (PAT_BIN.matcher(t).matches()) {
					return Long.valueOf(Long.parseLong(n.substring(2), 2));
				}
				if (PAT_ENTERO.matcher(t).matches()) {
					return Long.valueOf(Long.parseLong(n));
				}
				if (PAT_FLOTANTE.matcher(t).matches()) {
					return Double.valueOf(Double.parseDouble(n));
				}
			} catch (NumberFormatException e) {
				throw error("Numero TOML fuera de rango: " + t);
			}
			throw error("Numero TOML invalido: " + t);
		}

		/** Devuelve una FechaHora validada, o null si el texto no tiene forma de fecha u hora. */
		private Object convertirFechaHora(String t) {
			if (PAT_FECHA.matcher(t).matches()) {
				validarFecha(t);
				return new FechaHora(t);
			}
			if (PAT_HORA.matcher(t).matches()) {
				validarHora(t);
				return new FechaHora(t);
			}
			if (t.length() > 11 && PAT_FECHA.matcher(t.substring(0, 10)).matches() && "Tt ".indexOf(t.charAt(11 - 1)) >= 0) {
				validarFecha(t.substring(0, 10));
				String r = t.substring(11);
				int len = r.length();
				if (r.endsWith("Z") || r.endsWith("z")) {
					r = r.substring(0, len - 1);
				} else if (len > 6 && (r.charAt(len - 6) == '+' || r.charAt(len - 6) == '-') && r.charAt(len - 3) == ':') {
					String off = r.substring(len - 5);
					if (!PAT_HORA.matcher(off + ":00").matches()) {
						throw error("Desplazamiento horario invalido: " + t);
					}
					validarHora(off + ":00");
					r = r.substring(0, len - 6);
				}
				if (!PAT_HORA.matcher(r).matches()) {
					throw error("Hora TOML invalida: " + t);
				}
				validarHora(r);
				return new FechaHora(t);
			}
			return null;
		}

		private void validarFecha(String f) {
			int mes = Integer.parseInt(f.substring(5, 7));
			int dia = Integer.parseInt(f.substring(8, 10));
			int anio = Integer.parseInt(f.substring(0, 4));
			int max;
			if (mes == 2) {
				max = ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) ? 29 : 28;
			} else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
				max = 30;
			} else {
				max = 31;
			}
			if (mes < 1 || mes > 12 || dia < 1 || dia > max) {
				throw error("Fecha TOML invalida: " + f);
			}
		}

		private void validarHora(String h) {
			int hh = Integer.parseInt(h.substring(0, 2));
			int mm = Integer.parseInt(h.substring(3, 5));
			int ss = Integer.parseInt(h.substring(6, 8));
			if (hh > 23 || mm > 59 || ss > 60) {
				throw error("Hora TOML invalida: " + h);
			}
		}
	}

	/** Escritor (serializador) de documentos TOML. */
	static final class Escritor {

		static boolean esTablaDeArreglo(Object v) {
			if (!(v instanceof List) || ((List<?>) v).isEmpty()) {
				return false;
			}
			for (Object o : (List<?>) v) {
				if (!(o instanceof Map)) {
					return false;
				}
			}
			return true;
		}

		static void escribirTabla(StringBuilder sb, Map<?, ?> mapa, String prefijo) {
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				Object v = e.getValue();
				if (v == null || v instanceof Map || esTablaDeArreglo(v)) {
					continue;
				}
				sb.append(clave(String.valueOf(e.getKey()))).append(" = ").append(valor(v)).append(LF);
			}
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				Object v = e.getValue();
				if (v == null) {
					continue;
				}
				String k = clave(String.valueOf(e.getKey()));
				String ruta = prefijo.isEmpty() ? k : prefijo + "." + k;
				if (v instanceof Map) {
					if (sb.length() > 0) {
						sb.append(LF);
					}
					sb.append('[').append(ruta).append(']').append(LF);
					escribirTabla(sb, (Map<?, ?>) v, ruta);
				} else if (esTablaDeArreglo(v)) {
					for (Object o : (List<?>) v) {
						if (sb.length() > 0) {
							sb.append(LF);
						}
						sb.append("[[").append(ruta).append(']').append(']').append(LF);
						escribirTabla(sb, (Map<?, ?>) o, ruta);
					}
				}
			}
		}

		static String clave(String k) {
			boolean simple = !k.isEmpty();
			for (int i = 0; i < k.length() && simple; i++) {
				char c = k.charAt(i);
				simple = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-';
			}
			return simple ? k : basica(k);
		}

		static String valor(Object v) {
			if (v instanceof String) {
				return basica((String) v);
			}
			if (v instanceof Boolean || v instanceof FechaHora) {
				return v.toString();
			}
			if (v instanceof Double || v instanceof Float) {
				double d = ((Number) v).doubleValue();
				if (Double.isNaN(d)) {
					return "nan";
				}
				if (Double.isInfinite(d)) {
					return d > 0 ? "inf" : "-inf";
				}
				return Double.toString(d);
			}
			if (v instanceof Number) {
				return v.toString();
			}
			if (v instanceof List) {
				StringBuilder sb = new StringBuilder("[");
				boolean primero = true;
				for (Object o : (List<?>) v) {
					if (!primero) {
						sb.append(", ");
					}
					primero = false;
					sb.append(valor(o));
				}
				return sb.append(']').toString();
			}
			if (v instanceof Map) {
				StringBuilder sb = new StringBuilder("{ ");
				boolean primero = true;
				for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
					if (e.getValue() == null) {
						continue;
					}
					if (!primero) {
						sb.append(", ");
					}
					primero = false;
					sb.append(clave(String.valueOf(e.getKey()))).append(" = ").append(valor(e.getValue()));
				}
				return primero ? "{}" : sb.append(" }").toString();
			}
			return basica(String.valueOf(v));
		}

		static String basica(String t) {
			StringBuilder sb = new StringBuilder();
			sb.append(Q);
			for (int i = 0; i < t.length(); i++) {
				char c = t.charAt(i);
				if (c == BARRA) {
					sb.append(BARRA).append(BARRA);
				} else if (c == Q) {
					sb.append(BARRA).append(Q);
				} else if (c == LF) {
					sb.append(BARRA).append('n');
				} else if (c == CR) {
					sb.append(BARRA).append('r');
				} else if (c == TAB) {
					sb.append(BARRA).append('t');
				} else if (c < 32 || c == 127) {
					String h = Integer.toHexString(c).toUpperCase();
					sb.append(BARRA).append("u00");
					if (h.length() < 2) {
						sb.append('0');
					}
					sb.append(h);
				} else {
					sb.append(c);
				}
			}
			sb.append(Q);
			return sb.toString();
		}
	}
}
