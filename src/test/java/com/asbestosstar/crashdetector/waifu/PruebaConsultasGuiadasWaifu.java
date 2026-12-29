package com.asbestosstar.crashdetector.waifu;

import static com.asbestosstar.crashdetector.waifu.ConsultasWaifu.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.Campo;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.CampoInvalido;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.Solicitud;

class PruebaConsultasGuiadasWaifu {
	@Test
	void buscaModsPorClaseEnTodasLasVersionesSinCursor() {
		Solicitud solicitud = ConsultasGuiadasWaifu.preparar(ConsultasGuiadasWaifu.ID_MOD_POR_CLASE,
				Collections.singletonMap(Campo.CLASE, "ejemplo.mod.Clase$Interna"));
		assertTrue(solicitud.graphql.contains("gameVersions(loader: $loader)"));
		assertTrue(solicitud.graphql.contains("isLoader: false"));
		assertTrue(solicitud.graphql.contains("anyClass: {name: $predicate}"));
		assertTrue(solicitud.graphql.contains("classes(where: {name: $predicate})"));
		assertFalse(solicitud.graphql.contains("$cursor"));
		assertEquals("{\"loader\":null,\"predicate\":{\"equals\":\"ejemplo/mod/Clase$Interna\"}}", solicitud.variablesJson);
	}

	@Test
	void escapaElNombreSimpleYFiltraUnaVersionCuandoSeIndica() {
		Map<Campo, String> valores = new EnumMap<>(Campo.class);
		valores.put(Campo.CLASE, "Clase$Interna");
		valores.put(Campo.VERSION, "1.21.1");
		assertEquals(Campo.CARGADOR, assertThrows(CampoInvalido.class, () ->
				ConsultasGuiadasWaifu.preparar(ConsultasGuiadasWaifu.ID_MOD_POR_CLASE, valores)).campo);
		valores.put(Campo.CARGADOR, "NeoForge");
		Solicitud solicitud = ConsultasGuiadasWaifu.preparar(ConsultasGuiadasWaifu.ID_MOD_POR_CLASE, valores);
		assertTrue(solicitud.graphql.contains("gameVersion(version: $version, loader: $loader)"));
		assertTrue(solicitud.variablesJson.contains("\"matches\":\"(?:^|/)Clase\\\\$Interna$\""));
		assertTrue(solicitud.variablesJson.contains("\"version\":\"1.21.1\""));
	}

	@Test
	void preparaTodosLosPresetsGuiadosSinAlterarElCatalogoAvanzado() {
		assertEquals(ConsultasWaifu.ids().size(), ConsultasGuiadasWaifu.ids().size());
		assertFalse(ConsultasGuiadasWaifu.ids().contains(ID_RAW));
		for (String id : ConsultasGuiadasWaifu.ids()) {
			Map<Campo, String> valores = new EnumMap<>(Campo.class);
			for (Campo campo : ConsultasGuiadasWaifu.campos(id)) {
				if (ConsultasGuiadasWaifu.obligatorio(id, campo)) {
					valores.put(campo, campo == Campo.CARGADOR ? "NeoForge" : "123");
				}
			}
			Solicitud solicitud = ConsultasGuiadasWaifu.preparar(id, valores);
			assertTrue(WaifuAPI.esConsultaGraphQLSoloLectura(solicitud.graphql), id);
			assertFalse(solicitud.graphql.contains("$cursor"), id);
			assertFalse(solicitud.graphql.contains("after:"), id);
			assertEquals(ConsultasGuiadasWaifu.obligatorio(id, Campo.VERSION) && !ID_GAME_VERSION.equals(id),
					solicitud.graphql.contains("gameVersion("), id);
		}
		assertTrue(ConsultasWaifu.obtener(ID_MODS).graphql.contains("after: $cursor"));
		assertTrue(ConsultasWaifu.obtener(ID_GAME_VERSION).graphql.contains("gameVersion("));
	}

	@Test
	void distingueIdsNumericosYFiltrosDeTexto() {
		assertEquals(Campo.IDS, assertThrows(CampoInvalido.class, () ->
				ConsultasGuiadasWaifu.preparar(ID_MODS_BY_ID, Collections.singletonMap(Campo.IDS, "20, abc"))).campo);
		assertTrue(ConsultasGuiadasWaifu.preparar(ID_MODS_BY_ID, Collections.singletonMap(Campo.IDS, "20, 37"))
				.variablesJson.contains("\"ids\":[20,37]"));
		Solicitud solicitud = ConsultasGuiadasWaifu.preparar(ID_MODS, Collections.singletonMap(Campo.MOD, "nombre\"escapado"));
		assertFalse(solicitud.graphql.contains("escapado"));
		assertTrue(solicitud.variablesJson.contains("\"name\":{\"equals\":\"nombre\\\"escapado\"}"));
	}

	@Test
	void buscaUnaVersionExactaEnElIndice() {
		Map<Campo, String> valores = new EnumMap<>(Campo.class);
		valores.put(Campo.VERSION, "1.21.1");
		valores.put(Campo.CARGADOR, "NeoForge");
		Solicitud solicitud = ConsultasGuiadasWaifu.preparar(ID_GAME_VERSION, valores);
		assertTrue(solicitud.graphql.contains("gameVersions(loader: $loader)"));
		assertEquals("{\"loader\":\"NeoForge\"}", solicitud.variablesJson);
		String otra = "{\"version\":\"1.21.1\",\"loader\":\"Fabric\"}";
		String esperada = "{\"version\":\"1.21.1\",\"loader\":\"NeoForge\"}";
		String prefijo = "{\"data\":{\"gameVersions\":[";
		assertEquals("{\"data\":{\"gameVersion\":" + esperada + "}}",
				solicitud.interpretarRespuesta(prefijo + otra + "," + esperada + "]}}"));
		assertEquals("{\"data\":{\"gameVersion\":null}}", solicitud.interpretarRespuesta(prefijo + otra + "]}}"));
		String error = "{\"errors\":[{\"message\":\"Error del índice\"}]}";
		assertEquals(error, solicitud.interpretarRespuesta(error));
		assertEquals("no es JSON", solicitud.interpretarRespuesta("no es JSON"));
	}

	@Test
	void filtraIdsTextualesSinPedirLaFechaDeIndexacion() {
		Solicitud texto = ConsultasGuiadasWaifu.preparar(ID_MODS_BY_ID,
				Collections.singletonMap(Campo.IDS, "emi, examplemod"));
		assertTrue(texto.graphql.contains("modsById: mods(where: $predicate)"));
		assertTrue(texto.variablesJson.contains("\"modId\":{\"isIn\":[\"emi\",\"examplemod\"]}"));
		assertFalse(texto.graphql.contains("indexedOn"));
		Solicitud numero = ConsultasGuiadasWaifu.preparar(ID_MODS_BY_ID, Collections.singletonMap(Campo.IDS, "20"));
		assertTrue(numero.graphql.contains("modsById(ids: $ids)"));
		assertFalse(numero.graphql.contains("indexedOn"));
		assertFalse(ConsultasGuiadasWaifu.preparar(ID_MODS, Collections.emptyMap()).graphql.contains("indexedOn"));
		assertEquals(Campo.IDS, assertThrows(CampoInvalido.class, () -> ConsultasGuiadasWaifu.preparar(
				ID_MODS_BY_ID, Collections.singletonMap(Campo.IDS, "emi,"))).campo);
	}
}
