package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Locale;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;

/** Comparte el reconocimiento de fallos de carga registrados por Meddle y SnapLoader. */
abstract class ErrorBaseMeddle implements Verificaciones {

	private static final String DEPENDENCIAS_FALTANTES = "is missing the following dependencies:";
	private static final String CARGA_TWEAK_FALLIDA = "couldn't load tweak class";
	private static final String CARGA_TRANSFORMADOR_FALLIDA = "couldn't load transformer class";
	private static final String INICIALIZACION_TWEAK_FALLIDA = "couldn't initialize tweakclass";

	private final String contexto;
	private final BusquedaDependenciasWaifu busqueda = new BusquedaDependenciasWaifu();
	private boolean activado;
	private String enlace = "";
	private String detalle = "";

	protected ErrorBaseMeddle(String contexto) {
		this.contexto = contexto;
	}

	@Override
	public final String[] patronesRapidos() {
		return new String[] { contexto };
	}

	@Override
	public final void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.consola == null || evento.linea == null) {
			return;
		}
		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	@Override
	public final void verificarPorLinea(Consola consola, String linea, int numeroDeLinea) {
		if (consola == null || linea == null) {
			return;
		}

		String minusc = linea.toLowerCase(Locale.ROOT);
		if (!minusc.contains(contexto.toLowerCase(Locale.ROOT))) {
			return;
		}

		String marcador = marcadorError(minusc);
		if (marcador.isEmpty()) {
			return;
		}

		if (DEPENDENCIAS_FALTANTES.equals(marcador)) {
			int inicio = minusc.indexOf(marcador) + marcador.length();
			String dependencias = linea.substring(inicio).trim();
			if (dependencias.startsWith("[") && dependencias.endsWith("]")) {
				dependencias = dependencias.substring(1, dependencias.length() - 1);
			}
			int separador;
			for (int desde = 0; desde < dependencias.length(); desde = separador + 1) {
				separador = dependencias.indexOf(',', desde);
				if (separador < 0) {
					separador = dependencias.length();
				}
				busqueda.agregarIdLegado(dependencias.substring(desde, separador));
			}
		}
		if (activado) {
			return;
		}
		detalle = extraerDetalle(linea, minusc, marcador);
		enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		activado = true;
	}

	private String marcadorError(String minusc) {
		if (minusc.contains(DEPENDENCIAS_FALTANTES)) {
			return DEPENDENCIAS_FALTANTES;
		}
		if (minusc.contains(CARGA_TWEAK_FALLIDA)) {
			return CARGA_TWEAK_FALLIDA;
		}
		if (minusc.contains(CARGA_TRANSFORMADOR_FALLIDA)) {
			return CARGA_TRANSFORMADOR_FALLIDA;
		}
		if (minusc.contains(INICIALIZACION_TWEAK_FALLIDA)) {
			return INICIALIZACION_TWEAK_FALLIDA;
		}
		return "";
	}

	private String extraerDetalle(String linea, String minusc, String marcador) {
		int inicio = minusc.indexOf(marcador) + marcador.length();
		if (DEPENDENCIAS_FALTANTES.equals(marcador)) {
			String antesDelMarcador = linea.substring(0, minusc.indexOf(marcador));
			int finContexto = antesDelMarcador.lastIndexOf(']');
			String mod = DetalleElementoLoader.extraerPrimerToken(
					antesDelMarcador.substring(finContexto >= 0 ? finContexto + 1 : 0));
			String dependencias = linea.substring(inicio).trim();
			return DetalleElementoLoader.formatear(mod, dependencias);
		}

		String texto = linea.substring(inicio).trim();
		if (INICIALIZACION_TWEAK_FALLIDA.equals(marcador) && texto.toLowerCase(Locale.ROOT).startsWith("class ")) {
			texto = texto.substring("class ".length());
		}
		String clase = DetalleElementoLoader.extraerPrimerToken(texto);
		if (clase.equalsIgnoreCase("null")) {
			return "";
		}
		return DetalleElementoLoader.formatear(clase);
	}

	protected final String detalleYEnlace() {
		return detalle + enlace;
	}

	@Override
	public final boolean activado() {
		return activado;
	}

	@Override
	public final float prioridad() {
		return 1800f;
	}

	@Override
	public final QuickFix solucion() {
		return busqueda.construir(nombre());
	}

	@Override
	public final Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ERROR;
	}

	@Override
	public final String[] ocupaTrazo() {
		return new String[0];
	}
}