package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.yaml.Yaml;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de YAML (parseo, escritura y conversiones).
 * Cubre el motor disponible: SnakeYAML.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.yaml.Yaml",
		"com.asbestosstar.crashdetector.config.yaml.YamlSnakeYaml" },
		nota = "Cubre parseo, escritura y conversiones de YAML. Prueba el motor SnakeYAML.")
class PruebaYaml {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Yaml.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor YAML disponible");
	}

	@Test
	void leerObjeto() throws Exception {
		String yaml = "nombre: valor";
		Yaml.Nodo nodo = Yaml.leer(yaml);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerArreglo() throws Exception {
		String yaml = "lista:\n  - 1\n  - 2\n  - 3";
		Yaml.Nodo nodo = Yaml.leer(yaml);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void crearYEscribirObjeto() throws Exception {
		Yaml.Nodo obj = Yaml.crearObjeto();
		assertNotNull(obj);
		assertTrue(obj.esObjeto());
		
		obj.obtener("nombre").poner("test");
		String yaml = Yaml.escribir(obj);
		assertNotNull(yaml);
		assertTrue(yaml.contains("nombre"));
	}

	@Test
	void obtenerClave() throws Exception {
		String yaml = "nombre: Juan\nedad: 30";
		Yaml.Nodo nodo = Yaml.leer(yaml);
		
		Yaml.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Juan", nombre.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Yaml.Nodo obj = Yaml.crearObjeto();
		obj.obtener("clave").poner("valor");
		
		Yaml.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void eliminarClave() throws Exception {
		String yaml = "a: 1\nb: 2";
		Yaml.Nodo obj = Yaml.leer(yaml);
		
		assertTrue(obj.eliminar("a"));
		assertFalse(obj.eliminar("inexistente"));
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
	}

	@Test
	void obtenerClaves() throws Exception {
		String yaml = "x: 1\ny: 2\nz: 3";
		Yaml.Nodo obj = Yaml.leer(yaml);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertTrue(claves.size() > 0);
	}

	@Test
	void convertirACadena() throws Exception {
		String yaml = "texto: 'hola mundo'";
		Yaml.Nodo obj = Yaml.leer(yaml);
		Yaml.Nodo texto = obj.obtener("texto");
		
		assertEquals("hola mundo", texto.comoCadena());
	}

	@Test
	void objetoAnidado() throws Exception {
		String yaml = "persona:\n  nombre: Ana\n  edad: 25";
		Yaml.Nodo obj = Yaml.leer(yaml);
		Yaml.Nodo persona = obj.obtener("persona");
		
		assertNotNull(persona);
		assertTrue(persona.esObjeto());
	}


}
