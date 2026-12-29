package com.asbestosstar.crashdetector.idioma;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.Verificaciones;

public class Coreano implements Idioma {
	private final Config config = Config.obtenerInstancia();

	@Override
	public String codigo() {
		// TODO Auto-generated method stub
		return "ko";
	}

	@Override
	public String nombre_del_idioma_espanol_minusculas_ascii() {
		return "coreano";
	}

	@Override
	public String nombre_del_idioma() {
		return "한국어";
	}

	@Override
	public Path imagen_bandera() {
		return Statics.carpeta.resolve("imagenes").resolve("bandera_corea.png");
	}

	@Override
	public String carpeta_de_mods_no_valido() {
		return "<span style='color:#" + config.obtenerColorError() + "'>잘못된 mods 폴더</span>";
	}

	@Override
	public String no_se_donde_esta_jar() {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + Statics.nombre_cd.obtener()
				+ "의 JAR 파일을 찾을 수 없습니다</span>";
	}

	@Override
	public String buscando_para_pid(long pid) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>PID 검색 중: " + String.valueOf(pid) + "</span>";
	}

	@Override
	public String pid_esta_muerto(long pid) {
		return "<span style='color:#" + config.obtenerColorAdvertencia() + "'>(PID: " + String.valueOf(pid)
				+ ") 종료되었습니다!</span>";
	}

	@Override
	public String no_tenemos_jvm() {
		return "<span style='color:#" + config.obtenerColorError() + "'>JVM 없음</span>";
	}

	@Override
	public String problema_con_graficas_ati() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>ATI/AMD 드라이버를 업데이트하면 도움이 될 수 있습니다. 이를 해결하려면 다음 가이드를 읽으세요: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace()
				+ "'>드라이버 업데이트 가이드</a> https://www.amd.com/ko/support/download/drivers.html 다운로드 </span>";
	}

	@Override
	public String problema_con_graficas_nouveau() {
		return "<span style='color:#" + config.obtenerColorAdvertencia()
				+ "'>일부旧버전에서 Nouveau 그래픽 카드의 초기 로드 화면에서때때로문제가 발생합니다.</span>";
	}

	@Override
	public String problema_con_graficas_general() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>그래픽 카드 드라이버에 문제가 있습니다. AMD/ATI GPU 또는 APU를 사용하는 경우 AMD 그래픽 드라이버를 업데이트하십시오. NVIDIA 그래픽 카드를 사용하는 경우 게임 및 모든 javaw.exe 인스턴스를獨立显卡로 설정하십시오. 이 가이드를 읽으십시오: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>드라이버 업데이트 가이드</a></span>";
	}

	@Override
	public String fmlEarlyWindow() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>FML 초기 창 로드에 실패했습니다. 수정하려면 (.minecraft/config/fml.toml)로 이동하여 earlyWindowProvider를 \"none\"으로 설정하십시오. Mac M1을 사용하는 경우 Intel x64 버전이 아닌 ARM 버전 Java를 사용 중인지 확인하십시오. 이것은 또한 드라이버가 오래된 경우의 일반적인 문제입니다. Windows를 사용 중이고 이 설정을 사용하지 않으면 이 가이드를 참조하십시오: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>드라이버 업데이트 가이드</a></span>";
	}

	@Override
	public String no_tienes_las_dependencias_necesarias() {
		return "<span style='color:#" + config.obtenerColorError() + "'>필요한 의존성이 없습니다:</span>";
	}

	@Override
	public String linea_de_dependencia(String linea) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>"
				+ linea.replace("Requested by", "요청자").replace("Expected range", "예상 범위") + "</span>";
	}

	@Override
	public String local_headless(String archivo) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>" + Statics.nombre_cd.obtener()
				+ " 보고서는 여기에서 확인할 수 있습니다 <a href='" + archivo + "' style='color:#" + config.obtenerColorEnlace()
				+ "'>보고서 보기</a></span>";
	}

	@Override
	public String texto_de_gui() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>" + Statics.nombre_cd.obtener()
				+ "의 GUI 인터페이스입니다. 게임이 정상적으로 종료된 경우 이 인터페이스를 무시하십시오.</span>";
	}

	@Override
	public String texto_de_boton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorBoton() + "'>보고서 보기</span>";
	}

	@Override
	public String texto_debajo_de_buton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>브라우저에서 로컬 보고서를 확인합니다.</span>";
	}

	@Override
	public String texto_de_buton_compartir_enlace() {
		return "보고서 공유";
	}

	@Override
	public String texto_debajo_de_buton_compartir_enlace() {
		return "보고서 공유. 로그가 securelogger.net에 업로드되고 보고서가 다른 사이트에 업로드됩니다.";
	}

	@Override
	public String problematico_jar() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>문제 있는 JAR 파일 감지(FATAL 우선, 그 다음은 고우선순위 및 低우선순위):</b>";
	}

	@Override
	public String nivel() {
		return "<b style='color:#" + config.obtenerColorError() + "'> 등급:</b> ";
	}

	@Override
	public String posibilidad_fatal() {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적일 수 있음:</b> ";
	}

	@Override
	public String modids_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>문제 있는 ModID 감지(FATAL 우선, 그 다음은 低우선순위 및 低우선순위):</b>";
	}

	@Override
	public String packages_problematicos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>문제 있는 패키지 감지(FATAL 우선, 그 다음은 低우선순위 및 低우선순위):</b>";
	}

	@Override
	public String falta_de_clases_fatales() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>치명적인 클래스(FATAL) 오류가 있습니다. 매우 심각한 문제이며, 주로 잘못된 CoreMod 또는 치명적인 의존성 문제에서 발생합니다. QuickFix를 사용하여 치명적 클래스를 가진 모드를 탐지할 수 있습니다. 감지된 누락된 치명적 클래스:</b>";
	}

	@Override
	public String corchetes_ondulados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>{} 내용(가장 중요한 내용이 상단에 있으며 처음 20개만 표시됨):</b>";
	}

	@Override
	public String config_spongemixin_problematico() {
		return "<b style='color:#" + config.obtenerColorError() + "'>문제 있는 SpongeMixin 구성 감지: " + "</b>";
	}

	@Override
	public String module_resolution_exception() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>중복된 패키지를 가진 모드가 있습니다. JAR 파일에서 중복된 패키지(폴더)를 삭제하여 해결할 수 있습니다. WinRAR나 7z 같은 압축 프로그램으로 JAR 파일을 열 수도 있고, 파일 확장자를 .jar에서 .zip으로 바꾼 후 폴더를 삭제하고 다시 .jar 확장자로 변경할 수도 있습니다.</span>";
	}

	@Override
	public String modlauncher_mods_duplicado(String linea) {
		return "<b style='color:#" + config.obtenerColorError() + "'>중복 Mods 감지</b> "
				+ linea.replace("from mod files", "mod 파일에서");
	}

	@Override
	public String mcforge_mod_sospechoso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>MinecraftForge에서 의심스러운 mod 문제 감지:</b> ";
	}

	@Override
	public String lithostichctov() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>CTOV에는 lithostitched가 필요합니다. 여기에서 설치할 수 있습니다: <a href='https://www.curseforge.com/minecraft/mc-mods/lithostitched' style='color:#"
				+ config.obtenerColorEnlace() + "'>Lithostitched</a></b>";
	}

	@Override
	public String necesitasSodiumParaIris() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Iris 셰이더 또는 Oculus를 사용하려면 SODIUM 또는 다른 로더의 호환 버전(Rubidium, Embedium, Bedium)이 필요합니다</b>";
	}

	@Override
	public String kubeJSResourcePack(String mod_nombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>KubeJS 확장에 문제가 있습니다 </b>" + mod_nombre;
	}

	@Override
	public String problema_con_graficas_nvidia_windows_viejo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Windows 11 이전 버전에서 NVIDIA 드라이버 문제 감지됨."
				+ "</span><br/><br/>" + "Minecraft(및 현재 JVM)이 전용 NVIDIA GPU를 사용하도록 하려면 다음 단계를 따르세요:<br/><br/>"
				+ "1. <strong>Java 실행 파일 식별하기:</strong><br/>" + "   - 이 프로그램은 다음 Java 실행 파일을 사용 중입니다: "
				+ obtenerRutaJava() + "<br/>"
				+ "   - 특정 경로가 보이지 않는 경우, 시스템에서 'java.exe'를 검색하여 Java 실행 파일을 찾을 수 있습니다.<br/><br/>"
				+ "2. <strong>NVIDIA 제어판 열기:</strong><br/>"
				+ "   - 바탕 화면에서 마우스 오른쪽 버튼을 클릭하고 'NVIDIA 제어판'을 선택하세요.<br/><br/>"
				+ "3. <strong>선호하는 GPU 설정하기:</strong><br/>" + "   - NVIDIA 제어판에서 '3D 설정 관리'로 이동합니다.<br/>"
				+ "   - '프로그램 설정' 옵션을 선택합니다.<br/>" + "   - '추가'를 클릭하고 앞서 식별한 Java 실행 파일(ex.: 'java.exe')을 찾습니다.<br/>"
				+ "   - '고성능 NVIDIA 프로세서'를 사용하도록 설정되었는지 확인합니다.<br/><br/>" + "4. <strong>변경 사항 저장하기:</strong><br/>"
				+ "   - 변경 사항을 적용하고 NVIDIA 제어판을 닫습니다.<br/><br/>" + "5. <strong>Minecraft 재시작하기:</strong><br/>"
				+ "   - Minecraft를 재시작하여 변경 사항을 적용합니다.<br/><br/>"
				+ "Windows Server 2022 또는 Windows 10을 사용 중인 경우, 최신 NVIDIA 드라이버가 설치되어 있는 한 이러한 단계는 유효합니다.<br/><br/>"
				+ "참고: NVIDIA 제어판을 찾을 수 없는 경우, NVIDIA 드라이버가 올바르게 설치되어 있는지 확인하세요.";
	}

	@Override
	public String problema_con_graficas_nvidia_windows_nuevo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Windows 11/Server 2025 이후 버전에서 NVIDIA 드라이버 문제 감지됨." + "</span><br/><br/>"
				+ "Minecraft(및 현재 JVM)이 전용 NVIDIA GPU를 사용하도록 하려면 다음 단계를 따르세요:<br/><br/>"
				+ "1. <strong>Java 실행 파일 식별하기:</strong><br/>" + "   - 이 프로그램은 다음 Java 실행 파일을 사용 중입니다: "
				+ obtenerRutaJava() + "<br/>"
				+ "   - 특정 경로가 보이지 않는 경우, 시스템에서 'java.exe'를 검색하여 Java 실행 파일을 찾을 수 있습니다.<br/><br/>"
				+ "2. <strong>설정 앱 열기:</strong><br/>" + "   - <code>Win + I</code> 키를 눌러 설정 앱을 엽니다.<br/>"
				+ "   - <strong>시스템 > 디스플레이 > 그래픽</strong>으로 이동합니다.<br/><br/>"
				+ "3. <strong>선호하는 GPU 설정하기:</strong><br/>" + "   - '그래픽' 섹션에서 '기본 그래픽 설정'을 클릭합니다.<br/>"
				+ "   - '데스크톱 앱'을 선택하고 '찾아보기'를 클릭합니다.<br/>" + "   - 앞서 식별한 Java 실행 파일(ex.: 'java.exe')을 찾아 선택합니다.<br/>"
				+ "   - 추가 후, 목록에서 Java 애플리케이션을 선택하고 '고성능(NVIDIA)'을 사용하도록 설정합니다.<br/><br/>"
				+ "4. <strong>변경 사항 저장하기:</strong><br/>" + "   - 변경 사항을 적용하고 설정 앱을 닫습니다.<br/><br/>"
				+ "5. <strong>Minecraft 재시작하기:</strong><br/>" + "   - Minecraft를 재시작하여 변경 사항을 적용합니다.<br/><br/>"
				+ "Windows 11 또는 Windows Server 2025+를 사용 중인 경우, 최신 NVIDIA 드라이버가 설치되어 있는 한 이러한 단계는 유효합니다.<br/><br/>"
				+ "참고: 그래픽 설정 옵션을 찾을 수 없는 경우, NVIDIA 드라이버가 올바르게 설치되어 있는지 확인하세요.";
	}

	@Override
	public String segundo60Tick() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>서버 또는 월드의 틱이 60초 이상입니다. 이는 모드가 서버를 느리게 만들거나 하드웨어가 너무 약한 경우일 수 있습니다.</b>";
	}

	@Override
	public String noTieneMemoria() {
		return "<b style='color:#" + config.obtenerColorError() + "'>충분한 RAM/메모리가 없습니다. 더 많은 메모리를 할당해야 합니다.</b>";
	}

	@Override
	public String theseus() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Theseus는 또한 모드를 삭제하려 할 때 실패하는 등의 추가적인 문제가 있습니다. mrpack 파일을 사용해야 한다면, Prism Launcher(modrinth.com 전용), ATLauncher(modrinth.com 전용), 또는 Hello Minecraft Launcher(modrinth.com 및 bbsmc.net 지원)와 같은 다른 런처를 사용할 수 있습니다.</b>";
	}

	@Override
	public String noTieneConsolaDeLauncherCursedForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>\"런처 시작 건너뛰기\"(CurseForge 앱)를 사용 중입니다. 이로 인해 감지하기 어려운 문제가 발생할 수 있습니다. 이는 구형 CurseForge 앱이나 최신 버전의 \"런처 시작 건너뛰기\" 옵션 때문입니다. 이를 비활성화하고 CurseForge 설정에서 \"Mojang 런처\"를 사용하세요. Claws of Berk의 영문 영상(1분 11초 부분)을 "
				+ "<a href='https://youtu.be/g847O_2LjoE?si=8Y_oj3zyyhYTrSkv&t=71' style='color: inherit;'>여기서</a> 확인할 수 있습니다.</b>";
	}

	@Override
	public String faltar_de_clases_advertencia() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>경고: 누락된 클래스가 감지되었습니다(경고 수준). 일반적으로 괜찮지만 항상 안전한 것은 아닙니다. 치명적인 클래스 오류와는 다릅니다. 주요 원인으로는 잘못된 CoreMod 또는 누락된 의존성 등이 있습니다. QuickFix를 사용하여 누락된 클래스가 있는 모드를 탐지할 수 있습니다. 감지된 누락된 클래스:</b>";
	}

	@Override
	public String noResultados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>결과 없음</b>";
	}

	@Override
	public String ubicacionesDeLogs() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>로그 위치:</b>";
	}

	@Override
	public String infoDeVerificaciones() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>여기에 당신의 검사 결과가 있습니다. 천천히 진행하세요. 일반적으로 올바른 원인은 검사 1 또는 2에 있습니다. 나머지(오류 3 이상)는 확인용으로 사용할 수 있지만, 대개 연쇄 오류이므로 무시해도 됩니다. 오류는 계층적으로 발생하므로 핵심 문제를 해결하면 이 특정 오류가 해결됩니다. 하지만 내일 현재 오류와 관련 없는 새로운 오류가 다시 나타날 수 있습니다. 왜냐하면 한 오류가 다른 오류의 콘솔 표시를 막을 수 있기 때문입니다.</b>";
	}

	@Override
	public String versionDeJava() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>1.17-1.20.4 버전은 Java 17을 사용하고, 그 이상의 버전은 Java 21을 사용하세요. 이전 버전은 Java 8을 사용하세요. [가이드](https://mikumikudance.jp/index.php?title=Installing_Java_For_Minecraft). 여전히 문제가 있다면 일부 모드 파일이 너무 오래되었거나 너무 최신일 수 있습니다.</b>";
	}

	@Override
	public String java22() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Java 22 이상은 ASM이 오래되어 1.20.5 미만의 Minecraft 버전에서는 대부분의 모드 로더에서 작동하지 않습니다.</b>" + versionDeJava();
	}

	@Override
	public String javaObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Java는 오래되었습니다 </b>" + versionDeJava();
	}

	@Override
	public String jpms_modules_faltas(String mod_necesitas, String submod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>JPMS 모듈 " + mod_necesitas + " 을(를) " + submod
				+ " 에서 가져와야 합니다</b>";
	}

	@Override
	public String null_pointer_error(String metodo, String objeto) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + metodo + "을(를) 호출할 수 없습니다. 이유: " + objeto
				+ "이(가) null입니다</b>";
	}

	@Override
	public String analisisAvanzado() {
		return "고급 분석";
	}

	@Override
	public String seleccionarCarpeta() {
		return "폴더 선택";
	}

	@Override
	public String cadenaBusqueda() {
		return "검색 문자열";
	}

	@Override
	public String usarRegex() {
		return "정규식 사용";
	}

	@Override
	public String ignorarMayusculas() {
		return "대소문자 무시";
	}

	@Override
	public String buscar() {
		return "검색";
	}

	@Override
	public String busquedaEnProgreso() {
		return "검색 진행 중";
	}

	@Override
	public String noSeEncontraronResultados() {
		return "결과를 찾을 수 없음";
	}

	@Override
	public String errorBusqueda() {
		return "검색 오류";
	}

	@Override
	public String omitirYCerrar() {
		return "건너뛰고 닫기";
	}

	@Override
	public String guardarYCerrar() {
		return "저장하고 닫기";
	}

	@Override
	public String pegaLosRegistrosAqui() {
		return "로그를 여기에 붙여넣기";
	}

	@Override
	public String archivo() {
		return "파일";
	}

	@Override
	public String incluir() {
		return "포함";
	}

	@Override
	public String abrir() {
		return "열기";
	}

	@Override
	public String endpointDeInforme() {
		return "보고서 엔드포인트";
	}

	@Override
	public String sitoDeLogging() {
		return "로그 기록 사이트:";
	}

	@Override
	public String apiDeLogging() {
		return "로그 API:";
	}

	@Override
	public String anonimizarRegistros() {
		return "로그 익명화";
	}

	@Override
	public String botonDeCompartirInforme() {
		return "보고서 및 선택한 모든 로그 공유";
	}

	@Override
	public String arco() {
		return "이 대화상자는 SecureLogger API를 사용하여 "
				+ "<a href=\"https://securelogger.net\">securelogger.net</a>에 로그를 공유할 수 있게 해줍니다. 보고서 공유 버튼을 누르면, "
				+ "보고서가 선택된 엔드포인트(asbestosstar.egoism.jp, 기본값)로 전송됩니다(하단에서 변경 가능). "
				+ "선택한 모든 로그를 보고서와 함께 공유할 수 있습니다. 업로드를 원하지 않으시면 이 대화상자를 사용하지 마십시오! "
				+ "공식 엔드포인트(<a href=\"https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb\">https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb</a>)에서는 보고서를 처리하지 않으며, "
				+ "허용되지 않은 링크만 제거합니다. 소스 코드는 여기 있습니다: <a href=\"https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/crash_detector_servidor.rb\">소스 코드</a>. "
				+ "이는 단지 오류 정보와 로그 링크를 표시하기 위한 것입니다. 그러나 동일한 방식을 따르지 않을 수 있는 사용자 정의 엔드포인트도 사용 가능합니다. " + "현재 보고서 사이트는 "
				+ Config.obtenerInstancia().obtenerSitoDeInformes() + ", 로그 사이트는 "
				+ Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado() + "를 사용 중입니다. "
				+ "개별 로그 이름 옆의 공유 버튼을 눌러 보고서 없이 개별 로그만 공유할 수도 있습니다; " + "로그는 선택된 로그 사이트로 전송됩니다. "
				+ Statics.nombre_cd.obtener() + "는 기본적으로 로그 익명화 기능을 제공하며, 사용자 이름, UUID, "
				+ "액세스 토큰, 세션 ID, IP 주소 등을 제거하려 시도합니다. 그러나 완벽하지 않으며, 모드팩 제작자가 이를 비활성화할 수도 있습니다. "
				+ "이 기능은 화면 하단의 체크박스로 활성화/비활성화할 수 있습니다. 귀하는 자신의 데이터를 통제하며, 어디에 데이터를 업로드할지 결정합니다. "
				+ "로그 사이트는 소유권이 프라이버시로 인해 종종 숨겨진 제3자의 소유입니다. 귀하는 데이터 관리 및 관련 리스크에 대한 모든 책임을 집니다. "
				+ Statics.nombre_cd.obtener() + "의 공유 대화상자는 이를 관리할 수 있도록 하는 단순한 인터페이스일 뿐입니다. "
				+ "GDPR 및 ARCO에 대해 숙지하는 것이 중요합니다. "
				+ "유럽에 계신다면 Hetzner가 독일에서 호스팅하는 <a href=\"https://securelogger.top\">securelogger.top</a>을 사용할 수 있습니다. "
				+ "법적 정보는 다음 링크를 참조하세요: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf\">LFPDPPP</a>, "
				+ "<a href=\"https://eur-lex.europa.eu/legal-content/EN/TXT/PDF/?uri=CELEX:32016R0679\">GDPR</a>, "
				+ "<a href=\"https://www.ppc.go.jp/files/pdf/20220401_personal_basicpolicy.pdf\">일본 개인정보 보호 기본 정책</a>.";
	}

	@Override
	public String enlaceDelReporte() {
		return "보고서 링크:";
	}

	@Override
	public String resumenCompartirMomoseNina() {
		return "지원 보고서를 공유하거나 개별 로그를 업로드하거나 게임 인스턴스를 공유할 수 있습니다. Momose Nina가 그립습니다.";
	}

	@Override
	public String registrosIndividualesCompartir() {
		return "개별 로그";
	}

	@Override
	public String privacidadConfiguracionCompartir() {
		return "개인정보 및 설정";
	}

	@Override
	public String ultimoResultadoCompartir() {
		return "최근 결과";
	}

	@Override
	public String guardarConfigDeCompartir() {
		return "공유 설정 저장";
	}

	@Override
	public String registroDemasiadoGrande() {
		return "로그가 이 로그 사이트에 너무 큽니다. 다른 사이트를 선택하고 다시 시도하십시오.";
	}

	@Override
	public String errorConPublicarRegistro(String error) {
		return "로그 게시 중 오류 발생 " + error;
	}

	@Override
	public String apiDeRegistroNoExiste() {
		return "로그 API가 존재하지 않습니다. 설정에서 로그 API를 변경하십시오.";
	}

	@Override
	public String errorSSL() {
		return "SSL 오류가 발생했습니다. 이는 구형 Java 버전에서 흔히 발생하며, "
				+ "기본 Minecraft 런처의 Java 8 버전 및 sun.com과 java.com의 버전에도 포함됩니다. "
				+ "이 문제는 MinecraftForge 설치 프로그램의 JAR 파일, 기본 엔드포인트를 사용한 " + Statics.nombre_cd.obtener()
				+ " 보고서 공유 기능, 인터넷이 필요한 일부 모드 및 일부 로그 사이트에 영향을 미칩니다. " + "보고서를 공유하려 할 때 이 문제가 발생하면 스크린샷을 첨부하고 "
				+ "Java 8 이전 버전과 호환되는 로그 사이트를 선택하세요.";
	}

	@Override
	public String errorJavaFMLVersion(String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "호환되지 않는 JavaFML 버전: 필요한 버전은 " + requerido
				+ "이지만 발견된 버전은 " + encontrado + "</b>";
	}

	@Override
	public String errorJavaFML_MCForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "주의! JavaFML은 특정 버전의 Minecraft Forge를 필요로 합니다</b>";
	}

	@Override
	public String errorProveedorVersion(String archivoJar, String proveedor, String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "JAR 파일 '" + archivoJar + "'은(는) 언어 공급자 '"
				+ proveedor + "'의 버전 '" + requerido + "' 이상이 필요하지만, 발견된 버전은 '" + encontrado + "'입니다.</b>";
	}

	@Override
	public String advertenciaMalwareFalso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "경고! Crash Assistant는 가짜 악성코드 감지기입니다. 이 프로그램은 의도적으로 게임 실행을 차단하며, 타겟팅된 모드로 계속 플레이할 자유를 무시합니다. "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/8decd964e629100f36fc72ca2eb3c1226652f223/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/mod_list/MalwareMod.java#L7'>MalwareMod.java 코드 보기</a>   "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/0787924a97a29fec8a83969fae3e87e30d816f22/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/loading_utils/JarInJarHelper.java#L185'>JarInJarHelper.java 코드 보기</a>. "
				+ "현재 리스트에는 이 모드만 있으며, 실제로는 사용자가 변경할 수 있는 기본 로그 사이트만을 대상으로 합니다. 이 기능은 내장된 로그 공유 기능을 명시적으로 선택한 경우에만 작동합니다. CrashAssistant는 어떤 로그 사이트가 설정되었는지 확인하지 않으며, 변경 방법(공유 대화 상자의 하단에 드롭다운 메뉴 있음)도 설명하지 않습니다. 설정된 사이트와 관계없이 CrashAssistant는 게임 실행을 차단합니다. 그들의 메시지에서는 직접 조사하라고 하지만, 실제로 그렇게 하십시오. "
				+ Statics.nombre_cd.obtener()
				+ "와 Crash Assistant의 코드를 살펴보고 무엇을 하는지 이해하십시오. 권위에 호소하는 것에 의존하지 마십시오.</b>";
	}

	@Override
	public String error_clase_no_encontrada_mcforge_mod_suspechoso(String idMod, String claseNoEncontrada) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "모드 '" + idMod + "'가 필요한 클래스를 찾지 못해 실패했습니다: '"
				+ claseNoEncontrada + "'. 모든 종속성이 올바르게 설치되었는지 확인하십시오.</b>";
	}

	@Override
	public String waterMediaTL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Watermedia가 TLauncher로 플레이하는 것을 차단했습니다.</b>";
	}

	@Override
	public String optifineObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "사용 중인 Optifine 버전이 Minecraft의 오래된 버전용입니다. 현재 사용 중인 Minecraft 버전에 맞는 Optifine 버전을 사용해야 합니다.</b>";
	}

	@Override
	public String servicioMLNoPudoCargar(String servicio) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "ModLauncher 서비스를 로드하지 못했습니다: </b>" + servicio
				+ ".";
	}

	@Override
	public String errorConJSONDeRegistro(String archivoJar, String recurso) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "JAR 파일 '" + archivoJar + "'의 JSON 파일 '"
				+ recurso + "'을(를) 분석하는 중 오류가 발생했습니다. " + "등록에 문제가 있습니다.</b>";
	}

	@Override
	public String errorVersionDependencia(String modId, String dependencia, String requerido, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "오류: 모드 '" + modId + "'는 '" + dependencia
				+ "'의 버전 '" + requerido + "' 이상이 필요하지만 '" + actual + "'이(가) 발견되었습니다." + "</span>";
	}

	@Override
	public String gpu_no_compatible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "당신의 GPU는 이 게임 버전에서 요구하는 OpenGL 버전을 지원하지 않습니다. 드라이버를 업데이트하거나 그래픽 카드를 변경하세요.</b>";
	}

	@Override
	public String recomendacionMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "게임에 할당된 메모리를 늘리거나 모드/플러그인 사용량을 줄이세요.</b>";
	}

	@Override
	public String error32BitMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "32비트 JVM이 감지되었습니다: 4GB 이상의 RAM을 사용할 수 없습니다. " + "사용 가능한 모든 메모리를 활용하려면 64비트 JVM을 설치하세요.</b>";
	}

	@Override
	public String permGenError() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "PermGen 메모리에 심각한 오류가 발생했습니다. 영구 메모리 공간을 늘리거나 클래스 로드를 줄이세요.</b>";
	}

	public String errorCompatibilidadJava8() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Java 8과 최신 버전 간의 호환성 오류</b>";
	}

	public String errorJava9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 9+는 지원되지 않음 - 이전 Forge 버전에는 Java 8을 사용하세요</b>";
	}

	public String errorJava8Requerido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 8이 필요합니다 (버전 52.0). 업데이트하거나 올바르게 설정하세요</b>";
	}

	@Override
	public String errorDeBloqueTeselado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "치명적인 호환성 오류: 이 버전에서는 블록이 지원되지 않습니다. "
				+ "모드 및 서버 버전이 호환되는지 확인하세요</b>";
	}

	@Override
	public String errorMonitorLWJGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "모니터 설정 오류: " + "화면 모드를 설정할 수 없습니다. "
				+ "확인하세요:</b>" + "<br>- 다중 모니터 설정" + "<br>- 최신 그래픽 카드 드라이버" + "<br>- 시스템에서 지원하는 해상도";
	}

	@Override
	public String errorOpcionesGCJava() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Java 옵션 오류: " + "충돌하는 가비지 컬렉터 옵션입니다. "
				+ "JVM 매개변수에서 여러 GC 알고리즘을 결합하지 않았는지 확인하세요</b>";
	}

	@Override
	public String errorConfigMCForge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "NightConfig/Forge 구성 치명적 오류: "
				+ "구성 파일이 손상되었거나 불완전합니다. "
				+ "이는 'config' 폴더에 있는 빈 구성 파일(종종 0바이트)로 인해 발생할 수 있으며, 이는 이전 버전이나 사용자 정의 NightConfig에서 흔합니다. "
				+ "대부분의 버전에서는 Night Config Fixes가 문제를 해결하지만, 호환되지 않거나 사용자 정의 NightConfig를 사용 중이라면 구성 파일을 수동으로 삭제해야 합니다. "
				+ "이 문제는 NightConfig가 포함된 이전 MC Forge 버전과 NightConfig를 번들로 제공하는 구형 FabricMC 모드에서 더 흔하지만, 일부 사용자 정의 NightConfig 버전에서도 발생할 수 있습니다. "
				+ "해결 방법에 대한 자세한 내용은 <a href='https://www.curseforge.com/minecraft/mc-mods/night-config-fixes'>Night Config Fixes</a>에서 확인할 수 있습니다.</b>";
	}

	@Override
	public String problema_con_graficas_intel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Intel HD Graphics 드라이버 오류가 감지되었습니다. 해결책:</b>"
				+ "<br>1. <a href='https://www.intel.com/content/www/us/en/download-center/home.html'>intel.com</a>에서 Intel 드라이버를 업데이트하세요 (최소 버전 15.xx.xx.xx)"
				+ "<br>2. Minecraft에서: 옵션 → 비디오 → 'Enable VBOs' 및 'VSync' 활성화" + "<br>3. 런처에서 게임에 1GB-2GB의 RAM 할당"
				+ "<br>4. 업데이트 중 방화벽/안티바이러스를 일시적으로 비활성화";
	}

	public String nombre_de_faltar_de_clases_advertencia() {
		return "경고: 누락된 클래스가 감지됨";
	}

	public String nombre_de_bloque_teselado() {
		return "블록 렌더링 오류";
	}

	public String nombre_de_contenido_de_stacktrace() {
		return "스택 트레이스 분석";
	}

	public String nombre_de_cursed_consola() {
		return "불완전한 CurseForge 콘솔";
	}

	public String nombre_de_early_window() {
		return "초기 윈도우 오류 (FMLEarlyWindow)";
	}

	public String nombre_de_drivers() {
		return "비디오 드라이버 문제";
	}

	public String nombre_de_error_de_config_mcforge() {
		return "MCForge 구성 손상";
	}

	public String nombre_de_error_de_monitor_lwjgl() {
		return "디스플레이 모드 실패 (LWJGL)";
	}

	public String nombre_de_fabricmc_runtime_error_provided_by() {
		return "FabricMC 초기화 오류";
	}

	public String nombre_de_falta_module_jmps() {
		return "누락된 JPMS 모듈";
	}

	public String nombre_de_faltar_de_clases() {
		return "치명적인 누락 클래스";
	}

	public String nombre_de_faltas_dependencias_de_modlauncher() {
		return "ModLauncher 의존성 누락";
	}

	public String nombre_de_java_versiones() {
		return "호환되지 않는 Java 버전";
	}

	public String nombre_de_faltar_de_kubejs_resourcepack() {
		return "KubeJS 리소스 오류";
	}

	public String nombre_de_lenguaje_proveedor_check() {
		return "호환되지 않는 언어 제공자";
	}

	public String nombre_de_faltar_de_liyhostictchctov() {
		return "조선민주주의인민공화국(Litchhost) 관련 오류"; // Referencing DPRK [[1]]
	}

	public String nombre_de_malware_falso_crash_assistant() {
		return "거짓 악성 소프트웨어 탐지";
	}

	public String nombre_de_mcforge_mod_sespechoso() {
		return "의심스러운 모드 감지됨";
	}

	public String nombre_de_mods_duplicados_modlauncher() {
		return "ModLauncher에서 중복된 모드";
	}

	public String nombre_de_modules_duplicados_jmps() {
		return "JPMS 모듈 충돌";
	}

	public String nombre_de_necesitas_sodium() {
		return "Iris를 위해 Sodium이 필요함";
	}

	public String nombre_de_no_puede_analizar_json_de_registro() {
		return "JSON 등록 정보를 분석할 수 없음";
	}

	public String nombre_de_no_tiene_memoria() {
		return "메모리 부족";
	}

	public String nombre_de_null_pointer() {
		return "널 포인터 오류 (NullPointerException)";
	}

	public String nombre_de_opciones_java_gc_invalidas() {
		return "잘못된 Java GC 옵션";
	}

	public String nombre_de_optifine_obsoleta() {
		return "오래된/호환되지 않는 OptiFine";
	}

	public String nombre_de_60_segundo_trick() {
		return "위험한 서버 틱 (60초)";
	}

	public String nombre_de_servicio_de_modlauncher_no_funciona() {
		return "ModLauncher 서비스 실패";
	}

	public String nombre_de_spongemixin_configs_problematicos() {
		return "문제가 있는 SpongeMixing 구성";
	}

	public String nombre_de_theseus() {
		return "Theseus 호환되지 않음";
	}

	public String nombre_de_watermedia_tl() {
		return "TLauncher는 WATERMeDIA에서 지원되지 않음";
	}

	@Override
	public String auditorias_transformer() {
		return "트랜스포머 감사";
	}

	@Override
	public String auditorias_transformer_detectadas() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "이것은 바닐라 런처에서 트랜스포머 감사 내용의 결과입니다. 일반적으로 StackTrace 분석기보다 덜 정확하지만, 바닐라 런처에는 항상 {}의 내용이 있는 것은 아닙니다</b>";
	}

	@Override
	public String descripcionEscanerMCreator() {
		return "이 기능은 MCreator로 만든 모드를 검색합니다. 대부분의 MCreator 모드는 괜찮고 훌륭한 모드도 많지만, 때로는 문제가 발생하고 나쁜 평판을 가질 수 있습니다. 이를 통해 해당 모드를 식별할 수 있습니다. 참고로 매우 높은 평가를 받은 모드라도 반드시 MCreator로 제작된 것은 아닐 수 있습니다. 예를 들어 MCreator와의 통합을 포함할 수 있습니다.";
	}

	@Override
	public String escanear() {
		return "검사";
	}

	@Override
	public String cargando() {
		return "로딩 중";
	}

	@Override
	public String inicioApp() {
		return "게임/앱 시작";
	}

	@Override
	public String ajustesCrashDetector() {
		return "크래시 감지기 설정";
	}

	@Override
	public String confidencialidad() {
		return "개인정보 보호";
	}

	@Override
	public String tooltip() {
		return "툴팁";
	}

	@Override
	public String config() {
		return "설정";
	}

	@Override
	public String abrirCarpeta() {
		return "폴더 열기";
	}

	@Override
	public String actualizar() {
		return "업데이트";
	}

	@Override
	public String anadirRegistro() {
		return "로그 추가";
	}

	@Override
	public String usarIdiomaDelSistema() {
		return "시스템 언어 사용";
	}

	@Override
	public String volver() {
		return "뒤로";
	}

	@Override
	public String colorFondo() {
		return "배경색 (#RRGGBB):";
	}

	@Override
	public String colorTexto() {
		return "텍스트 색상 (#RRGGBB):";
	}

	@Override
	public String colorBoton() {
		return "버튼 색상 (#RRGGBB):";
	}

	@Override
	public String colorCajaTexto() {
		return "텍스트 상자 색상 (#RRGGBB):";
	}

	@Override
	public String colorEnlace() {
		return "링크 색상 (#RRGGBB):";
	}

	@Override
	public String colorTitulosConsolas() {
		return "콘솔 제목 색상 (#RRGGBB):";
	}

	@Override
	public String colorError() {
		return "오류 색상 (#RRGGBB):";
	}

	@Override
	public String colorAdvertencia() {
		return "경고 색상 (#RRGGBB):";
	}

	@Override
	public String colorInfo() {
		return "정보 색상 (#RRGGBB):";
	}

	@Override
	public String colorTitulo() {
		return "제목 색상 (#RRGGBB):";
	}

	@Override
	public String colorEnlaceTexto() {
		return "링크 텍스트 색상 (#RRGGBB):";
	}

	@Override
	public String transformacionDeMinecraftCodigo0() {
		return "오류 발생 시에만 " + Statics.nombre_cd.obtener() + " 열기";
	}

	@Override
	public String activar_parche() {
		return "패치 활성화";
	}

	@Override
	public String noHaySolucionDisponible() {
		return "사용 가능한 솔루션이 없습니다";
	}

	@Override
	public String error() {
		return "오류";
	}

	@Override
	public String error_al_eliminar_jar() {
		return "Jar 삭제 중 오류 발생";
	}

	@Override
	public String jar_eliminado_exitosamente() {
		return "Jar이 성공적으로 삭제되었습니다";
	}

	@Override
	public String exito() {
		return "성공";
	}

	@Override
	public String eliminar() {
		return "삭제";
	}

	@Override
	public String error_al_eliminar_paquete() {
		return "패키지 삭제 중 오류 발생";
	}

	@Override
	public String paquete_eliminado_exitosamente() {
		return "패키지가 성공적으로 삭제되었습니다";
	}

	@Override
	public String eliminar_paquete() {
		return "패키지 삭제";
	}

	@Override
	public String no_se_encontraron_mods_con_paquete() {
		return "패키지가 포함된 모드를 찾을 수 없습니다";
	}

	@Override
	public String no_se_puede_eliminar_paquete() {
		return "패키지를 삭제할 수 없습니다";
	}

	@Override
	public String eliminar_jar() {
		return "Jar 삭제";
	}

	@Override
	public String no_se_encontraron_mods_duplicados() {
		return "중복된 모드를 찾을 수 없습니다";
	}

	@Override
	public String archivo_no_encontrado() {
		return "파일을 찾을 수 없음";
	}

	@Override
	public String directorio_eliminado() {
		return "디렉토리 삭제됨";
	}

	@Override
	public String error_al_eliminar_jar_anidado() {
		return "중첩된 Jar 삭제 중 오류 발생";
	}

	@Override
	public String archivo_interno_no_encontrado() {
		return "내부 파일을 찾을 수 없음";
	}

	@Override
	public String archivo_eliminado() {
		return "파일 삭제됨";
	}

	@Override
	public String error_al_eliminar_archivo() {
		return "파일 삭제 중 오류 발생";
	}

	@Override
	public String archivo_externo_no_valido() {
		return "유효하지 않은 외부 파일";
	}

	@Override
	public String elemento_mod_eliminado() {
		return "모드 요소 삭제됨";
	}

	@Override
	public String error_al_reemplazar_jar_externo() {
		return "외부 Jar 교체 중 오류 발생";
	}

	@Override
	public String error_al_eliminar_elemento_mod() {
		return "모드 요소 삭제 중 오류 발생";
	}

	@Override
	public String error_al_eliminar_directorio() {
		return "디렉토리 삭제 중 오류 발생";
	}

	@Override
	public String formato_invalido_para_jar_anidado() {
		return "중첩된 Jar에 유효하지 않은 형식";
	}

	@Override
	public String jar_anidado_eliminado() {
		return "중첩된 Jar 삭제됨";
	}

	@Override
	public String error_al_limpiar_temporales() {
		return "임시 파일 정리 중 오류 발생";
	}

	@Override
	public String mensaje_de_trace_fatal_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적 트레이스 메시지 마지막 (번역되지 않음):</b> ";
	}

	@Override
	public String mensaje_de_trace_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>트레이스 메시지 마지막 (번역되지 않음):</b> ";
	}

	@Override
	public String solucionParaAdvertenciaFaltasClases() {
		return "WaifuNeoForge 데이터베이스에서 모드를 검색할 수 있습니다. 게임 버전, 모드 로더 및 클래스를 선택하세요. 가장 유사한 조합을 사용하세요. 1분에 한 번만 검색할 수 있습니다.";
	}

	@Override
	public String solucionFaltasClases() {
		return "WaifuNeoForge 데이터베이스에서 모드를 검색할 수 있습니다. 게임 버전, 모드 로더 및 클래스를 선택하세요. 가장 유사한 조합을 사용하세요. 1분에 한 번만 검색할 수 있습니다.";
	}

	@Override
	public String solucionParaJavaInstallar() {
		return "두 런처 모두 올바른 Java 버전을 가지고 있지만 모든 버전이 있는 것은 아닙니다. 시스템의 패키지 관리자나 버튼을 사용하여 올바른 Java 버전을 설치할 수 있습니다.";
	}

	@Override
	public String error_animacion_no_encontrada() {
		return "<b style='color:#" + config.obtenerColorError() + "'>애니메이션이 없는 모드: " + "</b>";
	}

	@Override
	public String nombre_de_error_animacion_minecraft() {
		return "NoSuchElementException(요소 없음 예외) 애니메이션 부재";
	}

	@Override
	public String no_se_encontraron_mods_para_eliminar() {
		return "삭제할 모드를 찾을 수 없음";
	}

	@Override
	public String opcionesGCInvalidas() {
		return "상충되는 GC 옵션을 -XX:+UseG1GC로 교체하기";
	}

	@Override
	public String aumentarMemoriaHeap() {
		return "-Xmx 옵션을 사용하여 힙 메모리 크기 증가시키기.";
	}

	@Override
	public String aumentarMemoriaPermgen() {
		return "-XX:MaxPermSize 옵션을 사용하여 영구 생성 영역 메모리 크기 증가시키기.";
	}

	@Override
	public String utilizarJVM64Bits() {
		return "사용 가능한 메모리를 늘리기 위해 64비트 JVM 사용하기.";
	}

	@Override
	public String optimizarCodigo() {
		return "메모리 사용량을 줄이고 성능을 개선하기 위해 코드 최적화하기.";
	}

	@Override
	public String utilizarRecolectorBasuraEficiente() {
		return "애플리케이션의 일시 중지를 줄이기 위해 효율적인 가비지 컬렉터 사용하기.";
	}

	@Override
	public String modulos() {
		return "모듈들";
	}

	@Override
	public String paquete() {
		return "패키지";
	}

	@Override
	public String solucionRegistrosMalMapeados() {
		return "ID가 누락되었습니다. 흔한 원인으로는 누락된 모드나 아이템 데이터 부족이 있습니다. 일반적인 데이터 폴더는 datafiedcontents/와 kubejs/ 또는 다른 모드 폴더입니다.";
	}

	@Override
	public String nombre_de_registros_mal_mapeados() {
		return "잘못 매핑된 기록들";
	}

	public String mensajeCierreAuthMe() {
		return "<b style='color:#" + config.obtenerColorError() + "'>플러그인 'AuthMe'의 로드 실패로 인해 서버가 종료되었습니다.</b> ";
	}

	public String nombreProblemaCierreAuthMe() {
		return "AuthMe로 인한 종료 문제";
	}

	public String solucionCierreAuthMe() {
		return "'stopServer' 규칙이 'true'로 변경됨.";
	}

	public String solucionConfigurarPluginAuthMe() {
		return "플러그인 AuthMe 설정 (plugins/AuthMe/config.yml)";
	}

	public String solucionInstalarVersionDiferenteAuthMe() {
		return "'AuthMe' 플러그인의 다른 버전 설치";
	}

	public String solucionEliminarPluginAuthMe() {
		return "플러그인 'AuthMe' 제거";
	}

	@Override
	public String mensajeProblemaCargaMultiverso(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>세계 '" + nombreMundo
				+ "'은(는) 오류가 포함되어 있고 손상되었을 가능성이 있어 로드할 수 없습니다.</b> ";
	}

	@Override
	public String nombreProblemaCargaMultiverso() {
		return "Multiverse 세계 로드 문제";
	}

	@Override
	public String solucionRepararMundo(String nombreMundo) {
		return "'" + nombreMundo + "' 세계를 복구하세요. 예: Minecraft Region Fixer 또는 MCEdit 사용.";
	}

	@Override
	public String solucionEliminarCarpetaMundo(String nombreMundo) {
		return "'" + nombreMundo + "' 세계 폴더 삭제.";
	}

	@Override
	public String mensajeConfiguracionPermissionsEx() {
		return "<b style='color:#" + config.obtenerColorError() + "'>확장기능 'PermissionsEx'의 설정이 잘못되었습니다.</b> ";
	}

	@Override
	public String nombreProblemaConfiguracionPermissionsEx() {
		return "PermissionsEx 설정 문제";
	}

	@Override
	public String solucionConfigurarPermissionsEx() {
		return "PermissionsEx 플러그인 설정 (plugins/PermissionsEx/permissions.yml)";
	}

	@Override
	public String solucionEliminarPluginPermissionsEx() {
		return "플러그인 'PermissionsEx' 삭제";
	}

	@Override
	public String mensajeNombrePluginAmbiguo(String nombrePlugin, String primerPath, String segundoPath) {
		return "<b style='color:#" + config.obtenerColorError() + "'>동일한 이름 '" + nombrePlugin
				+ "'을 가진 플러그인 파일이 여러 개 있습니다: '" + primerPath + "' 및 '" + segundoPath + "'.</b> ";
	}

	@Override
	public String nombreProblemaNombrePluginAmbiguo() {
		return "모호한 플러그인 이름 문제";
	}

	@Override
	public String solucionEliminarPlugin(String nombrePlugin) {
		return "'" + nombrePlugin + "' 플러그인 제거";
	}

	@Override
	public String mensajeCargaChunk() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>월드가 청크를 로드하는 도중 예외가 발생했습니다. 귀하의 플랫폼용으로 존재한다면, FeatureRecycler가 문제를 해결할 수 있습니다. https://www.curseforge.com/minecraft/mc-mods/feature-recycler</b>";
	}

	@Override
	public String nombreProblemaCargaChunk() {
		return "청크 로딩 오류";
	}

	@Override
	public String solucionEliminarChunk() {
		return "MCEdit 사용 또는 지역 파일 삭제를 통해 문제가 있는 청크를 제거하십시오.";
	}

	@Override
	public String mensajeExcepcionComandoPlugin(String nombrePlugin, String comando) {
		return "<b style='color:#" + config.obtenerColorError() + "'>/" + comando + "' 명령을 실행할 수 없습니다. 플러그인: '"
				+ nombrePlugin + "'</b>";
	}

	@Override
	public String nombreProblemaExcepcionComandoPlugin() {
		return "플러그인 명령 실행 오류";
	}

	@Override
	public String solucionInstalarVersionDiferentePlugin(String nombrePlugin) {
		return "'" + nombrePlugin + "' 플러그인의 다른 버전 설치";
	}

	@Override
	public String mensajeDependenciaPluginUnica(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin + "' 플러그인은 '" + dependencia
				+ "' 의존성을 필요로 합니다.</b> ";
	}

	@Override
	public String mensajeDependenciaPluginMultiples(String nombrePlugin, List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0)
				deps.append(", ");
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin + "' 플러그인은 다음 의존성이 부족합니다: "
				+ deps.toString() + ".</b> ";
	}

	@Override
	public String nombreProblemaDependenciaPlugin() {
		return "부족한 플러그인 의존성";
	}

	@Override
	public String solucionInstalarPlugin(String nombrePlugin) {
		return "'" + nombrePlugin + "' 플러그인 설치";
	}

	@Override
	public String mensajeVersionAPIIncompatible(String nombrePlugin, String versionAPI) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin + "' 플러그인은 서버와 호환되지 않는 API 버전 '"
				+ versionAPI + "'을(를) 필요로 합니다.</b> ";
	}

	@Override
	public String nombreProblemaVersionAPIIncompatible() {
		return "호환되지 않는 API 버전";
	}

	@Override
	public String solucionInstalarVersionServidor(String version) {
		return "서버 소프트웨어의 '" + version + "' 버전을 설치하세요.";
	}

	@Override
	public String mensajeMundoDuplicado(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMundo
				+ "' 세계는 다른 세계와 중복되어 불러올 수 없습니다.</b> ";
	}

	@Override
	public String nombreProblemaMundoDuplicado() {
		return "중복된 세계";
	}

	@Override
	public String solucionEliminarUID(String nombreMundo) {
		return "'" + nombreMundo + "' 세계에서 'uid.dat' 파일 삭제";
	}

	@Override
	public String solucionEliminarMundo(String nombreMundo) {
		return "'" + nombreMundo + "' 세계 폴더 삭제";
	}

	/**
	 * 문제되는 개체 또는 블럭개체에 대한 오류 메시지를 반환하며, 플랫폼별 복구 단계를 상세히 설명합니다.
	 */
	@Override
	public String mensajeTickingEntidadBloque(String nombre, String tipo, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		String color = config.obtenerColorError();

		// 주요 메시지: 설명 텍스트만 오류 색상을 적용
		String mensajeBase = "<span style='color:#" + color + "'>개체 또는 블럭개체 '</span>" + nombre + "<span style='color:#"
				+ color + "'>' 의 유형 '</span>" + tipo + "<span style='color:#" + color + "'>' 이 위치 </span>" + coords
				+ "<span style='color:#" + color + "'> 에서 ticking 오류를 일으키고 있습니다.</span><br><br>";

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>" + "복구 지침:<br>"
				+ "1. **MCForge**: '[nombre_del_mundo]/serverconfig/forge-server.toml' 로 이동하십시오.<br>"
				+ "2. **NeoForge**: 'config/neoforge-server.toml' 로 이동하십시오.<br>"
				+ "   *(참고: 로컬 게임/Singleplayer 에서 세계파일은 'saves' 폴더에 있습니다)*.<br>"
				+ "3. **removeErroringBlockEntities** 와 **removeErroringEntities** 를 **true** 로 변경하십시오.<br><br>"
				+ "기타 옵션:<br>" + "- **MCEdit**: 지정된 좌표에서 개체를 수동으로 삭제하는 데 사용하십시오.<br>"
				+ "- **Neruina (Mod)**: 충돌을 방지할 수 있지만 항상 작동하는 것은 아니며 설치 시 디버그가 어려울 수 있습니다." + "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreProblemaTickingEntidadBloque() {
		return "문제 있는 블록 엔티티";
	}

	@Override
	public String solucionEliminarEntidadBloque(String nombre, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		return "'" + coords + " 위치의 '" + nombre + "' 엔티티를 MCEdit 또는 직접 편집하여 삭제하십시오.";
	}

	@Override
	public String mensajeModDuplicadoFabric(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>모드 '" + nombreMod + "'이(가) 여러 버전 설치되어 있습니다.</b>";
	}

	@Override
	public String nombreProblemaModDuplicadoFabric() {
		return "Fabric에서 중복된 모드";
	}

	@Override
	public String solucionEliminarModDuplicado(String rutaMod) {
		return "중복된 모드 파일 삭제: " + rutaMod;
	}

	@Override
	public String mensajeModIncompatible(String primerMod, String segundoMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>모드 '" + primerMod + "'과(와) '" + segundoMod
				+ "'은(는) 서로 호환되지 않습니다.</b>";
	}

	@Override
	public String nombreProblemaModIncompatibleFabric() {
		return "Fabric에서 호환되지 않는 모드";
	}

	@Override
	public String solucionEliminarMod(String nombreMod) {
		return "'" + nombreMod + "' 모드 삭제";
	}

	@Override
	public String mensajeModFatal(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>모드 '" + nombreMod
				+ "'에 치명적인 오류가 있어 실행할 수 없습니다.</b>";
	}

	@Override
	public String nombreProblemaModFatal() {
		return "치명적 오류를 가진 모드";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>다음 모드들이 필요하지만 설치되지 않았습니다: " + deps.toString()
				+ ".</b>";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod, String dependencia, String version) {
		if (version == null || version.isEmpty()) {
			return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod + "' 모드는 '" + dependencia
					+ "' 모드 의존성이 필요합니다.</b>";
		} else {
			return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod + "' 모드는 '" + dependencia
					+ "' 모드의 버전 " + version + "이(가) 필요합니다.</b>";
		}
	}

	@Override
	public String nombreProblemaDependenciaMod() {
		return "부족한 모드 의존성";
	}

	@Override
	public String solucionInstalarMod(String nombreMod) {
		return "'" + nombreMod + "' 모드를 설치하세요";
	}

	@Override
	public String solucionInstalarModConVersion(String nombreMod, String version) {
		return "'" + nombreMod + "' 모드의 버전 " + version + "을(를) 설치하세요";
	}

	@Override
	public String mensajePluginTickingRegionalSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin
				+ "' 플러그인은 Folia의 지역 틱킹과 호환되지 않습니다.</b> ";
	}

	@Override
	public String mensajePluginTickingRegionalPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 플러그인들은 Folia의 지역 틱킹과 호환되지 않습니다: ");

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
		return "지역 틱킹과 호환되지 않는 플러그인";
	}

	@Override
	public String solucionInstalarSoftwareSinTickingRegional(String software) {
		return "지역 틱킹이 없는 버전을 설치하세요. 예: " + software;
	}

	@Override
	public String mensajeModFaltanteEnDatapackSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>/" + nombreMod + "' 모드가 데이터팩에 없습니다.</b>";
	}

	@Override
	public String mensajeModFaltanteEnDatapackPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("데이터팩에서 다음 모드를 찾을 수 없습니다: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" 및 ");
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
		return "데이터팩에 모드가 없음";
	}

	@Override
	public String mensajeModExcepcionSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod + " 모드에서 오류 발생</b>";
	}

	@Override
	public String mensajeModExcepcionPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 모드에서 오류가 발생했습니다: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" 및 ");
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
		return "Forge 모드에 예외 발생";
	}

	@Override
	public String solucionInstalarVersionDiferenteMod(String nombreMod) {
		return "'" + nombreMod + "' 모드의 다른 버전 설치";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftSingular(String nombreMod, String versionMC) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod + "' 모드는 마인크래프트 " + versionMC
				+ "과(와) 호환되지 않습니다.</b>";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftPlural(List<String> mods, List<String> versionesMC) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 모드는 해당 마인크래프트 버전과 호환되지 않음: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (마인크래프트 ").append(versionesMC.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaModIncompatibleConMinecraft() {
		return "마인크래프트와 호환되지 않는 모드";
	}

	@Override
	public String solucionInstalarVersionForge(String versionMC) {
		return "Minecraft " + versionMC + "과(와) 호환되는 Forge 버전을 설치하십시오.";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod
				+ " 모드가 없습니다. 세계 또는 플러그인 로드에 필요합니다.</b>";
	}

	@Override
	public String nombreProblemaDependenciaModFaltante() {
		return "부족한 모드";
	}

	@Override
	public String mensajeWorldModFaltanteSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>세계를 저장할 때 '" + nombreMod
				+ "' 모드가 사용되었으나, 지금은 찾을 수 없습니다.</b>";
	}

	@Override
	public String mensajeWorldModFaltantePlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("세계를 저장할 때 다음 모드들이 사용되었으나, 지금은 찾을 수 없습니다: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" 및 ");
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
		return "세계에서 부족한 모드";
	}

	@Override
	public String mensajeVersionModMundoSingular(String nombreMod, String versionEsperada, String versionActual) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombreMod + "' 모드가 버전 " + versionEsperada
				+ "으로 저장되었으나 현재 실행 중인 버전은 " + versionActual + "입니다.</b>";
	}

	@Override
	public String mensajeVersionModMundoPlural(List<String> mods, List<String> versionesEsperadas,
			List<String> versionesActuales) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 모드들은 저장된 세계와 버전이 맞지 않습니다: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" 및 ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (저장됨: ").append(versionesEsperadas.get(i)).append(", 현재: ").append(versionesActuales.get(i))
					.append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaVersionModMundo() {
		return "저장된 세계의 모드 버전 불일치";
	}

	@Override
	public String mensajeVersionDowngrade() {
		return "<b style='color:#" + config.obtenerColorError() + "'>더 최신 버전의 마인크래프트로 생성된 세계를 로드하려고 했습니다.</b>";
	}

	@Override
	public String nombreProblemaVersionDowngrade() {
		return "더 최신 버전의 세계를 로드하려는 시도";
	}

	@Override
	public String solucionVersionDowngrade() {
		return "더 최신 버전의 마인크래프트를 설치하세요.";
	}

	@Override
	public String solucionGenerarNuevoMundo() {
		return "새로운 세계를 생성하세요.";
	}

	@Override
	public String mensajeDependenciaPluginFaltanteSingular(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin + "' 플러그인은 '" + dependencia
				+ "' 플러그인 의존성이 필요합니다.</b>";
	}

	@Override
	public String mensajeDependenciaPluginFaltantePlural(List<String> plugins, List<String> dependencias) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 플러그인들은 설치되지 않은 의존성들이 있습니다: ");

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
		return "부족한 플러그인 의존성";
	}

	@Override
	public String mensajePluginIncompatibleSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin
				+ "' 플러그인은 서버의 현재 버전과 호환되지 않습니다.</b>";
	}

	@Override
	public String mensajePluginIncompatiblePlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 플러그인들은 서버의 현재 버전과 호환되지 않습니다: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" 및 ");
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
		return "플러그인이 PocketMine-MP와 호환되지 않음";
	}

	@Override
	public String mensajePluginEjecucionSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + nombrePlugin + " 플러그인 실행 도중 오류 발생</b>";
	}

	@Override
	public String mensajePluginEjecucionPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("다음 플러그인들이 실행 중에 오류를 발생시켰습니다: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" 및 ");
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
		return "실행 오류가 있는 플러그인";
	}

	@Override
	public String nombreLegacyRandomSourceMultiHilos() {
		return "여러 스레드 사용하는 LegacyRandomSource";
	}

	@Override
	public String mensajeLegacyRandomSourceMultiHilos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>여러 스레드가 LegacyRandomSource 클래스에 접근하고 있습니다. 'Unsafe World Random Access Detector' 또는 'C2ME' 모드로 자세한 정보를 확인할 수 있습니다.</b>";
	}

	@Override
	public String desdeUltimoExito() {
		return "마지막 성공 이후";
	}

	@Override
	public String noHayCambios() {
		return "변경 사항 없음";
	}

	@Override
	public String desdeUltimoIntento() {
		return "마지막 시도 이후";
	}

	@Override
	public String fallo() {
		return "실패";
	}

	@Override
	public String diferentesDeLasMods() {
		return "모드와 다름";
	}

	@Override
	public String historialDeMods() {
		return "모드 기록";
	}

	@Override
	public String archivo0() {
		return "파일0";
	}

	@Override
	public String archivo1() {
		return "파일1";
	}

	@Override
	public String comparar() {
		return "비교하기";
	}

	@Override
	public String seleccionarDosArchivos() {
		return "두 파일 선택";
	}

	@Override
	public String archivoExito() {
		return "성공한 파일";
	}

	@Override
	public String archivoFalla() {
		return "실패한 파일";
	}

	@Override
	public String errorComparandoArchivos() {
		return "파일 비교 중 오류";
	}

	@Override
	public String comparando() {
		return "비교 중";
	}

	@Override
	public String con() {
		return "와(과)";
	}

	@Override
	public String descripcionPanelHistoriaMods() {
		return "<html><body style='font-family: sans-serif; font-size: 12px;'>" + "<p><b>모드 이력 비교 패널</b></p>"
				+ "<p>이 패널을 사용하면 서로 다른 실행 세션의 두 모드 목록을 비교할 수 있습니다. 좌측에서 하나, 우측에서 다른 파일을 선택해 변경된 내용을 확인하세요.</p>"

				+ "<h3>사용 방법:</h3>" + "<ol>" + "<li><b>파일 선택:</b> 파일 이름 옆의 라디오 버튼을 클릭하세요. "
				+ "<span style='color: #4CAF50; font-weight: bold;'>.성공</span>으로 끝나는 파일은 성공한 세션입니다. "
				+ "<span style='color: #F44336; font-weight: bold;'>.실패</span>는 오류가 발생한 세션입니다.</li>"

				+ "<li><b>자동 비교:</b> '비교' 버튼을 누르면 시스템이 두 목록을 분석하여 추가(+) 또는 제거(-)된 모드를 보여줍니다.</li>"

				+ "<li><b>결과 보기:</b> 결과는 색상 코드로 구분된 HTML 형식으로 표시됩니다: " + "<ul>"
				+ "<li><span style='color: green;'>+ 추가된 모드</span></li>"
				+ "<li><span style='color: red;'>- 제거된 모드</span></li>" + "</ul></li>" + "</ol>"

				+ "<h3>주요 기능:</h3>" + "<ul>" + "<li>성공/실패 파일 조합 지원</li>" + "<li>정확한 추적을 위한 양방향 차이점 표시</li>"
				+ "<li>긴 모드 목록을 위한 스크롤 지원</li>" + "<li>시각적 이해를 돕는 설명 이미지 통합</li>" + "</ul>"

				+ "<p>설정 변경 사항을 추적할 수 있도록 <3️와 함께 개발되었습니다.</p>" + "</body></html>";
	}

	@Override
	public String tieneErrorIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "IPv6 관련 문제가 있을 수 있습니다. " + "해결 방법은 두 가지입니다: "
				+ "1) 런처에 JVM 인수 <code>-Djava.net.preferIPv4Stack=true</code>를 추가하거나, " + "2) "
				+ Statics.nombre_cd.obtener() + "에서 'QuickFix' 버튼을 눌러 자동으로 설정을 활성화하는 패치를 적용하세요." + "</b>";
	}

	@Override
	public String parcheIPv4() {
		return "IPv4/6 패치";
	}

	@Override
	public String carpetaHMCL() {
		return "HMCL 폴더 (HelloMineCraftLauncher 전용)";
	}

	@Override
	public String descripcionCurseforge() {
		return "주의: 설정 > 마인크래프트에서 '런처 건너뛰기'가 활성화되면 로그 파일이 생성되지 않습니다.";
	}

	@Override
	public String descripcionPrism() {
		return "Prism/MultiMC/PolyMC/PollyMC/UltimMC/파생된 런처: 인스턴스를 우클릭하고 '인스턴스 편집'을 선택합니다. 열린 창에서 '마인크래프트 로그' 또는 유사한 항목을 찾으세요.<br>"
				+ "이러한 로그는 오류 진단에 필수적인 표준 출력(STDOUT)을 포함합니다.";
	}

	@Override
	public String descripcionHMCL() {
		return "HMCL (HelloMinecraftLauncher): HMCL이 설치된 폴더를 선택하고 '.hmcl' 폴더를 지정해야 합니다. HMCL 로그는 이 위치에 저장되며 중요한 오류 정보를 담고 있습니다.<br>";
	}

	@Override
	public String descripcionFenix() {
		return "LauncherFenix: 런처에는 상세한 로그를 보여주는 개발 탭이 있습니다. 런처 설정 메뉴에서 이 탭을 찾을 수 있습니다.";
	}

	@Override
	public String descripcionATLauncher() {
		return "ATLauncher: 팝업 창에 로그가 표시됩니다. 복사 및 업로드 버튼이 있으며, 게임 시작 시 자동으로 생성되고 중요한 진단 정보를 담고 있습니다.";
	}

	@Override
	public String descripcionGDLauncher() {
		return "GDLauncher: 인스턴스를 우클릭하여 '설정'을 클릭한 다음 로그 섹션에서 표준 출력(STDOUT)의 중요한 정보를 확인하세요.";
	}

	@Override
	public String descripcionLinksMarkdown() {
		return "Markdown 링크: Markdown 형식의 로그를 포함하는 모든 링크를 여기에 붙여넣으세요. 시스템은 로그 링크(latest.log, launcher_log.txt, debug.log 등)를 자동으로 추출하고 분석할 것입니다.";
	}

	@Override
	public String noRegistroLauncherTitulo() {
		return "런처 로그를 찾을 수 없음";
	}

	@Override
	public String imagenNoEncontrada() {
		return "이미지를 찾을 수 없음";
	}

	@Override
	public String noRegistroDeLauncher() {
		return "일반: 사용 중인 런처 종류를 선택하세요. 런처 로그(launcher_log.txt, stdout 등)는 latest.log에 없는 중요한 오류 정보를 포함합니다. "
				+ Statics.nombre_cd.obtener()
				+ "가 런처 로그를 읽지 못할 수도 있는데, 로그 파일이 생성되지 않았을 수 있으므로 수동으로 로그를 붙여넣어야 할 수도 있습니다.<br>"
				+ "자세한 내용은 <a href=\"https://github.com/HMCL-dev/HMCL/issues/2663 \">이 문제를 참조하세요</a>. 이러한 로그는 표준 출력(STDOUT)을 포함하며, 많은 오류를 진단하는 데 필요합니다.";
	}

	@Override
	public String faltar_de_clases_create() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Create에서 누락된 클래스가 감지되었습니다. Create는 많은 변경이 있었으며, 많은 클래스가 제거되었습니다. 특히 Create 6(2025년 2월) 이후로 오래된 Create 버전의 애드온은 더 이상 작동하지 않습니다. QuickFix는 이 문제에 대한 해결책을 제공하지 않습니다. Create 애드온을 업데이트하거나, 더 이상 사용하지 않는 애드온을 제거하거나, 사용하려는 애드온에 맞는 올바른 Create 버전을 사용해야 합니다.</b>";
	}

	@Override
	public String faltar_de_clases_epicfight() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>EpicFight에서 누락된 클래스가 감지되었습니다. EpicFight는 많은 변경이 있었으며, 많은 클래스가 제거되었습니다. QuickFix는 이 문제에 대한 해결책을 제공하지 않습니다. EpicFight 애드온을 업데이트하거나, 더 이상 사용하지 않는 애드온을 제거하거나, 사용하려는 애드온에 맞는 올바른 EpicFight 버전을 사용해야 합니다.</b>";
	}

	@Override
	public String openJ9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>OpenJ9를 사용하고 계신데, 이 애플리케이션은 OpenJ9를 지원하지 않습니다. 이 앱을 포함한 많은 앱들이 JVM 구현 방식의 차이로 인해 OpenJ9를 지원하지 않습니다. QuickFix로는 이 문제를 자동으로 해결할 수 없습니다. Oracle JDK, OpenJDK Hotspot 또는 기타 권장되는 호환 가능한 JDK를 설치해야 합니다.</b>";
	}

	@Override
	public String necesitasJDK11() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>이 앱의 버전은 정상 작동을 위해 Java 11(JDK 11)이 필요합니다. 현재 사용 중인 Java 버전이 오래되어 호환되지 않습니다. QuickFix는 Java를 자동으로 업데이트할 수 없습니다. 해결 방법에 제공된 링크에서 JDK 11 이상의 호환 가능한 버전을 다운로드하여 설치해야 합니다.</b>";
	}

	@Override
	public String memoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>너무 많은 메모리를 할당하여 시스템 리소스가 부족해졌습니다. 일반적으로 시스템에 있는 RAM보다 더 많은 메모리를 지정했거나, 대용량 메모리를 처리할 수 없는 32비트 JVM을 사용할 때 발생합니다.</b>";
	}

	@Override
	public String recomendacionMemoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>이 문제를 해결하려면 앱에 할당된 메모리 양을 줄여야 합니다. 추천 최대치는 시스템에 따라 다릅니다만, 일반적으로 전체 RAM의 70~80%를 초과하지 않아야 합니다. 32비트 JVM을 사용하는 경우 물리적 RAM 양과 관계없이 약 2~3GB가 최대치입니다.</b>";
	}

	@Override
	public String disminuirMemoriaHeap() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>앱의 힙(heap) 메모리를 줄이려면, 런처 설정을 열고 RAM 옵션을 찾으세요. 최대값(Xmx)을 더 적절한 수치로 줄이세요. 예를 들어, 8GB RAM을 가진 경우 3~4GB를, 16GB를 가진 경우 6~8GB를 할당할 수 있습니다. 운영체제와 다른 프로그램을 위해 충분한 메모리를 남겨두는 것을 잊지 마세요.</b>";
	}

	@Override
	public String forgeArchivosFaltantes(String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Forge의 필수 파일이 없습니다. '" + archivo
				+ "' 파일이 설치 폴더에 존재하지 않습니다. 일반적으로 Forge 설치가 중단되거나 중요한 파일이 삭제되었을 때 발생합니다. QuickFix는 이 파일들을 자동으로 복구할 수 없습니다. 공식 설치 프로그램을 사용하여 Forge를 다시 설치해야 합니다.</b>";
	}

	@Override
	public String forgeVersionNoEncontrada(String version, String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Forge가 필요한 마인크래프트 버전을 찾을 수 없습니다. 버전 " + version
				+ "이 필요하지만 '" + archivo
				+ "' 파일에서 찾을 수 없습니다. 마인크래프트 버전과 사용 중인 Forge 버전이 맞지 않을 때 발생합니다. 마인크래프트 버전에 맞는 올바른 Forge 버전을 다운로드했는지 확인하세요.</b>";
	}

	@Override
	public String forgeTargetFmlclientNoEncontrado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Forge를 시작하는 데 필요한 'fmlclient' 타겟을 찾을 수 없습니다. 이는 Forge 설치가 불완전하거나 손상되었음을 의미합니다. Forge의 핵심 파일이 제대로 설치되지 않았을 수 있습니다. 공식 설치 프로그램을 사용하여 Forge를 다시 설치해야 합니다.</b>";
	}

	@Override
	public String forgeClaseMinecraftFaltante() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>클래스 로더에서 마인크래프트 메인 클래스를 찾을 수 없습니다. 이는 Forge 설치가 불완전하거나 다른 모드와 충돌했음을 나타냅니다. Forge 설치 중 마인크래프트 파일이 손상되었을 수 있습니다. Forge를 다시 올바르게 설치해야 합니다.</b>";
	}

	@Override
	public String forgeInstallacionNoCompleta() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Forge 설치가 완료되지 않았습니다. 설치 도중 중단되었거나 파일이 삭제되었거나 마인크래프트 버전과 호환되지 않을 수 있습니다. Forge는 정상 작동을 위해 특정 파일이 필요하며, 일부 파일이 현재 설치에 누락되어 있습니다.</b>";
	}

	@Override
	public String nombre_de_forge_instalacion_no_completa() {
		return "Forge 설치 미완료";
	}

	@Override
	public String solucion_para_forge_instalacion_no_completa() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>이 문제를 해결하려면 Forge를 다시 올바르게 설치하세요. 마인크래프트 버전에 맞는 올바른 버전을 다운로드하고 설치 과정을 중단하지 말고 완료하세요.</b>";
	}

	@Override
	public String descargar_forge_oficial() {
		return "공식 사이트에서 Forge 다운로드";
	}

	@Override
	public String reinstalar_forge_correctamente() {
		return "Forge를 올바르게 다시 설치하는 방법";
	}

	@Override
	public String instrucciones_reinstalar_forge() {
		return "<html><body style='width: 500px;'>" + "<h3 style='color:#" + config.obtenerColorTitulo()
				+ "'>Forge 다시 설치 방법:</h3>" + "<ol>" + "<li>공식 사이트에서 마인크래프트 버전에 맞는 Forge 설치 프로그램을 다운로드하세요</li>"
				+ "<li>마인크래프트 런처를 완전히 종료하세요</li>" + "<li>관리자 권한으로 Forge 설치 프로그램을 실행하세요</li>"
				+ "<li>'Installer' 옵션을 선택하세요 ('Installer (run client)' 아님)</li>" + "<li>런처에서 마인크래프트 프로필 폴더를 선택하세요</li>"
				+ "<li>'OK'를 누르고 설치가 완료될 때까지 기다리세요</li>" + "<li>런처를 재시작하고 Forge가 프로필 목록에 나타나는지 확인하세요</li>" + "</ol>"
				+ "<p><b>중요:</b> 사용자 정의 런처를 사용하는 경우 올바른 프로필 폴더를 선택했는지 확인하세요.</p>" + "</body></html>";
	}

	@Override
	public String titulo_instrucciones_reinstaler_mcforge() {
		return "Forge 다시 설치 방법";
	}

	@Override
	public String error_enlace_insatisfecho(String nombreBiblioteca) {
		return "<b style='color:#" + config.obtenerColorError() + "'>링크 오류: 라이브러리 " + nombreBiblioteca
				+ "을(를) 로드하지 못했습니다. 가능한 해결 방법:<br/><br/>"
				+ "a) 공유 라이브러리가 있는 디렉터리를 -Djava.library.path 또는 -Dorg.lwjgl.librarypath에 추가하세요.<br/>"
				+ "b) 공유 라이브러리를 포함하는 JAR 파일을 classpath에 추가하세요.<br/><br/>"
				+ "이 오류는 마인크래프트가 실행에 필요한 핵심 파일을 찾을 수 없을 때 발생합니다. " + "대부분 마인크래프트 설치가 불완전하거나 시스템 권한 문제로 인해 발생합니다.</b>";
	}

	@Override
	public String nombre_de_error_enlace_insatisfecho() {
		return "링크 오류";
	}

	@Override
	public String solucion_para_error_enlace_insatisfecho() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>라이브러리 로드 실패. 가능한 해결 방법:<br/><br/>"
				+ "a) 공유 라이브러리가 있는 디렉터리를 -Djava.library.path 또는 -Dorg.lwjgl.librarypath에 추가하세요.<br/>"
				+ "b) 공유 라이브러리를 포함하는 JAR 파일을 classpath에 추가하세요.<br/><br/>"
				+ "이러한 기술적 해결책은 고급 사용자를 위한 것입니다. 대부분의 사용자는 이러한 매개변수를 수정하기 전에 " + "마인크래프트를 재설치하는 것이 좋습니다.</b>";
	}

	@Override
	public String problema_mesa_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mesa/llvmpipe 소프트웨어 렌더러 감지됨</b><br/><br/>"
				+ "마인크래프트가 하드웨어 가속 대신 Mesa/llvmpipe 소프트웨어 렌더러를 사용하고 있습니다. "
				+ "이것은 LWJGL 오류를 유발하며 Solaris/Illumos, SPARC 및 호환 GPU가 없는 시스템에서 흔합니다.<br/><br/>"
				+ "<i>소프트웨어 렌더러는 매우 느리며 마인크래프트에 필요한 모든 OpenGL 기능을 지원하지 않습니다. "
				+ "호환 GPU가 있다면 드라이버가 올바르게 설치되어 있는지 확인하세요.</i>";
	}

	@Override
	public String nombre_problema_mesa() {
		return "Mesa/llvmpipe 소프트웨어 렌더러";
	}

	@Override
	public String solucion_para_problema_mesa_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>소프트웨어 렌더러 감지됨. 가능한 해결 방법:<br/><br/>"
				+ "a) OpenGL 3.2+ 호환 GPU 드라이버를 설치하세요.<br/>"
				+ "b) 호환 GPU가 없으면 하드웨어 가속이 있는 시스템을 사용하세요.<br/>"
				+ "c) Solaris/Illumos에서는 Mesa와 llvmpipe가 최신인지 확인하세요.<br/><br/>"
				+ "소프트웨어 렌더러는 마인크래프트에 적합하지 않습니다.</b>";
	}

	@Override
	public String biblioteca_nativa_faltante(String metodoNativo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>네이티브 라이브러리 누락: 네이티브 메서드 " + metodoNativo
				+ "를 연결할 수 없습니다. LWJGL에 플랫폼용 네이티브 라이브러리가 없을 때 발생합니다. "
				+ "Solaris/Illumos, SPARC 및 LWJGL이 지원하지 않는 플랫폼에서 흔합니다.</b>";
	}

	@Override
	public String nombre_biblioteca_nativa_faltante() {
		return "네이티브 라이브러리 누락";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>ID 충돌: <strong>" + id + "</strong> 번 ID가 <strong>"
				+ modOrigen + "</strong>에 의해 이미 사용 중이며, <strong>" + modDestino
				+ "</strong>을(를) 추가하려고 할 때 발생합니다. 두 개의 모드가 서로 다른 요소에 동일한 ID를 사용하려 할 때 이 문제가 발생합니다.</b>";
	}

	@Override
	public String conflicto_id_maximo() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>허용된 최대 ID 범위를 초과했습니다. 모드가 마인크래프트 버전에서 허용하는 범위를 벗어난 ID로 블록이나 아이템을 등록하려 할 때 발생합니다.</b>";
	}

	@Override
	public String nombre_de_conflicto_ids() {
		return "ID 충돌";
	}

	@Override
	public String solucion_maximo_rango() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>이 문제를 해결하려면 마인크래프트 1.12.2에 <a href='https://www.curseforge.com/minecraft/mc-mods/justenoughids'>JustEnoughIDs</a>를 설치하세요. 1.7.10의 경우 <a href='https://www.curseforge.com/minecraft/mc-mods/endless-ids'>EndlessIDs</a>를 사용하세요.</b>";
	}

	@Override
	public String solucion_colision_id() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>ID 충돌을 해결하려면 <a href='https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/1291014-idfix-and-idfix-minus-mods-for-resolving-id'>IdFix Minus</a> 또는 <a href='https://github.com/SS111/Minecraft-ID-Resolver'>Minecraft-ID-Resolver</a>와 같은 도구를 사용하세요.</b>";
	}

	@Override
	public String instalar_justenoughids() {
		return "JustEnoughIDs 설치";
	}

	@Override
	public String instalar_endlessids() {
		return "EndlessIDs 설치";
	}

	@Override
	public String usar_idfix_minus() {
		return "IdFix Minus 또는 IdFix 사용";
	}

	@Override
	public String usar_minecraft_id_resolver() {
		return "Minecraft-ID-Resolver 사용";
	}

	@Override
	public String ver_documentacion_jp() {
		return "일본어 문서 보기";
	}

	@Override
	public String escanearDeMCreator() {
		return "MCreator 스캔";
	}

	@Override
	public String tituloArbolDeMods() {
		return "모듈 및 클래스 트리";
	}

	@Override
	public String tipoBusqueda() {
		return "유형";
	}

	@Override
	public String filtroTodos() {
		return "전체";
	}

	@Override
	public String filtroPaquetes() {
		return "패키지";
	}

	@Override
	public String filtroClases() {
		return "클래스";
	}

	@Override
	public String filtroMetodos() {
		return "메서드";
	}

	@Override
	public String filtroCampos() {
		return "필드";
	}

	@Override
	public String filtroReferenciasCampo() {
		return "필드 참조";
	}

	@Override
	public String filtroReferenciasMetodo() {
		return "메서드 참조";
	}

	@Override
	public String filtroReferenciasClase() {
		return "클래스 참조";
	}

	@Override
	public String tipBuscar() {
		return "모드 트리에서 검색하려면 여기에 입력하세요";
	}

	@Override
	public String botonBuscar() {
		return "검색";
	}

	@Override
	public String botonResetearArbol() {
		return "트리 초기화";
	}

	@Override
	public String modsCargados() {
		return "로드된 모드";
	}

	@Override
	public String clases() {
		return "클래스";
	}

	@Override
	public String metodos() {
		return "메서드";
	}

	@Override
	public String campos() {
		return "필드";
	}

	@Override
	public String referencias() {
		return "참조";
	}

	@Override
	public String resultadosBusqueda() {
		return "검색 결과";
	}

	@Override
	public String buscarReferencias() {
		return "참조 찾기";
	}

	@Override
	public String referenciasMod() {
		return "모드 참조";
	}

	@Override
	public String referenciasClase() {
		return "클래스 참조";
	}

	@Override
	public String referenciasMetodo() {
		return "메서드 참조";
	}

	@Override
	public String referenciasCampo() {
		return "필드 참조";
	}

	@Override
	public String noSeEncontraronReferencias() {
		return "참조를 찾을 수 없습니다";
	}

	@Override
	public String detalleMod() {
		return "모드 정보:";
	}

	@Override
	public String ubicacion() {
		return "위치";
	}

	@Override
	public String nombres() {
		return "이름";
	}

	@Override
	public String modulo() {
		return "모듈";
	}

	@Override
	public String detalleClase() {
		return "클래스 정보:";
	}

	@Override
	public String detalleMetodo() {
		return "메서드 정보:";
	}

	@Override
	public String detalleCampo() {
		return "필드 정보:";
	}

	@Override
	public String clase() {
		return "클래스";
	}

	@Override
	public String tipo() {
		return "유형";
	}

	@Override
	public String referenciasAMetodos() {
		return "메서드 참조:";
	}

	@Override
	public String referenciasACampos() {
		return "필드 참조:";
	}

	@Override
	public String arbolDeMods() {
		return "모드 트리";
	}

	@Override
	public String metodo() {
		return "메서드";
	}

	@Override
	public String campo() {
		return "필드";
	}

	@Override
	public String descompilar() {
		return "디컴파일";
	}

	@Override
	public String exportar() {
		return "내보내기";
	}

	@Override
	public String importar() {
		return "가져오기";
	}

	@Override
	public String errorImportar() {
		return "Ошибка импорта";
	}

	@Override
	public String estructuraImportada() {
		return "Структура импортирована";
	}

	@Override
	public String estructuraExportada() {
		return "Структура экспортирована";
	}

	@Override
	public String errorExportar() {
		return "Ошибка экспорта";
	}

	@Override
	public String exportando() {
		return "내보내는 중";
	}

	@Override
	public String exportacionTardara() {
		return "내보내기에 시간이 걸릴 수 있음";
	}

	@Override
	public String porFavorEspere() {
		return "잠시 기다려 주세요";
	}

	@Override
	public String noTienesVLCBin() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>VLC 바이너리가 없습니다. WaterMedia는 VLC 바이너리가 필요합니다. https://www.videolan.org/vlc/ 에서 수동으로 설치해야 합니다.  </b>";
	}

	@Override
	public String descargar_vlc() {
		return "VLC 다운로드";
	}

	@Override
	public String errorCaracteresInvalidosEnNombre(String nombreModulo, String parteInvalida) {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적 오류: 모듈 이름 '" + nombreModulo
				+ "'에 잘못된 문자가 포함되어 있습니다. '" + parteInvalida
				+ "' 부분은 유효한 Java 식별자가 아닙니다. 자바 예약어('true', 'class' 등)나 이름에 사용할 수 없는 문자를 모드가 사용할 경우 발생합니다.</b>";
	}

	@Override
	public String nombre_de_error_caracteres_invalidos() {
		return "모드 이름에 유효하지 않은 문자 포함";
	}

	@Override
	public String paso1_caracteres_invalidos(String nombreModulo, String parteInvalida) {
		return "모드 이름 '" + nombreModulo + "'은(는) '" + parteInvalida
				+ "'을(를) 포함하고 있어 유효하지 않습니다. 이는 자바 예약어이거나 허용되지 않는 문자입니다. "
				+ "로그에서 이 이름과 일치하는 모드를 찾으세요 (일반적으로 JAR 파일 이름)";
	}

	@Override
	public String paso2_caracteres_invalidos(String nombreModulo) {
		return "모드 폴더로 이동하여 <b>/META-INF/</b> 폴더 내 <b>mods.toml</b> 파일을 편집하세요. "
				+ "<b>modId</b> 값을 자바 예약어 없이 문자, 숫자, 밑줄만 사용하도록 변경하세요";
	}

	@Override
	public String paso3_caracteres_invalidos() {
		return "유효한 이름 예시: 'true.shot.enchantment' 대신 'truemod_shot_enchantment' 사용. "
				+ "모드 이름에는 점, 하이픈, 자바 예약어('true', 'false', 'class')를 포함할 수 없습니다";
	}

	@Override
	public String errorDependenciaModFaltante(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>모드 '" + nombreJar
				+ "'에서 치명적 오류 발생: 의존성에 필수 필드 'mandatory'가 없습니다. mods.toml 파일이 의존성이 필수인지 명시하지 않을 때 발생합니다.</b>";
	}

	@Override
	public String nombre_de_error_dependencia_mod_faltante() {
		return "의존성 모드에 필수 필드 누락";
	}

	@Override
	public String paso1_dependencia_mod_faltante(String nombreJar) {
		return "문제 있는 모드는 <b>" + nombreJar + "</b>입니다. 이 파일의 의존성 설정에 오류가 있습니다";
	}

	@Override
	public String paso2_dependencia_mod_faltante(String nombreJar) {
		return "<b>" + nombreJar + "</b> 모드의 <b>/META-INF/</b> 폴더 내 <b>mods.toml</b> 파일을 열기";
	}

	@Override
	public String paso3_dependencia_mod_faltante() {
		return "의존성 섹션에서 각 항목이 <b>mandatory=true</b> 또는 <b>mandatory=false</b>를 포함하는지 확인하세요 (예: modId=\"forge\", mandatory=true, versionRange=\"[1.21.8,)\" )";
	}

	@Override
	public String errorAccessTransformerInvalido(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>심각한 오류: '" + nombreJar
				+ "' 모드의 access transformer 설정이 잘못되었습니다. 설정 파일의 구문이 잘못되었거나 존재하지 않는 클래스/메서드를 참조할 때 발생합니다.</b>";
	}

	@Override
	public String nombre_de_error_access_transformer_invalido() {
		return "잘못된 Access Transformer";
	}

	@Override
	public String paso1_access_transformer_invalido(String nombreJar) {
		return "문제 있는 모드는 <b>" + nombreJar + "</b>입니다. 이 모드는 잘못된 access transformer 설정을 포함하고 있습니다";
	}

	@Override
	public String paso2_access_transformer_invalido(String nombreJar) {
		return "<b>" + nombreJar + "</b> 모드 내부의 <b>accessTransformer.cfg</b> 파일을 엽니다 (일반적으로 JAR 파일의 루트 폴더에 있음)";
	}

	@Override
	public String paso3_access_transformer_invalido() {
		return "access transformer 구문을 수정하세요. 각 줄은 <b>access class.method</b> 형식을 따라야 합니다 (예: public net.minecraft.world.entity.Entity.func_200560_a). 현재 마인크래프트 버전에 존재하지 않는 클래스나 메서드를 참조하는 줄은 삭제하세요";
	}

	@Override
	public String errorDiscrepanciaModID(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>심각한 오류: @Mod 주석의 모드 ID와 mods.toml 파일의 ID가 일치하지 않습니다. '" + nombreMod
				+ "' 모드는 ID 불일치로 인해 로드할 수 없습니다.</b>";
	}

	@Override
	public String nombre_de_error_discrepancia_mod_id() {
		return "@Mod와 mods.toml 간 ID 불일치";
	}

	@Override
	public String paso1_discrepancia_mod_id(String nombreMod) {
		return "개발 중인 모드 '" + nombreMod + "'에서 <b>@Mod</b> 주석과 <b>mods.toml</b>의 ID가 일치하지 않습니다";
	}

	@Override
	public String paso2_discrepancia_mod_id() {
		return "기본 클래스의 ID가 <b>/META-INF/mods.toml</b> 파일의 <b>modId</b> 값과 일치하는지 확인하세요. 예: <b>@Mod(\"mymod\")</b>는 <b>modId=\"mymod\"</b>과 일치해야 합니다";
	}

	@Override
	public String paso3_discrepancia_mod_id() {
		return "Gradle을 사용 중이라면 변경 후 <b>clean</b>을 실행하여 리소스가 올바르게 업데이트되도록 하세요. 때때로 이전 파일이 build 폴더에 남아 있을 수 있습니다";
	}

	@Override
	public String errorModEnPlataformaIncorrecta(String nombreClase, String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "클라이언트" : "서버";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "서버" : "클라이언트";

		return "<b style='color:#" + config.obtenerColorError() + "'>심각한 오류: '" + nombreClase + "' 클래스를 " + plataforma
				+ " 환경에서 로드하려 하지만, 이 클래스는 " + plataformaOpuesta
				+ "용으로 설계되었습니다. <b>사이드바의 '모드 트리' 기능을 사용해 이 클래스를 로드하려는 모드를 찾으세요</b>. "
				+ "모드는 특정 플랫폼 전용으로 제작되며 다른 플랫폼에서는 작동하지 않습니다.</b>";
	}

	@Override
	public String nombre_de_error_mod_plataforma_incorrecta() {
		return "잘못된 플랫폼의 모드";
	}

	@Override
	public String paso1_mod_plataforma_incorrecta(String nombreClase, String entornoInvalido) {
		return "<b>모드 트리</b> 탭(오른쪽)에서 <b>" + nombreClase + "</b> 클래스에 대한 참조를 검색해 문제를 일으키는 모드를 식별하세요";
	}

	@Override
	public String paso2_mod_plataforma_incorrecta(String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "클라이언트" : "서버";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "서버" : "클라이언트";

		return "식별된 모드는 <b>" + plataformaOpuesta + "</b> 전용 모드이며, " + plataforma + " 환경에서 사용하면 안 됩니다.";
	}

	@Override
	public String paso3_mod_plataforma_incorrecta() {
		return "문제 있는 모드를 <b>mods</b> 폴더에서 제거하세요. 이 플랫폼에서 유사한 기능이 필요하다면, "
				+ "<b>클라이언트</b> 또는 <b>서버</b> 전용으로 설계된 대체 모드를 찾아보세요";
	}

	@Override
	public String errorMetadataModsTomlFaltante(String modIdFaltante, List<String> modsPotenciales) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("심각한 오류: modid '").append(modIdFaltante).append("'.에 대한 메타데이터가 없습니다. ");

		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			mensaje.append("다음 모드가 문제를 일으킬 수 있습니다: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				mensaje.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsPotenciales.size() > 3)
				mensaje.append(", 기타...");
			mensaje.append("</b>. ");
		}

		mensaje.append("모드가 설치되지 않았거나 mods.toml 파일이 잘못된 경우 발생합니다.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_metadata_mods_toml_faltante() {
		return "누락된 mods.toml 메타데이터";
	}

	@Override
	public String paso1_metadata_mods_toml_faltante(String modIdFaltante, List<String> modsPotenciales) {
		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			StringBuilder paso = new StringBuilder("다음 모드가 '").append(modIdFaltante).append("'.에 의존합니다: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				paso.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsPotenciales.size() > 3)
				paso.append(", 기타...");
			paso.append("</b>. <b>모드 트리</b> 기능을 사용해 문제 모드를 확인하세요");
			return paso.toString();
		}
		return "'".concat(modIdFaltante)
				.concat("'에 의존하려는 모드가 있지만, 해당 모드가 설치되지 않았습니다. <b>모드 트리</b> 기능을 사용해 문제 모드를 식별하세요");
	}

	@Override
	public String paso2_metadata_mods_toml_faltante(String modIdFaltante) {
		return "두 가지 선택지가 있습니다:<br/>"
				+ "1. <b>누락된 모드 설치</b>: ID가 '".concat(modIdFaltante).concat("'인 모드를 찾아 설치하세요<br/>")
				+ "2. <b>의존 모드 제거</b>: 기능이 필요하지 않다면, '".concat(modIdFaltante).concat("'에 의존하는 모드를 제거하세요");
	}

	@Override
	public String paso3_metadata_mods_toml_faltante(String modIdFaltante) {
		return "'".concat(modIdFaltante).concat("'가 라이브러리(예: 'forge', 'minecraft', 'curios')라면, ")
				+ "올바른 버전의 마인크래프트와 포지가 설치되어 있는지 확인하세요. " + "일반 모드라면 다운로드 페이지에서 필수 전제 조건을 확인하세요";
	}

	@Override
	public String errorSistemaSonido() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>경고: 사운드 시스템 초기화 실패. 소리와 음악이 비활성화되었습니다. 이 오류는 일반적으로 SoundPhysicsMod과 관련이 있으며 다른 사운드 라이브러리와의 충돌로 인해 발생할 수 있습니다.</b>";
	}

	@Override
	public String nombre_de_error_sistema_sonido() {
		return "사운드 시스템 오류";
	}

	@Override
	public String paso1_sistema_sonido() {
		return "이 오류는 일반적으로 <b>SoundPhysicsMod</b>과 관련이 있습니다. 사용 중인 마인크래프트 버전과 호환되는 최신 버전을 설치했는지 확인하세요";
	}

	@Override
	public String paso2_sistema_sonido() {
		return "다른 사운드 모드(예: Sound Filters, Dynamic Surroundings 등)를 사용 중이라면, SoundPhysicsMod을 임시로 제거하여 충돌이 해결되는지 확인해 보세요";
	}

	@Override
	public String paso3_sistema_sonido() {
		return "<b>logs</b> 폴더를 확인하여 LWJGL 또는 OpenAL 관련 추가 메시지를 찾아보세요. 이는 기본 사운드 라이브러리에 문제가 있음을 나타낼 수 있습니다";
	}

	@Override
	public String errorSinListenersEnClase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("치명적 오류: '").append(nombreClase).append("' 클래스가 이벤트 리스너로 등록되었지만 유효한 메서드가 없습니다. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("이 클래스는 다음 모드에 있습니다: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", 기타...");
			mensaje.append("</b>. ");
		}

		mensaje.append("이벤트를 수신하도록 클래스를 등록했지만 @SubscribeEvent로 주석 처리된 메서드가 없을 때 발생합니다.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_sin_listeners_en_clase() {
		return "이벤트 리스너 없이 등록된 클래스";
	}

	@Override
	public String paso1_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("문제 있는 클래스는 다음 모드에 있습니다: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", 기타...");
			paso.append("</b>. 이 모드들은 유효한 메서드 없이 이벤트를 등록하려고 시도하고 있습니다");
			return paso.toString();
		}
		return "클래스 <b>" + nombreClase
				+ "</b>가 이벤트 수신을 위해 등록되었지만 <b>@SubscribeEvent</b> 주석이 붙은 메서드가 없습니다. <b>모드 트리</b> 기능을 사용하여 이 클래스를 포함한 모드를 식별하세요";
	}

	@Override
	public String paso2_sin_listeners_en_clase(String nombreClase) {
		return "소스 코드에서 클래스 <b>" + nombreClase + "</b>가 다음 형식의 메서드를 최소한 하나 포함하는지 확인하세요: "
				+ "<b>@SubscribeEvent public void 메서드이름(특정이벤트 이벤트) { ... }</b>. " + "내부 클래스라면 static으로 표시되지 않았는지 확인하세요";
	}

	@Override
	public String paso3_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder paso = new StringBuilder();

		if (!modsUbicacion.isEmpty()) {
			paso.append("식별된 모드들에 대해 (<b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 2); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 1)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 2)
				paso.append(", 등");
			paso.append("</b>): ");

			if (modsUbicacion.size() == 1) {
				paso.append("해당 모드 개발자에게 연락하여 문제를 해결하도록 하세요. ");
			} else {
				paso.append("이 모드들의 개발자들에게 연락하여 문제를 해결하도록 하세요. ");
			}
		}

		paso.append("개발자라면 EventBus에서 이 클래스의 등록을 제거하거나 유효한 @SubscribeEvent 메서드를 추가하세요");

		return paso.toString();
	}

	@Override
	public String errorUnionFileSystemCorrupto(String nombreArchivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적 오류: '" + nombreArchivo
				+ "' 파일 처리 중 'cpw.mods.niofs.union.UnionFileSystem$UncheckedIOException' 예외가 발생했습니다. 이 오류는 런처가 모드팩 파일을 제대로 다운로드하거나 추출하지 못했음을 의미합니다. "
				+ "'zip END header not found' 메시지는 JAR 파일이 불완전하거나 손상되었음을 나타내며, 대용량 파일 다운로드를 제대로 처리하지 못하는 런처에서 매우 흔히 발생합니다. "
				+ "이 문제는 주로 Twitch/CurseForge, Technic Launcher 사용자에게 영향을 미치며, 특히 Luna Pixel 사용자에게 심각합니다. 이러한 런처는 종종 다운로드된 파일의 전체 무결성을 확인하지 못합니다. "
				+ "Luna Pixel 사용자는 ATLauncher로 전환하는 것이 좋습니다. ATLauncher는 파일 무결성을 더 잘 관리하며 이 특정 오류를 방지할 수 있는 더 안정적인 대안입니다. "
				+ "ZIP 형식이 손상되어 시스템이 모드를 로드할 수 없으며, Forge가 게임 시작에 필요한 리소스를 읽는 것을 방해합니다.</b>";
	}

	@Override
	public String nombre_de_error_union_filesystem_corrupto() {
		return "UnionFileSystem 오류 - 손상된 파일";
	}

	@Override
	public String paso1_union_filesystem_corrupto(String nombreArchivo) {
		return "모드팩을 처음부터 완전히 재설치하세요";
	}

	@Override
	public String paso2_union_filesystem_corrupto() {
		return "Luna Pixel을 사용 중이라면 ATLauncher로 전환하세요";
	}

	@Override
	public String paso3_union_filesystem_corrupto() {
		return "재설치 전에 인터넷 연결 상태와 디스크 여유 공간을 확인하세요";
	}

	@Override
	public String habilitarProxySysOutSysErrMensaje() {
		return "ProxySysOutSysErr를 활성화하시겠습니까?\n\n" + "이 옵션은 런처가 로그를 제공하지 않을 때 " + Statics.nombre_cd.obtener()
				+ "가 System.out과 System.err에 접근할 수 있게 해줍니다.\n\n" + "수동으로 로그를 붙여넣을 수 없을 경우에만 활성화해야 합니다.\n\n"
				+ "경고: 일부 모드나 런처와 충돌할 수 있습니다.\n\n" + "변경 사항을 적용하려면 게임/앱을 다시 시작해야 합니다.";
	}

	@Override
	public String confirmacionTitulo() {
		return "확인";
	}

	@Override
	public String proxyHabilitadoMensaje() {
		return "ProxySysOutSysErr가 성공적으로 활성화되었습니다.\n\n" + "변경 사항을 적용하려면 " + Statics.nombre_cd.obtener()
				+ "를 다시 시작해야 합니다.";
	}

	@Override
	public String informacionTitulo() {
		return "정보";
	}

	@Override
	public String errorAzureGeckoLibInicializoPronto(boolean azureLibError, boolean geckoLibError,
			boolean connectorPresente) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");

		if (azureLibError && geckoLibError) {
			mensaje.append("치명적 오류: AzureLib 및 GeckoLib이(가) 너무 일찍 초기화되었습니다! ");
		} else if (azureLibError) {
			mensaje.append("치명적 오류: AzureLib이(가) 너무 일찍 초기화되었습니다! ");
		} else if (geckoLibError) {
			mensaje.append("치명적 오류: GeckoLib이(가) 너무 일찍 초기화되었습니다! ");
		}

		mensaje.append("이 오류는 Fabric 모드를 Fabric이 아닌 버전의 라이브러리로 사용하려 할 때 발생합니다. ");

		if (connectorPresente) {
			mensaje.append(
					"호환성 모드(Sinytra Connector 또는 specialcompatibilityoperation)가 감지되어 Forge 또는 FeatureCreep 환경에서 Fabric 모드를 실행하려 한다는 것을 의미합니다. ");
			mensaje.append("문제를 일으키는 특정 모드를 식별하려면 로그에서 'FabricMC 초기화 오류'를 확인하세요. ");
		}

		mensaje.append("AzureLib과 GeckoLib은 애니메이션 모드에 필수적이지만 올바른 플랫폼(Fabric 또는 Forge)과 일치해야 합니다. ");
		mensaje.append("이 초기화 충돌로 인해 게임이 애니메이션 모드를 제대로 로드할 수 없습니다.");

		mensaje.append("</b>");
		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_azure_geckolib_inicializo_pronto() {
		return "라이브러리가 너무 일찍 초기화됨";
	}

	@Override
	public String paso1_azure_geckolib_inicializo_pronto() {
		return "로그에서 'FabricMC 초기화 오류'를 확인하여 문제 있는 모드를 식별하세요";
	}

	@Override
	public String paso2_azure_geckolib_inicializo_pronto() {
		return "플랫폼(Forge 또는 Fabric)에 맞는 올바른 버전의 AzureLib/GeckoLib을 사용하고 있는지 확인하세요";
	}

	@Override
	public String errorCompatibilidadC2ME() {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적 오류: C2ME와 연결 모드 간의 호환성 문제. "
				+ "이 오류는 C2ME가 Sinytra Connector 또는 specialcompatibilityoperation과 같은 연결 모드 환경에서 제한된 Java 내부 구성 요소에 액세스하려 할 때 발생합니다. "
				+ "<b>C2ME는 이러한 환경과 호환되지 않지만, <a href='https://www.curseforge.com/minecraft/mc-mods/c3me'>C3ME</a>는 추천 대체 옵션</b>으로, 연결 모드와 정상적으로 작동합니다. "
				+ "Java 보안 권한 충돌로 인해 게임을 시작할 수 없습니다.</b>";
	}

	@Override
	public String nombre_de_error_compatibilidad_c2me() {
		return "C2ME와 연결 모드의 호환성 문제";
	}

	@Override
	public String paso1_compatibilidad_c2me() {
		return "mods 폴더에서 C2ME를 제거하세요";
	}

	@Override
	public String paso2_compatibilidad_c2me() {
		return "대신 <a href='https://www.mcmod.cn/class/15818.html'>C3ME</a>를 다운로드하여 설치하세요 (Sinytra Connector와 호환됨)";
	}

	@Override
	public String paso3_compatibilidad_c2me() {
		return "모든 연결 모드(Sinytra Connector 등)가 최신 버전으로 업데이트되었는지 확인하세요";
	}

	@Override
	public String errorJEIPluginFallido(String nombreClase, String modId, String pluginId) {
		return "<b style='color:#" + config.obtenerColorError() + "'>치명적 오류: '" + modId + "' 모드의 JEI 플러그인 로딩 실패. 클래스 '"
				+ nombreClase + "' (플러그인 ID: '" + pluginId + "') 가 오류를 발생시켜 게임 시작 중 충돌이 발생하고 있습니다. "
				+ "게임 초기화를 방해하는 호환되지 않거나 손상된 JEI 통합을 모드가 가지고 있을 때 이 문제가 발생합니다.</b>";
	}

	@Override
	public String nombre_de_error_jei_plugin_fallido() {
		return "JEI 플러그인 실패 - 충돌 유발";
	}

	@Override
	public String paso1_jei_plugin_fallido(String modId) {
		return "모드 <b>" + modId
				+ "</b> 에 문제가 있는 JEI 플러그인이 포함되어 충돌을 일으키고 있습니다. <b>모드 트리</b> 기능을 사용하여 문제를 일으키는 모드를 확인하세요";
	}

	@Override
	public String paso2_jei_plugin_fallido(String modId) {
		return "충돌이 해결되는지 확인하기 위해 모드 폴더에서 일시적으로 모드 <b>" + modId + "</b> 를 제거하세요";
	}

	@Override
	public String paso3_jei_plugin_fallido(String modId) {
		return "모드 <b>" + modId + "</b> 의 업데이트를 찾거나 JEI 플러그인 문제를 개발자에게 보고하세요. " + "그동안 게임을 시작하려면 모드를 제거해야 합니다";
	}

	@Override
	public String tituloLectador() {
		return "로그 리더 - 충돌 탐지기";
	}

	@Override
	public String obtenerTituloLeyenda() {
		return "색상 범례";
	}

	@Override
	public String obtenerErrorEnLeyenda() {
		return "치명적 오류";
	}

	@Override
	public String obtenerStacktraceEnLeyenda() {
		return "스택 트레이스";
	}

	@Override
	public String obtenerTituloError() {
		return "오류";
	}

	@Override
	public String obtenerErrorAlProcesarLinea() {
		return "선택한 줄을 처리하는 도중 오류 발생";
	}

	@Override
	public String obtenerNombreError() {
		return "오류 이름";
	}

	@Override
	public String obtenerDescripcionError() {
		return "자세한 설명";
	}

	@Override
	public String obtenerSeleccionarConsola() {
		return "로그 선택";
	}

	@Override
	public String obtenerNombreErrorPorDefecto() {
		return "미확인 오류";
	}

	@Override
	public String obtenerDescripcionErrorPorDefecto() {
		return "기록에서 치명적인 오류가 감지되었습니다. " + "근본 원인을 파악하려면 스택 트레이스를 확인하세요.";
	}

	@Override
	public String obtenerErrorLecturaArchivo() {
		return "기록 파일을 읽을 수 없습니다. " + "파일이 존재하고 읽기 권한이 있는지 확인하세요.";
	}

	@Override
	public String obtenerEtiquetaBotonLectador() {
		return "로그 분석기";
	}

	@Override
	public String errorRegistroSuscriptoresAutomaticos(String modId, String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("치명적 오류: '").append(modId).append("' 모드의 자동 이벤트 구독자 등록에 실패했습니다. ");

		mensaje.append("문제 있는 클래스: <b>").append(nombreClase).append("</b>. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("이 클래스는 다음 위치에 있습니다: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", 기타...");
			mensaje.append("</b>. ");
		}

		mensaje.append("모드가 이벤트 구독자로 클래스를 자동 등록하려 하지만 클래스를 로드할 수 없을 때 이 오류가 발생합니다. ");
		mensaje.append("<b>로그에서 이 메시지 이전의 다른 오류를 확인하세요. 실제 원인은 이전 로드 실패일 수 있습니다</b>.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_registro_suscriptores_automaticos() {
		return "자동 구독자 등록 실패";
	}

	@Override
	public String paso1_registro_suscriptores_automaticos(String modId, String nombreClase) {
		return "모드 <b>" + modId + "</b>가 클래스 <b>" + nombreClase
				+ "</b>를 자동 구독자로 등록하려 하지만 실패했습니다. 이 클래스가 존재하고 접근 가능한지 확인하세요";
	}

	@Override
	public String paso2_registro_suscriptores_automaticos(String modId, String nombreClase,
			List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("문제 있는 클래스 <b>" + nombreClase + "</b>는 다음 파일에 있습니다: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", 기타...");
			paso.append("</b>. ");
			paso.append("<b>모드 트리</b> 기능을 사용해 문제 있는 클래스를 포함한 정확한 파일을 확인하세요");
			return paso.toString();
		}
		return "클래스 <b>" + nombreClase + "</b>가 어떤 모드 파일에도 없습니다. 모드 <b>" + modId
				+ "</b>가 올바르게 설치되었는지 확인하세요. <b>모드 트리</b> 기능을 사용해 문제를 찾으세요";
	}

	@Override
	public String paso3_registro_suscriptores_automaticos(String modId) {
		return "모드 <b>" + modId + "</b>를 사용 중인 마인크래프트 및 포지 버전과 호환되는 최신 버전으로 업데이트하세요. "
				+ "문제가 지속되면 개발자에게 문제 클래스와 함께 오류를 보고하세요";
	}

	@Override
	public String paso4_registro_suscriptores_automaticos() {
		return "<b>로그의 이 메시지 이전 오류들</b>을 확인하세요. 실제 문제는 이전 로드 실패일 수 있습니다. "
				+ "때때로 이전 오류가 이벤트 등록에 필요한 클래스 로드를 방해할 수 있습니다";
	}

	@Override
	public String limpiado() {
		// TODO Auto-generated method stub
		return "정리됨";
	}

	@Override
	public String original() {
		// TODO Auto-generated method stub
		return "원본";
	}

	@Override
	public String verEnConsola() {
		// TODO Auto-generated method stub
		return "로그에서 보기";
	}

	@Override
	public String advertencia() {
		// TODO Auto-generated method stub
		return "경고";
	}

	@Override
	public String fatal() {
		// TODO Auto-generated method stub
		return "치명적";
	}

	@Override
	public String noRegistroDeBattly() {
		// TODO Auto-generated method stub
		return "BattlyLauncher에는 복사할 수 있는 로그나 콘솔이 없습니다. 게임을 재시작하면서 STDOUT과 STDERR를 가로채기 위해 ProxySysOutSysErr를 사용할 수 있지만, STDOUT이나 STDERR를 수정하는 모드와 충돌할 수 있습니다.";
	}

	@Override
	public String noRegistroDeNightWorld() {
		// TODO Auto-generated method stub
		return "NightWorld 설정에서 디버그 모드를 활성화하여 런처 로그를 확보해야 합니다. 특히 STDOUT과 STDERR를 포함하기 때문에 매우 중요합니다.";
	}

	@Override
	public String noRegistroDeMCServidor() {
		// TODO Auto-generated method stub
		return "서버 터미널의 내용을 저장하거나 붙여넣어야 합니다. 다른 로그에는 없는 정보(예: STDOUT, STDERR 및 기타 오류)가 포함되어 있기 때문입니다. 최근 세션의 내용을 붙여넣어 주세요. 앞으로는 매번 붙여넣지 않도록 하려면 명령어 뒤에 >> cd_launcherlog를 추가하여 터미널 출력을 파일에 저장할 수 있습니다(이미지 참조). 이렇게 하면 터미널에 표시되지 않고 해당 파일에만 기록됩니다.";
	}

	@Override
	public String errorLexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		sb.append("치명적 오류: NeoForge 환경에서 LexForge 변환기가 감지되었습니다. ");
		sb.append("</b>");

		sb.append("관련 클래스: <b>").append(claseReceptora).append("</b>. ");
		sb.append("영향을 받는 인터페이스는 <b>").append(interfazObjetivo).append("</b>이며, ");
		sb.append("다음 메서드가 누락되었습니다: <b>").append(firmaMetodoFaltante).append("</b>. ");

		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("클래스 위치: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", 기타...");
			sb.append("</b>. ");
		} else {
			sb.append("해당 클래스를 포함하는 JAR 파일을 찾을 수 없습니다. 그림자 처리되었거나 jar-in-jar로 포함되었을 수 있습니다. ");
		}

		sb.append("MinecraftForge/LexForge용으로 컴파일된 ModLauncher 변환기/서비스가 ");
		sb.append("호환되지 않는 ModLauncher API 버전과 함께 NeoForge에서 로드될 때 이 오류가 발생합니다. ");
		sb.append("NeoForge 전용 버전으로 구성 요소를 업데이트하거나 교체하세요.");
		return sb.toString();
	}

	@Override
	public String nombre_de_LexForgeMLTransformerEnNeoForge() {
		return "NeoForge에서 사용된 LexForge 변환기";
	}

	@Override
	public String paso1_LexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante) {
		return "비호환 변환기를 식별하세요: <b>" + claseReceptora + "</b>. " + "기대되는 API는 <b>" + interfazObjetivo
				+ "</b>이며, 다음이 누락되었습니다: <b>" + firmaMetodoFaltante + "</b>. "
				+ "Mod가 <b>META-INF/services</b>에 이 클래스를 등록했는지 확인하고, NeoForge에서 제거하거나 비활성화하세요.";
	}

	@Override
	public String paso2_LexForgeMLTransformerEnNeoForge(List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder();
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("관련 모드 위치: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", 기타...");
			sb.append("</b>. ");
		} else {
			sb.append("해당 클래스를 포함하는 JAR를 찾을 수 없습니다. jar-in-jar 및 쉐도잉된 종속성을 확인하세요. ");
		}
		sb.append("일시적으로 해당 JAR를 제거하거나 NeoForge 호환 버전을 사용하여 원인을 확인하세요.");
		return sb.toString();
	}

	@Override
	public String paso3_LexForgeMLTransformerEnNeoForge() {
		return "구성 요소를 NeoForge 전용 버전으로 교체하거나, NeoForge에서 사용하는 ModLauncher 버전을 기준으로 다시 컴파일하세요. "
				+ "오래된 LexForge/MinecraftForge 바이너리를 피하세요.";
	}

	@Override
	public String paso4_LexForgeMLTransformerEnNeoForge() {
		return "Mods 폴더를 정리하고 중복된 jar-in-jar 항목을 제거하세요. 필요 시 런처 캐시를 삭제하고 " + "재시작하여 LexForge 변환기가 더 이상 로드되지 않는지 확인하세요.";
	}

	@Override
	public String errorWaterMediaXenonIncompatible(String modNombre, String modId, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("WaterMedia를 시작할 수 없습니다: Xenon ");
		sb.append("(").append(modId).append(") ");
		if (modNombre != null && !modNombre.isEmpty())
			sb.append("[").append(modNombre).append("] ");
		sb.append("과 호환되지 않습니다.</b> ");
		sb.append("Xenon을 제거하고 Embeddium 또는 Sodium을 사용하세요. ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("발견 위치: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", 기타...");
			sb.append("</b>.");
		}
		return sb.toString();
	}

	@Override
	public String nombreDeWaterMediaXenonIncompatible() {
		return "WaterMedia와 Xenon 불호환";
	}

	@Override
	public String paso1WaterMediaXenonIncompatible(String modNombre, String modId) {
		String label = "Xenon (" + modId + ")";
		if (modNombre != null && !modNombre.isEmpty())
			label += " [" + modNombre + "]";
		return label + "이(가) WaterMedia와 호환되지 않습니다. 프로필에서 제거하세요.";
	}

	@Override
	public String paso2WaterMediaXenonIncompatible(List<String> modsUbicacion) {
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			StringBuilder sb = new StringBuilder("위치: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", 기타...");
			sb.append("</b>. 해당 JAR 파일을 삭제하세요.");
			return sb.toString();
		}
		return "JAR 파일을 찾을 수 없습니다. mods 폴더를 확인하고 Xenon을 제거하세요.";
	}

	@Override
	public String paso3WaterMediaXenonIncompatible() {
		return "Embeddium 또는 Sodium을 대체로 설치하고 게임을 재시작하세요.";
	}

	@Override
	public String nombreDeTaczDeflaterCerrado() {
		return "압축 오류 (TACZ)";
	}

	@Override
	public String errorTaczDeflaterCerrado(java.util.List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b>TACZ 리소스 복사 도중 Deflater가 종료되었습니다.</b> ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("관련된 항목: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", 기타");
			sb.append("</b>. ");
		}
		sb.append("<br/><b>해결 방법:</b> <code>tacz/tacz-pre.toml</code>에서 <code>DefaultPackDebug=true</code>로 설정하세요. ")
				.append("필요시 먼저 맵을 생성한 후 활성화하세요.");
		return sb.toString();
	}

	@Override
	public String pasoTaczDeflaterCerrado() {
		return "tacz/tacz-pre.toml에서 DefaultPackDebug=true로 설정하세요. 필요하면 먼저 맵을 생성하고 활성화하세요.";
	}

	@Override
	public String nombreDeFuncionesDeDensidadNoVinculadas() {
		return "밀도 함수 미바인딩";
	}

	@Override
	public String errorFuncionesDeDensidadNoVinculadas(java.util.List<String> claves) {
		StringBuilder sb = new StringBuilder("<b>레지스트리에 밀도 함수가 누락되었습니다.</b> ");
		if (claves != null && !claves.isEmpty()) {
			sb.append("누락됨: ");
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
				"<br/><b>해결 방법:</b> 해당 함수를 정의하는 mod/datapack을 설치하거나 활성화하고 재시작하세요. 이 문제의 또 다른 흔한 원인은 필요한 mod는 설치했지만, 그 mod에 문제가 있거나 다른 mod와 충돌하는 경우입니다. 예를 들어, Terralith는 많은 문제를 일으키며 이 오류와 JSON 오류를 포함한 다양한 문제를 유발할 수 있습니다.");
		return sb.toString();
	}

	@Override
	public String pasoFuncionesDeDensidadNoVinculadas() {
		return "해당 함수를 제공하는 모드/데이터팩을 설치하거나 활성화하고 게임을 재시작하세요.";
	}

	@Override
	public String errorRailwaysCreate6Alfa(String claveFaltante) {
		// 짧고 오류 색상의 메시지로 모드를 명시적으로 언급
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("등록 항목이 존재하지 않음: ").append(claveFaltante).append(". ");
		sb.append("Create 6용 Steam & Railways 알파 버전에서 자주 발생합니다.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeRailwaysCreate6Alfa() {
		return "Create 6: Steam & Railways (알파)";
	}

	@Override
	public String pasoRailwaysCreate6Alfa() {
		return "Create 6용 Steam & Railways 알파 버전을 호환 가능한 버전으로 제거하거나 교체하세요.";
	}

	@Override
	public String errorConflictoMultiworldRendimiento() {
		// 짧고 오류 색상, 직접적인 권장사항 포함
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("로딩 충돌: Multiworld와 Sodium/Embeddium/Rubidium 함께 사용 시 ")
				.append("IncompatibleClassChangeError (FabricLoader.getInstance) 발생. ")
				.append("권장: Multiworld 또는 성능 모드 중 하나를 제거하거나 호환되는 버전을 사용하세요.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeConflictoMultiworldRendimiento() {
		return "충돌: Multiworld과 성능 모드";
	}

	@Override
	public String pasoConflictoMultiworldRendimiento() {
		return "Multiworld 또는 Sodium/Embeddium/Rubidium을 제거하거나, 서로 호환되는 버전으로 업데이트하세요.";
	}

	@Override
	public String problema_con_graficas_sodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Sodium이 호환되지 않는 그래픽 드라이버를 감지했습니다. "
				+ "GPU 드라이버를 최소 요구 사양 이상으로 업데이트하거나 Sodium 가이드를 따르세요." + "</b>";
	}

	@Override
	public String nombreErrorContextoOpenGL() {
		return "OpenGL 컨텍스트 오류";
	}

	@Override
	public String errorContextoOpenGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OpenGL 실패: 현재 컨텍스트가 없거나 이 컨텍스트에서 해당 기능을 사용할 수 없습니다. " + "비디오 드라이버 문제일 수도 있습니다." + "</b>";
	}

	@Override
	public String paso1ErrorContextoOpenGL() {
		return "GPU 드라이버를 업데이트하거나 재설치하고 재시작하세요. 오버레이 기능을 비활성화하고 성능 모드 없이 실행해 보세요.";
	}

	@Override
	public String copiadoAlPortapapeles() {
		return "링크가 클립보드에 복사되었습니다.";
	}

//Coreano
	@Override
	public String buscarDentroDeComprimidos() {
		return "압축 파일 내부 검색 (.zip/.jar/.war/.ear/.fpm/.rar(자바용)*)";
	}

	@Override
	public String error_resolucion_textura(String recurso, String tamaño) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "텍스처 해상도 오류: 다음을 조정할 수 없음 " + recurso
				+ " - 크기: " + tamaño + "</b>";
	}

	@Override
	public String nombre_de_error_resolucion_textura() {
		return "텍스처 해상도 오류";
	}

	@Override
	public String solucion_resolucion_textura() {
		return "이 오류는 텍스처가 너무 크거나 리소스 팩이 지나치게 많을 때 발생합니다. " + "해상도가 낮은 리소스 팩을 사용하거나 일부 리소스 팩을 제거해 보세요. "
				+ "허용된 해상도를 초과하는 맞춤형 텍스처를 추가하지 않았는지 확인하세요.";
	}

	@Override
	public String error_modlauncher_path() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "ModLauncher 서비스 오류: 잘못된 문자가 포함된 경로. "
				+ "ModLauncher 서비스는 ASCII 이외의 문자나 특수 문자를 포함한 경로를 처리할 수 없습니다. "
				+ "문제가 되는 문자에는 ¡, !, مرحبا, Olá, سلام, Привет, 你好, Saluton, こんにちは, 안녕하세요 가 있으며, 특히 이름 끝에 있는 '\"' 문자는 매우 치명적입니다. "
				+ "ModLauncher에서 흔히 사용되는 서비스 컴포넌트로는 " + Statics.nombre_cd.obtener() + ", "
				+ Config.obtenerInstancia().obtenerNombreCD()
				+ ", FeatureCreep, Vivicraft, Optifine, Sodium, clonos, Iris Shaders/Oculus, MixerLogger, CrashAssistant 및 Sintrya Connector 등이 있습니다. "
				+ "모든 서비스를 제거할 수는 있지만, 경로 이름 자체로 인해 다른 문제가 발생할 수 있습니다. "
				+ "해결 방법: 공백이나 특수 문자 없이 ASCII 문자(a-z, A-Z, 0-9)만 사용하도록 인스턴스 이름을 변경하세요.</b>";
	}

	@Override
	public String nombre_error_modlauncher_path() {
		return "ModLauncher 경로 오류";
	}

	@Override
	public String solucion_modlauncher_path() {
		return "인스턴스 경로에 ASCII가 아닌 문자나 특수 문자가 포함될 경우 이 오류가 발생합니다. " + "ModLauncher 서비스는 이러한 경로를 처리할 수 없습니다. "
				+ "해결 방법: 인스턴스 이름을 ASCII 문자(a-z, A-Z, 0-9)만 사용하도록 바꾸고, 공백과 특수 문자는 피하세요. "
				+ "특히 이름 끝에 있는 '\"' 문자는 매우 문제를 일으키므로 주의 깊게 확인하세요.";
	}

	@Override
	public String tituloEditorCodice() {
		return "코디체 편집기";
	}

	@Override
	public String nuevo() {
		return "새로 만들기";
	}

	@Override
	public String actualizarSeleccionado() {
		return "선택 항목 업데이트";
	}

	@Override
	public String eliminarSeleccionado() {
		return "선택 항목 삭제";
	}

	@Override
	public String exportarJSON() {
		return "JSON 내보내기...";
	}

	@Override
	public String guardarTodo() {
		return "모두 저장";
	}

	@Override
	public String general() {
		return "일반";
	}

	@Override
	public String id() {
		return "ID";
	}

	@Override
	public String paraBuscar() {
		return "검색할 텍스트";
	}

	@Override
	public String filtro() {
		return "필터 (ID)";
	}

	@Override
	public String criticalidad() {
		return "중요도 (경고/오류/치명적)";
	}

	@Override
	public String prioridad() {
		return "우선순위";
	}

	@Override
	public String lista() {
		return "검사 목록";
	}

	@Override
	public String colIdioma() {
		return "언어";
	}

	@Override
	public String colNombre() {
		return "이름";
	}

	@Override
	public String colResultado() {
		return "결과";
	}

	@Override
	public String vistaJson() {
		return "JSON 미리보기";
	}

	@Override
	public String idiomas() {
		return "언어 (모두 필수)";
	}

	@Override
	public String elegirFiltro() {
		return "선택...";
	}

	@Override
	public String eligeFiltroMsg() {
		return "필터를 선택하세요";
	}

	@Override
	public String eligeFiltroTitulo() {
		return "사용 가능한 필터";
	}

	@Override
	public String faltanCampos() {
		return "모든 필수 일반 항목을 입력하세요.";
	}

	@Override
	public String critInvalida() {
		return "잘못된 중요도입니다. ADVERTENCIA(경고), ERROR(오류), FATAL(치명적) 중 하나를 사용하세요.";
	}

	@Override
	public String filtroNoExiste() {
		return "지정한 필터가 존재하지 않습니다.";
	}

	@Override
	public String faltanIdiomas() {
		return "모든 언어에 대해 이름과 결과를 입력하세요:";
	}

	@Override
	public String verificacionInvalida() {
		return "검사 항목이 잘못되었습니다. 필드를 확인하세요.";
	}

	@Override
	public String guardadoOk() {
		return "저장 완료.";
	}

	@Override
	public String editorCodiceBoton() {
		return "이유 추가";
	}

	@Override
	public String descripcionEditorCodice() {
		return "여기에 이유를 등록할 수 있습니다. ID가 필요하며, 특수 문자, 악센트 기호, 공백 없이 문자열로 작성해야 합니다. 필터에는 \"줄 포함\"을 사용하여 줄 내 문자열 검색, \"전체 포함\"은 로그 전체에 특정 문자열이 있는지 확인, \"정규식 줄\"은 줄 단위 정규식 매칭, \"정규식 전체\"는 전체 로그에서 정규식 검색(줄 단위 버전 사용 권장)을 할 수 있습니다. 색상을 지정하려면 FATAL(치명적), ERROR(오류), ADVERTENCIA(경고) 중 하나의 중요도를 설정해야 합니다. 모든 언어에 대해 화면에 표시될 이름과 결과를 입력해야 합니다. 검사 항목을 추가하거나 삭제할 수 있으며, 완료 시 저장됩니다.";
	}

	@Override
	public String descartarCambios() {
		return "현재 검사에서 저장되지 않은 변경 사항을 취소하시겠습니까?";
	}

	@Override
	public String confirmacion() {
		return "확인";
	}

	@Override
	public String guardarAntesDeSalir() {
		return "나가기 전에 변경 사항을 저장하시겠습니까?";
	}

	@Override
	public String salirSinGuardar() {
		return "저장하지 않고 나가기";
	}

	@Override
	public String errorConfiguracionServicio(String clase, List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("치명적 오류: modlauncher 서비스(IDependencyLocator) 로딩 실패.<br>");
		sb.append("🔹 <b>문제 클래스:</b> <code>").append(clase).append("</code><br>");

		if (mods != null && !mods.isEmpty()) {
			sb.append("🔸 <b>영향받은 모드:</b> ").append(String.join(", ", mods)).append("<br>");
		} else {
			sb.append("🔸 <b>모드를 식별할 수 없습니다.</b> 최근 설치한 모드, 개발 중인 모드 또는 잘못 패키징된 모드를 확인하세요.<br>");
		}

		sb.append("🔸 <b>원인:</b> 모드의 <code>META-INF/services/...</code> 파일이 손상되었거나, ");
		sb.append("현재 Forge/NeoForge 버전과 호환되지 않거나, 잘못된 버전용 모드입니다.<br>");
		sb.append("🔸 <b>결과:</b> Forge/NeoForge가 모드의 의존성을 등록할 수 없어 ");
		sb.append("게임 시작이 차단됩니다.<br>");
		sb.append("🔸 <b>해결책:</b> 문제 있는 모드를 업데이트, 재설치 또는 삭제하세요. ");
		sb.append("개발 중인 모드를 사용하는 경우 정확한 Forge/NeoForge 버전에 맞게 컴파일되었는지 확인하세요.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombre_error_configuracion_servicio() {
		return "서비스 구성 오류 (IDependencyLocator)";
	}

	@Override
	public String paso1_configuracion_servicio(List<String> mods) {
		if (mods == null || mods.isEmpty()) {
			return "1. 원인 모드 식별: 최근 설치하거나 개발 중인 모드를 확인하세요.";
		}
		return "1. 문제가 있는 모드는: " + String.join(", ", mods);
	}

	@Override
	public String paso2_configuracion_servicio() {
		return "2. 모드를 업데이트, 재설치 또는 삭제하세요. Forge/NeoForge와 호환되는 버전을 사용하고 있는지 확인하세요.";
	}

	@Override
	public String errorMetodoInexistente(String metodo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>치명적 오류: 존재하지 않는 메서드.</b><br>" + "모드가 <b style='color:#"
				+ colorCodigo + "'>" + metodo + "</b> 메서드를 호출하려 했지만, " + "이 메서드는 현재 게임 또는 다른 모드 버전에 존재하지 않습니다.<br>"
				+ "<span style='color:#" + colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta)
				+ "</span>";
	}

	@Override
	public String nombre_error_metodo_inexistente() {
		return "존재하지 않는 메서드 (NoSuchMethodError)";
	}

	@Override
	public String paso1_metodo_inexistente() {
		return "1. 이 오류는 모드가 현재 게임 버전이나 다른 모드와 호환되지 않을 때 발생합니다.";
	}

	@Override
	public String paso2_metodo_inexistente() {
		return "2. 관련된 모든 모드를 업데이트하세요. 지속되면 영향을 받은 모드의 제작자에게 오류를 보고하세요.";
	}

	@Override
	public String errorCampoInexistente(String campo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>치명적 오류: 존재하지 않는 필드.</b><br>" + "모드가 <b style='color:#"
				+ colorCodigo + "'>" + campo + "</b> 필드에 접근하려 했지만, " + "이 필드는 현재 게임 또는 다른 모드 버전에 존재하지 않습니다.<br>"
				+ "<span style='color:#" + colorCodigo + "; font-family:monospace;'>" + escapeHtml(lineaCompleta)
				+ "</span>";
	}

	@Override
	public String nombre_error_campo_inexistente() {
		return "존재하지 않는 필드 (NoSuchFieldError)";
	}

	@Override
	public String paso1_campo_inexistente() {
		return "1. 이 오류는 일반적으로 모드가 현재 게임 버전이나 다른 모드와 호환되지 않을 때 발생합니다.";
	}

	@Override
	public String paso2_campo_inexistente() {
		return "2. 영향받은 모든 모드를 업데이트하세요. 문제가 계속되면 오류를 유발한 모드의 개발자에게 문의하세요.";
	}

	@Override
	public String mensajeAyudar() {
		String iconoCompartir = Statics.carpeta.resolve("imagenes").resolve("boton_compartir_icon.png").toAbsolutePath()
				.toUri().toString();
		String colorTexto = Config.obtenerInstancia().obtenerColorInfo();

		return "" + "<div style='color:" + colorTexto + ";'>" + "  <strong>도움이 필요하십니까?</strong><br>"
				+ "  해결 방법을 모르거나 여기에 원인이 없으면 소셜 미디어를 통해 도움을 받을 수 있습니다. " + "  <img src='" + iconoCompartir
				+ "' alt='공유' style='height:12px;vertical-align:middle;'/> "
				+ "  <strong>공유</strong> 버튼을 사용하여 로그와 분석 결과 링크를 팀에 전달하세요. "
				+ "  모드팩 제작자나 기관이라면 <code>crash_detector/plantilla.htm</code> 파일을 수정하여 " + "  팀 전용 링크를 맞춤 설정할 수 있습니다."
				+ "</div>";
	}

	@Override
	public String restablecerPlantilla() {
		return "템플릿 초기화";
	}

	@Override
	public String restablecer() {
		return "초기화";
	}

	@Override
	public String restablecerImagenMensjae(String nombreImagen) {
		return nombreImagen + "을(를) 기본값으로 초기화하시겠습니까?";
	}

	@Override
	public String restablecerPlantillaMensaje() {
		return "템플릿을 기본값으로 초기화하시겠습니까?";
	}

	@Override
	public String faltar_de_clases_azurelib() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>AzureLib 클래스가 누락되었습니다. 이미 AzureLib이 있다면, 2025년 10월 8일 이전 버전을 설치하세요. 흔히 발생하는 문제입니다. AzureLib이 없다면 최신 버전을 설치하세요.</b>";
	}

	@Override
	public String errorHealightINT() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "모드 <code>healight</code> 가 치명적인 오류를 발생시키고 있습니다: <code>java.lang.NoSuchFieldError: INT</code>. "
				+ "이 오류는 모드가 MCForge 47.10 이상의 마인크래프트 1.20+ 버전에서는 더 이상 존재하지 않는 필드에 접근하려 할 때 발생합니다. "
				+ "이 문제로 인해 게임을 시작할 수 없습니다.</b>";
	}

	@Override
	public String solucionHealightINT() {
		return "• 모드 <code>healight</code> 를 삭제하거나 업데이트하세요. " + "현재 버전은 1.20.1용 MinecraftForge 47.10과 호환되지 않습니다. "
				+ "모드의 최신 버전을 찾거나 대체 옵션을 고려하세요.";
	}

	@Override
	public String nombreErrorHealightINT() {
		return "치명적 오류: healight - 'INT' 필드를 찾을 수 없음";
	}

	@Override
	public String errorMetodoAbstractoNoImplementadoDetallado(String clase, String metodo, String interfaz,
			String origen) {
		String colorError = config.obtenerColorError();
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(colorError).append(";'>").append("클래스 <code>").append(clase)
				.append("</code>가 다음 필수 메서드를 구현하지 않았습니다:<br>").append("<code>").append(metodo).append("</code><br>")
				.append("인터페이스 <code>").append(interfaz).append("</code>에서 정의됨.");

		if (!origen.isEmpty()) {
			sb.append("<br><br>의심되는 모드 또는 파일: <code>").append(origen).append("</code>.");
		}

		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String solucionMetodoAbstractoNoImplementado() {
		return "• 이 오류는 모드가 인터페이스를 구현하지만 필수 메서드를 생략할 때 발생합니다. "
				+ "<b>두 모드 모두</b> 업데이트하세요 (인터페이스를 정의하는 모드와 이를 구현하는 모드). " + "어떤 모드인지 모르겠다면 오류 메시지에 나타난 이름을 찾아보세요.";
	}

	@Override
	public String nombreErrorMetodoAbstractoNoImplementado() {
		return "구현되지 않은 인터페이스 메서드 (AbstractMethodError)";
	}

	@Override
	public String errorMetadataAnimacionEnServidor() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "모드가 <b>전용 서버</b>에서 <b>클라이언트 측</b> 클래스인 "
				+ "(<code>AnimationMetadataSection</code>)를 로드하려 시도하고 있으나, 이는 불가능합니다. "
				+ "이 오류는 모드가 클라이언트와 서버 코드를 제대로 분리하지 않았을 때 자주 발생합니다. "
				+ "<code>ModernFix</code>가 설치되어 있으면 이 문제를 드러낼 수 있지만, 직접적인 원인은 아닙니다.</b>";
	}

	@Override
	public String solucionErrorMetadataAnimacionEnServidor() {
		return "• <b>빠른 해결책:</b> <code>ModernFix</code>를 임시로 제거하여 서버가 시작되는지 확인하세요. "
				+ "시작된다면 문제는 다른 모드가 서버에 클라이언트 클래스를 로드하고 있기 때문입니다.<br>"
				+ "• <b>영구적 해결책:</b> 문제의 원인이 되는 모드(애니메이션 리소스, 맞춤 텍스처 또는 그래픽 라이브러리를 사용하는 모드)를 찾아 업데이트하거나 삭제하세요.<br>";
	}

	@Override
	public String nombreErrorMetadataAnimacionEnServidor() {
		return "서버에서 클라이언트 클래스 로드됨 (AnimationMetadataSection)";
	}

	@Override
	public String errorConfiguracionConnectorCorrupta() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "<code>Sinytra Connector</code> 모드의 설정 파일이 손상되었습니다. "
				+ "게임이 예기치 않게 종료되거나, 쓰기 오류, 모드 충돌로 인해 파일에 널 문자(<code>\\u0000</code>)가 가득 차는 경우 이 문제가 발생합니다.</b>";
	}

	@Override
	public String solucionConfiguracionConnectorCorrupta() {
		return "• 마인크래프트 인스턴스의 <code>config/</code> 폴더로 이동하세요.<br>" + "• connector 관련 모드의 설정 파일을 찾아 삭제하세요.<br>"
				+ "• 게임을 다시 시작하세요: Sinytra Connector가 새롭고 깨끗한 설정 파일을 생성할 것입니다.";
	}

	@Override
	public String nombreErrorConfiguracionConnectorCorrupta() {
		return "Sinytra Connector 설정 손상";
	}

	@Override
	public String errorJarCorruptoConNombre(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "파일 <code>" + nombreJar
				+ "</code>이(가) 손상되었거나 불완전합니다.<br>" + "ZIP 파일의 마지막 헤더가 누락되어 시스템이 내용을 읽을 수 없습니다.<br>"
				+ "이 오류는 일반적으로 다운로드 중단이나 런처 오류 후에 발생합니다.</b>";
	}

	@Override
	public String nombreErrorJarCorruptoConNombre() {
		return "손상된 JAR 파일 (특정 이름 포함)";
	}

	@Override
	public String solucionJarCorrupto() {
		return "• <b>손상된 파일을 삭제</b>하고 공식 출처(CurseForge, MinecraftStorage 등)에서 다시 다운로드하세요.<br>"
				+ "• CurseForge, Technic 또는 Luna Pixel 같은 런처를 사용한다면, "
				+ "파일 무결성을 더 잘 검사하는 <b>ATLauncher</b> 또는 <b>Prism Launcher</b>로 전환하는 것을 고려하세요.<br>"
				+ "• 다운로드 중 인터넷 연결이 안정적인지 확인하세요.";
	}

	@Override
	public String errorCargaNBTMundoCorruptoConByte(String byteCorrupto) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "세계를 불러올 수 없습니다. NBT 파일 중 하나가 손상되었기 때문입니다 "
				+ "(예: <code>level.dat</code>, <code>playerdata/*.dat</code>, 또는 청크 데이터).<br>"
				+ "구체적인 오류는 다음과 같습니다: <code>UTFDataFormatException: 바이트 " + byteCorrupto
				+ " 근처에서 잘못된 입력 형식</code>.<br><br>" + "<b style='color:#" + config.obtenerColorAdvertencia() + ";'>"
				+ "⚠️ 복구 시도 전에 반드시 세계 폴더 전체를 백업하세요.</b><br><br>"
				+ "손상된 파일은 <b>NBT 편집기</b>(예: <a href='https://github.com/tryashtar/nbt-studio'>NBT Studio</a>)를 사용해 복구할 수 있습니다.<br>"
				+ "심각하게 손상된 경우, <b>헥사 에디터</b>(HxD 등)로 무효 바이트를 검사하고 수정할 수 있습니다 " + "(단, NBT 형식에 익숙한 경우에만 권장).<br>"
				+ "마지막 수단으로 백업본에서 복원하거나, <code>FTB Backup</code> 등의 MOD에서 제공하는 '월드 복구' 기능을 사용하세요.</b>";
	}

	@Override
	public String solucionErrorCargaNBTMundoCorrupto() {
		return "• <b>복구 시도 전에 세계 폴더를 완전히 백업하세요</b>.<br>" + "• NBT 편집기(NBT Studio 등)를 사용하여 손상된 파일을 열고 수정하세요.<br>"
				+ "• 실패하면 헥사 에디터로 손상된 바이트 위치를 확인하세요.<br>" + "• 경험이 없다면 최근 백업본에서 복원하세요.";
	}

	@Override
	public String nombreErrorCargaNBTMundoCorrupto() {
		return "세계 손상: NBT 데이터 로드 오류";
	}

	@Override
	public String problema_con_openAL() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>OpenAL에 문제가 있습니다. 가끔 Nouveau 드라이버가 원인일 수 있지만, 때로는 애플리케이션의 OpenAL 버전이 배포판의 버전과 호환되지 않아 배포판에서 제공하는 버전을 사용해야 할 수도 있습니다. 이는 특히 Red Hat 계열 배포판 및 Sound Physics Remastered 같은 사운드 모드와 함께 사용할 때 흔히 발생합니다. 더 많은 도움을 받으려면 다음 가이드를 참조하세요: <a href='https://www.reddit.com/r/linux_gaming/comments/15zrzcw/how_to_fix_minecraft_sound_problems_using/' target='_blank'>리눅스에서 마인크래프트 사운드 문제 해결 방법</a>.</span>";
	}

	@Override
	public String errorArchivoBloqueadoPorOtroProceso() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "서버를 시작할 수 없습니다. 세계의 파일이 다른 프로세스에 의해 잠겨 있기 때문입니다.<br>" + "다음과 같은 경우에 발생합니다:<br>"
				+ "• 이미 서버 인스턴스가 실행 중입니다.<br>" + "• 바이러스 백신 프로그램이나 파일 탐색기가 세계 폴더를 열고 있습니다.<br>"
				+ "• 이전 프로세스가 정상적으로 종료되지 않아 파일이 잠긴 상태입니다.</b>";
	}

	@Override
	public String solucionErrorArchivoBloqueadoPorOtroProceso() {
		return "• <b>모든 서버 인스턴스를 종료하세요</b> (javaw.exe와 같은 백그라운드 프로세스 포함).<br>"
				+ "• 호스팅 패널(Multicraft 등)을 사용한다면 패널에서 서버를 완전히 재시작하세요.<br>"
				+ "• 파일을 잠그고 있다고 의심되면 <b>바이러스 백신을 일시적으로 비활성화하세요</b>.<br>"
				+ "• 로컬 시스템에서는 세계 폴더를 표시하는 모든 Windows 탐색기 창을 닫으세요.<br>"
				+ "• 문제가 지속되면, 세계 폴더 내부의 <code>session.lock</code> 파일을 수동으로 삭제하세요 (다른 서버가 실행 중이지 않다는 확신이 있을 때만).";
	}

	@Override
	public String nombreErrorArchivoBloqueadoPorOtroProceso() {
		return "다른 프로세스에 의해 잠긴 세계 파일";
	}

	@Override
	public String errorClaseFinalExtendida(String claseHija, String clasePadreFinal) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "모드가 <code>" + clasePadreFinal
				+ "</code> 클래스를 확장하려 했지만, " + "이 클래스는 이제 <b>final</b>로 설정되어 상속할 수 없습니다.<br>" + "문제가 있는 클래스는: <code>"
				+ claseHija + "</code>입니다.<br><br>" + "이는 일반적으로 모드가 마인크래프트 또는 다른 기본 모드의 이전 버전용으로 컴파일되었으며, "
				+ "해당 기본 모드가 최근 버전에서 특정 클래스를 <code>final</code>로 지정한 경우에 발생합니다.</b>";
	}

	@Override
	public String solucionErrorClaseFinalExtendida() {
		return "• <b>관련된 모든 모드를 업데이트하세요</b>, 특히 언급된 기본 모드와 관련이 있을 수 있는 모드들.<br>"
				+ "• 문제가 지속되면 현재 마인크래프트 버전과 종속성과 호환되는 모드 버전을 찾아보세요.<br>"
				+ "• 일부 경우, 자식 클래스를 포함한 모드를 일시적으로 제거하면 원인을 확인할 수 있습니다.";
	}

	@Override
	public String nombreErrorClaseFinalExtendida() {
		return "final 클래스 상속 시도";
	}

	@Override
	public String errorRubidiumObsoletoConIris() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "<b>Rubidium</b>(포지용 소듐 포크 중 폐기된 버전)을 <b>Iris 또는 Oculus</b>와 함께 사용하고 있습니다.<br>"
				+ "최근 마인크래프트 버전(1.19.2 이상)에서 " + "Rubidium은 소듐의 업데이트를 따라가지 못했고 관련 모드에 문제가 발생했습니다.<br><br>"
				+ "성능 향상 모드(Sodium, Rubidium, Embeddium, Bedium, Xeonium 등) 또는 Iris Shaders가 다른 모드와 충돌할 때도 이 오류가 발생할 수 있습니다.</b>";
	}

	@Override
	public String solucionRubidiumObsoletoConIris() {
		return "• <b>mods</b> 폴더에서 <b>Rubidium을 제거하세요</b>.<br>"
				+ "• <b><a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a>을 설치하세요</b>, "
				+ "이것은 1.20+ 버전에서 Iris/Oculus를 지원하는, 포지용으로 활발히 유지보수되는 소듐 포크입니다.<br>"
				+ "• 동시에 여러 개의 소듐 포크를 설치하지 않도록 하세요(Rubidium과 Embeddium 같이 설치 금지).<br>"
				+ "• Iris 대신 Oculus를 사용한다면, 그것도 당신의 포지 및 Embeddium 버전과 호환되는지 확인하세요.";
	}

	@Override
	public String nombreErrorRubidiumObsoletoConIris() {
		return "사용 중단된 Rubidium과 Iris/Oculus 함께 사용 (OptionInstance는 final임)";
	}

	@Override
	public String errorVoiceChatPuertoOcupado() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "لا يمكن للتعديل <code>Simple Voice Chat</code> تشغيل خادم الصوت الخاص به لأن "
				+ "منفذ UDP مستخدم بالفعل أو عنوان IP المُعد غير صالح.<br>"
				+ "هذا لا يمنع بدء اللعبة، لكنه يعطل وظيفة الدردشة الصوتية.</b>";
	}

	@Override
	public String solucionErrorVoiceChatPuertoOcupado() {
		return "• <b>أغلق أي نسخة أخرى من ماينكرافت</b> أو تطبيق يستخدم المنفذ UDP 24454.<br>"
				+ "• إذا كنت على خادم، تأكد من أن <b>أي خدمة أخرى</b> لا تستخدم هذا المنفذ.<br>"
				+ "• في إعدادات التعديل (<code>config/voicechat/</code>)، غيّر منفذ UDP إلى منفذ حر (مثلاً 24455).<br>"
				+ "• إذا كنت تستخدم عنوان IP مخصصًا، فتحقق من صحته أو اتركه فارغًا لاستخدام الإعداد الافتراضي.";
	}

	@Override
	public String nombreErrorVoiceChatPuertoOcupado() {
		return "الدردشة الصوتية: منفذ UDP مشغول أو عنوان IP غير صالح";
	}

	@Override
	public String errorBlockItemNuloCreate(String nombreBlockItem) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "블록 아이템 <code>" + nombreBlockItem
				+ "</code>이(가) 블록을 null로 참조하고 있습니다.<br>"
				+ "이 오류는 일반적으로 <b>Create 애드온</b>(예: <code>dndecor</code>, <code>createdeco</code>)에서 발생하며, "
				+ "<code>Amendments</code>, <code>Moonshine</code>과의 충돌 또는 블록 초기화 오류로 인해 나타납니다.<br>"
				+ "<b>참고:</b> 이 오류는 Amendments 자체의 문제가 아니라 등록 로드 과정의 더 깊은 문제를 나타냅니다.</b>";
	}

	@Override
	public String solucionErrorBlockItemNuloCreate() {
		return "• <b>관련된 모든 모드를 업데이트하세요:</b> Create, Amendments, Moonshine 및 모든 애드온(<code>dndecor</code>, <code>createdeco</code> 포함).<br>"
				+ "• 문제가 지속되면 <b>Create 애드온을 일시적으로 하나씩 제거</b>하여 원인을 찾아보세요.<br>"
				+ "• <b>Amendments와 Moonshine이 사용 중인 Create 및 Forge 버전과 호환되는지</b> 확인하세요.<br>"
				+ "• 문제가 있는 애드온의 베타 버전이나 최신 포크가 있는지 확인하세요.";
	}

	@Override
	public String nombreErrorBlockItemNuloCreate() {
		return "Create 애드온에서의 null 블록 아이템";
	}

	@Override
	public String modIncompatibleConCargadorActivo(List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorAdvertencia()).append(";'>")
				.append("활성화된 플랫폼(Forge, Fabric 등)에 속하지 않는 모드가 발견되었습니다:<ul>");
		for (String mod : mods) {
			sb.append("<li><code>").append(mod).append("</code></li>");
		}
		sb.append("</ul>이 문제는 일반적으로 다음 경우에 발생합니다:<br>").append("• 같은 폴더에 <b>Fabric와 Forge</b> 모드를 섞었을 때.<br>")
				.append("• Minecraft의 호환되지 않는 버전용 모드를 설치했을 때.<br>").append("• 모드가 손상되었거나 유효한 JAR 파일이 아닐 때.</b>");
		return sb.toString();
	}

	@Override
	public String solucionModIncompatibleConCargadorActivo() {
		return "• <b>모든 모드가 동일한 플랫폼용인지 확인하세요</b> (Forge <b>또는</b> Fabric, 둘 다 아님).<br>"
				+ "• 각 파일이 어떤 플랫폼으로 인식되는지 확인하려면 <b>모드 트리</b>를 사용하세요.<br>" + "• 알 수 없거나 다른 플랫폼용인 모드는 삭제하세요.<br>"
				+ "• CurseForge나 Prism 같은 런처를 사용한다면 프로필 설정이 올바른지 확인하세요.";
	}

	@Override
	public String nombreModIncompatibleConCargadorActivo() {
		return "활성 로더와 호환되지 않는 모드";
	}

	@Override
	public String errorCreacionModeloFallida(String modid, String nombreModelo) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "모델 <code>" + modid + ":" + nombreModelo
				+ "</code>을(를) 생성할 수 없습니다.<br>" + "이는 모드 <code>" + modid + "</code>의 리소스가 손상되었거나 누락되었거나 "
				+ "사용 중인 마인크래프트 버전과 호환되지 않음을 의미합니다.</b>";
	}

	@Override
	public String solucionErrorCreacionModeloFallida() {
		return "• <b>모드를 업데이트하세요</b>, 인스턴스와 호환되는 최신 버전으로.<br>" + "• 개발 중이거나 사용자 정의된 버전을 사용 중이라면 공식 버전으로 되돌리세요.<br>"
				+ "• JAR 파일이 손상되지 않았는지 확인하세요(다시 설치).<br>" + "• 문제가 지속되면 이 로그를 첨부하여 모드 제작자에게 오류를 보고하세요.";
	}

	@Override
	public String nombreErrorCreacionModeloFallida() {
		return "리소스 모델 생성 실패";
	}

	@Override
	public String conflictoMoonlightIceberg() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "<code>Moonlight</code>과 <code>Iceberg</code> 모드 사이에 치명적인 충돌이 감지되었습니다.<br>"
				+ "두 모드 모두 자원 재로딩 시스템을 호환되지 않는 방식으로 등록하려 하며, " + "이는 유효한 그래픽 컨텍스트가 없어 OpenGL 오류를 유발합니다.<br>"
				+ "이 문제는 Fabric 모드 어댑터를 포함하는 Forge 버전을 사용할 때 흔히 발생합니다.</b>";
	}

	@Override
	public String solucionConflictoMoonlightIceberg() {
		return "• <b>두 모드 모두</b> 현재 Forge 버전과 호환되는 최신 버전으로 업데이트하세요.<br>"
				+ "• 문제가 지속되면 <b>일시적으로 Iceberg를 제거하세요</b>. Moonlight은 다른 많은 모드의 핵심 종속성인 경우가 많습니다.<br>"
				+ "• 중복되거나 혼합된 Forge/Fabric 버전을 설치하지 않았는지 확인하세요.<br>"
				+ "• 다른 모드(Supplementaries, Citadel 등)가 이미 Iceberg 기능을 내장하고 있는지 확인하세요.";
	}

	@Override
	public String nombreConflictoMoonlightIceberg() {
		return "치명적 충돌: Moonlight 대 Iceberg (OpenGL 컨텍스트 없음)";
	}

	@Override
	public String instantanea() {
		return "스냅샷";
	}

	@Override
	public Object desdeUltimaInstantanea() {
		return "마지막 스냅샷 이후";
	}

	@Override
	public String seleccionarUnArchivo() {
		return "파일 선택";
	}

	@Override
	public String instantaneaCreadaCorrectamente() {
		return "스냅샷이 성공적으로 생성되었습니다";
	}

	@Override
	public String errorCreandoInstantanea() {
		return "스냅샷 생성 중 오류 발생";
	}

	@Override
	public String consejo() {
		return "팁";
	}

	@Override
	public String resultadoMuestra() {
		return "결과 보기";
	}

	@Override
	public String historaDeModsDesc() {
		return "<html>" + "<body style='font-family: sans-serif; font-size: 12px;'>"
				+ "  <b>팁:</b> 두 개의 기록 파일을 선택하여 모드 목록을 비교하세요. "
				+ "  결과는 정규화된 이름을 기준으로 <span style='color:%s;'>추가됨 (+)</span>과 "
				+ "  <span style='color:%s;'>제거됨 (&#8722;)</span>을 표시합니다. "
				+ "  '스냅샷' 버튼을 사용하면 기존 파일의 .instantanea 확장자 복사본을 만들 수 있습니다." + "</body>" + "</html>";
	}

	@Override
	public String texto_de_boton_compartir_markdown() {
		return "로그 링크를 마크다운 형식으로 가져오기 (보고서 없음)";
	}

	@Override
	public String titulo_configuracion() {
		return "설정";
	}

	@Override
	public String columna_url() {
		return "URL";
	}

	@Override
	public String error_inesperado_al_compartir() {
		return "공유 중 예기치 못한 오류가 발생했습니다.";
	}

	@Override
	public String error_inesperado_al_generar_enlaces() {
		return "링크 생성 중 예기치 못한 오류가 발생했습니다.";
	}

	@Override
	public String error_inesperado_al_procesar_boton() {
		return "버튼 처리 중 예기치 못한 오류가 발생했습니다.";
	}

	@Override
	public String sin_archivo_para_abrir() {
		return "열 파일이 없습니다.";
	}

	@Override
	public String archivo_no_existe_prefijo() {
		return "파일이 존재하지 않습니다:\n";
	}

	@Override
	public String no_se_pudo_editar_se_copia_ruta() {
		return "편집기에서 열 수 없습니다.\n경로가 클립보드에 복사됩니다.";
	}

	@Override
	public String no_se_pudo_abrir_se_copia_ruta() {
		return "파일을 열 수 없습니다. 경로가 클립보드에 복사되었습니다.";
	}

	@Override
	public String escritorio_no_soportado_se_copia_ruta() {
		return "데스크탑이 지원되지 않습니다. 경로가 클립보드에 복사되었습니다.";
	}

	@Override
	public String limite_de_solicitudes() {
		return "요청 제한을 초과했습니다. 다른 로그 사이트나 다른 로그 API를 사용해 보세요.";
	}

	@Override
	public String texto_de_boton_compartir_enlace() {
		return "링크 공유";
	}

	@Override
	public String infoDeTrazos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "나무 줄기의 상단 부분을 고치는 것이 최우선입니다. "
				+ "형식은 레벨, 라인입니다. " + "모든 로그에는 번호 체계가 있습니다. " + Verificaciones.nl_html
				+ "일반적으로 모든 로그에서 가장 낮은 레벨을 찾아야 합니다. 높은 레벨의 트레이스는 일반적으로 잘못된 긍정입니다. "
				+ "트레이스가 많을 때 분석이 완벽하지 않으므로 콘솔을 직접 보는 능력을 사용하는 것이 중요합니다." + "</b>";
	}

	// --- 영장 캐나리 검색기 (Warrant Canary) ---
	/**
	 * 영장 캐나리 검색기 버튼의 텍스트입니다. 예시: "영장 캐나리 검색기"
	 */
	@Override
	public String buscador_canario_de_orden_label() {
		return "영장 캐나리 검색기";
	}

	/**
	 * 기능이 곧 제공될 것임을 알리는 대화 상자에 표시되는 메시지입니다.
	 */
	@Override
	public String buscador_canario_de_orden_mensaje_proximamente() {
		return "이 기능은 곧 사용 가능하게 될 예정입니다.";
	}

	/**
	 * 영장 캐나리 검색기의 향후 제공에 대해 알리는 대화 상자의 제목입니다.
	 */
	@Override
	public String buscador_canario_de_orden_titulo_proximamente() {
		return "곧 출시 예정";
	}

	@Override
	public String nombre_de_mods_incompatibles_crash_assistant() {
		return "Crash Assistant와 호환되지 않는 모드 (거짓)";
	}

	@Override
	public String nombre_de_modpack_incompatible_crash_assistant() {
		return "CrashAssistant를 사용하는 모드팩과 호환되지 않는 모드";
	}

	@Override
	public String advertenciaCrashAssistantModpackIncompatibleFalso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant는 호환되지 않는다고 표시하는 모드 목록이 있지만, 실제로 호환되지 않는다는 증거는 없으며 오류 메시지는 영어로만 제공됩니다. 이 모드들과 함께 게임을 하고 싶다면, <code>config/crash_assistant/config.toml</code> 파일을 열어 [compatibility] 섹션의 <code>enabled = true</code>를 <code>enabled = false</code>로 변경하면 됩니다.</b>";
	}

	@Override
	public String advertenciaCrashAssistantModsIncompatibles() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Crash Assistant는 모드가 호환되지 않는다고 판단할 수 있지만, 때때로 잘못된 판단을 하며 오류 메시지가 영어로만 나옵니다. 이 모드들을 사용하고 싶다면, <code>config/crash_assistant/problematic_mods_config.json</code> 파일을 편집하여 <code>should_crash_on_startup</code> 값을 <code>true</code>에서 <code>false</code>로 바꾸면 됩니다.</b>";
	}

	@Override
	public String errorDependenciaSimple(String modId, String dependencia, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "오류: 모드 '" + modId + "'은(는) '" + dependencia
				+ "' 모드를 필요로 합니다. 현재 " + actual + "입니다." + "</span>";
	}

	@Override
	public String errorDependenciaNoInstalada(String modId, String dependencia, String requerido) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "오류: 모드 '" + modId + "'은(는) '" + dependencia
				+ "'의 버전 '" + requerido + "' 이상이 필요하지만, 해당 모드가 설치되어 있지 않습니다." + "</span>";
	}

	// MonitorDePID.idioma 클래스에 (이 메서드 추가)
	public String errorSuperbWarfareIncompatible(String modId, String dependencia, String versionActual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "오류: '" + modId + "' 모드는 '" + dependencia
				+ "'의 현재 버전과 호환되지 않습니다. "
				+ "'Iris/Oculus & GeckoLib Compat' 모드를 제거해야 합니다. 이 모드는 Superb Warfare와 호환되지 않으며 최신 버전의 GeckoLib과 함께 작동하지 않습니다. "
				+ "현재 버전: " + versionActual + "</span>";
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
				+ "OptiFine과 Entity Model Features(EMF) 사이에 치명적인 충돌이 감지되었습니다. "
				+ "이 두 모드는 서로 호환되지 않으며 게임 시작을 방해하는 주입 오류를 유발합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEMF() {
		return "OptiFine 및 Entity Model Features 충돌";
	}

	@Override
	public String pasoConflictoOptiFineEMF() {
		return "OptiFine 또는 Entity Model Features를 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String errorConflictoOptiFineFusion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "OptiFine과 Fusion 사이에 치명적인 충돌이 감지되었습니다. "
				+ "이 두 모드는 서로 호환되지 않으며 게임 시작을 방해하는 주입 오류를 유발합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineFusion() {
		return "OptiFine 및 Fusion 충돌";
	}

	@Override
	public String pasoConflictoOptiFineFusion() {
		return "OptiFine 또는 Fusion를 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String errorConflictoFlywheelSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Create에서 요구하는 Flywheel은 Sodium 0.6.0-beta.2 이상이 필요합니다. Rubidium은 0.5.3입니다. "
				+ "대안으로 <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> 사용을 고려하세요."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFlywheelSodium() {
		return "Flywheel과 Sodium 버전 충돌";
	}

	@Override
	public String pasoConflictoFlywheelSodium() {
		return "Sodium를 0.6.0-beta.2 이상으로 업데이트하거나, 호환 가능한 대체품으로 <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a>을 설치하세요.";
	}

	@Override
	public String errorConflictoOptiFineEpicFight() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "OptiFine과 Epic Fight 사이에 치명적인 충돌이 감지되었습니다. "
				+ "이 두 모드는 서로 호환되지 않으며 게임 시작을 방해하는 주입 오류를 유발합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEpicFight() {
		return "OptiFine 및 Epic Fight 충돌";
	}

	@Override
	public String pasoConflictoOptiFineEpicFight() {
		return "OptiFine 또는 Epic Fight를 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String errorConflictoOptiFineRubidium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "OptiFine 과 Rubidium 간에 심각한 충돌이 감지되었습니다. "
				+ "이 모드들은 호환되지 않으며, 주입 실패로 인해 게임 시작을 방해합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineRubidium() {
		return "OptiFine 과 Rubidium 충돌";
	}

	@Override
	public String pasoConflictoOptiFineRubidium() {
		return "OptiFine 또는 Rubidium을 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String errorFreeCamServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "FreeCam이 전용 서버에서 로드를 시도하고 있지만, 이는 클라이언트에서만 호환됩니다. " + "서버에서 FreeCam을 제거하거나, 클라이언트에만 설치되어 있는지 확인하세요."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorFreeCamServidor() {
		return "전용 서버의 FreeCam";
	}

	@Override
	public String pasoErrorFreeCamServidor() {
		return "FreeCam은 클라이언트에만 설치해야 하므로 전용 서버에서 제거하세요.";
	}

	@Override
	public String errorEntityTextureFeaturesServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Entity Texture Features (ETF)가 전용 서버에서 로드를 시도하고 있지만, 이는 클라이언트에서만 호환됩니다. "
				+ "서버에서 ETF를 제거하거나, 클라이언트에만 설치되어 있는지 확인하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorEntityTextureFeaturesServidor() {
		return "전용 서버의 Entity Texture Features";
	}

	@Override
	public String pasoErrorEntityTextureFeaturesServidor() {
		return "Entity Texture Features는 클라이언트에만 설치해야 하므로 전용 서버에서 제거하세요.";
	}

	@Override
	public String errorEULANoAceptado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "서버를 실행하려면 Minecraft의 EULA에 동의해야 합니다. "
				+ "eula.txt 파일을 편집하여 'eula=false'를 'eula=true'로 변경하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorEULANoAceptado() {
		return "Minecraft EULA 미동의";
	}

	@Override
	public String pasoErrorEULANoAceptado() {
		return "서버 폴더의 eula.txt 파일을 편집하여 'eula=false'를 'eula=true'로 변경하세요.";
	}

	@Override
	public String errorOptiFineServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OptiFine이 전용 서버에서 로드를 시도하고 있지만, 이는 클라이언트에서만 호환됩니다. "
				+ "서버에서 OptiFine을 제거하거나, 클라이언트에만 설치되어 있는지 확인하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorOptiFineServidor() {
		return "전용 서버의 OptiFine";
	}

	@Override
	public String pasoErrorOptiFineServidor() {
		return "전용 서버에서 OptiFine을 삭제하십시오. OptiFine은 오직 클라이언트에만 설치되여야 합니다. 이 문제는 또한 Minecraft의 잘못된 버전에 맞는 OptiFine 버전을 설치하였거나, 다른 모드와 OptiFine 사이에 충돌이 발생하였기 때문일 수도 있습니다.";
	}

	@Override
	public String errorIronSpellbooksVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iron's Spellbooks가 1.20.1용으로 잘못 표시되었지만 1.21.1의 메서드를 사용하고 있습니다. "
				+ "모드가 1.20.1에 존재하지 않는 ResourceLocation.fromNamespaceAndPath를 사용하려고 시도하고 있습니다." + "</b>";
	}

	@Override
	public String nombreDeErrorIronSpellbooksVersion() {
		return "Iron's Spellbooks 버전 오류";
	}

	@Override
	public String pasoErrorIronSpellbooksVersion() {
		return "Minecraft 버전과 호환되는 올바른 버전의 Iron's Spellbooks를 사용하고 있는지 확인하세요.";
	}

	@Override
	public String errorConflictoOptiFineEmbeddium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "OptiFine 과 Embeddium 간에 심각한 충돌이 감지되었습니다. "
				+ "이 모드들은 호환되지 않으며, 주입 실패로 인해 게임 시작을 방해합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEmbeddium() {
		return "OptiFine 과 Embeddium 충돌";
	}

	@Override
	public String pasoConflictoOptiFineEmbeddium() {
		return "OptiFine 또는 Embeddium을 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String noPuedeAnalizarJSON() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>이는 일반적으로 세계 생성 모드 간의 충돌로 인해 발생합니다. 특히 Terralinth, AmplifiedNether, Nullscape, Incendium 및 기타 세계 생성 모드에서 흔합니다. 누락된 모드를 설치해야 할 수도 있습니다.</span>";
	}

	@Override
	public String errorControllableServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Controllable이 전용 서버에서 로드를 시도하고 있지만, 이는 클라이언트에서만 호환됩니다. "
				+ "서버에서 Controllable을 제거하거나, 클라이언트에만 설치되어 있는지 확인하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorControllableServidor() {
		return "전용 서버의 Controllable";
	}

	@Override
	public String pasoErrorControllableServidor() {
		return "Controllable은 클라이언트에만 설치해야 하므로 전용 서버에서 제거하세요.";
	}

	@Override
	public String errorSupplementariesCargaServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Supplementaries가 서버 로드를 방해하는 오류를 일으키고 있습니다. "
				+ "해당 모드는 화염 동작 등록 시 문제가 발생하여 datapack 로드 도중 실패합니다." + "</b>";
	}

	@Override
	public String nombreDeErrorSupplementariesCargaServidor() {
		return "Supplementaries가 서버 로드를 방해함";
	}

	@Override
	public String pasoErrorSupplementariesCargaServidor() {
		return "Supplementaries를 최신 버전으로 업데이트하거나, 서버 로드를 허용하기 위해 임시로 비활성화해 보세요.";
	}

	@Override
	public String errorGroovyModloaderModuloFaltante() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Groovy Modloader(GML)가 누락된 Jackson 모듈로 인해 문제를 발견했습니다. "
				+ "Valkyrien Skies와 같은 일부 모드는 필요한 모든 종속성을 포함하지 않아 이 오류를 일으킬 수 있습니다." + "</b>";
	}

	@Override
	public String nombreDeErrorGroovyModloaderModuloFaltante() {
		return "Groovy Modloader의 Jackson 모듈 누락";
	}

	@Override
	public String pasoErrorGroovyModloaderModuloFaltante() {
		return "종속성 충돌을 유발할 수 있는 Groovy Modloader 및 Valkyrien Skies와 같은 관련 모드를 제거하세요.";
	}

	@Override
	public String errorEveryCompatNombreInvalido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Every Compat가 잘못된 나무 블록 이름을 발견했습니다. "
				+ "Every Compat는 일반적으로 많은 문제를 일으킵니다. 사용하지 마세요!" + "</b>";
	}

	@Override
	public String nombreDeErrorEveryCompatNombreInvalido() {
		return "Every Compat의 잘못된 이름";
	}

	@Override
	public String pasoErrorEveryCompatNombreInvalido() {
		return "Every Compat를 사용하는 리소스 팩이나 모드를 확인하세요. 잘못된 블록 이름이 포함되어 있을 수 있습니다.";
	}

	@Override
	public String errorCodigo1073741819() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "오류 코드(-1073741819)가 감지되었습니다. 이는 Razer의 GameCaster, Discord, OBS Studio와 같은 오버레이 또는 NVIDIA 드라이버 문제로 인해 발생할 수 있습니다."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCodigo1073741819() {
		return "오류 코드 -1073741819";
	}

	@Override
	public String pasoErrorCodigo1073741819() {
		return "GameCaster, Discord, OBS Studio와 같은 오버레이를 비활성화하고, NVIDIA 드라이버가 최신 상태인지 확인하세요.";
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
				+ "Medieval Origins가 Apoli Mod와 호환성 문제가 있으며, ItemStack을 EntityLinkedItemStack으로 캐스트할 수 없습니다. "
				+ "이는 6.6.0보다 높은 버전에서 흔합니다. 이전 버전을 사용하거나 Fabric과 Forge 버전 간에 전환하는 것을 고려하세요." + "</b>";
	}

	@Override
	public String nombreDeErrorMedievalOriginsCast() {
		return "Medieval Origins 캐스트 오류";
	}

	@Override
	public String pasoErrorMedievalOriginsCast() {
		return "Medieval Origins 6.6.0 이하 버전을 사용하거나, mod의 Fabric과 Forge 버전 간에 전환해 보세요.";
	}

	@Override
	public String errorReignOfNetherMusicManager() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Reign of Nether가 MusicManager에 존재하지 않는 Registry Object로 인해 오류를 일으키고 있습니다. "
				+ "이 문제는 Reign of Nether의 MusicManager mixin과 관련이 있습니다." + "</b>";
	}

	@Override
	public String nombreDeErrorReignOfNetherMusicManager() {
		return "Reign of Nether의 MusicManager 오류";
	}

	@Override
	public String pasoErrorReignOfNetherMusicManager() {
		return "이 오류를 해결하려면 Reign of Nether를 업데이트하거나 임시로 제거해 보세요.";
	}

	@Override
	public String errorYesSteveModelLinux() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "YesSteveModel은 Linux 또는 Android에서만 YSM 서버를 지원합니다. "
				+ "이 문제는 2025년 11월 23일 이후 Modrinth의 최신 버전에서 수정되었습니다." + "</b>";
	}

	@Override
	public String nombreDeErrorYesSteveModelLinux() {
		return "YesSteveModel이 Linux와 호환되지 않음";
	}

	@Override
	public String pasoErrorYesSteveModelLinux() {
		return "Modrinth에서 YesSteveModel을 최신 버전으로 업데이트하세요. 이 문제는 11월 23일 이후 수정되었습니다.";
	}

	@Override
	public String errorConflictoMovingElevatorsOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Moving Elevators와 OptiFine 간에 심각한 충돌이 감지되었습니다. " + "이 모드들은 호환되지 않으며, 주입 실패로 인해 게임 시작을 방해합니다."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoMovingElevatorsOptiFine() {
		return "Moving Elevators와 OptiFine 충돌";
	}

	@Override
	public String pasoConflictoMovingElevatorsOptiFine() {
		return "Moving Elevators 또는 OptiFine을 제거하세요. 이 둘은 서로 호환되지 않습니다.";
	}

	@Override
	public String errorConflictoFabricAPIOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Fabric API(fabric-resource-loader-v0)와 OptiFine 간에 심각한 충돌이 감지되었습니다. "
				+ "이 모드들은 호환되지 않으며, 주입 실패로 인해 게임 시작을 방해합니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoFabricAPIOptiFine() {
		return "Fabric API와 OptiFine 충돌";
	}

	@Override
	public String pasoConflictoFabricAPIOptiFine() {
		return "OptiFine을 제거하거나 Fabric API를 호환되는 버전으로 업데이트하세요.";
	}

	@Override
	public String errorModLauncherTransformationService(String claseProveedor) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "일부 모드에 인스턴스화할 수 없는 결함 있는 ITransformationService가 있습니다: " + claseProveedor + ". "
				+ "게임 로드를 허용하려면 이 모드를 제거해야 합니다." + "</b>";
	}

	@Override
	public String nombreDeErrorModLauncherTransformationService() {
		return "결함 있는 ITransformationService";
	}

	@Override
	public String pasoErrorModLauncherTransformationService(String claseProveedor) {
		return "결함 있는 ITransformationService를 가진 " + claseProveedor + " 클래스를 포함한 모드를 제거하세요.";
	}

	@Override
	public String errorVersionInvalidaMod(String version) {
		return "<span style='color:#" + config.obtenerColorError() + "'>일부 모드가 잘못된 버전 지정을 가지고 있습니다. "
				+ "버전은 대괄호([])로 둘러싸여야 합니다. " + "측면 패널의 grep/greprf 유틸리티를 사용하여 버전 </span>" + version
				+ "<span style='color:#" + config.obtenerColorError() + "'> 을 검색해 문제의 모드를 식별할 수 있습니다.</span>";
	}

	@Override
	public String nombreDeErrorVersionInvalidaMod() {
		return "모드의 잘못된 버전";
	}

	@Override
	public String pasoErrorVersionInvalidaMod() {
		return "측면 패널의 grep/greprf 유틸리티를 사용하여 문제의 버전을 검색하고 이를 포함하는 모드를 찾으세요.";
	}

	@Override
	public String errorStackSmashingDetected() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "stack smashing 오류가 감지되어 프로세스가 종료되었습니다. "
				+ "이는 Forge/NeoForge/PillowMC의 Early Window 문제나 LWJGL 3.2.2 이상 버전과 관련될 수 있습니다." + "</b>";
	}

	@Override
	public String nombreDeErrorStackSmashingDetected() {
		return "Stack Smashing 감지됨";
	}

	@Override
	public String pasoErrorStackSmashingDetected() {
		return "Early Window 설정을 확인하고, 다른 버전의 LWJGL을 사용하거나 초기 창 관련 모드를 점검해 보세요.";
	}

	@Override
	public String errorVersionClaseGregTechEasyCore() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GregTechEasyCore는 특정 modpack 전용이며, 일반 설치에 사용해서는 안 됩니다. 그렇지 않으면 문제가 발생합니다." + "</b>";
	}

	@Override
	public String nombreDeErrorVersionClaseGregTechEasyCore() {
		return "Java 버전과 호환되지 않는 GregTechEasyCore";
	}

	@Override
	public String pasoErrorVersionClaseGregTechEasyCore() {
		return "GregTechEasyCore를 제거하세요. 이는 특정 modpack 전용이며 일반 설치와 호환되지 않습니다.";
	}

	@Override
	public String errorConflictoMoniLabsConnectorExtras() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "MoniLabs와 Connector Extras 사이에 KubeJS 수정과 관련된 충돌이 감지되었습니다. " + "이 모드들은 KubeJS 수정 측면에서 호환되지 않습니다."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoMoniLabsConnectorExtras() {
		return "MoniLabs와 Connector Extras 충돌";
	}

	@Override
	public String pasoConflictoMoniLabsConnectorExtras() {
		return "KubeJS 수정이 충돌하므로 MoniLabs 또는 Connector Extras 중 하나를 제거해 보세요.";
	}

	@Override
	public String errorCompatibilidadIrisDH() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iris는 Distant Horizons [2.0.4] 또는 DH API 버전 [1.1.0] 이상이 필요합니다. "
				+ "문제를 해결하려면 호환성 안내를 참조하세요: https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e"
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCompatibilidadIrisDH() {
		return "Iris와 Distant Horizons 호환성";
	}

	@Override
	public String pasoErrorCompatibilidadIrisDH() {
		return "https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e 에서 호환성 안내를 확인하고 Iris 및 Distant Horizons를 호환되는 버전으로 업데이트하세요.";
	}

	@Override
	public String errorConflictoChunkyDistantHorizons() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Chunky가 로드되기 전에 Distant Horizons가 Chunky를 사용하려 하여 초기화 충돌이 발생했습니다." + "</b>";
	}

	@Override
	public String nombreDeConflictoChunkyDistantHorizons() {
		return "Chunky 및 Distant Horizons 초기화 충돌";
	}

	@Override
	public String pasoConflictoChunkyDistantHorizons() {
		return "Chunky와 Distant Horizons를 호환되는 버전으로 업데이트하세요. 계속 충돌하면 로드 순서 호환성을 확인하거나 둘 중 하나를 제거하세요.";
	}

	@Override
	public String faltar_de_clases_minecraft() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Minecraft의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>다른 게임 버전용 모드를 사용하고 있습니다. <a href='https://wagyourtail.xyz/Projects/MinecraftMappingViewer' target='_blank'>MinecraftMappingViewer</a>를 사용하여 해당 클래스가 사용 중인 버전에 존재하는지 확인할 수 있습니다.</li>"
				+ "<li>Minecraft 설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등 모드팩 런처에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "<li>손상된 coremod가 있습니다 (coremod가 실패하면 클래스 로드를 막을 수 있음).</li>" + "</ul>"
				+ "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_dangerzone() {
		return "<b style='color:#" + config.obtenerColorError() + "'>DangerZone의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>다른 게임 버전용 모드를 사용하고 있습니다.</li>" + "<li>손상된 coremod가 있습니다.</li>" + "<li>런처 또는 설치가 손상되었습니다.</li>"
				+ "</ul>" + "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_featurecreep() {
		return "<b style='color:#" + config.obtenerColorError() + "'>FeatureCreep의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>다른 버전의 FeatureCreep(예: ESR 대 Nightly 또는 v4 대 v12)용 모드를 사용하고 있습니다.</li>"
				+ "<li>CurseForge나 MinecraftStorage에서 FeatureCreep을 설치할 수 있습니다.</li>" + "</ul>"
				+ "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_modlauncher() {
		return "<b style='color:#" + config.obtenerColorError() + "'>ModLauncher의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>모드가 MinecraftForge, PillowMC 또는 NeoForge의 다른 빌드용입니다 (ModLauncher는 이 로더들과 함께 사용됨).</li>"
				+ "<li>Minecraft 한 버전에 대해 여러 modloader 업데이트가 존재합니다.</li>"
				+ "<li>런처 설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "</ul>" + "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_minecraftforge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Minecraft Forge의 클래스가 누락되었습니다. 가능한 원인:</b>"
				+ "<ul>" + "<li>모드가 MinecraftForge의 다른 빌드용입니다.</li>"
				+ "<li>Minecraft 한 버전에 대해 여러 modloader 업데이트가 존재합니다.</li>"
				+ "<li>설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "</ul>" + "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_neoforged() {
		return "<b style='color:#" + config.obtenerColorError() + "'>NeoForge의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>모드가 NeoForge의 다른 빌드용입니다.</li>" + "<li>Minecraft 한 버전에 대해 여러 modloader 업데이트가 존재합니다.</li>"
				+ "<li>설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "</ul>" + "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_fabricloader() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Fabric Loader의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>모드가 Fabric Loader의 다른 빌드용입니다.</li>" + "<li>Minecraft 한 버전에 대해 여러 modloader 업데이트가 존재합니다.</li>"
				+ "<li>설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "<li>많은 모드가 Fabric API를 필요로 합니다. 필요하다면 Fabric API를 설치하세요.</li>" + "</ul>"
				+ "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String faltar_de_clases_pillowmc() {
		return "<b style='color:#" + config.obtenerColorError() + "'>PillowMC의 클래스가 누락되었습니다. 가능한 원인:</b>" + "<ul>"
				+ "<li>모드가 PillowMC의 다른 빌드용입니다.</li>" + "<li>Minecraft 한 버전에 대해 여러 modloader 업데이트가 존재합니다.</li>"
				+ "<li>설치가 손상되었습니다 (CurseForge 앱, ModrinthApp/Theseus/Astralrinth 등에서 흔함). CurseForge 문제 해결을 위해 <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>튜토리얼 보기</a>.</li>"
				+ "</ul>" + "<p>참고: 이름에 '/'를 사용하는 경우, 사이드바의 <b>grepr/fgrepr</b> 도구로 누락된 클래스를 참조하는 모드를 찾을 수 있습니다.</p>";
	}

	@Override
	public String uraniumLag() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "의도적으로 렉을 유발하는 모드가 설치되어 있습니다. Uranium은 렉 모드입니다. 항상 오류를 일으키는 것은 아니지만 결국 문제를 일으킬 수 있습니다." + "</b>";
	}

	@Override
	public String errorFallingAttackVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falling Attack는 1.19.*와 호환되는 것으로 표시되어 있지만 실제로는 1.20.*용이며, 이로 인해 클래스를 찾을 수 없다는 오류가 발생합니다. "
				+ "해당 모드는 현재 Minecraft 버전에 존재하지 않는 DamageSources를 사용하려고 시도합니다." + "</b>";
	}

	@Override
	public String nombreDeErrorFallingAttackVersion() {
		return "Falling Attack 버전 오류";
	}

	@Override
	public String pasoErrorFallingAttackVersion() {
		return "사용 중인 Minecraft 버전과 호환되는 올바른 Falling Attack 버전을 사용하고 있는지 확인하세요.";
	}

	@Override
	public String necesitasInstalarCfr() {
		String sistema = System.getProperty("os.name").toLowerCase();
		StringBuilder mensaje = new StringBuilder();
		mensaje.append("<html>").append("이 기능을 사용하려면 CFR(Class File Reader)를 설치해야 합니다.<br><br>");

		if (sistema.contains("linux") || sistema.contains("netbsd") || sistema.contains("freebsd")) {
			mensaje.append("Linux, NetBSD 또는 FreeBSD 시스템에서는 패키지 관리자를 통해 CFR를 설치할 수 있습니다.<br>").append(
					"다음에서 패키지를 검색하세요: <a href=\"https://pkgs.org/search/?q=cfr\">https://pkgs.org/search/?q=cfr</a><br><br>");
		}

		mensaje.append("또는 FabricMC가 사용하는 수정된 버전을 다음에서 다운로드할 수 있습니다:<br>")
				.append("<a href=\"https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar\">")
				.append("https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar</a><br><br>")
				.append("다음을 폴더에 저장하세요:<br>").append("<b>")
				.append(new java.io.File(com.asbestosstar.crashdetector.Statics.carpeta_mundial_como_archivo, "cfr/")
						.getAbsolutePath())
				.append("</b><br><br>").append("⚠️ <b>중요:</b> CFR 설치 후 mod를 재시작해야 정상적으로 인식됩니다.").append("</html>");
		return mensaje.toString();
	}

	@Override
	public String cfrNoHayRetrato() {
		return "사용 가능한 초상화 없음";
	}

	@Override
	public String cfrClaseNoEncontrada(String nombreClase) {
		return "클래스를 찾을 수 없습니다: " + nombreClase;
	}

	@Override
	public String tituloCfrSakura() {
		return "CFR 디컴파일러 – Sakura Riddle (비공식)";
	}

	@Override
	public String cfrClaseActual() {
		return "현재 클래스";
	}

	@Override
	public String cfrRetratoDeSakura() {
		return "Sakura Riddle 초상화";
	}

	@Override
	public String cfrErrorCargarRetrato() {
		return "초상화 로드 오류";
	}

	public String noticiaLegalCFR() {
		return "이 그래픽 사용자 인터페이스(GUI) 디컴파일 프로그램은 모드의 소프트웨어 오류 원인을 파악하는 데 도움을 주기 위해 설계되었습니다. "
				+ "그러나 모드 디컴파일은 필요할 수 있으나, 사용자는 생성된 코드로 저작권법을 위반하지 않도록 주의해야 합니다. "
				+ "얻은 코드를 사용하기 전 해당 모드의 라이선스를 반드시 확인하십시오. 많은 모드는 공식적으로 소스 코드를 제공하며, "
				+ "이는 디컴파일된 코드보다 일반적으로 더 깔끔하고 이해하기 쉽습니다. 지적 재산권과 사용 라이선스를 존중하는 것이 모드 개발 커뮤니티의 기본입니다. "
				+ "멕시코 연방 저작권법은 다음 링크에서 확인할 수 있습니다: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFDA.pdf\" target=\"_blank\">Ley Federal de Derechos de Autor (스페인어)</a> "
				+ "영문판은 여기에서: <a href=\"https://www.indautor.gob.mx/documentos/marco-juridico/L_Fed_Derecho_de_Autor_(English).pdf\" target=\"_blank\">Copyright Law (영어)</a>. "
				+ "CurseForge 사용자임을 고려하여 미국 저작권법 링크도 제공합니다: "
				+ "<a href=\"https://www.copyright.gov/title17/title17.pdf\" target=\"_blank\">U.S. Copyright Law</a>. "
				+ "사용자는 자신의 위치에서 적용되는 법률을 숙지하는 것이 중요합니다. "
				+ "이 GUI는 간단한 확인 전용이며, 고급 분석을 위해서는 FabricMC의 Enigma 포크를 사용하십시오: "
				+ "<a href=\"https://github.com/FabricMC/Enigma\" target=\"_blank\">GitHub</a>. 소스 코드가 없을 때 JAR 파일을 직접 편집해 패치하려면 Recaf를 사용할 수 있습니다: "
				+ "<a href=\"https://recaf.coley.software/home.html\" target=\"_blank\">공식 사이트</a>.";
	}

	@Override
	public String botonDescargarCfr() {
		return "CFR 다운로드";
	}

	@Override
	public String botonAbrirCarpetaCfr() {
		return "설치 폴더 열기";
	}

	@Override
	public String colorFondoPrincipal() {
		return "주 배경색";
	}

	@Override
	public String colorTextoBotonReset() {
		return "초기화 단추 글자색";
	}

	@Override
	public String colorTextoCampoBuscar() {
		return "검색란 글자색";
	}

	@Override
	public String colorTextoComboFiltro() {
		return "필터 펼침메뉴 글자색";
	}

	@Override
	public String colorTextoRenderer() {
		return "렌더러 글자색";
	}

	@Override
	public String colorTextoOverlayCarga() {
		return "로딩 오버레이 글자색";
	}

	@Override
	public String colorBorde() {
		return "테두리 색";
	}

	@Override
	public String colorFondoRetrato() {
		return "초상화 모드 배경색";
	}

	@Override
	public String colorEnlaceCompartir() {
		return "공유 링크 색상";
	}

	@Override
	public String colorFondoCampoCompartir() {
		return "공유란 배경색";
	}

	@Override
	public String rosaFondo() {
		return "배경 핑크색";
	}

	@Override
	public String rosaSuave() {
		return "부드러운 핑크";
	}

	@Override
	public String moradoAcento() {
		return "강조 보라색";
	}

	@Override
	public String textoOscuro() {
		return "어두운 글자";
	}

	@Override
	public String bordeSuave() {
		return "부드러운 테두리";
	}

	@Override
	public String fondoCampo() {
		return "필드 배경";
	}

	@Override
	public String fondoVistaPrevia() {
		return "미리보기 배경";
	}

	@Override
	public String sintaxisConstructor() {
		return "구문 강조 색: 생성자";
	}

	@Override
	public String sintaxisMensajeAyudar() {
		return "구문 강조 색: 도움말 메시지";
	}

	@Override
	public String sintaxisEtiquetasHtml() {
		return "구문 강조 색: HTML 태그";
	}

	@Override
	public String colorFondoVentana() {
		return "창 배경색";
	}

	@Override
	public String colorPanel() {
		return "패널 색";
	}

	@Override
	public String colorBotonTexto() {
		return "단추 글자색";
	}

	@Override
	public String colorCampo() {
		return "필드 색";
	}

	@Override
	public String colorBordeDestacado() {
		return "강조 테두리 색";
	}

	@Override
	public String colorSeleccionTexto() {
		return "텍스트 선택 배경색";
	}

	@Override
	public String colorTextoSeleccionado() {
		return "선택된 글자색";
	}

	@Override
	public String colorEstadoExito() {
		return "상태 색: 성공";
	}

	@Override
	public String colorEstadoFallo() {
		return "상태 색: 실패";
	}

	@Override
	public String colorEstadoInstantanea() {
		return "상태 색: 즉시";
	}

	@Override
	public String colorResultadoAnadido() {
		return "추가된 결과 색";
	}

	@Override
	public String colorResultadoEliminado() {
		return "삭제된 결과 색";
	}

	@Override
	public String colorBordeScroll() {
		return "스크롤 테두리 색";
	}

	@Override
	public String colorFondoPanel() {
		return "패널 배경색";
	}

	@Override
	public String colorBeigeListas() {
		return "목록 베이지색";
	}

	@Override
	public String colorTextoListas() {
		return "목록 글자색";
	}

	@Override
	public String colorBordeListas() {
		return "목록 테두리 색";
	}

	@Override
	public String colorBotonFondo() {
		return "단추 배경색";
	}

	@Override
	public String colorBordeBoton() {
		return "단추 테두리 색";
	}

	@Override
	public String colorDoradoTexto() {
		return "황금빛 글자색";
	}

	@Override
	public String colorPila() {
		return "스택 트레이스 색";
	}

	@Override
	public String colorTextoPanel() {
		return "패널 글자색";
	}

	@Override
	public String colorTextoNegro() {
		return "검정 글자색";
	}

	@Override
	public String colorTextoPrincipal() {
		return "주요 글자색";
	}

	@Override
	public String colorFondoResultados() {
		return "결과 배경색";
	}

	@Override
	public String colorEstado() {
		return "상태 색";
	}

	@Override
	public String colorTextoDescripcion() {
		return "설명 글자색";
	}

	@Override
	public String colorTextoEstado() {
		return "상태 글자색";
	}

	@Override
	public String colorTextoExtra() {
		return "추가 글자색";
	}

	@Override
	public String colorSeparador() {
		return "분리선 색";
	}

	@Override
	public String problema_safe_fetch32_jdk17() {
		return "기본 오류 <code>StubRoutines::SafeFetch32</code>가 감지되었습니다. "
				+ "이 문제는 macOS에서 JDK 17.0.9를 사용할 때 발생하며, JDK 17.0.10 이상에서 수정되었습니다. https://github.com/async-profiler/async-profiler/issues/747 https://www.minecraftforum.net/forums/support/java-edition-support/3192465-issues-with-jre-17-0-9-in-macos-sonoma-14-2-1";
	}

	@Override
	public String nombre_problema_safe_fetch32_jdk17() {
		return "JDK 17.0.9(macOS)의 SafeFetch32 기본 오류";
	}

	@Override
	public String solucion_actualizar_jdk_macos() {
		return "JDK를 17.0.10 이상(예: 17.0.15)으로 업데이트하세요.";
	}

	@Override
	public String solucion_usar_lanzador_con_jdk_actualizado() {
		return "MultiMC, Prism Launcher 또는 TLauncher와 같은 런처를 사용하는 경우, 최신 JDK를 사용하도록 설정하세요. "
				+ "일부 런처는 이미 JDK 17.0.15를 내장하고 있습니다.";
	}

	@Override
	public String solucion_desactivar_spark_mod() {
		return "Spark 모드도 이 오류에 영향을 줄 수 있습니다. 임시로 비활성화해 보세요. https://www.reddit.com/r/fabricmc/comments/17snlol/game_crashing_when_creating_world/";
	}

	@Override
	public String problema_mcef_inicializacion_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "MCEF(Chromium Embedded Framework) 모드가 무소리 정지 현상을 일으키고 있습니다.</b>" + "<ul>"
				+ "<li>MCEF가 로그 끝부분에서 초기화되고 있으며, 이는 일반적으로 로딩 중 게임이 멈췄음을 의미합니다.</li>"
				+ "<li>이 모드는 Linux, macOS 시스템이나 특정 Java 버전에서 충돌을 유발하기로 유명합니다.</li>"
				+ "<li>명확한 오류가 항상 나타나는 것은 아니지만, 게임이 메인 메뉴에 도달하지 못합니다.</li>" + "</ul>"
				+ "<p>게임 내 브라우저 기능(웹 지도나 내장 페이지 등)이 필요 없다면 이 모드를 제거하세요.</p>";
	}

	@Override
	public String nombre_problema_mcef_inicializacion() {
		return "MCEF(내장 브라우저 모드) 초기화 문제";
	}

	@Override
	public String solucion_eliminar_mod_mcef() {
		return "'mods' 폴더에서 MCEF 모드 파일(파일명에 'mcef' 포함)을 삭제하세요.";
	}

	@Override
	public String solucion_verificar_compatibilidad_mcef() {
		return "반드시 필요하다면, 운영체제와 Minecraft 버전과 호환되는 MCEF 버전을 사용하세요.";
	}

	@Override
	public String conflicto_iris_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "<b>OptiFine</b>와 <b>Iris/Oculus</b> 사이에 충돌이 감지되었습니다.</b>" + "<ul>"
				+ "<li>OptiFine는 Minecraft 렌더링을 Iris나 Oculus와 호환되지 않는 방식으로 수정합니다.</li>"
				+ "<li><code>MixinLevelRenderer failed injection check</code> 오류는 <code>mixins.iris.json</code> 또는 <code>mixins.oculus.json</code>에서 발생합니다.</li>"
				+ "</ul>" + "<p>이 모드들은 함께 사용할 수 없습니다. Iris나 Oculus로 쉐이더를 사용하려면 OptiFine을 제거하세요.</p>";
	}

	@Override
	public String nombre_conflicto_iris_optifine() {
		return "OptiFine과 Iris/Oculus 충돌";
	}

	@Override
	public String solucion_eliminar_optifine() {
		return "'mods' 폴더에서 OptiFine 파일을 삭제하세요.";
	}

	@Override
	public String solucion_usar_iris_sin_optifine() {
		return "현대식 쉐이더를 위해 OptiFine 없이 Iris 또는 Oculus를 사용하세요.";
	}

	@Override
	public String conflicto_modernfix_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "<b>ModernFix</b>와 <b>OptiFine</b> 사이에 충돌이 감지되었습니다.</b>" + "<ul>"
				+ "<li>ModernFix는 Forge 기능을 망가뜨리고 시작 속도를 느리게 하므로 OptiFine과 호환되지 않습니다.</li>"
				+ "<li>ModernFix 자체가 경고합니다: <i>\"Use of ModernFix with OptiFine is not supported\"</i>.</li>" + "</ul>"
				+ "<p>게임이 제대로 작동하려면 두 모드 중 하나를 제거해야 합니다.</p>";
	}

	@Override
	public String nombre_conflicto_modernfix_optifine() {
		return "ModernFix와 OptiFine 충돌";
	}

	@Override
	public String solucion_eliminar_optifine_o_modernfix() {
		return "'mods' 폴더에서 OptiFine 또는 ModernFix를 삭제하세요. 함께 사용할 수 없습니다.";
	}

	@Override
	public String solucion_usar_alternativa_modernfix() {
		return "최적화가 필요하다면 OptiFine만 사용하거나, ModernFix 대신 FerriteCore나 EntityCulling 같은 가벼운 모드를 사용해 보세요.";
	}

	@Override
	public String error_clave_registro_mayusculas_html(String clave) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "错误：注册键包含非法字符。</b>" + "<ul>"
				+ "<li><b>检测到的键：</b> <code>" + escapeHtml(clave) + "</code></li>"
				+ "<li>在 Minecraft 中，所有注册键（标签、配方、成就等）必须使用<b>小写字母</b>，且仅可包含字母、数字、下划线、连字符和斜杠。</li>"
				+ "<li>此错误通常由编写不当的模组或有缺陷的 datapack 引起。</li>" + "</ul>"
				+ "<p><b>重要提示：</b>使用侧边栏中的 <b>grepr</b> 或 <b>fgrepr</b> 工具，并启用 <b>“在 JAR 文件中搜索”</b> 选项，以找出包含此无效键的模组。</p>";
	}

	@Override
	public String nombre_error_clave_registro_mayusculas() {
		return "注册键包含大写字母或非法字符";
	}

	@Override
	public String solucion_buscar_clave_en_archivos() {
		return "使用 'grepr' 或 'fgrepr' 并开启“在 JAR 文件中搜索”以定位问题模组。";
	}

	@Override
	public String solucion_eliminar_mod_reciente() {
		return "如果无法确定具体模组，请移除最近安装的模组，尤其是那些添加方块、物品或工具的模组。";
	}

	@Override
	public String error_entrypoint_fabric_html(String modNombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "<b>" + escapeHtml(modNombre)
				+ "</b> 모드를 로드하는 중 오류가 발생했습니다.</b>" + "<ul>" + "<li>해당 모드가 구성 요소(예: 설정 메뉴)를 초기화하는 데 실패했습니다.</li>"
				+ "<li>이는 일반적으로 Minecraft, Fabric 또는 다른 모드와의 버전 불일치로 인해 발생합니다.</li>" + "</ul>" + "<p>오류가 지속되면 <b>"
				+ escapeHtml(modNombre) + "</b> 모드를 삭제하거나 업데이트하세요.</p>";
	}

	@Override
	public String nombre_error_entrypoint_fabric() {
		return "모드 초기화 오류(Fabric Entrypoint)";
	}

	@Override
	public String solucion_eliminar_mod(String modNombre) {
		return "'mods' 폴더에서 '" + modNombre + "' 모드를 삭제하세요.";
	}

	@Override
	public String solucion_actualizar_mod(String modNombre) {
		return "'" + modNombre + "' 모드를 현재 설치와 호환되는 버전으로 업데이트하세요.";
	}

	@Override
	public String error_en_garde_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "<b>En Garde!</b> 모드와 관련된 오류가 감지되었습니다.</b>"
				+ "<ul>" + "<li>이 모드는 근접 전투 메커니즘(패리, 블로킹 등)을 추가합니다.</li>"
				+ "<li>이 오류는 일반적으로 다른 전투 모드(Epic Fight, DualRiders 등)와의 호환성 문제나 Minecraft에 맞지 않는 버전 사용으로 발생합니다.</li>"
				+ "</ul>" + "<p>고급 전투를 사용하지 않는다면 충돌을 방지하기 위해 En Garde!를 제거하는 것을 고려해 보세요.</p>";
	}

	@Override
	public String nombre_error_en_garde() {
		return "En Garde! 모드 오류";
	}

	@Override
	public String solucion_actualizar_en_garde() {
		return "En Garde!의 버전이 사용 중인 Minecraft 및 로더(Fabric/Forge)와 호환되는지 확인하세요.";
	}

	@Override
	public String solucion_eliminar_conflicto_mod_combate() {
		return "다른 전투 모드(Epic Fight, Caelus 등)를 사용 중이라면 비활성화하거나 En Garde!를 제거하여 충돌을 방지하세요.";
	}

	@Override
	public String error_idletweaks_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "<b>IdleTweaks</b> 모드로 인한 오류가 감지되었습니다.</b>"
				+ "<ul>"
				+ "<li>IdleTweaks가 이미 존재하지 않는 네트워크 채널을 해제하려 시도했습니다 (<code>Tried to release unknown channel</code>).</li>"
				+ "<li>이 오류는 일반적으로 모드의 이전 버전이나 잘못 구성된 서버에서 발생합니다.</li>" + "</ul>"
				+ "<p>IdleTweaks는 편의성 모드이지만 불안정을 유발할 수 있습니다. 업데이트하거나 제거하는 것을 고려하세요.</p>";
	}

	@Override
	public String nombre_error_idletweaks() {
		return "IdleTweaks 오류 (알 수 없는 네트워크 채널)";
	}

	@Override
	public String solucion_actualizar_idletweaks() {
		return "IdleTweaks를 사용 중인 Minecraft와 호환되는 최신 버전으로 업데이트하세요.";
	}

	@Override
	public String solucion_eliminar_idletweaks() {
		return "필요하지 않다면 'mods' 폴더에서 IdleTweaks를 삭제하세요.";
	}

	@Override
	public String mensagjePirataMC() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Minecraft에 로그인 시도 중 인증 오류(HTTP 401)가 감지되었습니다.</b>"
				+ "<p>이 오류는 <b>크래시의 직접적 원인이 드물지만</b>, 인증되지 않은 계정(불법 복제판)을 사용 중임을 나타냅니다.</p>"
				+ "<p>공식 지원 채널(기업 프로젝트, VTuber, 모드팩 제작자 등)은 복제판을 사용할 경우 <b>도움을 줄 수 없습니다</b>. "
				+ "이는 채팅 규정, 계약, Mojang/Microsoft와의 협약, 또는 명성 정책상의 제한 때문입니다.</p>"
				+ "<p>이 확인은 검출기의 <b>기업 설정에서 비활성화할 수 있습니다</b>. "
				+ "경고: 불법 복제 감지는 <b>완벽하지 않으며</b>, 개발 환경, 불안정한 인터넷, 수정된 런처 사용 시 잘못 작동할 수 있습니다.</p>";
	}

	@Override
	public String infoDeDerechosMiranda() {
		return "<b>그래도 지원에 참여하려 한다면, 다음 권리 안내를 숙지하시기 바랍니다:</b>";
	}

	@Override
	public String nombrePirataMC() {
		return "불법 복제된 Minecraft";
	}

	@Override
	public String desactivarVerificacionPirata() {
		return "불법 복제 확인 비활성화";
	}

	@Override
	public String comprarMC() {
		return "Minecraft 구매";
	}

	// --- LanzerNoAnimado ---
	@Override
	public String lanzer_no_animado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "당신은 추천 목록에 없는 런처 <code>" + id
				+ "</code>를 사용하고 있습니다.</b>";
	}

	@Override
	public String lanzer_no_animado_problemas_comunes() {
		return "<p>작동할 수도 있지만, 비추천 런처는 흔히 다음을 일으킵니다:</p>" + "<ul>" + "<li>모드 또는 앱의 손상된 설치.</li>"
				+ "<li>게임이 시작되지 않거나 명확한 오류 없이 멈춤.</li>" + "<li>비정상적인 폴더 구조(진단을 어렵게 함).</li>"
				+ "<li>Java, 메모리 또는 모드에 대한 예측 불가한 동작.</li>" + "</ul>";
	}

	@Override
	public String lanzer_no_animado_usar_animados() {
		return "더 나은 경험을 위해 다음 추천 런처 중 하나를 사용하세요:";
	}

	@Override
	public String nombre_lanzer_no_animado() {
		return "비추천 런처";
	}

	@Override
	public String lanzer_no_animado_cambiar_a_animado() {
		return "추천 목록의 런처로 변경하세요.";
	}

	// --- LanzerDesAnimado ---
	@Override
	public String lanzer_desanimado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "당신은 <b>사용을 권장하지 않는 런처</b>를 사용 중입니다: <code>" + id + "</code>.</b>";
	}

	@Override
	public String lanzer_desanimado_problemas_comunes() {
		return "<p>권장하지 않는 런처는 다음을 야기할 수 있습니다:</p>" + "<ul>" + "<li>앱 또는 모드의 손상된 설치.</li>"
				+ "<li>게임이 시작되지 않거나 조용히 실패.</li>" + "<li>비정상적인 파일 구조(디버그 곤란).</li>"
				+ "<li>모드, Java, 메모리를 어떻게 관리하는지 불확실.</li>" + "</ul>";
	}

	@Override
	public String lanzer_desanimado_usar_animados() {
		return "다음 런처 중 하나를 사용하는 것을 강력히 권장합니다:";
	}

	@Override
	public String nombre_lanzer_desanimado() {
		return "권장하지 않는 런처";
	}

	@Override
	public String lanzer_desanimado_cambiar_lanzer() {
		return "지원을 받으려면 추천 런처로 변경하세요.";
	}

	// --- FaltaModAnimado ---
	@Override
	public String falta_mod_animado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "이 환경에 권장되는 모드가 누락되었습니다.</b>";
	}

	@Override
	public String nombre_falta_mod_animado() {
		return "권장 모드 누락";
	}

	@Override
	public String falta_mod_animado_instalar() {
		return "최적의 경험을 위해 권장 모드를 설치하세요.";
	}

	// --- TienesModDesAnimado ---
	@Override
	public String tienes_mod_desanimado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "설치본에서 권장하지 않는 모드가 감지되었습니다.</b>";
	}

	@Override
	public String nombre_tienes_mod_desanimado() {
		return "권장하지 않는 모드 감지됨";
	}

	@Override
	public String tienes_mod_desanimado_eliminar() {
		return "문제를 방지하려면 권장하지 않는 모드를 제거하세요.";
	}

	@Override
	public String antimanipulacion_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "핵심 파일에 무단 조작이 감지되었습니다. 파일을 직접 수정했거나 신뢰할 수 없는 런처를 사용 중일 수 있습니다.</b>";
	}

	@Override
	public String nombre_antimanipulacion() {
		return "조작 감지됨";
	}

	@Override
	public String antimanipulacion_reinstalar() {
		return "무결성을 복원하려면 원본 파일을 다시 설치하세요.";
	}

	@Override
	public String configuracionCorporativa() {
		return "기업 설정";
	}

	@Override
	public String idiomaRespaldo() {
		return "백업 언어";
	}

	@Override
	public String buscardorHabilitado() {
		return "검색기 활성화";
	}

	@Override
	public String nombreHerramienta() {
		return "도구 이름";
	}

	@Override
	public String condenarPirateria() {
		return "해적판 비난";
	}

	@Override
	public String lanzadoresRecomendados() {
		return "추천 런처";
	}

	@Override
	public String lanzadoresDesaconsejados() {
		return "비추천 런처";
	}

	@Override
	public String modsRecomendados() {
		return "추천 모드";
	}

	@Override
	public String modsDesaconsejados() {
		return "비추천 모드";
	}

	@Override
	public String antiTamper() {
		return "무결성 보호";
	}

	@Override
	public String proximamente() {
		return "출시 예정";
	}

	@Override
	public String informacion() {
		return "정보";
	}

	@Override
	public String errorCargandoImagen() {
		return "이미지 불러오기 오류";
	}

	@Override
	public String configuracionBasica() {
		return "기본 설정";
	}

	@Override
	public String funcionalidades() {
		return "기능";
	}

	@Override
	public String derechosMiranda() {
		return "미란다 권리 (매우 권장됨)";
	}

	@Override
	public String gestionVerificaciones() {
		return "검증 관리";
	}

	@Override
	public String idVerificacion() {
		return "ID";
	}

	@Override
	public String nombreVerificacion() {
		return "이름";
	}

	@Override
	public String codigoVerificacion() {
		return "코드";
	}

	@Override
	public String documentacionVerificacion() {
		return "문서";
	}

	@Override
	public String verificacionesHabilitadas() {
		return "활성화된 검증:";
	}

	@Override
	public String verificacionesDeshabilitadas() {
		return "비활성화된 검증:";
	}

	@Override
	public String deshabilitarNoCorporativas() {
		return "모든 비기업용 검증 비활성화";
	}

	@Override
	public String verCodigo() {
		return "코드 보기";
	}

	@Override
	public String verDocumentacion() {
		return "문서 보기";
	}

	@Override
	public String seleccionaVerificacionDeshabilitar() {
		return "비활성화할 검증을 선택하세요.";
	}

	@Override
	public String seleccionaVerificacionHabilitar() {
		return "활성화할 검증을 선택하세요.";
	}

	@Override
	public String verificacionesNoCorporativasDeshabilitadas() {
		return "기업용으로 권장되지 않는 검증 %d개가 비활성화되었습니다.";
	}

	@Override
	public String noVerificacionesNoCorporativas() {
		return "비활성화할 비기업용 검증이 없습니다.";
	}

	@Override
	public String operacionCompletada() {
		return "작업 완료";
	}

	@Override
	public String mensajeAmaneKanata() {
		return "우리는 Amane Kanata를 그리워합니다";
	}

	@Override
	public String colorVerificacionCorporativa() {
		return "기업 검증 색상";
	}

	@Override
	public String nombreLanzador() {
		return "런처 이름";
	}

	@Override
	public String motivo() {
		return "사유";
	}

	@Override
	public String lanzadoresNoRecomendados() {
		return "비추천 런처";
	}

	@Override
	public String moverADesaconsejados() {
		return "비추천으로 설정";
	}

	@Override
	public String moverARecomendados() {
		return "추천으로 설정";
	}

	@Override
	public String guardarCambios() {
		return "변경 사항 저장";
	}

	@Override
	public String cancelar() {
		return "취소";
	}

	@Override
	public String seleccionaLanzadorMover() {
		return "이동할 런처를 선택하세요.";
	}

	@Override
	public String cambiosGuardadosExitosamente() {
		return "변경 사항이 성공적으로 저장되었습니다!";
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
		return "사유";
	}

	@Override
	public String agregarLanzador() {
		return "런처 추가";
	}

	@Override
	public String quitarLanzador() {
		return "런처 제거";
	}

	@Override
	public String editarRazones() {
		return "사유 편집";
	}

	@Override
	public String seleccionaLanzadorQuitar() {
		return "제거할 런처를 선택하세요.";
	}

	@Override
	public String seleccionaLanzadorEditar() {
		return "편집할 런처를 선택하세요.";
	}

	@Override
	public String editarRazonesPara(String idLanzador) {
		return idLanzador + "의 사유 편집";
	}

	@Override
	public String agregarNuevoIdioma() {
		return "새 언어 추가";
	}

	@Override
	public String aceptar() {
		return "확인";
	}

	@Override
	public String seleccionaCodigoIdioma() {
		return "언어 선택";
	}

	@Override
	public String lanzadoresRecomendadosAviso() {
		return "이 런처들은 " + Statics.nombre_cd.obtener() + "가 좋은 선택으로 제안하는 것들입니다.";
	}

	@Override
	public String colorResultadoCorrecto() {
		return "정상 결과";
	}

	public String modsNoRecomendados() {
		return "비추천 모드";
	}

	public String agregarMod() {
		return "모드 추가";
	}

	public String quitarMod() {
		return "모드 제거";
	}

	public String modId() {
		return "모드 ID / JBoss Modules 이름";
	}

	public String rutaMod() {
		return "모드 경로 / 파일";
	}

	public String errorDebeIndicarMod() {
		return "최소한 modid 또는 모드 경로를 지정해야 합니다.";
	}

	public String modsNoRecomendadosAviso() {
		return "여기에 비추천 모드를 등록하여 설치된 경우 " + Statics.nombre_cd.obtener() + "가 감지하도록 할 수 있습니다.";
	}

	@Override
	public String anularNormal() {
		return "일반 모드 해제";
	}

	@Override
	public String anularNormalDescripcion() {
		return "크래시가 발생하지 않더라도 " + Statics.nombre_cd.obtener() + "가 경고해야 합니다.";
	}

	@Override
	public String modsRecomendadosAviso() {
		return Statics.nombre_cd.obtener() + "가 추천하는 모드를 등록하세요. 누락된 경우 " + Statics.nombre_cd.obtener()
				+ "가 경고할 수 있습니다.";
	}

	@Override
	public String descripcionDerechosPirateria() {
		return "" + "반도용 경고를 활성화하기로 결정한 경우, 예방 조치로서 지원을 요청하는 사람의 권리를 여기에 정의하는 것이 좋습니다.\n\n"

				+ "흔한 오해와 달리, 많은 인기 커뮤니티 및 지원 채널은 도움을 제공하기 위해 반도용 경고를 요구하지 않습니다. 그러나 "
				+ "사용자가 어쨌든 지원 채널에 접근할 경우 이러한 권리를 문서화하는 것이 유용할 수 있습니다.\n\n"

				+ "멕시코의 「구금자 기본권 안내서」와 같은 공식 문서를 참고할 수 있습니다:\n"
				+ "https://www.gob.mx/cms/uploads/attachment/file/342687/Cartilla_Derechos_b_sicos_del_detenido.pdf\n\n"

				+ "또한 미국, 러시아 연방, 중화인민공화국, 이란 이슬람 공화국, 조선민주주의인민공화국 등 다른 국가에서 사용되는 유사한 법적 원칙도 참고할 수 있습니다.\n\n"

				+ "포함할 수 있는 권리의 예:\n" + "• 지원에 불필요한 정보(예: 사용 중인 런처, 사용자 이름, UUID)를 제공하지 않을 권리.\n"
				+ "• 자기 자신을 고발하지 않을 권리.\n" + "• 문제 해결에 불필요한 질문에 답하지 않을 권리.\n" + "• 채팅 내에서 안내를 받을 권리.\n" + "• "
				+ Statics.nombre_cd.obtener() + "에 내장된 로그 익명화 기능을 사용할 권리.\n\n"

				+ "이 텍스트는 HTML 콘텐츠를 지원합니다.";
	}

	@Override
	public String editar() {
		return "편집";
	}

	@Override
	public String advertenciaHashLento() {
		return "경고: 큰 파일을 많이 추가하면 검증에 수 분이 걸릴 수 있습니다. " + Statics.nombre_cd.obtener()
				+ "는 계속하기 전에 각 파일의 해시를 계산해야 합니다. 반드시 필요한 파일만 보호하는 것이 좋습니다.";
	}

	@Override
	public String agregarArchivo() {
		return "파일 추가";
	}

	@Override
	public String agregarCarpeta() {
		return "폴더 추가";
	}

	@Override
	public String quitar() {
		return "제거";
	}

	@Override
	public String rutaArchivo() {
		return "파일 경로";
	}

	@Override
	public String errorRutaFueraDirectorio() {
		return "선택한 경로가 현재 게임 디렉터리 외부에 있습니다. 현재 디렉터리 또는 그 하위 디렉터리 내의 파일과 폴더만 허용됩니다.";
	}

	@Override
	public String mensajeDeSylentBell() {
		return "<html><div style='width:150px; text-align:center;'>" + "Sylent Bell의 의견과 언급은 반드시 우리와 일치하지 않습니다; "
				+ "여기에 넣는 것이 재미있을 것 같아서입니다. " + Statics.nombre_cd.obtener() + "는 세속적입니다." + "</div></html>";
	}

	@Override
	public String gmlIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GML(Groovy ModLoader) 모드는 이러한 변경이 필요하며, 이 문제가 발생하는 가장 흔한 원인입니다.</b>";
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
				+ "<i> Flywheel</i> 사용이 감지되었습니다.</b>"
				+ "<p><b> Flywheel은 더 이상 사용되지 않음(deprecated)</b>이며 최신 버전에서는 사용해서는 안 됩니다.</p>"
				+ "<p>현재 <b>Create</b> 버전은 <b>Flywheel을 이미 포함</b>하고 있으므로 별도로 설치하면 " + "호환성 충돌과 로딩 오류가 발생합니다.</p>"
				+ "<p> Flywheel에 명시적으로 의존하는 일부 모드는 " + "<b>작동하지 않거나</b> <b>불안정하게 작동</b>할 수 있습니다. "
				+ "특정 고급 상황에서는 <b><code>mods.toml</code> 파일을 수동으로 편집</b>하여 버전 범위를 조정하면 "
				+ "작동할 수도 있지만, 이는 <b>권장되지 않습니다</b>.</p>"
				+ (mods.isEmpty() ? ""
						: "<p><b>Flywheel을 참조하는 감지된 모드:</b></p>" + "<ul>" + listaMods.toString() + "</ul>")
				+ "<p>권장되는 해결책은 <b>Flywheel을 제거</b>하고 Create에 내장된 버전만 사용하는 것입니다.</p>";

		return mensaje;
	}

	@Override
	public String nombreIndependenteFlywheel() {
		return "독립형 Flywheel";
	}

	@Override
	public String mensajeFloralEnchantments() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "<i>Floral Enchantments</i> 모드와 관련된 오류가 감지되었습니다.</b>" + "<p>크래시는 게임 데이터를 처리하는 도중 모드 내부 오류로 인해 발생하며, "
				+ "실행 중 <b>NullPointerException</b>을 유발합니다.</p>" + "<p>이 문제는 일반적으로 모드를 업데이트하거나 제거하여 해결됩니다.</p>";
	}

	@Override
	public String nombreFloralEnchantments() {
		return "Floral Enchantments 오류";
	}

	@Override
	public String mixinExtrasDuplicados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "NeoForge 버전의 MixinExtras와 일반 버전을 모두 설치했습니다. MinecraftForge를 사용 중이라면, 해결을 위해 <a href='https://www.curseforge.com/minecraft/mc-mods/mixin-extras-neoforge-on-forge-fix' style='color: inherit;'>이 링크</a>에서 모드를 설치할 수 있습니다.</b>";
	}

	@Override
	public String mensajeIrisSombrasTerreno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Iris에서 쉐이더(shaders)를 사용할 때 지형 그림자 오류가 감지되었습니다.</b>" + "<p>이 문제는 지형 렌더링 중 발생합니다.</p>"
				+ "<p><b>쉐이더 없이 게임을 실행해 보거나</b> 그래픽 품질을 낮추는 것이 좋습니다, " + "특히 <b>Ultra</b> 설정에서요.</p>";
	}

	@Override
	public String nombreIrisSombrasTerreno() {
		return "지형 그림자 (Iris)";
	}

	@Override
	public String mensajeTickLargoServidor() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "서버 틱이 지나치게 길게 감지되었습니다.</b>"
				+ "<p>이는 게임이 한 번의 틱 동안 너무 오래 멈춰 있었다는 것을 의미합니다.</p>"
				+ "<p>원인을 파악하기 위해 로그에 생성된 <b>thread dump를 확인</b>하는 것이 좋습니다.</p>"
				+ "<p><b>Stack Trace 분석</b>은 멈춤의 근원을 찾는 데 도움이 될 수 있습니다.</p>"
				+ "<p>또한 <b>로그에서 보기</b> 버튼은 문제의 원인일 수 있는 모드를 빨간색으로 강조 표시하며, "
				+ "<code>$modid$</code>로 둘러싸인 항목도 함께 표시합니다(이는 일반적으로 문제의 출처를 나타냅니다). 실시간 스캔의 경우 VisualVM의 CPU 샘플러 사용을 권장합니다. 모든 모드가 정상적으로 작동하더라도 너무 많이 설치했을 수 있으므로, 서버나 컴퓨터 성능이 사용 중인 모드를 감당할 만큼 충분한지 확인하세요.</p>";
	}

	@Override
	public String nombreTickLargoServidor() {
		return "서버 틱 지연";
	}

	@Override
	public String tituloLFPDPPP() {
		return "개인 소유 개인정보 보호에 관한 연방법";
	}

	@Override
	public String aceptarPermanentemente() {
		return "영구적으로 수락";
	}

	public String mensajeAdvertenciaIdiomaCoreano() {
		return "조선어 번역에는 남조선식 속어가 포함되어 있으며, 법을 준수하기 위해 이를 피해야 합니다. "
				+ "외국어, 특히 남쪽에서 유입된 언어의 사용은 「평양 문화어 보호법」에 따라 엄격히 금지됩니다.";
	}

	public String enlaceDocumentacionIdiomaCoreano() {
		return "자세한 내용은 법령 공식 문서를 참조하십시오: "
				+ "<a href='https://www.dailynk.com/english/wp-content/uploads/sites/2/2023/03/Pyongyang-Cultural-Language-Protection-Act_English-and-Korean-Versions_Daily-NK.pdf'>평양 문화어 보호법</a>";
	}

	public String leerLeyCompleta() {
		return "법 전문 보기";
	}

	public String errorAbriendoEnlace() {
		return "링크 열기 오류";
	}

	public String actaProteccionIdiomaCultural() {
		return "평양 문화어 보호법";
	}

	@Override
	public String canarioTitulo() {
		return "사법 명령 카나리아";
	}

	@Override
	public String canario1984Titulo() {
		return "1984 — 감시 모니터";
	}

	@Override
	public String revisar() {
		return "확인";
	}

	@Override
	public String cerrar() {
		return "닫기";
	}

	@Override
	public String canarioTodoSeguro() {
		return "모든 서비스가 안전 상태를 보고했습니다.";
	}

	@Override
	public String canarioComprometido(int c) {
		return "경고: " + c + "개의 서비스가 비안전 상태를 보고했습니다.";
	}

	@Override
	public String colorAlerta() {
		return "경고 색상";
	}

	public String opcionesMunidiales() {
		return "무니디알 옵션";
	}

	public String consentimientoLFPDPPP() {
		return "LFPDPPP 동의";
	}

	public String habilitarTokenAccesoEnEntregar() {
		return "ReLauncher용 Handoff에서 액세스 토큰 전송을 활성화 (비추천).";
	}

	public String consolaDesarrollo() {
		return "개발 콘솔";
	}

	public String mundial() {
		return "세계적";
	}

	public String ningun() {
		return "없음";
	}

	// Consola del desarrollador
	public String consolaDesarrollador() {
		return "개발자 콘솔";
	}

	public String bajar() {
		return "다운로드";
	}

	public String logsSoporte() {
		return "지원 로그";
	}

	public String detenerProceso() {
		return "프로세스 중지";
	}

	// Menú contextual
	public String copiarSeleccion() {
		return "선택 항목 복사";
	}

	public String seleccionarTodo() {
		return "전체 선택";
	}

	public String copiarTodo() {
		return "전체 복사";
	}

	public String guardarTodoComoArchivo() {
		return "전체를 파일로 저장";
	}

	public String obtenerEnlaceSoporte() {
		return "지원 링크 얻기";
	}

	public String borrarTodo() {
		return "전체 삭제";
	}

	// Colores configurables
	public String colorFondoConsola() {
		return "콘솔 배경색";
	}

	public String colorTextoConsola() {
		return "콘솔 텍스트 색상";
	}

	// Consentimiento / logs
	public String consentimientoConfirmadoPendienteImplementacion() {
		return "동의가 확인되었습니다.\n로그 공유 기능은 여기에 구현될 예정입니다.";
	}

	@Override
	public String usarSakuraOriginal() {
		return "원본 Sakura Riddle 이미지 사용";
	}

	@Override
	public String canario1984Descripcion() {
		return "" + "「영장 카나리아(warrant canary)」는 투명성 메커니즘입니다.\n\n" + "이 메시지가 존재하고 서비스들이 안전하게 표시되는 한, "
				+ "해당 프로젝트는 비밀 사법 명령, " + "검열 요청, 합법적 감시 요구를 받지 않았음을 의미합니다.\n\n" + "어떤 카나리아가 사라지거나 비안전 상태로 표시되면, "
				+ "이는 법적 상황에 변화가 있음을 나타냅니다.\n\n" + "이 패널은 시스템에 등록된 모든 카나리아를 점검하여 " + "현재 상태를 표시합니다.\n\n"
				+ "「확인」을 눌러 상태를 갱신하세요.";
	}

	@Override
	public String confirmacionReEstablarTodos() {
		return "모든 옵션을 기본값으로 재설정하시겠습니까?";
	}

	@Override
	public String gui() {
		return "GUI";
	}

	@Override
	public String sinOpciones() {
		return "옵션 없음";
	}

	@Override
	public String seleccionaColor() {
		return "색상 선택";
	}

	@Override
	public String botonMostrarGUI() {
		return "GUI 표시";
	}

	@Override
	public String botonGuardarTodo() {
		return "모두 저장";
	}

	@Override
	public String botonRestablecerTodo() {
		return "모두 재설정";
	}

	@Override
	public String nombreLuckPermsNoCargado() {
		return "LuckPerms가 적재되지 않음";
	}

	@Override
	public String mensajeLuckPermsNoCargado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "LuckPerms API에 접근하는 도중 오류가 감지되였습니다.</b>"
				+ "<p>이 메시지는 다른 플러그인이 사용하려 할 때 <b>LuckPerms가 아직 적재되지 않았다</b>는 것을 가리킵니다.</p>" + "<p><b>가능한 원인:</b></p>"
				+ "<ul>" + "<li><b>LuckPerms 플러그인이 설치되지 않았거나</b>, <b>시작 과정에서 실패하였을 수 있습니다.</b></li>"
				+ "<li>다른 플러그인이 LuckPerms에 <b>너무 일찍</b> 또는 <b>잘못된 방식으로</b> 접근하고 있을 수 있습니다.</li>" + "</ul>"
				+ "<p>링크를 통해 <b>콘솔을 검토하여</b> " + "LuckPerms를 호출하는 플러그인을 확인하고 호환성을 검증하시기 바랍니다.</p>";
	}

	@Override
	public String nombreIrisShaderpackNoEncontrado() {
		return "Iris 셰이더팩이 적재되지 않음";
	}

	@Override
	public String mensajeIrisShaderpackNoEncontrado(String shaderpack) {
		String nombre = shaderpack == null || shaderpack.isEmpty() ? "알 수 없음" : shaderpack;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Iris/Oculus로 셰이더팩을 불러들이는 도중 오류가 감지되였습니다.</b>" + "<p><b>영향 받은 셰이더팩:</b> " + nombre + "</p>"
				+ "<p>마인크래프트가 셰이더팩 파일을 열지 못 하였습니다 (FileSystemNotFoundException).</p>" + "<p><b>가능한 해결 방법:</b></p>"
				+ "<ul>" + "<li><b>shaderpacks</b> 폴더에 셰이더팩이 올바르게 설치되였는지 확인하십시오.</li>"
				+ "<li>파일이 손상되였을 수 있으므로 셰이더팩을 다시 내려받으십시오.</li>"
				+ "<li>문제가 계속되면 Iris 설정을 초기화하기 위해 <b>config/iris.properties</b> 파일을 삭제하십시오.</li>" + "</ul>"
				+ "<p>변경사항을 적용한 후 게임을 다시 시작하십시오.</p>";
	}

	@Override
	public String nombreNightConfigNoSePuedeEscribir() {
		return "설정 파일을 쓸 수 없음";
	}

	@Override
	public String mensajeNightConfigNoSePuedeEscribir(String ruta) {
		String archivo = ruta == null || ruta.isEmpty() ? "알 수 없음" : ruta;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "설정 파일을 저장하는 도중 오류가 발생하였습니다.</b>" + "<p><b>영향 받은 파일:</b> " + archivo + "</p>"
				+ "<p>마인크래프트가 원자적 쓰기(REPLACE_ATOMIC) 방식으로 파일을 쓰지 못 하였습니다.</p>" + "<p><b>이는 보통 다음 원인으로 일어납니다:</b></p>"
				+ "<ul>" + "<li>폴더 또는 파일에 대한 권한이 올바르지 않음.</li>" + "<li>파일이 읽기 전용으로 표시되여 있음.</li>"
				+ "<li>다른 프로그람(바이러스 백신, 백업 소프트웨어, 편집기 등)이 파일을 점유하고 있음.</li>" + "</ul>" + "<p><b>권장 조치:</b></p>" + "<ul>"
				+ "<li>폴더에 쓰기 권한이 있는지 확인하십시오.</li>" + "<li>파일의 읽기 전용 속성을 해제하십시오.</li>"
				+ "<li>해당 파일을 사용하고 있을 수 있는 프로그람들을 종료하십시오.</li>" + "</ul>";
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
		return "콘솔 활성화";
	}

	@Override
	public String cdlauncherDescripcionCompleta() {
		return "" + "<b>디버그 도구</b><br><br>" + "여기서 " + Statics.nombre_cd.obtener()
				+ "와 당신의 게임을 디버그하기 위한 고급 기능들을 활성화할 수 있습니다.<br><br>"
				+ "분석 과정에서 상세 정보, 추적 기록, 진단 자료를 얻기 위해 개발 콘솔을 활성화하는 것을 권장합니다.<br><br>"
				+ "온라인 모드에서 다인용 서버를 시험해야 할 경우, 프라이버시 설정으로부터 " + Statics.nombre_cd.obtener()
				+ " 프로세스에 접근 토큰(token de acceso) 전송을 허용해야 할 수도 있습니다. " + "이것은 일반적으로 다른 경우에 <b>권장되지 않습니다</b>.<br><br>"
				+ "전체 안내: <a href='https://example.com'>링크!</a>";
	}

	@Override
	public String nombreSimpleCloudsIncompatibilidadShaders() {
		return "비호환: Simple Clouds 대 셰이더";
	}

	@Override
	public String mensajeSimpleCloudsIncompatibilidadShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Simple Clouds와 셰이더 사이에 비호환성이 감지되였습니다.</b>"
				+ "<p>Distant Horizons가 설치되여 있을 경우, Simple Clouds는 그림자 모드(Iris/Oculus)와 호환되지 않습니다.</p>"
				+ "<p><b>권장 선택사항:</b></p>" + "<ul>" + "<li>셰이더를 사용하려면 <b>Simple Clouds</b>를 삭제하십시오.</li>"
				+ "<li>아니면 Simple Clouds를 유지하려면 <b>Iris 또는 Oculus</b>를 제거하십시오.</li>" + "</ul>"
				+ "<p>이 제한은 Simple Clouds 모드 자체에서 비롯되며, 코드를 수정하지 않고는 해결할 수 없습니다.</p>";
	}

	@Override
	public String colorBotonBaraLateral() {
		return "측면 막대 단추 색상";
	}

	@Override
	public String profilerTitulo() {
		return "성능 분석기";
	}

	@Override
	public String profilerDescripcion() {
		return "계측과 샘플링에 기반한 성능 분석 도구입니다.";
	}

	@Override
	public String profilerIniciar() {
		return "시작";
	}

	@Override
	public String profilerDetener() {
		return "중지";
	}

	@Override
	public String profilerLimpiar() {
		return "지우기";
	}

	@Override
	public String profilerEstadoIniciado() {
		return "성능 분석기가 시작되였습니다.";
	}

	@Override
	public String profilerEstadoDetenido() {
		return "성능 분석기가 중지되였습니다.";
	}

	@Override
	public String profilerMuestraHilo(String nombreHilo) {
		return "스레드로부터 받은 샘플: " + nombreHilo;
	}

	@Override
	public String samplerDescripcion() {
		return "병목 현상과 교착 상태를 탐지하기 위해 스택들을 주기적으로 샘플링합니다.";
	}

	@Override
	public String entrarAlJuego() {
		return "게임에 들어가기";
	}

	@Override
	public String nombreRutaCaracteresInvalidos() {
		return "경로 무효: 허용되지 않는 문자 포함";
	}

	@Override
	public String mensajeRutaCaracteresInvalidos() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "체계 경로 오류가 감지되였습니다.</b>"
				+ "<p>폴더 이름에 불법 문자가 있어 마인크래프트를 시작할 수 없습니다.</p>"
				+ "<p>체계가 경로에서 무효한 문자를 발견하였습니다 (예: ':' 또는 기타 특수 기호).</p>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>인스턴스 또는 프로필 폴더 이름을 변경하십시오.</li>" + "<li>기본 ASCII 문자(A-Z, a-z, 0-9)만 사용하십시오.</li>"
				+ "<li>억양 부호, 특수 기호, 문제되는 공백, 이모지 등을 사용하지 마십시오.</li>" + "</ul>" + "<p>허용되는 예: <b>MiInstancia1</b></p>"
				+ "<p>허용되지 않는 예: <b>Instancia🔥</b> 또는 <b>Instancia:Mod</b></p>";
	}

	@Override
	public String nombreTwilightForestIntelShaders() {
		return "크래시: Twilight Forest + 인텔 드라이버";
	}

	@Override
	public String mensajeTwilightForestIntelShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "인텔 GPU에서 Twilight Forest 셰이더에 오류가 감지되였습니다.</b>"
				+ "<p>이 오류는 Twilight Forest 모드의 셰이더를 불러들이는 과정에서 인텔 그래픽 드라이버와 관련되여 있습니다.</p>"
				+ "<p>오류는 드라이버 내부(igxelpicd64)에서 발생하며, 모드나 마인크래프트 자체의 직접적인 문제가 아닙니다.</p>" + "<p><b>권장 해결 방법:</b></p>"
				+ "<ul>" + "<li>인텔 드라이버를 사용 가능한 최신 버전으로 갱신하십시오.</li>"
				+ "<li>특히 31.0.101.8331 또는 31.0.101.8247 WHQL 버전을 시험해 보십시오. 이들 버전은 해당 문제를 일으키지 않는다고 보고되였습니다.</li>"
				+ "</ul>" + "<p>문제 공식 추적 링크:</p>"
				+ "<p><a href='https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273'>"
				+ "https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273</a></p>"
				+ "<p><b>참고:</b> 일부 구형 인텔 GPU는 이 문제를 해결하는 갱신을 받지 못 할 수도 있습니다.</p>";
	}

	@Override
	public String nombreForgeLanguageProviderNoCarga() {
		return "포지: 언어 공급자 적재 불가";
	}

	@Override
	public String mensajeForgeLanguageProviderNoCarga(String provider) {
		String providerTexto = (provider == null || provider.isEmpty()) ? "알 수 없는 공급자" : provider;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "포지가 언어 공급자를 적재하지 못 하였습니다.</b>" + "<p>IModLanguageProvider를 초기화하는 도중 오류가 발생하였습니다.</p>"
				+ "<p><b>실패한 공급자:</b> " + providerTexto + "</p>" + "<p>이 문제는 보통 다음 경우에 발생합니다:</p>" + "<ul>"
				+ "<li>필수 종속성(예: Kotlin for Forge)이 누락되여 있음.</li>" + "<li>모드 버전이 당신의 포지 버전과 호환되지 않음.</li>"
				+ "<li>모드 파일이 손상되여 있음.</li>" + "</ul>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>관련 모드를 다시 설치하십시오.</li>" + "<li>모든 종속성이 설치되였는지 확인하십시오.</li>"
				+ "<li>현재 사용 중인 포지와 호환되는 버전을 사용하고 있는지 확보하십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreLetsDoCompatInterceptApply() {
		return "크래시: Lets Do Compat (RecipeManager 가로채기)";
	}

	@Override
	public String mensajeLetsDoCompatInterceptApply() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Lets Do Compat(interceptApply)에서 크래시가 감지되였습니다.</b>" + "<p>오류는 Lets Do Compat이 수행한 "
				+ "<b>RecipeManager.interceptApply</b> 방법 변환 내부에서 발생합니다.</p>" + "<p>이는 보통 다음을 가리킵니다:</p>" + "<ul>"
				+ "<li>Lets Do Compat과 레시피를 수정하는 다른 모드 사이의 비호환성.</li>" + "<li>당신의 마인크래프트 버전에 맞지 않는 버전 사용.</li>"
				+ "<li>변환기들(mixin/coremod) 사이의 충돌.</li>" + "</ul>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>충돌을 확인하기 위해 Lets Do Compat을 임시로 제거해 보십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreJEIItemGroupCrash() {
		return "JEI: 아이템 그룹 오류 (비호환 플러그인)";
	}

	@Override
	public String mensajeJEIItemGroupCrash(java.util.Set<String> plugins) {
		String listaPlugins = (plugins == null || plugins.isEmpty()) ? "알 수 없는 플러그인" : String.join(", ", plugins);
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "JEI가 아이템 그룹을 구성하는 도중 오류를 감지하였습니다.</b>" + "<p>JEI가 재료 목록을 생성하는 과정에서 하나 이상의 플러그인이 오류를 일으켰습니다.</p>"
				+ "<p><b>영향 받은 그룹/플러그인:</b> " + listaPlugins + "</p>" + "<p>이 문제는 보통 다음 경우에 발생합니다:</p>" + "<ul>"
				+ "<li>JEI 플러그인이 잘못 구현되였거나 오래되였음.</li>" + "<li>현재 JEI 버전과 호환되지 않음.</li>"
				+ "<li>Fabric API를 사용할 때 어떤 모드가 자기의 Item Group을 잘못 등록함.</li>" + "</ul>" + "<p><b>권장 해결 방법:</b></p>"
				+ "<ul>" + "<li>JEI와 해당 모드들을 갱신하십시오.</li>" + "<li>충돌을 확인하기 위해 영향 받은 플러그인들을 임시로 제거하십시오.</li>"
				+ "<li>해당 모드 개발자에게 이 오류를 보고하십시오.</li>" + "</ul>" + "<p>문제가 해결되기 전까지 이 그룹의 아이템들은 재료 목록에 나타나지 않습니다.</p>";
	}

	@Override
	public String nombreVersionInvalida() {
		return "무효한 모드 버전(SemVer)";
	}

	@Override
	public String mensajeVersionInvalida(String version, String ubicacion) {
		String v = (version == null || version.isEmpty()) ? "알 수 없음" : version;
		String u = (ubicacion == null || ubicacion.isEmpty()) ? "모드를 찾을 수 없음" : ubicacion;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "무효한 모드 버전이 감지되였습니다.</b>"
				+ "<p>버전 <b>" + v + "</b>은(는) 올바른 SemVer 형식에 부합하지 않습니다.</p>" + "<p>오류는 빈 프리릴리즈(끝이 '+'로 끝남)를 가리킵니다.</p>"
				+ "<p><b>책임 모드:</b><br>" + u + "</p>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>모드 파일을 편집하여 버전을 수정하십시오.</li>" + "<li>후속 메타데이터가 없다면 끝의 '+'를 제거하십시오.</li>"
				+ "<li>모드를 수정된 버전으로 갱신하십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreJPMSIllegalAccess() {
		return "JPMS: 모듈 간 불법 접근";
	}

	@Override
	public String mensajeJPMSIllegalAccess(String claseOrigen, String moduloOrigen, String claseDestino,
			String moduloDestino) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "모듈 간 불법 접근(JPMS)이 감지되였습니다.</b>" + "<p>자바 모듈 체계(JPMS)가 클래스들 사이의 접근을 차단하였습니다.</p>"
				+ "<p><b>접근을 시도한 클래스:</b><br>" + claseOrigen + " (모듈: " + moduloOrigen + ")</p>"
				+ "<p><b>차단된 클래스:</b><br>" + claseDestino + " (모듈: " + moduloDestino + ")</p>"
				+ "<p>이러한 오류는 모드가 module-info.java 파일에서 " + "exports 또는 opens를 올바르게 선언하지 않았을 때 발생합니다.</p>"
				+ "<p><b>가능한 원인:</b></p>" + "<ul>" + "<li>모듈이 필요한 패키지를 내보내지 않음.</li>"
				+ "<li>리플렉션을 위한 <b>opens</b> 지시자가 누락됨.</li>" + "<li>모드가 JPMS에 대해 올바르게 설정되지 않음.</li>" + "</ul>"
				+ "<p>이 문제는 모드 개발자가 수정해야 합니다.</p>";
	}

	@Override
	public String nombreMixinClaseMalUbicada() {
		return "Mixin: 믹신 꾸러미에 클래스를 잘못 배치함";
	}

	@Override
	public String mensajeMixinClaseMalUbicada(String clase, String paquete, String archivoMixin) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "클래스가 믹신(Mixin) 꾸러미에 잘못 배치되였습니다.</b>" + "<p>일반 클래스가 믹신으로 선언된 꾸러미 안에 놓이였습니다.</p>"
				+ "<p><b>충돌 클래스:</b><br>" + clase + "</p>" + "<p><b>선언된 믹신 꾸러미:</b><br>" + paquete + "</p>"
				+ "<p><b>책임 있는 믹신 파일:</b><br>" + archivoMixin + "</p>"
				+ "<p>일반 클래스는 mixins.json에 정의된 꾸러미 안에 있어서는 안 됩니다.</p>" + "<p>해당 꾸러미에는 믹신으로 주석된 클래스만 존재해야 합니다.</p>"
				+ "<p><b>개발자용 해결 방법:</b> 일반 클래스를 믹신 꾸러미 밖으로 옮기거나 " + "mixins.json 파일의 설정을 수정하십시오.</p>";
	}

	@Override
	public String problema_con_graficas_matrox() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Matrox GPU 드라이버에서 문제를 감지했습니다.</b>" + "<p>로그는 오류가 Matrox 드라이버의 라이브러리 내부에서 발생하였음을 가리킵니다.</p>"
				+ "<p>Matrox GPU(특히 서버에서 사용되는 G200/G400 모델)는 "
				+ "현대적인 3D 렌더링을 위해 설계되지 않았으며, 마인크래프트가 요구하는 OpenGL 버전을 지원하지 않을 수 있습니다.</p>" + "<p><b>권장 해결 방법:</b></p>"
				+ "<ul>" + "<li>Matrox 드라이버를 사용 가능한 최신 버전으로 갱신하십시오.</li>" + "<li>체계의 일반 드라이버 대신 공식 드라이버를 설치하십시오.</li>"
				+ "<li>하드웨어가 오래된 경우, OpenGL 3.2 이상을 지원하는 GPU를 사용하십시오.</li>" + "</ul>"
				+ "<p>서버에서는 이들 GPU가 보통 기본 비디오 출력만을 위한 것이며, " + "마인크래프트와 같은 3D 응용 프로그람에는 적합하지 않습니다.</p>";
	}

	@Override
	public String nombreVulkanModNoEncuentraGPU() {
		return "VulkanMod: 호환되지 않는 GPU";
	}

	@Override
	public String mensajeVulkanModNoEncuentraGPU() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "VulkanMod가 호환되는 GPU를 탐지하지 못 하였습니다.</b>"
				+ "<p><b>VulkanMod</b> 모드가 Vulkan을 사용하여 시작하려 하였으나, Vulkan을 제대로 지원하는 GPU를 찾지 못 하였습니다.</p>"
				+ "<p>이는 보통 다음 경우에 발생합니다:</p>" + "<ul>" + "<li>GPU가 Vulkan을 지원하지 않음.</li>"
				+ "<li>GPU 드라이버가 오래되였거나 누락되여 있음.</li>" + "<li>잘못된 그래픽 어댑터를 사용하고 있음(예: 전용 GPU 대신 내장 GPU 사용).</li>"
				+ "</ul>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>" + "<li>GPU 드라이버를 최신 버전으로 갱신하십시오.</li>"
				+ "<li>당신의 GPU가 Vulkan을 지원하는지 확인하십시오.</li>"
				+ "<li>GPU가 두 개인 경우, 마인크래프트에서 전용 GPU를 강제로 사용하도록 설정하십시오.</li>"
				+ "<li>GPU가 Vulkan을 지원하지 않으면 VulkanMod를 제거하십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreRenderOutlineRendertypeInvalido() {
		return "아웃라인에 무효한 RenderType 사용";
	}

	@Override
	public String mensajeRenderOutlineRendertypeInvalido(boolean enchantDetectado) {
		String base = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "어떤 모드가 호환되지 않는 RenderType에 아웃라인을 적용하려 하였습니다.</b>" + "<p>오류 내용:</p>"
				+ "<code>Can't render an outline for this rendertype!</code>";

		if (enchantDetectado) {
			base += "<p><b>보고서에서 enchant-outline / better-enchants 모드가 감지되였습니다.</b></p>"
					+ "<p>이 모드는 최근 마인크래프트 버전에서 이 문제를 일으키기로 알려져 있습니다.</p>"
					+ "<p><b>권장 해결 방법:</b> enchant-outline을 삭제하거나 갱신하십시오.</p>";
		} else {
			base += "<p>이 문제는 보통 렌더링을 수정하는 모드들과 관련되여 있습니다 "
					+ "(Entity Model Features, Entity Texture Features, Visuality 또는 Sodium과의 충돌).</p>"
					+ "<p><b>권장 해결 방법:</b> 렌더 모드를 하나씩 갱신하거나 비활성화하여 확인하십시오.</p>";
		}

		return base;
	}

	@Override
	public String nombreDivineRPGDimensionalInventoryNPE() {
		return "DivineRPG – DimensionalInventory 널";
	}

	@Override
	public String mensajeDivineRPGDimensionalInventoryNPE() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "DivineRPG가 빈 DimensionalInventory를 저장하려 하였습니다.</b>" + "<p>게임에서 다음 오류를 발생시켰습니다:</p>"
				+ "<code>Cannot invoke DimensionalInventory.saveInventory(...) because \"d\" is null</code>"
				+ "<p>이는 Vethean 인벤토리 체계와 관련된 DivineRPG의 알려진 버그입니다.</p>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>DivineRPG 설정 파일로 이동하십시오.</li>" + "<li><code>saferVetheanInventory=true</code>로 설정하십시오.</li>"
				+ "<li>저장하고 게임을 다시 시작하십시오.</li>" + "</ul>" + "<p>더 새 버전이 있으면 DivineRPG도 갱신하는 것을 권장합니다.</p>";
	}

	@Override
	public String nombreRenderPassNoCerrado() {
		return "렌더 패스 충돌";
	}

	@Override
	public String mensajeRenderPassNoCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "렌더링 체계에서 충돌이 감지되였습니다.</b>"
				+ "<p>게임에서 다음 오류를 발생시켰습니다:</p>"
				+ "<code>Close the existing render pass before performing additional commands</code>"
				+ "<p>이 오류는 보통 Iris, OptiFine, VulkanMod 등 그래픽 파이프라인을 수정하는 모드들 사이의 충돌과 관련되여 있습니다.</p>";
	}

	@Override
	public String nombreProblemaFeatherClient() {
		return "Feather Client 내부 오류";
	}

	@Override
	public String mensajeProblemaFeatherClientSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Feather Client의 내부 오류가 감지되였습니다.</b>" + "<p>게임에서 다음 오류를 발생시켰습니다:</p>"
				+ "<code>NoClassDefFoundError: feather/lib/sentry/Sentry</code>"
				+ "<p>이 오류는 Feather Client에 의해 야기됩니다.</p>" + "<p>Feather는 다음 이유로 권장되지 않습니다:</p>" + "<ul>"
				+ "<li>인기 있는 모드들의 사설적이고 수정된 버전을 사용함.</li>" + "<li>표준 Fabric과의 호환성을 깨뜨림.</li>"
				+ "<li>내부적으로 수정된 미리 조립된 모드팩으로 작동함.</li>" + "<li>Sodium 및 기타 성능 모드들과 충돌을 일으키는 경우가 많음.</li>" + "</ul>"
				+ "<p>Feather 대신 표준 Fabric 설치를 사용할 것을 권장합니다.</p>";
	}

	@Override
	public String nombreConflictoIrisFlywheelCreate() {
		return "Iris + Flywheel 충돌 (Create 6)";
	}

	@Override
	public String mensajeConflictoIrisFlywheelCreate() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Create 6에서 Iris와 Flywheel 사이의 충돌이 감지되였습니다.</b>" + "<p>게임에서 다음 오류를 발생시켰습니다:</p>"
				+ "<code>NoSuchFieldError: TESSELATION_SHADERS</code>" + "<p>내부 참조 <code>$irisflw$</code>가 감지되였으며, "
				+ "이는 Iris와 Flywheel 사이의 충돌을 가리킵니다.</p>" + "<p>Create 6용 Iris Flywheel 2.0은 공식적으로 NeoForge와만 호환됩니다.</p>"
				+ "<p>Forge 또는 Fabric을 사용 중이라면, 이 조합이 해당 오류를 일으킬 수 있습니다.</p>";
	}

	@Override
	public String nombreModeloGeckoNoEncontrado() {
		return "GeckoLib 모델을 찾을 수 없음";
	}

	@Override
	public String mensajeModeloGeckoNoEncontrado(String modelo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "모드가 GeckoLib 모델을 찾지 못 하였습니다.</b>" + "<p>영향 받은 모델:</p>" + "<code>" + modelo + "</code>"
				+ "<p>이 오류는 <code>.geo.json</code> 파일이 존재하지 않거나 " + "모드 내에서 잘못 설정되였을 때 발생합니다.</p>" + "<p>가능한 원인:</p>"
				+ "<ul>" + "<li>모델이 삭제되였지만 여전히 참조되고 있음.</li>" + "<li>파일 경로 오류.</li>" + "<li>JAR 내부에 파일이 누락되여 있음.</li>"
				+ "<li>호환되지 않는 모드 버전.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaAnimacionCobblemon() {
		return "Cobblemon – 존재하지 않는 애니메이션";
	}

	@Override
	public String mensajeAnimacionCobblemon(String animacion, String grupo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Cobblemon이 존재하지 않는 애니메이션을 재생하려 하였습니다.</b>" + "<p>애니메이션:</p>" + "<code>" + animacion + "</code>"
				+ "<p>그룹:</p>" + "<code>" + grupo + "</code>" + "<p>이 오류는 보통 다음 경우에 발생합니다:</p>" + "<ul>"
				+ "<li>Cobblemon의 호환되지 않는 버전들을 혼용하였음.</li>" + "<li>애드온이 설치된 버전과 일치하지 않음.</li>"
				+ "<li>내부 자원 또는 애니메이션이 누락되였음.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaLunarClient() {
		return "Lunar Client 내부 오류";
	}

	@Override
	public String mensajeProblemaLunarClient() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Lunar Client의 내부 오류가 감지되였습니다.</b>" + "<p>이 오류는 Lunar 클라이언트 자체에서 비롯되였으며, 기본 게임이나 모드와는 무관합니다.</p>"
				+ "<p>Lunar Client는 내부적으로 맞춤형 수정을 사용하며, 이는 " + "모드나 특정 설정과의 비호환성을 일으킬 수 있습니다.</p>"
				+ "<p>클라이언트 자체 문제를 배제하기 위해 표준 마인크래프트 설치로 시험해 보는 것을 권장합니다.</p>";
	}

	@Override
	public String nombreAccesoIlegalMod() {
		return "메서드 또는 필드에 대한 불법 접근";
	}

	@Override
	public String mensajeAccesoIlegalMod(String clase, String miembro) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "모드가 보호되거나 비공개된 메서드 또는 필드에 접근하려 하였습니다.</b>" + "<p>책임 클래스:</p>" + "<code>" + clase + "</code>"
				+ "<p>접근된 멤버:</p>" + "<code>" + miembro + "</code>" + "<p>이 오류는 보통 다음 경우에 발생합니다:</p>" + "<ul>"
				+ "<li>모드가 다른 버전의 마인크래프트용으로 컴파일되였음.</li>" + "<li>호환되지 않는 매핑(mappings)이 혼합되였음.</li>"
				+ "<li>모드가 오래되였음.</li>" + "<li>잘못된 로더(Fabric/Forge/NeoForge)를 사용하고 있음.</li>" + "</ul>";
	}

	@Override
	public String mensajeErrorCargaFuncionDatapack(String nombreFuncion) {
		String funcion = nombreFuncion == null || nombreFuncion.isEmpty() ? ""
				: " <code>" + nombreFuncion + "</code>";
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia()
				+ "'>데이터팩 함수를 불러올 수 없습니다" + funcion + ".</b>";
	}

	@Override
	public String nombreErrorCargaFuncionDatapack() {
		return "데이터팩 함수 로드 실패";
	}

	@Override
	public String nombreErrorParseoDataPack() {
		return "데이터팩/리소스팩 로드 오류";
	}

	@Override
	public String mensajeErrorCargaDatapacks() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>Minecraft에서 데이터팩을 불러오지 못해 서버 시작을 중단했습니다.</b>";
	}

	@Override
	public String nombreErrorCargaDatapacks() {
		return "데이터팩 로드 실패";
	}

	@Override
	public String mensajeErrorParseoDataPack(String archivo, String pack) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "데이터팩(datapack) 또는 리소스팩(resourcepack)을 불러들이는 데 실패하였습니다.</b>" + "<p>문제 있는 파일:</p>" + "<code>" + archivo
				+ "</code>" + "<p>팩:</p>" + "<code>" + pack + "</code>"
				+ "<p>게임이 이 파일을 분석하지 못 하여 레지스트리(registry) 로드 오류가 발생하였습니다.</p>" + "<p>이 문제는 보통 다음 원인으로 일어납니다:</p>"
				+ "<ul>" + "<li>잘못된 JSON 형식.</li>" + "<li>호환되지 않는 팩 버전.</li>" + "<li>현재 게임 버전에 맞지 않는 오래된 팩.</li>"
				+ "<li>데이터팩들 사이의 충돌.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorCompilacionShader() {
		return "셰이더 컴파일 오류";
	}

	@Override
	public String mensajeErrorCompilacionShader() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "셰이더 컴파일에 실패하였습니다.</b>"
				+ "<p>게임이 활성화된 셰이더 중 하나를 컴파일하지 못 하였습니다.</p>"
				+ "<p>이 문제는 보통 Sodium, Iris 또는 호환되지 않는 셰이더팩과 관련되여 있습니다.</p>" + "<p>권장 조치:</p>" + "<ul>"
				+ "<li>다른 셰이더를 시험해 보십시오.</li>" + "<li>셰이더를 임시로 비활성화하십시오.</li>" + "<li>GPU 드라이버를 갱신하십시오.</li>"
				+ "<li>문제가 지속되면 Sodium 없이 게임을 시작해 보십시오.</li>" + "</ul>";
	}

	public String nombreErrorCreacionModelo() {
		return "모델 생성 또는 로드 오류";
	}

	public String mensajeErrorCreacionModelo(String modelo) {
		StringBuilder sb = new StringBuilder();
		sb.append("<p>마인크래프트 모델을 생성하거나 불러들이는 도중 오류가 발생하였습니다.</p>");
		if (modelo != null && !modelo.isEmpty()) {
			sb.append("<p>영향 받은 모델: <code>").append(modelo).append("</code></p>");
		}
		sb.append("<p>이러한 오류는 보통 다음 경우에 발생합니다:</p>");
		sb.append("<ul>");
		sb.append("<li>모드에 잘못 설정된 모델이 있음.</li>");
		sb.append("<li>JSON 모델이 손상되였거나 불완전함.</li>");
		sb.append("<li>모델이나 렌더링을 수정하는 모드들 사이에 충돌이 있음.</li>");
		sb.append("<li>리소스팩 또는 데이터팩에 호환되지 않는 모델이 포함되여 있음.</li>");
		sb.append("</ul>");
		sb.append("<p>해당 모델을 제공하는 모드나 리소스 팩을 확인하십시오.</p>");
		return sb.toString();
	}

	public String posibleConflictoCoolerAnimations() {
		StringBuilder sb = new StringBuilder();
		sb.append("<p><b>가능한 원인 감지됨:</b></p>");
		sb.append("<p>로그에서 <b>Cooler Animations</b> 모드의 활동이 감지되였습니다.</p>");
		sb.append("<p>이 모드는 애니메이션 및 모델 체계를 수정하며, 일부 경우 모델 로드 오류를 일으킬 수 있습니다.</p>");
		sb.append("<p>문제가 지속되면 Cooler Animations 없이 게임을 시작하여 오류가 사라지는지 확인하십시오.</p>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaStarlight() {
		return "Starlight 문제";
	}

	@Override
	public String problemaBlockStarlightEngineDetectado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Starlight와 관련된 오류가 감지되였습니다.</b>"
				+ "<p>오류는 <code>BlockStarLightEngine.initNibble</code> 내부에서 발생하였습니다.</p>"
				+ "<p>이는 <b>Starlight</b> 모드의 조명 엔진에 결함이 있음을 가리킵니다.</p>"
				+ "<p>Starlight는 마인크래프트의 조명 체계를 완전히 수정하는 모드이며, 일부 모드 환경에서 다양한 문제를 일으키기로 알려져 있습니다.</p>"
				+ "<p>이것은 Starlight와 관련된 여러 알려진 오류들 중 하나일 뿐입니다.</p>" + "<p>문제가 지속되면 Starlight 없이 게임을 시작해 보십시오.</p>";
	}

	@Override
	public String nombreProblemaAAAParticlesEffekseer() {
		return "AAAParticles / Effekseer 문제";
	}

	@Override
	public String problemaAAAParticlesEffekseer() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Effekseer와 관련된 네이티브 크래시가 감지되였습니다.</b>"
				+ "<p>오류는 네이티브 라이브러리 <code>EffekseerNativeForJava</code> 내부에서 발생하였습니다.</p>"
				+ "<p>이 라이브러리는 ChloePrime이 개발한 <b>AAAParticles</b> 모드에서 사용됩니다.</p>"
				+ "<p>네이티브 라이브러리에서의 크래시는 보통 모드 자체나 그 네이티브 종속성에 문제가 있음을 가리킵니다.</p>"
				+ "<p>문제가 지속되면 AAAParticles 없이 게임을 시작해 보십시오.</p>";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String javaProblematica() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Java 런타임 환경(JVM)의 네이티브 충돌이 감지되었습니다.</b>"
				+ "<p>이 유형의 오류는 Java 가상 머신 내부(예: <code>jvm.dll</code>, <code>libjvm.so</code> 등)에서 발생하며, "
				+ "반드시 mod에 의해 발생하는 것은 아닙니다.</p>" + "<p>드문 경우이지만 호환되지 않는 네이티브 라이브러리를 사용하는 mod로 인해 발생할 수 있지만, "
				+ "<b>JVM의 결함이 있거나 손상되었거나 오래된 버전 때문일 가능성이 훨씬 높습니다</b>.</p>"
				+ "<p>이는 특히 구형이거나 비공식적인 Java 버전을 사용하는 경우(예: 지원되지 않는 커뮤니티 빌드) 흔합니다.</p>"
				+ "<p><b>신뢰할 수 있고 유지 관리되는 JVM 사용을 권장합니다:</b></p>" + "<ul>"
				+ "<li><b>Red Hat Build of OpenJDK</b> (안정적, 잘 테스트됨, Windows/Linux에 이상적)</li>"
				+ "<li><b>OpenLogic OpenJDK</b> (macOS Intel 포함 다중 플랫폼 지원)</li>"
				+ "<li><b>Azul Zulu</b> (인증됨, 무료 LTS 지원 제공)</li>" + "<li><b>Oracle JDK</b> (공식, 정기 업데이트 제공)</li>"
				+ "</ul>" + "<p>알 수 없거나 사용자 정의되거나 매우 오래된 빌드는 JVM 엔진에 치명적인 오류를 포함할 수 있으므로 피하십시오.</p>"
				+ "<p><b>Prism Launcher 또는 TLauncher를 사용하시나요?</b> 사용자 정의 JVM 설정은 매우 쉽습니다: "
				+ "Prism Launcher에서는 <i>Instalaciones</i> → <i>Editar instancia</i> → <i>Configuración de Java</i>로 이동하세요; "
				+ "TLauncher에서는 <i>Settings</i> → <i>Java Settings</i>로 이동하여 다운로드한 JDK/JRE 경로를 선택하세요. "
				+ "가비지 컬렉터에 문제가 있을 수도 있습니다; 이 경우 ZGC로 전환해야 합니다."

				+ "시스템 JVM을 변경할 필요가 없습니다!</p>";
	}

	@Override
	public String nombreProblemaParanoiaC2ME() {
		return "Paranoia와 C2ME 사이의 충돌";
	}

	@Override
	public String problemaParanoiaC2ME() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Paranoia 모드와 C2ME 모드 사이의 충돌이 감지되였습니다.</b>"
				+ "<p>오류는 <code>ThreadLocalRandom</code>이 잘못된 스레드에서 접근되였음을 가리킵니다.</p>"
				+ "<p>이는 보통 <b>Paranoia</b>가 스레드에 안전하지 않은 코드를 실행하는 동안 <b>C2ME</b>가 다중 스레드 최적화를 수행할 때 발생합니다.</p>"
				+ "<p>이러한 충돌은 MCreator로 제작된 모드에서 흔합니다.</p>" + "<p>문제가 지속되면 Paranoia 없이 게임을 시작하거나 C2ME를 비활성화하십시오.</p>";
	}

	@Override
	public String nombreProblemaAssetsDirFaltante() {
		return "마인크래프트 assets 디렉토리 누락";
	}

	@Override
	public String problemaAssetsDirFaltante() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "마인크래프트가 assets 디렉토리를 찾지 못 하였습니다.</b>" + "<p>런처가 무효한 assets 경로로 게임을 시작하려 하였습니다.</p>"
				+ "<p>이는 게임 자원 파일(assets)이 존재하지 않거나 올바르게 설치되지 않았음을 뜻합니다.</p>"
				+ "<p>이 문제는 보통 마인크래프트의 잘못된 설치나 런처의 잘못된 설정으로 발생합니다.</p>"
				+ "<p>FreshCraft와 같이 assets를 부정확하게 처리하는 비공식 런처를 사용할 때에도 발생할 수 있습니다.</p>"
				+ "<p>문제가 지속되면 모드팩을 다시 설치하거나 공식적이거나 신뢰할 수 있는 런처에서 게임을 시작하십시오.</p>";
	}

	@Override
	public String dependenciaInstalar(String dependencia, String version) {
		return dependencia + " 판본 " + version + " 또는 그 이후 설치";
	}

	@Override
	public String dependenciaReemplazarRango(String dependencia, String min, String max) {
		return dependencia + " 를 " + min + " 에서 " + max + " 사이의 판본으로 교체";
	}

	@Override
	public String dependenciaFaltanteMinima(String mod, String dependencia, String version) {
		return "확장기능 " + mod + " 은 " + dependencia + " 의 최소 판본 " + version + " 이 필요함";
	}

	@Override
	public String dependenciaFaltanteWildcard(String mod, String dependencia, String version) {
		return "확장기능 " + mod + " 은 " + dependencia + " 판본 " + version + " 이 필요함";
	}

	@Override
	public String dependenciaVersionIncorrecta(String mod, String dependencia, String min, String max, String actual) {

		return "확장기능 " + mod + " 은 " + dependencia + " 의 판본이 " + min + " 에서 " + max + " 사이여야 함" + " (현재: " + actual
				+ ")";
	}

	@Override
	public String nombreProblemaCupboardVersion() {
		return "Cupboard 호환되지 않는 판본";
	}

	@Override
	public String problemaCupboardVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "오래된 Cupboard 판본으로 인한 충돌이 감지되었습니다.</b>"
				+ "<p><code>ClientConfigCompat.setupNeoforge</code> 내부에서 오류가 발생하였으며, 이는 "
				+ "<code>ModList.get()</code> 이 <code>null</code> 을 반환하기 때문입니다.</p>"
				+ "<p>이는 오래된 <b>Cupboard</b> 모드의 알려진 문제입니다.</p>" + "<p><b>3.2</b> 와 같은 오래된 판본에는 이 결함이 포함되어 있습니다.</p>"
				+ "<p><b>해결책:</b> Cupboard 를 <b>3.5</b> 버전 또는 그 이후로 업데이트하십시오.</p>";
	}

	@Override
	public String fmlEarlyWindowMacOSOpenGL() {
		return "이는 사용자가 macOS 를 사용 중이며 게임이 OpenGL 을 사용하려 하기 때문입니다. 그러나 최신 macOS 판본에서는 OpenGL 을 지원하지 않습니다. "
				+ "Metal 을 지원하는 Minecraft 판본을 사용하거나, Intel, M1 또는 M2 칩을 가진 Mac(M3+ 또는 Neo 제외) 을 사용 중이라면 Linux 를 사용해야 합니다.";
	}

	@Override
	public String nombreAnimacionGeckoNoEncontrada() {
		return "GeckoLib 동작을 찾을 수 없음";
	}

	@Override
	public String mensajeAnimacionGeckoNoEncontrada(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "한 모드가 GeckoLib 동작 파일을 적재하지 못했습니다.</b>" + "<p>영향을 받은 파일:</p>" + "<code>" + archivo + "</code>"
				+ "<p>이 오류는 동작 <code>.json</code> 파일이 존재하지 않거나, " + "문법 오류가 있거나 경로가 잘못되었을 때 발생합니다.</p>"
				+ "<p>가능한 원인:</p>" + "<ul>" + "<li>파일이 삭제되었으나 코드에서 여전히 참조되고 있습니다.</li>"
				+ "<li>JSON 파일 내부에 문법 오류가 있습니다.</li>" + "<li>모드 등록부에 정의된 경로가 잘못되었습니다.</li>"
				+ "<li>의존성 충돌 또는 호환되지 않는 판본입니다.</li>" + "</ul>";
	}

	@Override
	public String nombreAnimacionGeckoInexiste() {
		return "GeckoLib 움직임파일을 찾을수 없음";
	}

	@Override
	public String mensajeAnimacionGeckoInexiste(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "한 모드가 GeckoLib 움직임파일을 찾지 못하였습니다.</b>" + "<p>영향을 받은 파일:</p>" + "<code>" + archivo + "</code>"
				+ "<p>이 오류는 GeckoLib 가 지정된 로정에 존재하지 않는 움직임을 적재하려 할 때 발생합니다. "
				+ "적재 오류 (문법) 와 달리, 이 오류는 파일이 물리적으로 없거나 로정이 틀렸음을 나타냅니다.</p>" + "<p>가능한 원인:</p>" + "<ul>"
				+ "<li><code>.json</code> 파일이 삭제되거나 모드의 최종 JAR 에 포함되지 않았습니다.</li>"
				+ "<li>코드에 정의된 로정의 타이포오류 (례: 'animations' 대 'animaciones').</li>"
				+ "<li>대소문자 불일치 (봉사기의 운영체계는 Linux (구분함) 이고 개발은 Windows (구분 안함) 에서 진행됨).</li>"
				+ "<li>모드가 완전히 갱신되지 않았거나 의존관계가 깨졌습니다.</li>" + "</ul>";
	}

	@Override
	public String nombreRegistroDuplicadoObjeto() {
		return "중복등록 충돌";
	}

	@Override
	public String mensajeRegistroDuplicadoObjeto(String mod1, String mod2, String objeto) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지: 설명 텍스트만 오류 색상을 적용
		String mensajeBase = "<span style='color:#" + color + "'>중요 충돌: 개체를 두 번 등록하려 하였습니다. " + "모드 </span>" + mod1
				+ "<span style='color:#" + color + "'> 와 </span>" + mod2 + "<span style='color:#" + color
				+ "'> 가 동일한 개체를 등록하려 하고 있습니다. " + "충돌 개체: </span>" + objeto + "<br><br>";

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "이는 일반적으로 두 개의 서로 다른 모드가 동일한 namespace 에 같은 이름을 가진 개체를 추가하거나, "
				+ "모드 코드 중 하나에 오류가 있을 때 발생합니다.<br><br>" + "<b>권장 해결 방법:</b><br>" + "<ul>"
				+ "<li>한 모드가 다른 모드의 갱신 버전이거나 분기인지 확인하십시오.</li>" + "<li>충돌하는 두 모드 중 하나를 제거해 보십시오.</li>"
				+ "<li>두 모드의 구성 파일을 검토하여 개체의 ID 를 변경할 수 있는지 확인하십시오.</li>" + "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreFalloFabricRenderingAPI() {
		return "Fabric Rendering API 없음";
	}

	@Override
	public String mensajeFalloFabricRenderingAPI() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>한 모드 (일반적으로 Porting Lib 또는 그에 의존하는 모드) 가 </span>"
				+ "Fabric Rendering API<span style='color:#" + color + "'> 를 사용할수 없어 실패하였습니다.</span><br><br>";

		// 복구 지침 (현대 버전에서는 Indium 이 구식이므로 갱신됨)
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>권장 해결 방법:</b><br>"
				+ "메시지는 Indium 설치를 제안하지만, 이 모드는 현대 게임 버전에서 구식이 되었습니다.<br>" + "<ul>"
				+ "<li><b>Sodium</b> 을 <b>0.6.0</b> 또는 그 이상 버전으로 갱신하십시오 (이 버전에는 필요한 지지가 포함됨).</li>"
				+ "<li>아직 설치하지 않았다면 <b>Fabric API</b> 가 설치되여 있는지 확인하십시오.</li>"
				+ "<li>오래된 게임 버전 (1.20.6 이하) 을 사용중이라면 Indium 을 설치하십시오.</li>" + "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreRestriccionesDependenciaNoCumplidas() {
		return "의존관계 제한조건 미충족";
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad, List<String[]> conflictos) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>총 </span>" + cantidad + "<span style='color:#" + color
				+ "'> 개의 충족되지 않은 의존관계 제한조건이 발견되였습니다.</span><br><br>";

		// 충돌 목록 작성
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictos != null && !conflictos.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color).append("'>다음 파일들에서 충돌이 감지되였습니다:</span><br><ul>");
			for (String[] par : conflictos) {
				String dep = par[0]; // 의존관계
				String jar = par[1]; // JAR 파일
				// 변수는 기본 색상, 고정 텍스트는 오류 색상
				listaDetalle.append("<li>").append("<span style='color:#").append(color).append("'>파일: </span>")
						.append(jar).append("<br><span style='color:#").append(color).append("'>필요조건: </span>")
						.append(dep).append("</li>");
			}
			listaDetalle.append("</ul><br>");
		}

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "이는 두 개 이상의 모드가 동일한 내부 라이브러리의 서로 다르고 호환되지 않는 버전을 요구할 때 발생합니다.<br><br>" + "<b>권장 해결 방법:</b><br>"
				+ "<ul>" + "<li>위에 나열된 모드들을 갱신하거나 제거하여 호환성 문제를 해결해 보십시오.</li>"
				+ "<li>호환되는 버전을 찾을수 없다면, 모드 JAR 파일 내부의 <code>mods.toml</code> 파일을 수동으로 편집 (WinRAR 또는 7-Zip 같은 압축프로그램 사용) 하여 버전 제한을 변경하거나 제거할수 있지만, 이는 불안정성을 초래할수 있습니다.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad,
			Map<String, List<String>> conflictosPorMod) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>총 </span>" + cantidad + "<span style='color:#" + color
				+ "'> 개의 충족되지 않은 의존관계 제한조건이 발견되였습니다.</span><br><br>";

		// 모드별 그룹화된 목록 작성
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictosPorMod != null && !conflictosPorMod.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color).append("'>관련된 모드들과 요청된 의존관계들:</span><br><ul>");

			for (Map.Entry<String, List<String>> entry : conflictosPorMod.entrySet()) {
				String archivo = entry.getKey();
				List<String> dependencias = entry.getValue();

				// 모드 이름 (기본 색상)
				listaDetalle.append("<li><b>").append(archivo).append("</b>");

				// 이 모드의 의존관계 목록
				listaDetalle.append("<ul>");
				for (String dep : dependencias) {
					// 의존관계 (기본 색상)
					listaDetalle.append("<li>").append(dep).append("</li>");
				}
				listaDetalle.append("</ul></li>");
			}
			listaDetalle.append("</ul><br>");
		} else {
			listaDetalle.append("<span style='color:#").append(color).append("'>로그에서 특정 파일들을 확정할수 없었습니다.</span><br>");
		}

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "이 오류는 모드들이 서로 호환되지 않는 내부 라이브러리 버전 (JarInJar) 을 포함할 때 발생합니다.<br><br>" + "<b>권장 해결 방법:</b><br>"
				+ "<ul>" + "<li>위 목록을 검토하여 어떤 모드들이 동일한 라이브러리의 다른 버전을 요청하는지 식별하십시오.</li>"
				+ "<li>두 모드 모두를 최신 버전으로 갱신해 보십시오.</li>"
				+ "<li>최후의 수단으로, 압축프로그램 (예: WinRAR) 을 사용하여 모드의 <code>.jar</code> 파일을 열고 <code>META-INF/mods.toml</code> 을 편집하여 의존관계의 버전 범위를 수동으로 수정할수 있지만, 이는 위험하며 모드를 손상시킬수 있습니다.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String nombreNeruinaOcultaAdvertencia() {
		return "Neruina 가 디버그를 방해함";
	}

	@Override
	public String mensajeNeruinaOcultaAdvertencia() {
		String color = Config.obtenerInstancia().obtenerColorAdvertencia();

		// 주요 경고
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>경고:</b> <b>Neruina</b> 모드가 오류를 처리하려다 실패하여 충돌의 진정한 원인을 가리고 있습니다.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Neruina 는 종종 불필요하며 실제로 무엇이 실패하는지 알기 어렵게 만듭니다. 디버그를 위해 제거하는 것이 권장됩니다.</span><br><br>";

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>복구 지침:</b><br>"
				+ "1. **MCForge**: '[nombre_del_mundo]/serverconfig/forge-server.toml' 로 이동하십시오.<br>"
				+ "2. **NeoForge**: 'config/neoforge-server.toml' 로 이동하십시오.<br>"
				+ "   *(참고: 로컬 게임/Singleplayer 에서 세계파일은 'saves' 폴더에 있습니다)*.<br>"
				+ "3. **removeErroringBlockEntities** 와 **removeErroringEntities** 를 **true** 로 변경하십시오.<br><br>"
				+ "<b>기타 옵션:</b><br>" + "- **MCEdit**: 지정된 좌표에서 개체를 수동으로 삭제하는 데 사용하십시오.<br>"
				+ "- 이 오류가 지속된다면, Neruina 가 올바르게 작동하지 않고 단순히 새로운 오류를 생성하고 있을수 있습니다." + "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreApothicAttributeSinDueño() {
		return "Apothic Attributes 오류";
	}

	@Override
	public String mensajeApothicAttributeSinDueño(boolean chestCavityDetectado) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Apothic Attributes</b> 가 충돌을 감지하였습니다: <b>AttributeMap</b> 이 소유자 지정 없이 수정되였습니다.</span><br><br>"
				+ "<span style='color:#" + color + "'>" + "이는 일반적으로 모드가 개체의 속성 (생명력, 피해, 속도 등) 을 부적절한 시점이나 잘못된 방식으로 "
				+ "수정하려 할 때 발생합니다.</span><br><br>";

		// Chest Cavity 에 대한 특정 참고사항
		String notaChestCavity = "";
		if (chestCavityDetectado) {
			notaChestCavity = "<span style='color:#" + color + "'>" + "<b>로그에서 Chest Cavity 모드가 감지되였습니다.</b> "
					+ "이 모드는 개체 속성을 처리하는 방식 때문에 이 특정 오류의 흔한 원인입니다.</span><br><br>";
		}

		// 복구 지침
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>권장 해결 방법:</b><br>" + "<ul>"
				+ "<li>Chest Cavity 가 설치되여 있다면, 원인인지 확인하기 위해 갱신하거나 일시적으로 제거해 보십시오.</li>"
				+ "<li>몹의 속성을 수정하는 다른 모드들이 있는지 검토하고 비활성화하여 테스트해 보십시오.</li>"
				+ "<li><b>Apothic Attributes</b> 의 갱신 버전을 찾아보십시오. 최근 버전에서 수정된 오류일수 있습니다.</li>" + "</ul></span>";

		return mensajeBase + notaChestCavity + instrucciones;
	}

	@Override
	public String nombreErrorPotBlockEntity() {
		return "DecoratedPot 오류 (Cataclysm)";
	}

	@Override
	public String mensajeErrorPotBlockEntity() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>DecoratedPotBlockEntity</b> 와 호환성 오류가 발생하였습니다.</span><br><br>" + "<span style='color:#" + color
				+ "'>" + "이는 <b>L_Enders_Cataclysm</b> 모드의 1.19.2 버전에서 알려진 문제로, "
				+ "게임에서 요구하는 구현이 누락되여 있습니다.</span><br><br>";

		// 해결 방법
		String solucion = "<span style='color:#" + color + "'>" + "<b>권장 해결 방법:</b><br>"
				+ "이 오류를 수정하려면 <b>PotFix (Cataclysm Patch)</b> 모드를 설치하십시오.<br>"
				+ "여기에서 다운로드할수 있습니다: <a href='https://www.curseforge.com/minecraft/mc-mods/potfix-cataclysm-patch'>CurseForge - PotFix</a>"
				+ "</span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorPreloadingTricks() {
		return "Preloading Tricks 오류";
	}

	@Override
	public String mensajeErrorPreloadingTricks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> 에 의해 발생한 충돌이 감지되였습니다.</span><br><br>" + "<span style='color:#" + color
				+ "'>" + "오류 <i>ClassCastException: String cannot be cast to ModuleDescriptor</i> "
				+ "는 모드가 Java 모듈 체계의 류들을 올바르지 않게 조작하고 있음을 나타냅니다.</span><br><br>";

		// 설명과 해결 방법
		String explicacion = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> 는 주로 <b>개발자</b> 를 위해 설계된 모드입니다. "
				+ "이 모드는 게임 적재의 매우 초기 단계에서 류 수정 작업 (mixins) 을 수행하므로, "
				+ "다른 상호작용이 있을 경우 안정성을 쉽게 깨뜨릴수 있습니다.</span><br><br>" + "<span style='color:#" + color
				+ "'><b>권장 해결 방법:</b><br>" + "<ul>"
				+ "<li><b>Preloading Tricks</b> 모드를 제거하십시오. 일반적으로 공용 봉사기나 안정된 팩에서 플레이할 때 필요하지 않습니다.</li>"
				+ "<li>개발자로서 테스트가 필요하다면 환경 구성을 검토하십시오.</li>" + "</ul></span>";

		return mensajeBase + explicacion;
	}

	@Override
	public String nombreErrorSimpleRadioLexiconfig() {
		return "Simple Radio / Lexiconfig 호환성 문제";
	}

	@Override
	public String mensajeErrorSimpleRadioLexiconfig() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Simple Radio</b> 와 <b>Lexiconfig</b> 사이에 충돌이 감지되였습니다.</span><br><br>" + "<span style='color:#"
				+ color + "'>"
				+ "'shelveLexicons' 처리 과정에서 오류가 발생하였으며, 이는 두 라이브러리 사이에 이진 호환성 문제가 있음을 나타냅니다.</span><br><br>";

		// 특정 해결 방법
		String solucion = "<span style='color:#" + color + "'>" + "<b>알려진 원인:</b><br>"
				+ "Simple Radio 는 일반적으로 이전 버전의 Lexiconfig 을 위해 설계되였으나, 현재 더 최신 버전이 설치되여 있습니다.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>권장 해결 방법:</b><br>" + "<ul>"
				+ "<li><b>Lexiconfig</b> 의 이전 버전을 사용해 보십시오.</li>"
				+ "<li>버전 <b>1.3.11</b> 또는 그 이전 버전을 시험해 보는 것이 권장되며, 이들은 일반적으로 Simple Radio 와 호환됩니다.</li>"
				+ "<li>문제가 지속된다면 Simple Radio 의 갱신 버전이 있는지 확인하십시오.</li>" + "</ul></span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorMobAITweaks() {
		return "Mob AI Tweaks 오류";
	}

	@Override
	public String mensajeErrorMobAITweaks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// 주요 메시지
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Mob AI Tweaks</b> 와 관련된 오류가 감지되였습니다.</span><br><br>" + "<span style='color:#" + color + "'>"
				+ "오류는 Mixin (<code>$mob-ai-tweaks$onSpawned</code>) 에서 발생하며, "
				+ "개체가 생성 (spawnea) 될 때 개입합니다. 이는 일반적으로 몹의 생성 행위를 " + "수정하는 다른 모드와의 충돌을 나타냅니다.</span><br><br>";

		// 해결 방법
		String solucion = "<span style='color:#" + color + "'><b>권장 해결 방법:</b><br>" + "<ul>"
				+ "<li>불안정성이 사라지는지 확인하기 위해 <b>Mob AI Tweaks</b> 를 제거해 보십시오.</li>" + "</ul></span>";

		return mensajeBase + solucion;
	}

	public String nombre_verificacion_gpu() {
		return "GPU 검증 (OpenGL / GPU 선택)";
	}

	public String desactivar_parche_gpu() {
		return "GPU 검증 비활성화";
	}

	// ==================== CRASH ====================

	public String gpu_crash_posible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>GPU 검증기가 게임 종료를 일으켰을 가능성이 있습니다.</b>";
	}

	public String gpu_crash_causas() {
		return "검증이 시작되였으나 완료되지 않았습니다. 이는 일반적으로 OpenGL 또는 그래픽스 드라이버의 고장을 나타냅니다.<br><br>" + "가능한 원인:<br>"
				+ "- 오래되거나 불안정한 드라이버<br>" + "- OpenGL 관련 문제<br>" + "- 오래된 GPU 또는 혼합 구성";
	}

	public String gpu_crash_recomendaciones() {
		return "권장 사항:<br>" + "- GPU 드라이버 갱신<br>" + "- 전용 GPU 사용 강제<br>" + "- 원격 또는 가상화 환경 피하기";
	}

	// ==================== NO ÓPTIMA ====================

	public String gpu_no_optima() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>게임이 사용 가능한 최적의 GPU 를 사용하고 있지 않습니다.</b>";
	}

	public String gpu_no_optima_detalles() {
		return "이는 성능 저하 (낮은 FPS) 를 초래할수 있지만, 일반적으로 단독으로 충돌을 일으키지는 않습니다.";
	}

	public String gpu_recomendaciones_rendimiento() {
		return "권장 사항:<br>" + "- 제어판에서 전용 GPU 사용 강제<br>" + "- Java/Minecraft 를 고성능 모드로 구성";
	}

	// ==================== GENERALES ====================

	public String gpu_nota_precision() {
		return "<b>참고:</b> 이 탐지 체계는 100% 정확하지 않습니다.";
	}

	public String gpu_consumo_energia() {
		return "더 강력한 GPU 는 더 많은 전력을 소비하며 랩톱에서 배터리 지속 시간을 단축시킬수 있습니다.";
	}

	public String gpu_parche_info() {
		return "빠른 해결 단추를 사용하여 이 검증을 비활성화할수 있습니다.";
	}

	@Override
	public String nombreVerificacionRaptorLake() {
		return "Intel 13/14 세대 CPU 안정성 경고";
	}

	@Override
	public String advertenciaRaptorLakeTitulo() {
		return "Intel Raptor Lake 처리기에서 불안정성 가능성";
	}

	@Override
	public String advertenciaRaptorLakeDetalle(String cpu, String microcode, String targetMicrocode) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "처리기 " + cpu + " 이 (가) 마이크로코드 "
				+ microcode + " 로 감지되였습니다." + "</b> " + "Intel 13 세대 및 14 세대 처리기들은 과다한 전압 요청으로 인한 불안정성 문제를 겪었으며，"
				+ "이는 처리기의 수명을 단축시킬수 있습니다.<br><br>" + "마이크로코드 또는 메인보드의 BIOS 를 마이크로코드 <b>" + targetMicrocode
				+ "</b> 이상이 포함된 버전으로 갱신하는 것이 권장됩니다. " + "<b>경고:</b> BIOS 갱신은 올바르게 수행되지 않을 경우 위험을 동반합니다.<br><br>"
				+ "<i>참고: 이는 현재 충돌의 원인이 아닐 가능성이 매우 높으며，단순히 하드웨어 건강 상태에 대한 정보성 알림입니다.</i>";
	}

	@Override
	public String desactivarVerificacionRaptorLake() {
		return "이것에 대해 다시 알려주지 마십시오";
	}

	@Override
	public String verArticuloRaptorLake(String fuente) {
		return fuente + " 에서 기사 읽기";
	}

	@Override
	public String tituloMixins() {
		return "Mixins 탐색기";
	}

	@Override
	public String mixinsBotonLateral() {
		return "Mixins";
	}

	@Override
	public String mixinsRaiz() {
		return "발견된 Mixins";
	}

	@Override
	public String mixinsTodosLosMods() {
		return "전부";
	}

	@Override
	public String mixinsModConMixin() {
		return "mixins 를 포함한 모드";
	}

	@Override
	public String mixinsTooltipCombo() {
		return "mixins 를 포함한 모드로 필터링";
	}

	@Override
	public String mixinsRecargar() {
		return "다시 적재";
	}

	@Override
	public String mixinsDescompilarSeleccion() {
		return "선택항목 역컴파일";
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
		return "방법의 Targets";
	}

	@Override
	public String mixinsMetodos() {
		return "방법들";
	}

	@Override
	public String mixinsCampos() {
		return "란들";
	}

	@Override
	public String mixinsCantidad() {
		return "Mixins 수량";
	}

	@Override
	public String mixinsDetalleMixin() {
		return "Mixin 상세";
	}

	@Override
	public String mixinsDetalleTarget() {
		return "Target 상세";
	}

	@Override
	public String mixinsDetalleMetodo() {
		return "Mixin 방법 상세";
	}

	@Override
	public String mixinsDetalleCampo() {
		return "Mixin 란 상세";
	}

	@Override
	public String mixinsDetalleConflicto() {
		return "충돌 상세";
	}

	@Override
	public String mixinsBuscarConflictos() {
		return "가능한 충돌 검색";
	}

	@Override
	public String mixinsResultadosConflictos() {
		return "충돌 결과";
	}

	@Override
	public String mixinsConflictosPosibles() {
		return "가능한 충돌";
	}

	@Override
	public String mixinsErrorDescompilar() {
		return "역컴파일 오류";
	}

	@Override
	public String mixinsColorPanel() {
		return "Mixins 패널 색";
	}

	@Override
	public String mixinsColorTexto() {
		return "Mixins 텍스트 색";
	}

	@Override
	public String mixinsColorTextoSuave() {
		return "Mixins 보조 텍스트 색";
	}

	@Override
	public String mixinsAyudaUso1() {
		return "이 도구는 SpongePowered 의 mixins 를 포함한 모드들을 보여주며 그들의 류, targets, 방법들과 란들을 검사할수 있게 합니다.";
	}

	@Override
	public String mixinsAyudaUso2() {
		return "상부 선택기를 리용하여 특정 모드를 필터링하거나 mixins 를 포함한 모든 모드들을 보여주십시오.";
	}

	@Override
	public String mixinsAyudaUso3() {
		return "트리를 확장하여 각 mixin, 목표 류들, 주석이 달린 방법들과 shadow 란들을 보십시오.";
	}

	@Override
	public String mixinsAyudaUso4() {
		return "모드, mixin, target, 방법 또는 란에서 오른쪽 클릭하여 다른 mixins 와의 가능한 충돌들을 검색하십시오.";
	}

	@Override
	public String mixinsAyudaUso5() {
		return "관련 코드를 검사하기 위해 현재 선택항목이나 충돌 결과를 역컴파일할수 있습니다.";
	}

	@Override
	public String mixinsColorComboFondo() {
		return "모드 선택기 배경색";
	}

	@Override
	public String mixinsColorAreaContenidoFondo() {
		return "상세 패널 배경색";
	}

	@Override
	public String mixinsColorSeleccionTexto() {
		return "텍스트 선택 색";
	}

	@Override
	public String mixinsColorSeleccionTextoActivo() {
		return "선택된 텍스트 색";
	}

	@Override
	public String mixinsColorAyudaTexto() {
		return "도움말 텍스트 색";
	}

	@Override
	public String mixinsColorArbolFondo() {
		return "트리 배경색";
	}

	@Override
	public String mixinsColorRendererSeleccionTexto() {
		return "트리에서 선택된 텍스트 색";
	}

	@Override
	public String mixinsColorRendererSeleccionFondo() {
		return "트리에서 선택된 배경 색";
	}

	@Override
	public String mixinsColorRendererBordeSeleccion() {
		return "트리에서 선택된 테두리 색";
	}

	@Override
	public String depmapTitulo() {
		return "의존관계 지도";
	}

	@Override
	public String depmapBotonLateral() {
		return "DepMap";
	}

	@Override
	public String depmapPestanaMapa() {
		return "지도";
	}

	@Override
	public String depmapPestanaDependientes() {
		return "의존자들";
	}

	@Override
	public String depmapRecargar() {
		return "다시 적재";
	}

	@Override
	public String depmapDescompilarSeleccion() {
		return "선택항목 역컴파일";
	}

	@Override
	public String depmapVerReferencias() {
		return "참조 보기";
	}

	@Override
	public String depmapDependencias() {
		return "의존관계들";
	}

	@Override
	public String depmapDependientes() {
		return "의존자들";
	}

	@Override
	public String depmapDependiente() {
		return "의존자";
	}

	@Override
	public String depmapSinDependencias() {
		return "의존자 없음";
	}

	@Override
	public String depmapSeleccionarMod() {
		return "모드 선택";
	}

	@Override
	public String depmapSeleccionarModBase() {
		return "기본 모드";
	}

	@Override
	public String depmapSeleccionarDependiente() {
		return "의존 모드";
	}

	@Override
	public String depmapSeleccionarPaquete() {
		return "꾸러미";
	}

	@Override
	public String depmapComprobarNoAlineadas() {
		return "정렬되지 않음 확인";
	}

	@Override
	public String depmapResultadoNoAlineadas() {
		return "정렬되지 않은 의존관계 결과";
	}

	@Override
	public String depmapClaseInexistente() {
		return "존재하지 않는 류";
	}

	@Override
	public String depmapClaseReferenciada() {
		return "참조된 류";
	}

	@Override
	public String depmapOrigen() {
		return "원천";
	}

	@Override
	public String depmapDestino() {
		return "목적지";
	}

	@Override
	public String depmapDependenciaDetalle() {
		return "의존관계 상세";
	}

	@Override
	public String depmapReferenciaDetalle() {
		return "참조 상세";
	}

	@Override
	public String depmapMetodoOrigen() {
		return "원천 방법";
	}

	@Override
	public String depmapModBase() {
		return "기본 모드";
	}

	@Override
	public String depmapTodos() {
		return "전부";
	}

	@Override
	public String depmapSeleccioneUnMod() {
		return "모드를 선택하십시오";
	}

	@Override
	public String depmapSeleccioneParametrosNoAlineadas() {
		return "기본 모드, 의존 모드, 그리고 꾸러미를 선택하십시오";
	}

	@Override
	public String depmapSeleccioneClaseParaDescompilar() {
		return "역컴파일할 참조나 발견항목을 선택하십시오";
	}

	@Override
	public String depmapErrorDescompilar() {
		return "역컴파일 오류";
	}

	@Override
	public String depmapAyuda1() {
		return "이 도구는 모드들 사이의 류 참조를 리용하여 의존관계 지도를 작성합니다.";
	}

	@Override
	public String depmapAyuda2() {
		return "지도 탭은 각 모드를 그것이 사용하는 의존관계들과 연결한 거품 그래프를 보여줍니다.";
	}

	@Override
	public String depmapAyuda3() {
		return "의존자들 탭은 의존자가 가장 많은 모드부터 없는 모드까지 순서대로 나열합니다.";
	}

	@Override
	public String depmapAyuda4() {
		return "모드와 그 의존관계들 사이의 구체적인 참조들을 검사하고 관련 류들을 역컴파일할수 있습니다.";
	}

	@Override
	public String depmapAyuda5() {
		return "정렬되지 않은 의존관계 확인은 기본 모드의 꾸러미나 하위 꾸러미 안에 존재하지 않는 류들에 대한 참조들을 찾습니다.";
	}

	@Override
	public String depmapColorPanel() {
		return "판넬 색";
	}

	@Override
	public String depmapColorTexto() {
		return "주요 텍스트 색";
	}

	@Override
	public String depmapColorTextoSecundario() {
		return "보조 텍스트 색";
	}

	@Override
	public String depmapColorAyudaTexto() {
		return "도움말 텍스트 색";
	}

	@Override
	public String depmapColorGrafoFondo() {
		return "그래프 배경색";
	}

	@Override
	public String depmapColorListaFondo() {
		return "목록 배경색";
	}

	@Override
	public String depmapColorArbolFondo() {
		return "트리 배경색";
	}

	@Override
	public String depmapColorNodo() {
		return "그래프 마디 색";
	}

	@Override
	public String depmapColorEnlace() {
		return "그래프 링크 색";
	}

	@Override
	public String depmapColorSeleccion() {
		return "선택 색";
	}

	@Override
	public String depmapColorSeleccionTexto() {
		return "선택된 텍스트 색";
	}

	@Override
	public String nombreProblemaAzureLibAnimaciones() {
		return "AzureLib 부가기능 문제";
	}

	@Override
	public String mensajeProblemaAzureLibAnimaciones() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "움직임을 적재하는 동안 AzureLib 오류가 감지되였습니다.</b>" + "<p>게임이 형식이 잘못된 움직임 JSON 파일을 발견하였습니다.</p>"
				+ "<p>이 문제는 일반적으로 <b>AzureLib</b> 를 사용하는 모드나 부가기능 중 하나에 의해 발생합니다.</p>" + "<p><b>권장 사항:</b></p>" + "<ul>"
				+ "<li>측면바의 <b>DepMap</b> 을 리용하여 AzureLib 에 의존하는 모든 부가기능들을 찾으십시오.</li>"
				+ "<li>오류를 일으키는 것을 찾을 때까지 그 부가기능들 중 일부 없이 게임을 시작해 보십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaDecocraftNatureEssentialPartnerMod() {
		return "Decocraft Nature 문제";
	}

	@Override
	public String mensajeProblemaDecocraftNatureEssentialPartnerMod() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Decocraft Nature 에 의해 발생한 문제가 감지되였습니다.</b>" + "<p>오류는 mixin 구성 "
				+ "<code>com/razz/essentialpartnermod/mixins.json</code> 을 초기화할 때 발생합니다.</p>"
				+ "<p>이 문제는 모드의 JAR 파일을 편집하여 수정할수 있습니다.</p>" + "<p><b>단계:</b></p>" + "<ul>"
				+ "<li>File Roller, Ark, WinRAR, 7-Zip 또는 WinZip 같은 압축프로그램으로 JAR 파일을 여십시오.</li>"
				+ "<li><code>META-INF/MANIFEST.MF</code> 로 들어가십시오.</li>" + "<li>이 줄을 삭제하십시오:</li>" + "</ul>"
				+ "<code>MixinConfigs: com/razz/essentialpartnermod/mixins.json</code>"
				+ "<p><b>중요:</b> 파일 끝에 있는 유일한 빈 줄은 보존하십시오.</p>";
	}

	@Override
	public String mensajeTetraDeserializadorModeloEstatico() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Tetra 또는 그 부속 확장 기능에서 오류가 발견되었습니다.</b>"
				+ "<p>기록 로그는 <b>Tetra</b> 또는 그 확장 기능 중 하나가 사용하는 모형 유형에 대한 역직렬화기(deserializer)를 찾지 못했음을 나타냅니다.</p>"
				+ "<p><b>권장 조치 단계:</b></p>" + "<ul>" + "<li>먼저, <b>Tetra의 확장 기능</b>들을 제거하거나 비활성화한 후 다시 시도하십시오.</li>"
				+ "<li>오류가 계속되면 <b>Tetra</b> 자체도 제거해 보십시오.</li>"
				+ "<li><b>DepMap</b>에서 Tetra와 관련된 확장 기능을 찾아볼 수 있으나, 항상 그곳에 표시되지는 않을 수 있습니다.</li>" + "</ul>"
				+ "<p>경우에 따라 문제는 확장 기능에서 비롯되지만, 다른 경우에는 <b>Tetra</b> 자체에서 원인이 발생하기도 합니다.</p>";
	}

	@Override
	public String nombreTetraDeserializadorModeloEstatico() {
		return "Tetra 모형 역직렬화 오류";
	}

	@Override
	public String mensajeSimpleEmotesSetupAnimTail() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Simple Emotes에서 오류가 발견되었습니다.</b>"
				+ "<p>기록 로그에는 문자열 <b>$simpleemotes$setupAnimTAIL</b>이 포함되어 있으며, 이는 직접적으로 <b>Simple Emotes</b> 수정(mod)을 가리킵니다.</p>"
				+ "<p><b>권장 조치:</b></p>" + "<ul>" + "<li><b>Simple Emotes</b>를 제거하거나 비활성화한 후 다시 시도하십시오.</li>"
				+ "<li>플레이어 또는 모형의 애니메이션을 변경하는 수정을 사용하는 경우, <b>Simple Emotes</b>와의 잠재적 불호환성을 검토하십시오.</li>"
				+ "<li><b>Simple Emotes</b>와 애니메이션 관련 모든 수정을 호환되는 버전으로 업데이트하십시오.</li>" + "</ul>"
				+ "<p>이 오류는 일반적으로 <b>Simple Emotes</b>가 고장에 직접적으로 관여했음을 나타냅니다.</p>";
	}

	@Override
	public String nombreSimpleEmotesSetupAnimTail() {
		return "Simple Emotes 오류";
	}

	@Override
	public String mensajeAdvertenciaSKLauncher() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "SKLauncher에 대한 경고.</b>"
				+ "<p>지난 몇 달 동안 <b>SKLauncher</b>와 관련된 여러 건의 <b>데이터 손상</b> 및 기타 문제들이 관찰되었습니다.</p>"
				+ "<p>이것이 SKLauncher가 항상 오류의 원인임을 의미하는 것은 아니지만, 문제 발생에 기여할 수 있습니다.</p>" + "<p><b>잠재적 손상의 징후:</b></p>"
				+ "<ul>" + "<li>게임이 시작 단계에서 매우 일찍 종료됩니다.</li>" + "<li><b>어떤 수정(mod)도 설치되지 않은 상태</b>에서도 게임이 충돌합니다.</li>"
				+ "</ul>" + "<p>이러한 경우 중 하나가 발생하면, 문제가 해결되는지 확인하기 위해 <b>다른 실행기(launcher)</b>를 사용해 보십시오.</p>"
				+ "<p>추천되는 실행기 목록은 다음을 참조하십시오:</p>"
				+ "<p><a href='https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/docs/ingles/minecraft/Launchers.md'>실행기 문서 보기</a></p>";
	}

	@Override
	public String nombreAdvertenciaSKLauncher() {
		return "경고: SKLauncher와 관련된 잠재적 문제";
	}

	@Override
	public String guardTitulo() {
		return "CD Guard";
	}

	@Override
	public String guardBotonLateral() {
		return "경비";
	}

	@Override
	public String guardEscanearTodo() {
		return "서버 및 악성코드 검사";
	}

	@Override
	public String guardEscanearServidores() {
		return "서버 검색";
	}

	@Override
	public String guardEscanearMalware() {
		return "악성코드 검색";
	}

	@Override
	public String guardTablaServidores() {
		return "문제 있는 서버";
	}

	@Override
	public String guardTablaMalware() {
		return "악성코드 발견 사항";
	}

	@Override
	public String guardColServidor() {
		return "서버";
	}

	@Override
	public String guardColDefinicion() {
		return "정의";
	}

	@Override
	public String guardColMensaje() {
		return "메시지";
	}

	@Override
	public String guardColUbicacion() {
		return "위치";
	}

	@Override
	public String guardColClase() {
		return "클래스";
	}

	@Override
	public String guardColCfr() {
		return "CFR";
	}

	@Override
	public String guardCfr() {
		return "역컴파일";
	}

	@Override
	public String guardCfrTitulo() {
		return "역컴파일된 코드";
	}

	@Override
	public String guardDescripcion1() {
		return "이 도구는 수정(mods)에서 문제 있는 서버와 잠재적인 악성코드를 검색할 수 있게 합니다.";
	}

	@Override
	public String guardDescripcion2() {
		return "다른 정의나 악성코드 검사기가 공격적인 경우, 특히 잘못된 양성 반응이 있을 수 있습니다.";
	}

	@Override
	public String guardDescripcion3() {
		return "서버 검사는 외부 정의를 사용합니다. 다운로드하지 않은 경우, 먼저 다운로드해야 합니다.";
	}

	@Override
	public String guardDescripcion4() {
		return "이미 로컬 정의가 있는 경우, 도구는 이를 재사용할지 아니면 업데이트할지 결정하도록 허용합니다.";
	}

	@Override
	public String guardDescripcion5() {
		return "악성코드 표에서 클래스를 사용할 수 있는 경우, CFR을 사용하여 역컴파일하고 검사할 수 있습니다.";
	}

	@Override
	public String guardEstadoEscaneandoTodo() {
		return "서버 및 악성코드 검사 중...";
	}

	@Override
	public String guardEstadoEscaneandoServidores() {
		return "문제 있는 서버 검색 중...";
	}

	@Override
	public String guardEstadoEscaneandoMalware() {
		return "악성코드 검색 중...";
	}

	@Override
	public String guardEstadoListo() {
		return "준비 완료";
	}

	@Override
	public String guardDefsNoEncontradasTitulo() {
		return "정의를 찾을 수 없음";
	}

	@Override
	public String guardDefsNoEncontradasMensaje() {
		return "서버 정의를 찾을 수 없습니다. 지금 다운로드하시겠습니까?";
	}

	@Override
	public String guardDefsDescargar() {
		return "다운로드";
	}

	@Override
	public String guardDefsCancelar() {
		return "취소";
	}

	@Override
	public String guardDefsActualizarTitulo() {
		return "서버 정의";
	}

	@Override
	public String guardDefsActualizarMensaje() {
		return "로컬 정의가 이미 존재합니다. 그대로 사용하시겠습니까, 아니면 업데이트하시겠습니까?";
	}

	@Override
	public String guardDefsUsarLocales() {
		return "로컬 사용";
	}

	@Override
	public String guardDefsActualizar() {
		return "업데이트";
	}

	@Override
	public String guardFuenteDefinicionesTLauncher() {
		return "TLauncher 목록";
	}

	@Override
	public String guardErrorDescompilar() {
		return "역컴파일 오류";
	}

	@Override
	public String guardColorPanel() {
		return "판넬 색상";
	}

	@Override
	public String guardColorTexto() {
		return "텍스트 색상";
	}

	@Override
	public String guardColorTextoSecundario() {
		return "보조 텍스트 색상";
	}

	@Override
	public String guardColorTabla() {
		return "표 색상";
	}

	@Override
	public String guardColorSeleccion() {
		return "선택 색상";
	}

	@Override
	public String guardColorSeleccionTexto() {
		return "선택된 텍스트 색상";
	}

	@Override
	public String texto_de_boton_compartir_instancia_modpack() {
		return "인스턴스/수정 팩 공유";
	}

	@Override
	public String popup_compartir_instancia_modpack() {
		return "인스턴스 또는 수정 팩을 공유하는 기능은 아직 구현되지 않았습니다.";
	}

	@Override
	public String colorBotonCompartirVerdeOscuro() {
		return "주요 공유 단추 색상";
	}

	@Override
	public String colorBotonCompartirVerdeClaro() {
		return "링크 공유 단추 색상";
	}

	@Override
	public String colorTextoBotonesCompartir() {
		return "공유 단추 텍스트 색상";
	}

	@Override
	public String compartirInstanciaTitulo() {
		return "인스턴스 공유";
	}

	@Override
	public String compartirInstanciaBotonLateral() {
		return "인스턴스 공유";
	}

	@Override
	public String compartirInstanciaFormato() {
		return "형식";
	}

	@Override
	public String compartirInstanciaServicio() {
		return "업로드 서비스";
	}

	@Override
	public String compartirInstanciaBotonCompartir() {
		return "압축 및 공유";
	}

	@Override
	public String compartirInstanciaBotonRefrescar() {
		return "새로 고침";
	}

	@Override
	public String compartirInstanciaEstadoListo() {
		return "준비 완료";
	}

	@Override
	public String compartirInstanciaEstadoEmpaquetando() {
		return "선택 항목 압축 중...";
	}

	@Override
	public String compartirInstanciaEstadoSubiendo() {
		return "파일 업로드 중...";
	}

	@Override
	public String compartirInstanciaEstadoError() {
		return "오류";
	}

	@Override
	public String compartirInstanciaCodigo() {
		return "코드";
	}

	@Override
	public String compartirInstanciaEnlace() {
		return "링크";
	}

	@Override
	public String compartirInstanciaMantenerAbierto() {
		return "전송이 계속 가능하도록 응용 프로그램을 열어두어야 합니다.";
	}

	@Override
	public String compartirInstanciaSinSeleccion() {
		return "선택된 폴더나 파일이 없습니다.";
	}

	@Override
	public String compartirInstanciaFormatoNoSoportado() {
		return "해당 형식은 아직 지원되지 않습니다.";
	}

	@Override
	public String compartirInstanciaServicioNoDisponible() {
		return "선택한 서비스를 사용할 수 없습니다.";
	}

	@Override
	public String compartirInstanciaSubidaCompleta() {
		return "전송이 성공적으로 시작되었습니다.";
	}

	@Override
	public String compartirInstanciaErrorSubir() {
		return "선택한 파일을 업로드할 수 없습니다.";
	}

	@Override
	public String compartirInstanciaColorPanel() {
		return "판넬 색상";
	}

	@Override
	public String compartirInstanciaColorTexto() {
		return "텍스트 색상";
	}

	@Override
	public String compartirInstanciaPolitica1() {
		return "권장 유형: mods, configs, saves, worlds, datapacks, 리소스 팩 및 옵션 파일. 불필요한 개인 자료는 포함하지 마십시오.";
	}

	@Override
	public String compartirInstanciaPolitica2() {
		return "확장 기능은 자체 업로드 서비스를 추가할 수 있습니다. 기본 제공되는 서비스는 여기에 표시되어야 합니다.";
	}

	@Override
	public String compartirInstanciaPolitica3() {
		return "wormhole.app: 일반 업로드는 최대 5 GiB까지 가능; 5~10 GiB는 송신자를 열어두어야 합니다. 현재 프로젝트 구현에서는 실제 통합이 아직 보류 상태입니다.";
	}

	@Override
	public String compartirInstanciaPolitica4() {
		return "limewire.com: 임시 보관을 목적으로 하는 서비스입니다. 이 구현에서는 아직 지원되지 않습니다.";
	}

	@Override
	public String compartirInstanciaPolitica5() {
		return "bittorrent: 중앙 호스팅 없이 직접 P2P 배포이므로 가장 안전한 모드입니다. 이 구현에서는 아직 지원되지 않습니다.";
	}

	@Override
	public String compartirInstanciaPolitica6() {
		return "기술 지원을 용이하게 하기 위해 기본적으로 인스턴스의 가장 일반적인 폴더와 파일이 선택됩니다.";
	}

	@Override
	public String compartirInstanciaPolitica7() {
		return Statics.nombre_cd.obtener() + "의 내부 폴더를 포함하면 구성, 로그 및 보조 데이터도 함께 전송되므로 필요하지 않으면 선택을 해제할 수 있습니다.";
	}

	@Override
	public String malware_fracturiser_detectado() {
		return "잠재적 Fracturiser가 감지되었습니다. 증거:";
	}

	@Override
	public String malware_info_stealer_detectado() {
		return "잠재적 정보 탈취자가 감지되었습니다. 증거:";
	}

	@Override
	public String malware_evidencia_clase_sospechosa() {
		return "의심스러운 클래스:";
	}

	@Override
	public String malware_evidencia_archivo_sospechoso() {
		return "의심스러운 파일:";
	}

	@Override
	public String malware_brightsdk_detectado() {
		return "잠재적 Bright SDK가 감지되었습니다. 증거:";
	}

	@Override
	public String malware_evidencia_paquete_sospechoso() {
		return "의심스러운 패키지:";
	}

	@Override
	public String docsTituloVentana() {
		return "문서 열람기";
	}

	@Override
	public String docsAyudaDeUso() {
		return "<b>이 열람기 사용법</b><br>" + "하단에서 언어를 선택하여 해당 언어로 된 이용 가능한 문서를 보십시오.<br>"
				+ "왼쪽 판넬에서 폴더와 문서를 탐색할 수 있습니다.<br>" + "문서를 클릭하면 내용이 오른쪽에 표시됩니다.<br>"
				+ "<b>docs://</b> 프로토콜을 사용하는 내부 링크는 이 열람기 내에서 다른 문서를 엽니다.";
	}

	@Override
	public String docsArbolTitulo() {
		return "문서";
	}

	@Override
	public String docsVisorTitulo() {
		return "내용";
	}

	@Override
	public String docsNoHayDocumentos() {
		return "이 언어에 대한 문서가 없습니다.";
	}

	@Override
	public String docsNoHayMarkdown() {
		return "이 언어에서 Markdown 파일을 찾을 수 없습니다.";
	}

	@Override
	public String docsDocumentoNoEncontrado() {
		return "요청한 문서를 찾을 수 없습니다.";
	}

	@Override
	public String docsErrorAlAbrirDocumento() {
		return "문서를 여는 중 오류 발생:";
	}

	@Override
	public String docsCargando() {
		return "문서 로딩 중...";
	}

	@Override
	public String docsImagenNoDisponible() {
		return "삽화를 사용할 수 없음";
	}

	@Override
	public String colorPanelSecundario() {
		return "보조 판넬 색상";
	}

	@Override
	public String colorTextoSuave() {
		return "부드러운 텍스트 색상";
	}

	@Override
	public String colorSeleccion() {
		return "선택 색상";
	}

	@Override
	public String colorFondoDocumento() {
		return "문서 배경 색상";
	}

	@Override
	public String iaTituloVentana() {
		return "인공 지능";
	}

	@Override
	public String iaTituloPrincipal() {
		return "인공 지능 분석";
	}

	@Override
	public String iaDescripcionTitulo() {
		return "충돌 분석 대리자";
	}

	@Override
	public String iaDescripcionCuerpo() {
		return "이 도구는 Minecraft와 관련된 충돌, 오류 및 기록을 분석하는 데 도움을 줄 수 있는 외부 대리자를 엽니다.";
	}

	@Override
	public String iaDescripcionUso() {
		return "이 시스템을 사용하려면 링크를 열고 Baidu 계정으로 로그인한 후 대리자를 사용하여 충돌 보고서나 기록을 검토하십시오.";
	}

	@Override
	public String iaAvisoCuentaBaidu() {
		return "대리자에 접근하려면 Baidu 계정이 필요합니다.";
	}

	@Override
	public String iaCopiarEnlace() {
		return "링크 복사";
	}

	@Override
	public String iaAbrirEnlace() {
		return "링크 열기";
	}

	@Override
	public String iaImagenNoDisponible() {
		return "이미지를 사용할 수 없음";
	}

	@Override
	public String mensajeOculusIrisUnknownShaderVariable() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Oculus 또는 Iris와 관련된 쉐이더 오류가 발견되였습니다.</b>"
				+ "<p>로그파일에는 <b>kroppeb.stareval.resolver.ExpressionResolver.resolveExpressionInternal</b> "
				+ "및 <b>java.lang.RuntimeException: Unknown variable:</b>이 포함되여있습니다.</p>"
				+ "<p>이러한 조합은 일반적으로 쉐이더 내부의 변수를 평가하는 과정에서 문제가 발생했음을 나타내며，"
				+ "이는 주로 <b>Oculus</b>, <b>Iris</b> 또는 사용 중인 <b>쉐이더 팩</b>과 관련이 있습니다.</p>" + "<p><b>권장되는 시험 순서：</b></p>"
				+ "<ul>" + "<li>먼저，<b>쉐이더를 활성화하지 않고</b> 게임을 시작하십시오.</li>"
				+ "<li>문제가 계속되면 <b>Oculus 또는 Iris 없이</b> 시작해 보십시오.</li>"
				+ "<li><b>Oculus/Iris</b>, <b>쉐이더 팩</b> 및 관련 그래픽 모드를 최신 버전으로 갱신하십시오.</li>"
				+ "<li>다른 렌더링 또는 그래픽 모드를 사용하는 경우 상호 간 호환성 문제를 검토하십시오.</li>" + "</ul>"
				+ "<p>실제로 이 장애는 주로 <b>쉐이더 팩</b> 또는 그것이 <b>Oculus/Iris</b>와 상호 작용하는 과정에서 발생합니다.</p>";
	}

	@Override
	public String nombreOculusIrisUnknownShaderVariable() {
		return "Oculus/Iris 관련 쉐이더 오류 가능성";
	}

	@Override
	public String mensajeItemNoExiste(String itemFaltante, String namespace) {
		String itemHtml = itemFaltante == null || itemFaltante.isEmpty() ? "(알 수 없음)" : itemFaltante;
		String namespaceHtml = namespace == null || namespace.isEmpty() ? "(알 수 없음)" : namespace;

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "존재하지 않는 항목을 사용하려고 했습니다.</b>" + "<p>기록에는 <b>Item: " + itemHtml
				+ " does not exist</b> 줄이 포함되어 있습니다.</p>" + "<p>이는 일반적으로 일부 <b>데이터팩</b>, <b>모드</b> 또는 <b>설정</b>이 "
				+ "게임에 없는 항목을 참조하고 있음을 의미합니다.</p>" + "<p><b>확인할 사항：</b></p>" + "<ul>" + "<li>항목 <b>" + itemHtml
				+ "</b>을 제공해야 하는 모드가 설치되어 있는지 확인하십시오.</li>" + "<li>설치되어 있다면 <b>잘못된 버전</b>이거나 항목이 변경되거나 삭제되었을 수 있으며，"
				+ "모드에 문제가 있어 제거하는 것이 좋을 수 있습니다.</li>" + "<li>해당 모드가 없다면 <b>설치</b>해 보십시오.</li>" + "</ul>"
				+ "<p><b>어떤 모드나 데이터팩이 해당 항목을 요청하는지 알아내는 방법：</b></p>" + "<ul>"
				+ "<li>측면 바에서 <b>grepr</b> 유틸리티를 사용하십시오.</li>" + "<li>폴더를 선택하지 <b>마십시오</b>.</li>"
				+ "<li><b>search in archives</b> 옵션을 활성화하십시오.</li>"
				+ "<li>검색 텍스트에 <b>namespace</b>，즉 콜론 앞의 부분을 입력하십시오： " + "<b>" + namespaceHtml + "</b>.</li>" + "</ul>"
				+ "<p>이는 일반적으로 잘못된 참조를 수행하는 파일，모드 또는 데이터팩을 찾는 데 도움이 됩니다.</p>";
	}

	@Override
	public String nombreItemNoExiste() {
		return "존재하지 않는 항목 참조됨";
	}

	@Override
	public String mensajeCobblemonPinkanIslandsRhyhornModelo() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Rhyhorn의 모형 오류가 발견되였습니다.</b>"
				+ "<p>기록에는 <b>Unable to load model cobblemon:rhyhorn_male.geo for cobblemon:rhyhorn</b> 줄이 포함되어 있습니다.</p>"
				+ "<p>모형이 <b>Cobblemon</b>의 이름공간(namespace)을 사용하지만，이 줄은 일반적으로 "
				+ "<b>Cobblemon: Pinkan Islands</b> 모드에 의해 발생하며，이 <b>Rhyhorn</b>은 거기에서 비롯됩니다.</p>"
				+ "<p><b>시험해 볼 사항：</b></p>" + "<ul>"
				+ "<li><b>Cobblemon: Pinkan Islands</b>를 제거하거나 비활성화한 후 다시 시험하십시오.</li>"
				+ "<li><b>Cobblemon</b>과 <b>Cobblemon: Pinkan Islands</b>를 서로 호환되는 버전으로 갱신하십시오.</li>"
				+ "<li>문제 중 하나의 모드를 갱신한 후에 시작되었다면，다른 버전 조합을 시험해 보십시오.</li>" + "</ul>"
				+ "<p>이 장애는 일반적으로 <b>Cobblemon: Pinkan Islands</b> 내부의 누락되거나 잘못 등록되었거나 호환되지 않는 모형을 나타냅니다.</p>";
	}

	@Override
	public String nombreCobblemonPinkanIslandsRhyhornModelo() {
		return "Cobblemon: Pinkan Islands의 Rhyhorn 모형 오류";
	}

	@Override
	public String mensajeColdSweatInitDynamicTags() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Cold Sweat에서 오류가 발견되였습니다.</b>" + "<p>기록에는 <b>$cold_sweat$onBuildStart</b>, "
				+ "<b>InitDynamicTagsEvent.fillTag</b> 및 <b>NullPointerException</b>과 같은 징후가 포함되어 있으며, "
				+ "등록부가 null로 나타납니다.</p>" + "<p>이는 일반적으로 <b>Cold Sweat</b>가 "
				+ "<b>동적 태그(dynamic tags)</b>를 구축하거나 채우는 과정에서 문제가 발생했음을 나타내며, " + "보통 호환성 문제, 모드 내부 오류, "
				+ "또는 다른 모드나 데이터팩과의 충돌 조합 때문입니다.</p>" + "<p><b>시험해 볼 사항：</b></p>" + "<ul>"
				+ "<li><b>Cold Sweat</b>를 제거하거나 비활성화한 후 다시 시험하십시오.</li>"
				+ "<li><b>Cold Sweat</b>를 Minecraft 버전 및 로더(loader)와 호환되는 버전으로 갱신하십시오.</li>"
				+ "<li><b>태그(tags)</b>, <b>생물 군계(biomes)</b>, <b>온도</b> 또는 관련 등록부를 변경하는 데이터팩이나 모드를 사용하는 경우, 그것들도 검토하십시오.</li>"
				+ "<li>오류가 모드를 갱신한 후에 시작되었다면, 다른 버전 조합을 시험해 보십시오.</li>" + "</ul>"
				+ "<p>이 경우, <b>Cold Sweat</b>가 장애에 직접적으로 관여하고 있습니다.</p>";
	}

	@Override
	public String nombreColdSweatInitDynamicTags() {
		return "Cold Sweat의 동적 태그 오류";
	}

	@Override
	public String mensajeClassCastExceptionGeneral(String lineaClassCast) {
		String detalle = lineaClassCast == null || lineaClassCast.isEmpty() ? ""
				: "<p><b>발견된 줄：</b></p><p><code>" + lineaClassCast + "</code></p>";

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "ClassCastException이 발견되였습니다.</b>" + "<p>이는 어떤 클래스가 호환되지 않는 다른 클래스나 인터페이스인 것처럼 처리되였음을 의미합니다.</p>"
				+ detalle + "<p>이러한 유형의 오류는 보통 다음 상황 중 하나로 인해 발생합니다：</p>" + "<ul>" + "<li>서로 <b>호환되지 않는 두 모드</b>.</li>"
				+ "<li>클래스를 수정하여 게임의 다른 부분이 다른 유형을 기대하게 만드는 <b>Mixins</b>, <b>transformers</b> 또는 패치.</li>"
				+ "<li>잘못된 형변환(miscast)을 유발하는 <b>stacktrace</b>에 존재하는 다른 모드.</li>" + "</ul>" + "<p><b>확인할 사항：</b></p>"
				+ "<ul>" + "<li>이 오류와 관련된 <b>stacktrace</b> 줄을 살펴보십시오.</li>"
				+ "<li><b>$modid$algo</b> 형식의 모드 또는 클래스 이름에 특별히 주의하십시오. 이는 일반적으로 관련된 모드를 가리키기 때문입니다.</li>"
				+ "<li>잘못된 변환과 관련되어 보이는 모드를 갱신, 제거 또는 분리해 보십시오.</li>" + "</ul>"
				+ "<p><b>ClassCastException</b>이 항상 치명적인 것은 아니지만, 매우 자주 그렇습니다.</p>";
	}

	@Override
	public String nombreClassCastExceptionGeneral() {
		return "ClassCastException 발견됨";
	}

	@Override
	public String mensajeValkyrienSkiesTournamentLithiumPoiInjection() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Valkyrien Skies Tournament와 Lithium/Radium 사이에 호환되지 않을 가능성이 발견되였습니다.</b>"
				+ "<p>기록에는 <b>InvalidInjectionException</b>이 포함되어 있으며, 여기에는 "
				+ "<b>Lithium</b>의 <b>POI</b> 관련 mixin과 <b>valkyrienskies-common.mixins.json:feature.poi.MixinPOIManager</b>이 함께 나타납니다.</p>"
				+ "<p>이 문제는 <b>구버전 Lithium</b> 또는 <b>구버전 Lithium 기반 fork</b>"
				+ "(예: <b>Radium Reforged</b>)를 <b>VS Tournament</b>와 함께 사용할 때 흔히 발생합니다.</p>"
				+ "<p><b>시험해 볼 사항：</b></p>" + "<ul>" + "<li><b>Lithium</b>를 더 새롭고 호환되는 버전으로 갱신하십시오.</li>"
				+ "<li><b>Forge/NeoForge</b> 환경에서 <b>Radium Reforged</b>나 다른 구버전 fork를 사용 중이라면 제거하십시오.</li>"
				+ "<li>대신 <b>Harium</b>을 시험해 보십시오. 이는 Radium의 현대적인 fork로, Lithium의 최근 개선 사항과 동기화되어 있습니다.</li>"
				+ "<li>모드를 갱신한 후 문제가 시작되었다면, <b>VS Tournament</b>와 AI/POI 최적화 모드 간의 정확한 조합을 검토하십시오.</li>" + "</ul>"
				+ "<p>실제로 이 장애는 일반적으로 <b>VS Tournament</b>와 잘 맞지 않는 <b>Lithium/Radium</b>의 구버전 구현에서 비롯됩니다.</p>";
	}

	@Override
	public String nombreValkyrienSkiesTournamentLithiumPoiInjection() {
		return "VS Tournament와 Lithium/Radium의 호환성 문제";
	}

	@Override
	public String mensajeVSTournamentVSConfigClassNoExiste() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "VS Tournament가 사용 중인 Valkyrien Skies 버전에 비해 너무 오래된 것으로 보입니다.</b>"
				+ "<p>기록에는 <b>NoClassDefFoundError</b>가 포함되어 있으며, "
				+ "<b>org/valkyrienskies/core/impl/config/VSConfigClass</b> 관련 오류와 함께 "
				+ "<b>org.valkyrienskies.tournament.TournamentMod.init(...)</b> 줄이 나타납니다.</p>"
				+ "<p>이는 일반적으로 <b>VS Tournament의 오래된 버전</b>을 사용 중이며, "
				+ "더 이상 존재하지 않는 <b>Valkyrien Skies</b>의 내부 클래스를 호출하려고 시도했음을 의미합니다.</p>" + "<p><b>해야 할 일：</b></p>"
				+ "<ul>" + "<li>오래된 <b>VS Tournament</b>를 제거하십시오.</li>"
				+ "<li>대신 <b>VS Tournament Reforged</b>를 사용하십시오.</li>"
				+ "<li><b>Valkyrien Skies</b> 버전이 애드온이 지원하는 버전과 일치하는지 확인하십시오.</li>" + "</ul>"
				+ "<p><b>VS Tournament Reforged</b>로 변경을 권장하는 것은 프로젝트의 현재 상태와 부합합니다："
				+ "Tournament의 원래 버전은 여전히 1.18.2용 구버전 모드로 등재되어 있는 반면, "
				+ "<b>VS Tournament Reforged</b>는 별도로 배포되며 현재 Forge 1.20.1에서 Valkyrien "
				+ "2.4.9+를 지원한다고 공식 발표되어 있습니다.</p>";
	}

	@Override
	public String nombreVSTournamentVSConfigClassNoExiste() {
		return "오래된 VS Tournament는 Valkyrien Skies와 호환되지 않음";
	}

	public String curseForgeClaveApiMundial() {
		return "CurseForge 전역 API 키";
	}

	public String curseForgeEndpoint() {
		return "CurseForge 끝점";
	}

	public String tlmodsEndpoint() {
		return "TLMods 끝점";
	}

	public String minecraftStorageEndpoint() {
		return "MinecraftStorage 끝점";
	}

	public String autoBackupActivado() {
		return "자동 백업 활성화됨";
	}

	public String autoBackupFrecuencia() {
		return "자동 백업 주기";
	}

	public String autoBackupDiasConservar() {
		return "자동 백업 보관 일수";
	}

	public String autoBackupTamanoMaximoMB() {
		return "자동 백업 최대 크기 (MB)";
	}

	public String actualizadorModsTitulo() {
		return "모드 갱신기";
	}

	public String actualizadorModsBotonSidebar() {
		return "갱신기";
	}

	public String actualizadorModsDescripcion() {
		return "모드 팩의 모드에 대한 사용 가능한 갱신 정보를 검색합니다. 모두 갱신하거나 개별적으로 적용할 수 있습니다.";
	}

	public String actualizadorModsBotonEscanear() {
		return "갱신 정보 검색";
	}

	public String actualizadorModsBotonActualizarTodo() {
		return "모두 갱신";
	}

	public String actualizadorModsBotonActualizarUno() {
		return "갱신";
	}

	public String actualizadorModsEstadoListo() {
		return "준비 완료";
	}

	public String actualizadorModsEstadoEscaneando() {
		return "갱신 정보 검색 중...";
	}

	public String actualizadorModsEstadoActualizando() {
		return "갱신 중...";
	}

	public String actualizadorModsEstadoSinActualizaciones() {
		return "사용 가능한 갱신 정보가 없습니다.";
	}

	public String actualizadorModsEstadoEncontradas(int n) {
		return "검색된 갱신 정보: " + n;
	}

	public String actualizadorModsEstadoActualizadas(int n) {
		return "적용된 갱신 정보: " + n;
	}

	public String actualizadorModsEstadoError() {
		return "갱신 중 오류 발생.";
	}

	public String actualizadorModsSinSeleccion() {
		return "선택된 갱신 정보가 없습니다.";
	}

	public String actualizadorModsColumnaMod() {
		return "모드";
	}

	public String actualizadorModsColumnaActual() {
		return "현재";
	}

	public String actualizadorModsColumnaNueva() {
		return "최신";
	}

	public String actualizadorModsColumnaFuente() {
		return "출처";
	}

	public String actualizadorModsColumnaLoader() {
		return "적재기";
	}

	public String actualizadorModsColumnaRuta() {
		return "경로";
	}

	public String actualizadorModsColumnaAccion() {
		return "조치";
	}

	public String actualizadorModsColorFondo() {
		return "갱신기: 배경";
	}

	public String actualizadorModsColorPanel() {
		return "갱신기: 판";
	}

	public String actualizadorModsColorTexto() {
		return "갱신기: 글자";
	}

	public String actualizadorModsColorTextoSuave() {
		return "갱신기: 흐린 글자";
	}

	public String actualizadorModsColorBoton() {
		return "갱신기: 단추";
	}

	public String actualizadorModsColorBotonTexto() {
		return "갱신기: 단추 글자";
	}

	public String actualizadorModsColorTabla() {
		return "갱신기: 표";
	}

	public String actualizadorModsColorSeleccion() {
		return "갱신기: 선택";
	}

	public String importadorYumeiriTeExtraniamos() {
		return "그리워합니다, 유메이리 레유.";
	}

	public String importadorColorFondo() {
		return "가져오기: 배경";
	}

	public String importadorColorPanel() {
		return "가져오기: 판";
	}

	public String importadorColorTexto() {
		return "가져오기: 글자";
	}

	public String importadorColorTextoSuave() {
		return "가져오기: 흐린 글자";
	}

	public String importadorColorBoton() {
		return "가져오기: 단추";
	}

	public String importadorColorBotonTexto() {
		return "가져오기: 단추 글자";
	}

	public String importadorColorBorde() {
		return "가져오기: 테두리";
	}

	public String importadorConflictoTitulo() {
		return "가져오기 충돌";
	}

	public String importadorConflictoMensaje() {
		return "대상 위치에 이미 파일이 존재합니다.";
	}

	public String importadorRuta() {
		return "경로";
	}

	public String importadorArchivoExistente() {
		return "기존 파일";
	}

	public String importadorArchivoNuevo() {
		return "가져온 파일";
	}

	public String importadorTamano() {
		return "크기";
	}

	public String importadorFecha() {
		return "마지막 수정";
	}

	public String importadorInfoMod() {
		return "모드 정보";
	}

	public String importadorModImportadoMasNuevo() {
		return "가져온 모드가 더 최신인 것 같습니다.";
	}

	public String importadorModImportadoMasViejo() {
		return "가져온 모드가 더 구버전인 것 같습니다.";
	}

	public String importadorBotonReemplazar() {
		return "대체";
	}

	public String importadorBotonSaltar() {
		return "건너뛰기";
	}

	public String importadorBotonRenombrar() {
		return "새 파일 이름 바꾸기";
	}

	public String importadorModpackTitulo() {
		return "모드 팩 가져오기";
	}

	public String importadorModpackBotonSidebar() {
		return "가져오기";
	}

	public String importadorModpackDescripcion() {
		return "모드 팩을 현재 인스턴스로 가져옵니다. .zip, .mrpack 또는 다른 지원되는 형식의 파일을 끌어다 놓거나 수동으로 선택할 수 있습니다.";
	}

	public String importadorModpackFormato() {
		return "형식";
	}

	public String importadorModpackArrastraArchivo() {
		return "모드 팩을 여기에 끌어다 놓거나 파일을 선택하십시오";
	}

	public String importadorModpackBotonSeleccionar() {
		return "파일 선택";
	}

	public String importadorModpackBotonImportar() {
		return "가져오기";
	}

	public String importadorModpackSeleccionarArchivo() {
		return "모드 팩 선택";
	}

	public String importadorModpackEstadoListo() {
		return "준비 완료";
	}

	public String importadorModpackEstadoImportando() {
		return "가져오는 중...";
	}

	public String importadorModpackEstadoError() {
		return "가져오기 중 오류 발생.";
	}

	public String importadorModpackSinArchivo() {
		return "먼저 모드 팩 파일을 선택하십시오.";
	}

	public String importadorModpackFormatoNoSoportado() {
		return "이 형식은 가져오기를 지원하지 않습니다.";
	}

	public String importadorModpackResultado(int copiados, int reemplazados, int saltados, int renombrados,
			int errores) {
		return "가져오기 완료.\n복사됨: " + copiados + "\n대체됨: " + reemplazados + "\n건너뜀: " + saltados + "\n이름 변경됨: "
				+ renombrados + "\n오류: " + errores;
	}

	public String importadorModpackColorFondo() {
		return "모드 팩 가져오기: 배경";
	}

	public String importadorModpackColorPanel() {
		return "모드 팩 가져오기: 판";
	}

	public String importadorModpackColorTexto() {
		return "모드 팩 가져오기: 글자";
	}

	public String importadorModpackColorTextoSuave() {
		return "모드 팩 가져오기: 흐린 글자";
	}

	public String importadorModpackColorBoton() {
		return "모드 팩 가져오기: 단추";
	}

	public String importadorModpackColorBotonTexto() {
		return "모드 팩 가져오기: 단추 글자";
	}

	public String importadorModpackColorDrop() {
		return "모드 팩 가져오기: 끌어다 놓기 영역";
	}

	public String importadorModpackColorBorde() {
		return "모드 팩 가져오기: 테두리";
	}

	public String jgitTituloIzzy() {
		return "Izzy의 Git 중심";
	}

	public String jgitRetratoIzzy() {
		return "Izzy";
	}

	public String jgitNoHayRetratoIzzy() {
		return "Izzy의 초상이 없습니다";
	}

	public String jgitSeccionInstalacion() {
		return "JGit 설치";
	}

	public String jgitAbrirCarpetaInstalacion() {
		return "설치 폴더 열기";
	}

	public String jgitAbrirPaginaDescarga() {
		return "JGit 페이지 열기";
	}

	public String jgitSeccionRepositorio() {
		return "로컬 저장소";
	}

	public String jgitCrearRepositorioLocal() {
		return "여기에 Git 저장소 생성";
	}

	public String jgitCommitManual() {
		return "수동 Commit";
	}

	public String jgitSeccionRemote() {
		return "원격 저장소";
	}

	public String jgitForgeManual() {
		return "수동";
	}

	public String jgitForgePersonalizado() {
		return "사용자 정의 Forge";
	}

	public String jgitEstablecerRemoteManual() {
		return "수동 원격 저장소 설정";
	}

	public String jgitCrearRemoteConAPI() {
		return "API로 원격 저장소 생성";
	}

	public String jgitPushManual() {
		return "수동 Push";
	}

	public String jgitSeccionAutomaticos() {
		return "자동화";
	}

	public String jgitAutoCommitDespuesBackup() {
		return "백업 후 자동 Commit";
	}

	public String jgitAutoPushDespuesCommit() {
		return "Commit 후 자동 Push";
	}

	public String jgitSeccionHerramientas() {
		return "도구";
	}

	public String jgitAbrirGuiSwing() {
		return "JGit Swing 뷰어 열기";
	}

	public String jgitEstado() {
		return "상태";
	}

	public String jgitClasspath() {
		return "Classpath의 JGit";
	}

	public String jgitTodosLosArtefactos() {
		return "모든 JGit 아티팩트";
	}

	public String jgitRepositorio() {
		return "저장소";
	}

	public String jgitRemote() {
		return "원격";
	}

	public String jgitCarpetaActual() {
		return "현재 폴더";
	}

	public String jgitNoSePudoCrearRepo() {
		return "저장소를 생성할 수 없습니다.";
	}

	public String jgitEscribaRemote() {
		return "원격 저장소 URL을 입력하십시오:";
	}

	public String jgitNoSePudoGuardarRemote() {
		return "원격 저장소를 저장할 수 없습니다.";
	}

	public String jgitApiForgeAunNoImplementada() {
		return "Forge API는 아직 구현되지 않았습니다.";
	}

	public String jgitNoHayCambiosOError() {
		return "Commit할 변경 사항이 없거나 오류가 발생했습니다.";
	}

	public String jgitNoSePudoPush() {
		return "Push할 수 없습니다.";
	}

	public String jgitTituloVentanaSwing() {
		return "Git 뷰어";
	}

	public String jgitNoHayRepositorio() {
		return "이 폴더에 Git 저장소가 없습니다.";
	}

	public String jgitArchivosModificados() {
		return "수정된 파일";
	}

	public String jgitArchivosNuevos() {
		return "새 파일";
	}

	public String jgitUltimosCommits() {
		return "최근 Commits";
	}

	public String jgitError() {
		return "JGit 오류";
	}

	public String si() {
		return "예";
	}

	public String no() {
		return "아니오";
	}

	public String jgitDescargarDependenciasFaltantes() {
		return "누락된 의존성 내려받기";
	}

	public String jgitNoFaltanDependencias() {
		return "누락된 JGit 의존성이 없습니다.";
	}

	public String jgitConfirmarDescargaDependencias(int cantidad) {
		return "JGit 의존성 " + cantidad + "개가 누락되였습니다. Maven Central에서 내려받으시겠습니까?";
	}

	public String jgitDependenciasDescargadas(int cantidad) {
		return "내려받은 의존성: " + cantidad;
	}

	public String jgitErroresDescarga() {
		return "내려받기 오류";
	}

	public String jgitReiniciarParaCargarClasspath() {
		return "새로운 JAR 파일들이 classpath에 포함되도록 " + Statics.nombre_cd.obtener() + "를 다시 시작하십시오.";
	}

	public String jgitArtefactosFaltantes() {
		return "누락된 아티팩트";
	}

	public String jgitArtefactosFaltantesClasspath() {
		return "Classpath에서 누락된 아티팩트";
	}

	public String jgitArtefactosFaltantesCarpeta() {
		return "설치 폴더에서 누락된 아티팩트";
	}

	public String jgitDependenciasEnCarpeta() {
		return "폴더에 설치된 의존성";
	}

	public String jgitForgeNoSeleccionada() {
		return "선택된 Forge가 없습니다.";
	}

	public String jgitForgeNoRegistrada(String id) {
		return "Forge가 등록되지 않았습니다: " + id;
	}

	public String jgitEscribaUrlForge() {
		return "Forge URL:";
	}

	public String jgitEscribaNombreRepositorio() {
		return "저장소 이름:";
	}

	public String jgitEscribaDescripcionRepositorio() {
		return "저장소 설명:";
	}

	public String jgitEscribaNamespaceOpcional() {
		return "선택적 Namespace:";
	}

	public String jgitEscribaTokenForge() {
		return "Forge API 토큰:";
	}

	public String jgitErrorCrearRemote() {
		return "Remote 생성 오류";
	}

	@Override
	public String mensajeControlifyRemoveReloadingScreen() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Controlify와 Remove Reloading Screen 사이에 호환되지 않음이 발견되였습니다.</b>"
				+ "<p>기록에는 <b>Attempted to fetch default config before DefaultConfigManager was ready!</b> "
				+ "및 <b>$rrls$init</b> 줄이 포함되어 있으며, 이는 일반적으로 <b>Controlify</b>와 "
				+ "<b>Remove Reloading Screen</b> 사이의 충돌을 나타냅니다.</p>"
				+ "<p><b>잠재적 원인：</b> Remove Reloading Screen은 로딩 화면이나 로딩 과정의 일부를 수정하는 반면, "
				+ "Controlify는 시스템이 완전히 준비되기 전에 구성을 초기화하려고 시도합니다.</p>" + "<p><b>권장 사항：</b></p>" + "<ul>"
				+ "<li><b>Remove Reloading Screen</b>을 제거하십시오.</li>"
				+ "<li>새로운 버전이 available하다면 <b>Controlify</b>와 <b>Remove Reloading Screen</b>을 갱신하십시오.</li>"
				+ "<li>문제가 계속되면 <b>Controlify</b>를 유지하고 로딩 화면을 수정하는 모든 모드를 제거하십시오.</li>" + "</ul>"
				+ "<p>로딩 화면을 수정하는 모드는 종종 다른 모드와 호환되지 않는 문제를 일으키며, " + "발생시킬 수 있는 문제에 비해 실제적인 이점은 거의 없습니다.</p>";
	}

	@Override
	public String nombreControlifyRemoveReloadingScreen() {
		return "호환되지 않음: Controlify 대 Remove Reloading Screen";
	}

	@Override
	public String mensajeBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Biomes O' Plenty와 사용자 정의 액체 사이에 잠재적 문제가 있습니다.</b>"
				+ "<p>기록에는 오류 <b>class org.joml.Vector4f cannot be cast to class "
				+ "net.minecraft.client.renderer.fog.FogData</b>와 함께 <b>Biomes O' Plenty</b>에 대한 참조가 포함되어 있습니다.</p>"
				+ "<p>이는 특히 생물 군계, 안개 "
				+ "또는 사용자 정의 액체와 관련하여 <b>Biomes O' Plenty</b>와 관련이 있을 수 있습니다. 그러나 Biomes O' Plenty가 유일한 원인이라고 단정할 수는 없습니다.</p>"
				+ "<p><b>권장 사항：</b></p>" + "<ul>" + "<li>플레이어 데이터를 편집하여 세계의 다른 위치로 이동해 보십시오.</li>"
				+ "<li><b>Biomes O' Plenty</b> 없이 세계를 로드해 보십시오.</li>" + "<li>플레이어를 이동한 후 세계가 로드된다면, 문제는 특정 지역, "
				+ "특정 생물 군계 또는 근처의 사용자 정의 액체에서 발생할 가능성이 높습니다.</li>" + "<li><b>Biomes O' Plenty</b>와 렌더링, 안개, "
				+ "쉐이더(shaders) 또는 차원과 관련된 모드를 갱신해 볼 수도 있습니다.</li>" + "</ul>"
				+ "<p>Biomes O' Plenty를 제거하면 게임이 시작된다면, 플레이어가 해당 모드가 추가한 생물 군계 " + "또는 유체 내부나 근처에 있었는지 확인하십시오.</p>";
	}

	@Override
	public String nombreBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "잠재적 문제: Biomes O' Plenty 및 FogData";
	}

	@Override
	public String mensajeKotlinReflectionInternalErrorVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Kotlin 내부 반사 오류가 발견되였습니다.</b>"
				+ "<p>기록에는 <b>kotlin.reflect.jvm.internal.KotlinReflectionInternalError</b>가 포함되어 있으며, 메시지는 "
				+ "<b>Property 'none' not resolved</b>와 유사합니다.</p>"
				+ "<p>이러한 유형의 오류는 특정 버전의 <b>Fabric Language Kotlin</b> / <b>Kotlin</b>에서 흔히 발생합니다. "
				+ "이 경우 <b>Inventory Profiles Next</b>의 클래스가 나타나지만, 동일한 문제는 Kotlin을 사용하는 " + "다른 모드에서도 발생할 수 있습니다.</p>"
				+ "<p><b>권장 사항：</b></p>" + "<ul>"
				+ "<li>Minecraft 버전에 사용 가능하다면 <b>Fabric Language Kotlin</b>을 버전 <b>2.3.40</b>으로 갱신하십시오.</li>"
				+ "<li>갱신이 작동하지 않으면 <b>Fabric Language Kotlin</b>을 버전 <b>2.3.10</b>으로 낮춰보십시오.</li>"
				+ "<li>기록에 해당 모드의 클래스가 언급되어 있다면 <b>Inventory Profiles Next</b>도 갱신하십시오.</li>"
				+ "<li>오류가 다른 모드에서 발생하면, 해당 모드가 Kotlin에 의존하는지 확인하고 "
				+ "<b>Fabric Language Kotlin</b>의 버전을 변경해 보십시오.</li>" + "</ul>" + "<p>관련 기술 참조: "
				+ "<a href='https://github.com/FabricMC/fabric-language-kotlin/issues/183'>Fabric Language Kotlin 문제 #183</a>.</p>";
	}

	@Override
	public String nombreKotlinReflectionInternalErrorVersion() {
		return "Kotlin 오류: 내부 반사";
	}

	public String tituloEscanerMCreator() {
		return "MCreator 스캐너";
	}

	public String escanerMCreatorEscaneandoMods() {
		return "모드 검색 중...";
	}

	public String escanerMCreatorPorFavorEspera() {
		return "잠시 기다려 주십시오.";
	}

	public String escanerMCreatorResultadosAnalisis() {
		return "MCreator 분석 결과:";
	}

	public String escanerMCreatorNoSeEncontraronMods() {
		return "MCreator 모드를 찾지 못했습니다.";
	}

	public String escanerMCreatorEscaneoCompletado() {
		return "검색 완료.";
	}

	public String escanerMCreatorErrorDuranteEscaneo() {
		return "검색 중 오류 발생:";
	}

	public String escanerMCreatorCargando() {
		return "불러오는 중...";
	}

	public String escanerMCreatorCompletado() {
		return "완료됨";
	}

	public String escanerMCreatorError() {
		return "오류";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String textoNormal() {
		return "일반 텍스트";
	}

	@Override
	public String noSeEncontroConsolaParaArchivo() {
		return "파일에 대한 콘솔을 찾을 수 없습니다: ";
	}

	@Override
	public String lineaSeleccionadaEnLectador() {
		return "읽기 도구에서 선택된 줄: ";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeMotionBlurBufferCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Motion Blur와 관련된 잠재적 문제.</b>"
				+ "<p>로그에 <b>net.natural.motionblur.shader.FrameBlendingManager.writeBlendParamsUBO</b>에 대한 참조와 "
				+ "<b>java.lang.IllegalStateException: Buffer already closed</b> 오류가 포함되어 있습니다.</p>"
				+ "<p>이 줄들은 로그에서 분리되어 나타날 수 있지만, 함께 나타나면 일반적으로 문제가 <b>Motion Blur</b> mod "
				+ "또는 그래픽 shader/buffer 처리와 관련이 있음을 나타냅니다.</p>" + "<p><b>권장 옵션:</b></p>" + "<ul>"
				+ "<li><b>Motion Blur</b> 없이 게임을 시작해 보세요.</li>"
				+ "<li>해당 mod 없이 게임이 정상적으로 시작되면, 제거된 상태로 유지하거나 최신 버전을 찾으세요.</li>"
				+ "<li>문제가 계속되면 shaders 또는 기타 렌더링 mods 없이 시도해 볼 수도 있습니다.</li>" + "</ul>";
	}

	@Override
	public String nombreMotionBlurBufferCerrado() {
		return "잠재적 문제: Motion Blur";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeGeneratorAcceleratorOwoVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Generator Accelerator와 잠재적 충돌.</b>" + "<p>로그에는 <b>Found</b> 및 <b>Available</b> 서명 간의 차이와 "
				+ "<b>Generator Accelerator</b>의 클래스(예: <b>dev/sixik/generator_accelerator/common/features/FastTarget</b>)가 포함되어 있습니다.</p>"
				+ "<p>이 오류는 아마도 <b>Generator Accelerator</b> 때문에 발생했을 것입니다. 또한 해당 mod와 특정 버전의 <b>owo-lib</b> 간의 호환성 문제와 관련될 수 있습니다.</p>"
				+ "<p><b>권장 옵션:</b></p>" + "<ul>" + "<li><b>Generator Accelerator</b> 없이 게임을 시작해 보세요.</li>"
				+ "<li>게임이 정상적으로 시작되면 해당 mod를 제거하거나 다른 버전을 찾으세요.</li>"
				+ "<li>다른 mod들도 owo에 의존하는 경우 <b>owo-lib</b>의 버전을 업데이트하거나 변경해 보세요.</li>"
				+ "<li><b>Generator Accelerator</b>, <b>owo-lib</b>, loader 및 Minecraft 버전이 서로 호환되는지 확인하세요.</li>"
				+ "</ul>"
				+ "<p>가장 유력한 원인은 Generator Accelerator가 현재 클래스 또는 종속성 버전과 일치하지 않는 서명으로 수정을 적용하려고 시도했기 때문입니다.</p>";
	}

	@Override
	public String nombreGeneratorAcceleratorOwoVersion() {
		return "잠재적 충돌: Generator Accelerator 및 owo-lib";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeFabricRenderingApiFaltaIndium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Fabric Rendering API와 호환되는 렌더러가 없습니다.</b>"
				+ "<p>로그에는 <b>RendererAccess.getRenderer()</b>이(가) <b>null</b>을 반환하는 오류가 포함되어 있으며, "
				+ " 이로 인해 <b>Renderer.materialFinder()</b> 사용 시 실패합니다.</p>"
				+ "<p>이 문제는 일반적으로 <b>Fabric Rendering API</b>가 제대로 사용할 수 없을 때 발생합니다. "
				+ "흔한 원인은 <b>Sodium</b> 사용이며, 특히 다른 mods가 예상하는 렌더링 시스템의 일부를 대체하거나 비활성화하는 구버전일 경우입니다.</p>"
				+ "<p><b>권장 해결 방법:</b></p>" + "<ul>" + "<li>mod <b>Indium</b>을 설치하세요.</li>"
				+ "<li><b>Indium</b>이 사용 중인 <b>Sodium</b>, Fabric Loader 및 Minecraft 버전과 호환되는지 확인하세요.</li>"
				+ "<li>이미 Indium이 설치되어 있다면 <b>Sodium</b>, <b>Indium</b> 및 <b>Fabric API</b>를 업데이트하세요.</li>"
				+ "<li>문제가 계속되면 렌더러와 관련된 문제인지 확인하기 위해 일시적으로 Sodium 없이 테스트해 보세요.</li>" + "</ul>"
				+ "<p>Indium은 일반적으로 Sodium이 설치된 상태에서 해당 시스템에 의존하는 mods를 위해 Fabric Rendering API와의 호환성을 복원합니다.</p>";
	}

	@Override
	public String nombreFabricRenderingApiFaltaIndium() {
		return "Indium 부족 / Fabric Rendering API";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeEntradaDuplicadaIdModerno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft 레지스트리에서 중복된 항목이 감지되었습니다.</b>"
				+ "<p>로그에는 <b>Duplicate entry on id</b>와 유사한 오류가 포함되어 있습니다. 예를 들어 "
				+ "<b>current=maroon, previous=mint</b>입니다.</p>" + "<p>최신 버전의 Minecraft에서는 두 개의 mod가 동일한 내부 ID를 사용하여 "
				+ "서로 다른 항목을 등록하려고 할 때 이러한 유형의 오류가 자주 발생합니다.</p>" + "<p><b>권장 옵션:</b></p>" + "<ul>"
				+ "<li>중복된 항목을 등록하는 mod 중 하나를 제거하세요.</li>"
				+ "<li>오류에 언급된 이름을 인식한다면, 해당 항목을 추가하는 mod를 확인하고 그 mod 없이 테스트해 보세요.</li>"
				+ "<li>이름을 인식하지 못한다면 사이드바의 <b>grepr</b> 유틸리티를 사용하세요.</li>"
				+ "<li><b>grepr</b>에서 압축 파일 <b>.jar</b>, <b>.zip</b> 및 <b>.fpm</b> 내 검색을 활성화하세요.</li>"
				+ "<li>일부 이름이나 ID는 컴파일된 클래스 내에 있을 수 있으므로 <b>바이너리 파일</b> 검색도 활성화하세요.</li>" + "</ul>"
				+ "<li>오류에 언급된 <b>maroon</b> 또는 <b>mint</b>와 같은 값을 검색하여 이를 포함하는 mod를 찾으세요.</li>";
	}

	@Override
	public String nombreEntradaDuplicadaIdModerno() {
		return "Mod ID의 중복 항목";

	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String nombreOpenGLMemoriaInsuficiente() {
		return "OpenGL – 비디오 메모리 부족";
	}

	@Override
	public String mensajeOpenGLMemoriaInsuficiente() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft가 그래픽 메모리 부족으로 OpenGL 오류를 발생시켰습니다.</b>" + "<p>게임에서 다음 오류가 발생했습니다:</p>"
				+ "<code>GL_OUT_OF_MEMORY</code>"
				+ "<p>이는 일반적으로 그래픽 카드나 시스템이 텍스처, 셰이더, 모델, 버퍼 또는 시각 효과에 충분한 메모리를 할당하지 못했음을 의미합니다.</p>"
				+ "<p><b>일반적인 원인:</b></p>" + "<ul>" + "<li>너무 무거운 셰이더(Shaders).</li>" + "<li>고해상도 리소스 팩.</li>"
				+ "<li>너무 많은 시각적 또는 렌더링 관련 mod.</li>" + "<li>너무 높은 렌더링 거리.</li>" + "<li>사용 가능한 VRAM 부족.</li>"
				+ "<li>구식이거나 불안정한 그래픽 드라이버.</li>" + "</ul>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>셰이더를 일시적으로 비활성화합니다.</li>" + "<li>해상도가 낮은 리소스 팩을 사용합니다.</li>" + "<li>렌더링 및 시뮬레이션 거리를 낮춥니다.</li>"
				+ "<li>그래픽 품질, 그림자, 입자 및 Mipmap을 줄입니다.</li>" + "<li>그래픽 카드 드라이버를 업데이트합니다.</li>"
				+ "<li>GPU나 메모리를 많이 사용하는 다른 프로그램을 닫습니다.</li>" + "</ul>"
				+ "<p>셰이더, 텍스처 팩 또는 시각적 mod를 설치한 후 오류가 시작되었다면 그것이 원인일 가능성이 높습니다.</p>";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String nombreErrorVerificacionBytecode() {
		return "VerifyError – 잘못된 bytecode 또는 mixin";
	}

	@Override
	public String mensajeErrorVerificacionBytecode(String ubicacion, String razon, String claseSospechosa) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft에서 bytecode 검증 오류가 발생했습니다.</b>"
				+ "<p>이 문제는 일반적으로 bytecode 조작, 변환기(transformer) 또는 mixin이 실패했을 때 발생합니다.</p>" + "<p>게임이 다음을 발생시켰습니다:</p>"
				+ "<code>java.lang.VerifyError</code>"
				+ (ubicacion.length() > 0 ? "<p><b>위치:</b></p><code>" + ubicacion + "</code>" : "")
				+ (razon.length() > 0 ? "<p><b>이유:</b></p><code>" + razon + "</code>" : "") + "<p><b>확인할 사항:</b></p>"
				+ "<ul>" + "<li>오류 위치를 확인하세요.</li>" + "<li><code>Reason</code>에 언급된 유형을 찾으세요.</li>"
				+ "<li>스택 추적(stack trace)을 검토하여 의심스러운 mod 클래스를 찾으세요.</li>"
				+ "<li>힌트를 얻기 위해 오류 주변의 mod 클래스 이름을 검색하세요.</li>" + "</ul>" + "<p><b>Grepr 권장 사용법:</b></p>" + "<ul>"
				+ "<li>사이드바에서 <b>Grepr</b>을 엽니다.</li>"
				+ "<li><code>.jar</code>, <code>.zip</code> 또는 <code>.fpm</code> 파일 내 검색 옵션을 활성화합니다.</li>"
				+ "<li>전체 패키지 이름이 아닌 클래스의 기본 이름을 검색하세요.</li>" + "</ul>"
				+ "<p>예: <code>paquete.Clase</code>가 나타나는 경우, 다음만 검색하세요:</p>" + "<code>"
				+ (claseSospechosa.length() > 0 ? claseSospechosa : "Clase") + "</code>"
				+ "<p>이는 해당 클래스를 포함하거나 수정하는 mod를 찾는 데 도움이 될 수 있습니다.</p>"
				+ "<p>일반적인 해결책: 영향을 받은 mod 업데이트, 호환되지 않는 mod 제거, 주요 mod의 애드온 확인, 또는 동일한 클래스에 mixins/transformers를 사용하는 mod 없이 테스트하기.</p>";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String errorMetodoFinalSobrescrito(String claseQueSobrescribe, String metodoFinal) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "호환성 오류: 한 mod가 final 메서드를 재정의하려고 시도합니다.</b>"
				+ "<p>로그에 텍스트 <b>overrides final method</b>가 포함된 <b>IncompatibleClassChangeError</b> 오류가 있습니다.</p>"
				+ "<p>영향을 받은 클래스: <code>" + claseQueSobrescribe + "</code></p>" + "<p>영향을 받은 final 메서드: <code>"
				+ metodoFinal + "</code></p>"
				+ "<p>이 오류는 일반적으로 mod가 다른 버전의 Minecraft, Forge, NeoForge, Fabric, Quilt 또는 기본 라이브러리를 위해 컴파일되었을 때 발생합니다.</p>"
				+ "<p><b>시도해 볼 사항:</b></p>" + "<ul>" + "<li>지정된 클래스를 포함하는 mod를 업데이트하십시오.</li>"
				+ "<li>문제가 Minecraft 또는 로더 업데이트 후에 시작되었다면 mod의 호환 버전을 사용해 보십시오.</li>"
				+ "<li>클래스가 <b>Immersive Portals</b>에 속한다면 <b>Immersive Portals</b>가 사용 중인 Minecraft 및 로더 버전과 정확히 일치하는지 확인하십시오.</li>"
				+ "<li>로더 또는 Minecraft의 다른 버전을 위해 제작된 mod를 섞지 마십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorMetodoFinalSobrescrito() {
		return "한 mod가 final 메서드를 재정의하려고 시도함";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String errorCrashProvocadoPorComando(String comandoDetectado) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Minecraft가 충돌 명령어로 인해 종료되었습니다.</b>" + "<p>로그에 명령어 <code>" + comandoDetectado
				+ "</code>이(가) 실행되었음이 표시되어 있습니다.</p>" + "<p>이는 일반적으로 게임이 일반적인 mod 오류로 인해 종료된 것이 아니라, 누군가 "
				+ "수동으로 충돌을 유발하도록 설계된 명령어를 사용했음을 의미합니다.</p>" + "<p><b>확인할 사항:</b></p>" + "<ul>"
				+ "<li>콘솔 또는 게임 내에서 누가 명령어를 실행했는지 확인하세요.</li>" + "<li>테스트였다면 이 충돌을 무시해도 됩니다.</li>"
				+ "<li>의도치 않게 발생했다면 명령 블록, 스크립트, 데이터팩, 관리용 mod 또는 운영자 권한을 확인하세요.</li>" + "</ul>";
	}

	@Override
	public String nombreCrashProvocadoPorComando() {
		return "명령어로 인한 충돌";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String impactoAlto() {
		return "높음";
	}

	public String impactoMedio() {
		return "중간";
	}

	public String impactoBajo() {
		return "낮음";
	}

	public String impactoBajoMedio() {
		return "낮음/중간";
	}

	public String riesgoAlto() {
		return "높음";
	}

	public String riesgoMedio() {
		return "중간";
	}

	public String riesgoBajo() {
		return "낮음";
	}

	public String riesgoMedioAlto() {
		return "중간/높음";
	}

	public String tituloCrearConfigBBE() {
		return "Better Block Entities 구성 생성";
	}

	public String descripcionCrearConfigBBE() {
		return "BBEConfig.json 파일이 존재하지 않습니다.";
	}

	public String sugerenciaCrearConfigBBE() {
		return "상자, 셜커, 표지판, 침대, 종, 현수막을 최적화하는 BBEConfig.json을 생성합니다.";
	}

	public String tituloActivarOptimizacionMaestraBBE() {
		return "BBE 마스터 최적화 활성화";
	}

	public String descripcionActivarOptimizacionMaestraBBE() {
		return "Better Block Entities에 주요 최적화가 활성화되어 있지 않은 것으로 보입니다.";
	}

	public String sugerenciaActivarOptimizacionMaestraBBE() {
		return "추가: {\"option\":\"optimize.master\",\"value\":true}";
	}

	public String tituloActivarCullingTextoCartelesBBE() {
		return "표지판 텍스트 컬링 활성화";
	}

	public String descripcionActivarCullingTextoCartelesBBE() {
		return "멀리 있는 표지판 텍스트 렌더링을 줄입니다.";
	}

	public String sugerenciaActivarCullingTextoCartelesBBE() {
		return "추가: {\"option\":\"misc.sign_text_culling\",\"value\":true}";
	}

	public String tituloAumentarSleepDelayEntityCulling() {
		return "EntityCulling의 sleepDelay 증가";
	}

	public String descripcionAumentarSleepDelayEntityCulling() {
		return "EntityCulling이 엔티티를 덜 자주 검사합니다.";
	}

	public String sugerenciaAumentarSleepDelayEntityCulling() {
		return "\"sleepDelay\": 153";
	}

	public String tituloSubirLimiteHitboxEntityCulling() {
		return "Hitbox 제한 상향";
	}

	public String descripcionSubirLimiteHitboxEntityCulling() {
		return "느린 경로로 넘어가기 전 더 공격적인 컬링 동작을 허용합니다.";
	}

	public String sugerenciaSubirLimiteHitboxEntityCulling() {
		return "\"hitboxLimit\": 90";
	}

	public String tituloDesactivarDatosF3EntityCulling() {
		return "EntityCulling의 F3 데이터 비활성화";
	}

	public String descripcionDesactivarDatosF3EntityCulling() {
		return "mod의 추가 디버깅 정보를 제거합니다.";
	}

	public String sugerenciaDesactivarDatosF3EntityCulling() {
		return "\"disableF3\": true";
	}

	public String tituloActivarBufferingSignsImmediatelyFast() {
		return "표지판 실험적 버퍼링 활성화";
	}

	public String descripcionActivarBufferingSignsImmediatelyFast() {
		return "표지판이 많을 때 성능을 향상시킬 수 있습니다.";
	}

	public String sugerenciaActivarBufferingSignsImmediatelyFast() {
		return "\"experimental_sign_text_buffering\": true";
	}

	public String tituloReducirConflictosResourcePacksImmediatelyFast() {
		return "리소스 팩 충돌 처리 감소";
	}

	public String descripcionReducirConflictosResourcePacksImmediatelyFast() {
		return "추가 작업을 줄일 수 있지만 리소스 팩에서 시각적 문제를 일으킬 수도 있습니다.";
	}

	public String sugerenciaReducirConflictosResourcePacksImmediatelyFast() {
		return "\"experimental_disable_resource_pack_conflict_handling\": true";
	}

	public String tituloOcultarBotonNCR() {
		return "No Chat Reports 버튼 숨기기";
	}

	public String descripcionOcultarBotonNCR() {
		return "UI 변경; FPS를 크게 높이지는 않지만 화면을 깔끔하게 정리합니다.";
	}

	public String sugerenciaOcultarBotonNCR() {
		return "\"showNCRButton\": false";
	}

	public String tituloActivarMixinsExperimentalesLithium() {
		return "Lithium 실험적 mixins 활성화";
	}

	public String descripcionActivarMixinsExperimentalesLithium() {
		return "추가적인 실험적 최적화를 활성화합니다.";
	}

	public String sugerenciaActivarMixinsExperimentalesLithium() {
		return "mixin.experimental=true";
	}

	public String tituloUsarDetectorThreadingPequenoFerriteCore() {
		return "소형 스레딩 감지기 사용";
	}

	public String descripcionUsarDetectorThreadingPequenoFerriteCore() {
		return "메모리를 줄이지만 위험이 더 높을 수 있습니다.";
	}

	public String sugerenciaUsarDetectorThreadingPequenoFerriteCore() {
		return "useSmallThreadingDetector=true";
	}

	public String tituloModernFixRecursosDinamicos() {
		return "ModernFix 동적 리소스 활성화";
	}

	public String descripcionModernFixRecursosDinamicos() {
		return "리소스를 더 효율적으로 로드하여 메모리 사용량과 작업 부하를 줄일 수 있습니다.";
	}

	public String tituloModernFixRenderizadoresDinamicosEntidades() {
		return "엔티티 동적 렌더러 활성화";
	}

	public String descripcionModernFixRenderizadoresDinamicosEntidades() {
		return "엔티티 렌더러를 더 효율적으로 처리하여 성능을 향상시킬 수 있습니다.";
	}

	public String tituloModernFixRenderizadoItemsRapido() {
		return "아이템 빠른 렌더링 활성화";
	}

	public String descripcionModernFixRenderizadoItemsRapido() {
		return "아이템 렌더링 시 성능을 향상시킬 수 있습니다.";
	}

	public String tituloModernFixWorldgenAllocation() {
		return "월드 생성 할당 감소";
	}

	public String descripcionModernFixWorldgenAllocation() {
		return "월드 생성 중 메모리 가비지를 줄일 수 있습니다.";
	}

	public String tituloModernFixDeduplicacionIngredientes() {
		return "재료 중복 제거 활성화";
	}

	public String descripcionModernFixDeduplicacionIngredientes() {
		return "레시피 및 재료 관련 중복 객체를 줄입니다.";
	}

	public String tituloSodiumRenderCielo() {
		return "Sodium에서 하늘 최적화/렌더링 활성화";
	}

	public String descripcionSodiumRenderCielo() {
		return "하늘 렌더링 동작을 조정할 수 있습니다.";
	}

	public String tituloActivarLightmapCaching() {
		return "조명 맵 캐시 활성화";
	}

	public String descripcionActivarLightmapCaching() {
		return "불필요할 때 조명을 다시 계산하지 않습니다.";
	}

	public String sugerenciaActivarLightmapCaching() {
		return "enable_lightmap_caching: true";
	}

	public String tituloOcultarTextoF3BadOptimizations() {
		return "BadOptimizations의 F3 텍스트 숨기기";
	}

	public String descripcionOcultarTextoF3BadOptimizations() {
		return "F3 화면의 디버깅 노이즈를 줄입니다.";
	}

	public String sugerenciaOcultarTextoF3BadOptimizations() {
		return "show_f3_text: false";
	}

	public String tituloDesactivarLogConfigBadOptimizations() {
		return "구성 로그 비활성화";
	}

	public String descripcionDesactivarLogConfigBadOptimizations() {
		return "시작 시 전체 구성이 출력되는 것을 방지합니다.";
	}

	public String sugerenciaDesactivarLogConfigBadOptimizations() {
		return "log_config: false";
	}

	public String tituloActivarSerializadorGCFreeC2ME() {
		return "C2ME의 GC-free 직렬화기 활성화";
	}

	public String descripcionActivarSerializadorGCFreeC2ME() {
		return "청크 로드 또는 저장 시 메모리 할당을 줄입니다.";
	}

	public String sugerenciaActivarSerializadorGCFreeC2ME() {
		return "[ioSystem] gcFreeChunkSerializer = true";
	}

	public String tituloDesactivarSyncPlayerTicketsC2ME() {
		return "syncPlayerTickets 비활성화";
	}

	public String descripcionDesactivarSyncPlayerTicketsC2ME() {
		return "청크 성능을 향상시킬 수 있지만 기술적 장치(contraptions)에 영향을 줄 수 있습니다.";
	}

	public String sugerenciaDesactivarSyncPlayerTicketsC2ME() {
		return "[chunkSystem] syncPlayerTickets = false";
	}

	public String tituloUsarCullingHojasDepthMoreCulling() {
		return "DEPTH 잎사귀 컬링 사용";
	}

	public String descripcionUsarCullingHojasDepthMoreCulling() {
		return "일반 모드보다 더 공격적인 잎사귀 컬링 모드를 사용합니다.";
	}

	public String sugerenciaUsarCullingHojasDepthMoreCulling() {
		return "leavesCullingMode = \"DEPTH\"";
	}

	public String tituloActivarEndGatewayCullingMoreCulling() {
		return "엔드 관문 컬링 활성화";
	}

	public String descripcionActivarEndGatewayCullingMoreCulling() {
		return "불필요한 엔드 관문 렌더링을 방지합니다.";
	}

	public String sugerenciaActivarEndGatewayCullingMoreCulling() {
		return "endGatewayCulling = true";
	}

	public String tituloActivarActivationRangeServerCore() {
		return "activation range 활성화";
	}

	public String descripcionActivarActivationRangeServerCore() {
		return "플레이어에서 멀리 떨어진 엔티티의 틱(tick)을 줄입니다.";
	}

	public String sugerenciaActivarActivationRangeServerCore() {
		return "activation-range: enabled: true";
	}

	public String tituloActivarRangoVerticalServerCore() {
		return "수직 범위 활성화";
	}

	public String descripcionActivarRangoVerticalServerCore() {
		return "플레이어 바로 위나 아래에 있는 엔티티의 틱을 줄입니다.";
	}

	public String sugerenciaActivarRangoVerticalServerCore() {
		return "use-vertical-range: true";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String impactoNegativoAlto() {
		return "높은 부정적 영향";
	}

	public String advertenciaModsCulling() {
		return "컬링(culling) 모드는 일부 모드와 충돌을 일으키거나, 충돌(crash), 게임 틱(tick)이 정상적으로 작동하지 않는 오류를 발생시킬 수 있으며, 자동 농장이나 공장 작동을 멈추게 할 수도 있습니다.";
	}

	public String tituloModBadOptimizations() {
		return "BadOptimizations 추가";
	}

	public String descripcionModBadOptimizations() {
		return "라이트맵 캐시, 하늘 캐시 및 불필요한 호출 감소와 같은 클라이언트 마이크로 최적화를 추가합니다.";
	}

	public String tituloModBBE() {
		return "Better Block Entities 추가";
	}

	public String descripcionModBBE() {
		return "상자, 셜커, 침대, 종, 현수막, 표지판과 같은 블록 엔티티의 렌더링을 최적화합니다.";
	}

	public String tituloModC2ME() {
		return "Concurrent Chunk Management Engine 추가";
	}

	public String descripcionModC2ME() {
		return "동시 처리를 사용하여 청크 로딩, 생성 및 관리를 개선합니다. 매우 강력할 수 있지만 대형 모드팩에서는 호환성 문제를 일으킬 수도 있습니다.";
	}

	public String tituloModEntityCulling() {
		return "EntityCulling 추가";
	}

	public String descripcionModEntityCulling() {
		return "보이지 않는 엔티티의 렌더링을 방지합니다. " + advertenciaModsCulling();
	}

	public String tituloModFerriteCore() {
		return "FerriteCore 추가";
	}

	public String descripcionModFerriteCore() {
		return "중복 제거 및 더 효율적인 내부 구조를 통해 메모리 사용량을 줄입니다.";
	}

	public String tituloModImmediatelyFast() {
		return "ImmediatelyFast 추가";
	}

	public String descripcionModImmediatelyFast() {
		return "즉시 렌더링의 여러 부분, 텍스트, 버퍼, 지도 및 UI를 최적화합니다.";
	}

	public String tituloModLithium() {
		return "Lithium 추가";
	}

	public String descripcionModLithium() {
		return "바닐라 동작을 크게 변경하지 않고 게임 로직, 엔티티, 블록, 물리 및 기타 시스템을 최적화합니다.";
	}

	public String tituloModModernFix() {
		return "ModernFix 추가";
	}

	public String descripcionModModernFix() {
		return "메모리, 로딩, 리소스 및 일반 성능에 대한 다양한 최적화를 추가합니다. 아틀라스 관련 도구는 아틀라스 크기를 줄이는 모드와 충돌할 수 있습니다.";
	}

	public String tituloModMoreCulling() {
		return "More Culling 추가";
	}

	public String descripcionModMoreCulling() {
		return "블록, 나뭇잎, 아이템 액자, 그림, 비, 신호기 및 기타 요소에 대한 컬링을 추가합니다. " + advertenciaModsCulling();
	}

	public String tituloModScalableLux() {
		return "ScalableLux 추가";
	}

	public String descripcionModScalableLux() {
		return "조명 관련 계산을 최적화하며 조명이 자주 변경되는 세계에서 성능을 향상시킬 수 있습니다.";
	}

	public String tituloModServerCore() {
		return "ServerCore 추가";
	}

	public String descripcionModServerCore() {
		return "서버 측 최적화, 활성화 범위, 몹 캡 제한, 틱 감소 및 로딩 개선을 추가합니다.";
	}

	public String tituloModSodium() {
		return "Sodium 추가";
	}

	public String descripcionModSodium() {
		return "주요 렌더링 최적화 모드입니다. 일반적으로 FPS 향상에 가장 중요한 모드 중 하나입니다.";
	}

	public String tituloModVMP() {
		return "Very Many Players 추가";
	}

	public String descripcionModVMP() {
		return "많은 플레이어를 처리하도록 서버 시스템을 최적화합니다. 예상 모드 ID는 vmp입니다.";
	}

	public String tituloModMCMT() {
		return "MCMT 추가";
	}

	public String descripcionModMCMT() {
		return "Minecraft 서버의 일부를 멀티스레딩하려고 시도합니다. 일부 경우 성능을 향상시킬 수 있지만 호환성 문제, 틱 오류 및 이상한 동작의 위험이 높습니다.";
	}

	public String tituloLiabilityUranium() {
		return "Uranium 제거";
	}

	public String descripcionLiabilityUranium() {
		return "Uranium은 게임을 의도적으로 렉 걸리게 하도록 설계된 모드입니다. 성능을 원한다면 설치해서는 안 됩니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String tituloAmbientalSinXmx() {
		return "Java 최대 메모리 설정";
	}

	public String descripcionAmbientalSinXmx(int mods, String minimo, String maximoSeguro) {
		return "제공된 인수에서 -Xmx가 감지되지 않았습니다. " + mods + "개의 모드의 경우 권장 최소값은 " + minimo + "이며, 약 " + maximoSeguro
				+ "를 초과하지 않아야 합니다.";
	}

	public String sugerenciaAmbientalSinXmx(String minimo) {
		return "-Xmx" + minimo.replace(" ", "") + " 추가";
	}

	public String tituloAmbientalDemasiadaMemoria() {
		return "할당된 메모리 줄이기";
	}

	public String descripcionAmbientalDemasiadaMemoria(String xmx, String total, String maximoSeguro) {
		return "인스턴스에 " + total + " 중 " + xmx + "가 할당되었습니다. 사용 가능한 RAM의 80% 이상을 할당하는 것은 권장되지 않습니다.";
	}

	public String sugerenciaAmbientalDemasiadaMemoria(String maximoSeguro) {
		return "-Xmx를 " + maximoSeguro + " 이하로 줄이십시오.";
	}

	public String tituloAmbientalMemoriaInsuficiente() {
		return "할당된 메모리 늘리기";
	}

	public String descripcionAmbientalMemoriaInsuficiente(int mods, String xmx, String minimo) {
		return "인스턴스에 " + xmx + "가 할당되었습니다. " + mods + "개의 모드의 경우 권장 최소값은 " + minimo + "입니다.";
	}

	public String sugerenciaAmbientalMemoriaInsuficiente(String minimo) {
		return "-Xmx를 최소한 " + minimo + "(으)로 늘리십시오.";
	}

	public String tituloAmbientalJava8GC() {
		return "Java 8에서 G1GC 또는 Shenandoah 사용";
	}

	public String descripcionAmbientalJava8GC() {
		return "Java 8에서는 일시 중단을 줄이고 안정성을 향상시키기 위해 G1GC 또는 Shenandoah를 사용하는 것이 좋습니다.";
	}

	public String sugerenciaAmbientalJava8GC() {
		return "-XX:+UseG1GC 또는 -XX:+UseShenandoahGC 추가";
	}

	public String tituloAmbientalZGC() {
		return "ZGC 사용";
	}

	public String descripcionAmbientalZGC(String ramTotal) {
		return "시스템에 12GB 이상의 RAM(" + ramTotal + ")이 있습니다. Java 배포판이 지원한다면 ZGC는 가비지 컬렉터 일시 중단을 줄일 수 있습니다.";
	}

	public String sugerenciaAmbientalZGC() {
		return "Java 17 이상에서 -XX:+UseZGC를 시도해 보십시오.";
	}

	public String tituloAmbientalAikar() {
		return "Aikar 플래그 추가";
	}

	public String descripcionAmbientalAikar() {
		return "Java 17 이하에서는 Aikar 플래그가 Minecraft의 G1GC 동작을 일반적으로 개선합니다.";
	}

	public String sugerenciaAmbientalAikar() {
		return "-XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200를 포함한 Aikar 플래그 사용";
	}

	public String tituloAmbientalRedHatJDK() {
		return "Red Hat JDK 사용";
	}

	public String descripcionAmbientalRedHatJDK(int javaMayor, String os) {
		return os + "의 Java " + javaMayor + "의 경우 안정성과 호환성을 위해 Red Hat JDK를 권장합니다.";
	}

	public String sugerenciaAmbientalRedHatJDK() {
		return "Java 8 또는 Java 11용 Red Hat JDK 설치";
	}

	public String tituloAmbientalAzulPrime() {
		return "Azul Prime 고려";
	}

	public String descripcionAmbientalAzulPrime() {
		return "Linux에서 Java 16 이상과 16GB 이상의 RAM을 사용할 때 Azul Prime은 좋은 성능 선택지가 될 수 있습니다.";
	}

	public String sugerenciaAmbientalAzulPrime() {
		return "시스템에 16GB 이상의 RAM이 있다면 Azul Prime을 시도해 보십시오.";
	}

	public String tituloAmbientalGraalVM() {
		return "GraalVM 고려";
	}

	public String descripcionAmbientalGraalVM() {
		return "Java 16 이상과 16GB 이상의 RAM을 사용할 때 GraalVM은 Linux 외부에서 유용한 대안이 될 수 있습니다.";
	}

	public String sugerenciaAmbientalGraalVM() {
		return "시스템에 16GB 이상의 RAM이 있다면 GraalVM을 시도해 보십시오.";
	}

	public String tituloAmbientalDiscoBajo() {
		return "디스크 여유 공간 확인";
	}

	public String descripcionAmbientalDiscoBajo(String libre) {
		return "디스크 여유 공간이 부족합니다: " + libre + ". 공간이 부족하면 Minecraft가 실패하거나 저장이 느려지거나 데이터가 손상될 수 있습니다.";
	}

	public String sugerenciaAmbientalDiscoBajo() {
		return "최소 20GB의 공간을 확보하십시오.";
	}

	public String tituloAmbientalWindowsRHEL9() {
		return "테스트를 위해 RHEL 9 고려";
	}

	public String descripcionAmbientalWindowsRHEL9() {
		return "Windows에서는 Red Hat JDK를 포함하고 안정적이며 개인이 무료로 다운로드할 수 있고 대부분의 테스트가 진행되는 RHEL 9를 고려하는 것이 좋습니다.";
	}

	public String sugerenciaAmbientalWindowsRHEL9() {
		return "최대의 테스트 안정성을 원한다면 RHEL 9에서 인스턴스를 시도해 보십시오.";
	}

	public String tituloAmbientalRaptorLake() {
		return "Intel Raptor Lake 경고";
	}

	public String descripcionAmbientalRaptorLake() {
		return "기존 검사에서 표시된 Raptor Lake 문제가 감지되었습니다. 이는 불안정성, 충돌 및 모드팩 탓으로 보기 쉬운 오류를 유발할 수 있습니다.";
	}

	public String sugerenciaAmbientalRaptorLake() {
		return "모드팩을 탓하기 전에 BIOS/마이크로코드를 업데이트하고 Raptor Lake 경고를 확인하십시오.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String tituloAmbientalNeoForge1201Antiguo() {
		return "구형 NeoForge 1.20.1 감지됨";
	}

	@Override
	public String descripcionAmbientalNeoForge1201Antiguo() {
		return "FancyModLoader 47 또는 NeoForge 1.20.1과 호환되는 경로가 감지되었습니다. "
				+ "NeoForge 1.20.1은 MinecraftForge 1.20.1의 포크이며 일반적으로 바이너리 수준에서 호환되지만, "
				+ "해당 라인은 일찍 버려졌으며 Forge에서 사용할 수 있는 여러 최적화가 부족할 수 있습니다.";
	}

	@Override
	public String sugerenciaAmbientalNeoForge1201Antiguo() {
		return "1.20.1의 경우 모드팩이 허용한다면 NeoForge 1.20.1 대신 MinecraftForge 1.20.1 사용을 고려하십시오.";
	}

	@Override
	public String tituloAmbientalGPU() {
		return "GPU 문제 감지됨";
	}

	@Override
	public String descripcionAmbientalGPU() {
		return "다른 검사에서 이미 잠재적인 GPU, OpenGL 또는 그래픽 카드 선택 문제를 감지했습니다.";
	}

	@Override
	public String sugerenciaAmbientalGPU() {
		return "Minecraft가 올바른 GPU를 사용하고 있는지 확인하고, 드라이버를 업데이트하며, 불안정한 하이브리드 구성을 피하십시오.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String gpuFixTitulo() {
		return "GPU 설정";
	}

	@Override
	public String gpuFixBotonSidebar() {
		return "GPU";
	}

	@Override
	public String gpuFixBotonAplicar() {
		return "설정 적용";
	}

	@Override
	public String gpuFixBotonFuenteTLauncher() {
		return "TLauncher 가이드 열기";
	}

	@Override
	public String gpuFixBotonVirusTotal() {
		return "VirusTotal 분석 열기";
	}

	@Override
	public String gpuFixBotonOptimusLinux() {
		return "NVIDIA Optimus 가이드 열기";
	}

	@Override
	public String gpuFixTextoWindows() {
		return Statics.nombre_cd.obtener() + "가 Minecraft가 고성능 GPU를 사용하지 않을 수 있음을 감지했습니다.\n\n" + "Windows에서는 "
				+ "HKEY_CURRENT_USER\\\\Software\\\\Microsoft\\\\DirectX\\\\UserGpuPreferences "
				+ "에 레지스트리 키를 설정하여 javaw.exe가 전용 GPU를 사용하도록 강제할 수 있습니다.\n\n" + "GpuPreference=0 = Windows 자동 결정.\n"
				+ "GpuPreference=1 = 전력 절약 / 내장 GPU.\n" + "GpuPreference=2 = 고성능 GPU.\n\n"
				+ "이 정보의 일부는 TLauncher에서 발표한 연구와 VirusTotal에서 이용 가능한 행동 분석을 통해 얻었습니다.";
	}

	@Override
	public String gpuFixTextoLinux() {
		return Statics.nombre_cd.obtener() + "가 NVIDIA Optimus 또는 PRIME과 관련된 잠재적 문제를 감지했습니다.\n\n"
				+ "사용 중인 Linux 배포판에 따라 NVIDIA Optimus, "
				+ "nvidia-prime, switcheroo-control 또는 기타 하이브리드 시스템을 구성해야 할 수 있습니다.\n\n"
				+ "Fedora/RHEL 및 파생 버전에서는 일반적으로 RPMFusion 문서를 따르는 것이 좋습니다.\n\n" + "하단 버튼은 권장되는 공식 문서를 엽니다.";
	}

	@Override
	public String gpuFixTextoMac() {
		return Statics.nombre_cd.obtener() + "가 잠재적인 GPU 선택 문제를 감지했습니다.\n\n"
				+ "하이브리드 GPU가 있는 일부 macOS 시스템에서는 고급 시스템 설정을 통해 전용 GPU 사용을 강제할 수 있습니다.\n\n"
				+ "적용 버튼은 고성능 GPU를 우선순위화하는 명령을 실행하려고 시도합니다.";
	}

	@Override
	public String gpuFixTextoOtroSistema() {
		return Statics.nombre_cd.obtener() + "가 잠재적인 GPU 관련 문제를 감지했지만, " + "이 운영 체제에 대한 특정 구현은 존재하지 않습니다.";
	}

	@Override
	public String gpuFixLinuxManual() {
		return "Linux에서는 일반적으로 배포판, " + "NVIDIA 드라이버 및 사용된 Optimus/PRIME 시스템에 따라 수동으로 구성해야 합니다.";
	}

	@Override
	public String gpuFixSistemaNoSoportado() {
		return "자동 GPU 구성을 지원하지 않는 운영 체제입니다.";
	}

	@Override
	public String gpuFixJavaNoDetectado() {
		return "javaw.exe의 현재 경로를 감지할 수 없습니다.";
	}

	@Override
	public String gpuFixWindowsAplicado(String ruta) {
		return "GPU 설정이 다음 경로에 성공적으로 적용되었습니다:\n\n" + ruta + "\n\n" + "GpuPreference=2는 고성능 GPU를 나타냅니다.";
	}

	@Override
	public String gpuFixErrorAplicando() {
		return "GPU 설정을 적용하는 동안 오류가 발생했습니다";
	}

	@Override
	public String gpuFixMacAplicado() {
		return "고성능 GPU 설정이 적용되었습니다.";
	}

	@Override
	public String gpuFixMacError() {
		return "macOS에서 GPU 설정을 적용할 수 없습니다";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String rendimientoTitulo() {
		return "성능 관리자";
	}

	@Override
	public String rendimientoBotonSidebar() {
		return "성능";
	}

	@Override
	public String rendimientoBotonAnalizar() {
		return "성능 분석";
	}

	@Override
	public String rendimientoBotonAbrirGPU() {
		return "GPU 설정 열기";
	}

	@Override
	public String rendimientoDescripcion() {
		return "이 패널은 환경 문제, 권장되거나 위험한 mod, 그리고 성능을 향상시킬 수 있는 구성 옵션을 검토합니다. 모든 옵션이 함께 작동하는 것은 아니며, 모든 Minecraft 버전에 적합한 것도 아니고, 모든 mod 로더와 호환되는 것도 아닙니다. 괜찮습니다: 완벽한 최적화 점수가 필요하지는 않습니다.";
	}

	@Override
	public String rendimientoNotaCompatibilidad() {
		return "참고: 이러한 제안은 가능성일 뿐이며 모든 것을 적용하라는 명령이 아닙니다. 일부 옵션은 서로 충돌하거나 버전, 런처, mod 로더 또는 modpack에 적합하지 않을 수 있습니다.";
	}

	@Override
	public String rendimientoPestanaResumen() {
		return "요약";
	}

	@Override
	public String rendimientoPestanaAmbiental() {
		return "환경 문제";
	}

	@Override
	public String rendimientoPestanaMods() {
		return "권장 mod 및 위험 요소";
	}

	@Override
	public String rendimientoPestanaConfigs() {
		return "구성 옵션";
	}

	@Override
	public String rendimientoResumenTitulo() {
		return "분석 요약";
	}

	@Override
	public String rendimientoResumenAmbiental(int cantidad) {
		return "발견된 환경 문제: " + cantidad;
	}

	@Override
	public String rendimientoResumenMods(int cantidad) {
		return "발견된 mod 제안 또는 위험 요소: " + cantidad;
	}

	@Override
	public String rendimientoResumenConfigs(int cantidad) {
		return "발견된 구성 제안: " + cantidad;
	}

	@Override
	public String rendimientoResumenGPU() {
		return "GPU 문제가 감지되었습니다. 따라서 GPU 설정을 여는 버튼이 활성화되었습니다.";
	}

	@Override
	public String rendimientoSinHallazgos() {
		return "이 섹션에서 제안 사항을 찾을 수 없습니다.";
	}

	@Override
	public String rendimientoSugerencia() {
		return "제안";
	}

	@Override
	public String rendimientoColorFondo() {
		return "성능 - 배경";
	}

	@Override
	public String rendimientoColorPanel() {
		return "성능 - 패널";
	}

	@Override
	public String rendimientoColorTexto() {
		return "성능 - 텍스트";
	}

	@Override
	public String rendimientoColorTextoSecundario() {
		return "성능 - 보조 텍스트";
	}

	@Override
	public String rendimientoColorBoton() {
		return "성능 - 버튼";
	}

	@Override
	public String rendimientoColorBotonTexto() {
		return "성능 - 버튼 텍스트";
	}

	@Override
	public String rendimientoColorSeleccion() {
		return "성능 - 선택";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeDialogoCompartirPrimitiva() {
		return "충돌이 발생했습니다. 해결책이 포함된 팝업 창이 나타나지 않으면 로그를 지원 센터로 보내주십시오.";
	}

	@Override
	public String irAModoNormalEstiloTL() {
		return "일반 모드로 이동";
	}

	@Override
	public String noHayEnlacesParaCopiar() {
		return "복사할 링크가 없습니다.";
	}

	@Override
	public String error_inesperado() {
		return "예기치 않은 오류";
	}

	@Override
	public String centroDeSoporte() {
		return "지원 센터";
	}

	@Override
	public String noHayCentroSoporteConfigurado() {
		return "구성된 지원 센터가 없습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String historialMCLogs() {
		return "MCLogs 기록";
	}

	public String endpoint() {
		return "엔드포인트 (Endpoint)";
	}

	public String slug() {
		return "슬러그 (Slug)";
	}

	public String tokenEliminacion() {
		return "삭제 토큰";
	}

	public String enlace() {
		return "링크";
	}

	public String lineas() {
		return "줄 수";
	}

	public String errores() {
		return "오류";
	}

	public String eliminarRegistroMCLogs() {
		return "기록 삭제";
	}

	public String faltanDatosParaEliminarMCLogs() {
		return "슬러그 또는 삭제 토큰이 없습니다.";
	}

	public String confirmarEliminarMCLogs() {
		return "이 MCLogs 기록을 삭제하시겠습니까?";
	}

	public String registroEliminadoMCLogs() {
		return "기록이 성공적으로 삭제되었습니다.";
	}

	public String confirmar() {
		return "확인";
	}

	public String colorCampoTexto() {
		return "텍스트 필드 색상";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String historialCDPaste() {
		return "CDPaste 기록";
	}

	public String enlaceRaw() {
		return "Raw 링크";
	}

	public String tamano() {
		return "크기";
	}

	public String eliminarRegistroCDPaste() {
		return "CDPaste 기록 삭제";
	}

	public String faltanDatosParaEliminarCDPaste() {
		return "CDPaste 기록의 식별자(slug)가 없습니다.";
	}

	public String confirmarEliminarCDPaste() {
		return "이 CDPaste 기록을 삭제하시겠습니까?";
	}

	public String registroEliminadoCDPaste() {
		return "CDPaste 기록이 성공적으로 삭제되었습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String launcherGenerico() {
		return "일반";
	}

	public String launcherServidorMinecraft() {
		return "Minecraft 서버";
	}

	public String descargandoYPreparandoEnlaces() {
		return "링크 다운로드 및 준비 중...";
	}

	public String seleccioneArchivoLog() {
		return "로그 파일 선택";
	}

	public String archivoNoValido() {
		return "파일이 유효하지 않습니다.";
	}

	public String archivoSeleccionado() {
		return "선택된 파일:";
	}

	public String presioneGuardarParaAgregarAnalisis() {
		return "저장 및 닫기를 눌러 분석에 추가하십시오.";
	}

	public String errorAlCargarArchivoArrastrado() {
		return "드래그한 파일 로드 오류";
	}

	public String errorAlAbrirArchivo() {
		return "파일 열기 오류";
	}

	public String errorDosPuntos() {
		return "오류";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String eliminarRegistros() {
		return "기록 삭제";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String editorConfigsMods() {
		return "Mod 구성 편집기";
	}

	public String abrirConfig() {
		return "구성 열기";
	}

	public String guardarConfig() {
		return "구성 저장";
	}

	public String recargarConfig() {
		return "다시 로드";
	}

	public String rutaConfig() {
		return "경로";
	}

	public String tipoConfig() {
		return "유형";
	}

	public String claveConfig() {
		return "키";
	}

	public String valorConfig() {
		return "값";
	}

	public String buscarConfig() {
		return "검색";
	}

	public String sinArchivoSeleccionado() {
		return "선택된 파일이 없습니다";
	}

	public String archivoNoSoportado() {
		return "사용 가능한 엔진에서 지원하지 않는 파일입니다";
	}

	public String configGuardada() {
		return "구성이 성공적으로 저장되었습니다";
	}

	public String errorCargandoConfig() {
		return "구성 로드 중 오류 발생";
	}

	public String errorGuardandoConfig() {
		return "구성 저장 중 오류 발생";
	}

	public String seleccionarArchivoConfig() {
		return "구성 파일 선택";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String suprimirConsolaCD() {
		return Statics.nombre_cd.obtener() + " 콘솔 숨기기";
	}

	public String suprimirVerificacionDeStacktrazos() {
		return "스택 추적 검사 숨기기";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String importadorBotonFusionar() {
		return "병합";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mod() {
		return "모드";
	}

	@Override
	public String version() {
		return "버전";
	}

	@Override
	public String claseEncontrada() {
		return "클래스 발견";
	}

	@Override
	public String coincidencias() {
		return "일치 항목";
	}

	@Override
	public String resultadosDeBusqueda() {
		return "검색 결과";
	}

	@Override
	public String desconocido() {
		return "알 수 없음";
	}

	@Override
	public String desconocida() {
		return "알 수 없음";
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
		return clase + "에 대해 발견된 모드";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String entradaCarpetaInvalida(String ruta) {
		return "잘못된 폴더 항목: " + ruta;
	}

	@Override
	public String carpetaSinHashes(String ruta) {
		return "해시 값이 없는 폴더: " + ruta;
	}

	@Override
	public String noSePudoAccederCarpeta(String ruta) {
		return "폴더에 접근할 수 없습니다: " + ruta;
	}

	@Override
	public String archivoFaltanteEnCarpeta(String ruta, String subRuta) {
		return "폴더 내 파일 누락: " + ruta + "/" + subRuta;
	}

	@Override
	public String hashIncorrectoEn(String ruta, String subRuta) {
		return "잘못된 해시 값: " + ruta + "/" + subRuta;
	}

	@Override
	public String archivoNoAutorizadoEnCarpeta(String ruta, String subRuta) {
		return "폴더 내 무단 파일: " + ruta + "/" + subRuta;
	}

	@Override
	public String entradaArchivoInvalida(String ruta) {
		return "잘못된 파일 항목: " + ruta;
	}

	@Override
	public String hashFaltanteParaArchivo(String ruta) {
		return "파일 해시 값 누락: " + ruta;
	}

	@Override
	public String archivoFaltante(String ruta) {
		return "파일 누락: " + ruta;
	}

	@Override
	public String errorAlLeerArchivo(String ruta) {
		return "파일 읽기 오류: " + ruta;
	}

	@Override
	public String hashIncorrectoParaArchivo(String ruta) {
		return "파일 해시 값 불일치: " + ruta;
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String listo() {
		return "완료!";
	}

	public String error_al_cargar_plantilla_desde_disco() {
		return "디스크에서 템플릿을 로드하는 중 오류 발생: ";
	}

	public String no_se_encontro_plantilla_restablecer() {
		return "템플릿을 찾을 수 없습니다. '템플릿 재설정' 버튼을 사용하여 재설정하십시오.";
	}

	public String plantilla_guardada_en() {
		return "템플릿이 저장된 위치: ";
	}

	public String plantilla_restablecida_correctamente() {
		return "템플릿이 성공적으로 재설정되었습니다.";
	}

	public String error_al_guardar() {
		return "저장 중 오류 발생: ";
	}

	public String error_al_restablecer() {
		return "재설정 중 오류 발생: ";
	}

	public String error_al_restablecer_imagen() {
		return "이미지 재설정 중 오류 발생: ";
	}

	public String no_se_encontro_imagen_en_recurso() {
		return "리소스에서 이미지를 찾을 수 없습니다: ";
	}

	public String imagen_restablecida() {
		return "이미지 재설정됨: ";
	}

	public String editor_html() {
		return "HTML 편집기";
	}

	public String vista_previa() {
		return "미리보기";
	}

	public String configuracion_colores_imagenes() {
		return "색상 및 이미지 설정";
	}

	public String imagenes_con_ruta(String ruta) {
		return "이미지 (" + ruta + ")";
	}

	public String enlaces_imagenes_reportes_compartidos() {
		return "이미지 링크 (공유 보고서)";
	}

	public String enlaces_imagenes_reporte_compartido() {
		return "이미지 링크 (공유 보고서)";
	}

	public String url_usada_en_reportes_compartidos() {
		return "공유 보고서에서 사용되는 URL";
	}

	public String error_creando_codice_json() {
		return "codice.json 생성 중 오류 발생: ";
	}

	public String error_exportando() {
		return "내보내기 중 오류 발생: ";
	}

	public String validacion() {
		return "유효성 검사";
	}

	public String ver_codigo() {
		return "코드 보기";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String importar_instancia() {
		return "인스턴스 가져오기";
	}

	public String compartir_instancia() {
		return "인스턴스 공유";
	}

	public String error_al_cargar_mods() {
		return "모드를 로드하는 중 오류 발생.";
	}

	public String instalar() {
		return "설치";
	}

	public String mods_instalados() {
		return "설치된 모드";
	}

	public String guardar_como_archivo() {
		return "파일로 저장";
	}

	public String exportando_modpack() {
		return "모드팩 내보내는 중...";
	}

	public String modpack_exportado() {
		return "모드팩이 내보내졌습니다:\n";
	}

	public String conectando() {
		return "연결 중...";
	}

	public String esperando_descarga() {
		return "다운로드 대기 중...";
	}

	public String finalizado() {
		return "완료됨";
	}

	public String retener_dos_puntos() {
		return "유지:";
	}

	public String descargar_deps() {
		return "종속성 다운로드";
	}

	public String no_faltan_dependencias() {
		return "누락된 종속성이 없습니다.";
	}

	public String descargar_nbt_para_quests() {
		return "퀘스트용 NBT 다운로드";
	}

	public String descargar_nbt() {
		return "NBT 다운로드";
	}

	public String error_cargando_informe() {
		return "보고서 로드 중 오류: ";
	}

	@Override
	public String exportar_modpack() {
		return "모드팩 내보내기";
	}

	@Override
	public String error_exportando_modpack() {
		return "모드팩 내보내기 중 오류:\n";
	}

	@Override
	public String importador_confirmar_descargar_nbt_para_quests() {
		return "퀘스트 병합에 필요한 NBT 종속성이 다운로드됩니다.\n\n" + "그 후 클래스패스에 적용되려면 재시작이 필요할 수 있습니다.";
	}

	@Override
	public String resultado_nulo() {
		return "결과가 null입니다.";
	}

	@Override
	public String dependencia_nbt_descargada_reiniciar(String nombrePrograma) {
		return "NBT 종속성이 다운로드되었습니다.\n\n" + "SNBT 병합 시 여전히 NBT 엔진이 누락되었다고 표시되면 " + nombrePrograma + "을(를) 재시작하십시오.";
	}

	@Override
	public String no_se_pudo_descargar_dependencia_nbt() {
		return "NBT 종속성을 다운로드할 수 없습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String profilerTituloRendimiento() {
		return "성능 프로파일러";
	}

	@Override
	public String profilerEstadoActivo() {
		return "활성";
	}

	@Override
	public String profilerAyudaMinaly() {
		return "가장 느린 메서드가 상단에 표시됩니다. 막대는 누적 시간의 상대적 가중치를 보여줍니다.";
	}

	@Override
	public String profilerConfigColorPanel() {
		return "패널 색상";
	}

	@Override
	public String profilerConfigColorBarra() {
		return "막대 색상";
	}

	@Override
	public String profilerConfigUsarModeloOriginal() {
		return "원본 모델 사용";
	}

	@Override
	public String profilerColumnaClase() {
		return "클래스";
	}

	@Override
	public String profilerColumnaMetodo() {
		return "메서드";
	}

	@Override
	public String profilerColumnaLlamadas() {
		return "호출 횟수";
	}

	@Override
	public String profilerColumnaTiempoTotal() {
		return "총 시간";
	}

	@Override
	public String profilerEstadoResumen(String estado, int metodos, int top, String totalVisible) {
		return estado + " | 메서드: " + metodos + " | 상위: " + top + " | 표시된 총계: " + totalVisible;
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String samplerTituloRendimiento() {
		return "성능 샘플러";
	}

	@Override
	public String samplerAyudaEineLotta() {
		return "누적 시간이 가장 많은 메서드가 상단에 표시됩니다. 막대는 상대적 가중치를 시각적으로 보여줍니다.";
	}

	@Override
	public String samplerColumnaMuestras() {
		return "샘플 수";
	}

	@Override
	public String samplerColumnaPromedio() {
		return "평균";
	}

	@Override
	public String samplerEstadoResumen(String estado, int metodos, int top) {
		return estado + " | 메서드: " + metodos + " | 상위: " + top;
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String mostrarSelectorAplicacionPrincipal() {
		return "주 GUI의 애플리케이션 선택기";
	}

	public String mostrarBotonCDLauncherPrincipal() {
		return "주 GUI의 CDLauncher 버튼";
	}

	public String mostrarBotonCDModsPrincipal() {
		return "주 GUI의 CDMods 버튼";
	}

	public String mostrarBotonIAPrincipal() {
		return "주 GUI의 AI 버튼";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String modsInstalados() {
		return "설치된 모드";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String migradorLegacyBotonSidebar() {
		return "마이그레이션 도구";
	}

	@Override
	public String migradorLegacyTitulo() {
		return "레거시 분석기 마이그레이션 도구";
	}

	@Override
	public String migradorLegacyDescripcion() {
		return "이 마법사는 레거시 및 독점 충돌 분석기에서 현대적이고 개방적이며 유지 보수 가능한 시스템으로 구성을 이동하는 데 도움이 됩니다. 이러한 규칙을 마이그레이션하면 폐쇄형 도구에 대한 의존도를 줄이고 감사, 협업 및 커뮤니티 지원을 용이하게 합니다. 여기에 표시된 로고는 실제 로고가 아닙니다; 저희가 재미있다고 생각한 패러디입니다.";
	}

	@Override
	public String migradorLegacyCrashAssistant() {
		return "Crash Assistant 마법사";
	}

	@Override
	public String migradorCrashAssistantDescripcion() {
		return "Crash Assistant의 problematic_mods.json을 가져와 마법사를 통해 CrashDetector 형식과 결합합니다.";
	}

	@Override
	public String migradorEjecutar() {
		return "마법사 실행";
	}

	@Override
	public String migradorCompletado() {
		return "마법사가 완료되었습니다.";
	}

	@Override
	public String migradorNadaParaMigrar() {
		return "마이그레이션할 항목을 찾을 수 없습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String migradorCAUsarPrimitiva() {
		return "기본 주 GUI 사용";
	}

	@Override
	public String migradorCADeshabilitarChecks() {
		return "체크박스 비활성화";
	}

	@Override
	public String migradorCAAvisoUrlSoporteWysiwyg() {
		return "기본 GUI를 사용하지 않아 지원 링크가 마이그레이션되지 않았습니다. 지원 URL을 변경하려면 CrashDetector 설정에서 WYSIWYG 편집기를 사용하십시오.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String migradorCAAvisoNoMigrado() {
		return "경고: 구성 유형 간의 차이로 인해 검증 거부 목록은 자동으로 마이그레이션될 수 없습니다. 거기에서 Mods 목록의 Intel 및 Dif 경고를 비활성화할 수도 있습니다; CrashDetector와 마찬가지로 이러한 항목은 일반 검사로 간주됩니다. 기본 모드(primitive mode)를 활성화하지 않으면 CrashDetector 설정에서 WYSIWYG HTML 편집기를 사용하여 링크를 삽입해야 합니다. 기본 모드를 사용하면 도움말 링크가 Crash Assistant에서 자동으로 복사됩니다. 그래픽 사용자 인터페이스(GUI)에서 색상과 설정을 변경하려면 CrashDetectors 설정으로 이동하여 CDSkinCape/GUI Editor 영역에 접근하고 GUI 유형 및 특정 구현을 선택해야 합니다. 이미지는 다음 위치에서 편집할 수 있습니다: "
				+ Statics.carpeta.resolve("imagenes").toString()
				+ ". JEXL 스크립트도 마이그레이션되지 않습니다. 문자열 일치 또는 정규식을 통한 기본 분석만 필요하면 기업 설정의 ' reason 추가' 기능을 사용할 수 있습니다; 더 고급 기능이 필요하면 Java 확장 프로그램을 만들어야 합니다: https://github.com/FeatureCreepEAP/crashdetector-tutorial-extention-english";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String centroSoporteTituloCrash() {
		return "애플리케이션이 예기치 않게 종료되었습니다.";
	}

	@Override
	public String centroSoporteTextoSuperior() {
		return "이 그래픽 인터페이스는 고급 사용자(DIY)에게 권장되지 않습니다. 고급 사용자인 경우 파일 -> 설정 -> " + Statics.nombre_cd.obtener()
				+ " 설정으로 이동하여 주 인터페이스를 \"지원 센터\"에서 \"런처 스타일\"로 변경하십시오. 모드팩 작성자라면 그곳에서 이 텍스트를 변경할 수 있습니다.";
	}

	@Override
	public String centroSoporteTextoBajoTitulo() {
		return "장애 발생 전에 어떤 일이 있었는지 자세히 설명하십시오.";
	}

	@Override
	public String centroSoporteTextoAviso() {
		return "위의 텍스트를 주의 깊게 읽으십시오. 이 창을 캡처한 이미지에는 충분한 정보가 포함되어 있지 않습니다.";
	}

	@Override
	public String centroSoporteArchivosDisponibles() {
		return "사용 가능한 로그 파일";
	}

	@Override
	public String centroSoporteSubirTodoYCopiar() {
		return "모두 업로드하고 링크가 포함된 메시지 복사";
	}

	@Override
	public String centroSoportePedirAyuda() {
		return "지원 센터에 도움 요청";
	}

	@Override
	public String mostrarEnExplorador() {
		return "탐색기에서 표시";
	}

	@Override
	public String subirYCopiarEnlace() {
		return "업로드 및 링크 복사";
	}

	@Override
	public String salir() {
		return "종료";
	}

	@Override
	public String colorTextoAviso() {
		return "경고 텍스트 색상";
	}

	@Override
	public String colorBotonPrincipal() {
		return "주 버튼 색상";
	}

	@Override
	public String colorTextoBotonPrincipal() {
		return "주 버튼 텍스트 색상";
	}

	@Override
	public String anchoVentana() {
		return "창 너비";
	}

	@Override
	public String altoVentana() {
		return "창 높이";
	}

	@Override
	public String textoSuperiorPersonalizado() {
		return "사용자 정의 상단 텍스트";
	}

	@Override
	public String textoAvisoPersonalizado() {
		return "사용자 정의 경고 텍스트";
	}

	@Override
	public String textoBajoTituloPersonalizado() {
		return "제목 아래 사용자 정의 텍스트";
	}

	@Override
	public String urlSoporte() {
		return "지원 URL";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String leyProteccionDatosPersonales() {
		return "개인정보 보호법";
	}

	@Override
	public String altoFilaLog() {
		return "로그 행 높이";
	}

	@Override
	public String anchoNombreArchivo() {
		return "파일 이름 너비";
	}

	@Override
	public String anchoBotonAbrir() {
		return "열기 버튼 너비";
	}

	@Override
	public String anchoBotonExplorador() {
		return "탐색기에서 표시 버튼 너비";
	}

	@Override
	public String anchoBotonSubir() {
		return "업로드 버튼 너비";
	}

	@Override
	public String tamanoFuenteBotonPrincipal() {
		return "주 버튼 글꼴 크기";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String formatoBloqueLogs() {
		return "로그 블록 형식";
	}

	@Override
	public String formatoHeaderMensaje() {
		return "메시지 헤더 형식";
	}

	@Override
	public String formatoEstructuraMensaje() {
		return "메시지 구조 형식";
	}

	@Override
	public String formatoLineaLog() {
		return "로그 줄 형식";
	}

	@Override
	public String formatoSeparadorLogs() {
		return "로그 구분 기호";
	}

	@Override
	public String formatoModlistDiff() {
		return "모드 목록 차이 형식";
	}

	@Override
	public String ocultarTextoAviso() {
		return "경고 텍스트 숨기기";
	}

	@Override
	public String mostrarLogoCuadrado() {
		return "사각형 로고 표시";
	}

	@Override
	public String rutaLogoCuadrado() {
		return "사각형 로고 경로";
	}

	@Override
	public String tamanoLogoCuadrado() {
		return "사각형 로고 크기";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String migradorCAModoPrincipalAviso() {
		return "주 GUI를 마이그레이션하는 방법을 선택하십시오. \"centro_soporte\"는 Crash Assistant의 기본 GUI와 가장 유사하지만, 특히 DIY 사용자에게는 권장되지 않습니다. 이는 팝업 지옥과 poor한 디자인을 가지고 있기 때문이며, Crash Assistant의 레거시 환경을 마이그레이션하는 데에만 존재합니다. \"primitiva\"는 공유 목적으로만 사용되는 매우 간단한 GUI입니다. 불필요한 모든 검사를 비활성화하더라도 팝업 지옥 문제가 있으므로, DIY 사용자보다는 모드팩에만 권장됩니다. \"original\"은 현재 주 GUI를 유지하며 대부분의 사용자에게 권장되는 옵션입니다.";
	}

	@Override
	public String migradorCASitioLoggingAviso() {
		return "Crash Assistant에서 로깅 사이트를 마이그레이션할지 또는 CrashDetector의 현재 사이트를 유지할지 선택하십시오. Crash Assistant는 종종 gnomebot.dev를 사용하는데, 이는 SecureLogger, PastesDev 또는 CDPaste에 비해 권장되지 않습니다. 대부분의 사용자의 경우 현재 사이트를 유지하는 것이 좋습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String ideScriptTitulo() {
		return "스크립팅 IDE";
	}

	@Override
	public String ideScriptBotonSidebar() {
		return "스크립팅";
	}

	@Override
	public String ideScriptProyecto() {
		return "프로젝트:";
	}

	@Override
	public String ideScriptNuevo() {
		return "새로 만들기";
	}

	@Override
	public String ideScriptAbrirCarpeta() {
		return "폴더 열기";
	}

	@Override
	public String ideScriptAbrirArchivo() {
		return "파일 열기";
	}

	@Override
	public String ideScriptGuardarComo() {
		return "다른 이름으로 저장";
	}

	@Override
	public String ideScriptDescargarDeps() {
		return "종속성 다운로드";
	}

	@Override
	public String ideScriptCompletar() {
		return "자동 완성 (IntelliSense)";
	}

	@Override
	public String ideScriptExplorador() {
		return "프로젝트 탐색기";
	}

	@Override
	public String ideScriptSinArchivo() {
		return "파일 없음";
	}

	@Override
	public String ideScriptEstado(String proyecto, String archivo) {
		return proyecto + " | " + archivo;
	}

	@Override
	public String ideScriptProyectoDeshabilitadoAviso() {
		return "이 유형의 프로젝트는 GUI에 이미 존재하지만 언어 서버 또는 분석기가 추가될 때까지 비활성화되어 있습니다.";
	}

	@Override
	public String ideScriptDeshabilitadoCorto() {
		return "(비활성화됨)";
	}

	@Override
	public String ideScriptNoFaltanDependencias() {
		return "누락된 종속성이 없습니다.";
	}

	@Override
	public String ideScriptConfirmarDescargaDeps(int cantidad, String lista) {
		return "스크립트 IDE를 위해 " + cantidad + "개의 종속성이 다운로드됩니다:\n\n" + lista + "\n그 후 클래스패스에 적용되려면 재시작이 필요할 수 있습니다.";
	}

	@Override
	public String ideScriptDepsDescargadas(String mensaje) {
		return "다운로드 결과:\n\n" + mensaje + "\n\n클래스가 여전히 클래스패스에 나타나지 않으면 프로그램을 재시작하십시오.";
	}

	@Override
	public String ideScriptErrorAbrirArchivo() {
		return "파일 열기 오류";
	}

	@Override
	public String ideScriptErrorGuardarArchivo() {
		return "파일 저장 오류";
	}

	@Override
	public String ideScriptColorEditor() {
		return "편집기 색상";
	}

	@Override
	public String ideScriptColorKeyword() {
		return "키워드 색상";
	}

	@Override
	public String ideScriptColorComentario() {
		return "주석 색상";
	}

	@Override
	public String ideScriptColorCadena() {
		return "문자열 색상";
	}

	@Override
	public String ideScriptProyectoFeatureCreep() {
		return "FeatureCreep Datafied Content (DMR/JSON)";
	}

	@Override
	public String ideScriptProyectoDatapackResourcepack() {
		return "Minecraft 데이터팩 / 리소스팩 (JSON)";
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

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	public String mcpBotonSidebar() {
		return "MCP";
	}

	public String iaAbrirMcp() {
		return "MCP 열기";
	}

	public String mcpTituloVentana() {
		return "CrashDetector MCP";
	}

	public String mcpTituloPrincipal() {
		return "로컬 AI용 MCP 서버";
	}

	public String mcpPuerto() {
		return "MCP 포트:";
	}

	public String mcpDescargarDependencias() {
		return "MCP/CFR 종속성 다운로드";
	}

	public String mcpIniciarServidor() {
		return "MCP 서버 시작";
	}

	public String mcpEstadoDependenciasNoCargadas() {
		return "MCP/CFR 종속성이 로드되지 않았습니다. 버튼이 여전히 비활성화되어 있으면 다운로드하고 재시작하십시오.";
	}

	public String mcpEstadoDependenciasCargadas() {
		return "MCP/CFR 종속성이 감지되었습니다. MCP 서버를 시작할 수 있습니다.";
	}

	public String mcpDependenciasDescargadasReiniciar() {
		return "종속성이 다운로드되었습니다. 여전히 로드되지 않으면 CrashDetector를 재시작하십시오.";
	}

	public String mcpErrorDescargandoDependencias(String error) {
		return "MCP/CFR 종속성을 다운로드할 수 없습니다: " + error;
	}

	public String mcpServidorIniciado(int puerto) {
		return "MCP 서버가 127.0.0.1:" + puerto + "/mcp에서 시작되었습니다";
	}

	public String mcpErrorIniciandoServidor(String error) {
		return "MCP 서버를 시작할 수 없습니다: " + error;
	}

	public String mcpImagenNoDisponible() {
		return "MCP 이미지를 사용할 수 없습니다";
	}

	public String colorAcento() {
		return "강조 색상";
	}

	public String mcpDescripcionHtml() {
		return "<b>이 패널은 Claude Desktop, Qwen Desktop Linux, Red Hat command-line-assistant 또는 Goose와 같은 어시스턴트를 위한 로컬 MCP 서버를 시작합니다.</b>"
				+ "<br><br>" + "먼저 MCP/CFR 종속성을 다운로드하십시오. 클래스가 클래스패스에 나타나지 않으면 재시작하십시오." + "<br><br>"
				+ "<b>Claude Desktop / Qwen Desktop Linux, 예시:</b>" + "<pre>{\n" + "  \"mcpServers\": {\n"
				+ "    \"crashdetector\": {\n" + "      \"url\": \"http://127.0.0.1:8765/mcp\"\n" + "    }\n" + "  }\n"
				+ "}</pre>" + "<b>Goose / command-line-assistant:</b>" + "<pre>http://127.0.0.1:8765/mcp</pre>"
				+ "현재 이 MCP 서버는 기본적입니다. 나중에 로그 읽기, CFR 조회, mod 검토, 클래스 검색 및 충돌 설명을 위한 실제 도구를 추가할 수 있습니다.";
	}

	// Korean (Munhwaŏ / Standard Korean) (한국어)
	@Override
	public String mensajeErrorJvmDllCurseForgeG1(boolean conOverwolf) {
		String textoOverwolf = "";

		if (conOverwolf) {
			textoOverwolf = "<p>로그에는 또한 <b>Overwolf</b> 또는 관련 DLL(예: "
					+ "<b>OWClient.dll</b> 또는 <b>OWUtils.dll</b>)의 흔적이 표시됩니다. 이것 자체가 Overwolf가 원인임을 증명하지는 않지만, "
					+ "Minecraft 프로세스가 일반 바닐라 실행보다 더 수정된 환경에서 실행되고 있었음을 나타냅니다.</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "CurseForge에서 G1 가비지 컬렉션 중 jvm.dll의 네이티브 오류로 인해 Java가 종료되었습니다.</b>"
				+ "<p>로그에는 <b>jvm.dll</b> 내부의 <b>EXCEPTION_ACCESS_VIOLATION</b>이 포함되어 있으며, "
				+ "활성 스레드는 <b>GCTaskThread</b>입니다. 이는 <b>G1</b> 가비지 컬렉터가 작동하는 동안 Java가 실패했음을 의미합니다.</p>"
				+ "<p>또한 게임이 <b>CurseForge</b>가 관리하는 환경(예: CurseForge 경로, <b>DCFInstanceId</b> 또는 CurseForge launcher 마크)에서 "
				+ "시작되었음을 나타내는 흔적이 있습니다.</p>" + textoOverwolf + "<p>로그만으로 CurseForge나 Overwolf가 정확한 원인임을 증명할 수는 없습니다. "
				+ "그러나 이 패턴은 CurseForge 실행에서 자주 발생하며 <b>G1 GC</b>, 네이티브 메모리, Minecraft 라이브러리, 그래픽 드라이버, "
				+ "CurseForge가 관리하는 네이티브 폴더, 오버레이(overlays) 또는 launcher의 외부 구성 요소의 조합과 관련이 있을 수 있습니다.</p>"
				+ "<p><b>일반적인 해결 방법:</b></p>" + "<ul>"
				+ "<li>다음 JVM 인수를 추가하여 가비지 컬렉터를 변경하십시오: <b>-XX:+UseShenandoahGC</b></li>"
				+ "<li>CurseForge에서는 일반적으로 프로필 또는 launcher의 추가 Java 인수에 이를 추가합니다.</li>"
				+ "<li>CurseForge 프로필의 natives/bin 캐시를 지워 네이티브 라이브러리가 다시 추출되도록 하십시오.</li>"
				+ "<li>Java와 그래픽 드라이버를 업데이트하십시오.</li>"
				+ "<li>오버레이, 녹화 소프트웨어, 공격적인 백신 또는 게임에 주입되는 다른 도구를 사용하는 경우 일시적으로 종료해 보십시오.</li>" + "</ul>"
				+ "<p>CurseForge에서 인수를 변경하는 방법에 대한 권장 영어 튜토리얼: "
				+ "<a href='https://youtu.be/UKFWBOZxB2o'>https://youtu.be/UKFWBOZxB2o</a></p>"
				+ "<p><b>Minecraft 1.16.5 이하 주의:</b> 해당 버전은 일반적으로 Java 8을 사용합니다. "
				+ "JDK 8을 사용 중이고 Shenandoah를 사용하려면 <b>Red Hat Build of OpenJDK 8</b>을 사용하고 "
				+ "CurseForge를 해당 Java 설치 방향으로 지정해야 할 수 있습니다.</p>" + "<p>Windows에 OpenJDK 8을 설치하기 위한 Red Hat 가이드: "
				+ "<a href='https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index'>"
				+ "https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index</a></p>";
	}

	@Override
	public String nombreErrorJvmDllCurseForgeG1() {
		return "G1 GC를 사용한 CurseForge의 jvm.dll 오류";
	}

	@Override
	public String mensajeErrorFatalJVM() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>Java 가상 머신에서 치명적인 오류가 발생했습니다. 네이티브 충돌 보고서를 확인하세요.</b>";
	}

	@Override
	public String nombreErrorFatalJVM() {
		return "Java 가상 머신 치명 오류";
	}

	@Override
	public String mensajeErrorJvmDllC2Sodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Sodium 또는 유사한 mod의 코드를 컴파일하는 중 jvm.dll의 네이티브 오류로 인해 Java가 종료되었습니다.</b>"
				+ "<p>로그에는 <b>jvm.dll</b> 내부의 <b>EXCEPTION_ACCESS_VIOLATION</b>이 포함되어 있으며, "
				+ "활성 스레드는 <b>C2 CompilerThread</b>입니다. 이는 오류가 일반적인 Minecraft 예외가 아닌 "
				+ "Java의 JIT 컴파일러 내부에서 발생했음을 의미합니다.</p>"
				+ "<p>이 경우 컴파일 작업은 <b>Sodium</b>, <b>Embeddium</b>, <b>Rubidium</b> 또는 "
				+ "<b>ClonedChunkSectionCache::acquire</b>와 같은 유사한 클래스와 관련된 코드를 언급합니다.</p>" + "<p><b>권장 해결 방법:</b></p>"
				+ "<ul>"
				+ "<li><b>Sodium</b>, <b>Embeddium</b>, <b>Rubidium</b>, <b>Oculus</b> 또는 관련 렌더링 mod를 업데이트하십시오.</li>"
				+ "<li>Java 17을 업데이트하십시오. 이미 최신 버전을 사용 중이라면 Temurin, Zulu 또는 Microsoft OpenJDK와 같은 다른 배포판을 시도해 보십시오.</li>"
				+ "<li>그래픽 카드 드라이버를 업데이트하십시오.</li>"
				+ "<li>Sodium, Embeddium, Rubidium 또는 Oculus 없이 일시적으로 테스트하여 오류가 사라지는지 확인하십시오.</li>"
				+ "<li>고급 테스트로 <b>-XX:TieredStopAtLevel=1</b>을 사용하여 C2 컴파일러 사용을 줄입니다. "
				+ "이는 성능을 낮출 수 있지만 오류가 JIT 컴파일러에서 오는지 확인하는 데 도움이 됩니다.</li>" + "</ul>"
				+ "<p>이 문제는 일반적인 mod 충돌과 동일하지 않습니다. 또한 <b>GCTaskThread</b>가 활성 스레드로 나타나는 오류와도 다릅니다. "
				+ "여기의 패턴은 Java의 C2 컴파일러가 최적화된 렌더링 코드를 컴파일하는 것과 더 관련이 있습니다.</p>";
	}

	@Override
	public String nombreConflictoOverridesOpcionesSodium() {
		return "Mod que anulan opciones de Sodium";
	}

	@Override
	public String mensajeConflictoOverridesOpcionesSodium(String opcion, String fuentes) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "Dos o mas mods intentan anular la misma opcion de Sodium y el juego se cerro.</b>" + "<p>El registro contiene <b>java.lang.IllegalArgumentException</b> con <b>Multiple overrides for option</b>. Ocurre cuando dos mods asignan un valor a la misma opcion de configuracion de <b>Sodium</b>.</p>" + "<p>Opcion en conflicto: <b>" + opcion + "</b></p>" + "<p>Mods que la anulan: <b>" + fuentes + "</b></p>" + "<p><b>Solucion recomendada:</b></p><ul>" + "<li>Elimina uno de los mods listados arriba; normalmente basta con dejar solo uno que cambie opciones de Sodium.</li>" + "<li>Revisa los mods de optimizacion, ya que muchos (por ejemplo <b>Chloride</b>, <b>CWB</b>) tocan las mismas opciones.</li>" + "</ul>" + "<p>Esta comprobacion cubre cualquier mod que anule opciones de Sodium.</p>";
	}

	@Override
	public String nombreErrorJvmDllC2Sodium() {
		return "Sodium / Embeddium과 관련된 Java 네이티브 오류";
	}

	@Override
	public String mensajeErrorArchivoUsadoPorOtroProceso(String archivo) {
		String textoArchivo = "";

		if (archivo != null && archivo.length() > 0) {
			textoArchivo = "<p><b>잠긴 파일:</b> " + archivo + "</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "파일이 다른 프로세스에 의해 사용되고 있습니다.</b>"
				+ "<p>로그에는 <b>java.nio.file.FileSystemException</b> 오류가 포함되어 있으며, 이는 Windows가 "
				+ "다른 프로그램이 파일을 사용하고 있어 접근할 수 없음을 나타냅니다.</p>" + textoArchivo
				+ "<p>이는 보통 Minecraft, CurseForge, 텍스트 편집기, 바이러스 백신, OneDrive, "
				+ "동기화 프로그램, 또는 게임의 다른 인스턴스가 파일을 열어두고 있을 때 발생합니다.</p>" + "<p><b>권장 해결 방법:</b></p>" + "<ul>"
				+ "<li>Minecraft를 완전히 종료하십시오.</li>" + "<li>CurseForge를 닫았다가 다시 여십시오.</li>"
				+ "<li>작업 관리자를 확인하고 중복된 <b>javaw.exe</b>, <b>java.exe</b>, Minecraft 또는 CurseForge 프로세스를 종료하십시오.</li>"
				+ "<li>구성 파일을 열어둘 수 있는 텍스트 편집기를 닫으십시오.</li>"
				+ "<li>파일이 OneDrive, Dropbox 또는 유사한 프로그램 안에 있다면 동기화를 일시적으로 중지하십시오.</li>"
				+ "<li>문제가 계속되면 컴퓨터를 재시동하여 파일 잠금을 해제하십시오.</li>" + "</ul>"
				+ "<p>파일 잠금이 해제된 후 모드팩을 다시 시작하십시오. 잠긴 파일이 구성 파일이라면, " + "백업을 만들고 해당 파일을 재생성하는 것도 도움이 될 수 있습니다.</p>";
	}

	@Override
	public String nombreErrorArchivoUsadoPorOtroProceso() {
		return "다른 프로세스에서 사용 중인 파일";
	}

	@Override
	public String nombreErrorBetterEndPaletaChunkAgua() {
		return "BetterEnd에서 청크 팔레트 오류";
	}

	@Override
	public String mensajeErrorBetterEndPaletaChunkAgua() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "청크 렌더링 충돌에서 BetterEnd가 나타납니다.</b>" + "<p>게임이 다음을 발생시켰습니다:</p>"
				+ "<code>EntryMissingException: Missing Palette entry</code>"
				+ "<p>오류는 청크 메쉬(meshes)를 구축하는 동안 발생하며 BetterEnd가 "
				+ "<code>betterend$be_getWaterColor</code>를 통해 물 색상에 간섭합니다.</p>"
				+ "<p>이는 보통 BetterEnd, BCLib/WorldWeaver, 세계 생성, " + "또는 Sodium/유체 렌더링과의 상호작용에 문제가 있음을 나타냅니다.</p>"
				+ "<p>BetterEnd와 그 의존성을 업데이트해 보고, 일시적으로 BetterEnd 없이 테스트하며, "
				+ "충돌이 특정 청크나 생물군계 근처에서만 발생하는지 확인하십시오.</p>";
	}

	@Override
	public String detectarAutomaticamente() {
		return "자동 감지";
	}

	/*
	 * 원격 스캐너의 기본 텍스트입니다.
	 */

	public String guardAbrirEscanerNube() {
		return "VirusTotal 및 MetaDefender";
	}

	public String escanerNubeBotonLateral() {
		return "클라우드 스캐너";
	}

	public String escanerNubeTitulo() {
		return "VirusTotal 및 MetaDefender를 사용한 모드 스캐너";
	}

	public String escanerNubeMensajeRecuerdoParallelArtistProject() {
		return "여러분을 매우 그리워합니다. 여러분의 창의성, 에너지, 그리고 커뮤니티와 공유했던 모든 것이 이 프로젝트에 여전히 살아있습니다. 이 도구는 Parallel Artist Project의 추억을 소중히 간직하고 있습니다.";
	}

	public String escanerNubeAvisoPrivacidad() {
		return "알림: 해시값에 보고서가 없는 경우 JAR 파일이 선택된 공급자에게 전송됩니다. 공공 서비스에 업로드된 샘플은 보안 파트너와 공유될 수 있습니다. 병렬 처리는 계정 할당량을 증가시키지 않으며, 너무 많은 스레드는 HTTP 429 오류를 유발할 수 있습니다. 계정 조건을 검토하지 않고 비공개 또는 기밀 모드를 보내지 마십시오.";
	}

	public String escanerNubeClaveVirusTotal() {
		return "VirusTotal API 키:";
	}

	public String escanerNubeClaveMetaDefender() {
		return "MetaDefender API 키:";
	}

	public String escanerNubeNumeroHilos() {
		return "동시 스레드:";
	}

	public String escanerNubeGuardarClaves() {
		return "전역 키 저장";
	}

	public String escanerNubeEscanearVirusTotal() {
		return "VirusTotal로 스캔";
	}

	public String escanerNubeEscanearMetaDefender() {
		return "MetaDefender로 스캔";
	}

	public String escanerNubeEscanearAmbos() {
		return "둘 다 사용하여 스캔";
	}

	public String escanerNubeCancelar() {
		return "취소";
	}

	public String escanerNubeSeccionClaves() {
		return "API 키 및 실행";
	}

	public String escanerNubeSeccionResultados() {
		return "분석 결과";
	}

	public String escanerNubeClavesGuardadas() {
		return "전역 API 키가 성공적으로 저장되었습니다.";
	}

	public String escanerNubeConfirmarSubidaTitulo() {
		return "원격 분석 확인";
	}

	public String escanerNubeConfirmarSubidaMensaje() {
		return "먼저 SHA-256 해시를 조회합니다. 보고서가 없는 파일은 선택된 공급자에게 업로드됩니다. 계속하시겠습니까?";
	}

	public String escanerNubeFaltaClaveVirusTotal() {
		return "VirusTotal API 키가 없습니다.";
	}

	public String escanerNubeFaltaClaveMetaDefender() {
		return "MetaDefender API 키가 없습니다.";
	}

	public String escanerNubeSinArchivosJar() {
		return "구성된 모드 폴더에서 읽을 수 있는 JAR 파일을 찾을 수 없습니다.";
	}

	public String escanerNubeArchivoNoLegible() {
		return "파일이 존재하지 않거나 읽을 수 없습니다.";
	}

	public String escanerNubeImagenNoDisponible() {
		return "Parallel Artist Project 이미지 사용 불가";
	}

	public String escanerNubeEstadoListo() {
		return "준비됨";
	}

	public String escanerNubeEstadoEscaneando(int completados, int total) {
		return "분석 중: " + completados + " / " + total;
	}

	public String escanerNubeEstadoCompletado(int completados) {
		return "분석 완료. 완료된 작업: " + completados;
	}

	public String escanerNubeEstadoCancelado() {
		return "분석 취소됨";
	}

	public String escanerNubeProveedorVirusTotal() {
		return "VirusTotal";
	}

	public String escanerNubeProveedorMetaDefender() {
		return "MetaDefender";
	}

	public String escanerNubeProveedorDesconocido() {
		return "알 수 없는 공급자";
	}

	public String escanerNubeResultadoSinDetecciones() {
		return "감지되지 않음";
	}

	public String escanerNubeResultadoMalicioso() {
		return "악성";
	}

	public String escanerNubeResultadoSospechoso() {
		return "의심스러움";
	}

	public String escanerNubeResultadoFallido() {
		return "실패";
	}

	public String escanerNubeResultadoDesconocido() {
		return "알 수 없음";
	}

	public String escanerNubeDetalleInformeExistente() {
		return "해시 조회를 통해 결과를 얻었으며 파일은 다시 업로드되지 않았습니다.";
	}

	public String escanerNubeDetalleArchivoSubido() {
		return "해시에 보고서가 없어 분석을 위해 파일이 업로드되었습니다.";
	}

	public String escanerNubeDetalleSinEstadisticas() {
		return "공급자가 요청을 완료했지만 사용 가능한 통계를 반환하지 않았습니다.";
	}

	public String escanerNubeErrorClaveRechazada(String proveedor) {
		return proveedor + "가 API 키를 거부했거나 계정에 이 작업에 대한 권한이 없습니다.";
	}

	public String escanerNubeErrorLimite(String proveedor) {
		return proveedor + "가 계정 한도 또는 속도 제한에 도달하여 요청을 거부했습니다.";
	}

	public String escanerNubeErrorHttp(String proveedor, int codigo, String detalle) {
		String sufijo = detalle == null || detalle.trim().isEmpty() ? "" : " 세부 정보: " + detalle;
		return proveedor + "가 HTTP 코드 " + codigo + "를 반환했습니다." + sufijo;
	}

	public String escanerNubeErrorRespuestaJson(String proveedor) {
		return proveedor + "가 유효하지 않은 JSON 응답을 반환했습니다.";
	}

	public String escanerNubeErrorTiempoEspera(String proveedor) {
		return proveedor + "의 분석 시간이 초과되었습니다.";
	}

	public String escanerNubeErrorIdAnalisis() {
		return "공급자가 분석 ID를 반환하지 않았습니다.";
	}

	public String escanerNubeErrorUrlSubidaVirusTotal() {
		return "VirusTotal이 대형 파일 업로드 URL을 반환하지 않았습니다.";
	}

	public String escanerNubeErrorUrlSubidaNoSegura() {
		return "공급자가 HTTPS를 사용하지 않는 업로드 URL을 반환했습니다.";
	}

	public String escanerNubeErrorDesconocido() {
		return "분석 중 알 수 없는 오류가 발생했습니다.";
	}

	public String escanerNubeColProveedor() {
		return "공급자";
	}

	public String escanerNubeColArchivo() {
		return "파일";
	}

	public String escanerNubeColEstado() {
		return "상태";
	}

	public String escanerNubeColDetecciones() {
		return "감지 수";
	}

	public String escanerNubeColMotores() {
		return "엔진";
	}

	public String escanerNubeColSha256() {
		return "SHA-256";
	}

	public String escanerNubeColDetalle() {
		return "세부 정보";
	}

	public String escanerNubeColorFondo() {
		return "클라우드 스캐너: 배경색";
	}

	public String escanerNubeColorPanel() {
		return "클라우드 스캐너: 패널 색상";
	}

	public String escanerNubeColorPanelClaro() {
		return "클라우드 스캐너: 밝은 패널 색상";
	}

	public String escanerNubeColorTexto() {
		return "클라우드 스캐너: 텍스트 색상";
	}

	public String escanerNubeColorTextoSecundario() {
		return "클라우드 스캐너: 보조 텍스트 색상";
	}

	public String escanerNubeColorCampo() {
		return "클라우드 스캐너: 필드 색상";
	}

	public String escanerNubeColorCampoTexto() {
		return "클라우드 스캐너: 필드 텍스트 색상";
	}

	public String escanerNubeColorVirusTotal() {
		return "클라우드 스캐너: VirusTotal 강조색";
	}

	public String escanerNubeColorMetaDefender() {
		return "클라우드 스캐너: MetaDefender 강조색";
	}

	public String escanerNubeColorAmbos() {
		return "클라우드 스캐너: 결합 강조색";
	}

	public String escanerNubeColorAdvertencia() {
		return "클라우드 스캐너: 경고 색상";
	}

	public String escanerNubeColorTabla() {
		return "클라우드 스캐너: 테이블 색상";
	}

	public String escanerNubeColorTablaTexto() {
		return "클라우드 스캐너: 테이블 텍스트 색상";
	}

	public String escanerNubeColorSeleccion() {
		return "클라우드 스캐너: 선택 색상";
	}

	public String escanerNubeColorSeleccionTexto() {
		return "클라우드 스캐너: 선택된 텍스트 색상";
	}

	public String escanerNubeColorBorde() {
		return "클라우드 스캐너: 테두리 색상";
	}

	@Override
	public String controlJVMDisponible() {
		return "로컬 JVM 진단 채널을 사용할 수 있습니다.";
	}

	@Override
	public String controlJVMGcAceptado() {
		return "JVM이 가비지 컬렉션 요청을 받았습니다. System.gc()는 최선의 노력을 다하는 요청이며, JVM은 수행할 작업량을 결정할 수 있습니다.";
	}

	@Override
	public String controlJVMHeapDumpCreado(String ruta) {
		return "힙 덤프가 다음 위치에 생성되었습니다:\n" + ruta;
	}

	@Override
	public String controlJVMCrashAceptado() {
		return "JVM이 진단 충돌 요청을 수락했습니다. 프로세스가 종료되며 HotSpot이 hs_err_pid 파일을 생성하려고 시도합니다.";
	}

	@Override
	public String controlJVMNoDisponible() {
		return "모니터링 중인 JVM의 로컬 진단 채널에 연결할 수 없습니다. 이 기능은 CrashDetector가 게임 프로세스 내에서 로드된 경우에만 사용할 수 있습니다.";
	}

	@Override
	public String controlJVMNoAutorizado() {
		return "로컬 토큰이 유효하지 않아 JVM이 진단 요청을 거부했습니다.";
	}

	@Override
	public String controlJVMError(String detalle) {
		return detalle == null || detalle.trim().isEmpty() ? "JVM 진단 작업이 실패했습니다." : "JVM 진단 작업이 실패했습니다:\n" + detalle;
	}

	@Override
	public String consolaCrearHsErr() {
		return "충돌 유발 및 hs_err 생성";
	}

	@Override
	public String consolaEjecutarGc() {
		return "가비지 컬렉션 요청";
	}

	@Override
	public String consolaHeapDump() {
		return "힙 덤프";
	}

	@Override
	public String consolaBajar() {
		return "콘솔 끝으로 이동";
	}

	@Override
	public String consolaCompartirLogs() {
		return "로그 공유";
	}

	@Override
	public String consolaDetenerProceso() {
		return "프로세스 중지";
	}

	@Override
	public String consolaAdvertenciaCrashHsErr() {
		return "이 작업은 의도적으로 게임 JVM에서 치명적인 네이티브 오류를 발생시킵니다. 프로세스가 즉시 종료되며 저장되지 않은 진행 상황은 모두 손실됩니다. HotSpot은 작업 디렉터리 또는 임시 폴더에 hs_err_pid 파일을 작성하려고 시도합니다. 계속하시겠습니까?";
	}

	@Override
	public String consolaGenerarHeapDump() {
		return "힙 덤프 생성";
	}

	@Override
	public String consolaAbrirVisorHeapDump() {
		return "힙 덤프 뷰어 열기";
	}

	@Override
	public String consolaHeapDumpAccion() {
		return "모니터링 중인 JVM의 힙 덤프를 생성하거나 기존 덤프를 가져오기 위해 뷰어를 열 수 있습니다.";
	}

	@Override
	public String consolaAdvertenciaHeapDump() {
		return "힙 덤프는 매우 클 수 있으며 작성 중 게임을 일시 정지시킬 수 있습니다. 또한 메모리에 있는 사용자 이름, 경로, 메시지, 주소, 키, 비밀번호 또는 액세스 토큰을 포함한 민감한 정보를 포함할 수 있습니다. 파일을 주의해서 저장하고 공유하십시오.";
	}

	@Override
	public String consolaHeapDumpSoloVivos() {
		return "살아있고 도달 가능한 객체만 포함";
	}

	@Override
	public String consolaGuardarHeapDump() {
		return "힙 덤프 저장";
	}

	@Override
	public String consolaHeapDumpSobrescribir(String ruta) {
		return "파일이 이미 존재하며 HotSpot이 이를 덮어쓸 수 없습니다:\n" + ruta + "\n\n새 힙 덤프를 생성하기 전에 삭제하시겠습니까?";
	}

	@Override
	public String consolaHeapDumpAbrirDespues() {
		return "힙 덤프가 완료되었습니다. 지금 뷰어에서 열겠습니까?";
	}

	@Override
	public String consolaDiagnosticoJVM() {
		return "JVM 진단";
	}

	@Override
	public String heapVisorTitulo() {
		return "힙 덤프 뷰어";
	}

	@Override
	public String heapVisorDescripcion() {
		return "HPROF 파일을 가져와서 가장 많은 추정 얕은 메모리를 차지하는 클래스, 패키지 및 모드를 확인합니다. 빠른 분석은 보유 크기나 지배자 트리를 계산하지 않지만, 덤프의 모든 객체를 메모리에 로드하지 않고도 대형 소비자를 찾을 수 있게 해줍니다.";
	}

	@Override
	public String heapVisorAyudaArbol() {
		return "클래스 탭은 추정 얕은 메모리별로 유형을 정렬합니다. 모드 및 패키지 탭은 여러 수준(JAR 또는 라이브러리, 패키지 및 클래스)을 확장할 수 있게 해줍니다. 식별 옵션이 활성화되면 클래스는 마지막 모드 폴더의 JAR과 연관됩니다.";
	}

	@Override
	public String heapVisorSeleccionarArchivo() {
		return "HPROF 힙 덤프 선택";
	}

	@Override
	public String heapVisorAnalisisEnCurso() {
		return "이미 힙 덤프 분석이 진행 중입니다.";
	}

	@Override
	public String heapVisorArchivoNoValido() {
		return "선택한 파일이 존재하지 않거나 읽을 수 없습니다.";
	}

	@Override
	public String heapVisorAnalizando(String archivo) {
		return "" + archivo + " 분석 중...";
	}

	@Override
	public String heapVisorProgreso(int porcentaje, String detalle) {
		return "힙 덤프 분석 중: " + porcentaje + "% — " + detalle;
	}

	@Override
	public String heapVisorListo(String memoria, long objetos) {
		return "준비됨: " + objetos + "개의 객체 또는 배열에서 추정 얕은 메모리 " + memoria;
	}

	@Override
	public String heapVisorCancelado() {
		return "분석이 취소되었습니다.";
	}

	@Override
	public String heapVisorError() {
		return "힙 덤프 분석이 실패했습니다.";
	}

	@Override
	public String heapVisorErrorDetalle(String detalle) {
		return "힙 덤프를 분석할 수 없습니다:\n" + detalle;
	}

	@Override
	public String heapVisorRaiz() {
		return "힙";
	}

	@Override
	public String heapVisorSinMod() {
		return "식별된 모드 없음";
	}

	@Override
	public String heapVisorImportar() {
		return "HPROF 가져오기";
	}

	@Override
	public String heapVisorCancelar() {
		return "분석 취소";
	}

	@Override
	public String heapVisorExpandir() {
		return "4단계까지 확장";
	}

	@Override
	public String heapVisorContraer() {
		return "모두 축소";
	}

	@Override
	public String heapVisorIdentificarMods() {
		return "클래스를 모드 JAR과 연관";
	}

	@Override
	public String heapVisorPestanaClases() {
		return "클래스";
	}

	@Override
	public String heapVisorPestanaMods() {
		return "모드 및 패키지";
	}

	@Override
	public String heapVisorColClase() {
		return "클래스";
	}

	@Override
	public String heapVisorColMod() {
		return "모드 또는 라이브러리";
	}

	@Override
	public String heapVisorColInstancias() {
		return "인스턴스";
	}

	@Override
	public String heapVisorColMemoria() {
		return "추정 바이트";
	}

	@Override
	public String heapVisorColPorcentaje() {
		return "백분율";
	}

	@Override
	public String heapVisorDetalleNodo(long instancias, String memoria) {
		return instancias + " 인스턴스 — " + memoria;
	}

	@Override
	public String heapVisorImagenAlternativa() {
		return "이란 선택";
	}

	@Override
	public String heapVisorColorTextoClaro() {
		return "힙 뷰어 밝은 텍스트";
	}

	@Override
	public String heapVisorColorVerde() {
		return "힙 뷰어 녹색";
	}

	@Override
	public String heapVisorColorRojo() {
		return "힙 뷰어 빨간색";
	}

	@Override
	public String heapVisorColorTabla() {
		return "힙 뷰어 테이블 배경";
	}

	@Override
	public String heapVisorColorSeleccion() {
		return "힙 뷰어 선택";
	}

	@Override
	public String heapVisorColorBorde() {
		return "힙 뷰어 테두리";
	}

	@Override
	public String heapVisorGrupoMinecraft() {
		return "마인크래프트";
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
		return "배열";
	}

	@Override
	public String heapVisorClaseDesconocida() {
		return "알 수 없는 클래스";
	}

	@Override
	public String heapVisorClaseId(String idHexadecimal) {
		return "클래스 0x" + idHexadecimal;
	}

	@Override
	public String heapVisorTipoPrimitivoDesconocido() {
		return "알 수 없는 기본 유형";
	}

	@Override
	public String consolaCancelar() {
		return "취소";
	}

	@Override
	public String bittorrentActualizar() {
		return "업데이트";
	}

	@Override
	public String bittorrentArchivoCompartirDebeSerZip() {
		return "BitTorrent는 인스턴스 공유 기능에서 내보낸 ZIP 파일만 지원합니다.";
	}

	@Override
	public String bittorrentArchivoCompartirNoValido() {
		return "공유하려는 파일이 존재하지 않거나 읽을 수 없습니다.";
	}

	@Override
	public String bittorrentArchivoTorrent() {
		return ".torrent 파일";
	}

	@Override
	public String bittorrentArchivoTorrentSalida() {
		return ".torrent 저장 이름";
	}

	@Override
	public String bittorrentColDescargado() {
		return "다운로드됨";
	}

	@Override
	public String bittorrentColEstado() {
		return "상태";
	}

	@Override
	public String bittorrentColNombre() {
		return "이름";
	}

	@Override
	public String bittorrentColPares() {
		return "피어";
	}

	@Override
	public String bittorrentColProgreso() {
		return "진행률";
	}

	@Override
	public String bittorrentColSubido() {
		return "업로드됨";
	}

	@Override
	public String bittorrentColTipo() {
		return "유형";
	}

	@Override
	public String bittorrentColorAcento() {
		return "BitTorrent 클라이언트 강조색";
	}

	@Override
	public String bittorrentColorAcentoSecundario() {
		return "BitTorrent 클라이언트 보조 강조색";
	}

	@Override
	public String bittorrentColorBorde() {
		return "BitTorrent 클라이언트 테두리";
	}

	@Override
	public String bittorrentColorFondo() {
		return "BitTorrent 클라이언트 배경";
	}

	@Override
	public String bittorrentColorPanel() {
		return "BitTorrent 클라이언트 패널";
	}

	@Override
	public String bittorrentColorPanelClaro() {
		return "BitTorrent 클라이언트 밝은 패널";
	}

	@Override
	public String bittorrentColorSeleccion() {
		return "BitTorrent 클라이언트 선택";
	}

	@Override
	public String bittorrentColorTexto() {
		return "BitTorrent 클라이언트 밝은 텍스트";
	}

	@Override
	public String bittorrentColorTextoOscuro() {
		return "BitTorrent 클라이언트 어두운 텍스트";
	}

	@Override
	public String bittorrentComentarioTorrent() {
		return "CrashDetector를 통한 진단 및 기술 지원을 위해 공유된 파일입니다.";
	}

	@Override
	public String bittorrentConfiguracionGuardada() {
		return "BitTorrent 설정이 저장되었습니다. 포트, DHT, PEX 및 로컬 발견 변경 사항은 애플리케이션 재시작 후 새로운 런타임에 적용됩니다.";
	}

	@Override
	public String bittorrentConfirmarPrivacidad() {
		return "개인정보 보호 경고를 이해하며 이 P2P 전송을 승인합니다.";
	}

	@Override
	public String bittorrentCopiarMagnet() {
		return "마그넷 링크 복사";
	}

	@Override
	public String bittorrentCrearCompartir() {
		return ".torrent 생성 및 공유 시작";
	}

	@Override
	public String bittorrentDebeAceptarPrivacidad() {
		return "BitTorrent 전송을 시작하기 전에 개인정보 보호 경고를 읽고 수락해야 합니다.";
	}

	@Override
	public String bittorrentDestino() {
		return "다운로드 폴더";
	}

	@Override
	public String bittorrentDestinoNoValido() {
		return "유효하고 쓰기 가능한 다운로드 폴더를 선택하십시오.";
	}

	@Override
	public String bittorrentDetenerSeleccionada() {
		return "선택한 전송 중지";
	}

	@Override
	public String bittorrentElegirDestino() {
		return "다운로드 폴더 선택";
	}

	@Override
	public String bittorrentElegirOrigen() {
		return "공유할 파일 또는 폴더 선택";
	}

	@Override
	public String bittorrentElegirTorrent() {
		return ".torrent 파일 선택";
	}

	@Override
	public String bittorrentErrorCrearComparticion() {
		return "BitTorrent 공유를 생성하거나 시작할 수 없습니다.";
	}

	@Override
	public String bittorrentErrorDetalle(String detalle) {
		return "BitTorrent 작업을 완료할 수 없습니다:\n" + detalle;
	}

	@Override
	public String bittorrentEstadoCompartiendo() {
		return "공유 중";
	}

	@Override
	public String bittorrentEstadoDescargando() {
		return "다운로드 중";
	}

	@Override
	public String bittorrentEstadoDetenido() {
		return "중지됨";
	}

	@Override
	public String bittorrentEstadoError() {
		return "오류";
	}

	@Override
	public String bittorrentEstadoIniciando() {
		return "시작 중";
	}

	@Override
	public String bittorrentEtiquetaTipo() {
		return "BitTorrent";
	}

	@Override
	public String bittorrentExaminar() {
		return "찾아보기...";
	}

	@Override
	public String bittorrentFaltaTorrentOMagnet() {
		return "마그넷 링크를 붙여넣거나 .torrent 파일을 선택하십시오.";
	}

	@Override
	public String bittorrentGuardarConfiguracion() {
		return "트래커 및 옵션 저장";
	}

	@Override
	public String bittorrentGuardarTorrent() {
		return ".torrent 파일 저장";
	}

	@Override
	public String bittorrentHilosHash() {
		return "검증 스레드";
	}

	@Override
	public String bittorrentImagenAlternativa() {
		return "Holostars English";
	}

	@Override
	public String bittorrentIniciarDescarga() {
		return "다운로드 시작";
	}

	@Override
	public String bittorrentMagnet() {
		return "마그넷 링크";
	}

	@Override
	public String bittorrentMagnetCopiado() {
		return "마그넷 링크가 클립보드에 복사되었습니다.";
	}

	@Override
	public String bittorrentMagnetNoValido() {
		return "마그넷 링크가 유효하지 않거나 BitTorrent info-hash를 포함하지 않습니다.";
	}

	@Override
	public String bittorrentOrigen() {
		return "원본 파일 또는 폴더";
	}

	@Override
	public String bittorrentOrigenNoValido() {
		return "유효한 원본 파일 또는 폴더를 선택하십시오.";
	}

	@Override
	public String bittorrentOrigenVacio() {
		return "선택한 파일 또는 폴더에 공유할 데이터가 없습니다.";
	}

	@Override
	public String bittorrentPestanaAbrir() {
		return ".torrent 또는 마그넷 링크 열기";
	}

	@Override
	public String bittorrentPestanaConfiguracion() {
		return "개인정보 보호 및 트래커";
	}

	@Override
	public String bittorrentPestanaCrear() {
		return "생성 및 공유";
	}

	@Override
	public String bittorrentPestanaTransferencias() {
		return "전송";
	}

	@Override
	public String bittorrentPrivacidadAdvertencia() {
		return "개인정보 보호 경고: BitTorrent는 엔드투엔드 개인 업로드가 아닌 피어 투 피어 네트워크입니다. 귀하의 공개 IP 주소는 구성된 트래커와 전송에 참여하는 피어에게 표시됩니다. 파일 및 폴더 이름, 크기 및 .torrent 구조는 .torrent 또는 마그넷 링크를 받는 모든 사람에게 표시될 수 있습니다. 이 종속성 없는 버전은 사용자가 구성한 트래커만 사용합니다. DHT, PEX 또는 로컬 발견을 활성화하지 않습니다. 공유하기 전에 내용을 검토하고 액세스 토큰, 비밀번호, 쿠키, 키, 세션, 개인 데이터 및 민감한 로그를 삭제하십시오. 마그넷 링크 또는 .torrent는 승인된 지원팀과만 공유하고 귀하가 유일한 시더인 동안 애플리케이션을 열어 두십시오.";
	}

	@Override
	public String bittorrentPrivacidadTitulo() {
		return "BitTorrent 개인정보 보호";
	}

	@Override
	public String bittorrentPuerto() {
		return "BitTorrent 포트";
	}

	@Override
	public String bittorrentSeguirCompartiendo() {
		return "다운로드 완료 후 계속 공유";
	}

	@Override
	public String bittorrentSobrescribirTorrent(String ruta) {
		return ".torrent 파일이 이미 있습니다:\n" + ruta + "\n\n덮어쓰시겠습니까?";
	}

	@Override
	public String bittorrentTipoDescarga() {
		return "다운로드";
	}

	@Override
	public String bittorrentTipoSemilla() {
		return "시딩";
	}

	@Override
	public String bittorrentTitulo() {
		return "BitTorrent 클라이언트 — Holostars EN";
	}

	@Override
	public String bittorrentTorrentCreado(String ruta) {
		return ".torrent 파일이 생성되고 시딩이 시작되었습니다:\n" + ruta + "\n\n지원팀이 다운로드를 완료할 때까지 CrashDetector를 열어 두십시오.";
	}

	@Override
	public String bittorrentTorrentNoValido() {
		return ".torrent 파일에 유효한 bencode가 포함되어 있지 않습니다.";
	}

	@Override
	public String bittorrentTorrentSinInfo() {
		return ".torrent 파일에 필요한 info 딕셔너리가 포함되어 있지 않습니다.";
	}

	@Override
	public String bittorrentTrackerNoValido(String tracker) {
		return "유효하지 않은 트래커: " + tracker + "\nhttp, https 또는 udp URL만 허용됩니다.";
	}

	@Override
	public String bittorrentTrackers() {
		return "트래커, 줄당 하나";
	}

	@Override
	public String bittorrentTrackersConfig() {
		return "사용자 정의 BitTorrent 트래커";
	}

	@Override
	public String bittorrentTransferenciaIniciada() {
		return "BitTorrent 전송이 시작되었습니다.";
	}

	@Override
	public String bittorrentUsarDht() {
		return "DHT 및 공용 라우터를 사용하여 피어 찾기";
	}

	@Override
	public String bittorrentUsarLsd() {
		return "LAN 네트워크에서 로컬 피어 발견 사용";
	}

	@Override
	public String bittorrentUsarPex() {
		return "클라이언트 간 피어 교환 허용";
	}

	@Override
	public String bittorrentSinTrackersNiDht() {
		return "마그넷 기반 BitTorrent 공유를 생성하거나 열기 전에 최소한 하나의 HTTP, HTTPS 또는 UDP 트래커를 구성하십시오.";
	}

	@Override
	public String bittorrentNombreTorrentPorDefecto() {
		return "torrent";
	}

	@Override
	public String bittorrentNombreArchivoPorDefecto() {
		return "파일";
	}

	@Override
	public String gitAvanzadoTipo() {
		return "고급 Git 클라이언트";
	}

	@Override
	public String jgitAbrirClienteAvanzado() {
		return "고급 Git 클라이언트 열기";
	}

	@Override
	public String gitAvanzadoTitulo() {
		return "고급 Git 클라이언트 — Wendy Mizumi: Lost Media";
	}

	@Override
	public String gitAvanzadoSerieLostMedia() {
		return "Wendy Mizumi — Lost Media / 현재 저장소 아카이브";
	}

	@Override
	public String gitAvanzadoRepositorio() {
		return "저장소";
	}

	@Override
	public String gitAvanzadoRama() {
		return "브랜치";
	}

	@Override
	public String gitAvanzadoActualizar() {
		return "새로 고침";
	}

	@Override
	public String gitAvanzadoFetch() {
		return "가져오기";
	}

	@Override
	public String gitAvanzadoPull() {
		return "풀";
	}

	@Override
	public String gitAvanzadoPush() {
		return "푸시";
	}

	@Override
	public String gitAvanzadoNuevaRama() {
		return "새 브랜치";
	}

	@Override
	public String gitAvanzadoHistorial() {
		return "커밋 기록";
	}

	@Override
	public String gitAvanzadoNoPreparados() {
		return "스테이징되지 않은 변경 사항";
	}

	@Override
	public String gitAvanzadoPreparados() {
		return "스테이징된 변경 사항";
	}

	@Override
	public String gitAvanzadoPrepararSeleccion() {
		return "선택 항목 스테이징";
	}

	@Override
	public String gitAvanzadoPrepararTodo() {
		return "모두 스테이징";
	}

	@Override
	public String gitAvanzadoQuitarSeleccion() {
		return "선택 항목 스테이징 해제";
	}

	@Override
	public String gitAvanzadoQuitarTodo() {
		return "모두 스테이징 해제";
	}

	@Override
	public String gitAvanzadoVerDiff() {
		return "차이 보기";
	}

	@Override
	public String gitAvanzadoVerBlame() {
		return "Blame 보기";
	}

	@Override
	public String gitAvanzadoMensajeCommit() {
		return "커밋 메시지";
	}

	@Override
	public String gitAvanzadoCommit() {
		return "커밋 만들기";
	}

	@Override
	public String gitAvanzadoDiff() {
		return "차이";
	}

	@Override
	public String gitAvanzadoBlame() {
		return "Blame";
	}

	@Override
	public String gitAvanzadoActividad() {
		return "활동";
	}

	@Override
	public String gitAvanzadoActualizando() {
		return "현재 저장소를 새로 고치는 중...";
	}

	@Override
	public String gitAvanzadoJGitNoDisponible() {
		return "JGit을 사용할 수 없습니다. 일반 Git GUI에서 종속성을 설치한 뒤 애플리케이션을 다시 시작하십시오.";
	}

	@Override
	public String gitAvanzadoRepositorioRequerido() {
		return "고급 클라이언트는 일반 Git GUI에서 현재 인스턴스의 저장소를 만든 뒤에만 열 수 있습니다.";
	}

	@Override
	public String gitAvanzadoEstadoResumen(int noPreparados, int preparados, int commits) {
		return "스테이징되지 않음: " + noPreparados + " | 스테이징됨: " + preparados + " | 표시된 커밋: " + commits;
	}

	@Override
	public String gitAvanzadoMensajeRequerido() {
		return "커밋 메시지를 입력하십시오.";
	}

	@Override
	public String gitAvanzadoNombreNuevaRama() {
		return "새 브랜치 이름:";
	}

	@Override
	public String gitAvanzadoConfirmarCambioRama(String rama) {
		return "브랜치 '" + rama + "'(으)로 전환하시겠습니까? 로컬 변경 사항이 브랜치 전환과 호환되어야 합니다.";
	}

	@Override
	public String gitAvanzadoErrorOperacion() {
		return "Git 작업을 완료하지 못했습니다. 활동 탭과 CrashDetector 로그를 확인하십시오.";
	}

	@Override
	public String gitAvanzadoOperacionCompletada() {
		return "작업이 완료되었습니다.";
	}

	@Override
	public String gitAvanzadoOperacionFallida() {
		return "작업에 실패했습니다.";
	}

	@Override
	public String gitAvanzadoActividadActualizado() {
		return "상태와 기록을 새로 고쳤습니다.";
	}

	@Override
	public String gitAvanzadoActividadFetch() {
		return "원격 참조를 가져오는 중...";
	}

	@Override
	public String gitAvanzadoActividadPull() {
		return "변경 사항을 다운로드하고 통합하는 중...";
	}

	@Override
	public String gitAvanzadoActividadPush() {
		return "커밋을 원격 저장소로 푸시하는 중...";
	}

	@Override
	public String gitAvanzadoActividadPreparar() {
		return "선택한 파일을 스테이징하는 중...";
	}

	@Override
	public String gitAvanzadoActividadPrepararTodo() {
		return "모든 변경 사항을 스테이징하는 중...";
	}

	@Override
	public String gitAvanzadoActividadQuitarPreparacion() {
		return "선택한 파일의 스테이징을 해제하는 중...";
	}

	@Override
	public String gitAvanzadoActividadQuitarTodo() {
		return "스테이징 영역을 비우는 중...";
	}

	@Override
	public String gitAvanzadoActividadCommit() {
		return "커밋을 만드는 중...";
	}

	@Override
	public String gitAvanzadoActividadCrearRama(String rama) {
		return "브랜치 '" + rama + "'을(를) 만들고 전환하는 중...";
	}

	@Override
	public String gitAvanzadoActividadCambiarRama(String rama) {
		return "브랜치 '" + rama + "'(으)로 전환하는 중...";
	}

	@Override
	public String gitAvanzadoColEstado() {
		return "상태";
	}

	@Override
	public String gitAvanzadoColRuta() {
		return "경로";
	}

	@Override
	public String gitAvanzadoColHash() {
		return "해시";
	}

	@Override
	public String gitAvanzadoColFecha() {
		return "날짜";
	}

	@Override
	public String gitAvanzadoColAutor() {
		return "작성자";
	}

	@Override
	public String gitAvanzadoColMensaje() {
		return "메시지";
	}

	@Override
	public String gitAvanzadoEstadoAgregado() {
		return "추가됨";
	}

	@Override
	public String gitAvanzadoEstadoModificado() {
		return "수정됨";
	}

	@Override
	public String gitAvanzadoEstadoEliminado() {
		return "삭제됨";
	}

	@Override
	public String gitAvanzadoEstadoNoRastreado() {
		return "추적되지 않음";
	}

	@Override
	public String gitAvanzadoEstadoConflicto() {
		return "충돌";
	}

	@Override
	public String gitAvanzadoEstadoRenombrado() {
		return "이름 변경됨";
	}

	@Override
	public String gitAvanzadoWendyImagenAlternativa() {
		return "Wendy Mizumi — Lost Media";
	}

	@Override
	public String gitAvanzadoColorFondo() {
		return "고급 Git — Lost Media 배경";
	}

	@Override
	public String gitAvanzadoColorPanel() {
		return "고급 Git — 패널";
	}

	@Override
	public String gitAvanzadoColorPanelSecundario() {
		return "고급 Git — 보조 패널";
	}

	@Override
	public String gitAvanzadoColorTexto() {
		return "고급 Git — 텍스트";
	}

	@Override
	public String gitAvanzadoColorTextoSuave() {
		return "고급 Git — 흐린 텍스트";
	}

	@Override
	public String gitAvanzadoColorAzul() {
		return "고급 Git — 아카이브 파랑";
	}

	@Override
	public String gitAvanzadoColorRosa() {
		return "고급 Git — 리본 분홍";
	}

	@Override
	public String gitAvanzadoColorBorde() {
		return "고급 Git — 테두리";
	}

	@Override
	public String gitAvanzadoColorTabla() {
		return "고급 Git — 표";
	}

	@Override
	public String gitAvanzadoColorSeleccion() {
		return "고급 Git — 선택";
	}

	@Override
	public String gitAvanzadoColorDiff() {
		return "고급 Git — 차이 배경";
	}

	@Override
	public String gitAvanzadoColorBoton() {
		return "고급 Git — 버튼";
	}

	@Override
	public String transferidorClasesTitulo() {
		return "클래스 전송기 — Eon of Stars";
	}

	@Override
	public String transferidorClasesDescripcion() {
		return "관찰 중인 프로세스에 로드된 클래스 이름을 점 또는 슬래시로 입력하십시오. CrashDetector가 JVM에서 현재 바이트를 요청하며, 검색기는 JAR의 바이트보다 이를 먼저 사용합니다. 복사본은 메모리에만 존재하고 프로세스가 바뀌면 자동으로 삭제됩니다.";
	}

	@Override
	public String transferidorClasesNombreClase() {
		return "클래스 이름";
	}

	@Override
	public String transferidorClasesTransferir() {
		return "클래스 전송";
	}

	@Override
	public String transferidorClasesLimpiar() {
		return "전송된 클래스 지우기";
	}

	@Override
	public String transferidorClasesSolicitando(String nombreClase) {
		return "관찰 중인 JVM에 " + nombreClase + " 요청 중...";
	}

	@Override
	public String transferidorClasesExito(String nombreClase, int bytes) {
		return "클래스 전송 완료: " + nombreClase + " (" + bytes + "바이트).";
	}

	@Override
	public String transferidorClasesError(String detalle) {
		return "클래스를 전송할 수 없습니다: " + detalle;
	}

	@Override
	public String consolaAbrirTransferidorClases() {
		return "클래스 전송기 열기";
	}

	@Override
	public String generadorParchesTitulo() {
		return "패치 생성기 — JKT48V";
	}

	@Override
	public String generadorParchesBotonSidebar() {
		return "패치 생성기";
	}

	@Override
	public String generadorParchesDescripcion() {
		return "CrashDetector 확장용 Java 프로젝트를 만들고 AI가 MCP를 통해 패치를 편집하도록 하며 현재 classpath로 JAR을 컴파일합니다.";
	}

	@Override
	public String generadorParchesDirectorio() {
		return "프로젝트 폴더";
	}

	@Override
	public String generadorParchesNombre() {
		return "프로젝트 이름";
	}

	@Override
	public String generadorParchesPaquete() {
		return "기본 패키지";
	}

	@Override
	public String generadorParchesClaseObjetivo() {
		return "대상 클래스";
	}

	@Override
	public String generadorParchesJdk() {
		return "JDK 경로";
	}

	@Override
	public String generadorParchesSeleccionar() {
		return "선택…";
	}

	@Override
	public String generadorParchesDescargarRedHat() {
		return "Red Hat JDK 다운로드";
	}

	@Override
	public String generadorParchesDescargarTribble() {
		return "Tribble/Tribblix JDK 다운로드";
	}

	@Override
	public String generadorParchesCrear() {
		return "프로젝트 만들기";
	}

	@Override
	public String generadorParchesCompilar() {
		return "JAR 컴파일";
	}

	@Override
	public String generadorParchesAbrirCarpeta() {
		return "폴더 열기";
	}

	@Override
	public String generadorParchesListo() {
		return "준비됨.";
	}

	@Override
	public String generadorParchesCreando() {
		return "프로젝트 만드는 중…";
	}

	@Override
	public String generadorParchesCompilando() {
		return "프로젝트 컴파일 중…";
	}

	@Override
	public String generadorParchesCreado(String ruta) {
		return "프로젝트 생성 위치: " + ruta;
	}

	@Override
	public String generadorParchesCompilado(String ruta) {
		return "JAR 컴파일 위치: " + ruta;
	}

	@Override
	public String generadorParchesError(String detalle) {
		return "오류: " + detalle;
	}

	@Override
	public String generadorParchesJdkInvalido() {
		return "선택한 경로에 javac가 포함된 유효한 JDK가 없습니다.";
	}

	@Override
	public String generadorParchesMcpInstruccion() {
		return "프로젝트를 만든 후 AI > MCP에서 MCP 서버를 시작하여 AI가 패치를 읽고 편집하고 컴파일할 수 있게 하십시오.";
	}

	@Override
	public String generadorParchesSeleccionarDirectorioTitulo() {
		return "프로젝트 폴더 선택";
	}

	@Override
	public String generadorParchesSeleccionarJdkTitulo() {
		return "JDK 선택";
	}

	@Override
	public String generadorParchesProyectoExiste() {
		return "이 폴더는 이미 패치 프로젝트입니다. 템플릿 파일을 업데이트하시겠습니까?";
	}

	@Override
	public String generadorParchesDescargaAbierta() {
		return "JDK 다운로드 페이지를 열었습니다.";
	}

	/* ======================== 메일 리더 ======================== */

	@Override
	public String lectorCorreoTipo() {
		return "메일 리더";
	}

	@Override
	public String correoTitulo() {
		return "Netscape 메일 리더";
	}

	@Override
	public String correoAgregarCuenta() {
		return "계정 추가";
	}

	@Override
	public String correoEditarCuenta() {
		return "계정 편집";
	}

	@Override
	public String correoEliminarCuenta() {
		return "계정 삭제";
	}

	@Override
	public String correoActualizar() {
		return "업데이트";
	}

	@Override
	public String correoActualizarTodas() {
		return "모두 업데이트";
	}

	@Override
	public String correoCerrar() {
		return "닫기 및 잠금";
	}

	@Override
	public String correoDescargarDependencias() {
		return "메일 의존성 다운로드";
	}

	@Override
	public String correoEstadoDependenciasCargadas(String diagnostico) {
		return "메일 의존성 감지됨 [" + diagnostico + "]";
	}

	@Override
	public String correoEstadoDependenciasNoCargadas(String diagnostico) {
		return "메일 의존성이 로드되지 않았습니다 [" + diagnostico + "]. 여전히 나타나지 않으면 다운로드하고 CrashDetector를 재시작하십시오.";
	}

	@Override
	public String correoDependenciasDescargadasReiniciar() {
		return "메일 의존성이 다운로드되었습니다. 여전히 로드되지 않은 것으로 표시되면 CrashDetector를 재시작하십시오.";
	}

	@Override
	public String correoErrorDescargandoDependencias(String error) {
		return "메일 의존성을 다운로드할 수 없습니다: " + error;
	}

	@Override
	public String correoBuscar() {
		return "검색:";
	}

	@Override
	public String correoBuscarAyuda() {
		return "발신자, 수신자, 제목 및 로컬 암호화된 내용에서 검색합니다.";
	}

	@Override
	public String correoCuentas() {
		return "계정";
	}

	@Override
	public String correoCuentaServidor(String usuario, String servidor) {
		return usuario + " @ " + servidor;
	}

	@Override
	public String correoMensajes() {
		return "메시지";
	}

	@Override
	public String correoContenido() {
		return "텍스트 내용";
	}

	@Override
	public String correoCitas() {
		return "자윈스키의 법칙";
	}

	@Override
	public String correoDe() {
		return "보낸 사람:";
	}

	@Override
	public String correoPara() {
		return "받는 사람:";
	}

	@Override
	public String correoAsunto() {
		return "제목:";
	}

	@Override
	public String correoFecha() {
		return "날짜:";
	}

	@Override
	public String correoColumnaEstado() {
		return "상태";
	}

	@Override
	public String correoColumnaDe() {
		return "보낸 사람";
	}

	@Override
	public String correoColumnaAsunto() {
		return "제목";
	}

	@Override
	public String correoColumnaFecha() {
		return "날짜";
	}

	@Override
	public String correoLeido() {
		return "읽음";
	}

	@Override
	public String correoNoLeido() {
		return "새 메시지";
	}

	@Override
	public String correoSeleccioneMensaje() {
		return "읽을 메시지를 선택하십시오.";
	}

	@Override
	public String correoEstadoListo() {
		return "금고 잠금 해제됨. 준비 완료.";
	}

	@Override
	public String correoSinCuentas() {
		return "구성된 계정이 없습니다.";
	}

	@Override
	public String correoConectando(String cuenta) {
		return "" + cuenta + "에 안전하게 연결 중…";
	}

	@Override
	public String correoMensajesActualizados(int cantidad) {
		return "업데이트 완료: 서버에서 " + cantidad + "개의 메시지를 읽었습니다.";
	}

	@Override
	public String correoCuentaGuardada() {
		return "계정 및 캐시가 암호화된 금고에 저장되었습니다.";
	}

	@Override
	public String correoAdvertenciaPrivacidad() {
		return "개인정보 보호 및 보안 경고: 메일에는 개인 데이터, 비밀, 악성 링크 및 추적 콘텐츠가 포함될 수 있습니다. 이 리더는 원격 HTML을 로드하지 않으며 캐시와 자격 증명을 암호화하지만, 금고가 열려 있는 동안 메시지와 비밀번호는 메모리에서 복호화된 상태로 존재합니다. 고유한 금고 비밀번호를 사용하고, 제공자가 허용하는 경우 주 비밀번호 대신 앱 비밀번호를 사용하십시오. 이 초기 구현은 상호 작용형 OAuth 흐름을 수행하지 않습니다. 백업, 스왑, 메모리 덤프 또는 손상된 기계는 여전히 데이터를 노출시킬 수 있습니다.";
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
		return "금고 비밀번호:";
	}

	@Override
	public String correoConfirmarClave() {
		return "비밀번호 확인:";
	}

	@Override
	public String correoCrearBovedaTitulo() {
		return "암호화된 메일 금고 생성";
	}

	@Override
	public String correoDesbloquearBovedaTitulo() {
		return "메일 금고 잠금 해제";
	}

	@Override
	public String correoClaveCorta() {
		return "금고 비밀번호는 최소 12자 이상이어야 합니다.";
	}

	@Override
	public String correoClavesNoCoinciden() {
		return "금고 비밀번호가 일치하지 않습니다.";
	}

	@Override
	public String correoClaveBovedaIncorrecta() {
		return "금고 비밀번호가 잘못되었거나 파일이 변경되었습니다.";
	}

	@Override
	public String correoNombreCuenta() {
		return "계정 이름:";
	}

	@Override
	public String correoServidorImap() {
		return "IMAP 서버:";
	}

	@Override
	public String correoPuerto() {
		return "IMAPS 포트:";
	}

	@Override
	public String correoUsuario() {
		return "사용자 또는 주소:";
	}

	@Override
	public String correoSecreto() {
		return "앱 비밀번호:";
	}

	@Override
	public String correoSecretoAyuda() {
		return "기존 계정의 경우, 현재 암호화된 비밀을 유지하려면 이 필드를 비워 두십시오.";
	}

	@Override
	public String correoCarpeta() {
		return "IMAP 폴더:";
	}

	@Override
	public String correoCarpetaPredeterminada() {
		return "INBOX";
	}

	@Override
	public String correoCuentaInvalida() {
		return "계정이 유효하지 않습니다. 이름, 서버, 포트, 사용자, 비밀 및 폴더를 입력하십시오.";
	}

	@Override
	public String correoPuertoInvalido() {
		return "IMAPS 포트는 1에서 65535 사이의 숫자여야 합니다.";
	}

	@Override
	public String correoConfirmarEliminar(String cuenta) {
		return "계정 \"" + cuenta + "\"과 모든 로컬 암호화된 메시지를 삭제하시겠습니까?";
	}

	@Override
	public String correoErrorTitulo() {
		return "메일 리더 오류";
	}

	@Override
	public String correoErrorConexion() {
		return "IMAPS로 메일을 읽을 수 없습니다. 서버, 포트, 사용자, 앱 비밀번호 및 IMAP 권한을 확인하십시오.";
	}

	@Override
	public String correoErrorBoveda() {
		return "암호화된 메일 금고를 열거나 저장할 수 없습니다.";
	}

	@Override
	public String correoColorFondo() {
		return "메일: 배경색";
	}

	@Override
	public String correoColorTexto() {
		return "메일: 텍스트 색상";
	}

	@Override
	public String correoColorCabecera() {
		return "메일: 헤더 색상";
	}

	@Override
	public String correoColorTextoCabecera() {
		return "메일: 헤더 텍스트";
	}

	@Override
	public String correoColorBarra() {
		return "메일: 막대 색상";
	}

	@Override
	public String correoColorBoton() {
		return "메일: 버튼 색상";
	}

	@Override
	public String correoColorCaja() {
		return "메일: 상자 색상";
	}

	@Override
	public String correoColorSeleccion() {
		return "메일: 선택 색상";
	}

	@Override
	public String correoColorTextoSeleccion() {
		return "메일: 선택된 텍스트";
	}

	@Override
	public String correoColorAviso() {
		return "메일: 알림 배경";
	}

	@Override
	public String correoColorTextoAviso() {
		return "메일: 알림 텍스트";
	}

	@Override
	public String correoColorBordeClaro() {
		return "메일: 밝은 테두리";
	}

	@Override
	public String correoColorBordeOscuro() {
		return "메일: 어두운 테두리";
	}

	@Override
	public String correoColorCitas() {
		return "메일: 인용구 배경";
	}

	// MÉTODOS AGREGADOS POR patch_idiomas_seguridad_cpu.py
	// Todas las cadenas visibles se resuelven mediante TraduccionesSeguridadCPU.

	@Override
	public String nombreVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("ko", "check_meltdown");
	}

	@Override
	public String nombreVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("ko", "check_spectre");
	}

	@Override
	public String desactivarVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("ko", "disable_meltdown");
	}

	@Override
	public String desactivarVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("ko", "disable_spectre");
	}

	@Override
	public String abrirDocumentacionOficialSeguridadCPU() {
		return TraduccionesSeguridadCPU.texto("ko", "open_docs");
	}

	@Override
	public String errorComprobacionSeguridadCPU(String verificacion, String detalle) {
		return TraduccionesSeguridadCPU.texto("ko", "check_error", verificacion, detalle);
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
		return TraduccionesSeguridadCPU.texto("ko", "title_protection", vulnerabilidad);
	}

	@Override
	public String etiquetaSeguridadCpuCPU() {
		return TraduccionesSeguridadCPU.texto("ko", "label_cpu");
	}

	@Override
	public String etiquetaSeguridadCpuFabricante() {
		return TraduccionesSeguridadCPU.texto("ko", "label_vendor");
	}

	@Override
	public String etiquetaSeguridadCpuArquitectura() {
		return TraduccionesSeguridadCPU.texto("ko", "label_arch");
	}

	@Override
	public String etiquetaSeguridadCpuSistemaOperativo() {
		return TraduccionesSeguridadCPU.texto("ko", "label_os");
	}

	@Override
	public String etiquetaSeguridadCpuAfectado() {
		return TraduccionesSeguridadCPU.texto("ko", "label_affected");
	}

	@Override
	public String etiquetaSeguridadCpuEstadoGeneral() {
		return TraduccionesSeguridadCPU.texto("ko", "label_overall");
	}

	@Override
	public String etiquetaSeguridadCpuMitigacionSO() {
		return TraduccionesSeguridadCPU.texto("ko", "label_os_mitigation");
	}

	@Override
	public String etiquetaSeguridadCpuMicrocodigoFirmware() {
		return TraduccionesSeguridadCPU.texto("ko", "label_microcode");
	}

	@Override
	public String etiquetaSeguridadCpuRevisionDetectada() {
		return TraduccionesSeguridadCPU.texto("ko", "label_revision");
	}

	@Override
	public String etiquetaSeguridadCpuNota() {
		return TraduccionesSeguridadCPU.texto("ko", "label_note");
	}

	@Override
	public String etiquetaSeguridadCpuEvidencia() {
		return TraduccionesSeguridadCPU.texto("ko", "label_evidence");
	}

	@Override
	public String etiquetaSeguridadCpuAccionRecomendada() {
		return TraduccionesSeguridadCPU.texto("ko", "label_action");
	}

	@Override
	public String estadoAfectacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoAfectacion("ko", estado);
	}

	@Override
	public String estadoMitigacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoMitigacion("ko", estado);
	}

	@Override
	public String estadoComponenteSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoComponente("ko", estado);
	}

	@Override
	public String notaSeguridadCpuRegistroRemoto() {
		return TraduccionesSeguridadCPU.texto("ko", "remote_note");
	}

	@Override
	public String mensajeSeguridadCPU(String clave, String... argumentos) {
		return TraduccionesSeguridadCPU.mensaje("ko", clave, argumentos);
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
		return "<p><b>Windows 10 버전 1903에 KB4515384가 설치되어 있고 알려진 수정 업데이트는 없는 것으로 감지되었습니다. KB4515384는 일부 게임의 소리가 더 작거나 다르게 들리거나 일부 채널이 누락되게 할 수 있습니다. Microsoft는 KB4517211에서 이 문제를 수정했습니다. 모드나 오디오 드라이버를 변경하기 전에 더 최신 Windows 누적 업데이트를 설치하십시오.</b></p>";
	}

	// IDIOMA_GUI_SIEMPRE_ENCIMA_INICIO
	@Override
	public String guiPrincipalSiempreEncima() {
		return "기본 창을 항상 위에 표시";
	}
	// IDIOMA_GUI_SIEMPRE_ENCIMA_FIN

	// CD_BINARY_SEARCH_TRANSLATIONS

	@Override
	public String busquedaBinariaModsBotonLateral() {
		return "모드 이진 검색";
	}

	@Override
	public String busquedaBinariaModsTitulo() {
		return "모드 이진 검색 — Anya Nyabyss";
	}

	@Override
	public String busquedaBinariaModsDescripcion() {
		return "모드의 약 절반을 임시로 비활성화하고 CDLauncher로 게임을 다시 실행한 뒤 각 시험 결과에 따라 의심 모드를 좁힙니다.";
	}

	@Override
	public String busquedaBinariaModsAdvertenciaVariosMods() {
		return "중요: 이 검색은 하나의 모드가 문제를 일으킨다고 가정합니다. 둘 이상의 모드가 각각 문제를 일으키거나 여러 모드의 상호 작용이 원인인 경우 신뢰할 수 없습니다.";
	}

	@Override
	public String busquedaBinariaModsProteccionDependencias() {
		return "의존성 보호: 의존성을 비활성화하면 그것을 필요로 하는 모드도 함께 비활성화됩니다. 활성 상태로 남는 모드는 감지된 의존성을 잃지 않습니다.";
	}

	@Override
	public String busquedaBinariaModsIniciar() {
		return "검색 시작";
	}

	@Override
	public String busquedaBinariaModsProblemaPersiste() {
		return "문제가 계속됨";
	}

	@Override
	public String busquedaBinariaModsProblemaDesaparecio() {
		return "문제가 사라짐";
	}

	@Override
	public String busquedaBinariaModsRestaurar() {
		return "모든 모드 복원";
	}

	@Override
	public String busquedaBinariaModsCandidatos() {
		return "후보 모드";
	}

	@Override
	public String busquedaBinariaModsDesactivados() {
		return "이번 시험에서 비활성화된 모드";
	}

	@Override
	public String busquedaBinariaModsHistorial() {
		return "시험 기록";
	}

	@Override
	public String busquedaBinariaModsEstado(String clave, int ronda, int candidatos, int desactivados, String detalle) {
		if (clave == null)
			return detalle == null ? "" : detalle;
		switch (clave) {
		case "sin_sesion":
			return "활성 검색이 없습니다.";
		case "recuperacion":
			return "중단된 세션이 있습니다. 계속하기 전에 모드를 복원하십시오.";
		case "escaneando":
			return "모드와 의존성을 분석 중…";
		case "juego_activo":
			return "다시 실행된 게임이 이미 실행 중입니다.";
		case "restaurando":
			return "모드 복원 중…";
		case "preparando":
			return "라운드 준비 중: " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "lanzando":
			return "게임 재실행 중, 라운드: " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "juego":
			return "게임 실행 중, 라운드: " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "esperando":
			return "게임이 끝났습니다. 문제가 계속되었는지 사라졌는지 선택하십시오.";
		case "ronda_persiste":
			return "라운드 결과: 문제가 계속됩니다.";
		case "ronda_desaparece":
			return "라운드 결과: 문제가 사라졌습니다.";
		case "restaurado":
			return "모든 모드를 복원했습니다.";
		case "sin_mods":
			return "활성 모드가 최소 두 개 필요합니다.";
		case "sin_division":
			return "감지된 의존성을 깨뜨리지 않고 남은 집합을 나눌 수 없습니다.";
		case "inconsistente":
			return "결과가 일관되지 않습니다. 여러 원인이나 모드 상호 작용일 수 있습니다.";
		default:
			return detalle == null ? "" : detalle;
		}
	}

	@Override
	public String busquedaBinariaModsConfirmacion() {
		return "모드 파일의 이름을 임시로 바꾸고 게임을 다시 실행합니다. 복구 목록도 만듭니다. 계속하시겠습니까?";
	}

	@Override
	public String busquedaBinariaModsResultadoUnico(String mod) {
		return "의심 모드를 격리했습니다: " + mod;
	}

	@Override
	public String busquedaBinariaModsResultadoGrupo(String mods) {
		return "이 의존성 그룹을 분리할 수 없습니다: " + mods;
	}

	@Override
	public String busquedaBinariaModsError(String detalle) {
		return "이진 검색 오류: " + detalle;
	}

	@Override
	public String busquedaBinariaModsColor(String clave) {
		if (clave == null)
			return "";
		switch (clave) {
		case "fondo":
			return "배경색";
		case "panel":
			return "패널색";
		case "texto":
			return "글자색";
		case "acento":
			return "강조색";
		case "advertencia":
			return "경고색";
		case "exito":
			return "성공색";
		case "borde":
			return "테두리색";
		case "seleccion":
			return "선택색";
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
		return "이 GUI는 서버 팩에서 제거할 수 있도록 클라이언트 전용일 가능성이 높은 모드를 찾습니다.";
	}

	@Override
	public String universalatorAdvertenciaSoloCliente() {
		return "검사 결과는 참고용입니다. 모드를 제거하기 전에 결과를 확인하십시오.";
	}

	@Override
	public String universalatorMetodoUniversalator() {
		return "Universalator로 제거할 클라이언트 모드 찾기";
	}

	@Override
	public String universalatorMetodoMetadatosLocales() {
		return "로컬 모드 파일 메타데이터 검사";
	}

	@Override
	public String universalatorMetodoMetadatosRemotos() {
		return "Modrinth 및 CurseForge 파일 메타데이터 검사";
	}

	@Override
	public String universalatorNoImplementado() {
		return "아직 구현되지 않음";
	}

	@Override
	public String universalatorMetodosTitulo() {
		return "검색 방식";
	}

	@Override
	public String universalatorEscanear() {
		return "클라이언트 모드 검사";
	}

	@Override
	public String universalatorActualizar() {
		return "보기 새로 고침";
	}

	@Override
	public String universalatorEstadoListo() {
		return "준비됨.";
	}

	@Override
	public String universalatorEstadoEscaneando() {
		return "모드를 검사하는 중입니다... 잠시 기다리십시오.";
	}

	@Override
	public String universalatorResultadoTitulo() {
		return "클라이언트 전용 가능성이 높은 모드";
	}

	@Override
	public String universalatorReporteTitulo() {
		return "보고서";
	}

	@Override
	public String universalatorSinResultados() {
		return "클라이언트 전용으로 보이는 모드를 찾지 못했습니다.";
	}

	@Override
	public String universalatorBotonElegirEliminar() {
		return "제거할 모드 선택...";
	}

	@Override
	public String universalatorDialogoElegirMods() {
		return "제거할 모드 선택";
	}

	@Override
	public String universalatorConfirmarEliminar() {
		return "서버 팩에서 제거할 모드를 선택하십시오. 안전을 위해 삭제하지 않고 백업 폴더로 이동합니다.";
	}

	@Override
	public String universalatorEliminadosExito() {
		return "모드를 백업 폴더로 이동했습니다";
	}

	@Override
	public String universalatorNadaSeleccionado() {
		return "선택한 모드가 없습니다.";
	}

	@Override
	public String universalatorErrorEscaneo() {
		return "모드 검사 중 오류가 발생했습니다.";
	}

	@Override
	public String universalatorErrorEliminar() {
		return "선택한 모드 제거 중 오류가 발생했습니다.";
	}

	@Override
	public String universalatorConfianza() {
		return "신뢰도";
	}

	@Override
	public String universalatorRazones() {
		return "이유";
	}

	@Override
	public String universalatorRazonEntornoCliente() {
		return "메타데이터가 클라이언트 환경을 선언함";
	}

	@Override
	public String universalatorRazonMetadatosCliente() {
		return "메타데이터가 클라이언트 사용을 나타냄";
	}

	@Override
	public String universalatorRazonHeuristicaNombre() {
		return "이름이 클라이언트 모드 휴리스틱과 일치함";
	}

	@Override
	public String universalatorColor(String clave) {
		if ("fondo".equalsIgnoreCase(clave)) {
			return "배경색";
		}
		if ("panel".equalsIgnoreCase(clave)) {
			return "패널색";
		}
		if ("texto".equalsIgnoreCase(clave)) {
			return "텍스트색";
		}
		if ("acento".equalsIgnoreCase(clave)) {
			return "강조색";
		}
		if ("borde".equalsIgnoreCase(clave)) {
			return "테두리색";
		}
		if ("advertencia".equalsIgnoreCase(clave)) {
			return "경고색";
		}
		if ("exito".equalsIgnoreCase(clave)) {
			return "성공색";
		}
		if ("seleccion".equalsIgnoreCase(clave)) {
			return "선택색";
		}
		return "색상";
	}

	@Override
	public String mensajeWatchdogCierreClientePostMain() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Minecraft가 종료되는 데 너무 오래 걸렸습니다.</b>"
				+ "<p>게임이 다음을 생성했습니다:</p>" + "<code>java.lang.Error: Watchdog (Client shutdown from post-main)</code>"
				+ "<p>이 보고서는 Minecraft 프로세스가 종료 시작 후 " + "약 15초 동안 계속 활성 상태로 유지될 때 나타납니다.</p>"
				+ "<p><b>이것은 일반적으로 그 자체로 심각한 문제를 나타내지 않습니다.</b> " + "이는 종료 중에 모드, 스레드 또는 정리 작업이 완료되는 데 "
				+ "너무 오래 걸렸음을 의미할 수 있습니다.</p>" + "<p>또한 다른 오류 후 게임이 이미 종료되고 있는 동안 " + "생성된 보조 보고일 수도 있습니다.</p>"
				+ "<p><b>조치 방법:</b></p>" + "<ul>" + "<li>게임이 올바르게 종료되었고 한 번만 발생했다면 무시해도 됩니다.</li>" + "<li>반복적으로 발생하면 "
				+ "<code>latest.log</code>에서 이전 오류를 확인하십시오.</li>"
				+ "<li>종료 중에 작업, 연결 또는 프로세스를 활성 상태로 유지하는 모드를 찾으십시오.</li>"
				+ "<li>덤프에 표시된 마지막 스레드가 반드시 책임자가 있다고 가정하지 마십시오.</li>" + "</ul>";
	}

	@Override
	public String nombreWatchdogCierreClientePostMain() {
		return "클라이언트 종료 지연 (Watchdog post-main)";
	}

	@Override
	public String errorAccessTransformersTomlInvalido(String nombreJar) {
		return "모드 <b>" + nombreJar
				+ "</b>에서 치명적인 오류가 발생했습니다. Forge가 단일 테이블을 예상했지만 <b>accessTransformers</b> 메타데이터가 다중 객체 목록으로 선언되어 있어 거부했습니다.";
	}

	@Override
	public String nombre_de_error_access_transformers_toml_invalido() {
		return "mods.toml의 잘못된 accessTransformers 구조";
	}

	@Override
	public String paso1_access_transformers_toml_invalido(String nombreJar) {
		return "문제가 있는 모드는 <b>" + nombreJar + "</b>입니다.";
	}

	@Override
	public String paso2_access_transformers_toml_invalido(String nombreJar) {
		return "플레이어라면 <b>" + nombreJar + "</b>을 업데이트하거나 다시 설치하고, 현재 Minecraft 및 Forge 버전에 맞는 모드 버전을 사용하세요.";
	}

	@Override
	public String paso3_access_transformers_toml_invalido() {
		return "모드 개발자라면 <b>META-INF/mods.toml</b>의 <b>accessTransformers</b>를 확인하세요. 이 오류는 이 Forge 버전이 <b>[accessTransformers]</b>를 기대하는 곳에 <b>[[accessTransformers]]</b>가 사용되었음을 의미합니다. 예외 메시지의 지시대로 대괄호 한 쌍을 제거하세요.";
	}

	@Override
	public String opcionInforme() {
		return "Informe";
	}

	@Override
	public String descripcionInforme() {
		return "Crash Assistant 또는 CrashDetector 보고서의 URL이나 HTML을 여기에 붙여넣으세요. CrashDetector가 보고서 안의 지원되는 로그 링크를 찾아 자동으로 가져옵니다.";
	}

	@Override
	public String neoforgeWaifuTitulo() {
		return "NeoForge Waifu";
	}

	@Override
	public String neoforgeWaifuDescripcion() {
		return "GraphQL을 통해 NeoForge Waifu 인덱스를 조회합니다. 사전 정의된 쿼리는 스키마의 주요 작업을 다루며, 고급 편집기에서는 유효한 GraphQL 쿼리를 직접 실행할 수 있습니다.";
	}

	@Override
	public String neoforgeWaifuSinMascota() {
		return "안타깝게도 NeoForge Waifu에는 아직 waifu 마스코트가 없습니다.";
	}

	@Override
	public String neoforgeWaifuTipoConsulta() {
		return "쿼리 유형";
	}

	@Override
	public String neoforgeWaifuNombreOperacion() {
		return "작업 이름";
	}

	@Override
	public String neoforgeWaifuVariablesJson() {
		return "JSON 변수";
	}

	@Override
	public String neoforgeWaifuConsultaGraphql() {
		return "GraphQL 쿼리";
	}

	@Override
	public String neoforgeWaifuEjecutar() {
		return "쿼리 실행";
	}

	@Override
	public String neoforgeWaifuMostrarEditorAvanzado() {
		return "고급 GraphQL 편집기 표시";
	}

	@Override
	public String neoforgeWaifuVersionSinActualizaciones() {
		return "이 버전은 더 이상 업데이트되지 않습니다";
	}

	@Override
	public String neoforgeWaifuTodasLasVersiones() {
		return "모든 버전";
	}

	@Override
	public String neoforgeWaifuElegirVersion() {
		return "버전과 로더 선택";
	}

	@Override
	public String neoforgeWaifuTiempoAgotado() {
		return "WAIFU가 제한 시간 내에 쿼리를 완료하지 못했습니다. 더 구체적인 필터를 사용해 보세요.";
	}

	@Override
	public String neoforgeWaifuLimiteDeSolicitudes() {
		return "NeoForge WAIFU는 분당 요청을 한 번만 허용합니다(HTTP 429). 다시 시도하기 전에 최소 1분 기다리세요.";
	}

	@Override
	public String neoforgeWaifuSoloLectura() {
		return "CrashDetector의 NeoForge Waifu에서는 읽기 전용 GraphQL 쿼리만 허용됩니다.";
	}

	@Override
	public String mensajeErrorRenderSystemHiloIncorrectoSodium() {
		return "<b style='color:#Config.obtenerInstancia().obtenerColorError()'>Sodium이 Minecraft 렌더링 시스템에서 스레드 오류를 발생시켰습니다.</b><p>로그에 오류가 있습니다:</p><code>java.lang.IllegalStateException: Rendersystem called from wrong thread</code><p>Sodium이 잘못된 스레드에서 렌더링 시스템에 접근하려고 할 때 발생합니다. SPARC/Solaris와 llvmpipe에서 흔합니다.</p>";
	}

	@Override
	public String nombreErrorRenderSystemHiloIncorrectoSodium() {
		return "Sodium 스레드 오류";
	}

	@Override
	public String mensajeConflictoIncompatibilidadBigWaterSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>BigWater의 렌더링 주입 코드가 설치된 Sodium API와 호환되지 않습니다.</b>"
				+ "<p>스택 추적에 따르면 BigWater의 Mixin redirect가 ModelQuadView.getTexU(int)를 호출하지만 현재 로드된 Sodium 버전에는 이 메서드가 없습니다. "
				+ "그 결과 유체 또는 청크 렌더링 데이터를 만드는 중 NoSuchMethodError가 발생해 렌더링이 중단됩니다.</p>"
				+ "<p>BigWater와 Sodium의 릴리스 정보 및 지원 Minecraft 버전을 확인하고 서로 호환되며 현재 게임 버전에 맞는 버전을 함께 설치하세요. "
				+ "로그만으로 어느 모드가 오래된 것인지는 알 수 없습니다. 호환 조합을 찾지 못하면 BigWater를 잠시 제거해 확인한 뒤 두 모드의 정확한 버전과 getTexU(int) 오류를 개발자에게 전달하세요.</p>";
	}

	@Override
	public String nombreConflictoIncompatibilidadBigWaterSodium() {
		return "BigWater와 Sodium 렌더링 API 호환성 오류";
	}

	@Override
	public String mensajeErrorEnlazadorNoSoportado(String biblioteca) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" 
				+ "플랫폼이 Java 네이티브 링커(FFM)를 지원하지 않습니다.</b>"
				+ "<p>네이티브 라이브러리를 로드하는 중 오류가 발생했습니다:</p>"
				+ "<code>java.lang.UnsupportedOperationException: Platform does not support native linker</code>";
	}

	@Override
	public String nombreErrorEnlazadorNoSoportado() {
		return "플랫폼이 네이티브 링커를 지원하지 않음";
	}

	@Override
	public String mensajeAdvertenciaHotSpotAttachFeatureCreep() {
		return "<b style='color:#FFAA00;'>FeatureCreep이 HotSpot 에이전트를 직접 연결할 수 없습니다.</b><p>대부분의 모드에서 Instrumentation이 필요하지 않으므로 이는 드물게 문제입니다. FeatureCreep은 계속 실행됩니다.</p>";
	}

	@Override
	public String nombreAdvertenciaHotSpotAttachFeatureCreep() {
		return "FeatureCreep: HotSpot 연결 실패 (경고)";
	}

	@Override
	public String mensajeErrorDependenciaModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep이 모듈 종속성을 해결할 수 없습니다.</b><p>모듈이 충족할 수 없는 종속성을 선언했습니다. 게임이 제대로 시작되지 않을 수 있습니다.</p><p><b>해결 방법:</b> 누락된 종속성을 설치하거나 호환되지 않는 모듈을 제거하세요.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloFeatureCreep() {
		return "FeatureCreep: 모듈 종속성 미해결";
	}

	@Override
	public String mensajeErrorVersionModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep이 모듈 간 버전 불일치를 감지했습니다.</b><p>모듈이 다른 버전의 게임이나 다른 모듈을 필요로 합니다. 충돌이나 기능 누락이 발생할 수 있습니다.</p><p><b>해결 방법:</b> 모든 모듈을 호환되는 버전으로 업데이트하세요.</p>";
	}

	@Override
	public String nombreErrorVersionModuloFeatureCreep() {
		return "FeatureCreep: 모듈 버전 불일치";
	}

	@Override
	public String mensajeErrorMixinBootstrapFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep이 Mixin 런타임을 초기화할 수 없습니다.</b><p>Mixin은 클래스 변환에 필요합니다. 없으면 Mixin을 사용하는 모드가 로드되지 않고 게임이 충돌할 수 있습니다.</p><p><b>해결 방법:</b> FeatureCreep이 Mixin 지원과 함께 제대로 설치되었는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorIndiceGameVacioFeatureCreep() {
		return "FeatureCreep: 빈 GAME 색인";
	}

	@Override
	public String mensajeErrorIndiceGameVacioFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'><code>META-INF/featurecreep/game.list</code> 색인에 게임 JAR 항목이 없습니다.</b>"
				+ "<br><br>사용 중인 Minecraft 버전용 전체 패키지를 다시 내려받으세요. 직접 빌드한다면 색인을 생성할 때 게임 JAR를 포함하세요.";
	}

	@Override
	public String nombreErrorEntradaGameInvalidaFeatureCreep() {
		return "FeatureCreep: 잘못되거나 중복된 GAME 항목";
	}

	@Override
	public String mensajeErrorEntradaGameInvalidaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>GAME 색인에 잘못되었거나 중복된 경로가 있습니다.</b>"
				+ "<br><br>원본 패키지를 복원하세요. 직접 색인을 만들었다면 로그에 나온 항목을 고치고 올바른 고유 경로로 다시 생성하세요.";
	}

	@Override
	public String nombreErrorCargaGameAusenteFeatureCreep() {
		return "FeatureCreep: GAME JAR 누락";
	}

	@Override
	public String mensajeErrorCargaGameAusenteFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>GAME 색인이 패키지에 없는 JAR를 가리킵니다.</b>"
				+ "<br><br>전체 패키지를 다시 내려받으세요. 직접 빌드한다면 지정된 파일을 색인과 같은 경로에 포함하세요.";
	}

	@Override
	public String nombreErrorEnvoltorioGameFeatureCreep() {
		return "FeatureCreep: GAME 안에 중첩된 래퍼";
	}

	@Override
	public String mensajeErrorEnvoltorioGameFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>GAME 항목이 게임 내부 JAR가 아닌 다른 시작 래퍼를 가리킵니다.</b>"
				+ "<br><br>사용 중인 런처 또는 로더에 맞는 배포판을 사용하세요. 직접 패키징한다면 내부 JAR를 가리키도록 색인을 수정하세요.";
	}

	@Override
	public String nombreErrorExtraccionFeatureCreep() {
		return "FeatureCreep: 압축 해제 실패";
	}

	@Override
	public String mensajeErrorExtraccionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>시작 중 FeatureCreep에 필요한 파일의 압축을 풀지 못했습니다.</b>"
				+ "<br><br>로그의 첫 원인과 여유 공간, Java 임시 디렉터리 쓰기 권한을 확인하세요. 아카이브가 손상되었다면 교체하세요.";
	}

	@Override
	public String nombreErrorEntornoVanillaFeatureCreep() {
		return "FeatureCreep: 바닐라 실행 환경 누락";
	}

	@Override
	public String mensajeErrorEntornoVanillaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep이 시작할 때 원본 Minecraft 실행 환경을 찾지 못했습니다.</b>"
				+ "<br><br>올바른 Minecraft 버전의 전체 배포판을 복원하세요. 내부에서 추출한 JAR로 대신하지 마세요.";
	}

	@Override
	public String nombreErrorMetadatosFeatureCreep() {
		return "FeatureCreep: 메타데이터 읽기 실패";
	}

	@Override
	public String mensajeErrorMetadatosFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep이 모듈 메타데이터를 읽거나 검증하지 못했습니다.</b>"
				+ "<br><br>로그에 표시된 파일과 원인을 확인하고 모드를 다시 내려받으세요. 모드를 관리한다면 <code>module.xml</code>이 해당 FeatureCreep 버전의 형식과 일치하는지 확인하세요.";
	}

	@Override
	public String nombreErrorIdDuplicadoFeatureCreep() {
		return "FeatureCreep: 중복 ID";
	}

	@Override
	public String mensajeErrorIdDuplicadoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep이 같은 ID를 가진 모듈이나 모드를 여러 개 찾았습니다.</b>"
				+ "<br><br>로그의 ID를 확인하고 다른 JAR에 포함된 복사본도 찾아보세요. 인스턴스와 호환되는 복사본 하나만 남기세요.";
	}

	@Override
	public String nombreErrorDescubrimientoFeatureCreep() {
		return "FeatureCreep: 모드 검색 실패";
	}

	@Override
	public String mensajeErrorDescubrimientoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep이 이 환경에서 모드 검색을 완료하지 못했습니다.</b>"
				+ "<br><br>원인이 된 예외를 확인하고 모드 폴더와 지정된 파일을 읽을 수 있는지 점검하세요. 로그에 손상된 것으로 표시된 아카이브는 교체하세요.";
	}

	@Override
	public String nombreErrorTransformacionFeatureCreep() {
		return "FeatureCreep: 변환 실패";
	}

	@Override
	public String mensajeErrorTransformacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>변환기가 로그에 나온 클래스를 처리하지 못했습니다.</b>"
				+ "<br><br>해당 변환기가 Minecraft 및 FeatureCreep 버전과 호환되는지 확인하세요. 로그에 변환기가 명시되지 않았다면 모드를 제거하기 전에 인스턴스 복사본에서 재현해 보세요.";
	}

	@Override
	public String nombreErrorClaseRenombradaFeatureCreep() {
		return "FeatureCreep: 변환기가 클래스 이름을 변경함";
	}

	@Override
	public String mensajeErrorClaseRenombradaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>변환된 바이트에 예상과 다른 바이너리 이름을 가진 클래스가 들어 있습니다.</b>"
				+ "<br><br>로그에 나온 변환기를 업데이트하거나 제거하세요. 직접 개발한다면 반환하는 바이트에서 원래 바이너리 이름을 유지하세요.";
	}

	@Override
	public String nombreErrorOpcionesInstalacionFeatureCreep() {
		return "FeatureCreep: 설치 옵션 충돌";
	}

	@Override
	public String mensajeErrorOpcionesInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>한 번의 실행에서 클라이언트와 서버 설치가 함께 요청되었습니다.</b>"
				+ "<br><br>설치 대상에 따라 <code>--install-client</code> 또는 <code>--install-server</code> 중 하나만 지정해 설치 프로그램을 다시 실행하세요.";
	}

	@Override
	public String nombreErrorInstalacionFeatureCreep() {
		return "FeatureCreep: 설치 실패";
	}

	@Override
	public String mensajeErrorInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>FeatureCreep 설치 프로그램이 설치를 완료하지 못했습니다.</b>"
				+ "<br><br>로그의 예외를 확인하고 대상 폴더의 쓰기 권한과 여유 공간을 확인하세요. 로그에 파일 이름이 있으면 재시도 전에 해당 파일을 확인하세요.";
	}

	@Override
	public String nombreErrorProveedorMixinFeatureCreep() {
		return "FeatureCreep: Mixin 공급자 수 오류";
	}

	@Override
	public String mensajeErrorProveedorMixinFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Forge에서 FeatureCreep을 시작하려면 Mixin 공급자가 정확히 하나 있어야 하지만 발견된 수가 다릅니다.</b>"
				+ "<br><br>배포판에 필요한 Forge 버전의 라이브러리를 복원하세요. 누락되었거나 수동으로 추가한 중복 공급자가 있는지 확인하고 라이브러리를 무작정 삭제하지 마세요.";
	}

	@Override
	public String nombreErrorIntegridadFeatureCreep() {
		return "FeatureCreep: SHA256 불일치";
	}

	@Override
	public String mensajeErrorIntegridadFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>지정된 파일의 SHA-256이 FeatureCreep이 예상한 값과 일치하지 않습니다.</b>"
				+ "<br><br>해당 파일로 인스턴스를 실행하지 마세요. 신뢰할 수 있는 복사본으로 바꾸고 공개된 체크섬이 있으면 비교하세요. 검증을 끄지 마세요.";
	}

	@Override
	public String nombreErrorMixinBootstrapFeatureCreep() {
		return "FeatureCreep: Mixin 초기화 실패";
	}

	@Override
	public String mensajeErrorModDuplicadoRift() {
		return "<b style='color:#FF4444;'>Rift에서 중복 모드를 발견했습니다.</b><p>두 모드가 동일한 모드 ID를 공유하는데 이는 허용되지 않습니다. Rift는 두 모드를 모두 로드할 수 없습니다.</p><p><b>해결 방법:</b> 중복 모드 중 하나를 제거하세요.</p>";
	}

	@Override
	public String nombreErrorModDuplicadoRift() {
		return "Rift: 중복 모드 ID";
	}

	@Override
	public String mensajeErrorRiftModJSONRift() {
		return "<b style='color:#FF4444;'>Rift가 riftmod.json을 읽을 수 없습니다.</b><p>모드의 매니페스트 파일이 손상되었거나 없습니다. Rift는 유효한 매니페스트 없이 모드를 로드할 수 없습니다.</p><p><b>해결 방법:</b> riftmod.json 파일이 없는 모드를 다시 설치하세요.</p>";
	}

	@Override
	public String nombreErrorRiftModJSONRift() {
		return "Rift: 모드 매니페스트 손상";
	}

	@Override
	public String mensajeErrorListenerRift() {
		return "<b style='color:#FF4444;'>Rift가 리스너 클래스를 찾을 수 없습니다.</b><p>모드가 존재하지 않는 리스너 클래스를 참조합니다. 일반적으로 호환되지 않거나 손상된 모드 때문입니다.</p><p><b>해결 방법:</b> 누락된 클래스를 참조하는 모드를 업데이트하거나 제거하세요.</p>";
	}

	@Override
	public String nombreErrorListenerRift() {
		return "Rift: 리스너 클래스 없음";
	}

	@Override
	public String mensajeErrorTransformadorAccesoRift() {
		return "<b style='color:#FF4444;'>Rift가 액세스 변환기를 초기화할 수 없습니다.</b><p>액세스 변환기는 모드의 클래스 가시성을 수정합니다. 없으면 모드가 사설 필드와 메서드에 액세스할 수 없습니다.</p><p><b>해결 방법:</b> Rift와 영향을 받은 모드를 다시 설치하세요.</p>";
	}

	@Override
	public String nombreErrorTransformadorAccesoRift() {
		return "Rift: 액세스 변환기 실패";
	}

	@Override
	public String mensajeAdvertenciaJarNoValidoRift() {
		return "<b style='color:#FFAA00;'>Rift에서 유효하지 않은 JAR 파일을 발견했습니다.</b><p>모드 폴더의 파일이 유효한 JAR가 아닙니다. Rift는 이를 건너뛰고 다른 모드를 계속 로드합니다.</p><p><b>해결 방법:</b> 손상된 파일을 모드 폴더에서 제거하세요.</p>";
	}

	@Override
	public String nombreAdvertenciaJarNoValidoRift() {
		return "Rift: 유효하지 않은 JAR 파일 (경고)";
	}

	@Override
	public String mensajeErrorJavaVersionM3L() {
		return "<b style='color:#FF4444;'>M3L은 Java 7 이상이 필요합니다.</b><p>Java 버전이 M3L 런처를 실행하기 위해 너무 오래되었습니다.</p><p><b>해결 방법:</b> Java를 새 버전으로 업데이트하세요.</p>";
	}

	@Override
	public String nombreErrorJavaVersionM3L() {
		return "M3L: Java 버전 너무 오래됨";
	}

	@Override
	public String mensajeErrorMinecraftVersionNoInstaladaM3L() {
		return "<b style='color:#FF4444;'>M3L은 먼저 Minecraft가 설치되어 있어야 합니다.</b><p>M3L을 설치하기 전에 기본 Minecraft 버전을 설치하세요.</p>";
	}

	@Override
	public String nombreErrorMinecraftVersionNoInstaladaM3L() {
		return "M3L: Minecraft 미설치";
	}

	@Override
	public String mensajeErrorJSONLauncherM3L() {
		return "<b style='color:#FF4444;'>M3L이 런처 구성을 읽을 수 없습니다.</b><p>launcher_profiles.json 파일이 손상되었거나 액세스할 수 없습니다. M3L은 유효한 구성 없이 시작할 수 없습니다.</p><p><b>해결 방법:</b> launcher_profiles.json 파일을 복원하거나 다시 생성하세요.</p>";
	}

	@Override
	public String nombreErrorJSONLauncherM3L() {
		return "M3L: 런처 구성 손상";
	}

	@Override
	public String mensajeAdvertenciaOSNoDetectadoM3L() {
		return "<b style='color:#FFAA00;'>M3L이 운영 체제를 감지할 수 없습니다.</b><p>M3L은 Windows, Mac, Linux만 인식합니다. Linux로 기본 설정되어 경로 문제가 발생할 수 있습니다.</p>";
	}

	@Override
	public String nombreAdvertenciaOSNoDetectadoM3L() {
		return "M3L: 운영 체제 감지 안됨 (경고)";
	}

	@Override
	public String mensajeErrorMySQLConexionHMod() {
		return "<b style='color:#FF4444;'>HMod가 MySQL에 연결할 수 없습니다.</b><p>서버 데이터베이스 연결이 실패했습니다. 모든 데이터베이스 작업이 실패합니다.</p><p><b>해결 방법:</b> MySQL 서버가 실행 중이고 연결 설정이 올바른지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorMySQLConexionHMod() {
		return "HMod: MySQL 연결 실패";
	}

	@Override
	public String mensajeErrorCargaPluginHMod() {
		return "<b style='color:#FF4444;'>HMod가 플러그인을 로드하지 못했습니다.</b><p>플러그인이 손상되었거나 호환되지 않거나 없습니다. 플러그인이 로드되지 않습니다.</p><p><b>해결 방법:</b> 모든 플러그인이 HMod 버전과 호환되는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorCargaPluginHMod() {
		return "HMod: 플러그인 로드 실패";
	}

	@Override
	public String mensajeErrorGrupoPorDefectoHMod() {
		return "<b style='color:#FF4444;'>HMod에 기본 그룹이 구성되어 있지 않습니다.</b><p>최소한 하나의 그룹이 기본 그룹으로 표시되어야 합니다. 없으면 새 플레이어를 제대로 할당할 수 없습니다.</p><p><b>해결 방법:</b> HMod 구성에서 그룹을 DefaultGroup으로 표시하세요.</p>";
	}

	@Override
	public String nombreErrorGrupoPorDefectoHMod() {
		return "HMod: 기본 그룹 없음";
	}

	@Override
	public String mensajeAdvertenciaPluginHookHMod() {
		return "<b style='color:#FFAA00;'>HMod 플러그인 훅 예외.</b><p>플러그인이 훅 호출 중 예외를 발생시켰습니다. 서버는 계속 실행되지만 영향을 받은 플러그인의 기능이 손상될 수 있습니다.</p><p><b>해결 방법:</b> 영향을 받은 플러그인을 업데이트하거나 교체하세요.</p>";
	}

	@Override
	public String nombreAdvertenciaPluginHookHMod() {
		return "HMod: 플러그인 훅 예외 (경고)";
	}

	@Override
	public String mensajeErrorInicializacionModLoader() {
		return "<b style='color:#FF4444;'>ModLoader 초기화 실패.</b><p>반사 오류, 버전 불일치 또는 모드 손상으로 인해 ModLoader가 시작할 수 없습니다. 게임이 모드를 로드하지 않습니다.</p><p><b>해결 방법:</b> ModLoader와 모든 모드가 Minecraft 버전과 호환되는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorInicializacionModLoader() {
		return "ModLoader: 초기화 실패";
	}

	@Override
	public String mensajeErrorCargaModModLoader() {
		return "<b style='color:#FF4444;'>ModLoader가 모드를 로드하지 못했습니다.</b><p>모드가 손상되었거나 호환되지 않거나 코드 오류가 있습니다. 로드되지 않습니다.</p><p><b>해결 방법:</b> 손상된 모드를 제거하거나 업데이트하세요.</p>";
	}

	@Override
	public String nombreErrorCargaModModLoader() {
		return "ModLoader: 모드 로드 실패";
	}

	@Override
	public String mensajeErrorDependenciaModuloModLoader() {
		return "<b style='color:#FF4444;'>ModLoader 종속성 누락.</b><p>모드가 설치되지 않은 다른 모드를 필요로 합니다. 종속성 없이 모드가 로드되지 않습니다.</p><p><b>해결 방법:</b> 필요한 종속성 모드를 설치하세요.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloModLoader() {
		return "ModLoader: 종속성 누락";
	}

	@Override
	public String mensajeErrorCargaModMeddle() {
		return "<b style='color:#FF4444;'>Meddle이 모드를 로드하지 못했습니다.</b>"
				+ "<p>모드의 tweak 또는 transformer 클래스를 로드하거나 초기화하지 못했거나 필요한 종속성이 없습니다.</p>";
	}

	@Override
	public String nombreErrorCargaModMeddle() {
		return "Meddle: 모드 로드 오류";
	}

	@Override
	public String mensajeErrorCargaModSnapLoader() {
		return "<b style='color:#FF4444;'>SnapLoader가 모드를 로드하지 못했습니다.</b>"
				+ "<p>모드의 tweak 클래스를 로드하거나 초기화하지 못했거나 필요한 종속성이 없습니다.</p>";
	}

	@Override
	public String nombreErrorCargaModSnapLoader() {
		return "SnapLoader: 모드 로드 오류";
	}

	@Override
	public String mensajeErrorFatalLaunchWrapper(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>LaunchWrapper가 게임을 시작하지 못했습니다.</b>"
				+ "<p>처리되지 않은 예외가 LaunchWrapper의 시작 경로까지 전달되어 게임 초기화가 완료되지 않았습니다. 메인 메뉴나 서버가 시작되지 않은 상태입니다. 아래 예외와 가장 안쪽 원인을 확인하고, 로그가 지목한 모드나 의존성부터 점검하세요. 런처는 문제를 전달했을 뿐일 수 있습니다.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>예외: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalLaunchWrapper() {
		return "LaunchWrapper: 치명적인 시작 오류";
	}

	@Override
	public String mensajeErrorFatalModLauncher(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>ModLauncher에 도달한 치명적인 예외로 실행이 중단되었습니다.</b>"
				+ "<p>주 시작 경로의 예외가 처리되지 않아 클라이언트나 서버가 실행되기 전에 게임 초기화가 중단되었습니다. 가장 안쪽 원인과 로그에서 처음 나타나는 모드 또는 Forge 호출을 확인하세요. ModLauncher는 예외를 전달했을 수 있습니다.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>예외: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalModLauncher() {
		return "ModLauncher: 치명적인 시작 오류";
	}

	@Override
	public String mensajeErrorFatalNeoForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>NeoForge가 모드 검색, 의존성 검사 또는 모드 초기화 단계에서 치명적인 실패를 발견해 시작을 중단했습니다.</b>"
				+ "<p>모드 로딩이 완료되지 않아 클라이언트나 서버를 시작할 수 없습니다. 보고서에 표시된 모드, 의존성 또는 메타데이터를 확인하세요. 이 오류만으로 NeoForge 자체가 원인이라고 단정하지 마세요.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>로그 상세 정보: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicializacionModFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric이 모드 초기화 중 치명적인 오류를 발견해 시작을 중단했습니다. 첫 번째 원인을 확인하고, 보고서에 제공 모드가 표시되면 해당 모드부터 점검하세요." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>관련 로그 행: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorOverridesDependenciasFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric이 의존성 재정의 설정을 해석하지 못해 모드 로딩을 중단했습니다. fabric_loader_dependencies.json의 잘못된 항목을 수정하거나 제거하세요." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>관련 로그 행: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicioMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric이 Minecraft 시작 진입점을 호출하지 못했습니다. 예외 체인에서 로더, 모드 또는 환경 중 원인을 확인하세요. 이 메시지만으로 책임 대상을 단정할 수 없습니다." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>관련 로그 행: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorCrashMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Fabric 충돌 처리기가 실행 중 Minecraft 오류를 보고했습니다. 가장 깊은 원인과 게임 또는 모드의 첫 스택 프레임을 확인하세요. 로더 설정 오류와는 구분해야 합니다." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>관련 로그 행: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorInicializacionModFabric() {
		return "Fabric: 치명적인 모드 초기화 오류";
	}

	@Override
	public String nombreErrorOverridesDependenciasFabric() {
		return "Fabric: 의존성 재정의 분석 오류";
	}

	@Override
	public String nombreErrorInicioMinecraftFabric() {
		return "Fabric: Minecraft 시작 실패";
	}

	@Override
	public String nombreErrorCrashMinecraftFabric() {
		return "Fabric: Minecraft 실행 중 충돌";
	}

	@Override
	public String nombreErrorFatalNeoForge() {
		return "NeoForge: 치명적인 모드 로딩 오류";
	}

	@Override
	public String mensajeErrorFatalMCForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Forge가 모드 로딩 단계에서 치명적인 실패를 발견해 게임 시작을 중단했습니다.</b>"
				+ "<p>모드 검색, 의존성 검사, 모드 컨테이너 생성 또는 수명 주기 이벤트에서 실패했을 수 있습니다. 보고서에 표시된 모드와 의존성을 먼저 확인하세요. Forge 자체가 원인이라고 단정하지 마세요.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>로그 상세 정보: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalMCForge() {
		return "Forge: 치명적인 모드 로딩 오류";
	}

	@Override
	public String mensajeErrorCongelamientoVisceral(String duracion) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Visceral 정지 감시기가 Minecraft에서 "
				+ (duracion == null || duracion.isEmpty() ? "오랜 시간 동안" : duracion + " 동안")
				+ " 프레임이 렌더링되지 않았다고 기록했습니다. 화면 업데이트가 완료되지 않아 게임이 응답하지 않을 수 있으며, 정지가 풀리지 않으면 계속 멈춰 강제 종료되거나 충돌할 수 있습니다.</b>"
				+ "<p>원본 로그의 스레드 스냅샷에서 멈춘 호출이나 잠금 대기를 확인하세요. 이 기록만으로 Visceral이나 다른 모드가 원인이라고 단정할 수는 없습니다.</p>";
	}

	@Override
	public String nombreErrorCongelamientoVisceral() {
		return "Visceral: 게임 장시간 정지 (오류)";
	}

	@Override
	public String mensajeAdvertenciaCanalInvalidoModLoader() {
		return "<b style='color:#FFAA00;'>ModLoader 유효하지 않은 채널 이름.</b><p>모드가 너무 긴 이름(≥16자)의 패킷 채널을 등록했습니다. 패킷 통신이 제대로 작동하지 않을 수 있습니다.</p><p><b>해결 방법:</b> 더 짧은 채널 이름을 사용하도록 모드를 업데이트하세요.</p>";
	}

	@Override
	public String nombreAdvertenciaCanalInvalidoModLoader() {
		return "ModLoader: 유효하지 않은 채널 이름 (경고)";
	}

	@Override
	public String mensajeErrorRegistroPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP 패킷 등록 실패.</b><p>반사를 통한 Packet230 등록이 실패했습니다. 일반적으로 버전 불일치 때문입니다. 멀티플레이어 네트워킹이 작동하지 않습니다.</p><p><b>해결 방법:</b> ModLoaderMP가 Minecraft 버전과 일치하는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorRegistroPacketModLoaderMP() {
		return "ModLoaderMP: 패킷 등록 실패";
	}

	@Override
	public String mensajeErrorEntidadPersonalizadaModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP 사용자 정의 엔티티 생성 실패.</b><p>멀티플레이어 중 사용자 정의 엔티티를 초기화할 수 없습니다. 엔티티가 게임에 표시되지 않습니다.</p><p><b>해결 방법:</b> 엔티티를 제공하는 모드가 호환되는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorEntidadPersonalizadaModLoaderMP() {
		return "ModLoaderMP: 사용자 정의 엔티티 실패";
	}

	@Override
	public String mensajeErrorModNuloModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP null 모드 참조.</b><p>모드가 null 참조로 sendPacket 또는 sendKey를 호출했습니다. 이는 모드에서 프로그래밍 오류입니다.</p><p><b>해결 방법:</b> null 참조 오류가 있는 모드를 업데이트하거나 교체하세요.</p>";
	}

	@Override
	public String nombreErrorModNuloModLoaderMP() {
		return "ModLoaderMP: null 모드 참조";
	}

	@Override
	public String mensajeErrorDatosPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>ModLoaderMP 패킷 데이터 너무 큼.</b><p>패킷이 최대 크기를 초과하는 65535개 이상의 요소를 포함합니다. 패킷을 보낼 수 없습니다.</p><p><b>해결 방법:</b> 과도한 패킷을 보내는 모드를 업데이트하세요.</p>";
	}

	@Override
	public String nombreErrorDatosPacketModLoaderMP() {
		return "ModLoaderMP: 패킷 데이터 너무 큼";
	}

	@Override
	public String mensajeAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "<b style='color:#FFAA00;'>ModLoaderMP 중복 등록.</b><p>GUI 인벤토리 유형 또는 엔티티 ID가 두 번 등록되었습니다. 두 번째 등록은 무시됩니다.</p><p><b>해결 방법:</b> 충돌하는 모드를 확인하세요.</p>";
	}

	@Override
	public String nombreAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "ModLoaderMP: 중복 등록 (경고)";
	}

	@Override
	public String mensajeErrorPluginInvalidoCanary() {
		return "<b style='color:#FF4444;'>Canary/Neptune에서 유효하지 않은 플러그인.</b><p>Canary가 플러그인을 로드하지 못했습니다. 손상되었거나 Canary.inf 파일이 잘못되었거나 지정된 주요 클래스가 없습니다.</p><p><b>해결 방법:</b> 플러그인이 Canary/Neptune 버전과 호환되고 손상되지 않았는지 확인하세요.</p>";
	}

	@Override
	public String nombreErrorPluginInvalidoCanary() {
		return "Canary/Neptune: 유효하지 않은 플러그인";
	}

	@Override
	public String mensajeErrorDependenciaPluginCanary() {
		return "<b style='color:#FF4444;'>Canary/Neptune에서 플러그인 종속성 누락.</b><p>플러그인이 서버에 설치되지 않은 종속성을 선언했습니다. 종속성 없이 플러그인을 로드할 수 없습니다.</p><p><b>해결 방법:</b> 플러그인에 필요한 종속성을 설치하세요.</p>";
	}

	@Override
	public String nombreErrorDependenciaPluginCanary() {
		return "Canary/Neptune: 플러그인 종속성 누락";
	}

	@Override
	public String mensajeErrorConsistenciaHookCanary() {
		return "<b style='color:#FF4444;'>Canary/Neptune에서 훅 서명 오류.</b><p>플러그인이 잘못된 서명으로 훅 메서드를 등록했습니다. @HookHandler 메서드는 Hook의 하위 유형인 매개변수가 정확히 1개여야 합니다.</p><p><b>해결 방법:</b> 이 오류를 발생시키는 플러그인을 업데이트하거나 교체하세요.</p>";
	}

	@Override
	public String nombreErrorConsistenciaHookCanary() {
		return "Canary/Neptune: 훅 서명 불일치";
	}

	@Override
	public String mensajeAdvertenciaEjecucionHookCanary() {
		return "<b style='color:#FFAA00;'>Canary/Neptune에서 훅 예외.</b><p>플러그인이 이벤트(Hook) 처리 중 예외를 발생시켰습니다. 서버는 계속 실행되지만 영향을 받은 플러그인의 기능이 손상될 수 있습니다.</p><p><b>해결 방법:</b> 이 예외를 발생시키는 플러그인을 업데이트하거나 교체하세요.</p>";
	}

	@Override
	public String nombreAdvertenciaEjecucionHookCanary() {
		return "Canary/Neptune: 훅 예외 (경고)";
	}

	@Override
	public String mensajeErrorBaseDeDatosCanary() {
		return "<b style='color:#FF4444;'>Canary/Neptune에서 데이터베이스 오류.</b><p>Canary가 데이터베이스에 액세스할 수 없습니다. 연결 실패, 손상된 데이터베이스 어댑터 또는 잘못된 구성 때문일 수 있습니다.</p><p><b>해결 방법:</b> 데이터베이스 구성과 어댑터 호환성을 확인하세요.</p>";
	}

	@Override
	public String nombreErrorBaseDeDatosCanary() {
		return "Canary/Neptune: 데이터베이스 오류";
	}

	@Override
	public String mensajeErrorComandoCanary() {
		return "<b style='color:#FF4444;'>Canary/Neptune에서 명령 오류.</b><p>명령을 등록하지 못했습니다. 누락된 상위 명령, 다른 플러그인이 등록한 중복 명령 또는 명령 시스템 오류 때문일 수 있습니다.</p><p><b>해결 방법:</b> 플러그인 간 명령 충돌을 확인하세요.</p>";
	}

	@Override
	public String nombreErrorComandoCanary() {
		return "Canary/Neptune: 명령 오류";
	}

	@Override
	public String nombreProblemaModFaltaCaracteristicaJava() {
		return "Java 요구 사항이 충족되지 않은 모드";
	}

	@Override
	public String problemaModFaltaCaracteristicaJava(String mod, String idMod, String caracteristica,
			String minimo, String maximo, String actual) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "모드 '" + mod + "' (" + idMod + ") 가 요구하는 기능 '" + caracteristica + "': 필요: "
				+ minimo + " 이상, " + maximo + ",  미만이지만 사용 가능한 버전은 " + actual + ".</b>"
				+ "<br><br>"
				+ "<b>해결 방법:</b> 요구 사항을 충족하는 Java 버전을 설치하거나 모드를 업데이트/제거하세요.";
	}

	@Override
	public String ejemplosConfig() {
		return "예제";
	}

	@Override
	public String mostrarEjemplosConfig() {
		return "사이드바에 설정 예제 표시";
	}

	@Override
	public String todosTiposConfig() {
		return "모두";
	}

	@Override
	public String tipoBooleanoConfig() {
		return "불리언";
	}

	@Override
	public String tipoEnteroConfig() {
		return "정수";
	}

	@Override
	public String tipoEnteroLargoConfig() {
		return "긴 정수";
	}

	@Override
	public String tipoDecimalConfig() {
		return "소수";
	}

	@Override
	public String tipoTextoConfig() {
		return "텍스트";
	}
	@Override
	public String claveSubnodoNoDisponible() {
		return "비어 있지 않은 새 키를 입력하세요.";
	}

}
