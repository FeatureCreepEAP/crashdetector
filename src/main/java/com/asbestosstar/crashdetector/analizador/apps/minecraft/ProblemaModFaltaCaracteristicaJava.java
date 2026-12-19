package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.LinkedHashSet;
import java.util.Set;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.QuickFix.Builder;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta el aviso del cargador de mods cuando un mod necesita una característica
 * de Java (por ejemplo {@code javaVersion}) que la versión de Java en uso no
 * cumple. El mensaje llega en dos líneas:
 * <ul>
 * <li>{@code Cobblemon (cobblemon) is missing a feature it requires to run}</li>
 * <li>{@code It requires javaVersion 21 or above, and below 21.999999 but 25.0.5 is available}</li>
 * </ul>
 * Todos los valores (nombre del mod, id, característica, versión mínima, máxima y
 * disponible) se extraen de la propia consola: no hay números fijos.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaProblemaModFaltaCaracteristicaJava" },
		nota = "Cubre el aviso del cargador cuando un mod requiere una versión de Java distinta a la disponible")
public class ProblemaModFaltaCaracteristicaJava implements Verificaciones {

	private boolean activado = false;

	private final Set<String> problemasDetectados = new LinkedHashSet<String>();
	private final Set<String> problemasSalida = new LinkedHashSet<String>();

	private static final String FALTA_CARACTERISTICA = "is missing a feature it requires to run";
	private static final String REQUIERE = "It requires ";
	private static final String O_SUPERIOR = " or above, and below ";
	private static final String PERO = " but ";
	private static final String DISPONIBLE = " is available";

	/** Datos de la primera línea, a la espera de la línea que indica el requisito. */
	private String nombreModPendiente = "";
	private String idModPendiente = "";
	private int lineaPendiente = -1;

	@Override
	public String[] patronesRapidos() {
		return new String[] { FALTA_CARACTERISTICA, REQUIERE, O_SUPERIOR + " ", DISPONIBLE };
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

		if (linea.indexOf(FALTA_CARACTERISTICA) >= 0) {
			procesarModAfectado(linea, numero_de_linea);

			// Algunos cargadores imprimen todo en una sola línea.
			if (linea.indexOf(REQUIERE) >= 0) {
				procesarRequisito(consola, linea, numero_de_linea);
			}
			return;
		}

		if (linea.indexOf(REQUIERE) >= 0 && linea.indexOf(DISPONIBLE) >= 0) {
			procesarRequisito(consola, linea, numero_de_linea);
		}
	}

	/**
	 * Extrae el nombre y el id del mod de la línea
	 * {@code Nombre (id) is missing a feature it requires to run}.
	 */
	private void procesarModAfectado(String linea, int numeroDeLinea) {
		int idx = linea.indexOf(FALTA_CARACTERISTICA);
		if (idx <= 0) {
			return;
		}

		String previo = limpiarLineaRapida(linea.substring(0, idx)).trim();
		if (previo.isEmpty()) {
			return;
		}

		int parCierra = previo.lastIndexOf(')');
		int parAbre = parCierra > 0 ? previo.lastIndexOf('(', parCierra) : -1;

		if (parCierra <= 0 || parAbre <= 0 || parCierra <= parAbre + 1) {
			return;
		}

		String idMod = previo.substring(parAbre + 1, parCierra).trim();
		String nombre = previo.substring(0, parAbre).trim();

		int corte = ultimoSeparadorDePrefijo(nombre);
		if (corte >= 0) {
			nombre = nombre.substring(corte + 1).trim();
		}

		if (nombre.isEmpty() || idMod.isEmpty()) {
			return;
		}

		nombreModPendiente = nombre;
		idModPendiente = idMod;
		lineaPendiente = numeroDeLinea;
	}

	/**
	 * Posición del último separador de prefijo de registro (por ejemplo el
	 * {@code ]:} de {@code [main/ERROR]: }) dentro del nombre capturado.
	 */
	private static int ultimoSeparadorDePrefijo(String texto) {
		return Math.max(texto.lastIndexOf(']'), Math.max(texto.lastIndexOf(':'), texto.lastIndexOf('>')));
	}

