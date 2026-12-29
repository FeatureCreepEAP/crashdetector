package com.asbestosstar.crashdetector.waifu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.Json.Nodo;
import com.asbestosstar.crashdetector.gui.tipos.mcp.McpServidorBasicoOpcional;

class PruebaMcpWaifu {
	@Test
	void anunciaHerramientasDeLecturaYEsquemas() {
		Nodo respuesta = procesar("tools/list", "{}");
		Map<String, Nodo> herramientas = new LinkedHashMap<String, Nodo>();
		Nodo anunciadas = respuesta.obtener("result").obtener("tools");
		assertTrue(anunciadas.esArreglo());
		for (int i = 0; i < anunciadas.tamano(); i++) {
			Nodo herramienta = anunciadas.en(i);
			String nombre = herramienta.obtener("name").comoCadena();
			if (nombre.startsWith("waifu_")) {
				assertFalse(herramientas.containsKey(nombre), nombre);
				herramientas.put(nombre, herramienta);
				assertEquals("true", herramienta.obtener("annotations").obtener("readOnlyHint").escribir(), nombre);
				assertEquals("object", herramienta.obtener("inputSchema").obtener("type").comoCadena(), nombre);
			}
		}
		assertEquals(ConsultasGuiadasWaifu.ids().size() + 1, herramientas.size());
		comprobarEsquema(herramientas.get("waifu_graphql"), new String[] { "query" },
				"query", "string", "operationName", "string", "variables", "object");
		comprobarEsquema(herramientas.get("waifu_mod_by_class"), new String[] { "class" },
				"class", "string", "loader", "string", "version", "string");
		comprobarEsquema(herramientas.get("waifu_mod_information"), new String[] { "id", "loader", "version" },
				"id", "string", "loader", "string", "version", "string");
	}

	@Test
	void rechazaArgumentosGuiadosInvalidos() {
		comprobarArgumentoInvalido("waifu_mod_by_class", "[]", "arguments");
		comprobarArgumentoInvalido("waifu_mod_by_class", "{}", "class");
		comprobarArgumentoInvalido("waifu_mod_by_class", "{\"class\":42}", "class");
		comprobarArgumentoInvalido("waifu_mod_by_class", "{\"class\":\"Ejemplo\",\"version\":\"1.21\"}", "loader");
		comprobarArgumentoInvalido("waifu_mod_by_class", "{\"class\":\"Ejemplo\",\"desconocido\":true}", "desconocido");
		comprobarArgumentoInvalido("waifu_mods_by_id", "{\"ids\":\"1,cero\"}", "ids");
	}

	@Test
	void rechazaArgumentosGraphqlInvalidos() {
		comprobarArgumentoInvalido("waifu_graphql", "{\"query\":\"  \"}", "query");
		comprobarArgumentoInvalido("waifu_graphql", "{\"query\":true}", "query");
		comprobarArgumentoInvalido("waifu_graphql", "{\"query\":\"{ __typename }\",\"variables\":[]}", "variables");
		comprobarArgumentoInvalido("waifu_graphql", "{\"query\":\"{ __typename }\",\"operationName\":42}", "operationName");
	}

	@Test
	void rechazaMutacionesInclusoAlSeleccionarUnaConsulta() {
		String soloLectura = MonitorDePID.idioma.neoforgeWaifuSoloLectura();
		assertEquals(soloLectura, errorLlamada("waifu_graphql",
				"{\"query\":\"mutation Cambiar { __typename }\"}"));
		assertEquals(soloLectura, errorLlamada("waifu_graphql",
				"{\"query\":\"query Leer { __typename } mutation Cambiar { __typename }\",\"operationName\":\"Leer\"}"));
	}

	private static void comprobarEsquema(Nodo herramienta, String[] obligatorios, String... nombresYTipos) {
		Nodo esquema = herramienta.obtener("inputSchema");
		assertEquals("false", esquema.obtener("additionalProperties").escribir());
		HashSet<String> requeridos = new HashSet<String>();
		Nodo arregloRequeridos = esquema.obtener("required");
		assertTrue(arregloRequeridos.esArreglo());
		assertEquals(obligatorios.length, arregloRequeridos.tamano());
		for (int i = 0; i < arregloRequeridos.tamano(); i++) {
			requeridos.add(arregloRequeridos.en(i).comoCadena());
		}
		assertEquals(new HashSet<String>(Arrays.asList(obligatorios)), requeridos);
		Nodo propiedades = esquema.obtener("properties");
		assertEquals(nombresYTipos.length / 2, propiedades.claves().size());
		for (int i = 0; i < nombresYTipos.length; i += 2) {
			assertEquals(nombresYTipos[i + 1], propiedades.obtener(nombresYTipos[i]).obtener("type").comoCadena(),
					nombresYTipos[i]);
		}
	}

	private static void comprobarArgumentoInvalido(String herramienta, String argumentos, String campo) {
		String mensaje = errorLlamada(herramienta, argumentos);
		assertTrue(mensaje.endsWith(": " + campo), mensaje);
	}

	private static String errorLlamada(String herramienta, String argumentos) {
		Nodo respuesta = procesar("tools/call", "{\"name\":\"" + herramienta + "\",\"arguments\":" + argumentos + "}");
		assertFalse(respuesta.claves().contains("error"), respuesta.escribir());
		Nodo resultado = respuesta.obtener("result");
		assertEquals("true", resultado.obtener("isError").escribir(), respuesta.escribir());
		Nodo contenido = resultado.obtener("content");
		assertTrue(contenido.esArreglo());
		assertEquals(1, contenido.tamano());
		Nodo elemento = contenido.en(0);
		assertEquals("text", elemento.obtener("type").comoCadena());
		return elemento.obtener("text").comoCadena();
	}

	private static Nodo procesar(String metodo, String parametros) {
		Nodo respuesta = Json.leer(McpServidorBasicoOpcional.procesarJsonRpcBasico(
				"{\"jsonrpc\":\"2.0\",\"id\":7,\"method\":\"" + metodo + "\",\"params\":" + parametros + "}"));
		assertEquals("2.0", respuesta.obtener("jsonrpc").comoCadena());
		assertEquals("7", respuesta.obtener("id").escribir());
		return respuesta;
	}
}
