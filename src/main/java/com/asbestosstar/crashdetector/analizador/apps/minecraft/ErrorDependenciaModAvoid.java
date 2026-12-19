package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta fallos fatales de Avoid al descargar dependencias Maven de un mod.
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaModAvoid" },
		nota = "Cubre fallos fatales de descarga de dependencias Maven en Avoid")
public class ErrorDependenciaModAvoid extends ErrorBaseAvoid {

	private static final String FIRMA_ERROR = "AvoidLib failed to download maven dependencies";

	@Override
	protected String[] firmasError() {
		return new String[] { FIRMA_ERROR };
	}

	@Override
	protected boolean lineaContieneError(String linea) {
		return linea.contains(FIRMA_ERROR);
	}

	@Override
	protected String archivoDocumento() {
		return "minecraft/ErrorDependenciaModAvoid.md";
	}

	@Override
	protected String archivoDocumentoIngles() {
		return "minecraft/AvoidModDependencyError.md";
	}

	@Override
	public ErrorDependenciaModAvoid nueva() {
		return new ErrorDependenciaModAvoid();
	}

	@Override
	public String id() {
		return "error_dependencia_mod_avoid";
	}
}