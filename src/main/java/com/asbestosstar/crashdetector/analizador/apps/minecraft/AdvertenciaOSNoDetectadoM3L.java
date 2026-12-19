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
 * Detecta cuando M3L no detecta correctamente el sistema operativo.
 *
 * M3L solo reconoce Windows, Mac y Linux. En otros sistemas operativos puede
 * clasificarlos incorrectamente, lo cual puede causar problemas con rutas de
 * directorios o archivos nativos.
 *
 * Esto es una advertencia de baja prioridad porque M3L puede funcionar
 * parcialmente en esos sistemas, pero las rutas pueden ser incorrectas.
 *
 * @ProbadoPor(valor = {
 *     "com.asbestosstar.crashdetector.pruebas.PruebaM3L"
 * }, nota = "Cubre deteccion de OS no detectado en M3L y falsos positivos")
 */
@ProbadoPor(valor = {
		"com.asbestosstar.crashdetector.pruebas.PruebaM3L" },
		nota = "Cubre deteccion de OS no detectado en M3L y falsos positivos")
public class AdvertenciaOSNoDetectadoM3L implements Verificaciones {

	private boolean activado = false;
	private String enlace = "";

	private static final String M3L_CLIENT_INSTALLER = "M3L Client Installer";

	private static final String OS_NAME = "os.name";

	private static final String OS_ETIQUETA = "os:";

	private static final String OS_ASIGNACION = "os=";

	private static final String JAVA_RUNTIME = "java runtime:";

	private static final String JVM_IDENTIFIED_AS = "jvm identified as";

	private static final String OPERATING_SYSTEM = "operating system:";

	private static final String RUNNING_ON = "running on ";

	private static final String[] SISTEMAS_OPERATIVOS_RECONOCIDOS = { "windows", "mac", "linux" };

	@Override
	public String[] patronesRapidos() {
		return new String[] { M3L_CLIENT_INSTALLER, OS_NAME, OS_ETIQUETA, "OS:", OS_ASIGNACION, "OS=", JAVA_RUNTIME,
				"Java runtime:", JVM_IDENTIFIED_AS, "JVM identified as", OPERATING_SYSTEM, "Operating system:",
				RUNNING_ON, "Running on " };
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

		if (lineaContieneSistemaNoReconocido(linea) && lineaContieneM3L(linea)) {
			activar(consola, numeroDeLinea);
		}
	}

	private boolean lineaContieneSistemaNoReconocido(String linea) {
		String lineaLower = linea.toLowerCase(Locale.ROOT);
		boolean esLineaDeSistema = lineaLower.contains(OS_NAME) || lineaLower.contains(OS_ETIQUETA)
				|| lineaLower.contains(OS_ASIGNACION) || lineaLower.contains(JAVA_RUNTIME)
				|| lineaLower.contains(JVM_IDENTIFIED_AS) || lineaLower.contains(OPERATING_SYSTEM)
				|| lineaLower.contains(RUNNING_ON);

		if (!esLineaDeSistema) {
			return false;
		}

		for (String sistemaReconocido : SISTEMAS_OPERATIVOS_RECONOCIDOS) {
			if (lineaLower.contains(sistemaReconocido)) {
				return false;
			}
		}

		return true;
	}

	private boolean lineaContieneM3L(String linea) {
		return linea.toLowerCase(Locale.ROOT).contains(M3L_CLIENT_INSTALLER.toLowerCase(Locale.ROOT));
	}

	private void activar(Consola consola, int numeroDeLinea) {
		this.enlace = consola.agregarErrorALectador(numeroDeLinea, this);
		this.activado = true;
	}

	@Override
	public Verificaciones nueva() {
		return new AdvertenciaOSNoDetectadoM3L();
	}

	@Override
	public boolean activado() {
		return activado;
	}

	@Override
	public float prioridad() {
		return 500f;
	}

	@Override
	public String mensaje() {
		return MonitorDePID.idioma.mensajeAdvertenciaOSNoDetectadoM3L() + this.enlace;
	}

	@Override
	public String nombre() {
		return MonitorDePID.idioma.nombreAdvertenciaOSNoDetectadoM3L();
	}

	@Override
	public QuickFix solucion() {
		return QuickFix.NINGUN;
	}

	@Override
	public Criticalidad nivel_de_criticalidad() {
		return Criticalidad.ADVERTENCIA;
	}

	@Override
	public String[] ocupaTrazo() {
		return new String[0];
	}

	@Override
	public String id() {
		return "advertencia_os_no_detectado_m3l";
	}

	@Override
	public Documento docs() {
		return Documento.builder().doc("es", "minecraft/AdvertenciaOSNoDetectadoM3L.md")
				.doc("en", "minecraft/M3LUnrecognizedOperatingSystemWarning.md").build();
	}
}
