package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta fallos al leer, validar o verificar el manifiesto de un mod Avoid.
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaModAvoid" },
		nota = "Cubre lectura, esquema y verificación de manifiestos Avoid")
public class ErrorManifiestoModAvoid extends ErrorBaseAvoid {

	private static final String[] FIRMAS_ERROR = {
		"Failed to read Avoid mod manifest",
		"Invalid Avoid mod manifest __schema",
		"Failed to verify Avoid mod signatures",
		"Failed to read mod .jar avoid-manifest"
	};

	@Override
	protected String[] firmasError() {
		return FIRMAS_ERROR;
	}

	@Override
	protected boolean lineaContieneError(String linea) {
		for (String firma : FIRMAS_ERROR) {
			if (linea.contains(firma)) {
				return true;
			}
		}
		return false;
	}

	@Override
	protected String archivoDocumento() {
		return "minecraft/ErrorManifiestoModAvoid.md";
	}

	@Override
	protected String archivoDocumentoIngles() {
		return "minecraft/AvoidModManifestError.md";
	}

	@Override
	public ErrorManifiestoModAvoid nueva() {
		return new ErrorManifiestoModAvoid();
	}

	@Override
	public String id() {
		return "error_manifiesto_mod_avoid";
	}
}