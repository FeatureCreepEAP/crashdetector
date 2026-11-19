package com.asbestosstar.crashdetector.config.jsonc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Analizador y escritor JSONC (JSON con comentarios) autonomo en Java puro.
 * Acepta comentarios de linea y de bloque, comas finales y BOM inicial, como
 * hace VS Code con settings.json. No depende de ninguna biblioteca externa.
 * Modelo: LinkedHashMap, ArrayList, String, Long/Double, Boolean y null.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaJsoncPuro" }, nota = "Analizador y escritor JSONC autonomo")
public final class JsoncPuro {

	/** Profundidad maxima de anidamiento admitida. */
	public static final int PROFUNDIDAD_MAXIMA = 512;

	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char MARCA_BOM = (char) 0xFEFF;

	private JsoncPuro() {
	}

	/** Error de sintaxis con la posicion exacta (linea y columna, base 1). */
	public static final class ErrorJsonc extends IllegalArgumentException {

		private static final long serialVersionUID = 1L;

		private final int linea;
		private final int columna;

		public ErrorJsonc(String detalle, int linea, int columna) {
			super(detalle + " (linea " + linea + ", columna " + columna + ")");
			this.linea = linea;
			this.columna = columna;
		}

		public int linea() {
			return linea;
		}

		public int columna() {
			return columna;
		}
	}

	/** Analiza un documento JSONC y devuelve su modelo (puede ser null). */
	public static Object analizar(String texto) {
		if (texto == null) {
			throw new ErrorJsonc("Texto nulo", 1, 1);
		}
		return new Analizador(texto).documento();
	}

	/** Escribe el modelo como JSON compacto (sin comentarios). */
	public static String escribir(Object modelo) {
		return escribir(modelo, false);
	}

	/** Escribe el modelo como JSON; con bonito=true usa sangrado de tabulaciones. */
	public static String escribir(Object modelo, boolean bonito) {
		StringBuilder sb = new StringBuilder();
		Escritor.valor(sb, modelo, bonito, 0);
		return sb.toString();
	}

	/** Analizador descendente recursivo con seguimiento de posicion. */
	private static final class Analizador {

		private static final char SALTO = (char) 10;
		private static final char RETORNO = (char) 13;
		private static final char TABULACION = (char) 9;

		private final String texto;
		private int pos = 0;
		private int profundidad = 0;

		Analizador(String texto) {
			this.texto = texto;
		}

		private ErrorJsonc error(String detalle) {
			return errorEn(detalle, pos);
		}

		private ErrorJsonc errorEn(String detalle, int desplazamiento) {
			int linea = 1;
			int columna = 1;
			int limite = Math.min(desplazamiento, texto.length());
			for (int i = 0; i < limite; i++) {
				char c = texto.charAt(i);
				if (i == 0 && c == MARCA_BOM) {
					continue;
				}
				if (c == SALTO || (c == RETORNO && !(i + 1 < texto.length() && texto.charAt(i + 1) == SALTO))) {
					linea++;
					columna = 1;
				} else if (c != RETORNO) {
					columna++;
				}
			}
			return new ErrorJsonc(detalle, linea, columna);
		}

		Object documento() {
			if (texto.length() > 0 && texto.charAt(0) == MARCA_BOM) {
				pos = 1;
			}
			saltarEspacios();
			if (pos >= texto.length()) {
				throw error("Documento vacio");
			}
			Object resultado = valor();
			saltarEspacios();
			if (pos < texto.length()) {
				throw error("Contenido sobrante");
			}
			return resultado;
		}

		/** Salta espacios, comentarios de linea y comentarios de bloque. */
		private void saltarEspacios() {
			int largo = texto.length();
			while (pos < largo) {
				char c = texto.charAt(pos);
				if (c == ' ' || c == SALTO || c == RETORNO || c == TABULACION || c == MARCA_BOM) {
					pos++;
				} else if (c == '/') {
					if (pos + 1 >= largo) {
						throw error("Comentario invalido");
					}
					char siguiente = texto.charAt(pos + 1);
					if (siguiente == '/') {
						pos += 2;
						while (pos < largo && texto.charAt(pos) != SALTO && texto.charAt(pos) != RETORNO) {
							pos++;
						}
					} else if (siguiente == '*') {
						int fin = texto.indexOf("*/", pos + 2);
						if (fin < 0) {
							throw error("Comentario de bloque sin cerrar");
						}
						pos = fin + 2;
					} else {
						throw error("Caracter inesperado '/'");
					}
				} else {
					break;
				}
			}
		}

		private void entrar() {
			profundidad++;
			if (profundidad > PROFUNDIDAD_MAXIMA) {
				throw error("Profundidad maxima excedida");
			}
		}

		private void salir() {
			profundidad--;
		}

