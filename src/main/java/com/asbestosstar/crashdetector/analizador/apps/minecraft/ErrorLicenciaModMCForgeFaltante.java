package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta mods sin la licencia obligatoria que Forge valida al iniciar. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorLicenciaModMCForgeFaltante extends VerificacionFatalMCForge {

	public ErrorLicenciaModMCForgeFaltante() {
		super("missing license", "fml.modloading.missinglicense");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorLicenciaModMCForgeFaltante();
	}

	@Override
	public String id() {
		return "error_licencia_mod_forge_faltante";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorLicenciaModMCForgeFaltante.md")
				.doc("en", "minecraft/ForgeModMissingLicense.md").build();
	}
}