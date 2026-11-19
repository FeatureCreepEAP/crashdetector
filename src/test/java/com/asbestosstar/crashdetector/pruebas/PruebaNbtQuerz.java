package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.config.nbt.NbtQuerz;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el motor NBT basado en Querz NBT.
 * Verifica lectura/escritura de estructuras NBT binarias, SNBT, y compresión GZIP.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.nbt.NbtQuerz"}, 
          nota = "Motor NBT usando librería querz-nbt; soporta binario, SNBT y compresión GZIP.")
class PruebaNbtQuerz {

    private NbtQuerz motor;

    @BeforeEach
    void preparar() {
        MonitorDePID.idioma = new Espanol();
        motor = new NbtQuerz();
    }

    @Test
    void motorEstaDisponible() {
        assertNotNull(motor);
        assertEquals("querz-nbt", motor.nombre());
    }

    @Test
    void crearObjeto() {
        Nbt.Nodo nodo = motor.crearObjeto();
        
        assertNotNull(nodo);
        assertTrue(motor.esObjeto(nodo));
    }

    @Test
    void crearLista() {
        Nbt.Nodo nodo = motor.crearLista();
        
        assertNotNull(nodo);
        assertTrue(motor.esLista(nodo));
    }

    @Test
    void obtenerClavesDesdeCom() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "clave1");
        motor.poner(nodo1, "valor1");
        
        List<String> claves = motor.claves(raiz);
        assertNotNull(claves);
        assertTrue(claves.contains("clave1"));
    }

    @Test
    void obtenerValor() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "clave1");
        motor.poner(nodo1, "miValor");
        
        Nbt.Nodo recuperado = motor.obtener(raiz, "clave1");
        assertNotNull(recuperado);
    }

    @Test
    void escribirBytesNBT() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "prueba");
        motor.poner(nodo1, "datos");
        
        byte[] bytes = motor.escribirBytes(raiz);
        assertNotNull(bytes);
        assertTrue(bytes.length > 0);
    }

    @Test
    void leerBytesNBT() {
        // Crear y escribir
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "clave");
        motor.poner(nodo1, "valor");
        byte[] bytes = motor.escribirBytes(raiz, false);
        
        // Leer
        Nbt.Nodo releido = motor.leer(bytes);
        assertNotNull(releido);
        assertTrue(motor.esObjeto(releido));
    }

    @Test
    void escribirBytesComprimidoGzip() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "test");
        motor.poner(nodo1, "comprimido");
        
        byte[] bytesComprimidos = motor.escribirBytes(raiz, true);
        assertNotNull(bytesComprimidos);
        assertTrue(bytesComprimidos.length > 0);
    }

    @Test
    void leerBytesComprimidoGzip() {
        // Crear, escribir comprimido
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "data");
        motor.poner(nodo1, "comprimido");
        byte[] bytesComprimidos = motor.escribirBytes(raiz, true);
        
        // Leer descomprimiendo
        Nbt.Nodo releido = motor.leer(bytesComprimidos, true);
        assertNotNull(releido);
    }

    @Test
    void leerSnbtTexto() {
        String snbt = "{clave:\"valor\"}";
        Nbt.Nodo nodo = motor.leerSnbt(snbt);
        
        assertNotNull(nodo);
        assertTrue(motor.esObjeto(nodo));
    }

    @Test
    void escribirSnbtTexto() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "test");
        motor.poner(nodo1, "snbt");
        
        String snbt = motor.escribirSnbt(raiz);
        assertNotNull(snbt);
        assertTrue(snbt.contains("test"));
    }

    @Test
    void roundTripSnbt() {
        // Escribir SNBT
        Nbt.Nodo raiz1 = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz1, "clave1");
        motor.poner(nodo1, "valor1");
        String snbt = motor.escribirSnbt(raiz1);
        
        // Leer SNBT
        Nbt.Nodo raiz2 = motor.leerSnbt(snbt);
        List<String> claves = motor.claves(raiz2);
        assertTrue(claves.contains("clave1"));
    }

    @Test
    void roundTripBinario() {
        // Escribir
        Nbt.Nodo raiz1 = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz1, "clave1");
        motor.poner(nodo1, "valor1");
        byte[] bytes = motor.escribirBytes(raiz1, false);
        
        // Leer
        Nbt.Nodo raiz2 = motor.leer(bytes);
        List<String> claves = motor.claves(raiz2);
        assertTrue(claves.contains("clave1"));
    }

    @Test
    void contieneClave() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "miClave");
        motor.poner(nodo1, "miValor");
        
        assertTrue(motor.contiene(raiz, "miClave"));
        assertFalse(motor.contiene(raiz, "noExiste"));
    }

    @Test
    void eliminarClave() {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "paraEliminar");
        motor.poner(nodo1, "valor");
        
        boolean eliminada = motor.eliminar(raiz, "paraEliminar");
        assertTrue(eliminada);
        assertFalse(motor.contiene(raiz, "paraEliminar"));
    }

    @Test
    void escribirArchivoNBT(@TempDir File tempDir) {
        Nbt.Nodo raiz = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz, "contenido");
        motor.poner(nodo1, "almacenado");
        
        File archivo = new File(tempDir, "prueba.nbt");
        motor.escribirArchivo(raiz, archivo);
        
        assertTrue(archivo.exists());
        assertTrue(archivo.length() > 0);
    }

    @Test
    void leerArchivoNBT(@TempDir File tempDir) {
        // Crear y guardar
        Nbt.Nodo raiz1 = motor.crearObjeto();
        Nbt.Nodo nodo1 = motor.obtener(raiz1, "archivo");
        motor.poner(nodo1, "datos");
        
        File archivo = new File(tempDir, "lectura.nbt");
        motor.escribirArchivo(raiz1, archivo);
        
        // Leer
        Nbt.Nodo raiz2 = motor.leerArchivo(archivo);
        assertNotNull(raiz2);
        List<String> claves = motor.claves(raiz2);
        assertTrue(claves.contains("archivo"));
    }
}
