package com.asbestosstar.crashdetector.waifu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;

class PruebaLimiteWaifu {

	private static final String CONSULTA = "query Versiones { gameVersions { version } }";

	@Test
	void el429SinCuerpoDevuelveLaOrientacionLocalizadaSinReintentar() throws IOException {
		ServidorSimulado servidor = new ServidorSimulado(429, null);
		WaifuAPI.LimiteDeSolicitudes error = assertThrows(WaifuAPI.LimiteDeSolicitudes.class,
				() -> WaifuAPI.ejecutarConsultaGraphQL(CONSULTA, "Versiones", "{}", servidor.direccion()));
		assertEquals(MonitorDePID.idioma.neoforgeWaifuLimiteDeSolicitudes(), error.getMessage());
		assertEquals(1, servidor.solicitudes);
		assertTrue(servidor.desconectado);
	}

	@Test
	void laBusquedaDeClasesPropagaEl429YConservaElPredicado() throws IOException {
		ServidorSimulado servidor = new ServidorSimulado(429, "Contenido remoto");
		WaifuAPI.LimiteDeSolicitudes error = assertThrows(WaifuAPI.LimiteDeSolicitudes.class,
				() -> WaifuAPI.obtanerModDesdeClase("ejemplo/Mod", false, servidor.direccion()));
		assertFalse(error.getMessage().contains("Contenido remoto"));
		assertTrue(servidor.cuerpo.toString("UTF-8").contains("\"predicate\":{\"equals\":\"ejemplo/Mod\"}"));
		assertEquals(1, servidor.solicitudes);
	}

	@Test
	void otroErrorHttpConservaElEstadoYElCuerpo() throws IOException {
		ServidorSimulado servidor = new ServidorSimulado(503, "No disponible");
		IOException error = assertThrows(IOException.class,
				() -> WaifuAPI.ejecutarConsultaGraphQL(CONSULTA, "Versiones", "{}", servidor.direccion()));
		assertFalse(error instanceof WaifuAPI.LimiteDeSolicitudes);
		assertTrue(error.getMessage().contains("503"));
		assertTrue(error.getMessage().contains("No disponible"));
		assertTrue(servidor.desconectado);
	}

	private static final class ServidorSimulado {
		private final int codigo;
		private final String respuesta;
		private final ByteArrayOutputStream cuerpo = new ByteArrayOutputStream();
		private int solicitudes;
		private boolean desconectado;

		private ServidorSimulado(int codigo, String respuesta) {
			this.codigo = codigo;
			this.respuesta = respuesta;
		}

		private URL direccion() throws IOException {
			return new URL(null, "http://waifu.invalid/", new URLStreamHandler() {
				@Override
				protected URLConnection openConnection(URL direccion) {
					solicitudes++;
					return new HttpURLConnection(direccion) {
						@Override
						public void connect() {
						}

						@Override
						public void disconnect() {
							desconectado = true;
						}

						@Override
						public boolean usingProxy() {
							return false;
						}

						@Override
						public OutputStream getOutputStream() {
							return cuerpo;
						}

						@Override
						public int getResponseCode() {
							return codigo;
						}

						@Override
						public InputStream getErrorStream() {
							return respuesta == null ? null
									: new ByteArrayInputStream(respuesta.getBytes(StandardCharsets.UTF_8));
						}
					};
				}
			});
		}
	}
}
