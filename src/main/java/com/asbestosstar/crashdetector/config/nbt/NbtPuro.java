package com.asbestosstar.crashdetector.config.nbt;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Motor NBT en Java puro, sin dependencias externas y compatible con Java 8.
 *
 * Implementa el formato binario completo (los 12 tipos de etiqueta mas End),
 * la compresion gzip y el texto SNBT. Los valores internos son objetos Java
 * normales: Byte, Short, Integer, Long, Float, Double, String, byte[], int[],
 * long[], List y Map (LinkedHashMap). Es el motor de menor prioridad.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaNbtPuro" })
public class NbtPuro implements Nbt.Motor {

	private static final int PROFUNDIDAD_MAXIMA = 512;
	private static final char BARRA = (char) 92;
	private static final char COMILLA = (char) 34;
	private static final char COMILLA_SIMPLE = (char) 39;

	@Override
	public String nombre() {
		return "nbt-puro";
	}

	@Override
	public Nbt.Nodo leer(byte[] datos) {
		return leer(datos, false);
	}

	@Override
	public Nbt.Nodo leer(byte[] datos, boolean comprimidoGzip) {
		if (datos == null)
			throw new IllegalArgumentException("datos no puede ser null");
		byte[] crudos = comprimidoGzip ? descomprimir(datos) : datos;
		return new Nbt.Nodo(leerRaiz(crudos), this);
	}

	@Override
	public Nbt.Nodo leerAuto(byte[] datos) {
		if (datos == null)
			throw new IllegalArgumentException("datos no puede ser null");
		return leer(datos, esGzip(datos));
	}

	@Override
	public Nbt.Nodo leerArchivo(File archivo) {
		if (archivo == null)
			throw new IllegalArgumentException("archivo no puede ser null");
		try {
			return leerAuto(Files.readAllBytes(archivo.toPath()));
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo leer archivo NBT: " + archivo, e);
		}
	}

	@Override
	public byte[] escribirBytes(Nbt.Nodo nodo) {
		return escribirBytes(nodo, true);
	}

	@Override
	public byte[] escribirBytes(Nbt.Nodo nodo, boolean comprimirGzip) {
		if (nodo == null)
			throw new IllegalArgumentException("nodo no puede ser null");
		return serializar(valor(nodo), comprimirGzip);
	}

	@Override
	public void escribirArchivo(Nbt.Nodo nodo, File archivo) {
		escribirArchivo(nodo, archivo, true);
	}

	@Override
	public void escribirArchivo(Nbt.Nodo nodo, File archivo, boolean comprimirGzip) {
		if (archivo == null)
			throw new IllegalArgumentException("archivo no puede ser null");
		try {
			Files.write(archivo.toPath(), escribirBytes(nodo, comprimirGzip));
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo escribir archivo NBT: " + archivo, e);
		}
	}


	private static boolean esGzip(byte[] datos) {
		return datos.length >= 2 && (datos[0] & 0xFF) == 0x1F && (datos[1] & 0xFF) == 0x8B;
	}

	private static byte[] descomprimir(byte[] datos) {
		try (GZIPInputStream entrada = new GZIPInputStream(new ByteArrayInputStream(datos))) {
			ByteArrayOutputStream salida = new ByteArrayOutputStream();
			byte[] buffer = new byte[4096];
			int n;
			while ((n = entrada.read(buffer)) != -1) {
				salida.write(buffer, 0, n);
			}
			return salida.toByteArray();
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo leer NBT", e);
		}
	}

	/** Lee la etiqueta raiz (con su nombre, que se descarta). */
	private Object leerRaiz(byte[] crudos) {
		try (DataInputStream entrada = new DataInputStream(new ByteArrayInputStream(crudos))) {
			int id = entrada.readUnsignedByte();
			if (id == 0) {
				throw new IOException("La etiqueta raiz no puede ser End");
			}
			entrada.readUTF();
			return leerCarga(entrada, id, 0);
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo leer NBT", e);
		}
	}

