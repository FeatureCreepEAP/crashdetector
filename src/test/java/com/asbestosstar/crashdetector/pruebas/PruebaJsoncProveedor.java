package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.jsonc.Jsonc;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor JSONC.
 * Valida que se remuevan comentarios correctamente y se delegue a JSON.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.jsonc.Jsonc" },
		nota = "Cubre casos específicos de JSONC: eliminación de comentarios // y /* */, preservando cadenas.")
class PruebaJsoncProveedor {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Jsonc.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.isEmpty());
		assertTrue(nombre.contains("jsonc"));
	}

	@Test
	void leerJsoncConComentariosLinea() throws Exception {
		String jsonc = "{\"clave\":\"valor\" // comentario de linea\n}";
		Json.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerJsoncConComentariosBloque() throws Exception {
		String jsonc = "{\"a\":\"b\", /* comentario bloque */ \"c\":\"d\"}";
		Json.Nodo nodo = Jsonc.leer(jsonc);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void quitarComentariosDeLinea() throws Exception {
		String conComentario = "{\"x\":1 // comentario}";
		String sinComentario = Jsonc.quitarComentarios(conComentario);
		assertFalse(sinComentario.contains("comentario"));
		assertTrue(sinComentario.contains("\"x\""));
	}

	@Test
	void quitarComentariosDeBloque() throws Exception {
		String conComentario = "{\"prop\":true /* esto es un comentario */}";
		String sinComentario = Jsonc.quitarComentarios(conComentario);
		assertFalse(sinComentario.contains("esto es"));
		assertTrue(sinComentario.contains("true"));
	}

	@Test
	void preservarCadenasConSlashes() throws Exception {
		String jsonc = "{\"url\":\"http://ejemplo.com\"}";
		String sin = Jsonc.quitarComentarios(jsonc);
		assertTrue(sin.contains("http://"));
	}

	@Test
	void crearObjetoJsonc() throws Exception {
		Json.Nodo obj = Jsonc.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
	}

	@Test
	void escribirJsoncValida() throws Exception {
		Json.Nodo obj = Jsonc.crearObjeto();
		obj.obtener("prueba").poner("valor");
		String salida = Jsonc.escribir(obj);
		assertNotNull(salida);
		assertTrue(salida.contains("prueba"));
	}

	@Test
	void roundTripJsoncSinComentarios() throws Exception {
		String original = "{\"nombre\":\"test\"}";
		Json.Nodo leido = Jsonc.leer(original);
		String reescrito = Jsonc.escribir(leido);
		assertNotNull(reescrito);
		assertTrue(reescrito.contains("test"));
	}

	@Test
	void multipleComentariosEnLinea() throws Exception {
		String jsonc = "{\"a\":1 // com1, \"b\":2 // com2}";
		String sin = Jsonc.quitarComentarios(jsonc);
		assertFalse(sin.contains("com1"));
		assertFalse(sin.contains("com2"));
	}
}
