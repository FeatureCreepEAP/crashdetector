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
 * Detecta cuando Canary/Neptune no puede cargar un plugin porque es inválido.
 *
 * El error típico es:
 * "InvalidPluginException" o "Could not find databases mainclass"
 *
 * Canary usa un sistema de plugins similar a Bukkit. Si un plugin está
 * corrupto, tiene un Canary.inf mal formado, o la clase principal no existe,
 * se lanza InvalidPluginException y el plugin no se carga.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaCanary"
 * }, nota = "Cubre deteccion de error de plugin invalido en Canary/Neptune")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaCanary",
		"com.asbestosstar.crashdetector.pruebas.PruebaVerificacionesCanary" },
		nota = "Cubre deteccion de error de plugin invalido en Canary/Neptune")
public class ErrorPluginInvalidoCanary implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";
	private String elementoAfectado = "";

	private static final String INVALID_PLUGIN = "InvalidPluginException";

	private static final String COULD_NOT_FIND_MAINCLASS = "Could not find databases mainclass";

	private static final String CANARY_CONTEXT = "[canary]";

	private static final String NEPTUNE_CONTEXT = "[neptune]";

	private static final String CANARY_PACKAGE = "net.canarymod.";

	@Override
	public String[] patronesRapidos() {
		return new String[] { INVALID_PLUGIN, COULD_NOT_FIND_MAINCLASS, CANARY_CONTEXT, NEPTUNE_CONTEXT,
				CANARY_PACKAGE };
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
			elementoAfectado = extraerElementoAfectado(linea);
			activar(consola, numeroDeLinea);
		}
	}

	private String extraerElementoAfectado(String linea) {
		List<String> elementos = new ArrayList<String>();
		String nombrePlugin = DetalleElementoLoader.extraerTokenTras(linea, "Could not load plugin");
		if (!nombrePlugin.isEmpty()) {
			elementos.add(nombrePlugin);
		}
		elementos.addAll(DetalleElementoLoader.extraerNombresJar(linea));
		return DetalleElementoLoader.formatear(elementos);
	}

	private boolean lineaContieneError(String linea) {
		return linea.contains(INVALID_PLUGIN) || linea.contains(COULD_NOT_FIND_MAINCLASS);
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
		return new ErrorPluginInvalidoCanary();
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
		return MonitorDePID.idioma.mensajeErrorPluginInvalidoCanary() + elementoAfectado + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorPluginInvalidoCanary();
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
		return "error_plugin_invalido_canary";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorPluginInvalidoCanary.md")
				.doc("en", "minecraft/CanaryInvalidPluginError.md").build();
	}
}
