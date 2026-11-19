package com.asbestosstar.crashdetector.config.dmr;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonPuro;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Motor DMR en Java puro (sin dependencias, compatible con Java 8). Es el
 * proveedor de menor prioridad del formato DMR. Reutiliza el modelo de datos de
 * {@link JsonPuro}. Soporta texto DMR (objetos con =&gt;, listas, cadenas, numeros,
 * booleanos, undefined, big integer, big decimal, expression y propiedades),
 * JSON y un formato binario propio (no es compatible con el binario de JBoss).
 */
@ProbadoPor(valor = {"com.asbestosstar.crashdetector.pruebas.PruebaDmrPuro"})
public class DmrPuro extends JsonPuro implements Dmr.Motor {

	private static final char NL = (char) 10;
	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final Charset UTF8 = Charset.forName("UTF-8");
	private static final byte[] MAGIA = { 'D', 'M', 'R', 'P' };
	private static final int VERSION = 1;
	private static final int PROFUNDIDAD_MAXIMA = 512;

	@Override
	public String nombre() {
		return "dmr-puro";
	}

	/** Lee texto DMR. Si falla, intenta JSON como respaldo. */
	@Override
	public Json.Nodo leer(String textoDmr) {
		if (textoDmr == null) {
			throw new IllegalArgumentException("Texto DMR nulo");
		}
		try {
			return new Json.Nodo(new AnalizadorDmr(textoDmr).analizarDocumento(), this);
		} catch (RuntimeException e) {
			try {
				return super.leer(textoDmr);
			} catch (RuntimeException e2) {
				throw new IllegalStateException("No se pudo leer texto DMR ni JSON DMR", e2);
			}
		}
	}

	@Override
	public Json.Nodo leerJson(String json) {
		try {
			return super.leer(json);
		} catch (RuntimeException e) {
			throw new IllegalStateException("No se pudo leer JSON DMR", e);
		}
	}

	@Override
	public String escribirJson(Json.Nodo nodo) {
		return super.escribir(nodo);
	}

	/** Escritura principal: texto DMR, no JSON. */
	@Override
	public String escribir(Json.Nodo nodo) {
		StringBuilder sb = new StringBuilder();
		escribirDmr(sb, nodo.interno, 0);
		return sb.toString();
	}

	private void sangria(StringBuilder sb, int nivel) {
		for (int i = 0; i < nivel; i++) {
			sb.append("    ");
		}
	}

