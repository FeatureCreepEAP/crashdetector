package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta un fallo fatal durante la inicialización temprana de un mod Fabric. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalFabric" },
		nota = "Cubre el fallo fatal de inicialización de mods Fabric")
public class ErrorInicializacionModFabric extends ErrorFatalFabric {

	public ErrorInicializacionModFabric() {
		super(TipoError.INICIALIZACION_MOD, new String[] {
				"A mod crashed on startup!", "Modが起動に失敗しました!", "모드가 실행 중에 충돌을 일으켰습니다!",
				"Một mod bị lỗi khi khởi động!", "模组在启动时崩溃！", "模組在啟動時崩潰！" }, "ErrorFatalFabric.md",
				"FabricFatalStartupError.md");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorInicializacionModFabric();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorInicializacionModFabric();
	}

	@Override
	public String mensaje() {
		return activado() ? MonitorDePID.idioma.mensajeErrorInicializacionModFabric(detalleDelRegistro())
				+ enlaceAlRegistro() : "";
	}
}