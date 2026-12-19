package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.QuickFix.Builder;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Clase que detecta mods incompatibles en Fabric. Gracias a Aternos porque esta
 * es una implementacion de su codex:
 * https://github.com/aternosorg/codex-minecraft
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaProblemaModIncompatibleFabric" },
		nota = "Cubre la resolución de incompatibilidades Fabric con IDs de mod entre paréntesis")
public class ProblemaModIncompatibleFabric implements Verificaciones {

	private boolean activado = false;
	private final List<DatosModsIncompatibles> incompatibilidades = new ArrayList<>();
	private final Set<String> modsIncompatibles = new LinkedHashSet<>();

	private static final String TEXTO_MOD = "Mod ";
	private static final String TEXTO_INCOMPATIBLE = " is incompatible";
	private static final String TEXTO_CONFLICTS = " conflicts";
	private static final String TEXTO_WITH = " with ";
	private static final String TEXTO_OF = " of ";
	private static final String TEXTO_OF_MOD = " of mod ";

	@Override
	public String[] patronesRapidos() {
		return new String[] { TEXTO_INCOMPATIBLE, TEXTO_CONFLICTS, TEXTO_WITH, TEXTO_OF_MOD };
	}

	@Override
	public void verificarCoincidencia(EventoDeCoincidencia evento) {
		if (evento == null || evento.linea == null) {
			return;
		}

		verificarPorLinea(evento.consola, evento.linea, evento.numeroDeLinea);
	}

	/**
	 * Verificacion por linea.
	 *
	 * Aquí se detectan los mods exactos y se guarda el enlace a la linea.
	 */
	@Override
	public void verificarPorLinea(Consola consola, String linea, int numero_de_linea) {
		if (linea == null) {
			return;
		}

		DatosModsIncompatibles datos = extraerModsIncompatiblesDeLinea(linea);

		if (datos != null && agregarIncompatibilidad(datos, consola, numero_de_linea)) {
			activado = true;
		}
	}

	private boolean agregarIncompatibilidad(DatosModsIncompatibles datos, Consola consola, int numero_de_linea) {
		for (DatosModsIncompatibles existente : incompatibilidades) {
			if (existente.primerMod.equals(datos.primerMod) && existente.segundoMod.equals(datos.segundoMod)) {
				return false;
			}
		}

		String enlace = consola == null ? "" : consola.agregarErrorALectador(numero_de_linea, this);
		incompatibilidades.add(new DatosModsIncompatibles(datos.primerMod, datos.segundoMod, enlace));
		modsIncompatibles.add(datos.primerMod);
		modsIncompatibles.add(datos.segundoMod);
		return true;
	}

	private boolean lineaContieneIndicioIncompatibilidadFabric(String linea) {
		return linea.contains(TEXTO_INCOMPATIBLE) || linea.contains(TEXTO_CONFLICTS) || linea.contains(TEXTO_WITH)
				|| linea.contains(TEXTO_OF_MOD);
	}

	/**
	 * Busca una linea tipo:
	 *
	 * - Mod primer_mod ... is incompatible with ... of segundo_mod - Mod primer_mod
	 * ... conflicts with ... of mod segundo_mod
	 *
	 * Sin Pattern/Matcher.
	 */
	private DatosModsIncompatibles extraerModsIncompatiblesDeLinea(String linea) {
		int inicioMod = indexOfModDespuesDeGuion(linea, 0);

		if (inicioMod < 0) {
			return null;
		}

		int inicioPrimerMod = inicioMod + TEXTO_MOD.length();
		String candidatoPrimerMod = extraerModId(linea, inicioPrimerMod);

		if (!esModIdValido(candidatoPrimerMod)) {
			return null;
		}

		int indiceIncompatible = indexOfIgnoreCase(linea, TEXTO_INCOMPATIBLE, inicioPrimerMod);
		int indiceConflicts = indexOfIgnoreCase(linea, TEXTO_CONFLICTS, inicioPrimerMod);

		int indiceTipoError = elegirIndiceMasTemprano(indiceIncompatible, indiceConflicts);

		if (indiceTipoError < 0) {
			return null;
		}

		int indiceWith = indexOfIgnoreCase(linea, TEXTO_WITH, indiceTipoError);

		if (indiceWith < 0) {
			return null;
		}

		String candidatoSegundoMod = extraerSegundoMod(linea, indiceWith + TEXTO_WITH.length());

		if (esModIdValido(candidatoPrimerMod) && esModIdValido(candidatoSegundoMod)) {
			return new DatosModsIncompatibles(candidatoPrimerMod, candidatoSegundoMod, "");
		}

		return null;
	}

