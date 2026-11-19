package com.asbestosstar.crashdetector.config.json;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Motor JSON en Java puro (sin dependencias, compatible con Java 8). Es el
 * proveedor de menor prioridad del formato JSON.
 */
@ProbadoPor(valor = {"com.asbestosstar.crashdetector.pruebas.PruebaJsonPuro"})
public class JsonPuro implements Json.Motor {

	@Override
	public String nombre() {
		return "json-puro";
	}

	@Override
	public Json.Nodo leer(String json) {
		if (json == null) {
			throw new IllegalArgumentException("JSON invalido para json-puro");
		}
		try {
			Analizador a = new Analizador(json);
			Object obj = a.analizarDocumento();
			return new Json.Nodo(obj, this);
		} catch (RuntimeException e) {
			throw new IllegalArgumentException("JSON invalido para json-puro", e);
		}
	}

	@Override
	public Json.Nodo crearObjeto() {
		return new Json.Nodo(new LinkedHashMap<String, Object>(), this);
	}

	@Override
	public String escribir(Json.Nodo nodo) {
		StringBuilder sb = new StringBuilder();
		escribirValor(sb, nodo.interno);
		return sb.toString();
	}

	@Override
	public boolean esObjeto(Json.Nodo nodo) {
		return nodo.interno == null || nodo.interno instanceof Map;
	}

	@Override
	public boolean esArreglo(Json.Nodo nodo) {
		return nodo.interno instanceof List;
	}

	@Override
	public List<String> claves(Json.Nodo nodo) {
		if (!(nodo.interno instanceof Map)) {
			return new ArrayList<String>();
		}
		return new ArrayList<String>(((Map<String, Object>) nodo.interno).keySet());
	}

	@Override
	@SuppressWarnings("unchecked")
	public Json.Nodo obtener(Json.Nodo actual, String nombre) {
		if (actual.interno == null) {
			actual.interno = new LinkedHashMap<String, Object>();
			reemplazarEnPadre(actual);
		}
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<String, Object> mapa = (Map<String, Object>) actual.interno;
		if (!mapa.containsKey(nombre)) {
			mapa.put(nombre, null);
		}
		return new Json.Nodo(mapa.get(nombre), this, mapa, nombre, null);
	}

	@Override
	public boolean eliminar(Json.Nodo actual, String nombre) {
		if (actual.interno == null) {
			return false;
		}
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<?, ?> mapa = (Map<?, ?>) actual.interno;
		boolean existia = mapa.containsKey(nombre);
		mapa.remove(nombre);
		return existia;
	}

