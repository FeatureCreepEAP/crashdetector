package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.asbestosstar.crashdetector.EnlanceMD;
import com.asbestosstar.crashdetector.MonitorDePID;

/** Comprueba la extracción y el resultado determinista de documentos Markdown. */
class PruebaEnlanceMD {

	private static final String PROPIEDAD_SIN_RED = "crashdetector.markdown.sin_red";
	private File carpetaAnterior;
	private int cantidadConsolasAnterior;

	@TempDir
	Path carpetaTemporal;

	@BeforeEach
	void prepararCarpetaTemporal() {
		carpetaAnterior = EnlanceMD.carpeta;
		cantidadConsolasAnterior = MonitorDePID.consolas.size();
		EnlanceMD.carpeta = carpetaTemporal.toFile();
	}

	@AfterEach
	void limpiarModoSinRed() {
		System.clearProperty(PROPIEDAD_SIN_RED);
		EnlanceMD.carpeta = carpetaAnterior;
		while (MonitorDePID.consolas.size() > cantidadConsolasAnterior) {
			MonitorDePID.consolas.remove(MonitorDePID.consolas.size() - 1);
		}
	}

	@Test
	void procesaMuchosEnlacesYEliminaDuplicadosSinRed() {
		System.setProperty(PROPIEDAD_SIN_RED, "true");
		String markdown = "# Informe\n"
				+ "[latest.log (head)](https://mclo.gs/Q7m4ZpN2)\n"
				+ "[latest.log (tail)](https://mclo.gs/V8k2LmR5)\n"
				+ "[latest.log (head)](https://mclo.gs/Q7m4ZpN2)\n"
				+ "[crash-2026-10-16_12.00.00-client.txt](https://mclo.gs/X3p9AaT6)\n";

		EnlanceMD.ResultadoMarkdown resultado = EnlanceMD.guardarConResultado(markdown);

		assertEquals(3, resultado.obtenerEnlacesExtraidos());
		assertEquals(3, resultado.obtenerEnlacesCompatibles());
		assertEquals(2, resultado.obtenerGrupos());
		assertEquals(0, resultado.obtenerGruposExitosos());
		assertEquals(2, resultado.obtenerGruposFallidos());
	}

	@Test
	void descartaMarkdownVacioMalformadoYEsquemasNoCompatibles() {
		EnlanceMD.ResultadoMarkdown vacio = EnlanceMD.guardarConResultado("");
		assertEquals(0, vacio.obtenerEnlacesExtraidos());
		assertEquals(0, vacio.obtenerGrupos());

		String markdown = "[incompleto](https://example.invalid/log\n"
				+ "[local](file:///tmp/latest.log)\n";
		EnlanceMD.ResultadoMarkdown invalido = EnlanceMD.guardarConResultado(markdown);

		assertEquals(2, invalido.obtenerEnlacesExtraidos());
		assertEquals(0, invalido.obtenerEnlacesCompatibles());
		assertEquals(0, invalido.obtenerGrupos());
	}

	@Test
	void ignoraStdoutEnEnlaceMarkdown() {
		EnlanceMD.ResultadoMarkdown resultado = EnlanceMD
				.guardarConResultado("[std-out](https://example.invalid/stdout-logs.txt)");

		assertEquals(1, resultado.obtenerEnlacesExtraidos());
		assertEquals(0, resultado.obtenerEnlacesCompatibles());
		assertEquals(0, resultado.obtenerGrupos());
		assertEquals(0, resultado.obtenerGruposExitosos());
		assertEquals(0, MonitorDePID.consolas.size() - cantidadConsolasAnterior);
	}
}
