package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta versiones de proveedor FML ausentes o incompatibles con un mod. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorVersionProveedorLenguajeMCForge extends VerificacionFatalMCForge {

	public ErrorVersionProveedorLenguajeMCForge() {
		super("Missing language", "Found unversioned language provider",
				"Failed to find implementation version for language provider");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorVersionProveedorLenguajeMCForge();
	}

	@Override
	public String id() {
		return "error_version_proveedor_lenguaje_forge";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorVersionProveedorLenguajeMCForge.md")
				.doc("en", "minecraft/ForgeLanguageProviderVersionFailure.md").build();
	}
}