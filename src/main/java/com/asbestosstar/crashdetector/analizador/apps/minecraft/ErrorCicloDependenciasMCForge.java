package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta ciclos de orden de carga fatales en Forge clásico y moderno. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorCicloDependenciasMCForge extends VerificacionFatalMCForge {

	public ErrorCicloDependenciasMCForge() {
		super("net.minecraftforge.fml.common.toposort.ModSortingException", "A dependency cycle was detected",
				"Mod Sorting failed - Detected Cycles:");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCicloDependenciasMCForge();
	}

	@Override
	protected String detalleError(Consola consola, String linea, int numeroDeLinea) {
		StringBuilder detalle = new StringBuilder(linea.trim());
		String[] lineas = consola.lineas_verificar;
		if (lineas == null) {
			return detalle.toString();
		}

		int inicio = Math.max(0, numeroDeLinea);
		int limite = Math.min(lineas.length, inicio + 16);
		for (int i = inicio; i < limite; i++) {
			String candidata = lineas[i] == null ? "" : lineas[i].trim();
			if (candidata.contains("Mod:")) {
				detalle.append(" | ").append(candidata);
			}
		}
		return detalle.toString();
	}

	@Override
	public String id() {
		return "error_ciclo_dependencias_forge";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCicloDependenciasMCForge.md")
				.doc("en", "minecraft/ForgeModDependencyCycle.md").build();
	}
}