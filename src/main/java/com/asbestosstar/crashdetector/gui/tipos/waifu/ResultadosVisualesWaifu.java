package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.Json.Nodo;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu;
import com.asbestosstar.crashdetector.waifu.ConsultasWaifu;

/** Proyecta las respuestas conocidas de WAIFU sin alterar el JSON recibido. */
public final class ResultadosVisualesWaifu {
	public final String json;
	public final List<String[]> filas;
	public final boolean parcial;

	public final boolean tablaMods;
	public final boolean hayMas;

	private ResultadosVisualesWaifu(String json, List<String[]> filas, boolean parcial,
			boolean tablaMods, boolean hayMas) {
		this.tablaMods = tablaMods;
		this.hayMas = hayMas;
		this.json = json;
		this.filas = filas;
		this.parcial = parcial;
	}

	/** Las filas nulas indican que solo se puede mostrar el JSON. */
	public static ResultadosVisualesWaifu leer(String idConsulta, String json) {
		boolean consultaVersion = ConsultasWaifu.ID_GAME_VERSION.equals(idConsulta)
				|| ConsultasWaifu.ID_GAME_VERSIONS.equals(idConsulta);
		boolean tablaMods = consultaVersion || ConsultasWaifu.ID_MODS.equals(idConsulta)
				|| ConsultasWaifu.ID_MODS_BY_ID.equals(idConsulta);
		String campo;
		if (ConsultasGuiadasWaifu.ID_MOD_POR_CLASE.equals(idConsulta)) {
			campo = ConsultasWaifu.ID_MODS;
		} else if (tablaMods) {
			campo = ConsultasWaifu.ID_MODS_BY_ID.equals(idConsulta) ? idConsulta : ConsultasWaifu.ID_MODS;
		} else if (ConsultasWaifu.ID_CLASSES.equals(idConsulta) || ConsultasWaifu.ID_CLASS.equals(idConsulta)
				|| ConsultasWaifu.ID_CLASS_DEFINITIONS.equals(idConsulta)) {
			campo = idConsulta;
		} else {
			return soloJson(json);
		}
		if (json == null) {
			return soloJson(null);
		}
		try {
			Nodo raiz = Json.leer(json);
			Nodo datos = obtener(raiz, "data");
			Nodo errores = obtener(raiz, "errors");
			Proyeccion proyeccion = new Proyeccion(campo, consultaVersion, tablaMods);
			proyeccion.parcial = esArreglo(errores) && errores.tamano() > 0;
			Nodo versiones = obtener(datos, "gameVersions");
			if (esArreglo(versiones)) {
				proyeccion.reconocida = versiones.tamano() == 0;
				for (int i = 0; i < versiones.tamano(); i++) {
					proyeccion.agregarVersion(versiones.en(i));
				}
			} else if (tiene(datos, "gameVersion")) {
				Nodo version = obtener(datos, "gameVersion");
				if (esNulo(version)) {
					proyeccion.reconocida = true;
				} else {
					proyeccion.agregarVersion(version);
				}
			}
			return proyeccion.reconocida
					? new ResultadosVisualesWaifu(json, Collections.unmodifiableList(proyeccion.filas), proyeccion.parcial,
							tablaMods, proyeccion.hayMas)
					: soloJson(json);
		} catch (RuntimeException ex) {
			return soloJson(json);
		}
	}

	private static ResultadosVisualesWaifu soloJson(String json) {
		return new ResultadosVisualesWaifu(json, null, false, false, false);
	}

	private static boolean tiene(Nodo nodo, String clave) {
		return nodo != null && nodo.esObjeto() && nodo.claves().contains(clave);
	}

	private static Nodo obtener(Nodo nodo, String clave) {
		return tiene(nodo, clave) ? nodo.obtener(clave) : null;
	}

	private static boolean esArreglo(Nodo nodo) {
		return nodo != null && nodo.esArreglo();
	}

	private static boolean esNulo(Nodo nodo) {
		return nodo == null || "null".equals(nodo.escribir().trim());
	}

	private static String texto(Nodo nodo) {
		if (nodo == null || nodo.esObjeto() || nodo.esArreglo() || esNulo(nodo)) {
			return "";
		}
		String texto = nodo.comoCadena();
		return texto == null ? "" : texto;
	}

	private static String texto(Nodo nodo, String clave) {
		return texto(obtener(nodo, clave));
	}

	private static String ids(Nodo mod) {
		Nodo ids = obtener(mod, "modIds");
		List<String> valores = new ArrayList<String>();
		if (esArreglo(ids)) {
			for (int i = 0; i < ids.tamano(); i++) {
				String valor = texto(ids.en(i));
				if (!valor.isEmpty()) {
					valores.add(valor);
				}
			}
		}
		return String.join(", ", valores);
	}

