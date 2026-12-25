package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta una excepción no controlada de Minecraft notificada por Fabric. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalFabric" },
		nota = "Cubre errores de ejecución de Minecraft notificados por Fabric")
public class ErrorCrashMinecraftFabric extends ErrorFatalFabric {

	public ErrorCrashMinecraftFabric() {
		super(TipoError.CRASH_MINECRAFT, new String[] {
				"Minecraft has crashed!", "Minecraftがクラッシュしました!", "Minecraft가 충돌했습니다!", "Minecraft đã bị sập!",
				"Minecraft 崩溃！" }, "ErrorCrashMinecraftFabric.md", "FabricMinecraftCrashError.md");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCrashMinecraftFabric();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCrashMinecraftFabric();
	}

	@Override
	public String mensaje() {
		return activado() ? MonitorDePID.idioma.mensajeErrorCrashMinecraftFabric(detalleDelRegistro())
				+ enlaceAlRegistro() : "";
	}
}