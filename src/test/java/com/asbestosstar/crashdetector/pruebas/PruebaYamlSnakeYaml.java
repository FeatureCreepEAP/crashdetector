package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.yaml.YamlSnakeYaml;
import com.asbestosstar.crashdetector.config.yaml.Yaml;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor YAML SnakeYAML.
 * Valida lectura, escritura y manipulación de documentos YAML.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.yaml.YamlSnakeYaml" },
		nota = "Cubre funcionalidad de SnakeYAML: listas, mapas, tipos anidados, indentación.")
class PruebaYamlSnakeYaml {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String nombre = motor.nombre();
		assertNotNull(nombre);
		assertTrue(nombre.contains("snakeyaml"));
	}

	@Test
	void leerYamlBasico() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String yaml = "nombre: Juan\nedad: 30";
		Yaml.Nodo nodo = motor.leer(yaml);
		assertNotNull(nodo);
		assertTrue(motor.esObjeto(nodo));
	}

	@Test
	void leerYamlConListas() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String yaml = "items:\n  - primero\n  - segundo\n  - tercero";
		Yaml.Nodo nodo = motor.leer(yaml);
		assertNotNull(nodo);
	}

	@Test
	void crearObjetoYaml() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo obj = motor.crearObjeto();
		assertNotNull(obj);
		assertTrue(motor.esObjeto(obj));
	}

	@Test
	void crearArregloYaml() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo arr = motor.crearArreglo();
		assertNotNull(arr);
		assertTrue(motor.esArreglo(arr));
	}

	@Test
	void escribirYamlFormato() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo obj = motor.crearObjeto();
		obj.obtener("clave").poner("valor");
		String salida = motor.escribir(obj);
		assertNotNull(salida);
		assertTrue(salida.contains("clave"));
	}

	@Test
	void obtenerClavesDelObjeto() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo obj = motor.crearObjeto();
		obj.obtener("x").poner(1);
		obj.obtener("y").poner(2);
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertTrue(claves.size() >= 2);
	}

	@Test
	void obtenerValorDelObjeto() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo obj = motor.crearObjeto();
		obj.obtener("config").poner("activo");
		Yaml.Nodo valor = motor.obtener(obj, "config");
		assertNotNull(valor);
	}

	@Test
	void roundTripYaml() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String yamlOriginal = "aplicacion: MiApp\nversion: 1.0";
		Yaml.Nodo leido = motor.leer(yamlOriginal);
		String reescrito = motor.escribir(leido);
		assertNotNull(reescrito);
	}

	@Test
	void yamlConEstructurasAnidadas() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String yaml = "servidor:\n  host: localhost\n  puerto: 8080";
		Yaml.Nodo nodo = motor.leer(yaml);
		assertNotNull(nodo);
	}

	@Test
	void yamlConTiposVariados() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		String yaml = "texto: hola\nnumero: 42\ndecimal: 3.14\nbooleano: true";
		Yaml.Nodo nodo = motor.leer(yaml);
		assertNotNull(nodo);
		assertTrue(motor.esObjeto(nodo));
	}

	@Test
	void yamlVacioONulo() throws Exception {
		YamlSnakeYaml motor = new YamlSnakeYaml();
		Yaml.Nodo nodo = motor.leer("");
		assertNotNull(nodo);
	}

}
