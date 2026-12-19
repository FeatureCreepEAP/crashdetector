package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta el mensaje explícito de Forge 1.12 sobre una excepción personalizada de un mod. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorCargaFatalMCForge112 extends VerificacionFatalMCForge {

	public ErrorCargaFatalMCForge112() {
		super("A custom exception was thrown by a mod, the game will now halt");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCargaFatalMCForge112();
	}

	@Override
	public String id() {
		return "error_carga_fatal_forge_112";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaFatalMCForge112.md")
				.doc("en", "minecraft/Forge112FatalModLoadingError.md").build();
	}
}