	@Override
	public Json.Nodo poner(Json.Nodo actual, Object valor) {
		actual.interno = normalizar(valor);
		reemplazarEnPadre(actual);
		return actual;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Json.Nodo agregar(Json.Nodo actual, Object valor) {
		if (actual.interno == null) {
			actual.interno = new ArrayList<Object>();
			reemplazarEnPadre(actual);
		}
		if (!(actual.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<Object> lista = (List<Object>) actual.interno;
		Object v = normalizar(valor);
		lista.add(v);
		return new Json.Nodo(v, this, lista, null, Integer.valueOf(lista.size() - 1));
	}

	@Override
	public Json.Nodo agregarNodo(Json.Nodo actual, Json.Nodo valorNodo) {
		return agregar(actual, valorNodo);
	}

	@Override
	public int tamano(Json.Nodo nodo) {
		if (nodo.interno instanceof List) {
			return ((List<?>) nodo.interno).size();
		}
		return 0;
	}

	@Override
	public Json.Nodo en(Json.Nodo nodo, int indice) {
		if (!(nodo.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<?> lista = (List<?>) nodo.interno;
		return new Json.Nodo(lista.get(indice), this, lista, null, Integer.valueOf(indice));
	}

	@Override
	public String comoCadena(Json.Nodo nodo) {
		if (nodo.interno == null) {
			return null;
		}
		if (nodo.interno instanceof Map || nodo.interno instanceof List) {
			return escribir(nodo);
		}
		return String.valueOf(nodo.interno);
	}

	@Override
	public int comoEntero(Json.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).intValue();
		}
		throw new IllegalStateException("No es numero entero");
	}

	@Override
	public long comoLargo(Json.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).longValue();
		}
		throw new IllegalStateException("No es numero");
	}

	@Override
	public boolean comoBooleano(Json.Nodo nodo) {
		if (nodo.interno instanceof Boolean) {
			return ((Boolean) nodo.interno).booleanValue();
		}
		throw new IllegalStateException("No es booleano");
	}

	@Override
	public double comoDouble(Json.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).doubleValue();
		}
		throw new IllegalStateException("No es numero");
	}

	private static final char BARRA = (char) 92;

	private Object normalizar(Object valor) {
		if (valor == null) {
			return null;
		}
		if (valor instanceof Json.Nodo) {
			return ((Json.Nodo) valor).interno;
		}
		if (valor instanceof String || valor instanceof Number || valor instanceof Boolean
				|| valor instanceof Map || valor instanceof List) {
			return valor;
		}
		throw new IllegalArgumentException("Tipo no soportado: " + valor.getClass().getName());
	}

	@SuppressWarnings("unchecked")
	private void reemplazarEnPadre(Json.Nodo nodo) {
		if (nodo.padre instanceof Map && nodo.claveEnPadre != null) {
			((Map<String, Object>) nodo.padre).put(nodo.claveEnPadre, nodo.interno);
		} else if (nodo.padre instanceof List && nodo.indiceEnPadre != null) {
			List<Object> lista = (List<Object>) nodo.padre;
			int indice = nodo.indiceEnPadre.intValue();
			while (lista.size() <= indice) {
				lista.add(null);
			}
			lista.set(indice, nodo.interno);
		}
	}

	private void escribirValor(StringBuilder sb, Object v) {
		if (v == null) {
			sb.append("null");
		} else if (v instanceof Map) {
			sb.append('{');
			boolean primero = true;
			for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
				if (!primero) {
					sb.append(',');
				}
				primero = false;
				escribirCadena(sb, String.valueOf(e.getKey()));
				sb.append(':');
				escribirValor(sb, e.getValue());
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
				escribirValor(sb, o);
			}
			sb.append(']');
		} else if (v instanceof String) {
			escribirCadena(sb, (String) v);
		} else if (v instanceof Double && (((Double) v).isNaN() || ((Double) v).isInfinite())) {
			sb.append("null");
		} else if (v instanceof Number || v instanceof Boolean) {
			sb.append(v.toString());
		} else {
			escribirCadena(sb, String.valueOf(v));
		}
	}

	private static final char COMILLA = (char) 34;

	/** Escribe una cadena JSON escapando comillas, barras y caracteres de control. */
	private void escribirCadena(StringBuilder sb, String s) {
		sb.append(COMILLA);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == COMILLA || c == BARRA) {
				sb.append(BARRA).append(c);
			} else if (c == 10) {
				sb.append(BARRA).append('n');
			} else if (c == 13) {
				sb.append(BARRA).append('r');
			} else if (c == 9) {
				sb.append(BARRA).append('t');
			} else if (c == 8) {
				sb.append(BARRA).append('b');
			} else if (c == 12) {
				sb.append(BARRA).append('f');
			} else if (c < 32) {
				String h = Integer.toHexString(c);
				sb.append(BARRA).append('u');
				for (int k = h.length(); k < 4; k++) {
					sb.append('0');
				}
				sb.append(h);
			} else {
				sb.append(c);
			}
		}
		sb.append(COMILLA);
	}

	/** Analizador recursivo descendente de JSON estricto (RFC 8259). */
	private static final class Analizador {
		private static final int PROFUNDIDAD_MAXIMA = 512;
		private final String t;
		private int pos = 0;
		private int profundidad = 0;

		Analizador(String texto) {
			this.t = texto;
		}

		Object analizarDocumento() {
			saltarEspacios();
			Object v = analizarValor();
			saltarEspacios();
			if (pos < t.length()) {
				throw error("Texto sobrante tras el valor JSON");
			}
			return v;
		}

		private IllegalArgumentException error(String mensaje) {
			return new IllegalArgumentException(mensaje + " en la posicion " + pos);
		}

		private void saltarEspacios() {
			while (pos < t.length()) {
				char c = t.charAt(pos);
				if (c == 32 || c == 9 || c == 10 || c == 13) {
					pos++;
				} else {
					break;
				}
			}
		}

		private Object analizarValor() {
			if (pos >= t.length()) {
				throw error("Fin de texto inesperado");
			}
			char c = t.charAt(pos);
			if (c == '{') {
				return analizarObjeto();
			}
			if (c == '[') {
				return analizarArreglo();
			}
			if (c == COMILLA) {
				return analizarCadena();
			}
			if (c == '-' || (c >= '0' && c <= '9')) {
				return analizarNumero();
			}
			if (t.startsWith("true", pos)) {
				pos += 4;
				return Boolean.TRUE;
			}
			if (t.startsWith("false", pos)) {
				pos += 5;
				return Boolean.FALSE;
			}
			if (t.startsWith("null", pos)) {
				pos += 4;
				return null;
			}
			throw error("Caracter inesperado");
		}

		private Object analizarObjeto() {
			if (++profundidad > PROFUNDIDAD_MAXIMA) {
				throw error("Profundidad maxima superada");
			}
			pos++;
			LinkedHashMap<String, Object> mapa = new LinkedHashMap<String, Object>();
			saltarEspacios();
			if (pos < t.length() && t.charAt(pos) == '}') {
				pos++;
				profundidad--;
				return mapa;
			}
			while (true) {
				saltarEspacios();
				if (pos >= t.length() || t.charAt(pos) != COMILLA) {
					throw error("Se esperaba una clave de texto");
				}
				String clave = analizarCadena();
				saltarEspacios();
				if (pos >= t.length() || t.charAt(pos) != ':') {
					throw error("Se esperaba ':'");
				}
				pos++;
				saltarEspacios();
				mapa.put(clave, analizarValor());
				saltarEspacios();
				if (pos >= t.length()) {
					throw error("Objeto sin cerrar");
				}
				char c = t.charAt(pos++);
				if (c == '}') {
					break;
				}
				if (c != ',') {
					pos--;
					throw error("Se esperaba ',' o '}'");
				}
			}
			profundidad--;
			return mapa;
		}

		private Object analizarArreglo() {
			if (++profundidad > PROFUNDIDAD_MAXIMA) {
				throw error("Profundidad maxima superada");
			}
			pos++;
			ArrayList<Object> lista = new ArrayList<Object>();
			saltarEspacios();
			if (pos < t.length() && t.charAt(pos) == ']') {
				pos++;
				profundidad--;
				return lista;
			}
			while (true) {
				saltarEspacios();
				lista.add(analizarValor());
				saltarEspacios();
				if (pos >= t.length()) {
					throw error("Arreglo sin cerrar");
				}
				char c = t.charAt(pos++);
				if (c == ']') {
					break;
				}
				if (c != ',') {
					pos--;
					throw error("Se esperaba ',' o ']'");
				}
			}
			profundidad--;
			return lista;
		}

		private String analizarCadena() {
			pos++;
			StringBuilder sb = new StringBuilder();
			while (true) {
				if (pos >= t.length()) {
					throw error("Texto sin cerrar");
				}
				char c = t.charAt(pos++);
				if (c == COMILLA) {
					break;
				}
				if (c < 32) {
					pos--;
					throw error("Caracter de control dentro del texto");
				}
				if (c != BARRA) {
					sb.append(c);
					continue;
				}
				if (pos >= t.length()) {
					throw error("Secuencia de escape incompleta");
				}
				char e = t.charAt(pos++);
				switch (e) {
					case COMILLA: sb.append(COMILLA); break;
					case BARRA: sb.append(BARRA); break;
					case '/': sb.append('/'); break;
					case 'b': sb.append((char) 8); break;
					case 'f': sb.append((char) 12); break;
					case 'n': sb.append((char) 10); break;
					case 'r': sb.append((char) 13); break;
					case 't': sb.append((char) 9); break;
					case 'u':
						if (pos + 4 > t.length()) {
							throw error("Escape unicode incompleto");
						}
						int cp = 0;
						for (int i = 0; i < 4; i++) {
							int d = Character.digit(t.charAt(pos + i), 16);
							if (d < 0) {
								throw error("Escape unicode invalido");
							}
							cp = cp * 16 + d;
						}
						pos += 4;
						sb.append((char) cp);
						break;
					default:
						pos--;
						throw error("Escape invalido");
				}
			}
			return sb.toString();
		}

		private boolean hayDigito() {
			return pos < t.length() && t.charAt(pos) >= '0' && t.charAt(pos) <= '9';
		}

		private Object analizarNumero() {
			int inicio = pos;
			if (t.charAt(pos) == '-') {
				pos++;
			}
			if (pos >= t.length()) {
				throw error("Numero incompleto");
			}
			char c = t.charAt(pos);
			if (c == '0') {
				pos++;
				if (hayDigito()) {
					throw error("Cero inicial no permitido");
				}
			} else if (c >= '1' && c <= '9') {
				while (hayDigito()) {
					pos++;
				}
			} else {
				throw error("Numero invalido");
			}
			boolean entero = true;
			if (pos < t.length() && t.charAt(pos) == '.') {
				entero = false;
				pos++;
				int d = pos;
				while (hayDigito()) {
					pos++;
				}
				if (pos == d) {
					throw error("Fraccion invalida");
				}
			}
			if (pos < t.length() && (t.charAt(pos) == 'e' || t.charAt(pos) == 'E')) {
				entero = false;
				pos++;
				if (pos < t.length() && (t.charAt(pos) == '+' || t.charAt(pos) == '-')) {
					pos++;
				}
				int d = pos;
				while (hayDigito()) {
					pos++;
				}
				if (pos == d) {
					throw error("Exponente invalido");
				}
			}
			String s = t.substring(inicio, pos);
			if (entero) {
				try {
					return Long.valueOf(s);
				} catch (NumberFormatException e) {
					return new java.math.BigInteger(s);
				}
			}
			return Double.valueOf(s);
		}
	}
	
}
