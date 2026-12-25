package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta archivos de sobrescritura de dependencias que Fabric no puede analizar. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalFabric" },
		nota = "Cubre errores fatales al analizar las sobrescrituras de dependencias de Fabric")
public class ErrorOverridesDependenciasFabric extends ErrorFatalFabric {

	public ErrorOverridesDependenciasFabric() {
		super(TipoError.OVERRIDES_DEPENDENCIAS, new String[] {
				"Error parsing dependency overrides!", "依存関係上書きを読み込めません!",
				"의존성 재정의 구문 분석 중 오류가 발생했습니다!", "Lỗi phân tích cú pháp ghi đè phần phụ thuộc!",
				"解析前置项覆写时发生错误！", "解析前置項覆寫時發生錯誤！" },
				"ErrorOverridesDependenciasFabric.md", "FabricDependencyOverridesError.md");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorOverridesDependenciasFabric();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorOverridesDependenciasFabric();
	}

	@Override
	public String mensaje() {
		return activado() ? MonitorDePID.idioma.mensajeErrorOverridesDependenciasFabric(detalleDelRegistro())
				+ enlaceAlRegistro() : "";
	}
}