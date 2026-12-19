package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta cuando Meddle no puede cargar una clase de mod o resolver sus dependencias. */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaMeddleSnapLoader" },
		nota = "Cubre fallos de carga de mods de Meddle y extraccion de los elementos afectados")
public class ErrorCargaModMeddle extends ErrorBaseMeddle {

	public ErrorCargaModMeddle() {
		super("[Meddle]");
	}

	@Override
	public ErrorCargaModMeddle nueva() {
		return new ErrorCargaModMeddle();
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeErrorCargaModMeddle() + detalleYEnlace();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCargaModMeddle();
	}

	@Override
	public String id() {
		return "error_carga_mod_meddle";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaModMeddle.md")
				.doc("en", "minecraft/MeddleModLoadingError.md").build();
	}
}