package com.asbestosstar.crashdetector.config.json5;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Motor JSON5 completo en Java puro (Java 8, sin dependencias externas).
 *
 * Es el proveedor de menor prioridad: solo se usa cuando json5-java no esta
 * disponible. Implementa la especificacion de json5.org.
 *
 * Lectura: comentarios de linea y de bloque, claves sin comillas (letras
 * unicode, dolar, guion bajo y escapes unicode), cadenas con comillas simples o
 * dobles, todos los escapes (continuacion de linea, x, u, v, 0, b, f, n, r, t),
 * numeros hexadecimales, punto inicial o final, signo +, Infinity, -Infinity,
 * NaN, comas finales y todo el espacio en blanco de JSON5.
 *
 * Infinity y NaN no existen en JSON normal, por lo que dentro del Json.Nodo se
 * conservan como las cadenas Infinity, -Infinity y NaN. Al escribir, esas tres
 * cadenas se emiten como literales JSON5 para que el ciclo leer y escribir
 * conserve el valor.
 *
 * Escritura: JSON5 idiomatico con sangria de 2 espacios, igual que
 * JSON5.stringify de la implementacion de referencia: claves sin comillas cuando
 * son identificadores validos y cadenas con la comilla que requiera menos
 * escapes (doble en caso de empate).
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaJson5Puro" })
public class Json5Puro implements Json5.Motor {

	private static final char B = (char) 92;
	private static final char Q = (char) 34;
	private static final char AP = (char) 39;
	private static final char NL = (char) 10;
	private static final int PROFUNDIDAD_MAXIMA = 512;
	private static final String SANGRIA = "  ";

	/** Valor literal (numero, booleano o nulo) que se emite tal cual. */
	private static final class Literal {
		final String texto;

		Literal(String texto) {
			this.texto = texto;
		}
	}

	/** Opciones de escritura: unidad de sangria, comilla forzada (0 = automatica) y si se citan las claves. */
	private static final class Formato {
		final String unidad;
		final char comilla;
		final boolean citarClaves;

		Formato(String unidad, char comilla, boolean citarClaves) {
			this.unidad = unidad == null ? "" : unidad;
			this.comilla = comilla;
			this.citarClaves = citarClaves;
		}
	}

	private static final Literal NULO = new Literal("null");
	private static final Literal VERDADERO = new Literal("true");
	private static final Literal FALSO = new Literal("false");

	@Override
	public String nombre() {
		return "json5-puro-sobre-" + Json.nombreMotor();
	}

	@Override
	public Json.Nodo leer(String texto) {
		try {
			Object arbol = new Analizador(texto).analizarDocumento();
			StringBuilder sb = new StringBuilder();
			aJson(arbol, sb);
			return Json.leer(sb.toString());
		} catch (Exception e) {
			throw new IllegalStateException("Error leyendo JSON5: " + e.getMessage(), e);
		}
	}

	@Override
	public Json.Nodo crearObjeto() {
		return Json.crearObjeto();
	}

	@Override
	public String escribir(Json.Nodo nodo) {
		try {
			Object arbol = new Analizador(Json.escribir(nodo)).analizarDocumento();
			StringBuilder sb = new StringBuilder();
			aJson5(arbol, sb, "");
			return sb.toString();
		} catch (Exception e) {
			throw new IllegalStateException("Error escribiendo JSON5: " + e.getMessage(), e);
		}
	}

	/** Analizador recursivo descendente de JSON5 que construye un arbol de objetos. */
	private static final class Analizador {
		private final String t;
		private int p = 0;
		private int profundidad = 0;

		Analizador(String texto) {
			this.t = texto == null ? "" : texto;
		}

		private IllegalStateException error(String mensaje) {
			return error(mensaje, p);
		}

