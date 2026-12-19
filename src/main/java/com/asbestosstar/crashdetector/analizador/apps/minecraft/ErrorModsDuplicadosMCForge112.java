package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta IDs de mods duplicados en Forge 1.12. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorModsDuplicadosMCForge112 extends VerificacionFatalMCForge {

	public ErrorModsDuplicadosMCForge112() {
		super("net.minecraftforge.fml.common.DuplicateModsFoundException", "Duplicate Mods:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorModsDuplicadosMCForge112();
	}

	@Override
	public String id() {
		return "error_mods_duplicados_forge_112";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorModsDuplicadosMCForge112.md")
				.doc("en", "minecraft/Forge112DuplicateMods.md").build();
	}
}