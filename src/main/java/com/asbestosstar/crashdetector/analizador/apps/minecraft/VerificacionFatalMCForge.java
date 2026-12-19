package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Locale;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

abstract class VerificacionFatalMCForge implements Verificaciones {

	private final String[] patrones;
	private boolean activado;
	private String detalle = "";
	private String enlace = "";

	VerificacionFatalMCForge(String... patrones) {
		this.patrones = patrones;
	}

	@Override
	public String[] patronesRapidos() {
		return patrones;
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
		if (activado || consola == null || linea == null) {
			return;
		}

		String minusculas = linea.toLowerCase(Locale.ROOT);
		for (String patron : patrones) {
			if (minusculas.contains(patron.toLowerCase(Locale.ROOT))) {
				String detalleDetectado = detalleError(consola, linea, numeroDeLinea);
				if (detalleDetectado == null || detalleDetectado.isEmpty()) {
					detalleDetectado = linea.trim();
				}
				detalle = DetalleElementoLoader.formatear(limitarDetalle(detalleDetectado));
				enlace = consola.agregarErrorALectador(numeroDeLinea, this);
				activado = true;
				return;
			}
		}
	}

	protected String detalleError(Consola consola, String linea, int numeroDeLinea) {
		return linea.trim();
	}

	private String limitarDetalle(String texto) {
		if (texto.length() <= 600) {
			return texto;
		}
		return texto.substring(0, 597) + "...";
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1750.0f;
	}

	@Override
	public String mensaje() {
		return activado ? MonitorDePID.idioma.mensajeErrorFatalMCForge(detalle) + enlace : "";
	}

	protected String obtenerDetalle() {
		return detalle;
	}

	protected String obtenerEnlace() {
		return enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorFatalMCForge();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public abstract Verificaciones nueva();

	@Override
	public abstract String id();

	@Override
	public abstract Documento docs();
}