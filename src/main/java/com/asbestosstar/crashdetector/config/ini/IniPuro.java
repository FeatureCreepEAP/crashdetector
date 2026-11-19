package com.asbestosstar.crashdetector.config.ini;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Motor INI en Java puro (Java 8, sin dependencias). Es el proveedor de menor
 * prioridad: solo se usa si no estan Apache Commons Configuration ni ini4j.
 * Soporta secciones, pares clave=valor o clave:valor, comentarios con ; o #,
 * claves globales (seccion cuyo nombre es la cadena vacia) y valores entre
 * comillas dobles con escapes (barra invertida n, r, t, comilla y barra).
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaIniPuro" })
public class IniPuro implements Ini.Motor {

	static final char BARRA = (char) 92;
	static final String NL = String.valueOf((char) 10);

	/** Documento INI: secciones en orden de aparicion. */
	static final class Documento {
		final LinkedHashMap<String, Seccion> secciones = new LinkedHashMap<String, Seccion>();
	}

	/** Seccion INI: pares clave y valor en orden de aparicion. */
	static final class Seccion {
		final LinkedHashMap<String, String> valores = new LinkedHashMap<String, String>();
	}

	@Override
	public String nombre() {
		return "ini-puro";
	}

	@Override
	public Ini.Nodo leer(String texto) {
		if (texto == null)
			throw new IllegalArgumentException("El texto INI es nulo");
		Documento doc = new Documento();
		Seccion actual = null;
		int numero = 0;
		try (BufferedReader lector = new BufferedReader(new StringReader(texto))) {
			String linea;
			while ((linea = lector.readLine()) != null) {
				numero++;
				String l = linea.trim();
				if (l.isEmpty() || l.charAt(0) == ';' || l.charAt(0) == '#')
					continue;
				if (l.charAt(0) == '[') {
					int fin = l.indexOf(']');
					if (fin < 0)
						throw new IllegalArgumentException("Seccion INI sin cerrar en la linea " + numero);
					actual = obtenerOCrear(doc, l.substring(1, fin).trim());
					continue;
				}
				int pos = posicionSeparador(l);
				String clave = pos < 0 ? l : l.substring(0, pos).trim();
				String valor = pos < 0 ? null : interpretar(l.substring(pos + 1).trim());
				if (clave.isEmpty())
					throw new IllegalArgumentException("Clave INI vacia en la linea " + numero);
				if (actual == null)
					actual = obtenerOCrear(doc, "");
				actual.valores.put(clave, valor);
			}
		} catch (IOException e) {
			throw new IllegalStateException("No se pudo leer INI", e);
		}
		return new Ini.Nodo(doc, this);
	}

	@Override
	public Ini.Nodo crear() {
		return new Ini.Nodo(new Documento(), this);
	}

	static Seccion obtenerOCrear(Documento doc, String nombre) {
		Seccion s = doc.secciones.get(nombre);
		if (s == null) {
			s = new Seccion();
			doc.secciones.put(nombre, s);
		}
		return s;
	}

	static int posicionSeparador(String l) {
		for (int i = 0; i < l.length(); i++) {
			char c = l.charAt(i);
			if (c == '=' || c == ':')
				return i;
		}
		return -1;
	}

	static String interpretar(String v) {
		int n = v.length();
		if (n >= 2 && v.charAt(0) == '"' && v.charAt(n - 1) == '"')
			return desescapar(v.substring(1, n - 1));
		return v;
	}

