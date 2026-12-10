package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.detectorlanzer.DetectorMinecraftServer;

class PruebaDetectorLanzer {

	@Test
	void cargarClaseDevuelveFalsoSiFaltaUnaDependencia() {
		ClassLoader cargador = new ClassLoader(null) {
			@Override
			protected Class<?> loadClass(String nombre, boolean resolver) {
				throw new NoClassDefFoundError("Dependencia ausente");
			}
		};

		assertFalse(new DetectorMinecraftServer().cargarClase("clase.inexistente", cargador));
	}
}