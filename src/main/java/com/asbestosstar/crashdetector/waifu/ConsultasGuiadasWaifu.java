package com.asbestosstar.crashdetector.waifu;

import static com.asbestosstar.crashdetector.waifu.ConsultasWaifu.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.Json.Nodo;

/** Traduce los campos de búsqueda en una única operación GraphQL de lectura. */
public final class ConsultasGuiadasWaifu {
	public static final String ID_MOD_POR_CLASE = "modByClass";

	public enum Campo {
		CARGADOR("loader"), VERSION("version"), MOD("mod"), IDS("ids"), ID("id"),
		CLASE("class"), METODO("method"), CAMPO("field"), ANOTACION("annotation"),
		PAQUETE("package"), RECETA("recipe"), TIPO("type"), REGISTRO("registry"),
		ETIQUETA("tag"), ELEMENTO("entry"), UBICACION("location"), ARCHIVO("file"), ENUM("enum"), MAPA("dataMap");

		public final String clave;

		Campo(String clave) {
			this.clave = clave;
		}
	}

	private static final Pattern RAIZ_VERSION = Pattern.compile(
			"gameVersion\\((?:version: \\$version, loader: \\$loader|loader: \\$loader, version: \\$version)\\) \\{");
	private static final String MODS_POR_CLASE = "mods(where: {allOf: [{isLoader: false}, {anyClass: {name: $predicate}}]}) {\n"
			+ "count pageInfo { hasNextPage endCursor } edges { node { id name version modIds "
			+ "curseforgeProjectId modrinthProjectId classes(where: {name: $predicate}) { name } } } }";
	private static final String MIXIN = "org/spongepowered/asm/mixin/Mixin";

	private ConsultasGuiadasWaifu() {
	}

	public static List<String> ids() {
		List<String> ids = new ArrayList<String>(ConsultasWaifu.ids());
		ids.remove(ID_RAW);
		ids.add(0, ID_MOD_POR_CLASE);
		return Collections.unmodifiableList(ids);
	}

	public static List<Campo> campos(String id) {
		List<Campo> campos = new ArrayList<Campo>();
		if (!ID_RAW.equals(id)) {
			campos.add(Campo.CARGADOR);
			if (!ID_GAME_VERSIONS.equals(id)) {
				campos.add(Campo.VERSION);
			}
		}
		switch (id) {
		case ID_MODS: campos.add(Campo.MOD); break;
		case ID_MODS_BY_ID: campos.add(Campo.IDS); break;
		case ID_MOD_INFORMATION: campos.add(Campo.ID); break;
		case ID_MOD_POR_CLASE: case ID_CLASSES: case ID_CLASS: case ID_CLASS_DEFINITIONS:
		case ID_IMPLEMENTATIONS: campos.add(Campo.CLASE); break;
		case ID_METHOD_REFERENCES: campos.addAll(Arrays.asList(Campo.CLASE, Campo.METODO)); break;
		case ID_FIELD_REFERENCES: campos.addAll(Arrays.asList(Campo.CLASE, Campo.CAMPO)); break;
		case ID_ANNOTATED_CLASSES: campos.add(Campo.ANOTACION); break;
		case ID_MIXINS_BY_PACKAGE: campos.add(Campo.PAQUETE); break;
		case ID_RECIPES: campos.addAll(Arrays.asList(Campo.RECETA, Campo.TIPO)); break;
		case ID_RECIPES_BY_TYPE: campos.add(Campo.TIPO); break;
		case ID_DATA_MAPS: campos.addAll(Arrays.asList(Campo.REGISTRO, Campo.MAPA)); break;
		case ID_TAG_ENTRIES: campos.addAll(Arrays.asList(Campo.REGISTRO, Campo.ETIQUETA, Campo.ELEMENTO)); break;
		case ID_TAGS_CONTAINING_ELEMENT: campos.addAll(Arrays.asList(Campo.REGISTRO, Campo.ELEMENTO)); break;
		case ID_DATA_FILES: campos.addAll(Arrays.asList(Campo.UBICACION, Campo.ARCHIVO)); break;
		case ID_ENUM_EXTENSIONS: campos.add(Campo.ENUM); break;
		default: break;
		}
		return Collections.unmodifiableList(campos);
	}

