package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.snbt.Snbt;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para SNBT (Stringified NBT).
 * Verifica lectura/escritura de estructuras SNBT desde texto y archivo.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.snbt.Snbt"}, 
          nota = "Motor SNBT (texto NBT) que delega a NbtQuerz; convierte entre formato texto y binario.")
class PruebaSnbtQuerz {

    private Snbt motor;

    @BeforeEach
    void preparar() {
        MonitorDePID.idioma = new Espanol();
        motor = new Snbt();
    }

    @Test
    void motorEstaDisponible() {
        assertNotNull(motor);
        assertNotNull(motor.nombreMotor());
        assertTrue(motor.nombreMotor().contains("snbt"));
    }

    @Test
    void leerSnbtBasico() {
        String snbtTexto = "{clave:\"valor\"}";
        Snbt.Nodo nodo = motor.leer(snbtTexto);
        
        assertNotNull(nodo);
    }

    @Test
    void leerSnbtConMultiplesClaves() {
        String snbtTexto = "{clave1:\"valor1\",clave2:\"valor2\"}";
        Snbt.Nodo nodo = motor.leer(snbtTexto);
        
        assertNotNull(nodo);
    }

    @Test
    void escribirSnbtDesdeObjeto() {
        String snbtEntrada = "{test:\"datos\"}";
        Snbt.Nodo nodo = motor.leer(snbtEntrada);
        String snbtSalida = motor.escribir(nodo);
        
        assertNotNull(snbtSalida);
        assertTrue(snbtSalida.contains("test"));
    }

    @Test
    void roundTripSnbtTexto() {
        // Leer
        String snbtOriginal = "{clave1:\"valor1\",clave2:\"valor2\"}";
        Snbt.Nodo nodo1 = motor.leer(snbtOriginal);
        
        // Escribir
        String snbtEscrito = motor.escribir(nodo1);
        
        // Releer
        Snbt.Nodo nodo2 = motor.leer(snbtEscrito);
        assertNotNull(nodo2);
    }

    @Test
    void leerSnbtDeArchivo(@TempDir File tempDir) {
        // Crear archivo temporal
        File archivo = new File(tempDir, "prueba.snbt");
        String contenido = "{archivo:\"contenido\"}";
        
        try {
            java.nio.file.Files.write(archivo.toPath(), contenido.getBytes());
        } catch (Exception e) {
            fail("No se pudo crear archivo SNBT temporal");
        }
        
        // Leer
        Snbt.Nodo nodo = motor.leerArchivo(archivo);
        assertNotNull(nodo);
    }

    @Test
    void escribirSnbtEnArchivo(@TempDir File tempDir) {
        // Leer desde texto
        String snbtTexto = "{guardado:\"enArchivo\"}";
        Snbt.Nodo nodo = motor.leer(snbtTexto);
        
        // Escribir en archivo
        File archivo = new File(tempDir, "salida.snbt");
        motor.escribirArchivo(nodo, archivo);
        
        assertTrue(archivo.exists());
        assertTrue(archivo.length() > 0);
    }

    @Test
    void roundTripConArchivo(@TempDir File tempDir) {
        // Leer
        String snbtOriginal = "{redondo:\"viaje\"}";
        Snbt.Nodo nodo1 = motor.leer(snbtOriginal);
        
        // Guardar
        File archivo = new File(tempDir, "roundtrip.snbt");
        motor.escribirArchivo(nodo1, archivo);
        
        // Cargar
        Snbt.Nodo nodo2 = motor.leerArchivo(archivo);
        assertNotNull(nodo2);
        
        // Verificar
        String snbtFinal = motor.escribir(nodo2);
        assertTrue(snbtFinal.contains("redondo"));
    }

    @Test
    void leerSnbtVacio() {
        String snbtVacio = "{}";
        Snbt.Nodo nodo = motor.leer(snbtVacio);
        
        assertNotNull(nodo);
    }

    @Test
    void escribirSnbtVacio() {
        String snbtVacio = "{}";
        Snbt.Nodo nodo = motor.leer(snbtVacio);
        String salida = motor.escribir(nodo);
        
        assertNotNull(salida);
    }

    @Test
    void leerSnbtAnidado() {
        String snbtAnidado = "{padre:{hijo:\"valor\"}}";
        Snbt.Nodo nodo = motor.leer(snbtAnidado);
        
        assertNotNull(nodo);
    }
}
