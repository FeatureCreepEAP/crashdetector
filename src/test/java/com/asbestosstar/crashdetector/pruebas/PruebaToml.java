package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.toml.Toml;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de TOML (parseo, escritura y conversiones).
 * Cubre el motor disponible: ElectronWill NightConfig.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.toml.Toml",
		"com.asbestosstar.crashdetector.config.toml.TomlElectronWill" },
		nota = "Cubre parseo, escritura y conversiones de TOML. Prueba el motor ElectronWill.")
class PruebaToml {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Toml.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor TOML disponible");
	}

	@Test
	void leerObjeto() throws Exception {
		String toml = "nombre = \"valor\"";
		Toml.Nodo nodo = Toml.leer(toml);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerArreglo() throws Exception {
		String toml = "lista = [1, 2, 3]";
		Toml.Nodo nodo = Toml.leer(toml);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void crearYEscribirObjeto() throws Exception {
		Toml.Nodo obj = Toml.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
		
		obj.obtener("nombre").poner("test");
		String toml = Toml.escribir(obj);
		assertNotNull(toml);
		assertTrue(toml.contains("nombre"));
	}

	@Test
	void obtenerClave() throws Exception {
		String toml = "nombre = \"Juan\"\nedad = 30";
		Toml.Nodo nodo = Toml.leer(toml);
		
		Toml.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Juan", nombre.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Toml.Nodo obj = Toml.crearObjeto();
		obj.obtener("clave").poner("valor");
		
		Toml.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void eliminarClave() throws Exception {
		String toml = "a = 1\nb = 2";
		Toml.Nodo obj = Toml.leer(toml);
		
		assertTrue(obj.eliminar("a"));
		assertFalse(obj.eliminar("inexistente"));
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(1, claves.size());
	}

	@Test
	void obtenerClaves() throws Exception {
		String toml = "x = 1\ny = 2\nz = 3";
		Toml.Nodo obj = Toml.leer(toml);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertEquals(3, claves.size());
		assertTrue(claves.contains("x"));
		assertTrue(claves.contains("y"));
		assertTrue(claves.contains("z"));
	}

	@Test
	void convertirACadena() throws Exception {
		String toml = "texto = \"hola mundo\"";
		Toml.Nodo obj = Toml.leer(toml);
		Toml.Nodo texto = obj.obtener("texto");
		
		assertEquals("hola mundo", texto.comoCadena());
	}

	@Test
	void objetoAnidado() throws Exception {
		String toml = "[persona]\nnombre = \"Ana\"\nedad = 25";
		Toml.Nodo obj = Toml.leer(toml);
		Toml.Nodo persona = obj.obtener("persona");
		
		assertNotNull(persona);
		assertTrue(persona.esObjeto());
		assertEquals("Ana", persona.obtener("nombre").comoCadena());
		assertEquals(25, persona.obtener("edad").comoEntero());
	}


}
