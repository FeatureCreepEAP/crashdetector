package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta informes de carga fatal de NeoForge y muestra los mods indicados. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaFatalNeoForge" },
		nota = "Cubre informes fatales de NeoForge, atribución explícita y falsos positivos")
public class ErrorCargaFatalNeoForge extends VerificacionFatalMCForge {

	private static final String MARCADOR_MOD_AFECTADO = "Mod loading issue for:";

	public ErrorCargaFatalNeoForge() {
		super("Mod loading issue for:");
	}

	@Override
	protected String detalleError(Consola consola, String linea, int numeroDeLinea) {
		Set<String> mods = new LinkedHashSet<String>();
		String[] lineas = consola.lineas_verificar;
		if (lineas != null) {
			for (String lineaRegistro : lineas) {
				String mod = extraerModAfectado(lineaRegistro);
				if (mod != null) {
					mods.add(mod);
				}
			}
		}

		if (mods.isEmpty()) {
			return linea.trim();
		}
		return linea.trim() + " | Mods indicados por NeoForge: " + String.join(", ", mods);
	}

	private String extraerModAfectado(String linea) {
		if (linea == null) {
			return null;
		}
		int marcador = linea.toLowerCase(Locale.ROOT).indexOf(MARCADOR_MOD_AFECTADO.toLowerCase(Locale.ROOT));
		if (marcador < 0) {
			return null;
		}
		int inicio = marcador + MARCADOR_MOD_AFECTADO.length();
		while (inicio < linea.length() && Character.isWhitespace(linea.charAt(inicio))) {
			inicio++;
		}
		int fin = inicio;
		while (fin < linea.length() && esCaracterDeId(linea.charAt(fin))) {
			fin++;
		}
		return fin == inicio ? null : linea.substring(inicio, fin);
	}

	private boolean esCaracterDeId(char caracter) {
		return caracter >= 'a' && caracter <= 'z' || caracter >= 'A' && caracter <= 'Z'
				|| caracter >= '0' && caracter <= '9' || caracter == '_' || caracter == '.' || caracter == '-';
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCargaFatalNeoForge();
	}

	@Override
	public String mensaje() {
		return activado() ? MonitorDePID.idioma.mensajeErrorFatalNeoForge(obtenerDetalle()) + obtenerEnlace() : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorFatalNeoForge();
	}

	@Override
	public String id() {
		return "error_carga_fatal_neoforge";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaFatalNeoForge.md")
				.doc("en", "minecraft/NeoForgeFatalModLoadingError.md").build();
	}
}