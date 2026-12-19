package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta mods cuyo requisito de característica de Forge no se cumple. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorLimiteCaracteristicaMCForge extends VerificacionFatalMCForge {

	public ErrorLimiteCaracteristicaMCForge() {
		super("Failed to validate feature bounds for mods:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorLimiteCaracteristicaMCForge();
	}

	@Override
	public String id() {
		return "error_limite_caracteristica_forge";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorLimiteCaracteristicaMCForge.md")
				.doc("en", "minecraft/ForgeFeatureBoundFailure.md").build();
	}
}