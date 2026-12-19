package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.ArrayList;
import java.util.List;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta cuando Rift encuentra dos mods con el mismo ID.
 *
 * El error típico es:
 * "Duplicate mod &lt;mod_id&gt;:"
 *
 * Cuando dos mods comparten el mismo ID, Rift no puede cargar ambos y el
 * juego falla al iniciar.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaRift"
 * }, nota = "Cubre deteccion de mods duplicados en Rift y falsos positivos")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaRift" },
		nota = "Cubre deteccion de mods duplicados en Rift y falsos positivos")
public class ErrorModDuplicadoRift implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";
	private String detalleElementos = "";

	private static final String DUPLICATE_MOD = "Duplicate mod";

	private static final String RIFT_LOADER = "[riftloader]";

	@Override
	public String[] patronesRapidos() {
		return new String[] { DUPLICATE_MOD, RIFT_LOADER };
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

		if (lineaContieneErrorModDuplicado(linea) && lineaContieneRift(linea)) {
			List<String> elementos = new ArrayList<String>();
			String idMod = DetalleElementoLoader.extraerTokenTras(linea, DUPLICATE_MOD);
			if (!idMod.isEmpty()) {
				elementos.add(idMod);
			}
			elementos.addAll(DetalleElementoLoader.extraerNombresJar(linea));
			detalleElementos = DetalleElementoLoader.formatear(elementos);
			activar(consola, numeroDeLinea);
		}
	}

	private boolean lineaContieneErrorModDuplicado(String linea) {
		return linea.contains(DUPLICATE_MOD);
	}

	private boolean lineaContieneRift(String linea) {
		return linea.toLowerCase().contains(RIFT_LOADER);
	}

	private void activar(Consola consola, int numeroDeLinea) {
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorModDuplicadoRift();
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
		return MonitorDePID.idioma.mensajeErrorModDuplicadoRift() + detalleElementos + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorModDuplicadoRift();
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
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public String id() {
		return "error_mod_duplicado_rift";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorModDuplicadoRift.md")
				.doc("en", "minecraft/RiftDuplicateModError.md").build();
	}
}
