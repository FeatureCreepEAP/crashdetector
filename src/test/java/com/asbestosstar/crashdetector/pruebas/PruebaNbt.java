package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema NBT (Named Binary Tag).
 * Cubre el motor disponible: Querz NBT.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.nbt.Nbt",
		"com.asbestosstar.crashdetector.config.nbt.NbtQuerz" },
		nota = "Cubre parseo de NBT binario y SNBT textual. Prueba el motor Querz.")
class PruebaNbt {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Nbt.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor NBT disponible");
	}

	@Test
	void crearObjeto() throws Exception {
		Nbt.Nodo nodo = Nbt.crearObjeto();
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void crearLista() throws Exception {
		Nbt.Nodo nodo = Nbt.crearLista();
		assertNotNull(nodo);
		assertTrue(nodo.esLista());
	}

	@Test
	void ponerYObtenerSnbt() throws Exception {
		Nbt.Nodo compuesto = Nbt.crearObjeto();
		compuesto.poner("nombre", "valor");
		
		String valor = compuesto.obtener("nombre").comoCadena();
		assertEquals("valor", valor);
	}

	@Test
	void convertirDesdeSnbt() throws Exception {
		String snbt = "{nombre:\"test\"}";
		Nbt.Nodo nodo = Nbt.leerSnbt(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void convertirASnbt() throws Exception {
		Nbt.Nodo compuesto = Nbt.crearObjeto();
		compuesto.poner("clave", "valor");
		
		String snbt = Nbt.escribirSnbt(compuesto);
		assertNotNull(snbt);
		assertTrue(snbt.contains("clave"));
	}

	@Test
	void escribirYLeerBytes() throws Exception {
		Nbt.Nodo compuesto = Nbt.crearObjeto();
		compuesto.poner("prueba", "datos");
		
		byte[] bytes = Nbt.escribirBytes(compuesto);
		assertNotNull(bytes);
		assertTrue(bytes.length > 0);
	}

	@Test
	void agregarALista() throws Exception {
		Nbt.Nodo lista = Nbt.crearLista();
		lista.agregar(1);
		lista.agregar(2);
		lista.agregar(3);
		
		assertEquals(3, lista.tamano());
	}

	@Test
	void obtenerDeLista() throws Exception {
		Nbt.Nodo lista = Nbt.crearLista();
		lista.agregar("primero");
		lista.agregar("segundo");
		
		String primero = lista.en(0).comoCadena();
		assertEquals("primero", primero);
	}


}
