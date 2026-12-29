package com.asbestosstar.crashdetector.pruebas;

import static com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.ID_MOD_POR_CLASE;
import static com.asbestosstar.crashdetector.waifu.ConsultasWaifu.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.gui.tipos.waifu.ResultadosVisualesWaifu;

class PruebaResultadosVisualesWaifu {
	@Test
	void buscaModsPorClaseEnUnaVersionOEnVarias() {
		String neoforge = version("1.21.1", "NeoForge", "\"mods\":{\"edges\":[{\"node\":{"
				+ "\"name\":\"Ámbar\",\"modIds\":[\"ambar\",\"ambar_api\"],\"curseforgeProjectId\":123,"
				+ "\"modrinthProjectId\":\"pAbC\",\"classes\":[{\"name\":\"ejemplo\\/Clase$Interna\"},"
				+ "{\"name\":\"otro/Clase$Interna\"}]}}]}");
		String forge = version("1.20.1", "Forge", "\"mods\":{\"edges\":[{\"node\":{"
				+ "\"name\":\"Otro mod\",\"modIds\":[\"otro\"],\"curseforgeProjectId\":null,"
				+ "\"modrinthProjectId\":null,\"classes\":[{\"name\":\"ejemplo/Clase$Interna\"}]}}]}");
		String[] primera = {"1.21.1", "NeoForge", "ejemplo/Clase$Interna", "Ámbar", "ambar, ambar_api", "123", "pAbC"};
		String[] segunda = {"1.21.1", "NeoForge", "otro/Clase$Interna", "Ámbar", "ambar, ambar_api", "123", "pAbC"};
		String[] tercera = {"1.20.1", "Forge", "ejemplo/Clase$Interna", "Otro mod", "otro", "", ""};
		comprobarFilas(ID_MOD_POR_CLASE, enUnaVersion(neoforge), false, primera, segunda);
		comprobarFilas(ID_MOD_POR_CLASE, " {\n  \"data\": {\"gameVersions\": [" + neoforge + ", " + forge + "]}}\n",
				false, primera, segunda, tercera);
	}

	@Test
	void expandeLasDefinicionesDeCadaClase() {
		String datos = version("1.21.1", "NeoForge", "\"classes\":{\"edges\":["
				+ "{\"node\":{\"name\":\"ejemplo/Clase\",\"definitions\":["
				+ "{\"name\":\"ejemplo/Clase\",\"mod\":{\"name\":\"Mod A\",\"modIds\":[\"a\"]}},"
				+ "{\"name\":\"ejemplo/Clase\",\"mod\":{\"name\":\"Mod B\",\"modIds\":[\"b\"]}}]}},"
				+ "{\"node\":{\"name\":\"ejemplo/SinMod\",\"definitions\":[]}}]}");
		comprobarFilas(ID_CLASSES, enUnaVersion(datos), false,
				new String[] {"1.21.1", "NeoForge", "ejemplo/Clase", "Mod A", "a", "", ""},
				new String[] {"1.21.1", "NeoForge", "ejemplo/Clase", "Mod B", "b", "", ""},
				new String[] {"1.21.1", "NeoForge", "ejemplo/SinMod", "", "", "", ""});
	}

	@Test
	void leeUnaClasePorNombreEnVariasVersiones() {
		String ausente = version("1.21.1", "NeoForge", "\"class\":null");
		String presente = version("1.20.1", "Forge", "\"class\":{\"name\":\"ejemplo/Clase\",\"definitions\":["
				+ "{\"name\":\"ejemplo/Clase\",\"mod\":{\"name\":\"Mod A\",\"modIds\":[],\"curseforgeProjectId\":456}}]}");
		comprobarFilas(ID_CLASS, "{\"data\":{\"gameVersions\":[" + ausente + "," + presente + "]}}", false,
				new String[] {"1.20.1", "Forge", "ejemplo/Clase", "Mod A", "", "456", ""});
	}

	@Test
	void leeUnaConexionDeDefinicionesDeClase() {
		String datos = version("1.20.1", "Forge", "\"classDefinitions\":{\"edges\":[{\"node\":{"
				+ "\"name\":\"ejemplo/Clase\",\"mod\":{\"name\":\"Mod A\",\"modIds\":[\"a\"],\"modrinthProjectId\":\"mA\"}}}]}");
		comprobarFilas(ID_CLASS_DEFINITIONS, enUnaVersion(datos), false,
				new String[] {"1.20.1", "Forge", "ejemplo/Clase", "Mod A", "a", "", "mA"});
	}