	/** Valida una longitud contra los bytes que quedan por leer. */
	private static int longitud(DataInputStream entrada, int tamanoElemento) throws IOException {
		int n = entrada.readInt();
		if (n < 0 || (long) n * tamanoElemento > entrada.available()) {
			throw new IOException("Longitud NBT invalida: " + n);
		}
		return n;
	}

	private Object leerCarga(DataInputStream entrada, int id, int profundidad) throws IOException {
		if (profundidad > PROFUNDIDAD_MAXIMA) {
			throw new IOException("Profundidad NBT excedida");
		}
		switch (id) {
		case 1:
			return Byte.valueOf(entrada.readByte());
		case 2:
			return Short.valueOf(entrada.readShort());
		case 3:
			return Integer.valueOf(entrada.readInt());
		case 4:
			return Long.valueOf(entrada.readLong());
		case 5:
			return Float.valueOf(entrada.readFloat());
		case 6:
			return Double.valueOf(entrada.readDouble());
		case 7: {
			byte[] bytes = new byte[longitud(entrada, 1)];
			entrada.readFully(bytes);
			return bytes;
		}
		case 8:
			return entrada.readUTF();
		case 9: {
			int tipo = entrada.readUnsignedByte();
			int n = longitud(entrada, 1);
			if (tipo == 0 && n > 0) {
				throw new IOException("Lista NBT de tipo End con elementos");
			}
			List<Object> lista = new ArrayList<Object>();
			for (int i = 0; i < n; i++) {
				lista.add(leerCarga(entrada, tipo, profundidad + 1));
			}
			return lista;
		}
		case 10: {
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			int tipo;
			while ((tipo = entrada.readUnsignedByte()) != 0) {
				String clave = entrada.readUTF();
				mapa.put(clave, leerCarga(entrada, tipo, profundidad + 1));
			}
			return mapa;
		}
		case 11: {
			int[] enteros = new int[longitud(entrada, 4)];
			for (int i = 0; i < enteros.length; i++) {
				enteros[i] = entrada.readInt();
			}
			return enteros;
		}
		case 12: {
			long[] largos = new long[longitud(entrada, 8)];
			for (int i = 0; i < largos.length; i++) {
				largos[i] = entrada.readLong();
			}
			return largos;
		}
		default:
			throw new IOException("Tipo de etiqueta NBT desconocido: " + id);
		}
	}

	/** Devuelve el id de etiqueta de un valor interno, o -1 si no es valido. */
	private static int idDe(Object v) {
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
		return -1;
	}

	private Object valor(Nbt.Nodo nodo) {
		if (nodo == null) {
			throw new IllegalArgumentException("nodo no puede ser null");
		}
		if (idDe(nodo.interno) < 0) {
			throw new IllegalArgumentException("El nodo no pertenece al motor " + nombre());
		}
		return nodo.interno;
	}

	private byte[] serializar(Object raiz, boolean comprimirGzip) {
		try {
			ByteArrayOutputStream base = new ByteArrayOutputStream();
			DataOutputStream salida = new DataOutputStream(base);
			salida.writeByte(idDe(raiz));
			salida.writeUTF("");
			escribirCarga(salida, raiz, 0);
			salida.flush();
			byte[] crudos = base.toByteArray();
			if (!comprimirGzip) {
				return crudos;
			}
			ByteArrayOutputStream comprimido = new ByteArrayOutputStream();
			try (GZIPOutputStream gz = new GZIPOutputStream(comprimido)) {
				gz.write(crudos);
			}
			return comprimido.toByteArray();
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo escribir NBT", e);
		}
	}

