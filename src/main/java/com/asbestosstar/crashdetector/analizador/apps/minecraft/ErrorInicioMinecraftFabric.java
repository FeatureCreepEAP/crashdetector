package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta un fallo fatal al invocar el punto de entrada de Minecraft desde Fabric. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalFabric" },
		nota = "Cubre fallos fatales de inicio de Minecraft informados por Fabric")
public class ErrorInicioMinecraftFabric extends ErrorFatalFabric {

	public ErrorInicioMinecraftFabric() {
		super(TipoError.INICIO_MINECRAFT, new String[] {
				"Failed to start Minecraft!", "Minecraftを開始するのに失敗しました!", "Minecraft 실행에 실패했습니다!",
				"Không khởi động được Minecraft!", "启动 Minecraft 失败！", "啟動 Minecraft 失敗！" },
				"ErrorInicioMinecraftFabric.md", "FabricMinecraftLaunchFailure.md");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorInicioMinecraftFabric();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorInicioMinecraftFabric();
	}

	@Override
	public String mensaje() {
		return activado() ? MonitorDePID.idioma.mensajeErrorInicioMinecraftFabric(detalleDelRegistro())
				+ enlaceAlRegistro() : "";
	}
}