package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta el informe explícito de Forge moderno sobre un mod de sistema no encontrado. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorCargaFatalMCForgeModerno extends VerificacionFatalMCForge {

	public ErrorCargaFatalMCForgeModerno() {
		super("Failed to find system mod:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCargaFatalMCForgeModerno();
	}

	@Override
	public String id() {
		return "error_carga_fatal_forge_moderno";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaFatalMCForgeModerno.md")
				.doc("en", "minecraft/ModernForgeFatalModLoadingError.md").build();
	}
}