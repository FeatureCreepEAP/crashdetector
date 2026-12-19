package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaErrorCargaFuncionDatapack" },
		nota = "Cubre fallos genéricos al cargar funciones de datapacks")
public class ErrorCargaFuncionDatapack implements Verificaciones {

	private static final String ERROR_CARGA_FUNCION = "Failed to load function";
	private final Map<String, String> enlacesPorFuncion = new LinkedHashMap<>();
	private boolean activado;

	@Override
	public String[] patronesRapidos() {
		return new String[] { ERROR_CARGA_FUNCION };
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
		if (linea == null) {
			return;
		}

		String lower = linea.toLowerCase(Locale.ROOT);
		int inicio = lower.indexOf(ERROR_CARGA_FUNCION.toLowerCase(Locale.ROOT));
		if (inicio < 0) {
			return;
		}

		inicio += ERROR_CARGA_FUNCION.length();
		while (inicio < linea.length() && Character.isWhitespace(linea.charAt(inicio))) {
			inicio++;
		}
		int fin = inicio;
		while (fin < linea.length() && esCaracterDeIdentificador(linea.charAt(fin))) {
			fin++;
		}

		String funcion = fin > inicio ? linea.substring(inicio, fin) : "";
		String clave = funcion.isEmpty() ? "?" : funcion;
		if (!enlacesPorFuncion.containsKey(clave)) {
			String enlace = consola == null ? "" : consola.agregarErrorALectador(numero_de_linea, this);
			enlacesPorFuncion.put(clave, enlace);
		}
		activado = true;
	}

	private boolean esCaracterDeIdentificador(char caracter) {
		return caracter >= 'a' && caracter <= 'z' || caracter >= 'A' && caracter <= 'Z'
				|| caracter >= '0' && caracter <= '9' || caracter == '_' || caracter == '-' || caracter == '.'
				|| caracter == ':' || caracter == '/';
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorCargaFuncionDatapack();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 300.0f; // Aviso no bloqueante, por debajo de errores que impiden iniciar.
	}

	@Override
	public String mensaje() {
		if (!activado) {
			return "";
		}

		StringBuilder mensaje = new StringBuilder();
		for (Map.Entry<String, String> entrada : enlacesPorFuncion.entrySet()) {
			if (mensaje.length() > 0) {
				mensaje.append(Verificaciones.nl_html);
			}
			String funcion = "?".equals(entrada.getKey()) ? "" : entrada.getKey();
			mensaje.append(MonitorDePID.idioma.mensajeErrorCargaFuncionDatapack(funcion));
			if (entrada.getValue() != null && !entrada.getValue().isEmpty()) {
				mensaje.append(" ").append(entrada.getValue());
			}
		}
		return mensaje.toString();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorCargaFuncionDatapack();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public String id() {
		return "error_carga_funcion_datapack";
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ADVERTENCIA;
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorCargaFuncionDatapack.md")
				.doc("en", "minecraft/DatapackFunctionLoadingError.md").build();
	}
}