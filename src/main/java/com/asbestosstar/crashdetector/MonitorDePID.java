package com.asbestosstar.crashdetector;

import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.management.ManagementFactory;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.asbestosstar.crashdetector.analizador.Analizador;
import com.asbestosstar.crashdetector.analizador.VerificacionDeStackTrace;
import com.asbestosstar.crashdetector.analizador.Verificaciones;
import com.asbestosstar.crashdetector.analizador.rapido.MotorAnalisisMultinucleo;
import com.asbestosstar.crashdetector.bajo.hw.cpu.ibmz.ZiipInit;
import com.asbestosstar.crashdetector.bajo.hw.cpu.power.PowerNxInit;
import com.asbestosstar.crashdetector.bajo.hw.cpu.sparc.DaxInit;
import com.asbestosstar.crashdetector.bajo.hw.cpu.sparc.UmemInit;
import com.asbestosstar.crashdetector.bajo.vectorapi.VectorAPIInit;
import com.asbestosstar.crashdetector.buscar.Buscador;
import com.asbestosstar.crashdetector.buscarparajava.BuscarParaJava8Unix;
import com.asbestosstar.crashdetector.buscarparajava.BuscarParaJava8Windows;
import com.asbestosstar.crashdetector.canario.CanarioDeOrdenJudicial;
import com.asbestosstar.crashdetector.canario.pordefecto.CDInformesAsbestosstarEgoismJPCanario;
import com.asbestosstar.crashdetector.canario.pordefecto.CDPasteAsbestosstarEgoismJPCanario;
import com.asbestosstar.crashdetector.config.ConfigBoolean;
import com.asbestosstar.crashdetector.config.ConfigString;
import com.asbestosstar.crashdetector.detectorlanzer.DetectorLanzer;
import com.asbestosstar.crashdetector.dto.modpack.CopiaDeSeguridadDeArchivos;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.gui.tipos.actualizador.ActualizadorModsMiwa;
import com.asbestosstar.crashdetector.gui.tipos.antimanipulacion.AntiManipulacionGUIPanko;
import com.asbestosstar.crashdetector.gui.tipos.aplic.ActaDeProteccionDelIdiomaCulturalDePyongyangGUIKimJongUn;
import com.asbestosstar.crashdetector.gui.tipos.arbol.ArbolDeModsGUIHamu;
import com.asbestosstar.crashdetector.gui.tipos.bittorrent.BitTorrentGUIHolostarsEN;
import com.asbestosstar.crashdetector.gui.tipos.canario.CanarioDeOrdenJudicialGUI1984;
import com.asbestosstar.crashdetector.gui.tipos.cdlauncher.CDLauncherGUISaliorMoon;
import com.asbestosstar.crashdetector.gui.tipos.cdpaste.CDPasteHistorialGUIWilhelmiaFrost;
import com.asbestosstar.crashdetector.gui.tipos.cfr.BuscarParaCFR;
import com.asbestosstar.crashdetector.gui.tipos.cfr.CfrSakuraRiddle;
import com.asbestosstar.crashdetector.gui.tipos.compartir.DialogoCompartirLegacy;
import com.asbestosstar.crashdetector.gui.tipos.compartir.DialogoCompartirMomoseNina;
import com.asbestosstar.crashdetector.gui.tipos.compartir.DialogoCompartirPrimitiva;
import com.asbestosstar.crashdetector.gui.tipos.compartir_instancia.CompartirInstanciaIkeEveland;
import com.asbestosstar.crashdetector.gui.tipos.compartir_instancia.CompartirInstanciaLegacy;
import com.asbestosstar.crashdetector.gui.tipos.config.ConfigPanelEstiloTL;
import com.asbestosstar.crashdetector.gui.tipos.configmods.ConfigsModsGUIYunenoms;
import com.asbestosstar.crashdetector.gui.tipos.consola.ConsolaDesarrolladorGUI;
import com.asbestosstar.crashdetector.gui.tipos.consola.ConsolaDesarrolladorGUITL;
import com.asbestosstar.crashdetector.gui.tipos.corpo.CorpoSAO;
import com.asbestosstar.crashdetector.gui.tipos.correo.LectorDeCorreoIkeEveland;
import com.asbestosstar.crashdetector.gui.tipos.correo.LectorDeCorreoNetscape;
import com.asbestosstar.crashdetector.gui.tipos.depmap.MapaDeDependenciasGUINimu;
import com.asbestosstar.crashdetector.gui.tipos.deshablicarverificaciones.DeshabilitarVerificacionesAmaneKanata;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosMinimalista;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosStudyJuche;
import com.asbestosstar.crashdetector.gui.tipos.editor.EditorCodiceGUIIronMouse;
import com.asbestosstar.crashdetector.gui.tipos.editor_plantilla.EditorPlantillaModioNoche;
import com.asbestosstar.crashdetector.gui.tipos.editor_plantilla.EditorPlantillaPredeterminado;
import com.asbestosstar.crashdetector.gui.tipos.editorgui.CDSkinCape;
import com.asbestosstar.crashdetector.gui.tipos.escanernube.EscanerNubeParallelArtistProject;
import com.asbestosstar.crashdetector.gui.tipos.generador_parches.GeneradorParchesJKT48V;
import com.asbestosstar.crashdetector.gui.tipos.gpu.GPUFixOptimusPrime;
import com.asbestosstar.crashdetector.gui.tipos.grepr.BusquedaGUISaliorMoon;
import com.asbestosstar.crashdetector.gui.tipos.guard.GuardiaSketchyVT;
import com.asbestosstar.crashdetector.gui.tipos.heapdump.VisorHeapDumpIranFifa;
import com.asbestosstar.crashdetector.gui.tipos.historia.ClioOfficeGUI;
import com.asbestosstar.crashdetector.gui.tipos.historia.HistoriaModsGUILegacy;
import com.asbestosstar.crashdetector.gui.tipos.ia.IAGUILuotianyi;
import com.asbestosstar.crashdetector.gui.tipos.waifu.NeoForgeWaifuGUISinMascota;
import com.asbestosstar.crashdetector.gui.tipos.importador.DialogoConflictoImportacionYumeiriReyu;
import com.asbestosstar.crashdetector.gui.tipos.importador.ImportadorModpackMausleepsVT;
import com.asbestosstar.crashdetector.gui.tipos.jgit.BuscarParaJGit;
import com.asbestosstar.crashdetector.gui.tipos.jgit.JGitAutoCommit;
import com.asbestosstar.crashdetector.gui.tipos.jgit.JGitHubIzzy;
import com.asbestosstar.crashdetector.gui.tipos.jgit.avanzado.ClienteGitAvanzadoWendyMizumi;
import com.asbestosstar.crashdetector.gui.tipos.lanzeresbuenos.LanzerBuenoGUIMaidMint;
import com.asbestosstar.crashdetector.gui.tipos.lanzeresmalos.LanzerMaloGUISylentBell;
import com.asbestosstar.crashdetector.gui.tipos.lectador.LectadorDeConsolasHoloTalk;
import com.asbestosstar.crashdetector.gui.tipos.lectador.LectadorDeConsolasMinimalista;
import com.asbestosstar.crashdetector.gui.tipos.lfpdppp.LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos;
import com.asbestosstar.crashdetector.gui.tipos.mclogs.MCLogsHistorialGUIDoodleBob;
import com.asbestosstar.crashdetector.gui.tipos.mcp.McpGUIMotherV3;
import com.asbestosstar.crashdetector.gui.tipos.mcreator.EscanerMCreatorGUIRosemiLoveLock;
import com.asbestosstar.crashdetector.gui.tipos.migrador.MigradorLegacySamekoSaba;
import com.asbestosstar.crashdetector.gui.tipos.miranda.DerechosPiratasGUIOnePiece;
import com.asbestosstar.crashdetector.gui.tipos.mixins.MixinsGUIChiarru;
import com.asbestosstar.crashdetector.gui.tipos.modapi.CDModsEstiloTL;
import com.asbestosstar.crashdetector.gui.tipos.modsbuenas.ModsBuenasGUIReiBubbles;
import com.asbestosstar.crashdetector.gui.tipos.modsmalas.GUIModsMalasRimaEvenstar;
import com.asbestosstar.crashdetector.gui.tipos.no_registro_lanzador.NoRegistroDeLauncherVShojo;
import com.asbestosstar.crashdetector.gui.tipos.no_registro_lanzador.NoRegistroLanzadorGUI;
import com.asbestosstar.crashdetector.gui.tipos.principal.PrincipalGUI;
import com.asbestosstar.crashdetector.gui.tipos.principal.PrincipalGUICentroSoporte;
import com.asbestosstar.crashdetector.gui.tipos.principal.PrincipalGUIEstiloLanzer;
import com.asbestosstar.crashdetector.gui.tipos.principal.PrincipalGUIPrimitiva;
import com.asbestosstar.crashdetector.gui.tipos.profiler.ProfilerGUIMinaly;
import com.asbestosstar.crashdetector.gui.tipos.quickfix.ElementoQuickFixDemonSlayers;
import com.asbestosstar.crashdetector.gui.tipos.quickfix.PanelQuickFixDemonSlayers;
import com.asbestosstar.crashdetector.gui.tipos.rendimiento.AdministradorDeRendimientoNightcore;
import com.asbestosstar.crashdetector.gui.tipos.sampler.SamplerGUIEineLotta;
import com.asbestosstar.crashdetector.gui.tipos.scriptide.ScriptIDEGUINiwaJPlus;
import com.asbestosstar.crashdetector.gui.tipos.transferidor_clases.TransferidorClasesEonOfStars;

import com.asbestosstar.crashdetector.gui.tipos.hardware.PoliticaHardwareGUIVallure;

import com.asbestosstar.crashdetector.gui.tipos.busquedabinaria.BusquedaBinariaModsGUIAnyaNyabyss;
import com.asbestosstar.crashdetector.gui.tipos.universalator.UniversalatorGUIJellyStara;

public class MonitorDePID {

	public static final String mensaje_de_registro_lanzer_completo = "Puedes ignorar esta linea, solo es para CrashDetector, este mensaje es siempre en espanol";
	public static File ArchivoDeCodigoError0 = Statics.carpeta.resolve("ArchivoDeCodigoError0").toFile();
	public static Path ultimo_mods = Statics.carpeta.resolve("ultima_mods");
	// public static Path viajo_ultima_mods = carpeta.resolve("viajo_ultima_mods");
	public static List<Consola> consolas = new ArrayList<Consola>();
	public static OutputStream flujoHaciaMonitor;
	public static boolean enStreamingMode = false;

	/**
	 * Cuando es true, la ejecución fue solicitada desde CLI, nube, contenedores o
	 * Ansible. El monitor se ejecuta en modo headless, analiza inmediatamente y
	 * devuelve por stdout la ruta final guardada en {@link #local}.
	 */
	private static volatile boolean devolverResultadoCLI = false;

	/** Códigos públicos del transporte CLI, independientes de la fachada app. */
	public static final int CODIGO_EXITO = 0;
	public static final int CODIGO_ENTRADA_INVALIDA = 2;
	public static final int CODIGO_FALLO_MONITOR = 3;
	public static final int CODIGO_INFORME_INVALIDO = 4;

	private static volatile int codigoSalidaCLI = CODIGO_EXITO;

	public static int obtenerCodigoSalidaCLI() {
		return codigoSalidaCLI;
	}

	public static void restablecerCodigoSalidaCLI() {
		codigoSalidaCLI = CODIGO_EXITO;
	}

	/** Conserva solo los códigos públicos conocidos del transporte CLI. */
	public static void marcarFalloMonitor(int codigo) {
		if (codigo == CODIGO_ENTRADA_INVALIDA || codigo == CODIGO_FALLO_MONITOR
				|| codigo == CODIGO_INFORME_INVALIDO) {
			codigoSalidaCLI = codigo;
		} else {
			codigoSalidaCLI = CODIGO_FALLO_MONITOR;
		}
	}

	/** Compatibilidad para rutas que solo comunican un fallo del monitor. */
	public static void marcarFalloMonitor() {
		marcarFalloMonitor(CODIGO_FALLO_MONITOR);
	}

	private static final List<String> archivosLogCLI = new ArrayList<String>();
	private static final List<String> archivosLogTextoTemporalesCLI = new ArrayList<String>();
	private static final List<String> archivosMarkdownCLI = new ArrayList<String>();

	private static final String CARPETA_LOGS_TEXTO_CLI = "logs_cli_temporales";
	private static final String PREFIJO_LOG_TEXTO_CLI = "log-texto-cli-";
	private static final String CARPETA_JARS_TEMPORALES_WINDOWS = "temp_jars";

	/**
	 * Referencia al hilo que ejecuta el análisis en vivo (streaming). Puede ser
	 * null si el análisis en vivo nunca arrancó.
	 */
	public static volatile Thread hiloAnalisisEnVivo = null;

	/**
	 * Latch que se libera cuando el hilo de análisis en vivo termina (ya sea por
	 * EOF del stream o por excepción).
	 */
	public static volatile CountDownLatch latchAnalisisEnVivo = null;

	/**
	 * Bandera volátil que indica si el análisis en vivo ya terminó. Útil para
	 * inspección rápida sin bloquearse en el latch.
	 */
	public static volatile boolean analisisEnVivoFinalizado = true;

	/**
	 * Bandera estática activada por el argumento --idemode en CLI. Sobreescribe la
	 * configuración para evitar la escritura de cd_launcherlog.
	 */
	public static boolean forzarIdeMode = false;

	public static final ConfigBoolean ANALISIS_EN_VIVO = ConfigBoolean.de("analisis_en_vivo", true);
	public static String nl = System.lineSeparator();

	/**
	 * Idioma efectivo actual del proceso.
	 *
	 * Ojo: debe recalcularse al menos dos veces: - antes de inicializar la API de
	 * extensiones - despues de inicializar la API de extensiones
	 *
	 * Asi los mensajes tempranos siguen funcionando y luego entran los overrides.
	 */
	public static Idioma idioma = inicializarIdiomaTemprano();

	public static String local;
	public static String enlace;
	public static long pid;
	public static boolean resultados = false;
	public static boolean consola_de_launcher_inyectado = false;
	public static StringBuilder contenidoInforme;
	public static Analizador analizador = new Analizador();
	public static Object consola_des = null;

	/**
	 * Es diferente en el process diferente
	 */
	public static Instant utc = Instant.now();
	public static PrincipalGUI gui_principal_activo;

