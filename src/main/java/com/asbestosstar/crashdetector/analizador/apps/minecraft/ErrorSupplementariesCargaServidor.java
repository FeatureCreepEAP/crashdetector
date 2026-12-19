package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta un NullPointerException en el trazo de registro de comportamientos
 * de fuego de Supplementaries durante la carga del servidor.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorSupplementariesCargaServidor" },
		nota = "Exige un NullPointerException en el mismo trazo que su registro de comportamientos de fuego")
public class ErrorSupplementariesCargaServidor implements Verificaciones {

	private boolean activado = false;
	private String mensaje = "";
	private String enlaceHtml = "";

	private static final String SUPPLEMENTARIES_FIRE_BEHAVIOR = "net.mehvahdjukaar.supplementaries.common.block.fire_behaviors.FireBehaviorsManager.registerBehaviors";
	private static final String NULL_POINTER_EXCEPTION = "NullPointerException";

	/**
	 * Método de compatibilidad — busca si Supplementaries está presente en el
	 * contenido completo del registro.
	 */
	@Override
	public String[] patronesRapidos() {
		return new String[] { SUPPLEMENTARIES_FIRE_BEHAVIOR };
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.linea == null) {
			return;
		}

		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	/**
	 * Análisis por línea del registro.
	 * <p>
	 * Se busca el patrón característico del error donde Supplementaries falla
	 * durante la carga de datapacks, específicamente con FireBehaviorsManager.
	 * </p>
	 */
	@Override
	public void verificarPorLinea(Consola consola, String linea, int numero_de_linea) {
		if (linea == null || consola == null || !linea.contains(SUPPLEMENTARIES_FIRE_BEHAVIOR)
				|| !esTrazoDeNullPointerException(consola.lineas_verificar)) {
			return;
		}

		enlaceHtml = consola.agregarErrorALectador(numero_de_linea, this);
		mensaje = MonitorDePID.idioma.errorSupplementariesCargaServidor() + Verificaciones.nl_html;
		activado = true;
	}

	private boolean esTrazoDeNullPointerException(String[] lineas) {
		if (lineas == null) {
			return false;
		}

		for (int i = 0; i < lineas.length; i++) {
			if (lineas[i] == null || !lineas[i].contains(NULL_POINTER_EXCEPTION)) {
				continue;
			}

			for (int j = i + 1; j < lineas.length && j <= i + 80; j++) {
				String linea = lineas[j];
				if (linea == null || linea.trim().isEmpty()) {
					continue;
				}
				String lineaLimpia = linea.trim();
				if (lineaLimpia.contains(SUPPLEMENTARIES_FIRE_BEHAVIOR)) {
					return true;
				}
				if (!lineaLimpia.startsWith("at ") && !lineaLimpia.startsWith("Caused by:")
						&& !lineaLimpia.startsWith("Suppressed:") && !lineaLimpia.startsWith("... ")) {
					break;
				}
			}
		}
		return false;
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorSupplementariesCargaServidor();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1100.0f; // Alta prioridad: impide la carga del servidor
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.FATAL;
	}

	@Override
	public String mensaje() {
		return activado ? (mensaje + enlaceHtml) : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreDeErrorSupplementariesCargaServidor();
	}

	@Override
	public QuickFix solucion() {
		return new QuickFix.Builder(nombre())
				.agregarEtiqueta(MonitorDePID.idioma.pasoErrorSupplementariesCargaServidor()).construir();
	}

	@Override
	public String id() {
		return "error_supplementaries_carga_servidor";
	}

	/**
	 * Asocia esta verificación con un trazo específico del stack.
	 * <p>
	 * Devuelve true si el trazo contiene las cadenas clave del error de
	 * compatibilidad de Supplementaries con la carga del servidor.
	 * </p>
	 */
	@Override
	public String[] ocupaTrazo() {
		return new String[] { SUPPLEMENTARIES_FIRE_BEHAVIOR };
	}

	@Override
	public boolean anularNormal() {
		return true;
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorSupplementariesCargaServidor.md")
				.doc("en", "minecraft/SupplementariesServerLoadError.md").build();
	}

}