package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorFatalJVM" },
		nota = "Detecta informes fatales de la JVM sin atribuirlos a un mod específico")
public class ErrorFatalJVM implements Verificaciones {

	private static final String CABECERA_FATAL_JVM = "A fatal error has been detected by the Java Runtime Environment";
	private boolean activado;
	private String enlace = "";

	@Override
	public String[] patronesRapidos() {
		return new String[] { CABECERA_FATAL_JVM };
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
		if (activado || linea == null || !linea.contains(CABECERA_FATAL_JVM)) {
			return;
		}
		activado = true;
		if (consola != null) {
			enlace = consola.agregarErrorALectador(numero_de_linea, this);
		}
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorFatalJVM();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 700.0f;
	}

	@Override
	public String mensaje() {
		return activado ? MonitorDePID.idioma.mensajeErrorFatalJVM() + (enlace.isEmpty() ? "" : " " + enlace) : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorFatalJVM();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_fatal_jvm";
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.FATAL;
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorFatalJVM.md")
				.doc("en", "minecraft/FatalJvmError.md").build();
	}
}