package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

public class ErrorIdDuplicadoFeatureCreep implements Verificaciones {
	private static final String[] FIRMAS = {
			"Duplicate FC ID ",
			"Duplicate FeatureCreep ID ",
			"Duplicate FeatureCreep id "
	};

	private final Documento documentacion = Documento.builder()
			.doc("es", "minecraft/ErrorIdDuplicadoFeatureCreep.md")
			.doc("en", "minecraft/FeatureCreepDuplicateIdError.md").build();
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
			if (inicio >= 0) {
				detalle = FirmasFeatureCreep.extraerDetalleHtml(linea, inicio, firma);
				enlace = consola.agregarErrorALectador(numero, this);
				return;
			}
		}
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorIdDuplicadoFeatureCreep();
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
		return MonitorDePID.idioma.nombreErrorIdDuplicadoFeatureCreep();
	}

	@Override
	public String mensaje() {
		String datos = activado() && !detalle.isEmpty() ? nl_html + "<code>" + detalle + "</code>" : "";
		return MonitorDePID.idioma.mensajeErrorIdDuplicadoFeatureCreep() + datos + enlace;
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_featurecreep_id_duplicado";
	}

	@Override
	public Documento docs() {
		return documentacion;
	}
}
