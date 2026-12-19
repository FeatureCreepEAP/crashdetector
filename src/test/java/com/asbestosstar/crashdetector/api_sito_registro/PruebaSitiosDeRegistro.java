package com.asbestosstar.crashdetector.api_sito_registro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

/** Comprueba los contratos de respuesta de los sitios que comparten registros. */
class PruebaSitiosDeRegistro {

	@Test
	void registraTodosLosProveedoresDeRegistro() {
		assertEquals("SecureLogger", new SecureLoggerAPI().nombre());
		assertEquals("stikked", new StikkedAPI().nombre());
		assertEquals("mclogs", new MCLogsAPI().nombre());
		assertEquals("PastesDev", new PastesDevAPI().nombre());
		assertEquals("CrashDetectorPaste", new CrashDetectorPasteAPI().nombre());
		assertEquals("gnomebotdev", new GnomeBotDevAPI().nombre());

		assertEquals(Arrays.asList("https://securelogger.net/save/log?", "https://securelogger.top/save/log?",
				"https://ruzone.securelogger.net/save/log?"), new SecureLoggerAPI().sitiosPorDefecto());
		assertEquals(Arrays.asList("https://paste.mikumikudance.jp/api/create",
				"https://paste.mikumikudance.jp/en/api/create"), new StikkedAPI().sitiosPorDefecto());
		assertEquals(Arrays.asList("https://api.mclo.gs/1/log"), new MCLogsAPI().sitiosPorDefecto());
		assertEquals(Arrays.asList("https://api.pastes.dev/post"), new PastesDevAPI().sitiosPorDefecto());
		assertEquals(Arrays.asList(
				"https://asbestosstar.egoism.jp/crash_detector/paste/endpoint.php?action=save_log"),
				new CrashDetectorPasteAPI().sitiosPorDefecto());
		assertEquals(new MCLogsAPI().sitiosPorDefecto(), new GnomeBotDevAPI().sitiosPorDefecto());
	}

	@Test
	void mclogsLeeTodosLosCamposConElMotorJsonCompartido() {
		String respuesta = "{\"url\":\"https:\\/\\/mclo.gs/id-1\",\"source\":\"Log \\\"principal\\\"\","
				+ "\"id\":\"id-1\",\"created\":42,\"expires\":\"43\",\"size\":44,"
				+ "\"lines\":5,\"errors\":1,\"raw\":\"https:\\/\\/api.mclo.gs/1/raw/id-1\","
				+ "\"token\":\"token-1\"}";
		MCLogsAPI api = new MCLogsAPI();
		HistoriaMCLogs.EntradaMCLogs entrada = api.extraerEntradaDeRespuesta(respuesta, "https://api.mclo.gs/1/log");

		assertEquals("id-1", entrada.id);
		assertEquals("https://mclo.gs/id-1", entrada.url);
		assertEquals("https://api.mclo.gs/1/raw/id-1", entrada.raw);
		assertEquals("token-1", entrada.token);
		assertEquals("Log \"principal\"", entrada.source);
		assertEquals(42L, entrada.created);
		assertEquals(43L, entrada.expires);
		assertEquals(44L, entrada.size);
		assertEquals(5L, entrada.lines);
		assertEquals(1L, entrada.errors);
		assertEquals("https://api.mclo.gs/1/log", entrada.endpoint);
		assertEquals("el servidor rechazó la petición", api.extraerErrorDeRespuesta(
				"{\"error\":\"el servidor rechazó la petición\"}"));
	}

	@Test
	void mclogsUsaValoresSegurosParaJSONInvalido() {
		HistoriaMCLogs.EntradaMCLogs entrada = new MCLogsAPI().extraerEntradaDeRespuesta("[\"no es objeto\"]", "api");

		assertEquals("", entrada.id);
		assertEquals("", entrada.url);
		assertEquals(0L, entrada.created);
		assertEquals("desconocido", new MCLogsAPI().extraerErrorDeRespuesta("no es JSON"));
	}

	@Test
	void pastesDevLeeLaClaveJSONYAceptaLaCabeceraLocation() {
		assertEquals("clave-17", PastesDevAPI.extraerKeyDeJson("{\"otra\":true,\"key\":\"clave-17\"}"));
		assertEquals("clave-17", PastesDevAPI.extraerKeyDeLocation("https://api.pastes.dev/clave-17"));
		assertEquals("clave-17", PastesDevAPI.extraerKeyDeLocation("/clave-17/view"));
		assertNull(PastesDevAPI.extraerKeyDeJson("{malformado"));
		assertNull(PastesDevAPI.extraerKeyDeLocation(null));
	}

	@Test
	void secureLoggerObtieneElEnlaceDesdeJSON() {
		assertEquals("https://securelogger.net/files/log-2",
				SecureLoggerAPI.extraerEnlace("{\"status\":true,\"link\":\"https:\\/\\/securelogger.net/files/log-2\"}"));
		assertNull(SecureLoggerAPI.extraerEnlace("{\"link\":null}"));
		assertNull(SecureLoggerAPI.extraerEnlace("respuesta de texto"));
	}

	@Test
	void crashDetectorPasteDecodificaCamposJSONSinDesescapadoManual() {
		String respuesta = "{\"raw_link\":\"https:\\/\\/example.test/raw?id=abc\","
				+ "\"link\":\"https:\\/\\/example.test/view?id=abc\"}";

		assertEquals("https://example.test/view?id=abc", CrashDetectorPasteAPI.extraerLinkDeJson(respuesta));
		assertEquals("https://example.test/raw?id=abc", CrashDetectorPasteAPI.extraerRawLinkDeJson(respuesta));
		assertEquals("12", CrashDetectorPasteAPI.extraerLinkDeJson("{\"link\":12}"));
		assertEquals("", CrashDetectorPasteAPI.extraerRawLinkDeJson("no es JSON"));
	}

	@Test
	void gnomeBotTransformaElSegmentoFinalDelEnlace() {
		GnomeBotDevAPI api = new GnomeBotDevAPI();
		assertEquals("https://gnomebot.dev/paste/mclogs/codigo",
				api.convertirUrlAMirror("https://mclo.gs/codigo"));
		assertEquals("https://gnomebot.dev/paste/mclogs/paste", api.convertirUrlAMirror("https://example.test/paste"));
		assertNull(api.convertirUrlAMirror(null));
	}

	@Test
	void stikkedConservaSuRespuestaDeTextoYPropagaElErrorDelServidor() throws Exception {
		String enlace = "https://paste.mikumikudance.jp/view/abc123";
		assertEquals(enlace, StikkedAPI.extraerEnlaceDeRespuesta(enlace));

		ErrorConPublicar error = assertThrows(ErrorConPublicar.class,
				() -> StikkedAPI.extraerEnlaceDeRespuesta("Error: contenido demasiado grande"));
		assertEquals("Error: contenido demasiado grande", error.problema);
	}

	@Test
	void lectorJsonCompartidoRechazaRaicesQueNoSonObjetos() {
		assertTrue(JsonDeRespuesta.leer("{\"ok\":true}").esObjeto());
		assertNull(JsonDeRespuesta.leer("[]"));
		assertNull(JsonDeRespuesta.leer(""));
		assertNull(JsonDeRespuesta.leer("{invalido"));
	}
}