		/** Crea un error con la linea y la columna (base 1) de la posicion indicada. */
		private IllegalStateException error(String mensaje, int posicion) {
			int linea = 1;
			int columna = 1;
			int limite = Math.min(posicion, t.length());
			for (int i = 0; i < limite; i++) {
				char c = t.charAt(i);
				if (c == (char) 13) {
					linea++;
					columna = 1;
				} else if (c == NL) {
					if (i == 0 || t.charAt(i - 1) != (char) 13) {
						linea++;
						columna = 1;
					}
				} else if (c == (char) 0x2028 || c == (char) 0x2029) {
					linea++;
					columna = 1;
				} else {
					columna++;
				}
			}
			return new IllegalStateException(mensaje + " (linea " + linea + ", columna " + columna + ")");
		}

		/** Espacio en blanco de JSON5: ES5 WhiteSpace y LineTerminator, incluida la categoria Zs. */
		static boolean esEspacio(char c) {
			return c == ' ' || c == 9 || c == 10 || c == 11 || c == 12 || c == 13 || c == (char) 0xA0
					|| c == (char) 0xFEFF || c == (char) 0x2028 || c == (char) 0x2029
					|| Character.getType(c) == Character.SPACE_SEPARATOR;
		}

		static boolean finDeLinea(char c) {
			return c == 10 || c == 13 || c == (char) 0x2028 || c == (char) 0x2029;
		}

		/** Salta espacios y comentarios de linea y de bloque. */
		private void saltar() {
			while (p < t.length()) {
				char c = t.charAt(p);
				if (esEspacio(c)) {
					p++;
				} else if (c == '/' && p + 1 < t.length() && t.charAt(p + 1) == '/') {
					p += 2;
					while (p < t.length() && !finDeLinea(t.charAt(p))) {
						p++;
					}
				} else if (c == '/' && p + 1 < t.length() && t.charAt(p + 1) == '*') {
					int fin = t.indexOf("*/", p + 2);
					if (fin < 0) {
						throw error("Comentario de bloque sin cerrar", p);
					}
					p = fin + 2;
				} else {
					break;
				}
			}
		}

		/** Analiza el documento completo. Un documento vacio o con null raiz da un objeto vacio. */
		Object analizarDocumento() {
			saltar();
			if (p >= t.length()) {
				return new LinkedHashMap<String, Object>();
			}
			Object v = valor(0);
			saltar();
			if (p < t.length()) {
				throw error("Contenido inesperado despues del valor");
			}
			if (v == NULO) {
				return new LinkedHashMap<String, Object>();
			}
			return v;
		}

		private Object valor(int nivel) {
			if (nivel > PROFUNDIDAD_MAXIMA) {
				throw error("Se excedio la profundidad maxima de anidamiento (" + PROFUNDIDAD_MAXIMA + ")");
			}
			saltar();
			if (p >= t.length()) {
				throw error("Se esperaba un valor pero el documento termino");
			}
			char c = t.charAt(p);
			if (c == '{') {
				return objeto(nivel);
			}
			if (c == '[') {
				return arreglo(nivel);
			}
			if (c == Q || c == AP) {
				return leerCadena();
			}
			if ((c >= '0' && c <= '9') || c == '+' || c == '-' || c == '.') {
				return numero();
			}
			if (esInicioIdentificador(c)) {
				int inicio = p;
				String palabra = leerIdentificador();
				if (palabra.equals("true")) {
					return VERDADERO;
				}
				if (palabra.equals("false")) {
					return FALSO;
				}
				if (palabra.equals("null")) {
					return NULO;
				}
				if (palabra.equals("Infinity") || palabra.equals("NaN")) {
					return palabra;
				}
				throw error("Valor inesperado: " + palabra, inicio);
			}
			throw error("Caracter inesperado: " + c);
		}