		private Object valor() {
			if (pos >= texto.length()) {
				throw error("Se esperaba un valor");
			}
			char c = texto.charAt(pos);
			if (c == '{') {
				return objeto();
			}
			if (c == '[') {
				return arreglo();
			}
			if (c == COMILLA) {
				return cadena();
			}
			if (c == '-' || (c >= '0' && c <= '9')) {
				return numero();
			}
			if (c == 't') {
				return literal("true", Boolean.TRUE);
			}
			if (c == 'f') {
				return literal("false", Boolean.FALSE);
			}
			if (c == 'n') {
				return literal("null", null);
			}
			throw error("Valor inesperado '" + c + "'");
		}

		private Object literal(String palabra, Object resultado) {
			if (!texto.startsWith(palabra, pos)) {
				throw error("Valor inesperado");
			}
			int fin = pos + palabra.length();
			if (fin < texto.length() && Character.isLetterOrDigit(texto.charAt(fin))) {
				throw error("Valor inesperado");
			}
			pos = fin;
			return resultado;
		}

		private Object objeto() {
			entrar();
			pos++;
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			while (true) {
				saltarEspacios();
				if (pos >= texto.length()) {
					throw error("Objeto sin cerrar");
				}
				char c = texto.charAt(pos);
				if (c == '}') {
					pos++;
					break;
				}
				if (c != COMILLA) {
					throw error("Se esperaba una clave entre comillas");
				}
				String clave = cadena();
				saltarEspacios();
				if (pos >= texto.length() || texto.charAt(pos) != ':') {
					throw error("Se esperaba ':' tras la clave");
				}
				pos++;
				saltarEspacios();
				mapa.put(clave, valor());
				saltarEspacios();
				if (pos >= texto.length()) {
					throw error("Objeto sin cerrar");
				}
				c = texto.charAt(pos);
				if (c == ',') {
					pos++;
				} else if (c == '}') {
					pos++;
					break;
				} else {
					throw error("Se esperaba ',' o '}'");
				}
			}
			salir();
			return mapa;
		}

		private Object arreglo() {
			entrar();
			pos++;
			List<Object> lista = new ArrayList<Object>();
			while (true) {
				saltarEspacios();
				if (pos >= texto.length()) {
					throw error("Arreglo sin cerrar");
				}
				char c = texto.charAt(pos);
				if (c == ']') {
					pos++;
					break;
				}
				lista.add(valor());
				saltarEspacios();
				if (pos >= texto.length()) {
					throw error("Arreglo sin cerrar");
				}
				c = texto.charAt(pos);
				if (c == ',') {
					pos++;
				} else if (c == ']') {
					pos++;
					break;
				} else {
					throw error("Se esperaba ',' o ']'");
				}
			}
			salir();
			return lista;
		}

		private String cadena() {
			int inicio = pos;
			pos++;
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (pos >= texto.length()) {
					throw errorEn("Cadena sin cerrar", inicio);
				}
				char c = texto.charAt(pos);
				if (c == COMILLA) {
					pos++;
					return sb.toString();
				}
				if (c < 32) {
					throw error("Caracter de control sin escapar en la cadena");
				}
				if (c != BARRA) {
					sb.append(c);
					pos++;
					continue;
				}
				pos++;
				if (pos >= texto.length()) {
					throw errorEn("Cadena sin cerrar", inicio);
				}
				char e = texto.charAt(pos);
				if (e == COMILLA || e == BARRA || e == '/') {
					sb.append(e);
				} else if (e == 'b') {
					sb.append((char) 8);
				} else if (e == 'f') {
					sb.append((char) 12);
				} else if (e == 'n') {
					sb.append(SALTO);
				} else if (e == 'r') {
					sb.append(RETORNO);
				} else if (e == 't') {
					sb.append(TABULACION);
				} else if (e == 'u') {
					if (pos + 4 >= texto.length()) {
						throw error("Secuencia unicode incompleta");
					}
					int codigo = 0;
					for (int i = 1; i <= 4; i++) {
						int digito = Character.digit(texto.charAt(pos + i), 16);
						if (digito < 0) {
							pos += i;
							throw error("Digito hexadecimal invalido en secuencia unicode");
						}
						codigo = codigo * 16 + digito;
					}
					sb.append((char) codigo);
					pos += 4;
				} else {
					throw error("Secuencia de escape invalida");
				}
				pos++;
			}
		}