	public static boolean obligatorio(String id, Campo campo) {
		switch (campo) {
		case VERSION: case CARGADOR: return ID_GAME_VERSION.equals(id) || ID_MOD_INFORMATION.equals(id);
		case CLASE: return !ID_CLASSES.equals(id) && !ID_CLASS_DEFINITIONS.equals(id);
		case TIPO: return ID_RECIPES_BY_TYPE.equals(id);
		case ELEMENTO: return ID_TAGS_CONTAINING_ELEMENT.equals(id);
		case ID: case IDS: case METODO: case CAMPO: case ANOTACION: case PAQUETE: case REGISTRO: case UBICACION:
			return true;
		default: return false;
		}
	}

	public static Solicitud preparar(String id, Map<Campo, String> valores) {
		ConsultasWaifu.ConsultaPredefinida preset = ConsultasWaifu.obtener(id);
		if ((preset == null && !ID_MOD_POR_CLASE.equals(id)) || ID_RAW.equals(id)) {
			throw new IllegalArgumentException(id);
		}
		for (Campo campo : campos(id)) {
			if (obligatorio(id, campo) && valor(valores, campo).isEmpty()) {
				throw new CampoInvalido(campo);
			}
		}
		String version = valor(valores, Campo.VERSION);
		String cargador = valor(valores, Campo.CARGADOR);
		if (!version.isEmpty() && cargador.isEmpty()) {
			throw new CampoInvalido(Campo.CARGADOR);
		}
		if (ID_GAME_VERSION.equals(id)) {
			ConsultasWaifu.ConsultaPredefinida listado = ConsultasWaifu.obtener(ID_GAME_VERSIONS);
			return new Solicitud(listado.graphql, listado.nombreOperacion, objeto("loader", cargador), version, cargador);
		}
		Map<String, Object> variables = new LinkedHashMap<String, Object>();
		variables.put("loader", cargador.isEmpty() ? null : cargador);
		if (!version.isEmpty() && !ID_GAME_VERSIONS.equals(id)) {
			variables.put("version", version);
		}
		String clase = nombreInterno(valor(valores, Campo.CLASE));
		if (ID_MOD_POR_CLASE.equals(id)) {
			variables.put("predicate", clase.indexOf('/') >= 0 ? objeto("equals", clase)
					: objeto("matches", "(?:^|/)" + literalRegex(clase) + "$"));
			String raiz = version.isEmpty() ? "gameVersions(loader: $loader)"
					: "gameVersion(version: $version, loader: $loader)";
			String definiciones = version.isEmpty() ? "$loader: Loader" : "$loader: Loader!, $version: String!";
			return new Solicitud("query ModsByClass(" + definiciones + ", $predicate: StringPredicate!) { "
					+ raiz + " { version loader " + MODS_POR_CLASE + " } }", "ModsByClass", variables);
		}
		String graphql = preset.graphql;
		switch (id) {
		case ID_MODS: variables.put("predicate", filtros("name", valor(valores, Campo.MOD))); break;
		case ID_MODS_BY_ID:
			String[] ids = valor(valores, Campo.IDS).split(",", -1);
			if (esIdDeMod(ids[0].trim())) {
				List<String> nombres = new ArrayList<String>();
				for (String parte : ids) {
					String nombre = parte.trim();
					if (!esIdDeMod(nombre)) {
						throw new CampoInvalido(Campo.IDS);
					}
					nombres.add(nombre);
				}
				variables.put("predicate", objeto("modId", objeto("isIn", nombres)));
				graphql = graphql.replace("$ids: [Int!]!", "$predicate: ModPredicate!")
						.replace("modsById(ids: $ids", "modsById: mods(where: $predicate");
			} else {
				variables.put("ids", idsNumericos(ids));
			}
			break;
		case ID_MOD_INFORMATION: variables.put("id", idNumerico(valor(valores, Campo.ID), Campo.ID)); break;
		case ID_CLASSES: case ID_CLASS_DEFINITIONS: variables.put("predicate", filtros("name", clase)); break;
		case ID_CLASS: variables.put("name", clase); break;
		case ID_IMPLEMENTATIONS: variables.put("class", clase); break;
		case ID_METHOD_REFERENCES: case ID_FIELD_REFERENCES:
			variables.put("class", clase);
			boolean metodo = ID_METHOD_REFERENCES.equals(id);
			variables.put(metodo ? "methodFilter" : "fieldFilter", filtros("name", valor(valores, metodo ? Campo.METODO : Campo.CAMPO)));
			break;
		case ID_ANNOTATED_CLASSES:
			Map<String, Object> anotacion = filtros("type", nombreInterno(valor(valores, Campo.ANOTACION)));
			variables.put("annotationPredicate", anotacion);
			variables.put("predicate", objeto("anyAnnotation", anotacion));
			break;
		case ID_MIXINS_BY_PACKAGE:
			String paquete = nombreInterno(valor(valores, Campo.PAQUETE));
			variables.put("predicate", objeto("allOf", Arrays.asList(
					objeto("anyAnnotation", filtros("type", MIXIN)),
					objeto("name", objeto("matches", "^" + literalRegex(paquete.endsWith("/") ? paquete : paquete + "/") + ".*")))));
			break;
		case ID_RECIPES: variables.put("predicate", filtros("name", valor(valores, Campo.RECETA), "type", valor(valores, Campo.TIPO))); break;
		case ID_RECIPES_BY_TYPE: variables.put("type", valor(valores, Campo.TIPO)); break;
		case ID_DATA_MAPS: variables.put("predicate", filtros("name", valor(valores, Campo.MAPA))); break;
		case ID_TAG_ENTRIES: variables.put("predicate", filtros("tag", valor(valores, Campo.ETIQUETA), "entry", valor(valores, Campo.ELEMENTO))); break;
		case ID_TAGS_CONTAINING_ELEMENT: variables.put("entry", valor(valores, Campo.ELEMENTO)); break;
		case ID_DATA_FILES:
			variables.put("location", valor(valores, Campo.UBICACION));
			variables.put("predicate", filtros("name", valor(valores, Campo.ARCHIVO)));
			break;
		case ID_ENUM_EXTENSIONS: variables.put("predicate", filtros("enum", nombreInterno(valor(valores, Campo.ENUM)))); break;
		default: break;
		}
		if (!valor(valores, Campo.REGISTRO).isEmpty() && campos(id).contains(Campo.REGISTRO)) {
			variables.put("registry", valor(valores, Campo.REGISTRO));
		}
		if (version.isEmpty() && !ID_GAME_VERSIONS.equals(id)) {
			graphql = RAIZ_VERSION.matcher(graphql).replaceFirst(Matcher.quoteReplacement("gameVersions(loader: $loader) {\n    version loader"))
					.replace("$version: String!, ", "").replace("$loader: Loader!", "$loader: Loader");
		}
		// Cada conexión tiene su propio cursor. El formulario solo pide la primera página.
		graphql = graphql.replace(", $cursor: ID", "").replace(", after: $cursor", "");
		return new Solicitud(graphql, preset.nombreOperacion, variables);
	}