		private Object objeto(int nivel) {
			int inicio = p;
			p++;
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			while (true) {
				saltar();
				if (p >= t.length()) {
					throw error("Objeto sin cerrar, se esperaba el cierre de llave", inicio);
				}
				char c = t.charAt(p);
				if (c == '}') {
					p++;
					return mapa;
				}
				if (c == ',') {
					throw error("Coma duplicada o inesperada en el objeto");
				}
				String clave;
				if (c == Q || c == AP) {
					clave = leerCadena();
				} else if (esInicioIdentificador(t.codePointAt(p)) || c == B) {
					clave = leerIdentificador();
				} else {
					throw error("Se esperaba una clave de objeto");
				}
				saltar();
				if (p >= t.length() || t.charAt(p) != ':') {
					throw error("Se esperaba ':' despues de la clave");
				}
				p++;
				mapa.put(clave, valor(nivel + 1));
				saltar();
				if (p >= t.length()) {
					throw error("Objeto sin cerrar, se esperaba el cierre de llave", inicio);
				}
				c = t.charAt(p);
				if (c == ',') {
					p++;
				} else if (c != '}') {
					throw error("Se esperaba ',' o el cierre de llave del objeto");
				}
			}
		}

		private Object arreglo(int nivel) {
			int inicio = p;
			p++;
			List<Object> lista = new ArrayList<Object>();
			while (true) {
				saltar();
				if (p >= t.length()) {
					throw error("Arreglo sin cerrar, se esperaba el corchete de cierre", inicio);
				}
				char c = t.charAt(p);
				if (c == ']') {
					p++;
					return lista;
				}
				if (c == ',') {
					throw error("Coma duplicada o inesperada en el arreglo");
				}
				lista.add(valor(nivel + 1));
				saltar();
				if (p >= t.length()) {
					throw error("Arreglo sin cerrar, se esperaba el corchete de cierre", inicio);
				}
				c = t.charAt(p);
				if (c == ',') {
					p++;
				} else if (c != ']') {
					throw error("Se esperaba ',' o el corchete de cierre del arreglo");
				}
			}
		}

		/** Inicio de identificador ES5: letra unicode, dolar o guion bajo. */
		static boolean esInicioIdentificador(int cp) {
			return Character.isLetter(cp) || Character.getType(cp) == Character.LETTER_NUMBER || cp == '$' || cp == '_';
		}

		/** Parte de identificador ES5: inicio, marcas, digitos, conectores, ZWNJ y ZWJ. */
		static boolean esParteIdentificador(int cp) {
			if (esInicioIdentificador(cp) || cp == 0x200C || cp == 0x200D) {
				return true;
			}
			int tipo = Character.getType(cp);
			return tipo == Character.NON_SPACING_MARK || tipo == Character.COMBINING_SPACING_MARK
					|| tipo == Character.DECIMAL_DIGIT_NUMBER || tipo == Character.CONNECTOR_PUNCTUATION;
		}

		/** Lee exactamente n digitos hexadecimales ASCII y devuelve su valor. */
		private int hex(int n) {
			int valor = 0;
			for (int i = 0; i < n; i++) {
				if (p >= t.length() || t.charAt(p) > 127 || Character.digit(t.charAt(p), 16) < 0) {
					throw error("Se esperaban " + n + " digitos hexadecimales en la secuencia de escape");
				}
				valor = valor * 16 + Character.digit(t.charAt(p), 16);
				p++;
			}
			return valor;
		}

		static boolean esDigito(char c) {
			return c >= '0' && c <= '9';
		}

		/** Lee un identificador ES5, con letras unicode y escapes unicode. */
		private String leerIdentificador() {
			StringBuilder sb = new StringBuilder();
			boolean primero = true;
			while (p < t.length()) {
				int cp = t.codePointAt(p);
				if (cp == B) {
					int inicio = p;
					p++;
					if (p >= t.length() || t.charAt(p) != 'u') {
						throw error("Escape invalido en el identificador, se esperaba u", inicio);
					}
					p++;
					cp = hex(4);
					boolean valido = primero ? esInicioIdentificador(cp) : esParteIdentificador(cp);
					if (!valido) {
						throw error("Caracter escapado no valido en el identificador", inicio);
					}
					sb.appendCodePoint(cp);
				} else if (primero ? esInicioIdentificador(cp) : esParteIdentificador(cp)) {
					sb.appendCodePoint(cp);
					p += Character.charCount(cp);
				} else {
					break;
				}
				primero = false;
			}
			if (sb.length() == 0) {
				throw error("Se esperaba un identificador");
			}
			return sb.toString();
		}

