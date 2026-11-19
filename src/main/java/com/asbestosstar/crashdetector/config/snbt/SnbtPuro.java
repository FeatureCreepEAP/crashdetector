package com.asbestosstar.crashdetector.config.snbt;

import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.config.nbt.NbtPuro;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Motor SNBT (NBT en texto) en Java puro, sin dependencias externas.
 *
 * El analizador y el escritor son independientes de NbtPuro: esta clase solo
 * hereda de NbtPuro las operaciones sobre el modelo de datos (Byte, Short,
 * Integer, Long, Float, Double, String, byte[], int[], long[], List y Map).
 *
 * Reglas que sigue (equivalentes a TagParser y SnbtPrinterTagVisitor de vanilla):
 * sufijos b, s, l, f, d sin distinguir mayusculas; entero sin sufijo es Integer;
 * decimal o con exponente sin sufijo es Double; true y false son Byte 1 y 0;
 * cadenas con comillas dobles o simples; claves y cadenas sin comillas con
 * [0-9A-Za-z_.+-]; arreglos tipados [B;, [I; y [L;.
 *
 * Homogeneidad de listas: se sigue vanilla. El primer elemento fija el tipo y un
 * elemento de otro tipo es un error. Una lista vacia es valida.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaSnbtPuro" })
public class SnbtPuro extends NbtPuro {

	public static final int PROFUNDIDAD_MAXIMA = 512;

	/** Error de sintaxis SNBT con posicion, linea y columna (base 1). */
	public static final class ErrorSnbt extends IllegalArgumentException {
		private static final long serialVersionUID = 1L;
		private final int posicion;
		private final int linea;
		private final int columna;

		ErrorSnbt(String mensaje, String texto, int pos) {
			super("SNBT invalido: " + mensaje + " (posicion " + pos + ", " + lineaDe(texto, pos) + ":" + columnaDe(texto, pos) + ")");
			this.posicion = pos;
			this.linea = lineaDe(texto, pos);
			this.columna = columnaDe(texto, pos);
		}

		private static int lineaDe(String texto, int pos) {
			int n = 1;
			for (int i = 0; i < pos && i < texto.length(); i++) {
				if (texto.charAt(i) == (char) 10) n++;
			}
			return n;
		}

		private static int columnaDe(String texto, int pos) {
			int c = 1;
			for (int i = 0; i < pos && i < texto.length(); i++) {
				c = texto.charAt(i) == (char) 10 ? 1 : c + 1;
			}
			return c;
		}

		public int posicion() { return posicion; }

		public int linea() { return linea; }

		public int columna() { return columna; }
	}

	@Override
	public String nombre() {
		return "snbt-puro";
	}

	@Override
	public Nbt.Nodo leerSnbt(String snbt) {
		return new Nbt.Nodo(analizar(snbt), this);
	}

	@Override
	public String escribirSnbt(Nbt.Nodo nodo) {
		if (nodo == null) throw new IllegalArgumentException("nodo no puede ser null");
		return escribir(nodo.interno, false);
	}

	private static final char DOBLE = (char) 34;
	private static final char SIMPLE = (char) 39;
	private static final char BARRA = (char) 92;
	private static final char SALTO = (char) 10;

	/** Analiza un texto SNBT y devuelve el modelo de datos. */
	public static Object analizar(String snbt) {
		if (snbt == null) {
			throw new IllegalArgumentException("snbt no puede ser null");
		}
		Analizador a = new Analizador(snbt);
		Object v = a.valor(0);
		a.saltar();
		if (a.pos < snbt.length()) {
			throw a.error("contenido sobrante tras el valor");
		}
		return v;
	}

	/** Analizador recursivo descendente de SNBT. */
	private static final class Analizador {
		final String texto;
		int pos;

		Analizador(String texto) {
			this.texto = texto;
		}

		ErrorSnbt error(String mensaje) {
			return new ErrorSnbt(mensaje, texto, pos);
		}

		void saltar() {
			while (pos < texto.length() && Character.isWhitespace(texto.charAt(pos))) {
				pos++;
			}
		}

		boolean sigue(char c) {
			return pos < texto.length() && texto.charAt(pos) == c;
		}

		void esperar(char c) {
			saltar();
			if (!sigue(c)) {
				throw error("se esperaba '" + c + "'");
			}
			pos++;
		}

		Object valor(int prof) {
			if (prof > PROFUNDIDAD_MAXIMA) {
				throw error("profundidad maxima excedida");
			}
			saltar();
			if (pos >= texto.length()) {
				throw error("fin de texto inesperado");
			}
			char c = texto.charAt(pos);
			if (c == '{') return compuesto(prof);
			if (c == '[') return lista(prof);
			if (c == DOBLE || c == SIMPLE) return cadena();
			return interpretar(token());
		}

		Object compuesto(int prof) {
			pos++;
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			saltar();
			if (sigue('}')) {
				pos++;
				return mapa;
			}
			while (true) {
				saltar();
				String clave = (sigue(DOBLE) || sigue(SIMPLE)) ? cadena() : token();
				esperar(':');
				mapa.put(clave, valor(prof + 1));
				saltar();
				if (pos >= texto.length()) {
					throw error("compuesto sin cerrar");
				}
				char c = texto.charAt(pos++);
				if (c == '}') {
					return mapa;
				}
				if (c != ',') {
					pos--;
					throw error("se esperaba ',' o '}'");
				}
				saltar();
				if (sigue('}')) {
					pos++;
					return mapa;
				}
			}
		}

		String cadena() {
			char comilla = texto.charAt(pos++);
			StringBuilder sb = new StringBuilder();
			while (pos < texto.length()) {
				char c = texto.charAt(pos++);
				if (c == comilla) {
					return sb.toString();
				}
				if (c != BARRA) {
					sb.append(c);
					continue;
				}
				if (pos >= texto.length()) {
					break;
				}
				char s = texto.charAt(pos++);
				if (s == 'n') sb.append(SALTO);
				else if (s == 't') sb.append((char) 9);
				else if (s == 'r') sb.append((char) 13);
				else if (s == 'b') sb.append((char) 8);
				else if (s == 'f') sb.append((char) 12);
				else if (s == 's') sb.append(' ');
				else if (s == 'x') sb.append((char) hexadecimal(2));
				else if (s == 'u') sb.append((char) hexadecimal(4));
				else if (s == BARRA || s == DOBLE || s == SIMPLE) sb.append(s);
				else {
					pos--;
					throw error("secuencia de escape no valida");
				}
			}
			throw error("cadena sin cerrar");
		}

		int hexadecimal(int digitos) {
			if (pos + digitos > texto.length()) {
				throw error("escape hexadecimal incompleto");
			}
			int valor = 0;
			for (int i = 0; i < digitos; i++) {
				int d = Character.digit(texto.charAt(pos + i), 16);
				if (d < 0) {
					throw error("digito hexadecimal no valido");
				}
				valor = valor * 16 + d;
			}
			pos += digitos;
			return valor;
		}

		String token() {
			int inicio = pos;
			while (pos < texto.length() && esDeToken(texto.charAt(pos))) {
				pos++;
			}
			if (pos == inicio) {
				throw error("se esperaba un valor o una clave");
			}
			return texto.substring(inicio, pos);
		}

		Object lista(int prof) {
			pos++;
			char tipo = 0;
			if (pos + 1 < texto.length() && texto.charAt(pos + 1) == ';') {
				char t = texto.charAt(pos);
				if (t == 'B' || t == 'I' || t == 'L') {
					tipo = t;
					pos += 2;
				}
			}
			List<Object> elementos = new ArrayList<Object>();
			saltar();
			if (sigue(']')) {
				pos++;
			} else {
				while (true) {
					elementos.add(valor(prof + 1));
					saltar();
					if (pos >= texto.length()) {
						throw error("lista sin cerrar");
					}
					char c = texto.charAt(pos++);
					if (c == ']') {
						break;
					}
					if (c != ',') {
						pos--;
						throw error("se esperaba ',' o ']'");
					}
					saltar();
					if (sigue(']')) {
						pos++;
						break;
					}
				}
			}
			if (tipo != 0) {
				return arreglo(tipo, elementos);
			}
			int id = -1;
			for (Object e : elementos) {
				int actual = idDeTipo(e);
				if (id == -1) {
					id = actual;
				} else if (actual != id) {
					throw error("lista con elementos de tipos distintos");
				}
			}
			return elementos;
		}

		Object arreglo(char tipo, List<Object> elementos) {
			int n = elementos.size();
			byte[] bytes = tipo == 'B' ? new byte[n] : null;
			int[] enteros = tipo == 'I' ? new int[n] : null;
			long[] largos = tipo == 'L' ? new long[n] : null;
			for (int i = 0; i < n; i++) {
				Object e = elementos.get(i);
				boolean valido;
				if (tipo == 'B') {
					valido = e instanceof Byte;
				} else if (tipo == 'I') {
					valido = e instanceof Byte || e instanceof Short || e instanceof Integer;
				} else {
					valido = e instanceof Byte || e instanceof Short || e instanceof Integer || e instanceof Long;
				}
				if (!valido) {
					throw error("elemento no valido para el arreglo tipado [" + tipo + ";");
				}
				Number numero = (Number) e;
				if (bytes != null) bytes[i] = numero.byteValue();
				if (enteros != null) enteros[i] = numero.intValue();
				if (largos != null) largos[i] = numero.longValue();
			}
			if (bytes != null) return bytes;
			if (enteros != null) return enteros;
			return largos;
		}

		Object interpretar(String t) {
			if (t.equalsIgnoreCase("true")) return Byte.valueOf((byte) 1);
			if (t.equalsIgnoreCase("false")) return Byte.valueOf((byte) 0);
			try {
				if (esEnteroSimple(t)) {
					return Integer.valueOf(Integer.parseInt(t));
				}
				if (t.length() > 1) {
					String cuerpo = t.substring(0, t.length() - 1);
					char u = Character.toLowerCase(t.charAt(t.length() - 1));
					if (esEnteroSimple(cuerpo)) {
						if (u == 'b') return Byte.valueOf(Byte.parseByte(cuerpo));
						if (u == 's') return Short.valueOf(Short.parseShort(cuerpo));
						if (u == 'l') return Long.valueOf(Long.parseLong(cuerpo));
					}
					if (u == 'f' && esDecimal(cuerpo, false)) return Float.valueOf(Float.parseFloat(cuerpo));
					if (u == 'd' && esDecimal(cuerpo, false)) return Double.valueOf(Double.parseDouble(cuerpo));
				}
				if (esDecimal(t, true)) {
					return Double.valueOf(Double.parseDouble(t));
				}
			} catch (NumberFormatException e) {
				// Fuera de rango: se trata como cadena sin comillas, igual que vanilla.
			}
			return t;
		}
	}

	static boolean esDeToken(char c) {
		return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-'
				|| c == '.' || c == '+';
	}

	static boolean esEnteroSimple(String t) {
		int i = (t.length() > 0 && (t.charAt(0) == '-' || t.charAt(0) == '+')) ? 1 : 0;
		if (i >= t.length()) {
			return false;
		}
		for (; i < t.length(); i++) {
			if (t.charAt(i) < '0' || t.charAt(i) > '9') {
				return false;
			}
		}
		return true;
	}

	/** Indica si el texto es un decimal; con exigirMarca debe tener punto o exponente. */
	static boolean esDecimal(String t, boolean exigirMarca) {
		boolean digito = false;
		boolean marca = false;
		for (int i = 0; i < t.length(); i++) {
			char c = t.charAt(i);
			if (c >= '0' && c <= '9') {
				digito = true;
			} else if (c == '.' || c == 'e' || c == 'E') {
				marca = true;
			} else if (c != '-' && c != '+') {
				return false;
			}
		}
		return digito && (marca || !exigirMarca);
	}

	/** Identificador de tipo NBT usado para comprobar la homogeneidad de las listas. */
	static int idDeTipo(Object v) {
		if (v instanceof Byte) return 1;
		if (v instanceof Short) return 2;
		if (v instanceof Integer) return 3;
		if (v instanceof Long) return 4;
		if (v instanceof Float) return 5;
		if (v instanceof Double) return 6;
		if (v instanceof byte[]) return 7;
		if (v instanceof String) return 8;
		if (v instanceof List) return 9;
		if (v instanceof Map) return 10;
		if (v instanceof int[]) return 11;
		if (v instanceof long[]) return 12;
		throw new IllegalArgumentException("Valor NBT no valido: " + (v == null ? "null" : v.getClass().getName()));
	}

	/** Escribe el modelo de datos como SNBT; con bonito usa sangria de tabuladores. */
	public static String escribir(Object valor, boolean bonito) {
		StringBuilder sb = new StringBuilder();
		escribirValor(sb, valor, bonito, 0);
		return sb.toString();
	}

	private static void escribirValor(StringBuilder sb, Object v, boolean bonito, int nivel) {
		if (nivel > PROFUNDIDAD_MAXIMA) {
			throw new IllegalArgumentException("Profundidad maxima excedida al escribir SNBT");
		}
		if (v instanceof Byte) {
			sb.append(v).append('b');
		} else if (v instanceof Short) {
			sb.append(v).append('s');
		} else if (v instanceof Integer) {
			sb.append(v);
		} else if (v instanceof Long) {
			sb.append(v).append('L');
		} else if (v instanceof Float) {
			sb.append(v).append('f');
		} else if (v instanceof Double) {
			sb.append(v).append('d');
		} else if (v instanceof String) {
			escribirCadena(sb, (String) v);
		} else if (v instanceof byte[]) {
			byte[] a = (byte[]) v;
			sb.append("[B;");
			for (int i = 0; i < a.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(a[i]).append('b');
			}
			sb.append(']');
		} else if (v instanceof int[]) {
			int[] a = (int[]) v;
			sb.append("[I;");
			for (int i = 0; i < a.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(a[i]);
			}
			sb.append(']');
		} else if (v instanceof long[]) {
			long[] a = (long[]) v;
			sb.append("[L;");
			for (int i = 0; i < a.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(a[i]).append('L');
			}
			sb.append(']');
		} else if (v instanceof List) {
			escribirLista(sb, (List<?>) v, bonito, nivel);
		} else if (v instanceof Map) {
			escribirCompuesto(sb, (Map<?, ?>) v, bonito, nivel);
		} else {
			idDeTipo(v);
		}
	}

	/** Escribe una cadena eligiendo la comilla como el juego original. */
	private static void escribirCadena(StringBuilder sb, String s) {
		final char barra = (char) 92;
		final char simple = (char) 39;
		char comilla = '"';
		if (s.indexOf('"') >= 0 && s.indexOf(simple) < 0) {
			comilla = simple;
		}
		sb.append(comilla);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == barra || c == comilla) {
				sb.append(barra).append(c);
			} else if (c == (char) 10) {
				sb.append(barra).append('n');
			} else if (c == (char) 13) {
				sb.append(barra).append('r');
			} else if (c == (char) 9) {
				sb.append(barra).append('t');
			} else {
				sb.append(c);
			}
		}
		sb.append(comilla);
	}

	/** Escribe una clave sin comillas si solo contiene caracteres de token. */
	private static void escribirClave(StringBuilder sb, String clave) {
		boolean simpleClave = clave.length() > 0;
		for (int i = 0; simpleClave && i < clave.length(); i++) {
			if (!esDeToken(clave.charAt(i))) {
				simpleClave = false;
			}
		}
		if (simpleClave) {
			sb.append(clave);
		} else {
			escribirCadena(sb, clave);
		}
	}

	private static void sangrar(StringBuilder sb, int nivel) {
		sb.append((char) 10);
		for (int i = 0; i < nivel; i++) {
			sb.append('	');
		}
	}

	/** Escribe una lista: compacta o con sangrado de tabuladores. */
	private static void escribirLista(StringBuilder sb, List<?> lista, boolean bonito, int nivel) {
		if (lista.isEmpty()) {
			sb.append("[]");
			return;
		}
		sb.append('[');
		boolean primero = true;
		for (Object elemento : lista) {
			if (!primero) {
				sb.append(',');
			}
			primero = false;
			if (bonito) {
				sangrar(sb, nivel + 1);
			}
			escribirValor(sb, elemento, bonito, nivel + 1);
		}
		if (bonito) {
			sangrar(sb, nivel);
		}
		sb.append(']');
	}

	/** Escribe un compuesto: compacto o con sangrado de tabuladores. */
	private static void escribirCompuesto(StringBuilder sb, Map<?, ?> mapa, boolean bonito, int nivel) {
		if (mapa.isEmpty()) {
			sb.append("{}");
			return;
		}
		sb.append('{');
		boolean primero = true;
		for (Map.Entry<?, ?> entrada : mapa.entrySet()) {
			if (!primero) {
				sb.append(',');
			}
			primero = false;
			if (bonito) {
				sangrar(sb, nivel + 1);
			}
			escribirClave(sb, String.valueOf(entrada.getKey()));
			sb.append(':');
			if (bonito) {
				sb.append(' ');
			}
			escribirValor(sb, entrada.getValue(), bonito, nivel + 1);
		}
		if (bonito) {
			sangrar(sb, nivel);
		}
		sb.append('}');
	}

}
