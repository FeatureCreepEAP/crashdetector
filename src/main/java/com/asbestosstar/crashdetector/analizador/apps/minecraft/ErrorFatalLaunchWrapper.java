package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Locale;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Detecta fallos fatales que impiden que LaunchWrapper inicie el juego. */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalLaunchWrapper" },
		nota = "Cubre fallos fatales del arranque de LaunchWrapper y falsos positivos no fatales")
public class ErrorFatalLaunchWrapper implements Verificaciones {

	private static final String ERROR_DE_LANZAMIENTO = "unable to launch";

	private boolean activado;
	private String enlace = "";
	private String detalle = "";

	@Override
	public String[] patronesRapidos() {
		return new String[] { "Unable to launch" };
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.consola == null || evento.linea == null) {
			return;
		}
		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numeroDeLinea) {
		if (consola == null || linea == null) {
			return;
		}

		String minusc = linea.toLowerCase(Locale.ROOT);
		if (activado) {
			actualizarDetalleDeCausa(linea, minusc);
			return;
		}

		if (minusc.contains(ERROR_DE_LANZAMIENTO) && minusc.contains("launchwrapper") && esLineaError(linea)) {
			int inicioDetalle = minusc.indexOf(ERROR_DE_LANZAMIENTO) + ERROR_DE_LANZAMIENTO.length();
			String detalleEnLinea = linea.substring(inicioDetalle).trim();
			activar(consola, numeroDeLinea,
					detalleEnLinea.isEmpty() ? "" : DetalleElementoLoader.formatear(detalleEnLinea));
		}
	}

	private boolean esLineaError(String linea) {
		if (linea == null || !linea.startsWith("[")) {
			return false;
		}
		int cierre = linea.indexOf(']');
		while (cierre > 0) {
			String cabecera = linea.substring(linea.indexOf('[') + 1, cierre);
			int separador = cabecera.lastIndexOf('/');
			if (separador >= 0) {
				String nivel = cabecera.substring(separador + 1);
				if (nivel.equalsIgnoreCase("ERROR") || nivel.equalsIgnoreCase("FATAL")) {
					return true;
				}
				if (nivel.equalsIgnoreCase("TRACE") || nivel.equalsIgnoreCase("DEBUG")
						|| nivel.equalsIgnoreCase("INFO") || nivel.equalsIgnoreCase("WARN")) {
					return false;
				}
			}
			int siguiente = linea.indexOf('[', cierre + 1);
			if (siguiente < 0) {
				return false;
			}
			cierre = linea.indexOf(']', siguiente + 1);
		}
		return false;
	}

	private boolean esLineaDeExcepcion(String linea, String minusc) {
		String textoMinusc = minusc.trim();
		if (textoMinusc.startsWith("caused by:") || textoMinusc.startsWith("exception in thread ")) {
			return true;
		}

		int finTipo = textoMinusc.indexOf(':');
		String tipo = finTipo > 0 ? textoMinusc.substring(0, finTipo) : textoMinusc;
		boolean esPaqueteJava = tipo.startsWith("java.") || tipo.startsWith("javax.") || tipo.startsWith("jdk.")
				|| tipo.startsWith("sun.") || tipo.startsWith("com.") || tipo.startsWith("org.")
				|| tipo.startsWith("net.");
		return esPaqueteJava && (tipo.contains("exception") || tipo.contains("error"));
	}

	private void actualizarDetalleDeCausa(String linea, String minusc) {
		if (!esLineaDeExcepcion(linea, minusc)) {
			return;
		}
		if (detalle.isEmpty() || minusc.trim().startsWith("caused by:")) {
			detalle = DetalleElementoLoader.formatear(linea.trim());
		}
	}

	private void activar(Consola consola, int numeroDeLinea, String detalle) {
		this.detalle = detalle == null ? "" : detalle;
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}


	@Override
	public ErrorFatalLaunchWrapper nueva() {
		return new ErrorFatalLaunchWrapper();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1800f;
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeErrorFatalLaunchWrapper(detalle) + enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorFatalLaunchWrapper();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ERROR;
	}

	@Override
	public String id() {
		return "error_fatal_launchwrapper";
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorFatalLaunchWrapper.md")
				.doc("en", "minecraft/LaunchWrapperFatalError.md").build();
	}
}