	private void escribirCarga(DataOutputStream salida, Object v, int profundidad) throws IOException {
		if (profundidad > PROFUNDIDAD_MAXIMA) {
			throw new IOException("Profundidad NBT excedida");
		}
		if (v instanceof Byte) {
			salida.writeByte(((Byte) v).intValue());
		} else if (v instanceof Short) {
			salida.writeShort(((Short) v).intValue());
		} else if (v instanceof Integer) {
			salida.writeInt(((Integer) v).intValue());
		} else if (v instanceof Long) {
			salida.writeLong(((Long) v).longValue());
		} else if (v instanceof Float) {
			salida.writeFloat(((Float) v).floatValue());
		} else if (v instanceof Double) {
			salida.writeDouble(((Double) v).doubleValue());
		} else if (v instanceof byte[]) {
			byte[] bytes = (byte[]) v;
			salida.writeInt(bytes.length);
			salida.write(bytes);
		} else if (v instanceof String) {
			salida.writeUTF((String) v);
		} else if (v instanceof List) {
			List<?> lista = (List<?>) v;
			int tipo = lista.isEmpty() ? 0 : idDe(lista.get(0));
			if (tipo < 0) {
				throw new IOException("Elemento NBT no valido en la lista");
			}
			salida.writeByte(tipo);
			salida.writeInt(lista.size());
			for (Object elemento : lista) {
				if (idDe(elemento) != tipo) {
					throw new IOException("Lista NBT con tipos mixtos");
				}
				escribirCarga(salida, elemento, profundidad + 1);
			}
		} else if (v instanceof Map) {
			for (Map.Entry<?, ?> entrada : ((Map<?, ?>) v).entrySet()) {
				int id = idDe(entrada.getValue());
				if (id < 0) {
					throw new IOException("Valor NBT no valido en la clave: " + entrada.getKey());
				}
				salida.writeByte(id);
				salida.writeUTF(String.valueOf(entrada.getKey()));
				escribirCarga(salida, entrada.getValue(), profundidad + 1);
			}
			salida.writeByte(0);
		} else if (v instanceof int[]) {
			int[] enteros = (int[]) v;
			salida.writeInt(enteros.length);
			for (int i = 0; i < enteros.length; i++) {
				salida.writeInt(enteros[i]);
			}
		} else if (v instanceof long[]) {
			long[] largos = (long[]) v;
			salida.writeInt(largos.length);
			for (int i = 0; i < largos.length; i++) {
				salida.writeLong(largos[i]);
			}
		} else {
			throw new IOException("Valor NBT no valido");
		}
	}

	private static boolean claveSimple(String clave) {
		if (clave.isEmpty()) {
			return false;
		}
		for (int i = 0; i < clave.length(); i++) {
			char c = clave.charAt(i);
			boolean valido = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_'
					|| c == '-' || c == '.' || c == '+';
			if (!valido) {
				return false;
			}
		}
		return true;
	}

