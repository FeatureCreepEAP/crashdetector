package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta dependencias obligatorias ausentes en Forge 1.12. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorDependenciasFaltantesMCForge112 extends VerificacionFatalMCForge {

	public ErrorDependenciasFaltantesMCForge112() {
		super("net.minecraftforge.fml.common.MissingModsException", "Missing Mods:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorDependenciasFaltantesMCForge112();
	}

	@Override
	public String id() {
		return "error_dependencias_faltantes_forge_112";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorDependenciasFaltantesMCForge112.md")
				.doc("en", "minecraft/Forge112MissingModDependencies.md").build();
	}
}