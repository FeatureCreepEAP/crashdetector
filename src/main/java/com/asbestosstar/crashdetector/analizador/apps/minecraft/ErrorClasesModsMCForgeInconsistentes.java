package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta clases e IDs de mods inconsistentes con los declarados en mods.toml. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorClasesModsMCForgeInconsistentes extends VerificacionFatalMCForge {

	public ErrorClasesModsMCForgeInconsistentes() {
		super("The following classes are missing, but are reported in the mods.toml:",
				"The following mods are missing, but have classes in the jar:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorClasesModsMCForgeInconsistentes();
	}

	@Override
	public String id() {
		return "error_clases_mods_forge_inconsistentes";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorClasesModsMCForgeInconsistentes.md")
				.doc("en", "minecraft/ForgeModClassMetadataMismatch.md").build();
	}
}