package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta cuando Forge 1.12 rechaza un mod por la versión de Minecraft. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorVersionMinecraftMCForge112 extends VerificacionFatalMCForge {

	public ErrorVersionMinecraftMCForge112() {
		super("net.minecraftforge.fml.common.WrongMinecraftVersionException", "Wrong Minecraft Versions!");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorVersionMinecraftMCForge112();
	}

	@Override
	public String id() {
		return "error_version_minecraft_forge_112";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorVersionMinecraftMCForge112.md")
				.doc("en", "minecraft/Forge112MinecraftVersionMismatch.md").build();
	}
}