		/** Lee una cadena entre comillas simples o dobles, con todos los escapes de JSON5. */
		private String leerCadena() {
			int inicio = p;
			char comilla = t.charAt(p);
			p++;
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (p >= t.length()) {
					throw error("Cadena sin cerrar", inicio);
				}
				char c = t.charAt(p);
				if (c == comilla) {
					p++;
					return sb.toString();
				}
				if (c == NL || c == (char) 13) {
					throw error("Salto de linea sin escapar dentro de la cadena");
				}
				if (c != B) {
					sb.append(c);
					p++;
					continue;
				}
				int posEscape = p;
				p++;
				if (p >= t.length()) {
					throw error("Cadena sin cerrar", inicio);
				}
				c = t.charAt(p);
				switch (c) {
				case 'n':
					sb.append(NL);
					p++;
					break;
				case 'r':
					sb.append((char) 13);
					p++;
					break;
				case 't':
					sb.append((char) 9);
					p++;
					break;
				case 'b':
					sb.append((char) 8);
					p++;
					break;
				case 'f':
					sb.append((char) 12);
					p++;
					break;
				case 'v':
					sb.append((char) 11);
					p++;
					break;
				case '0':
					p++;
					if (p < t.length() && esDigito(t.charAt(p))) {
						throw error("Secuencia de escape octal no permitida en la cadena", posEscape);
					}
					sb.append((char) 0);
					break;
				case 'x':
					p++;
					sb.append((char) hex(2));
					break;
				case 'u':
					p++;
					sb.append((char) hex(4));
					break;
				case (char) 13:
					p++;
					if (p < t.length() && t.charAt(p) == NL) {
						p++;
					}
					break;
				case (char) 10:
				case (char) 0x2028:
				case (char) 0x2029:
					p++;
					break;
				default:
					if (esDigito(c)) {
						throw error("Secuencia de escape octal no permitida en la cadena", posEscape);
					}
					sb.append(c);
					p++;
					break;
				}
			}
		}