	private static final class Proyeccion {
		final String campo;
		final List<String[]> filas = new ArrayList<String[]>();
		boolean reconocida;
		boolean parcial;

		final boolean consultaVersion;
		final boolean tablaMods;
		boolean hayMas;

		Proyeccion(String campo, boolean consultaVersion, boolean tablaMods) {
			this.campo = campo;
			this.consultaVersion = consultaVersion;
			this.tablaMods = tablaMods;
		}

		void agregarVersion(Nodo version) {
			Nodo resultado = obtener(version, campo);
			String numero = texto(version, "version");
			String cargador = texto(version, "loader");
			if (ConsultasWaifu.ID_CLASS.equals(campo)) {
				if (!tiene(version, campo)) {
					parcial = true;
				} else if (esNulo(resultado)) {
					reconocida = true;
				} else {
					agregarClase(numero, cargador, resultado);
				}
				return;
			}
			Nodo aristas = obtener(resultado, "edges");
			if (consultaVersion && !numero.isEmpty() && !cargador.isEmpty()
					&& (!esArreglo(aristas) || aristas.tamano() == 0)) {
				reconocida = true;
				filas.add(new String[] {numero, cargador});
				if (!tiene(version, campo)) {
					return;
				}
			}
			if (!esArreglo(aristas)) {
				parcial = true;
				return;
			}
			reconocida |= aristas.tamano() == 0;
			Nodo pagina = obtener(resultado, "pageInfo");
			Nodo hayMas = obtener(pagina, "hasNextPage");
			boolean otraPagina = hayMas != null && "true".equals(hayMas.escribir().trim());
			if (tablaMods) {
				this.hayMas |= otraPagina;
			} else {
				parcial |= otraPagina;
			}
			for (int i = 0; i < aristas.tamano(); i++) {
				Nodo nodo = obtener(aristas.en(i), "node");
				if (tablaMods) {
					agregarDetalleMod(numero, cargador, nodo);
				} else if (ConsultasWaifu.ID_MODS.equals(campo)) {
					agregarMod(numero, cargador, nodo);
				} else if (ConsultasWaifu.ID_CLASS_DEFINITIONS.equals(campo)) {
					agregarFila(numero, cargador, texto(nodo, "name"), obtener(nodo, "mod"));
				} else {
					agregarClase(numero, cargador, nodo);
				}
			}
		}

		void agregarDetalleMod(String version, String cargador, Nodo mod) {
			String nombre = texto(mod, "name");
			String id = texto(mod, "id");
			String idsMod = ids(mod);
			if (nombre.isEmpty() && id.isEmpty() && idsMod.isEmpty()) {
				parcial = true;
				return;
			}
			reconocida = true;
			Nodo coordenadas = obtener(mod, "mavenCoordinates");
			String maven = !esNulo(coordenadas) && (coordenadas.esObjeto() || coordenadas.esArreglo())
					? coordenadas.escribir() : texto(coordenadas);
			filas.add(new String[] {version, cargador, nombre, texto(mod, "version"), texto(mod, "authors"),
					texto(mod, "license"), idsMod, texto(mod, "curseforgeProjectId"),
					texto(mod, "modrinthProjectId"), id, maven});
		}

		void agregarClase(String version, String cargador, Nodo clase) {
			String nombre = texto(clase, "name");
			Nodo definiciones = obtener(clase, "definitions");
			if (!esArreglo(definiciones) || definiciones.tamano() == 0) {
				if (!esArreglo(definiciones)) {
					parcial = true;
				}
				agregarFila(version, cargador, nombre, null);
				return;
			}
			for (int i = 0; i < definiciones.tamano(); i++) {
				Nodo definicion = definiciones.en(i);
				if (definicion == null || !definicion.esObjeto()) {
					parcial = true;
					continue;
				}
				String nombreDefinicion = texto(definicion, "name");
				agregarFila(version, cargador, nombre.isEmpty() ? nombreDefinicion : nombre,
						obtener(definicion, "mod"));
			}
		}

		void agregarMod(String version, String cargador, Nodo mod) {
			Nodo clases = obtener(mod, "classes");
			if (!esArreglo(clases)) {
				parcial = true;
				return;
			}
			reconocida |= clases.tamano() == 0;
			for (int i = 0; i < clases.tamano(); i++) {
				agregarFila(version, cargador, texto(clases.en(i), "name"), mod);
			}
		}

		void agregarFila(String version, String cargador, String clase, Nodo mod) {
			if (clase.isEmpty()) {
				parcial = true;
				return;
			}
			reconocida = true;
			filas.add(new String[] {version, cargador, clase, texto(mod, "name"), ids(mod),
					texto(mod, "curseforgeProjectId"), texto(mod, "modrinthProjectId")});
		}
	}
}