	/**
	 * Interpreta la línea
	 * {@code It requires <caracteristica> <minimo> or above, and below <maximo> but <actual> is available}.
	 */
	private void procesarRequisito(Consola consola, String linea, int numeroDeLinea) {
		String lineaLimpia = limpiarLineaRapida(linea);

		int idxRequiere = lineaLimpia.indexOf(REQUIERE);
		if (idxRequiere < 0) {
			return;
		}

		int inicioRequisito = idxRequiere + REQUIERE.length();
		int idxO = lineaLimpia.indexOf(" or above, and below ", inicioRequisito);
		if (idxO <= inicioRequisito) {
			return;
		}

		int idxPero = lineaLimpia.indexOf(PERO, idxO);
		if (idxPero < 0) {
			return;
		}

		int idxDisponible = lineaLimpia.indexOf(DISPONIBLE, idxPero);
		if (idxDisponible <= idxPero) {
			return;
		}

		String requisito = lineaLimpia.substring(inicioRequisito, idxO).trim();
		if (requisito.isEmpty()) {
			return;
		}

		// El nombre de la característica no lleva espacios: "javaVersion 21".
		int espacio = requisito.lastIndexOf(' ');
		if (espacio <= 0) {
			return;
		}

		String caracteristica = requisito.substring(0, espacio).trim();
		String minimo = requisito.substring(espacio + 1).trim();
		String maximo = lineaLimpia.substring(idxO + " or above, and below ".length(), idxPero).trim();
		String actual = lineaLimpia.substring(idxPero + PERO.length(), idxDisponible).trim();

		if (caracteristica.isEmpty() || minimo.isEmpty() || maximo.isEmpty() || actual.isEmpty()) {
			return;
		}

		if (nombreModPendiente.isEmpty() || idModPendiente.isEmpty()) {
			// Sin la línea previa del mod no se puede informar con precisión.
			return;
		}

		int lineaDelMod = lineaPendiente >= 0 ? lineaPendiente : numeroDeLinea;

		registrarProblema(consola, lineaDelMod, MonitorDePID.idioma.problemaModFaltaCaracteristicaJava(
				nombreModPendiente, idModPendiente, caracteristica, minimo, maximo, actual));

		nombreModPendiente = "";
		idModPendiente = "";
		lineaPendiente = -1;
	}

	private static String limpiarLineaRapida(String s) {
		if (s == null || s.isEmpty()) {
			return "";
		}

		StringBuilder sb = new StringBuilder(s.length());
		boolean espacioPrevio = false;

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			if (c == '\u00A7') {
				if (i + 1 < s.length()) {
					i++;
				}
				continue;
			}

			if (c == '\uFFFD') {
				if (i + 1 < s.length()) {
					i++;
				}
				continue;
			}

			if (c == '∙') {
				c = '.';
			} else if (c == '’' || c == '‘') {
				c = '\'';
			} else if (c == '“' || c == '”') {
				c = '"';
			}

			if (Character.isWhitespace(c)) {
				if (!espacioPrevio && sb.length() > 0) {
					sb.append(' ');
					espacioPrevio = true;
				}
			} else {
				sb.append(c);
				espacioPrevio = false;
			}
		}

		int len = sb.length();
		if (len > 0 && sb.charAt(len - 1) == ' ') {
			sb.setLength(len - 1);
		}

		return sb.toString();
	}

	private void registrarProblema(Consola consola, int linea, String problema) {
		if (!problemasDetectados.add(problema)) {
			return;
		}

		activado = true;

		String enlace = consola.agregarErrorALectador(linea, this);
		problemasSalida.add(problema + " " + enlace);
	}

	@Override
	public Verificaciones nueva() {
		return new ProblemaModFaltaCaracteristicaJava();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 1090.0f;
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ERROR;
	}

	@Override
	public String mensaje() {
		if (problemasSalida.isEmpty()) {
			CrashDetectorLogger.log("No problemas");
			return "";
		}

		StringBuilder sb = new StringBuilder();

		for (String p : problemasSalida) {
			sb.append(" - ").append(p).append(Verificaciones.nl_html);
		}

		return sb.toString().trim();
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreProblemaModFaltaCaracteristicaJava();
	}

	@Override
	public QuickFix solucion() {
		Builder builder = new QuickFix.Builder(nombre());

		for (String problema : problemasDetectados) {
			builder.agregarEtiqueta(problema);
		}

		return builder.construir();
	}

	@Override
	public String id() {
		return "mod_falta_caracteristica_java";
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ProblemaModFaltaCaracteristicaJava.md")
				.doc("en", "minecraft/ModMissingJavaFeatureIssue.md").build();
	}

}
