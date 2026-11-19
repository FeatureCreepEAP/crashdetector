package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ini.Ini;
import com.asbestosstar.crashdetector.config.ini.IniApacheCommonsConfig;
import com.asbestosstar.crashdetector.idioma.Espanol;

/**
 * Pruebas unitarias para el motor INI basado en Apache Commons Configuration 2.
 * Verifica lectura, escritura, creación y navegación de estructuras INI.
 */
@PruebaDe(valor = {"com.asbestosstar.crashdetector.config.ini.IniApacheCommonsConfig"}, 
          nota = "Motor INI usando Apache Commons Configuration 2; soporta secciones y claves-valor.")
class PruebaIniApacheCommonsConfig {

    private IniApacheCommonsConfig motor;
    private String iniEjemplo;

    @BeforeEach
    void preparar() {
        MonitorDePID.idioma = new Espanol();
        motor = new IniApacheCommonsConfig();
        iniEjemplo = "[seccion1]\nkey1=valor1\nkey2=valor2\n[seccion2]\nkey3=valor3\n";
    }

    @Test
    void motorEstaDisponible() {
        assertNotNull(motor);
        assertEquals("apache-commons-configuration", motor.nombre());
    }

    @Test
    void leerIniBasico() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        assertNotNull(raiz);
        assertNotNull(raiz.interno);
    }

    @Test
    void crearIniVacio() {
        Ini.Nodo raiz = motor.crear();
        assertNotNull(raiz);
        
        List<String> secciones = motor.secciones(raiz);
        assertTrue(secciones.isEmpty());
    }

    @Test
    void obtenerSeccionesDelIni() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        List<String> secciones = motor.secciones(raiz);
        
        assertNotNull(secciones);
        assertTrue(secciones.size() >= 2);
        assertTrue(secciones.contains("seccion1"));
        assertTrue(secciones.contains("seccion2"));
    }

    @Test
    void obtenerSeccion() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        Ini.Nodo sec1 = motor.obtenerSeccion(raiz, "seccion1");
        
        assertNotNull(sec1);
        assertNotNull(sec1.interno);
    }

    @Test
    void obtenerClavesDeSeccion() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        Ini.Nodo sec1 = motor.obtenerSeccion(raiz, "seccion1");
        List<String> claves = motor.claves(sec1);
        
        assertNotNull(claves);
        assertTrue(claves.size() >= 2);
        assertTrue(claves.contains("key1"));
        assertTrue(claves.contains("key2"));
    }

    @Test
    void obtenerValorDesdeSeccion() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        Ini.Nodo sec1 = motor.obtenerSeccion(raiz, "seccion1");
        Ini.Nodo valor = motor.obtener(sec1, "key1");
        
        assertNotNull(valor);
        String cadena = motor.comoCadena(valor);
        assertEquals("valor1", cadena);
    }

    @Test
    void ponerValorEnSeccion() {
        Ini.Nodo raiz = motor.crear();
        Ini.Nodo sec = motor.obtenerSeccion(raiz, "seccionNueva");
        Ini.Nodo nodoValor = motor.obtener(sec, "clave");
        
        motor.poner(nodoValor, "valorNuevo");
        
        Ini.Nodo verificacion = motor.obtener(sec, "clave");
        String cadena = motor.comoCadena(verificacion);
        assertEquals("valorNuevo", cadena);
    }

    @Test
    void eliminarClave() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        Ini.Nodo sec1 = motor.obtenerSeccion(raiz, "seccion1");
        
        boolean eliminada = motor.eliminar(sec1, "key1");
        assertTrue(eliminada);
        
        List<String> claves = motor.claves(sec1);
        assertFalse(claves.contains("key1"));
    }

    @Test
    void escribirIni() {
        Ini.Nodo raiz = motor.leer(iniEjemplo);
        String salida = motor.escribir(raiz);
        
        assertNotNull(salida);
        assertTrue(salida.contains("seccion1"));
        assertTrue(salida.contains("key1"));
        assertTrue(salida.contains("valor1"));
    }

    @Test
    void roundTripLeerEscribir() {
        // Leer
        Ini.Nodo raiz1 = motor.leer(iniEjemplo);
        String escrito = motor.escribir(raiz1);
        
        // Releer
        Ini.Nodo raiz2 = motor.leer(escrito);
        List<String> seccionesOriginal = motor.secciones(raiz1);
        List<String> seccionesReleida = motor.secciones(raiz2);
        
        assertEquals(seccionesOriginal.size(), seccionesReleida.size());
        
        for (String seccion : seccionesOriginal) {
            Ini.Nodo sec1 = motor.obtenerSeccion(raiz1, seccion);
            Ini.Nodo sec2 = motor.obtenerSeccion(raiz2, seccion);
            
            List<String> clavesOrig = motor.claves(sec1);
            List<String> clavesRel = motor.claves(sec2);
            
            assertEquals(clavesOrig.size(), clavesRel.size());
        }
    }

    @Test
    void obtenerSeccionNoExistente() {
        Ini.Nodo raiz = motor.crear();
        Ini.Nodo sec = motor.obtenerSeccion(raiz, "nuevaSeccion");
        
        assertNotNull(sec);
        List<String> secciones = motor.secciones(raiz);
        assertTrue(secciones.contains("nuevaSeccion"));
    }

}
