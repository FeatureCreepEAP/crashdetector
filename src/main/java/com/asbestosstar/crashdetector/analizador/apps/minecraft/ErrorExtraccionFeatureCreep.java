package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

public class ErrorExtraccionFeatureCreep implements Verificaciones {
	private static final String[] FIRMAS = {
			"Cannot unpack FeatureCreep"
	};

	private final Documento documentacion = Documento.builder()
			.doc("es", "minecraft/ErrorExtraccionFeatureCreep.md")
			.doc("en", "minecraft/FeatureCreepExtractionError.md").build();
	private String detalle;
	private String enlace = "";

	@Override
	public String[] patronesRapidos() {
		return FIRMAS.clone();
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento != null) {
			verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
		}
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numero) {
		if (activado() || !FirmasFeatureCreep.esLineaValida(consola, linea)) {
			return;
		}
		for (String firma : FIRMAS) {
			int inicio = linea.indexOf(firma);
			if (inicio >= 0 && corresponde(consola, numero)) {
				detalle = FirmasFeatureCreep.extraerDetalleHtml(linea, inicio, firma);
				enlace = consola.agregarErrorALectador(numero, this);
				return;
			}
		}
	}

	private static boolean corresponde(Consola consola, int numero) {
		String causa = FirmasFeatureCreep.primeraCausa(consola, numero);
		return !causa.contains("Empty GAME index") && !causa.contains("Invalid or duplicate GAME entry: ")
				&& !causa.contains("Missing GAME payload: ") && !causa.contains("Nested host wrapper, expected GAME jar: ");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorExtraccionFeatureCreep();
	}

	@Override
	public boolean activado() {
		return detalle != null;
	}

	@Override
	public float prioridad() {
		return 1800f;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorExtraccionFeatureCreep();
	}

	@Override
	public String mensaje() {
		String datos = activado() && !detalle.isEmpty() ? nl_html + "<code>" + detalle + "</code>" : "";
		return MonitorDePID.idioma.mensajeErrorExtraccionFeatureCreep() + datos + enlace;
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_featurecreep_extraccion";
	}

	@Override
	public Documento docs() {
		return documentacion;
	}
}
