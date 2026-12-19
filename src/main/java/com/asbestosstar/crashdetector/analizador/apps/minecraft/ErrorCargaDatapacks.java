package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaDatapacks" },
		nota = "Detecta el fallo fatal genérico de carga de datapacks sin atribuirlo a un mod")
public class ErrorCargaDatapacks implements Verificaciones {

	private static final String FALLO_CARGA_DATAPACKS = "Failed to load datapacks";
	private static final String FALLO_CARGA_DATAPACKS_FATAL = "Failed to load datapacks, can't proceed with server load";
	private boolean activado;
	private String enlace = "";

	@Override
	public String[] patronesRapidos() {
		return new String[] { FALLO_CARGA_DATAPACKS };
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.linea == null) {
			return;
		}
		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numero_de_linea) {
		if (activado || linea == null || !linea.contains(FALLO_CARGA_DATAPACKS_FATAL)) {
			return;
		}
		activado = true;
		if (consola != null) {
			enlace = consola.agregarErrorALectador(numero_de_linea, this);
		}
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCargaDatapacks();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1000.0f;
	}

	@Override
	public String mensaje() {
		return activado ? MonitorDePID.idioma.mensajeErrorCargaDatapacks() + enlace : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCargaDatapacks();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_carga_datapacks";
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.FATAL;
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaDatapacks.md")
				.doc("en", "minecraft/DatapackLoadingError.md").build();
	}
}