	static String desescapar(String s) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == BARRA && i + 1 < s.length()) {
				char sig = s.charAt(i + 1);
				if (sig == 'n') {
					sb.append((char) 10);
					i++;
				} else if (sig == 'r') {
					sb.append((char) 13);
					i++;
				} else if (sig == 't') {
					sb.append((char) 9);
					i++;
				} else if (sig == '"' || sig == BARRA) {
					sb.append(sig);
					i++;
				} else {
					sb.append(c);
				}
			} else {
				sb.append(c);
			}
		}
		return sb.toString();
	}

	@Override
	public String escribir(Ini.Nodo nodo) {
		Documento doc = buscarDocumento(nodo);
		StringBuilder sb = new StringBuilder();
		boolean primero = true;
		Seccion global = doc.secciones.get("");
		if (global != null && !global.valores.isEmpty()) {
			escribirValores(sb, global);
			primero = false;
		}
		for (java.util.Map.Entry<String, Seccion> e : doc.secciones.entrySet()) {
			if (e.getKey().isEmpty())
				continue;
			if (!primero)
				sb.append(NL);
			primero = false;
			sb.append('[').append(e.getKey()).append(']').append(NL);
			escribirValores(sb, e.getValue());
		}
		return sb.toString();
	}

	static Documento buscarDocumento(Ini.Nodo nodo) {
		if (nodo == null)
			throw new IllegalStateException("Nodo INI sin raiz");
		if (nodo.interno instanceof Documento)
			return (Documento) nodo.interno;
		if (nodo.padre instanceof Documento)
			return (Documento) nodo.padre;
		throw new IllegalStateException("Nodo INI sin raiz");
	}

	static void escribirValores(StringBuilder sb, Seccion seccion) {
		for (java.util.Map.Entry<String, String> e : seccion.valores.entrySet()) {
			sb.append(e.getKey());
			if (e.getValue() != null)
				sb.append('=').append(formatearValor(e.getValue()));
			sb.append(NL);
		}
	}

	static boolean requiereComillas(String v) {
		if (v.isEmpty())
			return false;
		char primero = v.charAt(0);
		char ultimo = v.charAt(v.length() - 1);
		if (primero == ' ' || ultimo == ' ' || primero == ';' || primero == '#' || primero == (char) 9
				|| ultimo == (char) 9)
			return true;
		for (int i = 0; i < v.length(); i++) {
			char c = v.charAt(i);
			if (c == '"' || c == BARRA || c == (char) 10 || c == (char) 13 || c == (char) 9)
				return true;
		}
		return false;
	}

	static String formatearValor(String v) {
		if (!requiereComillas(v))
			return v;
		StringBuilder sb = new StringBuilder();
		sb.append('"');
		for (int i = 0; i < v.length(); i++) {
			char c = v.charAt(i);
			if (c == '"' || c == BARRA)
				sb.append(BARRA).append(c);
			else if (c == (char) 10)
				sb.append(BARRA).append('n');
			else if (c == (char) 13)
				sb.append(BARRA).append('r');
			else if (c == (char) 9)
				sb.append(BARRA).append('t');
			else
				sb.append(c);
		}
		sb.append('"');
		return sb.toString();
	}

	@Override
	public List<String> secciones(Ini.Nodo raiz) {
		Documento doc = buscarDocumento(raiz);
		return new ArrayList<String>(doc.secciones.keySet());
	}

	@Override
	public Ini.Nodo obtenerSeccion(Ini.Nodo raiz, String nombre) {
		Documento doc = buscarDocumento(raiz);
		Seccion s = obtenerOCrear(doc, nombre);
		return new Ini.Nodo(s, this, doc, nombre, null);
	}

	@Override
	public List<String> claves(Ini.Nodo seccion) {
		if (seccion != null && seccion.interno instanceof Seccion)
			return new ArrayList<String>(((Seccion) seccion.interno).valores.keySet());
		return new ArrayList<String>();
	}

	@Override
	public Ini.Nodo obtener(Ini.Nodo seccion, String clave) {
		if (seccion == null || !(seccion.interno instanceof Seccion))
			throw new IllegalStateException("No es seccion INI");
		Seccion s = (Seccion) seccion.interno;
		return new Ini.Nodo(s.valores.get(clave), this, s, seccion.seccion, clave);
	}

	@Override
	public Ini.Nodo poner(Ini.Nodo actual, String valor) {
		if (actual == null || !(actual.padre instanceof Seccion) || actual.clave == null)
			throw new IllegalStateException("Solo se puede poner valor sobre una clave INI");
		((Seccion) actual.padre).valores.put(actual.clave, valor);
		actual.interno = valor;
		return actual;
	}

	@Override
	public boolean eliminar(Ini.Nodo actual, String clave) {
		if (actual == null || !(actual.interno instanceof Seccion))
			throw new IllegalStateException("No es seccion INI");
		Seccion s = (Seccion) actual.interno;
		boolean existia = s.valores.containsKey(clave);
		s.valores.remove(clave);
		return existia;
	}

	@Override
	public String comoCadena(Ini.Nodo nodo) {
		if (nodo == null || nodo.interno == null)
			return null;
		return String.valueOf(nodo.interno);
	}
}