	private static String valor(Map<Campo, String> valores, Campo campo) {
		String valor = valores.get(campo);
		return valor == null ? "" : valor.trim();
	}

	private static String nombreInterno(String nombre) {
		return nombre.replace('.', '/');
	}

	private static String literalRegex(String texto) {
		StringBuilder salida = new StringBuilder();
		for (int i = 0; i < texto.length(); i++) {
			char letra = texto.charAt(i);
			if ("\\.[]{}()*+-?^$|".indexOf(letra) >= 0) {
				salida.append('\\');
			}
			salida.append(letra);
		}
		return salida.toString();
	}

	private static int idNumerico(String valor, Campo campo) {
		try {
			int id = Integer.parseInt(valor);
			if (id > 0) {
				return id;
			}
		} catch (NumberFormatException ignorada) {
			// La interfaz identifica el campo inválido antes de iniciar la solicitud.
		}
		throw new CampoInvalido(campo);
	}

	private static boolean esIdDeMod(String valor) {
		return valor.matches("[a-z][a-z0-9_-]*");
	}

	private static List<Integer> idsNumericos(String[] partes) {
		List<Integer> ids = new ArrayList<Integer>();
		for (String parte : partes) {
			ids.add(idNumerico(parte.trim(), Campo.IDS));
		}
		return ids;
	}

	private static Map<String, Object> objeto(String clave, Object valor) {
		return Collections.singletonMap(clave, valor);
	}

	private static Map<String, Object> filtros(String... pares) {
		Map<String, Object> filtros = new LinkedHashMap<String, Object>();
		for (int i = 0; i < pares.length; i += 2) {
			if (!pares[i + 1].isEmpty()) {
				filtros.put(pares[i], objeto("equals", pares[i + 1]));
			}
		}
		return filtros.isEmpty() ? null : filtros;
	}

