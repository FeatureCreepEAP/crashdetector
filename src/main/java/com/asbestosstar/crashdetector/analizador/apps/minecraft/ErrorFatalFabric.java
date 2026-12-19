package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;

/** Base común para diagnósticos distintos de errores fatales de Fabric. */
public abstract class ErrorFatalFabric implements Verificaciones {

	public enum TipoError {
		INICIALIZACION_MOD("error_inicializacion_mod_fabric"),
		OVERRIDES_DEPENDENCIAS("error_overrides_dependencias_fabric"),
		INICIO_MINECRAFT("error_inicio_minecraft_fabric"),
		CRASH_MINECRAFT("error_crash_minecraft_fabric");

		private final String id;

		TipoError(String id) {
			this.id = id;
		}
	}

	private static final String EXCEPCION_FORMATEADA = "net.fabricmc.loader.impl.FormattedException";
	private static final String MOD_PROVISTO_POR = "provided by";
	private static final String MOD_FATAL = "has a fatal error";
	private static final int MAX_LINEAS_DETALLE = 24;
	private static final int MAX_CARACTERES_LINEA_DETALLE = 400;
	private static final String[] PISTAS_ENTRYPOINT = { "net.fabricmc.loader.api.EntrypointException",
			"Exception while loading entries for entrypoint", "provided by '" };

	private final TipoError tipo;
	private final String[] mensajesFatal;
	private final String documentoEspanol;
	private final String documentoIngles;
	private boolean activado;
	private String detalle = "";
	private String enlace = "";

	protected ErrorFatalFabric(TipoError tipo, String[] mensajesFatal, String documentoEspanol,
			String documentoIngles) {
		this.tipo = tipo;
		this.mensajesFatal = mensajesFatal;
		this.documentoEspanol = documentoEspanol;
		this.documentoIngles = documentoIngles;
	}

	@Override
	public String[] patronesRapidos() {
		return mensajesFatal.clone();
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
		if (activado || consola == null || linea == null || !contieneMarcadorFatal(linea)) {
			return;
		}
		if (tipo == TipoError.INICIALIZACION_MOD && contieneErrorEntrypoint(consola.lineas_verificar)) {
			return;
		}

		detalle = extraerDetalle(consola.lineas_verificar);
		enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		activado = true;
	}

	private String extraerDetalle(String[] lineas) {
		int inicio = buscarMarcadorFatal(lineas);
		if (inicio < 0) {
			return "";
		}

		Set<String> lineasDetalle = new LinkedHashSet<String>();
		int limite = Math.min(lineas.length, inicio + MAX_LINEAS_DETALLE);
		for (int i = inicio; i < limite; i++) {
			String linea = lineas[i];
			if (linea == null) {
				continue;
			}
			String minusc = linea.toLowerCase(Locale.ROOT);
			if (contieneMarcadorFatal(linea) || minusc.contains(EXCEPCION_FORMATEADA.toLowerCase(Locale.ROOT))
					|| minusc.contains("caused by:") || minusc.contains(MOD_PROVISTO_POR)
					|| minusc.contains(MOD_FATAL)) {
				String detalle = linea.trim();
				lineasDetalle.add(detalle.length() > MAX_CARACTERES_LINEA_DETALLE
						? detalle.substring(0, MAX_CARACTERES_LINEA_DETALLE - 3) + "..." : detalle);
			}
		}

		List<String> detalleLimitado = new ArrayList<String>();
		for (String linea : lineasDetalle) {
			if (detalleLimitado.size() == 4) {
				break;
			}
			detalleLimitado.add(linea.length() > 400 ? linea.substring(0, 397) + "..." : linea);
		}
		return DetalleElementoLoader.formatear(detalleLimitado);
	}

	private int buscarMarcadorFatal(String[] lineas) {
		if (lineas == null) {
			return -1;
		}
		for (int i = 0; i < lineas.length; i++) {
			if (lineas[i] != null && contieneMarcadorFatal(lineas[i])) {
				return i;
			}
		}
		return -1;
	}

	private boolean contieneMarcadorFatal(String linea) {
		String minusc = linea.toLowerCase(Locale.ROOT);
		for (String mensaje : mensajesFatal) {
			if (minusc.contains(mensaje.toLowerCase(Locale.ROOT))) {
				return true;
			}
		}
		return false;
	}

	private boolean contieneErrorEntrypoint(String[] lineas) {
		if (lineas == null) {
			return false;
		}
		for (String linea : lineas) {
			if (linea == null) {
				continue;
			}
			if (linea.contains("Could not execute entrypoint stage") && linea.contains("provided by '")) {
				return true;
			}
			boolean coincide = true;
			for (String pista : PISTAS_ENTRYPOINT) {
				if (!linea.contains(pista)) {
					coincide = false;
					break;
				}
			}
			if (coincide) {
				return true;
			}
		}
		return false;
	}

	@Override
	public abstract Verificaciones nueva();

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1800.0f;
	}

	@Override
	public String mensaje() {
		return activado ? MonitorDePID.idioma.mensajeErrorFatalFabric(tipo, detalle) + enlace : "";
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorFatalFabric(tipo);
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return tipo.id;
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/" + documentoEspanol)
				.doc("en", "minecraft/" + documentoIngles).build();
	}
}