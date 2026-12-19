package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EstadoAnalisisArchivo;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta la incompatibilidad de API entre BigWater y Sodium que provoca un
 * NoSuchMethodError al renderizar fluidos.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaConflictoBigWaterSodium" },
		nota = "Verifica la firma getTexU, el frame de Sodium y el handler Mixin de BigWater")
public class ConflictoIncompatibilidadBigWaterSodium implements Verificaciones {

	private static final String NO_SUCH_METHOD = "java.lang.NoSuchMethodError";
	private static final String METODO_FALTANTE = "ModelQuadView.getTexU(int)";
	private static final String RENDERIZADOR_SODIUM =
			"net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer";
	private static final String HANDLER_BIGWATER = "$bigwater$";

	private boolean activado;
	private boolean errorPendiente;
	private Consola consolaPendiente;
	private int numeroLineaError = -1;
	private String enlace = "";

	@Override
	public String[] patronesRapidos() {
		return new String[] { NO_SUCH_METHOD, METODO_FALTANTE, RENDERIZADOR_SODIUM, HANDLER_BIGWATER };
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.consola == null || evento.linea == null) {
			return;
		}

		registrarError(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	@Override
	public void verificarPorLinea(Consola consola, String linea, int numeroDeLinea) {
		registrarError(consola, linea, numeroDeLinea);
	}

	private void registrarError(Consola consola, String linea, int numeroDeLinea) {
		if (activado || errorPendiente || consola == null || linea == null
				|| !linea.contains(NO_SUCH_METHOD) || !linea.contains(METODO_FALTANTE)) {
			return;
		}

		consolaPendiente = consola;
		numeroLineaError = numeroDeLinea;
		errorPendiente = true;

		if (consola.lineas_verificar != null && verificarTrazo(consola.lineas_verificar)) {
			activar(consola);
		}
	}

	@Override
	public void finalizarArchivo(Consola consola, EstadoAnalisisArchivo estado) {
		if (activado || !errorPendiente || consola == null || consola != consolaPendiente
				|| consola.lineas_verificar == null) {
			return;
		}

		if (verificarTrazo(consola.lineas_verificar)) {
			activar(consola);
		} else {
			errorPendiente = false;
			consolaPendiente = null;
			numeroLineaError = -1;
		}
	}

	private boolean verificarTrazo(String[] lineas) {
		int inicio = encontrarLineaDeError(lineas);
		if (inicio < 0) {
			return false;
		}

		for (int i = inicio + 1; i < lineas.length; i++) {
			String linea = lineas[i];
			if (linea == null || linea.trim().isEmpty()) {
				continue;
			}

			String lineaLimpia = linea.trim();
			if (lineaLimpia.startsWith("at ")) {
				if (lineaLimpia.contains(RENDERIZADOR_SODIUM) && lineaLimpia.contains(HANDLER_BIGWATER)) {
					return true;
				}
				continue;
			}
			if (lineaLimpia.startsWith("Caused by:") || lineaLimpia.startsWith("Suppressed:")
					|| lineaLimpia.startsWith("... ")) {
				continue;
			}
			break;
		}

		return false;
	}

	private int encontrarLineaDeError(String[] lineas) {
		int indice = numeroLineaError - 1;
		if (indice >= 0 && indice < lineas.length && esErrorObjetivo(lineas[indice])) {
			return indice;
		}

		for (int i = 0; i < lineas.length; i++) {
			if (esErrorObjetivo(lineas[i])) {
				return i;
			}
		}
		return -1;
	}

	private boolean esErrorObjetivo(String linea) {
		return linea != null && linea.contains(NO_SUCH_METHOD) && linea.contains(METODO_FALTANTE);
	}

	private void activar(Consola consola) {
		enlace = consola.agregarErrorALectador(numeroLineaError, this);
		activado = true;
		errorPendiente = false;
		consolaPendiente = null;
	}

	@Override
	public Verificaciones nueva() {
		return new ConflictoIncompatibilidadBigWaterSodium();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1700.0f;
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeConflictoIncompatibilidadBigWaterSodium() + enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreConflictoIncompatibilidadBigWaterSodium();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "conflicto_incompatibilidad_bigwater_sodium";
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[] { METODO_FALTANTE, HANDLER_BIGWATER };
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ConflictoBigWaterSodium.md")
				.doc("en", "minecraft/BigWaterSodiumIncompatibility.md").build();
	}
}