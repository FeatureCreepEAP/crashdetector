package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta dependencias obligatorias ausentes en Forge 1.12. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErroresFatalesMCForge" },
		nota = "Cubre errores fatales de Forge 1.12 y Forge moderno")
public class ErrorDependenciasFaltantesMCForge112 extends VerificacionFatalMCForge {

	private static final String EXCEPCION = "net.minecraftforge.fml.common.MissingModsException";
	private static final String CABECERA = "Missing Mods:";
	private static final String REQUIERE = " requires ";
	private static final String NECESITA = " : need ";
	private static final String TIENE = ": have ";
	private final BusquedaDependenciasWaifu resumen = new BusquedaDependenciasWaifu();
	private final BusquedaDependenciasWaifu ausentes = new BusquedaDependenciasWaifu();
	private Consola consolaDeLista;
	private boolean tieneFilasDeDetalle;
	private int ultimaLineaDeLista = -2;

	public ErrorDependenciasFaltantesMCForge112() {
		super(EXCEPCION, CABECERA);
	}

	@Override
	public String[] patronesRapidos() {
		return new String[] { EXCEPCION, CABECERA, NECESITA };
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numeroDeLinea) {
		if (consola == null || linea == null) {
			return;
		}
		int excepcion = linea.indexOf(EXCEPCION + ":");
		if (excepcion >= 0) {
			int requiere = linea.indexOf(REQUIERE, excepcion + EXCEPCION.length());
			if (requiere >= 0) {
				extraerLista(linea.substring(requiere + REQUIERE.length()).trim());
			}
		}
		if (linea.trim().endsWith(CABECERA)) {
			consolaDeLista = consola;
			ultimaLineaDeLista = numeroDeLinea;
		} else if (consola == consolaDeLista && numeroDeLinea == ultimaLineaDeLista + 1) {
			int necesita = linea.indexOf(NECESITA);
			int tiene = necesita < 0 ? -1 : linea.indexOf(TIENE, necesita + NECESITA.length());
			if (tiene >= 0) {
				tieneFilasDeDetalle = true;
				ultimaLineaDeLista = numeroDeLinea;
				if (linea.substring(tiene + TIENE.length()).trim().equals("missing")) {
					int sangria = linea.lastIndexOf('\t', necesita);
					ausentes.agregarIdLegado(linea.substring(sangria + 1, necesita));
				}
			}
		}
		super.verificarPorLinea(consola, linea, numeroDeLinea);
	}

	private void extraerLista(String texto) {
		if (!texto.startsWith("[") || !texto.endsWith("]")) {
			resumen.agregarIdLegado(texto);
			return;
		}
		int inicio = 1;
		int limite = texto.length() - 1;
		// Las comas internas de los rangos de Forge no llevan espacio.
		while (inicio < limite) {
			int separador = texto.indexOf(", ", inicio);
			int fin = separador < 0 ? limite : separador;
			int arroba = texto.indexOf('@', inicio);
			resumen.agregarIdLegado(texto.substring(inicio, arroba >= inicio && arroba < fin ? arroba : fin));
			inicio = fin + 2;
		}
	}

	@Override
	public QuickFix solucion() {
		// El resumen de Forge también puede incluir dependencias instaladas con otra versión.
		return (tieneFilasDeDetalle ? ausentes : resumen).construir(nombre());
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