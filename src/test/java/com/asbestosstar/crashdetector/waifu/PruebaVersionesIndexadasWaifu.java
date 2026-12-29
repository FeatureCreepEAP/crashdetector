package com.asbestosstar.crashdetector.waifu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

class PruebaVersionesIndexadasWaifu {
	@Test
	void distingueElEstadoPorVersionYCargador() throws IOException {
		List<VersionIndexadaWaifu> versiones = VersionIndexadaWaifu.leer("["
				+ "{\"loader\":\"Forge\",\"gameVersion\":\"1.21.1\",\"activelyIndexed\":false},"
				+ "{\"loader\":\"Fabric\",\"gameVersion\":\"1.21.1\",\"activelyIndexed\":true},"
				+ "{\"loader\":\"Forge\",\"gameVersion\":\"1.20.1\",\"activelyIndexed\":\"false\"}]");
		assertEquals(2, versiones.size());
		assertEquals("Forge", versiones.get(0).cargador);
		assertEquals("1.21.1", versiones.get(0).version);
		assertFalse(versiones.get(0).activa);
		assertEquals("Fabric", versiones.get(1).cargador);
		assertTrue(versiones.get(1).activa);
	}

	@Test
	void rechazaCatalogosSinParesValidos() {
		assertThrows(IOException.class, () -> VersionIndexadaWaifu.leer("{}"));
		assertThrows(IOException.class, () -> VersionIndexadaWaifu.leer("[]"));
	}
}
