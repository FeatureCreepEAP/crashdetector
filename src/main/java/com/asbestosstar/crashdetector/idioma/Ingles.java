package com.asbestosstar.crashdetector.idioma;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.Verificaciones;

public class Ingles implements Idioma {
	private final Config config = Config.obtenerInstancia(); // Assuming this is how you get the Config instance, like
																// in Espanol

	@Override
	public String codigo() {
		// TODO Auto-generated method stub
		return "en";
	}

	@Override
	public String nombre_del_idioma_espanol_minusculas_ascii() {
		return "ingles";
	}

	@Override
	public String nombre_del_idioma() {
		return "English";
	}

	@Override
	public Path imagen_bandera() {
		return Statics.carpeta.resolve("imagenes").resolve("bandera_inglaterra.png");
	}

	@Override
	public String carpeta_de_mods_no_valido() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Not a valid mods folder</span>";
	}

	@Override
	public String no_se_donde_esta_jar() {
		return "<span style='color:#" + config.obtenerColorError() + "'>I don't know where the "
				+ Statics.nombre_cd.obtener() + " JAR file is</span>";
	}

	@Override
	public String buscando_para_pid(long pid) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Looking for PID: " + String.valueOf(pid)
				+ "</span>";
	}

	@Override
	public String pid_esta_muerto(long pid) {
		return "<span style='color:#" + config.obtenerColorAdvertencia() + "'>(PID: " + String.valueOf(pid)
				+ ") is dead!</span>";
	}

	@Override
	public String no_tenemos_jvm() {
		return "<span style='color:#" + config.obtenerColorError() + "'>We don't have JVM</span>";
	}

	@Override
	public String problema_con_graficas_ati() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Updating your ATI/AMD drivers might help. Read this guide to fix it: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace()
				+ "'>Driver Update Guide</a> https://www.amd.com/en/support/download/drivers.html Download </span>";
	}

	@Override
	public String problema_con_graficas_nouveau() {
		return "<span style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Some older versions sometimes have a few issues with some Nouveau Graphics on early loading screen</span>";
	}

	@Override
	public String problema_con_graficas_general() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>You have an issue with your Graphics Drivers. If you have an AMD/ATI GPU or APU update your AMD graphics drivers. If you have an NVIDIA graphics card make sure to mark the game and all instances of javaw.exe to use the dedicated graphics card. Read this guide: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Guide to update drivers</a></span>";
	}

	@Override
	public String fmlEarlyWindow() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Your FML Early Window is failing. "
				+ "To Change this go to (.minecraft/config/fml.toml) "
				+ "Edit earlyWindowProvider to be earlyWindowProvider=\"none\" "
				+ "If you are on an M1 Mac you should also make sure you are using an ARM version of Java not an Intel x64 one. "
				+ "This is also a common issue if you have outdated Drivers. Please check this guide if on windows and turning of this does not work. <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Guide to update drivers</a></span>";
	}

	@Override
	public String no_tienes_las_dependencias_necesarias() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>You do not have all the dependencies you need:</span>";
	}

	@Override
	public String linea_de_dependencia(String linea) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>" + linea + "</span>"; // Assuming 'linea' is
																								// already in English
																								// and just needs color
	}

	@Override
	public String local_headless(String archivo) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Your " + Statics.nombre_cd.obtener()
				+ " report is here: <a href='" + archivo + "' style='color:#" + config.obtenerColorEnlace()
				+ "'>View Report</a></span>";
	}

	@Override
	public String texto_de_gui() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>This is the " + Statics.nombre_cd.obtener()
				+ " GUI. If the game closes without issues, ignore it.</span>";
	}

	@Override
	public String texto_de_boton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorBoton() + "'>View Report</span>";
	}

	@Override
	public String texto_debajo_de_buton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>View a local report in your browser.</span>";
	}

	@Override
	public String texto_de_buton_compartir_enlace() {
		return "Share Report"; // Button text, no color span needed as per Spanish version (or you can add if
								// you want)
	}

	@Override
	public String texto_debajo_de_buton_compartir_enlace() {
		return "Share report, logs will be uploaded to securelogger.net and stored on another site";
	}

	@Override
	public String problematico_jar() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Found potentially problematic JAR files (Prioritise FATAL then Higher lvl then lower ln):</b>";
	}

	@Override
	public String nivel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>lvl: </b>";
	}

	@Override
	public String posibilidad_fatal() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Possibly Fatal:</b> ";
	}

	@Override
	public String modids_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Found potentially problematic modids (Prioritise FATAL then Lower lvl then lower ln):</b>";
	}

	@Override
	public String packages_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Found potentially problematic packages (Prioritise FATAL then Lower lvl then lower ln):</b>";
	}

	@Override
	public String falta_de_clases_fatales() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You have fatal classes (FATAL) — this is very serious. Common causes include bad CoreMods or fatal dependency errors. You can use QuickFix to scan for mods with fatal classes. Missing fatal classes detected:</b>";
	}

	@Override
	public String corchetes_ondulados() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Found contents in {} (Top is most important, only top 20 shown):</b>";
	}

	@Override
	public String config_spongemixin_problematico() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Potentially Problematic SpongeMixin Config:</b> ";
	}

	@Override
	public String module_resolution_exception() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>You have mods with duplicated packages. You can fix this by removing the duplicate package (folder) from the JAR file. You can open the JAR using an archive program like WinRAR or 7-Zip, or you can change the file extension from .jar to .zip, delete the folder, and then rename it back to a .jar file.</span>";
	}

	@Override
	public String modlauncher_mods_duplicado(String linea) {
		return "<b style='color:#" + config.obtenerColorError() + "'>You have duplicate Mods</b> "
				+ linea.replace("from mod files", "from mod files");
	}

	@Override
	public String mcforge_mod_sospechoso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>MinecraftForge suspicious: This mod has a problem:</b> ";
	}

	@Override
	public String lithostichctov() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>CTOV requires lithostitched, you can install it from here <a href='https://www.curseforge.com/minecraft/mc-mods/lithostitched' style='color:#"
				+ config.obtenerColorEnlace() + "'>Lithostitched</a></b>";
	}

	@Override
	public String necesitasSodiumParaIris() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>To use Iris Shaders or Oculus, you need Sodium or a copy for another loader (Rubidium, Embedium, Bedium)</b>";
	}

	@Override
	public String kubeJSResourcePack(String mod_nombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Problem with KubeJS extension </b>" + mod_nombre;
	}

	@Override
	public String problema_con_graficas_nvidia_windows_viejo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Issues detected with NVIDIA drivers on versions prior to Windows 11." + "</span><br/><br/>"
				+ "To ensure that Minecraft (and the current JVM) uses the dedicated NVIDIA GPU, follow these steps:<br/><br/>"
				+ "1. <strong>Identify the Java executable:</strong><br/>"
				+ "   - This program is using the following Java executable: " + obtenerRutaJava() + "<br/>"
				+ "   - If you don't see a specific path, you can find the Java executable by searching for 'java.exe' on your system.<br/><br/>"
				+ "2. <strong>Open the NVIDIA Control Panel:</strong><br/>"
				+ "   - Right-click on the desktop and select 'NVIDIA Control Panel'.<br/><br/>"
				+ "3. <strong>Configure the preferred GPU:</strong><br/>"
				+ "   - In the NVIDIA Control Panel, go to 'Manage 3D settings'.<br/>"
				+ "   - Select the 'Program Settings' option.<br/>"
				+ "   - Click 'Add' and locate the previously identified Java executable (e.g., 'java.exe').<br/>"
				+ "   - Ensure it is set to use the 'High-performance NVIDIA processor'.<br/><br/>"
				+ "4. <strong>Save the changes:</strong><br/>"
				+ "   - Apply the changes and close the NVIDIA Control Panel.<br/><br/>"
				+ "5. <strong>Restart Minecraft:</strong><br/>"
				+ "   - Restart Minecraft for the changes to take effect.<br/><br/>"
				+ "If you're using Windows Server 2022 or Windows 10, these steps are valid as long as you have the latest NVIDIA drivers installed.<br/><br/>"
				+ "Note: If you can't find the NVIDIA Control Panel, make sure the NVIDIA drivers are properly installed.";
	}

	@Override
	public String problema_con_graficas_nvidia_windows_nuevo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Issues detected with NVIDIA drivers on Windows 11/Server 2025 or later." + "</span><br/><br/>"
				+ "To ensure that Minecraft (and the current JVM) uses the dedicated NVIDIA GPU, follow these steps:<br/><br/>"
				+ "1. <strong>Identify the Java executable:</strong><br/>"
				+ "   - This program is using the following Java executable: " + obtenerRutaJava() + "<br/>"
				+ "   - If you don't see a specific path, you can find the Java executable by searching for 'java.exe' on your system.<br/><br/>"
				+ "2. <strong>Open the Settings app:</strong><br/>"
				+ "   - Press <code>Win + I</code> to open the Settings app.<br/>"
				+ "   - Navigate to <strong>System > Display > Graphics</strong>.<br/><br/>"
				+ "3. <strong>Configure the preferred GPU:</strong><br/>"
				+ "   - In the 'Graphics' section, click on 'Default graphics settings'.<br/>"
				+ "   - Select 'Desktop apps' and then click 'Browse'.<br/>"
				+ "   - Locate and select the previously identified Java executable (e.g., 'java.exe').<br/>"
				+ "   - Once added, select the Java application in the list and configure it to use 'High performance (NVIDIA)'.<br/><br/>"
				+ "4. <strong>Save the changes:</strong><br/>"
				+ "   - Apply the changes and close the Settings app.<br/><br/>"
				+ "5. <strong>Restart Minecraft:</strong><br/>"
				+ "   - Restart Minecraft for the changes to take effect.<br/><br/>"
				+ "If you're using Windows 11 or Windows Server 2025+, these steps are valid as long as you have the latest NVIDIA drivers installed.<br/><br/>"
				+ "Note: If you can't find the graphics settings option, make sure the NVIDIA drivers are properly installed.";
	}

	@Override
	public String segundo60Tick() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Your Server or World has ticks longer than 60 seconds. This may be due to mods slowing down the server or hardware being too weak.</b>";
	}

	@Override
	public String noTieneMemoria() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You don't have enough RAM/Memory. You need to allocate more.</b>";
	}

	@Override
	public String theseus() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Theseus has additional issues, including failing to remove mods when you try. If you need to play with mrpack files, you can use alternative launchers such as Prism Launcher (for modrinth.com only), ATLauncher (for modrinth.com only), or Hello Minecraft Launcher (supports modrinth.com and bbsmc.net).</b>";
	}

	@Override
	public String noTieneConsolaDeLauncherCursedForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>You are using \"Skip Launcher Start\" (CurseForge App). This can sometimes cause hard-to-detect issues. This is due to the \"Skip Launcher Start\" option in older versions of the CurseForge App or in the new version. Disable it and use the \"Mojang Launcher\" option in CurseForge settings. You can watch this English video by Claws of Berk (go to 1:11) "
				+ "<a href='https://youtu.be/g847O_2LjoE?si=8Y_oj3zyyhYTrSkv&t=71' style='color: inherit;'>here</a>.</b>";
	}

	@Override
	public String faltar_de_clases_advertencia() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Warning: Missing classes detected (Warning level). Usually not critical, but can still cause issues — different from fatal class errors. Common causes include bad CoreMods or missing dependencies. You can use QuickFix to scan for mods with missing classes. Missing classes detected:</b>";
	}

	@Override
	public String noResultados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>No Results</b>";
	}

	@Override
	public String ubicacionesDeLogs() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>Log Locations:</b>";
	}

	@Override
	public String infoDeVerificaciones() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Here are your verification results. Take it slowly; usually, the correct cause is in check 1 or 2. The rest (errors 3 and above) can be used for confirmation, but they're generally cascade errors you can ignore. Failures occur in layers, so fixing the root problem will resolve this particular error today but a new unrelated error may be back at it again tommarow, as one error often prevents another from showing up in the console.</b>";
	}

	@Override
	public String versionDeJava() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Please use Java 17 for 1.17-1.20.4 and Java 21 for Anything newer, Java 8 for anything older. [Guide](https://mikumikudance.jp/index.php?title=Installing_Java_For_Minecraft). If you still have issues it could be because some mod has too new or old of files.</b>";
	}

	@Override
	public String java22() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Java 22 and above do not work on Minecraft Versions bellow 1.20.5 for most modloaders due to ASM being outdated.</b>"
				+ versionDeJava();
	}

	@Override
	public String javaObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Java is Obsolete </b>" + versionDeJava();
	}

	@Override
	public String jpms_modules_faltas(String mod_necesitas, String submod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>You need JPMS Module " + mod_necesitas + " from "
				+ submod + "</b>";
	}

	@Override
	public String null_pointer_error(String metodo, String objeto) {
		// TODO Auto-generated method stub
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Cannot invoke " + metodo + " because "
				+ objeto + " is null" + "</b>";
	}

	@Override
	public String analisisAvanzado() {
		return "Advanced Analysis";
	}

	@Override
	public String seleccionarCarpeta() {
		return "Select Folder";
	}

	@Override
	public String cadenaBusqueda() {
		return "Search String";
	}

	@Override
	public String usarRegex() {
		return "Use Regex";
	}

	@Override
	public String ignorarMayusculas() {
		return "Ignore Case";
	}

	@Override
	public String buscar() {
		return "Search";
	}

	@Override
	public String busquedaEnProgreso() {
		return "Search in Progress";
	}

	@Override
	public String noSeEncontraronResultados() {
		return "No Results Found";
	}

	@Override
	public String errorBusqueda() {
		return "Search Error";
	}

	@Override
	public String omitirYCerrar() {
		return "Skip and Close";
	}

	@Override
	public String guardarYCerrar() {
		return "Save and Close";
	}

	@Override
	public String pegaLosRegistrosAqui() {
		return "Paste the logs here";
	}

	@Override
	public String archivo() {
		return "File";
	}

	@Override
	public String incluir() {
		return "Include";
	}

	@Override
	public String abrir() {
		return "Open";
	}

	@Override
	public String endpointDeInforme() {
		return "Report Endpoint";
	}

	@Override
	public String sitoDeLogging() {
		return "Logging Site:";
	}

	@Override
	public String apiDeLogging() {
		return "Logging API:";
	}

	@Override
	public String anonimizarRegistros() {
		return "Anonymise logs";
	}

	@Override
	public String botonDeCompartirInforme() {
		return "Share Report and all selected logs";
	}

	@Override
	public String arco() {
		return "This dialogue allows you to share logs using the SecureLogger API "
				+ "at <a href=\"https://securelogger.net\">securelogger.net</a>. When you press the button to share the report, "
				+ "your report is sent to the selected endpoint (default: asbestosstar.egoism.jp) (changeable at the bottom). "
				+ "You can share all selected logs together with the report. If you do not wish to upload, do not use this dialogue! "
				+ "We do not process your report on the official endpoint (<a href=\"https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb\">https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb</a>); "
				+ "we only remove disallowed links. The code is here: <a href=\"https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/crash_detector_servidor.rb\">source code</a>. "
				+ "This is used solely to display information about your crash and the link to the logs. However, you may use a custom endpoint that might not use the same methods. "
				+ "You are using the report site " + Config.obtenerInstancia().obtenerSitoDeInformes()
				+ " and the log site " + Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado() + ". "
				+ "You can also share individual logs without a report by pressing the share buttons next to individual log names; "
				+ "the logs will go to the selected log site. " + Statics.nombre_cd.obtener()
				+ " has default log anonymisation, which attempts to remove usernames, UUIDs, "
				+ "access tokens, session IDs, IP addresses, and other data. However, it is not perfect. Nevertheless, the modpack author can disable it. "
				+ "It can be enabled or disabled via the checkbox at the bottom of this screen. You are the controller of your own data; you decide where to upload your data. "
				+ "Log sites are owned by third parties whose ownership is often hidden for privacy reasons. You assume full responsibility for managing your data and the associated risks. "
				+ Statics.nombre_cd.obtener()
				+ "’s Share Dialogue is merely an interface that allows you to manage this. "
				+ "It is important that you are aware of GDPR and ARCO. "
				+ "If you are in Europe, you can use <a href=\"https://securelogger.top\">securelogger.top</a> hosted in Germany by Hetzner. "
				+ "For more legal information, consult the following links: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf\">LFPDPPP</a>, "
				+ "<a href=\"https://eur-lex.europa.eu/legal-content/EN/TXT/PDF/?uri=CELEX:32016R0679\">GDPR</a>, "
				+ "<a href=\"https://www.ppc.go.jp/files/pdf/20220401_personal_basicpolicy.pdf\">Japan’s Basic Policy on Personal Information Protection</a>.";
	}

	@Override
	public String enlaceDelReporte() {
		return "Report Link:";
	}

	@Override
	public String resumenCompartirMomoseNina() {
		return "You can share a support report, upload individual logs or share an instance. We miss Momose Nina.";
	}

	@Override
	public String registrosIndividualesCompartir() {
		return "Individual logs";
	}

	@Override
	public String privacidadConfiguracionCompartir() {
		return "Privacy and settings";
	}

	@Override
	public String ultimoResultadoCompartir() {
		return "Latest result";
	}

	@Override
	public String guardarConfigDeCompartir() {
		return "Save Sharing Config";
	}

	@Override
	public String registroDemasiadoGrande() {
		return "The log is too large for this logging site. Please choose another one and try again.";
	}

	@Override
	public String errorConPublicarRegistro(String error) {
		return "Error publishing log " + error;
	}

	@Override
	public String apiDeRegistroNoExiste() {
		return "Logging API does not exist. Please change the logging API in the settings.";
	}

	@Override
	public String errorSSL() {
		return "You have an SSL Error. This is common with older versions of Java, "
				+ "including Java 8 versions in the default Minecraft Launcher "
				+ "and versions from sun.com and java.com. This affects many aspects, "
				+ "such as the MinecraftForge installer JAR files, the function to share " + Statics.nombre_cd.obtener()
				+ " reports when using the default endpoint, some mods that require internet, "
				+ "and some logging sites. If this happens to you while trying to share a report, "
				+ "simply attach a screenshot and select a logging site compatible " + "with older Java 8 versions.";
	}

	@Override
	public String errorJavaFMLVersion(String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Incompatible JavaFML: Requires version "
				+ requerido + ", detected " + encontrado + "</b>";
	}

	@Override
	public String errorJavaFML_MCForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Attention! JavaFML requires a specific version of Minecraft Forge</b>";
	}

	@Override
	public String errorProveedorVersion(String archivoJar, String proveedor, String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "The JAR file '" + archivoJar
				+ "' requires the language provider '" + proveedor + "' version '" + requerido
				+ "' or higher, but only version '" + encontrado + "' was found.</b>";
	}

	@Override
	public String advertenciaMalwareFalso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "ALERT! Crash Assistant is a fake malware detector. It intentionally blocks the game from launching disregarding your freedom to keep playing with the mods it targets. "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/8decd964e629100f36fc72ca2eb3c1226652f223/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/mod_list/MalwareMod.java#L7'>View MalwareMod.java code  </a>   "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/0787924a97a29fec8a83969fae3e87e30d816f22/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/loading_utils/JarInJarHelper.java#L185'>View JarInJarHelper.java code  </a>. Only this mod is on their list at this time and they are only really going after the default logging site which can be changed by the user and that only ever does anything if you explicitly choose to use the built in log sharing feature. CrashAssistant does NOT do any checks to even check which logging site is the one being set and do not explain how to change it (there is a dropdown on the bottom of the share dialogue) and no matter what site you have CrashAssistant will block the game from launching. In their message they say to do your own research, DO IT, look into the code of "
				+ Statics.nombre_cd.obtener()
				+ " and Crash Assistant and understand what they do, do NOT rely on appeal to authority.</b>";
	}

	@Override
	public String error_clase_no_encontrada_mcforge_mod_suspechoso(String idMod, String claseNoEncontrada) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "The mod '" + idMod
				+ "' has failed because the required class was not found: '" + claseNoEncontrada
				+ "'. Make sure all dependencies are installed correctly.</b>";
	}

	@Override
	public String waterMediaTL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Watermedia has blocked playing with TLauncher.</b>";
	}

	@Override
	public String optifineObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "You are using a version of Optifine for an obsolete version of Minecraft. You need to use the version of Optifine for the version of Minecraft you are using.</b>";
	}

	@Override
	public String servicioMLNoPudoCargar(String servicio) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Failed to load ModLauncher Service: </b>"
				+ servicio + ".";
	}

	@Override
	public String errorConJSONDeRegistro(String archivoJar, String recurso) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Error parsing the JSON file '" + recurso
				+ "' from the JAR file '" + archivoJar + "'. There are issues with the registration.</b>";
	}

	@Override
	public String errorVersionDependencia(String modId, String dependencia, String requerido, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Error: The mod '" + modId
				+ "' requires version '" + requerido + "' or higher of '" + dependencia + "', but found '" + actual
				+ "'." + "</span>";
	}

	@Override
	public String gpu_no_compatible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Your GPU does not support the required OpenGL version for this game version. Update your drivers or change your graphics card.</b>";
	}

	@Override
	public String recomendacionMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Increase the memory allocated to the game or reduce the usage of mods/plugins</b>";
	}

	@Override
	public String error32BitMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "32-bit JVM detected: Cannot use more than 4GB of RAM. "
				+ "Install a 64-bit JVM to utilize all your available memory</b>";
	}

	@Override
	public String permGenError() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Critical PermGen memory error. Increase the permanent memory space or reduce the class load</b>";
	}

	public String errorCompatibilidadJava8() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Compatibility error between Java 8 and modern versions</b>";
	}

	public String errorJava9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 9+ not supported - Use Java 8 for older Forge versions</b>";
	}

	public String errorJava8Requerido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 8 required (version 52.0). Update or configure correctly</b>";
	}

	@Override
	public String errorDeBloqueTeselado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Critical compatibility error: Blocks not supported in this version. "
				+ "Ensure that mod and server versions are compatible</b>";
	}

	@Override
	public String errorMonitorLWJGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Monitor configuration error: "
				+ "Failed to set screen mode. " + "Check:</b>" + "<br>- Multi-monitor configuration"
				+ "<br>- Updated graphics card drivers" + "<br>- System-supported resolution";
	}

	@Override
	public String errorOpcionesGCJava() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Java options error: "
				+ "Conflicting garbage collector options. "
				+ "Ensure you don't combine multiple GC algorithms in JVM parameters</b>";
	}

	@Override
	public String errorConfigMCForge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Critical NightConfig/Forge configuration error: " + "Configuration file is corrupted or incomplete. "
				+ "This can be caused by empty configuration files (often 0 bytes) in the 'config' folder in older or custom versions of NightConfig. "
				+ "For most versions, Night Config Fixes will resolve the issue, but if you are using an incompatible or custom version of NightConfig, you will need to delete the configuration files manually. "
				+ "This issue is more common in older MC Forge versions (which include NightConfig) and in older FabricMC mods that bundle NightConfig, but it can also occur in some custom NightConfig builds. "
				+ "More information about solutions is available at <a href='https://www.curseforge.com/minecraft/mc-mods/night-config-fixes'>Night Config Fixes</a>.</b>";
	}

	@Override
	public String problema_con_graficas_intel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Intel HD Graphics driver error detected. Solutions:</b>"
				+ "<br>1. Update Intel drivers from <a href='https://www.intel.com/content/www/us/en/download-center/home.html'>intel.com</a> (minimum version 15.xx.xx.xx)"
				+ "<br>2. In Minecraft: Options → Video → Enable 'Enable VBOs' and 'VSync'"
				+ "<br>3. Allocate 1GB-2GB of RAM to the game in the launcher"
				+ "<br>4. Temporarily disable antivirus/firewall during the update";
	}

	public String nombre_de_faltar_de_clases_advertencia() {
		return "Warning: Missing classes detected";
	}

	public String nombre_de_bloque_teselado() {
		return "Block rendering error";
	}

	public String nombre_de_contenido_de_stacktrace() {
		return "Stack trace analysis";
	}

	public String nombre_de_cursed_consola() {
		return "Incomplete CurseForge console";
	}

	public String nombre_de_early_window() {
		return "Early window error (FMLEarlyWindow)";
	}

	public String nombre_de_drivers() {
		return "Video driver issues";
	}

	public String nombre_de_error_de_config_mcforge() {
		return "Corrupted MCForge configuration";
	}

	public String nombre_de_error_de_monitor_lwjgl() {
		return "Display mode failure (LWJGL)";
	}

	public String nombre_de_fabricmc_runtime_error_provided_by() {
		return "FabricMC initialisation error";
	}

	public String nombre_de_falta_module_jmps() {
		return "Missing JPMS modules";
	}

	public String nombre_de_faltar_de_clases() {
		return "Critical missing classes";
	}

	public String nombre_de_faltas_dependencias_de_modlauncher() {
		return "Missing ModLauncher dependencies";
	}

	public String nombre_de_java_versiones() {
		return "Incompatible Java versions";
	}

	public String nombre_de_faltar_de_kubejs_resourcepack() {
		return "KubeJS resource error";
	}

	public String nombre_de_lenguaje_proveedor_check() {
		return "Incompatible language provider";
	}

	public String nombre_de_faltar_de_liyhostictchctov() {
		return "Litchhost error";
	}

	public String nombre_de_malware_falso_crash_assistant() {
		return "False malware detection";
	}

	public String nombre_de_mcforge_mod_sespechoso() {
		return "Suspicious mod detected";
	}

	public String nombre_de_mods_duplicados_modlauncher() {
		return "Duplicated mods in ModLauncher";
	}

	public String nombre_de_modules_duplicados_jmps() {
		return "JPMS module conflicts";
	}

	public String nombre_de_necesitas_sodium() {
		return "Sodium required for Iris";
	}

	public String nombre_de_no_puede_analizar_json_de_registro() {
		return "Failed to parse JSON registry";
	}

	public String nombre_de_no_tiene_memoria() {
		return "Insufficient memory";
	}

	public String nombre_de_null_pointer() {
		return "Null pointer error (NullPointerException)";
	}

	public String nombre_de_opciones_java_gc_invalidas() {
		return "Invalid Java GC options";
	}

	public String nombre_de_optifine_obsoleta() {
		return "Outdated/Incompatible OptiFine";
	}

	public String nombre_de_60_segundo_trick() {
		return "Critical server tick (60s)";
	}

	public String nombre_de_servicio_de_modlauncher_no_funciona() {
		return "Failed ModLauncher services";
	}

	public String nombre_de_spongemixin_configs_problematicos() {
		return "Problematic SpongeMixing configurations";
	}

	public String nombre_de_theseus() {
		return "Theseus incompatible";
	}

	public String nombre_de_watermedia_tl() {
		return "TLauncher unsupported by WATERMeDIA";
	}

	@Override
	public String auditorias_transformer() {
		return "Transformer Audits";
	}

	@Override
	public String auditorias_transformer_detectadas() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "These are the results of the Transformer Audit contents in the Vanilla Launcher. It is generally less precise than the StackTrace analyser, but the Vanilla Launcher does not always have content for {}</b>";
	}

	@Override
	public String descripcionEscanerMCreator() {
		// TODO Auto-generated method stub
		return "This looks through your mods for MCreator mods. While most MCreator mods are just fine and there are many great MCreator mods, sometimes they have issues and they have a bad reputation. This helps identify them. Note that even the very high rated ones may not actually be mcreator, for example they may have integration with MCreator.";
	}

	@Override
	public String escanear() {
		// TODO Auto-generated method stub
		return "Scan";
	}

	@Override
	public String cargando() {
		// TODO Auto-generated method stub
		return "Loading";
	}

	@Override
	public String inicioApp() {
		return "Game/App Start";
	}

	@Override
	public String ajustesCrashDetector() {
		return Statics.nombre_cd.obtener() + " Settings";
	}

	@Override
	public String confidencialidad() {
		return "Privacy";
	}

	@Override
	public String tooltip() {
		return "Tooltip";
	}

	@Override
	public String config() {
		return "Configuration";
	}

	@Override
	public String abrirCarpeta() {
		return "Open Folder";
	}

	@Override
	public String actualizar() {
		return "Update";
	}

	@Override
	public String anadirRegistro() {
		return "Add Log";
	}

	@Override
	public String usarIdiomaDelSistema() {
		return "Use system language";
	}

	@Override
	public String volver() {
		return "Back";
	}

	@Override
	public String colorFondo() {
		return "Background colour (#RRGGBB):";
	}

	@Override
	public String colorTexto() {
		return "Text colour (#RRGGBB):";
	}

	@Override
	public String colorBoton() {
		return "Button colour (#RRGGBB):";
	}

	@Override
	public String colorCajaTexto() {
		return "Text box colour (#RRGGBB):";
	}

	@Override
	public String colorEnlace() {
		return "Link colour (#RRGGBB):";
	}

	@Override
	public String colorTitulosConsolas() {
		return "Console title colour (#RRGGBB):";
	}

	@Override
	public String colorError() {
		return "Error colour (#RRGGBB):";
	}

	@Override
	public String colorAdvertencia() {
		return "Warning colour (#RRGGBB):";
	}

	@Override
	public String colorInfo() {
		return "Info colour (#RRGGBB):";
	}

	@Override
	public String colorTitulo() {
		return "Title colour (#RRGGBB):";
	}

	@Override
	public String colorEnlaceTexto() {
		return "Link text colour (#RRGGBB):";
	}

	@Override
	public String transformacionDeMinecraftCodigo0() {
		return "Only open " + Statics.nombre_cd.obtener() + " on failure";
	}

	@Override
	public String activar_parche() {
		return "Activate Patch";
	}

	@Override
	public String noHaySolucionDisponible() {
		return "No Solution Available";
	}

	@Override
	public String error() {
		return "error";
	}

	@Override
	public String error_al_eliminar_jar() {
		return "Error deleting Jar";
	}

	@Override
	public String jar_eliminado_exitosamente() {
		return "Jar deleted successfully";
	}

	@Override
	public String exito() {
		return "success";
	}

	@Override
	public String eliminar() {
		return "delete";
	}

	@Override
	public String error_al_eliminar_paquete() {
		return "Error deleting package";
	}

	@Override
	public String paquete_eliminado_exitosamente() {
		return "Package deleted successfully";
	}

	@Override
	public String eliminar_paquete() {
		return "Delete package";
	}

	@Override
	public String no_se_encontraron_mods_con_paquete() {
		return "No mods with package found";
	}

	@Override
	public String no_se_puede_eliminar_paquete() {
		return "Cannot delete package";
	}

	@Override
	public String eliminar_jar() {
		return "Delete jar";
	}

	@Override
	public String no_se_encontraron_mods_duplicados() {
		return "No duplicate mods found";
	}

	@Override
	public String archivo_no_encontrado() {
		return "File Not Found";
	}

	@Override
	public String directorio_eliminado() {
		return "Directory Deleted";
	}

	@Override
	public String error_al_eliminar_jar_anidado() {
		return "Error deleting nested Jar";
	}

	@Override
	public String archivo_interno_no_encontrado() {
		return "Internal file not found";
	}

	@Override
	public String archivo_eliminado() {
		return "file deleted";
	}

	@Override
	public String error_al_eliminar_archivo() {
		return "error deleting file";
	}

	@Override
	public String archivo_externo_no_valido() {
		return "invalid external file";
	}

	@Override
	public String elemento_mod_eliminado() {
		return "Mod element deleted";
	}

	@Override
	public String error_al_reemplazar_jar_externo() {
		return "Error replacing external Jar";
	}

	@Override
	public String error_al_eliminar_elemento_mod() {
		return "error deleting mod element";
	}

	@Override
	public String error_al_eliminar_directorio() {
		return "error deleting directory";
	}

	@Override
	public String formato_invalido_para_jar_anidado() {
		return "invalid format for nested Jar";
	}

	@Override
	public String jar_anidado_eliminado() {
		return "nested Jar deleted";
	}

	@Override
	public String error_al_limpiar_temporales() {
		return "error clearing temporary files";
	}

	@Override
	public String mensaje_de_trace_fatal_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Fatal Trace Message Last (Not translated):</b> ";
	}

	@Override
	public String mensaje_de_trace_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Trace Message Last (Not translated):</b> ";
	}

	@Override
	public String solucionParaAdvertenciaFaltasClases() {
		return "You can search the WaifuNeoForge database to find mods. Select the game version, mod loader, and class. Use the closest matching combination. You can search once per minute.";
	}

	@Override
	public String solucionFaltasClases() {
		return "You can search the WaifuNeoForge database to find mods. Select the game version, mod loader, and class. Use the closest matching combination. You can search once per minute.";
	}

	@Override
	public String solucionParaJavaInstallar() {
		return "Both launchers have the correct Java versions but not all of them; you can install the correct Java version from the package manager on your system or using the buttons.";
	}

	@Override
	public String error_animacion_no_encontrada() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Mod with Missing Animation: " + "</b>";
	}

	@Override
	public String nombre_de_error_animacion_minecraft() {
		return "NoSuchElementException (No Element Exception) Missing Animation";
	}

	@Override
	public String no_se_encontraron_mods_para_eliminar() {
		return "No mods were found to delete";
	}

	@Override
	public String opcionesGCInvalidas() {
		return "Replace conflicting GC options with -XX:+UseG1GC";
	}

	@Override
	public String aumentarMemoriaHeap() {
		return "Increase heap memory size using the -Xmx option.";
	}

	@Override
	public String aumentarMemoriaPermgen() {
		return "Increase permgen memory size using the -XX:MaxPermSize option.";
	}

	@Override
	public String utilizarJVM64Bits() {
		return "Use a 64-bit JVM to increase available memory.";
	}

	@Override
	public String optimizarCodigo() {
		return "Optimise code to reduce memory usage and improve performance.";
	}

	@Override
	public String utilizarRecolectorBasuraEficiente() {
		return "Use an efficient garbage collector to reduce application pauses.";
	}

	@Override
	public String modulos() {
		return "Modules";
	}

	@Override
	public String paquete() {
		return "Package";
	}

	@Override
	public String solucionRegistrosMalMapeados() {
		return "There are missing IDs. Common causes are missing mods or missing item data. Common data folders are datafiedcontents/ and kubejs/ or other mod folders.";
	}

	@Override
	public String nombre_de_registros_mal_mapeados() {
		return "mismatched records";
	}

	/**
	 * Returns the error message for shutdown caused by AuthMe.
	 */
	public String mensajeCierreAuthMe() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The 'AuthMe' plugin failed to load and has shut down the server.</b> ";
	}

	/**
	 * Returns the problem name to display in the interface.
	 */
	public String nombreProblemaCierreAuthMe() {
		return "Shutdown issue caused by AuthMe";
	}

	/**
	 * Returns the solution for server shutdown due to AuthMe.
	 */
	public String solucionCierreAuthMe() {
		return "The 'stopServer' rule changed to 'true'.";
	}

	/**
	 * Returns the solution to configure the AuthMe plugin.
	 */
	public String solucionConfigurarPluginAuthMe() {
		return "Configure the AuthMe plugin (plugins/AuthMe/config.yml)";
	}

	/**
	 * Returns the solution to install a different version of the AuthMe plugin.
	 */
	public String solucionInstalarVersionDiferenteAuthMe() {
		return "Install a different version of the 'AuthMe' plugin";
	}

	/**
	 * Returns the solution to remove the AuthMe plugin.
	 */
	public String solucionEliminarPluginAuthMe() {
		return "Remove the 'AuthMe' plugin";
	}

	/**
	 * Returns the error message for corrupted worlds due to Multiverse.
	 */
	@Override
	public String mensajeProblemaCargaMultiverso(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The world '" + nombreMundo
				+ "' could not be loaded because it contains errors and is likely corrupted.</b>";
	}

	/**
	 * Returns the problem name to display in the interface.
	 */
	@Override
	public String nombreProblemaCargaMultiverso() {
		return "Multiverse world loading issue";
	}

	/**
	 * Returns the solution to repair the world.
	 */
	@Override
	public String solucionRepararMundo(String nombreMundo) {
		return "Repair the world '" + nombreMundo + "', for example using Minecraft Region Fixer or MCEdit.";
	}

	/**
	 * Returns the solution to delete the world folder.
	 */
	@Override
	public String solucionEliminarCarpetaMundo(String nombreMundo) {
		return "Delete the world folder '" + nombreMundo + "'.";
	}

	@Override
	public String mensajeConfiguracionPermissionsEx() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The configuration for the 'PermissionsEx' extension is invalid.</b> ";
	}

	@Override
	public String nombreProblemaConfiguracionPermissionsEx() {
		return "PermissionsEx configuration issue";
	}

	@Override
	public String solucionConfigurarPermissionsEx() {
		return "Configure the PermissionsEx plugin (plugins/PermissionsEx/permissions.yml)";
	}

	@Override
	public String solucionEliminarPluginPermissionsEx() {
		return "Remove the 'PermissionsEx' plugin";
	}

	@Override
	public String mensajeNombrePluginAmbiguo(String nombrePlugin, String primerPath, String segundoPath) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>There are multiple plugin files for the plugin named '" + nombrePlugin + "': '" + primerPath
				+ "' and '" + segundoPath + "'.</b> ";
	}

	@Override
	public String nombreProblemaNombrePluginAmbiguo() {
		return "Ambiguous plugin name issue";
	}

	@Override
	public String solucionEliminarPlugin(String nombrePlugin) {
		return "Remove the plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeCargaChunk() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>An exception occurred while the world was loading chunks. If it exists for your platform, FeatureRecycler may be able to resolve the issue. https://www.curseforge.com/minecraft/mc-mods/feature-recycler</b>";
	}

	@Override
	public String nombreProblemaCargaChunk() {
		return "Chunk loading exception";
	}

	@Override
	public String solucionEliminarChunk() {
		return "Remove the problematic chunk from the world, for example using MCEdit or by deleting the region file.";
	}

	@Override
	public String mensajeExcepcionComandoPlugin(String nombrePlugin, String comando) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' cannot execute the command '/" + comando + "'.</b> ";
	}

	@Override
	public String nombreProblemaExcepcionComandoPlugin() {
		return "Exception while executing plugin command";
	}

	@Override
	public String solucionInstalarVersionDiferentePlugin(String nombrePlugin) {
		return "Install a different version of the plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeDependenciaPluginUnica(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' requires the following dependency: '" + dependencia + "'.</b> ";
	}

	@Override
	public String mensajeDependenciaPluginMultiples(String nombrePlugin, List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0)
				deps.append(", ");
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' is missing the following required dependencies: " + deps.toString() + ".</b> ";
	}

	@Override
	public String nombreProblemaDependenciaPlugin() {
		return "Missing plugin dependency";
	}

	@Override
	public String solucionInstalarPlugin(String nombrePlugin) {
		return "Install the plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeVersionAPIIncompatible(String nombrePlugin, String versionAPI) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' requires API version '" + versionAPI + "' which is not compatible with the current server.</b> ";
	}

	@Override
	public String nombreProblemaVersionAPIIncompatible() {
		return "Incompatible API Version";
	}

	@Override
	public String solucionInstalarVersionServidor(String version) {
		return "Install version '" + version + "' of your server software.";
	}

	@Override
	public String mensajeMundoDuplicado(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The world '" + nombreMundo
				+ "' is a duplicate of another world and cannot be loaded.</b> ";
	}

	@Override
	public String nombreProblemaMundoDuplicado() {
		return "Duplicate World";
	}

	@Override
	public String solucionEliminarUID(String nombreMundo) {
		return "Delete the 'uid.dat' file in the world folder '" + nombreMundo + "'";
	}

	@Override
	public String solucionEliminarMundo(String nombreMundo) {
		return "Delete the world folder '" + nombreMundo + "'";
	}

	/**
	 * Returns the error message for problematic entities or block entities,
	 * detailing recovery steps according to the platform.
	 */
	@Override
	public String mensajeTickingEntidadBloque(String nombre, String tipo, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		String color = config.obtenerColorError();

		// Main message: Only descriptive text carries the error colour
		String mensajeBase = "<span style='color:#" + color + "'>The Entity or Block Entity '</span>" + nombre
				+ "<span style='color:#" + color + "'>' of type '</span>" + tipo + "<span style='color:#" + color
				+ "'>' at location </span>" + coords + "<span style='color:#" + color
				+ "'> is causing ticking errors.</span><br><br>";

		// Repair instructions
		String instrucciones = "<span style='color:#" + color + "'>" + "Recovery instructions:<br>"
				+ "1. **MCForge**: Go to '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Go to 'config/neoforge-server.toml'.<br>"
				+ "   *(Note: In local games/Singleplayer, worlds are in the 'saves' folder)*.<br>"
				+ "3. Change **removeErroringBlockEntities** and **removeErroringEntities** to **true**.<br><br>"
				+ "Other options:<br>"
				+ "- **MCEdit**: Use it to manually delete the entity at the indicated coordinates.<br>"
				+ "- **Neruina (Mod)**: May prevent the crash, but does not always work and may complicate debugging when installed."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreProblemaTickingEntidadBloque() {
		return "Problematic Block Entity";
	}

	@Override
	public String solucionEliminarEntidadBloque(String nombre, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		return "Remove the '" + nombre + "' entity at location " + coords
				+ " using MCEdit or by editing the world directly.";
	}

	@Override
	public String mensajeModDuplicadoFabric(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' has multiple versions installed.</b> ";
	}

	@Override
	public String nombreProblemaModDuplicadoFabric() {
		return "Duplicate Mod in Fabric";
	}

	@Override
	public String solucionEliminarModDuplicado(String rutaMod) {
		return "Delete the duplicate mod file: " + rutaMod;
	}

	@Override
	public String mensajeModIncompatible(String primerMod, String segundoMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mods '" + primerMod + "' and '" + segundoMod
				+ "' are incompatible with each other.</b> ";
	}

	@Override
	public String nombreProblemaModIncompatibleFabric() {
		return "Incompatible Mod in Fabric";
	}

	@Override
	public String solucionEliminarMod(String nombreMod) {
		return "Remove the mod '" + nombreMod + "'";
	}

	@Override
	public String mensajeModFatal(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' has a critical error and cannot run.</b> ";
	}

	@Override
	public String nombreProblemaModFatal() {
		return "Mod with Critical Error";
	}

	@Override
	public String mensajeModDependenciaPlural(List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0) {
				deps.append(", ");
			}
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The following mods are required but not installed: " + deps.toString() + ".</b>";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod, String dependencia, String version) {
		if (version == null || version.isEmpty()) {
			return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod + "' requires the mod '"
					+ dependencia + "' as a dependency.</b>";
		} else {
			return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod + "' requires the mod '"
					+ dependencia + "' version " + version + ".</b>";
		}
	}

	@Override
	public String nombreProblemaDependenciaMod() {
		return "Missing mod dependency";
	}

	@Override
	public String solucionInstalarMod(String nombreMod) {
		return "Install the mod '" + nombreMod + "'";
	}

	@Override
	public String solucionInstalarModConVersion(String nombreMod, String version) {
		return "Install the mod '" + nombreMod + "' with version " + version;
	}

	@Override
	public String mensajePluginTickingRegionalSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' is not compatible with Folia's regional ticking.</b> ";
	}

	@Override
	public String mensajePluginTickingRegionalPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following plugins are not compatible with Folia regional ticking: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append("'").append(plugins.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaPluginTickingRegional() {
		return "Plugin incompatible with Regional Ticking";
	}

	@Override
	public String solucionInstalarSoftwareSinTickingRegional(String software) {
		return "Install a version without regional ticking, such as " + software;
	}

	@Override
	public String mensajeModFaltanteEnDatapackSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' is missing from the datapack.</b>";
	}

	@Override
	public String mensajeModFaltanteEnDatapackPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following mods are missing from the datapack: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaModFaltanteEnDatapack() {
		return "Missing mod in datapack";
	}

	@Override
	public String mensajeModExcepcionSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' has caused an error.</b>";
	}

	@Override
	public String mensajeModExcepcionPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following mods have caused errors: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaModExcepcion() {
		return "Forge Mod with Exception";
	}

	@Override
	public String solucionInstalarVersionDiferenteMod(String nombreMod) {
		return "Install a different version of the mod '" + nombreMod + "'";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftSingular(String nombreMod, String versionMC) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' is not compatible with Minecraft version " + versionMC + ".</b>";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftPlural(List<String> mods, List<String> versionesMC) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following mods are not compatible with their respective Minecraft versions: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (Minecraft ").append(versionesMC.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaModIncompatibleConMinecraft() {
		return "Mod incompatible with Minecraft";
	}

	@Override
	public String solucionInstalarVersionForge(String versionMC) {
		return "Install a Forge version compatible with Minecraft " + versionMC;
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The mod '" + nombreMod
				+ "' is missing and required to load the world or plugin.</b>";
	}

	@Override
	public String nombreProblemaDependenciaModFaltante() {
		return "Missing mod";
	}

	@Override
	public String mensajeWorldModFaltanteSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The world was saved with the mod '" + nombreMod
				+ "' which seems to be missing.</b>";
	}

	@Override
	public String mensajeWorldModFaltantePlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The world was saved with the following mods which seem to be missing: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaWorldModFaltante() {
		return "Missing mod in world";
	}

	@Override
	public String mensajeVersionModMundoSingular(String nombreMod, String versionEsperada, String versionActual) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The world was saved with mod '" + nombreMod
				+ "' version " + versionEsperada + ", but it is now running version " + versionActual + ".</b>";
	}

	@Override
	public String mensajeVersionModMundoPlural(List<String> mods, List<String> versionesEsperadas,
			List<String> versionesActuales) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following mods have version mismatches in the saved world: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (Saved: ").append(versionesEsperadas.get(i)).append(", Current: ")
					.append(versionesActuales.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaVersionModMundo() {
		return "Mod version mismatch in saved world";
	}

	@Override
	public String mensajeVersionDowngrade() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You tried to load a world created with a newer version of Minecraft.</b>";
	}

	@Override
	public String nombreProblemaVersionDowngrade() {
		return "Attempted to load world from newer version";
	}

	@Override
	public String solucionVersionDowngrade() {
		return "Install a newer version of Minecraft.";
	}

	@Override
	public String solucionGenerarNuevoMundo() {
		return "Generate a new world.";
	}

	@Override
	public String mensajeDependenciaPluginFaltanteSingular(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' requires the following dependency: '" + dependencia + "'.</b>";
	}

	@Override
	public String mensajeDependenciaPluginFaltantePlural(List<String> plugins, List<String> dependencias) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following plugins require dependencies that are not installed: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append("'").append(plugins.get(i)).append("' (").append(dependencias.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaDependenciaPluginFaltante() {
		return "Missing plugin dependency";
	}

	@Override
	public String mensajePluginIncompatibleSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' is incompatible with the current server version.</b>";
	}

	@Override
	public String mensajePluginIncompatiblePlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following plugins are incompatible with the current server version: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(plugins.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaPluginIncompatible() {
		return "Plugin incompatible with PocketMine-MP";
	}

	@Override
	public String mensajePluginEjecucionSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>The plugin '" + nombrePlugin
				+ "' has caused an error during execution.</b>";
	}

	@Override
	public String mensajePluginEjecucionPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("The following plugins have caused errors during execution: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" and ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(plugins.get(i)).append("'");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaPluginEjecucion() {
		return "Plugin with runtime error";
	}

	@Override
	public String nombreLegacyRandomSourceMultiHilos() {
		return "LegacyRandomSource Multi Threads";
	}

	@Override
	public String mensajeLegacyRandomSourceMultiHilos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You have a problem with multiple threads accessing the LegacyRandomSource class. You can get more information using the 'Unsafe World Random Access Detector' or 'C2ME' mods.</b>";
	}

	@Override
	public String desdeUltimoExito() {
		return "Since Last Success";
	}

	@Override
	public String noHayCambios() {
		return "No Changes";
	}

	@Override
	public String desdeUltimoIntento() {
		return "Since Last Attempt";
	}

	@Override
	public String fallo() {
		return "Failed";
	}

	@Override
	public String diferentesDeLasMods() {
		return "Different From Mods";
	}

	@Override
	public String historialDeMods() {
		return "Mod History";
	}

	@Override
	public String archivo0() {
		return "File0";
	}

	@Override
	public String archivo1() {
		return "File1";
	}

	@Override
	public String comparar() {
		return "Compare";
	}

	@Override
	public String seleccionarDosArchivos() {
		return "Select Two Files";
	}

	@Override
	public String archivoExito() {
		return "Success File";
	}

	@Override
	public String archivoFalla() {
		return "Failure File";
	}

	@Override
	public String errorComparandoArchivos() {
		return "Error Comparing Files";
	}

	@Override
	public String comparando() {
		return "Comparing";
	}

	@Override
	public String con() {
		return "With";
	}

	@Override
	public String descripcionPanelHistoriaMods() {
		return "<html><body style='font-family: sans-serif; font-size: 12px;'>"
				+ "<p><b>Mod History Comparison Panel</b></p>"
				+ "<p>This panel lets you compare two mod lists from different sessions. "
				+ "Select one file from the left column and another from the right to see what changed between them.</p>"

				+ "<h3>How to use it:</h3>" + "<ol>"
				+ "<li><b>Select files:</b> Click the radio buttons next to the file names. "
				+ "Files ending in <span style='color: #4CAF50; font-weight: bold;'>.success</span> mean successful sessions, "
				+ "while those ending in <span style='color: #F44336; font-weight: bold;'>.failure</span> indicate crashes or errors.</li>"

				+ "<li><b>Automatic comparison:</b> Press the 'Compare' button to analyse both lists and show added (+) or removed (-) mods.</li>"

				+ "<li><b>View results:</b> The results are shown in colour-coded HTML format: " + "<ul>"
				+ "<li><span style='color: green;'>+ Added mod</span></li>"
				+ "<li><span style='color: red;'>- Removed mod</span></li>" + "</ul></li>" + "</ol>"

				+ "<h3>Key Features:</h3>" + "<ul>" + "<li>Supports any combination of success/failure files.</li>"
				+ "<li>Shows two-way differences for precise change tracking.</li>"
				+ "<li>Includes scrolling for long mod lists.</li>"
				+ "<li>Integrated explanatory images for better visual understanding.</li>" + "</ul>"

				+ "<p>Made with <3️ to help track changes in your configurations.</p>" + "</body></html>";
	}

	@Override
	public String tieneErrorIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "You may be experiencing an issue related to IPv6. " + "There are two solutions: "
				+ "1) Add the JVM argument <code>-Djava.net.preferIPv4Stack=true</code> to your launcher, or "
				+ "2) Use the 'QuickFix' button in " + Statics.nombre_cd.obtener()
				+ " to apply a patch that enables this setting automatically." + "</b>";
	}

	@Override
	public String parcheIPv4() {
		return "IPv4/6 Patch";
	}

	@Override
	public String carpetaHMCL() {
		return "HMCL Folder (For HelloMineCraftLauncher only)";
	}

	@Override
	public String descripcionCurseforge() {
		return "Note: No log is generated if \"Skip Launcher\" is enabled under Settings > Minecraft";
	}

	@Override
	public String descripcionPrism() {
		return "Prism/MultiMC/PolyMC/PollyMC/UltimMC/Derived: Right-click on the instance and select \"Edit Instance\". In the window that opens, look for the \"Minecraft Logs\" section or similar.<br>"
				+ "These logs contain standard output (STDOUT), which is essential for diagnosing errors.";
	}

	@Override
	public String descripcionHMCL() {
		return "HMCL (HelloMinecraftLauncher): You must select the folder where HMCL is installed and choose the \".hmcl\" folder. HMCL logs are saved here and contain important error information.<br>";
	}

	@Override
	public String descripcionFenix() {
		return "LauncherFenix: The launcher has a development tab showing detailed logs. You can find this tab in the launcher options menu.";
	}

	@Override
	public String descripcionATLauncher() {
		return "ATLauncher: There is a pop-up window displaying logs. It has buttons to copy and upload them. Logs are automatically generated when launching the game and contain critical diagnostic information.";
	}

	@Override
	public String descripcionGDLauncher() {
		return "GDLauncher: Right-click the instance and select \"Settings\". Then go to the Logs section to view important data from standard output (STDOUT).";
	}

	@Override
	public String descripcionLinksMarkdown() {
		return "Markdown Links: Paste any Markdown-formatted log links here. The system will attempt to extract log links (latest.log, launcher_log.txt, debug.log, etc.) and analyse them.";
	}

	@Override
	public String noRegistroLauncherTitulo() {
		return "Launcher Log Not Found";
	}

	@Override
	public String imagenNoEncontrada() {
		return "Image not found";
	}

	@Override
	public String noRegistroDeLauncher() {
		return "GENERIC: Select the type of launcher you're using. Launcher logs (launcher_log.txt, stdout, etc.) contain vital error details not present in latest.log. "
				+ Statics.nombre_cd.obtener()
				+ " cannot read your launcher's logs — it might not generate one, so you'll need to paste the logs manually.<br>"
				+ "For more info, see <a href=\"https://github.com/HMCL-dev/HMCL/issues/2663 \">this issue</a>. These logs include standard output (STDOUT), which is essential for diagnosing many types of errors.";
	}

	@Override
	public String faltar_de_clases_create() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Missing classes from Create detected. Create has changed significantly — many classes have been removed. Especially since Create 6 (February 2025), addons for older Create versions no longer work. QuickFix cannot fix this. You must update your Create addons, remove outdated ones, or use the correct Create version for the addons you want.</b>";
	}

	@Override
	public String faltar_de_clases_epicfight() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Missing classes from EpicFight detected. EpicFight has undergone major changes — many classes have been removed. QuickFix cannot fix this. You must update your EpicFight addons, remove outdated ones, or use the correct EpicFight version for the addons you want.</b>";
	}

	@Override
	public String openJ9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are using OpenJ9, which is not supported by this application. Many apps, including this one, do not support OpenJ9 due to differences in JVM implementation. QuickFix cannot resolve this issue automatically. You need to install a compatible JDK such as Oracle JDK, OpenJDK Hotspot, or other recommended alternatives.</b>";
	}

	@Override
	public String necesitasJDK11() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>This version of the application requires Java 11 (JDK 11) to run properly. You are using an older, incompatible version of Java. QuickFix cannot upgrade your Java automatically. You must download and install JDK 11 or a newer compatible version from the links provided in the solution.</b>";
	}

	@Override
	public String memoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You have allocated too much memory, causing the system to lack sufficient resources. This usually happens when you set RAM higher than what your system has available, or when using a 32-bit JVM that cannot handle large memory allocations.</b>";
	}

	@Override
	public String recomendacionMemoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>To fix this, reduce the amount of memory allocated to the app. The recommended maximum depends on your system, but should generally not exceed 70–80% of your total RAM. If using a 32-bit JVM, the limit is around 2–3 GB regardless of your physical RAM.</b>";
	}

	@Override
	public String disminuirMemoriaHeap() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>To reduce the heap memory allocated to the app, open your launcher settings and find the RAM option. Lower the maximum value (Xmx) to a more suitable amount. For example, if you have 8 GB of RAM, assign 3–4 GB to the app. With 16 GB, you can assign 6–8 GB. Remember to leave enough memory for your OS and other programs.</b>";
	}

	@Override
	public String forgeArchivosFaltantes(String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Essential Forge files are missing. The file '"
				+ archivo
				+ "' cannot be found in your installation. This usually happens when the Forge installation was interrupted or important files were removed. QuickFix cannot recover these files automatically. You need to reinstall Forge correctly using the official installer.</b>";
	}

	@Override
	public String forgeVersionNoEncontrada(String version, String archivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Forge cannot find the required Minecraft version. Version " + version
				+ " is needed but not found in the file '" + archivo
				+ "'. This occurs when there is a mismatch between your Minecraft version and the Forge version you are using. Make sure to download the correct Forge version that matches your Minecraft version.</b>";
	}

	@Override
	public String forgeTargetFmlclientNoEncontrado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The 'fmlclient' target required to start Forge cannot be found. This indicates that the Forge installation is incomplete or corrupted. It is likely that essential Forge files were not installed correctly. You need to reinstall Forge using the official installer.</b>";
	}

	@Override
	public String forgeClaseMinecraftFaltante() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The main Minecraft class cannot be found in the class loader. This usually indicates that the Forge installation is incomplete or that there is a conflict with other mods. Minecraft files may have been corrupted during the Forge installation. You need to reinstall Forge correctly.</b>";
	}

	@Override
	public String forgeInstallacionNoCompleta() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The Forge installation is incomplete. This may be due to an interrupted installation, deleted files, or an incompatibility with your Minecraft version. Forge requires specific files to function properly, and some are missing from your current installation.</b>";
	}

	@Override
	public String nombre_de_forge_instalacion_no_completa() {
		return "Incomplete Forge Installation";
	}

	@Override
	public String solucion_para_forge_instalacion_no_completa() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>To resolve this issue, you need to reinstall Forge correctly. Make sure to download the version appropriate for your Minecraft version and follow the full installation process without interruptions.</b>";
	}

	@Override
	public String descargar_forge_oficial() {
		return "Download Forge Officially";
	}

	@Override
	public String reinstalar_forge_correctamente() {
		return "How to Reinstall Forge Correctly";
	}

	@Override
	public String instrucciones_reinstalar_forge() {
		return "<html><body style='width: 500px;'>" + "<h3 style='color:#" + config.obtenerColorTitulo()
				+ "'>Instructions to Reinstall Forge:</h3>" + "<ol>"
				+ "<li>Download the correct Forge installer from the official site (recommended version for your Minecraft version)</li>"
				+ "<li>Close your Minecraft launcher completely</li>"
				+ "<li>Run the Forge installer as an administrator</li>"
				+ "<li>Select the 'Installer' option (not 'Installer (run client)')</li>"
				+ "<li>Choose your Minecraft profile folder in the launcher</li>"
				+ "<li>Click 'OK' and wait for the installation to complete</li>"
				+ "<li>Restart your launcher and verify that Forge appears in the profile list</li>" + "</ol>"
				+ "<p><b>Important note:</b> If you use a custom launcher, ensure you select the correct profile folder.</p>"
				+ "</body></html>";
	}

	@Override
	public String titulo_instrucciones_reinstaler_mcforge() {
		return "Instructions to Reinstall Forge";
	}

	@Override
	public String error_enlace_insatisfecho(String nombreBiblioteca) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Unsatisfied Link Error: Failed to load library "
				+ nombreBiblioteca + ". Possible solutions:<br/><br/>"
				+ "a) Add the directory containing the shared library to -Djava.library.path or -Dorg.lwjgl.librarypath.<br/>"
				+ "b) Add the JAR file containing the shared library to the classpath.<br/><br/>"
				+ "This error occurs when Minecraft cannot locate essential files for execution. "
				+ "It is usually caused by an incomplete Minecraft installation or system permission issues.</b>";
	}

	@Override
	public String nombre_de_error_enlace_insatisfecho() {
		return "Unsatisfied Link Error";
	}

	@Override
	public String solucion_para_error_enlace_insatisfecho() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Failed to load a library. Possible solutions:<br/><br/>"
				+ "a) Add the directory containing the shared library to -Djava.library.path or -Dorg.lwjgl.librarypath.<br/>"
				+ "b) Add the JAR file containing the shared library to the classpath.<br/><br/>"
				+ "These technical solutions are intended for advanced users. Most users should try "
				+ "reinstalling Minecraft before modifying these parameters.</b>";
	}

	// ==================== Mesa Software Renderer Problem ====================

	@Override
	public String problema_mesa_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mesa/llvmpipe software renderer detected</b><br/><br/>"
				+ "Minecraft is using the Mesa/llvmpipe software renderer instead of hardware acceleration. "
				+ "This causes LWJGL failures and is common on Solaris/Illumos, SPARC, and systems without a compatible GPU.<br/><br/>"
				+ "<i>The software renderer is extremely slow and does not support all OpenGL features "
				+ "that Minecraft requires. If you have a compatible GPU, make sure the drivers are installed "
				+ "correctly.</i>";
	}

	@Override
	public String nombre_problema_mesa() {
		return "Mesa/llvmpipe software renderer";
	}

	@Override
	public String solucion_para_problema_mesa_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Software renderer detected. Possible solutions:<br/><br/>"
				+ "a) Install GPU drivers compatible with OpenGL 3.2+.<br/>"
				+ "b) If you don't have a compatible GPU, consider using a system with hardware acceleration.<br/>"
				+ "c) On Solaris/Illumos, verify that Mesa and llvmpipe are up to date.<br/><br/>"
				+ "The software renderer is not suitable for Minecraft.</b>";
	}

	// ==================== Missing Native Library ====================

	@Override
	public String biblioteca_nativa_faltante(String metodoNativo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Missing native library: native method " + metodoNativo
				+ " cannot be linked. This occurs when LWJGL has no native libraries for your platform. "
				+ "Common on Solaris/Illumos, SPARC, and platforms not supported by LWJGL.</b>";
	}

	@Override
	public String nombre_biblioteca_nativa_faltante() {
		return "Missing native library";
	}

	@Override
	public String solucion_para_biblioteca_nativa_faltante_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Native method not available. Possible solutions:<br/><br/>"
				+ "a) Make sure you are using a Java version compatible with your platform.<br/>"
				+ "b) For Solaris SPARC, use <a href='https://github.com/SparcSolarisPorts/lwjgl3-sunos-builder'>SparcSolarisPorts/lwjgl3-sunos-builder</a>.<br/>"
				+ "c) For Haiku, see <a href='https://www.haikuinsider.org/play-minecraft'>HaikuInsider: Play Minecraft</a>.<br/>"
				+ "d) For FreeBSD, OpenBSD, NetBSD, check your OS ports projects for LWJGL3.<br/>"
				+ "e) Verify that LWJGL native libraries are present in -Djava.library.path.<br/>"
				+ "f) Consider building LWJGL native libraries from source for your platform.<br/><br/>"
				+ "LWJGL does not provide native libraries for all platforms.</b>";
	}

	// ==================== Error Driver DRI ====================

	@Override
	public String error_driver_dri_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>DRI software rasterization driver has crashed</b><br/><br/>"
				+ "The DRI (Direct Rendering Infrastructure) software rasterization driver (swrast_dri.so) "
				+ "has caused a SIGBUS crash during OpenGL operations. This occurs when no hardware acceleration "
				+ "is available and the system falls back to Mesa software rasterization.<br/><br/>"
				+ "<i>Software rasterization is extremely slow and prone to crashes on platforms without a compatible GPU.</i>";
	}

	@Override
	public String nombre_error_driver_dri() {
		return "DRI software rasterization driver crash";
	}

	@Override
	public String solucion_para_error_driver_dri_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>DRI driver crash. Possible solutions:<br/><br/>"
				+ "a) Install GPU drivers compatible with OpenGL 3.2+.<br/>"
				+ "b) If you are on SPARC Solaris/Illumos, use the Mesa builds from <a href='https://github.com/SparcSolarisPorts/vulkan'>SparcSolarisPorts/vulkan</a>.<br/>"
				+ "c) For other platforms, check your OS ports ecosystem or consider building native libraries from source.<br/>"
				+ "d) Update Mesa and DRI drivers to the latest available version.<br/><br/>"
				+ "Software rasterization is not suitable for Minecraft.</b>";
	}

	// ==================== Error GLXBadFBConfig ====================

	@Override
	public String error_glx_bad_fbconfig_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Cannot create OpenGL context: invalid framebuffer configuration</b><br/><br/>"
				+ "The system cannot find a framebuffer configuration compatible with Minecraft's requirements. "
				+ "This prevents the creation of the OpenGL rendering context.<br/><br/>"
				+ "<i>Common on platforms without a compatible GPU or with incomplete graphics drivers.</i>";
	}

	@Override
	public String nombre_error_glx_bad_fbconfig() {
		return "Invalid OpenGL framebuffer configuration";
	}

	@Override
	public String solucion_para_error_glx_bad_fbconfig_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>OpenGL framebuffer error. Possible solutions:<br/><br/>"
				+ "a) Install GPU drivers compatible with OpenGL 3.2+.<br/>"
				+ "b) Verify that your X11/Wayland server supports 32-bit framebuffer configurations.<br/>"
				+ "c) If using an unsupported platform, check your OS ports ecosystem or consider building native libraries from source.<br/><br/>"
				+ "Without a compatible framebuffer, Minecraft cannot render graphics.</b>";
	}

	// ==================== Error Vulkan Extension ====================

	@Override
	public String error_vulkan_extension_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Vulkan extension not available</b><br/><br/>"
				+ "The Vulkan extensions required by Minecraft are not available on your system. "
				+ "This prevents using Vulkan as a graphics backend.<br/><br/>"
				+ "<i>Vulkan may not be supported on your platform or the required extensions may not be available.</i>";
	}

	@Override
	public String nombre_error_vulkan_extension() {
		return "Vulkan extension not available";
	}

	@Override
	public String solucion_para_error_vulkan_extension_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Vulkan extension error. Possible solutions:<br/><br/>"
				+ "a) Install or update Vulkan drivers for your GPU.<br/>"
				+ "b) Verify that Vulkan is supported on your platform.<br/>"
				+ "c) If using an unsupported platform, check your OS ports ecosystem or consider building native libraries from source.<br/><br/>"
				+ "Minecraft will try to use OpenGL as a fallback if Vulkan is not available.</b>";
	}

	// ==================== Error Backend Gráfico No Disponible ====================

	@Override
	public String error_backend_grafico_no_disponible_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>No supported graphics backend was found</b><br/><br/>"
				+ "Both OpenGL and Vulkan have failed to create a rendering context. "
				+ "Minecraft cannot create the game window without a functional graphics backend.<br/><br/>"
				+ "<i>Common on officially unsupported platforms or systems without functional graphics drivers.</i>";
	}

	@Override
	public String nombre_error_backend_grafico_no_disponible() {
		return "No supported graphics backend";
	}

	@Override
	public String solucion_para_error_backend_grafico_no_disponible_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>No graphics backend. Possible solutions:<br/><br/>"
				+ "a) Install GPU drivers compatible with OpenGL 3.2+ or Vulkan.<br/>"
				+ "b) Verify that your system supports at least one graphics backend (OpenGL or Vulkan).<br/>"
				+ "c) If using an unsupported platform, check your OS ports ecosystem or consider building native libraries from source.<br/><br/>"
				+ "Without a functional graphics backend, Minecraft cannot run.</b>";
	}

	// ==================== Error LWJGL Plataforma No Soportada ====================

	@Override
	public String error_lwjgl_plataforma_no_soportada_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>LWJGL has no native libraries for your platform</b><br/><br/>"
				+ "The system platform or architecture does not match the precompiled native libraries of LWJGL. "
				+ "This prevents Minecraft from loading the libraries needed for graphics and input.<br/><br/>"
				+ "<i>LWJGL only provides native libraries for officially supported platforms (Windows, macOS, Linux x86_64).</i>";
	}

	@Override
	public String nombre_error_lwjgl_plataforma_no_soportada() {
		return "Platform not supported by LWJGL";
	}

	@Override
	public String solucion_para_error_lwjgl_plataforma_no_soportada_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>LWJGL does not support your platform. Possible solutions:<br/><br/>"
				+ "a) For Solaris SPARC, use <a href='https://github.com/SparcSolarisPorts/lwjgl3-sunos-builder'>SparcSolarisPorts/lwjgl3-sunos-builder</a>.<br/>"
				+ "b) For Haiku, see <a href='https://www.haikuinsider.org/play-minecraft'>HaikuInsider: Play Minecraft</a>.<br/>"
				+ "c) For FreeBSD, OpenBSD, NetBSD, check your OS ports projects for LWJGL3.<br/>"
				+ "d) Consider building LWJGL native libraries from source for your platform.<br/>"
				+ "e) Make sure -Djava.library.path points to the directory with compiled native libraries.<br/><br/>"
				+ "Without LWJGL native libraries, Minecraft cannot run on your platform.</b>";
	}

	// ==================== Error Cargador Vulkan ====================

	@Override
	public String error_cargador_vulkan_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Failed to load Vulkan loader</b><br/><br/>"
				+ "The Vulkan loader cannot be loaded, preventing the use of Vulkan as a graphics backend. "
				+ "This may occur if Vulkan is not installed or the loader libraries are not available.<br/><br/>"
				+ "<i>Minecraft will try to use OpenGL as a fallback if Vulkan is not available.</i>";
	}

	@Override
	public String nombre_error_cargador_vulkan() {
		return "Failed to load Vulkan loader";
	}

	@Override
	public String solucion_para_error_cargador_vulkan_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Vulkan loader error. Possible solutions:<br/><br/>"
				+ "a) Install the Vulkan loader for your operating system.<br/>"
				+ "b) Verify that Vulkan libraries are in PATH or LD_LIBRARY_PATH.<br/>"
				+ "c) If using an unsupported platform, check your OS ports ecosystem or consider building native libraries from source.<br/><br/>"
				+ "Minecraft may work with OpenGL if Vulkan is not available.</b>";
	}

	@Override
	public String conflicto_id_colision_especifico(String id, String modOrigen, String modDestino) {
		return "<b style='color:#" + config.obtenerColorError() + "'>ID Conflict: The ID <strong>" + id
				+ "</strong> is already in use by <strong>" + modOrigen + "</strong> when trying to add <strong>"
				+ modDestino
				+ "</strong>. This happens when two mods attempt to use the same ID for different elements.</b>";
	}

	@Override
	public String conflicto_id_maximo() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The maximum allowed ID range has been exceeded. This occurs when mods try to register blocks or items with IDs beyond the range supported by your Minecraft version.</b>";
	}

	@Override
	public String nombre_de_conflicto_ids() {
		return "ID Conflict";
	}

	@Override
	public String solucion_maximo_rango() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>To fix this on Minecraft 1.12.2, install <a href='https://www.curseforge.com/minecraft/mc-mods/justenoughids'>JustEnoughIDs</a>. For 1.7.10, use <a href='https://www.curseforge.com/minecraft/mc-mods/endless-ids'>EndlessIDs</a>.</b>";
	}

	@Override
	public String solucion_colision_id() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Use tools like <a href='https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/1291014-idfix-and-idfix-minus-mods-for-resolving-id'>IdFix Minus</a> or <a href='https://github.com/SS111/Minecraft-ID-Resolver'>Minecraft-ID-Resolver</a> to resolve ID conflicts.</b>";
	}

	@Override
	public String instalar_justenoughids() {
		return "Install JustEnoughIDs";
	}

	@Override
	public String instalar_endlessids() {
		return "Install EndlessIDs";
	}

	@Override
	public String usar_idfix_minus() {
		return "Use IdFix Minus or IdFix";
	}

	@Override
	public String usar_minecraft_id_resolver() {
		return "Use Minecraft-ID-Resolver";
	}

	@Override
	public String ver_documentacion_jp() {
		return "View Japanese documentation";
	}

	@Override
	public String escanearDeMCreator() {
		return "Scan MCreator";
	}

	@Override
	public String tituloArbolDeMods() {
		return "Module and Class Tree";
	}

	@Override
	public String tipoBusqueda() {
		return "Type";
	}

	@Override
	public String filtroTodos() {
		return "All";
	}

	@Override
	public String filtroPaquetes() {
		return "Packages";
	}

	@Override
	public String filtroClases() {
		return "Classes";
	}

	@Override
	public String filtroMetodos() {
		return "Methods";
	}

	@Override
	public String filtroCampos() {
		return "Fields";
	}

	@Override
	public String filtroReferenciasCampo() {
		return "Field References";
	}

	@Override
	public String filtroReferenciasMetodo() {
		return "Method References";
	}

	@Override
	public String filtroReferenciasClase() {
		return "Class References";
	}

	@Override
	public String tipBuscar() {
		return "Type here to search in the mod tree";
	}

	@Override
	public String botonBuscar() {
		return "Search";
	}

	@Override
	public String botonResetearArbol() {
		return "Reset Tree";
	}

	@Override
	public String modsCargados() {
		return "Loaded Mods";
	}

	@Override
	public String clases() {
		return "Classes";
	}

	@Override
	public String metodos() {
		return "Methods";
	}

	@Override
	public String campos() {
		return "Fields";
	}

	@Override
	public String referencias() {
		return "References";
	}

	@Override
	public String resultadosBusqueda() {
		return "Search Results";
	}

	@Override
	public String buscarReferencias() {
		return "Find References";
	}

	@Override
	public String referenciasMod() {
		return "Mod References";
	}

	@Override
	public String referenciasClase() {
		return "Class References";
	}

	@Override
	public String referenciasMetodo() {
		return "Method References";
	}

	@Override
	public String referenciasCampo() {
		return "Field References";
	}

	@Override
	public String noSeEncontraronReferencias() {
		return "No references found";
	}

	@Override
	public String detalleMod() {
		return "Mod Details:";
	}

	@Override
	public String ubicacion() {
		return "Location";
	}

	@Override
	public String nombres() {
		return "Names";
	}

	@Override
	public String modulo() {
		return "Module";
	}

	@Override
	public String detalleClase() {
		return "Class Details:";
	}

	@Override
	public String detalleMetodo() {
		return "Method Details:";
	}

	@Override
	public String detalleCampo() {
		return "Field Details:";
	}

	@Override
	public String clase() {
		return "Class";
	}

	@Override
	public String tipo() {
		return "Type";
	}

	@Override
	public String referenciasAMetodos() {
		return "References to Methods:";
	}

	@Override
	public String referenciasACampos() {
		return "References to Fields:";
	}

	@Override
	public String arbolDeMods() {
		return "Mod Tree";
	}

	@Override
	public String metodo() {
		return "Method";
	}

	@Override
	public String campo() {
		return "Field";
	}

	@Override
	public String descompilar() {
		return "Decompile";
	}

	@Override
	public String exportar() {
		return "Export";
	}

	@Override
	public String importar() {
		return "Import";
	}

	@Override
	public String errorImportar() {
		// TODO Auto-generated method stub
		return "Error Importar";
	}

	@Override
	public String estructuraImportada() {
		// TODO Auto-generated method stub
		return "Estructura Importada";
	}

	@Override
	public String estructuraExportada() {
		// TODO Auto-generated method stub
		return "Estructura Exportada";
	}

	@Override
	public String errorExportar() {
		// TODO Auto-generated method stub
		return "Error Exportar";
	}

	@Override
	public String exportando() {
		return "Exporting";
	}

	@Override
	public String exportacionTardara() {
		return "Export may take time";
	}

	@Override
	public String porFavorEspere() {
		return "Please wait";
	}

	@Override
	public String noTienesVLCBin() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>You don't have VLC binaries. WaterMedia requires VLC binaries. You need to install them manually from https://www.videolan.org/vlc/.  </b>";
	}

	@Override
	public String descargar_vlc() {
		return "Download VLC";
	}

	@Override
	public String errorCaracteresInvalidosEnNombre(String nombreModulo, String parteInvalida) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Critical error: The module name '" + nombreModulo
				+ "' contains invalid characters. The part '" + parteInvalida
				+ "' is not a valid Java identifier. This occurs when a mod uses Java reserved keywords (like 'true', 'class') or disallowed characters in its name.</b>";
	}

	@Override
	public String nombre_de_error_caracteres_invalidos() {
		return "Invalid Characters in Mod Name";
	}

	@Override
	public String paso1_caracteres_invalidos(String nombreModulo, String parteInvalida) {
		return "The mod name '" + nombreModulo + "' is invalid because it contains '" + parteInvalida
				+ "', which is a Java reserved word or an invalid character. "
				+ "Check the logs to find which mod corresponds to this name (usually the JAR file name)";
	}

	@Override
	public String paso2_caracteres_invalidos(String nombreModulo) {
		return "Go to the mod's folder and edit the <b>mods.toml</b> file inside the <b>/META-INF/</b> folder. "
				+ "Change the <b>modId</b> value to use only letters, numbers, and underscores, avoiding Java reserved keywords";
	}

	@Override
	public String paso3_caracteres_invalidos() {
		return "Example of a valid name: 'truemod_shot_enchantment' instead of 'true.shot.enchantment'. "
				+ "Remember that mod names cannot contain dots, hyphens, or Java reserved words like 'true', 'false', or 'class'";
	}

	@Override
	public String errorDependenciaModFaltante(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Critical error with mod: '" + nombreJar
				+ "'. The required 'mandatory' field is missing from its dependencies. This occurs when the mods.toml file does not specify whether a dependency is required.</b>";
	}

	@Override
	public String nombre_de_error_dependencia_mod_faltante() {
		return "Mod Dependency Missing Mandatory Field";
	}

	@Override
	public String paso1_dependencia_mod_faltante(String nombreJar) {
		return "The problematic mod is: <b>" + nombreJar
				+ "</b>. This file has an error in its dependency configuration";
	}

	@Override
	public String paso2_dependencia_mod_faltante(String nombreJar) {
		return "Open the <b>mods.toml</b> file inside the <b>/META-INF/</b> folder of the mod <b>" + nombreJar + "</b>";
	}

	@Override
	public String paso3_dependencia_mod_faltante() {
		return "In the dependencies section, ensure each entry includes <b>mandatory=true</b> or <b>mandatory=false</b> (e.g., modId=\"forge\", mandatory=true, versionRange=\"[1.21.8,)\" )";
	}

	@Override
	public String errorAccessTransformerInvalido(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Critical error with mod: '" + nombreJar
				+ "'. Invalid access transformer configuration. This occurs when the config file has incorrect syntax or references to non-existent classes/methods.</b>";
	}

	@Override
	public String nombre_de_error_access_transformer_invalido() {
		return "Invalid Access Transformer";
	}

	@Override
	public String paso1_access_transformer_invalido(String nombreJar) {
		return "The problematic mod is: <b>" + nombreJar
				+ "</b>. This mod contains an invalid access transformer configuration";
	}

	@Override
	public String paso2_access_transformer_invalido(String nombreJar) {
		return "Open the <b>accessTransformer.cfg</b> file inside the mod <b>" + nombreJar
				+ "</b> (usually in the root folder of the JAR file)";
	}

	@Override
	public String paso3_access_transformer_invalido() {
		return "Fix the access transformer syntax. Lines must follow the format: <b>access class.method</b> (e.g., public net.minecraft.world.entity.Entity.func_200560_a). Remove lines referencing classes or methods that don't exist in your Minecraft version";
	}

	@Override
	public String errorDiscrepanciaModID(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Critical error: Mismatch between the mod ID in the @Mod annotation and the mods.toml file. The mod '"
				+ nombreMod + "' cannot load because the IDs do not match.</b>";
	}

	@Override
	public String nombre_de_error_discrepancia_mod_id() {
		return "Mismatch between @Mod and mods.toml";
	}

	@Override
	public String paso1_discrepancia_mod_id(String nombreMod) {
		return "The mod '" + nombreMod
				+ "' has a mismatch between the ID in the <b>@Mod</b> annotation and the value in <b>mods.toml</b>";
	}

	@Override
	public String paso2_discrepancia_mod_id() {
		return "Ensure the ID in your main class matches the <b>modId</b> value in <b>/META-INF/mods.toml</b>. Example: <b>@Mod(\"mymod\")</b> must match <b>modId=\"mymod\"</b>";
	}

	@Override
	public String paso3_discrepancia_mod_id() {
		return "If using Gradle, run <b>clean</b> after changes to ensure resources are properly updated. Sometimes old files remain in the build folder";
	}

	@Override
	public String errorModEnPlataformaIncorrecta(String nombreClase, String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "client" : "server";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "server" : "client";

		return "<b style='color:#" + config.obtenerColorError() + "'>Critical error: Attempting to load class '"
				+ nombreClase + "' in the " + plataforma + " environment, but it is designed for " + plataformaOpuesta
				+ ". <b>Use the 'Mod Tree' feature in the sidebar to find which mod is trying to load this class</b>. "
				+ "Mods are built specifically for one platform and do not work on the other.</b>";
	}

	@Override
	public String nombre_de_error_mod_plataforma_incorrecta() {
		return "Mod on Wrong Platform";
	}

	@Override
	public String paso1_mod_plataforma_incorrecta(String nombreClase, String entornoInvalido) {
		return "In the <b>Mod Tree</b> tab (on the right), search for references to the class <b>" + nombreClase
				+ "</b> to identify which mod is causing the issue";
	}

	@Override
	public String paso2_mod_plataforma_incorrecta(String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "client" : "server";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "server" : "client";

		return "The identified mod is a <b>" + plataformaOpuesta + "</b> mod and should not be used in your "
				+ plataforma + " environment.";
	}

	@Override
	public String paso3_mod_plataforma_incorrecta() {
		return "Remove the problematic mod from your <b>mods</b> folder. If you need similar functionality for this platform, "
				+ "look for an alternative mod specifically designed for <b>client</b> or <b>server</b> as appropriate";
	}

	@Override
	public String errorMetadataModsTomlFaltante(String modIdFaltante, List<String> modsPotenciales) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Critical error: Missing metadata for modid '").append(modIdFaltante).append("'. ");

		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			mensaje.append("The following mods might be causing the issue: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				mensaje.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsPotenciales.size() > 3)
				mensaje.append(", and others...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"This happens when a mod depends on another mod that is not installed or has an incorrect mods.toml file.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_metadata_mods_toml_faltante() {
		return "Missing mods.toml Metadata";
	}

	@Override
	public String paso1_metadata_mods_toml_faltante(String modIdFaltante, List<String> modsPotenciales) {
		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			StringBuilder paso = new StringBuilder("The following mods depend on '").append(modIdFaltante)
					.append("': <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				paso.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsPotenciales.size() > 3)
				paso.append(", and others...");
			paso.append("</b>. Use the <b>Mod Tree</b> feature to confirm which mod is causing the issue");
			return paso.toString();
		}
		return "A mod is trying to depend on '" + modIdFaltante
				+ "', but this mod is not installed. Use the <b>Mod Tree</b> feature to identify the problematic mod";
	}

	@Override
	public String paso2_metadata_mods_toml_faltante(String modIdFaltante) {
		return "You have two options:<br/>" + "1. <b>Install the missing mod</b>: Find and install the mod with ID '"
				+ modIdFaltante + "'<br/>"
				+ "2. <b>Remove the dependent mod</b>: If you don't need the functionality, remove the mod that depends on '"
				+ modIdFaltante + "'";
	}

	@Override
	public String paso3_metadata_mods_toml_faltante(String modIdFaltante) {
		return "If '" + modIdFaltante + "' is a library (like 'forge', 'minecraft', 'curios'), "
				+ "ensure you have the correct versions of Minecraft and Forge installed. "
				+ "If it's a regular mod, check its download page for required dependencies";
	}

	@Override
	public String errorSistemaSonido() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Warning: Failed to initialise sound system. Sounds and music have been disabled. This error is commonly associated with SoundPhysicsMod and may be caused by conflicts with other sound libraries.</b>";
	}

	@Override
	public String nombre_de_error_sistema_sonido() {
		return "Sound System Initialisation Error";
	}

	@Override
	public String paso1_sistema_sonido() {
		return "The error is commonly related to <b>SoundPhysicsMod</b>. Check if you have the latest version compatible with your Minecraft version";
	}

	@Override
	public String paso2_sistema_sonido() {
		return "If you use other sound mods (like Sound Filters, Dynamic Surroundings, etc.), try temporarily removing SoundPhysicsMod to see if it resolves the conflict";
	}

	@Override
	public String paso3_sistema_sonido() {
		return "Check the <b>logs</b> folder for additional messages related to LWJGL or OpenAL, which may indicate issues with underlying sound libraries";
	}

	@Override
	public String errorSinListenersEnClase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Critical error: Class '").append(nombreClase)
				.append("' is registered as an event listener but contains no valid methods. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("This class is located in the following mods: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", and others...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"This happens when a class is registered to listen to events but has no methods annotated with @SubscribeEvent.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_sin_listeners_en_clase() {
		return "Class Registered Without Event Listeners";
	}

	@Override
	public String paso1_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("The problematic class is in these mods: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", and others...");
			paso.append("</b>. These mods are attempting to register events without valid methods");
			return paso.toString();
		}
		return "The class <b>" + nombreClase
				+ "</b> was registered to listen to events but has no methods with <b>@SubscribeEvent</b> annotation. Use the <b>Mod Tree</b> feature to identify which mod contains this class";
	}

	@Override
	public String paso2_sin_listeners_en_clase(String nombreClase) {
		return "In the source code, ensure that class <b>" + nombreClase + "</b> contains at least one method with: "
				+ "<b>@SubscribeEvent public void methodName(SpecificEvent event) { ... }</b>. "
				+ "If it's an inner class, make sure it is not marked as static";
	}

	@Override
	public String paso3_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder paso = new StringBuilder();

		if (!modsUbicacion.isEmpty()) {
			paso.append("For the identified mods (<b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 2); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 1)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 2)
				paso.append(", etc.");
			paso.append("</b>): ");

			if (modsUbicacion.size() == 1) {
				paso.append("contact the mod developer to fix the issue. ");
			} else {
				paso.append("contact the developers of these mods to fix the issue. ");
			}
		}

		paso.append(
				"If you are the developer, remove this class from the EventBus or add valid @SubscribeEvent methods");

		return paso.toString();
	}

	@Override
	public String errorUnionFileSystemCorrupto(String nombreArchivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Critical error: An exception 'cpw.mods.niofs.union.UnionFileSystem$UncheckedIOException' occurred while processing the file '"
				+ nombreArchivo
				+ "'. This specific error indicates the launcher failed to properly download or extract the modpack files. "
				+ "The message 'zip END header not found' reveals the JAR file is incomplete or corrupted, which is extremely common in launchers that poorly handle large file downloads. "
				+ "This issue primarily affects users of Twitch/CurseForge, Technic Launcher, and especially Luna Pixel users, as these launchers often fail to verify the full integrity of downloaded files. "
				+ "Luna Pixel users should consider switching to ATLauncher as a more stable alternative, which better handles file integrity and avoids this specific error. "
				+ "The system cannot load mods because the ZIP format is damaged, preventing Forge from reading the necessary resources to start the game.</b>";
	}

	@Override
	public String nombre_de_error_union_filesystem_corrupto() {
		return "UnionFileSystem Error - Corrupted File";
	}

	@Override
	public String paso1_union_filesystem_corrupto(String nombreArchivo) {
		return "Completely reinstall the modpack from scratch";
	}

	@Override
	public String paso2_union_filesystem_corrupto() {
		return "If you use Luna Pixel, switch to ATLauncher";
	}

	@Override
	public String paso3_union_filesystem_corrupto() {
		return "Check your internet connection and available disk space before reinstalling";
	}

	@Override
	public String habilitarProxySysOutSysErrMensaje() {
		return "Enable ProxySysOutSysErr?\n\n" + "This option allows " + Statics.nombre_cd.obtener()
				+ " to access System.out and System.err when the launcher does not provide logs.\n\n"
				+ "Should only be enabled if you cannot manually paste a log.\n\n"
				+ "Warning: This may interfere with some mods or launchers.\n\n"
				+ "Restarting the game/app is required for changes to take effect.";
	}

	@Override
	public String confirmacionTitulo() {
		return "Confirmation";
	}

	@Override
	public String proxyHabilitadoMensaje() {
		return "ProxySysOutSysErr enabled successfully.\n\n" + Statics.nombre_cd.obtener()
				+ " must be restarted for changes to take effect.";
	}

	@Override
	public String informacionTitulo() {
		return "Information";
	}

	@Override
	public String errorAzureGeckoLibInicializoPronto(boolean azureLibError, boolean geckoLibError,
			boolean connectorPresente) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");

		if (azureLibError && geckoLibError) {
			mensaje.append("Critical error: AzureLib and GeckoLib initialised too early! ");
		} else if (azureLibError) {
			mensaje.append("Critical error: AzureLib initialised too early! ");
		} else if (geckoLibError) {
			mensaje.append("Critical error: GeckoLib initialised too early! ");
		}

		mensaje.append(
				"This error occurs when trying to use Fabric mods with non-Fabric versions of these libraries. ");

		if (connectorPresente) {
			mensaje.append(
					"A compatibility mod (Sinytra Connector or specialcompatibilityoperation) was detected, indicating you're trying to run Fabric mods in a Forge or FeatureCreep environment. ");
			mensaje.append(
					"Check the 'FabricMC initialization error' in the logs to identify the specific mod causing the issue. ");
		}

		mensaje.append(
				"AzureLib and GeckoLib are essential for animation mods, but must match the correct platform (Fabric or Forge). ");
		mensaje.append("The game cannot properly load animation mods due to this initialisation conflict.");

		mensaje.append("</b>");
		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_azure_geckolib_inicializo_pronto() {
		return "Library Initialised Too Early";
	}

	@Override
	public String paso1_azure_geckolib_inicializo_pronto() {
		return "Check the 'FabricMC initialization error' in the logs to identify the problematic mod";
	}

	@Override
	public String paso2_azure_geckolib_inicializo_pronto() {
		return "Ensure you're using the correct version of AzureLib/GeckoLib for your platform (Forge or Fabric)";
	}

	@Override
	public String errorCompatibilidadC2ME() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Critical error: Incompatibility between C2ME and compatibility mods. "
				+ "This error occurs because C2ME attempts to access internal Java components restricted in environments with "
				+ "Sinytra Connector or specialcompatibilityoperation, or other Fabric/Forge compatibility mods. "
				+ "<b>C2ME is not compatible with these setups, but <a href='https://www.curseforge.com/minecraft/mc-mods/c3me'>C3ME</a> is the recommended alternative</b> that works correctly "
				+ "with connection mods. The game cannot start due to Java security permission conflicts.</b>";
	}

	@Override
	public String nombre_de_error_compatibilidad_c2me() {
		return "C2ME Incompatibility with Compatibility Mods";
	}

	@Override
	public String paso1_compatibilidad_c2me() {
		return "Remove C2ME from your mods folder";
	}

	@Override
	public String paso2_compatibilidad_c2me() {
		return "Download and install <a href='https://www.mcmod.cn/class/15818.html'>C3ME</a> instead (compatible with Sinytra Connector)";
	}

	@Override
	public String paso3_compatibilidad_c2me() {
		return "Ensure all compatibility mods (like Sinytra Connector) are updated to their latest versions";
	}

	@Override
	public String errorJEIPluginFallido(String nombreClase, String modId, String pluginId) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Critical Error: Failed to load JEI plugin for mod '" + modId + "'. The class '" + nombreClase
				+ "' (plugin ID: '" + pluginId + "') threw an error causing the game to crash during startup. "
				+ "This issue occurs when a mod has an incompatible or broken JEI integration that interrupts game initialisation.</b>";
	}

	@Override
	public String nombre_de_error_jei_plugin_fallido() {
		return "JEI Plugin Failed - Causes Crash";
	}

	@Override
	public String paso1_jei_plugin_fallido(String modId) {
		return "The mod <b>" + modId
				+ "</b> contains a broken JEI plugin causing the crash. Use the <b>Mod Tree</b> feature to confirm which mod is causing the issue";
	}

	@Override
	public String paso2_jei_plugin_fallido(String modId) {
		return "Temporarily remove the mod <b>" + modId
				+ "</b> from your mods folder to check if it resolves the crash";
	}

	@Override
	public String paso3_jei_plugin_fallido(String modId) {
		return "Look for updates for the mod <b>" + modId
				+ "</b> or contact its developer reporting the JEI plugin issue. "
				+ "In the meantime, the mod must be removed to be able to start the game";
	}

	@Override
	public String tituloLectador() {
		return "Log Reader - Crash Detector";
	}

	@Override
	public String obtenerTituloLeyenda() {
		return "COLOUR LEGEND";
	}

	@Override
	public String obtenerErrorEnLeyenda() {
		return "Critical errors";
	}

	@Override
	public String obtenerStacktraceEnLeyenda() {
		return "Stack traces";
	}

	@Override
	public String obtenerTituloError() {
		return "Error";
	}

	@Override
	public String obtenerErrorAlProcesarLinea() {
		return "An error occurred while processing the selected line";
	}

	@Override
	public String obtenerNombreError() {
		return "ERROR NAME";
	}

	@Override
	public String obtenerDescripcionError() {
		return "DETAILED DESCRIPTION";
	}

	@Override
	public String obtenerSeleccionarConsola() {
		return "SELECT LOG";
	}

	@Override
	public String obtenerNombreErrorPorDefecto() {
		return "Unidentified error";
	}

	@Override
	public String obtenerDescripcionErrorPorDefecto() {
		return "A critical error was detected in the logs. " + "Check the stack trace to identify the root cause.";
	}

	@Override
	public String obtenerErrorLecturaArchivo() {
		return "Could not read the log file. " + "Please verify the file exists and has read permissions.";
	}

	@Override
	public String obtenerEtiquetaBotonLectador() {
		return "Log Reader";
	}

	@Override
	public String errorRegistroSuscriptoresAutomaticos(String modId, String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Critical error: Failed to register automatic event subscribers for mod '").append(modId)
				.append("'. ");

		mensaje.append("Problematic class: <b>").append(nombreClase).append("</b>. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("This class is located in: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", and others...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"This error occurs when a mod tries to automatically register a class as an event subscriber, but the class cannot be loaded. ");
		mensaje.append("<b>Check other errors in the log, as the root cause may be a previous failed load</b>.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_registro_suscriptores_automaticos() {
		return "Failure in Automatic Subscriber Registration";
	}

	@Override
	public String paso1_registro_suscriptores_automaticos(String modId, String nombreClase) {
		return "The mod <b>" + modId + "</b> is trying to register the class <b>" + nombreClase
				+ "</b> as an automatic subscriber, but failed. Verify this class exists and is accessible";
	}

	@Override
	public String paso2_registro_suscriptores_automaticos(String modId, String nombreClase,
			List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder(
					"The problematic class <b>" + nombreClase + "</b> is in these files: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", and others...");
			paso.append("</b>. ");
			paso.append(
					"Use the <b>Mod Tree</b> feature to confirm which specific file contains the problematic class");
			return paso.toString();
		}
		return "The class <b>" + nombreClase + "</b> is not found in any mod file. Verify that mod <b>" + modId
				+ "</b> is installed correctly. Use the <b>Mod Tree</b> feature to help identify the issue";
	}

	@Override
	public String paso3_registro_suscriptores_automaticos(String modId) {
		return "Update mod <b>" + modId
				+ "</b> to the latest version compatible with your Minecraft and Forge versions. "
				+ "If the issue persists, contact the mod developer and report the error with the problematic class";
	}

	@Override
	public String paso4_registro_suscriptores_automaticos() {
		return "Review <b>other errors in the log</b> before this message, as the real issue may be an earlier load failure. "
				+ "Sometimes a prior error prevents necessary classes from loading for event registration";
	}

	@Override
	public String limpiado() {
		// TODO Auto-generated method stub
		return "Cleaned";
	}

	@Override
	public String original() {
		// TODO Auto-generated method stub
		return "Original";
	}

	@Override
	public String verEnConsola() {
		// TODO Auto-generated method stub
		return "View in Log";
	}

	@Override
	public String advertencia() {
		// TODO Auto-generated method stub
		return "Advertencia";
	}

	@Override
	public String fatal() {
		// TODO Auto-generated method stub
		return "Fatal";
	}

	@Override
	public String noRegistroDeBattly() {
		// TODO Auto-generated method stub
		return "BattlyLauncher does not have a log or console available for copying. You can use ProxySysOutSysErr to intercept STDOUT and STDERR by restarting the game, but ProxySysOutSysErr may conflict with mods that modify STDOUT or STDERR";
	}

	@Override
	public String noRegistroDeNightWorld() {
		// TODO Auto-generated method stub
		return "You need to enable debug mode in NightWorld's settings to obtain a launcher log. This is very important, especially because it includes STDOUT and STDERR";
	}

	@Override
	public String noRegistroDeMCServidor() {
		// TODO Auto-generated method stub
		return "You need to save or paste the content from your server's terminal, as it contains information not found in other logs, including STDOUT, STDERR, and other errors. Please paste the content from your most recent session. For the future, you can save terminal output to a file called cd_launcherlog. To avoid having to paste it, add >> cd_launcherlog after your startup command, as shown in the image. Note this will prevent display in the terminal; output will only appear in that file afterward.";
	}

	@Override
	public String errorLexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		sb.append("Critical error: LexForge transformer detected in a NeoForge environment. ");
		sb.append("</b>");

		sb.append("Involved class: <b>").append(claseReceptora).append("</b>. ");
		sb.append("The affected interface is <b>").append(interfazObjetivo).append("</b> ");
		sb.append("and the missing method is <b>").append(firmaMetodoFaltante).append("</b>. ");

		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("The class was found in: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", and others...");
			sb.append("</b>. ");
		} else {
			sb.append("No JARs containing this class were located; it may be shaded or embedded as jar-in-jar. ");
		}

		sb.append("This failure occurs when a ModLauncher transformer/service compiled for MinecraftForge/LexForge ");
		sb.append("is loaded under NeoForge with an incompatible version of the ModLauncher API. ");
		sb.append("Update or replace the component for NeoForge.");
		return sb.toString();
	}

	@Override
	public String nombre_de_LexForgeMLTransformerEnNeoForge() {
		return "LexForge Transformer Used in NeoForge";
	}

	@Override
	public String paso1_LexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante) {
		return "Identify the incompatible transformer: <b>" + claseReceptora + "</b>. " + "The expected API is <b>"
				+ interfazObjetivo + "</b> and the missing method is <b>" + firmaMetodoFaltante + "</b>. "
				+ "Check if the mod registers this class in <b>META-INF/services</b> and remove or disable it in NeoForge.";
	}

	@Override
	public String paso2_LexForgeMLTransformerEnNeoForge(List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder();
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Location of involved mod(s): <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", and others...");
			sb.append("</b>. ");
		} else {
			sb.append("No JARs containing the class were found. Check jar-in-jar and shaded dependencies. ");
		}
		sb.append("Temporarily remove those JARs or use NeoForge-compatible versions to confirm the source.");
		return sb.toString();
	}

	@Override
	public String paso3_LexForgeMLTransformerEnNeoForge() {
		return "Replace the component with a NeoForge-specific version or recompile it against the "
				+ "ModLauncher version used by NeoForge. Avoid old binaries from LexForge/MinecraftForge.";
	}

	@Override
	public String paso4_LexForgeMLTransformerEnNeoForge() {
		return "Clean your mods folder and remove duplicate jar-in-jar entries. Clear launcher cache if needed "
				+ "and restart to ensure no LexForge transformers are being loaded.";
	}

	@Override
	public String errorWaterMediaXenonIncompatible(String modNombre, String modId, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("WaterMedia cannot start: Xenon ");
		sb.append("(").append(modId).append(") ");
		if (modNombre != null && !modNombre.isEmpty())
			sb.append("[").append(modNombre).append("] ");
		sb.append("is incompatible.</b> ");
		sb.append("Remove Xenon and use Embeddium or Sodium instead. ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Detected in: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", and others...");
			sb.append("</b>.");
		}
		return sb.toString();
	}

	@Override
	public String nombreDeWaterMediaXenonIncompatible() {
		return "WaterMedia incompatible with Xenon";
	}

	@Override
	public String paso1WaterMediaXenonIncompatible(String modNombre, String modId) {
		String label = "Xenon (" + modId + ")";
		if (modNombre != null && !modNombre.isEmpty())
			label += " [" + modNombre + "]";
		return "Detected " + label + " incompatible with WaterMedia. Remove it from your profile.";
	}

	@Override
	public String paso2WaterMediaXenonIncompatible(List<String> modsUbicacion) {
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			StringBuilder sb = new StringBuilder("Locations: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", and others...");
			sb.append("</b>. Delete that JAR.");
			return sb.toString();
		}
		return "No JARs found. Check your mods folder and remove Xenon.";
	}

	@Override
	public String paso3WaterMediaXenonIncompatible() {
		return "Install Embeddium or Sodium as a replacement and restart the game.";
	}

	@Override
	public String nombreDeTaczDeflaterCerrado() {
		return "Compression error (TACZ)";
	}

	@Override
	public String errorTaczDeflaterCerrado(java.util.List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b>Deflater closed during TACZ resource copy.</b> ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Related to: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", and others");
			sb.append("</b>. ");
		}
		sb.append("<br/><b>Solution:</b> in <code>tacz/tacz-pre.toml</code>, set <code>DefaultPackDebug=true</code>. ")
				.append("If needed, generate a map first and then activate it.");
		return sb.toString();
	}

	@Override
	public String pasoTaczDeflaterCerrado() {
		return "In tacz/tacz-pre.toml, set DefaultPackDebug=true. If needed, generate a map first and then activate it.";
	}

	@Override
	public String nombreDeFuncionesDeDensidadNoVinculadas() {
		return "Unbound density functions";
	}

	@Override
	public String errorFuncionesDeDensidadNoVinculadas(java.util.List<String> claves) {
		StringBuilder sb = new StringBuilder("<b>Density functions are missing from the registry.</b> ");
		if (claves != null && !claves.isEmpty()) {
			sb.append("Missing: ");
			for (int i = 0; i < Math.min(4, claves.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append("<code>").append(claves.get(i)).append("</code>");
			}
			if (claves.size() > 4)
				sb.append(", …");
			sb.append(". ");
		}
		sb.append(
				"<br/><b>Solution:</b> install or enable the mod/datapack that defines those functions and restart. Another common cause of this issue is when you have the required mod, but it has a problem or conflict with another mod; for example, Terralith has many issues and can trigger this error and others, including JSON errors.");
		return sb.toString();
	}

	@Override
	public String pasoFuncionesDeDensidadNoVinculadas() {
		return "Install or enable the mod/datapack providing these functions and restart the game.";
	}

	@Override
	public String errorRailwaysCreate6Alfa(String claveFaltante) {
		// Short message in error colour, explicitly mentioning the mod
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Registry entry not present: ").append(claveFaltante).append(". ");
		sb.append("Common with the alpha version of Steam & Railways for Create 6.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeRailwaysCreate6Alfa() {
		return "Create 6: Steam & Railways (alpha)";
	}

	@Override
	public String pasoRailwaysCreate6Alfa() {
		return "Remove or replace the alpha version of Steam & Railways for Create 6 with a compatible version.";
	}

	@Override
	public String errorConflictoMultiworldRendimiento() {
		// Short, in error colour with direct recommendation
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Load conflict: Multiworld together with Sodium/Embeddium/Rubidium causes ")
				.append("IncompatibleClassChangeError (FabricLoader.getInstance). ")
				.append("Suggestion: remove Multiworld or the performance mod, or use compatible versions.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeConflictoMultiworldRendimiento() {
		return "Conflict: Multiworld with performance mods";
	}

	@Override
	public String pasoConflictoMultiworldRendimiento() {
		return "Uninstall Multiworld or Sodium/Embeddium/Rubidium, or update to mutually compatible versions.";
	}

	@Override
	public String problema_con_graficas_sodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Sodium detected an incompatible graphics driver. "
				+ "Update your GPU driver to the minimum required or follow the Sodium guide." + "</b>";
	}

	@Override
	public String nombreErrorContextoOpenGL() {
		return "OpenGL Context Error";
	}

	@Override
	public String errorContextoOpenGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OpenGL failed: no current context or function not available in this context. "
				+ "It could also be a video driver issue." + "</b>";
	}

	@Override
	public String paso1ErrorContextoOpenGL() {
		return "Update/reinstall your GPU drivers and restart; disable overlays and try without performance mods.";
	}

	@Override
	public String copiadoAlPortapapeles() {
		return "Link copied to clipboard.";
	}

	@Override
	public String buscarDentroDeComprimidos() {
		return "Search inside archives (.zip/.jar/.war/.ear/.fpm/.rar for Java*)";
	}

	@Override
	public String error_resolucion_textura(String recurso, String tamaño) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Texture resolution error: Cannot load "
				+ recurso + " - size: " + tamaño + "</b>";
	}

	@Override
	public String nombre_de_error_resolucion_textura() {
		return "Texture Resolution Error";
	}

	@Override
	public String solucion_resolucion_textura() {
		return "This error occurs when textures are too large or there are too many resource packs. "
				+ "Try using lower-resolution resource packs or removing some resource packs. "
				+ "Check that you haven't added custom textures with resolution exceeding the allowed limit.";
	}

	@Override
	public String error_modlauncher_path() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "ModLauncher service error: Path contains invalid characters. "
				+ "ModLauncher services cannot process paths containing non-ASCII or special characters. "
				+ "Problematic characters include: ¡, !, مرحبا, Olá, سلام, Привет, 你好, Saluton, こんにちは, 안녕하세요, and especially the '\"' character when at the end of the name. "
				+ "Common ModLauncher service components include " + Statics.nombre_cd.obtener() + ", "
				+ Config.obtenerInstancia().obtenerNombreCD()
				+ ", FeatureCreep, Vivicraft, Optifine, Sodium, clonos, Iris Shaders/Oculus, MixerLogger, CrashAssistant and Sintrya Connector. "
				+ "You can remove all services, but other issues may arise due to the path name. "
				+ "Solution: Rename the instance to use only ASCII characters (a-z, A-Z, 0-9), without spaces or special characters.</b>";
	}

	@Override
	public String nombre_error_modlauncher_path() {
		return "ModLauncher Path Error";
	}

	@Override
	public String solucion_modlauncher_path() {
		return "This error occurs when the instance path contains non-ASCII or special characters. "
				+ "ModLauncher services cannot handle these paths. "
				+ "Solution: Rename the instance to use only ASCII characters (a-z, A-Z, 0-9) and avoid spaces and special characters. "
				+ "Pay special attention to the '\"' character, which is highly problematic, especially when at the end of the name.";
	}

	@Override
	public String tituloEditorCodice() {
		return "Codice Editor";
	}

	@Override
	public String nuevo() {
		return "New";
	}

	@Override
	public String actualizarSeleccionado() {
		return "Update selected";
	}

	@Override
	public String eliminarSeleccionado() {
		return "Delete selected";
	}

	@Override
	public String exportarJSON() {
		return "Export JSON...";
	}

	@Override
	public String guardarTodo() {
		return "Save all";
	}

	@Override
	public String general() {
		return "General";
	}

	@Override
	public String id() {
		return "ID";
	}

	@Override
	public String paraBuscar() {
		return "Text to search";
	}

	@Override
	public String filtro() {
		return "Filter (id)";
	}

	@Override
	public String criticalidad() {
		return "Criticality (WARNING/ERROR/FATAL)";
	}

	@Override
	public String prioridad() {
		return "Priority";
	}

	@Override
	public String lista() {
		return "Checks";
	}

	@Override
	public String colIdioma() {
		return "Language";
	}

	@Override
	public String colNombre() {
		return "Name";
	}

	@Override
	public String colResultado() {
		return "Result";
	}

	@Override
	public String vistaJson() {
		return "JSON Preview";
	}

	@Override
	public String idiomas() {
		return "Languages (all required)";
	}

	@Override
	public String elegirFiltro() {
		return "Choose...";
	}

	@Override
	public String eligeFiltroMsg() {
		return "Select a filter";
	}

	@Override
	public String eligeFiltroTitulo() {
		return "Available filters";
	}

	@Override
	public String faltanCampos() {
		return "Fill in all mandatory general fields.";
	}

	@Override
	public String critInvalida() {
		return "Invalid criticality. Use WARNING, ERROR or FATAL.";
	}

	@Override
	public String filtroNoExiste() {
		return "The specified filter does not exist.";
	}

	@Override
	public String faltanIdiomas() {
		return "Complete name and result for all languages:";
	}

	@Override
	public String verificacionInvalida() {
		return "A verification is invalid. Please check the fields.";
	}

	@Override
	public String guardadoOk() {
		return "Saved successfully.";
	}

	@Override
	public String editorCodiceBoton() {
		return "Add reasons";
	}

	@Override
	public String descripcionEditorCodice() {
		return "You can register reasons here. You need an ID — a string without special characters, accents or spaces. For filters, you can use \"line contains\" to search for a string in a line, \"all contains\" if the log contains a string, \"regex line\" if a line matches a regex, and \"regex all\" (we suggest using the line versions). You must set the criticality: FATAL, ERROR, or WARNING for colouring. For each language, you need to enter a name and result that will appear on screen. You can add more checks or remove others. Saved upon completion.";
	}

	@Override
	public String descartarCambios() {
		return "Discard unsaved changes in the current check?";
	}

	@Override
	public String confirmacion() {
		return "Confirmation";
	}

	@Override
	public String guardarAntesDeSalir() {
		return "Do you want to save your changes before exiting?";
	}

	@Override
	public String salirSinGuardar() {
		return "Exit without saving";
	}

	@Override
	public String errorConfiguracionServicio(String clase, List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Critical error: Failed to load a modlauncher service (IDependencyLocator).<br>");
		sb.append("🔹 <b>Problematic class:</b> <code>").append(clase).append("</code><br>");

		if (mods != null && !mods.isEmpty()) {
			sb.append("🔸 <b>Affected mod:</b> ").append(String.join(", ", mods)).append("<br>");
		} else {
			sb.append(
					"🔸 <b>Mod not identified.</b> Check recently installed, development, or poorly packaged mods.<br>");
		}

		sb.append("🔸 <b>Cause:</b> The mod's <code>META-INF/services/...</code> file is corrupted, ");
		sb.append("incompatible with this version of Forge/NeoForge, or the mod is for the wrong version.<br>");
		sb.append("🔸 <b>Consequence:</b> Forge/NeoForge cannot register the mod's dependencies, ");
		sb.append("preventing the game from starting.<br>");
		sb.append("🔸 <b>Solution:</b> Update, reinstall, or remove the problematic mod. ");
		sb.append("If using development mods, ensure they are compiled for your exact Forge/NeoForge version.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombre_error_configuracion_servicio() {
		return "Service Configuration Error (IDependencyLocator)";
	}

	@Override
	public String paso1_configuracion_servicio(List<String> mods) {
		if (mods == null || mods.isEmpty()) {
			return "1. Identify the culprit mod: check recently installed or development mods.";
		}
		return "1. The problematic mod is: " + String.join(", ", mods);
	}

	@Override
	public String paso2_configuracion_servicio() {
		return "2. Update, reinstall, or remove the mod. Make sure to use a version compatible with your Forge/NeoForge.";
	}

	@Override
	public String errorMetodoInexistente(String metodo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Critical error: Method not found.</b><br>"
				+ "The mod attempted to call the method <b style='color:#" + colorCodigo + "'>" + metodo + "</b>, "
				+ "which does not exist in this version of the game or another mod.<br>" + "<span style='color:#"
				+ colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_metodo_inexistente() {
		return "Method Not Found (NoSuchMethodError)";
	}

	@Override
	public String paso1_metodo_inexistente() {
		return "1. This error occurs when a mod is incompatible with the current version of the game or another mod.";
	}

	@Override
	public String paso2_metodo_inexistente() {
		return "2. Update all involved mods. If it persists, report the issue to the author of the affected mod.";
	}

	@Override
	public String errorCampoInexistente(String campo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Critical error: Field not found.</b><br>"
				+ "The mod attempted to access the field <b style='color:#" + colorCodigo + "'>" + campo + "</b>, "
				+ "which does not exist in this version of the game or another mod.<br>" + "<span style='color:#"
				+ colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_campo_inexistente() {
		return "Field Not Found (NoSuchFieldError)";
	}

	@Override
	public String paso1_campo_inexistente() {
		return "1. This error usually occurs when a mod is incompatible with the current version of the game or another mod.";
	}

	@Override
	public String paso2_campo_inexistente() {
		return "2. Update all affected mods. If the problem persists, contact the author of the mod that caused the error.";
	}

	@Override
	public String mensajeAyudar() {
		String iconoCompartir = Statics.carpeta.resolve("imagenes").resolve("boton_compartir_icon.png").toAbsolutePath()
				.toUri().toString();
		String colorTexto = Config.obtenerInstancia().obtenerColorInfo();

		return "" + "<div style='color:" + colorTexto + ";'>" + "  <strong>Need help?</strong><br>"
				+ "  If you don't know how to fix it or the reason isn't listed here, you can get help through our social networks. "
				+ "  Use the <img src='" + iconoCompartir
				+ "' alt='Share' style='height:12px;vertical-align:middle;'/> "
				+ "  <strong>Share</strong> button to generate links to your logs and results for our team. "
				+ "  If you're a modpack creator or organisation, edit <code>crash_detector/plantilla.htm</code> "
				+ "  to customise your team's links." + "</div>";
	}

	@Override
	public String restablecerPlantilla() {
		return "Reset Template";
	}

	@Override
	public String restablecer() {
		return "Reset";
	}

	@Override
	public String restablecerImagenMensjae(String nombreImagen) {
		return "Reset " + nombreImagen + " to default values?";
	}

	@Override
	public String restablecerPlantillaMensaje() {
		return "Reset template to default values?";
	}

	@Override
	public String faltar_de_clases_azurelib() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Missing AzureLib classes. If you already have AzureLib, please install a version from before 8 October 2025. This was common. If you don't have AzureLib, install the current version.</b>";
	}

	@Override
	public String errorHealightINT() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "The mod <code>healight</code> is causing a critical error: <code>java.lang.NoSuchFieldError: INT</code>. "
				+ "This error occurs because the mod is trying to access a field that no longer exists in MCForge 47.10 for Minecraft 1.20+. "
				+ "The game cannot start due to this issue.</b>";
	}

	@Override
	public String solucionHealightINT() {
		return "• Remove or update the <code>healight</code> mod. "
				+ "The current version is not compatible with MinecraftForge 47.10 for 1.20.1. "
				+ "Look for a newer version of the mod or consider using an alternative.";
	}

	@Override
	public String nombreErrorHealightINT() {
		return "Critical Error: healight - Field 'INT' not found";
	}

	@Override
	public String errorMetodoAbstractoNoImplementadoDetallado(String clase, String metodo, String interfaz,
			String origen) {
		String colorError = config.obtenerColorError();
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(colorError).append(";'>").append("The class <code>").append(clase)
				.append("</code> does not implement the required method:<br>").append("<code>").append(metodo)
				.append("</code><br>").append("from interface <code>").append(interfaz).append("</code>.");

		if (!origen.isEmpty()) {
			sb.append("<br><br>Suspect mod or file: <code>").append(origen).append("</code>.");
		}

		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String solucionMetodoAbstractoNoImplementado() {
		return "• This error occurs when a mod implements an interface but omits a required method. "
				+ "Update <b>both mods</b> involved (the one defining the interface and the one implementing it). "
				+ "If you don't know which ones, look for the names shown in the error message.";
	}

	@Override
	public String nombreErrorMetodoAbstractoNoImplementado() {
		return "Interface Method Not Implemented (AbstractMethodError)";
	}

	@Override
	public String errorMetadataAnimacionEnServidor() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "A mod is attempting to load a <b>client-side</b> class "
				+ "(<code>AnimationMetadataSection</code>) on a <b>dedicated server</b>, which is impossible. "
				+ "This error usually occurs when a mod does not properly separate its client and server code. "
				+ "The presence of <code>ModernFix</code> may expose this issue, although it is not the direct cause.</b>";
	}

	@Override
	public String solucionErrorMetadataAnimacionEnServidor() {
		return "• <b>Quick fix:</b> Temporarily remove <code>ModernFix</code> to confirm if the server starts. "
				+ "If it does, the issue lies with another mod loading client classes on the server.<br>"
				+ "• <b>Permanent solution:</b> Identify the guilty mod (look for mods with animated resources, custom textures, or graphics libraries) and update or remove it.<br>";
	}

	@Override
	public String nombreErrorMetadataAnimacionEnServidor() {
		return "Client-side class loaded on server (AnimationMetadataSection)";
	}

	@Override
	public String errorConfiguracionConnectorCorrupta() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "The configuration file of a <code>Sinytra Connector</code> mod is corrupted. "
				+ "This usually happens when the file becomes filled with null characters (<code>\\u0000</code>) "
				+ "due to an unexpected game shutdown, write failures, or mod conflicts.</b>";
	}

	@Override
	public String solucionConfiguracionConnectorCorrupta() {
		return "• Navigate to the <code>config/</code> folder of your Minecraft instance.<br>"
				+ "• Locate and delete the configuration files for connector mods.<br>"
				+ "• Restart the game: Sinytra Connector will generate a fresh, clean configuration file.";
	}

	@Override
	public String nombreErrorConfiguracionConnectorCorrupta() {
		return "Sinytra Connector Configuration Corrupted";
	}

	@Override
	public String errorJarCorruptoConNombre(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "The file <code>" + nombreJar
				+ "</code> is corrupted or incomplete.<br>"
				+ "The system cannot read its contents because the final ZIP file header is missing.<br>"
				+ "This error usually occurs after an interrupted download or launcher failure.</b>";
	}

	@Override
	public String nombreErrorJarCorruptoConNombre() {
		return "Corrupted JAR file (with specific name)";
	}

	@Override
	public String solucionJarCorrupto() {
		return "• <b>Delete the corrupted file</b> and re-download it from the official source (CurseForge, MinecraftStorage, etc.).<br>"
				+ "• If you're using a launcher like CurseForge, Technic, or Luna Pixel, consider switching to <b>ATLauncher</b> or <b>Prism Launcher</b>, "
				+ "which better verify file integrity.<br>"
				+ "• Ensure your internet connection is stable during the download.";
	}

	@Override
	public String errorCargaNBTMundoCorruptoConByte(String byteCorrupto) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Cannot load the world because one of its NBT files is corrupted "
				+ "(e.g., <code>level.dat</code>, <code>playerdata/*.dat</code>, or chunks).<br>"
				+ "The specific error is: <code>UTFDataFormatException: malformed input around byte " + byteCorrupto
				+ "</code>.<br><br>" + "<b style='color:#" + config.obtenerColorAdvertencia() + ";'>"
				+ "⚠️ Before attempting any repair, make a full backup of the world folder.</b><br><br>"
				+ "You can try repairing the corrupted file using an <b>NBT editor</b> like <a href='https://github.com/tryashtar/nbt-studio'>NBT Studio</a>.<br>"
				+ "If the damage is severe, use a <b>hex editor</b> (like HxD) to inspect and correct invalid bytes "
				+ "(only if you have experience with the NBT format).<br>"
				+ "As a last resort, restore from a backup or use the <i>world repair</i> feature from mods like <code>FTB Backup</code>.</b>";
	}

	@Override
	public String solucionErrorCargaNBTMundoCorrupto() {
		return "• <b>Make a full backup of the world folder</b> before attempting any repair.<br>"
				+ "• Use an NBT editor (like NBT Studio) to open and fix the corrupted file.<br>"
				+ "• If that fails, inspect the file with a hex editor at the position of the corrupt byte.<br>"
				+ "• If inexperienced, restore from a recent backup.";
	}

	@Override
	public String nombreErrorCargaNBTMundoCorrupto() {
		return "World Corrupted: Error loading NBT data";
	}

	@Override
	public String problema_con_openAL() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>You have an issue with OpenAL. Sometimes Nouveau drivers can cause this, but sometimes the application's bundled OpenAL version is incompatible with the one in your distribution and you need to use your distro's version. This is especially common with Red Hat-based distributions and sound mods like Sound Physics Remastered. See this guide for more help: <a href='https://www.reddit.com/r/linux_gaming/comments/15zrzcw/how_to_fix_minecraft_sound_problems_using/' target='_blank'>How to fix Minecraft sound problems using Linux</a>.</span>";
	}

	@Override
	public String errorArchivoBloqueadoPorOtroProceso() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "The server cannot start because a world file is locked by another process.<br>"
				+ "This usually happens if:<br>" + "• There is already a server instance running.<br>"
				+ "• An antivirus or file explorer has the world folder open.<br>"
				+ "• The previous process did not close properly and left files locked.</b>";
	}

	@Override
	public String solucionErrorArchivoBloqueadoPorOtroProceso() {
		return "• <b>Close all server instances</b> (including background processes like javaw.exe).<br>"
				+ "• If you're using a hosting panel (like Multicraft), completely restart the server from the panel.<br>"
				+ "• <b>Temporarily disable your antivirus</b> if you suspect it's blocking the files.<br>"
				+ "• On local systems, close any Windows Explorer windows showing the world folder.<br>"
				+ "• If the problem persists, manually delete the <code>session.lock</code> file inside the world folder (only if you are sure no other server is active).";
	}

	@Override
	public String nombreErrorArchivoBloqueadoPorOtroProceso() {
		return "World file locked by another process";
	}

	@Override
	public String errorClaseFinalExtendida(String claseHija, String clasePadreFinal) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "The mod attempted to extend the class <code>"
				+ clasePadreFinal + "</code>, " + "but this class is now <b>final</b> and cannot be inherited from.<br>"
				+ "The problematic class is: <code>" + claseHija + "</code>.<br><br>"
				+ "This usually occurs when a mod is compiled for an older version of Minecraft or another base mod, "
				+ "which has marked classes as <code>final</code> in recent versions.</b>";
	}

	@Override
	public String solucionErrorClaseFinalExtendida() {
		return "• <b>Update all involved mods</b>, especially those that might be related to the mentioned base mod.<br>"
				+ "• If the issue persists, look for a mod version compatible with your current Minecraft version and its dependencies.<br>"
				+ "• In some cases, temporarily removing the mod containing the child class can help confirm the cause.";
	}

	@Override
	public String nombreErrorClaseFinalExtendida() {
		return "Attempt to inherit from a final class";
	}

	@Override
	public String errorRubidiumObsoletoConIris() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "You are using <b>Rubidium</b> (an obsolete fork of Sodium for Forge) alongside <b>Iris or Oculus</b>.<br>"
				+ "In recent versions of Minecraft (1.19.2+), "
				+ "Rubidium has not kept pace with Sodium and its dependencies have had issues.<br><br>"
				+ "This error can also occur if there is a conflict between performance mods (Sodium, Rubidium, Embeddium, Bedium, Xeonium, etc.) or Iris Shaders and another mod.</b>";
	}

	@Override
	public String solucionRubidiumObsoletoConIris() {
		return "• <b>Remove Rubidium</b> from your <code>mods</code> folder.<br>"
				+ "• <b>Install <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a></b>, "
				+ "the active and compatible fork of Sodium for Forge that does support Iris/Oculus on 1.20+.<br>"
				+ "• Make sure you don't have more than one Sodium fork installed at the same time (e.g., Rubidium + Embeddium).<br>"
				+ "• If you're using Oculus instead of Iris, verify it is also compatible with your Forge and Embeddium versions.";
	}

	@Override
	public String nombreErrorRubidiumObsoletoConIris() {
		return "Obsolete Rubidium with Iris/Oculus (OptionInstance is final)";
	}

	@Override
	public String errorVoiceChatPuertoOcupado() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "The <code>Simple Voice Chat</code> mod cannot start its voice server because "
				+ "the UDP port is already in use or the configured IP address is invalid.<br>"
				+ "This does not prevent the game from starting, but disables the voice chat functionality.</b>";
	}

	@Override
	public String solucionErrorVoiceChatPuertoOcupado() {
		return "• <b>Close any other instance of Minecraft</b> or application using UDP port 24454.<br>"
				+ "• If you are on a server, ensure that <b>no other service</b> is using that port.<br>"
				+ "• In the mod's configuration (<code>config/voicechat/</code>), change the UDP port to a free one (e.g., 24455).<br>"
				+ "• If you're using a custom IP address, verify it is correct or leave it blank to use the default.";
	}

	@Override
	public String nombreErrorVoiceChatPuertoOcupado() {
		return "Voice Chat: UDP port occupied or invalid IP";
	}

	@Override
	public String errorBlockItemNuloCreate(String nombreBlockItem) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "The BlockItem <code>" + nombreBlockItem
				+ "</code> has a null block.<br>"
				+ "This error usually occurs in <b>Create addons</b> (such as <code>dndecor</code>, <code>createdeco</code>) "
				+ "when there are conflicts with <code>Amendments</code>, <code>Moonshine</code>, or incorrect block initialisation.<br>"
				+ "<b>Note:</b> This is not a direct error from Amendments, but a symptom of a deeper issue in registry loading.</b>";
	}

	@Override
	public String solucionErrorBlockItemNuloCreate() {
		return "• <b>Update all related mods:</b> Create, Amendments, Moonshine, and any addon (especially <code>dndecor</code> and <code>createdeco</code>).<br>"
				+ "• If the problem persists, <b>temporarily remove Create addons</b> one by one to identify the culprit.<br>"
				+ "• Make sure <b>Amendments and Moonshine are compatible</b> with your version of Create and Forge.<br>"
				+ "• Check if there are beta versions or updated forks of the problematic addons.";
	}

	@Override
	public String nombreErrorBlockItemNuloCreate() {
		return "Null BlockItem in Create addon";
	}

	@Override
	public String modIncompatibleConCargadorActivo(List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorAdvertencia()).append(";'>")
				.append("Found mods that do not belong to any active platform (Forge, Fabric, etc.):<ul>");
		for (String mod : mods) {
			sb.append("<li><code>").append(mod).append("</code></li>");
		}
		sb.append("</ul>This usually occurs when:<br>")
				.append("• Mods from <b>Fabric and Forge</b> are mixed in the same folder.<br>")
				.append("• A mod is installed for an incompatible version of Minecraft.<br>")
				.append("• The mod is corrupted or not a valid JAR file.</b>");
		return sb.toString();
	}

	@Override
	public String solucionModIncompatibleConCargadorActivo() {
		return "• <b>Verify all mods are for the same platform</b> (Forge <b>or</b> Fabric, not both).<br>"
				+ "• Use the <b>mod tree</b> to identify which platform each file is detected as.<br>"
				+ "• Remove any mod you don't recognise or that is for a different platform.<br>"
				+ "• If you're using a launcher like CurseForge or Prism, ensure the profile is configured correctly.";
	}

	@Override
	public String nombreModIncompatibleConCargadorActivo() {
		return "Mod incompatible with active loader";
	}

	@Override
	public String errorCreacionModeloFallida(String modid, String nombreModelo) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "Failed to create model <code>" + modid + ":"
				+ nombreModelo + "</code>.<br>" + "This indicates that the mod <code>" + modid
				+ "</code> has corrupted, missing, " + "or incompatible resources for your version of Minecraft.</b>";
	}

	@Override
	public String solucionErrorCreacionModeloFallida() {
		return "• <b>Update the mod</b> to the latest version compatible with your instance.<br>"
				+ "• If you're using a development or custom build, revert to the official release.<br>"
				+ "• Verify the JAR file is not corrupted (reinstall it).<br>"
				+ "• If the issue persists, report the error to the mod author including this log.";
	}

	@Override
	public String nombreErrorCreacionModeloFallida() {
		return "Failed to create resource model";
	}

	@Override
	public String conflictoMoonlightIceberg() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "A critical conflict between the mods <code>Moonlight</code> and <code>Iceberg</code> has been detected.<br>"
				+ "Both attempt to register resource reloading systems in an incompatible way, "
				+ "causing an OpenGL failure due to the absence of a valid graphics context.<br>"
				+ "This issue is common when using Forge versions that include Fabric mod adapters.</b>";
	}

	@Override
	public String solucionConflictoMoonlightIceberg() {
		return "• <b>Update both mods</b> to their latest versions compatible with your Forge version.<br>"
				+ "• If the problem persists, <b>temporarily remove Iceberg</b>, as Moonlight is often a more critical dependency for other mods.<br>"
				+ "• Ensure you don't have duplicate or mixed Forge/Fabric versions of these mods.<br>"
				+ "• Check if another mod (such as Supplementaries, Citadel, etc.) already includes Iceberg functionality internally.";
	}

	@Override
	public String nombreConflictoMoonlightIceberg() {
		return "Critical Conflict: Moonlight vs Iceberg (OpenGL without context)";
	}

	@Override
	public String instantanea() {
		return "Snapshot";
	}

	@Override
	public Object desdeUltimaInstantanea() {
		return "Since Last Snapshot";
	}

	@Override
	public String seleccionarUnArchivo() {
		return "Select a file";
	}

	@Override
	public String instantaneaCreadaCorrectamente() {
		return "Snapshot created successfully";
	}

	@Override
	public String errorCreandoInstantanea() {
		return "Error creating snapshot";
	}

	@Override
	public String consejo() {
		return "Tip";
	}

	@Override
	public String resultadoMuestra() {
		return "Show Result";
	}

	@Override
	public String historaDeModsDesc() {
		return "<html>" + "<body style='font-family: sans-serif; font-size: 12px;'>"
				+ "  <b>Tip:</b> Select two history files to compare the mod list. "
				+ "  The result shows <span style='color:%s;'>added (+)</span> and "
				+ "  <span style='color:%s;'>removed (&#8722;)</span> based on normalised names. "
				+ "  Use the 'Snapshot' button to create a copy of an existing file with the .instantanea extension."
				+ "</body>" + "</html>";
	}

	@Override
	public String texto_de_boton_compartir_markdown() {
		return "Get Log Links as Markdown without Report";
	}

	@Override
	public String titulo_configuracion() {
		return "Configuration";
	}

	@Override
	public String columna_url() {
		return "URL";
	}

	@Override
	public String error_inesperado_al_compartir() {
		return "Unexpected error while sharing.";
	}

	@Override
	public String error_inesperado_al_generar_enlaces() {
		return "Unexpected error while generating links.";
	}

	@Override
	public String error_inesperado_al_procesar_boton() {
		return "Unexpected error while processing button.";
	}

	@Override
	public String sin_archivo_para_abrir() {
		return "No associated file to open.";
	}

	@Override
	public String archivo_no_existe_prefijo() {
		return "File does not exist:\n";
	}

	@Override
	public String no_se_pudo_editar_se_copia_ruta() {
		return "Could not open in editor.\nPath will be copied to clipboard.";
	}

	@Override
	public String no_se_pudo_abrir_se_copia_ruta() {
		return "Could not open file; path was copied to clipboard.";
	}

	@Override
	public String escritorio_no_soportado_se_copia_ruta() {
		return "Desktop not supported; path was copied to clipboard.";
	}

	@Override
	public String limite_de_solicitudes() {
		return "You are experiencing a rate limit. Try using another log site or another logging API.";
	}

	@Override
	public String texto_de_boton_compartir_enlace() {
		return "Share Link";
	}

	@Override
	public String infoDeTrazos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fixing the tops of logs is the top priority. "
				+ "The format is Level, Line. " + "All logs have a numbering system. " + Verificaciones.nl_html
				+ "Generally, you need to look at the lowest levels across all logs; traces with high levels are usually false positives. "
				+ "It's important to use your ability to read the console, as stack trace analysis isn't perfect when there are many traces."
				+ "</b>";
	}

	// --- Warrant Canary Searcher ---
	/**
	 * Text on the button for the warrant canary searcher. Example: "Warrant Canary
	 * Searcher"
	 */
	@Override
	public String buscador_canario_de_orden_label() {
		return "Warrant Canary Searcher";
	}

	/**
	 * Message shown in the dialog box informing that the feature will be available
	 * soon.
	 */
	@Override
	public String buscador_canario_de_orden_mensaje_proximamente() {
		return "This feature will be available soon.";
	}

	/**
	 * Title of the dialog box informing about the future availability of the
	 * warrant canary searcher.
	 */
	@Override
	public String buscador_canario_de_orden_titulo_proximamente() {
		return "Coming Soon";
	}

	@Override
	public String nombre_de_mods_incompatibles_crash_assistant() {
		return "Mods Incompatible with Crash Assistant (False)";
	}

	@Override
	public String nombre_de_modpack_incompatible_crash_assistant() {
		return "Mod Incompatible with Modpack using CrashAssistant";
	}

	@Override
	public String advertenciaCrashAssistantModpackIncompatibleFalso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant has a list of mods it says are incompatible, but we have no evidence they are and the error is only in English. If you want to play with these mods, you can edit the file <code>config/crash_assistant/config.toml</code> and change <code>enabled = true</code> in the [compatibility] section to <code>enabled = false</code>.</b>";
	}

	@Override
	public String advertenciaCrashAssistantModsIncompatibles() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant has the ability to mark mods as incompatible, but sometimes this is incorrect and the error message is only in one language. If you want to use these mods, you can edit the file <code>config/crash_assistant/problematic_mods_config.json</code> and change <code>should_crash_on_startup</code> from <code>true</code> to <code>false</code>.</b>";
	}

	@Override
	public String errorDependenciaSimple(String modId, String dependencia, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Error: The mod '" + modId
				+ "' requires the mod '" + dependencia + "'. Currently, " + actual + "." + "</span>";
	}

	@Override
	public String errorDependenciaNoInstalada(String modId, String dependencia, String requerido) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Error: The mod '" + modId
				+ "' requires version '" + requerido + "' or higher of '" + dependencia
				+ "', but the mod is not installed." + "</span>";
	}

	// In the class MonitorDePID.idioma (add this method)
	public String errorSuperbWarfareIncompatible(String modId, String dependencia, String versionActual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Error: The mod '" + modId
				+ "' is incompatible with the current version of '" + dependencia + "'. "
				+ "You must remove the mod 'Iris/Oculus & GeckoLib Compat' as it is incompatible with Superb Warfare and does not work with the latest version of GeckoLib. "
				+ "Current version: " + versionActual + "</span>";
	}

	public String fallo_ejecucion_tarea_descripcion(String clase) {
		return "Error: Failed to execute task for class '" + clase + "'. "
				+ "This error is common with mods that are not compatible with each other or have conflicts with other installed mods.";
	}

	public String nombre_fallos_ejecucion_tareas() {
		return "Task Execution Failures";
	}

	public String recomendacion_fallos_ejecucion() {
		return "This type of error usually occurs due to incompatibilities between mods. "
				+ "Especially common with mods that don't work correctly with ConnectorMod.";
	}

	public String info_clase_problematica() {
		return "Problematic Class:";
	}

	public String no_se_encontraron_clases_problema() {
		return "No specific classes with execution problems were found.";
	}

	@Override
	public String errorConflictoOptiFineEMF() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict between OptiFine and Entity Model Features (EMF) has been detected. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from starting."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEMF() {
		return "Conflict between OptiFine and Entity Model Features";
	}

	@Override
	public String pasoConflictoOptiFineEMF() {
		return "Uninstall either OptiFine or Entity Model Features, as they are not compatible with each other.";
	}

	@Override
	public String errorConflictoOptiFineFusion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict between OptiFine and Fusion has been detected. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from starting."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineFusion() {
		return "Conflict between OptiFine and Fusion";
	}

	@Override
	public String pasoConflictoOptiFineFusion() {
		return "Uninstall either OptiFine or Fusion, as they are not compatible with each other.";
	}

	@Override
	public String errorConflictoFlywheelSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Flywheel (required by Create) needs Sodium 0.6.0-beta.2 or higher. Rubidium is 0.5.3. "
				+ "Consider using <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> as an alternative."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFlywheelSodium() {
		return "Flywheel and Sodium version conflict";
	}

	@Override
	public String pasoConflictoFlywheelSodium() {
		return "Update Sodium to 0.6.0-beta.2 or higher, or install <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> as a compatible alternative.";
	}

	@Override
	public String errorConflictoOptiFineEpicFight() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict between OptiFine and Epic Fight has been detected. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from starting."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEpicFight() {
		return "Conflict between OptiFine and Epic Fight";
	}

	@Override
	public String pasoConflictoOptiFineEpicFight() {
		return "Uninstall either OptiFine or Epic Fight, as they are not compatible with each other.";
	}

	@Override
	public String errorConflictoOptiFineRubidium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict has been detected between OptiFine and Rubidium. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from launching."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineRubidium() {
		return "OptiFine and Rubidium Conflict";
	}

	@Override
	public String pasoConflictoOptiFineRubidium() {
		return "Uninstall OptiFine or Rubidium, as they are incompatible with each other.";
	}

	@Override
	public String errorFreeCamServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "FreeCam is attempting to load on a dedicated server, but it is only compatible with the client. "
				+ "Remove FreeCam from the server or ensure it is installed only on the client." + "</b>";
	}

	@Override
	public String nombreDeErrorFreeCamServidor() {
		return "FreeCam on dedicated server";
	}

	@Override
	public String pasoErrorFreeCamServidor() {
		return "Remove FreeCam from the dedicated server, as it should only be installed on the client.";
	}

	@Override
	public String errorEntityTextureFeaturesServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Entity Texture Features (ETF) is attempting to load on a dedicated server, but it is only compatible with the client. "
				+ "Remove ETF from the server or ensure it is installed only on the client." + "</b>";
	}

	@Override
	public String nombreDeErrorEntityTextureFeaturesServidor() {
		return "Entity Texture Features on dedicated server";
	}

	@Override
	public String pasoErrorEntityTextureFeaturesServidor() {
		return "Remove Entity Texture Features from the dedicated server, as it should only be installed on the client.";
	}

	@Override
	public String errorEULANoAceptado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "You must accept the Minecraft EULA to run the server. "
				+ "Edit the eula.txt file and change 'eula=false' to 'eula=true'." + "</b>";
	}

	@Override
	public String nombreDeErrorEULANoAceptado() {
		return "Minecraft EULA not accepted";
	}

	@Override
	public String pasoErrorEULANoAceptado() {
		return "Edit the eula.txt file in the server folder and change 'eula=false' to 'eula=true'.";
	}

	@Override
	public String errorOptiFineServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OptiFine is attempting to load on a dedicated server, but it is only compatible with the client. "
				+ "Remove OptiFine from the server or ensure it is installed only on the client." + "</b>";
	}

	@Override
	public String nombreDeErrorOptiFineServidor() {
		return "OptiFine on dedicated server";
	}

	@Override
	public String pasoErrorOptiFineServidor() {
		return "Remove OptiFine from the dedicated server, as it should only be installed on the client. This issue is also often caused by installing an OptiFine version for the wrong Minecraft version or by a conflict between another mod and OptiFine.";
	}

	@Override
	public String errorIronSpellbooksVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iron's Spellbooks is incorrectly marked for 1.20.1 but uses methods from 1.21.1. "
				+ "The mod is attempting to use ResourceLocation.fromNamespaceAndPath, which does not exist in 1.20.1."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorIronSpellbooksVersion() {
		return "Iron's Spellbooks version error";
	}

	@Override
	public String pasoErrorIronSpellbooksVersion() {
		return "Ensure you are using the correct version of Iron's Spellbooks compatible with your Minecraft version.";
	}

	@Override
	public String errorConflictoOptiFineEmbeddium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict has been detected between OptiFine and Embeddium. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from launching."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEmbeddium() {
		return "OptiFine and Embeddium Conflict";
	}

	@Override
	public String pasoConflictoOptiFineEmbeddium() {
		return "Uninstall OptiFine or Embeddium, as they are incompatible with each other.";
	}

	@Override
	public String noPuedeAnalizarJSON() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>This is common with conflicting world generation mods, especially Terralinth, AmplifiedNether, Nullscape, and Incendium, and other world generation mods. You may also need to install a missing mod.</span>";
	}

	@Override
	public String errorControllableServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Controllable is attempting to load on a dedicated server, but it is only compatible with the client. "
				+ "Remove Controllable from the server or ensure it is installed only on the client." + "</b>";
	}

	@Override
	public String nombreDeErrorControllableServidor() {
		return "Controllable on dedicated server";
	}

	@Override
	public String pasoErrorControllableServidor() {
		return "Remove Controllable from the dedicated server, as it should only be installed on the client.";
	}

	@Override
	public String errorSupplementariesCargaServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Supplementaries is causing an error that prevents the server from loading. "
				+ "The mod has issues with the fire behaviour registry that cause a failure during datapack loading."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorSupplementariesCargaServidor() {
		return "Supplementaries prevents server loading";
	}

	@Override
	public String pasoErrorSupplementariesCargaServidor() {
		return "Try updating Supplementaries to the latest version or temporarily disable it to allow the server to load.";
	}

	@Override
	public String errorGroovyModloaderModuloFaltante() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Groovy Modloader (GML) encountered an issue with missing Jackson modules. "
				+ "Some mods, such as Valkyrien Skies, may cause this error by not including all required dependencies."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorGroovyModloaderModuloFaltante() {
		return "Missing Jackson module in Groovy Modloader";
	}

	@Override
	public String pasoErrorGroovyModloaderModuloFaltante() {
		return "Remove Groovy Modloader and related mods such as Valkyrien Skies that may cause dependency conflicts.";
	}

	@Override
	public String errorEveryCompatNombreInvalido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Every Compat found an invalid wood block name. "
				+ "Every Compat generally has many issues. Do not use it!" + "</b>";
	}

	@Override
	public String nombreDeErrorEveryCompatNombreInvalido() {
		return "Invalid name in Every Compat";
	}

	@Override
	public String pasoErrorEveryCompatNombreInvalido() {
		return "Check the resource packs or mods that use Every Compat, as they may contain invalid block names.";
	}

	@Override
	public String errorCodigo1073741819() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "An error code (-1073741819) was detected, which may be caused by overlays such as Razer's GameCaster, Discord, OBS Studio, or NVIDIA driver issues."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCodigo1073741819() {
		return "Error code -1073741819";
	}

	@Override
	public String pasoErrorCodigo1073741819() {
		return "Try disabling overlays such as GameCaster, Discord or OBS Studio, and ensure your NVIDIA drivers are up to date.";
	}

	@Override
	public String errorImmersiveTooltipsSinDependencia() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Immersive Tooltips requires Immersive Messages as a dependency but it is not installed. "
				+ "Install Immersive Messages so that Immersive Tooltips works correctly." + "</b>";
	}

	@Override
	public String nombreDeErrorImmersiveTooltipsSinDependencia() {
		return "Immersive Tooltips missing dependency";
	}

	@Override
	public String pasoErrorImmersiveTooltipsSinDependencia() {
		return "Install Immersive Messages, as it is a required dependency for Immersive Tooltips.";
	}

	@Override
	public String errorMedievalOriginsCast() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Medieval Origins has a compatibility issue with Apoli Mod where ItemStack cannot be cast to EntityLinkedItemStack. "
				+ "This is common in versions later than 6.6.0. Consider using an earlier version or switching between Fabric and Forge versions."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorMedievalOriginsCast() {
		return "Casting error in Medieval Origins";
	}

	@Override
	public String pasoErrorMedievalOriginsCast() {
		return "Use Medieval Origins version 6.6.0 or earlier, or try switching between the Fabric and Forge versions of the mod.";
	}

	@Override
	public String errorReignOfNetherMusicManager() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Reign of Nether is causing an error with a Registry Object not present in MusicManager. "
				+ "This issue is related to the MusicManager mixin from Reign of Nether." + "</b>";
	}

	@Override
	public String nombreDeErrorReignOfNetherMusicManager() {
		return "MusicManager error in Reign of Nether";
	}

	@Override
	public String pasoErrorReignOfNetherMusicManager() {
		return "Try updating Reign of Nether or temporarily removing it to resolve the error.";
	}

	@Override
	public String errorYesSteveModelLinux() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "YesSteveModel only supports the YSM server on Linux or Android. "
				+ "This issue has been fixed in newer versions since 23 November 2025 on Modrinth." + "</b>";
	}

	@Override
	public String nombreDeErrorYesSteveModelLinux() {
		return "YesSteveModel incompatible with Linux";
	}

	@Override
	public String pasoErrorYesSteveModelLinux() {
		return "Update YesSteveModel to a newer version from Modrinth, as the issue has been fixed after 23 November.";
	}

	@Override
	public String errorConflictoMovingElevatorsOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict has been detected between Moving Elevators and OptiFine. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from launching."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoMovingElevatorsOptiFine() {
		return "Moving Elevators and OptiFine Conflict";
	}

	@Override
	public String pasoConflictoMovingElevatorsOptiFine() {
		return "Uninstall OptiFine or Moving Elevators, as they are incompatible with each other.";
	}

	@Override
	public String errorConflictoFabricAPIOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A critical conflict has been detected between Fabric API (fabric-resource-loader-v0) and OptiFine. "
				+ "These mods are incompatible and cause an injection failure that prevents the game from launching."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFabricAPIOptiFine() {
		return "Fabric API and OptiFine Conflict";
	}

	@Override
	public String pasoConflictoFabricAPIOptiFine() {
		return "Uninstall OptiFine or update Fabric API to a compatible version.";
	}

	@Override
	public String errorModLauncherTransformationService(String claseProveedor) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A mod has a faulty ITransformationService that cannot be instantiated: " + claseProveedor + ". "
				+ "This mod must be removed to allow the game to load." + "</b>";
	}

	@Override
	public String nombreDeErrorModLauncherTransformationService() {
		return "Faulty ITransformationService";
	}

	@Override
	public String pasoErrorModLauncherTransformationService(String claseProveedor) {
		return "Remove the mod that contains the class " + claseProveedor
				+ ", as it has a faulty ITransformationService.";
	}

	@Override
	public String errorVersionInvalidaMod(String version) {
		return "<span style='color:#" + config.obtenerColorError() + "'>A mod has an invalid version specification. "
				+ "The version must be enclosed in square brackets. "
				+ "You can use the grep/greprf utility from the side panel to search for the version </span>" + version
				+ "<span style='color:#" + config.obtenerColorError()
				+ "'> to identify which mod has the issue.</span>";
	}

	@Override
	public String nombreDeErrorVersionInvalidaMod() {
		return "Invalid version in mod";
	}

	@Override
	public String pasoErrorVersionInvalidaMod() {
		return "Use the grep/greprf utility from the side panel to search for the problematic version and find the mod that contains it.";
	}

	@Override
	public String errorStackSmashingDetected() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A stack smashing error was detected, which terminated the process. "
				+ "This may be caused by issues with Early Window in Forge/NeoForge/PillowMC or with LWJGL 3.2.2 and newer."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorStackSmashingDetected() {
		return "Stack Smashing Detected";
	}

	@Override
	public String pasoErrorStackSmashingDetected() {
		return "Check your Early Window settings and consider using a different version of LWJGL or reviewing mods related to early windowing.";
	}

	@Override
	public String errorVersionClaseGregTechEasyCore() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GregTechEasyCore is only for a specific modpack and should not be used in general installations, as it causes an issue."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorVersionClaseGregTechEasyCore() {
		return "GregTechEasyCore with incompatible Java version";
	}

	@Override
	public String pasoErrorVersionClaseGregTechEasyCore() {
		return "Remove GregTechEasyCore, as it is only for a specific modpack and is not compatible with your general installation.";
	}

	@Override
	public String errorConflictoMoniLabsConnectorExtras() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A conflict has been detected between MoniLabs and Connector Extras related to KubeJS modifications. "
				+ "These mods are incompatible in their KubeJS modifications." + "</b>";
	}

	@Override
	public String nombreDeConflictoMoniLabsConnectorExtras() {
		return "MoniLabs and Connector Extras Conflict";
	}

	@Override
	public String pasoConflictoMoniLabsConnectorExtras() {
		return "Try uninstalling one of the mods (MoniLabs or Connector Extras) as they conflict in their KubeJS modifications.";
	}

	@Override
	public String errorCompatibilidadIrisDH() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iris requires Distant Horizons [2.0.4] or DH API version [1.1.0] or newer. "
				+ "See the compatibility guide at https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e to resolve the issue."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCompatibilidadIrisDH() {
		return "Iris and Distant Horizons Compatibility";
	}

	@Override
	public String pasoErrorCompatibilidadIrisDH() {
		return "Consult the compatibility guide at https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e and update Iris and Distant Horizons to compatible versions.";
	}

	@Override
	public String errorConflictoChunkyDistantHorizons() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A Chunky and Distant Horizons initialisation conflict was detected: Distant Horizons tried to use Chunky before it finished loading." + "</b>";
	}

	@Override
	public String nombreDeConflictoChunkyDistantHorizons() {
		return "Chunky and Distant Horizons Initialisation Conflict";
	}

	@Override
	public String pasoConflictoChunkyDistantHorizons() {
		return "Update Chunky and Distant Horizons to compatible versions. If the problem persists, check load-order compatibility or remove one of the two mods.";
	}

	@Override
	public String faltar_de_clases_minecraft() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing Minecraft classes. Possible reasons:</b>" + "<ul>"
				+ "<li>You have mods for other versions of the game. You can use <a href='https://wagyourtail.xyz/Projects/MinecraftMappingViewer' target='_blank'>MinecraftMappingViewer</a> to check if the class exists in your version.</li>"
				+ "<li>You have a corrupted Minecraft installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "<li>You have a faulty coremod (if a coremod fails, it may block class loading).</li>" + "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_dangerzone() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing DangerZone classes. Possible reasons:</b>" + "<ul>"
				+ "<li>You have mods for other versions of the game.</li>" + "<li>You have faulty coremods.</li>"
				+ "<li>You have a corrupted launcher or installation.</li>" + "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_featurecreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing FeatureCreep classes. Possible reasons:</b>" + "<ul>"
				+ "<li>You have mods for other versions of FeatureCreep (e.g. ESR vs Nightly or v4 vs v12).</li>"
				+ "<li>You can install FeatureCreep from CurseForge or MinecraftStorage.</li>" + "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_modlauncher() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing ModLauncher classes. Possible reasons:</b>" + "<ul>"
				+ "<li>Your mods are for a different build of MinecraftForge, PillowMC or NeoForge (ModLauncher is used with these loaders).</li>"
				+ "<li>There are many modloader updates for a single Minecraft version.</li>"
				+ "<li>You have a corrupted launcher installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_minecraftforge() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing Minecraft Forge classes. Possible reasons:</b>" + "<ul>"
				+ "<li>Your mods are for a different build of MinecraftForge.</li>"
				+ "<li>There are many modloader updates for a single Minecraft version.</li>"
				+ "<li>You have a corrupted installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_neoforged() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing NeoForge classes. Possible reasons:</b>" + "<ul>"
				+ "<li>Your mods are for a different build of NeoForge.</li>"
				+ "<li>There are many modloader updates for a single Minecraft version.</li>"
				+ "<li>You have a corrupted installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_fabricloader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing Fabric Loader classes. Possible reasons:</b>" + "<ul>"
				+ "<li>Your mods are for a different build of Fabric Loader.</li>"
				+ "<li>There are many modloader updates for a single Minecraft version.</li>"
				+ "<li>You have a corrupted installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "<li>Many mods require Fabric API. Please install Fabric API if needed.</li>" + "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String faltar_de_clases_pillowmc() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>You are missing PillowMC classes. Possible reasons:</b>" + "<ul>"
				+ "<li>Your mods are for a different build of PillowMC.</li>"
				+ "<li>There are many modloader updates for a single Minecraft version.</li>"
				+ "<li>You have a corrupted installation (common with CurseForge App, ModrinthApp/Theseus/Astralrinth and other modpack launchers). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Watch tutorial</a> to troubleshoot CurseForge issues.</li>"
				+ "</ul>"
				+ "<p>Note: You can use the <b>grepr/fgrepr</b> tool in the sidebar to find mods that reference the missing classes, as long as you use '/' in the names.</p>";
	}

	@Override
	public String uraniumLag() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "You have a mod that is intentionally causing lag. Uranium is a lag mod. It does not always cause crashes, but it eventually may."
				+ "</b>";
	}

	@Override
	public String errorFallingAttackVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falling Attack is marked as compatible with 1.19.* but is actually for 1.20.*, causing a 'class not found' error. "
				+ "The mod attempts to use DamageSources that do not exist in your current Minecraft version." + "</b>";
	}

	@Override
	public String nombreDeErrorFallingAttackVersion() {
		return "Falling Attack version error";
	}

	@Override
	public String pasoErrorFallingAttackVersion() {
		return "Ensure you are using the correct version of Falling Attack compatible with your Minecraft version.";
	}

	@Override
	public String necesitasInstalarCfr() {
		String sistema = System.getProperty("os.name").toLowerCase();
		StringBuilder mensaje = new StringBuilder();
		mensaje.append("<html>").append("You need to install CFR (Class File Reader) to use this feature.<br><br>");

		if (sistema.contains("linux") || sistema.contains("netbsd") || sistema.contains("freebsd")) {
			mensaje.append("On Linux, NetBSD or FreeBSD systems, you can install CFR from your package manager.<br>")
					.append("Search for the package at: <a href=\"https://pkgs.org/search/?q=cfr\">https://pkgs.org/search/?q=cfr</a><br><br>");
		}

		mensaje.append("Alternatively, you can download the modified version used by FabricMC from:<br>")
				.append("<a href=\"https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar\">")
				.append("https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar</a><br><br>")
				.append("Save it in the following folder:<br>").append("<b>")
				.append(new java.io.File(com.asbestosstar.crashdetector.Statics.carpeta_mundial_como_archivo, "cfr/")
						.getAbsolutePath())
				.append("</b><br><br>")
				.append("⚠️ <b>Important:</b> after installing CFR, you must restart the mod for it to be recognised correctly.")
				.append("</html>");
		return mensaje.toString();
	}

	@Override
	public String cfrNoHayRetrato() {
		return "No portrait available";
	}

	@Override
	public String cfrClaseNoEncontrada(String nombreClase) {
		return "Could not find class: " + nombreClase;
	}

	@Override
	public String tituloCfrSakura() {
		return "CFR Decompiler – Sakura Riddle (Unofficial)";
	}

	@Override
	public String cfrClaseActual() {
		return "Current class";
	}

	@Override
	public String cfrRetratoDeSakura() {
		return "Portrait of Sakura Riddle";
	}

	@Override
	public String cfrErrorCargarRetrato() {
		return "Error loading portrait";
	}

	public String noticiaLegalCFR() {
		return "This graphical user interface (GUI) for decompiling mods is designed to help users identify the causes of software failures. "
				+ "However, decompilation may sometimes be necessary, and users must take care not to use the generated code to infringe copyright law. "
				+ "It is recommended to review the licence of the relevant mod before using any obtained code. Moreover, many mods officially provide their source code, "
				+ "which is generally cleaner and easier to understand than decompiled output. Remember that respect for intellectual property and usage licences is fundamental to "
				+ "the mod development community. You may consult Mexico’s Federal Copyright Law here: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFDA.pdf\" target=\"_blank\">Ley Federal de Derechos de Autor (Spanish)</a> "
				+ "and the English version here: <a href=\"https://www.indautor.gob.mx/documentos/marco-juridico/L_Fed_Derecho_de_Autor_(English).pdf\" target=\"_blank\">Copyright Law (English)</a>. "
				+ "Given that you are on CurseForge, we also provide the U.S. Copyright Law in English: "
				+ "<a href=\"https://www.copyright.gov/title17/title17.pdf\" target=\"_blank\">U.S. Copyright Law</a>. "
				+ "Furthermore, users are advised to research the laws applicable in their own jurisdiction. "
				+ "Our GUI is intended only for basic checks; for advanced analysis, please use FabricMC’s Enigma fork available on "
				+ "<a href=\"https://github.com/FabricMC/Enigma\" target=\"_blank\">GitHub</a>. If you need to edit JAR files directly to create patches when source code is unavailable, consider using Recaf at "
				+ "<a href=\"https://recaf.coley.software/home.html\" target=\"_blank\">its website</a>.";
	}

	@Override
	public String botonDescargarCfr() {
		return "Download CFR";
	}

	@Override
	public String botonAbrirCarpetaCfr() {
		return "Open installation folder";
	}

	@Override
	public String colorFondoPrincipal() {
		return "Main background colour";
	}

	@Override
	public String colorTextoBotonReset() {
		return "Reset button text colour";
	}

	@Override
	public String colorTextoCampoBuscar() {
		return "Search field text colour";
	}

	@Override
	public String colorTextoComboFiltro() {
		return "Filter dropdown menu text colour";
	}

	@Override
	public String colorTextoRenderer() {
		return "Renderer text colour";
	}

	@Override
	public String colorTextoOverlayCarga() {
		return "Loading overlay text colour";
	}

	@Override
	public String colorBorde() {
		return "Border colour";
	}

	@Override
	public String colorFondoRetrato() {
		return "Portrait mode background colour";
	}

	@Override
	public String colorEnlaceCompartir() {
		return "Share link colour";
	}

	@Override
	public String colorFondoCampoCompartir() {
		return "Share field background colour";
	}

	@Override
	public String rosaFondo() {
		return "Background pink";
	}

	@Override
	public String rosaSuave() {
		return "Soft pink";
	}

	@Override
	public String moradoAcento() {
		return "Accent purple";
	}

	@Override
	public String textoOscuro() {
		return "Dark text";
	}

	@Override
	public String bordeSuave() {
		return "Soft border";
	}

	@Override
	public String fondoCampo() {
		return "Field background";
	}

	@Override
	public String fondoVistaPrevia() {
		return "Preview background";
	}

	@Override
	public String sintaxisConstructor() {
		return "Syntax colour: constructor";
	}

	@Override
	public String sintaxisMensajeAyudar() {
		return "Syntax colour: help message";
	}

	@Override
	public String sintaxisEtiquetasHtml() {
		return "Syntax colour: HTML tags";
	}

	@Override
	public String colorFondoVentana() {
		return "Window background colour";
	}

	@Override
	public String colorPanel() {
		return "Panel colour";
	}

	@Override
	public String colorBotonTexto() {
		return "Button text colour";
	}

	@Override
	public String colorCampo() {
		return "Field colour";
	}

	@Override
	public String colorBordeDestacado() {
		return "Highlighted border colour";
	}

	@Override
	public String colorSeleccionTexto() {
		return "Text selection background colour";
	}

	@Override
	public String colorTextoSeleccionado() {
		return "Selected text colour";
	}

	@Override
	public String colorEstadoExito() {
		return "Status colour: success";
	}

	@Override
	public String colorEstadoFallo() {
		return "Status colour: failure";
	}

	@Override
	public String colorEstadoInstantanea() {
		return "Status colour: instant";
	}

	@Override
	public String colorResultadoAnadido() {
		return "Added result colour";
	}

	@Override
	public String colorResultadoEliminado() {
		return "Removed result colour";
	}

	@Override
	public String colorBordeScroll() {
		return "Scroll bar border colour";
	}

	@Override
	public String colorFondoPanel() {
		return "Panel background colour";
	}

	@Override
	public String colorBeigeListas() {
		return "List beige";
	}

	@Override
	public String colorTextoListas() {
		return "List text colour";
	}

	@Override
	public String colorBordeListas() {
		return "List border colour";
	}

	@Override
	public String colorBotonFondo() {
		return "Button background colour";
	}

	@Override
	public String colorBordeBoton() {
		return "Button border colour";
	}

	@Override
	public String colorDoradoTexto() {
		return "Golden text colour";
	}

	@Override
	public String colorPila() {
		return "Stack trace colour";
	}

	@Override
	public String colorTextoPanel() {
		return "Panel text colour";
	}

	@Override
	public String colorTextoNegro() {
		return "Black text colour";
	}

	@Override
	public String colorTextoPrincipal() {
		return "Main text colour";
	}

	@Override
	public String colorFondoResultados() {
		return "Results background colour";
	}

	@Override
	public String colorEstado() {
		return "Status colour";
	}

	@Override
	public String colorTextoDescripcion() {
		return "Description text colour";
	}

	@Override
	public String colorTextoEstado() {
		return "Status text colour";
	}

	@Override
	public String colorTextoExtra() {
		return "Extra text colour";
	}

	@Override
	public String colorSeparador() {
		return "Separator colour";
	}

	@Override
	public String problema_safe_fetch32_jdk17() {
		return "A native error <code>StubRoutines::SafeFetch32</code> has been detected. "
				+ "This issue occurs on macOS with JDK 17.0.9 and is fixed in JDK 17.0.10 or later. https://github.com/async-profiler/async-profiler/issues/747 https://www.minecraftforum.net/forums/support/java-edition-support/3192465-issues-with-jre-17-0-9-in-macos-sonoma-14-2-1";
	}

	@Override
	public String nombre_problema_safe_fetch32_jdk17() {
		return "Native SafeFetch32 error in JDK 17.0.9 (macOS)";
	}

	@Override
	public String solucion_actualizar_jdk_macos() {
		return "Update your JDK to version 17.0.10 or later (e.g. 17.0.15).";
	}

	@Override
	public String solucion_usar_lanzador_con_jdk_actualizado() {
		return "If you use a launcher such as MultiMC, Prism Launcher or TLauncher, configure it to use a newer JDK. "
				+ "Some already include JDK 17.0.15 built-in.";
	}

	@Override
	public String solucion_desactivar_spark_mod() {
		return "The Spark mod may also contribute to this error. Consider disabling it temporarily. https://www.reddit.com/r/fabricmc/comments/17snlol/game_crashing_when_creating_world/";
	}

	@Override
	public String problema_mcef_inicializacion_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "The MCEF mod (Chromium Embedded Framework) is causing a silent hang.</b>" + "<ul>"
				+ "<li>MCEF is initialising at the end of the log, which usually means the game froze during loading.</li>"
				+ "<li>This mod is known to cause crashes on Linux, macOS, or with certain Java versions.</li>"
				+ "<li>An explicit error does not always appear, but the game never reaches the main menu.</li>"
				+ "</ul>"
				+ "<p>If you do not need in-game browser functionality (such as web maps or embedded pages), remove the mod.</p>";
	}

	@Override
	public String nombre_problema_mcef_inicializacion() {
		return "MCEF initialisation issue (embedded browser mod)";
	}

	@Override
	public String solucion_eliminar_mod_mcef() {
		return "Remove the MCEF mod file (look for 'mcef' in the filename) from the 'mods' folder.";
	}

	@Override
	public String solucion_verificar_compatibilidad_mcef() {
		return "If you truly need it, ensure you are using a version compatible with your operating system and Minecraft version.";
	}

	@Override
	public String conflicto_iris_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A conflict has been detected between <b>OptiFine</b> and <b>Iris/Oculus</b>.</b>" + "<ul>"
				+ "<li>OptiFine modifies Minecraft's rendering in a way incompatible with Iris or Oculus.</li>"
				+ "<li>The error <code>MixinLevelRenderer failed injection check</code> originates from <code>mixins.iris.json</code> or <code>mixins.oculus.json</code>.</li>"
				+ "</ul>"
				+ "<p>These mods cannot be used together. Remove OptiFine to use shaders with Iris or Oculus.</p>";
	}

	@Override
	public String nombre_conflicto_iris_optifine() {
		return "Conflict between OptiFine and Iris/Oculus";
	}

	@Override
	public String solucion_eliminar_optifine() {
		return "Remove the OptiFine file from the 'mods' folder.";
	}

	@Override
	public String solucion_usar_iris_sin_optifine() {
		return "Use Iris or Oculus without OptiFine for modern shaders.";
	}

	@Override
	public String conflicto_modernfix_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "A conflict has been detected between <b>ModernFix</b> and <b>OptiFine</b>.</b>" + "<ul>"
				+ "<li>ModernFix is incompatible with OptiFine because it breaks Forge functionality and slows down startup.</li>"
				+ "<li>ModernFix itself warns: <i>\"Use of ModernFix with OptiFine is not supported\"</i>.</li>"
				+ "</ul>" + "<p>You must remove one of the two mods for the game to work correctly.</p>";
	}

	@Override
	public String nombre_conflicto_modernfix_optifine() {
		return "Conflict between ModernFix and OptiFine";
	}

	@Override
	public String solucion_eliminar_optifine_o_modernfix() {
		return "Remove OptiFine or ModernFix from the 'mods' folder. They cannot be used together.";
	}

	@Override
	public String solucion_usar_alternativa_modernfix() {
		return "If you need optimisations, consider using only OptiFine, or replace ModernFix with lighter mods such as FerriteCore or EntityCulling.";
	}

	@Override
	public String error_clave_registro_mayusculas_html(String clave) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Error: invalid registry key with disallowed characters.</b>" + "<ul>"
				+ "<li><b>Detected key:</b> <code>" + escapeHtml(clave) + "</code></li>"
				+ "<li>In Minecraft, all registry keys (tags, recipes, advancements, etc.) must be <b>lowercase</b> and use only letters, numbers, underscores, hyphens, and slashes.</li>"
				+ "<li>This error is usually caused by a poorly coded mod or a faulty datapack.</li>" + "</ul>"
				+ "<p><b>Important tip:</b> Use the <b>grepr</b> or <b>fgrepr</b> tool in the sidebar and enable the <b>\"Search inside JAR files\"</b> option to find which mod contains this invalid key.</p>";
	}

	@Override
	public String nombre_error_clave_registro_mayusculas() {
		return "Registry key with uppercase or invalid characters";
	}

	@Override
	public String solucion_buscar_clave_en_archivos() {
		return "Use 'grepr' or 'fgrepr' with \"Search inside JAR files\" to locate the offending mod.";
	}

	@Override
	public String solucion_eliminar_mod_reciente() {
		return "If you cannot identify the mod, remove recently added mods, especially those that add blocks, items, or tools.";
	}

	@Override
	public String error_entrypoint_fabric_html(String modNombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Error loading mod <b>" + escapeHtml(modNombre)
				+ "</b>.</b>" + "<ul>"
				+ "<li>The mod failed to initialise one of its components (e.g. the configuration menu).</li>"
				+ "<li>This usually occurs due to incompatibility with your Minecraft, Fabric, or other mods.</li>"
				+ "</ul>" + "<p>If the error persists, remove or update the mod <b>" + escapeHtml(modNombre)
				+ "</b>.</p>";
	}

	@Override
	public String nombre_error_entrypoint_fabric() {
		return "Mod initialisation error (Fabric Entrypoint)";
	}

	@Override
	public String solucion_eliminar_mod(String modNombre) {
		return "Remove the mod '" + modNombre + "' from the 'mods' folder.";
	}

	@Override
	public String solucion_actualizar_mod(String modNombre) {
		return "Update the mod '" + modNombre + "' to a version compatible with your installation.";
	}

	@Override
	public String error_en_garde_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "An error related to the <b>En Garde!</b> mod has been detected.</b>" + "<ul>"
				+ "<li>This mod adds melee combat mechanics (parry, blocking, etc.).</li>"
				+ "<li>The error usually occurs due to incompatibility with other combat mods (such as Epic Fight, DualRiders, etc.) or using an incorrect version for your Minecraft.</li>"
				+ "</ul>" + "<p>If you don’t use advanced combat, consider removing En Garde! to avoid conflicts.</p>";
	}

	@Override
	public String nombre_error_en_garde() {
		return "Error in En Garde! mod";
	}

	@Override
	public String solucion_actualizar_en_garde() {
		return "Ensure you are using the version of En Garde! compatible with your Minecraft version and loader (Fabric/Forge).";
	}

	@Override
	public String solucion_eliminar_conflicto_mod_combate() {
		return "If you use other combat mods (Epic Fight, Caelus, etc.), disable them or remove En Garde! to avoid conflicts.";
	}

	@Override
	public String error_idletweaks_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "An error caused by the <b>IdleTweaks</b> mod has been detected.</b>" + "<ul>"
				+ "<li>IdleTweaks tried to release a network channel that no longer exists (<code>Tried to release unknown channel</code>).</li>"
				+ "<li>This error usually occurs in older versions of the mod or when used on misconfigured servers.</li>"
				+ "</ul>"
				+ "<p>IdleTweaks is a quality-of-life mod, but it can cause instability. Consider updating or removing it.</p>";
	}

	@Override
	public String nombre_error_idletweaks() {
		return "IdleTweaks error (unknown network channel)";
	}

	@Override
	public String solucion_actualizar_idletweaks() {
		return "Update IdleTweaks to the latest version compatible with your Minecraft.";
	}

	@Override
	public String solucion_eliminar_idletweaks() {
		return "Remove IdleTweaks from the 'mods' folder if you don’t need it.";
	}

	@Override
	public String mensagjePirataMC() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "An authentication error (HTTP 401) was detected while trying to log in to Minecraft.</b>"
				+ "<p>This error is <b>rarely the direct cause of a crash</b>, but it indicates you are using an unauthenticated (pirated) account.</p>"
				+ "<p>Official support channels (corporate projects, VTubers, modpack creators, etc.) <b>cannot assist you</b> if you are using a pirated copy, "
				+ "due to restrictions in their chat rules, contracts, agreements with Mojang/Microsoft, or reputation policies.</p>"
				+ "<p>This check can be <b>disabled in the corporate settings</b> of the detector. "
				+ "Warning: anti-piracy detection is <b>not perfect</b> and may trigger in development environments, with unstable internet, or when using modified launchers.</p>";
	}

	@Override
	public String infoDeDerechosMiranda() {
		return "<b>Miranda rights if you attempt to join support anyway:</b>";
	}

	@Override
	public String nombrePirataMC() {
		return "Pirated Minecraft";
	}

	@Override
	public String desactivarVerificacionPirata() {
		return "Disable anti-piracy verification";
	}

	@Override
	public String comprarMC() {
		return "Buy Minecraft";
	}

	// --- LanzerNoAnimado ---
	@Override
	public String lanzer_no_animado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "You are using the launcher <code>" + id
				+ "</code>, which is <b>not on the list of recommended launchers</b>.</b>";
	}

	@Override
	public String lanzer_no_animado_problemas_comunes() {
		return "<p>Although it may work, non-recommended launchers often cause:</p>" + "<ul>"
				+ "<li>Corrupted installations of mods or the App.</li>"
				+ "<li>The game fails to start or hangs without a clear error.</li>"
				+ "<li>Unusual folder structure (makes diagnosis difficult).</li>"
				+ "<li>Unpredictable behaviour with Java, memory, or mods.</li>" + "</ul>";
	}

	@Override
	public String lanzer_no_animado_usar_animados() {
		return "For a better experience, use one of the following recommended launchers:";
	}

	@Override
	public String nombre_lanzer_no_animado() {
		return "Non-recommended launcher";
	}

	@Override
	public String lanzer_no_animado_cambiar_a_animado() {
		return "Switch to a launcher from the recommended list.";
	}

	// --- LanzerDesAnimado ---
	@Override
	public String lanzer_desanimado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "You are using a <b>discouraged launcher</b>: <code>" + id + "</code>.</b>";
	}

	@Override
	public String lanzer_desanimado_problemas_comunes() {
		return "<p>Discouraged launchers may cause:</p>" + "<ul>"
				+ "<li>Corrupted installations of the App or mods.</li>"
				+ "<li>The game fails to start or crashes silently.</li>"
				+ "<li>Unusual file organisation (hard to debug).</li>"
				+ "<li>Uncertainty about how it manages mods, Java, or memory.</li>" + "</ul>";
	}

	@Override
	public String lanzer_desanimado_usar_animados() {
		return "It is strongly recommended to use one of the following launchers:";
	}

	@Override
	public String nombre_lanzer_desanimado() {
		return "Discouraged launcher";
	}

	@Override
	public String lanzer_desanimado_cambiar_lanzer() {
		return "Switch to a recommended launcher to receive support.";
	}

	// --- FaltaModAnimado ---
	@Override
	public String falta_mod_animado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Recommended mods are missing for this environment.</b>";
	}

	@Override
	public String nombre_falta_mod_animado() {
		return "Recommended mods missing";
	}

	@Override
	public String falta_mod_animado_instalar() {
		return "Install the recommended mods for an optimal experience.";
	}

	// --- TienesModDesAnimado ---
	@Override
	public String tienes_mod_desanimado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Discouraged mods were detected in your installation.</b>";
	}

	@Override
	public String nombre_tienes_mod_desanimado() {
		return "Discouraged mods detected";
	}

	@Override
	public String tienes_mod_desanimado_eliminar() {
		return "Remove the discouraged mods to avoid issues.";
	}

	@Override
	public String antimanipulacion_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Unauthorised modification detected in critical files. You have either edited files manually or are using an untrusted launcher.</b>";
	}

	@Override
	public String nombre_antimanipulacion() {
		return "Tampering detected";
	}

	@Override
	public String antimanipulacion_reinstalar() {
		return "Reinstall the original files to restore integrity.";
	}

	@Override
	public String configuracionCorporativa() {
		return "Corporate Settings";
	}

	@Override
	public String idiomaRespaldo() {
		return "Fallback Language";
	}

	@Override
	public String buscardorHabilitado() {
		return "Enable Searcher";
	}

	@Override
	public String nombreHerramienta() {
		return "Tool Name";
	}

	@Override
	public String condenarPirateria() {
		return "Condemn Piracy";
	}

	@Override
	public String lanzadoresRecomendados() {
		return "Recommended Launchers";
	}

	@Override
	public String lanzadoresDesaconsejados() {
		return "Discouraged Launchers";
	}

	@Override
	public String modsRecomendados() {
		return "Recommended Mods";
	}

	@Override
	public String modsDesaconsejados() {
		return "Discouraged Mods";
	}

	@Override
	public String antiTamper() {
		return "AntiTamper";
	}

	@Override
	public String proximamente() {
		return "Coming Soon";
	}

	@Override
	public String informacion() {
		return "Information";
	}

	@Override
	public String errorCargandoImagen() {
		return "Error loading image";
	}

	@Override
	public String configuracionBasica() {
		return "Basic Settings";
	}

	@Override
	public String funcionalidades() {
		return "Features";
	}

	@Override
	public String derechosMiranda() {
		return "Miranda Rights (HIGHLY recommended)";
	}

	@Override
	public String gestionVerificaciones() {
		return "Verification Management";
	}

	@Override
	public String idVerificacion() {
		return "ID";
	}

	@Override
	public String nombreVerificacion() {
		return "Name";
	}

	@Override
	public String codigoVerificacion() {
		return "Code";
	}

	@Override
	public String documentacionVerificacion() {
		return "Documentation";
	}

	@Override
	public String verificacionesHabilitadas() {
		return "Enabled Verifications:";
	}

	@Override
	public String verificacionesDeshabilitadas() {
		return "Disabled Verifications:";
	}

	@Override
	public String deshabilitarNoCorporativas() {
		return "Disable all non-corporate";
	}

	@Override
	public String verCodigo() {
		return "View Code";
	}

	@Override
	public String verDocumentacion() {
		return "View Documentation";
	}

	@Override
	public String seleccionaVerificacionDeshabilitar() {
		return "Select a verification to disable.";
	}

	@Override
	public String seleccionaVerificacionHabilitar() {
		return "Select a verification to enable.";
	}

	@Override
	public String verificacionesNoCorporativasDeshabilitadas() {
		return "%d verifications not recommended for corporate use have been disabled.";
	}

	@Override
	public String noVerificacionesNoCorporativas() {
		return "No non-corporate verifications to disable.";
	}

	@Override
	public String operacionCompletada() {
		return "Operation completed";
	}

	@Override
	public String mensajeAmaneKanata() {
		return "We miss you, Amane Kanata";
	}

	@Override
	public String colorVerificacionCorporativa() {
		return "Corporate Verification Colour";
	}

	@Override
	public String nombreLanzador() {
		return "Launcher Name";
	}

	@Override
	public String motivo() {
		return "Reason";
	}

	@Override
	public String lanzadoresNoRecomendados() {
		return "Discouraged Launchers";
	}

	@Override
	public String moverADesaconsejados() {
		return "Discourage";
	}

	@Override
	public String moverARecomendados() {
		return "Recommend";
	}

	@Override
	public String guardarCambios() {
		return "Save Changes";
	}

	@Override
	public String cancelar() {
		return "Cancel";
	}

	@Override
	public String seleccionaLanzadorMover() {
		return "Please select a launcher to move.";
	}

	@Override
	public String cambiosGuardadosExitosamente() {
		return "Changes have been saved successfully!";
	}

	@Override
	public String motivoDesaconsejoPredeterminadoEs(String nombreLanzador) {
		return "Este lanzador no es recomendado debido a problemas de seguridad y estabilidad conocidos.";
	}

	@Override
	public String motivoDesaconsejoPredeterminadoEn(String nombreLanzador) {
		return "This launcher is not recommended due to known security and stability issues.";
	}

	@Override
	public String motivoDesaconsejoPredeterminadoPt(String nombreLanzador) {
		return "Este lançador não é recomendado devido a problemas conhecidos de segurança e estabilidade.";
	}

	@Override
	public String razones() {
		return "Reasons";
	}

	@Override
	public String agregarLanzador() {
		return "Add launcher";
	}

	@Override
	public String quitarLanzador() {
		return "Remove launcher";
	}

	@Override
	public String editarRazones() {
		return "Edit reasons";
	}

	@Override
	public String seleccionaLanzadorQuitar() {
		return "Select a launcher to remove.";
	}

	@Override
	public String seleccionaLanzadorEditar() {
		return "Select a launcher to edit.";
	}

	@Override
	public String editarRazonesPara(String idLanzador) {
		return "Edit reasons for " + idLanzador;
	}

	@Override
	public String agregarNuevoIdioma() {
		return "Add new language";
	}

	@Override
	public String aceptar() {
		return "Accept";
	}

	@Override
	public String seleccionaCodigoIdioma() {
		return "Select language";
	}

	@Override
	public String descripcionSelectorLanzadoresRecomendados() {
		return "Recommend which launchers people should use with your modpack or in your organisation.";
	}

	@Override
	public String descripcionSelectorLanzadoresDesaconsejados() {
		return "Tell people which launchers to avoid when using your modpack or working in your organisation, and why.";
	}

	@Override
	public String guiaDeLanzadoresRecomendados() {
		return "View launcher guide";
	}

	@Override
	public String comparadorDeLanzadores() {
		return "Compare launchers on 9Minecraft";
	}

	@Override
	public String lanzadoresRecomendadosAviso() {
		return "These are the launchers that " + Statics.nombre_cd.obtener() + " recommends as good.";
	}

	@Override
	public String colorResultadoCorrecto() {
		return "Correct result";
	}

	public String modsNoRecomendados() {
		return "Discouraged Mods";
	}

	public String agregarMod() {
		return "Add mod";
	}

	public String quitarMod() {
		return "Remove mod";
	}

	public String modId() {
		return "Mod ID / JBoss Modules Name";
	}

	public String rutaMod() {
		return "Mod path / file";
	}

	public String errorDebeIndicarMod() {
		return "You must specify at least the modid or the mod path.";
	}

	public String modsNoRecomendadosAviso() {
		return "Here you can register discouraged mods so that " + Statics.nombre_cd.obtener()
				+ " detects them if they are installed.";
	}

	@Override
	public String anularNormal() {
		return "Disable Normal";
	}

	@Override
	public String anularNormalDescripcion() {
		return Statics.nombre_cd.obtener() + " should warn even if there is no actual crash.";
	}

	@Override
	public String modsRecomendadosAviso() {
		return "Register mods that " + Statics.nombre_cd.obtener() + " recommends. If they are missing, "
				+ Statics.nombre_cd.obtener() + " may warn you.";
	}

	@Override
	public String descripcionDerechosPirateria() {
		return "" + "If you choose to enable the anti-piracy warning, it is recommended to define here "
				+ "the rights of the person requesting support, as a preventive measure.\n\n"

				+ "Contrary to common belief, many popular communities and support channels "
				+ "do NOT require anti-piracy warnings to be enabled in order to provide help. However, "
				+ "documenting these rights may be useful if someone accesses the support channel anyway.\n\n"

				+ "You may refer to official documents such as Mexico’s Basic Rights Handbook for Detainees:\n"
				+ "https://www.gob.mx/cms/uploads/attachment/file/342687/Cartilla_Derechos_b_sicos_del_detenido.pdf\n\n"

				+ "As well as comparable legal principles used in other countries, including "
				+ "the United States, the Russian Federation, the People’s Republic of China, the Islamic Republic "
				+ "of Iran, and the Democratic People’s Republic of Korea.\n\n"

				+ "Examples of rights that may be included are:\n"
				+ "• The right not to provide unnecessary information for support, such as the launcher used, "
				+ "username, or UUID.\n" + "• The right against self-incrimination.\n"
				+ "• The right to refuse to answer questions not necessary for resolving the issue.\n"
				+ "• The right to receive guidance within the chat.\n" + "• The right to use "
				+ Statics.nombre_cd.obtener() + "’s built-in log anonymisation feature.\n\n"

				+ "This text accepts HTML content.";
	}

	@Override
	public String editar() {
		return "Edit";
	}

	@Override
	public String advertenciaHashLento() {
		return "Choose the modpack files or folders you want to check for changes. "
				+ "Warning: adding many large files may cause verification to take several minutes. "
				+ Statics.nombre_cd.obtener()
				+ " will need to calculate the hash of each file before continuing. It is recommended to protect only strictly necessary files.";
	}

	@Override
	public String agregarArchivo() {
		return "Add file";
	}

	@Override
	public String agregarCarpeta() {
		return "Add folder";
	}

	@Override
	public String quitar() {
		return "Remove";
	}

	@Override
	public String rutaArchivo() {
		return "File path";
	}

	@Override
	public String errorRutaFueraDirectorio() {
		return "The selected path is outside the current game directory. Only files and folders within the current directory or its subdirectories are allowed.";
	}

	@Override
	public String mensajeDeSylentBell() {
		return "<html><div style='width:150px; text-align:center;'>"
				+ "The opinions and comments of Sylent Bell do not necessarily reflect our own; "
				+ "we just thought it would be funny to put her here. " + Statics.nombre_cd.obtener() + " is secular."
				+ "</div></html>";
	}

	@Override
	public String gmlIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "The GML (Groovy ModLoader) mod requires these changes and is the most common cause of this issue.</b>";
	}

	@Override
	public String mensajeIndependenteFlywheel(Set<String> mods) {
		StringBuilder listaMods = new StringBuilder();
		if (!mods.isEmpty()) {
			for (String mod : mods) {
				listaMods.append("<li>").append(mod).append("</li>");
			}
		}

		String mensaje = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "The use of <i>Independent Flywheel</i> has been detected.</b>"
				+ "<p><b>Independent Flywheel is obsolete (deprecated)</b> and should not be used in modern versions.</p>"
				+ "<p>Current versions of <b>Create</b> <b>already include Flywheel</b>, so installing it separately "
				+ "causes compatibility conflicts and loading errors.</p>"
				+ "<p>Some mods that explicitly depend on Independent Flywheel may "
				+ "<b>fail to work</b> or <b>behave unstably</b>. "
				+ "In certain advanced cases, these mods might work if you "
				+ "<b>manually edit the <code>mods.toml</code> file</b> to adjust version ranges, "
				+ "though this is <b>not recommended</b>.</p>"
				+ (mods.isEmpty() ? ""
						: "<p><b>Detected mods referencing Flywheel:</b></p>" + "<ul>" + listaMods.toString() + "</ul>")
				+ "<p>The recommended solution is to <b>remove Independent Flywheel</b> and use only "
				+ "the version included with Create.</p>";

		return mensaje;
	}

	@Override
	public String nombreIndependenteFlywheel() {
		return "Independent Flywheel";
	}

	@Override
	public String mensajeFloralEnchantments() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error related to the <i>Floral Enchantments</i> mod has been detected.</b>"
				+ "<p>The crash is caused by an internal failure in the mod while handling game data, "
				+ "which triggers a <b>NullPointerException</b> during execution.</p>"
				+ "<p>This issue is usually resolved by updating or removing the mod.</p>";
	}

	@Override
	public String nombreFloralEnchantments() {
		return "Floral Enchantments Error";
	}

	@Override
	public String mixinExtrasDuplicados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "You have both the NeoForge and standard versions of MixinExtras installed. If you are using MinecraftForge, you can install the fix from <a href='https://www.curseforge.com/minecraft/mc-mods/mixin-extras-neoforge-on-forge-fix' style='color: inherit;'>this link</a>.</b>";
	}

	@Override
	public String mensajeIrisSombrasTerreno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error has been detected in terrain shadows with shaders (Iris).</b>"
				+ "<p>The issue occurs during terrain rendering.</p>"
				+ "<p>It is recommended to <b>try running the game without shaders</b> or lower graphical quality, "
				+ "especially on <b>Ultra</b> settings.</p>";
	}

	@Override
	public String nombreIrisSombrasTerreno() {
		return "Terrain Shadows (Iris)";
	}

	@Override
	public String mensajeTickLargoServidor() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An excessively long server tick has been detected.</b>"
				+ "<p>This indicates the game was stuck for too long in a single tick.</p>"
				+ "<p>It is recommended to <b>review the thread dump</b> generated in the log to identify the cause.</p>"
				+ "<p>The <b>Stack Trace Analysis</b> can help you locate the source of the freeze.</p>"
				+ "<p>Additionally, the <b>View in Log</b> button will highlight in red the possible responsible mods, "
				+ "as well as entries surrounded by <code>$modid$</code>, which often indicate the origin of the issue. For real-time scanning, we recommend using the CPU sampler in VisualVM. Ensure your server or computer is powerful enough to handle the mods you are using — it is possible that all your mods work correctly, but you simply have too many.</p>";
	}

	@Override
	public String nombreTickLargoServidor() {
		return "Long Server Tick";
	}

	@Override
	public String tituloLFPDPPP() {
		return "Federal Law on Protection of Personal Data Held by Private Parties";
	}

	@Override
	public String aceptarPermanentemente() {
		return "Accept permanently";
	}

	public String mensajeAdvertenciaIdiomaCoreano() {
		return "The Korean translation contains Southern slang terms that must be avoided to comply with the law. "
				+ "The use of foreign language, especially from the South, is strictly prohibited "
				+ "under the Pyongyang Cultural Language Protection Act.";
	}

	public String enlaceDocumentacionIdiomaCoreano() {
		return "For more information, consult the official document of the law: "
				+ "<a href='https://www.dailynk.com/english/wp-content/uploads/sites/2/2023/03/Pyongyang-Cultural-Language-Protection-Act_English-and-Korean-Versions_Daily-NK.pdf'>Pyongyang Cultural Language Protection Act</a>";
	}

	public String leerLeyCompleta() {
		return "Read Full Law";
	}

	public String errorAbriendoEnlace() {
		return "Error opening link";
	}

	public String actaProteccionIdiomaCultural() {
		return "Pyongyang Cultural Language Protection Act";
	}

	@Override
	public String canarioTitulo() {
		return "Judicial Order Canary";
	}

	@Override
	public String canario1984Titulo() {
		return "1984 — Surveillance Monitor";
	}

	@Override
	public String revisar() {
		return "Review";
	}

	@Override
	public String cerrar() {
		return "Close";
	}

	@Override
	public String canarioTodoSeguro() {
		return "All services report a secure status.";
	}

	@Override
	public String canarioComprometido(int c) {
		return "ALERT: " + c + " service(s) report an insecure status.";
	}

	@Override
	public String colorAlerta() {
		return "Alert colour";
	}

	public String opcionesMunidiales() {
		return "Munidial Options";
	}

	public String consentimientoLFPDPPP() {
		return "LFPDPPP Consent";
	}

	public String habilitarTokenAccesoEnEntregar() {
		return "Enable access token handoff in Handoff for ReLauncher (discouraged).";
	}

	public String consolaDesarrollo() {
		return "Development Console";
	}

	public String mundial() {
		return "Global";
	}

	public String ningun() {
		return "None";
	}

	// Consola del desarrollador
	public String consolaDesarrollador() {
		return "Developer Console";
	}

	public String bajar() {
		return "Download";
	}

	public String logsSoporte() {
		return "Support logs";
	}

	public String detenerProceso() {
		return "Stop process";
	}

	// Menú contextual
	public String copiarSeleccion() {
		return "Copy selection";
	}

	public String seleccionarTodo() {
		return "Select all";
	}

	public String copiarTodo() {
		return "Copy all";
	}

	public String guardarTodoComoArchivo() {
		return "Save all as file";
	}

	public String obtenerEnlaceSoporte() {
		return "Get support link";
	}

	public String borrarTodo() {
		return "Clear all";
	}

	// Colores configurables
	public String colorFondoConsola() {
		return "Console background colour";
	}

	public String colorTextoConsola() {
		return "Console text colour";
	}

	// Consentimiento / logs
	public String consentimientoConfirmadoPendienteImplementacion() {
		return "Consent confirmed.\nThe log sharing integration will be implemented here.";
	}

	@Override
	public String usarSakuraOriginal() {
		return "Use original Sakura Riddle image";
	}

	@Override
	public String canario1984Descripcion() {
		return "" + "A \"warrant canary\" is a transparency mechanism.\n\n"
				+ "As long as this message exists and services appear secure, "
				+ "it means the project has NOT received secret judicial orders, "
				+ "censorship demands, or lawful surveillance requests.\n\n"
				+ "If any canary disappears or is marked as insecure, "
				+ "that indicates a legal change has occurred.\n\n"
				+ "This panel checks all canaries registered in the system and displays " + "their current status.\n\n"
				+ "Press \"Review\" to update statuses.";
	}

	@Override
	public String confirmacionReEstablarTodos() {
		return "Reset all options to their default values?";
	}

	@Override
	public String gui() {
		return "GUI";
	}

	@Override
	public String sinOpciones() {
		return "No options";
	}

	@Override
	public String seleccionaColor() {
		return "Select colour";
	}

	@Override
	public String botonMostrarGUI() {
		return "Show GUI";
	}

	@Override
	public String botonGuardarTodo() {
		return "Save all";
	}

	@Override
	public String botonRestablecerTodo() {
		return "Reset all";
	}

	@Override
	public String nombreLuckPermsNoCargado() {
		return "LuckPerms not loaded";
	}

	@Override
	public String mensajeLuckPermsNoCargado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error was detected while accessing the LuckPerms API.</b>"
				+ "<p>The message indicates that <b>LuckPerms was not loaded</b> when another plugin attempted to use it.</p>"
				+ "<p><b>Possible causes:</b></p>" + "<ul>"
				+ "<li>The <b>LuckPerms plugin is not installed</b> or <b>failed to start up</b>.</li>"
				+ "<li>Another plugin is attempting to access LuckPerms <b>too early</b> or <b>incorrectly</b>.</li>"
				+ "</ul>" + "<p>It is recommended to <b>check the console</b> using the link to identify "
				+ "the plugin calling LuckPerms and verify its compatibility.</p>";
	}

	@Override
	public String nombreIrisShaderpackNoEncontrado() {
		return "Iris shaderpack not loaded";
	}

	@Override
	public String mensajeIrisShaderpackNoEncontrado(String shaderpack) {
		String nombre = shaderpack == null || shaderpack.isEmpty() ? "unknown" : shaderpack;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error was detected while loading a shaderpack with Iris/Oculus.</b>"
				+ "<p><b>Affected shaderpack:</b> " + nombre + "</p>"
				+ "<p>Minecraft could not open the shaderpack file (FileSystemNotFoundException).</p>"
				+ "<p><b>Possible solutions:</b></p>" + "<ul>"
				+ "<li>Verify that the shaderpack is correctly installed in the <b>shaderpacks</b> folder.</li>"
				+ "<li>Re-download the shaderpack, as the file may be corrupted.</li>"
				+ "<li>If the issue persists, delete the <b>config/iris.properties</b> file to reset Iris configuration.</li>"
				+ "</ul>" + "<p>After applying the changes, restart the game.</p>";
	}

	@Override
	public String nombreNightConfigNoSePuedeEscribir() {
		return "Failed to write configuration file";
	}

	@Override
	public String mensajeNightConfigNoSePuedeEscribir(String ruta) {
		String archivo = ruta == null || ruta.isEmpty() ? "unknown" : ruta;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error occurred while saving a configuration file.</b>" + "<p><b>Affected file:</b> " + archivo
				+ "</p>" + "<p>Minecraft could not write the file using atomic writing (REPLACE_ATOMIC).</p>"
				+ "<p><b>This usually happens due to:</b></p>" + "<ul>"
				+ "<li>Incorrect permissions on the folder or file.</li>" + "<li>The file is marked as read-only.</li>"
				+ "<li>Another program (antivirus, backup, editor) is locking the file.</li>" + "</ul>"
				+ "<p><b>Recommendations:</b></p>" + "<ul>"
				+ "<li>Verify that you have write permissions in the folder.</li>"
				+ "<li>Remove the read-only attribute from the file.</li>"
				+ "<li>Close programs that might be using this file.</li>" + "</ul>";
	}

	@Override
	public String nombreAccesoDenegadoBackupConfig() {
		return "Access denied when creating backup";
	}

	@Override
	public String mensajeAccesoDenegadoBackupConfig(String origen, String backup) {
		String src = origen == null || origen.isEmpty() ? "unknown" : origen;
		String dst = backup == null || backup.isEmpty() ? "unknown" : backup;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A permissions error occurred while creating a backup of the configuration file.</b>"
				+ "<p><b>Original file:</b> " + src + "</p>" + "<p><b>Backup file:</b> " + dst + "</p>"
				+ "<p>The operating system blocked access during file saving.</p>"
				+ "<p><b>This usually happens due to:</b></p>" + "<ul>"
				+ "<li>Insufficient permissions on the folder.</li>" + "<li>The file is marked as read-only.</li>"
				+ "<li>Another program (antivirus, sync tool, editor) is using the file.</li>" + "</ul>"
				+ "<p><b>Recommendations:</b></p>" + "<ul>"
				+ "<li>Check the permissions of the <b>config</b> folder.</li>"
				+ "<li>Close programs that might be accessing the file.</li>"
				+ "<li>Try launching the launcher or Minecraft as administrator.</li>" + "</ul>";
	}

	@Override
	public String cdlauncherHabilitarConsola() {
		return "Enable Console";
	}

	@Override
	public String cdlauncherDescripcionCompleta() {
		return "" + "<b>Debugging Tools</b><br><br>" + "Here you can enable advanced features to debug "
				+ Statics.nombre_cd.obtener() + " and your games.<br><br>"
				+ "It is recommended to enable the development console to obtain detailed information, traces, and diagnostics during analysis.<br><br>"
				+ "If you need to test a multiplayer server in online mode, it may be necessary to allow the transfer of the access token to the "
				+ Statics.nombre_cd.obtener() + " process from privacy settings. "
				+ "This is generally <b>not recommended</b> in other cases.<br><br>"
				+ "Full instructions: <a href='https://example.com'>Link!</a>";
	}

	@Override
	public String nombreSimpleCloudsIncompatibilidadShaders() {
		return "Incompatibility: Simple Clouds vs Shaders";
	}

	@Override
	public String mensajeSimpleCloudsIncompatibilidadShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Incompatibility detected between Simple Clouds and shaders.</b>"
				+ "<p>Simple Clouds is incompatible with shadow mods (Iris/Oculus) when Distant Horizons is installed.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Remove <b>Simple Clouds</b> if you wish to use shaders.</li>"
				+ "<li>Alternatively, uninstall <b>Iris or Oculus</b> if you prefer to keep Simple Clouds.</li>"
				+ "</ul>"
				+ "<p>This limitation originates from the Simple Clouds mod itself and cannot be resolved without modifying its code.</p>";
	}

	@Override
	public String colorBotonBaraLateral() {
		return "Sidebar button colour";
	}

	@Override
	public String profilerTitulo() {
		return "Profiler";
	}

	@Override
	public String profilerDescripcion() {
		return "Performance analysis tool based on instrumentation and sampling.";
	}

	@Override
	public String profilerIniciar() {
		return "Start";
	}

	@Override
	public String profilerDetener() {
		return "Stop";
	}

	@Override
	public String profilerLimpiar() {
		return "Clear";
	}

	@Override
	public String profilerEstadoIniciado() {
		return "Profiler started.";
	}

	@Override
	public String profilerEstadoDetenido() {
		return "Profiler stopped.";
	}

	@Override
	public String profilerMuestraHilo(String nombreHilo) {
		return "Sample received from thread: " + nombreHilo;
	}

	@Override
	public String samplerDescripcion() {
		return "Periodic sampling of stacks to detect bottlenecks and deadlocks.";
	}

	@Override
	public String entrarAlJuego() {
		return "Enter Game";
	}

	@Override
	public String nombreRutaCaracteresInvalidos() {
		return "Invalid path: disallowed characters";
	}

	@Override
	public String mensajeRutaCaracteresInvalidos() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "System path error detected.</b>"
				+ "<p>Minecraft failed to start due to illegal characters in a folder name.</p>"
				+ "<p>The system detected an invalid character in the path (e.g.: ':' or other special symbols).</p>"
				+ "<p><b>Recommended solution:</b></p>" + "<ul>" + "<li>Rename the instance or profile folder.</li>"
				+ "<li>Use only basic ASCII characters (A-Z, a-z, 0-9).</li>"
				+ "<li>Avoid accented letters, special symbols, problematic spaces, and emojis.</li>" + "</ul>"
				+ "<p>Valid example: <b>MiInstancia1</b></p>"
				+ "<p>Invalid example: <b>Instancia🔥</b> or <b>Instancia:Mod</b></p>";
	}

	@Override
	public String nombreTwilightForestIntelShaders() {
		return "Crash: Twilight Forest + Intel Drivers";
	}

	@Override
	public String mensajeTwilightForestIntelShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Shader failure detected in Twilight Forest with Intel GPU.</b>"
				+ "<p>This error is related to Intel graphics drivers when loading shaders from the Twilight Forest mod.</p>"
				+ "<p>The crash occurs within the driver (igxelpicd64) and is not a direct issue with the mod or Minecraft.</p>"
				+ "<p><b>Recommended solutions:</b></p>" + "<ul>"
				+ "<li>Update Intel drivers to the latest available version.</li>"
				+ "<li>Specifically test versions 31.0.101.8331 or 31.0.101.8247 WHQL, which reportedly do not exhibit this issue.</li>"
				+ "</ul>" + "<p>Official issue tracking:</p>"
				+ "<p><a href='https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273'>"
				+ "https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273</a></p>"
				+ "<p><b>Note:</b> Some older Intel GPUs may not receive updates that fix this issue.</p>";
	}

	@Override
	public String nombreForgeLanguageProviderNoCarga() {
		return "Forge: language provider failed to load";
	}

	@Override
	public String mensajeForgeLanguageProviderNoCarga(String provider) {
		String providerTexto = (provider == null || provider.isEmpty()) ? "Unknown provider" : provider;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Forge failed to load a language provider.</b>"
				+ "<p>An error occurred while initialising an IModLanguageProvider.</p>" + "<p><b>Failed provider:</b> "
				+ providerTexto + "</p>" + "<p>This issue usually occurs when:</p>" + "<ul>"
				+ "<li>A required dependency is missing (e.g., Kotlin for Forge).</li>"
				+ "<li>The mod version is incompatible with your Forge version.</li>"
				+ "<li>The mod file is corrupted.</li>" + "</ul>" + "<p><b>Recommended solutions:</b></p>" + "<ul>"
				+ "<li>Reinstall the relevant mod.</li>" + "<li>Verify that all its dependencies are installed.</li>"
				+ "<li>Ensure you are using versions compatible with your current Forge.</li>" + "</ul>";
	}

	@Override
	public String nombreLetsDoCompatInterceptApply() {
		return "Crash: Lets Do Compat (RecipeManager intercept)";
	}

	@Override
	public String mensajeLetsDoCompatInterceptApply() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Crash detected in Lets Do Compat (interceptApply).</b>"
				+ "<p>The error occurs within a transformation of the method "
				+ "<b>RecipeManager.interceptApply</b> performed by Lets Do Compat.</p>"
				+ "<p>This usually indicates:</p>" + "<ul>"
				+ "<li>Incompatibility between Lets Do Compat and another mod that modifies recipes.</li>"
				+ "<li>Incorrect version for your Minecraft version.</li>"
				+ "<li>Conflict between transformers (mixin/coremod).</li>" + "</ul>"
				+ "<p><b>Recommended solutions:</b></p>" + "<ul>"
				+ "<li>Try temporarily removing Lets Do Compat to confirm the conflict.</li>" + "</ul>";
	}

	@Override
	public String nombreJEIItemGroupCrash() {
		return "JEI: Item Group crash (incompatible plugin)";
	}

	@Override
	public String mensajeJEIItemGroupCrash(java.util.Set<String> plugins) {
		String listaPlugins = (plugins == null || plugins.isEmpty()) ? "Unknown plugin" : String.join(", ", plugins);
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "JEI detected a crash while building an item group.</b>"
				+ "<p>One or more plugins caused an error while JEI was generating the ingredient list.</p>"
				+ "<p><b>Affected groups/plugins:</b> " + listaPlugins + "</p>" + "<p>This issue is common when:</p>"
				+ "<ul>" + "<li>A JEI plugin is poorly implemented or outdated.</li>"
				+ "<li>There is incompatibility with the current JEI version.</li>"
				+ "<li>Fabric API is used and a mod incorrectly registers its Item Group.</li>" + "</ul>"
				+ "<p><b>Recommended solutions:</b></p>" + "<ul>" + "<li>Update JEI and the listed mods.</li>"
				+ "<li>Temporarily remove the affected plugins to confirm the conflict.</li>"
				+ "<li>Report the error to the developer of the relevant mod.</li>" + "</ul>"
				+ "<p>Items from these groups will not appear in the ingredient list until the issue is resolved.</p>";
	}

	@Override
	public String nombreVersionInvalida() {
		return "Invalid mod version (SemVer)";
	}

	@Override
	public String mensajeVersionInvalida(String version, String ubicacion) {
		String v = (version == null || version.isEmpty()) ? "Unknown" : version;
		String u = (ubicacion == null || ubicacion.isEmpty()) ? "Could not locate the mod" : ubicacion;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Invalid mod version detected.</b>" + "<p>The version <b>" + v
				+ "</b> does not comply with valid SemVer format.</p>"
				+ "<p>The error indicates an empty pre-release (ends with '+').</p>" + "<p><b>Responsible mod:</b><br>"
				+ u + "</p>" + "<p><b>Recommended solution:</b></p>" + "<ul>"
				+ "<li>Edit the mod file and correct the version.</li>"
				+ "<li>Remove the trailing '+' if there is no subsequent metadata.</li>"
				+ "<li>Update the mod to a corrected version.</li>" + "</ul>";
	}

	@Override
	public String nombreJPMSIllegalAccess() {
		return "JPMS: Illegal access between modules";
	}

	@Override
	public String mensajeJPMSIllegalAccess(String claseOrigen, String moduloOrigen, String claseDestino,
			String moduloDestino) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Illegal access between modules (JPMS) detected.</b>"
				+ "<p>The Java Module System (JPMS) blocked access between classes.</p>"
				+ "<p><b>Class attempting access:</b><br>" + claseOrigen + " (module: " + moduloOrigen + ")</p>"
				+ "<p><b>Blocked class:</b><br>" + claseDestino + " (module: " + moduloDestino + ")</p>"
				+ "<p>This error occurs when a mod does not correctly declare "
				+ "exports or opens in its module-info.java.</p>" + "<p><b>Possible causes:</b></p>" + "<ul>"
				+ "<li>The module does not export the required package.</li>"
				+ "<li>The <b>opens</b> directive for reflection is missing.</li>"
				+ "<li>The mod is not properly configured for JPMS.</li>" + "</ul>"
				+ "<p>This issue must be fixed by the mod developer.</p>";
	}

	@Override
	public String nombreMixinClaseMalUbicada() {
		return "Mixin: class misplaced in mixin package";
	}

	@Override
	public String mensajeMixinClaseMalUbicada(String clase, String paquete, String archivoMixin) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Class incorrectly placed in Mixin package.</b>"
				+ "<p>A regular class was placed inside a package declared as a mixin.</p>"
				+ "<p><b>Conflicting class:</b><br>" + clase + "</p>" + "<p><b>Declared mixin package:</b><br>"
				+ paquete + "</p>" + "<p><b>Responsible mixins file:</b><br>" + archivoMixin + "</p>"
				+ "<p>Regular classes must not reside within the package defined in mixins.json.</p>"
				+ "<p>Only classes annotated as mixins should exist in that package.</p>"
				+ "<p><b>Solution for devs:</b> Move regular classes out of the mixin package "
				+ "or correct the configuration in mixins.json.</p>";
	}

	@Override
	public String problema_con_graficas_matrox() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Issue detected with Matrox GPU drivers.</b>"
				+ "<p>The log indicates the crash occurred within a Matrox driver library.</p>"
				+ "<p>Matrox GPUs (particularly G200/G400 models used in servers) "
				+ "are not designed for modern 3D rendering and may not support "
				+ "the OpenGL versions required by Minecraft.</p>" + "<p><b>Recommended solutions:</b></p>" + "<ul>"
				+ "<li>Update the Matrox driver to the latest available version.</li>"
				+ "<li>Install official drivers instead of generic system drivers.</li>"
				+ "<li>If the hardware is outdated, use a GPU compatible with OpenGL 3.2 or higher.</li>" + "</ul>"
				+ "<p>On servers, these GPUs are typically intended only for basic video output "
				+ "and not for 3D applications like Minecraft.</p>";
	}

	@Override
	public String nombreVulkanModNoEncuentraGPU() {
		return "VulkanMod: incompatible GPU";
	}

	@Override
	public String mensajeVulkanModNoEncuentraGPU() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "VulkanMod failed to detect a compatible GPU.</b>"
				+ "<p>The mod <b>VulkanMod</b> attempted to start using Vulkan but could not find a GPU with proper Vulkan support.</p>"
				+ "<p>This usually occurs when:</p>" + "<ul>" + "<li>The GPU does not support Vulkan.</li>"
				+ "<li>GPU drivers are outdated or missing.</li>"
				+ "<li>An incorrect graphics adapter is being used (e.g., integrated GPU instead of dedicated).</li>"
				+ "</ul>" + "<p><b>Recommended solutions:</b></p>" + "<ul>"
				+ "<li>Update GPU drivers to the latest version.</li>"
				+ "<li>Verify that your GPU supports Vulkan.</li>"
				+ "<li>If you have two GPUs, force the dedicated one for Minecraft.</li>"
				+ "<li>If your GPU does not support Vulkan, uninstall VulkanMod.</li>" + "</ul>";
	}

	@Override
	public String nombreRenderOutlineRendertypeInvalido() {
		return "Invalid RenderType for outline";
	}

	@Override
	public String mensajeRenderOutlineRendertypeInvalido(boolean enchantDetectado) {
		String base = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A mod attempted to apply an outline to an incompatible RenderType.</b>" + "<p>The error was:</p>"
				+ "<code>Can't render an outline for this rendertype!</code>";

		if (enchantDetectado) {
			base += "<p><b>The mod enchant-outline / better-enchants was detected in the report.</b></p>"
					+ "<p>This mod is known to cause this issue in recent versions of Minecraft.</p>"
					+ "<p><b>Recommended solution:</b> remove or update enchant-outline.</p>";
		} else {
			base += "<p>This issue is typically related to mods that modify rendering "
					+ "(Entity Model Features, Entity Texture Features, Visuality, or conflicts with Sodium).</p>"
					+ "<p><b>Recommended solution:</b> update or disable rendering mods one by one.</p>";
		}

		return base;
	}

	@Override
	public String nombreDivineRPGDimensionalInventoryNPE() {
		return "DivineRPG – Null DimensionalInventory";
	}

	@Override
	public String mensajeDivineRPGDimensionalInventoryNPE() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "DivineRPG attempted to save a null DimensionalInventory.</b>" + "<p>The game threw:</p>"
				+ "<code>Cannot invoke DimensionalInventory.saveInventory(...) because \"d\" is null</code>"
				+ "<p>This is a known bug in DivineRPG related to the Vethean inventory system.</p>"
				+ "<p><b>Recommended solution:</b></p>" + "<ul>" + "<li>Go to the DivineRPG config file.</li>"
				+ "<li>Set <code>saferVetheanInventory=true</code></li>" + "<li>Save and restart the game.</li>"
				+ "</ul>" + "<p>It is also recommended to update DivineRPG if a newer version is available.</p>";
	}

	@Override
	public String nombreRenderPassNoCerrado() {
		return "Render Pass conflict";
	}

	@Override
	public String mensajeRenderPassNoCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A conflict was detected in the rendering system.</b>" + "<p>The game threw:</p>"
				+ "<code>Close the existing render pass before performing additional commands</code>"
				+ "<p>This error is typically caused by conflicts between rendering mods such as "
				+ "Iris, OptiFine, VulkanMod, or others that modify the graphics pipeline.</p>";
	}

	@Override
	public String nombreProblemaFeatherClient() {
		return "Feather Client internal crash";
	}

	@Override
	public String mensajeProblemaFeatherClientSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An internal crash in Feather Client was detected.</b>" + "<p>The game threw:</p>"
				+ "<code>NoClassDefFoundError: feather/lib/sentry/Sentry</code>"
				+ "<p>This error is caused by Feather Client.</p>" + "<p>Feather is not recommended because:</p>"
				+ "<ul>" + "<li>It uses proprietary, modified versions of popular mods.</li>"
				+ "<li>It breaks compatibility with standard Fabric.</li>"
				+ "<li>It functions as a pre-bundled modpack with internal modifications.</li>"
				+ "<li>It often causes conflicts with Sodium and other performance mods.</li>" + "</ul>"
				+ "<p>It is recommended to use a standard Fabric installation instead of Feather.</p>";
	}

	@Override
	public String nombreConflictoIrisFlywheelCreate() {
		return "Iris + Flywheel conflict (Create 6)";
	}

	@Override
	public String mensajeConflictoIrisFlywheelCreate() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Conflict detected between Iris and Flywheel in Create 6.</b>" + "<p>The game threw:</p>"
				+ "<code>NoSuchFieldError: TESSELATION_SHADERS</code>"
				+ "<p>Internal references <code>$irisflw$</code> were detected, "
				+ "indicating a conflict between Iris and Flywheel.</p>"
				+ "<p>Iris Flywheel 2.0 for Create 6 is officially compatible only with NeoForge.</p>"
				+ "<p>If you are using Forge or Fabric, this combination may cause this error.</p>";
	}

	@Override
	public String nombreModeloGeckoNoEncontrado() {
		return "GeckoLib model not found";
	}

	@Override
	public String mensajeModeloGeckoNoEncontrado(String modelo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A mod failed to locate a GeckoLib model.</b>" + "<p>Affected model:</p>" + "<code>" + modelo
				+ "</code>" + "<p>This error occurs when a <code>.geo.json</code> file is missing "
				+ "or misconfigured within the mod.</p>" + "<p>Possible causes:</p>" + "<ul>"
				+ "<li>The model was deleted but is still referenced.</li>" + "<li>Incorrect file path.</li>"
				+ "<li>File missing from inside the JAR.</li>" + "<li>Incompatible mod version.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaAnimacionCobblemon() {
		return "Cobblemon – Missing animation";
	}

	@Override
	public String mensajeAnimacionCobblemon(String animacion, String grupo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Cobblemon attempted to play a non-existent animation.</b>" + "<p>Animation:</p>" + "<code>"
				+ animacion + "</code>" + "<p>Group:</p>" + "<code>" + grupo + "</code>"
				+ "<p>This error usually occurs when:</p>" + "<ul>"
				+ "<li>Incompatible versions of Cobblemon are mixed.</li>"
				+ "<li>An addon does not match the installed version.</li>"
				+ "<li>Internal resources or animations are missing.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaLunarClient() {
		return "Lunar Client internal crash";
	}

	@Override
	public String mensajeProblemaLunarClient() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An internal crash in Lunar Client was detected.</b>"
				+ "<p>The error originates from the Lunar Client itself, not from the base game or mods.</p>"
				+ "<p>Lunar Client uses internal, custom modifications that may "
				+ "cause incompatibilities with mods or specific configurations.</p>"
				+ "<p>It is recommended to test with a standard Minecraft installation "
				+ "to rule out issues caused by the client itself.</p>";
	}

	@Override
	public String nombreAccesoIlegalMod() {
		return "Illegal access to method or field";
	}

	@Override
	public String mensajeAccesoIlegalMod(String clase, String miembro) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A mod attempted to access a protected/private method or field.</b>" + "<p>Responsible class:</p>"
				+ "<code>" + clase + "</code>" + "<p>Accessed member:</p>" + "<code>" + miembro + "</code>"
				+ "<p>This error usually occurs when:</p>" + "<ul>"
				+ "<li>The mod was compiled for a different Minecraft version.</li>"
				+ "<li>Incompatible mappings are mixed.</li>" + "<li>The mod is outdated.</li>"
				+ "<li>The wrong loader is used (Fabric/Forge/NeoForge).</li>" + "</ul>";
	}

	@Override
	public String mensajeErrorCargaFuncionDatapack(String nombreFuncion) {
		String funcion = nombreFuncion == null || nombreFuncion.isEmpty() ? ""
				: " <code>" + nombreFuncion + "</code>";
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>A data-pack function could not be loaded" + funcion + ".</b>";
	}

	@Override
	public String nombreErrorCargaFuncionDatapack() {
		return "Data-pack function load failure";
	}

	@Override
	public String nombreErrorParseoDataPack() {
		return "Error loading datapack/resourcepack";
	}

	@Override
	public String mensajeErrorCargaDatapacks() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>Minecraft could not load data packs; server startup cannot continue.</b>";
	}

	@Override
	public String nombreErrorCargaDatapacks() {
		return "Fatal data-pack loading failure";
	}

	@Override
	public String mensajeErrorParseoDataPack(String archivo, String pack) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A datapack or resourcepack failed to load.</b>" + "<p>Problematic file:</p>" + "<code>" + archivo
				+ "</code>" + "<p>Pack:</p>" + "<code>" + pack + "</code>"
				+ "<p>The game could not parse this file, causing registry loading errors.</p>"
				+ "<p>This issue is usually caused by:</p>" + "<ul>" + "<li>Malformed JSON.</li>"
				+ "<li>Incompatible pack version.</li>" + "<li>Pack outdated for the current game version.</li>"
				+ "<li>Conflict between datapacks.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorCompilacionShader() {
		return "Shader compilation error";
	}

	@Override
	public String mensajeErrorCompilacionShader() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Shader compilation failed.</b>" + "<p>The game could not compile one of the active shaders.</p>"
				+ "<p>This issue is usually related to Sodium, Iris, or incompatible shaderpacks.</p>"
				+ "<p>Recommendations:</p>" + "<ul>" + "<li>Try a different shader.</li>"
				+ "<li>Temporarily disable shaders.</li>" + "<li>Update your GPU drivers.</li>"
				+ "<li>If the issue persists, try launching the game without Sodium.</li>" + "</ul>";
	}

	public String nombreErrorCreacionModelo() {
		return "Error creating or loading a model";
	}

	public String mensajeErrorCreacionModelo(String modelo) {
		StringBuilder sb = new StringBuilder();
		sb.append("<p>An error occurred while attempting to create or load a Minecraft model.</p>");
		if (modelo != null && !modelo.isEmpty()) {
			sb.append("<p>Affected model: <code>").append(modelo).append("</code></p>");
		}
		sb.append("<p>This type of error usually occurs when:</p>");
		sb.append("<ul>");
		sb.append("<li>A mod has a misconfigured model.</li>");
		sb.append("<li>A JSON model is corrupted or incomplete.</li>");
		sb.append("<li>There is a conflict between mods that modify models or rendering.</li>");
		sb.append("<li>A resource pack or datapack contains incompatible models.</li>");
		sb.append("</ul>");
		sb.append("<p>Try to identify which mod or resource pack provides the indicated model.</p>");
		return sb.toString();
	}

	public String posibleConflictoCoolerAnimations() {
		StringBuilder sb = new StringBuilder();
		sb.append("<p><b>Possible cause detected:</b></p>");
		sb.append("<p>Activity from the <b>Cooler Animations</b> mod was detected in the log.</p>");
		sb.append(
				"<p>This mod modifies the animation and model system and may, in some cases, cause model loading errors.</p>");
		sb.append(
				"<p>If the issue persists, try launching the game without Cooler Animations to see if the error disappears.</p>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaStarlight() {
		return "Starlight issue";
	}

	@Override
	public String problemaBlockStarlightEngineDetectado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An error related to Starlight was detected.</b>"
				+ "<p>The error occurred within <code>BlockStarLightEngine.initNibble</code>.</p>"
				+ "<p>This indicates a failure in the lighting engine of the <b>Starlight</b> mod.</p>"
				+ "<p>Starlight is a mod that completely overhauls Minecraft’s lighting system and is known to cause various issues in certain mod environments.</p>"
				+ "<p>This is just one of several known errors associated with Starlight.</p>"
				+ "<p>If the issue persists, try launching the game without Starlight.</p>";
	}

	@Override
	public String nombreProblemaAAAParticlesEffekseer() {
		return "AAAParticles / Effekseer issue";
	}

	@Override
	public String problemaAAAParticlesEffekseer() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A native crash related to Effekseer was detected.</b>"
				+ "<p>The error occurred within the native library <code>EffekseerNativeForJava</code>.</p>"
				+ "<p>This library is used by the <b>AAAParticles</b> mod developed by ChloePrime.</p>"
				+ "<p>Crashes in native libraries typically indicate issues within the mod itself or its native dependencies.</p>"
				+ "<p>If the issue persists, try launching the game without AAAParticles.</p>";
	}

	// English (UK)
	@Override
	public String javaProblematica() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A native crash of the Java runtime environment (JVM) was detected.</b>"
				+ "<p>This type of error occurs within the Java Virtual Machine itself (for example, in <code>jvm.dll</code>, <code>libjvm.so</code>, etc.), "
				+ "and is not necessarily caused by a mod.</p>"
				+ "<p>Although in rare cases it may originate from mods using incompatible native libraries, "
				+ "<b>it is much more likely to be due to a faulty, corrupt, or outdated version of the JVM</b>.</p>"
				+ "<p>This is especially common if you are using an old or unofficial build of your Java version (for example, community builds without support).</p>"
				+ "<p><b>We recommend using a reliable and maintained JVM:</b></p>" + "<ul>"
				+ "<li><b>Red Hat Build of OpenJDK</b> (stable, well-tested, ideal for Windows/Linux)</li>"
				+ "<li><b>OpenLogic OpenJDK</b> (cross-platform support, including macOS Intel)</li>"
				+ "<li><b>Azul Zulu</b> (certified, with free LTS support)</li>"
				+ "<li><b>Oracle JDK</b> (official, with regular updates)</li>" + "</ul>"
				+ "<p>Avoid unknown, custom, or very old builds, as they may contain critical errors in the JVM engine.</p>"
				+ "<p><b>Do you use Prism Launcher or TLauncher?</b> It is very easy to set up a custom JVM: "
				+ "in Prism Launcher, go to <i>Instalaciones</i> → <i>Editar instancia</i> → <i>Configuración de Java</i>; "
				+ "in TLauncher, go to <i>Settings</i> → <i>Java Settings</i> and select the path of your downloaded JDK/JRE. "
				+ "It is also possible that your garbage collector is experiencing issues; in such a case, you should switch to ZGC."

				+ "You do not need to change the system JVM!</p>";
	}

	@Override
	public String nombreProblemaParanoiaC2ME() {
		return "Conflict between Paranoia and C2ME";
	}

	@Override
	public String problemaParanoiaC2ME() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A conflict was detected between the Paranoia and C2ME mods.</b>"
				+ "<p>The error indicates that <code>ThreadLocalRandom</code> was accessed from an incorrect thread.</p>"
				+ "<p>This usually occurs when the <b>Paranoia</b> mod executes code that is not thread-safe while <b>C2ME</b> is performing multithreading optimisations.</p>"
				+ "<p>This type of conflict is common with mods created using MCreator.</p>"
				+ "<p>If the issue persists, try launching the game without Paranoia or disable C2ME.</p>";
	}

	@Override
	public String nombreProblemaAssetsDirFaltante() {
		return "Minecraft assets directory missing";
	}

	@Override
	public String problemaAssetsDirFaltante() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft could not locate the assets directory.</b>"
				+ "<p>The launcher attempted to start the game with an invalid assets path.</p>"
				+ "<p>This means the game’s resource files (assets) are missing or were not installed correctly.</p>"
				+ "<p>This issue usually occurs with incorrect Minecraft installations or misconfigured launchers.</p>"
				+ "<p>It can also happen when using unofficial launchers that mishandle assets, such as FreshCraft.</p>"
				+ "< p>If the issue persists, try reinstalling the modpack or launching the game from an official or trusted launcher.</p>";
	}

	@Override
	public String dependenciaInstalar(String dependencia, String version) {
		return "Install " + dependencia + " version " + version + " or later";
	}

	@Override
	public String dependenciaReemplazarRango(String dependencia, String min, String max) {
		return "Replace " + dependencia + " with a version between " + min + " and " + max;
	}

	@Override
	public String dependenciaFaltanteMinima(String mod, String dependencia, String version) {
		return "The mod " + mod + " requires " + dependencia + " minimum version " + version;
	}

	@Override
	public String dependenciaFaltanteWildcard(String mod, String dependencia, String version) {
		return "The mod " + mod + " requires " + dependencia + " version " + version;
	}

	@Override
	public String dependenciaVersionIncorrecta(String mod, String dependencia, String min, String max, String actual) {

		return "The mod " + mod + " requires " + dependencia + " between " + min + " and " + max + " (current: "
				+ actual + ")";
	}

	@Override
	public String nombreProblemaCupboardVersion() {
		return "Incompatible Cupboard version";
	}

	@Override
	public String problemaCupboardVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A crash caused by an old version of Cupboard has been detected.</b>"
				+ "<p>The error occurs within <code>ClientConfigCompat.setupNeoforge</code> because "
				+ "<code>ModList.get()</code> returns <code>null</code>.</p>"
				+ "<p>This is a known issue in older versions of the <b>Cupboard</b> mod.</p>"
				+ "<p>Older versions such as <b>3.2</b> contain this bug.</p>"
				+ "<p><b>Solution:</b> update Cupboard to version <b>3.5</b> or later.</p>";
	}

	@Override
	public String fmlEarlyWindowMacOSOpenGL() {
		return "It is because you are on macOS and the game is attempting to use OpenGL, which is not compatible with the latest versions of macOS. "
				+ "You need to use a version of Minecraft that supports Metal or use Linux if you have an Intel, M1, or M2 Mac, but not M3+ or Neo.";
	}

	@Override
	public String nombreAnimacionGeckoNoEncontrada() {
		return "GeckoLib animation not found";
	}

	@Override
	public String mensajeAnimacionGeckoNoEncontrada(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A mod failed to load a GeckoLib animation file.</b>" + "<p>Affected file:</p>" + "<code>" + archivo
				+ "</code>" + "<p>This error occurs when an animation <code>.json</code> file does not exist, "
				+ "has syntax errors, or the path is incorrect.</p>" + "<p>Possible causes:</p>" + "<ul>"
				+ "<li>The file was deleted but is still referenced in the code.</li>"
				+ "<li>Syntax error within the JSON file.</li>" + "<li>Incorrect path defined in the mod registry.</li>"
				+ "<li>Dependency conflicts or incompatible version.</li>" + "</ul>";
	}

	@Override
	public String nombreAnimacionGeckoInexiste() {
		return "GeckoLib Animation Not Found";
	}

	@Override
	public String mensajeAnimacionGeckoInexiste(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A mod could not find a GeckoLib animation file.</b>" + "<p>Affected file:</p>" + "<code>" + archivo
				+ "</code>"
				+ "<p>This error occurs when GeckoLib attempts to load an animation that does not exist at the specified path. "
				+ "Unlike a load error (syntax), this error indicates that the file is physically missing or the path is incorrect.</p>"
				+ "<p>Possible causes:</p>" + "<ul>"
				+ "<li>The <code>.json</code> file was deleted or not included in the mod's final JAR.</li>"
				+ "<li>Typographical error in the path defined in the code (e.g., 'animations' vs 'animaciones').</li>"
				+ "<li>Case sensitivity discrepancy (the server operating system is Linux (sensitive) and development was on Windows (insensitive)).</li>"
				+ "<li>The mod is not fully updated or its dependencies are broken.</li>" + "</ul>";
	}

	@Override
	public String nombreRegistroDuplicadoObjeto() {
		return "Duplicate Registry Conflict";
	}

	@Override
	public String mensajeRegistroDuplicadoObjeto(String mod1, String mod2, String objeto) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message: Only descriptive text carries the error colour
		String mensajeBase = "<span style='color:#" + color
				+ "'>Critical conflict: An object has been attempted to be registered twice. " + "The mods </span>"
				+ mod1 + "<span style='color:#" + color + "'> and </span>" + mod2 + "<span style='color:#" + color
				+ "'> are attempting to register the same object. " + "Conflicting object: </span>" + objeto
				+ "<br><br>";

		// Repair instructions
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "This generally occurs when two different mods add an object with the same name "
				+ "in the same namespace, or when there is an error in the code of one of the mods.<br><br>"
				+ "<b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Check if one of the mods is an update or fork of the other.</li>"
				+ "<li>Try removing one of the two conflicting mods.</li>"
				+ "<li>Review the configuration files of both mods to see if you can change the object's ID.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreFalloFabricRenderingAPI() {
		return "Fabric Rendering API Missing";
	}

	@Override
	public String mensajeFalloFabricRenderingAPI() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color
				+ "'>A mod (generally Porting Lib or its dependents) has failed because the </span>"
				+ "Fabric Rendering API<span style='color:#" + color + "'> is not available.</span><br><br>";

		// Repair instructions (Updated for modern versions where Indium is obsolete)
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Recommended solution:</b><br>"
				+ "The message suggests installing Indium, but this mod is obsolete in modern versions of the game.<br>"
				+ "<ul>"
				+ "<li><b>Update Sodium</b> to version <b>0.6.0</b> or higher (this version includes the necessary support).</li>"
				+ "<li>Ensure you have <b>Fabric API</b> installed if you do not already have it.</li>"
				+ "<li>If you are using an older version of the game (1.20.6 or lower), then install Indium.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreRestriccionesDependenciaNoCumplidas() {
		return "Unmet Dependency Restrictions";
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad, List<String[]> conflictos) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>Found </span>" + cantidad + "<span style='color:#"
				+ color + "'> unmet dependency restrictions.</span><br><br>";

		// Building the conflict list
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictos != null && !conflictos.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Conflicts detected in the following files:</span><br><ul>");
			for (String[] par : conflictos) {
				String dep = par[0]; // Dependency
				String jar = par[1]; // JAR file
				// Variable in default colour, fixed text in error colour
				listaDetalle.append("<li>").append("<span style='color:#").append(color).append("'>File: </span>")
						.append(jar).append("<br><span style='color:#").append(color).append("'>Requires: </span>")
						.append(dep).append("</li>");
			}
			listaDetalle.append("</ul><br>");
		}

		// Repair instructions
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "This occurs when two or more mods require different and incompatible versions of the same internal library.<br><br>"
				+ "<b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Try updating or removing the mods listed above to resolve the incompatibility.</li>"
				+ "<li>If you cannot find a compatible version, you can try manually editing the <code>mods.toml</code> file inside the mod's JAR file (using a compressor like WinRAR or 7-Zip) to change or remove the version restriction, although this may cause instability.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad,
			Map<String, List<String>> conflictosPorMod) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>Found </span>" + cantidad + "<span style='color:#"
				+ color + "'> unmet dependency restrictions.</span><br><br>";

		// Building the list grouped by Mod
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictosPorMod != null && !conflictosPorMod.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Mods involved and requested dependencies:</span><br><ul>");

			for (Map.Entry<String, List<String>> entry : conflictosPorMod.entrySet()) {
				String archivo = entry.getKey();
				List<String> dependencias = entry.getValue();

				// Mod name (default colour)
				listaDetalle.append("<li><b>").append(archivo).append("</b>");

				// List of dependencies for this mod
				listaDetalle.append("<ul>");
				for (String dep : dependencias) {
					// Dependency (default colour)
					listaDetalle.append("<li>").append(dep).append("</li>");
				}
				listaDetalle.append("</ul></li>");
			}
			listaDetalle.append("</ul><br>");
		} else {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Specific files could not be determined from the log.</span><br>");
		}

		// Repair instructions
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "This error occurs when mods include internal versions of libraries (JarInJar) that are incompatible with each other.<br><br>"
				+ "<b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Review the list above to identify which mods request different versions of the same library.</li>"
				+ "<li>Try updating both mods to their latest versions.</li>"
				+ "<li>As a last resort, you can open the mod's <code>.jar</code> file with a compressor (such as WinRAR), edit <code>META-INF/mods.toml</code> and manually modify the dependency's version range, although this is risky and may break the mod.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String nombreNeruinaOcultaAdvertencia() {
		return "Neruina Prevents Debugging";
	}

	@Override
	public String mensajeNeruinaOcultaAdvertencia() {
		String color = Config.obtenerInstancia().obtenerColorAdvertencia();

		// Main warning
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Warning:</b> The <b>Neruina</b> mod is failing while attempting to handle an error, which hides the true cause of the crash.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Neruina is often unnecessary and makes it difficult to know what is actually failing. It is recommended to remove it for debugging.</span><br><br>";

		// Recovery instructions
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Recovery instructions:</b><br>"
				+ "1. **MCForge**: Go to '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Go to 'config/neoforge-server.toml'.<br>"
				+ "   *(Note: In local games/Singleplayer, worlds are in the 'saves' folder)*.<br>"
				+ "3. Change **removeErroringBlockEntities** and **removeErroringEntities** to **true**.<br><br>"
				+ "<b>Other options:</b><br>"
				+ "- **MCEdit**: Use it to manually delete the entity at the indicated coordinates.<br>"
				+ "- If this error persists, Neruina may not be functioning correctly and may simply be generating new errors."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreApothicAttributeSinDueño() {
		return "Apothic Attributes Error";
	}

	@Override
	public String mensajeApothicAttributeSinDueño(boolean chestCavityDetectado) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Apothic Attributes</b> has detected a conflict: A <b>AttributeMap</b> was modified without having an assigned owner.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "This generally occurs when a mod attempts to modify entity attributes (such as health, damage, speed) "
				+ "at an inappropriate time or in an incorrect manner.</span><br><br>";

		// Specific note about Chest Cavity
		String notaChestCavity = "";
		if (chestCavityDetectado) {
			notaChestCavity = "<span style='color:#" + color + "'>"
					+ "<b>The Chest Cavity mod has been detected in the log.</b> "
					+ "This mod is a common cause of this specific error due to how it handles entity attributes.</span><br><br>";
		}

		// Repair instructions
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>If Chest Cavity is installed, try updating it or temporarily removing it to verify if it is the cause.</li>"
				+ "<li>Check if there are other mods that modify mob attributes and try disabling them.</li>"
				+ "<li>Look for updates to <b>Apothic Attributes</b> as this could be an error fixed in recent versions.</li>"
				+ "</ul></span>";

		return mensajeBase + notaChestCavity + instrucciones;
	}

	@Override
	public String nombreErrorPotBlockEntity() {
		return "DecoratedPot Error (Cataclysm)";
	}

	@Override
	public String mensajeErrorPotBlockEntity() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "An incompatibility error has occurred with <b>DecoratedPotBlockEntity</b>.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "This is a known issue in version 1.19.2 of the <b>L_Enders_Cataclysm</b> mod, "
				+ "where a required implementation by the game is missing.</span><br><br>";

		// Solution
		String solucion = "<span style='color:#" + color + "'>" + "<b>Recommended solution:</b><br>"
				+ "Install the <b>PotFix (Cataclysm Patch)</b> mod to fix this error.<br>"
				+ "You can download it here: <a href='https://www.curseforge.com/minecraft/mc-mods/potfix-cataclysm-patch'>CurseForge - PotFix</a>"
				+ "</span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorPreloadingTricks() {
		return "Preloading Tricks Error";
	}

	@Override
	public String mensajeErrorPreloadingTricks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "A conflict caused by <b>Preloading Tricks</b> has been detected.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "The error <i>ClassCastException: String cannot be cast to ModuleDescriptor</i> "
				+ "indicates that the mod is manipulating classes of the Java module system incorrectly.</span><br><br>";

		// Explanation and Solution
		String explicacion = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> is a mod designed primarily for <b>developers</b>. "
				+ "It performs complex class modification operations (mixins) at a very early stage of game loading, "
				+ "which can easily break stability if there are other interactions.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Remove the <b>Preloading Tricks</b> mod. It is generally not necessary for playing on public servers or stable packs.</li>"
				+ "<li>If you are a developer and need it for testing, review your environment configuration.</li>"
				+ "</ul></span>";

		return mensajeBase + explicacion;
	}

	@Override
	public String nombreErrorSimpleRadioLexiconfig() {
		return "Simple Radio / Lexiconfig Incompatibility";
	}

	@Override
	public String mensajeErrorSimpleRadioLexiconfig() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "A conflict between <b>Simple Radio</b> and <b>Lexiconfig</b> has been detected.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "The error occurs during the 'shelveLexicons' process, indicating a binary incompatibility between both libraries.</span><br><br>";

		// Specific solution
		String solucion = "<span style='color:#" + color + "'>" + "<b>Known cause:</b><br>"
				+ "Simple Radio is usually designed for older versions of Lexiconfig, while you have a more recent version installed.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Try using an older version of <b>Lexiconfig</b>.</li>"
				+ "<li>It is recommended to try version <b>1.3.11</b> or earlier, which are usually compatible with Simple Radio.</li>"
				+ "<li>If the problem persists, check if there is an update available for Simple Radio.</li>"
				+ "</ul></span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorMobAITweaks() {
		return "Mob AI Tweaks Error";
	}

	@Override
	public String mensajeErrorMobAITweaks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Main message
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "An error related to <b>Mob AI Tweaks</b> has been detected.</span><br><br>" + "<span style='color:#"
				+ color + "'>"
				+ "The error originates from a Mixin (<code>$mob-ai-tweaks$onSpawned</code>) that intervenes "
				+ "when an entity spawns. This usually indicates a conflict with another mod "
				+ "that also modifies mob spawning behaviour.</span><br><br>";

		// Solution
		String solucion = "<span style='color:#" + color + "'><b>Recommended solution:</b><br>" + "<ul>"
				+ "<li>Try removing <b>Mob AI Tweaks</b> to verify if the instability disappears.</li>"
				+ "</ul></span>";

		return mensajeBase + solucion;
	}

	public String nombre_verificacion_gpu() {
		return "GPU Verification (OpenGL / GPU Selection)";
	}

	public String desactivar_parche_gpu() {
		return "Disable GPU verification";
	}

	// ==================== CRASH ====================

	public String gpu_crash_posible() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The GPU verifier may have caused the game to close.</b>";
	}

	public String gpu_crash_causas() {
		return "The verification started but did not finish. This usually indicates a failure in OpenGL or in the graphics drivers.<br><br>"
				+ "Possible causes:<br>" + "- Outdated or unstable drivers<br>" + "- Problems with OpenGL<br>"
				+ "- Old GPUs or hybrid configurations";
	}

	public String gpu_crash_recomendaciones() {
		return "Recommendations:<br>" + "- Update GPU drivers<br>" + "- Force use of dedicated GPU<br>"
				+ "- Avoid remote or virtualised environments";
	}

	// ==================== NO ÓPTIMA ====================

	public String gpu_no_optima() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>The game is not using the best available GPU.</b>";
	}

	public String gpu_no_optima_detalles() {
		return "This may reduce performance (low FPS), but normally does not cause crashes on its own.";
	}

	public String gpu_recomendaciones_rendimiento() {
		return "Recommendations:<br>" + "- Force dedicated GPU in the control panel<br>"
				+ "- Configure Java/Minecraft in high performance mode";
	}

	// ==================== GENERALES ====================

	public String gpu_nota_precision() {
		return "<b>Note:</b> This detection system is not 100% perfect.";
	}

	public String gpu_consumo_energia() {
		return "More powerful GPUs consume more energy and may reduce battery life on laptops.";
	}

	public String gpu_parche_info() {
		return "You can disable this verification using the quick fix button.";
	}

	@Override
	public String nombreVerificacionRaptorLake() {
		return "Intel 13th/14th Gen CPU Stability Warning";
	}

	@Override
	public String advertenciaRaptorLakeTitulo() {
		return "Possible instability in Intel Raptor Lake processor";
	}

	@Override
	public String advertenciaRaptorLakeDetalle(String cpu, String microcode, String targetMicrocode) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Detected a " + cpu
				+ " processor with microcode " + microcode + "." + "</b> "
				+ "Intel 13th and 14th generation processors have experienced instability issues due to excessive voltage requests, "
				+ "which may shorten the processor's lifespan.<br><br>"
				+ "It is recommended to update the microcode or your motherboard's BIOS to a version that includes microcode <b>"
				+ targetMicrocode + "</b> or newer. "
				+ "<b>Warning:</b> Updating the BIOS carries risks if not done correctly.<br><br>"
				+ "<i>Note: This is almost certainly NOT the cause of your current crash, it is merely an informational notice about hardware health.</i>";
	}

	@Override
	public String desactivarVerificacionRaptorLake() {
		return "Do not warn me about this again";
	}

	@Override
	public String verArticuloRaptorLake(String fuente) {
		return "Read article on " + fuente;
	}

	@Override
	public String tituloMixins() {
		return "Mixins Explorer";
	}

	@Override
	public String mixinsBotonLateral() {
		return "Mixins";
	}

	@Override
	public String mixinsRaiz() {
		return "Mixins found";
	}

	@Override
	public String mixinsTodosLosMods() {
		return "All";
	}

	@Override
	public String mixinsModConMixin() {
		return "Mod with mixins";
	}

	@Override
	public String mixinsTooltipCombo() {
		return "Filter by mod containing mixins";
	}

	@Override
	public String mixinsRecargar() {
		return "Reload";
	}

	@Override
	public String mixinsDescompilarSeleccion() {
		return "Decompile selection";
	}

	@Override
	public String mixinsTargets() {
		return "Targets";
	}

	@Override
	public String mixinsTarget() {
		return "Target";
	}

	@Override
	public String mixinsTargetsMetodo() {
		return "Method targets";
	}

	@Override
	public String mixinsMetodos() {
		return "Methods";
	}

	@Override
	public String mixinsCampos() {
		return "Fields";
	}

	@Override
	public String mixinsCantidad() {
		return "Mixins count";
	}

	@Override
	public String mixinsDetalleMixin() {
		return "Mixin details";
	}

	@Override
	public String mixinsDetalleTarget() {
		return "Target details";
	}

	@Override
	public String mixinsDetalleMetodo() {
		return "Mixin method details";
	}

	@Override
	public String mixinsDetalleCampo() {
		return "Mixin field details";
	}

	@Override
	public String mixinsDetalleConflicto() {
		return "Conflict details";
	}

	@Override
	public String mixinsBuscarConflictos() {
		return "Search for possible conflicts";
	}

	@Override
	public String mixinsResultadosConflictos() {
		return "Conflict results";
	}

	@Override
	public String mixinsConflictosPosibles() {
		return "Possible conflicts";
	}

	@Override
	public String mixinsErrorDescompilar() {
		return "Error decompiling";
	}

	@Override
	public String mixinsColorPanel() {
		return "Mixins panel colour";
	}

	@Override
	public String mixinsColorTexto() {
		return "Mixins text colour";
	}

	@Override
	public String mixinsColorTextoSuave() {
		return "Mixins secondary text colour";
	}

	@Override
	public String mixinsAyudaUso1() {
		return "This tool shows mods with SpongePowered mixins and allows inspecting their classes, targets, methods, and fields.";
	}

	@Override
	public String mixinsAyudaUso2() {
		return "Use the top selector to filter by a specific mod or show all mods with mixins.";
	}

	@Override
	public String mixinsAyudaUso3() {
		return "Expand the tree to view each mixin, its target classes, annotated methods, and shadow fields.";
	}

	@Override
	public String mixinsAyudaUso4() {
		return "Right-click on a mod, mixin, target, method, or field to search for possible conflicts with other mixins.";
	}

	@Override
	public String mixinsAyudaUso5() {
		return "You can decompile the current selection or a conflict result to inspect the related code.";
	}

	@Override
	public String mixinsColorComboFondo() {
		return "Mod selector background colour";
	}

	@Override
	public String mixinsColorAreaContenidoFondo() {
		return "Details panel background colour";
	}

	@Override
	public String mixinsColorSeleccionTexto() {
		return "Text selection colour";
	}

	@Override
	public String mixinsColorSeleccionTextoActivo() {
		return "Selected text colour";
	}

	@Override
	public String mixinsColorAyudaTexto() {
		return "Help text colour";
	}

	@Override
	public String mixinsColorArbolFondo() {
		return "Tree background colour";
	}

	@Override
	public String mixinsColorRendererSeleccionTexto() {
		return "Tree selected text colour";
	}

	@Override
	public String mixinsColorRendererSeleccionFondo() {
		return "Tree selected background colour";
	}

	@Override
	public String mixinsColorRendererBordeSeleccion() {
		return "Tree selection border colour";
	}

	@Override
	public String depmapTitulo() {
		return "Dependency Map";
	}

	@Override
	public String depmapBotonLateral() {
		return "DepMap";
	}

	@Override
	public String depmapPestanaMapa() {
		return "Map";
	}

	@Override
	public String depmapPestanaDependientes() {
		return "Dependents";
	}

	@Override
	public String depmapRecargar() {
		return "Reload";
	}

	@Override
	public String depmapDescompilarSeleccion() {
		return "Decompile selection";
	}

	@Override
	public String depmapVerReferencias() {
		return "View references";
	}

	@Override
	public String depmapDependencias() {
		return "Dependencies";
	}

	@Override
	public String depmapDependientes() {
		return "Dependents";
	}

	@Override
	public String depmapDependiente() {
		return "Dependent";
	}

	@Override
	public String depmapSinDependencias() {
		return "No dependents";
	}

	@Override
	public String depmapSeleccionarMod() {
		return "Select mod";
	}

	@Override
	public String depmapSeleccionarModBase() {
		return "Base mod";
	}

	@Override
	public String depmapSeleccionarDependiente() {
		return "Dependent mod";
	}

	@Override
	public String depmapSeleccionarPaquete() {
		return "Package";
	}

	@Override
	public String depmapComprobarNoAlineadas() {
		return "Check misaligned";
	}

	@Override
	public String depmapResultadoNoAlineadas() {
		return "Misaligned dependencies results";
	}

	@Override
	public String depmapClaseInexistente() {
		return "Non-existent class";
	}

	@Override
	public String depmapClaseReferenciada() {
		return "Referenced class";
	}

	@Override
	public String depmapOrigen() {
		return "Origin";
	}

	@Override
	public String depmapDestino() {
		return "Destination";
	}

	@Override
	public String depmapDependenciaDetalle() {
		return "Dependency details";
	}

	@Override
	public String depmapReferenciaDetalle() {
		return "Reference details";
	}

	@Override
	public String depmapMetodoOrigen() {
		return "Origin method";
	}

	@Override
	public String depmapModBase() {
		return "Base mod";
	}

	@Override
	public String depmapTodos() {
		return "All";
	}

	@Override
	public String depmapSeleccioneUnMod() {
		return "Select a mod";
	}

	@Override
	public String depmapSeleccioneParametrosNoAlineadas() {
		return "Select the base mod, the dependent, and the package";
	}

	@Override
	public String depmapSeleccioneClaseParaDescompilar() {
		return "Select a reference or finding to decompile";
	}

	@Override
	public String depmapErrorDescompilar() {
		return "Error decompiling";
	}

	@Override
	public String depmapAyuda1() {
		return "This tool builds a dependency map between mods using class references among them.";
	}

	@Override
	public String depmapAyuda2() {
		return "The map tab shows a bubble graph with each mod linked to the dependencies it uses.";
	}

	@Override
	public String depmapAyuda3() {
		return "The dependents tab sorts mods from the one with the most dependents to the one with none.";
	}

	@Override
	public String depmapAyuda4() {
		return "You can inspect specific references between a mod and its dependencies, as well as decompile related classes.";
	}

	@Override
	public String depmapAyuda5() {
		return "The misaligned dependencies check looks for references to non-existent classes within a package or subpackage of the base mod.";
	}

	@Override
	public String depmapColorPanel() {
		return "Panel colour";
	}

	@Override
	public String depmapColorTexto() {
		return "Main text colour";
	}

	@Override
	public String depmapColorTextoSecundario() {
		return "Secondary text colour";
	}

	@Override
	public String depmapColorAyudaTexto() {
		return "Help text colour";
	}

	@Override
	public String depmapColorGrafoFondo() {
		return "Graph background colour";
	}

	@Override
	public String depmapColorListaFondo() {
		return "List background colour";
	}

	@Override
	public String depmapColorArbolFondo() {
		return "Tree background colour";
	}

	@Override
	public String depmapColorNodo() {
		return "Graph node colour";
	}

	@Override
	public String depmapColorEnlace() {
		return "Graph link colour";
	}

	@Override
	public String depmapColorSeleccion() {
		return "Selection colour";
	}

	@Override
	public String depmapColorSeleccionTexto() {
		return "Selected text colour";
	}

	@Override
	public String nombreProblemaAzureLibAnimaciones() {
		return "Issue with an AzureLib addon";
	}

	@Override
	public String mensajeProblemaAzureLibAnimaciones() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An AzureLib error was detected while loading animations.</b>"
				+ "<p>The game found an animation JSON with an incorrect format.</p>"
				+ "<p>This issue is usually caused by one of the mods or addons using <b>AzureLib</b>.</p>"
				+ "<p><b>Recommendation:</b></p>" + "<ul>"
				+ "<li>Use the <b>DepMap</b> in the sidebar to locate all addons that depend on AzureLib.</li>"
				+ "<li>Try starting the game without some of those addons until you find the one failing.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreProblemaDecocraftNatureEssentialPartnerMod() {
		return "Issue with Decocraft Nature";
	}

	@Override
	public String mensajeProblemaDecocraftNatureEssentialPartnerMod() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "An issue caused by Decocraft Nature has been detected.</b>"
				+ "<p>The error occurs when initialising the mixin config "
				+ "<code>com/razz/essentialpartnermod/mixins.json</code>.</p>"
				+ "<p>This issue can be fixed by editing the mod's JAR file.</p>" + "<p><b>Steps:</b></p>" + "<ul>"
				+ "<li>Open the JAR file with an archiver such as File Roller, Ark, WinRAR, 7-Zip, or WinZip.</li>"
				+ "<li>Navigate to <code>META-INF/MANIFEST.MF</code>.</li>" + "<li>Delete this line:</li>" + "</ul>"
				+ "<code>MixinConfigs: com/razz/essentialpartnermod/mixins.json</code>"
				+ "<p><b>Important:</b> keep the single empty line at the end of the file.</p>";
	}

	@Override
	public String mensajeTetraDeserializadorModeloEstatico() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Error detected in Tetra or one of its addons.</b>"
				+ "<p>The log indicates that a deserialiser was not found for a model type used by <b>Tetra</b> or one of its complements.</p>"
				+ "<p><b>Recommended steps:</b></p>" + "<ul>"
				+ "<li>Firstly, remove or disable the <b>Tetra addons</b> and try again.</li>"
				+ "<li>If the error persists, try removing <b>Tetra</b> as well.</li>"
				+ "<li>You may attempt to locate addons related to Tetra in <b>DepMap</b>, although they do not always appear there.</li>"
				+ "</ul>"
				+ "<p>In some cases the problem stems from an addon, but in others it is caused by <b>Tetra</b> itself.</p>";
	}

	@Override
	public String nombreTetraDeserializadorModeloEstatico() {
		return "Tetra Model Deserialisation Error";
	}

	@Override
	public String mensajeSimpleEmotesSetupAnimTail() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Error detected in Simple Emotes.</b>"
				+ "<p>The log contains the string <b>$simpleemotes$setupAnimTAIL</b>, which points directly to the <b>Simple Emotes</b> mod.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Remove or disable <b>Simple Emotes</b> and try again.</li>"
				+ "<li>If you use mods that change player or model animations, check for potential incompatibilities with <b>Simple Emotes</b>.</li>"
				+ "<li>Update <b>Simple Emotes</b> and any animation-related mods to compatible versions.</li>"
				+ "</ul>"
				+ "<p>This error usually indicates that <b>Simple Emotes</b> is directly involved in the failure.</p>";
	}

	@Override
	public String nombreSimpleEmotesSetupAnimTail() {
		return "Error in Simple Emotes";
	}

	@Override
	public String mensajeAdvertenciaSKLauncher() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "Warning regarding SKLauncher.</b>"
				+ "<p>Over the past few months, several cases of <b>corruption</b> and other issues related to <b>SKLauncher</b> have been observed.</p>"
				+ "<p>This does not mean that SKLauncher is always the cause of the error, but it may be contributing to the problem.</p>"
				+ "<p><b>Signs of possible corruption:</b></p>" + "<ul>"
				+ "<li>The game closes very early during startup.</li>"
				+ "<li>The game also crashes even <b>with no mods installed</b>.</li>" + "</ul>"
				+ "<p>If any of these cases occur, try using <b>another launcher</b> to check if the problem disappears.</p>"
				+ "<p>Consult the list of recommended launchers here:</p>"
				+ "<p><a href='https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/docs/ingles/minecraft/Launchers.md'>View launcher documentation</a></p>";
	}

	@Override
	public String nombreAdvertenciaSKLauncher() {
		return "Warning: potential issues with SKLauncher";
	}

	@Override
	public String guardTitulo() {
		return "CD Guard";
	}

	@Override
	public String guardBotonLateral() {
		return "Guard";
	}

	@Override
	public String guardEscanearTodo() {
		return "Scan servers and malware";
	}

	@Override
	public String guardEscanearServidores() {
		return "Search for servers";
	}

	@Override
	public String guardEscanearMalware() {
		return "Search for malware";
	}

	@Override
	public String guardTablaServidores() {
		return "Problematic servers";
	}

	@Override
	public String guardTablaMalware() {
		return "Malware findings";
	}

	@Override
	public String guardColServidor() {
		return "Server";
	}

	@Override
	public String guardColDefinicion() {
		return "Definition";
	}

	@Override
	public String guardColMensaje() {
		return "Message";
	}

	@Override
	public String guardColUbicacion() {
		return "Location";
	}

	@Override
	public String guardColClase() {
		return "Class";
	}

	@Override
	public String guardColCfr() {
		return "CFR";
	}

	@Override
	public String guardCfr() {
		return "Decompile";
	}

	@Override
	public String guardCfrTitulo() {
		return "Decompiled code";
	}

	@Override
	public String guardDescripcion1() {
		return "This tool allows searching for problematic servers and potential malware findings in mods.";
	}

	@Override
	public String guardDescripcion2() {
		return "There may be false positives, especially when other definitions or malware scanners are aggressive.";
	}

	@Override
	public String guardDescripcion3() {
		return "Server checking uses external definitions. If you have not downloaded them, you will need to download them first.";
	}

	@Override
	public String guardDescripcion4() {
		return "If you already have local definitions, the tool will let you decide whether to reuse them or update them.";
	}

	@Override
	public String guardDescripcion5() {
		return "In the malware table, if a class is available, you can decompile it with CFR to inspect it.";
	}

	@Override
	public String guardEstadoEscaneandoTodo() {
		return "Scanning servers and malware...";
	}

	@Override
	public String guardEstadoEscaneandoServidores() {
		return "Searching for problematic servers...";
	}

	@Override
	public String guardEstadoEscaneandoMalware() {
		return "Searching for malware...";
	}

	@Override
	public String guardEstadoListo() {
		return "Ready";
	}

	@Override
	public String guardDefsNoEncontradasTitulo() {
		return "Definitions not found";
	}

	@Override
	public String guardDefsNoEncontradasMensaje() {
		return "Server definitions not found. Do you want to download them now?";
	}

	@Override
	public String guardDefsDescargar() {
		return "Download";
	}

	@Override
	public String guardDefsCancelar() {
		return "Cancel";
	}

	@Override
	public String guardDefsActualizarTitulo() {
		return "Server definitions";
	}

	@Override
	public String guardDefsActualizarMensaje() {
		return "Local definitions already exist. Do you want to use them as they are or update them?";
	}

	@Override
	public String guardDefsUsarLocales() {
		return "Use local";
	}

	@Override
	public String guardDefsActualizar() {
		return "Update";
	}

	@Override
	public String guardFuenteDefinicionesTLauncher() {
		return "TLauncher list";
	}

	@Override
	public String guardErrorDescompilar() {
		return "Decompilation error";
	}

	@Override
	public String guardColorPanel() {
		return "Panel colour";
	}

	@Override
	public String guardColorTexto() {
		return "Text colour";
	}

	@Override
	public String guardColorTextoSecundario() {
		return "Secondary text colour";
	}

	@Override
	public String guardColorTabla() {
		return "Table colour";
	}

	@Override
	public String guardColorSeleccion() {
		return "Selection colour";
	}

	@Override
	public String guardColorSeleccionTexto() {
		return "Selected text colour";
	}

	@Override
	public String texto_de_boton_compartir_instancia_modpack() {
		return "Share instance/modpack";
	}

	@Override
	public String popup_compartir_instancia_modpack() {
		return "The function to share the instance or modpack is not yet implemented.";
	}

	@Override
	public String colorBotonCompartirVerdeOscuro() {
		return "Main share button colour";
	}

	@Override
	public String colorBotonCompartirVerdeClaro() {
		return "Link share button colour";
	}

	@Override
	public String colorTextoBotonesCompartir() {
		return "Share buttons text colour";
	}

	@Override
	public String compartirInstanciaTitulo() {
		return "Share instance";
	}

	@Override
	public String compartirInstanciaBotonLateral() {
		return "Share instance";
	}

	@Override
	public String compartirInstanciaFormato() {
		return "Format";
	}

	@Override
	public String compartirInstanciaServicio() {
		return "Upload service";
	}

	@Override
	public String compartirInstanciaBotonCompartir() {
		return "Package and share";
	}

	@Override
	public String compartirInstanciaBotonRefrescar() {
		return "Refresh";
	}

	@Override
	public String compartirInstanciaEstadoListo() {
		return "Ready";
	}

	@Override
	public String compartirInstanciaEstadoEmpaquetando() {
		return "Packaging selection...";
	}

	@Override
	public String compartirInstanciaEstadoSubiendo() {
		return "Uploading file...";
	}

	@Override
	public String compartirInstanciaEstadoError() {
		return "Error";
	}

	@Override
	public String compartirInstanciaCodigo() {
		return "Code";
	}

	@Override
	public String compartirInstanciaEnlace() {
		return "Link";
	}

	@Override
	public String compartirInstanciaMantenerAbierto() {
		return "You must keep the application open for the transfer to remain available.";
	}

	@Override
	public String compartirInstanciaSinSeleccion() {
		return "No folders or files selected.";
	}

	@Override
	public String compartirInstanciaFormatoNoSoportado() {
		return "That format is not yet supported.";
	}

	@Override
	public String compartirInstanciaServicioNoDisponible() {
		return "The selected service is not available.";
	}

	@Override
	public String compartirInstanciaSubidaCompleta() {
		return "Transfer started successfully.";
	}

	@Override
	public String compartirInstanciaErrorSubir() {
		return "Could not upload the selected file.";
	}

	@Override
	public String compartirInstanciaColorPanel() {
		return "Panel colour";
	}

	@Override
	public String compartirInstanciaColorTexto() {
		return "Text colour";
	}

	@Override
	public String compartirInstanciaPolitica1() {
		return "Recommended types: mods, configs, saves, worlds, datapacks, resource packs and option files. Avoid including unnecessary private material.";
	}

	@Override
	public String compartirInstanciaPolitica2() {
		return "Extensions can add their own upload services. Default integrated services should be shown here.";
	}

	@Override
	public String compartirInstanciaPolitica3() {
		return "wormhole.app: up to 5 GiB as normal upload; between 5 and 10 GiB requires keeping the sender open. In the current project implementation, actual integration is still pending.";
	}

	@Override
	public String compartirInstanciaPolitica4() {
		return "limewire.com: intended as a service with temporary retention. Not yet supported by this implementation.";
	}

	@Override
	public String compartirInstanciaPolitica5() {
		return "bittorrent: safest mode as it is direct P2P distribution, without central hosting. Not yet supported by this implementation.";
	}

	@Override
	public String compartirInstanciaPolitica6() {
		return "By default, the most common folders and files of an instance are selected to facilitate technical support.";
	}

	@Override
	public String compartirInstanciaPolitica7() {
		return "If you include the internal " + Statics.nombre_cd.obtener()
				+ " folder, configurations, logs and auxiliary data will also travel, so you can deselect it if not needed.";
	}

	@Override
	public String malware_fracturiser_detectado() {
		return "Possible Fracturiser detected. Evidence:";
	}

	@Override
	public String malware_info_stealer_detectado() {
		return "Possible information stealer detected. Evidence:";
	}

	@Override
	public String malware_evidencia_clase_sospechosa() {
		return "Suspicious class:";
	}

	@Override
	public String malware_evidencia_archivo_sospechoso() {
		return "Suspicious file:";
	}

	@Override
	public String malware_brightsdk_detectado() {
		return "Possible Bright SDK detected. Evidence:";
	}

	@Override
	public String malware_evidencia_paquete_sospechoso() {
		return "Suspicious package:";
	}

	@Override
	public String docsTituloVentana() {
		return "Document Reader";
	}

	@Override
	public String docsAyudaDeUso() {
		return "<b>How to use this reader</b><br>"
				+ "Select a language at the bottom to view the documentation available in that language.<br>"
				+ "In the left panel, you can navigate through folders and documents.<br>"
				+ "Clicking on a document will display its content on the right.<br>"
				+ "Internal links with the <b>docs://</b> protocol open other documents within this same reader.";
	}

	@Override
	public String docsArbolTitulo() {
		return "Documents";
	}

	@Override
	public String docsVisorTitulo() {
		return "Content";
	}

	@Override
	public String docsNoHayDocumentos() {
		return "There are no documents for this language.";
	}

	@Override
	public String docsNoHayMarkdown() {
		return "No Markdown files found for this language.";
	}

	@Override
	public String docsDocumentoNoEncontrado() {
		return "The requested document was not found.";
	}

	@Override
	public String docsErrorAlAbrirDocumento() {
		return "Error opening document:";
	}

	@Override
	public String docsCargando() {
		return "Loading documents...";
	}

	@Override
	public String docsImagenNoDisponible() {
		return "Illustration not available";
	}

	@Override
	public String colorPanelSecundario() {
		return "Secondary panel colour";
	}

	@Override
	public String colorTextoSuave() {
		return "Soft text colour";
	}

	@Override
	public String colorSeleccion() {
		return "Selection colour";
	}

	@Override
	public String colorFondoDocumento() {
		return "Document background colour";
	}

	@Override
	public String iaTituloVentana() {
		return "AI";
	}

	@Override
	public String iaTituloPrincipal() {
		return "AI Analysis";
	}

	@Override
	public String iaDescripcionTitulo() {
		return "Crash analysis agent";
	}

	@Override
	public String iaDescripcionCuerpo() {
		return "This tool opens an external agent that can help you analyse crashes, errors, and logs related to Minecraft.";
	}

	@Override
	public String iaDescripcionUso() {
		return "To use this system, open the link, sign in with a Baidu account, and then use the agent to review your crash or logs.";
	}

	@Override
	public String iaAvisoCuentaBaidu() {
		return "You will need a Baidu account to access the agent.";
	}

	@Override
	public String iaCopiarEnlace() {
		return "Copy link";
	}

	@Override
	public String iaAbrirEnlace() {
		return "Open link";
	}

	@Override
	public String iaImagenNoDisponible() {
		return "Image not available";
	}

	@Override
	public String mensajeOculusIrisUnknownShaderVariable() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possible shader error with Oculus or Iris detected.</b>"
				+ "<p>The log contains both <b>kroppeb.stareval.resolver.ExpressionResolver.resolveExpressionInternal</b> "
				+ "and <b>java.lang.RuntimeException: Unknown variable:</b>.</p>"
				+ "<p>This combination usually indicates an issue when evaluating a variable within a shader，"
				+ "often related to <b>Oculus</b>, <b>Iris</b>, or the <b>shader pack</b> in use.</p>"
				+ "<p><b>Recommended order of testing：</b></p>" + "<ul>"
				+ "<li>Firstly，start the game <b>with shaders disabled</b>.</li>"
				+ "<li>If the problem continues，try starting <b>without Oculus or Iris</b>.</li>"
				+ "<li>Update <b>Oculus/Iris</b>, the <b>shader pack</b>, and related graphics mods.</li>"
				+ "<li>If you use other rendering or graphics mods，check for incompatibilities between them.</li>"
				+ "</ul>"
				+ "<p>In practice，this fault usually stems from the <b>shader pack</b> or its interaction with <b>Oculus/Iris</b>.</p>";
	}

	@Override
	public String nombreOculusIrisUnknownShaderVariable() {
		return "Possible shader error with Oculus/Iris";
	}

	@Override
	public String mensajeItemNoExiste(String itemFaltante, String namespace) {
		String itemHtml = itemFaltante == null || itemFaltante.isEmpty() ? "(unknown)" : itemFaltante;
		String namespaceHtml = namespace == null || namespace.isEmpty() ? "(unknown)" : namespace;

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Attempted to use an item that does not exist.</b>" + "<p>The log contains the line <b>Item: "
				+ itemHtml + " does not exist</b>.</p>"
				+ "<p>This usually means that some <b>datapack</b>, <b>mod</b>, or <b>configuration</b> "
				+ "is referencing an item that is not present in the game.</p>" + "<p><b>What to check：</b></p>"
				+ "<ul>" + "<li>Check if you have installed the mod that should provide the item <b>" + itemHtml
				+ "</b>.</li>"
				+ "<li>If you do, it might be the <b>wrong version</b>, the item may have been changed or removed, "
				+ "or the mod has an issue and should be removed.</li>"
				+ "<li>If you do not have that mod, try <b>installing it</b>.</li>" + "</ul>"
				+ "<p><b>To find out which mod or datapack is requesting that item：</b></p>" + "<ul>"
				+ "<li>Use the <b>grepr</b> utility in the sidebar.</li>" + "<li><b>Do not</b> select a folder.</li>"
				+ "<li>Enable the <b>search in archives</b> option.</li>"
				+ "<li>In the search text, type the <b>namespace</b>, i.e., the part before the colon： " + "<b>"
				+ namespaceHtml + "</b>.</li>" + "</ul>"
				+ "<p>This usually helps to find which file, mod, or datapack is making the invalid reference.</p>";
	}

	@Override
	public String nombreItemNoExiste() {
		return "Non-existent item referenced";
	}

	@Override
	public String mensajeCobblemonPinkanIslandsRhyhornModelo() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Model error detected for Rhyhorn.</b>"
				+ "<p>The log contains the line <b>Unable to load model cobblemon:rhyhorn_male.geo for cobblemon:rhyhorn</b>.</p>"
				+ "<p>Although the model uses the <b>Cobblemon</b> namespace, this line is usually caused by the mod "
				+ "<b>Cobblemon: Pinkan Islands</b>, from which that <b>Rhyhorn</b> originates.</p>"
				+ "<p><b>What to try：</b></p>" + "<ul>"
				+ "<li>Remove or disable <b>Cobblemon: Pinkan Islands</b> and try again.</li>"
				+ "<li>Update <b>Cobblemon</b> and <b>Cobblemon: Pinkan Islands</b> to versions compatible with each other.</li>"
				+ "<li>If the problem started after updating one of those mods, try a different combination of versions.</li>"
				+ "</ul>"
				+ "<p>This fault usually indicates a missing, poorly registered, or incompatible model within "
				+ "<b>Cobblemon: Pinkan Islands</b>.</p>";
	}

	@Override
	public String nombreCobblemonPinkanIslandsRhyhornModelo() {
		return "Rhyhorn model error in Cobblemon: Pinkan Islands";
	}

	@Override
	public String mensajeColdSweatInitDynamicTags() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Error detected in Cold Sweat.</b>"
				+ "<p>The log contains indications such as <b>$cold_sweat$onBuildStart</b>, "
				+ "<b>InitDynamicTagsEvent.fillTag</b> and a <b>NullPointerException</b> where "
				+ "the registry appears as null.</p>"
				+ "<p>This usually indicates a problem with <b>Cold Sweat</b> when building or filling "
				+ "<b>dynamic tags</b>, normally due to incompatibility, an internal mod error, "
				+ "or a conflicting combination with another mod or datapack.</p>" + "<p><b>What to try：</b></p>"
				+ "<ul>" + "<li>Remove or disable <b>Cold Sweat</b> and try again.</li>"
				+ "<li>Update <b>Cold Sweat</b> to a version compatible with your Minecraft version and loader.</li>"
				+ "<li>If you use datapacks or mods that alter <b>tags</b>, <b>biomes</b>, <b>temperatures</b> or related registries, check them as well.</li>"
				+ "<li>If the error started after updating mods, try a different combination of versions.</li>"
				+ "</ul>" + "<p>In this case, <b>Cold Sweat</b> is directly involved in the fault.</p>";
	}

	@Override
	public String nombreColdSweatInitDynamicTags() {
		return "Cold Sweat error in dynamic tags";
	}

	@Override
	public String mensajeClassCastExceptionGeneral(String lineaClassCast) {
		String detalle = lineaClassCast == null || lineaClassCast.isEmpty() ? ""
				: "<p><b>Detected line:</b></p><p><code>" + lineaClassCast + "</code></p>";

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "ClassCastException detected.</b>"
				+ "<p>This means that a class was treated as if it were another incompatible class or interface.</p>"
				+ detalle + "<p>This type of error is usually caused by one of the following situations:</p>" + "<ul>"
				+ "<li><b>Two incompatible mods</b> conflicting with each other.</li>"
				+ "<li><b>Mixins</b>, <b>transformers</b>, or patches that modify a class and cause another part of the game to expect a different type.</li>"
				+ "<li>Other mods present in the <b>stacktrace</b> that are causing the miscast.</li>" + "</ul>"
				+ "<p><b>What to check:</b></p>" + "<ul>"
				+ "<li>Look at the <b>stacktrace</b> lines related to this error.</li>"
				+ "<li>Pay special attention to mod or class names in the format <b>$modid$algo</b>, as they usually point to the involved mods.</li>"
				+ "<li>Try updating, removing, or isolating mods that appear to be related to the invalid conversion.</li>"
				+ "</ul>" + "<p>Although a <b>ClassCastException</b> is not always fatal, very often it is.</p>";
	}

	@Override
	public String nombreClassCastExceptionGeneral() {
		return "ClassCastException detected";
	}

	@Override
	public String mensajeValkyrienSkiesTournamentLithiumPoiInjection() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possible incompatibility between Valkyrien Skies Tournament and Lithium/Radium detected.</b>"
				+ "<p>The log contains an <b>InvalidInjectionException</b> where a mixin from "
				+ "<b>Lithium</b> regarding <b>POI</b> appears alongside <b>valkyrienskies-common.mixins.json:feature.poi.MixinPOIManager</b>.</p>"
				+ "<p>This issue usually occurs when using an <b>older version of Lithium</b> or a "
				+ "<b>fork based on an old Lithium</b>, such as <b>Radium Reforged</b>, together with "
				+ "<b>VS Tournament</b>.</p>" + "<p><b>What to try：</b></p>" + "<ul>"
				+ "<li>Update <b>Lithium</b> to a newer, compatible version.</li>"
				+ "<li>If you are on <b>Forge/NeoForge</b> and using <b>Radium Reforged</b> or another old fork, remove it.</li>"
				+ "<li>Instead, try <b>Harium</b>, which is a modern fork of Radium synchronised with recent Lithium improvements.</li>"
				+ "<li>If the problem started after updating mods, check the exact combination between <b>VS Tournament</b> and your AI/POI optimisation mod.</li>"
				+ "</ul>"
				+ "<p>In practice, this fault usually stems from an outdated implementation of <b>Lithium/Radium</b> that does not play well with <b>VS Tournament</b>.</p>";
	}

	@Override
	public String nombreValkyrienSkiesTournamentLithiumPoiInjection() {
		return "VS Tournament incompatibility with Lithium/Radium";
	}

	@Override
	public String mensajeVSTournamentVSConfigClassNoExiste() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "VS Tournament appears to be too old for your version of Valkyrien Skies.</b>"
				+ "<p>The log contains a <b>NoClassDefFoundError</b> for "
				+ "<b>org/valkyrienskies/core/impl/config/VSConfigClass</b> as well as a line from "
				+ "<b>org.valkyrienskies.tournament.TournamentMod.init(...)</b>.</p>"
				+ "<p>This normally means you have an <b>old version of VS Tournament</b> that is trying "
				+ "to use legacy internal classes from <b>Valkyrien Skies</b> that no longer exist.</p>"
				+ "<p><b>What to do：</b></p>" + "<ul>" + "<li>Remove the old <b>VS Tournament</b>.</li>"
				+ "<li>Use <b>VS Tournament Reforged</b> instead.</li>"
				+ "<li>Also check that your <b>Valkyrien Skies</b> version matches the version supported by the addon.</li>"
				+ "</ul>"
				+ "<p>The recommendation to switch to <b>VS Tournament Reforged</b> aligns with the current project status： "
				+ "the original Tournament version remains listed as a legacy mod for 1.18.2, whereas "
				+ "<b>VS Tournament Reforged</b> is published separately and currently announces support for Valkyrien "
				+ "2.4.9+ on Forge 1.20.1.</p>";
	}

	@Override
	public String nombreVSTournamentVSConfigClassNoExiste() {
		return "Outdated VS Tournament incompatible with Valkyrien Skies";
	}

	public String curseForgeClaveApiMundial() {
		return "Global CurseForge API Key";
	}

	public String curseForgeEndpoint() {
		return "CurseForge Endpoint";
	}

	public String tlmodsEndpoint() {
		return "TLMods Endpoint";
	}

	public String minecraftStorageEndpoint() {
		return "MinecraftStorage Endpoint";
	}

	public String autoBackupActivado() {
		return "Auto-backup enabled";
	}

	public String autoBackupFrecuencia() {
		return "Auto-backup frequency";
	}

	public String autoBackupDiasConservar() {
		return "Days to keep auto-backups";
	}

	public String autoBackupTamanoMaximoMB() {
		return "Maximum auto-backup size (MB)";
	}

	public String actualizadorModsTitulo() {
		return "Mod Updater";
	}

	public String actualizadorModsBotonSidebar() {
		return "Updater";
	}

	public String actualizadorModsDescripcion() {
		return "Scans for available updates for mods in the modpack. You can update all or apply individual updates.";
	}

	public String actualizadorModsBotonEscanear() {
		return "Check for Updates";
	}

	public String actualizadorModsBotonActualizarTodo() {
		return "Update All";
	}

	public String actualizadorModsBotonActualizarUno() {
		return "Update";
	}

	public String actualizadorModsEstadoListo() {
		return "Ready";
	}

	public String actualizadorModsEstadoEscaneando() {
		return "Scanning for updates...";
	}

	public String actualizadorModsEstadoActualizando() {
		return "Updating...";
	}

	public String actualizadorModsEstadoSinActualizaciones() {
		return "No updates available.";
	}

	public String actualizadorModsEstadoEncontradas(int n) {
		return "Updates found: " + n;
	}

	public String actualizadorModsEstadoActualizadas(int n) {
		return "Updates applied: " + n;
	}

	public String actualizadorModsEstadoError() {
		return "Error updating.";
	}

	public String actualizadorModsSinSeleccion() {
		return "No updates selected.";
	}

	public String actualizadorModsColumnaMod() {
		return "Mod";
	}

	public String actualizadorModsColumnaActual() {
		return "Current";
	}

	public String actualizadorModsColumnaNueva() {
		return "New";
	}

	public String actualizadorModsColumnaFuente() {
		return "Source";
	}

	public String actualizadorModsColumnaLoader() {
		return "Loader";
	}

	public String actualizadorModsColumnaRuta() {
		return "Path";
	}

	public String actualizadorModsColumnaAccion() {
		return "Action";
	}

	public String actualizadorModsColorFondo() {
		return "Updater: background";
	}

	public String actualizadorModsColorPanel() {
		return "Updater: panel";
	}

	public String actualizadorModsColorTexto() {
		return "Updater: text";
	}

	public String actualizadorModsColorTextoSuave() {
		return "Updater: muted text";
	}

	public String actualizadorModsColorBoton() {
		return "Updater: button";
	}

	public String actualizadorModsColorBotonTexto() {
		return "Updater: button text";
	}

	public String actualizadorModsColorTabla() {
		return "Updater: table";
	}

	public String actualizadorModsColorSeleccion() {
		return "Updater: selection";
	}

	public String importadorYumeiriTeExtraniamos() {
		return "We miss you, Yumeiri Reyu.";
	}

	public String importadorColorFondo() {
		return "Importer: background";
	}

	public String importadorColorPanel() {
		return "Importer: panel";
	}

	public String importadorColorTexto() {
		return "Importer: text";
	}

	public String importadorColorTextoSuave() {
		return "Importer: muted text";
	}

	public String importadorColorBoton() {
		return "Importer: button";
	}

	public String importadorColorBotonTexto() {
		return "Importer: button text";
	}

	public String importadorColorBorde() {
		return "Importer: border";
	}

	public String importadorConflictoTitulo() {
		return "Import conflict";
	}

	public String importadorConflictoMensaje() {
		return "A file already exists at the destination.";
	}

	public String importadorRuta() {
		return "Path";
	}

	public String importadorArchivoExistente() {
		return "Existing file";
	}

	public String importadorArchivoNuevo() {
		return "Imported file";
	}

	public String importadorTamano() {
		return "Size";
	}

	public String importadorFecha() {
		return "Last modified";
	}

	public String importadorInfoMod() {
		return "Mod information";
	}

	public String importadorModImportadoMasNuevo() {
		return "The imported mod appears to be newer.";
	}

	public String importadorModImportadoMasViejo() {
		return "The imported mod appears to be older.";
	}

	public String importadorBotonReemplazar() {
		return "Replace";
	}

	public String importadorBotonSaltar() {
		return "Skip";
	}

	public String importadorBotonRenombrar() {
		return "Rename new";
	}

	public String importadorModpackTitulo() {
		return "Import Modpack";
	}

	public String importadorModpackBotonSidebar() {
		return "Import";
	}

	public String importadorModpackDescripcion() {
		return "Import a modpack into the current instance. You can drag and drop a .zip, .mrpack, or other supported file, or select it manually.";
	}

	public String importadorModpackFormato() {
		return "Format";
	}

	public String importadorModpackArrastraArchivo() {
		return "Drag your modpack here or select a file";
	}

	public String importadorModpackBotonSeleccionar() {
		return "Select File";
	}

	public String importadorModpackBotonImportar() {
		return "Import";
	}

	public String importadorModpackSeleccionarArchivo() {
		return "Select Modpack";
	}

	public String importadorModpackEstadoListo() {
		return "Ready";
	}

	public String importadorModpackEstadoImportando() {
		return "Importing...";
	}

	public String importadorModpackEstadoError() {
		return "Error importing.";
	}

	public String importadorModpackSinArchivo() {
		return "Please select a modpack file first.";
	}

	public String importadorModpackFormatoNoSoportado() {
		return "This format does not support import.";
	}

	public String importadorModpackResultado(int copiados, int reemplazados, int saltados, int renombrados,
			int errores) {
		return "Import finished.\nCopied: " + copiados + "\nReplaced: " + reemplazados + "\nSkipped: " + saltados
				+ "\nRenamed: " + renombrados + "\nErrors: " + errores;
	}

	public String importadorModpackColorFondo() {
		return "Modpack Importer: background";
	}

	public String importadorModpackColorPanel() {
		return "Modpack Importer: panel";
	}

	public String importadorModpackColorTexto() {
		return "Modpack Importer: text";
	}

	public String importadorModpackColorTextoSuave() {
		return "Modpack Importer: muted text";
	}

	public String importadorModpackColorBoton() {
		return "Modpack Importer: button";
	}

	public String importadorModpackColorBotonTexto() {
		return "Modpack Importer: button text";
	}

	public String importadorModpackColorDrop() {
		return "Modpack Importer: drop zone";
	}

	public String importadorModpackColorBorde() {
		return "Modpack Importer: border";
	}

	public String jgitTituloIzzy() {
		return "Izzy's Git Centre";
	}

	public String jgitRetratoIzzy() {
		return "Izzy";
	}

	public String jgitNoHayRetratoIzzy() {
		return "No portrait of Izzy";
	}

	public String jgitSeccionInstalacion() {
		return "JGit Installation";
	}

	public String jgitAbrirCarpetaInstalacion() {
		return "Open installation folder";
	}

	public String jgitAbrirPaginaDescarga() {
		return "Open JGit page";
	}

	public String jgitSeccionRepositorio() {
		return "Local Repository";
	}

	public String jgitCrearRepositorioLocal() {
		return "Create Git repository here";
	}

	public String jgitCommitManual() {
		return "Manual Commit";
	}

	public String jgitSeccionRemote() {
		return "Remote";
	}

	public String jgitForgeManual() {
		return "Manual";
	}

	public String jgitForgePersonalizado() {
		return "Custom Forge";
	}

	public String jgitEstablecerRemoteManual() {
		return "Set manual remote";
	}

	public String jgitCrearRemoteConAPI() {
		return "Create remote with API";
	}

	public String jgitPushManual() {
		return "Manual Push";
	}

	public String jgitSeccionAutomaticos() {
		return "Automation";
	}

	public String jgitAutoCommitDespuesBackup() {
		return "Auto-commit after backup";
	}

	public String jgitAutoPushDespuesCommit() {
		return "Auto-push after commit";
	}

	public String jgitSeccionHerramientas() {
		return "Tools";
	}

	public String jgitAbrirGuiSwing() {
		return "Open JGit Swing viewer";
	}

	public String jgitEstado() {
		return "Status";
	}

	public String jgitClasspath() {
		return "JGit in classpath";
	}

	public String jgitTodosLosArtefactos() {
		return "All JGit artifacts";
	}

	public String jgitRepositorio() {
		return "Repository";
	}

	public String jgitRemote() {
		return "Remote";
	}

	public String jgitCarpetaActual() {
		return "Current folder";
	}

	public String jgitNoSePudoCrearRepo() {
		return "Could not create repository.";
	}

	public String jgitEscribaRemote() {
		return "Enter remote URL:";
	}

	public String jgitNoSePudoGuardarRemote() {
		return "Could not save remote.";
	}

	public String jgitApiForgeAunNoImplementada() {
		return "Forge API is not yet implemented.";
	}

	public String jgitNoHayCambiosOError() {
		return "No changes to commit or an error occurred.";
	}

	public String jgitNoSePudoPush() {
		return "Could not push.";
	}

	public String jgitTituloVentanaSwing() {
		return "Git Viewer";
	}

	public String jgitNoHayRepositorio() {
		return "No Git repository in this folder.";
	}

	public String jgitArchivosModificados() {
		return "Modified files";
	}

	public String jgitArchivosNuevos() {
		return "New files";
	}

	public String jgitUltimosCommits() {
		return "Latest commits";
	}

	public String jgitError() {
		return "JGit Error";
	}

	public String si() {
		return "Yes";
	}

	public String no() {
		return "No";
	}

	public String jgitDescargarDependenciasFaltantes() {
		return "Download missing dependencies";
	}

	public String jgitNoFaltanDependencias() {
		return "No missing JGit dependencies.";
	}

	public String jgitConfirmarDescargaDependencias(int cantidad) {
		return "Missing " + cantidad + " JGit dependencies. Do you want to download them from Maven Central?";
	}

	public String jgitDependenciasDescargadas(int cantidad) {
		return "Dependencies downloaded: " + cantidad;
	}

	public String jgitErroresDescarga() {
		return "Download errors";
	}

	public String jgitReiniciarParaCargarClasspath() {
		return "Restart " + Statics.nombre_cd.obtener() + " so that the new JARs are added to the classpath.";
	}

	public String jgitArtefactosFaltantes() {
		return "Missing artifacts";
	}

	public String jgitArtefactosFaltantesClasspath() {
		return "Missing artifacts in classpath";
	}

	public String jgitArtefactosFaltantesCarpeta() {
		return "Missing artifacts in installation folder";
	}

	public String jgitDependenciasEnCarpeta() {
		return "Dependencies installed in folder";
	}

	public String jgitForgeNoSeleccionada() {
		return "No forge selected.";
	}

	public String jgitForgeNoRegistrada(String id) {
		return "Forge not registered: " + id;
	}

	public String jgitEscribaUrlForge() {
		return "Forge URL:";
	}

	public String jgitEscribaNombreRepositorio() {
		return "Repository name:";
	}

	public String jgitEscribaDescripcionRepositorio() {
		return "Repository description:";
	}

	public String jgitEscribaNamespaceOpcional() {
		return "Optional namespace:";
	}

	public String jgitEscribaTokenForge() {
		return "Forge API token:";
	}

	public String jgitErrorCrearRemote() {
		return "Error creating remote";
	}

	@Override
	public String mensajeControlifyRemoveReloadingScreen() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Incompatibility detected between Controlify and Remove Reloading Screen.</b>"
				+ "<p>The log contains the lines <b>Attempted to fetch default config before DefaultConfigManager was ready!</b> "
				+ "and <b>$rrls$init</b>, which usually indicates a conflict between <b>Controlify</b> and "
				+ "<b>Remove Reloading Screen</b>.</p>"
				+ "<p><b>Likely cause:</b> Remove Reloading Screen modifies parts of the loading screen or the loading process, "
				+ "while Controlify attempts to initialise its configuration before the system is fully ready.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>" + "<li>Remove <b>Remove Reloading Screen</b>.</li>"
				+ "<li>Or update <b>Controlify</b> and <b>Remove Reloading Screen</b> if newer versions are available.</li>"
				+ "<li>If the problem persists, keep <b>Controlify</b> and remove any mod that alters the loading screen.</li>"
				+ "</ul>" + "<p>Mods that modify the loading screen often cause incompatibilities with other mods, "
				+ "and usually offer little practical benefit compared to the problems they can cause.</p>";
	}

	@Override
	public String nombreControlifyRemoveReloadingScreen() {
		return "Incompatibility: Controlify vs Remove Reloading Screen";
	}

	@Override
	public String mensajeBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possible issue with Biomes O' Plenty and custom liquids.</b>"
				+ "<p>The log contains the error <b>class org.joml.Vector4f cannot be cast to class "
				+ "net.minecraft.client.renderer.fog.FogData</b> along with a reference to <b>Biomes O' Plenty</b>.</p>"
				+ "<p>This is possibly related to <b>Biomes O' Plenty</b>, especially regarding biomes, fog "
				+ "or custom liquids. However, it is not entirely certain that Biomes O' Plenty is the sole cause.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Try editing player data to move them to another location in the world.</li>"
				+ "<li>Try loading the world without <b>Biomes O' Plenty</b>.</li>"
				+ "<li>If the world loads after moving the player, the problem likely occurs in a specific area, "
				+ "specific biome, or nearby custom liquid.</li>"
				+ "<li>You can also try updating <b>Biomes O' Plenty</b> and mods related to rendering, fog, "
				+ "shaders, or dimensions.</li>" + "</ul>"
				+ "<p>If removing Biomes O' Plenty allows the game to start, check if the player was inside or near a biome "
				+ "or fluid added by that mod.</p>";
	}

	@Override
	public String nombreBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "Possible issue: Biomes O' Plenty and FogData";
	}

	@Override
	public String mensajeKotlinReflectionInternalErrorVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Kotlin internal reflection error detected.</b>"
				+ "<p>The log contains <b>kotlin.reflect.jvm.internal.KotlinReflectionInternalError</b> with a message similar to "
				+ "<b>Property 'none' not resolved</b>.</p>"
				+ "<p>This type of error is common with certain versions of <b>Fabric Language Kotlin</b> / <b>Kotlin</b>. "
				+ "In this case, a class from <b>Inventory Profiles Next</b> appears, but the same issue can also occur "
				+ "with other mods that use Kotlin.</p>" + "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Update <b>Fabric Language Kotlin</b> to version <b>2.3.40</b>, if available for your Minecraft version.</li>"
				+ "<li>If updating does not work, try downgrading <b>Fabric Language Kotlin</b> to version <b>2.3.10</b>.</li>"
				+ "<li>Also update <b>Inventory Profiles Next</b> if the log mentions classes from that mod.</li>"
				+ "<li>If the error appears with another mod, check if that mod depends on Kotlin and try changing the version of "
				+ "<b>Fabric Language Kotlin</b>.</li>" + "</ul>" + "<p>Related technical reference: "
				+ "<a href='https://github.com/FabricMC/fabric-language-kotlin/issues/183'>Fabric Language Kotlin issue #183</a>.</p>";
	}

	@Override
	public String nombreKotlinReflectionInternalErrorVersion() {
		return "Kotlin error: internal reflection";
	}

	public String tituloEscanerMCreator() {
		return "MCreator Scanner";
	}

	public String escanerMCreatorEscaneandoMods() {
		return "Scanning mods...";
	}

	public String escanerMCreatorPorFavorEspera() {
		return "Please wait.";
	}

	public String escanerMCreatorResultadosAnalisis() {
		return "MCreator Analysis Results:";
	}

	public String escanerMCreatorNoSeEncontraronMods() {
		return "No MCreator mods found.";
	}

	public String escanerMCreatorEscaneoCompletado() {
		return "Scan completed.";
	}

	public String escanerMCreatorErrorDuranteEscaneo() {
		return "Error during scan:";
	}

	public String escanerMCreatorCargando() {
		return "Loading...";
	}

	public String escanerMCreatorCompletado() {
		return "Completed";
	}

	public String escanerMCreatorError() {
		return "Error";
	}

	// English (UK)
	@Override
	public String textoNormal() {
		return "Normal text";
	}

	@Override
	public String noSeEncontroConsolaParaArchivo() {
		return "Console not found for file: ";
	}

	@Override
	public String lineaSeleccionadaEnLectador() {
		return "selected line in reader: ";
	}

	// English (UK)
	@Override
	public String mensajeMotionBlurBufferCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possible issue with Motion Blur.</b>"
				+ "<p>The log contains a reference to <b>net.natural.motionblur.shader.FrameBlendingManager.writeBlendParamsUBO</b> "
				+ "and also the error <b>java.lang.IllegalStateException: Buffer already closed</b>.</p>"
				+ "<p>These lines may appear separately in the log, but together they usually indicate that the issue is related "
				+ "to the <b>Motion Blur</b> mod or its handling of graphical shaders/buffers.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Try starting the game without <b>Motion Blur</b>.</li>"
				+ "<li>If the game starts correctly without that mod, keep it uninstalled or look for a newer version.</li>"
				+ "<li>You can also try without shaders or other rendering mods if the problem continues.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreMotionBlurBufferCerrado() {
		return "Possible issue: Motion Blur";
	}

	// English (UK)
	@Override
	public String mensajeGeneratorAcceleratorOwoVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possible conflict with Generator Accelerator.</b>"
				+ "<p>The log contains a discrepancy between <b>Found</b> and <b>Available</b> signatures, along with classes from "
				+ "<b>Generator Accelerator</b>, for example <b>dev/sixik/generator_accelerator/common/features/FastTarget</b>.</p>"
				+ "<p>This error is likely caused by <b>Generator Accelerator</b>. It may also be related "
				+ "to an incompatibility between that mod and certain versions of <b>owo-lib</b>.</p>"
				+ "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Try starting the game without <b>Generator Accelerator</b>.</li>"
				+ "<li>If the game starts correctly, keep that mod uninstalled or look for a different version.</li>"
				+ "<li>Try updating or changing the version of <b>owo-lib</b>, especially if other mods also depend on owo.</li>"
				+ "<li>Verify that <b>Generator Accelerator</b>, <b>owo-lib</b>, the loader, and the Minecraft version are compatible with each other.</li>"
				+ "</ul>"
				+ "<p>The most likely cause is that Generator Accelerator is attempting to apply a modification with a signature "
				+ "that does not match the current version of a class or dependency.</p>";
	}

	@Override
	public String nombreGeneratorAcceleratorOwoVersion() {
		return "Possible conflict: Generator Accelerator and owo-lib";
	}

	// English (UK)
	@Override
	public String mensajeFabricRenderingApiFaltaIndium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Missing a renderer compatible with Fabric Rendering API.</b>"
				+ "<p>The log contains an error where <b>RendererAccess.getRenderer()</b> returns <b>null</b>, "
				+ "causing a failure when attempting to use <b>Renderer.materialFinder()</b>.</p>"
				+ "<p>This issue usually occurs when <b>Fabric Rendering API</b> is not available correctly. "
				+ "A common cause is using <b>Sodium</b>, especially older versions that replace or disable parts "
				+ "of the rendering system expected by other mods.</p>" + "<p><b>Recommended solution:</b></p>" + "<ul>"
				+ "<li>Install the mod <b>Indium</b>.</li>"
				+ "<li>Ensure that <b>Indium</b> is compatible with your version of <b>Sodium</b>, Fabric Loader, and Minecraft.</li>"
				+ "<li>If you already have Indium installed, update <b>Sodium</b>, <b>Indium</b>, and <b>Fabric API</b>.</li>"
				+ "<li>If the problem continues, try temporarily without Sodium to confirm that the fault is related to the renderer.</li>"
				+ "</ul>"
				+ "<p>Indium normally restores compatibility with Fabric Rendering API for mods that depend on that system "
				+ "while Sodium is installed.</p>";
	}

	@Override
	public String nombreFabricRenderingApiFaltaIndium() {
		return "Missing Indium / Fabric Rendering API";
	}

	// English (UK)
	@Override
	public String mensajeEntradaDuplicadaIdModerno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Duplicate entry detected in a Minecraft registry.</b>"
				+ "<p>The log contains an error similar to <b>Duplicate entry on id</b>, for example "
				+ "<b>current=maroon, previous=mint</b>.</p>"
				+ "<p>In modern versions of Minecraft, this type of error usually occurs when two mods attempt to register "
				+ "distinct entries using the same internal ID.</p>" + "<p><b>Recommended options:</b></p>" + "<ul>"
				+ "<li>Remove one of the mods that is registering the duplicate entry.</li>"
				+ "<li>If you recognise the names mentioned in the error, check which mod adds those entries and try without that mod.</li>"
				+ "<li>If you do not recognise the names, use the <b>grepr</b> utility in the sidebar.</li>"
				+ "<li>In <b>grepr</b>, enable searching within compressed files <b>.jar</b>, <b>.zip</b>, and <b>.fpm</b>.</li>"
				+ "<li>Also enable searching in <b>binary files</b>, as some names or IDs may be inside compiled classes.</li>"
				+ "</ul>"
				+ "<li>Search for the values mentioned in the error, such as <b>maroon</b> or <b>mint</b>, to find which mod contains them.</li>";
	}

	@Override
	public String nombreEntradaDuplicadaIdModerno() {
		return "Duplicate entry in mod ID";
	}

	// English (UK)
	@Override
	public String nombreOpenGLMemoriaInsuficiente() {
		return "OpenGL – insufficient video memory";
	}

	@Override
	public String mensajeOpenGLMemoriaInsuficiente() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft generated an OpenGL error due to lack of graphics memory.</b>" + "<p>The game threw:</p>"
				+ "<code>GL_OUT_OF_MEMORY</code>"
				+ "<p>This usually means that the graphics card or system was unable to allocate enough memory for textures, shaders, models, buffers, or visual effects.</p>"
				+ "<p><b>Common causes:</b></p>" + "<ul>" + "<li>Shaders that are too heavy.</li>"
				+ "<li>High-resolution resource packs.</li>" + "<li>Too many visual or rendering mods.</li>"
				+ "<li>Render distance set too high.</li>" + "<li>Low available VRAM.</li>"
				+ "<li>Outdated or unstable video drivers.</li>" + "</ul>" + "<p><b>Recommended solution:</b></p>"
				+ "<ul>" + "<li>Temporarily disable shaders.</li>" + "<li>Use lower-resolution resource packs.</li>"
				+ "<li>Lower render and simulation distance.</li>"
				+ "<li>Reduce graphics quality, shadows, particles, and mipmaps.</li>"
				+ "<li>Update your graphics card drivers.</li>"
				+ "<li>Close other programs using the GPU or large amounts of memory.</li>" + "</ul>"
				+ "<p>If the error started after installing a shader, texture pack, or visual mod, that is likely the cause.</p>";
	}

	// English (UK)
	@Override
	public String nombreErrorVerificacionBytecode() {
		return "VerifyError – invalid bytecode or mixin";
	}

	@Override
	public String mensajeErrorVerificacionBytecode(String ubicacion, String razon, String claseSospechosa) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft encountered a bytecode verification error.</b>"
				+ "<p>This issue usually occurs when a bytecode manipulation, transformer, or mixin fails.</p>"
				+ "<p>The game threw:</p>" + "<code>java.lang.VerifyError</code>"
				+ (ubicacion.length() > 0 ? "<p><b>Location:</b></p><code>" + ubicacion + "</code>" : "")
				+ (razon.length() > 0 ? "<p><b>Reason:</b></p><code>" + razon + "</code>" : "")
				+ "<p><b>What to look for:</b></p>" + "<ul>" + "<li>Check the location of the error.</li>"
				+ "<li>Look for the type mentioned in <code>Reason</code>.</li>"
				+ "<li>Review the stack trace for suspicious mod classes.</li>"
				+ "<li>Search for mod class names around the error to get ideas.</li>" + "</ul>"
				+ "<p><b>Recommended use of Grepr:</b></p>" + "<ul>" + "<li>Open <b>Grepr</b> in the sidebar.</li>"
				+ "<li>Enable the option to search within <code>.jar</code>, <code>.zip</code>, or <code>.fpm</code> files.</li>"
				+ "<li>Search for the base name of the class, not necessarily the full package.</li>" + "</ul>"
				+ "<p>Example: if <code>paquete.Clase</code> appears, search only for:</p>" + "<code>"
				+ (claseSospechosa.length() > 0 ? claseSospechosa : "Clase") + "</code>"
				+ "<p>This can help find which mod contains or modifies that class.</p>"
				+ "<p>Common solutions: update the affected mod, remove incompatible mods, check addons of the main mod, or try without mods that use mixins/transformers on the same class.</p>";
	}

	// English (UK)
	@Override
	public String errorMetodoFinalSobrescrito(String claseQueSobrescribe, String metodoFinal) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Compatibility error: a mod attempts to override a final method.</b>"
				+ "<p>The log contains an <b>IncompatibleClassChangeError</b> with the text "
				+ "<b>overrides final method</b>.</p>" + "<p>Affected class: <code>" + claseQueSobrescribe
				+ "</code></p>" + "<p>Affected final method: <code>" + metodoFinal + "</code></p>"
				+ "<p>This error usually occurs when a mod was compiled for a different version of Minecraft, "
				+ "Forge, NeoForge, Fabric, Quilt, or a base library.</p>" + "<p><b>What to try:</b></p>" + "<ul>"
				+ "<li>Update the mod containing the specified class.</li>"
				+ "<li>If the problem started after updating Minecraft or the loader, try a compatible version of the mod.</li>"
				+ "<li>If the class belongs to <b>Immersive Portals</b>, check that <b>Immersive Portals</b> exactly matches your Minecraft and loader version.</li>"
				+ "<li>Avoid mixing mods made for different versions of the loader or Minecraft.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorMetodoFinalSobrescrito() {
		return "A mod attempts to override a final method";
	}

	// English (UK)
	@Override
	public String errorCrashProvocadoPorComando(String comandoDetectado) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft was closed by a crash command.</b>" + "<p>The log indicates that the command <code>"
				+ comandoDetectado + "</code> was executed.</p>"
				+ "<p>This usually means that the game did not close due to a normal mod error, but because someone "
				+ "used a command designed to trigger a crash manually.</p>" + "<p><b>What to check:</b></p>" + "<ul>"
				+ "<li>Check who executed the command in the console or within the game.</li>"
				+ "<li>If it was a test, you can ignore this crash.</li>"
				+ "<li>If it occurred unintentionally, check command blocks, scripts, datapacks, administration mods, or operator permissions.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreCrashProvocadoPorComando() {
		return "Crash caused by command";
	}

	// English (UK)
	public String impactoAlto() {
		return "High";
	}

	public String impactoMedio() {
		return "Medium";
	}

	public String impactoBajo() {
		return "Low";
	}

	public String impactoBajoMedio() {
		return "Low/Medium";
	}

	public String riesgoAlto() {
		return "High";
	}

	public String riesgoMedio() {
		return "Medium";
	}

	public String riesgoBajo() {
		return "Low";
	}

	public String riesgoMedioAlto() {
		return "Medium/High";
	}

	public String tituloCrearConfigBBE() {
		return "Create Better Block Entities configuration";
	}

	public String descripcionCrearConfigBBE() {
		return "The BBEConfig.json file does not exist.";
	}

	public String sugerenciaCrearConfigBBE() {
		return "Create BBEConfig.json with optimisations for chests, shulkers, signs, beds, bells, and banners.";
	}

	public String tituloActivarOptimizacionMaestraBBE() {
		return "Enable BBE master optimisation";
	}

	public String descripcionActivarOptimizacionMaestraBBE() {
		return "Better Block Entities does not appear to have the main optimisation enabled.";
	}

	public String sugerenciaActivarOptimizacionMaestraBBE() {
		return "Add {\"option\":\"optimize.master\",\"value\":true}";
	}

	public String tituloActivarCullingTextoCartelesBBE() {
		return "Enable sign text culling";
	}

	public String descripcionActivarCullingTextoCartelesBBE() {
		return "Reduces rendering of sign text at a distance.";
	}

	public String sugerenciaActivarCullingTextoCartelesBBE() {
		return "Add {\"option\":\"misc.sign_text_culling\",\"value\":true}";
	}

	public String tituloAumentarSleepDelayEntityCulling() {
		return "Increase EntityCulling sleepDelay";
	}

	public String descripcionAumentarSleepDelayEntityCulling() {
		return "EntityCulling will check entities less frequently.";
	}

	public String sugerenciaAumentarSleepDelayEntityCulling() {
		return "\"sleepDelay\": 153";
	}

	public String tituloSubirLimiteHitboxEntityCulling() {
		return "Raise hitbox limit";
	}

	public String descripcionSubirLimiteHitboxEntityCulling() {
		return "Allows more aggressive culling behaviour before falling back to slower paths.";
	}

	public String sugerenciaSubirLimiteHitboxEntityCulling() {
		return "\"hitboxLimit\": 90";
	}

	public String tituloDesactivarDatosF3EntityCulling() {
		return "Disable EntityCulling F3 data";
	}

	public String descripcionDesactivarDatosF3EntityCulling() {
		return "Removes extra debugging information from the mod.";
	}

	public String sugerenciaDesactivarDatosF3EntityCulling() {
		return "\"disableF3\": true";
	}

	public String tituloActivarBufferingSignsImmediatelyFast() {
		return "Enable experimental sign buffering";
	}

	public String descripcionActivarBufferingSignsImmediatelyFast() {
		return "Can improve performance when there are many signs.";
	}

	public String sugerenciaActivarBufferingSignsImmediatelyFast() {
		return "\"experimental_sign_text_buffering\": true";
	}

	public String tituloReducirConflictosResourcePacksImmediatelyFast() {
		return "Reduce resource pack conflict handling";
	}

	public String descripcionReducirConflictosResourcePacksImmediatelyFast() {
		return "Can remove extra work, but may also cause visual issues with resource packs.";
	}

	public String sugerenciaReducirConflictosResourcePacksImmediatelyFast() {
		return "\"experimental_disable_resource_pack_conflict_handling\": true";
	}

	public String tituloOcultarBotonNCR() {
		return "Hide No Chat Reports button";
	}

	public String descripcionOcultarBotonNCR() {
		return "Interface change; does not greatly improve FPS, but cleans up the screen.";
	}

	public String sugerenciaOcultarBotonNCR() {
		return "\"showNCRButton\": false";
	}

	public String tituloActivarMixinsExperimentalesLithium() {
		return "Enable Lithium experimental mixins";
	}

	public String descripcionActivarMixinsExperimentalesLithium() {
		return "Enables additional experimental optimisations.";
	}

	public String sugerenciaActivarMixinsExperimentalesLithium() {
		return "mixin.experimental=true";
	}

	public String tituloUsarDetectorThreadingPequenoFerriteCore() {
		return "Use small threading detector";
	}

	public String descripcionUsarDetectorThreadingPequenoFerriteCore() {
		return "Reduces memory, but can be riskier.";
	}

	public String sugerenciaUsarDetectorThreadingPequenoFerriteCore() {
		return "useSmallThreadingDetector=true";
	}

	public String tituloModernFixRecursosDinamicos() {
		return "Enable ModernFix dynamic resources";
	}

	public String descripcionModernFixRecursosDinamicos() {
		return "Can reduce memory usage and workload by loading resources more efficiently.";
	}

	public String tituloModernFixRenderizadoresDinamicosEntidades() {
		return "Enable dynamic entity renderers";
	}

	public String descripcionModernFixRenderizadoresDinamicosEntidades() {
		return "Can improve performance by handling entity renderers more efficiently.";
	}

	public String tituloModernFixRenderizadoItemsRapido() {
		return "Enable fast item rendering";
	}

	public String descripcionModernFixRenderizadoItemsRapido() {
		return "Can improve performance when rendering items.";
	}

	public String tituloModernFixWorldgenAllocation() {
		return "Reduce worldgen allocations";
	}

	public String descripcionModernFixWorldgenAllocation() {
		return "Can reduce memory garbage during world generation.";
	}

	public String tituloModernFixDeduplicacionIngredientes() {
		return "Enable ingredient deduplication";
	}

	public String descripcionModernFixDeduplicacionIngredientes() {
		return "Reduces duplicate objects related to recipes and ingredients.";
	}

	public String tituloSodiumRenderCielo() {
		return "Enable sky optimisation/render in Sodium";
	}

	public String descripcionSodiumRenderCielo() {
		return "Can adjust the rendering behaviour of the sky.";
	}

	public String tituloActivarLightmapCaching() {
		return "Enable lightmap caching";
	}

	public String descripcionActivarLightmapCaching() {
		return "Avoids recalculating lighting when it is not needed.";
	}

	public String sugerenciaActivarLightmapCaching() {
		return "enable_lightmap_caching: true";
	}

	public String tituloOcultarTextoF3BadOptimizations() {
		return "Hide BadOptimizations F3 text";
	}

	public String descripcionOcultarTextoF3BadOptimizations() {
		return "Reduces debug noise on the F3 screen.";
	}

	public String sugerenciaOcultarTextoF3BadOptimizations() {
		return "show_f3_text: false";
	}

	public String tituloDesactivarLogConfigBadOptimizations() {
		return "Disable configuration logging";
	}

	public String descripcionDesactivarLogConfigBadOptimizations() {
		return "Prevents printing the entire configuration on startup.";
	}

	public String sugerenciaDesactivarLogConfigBadOptimizations() {
		return "log_config: false";
	}

	public String tituloActivarSerializadorGCFreeC2ME() {
		return "Enable C2ME GC-free serialiser";
	}

	public String descripcionActivarSerializadorGCFreeC2ME() {
		return "Reduces memory allocations when loading or saving chunks.";
	}

	public String sugerenciaActivarSerializadorGCFreeC2ME() {
		return "[ioSystem] gcFreeChunkSerializer = true";
	}

	public String tituloDesactivarSyncPlayerTicketsC2ME() {
		return "Disable syncPlayerTickets";
	}

	public String descripcionDesactivarSyncPlayerTicketsC2ME() {
		return "Can improve chunk performance, but may affect technical contraptions.";
	}

	public String sugerenciaDesactivarSyncPlayerTicketsC2ME() {
		return "[chunkSystem] syncPlayerTickets = false";
	}

	public String tituloUsarCullingHojasDepthMoreCulling() {
		return "Use DEPTH leaf culling";
	}

	public String descripcionUsarCullingHojasDepthMoreCulling() {
		return "Uses a more aggressive leaf culling mode than the normal mode.";
	}

	public String sugerenciaUsarCullingHojasDepthMoreCulling() {
		return "leavesCullingMode = \"DEPTH\"";
	}

	public String tituloActivarEndGatewayCullingMoreCulling() {
		return "Enable End Gateway culling";
	}

	public String descripcionActivarEndGatewayCullingMoreCulling() {
		return "Prevents unnecessary rendering of End Gateways.";
	}

	public String sugerenciaActivarEndGatewayCullingMoreCulling() {
		return "endGatewayCulling = true";
	}

	public String tituloActivarActivationRangeServerCore() {
		return "Enable activation range";
	}

	public String descripcionActivarActivationRangeServerCore() {
		return "Reduces ticks of entities far from the player.";
	}

	public String sugerenciaActivarActivationRangeServerCore() {
		return "activation-range: enabled: true";
	}

	public String tituloActivarRangoVerticalServerCore() {
		return "Enable vertical range";
	}

	public String descripcionActivarRangoVerticalServerCore() {
		return "Reduces ticks of entities that are very high or low relative to the player.";
	}

	public String sugerenciaActivarRangoVerticalServerCore() {
		return "use-vertical-range: true";
	}

	// English (UK)
	public String impactoNegativoAlto() {
		return "High negative impact";
	}

	public String advertenciaModsCulling() {
		return "Culling mods can cause incompatibilities with certain mods, crashes, errors where the game stops ticking correctly, and can also break automatic farms or factories.";
	}

	public String tituloModBadOptimizations() {
		return "Add BadOptimizations";
	}

	public String descripcionModBadOptimizations() {
		return "Adds client micro-optimisations such as lightmap caching, sky caching, and reduction of unnecessary calls.";
	}

	public String tituloModBBE() {
		return "Add Better Block Entities";
	}

	public String descripcionModBBE() {
		return "Optimises the rendering of block entities such as chests, shulkers, beds, bells, banners, and signs.";
	}

	public String tituloModC2ME() {
		return "Add Concurrent Chunk Management Engine";
	}

	public String descripcionModC2ME() {
		return "Improves chunk loading, generation, and management using concurrent processing. Can be very powerful, but may also cause incompatibilities in large modpacks.";
	}

	public String tituloModEntityCulling() {
		return "Add EntityCulling";
	}

	public String descripcionModEntityCulling() {
		return "Prevents rendering of entities that are not visible. " + advertenciaModsCulling();
	}

	public String tituloModFerriteCore() {
		return "Add FerriteCore";
	}

	public String descripcionModFerriteCore() {
		return "Reduces memory usage through deduplication and more efficient internal structures.";
	}

	public String tituloModImmediatelyFast() {
		return "Add ImmediatelyFast";
	}

	public String descripcionModImmediatelyFast() {
		return "Optimises various parts of immediate rendering, text, buffers, maps, and the interface.";
	}

	public String tituloModLithium() {
		return "Add Lithium";
	}

	public String descripcionModLithium() {
		return "Optimises game logic, entities, blocks, physics, and other systems without changing vanilla behaviour too much.";
	}

	public String tituloModModernFix() {
		return "Add ModernFix";
	}

	public String descripcionModModernFix() {
		return "Adds numerous memory, loading, resource, and general performance optimisations. Its atlas-related tools may conflict with mods that make the atlas smaller.";
	}

	public String tituloModMoreCulling() {
		return "Add More Culling";
	}

	public String descripcionModMoreCulling() {
		return "Adds culling for blocks, leaves, item frames, paintings, rain, beacons, and other elements. "
				+ advertenciaModsCulling();
	}

	public String tituloModScalableLux() {
		return "Add ScalableLux";
	}

	public String descripcionModScalableLux() {
		return "Optimises lighting-related calculations and can improve performance in worlds with many light changes.";
	}

	public String tituloModServerCore() {
		return "Add ServerCore";
	}

	public String descripcionModServerCore() {
		return "Adds server-side optimisations, activation range, mobcap controls, tick reduction, and loading improvements.";
	}

	public String tituloModSodium() {
		return "Add Sodium";
	}

	public String descripcionModSodium() {
		return "Primary rendering optimisation mod. Usually one of the most significant improvements for FPS.";
	}

	public String tituloModVMP() {
		return "Add Very Many Players";
	}

	public String descripcionModVMP() {
		return "Optimises server systems to handle many players. The expected mod ID is vmp.";
	}

	public String tituloModMCMT() {
		return "Add MCMT";
	}

	public String descripcionModMCMT() {
		return "Attempts to multi-thread parts of the Minecraft server. Can improve performance in some cases, but carries a high risk of incompatibilities, ticking errors, and unusual behaviour.";
	}

	public String tituloLiabilityUranium() {
		return "Remove Uranium";
	}

	public String descripcionLiabilityUranium() {
		return "Uranium is a mod designed to intentionally lag the game. It should not be installed if you want good performance.";
	}

	// English (UK)
	public String tituloAmbientalSinXmx() {
		return "Set Java maximum memory";
	}

	public String descripcionAmbientalSinXmx(int mods, String minimo, String maximoSeguro) {
		return "-Xmx was not detected in the provided arguments. For " + mods + " mods, the suggested minimum is "
				+ minimo + ", without exceeding approximately " + maximoSeguro + ".";
	}

	public String sugerenciaAmbientalSinXmx(String minimo) {
		return "Add -Xmx" + minimo.replace(" ", "");
	}

	public String tituloAmbientalDemasiadaMemoria() {
		return "Reduce allocated memory";
	}

	public String descripcionAmbientalDemasiadaMemoria(String xmx, String total, String maximoSeguro) {
		return "The instance has allocated " + xmx + " out of " + total
				+ ". It is not recommended to allocate more than 80% of the available RAM.";
	}

	public String sugerenciaAmbientalDemasiadaMemoria(String maximoSeguro) {
		return "Reduce -Xmx to " + maximoSeguro + " or less.";
	}

	public String tituloAmbientalMemoriaInsuficiente() {
		return "Increase allocated memory";
	}

	public String descripcionAmbientalMemoriaInsuficiente(int mods, String xmx, String minimo) {
		return "The instance has " + xmx + " allocated. For " + mods + " mods, the suggested minimum is " + minimo
				+ ".";
	}

	public String sugerenciaAmbientalMemoriaInsuficiente(String minimo) {
		return "Increase -Xmx to at least " + minimo + ".";
	}

	public String tituloAmbientalJava8GC() {
		return "Use G1GC or Shenandoah on Java 8";
	}

	public String descripcionAmbientalJava8GC() {
		return "On Java 8, it is recommended to use G1GC or Shenandoah to reduce pauses and improve stability.";
	}

	public String sugerenciaAmbientalJava8GC() {
		return "Add -XX:+UseG1GC or -XX:+UseShenandoahGC.";
	}

	public String tituloAmbientalZGC() {
		return "Use ZGC";
	}

	public String descripcionAmbientalZGC(String ramTotal) {
		return "The machine has more than 12 GB of RAM (" + ramTotal
				+ "). If the Java distribution supports it, ZGC can reduce garbage collector pauses.";
	}

	public String sugerenciaAmbientalZGC() {
		return "On Java 17 or higher, try -XX:+UseZGC.";
	}

	public String tituloAmbientalAikar() {
		return "Add Aikar's flags";
	}

	public String descripcionAmbientalAikar() {
		return "On Java 17 or earlier, Aikar's flags usually improve G1GC behaviour for Minecraft.";
	}

	public String sugerenciaAmbientalAikar() {
		return "Use Aikar's flags, including -XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200.";
	}

	public String tituloAmbientalRedHatJDK() {
		return "Use Red Hat JDK";
	}

	public String descripcionAmbientalRedHatJDK(int javaMayor, String os) {
		return "For Java " + javaMayor + " on " + os + ", Red Hat JDK is recommended for stability and compatibility.";
	}

	public String sugerenciaAmbientalRedHatJDK() {
		return "Install Red Hat JDK for Java 8 or Java 11.";
	}

	public String tituloAmbientalAzulPrime() {
		return "Consider Azul Prime";
	}

	public String descripcionAmbientalAzulPrime() {
		return "On Linux with Java 16 or higher and more than 16 GB of RAM, Azul Prime can be a good performance choice.";
	}

	public String sugerenciaAmbientalAzulPrime() {
		return "Try Azul Prime if the machine has more than 16 GB of RAM.";
	}

	public String tituloAmbientalGraalVM() {
		return "Consider GraalVM";
	}

	public String descripcionAmbientalGraalVM() {
		return "With Java 16 or higher and more than 16 GB of RAM, GraalVM can be a useful alternative outside of Linux.";
	}

	public String sugerenciaAmbientalGraalVM() {
		return "Try GraalVM if the machine has more than 16 GB of RAM.";
	}

	public String tituloAmbientalDiscoBajo() {
		return "Check free disk space";
	}

	public String descripcionAmbientalDiscoBajo(String libre) {
		return "The disk has little free space: " + libre
				+ ". Minecraft may fail, save slowly, or corrupt data if it runs out of space.";
	}

	public String sugerenciaAmbientalDiscoBajo() {
		return "Free up space until at least 20 GB are available.";
	}

	public String tituloAmbientalWindowsRHEL9() {
		return "Consider RHEL 9 for testing";
	}

	public String descripcionAmbientalWindowsRHEL9() {
		return "On Windows, it is recommended to consider RHEL 9 because it includes Red Hat JDK, is stable, can be downloaded for free by individuals, and is where most testing is done.";
	}

	public String sugerenciaAmbientalWindowsRHEL9() {
		return "Try the instance on RHEL 9 if you are looking for maximum testing stability.";
	}

	public String tituloAmbientalRaptorLake() {
		return "Intel Raptor Lake Warning";
	}

	public String descripcionAmbientalRaptorLake() {
		return "The Raptor Lake issue marked by the existing check has been detected. This can cause instability, crashes, and errors that appear to be from the modpack.";
	}

	public String sugerenciaAmbientalRaptorLake() {
		return "Update BIOS/microcode and review the Raptor Lake warning before blaming the modpack.";
	}

	// English (UK)
	@Override
	public String tituloAmbientalNeoForge1201Antiguo() {
		return "Old NeoForge 1.20.1 detected";
	}

	@Override
	public String descripcionAmbientalNeoForge1201Antiguo() {
		return "FancyModLoader 47 or a path compatible with NeoForge 1.20.1 was detected. "
				+ "NeoForge 1.20.1 was a fork of MinecraftForge 1.20.1 and is usually binary-compatible, "
				+ "but that line was abandoned earlier and may lack several optimisations available in Forge.";
	}

	@Override
	public String sugerenciaAmbientalNeoForge1201Antiguo() {
		return "For 1.20.1, if the modpack allows, consider using MinecraftForge 1.20.1 instead of NeoForge 1.20.1.";
	}

	@Override
	public String tituloAmbientalGPU() {
		return "GPU issue detected";
	}

	@Override
	public String descripcionAmbientalGPU() {
		return "Another check has already detected a possible GPU, OpenGL, or graphics card selection issue.";
	}

	@Override
	public String sugerenciaAmbientalGPU() {
		return "Check that Minecraft is using the correct GPU, update drivers, and avoid unstable hybrid configurations.";
	}

	// English (UK)
	@Override
	public String gpuFixTitulo() {
		return "GPU Configuration";
	}

	@Override
	public String gpuFixBotonSidebar() {
		return "GPU";
	}

	@Override
	public String gpuFixBotonAplicar() {
		return "Apply configuration";
	}

	@Override
	public String gpuFixBotonFuenteTLauncher() {
		return "Open TLauncher guide";
	}

	@Override
	public String gpuFixBotonVirusTotal() {
		return "Open VirusTotal analysis";
	}

	@Override
	public String gpuFixBotonOptimusLinux() {
		return "Open NVIDIA Optimus guide";
	}

	@Override
	public String gpuFixTextoWindows() {
		return Statics.nombre_cd.obtener() + " detected that Minecraft might not be using the high-performance GPU.\n\n"
				+ "On Windows, registry keys can be set in "
				+ "HKEY_CURRENT_USER\\\\Software\\\\Microsoft\\\\DirectX\\\\UserGpuPreferences "
				+ "to force javaw.exe to use the dedicated GPU.\n\n"
				+ "GpuPreference=0 = automatic decision by Windows.\n"
				+ "GpuPreference=1 = power saving / integrated GPU.\n" + "GpuPreference=2 = high-performance GPU.\n\n"
				+ "Part of this information was obtained thanks to research published by TLauncher and behaviour analysis "
				+ "available on VirusTotal.";
	}

	@Override
	public String gpuFixTextoLinux() {
		return Statics.nombre_cd.obtener() + " detected a possible issue related to NVIDIA Optimus or PRIME.\n\n"
				+ "Depending on the Linux distribution used, it may be necessary to configure NVIDIA Optimus, "
				+ "nvidia-prime, switcheroo-control, or other hybrid systems.\n\n"
				+ "On Fedora/RHEL and derivatives, it is usually recommended to follow the RPMFusion documentation.\n\n"
				+ "The button below will open the recommended official documentation.";
	}

	@Override
	public String gpuFixTextoMac() {
		return Statics.nombre_cd.obtener() + " detected a possible GPU selection issue.\n\n"
				+ "On some macOS systems with hybrid GPUs, it is possible to force the use of the dedicated GPU "
				+ "through advanced system configurations.\n\n"
				+ "The apply button will attempt to run a command to prioritise the high-performance GPU.";
	}

	@Override
	public String gpuFixTextoOtroSistema() {
		return Statics.nombre_cd.obtener() + " detected a possible issue related to the GPU, "
				+ "but there is no specific implementation for this operating system.";
	}

	@Override
	public String gpuFixLinuxManual() {
		return "On Linux, configuration usually needs to be done manually depending on the distribution, "
				+ "NVIDIA driver, and Optimus/PRIME system used.";
	}

	@Override
	public String gpuFixSistemaNoSoportado() {
		return "Operating system not supported for automatic GPU configuration.";
	}

	@Override
	public String gpuFixJavaNoDetectado() {
		return "Could not detect the current path of javaw.exe.";
	}

	@Override
	public String gpuFixWindowsAplicado(String ruta) {
		return "GPU configuration was successfully applied for:\n\n" + ruta + "\n\n"
				+ "GpuPreference=2 indicates high-performance GPU.";
	}

	@Override
	public String gpuFixErrorAplicando() {
		return "An error occurred while trying to apply the GPU configuration";
	}

	@Override
	public String gpuFixMacAplicado() {
		return "High-performance GPU configuration was applied.";
	}

	@Override
	public String gpuFixMacError() {
		return "Could not apply GPU configuration on macOS";
	}

	// English (UK)
	@Override
	public String rendimientoTitulo() {
		return "Performance Manager";
	}

	@Override
	public String rendimientoBotonSidebar() {
		return "Performance";
	}

	@Override
	public String rendimientoBotonAnalizar() {
		return "Analyse Performance";
	}

	@Override
	public String rendimientoBotonAbrirGPU() {
		return "Open GPU Configuration";
	}

	@Override
	public String rendimientoDescripcion() {
		return "This panel checks for environmental issues, recommended or risky mods, and configuration options that can improve performance. Not all options work together, not all are suitable for every Minecraft version, and not all are compatible with every mod loader. That is fine: you do not need a perfect optimisation score.";
	}

	@Override
	public String rendimientoNotaCompatibilidad() {
		return "Note: these suggestions are possibilities, not an order to apply everything. Some options may clash with each other or may not be suitable for your version, launcher, mod loader, or modpack.";
	}

	@Override
	public String rendimientoPestanaResumen() {
		return "Summary";
	}

	@Override
	public String rendimientoPestanaAmbiental() {
		return "Environmental Issues";
	}

	@Override
	public String rendimientoPestanaMods() {
		return "Recommended Mods and Liabilities";
	}

	@Override
	public String rendimientoPestanaConfigs() {
		return "Config Options";
	}

	@Override
	public String rendimientoResumenTitulo() {
		return "Analysis Summary";
	}

	@Override
	public String rendimientoResumenAmbiental(int cantidad) {
		return "Environmental issues found: " + cantidad;
	}

	@Override
	public String rendimientoResumenMods(int cantidad) {
		return "Mod suggestions or liabilities found: " + cantidad;
	}

	@Override
	public String rendimientoResumenConfigs(int cantidad) {
		return "Configuration suggestions found: " + cantidad;
	}

	@Override
	public String rendimientoResumenGPU() {
		return "A GPU issue was detected. Therefore, the button to open GPU configuration has been enabled.";
	}

	@Override
	public String rendimientoSinHallazgos() {
		return "No suggestions found in this section.";
	}

	@Override
	public String rendimientoSugerencia() {
		return "Suggestion";
	}

	@Override
	public String rendimientoColorFondo() {
		return "Performance - background";
	}

	@Override
	public String rendimientoColorPanel() {
		return "Performance - panel";
	}

	@Override
	public String rendimientoColorTexto() {
		return "Performance - text";
	}

	@Override
	public String rendimientoColorTextoSecundario() {
		return "Performance - secondary text";
	}

	@Override
	public String rendimientoColorBoton() {
		return "Performance - button";
	}

	@Override
	public String rendimientoColorBotonTexto() {
		return "Performance - button text";
	}

	@Override
	public String rendimientoColorSeleccion() {
		return "Performance - selection";
	}

	// English (UK)
	@Override
	public String mensajeDialogoCompartirPrimitiva() {
		return "You have experienced a crash. If a pop-up window with a solution does not appear, please send the logs to the support centre.";
	}

	@Override
	public String irAModoNormalEstiloTL() {
		return "Go to normal mode";
	}

	@Override
	public String noHayEnlacesParaCopiar() {
		return "There are no links to copy.";
	}

	@Override
	public String error_inesperado() {
		return "Unexpected error";
	}

	@Override
	public String centroDeSoporte() {
		return "Support Centre";
	}

	@Override
	public String noHayCentroSoporteConfigurado() {
		return "No support centre is configured.";
	}

	// English (UK)
	public String historialMCLogs() {
		return "MCLogs History";
	}

	public String endpoint() {
		return "Endpoint";
	}

	public String slug() {
		return "Slug";
	}

	public String tokenEliminacion() {
		return "Deletion token";
	}

	public String enlace() {
		return "Link";
	}

	public String lineas() {
		return "Lines";
	}

	public String errores() {
		return "Errors";
	}

	public String eliminarRegistroMCLogs() {
		return "Delete record";
	}

	public String faltanDatosParaEliminarMCLogs() {
		return "The slug or deletion token is missing.";
	}

	public String confirmarEliminarMCLogs() {
		return "Are you sure you want to delete this MCLogs record?";
	}

	public String registroEliminadoMCLogs() {
		return "Record deleted successfully.";
	}

	public String confirmar() {
		return "Confirm";
	}

	public String colorCampoTexto() {
		return "Text field colour";
	}

	// English (UK)
	public String historialCDPaste() {
		return "CDPaste History";
	}

	public String enlaceRaw() {
		return "Raw link";
	}

	public String tamano() {
		return "Size";
	}

	public String eliminarRegistroCDPaste() {
		return "Delete CDPaste record";
	}

	public String faltanDatosParaEliminarCDPaste() {
		return "The CDPaste record slug is missing.";
	}

	public String confirmarEliminarCDPaste() {
		return "Are you sure you want to delete this CDPaste record?";
	}

	public String registroEliminadoCDPaste() {
		return "CDPaste record deleted successfully.";
	}

	// English (UK)
	public String launcherGenerico() {
		return "Generic";
	}

	public String launcherServidorMinecraft() {
		return "Minecraft Server";
	}

	public String descargandoYPreparandoEnlaces() {
		return "Downloading and preparing links...";
	}

	public String seleccioneArchivoLog() {
		return "Select a log file";
	}

	public String archivoNoValido() {
		return "The file is not valid.";
	}

	public String archivoSeleccionado() {
		return "Selected file:";
	}

	public String presioneGuardarParaAgregarAnalisis() {
		return "Press Save and close to add it to the analysis.";
	}

	public String errorAlCargarArchivoArrastrado() {
		return "Error loading dragged file";
	}

	public String errorAlAbrirArchivo() {
		return "Error opening file";
	}

	public String errorDosPuntos() {
		return "Error";
	}

	// English (UK)
	public String eliminarRegistros() {
		return "Delete records";
	}

	// English (UK)
	public String editorConfigsMods() {
		return "Mod Configuration Editor";
	}

	public String abrirConfig() {
		return "Open Config";
	}

	public String guardarConfig() {
		return "Save Config";
	}

	public String recargarConfig() {
		return "Reload";
	}

	public String rutaConfig() {
		return "Path";
	}

	public String tipoConfig() {
		return "Type";
	}

	public String claveConfig() {
		return "Key";
	}

	public String valorConfig() {
		return "Value";
	}

	public String buscarConfig() {
		return "Search";
	}

	public String sinArchivoSeleccionado() {
		return "No file selected";
	}

	public String archivoNoSoportado() {
		return "The file is not supported by any available engine";
	}

	public String configGuardada() {
		return "The configuration was saved successfully";
	}

	public String errorCargandoConfig() {
		return "Error loading configuration";
	}

	public String errorGuardandoConfig() {
		return "Error saving configuration";
	}

	public String seleccionarArchivoConfig() {
		return "Select configuration file";
	}

	// English (UK)
	public String suprimirConsolaCD() {
		return "Hide " + Statics.nombre_cd.obtener() + " console";
	}

	public String suprimirVerificacionDeStacktrazos() {
		return "Hide stack trace check";
	}

	// English (UK)
	public String importadorBotonFusionar() {
		return "Merge";
	}

	// English (UK)
	@Override
	public String mod() {
		return "Mod";
	}

	@Override
	public String version() {
		return "Version";
	}

	@Override
	public String claseEncontrada() {
		return "Class found";
	}

	@Override
	public String coincidencias() {
		return "Matches";
	}

	@Override
	public String resultadosDeBusqueda() {
		return "Search results";
	}

	@Override
	public String desconocido() {
		return "unknown";
	}

	@Override
	public String desconocida() {
		return "unknown";
	}

	@Override
	public String curseForgeUrl() {
		return "CurseForge URL";
	}

	@Override
	public String modrinthUrl() {
		return "Modrinth URL";
	}

	@Override
	public String modsEncontradosPara(String clase) {
		return "Mods found for " + clase;
	}

	// English (UK)
	@Override
	public String entradaCarpetaInvalida(String ruta) {
		return "Invalid folder entry: " + ruta;
	}

	@Override
	public String carpetaSinHashes(String ruta) {
		return "Folder without hashes: " + ruta;
	}

	@Override
	public String noSePudoAccederCarpeta(String ruta) {
		return "Could not access folder: " + ruta;
	}

	@Override
	public String archivoFaltanteEnCarpeta(String ruta, String subRuta) {
		return "Missing file in folder: " + ruta + "/" + subRuta;
	}

	@Override
	public String hashIncorrectoEn(String ruta, String subRuta) {
		return "Incorrect hash in: " + ruta + "/" + subRuta;
	}

	@Override
	public String archivoNoAutorizadoEnCarpeta(String ruta, String subRuta) {
		return "Unauthorised file in folder: " + ruta + "/" + subRuta;
	}

	@Override
	public String entradaArchivoInvalida(String ruta) {
		return "Invalid file entry: " + ruta;
	}

	@Override
	public String hashFaltanteParaArchivo(String ruta) {
		return "Missing hash for file: " + ruta;
	}

	@Override
	public String archivoFaltante(String ruta) {
		return "Missing file: " + ruta;
	}

	@Override
	public String errorAlLeerArchivo(String ruta) {
		return "Error reading file: " + ruta;
	}

	@Override
	public String hashIncorrectoParaArchivo(String ruta) {
		return "Incorrect hash for file: " + ruta;
	}

	// English (UK)
	@Override
	public String listo() {
		return "Ready!";
	}

	public String error_al_cargar_plantilla_desde_disco() {
		return "Error loading template from disk: ";
	}

	public String no_se_encontro_plantilla_restablecer() {
		return "Template not found. Reset using the 'Reset Template' button.";
	}

	public String plantilla_guardada_en() {
		return "Template saved in: ";
	}

	public String plantilla_restablecida_correctamente() {
		return "Template reset successfully.";
	}

	public String error_al_guardar() {
		return "Error saving: ";
	}

	public String error_al_restablecer() {
		return "Error resetting: ";
	}

	public String error_al_restablecer_imagen() {
		return "Error resetting image: ";
	}

	public String no_se_encontro_imagen_en_recurso() {
		return "Image not found in resource: ";
	}

	public String imagen_restablecida() {
		return "Image reset: ";
	}

	public String editor_html() {
		return "HTML Editor";
	}

	public String vista_previa() {
		return "Preview";
	}

	public String configuracion_colores_imagenes() {
		return "Colour and Image Configuration";
	}

	public String imagenes_con_ruta(String ruta) {
		return "Images (" + ruta + ")";
	}

	public String enlaces_imagenes_reportes_compartidos() {
		return "Image links (shared reports)";
	}

	public String enlaces_imagenes_reporte_compartido() {
		return "Image links (shared report)";
	}

	public String url_usada_en_reportes_compartidos() {
		return "URL used in shared reports";
	}

	public String error_creando_codice_json() {
		return "Error creating codice.json: ";
	}

	public String error_exportando() {
		return "Error exporting: ";
	}

	public String validacion() {
		return "Validation";
	}

	public String ver_codigo() {
		return "View Code";
	}

	// English (UK)
	public String importar_instancia() {
		return "Import instance";
	}

	public String compartir_instancia() {
		return "Share instance";
	}

	public String error_al_cargar_mods() {
		return "Error loading mods.";
	}

	public String instalar() {
		return "Install";
	}

	public String mods_instalados() {
		return "Installed Mods";
	}

	public String guardar_como_archivo() {
		return "Save as file";
	}

	public String exportando_modpack() {
		return "Exporting modpack...";
	}

	public String modpack_exportado() {
		return "Modpack exported:\n";
	}

	public String conectando() {
		return "Connecting...";
	}

	public String esperando_descarga() {
		return "Waiting for download...";
	}

	public String finalizado() {
		return "Finished";
	}

	public String retener_dos_puntos() {
		return "Keep:";
	}

	public String descargar_deps() {
		return "Download deps";
	}

	public String no_faltan_dependencias() {
		return "No missing dependencies.";
	}

	public String descargar_nbt_para_quests() {
		return "Download NBT for quests";
	}

	public String descargar_nbt() {
		return "Download NBT";
	}

	public String error_cargando_informe() {
		return "Error loading report: ";
	}

	@Override
	public String exportar_modpack() {
		return "Export modpack";
	}

	@Override
	public String error_exportando_modpack() {
		return "Error exporting modpack:\n";
	}

	@Override
	public String importador_confirmar_descargar_nbt_para_quests() {
		return "The NBT dependencies needed to merge quests will be downloaded.\n\n"
				+ "Afterwards, a restart may be necessary for them to enter the classpath.";
	}

	@Override
	public String resultado_nulo() {
		return "Null result.";
	}

	@Override
	public String dependencia_nbt_descargada_reiniciar(String nombrePrograma) {
		return "NBT dependency downloaded.\n\n" + "Restart " + nombrePrograma
				+ " if the SNBT merge still says the NBT engine is missing.";
	}

	@Override
	public String no_se_pudo_descargar_dependencia_nbt() {
		return "Could not download NBT dependency.";
	}

	// English (UK)
	@Override
	public String profilerTituloRendimiento() {
		return "Performance Profiler";
	}

	@Override
	public String profilerEstadoActivo() {
		return "Active";
	}

	@Override
	public String profilerAyudaMinaly() {
		return "The slowest methods appear at the top. The bar shows the relative weight of the accumulated time.";
	}

	@Override
	public String profilerConfigColorPanel() {
		return "Panel colour";
	}

	@Override
	public String profilerConfigColorBarra() {
		return "Bar colour";
	}

	@Override
	public String profilerConfigUsarModeloOriginal() {
		return "Use original model";
	}

	@Override
	public String profilerColumnaClase() {
		return "Class";
	}

	@Override
	public String profilerColumnaMetodo() {
		return "Method";
	}

	@Override
	public String profilerColumnaLlamadas() {
		return "Calls";
	}

	@Override
	public String profilerColumnaTiempoTotal() {
		return "Total time";
	}

	@Override
	public String profilerEstadoResumen(String estado, int metodos, int top, String totalVisible) {
		return estado + " | methods: " + metodos + " | top: " + top + " | total visible: " + totalVisible;
	}

	// English (UK)
	@Override
	public String samplerTituloRendimiento() {
		return "Performance Sampler";
	}

	@Override
	public String samplerAyudaEineLotta() {
		return "Methods with the most accumulated time appear at the top. The bar visually shows the relative weight.";
	}

	@Override
	public String samplerColumnaMuestras() {
		return "Samples";
	}

	@Override
	public String samplerColumnaPromedio() {
		return "Average";
	}

	@Override
	public String samplerEstadoResumen(String estado, int metodos, int top) {
		return estado + " | methods: " + metodos + " | top: " + top;
	}

	// English (UK)
	public String mostrarSelectorAplicacionPrincipal() {
		return "Application selector in main GUI";
	}

	public String mostrarBotonCDLauncherPrincipal() {
		return "CDLauncher button in main GUI";
	}

	public String mostrarBotonCDModsPrincipal() {
		return "CDMods button in main GUI";
	}

	public String mostrarBotonIAPrincipal() {
		return "AI button in main GUI";
	}

	// English (UK)
	@Override
	public String modsInstalados() {
		return "Installed Mods";
	}

	// English (UK)
	@Override
	public String migradorLegacyBotonSidebar() {
		return "Migration Tool";
	}

	@Override
	public String migradorLegacyTitulo() {
		return "Legacy Analyser Migration Tool";
	}

	@Override
	public String migradorLegacyDescripcion() {
		return "This wizard helps move configurations from legacy and proprietary crash analysers to modern, open, and maintainable systems. Migrating these rules reduces dependency on closed-source tools and facilitates auditing, collaboration, and community support. The logos shown here are not the real logos; they are parodies that we found amusing.";
	}

	@Override
	public String migradorLegacyCrashAssistant() {
		return "Crash Assistant Wizard";
	}

	@Override
	public String migradorCrashAssistantDescripcion() {
		return "Imports problematic_mods.json from Crash Assistant and merges it with the CrashDetector format using a wizard.";
	}

	@Override
	public String migradorEjecutar() {
		return "Run wizard";
	}

	@Override
	public String migradorCompletado() {
		return "Wizard completed.";
	}

	@Override
	public String migradorNadaParaMigrar() {
		return "Nothing found to migrate.";
	}

	// English (UK)
	@Override
	public String migradorCAUsarPrimitiva() {
		return "Use primitive main GUI";
	}

	@Override
	public String migradorCADeshabilitarChecks() {
		return "Disable checks";
	}

	@Override
	public String migradorCAAvisoUrlSoporteWysiwyg() {
		return "The support link was not migrated because you are not using the primitive GUI. To change the support URL, use the WYSIWYG editor in CrashDetector settings.";
	}

	// English (UK)
	@Override
	public String migradorCAAvisoNoMigrado() {
		return "Warning: due to differences between configuration types, the verification denylist cannot be migrated automatically. From there, you can also disable Intel and Dif warnings in the Mods List; as in CrashDetector, these are considered normal checks. If you do not enable primitive mode, you will need to use the WYSIWYG HTML editor in the CrashDetector settings to insert the links. If you use primitive mode, the help link will be copied automatically from Crash Assistant. To change colours and settings in the graphical user interface (GUI), you must go to the CrashDetectors settings, access the CDSkinCape/GUI Editor area and select the GUI type, as well as its specific implementation. Images can be edited from the following location: "
				+ Statics.carpeta.resolve("imagenes").toString()
				+ ". JEXL scripts will not be migrated either. If you only need to perform basic analysis via string matching or regular expressions, you can use the Add Reasons function in the corporate settings; if you require more advanced functionality, you should create an extension in Java: https://github.com/FeatureCreepEAP/crashdetector-tutorial-extention-english";
	}

	// English (UK)
	@Override
	public String centroSoporteTituloCrash() {
		return "Application closed unexpectedly.";
	}

	@Override
	public String centroSoporteTextoSuperior() {
		return "This graphical interface is not recommended for advanced users (DIY); if you are an advanced user, please go to File -> Settings -> "
				+ Statics.nombre_cd.obtener()
				+ " Settings and change the Main Interface from \"support centre\" to \"launcher style\". If you are a modpack author, you can change this text there.";
	}

	@Override
	public String centroSoporteTextoBajoTitulo() {
		return "Provide details about what happened before the crash.";
	}

	@Override
	public String centroSoporteTextoAviso() {
		return "Read the text above carefully. A screenshot of this window does not contain enough information.";
	}

	@Override
	public String centroSoporteArchivosDisponibles() {
		return "Available log files";
	}

	@Override
	public String centroSoporteSubirTodoYCopiar() {
		return "Upload all and copy message with links";
	}

	@Override
	public String centroSoportePedirAyuda() {
		return "Ask for help at the support centre";
	}

	@Override
	public String mostrarEnExplorador() {
		return "Show in explorer";
	}

	@Override
	public String subirYCopiarEnlace() {
		return "Upload and copy link";
	}

	@Override
	public String salir() {
		return "Exit";
	}

	@Override
	public String colorTextoAviso() {
		return "Warning text colour";
	}

	@Override
	public String colorBotonPrincipal() {
		return "Main button colour";
	}

	@Override
	public String colorTextoBotonPrincipal() {
		return "Main button text colour";
	}

	@Override
	public String anchoVentana() {
		return "Window width";
	}

	@Override
	public String altoVentana() {
		return "Window height";
	}

	@Override
	public String textoSuperiorPersonalizado() {
		return "Custom top text";
	}

	@Override
	public String textoAvisoPersonalizado() {
		return "Custom warning text";
	}

	@Override
	public String textoBajoTituloPersonalizado() {
		return "Custom text below title";
	}

	@Override
	public String urlSoporte() {
		return "Support URL";
	}

	// English (UK)
	@Override
	public String leyProteccionDatosPersonales() {
		return "Personal Data Protection Law";
	}

	@Override
	public String altoFilaLog() {
		return "Log row height";
	}

	@Override
	public String anchoNombreArchivo() {
		return "File name width";
	}

	@Override
	public String anchoBotonAbrir() {
		return "Open button width";
	}

	@Override
	public String anchoBotonExplorador() {
		return "Show in explorer button width";
	}

	@Override
	public String anchoBotonSubir() {
		return "Upload button width";
	}

	@Override
	public String tamanoFuenteBotonPrincipal() {
		return "Main button font size";
	}

	// English (UK)
	@Override
	public String formatoBloqueLogs() {
		return "Log block format";
	}

	@Override
	public String formatoHeaderMensaje() {
		return "Message header format";
	}

	@Override
	public String formatoEstructuraMensaje() {
		return "Message structure format";
	}

	@Override
	public String formatoLineaLog() {
		return "Log line format";
	}

	@Override
	public String formatoSeparadorLogs() {
		return "Separator between logs";
	}

	@Override
	public String formatoModlistDiff() {
		return "Mod list difference format";
	}

	@Override
	public String ocultarTextoAviso() {
		return "Hide warning text";
	}

	@Override
	public String mostrarLogoCuadrado() {
		return "Show square logo";
	}

	@Override
	public String rutaLogoCuadrado() {
		return "Square logo path";
	}

	@Override
	public String tamanoLogoCuadrado() {
		return "Square logo size";
	}

	// English (UK)
	@Override
	public String migradorCAModoPrincipalAviso() {
		return "Choose how to migrate the main GUI. \"centro_soporte\" is the closest to Crash Assistant's default GUI, but is not recommended, especially for DIY players, because it has popup hell and a poor design; it exists only to help migrate Crash Assistant legacy environments. \"primitiva\" is a very simple GUI used only for sharing; it is only suggested for modpacks, not DIY users, and even if you disable all unnecessary checks, it also suffers from popup hell. \"original\" keeps your current main GUI and is generally the recommended option for most users.";
	}

	@Override
	public String migradorCASitioLoggingAviso() {
		return "Choose whether you want to migrate the logging site from Crash Assistant or keep the current one from CrashDetector. Crash Assistant frequently uses gnomebot.dev, which is not recommended compared to SecureLogger, PastesDev, or CDPaste. For most users, it is recommended to keep the current site.";
	}

	// English (UK)
	@Override
	public String ideScriptTitulo() {
		return "Scripting IDE";
	}

	@Override
	public String ideScriptBotonSidebar() {
		return "Scripting";
	}

	@Override
	public String ideScriptProyecto() {
		return "Project:";
	}

	@Override
	public String ideScriptNuevo() {
		return "New";
	}

	@Override
	public String ideScriptAbrirCarpeta() {
		return "Open folder";
	}

	@Override
	public String ideScriptAbrirArchivo() {
		return "Open file";
	}

	@Override
	public String ideScriptGuardarComo() {
		return "Save as";
	}

	@Override
	public String ideScriptDescargarDeps() {
		return "Download deps";
	}

	@Override
	public String ideScriptCompletar() {
		return "IntelliSense";
	}

	@Override
	public String ideScriptExplorador() {
		return "Project explorer";
	}

	@Override
	public String ideScriptSinArchivo() {
		return "no file";
	}

	@Override
	public String ideScriptEstado(String proyecto, String archivo) {
		return proyecto + " | " + archivo;
	}

	@Override
	public String ideScriptProyectoDeshabilitadoAviso() {
		return "This type of project already exists in the GUI, but is disabled until its language server or analyser is added.";
	}

	@Override
	public String ideScriptDeshabilitadoCorto() {
		return "(disabled)";
	}

	@Override
	public String ideScriptNoFaltanDependencias() {
		return "No missing dependencies.";
	}

	@Override
	public String ideScriptConfirmarDescargaDeps(int cantidad, String lista) {
		return cantidad + " dependencies will be downloaded for the scripting IDE:\n\n" + lista
				+ "\nAfterwards, a restart may be necessary for them to enter the classpath.";
	}

	@Override
	public String ideScriptDepsDescargadas(String mensaje) {
		return "Download result:\n\n" + mensaje
				+ "\n\nRestart the program if the classes still do not appear in the classpath.";
	}

	@Override
	public String ideScriptErrorAbrirArchivo() {
		return "Error opening file";
	}

	@Override
	public String ideScriptErrorGuardarArchivo() {
		return "Error saving file";
	}

	@Override
	public String ideScriptColorEditor() {
		return "Editor colour";
	}

	@Override
	public String ideScriptColorKeyword() {
		return "Keyword colour";
	}

	@Override
	public String ideScriptColorComentario() {
		return "Comment colour";
	}

	@Override
	public String ideScriptColorCadena() {
		return "String colour";
	}

	@Override
	public String ideScriptProyectoFeatureCreep() {
		return "FeatureCreep Datafied Content (DMR/JSON)";
	}

	@Override
	public String ideScriptProyectoDatapackResourcepack() {
		return "Minecraft Datapacks / ResourcePacks (JSON)";
	}

	@Override
	public String ideScriptProyectoKubeJS() {
		return "KubeJS (JS)";
	}

	@Override
	public String ideScriptProyectoZenScript() {
		return "ZenScript (CraftTweaker)";
	}

	@Override
	public String ideScriptProyectoMineFlayer() {
		return "MineFlayer (Python)";
	}

	@Override
	public String ideScriptProyectoGroovyScript() {
		return "GroovyScript";
	}

	@Override
	public String ideScriptProyectoComputerCraftLua() {
		return "ComputerCraft Lua";
	}

	@Override
	public String ideScriptProyectoWorldEditCraftScript() {
		return "WorldEdit CraftScript";
	}

	@Override
	public String ideScriptProyectoJexel3() {
		return "Jexel3";
	}

	// English (UK)
	public String mcpBotonSidebar() {
		return "MCP";
	}

	public String iaAbrirMcp() {
		return "Open MCP";
	}

	public String mcpTituloVentana() {
		return "CrashDetector MCP";
	}

	public String mcpTituloPrincipal() {
		return "MCP Server for Local AI";
	}

	public String mcpPuerto() {
		return "MCP Port:";
	}

	public String mcpDescargarDependencias() {
		return "Download MCP/CFR Dependencies";
	}

	public String mcpIniciarServidor() {
		return "Start MCP Server";
	}

	public String mcpEstadoDependenciasNoCargadas() {
		return "MCP/CFR dependencies not loaded. Download them and restart if the button remains disabled.";
	}

	public String mcpEstadoDependenciasCargadas() {
		return "MCP/CFR dependencies detected. The MCP server can be started.";
	}

	public String mcpDependenciasDescargadasReiniciar() {
		return "Dependencies downloaded. If they still do not appear loaded, restart CrashDetector.";
	}

	public String mcpErrorDescargandoDependencias(String error) {
		return "Could not download MCP/CFR dependencies: " + error;
	}

	public String mcpServidorIniciado(int puerto) {
		return "MCP server started at 127.0.0.1:" + puerto + "/mcp";
	}

	public String mcpErrorIniciandoServidor(String error) {
		return "Could not start MCP server: " + error;
	}

	public String mcpImagenNoDisponible() {
		return "MCP image not available";
	}

	public String colorAcento() {
		return "Accent colour";
	}

	public String mcpDescripcionHtml() {
		return "<b>This panel starts a local MCP server for assistants like Claude Desktop, Qwen Desktop Linux, Red Hat command-line-assistant, or Goose.</b>"
				+ "<br><br>"
				+ "First, download the MCP/CFR dependencies. Then restart if the classes do not appear in the classpath."
				+ "<br><br>" + "<b>Claude Desktop / Qwen Desktop Linux, example:</b>" + "<pre>{\n"
				+ "  \"mcpServers\": {\n" + "    \"crashdetector\": {\n"
				+ "      \"url\": \"http://127.0.0.1:8765/mcp\"\n" + "    }\n" + "  }\n" + "}</pre>"
				+ "<b>Goose / command-line-assistant:</b>" + "<pre>http://127.0.0.1:8765/mcp</pre>"
				+ "For now, this MCP server is basic. Later, real tools can be added to read logs, consult CFR, check mods, search for classes, and explain crashes.";
	}

	// English (UK)
	@Override
	public String mensajeErrorJvmDllCurseForgeG1(boolean conOverwolf) {
		String textoOverwolf = "";

		if (conOverwolf) {
			textoOverwolf = "<p>The log also shows indications of <b>Overwolf</b> or related DLLs, such as "
					+ "<b>OWClient.dll</b> or <b>OWUtils.dll</b>. This does not prove on its own that Overwolf is the cause, "
					+ "but indicates that the Minecraft process was running within a more modified environment "
					+ "than a normal vanilla launch.</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Java closed due to a native failure in jvm.dll during G1 garbage collection in CurseForge.</b>"
				+ "<p>The log contains an <b>EXCEPTION_ACCESS_VIOLATION</b> within <b>jvm.dll</b>, "
				+ "and the active thread is a <b>GCTaskThread</b>. This means Java failed while the garbage collector "
				+ "<b>G1</b> was working.</p>"
				+ "<p>There are also indications that the game was launched from an environment managed by "
				+ "<b>CurseForge</b>, for example CurseForge paths, <b>DCFInstanceId</b>, or CurseForge launcher branding.</p>"
				+ textoOverwolf
				+ "<p>It cannot be proven solely from the log that CurseForge or Overwolf are the exact cause. "
				+ "However, this pattern is frequently seen in CurseForge launches and may be related "
				+ "to the combination of <b>G1 GC</b>, native memory, Minecraft libraries, graphics drivers, "
				+ "native folders managed by CurseForge, overlays, or external components of the launcher.</p>"
				+ "<p><b>Common solution:</b></p>" + "<ul>"
				+ "<li>Change the garbage collector by adding this JVM argument: <b>-XX:+UseShenandoahGC</b></li>"
				+ "<li>In CurseForge, this is normally added in the additional Java arguments of the profile or launcher.</li>"
				+ "<li>Clear the natives/bin cache of the CurseForge profile to force native libraries to be extracted again.</li>"
				+ "<li>Update Java and graphics drivers.</li>"
				+ "<li>If you use overlays, recorders, aggressive antivirus, or other tools that inject into games, try closing them temporarily.</li>"
				+ "</ul>" + "<p>Recommended English tutorial for changing arguments in CurseForge: "
				+ "<a href='https://youtu.be/UKFWBOZxB2o'>https://youtu.be/UKFWBOZxB2o</a></p>"
				+ "<p><b>Note for Minecraft 1.16.5 or earlier:</b> those versions normally use Java 8. "
				+ "If you are on JDK 8 and want to use Shenandoah, you may need to use the "
				+ "<b>Red Hat Build of OpenJDK 8</b> and point CurseForge towards that Java installation.</p>"
				+ "<p>Red Hat guide for installing OpenJDK 8 on Windows: "
				+ "<a href='https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index'>"
				+ "https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index</a></p>";
	}

	@Override
	public String nombreErrorJvmDllCurseForgeG1() {
		return "CurseForge jvm.dll failure with G1 GC";
	}

	@Override
	public String mensajeErrorFatalJVM() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>The JVM terminated with a fatal error; review the native crash report.</b>";
	}

	@Override
	public String nombreErrorFatalJVM() {
		return "Fatal JVM error";
	}

	@Override
	public String mensajeErrorJvmDllC2Sodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Java closed due to a native failure in jvm.dll while compiling code from Sodium or a similar mod.</b>"
				+ "<p>The log contains an <b>EXCEPTION_ACCESS_VIOLATION</b> within <b>jvm.dll</b>, "
				+ "and the active thread is a <b>C2 CompilerThread</b>. This means the failure occurred within the "
				+ "Java JIT compiler, not as a normal Minecraft exception.</p>"
				+ "<p>In this case, the compilation task mentions code related to <b>Sodium</b>, "
				+ "<b>Embeddium</b>, <b>Rubidium</b>, or a similar class such as "
				+ "<b>ClonedChunkSectionCache::acquire</b>.</p>" + "<p><b>Recommended solution:</b></p>" + "<ul>"
				+ "<li>Update <b>Sodium</b>, <b>Embeddium</b>, <b>Rubidium</b>, <b>Oculus</b>, or any related rendering mod.</li>"
				+ "<li>Update Java 17. If you are already using a modern version, try another distribution like Temurin, Zulu, or Microsoft OpenJDK.</li>"
				+ "<li>Update your graphics card drivers.</li>"
				+ "<li>Try temporarily without Sodium, Embeddium, Rubidium, or Oculus to confirm if the failure disappears.</li>"
				+ "<li>As an advanced test, use <b>-XX:TieredStopAtLevel=1</b> to reduce C2 compiler usage. "
				+ "This may lower performance, but helps confirm if the failure comes from the JIT compiler.</li>"
				+ "</ul>"
				+ "<p>This problem is not the same as a normal mod crash. It is also distinct from failures where "
				+ "<b>GCTaskThread</b> appears as the active thread. Here the pattern points more to the Java C2 compiler "
				+ "compiling optimised rendering code.</p>";
	}

	@Override
	public String nombreConflictoOverridesOpcionesSodium() {
		return "Mods overriding Sodium options";
	}

	@Override
	public String mensajeConflictoOverridesOpcionesSodium(String opcion, String fuentes) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "Two or more mods are trying to override the same Sodium option and the game crashed.</b>" + "<p>The log contains a <b>java.lang.IllegalArgumentException</b> with <b>Multiple overrides for option</b>. This happens when two mods set a value for the same <b>Sodium</b> option (or related mods such as <b>Embeddium</b>, <b>Rubidium</b> or <b>Chloride</b>).</p>" + "<p>Conflicting option: <b>" + opcion + "</b></p>" + "<p>Mods overriding it: <b>" + fuentes + "</b></p>" + "<p>Sodium cannot decide which value to use, throws the exception and the game cannot continue.</p>" + "<p><b>Recommended fix:</b></p><ul>" + "<li>Remove one of the mods listed above; usually keeping only one mod that changes Sodium options is enough.</li>" + "<li>Review performance mods, since many of them (for example <b>Chloride</b>, <b>CWB</b> or Sodium settings packs) touch the same options.</li>" + "<li>If both mods serve different purposes, look for a version or modpack where they do not clash.</li>" + "<li>As a last resort, report it to the author of the mod that adds the duplicate option.</li>" + "</ul>" + "<p>This check covers any mod that overrides Sodium options, not only Chloride and CWB.</p>";
	}

	@Override
	public String nombreErrorJvmDllC2Sodium() {
		return "Native Java failure with Sodium / Embeddium";
	}

	@Override
	public String mensajeErrorArchivoUsadoPorOtroProceso(String archivo) {
		String textoArchivo = "";

		if (archivo != null && archivo.length() > 0) {
			textoArchivo = "<p><b>File locked:</b> " + archivo + "</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "A file is being used by another process.</b>"
				+ "<p>The log contains a <b>java.nio.file.FileSystemException</b> error indicating that Windows cannot "
				+ "access a file because another programme is using it.</p>" + textoArchivo
				+ "<p>This usually happens when Minecraft, CurseForge, a text editor, an antivirus, OneDrive, "
				+ "a synchronisation programme, or even another instance of the game has the file open.</p>"
				+ "<p><b>Recommended solution:</b></p>" + "<ul>" + "<li>Close Minecraft completely.</li>"
				+ "<li>Close CurseForge and reopen it.</li>"
				+ "<li>Check Task Manager and end duplicate processes of <b>javaw.exe</b>, <b>java.exe</b>, Minecraft or CurseForge.</li>"
				+ "<li>Close text editors that may have the configuration file open.</li>"
				+ "<li>If the file is inside OneDrive, Dropbox or a similar programme, pause synchronisation temporarily.</li>"
				+ "<li>If the problem continues, restart the computer to release the file lock.</li>" + "</ul>"
				+ "<p>After releasing the file, restart the modpack. If the locked file is a configuration, "
				+ "making a backup and regenerating that file may also help.</p>";
	}

	@Override
	public String nombreErrorArchivoUsadoPorOtroProceso() {
		return "File used by another process";
	}

	@Override
	public String nombreErrorBetterEndPaletaChunkAgua() {
		return "Chunk palette error in BetterEnd";
	}

	@Override
	public String mensajeErrorBetterEndPaletaChunkAgua() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "BetterEnd appears in a chunk rendering crash.</b>" + "<p>The game threw:</p>"
				+ "<code>EntryMissingException: Missing Palette entry</code>"
				+ "<p>The error occurs while constructing chunk meshes and BetterEnd intervenes "
				+ "in the water colour via <code>betterend$be_getWaterColor</code>.</p>"
				+ "<p>This usually points to an issue with BetterEnd, BCLib/WorldWeaver, world generation, "
				+ "or an interaction with Sodium/fluid rendering.</p>"
				+ "<p>Try updating BetterEnd and its dependencies, test without BetterEnd temporarily, "
				+ "and check if the crash only occurs near certain chunks or biomes.</p>";
	}

	@Override
	public String detectarAutomaticamente() {
		return "Detect automatically";
	}

	/*
	 * Default texts for the remote scanner.
	 */

	public String guardAbrirEscanerNube() {
		return "VirusTotal and MetaDefender";
	}

	public String escanerNubeBotonLateral() {
		return "Cloud Scanner";
	}

	public String escanerNubeTitulo() {
		return "Mod Scanner with VirusTotal and MetaDefender";
	}

	public String escanerNubeMensajeRecuerdoParallelArtistProject() {
		return "We miss you dearly. Your creativity, your energy, and everything you shared with the community are still present in this project. This tool lovingly preserves the memory of Parallel Artist Project.";
	}

	public String escanerNubeAvisoPrivacidad() {
		return "Notice: when a hash has no report, the JAR file will be sent to the selected provider. Samples uploaded to public services may be shared with security partners. Parallelism does not increase the account quota, and too many threads may cause HTTP 429. Do not send private or confidential mods without reviewing your account terms.";
	}

	public String escanerNubeClaveVirusTotal() {
		return "VirusTotal API Key:";
	}

	public String escanerNubeClaveMetaDefender() {
		return "MetaDefender API Key:";
	}

	public String escanerNubeNumeroHilos() {
		return "Concurrent threads:";
	}

	public String escanerNubeGuardarClaves() {
		return "Save global keys";
	}

	public String escanerNubeEscanearVirusTotal() {
		return "Scan with VirusTotal";
	}

	public String escanerNubeEscanearMetaDefender() {
		return "Scan with MetaDefender";
	}

	public String escanerNubeEscanearAmbos() {
		return "Scan with both";
	}

	public String escanerNubeCancelar() {
		return "Cancel";
	}

	public String escanerNubeSeccionClaves() {
		return "API Keys and Execution";
	}

	public String escanerNubeSeccionResultados() {
		return "Analysis Results";
	}

	public String escanerNubeClavesGuardadas() {
		return "Global API keys saved successfully.";
	}

	public String escanerNubeConfirmarSubidaTitulo() {
		return "Confirm Remote Analysis";
	}

	public String escanerNubeConfirmarSubidaMensaje() {
		return "The SHA-256 hash will be queried first. Files without a report will be uploaded to the selected provider. Do you wish to continue?";
	}

	public String escanerNubeFaltaClaveVirusTotal() {
		return "VirusTotal API key is missing.";
	}

	public String escanerNubeFaltaClaveMetaDefender() {
		return "MetaDefender API key is missing.";
	}

	public String escanerNubeSinArchivosJar() {
		return "No readable JAR files found in the configured mod folders.";
	}

	public String escanerNubeArchivoNoLegible() {
		return "The file does not exist or cannot be read.";
	}

	public String escanerNubeImagenNoDisponible() {
		return "Parallel Artist Project image unavailable";
	}

	public String escanerNubeEstadoListo() {
		return "Ready";
	}

	public String escanerNubeEstadoEscaneando(int completados, int total) {
		return "Analysing: " + completados + " of " + total;
	}

	public String escanerNubeEstadoCompletado(int completados) {
		return "Analysis complete. Tasks completed: " + completados;
	}

	public String escanerNubeEstadoCancelado() {
		return "Analysis cancelled";
	}

	public String escanerNubeProveedorVirusTotal() {
		return "VirusTotal";
	}

	public String escanerNubeProveedorMetaDefender() {
		return "MetaDefender";
	}

	public String escanerNubeProveedorDesconocido() {
		return "Unknown Provider";
	}

	public String escanerNubeResultadoSinDetecciones() {
		return "No detections";
	}

	public String escanerNubeResultadoMalicioso() {
		return "Malicious";
	}

	public String escanerNubeResultadoSospechoso() {
		return "Suspicious";
	}

	public String escanerNubeResultadoFallido() {
		return "Failed";
	}

	public String escanerNubeResultadoDesconocido() {
		return "Unknown";
	}

	public String escanerNubeDetalleInformeExistente() {
		return "Result obtained via hash query; file was not re-uploaded.";
	}

	public String escanerNubeDetalleArchivoSubido() {
		return "The hash had no report and the file was uploaded for analysis.";
	}

	public String escanerNubeDetalleSinEstadisticas() {
		return "The provider completed the request but did not return usable statistics.";
	}

	public String escanerNubeErrorClaveRechazada(String proveedor) {
		return proveedor + " rejected the API key or the account does not have permission for this operation.";
	}

	public String escanerNubeErrorLimite(String proveedor) {
		return proveedor + " rejected the request because the account limit or rate control was reached.";
	}

	public String escanerNubeErrorHttp(String proveedor, int codigo, String detalle) {
		String sufijo = detalle == null || detalle.trim().isEmpty() ? "" : " Detail: " + detalle;
		return proveedor + " returned HTTP code " + codigo + "." + sufijo;
	}

	public String escanerNubeErrorRespuestaJson(String proveedor) {
		return proveedor + " returned an invalid JSON response.";
	}

	public String escanerNubeErrorTiempoEspera(String proveedor) {
		return "The analysis timeout for " + proveedor + " expired.";
	}

	public String escanerNubeErrorIdAnalisis() {
		return "The provider did not return an analysis ID.";
	}

	public String escanerNubeErrorUrlSubidaVirusTotal() {
		return "VirusTotal did not return a URL for uploading the large file.";
	}

	public String escanerNubeErrorUrlSubidaNoSegura() {
		return "The provider returned an upload URL that does not use HTTPS.";
	}

	public String escanerNubeErrorDesconocido() {
		return "An unknown error occurred during the analysis.";
	}

	public String escanerNubeColProveedor() {
		return "Provider";
	}

	public String escanerNubeColArchivo() {
		return "File";
	}

	public String escanerNubeColEstado() {
		return "Status";
	}

	public String escanerNubeColDetecciones() {
		return "Detections";
	}

	public String escanerNubeColMotores() {
		return "Engines";
	}

	public String escanerNubeColSha256() {
		return "SHA-256";
	}

	public String escanerNubeColDetalle() {
		return "Detail";
	}

	public String escanerNubeColorFondo() {
		return "Cloud Scanner: background colour";
	}

	public String escanerNubeColorPanel() {
		return "Cloud Scanner: panel colour";
	}

	public String escanerNubeColorPanelClaro() {
		return "Cloud Scanner: light panel colour";
	}

	public String escanerNubeColorTexto() {
		return "Cloud Scanner: text colour";
	}

	public String escanerNubeColorTextoSecundario() {
		return "Cloud Scanner: secondary text colour";
	}

	public String escanerNubeColorCampo() {
		return "Cloud Scanner: field colour";
	}

	public String escanerNubeColorCampoTexto() {
		return "Cloud Scanner: field text colour";
	}

	public String escanerNubeColorVirusTotal() {
		return "Cloud Scanner: VirusTotal accent";
	}

	public String escanerNubeColorMetaDefender() {
		return "Cloud Scanner: MetaDefender accent";
	}

	public String escanerNubeColorAmbos() {
		return "Cloud Scanner: combined accent";
	}

	public String escanerNubeColorAdvertencia() {
		return "Cloud Scanner: warning colour";
	}

	public String escanerNubeColorTabla() {
		return "Cloud Scanner: table colour";
	}

	public String escanerNubeColorTablaTexto() {
		return "Cloud Scanner: table text colour";
	}

	public String escanerNubeColorSeleccion() {
		return "Cloud Scanner: selection colour";
	}

	public String escanerNubeColorSeleccionTexto() {
		return "Cloud Scanner: selected text colour";
	}

	public String escanerNubeColorBorde() {
		return "Cloud Scanner: border colour";
	}

	@Override
	public String controlJVMDisponible() {
		return "The local JVM diagnostic channel is available.";
	}

	@Override
	public String controlJVMGcAceptado() {
		return "The JVM received the garbage collection request. System.gc() is a best-effort request and the JVM may decide how much work to perform.";
	}

	@Override
	public String controlJVMHeapDumpCreado(String ruta) {
		return "The heap dump was created at:\n" + ruta;
	}

	@Override
	public String controlJVMCrashAceptado() {
		return "The JVM accepted the diagnostic crash request. The process will close and HotSpot will attempt to create an hs_err_pid file.";
	}

	@Override
	public String controlJVMNoDisponible() {
		return "Could not connect to the local diagnostic channel of the observed JVM. The function is only available when CrashDetector is loaded within the game process.";
	}

	@Override
	public String controlJVMNoAutorizado() {
		return "The JVM rejected the diagnostic request because the local token is invalid.";
	}

	@Override
	public String controlJVMError(String detalle) {
		return detalle == null || detalle.trim().isEmpty() ? "The JVM diagnostic operation failed."
				: "The JVM diagnostic operation failed:\n" + detalle;
	}

	@Override
	public String consolaCrearHsErr() {
		return "Trigger crash and create hs_err";
	}

	@Override
	public String consolaEjecutarGc() {
		return "Request garbage collection";
	}

	@Override
	public String consolaHeapDump() {
		return "Heap dump";
	}

	@Override
	public String consolaBajar() {
		return "Go to end of console";
	}

	@Override
	public String consolaCompartirLogs() {
		return "Share logs";
	}

	@Override
	public String consolaDetenerProceso() {
		return "Stop process";
	}

	@Override
	public String consolaAdvertenciaCrashHsErr() {
		return "This operation will deliberately cause a fatal native error in the game's JVM. The process will terminate immediately and any unsaved progress will be lost. HotSpot will attempt to write an hs_err_pid file in the working directory or temporary folder. Continue?";
	}

	@Override
	public String consolaGenerarHeapDump() {
		return "Generate heap dump";
	}

	@Override
	public String consolaAbrirVisorHeapDump() {
		return "Open heap dump viewer";
	}

	@Override
	public String consolaHeapDumpAccion() {
		return "You can create a heap dump of the observed JVM or open the viewer to import an existing one.";
	}

	@Override
	public String consolaAdvertenciaHeapDump() {
		return "A heap dump can be very large and may pause the game while writing. It may also contain sensitive information present in memory, including usernames, paths, messages, addresses, keys, passwords, or access tokens. Save and share the file with care.";
	}

	@Override
	public String consolaHeapDumpSoloVivos() {
		return "Include only live and reachable objects";
	}

	@Override
	public String consolaGuardarHeapDump() {
		return "Save heap dump";
	}

	@Override
	public String consolaHeapDumpSobrescribir(String ruta) {
		return "The file already exists and HotSpot cannot overwrite it:\n" + ruta
				+ "\n\nDelete it before creating the new heap dump?";
	}

	@Override
	public String consolaHeapDumpAbrirDespues() {
		return "The heap dump is complete. Open it now in the viewer?";
	}

	@Override
	public String consolaDiagnosticoJVM() {
		return "JVM Diagnostics";
	}

	@Override
	public String heapVisorTitulo() {
		return "Heap Dump Viewer";
	}

	@Override
	public String heapVisorDescripcion() {
		return "Import an HPROF file to see which classes, packages, and mods occupy the most estimated shallow memory. Quick analysis does not calculate retained size or a dominator tree, but allows locating large consumers without loading every object from the dump into memory.";
	}

	@Override
	public String heapVisorAyudaArbol() {
		return "The classes tab sorts types by estimated shallow memory. The mods and packages tab allows expanding several levels: JAR or library, package, and class. Classes are related to the JARs in the last mods folder when the identification option is enabled.";
	}

	@Override
	public String heapVisorSeleccionarArchivo() {
		return "Select HPROF heap dump";
	}

	@Override
	public String heapVisorAnalisisEnCurso() {
		return "There is already a heap dump analysis in progress.";
	}

	@Override
	public String heapVisorArchivoNoValido() {
		return "The selected file does not exist or cannot be read.";
	}

	@Override
	public String heapVisorAnalizando(String archivo) {
		return "Analysing " + archivo + "...";
	}

	@Override
	public String heapVisorProgreso(int porcentaje, String detalle) {
		return "Analysing heap dump: " + porcentaje + "% — " + detalle;
	}

	@Override
	public String heapVisorListo(String memoria, long objetos) {
		return "Ready: " + memoria + " estimated shallow in " + objetos + " objects or arrays.";
	}

	@Override
	public String heapVisorCancelado() {
		return "Analysis cancelled.";
	}

	@Override
	public String heapVisorError() {
		return "The heap dump analysis failed.";
	}

	@Override
	public String heapVisorErrorDetalle(String detalle) {
		return "Could not analyse the heap dump:\n" + detalle;
	}

	@Override
	public String heapVisorRaiz() {
		return "Heap";
	}

	@Override
	public String heapVisorSinMod() {
		return "No mod identified";
	}

	@Override
	public String heapVisorImportar() {
		return "Import HPROF";
	}

	@Override
	public String heapVisorCancelar() {
		return "Cancel analysis";
	}

	@Override
	public String heapVisorExpandir() {
		return "Expand up to 4 levels";
	}

	@Override
	public String heapVisorContraer() {
		return "Collapse all";
	}

	@Override
	public String heapVisorIdentificarMods() {
		return "Relate classes to mod JARs";
	}

	@Override
	public String heapVisorPestanaClases() {
		return "Classes";
	}

	@Override
	public String heapVisorPestanaMods() {
		return "Mods and packages";
	}

	@Override
	public String heapVisorColClase() {
		return "Class";
	}

	@Override
	public String heapVisorColMod() {
		return "Mod or library";
	}

	@Override
	public String heapVisorColInstancias() {
		return "Instances";
	}

	@Override
	public String heapVisorColMemoria() {
		return "Estimated bytes";
	}

	@Override
	public String heapVisorColPorcentaje() {
		return "Percentage";
	}

	@Override
	public String heapVisorDetalleNodo(long instancias, String memoria) {
		return instancias + " instances — " + memoria;
	}

	@Override
	public String heapVisorImagenAlternativa() {
		return "Iran selection";
	}

	@Override
	public String heapVisorColorTextoClaro() {
		return "Heap viewer light text";
	}

	@Override
	public String heapVisorColorVerde() {
		return "Heap viewer green";
	}

	@Override
	public String heapVisorColorRojo() {
		return "Heap viewer red";
	}

	@Override
	public String heapVisorColorTabla() {
		return "Heap viewer table background";
	}

	@Override
	public String heapVisorColorSeleccion() {
		return "Heap viewer selection";
	}

	@Override
	public String heapVisorColorBorde() {
		return "Heap viewer border";
	}

	@Override
	public String heapVisorGrupoMinecraft() {
		return "Minecraft";
	}

	@Override
	public String heapVisorGrupoForge() {
		return "Minecraft Forge";
	}

	@Override
	public String heapVisorGrupoFabric() {
		return "Fabric";
	}

	@Override
	public String heapVisorGrupoLwjgl() {
		return "LWJGL";
	}

	@Override
	public String heapVisorGrupoJava() {
		return "Java";
	}

	@Override
	public String heapVisorGrupoArreglos() {
		return "Arrays";
	}

	@Override
	public String heapVisorClaseDesconocida() {
		return "Unknown class";
	}

	@Override
	public String heapVisorClaseId(String idHexadecimal) {
		return "Class 0x" + idHexadecimal;
	}

	@Override
	public String heapVisorTipoPrimitivoDesconocido() {
		return "Unknown primitive";
	}

	@Override
	public String consolaCancelar() {
		return "Cancel";
	}

	@Override
	public String bittorrentActualizar() {
		return "Update";
	}

	@Override
	public String bittorrentArchivoCompartirDebeSerZip() {
		return "BitTorrent only supports the ZIP file exported by the instance sharing function.";
	}

	@Override
	public String bittorrentArchivoCompartirNoValido() {
		return "The file attempted to be shared does not exist or cannot be read.";
	}

	@Override
	public String bittorrentArchivoTorrent() {
		return ".torrent file";
	}

	@Override
	public String bittorrentArchivoTorrentSalida() {
		return "Save .torrent as";
	}

	@Override
	public String bittorrentColDescargado() {
		return "Downloaded";
	}

	@Override
	public String bittorrentColEstado() {
		return "Status";
	}

	@Override
	public String bittorrentColNombre() {
		return "Name";
	}

	@Override
	public String bittorrentColPares() {
		return "Peers";
	}

	@Override
	public String bittorrentColProgreso() {
		return "Progress";
	}

	@Override
	public String bittorrentColSubido() {
		return "Uploaded";
	}

	@Override
	public String bittorrentColTipo() {
		return "Type";
	}

	@Override
	public String bittorrentColorAcento() {
		return "BitTorrent client accent";
	}

	@Override
	public String bittorrentColorAcentoSecundario() {
		return "BitTorrent client secondary accent";
	}

	@Override
	public String bittorrentColorBorde() {
		return "BitTorrent client border";
	}

	@Override
	public String bittorrentColorFondo() {
		return "BitTorrent client background";
	}

	@Override
	public String bittorrentColorPanel() {
		return "BitTorrent client panel";
	}

	@Override
	public String bittorrentColorPanelClaro() {
		return "BitTorrent client light panel";
	}

	@Override
	public String bittorrentColorSeleccion() {
		return "BitTorrent client selection";
	}

	@Override
	public String bittorrentColorTexto() {
		return "BitTorrent client light text";
	}

	@Override
	public String bittorrentColorTextoOscuro() {
		return "BitTorrent client dark text";
	}

	@Override
	public String bittorrentComentarioTorrent() {
		return "File shared for diagnosis and technical support via CrashDetector.";
	}

	@Override
	public String bittorrentConfiguracionGuardada() {
		return "BitTorrent configuration saved. Port, DHT, PEX, and local discovery changes will apply to a new runtime after restarting the application.";
	}

	@Override
	public String bittorrentConfirmarPrivacidad() {
		return "I understand the privacy warning and authorise this P2P transfer.";
	}

	@Override
	public String bittorrentCopiarMagnet() {
		return "Copy magnet";
	}

	@Override
	public String bittorrentCrearCompartir() {
		return "Create .torrent and start sharing";
	}

	@Override
	public String bittorrentDebeAceptarPrivacidad() {
		return "You must read and accept the privacy warning before starting a BitTorrent transfer.";
	}

	@Override
	public String bittorrentDestino() {
		return "Download folder";
	}

	@Override
	public String bittorrentDestinoNoValido() {
		return "Select a valid and writable download folder.";
	}

	@Override
	public String bittorrentDetenerSeleccionada() {
		return "Stop selected transfer";
	}

	@Override
	public String bittorrentElegirDestino() {
		return "Select download folder";
	}

	@Override
	public String bittorrentElegirOrigen() {
		return "Select file or folder to share";
	}

	@Override
	public String bittorrentElegirTorrent() {
		return "Select .torrent file";
	}

	@Override
	public String bittorrentErrorCrearComparticion() {
		return "Could not create or start BitTorrent sharing.";
	}

	@Override
	public String bittorrentErrorDetalle(String detalle) {
		return "Could not complete BitTorrent operation:\n" + detalle;
	}

	@Override
	public String bittorrentEstadoCompartiendo() {
		return "Sharing";
	}

	@Override
	public String bittorrentEstadoDescargando() {
		return "Downloading";
	}

	@Override
	public String bittorrentEstadoDetenido() {
		return "Stopped";
	}

	@Override
	public String bittorrentEstadoError() {
		return "Error";
	}

	@Override
	public String bittorrentEstadoIniciando() {
		return "Starting";
	}

	@Override
	public String bittorrentEtiquetaTipo() {
		return "BitTorrent";
	}

	@Override
	public String bittorrentExaminar() {
		return "Browse...";
	}

	@Override
	public String bittorrentFaltaTorrentOMagnet() {
		return "Paste a magnet or select a .torrent file.";
	}

	@Override
	public String bittorrentGuardarConfiguracion() {
		return "Save trackers and options";
	}

	@Override
	public String bittorrentGuardarTorrent() {
		return "Save .torrent file";
	}

	@Override
	public String bittorrentHilosHash() {
		return "Verification threads";
	}

	@Override
	public String bittorrentImagenAlternativa() {
		return "Holostars English";
	}

	@Override
	public String bittorrentIniciarDescarga() {
		return "Start download";
	}

	@Override
	public String bittorrentMagnet() {
		return "Magnet";
	}

	@Override
	public String bittorrentMagnetCopiado() {
		return "The magnet has been copied to the clipboard.";
	}

	@Override
	public String bittorrentMagnetNoValido() {
		return "The magnet is invalid or does not contain a BitTorrent info-hash.";
	}

	@Override
	public String bittorrentOrigen() {
		return "Source file or folder";
	}

	@Override
	public String bittorrentOrigenNoValido() {
		return "Select a valid source file or folder.";
	}

	@Override
	public String bittorrentOrigenVacio() {
		return "The selected file or folder contains no data to share.";
	}

	@Override
	public String bittorrentPestanaAbrir() {
		return "Open .torrent or magnet";
	}

	@Override
	public String bittorrentPestanaConfiguracion() {
		return "Privacy and trackers";
	}

	@Override
	public String bittorrentPestanaCrear() {
		return "Create and share";
	}

	@Override
	public String bittorrentPestanaTransferencias() {
		return "Transfers";
	}

	@Override
	public String bittorrentPrivacidadAdvertencia() {
		return "PRIVACY WARNING: BitTorrent is a peer-to-peer network and not a private end-to-end upload. Your public IP address is visible to configured trackers and to peers participating in the transfer. File and folder names, sizes, and .torrent structure may be visible to anyone receiving the .torrent or magnet. This dependency-free version uses only the trackers you configure; it does not enable DHT, PEX, or local discovery. Review content before sharing and delete access tokens, passwords, cookies, keys, sessions, personal data, and sensitive logs. Share the magnet or .torrent only with authorised support and keep the application open while you are the sole seeder.";
	}

	@Override
	public String bittorrentPrivacidadTitulo() {
		return "BitTorrent Privacy";
	}

	@Override
	public String bittorrentPuerto() {
		return "BitTorrent port";
	}

	@Override
	public String bittorrentSeguirCompartiendo() {
		return "Continue sharing after download completes";
	}

	@Override
	public String bittorrentSobrescribirTorrent(String ruta) {
		return "The .torrent file already exists:\n" + ruta + "\n\nOverwrite it?";
	}

	@Override
	public String bittorrentTipoDescarga() {
		return "Download";
	}

	@Override
	public String bittorrentTipoSemilla() {
		return "Seed";
	}

	@Override
	public String bittorrentTitulo() {
		return "BitTorrent Client — Holostars EN";
	}

	@Override
	public String bittorrentTorrentCreado(String ruta) {
		return "The .torrent file was created and seeding started:\n" + ruta
				+ "\n\nKeep CrashDetector open until support finishes downloading.";
	}

	@Override
	public String bittorrentTorrentNoValido() {
		return "The .torrent file does not contain valid bencode.";
	}

	@Override
	public String bittorrentTorrentSinInfo() {
		return "The .torrent file does not contain the required info dictionary.";
	}

	@Override
	public String bittorrentTrackerNoValido(String tracker) {
		return "Invalid tracker: " + tracker + "\nOnly http, https, or udp URLs are accepted.";
	}

	@Override
	public String bittorrentTrackers() {
		return "Trackers, one per line";
	}

	@Override
	public String bittorrentTrackersConfig() {
		return "Custom BitTorrent trackers";
	}

	@Override
	public String bittorrentTransferenciaIniciada() {
		return "The BitTorrent transfer has been initiated.";
	}

	@Override
	public String bittorrentUsarDht() {
		return "Use DHT and public routers to find peers";
	}

	@Override
	public String bittorrentUsarLsd() {
		return "Use local peer discovery on the LAN network";
	}

	@Override
	public String bittorrentUsarPex() {
		return "Allow peer exchange between clients";
	}

	@Override
	public String bittorrentSinTrackersNiDht() {
		return "Configure at least one HTTP, HTTPS, or UDP tracker before creating or opening a magnet-based BitTorrent share.";
	}

	@Override
	public String bittorrentNombreTorrentPorDefecto() {
		return "torrent";
	}

	@Override
	public String bittorrentNombreArchivoPorDefecto() {
		return "file";
	}

	@Override
	public String gitAvanzadoTipo() {
		return "Advanced Git client";
	}

	@Override
	public String jgitAbrirClienteAvanzado() {
		return "Open advanced Git client";
	}

	@Override
	public String gitAvanzadoTitulo() {
		return "Advanced Git client — Wendy Mizumi: Lost Media";
	}

	@Override
	public String gitAvanzadoSerieLostMedia() {
		return "Wendy Mizumi — Lost Media / current repository archive";
	}

	@Override
	public String gitAvanzadoRepositorio() {
		return "Repository";
	}

	@Override
	public String gitAvanzadoRama() {
		return "Branch";
	}

	@Override
	public String gitAvanzadoActualizar() {
		return "Refresh";
	}

	@Override
	public String gitAvanzadoFetch() {
		return "Fetch";
	}

	@Override
	public String gitAvanzadoPull() {
		return "Pull";
	}

	@Override
	public String gitAvanzadoPush() {
		return "Push";
	}

	@Override
	public String gitAvanzadoNuevaRama() {
		return "New branch";
	}

	@Override
	public String gitAvanzadoHistorial() {
		return "Commit history";
	}

	@Override
	public String gitAvanzadoNoPreparados() {
		return "Unstaged changes";
	}

	@Override
	public String gitAvanzadoPreparados() {
		return "Staged changes";
	}

	@Override
	public String gitAvanzadoPrepararSeleccion() {
		return "Stage selected";
	}

	@Override
	public String gitAvanzadoPrepararTodo() {
		return "Stage all";
	}

	@Override
	public String gitAvanzadoQuitarSeleccion() {
		return "Unstage selected";
	}

	@Override
	public String gitAvanzadoQuitarTodo() {
		return "Unstage all";
	}

	@Override
	public String gitAvanzadoVerDiff() {
		return "View diff";
	}

	@Override
	public String gitAvanzadoVerBlame() {
		return "View blame";
	}

	@Override
	public String gitAvanzadoMensajeCommit() {
		return "Commit message";
	}

	@Override
	public String gitAvanzadoCommit() {
		return "Create commit";
	}

	@Override
	public String gitAvanzadoDiff() {
		return "Diff";
	}

	@Override
	public String gitAvanzadoBlame() {
		return "Blame";
	}

	@Override
	public String gitAvanzadoActividad() {
		return "Activity";
	}

	@Override
	public String gitAvanzadoActualizando() {
		return "Refreshing the current repository...";
	}

	@Override
	public String gitAvanzadoJGitNoDisponible() {
		return "JGit is not available. Install the dependencies from the normal Git GUI and restart the application.";
	}

	@Override
	public String gitAvanzadoRepositorioRequerido() {
		return "The advanced client can only be opened after creating the current instance repository from the normal Git GUI.";
	}

	@Override
	public String gitAvanzadoEstadoResumen(int noPreparados, int preparados, int commits) {
		return "Unstaged: " + noPreparados + " | Staged: " + preparados + " | Commits shown: " + commits;
	}

	@Override
	public String gitAvanzadoMensajeRequerido() {
		return "Enter a commit message.";
	}

	@Override
	public String gitAvanzadoNombreNuevaRama() {
		return "New branch name:";
	}

	@Override
	public String gitAvanzadoConfirmarCambioRama(String rama) {
		return "Switch to branch '" + rama + "'? Local changes must be compatible with the branch switch.";
	}

	@Override
	public String gitAvanzadoErrorOperacion() {
		return "The Git operation could not be completed. Check the Activity tab and the CrashDetector log.";
	}

	@Override
	public String gitAvanzadoOperacionCompletada() {
		return "Operation completed.";
	}

	@Override
	public String gitAvanzadoOperacionFallida() {
		return "The operation failed.";
	}

	@Override
	public String gitAvanzadoActividadActualizado() {
		return "Status and history refreshed.";
	}

	@Override
	public String gitAvanzadoActividadFetch() {
		return "Fetching remote references...";
	}

	@Override
	public String gitAvanzadoActividadPull() {
		return "Downloading and integrating changes...";
	}

	@Override
	public String gitAvanzadoActividadPush() {
		return "Pushing commits to the remote...";
	}

	@Override
	public String gitAvanzadoActividadPreparar() {
		return "Staging selected files...";
	}

	@Override
	public String gitAvanzadoActividadPrepararTodo() {
		return "Staging all changes...";
	}

	@Override
	public String gitAvanzadoActividadQuitarPreparacion() {
		return "Unstaging selected files...";
	}

	@Override
	public String gitAvanzadoActividadQuitarTodo() {
		return "Clearing the staging area...";
	}

	@Override
	public String gitAvanzadoActividadCommit() {
		return "Creating commit...";
	}

	@Override
	public String gitAvanzadoActividadCrearRama(String rama) {
		return "Creating and switching to branch '" + rama + "'...";
	}

	@Override
	public String gitAvanzadoActividadCambiarRama(String rama) {
		return "Switching to branch '" + rama + "'...";
	}

	@Override
	public String gitAvanzadoColEstado() {
		return "Status";
	}

	@Override
	public String gitAvanzadoColRuta() {
		return "Path";
	}

	@Override
	public String gitAvanzadoColHash() {
		return "Hash";
	}

	@Override
	public String gitAvanzadoColFecha() {
		return "Date";
	}

	@Override
	public String gitAvanzadoColAutor() {
		return "Author";
	}

	@Override
	public String gitAvanzadoColMensaje() {
		return "Message";
	}

	@Override
	public String gitAvanzadoEstadoAgregado() {
		return "Added";
	}

	@Override
	public String gitAvanzadoEstadoModificado() {
		return "Modified";
	}

	@Override
	public String gitAvanzadoEstadoEliminado() {
		return "Deleted";
	}

	@Override
	public String gitAvanzadoEstadoNoRastreado() {
		return "Untracked";
	}

	@Override
	public String gitAvanzadoEstadoConflicto() {
		return "Conflict";
	}

	@Override
	public String gitAvanzadoEstadoRenombrado() {
		return "Renamed";
	}

	@Override
	public String gitAvanzadoWendyImagenAlternativa() {
		return "Wendy Mizumi — Lost Media";
	}

	@Override
	public String gitAvanzadoColorFondo() {
		return "Advanced Git — Lost Media background";
	}

	@Override
	public String gitAvanzadoColorPanel() {
		return "Advanced Git — panel";
	}

	@Override
	public String gitAvanzadoColorPanelSecundario() {
		return "Advanced Git — secondary panel";
	}

	@Override
	public String gitAvanzadoColorTexto() {
		return "Advanced Git — text";
	}

	@Override
	public String gitAvanzadoColorTextoSuave() {
		return "Advanced Git — muted text";
	}

	@Override
	public String gitAvanzadoColorAzul() {
		return "Advanced Git — archive blue";
	}

	@Override
	public String gitAvanzadoColorRosa() {
		return "Advanced Git — ribbon pink";
	}

	@Override
	public String gitAvanzadoColorBorde() {
		return "Advanced Git — border";
	}

	@Override
	public String gitAvanzadoColorTabla() {
		return "Advanced Git — table";
	}

	@Override
	public String gitAvanzadoColorSeleccion() {
		return "Advanced Git — selection";
	}

	@Override
	public String gitAvanzadoColorDiff() {
		return "Advanced Git — diff background";
	}

	@Override
	public String gitAvanzadoColorBoton() {
		return "Advanced Git — button";
	}

	@Override
	public String transferidorClasesTitulo() {
		return "Class transferer — Eon of Stars";
	}

	@Override
	public String transferidorClasesDescripcion() {
		return "Enter the name of a class loaded in the observed process using dots or slashes. CrashDetector will request its current bytes from the JVM, and the Finder will use them before the bytes from the JAR. These copies exist only in memory and are removed automatically when the process changes.";
	}

	@Override
	public String transferidorClasesNombreClase() {
		return "Class name";
	}

	@Override
	public String transferidorClasesTransferir() {
		return "Transfer class";
	}

	@Override
	public String transferidorClasesLimpiar() {
		return "Clear transferred classes";
	}

	@Override
	public String transferidorClasesSolicitando(String nombreClase) {
		return "Requesting " + nombreClase + " from the observed JVM...";
	}

	@Override
	public String transferidorClasesExito(String nombreClase, int bytes) {
		return "Class transferred: " + nombreClase + " (" + bytes + " bytes).";
	}

	@Override
	public String transferidorClasesError(String detalle) {
		return "The class could not be transferred: " + detalle;
	}

	@Override
	public String consolaAbrirTransferidorClases() {
		return "Open class transferer";
	}

	@Override
	public String generadorParchesTitulo() {
		return "Patch generator — JKT48V";
	}

	@Override
	public String generadorParchesBotonSidebar() {
		return "Patch generator";
	}

	@Override
	public String generadorParchesDescripcion() {
		return "Creates a Java project for a CrashDetector extension, lets an AI edit the patch through MCP, and compiles the JAR with the current classpath.";
	}

	@Override
	public String generadorParchesDirectorio() {
		return "Project folder";
	}

	@Override
	public String generadorParchesNombre() {
		return "Project name";
	}

	@Override
	public String generadorParchesPaquete() {
		return "Base package";
	}

	@Override
	public String generadorParchesClaseObjetivo() {
		return "Target class";
	}

	@Override
	public String generadorParchesJdk() {
		return "JDK path";
	}

	@Override
	public String generadorParchesSeleccionar() {
		return "Select…";
	}

	@Override
	public String generadorParchesDescargarRedHat() {
		return "Download Red Hat JDK";
	}

	@Override
	public String generadorParchesDescargarTribble() {
		return "Download Tribble/Tribblix JDK";
	}

	@Override
	public String generadorParchesCrear() {
		return "Create project";
	}

	@Override
	public String generadorParchesCompilar() {
		return "Compile JAR";
	}

	@Override
	public String generadorParchesAbrirCarpeta() {
		return "Open folder";
	}

	@Override
	public String generadorParchesListo() {
		return "Ready.";
	}

	@Override
	public String generadorParchesCreando() {
		return "Creating the project…";
	}

	@Override
	public String generadorParchesCompilando() {
		return "Compiling the project…";
	}

	@Override
	public String generadorParchesCreado(String ruta) {
		return "Project created at: " + ruta;
	}

	@Override
	public String generadorParchesCompilado(String ruta) {
		return "JAR compiled at: " + ruta;
	}

	@Override
	public String generadorParchesError(String detalle) {
		return "Error: " + detalle;
	}

	@Override
	public String generadorParchesJdkInvalido() {
		return "The selected path does not contain a valid JDK with javac.";
	}

	@Override
	public String generadorParchesMcpInstruccion() {
		return "After creating the project, go to AI > MCP and start the MCP server so the AI can read, edit and compile the patch.";
	}

	@Override
	public String generadorParchesSeleccionarDirectorioTitulo() {
		return "Select project folder";
	}

	@Override
	public String generadorParchesSeleccionarJdkTitulo() {
		return "Select JDK";
	}

	@Override
	public String generadorParchesProyectoExiste() {
		return "The folder is already a patch project. Update the template files?";
	}

	@Override
	public String generadorParchesDescargaAbierta() {
		return "The JDK download page was opened.";
	}

	/* ======================== Mail reader ======================== */

	@Override
	public String lectorCorreoTipo() {
		return "Mail reader";
	}

	@Override
	public String correoTitulo() {
		return "Netscape Mail Reader";
	}

	@Override
	public String correoAgregarCuenta() {
		return "Add account";
	}

	@Override
	public String correoEditarCuenta() {
		return "Edit account";
	}

	@Override
	public String correoEliminarCuenta() {
		return "Delete account";
	}

	@Override
	public String correoActualizar() {
		return "Update";
	}

	@Override
	public String correoActualizarTodas() {
		return "Update all";
	}

	@Override
	public String correoCerrar() {
		return "Close and lock";
	}

	@Override
	public String correoDescargarDependencias() {
		return "Download mail dependencies";
	}

	@Override
	public String correoEstadoDependenciasCargadas(String diagnostico) {
		return "Mail dependencies detected [" + diagnostico + "]";
	}

	@Override
	public String correoEstadoDependenciasNoCargadas(String diagnostico) {
		return "Mail dependencies not loaded [" + diagnostico
				+ "]. Download them and restart CrashDetector if they still do not appear.";
	}

	@Override
	public String correoDependenciasDescargadasReiniciar() {
		return "Mail dependencies downloaded. If they still do not appear as loaded, restart CrashDetector.";
	}

	@Override
	public String correoErrorDescargandoDependencias(String error) {
		return "Could not download mail dependencies: " + error;
	}

	@Override
	public String correoBuscar() {
		return "Search:";
	}

	@Override
	public String correoBuscarAyuda() {
		return "Searches in sender, recipients, subject, and encrypted local content.";
	}

	@Override
	public String correoCuentas() {
		return "Accounts";
	}

	@Override
	public String correoCuentaServidor(String usuario, String servidor) {
		return usuario + " @ " + servidor;
	}

	@Override
	public String correoMensajes() {
		return "Messages";
	}

	@Override
	public String correoContenido() {
		return "Text content";
	}

	@Override
	public String correoCitas() {
		return "Zawinski's Law";
	}

	@Override
	public String correoDe() {
		return "From:";
	}

	@Override
	public String correoPara() {
		return "To:";
	}

	@Override
	public String correoAsunto() {
		return "Subject:";
	}

	@Override
	public String correoFecha() {
		return "Date:";
	}

	@Override
	public String correoColumnaEstado() {
		return "Status";
	}

	@Override
	public String correoColumnaDe() {
		return "From";
	}

	@Override
	public String correoColumnaAsunto() {
		return "Subject";
	}

	@Override
	public String correoColumnaFecha() {
		return "Date";
	}

	@Override
	public String correoLeido() {
		return "Read";
	}

	@Override
	public String correoNoLeido() {
		return "New";
	}

	@Override
	public String correoSeleccioneMensaje() {
		return "Select a message to read it.";
	}

	@Override
	public String correoEstadoListo() {
		return "Vault unlocked. Ready.";
	}

	@Override
	public String correoSinCuentas() {
		return "No accounts configured.";
	}

	@Override
	public String correoConectando(String cuenta) {
		return "Connecting securely to " + cuenta + "…";
	}

	@Override
	public String correoMensajesActualizados(int cantidad) {
		return "Update complete: " + cantidad + " messages read from the server.";
	}

	@Override
	public String correoCuentaGuardada() {
		return "Account and cache saved to the encrypted vault.";
	}

	@Override
	public String correoAdvertenciaPrivacidad() {
		return "Privacy and security warning: mail may contain personal data, secrets, malicious links, and tracking content. This reader does not load remote HTML and encrypts the cache and credentials, but messages and passwords exist decrypted in memory while the vault is open. Use a unique vault password and, when the provider allows, an app password instead of your main password. This initial implementation does not perform the interactive OAuth flow. Backups, swap, memory dumps, or a compromised machine may still expose data.";
	}

	@Override
	public String correoCitaUno() {
		return "Every program attempts to expand until it can read mail. Those programs which cannot so expand are replaced by ones which can. -jwz";
	}

	@Override
	public String correoCitaDos() {
		return "My point was not about copycats, it was about platformization. Apps that you \"live in\" all day have pressure to become everything and do everything. An app for editing text becomes an IDE, then an OS. An app for displaying hypertext documents becomes a mail reader, then an OS.-jwz";
	}

	@Override
	public String correoClaveBoveda() {
		return "Vault password:";
	}

	@Override
	public String correoConfirmarClave() {
		return "Confirm password:";
	}

	@Override
	public String correoCrearBovedaTitulo() {
		return "Create encrypted mail vault";
	}

	@Override
	public String correoDesbloquearBovedaTitulo() {
		return "Unlock mail vault";
	}

	@Override
	public String correoClaveCorta() {
		return "The vault password must be at least 12 characters long.";
	}

	@Override
	public String correoClavesNoCoinciden() {
		return "The vault passwords do not match.";
	}

	@Override
	public String correoClaveBovedaIncorrecta() {
		return "The vault password is incorrect or the file has been tampered with.";
	}

	@Override
	public String correoNombreCuenta() {
		return "Account name:";
	}

	@Override
	public String correoServidorImap() {
		return "IMAP server:";
	}

	@Override
	public String correoPuerto() {
		return "IMAPS port:";
	}

	@Override
	public String correoUsuario() {
		return "User or address:";
	}

	@Override
	public String correoSecreto() {
		return "App password:";
	}

	@Override
	public String correoSecretoAyuda() {
		return "For an existing account, leave this field empty to keep the current encrypted secret.";
	}

	@Override
	public String correoCarpeta() {
		return "IMAP folder:";
	}

	@Override
	public String correoCarpetaPredeterminada() {
		return "INBOX";
	}

	@Override
	public String correoCuentaInvalida() {
		return "The account is invalid. Complete name, server, port, user, secret, and folder.";
	}

	@Override
	public String correoPuertoInvalido() {
		return "The IMAPS port must be a number between 1 and 65535.";
	}

	@Override
	public String correoConfirmarEliminar(String cuenta) {
		return "Delete the account \"" + cuenta + "\" and all its local encrypted messages?";
	}

	@Override
	public String correoErrorTitulo() {
		return "Mail reader error";
	}

	@Override
	public String correoErrorConexion() {
		return "Could not read mail via IMAPS. Check the server, port, user, app password, and IMAP permissions.";
	}

	@Override
	public String correoErrorBoveda() {
		return "Could not open or save the encrypted mail vault.";
	}

	@Override
	public String correoColorFondo() {
		return "Mail: background colour";
	}

	@Override
	public String correoColorTexto() {
		return "Mail: text colour";
	}

	@Override
	public String correoColorCabecera() {
		return "Mail: header colour";
	}

	@Override
	public String correoColorTextoCabecera() {
		return "Mail: header text";
	}

	@Override
	public String correoColorBarra() {
		return "Mail: bar colour";
	}

	@Override
	public String correoColorBoton() {
		return "Mail: button colour";
	}

	@Override
	public String correoColorCaja() {
		return "Mail: box colour";
	}

	@Override
	public String correoColorSeleccion() {
		return "Mail: selection colour";
	}

	@Override
	public String correoColorTextoSeleccion() {
		return "Mail: selected text";
	}

	@Override
	public String correoColorAviso() {
		return "Mail: notice background";
	}

	@Override
	public String correoColorTextoAviso() {
		return "Mail: notice text";
	}

	@Override
	public String correoColorBordeClaro() {
		return "Mail: light border";
	}

	@Override
	public String correoColorBordeOscuro() {
		return "Mail: dark border";
	}

	@Override
	public String correoColorCitas() {
		return "Mail: quotes background";
	}

	// MÉTODOS AGREGADOS POR patch_idiomas_seguridad_cpu.py
	// Todas las cadenas visibles se resuelven mediante TraduccionesSeguridadCPU.

	@Override
	public String nombreVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("en", "check_meltdown");
	}

	@Override
	public String nombreVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("en", "check_spectre");
	}

	@Override
	public String desactivarVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("en", "disable_meltdown");
	}

	@Override
	public String desactivarVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("en", "disable_spectre");
	}

	@Override
	public String abrirDocumentacionOficialSeguridadCPU() {
		return TraduccionesSeguridadCPU.texto("en", "open_docs");
	}

	@Override
	public String errorComprobacionSeguridadCPU(String verificacion, String detalle) {
		return TraduccionesSeguridadCPU.texto("en", "check_error", verificacion, detalle);
	}

	@Override
	public String nombreVulnerabilidadMeltdown() {
		return "Meltdown (CVE-2017-5754)";
	}

	@Override
	public String nombreVulnerabilidadSpectre() {
		return "Spectre V1/V2 (CVE-2017-5753, CVE-2017-5715)";
	}

	@Override
	public String tituloProteccionProcesador(String vulnerabilidad) {
		return TraduccionesSeguridadCPU.texto("en", "title_protection", vulnerabilidad);
	}

	@Override
	public String etiquetaSeguridadCpuCPU() {
		return TraduccionesSeguridadCPU.texto("en", "label_cpu");
	}

	@Override
	public String etiquetaSeguridadCpuFabricante() {
		return TraduccionesSeguridadCPU.texto("en", "label_vendor");
	}

	@Override
	public String etiquetaSeguridadCpuArquitectura() {
		return TraduccionesSeguridadCPU.texto("en", "label_arch");
	}

	@Override
	public String etiquetaSeguridadCpuSistemaOperativo() {
		return TraduccionesSeguridadCPU.texto("en", "label_os");
	}

	@Override
	public String etiquetaSeguridadCpuAfectado() {
		return TraduccionesSeguridadCPU.texto("en", "label_affected");
	}

	@Override
	public String etiquetaSeguridadCpuEstadoGeneral() {
		return TraduccionesSeguridadCPU.texto("en", "label_overall");
	}

	@Override
	public String etiquetaSeguridadCpuMitigacionSO() {
		return TraduccionesSeguridadCPU.texto("en", "label_os_mitigation");
	}

	@Override
	public String etiquetaSeguridadCpuMicrocodigoFirmware() {
		return TraduccionesSeguridadCPU.texto("en", "label_microcode");
	}

	@Override
	public String etiquetaSeguridadCpuRevisionDetectada() {
		return TraduccionesSeguridadCPU.texto("en", "label_revision");
	}

	@Override
	public String etiquetaSeguridadCpuNota() {
		return TraduccionesSeguridadCPU.texto("en", "label_note");
	}

	@Override
	public String etiquetaSeguridadCpuEvidencia() {
		return TraduccionesSeguridadCPU.texto("en", "label_evidence");
	}

	@Override
	public String etiquetaSeguridadCpuAccionRecomendada() {
		return TraduccionesSeguridadCPU.texto("en", "label_action");
	}

	@Override
	public String estadoAfectacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoAfectacion("en", estado);
	}

	@Override
	public String estadoMitigacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoMitigacion("en", estado);
	}

	@Override
	public String estadoComponenteSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoComponente("en", estado);
	}

	@Override
	public String notaSeguridadCpuRegistroRemoto() {
		return TraduccionesSeguridadCPU.texto("en", "remote_note");
	}

	@Override
	public String mensajeSeguridadCPU(String clave, String... argumentos) {
		return TraduccionesSeguridadCPU.mensaje("en", clave, argumentos);
	}

	// --- Política corporativa de hardware y sistemas operativos ---

	@Override
	public String politicaHardwareTitulo() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.TITULO);
	}

	@Override
	public String politicaHardwareBotonCorporativo() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.BOTON);
	}

	@Override
	public String politicaHardwareDescripcion() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.DESCRIPCION);
	}

	@Override
	public String politicaHardwareSistemasOperativos() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.SISTEMAS);
	}

	@Override
	public String politicaHardwareProcesadores() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.PROCESADORES);
	}

	@Override
	public String politicaHardwareArquitecturas() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.ARQUITECTURAS);
	}

	@Override
	public String politicaHardwareBuscar() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.BUSCAR);
	}

	@Override
	public String politicaHardwareFamilia() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.FAMILIA);
	}

	@Override
	public String politicaHardwarePlataforma() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.PLATAFORMA);
	}

	@Override
	public String politicaHardwareSugerencia() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.SUGERENCIA);
	}

	@Override
	public String politicaHardwarePoliticaCorporativa() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.POLITICA);
	}

	@Override
	public String politicaHardwareSinRegla() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.SIN_REGLA);
	}

	@Override
	public String politicaHardwareRecomendado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.RECOMENDADO);
	}

	@Override
	public String politicaHardwareNeutral() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.NEUTRAL);
	}

	@Override
	public String politicaHardwareDesaconsejado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.DESACONSEJADO);
	}

	@Override
	public String politicaHardwareAplicarSugerencias() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.APLICAR);
	}

	@Override
	public String politicaHardwareLimpiarPolitica() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.LIMPIAR);
	}

	@Override
	public String politicaHardwareRequisitosMinimos() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.REQUISITOS);
	}

	@Override
	public String politicaHardwareRamMinima() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.RAM_MINIMA);
	}

	@Override
	public String politicaHardwareGhzMinimos() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.GHZ_MINIMOS);
	}

	@Override
	public String politicaHardwareHilosMinimos() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.HILOS_MINIMOS);
	}

	@Override
	public String politicaHardwareCeroDesactiva() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.CERO);
	}

	@Override
	public String politicaHardwareLeyenda() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.LEYENDA);
	}

	@Override
	public String politicaHardwareConfirmarSugerencias() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.CONFIRMAR_SUGERENCIAS);
	}

	@Override
	public String politicaHardwareConfirmarLimpiar() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.CONFIRMAR_LIMPIAR);
	}

	@Override
	public String politicaHardwareMostrarReglas() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.MOSTRAR_REGLAS);
	}

	@Override
	public String politicaHardwareGuardado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.GUARDADO);
	}

	@Override
	public String politicaHardwareNombreVerificacion() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.NOMBRE_VERIFICACION);
	}

	@Override
	public String politicaHardwareAdvertenciaTitulo() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.TITULO_ADVERTENCIA);
	}

	@Override
	public String politicaHardwareAdvertenciaDetalle(String detalles) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_ADVERTENCIA, detalles);
	}

	@Override
	public String politicaHardwareDetalleSO(String actual) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_SO, actual);
	}

	@Override
	public String politicaHardwareDetalleCPU(String actual) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_CPU, actual);
	}

	@Override
	public String politicaHardwareDetalleArquitectura(String actual) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_ARQUITECTURA, actual);
	}

	@Override
	public String politicaHardwareDetalleRAM(String actual, String minimo) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_RAM, actual, minimo);
	}

	@Override
	public String politicaHardwareDetalleGHz(String actual, String minimo) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_GHZ, actual, minimo);
	}

	@Override
	public String politicaHardwareDetalleHilos(String actual, String minimo) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETALLE_HILOS, actual, minimo);
	}

	@Override
	public String politicaHardwareContactoAdministrador() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.CONTACTO);
	}

	@Override
	public String politicaHardwareNoDetectado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.NO_DETECTADO);
	}

	@Override
	public String politicaHardwareDetectorActual(String sistema, String cpu, String arquitectura, String ram,
			String ghz, String hilos) {
		return TraduccionesPoliticaHardware.f(codigo(), TraduccionesPoliticaHardware.DETECTOR, sistema, cpu,
				arquitectura, ram, ghz, hilos);
	}

	@Override
	public String politicaHardwareColorFondo() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_FONDO);
	}

	@Override
	public String politicaHardwareColorPanel() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_PANEL);
	}

	@Override
	public String politicaHardwareColorTexto() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_TEXTO);
	}

	@Override
	public String politicaHardwareColorBoton() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_BOTON);
	}

	@Override
	public String politicaHardwareColorRecomendado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_RECOMENDADO);
	}

	@Override
	public String politicaHardwareColorNeutral() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_NEUTRAL);
	}

	@Override
	public String politicaHardwareColorDesaconsejado() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_DESACONSEJADO);
	}

	@Override
	public String politicaHardwareColorBorde() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_BORDE);
	}

	@Override
	public String politicaHardwareColorSeleccion() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_SELECCION);
	}

	@Override
	public String politicaHardwareColorTextoSeleccion() {
		return TraduccionesPoliticaHardware.t(codigo(), TraduccionesPoliticaHardware.COLOR_TEXTO_SELECCION);
	}

	@Override
	public String errorSistemaSonidoKB4515384() {
		return "<p><b>Windows 10 version 1903 was detected with update KB4515384 and without the known correction. KB4515384 can cause audio in some games to sound quieter, different, or to have missing channels. Microsoft corrected this problem in KB4517211. Install a later Windows cumulative update before changing mods or audio drivers.</b></p>";
	}

	// IDIOMA_GUI_SIEMPRE_ENCIMA_INICIO
	@Override
	public String guiPrincipalSiempreEncima() {
		return "Keep the main window always on top";
	}
	// IDIOMA_GUI_SIEMPRE_ENCIMA_FIN

	// CD_BINARY_SEARCH_TRANSLATIONS

	@Override
	public String busquedaBinariaModsBotonLateral() {
		return "Binary mod search";
	}

	@Override
	public String busquedaBinariaModsTitulo() {
		return "Binary mod search — Anya Nyabyss";
	}

	@Override
	public String busquedaBinariaModsDescripcion() {
		return "Temporarily disables approximately half of the mods, relaunches the game with CDLauncher, and narrows the suspect set from the result of each test.";
	}

	@Override
	public String busquedaBinariaModsAdvertenciaVariosMods() {
		return "Important: this search assumes that one mod causes the problem. It is not reliable when two or more mods cause it independently, or when the failure depends on an interaction between several mods.";
	}

	@Override
	public String busquedaBinariaModsProteccionDependencias() {
		return "Dependency protection: when a dependency is disabled, its dependants are disabled as well. No mod left enabled will lose a detected dependency.";
	}

	@Override
	public String busquedaBinariaModsIniciar() {
		return "Start search";
	}

	@Override
	public String busquedaBinariaModsProblemaPersiste() {
		return "The problem persists";
	}

	@Override
	public String busquedaBinariaModsProblemaDesaparecio() {
		return "The problem disappeared";
	}

	@Override
	public String busquedaBinariaModsRestaurar() {
		return "Restore all mods";
	}

	@Override
	public String busquedaBinariaModsCandidatos() {
		return "Candidate mods";
	}

	@Override
	public String busquedaBinariaModsDesactivados() {
		return "Mods disabled for this test";
	}

	@Override
	public String busquedaBinariaModsHistorial() {
		return "Test history";
	}

	@Override
	public String busquedaBinariaModsEstado(String clave, int ronda, int candidatos, int desactivados, String detalle) {
		if (clave == null)
			return detalle == null ? "" : detalle;
		switch (clave) {
		case "sin_sesion":
			return "No search is active.";
		case "recuperacion":
			return "An interrupted session exists. Restore the mods before continuing.";
		case "escaneando":
			return "Analysing mods and dependencies…";
		case "juego_activo":
			return "A relaunched game is already running.";
		case "restaurando":
			return "Restoring the mods…";
		case "preparando":
			return "Preparing round " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "lanzando":
			return "Relaunching the game for round " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "juego":
			return "Game running for round " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "esperando":
			return "The game has ended. State whether the problem persisted or disappeared.";
		case "ronda_persiste":
			return "Round marked: the problem persists.";
		case "ronda_desaparece":
			return "Round marked: the problem disappeared.";
		case "restaurado":
			return "All mods were restored.";
		case "sin_mods":
			return "At least two active mods are required.";
		case "sin_division":
			return "The remaining set cannot be divided without breaking detected dependencies.";
		case "inconsistente":
			return "The results are inconsistent. This commonly means multiple causes or an interaction between mods.";
		default:
			return detalle == null ? "" : detalle;
		}
	}

	@Override
	public String busquedaBinariaModsConfirmacion() {
		return "The tool will temporarily rename mod files and relaunch the game. A recovery manifest will be created. Continue?";
	}

	@Override
	public String busquedaBinariaModsResultadoUnico(String mod) {
		return "Suspect mod isolated: " + mod;
	}

	@Override
	public String busquedaBinariaModsResultadoGrupo(String mods) {
		return "This dependency group could not be separated: " + mods;
	}

	@Override
	public String busquedaBinariaModsError(String detalle) {
		return "Binary-search error: " + detalle;
	}

	@Override
	public String busquedaBinariaModsColor(String clave) {
		if (clave == null)
			return "";
		switch (clave) {
		case "fondo":
			return "Background colour";
		case "panel":
			return "Panel colour";
		case "texto":
			return "Text colour";
		case "acento":
			return "Accent colour";
		case "advertencia":
			return "Warning colour";
		case "exito":
			return "Success colour";
		case "borde":
			return "Border colour";
		case "seleccion":
			return "Selection colour";
		default:
			return clave;
		}
	}

	@Override
	public String universalatorBoton() {
		return "Universalator";
	}

	@Override
	public String universalatorTitulo() {
		return "Universalator - JellyStara";
	}

	@Override
	public String universalatorCita() {
		return "\"If you are ever feeling stressed out making a server pack, just remember the universalator tool can make the job a whole lot easier-JellyStara , but not actually\"";
	}

	@Override
	public String universalatorDescripcion() {
		return "Find mods that may be client-side only in this instance’s mod folders. Scan, review the reasons, then move only the files you select to backup.";
	}

	@Override
	public String universalatorAdvertenciaSoloCliente() {
		return "This scan is advisory. Review the result before removing a mod.";
	}

	@Override
	public String universalatorMetodoUniversalator() {
		return "Use Universalator to find client-side mods to remove";
	}

	@Override
	public String universalatorMetodoMetadatosLocales() {
		return "Look through local mod-file metadata";
	}

	@Override
	public String universalatorMetodoMetadatosRemotos() {
		return "Look through Modrinth and CurseForge file metadata";
	}

	@Override
	public String universalatorNoImplementado() {
		return "not implemented yet";
	}

	@Override
	public String universalatorMetodosTitulo() {
		return "Search methods";
	}

	@Override
	public String universalatorEscanear() {
		return "Scan for client-side mods";
	}

	@Override
	public String universalatorActualizar() {
		return "Refresh view";
	}

	@Override
	public String universalatorEstadoListo() {
		return "Start a scan to look for candidates.";
	}

	@Override
	public String universalatorEstadoEscaneando() {
		return "Scanning mods... please wait.";
	}

	@Override
	public String universalatorResultadoTitulo() {
		return "Likely client-side mods";
	}

	@Override
	public String universalatorReporteTitulo() {
		return "Reasons and location";
	}

	@Override
	public String universalatorSinResultados() {
		return "No likely client-side-only mods were found.";
	}

	@Override
	public String universalatorBotonElegirEliminar() {
		return "Move selected to backup…";
	}

	@Override
	public String universalatorDialogoElegirMods() {
		return "Choose mods to remove";
	}

	@Override
	public String universalatorConfirmarEliminar() {
		return "Move the files listed below to backup? They will not be deleted. You can move them back to their original folder if needed.";
	}

	@Override
	public String universalatorEliminadosExito() {
		return "Files moved to backup";
	}

	@Override
	public String universalatorNadaSeleccionado() {
		return "No mods were selected.";
	}

	@Override
	public String universalatorErrorEscaneo() {
		return "Error while scanning mods.";
	}

	@Override
	public String universalatorErrorEliminar() {
		return "Error while removing the selected mods.";
	}

	@Override
	public String universalatorConfianza() {
		return "Confidence";
	}

	@Override
	public String universalatorRazones() {
		return "Reasons";
	}

	@Override
	public String universalatorRazonEntornoCliente() {
		return "metadata declares a client environment";
	}

	@Override
	public String universalatorRazonMetadatosCliente() {
		return "metadata indicates client-side usage";
	}

	@Override
	public String universalatorRazonHeuristicaNombre() {
		return "name matches client-side mod heuristics";
	}

	@Override
	public String universalatorColor(String clave) {
		if ("fondo".equalsIgnoreCase(clave)) {
			return "Background colour";
		}
		if ("panel".equalsIgnoreCase(clave)) {
			return "Panel colour";
		}
		if ("texto".equalsIgnoreCase(clave)) {
			return "Text colour";
		}
		if ("acento".equalsIgnoreCase(clave)) {
			return "Accent colour";
		}
		if ("borde".equalsIgnoreCase(clave)) {
			return "Border colour";
		}
		if ("advertencia".equalsIgnoreCase(clave)) {
			return "Warning colour";
		}
		if ("exito".equalsIgnoreCase(clave)) {
			return "Success colour";
		}
		if ("seleccion".equalsIgnoreCase(clave)) {
			return "Selection colour";
		}
		return "Colour";
	}

	@Override
	public String mensajeWatchdogCierreClientePostMain() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Minecraft took too long to close.</b>"
				+ "<p>The game generated:</p>"
				+ "<code>java.lang.Error: Watchdog (Client shutdown from post-main)</code>"
				+ "<p>This report appears when the Minecraft process remains active for "
				+ "approximately 15 seconds after shutdown begins.</p>"
				+ "<p><b>This normally does not represent a serious problem on its own.</b> "
				+ "It may mean that a mod, a thread, or a cleanup task took too long "
				+ "to finish during shutdown.</p>"
				+ "<p>It may also be a secondary report generated while the game was already "
				+ "closing after another crash.</p>" + "<p><b>What to do:</b></p>" + "<ul>"
				+ "<li>If the game closed correctly and this only happened once, you can ignore it.</li>"
				+ "<li>If it occurs repeatedly, check previous errors in " + "<code>latest.log</code>.</li>"
				+ "<li>Look for mods that keep tasks, connections, or processes active during shutdown.</li>"
				+ "<li>Do not assume that the last thread shown in the dump is necessarily responsible.</li>" + "</ul>";
	}

	@Override
	public String nombreWatchdogCierreClientePostMain() {
		return "Slow client shutdown (Watchdog post-main)";
	}

	@Override
	public String errorAccessTransformersTomlInvalido(String nombreJar) {
		return "Critical error in mod <b>" + nombreJar
				+ "</b>. Forge rejected the mod metadata <b>accessTransformers</b> section because it is declared as a multi-object list where a single table was expected.";
	}

	@Override
	public String nombre_de_error_access_transformers_toml_invalido() {
		return "Invalid accessTransformers structure in mods.toml";
	}

	@Override
	public String paso1_access_transformers_toml_invalido(String nombreJar) {
		return "The problematic mod is <b>" + nombreJar + "</b>.";
	}

	@Override
	public String paso2_access_transformers_toml_invalido(String nombreJar) {
		return "If you are only playing the game, update or reinstall <b>" + nombreJar
				+ "</b>, or use a version built for your exact Minecraft and Forge version.";
	}

	@Override
	public String paso3_access_transformers_toml_invalido() {
		return "If you are the mod developer, open <b>META-INF/mods.toml</b> and inspect <b>accessTransformers</b>. This error indicates that <b>[[accessTransformers]]</b> was used where this Forge version expects <b>[accessTransformers]</b>; remove one pair of brackets as the exception instructs.";
	}

	@Override
	public String opcionInforme() {
		return "Informe";
	}

	@Override
	public String descripcionInforme() {
		return "Paste a Crash Assistant or CrashDetector report URL or HTML here. CrashDetector will find supported log links inside the report and import them automatically.";
	}

	@Override
	public String neoforgeWaifuTitulo() {
		return "NeoForge Waifu";
	}

	@Override
	public String neoforgeWaifuDescripcion() {
		return "Query the NeoForge Waifu index through GraphQL. The predefined queries cover the main schema operations, and the advanced editor can execute any valid read-only GraphQL query.";
	}

	@Override
	public String neoforgeWaifuSinMascota() {
		return "Unfortunately, there is no waifu mascot for NeoForge Waifu yet.";
	}

	@Override
	public String neoforgeWaifuTipoConsulta() {
		return "Query type";
	}

	@Override
	public String neoforgeWaifuNombreOperacion() {
		return "Operation name";
	}

	@Override
	public String neoforgeWaifuVariablesJson() {
		return "JSON variables";
	}

	@Override
	public String neoforgeWaifuConsultaGraphql() {
		return "GraphQL query";
	}

	@Override
	public String neoforgeWaifuEjecutar() {
		return "Run query";
	}

	@Override
	public String neoforgeWaifuMostrarEditorAvanzado() {
		return "Show advanced GraphQL editor";
	}

	@Override
	public String neoforgeWaifuVersionSinActualizaciones() {
		return "This version is no longer updated";
	}

	@Override
	public String neoforgeWaifuTodasLasVersiones() {
		return "All versions";
	}

	@Override
	public String neoforgeWaifuElegirVersion() {
		return "Choose a version and loader";
	}

	@Override
	public String neoforgeWaifuTiempoAgotado() {
		return "WAIFU could not complete the query in time. Try using more specific filters.";
	}

	@Override
	public String neoforgeWaifuLimiteDeSolicitudes() {
		return "NeoForge WAIFU allows one request per minute (HTTP 429). Please wait at least one minute before trying again.";
	}

	@Override
	public String neoforgeWaifuSoloLectura() {
		return "NeoForge Waifu in CrashDetector only allows read-only GraphQL queries.";
	}

	@Override
	public String mensajeErrorRenderSystemHiloIncorrectoSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Sodium caused a thread error in Minecraft's rendering system.</b>"
				+ "<p>The log contains the error:</p>"
				+ "<code>java.lang.IllegalStateException: Rendersystem called from wrong thread</code>"
				+ "<p>This occurs when Sodium tries to access the rendering system from the wrong thread. "
				+ "It may be due to hardware incompatibility (such as SPARC/Solaris with llvmpipe), "
				+ "conflicts with other mods, or issues with the Fabric/NeoForge rendering API.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>If you use uncommon hardware (SPARC, ARM with llvmpipe), Sodium may not be compatible. "
				+ "Try without Sodium or use a compatible optimisation mod.</li>"
				+ "<li>Verify there are no conflicts with other rendering mods.</li>"
				+ "<li>Update Sodium and NeoForge/Fabric to the latest versions.</li>"
				+ "<li>As an alternative, try an older version of Sodium.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorRenderSystemHiloIncorrectoSodium() {
		return "RenderSystem called from wrong thread with Sodium";
	}

	@Override
	public String mensajeConflictoIncompatibilidadBigWaterSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>BigWater's rendering injection is incompatible with the installed Sodium API.</b>"
				+ "<p>The trace shows a BigWater Mixin redirect calling ModelQuadView.getTexU(int), but that method is absent from the loaded Sodium version. "
				+ "This causes a NoSuchMethodError while fluid or chunk geometry is being built, crashing rendering.</p>"
				+ "<p>Check the release notes and supported Minecraft versions for both BigWater and Sodium, then install a pair that is compatible with each other and your game version. "
				+ "The log does not establish which mod is outdated. If no compatible pair is documented, test temporarily without BigWater and report both exact mod versions and the getTexU(int) error to their authors.</p>";
	}

	@Override
	public String nombreConflictoIncompatibilidadBigWaterSodium() {
		return "BigWater/Sodium rendering API incompatibility";
	}

	@Override
	public String mensajeErrorEnlazadorNoSoportado(String biblioteca) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "The platform does not support the Java native linker (FFM).</b>"
				+ "<p>An error occurred while trying to load a native library:</p>"
				+ "<code>java.lang.UnsupportedOperationException: Platform does not support native linker</code>"
				+ "<p>This occurs when LWJGL (or another library) tries to use Java's Foreign Function &amp; Memory API "
				+ "to load native libraries, but your platform does not provide a native linker.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify your Java version supports the FFM API (Java 22+ with native linker).</li>"
				+ "<li>If you use an uncommon platform (Solaris, Illumos, SPARC), some libraries "
				+ "may not work because the native linker is not available.</li>"
				+ "<li>Try a different Java distribution (Adoptium, Zulu, etc.).</li>"
				+ "<li>If the error comes from a specific mod, try disabling it or finding an alternative.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorEnlazadorNoSoportado() {
		return "Native linker not supported by platform";
	}

	@Override
	public String mensajeAdvertenciaHotSpotAttachFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>FeatureCreep could not attach the HotSpot agent directly.</b>"
				+ "<p>FeatureCreep's native attach mechanism failed to connect to the current JVM.</p>"
				+ "<p>In most cases, the game can continue without Instrumentation; only some mods require it.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>If the game works correctly, you can ignore this warning.</li>"
				+ "<li>If a mod fails, check if it requires Instrumentation and consider using a launcher that provides -javaagent.</li>"
				+ "<li>On uncommon platforms (Solaris, SPARC), direct attach may not be supported.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreAdvertenciaHotSpotAttachFeatureCreep() {
		return "FeatureCreep: HotSpot attach failed (warning)";
	}

	@Override
	public String mensajeErrorDependenciaModuloFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep could not resolve module dependencies.</b>"
				+ "<p>FeatureCreep's dependency graph contains incompatible, cyclic, or unmet module dependencies.</p>"
				+ "<p>When the graph cannot be resolved, the affected modules cannot load correctly.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify that all FeatureCreep modules are compatible with each other.</li>"
				+ "<li>Remove or update the modules causing the conflict.</li>"
				+ "<li>Check the logs to identify which specific module causes the problem.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorDependenciaModuloFeatureCreep() {
		return "FeatureCreep: module dependencies unresolved";
	}

	@Override
	public String mensajeErrorVersionModuloFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep detected a version incompatibility between modules.</b>"
				+ "<p>The game or module version does not meet the requirements of another loaded module.</p>"
				+ "<p>This can cause ClassNotFoundException or NoSuchMethodError at runtime.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify that all module versions are compatible with your Minecraft version.</li>"
				+ "<li>Update or downgrade the incompatible modules.</li>"
				+ "<li>Check the logs to identify which specific version is incompatible.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorVersionModuloFeatureCreep() {
		return "FeatureCreep: module version incompatible";
	}

	@Override
	public String mensajeErrorMixinBootstrapFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep could not initialise the Mixin runtime.</b>"
				+ "<p>The Mixin transformation system failed during FeatureCreep startup.</p>"
				+ "<p>When Mixin cannot initialise, mods depending on Mixin injection cannot load.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify that the FeatureCreep installer ran correctly.</li>"
				+ "<li>Ensure the launcher provides the -javaagent argument.</li>"
				+ "<li>If using an uncommon platform, Mixin may not be available.</li>"
				+ "<li>Reinstall FeatureCreep using the official installer.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorIndiceGameVacioFeatureCreep() {
		return "FeatureCreep: Empty GAME index";
	}

	@Override
	public String mensajeErrorIndiceGameVacioFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The <code>META-INF/featurecreep/game.list</code> index contains no game JAR entries.</b>"
				+ "<br><br>Download the complete package for your Minecraft version again. If you build the package, make sure the index generator includes the game JARs.";
	}

	@Override
	public String nombreErrorEntradaGameInvalidaFeatureCreep() {
		return "FeatureCreep: Invalid or duplicate GAME entry";
	}

	@Override
	public String mensajeErrorEntradaGameInvalidaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A path in the GAME index is invalid or appears more than once.</b>"
				+ "<br><br>Restore the original package. If you generated the index, fix the entry named in the log and regenerate it with valid, unique paths.";
	}

	@Override
	public String nombreErrorCargaGameAusenteFeatureCreep() {
		return "FeatureCreep: Missing GAME JAR";
	}

	@Override
	public String mensajeErrorCargaGameAusenteFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The GAME index points to a JAR that is missing from the package.</b>"
				+ "<br><br>Download the complete package again. For a custom build, include the named file and make sure its path matches the index.";
	}

	@Override
	public String nombreErrorEnvoltorioGameFeatureCreep() {
		return "FeatureCreep: Nested wrapper in GAME";
	}

	@Override
	public String mensajeErrorEnvoltorioGameFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A GAME entry points to another startup wrapper instead of the inner game JAR.</b>"
				+ "<br><br>Use the distribution intended for your launcher or loader. If you build it, point the index to the inner JAR, not another wrapper.";
	}

	@Override
	public String nombreErrorExtraccionFeatureCreep() {
		return "FeatureCreep: Extraction failed";
	}

	@Override
	public String mensajeErrorExtraccionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Startup could not unpack a file required by FeatureCreep.</b>"
				+ "<br><br>Check the first underlying exception, free space, and write access to the Java temporary directory. Replace the archive if it is damaged.";
	}

	@Override
	public String nombreErrorEntornoVanillaFeatureCreep() {
		return "FeatureCreep: Missing vanilla runtime";
	}

	@Override
	public String mensajeErrorEntornoVanillaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep could not find the original Minecraft runtime at startup.</b>"
				+ "<br><br>Restore the complete distribution for the correct Minecraft version. Do not substitute an extracted inner JAR for that distribution.";
	}

	@Override
	public String nombreErrorMetadatosFeatureCreep() {
		return "FeatureCreep: Unreadable metadata";
	}

	@Override
	public String mensajeErrorMetadatosFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep could not read or validate a module’s metadata.</b>"
				+ "<br><br>Check the file and underlying cause, then download the mod again. If you maintain it, verify that <code>module.xml</code> matches the format expected by your FeatureCreep version.";
	}

	@Override
	public String nombreErrorIdDuplicadoFeatureCreep() {
		return "FeatureCreep: Duplicate ID";
	}

	@Override
	public String mensajeErrorIdDuplicadoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep found more than one module or mod with the same ID.</b>"
				+ "<br><br>Look up the ID in the log and check for duplicate versions, including copies bundled in other JARs. Keep only the copy compatible with your instance.";
	}

	@Override
	public String nombreErrorDescubrimientoFeatureCreep() {
		return "FeatureCreep: Mod discovery failed";
	}

	@Override
	public String mensajeErrorDescubrimientoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep could not complete mod discovery in this environment.</b>"
				+ "<br><br>Read the underlying exception, check that the mods directory and named files are readable, and replace any archive the log identifies as damaged.";
	}

	@Override
	public String nombreErrorTransformacionFeatureCreep() {
		return "FeatureCreep: Transformation failed";
	}

	@Override
	public String mensajeErrorTransformacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A transformer could not process the class named in the log.</b>"
				+ "<br><br>Check that the identified transformer supports your Minecraft and FeatureCreep versions. If none is named, reproduce the problem in a copy of the instance before removing mods.";
	}

	@Override
	public String nombreErrorClaseRenombradaFeatureCreep() {
		return "FeatureCreep: Transformer renamed a class";
	}

	@Override
	public String mensajeErrorClaseRenombradaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The transformed bytes contain a class whose binary name differs from the expected name.</b>"
				+ "<br><br>Update or remove the transformer named in the log. If you develop it, preserve the original binary name in the returned bytes.";
	}

	@Override
	public String nombreErrorOpcionesInstalacionFeatureCreep() {
		return "FeatureCreep: Conflicting installation options";
	}

	@Override
	public String mensajeErrorOpcionesInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The same installer invocation requested both client and server installation.</b>"
				+ "<br><br>Run the installer again with <code>--install-client</code> or <code>--install-server</code>, depending on the destination, but not both.";
	}

	@Override
	public String nombreErrorInstalacionFeatureCreep() {
		return "FeatureCreep: Installation failed";
	}

	@Override
	public String mensajeErrorInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The FeatureCreep installer could not finish installation.</b>"
				+ "<br><br>Read the underlying exception, check write access and free space at the destination, and inspect any named file before retrying.";
	}

	@Override
	public String nombreErrorProveedorMixinFeatureCreep() {
		return "FeatureCreep: Wrong Mixin provider count";
	}

	@Override
	public String mensajeErrorProveedorMixinFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep startup for Forge requires exactly one Mixin provider, but found a different number.</b>"
				+ "<br><br>Restore the Forge libraries for the version required by the distribution. Look for a missing provider or a manually added duplicate; do not remove libraries at random.";
	}

	@Override
	public String nombreErrorIntegridadFeatureCreep() {
		return "FeatureCreep: SHA256 mismatch";
	}

	@Override
	public String mensajeErrorIntegridadFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>The named file’s SHA-256 does not match the value FeatureCreep expected.</b>"
				+ "<br><br>Do not launch the instance with that file. Replace it with a trusted copy and compare it with the published checksum if available; do not disable verification.";
	}

	@Override
	public String nombreErrorMixinBootstrapFeatureCreep() {
		return "FeatureCreep: Mixin initialisation failure";
	}

	@Override
	public String mensajeErrorModDuplicadoRift() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Rift found two mods with the same ID.</b>"
				+ "<p>A duplicate mod was detected:</p>"
				+ "<code>Duplicate mod &lt;mod_id&gt;:</code>"
				+ "<p>When two mods share the same ID, Rift cannot load both and the game fails to start.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Remove one of the duplicate mods from the mods folder.</li>"
				+ "<li>Verify there are no duplicate versions of the same mod.</li>"
				+ "<li>Check the logs to identify the conflicting files.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorModDuplicadoRift() {
		return "Rift: duplicate mod";
	}

	@Override
	public String mensajeErrorRiftModJSONRift() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Rift could not read the riftmod.json file for a mod.</b>"
				+ "<p>The mod manifest file is corrupted or malformed:</p>"
				+ "<code>Could not read riftmod.json in &lt;file&gt;</code>"
				+ "<p>When riftmod.json cannot be read, Rift cannot load the mod.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify the mod JAR file is not corrupted.</li>"
				+ "<li>Re-download the mod from the official source.</li>"
				+ "<li>If the mod is not compatible with Rift, remove it from the mods folder.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorRiftModJSONRift() {
		return "Rift: invalid riftmod.json";
	}

	@Override
	public String mensajeErrorListenerRift() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Rift could not load a listener class from a mod.</b>"
				+ "<p>A class referenced in riftmod.json does not exist:</p>"
				+ "<code>Failed to find listener class &lt;class_name&gt;</code>"
				+ "<p>When a listener class is not found, the mod cannot initialise.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify the mod is compatible with your version of Rift.</li>"
				+ "<li>Re-download the mod from the official source.</li>"
				+ "<li>If the mod is corrupted, remove it from the mods folder.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorListenerRift() {
		return "Rift: listener class not found";
	}

	@Override
	public String mensajeErrorTransformadorAccesoRift() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Rift could not initialise access transformers.</b>"
				+ "<p>The access transformation system failed during startup:</p>"
				+ "<code>Failed to initialize access transformers</code>"
				+ "<p>When access transformers don't work, classes needing modified access cannot be loaded.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify Rift is correctly installed.</li>"
				+ "<li>Reinstall Rift using the official installer.</li>"
				+ "<li>Check for conflicts with other mods using access transformers.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorTransformadorAccesoRift() {
		return "Rift: access transformer failure";
	}

	@Override
	public String mensajeAdvertenciaJarNoValidoRift() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Rift could not read a JAR file in the mods folder.</b>"
				+ "<p>A file in the mods folder is not a valid JAR:</p>"
				+ "<code>Could not read file &lt;file&gt; as a jar file</code>"
				+ "<p>Rift logs the error but continues with the other mods.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Remove the corrupted file from the mods folder.</li>"
				+ "<li>Verify only valid JAR files are in the folder.</li>"
				+ "<li>If the file is not a mod, move it to another location.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreAdvertenciaJarNoValidoRift() {
		return "Rift: invalid JAR file (warning)";
	}

	@Override
	public String mensajeErrorJavaVersionM3L() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>M3L requires Java 7 or later.</b>"
				+ "<p>The M3L installer detected that the installed Java version is too old:</p>"
				+ "<code>Java 7 or later is required to run M3L</code>"
				+ "<p>M3L cannot run with Java versions older than 7.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Update Java to version 7 or later.</li>"
				+ "<li>Verify that JAVA_PATH points to the correct version.</li>"
				+ "<li>Restart the installer after updating Java.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorJavaVersionM3L() {
		return "M3L: Java version too old";
	}

	@Override
	public String mensajeErrorMinecraftVersionNoInstaladaM3L() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>M3L cannot install because the Minecraft version is not installed.</b>"
				+ "<p>The M3L installer requires the base Minecraft version to be installed first:</p>"
				+ "<code>Install Minecraft &lt;version&gt; before installing M3L</code>"
				+ "<p>M3L modifies the Minecraft profile, so it needs the original JAR as a base.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Install the required Minecraft version using the official launcher.</li>"
				+ "<li>Play at least once with that version to download the files.</li>"
				+ "<li>Then run the M3L installer again.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorMinecraftVersionNoInstaladaM3L() {
		return "M3L: Minecraft version not installed";
	}

	@Override
	public String mensajeErrorJSONLauncherM3L() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>M3L cannot read or write the launcher profiles file.</b>"
				+ "<p>The launcher_profiles.json file is corrupted or inaccessible:</p>"
				+ "<code>Unable to read M3L installs!</code>"
				+ "<p>M3L needs to modify this file to add the mod profile.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify that launcher_profiles.json is not corrupted.</li>"
				+ "<li>If the file is damaged, back it up and reinstall the launcher.</li>"
				+ "<li>Check write permissions in the .minecraft directory.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorJSONLauncherM3L() {
		return "M3L: corrupted profiles file";
	}

	@Override
	public String mensajeAdvertenciaOSNoDetectadoM3L() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>M3L does not correctly identify operating systems other than Windows, Mac, and Linux.</b>"
				+ "<p>On other operating systems, M3L may classify the system incorrectly (for example, as Linux), "
				+ "which can cause issues with directory paths or native files.</p>"
				+ "<p><b>Impact:</b> M3L may work partially, but paths may be incorrect.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Manually verify that .minecraft paths are correct.</li>"
				+ "<li>If M3L does not work, consider using an alternative launcher compatible with your operating system.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreAdvertenciaOSNoDetectadoM3L() {
		return "M3L: operating system not detected (warning)";
	}

	@Override
	public String mensajeErrorMySQLConexionHMod() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>HMod cannot connect to the MySQL database.</b>"
				+ "<p>The MySQL connection failed, so HMod cannot load users, groups, kits, or warps. "
				+ "Verify that the MySQL server is running and that the credentials in mysql.properties are correct.</p>";
	}

	@Override
	public String nombreErrorMySQLConexionHMod() {
		return "HMod: MySQL connection failed";
	}

	@Override
	public String mensajeErrorCargaPluginHMod() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>HMod cannot load a plugin.</b>"
				+ "<p>A plugin in the plugins/ directory is corrupted, incompatible, or its JAR file is missing. "
				+ "Verify that the plugin is compatible with this version of HMod.</p>";
	}

	@Override
	public String nombreErrorCargaPluginHMod() {
		return "HMod: plugin load error";
	}

	@Override
	public String mensajeErrorGrupoPorDefectoHMod() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>HMod cannot find a default group.</b>"
				+ "<p>The HMod groups table has no group marked as DefaultGroup. "
				+ "New players will not be assigned to any group, causing permission errors.</p>";
	}

	@Override
	public String nombreErrorGrupoPorDefectoHMod() {
		return "HMod: missing default group";
	}

	@Override
	public String mensajeAdvertenciaPluginHookHMod() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>An HMod plugin threw an exception during an event.</b>"
				+ "<p>A registered plugin failed while processing an event (hook). The server continues running, "
				+ "but the affected plugin will not work correctly until it is restarted or fixed.</p>";
	}

	@Override
	public String nombreAdvertenciaPluginHookHMod() {
		return "HMod: plugin hook exception (warning)";
	}

	@Override
	public String mensajeErrorInicializacionModLoader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>ModLoader cannot initialise.</b>"
				+ "<p>ModLoader failed during initialisation, so the game cannot load mods. "
				+ "This can be caused by reflection errors, version incompatibility, or corrupted mods.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify you are using the correct ModLoader version for your Minecraft version.</li>"
				+ "<li>Remove recently added mods to identify the culprit.</li>"
				+ "<li>Reinstall ModLoader from a trusted source.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorInicializacionModLoader() {
		return "ModLoader: initialisation failed";
	}

	@Override
	public String mensajeErrorCargaModModLoader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>ModLoader cannot load a mod.</b>"
				+ "<p>A mod failed to load because it is corrupted, incompatible, or has code errors. "
				+ "The mod will not work even if the game can continue.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Verify the mod is compatible with your Minecraft and ModLoader version.</li>"
				+ "<li>Reinstall the mod from a trusted source.</li>"
				+ "<li>Check the full log to identify the affected mod.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorCargaModModLoader() {
		return "ModLoader: mod load error";
	}

	@Override
	public String mensajeErrorDependenciaModuloModLoader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>ModLoader finds a missing dependency between mods.</b>"
				+ "<p>A mod declares a dependency (required-before/required-after) that is not present. "
				+ "The game cannot start without all required mods.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Install the missing mod mentioned in the error message.</li>"
				+ "<li>Verify all mods are in the mods/ folder.</li>"
				+ "<li>Check the mod's page for its required dependencies.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorDependenciaModuloModLoader() {
		return "ModLoader: missing dependency";
	}

	@Override
	public String mensajeErrorCargaModMeddle() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Meddle could not load one of its mods.</b>"
				+ "<p>The log reports that a tweak or transformer class could not be loaded or initialised, "
				+ "or that the mod requires missing dependencies.</p>";
	}

	@Override
	public String nombreErrorCargaModMeddle() {
		return "Meddle: mod loading error";
	}

	@Override
	public String mensajeErrorCargaModSnapLoader() {
		return "<b style='color:#" + config.obtenerColorError() + "'>SnapLoader could not load one of its mods.</b>"
				+ "<p>The log reports that a tweak class could not be loaded or initialised, "
				+ "or that the mod requires missing dependencies.</p>";
	}

	@Override
	public String nombreErrorCargaModSnapLoader() {
		return "SnapLoader: mod loading error";
	}

	@Override
	public String mensajeErrorFatalLaunchWrapper(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>LaunchWrapper could not start the game.</b>"
				+ "<p>LaunchWrapper logged the explicit \"Unable to launch\" failure message, so its startup flow stopped before Minecraft initialisation, the menu, or the server completed. Check the deepest cause and any named mod or dependency; this message alone does not prove LaunchWrapper is the root cause.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Exception: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalLaunchWrapper() {
		return "LaunchWrapper: fatal startup error";
	}

	@Override
	public String mensajeErrorFatalModLauncher(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Startup was interrupted by a fatal exception reaching ModLauncher.</b>"
				+ "<p>The root cause may be a mod, Forge, or Minecraft, not ModLauncher itself.</p>"
				+ (detalle.isEmpty() ? "" : "<p>Exception: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalModLauncher() {
		return "ModLauncher: fatal startup error";
	}

	@Override
	public String mensajeErrorFatalNeoForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>NeoForge stopped startup after a fatal failure while discovering mods, checking dependencies, or initialising a mod.</b>"
				+ "<p>Loading did not complete, so the client or server could not start. Check the mod, dependency, or metadata named in the report; this message does not by itself prove NeoForge is at fault.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Log detail: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicializacionModFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric found a fatal failure while initialising a mod and aborted startup. Inspect the first cause; if the report names a provider, begin with that mod." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Relevant log lines: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorOverridesDependenciasFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric could not parse its dependency overrides, so mod loading stopped. Check or remove malformed entries in config/fabric_loader_dependencies.json." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Relevant log lines: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicioMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric could not invoke Minecraft's startup entry point. The exception chain identifies the underlying loader, mod, or environment failure; this message alone does not assign blame." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Relevant log lines: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorCrashMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric's crash handler reports that Minecraft failed during runtime. Inspect the deepest cause and the first game or mod frames to find the failure, rather than treating this as a loader configuration error." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Relevant log lines: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorInicializacionModFabric() {
		return "Fabric: fatal mod initialisation error";
	}

	@Override
	public String nombreErrorOverridesDependenciasFabric() {
		return "Fabric: dependency override parse error";
	}

	@Override
	public String nombreErrorInicioMinecraftFabric() {
		return "Fabric: Minecraft startup failure";
	}

	@Override
	public String nombreErrorCrashMinecraftFabric() {
		return "Fabric: Minecraft runtime crash";
	}

	@Override
	public String nombreErrorFatalNeoForge() {
		return "NeoForge: fatal mod-loading error";
	}

	@Override
	public String mensajeErrorFatalMCForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Forge stopped startup after a fatal failure during mod loading.</b>"
				+ "<p>The failure may occur during mod discovery, dependency checks, mod-container construction, or a lifecycle event. Start with the mods and dependencies named in the report rather than assuming Forge itself is responsible.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Log detail: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalMCForge() {
		return "Forge: fatal mod-loading error";
	}

	@Override
	public String mensajeErrorCongelamientoVisceral(String duracion) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Visceral's freeze watchdog recorded no rendered frame for "
				+ (duracion == null || duracion.isEmpty() ? "a prolonged period" : duracion)
				+ ". The client could not complete screen updates, so the game may stop responding; if the stall never recovers, the client can remain frozen and may need to be force-closed or crash.</b>"
				+ "<p>Inspect the thread snapshots in the original log for blocked calls or lock waits. This message omits those stacks and does not by itself identify Visceral or another mod as the cause.</p>";
	}

	@Override
	public String nombreErrorCongelamientoVisceral() {
		return "Visceral: prolonged game freeze (error)";
	}

	@Override
	public String mensajeAdvertenciaCanalInvalidoModLoader() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>A mod registered an invalid packet channel name in ModLoader.</b>"
				+ "<p>ModLoader requires custom packet channels to have names shorter than 16 characters. "
				+ "A mod tried to register a channel with a name that is too long.</p>"
				+ "<p><b>Impact:</b> The affected mod may not work correctly for client-server communication.</p>"
				+ "<p><b>Recommended solution:</b></p>"
				+ "<ul>"
				+ "<li>Update the affected mod to a fixed version.</li>"
				+ "<li>If the problem persists, contact the mod author.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreAdvertenciaCanalInvalidoModLoader() {
		return "ModLoader: invalid packet channel (warning)";
	}

	@Override
	public String mensajeErrorRegistroPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP Packet230 registration error</b>"
				+ "<p>ModLoaderMP failed to register Packet230ModLoader with the game's packet system. "
				+ "This occurs when the Minecraft version is incompatible with the ModLoaderMP version, "
				+ "or when the required reflection methods are not available.</p>"
				+ "<p><b>Solution:</b> Ensure you are using a compatible version of ModLoaderMP with your Minecraft version.</p>";
	}

	@Override
	public String nombreErrorRegistroPacketModLoaderMP() {
		return "ModLoaderMP: Packet230 registration failed";
	}

	@Override
	public String mensajeErrorEntidadPersonalizadaModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP custom entity error</b>"
				+ "<p>ModLoaderMP failed to initialise a custom entity during multiplayer spawn. "
				+ "This can be caused by a missing constructor, a class not found, "
				+ "or a reflection error when creating the entity.</p>"
				+ "<p><b>Solution:</b> Verify that the mod defining the entity is installed and compatible.</p>";
	}

	@Override
	public String nombreErrorEntidadPersonalizadaModLoaderMP() {
		return "ModLoaderMP: custom entity initialisation failed";
	}

	@Override
	public String mensajeErrorModNuloModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP null mod error</b>"
				+ "<p>A mod attempted to send a packet or key through ModLoaderMP without providing "
				+ "a valid BaseModMp reference. This indicates a bug in the mod's code.</p>"
				+ "<p><b>Solution:</b> Update or replace the mod causing this error.</p>";
	}

	@Override
	public String nombreErrorModNuloModLoaderMP() {
		return "ModLoaderMP: null mod when sending packet";
	}

	@Override
	public String mensajeErrorDatosPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP packet data overflow error</b>"
				+ "<p>A mod attempted to send a packet with more than 65535 data elements through ModLoaderMP. "
				+ "The Packet230ModLoader limit is 65535 elements per data type.</p>"
				+ "<p><b>Solution:</b> Update the mod sending excessive data.</p>";
	}

	@Override
	public String nombreErrorDatosPacketModLoaderMP() {
		return "ModLoaderMP: packet data size exceeded";
	}

	@Override
	public String mensajeAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "<b style='color:#FFAA00;'>ModLoaderMP duplicate registration warning</b>"
				+ "<p>A mod attempted to register a GUI inventory type or entity ID that was already registered. "
				+ "The duplicate registration is ignored, but the mod's functionality may be affected.</p>"
				+ "<p><b>Solution:</b> Check for conflicting mods using the same IDs.</p>";
	}

	@Override
	public String nombreAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "ModLoaderMP: duplicate registration (warning)";
	}

	@Override
	public String mensajeErrorPluginInvalidoCanary() {
		return "<b style='color:#FF4444;'>Invalid plugin in Canary/Neptune</b>"
				+ "<p>Canary failed to load a plugin because it is corrupted, has a malformed Canary.inf file, "
				+ "or the specified main class does not exist.</p>"
				+ "<p><b>Solution:</b> Verify that the plugin is compatible with your version of Canary/Neptune and is not corrupted.</p>";
	}

	@Override
	public String nombreErrorPluginInvalidoCanary() {
		return "Canary/Neptune: invalid plugin";
	}

	@Override
	public String mensajeErrorDependenciaPluginCanary() {
		return "<b style='color:#FF4444;'>Missing plugin dependency in Canary/Neptune</b>"
				+ "<p>A plugin declares a dependency that is not installed on the server. "
				+ "The plugin cannot load without its dependencies.</p>"
				+ "<p><b>Solution:</b> Install the required dependencies for the plugin.</p>";
	}

	@Override
	public String nombreErrorDependenciaPluginCanary() {
		return "Canary/Neptune: missing plugin dependency";
	}

	@Override
	public String mensajeErrorConsistenciaHookCanary() {
		return "<b style='color:#FF4444;'>Hook signature error in Canary/Neptune</b>"
				+ "<p>A plugin registered a hook method with an incorrect signature. "
				+ "@HookHandler methods must have exactly 1 parameter that is a subtype of Hook.</p>"
				+ "<p><b>Solution:</b> Update or replace the plugin causing this error.</p>";
	}

	@Override
	public String nombreErrorConsistenciaHookCanary() {
		return "Canary/Neptune: incorrect hook signature";
	}

	@Override
	public String mensajeAdvertenciaEjecucionHookCanary() {
		return "<b style='color:#FFAA00;'>Hook exception in Canary/Neptune</b>"
				+ "<p>A plugin threw an exception while handling an event (hook). "
				+ "The server continues running, but the affected plugin's functionality may be broken.</p>"
				+ "<p><b>Solution:</b> Update or replace the plugin causing this exception.</p>";
	}

	@Override
	public String nombreAdvertenciaEjecucionHookCanary() {
		return "Canary/Neptune: hook exception (warning)";
	}

	@Override
	public String mensajeErrorBaseDeDatosCanary() {
		return "<b style='color:#FF4444;'>Database error in Canary/Neptune</b>"
				+ "<p>Canary could not access the database. This may be caused by a failed connection, "
				+ "a corrupted database adapter, or incorrect configuration.</p>"
				+ "<p><b>Solution:</b> Verify the database configuration and that the adapter is compatible.</p>";
	}

	@Override
	public String nombreErrorBaseDeDatosCanary() {
		return "Canary/Neptune: database error";
	}

	@Override
	public String mensajeErrorComandoCanary() {
		return "<b style='color:#FF4444;'>Command error in Canary/Neptune</b>"
				+ "<p>A command failed to register. This may be caused by a missing parent command, "
				+ "a duplicate command registered by another plugin, or a command system error.</p>"
				+ "<p><b>Solution:</b> Check for command conflicts between plugins.</p>";
	}

	@Override
	public String nombreErrorComandoCanary() {
		return "Canary/Neptune: command error";
	}

	@Override
	public String nombreProblemaModFaltaCaracteristicaJava() {
		return "Mod with unmet Java requirement";
	}

	@Override
	public String problemaModFaltaCaracteristicaJava(String mod, String idMod, String caracteristica,
			String minimo, String maximo, String actual) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "The mod '" + mod + "' (" + idMod + ") requires the feature '" + caracteristica + "': needs "
				+ minimo + " or above and below " + maximo + ", but the available version is " + actual + ".</b>"
				+ "<br><br>"
				+ "<b>Solution:</b> install a Java version that meets the requirement or update/remove the mod.";
	}

	@Override
	public String ejemplosConfig() {
		return "Example";
	}

	@Override
	public String mostrarEjemplosConfig() {
		return "Show configuration examples in the sidebar";
	}

	@Override
	public String todosTiposConfig() {
		return "All";
	}

	@Override
	public String tipoBooleanoConfig() {
		return "Boolean";
	}

	@Override
	public String tipoEnteroConfig() {
		return "Integer";
	}

	@Override
	public String tipoEnteroLargoConfig() {
		return "Long integer";
	}

	@Override
	public String tipoDecimalConfig() {
		return "Decimal";
	}

	@Override
	public String tipoTextoConfig() {
		return "Text";
	}
	@Override
	public String claveSubnodoNoDisponible() {
		return "Enter a new, non-empty key.";
	}

	@Override
	public String neoforgeWaifuAyudaIds() {
		return "Enter mod IDs (emi, examplemod) or numeric IDs (20, 37), separated by commas. Do not mix the two types.";
	}

	@Override
	public String neoforgeWaifuBuscarDependencias() {
		return "Find missing mods in NeoForge WAIFU";
	}
}