	public static void main(String[] args) {
		registrarGUISPredeterminado();
		DetectorLanzer.registrarLanzeresDefectos();

		if (args == null) {
			args = new String[0];
		}

		if (args.length > 0 && "--monitor".equalsIgnoreCase(args[0])) {
			if (args.length < 2) {
				System.err.println("Error interno: falta el PID después de --monitor.");
					salirMonitorCLI(3);
				return;
			}

			long pidMonitor;
			try {
				pidMonitor = Long.parseLong(args[1]);
			} catch (NumberFormatException e) {
				System.err.println("Error: PID no válido: " + args[1]);
					salirMonitorCLI(3);
				return;
			}

			if (!configurarProcesoMonitorDesdeCLI(args, 2)) {
					 salirMonitorCLI(2);
					 return;
			}

			monitor_proceso(pidMonitor);
			if (devolverResultadoCLI && codigoSalidaCLI != 0) {
				System.exit(codigoSalidaCLI);
			}
			return;
		}

		ArchivoDeCodigoError0.delete();

		String mods = "";
		if (ultimo_mods.toFile().exists()) {
			try {
				mods = leer_archivo(ultimo_mods);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		File html = Statics.carpeta.resolve("pantilla.htm").toFile();
		copiarACarpetaDesdeJar("/pantilla.htm", html);

		File corredoruma = Statics.carpeta.resolve("corredoruma.htm").toFile();
		copiarACarpetaDesdeJar("/corredoruma.htm", corredoruma);

		copiarACarpetaDesdeJar("/imagenes/jkt48v.png", Statics.carpeta.resolve("imagenes/jkt48v.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/eon_of_stars.png",
				Statics.carpeta.resolve("imagenes/eon_of_stars.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/gura.png", Statics.carpeta.resolve("imagenes/gura.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/clio.png", Statics.carpeta.resolve("imagenes/clio.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/hamu.png", Statics.carpeta.resolve("imagenes/hamu.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/nanashi_mumei.png",
				Statics.carpeta.resolve("imagenes/nanashi_mumei.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/shion.png", Statics.carpeta.resolve("imagenes/shion.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/vshojo.png", Statics.carpeta.resolve("imagenes/vshojo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/rosemi.png", Statics.carpeta.resolve("imagenes/rosemi.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/kiara_ame.png", Statics.carpeta.resolve("imagenes/kiara_ame.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/ironmouse.png", Statics.carpeta.resolve("imagenes/ironmouse.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/padoru.gif", Statics.carpeta.resolve("imagenes/padoru.gif").toFile());
		copiarACarpetaDesdeJar("/imagenes/demonslayers.png",
				Statics.carpeta.resolve("imagenes/demonslayers.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/boton_agregar.png",
				Statics.carpeta.resolve("imagenes/boton_agregar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_compartir.png",
				Statics.carpeta.resolve("imagenes/boton_compartir.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_compartir_icon.png",
				Statics.carpeta.resolve("imagenes/boton_compartir_icon.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_actualizar.png",
				Statics.carpeta.resolve("imagenes/boton_actualizar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_archivos.png",
				Statics.carpeta.resolve("imagenes/boton_archivos.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_config.png",
				Statics.carpeta.resolve("imagenes/boton_config.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/boton_cdmods.png",
				Statics.carpeta.resolve("imagenes/boton_cdmods.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/cd_chars.png", Statics.carpeta.resolve("imagenes/cd_chars.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/cd_logo.png", Statics.carpeta.resolve("imagenes/cd_logo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/profeco.jpg", Statics.carpeta.resolve("imagenes/profeco.jpg").toFile());
		copiarACarpetaDesdeJar("/imagenes/edps.png", Statics.carpeta.resolve("imagenes/edps.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/ppc_jp.png", Statics.carpeta.resolve("imagenes/ppc_jp.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/dprk.png", Statics.carpeta.resolve("imagenes/dprk.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/kimjongun.png", Statics.carpeta.resolve("imagenes/kimjongun.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/saliormoongrep.png",
				Statics.carpeta.resolve("imagenes/saliormoongrep.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/bandera_mexico.png",
				Statics.carpeta.resolve("imagenes/bandera_mexico.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_inglaterra.png",
				Statics.carpeta.resolve("imagenes/bandera_inglaterra.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_arabia.png",
				Statics.carpeta.resolve("imagenes/bandera_arabia.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_brasil.png",
				Statics.carpeta.resolve("imagenes/bandera_brasil.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_iran.png",
				Statics.carpeta.resolve("imagenes/bandera_iran.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_rusia.png",
				Statics.carpeta.resolve("imagenes/bandera_rusia.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_china.png",
				Statics.carpeta.resolve("imagenes/bandera_china.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_esperanto.png",
				Statics.carpeta.resolve("imagenes/bandera_esperanto.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_japon.png",
				Statics.carpeta.resolve("imagenes/bandera_japon.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_corea.png",
				Statics.carpeta.resolve("imagenes/bandera_corea.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_majnovschina.png",
				Statics.carpeta.resolve("imagenes/bandera_majnovschina.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_vietnam.png",
				Statics.carpeta.resolve("imagenes/bandera_vietnam.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_camboya.png",
				Statics.carpeta.resolve("imagenes/bandera_camboya.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_tailandia.png",
				Statics.carpeta.resolve("imagenes/bandera_tailandia.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_indonesia.png",
				Statics.carpeta.resolve("imagenes/bandera_indonesia.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_malasia.png",
				Statics.carpeta.resolve("imagenes/bandera_malasia.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_burkina_faso.png",
				Statics.carpeta.resolve("imagenes/bandera_burkina_faso.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_suajili.png",
				Statics.carpeta.resolve("imagenes/bandera_suajili.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/bandera_laos.png",
				Statics.carpeta.resolve("imagenes/bandera_laos.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/mod.png", Statics.carpeta.resolve("imagenes/mod.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/clase.png", Statics.carpeta.resolve("imagenes/clase.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/metodo.png", Statics.carpeta.resolve("imagenes/metodo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/campo.png", Statics.carpeta.resolve("imagenes/campo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/paquete.png", Statics.carpeta.resolve("imagenes/paquete.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/referencia_metodo.png",
				Statics.carpeta.resolve("imagenes/referencia_metodo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/referencia_campo.png",
				Statics.carpeta.resolve("imagenes/referencia_campo.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/sabalifecruel.png",
				Statics.carpeta.resolve("imagenes/sabalifecruel.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/sakura_riddle.png",
				Statics.carpeta.resolve("imagenes/sakura_riddle.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/sao.png", Statics.carpeta.resolve("imagenes/sao.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/amane_kanata.png",
				Statics.carpeta.resolve("imagenes/amane_kanata.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/rima_evenstar.png",
				Statics.carpeta.resolve("imagenes/rima_evenstar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/maid_mint.png", Statics.carpeta.resolve("imagenes/maid_mint.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/sylent_bell.png",
				Statics.carpeta.resolve("imagenes/sylent_bell.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/onepeice.png", Statics.carpeta.resolve("imagenes/onepeice.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/rei_bubbles.png",
				Statics.carpeta.resolve("imagenes/rei_bubbles.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/panko.png", Statics.carpeta.resolve("imagenes/panko.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/salior_moon_skin.png",
				Statics.carpeta.resolve("imagenes/salior_moon_skin.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/minaly_xo.png", Statics.carpeta.resolve("imagenes/minaly_xo.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/minaly_xo_original.png",
				Statics.carpeta.resolve("imagenes/minaly_xo_original.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/einelotta.png", Statics.carpeta.resolve("imagenes/einelotta.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/einelotta_original.png",
				Statics.carpeta.resolve("imagenes/einelotta_original.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/gomix.png", Statics.carpeta.resolve("imagenes/gomix.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/chiiaru.png", Statics.carpeta.resolve("imagenes/chiiaru.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/chiiaru_v2.png", Statics.carpeta.resolve("imagenes/chiiaru_v2.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/nimuspacecat.png",
				Statics.carpeta.resolve("imagenes/nimuspacecat.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/tlguard.png", Statics.carpeta.resolve("imagenes/tlguard.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/sketchyvt.png", Statics.carpeta.resolve("imagenes/sketchyvt.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/sketchyvt_original.png",
				Statics.carpeta.resolve("imagenes/sketchyvt_original.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/check.png", Statics.carpeta.resolve("imagenes/check.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/square.png", Statics.carpeta.resolve("imagenes/square.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/studyjuche.png", Statics.carpeta.resolve("imagenes/studyjuche.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/luotianyi.png", Statics.carpeta.resolve("imagenes/luotianyi.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/miwa.png", Statics.carpeta.resolve("imagenes/miwa.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/yumeiri_reyu.png",
				Statics.carpeta.resolve("imagenes/yumeiri_reyu.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/mausleepsvt.png",
				Statics.carpeta.resolve("imagenes/mausleepsvt.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/illythedizzy.png",
				Statics.carpeta.resolve("imagenes/illythedizzy.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/optimus_prime.png",
				Statics.carpeta.resolve("imagenes/optimus_prime.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/nightcore.png", Statics.carpeta.resolve("imagenes/nightcore.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/doodlebob.png", Statics.carpeta.resolve("imagenes/doodlebob.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/yunenoms.png", Statics.carpeta.resolve("imagenes/yunenoms.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/wilhelmia_frost.png",
				Statics.carpeta.resolve("imagenes/wilhelmia_frost.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/consola_bajar.png",
				Statics.carpeta.resolve("imagenes/consola_bajar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/consola_stop.png",
				Statics.carpeta.resolve("imagenes/consola_stop.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/consola_logs.png",
				Statics.carpeta.resolve("imagenes/consola_logs.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/importar.png", Statics.carpeta.resolve("imagenes/importar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/exportar.png", Statics.carpeta.resolve("imagenes/exportar.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/saba.png", Statics.carpeta.resolve("imagenes/saba.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/logo_crashassistant.png",
				Statics.carpeta.resolve("imagenes/logo_crashassistant.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/niwa.png", Statics.carpeta.resolve("imagenes/niwa.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/motherv3.png", Statics.carpeta.resolve("imagenes/motherv3.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/hs_err.png", Statics.carpeta.resolve("imagenes/hs_err.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/heapdump.png", Statics.carpeta.resolve("imagenes/heapdump.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/parallel_artist_project.png",
				Statics.carpeta.resolve("imagenes/parallel_artist_project.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/momose_nina.png",
				Statics.carpeta.resolve("imagenes/momose_nina.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/wendy_mizumi.png",
				Statics.carpeta.resolve("imagenes/wendy_mizumi.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/holostars_en.png",
				Statics.carpeta.resolve("imagenes/holostars_en.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/fifa_iran.png", Statics.carpeta.resolve("imagenes/fifa_iran.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/count_binface.png",
				Statics.carpeta.resolve("imagenes/count_binface.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/gc.png", Statics.carpeta.resolve("imagenes/gc.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/ike_eveland.png",
				Statics.carpeta.resolve("imagenes/ike_eveland.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/clase_ipc.png", Statics.carpeta.resolve("imagenes/clase_ipc.png").toFile());

		copiarACarpetaDesdeJar("/imagenes/vallure.png", Statics.carpeta.resolve("imagenes/vallure.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/anya_nyabyss.png",
				Statics.carpeta.resolve("imagenes/anya_nyabyss.png").toFile());
		copiarACarpetaDesdeJar("/imagenes/jelly_stara.png",
				Statics.carpeta.resolve("imagenes/jelly_stara.png").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/AdvertenciaHotSpotAttachFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/AdvertenciaHotSpotAttachFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorDependenciaModuloFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorDependenciaModuloFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorVersionModuloFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorVersionModuloFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorMixinBootstrapFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorMixinBootstrapFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepHotSpotAttachWarning.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepHotSpotAttachWarning.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepModuleDependencyError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepModuleDependencyError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepModuleVersionError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepModuleVersionError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepMixinBootstrapError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepMixinBootstrapError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorIndiceGameVacioFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorIndiceGameVacioFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepEmptyGameIndexError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepEmptyGameIndexError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorEntradaGameInvalidaFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorEntradaGameInvalidaFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepInvalidGameEntryError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepInvalidGameEntryError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaGameAusenteFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaGameAusenteFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepMissingGamePayloadError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepMissingGamePayloadError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorEnvoltorioGameFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorEnvoltorioGameFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepNestedGameWrapperError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepNestedGameWrapperError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorExtraccionFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorExtraccionFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepExtractionError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepExtractionError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorEntornoVanillaFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorEntornoVanillaFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepMissingVanillaRuntimeError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepMissingVanillaRuntimeError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorMetadatosFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorMetadatosFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepMetadataError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepMetadataError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorIdDuplicadoFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorIdDuplicadoFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepDuplicateIdError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepDuplicateIdError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorDescubrimientoFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorDescubrimientoFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepDiscoveryError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepDiscoveryError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorTransformacionFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorTransformacionFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepTransformationError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepTransformationError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorClaseRenombradaFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorClaseRenombradaFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepRenamedClassError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepRenamedClassError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorOpcionesInstalacionFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorOpcionesInstalacionFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepInstallationOptionsError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepInstallationOptionsError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorInstalacionFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorInstalacionFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepInstallationError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepInstallationError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorProveedorMixinFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorProveedorMixinFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepMixinProviderError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepMixinProviderError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorIntegridadFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorIntegridadFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepIntegrityError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepIntegrityError.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/DeteccionFeatureCreep.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/DeteccionFeatureCreep.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FeatureCreepDetection.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FeatureCreepDetection.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/CapturaDeConsola.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/CapturaDeConsola.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ConsoleCapture.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ConsoleCapture.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ConsultasWaifu.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ConsultasWaifu.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/WaifuQueries.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/WaifuQueries.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/AbrolDeMods.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/AbrolDeMods.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/Universalator.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/Universalator.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/CDGrepR.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/CDGrepR.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/CDLauncher.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/CDLauncher.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/Cfr.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/Cfr.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/DepMap.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/DepMap.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/FabricMCRuntimeErrorProvidedBy.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/FabricMCRuntimeErrorProvidedBy.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ProblemaCargaChunk.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ProblemaCargaChunk.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaFuncionDatapack.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaFuncionDatapack.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorSupplementariesCargaServidor.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorSupplementariesCargaServidor.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaDatapacks.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaDatapacks.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ProblemaModIncompatibleFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ProblemaModIncompatibleFabric.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorFatalJVM.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorFatalJVM.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ProblemaDependenciaModFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ProblemaDependenciaModFabric.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaModMeddle.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaModMeddle.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaModSnapLoader.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaModSnapLoader.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorFatalLaunchWrapper.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorFatalLaunchWrapper.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorFatalModLauncher.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorFatalModLauncher.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorFatalFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorFatalFabric.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorOverridesDependenciasFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorOverridesDependenciasFabric.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorInicioMinecraftFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorInicioMinecraftFabric.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCrashMinecraftFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCrashMinecraftFabric.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorEntrypointFabric.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorEntrypointFabric.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/AdvertenciaCongelamientoVisceral.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/AdvertenciaCongelamientoVisceral.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ConflictoBigWaterSodium.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ConflictoBigWaterSodium.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaFatalMCForge112.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaFatalMCForge112.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorVersionMinecraftMCForge112.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorVersionMinecraftMCForge112.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorDependenciasFaltantesMCForge112.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorDependenciasFaltantesMCForge112.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorModsDuplicadosMCForge112.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorModsDuplicadosMCForge112.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCicloDependenciasMCForge.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCicloDependenciasMCForge.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaFatalMCForgeModerno.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaFatalMCForgeModerno.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorCargaFatalNeoForge.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorCargaFatalNeoForge.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorLimiteCaracteristicaMCForge.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorLimiteCaracteristicaMCForge.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorTomlModMCForgeInvalido.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorTomlModMCForgeInvalido.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorClasesModsMCForgeInconsistentes.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorClasesModsMCForgeInconsistentes.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorVersionProveedorLenguajeMCForge.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorVersionProveedorLenguajeMCForge.md").toFile());
		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ErrorLicenciaModMCForgeFaltante.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ErrorLicenciaModMCForgeFaltante.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/Git.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/Git.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/GPUCoreccion.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/GPUCoreccion.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/Guardia.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/Guardia.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/Lanzeres.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/Lanzeres.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/MCreatorDetector.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/MCreatorDetector.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ModsHistorial.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ModsHistorial.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/OptimizadorRendimiento.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/OptimizadorRendimiento.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/RegistrosLanzeres.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/RegistrosLanzeres.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/ScriptCreacion.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/ScriptCreacion.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/SpongeMixins.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/SpongeMixins.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ANSIBLE_INTEGRATION.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ANSIBLE_INTEGRATION.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/CONTAINER_INTEGRATIONS.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/CONTAINER_INTEGRATIONS.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/RESULTADO_CLI_SIN_INTERFAZ_GRAFICA.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/RESULTADO_CLI_SIN_INTERFAZ_GRAFICA.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Lag.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Lag.md").toFile());

//docs		

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Launchers.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Launchers.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/LauncherLogs.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/LauncherLogs.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Universalator.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Universalator.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/CDGrepR.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/CDGrepR.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/CDLauncher.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/CDLauncher.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Cfr.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Cfr.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/DepMap.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/DepMap.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricMCRuntimeErrorProvidedBy.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricMCRuntimeErrorProvidedBy.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ChunkLoadingIssue.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ChunkLoadingIssue.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/DatapackFunctionLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/DatapackFunctionLoadingError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/SupplementariesServerLoadError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/SupplementariesServerLoadError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/DatapackLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/DatapackLoadingError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricModIncompatibilityIssue.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricModIncompatibilityIssue.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FatalJvmError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FatalJvmError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricModDependencyIssue.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricModDependencyIssue.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/MeddleModLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/MeddleModLoadingError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/SnapLoaderModLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/SnapLoaderModLoadingError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/LaunchWrapperFatalError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/LaunchWrapperFatalError.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ModLauncherFatalError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ModLauncherFatalError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricFatalStartupError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricFatalStartupError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricDependencyOverridesError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricDependencyOverridesError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricMinecraftLaunchFailure.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricMinecraftLaunchFailure.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricMinecraftCrashError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricMinecraftCrashError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/FabricEntrypointInitializationError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/FabricEntrypointInitializationError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/VisceralFreezeWatch.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/VisceralFreezeWatch.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/BigWaterSodiumIncompatibility.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/BigWaterSodiumIncompatibility.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Forge112FatalModLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Forge112FatalModLoadingError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Forge112MinecraftVersionMismatch.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Forge112MinecraftVersionMismatch.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Forge112MissingModDependencies.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Forge112MissingModDependencies.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Forge112DuplicateMods.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Forge112DuplicateMods.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeModDependencyCycle.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeModDependencyCycle.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ModernForgeFatalModLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ModernForgeFatalModLoadingError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/NeoForgeFatalModLoadingError.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/NeoForgeFatalModLoadingError.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeFeatureBoundFailure.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeFeatureBoundFailure.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeInvalidModToml.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeInvalidModToml.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeModClassMetadataMismatch.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeModClassMetadataMismatch.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeLanguageProviderVersionFailure.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeLanguageProviderVersionFailure.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ForgeModMissingLicense.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ForgeModMissingLicense.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Git.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Git.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/GPUFix.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/GPUFix.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Guard.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Guard.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/LauncherLogs.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/LauncherLogs.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Launchers.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Launchers.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/MCreatorDetector.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/MCreatorDetector.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ModsHistory.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ModsHistory.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ModsTree.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ModsTree.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/PerformanceOptimiser.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/PerformanceOptimiser.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Scripting.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Scripting.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/SpongeMixins.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/SpongeMixins.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/ANSIBLE_INTEGRATION.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/ANSIBLE_INTEGRATION.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/CONTAINER_INTEGRATIONS.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/CONTAINER_INTEGRATIONS.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/HEADLESS_CLI_RESULT.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/HEADLESS_CLI_RESULT.md").toFile());

		copiarACarpetaDesdeJar("/docs/espanol/minecraft/cli.md",
				Statics.carpeta.resolve("docs/espanol/minecraft/cli.md").toFile());
		copiarACarpetaDesdeJar("/docs/ingles/minecraft/cli.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/cli.md").toFile());
			copiarACarpetaDesdeJar("/docs/espanol/minecraft/Pruebas.md",
					Statics.carpeta.resolve("docs/espanol/minecraft/Pruebas.md").toFile());
			copiarACarpetaDesdeJar("/docs/ingles/minecraft/Tests.md",
					Statics.carpeta.resolve("docs/ingles/minecraft/Tests.md").toFile());

		copiarACarpetaDesdeJar("/docs/ingles/minecraft/Lag.md",
				Statics.carpeta.resolve("docs/ingles/minecraft/Lag.md").toFile());

//		new File(viajo_ultima_mods.toString()).delete();
//		try {
//			new File(viajo_ultima_mods.toString()).createNewFile();
//			FileWriter escribidor = new FileWriter(viajo_ultima_mods.toFile());
//			escribidor.write(mods);
//			escribidor.close();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		StringBuilder actuales = new StringBuilder();
		boolean primera = true;

		for (Path ub : Statics.carpetas_de_mods) {
			File dir = ub.toFile();

			if (!dir.exists() || !dir.isDirectory()) {
				CrashDetectorLogger.log(dir.getAbsolutePath() + idioma.carpeta_de_mods_no_valido());
				continue;
			}

			File[] archivosMods = dir.listFiles();
			if (archivosMods == null) {
				CrashDetectorLogger.log(dir.getAbsolutePath() + idioma.carpeta_de_mods_no_valido());
				continue;
			}

			for (File archivoMod : archivosMods) {
				if (archivoMod.isFile()) {

					String nombre = archivoMod.getName();

					// Ignorar archivos ocultos del sistema (ej. .DS_Store en macOS)
					if (nombre.equalsIgnoreCase(".DS_Store")) {
						continue;
					}

					if (primera) {
						primera = false;
					} else {
						actuales.append(nl);
					}

					String pathCompleta = archivoMod.getAbsolutePath();
					actuales.append(pathCompleta);
				}
			}
		}

		File um_archivo = new File(ultimo_mods.toString());
		um_archivo.delete();
		try {
			um_archivo.createNewFile();
			FileWriter escribidor = new FileWriter(ultimo_mods.toFile());
			escribidor.write(actuales.toString());
			escribidor.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// cargardor de extenciones aqui
		CargadorExtensiones.cargarExtensionesProcesoApp(um_archivo);
		recalcularIdiomaDespuesDeExtensiones();

		/*
		 * Las ejecuciones CLI analizan entradas ya completas y no necesitan transferir
		 * JVM_ARGS/APP_ARGS por stdin. Omitir Entregar también evita mantener abierto
		 * el pipe mientras el proceso padre espera el resultado.
		 */
		if (!devolverResultadoCLI) {
			Entregar.comenzarEntregar();
		}
		// Consola.escribirMapa(Instant.now());

		long pid = obtenerPID();
		System.out.println("PID: " + pid);
		String jar;

		try {
			URI uriJar = MonitorDePID.class.getProtectionDomain().getCodeSource().getLocation().toURI();
			String uriJarString = uriJar.toString();

			if (uriJarString.startsWith("union:")) {// Para Modlauncher
				uriJarString = uriJarString.replace("union:", "file://");
			}

			if (uriJarString.startsWith("jar:")) {
				uriJarString = uriJarString.substring(4); // elimnar "jar:"
			}

			CrashDetectorLogger.log(uriJarString);
			URI cd_uri = new URI(uriJarString);
			String cd_uri_path = cd_uri.getPath();
			CrashDetectorLogger.log(cd_uri_path);
			jar = new File(cd_uri_path).getAbsolutePath().split(".jar")[0] + ".jar";
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println(idioma.no_se_donde_esta_jar());
			return;
		}

		// Get the Java binary path
		String javaBinary = jvm();
		if (javaBinary == null || javaBinary.isEmpty()) {
			System.err.println("CD NO PUEDE OBTENER JVM");
			return;
		} else {
			System.out.println("JVM " + javaBinary);
		}

		try {
			String cp = obtenerClassPath(jar);

			/*
			 * Windows mantiene bloqueados los JAR que están en el classpath de una JVM.
			 * Para que el proceso monitor no deje bloqueados los JAR originales, únicamente
			 * en Windows se crea un classpath equivalente usando copias dentro de
			 * Statics.carpeta_mundial_como_archivo/temp_jars.
			 *
			 * Si ya existe una copia con el mismo nombre y el mismo SHA-256, se reutiliza.
			 * Si el nombre no existe, se copia. Si existe el mismo nombre pero cambió el
			 * SHA-256, se reemplaza.
			 */
			cp = prepararClasspathTemporalWindows(cp);

			List<String> comando = new ArrayList<String>();
			comando.add(javaBinary);
			comando.add(obtenerXMXPorMitadDeRAM());

			/*
			 * Las ejecuciones originadas por CLI y sus adaptadores deben ser siempre
			 * headless, incluso si se lanzan desde un escritorio con DISPLAY disponible.
			 */
			if (devolverResultadoCLI) {
				comando.add("-Djava.awt.headless=true");
					if (EnlanceMD.estaActivadoModoSinRed()) {
						comando.add("-Dcrashdetector.markdown.sin_red=true");
					}
			}

			if (DaxInit.necesitaArgEspecialDax()) {
				comando.add(DaxInit.obtenerArgEspecialDax());
			}

			/*
			 * En IBM Semeru/OpenJ9 sobre z/OS, permite que la JVM entregue a zIIP el
			 * trabajo Java que sea elegible. Debe agregarse antes de -cp y de la clase
			 * principal del proceso monitor.
			 */
			if (ZiipInit.necesitaArgEspecialZiip()) {
				comando.add(ZiipInit.obtenerArgEspecialZiip());
				CrashDetectorLogger.log(ZiipInit.descripcion());
			}

			if (PowerNxInit.necesitaArgEspecialPowerNx()) {
				comando.add(PowerNxInit.obtenerArgEspecialPowerNx());
				CrashDetectorLogger.log(PowerNxInit.descripcion());
			}

			if (VectorAPIInit.necesitaArgEspecialVectorAPI()) {
				comando.add(VectorAPIInit.obtenerArgEspecialVectorAPI());
			}

			comando.add("-cp");
			comando.add(cp);
			comando.add("com.asbestosstar.crashdetector.MonitorDePID");
			comando.add("--monitor");
			comando.add(String.valueOf(pid));

			// Si forzarIdeMode es verdadero en el proceso principal, se lo pasamos también
			// al proceso monitor
			if (forzarIdeMode) {
				comando.add("--idemode");
			}

			/*
			 * El proceso monitor es otra JVM; la solicitud de devolver el resultado debe
			 * viajar como argumento interno.
			 */
			if (devolverResultadoCLI) {
				comando.add("--resultado-cli");
			}

			// Las rutas deben pasarse explícitamente: el monitor es otra JVM.
			for (String rutaLog : archivosLogCLI) {
				comando.add("--log");
				comando.add(rutaLog);
			}

			/*
			 * El texto recibido por CLI ya fue materializado en archivos temporales. Se usa
			 * un argumento interno distinto para que el monitor sepa que debe eliminar esos
			 * archivos cuando termine.
			 */
			for (String rutaLogTemporal : archivosLogTextoTemporalesCLI) {
				comando.add("--log-temporal");
				comando.add(rutaLogTemporal);
			}

			for (String rutaMarkdown : archivosMarkdownCLI) {
				comando.add("--markdown");
				comando.add(rutaMarkdown);
			}

			ProcessBuilder pb = new ProcessBuilder(comando);
			/*
			 * No usamos inheritIO(): stdin debe seguir siendo PIPE para Entregar. stdout y
			 * stderr sí se heredan en cualquier entorno headless y en todos los comandos
			 * CLI, para que el resultado del monitor llegue al proceso o servicio
			 * invocador.
			 */
			boolean heredarSalidaMonitor = devolverResultadoCLI || GraphicsEnvironment.isHeadless();
			if (heredarSalidaMonitor) {
				pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
				pb.redirectError(ProcessBuilder.Redirect.INHERIT);
			}
			UmemInit.aplicarA(pb);

			Process monitorProcess = pb.start();
			flujoHaciaMonitor = monitorProcess.getOutputStream();

			if (devolverResultadoCLI) {
				/*
				 * No existe protocolo Entregar en modo CLI. Cerramos stdin del monitor para que
				 * ninguna lectura accidental pueda bloquear la finalización.
				 */
				try {
					flujoHaciaMonitor.close();
				} finally {
					flujoHaciaMonitor = null;
				}
			}

			/*
			 * El proceso monitor ya recibió las rutas y pasa a ser responsable de
			 * eliminarlas al salir. Solo vaciamos las listas; no borramos los archivos.
			 */
			archivosLogCLI.clear();
			archivosLogTextoTemporalesCLI.clear();
			archivosMarkdownCLI.clear();

			/*
			 * En modo CLI el monitor no espera la muerte de este proceso: analiza
			 * inmediatamente. Por eso aquí sí podemos esperar y conservar stdout abierto
			 * hasta que la ruta MonitorDePID.local haya sido devuelta al invocador.
			 */
			if (devolverResultadoCLI) {
				int codigoSalidaMonitor = esperarExitCode(monitorProcess);
				if (codigoSalidaMonitor != 0) {
					System.err.println("El proceso monitor terminó con código " + codigoSalidaMonitor + ".");
						marcarFalloMonitor(codigoSalidaMonitor);
				}
			}

		} catch (Exception e) {
			/*
			 * Si el monitor no pudo arrancar, nadie consumirá los temporales.
			 */
			archivosLogCLI.clear();
			archivosMarkdownCLI.clear();
			limpiarArchivosTemporalesTextoCLI();
			System.out.println("error con comenzando el proceso CD");
			e.printStackTrace();
			if (devolverResultadoCLI) {
				marcarFalloMonitor();
			}
		}
		if (!devolverResultadoCLI) {
			System.out.println("completa con comenzando el proceso CD");
		}

	}

	/**
	 * Recibe las entradas ya validadas por CrashDetectorCli.
	 *
	 * Las rutas normales se conservan sin modificar. Las rutas temporales pasan a
	 * ser responsabilidad de MonitorDePID y se eliminarán si el monitor no puede
	 * iniciarse.
	 */
	public static synchronized void configurarMarkdownCLI(String ruta) {
		archivosMarkdownCLI.clear();
		if (ruta != null && !ruta.trim().isEmpty()) {
			archivosMarkdownCLI.add(ruta);
		}
		solicitarResultadoCLI();
	}

	public static synchronized void configurarEntradasCLI(List<String> rutas, List<String> rutasTemporales) {
		limpiarArchivosTemporalesTextoCLI();
		archivosLogCLI.clear();

		if (rutas != null) {
			archivosLogCLI.addAll(rutas);
		}

		if (rutasTemporales != null) {
			archivosLogTextoTemporalesCLI.addAll(rutasTemporales);
		}

		/*
		 * Este método es el punto común usado por CrashDetectorCli, cloud, contenedores
		 * y Ansible. Activarlo aquí evita que cada adaptador implemente su propio
		 * transporte del resultado.
		 */
		solicitarResultadoCLI();
	}

	/**
	 * Solicita que el proceso monitor se ejecute en modo headless y devuelva por
	 * stdout la ruta guardada en {@link #local}.
	 *
	 * Los adaptadores futuros que no llamen a configurarEntradasCLI(...) pueden
	 * invocar este método directamente.
	 */
	public static synchronized void solicitarResultadoCLI() {
		devolverResultadoCLI = true;
		forzarIdeMode = true;
	}

	/**
	 * Materializa el contenido literal de un log como UTF-8 para que Consola pueda
	 * analizarlo mediante su flujo normal basado en Path.
	 */
	public static Path crearArchivoTemporalTextoCLI(String texto) throws IOException {
		if (texto == null || texto.trim().isEmpty()) {
			throw new IOException("El texto del log está vacío.");
		}

		Path carpetaTemporales = obtenerCarpetaLogsTextoCLI();
		Files.createDirectories(carpetaTemporales);

		Path temporal = Files.createTempFile(carpetaTemporales, PREFIJO_LOG_TEXTO_CLI, ".log");
		Files.write(temporal, texto.getBytes(StandardCharsets.UTF_8));
		return temporal.toFile().getCanonicalFile().toPath();
	}

	private static boolean configurarProcesoMonitorDesdeCLI(String[] args, int primerIndice) {
		List<String> rutasRecibidas = new ArrayList<String>();
		List<String> rutasTemporalesRecibidas = new ArrayList<String>();
		List<String> rutasMarkdownRecibidas = new ArrayList<String>();

		for (int i = primerIndice; i < args.length; i++) {
			String argumento = args[i];

			if ("--idemode".equalsIgnoreCase(argumento)) {
				forzarIdeMode = true;
				CrashDetectorLogger.log("Modo IDE forzado mediante argumento --idemode.");
				continue;
			}

			if ("--resultado-cli".equalsIgnoreCase(argumento)) {
				devolverResultadoCLI = true;
				System.setProperty("java.awt.headless", "true");
				continue;
			}

			if ("--log".equalsIgnoreCase(argumento)) {
				if (i + 1 >= args.length) {
					System.err.println("Error: falta la ruta después de --log.");
					eliminarArchivosTemporalesRecibidos(rutasTemporalesRecibidas);
					return false;
				}
				rutasRecibidas.add(args[++i]);
				continue;
			}

			if ("--log-temporal".equalsIgnoreCase(argumento)) {
				if (i + 1 >= args.length) {
					System.err.println("Error: falta la ruta después de --log-temporal.");
					eliminarArchivosTemporalesRecibidos(rutasTemporalesRecibidas);
					return false;
				}
				rutasTemporalesRecibidas.add(args[++i]);
				continue;
			}

			if ("--markdown".equalsIgnoreCase(argumento)) {
				if (i + 1 >= args.length) {
					System.err.println("Error: falta la ruta después de --markdown.");
					return false;
				}
				rutasMarkdownRecibidas.add(args[++i]);
				continue;
			}

			System.err.println("Error: argumento interno desconocido del monitor: " + argumento);
			eliminarArchivosTemporalesRecibidos(rutasTemporalesRecibidas);
			return false;
		}

		if ((!rutasRecibidas.isEmpty() || !rutasTemporalesRecibidas.isEmpty())
				&& !inyectarLogsEnEsteProceso(rutasRecibidas, rutasTemporalesRecibidas)) {
			codigoSalidaCLI = CODIGO_ENTRADA_INVALIDA;
			return false;
		}

		if (!rutasMarkdownRecibidas.isEmpty()) {
			for (String rutaMarkdown : rutasMarkdownRecibidas) {
				try {
					String markdown = leer_archivo(new File(rutaMarkdown).getCanonicalFile().toPath());
					EnlanceMD.ResultadoMarkdown resultado = EnlanceMD.guardarConResultado(markdown);
						if (resultado.obtenerEnlacesExtraidos() == 0 || resultado.obtenerEnlacesCompatibles() == 0) {
							codigoSalidaCLI = CODIGO_ENTRADA_INVALIDA;
							System.err.println("El Markdown no contiene enlaces de registros compatibles.");
						} else if (resultado.obtenerGruposExitosos() == 0) {
							codigoSalidaCLI = CODIGO_FALLO_MONITOR;
							System.err.println("Fallaron todas las descargas de registros Markdown.");
						} else if (resultado.obtenerGruposFallidos() > 0) {
							System.err.println("Algunas descargas de registros Markdown fallaron.");
						}
				} catch (IOException e) {
					System.err.println("Error al preparar el Markdown: " + e.getMessage());
					codigoSalidaCLI = CODIGO_ENTRADA_INVALIDA;
					return false;
				}
			}
		}

		return true;
	}

	private static boolean inyectarLogsEnEsteProceso(List<String> rutas, List<String> rutasTemporales) {
		List<File> archivosValidados = new ArrayList<File>();
		List<File> temporalesValidados = new ArrayList<File>();
		Set<String> rutasSinDuplicados = new LinkedHashSet<String>();

		try {
			for (String ruta : rutas) {
				File archivo = validarArchivoLogParaMonitor(ruta, false);

				if (rutasSinDuplicados.add(archivo.getAbsolutePath())) {
					archivosValidados.add(archivo);
				}
			}

			for (String rutaTemporal : rutasTemporales) {
				File archivo = validarArchivoLogParaMonitor(rutaTemporal, true);

				if (rutasSinDuplicados.add(archivo.getAbsolutePath())) {
					archivosValidados.add(archivo);
					temporalesValidados.add(archivo);
				}
			}
		} catch (IOException e) {
			System.err.println("Error al validar los logs recibidos por el proceso monitor:");
			System.err.println(e.getMessage());
			eliminarArchivosTemporalesRecibidos(rutasTemporales);
			return false;
		}

		List<Consola> consolasNuevas = new ArrayList<Consola>();

		try {
			for (File archivo : archivosValidados) {
				Consola consola = new Consola(archivo.toPath());
				consola.nueva = true;
				consolasNuevas.add(consola);
			}
		} catch (IOException e) {
			System.err.println("Error al preparar los logs para el análisis:");
			System.err.println(e.getMessage());
			eliminarArchivosTemporalesRecibidos(rutasTemporales);
			return false;
		}

		/*
		 * El contenido sigue el flujo normal de Consola. Los temporales deben
		 * permanecer disponibles hasta que el monitor termine de analizarlos.
		 */
		for (File archivoTemporal : temporalesValidados) {
			archivoTemporal.deleteOnExit();
		}

		consolas.addAll(consolasNuevas);
		consola_de_launcher_inyectado = !consolasNuevas.isEmpty();

		for (Consola consola : consolasNuevas) {
			System.out.println("Log inyectado en el monitor: " + consola.archivo.toAbsolutePath());
		}

		return true;
	}

	private static File validarArchivoLogParaMonitor(String ruta, boolean debeSerTemporalDeTexto) throws IOException {
		if (ruta == null || ruta.trim().isEmpty()) {
			throw new IOException("Se recibió una ruta de log vacía.");
		}

		File archivo = new File(ruta).getCanonicalFile();

		if (!archivo.exists()) {
			throw new IOException("El archivo de log no existe: " + archivo.getAbsolutePath());
		}

		if (!archivo.isFile()) {
			throw new IOException("La ruta no es un archivo: " + archivo.getAbsolutePath());
		}

		if (!archivo.canRead()) {
			throw new IOException("No se puede leer el archivo de log: " + archivo.getAbsolutePath());
		}

		if (debeSerTemporalDeTexto && !esArchivoTemporalTextoCLI(archivo)) {
			throw new IOException("Ruta temporal de texto no válida: " + archivo.getAbsolutePath());
		}

		return archivo;
	}

	private static Path obtenerCarpetaLogsTextoCLI() {
		return Statics.carpeta.resolve(CARPETA_LOGS_TEXTO_CLI).toAbsolutePath().normalize();
	}

	private static boolean esArchivoTemporalTextoCLI(File archivo) throws IOException {
		File carpetaPermitida = obtenerCarpetaLogsTextoCLI().toFile().getCanonicalFile();
		File padre = archivo.getParentFile();

		if (padre == null || !padre.getCanonicalFile().equals(carpetaPermitida)) {
			return false;
		}

		String nombre = archivo.getName();
		return nombre.startsWith(PREFIJO_LOG_TEXTO_CLI) && nombre.endsWith(".log");
	}

	private static void limpiarArchivosTemporalesTextoCLI() {
		eliminarArchivosTemporalesRecibidos(archivosLogTextoTemporalesCLI);
		archivosLogTextoTemporalesCLI.clear();
	}

	private static void eliminarArchivosTemporalesRecibidos(List<String> rutasTemporales) {
		if (rutasTemporales == null) {
			return;
		}

		for (String ruta : rutasTemporales) {
			if (ruta == null || ruta.trim().isEmpty()) {
				continue;
			}

			try {
				File archivo = new File(ruta).getCanonicalFile();
				if (archivo.exists() && esArchivoTemporalTextoCLI(archivo)) {
					Files.deleteIfExists(archivo.toPath());
				}
			} catch (IOException ignorado) {
				// No ocultamos el error principal por un fallo de limpieza.
			}
		}
	}


	/**
	 * En Windows, crea para el proceso monitor un classpath basado en copias de
	 * todos los JAR del classpath original.
	 *
	 * Esto evita que la JVM del monitor mantenga abiertos los JAR originales y
	 * bloquee su borrado, renombrado o reemplazo. En cualquier otro sistema
	 * operativo devuelve exactamente el classpath recibido y no copia nada.
	 */
	private static String prepararClasspathTemporalWindows(String classPath) throws IOException {
		if (!esWindows() || classPath == null || classPath.trim().isEmpty()) {
			return classPath;
		}

		File carpetaJarsTemporales = new File(Statics.carpeta_mundial_como_archivo,
				CARPETA_JARS_TEMPORALES_WINDOWS);

		if (!carpetaJarsTemporales.exists() && !carpetaJarsTemporales.mkdirs()
				&& !carpetaJarsTemporales.isDirectory()) {
			throw new IOException("No se pudo crear la carpeta temporal de JAR: "
					+ carpetaJarsTemporales.getAbsolutePath());
		}

		String[] partes = classPath.split(java.util.regex.Pattern.quote(File.pathSeparator), -1);
		StringBuilder classPathTemporal = new StringBuilder();

		for (String parte : partes) {
			String entradaFinal = parte;

			if (parte != null && !parte.trim().isEmpty()) {
				File archivo = new File(parte);

				if (archivo.isFile() && archivo.getName().toLowerCase().endsWith(".jar")) {
					File copia = new File(carpetaJarsTemporales, archivo.getName());
					copiarJarWindowsSiHaceFalta(archivo, copia);
					entradaFinal = copia.getAbsolutePath();
				}
			}

			if (classPathTemporal.length() > 0) {
				classPathTemporal.append(File.pathSeparator);
			}

			if (entradaFinal != null) {
				classPathTemporal.append(entradaFinal);
			}
		}

		String resultado = classPathTemporal.toString();
		CrashDetectorLogger.log("Classpath temporal de Windows para MonitorDePID: " + resultado);
		return resultado;
	}

	/**
	 * Copia un JAR al almacén temporal de Windows siguiendo estas reglas:
	 *
	 * - Si no existe un archivo con ese nombre, lo copia.
	 * - Si existe y tiene el mismo SHA-256, lo reutiliza sin escribirlo otra vez.
	 * - Si existe pero el SHA-256 es distinto, lo reemplaza.
	 */
	private static void copiarJarWindowsSiHaceFalta(File origen, File destino) throws IOException {
		if (origen == null || !origen.exists() || !origen.isFile()) {
			throw new IOException("El JAR de origen no existe: "
					+ (origen == null ? "null" : origen.getAbsolutePath()));
		}

		if (destino.exists()) {
			String hashOrigen = calcularSHA256(origen);
			String hashDestino = calcularSHA256(destino);

			if (hashOrigen.equalsIgnoreCase(hashDestino)) {
				CrashDetectorLogger.log("Reutilizando JAR temporal de Windows: "
						+ destino.getAbsolutePath());
				return;
			}

			CrashDetectorLogger.log("El JAR temporal cambió; reemplazando: "
					+ destino.getAbsolutePath());
		} else {
			CrashDetectorLogger.log("Copiando JAR temporal de Windows: "
					+ origen.getAbsolutePath() + " -> " + destino.getAbsolutePath());
		}

		Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING,
				StandardCopyOption.COPY_ATTRIBUTES);
	}

	/**
	 * Calcula SHA-256 sin cargar el JAR completo en memoria.
	 */
	private static String calcularSHA256(File archivo) throws IOException {
		final MessageDigest digest;

		try {
			digest = MessageDigest.getInstance("SHA-256");
		} catch (NoSuchAlgorithmException e) {
			throw new IOException("SHA-256 no está disponible en esta JVM.", e);
		}

		byte[] buffer = new byte[64 * 1024];

		try (InputStream entrada = Files.newInputStream(archivo.toPath())) {
			int leidos;

			while ((leidos = entrada.read(buffer)) != -1) {
				digest.update(buffer, 0, leidos);
			}
		}

		byte[] hash = digest.digest();
		StringBuilder hexadecimal = new StringBuilder(hash.length * 2);

		for (byte b : hash) {
			hexadecimal.append(String.format("%02x", b & 0xff));
		}

		return hexadecimal.toString();
	}

	private static boolean esWindows() {
		String os = System.getProperty("os.name", "");
		return os.toLowerCase().contains("win");
	}

	public static String obtenerClassPath(String jar) {
		StringBuilder classPath = new StringBuilder(System.getProperty("java.class.path", ""));
		List<String> nombresYaAgregados = obtenerNombresJarsDelClasspath(classPath.toString());

		if (jar != null && !jar.trim().isEmpty()) {
			agregarJarAlClasspathSiNoConflicta(classPath, nombresYaAgregados, new File(jar));
		}

		DaxInit.agregarJarsOracleStreamOffload(classPath, nombresYaAgregados);

		try {
			File cfrJar = BuscarParaCFR.encontrarCfr();
			agregarJarAlClasspathSiNoConflicta(classPath, nombresYaAgregados, cfrJar);
		} catch (Throwable t) {
			// En caso de error con la búsqueda del JAR de CFR, se ignora.
		}

		try {
			for (File jgitJar : BuscarParaJGit.encontrarJarsInstalados()) {
				agregarJarAlClasspathSiNoConflicta(classPath, nombresYaAgregados, jgitJar);
			}
		} catch (Throwable t) {
			// Si falla la búsqueda de JGit, se ignora.
		}

		File universal_deps = new File(Statics.carpeta_mundial_como_archivo, "deps");
		File instancia_deps = Statics.carpeta.resolve("deps").toFile();

		universal_deps.mkdirs();
		instancia_deps.mkdirs();

		agregarJarsDeCarpetaAlClasspath(classPath, nombresYaAgregados, universal_deps);
		agregarJarsDeCarpetaAlClasspath(classPath, nombresYaAgregados, instancia_deps);

		return classPath.toString();
	}

	private static List<String> obtenerNombresJarsDelClasspath(String classPath) {
		List<String> nombres = new ArrayList<String>();

		if (classPath == null || classPath.trim().isEmpty()) {
			return nombres;
		}

		String[] partes = classPath.split(java.util.regex.Pattern.quote(File.pathSeparator));

		for (String parte : partes) {
			if (parte == null || parte.trim().isEmpty()) {
				continue;
			}

			String nombre = new File(parte).getName().toLowerCase();

			if (nombre.endsWith(".jar") && !nombres.contains(nombre)) {
				nombres.add(nombre);
			}
		}

		return nombres;
	}

	private static void agregarJarsDeCarpetaAlClasspath(StringBuilder classPath, List<String> nombresYaAgregados,
			File carpeta) {
		if (carpeta == null || !carpeta.exists() || !carpeta.isDirectory()) {
			return;
		}

		File[] archivos = carpeta.listFiles();

		if (archivos == null) {
			return;
		}

		for (File archivo : archivos) {
			agregarJarAlClasspathSiNoConflicta(classPath, nombresYaAgregados, archivo);
		}
	}

	public static void agregarJarAlClasspathSiNoConflicta(StringBuilder classPath, List<String> nombresYaAgregados,
			File archivo) {
		if (archivo == null || !archivo.exists() || !archivo.isFile()) {
			return;
		}

		String nombre = archivo.getName().toLowerCase();

		if (!nombre.endsWith(".jar")) {
			return;
		}

		if (nombresYaAgregados.contains(nombre)) {
			return;
		}

		nombresYaAgregados.add(nombre);
		classPath.append(File.pathSeparator).append(archivo.getAbsolutePath());
	}

	public static void agregarJarsDeCarpetaAlClasspath(StringBuilder classPath, File carpeta) {
		if (carpeta == null || !carpeta.exists() || !carpeta.isDirectory()) {
			return;
		}

		File[] archivos = carpeta.listFiles();
		if (archivos == null) {
			return;
		}

		for (File archivo : archivos) {
			if (archivo == null || !archivo.isFile()) {
				continue;
			}

			String nombre = archivo.getName().toLowerCase();
			if (!nombre.endsWith(".jar")) {
				continue;
			}

			String ruta = archivo.getAbsolutePath();

			if (!classPath.toString().contains(ruta)) {
				classPath.append(File.pathSeparator).append(ruta);
			}
		}
	}

	public static void registrarGUISPredeterminado() {
		TipoGUI.BUSQUEDA_BINARIA_MODS.registrarGUI(BusquedaBinariaModsGUIAnyaNyabyss.ID,
				BusquedaBinariaModsGUIAnyaNyabyss::new);
		TipoGUI.POLITICA_HARDWARE.registrarGUI(PoliticaHardwareGUIVallure.ID, PoliticaHardwareGUIVallure::new);
		TipoGUI.GENERADOR_DE_PARCHES.registrarGUI(GeneradorParchesJKT48V.ID, () -> new GeneradorParchesJKT48V());
		TipoGUI.TRANSFERIDOR_CLASES.registrarGUI(TransferidorClasesEonOfStars.ID,
				() -> new TransferidorClasesEonOfStars());
		// TODO Auto-generated method stub

		TipoGUI.PRINCIPAL.registrarGUI(PrincipalGUIEstiloLanzer.ID, () -> new PrincipalGUIEstiloLanzer());
		TipoGUI.CONFIG_PANEL.registrarGUI(ConfigPanelEstiloTL.ID, () -> new ConfigPanelEstiloTL());
		TipoGUI.TODOS_QUICKFIXES.registrarGUI(PanelQuickFixDemonSlayers.ID, () -> new PanelQuickFixDemonSlayers());
		TipoGUI.NO_REGISTRO_LANZER.registrarGUI(NoRegistroDeLauncherVShojo.ID, () -> new NoRegistroDeLauncherVShojo());
		TipoGUI.ESCANER_MCREATOR.registrarGUI(EscanerMCreatorGUIRosemiLoveLock.ID,
				() -> new EscanerMCreatorGUIRosemiLoveLock());
		TipoGUI.LECTADOR_DE_CONSOLAS.registrarGUI(LectadorDeConsolasHoloTalk.ID,
				() -> new LectadorDeConsolasHoloTalk());
		TipoGUI.HISTORIA_DE_MODS.registrarGUI(HistoriaModsGUILegacy.ID, () -> new HistoriaModsGUILegacy());
		TipoGUI.HISTORIA_DE_MODS.registrarGUI(ClioOfficeGUI.ID, () -> new ClioOfficeGUI());
		TipoGUI.GREPR.registrarGUI(BusquedaGUISaliorMoon.ID, () -> new BusquedaGUISaliorMoon());
		TipoGUI.EDITOR_FIRMAS.registrarGUI(EditorCodiceGUIIronMouse.ID, () -> new EditorCodiceGUIIronMouse());
		// TipoGUI.PRINCIPAL.registrarGUI(DialogoCompartir.ID, ()->new
		// DialogoCompartir());
		TipoGUI.ARBOL_DE_MODS.registrarGUI(ArbolDeModsGUIHamu.ID, () -> new ArbolDeModsGUIHamu());
		TipoGUI.EDITOR_PLANTILLA.registrarGUI(EditorPlantillaPredeterminado.ID,
				() -> new EditorPlantillaPredeterminado());
		TipoGUI.EDITOR_PLANTILLA.registrarGUI(EditorPlantillaModioNoche.ID, () -> new EditorPlantillaModioNoche());
		TipoGUI.DIALOGO_COMPARTIR.registrarGUI(DialogoCompartirLegacy.ID, () -> new DialogoCompartirLegacy());
		TipoGUI.DIALOGO_COMPARTIR.registrarGUI(DialogoCompartirMomoseNina.ID, () -> new DialogoCompartirMomoseNina());
		TipoGUI.EDITOR_GUI.registrarGUI(CDSkinCape.ID, () -> new CDSkinCape());
		TipoGUI.MOD_API_PANEL.registrarGUI(CDModsEstiloTL.ID, () -> new CDModsEstiloTL());
		TipoGUI.CFR.registrarGUI(CfrSakuraRiddle.ID, () -> new CfrSakuraRiddle());
		TipoGUI.CORPO.registrarGUI(CorpoSAO.ID, () -> new CorpoSAO());
		TipoGUI.DESHABLICAR_VERIFICACIONES.registrarGUI(DeshabilitarVerificacionesAmaneKanata.ID,
				() -> new DeshabilitarVerificacionesAmaneKanata());
		TipoGUI.LANZER_MALO.registrarGUI(LanzerMaloGUISylentBell.ID, () -> new LanzerMaloGUISylentBell());
		TipoGUI.LANZER_BUENO.registrarGUI(LanzerBuenoGUIMaidMint.ID, () -> new LanzerBuenoGUIMaidMint());
		TipoGUI.MODS_MALAS.registrarGUI(GUIModsMalasRimaEvenstar.ID, () -> new GUIModsMalasRimaEvenstar());
		TipoGUI.MODS_BUENAS.registrarGUI(ModsBuenasGUIReiBubbles.ID, () -> new ModsBuenasGUIReiBubbles());
		TipoGUI.MIRANDA.registrarGUI(DerechosPiratasGUIOnePiece.ID, () -> new DerechosPiratasGUIOnePiece());
		TipoGUI.ANTI_MANIPULACION.registrarGUI(AntiManipulacionGUIPanko.ID, () -> new AntiManipulacionGUIPanko());
		TipoGUI.LFPDPPP.registrarGUI(LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos.ID,
				() -> new LeyFederalDeProteccionDeDatosPersonalesEnPosesionDeLosParticularesGUIConLogos());
		TipoGUI.APLIC.registrarGUI(ActaDeProteccionDelIdiomaCulturalDePyongyangGUIKimJongUn.ID,
				() -> new ActaDeProteccionDelIdiomaCulturalDePyongyangGUIKimJongUn());
		TipoGUI.CANARIO.registrarGUI(CanarioDeOrdenJudicialGUI1984.ID, () -> new CanarioDeOrdenJudicialGUI1984());
		TipoGUI.CONSOLA_DESARROLLADOR.registrarGUI(ConsolaDesarrolladorGUITL.ID, () -> new ConsolaDesarrolladorGUITL());
		TipoGUI.QUICKFIX.registrarGUI(ElementoQuickFixDemonSlayers.ID, () -> new ElementoQuickFixDemonSlayers());
		TipoGUI.CDLAUNCHER.registrarGUI(CDLauncherGUISaliorMoon.ID, () -> new CDLauncherGUISaliorMoon());
		TipoGUI.PROFILER.registrarGUI(ProfilerGUIMinaly.ID, () -> new ProfilerGUIMinaly());
		TipoGUI.SAMPLER.registrarGUI(SamplerGUIEineLotta.ID, () -> new SamplerGUIEineLotta());
		TipoGUI.MIXINS.registrarGUI(MixinsGUIChiarru.ID, () -> new MixinsGUIChiarru());
		TipoGUI.DEPMAP.registrarGUI(MapaDeDependenciasGUINimu.ID, MapaDeDependenciasGUINimu::new);
		TipoGUI.GUARD.registrarGUI(GuardiaSketchyVT.ID, GuardiaSketchyVT::new);
		TipoGUI.COMPARTIR_INSTANCIA.registrarGUI(CompartirInstanciaLegacy.ID, CompartirInstanciaLegacy::new);
		TipoGUI.COMPARTIR_INSTANCIA.registrarGUI(CompartirInstanciaIkeEveland.ID, CompartirInstanciaIkeEveland::new);
		TipoGUI.DOCS.registrarGUI(LectadorDeDocumentosStudyJuche.ID, LectadorDeDocumentosStudyJuche::new);
		TipoGUI.IA.registrarGUI(IAGUILuotianyi.ID, IAGUILuotianyi::new);
		TipoGUI.NEOFORGE_WAIFU.registrarGUI(NeoForgeWaifuGUISinMascota.ID, NeoForgeWaifuGUISinMascota::new);
		TipoGUI.ACTUALIZADOR_MODS.registrarGUI(ActualizadorModsMiwa.ID, ActualizadorModsMiwa::new);
		TipoGUI.IMPORTADOR_CONFLICTO.registrarGUI(DialogoConflictoImportacionYumeiriReyu.ID,
				DialogoConflictoImportacionYumeiriReyu::new);
		TipoGUI.IMPORTADOR_MODPACK.registrarGUI(ImportadorModpackMausleepsVT.ID, ImportadorModpackMausleepsVT::new);
		TipoGUI.JGIT_HUB.registrarGUI(JGitHubIzzy.ID, JGitHubIzzy::new);
		TipoGUI.CLIENTE_GIT_AVANZADO.registrarGUI(ClienteGitAvanzadoWendyMizumi.ID, ClienteGitAvanzadoWendyMizumi::new);
		TipoGUI.GPU_FIX.registrarGUI(GPUFixOptimusPrime.ID, GPUFixOptimusPrime::new);
		TipoGUI.ADMINISTRADOR_DE_RENDIMIENTO.registrarGUI(AdministradorDeRendimientoNightcore.ID,
				AdministradorDeRendimientoNightcore::new);
		TipoGUI.PRINCIPAL.registrarGUI(PrincipalGUIPrimitiva.ID, () -> new PrincipalGUIPrimitiva());
		TipoGUI.DIALOGO_COMPARTIR.registrarGUI(DialogoCompartirPrimitiva.ID, () -> new DialogoCompartirPrimitiva());
		TipoGUI.LECTADOR_DE_CONSOLAS.registrarGUI(LectadorDeConsolasMinimalista.ID,
				() -> new LectadorDeConsolasMinimalista());
		TipoGUI.DOCS.registrarGUI(LectadorDeDocumentosMinimalista.ID, LectadorDeDocumentosMinimalista::new);
		TipoGUI.MCLOGS_HISTORIAL.registrarGUI(MCLogsHistorialGUIDoodleBob.ID, MCLogsHistorialGUIDoodleBob::new);
		TipoGUI.CDPASTE_HISTORIAL.registrarGUI(CDPasteHistorialGUIWilhelmiaFrost.ID,
				CDPasteHistorialGUIWilhelmiaFrost::new);
		TipoGUI.CONFIG_MODS.registrarGUI(ConfigsModsGUIYunenoms.ID, ConfigsModsGUIYunenoms::new);
		TipoGUI.MIGRADOR_LEGACY.registrarGUI(MigradorLegacySamekoSaba.ID, MigradorLegacySamekoSaba::new);
		TipoGUI.PRINCIPAL.registrarGUI(PrincipalGUICentroSoporte.ID, PrincipalGUICentroSoporte::new);
		TipoGUI.SCRIPT_IDE.registrarGUI(ScriptIDEGUINiwaJPlus.ID, ScriptIDEGUINiwaJPlus::new);
		TipoGUI.MCP.registrarGUI(McpGUIMotherV3.ID, McpGUIMotherV3::new);
		TipoGUI.ESCANER_NUBE.registrarGUI(EscanerNubeParallelArtistProject.ID, EscanerNubeParallelArtistProject::new);
		TipoGUI.VISOR_HEAP_DUMP.registrarGUI(VisorHeapDumpIranFifa.ID, VisorHeapDumpIranFifa::new);
		TipoGUI.BITTORRENT.registrarGUI(BitTorrentGUIHolostarsEN.ID, BitTorrentGUIHolostarsEN::new);
		TipoGUI.LECTOR_CORREO.registrarGUI(LectorDeCorreoNetscape.ID, LectorDeCorreoNetscape::new);
		TipoGUI.UNIVERSALATOR.registrarGUI(UniversalatorGUIJellyStara.ID, UniversalatorGUIJellyStara::new);
		TipoGUI.LECTOR_CORREO.registrarGUI(LectorDeCorreoIkeEveland.ID, LectorDeCorreoIkeEveland::new);

	}

	/**
	 * Inicializacion temprana del idioma para mensajes que ocurren antes de que
	 * exista la API de extensiones.
	 */
	public static Idioma inicializarIdiomaTemprano() {
		registrarIdiomasPredeterminados();
		return recalcularIdioma();
	}

	/**
	 * Registra los idiomas base del proceso actual.
	 */
	public static void registrarIdiomasPredeterminados() {
		Idioma.registrarIdiomasPredeterminados();
	}

	/**
	 * Registra o sobrescribe un idioma por codigo.
	 *
	 * Si ya existe "es", "en", etc, el nuevo objeto reemplaza al anterior.
	 */
	public static void registrarIdioma(Idioma idioma) {
		Idioma.registrarIdioma(idioma);
	}

	/**
	 * Recalcula el idioma efectivo actual del proceso.
	 */
	public static Idioma recalcularIdioma() {
		idioma = Idioma.recalcularIdiomaActual();
		return idioma;
	}

	/**
	 * Metodo pensado para llamarse justo despues de que la API de extensiones
	 * registre idiomas u overrides.
	 */
	public static Idioma recalcularIdiomaDespuesDeExtensiones() {
		return recalcularIdioma();
	}

	public static void monitor_proceso(long pid) {
		/* El código puede haber sido fijado al preparar Markdown antes de entrar aquí. */
		// List<Consola> consolas_sin_processando = Consola.obtenerConsolas();
		abrirConsola();
		ProxySysOutSysErrCDProceso.init();
		MonitorDePID.pid = pid;
		try {
			Transformaciones.init();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (ultimo_mods.toFile().exists()) {
			CargadorExtensiones.cargarExtensionesProcesoMonitor(ultimo_mods.toFile());
			recalcularIdiomaDespuesDeExtensiones();
		}

		/*
		 * En la ejecución normal, stdin contiene el stream del programa observado. En
		 * modo CLI, stdin está reservado para el protocolo Entregar y los logs ya
		 * fueron inyectados como archivos; arrancar otro lector aquí causaría una
		 * carrera.
		 */
		if (!devolverResultadoCLI) {
			if (ANALISIS_EN_VIVO.obtener()) {
				iniciarAnalisisEnVivo(System.in);
			} else {
				iniciarVolcadoDeStream(System.in);
			}
		}

		if (!devolverResultadoCLI) {
			System.out.println(idioma.buscando_para_pid(pid));
			Entregar.recibir();
		}

//CrashDetectorLogger.log(ValidadorMicrocodigo.obtenerReporte());
//System.out.println(ValidadorMicrocodigo.obtenerReporte());
//
//ValidadorGPU.main();

		// ajustar utc usando el inicio real de la app si fue entregado
		if (Statics.INICIO_DE_LA_APP > 0) {
			try {
				utc = Instant.ofEpochMilli(Statics.INICIO_DE_LA_APP);
			} catch (Throwable t) {
				// utc = Instant.now();
			}
		}
//		else {
//		    utc = Instant.now();
//		}

		CountDownLatch latch = new CountDownLatch(1); // Necesito por que sin esta preceso esta muerte

		CopiaDeSeguridadDeArchivos.hacerAutoBackupSiCorresponde();
		JGitAutoCommit.hacerAutoCommitSiCorresponde();

		while (true) {

			/*
			 * Las entradas CLI, cloud, contenedores y Ansible ya están completas. No
			 * debemos esperar a que muera el proceso padre, porque el padre está esperando
			 * sincronizadamente este resultado.
			 */
			if (devolverResultadoCLI || !viva(pid)) {

				// System.out.println( escribes el codio de error aqui );

				if (devolverResultadoCLI) {
					System.out.println("Analizando entradas recibidas por CLI...");
					CrashDetectorLogger.log("Analizando entradas recibidas por CLI.");
				} else {
					System.out.println(idioma.pid_esta_muerto(pid));
					System.out.println(mensaje_de_registro_lanzer_completo);
					CrashDetectorLogger.log(idioma.pid_esta_muerto(pid));
				}

				CrashDetectorLogger.log("Finalizando Contento de Consolas");

				// if (duration.getSeconds() >= 25) {// Para las consolas completa
				// } else {

				List<Consola> consolas_sin_processando = Consola.obtenerConsolas();

				if (enStreamingMode) {
					consolas_sin_processando.removeIf(c -> {
						try {
							return c.archivo != null && c.archivo.toFile().getCanonicalPath()
									.equals(NoRegistroDeLauncherVShojo.cd_launcherlog.getCanonicalPath());
						} catch (IOException e) {
							return false;
						}
					});
				}

				if (!ArchivoDeCodigoError0.exists() && !Consola.tiene_registro_de_launcher(consolas_sin_processando)) {
					try {// Cuando tiene una informe de crash esta codio 0 y tiene tiempo para esperar
						Thread.sleep(500);
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						break;
					}
				}

				// }

				for (Consola consola : consolas_sin_processando) {
					consola.finalizarContenido(utc, false);
					if (consola.nueva) {
						consolas.add(consola);
					}
				}

				if (activar() && !GraphicsEnvironment.isHeadless()) {
					establecerLookAndFeel();
					if (!Consola.tiene_registro_de_launcher(consolas)) {
						obtenerConsolaDeLauncher(utc);
					}
				}

				historia_mods();

				// Doble seguridad: aunque analizar() ya espera, llamamos aqui para
				// que el log quede claro y para que cualquier otra ruta que no pase
				// por analizar() tampoco se quede sin sincronizar.
				esperarAnalizadorEnVivoSiActivo();

				Instant luego = Instant.now();
				recargar(true, luego);
				System.gc();

				/*
				 * En headless siempre se devuelve la ruta local, incluso cuando el análisis no
				 * encontró errores. Se imprime al final para que scripts y servicios puedan
				 * usar la última línea no vacía de stdout como valor de retorno.
				 */
				if (GraphicsEnvironment.isHeadless()) {
					CrashDetectorLogger.log("headless ");

					if (devolverResultadoCLI && !esInformeCLIValido(local)) {
						codigoSalidaCLI = CODIGO_INFORME_INVALIDO;
						System.err.println("CrashDetector no pudo validar el informe HTML generado.");
					} else {
						if (activar()) {
							System.out.println(idioma.local_headless(enlace));
						}
						imprimirLocalEnStdout();
					}
					fin(latch);
				}

				if (activar()) {
					CrashDetectorLogger.log("activar ");
					establecerLookAndFeel();
					registrarCanariosPorDefecto();

					CrashDetectorLogger.log("no headless ");

					final PrincipalGUI gui = TipoGUI.PRINCIPAL.obtenerGUIPredeterminado(PrincipalGUIEstiloLanzer.ID,
							() -> {
								return new PrincipalGUIEstiloLanzer();
							});
					CrashDetectorLogger.log("tiene principal gui");

					SwingUtilities.invokeLater(() ->

					gui.constructir(utc, latch)

					);
				} else {
					fin(latch);
				}

//				try {
//					latch.await(); // Muerte cunado el popup se cerrada
//				} catch (InterruptedException e) {
//					Thread.currentThread().interrupt();
//				}

				break;

			}

//			try {
//				Thread.sleep(4000);
//			} catch (InterruptedException e) {
//				Thread.currentThread().interrupt();
//				break;
//			}
		}
	}

	/**
	 * Imprime exactamente el valor actual de {@link #local} en stdout.
	 *
	 * La llamada a flush es importante para CLI, cloud, contenedores y Ansible,
	 * porque el proceso termina inmediatamente después.
	 */
	private static void salirMonitorCLI(int codigo) {
		codigoSalidaCLI = codigo;
		if (devolverResultadoCLI) {
			System.exit(codigo);
		}
	}

	private static boolean esInformeCLIValido(String ruta) {
		if (ruta == null || ruta.trim().isEmpty()) {
			return false;
		}
		File informe = new File(ruta);
		if (!informe.isFile() || !informe.canRead() || informe.length() == 0) {
			return false;
		}
		try {
			String contenido = new String(Files.readAllBytes(informe.toPath()), StandardCharsets.UTF_8);
			String minusculas = contenido.toLowerCase(java.util.Locale.ROOT);
			return minusculas.contains("<html") || minusculas.contains("<!doctype") || minusculas.contains("<body");
		} catch (IOException e) {
			return false;
		}
	}

	private static void imprimirLocalEnStdout() {
		String rutaLocal = local;

		if (rutaLocal == null || rutaLocal.trim().isEmpty()) {
			System.err.println("CrashDetector no pudo generar una ruta local de resultado.");
			System.err.flush();
			return;
		}

		System.out.println(rutaLocal);
		System.out.flush();
	}

	private static void iniciarAnalisisEnVivo(InputStream inputStream) {
		// Preparamos el latch ANTES de arrancar el hilo para evitar la
		// race condition en la que el hilo principal vea un latch null.
		latchAnalisisEnVivo = new CountDownLatch(1);
		analisisEnVivoFinalizado = false;

		Thread hilo = new Thread(() -> {
			try {
				File archivoLog = NoRegistroDeLauncherVShojo.cd_launcherlog;

				// Comprobamos si el modo IDE está activado por configuración O por argumento
				// --idemode
				boolean esModoIde = MonitorDePID.forzarIdeMode;

				// Si NO estamos en modo IDE, preparamos el archivo log en disco
				if (!esModoIde) {
					archivoLog.delete();
					archivoLog.createNewFile();
				}

				Consola consolaViva = new Consola(archivoLog.toPath());
				consolaViva.nueva = true;
				consolaViva.analizadaEnVivo = true; // Evita que se reanalice en el recargar post-crash
				consolaViva.verificacion_de_stacktrace = new VerificacionDeStackTrace(consolaViva);

				// La añadimos a la lista global para que sus errores se muestren en la GUI
				MonitorDePID.consolas.add(consolaViva);

				// Usar el analizador EXISTENTE (MonitorDePID.analizador)
				MotorAnalisisMultinucleo nuevo = new MotorAnalisisMultinucleo(analizador);

				// Buffer temporal para armar las lineas que se enviaran a la consola
				StringBuilder bufferConsola = new StringBuilder();

				// Si estamos en modo IDE, fos será null y no escribiremos en disco
				final FileOutputStream fos = esModoIde ? null : new FileOutputStream(archivoLog, true);

				try {
					// Bifurcamos el InputStream: enviamos a la consola y (si no es modo IDE) al
					// archivo
					InputStream teeStream = new InputStream() {
						@Override
						public int read() throws IOException {
							int b = inputStream.read();
							if (b != -1) {
								if (fos != null) {
									fos.write(b);
								}

								if (b == '\n') {
									String linea = bufferConsola.toString();
									bufferConsola.setLength(0);
									if (!linea.trim().isEmpty()) {
										CrashDetectorLogger.enviarALaConsola(linea);
									}
								} else if (b != '\r') {
									bufferConsola.append((char) b);
								}
							}
							return b;
						}

						@Override
						public int read(byte[] b, int off, int len) throws IOException {
							int read = inputStream.read(b, off, len);
							if (read > 0) {
								if (fos != null) {
									fos.write(b, off, read);
								}

								String trozo = new String(b, off, read, java.nio.charset.StandardCharsets.UTF_8);
								for (String parte : trozo.split("\n", -1)) {
									if (parte.endsWith("\r")) {
										parte = parte.substring(0, parte.length() - 1);
									}
									if (!parte.trim().isEmpty()) {
										CrashDetectorLogger.enviarALaConsola(parte);
									}
								}
							}
							return read;
						}
					};

					nuevo.analizarEnVivo(consolaViva, teeStream, analizador.obtenerVerificacionesUnion());

					if (fos != null) {
						fos.flush();
					}
				} finally {
					// Nos aseguramos de cerrar el archivo si fue abierto
					if (fos != null) {
						try {
							fos.close();
						} catch (IOException ignored) {
						}
					}
				}

				CrashDetectorLogger.log("[EnVivo] Stream cerrado. Análisis en vivo finalizado.");

			} catch (Exception e) {
				CrashDetectorLogger.logException(e);
			} finally {
				// SIEMPRE liberamos el latch, incluso si algo fallo, para no
				// dejar bloqueado al hilo principal esperando indefinidamente.
				analisisEnVivoFinalizado = true;
				CountDownLatch l = latchAnalisisEnVivo;
				if (l != null) {
					l.countDown();
				}
			}
		}, "CD-AnalisisEnVivo");
		hilo.setDaemon(true);

		// Asignamos la referencia al hilo y activamos el flag de streaming
		// ANTES de arrancar el hilo.
		hiloAnalisisEnVivo = hilo;
		enStreamingMode = true;
		hilo.start();
	}

	/**
	 * Volca el InputStream al archivo cd_launcherlog y a la consola de desarrollo
	 * SIN realizar analisis en vivo.
	 *
	 * Se utiliza cuando ANALISIS_EN_VIVO esta desactivado pero aun asi queremos
	 * conservar la salida del juego que nos llega por stdin. De este modo el
	 * analizador post-crash podra leer el archivo y detectar los problemas como si
	 * fuera un log normal.
	 * 
	 * Si IDE_MODE esta activado, solo se envia a la consola de desarrollo y se
	 * omite la escritura del archivo cd_launcherlog.
	 */
	private static void iniciarVolcadoDeStream(InputStream inputStream) {
		Thread hilo = new Thread(() -> {
			File archivoLog = NoRegistroDeLauncherVShojo.cd_launcherlog;
			try {
				// Comprobamos si el modo IDE está activado por configuración O por argumento
				// --idemode
				boolean esModoIde = MonitorDePID.forzarIdeMode;

				// Si NO estamos en modo IDE, preparamos el archivo
				if (!esModoIde) {
					archivoLog.delete();
					archivoLog.createNewFile();
				}

				// Si estamos en modo IDE, fos será null
				final FileOutputStream fos = esModoIde ? null : new FileOutputStream(archivoLog, true);

				try {
					byte[] buf = new byte[8192];
					int n;
					while ((n = inputStream.read(buf)) != -1) {
						// 1) Escribir al archivo si no estamos en modo IDE
						if (fos != null) {
							fos.write(buf, 0, n);
							fos.flush();
						}

						// 2) Enviar a la consola de desarrollo
						String trozo = new String(buf, 0, n, java.nio.charset.StandardCharsets.UTF_8);
						for (String parte : trozo.split("\n", -1)) {
							if (parte.endsWith("\r")) {
								parte = parte.substring(0, parte.length() - 1);
							}
							if (!parte.trim().isEmpty()) {
								CrashDetectorLogger.enviarALaConsola(parte);
							}
						}
					}
				} finally {
					if (fos != null) {
						try {
							fos.close();
						} catch (IOException ignored) {
						}
					}
				}

				CrashDetectorLogger.log("[VolcadoStream] Stream cerrado. Volcado finalizado.");

			} catch (Exception e) {
				CrashDetectorLogger.logException(e);
			}
		}, "CD-VolcadoStream");
		hilo.setDaemon(true);

		hilo.start();
	}

	/**
	 * Si el analisis en vivo esta activo, espera a que el hilo de streaming termine
	 * por completo antes de continuar.
	 *
	 * Esto corrige la race condition en la que, si el juego crashea muy rapido, el
	 * hilo principal entra a analizar() antes de que el hilo de streaming haya
	 * terminado de procesar el stream. Sin esta espera, los resultados del analisis
	 * en vivo se perderian o se produciria una ConcurrentModificationException
	 * sobre los errores de la consola viva.
	 */
	public static void esperarAnalizadorEnVivoSiActivo() {
		if (!enStreamingMode) {
			return;
		}

		CrashDetectorLogger.log("[EnVivo] Esperando a que el analisis en vivo termine...");

		// 1) Esperar al latch (se libera en el finally del hilo de streaming)
		CountDownLatch latch = latchAnalisisEnVivo;
		if (latch != null) {
			try {
				latch.await();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		// 2) Por seguridad, tambien hacemos join del hilo por si el latch
		// se hubiera liberado pero el hilo aun estuviera en su bloque finally.
		Thread hilo = hiloAnalisisEnVivo;
		if (hilo != null && hilo.isAlive()) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		CrashDetectorLogger.log("[EnVivo] Analisis en vivo terminado. Procediendo con el analisis final.");
	}

 public static void establecerLookAndFeel() {
		ConfigString configuracionLookAndFeel = ConfigString.de("lf", "nativo");

		String valor = configuracionLookAndFeel.obtener();

		/*
		 * Si la configuración no existe o está vacía, se utiliza la opción "nativo"
		 * como valor predeterminado.
		 */
		if (valor == null || valor.trim().isEmpty()) {
			valor = "nativo";
		} else {
			valor = valor.trim();
		}

		/*
		 * Cuando el usuario selecciona "nativo", se carga directamente la apariencia
		 * nativa del sistema sin restricciones por plataforma.
		 */
		if ("nativo".equalsIgnoreCase(valor)) {
			establecerLookAndFeelNativo();
			CrashDetectorGUI.instalarAjusteDeContraste();
			return;
		}

		try {
			/*
			 * El valor contiene el nombre completo de una clase Look and Feel seleccionada
			 * expresamente por el usuario.
			 */
			UIManager.setLookAndFeel(valor);

		} catch (Exception | LinkageError primeraExcepcion) {
			/*
			 * Si la apariencia seleccionada expresamente no puede cargarse, se intenta
			 * utilizar la apariencia nativa.
			 */
			establecerLookAndFeelNativo();
		}
		CrashDetectorGUI.instalarAjusteDeContraste();
	}

	/**
	 * Establece la apariencia nativa del sistema.
	 *
	 * Carga directamente la apariencia nativa correspondiente al sistema operativo,
	 * sin evitar ninguna implementación específica (GTK, Windows, macOS, etc.).
	 * Si no puede cargarse, se utiliza Metal como alternativa.
	 */
	private static void establecerLookAndFeelNativo() {
		String claseNativa = UIManager.getSystemLookAndFeelClassName();

		try {
			UIManager.setLookAndFeel(claseNativa);

		} catch (Exception | LinkageError errorNativo) {
			/*
			 * Si la apariencia nativa no puede cargarse, se utiliza Metal como alternativa
			 * segura y multiplataforma.
			 */
			establecerLookAndFeelMetal();
		}
	}

	/**
	 * Establece expresamente Metal.
	 *
	 * No se utiliza getCrossPlatformLookAndFeelClassName() porque esa selección
	 * puede ser modificada mediante propiedades del sistema. Aquí se desea
	 * específicamente Metal.
	 */
	private static void establecerLookAndFeelMetal() {
		try {
			UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");

		} catch (Exception | LinkageError ignorado) {
			/*
			 * Metal forma parte de Swing y normalmente siempre está disponible.
			 *
			 * Si ocurre un fallo extraordinario, Swing conservará la apariencia que ya
			 * tuviera instalada y la aplicación podrá continuar.
			 */
		}
	}

	/**
	 * Obtiene la versión principal de Java manteniendo compatibilidad con el
	 * formato antiguo utilizado por Java 8:
	 *
	 * Java 8: "1.8" Java 17: "17" Java 24: "24"
	 */
	private static int obtenerVersionPrincipalJava() {
		String version = System.getProperty("java.specification.version", "8");

		try {
			if (version.startsWith("1.")) {
				version = version.substring(2);
			}

			int posicionPunto = version.indexOf('.');

			if (posicionPunto >= 0) {
				version = version.substring(0, posicionPunto);
			}

			return Integer.parseInt(version);

		} catch (NumberFormatException excepcion) {
			/*
			 * Si una JVM utiliza un formato de versión desconocido, se supone
			 * conservadoramente que es una versión moderna sin GTK2.
			 */
			return Integer.MAX_VALUE;
		}
	}

	/**
	 * Obtiene la ruta absoluta del JAR que contiene CrashDetector. Reusa la misma
	 * lógica que ya existe en main() para resolver "union:" y "jar:".
	 */
	public static String obtenerRutaJarCrashDetector() {
		try {
			URI uriJar = MonitorDePID.class.getProtectionDomain().getCodeSource().getLocation().toURI();
			String uriJarString = uriJar.toString();

			if (uriJarString.startsWith("union:")) { // Para Modlauncher
				uriJarString = uriJarString.replace("union:", "file://");
			}
			if (uriJarString.startsWith("jar:")) { // Quitar prefijo jar:
				uriJarString = uriJarString.substring(4);
			}

			URI cdUri = new URI(uriJarString);
			String cdPath = cdUri.getPath();

			// Mantener compatibilidad con tu patrón actual
			return new File(cdPath).getAbsolutePath().split(".jar")[0] + ".jar";

		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * CDLauncher: monitorea el proceso relanzado SIN PID.
	 *
	 * Responsabilidades EXCLUSIVAS: - Esperar terminación del proceso - Registrar
	 * exitCode - Disparar pipeline de análisis al final
	 *
	 * NO debe: - Bombear stdout/stderr - Tocar InputStream / ErrorStream - Usar
	 * inheritIO()
	 */
	public static void monitor_cdlauncher(final Process procesoJuego) {

		if (procesoJuego == null) {
			System.err.println("[CDLauncher] Proceso nulo");
			CrashDetectorLogger.enviarALaConsola("[CDLauncher] Proceso nulo");
			return;
		}

		/* Consola dev (si existe entorno gráfico) */
		try {
			abrirConsola();
		} catch (Throwable ignored) {
		}

		System.out.println("[CDLauncher] Monitoreando proceso relanzado (sin PID)...");
		CrashDetectorLogger.enviarALaConsola("[CDLauncher] Monitoreando proceso relanzado (sin PID)...");

		int exitCode = -1;

		try {
			/*
			 * waitFor() NO bloquea stdout/stderr porque esos streams ya están siendo
			 * drenados por CDLauncher
			 */
			exitCode = procesoJuego.waitFor();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		String fin = "[CDLauncher] Proceso finalizó. exitCode=" + exitCode;
		System.out.println(fin);
		CrashDetectorLogger.enviarALaConsola(fin);

		/* ===================================================== */
		/* Pipeline normal de análisis (POST-GAME) */
		/* ===================================================== */

		try {

			if (Statics.INICIO_DE_LA_APP > 0) {
				try {
					utc = Instant.ofEpochMilli(Statics.INICIO_DE_LA_APP);
				} catch (Throwable ignored) {
				}
			}

			List<Consola> consolasFinales = Consola.obtenerConsolas();
			for (Consola c : consolasFinales) {
				try {
					c.finalizarContenido(utc, false);
					if (c.nueva) {
						consolas.add(c);
					}
				} catch (Throwable ignored) {
				}
			}

			Instant ahora = Instant.now();
			recargar(true, ahora);

			/* GUI: SOLO si no es headless */
			if (!java.awt.GraphicsEnvironment.isHeadless()) {
				if (gui_principal_activo != null) {
					establecerLookAndFeel();
					javax.swing.SwingUtilities.invokeLater(new Runnable() {
						@Override
						public void run() {
							try {
								gui_principal_activo.cambiarAModoAnalizador();
								gui_principal_activo.recargar();
								gui_principal_activo.toFront();
								gui_principal_activo.requestFocus();
							} catch (Throwable t) {
								t.printStackTrace();
							}
						}
					});
				}
			}

		} catch (Throwable t) {
			t.printStackTrace();
		}
	}

	private static int esperarExitCode(Process p) {
		// Preferir waitFor() para evitar IllegalThreadStateException con exitValue()
		try {
			return p.waitFor();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			// Si interrumpen, intentar leer exitValue si ya terminó
			try {
				return p.exitValue();
			} catch (Throwable ignored) {
			}
			return -1;
		}
	}

//	private static void showPopupMessage(String message, CountDownLatch latch) {
//		SwingUtilities.invokeLater(() -> {
//			JOptionPane pane = new JOptionPane(message, JOptionPane.ERROR_MESSAGE);
//			JDialog dialog = pane.createDialog("Proceso Crash Detector");
//			dialog.setModal(true);
//			dialog.addWindowListener(new java.awt.event.WindowAdapter() {
//				@Override
//				public void windowClosed(java.awt.event.WindowEvent e) {
//					latch.countDown(); // Release the latch when the dialog is closed
//				}
//			});
//			dialog.setVisible(true);
//		});
//	}

	public static void abrirConsola() {
		// Check if the environment is not headless
		ConfigBoolean suprimir = ConfigBoolean.de("suprimir_consola_cd", false);
		if (suprimir.obtener()) {
			return;
		}

		if (!GraphicsEnvironment.isHeadless() && consola_des == null) {
			establecerLookAndFeel();
			if (ConfigMundial.obtenerInstancia().obtenerConsolaDesarrollo()) {
				ConsolaDesarrolladorGUI cons = TipoGUI.CONSOLA_DESARROLLADOR
						.obtenerGUIPredeterminado(ConsolaDesarrolladorGUITL.ID, () -> new ConsolaDesarrolladorGUITL());

				consola_des = cons;
				cons.init();
			}
		} else {
			System.out.println("No se puede abrir la consola: se ha detectado un entorno sin interfaz gráfica.");
		}
	}

	private static void registrarCanariosPorDefecto() {
		// TODO Auto-generated catch block
		CanarioDeOrdenJudicial.canarios.add(new CDPasteAsbestosstarEgoismJPCanario());
		CanarioDeOrdenJudicial.canarios.add(new CDInformesAsbestosstarEgoismJPCanario());
	}

	public static void fin(CountDownLatch latch) {
		// TODO Auto-generated catch block

		ArchivoDeCodigoError0.delete();
		// viajo_ultima_mods.toFile().delete();
		latch.countDown();
		System.exit(devolverResultadoCLI ? codigoSalidaCLI : 0);
	}

	public static void historia_mods() {

		try {
			Path directorioHistorial = Statics.carpeta.resolve("historia_mods");
			Files.createDirectories(directorioHistorial);

			File[] archivosHistorial = directorioHistorial.toFile().listFiles();
			int siguienteNumero = 0;
			if (archivosHistorial != null) {
				for (File archivo : archivosHistorial) {
					String nombre = archivo.getName();
					if (nombre.matches("\\d{6}\\.falla") || nombre.matches("\\d{6}\\.exito")) {
						int num = Integer.parseInt(nombre.substring(0, 6));
						if (num >= siguienteNumero)
							siguienteNumero = num + 1;
					}
				}
			}

			String extension = activar() ? "falla" : "exito";
			String nombreArchivo = String.format("%06d.%s", siguienteNumero, extension);
			Path archivoHistorial = directorioHistorial.resolve(nombreArchivo);

			if (ultimo_mods.toFile().exists()) {
				String contenido = new String(Files.readAllBytes(ultimo_mods), StandardCharsets.UTF_8);
				Files.write(archivoHistorial, contenido.getBytes(StandardCharsets.UTF_8));
			}
		} catch (IOException e) {
			CrashDetectorLogger.log("Error al crear historial de modlist: " + e.getMessage());
		}
	}

	/**
	 * asegura los registros son completa para 20 segundos
	 * 
	 * @param luego el tiempo ACTUAL AHORA
	 */
	private static void finalizarConsolasLentas(Instant luego) {
		// TODO Auto-generated catch block

		if (Consola.tiene_registro_de_launcher(consolas) && !consola_de_launcher_inyectado) {
			Duration duration = Duration.between(luego, Instant.now());

			// while (!tiene_mensaje_de_registro_launcher_completa && duration.getSeconds()
			// < 20) {// TODO Config para
			// tiempo
			CrashDetectorLogger.log("reincinar finalizacion " + duration.getSeconds());
			// duration = Duration.between(luego, Instant.now());
			for (Consola consola : consolas) {
				consola.finalizarContenido(utc, false);
			}

			// }

		}

	}

	public static String analizar(List<Consola> consolas) {
		// CRITICAL: si estabamos en modo streaming, PRIMERO esperamos a que
		// el hilo de analisis en vivo termine. Solo asi garantizamos que
		// consolaViva.errores_de_lectadores este completamente poblado y que
		// no haya ConcurrentModificationException ni resultados perdidos.
		esperarAnalizadorEnVivoSiActivo();

		// Si no estábamos en streaming, creamos un nuevo analizador limpio
		if (analizador == null || !enStreamingMode) {
			analizador = new Analizador();
			// Al crear uno nuevo, permitimos que todo se reanalice desde cero
			for (Consola c : consolas) {
				c.analizadaEnVivo = false;
			}
		}

		// Se desactiva el streaming para esta instancia (si era true, ya aprovechamos
		// el analizador existente y ya esperamos a que terminara)
		enStreamingMode = false;

		analizador.analizar(consolas);
		return analizador.toString();
	}

	// Compatible approach (Java 7+)
	public static String leer_archivo(Path path) throws IOException {
		return new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
	}

	public static boolean activar() {
		for (Consola cons : consolas) {
			if (cons.archivo.toString().contains("crash-reports")) {
				return true;
			}
			for (Verificaciones ver : analizador.verificaciones) {
				if (ver.activado() && ver.anularNormal()) {
					return true;
				}

			}

		}
		if (ArchivoDeCodigoError0.exists()) {
			return false;
		}
		return true;
	}

	public static void obtenerConsolaDeLauncher(Instant utc) {
		// para detener el programa
		JFrame frame_blanco = new JFrame();
		frame_blanco.setUndecorated(true);
		frame_blanco.setSize(0, 0);
		frame_blanco.setLocationRelativeTo(null);
		frame_blanco.setVisible(true);

		CountDownLatch templach = new CountDownLatch(1);
		final NoRegistroLanzadorGUI noreg = TipoGUI.NO_REGISTRO_LANZER
				.obtenerGUIPredeterminado(NoRegistroDeLauncherVShojo.ID, () -> {
					return new NoRegistroDeLauncherVShojo();
				});

		SwingUtilities.invokeLater(() -> {
			noreg.preparar(frame_blanco, utc);
			noreg.init();
			noreg.addWindowListener(new java.awt.event.WindowAdapter() {
				@Override
				public void windowClosed(java.awt.event.WindowEvent e) {
					templach.countDown();
				}
			});

		});

		try {
			templach.await();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		frame_blanco.dispose();
	}

	/**
	 * Obtiene el PID actual usando RuntimeMXBean (Java 8 compatible)
	 */
	public static long obtenerPID() {
		String nombre = ManagementFactory.getRuntimeMXBean().getName();
		return Long.parseLong(nombre.split("@")[0]);
	}

	public static String jvm() {
		// Step 1: Try using ProcessHandle via reflection (Java 9+)
		try {
			Class<?> processHandleClass = Class.forName("java.lang.ProcessHandle");
			java.lang.reflect.Method ofMethod = processHandleClass.getMethod("of", long.class);
			Object optionalHandle = ofMethod.invoke(null, obtenerPID());

			if (optionalHandle != null) {
				java.lang.reflect.Method isPresentMethod = optionalHandle.getClass().getMethod("isPresent");
				boolean isPresent = (boolean) isPresentMethod.invoke(optionalHandle);

				if (isPresent) {
					java.lang.reflect.Method getMethod = optionalHandle.getClass().getMethod("get");
					Object processHandle = getMethod.invoke(optionalHandle);

					java.lang.reflect.Method infoMethod = processHandleClass.getMethod("info");
					Object processInfo = infoMethod.invoke(processHandle);

					Class<?> infoClass = Class.forName("java.lang.ProcessHandle$Info");
					java.lang.reflect.Method commandMethod = infoClass.getMethod("command");
					Object commandOpt = commandMethod.invoke(processInfo);

					if (commandOpt != null) {
						java.lang.reflect.Method isPresentOpt = commandOpt.getClass().getMethod("isPresent");
						boolean commandPresent = (boolean) isPresentOpt.invoke(commandOpt);

						if (commandPresent) {
							java.lang.reflect.Method getOpt = commandOpt.getClass().getMethod("get");
							return (String) getOpt.invoke(commandOpt);
						}
					}
				}
			}
		} catch (Exception ignored) {
			// Java viaja
		}

		return obtenerRutaEjecutable8();

	}

	/**
	 * Obtiene la ruta completa del ejecutable Java 8.
	 *
	 * Windows usa BuscarParaJava8Windows. Unix/macOS/Linux/BSD/SysV usa
	 * BuscarParaJava8Unix.
	 *
	 * Si no se encuentra Java 8, cada clase cae en la lógica vieja del sistema.
	 *
	 * @return Ruta completa del ejecutable o null si no se encuentra.
	 */
	private static String obtenerRutaEjecutable8() {
		try {
			String sistemaOperativo = System.getProperty("os.name").toLowerCase();

			if (sistemaOperativo.contains("win")) {
				return BuscarParaJava8Windows.encontrarJava8WindowsConFallback(obtenerPID());
			}

			return BuscarParaJava8Unix.encontrarJava8UnixConFallback(obtenerPID());

		} catch (Exception e) {
			System.err.println("Error al obtener ruta ejecutable: " + e.getMessage());
			return null;
		}
	}

	public static boolean viva(long pid) {
		try {
			// Intentar usar ProcessHandle (Java 9+)
			Class<?> processHandleClase = Class.forName("java.lang.ProcessHandle");
			java.lang.reflect.Method meth = processHandleClase.getMethod("of", long.class);
			Object optionalHandle = meth.invoke(null, pid);

			if (optionalHandle != null) {
				java.lang.reflect.Method isPresentMethod = optionalHandle.getClass().getMethod("isPresent");
				boolean existe = (boolean) isPresentMethod.invoke(optionalHandle);

				if (existe) {
					java.lang.reflect.Method getMethod = optionalHandle.getClass().getMethod("get");
					Object processHandle = getMethod.invoke(optionalHandle);

					java.lang.reflect.Method estaViviaMeth = processHandle.getClass().getMethod("isAlive");
					return (boolean) estaViviaMeth.invoke(processHandle);
				}
			}
			return false;
		} catch (Exception e) {
			// Si falla (Java 8 o ProcessHandle no disponible), usa el método de comandos
			// del sistema
			return viva8(pid);
		}
	}

	public static boolean viva8(long pid) {
		try {
			String os = System.getProperty("os.name").toLowerCase();

			if (os.contains("win")) {
				// Intentar con PowerShell primero
				ProcessBuilder pb = new ProcessBuilder("powershell",
						"try { Get-Process -Id " + pid + " -ErrorAction Stop; exit 0 } catch { exit 1 }");

				Process proceso = pb.start();
				int codigoSalida = proceso.waitFor();

				if (codigoSalida == 0) {
					return true; // El proceso existe
				}

				// Si PowerShell falla, usar tasklist como respaldo
				// return verificarConTasklist(pid);
			} else {
				// En Unix/Linux/macOS, usar ps
				ProcessBuilder pb = new ProcessBuilder("ps", "-p", String.valueOf(pid));
				Process proceso = pb.start();
				int codigoSalida = proceso.waitFor();
				return codigoSalida == 0;
			}
		} catch (Exception e) {
			// Error al ejecutar el comando, asumir que el proceso no existe
			return false;
		}
		return false;

	}

	/**
	 * Verifica si un proceso está activo usando tasklist en Windows
	 * 
	 * @param pid El ID del proceso a verificar
	 * @return true si el proceso existe y está activo
	 * @throws IOException Si hay un error al ejecutar el comando
	 */
//	private static boolean verificarConTasklist(pid) throws IOException, InterruptedException {
//	    ProcessBuilder pb = new ProcessBuilder("tasklist", "/FI", "PID eq " + pid, "/FO", "CSV", "/NH");
//	    Process proceso = pb.start();
//	    try (BufferedReader reader = new BufferedReader(
//	            new InputStreamReader(proceso.getInputStream()))) {
//	        
//	        String linea;
//	        while ((linea = reader.readLine()) != null) {
//	            String limpiado = linea.trim();
//	            // Si la salida contiene información del proceso, está activo
//	            if (!limpiado.isEmpty() && !limpiado.startsWith("INFO:") && !limpiado.contains("No tasks")) {
//	                return true;
//	            }
//	        }
//	    }
//	    
//	    // Si no se encontró el proceso
//	    return false;
//	}

	/**
	 * Copia un recurso desde el JAR a una ubicación en el disco, preservando
	 * archivos existentes válidos
	 * 
	 * @param ubicacionEnJar Ruta del recurso dentro del JAR
	 * @param resultado      Archivo de destino en el sistema de archivos
	 */
	public static void copiarACarpetaDesdeJar(String ubicacionEnJar, File resultado) {
		// Verificar si el archivo ya existe y es válido (con contenido)
		if (resultado.exists()) {
			// Si el archivo es válido (tamaño mayor a cero), no hacer nada
			if (resultado.length() > 0) {
				return;
			}

			// Si el archivo existe pero está vacío (0 bytes), registrar y eliminar para
			// recrearlo
			if (resultado.length() == 0) {
				if (!resultado.delete()) {
					CrashDetectorLogger
							.log("No se pudo eliminar el archivo vacío para recrearlo: " + resultado.getAbsolutePath());
					return;
				}
			}
		} else {
			// Si el archivo no existe, crear directorios necesarios
			resultado.getParentFile().mkdirs();
		}

		File archivoTemporal = null;
		try {
			CrashDetectorLogger.log("Cargando imagen " + resultado.getAbsolutePath());
			// Preparar archivo temporal
			archivoTemporal = new File(resultado.getParentFile(), resultado.getName() + ".tmp");

			try (InputStream inputStream = MonitorDePID.class.getResourceAsStream(ubicacionEnJar);
					FileOutputStream outputStream = new FileOutputStream(archivoTemporal)) {

				if (inputStream == null) {
					throw new RuntimeException("Recurso no encontrado en el JAR: " + ubicacionEnJar);
				}

				byte[] buffer = new byte[8192]; // Buffer más grande para mayor eficiencia
				int bytesRead;
				while ((bytesRead = inputStream.read(buffer)) != -1) {
					outputStream.write(buffer, 0, bytesRead);
				}
			}

			// Validar que el archivo temporal se escribió correctamente
			if (archivoTemporal.length() == 0) {
				throw new IOException("El recurso se escribió como archivo vacío: " + ubicacionEnJar);
			}

			// Mover el archivo temporal al destino final (reemplaza solo si es necesario)
			if (resultado.exists() && !resultado.delete()) {
				CrashDetectorLogger
						.log("No se pudo eliminar archivo previo para reemplazar: " + resultado.getAbsolutePath());
				return;
			}

			if (!archivoTemporal.renameTo(resultado)) {
				Files.copy(archivoTemporal.toPath(), resultado.toPath(), StandardCopyOption.REPLACE_EXISTING);
				Files.delete(archivoTemporal.toPath());
			}
		} catch (Exception e) {
			CrashDetectorLogger.log("Error al extraer recurso " + ubicacionEnJar + " al disco: " + e.getMessage());
			if (archivoTemporal != null && archivoTemporal.exists()) {
				try {
					Files.delete(archivoTemporal.toPath());
				} catch (IOException ex) {
					CrashDetectorLogger
							.log("No se pudo limpiar el archivo temporal: " + archivoTemporal.getAbsolutePath());
				}
			}
		}
	}

	/**
	 * 
	 * @param finalizar_contento si quires finalizar_contento
	 * @param luego              el tiempo ACTUAL AHORA, Solo necesitas si quieres
	 *                           finalizar_contento
	 */
	public static void recargar(boolean finalizar_contento, Instant luego) {
		StringBuilder constructor = new StringBuilder();
		Buscador.recargar();
		if (finalizar_contento) {
			finalizarConsolasLentas(luego);
		}
		for (Consola consola : consolas) {
			consola.verificacion_de_stacktrace = new VerificacionDeStackTrace(consola);
			consola.enlaces.clear();
		}
		CrashDetectorLogger.log("Analyzador Consolas");

		String res = analizar(consolas);

		if (res.replace(" ", "").equals("")) {
			constructor.append(idioma.noResultados());
		} else {
			constructor.append(res);
			resultados = true;
		}

		// CrashDetectorLogger.log("resultdos " + res);
		contenidoInforme = constructor;
		local = GeneradorDeInformacion.generarLocal(consolas, utc).getAbsolutePath();
	}

	/**
	 * Obtiene una cadena de argumento -Xmx basada en la mitad de la memoria RAM
	 * total del sistema.
	 * 
	 * @return cadena en formato "-XmxNNNNm" donde NNNN es la mitad de la RAM en
	 *         megabytes, redondeada hacia abajo. Si no se puede detectar la RAM,
	 *         devuelve "-Xmx4096m" (4 GB).
	 */
	public static String obtenerXMXPorMitadDeRAM() {
		try {
			// https://stackoverflow.com/questions/950754/how-do-i-find-the-physical-memory-size-in-java
			com.sun.management.OperatingSystemMXBean os = (com.sun.management.OperatingSystemMXBean) java.lang.management.ManagementFactory
					.getOperatingSystemMXBean();
			long memoriaTotalBytes = os.getTotalPhysicalMemorySize();

			// Si la memoria no está disponible (valor -1 o <= 0), usar valor predeterminado
			if (memoriaTotalBytes <= 0) {
				System.out.println("0 ram");
				return "-Xmx4096m"; // 4 GB por defecto
			}

			// Calcular la mitad de la memoria total
			long mitadMemoriaBytes = memoriaTotalBytes / 2;

			// Convertir a megabytes (1 MB = 1024 * 1024 bytes)
			long mitadMemoriaMB = mitadMemoriaBytes / (1024 * 1024);

			// Asegurar un mínimo razonable (ej. 512 MB)
			if (mitadMemoriaMB < 512) {
				mitadMemoriaMB = 512;
			}

			// Formatear como argumento de JVM
			System.out.println("ram " + mitadMemoriaMB);
			return "-Xmx" + mitadMemoriaMB + "m";

		} catch (Exception e) {
			// En caso de error (ej. clase no disponible en alguna JVM), usar valor seguro
			System.out.println("fgb ram");
			return "-Xmx4096m";
		}
	}

}
