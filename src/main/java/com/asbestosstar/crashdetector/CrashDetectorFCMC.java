package com.asbestosstar.crashdetector;

import java.lang.instrument.Instrumentation;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.asbestosstar.crashdetector.lanzer.servicio.CDProfiler;
import com.asbestosstar.crashdetector.lanzer.servicio.CDSampler;
import com.asbestosstar.crashdetector.lanzer.servicio.CDTracer;
import com.asbestosstar.crashdetector.lanzer.servicio.ServicioCDLauncher;
import com.asbestosstar.crashdetector.controljvm.InstrumentacionCrashDetector;

/**
 * CrashDetectorFCMC
 *
 * Entrada principal del javaagent.
 *
 * - Verifica explícitamente FeatureCreep + JBoss - SOLO entonces carga e invoca
 * CrashDetectorFeatureCreepJBoss - Nunca referencia esa clase si no existen las
 * dependencias
 *
 * Modificación: - CDProfiler y CDSampler solo se registran si NO hay argumentos
 * JPMS
 */
public class CrashDetectorFCMC {

	public static List<ServicioCDLauncher> servicios_cdlauncher = new ArrayList<>();

	/* Clases que DEBEN existir */
	private static final String FC_CLASS = "featurecreep.loader.FCLoaderBasic";

	private static final String JBOSS_CLASS = "org.jboss.modules.ModuleClassLoader";

	/* Bridge (NO se toca si las anteriores no existen) */
	private static final String BRIDGE_CLASS = "com.asbestosstar.crashdetector.CrashDetectorFeatureCreepJBoss";

	public static void premain(String args, Instrumentation instrument) {
		InstrumentacionCrashDetector.establecer(instrument);

		/* ================= CDLauncher ================= */

		if (esModoCDLauncher(args)) {

			// LibreMods.librar(instrument);

			Statics.app_en_cdlauncher = true;
			MonitorDePID.registrarGUISPredeterminado();
			CargadorExtensiones.cargarExtensionesProcesoApp(MonitorDePID.ultimo_mods.toFile());

			boolean hayJPMS = contieneArgumentosJPMS();

			// ================= Bootstrap ClassLoader (solo Java 8) =================
//	        String javaVersion = System.getProperty("java.version");
//	        if (javaVersion.startsWith("1.8.")) {
//	            BootstrapHelper.appendDepsToBootstrap(instrument);
//	        }
//			

			// Siempre permitido
			servicios_cdlauncher.add(new CDTracer());

			// SOLO si no hay JPMS
			if (!hayJPMS) {
				servicios_cdlauncher.add(new CDProfiler());
				servicios_cdlauncher.add(new CDSampler());
			}

			for (ServicioCDLauncher serv : servicios_cdlauncher) {

				String id = serv.id();

				boolean activo = Boolean.getBoolean("crashdetector." + id);

				if (activo) {
					serv.activar(instrument);
				}
			}

			Transformaciones.init();

			instrument.addTransformer(new Transformaciones());

			return;
		}

		/* ========== FeatureCreep + JBoss (estricto) ========== */

		if (existeFeatureCreep() && existeJBossModules()) {
			inicializarFeatureCreep();
		}

		instrument.addTransformer(new Transformaciones());
	}

	/* ===================================================== */
	/* ==================== INTEGRACIÓN ==================== */
	/* ===================================================== */

	/**
	 * Inicializa la lectura de mods FeatureCreep. Los descriptores FC12 se
	 * interpretan en el paquete cargador; aqui solo se obtienen las rutas de mods
	 * a traves del puente, que se invoca por reflexion para que su ausencia nunca
	 * rompa el arranque.
	 */
	private static void inicializarFeatureCreep() {

		try {

			List<Path> paths = rutasFeatureCreep();

			Transformaciones.init();

			CargadoresComun.init(paths, CargadoresComun.CDOrigin.FEATURECREEP);

		} catch (Throwable t) {
			// Fallo silencioso: nunca romper el arranque
		}
	}

	/** El puente histórico es opcional con Forge, NeoForge y los lanzadores vanilla. */
	static List<Path> rutasFeatureCreep() {
		if (claseExiste(FC_CLASS) && existeJBossModules()) {
			try {
				return obtenerPathsDelPuente();
			} catch (ReflectiveOperationException | LinkageError ignorada) {
				// Las dependencias pueden pertenecer a otra capa.
			}
		}
		return java.util.Collections.singletonList(Statics.CARPETA_DE_APP.toPath().resolve("mods"));
	}

	private static List<Path> obtenerPathsDelPuente() throws ReflectiveOperationException {
		Class<?> puente = Class.forName(BRIDGE_CLASS, true, CrashDetectorFCMC.class.getClassLoader());
		List<?> obtenidos = (List<?>) puente.getMethod("obtenerPathsDeMods").invoke(null);
		List<Path> paths = new ArrayList<>();
		for (Object p : obtenidos) {
			paths.add((Path) p);
		}
		return paths;
	}

	/* ===================================================== */
	/* ===================== CHEQUEOS ====================== */
	/* ===================================================== */

	public static boolean existeFeatureCreep() {
		return com.asbestosstar.crashdetector.cargador.CargadorFeatureCreep.estaPresente();
	}

	public static boolean existeJBossModules() {
		return claseExiste(JBOSS_CLASS);
	}

	private static boolean claseExiste(String name) {

		try {
			Class.forName(name, false, CrashDetectorFCMC.class.getClassLoader());
			return true;
		} catch (Throwable t) {
			return false;
		}
	}

	public static boolean esModoCDLauncher(String args) {
		return args != null && args.toLowerCase().contains("cdlauncher");
	}

	public static boolean contieneArgumentosJPMS() {

		RuntimeMXBean mxBean = ManagementFactory.getRuntimeMXBean();

		List<String> inputArgs = mxBean.getInputArguments();

		for (String arg : inputArgs) {

			String lower = arg.toLowerCase();

			if (lower.startsWith("--module-path") || lower.startsWith("--add-opens")
					|| lower.startsWith("--add-exports") || lower.startsWith("--add-reads")
					|| lower.startsWith("--patch-module") || lower.startsWith("--limit-modules")
					|| lower.startsWith("--upgrade-module-path") || lower.startsWith("--add-modules")) {

				return true;
			}
		}

		return false;
	}

}
