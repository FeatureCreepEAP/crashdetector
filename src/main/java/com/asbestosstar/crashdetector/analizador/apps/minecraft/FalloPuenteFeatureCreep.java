package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

/** Comparte la lectura de firmas literales y el enlace a la primera causa. */
abstract class FalloPuenteFeatureCreep implements Verificaciones {
	private final String causa;
	private final String[] firmas;
	private String detalle;
	private String enlace = "";

	FalloPuenteFeatureCreep(String causa, String... firmas) {
		this.causa = causa;
		this.firmas = firmas;
	}

	@Override
	public String[] patronesRapidos() {
		return firmas.clone();
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento != null) {
			verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
		}
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numero) {
		if (activado() || consola == null || linea == null || linea.contains("Transformer hook unavailable; agent required")) {
			return;
		}
		for (String firma : firmas) {
			int inicio = linea.indexOf(firma);
			if (inicio >= 0 && corresponde(consola, linea, numero, firma)) {
				detalle = linea.substring(inicio + firma.length()).trim().replace("&", "&amp;")
						.replace("<", "&lt;").replace(">", "&gt;");
				enlace = consola.agregarErrorALectador(numero, this);
				return;
			}
		}
	}

	protected boolean corresponde(Consola consola, String linea, int numero, String firma) {
		return true;
	}

	/** Solo atribuir mensajes genéricos cuando el trazo identifica al emisor. */
	protected boolean contieneMarco(Consola consola, int numero, String marco) {
		String[] lineas = consola.lineas_verificar;
		if (lineas != null && numero > 0) {
			for (int i = numero; i < lineas.length && i < numero + 32; i++) {
				if (lineas[i] != null && lineas[i].contains(marco)) {
					return true;
				}
			}
		}
		return false;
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
		return MonitorDePID.idioma.nombrePuenteFeatureCreep(causa);
	}

	@Override
	public String mensaje() {
		String datos = activado() && !detalle.isEmpty() ? "<br>" + detalle : "";
		return MonitorDePID.idioma.mensajePuenteFeatureCreep(causa) + datos + enlace;
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_featurecreep_" + causa;
	}

	@Override
	public Documento docs() {
		String ruta = "minecraft/" + getClass().getSimpleName() + ".md";
		return Documento.builder().doc("es", ruta).doc("en", ruta).build();
	}
}
