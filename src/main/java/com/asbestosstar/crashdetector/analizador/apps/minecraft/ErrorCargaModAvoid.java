package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta fallos fatales de Avoid al iniciar o cargar clases de un mod.
 * Los errores de manifiesto y descarga de dependencias tienen verificaciones
 * separadas para distinguir sus causas y recomendaciones.
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaModAvoid" },
		nota = "Cubre fallos de inicio/carga de Avoid y falsos positivos")
public class ErrorCargaModAvoid extends ErrorBaseAvoid {

	private static final String ERROR_CARGA_CLASE = "Failed to load class";

	private static final String[] FIRMAS_ERROR_CARGA = {
		"Failed to enable Avoid mod",
		"Failed to set Avoid mod metadata",
		"Failed to iterate through classes of a directory mod",
		"Failed to construct block",
		"Main class of mod must extend AvoidMod",
		ERROR_CARGA_CLASE
	};

	@Override
	protected String[] firmasError() {
		return FIRMAS_ERROR_CARGA;
	}

	@Override
	protected boolean lineaContieneError(String linea) {
		String minuscula = linea.toLowerCase(java.util.Locale.ROOT);
		for (String firma : FIRMAS_ERROR_CARGA) {
			if (!linea.contains(firma)) {
				continue;
			}

			if (firma.equals(ERROR_CARGA_CLASE)) {
				return minuscula.contains("avoid")
						&& (minuscula.contains("error") || minuscula.contains("fatal"));
			}

			if (firma.equals("Failed to iterate through classes of a directory mod")
					|| firma.equals("Failed to construct block")) {
				return minuscula.contains("avoid");
			}

			return true;
		}
		return false;
	}

	@Override
	protected String archivoDocumento() {
		return "minecraft/ErrorCargaModAvoid.md";
	}

	@Override
	protected String archivoDocumentoIngles() {
		return "minecraft/AvoidModLoadingError.md";
	}

	@Override
	public ErrorCargaModAvoid nueva() {
		return new ErrorCargaModAvoid();
	}

	@Override
	public String id() {
		return "error_carga_mod_avoid";
	}
}