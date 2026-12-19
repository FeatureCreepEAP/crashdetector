package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Locale;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

/**
 * Comparte el registro y la presentación de errores fatales del cargador Avoid.
 */
abstract class ErrorBaseAvoid implements Verificaciones {

	private boolean activado;
	private String enlace = "";
	private String elementoAfectado = "";

	protected abstract String[] firmasError();

	protected abstract boolean lineaContieneError(String linea);

	protected abstract String archivoDocumento();

	protected abstract String archivoDocumentoIngles();

	@Override
	public final String[] patronesRapidos() {
		return firmasError();
	}

	@Override
	public final void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.consola == null || evento.linea == null) {
			return;
		}
		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	@Override
	public final void verificarPorLinea(Consola consola, String linea, int numeroDeLinea) {
		if (activado || consola == null || linea == null || !lineaContieneError(linea)) {
			return;
		}

		elementoAfectado = extraerElementoAfectado(linea);
		enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		activado = true;
	}

	private String extraerElementoAfectado(String linea) {
		String minusc = linea.toLowerCase(Locale.ROOT);
		int finJar = minusc.lastIndexOf(".jar");
		if (finJar >= 0) {
			finJar += 4;
			int inicioJar = finJar - 4;
			while (inicioJar > 0 && !esSeparador(linea.charAt(inicioJar - 1))) {
				inicioJar--;
			}
			String ruta = linea.substring(inicioJar, finJar);
			int separadorRuta = Math.max(ruta.lastIndexOf('/'), ruta.lastIndexOf('\\'));
			return ruta.substring(separadorRuta + 1);
		}

		int inicioMod = minusc.indexOf("for mod:");
		if (inicioMod >= 0) {
			return extraerToken(linea, inicioMod + "for mod:".length());
		}

		int inicioClase = linea.indexOf("Failed to load class");
		if (inicioClase >= 0) {
			return extraerToken(linea, inicioClase + "Failed to load class".length());
		}
		return "";
	}

	private String extraerToken(String texto, int inicio) {
		while (inicio < texto.length() && (Character.isWhitespace(texto.charAt(inicio))
				|| texto.charAt(inicio) == '\'' || texto.charAt(inicio) == '"' || texto.charAt(inicio) == ':')) {
			inicio++;
		}

		int fin = inicio;
		while (fin < texto.length() && !Character.isWhitespace(texto.charAt(fin))
				&& texto.charAt(fin) != '\'' && texto.charAt(fin) != '"' && texto.charAt(fin) != ','
				&& texto.charAt(fin) != ')' && texto.charAt(fin) != ']') {
			fin++;
		}
		return fin > inicio ? texto.substring(inicio, fin) : "";
	}

	private boolean esSeparador(char caracter) {
		return Character.isWhitespace(caracter) || caracter == '"' || caracter == '\'' || caracter == '['
				|| caracter == ']' || caracter == '(' || caracter == ')' || caracter == ',' || caracter == ':';
	}

	private String escaparHtml(String texto) {
		return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&#39;");
	}

	@Override
	public final boolean activado() {
		return activado;
	}

	@Override
	public final float prioridad() {
		return 1800f;
	}

	@Override
	public final String mensaje() {
		String detalle = elementoAfectado.isEmpty() ? "" : "<br><code>" + escaparHtml(elementoAfectado) + "</code>";
		return MonitorDePID.idioma.mensajeErrorCargaModModLoader().replace("ModLoader", "AvoidLib")
				+ detalle + enlace;
	}

	@Override
	public final String nombre() {
		return MonitorDePID.idioma.nombreErrorCargaModModLoader().replace("ModLoader", "AvoidLib");
	}

	@Override
	public final QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public final Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ERROR;
	}

	@Override
	public final String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public final Documento docs() {
		return Documento.builder().doc("es", archivoDocumento()).doc("en", archivoDocumentoIngles()).build();
	}
}