		/** Lee un numero con la gramatica JSON exacta: -?(0|[1-9][0-9]*)(.[0-9]+)?([eE][+-]?[0-9]+)? */
		private Object numero() {
			int inicio = pos;
			int largo = texto.length();
			if (texto.charAt(pos) == '-') {
				pos++;
			}
			if (pos >= largo) {
				throw errorEn("Numero incompleto", inicio);
			}
			char c = texto.charAt(pos);
			if (c == '0') {
				pos++;
				if (pos < largo && texto.charAt(pos) >= '0' && texto.charAt(pos) <= '9') {
					throw error("Ceros a la izquierda no permitidos");
				}
			} else if (c >= '1' && c <= '9') {
				while (pos < largo && texto.charAt(pos) >= '0' && texto.charAt(pos) <= '9') {
					pos++;
				}
			} else {
				throw error("Numero invalido");
			}
			boolean decimal = false;
			if (pos < largo && texto.charAt(pos) == '.') {
				decimal = true;
				pos++;
				int digitos = 0;
				while (pos < largo && texto.charAt(pos) >= '0' && texto.charAt(pos) <= '9') {
					pos++;
					digitos++;
				}
				if (digitos == 0) {
					throw error("Se esperaban digitos tras el punto decimal");
				}
			}
			if (pos < largo && (texto.charAt(pos) == 'e' || texto.charAt(pos) == 'E')) {
				decimal = true;
				pos++;
				if (pos < largo && (texto.charAt(pos) == '+' || texto.charAt(pos) == '-')) {
					pos++;
				}
				int digitos = 0;
				while (pos < largo && texto.charAt(pos) >= '0' && texto.charAt(pos) <= '9') {
					pos++;
					digitos++;
				}
				if (digitos == 0) {
					throw error("Se esperaban digitos en el exponente");
				}
			}
			String texto2 = texto.substring(inicio, pos);
			if (!decimal) {
				try {
					return Long.valueOf(Long.parseLong(texto2));
				} catch (NumberFormatException e) {
					return Double.valueOf(Double.parseDouble(texto2));
				}
			}
			return Double.valueOf(Double.parseDouble(texto2));
		}
	}

	/** Escritor de JSON tolerante: serializa Map, Iterable, arreglos, cadenas, numeros, booleanos y null. */
	private static final class Escritor {

		static void valor(StringBuilder sb, Object v, boolean bonito, int nivel) {
			if (v == null) {
				sb.append("null");
			} else if (v instanceof Map) {
				objeto(sb, (Map<?, ?>) v, bonito, nivel);
			} else if (v instanceof Iterable) {
				List<Object> elementos = new ArrayList<Object>();
				for (Object o : (Iterable<?>) v) {
					elementos.add(o);
				}
				lista(sb, elementos, bonito, nivel);
			} else if (v.getClass().isArray()) {
				int n = java.lang.reflect.Array.getLength(v);
				List<Object> elementos = new ArrayList<Object>();
				for (int i = 0; i < n; i++) {
					elementos.add(java.lang.reflect.Array.get(v, i));
				}
				lista(sb, elementos, bonito, nivel);
			} else if (v instanceof Boolean) {
				sb.append(v.toString());
			} else if (v instanceof Number) {
				numero(sb, (Number) v);
			} else {
				cadena(sb, v.toString());
			}
		}

		private static void numero(StringBuilder sb, Number n) {
			if (n instanceof Double || n instanceof Float) {
				double d = n.doubleValue();
				if (Double.isNaN(d) || Double.isInfinite(d)) {
					sb.append("null");
					return;
				}
				if (d == Math.rint(d) && Math.abs(d) < 1e15) {
					sb.append((long) d).append(".0");
					return;
				}
			}
			sb.append(n.toString());
		}

		private static void indentar(StringBuilder sb, int nivel) {
			sb.append((char) 10);
			for (int i = 0; i < nivel; i++) {
				sb.append((char) 9);
			}
		}

		private static void objeto(StringBuilder sb, Map<?, ?> mapa, boolean bonito, int nivel) {
			if (mapa.isEmpty()) {
				sb.append("{}");
				return;
			}
			sb.append('{');
			boolean primero = true;
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				if (bonito) {
					indentar(sb, nivel + 1);
				}
				cadena(sb, String.valueOf(e.getKey()));
				sb.append(bonito ? ": " : ":");
				valor(sb, e.getValue(), bonito, nivel + 1);
			}
			if (bonito) {
				indentar(sb, nivel);
			}
			sb.append('}');
		}

		private static void lista(StringBuilder sb, List<Object> elementos, boolean bonito, int nivel) {
			if (elementos.isEmpty()) {
				sb.append("[]");
				return;
			}
			sb.append('[');
			for (int i = 0; i < elementos.size(); i++) {
				if (i > 0) {
					sb.append(',');
				}
				if (bonito) {
					indentar(sb, nivel + 1);
				}
				valor(sb, elementos.get(i), bonito, nivel + 1);
			}
			if (bonito) {
				indentar(sb, nivel);
			}
			sb.append(']');
		}

		private static void cadena(StringBuilder sb, String s) {
			sb.append((char) 34);
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if (c == 34 || c == 92) {
					sb.append((char) 92).append(c);
				} else if (c == 10) {
					sb.append((char) 92).append('n');
				} else if (c == 13) {
					sb.append((char) 92).append('r');
				} else if (c == 9) {
					sb.append((char) 92).append('t');
				} else if (c == 8) {
					sb.append((char) 92).append('b');
				} else if (c == 12) {
					sb.append((char) 92).append('f');
				} else if (c < 32) {
					String hex = Integer.toHexString(c);
					sb.append((char) 92).append('u');
					for (int k = hex.length(); k < 4; k++) {
						sb.append('0');
					}
					sb.append(hex);
				} else {
					sb.append(c);
				}
			}
			sb.append((char) 34);
		}
	}
}
