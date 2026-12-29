package com.asbestosstar.crashdetector.gui.tipos.configmods;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.config.dmr.Dmr;
import com.asbestosstar.crashdetector.config.hocon.Hocon;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.nbt.Nbt;
import com.asbestosstar.crashdetector.config.toml.Toml;
import com.asbestosstar.crashdetector.config.yaml.Yaml;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUI.TipoValor;

class PruebaConfigsModsListas {
	@Test
	void conservaElOrdenAlEditarArreglosMixtosJsonYDmr() {
		Json.Nodo json = Json.leer("{\"lista\":[\"primero\",{\"activo\":true},\"último\"]}");
		Json.Nodo dmr = Dmr.leerJson("{\"lista\":[\"primero\",{\"activo\":true},\"último\"]}");
		cambiar(json.obtener("lista"));
		cambiar(dmr.obtener("lista"));
		comprobarJson(Json.leer(Json.escribir(json)).obtener("lista"));
		comprobarJson(Dmr.leer(Dmr.escribir(dmr)).obtener("lista"));
	}

	private void comprobarJson(Json.Nodo lista) {
		assertEquals(3, lista.tamano());
		assertEquals("primero", lista.en(0).comoCadena());
		assertEquals("último", lista.en(1).comoCadena());
		assertEquals("añadido", lista.en(2).comoCadena());
	}

	@Test
	void guardaLosCambiosEnLasListasDeYamlTomlYHocon() {
		Yaml.Nodo yaml = Yaml.leer("lista: [primero, medio, último]");
		Toml.Nodo toml = Toml.leer("lista = [\"primero\", \"medio\", \"último\"]");
		Hocon.Nodo hocon = Hocon.leer("lista = [primero, medio, último]");
		cambiar(yaml.obtener("lista"));
		cambiar(toml.obtener("lista"));
		cambiar(hocon.obtener("lista"));
		Yaml.Nodo listaYaml = Yaml.leer(Yaml.escribir(yaml)).obtener("lista");
		Toml.Nodo listaToml = Toml.leer(Toml.escribir(toml)).obtener("lista");
		Hocon.Nodo listaHocon = Hocon.leer(Hocon.escribir(hocon)).obtener("lista");
		assertEquals(3, listaYaml.tamano());
		assertEquals(3, listaToml.tamano());
		assertEquals(3, listaHocon.cantidadDeElementos());
		assertEquals("último", listaYaml.en(1).comoCadena());
		assertEquals("último", listaToml.en(1).comoCadena());
		assertEquals("último", listaHocon.en(1).comoCadena());
		assertEquals("añadido", listaYaml.en(2).comoCadena());
		assertEquals("añadido", listaToml.en(2).comoCadena());
		assertEquals("añadido", listaHocon.en(2).comoCadena());
	}

	@Test
	void conservaElTipoDeLaListaNbtYValidaElRango() {
		Nbt.Nodo raiz = Nbt.leerSnbt("{lista:[1b,2b,3b]}");
		Nbt.Nodo lista = raiz.obtener("lista");
		ConfigsModsGUI.cambiarElementoDeLista(lista, 1, null);
		Object nuevo = ConfigsModsGUI.convertirElementoNuevo(TipoValor.ENTERO, Byte.class, " 127 ");
		ConfigsModsGUI.cambiarElementoDeLista(lista, -1, nuevo);
		Nbt.Nodo guardada = Nbt.leerAuto(Nbt.escribirBytes(raiz)).obtener("lista");
		assertEquals(3, guardada.tamano());
		assertEquals((byte) 3, guardada.en(1).valorOriginal());
		assertEquals((byte) 127, guardada.en(2).valorOriginal());
		assertThrows(IllegalArgumentException.class,
				() -> ConfigsModsGUI.convertirElementoNuevo(TipoValor.ENTERO, Byte.class, "128"));
	}

	@Test
	void permiteVaciarYVolverALlenarUnaLista() {
		Json.Nodo lista = Json.leer("[false]");
		ConfigsModsGUI.cambiarElementoDeLista(lista, 0, null);
		assertEquals(0, lista.tamano());
		ConfigsModsGUI.cambiarElementoDeLista(lista, -1, true);
		assertEquals(1, lista.tamano());
		assertEquals("true", lista.en(0).comoCadena());
	}

	@Test
	void creaSubnodosJsonYDmrSinSobrescribirClaves() {
		Json.Nodo json = Json.leer("{}");
		Json.Nodo dmr = Dmr.leerJson("{}");
		for (Json.Nodo raiz : new Json.Nodo[] { json, dmr }) {
			ConfigsModsGUI.insertarSubnodo(raiz, "mundo", false);
			ConfigsModsGUI.insertarSubnodo(raiz.obtener("mundo"), "reglas", true);
			assertThrows(IllegalArgumentException.class,
					() -> ConfigsModsGUI.insertarSubnodo(raiz, "mundo", true));
			assertThrows(IllegalArgumentException.class,
					() -> ConfigsModsGUI.insertarSubnodo(raiz, " ", false));
		}
		assertEquals(true, Json.leer(Json.escribir(json)).obtener("mundo").obtener("reglas").esArreglo());
		assertEquals(true, Dmr.leer(Dmr.escribir(dmr)).obtener("mundo").obtener("reglas").esArreglo());
	}

	@Test
	void guardaSubnodosYamlTomlHoconYNbt() {
		Yaml.Nodo yaml = Yaml.leer("{}");
		Toml.Nodo toml = Toml.leer("");
		Hocon.Nodo hocon = Hocon.leer("{}");
		Nbt.Nodo nbt = Nbt.leerSnbt("{}");
		for (Object raiz : new Object[] { yaml, toml, hocon, nbt }) {
			org.junit.jupiter.api.Assertions.assertTrue(ConfigsModsGUI.claveDisponible(raiz, "mundo"), raiz.getClass().getName());
			ConfigsModsGUI.insertarSubnodo(raiz, "mundo", false);
			ConfigsModsGUI.insertarSubnodo(raiz, "reglas", true);
		}
		assertEquals(true, Yaml.leer(Yaml.escribir(yaml)).obtener("mundo").esObjeto());
		assertEquals(0, Yaml.leer(Yaml.escribir(yaml)).obtener("reglas").tamano());
		assertEquals(true, Toml.leer(Toml.escribir(toml)).obtener("mundo").esObjeto());
		assertEquals(0, Toml.leer(Toml.escribir(toml)).obtener("reglas").tamano());
		assertEquals(true, Hocon.leer(Hocon.escribir(hocon)).obtener("mundo").valorOriginal() instanceof java.util.Map);
		assertEquals(0, Hocon.leer(Hocon.escribir(hocon)).obtener("reglas").cantidadDeElementos());
		assertEquals(true, Nbt.leerAuto(Nbt.escribirBytes(nbt)).obtener("mundo").esObjeto());
		assertEquals(0, Nbt.leerAuto(Nbt.escribirBytes(nbt)).obtener("reglas").tamano());
	}

	private void cambiar(Object lista) {
		ConfigsModsGUI.cambiarElementoDeLista(lista, 1, null);
		ConfigsModsGUI.cambiarElementoDeLista(lista, -1, "añadido");
	}
}
