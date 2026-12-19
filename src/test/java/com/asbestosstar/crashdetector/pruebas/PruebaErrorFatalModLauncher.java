package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.analizador.Analizador;

/** Verifica que los fallos genéricos de arranque de ModLauncher no tengan un detector dedicado. */
class PruebaErrorFatalModLauncher {

	@Test
	void noRegistraUnDiagnosticoGenericoBasadoEnElLanzador() {
		assertFalse(Analizador.verificaciones.stream()
				.anyMatch(verificacion -> verificacion.getClass().getSimpleName().equals("ErrorFatalModLauncher")));
	}
}