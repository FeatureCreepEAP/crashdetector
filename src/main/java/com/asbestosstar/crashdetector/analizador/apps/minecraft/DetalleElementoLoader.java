package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/**
 * Extrae y presenta los nombres de mods, plugins y archivos que identifica el registro.
 */
final class DetalleElementoLoader {

	private DetalleElementoLoader() {
	}

	static String extraerTokenTras(String linea, String marcador) {
		if (linea == null || marcador == null || marcador.isEmpty()) {
			return "";
		}
		String minusc = linea.toLowerCase(Locale.ROOT);
		int inicio = minusc.indexOf(marcador.toLowerCase(Locale.ROOT));
		return inicio < 0 ? "" : extraerPrimerToken(linea.substring(inicio + marcador.length()));
	}

	static String extraerPrimerToken(String texto) {
		if (texto == null || texto.isEmpty()) {
			return "";
		}
		int inicio = 0;
		while (inicio < texto.length() && esSeparadorInicial(texto.charAt(inicio))) {
			inicio++;
		}
		if (inicio >= texto.length()) {
			return "";
		}

		char comilla = texto.charAt(inicio) == '"' || texto.charAt(inicio) == '\'' ? texto.charAt(inicio) : 0;
		if (comilla != 0) {
			int finComillas = texto.indexOf(comilla, inicio + 1);
			if (finComillas >= 0) {
				return texto.substring(inicio + 1, finComillas).trim();
			}
			inicio++;
		}

		int fin = inicio;
		while (fin < texto.length() && !esSeparadorToken(texto.charAt(fin))) {
			fin++;
		}
		return fin > inicio ? texto.substring(inicio, fin) : "";
	}

	static String extraerNombreArchivo(String ruta) {
		if (ruta == null || ruta.isEmpty()) {
			return "";
		}
		String archivo = ruta.trim();
		int separador = Math.max(archivo.lastIndexOf('/'), archivo.lastIndexOf('\\'));
		return archivo.substring(separador + 1);
	}

	static List<String> extraerNombresJar(String linea) {
		List<String> nombres = new ArrayList<String>();
		if (linea == null || linea.isEmpty()) {
			return nombres;
		}

		String minusc = linea.toLowerCase(Locale.ROOT);
		int buscarDesde = 0;
		while (buscarDesde < minusc.length()) {
			int finJar = minusc.indexOf(".jar", buscarDesde);
			if (finJar < 0) {
				break;
			}
			int inicioRuta = finJar;
			while (inicioRuta > 0 && !esSeparadorRuta(linea.charAt(inicioRuta - 1))) {
				inicioRuta--;
			}
			String archivo = extraerNombreArchivo(linea.substring(inicioRuta, finJar + 4));
			if (!archivo.isEmpty() && !nombres.contains(archivo)) {
				nombres.add(archivo);
			}
			buscarDesde = finJar + 4;
		}
		return nombres;
	}

	static String formatear(List<String> elementos) {
		if (elementos == null || elementos.isEmpty()) {
			return "";
		}
		StringBuilder detalle = new StringBuilder();
		for (String elemento : new LinkedHashSet<String>(elementos)) {
			if (elemento == null || elemento.trim().isEmpty()) {
				continue;
			}
			detalle.append("<br><code>").append(escaparHtml(elemento.trim())).append("</code>");
		}
		return detalle.toString();
	}

	static String formatear(String... elementos) {
		List<String> nombres = new ArrayList<String>();
		if (elementos != null) {
			for (String elemento : elementos) {
				nombres.add(elemento);
			}
		}
		return formatear(nombres);
	}

	private static String escaparHtml(String texto) {
		return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&#39;");
	}

	private static boolean esSeparadorInicial(char caracter) {
		return Character.isWhitespace(caracter) || caracter == '"' || caracter == '\'' || caracter == ':'
				|| caracter == '=' || caracter == '[' || caracter == '(';
	}

	private static boolean esSeparadorToken(char caracter) {
		return Character.isWhitespace(caracter) || caracter == '"' || caracter == '\'' || caracter == ':'
				|| caracter == ',' || caracter == ';' || caracter == ')' || caracter == ']';
	}

	private static boolean esSeparadorRuta(char caracter) {
		return Character.isWhitespace(caracter) || caracter == '"' || caracter == '\'' || caracter == '['
				|| caracter == ']' || caracter == '(' || caracter == ')' || caracter == ',' || caracter == ';';
	}
}