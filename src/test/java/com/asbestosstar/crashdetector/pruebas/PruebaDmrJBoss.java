package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.dmr.DmrJBoss;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el motor DMR basado en JBoss DMR.
 * Verifica lectura/escritura de estructuras DMR, JSON y binarias.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.dmr.DmrJBoss"}, 
          nota = "Motor DMR usando JBoss DMR; soporta DMR, JSON y formato binario.")
class PruebaDmrJBoss {

    private DmrJBoss motor;

    @BeforeEach
    void preparar() {
        MonitorDePID.idioma = new Espanol();
        motor = new DmrJBoss();
    }

    @Test
    void motorEstaDisponible() {
        assertNotNull(motor);
        assertEquals("jboss-dmr", motor.nombre());
    }

    @Test
    void leerTextoJson() {
        String json = "{\"clave\":\"valor\"}";
        Json.Nodo nodo = motor.leer(json);
        
        assertNotNull(nodo);
        assertNotNull(nodo.interno);
    }

    @Test
    void leerJsonExplicito() {
        String json = "{\"clave1\":\"valor1\",\"clave2\":\"valor2\"}";
        Json.Nodo nodo = motor.leerJson(json);
        
        assertNotNull(nodo);
        assertNotNull(nodo.interno);
    }

    @Test
    void crearObjeto() {
        Json.Nodo nodo = motor.crearObjeto();
        
        assertNotNull(nodo);
        assertNotNull(nodo.interno);
    }

    @Test
    void escribirJson() {
        Json.Nodo nodo = motor.leer("{\"prueba\":\"datos\"}");
        String json = motor.escribir(nodo);
        
        assertNotNull(json);
        assertTrue(json.length() > 0);
    }

    @Test
    void escribirJsonExplicito() {
        Json.Nodo nodo = motor.leer("{\"test\":\"resultado\"}");
        String json = motor.escribirJson(nodo);
        
        assertNotNull(json);
        assertTrue(json.contains("test"));
    }

    @Test
    void roundTripJson() {
        // Leer
        String jsonOriginal = "{\"clave1\":\"valor1\"}";
        Json.Nodo nodo1 = motor.leer(jsonOriginal);
        
        // Escribir
        String jsonEscrito = motor.escribir(nodo1);
        
        // Releer
        Json.Nodo nodo2 = motor.leer(jsonEscrito);
        assertNotNull(nodo2);
    }

    @Test
    void escribirBytes() {
        Json.Nodo nodo = motor.leer("{\"binario\":\"datos\"}");
        byte[] bytes = motor.escribirBytes(nodo);
        
        assertNotNull(bytes);
        assertTrue(bytes.length > 0);
    }

    @Test
    void leerBytes() {
        // Crear y escribir
        Json.Nodo nodo1 = motor.leer("{\"test\":\"binario\"}");
        byte[] bytes = motor.escribirBytes(nodo1);
        
        // Leer
        Json.Nodo nodo2 = motor.leerBytes(bytes);
        assertNotNull(nodo2);
    }

    @Test
    void roundTripBinario() {
        // Crear y escribir
        Json.Nodo nodo1 = motor.leer("{\"redondo\":\"binario\"}");
        byte[] bytes = motor.escribirBytes(nodo1);
        
        // Leer
        Json.Nodo nodo2 = motor.leerBytes(bytes);
        
        // Escribir nuevamente
        String jsonFinal = motor.escribir(nodo2);
        assertNotNull(jsonFinal);
    }

    @Test
    void obtenerValor() {
        Json.Nodo raiz = motor.leer("{\"clave\":\"valor\"}");
        Json.Nodo clave = motor.obtener(raiz, "clave");
        
        assertNotNull(clave);
    }

    @Test
    void ponerValor() {
        Json.Nodo raiz = motor.crearObjeto();
        Json.Nodo nodo = motor.obtener(raiz, "nuevaClave");
        motor.poner(nodo, "nuevoValor");
        
        String json = motor.escribir(raiz);
        assertTrue(json.contains("nuevaClave"));
    }

    @Test
    void leerJsonConEstructuraCompleja() {
        String json = "{\"nivel1\":{\"nivel2\":\"valor\"}}";
        Json.Nodo nodo = motor.leerJson(json);
        
        assertNotNull(nodo);
    }

    @Test
    void leerJsonConArray() {
        String json = "{\"array\":[1,2,3]}";
        Json.Nodo nodo = motor.leerJson(json);
        
        assertNotNull(nodo);
    }


}