	private static void citar(StringBuilder sb, String texto) {
		sb.append(COMILLA);
		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			if (c == BARRA || c == COMILLA) {
				sb.append(BARRA);
			}
			sb.append(c);
		}
		sb.append(COMILLA);
	}

	private static void escribirSnbtValor(StringBuilder sb, Object v) {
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
			citar(sb, (String) v);
		} else if (v instanceof byte[]) {
			byte[] bytes = (byte[]) v;
			sb.append("[B;");
			for (int i = 0; i < bytes.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(bytes[i]).append('b');
			}
			sb.append(']');
		} else if (v instanceof int[]) {
			int[] enteros = (int[]) v;
			sb.append("[I;");
			for (int i = 0; i < enteros.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(enteros[i]);
			}
			sb.append(']');
		} else if (v instanceof long[]) {
			long[] largos = (long[]) v;
			sb.append("[L;");
			for (int i = 0; i < largos.length; i++) {
				if (i > 0) sb.append(',');
				sb.append(largos[i]).append('L');
			}
			sb.append(']');
		} else if (v instanceof List) {
			sb.append('[');
			boolean primero = true;
			for (Object elemento : (List<?>) v) {
				if (!primero) sb.append(',');
				primero = false;
				escribirSnbtValor(sb, elemento);
			}
			sb.append(']');
		} else if (v instanceof Map) {
			sb.append('{');
			boolean primero = true;
			for (Map.Entry<?, ?> entrada : ((Map<?, ?>) v).entrySet()) {
				if (!primero) sb.append(',');
				primero = false;
				String clave = String.valueOf(entrada.getKey());
				if (claveSimple(clave)) {
					sb.append(clave);
				} else {
					citar(sb, clave);
				}
				sb.append(':');
				escribirSnbtValor(sb, entrada.getValue());
			}
			sb.append('}');
		} else {
			throw new IllegalArgumentException("Valor NBT no valido");
		}
	}

	/** Analizador de texto SNBT. */
	private static final class AnalizadorSnbt {
		private final String texto;
		private int pos;

		AnalizadorSnbt(String texto) {
			this.texto = texto;
		}

		Object analizar() {
			Object v = valor(0);
			saltar();
			if (pos < texto.length()) {
				throw error("Contenido sobrante");
			}
			return v;
		}

		private IllegalArgumentException error(String mensaje) {
			return new IllegalArgumentException("SNBT invalido en la posicion " + pos + ": " + mensaje);
		}

		private void saltar() {
			while (pos < texto.length() && Character.isWhitespace(texto.charAt(pos))) {
				pos++;
			}
		}

		private boolean sigue(char c) {
			return pos < texto.length() && texto.charAt(pos) == c;
		}

		private void esperar(char c) {
			saltar();
			if (!sigue(c)) {
				throw error("Se esperaba '" + c + "'");
			}
			pos++;
		}

		private Object valor(int profundidad) {
			if (profundidad > PROFUNDIDAD_MAXIMA) {
				throw error("Profundidad excedida");
			}
			saltar();
			if (pos >= texto.length()) {
				throw error("Fin inesperado");
			}
			char c = texto.charAt(pos);
			if (c == '{') return compuesto(profundidad);
			if (c == '[') return lista(profundidad);
			if (c == COMILLA || c == COMILLA_SIMPLE) return cadena();
			return interpretar(token());
		}

		private Object compuesto(int profundidad) {
			pos++;
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			saltar();
			if (sigue('}')) {
				pos++;
				return mapa;
			}
			while (true) {
				saltar();
				boolean citada = sigue(COMILLA) || sigue(COMILLA_SIMPLE);
				String clave = citada ? cadena() : token();
				esperar(':');
				mapa.put(clave, valor(profundidad + 1));
				saltar();
				if (pos >= texto.length()) {
					throw error("Fin inesperado");
				}
				char c = texto.charAt(pos++);
				if (c == '}') return mapa;
				if (c != ',') throw error("Se esperaba ',' o '}'");
			}
		}

		private String cadena() {
			char comilla = texto.charAt(pos++);
			StringBuilder sb = new StringBuilder();
			while (pos < texto.length()) {
				char c = texto.charAt(pos++);
				if (c == comilla) {
					return sb.toString();
				}
				if (c == BARRA) {
					if (pos >= texto.length()) break;
					char s = texto.charAt(pos++);
					if (s == 'n') sb.append((char) 10);
					else if (s == 't') sb.append((char) 9);
					else if (s == 'r') sb.append((char) 13);
					else sb.append(s);
				} else {
					sb.append(c);
				}
			}
			throw error("Cadena sin cerrar");
		}

		private String token() {
			int inicio = pos;
			while (pos < texto.length() && caracterDeToken(texto.charAt(pos))) {
				pos++;
			}
			if (pos == inicio) {
				throw error("Se esperaba un valor");
			}
			return texto.substring(inicio, pos);
		}

		private static boolean caracterDeToken(char c) {
			return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-'
					|| c == '.' || c == '+';
		}

		private Object lista(int profundidad) {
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
					elementos.add(valor(profundidad + 1));
					saltar();
					if (pos >= texto.length()) {
						throw error("Fin inesperado");
					}
					char c = texto.charAt(pos++);
					if (c == ']') break;
					if (c != ',') throw error("Se esperaba ',' o ']'");
				}
			}
			if (tipo != 0) {
				return arreglo(tipo, elementos);
			}
			int id = -1;
			for (Object e : elementos) {
				int actual = idDe(e);
				if (id == -1) id = actual;
				else if (actual != id) throw error("Lista con tipos mixtos");
			}
			return elementos;
		}

		private Object arreglo(char tipo, List<Object> elementos) {
			int n = elementos.size();
			byte[] bytes = tipo == 'B' ? new byte[n] : null;
			int[] enteros = tipo == 'I' ? new int[n] : null;
			long[] largos = tipo == 'L' ? new long[n] : null;
			for (int i = 0; i < n; i++) {
				Object e = elementos.get(i);
				if (!(e instanceof Number)) {
					throw error("Elemento no numerico en el arreglo");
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

		private static boolean esEntero(String t) {
			int i = (t.length() > 0 && (t.charAt(0) == '-' || t.charAt(0) == '+')) ? 1 : 0;
			if (i >= t.length()) return false;
			for (; i < t.length(); i++) {
				if (t.charAt(i) < '0' || t.charAt(i) > '9') return false;
			}
			return true;
		}

		private static boolean esDecimal(String t) {
			boolean hayDigito = false;
			for (int i = 0; i < t.length(); i++) {
				char c = t.charAt(i);
				if (c >= '0' && c <= '9') hayDigito = true;
				else if (c != '.' && c != '-' && c != '+' && c != 'e' && c != 'E') return false;
			}
			return hayDigito;
		}

		private static Object interpretar(String t) {
			if (t.equals("true")) return Byte.valueOf((byte) 1);
			if (t.equals("false")) return Byte.valueOf((byte) 0);
			try {
				if (esEntero(t)) return Integer.valueOf(Integer.parseInt(t));
				if (t.length() > 1) {
					String cuerpo = t.substring(0, t.length() - 1);
					char u = Character.toLowerCase(t.charAt(t.length() - 1));
					if (esEntero(cuerpo)) {
						if (u == 'b') return Byte.valueOf(Byte.parseByte(cuerpo));
						if (u == 's') return Short.valueOf(Short.parseShort(cuerpo));
						if (u == 'l') return Long.valueOf(Long.parseLong(cuerpo));
					}
					if (esDecimal(cuerpo)) {
						if (u == 'f') return Float.valueOf(Float.parseFloat(cuerpo));
						if (u == 'd') return Double.valueOf(Double.parseDouble(cuerpo));
					}
				}
				if (esDecimal(t)) return Double.valueOf(Double.parseDouble(t));
			} catch (NumberFormatException e) {
				// No es numero: se trata como cadena sin comillas.
			}
			return t;
		}
	}

	@Override
	public Nbt.Nodo leerSnbt(String snbt) {
		if (snbt == null) {
			throw new IllegalArgumentException("snbt no puede ser null");
		}
		return new Nbt.Nodo(new AnalizadorSnbt(snbt).analizar(), this);
	}

	@Override
	public String escribirSnbt(Nbt.Nodo nodo) {
		StringBuilder sb = new StringBuilder();
		escribirSnbtValor(sb, valor(nodo));
		return sb.toString();
	}

	@Override
	public Nbt.Nodo crearObjeto() {
		return new Nbt.Nodo(new LinkedHashMap<String, Object>(), this);
	}

	@Override
	public Nbt.Nodo crearLista() {
		return new Nbt.Nodo(new ArrayList<Object>(), this);
	}

	@Override
	public boolean esObjeto(Nbt.Nodo nodo) {
		return valor(nodo) instanceof Map;
	}

	@Override
	public boolean esLista(Nbt.Nodo nodo) {
		return valor(nodo) instanceof List;
	}

	@Override
	public boolean esNumero(Nbt.Nodo nodo) {
		return valor(nodo) instanceof Number;
	}

	@Override
	public boolean esCadena(Nbt.Nodo nodo) {
		return valor(nodo) instanceof String;
	}

	@Override
	public boolean esByteArray(Nbt.Nodo nodo) {
		return valor(nodo) instanceof byte[];
	}

	@Override
	public boolean esIntArray(Nbt.Nodo nodo) {
		return valor(nodo) instanceof int[];
	}

	@Override
	public boolean esLongArray(Nbt.Nodo nodo) {
		return valor(nodo) instanceof long[];
	}

	@SuppressWarnings("unchecked")
	private Map<String, Object> asegurarObjeto(Nbt.Nodo actual) {
		Object v = valor(actual);
		if (v instanceof Map) {
			return (Map<String, Object>) v;
		}
		convertirEnObjeto(actual);
		return (Map<String, Object>) actual.interno;
	}

	@SuppressWarnings("unchecked")
	private List<Object> asegurarLista(Nbt.Nodo actual) {
		Object v = valor(actual);
		if (v instanceof List) {
			return (List<Object>) v;
		}
		convertirEnLista(actual);
		return (List<Object>) actual.interno;
	}

	/** Reemplaza el valor de un nodo tambien dentro de su padre. */
	@SuppressWarnings("unchecked")
	private void reemplazar(Nbt.Nodo actual, Object nuevo) {
		Object padre = actual.padre;
		if (padre instanceof Map && actual.claveEnPadre != null) {
			((Map<String, Object>) padre).put(actual.claveEnPadre, nuevo);
		} else if (padre instanceof List && actual.indiceEnPadre != null) {
			List<Object> lista = (List<Object>) padre;
			int indice = actual.indiceEnPadre.intValue();
			for (int i = 0; i < lista.size(); i++) {
				if (i != indice && idDe(lista.get(i)) != idDe(nuevo)) {
					throw new IllegalStateException("No se puede reemplazar por ese tipo en esta lista NBT");
				}
			}
			lista.set(indice, nuevo);
		}
		actual.interno = nuevo;
	}

	private static Object copiar(Object v) {
		if (v instanceof byte[]) return ((byte[]) v).clone();
		if (v instanceof int[]) return ((int[]) v).clone();
		if (v instanceof long[]) return ((long[]) v).clone();
		if (v instanceof List) {
			List<Object> copia = new ArrayList<Object>();
			for (Object e : (List<?>) v) copia.add(copiar(e));
			return copia;
		}
		if (v instanceof Map) {
			Map<String, Object> copia = new LinkedHashMap<String, Object>();
			for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
				copia.put(String.valueOf(e.getKey()), copiar(e.getValue()));
			}
			return copia;
		}
		return v;
	}

	private Object convertirValor(Object v) {
		if (v == null) return "";
		if (v instanceof Nbt.Nodo) return copiar(valor((Nbt.Nodo) v));
		if (v instanceof Boolean) return Byte.valueOf((byte) (((Boolean) v).booleanValue() ? 1 : 0));
		if (v instanceof Byte || v instanceof Short || v instanceof Integer || v instanceof Long
				|| v instanceof Float || v instanceof Double) return v;
		if (v instanceof byte[] || v instanceof int[] || v instanceof long[]) return copiar(v);
		if (v instanceof Number) return Double.valueOf(((Number) v).doubleValue());
		return String.valueOf(v);
	}

	@Override
	public List<String> claves(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (!(v instanceof Map)) {
			return new ArrayList<String>();
		}
		List<String> claves = new ArrayList<String>();
		for (Object clave : ((Map<?, ?>) v).keySet()) {
			claves.add(String.valueOf(clave));
		}
		return claves;
	}

	@Override
	public Nbt.Nodo obtener(Nbt.Nodo actual, String clave) {
		Map<String, Object> mapa = asegurarObjeto(actual);
		Object hijo = mapa.get(clave);
		if (hijo == null) {
			hijo = new LinkedHashMap<String, Object>();
			mapa.put(clave, hijo);
		}
		return new Nbt.Nodo(hijo, this, mapa, clave, null);
	}

	@Override
	public boolean contiene(Nbt.Nodo actual, String clave) {
		Object v = valor(actual);
		return v instanceof Map && ((Map<?, ?>) v).containsKey(clave);
	}

	@Override
	public boolean eliminar(Nbt.Nodo actual, String clave) {
		Object v = valor(actual);
		if (!(v instanceof Map)) {
			throw new IllegalStateException("No es CompoundTag");
		}
		return ((Map<?, ?>) v).remove(clave) != null;
	}

	@Override
	public Nbt.Nodo poner(Nbt.Nodo actual, Object valor) {
		valor(actual);
		replazarSeguro(actual, convertirValor(valor));
		return actual;
	}

	private void replazarSeguro(Nbt.Nodo actual, Object nuevo) {
		reemplazar(actual, nuevo);
	}

	@Override
	public Nbt.Nodo agregar(Nbt.Nodo actual, Object valor) {
		List<Object> lista = asegurarLista(actual);
		Object nuevo = convertirValor(valor);
		if (!lista.isEmpty() && idDe(lista.get(0)) != idDe(nuevo)) {
			throw new IllegalStateException(
					"No se puede agregar " + nuevo.getClass().getSimpleName() + " a esta lista NBT");
		}
		lista.add(nuevo);
		return new Nbt.Nodo(nuevo, this, lista, null, Integer.valueOf(lista.size() - 1));
	}

	@Override
	public Nbt.Nodo agregarNodo(Nbt.Nodo actual, Nbt.Nodo valor) {
		return agregar(actual, valor);
	}

	@Override
	public Nbt.Nodo convertirEnObjeto(Nbt.Nodo actual) {
		valor(actual);
		reemplazar(actual, new LinkedHashMap<String, Object>());
		return actual;
	}

	@Override
	public Nbt.Nodo convertirEnLista(Nbt.Nodo actual) {
		valor(actual);
		reemplazar(actual, new ArrayList<Object>());
		return actual;
	}

	@Override
	public int tamano(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (v instanceof List) return ((List<?>) v).size();
		if (v instanceof Map) return ((Map<?, ?>) v).size();
		return 0;
	}

	@Override
	public Nbt.Nodo en(Nbt.Nodo nodo, int indice) {
		Object v = valor(nodo);
		if (!(v instanceof List)) {
			throw new IllegalStateException("No es ListTag");
		}
		List<?> lista = (List<?>) v;
		return new Nbt.Nodo(lista.get(indice), this, lista, null, Integer.valueOf(indice));
	}

	@Override
	public Object valorOriginal(Nbt.Nodo nodo) {
		return valor(nodo);
	}

	@Override
	public String comoCadena(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (v instanceof String) return (String) v;
		if (v instanceof Byte) {
			byte b = ((Byte) v).byteValue();
			if (b == 0) return "false";
			if (b == 1) return "true";
			return String.valueOf(b);
		}
		if (v instanceof Number) return String.valueOf(v);
		return escribirSnbt(nodo);
	}

	@Override
	public byte comoByte(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).byteValue() : Byte.parseByte(comoCadena(nodo));
	}

	@Override
	public short comoShort(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).shortValue() : Short.parseShort(comoCadena(nodo));
	}

	@Override
	public int comoEntero(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).intValue() : Integer.parseInt(comoCadena(nodo));
	}

	@Override
	public long comoLargo(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).longValue() : Long.parseLong(comoCadena(nodo));
	}

	@Override
	public float comoFloat(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).floatValue() : Float.parseFloat(comoCadena(nodo));
	}

	@Override
	public double comoDouble(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		return v instanceof Number ? ((Number) v).doubleValue() : Double.parseDouble(comoCadena(nodo));
	}

	@Override
	public boolean comoBooleano(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (v instanceof Byte) return ((Byte) v).byteValue() != 0;
		return Boolean.parseBoolean(comoCadena(nodo));
	}

	@Override
	public byte[] comoByteArray(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (!(v instanceof byte[])) throw new IllegalStateException("No es ByteArrayTag");
		return (byte[]) v;
	}

	@Override
	public int[] comoIntArray(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (!(v instanceof int[])) throw new IllegalStateException("No es IntArrayTag");
		return (int[]) v;
	}

	@Override
	public long[] comoLongArray(Nbt.Nodo nodo) {
		Object v = valor(nodo);
		if (!(v instanceof long[])) throw new IllegalStateException("No es LongArrayTag");
		return (long[]) v;
	}
}
