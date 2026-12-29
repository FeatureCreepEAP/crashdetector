package com.asbestosstar.crashdetector.waifu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.config.json.Json;

/** Un par de cargador y versión publicado por el catálogo de WAIFU. */
public final class VersionIndexadaWaifu {
	public final String cargador;
	public final String version;
	public final boolean activa;

	private VersionIndexadaWaifu(String cargador, String version, boolean activa) {
		this.cargador = cargador;
		this.version = version;
		this.activa = activa;
	}

	static List<VersionIndexadaWaifu> leer(String respuesta) throws IOException {
		Map<List<String>, VersionIndexadaWaifu> pares = new LinkedHashMap<>();
		try {
			Json.Nodo raiz = Json.leer(respuesta);
			if (raiz != null && raiz.esArreglo()) {
				for (int indice = 0; indice < raiz.tamano(); indice++) {
					Json.Nodo fila = raiz.en(indice);
					if (fila == null || !fila.esObjeto()) {
						continue;
					}
					String cargador = texto(fila.obtener("loader"));
					String version = texto(fila.obtener("gameVersion"));
					Json.Nodo estado = fila.obtener("activelyIndexed");
					String literal = estado == null ? "" : estado.escribir();
					if (!cargador.isEmpty() && !version.isEmpty()
							&& ("true".equals(literal) || "false".equals(literal))) {
						pares.put(java.util.Arrays.asList(cargador, version),
								new VersionIndexadaWaifu(cargador, version, estado.comoBooleano()));
					}
				}
			}
		} catch (Exception ex) {
			throw new IOException("Catálogo de WAIFU inválido.", ex);
		}
		if (pares.isEmpty()) {
			throw new IOException("El catálogo de WAIFU no contiene versiones.");
		}
		return Collections.unmodifiableList(new ArrayList<>(pares.values()));
	}

	private static String texto(Json.Nodo nodo) {
		return nodo != null && nodo.escribir().startsWith("\"") ? nodo.comoCadena().trim() : "";
	}
}
