package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta cuando SnapLoader no puede cargar una clase de mod o resolver sus dependencias. */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaMeddleSnapLoader" },
		nota = "Cubre fallos de carga de mods de SnapLoader y extraccion de los elementos afectados")
public class ErrorCargaModSnapLoader extends ErrorBaseMeddle {

	public ErrorCargaModSnapLoader() {
		super("[SnapLoader]");
	}

	@Override
	public ErrorCargaModSnapLoader nueva() {
		return new ErrorCargaModSnapLoader();
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeErrorCargaModSnapLoader() + detalleYEnlace();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCargaModSnapLoader();
	}

	@Override
	public String id() {
		return "error_carga_mod_snaploader";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaModSnapLoader.md")
				.doc("en", "minecraft/SnapLoaderModLoadingError.md").build();
	}
}