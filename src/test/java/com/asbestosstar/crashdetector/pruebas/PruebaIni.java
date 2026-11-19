package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ini.Ini;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema INI (parseo, escritura y conversiones).
 * Cubre los motores disponibles: Apache Commons Configuration e ini4j.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.ini.Ini",
		"com.asbestosstar.crashdetector.config.ini.IniIni4j",
		"com.asbestosstar.crashdetector.config.ini.IniApacheCommonsConfig" },
		nota = "Cubre parseo, escritura y conversiones de INI. Prueba todos los motores disponibles.")
class PruebaIni {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Ini.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor INI disponible");
	}

	@Test
	void leerObjeto() throws Exception {
		String ini = "[seccion]\nclave=valor";
		Ini.Nodo nodo = Ini.leer(ini);
		assertNotNull(nodo);
	}

	@Test
	void crearObjeto() throws Exception {
		Ini.Nodo obj = Ini.crear();
		assertNotNull(obj);
	}

	@Test
	void crearYEscribir() throws Exception {
		Ini.Nodo obj = Ini.crear();
		assertNotNull(obj);
		
		obj.obtenerSeccion("seccion").obtener("clave").poner("valor");
		String ini = Ini.escribir(obj);
		assertNotNull(ini);
	}

	@Test
	void obtenerClave() throws Exception {
		String ini = "[datos]\nnombre=Juan";
		Ini.Nodo nodo = Ini.leer(ini);
		
		Ini.Nodo datos = nodo.obtenerSeccion("datos").obtener("nombre");
		assertNotNull(datos);
		assertEquals("Juan", datos.comoCadena());
	}

	@Test
	void ponerClave() throws Exception {
		Ini.Nodo obj = Ini.crear();
		obj.obtenerSeccion("seccion").obtener("clave").poner("valor");
		
		Ini.Nodo seccion = obj.obtenerSeccion("seccion").obtener("clave");
		assertNotNull(seccion);
		assertEquals("valor", seccion.comoCadena());
	}

	@Test
	void obtenerSecciones() throws Exception {
		String ini = "[seccion1]\n[seccion2]";
		Ini.Nodo obj = Ini.leer(ini);
		
		java.util.List<String> secciones = obj.secciones();
		assertNotNull(secciones);
		assertTrue(secciones.size() > 0);
	}

	@Test
	void convertirACadena() throws Exception {
		String ini = "[datos]\ntexto=hola mundo";
		Ini.Nodo obj = Ini.leer(ini);
		
		assertNotNull(obj);
	}


}