	private String extraerModId(String texto, int inicio) {
		while (inicio < texto.length() && Character.isWhitespace(texto.charAt(inicio))) {
			inicio++;
		}

		if (inicio >= texto.length()) {
			return null;
		}

		char comilla = texto.charAt(inicio);
		if (comilla == '\'' || comilla == '"') {
			int finNombre = texto.indexOf(comilla, inicio + 1);
			if (finNombre < 0) {
				return null;
			}

			int inicioId = finNombre + 1;
			while (inicioId < texto.length() && Character.isWhitespace(texto.charAt(inicioId))) {
				inicioId++;
			}
			if (inicioId >= texto.length() || texto.charAt(inicioId) != '(') {
				return null;
			}

			int finId = texto.indexOf(')', inicioId + 1);
			if (finId <= inicioId + 1) {
				return null;
			}
			return texto.substring(inicioId + 1, finId).trim();
		}

		int fin = leerFinModId(texto, inicio);
		return fin > inicio ? texto.substring(inicio, fin).trim() : null;
	}

	/**
	 * Encuentra el texto "Mod " que aparece después de un guion de lista.
	 *
	 * Acepta: - Mod example ... - Mod example ...
	 */
	private int indexOfModDespuesDeGuion(String texto, int desde) {
		int indice = desde;

		while (indice < texto.length()) {
			int guion = texto.indexOf('-', indice);

			if (guion < 0) {
				return -1;
			}

			int i = guion + 1;

			while (i < texto.length() && Character.isWhitespace(texto.charAt(i))) {
				i++;
			}

			if (empiezaConIgnoreCase(texto, i, TEXTO_MOD)) {
				return i;
			}

			indice = guion + 1;
		}

		return -1;
	}

	/**
	 * Extrae el segundo mod después de "with ... of segundo_mod" o "with ... of mod
	 * segundo_mod".
	 */
	private String extraerSegundoMod(String texto, int desde) {
		int indiceOfMod = indexOfIgnoreCase(texto, TEXTO_OF_MOD, desde);
		int indiceOf = indexOfIgnoreCase(texto, TEXTO_OF, desde);

		int inicioSegundoMod;

		if (indiceOfMod >= 0) {
			inicioSegundoMod = indiceOfMod + TEXTO_OF_MOD.length();
		} else if (indiceOf >= 0) {
			inicioSegundoMod = indiceOf + TEXTO_OF.length();
		} else {
			return null;
		}

		while (inicioSegundoMod < texto.length() && Character.isWhitespace(texto.charAt(inicioSegundoMod))) {
			inicioSegundoMod++;
		}

		return extraerModId(texto, inicioSegundoMod);
	}

	/**
	 * Lee el final de un modid.
	 *
	 * El patron original aceptaba: letras, numeros, guion bajo, guion, punto.
	 */
	private int leerFinModId(String texto, int inicio) {
		int i = inicio;

		while (i < texto.length()) {
			char c = texto.charAt(i);

			if (esCaracterModId(c)) {
				i++;
			} else {
				break;
			}
		}

		return i;
	}

	private boolean esModIdValido(String modId) {
		if (modId == null || modId.isEmpty()) {
			return false;
		}

		for (int i = 0; i < modId.length(); i++) {
			if (!esCaracterModId(modId.charAt(i))) {
				return false;
			}
		}

		return true;
	}

	private boolean esCaracterModId(char c) {
		return Character.isLetterOrDigit(c) || c == '_' || c == '-' || c == '.';
	}

