package com.asbestosstar.crashdetector.cargador;

import com.asbestosstar.crashdetector.buscar.ArchivoDeMod;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaAvoid" })
public class CargadorAvoid implements Cargador {

	@Override
	public boolean modEsDeCargador(ArchivoDeMod mod) {
		// Se recorre la lista de rutas internas del mod
		for (String archivo : mod.archivos()) {
			if (archivo.equals("avoid.mod.json")) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean cargadorEsActivado() {
		return Cargador.claseExiste("pl.olafcio.avoid_loader.PreModLoader");
	}

	@Override
	public String id() {
		return "avoid";
	}

	/**
	 * Extrae todos los ids desde un archivo avoid.mod.json
	 * Devuelve una lista con valores unicos
	 * Usa la clase Json y si falla usa una ruta de respaldo con regex
	 */
	public static java.util.List<String> parsearIdModAvoid(String texto) throws java.io.IOException {
		java.util.List<String> salida = new java.util.ArrayList<>();

		try {
			// intento con la capa Json
			Json.Nodo raiz = Json.leer(texto);

			// id principal
			String id = raiz.obtener("id").comoCadena();
			if (id != null && !id.isEmpty() && !salida.contains(id)) {
				salida.add(id);
			}

			return salida;
		} catch (Throwable t) {
			// respaldo por si Json no esta disponible o hubo error de parseo
			java.util.regex.Pattern pid = java.util.regex.Pattern.compile("\"id\"\\s*:\\s*\"([^\"]+)\"");
			java.util.regex.Matcher mid = pid.matcher(texto);
			if (mid.find()) {
				String id = mid.group(1).trim();
				if (!id.isEmpty() && !salida.contains(id)) {
					salida.add(id);
				}
			}

			return salida;
		}
	}

	/**
	 * Extrae la version desde avoid.mod.json. Devuelve cadena vacia si no existe.
	 * Usa la clase Json y si falla usa respaldo por regex.
	 */
	public static String parsearVersionModAvoid(String texto) {

		try {
			// intento con la capa Json
			Json.Nodo raiz = Json.leer(texto);

			String version = raiz.obtener("version").comoCadena();

			if (version != null) {
				version = version.trim();
				if (!version.isEmpty()) {
					return version;
				}
			}

		} catch (Throwable t) {
			// si falla Json, continuar con regex
		}

		// ==========================
		// RESPALDO POR REGEX
		// ==========================

		java.util.regex.Pattern pver = java.util.regex.Pattern.compile("\"version\"\\s*:\\s*\"([^\"]+)\"");

		java.util.regex.Matcher mver = pver.matcher(texto);

		if (mver.find()) {
			String version = mver.group(1).trim();
			return version;
		}

		return "";
	}
}
