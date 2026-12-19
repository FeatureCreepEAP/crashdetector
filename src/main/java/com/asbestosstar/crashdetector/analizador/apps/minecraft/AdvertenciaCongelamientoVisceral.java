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

/** Detecta un bloqueo del renderizado que puede dejar Minecraft sin respuesta. */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaAdvertenciaCongelamientoVisceral" },
		nota = "Cubre el error de congelamiento de Visceral, falsos positivos y documentación")
public class AdvertenciaCongelamientoVisceral implements Verificaciones {

	private static final String MARCADOR = "visceral freeze watch";
	private static final String DETALLE_PAUSA = "no frame drawn";

	private boolean activado;
	private String enlace = "";
	private String duracion = "";

	@Override
	public String[] patronesRapidos() {
		return new String[] { MARCADOR, DETALLE_PAUSA };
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
		if (minusculas.contains(MARCADOR) && minusculas.contains(DETALLE_PAUSA)) {
			duracion = extraerDuracion(linea, minusculas);
			enlace = consola.agregarErrorALectador(numeroDeLinea, this);
			activado = true;
		}
	}

	private String extraerDuracion(String linea, String minusculas) {
		int inicioFor = minusculas.indexOf("for", minusculas.indexOf(DETALLE_PAUSA) + DETALLE_PAUSA.length());
		if (inicioFor < 0) {
			return "";
		}
		int inicio = inicioFor + 3;
		while (inicio < linea.length() && Character.isWhitespace(linea.charAt(inicio))) {
			inicio++;
		}
		int fin = inicio;
		while (fin < linea.length() && (Character.isDigit(linea.charAt(fin)) || linea.charAt(fin) == '.'
				|| linea.charAt(fin) == ',')) {
			fin++;
		}
		if (fin == inicio) {
			return "";
		}
		while (fin < linea.length() && Character.isWhitespace(linea.charAt(fin))) {
			fin++;
		}
		while (fin < linea.length() && Character.isLetter(linea.charAt(fin))) {
			fin++;
		}
		return linea.substring(inicio, fin).trim();
	}

	@Override
	public AdvertenciaCongelamientoVisceral nueva() {
		return new AdvertenciaCongelamientoVisceral();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 500f;
	}

	@Override
	public String mensaje() {
		return activado ? MonitorDePID.idioma.mensajeErrorCongelamientoVisceral(duracion) + enlace : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCongelamientoVisceral();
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
		return "error_congelamiento_visceral";
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/AdvertenciaCongelamientoVisceral.md")
				.doc("en", "minecraft/VisceralFreezeWatch.md").build();
	}
}