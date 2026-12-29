package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Locale;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.EventoDeCoincidencia;
import com.asbestosstar.crashdetector.gui.tipos.docs.Documento;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Detecta cuando ModLoader encuentra una dependencia faltante entre mods.
 *
 * El error típico es:
 * "%s is missing dependency: %s"
 *
 * ModLoader usa un sistema de prioridades (required-before, required-after, etc.)
 * para ordenar los mods. Si un mod declara una dependencia que no está presente,
 * el juego no puede iniciar.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaModLoader"
 * }, nota = "Cubre deteccion de dependencias faltantes en ModLoader y falsos positivos")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaModLoader" },
		nota = "Cubre deteccion de dependencias faltantes en ModLoader y falsos positivos")
public class ErrorDependenciaModuloModLoader implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";
	private final BusquedaDependenciasWaifu busqueda = new BusquedaDependenciasWaifu();

	private static final String MISSING_DEPENDENCY = "is missing dependency";

	@Override
	public String[] patronesRapidos() {
		return new String[] { MISSING_DEPENDENCY, "mod_" };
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
		if (consola == null || linea == null) {
			return;
		}

		String minusculas = linea.toLowerCase(Locale.ROOT);
		int dependencia = minusculas.indexOf(MISSING_DEPENDENCY);
		if (dependencia < 0 || minusculas.lastIndexOf("mod_", dependencia) < 0) {
			return;
		}
		String requerido = minusculas.substring(dependencia + MISSING_DEPENDENCY.length()).trim();
		if (!requerido.contains("mod_")) {
			return;
		}
		if (requerido.startsWith(":")) {
			String id = requerido.substring(1).trim();
			if (id.startsWith("mod_") && id.length() > "mod_".length()) {
				busqueda.agregar(id);
			}
		}
		if (!activado) {
			activar(consola, numeroDeLinea);
		}
	}

	private void activar(Consola consola, int numeroDeLinea) {
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}

	@Override
	public Verificaciones nueva() {
		return new ErrorDependenciaModuloModLoader();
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
		return MonitorDePID.idioma.mensajeErrorDependenciaModuloModLoader() + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreErrorDependenciaModuloModLoader();
	}

	@Override
	public QuickFix solucion() {
		return busqueda.construir(nombre());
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
		return "error_dependencia_modulo_modloader";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/ErrorDependenciaModuloModLoader.md")
				.doc("en", "minecraft/ModLoaderMissingModuleDependency.md").build();
	}
}