		/** Lee un numero JSON5 y lo normaliza a sintaxis de JSON. Infinity y NaN se devuelven como cadenas. */
		private Object numero() {
			int inicio = p;
			boolean negativo = false;
			char c = t.charAt(p);
			if (c == '+' || c == '-') {
				negativo = c == '-';
				p++;
			}
			if (p >= t.length()) {
				throw error("Numero incompleto", inicio);
			}
			if (t.startsWith("Infinity", p)) {
				p += 8;
				return negativo ? "-Infinity" : "Infinity";
			}
			if (t.startsWith("NaN", p)) {
				p += 3;
				return "NaN";
			}
			if (t.charAt(p) == '0' && p + 1 < t.length() && (t.charAt(p + 1) == 'x' || t.charAt(p + 1) == 'X')) {
				p += 2;
				int ini = p;
				while (p < t.length() && t.charAt(p) < 128 && Character.digit(t.charAt(p), 16) >= 0) {
					p++;
				}
				if (p == ini) {
					throw error("Numero hexadecimal sin digitos", inicio);
				}
				BigInteger v = new BigInteger(t.substring(ini, p), 16);
				if (negativo) {
					v = v.negate();
				}
				return new Literal(v.toString());
			}
			int ini = p;
			while (p < t.length() && esDigito(t.charAt(p))) {
				p++;
			}
			String entera = t.substring(ini, p);
			if (entera.length() > 1 && entera.charAt(0) == '0') {
				throw error("Los ceros a la izquierda no estan permitidos en los numeros", inicio);
			}
			String fraccion = null;
			if (p < t.length() && t.charAt(p) == '.') {
				p++;
				int f = p;
				while (p < t.length() && esDigito(t.charAt(p))) {
					p++;
				}
				fraccion = t.substring(f, p);
			}
			if (entera.isEmpty() && (fraccion == null || fraccion.isEmpty())) {
				throw error("Numero invalido", inicio);
			}
			StringBuilder sb = new StringBuilder();
			if (negativo) {
				sb.append('-');
			}
			sb.append(entera.isEmpty() ? "0" : entera);
			if (fraccion != null) {
				sb.append('.').append(fraccion.isEmpty() ? "0" : fraccion);
			}
			if (p < t.length() && (t.charAt(p) == 'e' || t.charAt(p) == 'E')) {
				p++;
				sb.append('e');
				if (p < t.length() && (t.charAt(p) == '+' || t.charAt(p) == '-')) {
					sb.append(t.charAt(p));
					p++;
				}
				int e = p;
				while (p < t.length() && esDigito(t.charAt(p))) {
					p++;
				}
				if (p == e) {
					throw error("Exponente sin digitos en el numero", inicio);
				}
				sb.append(t, e, p);
			}
			return new Literal(sb.toString());
		}
	}


	/** Escribe el arbol como JSON normal compacto, para que Json.leer lo consuma. */
	private static void aJson(Object v, StringBuilder sb) {
		if (v instanceof Map) {
			sb.append('{');
			boolean primero = true;
			for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				cadenaJson(String.valueOf(e.getKey()), sb);
				sb.append(':');
				aJson(e.getValue(), sb);
			}
			sb.append('}');
		} else if (v instanceof List) {
			sb.append('[');
			boolean primero = true;
			for (Object o : (List<?>) v) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				aJson(o, sb);
			}
			sb.append(']');
		} else if (v instanceof Literal) {
			sb.append(((Literal) v).texto);
		} else {
			cadenaJson(String.valueOf(v), sb);
		}
	}

	/** Agrega un escape con prefijo (u o x) y la cantidad de digitos hexadecimales indicada. */
	private static void escapeHex(StringBuilder sb, char c, char prefijo, int digitos) {
		String h = Integer.toHexString(c);
		sb.append(B).append(prefijo);
		for (int i = h.length(); i < digitos; i++) {
			sb.append('0');
		}
		sb.append(h);
	}

	/** Escribe una cadena como literal de JSON normal. */
	private static void cadenaJson(String s, StringBuilder sb) {
		sb.append(Q);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == Q || c == B) {
				sb.append(B).append(c);
			} else if (c == 8) {
				sb.append(B).append('b');
			} else if (c == 9) {
				sb.append(B).append('t');
			} else if (c == 10) {
				sb.append(B).append('n');
			} else if (c == 12) {
				sb.append(B).append('f');
			} else if (c == 13) {
				sb.append(B).append('r');
			} else if (c < 32 || c == (char) 0x2028 || c == (char) 0x2029) {
				escapeHex(sb, c, 'u', 4);
			} else {
				sb.append(c);
			}
		}
		sb.append(Q);
	}

	/** Escribe el nodo como JSON5. Con sangria vacia o nula el resultado es compacto. */
	public String escribir(Json.Nodo nodo, String sangria) {
		return escribir(nodo, sangria, (char) 0, false);
	}

	/**
	 * Escribe el nodo como JSON5 con opciones. La comilla puede ser un apostrofe, una comilla doble
	 * o el caracter 0 para elegir automaticamente la que requiera menos escapes. Si citarClaves es
	 * verdadero, todas las claves se escriben entre comillas.
	 */
	public String escribir(Json.Nodo nodo, String sangria, char comilla, boolean citarClaves) {
		if (comilla != 0 && comilla != AP && comilla != Q) {
			throw new IllegalArgumentException("La comilla debe ser un apostrofe o una comilla doble");
		}
		try {
			Object arbol = new Analizador(Json.escribir(nodo)).analizarDocumento();
			StringBuilder sb = new StringBuilder();
			aJson5(arbol, sb, "", new Formato(sangria, comilla, citarClaves));
			return sb.toString();
		} catch (Exception e) {
			throw new IllegalStateException("Error escribiendo JSON5: " + e.getMessage(), e);
		}
	}

	/** Escribe el arbol como JSON5 con la sangria predeterminada. */
	private static void aJson5(Object v, StringBuilder sb, String actual) {
		aJson5(v, sb, actual, new Formato(SANGRIA, (char) 0, false));
	}

	/** Escribe el arbol como JSON5. Si la unidad de sangria esta vacia el resultado es compacto. */
	private static void aJson5(Object v, StringBuilder sb, String actual, Formato f) {
		boolean compacto = f.unidad.isEmpty();
		String interna = actual + f.unidad;
		if (v instanceof Map) {
			Map<?, ?> mapa = (Map<?, ?>) v;
			sb.append('{');
			boolean primero = true;
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				if (!compacto) {
					sb.append(NL).append(interna);
				}
				claveJson5(String.valueOf(e.getKey()), sb, f);
				sb.append(':');
				if (!compacto) {
					sb.append(' ');
				}
				aJson5(e.getValue(), sb, interna, f);
			}
			if (!compacto && !mapa.isEmpty()) {
				sb.append(NL).append(actual);
			}
			sb.append('}');
		} else if (v instanceof List) {
			List<?> lista = (List<?>) v;
			sb.append('[');
			boolean primero = true;
			for (Object o : lista) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				if (!compacto) {
					sb.append(NL).append(interna);
				}
				aJson5(o, sb, interna, f);
			}
			if (!compacto && !lista.isEmpty()) {
				sb.append(NL).append(actual);
			}
			sb.append(']');
		} else if (v instanceof Literal) {
			sb.append(((Literal) v).texto);
		} else {
			String s = String.valueOf(v);
			if (s.equals("Infinity") || s.equals("-Infinity") || s.equals("NaN")) {
				sb.append(s);
			} else {
				cadenaJson5(s, sb, f.comilla);
			}
		}
	}

	/** Indica si la clave es un identificador ES5 valido y puede escribirse sin comillas. */
	private static boolean esIdentificadorValido(String s) {
		if (s.isEmpty()) {
			return false;
		}
		int i = 0;
		while (i < s.length()) {
			int cp = s.codePointAt(i);
			boolean valido = i == 0 ? Analizador.esInicioIdentificador(cp) : Analizador.esParteIdentificador(cp);
			if (!valido) {
				return false;
			}
			i += Character.charCount(cp);
		}
		return true;
	}

	/** Escribe una clave de objeto, sin comillas si es un identificador valido. */
	private static void claveJson5(String clave, StringBuilder sb, Formato f) {
		if (!f.citarClaves && esIdentificadorValido(clave)) {
			sb.append(clave);
		} else {
			cadenaJson5(clave, sb, f.comilla);
		}
	}

	/** Escribe una cadena como literal JSON5, eligiendo la comilla con menos escapes. */
	private static void cadenaJson5(String s, StringBuilder sb, char forzada) {
		int dobles = 0;
		int simples = 0;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == Q) {
				dobles++;
			} else if (c == AP) {
				simples++;
			}
		}
		char comilla = forzada != 0 ? forzada : (dobles > simples ? AP : Q);
		sb.append(comilla);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == comilla || c == B) {
				sb.append(B).append(c);
			} else if (c == 8) {
				sb.append(B).append('b');
			} else if (c == 9) {
				sb.append(B).append('t');
			} else if (c == 10) {
				sb.append(B).append('n');
			} else if (c == 11) {
				sb.append(B).append('v');
			} else if (c == 12) {
				sb.append(B).append('f');
			} else if (c == 13) {
				sb.append(B).append('r');
			} else if (c == 0) {
				boolean sigueDigito = i + 1 < s.length() && s.charAt(i + 1) >= '0' && s.charAt(i + 1) <= '9';
				if (sigueDigito) {
					escapeHex(sb, c, 'x', 2);
				} else {
					sb.append(B).append('0');
				}
			} else if (c < 32) {
				escapeHex(sb, c, 'x', 2);
			} else if (c == (char) 0x2028 || c == (char) 0x2029) {
				escapeHex(sb, c, 'u', 4);
			} else {
				sb.append(c);
			}
		}
		sb.append(comilla);
	}
}
