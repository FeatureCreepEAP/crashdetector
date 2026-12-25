package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

public class ErrorMetadatosFeatureCreep implements Verificaciones {
	private static final String[] FIRMAS = {
			"Invalid module metadata in ",
			"Reading FeatureCreep metadata: "
	};

	private final Documento documentacion = Documento.builder()
			.doc("es", "minecraft/ErrorMetadatosFeatureCreep.md")
			.doc("en", "minecraft/FeatureCreepMetadataError.md").build();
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
			if (inicio >= 0 && corresponde(consola, numero, firma)) {
				detalle = FirmasFeatureCreep.extraerDetalleHtml(linea, inicio, firma);
				enlace = consola.agregarErrorALectador(numero, this);
				return;
			}
		}
	}

	private static boolean corresponde(Consola consola, int numero, String firma) {
		return firma.equals("Reading FeatureCreep metadata: ")
				|| FirmasFeatureCreep.contieneMarco(consola, numero, "asbestosstar.fc.bridge.Declarations");
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorMetadatosFeatureCreep();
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
		return MonitorDePID.idioma.nombreErrorMetadatosFeatureCreep();
	}

	@Override
	public String mensaje() {
		String datos = activado() && !detalle.isEmpty() ? nl_html + "<code>" + detalle + "</code>" : "";
		return MonitorDePID.idioma.mensajeErrorMetadatosFeatureCreep() + datos + enlace;
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_featurecreep_metadatos";
	}

	@Override
	public Documento docs() {
		return documentacion;
	}
}
