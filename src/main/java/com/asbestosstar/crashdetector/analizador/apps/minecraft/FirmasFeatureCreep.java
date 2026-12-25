package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;

/** Funciones sin estado para examinar firmas literales y trazas de FeatureCreep. */
final class FirmasFeatureCreep {
	private FirmasFeatureCreep() {
	}

	static boolean esLineaValida(Consola consola, String linea) {
		return consola != null && linea != null && !linea.contains("Transformer hook unavailable; agent required");
	}

	static String extraerDetalleHtml(String linea, int inicio, String firma) {
		return linea.substring(inicio + firma.length()).trim().replace("&", "&amp;")
				.replace("<", "&lt;").replace(">", "&gt;");
	}

	/** Solo atribuye un mensaje genérico si su propia traza identifica al emisor. */
	static boolean contieneMarco(Consola consola, int numero, String clase) {
		String[] lineas = consola.lineas_verificar;
		for (int i = numero; dentroDeTraza(lineas, numero, i); i++) {
			String linea = lineas[i].trim();
			if (!linea.startsWith("at ")) {
				break;
			}
			int desde = linea.indexOf(clase + ".", 3);
			if (desde == 3 || (desde > 3 && linea.charAt(desde - 1) == '/')) {
				return true;
			}
		}
		return false;
	}

	static String primeraCausa(Consola consola, int numero) {
		String[] lineas = consola.lineas_verificar;
		for (int i = numero; dentroDeTraza(lineas, numero, i); i++) {
			String linea = lineas[i].trim();
			if (linea.startsWith("Caused by: ")) {
				return linea;
			}
			if (!linea.startsWith("at ") && !linea.startsWith("... ")) {
				break;
			}
		}
		return "";
	}

	private static boolean dentroDeTraza(String[] lineas, int numero, int indice) {
		return lineas != null && numero > 0 && indice < lineas.length && indice - numero < 32
				&& lineas[indice] != null;
	}
}