	private int elegirIndiceMasTemprano(int a, int b) {
		if (a < 0) {
			return b;
		}

		if (b < 0) {
			return a;
		}

		return Math.min(a, b);
	}

	private boolean empiezaConIgnoreCase(String texto, int inicio, String buscar) {
		if (texto == null || buscar == null) {
			return false;
		}

		if (inicio < 0 || inicio + buscar.length() > texto.length()) {
			return false;
		}

		return coincideAsciiIgnoreCase(texto, inicio, buscar);
	}

	private int indexOfIgnoreCase(String texto, String buscar, int desde) {
		if (texto == null || buscar == null) {
			return -1;
		}

		if (desde < 0) {
			desde = 0;
		}

		int largoTexto = texto.length();
		int largoBuscar = buscar.length();

		if (largoBuscar == 0) {
			return desde;
		}

		if (largoBuscar > largoTexto || desde >= largoTexto) {
			return -1;
		}

		int limite = largoTexto - largoBuscar;
		char primero = buscar.charAt(0);
		char primeroAlt = cambiarCasoAscii(primero);

		for (int i = desde; i <= limite; i++) {
			char actual = texto.charAt(i);

			if (actual != primero && actual != primeroAlt) {
				continue;
			}

			if (coincideAsciiIgnoreCase(texto, i, buscar)) {
				return i;
			}
		}

		return -1;
	}

	private boolean coincideAsciiIgnoreCase(String texto, int inicio, String buscar) {
		for (int i = 0; i < buscar.length(); i++) {
			char a = texto.charAt(inicio + i);
			char b = buscar.charAt(i);

			if (a == b) {
				continue;
			}

			if (a != cambiarCasoAscii(b)) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Cambia mayúscula/minúscula solo para ASCII A-Z / a-z.
	 */
	private char cambiarCasoAscii(char c) {
		if (c >= 'A' && c <= 'Z') {
			return (char) (c + 32);
		}

		if (c >= 'a' && c <= 'z') {
			return (char) (c - 32);
		}

		return c;
	}

	private static class DatosModsIncompatibles {
		private final String primerMod;
		private final String segundoMod;
		private final String enlace;

		private DatosModsIncompatibles(String primerMod, String segundoMod, String enlace) {
			this.primerMod = primerMod;
			this.segundoMod = segundoMod;
			this.enlace = enlace;
		}
	}

	/**
	 * Crea una nueva instancia del verificador.
	 */
	@Override
	public Verificaciones nueva() {
		return new ProblemaModIncompatibleFabric();
	}

	/**
	 * Indica si el problema fue detectado.
	 */
	@Override
	public boolean activado() {
		return activado;
	}

	/**
	 * Prioridad del problema.
	 */
	@Override
	public float prioridad() {
		return 900.0f;
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.FATAL;
	}

	/**
	 * Devuelve el mensaje de error almacenado.
	 */
	@Override
	public String mensaje() {
		StringBuilder mensaje = new StringBuilder();
		for (DatosModsIncompatibles incompatibilidad : incompatibilidades) {
			if (mensaje.length() > 0) {
				mensaje.append(Verificaciones.nl_html);
			}
			mensaje.append(MonitorDePID.idioma.mensajeModIncompatible(incompatibilidad.primerMod,
					incompatibilidad.segundoMod));
			if (!incompatibilidad.enlace.isEmpty()) {
				mensaje.append(Verificaciones.nl_html).append(incompatibilidad.enlace);
			}
		}
		return mensaje.toString();
	}

	/**
	 * Devuelve el nombre del problema para mostrar en la interfaz.
	 */
	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreProblemaModIncompatibleFabric();
	}

	/**
	 * Devuelve las soluciones posibles para este problema.
	 */
	@Override
	public QuickFix solucion() {
		Builder builder = new Builder(nombre());
		for (String modId : modsIncompatibles) {
			builder.agregarEtiqueta(MonitorDePID.idioma.solucionEliminarMod(modId));
		}
		return builder.construir();
	}

	@Override
	public String id() {
		return "mod_incompatible_fabric";
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ProblemaModIncompatibleFabric.md")
				.doc("en", "minecraft/FabricModIncompatibilityIssue.md").build();
	}

}