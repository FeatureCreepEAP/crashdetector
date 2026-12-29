package com.asbestosstar.crashdetector.analizador.general;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Extrae los identificadores de módulos que FeatureCreep incluye explícitamente
 * en sus errores.
 */
final class DetalleModuloFeatureCreep {

	private DetalleModuloFeatureCreep() {
	}

	static String extraerYFormatear(String linea) {
		Set<String> modulos = new LinkedHashSet<String>();
		if (linea == null || linea.isEmpty()) {
			return "";
		}

		extraerModulos(linea, modulos);
		extraerModulosCiclicos(linea, modulos);

		StringBuilder detalle = new StringBuilder();
		for (String modulo : modulos) {
			detalle.append("<br><code>").append(escaparHtml(modulo)).append("</code>");
		}
		return detalle.toString();
	}

	/** Extrae el requisito, no el identificador del módulo que lo solicita. */
	static String extraerRequisitoAusente(String linea) {
		String cabecera = "Unmet dependency: module ";
		String separador = " requires module ";
		int inicio = buscarPalabra(linea, "Unmet", 0);
		if (inicio < 0 || !linea.regionMatches(true, inicio, cabecera, 0, cabecera.length())) {
			return null;
		}
		inicio += cabecera.length();
		int medio = linea.indexOf(separador, inicio);
		if (medio < 0 || leerIdentificadorCompleto(linea.substring(inicio, medio)) == null) {
			return null;
		}
		return leerIdentificadorCompleto(linea.substring(medio + separador.length()));
	}

	private static String leerIdentificadorCompleto(String texto) {
		String valor = texto.trim();
		int inicio = saltarComilla(valor, 0);
		int fin = valor.length();
		if (inicio > 0) {
			if (fin < 2 || valor.charAt(fin - 1) != valor.charAt(0)) {
				return null;
			}
			fin--;
		}
		return fin > inicio && finIdentificador(valor, inicio) == fin ? valor.substring(inicio, fin) : null;
	}

	private static void extraerModulos(String linea, Set<String> modulos) {
		int posicion = 0;
		while ((posicion = buscarPalabra(linea, "module", posicion)) >= 0) {
			int inicio = saltarEspacios(linea, posicion + "module".length());
			if (inicio < linea.length() && Character.toLowerCase(linea.charAt(inicio)) != 's') {
				inicio = saltarComilla(linea, inicio);
				int fin = finIdentificador(linea, inicio);
				if (fin > inicio) {
					modulos.add(linea.substring(inicio, fin));
				}
			}
			posicion += "module".length();
		}
	}

	private static void extraerModulosCiclicos(String linea, Set<String> modulos) {
		int entre = buscarPalabra(linea, "between", 0);
		while (entre >= 0) {
			int cursor = saltarEspacios(linea, entre + "between".length());
			if (cursor + "module".length() > linea.length()
					|| !linea.regionMatches(true, cursor, "module", 0, "module".length())) {
				entre = buscarPalabra(linea, "between", entre + "between".length());
				continue;
			}
			cursor += "module".length();
			if (cursor < linea.length() && Character.toLowerCase(linea.charAt(cursor)) == 's') {
				cursor++;
			}
			cursor = saltarComilla(linea, saltarEspacios(linea, cursor));
			int finPrimero = finIdentificador(linea, cursor);
			if (finPrimero == cursor) {
				entre = buscarPalabra(linea, "between", entre + "between".length());
				continue;
			}
			modulos.add(linea.substring(cursor, finPrimero));
			cursor = saltarCierreYEspacios(linea, finPrimero);
			if (cursor < linea.length() && linea.charAt(cursor) == ',') {
				cursor++;
			} else if (coincidePalabra(linea, "and", cursor)) {
				cursor += "and".length();
			} else {
				entre = buscarPalabra(linea, "between", entre + "between".length());
				continue;
			}
			cursor = saltarComilla(linea, saltarEspacios(linea, cursor));
			int finSegundo = finIdentificador(linea, cursor);
			if (finSegundo > cursor) {
				modulos.add(linea.substring(cursor, finSegundo));
			}
			entre = buscarPalabra(linea, "between", entre + "between".length());
		}
	}

	private static int buscarPalabra(String texto, String palabra, int desde) {
		String minusculas = texto.toLowerCase(Locale.ROOT);
		String palabraMinusculas = palabra.toLowerCase(Locale.ROOT);
		int posicion = Math.max(0, desde);
		while ((posicion = minusculas.indexOf(palabraMinusculas, posicion)) >= 0) {
			int fin = posicion + palabra.length();
			boolean limiteInicial = posicion == 0 || !esCaracterDePalabra(texto.charAt(posicion - 1));
			boolean limiteFinal = fin == texto.length() || !esCaracterDePalabra(texto.charAt(fin));
			if (limiteInicial && limiteFinal) {
				return posicion;
			}
			posicion = fin;
		}
		return -1;
	}

	private static boolean coincidePalabra(String texto, String palabra, int posicion) {
		if (posicion < 0 || posicion + palabra.length() > texto.length()) {
			return false;
		}
		return texto.regionMatches(true, posicion, palabra, 0, palabra.length())
				&& (posicion + palabra.length() == texto.length()
						|| !esCaracterDePalabra(texto.charAt(posicion + palabra.length())));
	}

	private static int saltarEspacios(String texto, int posicion) {
		while (posicion < texto.length() && Character.isWhitespace(texto.charAt(posicion))) {
			posicion++;
		}
		return posicion;
	}

	private static int saltarComilla(String texto, int posicion) {
		return posicion < texto.length() && (texto.charAt(posicion) == '\'' || texto.charAt(posicion) == '"')
				? posicion + 1 : posicion;
	}

	private static int saltarCierreYEspacios(String texto, int posicion) {
		if (posicion < texto.length() && (texto.charAt(posicion) == '\'' || texto.charAt(posicion) == '"')) {
			posicion++;
		}
		return saltarEspacios(texto, posicion);
	}

	private static int finIdentificador(String texto, int inicio) {
		int fin = inicio;
		while (fin < texto.length() && esCaracterDeIdentificador(texto.charAt(fin))) {
			fin++;
		}
		return fin;
	}

	private static boolean esCaracterDeIdentificador(char caracter) {
		return Character.isLetterOrDigit(caracter) || caracter == '_' || caracter == '.' || caracter == ':'
				|| caracter == '-';
	}

	private static boolean esCaracterDePalabra(char caracter) {
		return Character.isLetterOrDigit(caracter) || caracter == '_';
	}

	private static String escaparHtml(String texto) {
		return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&#39;");
	}
}