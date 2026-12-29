package com.asbestosstar.crashdetector.idioma;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.Verificaciones;

public class Esperanto implements Idioma {
	private final Config config = Config.obtenerInstancia();

	@Override
	public String codigo() {
		// TODO Auto-generated method stub
		return "eo";
	}

	@Override
	public String nombre_del_idioma_espanol_minusculas_ascii() {
		return "esperanto";
	}

	@Override
	public String nombre_del_idioma() {
		return "Esperanto";
	}

	@Override
	public Path imagen_bandera() {
		return Statics.carpeta.resolve("imagenes").resolve("bandera_esperanto.png");
	}

	@Override
	public String carpeta_de_mods_no_valido() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Malvalida mod-dosierujo</span>";
	}

	@Override
	public String no_se_donde_esta_jar() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Ne troveblas JAR-dosiero de "
				+ Statics.nombre_cd.obtener() + "</span>";
	}

	@Override
	public String buscando_para_pid(long pid) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Serĉante PID: " + String.valueOf(pid)
				+ "</span>";
	}

	@Override
	public String pid_esta_muerto(long pid) {
		return "<span style='color:#" + config.obtenerColorAdvertencia() + "'>(PID: " + String.valueOf(pid)
				+ ") ĉesis funkcii!</span>";
	}

	@Override
	public String no_tenemos_jvm() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Mankas JVM</span>";
	}

	@Override
	public String problema_con_graficas_ati() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Ĝisdatigi viajn kontrolilojn ATI/AMD eble helpas vin. Legu ĉi tiun gvidilon por ripari ĝin: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace()
				+ "'>Gvidilo pri ĝisdatigo de kontroliloj</a> https://www.amd.com/es/support/download/drivers.html Elŝuti </span>";
	}

	@Override
	public String problema_con_graficas_nouveau() {
		return "<span style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Kelkaj malnovaj versioj foje havas problemojn kun fruaj ŝarĝoj de Nouveau-kartoj.</span>";
	}

	@Override
	public String problema_con_graficas_general() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Estas problemo kun via grafik-ŝoforprogramo. Se vi uzas AMD/ATI GPU aŭ APU, ĝisdatigu viajn AMD-ŝoforprogramojn. Se vi uzas NVIDIA-karton, certigu ke la ludo kaj ĉiuj javaw.exe-ekzempleroj uzas apartan grafikkarton. Legu ĉi tiun gvidilon: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Gvido por ĝisdatigi ŝoforprogramojn</a></span>";
	}

	@Override
	public String fmlEarlyWindow() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Via FML-frua fenestro malsukcesis ŝargi. Por ripari, iru al (.minecraft/config/fml.toml) kaj agordu 'earlyWindowProvider' al \"none\". Se vi uzas Mac M1, certigu ke vi uzas ARM-version de Java, ne Intel x64. Ĉi tio ankaŭ ofte okazas pro malnovaj ŝoforprogramoj. Se vi uzas Windows kaj malŝalti ĉi tiun agordon ne helpas, konsultu ĉi tiun gvidilon: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Gvido por ĝisdatigi ŝoforprogramojn</a></span>";
	}

	@Override
	public String no_tienes_las_dependencias_necesarias() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Mankas necesaj dependaĵoj:</span>";
	}

	@Override
	public String linea_de_dependencia(String linea) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>"
				+ linea.replace("Requested by", "Petita de").replace("Expected range", "Atendata amplekso") + "</span>";
	}

	@Override
	public String local_headless(String archivo) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Via " + Statics.nombre_cd.obtener()
				+ "-raporto troviĝas ĉi tie <a href='" + archivo + "' style='color:#" + config.obtenerColorEnlace()
				+ "'>Vidi raporton</a></span>";
	}

	@Override
	public String texto_de_gui() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Ĉi tiu estas la GUI de "
				+ Statics.nombre_cd.obtener() + ". Se la ludo normale fermiĝis, ignoru ĉi tiun ekranon.</span>";
	}

	@Override
	public String texto_de_boton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorBoton() + "'>Vidi raporton</span>";
	}

	@Override
	public String texto_debajo_de_buton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Vidi lokan raporton en retumilo.</span>";
	}

	@Override
	public String texto_de_buton_compartir_enlace() {
		return "Kunhavigi raporton";
	}

	@Override
	public String texto_debajo_de_buton_compartir_enlace() {
		return "Kunhavigi raporton. Viaj protokoloj estos alŝutitaj al securelogger.net, kaj la raporto al aliaj ejoj.";
	}

	@Override
	public String problematico_jar() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Detektita problema JAR-dosiero (prioritatu FATAL, poste alta kaj malalta prioritato):</b>";
	}

	@Override
	public String nivel() {
		return "<b style='color:#" + config.obtenerColorError() + "'> Nivelo:</b> ";
	}

	@Override
	public String posibilidad_fatal() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Eble fatala:</b> ";
	}

	@Override
	public String modids_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Detektitaj problemaj ModID (prioritatu FATAL, poste alta kaj malalta prioritato):</b>";
	}

	@Override
	public String packages_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Detektitaj problemaj pakoj (prioritatu FATAL, poste alta kaj malalta prioritato):</b>";
	}

	@Override
	public String falta_de_clases_fatales() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Vi havas fatalajn klasojn (FATAL), tio estas tre gravega. Oftaj kaŭzoj estas malbonaj CoreMods aŭ fatalaj dependecoj. Vi povas uzi QuickFix por serĉi modojn kun fatalaj klasoj. Mankantaj fatalaj klasoj trovitaj:</b>";
	}

	@Override
	public String corchetes_ondulados() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Enhavo de {} (plej grava supre, nur unua 20 montritaj):</b>";
	}

	@Override
	public String config_spongemixin_problematico() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Detektita problema SpongeMixin-agordo: </b>";
	}

	@Override
	public String module_resolution_exception() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Vi havas modojn kun duplikitaj pakaĵoj. Vi povas solvi tion forigante la duplikitan pakaĵon (dosierujon) el la JAR-dosiero. Vi povas malfermi la JAR-on en arkivilo kiel WinRAR aŭ 7z, aŭ vi povas ŝanĝi la dosiernomon de .jar al zip kaj poste forigi la dosierujon kaj tiam reŝanĝi ĝin al .jar dosiero.</span>";
	}

	@Override
	public String modlauncher_mods_duplicado(String linea) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Detektitaj duoblaj Modoj</b> "
				+ linea.replace("from mod files", "el mod-dosieroj");
	}

	@Override
	public String mcforge_mod_sospechoso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>MinecraftForge detektis problemojn kun suspektinda mod:</b> ";
	}

	@Override
	public String lithostichctov() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>CTOV bezonas lithostitched, instalebla ĉi tie: <a href='https://www.curseforge.com/minecraft/mc-mods/lithostitched' style='color:#"
				+ config.obtenerColorEnlace() + "'>Lithostitched</a></b>";
	}

	@Override
	public String necesitasSodiumParaIris() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Por uzi Iris-ŝejnilojn aŭ Oculus, vi bezonas kongruan version de SODIUM aŭ alia ŝarĝilo (Rubidium, Embedium, Bedium)</b>";
	}

	@Override
	public String kubeJSResourcePack(String mod_nombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Problemo kun KubeJS-etendaĵo </b>" + mod_nombre;
	}

	@Override
	public String problema_con_graficas_nvidia_windows_viejo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Problemoj detektitaj kun NVIDIA-drajviloj en versioj antaŭ Windows 11." + "</span><br/><br/>"
				+ "Por certigi, ke Minecraft (kaj la nuna JVM) uzas la dediĉitan grafikan karton NVIDIA, sekvi tiujn paŝojn:<br/><br/>"
				+ "1. <strong>Identigu la Java-ekzekuteblon:</strong><br/>"
				+ "   - Ĉi tiu programo uzas la jenan Java-ekzekuteblon: " + obtenerRutaJava() + "<br/>"
				+ "   - Se vi ne vidas specifan vojon, vi povas trovi la Java-ekzekuteblon per serĉado de 'java.exe' en via sistemo.<br/><br/>"
				+ "2. <strong>Malfermu la NVIDIA-Kontrolpanelon:</strong><br/>"
				+ "   - Alklaku dekstre sur la labortablo kaj elektu 'NVIDIA-Kontrolpanelo'.<br/><br/>"
				+ "3. <strong>Agordu la preferatan GPU-on:</strong><br/>"
				+ "   - En la NVIDIA-Kontrolpanelo, iru al 'Administri 3D-agordojn'.<br/>"
				+ "   - Elektu la opcion 'Programa agordo'.<br/>"
				+ "   - Alklaku 'Aldoni' kaj serĉu la jam identigitan Java-ekzekuteblon (ekz.: 'java.exe').<br/>"
				+ "   - Certigu, ke ĝi estas agordita por uzi la 'Alta-rendimentan NVIDIA-procesoron'.<br/><br/>"
				+ "4. <strong>Konservu la ŝanĝojn:</strong><br/>"
				+ "   - Apliku la ŝanĝojn kaj fermu la NVIDIA-Kontrolpanelon.<br/><br/>"
				+ "5. <strong>Restartu Minecraft:</strong><br/>"
				+ "   - Restartu Minecraft por ke la ŝanĝoj efektiviĝu.<br/><br/>"
				+ "Se vi uzas Windows Server 2022 aŭ Windows 10, tiuj paŝoj validas se vi havas la plej novajn NVIDIA-drajvilojn instalitajn.<br/><br/>"
				+ "Notu: Se vi ne povas trovi la NVIDIA-Kontrolpanelon, certigu, ke la NVIDIA-drajviloj estas ĝuste instalitaj.";
	}

	@Override
	public String problema_con_graficas_nvidia_windows_nuevo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Problemoj detektitaj kun NVIDIA-drajviloj en Windows 11/Server 2025 aŭ poste." + "</span><br/><br/>"
				+ "Por certigi, ke Minecraft (kaj la nuna JVM) uzas la dediĉitan grafikan karton NVIDIA, sekvi tiujn paŝojn:<br/><br/>"
				+ "1. <strong>Identigu la Java-ekzekuteblon:</strong><br/>"
				+ "   - Ĉi tiu programo uzas la jenan Java-ekzekuteblon: " + obtenerRutaJava() + "<br/>"
				+ "   - Se vi ne vidas specifan vojon, vi povas trovi la Java-ekzekuteblon per serĉado de 'java.exe' en via sistemo.<br/><br/>"
				+ "2. <strong>Malfermu la Agordan Aplikaĵon:</strong><br/>"
				+ "   - Premu la klavojn <code>Win + I</code> por malfermi la Agordan Aplikaĵon.<br/>"
				+ "   - Navigu al <strong>Sistemo > Ekrano > Grafiko</strong>.<br/><br/>"
				+ "3. <strong>Agordu la preferatan GPU-on:</strong><br/>"
				+ "   - En la sekcio 'Grafiko', alklaku 'Defaŭltaj grafikaj agordoj'.<br/>"
				+ "   - Elektu 'Labortablaj aplikaĵoj' kaj poste alklaku 'Foliumi'.<br/>"
				+ "   - Serĉu kaj elektu la jam identigitan Java-ekzekuteblon (ekz.: 'java.exe').<br/>"
				+ "   - Post aldono, elektu la Java-aplikaĵon en la listo kaj agordu ĝin por uzi 'Alta rendimento (NVIDIA)'.<br/><br/>"
				+ "4. <strong>Konservu la ŝanĝojn:</strong><br/>"
				+ "   - Apliku la ŝanĝojn kaj fermu la Agordan Aplikaĵon.<br/><br/>"
				+ "5. <strong>Restartu Minecraft:</strong><br/>"
				+ "   - Restartu Minecraft por ke la ŝanĝoj efektiviĝu.<br/><br/>"
				+ "Se vi uzas Windows 11 aŭ Windows Server 2025+, tiuj paŝoj validas se vi havas la plej novajn NVIDIA-drajvilojn instalitajn.<br/><br/>"
				+ "Notu: Se vi ne povas trovi la grafikagordan opcion, certigu, ke la NVIDIA-drajviloj estas ĝuste instalitaj.";
	}

	@Override
	public String segundo60Tick() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Via Servilo aŭ Mondo havas tiko pli longaj ol 60 sekundoj. Tio povas esti pro tio, ke aldonaĵoj malrapidigas la servilon aŭ la aparataro estas tro malforta.</b>";
	}

	@Override
	public String noTieneMemoria() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Vi ne havas sufiĉe da RAM/Memoro. Vi devas atribui pli.</b>";
	}

	@Override
	public String theseus() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Theseus havas pliajn problemojn, inkluzive de malsukceso dum forigo de aldonaĵoj kiam vi provas. Se vi bezonas ludi kun mrpack-dosieroj, vi povas uzi aliajn lanĉilojn kiel Prism Launcher (nur por modrinth.com), ATLauncher (nur por modrinth.com), aŭ Hello Minecraft Launcher (por modrinth.com kai bbsmc.net).</b>";
	}

	@Override
	public String noTieneConsolaDeLauncherCursedForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Vi uzas \"Preterlasi lanĉilon\" (CurseForge App). Foje tio kaŭzas malfacile detekteblajn problemojn. Tio devenas de la opcio \"Preterlasi lanĉilon\" en malnovaj versioj de la CurseForge App aŭ en la nova versio. Malŝaltu ĝin kaj uzu la opcion \"Mojang Launcher\" en la agordoj de CurseForge. Vi povas rigardi tiun anglalingvan videon de Claws of Berk (iru al 1:11) "
				+ "<a href='https://youtu.be/g847O_2LjoE?si=8Y_oj3zyyhYTrSkv&t=71' style='color: inherit;'>ĉi tie</a>.</b>";
	}

	@Override
	public String faltar_de_clases_advertencia() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Averto: Mankas klasoj (averta nivelo). Kutime ne grave, sed povas okazi problemoj — malsamas de fatalaj klasaj eraroj. Oftaj kaŭzoj estas malbonaj CoreMods aŭ mankantaj dependecoj. Vi povas uzi QuickFix por serĉi modojn kun mankantaj klasoj. Mankantaj klasoj trovitaj:</b>";
	}

	@Override
	public String noResultados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Neniu rezulto</b>";
	}

	@Override
	public String ubicacionesDeLogs() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>Lokoj de protokoloj:</b>";
	}

	@Override
	public String infoDeVerificaciones() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Jen viaj rezultoj de kontroloj. Faru ĉion paĉe; kutime la ĉefa kaŭzo troviĝas en la unua aŭ dua kontrolo. La ceteraj (eraroj 3 kai pli supre) povas esti uzitaj por konfirmo, sed ili estas plejofte kaskadaj eraroj kiujn vi povas ĉifone ignori. Malsukcesoj okazas en tavoloj, do solvante la ĉefan problemon vi solvos tiun apartan eraron. Tamen, eble morgaŭ aperos nova eraro ne rilatanta al nuna, ĉar ofte unu eraro malebligas alian aperi en la konzolo.</b>";
	}

	@Override
	public String versionDeJava() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Bonvolu uzi Java 17 por versioj 1.17-1.20.4 kaj Java 21 por iu ajn pli nova versio. Uzu Java 8 por pli malnovaj versioj. [Gvidilo](https://mikumikudance.jp/index.php?title=Installing_Java_For_Minecraft). Se vi ankoraŭ havas problemojn, eble pro tio ke iu mod havas tro novajn aŭ malnovajn dosierojn.</b>";
	}

	@Override
	public String java22() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Java 22 kaj super ne funkcias en Minecraft-versioj sub 1.20.5 por plej multaj modŝarĝiloj pro malaktuala ASM.</b>"
				+ versionDeJava();
	}

	@Override
	public String javaObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Java estas malmoderna </b>" + versionDeJava();
	}

	@Override
	public String jpms_modules_faltas(String mod_necesitas, String submod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Vi bezonas la JPMS-modulon " + mod_necesitas
				+ " el " + submod + "</b>";
	}

	@Override
	public String null_pointer_error(String metodo, String objeto) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Ne eblas voki " + metodo + " ĉar " + objeto
				+ " estas nula</b>";
	}

	@Override
	public String analisisAvanzado() {
		return "Progresinta Analizo";
	}

	@Override
	public String seleccionarCarpeta() {
		return "Elekti Dosierujon";
	}

	@Override
	public String cadenaBusqueda() {
		return "Serĉa Ĉeno";
	}

	@Override
	public String usarRegex() {
		return "Uzi Regulajn Esprimojn";
	}

	@Override
	public String ignorarMayusculas() {
		return "Ignori Majusklojn";
	}

	@Override
	public String buscar() {
		return "Serĉi";
	}

	@Override
	public String busquedaEnProgreso() {
		return "Serĉo en Progreso";
	}

	@Override
	public String noSeEncontraronResultados() {
		return "Neniuj Rezultoj Trovitaj";
	}

	@Override
	public String errorBusqueda() {
		return "Eraro en Serĉo";
	}

	@Override
	public String omitirYCerrar() {
		return "Preterpasi kaj Feri";
	}

	@Override
	public String guardarYCerrar() {
		return "Konservi kaj Feri";
	}

	@Override
	public String pegaLosRegistrosAqui() {
		return "Algluu la protokolojn ĉi tie";
	}

	@Override
	public String archivo() {
		return "Dosiero";
	}

	@Override
	public String incluir() {
		return "Inkluzivi";
	}

	@Override
	public String abrir() {
		return "Malfermi";
	}

	@Override
	public String endpointDeInforme() {
		return "Fina Punkto de Raporto";
	}

	@Override
	public String sitoDeLogging() {
		return "Protokola Retpaĝaro:";
	}

	@Override
	public String apiDeLogging() {
		return "Protokola API:";
	}

	@Override
	public String anonimizarRegistros() {
		return "Anonimigi protokolojn";
	}

	@Override
	public String botonDeCompartirInforme() {
		return "Kunhavigi Raporton kaj ĉiujn elektitajn protokolojn";
	}

	@Override
	public String arco() {
		return "Ĉi tiu dialogo permesas al vi kunhavigi protokolojn uzante la API de SecureLogger "
				+ "ĉe <a href=\"https://securelogger.net\">securelogger.net</a>. Premante la butonon por kunhavigi la raporton, "
				+ "via raporto sendiĝas al la elektita finpunkto (defaŭlte asbestosstar.egoism.jp) (ŝanĝebla malsupre). "
				+ "Vi povas kunhavigi ĉiujn elektitajn protokolojn kune kun la raporto. Se vi ne volas alŝuti, ne uzu ĉi tiun dialogon! "
				+ "Ni ne prilaboras vian raporton ĉe la oficala finpunkto (<a href=\"https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb\">https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb</a>); "
				+ "ni nur forigas malpermesitajn ligilojn. La kodo estas ĉi tie: <a href=\"https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/crash_detector_servidor.rb\">fontkodo</a>. "
				+ "Ĉi tio estas uzata sole por montri informojn pri via kraŝo kaj ligilon al la protokoloj. Tamen, eblas uzi propran finpunkton, kiu eble ne havas la samajn metodojn. "
				+ "Vi uzas la raport-siton " + Config.obtenerInstancia().obtenerSitoDeInformes()
				+ " kaj la protokol-siton " + Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado() + ". "
				+ "Vi ankaŭ povas kunhavigi unuopajn protokolojn sen raporto per premado de la kunhavig-butonoj apud la nomoj de la unuopaj protokoloj; "
				+ "la protokoloj iros al la elektita protokol-sito. " + Statics.nombre_cd.obtener()
				+ " havas defaŭltan anonimigon de protokoloj, kiu provas forigi uzantnomojn, UUID-ojn, "
				+ "alirkodojn, seanco-ID-ojn, IP-adresojn kaj aliajn datumojn. Tamen, ĝi ne estas perfekta. Tamen, la kreinto de la modpakaĵo povas malŝalti ĝin. "
				+ "Ĝi povas esti ŝaltita aŭ malŝaltita per la markobutono malsupre en ĉi tiu ekrano. Vi estas la reganto de viaj propraj datumoj; vi decidu kien vi alŝutas viajn datumojn. "
				+ "La protokol-sitoj estas posedataj de triaj partioj, kies posedeco ofte kaŝiĝas pro privateco. Vi prenas tutan respondecon pri administrado de viaj datumoj kaj la implikitaj riskoj. "
				+ "La Kunhavig-Dialogo de " + Statics.nombre_cd.obtener()
				+ " estas simple interfaco, kiu permesas al vi administri tion. "
				+ "Estas grava, ke vi sciu pri GDPR kaj ARCO. "
				+ "Se vi estas en Eŭropo, vi povas uzi <a href=\"https://securelogger.top\">securelogger.top</a> gastigatan en Germanio de Hetzner. "
				+ "Por pli da jura informo, vidu la jenajn ligilojn: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf\">LFPDPPP</a>, "
				+ "<a href=\"https://eur-lex.europa.eu/legal-content/EN/TXT/PDF/?uri=CELEX:32016R0679\">GDPR</a>, "
				+ "<a href=\"https://www.ppc.go.jp/files/pdf/20220401_personal_basicpolicy.pdf\">Baza Politiko pri Datumprotekto en Japanio</a>.";
	}

	@Override
	public String enlaceDelReporte() {
		return "Ligilo de Raporto:";
	}

	@Override
	public String resumenCompartirMomoseNina() {
		return "Vi povas kunhavigi subtenraporton, alŝuti unuopajn protokolojn aŭ kunhavigi ludinstancon. Ni sopiras al Momose Nina.";
	}

	@Override
	public String registrosIndividualesCompartir() {
		return "Unuopaj protokoloj";
	}

	@Override
	public String privacidadConfiguracionCompartir() {
		return "Privateco kaj agordoj";
	}

	@Override
	public String ultimoResultadoCompartir() {
		return "Plej nova rezulto";
	}

	@Override
	public String guardarConfigDeCompartir() {
		return "Konservi Kunhavigan Agordon";
	}

	@Override
	public String registroDemasiadoGrande() {
		return "La protokolo estas tro granda por ĉi tiu protokola retejo. Bonvolu elekti alian kaj provu denove.";
	}

	@Override
	public String errorConPublicarRegistro(String error) {
		return "Eraro dum publikigo de protokolo " + error;
	}

	@Override
	public String apiDeRegistroNoExiste() {
		return "Protokola API ne ekzistas. Bonvolu ŝanĝi la protokolan API-on en la agordoj.";
	}

	@Override
	public String errorSSL() {
		return "Vi havas eraron de SSL. Tio estas ofta kun malnovaj versioj de Java, "
				+ "inkluzive de Java 8 versioj en la defaŭlta Minecraft-Lanĉilo kaj versioj ĉe sun.com kaj java.com. "
				+ "Tio influas multajn aspektojn, kiel ekzemple la JAR-dosieroj de la instalilo de MinecraftForge, "
				+ "la funkcio por kunhavigi raportojn de " + Statics.nombre_cd.obtener()
				+ " dum vi uzas la defaŭltan finpunkton, "
				+ "iu modifoj kiuj bezonas interretan konekton kaj iujn protokolajn retejojn. "
				+ "Se tio okazas al vi dum provo kunhavigi raporton, simple aldonu ekranbildon "
				+ "kaj elektu protokolan retejon kiu kongruas kun malnovaj versioj de Java 8.";
	}

	@Override
	public String errorJavaFMLVersion(String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Ne kongrua versio de JavaFML: necesas "
				+ requerido + ", troviĝis " + encontrado + "</b>";
	}

	@Override
	public String errorJavaFML_MCForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Atentu! JavaFML bezonas specifan version de Minecraft Forge</b>";
	}

	@Override
	public String errorProveedorVersion(String archivoJar, String proveedor, String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "La JAR-dosiero '" + archivoJar
				+ "' bezonas la lingvo-provizanton '" + proveedor + "' version '" + requerido
				+ "' aŭ pli novan, sed nur la versio '" + encontrado + "' estis trovita.</b>";
	}

	@Override
	public String advertenciaMalwareFalso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "ATENTU! Crash Assistant estas falsa malprogram-detektilo. Ĝi intence blokas la lanĉon de la ludo, ignorante vian liberecon daŭrigi ludi kun la celitaj kromprogramoj. "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/8decd964e629100f36fc72ca2eb3c1226652f223/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/mod_list/MalwareMod.java#L7'>Vidi kodon de MalwareMod.java</a>   "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/0787924a97a29fec8a83969fae3e87e30d816f22/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/loading_utils/JarInJarHelper.java#L185'>Vidi kodon de JarInJarHelper.java</a>. "
				+ "Nur ĉi tiu kromprogramo estas nuntempe sur ilia listo, kaj ili fakte nur celas la defaŭltan protokolregistran retejon, kiun la uzanto povas ŝanĝi, kaj tio nur okazas se vi elekte uzas la enigitan protokolan kunhavigan funkcion. CrashAssistant NE faras iujn ajn kontroladojn por eĉ determini kiu protokolregistra retejo estas uzata kaj ne klarigas kiel ŝanĝi ĝin (estas falmenuo ĉe la malsupra parto de la kunhaviga dialogo), kaj sendepende de la agordita retejo, CrashAssistant blokos la lanĉon de la ludo. En sia mesaĝo, ili diras fari vian propran esploradon, FARU ĜIN, rigardu la kodon de "
				+ Statics.nombre_cd.obtener()
				+ " kaj Crash Assistant kaj komprenu kion ili faras, NE fidas al aŭtoritato.</b>";
	}

	@Override
	public String error_clase_no_encontrada_mcforge_mod_suspechoso(String idMod, String claseNoEncontrada) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "La modulo '" + idMod
				+ "' malsukcesis ĉar la bezonata klaso ne estis trovita: '" + claseNoEncontrada
				+ "'. Certigu, ke ĉiuj dependecoj estas instalitaj ĝuste.</b>";
	}

	@Override
	public String waterMediaTL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Watermedia blokis ludi per TLauncher.</b>";
	}

	@Override
	public String optifineObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Vi uzas version de Optifine por malaktuala versio de Minecraft. Vi devas uzi la version de Optifine por la versio de Minecraft kiun vi uzas.</b>";
	}

	@Override
	public String servicioMLNoPudoCargar(String servicio) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Ne eblis ŝargi la servon de ModLauncher: </b>"
				+ servicio + ".";
	}

	@Override
	public String errorConJSONDeRegistro(String archivoJar, String recurso) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Eraro dum analizado de la JSON-dosiero '"
				+ recurso + "' el la JAR-dosiero '" + archivoJar + "'. Estas problemoj kun la registrado.</b>";
	}

	@Override
	public String errorVersionDependencia(String modId, String dependencia, String requerido, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Eraro: La modulo '" + modId
				+ "' bezonas la version '" + requerido + "' aŭ pli novan de '" + dependencia + "', sed troviĝis '"
				+ actual + "'." + "</span>";
	}

	@Override
	public String gpu_no_compatible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Via grafika procezilo (GPU) ne subtenas la bezonatan version de OpenGL por ĉi tiu ludo-versio. Ĝisdatigu viajn pelilojn aŭ ŝanĝu vian grafikan karton.</b>";
	}

	@Override
	public String recomendacionMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Pligrandigu la memoron asignitan al la ludo aŭ malpliigu la uzadon de kromprogramoj/kromaĵoj</b>";
	}

	@Override
	public String error32BitMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "32-bita JVM detektita: Ne povas uzi pli ol 4GB da RAM. "
				+ "Instalu 64-bitan JVM por profiti ĉiun vian disponeblan memoron</b>";
	}

	@Override
	public String permGenError() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Kritika eraro de PermGen-memoro. Pligrandigu la konstantan memorospacon aŭ malpliigu la ŝarĝon de klasoj</b>";
	}

	public String errorCompatibilidadJava8() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Kongrua eraro inter Java 8 kaj modernaj versioj</b>";
	}

	public String errorJava9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 9+ ne subtenata - Uzu Java 8 por malnovaj versioj de Forge</b>";
	}

	public String errorJava8Requerido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 8 bezonata (versio 52.0). Ĝisdatigu aŭ agordu ĝuste</b>";
	}

	@Override
	public String errorDeBloqueTeselado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Kritika eraro de kongrueco: Blokoj ne subtenataj en ĉi tiu versio. "
				+ "Kontrolu, ke la versioj de modoj kaj servilo estas kongruaj</b>";
	}

	@Override
	public String errorMonitorLWJGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Eraro de agordado de monitoroj: "
				+ "Ne eblis difini ekranan modon. " + "Kontrolu:</b>" + "<br>- Agordo de multaj monitoroj"
				+ "<br>- Ĝisdatigitaj grafikaj peliloj" + "<br>- Sistem-subebla rezolucio";
	}

	@Override
	public String errorOpcionesGCJava() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Eraro en opcioj de Java: "
				+ "Konfliktantaj rubkolektaj opcioj. "
				+ "Kontrolu, ke vi ne kombinas plurajn GC-algoritmojn en JVM-parametroj</b>";
	}

	@Override
	public String errorConfigMCForge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Grava eraro de agordo de NightConfig/Forge: "
				+ "Agorda dosiero difektita aŭ nekompleta. "
				+ "Tio povas esti kaŭzita de malplenaj agorddosieroj (ofte 0 bajtoj) en la dosierujo 'config' en pli malnovaj aŭ modifitaj versioj de NightConfig. "
				+ "Por la plej multaj versioj, Night Config Fixes solvos la problemon, sed se vi uzas nekongruan aŭ propran versioon de NightConfig, vi devos forigi la agorddosierojn mane. "
				+ "Ĉi tiu problemo estas pli komuna en malnovaj versioj de MC Forge (kiuj inkluzivas NightConfig) kaj en malnovaj modoj de FabricMC kiuj pakas NightConfig, sed ĝi ankaŭ povas ekzisti en iuj propraj versioj de NightConfig. "
				+ "Pli da informo pri solvoj haveblas ĉe <a href='https://www.curseforge.com/minecraft/mc-mods/night-config-fixes'>Night Config Fixes</a>.</b>";
	}

	@Override
	public String problema_con_graficas_intel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Intel HD Graphics-pelila eraro detektita. Solvoj:</b>"
				+ "<br>1. Ĝisdatigu Intel-pelilojn el <a href='https://www.intel.com/content/www/us/en/download-center/home.html'>intel.com</a> (minimuma versio 15.xx.xx.xx)"
				+ "<br>2. En Minecraft: Opcioj → Video → Aktivigu 'Enable VBOs' kaj 'VSync'"
				+ "<br>3. Atribuu 1GB-2GB da RAM al la ludo en la lanĉilo"
				+ "<br>4. Ĉarmpere malaktivigu antivirusan programon/tufekranon dum ĝisdatigo";
	}

	public String nombre_de_faltar_de_clases_advertencia() {
		return "Averto: Mankantaj klasoj trovitaj";
	}

	public String nombre_de_bloque_teselado() {
		return "Eraro de blok-rendado";
	}

	public String nombre_de_contenido_de_stacktrace() {
		return "Analizo de stapleraroj (stack trace)";
	}

	public String nombre_de_cursed_consola() {
		return "Nekompleta CurseForge-konzolo";
	}

	public String nombre_de_early_window() {
		return "Eraro de frua fenestro (FMLEarlyWindow)";
	}

	public String nombre_de_drivers() {
		return "Problemoj kun grafikaj peliloj";
	}

	public String nombre_de_error_de_config_mcforge() {
		return "Difektita agordo de MCForge";
	}

	public String nombre_de_error_de_monitor_lwjgl() {
		return "Malsukceso de vidiga reĝimo (LWJGL)";
	}

	public String nombre_de_fabricmc_runtime_error_provided_by() {
		return "Eraro de komencigo de FabricMC";
	}

	public String nombre_de_falta_module_jmps() {
		return "Mankantaj JPMS-moduloj";
	}

	public String nombre_de_faltar_de_clases() {
		return "Grave mankantaj klasoj";
	}

	public String nombre_de_faltas_dependencias_de_modlauncher() {
		return "Mankantaj dependecoj de ModLauncher";
	}

	public String nombre_de_java_versiones() {
		return "Nekongruaj versioj de Java";
	}

	public String nombre_de_faltar_de_kubejs_resourcepack() {
		return "Eraro de KubeJS-rimedo";
	}

	public String nombre_de_lenguaje_proveedor_check() {
		return "Nekongrua lingvo-provizanto";
	}

	public String nombre_de_faltar_de_liyhostictchctov() {
		return "Eraro de Litchhost";
	}

	public String nombre_de_malware_falso_crash_assistant() {
		return "Malvera detekto de malprogramoj";
	}

	public String nombre_de_mcforge_mod_sespechoso() {
		return "Trovo de suspekta modifo";
	}

	public String nombre_de_mods_duplicados_modlauncher() {
		return "Duoblaj modifoj en ModLauncher";
	}

	public String nombre_de_modules_duplicados_jmps() {
		return "Konfliktoj de JPMS-moduloj";
	}

	public String nombre_de_necesitas_sodium() {
		return "Iris bezonas Sodium";
	}

	public String nombre_de_no_puede_analizar_json_de_registro() {
		return "Ne eblas analizi la JSON-registron";
	}

	public String nombre_de_no_tiene_memoria() {
		return "Memoro ne sufiĉas";
	}

	public String nombre_de_null_pointer() {
		return "Eraro de nuligita indiko (NullPointerException)";
	}

	public String nombre_de_opciones_java_gc_invalidas() {
		return "Nevalidaj opcioj de Java GC";
	}

	public String nombre_de_optifine_obsoleta() {
		return "Malaktuala/nekonforma OptiFine";
	}

	public String nombre_de_60_segundo_trick() {
		return "Kritika servila tiko (60 sekundoj)";
	}

	public String nombre_de_servicio_de_modlauncher_no_funciona() {
		return "Malsukceso de ModLauncher-servoj";
	}

	public String nombre_de_spongemixin_configs_problematicos() {
		return "Problemaj SpongeMixing-agordoj";
	}

	public String nombre_de_theseus() {
		return "Theseus ne konformas";
	}

	public String nombre_de_watermedia_tl() {
		return "TLauncher ne estas subtenata de WATERMeDIA";
	}

	@Override
	public String auditorias_transformer() {
		return "Transformaj Kontroloj";
	}

	@Override
	public String auditorias_transformer_detectadas() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Jen estas la rezultoj de la enhavo de la Transformaj Kontroloj en la Vanilla-Lanĉilo. Ĝenerale, ĝi estas malpli preciza ol la StackTrace-analizilo, sed la Vanilla-Lanĉilo ne ĉiam havas enhavon por {}</b>";
	}

	@Override
	public String descripcionEscanerMCreator() {
		return "Ĉi tio kontrolas viajn modifojn por trovi tiujn kreitajn per MCreator. Kvankam la plejparto de la modifoj faritaj per MCreator estas bonaj kaj ekzistas multaj grandaj modifoj kreitaj per MCreator, foje ili havas problemojn kaj malbonan reputacion. Ĉi tio helpas ilin identigi. Rimarku, ke eĉ la tre alte valorigitaj povas fakte ne esti de MCreator; ekzemple, ili povas havi integriĝon kun MCreator.";
	}

	@Override
	public String escanear() {
		return "Skani";
	}

	@Override
	public String cargando() {
		return "Ŝarĝante";
	}

	@Override
	public String inicioApp() {
		return "Komenco de Ludo/Aplikaĵo";
	}

	@Override
	public String ajustesCrashDetector() {
		return "Agordoj de " + Statics.nombre_cd.obtener();
	}

	@Override
	public String confidencialidad() {
		return "Privateco";
	}

	@Override
	public String tooltip() {
		return "Ilustro";
	}

	@Override
	public String config() {
		return "Agordo";
	}

	@Override
	public String abrirCarpeta() {
		return "Malfermi Dosierujon";
	}

	@Override
	public String actualizar() {
		return "Ĝisdatigi";
	}

	@Override
	public String anadirRegistro() {
		return "Aldoni Registradon";
	}

	@Override
	public String usarIdiomaDelSistema() {
		return "Uzi sistem-lingvon";
	}

	@Override
	public String volver() {
		return "Reiri";
	}

	@Override
	public String colorFondo() {
		return "Fona koloro (#RRGGBB):";
	}

	@Override
	public String colorTexto() {
		return "Teksta koloro (#RRGGBB):";
	}

	@Override
	public String colorBoton() {
		return "Butona koloro (#RRGGBB):";
	}

	@Override
	public String colorCajaTexto() {
		return "Tekstokesta koloro (#RRGGBB):";
	}

	@Override
	public String colorEnlace() {
		return "Ligila koloro (#RRGGBB):";
	}

	@Override
	public String colorTitulosConsolas() {
		return "Konsoltitola koloro (#RRGGBB):";
	}

	@Override
	public String colorError() {
		return "Erara koloro (#RRGGBB):";
	}

	@Override
	public String colorAdvertencia() {
		return "Averto-koloro (#RRGGBB):";
	}

	@Override
	public String colorInfo() {
		return "Informa koloro (#RRGGBB):";
	}

	@Override
	public String colorTitulo() {
		return "Titola koloro (#RRGGBB):";
	}

	@Override
	public String colorEnlaceTexto() {
		return "Ligila teksta koloro (#RRGGBB):";
	}

	@Override
	public String transformacionDeMinecraftCodigo0() {
		return "Malfermu nur " + Statics.nombre_cd.obtener() + " dum malsukceso";
	}

	@Override
	public String activar_parche() {
		return "Aktivigi flikon";
	}

	@Override
	public String noHaySolucionDisponible() {
		return "Neniu solvo disponeblas";
	}

	@Override
	public String error() {
		return "eraro";
	}

	@Override
	public String error_al_eliminar_jar() {
		return "Eraro dum forigo de Jar";
	}

	@Override
	public String jar_eliminado_exitosamente() {
		return "Jar sukcese forigita";
	}

	@Override
	public String exito() {
		return "sukceso";
	}

	@Override
	public String eliminar() {
		return "forigi";
	}

	@Override
	public String error_al_eliminar_paquete() {
		return "Eraro dum forigo de pakaĵo";
	}

	@Override
	public String paquete_eliminado_exitosamente() {
		return "Pakaĵo sukcese forigita";
	}

	@Override
	public String eliminar_paquete() {
		return "Forigi pakaĵon";
	}

	@Override
	public String no_se_encontraron_mods_con_paquete() {
		return "Neniu mod kun pakaĵo trovita";
	}

	@Override
	public String no_se_puede_eliminar_paquete() {
		return "Ne eblas forigi la pakaĵon";
	}

	@Override
	public String eliminar_jar() {
		return "Forigi Jar";
	}

	@Override
	public String no_se_encontraron_mods_duplicados() {
		return "Neniu duobligita mod trovita";
	}

	@Override
	public String archivo_no_encontrado() {
		return "Dosiero ne trovita";
	}

	@Override
	public String directorio_eliminado() {
		return "Dosierujo forigita";
	}

	@Override
	public String error_al_eliminar_jar_anidado() {
		return "Eraro dum forigo de enigita Jar";
	}

	@Override
	public String archivo_interno_no_encontrado() {
		return "Interna dosiero ne trovita";
	}

	@Override
	public String archivo_eliminado() {
		return "dosiero forigita";
	}

	@Override
	public String error_al_eliminar_archivo() {
		return "eraro dum forigo de dosiero";
	}

	@Override
	public String archivo_externo_no_valido() {
		return "nevalida ekstera dosiero";
	}

	@Override
	public String elemento_mod_eliminado() {
		return "Mod-elemento forigita";
	}

	@Override
	public String error_al_reemplazar_jar_externo() {
		return "Eraro dum anstataŭigo de ekstera Jar";
	}

	@Override
	public String error_al_eliminar_elemento_mod() {
		return "eraro dum forigo de mod-elemento";
	}

	@Override
	public String error_al_eliminar_directorio() {
		return "eraro dum forigo de dosierujo";
	}

	@Override
	public String formato_invalido_para_jar_anidado() {
		return "nevalida formato por enigita Jar";
	}

	@Override
	public String jar_anidado_eliminado() {
		return "enigita Jar forigita";
	}

	@Override
	public String error_al_limpiar_temporales() {
		return "eraro dum purigo de provizoraj dosieroj";
	}

	@Override
	public String mensaje_de_trace_fatal_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Fina fatale spurmesaĝo (Ne tradukita):</b> ";
	}

	@Override
	public String mensaje_de_trace_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Fina spurmesaĝo (Ne tradukita):</b> ";
	}

	@Override
	public String solucionParaAdvertenciaFaltasClases() {
		return "Vi povas serĉi en la datumbazo WaifuNeoForge por trovi kromprogramojn. Elektu la ludversion, modŝarĝilon kaj klason. Uzu la plej similan kombinaĵon. Vi povas serĉi nur unufoje en unu minuto.";
	}

	@Override
	public String solucionFaltasClases() {
		return "Vi povas serĉi en la datumbazo WaifuNeoForge por trovi kromprogramojn. Elektu la ludversion, modŝarĝilon kaj klason. Uzu la plej similan kombinaĵon. Vi povas serĉi nur unufoje en unu minuto.";
	}

	@Override
	public String solucionParaJavaInstallar() {
		return "Ambaŭ lanĉiloj havas la ĝustajn versiojn de Java, sed ne ĉiujn; vi povas instali la ĝustan version de Java per la pakaĵadministrilo en via sistemo aŭ per la butonoj.";
	}

	@Override
	public String error_animacion_no_encontrada() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Modo kun Mankanta Animo: " + "</b>";
	}

	@Override
	public String nombre_de_error_animacion_minecraft() {
		return "NoSuchElementException (Eraro pri Mankanta Elemento) Mankas Animo";
	}

	@Override
	public String no_se_encontraron_mods_para_eliminar() {
		return "Ne trovis modojn por forigi";
	}

	@Override
	public String opcionesGCInvalidas() {
		return "Anstataŭi konfliktantajn GC-opciojn per -XX:+UseG1GC";
	}

	@Override
	public String aumentarMemoriaHeap() {
		return "Pligrandigu la grandon de la heap-memoro uzante la opcio -Xmx.";
	}

	@Override
	public String aumentarMemoriaPermgen() {
		return "Pligrandigu la grandon de la permgen-memoro uzante la opcio -XX:MaxPermSize.";
	}

	@Override
	public String utilizarJVM64Bits() {
		return "Uzu 64-bitan JVM por pliigi la haveblan memoron.";
	}

	@Override
	public String optimizarCodigo() {
		return "Optimizu la kodon por malpliigi la memoruzadon kaj plibonigi la efikecon.";
	}

	@Override
	public String utilizarRecolectorBasuraEficiente() {
		return "Uzu efikan rubobruligon por malpliigi la paŭzojn en la aplikaĵo.";
	}

	@Override
	public String modulos() {
		return "Moduloj";
	}

	@Override
	public String paquete() {
		return "Pakaĵo";
	}

	@Override
	public String solucionRegistrosMalMapeados() {
		return "Manqas kelkaj ID-oj. Komunaj kialoj estas mankantaj modoj aŭ datumoj pri objektoj. Komunaj datumbibliotekoj estas datafiedcontents/ kaj kubejs/ aŭ aliaj mod-bibliotekoj.";
	}

	@Override
	public String nombre_de_registros_mal_mapeados() {
		return "malbone mapitaj registriĝoj";
	}

	public String mensajeCierreAuthMe() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La kromprogramo 'AuthMe' ne sukcesis ŝargi kaj haltigis la servilon.</b> ";
	}

	public String nombreProblemaCierreAuthMe() {
		return "Problemo pri haltigo pro AuthMe";
	}

	public String solucionCierreAuthMe() {
		return "La regulo 'stopServer' ŝanĝis al 'true'.";
	}

	public String solucionConfigurarPluginAuthMe() {
		return "Agordu la kromprogramon AuthMe (plugins/AuthMe/config.yml)";
	}

	public String solucionInstalarVersionDiferenteAuthMe() {
		return "Instalu alian version de la kromprogramo 'AuthMe'";
	}

	public String solucionEliminarPluginAuthMe() {
		return "Forigu la kromprogramon 'AuthMe'";
	}

	@Override
	public String mensajeProblemaCargaMultiverso(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La mondo '" + nombreMundo
				+ "' ne povis ŝargi ĉar ĝi enhavas erarojn kaj verŝajne estas difektita.</b> ";
	}

	@Override
	public String nombreProblemaCargaMultiverso() {
		return "Problemeco pri ŝarĝo de Multiverse-mondo";
	}

	@Override
	public String solucionRepararMundo(String nombreMundo) {
		return "Riparu la mondo '" + nombreMundo + "', ekzemple per Minecraft Region Fixer aŭ MCEdit.";
	}

	@Override
	public String solucionEliminarCarpetaMundo(String nombreMundo) {
		return "Forigu la dosierujon de la mondo '" + nombreMundo + "'.";
	}

	@Override
	public String mensajeConfiguracionPermissionsEx() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La agordo de la kromprogramo 'PermissionsEx' estas nesprava.</b> ";
	}

	@Override
	public String nombreProblemaConfiguracionPermissionsEx() {
		return "Agordoproblemo de PermissionsEx";
	}

	@Override
	public String solucionConfigurarPermissionsEx() {
		return "Agordu la kromprogramon PermissionsEx (plugins/PermissionsEx/permissions.yml)";
	}

	@Override
	public String solucionEliminarPluginPermissionsEx() {
		return "Forigu la kromprogramon 'PermissionsEx'";
	}

	@Override
	public String mensajeNombrePluginAmbiguo(String nombrePlugin, String primerPath, String segundoPath) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Estas pluraj kromprogramdosieroj kun la nomo '"
				+ nombrePlugin + "': '" + primerPath + "' kaj '" + segundoPath + "'.</b> ";
	}

	@Override
	public String nombreProblemaNombrePluginAmbiguo() {
		return "Nepreciza kromprogramnomo";
	}

	@Override
	public String solucionEliminarPlugin(String nombrePlugin) {
		return "Forigu la kromprogramon '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeCargaChunk() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Okazis escepto dum la mondo ŝargis chunk-ojn. Se ĝi ekzistas por via platformo, eble FeatureRecycler povas solvi la problemon. https://www.curseforge.com/minecraft/mc-mods/feature-recycler</b>";
	}

	@Override
	public String nombreProblemaCargaChunk() {
		return "Eraro dum ŝarĝado de chunk-oj";
	}

	@Override
	public String solucionEliminarChunk() {
		return "Forigu la probleman chunk-on de la mondo, ekzemple per MCEdit aŭ forigante la regionan dosieron.";
	}

	@Override
	public String mensajeExcepcionComandoPlugin(String nombrePlugin, String comando) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' ne povas plenumi la komandon '/" + comando + "'.</b> ";
	}

	@Override
	public String nombreProblemaExcepcionComandoPlugin() {
		return "Eraro dum plenumo de kromprogramkomando";
	}

	@Override
	public String solucionInstalarVersionDiferentePlugin(String nombrePlugin) {
		return "Instalu diferenan version de la kromprogramo '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeDependenciaPluginUnica(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' bezonas la dependecon '" + dependencia + "'.</b> ";
	}

	@Override
	public String mensajeDependenciaPluginMultiples(String nombrePlugin, List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0)
				deps.append(", ");
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' mankas jenajn dependecojn: " + deps.toString() + ".</b> ";
	}

	@Override
	public String nombreProblemaDependenciaPlugin() {
		return "Mankanta kromprogramdependeco";
	}

	@Override
	public String solucionInstalarPlugin(String nombrePlugin) {
		return "Instalu la kromprogramon '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeVersionAPIIncompatible(String nombrePlugin, String versionAPI) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' postulas API-version '" + versionAPI + "' kiu ne estas kongrua kun la nuna servilo.</b> ";
	}

	@Override
	public String nombreProblemaVersionAPIIncompatible() {
		return "Nekongrua API-versio";
	}

	@Override
	public String solucionInstalarVersionServidor(String version) {
		return "Instalu version '" + version + "' de via servila programaro.";
	}

	@Override
	public String mensajeMundoDuplicado(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La mondo '" + nombreMundo
				+ "' estas duplikato de alia mondo kaj ne povas esti ŝargita.</b> ";
	}

	@Override
	public String nombreProblemaMundoDuplicado() {
		return "Duplikata mondo";
	}

	@Override
	public String solucionEliminarUID(String nombreMundo) {
		return "Forigu la dosieron 'uid.dat' en la mondo '" + nombreMundo + "'";
	}

	@Override
	public String solucionEliminarMundo(String nombreMundo) {
		return "Forigu la mondodossieron '" + nombreMundo + "'";
	}

	/**
	 * Redonas la erarmesaĝon por problemaj entoj aŭ blokontoj, detale priskribante
	 * la riparo-paŝojn laŭ la platformo.
	 */
	@Override
	public String mensajeTickingEntidadBloque(String nombre, String tipo, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		String color = config.obtenerColorError();

		// Ĉefa mesaĝo: Nur la priskriba teksto havas la erarkoloron
		String mensajeBase = "<span style='color:#" + color + "'>La Ento aŭ Blokento '</span>" + nombre
				+ "<span style='color:#" + color + "'>' de la tipo '</span>" + tipo + "<span style='color:#" + color
				+ "'>' ĉe la loko </span>" + coords + "<span style='color:#" + color
				+ "'> kaŭzas ticking-erarojn.</span><br><br>";

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>" + "Ripar-instrukcioj:<br>"
				+ "1. **MCForge**: Iru al '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Iru al 'config/neoforge-server.toml'.<br>"
				+ "   *(Noto: En lokaj ludoj/Singleplayer, la mondoj estas en la dosierujo 'saves')*.<br>"
				+ "3. Ŝanĝu **removeErroringBlockEntities** kaj **removeErroringEntities** al **true**.<br><br>"
				+ "Aliaj ebloj:<br>" + "- **MCEdit**: Uzu ĝin por mane forigi la enton ĉe la indikitaj koordinatoj.<br>"
				+ "- **Neruina (Mod)**: Povas eviti la kraŝon, sed ne ĉiam funkcias kaj povas malfaciligi la debug-adon kiam instalite."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreProblemaTickingEntidadBloque() {
		return "Erara bloka ento";
	}

	@Override
	public String solucionEliminarEntidadBloque(String nombre, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		return "Forigu la enton '" + nombre + "' je la koordinatoj " + coords + " per MCEdit aŭ rekte en la mondo.";
	}

	@Override
	public String mensajeModDuplicadoFabric(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
				+ "' havas plurajn versiojn instalitajn.</b> ";
	}

	@Override
	public String nombreProblemaModDuplicadoFabric() {
		return "Duplikita kromprogramo en Fabric";
	}

	@Override
	public String solucionEliminarModDuplicado(String rutaMod) {
		return "Forigu la duplikitan kromprogramdosieron: " + rutaMod;
	}

	@Override
	public String mensajeModIncompatible(String primerMod, String segundoMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramoj '" + primerMod + "' kaj '"
				+ segundoMod + "' ne estas reciproke kongruaj.</b> ";
	}

	@Override
	public String nombreProblemaModIncompatibleFabric() {
		return "Nekongrua kromprogramo en Fabric";
	}

	@Override
	public String solucionEliminarMod(String nombreMod) {
		return "Forigu la kromprogramon '" + nombreMod + "'";
	}

	@Override
	public String mensajeModFatal(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
				+ "' havas gravan eraron kaj ne povas ruli.</b> ";
	}

	@Override
	public String nombreProblemaModFatal() {
		return "Kromprogramo kun grava eraro";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>Jenaj kromprogramoj estas bezonataj sed mankas: "
				+ deps.toString() + ".</b>";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod, String dependencia, String version) {
		if (version == null || version.isEmpty()) {
			return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
					+ "' postulas la kromprogramon '" + dependencia + "' kiel dependecon.</b>";
		} else {
			return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
					+ "' postulas la kromprogramon '" + dependencia + "' en versio " + version + ".</b>";
		}
	}

	@Override
	public String nombreProblemaDependenciaMod() {
		return "Mankanta kromprogramdependeco";
	}

	@Override
	public String solucionInstalarMod(String nombreMod) {
		return "Instalu la kromprogramon '" + nombreMod + "'";
	}

	@Override
	public String solucionInstalarModConVersion(String nombreMod, String version) {
		return "Instalu la kromprogramon '" + nombreMod + "' kun versio " + version;
	}

	@Override
	public String mensajePluginTickingRegionalSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' ne kongruas kun la regiona takto de Folia.</b> ";
	}

	@Override
	public String mensajePluginTickingRegionalPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj ne kongruas kun la regiona takto de Folia: ");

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
		return "Kromprogramo nekongrua kun regiona takto";
	}

	@Override
	public String solucionInstalarSoftwareSinTickingRegional(String software) {
		return "Instalu version sen regiona takto, ekzemple " + software;
	}

	@Override
	public String mensajeModFaltanteEnDatapackSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Manko de mod '" + nombreMod
				+ "' en la datumasko.</b>";
	}

	@Override
	public String mensajeModFaltanteEnDatapackPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj modoj mankas en la datumasko: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" kaj ");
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
		return "Modo mankanta en datumasko";
	}

	@Override
	public String mensajeModExcepcionSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
				+ "' kaŭzis eraron.</b>";
	}

	@Override
	public String mensajeModExcepcionPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj kaŭzis erarojn: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" kaj ");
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
		return "Forge-kromprogramo kun Eraro";
	}

	@Override
	public String solucionInstalarVersionDiferenteMod(String nombreMod) {
		return "Instalu alian version de la kromprogramo '" + nombreMod + "'";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftSingular(String nombreMod, String versionMC) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
				+ "' ne estas kongrua kun Minecraft versio " + versionMC + ".</b>";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftPlural(List<String> mods, List<String> versionesMC) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj ne estas kongruaj kun iliaj Minecraft-versioj: ");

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
		return "Ne kongrua kromprogramo kun Minecraft";
	}

	@Override
	public String solucionInstalarVersionForge(String versionMC) {
		return "Instalu Forge-version kongruan kun Minecraft " + versionMC;
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombreMod
				+ "' mankas kaj necesas por ŝargi la mondon aŭ kromprogramon.</b>";
	}

	@Override
	public String nombreProblemaDependenciaModFaltante() {
		return "Mankanta kromprogramo";
	}

	@Override
	public String mensajeWorldModFaltanteSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La mondo estis konservita kun kromprogramo '"
				+ nombreMod + "', kiu nun mankas.</b>";
	}

	@Override
	public String mensajeWorldModFaltantePlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("La mondo estis konservita kun jenaj kromprogramoj, kiuj nun mankas: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" kaj ");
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
		return "Mankanta kromprogramo en la mondo";
	}

	@Override
	public String mensajeVersionModMundoSingular(String nombreMod, String versionEsperada, String versionActual) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La mondo estis konservita kun kromprogramo '"
				+ nombreMod + "' versio " + versionEsperada + ", sed nun estas uzata versio " + versionActual + ".</b>";
	}

	@Override
	public String mensajeVersionModMundoPlural(List<String> mods, List<String> versionesEsperadas,
			List<String> versionesActuales) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj havas versiodiferencojn en la konservita mondo: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" kaj ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (Konservita: ").append(versionesEsperadas.get(i)).append(", Nuntempa: ")
					.append(versionesActuales.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaVersionModMundo() {
		return "Versia nekongruo de kromprogramo en konservita mondo";
	}

	@Override
	public String mensajeVersionDowngrade() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Vi provis ŝargi mondon kreitan per pli nova versio de Minecraft.</b>";
	}

	@Override
	public String nombreProblemaVersionDowngrade() {
		return "Klopodo ŝargi mondon el pli nova versio";
	}

	@Override
	public String solucionVersionDowngrade() {
		return "Instalu pli novan version de Minecraft.";
	}

	@Override
	public String solucionGenerarNuevoMundo() {
		return "Kreu novan mondon.";
	}

	@Override
	public String mensajeDependenciaPluginFaltanteSingular(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' postulas jenan dependecon: '" + dependencia + "'.</b>";
	}

	@Override
	public String mensajeDependenciaPluginFaltantePlural(List<String> plugins, List<String> dependencias) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj postulas neinstalitajn dependecojn: ");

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
		return "Kromprogramo kun mankanta dependeco";
	}

	@Override
	public String mensajePluginIncompatibleSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' ne estas kongrua kun la nuna servila versio.</b>";
	}

	@Override
	public String mensajePluginIncompatiblePlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj ne estas kongruaj kun la nuna servila versio: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" kaj ");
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
		return "Nekongrua kromprogramo kun PocketMine-MP";
	}

	@Override
	public String mensajePluginEjecucionSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La kromprogramo '" + nombrePlugin
				+ "' kaŭzis eraron dum plenumo.</b>";
	}

	@Override
	public String mensajePluginEjecucionPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Jenaj kromprogramoj kaŭzis erarojn dum plenumo: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" kaj ");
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
		return "Kromprogramo kun rultempa eraro";
	}

	@Override
	public String nombreLegacyRandomSourceMultiHilos() {
		return "Multobla hilo en LegacyRandomSource";
	}

	@Override
	public String mensajeLegacyRandomSourceMultiHilos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Kelkaj hiloj aliras la klason LegacyRandomSource samtempe. Por pluaj informoj, uzu la modon 'Unsafe World Random Access Detector' aŭ 'C2ME'.</b>";
	}

	@Override
	public String desdeUltimoExito() {
		return "Ekde lasta sukceso";
	}

	@Override
	public String noHayCambios() {
		return "Neniu ŝanĝo";
	}

	@Override
	public String desdeUltimoIntento() {
		return "Ekde lasta provo";
	}

	@Override
	public String fallo() {
		return "Malsukcesis";
	}

	@Override
	public String diferentesDeLasMods() {
		return "Malsama de la kromprogramoj";
	}

	@Override
	public String historialDeMods() {
		return "Mod-historio";
	}

	@Override
	public String archivo0() {
		return "Dosiero0";
	}

	@Override
	public String archivo1() {
		return "Dosiero1";
	}

	@Override
	public String comparar() {
		return "Kompari";
	}

	@Override
	public String seleccionarDosArchivos() {
		return "Elektu du dosierojn";
	}

	@Override
	public String archivoExito() {
		return "Sukcesa dosiero";
	}

	@Override
	public String archivoFalla() {
		return "Fiaska dosiero";
	}

	@Override
	public String errorComparandoArchivos() {
		return "Eraro dum komparo de dosieroj";
	}

	@Override
	public String comparando() {
		return "Komparante";
	}

	@Override
	public String con() {
		return "kun";
	}

	@Override
	public String descripcionPanelHistoriaMods() {
		return "<html><body style='font-family: sans-serif; font-size: 12px;'>"
				+ "<p><b>Panelo por MOD-historia komparo</b></p>"
				+ "<p>Tiu ĉi panelo ebligas al vi kompari du listojn de MOD-oj el diversaj sesioj. Elektu unu dosieron el la maldekstra kolumno kaj alian el la dekstra por vidi ŝanĝojn inter ambaŭ versioj.</p>"

				+ "<h3>Kiel uzi:</h3>" + "<ol>"
				+ "<li><b>Dosierselektado:</b> Klaku la radiobutonojn apud la dosiernomoj. Dosieroj finitaj per <span style='color: #4CAF50; font-weight: bold;'>.exito</span> indikas sukcesajn sesiojn, dum tiuj kun <span style='color: #F44336; font-weight: bold;'>.falla</span> montras fiaskojn.</li>"

				+ "<li><b>Aŭtomata komparo:</b> Premante butonon 'Kompari', la sistemo analizos la du listojn kaj montramos kiujn MOD-ojn oni aldonis (+) aŭ forigis (-).</li>"

				+ "<li><b>Rezultmontrado:</b> La rezultoj estas prezentitaj en HTML-kolora formato: " + "<ul>"
				+ "<li><span style='color: green;'>+ Aldonita MOD</span></li>"
				+ "<li><span style='color: red;'>- Forigita MOD</span></li>" + "</ul></li>" + "</ol>"

				+ "<h3>Ĉefaj funkcioj:</h3>" + "<ul>"
				+ "<li>Subtenas ajnan kombinaĵon de sukcesaj/malsukcesaj dosieroj.</li>"
				+ "<li>Bidirektaj diferencoj por preciza sekvo de ŝanĝoj.</li>"
				+ "<li>Rulumilo inkluzive por longaj MOD-listoj.</li>"
				+ "<li>Integriĝas kun klarigaj bildoj por plibonigi vidan komprenon.</li>" + "</ul>"

				+ "<p>Evoluinta kun <3️ por helpi vin sekvi ŝanĝojn en via agordo.</p>" + "</body></html>";
	}

	@Override
	public String tieneErrorIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eblas, ke vi havas problemon rilatantan al IPv6. " + "Estas du solvoj: "
				+ "1) Aldonu la JVM-argumenton <code>-Djava.net.preferIPv4Stack=true</code> al via lanĉilo, aŭ "
				+ "2) Uzu la butonon 'QuickFix' en " + Statics.nombre_cd.obtener()
				+ " por apliki korekton, kiu aŭtomate ŝaltas tiun agordon." + "</b>";
	}

	@Override
	public String parcheIPv4() {
		return "IPv4/6 Korekto";
	}

	@Override
	public String carpetaHMCL() {
		return "HMCL Dosierujo (Nur por HelloMineCraftLauncher)";
	}

	@Override
	public String descripcionCurseforge() {
		return "Noto: Ne estas kreita loko se aktivigas \"Preterlasi Lanĉilon\" en Agordoj > Minecraft";
	}

	@Override
	public String descripcionPrism() {
		return "Prism/MultiMC/PolyMC/PollyMC/UltimMC/Derivaĵoj: Alklaku per dekstra butono sur la instanco kaj elektu \"Redakti Instancon\". En la malfermita fenestro serĉu sekcion \"Minecraft-a loko\" aŭ similan.<br>"
				+ "Ĉi tiuj lokoj enhavas norman eliron (STDOUT), kiu gravas por diagnozi erarojn.";
	}

	@Override
	public String descripcionHMCL() {
		return "HMCL (HelloMinecraftLauncher): Devus elekti la dosierujon kie HMCL estas instalita kaj trovi la dosierujon \".hmcl\". La HMCL-lokoj estas konservata tie kaj enhavas gravajn informojn pri eraroj.<br>";
	}

	@Override
	public String descripcionFenix() {
		return "LauncherFenix: La lanĉilo havas fakon por evoluo montranta detalan lokon. Ĝin trovu en la agorda menuo de la lanĉilo.";
	}

	@Override
	public String descripcionATLauncher() {
		return "ATLauncher: Ekzistas elireta fenestro kun lokoj. Ĝi havas butonojn por kopii kaj alŝuti ilin. Lokoj estas generitaj aŭtomate dum ludo kaj enhavas gravajn diagnozajn informojn.";
	}

	@Override
	public String descripcionGDLauncher() {
		return "GDLauncher: Dekstre klaku sur la instanco kaj elektu \"Agordoj\". Poste iru al la loko-sekcio por vidi gravan informon el la norma eliro (STDOUT).";
	}

	@Override
	public String descripcionLinksMarkdown() {
		return "Markdown-ligiloj: Algluu ajnan Markdown-formatan ligilon al loko-tiedoj. La sistemo provos aŭtomate ekstrakti lokajn ligilojn (latest.log, launcher_log.txt, debug.log ktp.) kaj analizi ilin.";
	}

	@Override
	public String noRegistroLauncherTitulo() {
		return "Loko de Lanĉilo ne trovita";
	}

	@Override
	public String imagenNoEncontrada() {
		return "Bildo ne trovita";
	}

	@Override
	public String noRegistroDeLauncher() {
		return "ĜENERALA: Elektu la tipon de lanĉilo kiun vi uzas. La loko-dosieroj de lanĉilo (launcher_log.txt, stdout, ktp.) enhavas gravajn erarinformojn, kiujn latest.log ne montras. "
				+ Statics.nombre_cd.obtener()
				+ " ne povas legi viajn loko-dosierojn — eble mankas loko-dosiero kaj vi devas alglui la lokon.<br>"
				+ "Por pli da informo, vidu <a href=\"https://github.com/HMCL-dev/HMCL/issues/2663 \">tiun problemon</a>. Ĉi tiuj lokoj enhavas la norman eliron (STDOUT) necesa por diagnozi multajn erartipojn.";
	}

	@Override
	public String faltar_de_clases_create() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mankas klaso(j) el Create. Create multe ŝanĝis — multaj klasoj estas forigitaj. Ĉefe ekde Create 6 (februaro 2025), aldonaĵoj por pli fruaj versioj ne plu funkcias. QuickFix ne havas solvon por ĉi tiu problemo. Vi devas ĝisdatigi viajn Create-aldonaĵojn, forigi malnovajn aŭ uzi la ĝustan Create-version por viaj dezirataj aldonaĵoj.</b>";
	}

	@Override
	public String faltar_de_clases_epicfight() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mankas klaso(j) el EpicFight. EpicFight multe ŝanĝis — multaj klasoj estas forigitaj. QuickFix ne havas solvon por ĉi tiu problemo. Vi devas ĝisdatigi viajn EpicFight-aldonaĵojn, forigi malnovajn aŭ uzi la ĝustan EpicFight-version por viaj dezirataj aldonaĵoj.</b>";
	}

	@Override
	public String openJ9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>OpenJ9 を使用していますが、このアプリケーションは OpenJ9 をサポートしていません。多くのアプリ（このアプリも含む）は JVM 実装の違いにより OpenJ9 に対応していません。QuickFix ではこの問題を自動的に解決できません。Oracle JDK、OpenJDK Hotspot、またはその他の推奨代替 JDK をインストールする必要があります。</b>";
	}

	@Override
	public String necesitasJDK11() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>このアプリのバージョンは正常に動作するために Java 11 (JDK 11) が必要です。現在、互換性のない古いバージョンの Java を使用しています。QuickFix では Java のアップグレードは自動的に行えません。解決策に記載されたリンクから JDK 11 またはそれ以上の互換性のあるバージョンをダウンロード・インストールする必要があります。</b>";
	}

	@Override
	public String memoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>メモリを過剰に割り当てており、システムリソースが不足しています。これは、システムの実装容量を超える RAM を指定した場合や、大容量メモリを扱えない 32 ビット JVM を使用している場合に発生します。</b>";
	}

	@Override
	public String recomendacionMemoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>この問題を解決するには、アプリに割り当てるメモリ量を減らしてください。推奨される最大値はシステムによりますが、一般的に全 RAM の 70～80％を超えないようにしてください。32 ビット JVM を使用している場合、物理 RAM の量に関係なく、上限は約 2～3 GB です。</b>";
	}

	@Override
	public String disminuirMemoriaHeap() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>アプリに割り当てられたヒープメモリを減らすには、ランチャーの設定を開き、RAM オプションを探します。最大値 (Xmx) を適切な量に下げてください。例：8GB の RAM がある場合、3～4GB を割り当てます。16GB の場合、6～8GB が適切です。OS や他のプログラムのために十分なメモリを残すことを忘れないでください。</b>";
	}

	@Override
	public String forgeArchivosFaltantes(String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Famas gravaj dosieroj de Forge. La dosiero '"
				+ archivo
				+ "' ne troviĝas en via instalo. Tio okazas kutime se la instalo de Forge ĉesis aŭ gravaj dosieroj forviŝiĝis. QuickFix ne povas denove trovi tiujn dosierojn aŭtomate. Vi devas reinstali Forge per la oficiala instalejo.</b>";
	}

	@Override
	public String forgeVersionNoEncontrada(String version, String archivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Forge ne povas trovi la bezonatan version de Minecraft. Versio " + version
				+ " estas bezonata sed ne troviĝas en dosiero '" + archivo
				+ "'. Tio okazas se ekzistas nekongruo inter via Minecraft-versio kaj via Forge-versio. Certiĝu, ke vi elŝutis la ĝustan Forge-version por via Minecraft-versio.</b>";
	}

	@Override
	public String forgeTargetFmlclientNoEncontrado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La celo 'fmlclient' bezonata por lanĉi Forge ne troviĝas. Tio indikas nekompletan aŭ difektitan Forge-instalon. Eble gravaj dosieroj ne ĝuste instaliĝis. Vi devas reinstali Forge per la oficiala instalejo.</b>";
	}

	@Override
	public String forgeClaseMinecraftFaltante() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La ĉefa Minecraft-klaso ne troviĝas en la klasŝarĝilo. Tio kutime indikas nekompletan Forge-instalon aŭ konflikton kun aliaj kromprogramoj. Eble dosieroj de Minecraft difektiĝis dum la instalo. Vi devas reinstali Forge ĝuste.</b>";
	}

	@Override
	public String forgeInstallacionNoCompleta() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La Forge-instalo ne estas plena. Tio povas okazi pro interrompita instalo, forviŝitaj dosieroj aŭ nekongruo kun via Minecraft-versio. Forge bezonas specifajn dosierojn por funkcii, sed iuj el ili mankas nun.</b>";
	}

	@Override
	public String nombre_de_forge_instalacion_no_completa() {
		return "Nekompleta Forge-instalo";
	}

	@Override
	public String solucion_para_forge_instalacion_no_completa() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Por solvi tion, reinstalu Forge ĝuste. Certiĝu pri la ĝusta versio por via Minecraft-versio kaj plenumu la instalprocezon sen interrompo.</b>";
	}

	@Override
	public String descargar_forge_oficial() {
		return "Elŝuti Forge Oficiale";
	}

	@Override
	public String reinstalar_forge_correctamente() {
		return "Kiel Reininstali Forge Ĝuste";
	}

	@Override
	public String instrucciones_reinstalar_forge() {
		return "<html><body style='width: 500px;'>" + "<h3 style='color:#" + config.obtenerColorTitulo()
				+ "'>Instrukcioj por Reininstali Forge:</h3>" + "<ol>"
				+ "<li>Elŝutu la ĝustan Forge-instalejon el la oficiala retejo (rekomendita versio por via Minecraft)</li>"
				+ "<li>Fermu vian Minecraft-lanĉilon tute</li>"
				+ "<li>Ĉerpu la Forge-instalejon kiel administranto</li>"
				+ "<li>Elektu 'Installer' (ne 'Installer (run client)')</li>"
				+ "<li>Elektu vian Minecraft-profilan dosierujon en la lanĉilo</li>"
				+ "<li>Premu 'OK' kaj atendu plenan instalon</li>"
				+ "<li>Restartigu vian lanĉilon kaj kontrolu ke Forge aperas en la profila listo</li>" + "</ol>"
				+ "<p><b>Grava:</b> Se vi uzas ĉefan lanĉilon, certiĝu ke vi elektis la ĝustan profilan dosierujon.</p>"
				+ "</body></html>";
	}

	@Override
	public String titulo_instrucciones_reinstaler_mcforge() {
		return "Instrukcioj por Reininstali Forge";
	}

	@Override
	public String error_enlace_insatisfecho(String nombreBiblioteca) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Eraro pri nesolvita ligilo: Malsukcesis ŝargi bibliotekon " + nombreBiblioteca
				+ ". Eblaj solvoj:<br/><br/>"
				+ "a) Aldonu la dosierujon kun la komuna biblioteko al -Djava.library.path aŭ -Dorg.lwjgl.librarypath.<br/>"
				+ "b) Aldonu la JAR-dosieron kun la komuna biblioteko al la classpath.<br/><br/>"
				+ "Tiu eraro okazas kiam Minecraft ne povas trovi gravajn dosierojn por sia funkciado. "
				+ "Ĝi kutime okazas pro neprofunda instalo aŭ permesaj problemoj de la sistemo.</b>";
	}

	@Override
	public String nombre_de_error_enlace_insatisfecho() {
		return "Eraro pri nesolvita ligilo";
	}

	@Override
	public String solucion_para_error_enlace_insatisfecho() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Malsukcesis ŝargi bibliotekon. Eblaj solvoj:<br/><br/>"
				+ "a) Aldonu la dosierujon kun la komuna biblioteko al -Djava.library.path aŭ -Dorg.lwjgl.librarypath.<br/>"
				+ "b) Aldonu la JAR-dosieron kun la komuna biblioteko al la classpath.<br/><br/>"
				+ "Tiuj teknikaj solvoj estas por spertaj uzantoj. Plej multaj uzantoj devus provi "
				+ "reinstali Minecraft antaŭ ol ŝanĝi tiujn parametrojn.</b>";
	}

	@Override
	public String problema_mesa_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mesa/llvmpipe programara renderilo detektita</b><br/><br/>"
				+ "Minecraft uzas Mesa/llvmpipe programaran renderilon anstataŭ hardvara akcelado. "
				+ "Tio kaŭzas LWJGL-malfunkciojn kaj estas ofta sur Solaris/Illumos, SPARC kaj sistemoj sen kongrua GPU.<br/><br/>"
				+ "<i>Programara renderilo estas tre malrapida kaj ne subtenas ĉiujn OpenGL-funkciojn "
				+ "kiujn Minecraft bezonas. Se vi havas kongruan GPU, certigu ke la stiriloj estas ĝuste instalitaj.</i>";
	}

	@Override
	public String nombre_problema_mesa() {
		return "Mesa/llvmpipe programara renderilo";
	}

	@Override
	public String solucion_para_problema_mesa_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Programara renderilo detektita. Eblaj solvoj:<br/><br/>"
				+ "a) Instalu GPU-stirilojn kongruajn kun OpenGL 3.2+.<br/>"
				+ "b) Se vi ne havas kongruan GPU, konsideru sistemon kun hardvara akcelado.<br/>"
				+ "c) Sur Solaris/Illumos, kontrolu ke Mesa kaj llvmpipe estas ĝisdatigitaj.<br/><br/>"
				+ "Programara renderilo ne taŭgas por Minecraft.</b>";
	}

	@Override
	public String biblioteca_nativa_faltante(String metodoNativo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mankanta nativa biblioteko: nativa metodo " + metodoNativo
				+ " ne povas esti ligita. Tio okazas kiam LWJGL ne havas nativajn bibliotekojn por via platformo. "
				+ "Ofta sur Solaris/Illumos, SPARC kaj platformoj ne subtenataj de LWJGL.</b>";
	}

	@Override
	public String nombre_biblioteca_nativa_faltante() {
		return "Mankanta nativa biblioteko";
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

	// ==================== Error Backend Grafico No Disponible ====================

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
		return "<b style='color:#" + config.obtenerColorError() + "'>ID-Konflikto: La ID <strong>" + id
				+ "</strong> jam okupita de <strong>" + modOrigen + "</strong> dum provo aldoni <strong>" + modDestino
				+ "</strong>. Tio okazas kiam du kromprogramoj provas uzi la saman ID por malsamaj elementoj.</b>";
	}

	@Override
	public String conflicto_id_maximo() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La maksimuma permesita ID-ĝamo estas transpasita. Tio okazas kiam kromprogramoj provas registri blokojn aŭ erojn kun ID-oj ekster la permesita ĉirkaŭĵeto por via Minecraft-versio.</b>";
	}

	@Override
	public String nombre_de_conflicto_ids() {
		return "ID-Konflikto";
	}

	@Override
	public String solucion_maximo_rango() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Por solvi tion en Minecraft 1.12.2, instalu <a href='https://www.curseforge.com/minecraft/mc-mods/justenoughids'>JustEnoughIDs</a>. Por 1.7.10, uzu <a href='https://www.curseforge.com/minecraft/mc-mods/endless-ids'>EndlessIDs</a>.</b>";
	}

	@Override
	public String solucion_colision_id() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Uzu ilojn kiel <a href='https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/1291014-idfix-and-idfix-minus-mods-for-resolving-id'>IdFix Minus</a> aŭ <a href='https://github.com/SS111/Minecraft-ID-Resolver'>Minecraft-ID-Resolver</a> por solvi ID-konfliktojn.</b>";
	}

	@Override
	public String instalar_justenoughids() {
		return "Instali JustEnoughIDs";
	}

	@Override
	public String instalar_endlessids() {
		return "Instali EndlessIDs";
	}

	@Override
	public String usar_idfix_minus() {
		return "Uzi IdFix Minus aŭ IdFix";
	}

	@Override
	public String usar_minecraft_id_resolver() {
		return "Uzi Minecraft-ID-Resolver";
	}

	@Override
	public String ver_documentacion_jp() {
		return "Vidi la japanan dokumenton";
	}

	@Override
	public String escanearDeMCreator() {
		return "Skani MCreator";
	}

	@Override
	public String tituloArbolDeMods() {
		return "Modula kaj Klasa Arbo";
	}

	@Override
	public String tipoBusqueda() {
		return "Tipo";
	}

	@Override
	public String filtroTodos() {
		return "Ĉiuj";
	}

	@Override
	public String filtroPaquetes() {
		return "Pakaĵoj";
	}

	@Override
	public String filtroClases() {
		return "Klasoj";
	}

	@Override
	public String filtroMetodos() {
		return "Metodoj";
	}

	@Override
	public String filtroCampos() {
		return "Kampoj";
	}

	@Override
	public String filtroReferenciasCampo() {
		return "Referencoj de kampo";
	}

	@Override
	public String filtroReferenciasMetodo() {
		return "Referencoj de metodo";
	}

	@Override
	public String filtroReferenciasClase() {
		return "Referencoj de klaso";
	}

	@Override
	public String tipBuscar() {
		return "Tajpu ĉi tie por serĉi en la modarbo";
	}

	@Override
	public String botonBuscar() {
		return "Serĉi";
	}

	@Override
	public String botonResetearArbol() {
		return "Reŝargi arbon";
	}

	@Override
	public String modsCargados() {
		return "Ŝarĝitaj modoj";
	}

	@Override
	public String clases() {
		return "Klasoj";
	}

	@Override
	public String metodos() {
		return "Metodoj";
	}

	@Override
	public String campos() {
		return "Kampoj";
	}

	@Override
	public String referencias() {
		return "Referencoj";
	}

	@Override
	public String resultadosBusqueda() {
		return "Serĉrezultoj";
	}

	@Override
	public String buscarReferencias() {
		return "Serĉi referencojn";
	}

	@Override
	public String referenciasMod() {
		return "Referencoj de mod";
	}

	@Override
	public String referenciasClase() {
		return "Referencoj de klaso";
	}

	@Override
	public String referenciasMetodo() {
		return "Referencoj de metodo";
	}

	@Override
	public String referenciasCampo() {
		return "Referencoj de kampo";
	}

	@Override
	public String noSeEncontraronReferencias() {
		return "Neniu referenco trovita";
	}

	@Override
	public String detalleMod() {
		return "Detaloj de mod:";
	}

	@Override
	public String ubicacion() {
		return "Loko";
	}

	@Override
	public String nombres() {
		return "Nomoj";
	}

	@Override
	public String modulo() {
		return "Modulo";
	}

	@Override
	public String detalleClase() {
		return "Detaloj de klaso:";
	}

	@Override
	public String detalleMetodo() {
		return "Detaloj de metodo:";
	}

	@Override
	public String detalleCampo() {
		return "Detaloj de kampo:";
	}

	@Override
	public String clase() {
		return "Klaso";
	}

	@Override
	public String tipo() {
		return "Tipo";
	}

	@Override
	public String referenciasAMetodos() {
		return "Referencoj al metodoj:";
	}

	@Override
	public String referenciasACampos() {
		return "Referencoj al kampoj:";
	}

	@Override
	public String arbolDeMods() {
		return "Modarbo";
	}

	@Override
	public String metodo() {
		return "Metodo";
	}

	@Override
	public String campo() {
		return "Kampo";
	}

	@Override
	public String descompilar() {
		return "Malkomposti";
	}

	@Override
	public String exportar() {
		return "Eksporti";
	}

	@Override
	public String importar() {
		return "Importi";
	}

	@Override
	public String errorImportar() {
		return "Importa Eraro";
	}

	@Override
	public String estructuraImportada() {
		return "Strukturo Importita";
	}

	@Override
	public String estructuraExportada() {
		return "Strukturo Eksporita";
	}

	@Override
	public String errorExportar() {
		return "Eksporta Eraro";
	}

	@Override
	public String exportando() {
		return "Eksporatas";
	}

	@Override
	public String exportacionTardara() {
		return "Eksporo povas daŭri iom da tempo";
	}

	@Override
	public String porFavorEspere() {
		return "Bonvolu atendi";
	}

	@Override
	public String noTienesVLCBin() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Vi ne havas la VLC-binarojn. WaterMedia bezonas la VLC-binarojn. Vi devas instali ilin mane el https://www.videolan.org/vlc/.  </b>";
	}

	@Override
	public String descargar_vlc() {
		return "Elŝuti VLC";
	}

	@Override
	public String errorCaracteresInvalidosEnNombre(String nombreModulo, String parteInvalida) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Grava eraro: La modula nomo '" + nombreModulo
				+ "' enhavas nevalidajn signojn. La parto '" + parteInvalida
				+ "' ne estas valida Java-identigilo. Tio okazas kiam mod uzas rezervitajn vortojn de Java (kiel 'true', 'class') aŭ nepermesitajn signojn en sia nomo.</b>";
	}

	@Override
	public String nombre_de_error_caracteres_invalidos() {
		return "Nevalidaj Signoj en Modnomo";
	}

	@Override
	public String paso1_caracteres_invalidos(String nombreModulo, String parteInvalida) {
		return "La modnomo '" + nombreModulo + "' estas nevalida ĉar ĝi enhavas '" + parteInvalida
				+ "', kiu estas rezervita vorto de Java aŭ nepermesita signo. "
				+ "Serĉu en la protokoloj kiun modon ĉi tiu nomo reprezentas (plejofte la nomo de la JAR-dosiero)";
	}

	@Override
	public String paso2_caracteres_invalidos(String nombreModulo) {
		return "Iru al la dosierujo de la mod kaj redaktu la dosieron <b>mods.toml</b> ene de la dosierujo <b>/META-INF/</b>. "
				+ "Ŝanĝu la valoron de <b>modId</b> por uzi nur literojn, ciferojn kaj substrekojn, sen Java-rezervitaj vortoj";
	}

	@Override
	public String paso3_caracteres_invalidos() {
		return "Ekzemplo de valida nomo: 'truemod_shot_enchantment' anstataŭ 'true.shot.enchantment'. "
				+ "Memoru ke modnomoj ne povas enhavi punktojn, strekojn aŭ Java-rezervitajn vortojn kiel 'true', 'false' aŭ 'class'";
	}

	@Override
	public String errorDependenciaModFaltante(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Grava eraro kun la mod: '" + nombreJar
				+ "'. Mankas la deviga kampo 'mandatory' en ĝiaj dependoj. Tio okazas kiam la dosiero mods.toml ne specifas ĉu dependo estas deviga.</b>";
	}

	@Override
	public String nombre_de_error_dependencia_mod_faltante() {
		return "Moddependeco sen Mankanta Deviga Kampo";
	}

	@Override
	public String paso1_dependencia_mod_faltante(String nombreJar) {
		return "La problemeca mod estas: <b>" + nombreJar + "</b>. Ĉi tiu dosiero havas eraron en sia dependeca agordo";
	}

	@Override
	public String paso2_dependencia_mod_faltante(String nombreJar) {
		return "Malfermu la dosieron <b>mods.toml</b> ene de la dosierujo <b>/META-INF/</b> de la mod <b>" + nombreJar
				+ "</b>";
	}

	@Override
	public String paso3_dependencia_mod_faltante() {
		return "En la dependecoj sekcio, certiĝu ke ĉiu enigo inkludu <b>mandatory=true</b> aŭ <b>mandatory=false</b> (ekz: modId=\"forge\", mandatory=true, versionRange=\"[1.21.8,)\" )";
	}

	@Override
	public String errorAccessTransformerInvalido(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Grava eraro ĉe la mod: '" + nombreJar
				+ "'. Nevalida konfiguro de access transformer. Tio okazas kiam la konfigura dosiero havas malĝustan sintakson aŭ referencojn al neekzistantaj klasoj/metodoj.</b>";
	}

	@Override
	public String nombre_de_error_access_transformer_invalido() {
		return "Nevalida Access Transformer";
	}

	@Override
	public String paso1_access_transformer_invalido(String nombreJar) {
		return "La problemeca mod estas: <b>" + nombreJar
				+ "</b>. Ĉi tiu mod enhavas nevalidan konfiguron de access transformer";
	}

	@Override
	public String paso2_access_transformer_invalido(String nombreJar) {
		return "Malfermu la dosieron <b>accessTransformer.cfg</b> ene de la mod <b>" + nombreJar
				+ "</b> (plejofte en la ĉefa dosierujo de la JAR-dosiero)";
	}

	@Override
	public String paso3_access_transformer_invalido() {
		return "Ĝustigu la sintakson de la access transformer. Linioj devas sekvi la formaton: <b>access class.method</b> (ekz: public net.minecraft.world.entity.Entity.func_200560_a). Forigu liniojn kiuj referencas klason aŭ metodon kiuj ne ekzistas en via Minecraft-versio";
	}

	@Override
	public String errorDiscrepanciaModID(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Grava eraro: Malsameco inter la mod-ID en la @Mod notacio kaj la dosiero mods.toml. La mod '"
				+ nombreMod + "' ne povas ŝargiĝi ĉar la ID-oj ne samas.</b>";
	}

	@Override
	public String nombre_de_error_discrepancia_mod_id() {
		return "Malsameco inter @Mod kaj mods.toml";
	}

	@Override
	public String paso1_discrepancia_mod_id(String nombreMod) {
		return "La en-disvolviĝanta mod '" + nombreMod
				+ "' havas malsamecon inter la ID en la <b>@Mod</b> notacio kaj la valoro en <b>mods.toml</b>";
	}

	@Override
	public String paso2_discrepancia_mod_id() {
		return "Certigu ke via ĉefa klaso havas saman ID-on kiel la <b>modId</b> valoro en la dosiero <b>/META-INF/mods.toml</b>. Ekzemple: <b>@Mod(\"mymod\")</b> devas sami kun <b>modId=\"mymod\"</b>";
	}

	@Override
	public String paso3_discrepancia_mod_id() {
		return "Se vi uzas Gradle, rulu <b>clean</b> post ŝanĝoj por certigi ke la rimedoj aktualasĝu ĝuste. Foje malnovaj dosieroj restas en la build dosierujo";
	}

	@Override
	public String errorModEnPlataformaIncorrecta(String nombreClase, String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "kliento" : "servilo";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "servilo" : "kliento";

		return "<b style='color:#" + config.obtenerColorError() + "'>Grava eraro: Prenas ŝargi klason '" + nombreClase
				+ "' en la " + plataforma + " medion, sed ĝi estas dizajnita por " + plataformaOpuesta
				+ ". <b>Uzu la funkcion 'Modarbo' en la flankoŝranko por trovi kiun modon provas ŝargi tiun klason</b>. "
				+ "Modoj estas konstruitaj specife por unu platformo kaj ne funkcias en la alia.</b>";
	}

	@Override
	public String nombre_de_error_mod_plataforma_incorrecta() {
		return "Modo en Malĝusta Platformo";
	}

	@Override
	public String paso1_mod_plataforma_incorrecta(String nombreClase, String entornoInvalido) {
		return "En la langeto <b>Modarbo</b> (dekstre), serĉu referencojn al la klaso <b>" + nombreClase
				+ "</b> por identigi kiun modon kaŭzas la problemon";
	}

	@Override
	public String paso2_mod_plataforma_incorrecta(String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "kliento" : "servilo";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "servilo" : "kliento";

		return "La identigita mod estas <b>" + plataformaOpuesta + "</b> mod kiu ne devas uziĝi en via " + plataforma
				+ " medio.";
	}

	@Override
	public String paso3_mod_plataforma_incorrecta() {
		return "Forigu la probleman modon el via dosierujo <b>modoj</b>. Se vi bezonas similan funkciecon por tiu platformo, "
				+ "serĉu alternativan modon specife dizajnitan por <b>kliento</b> aŭ <b>servilo</b> laŭbezone";
	}

	@Override
	public String errorMetadataModsTomlFaltante(String modIdFaltante, List<String> modsPotenciales) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Grava eraro: Mankas metadatenoj por modid '").append(modIdFaltante).append("'. ");

		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			mensaje.append("Jenaj modoj povas kaŭzi la problemon: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				mensaje.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsPotenciales.size() > 3)
				mensaje.append(", kaj aliaj...");
			mensaje.append("</b>. ");
		}

		mensaje.append("Tio okazas kiam mod dependas de alia mod neinstalita aŭ kun malĝusta dosiero mods.toml.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_metadata_mods_toml_faltante() {
		return "Mankas Metadatenoj de mods.toml";
	}

	@Override
	public String paso1_metadata_mods_toml_faltante(String modIdFaltante, List<String> modsPotenciales) {
		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			StringBuilder paso = new StringBuilder("Jenaj modoj dependas de '").append(modIdFaltante).append("': <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				paso.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsPotenciales.size() > 3)
				paso.append(", kaj aliaj...");
			paso.append("</b>. Uzu la funkcion <b>Modarbo</b> por konfirmi kiun modon kaŭzas la problemon");
			return paso.toString();
		}
		return "Mod provas dependi de '".concat(modIdFaltante).concat(
				"', sed tiu mod ne estas instalita. Uzu la funkcion <b>Modarbo</b> por identigi kiun modon kaŭzas la problemon");
	}

	@Override
	public String paso2_metadata_mods_toml_faltante(String modIdFaltante) {
		return "Vi havas du elektojn:<br/>"
				+ "1. <b>Instalu la mankantan modon</b>: Serĉu kai instalu la modon kun ID '".concat(modIdFaltante)
						.concat("'<br/>")
				+ "2. <b>Forigu la dependan modon</b>: Se vi ne bezonas la funkcion, forigu la modon kiun dependas de '"
						.concat(modIdFaltante).concat("'");
	}

	@Override
	public String paso3_metadata_mods_toml_faltante(String modIdFaltante) {
		return "Se '".concat(modIdFaltante).concat("' estas biblioteko (kiel 'forge', 'minecraft', 'curios'), ")
				+ "certigu ke vi havas la ĝustajn versiojn de Minecraft kaj Forge instalitajn. "
				+ "Se estas regula mod, kontrolu ĉe sia elŝuta paĝo la antaŭajn postulojn.";
	}

	@Override
	public String errorSistemaSonido() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Averto: Malsukcesis lanĉi sonan sistemon. Sonoj kaj muziko estas malebligitaj. Ĉi tiu eraro kutime rilatas al la aldonaĵo SoundPhysicsMod kaj povas okazi pro konfliktoj kun aliaj sonaj bibliotekoj.</b>";
	}

	@Override
	public String nombre_de_error_sistema_sonido() {
		return "Eraro en Sona Sistemo";
	}

	@Override
	public String paso1_sistema_sonido() {
		return "La eraro kutime rilatas al <b>SoundPhysicsMod</b>. Kontrolu ĉu vi havas la plej novan version kompatan kun via Minecraft versio";
	}

	@Override
	public String paso2_sistema_sonido() {
		return "Se vi uzas aliajn sonajn aldonaĵojn (kiel Sound Filters, Dynamic Surroundings, ktp.), provu dumtempe forigi SoundPhysicsMod por vidi ĉu tio solvas la konflikton";
	}

	@Override
	public String paso3_sistema_sonido() {
		return "Ekzameni la dosierujon <b>logs</b> por trovi pliajn mesaĝojn rilatajn al LWJGL aŭ OpenAL, kiuj povas indiki problemojn kun subaj sonaj bibliotekoj";
	}

	@Override
	public String errorSinListenersEnClase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Grava eraro: La klaso '").append(nombreClase)
				.append("' estas registrita kiel eventa aŭskultanto sed ne enhavas validajn metodojn. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("Ĉi tiu klaso troviĝas en jenaj aldonaĵoj: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", kaj aliaj...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"Tio okazas kiam klason oni registras por aŭskulti eventojn sed ĝi ne havas metodojn kun @SubscribeEvent marko.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_sin_listeners_en_clase() {
		return "Klaso Registrita Sen Eventaj Aŭskultantoj";
	}

	@Override
	public String paso1_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("La problemeca klaso troviĝas en ĉi tiuj aldonaĵoj: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", kaj aliaj...");
			paso.append("</b>. Ĉi tiuj aldonaĵoj provas registri eventojn sen validaj metodoj");
			return paso.toString();
		}
		return "La klaso <b>" + nombreClase
				+ "</b> estis registrita por aŭskulti eventojn sed ne enhavas metodojn kun marko <b>@SubscribeEvent</b>. Uzu la funkcion <b>Modarbo</b> por identigi kiun aldonaĵon enhavas ĉi tiun klason";
	}

	@Override
	public String paso2_sin_listeners_en_clase(String nombreClase) {
		return "En la fontkodo, certigu ke la klaso <b>" + nombreClase + "</b> enhavu almenaŭ unu metodon kun: "
				+ "<b>@SubscribeEvent public void nomoDeMetodo(SpecifaEvento evento) { ... }</b>. "
				+ "Se estas ena klaso, certigu ke ĝi ne estas markita kiel static";
	}

	@Override
	public String paso3_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder paso = new StringBuilder();

		if (!modsUbicacion.isEmpty()) {
			paso.append("Por la identigitaj aldonaĵoj (<b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 2); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 1)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 2)
				paso.append(", ktp.");
			paso.append("</b>): ");

			if (modsUbicacion.size() == 1) {
				paso.append("kontaktu la programiston de ĉi tiu aldonaĵo por ripari la problemon. ");
			} else {
				paso.append("kontaktu la programistojn de ĉi tiuj aldonaĵoj por ripari la problemon. ");
			}
		}

		paso.append(
				"Se vi estas programisto, forigu la registron de ĉi tiu klaso en la EventBus aŭ aldonu validajn @SubscribeEvent metodojn");

		return paso.toString();
	}

	@Override
	public String errorUnionFileSystemCorrupto(String nombreArchivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Grava eraro: Okazis escepto 'cpw.mods.niofs.union.UnionFileSystem$UncheckedIOException' dum prilaborado de la dosiero '"
				+ nombreArchivo
				+ "'. Ĉi tiu specifa eraro indikas ke la lanĉilo malsukcesis ĝuste elŝuti aŭ elpaketi la dosierojn de la modopako. "
				+ "La mesaĝo 'zip END header not found' montras ke la JAR-dosiero estas neprofunda aŭ difektita, kio estas tre ofta ĉe lanĉiloj kiuj malbone prilaboras grandajn dosierojn. "
				+ "Ĉi tiu problemo ĉefe tuŝas uzantojn de Twitch/CurseForge, Technic Launcher, kaj precipe Luna Pixel, ĉar tiuj lanĉiloj ofte malsukcesas kontroli la plenan integrecon de elŝutitaj dosieroj. "
				+ "Uzantoj de Luna Pixel devus konsideri ATLauncher kiel pli stabilan alternativon, kiu pli bone prilaboras dosierajn integrecojn kaj evitas ĉi tiun eraron. "
				+ "La sistemo ne povas ŝargi la modojn ĉar la ZIP-formo estas difektita, malebligante al Forge legi la necesajn rimedojn por komenci la ludon.</b>";
	}

	@Override
	public String nombre_de_error_union_filesystem_corrupto() {
		return "UnionFileSystem Eraro - Difektita Dosiero";
	}

	@Override
	public String paso1_union_filesystem_corrupto(String nombreArchivo) {
		return "Komplete reinstalu la modopakon el komenco";
	}

	@Override
	public String paso2_union_filesystem_corrupto() {
		return "Se vi uzas Luna Pixel, ŝanĝu al ATLauncher";
	}

	@Override
	public String paso3_union_filesystem_corrupto() {
		return "Kontrolu vian interretan konekton kaj diskospacon antaŭ ol reinstali";
	}

	@Override
	public String habilitarProxySysOutSysErrMensaje() {
		return "Ĉu ebligi ProxySysOutSysErr?\n\n" + "Ĉi tiu opcio donas al " + Statics.nombre_cd.obtener()
				+ " aliron al System.out kaj System.err kiam la lanĉilo ne provizas logojn.\n\n"
				+ "Ĝi nur devus esti ebligita se vi ne povas alglui registron mane.\n\n"
				+ "Averto: Ĉi tio povas interferi kun iuj aldonaĵoj aŭ lanĉiloj.\n\n"
				+ "Necesas restarti la ludon/aplikon por ke la ŝanĝoj efektiviĝu.";
	}

	@Override
	public String confirmacionTitulo() {
		return "Konfirmo";
	}

	@Override
	public String proxyHabilitadoMensaje() {
		return "ProxySysOutSysErr sukcese ebligita.\n\n" + "Necesas restarti " + Statics.nombre_cd.obtener()
				+ " por ke la ŝanĝoj efektiviĝu.";
	}

	@Override
	public String informacionTitulo() {
		return "Informo";
	}

	@Override
	public String errorAzureGeckoLibInicializoPronto(boolean azureLibError, boolean geckoLibError,
			boolean connectorPresente) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");

		if (azureLibError && geckoLibError) {
			mensaje.append("Grava eraro: AzureLib kaj GeckoLib frue ĉifis! ");
		} else if (azureLibError) {
			mensaje.append("Grava eraro: AzureLib frue ĉifis! ");
		} else if (geckoLibError) {
			mensaje.append("Grava eraro: GeckoLib frue ĉifis! ");
		}

		mensaje.append(
				"Tiu eraro okazas kiam oni provas uzi Fabric aldonaĵojn per ne-Fabric versioj de tiuj bibliotekoj. ");

		if (connectorPresente) {
			mensaje.append(
					"Kompateca aldonaĵo (Sinytra Connector aŭ specialcompatibilityoperation) estis detektita, kio indikas ke vi provas ruli Fabric aldonaĵojn en Forge aŭ FeatureCreep medion. ");
			mensaje.append(
					"Rigardu la 'FabricMC komenca eraro' en la protokoloj por trovi kiun precizan aldonaĵon kaŭzas la problemon. ");
		}

		mensaje.append(
				"AzureLib kaj GeckoLib estas esencaj por animaciaj aldonaĵoj, sed ili devas kongrui kun la ĝusta platformo (Fabric aŭ Forge). ");
		mensaje.append("La ludo ne povas bone ŝargi animaciajn aldonaĵojn pro tiu komenca konflikto.");

		mensaje.append("</b>");
		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_azure_geckolib_inicializo_pronto() {
		return "Biblioteko Komencis Tro Frue";
	}

	@Override
	public String paso1_azure_geckolib_inicializo_pronto() {
		return "Rigardu la eraron 'FabricMC komenca eraro' en la protokoloj por trovi la probleman aldonaĵon";
	}

	@Override
	public String paso2_azure_geckolib_inicializo_pronto() {
		return "Certigu ke vi uzas la ĝustan version de AzureLib/GeckoLib por via platformo (Forge aŭ Fabric)";
	}

	@Override
	public String errorCompatibilidadC2ME() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Grava eraro: Malkongrueco inter C2ME kaj konektecaj aldonaĵoj. "
				+ "Tiu eraro okazas ĉar C2ME provas aliri internajn Java komponantojn kiuj estas limigitaj en medioj kun "
				+ "Sinytra Connector aŭ specialcompatibilityoperation aŭ aliaj Fabric/Forge kompatiblaj aldonaĵoj. "
				+ "<b>C2ME ne estas kompatibla kun tiuj medioj, sed <a href='https://www.curseforge.com/minecraft/mc-mods/c3me'>C3ME</a> estas la rekomendita anstataŭaĵo</b> kiu bone funkcias "
				+ "kun konektecaj aldonaĵoj. La ludo ne povas lanĉiĝi pro Java sekurecaj permesaj konfliktoj.</b>";
	}

	@Override
	public String nombre_de_error_compatibilidad_c2me() {
		return "C2ME Malkongrueco kun Konektecaj Aldonaĵoj";
	}

	@Override
	public String paso1_compatibilidad_c2me() {
		return "Forigu C2ME el via dosierujo de aldonaĵoj";
	}

	@Override
	public String paso2_compatibilidad_c2me() {
		return "Elŝutu kai instalu <a href='https://www.mcmod.cn/class/15818.html'>C3ME</a> anstataŭe (kompatibla kun Sinytra Connector)";
	}

	@Override
	public String paso3_compatibilidad_c2me() {
		return "Certigu ke ĉiuj konektecaj aldonaĵoj (kiel Sinytra Connector) estas ĝisdatigitaj al sia plej nova versio";
	}

	@Override
	public String errorJEIPluginFallido(String nombreClase, String modId, String pluginId) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Grava eraro: Malsukcesis ŝargi JEI-pluginon por la aldonaĵo '" + modId + "'. La klaso '"
				+ nombreClase + "' (plugin-ID: '" + pluginId + "') ĉifaris eraron kaŭzan de ĵetasĝo dum lanĉo. "
				+ "Tiu problemo okazas kiam aldonaĵo havas nekompatiblan aŭ difektitan JEI-integron kiun ĉesigas la komencan inicialigon.</b>";
	}

	@Override
	public String nombre_de_error_jei_plugin_fallido() {
		return "Malsukcesa JEI-plugin - Kaŭzas ĵetasĝon";
	}

	@Override
	public String paso1_jei_plugin_fallido(String modId) {
		return "La aldonaĵo <b>" + modId
				+ "</b> enhavas difektitan JEI-pluginon kaŭzan de la ĵetasĝo. Uzu la funkcion <b>Mod-Arbo</b> por konfirmi kiun aldonaĵon kaŭzas la problemon";
	}

	@Override
	public String paso2_jei_plugin_fallido(String modId) {
		return "Tempe forigu la aldonaĵon <b>" + modId
				+ "</b> el via aldonaĵdosierujo por kontroli ĉu tio solvas la ĵetasĝon";
	}

	@Override
	public String paso3_jei_plugin_fallido(String modId) {
		return "Serĉu ĝisdatigojn por la aldonaĵo <b>" + modId
				+ "</b> aŭ kontaktu ĝian programiston pri la JEI-plugin problemo. "
				+ "Dume, la aldonaĵo devas esti forigita por povi lanĉi la ludon";
	}

	@Override
	public String tituloLectador() {
		return "Legilo de Ĵurnaloj - Detektilo de Ĵetasĝoj";
	}

	@Override
	public String obtenerTituloLeyenda() {
		return "KOLORKLAVO";
	}

	@Override
	public String obtenerErrorEnLeyenda() {
		return "Gravaj eraroj";
	}

	@Override
	public String obtenerStacktraceEnLeyenda() {
		return "Stakspuroj";
	}

	@Override
	public String obtenerTituloError() {
		return "Eraro";
	}

	@Override
	public String obtenerErrorAlProcesarLinea() {
		return "Okazis eraro dum prilaborado de la elektita linio";
	}

	@Override
	public String obtenerNombreError() {
		return "NOMO DE ERARO";
	}

	@Override
	public String obtenerDescripcionError() {
		return "DETALA PRISKRIBO";
	}

	@Override
	public String obtenerSeleccionarConsola() {
		return "ELEKTU ĴURNAOLON";
	}

	@Override
	public String obtenerNombreErrorPorDefecto() {
		return "Nerilata eraro";
	}

	@Override
	public String obtenerDescripcionErrorPorDefecto() {
		return "Grava eraro detektita en la ĵurnaloj. " + "Bonvolu ekzameni la stakspuron por trovi la ĉefan kaŭzon.";
	}

	@Override
	public String obtenerErrorLecturaArchivo() {
		return "Ne povis legi la ĵurnalan dosieron. "
				+ "Bonvolu kontroli, ĉu la dosiero ekzistas kaj havas legrajtojn.";
	}

	@Override
	public String obtenerEtiquetaBotonLectador() {
		return "Ĵurnala Analizilo";
	}

	@Override
	public String errorRegistroSuscriptoresAutomaticos(String modId, String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Grava eraro: Malsukcesis registri aŭtomatajn eventajn abonantojn por la aldonaĵo '")
				.append(modId).append("'. ");

		mensaje.append("Problemeca klaso: <b>").append(nombreClase).append("</b>. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("Ĉi tiu klaso troviĝas en: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", kaj aliaj...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"Tiu eraro okazas kiam aldonaĵo provas aŭtomate registri klason kiel eventan abonanton, sed la klaso ne povas esti ŝargita. ");
		mensaje.append(
				"<b>Ekzamenu aliajn erarojn en la protokolo, ĉar la vera kaŭzo povas esti antaŭa malsukcesa ŝargo</b>.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_registro_suscriptores_automaticos() {
		return "Malsukceso ĉe Registro de Aŭtomataj Abonantoj";
	}

	@Override
	public String paso1_registro_suscriptores_automaticos(String modId, String nombreClase) {
		return "La aldonaĵo <b>" + modId + "</b> provas registri la klason <b>" + nombreClase
				+ "</b> kiel aŭtomatan abonanton, sed malsukcesis. Kontrolu ĉu ĉi tiu klaso ekzistas kaj alireblas";
	}

	@Override
	public String paso2_registro_suscriptores_automaticos(String modId, String nombreClase,
			List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder(
					"La problemeca klaso <b>" + nombreClase + "</b> troviĝas en ĉi tiuj dosieroj: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", kaj aliaj...");
			paso.append("</b>. ");
			paso.append("Uzu la funkcion <b>Modarbo</b> por konfirmi en kiun dosieron estas la problemeca klaso");
			return paso.toString();
		}
		return "La klaso <b>" + nombreClase + "</b> ne troviĝas en iu ajn aldonaĵa dosiero. Kontrolu ĉu la aldonaĵo <b>"
				+ modId + "</b> estas ĉeeste instalita. Uzu la funkcion <b>Modarbo</b> por helpi trovi la problemon";
	}

	@Override
	public String paso3_registro_suscriptores_automaticos(String modId) {
		return "Ĝisdatigu la aldonaĵon <b>" + modId
				+ "</b> al la plej nova versio kompatibla kun viaj versioj de Minecraft kaj Forge. "
				+ "Se la problemo daŭras, kontaktu la ellaboranton de la aldonaĵo kiu raportas la eraron per la problemeca klaso";
	}

	@Override
	public String paso4_registro_suscriptores_automaticos() {
		return "Ekzamenu <b>aliajn erarojn en la protokolo</b> antaŭ ol ĉi tiu mesaĝo, ĉar la vera problemo povas esti antaŭa malsukcesa ŝargo. "
				+ "Iomatempe antaŭa eraro malebligas ŝargi necesajn klasojn por eventa registro";
	}

	@Override
	public String limpiado() {
		// TODO Auto-generated method stub
		return "Purigite";
	}

	@Override
	public String original() {
		// TODO Auto-generated method stub
		return "Originala";
	}

	@Override
	public String verEnConsola() {
		// TODO Auto-generated method stub
		return "Vidi en ĵurnalo";
	}

	@Override
	public String advertencia() {
		// TODO Auto-generated method stub
		return "Averto";
	}

	@Override
	public String fatal() {
		// TODO Auto-generated method stub
		return "Fatale";
	}

	@Override
	public String noRegistroDeBattly() {
		// TODO Auto-generated method stub
		return "BattlyLauncher ne havas registron aŭ konzolon por kopii. Vi povas uzi ProxySysOutSysErr por interkapti STDOUT kaj STDERR kai restarti la ludon, sed ProxySysOutSysErr povas malboni kun aldonaĵoj kiuj modifas STDOUT aŭ STDERR";
	}

	@Override
	public String noRegistroDeNightWorld() {
		// TODO Auto-generated method stub
		return "Vi devas ebligi sencivan reĝimon en la agordo de NightWorld por ricevi lanĉan registron. Tio estas tre grave, precipe ĉar inkluzivas STDOUT kaj STDERR";
	}

	@Override
	public String noRegistroDeMCServidor() {
		// TODO Auto-generated method stub
		return "Vi devas konservi aŭ alglui la enhavon de via servila terminalo, ĉar ĝi enhavas informon ne trovitan en aliaj logoj, inkluzive de STDOUT, STDERR kai aliajn erarojn. Bonvolu alglui la enhavon de via lasta sesio. Por estonteco, vi povas savu la terminalan eligon al dosiero cd_launcherlog. Por eviti algluon, aldonu >> cd_launcherlog post via komenco-komando, kiel montrite sur la bildo. Rimarku ke tio malebligos videblon en la terminalo; nur videblas en tiu dosiero post tio.";
	}

	@Override
	public String errorLexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		sb.append("Grava eraro: LexForge-transformilo detektita en NeoForge-medio. ");
		sb.append("</b>");

		sb.append("Rilata klaso: <b>").append(claseReceptora).append("</b>. ");
		sb.append("La influita interfaceto estas <b>").append(interfazObjetivo).append("</b>, ");
		sb.append("kaj mankas la metodo <b>").append(firmaMetodoFaltante).append("</b>. ");

		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("La klaso troviĝis en: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", ktp...");
			sb.append("</b>. ");
		} else {
			sb.append("Neniu JAR-dosiero enhavas tiun klason; ĝi povas esti ŝancelita aŭ inkludita kiel jar-en-jar. ");
		}

		sb.append(
				"Tiu malsukceso okazas kiam transformilo/afero de ModLauncher kompilita por MinecraftForge/LexForge ");
		sb.append("oniŝas sub NeoForge per nekompatibla versio de la ModLauncher-API. ");
		sb.append("Ĝisdatigu aŭ anstataŭigu la komponenton por NeoForge.");
		return sb.toString();
	}

	@Override
	public String nombre_de_LexForgeMLTransformerEnNeoForge() {
		return "LexForge Transformilo uzita en NeoForge";
	}

	@Override
	public String paso1_LexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante) {
		return "Identigu la nekompatan transformilon: <b>" + claseReceptora + "</b>. " + "La atendita API estas <b>"
				+ interfazObjetivo + "</b> kiu bezonas <b>" + firmaMetodoFaltante + "</b>. "
				+ "Kontrolu ĉu la aldonaĵo registras tiun klason en <b>META-INF/services</b> kaj forigu ĝin aŭ malaktivigu en NeoForge.";
	}

	@Override
	public String paso2_LexForgeMLTransformerEnNeoForge(List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder();
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Loko de la rilataj aldonaĵoj: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", ktp...");
			sb.append("</b>. ");
		} else {
			sb.append("Neniu JAR trovita kun tiu klaso. Kontrolu jar-en-jar kaj ŝancelitajn dependecojn. ");
		}
		sb.append("Tempe forigu tiujn JAR-ojn aŭ uzu versiojn kompatiblajn kun NeoForge por konfirmi la originon.");
		return sb.toString();
	}

	@Override
	public String paso3_LexForgeMLTransformerEnNeoForge() {
		return "Anstataŭigu la komponenton per specifa versio por NeoForge aŭ remalfraku ĝin kontraŭ la "
				+ "ModLauncher-versio uzitan de NeoForge. Evitu malnovajn binarojn de LexForge/MinecraftForge.";
	}

	@Override
	public String paso4_LexForgeMLTransformerEnNeoForge() {
		return "Purigu vian mods-dosierujon kaj forigu duoblajn jar-en-jar-erojn. Viŝu lanĉilan kaŝmemoron se necese "
				+ "kai restartu por certiĝi ke neniu LexForge-transformilo plu estos ŝargita.";
	}

	@Override
	public String errorWaterMediaXenonIncompatible(String modNombre, String modId, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("WaterMedia ne povas lanĉiĝi: Xenon ");
		sb.append("(").append(modId).append(") ");
		if (modNombre != null && !modNombre.isEmpty())
			sb.append("[").append(modNombre).append("] ");
		sb.append("ne estas kompatibla.</b> ");
		sb.append("Forigu Xenon kai uzu anstataŭe Embeddium aŭ Sodium. ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Malkovrite en: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", ktp...");
			sb.append("</b>.");
		}
		return sb.toString();
	}

	@Override
	public String nombreDeWaterMediaXenonIncompatible() {
		return "WaterMedia nekompatibla kun Xenon";
	}

	@Override
	public String paso1WaterMediaXenonIncompatible(String modNombre, String modId) {
		String label = "Xenon (" + modId + ")";
		if (modNombre != null && !modNombre.isEmpty())
			label += " [" + modNombre + "]";
		return "Malkovriĝis " + label + " nekompatiblan kun WaterMedia. Forigu ĝin el via profilo.";
	}

	@Override
	public String paso2WaterMediaXenonIncompatible(List<String> modsUbicacion) {
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			StringBuilder sb = new StringBuilder("Lokoj: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", ktp...");
			sb.append("</b>. Forigu tiun JAR-on.");
			return sb.toString();
		}
		return "Neniu JAR trovita. Kontrolu vian mods dosierujon kai forigu Xenon.";
	}

	@Override
	public String paso3WaterMediaXenonIncompatible() {
		return "Instalu Embeddium aŭ Sodium kiel anstataŭon kai restartu la ludon.";
	}

	@Override
	public String nombreDeTaczDeflaterCerrado() {
		return "Eraro dum kunpremado (TACZ)";
	}

	@Override
	public String errorTaczDeflaterCerrado(java.util.List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b>Deflater fermiĝis dum kopio de rimedoj de TACZ.</b> ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Rilata al: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", ktp");
			sb.append("</b>. ");
		}
		sb.append("<br/><b>Solvo:</b> en <code>tacz/tacz-pre.toml</code> agordu <code>DefaultPackDebug=true</code>. ")
				.append("Se necese, unue generu mapon, poste aktivigu ĝin.");
		return sb.toString();
	}

	@Override
	public String pasoTaczDeflaterCerrado() {
		return "En tacz/tacz-pre.toml agordu DefaultPackDebug=true. Se necese, unue generu mapon, poste aktivigu ĝin.";
	}

	@Override
	public String nombreDeFuncionesDeDensidadNoVinculadas() {
		return "Nerilataj densofunkcioj";
	}

	@Override
	public String errorFuncionesDeDensidadNoVinculadas(java.util.List<String> claves) {
		StringBuilder sb = new StringBuilder("<b>Mankas densecaj funkcioj en la registro.</b> ");
		if (claves != null && !claves.isEmpty()) {
			sb.append("Mankantaj: ");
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
				"<br/><b>Solvo:</b> instalu aŭ aktivigu la mod/datapack, kiu difinas tiujn funkciojn, kaj restartigu. Alia komuna kialo por tiu ĉi problemo estas, kiam vi havas la bezonatan modon, sed ĝi havas problemon aŭ konflikton kun alia mod; ekzemple, Terralith havas multajn problemojn kaj povas kaŭzi tiun ĉi eraron kaj aliajn, inkluzive de eraroj kun JSON.");
		return sb.toString();
	}

	@Override
	public String pasoFuncionesDeDensidadNoVinculadas() {
		return "Instalu aŭ aktivigu la modon/datopakon kiun provizas tiujn funkciojn kai restartu la ludon.";
	}

	@Override
	public String errorRailwaysCreate6Alfa(String claveFaltante) {
		// Mallonga mesaĝo per erara koloro, eksplicite menciante la aldonaĵon
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Registroenskribo ne ĉeesta: ").append(claveFaltante).append(". ");
		sb.append("Ofte okazas kun la alfaversio de Steam & Railways por Create 6.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeRailwaysCreate6Alfa() {
		return "Create 6: Steam & Railways (alfa)";
	}

	@Override
	public String pasoRailwaysCreate6Alfa() {
		return "Forigu aŭ anstataŭigu la alfaversion de Steam & Railways por Create 6 per kompatibla versio.";
	}

	@Override
	public String errorConflictoMultiworldRendimiento() {
		// Mallonga, per erara koloro kaj rekta rekomendo
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Ŝarĝa konflikto: Multiworld kun Sodium/Embeddium/Rubidium kaŭzas ")
				.append("IncompatibleClassChangeError (FabricLoader.getInstance). ")
				.append("Propono: ĉesu uzi Multiworld aŭ la rapidigan aldonaĵon, aŭ uzas kompatiblajn versiojn.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeConflictoMultiworldRendimiento() {
		return "Konflikto: Multiworld kun rapidigaj aldonaĵoj";
	}

	@Override
	public String pasoConflictoMultiworldRendimiento() {
		return "Malinstalu Multiworld aŭ Sodium/Embeddium/Rubidium, aŭ ĝisdatigu al interkompatiblaj versioj.";
	}

	@Override
	public String problema_con_graficas_sodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Sodium detektis nekompatan grafikan ŝoforon. "
				+ "Ĝisdatigu vian GPU-ŝoforon al la minimume postulita aŭ sekvu la gvidilon de Sodium." + "</b>";
	}

	@Override
	public String nombreErrorContextoOpenGL() {
		return "Eraro de OpenGL-kunteksto";
	}

	@Override
	public String errorContextoOpenGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OpenGL malsukcesis: neniu nuna kunteksto aŭ funkcio ne disponeblas en tiu kunteksto. "
				+ "Eble estas problemo kun videaj ŝoforoj." + "</b>";
	}

	@Override
	public String paso1ErrorContextoOpenGL() {
		return "Ĝisdatigu/reinstalu viajn GPU-ŝoforojn kai restartu; ĉesigu suprenmetojn kai provu sen rapidigaj aldonaĵoj.";
	}

	@Override
	public String copiadoAlPortapapeles() {
		return "Ligilo kopita en la tondejon.";
	}

//Esperanto
	@Override
	public String buscarDentroDeComprimidos() {
		return "Serĉi ene de arkivoj (.zip/.jar/.war/.ear/.fpm/.rar por Java*)";
	}

	@Override
	public String error_resolucion_textura(String recurso, String tamaño) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro pri tekstura risolucio: ne povas adapti " + recurso + " - grandeco: " + tamaño + "</b>";
	}

	@Override
	public String nombre_de_error_resolucion_textura() {
		return "Eraro pri Tekstura Risolucio";
	}

	@Override
	public String solucion_resolucion_textura() {
		return "Tiu eraro okazas kiam teksturoj estas tro grandaj aŭ ekzistas tro da rimedopakoj. "
				+ "Provu uzi rimedopakojn kun pli malalta risolucio aŭ forigu kelkajn. "
				+ "Certigu, ke vi ne aldonis kutimajn teksturojn per pli alta ol permesita risolucio.";
	}

	@Override
	public String error_modlauncher_path() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro de ModLauncher-servoj: vojo kun nevalidaj signoj. "
				+ "ModLauncher-servoj ne povas prilabori vojojn kiuj enhavas ne-ASCII aŭ specialajn signojn. "
				+ "Problemaj signoj inkludas: ¡, !, مرحبا, Olá, سلام, Привет, 你好, Saluton, こんにちは, 안녕하세요, kiel ankaŭ precipe la signo '\"' se ĝi troviĝas je fino de nomo. "
				+ "Komunaj servoj en ModLauncher inkludas " + Statics.nombre_cd.obtener() + ", "
				+ Config.obtenerInstancia().obtenerNombreCD()
				+ ", FeatureCreep, Vivicraft, Optifine, Sodium, clonos, Iris Shaders/Oculus, MixerLogger, CrashAssistant kaj Sintrya Connector. "
				+ "Vi povas forigi ĉiujn servojn, sed eble estos aliaj problemoj pro via voja nomo. "
				+ "Solvado: Ŝanĝu la nomon de via instanco por uzi nur ASCII-signojn (a-z, A-Z, 0-9), sen spacetoj aŭ specialaj signoj.</b>";
	}

	@Override
	public String nombre_error_modlauncher_path() {
		return "Eraro pri Vojo en ModLauncher";
	}

	@Override
	public String solucion_modlauncher_path() {
		return "Tiu eraro okazas kiam la instanca vojo enhavas ne-ASCII aŭ specialajn signojn. "
				+ "ModLauncher-servoj ne povas pritrakti tiujn vojojn. "
				+ "Solvado: ŝanĝu la instancan nomon por uzi nur ASCII-signojn (a-z, A-Z, 0-9), evitu spacetojn kaj specialajn signojn. "
				+ "Prestu apartan atenton al la signo '\"', kiu tre problemas, precipe se ĝi estas je fino de nomo.";
	}

	@Override
	public String tituloEditorCodice() {
		return "Redaktilo de Codice";
	}

	@Override
	public String nuevo() {
		return "Nova";
	}

	@Override
	public String actualizarSeleccionado() {
		return "Ĝisdatigi elektitan";
	}

	@Override
	public String eliminarSeleccionado() {
		return "Forigi elektitan";
	}

	@Override
	public String exportarJSON() {
		return "Eksporti JSON...";
	}

	@Override
	public String guardarTodo() {
		return "Konservi ĉion";
	}

	@Override
	public String general() {
		return "Ĝenerala";
	}

	@Override
	public String id() {
		return "ID";
	}

	@Override
	public String paraBuscar() {
		return "Teksto por serĉi";
	}

	@Override
	public String filtro() {
		return "Filtraĵo (id)";
	}

	@Override
	public String criticalidad() {
		return "Graveco (AVERTO/ERARO/FATALE)";
	}

	@Override
	public String prioridad() {
		return "Prioritato";
	}

	@Override
	public String lista() {
		return "Kontroloj";
	}

	@Override
	public String colIdioma() {
		return "Lingvo";
	}

	@Override
	public String colNombre() {
		return "Nomo";
	}

	@Override
	public String colResultado() {
		return "Rezulto";
	}

	@Override
	public String vistaJson() {
		return "Antaŭvido de JSON";
	}

	@Override
	public String idiomas() {
		return "Lingvoj (ĉiuj devigaj)";
	}

	@Override
	public String elegirFiltro() {
		return "Elekti...";
	}

	@Override
	public String eligeFiltroMsg() {
		return "Bonvolu elekti filtrilon";
	}

	@Override
	public String eligeFiltroTitulo() {
		return "Disponeblaj filtriloj";
	}

	@Override
	public String faltanCampos() {
		return "Plenu ĉiujn devigajn ĝeneralajn kampojn.";
	}

	@Override
	public String critInvalida() {
		return "Nevalida graveco. Uzu AVERTO, ERARO aŭ FATALE.";
	}

	@Override
	public String filtroNoExiste() {
		return "La indikita filtrilo ne ekzistas.";
	}

	@Override
	public String faltanIdiomas() {
		return "Bonvolu plenumi nomon kaj rezulton por ĉiuj lingvoj:";
	}

	@Override
	public String verificacionInvalida() {
		return "Unu kontrolo estas nevalida. Bonvolu revizii la kampojn.";
	}

	@Override
	public String guardadoOk() {
		return "Konservite sukcese.";
	}

	@Override
	public String editorCodiceBoton() {
		return "Aldoni kaŭzojn";
	}

	@Override
	public String descripcionEditorCodice() {
		return "Vi povas registri kaŭzojn ĉi tie. Vi bezonas ID-on, tekston sen specialaj signoj, akcentoj aŭ spacetoj. Por filtriloj vi povas uzi \"linio enhavas\" por serĉi tekston en linio, \"ĉio enhavas\" se la protokolo havas tekston, \"regex linio\" se linio konformas regulan esprimon, kai \"regex ĉio\" (rekomencas uzi liniajn versiojn). Vi devas agordi gravecon: FATAL, ERARO aŭ AVERTO por la koloroj. Por ĉiuj lingvoj vi devas tajpi nomon kai respondon por la ekrano. Vi povas aldoni pliajn kontrolojn aŭ forigi aliajn. Vi konservas post kompletigo.";
	}

	@Override
	public String descartarCambios() {
		return "Ĉu ĉesi senkonservitajn ŝanĝojn en la nuna kontrolo?";
	}

	@Override
	public String confirmacion() {
		return "Konfirmo";
	}

	@Override
	public String guardarAntesDeSalir() {
		return "Ĉu vi volas konservi viajn ŝanĝojn antaŭ ol eliri?";
	}

	@Override
	public String salirSinGuardar() {
		return "Eliri sen konservi";
	}

	@Override
	public String errorConfiguracionServicio(String clase, List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Grava eraro: Malsukcesis ŝargi servon de modlauncher (IDependencyLocator).<br>");
		sb.append("🔹 <b>Problema klaso:</b> <code>").append(clase).append("</code><br>");

		if (mods != null && !mods.isEmpty()) {
			sb.append("🔸 <b>Afektita aldonaĵo:</b> ").append(String.join(", ", mods)).append("<br>");
		} else {
			sb.append(
					"🔸 <b>Aldonaĵo neidentigita.</b> Bonvolu kontroli lastatempe instalitajn, evoluajn aŭ malbone pakitajn aldonaĵojn.<br>");
		}

		sb.append("🔸 <b>Kaŭzo:</b> La dosiero <code>META-INF/services/...</code> de la aldonaĵo estas difektita, ");
		sb.append("nekompatibla kun via versio de Forge/NeoForge, aŭ la aldonaĵo estas por malĝusta versio.<br>");
		sb.append("🔸 <b>Konsekvenco:</b> Forge/NeoForge ne povas registri dependecojn de la aldonaĵo, ");
		sb.append("tio malebligas lanĉon de la ludo.<br>");
		sb.append("🔸 <b>Solvo:</b> Ĝisdatigu, reinstalu aŭ forigu la probleman aldonaĵon. ");
		sb.append(
				"Se vi uzas evoluajn aldonaĵojn, certigu ke ili estas kompilitaj por via ekzakta Forge/NeoForge-versio.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombre_error_configuracion_servicio() {
		return "Eraro pri Servokonfiguracio (IDependencyLocator)";
	}

	@Override
	public String paso1_configuracion_servicio(List<String> mods) {
		if (mods == null || mods.isEmpty()) {
			return "1. Identigu la kaŭzan aldonaĵon: kontrolu antaŭnelonge instalitajn aŭ evoluajn aldonaĵojn.";
		}
		return "1. La problemeca aldonaĵo estas: " + String.join(", ", mods);
	}

	@Override
	public String paso2_configuracion_servicio() {
		return "2. Ĝisdatigu, reinstalu aŭ forigu la aldonaĵon. Certigu uzi version kompatan kun via Forge/NeoForge.";
	}

	@Override
	public String errorMetodoInexistente(String metodo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Grava eraro: Neksista metodo.</b><br>"
				+ "La aldonaĵo provis voki la metodon <b style='color:#" + colorCodigo + "'>" + metodo + "</b>, "
				+ "kiu ne ekzistas en tiu ĉi versio de la ludo aŭ alia aldonaĵo.<br>" + "<span style='color:#"
				+ colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_metodo_inexistente() {
		return "Neksista Metodo (NoSuchMethodError)";
	}

	@Override
	public String paso1_metodo_inexistente() {
		return "1. Tiu eraro okazas kiam aldonaĵo ne estas kompatibla kun la nuna versio de la ludo aŭ alia aldonaĵo.";
	}

	@Override
	public String paso2_metodo_inexistente() {
		return "2. Ĝisdatigu ĉiujn rilatajn aldonaĵojn. Se daŭras, raportu la eraron al la verkinto de la tuŝita aldonaĵo.";
	}

	@Override
	public String errorCampoInexistente(String campo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Grava eraro: Neksista kampo.</b><br>"
				+ "La aldonaĵo provis aliri kampon <b style='color:#" + colorCodigo + "'>" + campo + "</b>, "
				+ "kiu ne ekzistas en tiu ĉi versio de la ludo aŭ alia aldonaĵo.<br>" + "<span style='color:#"
				+ colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_campo_inexistente() {
		return "Neksista Kampo (NoSuchFieldError)";
	}

	@Override
	public String paso1_campo_inexistente() {
		return "1. Tiu eraro kutime okazas kiam aldonaĵo ne estas kompatibla kun la nuna versio de la ludo aŭ alia aldonaĵo.";
	}

	@Override
	public String paso2_campo_inexistente() {
		return "2. Ĝisdatigu ĉiujn tuŝitajn aldonaĵojn. Se daŭras, kontaktu la verkinton de la aldonaĵo kaŭzanta la eraron.";
	}

	@Override
	public String mensajeAyudar() {
		String iconoCompartir = Statics.carpeta.resolve("imagenes").resolve("boton_compartir_icon.png").toAbsolutePath()
				.toUri().toString();
		String colorTexto = Config.obtenerInstancia().obtenerColorInfo();

		return "" + "<div style='color:" + colorTexto + ";'>" + "  <strong>Ĉu vi bezonas helpon?</strong><br>"
				+ "  Se vi ne scias kiel ripari ĉi tion aŭ se la kaŭzo ne estas tie ĉi, vi povas ricevi helpon per niaj sociaj retoj. "
				+ "  Uzu la butonon <img src='" + iconoCompartir
				+ "' alt='Komunigi' style='height:12px;vertical-align:middle;'/> "
				+ "  <strong>Komunigi</strong> por akiri ligilojn al viaj protokoloj kai rezultoj por nia teamo. "
				+ "  Se vi estas kreinto de modpack aŭ korporacio, redaktu <code>crash_detector/plantilla.htm</code> "
				+ "  por alĝustigi viajn teamajn ligilojn." + "</div>";
	}

	@Override
	public String restablecerPlantilla() {
		return "Restarigi ŝablonon";
	}

	@Override
	public String restablecer() {
		return "Restarigi";
	}

	@Override
	public String restablecerImagenMensjae(String nombreImagen) {
		return "Ĉu restarigi " + nombreImagen + " al defaŭltaj valoroj?";
	}

	@Override
	public String restablecerPlantillaMensaje() {
		return "Ĉu restarigi la ŝablonon al defaŭltaj valoroj?";
	}

	@Override
	public String faltar_de_clases_azurelib() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mankas klasoj de AzureLib. Se vi jam havas AzureLib, bonvolu instali version antaŭ la 8-a de oktobro 2025. Tio estis komune. Se vi ne havas AzureLib, instalu la aktualan version.</b>";
	}

	@Override
	public String errorHealightINT() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "La aldonaĵo <code>healight</code> kaŭzas gravan eraron: <code>java.lang.NoSuchFieldError: INT</code>. "
				+ "Tiu eraro okazas ĉar la aldonaĵo provas aliri kampon kiu jam ne ekzistas en MCForge 47.10 por Minecraft 1.20+. "
				+ "La ludo ne povas lanĉiĝi pro tiu problemo.</b>";
	}

	@Override
	public String solucionHealightINT() {
		return "• Forigu aŭ ĝisdatigu la aldonaĵon <code>healight</code>. "
				+ "La nuna versio ne estas kompatibla kun MinecraftForge 47.10 por 1.20.1. "
				+ "Serĉu pli novan version de la aldonaĵo aŭ pripensu uzon de alternativo.";
	}

	@Override
	public String nombreErrorHealightINT() {
		return "Grava eraro: healight - Kampo 'INT' ne trovita";
	}

	@Override
	public String errorMetodoAbstractoNoImplementadoDetallado(String clase, String metodo, String interfaz,
			String origen) {
		String colorError = config.obtenerColorError();
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(colorError).append(";'>").append("La klaso <code>").append(clase)
				.append("</code> ne realigas la postulitan metodon:<br>").append("<code>").append(metodo)
				.append("</code><br>").append("el la interfaceto <code>").append(interfaz).append("</code>.");

		if (!origen.isEmpty()) {
			sb.append("<br><br>Ĉefa afero aŭ dosiero: <code>").append(origen).append("</code>.");
		}

		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String solucionMetodoAbstractoNoImplementado() {
		return "• Tiu eraro okazas kiam aldonaĵo realigas interfaceton sed preterprenas devigan metodon. "
				+ "Ĝisdatigu <b>ambaŭn aldonaĵojn</b> implikitajn (tiun kiun difinas la interfaceton kai tiun kiun ĝin realigas). "
				+ "Se vi ne scias kiuj estas, serĉu la nomojn videblajn en la erarmesaĝo.";
	}

	@Override
	public String nombreErrorMetodoAbstractoNoImplementado() {
		return "Nerealigita Interfaceta Metodo (AbstractMethodError)";
	}

	@Override
	public String errorMetadataAnimacionEnServidor() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Aldonaĵo provas ŝargi klason de la <b>klienta flanko</b> "
				+ "(<code>AnimationMetadataSection</code>) sur <b>diferencitan servilon</b>, kio estas neebla. "
				+ "Tiu eraro kutime aperas kiam aldonaĵo ne bone apartigas siajn kodon por kliento kaj servilo. "
				+ "La ĉeesto de <code>ModernFix</code> povas malkovri tiun problemon, kvankam ĝi ne estas rektan kaŭzon.</b>";
	}

	@Override
	public String solucionErrorMetadataAnimacionEnServidor() {
		return "• <b>Rapida opcio:</b> Forigu tempore <code>ModernFix</code> por konfirmi ĉu la servilo lanĉiĝas. "
				+ "Se jes, do la problemo estas en alia aldonaĵo kiun ŝargas klientajn klasojn sur servilon.<br>"
				+ "• <b>Daŭra solvo:</b> Identigu la kulpan aldonaĵon (serĉu aldonaĵojn kun animaciitaj rimedoj, ĉefaj teksturoj aŭ grafikaj bibliotekoj) kai ĝisdatigu aŭ forigu ĝin.<br>";
	}

	@Override
	public String nombreErrorMetadataAnimacionEnServidor() {
		return "Client-side class ŝargita sur servilo (AnimationMetadataSection)";
	}

	@Override
	public String errorConfiguracionConnectorCorrupta() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "La agorda dosiero de <code>Sinytra Connector</code>-aldonaĵo estas difektita. "
				+ "Tio ofte okazas kiam la dosiero plenas per nulaj signoj (<code>\\u0000</code>) "
				+ "pro neatendita ĉesigo de la ludo, skribaj malsukcesoj aŭ aldonaĵaj konfliktoj.</b>";
	}

	@Override
	public String solucionConfiguracionConnectorCorrupta() {
		return "• Iru al la dosierujon <code>config/</code> de via Minecraft-instanco.<br>"
				+ "• Serĉu kai forigu la agordojn de connector-aldonaĵoj.<br>"
				+ "• Restartu la ludon: Sinytra Connector estos kreinta novan, puran agordan dosieron.";
	}

	@Override
	public String nombreErrorConfiguracionConnectorCorrupta() {
		return "Difektita Agordo de Sinytra Connector";
	}

	@Override
	public String errorJarCorruptoConNombre(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "La dosiero <code>" + nombreJar
				+ "</code> estas difektita aŭ nekompleta.<br>"
				+ "La sistemo ne povas legi ĝian enhavon ĉar mankas la fina kapo de la ZIP-dosiero.<br>"
				+ "Tiu eraro kutime okazas post nepropra elŝuto aŭ malsukceso de lanĉilo.</b>";
	}

	@Override
	public String nombreErrorJarCorruptoConNombre() {
		return "Difektita JAR-dosiero (kun specifa nomo)";
	}

	@Override
	public String solucionJarCorrupto() {
		return "• <b>Forigu la difektitan dosieron</b> kai elŝutu ĝin denove el oficiala fonto (CurseForge, MinecraftStorage, ktp.).<br>"
				+ "• Se vi uzas lanĉilon kiel CurseForge, Technic aŭ Luna Pixel, pripensu ŝanĝi al <b>ATLauncher</b> aŭ <b>Prism Launcher</b>, "
				+ "kiuj pli bone kontrolas dosieran integrecon.<br>"
				+ "• Certigu ke via interreta konekto estu stabila dum la elŝuto.";
	}

	@Override
	public String errorCargaNBTMundoCorruptoConByte(String byteCorrupto) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Ne povas ŝargi mondon ĉar unu el liaj NBT-dosieroj estas difektita "
				+ "(ekzemple: <code>level.dat</code>, <code>playerdata/*.dat</code>, aŭ chunkoj).<br>"
				+ "La specifa eraro estas: <code>UTFDataFormatException: malĝusta enigo apud bajto " + byteCorrupto
				+ "</code>.<br><br>" + "<b style='color:#" + config.obtenerColorAdvertencia() + ";'>"
				+ "⚠️ Antaŭ ol provi iun riparon, faru plenan kopion de la dosierujo de via mondo.</b><br><br>"
				+ "Vi povas provi ripari la difektitan dosieron uzante <b>redaktilon por NBT</b> kiel <a href='https://github.com/tryashtar/nbt-studio'>NBT Studio</a>.<br>"
				+ "Se la damaĝo estas grava, uzu <b>heksan redaktilon</b> (kiel HxD) por ekzameni kai ğustigi nevalidajn bajtojn "
				+ "(nur se vi havas sperton pri la NBT-formato).<br>"
				+ "Fine, vi povas restaŭri el savkopio aŭ uzi la funkcion <i>repair world</i> de aldonaĵoj kiel <code>FTB Backup</code>.</b>";
	}

	@Override
	public String solucionErrorCargaNBTMundoCorrupto() {
		return "• <b>Faru plenan sekuran kopion de la mondo-dosierujo</b> antaŭ ol provi iun ajn riparon.<br>"
				+ "• Uzu NBT-redaktilon (kiel NBT Studio) por malfermi kai ripari la difektitan dosieron.<br>"
				+ "• Se malsukcesas, ekzamenu la dosieron per heksa redaktilo je la pozicio de la difektita bajto.<br>"
				+ "• Se vi ne havas sperton, restaŭru el lastatempa sekura kopio.";
	}

	@Override
	public String nombreErrorCargaNBTMundoCorrupto() {
		return "Difektita mondo: eraro dum ŝarĝado de NBT datumoj";
	}

	@Override
	public String problema_con_openAL() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Vi havas problemon kun OpenAL. Foje peliloj Nouveau povas kaŭzi tion, sed foje la versio de OpenAL en via aplikaĵo ne estas kompatibla kun tiu en via distribuaĵo, do vi devas uzi la version el via distribuaĵo. Tio estas aparte ofta ĉe Red Hat-similaj distribuaĵoj kai kun sono-modifoj kiel Sound Physics Remastered. Vidu ĉi tiun gvidilon por plia helpo: <a href='https://www.reddit.com/r/linux_gaming/comments/15zrzcw/how_to_fix_minecraft_sound_problems_using/' target='_blank'>Kiel solvi sonojn en Minecraft sur Linux</a>.</span>";
	}

	@Override
	public String errorArchivoBloqueadoPorOtroProceso() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "La servilo ne povas lanĉiĝi ĉar dosiero de la mondo estas blokita de alia procezo.<br>"
				+ "Tio kutime okazas se:<br>" + "• Jam ekzistas funkcianta servila instanco.<br>"
				+ "• Antiviruso aŭ dosierumilo havas malfermitan la dosierujon de via mondo.<br>"
				+ "• La antaŭa procezo ne ĝuste ĉesis kai lasis dosierojn blokitajn.</b>";
	}

	@Override
	public String solucionErrorArchivoBloqueadoPorOtroProceso() {
		return "• <b>Fermu ĉiujn servilajn instancojn</b> (inkluzive de fono-procezoj kiel javaw.exe).<br>"
				+ "• Se vi uzas gastigan panelon (kiel Multicraft), tute restartigu la servilon per la panelo.<br>"
				+ "• <b>Tempe malaktivigu vian antiviruson</b> se vi suspektas ke ĝi blokas dosierojn.<br>"
				+ "• Je lokaj sistemoj, fermu ajnan Fenestron-Eksplorilan fenestron kiun montras vian mondan dosierujon.<br>"
				+ "• Se daŭras la problemo, mane forigu la dosieron <code>session.lock</code> ene de via monda dosierujo (nur se vi certas ke neniu alia servilo funkcias).";
	}

	@Override
	public String nombreErrorArchivoBloqueadoPorOtroProceso() {
		return "Monda dosiero blokita de alia procezo";
	}

	@Override
	public String errorClaseFinalExtendida(String claseHija, String clasePadreFinal) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "La aldonaĵo provis plilongigi la klason <code>" + clasePadreFinal + "</code>, "
				+ "sed tiu ĉi klaso nun estas <b>fina</b> kai ne povas esti heredita.<br>"
				+ "La problemeca klaso estas: <code>" + claseHija + "</code>.<br><br>"
				+ "Tio kutime okazas kiam aldonaĵo estas kompilita por antaŭa versio de Minecraft aŭ alia baza aldonaĵo, "
				+ "kiu markis kelkajn klason kiel <code>final</code> en lastatempaj versioj.</b>";
	}

	@Override
	public String solucionErrorClaseFinalExtendida() {
		return "• <b>Ĝisdatigu ĉiujn implikitajn aldonaĵojn</b>, precipe tiujn kiuj eble rilatas al la menciita baza aldonaĵo.<br>"
				+ "• Se daŭras la problemo, serĉu version de la aldonaĵo kompatan kun via nuna versio de Minecraft kai ties dependecoj.<br>"
				+ "• En iuj kazoj, forigo de la aldonaĵo enhavanta la filan klason povas helpi konfirmi la kaŭzon.";
	}

	@Override
	public String nombreErrorClaseFinalExtendida() {
		return "Demando pri heredo de fina klaso";
	}

	@Override
	public String errorRubidiumObsoletoConIris() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Vi uzas <b>Rubidium</b> (malnovan furkilon de Sodium por Forge) kun <b>Iris aŭ Oculus</b>.<br>"
				+ "En lastatempaj versioj de Minecraft (1.19.2+), "
				+ "Rubidium ne sekvis la pacon de Sodium kai havas problemojn pri dependecoj.<br><br>"
				+ "Ĉi tiu eraro ankaŭ povas okazi pro konflikto inter rendimentaj aldonaĵoj (Sodium, Rubidium, Embeddium, Bedium, Xeonium, ktp.) aŭ Iris Shaders kun alia aldonaĵo.</b>";
	}

	@Override
	public String solucionRubidiumObsoletoConIris() {
		return "• <b>Forigu Rubidium</b> el via dosierujo <code>mods</code>.<br>"
				+ "• <b>Instalu <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a></b>, "
				+ "la aktivan kai kompatan furkilon de Sodium por Forge kiun subtenas Iris/Oculus en 1.20+.<br>"
				+ "• Certigu ke vi ne havas pli ol unu furkilon de Sodium instalitan samtempe (ekzemple: Rubidium + Embeddium).<br>"
				+ "• Se vi uzas Oculus anstataŭe de Iris, kontrolu ke ĝi ankaŭ estas kompata kun via versio de Forge kai Embeddium.";
	}

	@Override
	public String nombreErrorRubidiumObsoletoConIris() {
		return "Malnova Rubidium kun Iris/Oculus (OptionInstance estas final)";
	}

	@Override
	public String errorVoiceChatPuertoOcupado() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "La aldonaĵo <code>Simple Voice Chat</code> ne povas lanĉi siajn voĉan servilon ĉar "
				+ "la UDP-pordo jam estas uzata aŭ la agordita IP-adreso ne validas.<br>"
				+ "Tio ne malebligas lanĉon de la ludo, sed malŝaltas la voĉan babilejan funkcion.</b>";
	}

	@Override
	public String solucionErrorVoiceChatPuertoOcupado() {
		return "• <b>Fermu ajnan alian instancon de Minecraft</b> aŭ aplikaĵon kiun uzas la UDP-pordon 24454.<br>"
				+ "• Se vi estas sur servilo, certigu ke <b>neniu alia servo</b> uzas tiun pordon.<br>"
				+ "• En la agordoj de la aldonaĵo (<code>config/voicechat/</code>), ŝanĝu la UDP-pordon al libera (ekzemple, 24455).<br>"
				+ "• Se vi uzas propran IP-adreson, kontrolu ke ĝi estas ĝusta aŭ lasu ĝin malplena por uzi la defaŭltan.";
	}

	@Override
	public String nombreErrorVoiceChatPuertoOcupado() {
		return "Voĉa Babilejo: UDP-pordo okupita aŭ nevalida IP";
	}

	@Override
	public String errorBlockItemNuloCreate(String nombreBlockItem) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "La BlockItem <code>" + nombreBlockItem
				+ "</code> havas nulan blokon.<br>"
				+ "Tiu eraro kutime okazas en <b>aldonaĵoj por Create</b> (kiel <code>dndecor</code>, <code>createdeco</code>) "
				+ "kiam ekzistas konfliktoj kun <code>Amendments</code>, <code>Moonshine</code>, aŭ malĝusta komencaĵo de blokoj.<br>"
				+ "<b>Noto:</b> Tio ne estas rekte eraro de Amendments, sed simptomo de pli profunda problemo pri registra ŝarĝado.</b>";
	}

	@Override
	public String solucionErrorBlockItemNuloCreate() {
		return "• <b>Ĝisdatigu ĉiujn rilatajn aldonaĵojn:</b> Create, Amendments, Moonshine, kai ajnan aldonaĵon (precipe <code>dndecor</code> kai <code>createdeco</code>).<br>"
				+ "• Se daŭras la problemo, <b>forigu tempore la Create-aldonaĵojn</b> unu post alia por trovi la kulpan.<br>"
				+ "• Certigu ke <b>Amendments kai Moonshine estas kompatoblaj</b> kun via versio de Create kai Forge.<br>"
				+ "• Kontrolu ĉu ekzistas beta-versioj aŭ aktualigitaj fork'oj de la problemaj aldonaĵoj.";
	}

	@Override
	public String nombreErrorBlockItemNuloCreate() {
		return "Nula BlockItem en Create-aldonaĵo";
	}

	@Override
	public String modIncompatibleConCargadorActivo(List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorAdvertencia()).append(";'>").append(
				"Malsukcesis trovi aldonaĵojn kiuj ne apartenas al iu aktiva platformo (Forge, Fabric, ktp.):<ul>");
		for (String mod : mods) {
			sb.append("<li><code>").append(mod).append("</code></li>");
		}
		sb.append("</ul>Tio kutime okazas kiam:<br>")
				.append("• Oni miksis aldonaĵojn de <b>Fabric kai Forge</b> en la sama dosierujo.<br>")
				.append("• Oni instalas aldonaĵon por nekompatibla versio de Minecraft.<br>")
				.append("• La aldonaĵo estas difektita aŭ ne validas kiel dosiero JAR.</b>");
		return sb.toString();
	}

	@Override
	public String solucionModIncompatibleConCargadorActivo() {
		return "• <b>Kontrolu ke ĉiuj aldonaĵoj estas por la sama platformo</b> (Forge <b>aŭ</b> Fabric, ne ambaŭ).<br>"
				+ "• Uzu la <b>arbo de aldonaĵoj</b> por identigi kiun platformon detektas ĉiu dosiero.<br>"
				+ "• Forigu ajnan aldonaĵon kiun vi ne rekonoas aŭ kiu estas por malsama platformo.<br>"
				+ "• Se vi uzas lanĉilon kiel CurseForge aŭ Prism, certigu ke via profilo estas ĉefe agordita.";
	}

	@Override
	public String nombreModIncompatibleConCargadorActivo() {
		return "Aldonaĵo nekompatibla kun aktiva ŝarĝilo";
	}

	@Override
	public String errorCreacionModeloFallida(String modid, String nombreModelo) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "Malsukcesis krei modelon <code>" + modid
				+ ":" + nombreModelo + "</code>.<br>" + "Tio indikas ke la aldonaĵo <code>" + modid
				+ "</code> havas difektitajn, mankantajn "
				+ "aŭ nekompatiblajn rimedojn por via versio de Minecraft.</b>";
	}

	@Override
	public String solucionErrorCreacionModeloFallida() {
		return "• <b>Ĝisdatigu la aldonaĵon</b> al la plej nova versio kompata kun via instanco.<br>"
				+ "• Se vi uzas evoluantan aŭ ĉefan version, revenu al la oficiala versio.<br>"
				+ "• Kontrolu ke la dosiero JAR ne estas difektita (reinstalu ĝin).<br>"
				+ "• Se daŭras la problemo, raportu la eraron al la verkinto de la aldonaĵo inkluzive ĉi tiun protokolon.";
	}

	@Override
	public String nombreErrorCreacionModeloFallida() {
		return "Malsukcesis krei rimedan modelon";
	}

	@Override
	public String conflictoMoonlightIceberg() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Detektis gravan konflikton inter la aldonaĵoj <code>Moonlight</code> kai <code>Iceberg</code>.<br>"
				+ "Ambaŭ provas registri rimedajn reŝarĝajn sistemojn nekompatibile, "
				+ "kiu kaŭzas malsukceson de OpenGL pro foresto de valida grafika konteksto.<br>"
				+ "Tiu problemo estas ofta dum uzado de versioj de Forge kiuj inkludas adaptilojn por Fabric-aldonaĵoj.</b>";
	}

	@Override
	public String solucionConflictoMoonlightIceberg() {
		return "• <b>Ĝisdatigu ambaŭn aldonaĵojn</b> al iliaj lastaj versioj kompatoblaj kun via versio de Forge.<br>"
				+ "• Se daŭras la problemo, <b>forigu tempore Iceberg</b>, ĉar Moonlight kutime estas pli grava dependeco por aliaj aldonaĵoj.<br>"
				+ "• Certigu ke vi ne havas duoblan aŭ miksitajn versiojn de Forge/Fabric por tiuj ĉi aldonaĵoj.<br>"
				+ "• Kontrolu ĉu iu alia aldonaĵo (kiel Supplementaries, Citadel, ktp.) jam enhavas funkciecon de Iceberg ene.";
	}

	@Override
	public String nombreConflictoMoonlightIceberg() {
		return "Grava konflikto: Moonlight kontraŭ Iceberg (OpenGL sen konteksto)";
	}

	@Override
	public String instantanea() {
		return "Bildaĵo";
	}

	@Override
	public Object desdeUltimaInstantanea() {
		return "Ekde lasta bildaĵo";
	}

	@Override
	public String seleccionarUnArchivo() {
		return "Elekti dosieron";
	}

	@Override
	public String instantaneaCreadaCorrectamente() {
		return "Bildaĵo sukcese kreita";
	}

	@Override
	public String errorCreandoInstantanea() {
		return "Eraro dum kreo de bildaĵo";
	}

	@Override
	public String consejo() {
		return "Konsilo";
	}

	@Override
	public String resultadoMuestra() {
		return "Montri rezulton";
	}

	@Override
	public String historaDeModsDesc() {
		return "<html>" + "<body style='font-family: sans-serif; font-size: 12px;'>"
				+ "  <b>Konsilo:</b> Elektu du protokolajn dosierojn por kompari liston de aldonaĵoj. "
				+ "  La rezulto montras <span style='color:%s;'>aldonitajn (+)</span> kai "
				+ "  <span style='color:%s;'>forigitajn (&#8722;)</span> bazite sur normigitaj nomoj. "
				+ "  Uzu la butonon 'Bildaĵo' por krei kopion de ekzistanta dosiero per etendita nomo .instantanea."
				+ "</body>" + "</html>";
	}

	@Override
	public String texto_de_boton_compartir_markdown() {
		return "Akiri retejojn de protokoloj kiel Markdown sen raporto";
	}

	@Override
	public String titulo_configuracion() {
		return "Agordo";
	}

	@Override
	public String columna_url() {
		return "URL";
	}

	@Override
	public String error_inesperado_al_compartir() {
		return "Necerta eraro dum kunhavigo.";
	}

	@Override
	public String error_inesperado_al_generar_enlaces() {
		return "Necerta eraro dum genero de ligiloj.";
	}

	@Override
	public String error_inesperado_al_procesar_boton() {
		return "Necerta eraro dum prilaboro de butono.";
	}

	@Override
	public String sin_archivo_para_abrir() {
		return "Neniu dosiero estas ligita por malfermi.";
	}

	@Override
	public String archivo_no_existe_prefijo() {
		return "Dosiero ne ekzistas:\n";
	}

	@Override
	public String no_se_pudo_editar_se_copia_ruta() {
		return "Ne povis malfermi en redaktilo.\nLa vojo estos kopita al tondejo.";
	}

	@Override
	public String no_se_pudo_abrir_se_copia_ruta() {
		return "Ne povis malfermi dosieron; la vojo estis kopita al tondejo.";
	}

	@Override
	public String escritorio_no_soportado_se_copia_ruta() {
		return "Labortablo ne subtenata; la vojo estis kopita al tondejo.";
	}

	@Override
	public String limite_de_solicitudes() {
		return "Vi spertas limon de petoj. Provuzu alian registran retejon aŭ alian registran API-n.";
	}

	@Override
	public String texto_de_boton_compartir_enlace() {
		return "Komuniki ligilon";
	}

	@Override
	public String infoDeTrazos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Rezolvi suprajn partojn de trunkoj estas unua prioritato. " + "La formato estas Nivelo, Linio. "
				+ "Ĉiuj protokoloj havas nombran sistemon. " + Verificaciones.nl_html
				+ "Ĝenerale vi bezonas serĉi plej malsuprajn nivelojn en ĉiuj protokoloj; spuradoj kun altpoziciaj niveloj kutime estas malveraj pozitivoj. "
				+ "Gravegas uzi vian kapablon rigardi en la konzolon, ĉar analizo de spuradoj ne estas perfekta kiam ekzistas multaj spuradoj."
				+ "</b>";
	}

	// --- Serĉilo pri Ordo-Kanario (Warrant Canary) ---
	/**
	 * Teksto sur la butono por la serĉilo pri ordo-kanario. Ekzemple: "Serĉilo pri
	 * ordo-kanario"
	 */
	@Override
	public String buscador_canario_de_orden_label() {
		return "Serĉilo pri ordo-kanario";
	}

	/**
	 * Mesaĝo montrita en dialogo informante ke la funkcio estos disponebla baldaŭ.
	 */
	@Override
	public String buscador_canario_de_orden_mensaje_proximamente() {
		return "Ĉi tiu funkcio estos disponebla baldaŭ.";
	}

	/**
	 * Titolo de la dialogo, kiu informas pri la venonta disponebleco de la serĉilo
	 * pri ordo-kanario.
	 */
	@Override
	public String buscador_canario_de_orden_titulo_proximamente() {
		return "Baldaŭ";
	}

	@Override
	public String nombre_de_mods_incompatibles_crash_assistant() {
		return "Nekongruaj aldonaĵoj kun Crash Assistant (Malveraĵo)";
	}

	@Override
	public String nombre_de_modpack_incompatible_crash_assistant() {
		return "Nekongrua Modpack kun CrashAssistant";
	}

	@Override
	public String advertenciaCrashAssistantModpackIncompatibleFalso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant havas liston de aldonaĵoj kiujn ĝi diras esti nekongruaj, sed ni ne havas pruvon ke ili estas nekongruaj kai la eraro estas nur angle. Se vi volas ludi per tiuj aldonaĵoj, vi povas redakti la dosieron <code>config/crash_assistant/config.toml</code> kai ŝanĝi <code>enabled = true</code> en [kompatibileco] al <code>enabled = false</code>.</b>";
	}

	@Override
	public String advertenciaCrashAssistantModsIncompatibles() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant povas diri ke iuj aldonaĵoj estas nekongruaj, sed foje ili estas kompatataj kai la eraro estas nur en unu lingvo. Se vi volas uzi tiujn aldonaĵojn, vi povas redakti la dosieron <code>config/crash_assistant/problematic_mods_config.json</code> kai ŝanĝi <code>should_crash_on_startup</code> de <code>true</code> al <code>false</code>.</b>";
	}

	@Override
	public String errorDependenciaSimple(String modId, String dependencia, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Eraro: La aldonaĵo '" + modId
				+ "' bezonas la aldonaĵon '" + dependencia + "'. Nuntempe, " + actual + "." + "</span>";
	}

	@Override
	public String errorDependenciaNoInstalada(String modId, String dependencia, String requerido) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Eraro: La aldonaĵo '" + modId
				+ "' postulas version '" + requerido + "' aŭ pli novan de '" + dependencia
				+ "', sed la aldonaĵo ne estas instalita." + "</span>";
	}

	// En la klaso MonitorDePID.idioma (aldonu tiun metodon)
	public String errorSuperbWarfareIncompatible(String modId, String dependencia, String versionActual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Eraro: La aldonaĵo '" + modId
				+ "' ne estas kompata kun la nuna versio de '" + dependencia + "'. "
				+ "Vi devas forigi la aldonaĵon 'Iris/Oculus & GeckoLib Compat' ĉar ĝi ne estas kompata kun Superb Warfare kai ne funkcias per la plej nova versio de GeckoLib. "
				+ "Nuna versio: " + versionActual + "</span>";
	}

	public String fallo_ejecucion_tarea_descripcion(String clase) {
		return "오류: '" + clase + "' 클래스의 작업을 실행할 수 없습니다. " + "이 오류는 서로 호환되지 않거나 설치된 다른 모드와 충돌하는 모드에서 흔히 발생합니다.";
	}

	public String nombre_fallos_ejecucion_tareas() {
		return "작업 실행 실패";
	}

	public String recomendacion_fallos_ejecucion() {
		return "이러한 종류의 오류는 일반적으로 모드 간의 호환성 문제로 인해 발생합니다. " + "특히 ConnectorMod과 함께 제대로 작동하지 않는 모드에서 흔합니다.";
	}

	public String info_clase_problematica() {
		return "문제 있는 클래스:";
	}

	public String ver_en_log() {
		return "로그에서 보기";
	}

	public String no_se_encontraron_clases_problema() {
		return "실행 문제가 있는 특정 클래스를 찾을 수 없습니다.";
	}

	@Override
	public String errorConflictoOptiFineEMF() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektis gravan konflikton inter OptiFine kai Entity Model Features (EMF). "
				+ "Ĉi tiuj aldonaĵoj ne estas kompatataj kai kaŭzas fiaskon de enĵeto kiun malhelpas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEMF() {
		return "Konflikto inter OptiFine kai Entity Model Features";
	}

	@Override
	public String pasoConflictoOptiFineEMF() {
		return "Malinstalu aŭ OptiFine aŭ Entity Model Features, ĉar ili ne estas kompatataj inter si.";
	}

	@Override
	public String errorConflictoOptiFineFusion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektis gravan konflikton inter OptiFine kai Fusion. "
				+ "Ĉi tiuj aldonaĵoj ne estas kompatataj kai kaŭzas fiaskon de enĵeto kiun malhelpas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineFusion() {
		return "Konflikto inter OptiFine kai Fusion";
	}

	@Override
	public String pasoConflictoOptiFineFusion() {
		return "Malinstalu aŭ OptiFine aŭ Fusion, ĉar ili ne estas kompatataj inter si.";
	}

	@Override
	public String errorConflictoFlywheelSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Flywheel (postulita de Create) bezonas Sodium 0.6.0-beta.2 aŭ pli novan. Rubidium estas 0.5.3. "
				+ "Konsideru uzi <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> kiel alternativon."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFlywheelSodium() {
		return "Konflikto inter Flywheel kai versio de Sodium";
	}

	@Override
	public String pasoConflictoFlywheelSodium() {
		return "Ĝisdatigu Sodium al 0.6.0-beta.2 aŭ pli supre, aŭ instalu <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> kiel kompatan alternativon.";
	}

	@Override
	public String errorConflictoOptiFineEpicFight() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektis gravan konflikton inter OptiFine kai Epic Fight. "
				+ "Ĉi tiuj aldonaĵoj ne estas kompatataj kai kaŭzas fiaskon de enĵeto kiun malhelpas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEpicFight() {
		return "Konflikto inter OptiFine kai Epic Fight";
	}

	@Override
	public String pasoConflictoOptiFineEpicFight() {
		return "Malinstalu aŭ OptiFine aŭ Epic Fight, ĉar ili ne estas kompatataj inter si.";
	}

	@Override
	public String errorConflictoOptiFineRubidium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita gravaj konflikto inter OptiFine kaj Rubidium. "
				+ "Tiuj modoj ne estas kongruaj kaj kaŭzas enjekcian fiaskon, kiu malpermesas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineRubidium() {
		return "Konflikto inter OptiFine kaj Rubidium";
	}

	@Override
	public String pasoConflictoOptiFineRubidium() {
		return "Forigu OptiFine aŭ Rubidium, ĉar ili ne estas kongruaj unu kun la alia.";
	}

	@Override
	public String errorFreeCamServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "FreeCam provas ŝargiĝi sur dediĉita servilo, sed ĝi estas kompatibla nur kun la kliento. "
				+ "Forigu FreeCam de la servilo aŭ certigu, ke ĝi estas instalita nur sur la kliento." + "</b>";
	}

	@Override
	public String nombreDeErrorFreeCamServidor() {
		return "FreeCam sur dediĉita servilo";
	}

	@Override
	public String pasoErrorFreeCamServidor() {
		return "Forigu FreeCam de la dediĉita servilo, ĉar ĝi devas esti instalita nur sur la kliento.";
	}

	@Override
	public String errorEntityTextureFeaturesServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Entity Texture Features (ETF) provas ŝargiĝi sur dediĉita servilo, sed ĝi estas kompatibla nur kun la kliento. "
				+ "Forigu ETF de la servilo aŭ certigu, ke ĝi estas instalita nur sur la kliento." + "</b>";
	}

	@Override
	public String nombreDeErrorEntityTextureFeaturesServidor() {
		return "Entity Texture Features sur dediĉita servilo";
	}

	@Override
	public String pasoErrorEntityTextureFeaturesServidor() {
		return "Forigu Entity Texture Features de la dediĉita servilo, ĉar ĝi devas esti instalita nur sur la kliento.";
	}

	@Override
	public String errorEULANoAceptado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Vi devas akcepti la EULOn de Minecraft por ruli la servilon. "
				+ "Redaktu la dosieron eula.txt kaj ŝanĝu 'eula=false' al 'eula=true'." + "</b>";
	}

	@Override
	public String nombreDeErrorEULANoAceptado() {
		return "EULA de Minecraft ne akceptita";
	}

	@Override
	public String pasoErrorEULANoAceptado() {
		return "Redaktu la dosieron eula.txt en la servila dosierujo kaj ŝanĝu 'eula=false' al 'eula=true'.";
	}

	@Override
	public String errorOptiFineServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OptiFine provas ŝargiĝi sur dediĉita servilo, sed ĝi estas kompatibla nur kun la kliento. "
				+ "Forigu OptiFine de la servilo aŭ certigu, ke ĝi estas instalita nur sur la kliento." + "</b>";
	}

	@Override
	public String nombreDeErrorOptiFineServidor() {
		return "OptiFine sur dediĉita servilo";
	}

	@Override
	public String pasoErrorOptiFineServidor() {
		return "Forigu OptiFine el la dediĉita servilo, ĉar ĝi devas esti instalita nur sur la kliento. Tiu problemo ankaŭ ofte rezultas el instalo de OptiFine-versio por malĝusta versio de Minecraft aŭ el konflikto inter alia mod kaj OptiFine.";
	}

	@Override
	public String errorIronSpellbooksVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iron's Spellbooks estas malĝuste markita por 1.20.1 sed uzas metodojn de 1.21.1. "
				+ "La mod provas uzi ResourceLocation.fromNamespaceAndPath, kiu ne ekzistas en 1.20.1." + "</b>";
	}

	@Override
	public String nombreDeErrorIronSpellbooksVersion() {
		return "Versio-eraro en Iron's Spellbooks";
	}

	@Override
	public String pasoErrorIronSpellbooksVersion() {
		return "Certigu, ke vi uzas la ĝustan version de Iron's Spellbooks kongruan kun via Minecraft-versio.";
	}

	@Override
	public String errorConflictoOptiFineEmbeddium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita gravaj konflikto inter OptiFine kaj Embeddium. "
				+ "Tiuj modoj ne estas kongruaj kaj kaŭzas enjekcian fiaskon, kiu malpermesas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEmbeddium() {
		return "Konflikto inter OptiFine kaj Embeddium";
	}

	@Override
	public String pasoConflictoOptiFineEmbeddium() {
		return "Forigu OptiFine aŭ Embeddium, ĉar ili ne estas kongruaj unu kun la alia.";
	}

	@Override
	public String noPuedeAnalizarJSON() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Tio estas ofta ĉe konfliktaj mondo-generantaj modoj, precipe Terralinth, AmplifiedNether, Nullscape kaj Incendium, kaj aliaj mondo-generantaj modoj. Eble vi devas instali mankantan modon.</span>";
	}

	@Override
	public String errorControllableServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Controllable provas ŝargiĝi sur dediĉita servilo, sed ĝi estas kompatibla nur kun la kliento. "
				+ "Forigu Controllable de la servilo aŭ certigu, ke ĝi estas instalita nur sur la kliento." + "</b>";
	}

	@Override
	public String nombreDeErrorControllableServidor() {
		return "Controllable sur dediĉita servilo";
	}

	@Override
	public String pasoErrorControllableServidor() {
		return "Forigu Controllable de la dediĉita servilo, ĉar ĝi devas esti instalita nur sur la kliento.";
	}

	@Override
	public String errorSupplementariesCargaServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Supplementaries kaŭzas eraron, kiu malhelpas la ŝargadon de la servilo. "
				+ "La mod havas problemojn kun la registo de fajrokondutoj, kiuj kaŭzas fiaskon dum la ŝargado de datapack-oj."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorSupplementariesCargaServidor() {
		return "Supplementaries malhelpas la ŝargadon de la servilo";
	}

	@Override
	public String pasoErrorSupplementariesCargaServidor() {
		return "Provu ĝisdatigi Supplementaries al la plej nova versio aŭ malaktivigu ĝin provizore por permesi la ŝargadon de la servilo.";
	}

	@Override
	public String errorGroovyModloaderModuloFaltante() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Groovy Modloader (GML) trovis problemon pro mankantaj Jackson-moduloj. "
				+ "Iuj modoj kiel Valkyrien Skies povas kaŭzi tiun eraron pro ne inkluzivi ĉiujn necesajn dependecojn."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorGroovyModloaderModuloFaltante() {
		return "Mankanta Jackson-modulo en Groovy Modloader";
	}

	@Override
	public String pasoErrorGroovyModloaderModuloFaltante() {
		return "Forigu Groovy Modloader kaj rilatajn modojn kiel Valkyrien Skies, kiuj povas kaŭzi konfliktojn de dependecoj.";
	}

	@Override
	public String errorEveryCompatNombreInvalido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Every Compat trovis nevalidan nomon de lignon blokon. "
				+ "Every Compat ĝenerale havas multajn problemojn. Ne uzu ĝin!" + "</b>";
	}

	@Override
	public String nombreDeErrorEveryCompatNombreInvalido() {
		return "Nevalida nomo en Every Compat";
	}

	@Override
	public String pasoErrorEveryCompatNombreInvalido() {
		return "Kontrolu la risurcpakojn aŭ modojn, kiuj uzas Every Compat, ĉar ili povas enhavi nevalidajn bloknomojn.";
	}

	@Override
	public String errorCodigo1073741819() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erara kodo (-1073741819) estis trovita, kiu povas esti kaŭzita de supermetoj (overlays) kiel GameCaster de Razer, Discord, OBS Studio aŭ problemoj kun NVIDIA-aj peliloj."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCodigo1073741819() {
		return "Erara kodo -1073741819";
	}

	@Override
	public String pasoErrorCodigo1073741819() {
		return "Provu malŝalti supermetojn kiel GameCaster, Discord aŭ OBS Studio, kaj kontrolu ke viaj NVIDIA-aj peliloj estu ĝisdataj.";
	}

	@Override
	public String errorImmersiveTooltipsSinDependencia() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Immersive Tooltips는 dependencia인 Immersive Messages가 필요하지만 설치되어 있지 않습니다. "
				+ "Immersive Tooltips가 제대로 작동하려면 Immersive Messages를 설치하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorImmersiveTooltipsSinDependencia() {
		return "dependencia 없는 Immersive Tooltips";
	}

	@Override
	public String pasoErrorImmersiveTooltipsSinDependencia() {
		return "Immersive Tooltips에 필요한 dependencia인 Immersive Messages를 설치하세요.";
	}

	@Override
	public String errorMedievalOriginsCast() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Medieval Origins havas kongruecproblemon kun Apoli Mod, kie ItemStack ne povas esti 'cast'-ita al EntityLinkedItemStack. "
				+ "Tio estas komuna en versioj pli novaj ol 6.6.0. Konsideru uzi pli malnovan version aŭ ŝanĝi inter versioj de Fabric kaj Forge."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorMedievalOriginsCast() {
		return "Eraro de 'cast' en Medieval Origins";
	}

	@Override
	public String pasoErrorMedievalOriginsCast() {
		return "Uzu version de Medieval Origins 6.6.0 aŭ pli malnovan, aŭ provu ŝanĝi inter versioj de Fabric kaj Forge de la mod.";
	}

	@Override
	public String errorReignOfNetherMusicManager() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Reign of Nether kaŭzas eraron kun Registry Object ne ĉeestanta en MusicManager. "
				+ "Ĉi tiu problemo rilatas al la mixin de MusicManager de Reign of Nether." + "</b>";
	}

	@Override
	public String nombreDeErrorReignOfNetherMusicManager() {
		return "Eraro de MusicManager en Reign of Nether";
	}

	@Override
	public String pasoErrorReignOfNetherMusicManager() {
		return "Provu ĝisdatigi Reign of Nether aŭ provizore forigi ĝin por solvi la eraron.";
	}

	@Override
	public String errorYesSteveModelLinux() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "YesSteveModel subtenas la servilon YSM nur sur Linux aŭ Android. "
				+ "Ĉi tiu problemo estis riparita en pli novaj versioj ekde la 23-a de novembro 2025 sur Modrinth."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorYesSteveModelLinux() {
		return "YesSteveModel ne kongruas kun Linux";
	}

	@Override
	public String pasoErrorYesSteveModelLinux() {
		return "Ĝisdatigu YesSteveModel al pli nova versio el Modrinth, ĉar la problemo estis riparita post la 23-a de novembro.";
	}

	@Override
	public String errorConflictoMovingElevatorsOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita grava konflikto inter Moving Elevators kaj OptiFine. "
				+ "Tiuj modoj ne estas kongruaj kaj kaŭzas enjekcian fiaskon, kiu malpermesas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoMovingElevatorsOptiFine() {
		return "Konflikto inter Moving Elevators kaj OptiFine";
	}

	@Override
	public String pasoConflictoMovingElevatorsOptiFine() {
		return "Forigu OptiFine aŭ Moving Elevators, ĉar ili ne estas kongruaj unu kun la alia.";
	}

	@Override
	public String errorConflictoFabricAPIOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita grava konflikto inter Fabric API (fabric-resource-loader-v0) kaj OptiFine. "
				+ "Tiuj modoj ne estas kongruaj kaj kaŭzas enjekcian fiaskon, kiu malpermesas lanĉon de la ludo."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFabricAPIOptiFine() {
		return "Konflikto inter Fabric API kaj OptiFine";
	}

	@Override
	public String pasoConflictoFabricAPIOptiFine() {
		return "Forigu OptiFine aŭ ĝisdatigu Fabric API al kongrua versio.";
	}

	@Override
	public String errorModLauncherTransformationService(String claseProveedor) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Modo havas difektitan ITransformationService, kiu ne povas esti instancigita: " + claseProveedor
				+ ". " + "Ĉi tiu modo devas esti forigita por permesi lanĉon de la ludo." + "</b>";
	}

	@Override
	public String nombreDeErrorModLauncherTransformationService() {
		return "Difektita ITransformationService";
	}

	@Override
	public String pasoErrorModLauncherTransformationService(String claseProveedor) {
		return "Forigu la modon, kiu enhavas la klason " + claseProveedor
				+ ", ĉar ĝi havas difektitan ITransformationService.";
	}

	@Override
	public String errorVersionInvalidaMod(String version) {
		return "<span style='color:#" + config.obtenerColorError() + "'>Modo havas nevalidan versiospecifon. "
				+ "La versio devas esti ĉirkaŭita de kvadrataj krampoj. "
				+ "Vi povas uzi la ilon grep/greprf en la flanka panelo serĉante la version </span>" + version
				+ "<span style='color:#" + config.obtenerColorError()
				+ "'> por identigi, kiu modo havas la problemon.</span>";
	}

	@Override
	public String nombreDeErrorVersionInvalidaMod() {
		return "Nevalida versio en modo";
	}

	@Override
	public String pasoErrorVersionInvalidaMod() {
		return "Uzu la ilon grep/greprf en la flanka panelo por serĉi la probleman version kaj trovi la modon, kiu ĝin enhavas.";
	}

	@Override
	public String errorStackSmashingDetected() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro de stack smashing estis trovita, kiu finis la procezon. "
				+ "Tio povas esti kaŭzita de problemoj kun Early Window en Forge/NeoForge/PillowMC aŭ kun LWJGL 3.2.2 kaj pli novaj."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorStackSmashingDetected() {
		return "Stack Smashing Detektita";
	}

	@Override
	public String pasoErrorStackSmashingDetected() {
		return "Kontrolu la agordojn de Early Window kaj konsideru uzi alian version de LWJGL aŭ reviziu modojn rilatajn al frua fenestro.";
	}

	@Override
	public String errorVersionClaseGregTechEasyCore() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GregTechEasyCore estas nur por specifa modpack kaj ne uzebla en ĝeneralaj instalaĵoj, ĉar ĝi kaŭzas problemon."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorVersionClaseGregTechEasyCore() {
		return "GregTechEasyCore kun nekongrua versio de Java";
	}

	@Override
	public String pasoErrorVersionClaseGregTechEasyCore() {
		return "Forigu GregTechEasyCore, ĉar ĝi estas nur por specifa modpack kaj ne kongruas kun via ĝenerala instalaĵo.";
	}

	@Override
	public String errorConflictoMoniLabsConnectorExtras() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita konflikto inter MoniLabs kaj Connector Extras rilate al modifoj de KubeJS. "
				+ "Tiuj modoj ne estas kongruaj en siaj KubeJS-modifoj." + "</b>";
	}

	@Override
	public String nombreDeConflictoMoniLabsConnectorExtras() {
		return "Konflikto inter MoniLabs kaj Connector Extras";
	}

	@Override
	public String pasoConflictoMoniLabsConnectorExtras() {
		return "Provu malinstali unu el la modoj (MoniLabs aŭ Connector Extras), ĉar ili konfliktas en siaj KubeJS-modifoj.";
	}

	@Override
	public String errorCompatibilidadIrisDH() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iris postulas Distant Horizons [2.0.4] aŭ DH API versio [1.1.0] aŭ pli nova. "
				+ "Vidu la kongruec-gvidilon ĉe https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e por solvi la problemon."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCompatibilidadIrisDH() {
		return "Kongrueco de Iris kaj Distant Horizons";
	}

	@Override
	public String pasoErrorCompatibilidadIrisDH() {
		return "Vidu la kongruec-gvidilon ĉe https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e kaj ĝisdatigu Iris kaj Distant Horizons al kongruaj versioj.";
	}

	@Override
	public String errorConflictoChunkyDistantHorizons() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita komenca konflikto inter Chunky kaj Distant Horizons: Distant Horizons provis uzi Chunky antaŭ ĝia ŝargo." + "</b>";
	}

	@Override
	public String nombreDeConflictoChunkyDistantHorizons() {
		return "Komenca konflikto inter Chunky kaj Distant Horizons";
	}

	@Override
	public String pasoConflictoChunkyDistantHorizons() {
		return "Ĝisdatigu Chunky kaj Distant Horizons al kongruaj versioj. Se la problemo daŭras, kontrolu la kongruecon de la ŝarga ordo aŭ forigu unu modon.";
	}

	@Override
	public String faltar_de_clases_minecraft() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Vi mankas klasojn de Minecraft. Eblaj kialoj:</b>"
				+ "<ul>"
				+ "<li>Vi havas modojn por aliaj versioj de la ludo. Vi povas uzi <a href='https://wagyourtail.xyz/Projects/MinecraftMappingViewer' target='_blank'>MinecraftMappingViewer</a> por kontroli ĉu la klaso ekzistas en via versio.</li>"
				+ "<li>Vi havas difektitan instalaĵon de Minecraft (komune kun CurseForge App, ModrinthApp/Theseus/Astralrinth kaj aliaj modpack-lanĉiloj). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Vidu la lernilon</a> por solvi problemojn kun CurseForge.</li>"
				+ "<li>Vi havas difektitan coremod-on (se coremod malsukcesas, ĝi povas bloki la ŝarĝon de la klaso).</li>"
				+ "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
	}

	@Override
	public String faltar_de_clases_dangerzone() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Vi mankas klasojn de DangerZone. Eblaj kialoj:</b>"
				+ "<ul>" + "<li>Vi havas modojn por aliaj versioj de la ludo.</li>"
				+ "<li>Vi havas difektitajn coremod-ojn.</li>" + "<li>Vi havas difektitan lanĉilon aŭ instalaĵon.</li>"
				+ "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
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
				+ "'>Vi mankas klasojn de Minecraft Forge. Eblaj kialoj:</b>" + "<ul>"
				+ "<li>Viaj modoj estas por alia build de MinecraftForge.</li>"
				+ "<li>Ekzistas multaj ĝisdatigoj de modloaders por unu versio de Minecraft.</li>"
				+ "<li>Vi havas difektitan instalaĵon (komune kun CurseForge App, ModrinthApp/Theseus/Astralrinth kaj aliaj modpack-lanĉiloj). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Vidu la lernilon</a> por solvi problemojn kun CurseForge.</li>"
				+ "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
	}

	@Override
	public String faltar_de_clases_neoforged() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Vi mankas klasojn de NeoForge. Eblaj kialoj:</b>"
				+ "<ul>" + "<li>Viaj modoj estas por alia build de NeoForge.</li>"
				+ "<li>Ekzistas multaj ĝisdatigoj de modloaders por unu versio de Minecraft.</li>"
				+ "<li>Vi havas difektitan instalaĵon (komune kun CurseForge App, ModrinthApp/Theseus/Astralrinth kaj aliaj modpack-lanĉiloj). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Vidu la lernilon</a> por solvi problemojn kun CurseForge.</li>"
				+ "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
	}

	@Override
	public String faltar_de_clases_fabricloader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Vi mankas klasojn de Fabric Loader. Eblaj kialoj:</b>" + "<ul>"
				+ "<li>Viaj modoj estas por alia build de Fabric Loader.</li>"
				+ "<li>Ekzistas multaj ĝisdatigoj de modloaders por unu versio de Minecraft.</li>"
				+ "<li>Vi havas difektitan instalaĵon (komune kun CurseForge App, ModrinthApp/Theseus/Astralrinth kaj aliaj modpack-lanĉiloj). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Vidu la lernilon</a> por solvi problemojn kun CurseForge.</li>"
				+ "<li>Multaj modoj postulas Fabric API. Bonvolu instali Fabric API se necesas.</li>" + "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
	}

	@Override
	public String faltar_de_clases_pillowmc() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Vi mankas klasojn de PillowMC. Eblaj kialoj:</b>"
				+ "<ul>" + "<li>Viaj modoj estas por alia build de PillowMC.</li>"
				+ "<li>Ekzistas multaj ĝisdatigoj de modloaders por unu versio de Minecraft.</li>"
				+ "<li>Vi havas difektitan instalaĵon (komune kun CurseForge App, ModrinthApp/Theseus/Astralrinth kaj aliaj modpack-lanĉiloj). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Vidu la lernilon</a> por solvi problemojn kun CurseForge.</li>"
				+ "</ul>"
				+ "<p>Noto: Vi povas uzi la ilon <b>grepr/fgrepr</b> en la flankpanelo por trovi la modojn, kiuj referencas la mankantajn klasojn, ĉiam kiam vi uzas '/' en la nomoj.</p>";
	}

	@Override
	public String uraniumLag() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Vi havas modon, kiu intence kaŭzas malrapidon (lag). Uranium estas mod de malrapidigo. Ĝi ne ĉiam kaŭzas kraŝojn, sed iam povas fari tion."
				+ "</b>";
	}

	@Override
	public String errorFallingAttackVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falling Attack estas markita kiel kongrua kun 1.19.*, sed estas por 1.20.*, kio kaŭzas eraron \"klaso ne trovita\". "
				+ "La mod provas uzi DamageSources, kiuj ne ekzistas en la nuna versio de Minecraft." + "</b>";
	}

	@Override
	public String nombreDeErrorFallingAttackVersion() {
		return "Versieraro en Falling Attack";
	}

	@Override
	public String pasoErrorFallingAttackVersion() {
		return "Certigu, ke vi uzas la ĝustan version de Falling Attack, kongruan kun via versio de Minecraft.";
	}

	@Override
	public String necesitasInstalarCfr() {
		String sistema = System.getProperty("os.name").toLowerCase();
		StringBuilder mensaje = new StringBuilder();
		mensaje.append("<html>").append("Vi devas instali CFR (Class File Reader) por uzi tiun ĉi funkcion.<br><br>");

		if (sistema.contains("linux") || sistema.contains("netbsd") || sistema.contains("freebsd")) {
			mensaje.append("En sistemoj Linux, NetBSD aŭ FreeBSD, vi povas instali CFR per via pakaĵadministrilo.<br>")
					.append("Serĉu la pakaĵon ĉe: <a href=\"https://pkgs.org/search/?q=cfr\">https://pkgs.org/search/?q=cfr</a><br><br>");
		}

		mensaje.append("Alternative, vi povas elŝuti la modifitan version uzatan de FabricMC de:<br>")
				.append("<a href=\"https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar\">")
				.append("https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar</a><br><br>")
				.append("Konservu ĝin en la sekva dosierujo:<br>").append("<b>")
				.append(new java.io.File(com.asbestosstar.crashdetector.Statics.carpeta_mundial_como_archivo, "cfr/")
						.getAbsolutePath())
				.append("</b><br><br>")
				.append("⚠️ <b>Grava:</b> post instali CFR, vi devas restartigi la modon por ke ĝi ĝuste rekonu ĝin.")
				.append("</html>");
		return mensaje.toString();
	}

	@Override
	public String cfrNoHayRetrato() {
		return "Neniu portreto disponebla";
	}

	@Override
	public String cfrClaseNoEncontrada(String nombreClase) {
		return "Ne eblis trovi la klason: " + nombreClase;
	}

	@Override
	public String tituloCfrSakura() {
		return "Malfasilaĵilo CFR – Sakura Riddle (Neoficiala)";
	}

	@Override
	public String cfrClaseActual() {
		return "Nuna klaso";
	}

	@Override
	public String cfrRetratoDeSakura() {
		return "Portreto de Sakura Riddle";
	}

	@Override
	public String cfrErrorCargarRetrato() {
		return "Eraro dum ŝargado de la portreto";
	}

	public String noticiaLegalCFR() {
		return "Ĉi tiu grafika uzantinterfaco (GUI) por malfasili modojn estas dizajnita por helpi uzantojn identigi la kialojn de programeraroj. "
				+ "Tamen, malfasilo de modoj povas esti necesa, kaj uzantoj devas zorgi ne uzi la generitan kodon por transpasi la Federan Leĝon pri Aŭtorrajtoj. "
				+ "Oni rekomendas kontroli la permesilon de la rilata mod antaŭ ol uzi ajnan akiritan kodon. Plie, ofte modoj ofertas sian fontkodon oficiale, "
				+ "kiu kutime estas pli klara kaj pli facile komprenebla ol malfasilita kodo. Memorindas ke respekto al intelekta propraĵo kaj uzpermesiloj estas fundamenta por "
				+ "la mod-elsvolva komunumo. Vi povas konsulti la Federan Leĝon pri Aŭtorrajtoj ĉe: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFDA.pdf\" target=\"_blank\">Ley Federal de Derechos de Autor (Hispane)</a> "
				+ "kaj la anglan version ĉi tie: <a href=\"https://www.indautor.gob.mx/documentos/marco-juridico/L_Fed_Derecho_de_Autor_(English).pdf\" target=\"_blank\">Copyright Law (Angle)</a>. "
				+ "Ĉar ni estas en CurseForge, ni ankaŭ donas ligilon al la Usona Leĝo pri Aŭtorrajto: "
				+ "<a href=\"https://www.copyright.gov/title17/title17.pdf\" target=\"_blank\">U.S. Copyright Law</a>. "
				+ "Krome, rekomendiĝas ke uzantoj esploru la leĝojn aplikeblajn en sia propra loko. "
				+ "Nia GUI estas nur por simplaj kontroloj; por pli progresinta analizo, oni devus uzi la Forkon Enigma de FabricMC ĉe "
				+ "<a href=\"https://github.com/FabricMC/Enigma\" target=\"_blank\">GitHub</a>. Se oni deziras redakti JAR-dosierojn por flikado sen disponebla fontkodo, oni povas uzi Recaf ĉe "
				+ "<a href=\"https://recaf.coley.software/home.html\" target=\"_blank\">ĝia retejo</a>.";
	}

	@Override
	public String botonDescargarCfr() {
		return "Elŝuti CFR";
	}

	@Override
	public String botonAbrirCarpetaCfr() {
		return "Malfermi instalan dosierujon";
	}

	@Override
	public String colorFondoPrincipal() {
		return "Ĉefa fona koloro";
	}

	@Override
	public String colorTextoBotonReset() {
		return "Koloro de la teksto de la restar-butono";
	}

	@Override
	public String colorTextoCampoBuscar() {
		return "Koloro de la serĉkampa teksto";
	}

	@Override
	public String colorTextoComboFiltro() {
		return "Koloro de la teksto de la falmenuo de filtrado";
	}

	@Override
	public String colorTextoRenderer() {
		return "Koloro de la teksto de la bildigilo (renderilo)";
	}

	@Override
	public String colorTextoOverlayCarga() {
		return "Koloro de la teksto de la ŝarĝa supermeto (overlay)";
	}

	@Override
	public String colorBorde() {
		return "Koloro de la bordero";
	}

	@Override
	public String colorFondoRetrato() {
		return "Fona koloro en portreta reĝimo";
	}

	@Override
	public String colorEnlaceCompartir() {
		return "Koloro de la ligilo por kunhavigi";
	}

	@Override
	public String colorFondoCampoCompartir() {
		return "Fona koloro de la kunhaviga kampo";
	}

	@Override
	public String rosaFondo() {
		return "Rozkolora fono";
	}

	@Override
	public String rosaSuave() {
		return "Milda rozo";
	}

	@Override
	public String moradoAcento() {
		return "Akkentpurpuro";
	}

	@Override
	public String textoOscuro() {
		return "Malhela teksto";
	}

	@Override
	public String bordeSuave() {
		return "Milda bordero";
	}

	@Override
	public String fondoCampo() {
		return "Kampa fono";
	}

	@Override
	public String fondoVistaPrevia() {
		return "Antaŭrigarda fono";
	}

	@Override
	public String sintaxisConstructor() {
		return "Sintaksa koloro: konstruilo";
	}

	@Override
	public String sintaxisMensajeAyudar() {
		return "Sintaksa koloro: helpmesaĝo";
	}

	@Override
	public String sintaxisEtiquetasHtml() {
		return "Sintaksa koloro: HTML-etikedoj";
	}

	@Override
	public String colorFondoVentana() {
		return "Fena fona koloro";
	}

	@Override
	public String colorPanel() {
		return "Panela koloro";
	}

	@Override
	public String colorBotonTexto() {
		return "Butona teksta koloro";
	}

	@Override
	public String colorCampo() {
		return "Kampa koloro";
	}

	@Override
	public String colorBordeDestacado() {
		return "Elstara bordera koloro";
	}

	@Override
	public String colorSeleccionTexto() {
		return "Teksta elekta fona koloro";
	}

	@Override
	public String colorTextoSeleccionado() {
		return "Koloro de la elektita teksto";
	}

	@Override
	public String colorEstadoExito() {
		return "Koloro de stato: sukceso";
	}

	@Override
	public String colorEstadoFallo() {
		return "Koloro de stato: malsukceso";
	}

	@Override
	public String colorEstadoInstantanea() {
		return "Koloro de stato: tujtempa";
	}

	@Override
	public String colorResultadoAnadido() {
		return "Koloro de aldonita rezulto";
	}

	@Override
	public String colorResultadoEliminado() {
		return "Koloro de forigita rezulto";
	}

	@Override
	public String colorBordeScroll() {
		return "Koloro de la rul-streka bordero";
	}

	@Override
	public String colorFondoPanel() {
		return "Fona koloro de la panelo";
	}

	@Override
	public String colorBeigeListas() {
		return "Beĝa koloro de listoj";
	}

	@Override
	public String colorTextoListas() {
		return "Teksta koloro en listoj";
	}

	@Override
	public String colorBordeListas() {
		return "Bordera koloro de listoj";
	}

	@Override
	public String colorBotonFondo() {
		return "Fona koloro de la butono";
	}

	@Override
	public String colorBordeBoton() {
		return "Bordera koloro de la butono";
	}

	@Override
	public String colorDoradoTexto() {
		return "Orkolora teksto";
	}

	@Override
	public String colorPila() {
		return "Koloro de la stakspuro (stack trace)";
	}

	@Override
	public String colorTextoPanel() {
		return "Panea teksta koloro";
	}

	@Override
	public String colorTextoNegro() {
		return "Nigra teksta koloro";
	}

	@Override
	public String colorTextoPrincipal() {
		return "Ĉefa teksta koloro";
	}

	@Override
	public String colorFondoResultados() {
		return "Fona koloro de la rezultoj";
	}

	@Override
	public String colorEstado() {
		return "Koloro de stato";
	}

	@Override
	public String colorTextoDescripcion() {
		return "Priskriba teksta koloro";
	}

	@Override
	public String colorTextoEstado() {
		return "Stata teksta koloro";
	}

	@Override
	public String colorTextoExtra() {
		return "Kroma teksta koloro";
	}

	@Override
	public String colorSeparador() {
		return "Koloro de la dividilo";
	}

	@Override
	public String problema_safe_fetch32_jdk17() {
		return "Detektita indiĝena eraro <code>StubRoutines::SafeFetch32</code>. "
				+ "Ĉi tiu problemo okazas en macOS kun JDK 17.0.9 kaj estas riparita en JDK 17.0.10 aŭ pli nova. https://github.com/async-profiler/async-profiler/issues/747 https://www.minecraftforum.net/forums/support/java-edition-support/3192465-issues-with-jre-17-0-9-in-macos-sonoma-14-2-1";
	}

	@Override
	public String nombre_problema_safe_fetch32_jdk17() {
		return "Indiĝena eraro SafeFetch32 en JDK 17.0.9 (macOS)";
	}

	@Override
	public String solucion_actualizar_jdk_macos() {
		return "Ĝisdatigu vian JDK al versio 17.0.10 aŭ pli nova (ekz. 17.0.15).";
	}

	@Override
	public String solucion_usar_lanzador_con_jdk_actualizado() {
		return "Se vi uzas lanĉilon kiel MultiMC, Prism Launcher aŭ TLauncher, agordu ĝin por uzi pli novan JDK. "
				+ "Iuj jam inkluzivas JDK 17.0.15 integrite.";
	}

	@Override
	public String solucion_desactivar_spark_mod() {
		return "La mod Spark ankaŭ povas kontribui al ĉi tiu eraro. Konsideru ĝin provizore malŝalti. https://www.reddit.com/r/fabricmc/comments/17snlol/game_crashing_when_creating_world/";
	}

	@Override
	public String problema_mcef_inicializacion_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "La mod MCEF (Chromium Embedded Framework) kaŭzas silentan ĉeson.</b>" + "<ul>"
				+ "<li>MCEF estas iniciatigata ĉe la fino de la protokolo, kio normale signifas ke la ludo haltis dum ŝargado.</li>"
				+ "<li>Ĉi tiu mod estas konata pro kaŭzi kraŝojn en Linux, macOS aŭ kun certaj versioj de Java.</li>"
				+ "<li>Ne ĉiam aperas klara eraro, sed la ludo neniam atingas la ĉefmenuon.</li>" + "</ul>"
				+ "<p>Se vi ne bezonas retumilan funkcion en la ludo (kiel retaj mapoj aŭ enigitaj paĝoj), forigu la modon.</p>";
	}

	@Override
	public String nombre_problema_mcef_inicializacion() {
		return "Problemo de iniciatigo de MCEF (mod de enigita retumilo)";
	}

	@Override
	public String solucion_eliminar_mod_mcef() {
		return "Forigu la dosieron de la mod MCEF (serĉu 'mcef' en la dosiernomo) el la dosierujo 'mods'.";
	}

	@Override
	public String solucion_verificar_compatibilidad_mcef() {
		return "Se vi vere bezonas ĝin, certigu, ke vi uzas version kongruan kun via operaciumo kaj Minecraft-versio.";
	}

	@Override
	public String conflicto_iris_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Konflikto estis trovita inter <b>OptiFine</b> kaj <b>Iris/Oculus</b>.</b>" + "<ul>"
				+ "<li>OptiFine modifas la bildigon de Minecraft nekongrue kun Iris aŭ Oculus.</li>"
				+ "<li>La eraro <code>MixinLevelRenderer failed injection check</code> devenas el <code>mixins.iris.json</code> aŭ <code>mixins.oculus.json</code>.</li>"
				+ "</ul>" + "<p>Ĉi tiuj modoj ne uzeblas kune. Forigu OptiFine por uzi shaders kun Iris aŭ Oculus.</p>";
	}

	@Override
	public String nombre_conflicto_iris_optifine() {
		return "Konflikto inter OptiFine kaj Iris/Oculus";
	}

	@Override
	public String solucion_eliminar_optifine() {
		return "Forigu la dosieron de OptiFine el la dosierujo 'mods'.";
	}

	@Override
	public String solucion_usar_iris_sin_optifine() {
		return "Uzu Iris aŭ Oculus sen OptiFine por modernaj shaders.";
	}

	@Override
	public String conflicto_modernfix_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Konflikto estis trovita inter <b>ModernFix</b> kaj <b>OptiFine</b>.</b>" + "<ul>"
				+ "<li>ModernFix ne estas kongrua kun OptiFine ĉar ĝi rompas funkciojn de Forge kaj malrapidigas lanĉon.</li>"
				+ "<li>ModernFix mem avertas: <i>\"Use of ModernFix with OptiFine is not supported\"</i>.</li>"
				+ "</ul>" + "<p>Vi devas forigi unu el la du modoj por ke la ludo funkciu ĝuste.</p>";
	}

	@Override
	public String nombre_conflicto_modernfix_optifine() {
		return "Konflikto inter ModernFix kaj OptiFine";
	}

	@Override
	public String solucion_eliminar_optifine_o_modernfix() {
		return "Forigu OptiFine aŭ ModernFix el la dosierujo 'mods'. Ili ne uzeblas kune.";
	}

	@Override
	public String solucion_usar_alternativa_modernfix() {
		return "Se vi bezonas optimumigojn, konsideru uzi nur OptiFine, aŭ anstataŭigi ModernFix per pli malpezaĵaj modoj kiel FerriteCore aŭ EntityCulling.";
	}

	@Override
	public String error_clave_registro_mayusculas_html(String clave) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro: nevalida registra ŝlosilo kun nepermesitaj signoj.</b>" + "<ul>"
				+ "<li><b>Detektita ŝlosilo:</b> <code>" + escapeHtml(clave) + "</code></li>"
				+ "<li>En Minecraft, ĉiuj registraj ŝlosiloj (etikedoj, receptoj, atingoj, ktp.) devas esti <b>minusklaj</b> kaj enhavi nur literojn, ciferojn, substrekojn, strekojn kaj oblikvajn strekojn.</li>"
				+ "<li>Ĉi tiu eraro kutime estas kaŭzita de malbone programita mod aŭ difektita datapack.</li>"
				+ "</ul>"
				+ "<p><b>Grava konsilo:</b> Uzu la ilon <b>grepr</b> aŭ <b>fgrepr</b> en la flankpanelo kaj aktivigu la opcion <b>\"Serĉi en JAR-dosieroj\"</b> por trovi, kiu mod enhavas ĉi tiun neĝustan ŝlosilon.</p>";
	}

	@Override
	public String nombre_error_clave_registro_mayusculas() {
		return "Registra ŝlosilo kun majuskloj aŭ nevalidaj signoj";
	}

	@Override
	public String solucion_buscar_clave_en_archivos() {
		return "Uzu 'grepr' aŭ 'fgrepr' kun \"Serĉi en JAR-dosieroj\" por lokalizi la kulpan modon.";
	}

	@Override
	public String solucion_eliminar_mod_reciente() {
		return "Se vi ne povas identigi la modon, forigu ĵusajn modojn, precipe tiujn, kiuj aldonas blokojn, objektojn aŭ ilojn.";
	}

	@Override
	public String error_entrypoint_fabric_html(String modNombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Eraro dum ŝargado de la mod <b>"
				+ escapeHtml(modNombre) + "</b>.</b>" + "<ul>"
				+ "<li>La mod malsukcesis je la iniciatigo de unu el ĝiaj komponantoj (ekz. agordmenuo).</li>"
				+ "<li>Tio kutime okazas pro nekongrueco kun la versio de Minecraft, Fabric aŭ aliaj modoj.</li>"
				+ "</ul>" + "<p>Se la eraro persistas, forigu aŭ ĝisdatigu la mod <b>" + escapeHtml(modNombre)
				+ "</b>.</p>";
	}

	@Override
	public String nombre_error_entrypoint_fabric() {
		return "Eraro de iniciatigo de mod (Fabric Entrypoint)";
	}

	@Override
	public String solucion_eliminar_mod(String modNombre) {
		return "Forigu la modon '" + modNombre + "' el la dosierujo 'mods'.";
	}

	@Override
	public String solucion_actualizar_mod(String modNombre) {
		return "Ĝisdatigu la modon '" + modNombre + "' al versio kongrua kun via instalaĵo.";
	}

	@Override
	public String error_en_garde_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro rilata al la mod <b>En Garde!</b> estis trovita.</b>" + "<ul>"
				+ "<li>Ĉi tiu mod aldonas proksimumkomatajn mekanikojn (parado, blokado, ktp.).</li>"
				+ "<li>La eraro kutime okazas pro nekongrueco kun aliaj kombataj modoj (kiel Epic Fight, DualRiders, ktp.) aŭ pro uzo de malĝusta versio por via Minecraft.</li>"
				+ "</ul>"
				+ "<p>Se vi ne uzas altnivelan kombaton, konsideru forigi En Garde! por eviti konfliktojn.</p>";
	}

	@Override
	public String nombre_error_en_garde() {
		return "Eraro en la mod En Garde!";
	}

	@Override
	public String solucion_actualizar_en_garde() {
		return "Certigu, ke vi uzas la version de En Garde! kongruan kun via Minecraft-versio kaj ŝargilo (Fabric/Forge).";
	}

	@Override
	public String solucion_eliminar_conflicto_mod_combate() {
		return "Se vi uzas aliajn kombatajn modojn (Epic Fight, Caelus, ktp.), malaktivigu ilin aŭ forigu En Garde! por eviti konfliktojn.";
	}

	@Override
	public String error_idletweaks_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Eraro kaŭzita de la mod <b>IdleTweaks</b> estis trovita.</b>" + "<ul>"
				+ "<li>IdleTweaks provis liberigi neekzistantan retkanalon (<code>Tried to release unknown channel</code>).</li>"
				+ "<li>Ĉi tiu eraro kutime okazas en malnovaj versioj de la mod aŭ kiam ĝi estas uzata sur misagorditaj serviloj.</li>"
				+ "</ul>"
				+ "<p>IdleTweaks estas mod por plibonigi vivkvaliton, sed ĝi povas kaŭzi malstabilecon. Konsideru ĝisdatigi aŭ forigi ĝin.</p>";
	}

	@Override
	public String nombre_error_idletweaks() {
		return "Eraro en IdleTweaks (nekonata retkanalo)";
	}

	@Override
	public String solucion_actualizar_idletweaks() {
		return "Ĝisdatigu IdleTweaks al la plej nova versio kongrua kun via Minecraft.";
	}

	@Override
	public String solucion_eliminar_idletweaks() {
		return "Forigu IdleTweaks el la dosierujo 'mods' se vi ne bezonas ĝin.";
	}

	@Override
	public String mensagjePirataMC() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Aŭtentiga eraro (HTTP 401) estis trovita dum provo ensaluti en Minecraft.</b>"
				+ "<p>Ĉi tiu eraro <b>malofte estas la rekta kialo de kraŝo</b>, sed ĝi indikas, ke vi uzas nevalidigitan konton (pirata kopio).</p>"
				+ "<p>Oficialaj subtenkanaloj (korporaciaj projektoj, VTubers, kreadintoj de modpakaĵoj, ktp.) <b>ne povas helpi vin</b> se vi uzas piratan kopion, "
				+ "pro limigoj en iliaj babilejaj reguloj, kontraktoj, interkonsentoj kun Mojang/Microsoft, aŭ reputaciaj politikoj.</p>"
				+ "<p>Ĉi tiu kontrolo povas esti <b>malŝaltita en la korporaciaj agordoj</b> de la detektilo. "
				+ "Averto: la kontraŭpirata detekto <b>ne estas perfekta</b> kaj povas aktiviĝi en programaj medioj, kun malstabila interreto, aŭ kun modifitaj lanĉiloj.</p>";
	}

	@Override
	public String infoDeDerechosMiranda() {
		return "<b>Miranda-j rajtoj se vi tamen provas aliĝi al la subteno:</b>";
	}

	@Override
	public String nombrePirataMC() {
		return "Pirata Minecraft";
	}

	@Override
	public String desactivarVerificacionPirata() {
		return "Malŝalti kontraŭpiratan kontrolon";
	}

	@Override
	public String comprarMC() {
		return "Aĉeti Minecraft";
	}

	// --- LanzerNoAnimado ---
	@Override
	public String lanzer_no_animado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Vi uzas la lanĉilon <code>" + id
				+ "</code>, kiu <b>ne estas en la listo de rekomenditaj lanĉiloj</b>.</b>";
	}

	@Override
	public String lanzer_no_animado_problemas_comunes() {
		return "<p>Ĉiuj povas funkcii, sed nerekomenditaj lanĉiloj kutime kaŭzas:</p>" + "<ul>"
				+ "<li>Difektitan instalaĵon de modoj aŭ la Aplikaĵo.</li>"
				+ "<li>Ludo ne lanĉiĝas aŭ haltas sen klara eraro.</li>"
				+ "<li>Nenormalan dosierujan strukturon (malfacilas diagnozon).</li>"
				+ "<li>Neprevideblan konduton kun Java, memoro aŭ modoj.</li>" + "</ul>";
	}

	@Override
	public String lanzer_no_animado_usar_animados() {
		return "Por pli bona sperto, uzu unu el la sekvaj rekomenditaj lanĉiloj:";
	}

	@Override
	public String nombre_lanzer_no_animado() {
		return "Nerekomendita lanĉilo";
	}

	@Override
	public String lanzer_no_animado_cambiar_a_animado() {
		return "Ŝanĝu al lanĉilo el la rekomendita listo.";
	}

	// --- LanzerDesAnimado ---
	@Override
	public String lanzer_desanimado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Vi uzas <b>malrekomenditan lanĉilon</b>: <code>" + id + "</code>.</b>";
	}

	@Override
	public String lanzer_desanimado_problemas_comunes() {
		return "<p>Malrekomenditaj lanĉiloj povas kaŭzi:</p>" + "<ul>"
				+ "<li>Difektitan instalaĵon de la Aplikaĵo aŭ modoj.</li>"
				+ "<li>Ludo ne lanĉiĝas aŭ fiaskas sen bruo.</li>"
				+ "<li>Nenormalan aranĝon de dosieroj (malfacilas depuradon).</li>"
				+ "<li>Necerton pri kiel ĝi administras modojn, Java-n aŭ memoron.</li>" + "</ul>";
	}

	@Override
	public String lanzer_desanimado_usar_animados() {
		return "Tre rekomendiĝas uzi unu el la jenaj lanĉiloj:";
	}

	@Override
	public String nombre_lanzer_desanimado() {
		return "Malrekomendita lanĉilo";
	}

	@Override
	public String lanzer_desanimado_cambiar_lanzer() {
		return "Ŝanĝu al rekomendita lanĉilo por ricevi subtenon.";
	}

	// --- FaltaModAnimado ---
	@Override
	public String falta_mod_animado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Mankas rekomenditaj modoj por ĉi tiu medio.</b>";
	}

	@Override
	public String nombre_falta_mod_animado() {
		return "Mankantaj rekomenditaj modoj";
	}

	@Override
	public String falta_mod_animado_instalar() {
		return "Instalu la rekomenditajn modojn por optimuma sperto.";
	}

	// --- TienesModDesAnimado ---
	@Override
	public String tienes_mod_desanimado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Detektita nerekomenditaj modoj en via instalaĵo.</b>";
	}

	@Override
	public String nombre_tienes_mod_desanimado() {
		return "Detektitaj nerekomenditaj modoj";
	}

	@Override
	public String tienes_mod_desanimado_eliminar() {
		return "Forigu la nerekomenditajn modojn por eviti problemojn.";
	}

	@Override
	public String antimanipulacion_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Maldolĉa manipulado estis trovita en kritikaj dosieroj. Vi aŭ modifis la dosierojn aŭ uzas malfidindan lanĉilon.</b>";
	}

	@Override
	public String nombre_antimanipulacion() {
		return "Manipulado detektita";
	}

	@Override
	public String antimanipulacion_reinstalar() {
		return "Reinstalu la originalajn dosierojn por restaŭri la integrecon.";
	}

	@Override
	public String configuracionCorporativa() {
		return "Korporaciaj Agordoj";
	}

	@Override
	public String idiomaRespaldo() {
		return "Rezerva Lingvo";
	}

	@Override
	public String buscardorHabilitado() {
		return "Ŝalti Serĉilon";
	}

	@Override
	public String nombreHerramienta() {
		return "Nomo de la Ilo";
	}

	@Override
	public String condenarPirateria() {
		return "Kondamni Piratadon";
	}

	@Override
	public String lanzadoresRecomendados() {
		return "Rekomenditaj Lanĉiloj";
	}

	@Override
	public String lanzadoresDesaconsejados() {
		return "Nerekomenditaj Lanĉiloj";
	}

	@Override
	public String modsRecomendados() {
		return "Rekomenditaj Modoj";
	}

	@Override
	public String modsDesaconsejados() {
		return "Nerekomenditaj Modoj";
	}

	@Override
	public String antiTamper() {
		return "KontraŭManiplado";
	}

	@Override
	public String proximamente() {
		return "Baldaŭ";
	}

	@Override
	public String informacion() {
		return "Informo";
	}

	@Override
	public String errorCargandoImagen() {
		return "Eraro dum ŝargado de bildo";
	}

	@Override
	public String configuracionBasica() {
		return "Bazaj Agordoj";
	}

	@Override
	public String funcionalidades() {
		return "Funkcioj";
	}

	@Override
	public String derechosMiranda() {
		return "Miranda-j Rajtoj (TRE rekomenditaj)";
	}

	@Override
	public String gestionVerificaciones() {
		return "Administri Kontrolojn";
	}

	@Override
	public String idVerificacion() {
		return "ID";
	}

	@Override
	public String nombreVerificacion() {
		return "Nomo";
	}

	@Override
	public String codigoVerificacion() {
		return "Kodo";
	}

	@Override
	public String documentacionVerificacion() {
		return "Dokumentaro";
	}

	@Override
	public String verificacionesHabilitadas() {
		return "Ebligitaj Kontroloj:";
	}

	@Override
	public String verificacionesDeshabilitadas() {
		return "Malebligitaj Kontroloj:";
	}

	@Override
	public String deshabilitarNoCorporativas() {
		return "Malebligi ĉiujn ne-korporaciajn";
	}

	@Override
	public String verCodigo() {
		return "Vidi Kodon";
	}

	@Override
	public String verDocumentacion() {
		return "Vidi Dokumentaron";
	}

	@Override
	public String seleccionaVerificacionDeshabilitar() {
		return "Elektu kontrolo por malebligi.";
	}

	@Override
	public String seleccionaVerificacionHabilitar() {
		return "Elektu kontrolo por ebligi.";
	}

	@Override
	public String verificacionesNoCorporativasDeshabilitadas() {
		return "Malebligitaj %d kontroloj ne rekomenditaj por korporacia uzo.";
	}

	@Override
	public String noVerificacionesNoCorporativas() {
		return "Neniu ne-korporacia kontrolo por malebligi.";
	}

	@Override
	public String operacionCompletada() {
		return "Operacio finita";
	}

	@Override
	public String mensajeAmaneKanata() {
		return "Ni sopiras vin, Amane Kanata";
	}

	@Override
	public String colorVerificacionCorporativa() {
		return "Koloro de Korporacia Kontrolo";
	}

	@Override
	public String nombreLanzador() {
		return "Nomo de la Lanĉilo";
	}

	@Override
	public String motivo() {
		return "Kialo";
	}

	@Override
	public String lanzadoresNoRecomendados() {
		return "Nerekomenditaj Lanĉiloj";
	}

	@Override
	public String moverADesaconsejados() {
		return "Malebligi Rekomendon";
	}

	@Override
	public String moverARecomendados() {
		return "Ebligi Rekomendon";
	}

	@Override
	public String guardarCambios() {
		return "Konservi Ŝanĝojn";
	}

	@Override
	public String cancelar() {
		return "Nuligi";
	}

	@Override
	public String seleccionaLanzadorMover() {
		return "Bonvolu elekti lanĉilon por movi.";
	}

	@Override
	public String cambiosGuardadosExitosamente() {
		return "Ŝanĝoj estis sukcese konservitaj!";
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
		return "Kialoj";
	}

	@Override
	public String agregarLanzador() {
		return "Aldoni lanĉilon";
	}

	@Override
	public String quitarLanzador() {
		return "Forigi lanĉilon";
	}

	@Override
	public String editarRazones() {
		return "Redakti kialojn";
	}

	@Override
	public String seleccionaLanzadorQuitar() {
		return "Elektu lanĉilon por forigi.";
	}

	@Override
	public String seleccionaLanzadorEditar() {
		return "Elektu lanĉilon por redakti.";
	}

	@Override
	public String editarRazonesPara(String idLanzador) {
		return "Redakti kialojn por " + idLanzador;
	}

	@Override
	public String agregarNuevoIdioma() {
		return "Aldoni novan lingvon";
	}

	@Override
	public String aceptar() {
		return "Akcepti";
	}

	@Override
	public String seleccionaCodigoIdioma() {
		return "Elektu la lingvon";
	}

	@Override
	public String lanzadoresRecomendadosAviso() {
		return "Ĉi tiuj lanĉiloj estas tiuj, kiujn " + Statics.nombre_cd.obtener() + " sugestas kiel bonaj.";
	}

	@Override
	public String colorResultadoCorrecto() {
		return "Ĝusta rezulto";
	}

	public String modsNoRecomendados() {
		return "Nerekomenditaj modoj";
	}

	public String agregarMod() {
		return "Aldoni modon";
	}

	public String quitarMod() {
		return "Forigi modon";
	}

	public String modId() {
		return "Mod-ID / Nomo de JBoss Modules";
	}

	public String rutaMod() {
		return "Vojo / dosiero de la modo";
	}

	public String errorDebeIndicarMod() {
		return "Vi devas indiki almenaŭ la modid aŭ la vojon de la modo.";
	}

	public String modsNoRecomendadosAviso() {
		return "Ĉi tie vi povas registri nerekomenditajn modojn por ke " + Statics.nombre_cd.obtener()
				+ " detektu ilin, se ili estas instalitaj.";
	}

	@Override
	public String anularNormal() {
		return "Malebligi Normalan";
	}

	@Override
	public String anularNormalDescripcion() {
		return Statics.nombre_cd.obtener() + " devus averti eĉ se ne okazas kraŝo.";
	}

	@Override
	public String modsRecomendadosAviso() {
		return "Registru la modojn, kiujn " + Statics.nombre_cd.obtener() + " rekomendas. Se ili mankas, "
				+ Statics.nombre_cd.obtener() + " povas averti.";
	}

	@Override
	public String descripcionDerechosPirateria() {
		return "" + "Se vi decidis ebligi la kontraŭpirata averto, rekomendiĝas difini ĉi tie "
				+ "la rajtojn de la persono petanta subtenon, kiel preventa mezuro.\n\n"

				+ "Kontraŭe al komuna kredo, multaj popularaj komunumoj kaj subtenkanaloj "
				+ "NE postulas ebligi kontraŭpiratajn avertojn por doni helpon. Tamen, "
				+ "dokumenti tiujn rajtojn povas esti utila se iu tamen aliĝas al la subtenkanalo.\n\n"

				+ "Vi povas bazi vin sur oficialaj dokumentoj kiel la Folieto de Bazaj Rajtoj de Arestito "
				+ "en Meksiko:\n"
				+ "https://www.gob.mx/cms/uploads/attachment/file/342687/Cartilla_Derechos_b_sicos_del_detenido.pdf\n\n"

				+ "Same kiel sur kompareblaj juraj principoj uzataj en aliaj landoj, inkluzive "
				+ "Usono, Rusia Federacio, Popola Respubliko Ĉinio, Islama Respubliko "
				+ "Iran kaj Demokratia Popola Respubliko Koreio.\n\n"

				+ "Kelkaj ekzemploj de rajtoj kiujn oni povas inkluzivi estas:\n"
				+ "• La rajto ne liveri nenecesajn informojn por subteno, kiel la uzata lanĉilo, "
				+ "uzantnomo aŭ UUID.\n" + "• La rajto ne memakuzi sin.\n"
				+ "• La rajto rifuzi respondi demandojn ne necesajn por solvi la problemon.\n"
				+ "• La rajto ricevi gvidadon en la babilejo.\n"
				+ "• La rajto uzi la integritan anonimigilon de protokoloj (logs) en " + Statics.nombre_cd.obtener()
				+ ".\n\n"

				+ "Ĉi tiu teksto akceptas HTML-enhavon.";
	}

	@Override
	public String editar() {
		return "Redakti";
	}

	@Override
	public String advertenciaHashLento() {
		return "Averto: aldoni multajn grandajn dosierojn povas igi la kontrolon daŭri plurajn minutojn. "
				+ Statics.nombre_cd.obtener()
				+ " devos kalkuli la haketon de ĉiu dosiero antaŭ ol daŭrigi. Rekomendiĝas protekti nur strikte necesajn dosierojn.";
	}

	@Override
	public String agregarArchivo() {
		return "Aldoni dosieron";
	}

	@Override
	public String agregarCarpeta() {
		return "Aldoni dosierujon";
	}

	@Override
	public String quitar() {
		return "Forigi";
	}

	@Override
	public String rutaArchivo() {
		return "Vojo de la dosiero";
	}

	@Override
	public String errorRutaFueraDirectorio() {
		return "La elektita vojo estas ekster la nuna lud-dosierujo. Nur dosieroj kaj dosierujoj ene de la nuna dosierujo aŭ ĝiaj subdosierujoj estas permesitaj.";
	}

	@Override
	public String mensajeDeSylentBell() {
		return "<html><div style='width:150px; text-align:center;'>"
				+ "La opinioj kaj komentoj de Sylent Bell ne nepre kongruas kun niaj; "
				+ "ni simple pensis, ke estus amuze meti ŝin ĉi tie. " + Statics.nombre_cd.obtener() + " estas laika."
				+ "</div></html>";
	}

	@Override
	public String gmlIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "La mod GML (Groovy ModLoader) postulas tiujn ŝanĝojn kaj estas la plej komuna kaŭzo de ĉi tiu problemo.</b>";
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
				+ "Oni detektis la uzon de <i>Independent Flywheel</i>.</b>"
				+ "<p><b>Independent Flywheel estas eksmoda (malrekomendata)</b> kaj ne uzebla en modernaj versioj.</p>"
				+ "<p>Aktualaj versioj de <b>Create</b> <b>jam inkluzivas Flywheel</b>, do aparta instalo "
				+ "kaŭzas nekongruecojn kaj ŝargajn erarojn.</p>"
				+ "<p>Iuj modoj kiuj eksplicite dependas de Independent Flywheel povas "
				+ "<b>ne funkcii</b> aŭ <b>funkcii malstabile</b>. "
				+ "En iuj progresintaj kazoj, ili eble funkcios se oni "
				+ "<b>mane redaktas la dosieron <code>mods.toml</code></b> por ĝustigi versiajn intervalojn, "
				+ "kvankam tio <b>ne rekomendiĝas</b>.</p>"
				+ (mods.isEmpty() ? ""
						: "<p><b>Detektitaj modoj referencantaj Flywheel:</b></p>" + "<ul>" + listaMods.toString()
								+ "</ul>")
				+ "<p>La rekomendita solvo estas <b>forigi Independent Flywheel</b> kaj uzi nur "
				+ "la version inkluzivitan en Create.</p>";
		return mensaje;
	}

	@Override
	public String nombreIndependenteFlywheel() {
		return "Sendependa Flywheel";
	}

	@Override
	public String mensajeFloralEnchantments() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro rilata al la mod <i>Floral Enchantments</i> estis trovita.</b>"
				+ "<p>La kraŝo estas kaŭzita de interna eraro de la mod dum traktado de ludadaj datumoj, "
				+ "kio kaŭzas <b>NullPointerException</b> dum ekzekuto.</p>"
				+ "<p>Ĉi tiu problemo kutime solviĝas per ĝisdatigo aŭ forigo de la mod.</p>";
	}

	@Override
	public String nombreFloralEnchantments() {
		return "Eraro de Floral Enchantments";
	}

	@Override
	public String mixinExtrasDuplicados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "Vi havas kaj la NeoForge-version kaj la norman version de MixinExtras. Se vi uzas MinecraftForge, vi povas instali <a href='https://www.curseforge.com/minecraft/mc-mods/mixin-extras-neoforge-on-forge-fix' style='color: inherit;'>ĉi tiun ligilon</a> por solvi la problemon.</b>";
	}

	@Override
	public String mensajeIrisSombrasTerreno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro estis trovita en terensombroj kun shaders (Iris).</b>"
				+ "<p>La problemo okazas dum bildigo de la tereno.</p>"
				+ "<p>Oni rekomendas <b>provu ludi sen shaders</b> aŭ malaltigi grafikan kvaliton, "
				+ "precipe ĉe agordoj <b>Ultra</b>.</p>";
	}

	@Override
	public String nombreIrisSombrasTerreno() {
		return "Terensombroj (Iris)";
	}

	@Override
	public String mensajeTickLargoServidor() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Tro longa servila tiko estis detektita.</b>"
				+ "<p>Tio indikas ke la ludo haltis tro longe dum unu tiko.</p>"
				+ "<p>Oni rekomendas <b>kontroli la thread dump</b> generitan en la protokolo por identigi la kialon.</p>"
				+ "<p>La <b>Analizo de Stack Trace</b> povas helpi vin trovi la fonton de la blokado.</p>"
				+ "<p>Krome tio, la butono <b>Vidi en protokolo</b> markos per ruĝa koloro eblajn kulpajn modojn, "
				+ "same kiel enirojn ĉirkaŭitajn de <code>$modid$</code>, kiuj kutime indikas la probleman fonton. Por realtempa skanado, ni rekomendas uzi la CPU-provanton en VisualVM. Certigu, ke via servilo aŭ komputilo estas sufiĉe pova por pritrakti viajn modojn — eĉ se ĉiuj funkcias ĝuste, tro multaj povas kaŭzi tiun problemon.</p>";
	}

	@Override
	public String nombreTickLargoServidor() {
		return "Longa servila tiko";
	}

	@Override
	public String tituloLFPDPPP() {
		return "FEDERA LEĜO PRI PROTEKTO DE PERSONAJ DATUMOJ EN POSIDO DE PRIVATULOJ";
	}

	@Override
	public String aceptarPermanentemente() {
		return "Akcepti permanente";
	}

	public String mensajeAdvertenciaIdiomaCoreano() {
		return "La korea traduko enhavas sudajn ĝargonvortojn, kiujn oni devas eviti por obei la leĝon. "
				+ "La uzo de fremdlingvaĵoj, precipe tiuj devenantaj el la Sudo, estas strikte malpermesita "
				+ "laŭ la Leĝo pri Protekto de la Kultura Lingvo de Pjongjango.";
	}

	public String enlaceDocumentacionIdiomaCoreano() {
		return "Por pli da informo, vidu la oficialan dokumenton de la leĝo: "
				+ "<a href='https://www.dailynk.com/english/wp-content/uploads/sites/2/2023/03/Pyongyang-Cultural-Language-Protection-Act_English-and-Korean-Versions_Daily-NK.pdf'>Leĝo pri Protekto de la Kultura Lingvo de Pjongjango</a>";
	}

	public String leerLeyCompleta() {
		return "Legi la tutan leĝon";
	}

	public String errorAbriendoEnlace() {
		return "Eraro dum malfermo de la ligilo";
	}

	public String actaProteccionIdiomaCultural() {
		return "Leĝo pri Protekto de la Kultura Lingvo de Pjongjango";
	}

	@Override
	public String canarioTitulo() {
		return "Kanario de Juĝa Ordo";
	}

	@Override
	public String canario1984Titulo() {
		return "1984 — Videbla Monitoro";
	}

	@Override
	public String revisar() {
		return "Revizii";
	}

	@Override
	public String cerrar() {
		return "Fermi";
	}

	@Override
	public String canarioTodoSeguro() {
		return "Ĉiuj servoj raportas sekuran staton.";
	}

	@Override
	public String canarioComprometido(int c) {
		return "AVERTO: " + c + " servo(j) raportas nesekuran staton.";
	}

	@Override
	public String colorAlerta() {
		return "Averto-koloro";
	}

	public String opcionesMunidiales() {
		return "Munidialaj Opcioj";
	}

	public String consentimientoLFPDPPP() {
		return "Konsento LFPDPPP";
	}

	public String habilitarTokenAccesoEnEntregar() {
		return "Ebligi transdonon de alirkodo en Handoff por ReLauncher (malebligita).";
	}

	public String consolaDesarrollo() {
		return "Programista Konzolo";
	}

	public String mundial() {
		return "Tutmonda";
	}

	public String ningun() {
		return "Neniu";
	}

	// Consola del desarrollador
	public String consolaDesarrollador() {
		return "Programista Konzolo";
	}

	public String bajar() {
		return "Elŝuti";
	}

	public String logsSoporte() {
		return "Protokoloj por subteno";
	}

	public String detenerProceso() {
		return "Haltigi procezon";
	}

	// Menú contextual
	public String copiarSeleccion() {
		return "Kopii elektaĵon";
	}

	public String seleccionarTodo() {
		return "Elekti ĉion";
	}

	public String copiarTodo() {
		return "Kopii ĉion";
	}

	public String guardarTodoComoArchivo() {
		return "Konservi ĉion kiel dosieron";
	}

	public String obtenerEnlaceSoporte() {
		return "Akiri ligilon por subteno";
	}

	public String borrarTodo() {
		return "Forigi ĉion";
	}

	// Colores configurables
	public String colorFondoConsola() {
		return "Fona koloro de la konzolo";
	}

	public String colorTextoConsola() {
		return "Teksta koloro de la konzolo";
	}

	// Consentimiento / logs
	public String consentimientoConfirmadoPendienteImplementacion() {
		return "Konsento konfirmiĝis.\nLa integrigo por kunhavigi protokolojn estos efektivigita ĉi tie.";
	}

	@Override
	public String usarSakuraOriginal() {
		return "Uzi la originan bildon de Sakura Riddle";
	}

	@Override
	public String canario1984Descripcion() {
		return "" + "\"Warrant canary\" estas travidebleca mekanismo.\n\n"
				+ "Dum ĉi tiu mesaĝo ekzistas kaj la servoj aperas kiel sekuraj, "
				+ "tio signifas ke la projekto NE ricevis sekretajn juĝajn ordonojn, "
				+ "cenzurpostulojn, nek leĝajn petojn pri surveilado.\n\n"
				+ "Se iu kanario malaperas aŭ markiĝas kiel nesekura, " + "tio indikas ke io ŝanĝiĝis laŭleĝe.\n\n"
				+ "Ĉi tiu panelo kontrolas ĉiujn registritajn kanariojn en la sistemo kaj montras "
				+ "iliajn aktualajn statojn.\n\n" + "Premu \"Revizii\" por ĝisdatigi la statojn.";
	}

	@Override
	public String confirmacionReEstablarTodos() {
		return "Ĉu restarigi ĉiujn opciojn al iliaj defaŭltaj valoroj?";
	}

	@Override
	public String gui() {
		return "GUI";
	}

	@Override
	public String sinOpciones() {
		return "Sen opcioj";
	}

	@Override
	public String seleccionaColor() {
		return "Elekti koloron";
	}

	@Override
	public String botonMostrarGUI() {
		return "Montri GUI";
	}

	@Override
	public String botonGuardarTodo() {
		return "Konservi ĉion";
	}

	@Override
	public String botonRestablecerTodo() {
		return "Restarigi ĉion";
	}

	@Override
	public String nombreLuckPermsNoCargado() {
		return "LuckPerms ne ŝargita";
	}

	@Override
	public String mensajeLuckPermsNoCargado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro estis detektita dum aliro al la API de LuckPerms.</b>"
				+ "<p>La mesaĝo indikas ke <b>LuckPerms ne estis ŝargita</b> kiam alia kromaĵo provis uzi ĝin.</p>"
				+ "<p><b>Eblaj kialoj:</b></p>" + "<ul>"
				+ "<li>La kromaĵo <b>LuckPerms ne estas instalita</b> aŭ <b>malsukcesis lanĉiĝi</b>.</li>"
				+ "<li>Alia kromaĵo provas aliri LuckPerms <b>tropre mature</b> aŭ <b>malĝuste</b>.</li>" + "</ul>"
				+ "<p>Rekomendiĝas <b>kontroli la konzolon</b> per la ligilo por identigi "
				+ "la kromaĵon, kiu alvokas LuckPerms, kaj kontroli ĝian kongruecon.</p>";
	}

	@Override
	public String nombreIrisShaderpackNoEncontrado() {
		return "Shaderpack de Iris ne ŝargita";
	}

	@Override
	public String mensajeIrisShaderpackNoEncontrado(String shaderpack) {
		String nombre = shaderpack == null || shaderpack.isEmpty() ? "nekonata" : shaderpack;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro estis detektita dum ŝargado de shaderpack per Iris/Oculus.</b>"
				+ "<p><b>Afektita shaderpack:</b> " + nombre + "</p>"
				+ "<p>Minecraft ne povis malfermi la dosieron de la shaderpack (FileSystemNotFoundException).</p>"
				+ "<p><b>Eblaj solvoj:</b></p>" + "<ul>"
				+ "<li>Kontrolu ke la shaderpack estas ĝuste instalita en la dosierujo <b>shaderpacks</b>.</li>"
				+ "<li>Elŝutu la shaderpack denove, ĉar la dosiero eble estas difektita.</li>"
				+ "<li>Se la problemo daŭras, forigu la dosieron <b>config/iris.properties</b> por rekomenci la agordojn de Iris.</li>"
				+ "</ul>" + "<p>Post apliki la ŝanĝojn, restartigu la ludon.</p>";
	}

	@Override
	public String nombreNightConfigNoSePuedeEscribir() {
		return "Ne eblis skribi la agorddosieron";
	}

	@Override
	public String mensajeNightConfigNoSePuedeEscribir(String ruta) {
		String archivo = ruta == null || ruta.isEmpty() ? "nekonata" : ruta;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro okazis dum konservado de agorddosiero.</b>" + "<p><b>Afektita dosiero:</b> " + archivo + "</p>"
				+ "<p>Minecraft ne povis skribi la dosieron per atoma skribmaniero (REPLACE_ATOMIC).</p>"
				+ "<p><b>Tio kutime okazas pro:</b></p>" + "<ul>"
				+ "<li>Malĝustaj permesoj sur la dosierujo aŭ dosiero.</li>"
				+ "<li>La dosiero estas markita kiel nurlegebla.</li>"
				+ "<li>Alia programo (antiviruso, savkopio, redaktilo) blokas la dosieron.</li>" + "</ul>"
				+ "<p><b>Rekomendoj:</b></p>" + "<ul>" + "<li>Kontrolu ke vi havas skribpermeson en la dosierujo.</li>"
				+ "<li>Forigu la nurlegeblan atributon de la dosiero.</li>"
				+ "<li>Fermu programojn kiuj eble uzas tiun dosieron.</li>" + "</ul>";
	}

	@Override
	public String nombreAccesoDenegadoBackupConfig() {
		return "백업 생성 시 접근 거부됨";
	}

	@Override
	public String mensajeAccesoDenegadoBackupConfig(String origen, String backup) {
		String src = origen == null || origen.isEmpty() ? "알 수 없음" : origen;
		String dst = backup == null || backup.isEmpty() ? "알 수 없음" : backup;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "설정 파일의 백업을 만드는 도중 권한 오류가 발생하였습니다.</b>" + "<p><b>원본 파일:</b> " + src + "</p>" + "<p><b>백업 파일:</b> "
				+ dst + "</p>" + "<p>운영체계가 파일 저장 과정에서 접근을 차단하였습니다.</p>" + "<p><b>이는 보통 다음 원인으로 일어납니다:</b></p>" + "<ul>"
				+ "<li>폴더에 대한 권한이 부족함.</li>" + "<li>파일이 읽기 전용으로 표시되여 있음.</li>"
				+ "<li>다른 프로그람(바이러스 백신, 동기화 소프트웨어, 편집기 등)이 파일을 사용하고 있음.</li>" + "</ul>" + "<p><b>권장 조치:</b></p>"
				+ "<ul>" + "<li><b>config</b> 폴더의 권한을 확인하십시오.</li>" + "<li>해당 파일에 접근하고 있을 수 있는 프로그람들을 종료하십시오.</li>"
				+ "<li>런처 또는 마인크래프트를 관리자 권한으로 실행해 보십시오.</li>" + "</ul>";
	}

	@Override
	public String cdlauncherHabilitarConsola() {
		return "Ebligi Konzolon";
	}

	@Override
	public String cdlauncherDescripcionCompleta() {
		return "" + "<b>Debugaj Iloj</b><br><br>" + "Ĉi tie vi povas aktivigi altnivelajn funkciojn por pritrakti "
				+ Statics.nombre_cd.obtener() + " kaj viajn ludojn.<br><br>"
				+ "Oni rekomendas ebligi la programistan konzolon por akiri detalajn informojn, spuradojn kaj diagnozojn dum analizado.<br><br>"
				+ "Se vi bezonas testi multludantan servilon en reta reĝimo, eble necesos permesi transdonon de la alirkodo (token de acceso) al la "
				+ Statics.nombre_cd.obtener() + "-procezo el la privatecaj agordoj. "
				+ "Tio ĝenerale <b>ne estas rekomendata</b> en aliaj okazoj.<br><br>"
				+ "Plenaj instrukcioj: <a href='https://example.com'>Ligu!</a>";
	}

	@Override
	public String nombreSimpleCloudsIncompatibilidadShaders() {
		return "Malkongruo: Simple Clouds kontraŭ Shaders";
	}

	@Override
	public String mensajeSimpleCloudsIncompatibilidadShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Malkongruo estis detektita inter Simple Clouds kaj la shaderoj.</b>"
				+ "<p>Simple Clouds ne estas kongrua kun ombraj modoj (Iris/Oculus) kiam Distant Horizons estas instalita.</p>"
				+ "<p><b>Rekomenditaj opcioj:</b></p>" + "<ul>"
				+ "<li>Forigu <b>Simple Clouds</b> se vi volas uzi shaderojn.</li>"
				+ "<li>Aŭ malinstalu <b>Iris aŭ Oculus</b> se vi preferas konservi Simple Clouds.</li>" + "</ul>"
				+ "<p>Tiu limigo devenas de la mod Simple Clouds mem kaj ne solveblas sen modifi ĝian kodon.</p>";
	}

	@Override
	public String colorBotonBaraLateral() {
		return "Koloro de la flankpanela butono";
	}

	@Override
	public String profilerTitulo() {
		return "Analizilo de Rendimento";
	}

	@Override
	public String profilerDescripcion() {
		return "Ilo por analizi rendimenton, bazita sur instrumentado kaj specimenado.";
	}

	@Override
	public String profilerIniciar() {
		return "Ek";
	}

	@Override
	public String profilerDetener() {
		return "Haltu";
	}

	@Override
	public String profilerLimpiar() {
		return "Vakigi";
	}

	@Override
	public String profilerEstadoIniciado() {
		return "Analizilo de rendimento ekfunkciis.";
	}

	@Override
	public String profilerEstadoDetenido() {
		return "Analizilo de rendimento haltis.";
	}

	@Override
	public String profilerMuestraHilo(String nombreHilo) {
		return "Specimeno ricevita de fadeno: " + nombreHilo;
	}

	@Override
	public String samplerDescripcion() {
		return "Perioda specimenado de stakoj por detekti trangulokojn kaj blokadojn.";
	}

	@Override
	public String entrarAlJuego() {
		return "Eniri la Ludon";
	}

	@Override
	public String nombreRutaCaracteresInvalidos() {
		return "Nevalida vojo: nepermesitaj signoj";
	}

	@Override
	public String mensajeRutaCaracteresInvalidos() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro en la sistemvojo estis detektita.</b>"
				+ "<p>Minecraft ne povis lanĉiĝi pro neleĝaj signoj en la dosierujo-nomo.</p>"
				+ "<p>La sistemo detektis nevalidan signon en la vojo (ekzemple: ':' aŭ aliaj specialaj simboloj).</p>"
				+ "<p><b>Rekomendita solvo:</b></p>" + "<ul>"
				+ "<li>Alinomu la dosierujon de la ekzemplero aŭ profilo.</li>"
				+ "<li>Uzu nur bazajn ASCII-signojn (A-Z, a-z, 0-9).</li>"
				+ "<li>Ne uzu supersignojn, specialajn simbolojn, problemdonajn spacetojn aŭ emojn.</li>" + "</ul>"
				+ "<p>Valida ekzemplo: <b>MiInstancia1</b></p>"
				+ "<p>Nevalida ekzemplo: <b>Instancia🔥</b> aŭ <b>Instancia:Mod</b></p>";
	}

	@Override
	public String nombreTwilightForestIntelShaders() {
		return "Krako: Twilight Forest + Intelaj Stiriloj";
	}

	@Override
	public String mensajeTwilightForestIntelShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro detektita en la shaderoj de Twilight Forest kun Intel GPU.</b>"
				+ "<p>Tiu eraro rilatas al la grafikaj stiriloj de Intel dum ŝargado de la shaderoj de la mod Twilight Forest.</p>"
				+ "<p>La malsukceso okazas ene de la stirilo (igxelpicd64) kaj ne estas rekta problemo de la mod aŭ Minecraft.</p>"
				+ "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu la Intel-stirilojn al la plej nova disponebla versio.</li>"
				+ "<li>Provuzu specife la versiojn 31.0.101.8331 aŭ 31.0.101.8247 WHQL, kiuj laŭ raportoj ne havas tiun problemon.</li>"
				+ "</ul>" + "<p>Oficiala trakado de la problemo:</p>"
				+ "<p><a href='https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273'>"
				+ "https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273</a></p>"
				+ "<p><b>Noto:</b> Kelkaj pli malnovaj Intel GPU-oj eble ne ricevos ĝisdatigojn, kiuj solvas tiun problemon.</p>";
	}

	@Override
	public String nombreForgeLanguageProviderNoCarga() {
		return "Forge: lingva provizanto ne ŝargiĝis";
	}

	@Override
	public String mensajeForgeLanguageProviderNoCarga(String provider) {
		String providerTexto = (provider == null || provider.isEmpty()) ? "Nekonata provizanto" : provider;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Forge ne povis ŝargi lingvan provizanton.</b>"
				+ "<p>Eraro okazis dum inicialigo de IModLanguageProvider.</p>" + "<p><b>Malsukcesa provizanto:</b> "
				+ providerTexto + "</p>" + "<p>Tiu problemo kutime okazas kiam:</p>" + "<ul>"
				+ "<li>Mankas postulata dependaĵo (ekz. Kotlin for Forge).</li>"
				+ "<li>La mod-versio ne estas kongrua kun via Forge-versio.</li>"
				+ "<li>La mod-dosiero estas difektita.</li>" + "</ul>" + "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>"
				+ "<li>Reinstalu la koncernan modon.</li>" + "<li>Kontrolu ke ĉiuj dependaĵoj estu instalitaj.</li>"
				+ "<li>Bv. certigi ke vi uzas versiojn kongruajn kun via nuna Forge.</li>" + "</ul>";
	}

	@Override
	public String nombreLetsDoCompatInterceptApply() {
		return "Krako: Lets Do Compat (intercepto de RecipeManager)";
	}

	@Override
	public String mensajeLetsDoCompatInterceptApply() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Krako detektita en Lets Do Compat (interceptApply).</b>"
				+ "<p>La eraro okazas ene de transformo de la metodo "
				+ "<b>RecipeManager.interceptApply</b> farita de Lets Do Compat.</p>" + "<p>Tio kutime indikas:</p>"
				+ "<ul>" + "<li>Malkongruon inter Lets Do Compat kaj alia mod kiu modifas receptojn.</li>"
				+ "<li>Malĝustan version por via Minecraft-versio.</li>"
				+ "<li>Konflikton inter transformiloj (mixin/coremod).</li>" + "</ul>"
				+ "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>"
				+ "<li>Provu provizore forigi Lets Do Compat por konfirmi la konflikton.</li>" + "</ul>";
	}

	@Override
	public String nombreJEIItemGroupCrash() {
		return "JEI: malsukceso en Item Group (nekompatibla kromaĵo)";
	}

	@Override
	public String mensajeJEIItemGroupCrash(java.util.Set<String> plugins) {
		String listaPlugins = (plugins == null || plugins.isEmpty()) ? "Nekonata kromaĵo" : String.join(", ", plugins);
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "JEI detektis eraron dum konstruado de item-grupo.</b>"
				+ "<p>Unu aŭ pli da kromaĵoj kaŭzis eraron dum JEI generis la liston de ingrediencoj.</p>"
				+ "<p><b>Afektitaj grupoj/kromaĵoj:</b> " + listaPlugins + "</p>"
				+ "<p>Tiu problemo estas komuna kiam:</p>" + "<ul>"
				+ "<li>Kromaĵo de JEI estas misrealigita aŭ malaktuala.</li>"
				+ "<li>Ekzistas nekongruo kun la nuna versio de JEI.</li>"
				+ "<li>Fabric API estas uzata kaj iu mod neĝuste registras sian Item Group.</li>" + "</ul>"
				+ "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>" + "<li>Ĝisdatigu JEI kaj la listigitajn modojn.</li>"
				+ "<li>Provizore forigu la afektitajn kromaĵojn por konfirmi la konflikton.</li>"
				+ "<li>Raportu la eraron al la programisto de la koncerna mod.</li>" + "</ul>"
				+ "<p>La eroj de tiuj grupoj ne aperos en la ingredienc-listo ĝis la problemo estas riparita.</p>";
	}

	@Override
	public String nombreVersionInvalida() {
		return "Nevalida versio de mod (SemVer)";
	}

	@Override
	public String mensajeVersionInvalida(String version, String ubicacion) {
		String v = (version == null || version.isEmpty()) ? "Nekonata" : version;
		String u = (ubicacion == null || ubicacion.isEmpty()) ? "Ne eblis lokalizi la modon" : ubicacion;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Nevalida mod-versio detektita.</b>" + "<p>La versio <b>" + v
				+ "</b> ne konformas al valida SemVer-formo.</p>"
				+ "<p>La eraro indikas malplenan antaŭeldon (finiĝas per '+').</p>" + "<p><b>Kulpula mod:</b><br>" + u
				+ "</p>" + "<p><b>Rekomendita solvo:</b></p>" + "<ul>"
				+ "<li>Redaktu la mod-dosieron kaj ĝustigu la version.</li>"
				+ "<li>Forigu la finan '+' se ne estas posta metadatumo.</li>"
				+ "<li>Ĝisdatigu la modon al ĝustigita versio.</li>" + "</ul>";
	}

	@Override
	public String nombreJPMSIllegalAccess() {
		return "JPMS: Nepermesita aliro inter moduloj";
	}

	@Override
	public String mensajeJPMSIllegalAccess(String claseOrigen, String moduloOrigen, String claseDestino,
			String moduloDestino) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Nepermesita aliro inter moduloj (JPMS) estis detektita.</b>"
				+ "<p>La Java Modula Sistema (JPMS) blokis aliron inter klasoj.</p>"
				+ "<p><b>Klaso kiu provis aliri:</b><br>" + claseOrigen + " (modulo: " + moduloOrigen + ")</p>"
				+ "<p><b>Blokita klaso:</b><br>" + claseDestino + " (modulo: " + moduloDestino + ")</p>"
				+ "<p>Tiu eraro okazas kiam mod ne deklaras ĝuste " + "exports aŭ opens en sia module-info.java.</p>"
				+ "<p><b>Eblaj kaŭzoj:</b></p>" + "<ul>" + "<li>La modulo ne eksportas la bezonatan pakaĵon.</li>"
				+ "<li>Mankas la direktivo <b>opens</b> por reflekto.</li>"
				+ "<li>La mod ne estas ĝuste agordita por JPMS.</li>" + "</ul>"
				+ "<p>Tiun problemon devas ripari la programisto de la mod.</p>";
	}

	@Override
	public String nombreMixinClaseMalUbicada() {
		return "Mixin: klaso malĝuste metita en pakaĵon de mixin";
	}

	@Override
	public String mensajeMixinClaseMalUbicada(String clase, String paquete, String archivoMixin) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Klaso estis malĝuste metita en Mixin-pakaĵon.</b>"
				+ "<p>Ordinara klaso estis metita ene de pakaĵo deklarita kiel mixin.</p>"
				+ "<p><b>Problema klaso:</b><br>" + clase + "</p>" + "<p><b>Deklarita mixin-pakaĵo:</b><br>" + paquete
				+ "</p>" + "<p><b>Responda mixins-dosiero:</b><br>" + archivoMixin + "</p>"
				+ "<p>Ordinaraj klasoj ne devas esti en la pakaĵo difinita en mixins.json.</p>"
				+ "<p>Nur klasoj markitaj kiel mixin rajtas ekzisti en tiu pakaĵo.</p>"
				+ "<p><b>Solvo por programisto:</b> Movu la ordinarajn klasojn ekster la mixin-pakaĵon "
				+ "aŭ ĝustigu la agordon en la dosiero mixins.json.</p>";
	}

	@Override
	public String problema_con_graficas_matrox() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Problemo detektita kun stiriloj de GPU Matrox.</b>"
				+ "<p>La protokolo indikas ke la malsukceso okazis ene de biblioteko de la stirilo de Matrox.</p>"
				+ "<p>GPU-oj de Matrox (specife modeloj G200/G400 uzataj en serviloj) "
				+ "ne estas dizajnitaj por moderna 3D-bildigado kaj eble ne subtenas "
				+ "la versiojn de OpenGL postulatajn de Minecraft.</p>" + "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu la stirilon de Matrox al la plej nova disponebla versio.</li>"
				+ "<li>Instalu oficialajn stirilojn anstataŭ ĝeneralaj sistemaj stiriloj.</li>"
				+ "<li>Se la aparataro estas malnova, uzu GPU-on kongruan kun OpenGL 3.2 aŭ pli alta.</li>" + "</ul>"
				+ "<p>En serviloj, tiuj GPU-oj kutime estas nur por baza videa eligo "
				+ "kaj ne por 3D-aplikoj kiel Minecraft.</p>";
	}

	@Override
	public String nombreVulkanModNoEncuentraGPU() {
		return "VulkanMod: nekongrua GPU";
	}

	@Override
	public String mensajeVulkanModNoEncuentraGPU() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "VulkanMod ne povis detekti kongruan GPU-on.</b>"
				+ "<p>La mod <b>VulkanMod</b> provis lanĉiĝi per Vulkan, sed ne trovis GPU-on, kiu sufiĉe subtenas Vulkan.</p>"
				+ "<p>Tio kutime okazas kiam:</p>" + "<ul>" + "<li>La GPU ne subtenas Vulkan.</li>"
				+ "<li>La stiriloj de la GPU estas malnovaj aŭ mankas.</li>"
				+ "<li>Malĝusta grafika adaptilo estas uzata (ekz. integrita GPU anstataŭ diskreta).</li>" + "</ul>"
				+ "<p><b>Rekomenditaj solvoj:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu la GPU-stirilojn al la plej nova versio.</li>"
				+ "<li>Kontrolu ke via GPU subtenas Vulkan.</li>"
				+ "<li>Se vi havas du GPU-ojn, devigu la diskretan por Minecraft.</li>"
				+ "<li>Se via GPU ne subtenas Vulkan, malinstalu VulkanMod.</li>" + "</ul>";
	}

	@Override
	public String nombreRenderOutlineRendertypeInvalido() {
		return "Nevalida RenderType por konturo";
	}

	@Override
	public String mensajeRenderOutlineRendertypeInvalido(boolean enchantDetectado) {
		String base = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Mod provis apliki konturon al nekongrua RenderType.</b>" + "<p>La eraro estis:</p>"
				+ "<code>Can't render an outline for this rendertype!</code>";

		if (enchantDetectado) {
			base += "<p><b>La mod enchant-outline / better-enchants estis trovita en la raporto.</b></p>"
					+ "<p>Tiu mod estas konata pro kaŭzi tiun problemon en lastaj versioj de Minecraft.</p>"
					+ "<p><b>Rekomendita solvo:</b> forigu aŭ ĝisdatigu enchant-outline.</p>";
		} else {
			base += "<p>Tiu problemo kutime rilatas al modoj kiuj modifas bildigon "
					+ "(Entity Model Features, Entity Texture Features, Visuality aŭ konfliktoj kun Sodium).</p>"
					+ "<p><b>Rekomendita solvo:</b> ĝisdatigu aŭ malaktivigu bildigajn modojn po unu.</p>";
		}

		return base;
	}

	@Override
	public String nombreDivineRPGDimensionalInventoryNPE() {
		return "DivineRPG – Nulla DimensionalInventory";
	}

	@Override
	public String mensajeDivineRPGDimensionalInventoryNPE() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "DivineRPG provis konservi nulan DimensionalInventory-on.</b>" + "<p>La ludo eligis:</p>"
				+ "<code>Cannot invoke DimensionalInventory.saveInventory(...) because \"d\" is null</code>"
				+ "<p>Tio estas konata cimo en DivineRPG rilata al la Vethean-inventarsistemo.</p>"
				+ "<p><b>Rekomendita solvo:</b></p>" + "<ul>" + "<li>Iru al la agorddosiero de DivineRPG.</li>"
				+ "<li>Agordu <code>saferVetheanInventory=true</code></li>"
				+ "<li>Konservu kaj restartigu la ludon.</li>" + "</ul>"
				+ "<p>Ankaŭ rekomendiĝas ĝisdatigi DivineRPG se pli nova versio haveblas.</p>";
	}

	@Override
	public String nombreRenderPassNoCerrado() {
		return "Konflikto en Render Pass";
	}

	@Override
	public String mensajeRenderPassNoCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Konflikto estis detektita en la bildiga sistemo.</b>" + "<p>La ludo eligis:</p>"
				+ "<code>Close the existing render pass before performing additional commands</code>"
				+ "<p>Tiu eraro kutime rilatas al konfliktoj inter bildigaj modoj kiel "
				+ "Iris, OptiFine, VulkanMod aŭ aliaj kiuj modifas la grafikan pipo-linion.</p>";
	}

	@Override
	public String nombreProblemaFeatherClient() {
		return "Interna eraro de Feather Client";
	}

	@Override
	public String mensajeProblemaFeatherClientSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Interna eraro de Feather Client estis detektita.</b>" + "<p>La ludo eligis:</p>"
				+ "<code>NoClassDefFoundError: feather/lib/sentry/Sentry</code>"
				+ "<p>Tiu eraro estas kaŭzita de Feather Client.</p>" + "<p>Feather ne estas rekomendata ĉar:</p>"
				+ "<ul>" + "<li>Ĝi uzas proprajn, modifitajn versiojn de popularaj modoj.</li>"
				+ "<li>Ĝi rompas kongruon kun norma Fabric.</li>"
				+ "<li>Ĝi funkcias kiel antaŭkunmetita modpako kun internaj modifoj.</li>"
				+ "<li>Ĝi ofte kaŭzas konfliktojn kun Sodium kaj aliaj rendimentaj modoj.</li>" + "</ul>"
				+ "<p>Oni rekomendas uzi norman instalaĵon de Fabric anstataŭ Feather.</p>";
	}

	@Override
	public String nombreConflictoIrisFlywheelCreate() {
		return "Konflikto Iris + Flywheel (Create 6)";
	}

	@Override
	public String mensajeConflictoIrisFlywheelCreate() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Konflikto estis detektita inter Iris kaj Flywheel en Create 6.</b>" + "<p>La ludo eligis:</p>"
				+ "<code>NoSuchFieldError: TESSELATION_SHADERS</code>"
				+ "<p>Internaj referencoj <code>$irisflw$</code> estis trovitaj, "
				+ "kio indikas konflikton inter Iris kaj Flywheel.</p>"
				+ "<p>Iris Flywheel 2.0 por Create 6 oficiale kongruas nur kun NeoForge.</p>"
				+ "<p>Se vi uzas Forge aŭ Fabric, tiu kombinaĵo povas kaŭzi tiun eraron.</p>";
	}

	@Override
	public String nombreModeloGeckoNoEncontrado() {
		return "GeckoLib-modelo ne trovita";
	}

	@Override
	public String mensajeModeloGeckoNoEncontrado(String modelo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Mod ne povis trovi modelon de GeckoLib.</b>" + "<p>Afektita modelo:</p>" + "<code>" + modelo
				+ "</code>" + "<p>Tiu eraro okazas kiam dosiero <code>.geo.json</code> ne ekzistas "
				+ "aŭ estas misagordita ene de la mod.</p>" + "<p>Eblaj kaŭzoj:</p>" + "<ul>"
				+ "<li>La modelo estis forigita sed ankoraŭ estas referencata.</li>"
				+ "<li>Eraro en la dosiervojo.</li>" + "<li>Mankanta dosiero en la JAR.</li>"
				+ "<li>Nekongrua versio de la mod.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaAnimacionCobblemon() {
		return "Cobblemon – Neekzistanta animacio";
	}

	@Override
	public String mensajeAnimacionCobblemon(String animacion, String grupo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Cobblemon provis ludi neekzistantan animacion.</b>" + "<p>Animacio:</p>" + "<code>" + animacion
				+ "</code>" + "<p>Grupo:</p>" + "<code>" + grupo + "</code>" + "<p>Tiu eraro kutime okazas kiam:</p>"
				+ "<ul>" + "<li>Miksiĝas nekongruaj versioj de Cobblemon.</li>"
				+ "<li>Kromaĵo ne kongruas kun la instalita versio.</li>"
				+ "<li>Mankas internaj rimedoj aŭ animacioj.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaLunarClient() {
		return "Interna eraro de Lunar Client";
	}

	@Override
	public String mensajeProblemaLunarClient() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Interna eraro de Lunar Client estis detektita.</b>"
				+ "<p>La eraro devenas de la Lunar Client mem, ne de la baza ludo nek de modoj.</p>"
				+ "<p>Lunar Client uzas internajn kaj proprajn modifojn, kiuj povas "
				+ "kaŭzi nekongruon kun modoj aŭ specifaj agordoj.</p>"
				+ "<p>Oni rekomendas testi per norma instalaĵo de Minecraft "
				+ "por ekskludi problemojn kaŭzitajn de la kliento mem.</p>";
	}

	@Override
	public String nombreAccesoIlegalMod() {
		return "Nepermesita aliro al metodo aŭ kampo";
	}

	@Override
	public String mensajeAccesoIlegalMod(String clase, String miembro) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Mod provis aliri protektitan/privatan metodon aŭ kampon.</b>" + "<p>Responda klaso:</p>" + "<code>"
				+ clase + "</code>" + "<p>Akcesita membro:</p>" + "<code>" + miembro + "</code>"
				+ "<p>Tiu eraro kutime okazas kiam:</p>" + "<ul>"
				+ "<li>La mod estis kompilita por alia versio de Minecraft.</li>"
				+ "<li>Miksiĝis nekongruaj mappings.</li>" + "<li>La mod estas malaktuala.</li>"
				+ "<li>Malĝusta ŝargilo estas uzata (Fabric/Forge/NeoForge).</li>" + "</ul>";
	}

	@Override
	public String mensajeErrorCargaFuncionDatapack(String nombreFuncion) {
		String funcion = nombreFuncion == null || nombreFuncion.isEmpty() ? ""
				: " <code>" + nombreFuncion + "</code>";
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia()
				+ "'>Ne eblis ŝargi funkcion de datapack" + funcion + ".</b>";
	}

	@Override
	public String nombreErrorCargaFuncionDatapack() {
		return "Eraro dum ŝargado de funkcio de datapack";
	}

	@Override
	public String nombreErrorParseoDataPack() {
		return "Eraro dum ŝargado de datapack/resourcepack";
	}

	@Override
	public String mensajeErrorCargaDatapacks() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>Minecraft ne povis ŝargi la datapack-ojn, do la servilo ne povas starti.</b>";
	}

	@Override
	public String nombreErrorCargaDatapacks() {
		return "Malsukcesis ŝargi datapack-ojn";
	}

	@Override
	public String mensajeErrorParseoDataPack(String archivo, String pack) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Datapack aŭ resourcepack malsukcesis ŝargiĝi.</b>" + "<p>Problema dosiero:</p>" + "<code>" + archivo
				+ "</code>" + "<p>Pako:</p>" + "<code>" + pack + "</code>"
				+ "<p>La ludo ne povis analizi tiun dosieron, kio kaŭzis erarojn dum ŝargado de la registro (registry).</p>"
				+ "<p>Tiu problemo kutime devenas de:</p>" + "<ul>" + "<li>Malĝuste formatita JSON.</li>"
				+ "<li>Nekongrua versio de la pako.</li>" + "<li>Pako ne ĝisdatigita por la nuna ludversio.</li>"
				+ "<li>Konflikto inter datapakoj.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorCompilacionShader() {
		return "Eraro de kompilado de shader";
	}

	@Override
	public String mensajeErrorCompilacionShader() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Malsukcesis kompilado de shader.</b>" + "<p>La ludo ne povis kompili unu el la aktivaj shaderoj.</p>"
				+ "<p>Tiu problemo kutime rilatas al Sodium, Iris aŭ nekongruaj shaderpakaĵoj.</p>"
				+ "<p>Rekomendoj:</p>" + "<ul>" + "<li>Provu alian shaderon.</li>"
				+ "<li>Provize malaktivigu la shaderojn.</li>" + "<li>Ĝisdatigu la GPU-stirilojn.</li>"
				+ "<li>Se la problemo daŭras, provu lanĉi la ludon sen Sodium.</li>" + "</ul>";
	}

	public String nombreErrorCreacionModelo() {
		return "Eraro dum kreado aŭ ŝargado de modelo";
	}

	public String mensajeErrorCreacionModelo(String modelo) {
		StringBuilder sb = new StringBuilder();
		sb.append("<p>Eraro okazis dum provo krei aŭ ŝargi modelon de Minecraft.</p>");
		if (modelo != null && !modelo.isEmpty()) {
			sb.append("<p>Afektita modelo: <code>").append(modelo).append("</code></p>");
		}
		sb.append("<p>Tiu tipo de eraro kutime okazas kiam:</p>");
		sb.append("<ul>");
		sb.append("<li>Mod havas misagorditan modelon.</li>");
		sb.append("<li>JSON-modelo estas difektita aŭ nekompleta.</li>");
		sb.append("<li>Ekzistas konflikto inter modoj kiuj modifas modelojn aŭ bildigon.</li>");
		sb.append("<li>Resourcepack aŭ datapack enhavas nekongruajn modelojn.</li>");
		sb.append("</ul>");
		sb.append("<p>Provu identigi kiun modon aŭ resurso-pakon provizas la indikitan modelon.</p>");
		return sb.toString();
	}

	public String posibleConflictoCoolerAnimations() {
		StringBuilder sb = new StringBuilder();
		sb.append("<p><b>Ebla kaŭzo detektita:</b></p>");
		sb.append("<p>Aktiveco de la mod <b>Cooler Animations</b> estis trovita en la protokolo.</p>");
		sb.append(
				"<p>Tiu mod modifas la animacian kaj modelan sistemon kaj en kelkaj kazoj povas kaŭzi model-ŝargajn erarojn.</p>");
		sb.append(
				"<p>Se la problemo daŭras, provu lanĉi la ludon sen Cooler Animations por kontroli ĉu la eraro malaperas.</p>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaStarlight() {
		return "Problemo kun Starlight";
	}

	@Override
	public String problemaBlockStarlightEngineDetectado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro rilata al Starlight estis detektita.</b>"
				+ "<p>La eraro okazis ene de <code>BlockStarLightEngine.initNibble</code>.</p>"
				+ "<p>Tio indikas fiaskon en la lumiga motoro de la mod <b>Starlight</b>.</p>"
				+ "<p>Starlight estas mod kiu tute modifas la lumigan sistemon de Minecraft kaj estas konata pro kaŭzi diversajn problemojn en kelkaj mod-medioj.</p>"
				+ "<p>Tio estas nur unu el pluraj konataj eraroj asociitaj kun Starlight.</p>"
				+ "<p>Se la problemo daŭras, provu lanĉi la ludon sen Starlight.</p>";
	}

	@Override
	public String nombreProblemaAAAParticlesEffekseer() {
		return "Problemo kun AAAParticles / Effekseer";
	}

	@Override
	public String problemaAAAParticlesEffekseer() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Nativa kraŝo rilata al Effekseer estis detektita.</b>"
				+ "<p>La eraro okazis ene de la nativa biblioteko <code>EffekseerNativeForJava</code>.</p>"
				+ "<p>Tiu biblioteko estas uzata de la mod <b>AAAParticles</b> kreita de ChloePrime.</p>"
				+ "<p>Kraŝoj en nativaj bibliotekoj kutime indikas problemojn en la mod mem aŭ ĝiaj nativaj dependaĵoj.</p>"
				+ "<p>Se la problemo daŭras, provu lanĉi la ludon sen AAAParticles.</p>";
	}

	// Esperanto (Esperanto)
	@Override
	public String javaProblematica() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Detektis natan kraŝon de la Java rulmedio (JVM).</b>"
				+ "<p>Ĉi tiu tipo de eraro okazas ene de la Java Virtuala Maŝino mem (ekzemple, en <code>jvm.dll</code>, <code>libjvm.so</code>, ktp.), "
				+ "kaj ne nepre estas kaŭzata de modo.</p>"
				+ "<p>Kvankam en maloftaj okazoj ĝi povas originiĝi de modoj kiuj uzas nekompatiblajn nativajn bibliotekojn, "
				+ "<b>estas multe pli verŝajne ke ĝi ŝuldiĝas al difekta, korupta aŭ malaktuala versio de la JVM</b>.</p>"
				+ "<p>Ĉi tio estas aparte komuna se vi uzas malnovan aŭ neoficialan kompilaĵon de via Java versio (ekzemple, komunumajn konstruaĵojn sen subteno).</p>"
				+ "<p><b>Ni rekomendas uzi fidindan kaj bontenatan JVM:</b></p>" + "<ul>"
				+ "<li><b>Red Hat Build of OpenJDK</b> (stabila, bone testita, ideala por Windows/Linux)</li>"
				+ "<li><b>OpenLogic OpenJDK</b> (multiplatforma subteno, inkluzive de macOS Intel)</li>"
				+ "<li><b>Azul Zulu</b> (certigita, kun senpaga LTS-subteno)</li>"
				+ "<li><b>Oracle JDK</b> (oficiala, kun regulaj ĝisdatigoj)</li>" + "</ul>"
				+ "<li>Evitu nekonatajn, personigitajn aŭ tre malnovajn konstruaĵojn, ĉar ili povas enhavi kritikajn erarojn en la JVM-motoro.</li>"
				+ "<p><b>Ĉu vi uzas Prism Launcher aŭ TLauncher?</b> Estas tre facile agordi personigitan JVM: "
				+ "en Prism Launcher, iru al <i>Instalaciones</i> → <i>Editar instancia</i> → <i>Configuración de Java</i>; "
				+ "en TLauncher, iru al <i>Settings</i> → <i>Java Settings</i> kaj elektu la vojon de via elŝutita JDK/JRE. "
				+ "Ankaŭ eblas, ke via rubkolektisto spertas problemojn; en tia okazo, vi devus ŝanĝi al ZGC."

				+ "Vi ne bezonas ŝanĝi la sisteman JVM!</p>";
	}

	@Override
	public String nombreProblemaParanoiaC2ME() {
		return "Konflikto inter Paranoia kaj C2ME";
	}

	@Override
	public String problemaParanoiaC2ME() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Konflikto estis detektita inter la modoj Paranoia kaj C2ME.</b>"
				+ "<p>La eraro indikas ke <code>ThreadLocalRandom</code> estis alirita el malĝusta fadeno.</p>"
				+ "<p>Tio kutime okazas kiam la mod <b>Paranoia</b> rulas kodon kiu ne estas faden-sekura dum <b>C2ME</b> faras multfadajn optimumigojn.</p>"
				+ "<p>Tiu tipo de konflikto estas komuna ĉe modoj kreitaj per MCreator.</p>"
				+ "<p>Se la problemo daŭras, provu lanĉi la ludon sen Paranoia aŭ malaktivigu C2ME.</p>";
	}

	@Override
	public String nombreProblemaAssetsDirFaltante() {
		return "Mankas la dosierujo de assets de Minecraft";
	}

	@Override
	public String problemaAssetsDirFaltante() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft ne povis trovi la dosierujon de assets.</b>"
				+ "<p>La lanĉilo provis startigi la ludon per nevalida vojo al assets.</p>"
				+ "<p>Tio signifas ke la rimedaj dosieroj de la ludo (assets) mankas aŭ ne estis ĝuste instalitaj.</p>"
				+ "<p>Tiu problemo kutime okazas pro malĝustaj instalaĵoj de Minecraft aŭ misagorditaj lanĉiloj.</p>"
				+ "<p>Ĝi ankaŭ povas okazi kiam oni uzas neoficialajn lanĉilojn kiuj misadministras assets, kiel FreshCraft.</p>"
				+ "<p>Se la problemo daŭras, provu reinstali la modpakaĵon aŭ lanĉi la ludon per oficiala aŭ fidinda lanĉilo.</p>";
	}

	@Override
	public String dependenciaInstalar(String dependencia, String version) {
		return "Instali " + dependencia + " version " + version + " aŭ pli novan";
	}

	@Override
	public String dependenciaReemplazarRango(String dependencia, String min, String max) {
		return "Anstataŭigi " + dependencia + " per versio inter " + min + " kaj " + max;
	}

	@Override
	public String dependenciaFaltanteMinima(String mod, String dependencia, String version) {
		return "La modulo " + mod + " postulas " + dependencia + " minimuman version " + version;
	}

	@Override
	public String dependenciaFaltanteWildcard(String mod, String dependencia, String version) {
		return "La modulo " + mod + " postulas " + dependencia + " version " + version;
	}

	@Override
	public String dependenciaVersionIncorrecta(String mod, String dependencia, String min, String max, String actual) {

		return "La modulo " + mod + " postulas " + dependencia + " inter " + min + " kaj " + max + " (aktuala: "
				+ actual + ")";
	}

	@Override
	public String nombreProblemaCupboardVersion() {
		return "Nekongrua versio de Cupboard";
	}

	@Override
	public String problemaCupboardVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Detektis kraŝon kaŭzitan de malnova versio de Cupboard.</b>"
				+ "<p>La eraro okazas interne de <code>ClientConfigCompat.setupNeoforge</code> ĉar "
				+ "<code>ModList.get()</code> redonas <code>null</code>.</p>"
				+ "<p>Tio estas konata problemo en malnovaj versioj de la modulo <b>Cupboard</b>.</p>"
				+ "<p>Malnovaj versioj kiel <b>3.2</b> enhavas ĉi tiun cimon.</p>"
				+ "<p><b>Solvo:</b> ĝisdatigu Cupboard al versio <b>3.5</b> aŭ pli nova.</p>";
	}

	@Override
	public String fmlEarlyWindowMacOSOpenGL() {
		return "Ĝi estas ĉar vi estas en macOS kaj la ludo provas uzi OpenGL, kio ne estas kongrua kun la plej novaj versioj de macOS. "
				+ "Vi devas uzi version de Minecraft, kiu subtenas Metal, aŭ uzi Linux, se vi havas Mac Intel aŭ M1 aŭ M2, sed ne M3+ aŭ Neo.";
	}

	@Override
	public String nombreAnimacionGeckoNoEncontrada() {
		return "Animacio de GeckoLib ne trovita";
	}

	@Override
	public String mensajeAnimacionGeckoNoEncontrada(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Modulo ne povis ŝargi dosieron de animacio de GeckoLib.</b>" + "<p>Afektita dosiero:</p>" + "<code>"
				+ archivo + "</code>"
				+ "<p>Ĉi tiu eraro okazas kiam la animacia dosiero <code>.json</code> ne ekzistas, "
				+ "havas sintaksajn erarojn aŭ la vojo estas malĝusta.</p>" + "<p>Eblaj kaŭzoj:</p>" + "<ul>"
				+ "<li>La dosiero estis forigita sed ankoraŭ estas referencata en la kodo.</li>"
				+ "<li>Sintaksa eraro ene de la dosiero JSON.</li>"
				+ "<li>Malĝusta vojo difinita en la registro de la modulo.</li>"
				+ "<li>Konfliktoj de dependecoj aŭ nekongrua versio.</li>" + "</ul>";
	}

	@Override
	public String nombreAnimacionGeckoInexiste() {
		return "Animacio GeckoLib ne trovita";
	}

	@Override
	public String mensajeAnimacionGeckoInexiste(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Modo ne povis trovi animacian dosieron de GeckoLib.</b>" + "<p>Afektita dosiero:</p>" + "<code>"
				+ archivo + "</code>"
				+ "<p>Ĉi tiu eraro okazas kiam GeckoLib provas ŝargi animacion, kiu ne ekzistas ĉe la specifita vojo. "
				+ "Malsame al ŝargeraro (sintakso), ĉi tiu eraro indikas, ke la dosiero fizike mankas aŭ la vojo estas malĝusta.</p>"
				+ "<p>Eblaj kaŭzoj:</p>" + "<ul>"
				+ "<li>La dosiero <code>.json</code> estis forigita aŭ ne inkluzivita en la fina JAR de la modo.</li>"
				+ "<li>Tajperaro en la vojo difinita en la kodo (ekzemple: 'animations' vs 'animaciones').</li>"
				+ "<li>Malakordo inter majuskloj kaj minuskloj (la operaciumo de la servilo estas Linux (sentema) kaj la disvolviĝo estis en Windows (nesentema)).</li>"
				+ "<li>La modo ne estas plene ĝisdatigita aŭ ĝiaj dependaĵoj estas rompitaj.</li>" + "</ul>";
	}

	@Override
	public String nombreRegistroDuplicadoObjeto() {
		return "Konflikto de Duobla Registro";
	}

	@Override
	public String mensajeRegistroDuplicadoObjeto(String mod1, String mod2, String objeto) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo: Nur la priskriba teksto havas la erarkoloron
		String mensajeBase = "<span style='color:#" + color
				+ "'>Kritika konflikto: Oni provis registri objekton dufoje. " + "La modoj </span>" + mod1
				+ "<span style='color:#" + color + "'> kaj </span>" + mod2 + "<span style='color:#" + color
				+ "'> provas registri la saman objekton. " + "Konflikta objekto: </span>" + objeto + "<br><br>";

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Ĉi tio ĝenerale okazas kiam du malsamaj modoj aldonas objekton kun la sama nomo "
				+ "en la sama namespace, aŭ kiam estas eraro en la kodo de unu el la modoj.<br><br>"
				+ "<b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Kontrolu ĉu unu el la modoj estas ĝisdatigo aŭ branĉo de la alia.</li>"
				+ "<li>Provu forigi unu el la du konfliktaj modoj.</li>"
				+ "<li>Reviziu la agordajn dosierojn de ambaŭ modoj por vidi ĉu vi povas ŝanĝi la ID de la objekto.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreFalloFabricRenderingAPI() {
		return "Mankas Fabric Rendering API";
	}

	@Override
	public String mensajeFalloFabricRenderingAPI() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color
				+ "'>Modo (ĝenerale Porting Lib aŭ ĝiaj dependaĵoj) malsukcesis ĉar la </span>"
				+ "Fabric Rendering API<span style='color:#" + color + "'> ne disponeblas.</span><br><br>";

		// Ripar-instrukcioj (Ĝisdatigitaj por modernaj versioj kie Indium estas
		// malnova)
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Rekomendita solvo:</b><br>"
				+ "La mesaĝo sugestas instali Indium, sed ĉi tiu modo estas malnova en modernaj versioj de la ludo.<br>"
				+ "<ul>"
				+ "<li><b>Ĝisdatigu Sodium</b> al versio <b>0.6.0</b> aŭ pli nova (ĉi tiu versio inkluzivas la necesan subtenon).</li>"
				+ "<li>Certigu, ke vi havas instalitan <b>Fabric API</b> se vi ankoraŭ ne havas ĝin.</li>"
				+ "<li>Se vi uzas malnovan version de la ludo (1.20.6 aŭ pli malnova), tiam instalu Indium.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreRestriccionesDependenciaNoCumplidas() {
		return "Restriktoj de dependaĵoj ne plenumitaj";
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad, List<String[]> conflictos) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>Troviĝis </span>" + cantidad + "<span style='color:#"
				+ color + "'> restriktoj de dependaĵoj kiuj ne plenumiĝas.</span><br><br>";

		// Konstruo de la listo de konfliktoj
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictos != null && !conflictos.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Konfliktoj detektiĝis en la jenaj dosieroj:</span><br><ul>");
			for (String[] par : conflictos) {
				String dep = par[0]; // Dependaĵo
				String jar = par[1]; // Dosiero JAR
				// Variablo en defaŭlta koloro, fiksa teksto en erarkoloro
				listaDetalle.append("<li>").append("<span style='color:#").append(color).append("'>Dosiero: </span>")
						.append(jar).append("<br><span style='color:#").append(color).append("'>Postulas: </span>")
						.append(dep).append("</li>");
			}
			listaDetalle.append("</ul><br>");
		}

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Ĉi tio okazas kiam du aŭ pli da modoj postulas malsamajn kaj nekongruajn versiojn de la sama interna biblioteko.<br><br>"
				+ "<b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Provu ĝisdatigi aŭ forigi la modojn listigitajn supre por solvi la nekongruecon.</li>"
				+ "<li>Se vi ne trovas kongruan version, vi povas provi mane redakti la dosieron <code>mods.toml</code> ene de la JAR-dosiero de la modo (uzante kunpremilan programon kiel WinRAR aŭ 7-Zip) por ŝanĝi aŭ forigi la version-restrikton, kvankam ĉi tio povas kaŭzi malstabilecon.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad,
			Map<String, List<String>> conflictosPorMod) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>Troviĝis </span>" + cantidad + "<span style='color:#"
				+ color + "'> restriktoj de dependaĵoj kiuj ne plenumiĝas.</span><br><br>";

		// Konstruo de la listo grupigita laŭ Modo
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictosPorMod != null && !conflictosPorMod.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Modoj implikitaj kaj postulataj dependaĵoj:</span><br><ul>");

			for (Map.Entry<String, List<String>> entry : conflictosPorMod.entrySet()) {
				String archivo = entry.getKey();
				List<String> dependencias = entry.getValue();

				// Nomo de la Modo (defaŭlta koloro)
				listaDetalle.append("<li><b>").append(archivo).append("</b>");

				// Listo de dependaĵoj por ĉi tiu modo
				listaDetalle.append("<ul>");
				for (String dep : dependencias) {
					// Dependaĵo (defaŭlta koloro)
					listaDetalle.append("<li>").append(dep).append("</li>");
				}
				listaDetalle.append("</ul></li>");
			}
			listaDetalle.append("</ul><br>");
		} else {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Ne eblis determini la specifajn dosierojn el la protokolo.</span><br>");
		}

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Ĉi tiu eraro okazas kiam la modoj inkluzivas internajn versiojn de bibliotekoj (JarInJar) kiuj estas nekongruaj inter si.<br><br>"
				+ "<b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Reviziu la supran liston por identigi kiuj modoj postulas malsamajn versiojn de la sama biblioteko.</li>"
				+ "<li>Provu ĝisdatigi ambaŭ modojn al iliaj plej novaj versioj.</li>"
				+ "<li>Kiel lasta rimedo, vi povas malfermi la dosieron <code>.jar</code> de la modo per kunpremilo (kiel WinRAR), redakti <code>META-INF/mods.toml</code> kaj mane modifi la version-rangon de la dependaĵo, kvankam ĉi tio estas riska kaj povas rompi la modon.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String nombreNeruinaOcultaAdvertencia() {
		return "Neruina malhelpas la sencimigon";
	}

	@Override
	public String mensajeNeruinaOcultaAdvertencia() {
		String color = Config.obtenerInstancia().obtenerColorAdvertencia();

		// Ĉefa averto
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Averto:</b> La modo <b>Neruina</b> malsukcesas kiam ĝi provas trakti eraron, kaŝante la veran kaŭzon de la kraŝo.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Neruina ofte ne estas necesa kaj malfaciligas scii, kio reale malsukcesas. Oni rekomendas forigi ĝin por sencimigi.</span><br><br>";

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Instrukcioj de rehavo:</b><br>"
				+ "1. **MCForge**: Iru al '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Iru al 'config/neoforge-server.toml'.<br>"
				+ "   *(Noto: En lokaj ludoj/Singleplayer, la mondoj estas en la dosierujo 'saves')*.<br>"
				+ "3. Ŝanĝu **removeErroringBlockEntities** kaj **removeErroringEntities** al **true**.<br><br>"
				+ "<b>Aliaj ebloj:</b><br>"
				+ "- **MCEdit**: Uzu ĝin por mane forigi la enton ĉe la indikitaj koordinatoj.<br>"
				+ "- Se ĉi tiu eraro daŭras, eble Neruina ne funkcias ĝuste kaj simple generas novajn erarojn."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreApothicAttributeSinDueño() {
		return "Eraro de Apothic Attributes";
	}

	@Override
	public String mensajeApothicAttributeSinDueño(boolean chestCavityDetectado) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Apothic Attributes</b> detektis konflikton: <b>AttributeMap</b> estis modifita sen asignita posedanto.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Ĉi tio ĝenerale okazas kiam modo provas modifi atributojn de ento (kiel vivo, damaĝo, rapido) "
				+ "en nekonvena momento aŭ malĝuste.</span><br><br>";

		// Specifa noto pri Chest Cavity
		String notaChestCavity = "";
		if (chestCavityDetectado) {
			notaChestCavity = "<span style='color:#" + color + "'>"
					+ "<b>La modo Chest Cavity estis detektita en la protokolo.</b> "
					+ "Ĉi tiu modo estas ofta kaŭzo de ĉi tiu specifa eraro pro kiel ĝi traktas la atributojn de entoj.</span><br><br>";
		}

		// Ripar-instrukcioj
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Se Chest Cavity estas instalita, provu ĝisdatigi ĝin aŭ provizore forigi ĝin por kontroli ĉu ĝi estas la kaŭzo.</li>"
				+ "<li>Kontrolu ĉu estas aliaj modoj kiuj modifas atributojn de estaĵoj kaj provu malŝalti ilin.</li>"
				+ "<li>Serĉu ĝisdatigojn de <b>Apothic Attributes</b> ĉar ĝi povus esti eraro korektita en lastatempaj versioj.</li>"
				+ "</ul></span>";

		return mensajeBase + notaChestCavity + instrucciones;
	}

	@Override
	public String nombreErrorPotBlockEntity() {
		return "Eraro de DecoratedPot (Cataclysm)";
	}

	@Override
	public String mensajeErrorPotBlockEntity() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Okazis nekongrua eraro kun <b>DecoratedPotBlockEntity</b>.</span><br><br>" + "<span style='color:#"
				+ color + "'>" + "Ĉi tio estas konata problemo en versio 1.19.2 de la modo <b>L_Enders_Cataclysm</b>, "
				+ "kie mankas implemento postulata de la ludo.</span><br><br>";

		// Solvo
		String solucion = "<span style='color:#" + color + "'>" + "<b>Rekomendita solvo:</b><br>"
				+ "Instalu la modon <b>PotFix (Cataclysm Patch)</b> por korekti ĉi tiun eraron.<br>"
				+ "Vi povas elŝuti ĝin ĉi tie: <a href='https://www.curseforge.com/minecraft/mc-mods/potfix-cataclysm-patch'>CurseForge - PotFix</a>"
				+ "</span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorPreloadingTricks() {
		return "Eraro de Preloading Tricks";
	}

	@Override
	public String mensajeErrorPreloadingTricks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Detektiĝis konflikto kaŭzita de <b>Preloading Tricks</b>.</span><br><br>" + "<span style='color:#"
				+ color + "'>" + "La eraro <i>ClassCastException: String cannot be cast to ModuleDescriptor</i> "
				+ "indikas, ke la modo manipulas klasojn de la modula sistemo de Java malĝuste.</span><br><br>";

		// Klarigo kaj Solvo
		String explicacion = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> estas modo desegnita ĉefe por <b>programistoj</b>. "
				+ "Ĝi plenumas kompleksajn operaciojn de klasmodifo (mixins) en tre frua etapo de ŝargo de la ludo, "
				+ "kio povas facile rompi la stabilecon se estas aliaj interagoj.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Forigu la modon <b>Preloading Tricks</b>. Ĝenerale ĝi ne estas necesa por ludi en publikaj serviloj aŭ stabilaj pakoj.</li>"
				+ "<li>Se vi estas programisto kaj bezonas ĝin por testoj, reviziu vian median agordon.</li>"
				+ "</ul></span>";

		return mensajeBase + explicacion;
	}

	@Override
	public String nombreErrorSimpleRadioLexiconfig() {
		return "Nekongruo Simple Radio / Lexiconfig";
	}

	@Override
	public String mensajeErrorSimpleRadioLexiconfig() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Detektiĝis konflikto inter <b>Simple Radio</b> kaj <b>Lexiconfig</b>.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "La eraro okazas dum la procezo 'shelveLexicons', kio indikas binaran nekongruecon inter ambaŭ bibliotekoj.</span><br><br>";

		// Specifa solvo
		String solucion = "<span style='color:#" + color + "'>" + "<b>Konata kaŭzo:</b><br>"
				+ "Simple Radio kutime estas desegnita por malnovaj versioj de Lexiconfig, dum vi havas instalitan pli novan version.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Provu uzi pli malnovan version de <b>Lexiconfig</b>.</li>"
				+ "<li>Oni rekomendas provi la version <b>1.3.11</b> aŭ pli malnovajn, kiuj kutime kongruas kun Simple Radio.</li>"
				+ "<li>Se la problemo daŭras, kontrolu ĉu disponeblas ĝisdatigo de Simple Radio.</li>" + "</ul></span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorMobAITweaks() {
		return "Eraro de Mob AI Tweaks";
	}

	@Override
	public String mensajeErrorMobAITweaks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Ĉefa mesaĝo
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Detektiĝis eraro rilata al <b>Mob AI Tweaks</b>.</span><br><br>" + "<span style='color:#" + color
				+ "'>" + "La eraro devenas de Mixin (<code>$mob-ai-tweaks$onSpawned</code>) kiu intervenas "
				+ "kiam ento aperas (spawnea). Ĉi tio kutime indikas konflikton kun alia modo "
				+ "kiu ankaŭ modifas la konduton de apero de estaĵoj.</span><br><br>";

		// Solvo
		String solucion = "<span style='color:#" + color + "'><b>Rekomendita solvo:</b><br>" + "<ul>"
				+ "<li>Provu forigi <b>Mob AI Tweaks</b> por kontroli ĉu la malstabileco malaperas.</li>"
				+ "</ul></span>";

		return mensajeBase + solucion;
	}

	public String nombre_verificacion_gpu() {
		return "Kontrolo de GPU (OpenGL / Elekto de GPU)";
	}

	public String desactivar_parche_gpu() {
		return "Malŝalti kontrolon de GPU";
	}

	// ==================== CRASH ====================

	public String gpu_crash_posible() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La kontrolilo de GPU eble kaŭzis la fermon de la ludo.</b>";
	}

	public String gpu_crash_causas() {
		return "La kontrolo komenciĝis sed ne finiĝis. Ĉi tio kutime indikas paneon en OpenGL aŭ en la grafikaj peliloj.<br><br>"
				+ "Eblaj kaŭzoj:<br>" + "- Malnovaj aŭ nestabilaj peliloj<br>" + "- Problemoj kun OpenGL<br>"
				+ "- Malnovaj GPU-oj aŭ hibridaj agordoj";
	}

	public String gpu_crash_recomendaciones() {
		return "Rekomendoj:<br>" + "- Ĝisdatigi pelilojn de la GPU<br>" + "- Devigi uzon de dedikita GPU<br>"
				+ "- Eviti malproksimajn aŭ virtualigitajn mediojn";
	}

	// ==================== NO ÓPTIMA ====================

	public String gpu_no_optima() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>La ludo ne uzas la plej bonan disponeblan GPU.</b>";
	}

	public String gpu_no_optima_detalles() {
		return "Ĉi tio povas malpliigi la rendimenton (malaltaj FPS), sed kutime ne kaŭzas kraŝojn sole.";
	}

	public String gpu_recomendaciones_rendimiento() {
		return "Rekomendoj:<br>" + "- Devigi dedikitan GPU en la kontrolpanelo<br>"
				+ "- Agordi Java/Minecraft en altrendimenta modo";
	}

	// ==================== GENERALES ====================

	public String gpu_nota_precision() {
		return "<b>Noto:</b> Ĉi tiu detekta sistemo ne estas 100% perfekta.";
	}

	public String gpu_consumo_energia() {
		return "La pli potencaj GPU-oj konsumas pli da energio kaj povas redukti la daŭron de la baterio en porteblaj komputiloj.";
	}

	public String gpu_parche_info() {
		return "Vi povas malŝalti ĉi tiun kontrolon uzante la butonon de rapida solvo.";
	}

	@Override
	public String nombreVerificacionRaptorLake() {
		return "Averto pri stabileco de CPU Intel 13/14-a gen.";
	}

	@Override
	public String advertenciaRaptorLakeTitulo() {
		return "Ebla malstabileco en procesoro Intel Raptor Lake";
	}

	@Override
	public String advertenciaRaptorLakeDetalle(String cpu, String microcode, String targetMicrocode) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Detektiĝis procesoro " + cpu
				+ " kun mikrokodekso " + microcode + "." + "</b> "
				+ "Procesoroj Intel de la 13-a kaj 14-a generacioj spertis problemojn de malstabileco pro troa petita tensio, "
				+ "kio povas mallongigi la vivodaŭron de la procesoro.<br><br>"
				+ "Oni rekomendas ĝisdatigi la mikrokodekson aŭ la BIOS-on de via ĉefplato al versio kiu inkluzivas la mikrokodekson <b>"
				+ targetMicrocode + "</b> aŭ pli novan. "
				+ "<b>Averto:</b> Ĝisdatigi la BIOS-on enhavas riskojn se ne farite ĝuste.<br><br>"
				+ "<i>Noto: Tio preskaŭ certe NE estas la kaŭzo de via nuna kraŝo, ĝi estas nur informa averto pri la sano de la hardvaro.</i>";
	}

	@Override
	public String desactivarVerificacionRaptorLake() {
		return "Ne reaverti min pri ĉi tio";
	}

	@Override
	public String verArticuloRaptorLake(String fuente) {
		return "Legi artikolon ĉe " + fuente;
	}

	@Override
	public String tituloMixins() {
		return "Esplorilo de Mixins";
	}

	@Override
	public String mixinsBotonLateral() {
		return "Mixins";
	}

	@Override
	public String mixinsRaiz() {
		return "Trovitaj Mixins";
	}

	@Override
	public String mixinsTodosLosMods() {
		return "Ĉiuj";
	}

	@Override
	public String mixinsModConMixin() {
		return "Modo kun mixins";
	}

	@Override
	public String mixinsTooltipCombo() {
		return "Filtru laŭ modo kiu enhavas mixins";
	}

	@Override
	public String mixinsRecargar() {
		return "Reŝargi";
	}

	@Override
	public String mixinsDescompilarSeleccion() {
		return "Malkompili elekton";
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
		return "Targets de la metodo";
	}

	@Override
	public String mixinsMetodos() {
		return "Metodoj";
	}

	@Override
	public String mixinsCampos() {
		return "Kampoj";
	}

	@Override
	public String mixinsCantidad() {
		return "Kvanto de mixins";
	}

	@Override
	public String mixinsDetalleMixin() {
		return "Detaloj de mixin";
	}

	@Override
	public String mixinsDetalleTarget() {
		return "Detaloj de target";
	}

	@Override
	public String mixinsDetalleMetodo() {
		return "Detaloj de mixin-metodo";
	}

	@Override
	public String mixinsDetalleCampo() {
		return "Detaloj de mixin-kampo";
	}

	@Override
	public String mixinsDetalleConflicto() {
		return "Detaloj de konflikto";
	}

	@Override
	public String mixinsBuscarConflictos() {
		return "Serĉi eblajn konfliktojn";
	}

	@Override
	public String mixinsResultadosConflictos() {
		return "Rezultoj de konfliktoj";
	}

	@Override
	public String mixinsConflictosPosibles() {
		return "Eblaj konfliktoj";
	}

	@Override
	public String mixinsErrorDescompilar() {
		return "Eraro dum malkompilado";
	}

	@Override
	public String mixinsColorPanel() {
		return "Koloro de la panelo de mixins";
	}

	@Override
	public String mixinsColorTexto() {
		return "Koloro de teksto de mixins";
	}

	@Override
	public String mixinsColorTextoSuave() {
		return "Koloro de duaranga teksto de mixins";
	}

	@Override
	public String mixinsAyudaUso1() {
		return "Ĉi tiu ilo montras modojn kun mixins de SpongePowered kaj permesas inspekti iliajn klasojn, targets, metodojn kaj kampojn.";
	}

	@Override
	public String mixinsAyudaUso2() {
		return "Uzu la supran selektilon por filtri laŭ specifa modo aŭ montri ĉiujn modojn kun mixins.";
	}

	@Override
	public String mixinsAyudaUso3() {
		return "Vastigu la arbon por vidi ĉiun mixin, ĝiajn celajn klasojn, la anotitajn metodojn kaj la shadow kampojn.";
	}

	@Override
	public String mixinsAyudaUso4() {
		return "Alklaku dekstre sur modo, mixin, target, metodo aŭ kampo por serĉi eblajn konfliktojn kun aliaj mixins.";
	}

	@Override
	public String mixinsAyudaUso5() {
		return "Vi povas malkompili la nunan elekton aŭ konflikton rezultigon por inspekti la rilatan kodon.";
	}

	@Override
	public String mixinsColorComboFondo() {
		return "Koloro de fono de la mod-selektilo";
	}

	@Override
	public String mixinsColorAreaContenidoFondo() {
		return "Koloro de fono de la detala panelo";
	}

	@Override
	public String mixinsColorSeleccionTexto() {
		return "Koloro de teksto-elekto";
	}

	@Override
	public String mixinsColorSeleccionTextoActivo() {
		return "Koloro de elektita teksto";
	}

	@Override
	public String mixinsColorAyudaTexto() {
		return "Koloro de helpa teksto";
	}

	@Override
	public String mixinsColorArbolFondo() {
		return "Koloro de fono de la arbo";
	}

	@Override
	public String mixinsColorRendererSeleccionTexto() {
		return "Koloro de elektita teksto en la arbo";
	}

	@Override
	public String mixinsColorRendererSeleccionFondo() {
		return "Koloro de elektita fono en la arbo";
	}

	@Override
	public String mixinsColorRendererBordeSeleccion() {
		return "Koloro de elekta bordero en la arbo";
	}

	@Override
	public String depmapTitulo() {
		return "Mapo de Dependaĵoj";
	}

	@Override
	public String depmapBotonLateral() {
		return "DepMap";
	}

	@Override
	public String depmapPestanaMapa() {
		return "Mapo";
	}

	@Override
	public String depmapPestanaDependientes() {
		return "Dependantoj";
	}

	@Override
	public String depmapRecargar() {
		return "Reŝargi";
	}

	@Override
	public String depmapDescompilarSeleccion() {
		return "Malkompili elekton";
	}

	@Override
	public String depmapVerReferencias() {
		return "Vidi referencojn";
	}

	@Override
	public String depmapDependencias() {
		return "Dependaĵoj";
	}

	@Override
	public String depmapDependientes() {
		return "Dependantoj";
	}

	@Override
	public String depmapDependiente() {
		return "Dependanto";
	}

	@Override
	public String depmapSinDependencias() {
		return "Sen dependantoj";
	}

	@Override
	public String depmapSeleccionarMod() {
		return "Elekti modon";
	}

	@Override
	public String depmapSeleccionarModBase() {
		return "Baza modo";
	}

	@Override
	public String depmapSeleccionarDependiente() {
		return "Dependa modo";
	}

	@Override
	public String depmapSeleccionarPaquete() {
		return "Pako";
	}

	@Override
	public String depmapComprobarNoAlineadas() {
		return "Kontroli nealinigitajn";
	}

	@Override
	public String depmapResultadoNoAlineadas() {
		return "Rezultoj de nealinigitaj dependaĵoj";
	}

	@Override
	public String depmapClaseInexistente() {
		return "Neekzistanta klaso";
	}

	@Override
	public String depmapClaseReferenciada() {
		return "Referencita klaso";
	}

	@Override
	public String depmapOrigen() {
		return "Origino";
	}

	@Override
	public String depmapDestino() {
		return "Destino";
	}

	@Override
	public String depmapDependenciaDetalle() {
		return "Detaloj de la dependaĵo";
	}

	@Override
	public String depmapReferenciaDetalle() {
		return "Detaloj de la referenco";
	}

	@Override
	public String depmapMetodoOrigen() {
		return "Origina metodo";
	}

	@Override
	public String depmapModBase() {
		return "Baza modo";
	}

	@Override
	public String depmapTodos() {
		return "Ĉiuj";
	}

	@Override
	public String depmapSeleccioneUnMod() {
		return "Elektu modon";
	}

	@Override
	public String depmapSeleccioneParametrosNoAlineadas() {
		return "Elektu la bazan modon, la dependanton kaj la pakon";
	}

	@Override
	public String depmapSeleccioneClaseParaDescompilar() {
		return "Elektu referencon aŭ trovon por malkompili";
	}

	@Override
	public String depmapErrorDescompilar() {
		return "Eraro dum malkompilado";
	}

	@Override
	public String depmapAyuda1() {
		return "Ĉi tiu ilo konstruas mapon de dependaĵoj inter modoj uzante klasreferencojn inter ili.";
	}

	@Override
	public String depmapAyuda2() {
		return "La mapa langeto montras vezikgrafon kun ĉiu modo ligita al la dependaĵoj kiujn ĝi uzas.";
	}

	@Override
	public String depmapAyuda3() {
		return "La langeto de dependantoj ordigas la modojn de tiu kun plej multaj dependantoj ĝis tiu sen iuj.";
	}

	@Override
	public String depmapAyuda4() {
		return "Vi povas inspekti konkretajn referencojn inter modo kaj ĝiaj dependaĵoj, same kiel malkompili rilatajn klasojn.";
	}

	@Override
	public String depmapAyuda5() {
		return "La kontrolo de nealinigitaj dependaĵoj serĉas referencojn al neekzistantaj klasoj ene de pako aŭ subpako de la baza modo.";
	}

	@Override
	public String depmapColorPanel() {
		return "Koloro de paneloj";
	}

	@Override
	public String depmapColorTexto() {
		return "Koloro de ĉefa teksto";
	}

	@Override
	public String depmapColorTextoSecundario() {
		return "Koloro de duaranga teksto";
	}

	@Override
	public String depmapColorAyudaTexto() {
		return "Koloro de helpa teksto";
	}

	@Override
	public String depmapColorGrafoFondo() {
		return "Koloro de fono de la grafeo";
	}

	@Override
	public String depmapColorListaFondo() {
		return "Koloro de fono de listoj";
	}

	@Override
	public String depmapColorArbolFondo() {
		return "Koloro de fono de la arbo";
	}

	@Override
	public String depmapColorNodo() {
		return "Koloro de nodoj de la grafeo";
	}

	@Override
	public String depmapColorEnlace() {
		return "Koloro de ligoj de la grafeo";
	}

	@Override
	public String depmapColorSeleccion() {
		return "Koloro de elekto";
	}

	@Override
	public String depmapColorSeleccionTexto() {
		return "Koloro de elektita teksto";
	}

	@Override
	public String nombreProblemaAzureLibAnimaciones() {
		return "Problemo kun aldonaĵo de AzureLib";
	}

	@Override
	public String mensajeProblemaAzureLibAnimaciones() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Detektiĝis eraro de AzureLib dum ŝargo de animacioj.</b>"
				+ "<p>La ludo trovis JSON-dosieron de animacioj kun malĝusta formato.</p>"
				+ "<p>Ĉi tiu problemo kutime estas kaŭzita de unu el la modoj aŭ aldonaĵoj kiuj uzas <b>AzureLib</b>.</p>"
				+ "<p><b>Rekomendo:</b></p>" + "<ul>"
				+ "<li>Uzu la <b>DepMap</b>-on en la flanka breto por lokalizi ĉiujn aldonaĵojn kiuj dependas de AzureLib.</li>"
				+ "<li>Provu startigi la ludon sen kelkaj el tiuj aldonaĵoj ĝis vi trovos la kulpan.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaDecocraftNatureEssentialPartnerMod() {
		return "Problemo kun Decocraft Nature";
	}

	@Override
	public String mensajeProblemaDecocraftNatureEssentialPartnerMod() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Detektiĝis problemo kaŭzita de Decocraft Nature.</b>"
				+ "<p>La eraro okazas dum inicializado de la mixin-agordo "
				+ "<code>com/razz/essentialpartnermod/mixins.json</code>.</p>"
				+ "<p>Ĉi tiu problemo povas esti korektita redaktante la JAR-dosieron de la modo.</p>"
				+ "<p><b>Paŝoj:</b></p>" + "<ul>"
				+ "<li>Malfermu la JAR-dosieron per arkivilo kiel File Roller, Ark, WinRAR, 7-Zip aŭ WinZip.</li>"
				+ "<li>Iru al <code>META-INF/MANIFEST.MF</code>.</li>" + "<li>Forigu ĉi tiun linion:</li>" + "</ul>"
				+ "<code>MixinConfigs: com/razz/essentialpartnermod/mixins.json</code>"
				+ "<p><b>Grave:</b> konservu la solan malplenan linion ĉe la fino de la dosiero.</p>";
	}

	@Override
	public String mensajeTetraDeserializadorModeloEstatico() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro detektita en Tetra aŭ en unu el ĝiaj aldonaĵoj.</b>"
				+ "<p>La protokolo indikas, ke malsukcesis trovi malserialigilon por modeltipo uzata de <b>Tetra</b> aŭ iu el ĝiaj komplementoj.</p>"
				+ "<p><b>Rekomenditaj paŝoj:</b></p>" + "<ul>"
				+ "<li>Unue, forigu aŭ malaktivigu la <b>aldonaĵojn de Tetra</b> kaj provu denove.</li>"
				+ "<li>Se la eraro daŭras, provu forigi ankaŭ <b>Tetra</b>-n.</li>"
				+ "<li>Vi povas klopodi lokalizi aldonaĵojn rilatajn al Tetra en <b>DepMap</b>, kvankam ili ne ĉiam aperos tie.</li>"
				+ "</ul>"
				+ "<p>En kelkaj kazoj la problemo devenas de aldonaĵo, sed en aliaj ĝin kaŭzas mem <b>Tetra</b>.</p>";
	}

	@Override
	public String nombreTetraDeserializadorModeloEstatico() {
		return "Eraro pri malserialigo de modelo en Tetra";
	}

	@Override
	public String mensajeSimpleEmotesSetupAnimTail() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro detektita en Simple Emotes.</b>"
				+ "<p>La protokolo enhavas la ĉenon <b>$simpleemotes$setupAnimTAIL</b>, kiu rekte indikas la mod-on <b>Simple Emotes</b>.</p>"
				+ "<p><b>Rekomenditaj opcioj:</b></p>" + "<ul>"
				+ "<li>Forigu aŭ malaktivigu <b>Simple Emotes</b> kaj provu denove.</li>"
				+ "<li>Se vi uzas mod-ojn kiuj ŝanĝas animaciojn de la ludanto aŭ de la modelo, kontrolu eblajn malkongruojn kun <b>Simple Emotes</b>.</li>"
				+ "<li>Ĝisdatigu <b>Simple Emotes</b> kaj ajnan mod-on rilatan al animacioj al kongruaj versioj.</li>"
				+ "</ul>"
				+ "<p>Ĉi tiu eraro kutime indikas, ke <b>Simple Emotes</b> estas rekte implikita en la paneo.</p>";
	}

	@Override
	public String nombreSimpleEmotesSetupAnimTail() {
		return "Eraro en Simple Emotes";
	}

	@Override
	public String mensajeAdvertenciaSKLauncher() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "Averto pri SKLauncher.</b>"
				+ "<p>Dum la lastaj monatoj, oni observis plurajn kazojn de <b>korupto</b> kaj aliaj problemoj ligitaj al <b>SKLauncher</b>.</p>"
				+ "<p>Tio ne signifas, ke SKLauncher ĉiam estas la kaŭzo de la eraro, sed ĝi povas kontribui al la problemo.</p>"
				+ "<p><b>Signoj de ebla korupto:</b></p>" + "<ul>"
				+ "<li>La ludo fermiĝas tre frue dum la startado.</li>"
				+ "<li>La ludo ankaŭ kraŝas eĉ <b>sen instalitaj mod-oj</b>.</li>" + "</ul>"
				+ "<li>Se okazas iu ajn el tiuj kazoj, provu uzi <b>alian lanĉilon</b> por kontroli, ĉu la problemo malaperas.</li>"
				+ "</ul>" + "<p>Konsultu la liston de rekomenditaj lanĉiloj ĉi tie:</p>"
				+ "<p><a href='https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/docs/ingles/minecraft/Launchers.md'>Vidi dokumentaron pri lanĉiloj</a></p>";
	}

	@Override
	public String nombreAdvertenciaSKLauncher() {
		return "Averto: eblaj problemoj kun SKLauncher";
	}

	@Override
	public String guardTitulo() {
		return "CD Guard";
	}

	@Override
	public String guardBotonLateral() {
		return "Gardisto";
	}

	@Override
	public String guardEscanearTodo() {
		return "Skani servilojn kaj malican kodon";
	}

	@Override
	public String guardEscanearServidores() {
		return "Serĉi servilojn";
	}

	@Override
	public String guardEscanearMalware() {
		return "Serĉi malican kodon";
	}

	@Override
	public String guardTablaServidores() {
		return "Problemaj serviloj";
	}

	@Override
	public String guardTablaMalware() {
		return "Trovoj de malica kodo";
	}

	@Override
	public String guardColServidor() {
		return "Servilo";
	}

	@Override
	public String guardColDefinicion() {
		return "Difino";
	}

	@Override
	public String guardColMensaje() {
		return "Mesaĝo";
	}

	@Override
	public String guardColUbicacion() {
		return "Loko";
	}

	@Override
	public String guardColClase() {
		return "Klaso";
	}

	@Override
	public String guardColCfr() {
		return "CFR";
	}

	@Override
	public String guardCfr() {
		return "Malkompili";
	}

	@Override
	public String guardCfrTitulo() {
		return "Malkompilita kodo";
	}

	@Override
	public String guardDescripcion1() {
		return "Ĉi tiu ilo permesas serĉi problemajn servilojn kaj eblajn trovaĵojn de malica kodo en mod-oj.";
	}

	@Override
	public String guardDescripcion2() {
		return "Povas esti falsaj pozitivoj, precipe kiam aliaj difinoj aŭ skaniloj de malica kodo estas agresemaj.";
	}

	@Override
	public String guardDescripcion3() {
		return "La kontrolado de serviloj uzas eksterajn difinojn. Se vi ne elŝutis ilin, vi devos unue elŝuti ilin.";
	}

	@Override
	public String guardDescripcion4() {
		return "Se vi jam havas lokajn difinojn, la ilo permesos al vi decidi, ĉu vi volas reuzi ilin aŭ ĝisdatigi ilin.";
	}

	@Override
	public String guardDescripcion5() {
		return "En la tabelo de malica kodo, se klaso estas disponebla, vi povos malkompili ĝin per CFR por inspekti ĝin.";
	}

	@Override
	public String guardEstadoEscaneandoTodo() {
		return "Skanta servilojn kaj malican kodon...";
	}

	@Override
	public String guardEstadoEscaneandoServidores() {
		return "Serĉanta problemajn servilojn...";
	}

	@Override
	public String guardEstadoEscaneandoMalware() {
		return "Serĉanta malican kodon...";
	}

	@Override
	public String guardEstadoListo() {
		return "Preta";
	}

	@Override
	public String guardDefsNoEncontradasTitulo() {
		return "Difinoj ne trovitaj";
	}

	@Override
	public String guardDefsNoEncontradasMensaje() {
		return "Servilaj difinoj ne trovitaj. Ĉu vi volas elŝuti ilin nun?";
	}

	@Override
	public String guardDefsDescargar() {
		return "Elŝuti";
	}

	@Override
	public String guardDefsCancelar() {
		return "Nuligi";
	}

	@Override
	public String guardDefsActualizarTitulo() {
		return "Servilaj difinoj";
	}

	@Override
	public String guardDefsActualizarMensaje() {
		return "Lokaj difinoj jam ekzistas. Ĉu vi volas uzi ilin tiaj, kiaj ili estas, aŭ ĝisdatigi ilin?";
	}

	@Override
	public String guardDefsUsarLocales() {
		return "Uzi lokajn";
	}

	@Override
	public String guardDefsActualizar() {
		return "Ĝisdatigi";
	}

	@Override
	public String guardFuenteDefinicionesTLauncher() {
		return "Listo de TLauncher";
	}

	@Override
	public String guardErrorDescompilar() {
		return "Eraro dum malkompilado";
	}

	@Override
	public String guardColorPanel() {
		return "Koloro de panelo";
	}

	@Override
	public String guardColorTexto() {
		return "Koloro de teksto";
	}

	@Override
	public String guardColorTextoSecundario() {
		return "Koloro de duaranga teksto";
	}

	@Override
	public String guardColorTabla() {
		return "Koloro de tabeloj";
	}

	@Override
	public String guardColorSeleccion() {
		return "Koloro de selekto";
	}

	@Override
	public String guardColorSeleccionTexto() {
		return "Koloro de elektita teksto";
	}

	@Override
	public String texto_de_boton_compartir_instancia_modpack() {
		return "Kunhavigi instancon/mod-pakon";
	}

	@Override
	public String popup_compartir_instancia_modpack() {
		return "La funkcio por kunhavigi la instancon aŭ la mod-pakon ankoraŭ ne estas implementita.";
	}

	@Override
	public String colorBotonCompartirVerdeOscuro() {
		return "Koloro de la ĉefa kunhaviga butono";
	}

	@Override
	public String colorBotonCompartirVerdeClaro() {
		return "Koloro de la butono por kunhavigi ligilojn";
	}

	@Override
	public String colorTextoBotonesCompartir() {
		return "Koloro de la teksto de la kunhavigaj butonoj";
	}

	@Override
	public String compartirInstanciaTitulo() {
		return "Kunhavigi instancon";
	}

	@Override
	public String compartirInstanciaBotonLateral() {
		return "Kunhavigi instancon";
	}

	@Override
	public String compartirInstanciaFormato() {
		return "Formato";
	}

	@Override
	public String compartirInstanciaServicio() {
		return "Servico de alŝuto";
	}

	@Override
	public String compartirInstanciaBotonCompartir() {
		return "Paki kaj kunhavigi";
	}

	@Override
	public String compartirInstanciaBotonRefrescar() {
		return "Aktualigi";
	}

	@Override
	public String compartirInstanciaEstadoListo() {
		return "Preta";
	}

	@Override
	public String compartirInstanciaEstadoEmpaquetando() {
		return "Pakante selekton...";
	}

	@Override
	public String compartirInstanciaEstadoSubiendo() {
		return "Alŝutante dosieron...";
	}

	@Override
	public String compartirInstanciaEstadoError() {
		return "Eraro";
	}

	@Override
	public String compartirInstanciaCodigo() {
		return "Kodo";
	}

	@Override
	public String compartirInstanciaEnlace() {
		return "Ligilo";
	}

	@Override
	public String compartirInstanciaMantenerAbierto() {
		return "Vi devas teni la aplikaĵon malfermita por ke la transigo restu disponebla.";
	}

	@Override
	public String compartirInstanciaSinSeleccion() {
		return "Neniu dosierujo aŭ dosiero estas elektita.";
	}

	@Override
	public String compartirInstanciaFormatoNoSoportado() {
		return "Tiu formato ankoraŭ ne estas subtenata.";
	}

	@Override
	public String compartirInstanciaServicioNoDisponible() {
		return "La elektita servico ne estas disponebla.";
	}

	@Override
	public String compartirInstanciaSubidaCompleta() {
		return "Transigo sukcese komencita.";
	}

	@Override
	public String compartirInstanciaErrorSubir() {
		return "Ne eblis alŝuti la elektitan dosieron.";
	}

	@Override
	public String compartirInstanciaColorPanel() {
		return "Koloro de panelo";
	}

	@Override
	public String compartirInstanciaColorTexto() {
		return "Koloro de teksto";
	}

	@Override
	public String compartirInstanciaPolitica1() {
		return "Rekomenditaj tipoj: mods, configs, saves, worlds, datapacks, risurcpakoj kaj opciodosieroj. Evitu inkluzivi nenecesan privatan materialon.";
	}

	@Override
	public String compartirInstanciaPolitica2() {
		return "Etendaĵoj povas aldoni siajn proprajn alŝut-servicojn. La defaŭlte integritaj servicoj devas esti montritaj ĉi tie.";
	}

	@Override
	public String compartirInstanciaPolitica3() {
		return "wormhole.app: ĝis 5 GiB kiel normala alŝuto; inter 5 kaj 10 GiB postulas teni la sendanton malfermita. En la nuna projekta implemento, la fakta integrado ankoraŭ pendadas.";
	}

	@Override
	public String compartirInstanciaPolitica4() {
		return "limewire.com: celita kiel servico kun provizora reteno. Ankoraŭ ne subtenata de ĉi tiu implemento.";
	}

	@Override
	public String compartirInstanciaPolitica5() {
		return "bittorrent: plej sekura reĝimo ĉar ĝi estas rekta P2P-distribuo, sen centra gastigado. Ankoraŭ ne subtenata de ĉi tiu implemento.";
	}

	@Override
	public String compartirInstanciaPolitica6() {
		return "Defaŭlte, la plej oftaj dosierujoj kaj dosieroj de instanco estas elektitaj por faciligi teknikan subtenon.";
	}

	@Override
	public String compartirInstanciaPolitica7() {
		return "Se vi inkluzivas la internan dosierujon de " + Statics.nombre_cd.obtener()
				+ ", agordoj, protokoloj kaj helpaj datumoj ankaŭ vojaĝos, do vi povas malselekti ĝin se ne necese.";
	}

	@Override
	public String malware_fracturiser_detectado() {
		return "Ebla Fracturiser detektita. Indicoj:";
	}

	@Override
	public String malware_info_stealer_detectado() {
		return "Ebla ŝtelilo de informoj detektita. Indicoj:";
	}

	@Override
	public String malware_evidencia_clase_sospechosa() {
		return "Suspekta klaso:";
	}

	@Override
	public String malware_evidencia_archivo_sospechoso() {
		return "Suspekta dosiero:";
	}

	@Override
	public String malware_brightsdk_detectado() {
		return "Ebla Bright SDK detektita. Indicoj:";
	}

	@Override
	public String malware_evidencia_paquete_sospechoso() {
		return "Suspekta pako:";
	}

	@Override
	public String docsTituloVentana() {
		return "Legilo de dokumentoj";
	}

	@Override
	public String docsAyudaDeUso() {
		return "<b>Kiel uzi ĉi tiun legilon</b><br>"
				+ "Elektu lingvon malsupre por vidi la disponeblan dokumentaron en tiu lingvo.<br>"
				+ "En la maldekstra panelo vi povas navigi tra dosierujoj kaj dokumentoj.<br>"
				+ "Alklakante dokumenton, ĝia enhavo aperos dekstre.<br>"
				+ "Internaj ligiloj kun protokolo <b>docs://</b> malfermas aliajn dokumentojn ene de ĉi tiu sama legilo.";
	}

	@Override
	public String docsArbolTitulo() {
		return "Dokumentoj";
	}

	@Override
	public String docsVisorTitulo() {
		return "Enhavo";
	}

	@Override
	public String docsNoHayDocumentos() {
		return "Ne estas dokumentoj por ĉi tiu lingvo.";
	}

	@Override
	public String docsNoHayMarkdown() {
		return "Ne troviĝis Markdown-dosieroj en ĉi tiu lingvo.";
	}

	@Override
	public String docsDocumentoNoEncontrado() {
		return "La petita dokumento ne troviĝis.";
	}

	@Override
	public String docsErrorAlAbrirDocumento() {
		return "Eraro dum malfermo de la dokumento:";
	}

	@Override
	public String docsCargando() {
		return "Ŝargante dokumentojn...";
	}

	@Override
	public String docsImagenNoDisponible() {
		return "Ilustraĵo ne disponebla";
	}

	@Override
	public String colorPanelSecundario() {
		return "Koloro de duaranga panelo";
	}

	@Override
	public String colorTextoSuave() {
		return "Koloro de milda teksto";
	}

	@Override
	public String colorSeleccion() {
		return "Koloro de selekto";
	}

	@Override
	public String colorFondoDocumento() {
		return "Koloro de fono de dokumento";
	}

	@Override
	public String iaTituloVentana() {
		return "Artefarita Inteligento";
	}

	@Override
	public String iaTituloPrincipal() {
		return "Analizo per AI";
	}

	@Override
	public String iaDescripcionTitulo() {
		return "Agento por analizo de kraŝoj";
	}

	@Override
	public String iaDescripcionCuerpo() {
		return "Ĉi tiu ilo malfermas eksteran agenton, kiu povas helpi vin analizi kraŝojn, erarojn kaj protokolojn rilatajn al Minecraft.";
	}

	@Override
	public String iaDescripcionUso() {
		return "Por uzi ĉi tiun sistemon, malfermu la ligilon, ensalutu per Baidu-konto kaj poste uzu la agenton por kontroli vian kraŝraporton aŭ protokolojn.";
	}

	@Override
	public String iaAvisoCuentaBaidu() {
		return "Vi bezonos Baidu-konton por aliri la agenton.";
	}

	@Override
	public String iaCopiarEnlace() {
		return "Kopii ligilon";
	}

	@Override
	public String iaAbrirEnlace() {
		return "Malfermi ligilon";
	}

	@Override
	public String iaImagenNoDisponible() {
		return "Bildo ne disponebla";
	}

	@Override
	public String mensajeOculusIrisUnknownShaderVariable() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ebla eraro de ombroprogrametoj (shaders) kun Oculus aŭ Iris detektita.</b>"
				+ "<p>La protokolo enhavas kaj <b>kroppeb.stareval.resolver.ExpressionResolver.resolveExpressionInternal</b> "
				+ "kaj <b>java.lang.RuntimeException: Unknown variable:</b>.</p>"
				+ "<p>Ĉi tiu kombinaĵo kutime indikas problemon dum taksado de variablo ene de ombroprogrameto，"
				+ "ofte rilata al <b>Oculus</b>, <b>Iris</b>, aŭ la <b>ombroprogrameta pako</b> uzata.</p>"
				+ "<p><b>Rekomendita ordo de testado：</b></p>" + "<ul>"
				+ "<li>Unue，lanĉu la ludon <b>sen aktivigitaj ombroprogrametoj</b>.</li>"
				+ "<li>Se la problemo daŭras，provu lanĉi <b>sen Oculus aŭ Iris</b>.</li>"
				+ "<li>Ĝisdatigu <b>Oculus/Iris</b>, la <b>ombroprogrametan pakon</b> kaj la rilatajn grafikajn modojn.</li>"
				+ "<li>Se vi uzas aliajn rendorigajn aŭ grafikajn modojn，kontrolu nekompatibilecojn inter ili.</li>"
				+ "</ul>"
				+ "<p>En praktiko，ĉi tiu paneo kutime venas de la <b>ombroprogrameta pako</b> aŭ de ĝia interagado kun <b>Oculus/Iris</b>.</p>";
	}

	@Override
	public String nombreOculusIrisUnknownShaderVariable() {
		return "Ebla eraro de ombroprogrametoj kun Oculus/Iris";
	}

	@Override
	public String mensajeItemNoExiste(String itemFaltante, String namespace) {
		String itemHtml = itemFaltante == null || itemFaltante.isEmpty() ? "(nekonata)" : itemFaltante;
		String namespaceHtml = namespace == null || namespace.isEmpty() ? "(nekonata)" : namespace;

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Oni provis uzi eron, kiu ne ekzistas.</b>" + "<p>La protokolo enhavas la linion <b>Item: " + itemHtml
				+ " does not exist</b>.</p>"
				+ "<p>Ĝenerale, ĉi tio signifas, ke iu <b>datapack</b>, <b>mod</b> aŭ <b>agordo</b> "
				+ "referencas al ero, kiu ne ĉeestas en la ludo.</p>" + "<p><b>Kion kontroli：</b></p>" + "<ul>"
				+ "<li>Kontrolu, ĉu vi instalitis la mod-on, kiu devus provizi la eron <b>" + itemHtml + "</b>.</li>"
				+ "<li>Se jes, eble temas pri <b>malĝusta versio</b>, la ero estis ŝanĝita aŭ forigita, "
				+ "aŭ la mod-o havas problemon kaj estus bone forigi ĝin.</li>"
				+ "<li>Se vi ne havas tiun mod-on, provu <b>instali ĝin</b>.</li>" + "</ul>"
				+ "<p><b>Por scii, kiu mod-o aŭ datapack petas tiun eron：</b></p>" + "<ul>"
				+ "<li>Uzu la utilaĵon <b>grepr</b> en la flanka breto.</li>" + "<li><b>Ne</b> elektu dosierujon.</li>"
				+ "<li>Aktivigu la opcion <b>search in archives</b>.</li>"
				+ "<li>En la serĉteksto, tajpu la <b>namespace</b>, tio estas, la parton antaŭ la dupunktoj： " + "<b>"
				+ namespaceHtml + "</b>.</li>" + "</ul>"
				+ "<p>Tio kutime helpas trovi, kiu dosiero, mod-o aŭ datapack faras la nevalidan referencon.</p>";
	}

	@Override
	public String nombreItemNoExiste() {
		return "Referencita neekzistanta ero";
	}

	@Override
	public String mensajeCobblemonPinkanIslandsRhyhornModelo() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro de modelo detektita por Rhyhorn.</b>"
				+ "<p>La protokolo enhavas la linion <b>Unable to load model cobblemon:rhyhorn_male.geo for cobblemon:rhyhorn</b>.</p>"
				+ "<p>Kvankam la modelo uzas la nomspacon de <b>Cobblemon</b>, ĉi tiu linio kutime estas kaŭzita de la mod-o "
				+ "<b>Cobblemon: Pinkan Islands</b>, el kie devenas tiu <b>Rhyhorn</b>.</p>"
				+ "<p><b>Kion provi：</b></p>" + "<ul>"
				+ "<li>Forigu aŭ malaktivigu <b>Cobblemon: Pinkan Islands</b> kaj provu denove.</li>"
				+ "<li>Ĝisdatigu <b>Cobblemon</b> kaj <b>Cobblemon: Pinkan Islands</b> al versioj kongruaj inter si.</li>"
				+ "<li>Se la problemo komenciĝis post ĝisdatigo de unu el tiuj mod-oj, provu malsaman kombinaĵon de versioj.</li>"
				+ "</ul>" + "<p>Ĉi tiu paneo kutime indikas mankan, malbone registritan aŭ nekongruan modelon ene de "
				+ "<b>Cobblemon: Pinkan Islands</b>.</p>";
	}

	@Override
	public String nombreCobblemonPinkanIslandsRhyhornModelo() {
		return "Eraro de modelo de Rhyhorn en Cobblemon: Pinkan Islands";
	}

	@Override
	public String mensajeColdSweatInitDynamicTags() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro detektita en Cold Sweat.</b>"
				+ "<p>La protokolo enhavas indikojn kiel <b>$cold_sweat$onBuildStart</b>, "
				+ "<b>InitDynamicTagsEvent.fillTag</b> kaj <b>NullPointerException</b> kie "
				+ "la registro aperas kiel nula.</p>"
				+ "<p>Ĝenerale, ĉi tio indikas problemon de <b>Cold Sweat</b> dum konstruado aŭ plenigo de "
				+ "<b>dinamikaj etikedoj (dynamic tags)</b>, kutime pro nekongrueco, interna eraro de la mod-o "
				+ "aŭ konflikta kombinaĵo kun alia mod-o aŭ datapack.</p>" + "<p><b>Kion provi：</b></p>" + "<ul>"
				+ "<li>Forigu aŭ malaktivigu <b>Cold Sweat</b> kaj provu denove.</li>"
				+ "<li>Ĝisdatigu <b>Cold Sweat</b> al versio kongrua kun via versio de Minecraft kaj via ŝargilo (loader).</li>"
				+ "<li>Se vi uzas datapack-ojn aŭ mod-ojn kiuj ŝanĝas <b>etikedojn (tags)</b>, <b>biomojn</b>, <b>temperaturojn</b> aŭ rilatajn registrojn, kontrolu ilin ankaŭ.</li>"
				+ "<li>Se la eraro komenciĝis post ĝisdatigo de mod-oj, provu malsaman kombinaĵon de versioj.</li>"
				+ "</ul>" + "<p>En ĉi tiu okazo, <b>Cold Sweat</b> estas rekte implikita en la paneo.</p>";
	}

	@Override
	public String nombreColdSweatInitDynamicTags() {
		return "Eraro de Cold Sweat en dinamikaj etikedoj";
	}

	@Override
	public String mensajeClassCastExceptionGeneral(String lineaClassCast) {
		String detalle = lineaClassCast == null || lineaClassCast.isEmpty() ? ""
				: "<p><b>Linio detektita:</b></p><p><code>" + lineaClassCast + "</code></p>";

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "ClassCastException detektita.</b>"
				+ "<p>Ĉi tio signifas, ke klaso estis traktita kvazaŭ ĝi estus alia ne kongrua klaso aŭ interfaco.</p>"
				+ detalle + "<p>Ĉi tiu speco de eraro kutime estas kaŭzita de unu el ĉi tiuj situacioj:</p>" + "<ul>"
				+ "<li><b>Du ne kongruaj mod-oj</b> inter si.</li>"
				+ "<li><b>Mixins</b>, <b>transformers</b> aŭ patch-oj kiuj modifas klason kaj igas alian parton de la ludo atendi malsaman tipon.</li>"
				+ "<li>Aliaj mod-oj ĉeestantaj en la <b>stacktrace</b> kiuj kaŭzas la miscast.</li>" + "</ul>"
				+ "<p><b>Kion kontroli:</b></p>" + "<ul>"
				+ "<li>Rigardu la liniojn de la <b>stacktrace</b> rilatajn al ĉi tiu eraro.</li>"
				+ "<li>Prestu specialan atenton al nomoj de mod-oj aŭ klasoj kun la formato <b>$modid$algo</b>, ĉar ili kutime indikas implikitajn mod-ojn.</li>"
				+ "<li>Provu ĝisdatigi, forigi aŭ apartigi mod-ojn kiuj ŝajnas esti rilataj al la nevalida konverto.</li>"
				+ "</ul>" + "<p>Kvankam <b>ClassCastException</b> ne ĉiam estas mortiga, tre ofte ĝi ja estas.</p>";
	}

	@Override
	public String nombreClassCastExceptionGeneral() {
		return "ClassCastException detektita";
	}

	@Override
	public String mensajeValkyrienSkiesTournamentLithiumPoiInjection() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ebla nekongrueco inter Valkyrien Skies Tournament kaj Lithium/Radium detektita.</b>"
				+ "<p>La protokolo enhavas <b>InvalidInjectionException</b> kie aperas mixin de "
				+ "<b>Lithium</b> pri <b>POI</b> kune kun <b>valkyrienskies-common.mixins.json:feature.poi.MixinPOIManager</b>.</p>"
				+ "<p>Ĉi tiu problemo kutime okazas kiam oni uzas <b>malnovan version de Lithium</b> aŭ "
				+ "<b>fork-on bazitan sur malnova Lithium</b>, kiel <b>Radium Reforged</b>, kune kun "
				+ "<b>VS Tournament</b>.</p>" + "<p><b>Kion provi：</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu <b>Lithium</b> al pli nova kaj kongrua versio.</li>"
				+ "<li>Se vi estas en <b>Forge/NeoForge</b> kaj uzas <b>Radium Reforged</b> aŭ alian malnovan fork-on, forigu ĝin.</li>"
				+ "<li>Anstataŭe, provu <b>Harium</b>, kiu estas moderna fork-o de Radium sinkronigita kun lastatempaj plibonigoj de Lithium.</li>"
				+ "<li>Se la problemo komenciĝis post ĝisdatigo de mod-oj, kontrolu la precizan kombinaĵon inter <b>VS Tournament</b> kaj via mod-o por optimumigo de AI/POI.</li>"
				+ "</ul>"
				+ "<p>En praktiko, ĉi tiu paneo kutime venas de malnova realigo de <b>Lithium/Radium</b> kiu ne bone kongruas kun <b>VS Tournament</b>.</p>";
	}

	@Override
	public String nombreValkyrienSkiesTournamentLithiumPoiInjection() {
		return "Nekongrueco de VS Tournament kun Lithium/Radium";
	}

	@Override
	public String mensajeVSTournamentVSConfigClassNoExiste() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ŝajnas, ke VS Tournament estas tro malnova por via versio de Valkyrien Skies.</b>"
				+ "<p>La protokolo enhavas <b>NoClassDefFoundError</b> por "
				+ "<b>org/valkyrienskies/core/impl/config/VSConfigClass</b> kaj ankaŭ linion de "
				+ "<b>org.valkyrienskies.tournament.TournamentMod.init(...)</b>.</p>"
				+ "<p>Tio kutime signifas, ke vi havas <b>malnovan version de VS Tournament</b>, kiu provas "
				+ "uzi malnovajn internajn klasojn de <b>Valkyrien Skies</b>, kiuj ne plu ekzistas.</p>"
				+ "<p><b>Kion fari：</b></p>" + "<ul>" + "<li>Forigu la malnovan <b>VS Tournament</b>.</li>"
				+ "<li>Anstataŭe, uzu <b>VS Tournament Reforged</b>.</li>"
				+ "<li>Kontrolu ankaŭ, ĉu la versio de <b>Valkyrien Skies</b> kongruas kun la versio subtenata de la aldonaĵo.</li>"
				+ "</ul>"
				+ "<p>La rekomendo ŝanĝi al <b>VS Tournament Reforged</b> kongruas kun la aktuala stato de la projekto： "
				+ "la origina versio de Tournament daŭre estas listigita kiel malnova mod-o por 1.18.2, dum "
				+ "<b>VS Tournament Reforged</b> estas publikigita aparte kaj nuntempe anoncas subtenon por Valkyrien "
				+ "2.4.9+ en Forge 1.20.1.</p>";
	}

	@Override
	public String nombreVSTournamentVSConfigClassNoExiste() {
		return "Malnova VS Tournament nekongrua kun Valkyrien Skies";
	}

	public String curseForgeClaveApiMundial() {
		return "Tutmonda API-ŝlosilo de CurseForge";
	}

	public String curseForgeEndpoint() {
		return "Finpunkto de CurseForge";
	}

	public String tlmodsEndpoint() {
		return "Finpunkto de TLMods";
	}

	public String minecraftStorageEndpoint() {
		return "Finpunkto de MinecraftStorage";
	}

	public String autoBackupActivado() {
		return "Aŭtomata rezervo aktivigita";
	}

	public String autoBackupFrecuencia() {
		return "Frekvenco de aŭtomata rezervo";
	}

	public String autoBackupDiasConservar() {
		return "Tagoj por konservi aŭtomatajn rezervojn";
	}

	public String autoBackupTamanoMaximoMB() {
		return "Maksimuma grandeco de aŭtomataj rezervoj (MB)";
	}

	public String actualizadorModsTitulo() {
		return "Ĝisdatigilo de mod-oj";
	}

	public String actualizadorModsBotonSidebar() {
		return "Ĝisdatigilo";
	}

	public String actualizadorModsDescripcion() {
		return "Serĉas haveblajn ĝisdatigojn por la mod-oj de la mod-pako. Vi povas ĝisdatigi ĉiujn aŭ aplikigi individuajn ĝisdatigojn.";
	}

	public String actualizadorModsBotonEscanear() {
		return "Serĉi ĝisdatigojn";
	}

	public String actualizadorModsBotonActualizarTodo() {
		return "Ĝisdatigi ĉiujn";
	}

	public String actualizadorModsBotonActualizarUno() {
		return "Ĝisdatigi";
	}

	public String actualizadorModsEstadoListo() {
		return "Preta";
	}

	public String actualizadorModsEstadoEscaneando() {
		return "Serĉante ĝisdatigojn...";
	}

	public String actualizadorModsEstadoActualizando() {
		return "Ĝisdatigante...";
	}

	public String actualizadorModsEstadoSinActualizaciones() {
		return "Neniu ĝisdatigo havebla.";
	}

	public String actualizadorModsEstadoEncontradas(int n) {
		return "Trovitaj ĝisdatigoj: " + n;
	}

	public String actualizadorModsEstadoActualizadas(int n) {
		return "Aplikigitaj ĝisdatigoj: " + n;
	}

	public String actualizadorModsEstadoError() {
		return "Eraro dum ĝisdatigo.";
	}

	public String actualizadorModsSinSeleccion() {
		return "Neniu ĝisdatigo elektita.";
	}

	public String actualizadorModsColumnaMod() {
		return "Mod-o";
	}

	public String actualizadorModsColumnaActual() {
		return "Nuna";
	}

	public String actualizadorModsColumnaNueva() {
		return "Nova";
	}

	public String actualizadorModsColumnaFuente() {
		return "Fonto";
	}

	public String actualizadorModsColumnaLoader() {
		return "Ŝargilo";
	}

	public String actualizadorModsColumnaRuta() {
		return "Vojo";
	}

	public String actualizadorModsColumnaAccion() {
		return "Ago";
	}

	public String actualizadorModsColorFondo() {
		return "Ĝisdatigilo: fono";
	}

	public String actualizadorModsColorPanel() {
		return "Ĝisdatigilo: panelo";
	}

	public String actualizadorModsColorTexto() {
		return "Ĝisdatigilo: teksto";
	}

	public String actualizadorModsColorTextoSuave() {
		return "Ĝisdatigilo: milda teksto";
	}

	public String actualizadorModsColorBoton() {
		return "Ĝisdatigilo: butono";
	}

	public String actualizadorModsColorBotonTexto() {
		return "Ĝisdatigilo: butonteksto";
	}

	public String actualizadorModsColorTabla() {
		return "Ĝisdatigilo: tabelo";
	}

	public String actualizadorModsColorSeleccion() {
		return "Ĝisdatigilo: elekto";
	}

	public String importadorYumeiriTeExtraniamos() {
		return "Ni sopiras vin, Yumeiri Reyu.";
	}

	public String importadorColorFondo() {
		return "Importilo: fono";
	}

	public String importadorColorPanel() {
		return "Importilo: panelo";
	}

	public String importadorColorTexto() {
		return "Importilo: teksto";
	}

	public String importadorColorTextoSuave() {
		return "Importilo: milda teksto";
	}

	public String importadorColorBoton() {
		return "Importilo: butono";
	}

	public String importadorColorBotonTexto() {
		return "Importilo: butonteksto";
	}

	public String importadorColorBorde() {
		return "Importilo: bordero";
	}

	public String importadorConflictoTitulo() {
		return "Konflikto dum importo";
	}

	public String importadorConflictoMensaje() {
		return "Dosiero jam ekzistas en la celo.";
	}

	public String importadorRuta() {
		return "Vojo";
	}

	public String importadorArchivoExistente() {
		return "Ekzistanta dosiero";
	}

	public String importadorArchivoNuevo() {
		return "Importita dosiero";
	}

	public String importadorTamano() {
		return "Grandeco";
	}

	public String importadorFecha() {
		return "Lasta modifo";
	}

	public String importadorInfoMod() {
		return "Informoj pri la mod-o";
	}

	public String importadorModImportadoMasNuevo() {
		return "La importita mod-o ŝajnas esti pli nova.";
	}

	public String importadorModImportadoMasViejo() {
		return "La importita mod-o ŝajnas esti pli malnova.";
	}

	public String importadorBotonReemplazar() {
		return "Anstataŭigi";
	}

	public String importadorBotonSaltar() {
		return "Preterpasi";
	}

	public String importadorBotonRenombrar() {
		return "Alinomi novan";
	}

	public String importadorModpackTitulo() {
		return "Importi mod-pakon";
	}

	public String importadorModpackBotonSidebar() {
		return "Importi";
	}

	public String importadorModpackDescripcion() {
		return "Importu mod-pakon al la nuna instanco. Vi povas treni dosieron .zip, .mrpack aŭ alian subtenatan formaton, aŭ elekti ĝin mane.";
	}

	public String importadorModpackFormato() {
		return "Formato";
	}

	public String importadorModpackArrastraArchivo() {
		return "Trenu vian mod-pakon ĉi tien aŭ elektu dosieron";
	}

	public String importadorModpackBotonSeleccionar() {
		return "Elekti dosieron";
	}

	public String importadorModpackBotonImportar() {
		return "Importi";
	}

	public String importadorModpackSeleccionarArchivo() {
		return "Elekti mod-pakon";
	}

	public String importadorModpackEstadoListo() {
		return "Preta";
	}

	public String importadorModpackEstadoImportando() {
		return "Importante...";
	}

	public String importadorModpackEstadoError() {
		return "Eraro dum importo.";
	}

	public String importadorModpackSinArchivo() {
		return "Unue elektu dosieron de mod-pako.";
	}

	public String importadorModpackFormatoNoSoportado() {
		return "Ĉi tiu formato ne subtenas importon.";
	}

	public String importadorModpackResultado(int copiados, int reemplazados, int saltados, int renombrados,
			int errores) {
		return "Importo finita.\nKopiitaj: " + copiados + "\nAnstataŭigitaj: " + reemplazados + "\nPreterpasitaj: "
				+ saltados + "\nAlinomitaj: " + renombrados + "\nEraroj: " + errores;
	}

	public String importadorModpackColorFondo() {
		return "Importilo de mod-pakoj: fono";
	}

	public String importadorModpackColorPanel() {
		return "Importilo de mod-pakoj: panelo";
	}

	public String importadorModpackColorTexto() {
		return "Importilo de mod-pakoj: teksto";
	}

	public String importadorModpackColorTextoSuave() {
		return "Importilo de mod-pakoj: milda teksto";
	}

	public String importadorModpackColorBoton() {
		return "Importilo de mod-pakoj: butono";
	}

	public String importadorModpackColorBotonTexto() {
		return "Importilo de mod-pakoj: butonteksto";
	}

	public String importadorModpackColorDrop() {
		return "Importilo de mod-pakoj: zono por trenado";
	}

	public String importadorModpackColorBorde() {
		return "Importilo de mod-pakoj: bordero";
	}

	public String jgitTituloIzzy() {
		return "Git-Centro de Izzy";
	}

	public String jgitRetratoIzzy() {
		return "Izzy";
	}

	public String jgitNoHayRetratoIzzy() {
		return "Ne estas portreto de Izzy";
	}

	public String jgitSeccionInstalacion() {
		return "Instalo de JGit";
	}

	public String jgitAbrirCarpetaInstalacion() {
		return "Malfermi dosierujon de instalo";
	}

	public String jgitAbrirPaginaDescarga() {
		return "Malfermi paĝon de JGit";
	}

	public String jgitSeccionRepositorio() {
		return "Loka deponejo";
	}

	public String jgitCrearRepositorioLocal() {
		return "Krei Git-deponejon ĉi tie";
	}

	public String jgitCommitManual() {
		return "Mana Commit";
	}

	public String jgitSeccionRemote() {
		return "Fora deponejo";
	}

	public String jgitForgeManual() {
		return "Mana";
	}

	public String jgitForgePersonalizado() {
		return "Persona Forge";
	}

	public String jgitEstablecerRemoteManual() {
		return "Agordi manan foran deponejon";
	}

	public String jgitCrearRemoteConAPI() {
		return "Krei foran deponejon per API";
	}

	public String jgitPushManual() {
		return "Mana Push";
	}

	public String jgitSeccionAutomaticos() {
		return "Aŭtomatigo";
	}

	public String jgitAutoCommitDespuesBackup() {
		return "Aŭtomata Commit post sekurkopio";
	}

	public String jgitAutoPushDespuesCommit() {
		return "Aŭtomata Push post Commit";
	}

	public String jgitSeccionHerramientas() {
		return "Iloj";
	}

	public String jgitAbrirGuiSwing() {
		return "Malfermi Swing-vidilon de JGit";
	}

	public String jgitEstado() {
		return "Stato";
	}

	public String jgitClasspath() {
		return "JGit en classpath";
	}

	public String jgitTodosLosArtefactos() {
		return "Ĉiuj artefaktoj de JGit";
	}

	public String jgitRepositorio() {
		return "Deponejo";
	}

	public String jgitRemote() {
		return "Fora";
	}

	public String jgitCarpetaActual() {
		return "Nuna dosierujo";
	}

	public String jgitNoSePudoCrearRepo() {
		return "Ne eblis krei la deponejon.";
	}

	public String jgitEscribaRemote() {
		return "Enigu la URL de la fora deponejo:";
	}

	public String jgitNoSePudoGuardarRemote() {
		return "Ne eblis konservi la foran deponejon.";
	}

	public String jgitApiForgeAunNoImplementada() {
		return "La API de forge ankoraŭ ne estas implementita.";
	}

	public String jgitNoHayCambiosOError() {
		return "Ne estas ŝanĝoj por Commit aŭ okazis eraro.";
	}

	public String jgitNoSePudoPush() {
		return "Ne eblis fari Push.";
	}

	public String jgitTituloVentanaSwing() {
		return "Git-vidilo";
	}

	public String jgitNoHayRepositorio() {
		return "Ne estas Git-deponejo en ĉi tiu dosierujo.";
	}

	public String jgitArchivosModificados() {
		return "Modifitaj dosieroj";
	}

	public String jgitArchivosNuevos() {
		return "Novaj dosieroj";
	}

	public String jgitUltimosCommits() {
		return "Lastaj Commits";
	}

	public String jgitError() {
		return "Eraro de JGit";
	}

	public String si() {
		return "Jes";
	}

	public String no() {
		return "Ne";
	}

	public String jgitDescargarDependenciasFaltantes() {
		return "Elŝuti mankajn dependecojn";
	}

	public String jgitNoFaltanDependencias() {
		return "Ne mankas dependecoj de JGit.";
	}

	public String jgitConfirmarDescargaDependencias(int cantidad) {
		return "Mankas " + cantidad + " dependecoj de JGit. Ĉu vi volas elŝuti ilin de Maven Central?";
	}

	public String jgitDependenciasDescargadas(int cantidad) {
		return "Elŝutitaj dependecoj: " + cantidad;
	}

	public String jgitErroresDescarga() {
		return "Eraroj dum elŝutado";
	}

	public String jgitReiniciarParaCargarClasspath() {
		return "Restartigu " + Statics.nombre_cd.obtener() + " por ke la novaj JAR-oj eniru la classpath-on.";
	}

	public String jgitArtefactosFaltantes() {
		return "Mankaj artefaktoj";
	}

	public String jgitArtefactosFaltantesClasspath() {
		return "Mankaj artefaktoj en classpath";
	}

	public String jgitArtefactosFaltantesCarpeta() {
		return "Mankaj artefaktoj en la dosierujo de instalo";
	}

	public String jgitDependenciasEnCarpeta() {
		return "Dependecoj instalitaj en dosierujo";
	}

	public String jgitForgeNoSeleccionada() {
		return "Neniu forge elektita.";
	}

	public String jgitForgeNoRegistrada(String id) {
		return "La forge ne estas registrita: " + id;
	}

	public String jgitEscribaUrlForge() {
		return "URL de la forge:";
	}

	public String jgitEscribaNombreRepositorio() {
		return "Nomo de la deponejo:";
	}

	public String jgitEscribaDescripcionRepositorio() {
		return "Priskribo de la deponejo:";
	}

	public String jgitEscribaNamespaceOpcional() {
		return "Laŭvola namespace:";
	}

	public String jgitEscribaTokenForge() {
		return "API-ĵetono de la forge:";
	}

	public String jgitErrorCrearRemote() {
		return "Eraro kreante remote";
	}

	@Override
	public String mensajeControlifyRemoveReloadingScreen() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Nekongrueco detektita inter Controlify kaj Remove Reloading Screen.</b>"
				+ "<p>La protokolo enhavas la liniojn <b>Attempted to fetch default config before DefaultConfigManager was ready!</b> "
				+ "kaj <b>$rrls$init</b>, kio kutime indikas konfliktion inter <b>Controlify</b> kaj "
				+ "<b>Remove Reloading Screen</b>.</p>"
				+ "<p><b>Probabla kaŭzo:</b> Remove Reloading Screen modifas partojn de la ŝarga ekrano aŭ la ŝarga procezo, "
				+ "dum Controlify provas inicialigi sian agordon antaŭ ol la sistemo estas plene preta.</p>"
				+ "<p><b>Rekomenditaj ebloj:</b></p>" + "<ul>" + "<li>Forigu <b>Remove Reloading Screen</b>.</li>"
				+ "<li>Aŭ ĝisdatigu <b>Controlify</b> kaj <b>Remove Reloading Screen</b> se novaj versioj haveblas.</li>"
				+ "<li>Se la problemo daŭras, tenu <b>Controlify</b> kaj forigu ajnan mod-on, kiu modifas la ŝargan ekranon.</li>"
				+ "</ul>" + "<p>Mod-oj, kiuj modifas la ŝargan ekranon, ofte kaŭzas nekongruecojn kun aliaj mod-oj, "
				+ "kaj kutime ofertas malmultan praktikan utilon kompare kun la problemoj, kiujn ili povas kaŭzi.</p>";
	}

	@Override
	public String nombreControlifyRemoveReloadingScreen() {
		return "Nekongrueco: Controlify vs Remove Reloading Screen";
	}

	@Override
	public String mensajeBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ebla problemo kun Biomes O' Plenty kaj personaj likvaĵoj.</b>"
				+ "<p>La protokolo enhavas la eraron <b>class org.joml.Vector4f cannot be cast to class "
				+ "net.minecraft.client.renderer.fog.FogData</b> kune kun referenco al <b>Biomes O' Plenty</b>.</p>"
				+ "<p>Ĉi tio eble rilatas al <b>Biomes O' Plenty</b>, precipe pri biomoj, nebulo "
				+ "aŭ personaj likvaĵoj. Tamen, ne estas tute certe, ke Biomes O' Plenty estas la sola kaŭzo.</p>"
				+ "<p><b>Rekomenditaj ebloj:</b></p>" + "<ul>"
				+ "<li>Provu redakti la datumojn de la ludanto por movi lin al alia loko en la mondo.</li>"
				+ "<li>Provu ŝargi la mondon sen <b>Biomes O' Plenty</b>.</li>"
				+ "<li>Se la mondo ŝargas post movi la ludanton, la problemo verŝajne okazas en specifa zono, "
				+ "specifa biomo aŭ proksima persona likvaĵo.</li>"
				+ "<li>Vi ankaŭ povas provi ĝisdatigi <b>Biomes O' Plenty</b> kaj la mod-ojn rilatajn al rendorado, nebulo, "
				+ "ombroprogrametoj (shaders) aŭ dimensioj.</li>" + "</ul>"
				+ "<li>Se forigi Biomes O' Plenty permesas startigi la ludon, kontrolu ĉu la ludanto estis ene aŭ proksime de biomo "
				+ "aŭ fluido aldonita de tiu mod-o.</p>";
	}

	@Override
	public String nombreBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "Ebla problemo: Biomes O' Plenty kaj FogData";
	}

	@Override
	public String mensajeKotlinReflectionInternalErrorVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Interna eraro de reflekto de Kotlin detektita.</b>"
				+ "<p>La protokolo enhavas <b>kotlin.reflect.jvm.internal.KotlinReflectionInternalError</b> kun mesaĝo simila al "
				+ "<b>Property 'none' not resolved</b>.</p>"
				+ "<p>Ĉi tiu speco de eraro estas ofta kun certaj versioj de <b>Fabric Language Kotlin</b> / <b>Kotlin</b>. "
				+ "En ĉi tiu okazo aperas klaso de <b>Inventory Profiles Next</b>, sed la sama problemo ankaŭ povas okazi "
				+ "kun aliaj mod-oj, kiuj uzas Kotlin.</p>" + "<p><b>Rekomenditaj ebloj:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu <b>Fabric Language Kotlin</b> al versio <b>2.3.40</b>, se disponebla por via versio de Minecraft.</li>"
				+ "<li>Se ĝisdatigo ne funkcias, provu malaltigi <b>Fabric Language Kotlin</b> al versio <b>2.3.10</b>.</li>"
				+ "<li>Ĝisdatigu ankaŭ <b>Inventory Profiles Next</b> se la protokolo mencias klasojn de tiu mod-o.</li>"
				+ "<li>Se la eraro aperas kun alia mod-o, kontrolu ĉu tiu mod-o dependas de Kotlin kaj provu ŝanĝi la version de "
				+ "<b>Fabric Language Kotlin</b>.</li>" + "</ul>" + "<p>Rilata teknika referenco: "
				+ "<a href='https://github.com/FabricMC/fabric-language-kotlin/issues/183'>Problemo #183 de Fabric Language Kotlin</a>.</p>";
	}

	@Override
	public String nombreKotlinReflectionInternalErrorVersion() {
		return "Eraro de Kotlin: interna reflekto";
	}

	public String tituloEscanerMCreator() {
		return "Skaniilo MCreator";
	}

	public String escanerMCreatorEscaneandoMods() {
		return "Scanante mod-ojn...";
	}

	public String escanerMCreatorPorFavorEspera() {
		return "Bonvolu atendi.";
	}

	public String escanerMCreatorResultadosAnalisis() {
		return "Rezultoj de analizo MCreator:";
	}

	public String escanerMCreatorNoSeEncontraronMods() {
		return "Neniuj mod-oj de MCreator trovitaj.";
	}

	public String escanerMCreatorEscaneoCompletado() {
		return "Scanado kompletigita.";
	}

	public String escanerMCreatorErrorDuranteEscaneo() {
		return "Eraro dum scanado:";
	}

	public String escanerMCreatorCargando() {
		return "Ŝargante...";
	}

	public String escanerMCreatorCompletado() {
		return "Kompletigita";
	}

	public String escanerMCreatorError() {
		return "Eraro";
	}

	// Esperanto (Esperanto)
	@Override
	public String textoNormal() {
		return "Normala teksto";
	}

	@Override
	public String noSeEncontroConsolaParaArchivo() {
		return "Ne troviĝis konzolo por la dosiero: ";
	}

	@Override
	public String lineaSeleccionadaEnLectador() {
		return "elektita linio en legilo: ";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeMotionBlurBufferCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ebla problemo kun Motion Blur.</b>"
				+ "<p>La protokolo enhavas referencon al <b>net.natural.motionblur.shader.FrameBlendingManager.writeBlendParamsUBO</b> "
				+ "kaj ankaŭ la eraron <b>java.lang.IllegalStateException: Buffer already closed</b>.</p>"
				+ "<p>Ĉi tiuj linioj povas aperi apartigitaj en la protokolo, sed kune ili kutime indikas, ke la problemo rilatas "
				+ "al la mod <b>Motion Blur</b> aŭ al ĝia traktado de grafikaj shader/buffer.</p>"
				+ "<p><b>Rekomenditaj opcioj:</b></p>" + "<ul>"
				+ "<li>Provu startigi la ludon sen <b>Motion Blur</b>.</li>"
				+ "<li>Se la ludo startas ĝuste sen tiu mod, tenu ĝin malinstalita aŭ serĉu pli novan version.</li>"
				+ "<li>Vi ankaŭ povas provi sen shaders aŭ aliaj renderigaj modoj se la problemo daŭras.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreMotionBlurBufferCerrado() {
		return "Ebla problemo: Motion Blur";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeGeneratorAcceleratorOwoVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ebla konflikto kun Generator Accelerator.</b>"
				+ "<p>La protokolo enhavas diferencon inter subskriboj <b>Found</b> kaj <b>Available</b>, kune kun klasoj de "
				+ "<b>Generator Accelerator</b>, ekzemple <b>dev/sixik/generator_accelerator/common/features/FastTarget</b>.</p>"
				+ "<p>Ĉi tiu eraro verŝajne estas kaŭzata de <b>Generator Accelerator</b>. Ĝi ankaŭ povas esti rilata "
				+ "al nekompatibleco inter tiu mod kaj certaj versioj de <b>owo-lib</b>.</p>"
				+ "<p><b>Rekomenditaj opcioj:</b></p>" + "<ul>"
				+ "<li>Provu startigi la ludon sen <b>Generator Accelerator</b>.</li>"
				+ "<li>Se la ludo startas ĝuste, tenu tiun mod malinstalita aŭ serĉu alian version.</li>"
				+ "<li>Provu ĝisdatigi aŭ ŝanĝi la version de <b>owo-lib</b>, precipe se aliaj modoj ankaŭ dependas de owo.</li>"
				+ "<li>Kontrolu, ke <b>Generator Accelerator</b>, <b>owo-lib</b>, la ŝargilo kaj la versio de Minecraft estas interkompatibleblaj.</li>"
				+ "</ul>"
				+ "<p>La plej probabla kaŭzo estas, ke Generator Accelerator provas apliki modifon kun subskribo "
				+ "kiu ne kongruas kun la nuna versio de klaso aŭ dependeco.</p>";
	}

	@Override
	public String nombreGeneratorAcceleratorOwoVersion() {
		return "Ebla konflikto: Generator Accelerator kaj owo-lib";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeFabricRenderingApiFaltaIndium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Mankas renderer kongrua kun Fabric Rendering API.</b>"
				+ "<p>La protokolo enhavas eraron kie <b>RendererAccess.getRenderer()</b> redonas <b>null</b>, "
				+ "kaŭzante malsukceson kiam oni provas uzi <b>Renderer.materialFinder()</b>.</p>"
				+ "<p>Ĉi tiu problemo kutime okazas kiam <b>Fabric Rendering API</b> ne estas disponebla ĝuste. "
				+ "Komuna kaŭzo estas uzi <b>Sodium</b>, precipe malnovajn versiojn kiuj anstataŭigas aŭ malaktivigas partojn "
				+ "de la renderiga sistemo atendata de aliaj modoj.</p>" + "<p><b>Rekomendita solvo:</b></p>" + "<ul>"
				+ "<li>Instalu la modon <b>Indium</b>.</li>"
				+ "<li>Certigu, ke <b>Indium</b> estu kongrua kun via versio de <b>Sodium</b>, Fabric Loader kaj Minecraft.</li>"
				+ "<li>Se vi jam havas Indium instalita, ĝisdatigu <b>Sodium</b>, <b>Indium</b> kaj <b>Fabric API</b>.</li>"
				+ "<li>Se la problemo daŭras, provu provizore sen Sodium por konfirmi, ke la eraro rilatas al la renderer.</li>"
				+ "</ul>"
				+ "<p>Indium kutime restarigas la kongruecon kun Fabric Rendering API por modoj, kiuj dependas de tiu sistemo "
				+ "dum Sodium estas instalita.</p>";
	}

	@Override
	public String nombreFabricRenderingApiFaltaIndium() {
		return "Mankas Indium / Fabric Rendering API";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeEntradaDuplicadaIdModerno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Duobla enigo detektita en registro de Minecraft.</b>"
				+ "<p>La protokolo enhavas eraron similan al <b>Duplicate entry on id</b>, ekzemple "
				+ "<b>current=maroon, previous=mint</b>.</p>"
				+ "<p>En modernaj versioj de Minecraft, ĉi tiu tipo de eraro kutime okazas kiam du modoj provas registri "
				+ "malsamajn enigojn uzante la saman internan ID.</p>" + "<p><b>Rekomenditaj opcioj:</b></p>" + "<ul>"
				+ "<li>Forigu unu el la modoj, kiuj registras la duoblan enigon.</li>"
				+ "<li>Se vi rekonas la nomojn menciitajn en la eraro, kontrolu, kiu mod aldonas tiujn enigojn kaj provu sen tiu mod.</li>"
				+ "<li>Se vi ne rekonas la nomojn, uzu la utilaĵon <b>grepr</b> en la flankobreto.</li>"
				+ "<li>En <b>grepr</b>, aktivigu serĉon ene de kunpremitaj dosieroj <b>.jar</b>, <b>.zip</b> kaj <b>.fpm</b>.</li>"
				+ "<li>Aktivigu ankaŭ serĉon en <b>dumaj dosieroj</b>, ĉar kelkaj nomoj aŭ ID povas esti ene de kompilitaj klasoj.</li>"
				+ "</ul>"
				+ "<li>Serĉu la valorojn menciitajn en la eraro, kiel <b>maroon</b> aŭ <b>mint</b>, por trovi, kiu mod enhavas ilin.</li>";
	}

	@Override
	public String nombreEntradaDuplicadaIdModerno() {
		return "Duobla enigo en mod-ID";
	}

	// Esperanto (Esperanto)
	@Override
	public String nombreOpenGLMemoriaInsuficiente() {
		return "OpenGL – nesufiĉa videomemoro";
	}

	@Override
	public String mensajeOpenGLMemoriaInsuficiente() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft generis OpenGL-eraron pro manko de grafika memoro.</b>" + "<p>La ludo ĵetis:</p>"
				+ "<code>GL_OUT_OF_MEMORY</code>"
				+ "<p>Ĉi tio kutime signifas, ke la grafika karto aŭ la sistemo ne povis rezervi sufiĉe da memoro por teksturoj, ŝadiloj, modeloj, bufroj aŭ vidaj efikoj.</p>"
				+ "<p><b>Komunaj kaŭzoj:</b></p>" + "<ul>" + "<li>Tro pezaj ŝadiloj (Shaders).</li>"
				+ "<li>Altrezoluciaj resursaj pakoj.</li>" + "<li>Tro multaj vidaj aŭ renderigaj modoj.</li>"
				+ "<li>Tro alta renderiga distanco.</li>" + "<li>Malmulte disponebla VRAM.</li>"
				+ "<li>Malaktualaj aŭ nestabilaj grafikaj peliloj.</li>" + "</ul>" + "<p><b>Rekomendita solvo:</b></p>"
				+ "<ul>" + "<li>Provizore malaktivigu ŝadilojn.</li>"
				+ "<li>Uzu resursajn pakojn kun pli malalta rezolucio.</li>"
				+ "<li>Malaltigu la renderigan kaj simuladan distancon.</li>"
				+ "<li>Malaltigu grafikan kvaliton, ombrojn, partiklojn kaj mipmapojn.</li>"
				+ "<li>Ĝisdatigu la pelilojn de la grafika karto.</li>"
				+ "<li>Fermu aliajn programojn, kiuj uzas GPU aŭ multan memoron.</li>" + "</ul>"
				+ "<li>Se la eraro komenciĝis post instali ŝadilon, teksturpakon aŭ vidan modon, plej verŝajne tio estas la kaŭzanto.</li>";
	}

	// Esperanto (Esperanto)
	@Override
	public String nombreErrorVerificacionBytecode() {
		return "VerifyError – nevalida bytecode aŭ mixin";
	}

	@Override
	public String mensajeErrorVerificacionBytecode(String ubicacion, String razon, String claseSospechosa) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft trovis eraron de kontrolo de bytecode.</b>"
				+ "<p>Ĉi tiu problemo kutime okazas kiam manipulado de bytecode, transformilo aŭ mixin malsukcesis.</p>"
				+ "<p>La ludo ĵetis:</p>" + "<code>java.lang.VerifyError</code>"
				+ (ubicacion.length() > 0 ? "<p><b>Loko:</b></p><code>" + ubicacion + "</code>" : "")
				+ (razon.length() > 0 ? "<p><b>Kialo:</b></p><code>" + razon + "</code>" : "")
				+ "<p><b>Kion serĉi:</b></p>" + "<ul>" + "<li>Serĉu en la loko de la eraro.</li>"
				+ "<li>Serĉu la tipon menciitan en <code>Reason</code>.</li>"
				+ "<li>Kontrolu la stakan spuron por suspektindaj klasoj de modoj.</li>"
				+ "<li>Serĉu nomojn de klasoj de modoj ĉirkaŭ la eraro por akiri ideojn.</li>" + "</ul>"
				+ "<p><b>Rekomendita uzo de Grepr:</b></p>" + "<ul>"
				+ "<li>Malfermu <b>Grepr</b> en la flankobreto.</li>"
				+ "<li>Aktivigu la opcion por serĉi ene de dosieroj <code>.jar</code>, <code>.zip</code> aŭ <code>.fpm</code>.</li>"
				+ "<li>Serĉu la bazan nomon de la klaso, ne nepre la plenan paketon.</li>" + "</ul>"
				+ "<p>Ekzemple: se aperas <code>paquete.Clase</code>, serĉu nur:</p>" + "<code>"
				+ (claseSospechosa.length() > 0 ? claseSospechosa : "Clase") + "</code>"
				+ "<p>Ĉi tio povas helpi trovi, kiu mod enhavas aŭ modifas tiun klason.</p>"
				+ "<p>Komunaj solvoj: ĝisdatigi la afektitan modon, forigi nekongruajn modojn, kontroli aldonaĵojn de la ĉefa mod, aŭ provi sen modoj, kiuj uzas mixins/transformilojn sur la sama klaso.</p>";
	}

	// Esperanto (Esperanto)
	@Override
	public String errorMetodoFinalSobrescrito(String claseQueSobrescribe, String metodoFinal) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Eraro de kongrueco: modo provas superskribi finan metodon.</b>"
				+ "<p>La protokolo enhavas eraron <b>IncompatibleClassChangeError</b> kun la teksto "
				+ "<b>overrides final method</b>.</p>" + "<p>Afektita klaso: <code>" + claseQueSobrescribe
				+ "</code></p>" + "<p>Afektita fina metodo: <code>" + metodoFinal + "</code></p>"
				+ "<p>Ĉi tiu eraro kutime okazas kiam mod estis kompilita por malsama versio de Minecraft, "
				+ "Forge, NeoForge, Fabric, Quilt, aŭ baza biblioteko.</p>" + "<p><b>Kion provi:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu la modon, kiu enhavas la indikitan klason.</li>"
				+ "<li>Se la problemo komenciĝis post ĝisdatigo de Minecraft aŭ la ŝargilo, provu kongruan version de la modo.</li>"
				+ "<li>Se la klaso apartenas al <b>Immersive Portals</b>, certigu, ke <b>Immersive Portals</b> ekzakte kongruas kun via versio de Minecraft kaj la ŝargilo.</li>"
				+ "<li>Evitu miksadi modojn faritajn por malsamaj versioj de la ŝargilo aŭ Minecraft.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorMetodoFinalSobrescrito() {
		return "Modo provas superskribi finan metodon";
	}

	// Esperanto (Esperanto)
	@Override
	public String errorCrashProvocadoPorComando(String comandoDetectado) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft estis fermita pro komando de kraŝo.</b>" + "<p>La protokolo indikas, ke la komando <code>"
				+ comandoDetectado + "</code> estis plenumita.</p>"
				+ "<p>Ĉi tio kutime signifas, ke la ludo ne fermiĝis pro normala eraro de modoj, sed ĉar iu "
				+ "uzis komandon dizajnitan por provoki kraŝon mane.</p>" + "<p><b>Kion kontroli:</b></p>" + "<ul>"
				+ "<li>Kontrolu, kiu plenumis la komandon en la konzolo aŭ ene de la ludo.</li>"
				+ "<li>Se ĝi estis testo, vi povas ignori ĉi tiun kraŝon.</li>"
				+ "<li>Se ĝi okazis senintence, kontrolu komandoblokojn, skriptojn, datumplakojn, administrajn modojn aŭ permesojn de operaciistoj.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreCrashProvocadoPorComando() {
		return "Kraŝo provokita de komando";
	}

	// Esperanto (Esperanto)
	public String impactoAlto() {
		return "Alta";
	}

	public String impactoMedio() {
		return "Meza";
	}

	public String impactoBajo() {
		return "Malalta";
	}

	public String impactoBajoMedio() {
		return "Malalta/Meza";
	}

	public String riesgoAlto() {
		return "Alta";
	}

	public String riesgoMedio() {
		return "Meza";
	}

	public String riesgoBajo() {
		return "Malalta";
	}

	public String riesgoMedioAlto() {
		return "Meza/Alta";
	}

	public String tituloCrearConfigBBE() {
		return "Krei agordon de Better Block Entities";
	}

	public String descripcionCrearConfigBBE() {
		return "La dosiero BBEConfig.json ne ekzistas.";
	}

	public String sugerenciaCrearConfigBBE() {
		return "Krei BBEConfig.json kun optimumigoj por kestoj, ŝulker-kompletoj, signoj, litoj, sonoriloj kaj standardoj.";
	}

	public String tituloActivarOptimizacionMaestraBBE() {
		return "Aktivigi ĉefan optimumigon de BBE";
	}

	public String descripcionActivarOptimizacionMaestraBBE() {
		return "Ŝajnas, ke Better Block Entities ne havas aktivigitan la ĉefan optimumigon.";
	}

	public String sugerenciaActivarOptimizacionMaestraBBE() {
		return "Aldoni {\"option\":\"optimize.master\",\"value\":true}";
	}

	public String tituloActivarCullingTextoCartelesBBE() {
		return "Aktivigi forviŝadon (culling) de signa teksto";
	}

	public String descripcionActivarCullingTextoCartelesBBE() {
		return "Malpliigas la bildigon de signa teksto je distanco.";
	}

	public String sugerenciaActivarCullingTextoCartelesBBE() {
		return "Aldoni {\"option\":\"misc.sign_text_culling\",\"value\":true}";
	}

	public String tituloAumentarSleepDelayEntityCulling() {
		return "Pliigi sleepDelay de EntityCulling";
	}

	public String descripcionAumentarSleepDelayEntityCulling() {
		return "EntityCulling kontrolos estaĵojn malpli ofte.";
	}

	public String sugerenciaAumentarSleepDelayEntityCulling() {
		return "\"sleepDelay\": 153";
	}

	public String tituloSubirLimiteHitboxEntityCulling() {
		return "Levi limon de kolizia skatolo (hitbox)";
	}

	public String descripcionSubirLimiteHitboxEntityCulling() {
		return "Permesas pli agreseman forviŝadon antaŭ transiri al pli malrapidaj vojoj.";
	}

	public String sugerenciaSubirLimiteHitboxEntityCulling() {
		return "\"hitboxLimit\": 90";
	}

	public String tituloDesactivarDatosF3EntityCulling() {
		return "Malaktivigi F3-datumojn de EntityCulling";
	}

	public String descripcionDesactivarDatosF3EntityCulling() {
		return "Forigas kromajn sencimigajn informojn de la mod.";
	}

	public String sugerenciaDesactivarDatosF3EntityCulling() {
		return "\"disableF3\": true";
	}

	public String tituloActivarBufferingSignsImmediatelyFast() {
		return "Aktivigi eksperimentan bufroregon de signoj";
	}

	public String descripcionActivarBufferingSignsImmediatelyFast() {
		return "Povas plibonigi rendimenton kiam estas multaj signoj.";
	}

	public String sugerenciaActivarBufferingSignsImmediatelyFast() {
		return "\"experimental_sign_text_buffering\": true";
	}

	public String tituloReducirConflictosResourcePacksImmediatelyFast() {
		return "Malpliigi konflikto-traktadon de rimedpakoj";
	}

	public String descripcionReducirConflictosResourcePacksImmediatelyFast() {
		return "Povas forigi kroman laboron, sed ankaŭ povas kaŭzi vidajn problemojn kun rimedpakoj.";
	}

	public String sugerenciaReducirConflictosResourcePacksImmediatelyFast() {
		return "\"experimental_disable_resource_pack_conflict_handling\": true";
	}

	public String tituloOcultarBotonNCR() {
		return "Kaŝi butonon de No Chat Reports";
	}

	public String descripcionOcultarBotonNCR() {
		return "Interfaca ŝanĝo; ne multe plibonigas FPS, sed purigas la ekranon.";
	}

	public String sugerenciaOcultarBotonNCR() {
		return "\"showNCRButton\": false";
	}

	public String tituloActivarMixinsExperimentalesLithium() {
		return "Aktivigi eksperimentajn mixins de Lithium";
	}

	public String descripcionActivarMixinsExperimentalesLithium() {
		return "Ebligas kromajn eksperimentajn optimumigojn.";
	}

	public String sugerenciaActivarMixinsExperimentalesLithium() {
		return "mixin.experimental=true";
	}

	public String tituloUsarDetectorThreadingPequenoFerriteCore() {
		return "Uzi malgrandan detektilon de fadenado";
	}

	public String descripcionUsarDetectorThreadingPequenoFerriteCore() {
		return "Malpliigas memoron, sed povas esti pli riska.";
	}

	public String sugerenciaUsarDetectorThreadingPequenoFerriteCore() {
		return "useSmallThreadingDetector=true";
	}

	public String tituloModernFixRecursosDinamicos() {
		return "Aktivigi dinamikajn rimedojn de ModernFix";
	}

	public String descripcionModernFixRecursosDinamicos() {
		return "Povas malpliigi memoruzon kaj laboron per pli efika ŝargado de rimedoj.";
	}

	public String tituloModernFixRenderizadoresDinamicosEntidades() {
		return "Aktivigi dinamikajn bildigilojn de estaĵoj";
	}

	public String descripcionModernFixRenderizadoresDinamicosEntidades() {
		return "Povas plibonigi rendimenton per pli efika administrado de estaĵbildigiloj.";
	}

	public String tituloModernFixRenderizadoItemsRapido() {
		return "Aktivigi rapidan bildigon de objektoj";
	}

	public String descripcionModernFixRenderizadoItemsRapido() {
		return "Povas plibonigi rendimenton dum bildigo de objektoj.";
	}

	public String tituloModernFixWorldgenAllocation() {
		return "Malpliigi asignojn dum mondgreado";
	}

	public String descripcionModernFixWorldgenAllocation() {
		return "Povas malpliigi memoran rubon dum mondgreado.";
	}

	public String tituloModernFixDeduplicacionIngredientes() {
		return "Aktivigi deduplikigon de ingrediencoj";
	}

	public String descripcionModernFixDeduplicacionIngredientes() {
		return "Malpliigas duplikitajn objektojn rilatajn al receptoj kaj ingrediencoj.";
	}

	public String tituloSodiumRenderCielo() {
		return "Aktivigi optimumigon/bildigon de ĉielo en Sodium";
	}

	public String descripcionSodiumRenderCielo() {
		return "Povas ĝustigi la bildig-konduton de la ĉielo.";
	}

	public String tituloActivarLightmapCaching() {
		return "Aktivigi kaŝmemoron de lummapo";
	}

	public String descripcionActivarLightmapCaching() {
		return "Evitas rekalkuli lumigon kiam ĝi ne necesas.";
	}

	public String sugerenciaActivarLightmapCaching() {
		return "enable_lightmap_caching: true";
	}

	public String tituloOcultarTextoF3BadOptimizations() {
		return "Kaŝi F3-tekston de BadOptimizations";
	}

	public String descripcionOcultarTextoF3BadOptimizations() {
		return "Malpliigas sencimigan bruon sur la F3-ekrano.";
	}

	public String sugerenciaOcultarTextoF3BadOptimizations() {
		return "show_f3_text: false";
	}

	public String tituloDesactivarLogConfigBadOptimizations() {
		return "Malaktivigi agordan protokolon";
	}

	public String descripcionDesactivarLogConfigBadOptimizations() {
		return "Evitas presi tutan agordon dum startado.";
	}

	public String sugerenciaDesactivarLogConfigBadOptimizations() {
		return "log_config: false";
	}

	public String tituloActivarSerializadorGCFreeC2ME() {
		return "Aktivigi GC-liberan seriigilon de C2ME";
	}

	public String descripcionActivarSerializadorGCFreeC2ME() {
		return "Malpliigas memorasignojn dum ŝargado aŭ konservado de pecoj.";
	}

	public String sugerenciaActivarSerializadorGCFreeC2ME() {
		return "[ioSystem] gcFreeChunkSerializer = true";
	}

	public String tituloDesactivarSyncPlayerTicketsC2ME() {
		return "Malaktivigi syncPlayerTickets";
	}

	public String descripcionDesactivarSyncPlayerTicketsC2ME() {
		return "Povas plibonigi pecrendimenton, sed povas influi teknikajn aparatojn.";
	}

	public String sugerenciaDesactivarSyncPlayerTicketsC2ME() {
		return "[chunkSystem] syncPlayerTickets = false";
	}

	public String tituloUsarCullingHojasDepthMoreCulling() {
		return "Uzi folian forviŝadon per DEPTH";
	}

	public String descripcionUsarCullingHojasDepthMoreCulling() {
		return "Uzas pli agreseman folian forviŝadon ol la normala reĝimo.";
	}

	public String sugerenciaUsarCullingHojasDepthMoreCulling() {
		return "leavesCullingMode = \"DEPTH\"";
	}

	public String tituloActivarEndGatewayCullingMoreCulling() {
		return "Aktivigi forviŝadon de Fina Portalo";
	}

	public String descripcionActivarEndGatewayCullingMoreCulling() {
		return "Evitas nebezonan bildigon de Finaj Portaloj.";
	}

	public String sugerenciaActivarEndGatewayCullingMoreCulling() {
		return "endGatewayCulling = true";
	}

	public String tituloActivarActivationRangeServerCore() {
		return "Aktivigi aktivigan rangon";
	}

	public String descripcionActivarActivationRangeServerCore() {
		return "Malpliigas tikojn de estaĵoj malproksimaj de la ludanto.";
	}

	public String sugerenciaActivarActivationRangeServerCore() {
		return "activation-range: enabled: true";
	}

	public String tituloActivarRangoVerticalServerCore() {
		return "Aktivigi vertikan rangon";
	}

	public String descripcionActivarRangoVerticalServerCore() {
		return "Malpliigas tikojn de estaĵoj tre super aŭ sub la ludanto.";
	}

	public String sugerenciaActivarRangoVerticalServerCore() {
		return "use-vertical-range: true";
	}

	// Esperanto (Esperanto)
	public String impactoNegativoAlto() {
		return "Alta negativa efiko";
	}

	public String advertenciaModsCulling() {
		return "Forviŝaj (culling) modoj povas kaŭzi malkongruecojn kun kelkaj modoj, kraŝojn, erarojn kie la ludo ĉesas ĝuste tiki, kaj ankaŭ povas igi aŭtomatajn farmojn aŭ fabrikojn ĉesi funkcii.";
	}

	public String tituloModBadOptimizations() {
		return "Aldoni BadOptimizations";
	}

	public String descripcionModBadOptimizations() {
		return "Aldonas klientajn mikro-optimumigojn kiel kaŝmemoron de lummapo, kaŝmemoron de ĉielo kaj reduktadon de nebezonaj alvokoj.";
	}

	public String tituloModBBE() {
		return "Aldoni Better Block Entities";
	}

	public String descripcionModBBE() {
		return "Optimumigas la bildigon de blokaĵoj kiel kestoj, ŝulker-kompletoj, litoj, sonoriloj, standardoj kaj signoj.";
	}

	public String tituloModC2ME() {
		return "Aldoni Concurrent Chunk Management Engine";
	}

	public String descripcionModC2ME() {
		return "Plibonigas ŝargadon, generadon kaj administradon de pecoj per samtempa prilaborado. Povas esti tre potenca, sed ankaŭ povas kaŭzi malkongruecojn en grandaj modpakoj.";
	}

	public String tituloModEntityCulling() {
		return "Aldoni EntityCulling";
	}

	public String descripcionModEntityCulling() {
		return "Evitas bildigi nevideblajn estaĵojn. " + advertenciaModsCulling();
	}

	public String tituloModFerriteCore() {
		return "Aldoni FerriteCore";
	}

	public String descripcionModFerriteCore() {
		return "Malpliigas memoruzon per deduplikigo kaj pli efikaj internaj strukturoj.";
	}

	public String tituloModImmediatelyFast() {
		return "Aldoni ImmediatelyFast";
	}

	public String descripcionModImmediatelyFast() {
		return "Optimumigas diversajn partojn de tuja bildigo, teksto, bufroj, mapoj kaj interfaco.";
	}

	public String tituloModLithium() {
		return "Aldoni Lithium";
	}

	public String descripcionModLithium() {
		return "Optimumigas ludlogikon, estaĵojn, blokojn, fizikon kaj aliajn sistemojn sen multe ŝanĝi la vanilan konduton.";
	}

	public String tituloModModernFix() {
		return "Aldoni ModernFix";
	}

	public String descripcionModModernFix() {
		return "Aldonas multajn optimumigojn de memoro, ŝargado, rimedoj kaj ĝenerala rendimento. Ĝiaj iloj rilataj al atlaso povas kolizii kun modoj, kiuj faras la atlason pli malgranda.";
	}

	public String tituloModMoreCulling() {
		return "Aldoni More Culling";
	}

	public String descripcionModMoreCulling() {
		return "Aldonas forviŝadon por blokoj, folioj, kadroj de objektoj, pentraĵoj, pluvo, lumturoj kaj aliaj elementoj. "
				+ advertenciaModsCulling();
	}

	public String tituloModScalableLux() {
		return "Aldoni ScalableLux";
	}

	public String descripcionModScalableLux() {
		return "Optimumigas kalkulojn rilatajn al lumigado kaj povas plibonigi rendimenton en mondoj kun multaj lumŝanĝoj.";
	}

	public String tituloModServerCore() {
		return "Aldoni ServerCore";
	}

	public String descripcionModServerCore() {
		return "Aldonas serverflankajn optimumigojn, aktivigan rangon, kontrolojn de limoj de estaĵoj, reduktadon de tikoj kaj plibonigojn de ŝargado.";
	}

	public String tituloModSodium() {
		return "Aldoni Sodium";
	}

	public String descripcionModSodium() {
		return "Ĉefa mod de bildig-optimumigo. Kutime estas unu el la plej gravaj plibonigoj por FPS.";
	}

	public String tituloModVMP() {
		return "Aldoni Very Many Players";
	}

	public String descripcionModVMP() {
		return "Optimumigas serversistemojn por trakti multajn ludantojn. La atendata modo-ID estas vmp.";
	}

	public String tituloModMCMT() {
		return "Aldoni MCMT";
	}

	public String descripcionModMCMT() {
		return "Provas multfadenigi partojn de la Minecraft-servilo. Povas plibonigi rendimenton en kelkaj kazoj, sed havas altan riskon de malkongruecoj, tik-eraroj kaj stranga konduto.";
	}

	public String tituloLiabilityUranium() {
		return "Forigi Uranium";
	}

	public String descripcionLiabilityUranium() {
		return "Uranium estas modo desegnita por intence malrapidigi la ludon. Ĝi ne devus esti instalita se oni volas rendimenton.";
	}

	// Esperanto (Esperanto)
	public String tituloAmbientalSinXmx() {
		return "Agordi maksimuman memoron de Java";
	}

	public String descripcionAmbientalSinXmx(int mods, String minimo, String maximoSeguro) {
		return "-Xmx ne estis detektita en la donitaj argumentoj. Por " + mods + " modoj, la sugestita minimumo estas "
				+ minimo + ", ne superante proksimume " + maximoSeguro + ".";
	}

	public String sugerenciaAmbientalSinXmx(String minimo) {
		return "Aldoni -Xmx" + minimo.replace(" ", "");
	}

	public String tituloAmbientalDemasiadaMemoria() {
		return "Malpliigi asignitan memoron";
	}

	public String descripcionAmbientalDemasiadaMemoria(String xmx, String total, String maximoSeguro) {
		return "La instanco havas asignitajn " + xmx + " el " + total
				+ ". Ne rekomendas asigni pli ol 80% de la disponebla RAM.";
	}

	public String sugerenciaAmbientalDemasiadaMemoria(String maximoSeguro) {
		return "Malpliigi -Xmx al " + maximoSeguro + " aŭ malpli.";
	}

	public String tituloAmbientalMemoriaInsuficiente() {
		return "Pliigi asignitan memoron";
	}

	public String descripcionAmbientalMemoriaInsuficiente(int mods, String xmx, String minimo) {
		return "La instanco havas " + xmx + " asignitajn. Por " + mods + " modoj, la sugestita minimumo estas " + minimo
				+ ".";
	}

	public String sugerenciaAmbientalMemoriaInsuficiente(String minimo) {
		return "Pliigi -Xmx al almenaŭ " + minimo + ".";
	}

	public String tituloAmbientalJava8GC() {
		return "Uzi G1GC aŭ Shenandoah en Java 8";
	}

	public String descripcionAmbientalJava8GC() {
		return "En Java 8 oni rekomendas uzi G1GC aŭ Shenandoah por redukti paŭzojn kaj plibonigi stabilecon.";
	}

	public String sugerenciaAmbientalJava8GC() {
		return "Aldoni -XX:+UseG1GC aŭ -XX:+UseShenandoahGC.";
	}

	public String tituloAmbientalZGC() {
		return "Uzi ZGC";
	}

	public String descripcionAmbientalZGC(String ramTotal) {
		return "La komputilo havas pli ol 12 GB da RAM (" + ramTotal
				+ "). Se la Java-distribuo subtenas ĝin, ZGC povas redukti paŭzojn de la rubkolektisto.";
	}

	public String sugerenciaAmbientalZGC() {
		return "En Java 17 aŭ supera, provu -XX:+UseZGC.";
	}

	public String tituloAmbientalAikar() {
		return "Aldoni flagojn de Aikar";
	}

	public String descripcionAmbientalAikar() {
		return "En Java 17 aŭ antaŭa, la flagoj de Aikar kutime plibonigas la konduton de G1GC por Minecraft.";
	}

	public String sugerenciaAmbientalAikar() {
		return "Uzi flagojn de Aikar, inkluzive -XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200.";
	}

	public String tituloAmbientalRedHatJDK() {
		return "Uzi Red Hat JDK";
	}

	public String descripcionAmbientalRedHatJDK(int javaMayor, String os) {
		return "Por Java " + javaMayor + " en " + os + ", oni rekomendas Red Hat JDK pro stabileco kaj kongrueco.";
	}

	public String sugerenciaAmbientalRedHatJDK() {
		return "Instali Red Hat JDK por Java 8 aŭ Java 11.";
	}

	public String tituloAmbientalAzulPrime() {
		return "Konsideri Azul Prime";
	}

	public String descripcionAmbientalAzulPrime() {
		return "En Linux kun Java 16 aŭ supera kaj pli ol 16 GB da RAM, Azul Prime povas esti bona elekto de rendimento.";
	}

	public String sugerenciaAmbientalAzulPrime() {
		return "Provi Azul Prime se la komputilo havas pli ol 16 GB da RAM.";
	}

	public String tituloAmbientalGraalVM() {
		return "Konsideri GraalVM";
	}

	public String descripcionAmbientalGraalVM() {
		return "Kun Java 16 aŭ supera kaj pli ol 16 GB da RAM, GraalVM povas esti utila alternativo ekster Linux.";
	}

	public String sugerenciaAmbientalGraalVM() {
		return "Provi GraalVM se la komputilo havas pli ol 16 GB da RAM.";
	}

	public String tituloAmbientalDiscoBajo() {
		return "Kontroli liberan spacon sur disko";
	}

	public String descripcionAmbientalDiscoBajo(String libre) {
		return "La disko havas malmultan liberan spacon: " + libre
				+ ". Minecraft povas malsukcesi, malrapide konservi aŭ korupti datumojn se ĝi elĉerpiĝas.";
	}

	public String sugerenciaAmbientalDiscoBajo() {
		return "Liberigu spacon ĝis havi almenaŭ 20 GB disponeblajn.";
	}

	public String tituloAmbientalWindowsRHEL9() {
		return "Konsideri RHEL 9 por testado";
	}

	public String descripcionAmbientalWindowsRHEL9() {
		return "En Windows, oni rekomendas konsideri RHEL 9 ĉar ĝi inkluzivas Red Hat JDK, estas stabila, estas elŝutebla senpage por individuoj kaj estas kie la plej multaj testoj faratas.";
	}

	public String sugerenciaAmbientalWindowsRHEL9() {
		return "Provi la instancon en RHEL 9 se oni serĉas maksimuman stabilecon de testado.";
	}

	public String tituloAmbientalRaptorLake() {
		return "Averto pri Intel Raptor Lake";
	}

	public String descripcionAmbientalRaptorLake() {
		return "Estis detektita la problemo de Raptor Lake markita de la ekzistanta kontrolo. Ĉi tio povas kaŭzi nestabilecon, kraŝojn kaj erarojn kiuj ŝajnas esti de la modpako.";
	}

	public String sugerenciaAmbientalRaptorLake() {
		return "Ĝisdatigu BIOS/mikrokodon kaj kontrolu la averton de Raptor Lake antaŭ kulpigi la modpakon.";
	}

	// Esperanto (Esperanto)
	@Override
	public String tituloAmbientalNeoForge1201Antiguo() {
		return "Malnova NeoForge 1.20.1 detektita";
	}

	@Override
	public String descripcionAmbientalNeoForge1201Antiguo() {
		return "FancyModLoader 47 aŭ vojo kongrua kun NeoForge 1.20.1 estis detektita. "
				+ "NeoForge 1.20.1 estis forko de MinecraftForge 1.20.1 kaj kutime estas binare kongrua, "
				+ "sed tiu linio establas frue forlasita kaj povas manki pluraj optimumigoj disponeblaj en Forge.";
	}

	@Override
	public String sugerenciaAmbientalNeoForge1201Antiguo() {
		return "Por 1.20.1, se la modpako permesas, konsideru uzi MinecraftForge 1.20.1 anstataŭ NeoForge 1.20.1.";
	}

	@Override
	public String tituloAmbientalGPU() {
		return "Problemo de GPU detektita";
	}

	@Override
	public String descripcionAmbientalGPU() {
		return "Alia kontrolo jam detektis eblan problemon de GPU, OpenGL aŭ elekto de grafika karto.";
	}

	@Override
	public String sugerenciaAmbientalGPU() {
		return "Kontrolu, ke Minecraft uzas la ĝustan GPU, ĝisdatigu pelilojn kaj evitu nestabilajn hibridajn agordojn.";
	}

	// Esperanto (Esperanto)
	@Override
	public String gpuFixTitulo() {
		return "Agordo de GPU";
	}

	@Override
	public String gpuFixBotonSidebar() {
		return "GPU";
	}

	@Override
	public String gpuFixBotonAplicar() {
		return "Apliki agordon";
	}

	@Override
	public String gpuFixBotonFuenteTLauncher() {
		return "Malfermi gvidilon de TLauncher";
	}

	@Override
	public String gpuFixBotonVirusTotal() {
		return "Malfermi analizon de VirusTotal";
	}

	@Override
	public String gpuFixBotonOptimusLinux() {
		return "Malfermi gvidilon de NVIDIA Optimus";
	}

	@Override
	public String gpuFixTextoWindows() {
		return Statics.nombre_cd.obtener() + " detektis, ke Minecraft eble ne uzas la altrendimentan GPU.\n\n"
				+ "En Windows oni povas starigi ŝlosilojn de registro en "
				+ "HKEY_CURRENT_USER\\\\Software\\\\Microsoft\\\\DirectX\\\\UserGpuPreferences "
				+ "por devigi, ke javaw.exe uzu la dedikitan GPU.\n\n"
				+ "GpuPreference=0 = aŭtomata decido de Windows.\n"
				+ "GpuPreference=1 = ŝparo de energio / integrita GPU.\n" + "GpuPreference=2 = altrendimenta GPU.\n\n"
				+ "Parto de ĉi tiu informo estis akirita dank' al la esploro publikigita de TLauncher kaj al la analizo "
				+ "de konduto disponebla en VirusTotal.";
	}

	@Override
	public String gpuFixTextoLinux() {
		return Statics.nombre_cd.obtener() + " detektis eblan problemon rilatan al NVIDIA Optimus aŭ PRIME.\n\n"
				+ "Depende de la uzata Linux-distribuo, povas esti necese agordi NVIDIA Optimus, "
				+ "nvidia-prime, switcheroo-control aŭ aliajn hibridajn sistemojn.\n\n"
				+ "En Fedora/RHEL kaj derivaĵoj kutime rekomendas sekvi la dokumentaron de RPMFusion.\n\n"
				+ "La suba butono malfermos la rekomenditan oficialan dokumentaron.";
	}

	@Override
	public String gpuFixTextoMac() {
		return Statics.nombre_cd.obtener() + " detektis eblan problemon de selektado de GPU.\n\n"
				+ "En kelkaj sistemoj macOS kun hibrida GPU eblas devigi la uzon de la dedikita GPU "
				+ "per avancitaj sistemaj agordoj.\n\n"
				+ "La butono de apliki provos ekzekuti komandon por prioritatigi la altrendimentan GPU.";
	}

	@Override
	public String gpuFixTextoOtroSistema() {
		return Statics.nombre_cd.obtener() + " detektis eblan problemon rilatan al la GPU, "
				+ "sed ne ekzistas specifa implemento por ĉi tiu operaciumo.";
	}

	@Override
	public String gpuFixLinuxManual() {
		return "En Linux kutime la agordo devas esti farita mane depende de la distribuo, "
				+ "pelilo NVIDIA kaj sistemo Optimus/PRIME uzata.";
	}

	@Override
	public String gpuFixSistemaNoSoportado() {
		return "Operaciumo ne subtenata por la aŭtomata agordo de GPU.";
	}

	@Override
	public String gpuFixJavaNoDetectado() {
		return "Ne eblis detekti la nunan vojon de javaw.exe.";
	}

	@Override
	public String gpuFixWindowsAplicado(String ruta) {
		return "La agordo de GPU estis aplikita sukcese por:\n\n" + ruta + "\n\n"
				+ "GpuPreference=2 indikas altrendimentan GPU.";
	}

	@Override
	public String gpuFixErrorAplicando() {
		return "Okazis eraro dum la provo apliki la agordon de GPU";
	}

	@Override
	public String gpuFixMacAplicado() {
		return "La agordo de altrendimenta GPU estis aplikita.";
	}

	@Override
	public String gpuFixMacError() {
		return "Ne eblis apliki la agordon de GPU en macOS";
	}

	// Esperanto (Esperanto)
	@Override
	public String rendimientoTitulo() {
		return "Administrilo de rendimento";
	}

	@Override
	public String rendimientoBotonSidebar() {
		return "Rendimento";
	}

	@Override
	public String rendimientoBotonAnalizar() {
		return "Analizi rendimenton";
	}

	@Override
	public String rendimientoBotonAbrirGPU() {
		return "Malfermi agordon de GPU";
	}

	@Override
	public String rendimientoDescripcion() {
		return "Ĉi tiu panelo kontrolas mediajn problemojn, rekomenditajn aŭ riskajn modojn, kaj agordajn opciojn kiuj povas plibonigi rendimenton. Ne ĉiuj opcioj funkcias kune, ne ĉiuj taŭgas por ĉiu versio de Minecraft kaj ne ĉiuj estas kongruaj kun ĉiu modŝargilo. Tio estas bone: vi ne bezonas perfektan optimumigan poenton.";
	}

	@Override
	public String rendimientoNotaCompatibilidad() {
		return "Noto: ĉi tiuj sugestoj estas eblecoj, ne ordono apliki ĉion. Iuj opcioj povas kolizii inter si aŭ ne esti taŭgaj por via versio, lanĉilo, modŝargilo aŭ modpako.";
	}

	@Override
	public String rendimientoPestanaResumen() {
		return "Resumo";
	}

	@Override
	public String rendimientoPestanaAmbiental() {
		return "Mediaj problemoj";
	}

	@Override
	public String rendimientoPestanaMods() {
		return "Rekomenditaj modoj kaj riskoj";
	}

	@Override
	public String rendimientoPestanaConfigs() {
		return "Agordaj opcioj";
	}

	@Override
	public String rendimientoResumenTitulo() {
		return "Resumo de la analizo";
	}

	@Override
	public String rendimientoResumenAmbiental(int cantidad) {
		return "Mediaj problemoj trovitaj: " + cantidad;
	}

	@Override
	public String rendimientoResumenMods(int cantidad) {
		return "Sugestoj aŭ riskoj de modoj trovitaj: " + cantidad;
	}

	@Override
	public String rendimientoResumenConfigs(int cantidad) {
		return "Agordaj sugestoj trovitaj: " + cantidad;
	}

	@Override
	public String rendimientoResumenGPU() {
		return "Problemo de GPU estis detektita. Pro tio la butono por malfermi la agordon de GPU estis aktivigita.";
	}

	@Override
	public String rendimientoSinHallazgos() {
		return "Neniuj sugestoj trovitaj en ĉi tiu sekcio.";
	}

	@Override
	public String rendimientoSugerencia() {
		return "Sugesto";
	}

	@Override
	public String rendimientoColorFondo() {
		return "Rendimento - fono";
	}

	@Override
	public String rendimientoColorPanel() {
		return "Rendimento - panelo";
	}

	@Override
	public String rendimientoColorTexto() {
		return "Rendimento - teksto";
	}

	@Override
	public String rendimientoColorTextoSecundario() {
		return "Rendimento - dua teksto";
	}

	@Override
	public String rendimientoColorBoton() {
		return "Rendimento - butono";
	}

	@Override
	public String rendimientoColorBotonTexto() {
		return "Rendimento - teksto de butono";
	}

	@Override
	public String rendimientoColorSeleccion() {
		return "Rendimento - selekto";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeDialogoCompartirPrimitiva() {
		return "Vi spertis kraŝon. Se ne aperas ŝprucfenestro kun solvo, bonvolu sendi la protokolojn al la subtena centro.";
	}

	@Override
	public String irAModoNormalEstiloTL() {
		return "Iri al normala modo";
	}

	@Override
	public String noHayEnlacesParaCopiar() {
		return "Ne estas ligiloj por kopii.";
	}

	@Override
	public String error_inesperado() {
		return "Neatendita eraro";
	}

	@Override
	public String centroDeSoporte() {
		return "Subtena centro";
	}

	@Override
	public String noHayCentroSoporteConfigurado() {
		return "Neniu subtena centro estas agordita.";
	}

	// Esperanto (Esperanto)
	public String historialMCLogs() {
		return "Historio de MCLogs";
	}

	public String endpoint() {
		return "Finpunkto (Endpoint)";
	}

	public String slug() {
		return "Ŝlimo (Slug)";
	}

	public String tokenEliminacion() {
		return "Foriga ĵetono";
	}

	public String enlace() {
		return "Ligilo";
	}

	public String lineas() {
		return "Linioj";
	}

	public String errores() {
		return "Eraroj";
	}

	public String eliminarRegistroMCLogs() {
		return "Forigi registron";
	}

	public String faltanDatosParaEliminarMCLogs() {
		return "Mankas la ŝlimo (slug) aŭ la foriga ĵetono.";
	}

	public String confirmarEliminarMCLogs() {
		return "Ĉu vi certe volas forigi ĉi tiun registron de MCLogs?";
	}

	public String registroEliminadoMCLogs() {
		return "Registro sukcese forigita.";
	}

	public String confirmar() {
		return "Konfirmi";
	}

	public String colorCampoTexto() {
		return "Koloro de teksta kampo";
	}

	// Esperanto (Esperanto)
	public String historialCDPaste() {
		return "Historio de CDPaste";
	}

	public String enlaceRaw() {
		return "Ligilo kruda (raw)";
	}

	public String tamano() {
		return "Grandeco";
	}

	public String eliminarRegistroCDPaste() {
		return "Forigi registron de CDPaste";
	}

	public String faltanDatosParaEliminarCDPaste() {
		return "Mankas la identigilo (slug) de la registro CDPaste.";
	}

	public String confirmarEliminarCDPaste() {
		return "Ĉu vi certe volas forigi ĉi tiun registron de CDPaste?";
	}

	public String registroEliminadoCDPaste() {
		return "Registro de CDPaste sukcese forigita.";
	}

	// Esperanto (Esperanto)
	public String launcherGenerico() {
		return "Ĝenerala";
	}

	public String launcherServidorMinecraft() {
		return "Minecraft-servilo";
	}

	public String descargandoYPreparandoEnlaces() {
		return "Elŝutante kaj preparante ligilojn...";
	}

	public String seleccioneArchivoLog() {
		return "Elektu protokoldosieron";
	}

	public String archivoNoValido() {
		return "La dosiero ne estas valida.";
	}

	public String archivoSeleccionado() {
		return "Elektita dosiero:";
	}

	public String presioneGuardarParaAgregarAnalisis() {
		return "Premu Konservi kaj fermi por aldoni ĝin al la analizo.";
	}

	public String errorAlCargarArchivoArrastrado() {
		return "Eraro dum ŝargo de trenita dosiero";
	}

	public String errorAlAbrirArchivo() {
		return "Eraro dum malfermo de dosiero";
	}

	public String errorDosPuntos() {
		return "Eraro";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String eliminarRegistros() {
		return "기록 삭제";
	}

	// Esperanto (Esperanto)
	public String editorConfigsMods() {
		return "Redaktilo de Agordoj de Modoj";
	}

	public String abrirConfig() {
		return "Malfermi Agordon";
	}

	public String guardarConfig() {
		return "Konservi Agordon";
	}

	public String recargarConfig() {
		return "Reŝargi";
	}

	public String rutaConfig() {
		return "Vojo";
	}

	public String tipoConfig() {
		return "Tipo";
	}

	public String claveConfig() {
		return "Ŝlosilo";
	}

	public String valorConfig() {
		return "Valoro";
	}

	public String buscarConfig() {
		return "Serĉi";
	}

	public String sinArchivoSeleccionado() {
		return "Neniu dosiero estis elektita";
	}

	public String archivoNoSoportado() {
		return "La dosiero ne estas subtenata de iu ajn disponebla motoro";
	}

	public String configGuardada() {
		return "La agordo estis konservita sukcese";
	}

	public String errorCargandoConfig() {
		return "Eraro dum ŝargo de agordo";
	}

	public String errorGuardandoConfig() {
		return "Eraro dum konservo de agordo";
	}

	public String seleccionarArchivoConfig() {
		return "Elekti dosieron de agordo";
	}

	// Esperanto (Esperanto)
	public String suprimirConsolaCD() {
		return "Kaŝi konzolon de " + Statics.nombre_cd.obtener();
	}

	public String suprimirVerificacionDeStacktrazos() {
		return "Kaŝi kontrolon de stakspuroj";
	}

	// Esperanto (Esperanto)
	public String importadorBotonFusionar() {
		return "Kunfandi";
	}

	// Esperanto (Esperanto)
	@Override
	public String mod() {
		return "Modo";
	}

	@Override
	public String version() {
		return "Versio";
	}

	@Override
	public String claseEncontrada() {
		return "Klaso trovita";
	}

	@Override
	public String coincidencias() {
		return "Kongruoj";
	}

	@Override
	public String resultadosDeBusqueda() {
		return "Rezultoj de serĉo";
	}

	@Override
	public String desconocido() {
		return "nekonata";
	}

	@Override
	public String desconocida() {
		return "nekonata";
	}

	@Override
	public String curseForgeUrl() {
		return "URL de CurseForge";
	}

	@Override
	public String modrinthUrl() {
		return "URL de Modrinth";
	}

	@Override
	public String modsEncontradosPara(String clase) {
		return "Modoj trovitaj por " + clase;
	}

	// Esperanto (Esperanto)
	@Override
	public String entradaCarpetaInvalida(String ruta) {
		return "Nevalida dosieruja enigo: " + ruta;
	}

	@Override
	public String carpetaSinHashes(String ruta) {
		return "Dosierujo sen haŝoj: " + ruta;
	}

	@Override
	public String noSePudoAccederCarpeta(String ruta) {
		return "Ne eblis aliri la dosierujon: " + ruta;
	}

	@Override
	public String archivoFaltanteEnCarpeta(String ruta, String subRuta) {
		return "Mankanta dosiero en dosierujo: " + ruta + "/" + subRuta;
	}

	@Override
	public String hashIncorrectoEn(String ruta, String subRuta) {
		return "Malĝusta haŝo en: " + ruta + "/" + subRuta;
	}

	@Override
	public String archivoNoAutorizadoEnCarpeta(String ruta, String subRuta) {
		return "Neaŭtorizita dosiero en dosierujo: " + ruta + "/" + subRuta;
	}

	@Override
	public String entradaArchivoInvalida(String ruta) {
		return "Nevalida dosiera enigo: " + ruta;
	}

	@Override
	public String hashFaltanteParaArchivo(String ruta) {
		return "Mankanta haŝo por dosiero: " + ruta;
	}

	@Override
	public String archivoFaltante(String ruta) {
		return "Mankanta dosiero: " + ruta;
	}

	@Override
	public String errorAlLeerArchivo(String ruta) {
		return "Eraro dum legado de dosiero: " + ruta;
	}

	@Override
	public String hashIncorrectoParaArchivo(String ruta) {
		return "Malĝusta haŝo por dosiero: " + ruta;
	}

	// Esperanto (Esperanto)
	@Override
	public String listo() {
		return "Preta!";
	}

	public String error_al_cargar_plantilla_desde_disco() {
		return "Eraro dum ŝargo de ŝablono el disko: ";
	}

	public String no_se_encontro_plantilla_restablecer() {
		return "Ŝablono ne trovita. Restarigu uzante la butonon 'Restarigi Ŝablonon'.";
	}

	public String plantilla_guardada_en() {
		return "Ŝablono konservita en: ";
	}

	public String plantilla_restablecida_correctamente() {
		return "Ŝablono sukcese restarigita.";
	}

	public String error_al_guardar() {
		return "Eraro dum konservado: ";
	}

	public String error_al_restablecer() {
		return "Eraro dum restarigo: ";
	}

	public String error_al_restablecer_imagen() {
		return "Eraro dum restarigo de bildo: ";
	}

	public String no_se_encontro_imagen_en_recurso() {
		return "Bildo ne trovita en rimedo: ";
	}

	public String imagen_restablecida() {
		return "Bildo restarigita: ";
	}

	public String editor_html() {
		return "HTML-redaktilo";
	}

	public String vista_previa() {
		return "Antaŭrigardo";
	}

	public String configuracion_colores_imagenes() {
		return "Agordo de Koloroj kaj Bildoj";
	}

	public String imagenes_con_ruta(String ruta) {
		return "Bildoj (" + ruta + ")";
	}

	public String enlaces_imagenes_reportes_compartidos() {
		return "Ligiloj de bildoj (kunhavitaj raportoj)";
	}

	public String enlaces_imagenes_reporte_compartido() {
		return "Ligiloj de bildoj (kunhavita raporto)";
	}

	public String url_usada_en_reportes_compartidos() {
		return "URL uzata en kunhavitaj raportoj";
	}

	public String error_creando_codice_json() {
		return "Eraro dum kreo de codice.json: ";
	}

	public String error_exportando() {
		return "Eraro dum eksportado: ";
	}

	public String validacion() {
		return "Validigo";
	}

	public String ver_codigo() {
		return "Vidi Kodon";
	}

	// Esperanto (Esperanto)
	public String importar_instancia() {
		return "Importi instancon";
	}

	public String compartir_instancia() {
		return "Kunhavigi instancon";
	}

	public String error_al_cargar_mods() {
		return "Eraro dum ŝargo de modoj.";
	}

	public String instalar() {
		return "Instali";
	}

	public String mods_instalados() {
		return "Instalitaj modoj";
	}

	public String guardar_como_archivo() {
		return "Konservi kiel dosiero";
	}

	public String exportando_modpack() {
		return "Eksportante modpakon...";
	}

	public String modpack_exportado() {
		return "Modpako eksportita:\n";
	}

	public String conectando() {
		return "Konektante...";
	}

	public String esperando_descarga() {
		return "Atendante elŝuton...";
	}

	public String finalizado() {
		return "Finita";
	}

	public String retener_dos_puntos() {
		return "Reteni:";
	}

	public String descargar_deps() {
		return "Elŝuti dependecojn";
	}

	public String no_faltan_dependencias() {
		return "Neniuj mankantaj dependecoj.";
	}

	public String descargar_nbt_para_quests() {
		return "Elŝuti NBT por questoj";
	}

	public String descargar_nbt() {
		return "Elŝuti NBT";
	}

	public String error_cargando_informe() {
		return "Eraro dum ŝargo de raporto: ";
	}

	@Override
	public String exportar_modpack() {
		return "Eksporti modpakon";
	}

	@Override
	public String error_exportando_modpack() {
		return "Eraro dum eksporto de modpako:\n";
	}

	@Override
	public String importador_confirmar_descargar_nbt_para_quests() {
		return "La necesaj NBT-dependecoj por kunfandi questojn estos elŝutitaj.\n\n"
				+ "Poste eble necesas restartigi por ke ili eniru la classpath.";
	}

	@Override
	public String resultado_nulo() {
		return "Nula rezulto.";
	}

	@Override
	public String dependencia_nbt_descargada_reiniciar(String nombrePrograma) {
		return "NBT-dependeco elŝutita.\n\n" + "Restartigu " + nombrePrograma
				+ " se la kunfando de SNBT ankoraŭ diras, ke mankas la NBT-motoro.";
	}

	@Override
	public String no_se_pudo_descargar_dependencia_nbt() {
		return "Ne eblis elŝuti la NBT-dependecon.";
	}

	// Esperanto (Esperanto)
	@Override
	public String profilerTituloRendimiento() {
		return "Analizilo de rendimento";
	}

	@Override
	public String profilerEstadoActivo() {
		return "Aktiva";
	}

	@Override
	public String profilerAyudaMinaly() {
		return "La plej malrapidaj metodoj aperas supre. La stango montras la relativan pezon de la akumulita tempo.";
	}

	@Override
	public String profilerConfigColorPanel() {
		return "Koloro de panelo";
	}

	@Override
	public String profilerConfigColorBarra() {
		return "Koloro de stango";
	}

	@Override
	public String profilerConfigUsarModeloOriginal() {
		return "Uzi originalan modelon";
	}

	@Override
	public String profilerColumnaClase() {
		return "Klaso";
	}

	@Override
	public String profilerColumnaMetodo() {
		return "Metodo";
	}

	@Override
	public String profilerColumnaLlamadas() {
		return "Alvokoj";
	}

	@Override
	public String profilerColumnaTiempoTotal() {
		return "Tuta tempo";
	}

	@Override
	public String profilerEstadoResumen(String estado, int metodos, int top, String totalVisible) {
		return estado + " | metodoj: " + metodos + " | supro: " + top + " | tuta videbla: " + totalVisible;
	}

	// Esperanto (Esperanto)
	@Override
	public String samplerTituloRendimiento() {
		return "Specimenilo de rendimento";
	}

	@Override
	public String samplerAyudaEineLotta() {
		return "La metodoj kun la plej multa akumulita tempo aperas supre. La stango videble montras la relativan pezon.";
	}

	@Override
	public String samplerColumnaMuestras() {
		return "Specimenoj";
	}

	@Override
	public String samplerColumnaPromedio() {
		return "Averago";
	}

	@Override
	public String samplerEstadoResumen(String estado, int metodos, int top) {
		return estado + " | metodoj: " + metodos + " | supro: " + top;
	}

	// Esperanto (Esperanto)
	public String mostrarSelectorAplicacionPrincipal() {
		return "Elektilo de aplikaĵo en ĉefa GUI";
	}

	public String mostrarBotonCDLauncherPrincipal() {
		return "Butono CDLauncher en ĉefa GUI";
	}

	public String mostrarBotonCDModsPrincipal() {
		return "Butono CDMods en ĉefa GUI";
	}

	public String mostrarBotonIAPrincipal() {
		return "Butono IA en ĉefa GUI";
	}

	// Esperanto (Esperanto)
	@Override
	public String modsInstalados() {
		return "Instalitaj modoj";
	}

	// Esperanto (Esperanto)
	@Override
	public String migradorLegacyBotonSidebar() {
		return "Migrilo";
	}

	@Override
	public String migradorLegacyTitulo() {
		return "Migrilo de analiziloj legacy";
	}

	@Override
	public String migradorLegacyDescripcion() {
		return "Ĉi tiu helpilo helpas movi agordojn de legacy kaj proprietaj kraŝ-analiziloj al modernaj, malfermitaj kaj bonteneblaj sistemoj. Migrado de ĉi tiuj reguloj reduktas la dependecon de fermitaj iloj kaj faciligas revizion, kunlaboron kaj komunuman subtenon. La emblemoj montritaj ĉi tie ne estas la realaj emblemoj; ili estas parodioj, kiujn ni trovis amuzaj.";
	}

	@Override
	public String migradorLegacyCrashAssistant() {
		return "Helpilo de Crash Assistant";
	}

	@Override
	public String migradorCrashAssistantDescripcion() {
		return "Importas problematic_mods.json de Crash Assistant kaj kombinas ĝin kun la formato de CrashDetector per helpilo.";
	}

	@Override
	public String migradorEjecutar() {
		return "Lanĉi helpilon";
	}

	@Override
	public String migradorCompletado() {
		return "Helpilo kompletigita.";
	}

	@Override
	public String migradorNadaParaMigrar() {
		return "Nenio trovita por migri.";
	}

	// Esperanto (Esperanto)
	@Override
	public String migradorCAUsarPrimitiva() {
		return "Uzi primitivan ĉefan GUI";
	}

	@Override
	public String migradorCADeshabilitarChecks() {
		return "Malaktivigi markojn";
	}

	@Override
	public String migradorCAAvisoUrlSoporteWysiwyg() {
		return "La subtena ligilo ne estis migrita ĉar vi ne uzas la primitivan GUI. Por ŝanĝi la subtenan URL, uzu la WYSIWYG-redaktilon en la agordoj de CrashDetector.";
	}

	// Esperanto (Esperanto)
	@Override
	public String migradorCAAvisoNoMigrado() {
		return "Averto: pro diferencoj inter la tipoj de agordoj, la malakceptolisto de kontroloj ne povas esti aŭtomate migrata. De tie, vi ankaŭ povas malaktivigi la avertojn de Intel kaj Dif en la Listo de Modoj; same kiel en CrashDetector, ĉi tiuj estas konsiderataj normalaj kontroloj. Se vi ne aktivigas la primitivan reĝimon, vi devos uzi la vidatan HTML-redaktilon (WYSIWYG) en la agordoj de CrashDetector por enmeti la ligilojn. Se vi uzas la primitivan reĝimon, la helpligilo estos aŭtomate kopiita de Crash Assistant. Por ŝanĝi la kolorojn kaj agordojn en la grafika uzantinterfaco (GUI), vi devas iri al la agordoj de CrashDetectors, aliri la areon CDSkinCape/GUI Editor kaj elekti la tipon de GUI, same kiel la specifan implementon. La bildoj povas esti redaktitaj de la sekva loko: "
				+ Statics.carpeta.resolve("imagenes").toString()
				+ ". La skriptoj JEXL ankaŭ ne estos migrataj. Se vi nur bezonas plenumi bazajn analizojn per koincido de ĉenoj aŭ regulaj esprimoj, vi povas uzi la funkcion Aldoni Kialojn en la entreprenaj agordoj; se vi postulas pli altnivelajn funkciojn, vi devus krei etendaĵon en Java: https://github.com/FeatureCreepEAP/crashdetector-tutorial-extention-english";
	}

	// Esperanto (Esperanto)
	@Override
	public String centroSoporteTituloCrash() {
		return "La aplikaĵo neanticipe fermiĝis.";
	}

	@Override
	public String centroSoporteTextoSuperior() {
		return "Ĉi tiu grafika interfaco ne estas rekomendata por spertaj uzantoj (DIY); se vi estas sperta uzanto, bonvolu iri al Dosiero -> Agordoj -> Agordoj de "
				+ Statics.nombre_cd.obtener()
				+ " kaj ŝanĝi la Ĉefan Interfacon de \"subtena centro\" al \"lanĉila stilo\". Se vi estas aŭtoro de modpako, vi povas ŝanĝi ĉi tiun tekston tie.";
	}

	@Override
	public String centroSoporteTextoBajoTitulo() {
		return "Provizu detalojn pri kio okazis antaŭ la paneo.";
	}

	@Override
	public String centroSoporteTextoAviso() {
		return "Legu la supran tekston zorge. Kaptbildigo de ĉi tiu fenestro ne enhavas sufiĉe da informoj.";
	}

	@Override
	public String centroSoporteArchivosDisponibles() {
		return "Disponeblaj protokoldosieroj";
	}

	@Override
	public String centroSoporteSubirTodoYCopiar() {
		return "Alŝuti ĉion kaj kopii mesaĝon kun ligiloj";
	}

	@Override
	public String centroSoportePedirAyuda() {
		return "Peti helpon en la subtena centro";
	}

	@Override
	public String mostrarEnExplorador() {
		return "Montri en dosieradministrilo";
	}

	@Override
	public String subirYCopiarEnlace() {
		return "Alŝuti kaj kopii ligilon";
	}

	@Override
	public String salir() {
		return "Eliri";
	}

	@Override
	public String colorTextoAviso() {
		return "Koloro de averteksta";
	}

	@Override
	public String colorBotonPrincipal() {
		return "Koloro de ĉefa butono";
	}

	@Override
	public String colorTextoBotonPrincipal() {
		return "Koloro de teksto de ĉefa butono";
	}

	@Override
	public String anchoVentana() {
		return "Larĝo de fenestro";
	}

	@Override
	public String altoVentana() {
		return "Alto de fenestro";
	}

	@Override
	public String textoSuperiorPersonalizado() {
		return "Personigita supra teksto";
	}

	@Override
	public String textoAvisoPersonalizado() {
		return "Personigita averteksto";
	}

	@Override
	public String textoBajoTituloPersonalizado() {
		return "Personigita teksto sub la titolo";
	}

	@Override
	public String urlSoporte() {
		return "URL de subteno";
	}

	// Esperanto (Esperanto)
	@Override
	public String leyProteccionDatosPersonales() {
		return "Leĝo pri protekto de personaj datumoj";
	}

	@Override
	public String altoFilaLog() {
		return "Alto de linio de protokolo";
	}

	@Override
	public String anchoNombreArchivo() {
		return "Larĝo de dosiernomo";
	}

	@Override
	public String anchoBotonAbrir() {
		return "Larĝo de butono malfermi";
	}

	@Override
	public String anchoBotonExplorador() {
		return "Larĝo de butono montri en dosieradministrilo";
	}

	@Override
	public String anchoBotonSubir() {
		return "Larĝo de butono alŝuti";
	}

	@Override
	public String tamanoFuenteBotonPrincipal() {
		return "Grando de tiparo de ĉefa butono";
	}

	// Esperanto (Esperanto)
	@Override
	public String formatoBloqueLogs() {
		return "Formato de bloko de protokoloj";
	}

	@Override
	public String formatoHeaderMensaje() {
		return "Formato de kapo de mesaĝo";
	}

	@Override
	public String formatoEstructuraMensaje() {
		return "Formato de strukturo de mesaĝo";
	}

	@Override
	public String formatoLineaLog() {
		return "Formato de linio de protokolo";
	}

	@Override
	public String formatoSeparadorLogs() {
		return "Apartigilo inter protokoloj";
	}

	@Override
	public String formatoModlistDiff() {
		return "Formato de diferencoj de modlisto";
	}

	@Override
	public String ocultarTextoAviso() {
		return "Kaŝi avertekston";
	}

	@Override
	public String mostrarLogoCuadrado() {
		return "Montri kvadratan emblemon";
	}

	@Override
	public String rutaLogoCuadrado() {
		return "Vojo de kvadrata emblemo";
	}

	@Override
	public String tamanoLogoCuadrado() {
		return "Grando de kvadrata emblemo";
	}

	// Esperanto (Esperanto)
	@Override
	public String migradorCAModoPrincipalAviso() {
		return "Elektu kiel migri la ĉefan GUI. \"centro_soporte\" estas la plej simila al la defaŭlta GUI de Crash Assistant, sed ne estas rekomendata, precipe por DIY-ludantoj, ĉar ĝi havas \"popup hell\" kaj malbonan dezajnon; ĝi ekzistas nur por helpi migri legacy-mediojn de Crash Assistant. \"primitiva\" estas tre simpla GUI uzata nur por kunhavigo; ĝi estas sugestita nur por modpakoj, ne por DIY-uzantoj, kaj eĉ se vi malaktivigas ĉiujn nenecesajn kontrolojn, ĝi ankaŭ suferas de \"popup hell\". \"original\" konservas vian nunan ĉefan GUI kaj estas ĝenerale la rekomendita opcio por la plej multaj uzantoj.";
	}

	@Override
	public String migradorCASitioLoggingAviso() {
		return "Elektu ĉu vi volas migri la logging-ejon de Crash Assistant aŭ konservi la nunan de CrashDetector. Crash Assistant ofte uzas gnomebot.dev, kiu ne estas rekomendata kompare al SecureLogger, PastesDev aŭ CDPaste. Por la plej multaj uzantoj, oni rekomendas konservi la nunan ejon.";
	}

	// Esperanto (Esperanto)
	@Override
	public String ideScriptTitulo() {
		return "Skripta IDE";
	}

	@Override
	public String ideScriptBotonSidebar() {
		return "Skriptado";
	}

	@Override
	public String ideScriptProyecto() {
		return "Projekto:";
	}

	@Override
	public String ideScriptNuevo() {
		return "Nova";
	}

	@Override
	public String ideScriptAbrirCarpeta() {
		return "Malfermi dosierujon";
	}

	@Override
	public String ideScriptAbrirArchivo() {
		return "Malfermi dosieron";
	}

	@Override
	public String ideScriptGuardarComo() {
		return "Konservi kiel";
	}

	@Override
	public String ideScriptDescargarDeps() {
		return "Elŝuti dependecojn";
	}

	@Override
	public String ideScriptCompletar() {
		return "IntelliSense";
	}

	@Override
	public String ideScriptExplorador() {
		return "Projekta esplorilo";
	}

	@Override
	public String ideScriptSinArchivo() {
		return "sen dosiero";
	}

	@Override
	public String ideScriptEstado(String proyecto, String archivo) {
		return proyecto + " | " + archivo;
	}

	@Override
	public String ideScriptProyectoDeshabilitadoAviso() {
		return "Ĉi tiu tipo de projekto jam ekzistas en la GUI, sed estas malaktivigita ĝis oni aldonas ĝian lingvoservilon aŭ analizilon.";
	}

	@Override
	public String ideScriptDeshabilitadoCorto() {
		return "(malaktivigita)";
	}

	@Override
	public String ideScriptNoFaltanDependencias() {
		return "Neniuj mankantaj dependecoj.";
	}

	@Override
	public String ideScriptConfirmarDescargaDeps(int cantidad, String lista) {
		return "Elŝutiĝos " + cantidad + " dependecoj por la skripta IDE:\n\n" + lista
				+ "\nPoste eble necesas restartigi por ke ili eniru la classpath.";
	}

	@Override
	public String ideScriptDepsDescargadas(String mensaje) {
		return "Rezulto de elŝuto:\n\n" + mensaje
				+ "\n\nRestartigu la programon se la klasoj ankoraŭ ne aperas en la classpath.";
	}

	@Override
	public String ideScriptErrorAbrirArchivo() {
		return "Eraro malfermante dosieron";
	}

	@Override
	public String ideScriptErrorGuardarArchivo() {
		return "Eraro konservante dosieron";
	}

	@Override
	public String ideScriptColorEditor() {
		return "Koloro de redaktilo";
	}

	@Override
	public String ideScriptColorKeyword() {
		return "Koloro de ŝlosilvortoj";
	}

	@Override
	public String ideScriptColorComentario() {
		return "Koloro de komentoj";
	}

	@Override
	public String ideScriptColorCadena() {
		return "Koloro de ĉenoj";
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

	// Esperanto (Esperanto)
	public String mcpBotonSidebar() {
		return "MCP";
	}

	public String iaAbrirMcp() {
		return "Malfermi MCP";
	}

	public String mcpTituloVentana() {
		return "CrashDetector MCP";
	}

	public String mcpTituloPrincipal() {
		return "MCP-servilo por loka IA";
	}

	public String mcpPuerto() {
		return "MCP-pordo:";
	}

	public String mcpDescargarDependencias() {
		return "Elŝuti dependecojn MCP/CFR";
	}

	public String mcpIniciarServidor() {
		return "Startigi MCP-servilon";
	}

	public String mcpEstadoDependenciasNoCargadas() {
		return "Dependecoj MCP/CFR ne ŝargitaj. Elŝutu ilin kaj restartigu se la butono restas malaktivigita.";
	}

	public String mcpEstadoDependenciasCargadas() {
		return "Dependecoj MCP/CFR detektita. La MCP-servilo povas esti startigita.";
	}

	public String mcpDependenciasDescargadasReiniciar() {
		return "Dependecoj elŝutitaj. Se ili ankoraŭ ne aperas ŝargitaj, restartigu CrashDetector.";
	}

	public String mcpErrorDescargandoDependencias(String error) {
		return "Ne eblis elŝuti dependecojn MCP/CFR: " + error;
	}

	public String mcpServidorIniciado(int puerto) {
		return "MCP-servilo startigita ĉe 127.0.0.1:" + puerto + "/mcp";
	}

	public String mcpErrorIniciandoServidor(String error) {
		return "Ne eblis startigi la MCP-servilon: " + error;
	}

	public String mcpImagenNoDisponible() {
		return "Bildo MCP ne disponebla";
	}

	public String colorAcento() {
		return "Akcentkoloro";
	}

	public String mcpDescripcionHtml() {
		return "<b>Ĉi tiu panelo startigas lokan MCP-servilon por asistantoj kiel Claude Desktop, Qwen Desktop Linux, Red Hat command-line-assistant aŭ Goose.</b>"
				+ "<br><br>"
				+ "Unue elŝutu la dependecojn MCP/CFR. Poste restartigu se la klasoj ne aperas en la classpath."
				+ "<br><br>" + "<b>Claude Desktop / Qwen Desktop Linux, ekzemplo:</b>" + "<pre>{\n"
				+ "  \"mcpServers\": {\n" + "    \"crashdetector\": {\n"
				+ "      \"url\": \"http://127.0.0.1:8765/mcp\"\n" + "    }\n" + "  }\n" + "}</pre>"
				+ "<b>Goose / command-line-assistant:</b>" + "<pre>http://127.0.0.1:8765/mcp</pre>"
				+ "Nuntempe ĉi tiu MCP-servilo estas baza. Poste oni povas aldoni realajn ilojn por legi protokolojn, konsulti CFR, kontroli modojn, serĉi klasojn kaj klarigi kraŝojn.";
	}

	// Esperanto (Esperanto)
	@Override
	public String mensajeErrorJvmDllCurseForgeG1(boolean conOverwolf) {
		String textoOverwolf = "";

		if (conOverwolf) {
			textoOverwolf = "<p>La protokolo ankaŭ montras indikojn de <b>Overwolf</b> aŭ rilataj DLL-oj, kiel "
					+ "<b>OWClient.dll</b> aŭ <b>OWUtils.dll</b>. Ĉi tio ne pruvas sole ke Overwolf estas la kaŭzo, "
					+ "sed indikas ke la proceso de Minecraft estis funkcianta ene de pli modifita medio "
					+ "ol normala vanila lanĉo.</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Java fermiĝis pro neta eraro en jvm.dll dum la rubkolektanto G1 en CurseForge.</b>"
				+ "<p>La protokolo enhavas <b>EXCEPTION_ACCESS_VIOLATION</b> ene de <b>jvm.dll</b>, "
				+ "kaj la aktiva fadeno estas <b>GCTaskThread</b>. Ĉi tio signifas ke Java malsukcesis dum la rubkolektanto "
				+ "<b>G1</b> laboris.</p>"
				+ "<p>Ankaŭ ekzistas indikoj ke la ludo estis lanĉita el medio administrata de "
				+ "<b>CurseForge</b>, ekzemple vojoj de CurseForge, <b>DCFInstanceId</b> aŭ marko de lanĉilo de CurseForge.</p>"
				+ textoOverwolf
				+ "<p>Ne eblas pruvi sole el la protokolo ke CurseForge aŭ Overwolf estas la preciza kaŭzo. "
				+ "Tamen, ĉi tiu padrono ofte videblas en lanĉoj de CurseForge kaj povas esti rilata "
				+ "al la kombinaĵo de <b>G1 GC</b>, neta memoro, bibliotekoj de Minecraft, grafikaj peliloj, "
				+ "netaj dosierujoj administritaj de CurseForge, supermetadoj aŭ eksteraj komponantoj de la lanĉilo.</p>"
				+ "<p><b>Komuna solvo:</b></p>" + "<ul>"
				+ "<li>Ŝanĝu la rubkolektanton aldonante ĉi tiun JVM-argumenton: <b>-XX:+UseShenandoahGC</b></li>"
				+ "<li>En CurseForge, ĉi tio normale aldoniĝas en la kromaj argumentoj de Java de la profilo aŭ de la lanĉilo.</li>"
				+ "<li>Viŝu la kaŝmemoron de natives/bin de la profilo de CurseForge por devigi ke la netaj bibliotekoj estu eltiritaj denove.</li>"
				+ "<li>Ĝisdatigu Java kaj la grafikajn pelilojn.</li>"
				+ "<li>Se vi uzas supermetadojn, registrilojn, agresan antivirusilon aŭ aliajn ilojn kiuj injektas sin en ludojn, provu fermi ilin provizore.</li>"
				+ "</ul>" + "<p>Rekomendita anglalingva tutorialo por ŝanĝi la argumentojn en CurseForge: "
				+ "<a href='https://youtu.be/UKFWBOZxB2o'>https://youtu.be/UKFWBOZxB2o</a></p>"
				+ "<p><b>Noto por Minecraft 1.16.5 aŭ pli malnova:</b> tiuj versioj normale uzas Java 8. "
				+ "Se vi estas en JDK 8 kaj volas uzi Shenandoah, eble vi bezonos uzi la "
				+ "<b>Red Hat Build of OpenJDK 8</b> kaj direkti CurseForge al tiu instalado de Java.</p>"
				+ "<p>Gvidilo de Red Hat por instali OpenJDK 8 en Windows: "
				+ "<a href='https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index'>"
				+ "https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index</a></p>";
	}

	@Override
	public String nombreErrorJvmDllCurseForgeG1() {
		return "Eraro de jvm.dll de CurseForge kun G1 GC";
	}

	@Override
	public String mensajeErrorFatalJVM() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>La Java Virtual Machine haltis pro fatala eraro; kontrolu la denaskan kraŝraporton.</b>";
	}

	@Override
	public String nombreErrorFatalJVM() {
		return "Fatala eraro de la Java Virtual Machine";
	}

	@Override
	public String mensajeErrorJvmDllC2Sodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Java fermiĝis pro neta eraro en jvm.dll dum kompilado de kodo de Sodium aŭ simila modo.</b>"
				+ "<p>La protokolo enhavas <b>EXCEPTION_ACCESS_VIOLATION</b> ene de <b>jvm.dll</b>, "
				+ "kaj la aktiva fadeno estas <b>C2 CompilerThread</b>. Ĉi tio signifas ke la eraro okazis ene de la "
				+ "JIT-kompililo de Java, ne kiel normala escepto de Minecraft.</p>"
				+ "<p>En ĉi tiu okazo, la kompila tasko mencias kodon rilatan al <b>Sodium</b>, "
				+ "<b>Embeddium</b>, <b>Rubidium</b> aŭ simila klaso kiel "
				+ "<b>ClonedChunkSectionCache::acquire</b>.</p>" + "<p><b>Rekomendita solvo:</b></p>" + "<ul>"
				+ "<li>Ĝisdatigu <b>Sodium</b>, <b>Embeddium</b>, <b>Rubidium</b>, <b>Oculus</b> aŭ ajnan rilatan renderigan modon.</li>"
				+ "<li>Ĝisdatigu Java 17. Se vi jam uzas modernan version, provu alian distribuon kiel Temurin, Zulu aŭ Microsoft OpenJDK.</li>"
				+ "<li>Ĝisdatigu la pelilojn de la grafika karto.</li>"
				+ "<li>Provu provizore sen Sodium, Embeddium, Rubidium aŭ Oculus por konfirmi ĉu la eraro malaperas.</li>"
				+ "<li>Kiel altnivela provo, uzu <b>-XX:TieredStopAtLevel=1</b> por redukti la uzon de la kompililo C2. "
				+ "Ĉi tio povas malpliigi la rendimenton, sed helpas konfirmi ĉu la eraro venas de la JIT-kompililo.</li>"
				+ "</ul>"
				+ "<p>Ĉi tiu problemo ne estas la sama kiel normala kraŝo de modo. Ĝi ankaŭ malsamas de eraroj kie "
				+ "<b>GCTaskThread</b> aperas kiel aktiva fadeno. Ĉi tie la padrono pli celas al la kompililo C2 de Java "
				+ "kompilanta optimigitan renderigan kodon.</p>";
	}

	@Override
	public String nombreConflictoOverridesOpcionesSodium() {
		return "Modoj anstatauigantaj Sodium-opciojn";
	}

	@Override
	public String mensajeConflictoOverridesOpcionesSodium(String opcion, String fuentes) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "Du au pli da modoj provas anstatauigi la saman Sodium-opcion kaj la ludo fermis.</b>" + "<p>La protokolo enhavas <b>java.lang.IllegalArgumentException</b> kun <b>Multiple overrides for option</b>. Tio okazas kiam du modoj agordas valoron por la sama <b>Sodium</b>-agorda opcio (au rilataj modoj kiel <b>Embeddium</b>, <b>Rubidium</b> au <b>Chloride</b>).</p>" + "<p>Konflikta opcio: <b>" + opcion + "</b></p>" + "<p>Modoj anstatauigantaj gin: <b>" + fuentes + "</b></p>" + "<p><b>Rekomendata solvo:</b></p><ul>" + "<li>Forigu unu el la supre listigitaj modoj; kutime suficas restigi nur unu modon sangantan Sodium-opciojn.</li>" + "<li>Kontrolu optimumigajn modojn, car multaj el ili (ekzemple <b>Chloride</b>, <b>CWB</b>) sangas la samajn opciojn.</li>" + "</ul>" + "<p>Ci tiu kontrolo kovras ciun modon anstatauigantan Sodium-opciojn.</p>";
	}

	@Override
	public String nombreErrorJvmDllC2Sodium() {
		return "Neta eraro de Java kun Sodium / Embeddium";
	}

	@Override
	public String mensajeErrorArchivoUsadoPorOtroProceso(String archivo) {
		String textoArchivo = "";

		if (archivo != null && archivo.length() > 0) {
			textoArchivo = "<p><b>Blokita dosiero:</b> " + archivo + "</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Dosiero estas uzata de alia procezo.</b>"
				+ "<p>La protokolo enhavas eraron <b>java.nio.file.FileSystemException</b> indikante, ke Windows ne povas "
				+ "aliri dosieron, ĉar alia programo ĝin uzas.</p>" + textoArchivo
				+ "<p>Tio kutime okazas, kiam Minecraft, CurseForge, tekstredaktilo, virusprotektilo, OneDrive, "
				+ "sinkroniga programo aŭ eĉ alia instanco de la ludo malfermis la dosieron.</p>"
				+ "<p><b>Rekomendita solvo:</b></p>" + "<ul>" + "<li>Fermu Minecraft plene.</li>"
				+ "<li>Fermu CurseForge kaj remalufermu ĝin.</li>"
				+ "<li>Kontrolu la Taskadministrilon kaj finigu duobligitajn procezojn de <b>javaw.exe</b>, <b>java.exe</b>, Minecraft aŭ CurseForge.</li>"
				+ "<li>Fermu tekstredaktilojn, kiuj povas havi la agordan dosieron malfermita.</li>"
				+ "<li>Se la dosiero estas ene de OneDrive, Dropbox aŭ simila programo, provizore paŭzigu la sinkronigon.</li>"
				+ "<li>Se la problemo daŭras, restartigu la komputilon por liberigi la dosierblokon.</li>" + "</ul>"
				+ "<li>Post liberigi la dosieron, relanĉu la modpakon. Se la blokita dosiero estas agordo, "
				+ "povas helpi ankaŭ fari sekurkopion kaj regeneri tiun dosieron.</p>";
	}

	@Override
	public String nombreErrorArchivoUsadoPorOtroProceso() {
		return "Dosiero uzata de alia procezo";
	}

	@Override
	public String nombreErrorBetterEndPaletaChunkAgua() {
		return "Eraro de paletro de chunk en BetterEnd";
	}

	@Override
	public String mensajeErrorBetterEndPaletaChunkAgua() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "BetterEnd aperas en kraŝo de renderado de chunks.</b>" + "<p>La ludo ĵetis:</p>"
				+ "<code>EntryMissingException: Missing Palette entry</code>"
				+ "<p>La eraro okazas dum oni konstruas maŝojn (meshes) de chunks kaj BetterEnd intervenas "
				+ "en la koloro de akvo per <code>betterend$be_getWaterColor</code>.</p>"
				+ "<p>Tio kutime indikas problemon kun BetterEnd, BCLib/WorldWeaver, mondgenerado, "
				+ "aŭ interago kun Sodium/renderado de fluidaĵoj.</p>"
				+ "<p>Provu ĝisdatigi BetterEnd kaj ĝiajn dependecojn, provi sen BetterEnd provizore, "
				+ "kaj kontroli ĉu la kraŝo okazas nur proksime de certaj chunks aŭ biomoj.</p>";
	}

	@Override
	public String detectarAutomaticamente() {
		return "Aŭtomate detekti";
	}

	/*
	 * Defaŭltaj tekstoj por la nuba skanilo.
	 */

	public String guardAbrirEscanerNube() {
		return "VirusTotal kaj MetaDefender";
	}

	public String escanerNubeBotonLateral() {
		return "Nuba skanilo";
	}

	public String escanerNubeTitulo() {
		return "Mod-skanilo per VirusTotal kaj MetaDefender";
	}

	public String escanerNubeMensajeRecuerdoParallelArtistProject() {
		return "Ni tre sopiras vin. Via kreivo, via energio kaj ĉio, kion vi kundividis kun la komunumo, daŭre ĉeestas en ĉi tiu projekto. Ĉi tiu ilo zorgeme konservas la memoron pri Parallel Artist Project.";
	}

	public String escanerNubeAvisoPrivacidad() {
		return "Averto: Kiam haketaĵo ne havas raporton, la JAR-dosiero sendiĝos al la elektita provizanto. Specimenoj alŝutitaj al publikaj servoj povas esti kundividitaj kun sekurecaj partneroj. Paralelismo ne pliigas la kontan kvoton, kaj tro multaj fadenoj povas kaŭzi HTTP 429. Ne sendu privatajn aŭ konfidencialajn modojn sen revizi la kondiĉojn de via konto.";
	}

	public String escanerNubeClaveVirusTotal() {
		return "API-ŝlosilo de VirusTotal:";
	}

	public String escanerNubeClaveMetaDefender() {
		return "API-ŝlosilo de MetaDefender:";
	}

	public String escanerNubeNumeroHilos() {
		return "Samtempaj fadenoj:";
	}

	public String escanerNubeGuardarClaves() {
		return "Konservi tutmondajn ŝlosilojn";
	}

	public String escanerNubeEscanearVirusTotal() {
		return "Skani per VirusTotal";
	}

	public String escanerNubeEscanearMetaDefender() {
		return "Skani per MetaDefender";
	}

	public String escanerNubeEscanearAmbos() {
		return "Skani per ambaŭ";
	}

	public String escanerNubeCancelar() {
		return "Nuligi";
	}

	public String escanerNubeSeccionClaves() {
		return "API-ŝlosiloj kaj ekzekuto";
	}

	public String escanerNubeSeccionResultados() {
		return "Rezultoj de la analizo";
	}

	public String escanerNubeClavesGuardadas() {
		return "La tutmondaj API-ŝlosiloj estis sukcese konservitaj.";
	}

	public String escanerNubeConfirmarSubidaTitulo() {
		return "Konfirmi malproksiman analizon";
	}

	public String escanerNubeConfirmarSubidaMensaje() {
		return "Unue oni konsultos la SHA-256 haketaĵon. Dosieroj sen raporto alŝutiĝos al la elektita provizanto. Ĉu vi volas daŭrigi?";
	}

	public String escanerNubeFaltaClaveVirusTotal() {
		return "Mankas la API-ŝlosilo de VirusTotal.";
	}

	public String escanerNubeFaltaClaveMetaDefender() {
		return "Mankas la API-ŝlosilo de MetaDefender.";
	}

	public String escanerNubeSinArchivosJar() {
		return "Ne troviĝis legeblaj JAR-dosieroj en la agorditaj mod-dosierujoj.";
	}

	public String escanerNubeArchivoNoLegible() {
		return "La dosiero ne ekzistas aŭ ne estas legebla.";
	}

	public String escanerNubeImagenNoDisponible() {
		return "Bildo de Parallel Artist Project ne disponeblas";
	}

	public String escanerNubeEstadoListo() {
		return "Preta";
	}

	public String escanerNubeEstadoEscaneando(int completados, int total) {
		return "Analizante: " + completados + " el " + total;
	}

	public String escanerNubeEstadoCompletado(int completados) {
		return "Analizo finita. Kompletigitaj taskoj: " + completados;
	}

	public String escanerNubeEstadoCancelado() {
		return "Analizo nuligita";
	}

	public String escanerNubeProveedorVirusTotal() {
		return "VirusTotal";
	}

	public String escanerNubeProveedorMetaDefender() {
		return "MetaDefender";
	}

	public String escanerNubeProveedorDesconocido() {
		return "Nekonata provizanto";
	}

	public String escanerNubeResultadoSinDetecciones() {
		return "Sen detektoj";
	}

	public String escanerNubeResultadoMalicioso() {
		return "Malica";
	}

	public String escanerNubeResultadoSospechoso() {
		return "Suspekta";
	}

	public String escanerNubeResultadoFallido() {
		return "Malsukcesis";
	}

	public String escanerNubeResultadoDesconocido() {
		return "Nekonata";
	}

	public String escanerNubeDetalleInformeExistente() {
		return "Rezulto akirita per haketaĵa konsulto; la dosiero ne re-alŝutiĝis.";
	}

	public String escanerNubeDetalleArchivoSubido() {
		return "La haketaĵo ne havis raporton kaj la dosiero alŝutiĝis por analizo.";
	}

	public String escanerNubeDetalleSinEstadisticas() {
		return "La provizanto finis la peton, sed ne redonis uzeblajn statistikojn.";
	}

	public String escanerNubeErrorClaveRechazada(String proveedor) {
		return proveedor + " rifuzis la API-ŝlosilon aŭ la konto ne havas permeson por ĉi tiu operacio.";
	}

	public String escanerNubeErrorLimite(String proveedor) {
		return proveedor + " rifuzis la peton ĉar atingiĝis la limo aŭ frekvenc-kontrolo de la konto.";
	}

	public String escanerNubeErrorHttp(String proveedor, int codigo, String detalle) {
		String sufijo = detalle == null || detalle.trim().isEmpty() ? "" : " Detalo: " + detalle;
		return proveedor + " redonis la HTTP-kodon " + codigo + "." + sufijo;
	}

	public String escanerNubeErrorRespuestaJson(String proveedor) {
		return proveedor + " redonis nevalidan JSON-respondo.";
	}

	public String escanerNubeErrorTiempoEspera(String proveedor) {
		return "Elĉerpiĝis la atenda tempo por la analizo de " + proveedor + ".";
	}

	public String escanerNubeErrorIdAnalisis() {
		return "La provizanto ne redonis analizan identigilon.";
	}

	public String escanerNubeErrorUrlSubidaVirusTotal() {
		return "VirusTotal ne redonis URL-on por alŝuti grandan dosieron.";
	}

	public String escanerNubeErrorUrlSubidaNoSegura() {
		return "La provizanto redonis alŝutan URL-on, kiu ne uzas HTTPS.";
	}

	public String escanerNubeErrorDesconocido() {
		return "Okazis nekonata eraro dum la analizo.";
	}

	public String escanerNubeColProveedor() {
		return "Provizanto";
	}

	public String escanerNubeColArchivo() {
		return "Dosiero";
	}

	public String escanerNubeColEstado() {
		return "Stato";
	}

	public String escanerNubeColDetecciones() {
		return "Detektoj";
	}

	public String escanerNubeColMotores() {
		return "Motoroj";
	}

	public String escanerNubeColSha256() {
		return "SHA-256";
	}

	public String escanerNubeColDetalle() {
		return "Detalo";
	}

	public String escanerNubeColorFondo() {
		return "Nuba skanilo: fona koloro";
	}

	public String escanerNubeColorPanel() {
		return "Nuba skanilo: panela koloro";
	}

	public String escanerNubeColorPanelClaro() {
		return "Nuba skanilo: hela panela koloro";
	}

	public String escanerNubeColorTexto() {
		return "Nuba skanilo: teksta koloro";
	}

	public String escanerNubeColorTextoSecundario() {
		return "Nuba skanilo: duaranga teksta koloro";
	}

	public String escanerNubeColorCampo() {
		return "Nuba skanilo: kampa koloro";
	}

	public String escanerNubeColorCampoTexto() {
		return "Nuba skanilo: kampa teksta koloro";
	}

	public String escanerNubeColorVirusTotal() {
		return "Nuba skanilo: akcento de VirusTotal";
	}

	public String escanerNubeColorMetaDefender() {
		return "Nuba skanilo: akcento de MetaDefender";
	}

	public String escanerNubeColorAmbos() {
		return "Nuba skanilo: kombinita akcento";
	}

	public String escanerNubeColorAdvertencia() {
		return "Nuba skanilo: averte koloro";
	}

	public String escanerNubeColorTabla() {
		return "Nuba skanilo: tabla koloro";
	}

	public String escanerNubeColorTablaTexto() {
		return "Nuba skanilo: tabla teksta koloro";
	}

	public String escanerNubeColorSeleccion() {
		return "Nuba skanilo: elekta koloro";
	}

	public String escanerNubeColorSeleccionTexto() {
		return "Nuba skanilo: elektita teksta koloro";
	}

	public String escanerNubeColorBorde() {
		return "Nuba skanilo: bordera koloro";
	}

	@Override
	public String controlJVMDisponible() {
		return "La loka diagnoza kanalo de JVM estas disponebla.";
	}

	@Override
	public String controlJVMGcAceptado() {
		return "JVM ricevis la peton pri rubkolektado. System.gc() estas peto de plej bona klopodo kaj JVM povas decidi kiom da laboro plenumi.";
	}

	@Override
	public String controlJVMHeapDumpCreado(String ruta) {
		return "La amaseldumpo estis kreita en:\n" + ruta;
	}

	@Override
	public String controlJVMCrashAceptado() {
		return "JVM akceptis la peton pri diagnoza kraŝo. La procezo fermiĝos kaj HotSpot provos krei dosieron hs_err_pid.";
	}

	@Override
	public String controlJVMNoDisponible() {
		return "Ne eblis konektiĝi al la loka diagnoza kanalo de la observata JVM. La funkcio nur haveblas kiam CrashDetector ŝargiĝis ene de la ludprocezo.";
	}

	@Override
	public String controlJVMNoAutorizado() {
		return "JVM rifuzis la diagnosan peton ĉar la loka ĵetono ne validas.";
	}

	@Override
	public String controlJVMError(String detalle) {
		return detalle == null || detalle.trim().isEmpty() ? "La diagnoza operacio de JVM malsukcesis."
				: "La diagnoza operacio de JVM malsukcesis:\n" + detalle;
	}

	@Override
	public String consolaCrearHsErr() {
		return "Kaŭzi kraŝon kaj krei hs_err";
	}

	@Override
	public String consolaEjecutarGc() {
		return "Peti rubkolektadon";
	}

	@Override
	public String consolaHeapDump() {
		return "Amaseldumpo";
	}

	@Override
	public String consolaBajar() {
		return "Iri al la fino de la konzolo";
	}

	@Override
	public String consolaCompartirLogs() {
		return "Kundividi registrojn";
	}

	@Override
	public String consolaDetenerProceso() {
		return "Haligi procezon";
	}

	@Override
	public String consolaAdvertenciaCrashHsErr() {
		return "Ĉi tiu operacio intence kaŭzos fatalan nacian eraron en la JVM de la ludo. La procezo tuj finiĝos kaj iu ajn nesavita progreso perdiĝos. HotSpot provos skribi dosieron hs_err_pid en la labora dosierujo aŭ en la provizora dosierujo. Ĉu daŭrigi?";
	}

	@Override
	public String consolaGenerarHeapDump() {
		return "Generi amaseldumpon";
	}

	@Override
	public String consolaAbrirVisorHeapDump() {
		return "Malfermi vidilon de amaseldumpo";
	}

	@Override
	public String consolaHeapDumpAccion() {
		return "Vi povas krei amaseldumpon de la observata JVM aŭ malfermi la vidilon por importi ekzistantan.";
	}

	@Override
	public String consolaAdvertenciaHeapDump() {
		return "Amaseldumpo povas esti tre granda kaj povas paŭzigi la ludon dum skribado. Ĝi ankaŭ povas enhavi sentemajn informojn ĉeestantajn en memoro, inkluzive uzantnomojn, vojojn, mesaĝojn, adresojn, ŝlosilojn, pasvortojn aŭ alirĵetonojn. Konservu kaj kundividu la dosieron zorge.";
	}

	@Override
	public String consolaHeapDumpSoloVivos() {
		return "Inkluzivi nur vivajn kaj atingeblajn objektojn";
	}

	@Override
	public String consolaGuardarHeapDump() {
		return "Konservi amaseldumpon";
	}

	@Override
	public String consolaHeapDumpSobrescribir(String ruta) {
		return "La dosiero jam ekzistas kaj HotSpot ne povas superskribi ĝin:\n" + ruta
				+ "\n\nĈu forigi ĝin antaŭ krei la novan amaseldumpon?";
	}

	@Override
	public String consolaHeapDumpAbrirDespues() {
		return "La amaseldumpo finiĝis. Ĉu malfermi ĝin nun en la vidilo?";
	}

	@Override
	public String consolaDiagnosticoJVM() {
		return "Diagnozo de JVM";
	}

	@Override
	public String heapVisorTitulo() {
		return "Vidilo de amaseldumpo";
	}

	@Override
	public String heapVisorDescripcion() {
		return "Importu HPROF-dosieron por vidi kiuj klasoj, pakoj kaj modoj okupas la plej multan estimatan surfacan memoron. La rapida analizo ne kalkulas retenitan grandon aŭ dominantan arbon, sed permesas lokigi grandajn konsumantojn sen ŝargi ĉiun objekton de la dumpo en memoron.";
	}

	@Override
	public String heapVisorAyudaArbol() {
		return "La langeto de klasoj ordigas la tipojn laŭ estimata surfaca memoro. La langeto de modoj kaj pakoj permesas etendi plurajn nivelojn: JAR aŭ biblioteko, pako kaj klaso. La klasoj rilatas al la JAR-oj de la lasta moddosierujo kiam la identiga opcio estas aktivigita.";
	}

	@Override
	public String heapVisorSeleccionarArchivo() {
		return "Elekti HPROF amaseldumpon";
	}

	@Override
	public String heapVisorAnalisisEnCurso() {
		return "Jam estas analizo de amaseldumpo okazanta.";
	}

	@Override
	public String heapVisorArchivoNoValido() {
		return "La elektita dosiero ne ekzistas aŭ ne estas legebla.";
	}

	@Override
	public String heapVisorAnalizando(String archivo) {
		return "Analizante " + archivo + "...";
	}

	@Override
	public String heapVisorProgreso(int porcentaje, String detalle) {
		return "Analizante amaseldumpon: " + porcentaje + "% — " + detalle;
	}

	@Override
	public String heapVisorListo(String memoria, long objetos) {
		return "Preta: " + memoria + " estimataj surfacaj en " + objetos + " objektoj aŭ tabeloj.";
	}

	@Override
	public String heapVisorCancelado() {
		return "Analizo nuligita.";
	}

	@Override
	public String heapVisorError() {
		return "La analizo de la amaseldumpo malsukcesis.";
	}

	@Override
	public String heapVisorErrorDetalle(String detalle) {
		return "Ne eblis analizi la amaseldumpon:\n" + detalle;
	}

	@Override
	public String heapVisorRaiz() {
		return "Amaso";
	}

	@Override
	public String heapVisorSinMod() {
		return "Sen identigita modo";
	}

	@Override
	public String heapVisorImportar() {
		return "Importi HPROF";
	}

	@Override
	public String heapVisorCancelar() {
		return "Nuligi analizon";
	}

	@Override
	public String heapVisorExpandir() {
		return "Etendi ĝis 4 niveloj";
	}

	@Override
	public String heapVisorContraer() {
		return "Kolapsi ĉion";
	}

	@Override
	public String heapVisorIdentificarMods() {
		return "Rilati klasojn al JAR-oj de modoj";
	}

	@Override
	public String heapVisorPestanaClases() {
		return "Klasoj";
	}

	@Override
	public String heapVisorPestanaMods() {
		return "Modoj kaj pakoj";
	}

	@Override
	public String heapVisorColClase() {
		return "Klaso";
	}

	@Override
	public String heapVisorColMod() {
		return "Modo aŭ biblioteko";
	}

	@Override
	public String heapVisorColInstancias() {
		return "Instancoj";
	}

	@Override
	public String heapVisorColMemoria() {
		return "Estimataj bajtoj";
	}

	@Override
	public String heapVisorColPorcentaje() {
		return "Procento";
	}

	@Override
	public String heapVisorDetalleNodo(long instancias, String memoria) {
		return instancias + " instancoj — " + memoria;
	}

	@Override
	public String heapVisorImagenAlternativa() {
		return "Elekto de Irano";
	}

	@Override
	public String heapVisorColorTextoClaro() {
		return "Hela teksto de amasvidilo";
	}

	@Override
	public String heapVisorColorVerde() {
		return "Verda de amasvidilo";
	}

	@Override
	public String heapVisorColorRojo() {
		return "Ruĝa de amasvidilo";
	}

	@Override
	public String heapVisorColorTabla() {
		return "Fono de tabelo de amasvidilo";
	}

	@Override
	public String heapVisorColorSeleccion() {
		return "Selektado de amasvidilo";
	}

	@Override
	public String heapVisorColorBorde() {
		return "Bordero de amasvidilo";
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
		return "Tabeloj";
	}

	@Override
	public String heapVisorClaseDesconocida() {
		return "Nekonata klaso";
	}

	@Override
	public String heapVisorClaseId(String idHexadecimal) {
		return "Klaso 0x" + idHexadecimal;
	}

	@Override
	public String heapVisorTipoPrimitivoDesconocido() {
		return "Nekonata primitivo";
	}

	@Override
	public String consolaCancelar() {
		return "Nuligi";
	}

	@Override
	public String bittorrentActualizar() {
		return "Ĝisdatigi";
	}

	@Override
	public String bittorrentArchivoCompartirDebeSerZip() {
		return "BitTorrent subtenas nur la ZIP-dosieron eksportitan de la funkcio por kunhavigi instancojn.";
	}

	@Override
	public String bittorrentArchivoCompartirNoValido() {
		return "La dosiero, kiun oni provis kunhavigi, ne ekzistas aŭ ne estas legebla.";
	}

	@Override
	public String bittorrentArchivoTorrent() {
		return ".torrent dosiero";
	}

	@Override
	public String bittorrentArchivoTorrentSalida() {
		return "Konservi .torrent kiel";
	}

	@Override
	public String bittorrentColDescargado() {
		return "Elŝutita";
	}

	@Override
	public String bittorrentColEstado() {
		return "Stato";
	}

	@Override
	public String bittorrentColNombre() {
		return "Nomo";
	}

	@Override
	public String bittorrentColPares() {
		return "Samranguloj";
	}

	@Override
	public String bittorrentColProgreso() {
		return "Progreso";
	}

	@Override
	public String bittorrentColSubido() {
		return "Alŝutita";
	}

	@Override
	public String bittorrentColTipo() {
		return "Tipo";
	}

	@Override
	public String bittorrentColorAcento() {
		return "Akcento de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorAcentoSecundario() {
		return "Duaranga akcento de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorBorde() {
		return "Bordero de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorFondo() {
		return "Fono de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorPanel() {
		return "Panelo de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorPanelClaro() {
		return "Hela panelo de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorSeleccion() {
		return "Selektado de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorTexto() {
		return "Hela teksto de BitTorrent-kliento";
	}

	@Override
	public String bittorrentColorTextoOscuro() {
		return "Malhela teksto de BitTorrent-kliento";
	}

	@Override
	public String bittorrentComentarioTorrent() {
		return "Dosiero kunhavigita por diagnozo kaj teknika subteno per CrashDetector.";
	}

	@Override
	public String bittorrentConfiguracionGuardada() {
		return "La BitTorrent-agordo estis konservita. La ŝanĝoj de pordo, DHT, PEX kaj loka malkovro aplikiĝos al nova rultempo post restartigo de la aplikaĵo.";
	}

	@Override
	public String bittorrentConfirmarPrivacidad() {
		return "Mi komprenas la averton pri privateco kaj rajtigas ĉi tiun P2P-transigon.";
	}

	@Override
	public String bittorrentCopiarMagnet() {
		return "Kopii magneton";
	}

	@Override
	public String bittorrentCrearCompartir() {
		return "Krei .torrent kaj komenci kunhavigi";
	}

	@Override
	public String bittorrentDebeAceptarPrivacidad() {
		return "Vi devas legi kaj akcepti la averton pri privateco antaŭ komenci BitTorrent-transigon.";
	}

	@Override
	public String bittorrentDestino() {
		return "Elŝuta dosierujo";
	}

	@Override
	public String bittorrentDestinoNoValido() {
		return "Elektu validan kaj skribeblan elŝutan dosierujon.";
	}

	@Override
	public String bittorrentDetenerSeleccionada() {
		return "Haligi elektitan transigon";
	}

	@Override
	public String bittorrentElegirDestino() {
		return "Elekti elŝutan dosierujon";
	}

	@Override
	public String bittorrentElegirOrigen() {
		return "Elekti dosieron aŭ dosierujon por kunhavigi";
	}

	@Override
	public String bittorrentElegirTorrent() {
		return "Elekti .torrent dosieron";
	}

	@Override
	public String bittorrentErrorCrearComparticion() {
		return "Ne eblis krei aŭ komenci BitTorrent-kunhavigon.";
	}

	@Override
	public String bittorrentErrorDetalle(String detalle) {
		return "Ne eblis kompletigi la BitTorrent-operacion:\n" + detalle;
	}

	@Override
	public String bittorrentEstadoCompartiendo() {
		return "Kunhavigante";
	}

	@Override
	public String bittorrentEstadoDescargando() {
		return "Elŝutante";
	}

	@Override
	public String bittorrentEstadoDetenido() {
		return "Haligita";
	}

	@Override
	public String bittorrentEstadoError() {
		return "Eraro";
	}

	@Override
	public String bittorrentEstadoIniciando() {
		return "Komencante";
	}

	@Override
	public String bittorrentEtiquetaTipo() {
		return "BitTorrent";
	}

	@Override
	public String bittorrentExaminar() {
		return "Foliumi...";
	}

	@Override
	public String bittorrentFaltaTorrentOMagnet() {
		return "Algluu magneton aŭ elektu .torrent dosieron.";
	}

	@Override
	public String bittorrentGuardarConfiguracion() {
		return "Konservi spurilojn kaj opciojn";
	}

	@Override
	public String bittorrentGuardarTorrent() {
		return "Konservi .torrent dosieron";
	}

	@Override
	public String bittorrentHilosHash() {
		return "Kontrolfadenoj";
	}

	@Override
	public String bittorrentImagenAlternativa() {
		return "Holostars English";
	}

	@Override
	public String bittorrentIniciarDescarga() {
		return "Komenci elŝuton";
	}

	@Override
	public String bittorrentMagnet() {
		return "Magneto";
	}

	@Override
	public String bittorrentMagnetCopiado() {
		return "La magneto estis kopiita al la tondujo.";
	}

	@Override
	public String bittorrentMagnetNoValido() {
		return "La magneto ne validas aŭ ne enhavas BitTorrent info-hash.";
	}

	@Override
	public String bittorrentOrigen() {
		return "Fontdosiero aŭ fontdosierujo";
	}

	@Override
	public String bittorrentOrigenNoValido() {
		return "Elektu validan fontdosieron aŭ fontdosierujon.";
	}

	@Override
	public String bittorrentOrigenVacio() {
		return "La elektita dosiero aŭ dosierujo ne enhavas datumojn por kunhavigi.";
	}

	@Override
	public String bittorrentPestanaAbrir() {
		return "Malfermi .torrent aŭ magneton";
	}

	@Override
	public String bittorrentPestanaConfiguracion() {
		return "Privateco kaj spuriloj";
	}

	@Override
	public String bittorrentPestanaCrear() {
		return "Krei kaj kunhavigi";
	}

	@Override
	public String bittorrentPestanaTransferencias() {
		return "Transigoj";
	}

	@Override
	public String bittorrentPrivacidadAdvertencia() {
		return "AVERTO PRI PRIVATECO: BitTorrent estas reto inter samranguloj kaj ne privata alŝuto de fino al fino. Via publika IP-adreso estas videbla por la agorditaj spuriloj kaj por la samranguloj partoprenantaj en la transigo. La nomoj de dosieroj kaj dosierujoj, grandecoj kaj strukturo de .torrent povas esti videblaj al iu ajn, kiu ricevas la .torrent aŭ la magneton. Ĉi tiu versio sen dependecoj uzas nur la spurilojn, kiujn vi agordas; ĝi ne aktivigas DHT, PEX aŭ lokan malkovron. Kontrolu la enhavon antaŭ kunhavigi kaj forigu alirĵetonojn, pasvortojn, kuketojn, ŝlosilojn, seancojn, personajn datumojn kaj sentemajn registrojn. Kunhavigu la magneton aŭ .torrent nur kun rajtigita subteno kaj tenu la aplikaĵon malfermita dum vi estas la sola semanto.";
	}

	@Override
	public String bittorrentPrivacidadTitulo() {
		return "Privateco de BitTorrent";
	}

	@Override
	public String bittorrentPuerto() {
		return "BitTorrent-pordo";
	}

	@Override
	public String bittorrentSeguirCompartiendo() {
		return "Daŭrigi kunhavigon post fini la elŝuton";
	}

	@Override
	public String bittorrentSobrescribirTorrent(String ruta) {
		return "La .torrent dosiero jam ekzistas:\n" + ruta + "\n\nĈu superskribi ĝin?";
	}

	@Override
	public String bittorrentTipoDescarga() {
		return "Elŝuto";
	}

	@Override
	public String bittorrentTipoSemilla() {
		return "Semado";
	}

	@Override
	public String bittorrentTitulo() {
		return "BitTorrent-kliento — Holostars EN";
	}

	@Override
	public String bittorrentTorrentCreado(String ruta) {
		return "La .torrent dosiero estis kreita kaj la semado komenciĝis:\n" + ruta
				+ "\n\nTenu CrashDetector malfermita ĝis la subteno finas la elŝuton.";
	}

	@Override
	public String bittorrentTorrentNoValido() {
		return "La .torrent dosiero ne enhavas validan bencode.";
	}

	@Override
	public String bittorrentTorrentSinInfo() {
		return "La .torrent dosiero ne enhavas la bezonatan info-vortaron.";
	}

	@Override
	public String bittorrentTrackerNoValido(String tracker) {
		return "Nevalida spurilo: " + tracker + "\nNur http, https aŭ udp URL-oj estas akceptataj.";
	}

	@Override
	public String bittorrentTrackers() {
		return "Spuriloj, unu po linio";
	}

	@Override
	public String bittorrentTrackersConfig() {
		return "Personigitaj BitTorrent-spuriloj";
	}

	@Override
	public String bittorrentTransferenciaIniciada() {
		return "La BitTorrent-transigo estis komencita.";
	}

	@Override
	public String bittorrentUsarDht() {
		return "Uzi DHT kaj publikajn ruterojn por trovi samrangulojn";
	}

	@Override
	public String bittorrentUsarLsd() {
		return "Uzi lokan malkovron de samranguloj en la LAN-reto";
	}

	@Override
	public String bittorrentUsarPex() {
		return "Permesi interŝanĝon de samranguloj inter klientoj";
	}

	@Override
	public String bittorrentSinTrackersNiDht() {
		return "Agordu almenaŭ unu HTTP, HTTPS aŭ UDP spurilon antaŭ krei aŭ malfermi BitTorrent-kunhavigon bazitan sur magneto.";
	}

	@Override
	public String bittorrentNombreTorrentPorDefecto() {
		return "torrent";
	}

	@Override
	public String bittorrentNombreArchivoPorDefecto() {
		return "dosiero";
	}

	@Override
	public String gitAvanzadoTipo() {
		return "Altnivela Git-kliento";
	}

	@Override
	public String jgitAbrirClienteAvanzado() {
		return "Malfermi la altnivelan Git-klienton";
	}

	@Override
	public String gitAvanzadoTitulo() {
		return "Altnivela Git-kliento — Wendy Mizumi: Lost Media";
	}

	@Override
	public String gitAvanzadoSerieLostMedia() {
		return "Wendy Mizumi — Lost Media / arkivo de la nuna deponejo";
	}

	@Override
	public String gitAvanzadoRepositorio() {
		return "Deponejo";
	}

	@Override
	public String gitAvanzadoRama() {
		return "Branĉo";
	}

	@Override
	public String gitAvanzadoActualizar() {
		return "Aktualigi";
	}

	@Override
	public String gitAvanzadoFetch() {
		return "Venigi";
	}

	@Override
	public String gitAvanzadoPull() {
		return "Tiri";
	}

	@Override
	public String gitAvanzadoPush() {
		return "Puŝi";
	}

	@Override
	public String gitAvanzadoNuevaRama() {
		return "Nova branĉo";
	}

	@Override
	public String gitAvanzadoHistorial() {
		return "Historio de commit-oj";
	}

	@Override
	public String gitAvanzadoNoPreparados() {
		return "Neindeksitaj ŝanĝoj";
	}

	@Override
	public String gitAvanzadoPreparados() {
		return "Indeksitaj ŝanĝoj";
	}

	@Override
	public String gitAvanzadoPrepararSeleccion() {
		return "Indeksi la elektitajn";
	}

	@Override
	public String gitAvanzadoPrepararTodo() {
		return "Indeksi ĉion";
	}

	@Override
	public String gitAvanzadoQuitarSeleccion() {
		return "Forigi la elektitajn el la indekso";
	}

	@Override
	public String gitAvanzadoQuitarTodo() {
		return "Malplenigi la indekson";
	}

	@Override
	public String gitAvanzadoVerDiff() {
		return "Montri la diferencon";
	}

	@Override
	public String gitAvanzadoVerBlame() {
		return "Montri blame";
	}

	@Override
	public String gitAvanzadoMensajeCommit() {
		return "Mesaĝo de commit";
	}

	@Override
	public String gitAvanzadoCommit() {
		return "Krei commit-on";
	}

	@Override
	public String gitAvanzadoDiff() {
		return "Diferenco";
	}

	@Override
	public String gitAvanzadoBlame() {
		return "Blame";
	}

	@Override
	public String gitAvanzadoActividad() {
		return "Agado";
	}

	@Override
	public String gitAvanzadoActualizando() {
		return "Aktualigante la nunan deponejon...";
	}

	@Override
	public String gitAvanzadoJGitNoDisponible() {
		return "JGit ne estas disponebla. Instalu la dependecojn per la ordinara Git-interfaco kaj restartigu la aplikaĵon.";
	}

	@Override
	public String gitAvanzadoRepositorioRequerido() {
		return "La altnivela kliento povas esti malfermita nur post kreo de la deponejo de la nuna instanco per la ordinara Git-interfaco.";
	}

	@Override
	public String gitAvanzadoEstadoResumen(int noPreparados, int preparados, int commits) {
		return "Neindeksitaj: " + noPreparados + " | Indeksitaj: " + preparados + " | Montritaj commit-oj: " + commits;
	}

	@Override
	public String gitAvanzadoMensajeRequerido() {
		return "Enigu mesaĝon por la commit.";
	}

	@Override
	public String gitAvanzadoNombreNuevaRama() {
		return "Nomo de la nova branĉo:";
	}

	@Override
	public String gitAvanzadoConfirmarCambioRama(String rama) {
		return "Ĉu ŝanĝi al la branĉo “" + rama + "”? La lokaj ŝanĝoj devas esti kongruaj kun la branĉŝanĝo.";
	}

	@Override
	public String gitAvanzadoErrorOperacion() {
		return "La Git-operacio ne povis esti finita. Kontrolu la langeton Agado kaj la protokolon de CrashDetector.";
	}

	@Override
	public String gitAvanzadoOperacionCompletada() {
		return "Operacio finita.";
	}

	@Override
	public String gitAvanzadoOperacionFallida() {
		return "La operacio malsukcesis.";
	}

	@Override
	public String gitAvanzadoActividadActualizado() {
		return "Stato kaj historio aktualigitaj.";
	}

	@Override
	public String gitAvanzadoActividadFetch() {
		return "Venigante forajn referencojn...";
	}

	@Override
	public String gitAvanzadoActividadPull() {
		return "Elŝutante kaj kunfandante ŝanĝojn...";
	}

	@Override
	public String gitAvanzadoActividadPush() {
		return "Sendante commit-ojn al la fora deponejo...";
	}

	@Override
	public String gitAvanzadoActividadPreparar() {
		return "Indeksante la elektitajn dosierojn...";
	}

	@Override
	public String gitAvanzadoActividadPrepararTodo() {
		return "Indeksante ĉiujn ŝanĝojn...";
	}

	@Override
	public String gitAvanzadoActividadQuitarPreparacion() {
		return "Forigante la elektitajn dosierojn el la indekso...";
	}

	@Override
	public String gitAvanzadoActividadQuitarTodo() {
		return "Malplenigante la indekson...";
	}

	@Override
	public String gitAvanzadoActividadCommit() {
		return "Kreante commit-on...";
	}

	@Override
	public String gitAvanzadoActividadCrearRama(String rama) {
		return "Kreante kaj ŝanĝante al la branĉo “" + rama + "”...";
	}

	@Override
	public String gitAvanzadoActividadCambiarRama(String rama) {
		return "Ŝanĝante al la branĉo “" + rama + "”...";
	}

	@Override
	public String gitAvanzadoColEstado() {
		return "Stato";
	}

	@Override
	public String gitAvanzadoColRuta() {
		return "Vojo";
	}

	@Override
	public String gitAvanzadoColHash() {
		return "Haketo";
	}

	@Override
	public String gitAvanzadoColFecha() {
		return "Dato";
	}

	@Override
	public String gitAvanzadoColAutor() {
		return "Aŭtoro";
	}

	@Override
	public String gitAvanzadoColMensaje() {
		return "Mesaĝo";
	}

	@Override
	public String gitAvanzadoEstadoAgregado() {
		return "Aldonita";
	}

	@Override
	public String gitAvanzadoEstadoModificado() {
		return "Ŝanĝita";
	}

	@Override
	public String gitAvanzadoEstadoEliminado() {
		return "Forigita";
	}

	@Override
	public String gitAvanzadoEstadoNoRastreado() {
		return "Nesekvata";
	}

	@Override
	public String gitAvanzadoEstadoConflicto() {
		return "Konflikto";
	}

	@Override
	public String gitAvanzadoEstadoRenombrado() {
		return "Renomita";
	}

	@Override
	public String gitAvanzadoWendyImagenAlternativa() {
		return "Wendy Mizumi — Lost Media";
	}

	@Override
	public String gitAvanzadoColorFondo() {
		return "Altnivela Git — fono Lost Media";
	}

	@Override
	public String gitAvanzadoColorPanel() {
		return "Altnivela Git — panelo";
	}

	@Override
	public String gitAvanzadoColorPanelSecundario() {
		return "Altnivela Git — duaranga panelo";
	}

	@Override
	public String gitAvanzadoColorTexto() {
		return "Altnivela Git — teksto";
	}

	@Override
	public String gitAvanzadoColorTextoSuave() {
		return "Altnivela Git — milda teksto";
	}

	@Override
	public String gitAvanzadoColorAzul() {
		return "Altnivela Git — arkiva bluo";
	}

	@Override
	public String gitAvanzadoColorRosa() {
		return "Altnivela Git — rubanda rozo";
	}

	@Override
	public String gitAvanzadoColorBorde() {
		return "Altnivela Git — rando";
	}

	@Override
	public String gitAvanzadoColorTabla() {
		return "Altnivela Git — tabelo";
	}

	@Override
	public String gitAvanzadoColorSeleccion() {
		return "Altnivela Git — elekto";
	}

	@Override
	public String gitAvanzadoColorDiff() {
		return "Altnivela Git — fono de diferenco";
	}

	@Override
	public String gitAvanzadoColorBoton() {
		return "Altnivela Git — butono";
	}

	@Override
	public String transferidorClasesTitulo() {
		return "Klastransigilo — Eon of Stars";
	}

	@Override
	public String transferidorClasesDescripcion() {
		return "Enigu la nomon de klaso ŝargita en la observata procezo per punktoj aŭ oblikvaj strekoj. CrashDetector petos ĝiajn nunajn bajtojn de la JVM, kaj la Serĉilo uzos ilin antaŭ la bajtoj el la JAR. La kopioj ekzistas nur en memoro kaj estas aŭtomate forigitaj kiam la procezo ŝanĝiĝas.";
	}

	@Override
	public String transferidorClasesNombreClase() {
		return "Nomo de klaso";
	}

	@Override
	public String transferidorClasesTransferir() {
		return "Transigi klason";
	}

	@Override
	public String transferidorClasesLimpiar() {
		return "Forigi transigitajn klasojn";
	}

	@Override
	public String transferidorClasesSolicitando(String nombreClase) {
		return "Petante " + nombreClase + " de la observata JVM...";
	}

	@Override
	public String transferidorClasesExito(String nombreClase, int bytes) {
		return "Klaso transigita: " + nombreClase + " (" + bytes + " bajtoj).";
	}

	@Override
	public String transferidorClasesError(String detalle) {
		return "Ne eblis transigi la klason: " + detalle;
	}

	@Override
	public String consolaAbrirTransferidorClases() {
		return "Malfermi la klastransigilon";
	}

	@Override
	public String generadorParchesTitulo() {
		return "Generilo de flikaĵoj — JKT48V";
	}

	@Override
	public String generadorParchesBotonSidebar() {
		return "Generilo de flikaĵoj";
	}

	@Override
	public String generadorParchesDescripcion() {
		return "Kreas Java-projekton por CrashDetector-etendaĵo, permesas al AI redakti la flikaĵon per MCP kaj kompilas la JAR per la nuna classpath.";
	}

	@Override
	public String generadorParchesDirectorio() {
		return "Projekta dosierujo";
	}

	@Override
	public String generadorParchesNombre() {
		return "Projekta nomo";
	}

	@Override
	public String generadorParchesPaquete() {
		return "Baza pakaĵo";
	}

	@Override
	public String generadorParchesClaseObjetivo() {
		return "Cela klaso";
	}

	@Override
	public String generadorParchesJdk() {
		return "JDK-vojo";
	}

	@Override
	public String generadorParchesSeleccionar() {
		return "Elekti…";
	}

	@Override
	public String generadorParchesDescargarRedHat() {
		return "Elŝuti Red Hat JDK";
	}

	@Override
	public String generadorParchesDescargarTribble() {
		return "Elŝuti Tribble/Tribblix JDK";
	}

	@Override
	public String generadorParchesCrear() {
		return "Krei projekton";
	}

	@Override
	public String generadorParchesCompilar() {
		return "Kompili JAR";
	}

	@Override
	public String generadorParchesAbrirCarpeta() {
		return "Malfermi dosierujon";
	}

	@Override
	public String generadorParchesListo() {
		return "Preta.";
	}

	@Override
	public String generadorParchesCreando() {
		return "Kreante la projekton…";
	}

	@Override
	public String generadorParchesCompilando() {
		return "Kompilante la projekton…";
	}

	@Override
	public String generadorParchesCreado(String ruta) {
		return "Projekto kreita ĉe: " + ruta;
	}

	@Override
	public String generadorParchesCompilado(String ruta) {
		return "JAR kompilita ĉe: " + ruta;
	}

	@Override
	public String generadorParchesError(String detalle) {
		return "Eraro: " + detalle;
	}

	@Override
	public String generadorParchesJdkInvalido() {
		return "La elektita vojo ne enhavas validan JDK kun javac.";
	}

	@Override
	public String generadorParchesMcpInstruccion() {
		return "Post kreo de la projekto, iru al AI > MCP kaj startigu la MCP-servilon por ke la AI povu legi, redakti kaj kompili la flikaĵon.";
	}

	@Override
	public String generadorParchesSeleccionarDirectorioTitulo() {
		return "Elekti projektan dosierujon";
	}

	@Override
	public String generadorParchesSeleccionarJdkTitulo() {
		return "Elekti JDK";
	}

	@Override
	public String generadorParchesProyectoExiste() {
		return "La dosierujo jam estas flikaĵa projekto. Ĉu ĝisdatigi la ŝablonajn dosierojn?";
	}

	@Override
	public String generadorParchesDescargaAbierta() {
		return "La elŝuta paĝo de JDK estis malfermita.";
	}

	/* ======================== Legilo de retpoŝto ======================== */

	@Override
	public String lectorCorreoTipo() {
		return "Legilo de retpoŝto";
	}

	@Override
	public String correoTitulo() {
		return "Netscape Mail Reader";
	}

	@Override
	public String correoAgregarCuenta() {
		return "Aldoni konton";
	}

	@Override
	public String correoEditarCuenta() {
		return "Redakti konton";
	}

	@Override
	public String correoEliminarCuenta() {
		return "Forigi konton";
	}

	@Override
	public String correoActualizar() {
		return "Ĝisdatigi";
	}

	@Override
	public String correoActualizarTodas() {
		return "Ĝisdatigi ĉiujn";
	}

	@Override
	public String correoCerrar() {
		return "Fermi kaj ŝlosi";
	}

	@Override
	public String correoDescargarDependencias() {
		return "Elŝuti dependecojn de retpoŝto";
	}

	@Override
	public String correoEstadoDependenciasCargadas(String diagnostico) {
		return "Dependecoj de retpoŝto detektitaj [" + diagnostico + "]";
	}

	@Override
	public String correoEstadoDependenciasNoCargadas(String diagnostico) {
		return "Dependecoj de retpoŝto ne ŝargitaj [" + diagnostico
				+ "]. Elŝutu ilin kaj restartigu CrashDetector se ili daŭre ne aperas.";
	}

	@Override
	public String correoDependenciasDescargadasReiniciar() {
		return "Dependecoj de retpoŝto elŝutitaj. Se ili ankoraŭ ne aperas ŝargitaj, restartigu CrashDetector.";
	}

	@Override
	public String correoErrorDescargandoDependencias(String error) {
		return "Ne eblis elŝuti la dependecojn de retpoŝto: " + error;
	}

	@Override
	public String correoBuscar() {
		return "Serĉi:";
	}

	@Override
	public String correoBuscarAyuda() {
		return "Serĉas en sendinto, ricevontoj, temo kaj loka enhavo ĉifrita.";
	}

	@Override
	public String correoCuentas() {
		return "Kontoj";
	}

	@Override
	public String correoCuentaServidor(String usuario, String servidor) {
		return usuario + " @ " + servidor;
	}

	@Override
	public String correoMensajes() {
		return "Mesaĝoj";
	}

	@Override
	public String correoContenido() {
		return "Teksta enhavo";
	}

	@Override
	public String correoCitas() {
		return "Leĝo de Zawinski";
	}

	@Override
	public String correoDe() {
		return "De:";
	}

	@Override
	public String correoPara() {
		return "Al:";
	}

	@Override
	public String correoAsunto() {
		return "Temo:";
	}

	@Override
	public String correoFecha() {
		return "Dato:";
	}

	@Override
	public String correoColumnaEstado() {
		return "Stato";
	}

	@Override
	public String correoColumnaDe() {
		return "De";
	}

	@Override
	public String correoColumnaAsunto() {
		return "Temo";
	}

	@Override
	public String correoColumnaFecha() {
		return "Dato";
	}

	@Override
	public String correoLeido() {
		return "Legita";
	}

	@Override
	public String correoNoLeido() {
		return "Nova";
	}

	@Override
	public String correoSeleccioneMensaje() {
		return "Elektu mesaĝon por legi ĝin.";
	}

	@Override
	public String correoEstadoListo() {
		return "Trezonejo malŝlosita. Preta.";
	}

	@Override
	public String correoSinCuentas() {
		return "Ne estas agorditaj kontoj.";
	}

	@Override
	public String correoConectando(String cuenta) {
		return "Sekure konektante al " + cuenta + "…";
	}

	@Override
	public String correoMensajesActualizados(int cantidad) {
		return "Ĝisdatigo kompletigita: " + cantidad + " mesaĝoj legitaj de la servilo.";
	}

	@Override
	public String correoCuentaGuardada() {
		return "Konto kaj kaŝmemoro konservitaj en la ĉifrita trezonejo.";
	}

	@Override
	public String correoAdvertenciaPrivacidad() {
		return "Averto pri privateco kaj sekureco: retpoŝto povas enhavi personajn datumojn, sekretojn, malicajn ligilojn kaj spuradan enhavon. Ĉi tiu legilo ne ŝargas malproksiman HTML kaj ĉifras la kaŝmemoron kaj akreditilojn, sed la mesaĝoj kaj pasvortoj ekzistas malĉifritaj en memoro dum la trezonejo estas malfermita. Uzu unikan pasvorton por la trezonejo kaj, kiam la provizanto permesas, uzu aplikaĵan pasvorton anstataŭ vian ĉefan pasvorton. Ĉi tiu komenca realigo ne plenumas la interagan fluon de OAuth. Sekurkopioj, swap, memoreldumpoj aŭ kompromitita maŝino ankoraŭ povas malkaŝi datumojn.";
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
		return "Pasvorto de la trezonejo:";
	}

	@Override
	public String correoConfirmarClave() {
		return "Konfirmi pasvorton:";
	}

	@Override
	public String correoCrearBovedaTitulo() {
		return "Krei ĉifritan trezonejon de retpoŝto";
	}

	@Override
	public String correoDesbloquearBovedaTitulo() {
		return "Malŝlosi trezonejon de retpoŝto";
	}

	@Override
	public String correoClaveCorta() {
		return "La pasvorto de la trezonejo devas havi almenaŭ 12 signojn.";
	}

	@Override
	public String correoClavesNoCoinciden() {
		return "La pasvortoj de la trezonejo ne kongruas.";
	}

	@Override
	public String correoClaveBovedaIncorrecta() {
		return "La pasvorto de la trezonejo estas malĝusta aŭ la dosiero estis ŝanĝita.";
	}

	@Override
	public String correoNombreCuenta() {
		return "Nomo de la konto:";
	}

	@Override
	public String correoServidorImap() {
		return "Servilo IMAP:";
	}

	@Override
	public String correoPuerto() {
		return "Pordo IMAPS:";
	}

	@Override
	public String correoUsuario() {
		return "Uzanto aŭ adreso:";
	}

	@Override
	public String correoSecreto() {
		return "Aplikaĵa pasvorto:";
	}

	@Override
	public String correoSecretoAyuda() {
		return "En ekzistanta konto, lasu ĉi tiun kampon malplena por konservi la nunan ĉifritan sekreton.";
	}

	@Override
	public String correoCarpeta() {
		return "Dosierujo IMAP:";
	}

	@Override
	public String correoCarpetaPredeterminada() {
		return "INBOX";
	}

	@Override
	public String correoCuentaInvalida() {
		return "La konto ne validas. Kompletigu nomon, servilon, pordon, uzanton, sekreton kaj dosierujon.";
	}

	@Override
	public String correoPuertoInvalido() {
		return "La pordo IMAPS devas esti numero inter 1 kaj 65535.";
	}

	@Override
	public String correoConfirmarEliminar(String cuenta) {
		return "Ĉu forigi la konton \"" + cuenta + "\" kaj ĉiujn ĝiajn lokajn ĉifritajn mesaĝojn?";
	}

	@Override
	public String correoErrorTitulo() {
		return "Eraro de la legilo de retpoŝto";
	}

	@Override
	public String correoErrorConexion() {
		return "Ne eblis legi la retpoŝton per IMAPS. Kontrolu la servilon, pordon, uzanton, aplikaĵan pasvorton kaj permesojn IMAP.";
	}

	@Override
	public String correoErrorBoveda() {
		return "Ne eblis malfermi aŭ konservi la ĉifritan trezonejon de retpoŝto.";
	}

	@Override
	public String correoColorFondo() {
		return "Retpoŝto: fona koloro";
	}

	@Override
	public String correoColorTexto() {
		return "Retpoŝto: teksta koloro";
	}

	@Override
	public String correoColorCabecera() {
		return "Retpoŝto: kapkoloro";
	}

	@Override
	public String correoColorTextoCabecera() {
		return "Retpoŝto: teksto de kapo";
	}

	@Override
	public String correoColorBarra() {
		return "Retpoŝto: barokoloro";
	}

	@Override
	public String correoColorBoton() {
		return "Retpoŝto: butonkoloro";
	}

	@Override
	public String correoColorCaja() {
		return "Retpoŝto: koloro de skatoloj";
	}

	@Override
	public String correoColorSeleccion() {
		return "Retpoŝto: elektokoloro";
	}

	@Override
	public String correoColorTextoSeleccion() {
		return "Retpoŝto: elektita teksto";
	}

	@Override
	public String correoColorAviso() {
		return "Retpoŝto: fono de averto";
	}

	@Override
	public String correoColorTextoAviso() {
		return "Retpoŝto: teksto de averto";
	}

	@Override
	public String correoColorBordeClaro() {
		return "Retpoŝto: hela bordero";
	}

	@Override
	public String correoColorBordeOscuro() {
		return "Retpoŝto: malhela bordero";
	}

	@Override
	public String correoColorCitas() {
		return "Retpoŝto: fono de citaĵoj";
	}

	// MÉTODOS AGREGADOS POR patch_idiomas_seguridad_cpu.py
	// Todas las cadenas visibles se resuelven mediante TraduccionesSeguridadCPU.

	@Override
	public String nombreVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("eo", "check_meltdown");
	}

	@Override
	public String nombreVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("eo", "check_spectre");
	}

	@Override
	public String desactivarVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("eo", "disable_meltdown");
	}

	@Override
	public String desactivarVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("eo", "disable_spectre");
	}

	@Override
	public String abrirDocumentacionOficialSeguridadCPU() {
		return TraduccionesSeguridadCPU.texto("eo", "open_docs");
	}

	@Override
	public String errorComprobacionSeguridadCPU(String verificacion, String detalle) {
		return TraduccionesSeguridadCPU.texto("eo", "check_error", verificacion, detalle);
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
		return TraduccionesSeguridadCPU.texto("eo", "title_protection", vulnerabilidad);
	}

	@Override
	public String etiquetaSeguridadCpuCPU() {
		return TraduccionesSeguridadCPU.texto("eo", "label_cpu");
	}

	@Override
	public String etiquetaSeguridadCpuFabricante() {
		return TraduccionesSeguridadCPU.texto("eo", "label_vendor");
	}

	@Override
	public String etiquetaSeguridadCpuArquitectura() {
		return TraduccionesSeguridadCPU.texto("eo", "label_arch");
	}

	@Override
	public String etiquetaSeguridadCpuSistemaOperativo() {
		return TraduccionesSeguridadCPU.texto("eo", "label_os");
	}

	@Override
	public String etiquetaSeguridadCpuAfectado() {
		return TraduccionesSeguridadCPU.texto("eo", "label_affected");
	}

	@Override
	public String etiquetaSeguridadCpuEstadoGeneral() {
		return TraduccionesSeguridadCPU.texto("eo", "label_overall");
	}

	@Override
	public String etiquetaSeguridadCpuMitigacionSO() {
		return TraduccionesSeguridadCPU.texto("eo", "label_os_mitigation");
	}

	@Override
	public String etiquetaSeguridadCpuMicrocodigoFirmware() {
		return TraduccionesSeguridadCPU.texto("eo", "label_microcode");
	}

	@Override
	public String etiquetaSeguridadCpuRevisionDetectada() {
		return TraduccionesSeguridadCPU.texto("eo", "label_revision");
	}

	@Override
	public String etiquetaSeguridadCpuNota() {
		return TraduccionesSeguridadCPU.texto("eo", "label_note");
	}

	@Override
	public String etiquetaSeguridadCpuEvidencia() {
		return TraduccionesSeguridadCPU.texto("eo", "label_evidence");
	}

	@Override
	public String etiquetaSeguridadCpuAccionRecomendada() {
		return TraduccionesSeguridadCPU.texto("eo", "label_action");
	}

	@Override
	public String estadoAfectacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoAfectacion("eo", estado);
	}

	@Override
	public String estadoMitigacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoMitigacion("eo", estado);
	}

	@Override
	public String estadoComponenteSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoComponente("eo", estado);
	}

	@Override
	public String notaSeguridadCpuRegistroRemoto() {
		return TraduccionesSeguridadCPU.texto("eo", "remote_note");
	}

	@Override
	public String mensajeSeguridadCPU(String clave, String... argumentos) {
		return TraduccionesSeguridadCPU.mensaje("eo", clave, argumentos);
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
		return "<p><b>Windows 10 versio 1903 estis detektita kun la ĝisdatigo KB4515384 kaj sen la konata korekto. KB4515384 povas igi la sonon de kelkaj ludoj pli mallaŭta, malsama aŭ kun mankantaj kanaloj. Microsoft korektis ĉi tiun problemon en KB4517211. Instalu pli novan akumulan ĝisdatigon de Windows antaŭ ol ŝanĝi modifojn aŭ sonpelilojn.</b></p>";
	}

	// IDIOMA_GUI_SIEMPRE_ENCIMA_INICIO
	@Override
	public String guiPrincipalSiempreEncima() {
		return "Teni la ĉefan fenestron ĉiam supre";
	}
	// IDIOMA_GUI_SIEMPRE_ENCIMA_FIN

	// CD_BINARY_SEARCH_TRANSLATIONS

	@Override
	public String busquedaBinariaModsBotonLateral() {
		return "Duuma serĉo de modifaĵo";
	}

	@Override
	public String busquedaBinariaModsTitulo() {
		return "Duuma serĉo de modifaĵoj — Anya Nyabyss";
	}

	@Override
	public String busquedaBinariaModsDescripcion() {
		return "Provizore malŝaltas proksimume duonon de la modifaĵoj, relanĉas la ludon per CDLauncher kaj malvastigas la suspektataron laŭ ĉiu provo.";
	}

	@Override
	public String busquedaBinariaModsAdvertenciaVariosMods() {
		return "Grave: ĉi tiu serĉo supozas, ke unu modifaĵo kaŭzas la problemon. Ĝi ne estas fidinda kiam pluraj modifaĵoj kaŭzas ĝin aparte aŭ kiam la fiasko dependas de ilia interago.";
	}

	@Override
	public String busquedaBinariaModsProteccionDependencias() {
		return "Protekto de dependecoj: kiam dependeco estas malŝaltita, ankaŭ ĝiaj dependantoj estas malŝaltitaj. Neniu aktiva modifaĵo perdos detektitan dependecon.";
	}

	@Override
	public String busquedaBinariaModsIniciar() {
		return "Komenci serĉon";
	}

	@Override
	public String busquedaBinariaModsProblemaPersiste() {
		return "La problemo restas";
	}

	@Override
	public String busquedaBinariaModsProblemaDesaparecio() {
		return "La problemo malaperis";
	}

	@Override
	public String busquedaBinariaModsRestaurar() {
		return "Restaŭri ĉiujn modifaĵojn";
	}

	@Override
	public String busquedaBinariaModsCandidatos() {
		return "Kandidataj modifaĵoj";
	}

	@Override
	public String busquedaBinariaModsDesactivados() {
		return "Modifaĵoj malŝaltitaj en ĉi tiu provo";
	}

	@Override
	public String busquedaBinariaModsHistorial() {
		return "Historio de provoj";
	}

	@Override
	public String busquedaBinariaModsEstado(String clave, int ronda, int candidatos, int desactivados, String detalle) {
		if (clave == null)
			return detalle == null ? "" : detalle;
		switch (clave) {
		case "sin_sesion":
			return "Neniu serĉo estas aktiva.";
		case "recuperacion":
			return "Ekzistas interrompita seanco. Restaŭru la modifaĵojn antaŭ daŭrigi.";
		case "escaneando":
			return "Analizado de modifaĵoj kaj dependecoj…";
		case "juego_activo":
			return "Relanĉita ludo jam funkcias.";
		case "restaurando":
			return "Restaŭrado de modifaĵoj…";
		case "preparando":
			return "Preparado de rondo " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "lanzando":
			return "Relanĉado de la ludo por rondo " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "juego":
			return "Ludo funkcias por rondo " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "esperando":
			return "La ludo finiĝis. Indiku ĉu la problemo restis aŭ malaperis.";
		case "ronda_persiste":
			return "Rondo markita: la problemo restas.";
		case "ronda_desaparece":
			return "Rondo markita: la problemo malaperis.";
		case "restaurado":
			return "Ĉiuj modifaĵoj estis restaŭritaj.";
		case "sin_mods":
			return "Necesas almenaŭ du aktivaj modifaĵoj.";
		case "sin_division":
			return "La restanta aro ne povas esti dividita sen rompi detektitajn dependecojn.";
		case "inconsistente":
			return "La rezultoj estas nekongruaj. Tio ofte signifas plurajn kaŭzojn aŭ interagon inter modifaĵoj.";
		default:
			return detalle == null ? "" : detalle;
		}
	}

	@Override
	public String busquedaBinariaModsConfirmacion() {
		return "La ilo provizore renomos modifaĵajn dosierojn kaj relanĉos la ludon. Reakira manifesto estos kreita. Ĉu daŭrigi?";
	}

	@Override
	public String busquedaBinariaModsResultadoUnico(String mod) {
		return "Suspektata modifaĵo izolita: " + mod;
	}

	@Override
	public String busquedaBinariaModsResultadoGrupo(String mods) {
		return "Ĉi tiu dependeca grupo ne povis esti apartigita: " + mods;
	}

	@Override
	public String busquedaBinariaModsError(String detalle) {
		return "Eraro de duuma serĉo: " + detalle;
	}

	@Override
	public String busquedaBinariaModsColor(String clave) {
		if (clave == null)
			return "";
		switch (clave) {
		case "fondo":
			return "Fona koloro";
		case "panel":
			return "Panela koloro";
		case "texto":
			return "Teksta koloro";
		case "acento":
			return "Akcenta koloro";
		case "advertencia":
			return "Averta koloro";
		case "exito":
			return "Sukcesa koloro";
		case "borde":
			return "Randa koloro";
		case "seleccion":
			return "Elekta koloro";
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
		return "Ĉi tiu interfaco helpas trovi modifaĵojn verŝajne nur klientajn por forigi ilin el servila pakaĵo.";
	}

	@Override
	public String universalatorAdvertenciaSoloCliente() {
		return "La skano estas nur konsila. Kontrolu la rezultojn antaŭ ol forigi modifaĵon.";
	}

	@Override
	public String universalatorMetodoUniversalator() {
		return "Uzi Universalator por trovi klientajn modifaĵojn por forigi";
	}

	@Override
	public String universalatorMetodoMetadatosLocales() {
		return "Kontroli lokajn metadatenojn de modifaĵdosieroj";
	}

	@Override
	public String universalatorMetodoMetadatosRemotos() {
		return "Kontroli metadatenojn de dosieroj ĉe Modrinth kaj CurseForge";
	}

	@Override
	public String universalatorNoImplementado() {
		return "ankoraŭ ne efektivigita";
	}

	@Override
	public String universalatorMetodosTitulo() {
		return "Serĉmetodoj";
	}

	@Override
	public String universalatorEscanear() {
		return "Skani klientajn modifaĵojn";
	}

	@Override
	public String universalatorActualizar() {
		return "Refreŝigi vidon";
	}

	@Override
	public String universalatorEstadoListo() {
		return "Preta.";
	}

	@Override
	public String universalatorEstadoEscaneando() {
		return "Skanado de modifaĵoj... bonvolu atendi.";
	}

	@Override
	public String universalatorResultadoTitulo() {
		return "Verŝajnaj klientaj modifaĵoj";
	}

	@Override
	public String universalatorReporteTitulo() {
		return "Raporto";
	}

	@Override
	public String universalatorSinResultados() {
		return "Neniuj verŝajne nur klientaj modifaĵoj estis trovitaj.";
	}

	@Override
	public String universalatorBotonElegirEliminar() {
		return "Elekti modifaĵojn por forigi...";
	}

	@Override
	public String universalatorDialogoElegirMods() {
		return "Elekti modifaĵojn por forigi";
	}

	@Override
	public String universalatorConfirmarEliminar() {
		return "Elektu la modifaĵojn forigotajn el la servila pakaĵo. Por sekureco ili estos movitaj al rezerva dosierujo anstataŭ silente forigitaj.";
	}

	@Override
	public String universalatorEliminadosExito() {
		return "Modifaĵoj movitaj al la rezerva dosierujo";
	}

	@Override
	public String universalatorNadaSeleccionado() {
		return "Neniu modifaĵo estis elektita.";
	}

	@Override
	public String universalatorErrorEscaneo() {
		return "Eraro dum skanado de modifaĵoj.";
	}

	@Override
	public String universalatorErrorEliminar() {
		return "Eraro dum forigo de la elektitaj modifaĵoj.";
	}

	@Override
	public String universalatorConfianza() {
		return "Fidindeco";
	}

	@Override
	public String universalatorRazones() {
		return "Kialoj";
	}

	@Override
	public String universalatorRazonEntornoCliente() {
		return "metadatenoj deklaras klientan medion";
	}

	@Override
	public String universalatorRazonMetadatosCliente() {
		return "metadatenoj indikas klientan uzon";
	}

	@Override
	public String universalatorRazonHeuristicaNombre() {
		return "la nomo kongruas kun klient-modifaĵaj indikoj";
	}

	@Override
	public String universalatorColor(String clave) {
		if ("fondo".equalsIgnoreCase(clave)) {
			return "Fona koloro";
		}
		if ("panel".equalsIgnoreCase(clave)) {
			return "Panela koloro";
		}
		if ("texto".equalsIgnoreCase(clave)) {
			return "Teksta koloro";
		}
		if ("acento".equalsIgnoreCase(clave)) {
			return "Akcenta koloro";
		}
		if ("borde".equalsIgnoreCase(clave)) {
			return "Randa koloro";
		}
		if ("advertencia".equalsIgnoreCase(clave)) {
			return "Averta koloro";
		}
		if ("exito".equalsIgnoreCase(clave)) {
			return "Sukcesa koloro";
		}
		if ("seleccion".equalsIgnoreCase(clave)) {
			return "Elekta koloro";
		}
		return "Koloro";
	}

	@Override
	public String mensajeWatchdogCierreClientePostMain() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Minecraft tro malfruis por fermiĝi.</b>"
				+ "<p>La ludo generis:</p>" + "<code>java.lang.Error: Watchdog (Client shutdown from post-main)</code>"
				+ "<p>Ĉi tiu raporto aperas kiam la procezo de Minecraft daŭre aktivas dum "
				+ "proksimume 15 sekundoj post komenci la fermon.</p>"
				+ "<p><b>Ĉi tio normale ne reprezentas gravan problemon per si mem.</b> "
				+ "Ĝi povas signifi, ke modo, fadeno aŭ puriga tasko tro malfruis " + "por finiĝi dum la fermo.</p>"
				+ "<p>Ĝi ankaŭ povas esti duaranga raporto generita dum la ludo jam " + "fermiĝis post alia paneo.</p>"
				+ "<p><b>Kion fari:</b></p>" + "<ul>"
				+ "<li>Se la ludo fermiĝis ĝuste kaj nur okazis unufoje, vi povas ignori ĝin.</li>"
				+ "<li>Se ĝi ripetiĝas, kontrolu la antaŭajn erarojn en " + "<code>latest.log</code>.</li>"
				+ "<li>Serĉu modojn, kiuj tenas taskojn, konektojn aŭ procezojn aktivaj dum la fermo.</li>"
				+ "<li>Ne supozu, ke la lasta fadeno montrita en la dumpo nepre estas la respondeculo.</li>" + "</ul>";
	}

	@Override
	public String nombreWatchdogCierreClientePostMain() {
		return "Malrapida fermo de kliento (Watchdog post-main)";
	}

	@Override
	public String errorAccessTransformersTomlInvalido(String nombreJar) {
		return "Grava eraro en la mod <b>" + nombreJar
				+ "</b>. Forge malakceptis la sekcion <b>accessTransformers</b> en la metadatumoj de la mod, ĉar ĝi estas deklarita kiel plur-objekta listo kie unu sola tabelo estis atendata.";
	}

	@Override
	public String nombre_de_error_access_transformers_toml_invalido() {
		return "Nevalida strukturo de accessTransformers en mods.toml";
	}

	@Override
	public String paso1_access_transformers_toml_invalido(String nombreJar) {
		return "La problemeca mod estas <b>" + nombreJar + "</b>.";
	}

	@Override
	public String paso2_access_transformers_toml_invalido(String nombreJar) {
		return "Se vi nur ludas, ĝisdatigu aŭ reinstalu <b>" + nombreJar
				+ "</b>, aŭ uzu version de la mod faritan por via preciza versio de Minecraft kaj Forge.";
	}

	@Override
	public String paso3_access_transformers_toml_invalido() {
		return "Se vi estas la programisto de la mod, malfermu <b>META-INF/mods.toml</b> kaj kontrolu <b>accessTransformers</b>. La eraro montras ke <b>[[accessTransformers]]</b> estis uzita kie ĉi tiu versio de Forge atendas <b>[accessTransformers]</b>; forigu unu paron da rektaj krampoj laŭ la instrukcio de la escepto.";
	}

	@Override
	public String opcionInforme() {
		return "Informe";
	}

	@Override
	public String descripcionInforme() {
		return "Algluu ĉi tie la URL-on aŭ HTML-on de raporto de Crash Assistant aŭ CrashDetector. CrashDetector trovos subtenatajn ligilojn al protokoloj en la raporto kaj aŭtomate importos ilin.";
	}

	@Override
	public String neoforgeWaifuTitulo() {
		return "NeoForge Waifu";
	}

	@Override
	public String neoforgeWaifuDescripcion() {
		return "Demandu la indekson de NeoForge Waifu per GraphQL. La antaŭdifinitaj demandoj kovras la ĉefajn operaciojn de la skemo, kaj la altnivela redaktilo povas ruli ajnan validan GraphQL-demandon.";
	}

	@Override
	public String neoforgeWaifuSinMascota() {
		return "Bedaŭrinde NeoForge Waifu ankoraŭ ne havas waifu-maskoton.";
	}

	@Override
	public String neoforgeWaifuTipoConsulta() {
		return "Tipo de demando";
	}

	@Override
	public String neoforgeWaifuNombreOperacion() {
		return "Nomo de operacio";
	}

	@Override
	public String neoforgeWaifuVariablesJson() {
		return "JSON-variabloj";
	}

	@Override
	public String neoforgeWaifuConsultaGraphql() {
		return "GraphQL-demando";
	}

	@Override
	public String neoforgeWaifuEjecutar() {
		return "Ruli demandon";
	}

	@Override
	public String neoforgeWaifuMostrarEditorAvanzado() {
		return "Montri altnivelan GraphQL-redaktilon";
	}

	@Override
	public String neoforgeWaifuVersionSinActualizaciones() {
		return "Ĉi tiu versio ne plu estas ĝisdatigata";
	}

	@Override
	public String neoforgeWaifuTodasLasVersiones() {
		return "Ĉiuj versioj";
	}

	@Override
	public String neoforgeWaifuElegirVersion() {
		return "Elektu version kaj ŝargilon";
	}

	@Override
	public String neoforgeWaifuTiempoAgotado() {
		return "WAIFU ne povis fini la serĉpeton ĝustatempe. Provu uzi pli specifajn filtrilojn.";
	}

	@Override
	public String neoforgeWaifuLimiteDeSolicitudes() {
		return "NeoForge WAIFU permesas unu peton en minuto (HTTP 429). Atendu almenaŭ unu minuton antaŭ ol reprovi.";
	}

	@Override
	public String neoforgeWaifuSoloLectura() {
		return "NeoForge Waifu en CrashDetector permesas nur nurlegajn GraphQL-demandojn.";
	}

	@Override
	public String mensajeErrorRenderSystemHiloIncorrectoSodium() {
		return "<b style='color:#Config.obtenerInstancia().obtenerColorError()'>Sodium kaŭzis faden-eraron en la renderiga sistemo de Minecraft.</b><p>La protokolo enhavas la eraron:</p><code>java.lang.IllegalStateException: Rendersystem called from wrong thread</code><p>Ĉi tio okazas kiam Sodium provas aliri la renderigan sistemon de la malĝusta fado. Komuna sur SPARC/Solaris kun llvmpipe.</p>";
	}

	@Override
	public String nombreErrorRenderSystemHiloIncorrectoSodium() {
		return "RenderSystem faden-eroro kun Sodium";
	}

	@Override
	public String mensajeConflictoIncompatibilidadBigWaterSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>La bildiga injekto de BigWater ne kongruas kun la instalita Sodium-API.</b>"
				+ "<p>La stakspuro montras, ke Mixin-redirect de BigWater vokas ModelQuadView.getTexU(int), sed tiu metodo mankas en la ŝargita Sodium-versio. "
				+ "Tial NoSuchMethodError okazas dum kreado de fluida aŭ peceta geometrio kaj la bildigo paneas.</p>"
				+ "<p>Kontrolu la eldonnotojn kaj Minecraft-subtenon de BigWater kaj Sodium, kaj instalu versiojn reciproke kongruajn kaj kongruajn kun via ludversio. "
				+ "La protokolo ne montras, kiu mod estas malaktuala. Se vi ne trovas kongruan kombinaĵon, provu sen BigWater kaj raportu la precizajn versiojn kaj la getTexU(int)-eraron al la aŭtoroj.</p>";
	}

	@Override
	public String nombreConflictoIncompatibilidadBigWaterSodium() {
		return "Bildiga API-nekongruo inter BigWater kaj Sodium";
	}

	@Override
	public String mensajeErrorEnlazadorNoSoportado(String biblioteca) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" 
				+ "La platformo ne subtenas la Java-nativan ligilon (FFM).</b>"
				+ "<p>Eraro okazis dum provi ŝargi nativan bibliotekon:</p>"
				+ "<code>java.lang.UnsupportedOperationException: Platform does not support native linker</code>";
	}

	@Override
	public String nombreErrorEnlazadorNoSoportado() {
		return "Natifa ligilo ne subtenata de la platformo";
	}

	@Override
	public String mensajeAdvertenciaHotSpotAttachFeatureCreep() {
		return "<b style='color:#FFAA00;'>FeatureCreep ne povis rekte alhaki la HotSpot-agenton.</b><p>Ĉi tio rare estas problemo ĉar plej multaj modoj ne postulas Instrumentation. FeatureCreep daŭros sen ĝi.</p>";
	}

	@Override
	public String nombreAdvertenciaHotSpotAttachFeatureCreep() {
		return "FeatureCreep: malsukceso de HotSpot-alhakado (averto)";
	}

	@Override
	public String mensajeErrorDependenciaModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep ne povis solvi modulajn dependecojn.</b><p>Modulo deklaras dependecon, kiu ne povas esti plenumita. La ludo eble ne ĝuste startos.</p><p><b>Solvo:</b> Instalu la mankantajn dependecojn aŭ forigu la nesufiĉan modulon.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloFeatureCreep() {
		return "FeatureCreep: ne solvitaj modulaj dependecoj";
	}

	@Override
	public String mensajeErrorVersionModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep detektis versian nesufiĉon inter moduloj.</b><p>Modulo postulas alian version de la ludo aŭ alia modulo. Ĉi tio povas kaŭzi kradojn aŭ mankantajn funkciojn.</p><p><b>Solvo:</b> Ĝisdatigu ĉiujn modulojn al kongruaj versioj.</p>";
	}

	@Override
	public String nombreErrorVersionModuloFeatureCreep() {
		return "FeatureCreep: modula versia nesufiĉo";
	}

	@Override
	public String mensajeErrorMixinBootstrapFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep ne povis inicializi la Mixin-runtimen.</b><p>Mixin estas bezonata por klasaj transformoj. Sen ĝi, modoj uzantaj Mixin ne ŝargiĝos kaj la ludo eble kradiĝos.</p><p><b>Solvo:</b> Certigu, ke FeatureCreep estas ĝuste instalita kun Mixin-subteno.</p>";
	}

	@Override
	public String nombreErrorIndiceGameVacioFeatureCreep() {
		return "FeatureCreep: Malplena GAME-indekso";
	}

	@Override
	public String mensajeErrorIndiceGameVacioFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La indekso <code>META-INF/featurecreep/game.list</code> ne enhavas erojn por ludaj JAR-dosieroj.</b>"
				+ "<br><br>Reelŝutu la kompletan pakaĵon por via versio de Minecraft. Se vi konstruas la pakaĵon, enmetu la ludajn JAR-dosierojn dum generado de la indekso.";
	}

	@Override
	public String nombreErrorEntradaGameInvalidaFeatureCreep() {
		return "FeatureCreep: Nevalida aŭ duobla GAME-ero";
	}

	@Override
	public String mensajeErrorEntradaGameInvalidaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Dosierindiko en la indekso GAME estas nevalida aŭ ripetiĝas.</b>"
				+ "<br><br>Restarigu la originalan pakaĵon. Se vi generis la indekson, korektu la protokolitan eron kaj regeneru ĝin kun validaj, unikaj dosierindikoj.";
	}

	@Override
	public String nombreErrorCargaGameAusenteFeatureCreep() {
		return "FeatureCreep: Mankas GAME-JAR";
	}

	@Override
	public String mensajeErrorCargaGameAusenteFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La indekso GAME referencas al JAR-dosiero mankanta en la pakaĵo.</b>"
				+ "<br><br>Reelŝutu la kompletan pakaĵon. Se vi konstruas ĝin, enmetu la nomitan dosieron ĉe la loko indikita en la indekso.";
	}

	@Override
	public String nombreErrorEnvoltorioGameFeatureCreep() {
		return "FeatureCreep: Inkluzivita envolvaĵo en GAME";
	}

	@Override
	public String mensajeErrorEnvoltorioGameFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Ero en GAME referencas al alia starta envolvaĵo anstataŭ la interna JAR-dosiero de la ludo.</b>"
				+ "<br><br>Uzu la distribuon por via lanĉilo aŭ ŝargilo. Se vi kreas la pakaĵon, direktu la indekson al la interna JAR-dosiero.";
	}

	@Override
	public String nombreErrorExtraccionFeatureCreep() {
		return "FeatureCreep: Elpaka eraro";
	}

	@Override
	public String mensajeErrorExtraccionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Dum starto ne eblis malpaki dosieron bezonatan de FeatureCreep.</b>"
				+ "<br><br>Legu la unuan kaŭzon en la protokolo kaj kontrolu la liberan spacon kaj skribpermeson en la provizora dosierujo de Java. Anstataŭigu difektitan arkivon.";
	}

	@Override
	public String nombreErrorEntornoVanillaFeatureCreep() {
		return "FeatureCreep: Mankas vanilla-medio";
	}

	@Override
	public String mensajeErrorEntornoVanillaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep ne trovis la originalan rultempon de Minecraft dum starto.</b>"
				+ "<br><br>Restarigu la kompletan distribuon por la ĝusta versio de Minecraft. Ne anstataŭigu ĝin per eltirita interna JAR-dosiero.";
	}

	@Override
	public String nombreErrorMetadatosFeatureCreep() {
		return "FeatureCreep: Nelegeblaj metadatumoj";
	}

	@Override
	public String mensajeErrorMetadatosFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep ne povis legi aŭ validigi metadatumojn de modulo.</b>"
				+ "<br><br>Kontrolu la dosieron kaj kaŭzon en la protokolo kaj reelŝutu la modifon. Se vi prizorgas ĝin, kontrolu la formaton de <code>module.xml</code> atendatan de via versio de FeatureCreep.";
	}

	@Override
	public String nombreErrorIdDuplicadoFeatureCreep() {
		return "FeatureCreep: Duobla identigilo";
	}

	@Override
	public String mensajeErrorIdDuplicadoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep trovis plurajn modulojn aŭ modifojn kun la sama identigilo.</b>"
				+ "<br><br>Serĉu la identigilon en la protokolo kaj kontrolu kopiojn enhavitajn en aliaj JAR-dosieroj. Konservu nur la kopion kongruan kun via ludinstanco.";
	}

	@Override
	public String nombreErrorDescubrimientoFeatureCreep() {
		return "FeatureCreep: Serĉo de modifoj malsukcesis";
	}

	@Override
	public String mensajeErrorDescubrimientoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep ne povis fini la serĉadon de modifoj en ĉi tiu medio.</b>"
				+ "<br><br>Legu la kaŭzan escepton, kontrolu ĉu la modifa dosierujo kaj la nomitaj dosieroj legeblas, kaj anstataŭigu arkivojn raportitajn kiel difektitajn.";
	}

	@Override
	public String nombreErrorTransformacionFeatureCreep() {
		return "FeatureCreep: Transformo malsukcesis";
	}

	@Override
	public String mensajeErrorTransformacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Transformilo ne povis prilabori la klason nomitan en la protokolo.</b>"
				+ "<br><br>Kontrolu ĉu la transformilo kongruas kun viaj versioj de Minecraft kaj FeatureCreep. Se ĝi ne estas nomita, reproduktu la problemon en kopio de la ludinstanco antaŭ ol forigi modifojn.";
	}

	@Override
	public String nombreErrorClaseRenombradaFeatureCreep() {
		return "FeatureCreep: Transformilo renomis klason";
	}

	@Override
	public String mensajeErrorClaseRenombradaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La transformitaj bajtoj enhavas klason kun alia duuma nomo ol atendite.</b>"
				+ "<br><br>Ĝisdatigu aŭ forigu la indikitan transformilon. Se vi verkas ĝin, konservu la originalan duuman nomon en la redonitaj bajtoj.";
	}

	@Override
	public String nombreErrorOpcionesInstalacionFeatureCreep() {
		return "FeatureCreep: Nekongruaj instalopcioj";
	}

	@Override
	public String mensajeErrorOpcionesInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Instalado de kliento kaj servilo estis petita per la sama rulo.</b>"
				+ "<br><br>Rulu la instalilon kun <code>--install-client</code> aŭ <code>--install-server</code> laŭ la celo, sed ne kun ambaŭ.";
	}

	@Override
	public String nombreErrorInstalacionFeatureCreep() {
		return "FeatureCreep: Instalo malsukcesis";
	}

	@Override
	public String mensajeErrorInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La instalilo de FeatureCreep ne povis fini la instaladon.</b>"
				+ "<br><br>Legu la escepton, kontrolu la skribpermeson kaj liberan spacon ĉe la celo kaj esploru ajnan nomitan dosieron antaŭ reprovo.";
	}

	@Override
	public String nombreErrorProveedorMixinFeatureCreep() {
		return "FeatureCreep: Malĝusta nombro de Mixin-provizantoj";
	}

	@Override
	public String mensajeErrorProveedorMixinFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Por starti sur Forge, FeatureCreep bezonas ĝuste unu provizanton de Mixin, sed trovis alian nombron.</b>"
				+ "<br><br>Restarigu la bibliotekojn de la postulata Forge-versio. Serĉu mankantan provizanton aŭ mane aldonitan kopion; ne forigu bibliotekojn hazarde.";
	}

	@Override
	public String nombreErrorIntegridadFeatureCreep() {
		return "FeatureCreep: Malĝusta SHA256";
	}

	@Override
	public String mensajeErrorIntegridadFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>La SHA-256 de la nomita dosiero ne kongruas kun la valoro atendata de FeatureCreep.</b>"
				+ "<br><br>Ne lanĉu la ludinstancon kun tiu dosiero. Anstataŭigu ĝin per fidinda kopio kaj komparu kun la publikigita kontrolsumo, se disponebla; ne malŝaltu la kontrolon.";
	}

	@Override
	public String nombreErrorMixinBootstrapFeatureCreep() {
		return "FeatureCreep: malsukceso de Mixin-inicialigo";
	}

	@Override
	public String mensajeErrorModDuplicadoRift() {
		return "<b style='color:#FF4444;'>Rift trovis duoblan modon.</b><p>Du modoj kunhavas la saman mod-ID-on, kio ne estas permesita. Rift ne povas ŝargi ambaŭ modojn.</p><p><b>Solvo:</b> Forigu unu el la duoblaj modoj.</p>";
	}

	@Override
	public String nombreErrorModDuplicadoRift() {
		return "Rift: duobla mod-ID";
	}

	@Override
	public String mensajeErrorRiftModJSONRift() {
		return "<b style='color:#FF4444;'>Rift ne povis legi riftmod.json.</b><p>La manifest-dosiero de modulo estas difektita aŭ mankas. Rift ne povas ŝargi la modon sen valida manifesto.</p><p><b>Solvo:</b> Reinstalu la modon, kiu mankas la riftmod.json-dosieron.</p>";
	}

	@Override
	public String nombreErrorRiftModJSONRift() {
		return "Rift: difektita mod-manifesto";
	}

	@Override
	public String mensajeErrorListenerRift() {
		return "<b style='color:#FF4444;'>Rift ne povis trovi aŭskultilan klason.</b><p>Modo referencas aŭskultilan klason, kiu ne ekzistas. Ĉi tio kutime estas kaŭzita de nesufiĉa aŭ difektita modo.</p><p><b>Solvo:</b> Ĝisdatigu aŭ forigu la modon, kiu referencas la mankantajn klasojn.</p>";
	}

	@Override
	public String nombreErrorListenerRift() {
		return "Rift: aŭskultila klaso ne trovita";
	}

	@Override
	public String mensajeErrorTransformadorAccesoRift() {
		return "<b style='color:#FF4444;'>Rift ne povis inicializi alirajn transformilojn.</b><p>Aliraj transformiloj modifas klasan videblecon por modoj. Sen ili, modoj ne povas aliri privatan kampo kaj metodojn.</p><p><b>Solvo:</b> Reinstalu Rift kaj la tuŝitajn modojn.</p>";
	}

	@Override
	public String nombreErrorTransformadorAccesoRift() {
		return "Rift: malsukceso de alira transformilo";
	}

	@Override
	public String mensajeAdvertenciaJarNoValidoRift() {
		return "<b style='color:#FFAA00;'>Rift trovis nevalidan JAR-dosieron.</b><p>Dosiero en la mod-dosierujo ne estas valida JAR. Rift preteriros ĝin kaj daŭre ŝargos aliajn modojn.</p><p><b>Solvo:</b> Forigu la difektitan dosieron el la mod-dosierujo.</p>";
	}

	@Override
	public String nombreAdvertenciaJarNoValidoRift() {
		return "Rift: nevalida JAR-dosiero (averto)";
	}

	@Override
	public String mensajeErrorJavaVersionM3L() {
		return "<b style='color:#FF4444;'>M3L postulas Java 7 aŭ poste.</b><p>Via Java-versio estas tro malnova por ruli la M3L-lancilon.</p><p><b>Solvo:</b> Ĝisdatigu al pli nova versio de Java.</p>";
	}

	@Override
	public String nombreErrorJavaVersionM3L() {
		return "M3L: Java-versio tro malnova";
	}

	@Override
	public String mensajeErrorMinecraftVersionNoInstaladaM3L() {
		return "<b style='color:#FF4444;'>M3L postulas, ke Minecraft estu unue instalita.</b><p>Instalu la bazan Minecraft-version antaŭ ol instali M3L.</p>";
	}

	@Override
	public String nombreErrorMinecraftVersionNoInstaladaM3L() {
		return "M3L: Minecraft ne instalita";
	}

	@Override
	public String mensajeErrorJSONLauncherM3L() {
		return "<b style='color:#FF4444;'>M3L ne povis legi la lancilan agordon.</b><p>La dosiero launcher_profiles.json estas difektita aŭ nealirebla. M3L ne povas starti sen valida agordo.</p><p><b>Solvo:</b> Restarigu aŭ rekreas la dosieron launcher_profiles.json.</p>";
	}

	@Override
	public String nombreErrorJSONLauncherM3L() {
		return "M3L: difektita lancila agordo";
	}

	@Override
	public String mensajeAdvertenciaOSNoDetectadoM3L() {
		return "<b style='color:#FFAA00;'>M3L ne povis detekti vian operacian sistemon.</b><p>M3L rekonas nur Windows, Mac kaj Linux. Ĝi eble uzos Linux kiel defaŭlton, kio povas kaŭzi vojaĵajn problemojn.</p>";
	}

	@Override
	public String nombreAdvertenciaOSNoDetectadoM3L() {
		return "M3L: operacia sistemo ne detektita (averto)";
	}

	@Override
	public String mensajeErrorMySQLConexionHMod() {
		return "<b style='color:#FF4444;'>HMod ne povis konekti al MySQL.</b><p>La konekto al la servila datumbazaro malsukcesis. Ĉiuj datumbazaraj operacioj malsukcesos.</p><p><b>Solvo:</b> Kontrolu, ke la MySQL-servilo funkcias kaj la konektaj agordoj estas ĝustaj.</p>";
	}

	@Override
	public String nombreErrorMySQLConexionHMod() {
		return "HMod: malsukceso de MySQL-konekto";
	}

	@Override
	public String mensajeErrorCargaPluginHMod() {
		return "<b style='color:#FF4444;'>HMod ne povis ŝargi kromprogramon.</b><p>Kromprogramo estas difektita, nesufiĉa aŭ mankas. La kromprogramo ne ŝargiĝos.</p><p><b>Solvo:</b> Kontrolu, ke ĉiuj kromprogramoj estas kongruaj kun via HMod-versio.</p>";
	}

	@Override
	public String nombreErrorCargaPluginHMod() {
		return "HMod: malsukceso de kromprograma ŝargo";
	}

	@Override
	public String mensajeErrorGrupoPorDefectoHMod() {
		return "<b style='color:#FF4444;'>HMod ne havas defaŭltan grupon agorditan.</b><p>Almenaŭ unu grupo devas esti markita kiel defaŭlta grupo. Sen ĝi, novaj ludantoj ne povas esti ĝuste asignitaj.</p><p><b>Solvo:</b> Marku grupon kiel DefaultGroup en via HMod-agordo.</p>";
	}

	@Override
	public String nombreErrorGrupoPorDefectoHMod() {
		return "HMod: neniu defaŭlta grupo";
	}

	@Override
	public String mensajeAdvertenciaPluginHookHMod() {
		return "<b style='color:#FFAA00;'>Escepto en HMod-kromprograma gancio.</b><p>Kromprogramo lanĉis escepton dum gancia voko. La servilo daŭre funkcias, sed la funkcio de la tuŝita kromprogramo eble estas difektita.</p><p><b>Solvo:</b> Ĝisdatigu aŭ anstataŭigu la tuŝitan kromprogramon.</p>";
	}

	@Override
	public String nombreAdvertenciaPluginHookHMod() {
		return "HMod: escepto en kromprograma gancio (averto)";
	}

	@Override
	public String mensajeErrorInicializacionModLoader() {
		return "<b style='color:#FF4444;'>ModLoader ne povis inicialiĝi.</b><p>ModLoader ne povis starti pro reflektaj eraroj, versia nesufiĉo aŭ difektitaj modoj. La ludo ne ŝargos modojn.</p><p><b>Solvo:</b> Kontrolu, ke ModLoader kaj ĉiuj modoj estas kongruaj kun via Minecraft-versio.</p>";
	}

	@Override
	public String nombreErrorInicializacionModLoader() {
		return "ModLoader: malsukceso de inicialigo";
	}

	@Override
	public String mensajeErrorCargaModModLoader() {
		return "<b style='color:#FF4444;'>ModLoader ne povis ŝargi modon.</b><p>Modo estas difektita, nesufiĉa aŭ havas kodajn erarojn. Ĝi ne ŝargiĝos.</p><p><b>Solvo:</b> Forigu aŭ ĝisdatigu la difektitan modon.</p>";
	}

	@Override
	public String nombreErrorCargaModModLoader() {
		return "ModLoader: malsukceso de moda ŝargo";
	}

	@Override
	public String mensajeErrorDependenciaModuloModLoader() {
		return "<b style='color:#FF4444;'>ModLoader mankas dependeco.</b><p>Modo postulas alian modon, kiu ne estas instalita. La modo ne ŝargiĝos sen siaj dependecoj.</p><p><b>Solvo:</b> Instalu la necesajn dependecajn modojn.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloModLoader() {
		return "ModLoader: mankanta dependeco";
	}

	@Override
	public String mensajeErrorCargaModMeddle() {
		return "<b style='color:#FF4444;'>Meddle ne povis ŝargi modon.</b>"
				+ "<p>La tweak- aŭ transform-klaso ne ŝargiĝis aŭ startiĝis, aŭ mankas bezonataj dependecoj.</p>";
	}

	@Override
	public String nombreErrorCargaModMeddle() {
		return "Meddle: modŝarga eraro";
	}

	@Override
	public String mensajeErrorCargaModSnapLoader() {
		return "<b style='color:#FF4444;'>SnapLoader ne povis ŝargi modon.</b>"
				+ "<p>La tweak-klaso ne ŝargiĝis aŭ startiĝis, aŭ mankas bezonataj dependecoj.</p>";
	}

	@Override
	public String nombreErrorCargaModSnapLoader() {
		return "SnapLoader: modŝarga eraro";
	}

	@Override
	public String mensajeErrorFatalLaunchWrapper(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>LaunchWrapper ne povis startigi la ludon.</b>"
				+ "<p>Netraktita escepto atingis la lanĉan vojon de LaunchWrapper, do ludkomencigo ne finiĝis kaj la ĉefa menuo aŭ servilo ne startis. Kontrolu la escepton kaj ĝian plej profundan kaŭzon; komencu per la nomita modo aŭ dependeco, ĉar la lanĉilo eble nur raportas la problemon.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Escepto: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalLaunchWrapper() {
		return "LaunchWrapper: fatala startiga eraro";
	}

	@Override
	public String mensajeErrorFatalModLauncher(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Lanĉo haltis pro fatala escepto atinginta ModLauncher.</b>"
				+ "<p>Netraktita escepto en la ĉefa lanĉa vojo haltigis ludkomencigon antaŭ ol startis la kliento aŭ servilo. Kontrolu la plej profundan kaŭzon kaj la unuajn modajn aŭ Forge-vokojn; ModLauncher eble nur transdonis la escepton.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Escepto: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalModLauncher() {
		return "ModLauncher: fatala startiga eraro";
	}

	@Override
	public String mensajeErrorFatalNeoForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>NeoForge haltigis lanĉon post fatala fiasko dum malkovro, dependeckontrolo aŭ inicialigo de modoj.</b>"
				+ "<p>Modŝargado ne finiĝis, do la kliento aŭ servilo ne povis starti. Kontrolu nomitajn modojn, dependecojn kaj metadatumojn; la raporto ne aŭtomate kulpigas NeoForge mem.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Protokola detalo: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicializacionModFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric trovis fatalan eraron dum modula inicialigo kaj haltigis la lanĉon. Kontrolu la unuan kaŭzon; se raporto nomas provizanton, komencu per tiu modo." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Rilataj protokolaj linioj: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorOverridesDependenciasFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric ne povis analizi la agordon de dependecaj anstataŭigoj kaj haltigis modulan ŝargadon. Korektu aŭ forigu malvalidajn erojn en fabric_loader_dependencies.json." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Rilataj protokolaj linioj: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicioMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric ne povis voki la lanĉan enirejon de Minecraft. La escepta ĉeno montras ĉu la kaŭzo estas ŝargilo, modo aŭ medio; ĉi tiu mesaĝo sola ne atribuas kulpon." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Rilataj protokolaj linioj: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorCrashMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "La erartraktilo de Fabric raportas fiaskon de Minecraft dum rulado. Kontrolu la plej profundan kaŭzon kaj la unuajn ludajn aŭ modajn kadrojn; tio ne estas eraro de ŝargila agordo." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Rilataj protokolaj linioj: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorInicializacionModFabric() {
		return "Fabric: fatala eraro dum modula inicialigo";
	}

	@Override
	public String nombreErrorOverridesDependenciasFabric() {
		return "Fabric: eraro dum analizo de dependecaj anstataŭigoj";
	}

	@Override
	public String nombreErrorInicioMinecraftFabric() {
		return "Fabric: malsukcesa starto de Minecraft";
	}

	@Override
	public String nombreErrorCrashMinecraftFabric() {
		return "Fabric: Minecraft paneis dum rulado";
	}

	@Override
	public String nombreErrorFatalNeoForge() {
		return "NeoForge: fatala eraro dum ŝargado de modoj";
	}

	@Override
	public String mensajeErrorFatalMCForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Forge haltigis lanĉon post fatala fiasko dum modŝargado.</b>"
				+ "<p>La fiasko povas okazi dum malkovro de modoj, dependeckontrolo, kreado de modaj ujoj aŭ vivcikla evento. Kontrolu la nomitan modon kaj dependecojn antaŭ ol kulpigi Forge mem.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Protokola detalo: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalMCForge() {
		return "Forge: fatala eraro dum ŝargado de modoj";
	}

	@Override
	public String mensajeErrorCongelamientoVisceral(String duracion) {
		return "<b style='color:#" + config.obtenerColorError() + "'>La frostkontrolilo de Visceral registris, ke Minecraft ne desegnis kadron dum "
				+ (duracion == null || duracion.isEmpty() ? "longa intervalo" : duracion)
				+ ". La kliento ne povis ĝisdatigi la ekranon, do la ludo povas ne plu respondi; se la blokiĝo ne finiĝas, la ludo povas resti frostigita kaj bezoni devigan fermon aŭ panei.</b>"
				+ "<p>Kontrolu la fadenajn momentfotojn en la originala protokolo por blokitaj vokoj aŭ atendado de seruroj. Ĉi tiu raporto sola ne pruvas, ke Visceral aŭ alia mod kaŭzis la problemon.</p>";
	}

	@Override
	public String nombreErrorCongelamientoVisceral() {
		return "Visceral: longdaŭra ludfrostiĝo (eraro)";
	}

	@Override
	public String mensajeAdvertenciaCanalInvalidoModLoader() {
		return "<b style='color:#FFAA00;'>Nevalida kanala nomo en ModLoader.</b><p>Modo registris pakettkanalon kun tro longa nomo (≥ 16 signoj). La pakettkomunikado de ĉi tiu modo eble ne ĝuste funkcios.</p><p><b>Solvo:</b> Ĝisdatigu la modon por uzi pli kortuĝan kanalan nomon.</p>";
	}

	@Override
	public String nombreAdvertenciaCanalInvalidoModLoader() {
		return "ModLoader: nevalida kanala nomo (averto)";
	}

	@Override
	public String mensajeErrorRegistroPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>Malsukceso de ModLoaderMP-paketta registrado.</b><p>La registrado de Packet230 per reflekto malsukcesis, kutime pro versia nesufiĉo. La multluda reto ne funkcios.</p><p><b>Solvo:</b> Certigu, ke ModLoaderMP kongruas kun via Minecraft-versio.</p>";
	}

	@Override
	public String nombreErrorRegistroPacketModLoaderMP() {
		return "ModLoaderMP: malsukceso de paketta registrado";
	}

	@Override
	public String mensajeErrorEntidadPersonalizadaModLoaderMP() {
		return "<b style='color:#FF4444;'>Malsukceso de ModLoaderMP-personigita ento.</b><p>Personigita ento ne povis esti inicializita dum multludado. La ento ne aperos en la ludo.</p><p><b>Solvo:</b> Kontrolu, ke la modo provizanta la enton estas kongrua.</p>";
	}

	@Override
	public String nombreErrorEntidadPersonalizadaModLoaderMP() {
		return "ModLoaderMP: malsukceso de personigita ento";
	}

	@Override
	public String mensajeErrorModNuloModLoaderMP() {
		return "<b style='color:#FF4444;'>Nula moda referenco en ModLoaderMP.</b><p>Modo vokis sendPacket aŭ sendKey per nula referenco. Ĉi tio estas programada eraro en la modo.</p><p><b>Solvo:</b> Ĝisdatigu aŭ anstataŭigu la modon kun la nula referenca eraro.</p>";
	}

	@Override
	public String nombreErrorModNuloModLoaderMP() {
		return "ModLoaderMP: nula moda referenco";
	}

	@Override
	public String mensajeErrorDatosPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP-pakettaj datumoj tro grandaj.</b><p>Paketo enhavas pli ol 65535 elementojn, superante la maksimuman grandon. La paketo ne povas esti sendita.</p><p><b>Solvo:</b> Ĝisdatigu la modon sendantan tro grandajn paketojn.</p>";
	}

	@Override
	public String nombreErrorDatosPacketModLoaderMP() {
		return "ModLoaderMP: pakettaj datumoj tro grandaj";
	}

	@Override
	public String mensajeAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "<b style='color:#FFAA00;'>Duobla registrado en ModLoaderMP.</b><p>GUI-inventara tipo aŭ enta ID estis registrita dufoje. La dua registrado estas ignorita.</p><p><b>Solvo:</b> Kontrolu ĉu estas konflikta modoj.</p>";
	}

	@Override
	public String nombreAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "ModLoaderMP: duobla registrado (averto)";
	}

	@Override
	public String mensajeErrorPluginInvalidoCanary() {
		return "<b style='color:#FF4444;'>Nevalida kromprogramo en Canary/Neptune.</b><p>Canary ne povis ŝargi kromprogramon ĉar ĝi estas difektita, havas malformitan Canary.inf-dosieron aŭ la specifita ĉefa klaso ne ekzistas.</p><p><b>Solvo:</b> Kontrolu, ke la kromprogramo estas kongrua kun via Canary/Neptune-versio kaj ne estas difektita.</p>";
	}

	@Override
	public String nombreErrorPluginInvalidoCanary() {
		return "Canary/Neptune: nevalida kromprogramo";
	}

	@Override
	public String mensajeErrorDependenciaPluginCanary() {
		return "<b style='color:#FF4444;'>Mankanta kromprograma dependeco en Canary/Neptune.</b><p>Kromprogramo deklaras dependecon, kiu ne estas instalita sur la servilo. La kromprogramo ne povas ŝargiĝi sen siaj dependecoj.</p><p><b>Solvo:</b> Instalu la necesajn dependecojn por la kromprogramo.</p>";
	}

	@Override
	public String nombreErrorDependenciaPluginCanary() {
		return "Canary/Neptune: mankanta kromprograma dependeco";
	}

	@Override
	public String mensajeErrorConsistenciaHookCanary() {
		return "<b style='color:#FF4444;'>Eraro de gancia subskribo en Canary/Neptune.</b><p>Kromprogramo registris gancian metodon per malĝusta subskribo. @HookHandler-metodoj devas havi ekzakte 1 parametron, kiu estas subtipo de Hook.</p><p><b>Solvo:</b> Ĝisdatigu aŭ anstataŭigu la kromprogramon kaŭzantan ĉi tiun eraron.</p>";
	}

	@Override
	public String nombreErrorConsistenciaHookCanary() {
		return "Canary/Neptune: malĝusta gancia subskribo";
	}

	@Override
	public String mensajeAdvertenciaEjecucionHookCanary() {
		return "<b style='color:#FFAA00;'>Escepto en gancio de Canary/Neptune.</b><p>Kromprogramo lanĉis escepton dum prilaborado de evento (gancio). La servilo daŭre funkcias, sed la funkcio de la tuŝita kromprogramo eble estas difektita.</p><p><b>Solvo:</b> Ĝisdatigu aŭ anstataŭigu la kromprogramon kaŭzantan ĉi tiun escepton.</p>";
	}

	@Override
	public String nombreAdvertenciaEjecucionHookCanary() {
		return "Canary/Neptune: escepto en gancio (averto)";
	}

	@Override
	public String mensajeErrorBaseDeDatosCanary() {
		return "<b style='color:#FF4444;'>Datumbara eraro en Canary/Neptune.</b><p>Canary ne povis aliri la datumbaron. Ĉi tio povas esti kaŭzita de malsukcesa konekto, difektita datumbara adaptilo aŭ malĝusta agordo.</p><p><b>Solvo:</b> Kontrolu la datumbaran agordon kaj ke la adaptilo estas kongrua.</p>";
	}

	@Override
	public String nombreErrorBaseDeDatosCanary() {
		return "Canary/Neptune: datumbara eraro";
	}

	@Override
	public String mensajeErrorComandoCanary() {
		return "<b style='color:#FF4444;'>Komanda eraro en Canary/Neptune.</b><p>Komando ne povis registriĝi. Ĉi tio povas esti kaŭzita de mankanta gepatra komando, duobla komando registrita de alia kromprogramo aŭ komanda sistema eraro.</p><p><b>Solvo:</b> Kontrolu komandajn konfliktojn inter kromprogramoj.</p>";
	}

	@Override
	public String nombreErrorComandoCanary() {
		return "Canary/Neptune: komanda eraro";
	}

	@Override
	public String nombreProblemaModFaltaCaracteristicaJava() {
		return "Modo kun neplenumita Gxava postulo";
	}

	@Override
	public String problemaModFaltaCaracteristicaJava(String mod, String idMod, String caracteristica,
			String minimo, String maximo, String actual) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "La modo '" + mod + "' (" + idMod + ") postulas la funkcion '" + caracteristica + "': necesas "
				+ minimo + " aux pli kaj malpli ol " + maximo + ", sed la havebla versio estas " + actual + ".</b>"
				+ "<br><br>"
				+ "<b>Solvo:</b> instalu Gxavan version kiu plenumas la postulon aux gxisdatigu forigu la modon.";
	}

	@Override
	public String ejemplosConfig() {
		return "Ekzemplo";
	}

	@Override
	public String mostrarEjemplosConfig() {
		return "Montri agordajn ekzemplojn en la flanka panelo";
	}

	@Override
	public String todosTiposConfig() {
		return "Ĉiuj";
	}

	@Override
	public String tipoBooleanoConfig() {
		return "Bulea valoro";
	}

	@Override
	public String tipoEnteroConfig() {
		return "Entjero";
	}

	@Override
	public String tipoEnteroLargoConfig() {
		return "Longa entjero";
	}

	@Override
	public String tipoDecimalConfig() {
		return "Dekuma nombro";
	}

	@Override
	public String tipoTextoConfig() {
		return "Teksto";
	}
	@Override
	public String claveSubnodoNoDisponible() {
		return "Enigu novan nemalplenan ŝlosilon.";
	}

}
