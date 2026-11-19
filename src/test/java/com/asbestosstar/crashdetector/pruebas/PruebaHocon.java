package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.hocon.Hocon;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema de HOCON (Typesafe Config).
 * Cubre el motor disponible: Configurate HOCON.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.hocon.Hocon",
		"com.asbestosstar.crashdetector.config.hocon.HoconConfigurateHocon" },
		nota = "Cubre parseo, escritura y conversiones de HOCON. Prueba el motor Configurate.")
class PruebaHocon {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Hocon.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor HOCON disponible");
	}

	@Test
	void leerObjeto() throws Exception {
		String hocon = "nombre = valor";
		Hocon.Nodo nodo = Hocon.leer(hocon);
		assertNotNull(nodo);
	}

	@Test
	void crearObjeto() throws Exception {
		Hocon.Nodo obj = Hocon.crear();
		assertNotNull(obj);
	}

	@Test
	void crearYEscribir() throws Exception {
		Hocon.Nodo obj = Hocon.crear();
		assertNotNull(obj);
		
		obj.obtener("nombre").poner("test");
		String hocon = Hocon.escribir(obj);
		assertNotNull(hocon);
	}

	@Test
	void obtenerClave() throws Exception {
		String hocon = "nombre = Juan";
		Hocon.Nodo nodo = Hocon.leer(hocon);
		
		Hocon.Nodo nombre = nodo.obtener("nombre");
		assertNotNull(nombre);
		assertEquals("Juan", nombre.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Hocon.Nodo obj = Hocon.crear();
		obj.obtener("clave").poner("valor");
		
		Hocon.Nodo valor = obj.obtener("clave");
		assertNotNull(valor);
		assertEquals("valor", valor.comoCadena());
	}

	@Test
	void obtenerClaves() throws Exception {
		String hocon = "x = 1\ny = 2";
		Hocon.Nodo obj = Hocon.leer(hocon);
		
		java.util.List<String> claves = obj.claves();
		assertNotNull(claves);
		assertTrue(claves.size() > 0);
	}

	@Test
	void convertirACadena() throws Exception {
		String hocon = "texto = \"hola mundo\"";
		Hocon.Nodo obj = Hocon.leer(hocon);
		Hocon.Nodo texto = obj.obtener("texto");
		
		assertEquals("hola mundo", texto.comoCadena());
	}


}
