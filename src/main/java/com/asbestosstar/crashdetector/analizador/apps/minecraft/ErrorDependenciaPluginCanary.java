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
 * Detecta cuando un plugin de Canary/Neptune tiene dependencias faltantes.
 *
 * El error típico es:
 * "PluginDependencyException"
 *
 * Canary usa un sistema de dependencias entre plugins. Si un plugin declara
 * una dependencia que no está instalada, se lanza PluginDependencyException
 * y el plugin no se carga.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaCanary"
 * }, nota = "Cubre deteccion de error de dependencia de plugin en Canary/Neptune")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaCanary",
		"com.asbestosstar.crashdetector.pruebas.PruebaVerificacionesCanary" },
		nota = "Cubre deteccion de error de dependencia de plugin en Canary/Neptune")
public class ErrorDependenciaPluginCanary implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";
	private String detalleElementos = "";

	private static final String PLUGIN_DEPENDENCY = "PluginDependencyException";

	private static final String CANARY_CONTEXT = "[canary]";

	private static final String NEPTUNE_CONTEXT = "[neptune]";

	private static final String CANARY_PACKAGE = "net.canarymod.";

	@Override
	public String[] patronesRapidos() {
		return new String[] { PLUGIN_DEPENDENCY, CANARY_CONTEXT, NEPTUNE_CONTEXT, CANARY_PACKAGE };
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

		if (lineaContieneError(linea) && lineaContieneCanary(linea)) {
			detalleElementos = extraerDetalleElementos(linea);
			activar(consola, numeroDeLinea);
		}
	}

	private String extraerDetalleElementos(String linea) {
		List<String> elementos = new ArrayList<String>();
		String nombrePlugin = DetalleElementoLoader.extraerTokenTras(linea, "Plugin ");
		if (!nombrePlugin.isEmpty()) {
			elementos.add(nombrePlugin);
		}
		String dependencia = DetalleElementoLoader.extraerTokenTras(linea, " dependency");
		if (dependencia.isEmpty()) {
			dependencia = DetalleElementoLoader.extraerTokenTras(linea, "Requires");
		}
		if (!dependencia.isEmpty()) {
			elementos.add(dependencia);
		}
		elementos.addAll(DetalleElementoLoader.extraerNombresJar(linea));
		return DetalleElementoLoader.formatear(elementos);
	}

	private boolean lineaContieneError(String linea) {
		return linea.contains(PLUGIN_DEPENDENCY);
	}

	private boolean lineaContieneCanary(String linea) {
		String lower = linea.toLowerCase();
		return lower.contains(CANARY_PACKAGE) || lower.contains(CANARY_CONTEXT) || lower.contains(NEPTUNE_CONTEXT);
	}

	private void activar(Consola consola, int numeroDeLinea) {
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorDependenciaPluginCanary();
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
		return MonitorDePID.idioma.mensajeErrorDependenciaPluginCanary() + detalleElementos + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorDependenciaPluginCanary();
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
		return "error_dependencia_plugin_canary";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorDependenciaPluginCanary.md")
				.doc("en", "minecraft/CanaryPluginDependencyError.md").build();
	}
}
