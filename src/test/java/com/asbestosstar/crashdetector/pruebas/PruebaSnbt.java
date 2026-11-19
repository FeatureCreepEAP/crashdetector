package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.snbt.Snbt;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el sistema SNBT (Stringified Named Binary Tag).
 * SNBT es una representación textual de NBT que usa el mismo motor subyacente.
 * Cubre el motor disponible: Querz SNBT.
 */
@PruebaDe(valor = {
		"com.asbestosstar.crashdetector.config.snbt.Snbt",
		"com.asbestosstar.crashdetector.config.nbt.NbtQuerz" },
		nota = "Cubre parseo, escritura y conversiones de SNBT textual. Prueba el motor Querz.")
class PruebaSnbt {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void motorEstaDisponible() {
		String nombre = Snbt.nombreMotor();
		assertNotNull(nombre);
		assertFalse(nombre.equals("ninguno"), "Deberia haber un motor SNBT disponible");
	}

	@Test
	void leerSnbtSimple() throws Exception {
		String snbt = "{nombre:\"valor\"}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerSnbtConNumeros() throws Exception {
		String snbt = "{x:1,y:2,z:3}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerSnbtConArreglo() throws Exception {
		String snbt = "{lista:[I;1,2,3]}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void leerSnbtConLista() throws Exception {
		String snbt = "{elementos:[]}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void escribirSnbtSimple() throws Exception {
		Snbt.Nodo nodo = Snbt.leer("{clave:\"valor\"}");
		String snbt = Snbt.escribir(nodo);
		assertNotNull(snbt);
		assertTrue(snbt.contains("clave"));
		assertTrue(snbt.contains("valor"));
	}

	@Test
	void roundTripSnbt() throws Exception {
		String original = "{nombre:\"Juan\",edad:25}";  
		Snbt.Nodo nodo = Snbt.leer(original);
		String reescrito = Snbt.escribir(nodo);
		
		assertNotNull(reescrito);
		Snbt.Nodo nodoReconvertido = Snbt.leer(reescrito);
		assertNotNull(nodoReconvertido);
	}

	@Test
	void compuestoAnidado() throws Exception {
		String snbt = "{externo:{interno:\"anidado\"}}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void stringEspecial() throws Exception {
		String snbt = "{especial:\"con espacios y números 123\"}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
	}

	@Test
	void formatoSnbtEstandar() throws Exception {
		// El formato SNBT estándar usa comillas para cadenas de caracteres
		String snbt = "{nombre:\"test\",valor:42}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}

	@Test
	void listaDeCompuestos() throws Exception {
		String snbt = "{items:[{id:\"item1\"},{id:\"item2\"}]}";  
		Snbt.Nodo nodo = Snbt.leer(snbt);
		assertNotNull(nodo);
		assertTrue(nodo.esObjeto());
	}


}
