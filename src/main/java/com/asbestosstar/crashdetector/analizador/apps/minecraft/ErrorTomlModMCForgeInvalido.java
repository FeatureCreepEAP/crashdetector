package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta archivos mods.toml que Forge no puede analizar y que bloquean la carga. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorTomlModMCForgeInvalido extends VerificacionFatalMCForge {

	public ErrorTomlModMCForgeInvalido() {
		super("contains a corrupt or misconfigured toml", "contains broken toml, likely due to a typo");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorTomlModMCForgeInvalido();
	}

	@Override
	public String id() {
		return "error_toml_mod_forge_invalido";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorTomlModMCForgeInvalido.md")
				.doc("en", "minecraft/ForgeInvalidModToml.md").build();
	}
}