	private static String json(Object valor) {
		if (valor == null || valor instanceof Number) {
			return String.valueOf(valor);
		}
		if (valor instanceof Nodo) {
			return ((Nodo) valor).escribir();
		}
		if (valor instanceof Map<?, ?>) {
			List<String> pares = new ArrayList<String>();
			for (Map.Entry<?, ?> entrada : ((Map<?, ?>) valor).entrySet()) {
				pares.add(json(entrada.getKey()) + ":" + json(entrada.getValue()));
			}
			return "{" + String.join(",", pares) + "}";
		}
		if (valor instanceof Iterable<?>) {
			List<String> elementos = new ArrayList<String>();
			for (Object elemento : (Iterable<?>) valor) {
				elementos.add(json(elemento));
			}
			return "[" + String.join(",", elementos) + "]";
		}
		String texto = (String) valor;
		StringBuilder salida = new StringBuilder("\"");
		for (int i = 0; i < texto.length(); i++) {
			char letra = texto.charAt(i);
			if (letra < 32) {
				salida.append(String.format("\\u%04x", (int) letra));
			} else {
				if (letra == '\\' || letra == '"') {
					salida.append('\\');
				}
				salida.append(letra);
			}
		}
		return salida.append('"').toString();
	}

	public static final class CampoInvalido extends IllegalArgumentException {
		private static final long serialVersionUID = 1L;
		public final Campo campo;

		private CampoInvalido(Campo campo) {
			this.campo = campo;
		}
	}

	public static final class Solicitud {
		public final String graphql;
		public final String operacion;
		public final String variablesJson;

		private final String version;
		private final String cargador;

		private Solicitud(String graphql, String operacion, Map<String, Object> variables) {
			this(graphql, operacion, variables, null, null);
		}

		private Solicitud(String graphql, String operacion, Map<String, Object> variables, String version, String cargador) {
			this.version = version;
			this.cargador = cargador;
			this.graphql = graphql;
			this.operacion = operacion;
			this.variablesJson = json(variables);
		}

		public String ejecutar() throws IOException {
			return interpretarRespuesta(WaifuAPI.ejecutarConsultaGraphQL(graphql, operacion, variablesJson));
		}

		String interpretarRespuesta(String respuesta) {
			if (version == null) {
				return respuesta;
			}
			try {
				Nodo raiz = Json.leer(respuesta);
				if (!raiz.esObjeto() || raiz.claves().contains("errors") || !raiz.claves().contains("data")) {
					return respuesta;
				}
				Nodo datos = raiz.obtener("data");
				if (!datos.esObjeto() || !datos.claves().contains("gameVersions")) {
					return respuesta;
				}
				Nodo versiones = datos.obtener("gameVersions");
				if (!versiones.esArreglo()) {
					return respuesta;
				}
				Nodo encontrado = null;
				for (int i = 0; i < versiones.tamano(); i++) {
					Nodo entrada = versiones.en(i);
					if (!entrada.esObjeto() || !entrada.claves().containsAll(Arrays.asList("version", "loader"))) {
						return respuesta;
					}
					Nodo numero = entrada.obtener("version");
					Nodo motor = entrada.obtener("loader");
					if (!esCadena(numero) || !esCadena(motor)) {
						return respuesta;
					}
					if (version.equals(numero.comoCadena()) && cargador.equals(motor.comoCadena())) {
						encontrado = entrada;
					}
				}
				// Algunos motores omiten las propiedades nulas al escribir un objeto.
				Map<String, Object> datosFiltrados = propiedades(datos);
				datosFiltrados.remove("gameVersions");
				datosFiltrados.put("gameVersion", encontrado);
				Map<String, Object> resultado = propiedades(raiz);
				resultado.put("data", datosFiltrados);
				return json(resultado);
			} catch (RuntimeException ex) {
				return respuesta;
			}
		}

		private static Map<String, Object> propiedades(Nodo nodo) {
			Map<String, Object> propiedades = new LinkedHashMap<String, Object>();
			for (String clave : nodo.claves()) {
				propiedades.put(clave, nodo.obtener(clave));
			}
			return propiedades;
		}

		private static boolean esCadena(Nodo elemento) {
			return elemento.escribir().trim().startsWith("\"");
		}
	}
}
