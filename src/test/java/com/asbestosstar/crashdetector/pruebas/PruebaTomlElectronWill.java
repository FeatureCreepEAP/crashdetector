package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.toml.TomlElectronWill;
import com.asbestosstar.crashdetector.config.toml.Toml;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor TOML ElectronWill.
 * Valida la lectura, escritura y manipulación de archivos TOML con NightConfig.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.toml.TomlElectronWill" },
		nota = "Cubre funcionalidad de ElectronWill NightConfig: tablas, arrays, tipos TOML.")
class PruebaTomlElectronWill {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		TomlElectronWill motor = new TomlElectronWill();
		String nombre = motor.nombre();
		assertNotNull(nombre);
		assertTrue(nombre.contains("electronwill"));
	}

	@Test
	void leerTomlBasico() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		String toml = "titulo = \"Ejemplo\"\nversion = 1";
		Toml.Nodo nodo = motor.leer(toml);
		assertNotNull(nodo);
		assertTrue(motor.esObjeto(nodo));
	}

	@Test
	void crearObjetoToml() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		Toml.Nodo obj = motor.crearObjeto();
		assertNotNull(obj);
		assertTrue(motor.esObjeto(obj));
	}

	@Test
	void crearArregloToml() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		Toml.Nodo arr = motor.crearArreglo();
		assertNotNull(arr);
		assertTrue(motor.esArreglo(arr));
	}

	@Test
	void escribirTomlConObjeto() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		Toml.Nodo obj = motor.crearObjeto();
		obj.obtener("clave").poner("valor");
		String salida = motor.escribir(obj);
		assertNotNull(salida);
		assertTrue(salida.contains("clave"));
	}

	@Test
	void obtenerClavesDelObjeto() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		Toml.Nodo obj = motor.crearObjeto();
		obj.obtener("a").poner(1);
		obj.obtener("b").poner(2);
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertTrue(claves.size() >= 2);
	}

	@Test
	void obtenerValorDelObjeto() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		Toml.Nodo obj = motor.crearObjeto();
		obj.obtener("numero").poner(42);
		Toml.Nodo valor = motor.obtener(obj, "numero");
		assertNotNull(valor);
	}

	@Test
	void roundTripToml() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		String tomlOriginal = "titulo = \"MiApp\"";
		Toml.Nodo leido = motor.leer(tomlOriginal);
		String reescrito = motor.escribir(leido);
		assertNotNull(reescrito);
		assertTrue(reescrito.contains("MiApp"));
	}

	@Test
	void tomlConTablas() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		String toml = "[database]\nhost = \"localhost\"";
		Toml.Nodo nodo = motor.leer(toml);
		assertNotNull(nodo);
	}

	@Test
	void tomlConArrays() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		String toml = "puertos = [8080, 8081, 8082]";
		Toml.Nodo nodo = motor.leer(toml);
		assertNotNull(nodo);
		assertTrue(motor.esObjeto(nodo));
	}

	@Test
	void tomlConTiposNumericosVariados() throws Exception {
		TomlElectronWill motor = new TomlElectronWill();
		String toml = "entero = 123\ndecimal = 45.67\nbooleano = true";
		Toml.Nodo nodo = motor.leer(toml);
		assertNotNull(nodo);
	}

}
