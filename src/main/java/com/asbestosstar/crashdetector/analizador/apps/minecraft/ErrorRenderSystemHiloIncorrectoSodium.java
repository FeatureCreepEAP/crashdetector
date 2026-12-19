package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta cuando Sodium (o un mod derivado) provoca un fallo de hilo en el
 * sistema de renderizado de Minecraft.
 *
 * El error típico es:
 * "java.lang.IllegalStateException: Rendersystem called from wrong thread"
 *
 * Esto ocurre cuando Sodium intenta acceder al sistema de renderizado de
 * Minecraft desde un hilo incorrecto, lo que puede deberse a incompatibilidad
 * con el hardware (como SPARC/Solaris con llvmpipe), conflictos con otros mods,
 * o problemas con la API de renderizado de Fabric/NeoForge.
 *
 * La verificación requiere un frame de Sodium (o Embeddium/Rubidium) en el
 * mismo trazo de excepción, evitando atribuir un error de otro mod a Sodium.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaSodiumYLWJGL"
 * }, nota = "Cubre deteccion de RenderSystem llamado desde hilo incorrecto con Sodium y falsos positivos")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaSodiumYLWJGL" },
		nota = "Cubre deteccion de RenderSystem llamado desde hilo incorrecto con Sodium y falsos positivos")
public class ErrorRenderSystemHiloIncorrectoSodium implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";

	private static final String RENDER_SYSTEM_WRONG_THREAD = "Rendersystem called from wrong thread";

	private static final String SODIUM_MOD = "sodium";

	private static final String SODIUM_PACKAGE = "net.caffeinemc";

	private static final String EMBEDDIUM = "embeddium";

	private static final String RUBIDIUM = "rubidium";

	@Override
	public String[] patronesRapidos() {
		return new String[] { RENDER_SYSTEM_WRONG_THREAD, SODIUM_MOD, SODIUM_PACKAGE, EMBEDDIUM,
				RUBIDIUM };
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

		if (lineaContieneErrorDeHilo(linea)
				&& trazoContieneSodium(consola.lineas_verificar, linea, numeroDeLinea)) {
			activar(consola, numeroDeLinea);
		}
	}

	/**
	 * Comprueba si una línea contiene el error de RenderSystem llamado desde el
	 * hilo incorrecto. Solo se activa con el mensaje específico, no con cualquier
	 * IllegalStateException.
	 */
	private boolean lineaContieneErrorDeHilo(String linea) {
		return linea.contains(RENDER_SYSTEM_WRONG_THREAD);
	}

	/**
	 * Verifica si una línea menciona Sodium o uno de sus derivados.
	 */
	private boolean lineaContieneSodium(String linea) {
		String lineaMinuscula = linea.toLowerCase();
		return lineaMinuscula.contains(SODIUM_MOD) || lineaMinuscula.contains(SODIUM_PACKAGE)
				|| lineaMinuscula.contains(EMBEDDIUM) || lineaMinuscula.contains(RUBIDIUM);
	}

	private boolean trazoContieneSodium(String[] lineas, String error, int numeroDeLinea) {
		if (lineas == null) {
			return false;
		}

		int inicio = -1;
		if (numeroDeLinea > 0 && numeroDeLinea <= lineas.length
				&& error.equals(lineas[numeroDeLinea - 1])) {
			inicio = numeroDeLinea - 1;
		} else {
			for (int i = 0; i < lineas.length; i++) {
				if (error.equals(lineas[i])) {
					inicio = i;
					break;
				}
			}
		}
		if (inicio < 0) {
			return false;
		}

		for (int i = inicio + 1; i < lineas.length && i <= inicio + 80; i++) {
			String linea = lineas[i];
			if (linea == null || linea.trim().isEmpty()) {
				continue;
			}
			String lineaLimpia = linea.trim();
			if (lineaLimpia.startsWith("at ") && lineaContieneSodium(lineaLimpia)) {
				return true;
			}
			if (lineaLimpia.startsWith("Caused by:") || lineaLimpia.startsWith("Suppressed:")
					|| lineaLimpia.startsWith("at ") || lineaLimpia.startsWith("... ")) {
				continue;
			}
			break;
		}
		return false;
	}

	private void activar(Consola consola, int numeroDeLinea) {
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorRenderSystemHiloIncorrectoSodium();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1600;
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeErrorRenderSystemHiloIncorrectoSodium() + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorRenderSystemHiloIncorrectoSodium();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public String id() {
		return "error_render_system_hilo_incorrecto_sodium";
	}

	@Override
	public Documento docs() {
		return Documento.NINGUN;
	}
}