	@Test
	void diferenciaUnaTablaVaciaDeUnaRespuestaNoReconocida() {
		comprobarFilas(ID_MOD_POR_CLASE, "{\"data\":{\"gameVersions\":[]}}", false);
		comprobarFilas(ID_MOD_POR_CLASE, enUnaVersion("null"), false);
		comprobarFilas(ID_CLASS, enUnaVersion("{\"class\":null}"), false);
		String vacio = enUnaVersion("{\"classes\":{\"edges\":[]}}");
		comprobarFilas(ID_CLASSES, vacio, false);
		comprobarSoloJson(ID_RAW, vacio);
		comprobarSoloJson(ID_CLASSES, enUnaVersion("{\"recipes\":{\"edges\":[]}}"));
		comprobarSoloJson(ID_CLASSES, "{\"data\":");
		comprobarSoloJson(ID_CLASSES, null);
	}

	@Test
	void conservaLasFilasAunqueLaRespuestaSeaParcial() {
		String clase = "{\"node\":{\"name\":\"ejemplo/Valida\",\"mod\":null}}";
		String base = "\"classDefinitions\":{\"edges\":[" + clase + "]";
		String[] esperada = {"1.20.1", "Forge", "ejemplo/Valida", "", "", "", ""};
		comprobarFilas(ID_CLASS_DEFINITIONS, enUnaVersion(version("1.20.1", "Forge", base
				+ ",\"pageInfo\":{\"hasNextPage\":true,\"endCursor\":\"pagina-2\"}}")), true, esperada);
		comprobarFilas(ID_CLASS_DEFINITIONS, enUnaVersion(version("1.20.1", "Forge",
				"\"classDefinitions\":{\"edges\":[{\"node\":null}," + clase + "]}")), true, esperada);
		String datos = version("1.20.1", "Forge", base + "}");
		comprobarFilas(ID_CLASS_DEFINITIONS, "{\"errors\":[{\"message\":\"Datos incompletos\"}],\"data\":{\"gameVersion\":"
				+ datos + "}}", true, esperada);
	}

	@Test
	void muestraVersionYCargadorSinPedirMods() {
		String datos = "{\"version\":\"26.4\",\"loader\":\"Fabric\"}";
		comprobarFilas(ID_GAME_VERSION, enUnaVersion(datos), false, new String[] {"26.4", "Fabric"});
		comprobarFilas(ID_GAME_VERSIONS, "{\"data\":{\"gameVersions\":[" + datos + "]}}", false,
				new String[] {"26.4", "Fabric"});
		comprobarFilas(ID_GAME_VERSION, enUnaVersion("null"), false);
	}

	@Test
	void muestraModsDeUnaVersionYConservaLaPaginacionEnJson() {
		String conexion = "{\"count\":500,\"pageInfo\":{\"hasNextPage\":true,\"endCursor\":\"NTAw\"},"
				+ "\"edges\":[{\"node\":{\"id\":5,\"name\":\"Can\\u0027t Go Down\",\"version\":\"1.0.1\","
				+ "\"authors\":\"BizCub\",\"license\":\"MIT\",\"modIds\":[\"cant_go_down\"],"
				+ "\"curseforgeProjectId\":1252460,\"modrinthProjectId\":\"ix6R9acn\",\"mavenCoordinates\":null}}]}";
		String[] fila = {"26.4", "Fabric", "Can't Go Down", "1.0.1", "BizCub", "MIT", "cant_go_down",
				"1252460", "ix6R9acn", "5", ""};
		String json = enUnaVersion(version("26.4", "Fabric", "\"mods\":" + conexion));
		comprobarFilas(ID_GAME_VERSION, json, false, fila);
		comprobarFilas(ID_MODS, json, false, fila);
		comprobarFilas(ID_MODS_BY_ID, enUnaVersion(version("26.4", "Fabric", "\"modsById\":" + conexion)), false, fila);
		assertTrue(ResultadosVisualesWaifu.leer(ID_GAME_VERSION, json).hayMas);
		assertTrue(ResultadosVisualesWaifu.leer(ID_GAME_VERSION, json).tablaMods);
	}

	private static String version(String numero, String cargador, String consulta) {
		return "{\"version\":\"" + numero + "\",\"loader\":\"" + cargador + "\"," + consulta + "}";
	}

	private static String enUnaVersion(String datos) {
		return "{\"data\":{\"gameVersion\":" + datos + "}}";
	}

	private static void comprobarFilas(String consulta, String json, boolean parcial, String[]... esperadas) {
		ResultadosVisualesWaifu resultado = ResultadosVisualesWaifu.leer(consulta, json);
		assertEquals(json, resultado.json);
		assertEquals(parcial, resultado.parcial);
		assertNotNull(resultado.filas);
		assertEquals(esperadas.length, resultado.filas.size());
		for (int i = 0; i < esperadas.length; i++) {
			assertArrayEquals(esperadas[i], resultado.filas.get(i), "Fila " + i);
		}
	}

	private static void comprobarSoloJson(String consulta, String json) {
		ResultadosVisualesWaifu resultado = ResultadosVisualesWaifu.leer(consulta, json);
		assertEquals(json, resultado.json);
		assertNull(resultado.filas);
		assertFalse(resultado.parcial);
	}
}