	private void escribirDmr(StringBuilder sb, Object v, int nivel) {
		if (v == null) {
			sb.append("undefined");
		} else if (v instanceof Map) {
			Map<?, ?> mapa = (Map<?, ?>) v;
			if (mapa.isEmpty()) {
				sb.append("{}");
				return;
			}
			sb.append('{').append(NL);
			boolean primero = true;
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				if (!primero) {
					sb.append(',').append(NL);
				}
				primero = false;
				sangria(sb, nivel + 1);
				escribirCadenaDmr(sb, String.valueOf(e.getKey()));
				sb.append(" => ");
				escribirDmr(sb, e.getValue(), nivel + 1);
			}
			sb.append(NL);
			sangria(sb, nivel);
			sb.append('}');
		} else if (v instanceof List) {
			List<?> lista = (List<?>) v;
			if (lista.isEmpty()) {
				sb.append("[]");
				return;
			}
			sb.append('[').append(NL);
			boolean primero = true;
			for (Object o : lista) {
				if (!primero) {
					sb.append(',').append(NL);
				}
				primero = false;
				sangria(sb, nivel + 1);
				escribirDmr(sb, o, nivel + 1);
			}
			sb.append(NL);
			sangria(sb, nivel);
			sb.append(']');
		} else if (v instanceof String) {
			escribirCadenaDmr(sb, (String) v);
		} else if (v instanceof Boolean) {
			sb.append(v.toString());
		} else if (v instanceof BigInteger) {
			sb.append("big integer ").append(v.toString());
		} else if (v instanceof BigDecimal) {
			sb.append("big decimal ").append(v.toString());
		} else if (v instanceof Double || v instanceof Float) {
			double d = ((Number) v).doubleValue();
			if (Double.isNaN(d) || Double.isInfinite(d)) {
				sb.append("undefined");
			} else {
				sb.append(Double.toString(d));
			}
		} else if (v instanceof Number) {
			long n = ((Number) v).longValue();
			sb.append(n);
			if (n > Integer.MAX_VALUE || n < Integer.MIN_VALUE) {
				sb.append('L');
			}
		} else {
			escribirCadenaDmr(sb, String.valueOf(v));
		}
	}

	private void escribirCadenaDmr(StringBuilder sb, String s) {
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

	/** Escribe el formato binario propio de DmrPuro (cabecera DMRP y version 1). */
	@Override
	public byte[] escribirBytes(Json.Nodo nodo) {
		try {
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream out = new DataOutputStream(bos);
			out.write(MAGIA);
			out.writeByte(VERSION);
			escribirBinario(out, nodo.interno);
			out.flush();
			return bos.toByteArray();
		} catch (IOException e) {
			throw new IllegalStateException("No se pudo escribir DMR binario", e);
		}
	}

	@Override
	public Json.Nodo leerBytes(byte[] bytes) {
		if (bytes == null) {
			throw new IllegalStateException("No se pudo leer DMR binario");
		}
		try {
			DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes));
			byte[] cabecera = new byte[MAGIA.length];
			in.readFully(cabecera);
			for (int i = 0; i < MAGIA.length; i++) {
				if (cabecera[i] != MAGIA[i]) {
					throw new IOException("Cabecera DMR binario invalida");
				}
			}
			if (in.readUnsignedByte() != VERSION) {
				throw new IOException("Version de DMR binario no soportada");
			}
			Object valor = leerBinario(in, 0);
			if (in.available() > 0) {
				throw new IOException("Datos sobrantes tras el valor binario");
			}
			return new Json.Nodo(valor, this);
		} catch (IOException e) {
			throw new IllegalStateException("No se pudo leer DMR binario", e);
		} catch (RuntimeException e) {
			throw new IllegalStateException("No se pudo leer DMR binario", e);
		}
	}

	private void escribirTextoBinario(DataOutputStream out, String s) throws IOException {
		byte[] b = s.getBytes(UTF8);
		out.writeInt(b.length);
		out.write(b);
	}

	private String leerTextoBinario(DataInputStream in) throws IOException {
		int n = in.readInt();
		if (n < 0 || n > in.available()) {
			throw new IOException("Longitud de texto invalida");
		}
		byte[] b = new byte[n];
		in.readFully(b);
		return new String(b, UTF8);
	}

	private void escribirBinario(DataOutputStream out, Object v) throws IOException {
		if (v == null) {
			out.writeByte(0);
		} else if (v instanceof String) {
			out.writeByte(1);
			escribirTextoBinario(out, (String) v);
		} else if (v instanceof Boolean) {
			out.writeByte(4);
			out.writeBoolean(((Boolean) v).booleanValue());
		} else if (v instanceof BigInteger) {
			out.writeByte(5);
			escribirTextoBinario(out, v.toString());
		} else if (v instanceof BigDecimal) {
			out.writeByte(6);
			escribirTextoBinario(out, v.toString());
		} else if (v instanceof Double || v instanceof Float) {
			out.writeByte(3);
			out.writeDouble(((Number) v).doubleValue());
		} else if (v instanceof Number) {
			out.writeByte(2);
			out.writeLong(((Number) v).longValue());
		} else if (v instanceof List) {
			List<?> lista = (List<?>) v;
			out.writeByte(7);
			out.writeInt(lista.size());
			for (Object o : lista) {
				escribirBinario(out, o);
			}
		} else if (v instanceof Map) {
			Map<?, ?> mapa = (Map<?, ?>) v;
			out.writeByte(8);
			out.writeInt(mapa.size());
			for (Map.Entry<?, ?> e : mapa.entrySet()) {
				escribirTextoBinario(out, String.valueOf(e.getKey()));
				escribirBinario(out, e.getValue());
			}
		} else {
			out.writeByte(1);
			escribirTextoBinario(out, String.valueOf(v));
		}
	}

	private Object leerBinario(DataInputStream in, int profundidad) throws IOException {
		if (profundidad > PROFUNDIDAD_MAXIMA) {
			throw new IOException("Profundidad maxima superada");
		}
		int etiqueta = in.readUnsignedByte();
		switch (etiqueta) {
			case 0:
				return null;
			case 1:
				return leerTextoBinario(in);
			case 2:
				return Long.valueOf(in.readLong());
			case 3:
				return Double.valueOf(in.readDouble());
			case 4:
				return Boolean.valueOf(in.readBoolean());
			case 5:
				return new BigInteger(leerTextoBinario(in));
			case 6:
				return new BigDecimal(leerTextoBinario(in));
			case 7: {
				int n = in.readInt();
				if (n < 0 || n > in.available()) {
					throw new IOException("Tamano de lista invalido");
				}
				List<Object> lista = new ArrayList<Object>();
				for (int i = 0; i < n; i++) {
					lista.add(leerBinario(in, profundidad + 1));
				}
				return lista;
			}
			case 8: {
				int n = in.readInt();
				if (n < 0 || n > in.available()) {
					throw new IOException("Tamano de objeto invalido");
				}
				Map<String, Object> mapa = new LinkedHashMap<String, Object>();
				for (int i = 0; i < n; i++) {
					String clave = leerTextoBinario(in);
					mapa.put(clave, leerBinario(in, profundidad + 1));
				}
				return mapa;
			}
			default:
				throw new IOException("Etiqueta binaria desconocida: " + etiqueta);
		}
	}

	/** Analizador recursivo descendente de texto DMR. */
	private static final class AnalizadorDmr {
		private final String t;
		private int pos = 0;
		private int profundidad = 0;

		AnalizadorDmr(String texto) {
			this.t = texto;
		}

		Object analizarDocumento() {
			saltarEspacios();
			Object v = analizarValor();
			saltarEspacios();
			if (pos < t.length()) {
				throw error("Texto sobrante tras el valor DMR");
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
				return analizarLista();
			}
			if (c == '(') {
				return analizarPropiedad();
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
			if (t.startsWith("undefined", pos)) {
				pos += 9;
				return null;
			}
			if (t.startsWith("big integer", pos)) {
				pos += 11;
				saltarEspacios();
				try {
					return new BigInteger(leerToken());
				} catch (NumberFormatException e) {
					throw error("big integer invalido");
				}
			}
			if (t.startsWith("big decimal", pos)) {
				pos += 11;
				saltarEspacios();
				try {
					return new BigDecimal(leerToken());
				} catch (NumberFormatException e) {
					throw error("big decimal invalido");
				}
			}
			if (t.startsWith("expression", pos)) {
				pos += 10;
				saltarEspacios();
				if (pos >= t.length() || t.charAt(pos) != COMILLA) {
					throw error("Se esperaba un texto tras expression");
				}
				return analizarCadena();
			}
			throw error("Caracter inesperado");
		}

		private void esperarFlecha() {
			saltarEspacios();
			if (!t.startsWith("=>", pos)) {
				throw error("Se esperaba =>");
			}
			pos += 2;
			saltarEspacios();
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
				esperarFlecha();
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
					throw error("Se esperaba coma o llave de cierre");
				}
			}
			profundidad--;
			return mapa;
		}

		private Object analizarLista() {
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
					throw error("Lista sin cerrar");
				}
				char c = t.charAt(pos++);
				if (c == ']') {
					break;
				}
				if (c != ',') {
					pos--;
					throw error("Se esperaba coma o corchete de cierre");
				}
			}
			profundidad--;
			return lista;
		}

		/** Propiedad DMR: ("nombre" => valor). Se representa como objeto de una clave. */
		private Object analizarPropiedad() {
			pos++;
			saltarEspacios();
			if (pos >= t.length() || t.charAt(pos) != COMILLA) {
				throw error("Se esperaba un nombre de propiedad");
			}
			String clave = analizarCadena();
			esperarFlecha();
			Object valor = analizarValor();
			saltarEspacios();
			if (pos >= t.length() || t.charAt(pos) != ')') {
				throw error("Se esperaba cierre de propiedad");
			}
			pos++;
			LinkedHashMap<String, Object> mapa = new LinkedHashMap<String, Object>();
			mapa.put(clave, valor);
			return mapa;
		}

		private String leerToken() {
			int inicio = pos;
			while (pos < t.length() && "0123456789+-.eE".indexOf(t.charAt(pos)) >= 0) {
				pos++;
			}
			if (inicio == pos) {
				throw error("Numero esperado");
			}
			return t.substring(inicio, pos);
		}

		private Object analizarNumero() {
			String token = leerToken();
			boolean largo = pos < t.length() && t.charAt(pos) == 'L';
			if (largo) {
				pos++;
			}
			boolean decimal = token.indexOf('.') >= 0 || token.indexOf('e') >= 0 || token.indexOf('E') >= 0;
			try {
				if (decimal) {
					return Double.valueOf(token);
				}
				try {
					return Long.valueOf(token);
				} catch (NumberFormatException e) {
					if (largo) {
						throw e;
					}
					return new BigInteger(token);
				}
			} catch (NumberFormatException e) {
				throw error("Numero invalido");
			}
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
	}
}
