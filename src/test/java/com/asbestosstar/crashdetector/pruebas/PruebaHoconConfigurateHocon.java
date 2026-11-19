package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.hocon.HoconConfigurateHocon;
import com.asbestosstar.crashdetector.config.hocon.Hocon;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias específicas para el motor HOCON Configurate.
 * Valida lectura, escritura y manipulación de archivos HOCON con Configurate.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.hocon.HoconConfigurateHocon" },
		nota = "Cubre funcionalidad de Configurate HOCON: sintaxis, sustituciones, arrays.")
class PruebaHoconConfigurateHocon {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String nombre = motor.nombre();
		assertNotNull(nombre);
		assertTrue(nombre.contains("configurate-hocon"));
	}

	@Test
	void leerHoconBasico() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String hocon = "nombre = \"Aplicacion\"\nversion = 1";
		Hocon.Nodo nodo = motor.leer(hocon);
		assertNotNull(nodo);
	}

	@Test
	void crearNodoHocon() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		Hocon.Nodo nodo = motor.crear();
		assertNotNull(nodo);
	}

	@Test
	void escribirHoconFormato() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		Hocon.Nodo nodo = motor.crear();
		nodo.obtener("clave").poner("valor");
		String salida = motor.escribir(nodo);
		assertNotNull(salida);
		assertTrue(salida.contains("clave"));
	}

	@Test
	void obtenerClavesDelNodo() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		Hocon.Nodo nodo = motor.crear();
		nodo.obtener("a").poner(1);
		nodo.obtener("b").poner(2);
		java.util.List<String> claves = nodo.claves();
		assertNotNull(claves);
	}

	@Test
	void obtenerValorDelNodo() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		Hocon.Nodo nodo = motor.crear();
		nodo.obtener("propiedad").poner("valor_test");
		Hocon.Nodo valor = motor.obtener(nodo, "propiedad");
		assertNotNull(valor);
	}

	@Test
	void roundTripHocon() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String hoconOriginal = "app { nombre = \"Test\" }";
		Hocon.Nodo leido = motor.leer(hoconOriginal);
		String reescrito = motor.escribir(leido);
		assertNotNull(reescrito);
	}

	@Test
	void hoconConObjetos() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String hocon = "database { host = localhost, puerto = 5432 }";
		Hocon.Nodo nodo = motor.leer(hocon);
		assertNotNull(nodo);
	}

	@Test
	void hoconConArrays() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String hocon = "servidores = [srv1, srv2, srv3]";
		Hocon.Nodo nodo = motor.leer(hocon);
		assertNotNull(nodo);
	}

	@Test
	void hoconConTiposVariados() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		String hocon = "texto = \"contenido\"\nentero = 100\ndecimal = 2.5\nbooleano = true";
		Hocon.Nodo nodo = motor.leer(hocon);
		assertNotNull(nodo);
	}

	@Test
	void ponerValorEnNodo() throws Exception {
		HoconConfigurateHocon motor = new HoconConfigurateHocon();
		Hocon.Nodo nodo = motor.crear();
		Hocon.Nodo puesto = motor.poner(nodo, "nuevo_valor");
		assertNotNull(puesto);
	}
}
