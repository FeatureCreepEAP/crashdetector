package com.asbestosstar.crashdetector.idioma;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.Verificaciones;

public class Arabe implements Idioma {
	private final Config config = Config.obtenerInstancia();

	@Override
	public String codigo() {
		// TODO Auto-generated method stub
		return "ar";
	}

	@Override
	public String nombre_del_idioma_espanol_minusculas_ascii() {
		return "arabe";
	}

	@Override
	public String nombre_del_idioma() {
		return "العربية";
	}

	@Override
	public Path imagen_bandera() {
		return Statics.carpeta.resolve("imagenes").resolve("bandera_arabia.png");
	}

	@Override
	public String carpeta_de_mods_no_valido() {
		return "<span style='color:#" + config.obtenerColorError() + "'>مجلد mods غير صالح</span>";
	}

	@Override
	public String no_se_donde_esta_jar() {
		return "<span style='color:#" + config.obtenerColorError() + "'>لا يمكن إيجاد ملف JAR الخاص بـ"
				+ Statics.nombre_cd.obtener() + "</span>";
	}

	@Override
	public String buscando_para_pid(long pid) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>البحث عن PID: " + String.valueOf(pid)
				+ "</span>";
	}

	@Override
	public String pid_esta_muerto(long pid) {
		return "<span style='color:#" + config.obtenerColorAdvertencia() + "'>(PID: " + String.valueOf(pid)
				+ ") انتهى!</span>";
	}

	@Override
	public String no_tenemos_jvm() {
		return "<span style='color:#" + config.obtenerColorError() + "'>لا يوجد JVM</span>";
	}

	@Override
	public String problema_con_graficas_ati() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>قد يساعدك تحديث برامج تشغيل ATI/AMD الخاصة بك. اقرأ هذا الدليل لحل المشكلة: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace()
				+ "'>دليل تحديث التعريفات</a> https://www.amd.com/es/support/download/drivers.html تنزيل </span>";
	}

	@Override
	public String problema_con_graficas_nouveau() {
		return "<span style='color:#" + config.obtenerColorAdvertencia()
				+ "'>بعض الإصدارات القديمة تواجه أحيانًا مشكلات مع واجهة تحميل Nouveau المبكرة.</span>";
	}

	@Override
	public String problema_con_graficas_general() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>هناك مشكلة في تعريفات بطاقة الرسوميات الخاصة بك. إذا كنت تستخدم GPU/APU AMD/ATI، يرجى تحديث تعريفات AMD. إذا كنت تستخدم NVIDIA، تأكد من ضبط جميع حالات javaw.exe واللعبة لاستخدام البطاقة المستقلة. اقرأ هذا الدليل: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>دليل تحديث التعريفات</a></span>";
	}

	@Override
	public String fmlEarlyWindow() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>فشل تحميل نافذة FML المبكرة. لإصلاح هذا، انتقل إلى (.minecraft/config/fml.toml) وقم بتعيين earlyWindowProvider إلى \"none\". إذا كنت تستخدم Mac M1، تأكد من استخدام Java ARM وليس Intel x64. هذه مشكلة شائعة أيضًا مع التعريفات القديمة. إذا كنت تستخدم Windows ولم يفلح تعطيل هذا الإعداد، يرجى الرجوع إلى هذا الدليل: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>دليل تحديث التعريفات</a></span>";
	}

	@Override
	public String no_tienes_las_dependencias_necesarias() {
		return "<span style='color:#" + config.obtenerColorError() + "'>التبعيات المطلوبة مفقودة:</span>";
	}

	@Override
	public String linea_de_dependencia(String linea) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>"
				+ linea.replace("Requested by", "طلب بواسطة").replace("Expected range", "النطاق المتوقع") + "</span>";
	}

	@Override
	public String local_headless(String archivo) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>تقرير " + Statics.nombre_cd.obtener()
				+ " الخاص بك هنا <a href='" + archivo + "' style='color:#" + config.obtenerColorEnlace()
				+ "'>عرض التقرير</a></span>";
	}

	@Override
	public String texto_de_gui() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>هذه هي واجهة المستخدم الرسومية لـ"
				+ Statics.nombre_cd.obtener() + ". إذا أغلقت اللعبة بشكل طبيعي، يرجى تجاهل هذه الواجهة.</span>";
	}

	@Override
	public String texto_de_boton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorBoton() + "'>عرض التقرير</span>";
	}

	@Override
	public String texto_debajo_de_buton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>عرض التقرير المحلي في المتصفح.</span>";
	}

	@Override
	public String texto_de_buton_compartir_enlace() {
		return "مشاركة التقرير";
	}

	@Override
	public String texto_debajo_de_buton_compartir_enlace() {
		return "مشاركة التقرير. سيتم تحميل سجلاتك إلى securelogger.net والتقرير إلى مواقع أخرى.";
	}

	@Override
	public String problematico_jar() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف ملفات JAR مشكلة (الأولوية للـFATAL ثم عالية ومنخفضة):</b>";
	}

	@Override
	public String nivel() {
		return "<b style='color:#" + config.obtenerColorError() + "'> المستوى:</b> ";
	}

	@Override
	public String posibilidad_fatal() {
		return "<b style='color:#" + config.obtenerColorError() + "'>إمكانية أن يكون قاتلاً:</b> ";
	}

	@Override
	public String modids_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف ModID مشكلة (الأولوية للـFATAL ثم عالية ومنخفضة):</b>";
	}

	@Override
	public String packages_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف حزم مشكلة (الأولوية للـFATAL ثم عالية ومنخفضة):</b>";
	}

	@Override
	public String falta_de_clases_fatales() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات قاتلة (FATAL)، وهي مشكلة خطيرة. الأسباب الشائعة تشمل CoreMods تالفة أو تبعيات قاتلة. يمكنك استخدام QuickFix للبحث عن المودات التي تحتوي على فئات قاتلة. الفئات القاتلة المفقودة التي تم اكتشافها:</b>";
	}

	@Override
	public String corchetes_ondulados() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>المحتوى داخل {} (الأهم في الأعلى، يعرض أول 20 فقط):</b>";
	}

	@Override
	public String config_spongemixin_problematico() {
		return "<b style='color:#" + config.obtenerColorError() + "'>تم اكتشاف تكوين SpongeMixin مشكلة: " + "</b>";
	}

	@Override
	public String module_resolution_exception() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>لديك تعديلات تحتوي على حزم مكررة. يمكنك إصلاح هذا عن طريق حذف الحزمة (المجلد) من ملف الـ JAR، يمكنك فتح ملف الـ JAR باستخدام برنامج أرشيف مثل WinRAR أو 7z، كما يمكنك أيضًا تغيير امتداد الملف من .jar إلى zip ثم حذف المجلد ومن ثم إعادة تسميته مرة أخرى إلى ملف .jar.</span>";
	}

	@Override
	public String modlauncher_mods_duplicado(String linea) {
		return "<b style='color:#" + config.obtenerColorError() + "'>تم اكتشاف Mods مكررة</b> "
				+ linea.replace("from mod files", "من ملفات mod");
	}

	@Override
	public String mcforge_mod_sospechoso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>MinecraftForge اكتشف mod مشكوك فيه:</b> ";
	}

	@Override
	public String lithostichctov() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>CTOV يحتاج إلى lithostitched، يمكنك تثبيته من هنا: <a href='https://www.curseforge.com/minecraft/mc-mods/lithostitched' style='color:#"
				+ config.obtenerColorEnlace() + "'>Lithostitched</a></b>";
	}

	@Override
	public String necesitasSodiumParaIris() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لاستخدام Iris shaders أو Oculus، تحتاج إلى إصدار متوافق من SODIUM أو محمل آخر (Rubidium, Embedium, Bedium)</b>";
	}

	@Override
	public String kubeJSResourcePack(String mod_nombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>مشكلة في امتداد KubeJS </b>" + mod_nombre;
	}

	@Override
	public String problema_con_graficas_nvidia_windows_viejo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف مشكلات مع برامج تشغيل NVIDIA في الإصدارات السابقة من Windows 11." + "</span><br/><br/>"
				+ "لضمان أن Minecraft (والـ JVM الحالية) يستخدمان وحدة معالجة الرسوميات المخصصة NVIDIA، اتبع الخطوات التالية:<br/><br/>"
				+ "1. <strong>حدد ملف تنفيذي Java:</strong><br/>"
				+ "   - يستخدم هذا البرنامج الملف التنفيذي التالي لـ Java: " + obtenerRutaJava() + "<br/>"
				+ "   - إذا لم ترَ مسارًا محددًا، يمكنك العثور على الملف التنفيذي لـ Java بالبحث عن 'java.exe' في نظامك.<br/><br/>"
				+ "2. <strong>افتح لوحة تحكم NVIDIA:</strong><br/>"
				+ "   - انقر بزر الماوس الأيمن على سطح المكتب وحدد 'لوحة تحكم NVIDIA'.<br/><br/>"
				+ "3. <strong>قم بتكوين وحدة معالجة الرسوميات المفضلة:</strong><br/>"
				+ "   - في لوحة تحكم NVIDIA، انتقل إلى 'إدارة إعدادات 3D'.<br/>"
				+ "   - حدد خيار 'إعدادات برنامج محدد'.<br/>"
				+ "   - انقر على 'إضافة' وابحث عن الملف التنفيذي لـ Java الذي تم تحديده سابقًا (مثل: 'java.exe').<br/>"
				+ "   - تأكد من أنه مُعد لاستخدام 'معالج عالي الأداء (NVIDIA)'.<br/><br/>"
				+ "4. <strong>احفظ التغييرات:</strong><br/>" + "   - طبق التغييرات وأغلق لوحة تحكم NVIDIA.<br/><br/>"
				+ "5. <strong>أعد تشغيل Minecraft:</strong><br/>"
				+ "   - أعد تشغيل Minecraft لتصبح التغييرات نافذة.<br/><br/>"
				+ "إذا كنت تستخدم Windows Server 2022 أو Windows 10، فإن هذه الخطوات صالحة طالما لديك أحدث برامج تشغيل NVIDIA مثبتة.<br/><br/>"
				+ "ملاحظة: إذا لم تتمكن من العثور على لوحة تحكم NVIDIA، تأكد من أن برامج تشغيل NVIDIA مثبتة بشكل صحيح.";
	}

	@Override
	public String problema_con_graficas_nvidia_windows_nuevo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف مشكلات مع برامج تشغيل NVIDIA في Windows 11/Server 2025 أو أحدث." + "</span><br/><br/>"
				+ "لضمان أن Minecraft (والـ JVM الحالية) يستخدمان وحدة معالجة الرسوميات المخصصة NVIDIA، اتبع الخطوات التالية:<br/><br/>"
				+ "1. <strong>حدد ملف تنفيذي Java:</strong><br/>"
				+ "   - يستخدم هذا البرنامج الملف التنفيذي التالي لـ Java: " + obtenerRutaJava() + "<br/>"
				+ "   - إذا لم ترَ مسارًا محددًا، يمكنك العثور على الملف التنفيذي لـ Java بالبحث عن 'java.exe' في نظامك.<br/><br/>"
				+ "2. <strong>افتح تطبيق الإعدادات:</strong><br/>"
				+ "   - اضغط على المفاتيح <code>Win + I</code> لفتح تطبيق الإعدادات.<br/>"
				+ "   - انتقل إلى <strong>النظام > الشاشة > الرسوميات</strong>.<br/><br/>"
				+ "3. <strong>قم بتكوين وحدة معالجة الرسوميات المفضلة:</strong><br/>"
				+ "   - في قسم 'الرسوميات', انقر على 'إعدادات الرسوميات الافتراضية'.<br/>"
				+ "   - حدد 'تطبيقات سطح المكتب' ثم انقر على 'استعراض'.<br/>"
				+ "   - ابحث وحدد الملف التنفيذي لـ Java الذي تم تحديده سابقًا (مثل: 'java.exe').<br/>"
				+ "   - بمجرد الإضافة، حدد تطبيق Java في القائمة وقم بتكوينه لاستخدام 'الأداء العالي (NVIDIA)'.<br/><br/>"
				+ "4. <strong>احفظ التغييرات:</strong><br/>" + "   - طبق التغييرات وأغلق تطبيق الإعدادات.<br/><br/>"
				+ "5. <strong>أعد تشغيل Minecraft:</strong><br/>"
				+ "   - أعد تشغيل Minecraft لتصبح التغييرات نافذة.<br/><br/>"
				+ "إذا كنت تستخدم Windows 11 أو Windows Server 2025+، فإن هذه الخطوات صالحة طالما لديك أحدث برامج تشغيل NVIDIA مثبتة.<br/><br/>"
				+ "ملاحظة: إذا لم تتمكن من العثور على خيار إعدادات الرسوميات، تأكد من أن برامج تشغيل NVIDIA مثبتة بشكل صحيح.";
	}

	@Override
	public String segundo60Tick() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>خادمك أو عالمك لديه تicks تتجاوز 60 ثانية. قد يكون ذلك بسبب التعديلات التي تبطئ الخادم أو أن الأجهزة ضعيفة جدًا.</b>";
	}

	@Override
	public String noTieneMemoria() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لا تملك ذاكرة RAM/ذاكرة كافية. تحتاج إلى تخصيص المزيد.</b>";
	}

	@Override
	public String theseus() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>يواجه Theseus أيضًا مشاكل أخرى، بما في ذلك فشله في إزالة التعديلات عند محاولة ذلك. إذا كنت بحاجة إلى تشغيل ملفات mrpack، يمكنك استخدام مشغلات أخرى مثل Prism Launcher (مخصص لـ modrinth.com فقط)، ATLauncher (مخصص لـ modrinth.com فقط)، أو Hello Minecraft Launcher (يدعم modrinth.com و bbsmc.net).</b>";
	}

	@Override
	public String noTieneConsolaDeLauncherCursedForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>أنت تستخدم خيار \"تخطي تشغيل المشغّل\" (تطبيق CurseForge). أحيانًا يسبب هذا مشاكل يصعب اكتشافها. يعود ذلك إلى خيار \"تخطي تشغيل المشغّل\" في إصدارات قديمة من تطبيق CurseForge أو في الإصدار الجديد. قم بتعطيله واستخدم خيار \"Mojang Launcher\" في إعدادات CurseForge. يمكنك مشاهدة هذا الفيديو باللغة الإنجليزية من Claws of Berk (انتقل إلى 1:11) "
				+ "<a href='https://youtu.be/g847O_2LjoE?si=8Y_oj3zyyhYTrSkv&t=71' style='color: inherit;'>هنا</a>.</b>";
	}

	@Override
	public String faltar_de_clases_advertencia() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>تحذير: تم اكتشاف فئات مفقودة (تحذير). عادةً ليست خطيرة، ولكنها قد تسبب مشاكل — تختلف عن الأخطاء القاتلة. الأسباب الشائعة تشمل CoreMods تالفة أو تبعيات مفقودة. يمكنك استخدام QuickFix للبحث عن المودات التي تحتوي على فئات ناقصة. الفئات المفقودة المكتشفة:</b>";
	}

	@Override
	public String noResultados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>لا نتائج</b>";
	}

	@Override
	public String ubicacionesDeLogs() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>مواقع السجلات:</b>";
	}

	@Override
	public String infoDeVerificaciones() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>إليك نتائج عمليات التحقق الخاصة بك. اعمل ببطء؛ عادةً، السبب الصحيح يكون في الفحص الأول أو الثاني. يمكنك استخدام البقية (الأخطاء من 3 فما فوق) للتأكيد، لكنها غالبًا أخطاء متسلسلة يمكن تجاهلها. الأعطال تحدث بشكل طبقي، لذا فإن إصلاح المشكلة الأساسية سيحل هذا الخطأ المحدد. ومع ذلك، قد يظهر غدًا خطأ جديد غير مرتبط بالخطأ الحالي، لأن خطأً واحدًا غالبًا ما يمنع ظهور آخر في وحدة التحكم.</b>";
	}

	@Override
	public String versionDeJava() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يرجى استخدام Java 17 للإصدارات 1.17-1.20.4 وJava 21 لأي إصدار أحدث. استخدم Java 8 لأي إصدار أقدم. [دليل](https://mikumikudance.jp/index.php?title=Installing_Java_For_Minecraft). إذا كنت لا تزال تواجه مشاكل، فقد يكون ذلك لأن بعض التعديلات تحتوي على ملفات قديمة جدًا أو جديدة جدًا.</b>";
	}

	@Override
	public String java22() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Java 22 وما فوقه لا يعمل على إصدارات Minecraft الأقل من 1.20.5 لمعظم مُحمّلات التعديلات بسبب أن ASM قديم.</b>"
				+ versionDeJava();
	}

	@Override
	public String javaObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Java قديم </b>" + versionDeJava();
	}

	@Override
	public String jpms_modules_faltas(String mod_necesitas, String submod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>تحتاج إلى وحدة JPMS " + mod_necesitas + " من "
				+ submod + "</b>";
	}

	@Override
	public String null_pointer_error(String metodo, String objeto) {
		return "<b style='color:#" + config.obtenerColorError() + "'>لا يمكن استدعاء " + metodo + " لأن " + objeto
				+ " هو قيمة خالية</b>";
	}

	@Override
	public String analisisAvanzado() {
		return "التحليل المتقدم";
	}

	@Override
	public String seleccionarCarpeta() {
		return "اختيار المجلد";
	}

	@Override
	public String cadenaBusqueda() {
		return "سلسلة البحث";
	}

	@Override
	public String usarRegex() {
		return "استخدام التعبيرات النمطية";
	}

	@Override
	public String ignorarMayusculas() {
		return "تجاهل حالة الأحرف";
	}

	@Override
	public String buscar() {
		return "بحث";
	}

	@Override
	public String busquedaEnProgreso() {
		return "البحث قيد التنفيذ";
	}

	@Override
	public String noSeEncontraronResultados() {
		return "لم يتم العثور على نتائج";
	}

	@Override
	public String errorBusqueda() {
		return "خطأ في البحث";
	}

	@Override
	public String noRegistroDeLauncher() {
		return "!لم يتم العثور على سجلات المشغل. قد يؤدي هذا إلى تعقيد التحقيق\n" + "                \n"
				+ "                للحصول على السجلات الصحيحة:\n"
				+ "                - MultiMC/PolyMC/PrismLauncher/: ملاحظة: السجلات المكتشفة تلقائيًا ليست صحيحة.\n"
				+ "                  1. افتح واجهة المثيل\n" + "                  2. انتقل إلى قسم \"Minecraft Log\"\n"
				+ "                  3. انقر بزر الماوس الأيمن وانسخ المحتوى\n" + "                - CurseForgeApp:\n"
				+ "                  1. أعد تشغيل اللعبة دون تخطي المشغل\n" + "                  \n";
	}

	@Override
	public String omitirYCerrar() {
		return "تخطي وإغلاق";
	}

	@Override
	public String guardarYCerrar() {
		return "حفظ وإغلاق";
	}

	@Override
	public String pegaLosRegistrosAqui() {
		return "الصق السجلات هنا";
	}

	@Override
	public String archivo() {
		return "ملف";
	}

	@Override
	public String incluir() {
		return "تضمين";
	}

	@Override
	public String abrir() {
		return "فتح";
	}

	@Override
	public String endpointDeInforme() {
		return "نقطة نهاية التقرير";
	}

	@Override
	public String sitoDeLogging() {
		return "موقع تسجيل:";
	}

	@Override
	public String apiDeLogging() {
		return "واجهة برمجة تطبيقات تسجيل:";
	}

	@Override
	public String anonimizarRegistros() {
		return "إخفاء هوية السجلات ";
	}

	@Override
	public String botonDeCompartirInforme() {
		return "مشاركة التقرير وجميع السجلات المحددة";
	}

	@Override
	public String arco() {
		return "يسمح لك هذا الحوار بمشاركة السجلات باستخدام واجهة برمجة تطبيقات SecureLogger "
				+ "على <a href=\"https://securelogger.net\">securelogger.net</a>. عند الضغط على زر مشاركة التقرير، "
				+ "يُرسَل تقريرك إلى نقطة النهاية المحددة (افتراضيًا: asbestosstar.egoism.jp) (يمكن تغييرها في الأسفل). "
				+ "يمكنك مشاركة جميع السجلات المحددة مع التقرير. إذا كنت لا ترغب في الرفع، فلا تستخدم هذا الحوار! "
				+ "نحن لا نعالج تقريرك على نقطة النهاية الرسمية (<a href=\"https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb\">https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb</a>); "
				+ "نقوم فقط بإزالة الروابط غير المسموح بها. الكود متاح هنا: <a href=\"https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/crash_detector_servidor.rb\">الكود المصدري</a>. "
				+ "يُستخدم هذا فقط لعرض معلومات عن عطلك ورابط السجلات. ومع ذلك، يمكنك استخدام نقطة نهاية مخصصة قد لا تتبع نفس الأساليب. "
				+ "أنت تستخدم موقع التقارير " + Config.obtenerInstancia().obtenerSitoDeInformes() + " وموقع السجلات "
				+ Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado() + ". "
				+ "يمكنك أيضًا مشاركة سجلات فردية دون تقرير بالضغط على أزرار المشاركة بجانب أسماء السجلات الفردية؛ "
				+ "ستُرسَل السجلات إلى موقع السجلات المحدد. " + Statics.nombre_cd.obtener()
				+ " على إخفاء هوية السجلات افتراضيًا، الذي يحاول إزالة أسماء المستخدمين، UUID، "
				+ "رموز الوصول، معرّفات الجلسة، عناوين IP والبيانات الأخرى. لكنه ليس مثاليًا. ومع ذلك، يمكن لمُنشئ حزمة التعديلات تعطيله. "
				+ "يمكنك تفعيله أو تعطيله عبر خانة الاختيار في أسفل هذه الشاشة. أنت متحكم في بياناتك؛ القرار لك أين ترفع بياناتك. "
				+ "مواقع السجلات مملوكة لأطراف ثالثة غالبًا ما تكون ملكيتها مخفية لأسباب تتعلق بالخصوصية. أنت تتحمل المسؤولية الكاملة عن إدارة بياناتك والمخاطر المرتبطة بها. "
				+ "حوار المشاركة في " + Statics.nombre_cd.obtener() + " هو مجرد واجهة تتيح لك إدارة ذلك. "
				+ "من المهم أن تكون على دراية بـ GDPR و ARCO. "
				+ "إذا كنت في أوروبا، يمكنك استخدام <a href=\"https://securelogger.top\">securelogger.top</a> المستضاف في ألمانيا بواسطة Hetzner. "
				+ "لمزيد من المعلومات القانونية، راجع الروابط التالية: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf\">LFPDPPP</a>, "
				+ "<a href=\"https://eur-lex.europa.eu/legal-content/EN/TXT/PDF/?uri=CELEX:32016R0679\">GDPR</a>, "
				+ "<a href=\"https://www.ppc.go.jp/files/pdf/20220401_personal_basicpolicy.pdf\">السياسة الأساسية لحماية البيانات في اليابان</a>.";
	}

	@Override
	public String enlaceDelReporte() {
		return "رابط التقرير:";
	}

	@Override
	public String resumenCompartirMomoseNina() {
		return "يمكنك مشاركة تقرير للدعم أو رفع السجلات منفردة أو مشاركة نسخة من اللعبة. نفتقد Momose Nina.";
	}

	@Override
	public String registrosIndividualesCompartir() {
		return "السجلات الفردية";
	}

	@Override
	public String privacidadConfiguracionCompartir() {
		return "الخصوصية والإعدادات";
	}

	@Override
	public String ultimoResultadoCompartir() {
		return "أحدث نتيجة";
	}

	@Override
	public String guardarConfigDeCompartir() {
		return "حفظ إعدادات المشاركة";
	}

	@Override
	public String registroDemasiadoGrande() {
		return "السجل كبير جدًا لهذا الموقع. يرجى اختيار موقع آخر والمحاولة مرة أخرى.";
	}

	@Override
	public String errorConPublicarRegistro(String error) {
		return "خطأ في نشر السجل " + error;
	}

	@Override
	public String apiDeRegistroNoExiste() {
		return "واجهة برمجة تطبيقات السجل غير موجودة. يرجى تغيير واجهة برمجة التطبيقات في الإعدادات.";
	}

	@Override
	public String errorSSL() {
		return "لديك خطأ في بروتوكول طبقة المقابس الآمنة (SSL). هذا شائع مع إصدارات قديمة من Java، "
				+ "بما في ذلك إصدارات Java 8 في مشغل Minecraft الافتراضي والإصدارات الموجودة على sun.com و java.com. "
				+ "يؤثر هذا على العديد من الجوانب، مثل ملفات JAR الخاصة بمثبت MinecraftForge، " + "وظيفة مشاركة تقارير "
				+ Statics.nombre_cd.obtener()
				+ " عند استخدام نقطة النهاية الافتراضية، وبعض الإضافات التي تتطلب الإنترنت "
				+ "وبعض مواقع التسجيل. إذا حدث هذا لك أثناء محاولة مشاركة تقرير، "
				+ "ما عليك سوى إرفاق لقطة شاشة واختيار موقع تسجيل متوافق مع إصدارات Java 8 القديمة.";
	}

	@Override
	public String errorJavaFMLVersion(String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "إصدار JavaFML غير متوافق: مطلوب الإصدار "
				+ requerido + "، تم اكتشاف " + encontrado + "</b>";
	}

	@Override
	public String errorJavaFML_MCForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "انتباه! JavaFML يتطلب إصدارًا محددًا من Minecraft Forge</b>";
	}

	@Override
	public String errorProveedorVersion(String archivoJar, String proveedor, String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "ملف JAR '" + archivoJar
				+ "' يتطلب مزود اللغة '" + proveedor + "' الإصدار '" + requerido
				+ "' أو أحدث، ولكن تم العثور فقط على الإصدار '" + encontrado + "'.</b>";
	}

	@Override
	public String advertenciaMalwareFalso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تنبيه! Crash Assistant هو كاشف برامج ضارة مزيف. يقوم بحظر اللعبة عن التشغيل بشكل متعمد، مع تجاهل حريتك في متابعة اللعب باستخدام التعديلات التي يستهدفها. "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/8decd964e629100f36fc72ca2eb3c1226652f223/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/mod_list/MalwareMod.java#L7'>عرض كود MalwareMod.java</a>   "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/0787924a97a29fec8a83969fae3e87e30d816f22/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/loading_utils/JarInJarHelper.java#L185'>عرض كود JarInJarHelper.java</a>. "
				+ "هذا التعديل فقط هو الموجود في قائمتهم حالياً، وهم يستهدفون فقط موقع تسجيل السجلات الافتراضي، والذي يمكن للمستخدم تغييره، وهذا يحدث فقط إذا اخترت صراحة استخدام ميزة مشاركة السجلات المدمجة. CrashAssistant لا يقوم بأي فحوصات لتحديد موقع التسجيل المستخدم ولا يشرح كيفية تغييره (هناك قائمة منسدلة في أسفل مربع الحوار الخاص بالمشاركة)، وبغض النظر عن الموقع الذي قمت بتكوينه، فإن CrashAssistant سيمنع تشغيل اللعبة. في رسالتهم يقولون أن تقوم بإجراء بحثك الخاص، افعل ذلك، انظر إلى كود "
				+ Statics.nombre_cd.obtener()
				+ " وCrash Assistant وافهم ما يقومون به، لا تعتمد على استدعاء السلطة.</b>";
	}

	@Override
	public String error_clase_no_encontrada_mcforge_mod_suspechoso(String idMod, String claseNoEncontrada) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "فشل المود '" + idMod
				+ "' لأن الصنف المطلوب لم يتم العثور عليه: '" + claseNoEncontrada
				+ "'. تأكد من أن جميع التبعيات مثبتة بشكل صحيح.</b>";
	}

	@Override
	public String waterMediaTL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Watermedia قد حظر اللعب باستخدام TLauncher.</b>";
	}

	@Override
	public String optifineObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "أنت تستخدم إصدارًا من Optifine لنسخة قديمة من Minecraft. تحتاج إلى استخدام إصدار Optifine المخصص للإصدار الذي تستخدمه من Minecraft.</b>";
	}

	@Override
	public String servicioMLNoPudoCargar(String servicio) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "لم يتمكن من تحميل خدمة ModLauncher: </b>"
				+ servicio + ".";
	}

	@Override
	public String errorConJSONDeRegistro(String archivoJar, String recurso) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ في تحليل ملف JSON '" + recurso
				+ "' من ملف JAR '" + archivoJar + "'. هناك مشاكل في التسجيل.</b>";
	}

	@Override
	public String errorVersionDependencia(String modId, String dependencia, String requerido, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "خطأ: المود '" + modId + "' يتطلب الإصدار '"
				+ requerido + "' أو أحدث من '" + dependencia + "'، لكن تم العثور على '" + actual + "'." + "</span>";
	}

	@Override
	public String gpu_no_compatible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "بطاقة الرسومات الخاصة بك لا تدعم إصدار OpenGL المطلوب لهذه نسخة اللعبة. قم بتحديث برامج التشغيل الخاص بك أو استبدل بطاقة الرسومات الخاصة بك.</b>";
	}

	@Override
	public String recomendacionMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "قم بزيادة الذاكرة المخصصة للعبة أو قلل من استخدام التعديلات/الإضافات</b>";
	}

	@Override
	public String error32BitMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "تم اكتشاف JVM بـ 32 بت: لا يمكن استخدام أكثر من 4 جيجابايت من ذاكرة الوصول العشوائي. "
				+ "قم بتثبيت JVM بـ 64 بت للاستفادة من كل ذاكرتك المتاحة</b>";
	}

	@Override
	public String permGenError() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "خطأ حرج في ذاكرة PermGen. قم بزيادة مساحة الذاكرة الدائمة أو قلل من تحميل الفئات</b>";
	}

	public String errorCompatibilidadJava8() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "خطأ في التوافق بين Java 8 والإصدارات الحديثة</b>";
	}

	public String errorJava9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 9+ غير مدعوم - استخدم Java 8 لنسخ Forge القديمة</b>";
	}

	public String errorJava8Requerido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 8 مطلوب (الإصدار 52.0). قم بالتحديث أو التهيئة بشكل صحيح</b>";
	}

	@Override
	public String errorDeBloqueTeselado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "خطأ حرج في التوافق: الكتل غير مدعومة في هذه النسخة. "
				+ "تأكد من أن إصدارات التعديلات والخادم متوافقة</b>";
	}

	@Override
	public String errorMonitorLWJGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ في تكوين الشاشات: "
				+ "تعذر تعيين وضع الشاشة. " + "تحقق من:</b>" + "<br>- تكوين شاشات متعددة"
				+ "<br>- برامج تشغيل بطاقة الرسوميات المحدثة" + "<br>- الدقة المدعومة من النظام";
	}

	@Override
	public String errorOpcionesGCJava() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ في خيارات Java: "
				+ "خيارات جامع القمامة متعارضة. " + "تأكد من عدم دمج عدة خوارزميات GC في معلمات JVM</b>";
	}

	@Override
	public String errorConfigMCForge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ تكوين NightConfig/Forge حرج: "
				+ "ملف التكوين تالف أو غير مكتمل. "
				+ "قد يكون هذا ناتجًا عن ملفات تكوين فارغة (غالبًا بحجم 0 بايت) في مجلد 'config' في إصدارات قديمة أو معدلة من NightConfig. "
				+ "في معظم الإصدارات، سيحلّ Night Config Fixes المشكلة، لكن إذا كنت تستخدم إصدارًا غير متوافق أو إصدارًا معدلًا من NightConfig، فستحتاج إلى حذف ملفات التكوين يدويًّا. "
				+ "هذا المشكل شائع أكثر في إصدارات MC Forge القديمة (التي تتضمن NightConfig) وفي وحدات FabricMC القديمة التي تحزم NightConfig، لكنه قد يظهر أيضًا في بعض الإصدارات المخصصة من NightConfig. "
				+ "مزيد من المعلومات حول الحلول متاح في <a href='https://www.curseforge.com/minecraft/mc-mods/night-config-fixes'>Night Config Fixes</a>.</b>";
	}

	@Override
	public String problema_con_graficas_intel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في برنامج تشغيل Intel HD Graphics. الحلول:</b>"
				+ "<br>1. قم بتحديث برامج تشغيل Intel من <a href='https://www.intel.com/content/www/us/en/download-center/home.html'>intel.com</a> (الإصدار الأدنى 15.xx.xx.xx)"
				+ "<br>2. في Minecraft: الخيارات → الفيديو → قم بتفعيل 'Enable VBOs' و 'VSync'"
				+ "<br>3. خصص 1GB-2GB من ذاكرة الوصول العشوائي للعبة في المشغل"
				+ "<br>4. قم بإيقاف تشغيل مضاد الفيروسات/جدار الحماية مؤقتًا أثناء التحديث";
	}

	public String nombre_de_faltar_de_clases_advertencia() {
		return "تحذير: اكتشاف فئات مفقودة";
	}

	public String nombre_de_bloque_teselado() {
		return "خطأ في عرض الكتل";
	}

	public String nombre_de_contenido_de_stacktrace() {
		return "تحليل سجل الأخطاء (stack trace)";
	}

	public String nombre_de_cursed_consola() {
		return "وحدة تحكم CurseForge غير مكتملة";
	}

	public String nombre_de_early_window() {
		return "خطأ نافذة مبكرة (FMLEarlyWindow)";
	}

	public String nombre_de_drivers() {
		return "مشكلات برامج تشغيل الفيديو";
	}

	public String nombre_de_error_de_config_mcforge() {
		return "تكوين MCForge تالف";
	}

	public String nombre_de_error_de_monitor_lwjgl() {
		return "فشل وضع العرض (LWJGL)";
	}

	public String nombre_de_fabricmc_runtime_error_provided_by() {
		return "خطأ بدء تشغيل FabricMC";
	}

	public String nombre_de_falta_module_jmps() {
		return "وحدات JPMS مفقودة";
	}

	public String nombre_de_faltar_de_clases() {
		return "فئات مفقودة حرجة";
	}

	public String nombre_de_faltas_dependencias_de_modlauncher() {
		return "تراكمات ModLauncher مفقودة";
	}

	public String nombre_de_java_versiones() {
		return "إصدارات Java غير متوافقة";
	}

	public String nombre_de_faltar_de_kubejs_resourcepack() {
		return "خطأ موارد KubeJS";
	}

	public String nombre_de_lenguaje_proveedor_check() {
		return "مزود اللغة غير متوافق";
	}

	public String nombre_de_faltar_de_liyhostictchctov() {
		return "خطأ Litchhost";
	}

	public String nombre_de_malware_falso_crash_assistant() {
		return "اكتشاف برامج ضارة كاذبة";
	}

	public String nombre_de_mcforge_mod_sespechoso() {
		return "اكتشاف تعديل مشبوه";
	}

	public String nombre_de_mods_duplicados_modlauncher() {
		return "تعديلات مكررة في ModLauncher";
	}

	public String nombre_de_modules_duplicados_jmps() {
		return "تعارض وحدات JPMS";
	}

	public String nombre_de_necesitas_sodium() {
		return "يتطلب Sodium لـ Iris";
	}

	public String nombre_de_no_puede_analizar_json_de_registro() {
		return "فشل في تحليل ملف JSON للسجل";
	}

	public String nombre_de_no_tiene_memoria() {
		return "ذاكرة غير كافية";
	}

	public String nombre_de_null_pointer() {
		return "خطأ مؤشر فارغ (NullPointerException)";
	}

	public String nombre_de_opciones_java_gc_invalidas() {
		return "خيارات جمع القمامة (GC) غير صالحة";
	}

	public String nombre_de_optifine_obsoleta() {
		return "OptiFine قديمة/غير متوافقة";
	}

	public String nombre_de_60_segundo_trick() {
		return "نقرة خادم حرجة (60 ثانية)";
	}

	public String nombre_de_servicio_de_modlauncher_no_funciona() {
		return "خدمات ModLauncher معطلة";
	}

	public String nombre_de_spongemixin_configs_problematicos() {
		return "تكوينات SpongeMixing مشكلة";
	}

	public String nombre_de_theseus() {
		return "Theseus غير متوافق";
	}

	public String nombre_de_watermedia_tl() {
		return "TLauncher غير مدعوم من WATERMeDIA";
	}

	@Override
	public String auditorias_transformer() {
		return "تدقيقات التحويل";
	}

	@Override
	public String auditorias_transformer_detectadas() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "هذه هي نتائج محتويات تدقيقات التحويل في مشغل الفانيليا. عادةً ما تكون أقل دقة من محلل StackTrace، لكن مشغل الفانيليا لا يحتوي دائمًا على محتوى لـ {}</b>";
	}

	@Override
	public String descripcionEscanerMCreator() {
		return "يبحث هذا في إضافاتك عن الإضافات المصنوعة باستخدام MCreator. على الرغم من أن معظم إضافات MCreator جيدة وهناك العديد من الإضافات الرائعة التي تم إنشاؤها باستخدام MCreator، إلا أنها أحيانًا تحتوي على مشاكل ولديها سمعة سيئة. هذا يساعد في تحديدها. لاحظ أن حتى الإضافات ذات التقييم العالي قد لا تكون بالضرورة من MCreator؛ على سبيل المثال، قد تكون لديها تكامل مع MCreator.";
	}

	@Override
	public String escanear() {
		return "فحص";
	}

	@Override
	public String cargando() {
		return "جارٍ التحميل";
	}

	@Override
	public String inicioApp() {
		return "بدء اللعبة/التطبيق";
	}

	@Override
	public String ajustesCrashDetector() {
		return "إعدادات " + Statics.nombre_cd.obtener();
	}

	@Override
	public String confidencialidad() {
		return "الخصوصية";
	}

	@Override
	public String tooltip() {
		return "تلميح الأدوات";
	}

	@Override
	public String config() {
		return "الإعدادات";
	}

	@Override
	public String abrirCarpeta() {
		return "فتح المجلد";
	}

	@Override
	public String actualizar() {
		return "تحديث";
	}

	@Override
	public String anadirRegistro() {
		return "إضافة سجل";
	}

	@Override
	public String usarIdiomaDelSistema() {
		return "استخدام لغة النظام";
	}

	@Override
	public String volver() {
		return "رجوع";
	}

	@Override
	public String colorFondo() {
		return "لون الخلفية (#RRGGBB):";
	}

	@Override
	public String colorTexto() {
		return "لون النص (#RRGGBB):";
	}

	@Override
	public String colorBoton() {
		return "لون الزر (#RRGGBB):";
	}

	@Override
	public String colorCajaTexto() {
		return "لون مربع النص (#RRGGBB):";
	}

	@Override
	public String colorEnlace() {
		return "لون الرابط (#RRGGBB):";
	}

	@Override
	public String colorTitulosConsolas() {
		return "لون عناوين الكونسول (#RRGGBB):";
	}

	@Override
	public String colorError() {
		return "لون الخطأ (#RRGGBB):";
	}

	@Override
	public String colorAdvertencia() {
		return "لون التحذير (#RRGGBB):";
	}

	@Override
	public String colorInfo() {
		return "لون المعلومات (#RRGGBB):";
	}

	@Override
	public String colorTitulo() {
		return "لون العنوان (#RRGGBB):";
	}

	@Override
	public String colorEnlaceTexto() {
		return "لون نص الرابط (#RRGGBB):";
	}

	@Override
	public String transformacionDeMinecraftCodigo0() {
		return "فتح " + Statics.nombre_cd.obtener() + " فقط عند الفشل";
	}

	@Override
	public String activar_parche() {
		return "تفعيل التصحيح";
	}

	@Override
	public String noHaySolucionDisponible() {
		return "لا توجد حلول متاحة";
	}

	@Override
	public String error() {
		return "خطأ";
	}

	@Override
	public String error_al_eliminar_jar() {
		return "خطأ أثناء حذف Jar";
	}

	@Override
	public String jar_eliminado_exitosamente() {
		return "تم حذف Jar بنجاح";
	}

	@Override
	public String exito() {
		return "نجاح";
	}

	@Override
	public String eliminar() {
		return "حذف";
	}

	@Override
	public String error_al_eliminar_paquete() {
		return "خطأ أثناء حذف الحزمة";
	}

	@Override
	public String paquete_eliminado_exitosamente() {
		return "تم حذف الحزمة بنجاح";
	}

	@Override
	public String eliminar_paquete() {
		return "حذف الحزمة";
	}

	@Override
	public String no_se_encontraron_mods_con_paquete() {
		return "لم يتم العثور على تعديلات مع الحزمة";
	}

	@Override
	public String no_se_puede_eliminar_paquete() {
		return "لا يمكن حذف الحزمة";
	}

	@Override
	public String eliminar_jar() {
		return "حذف Jar";
	}

	@Override
	public String no_se_encontraron_mods_duplicados() {
		return "لم يتم العثور على تعديلات مكررة";
	}

	@Override
	public String archivo_no_encontrado() {
		return "الملف غير موجود";
	}

	@Override
	public String directorio_eliminado() {
		return "المجلد محذوف";
	}

	@Override
	public String error_al_eliminar_jar_anidado() {
		return "خطأ في حذف ملف Jar المتداخل";
	}

	@Override
	public String archivo_interno_no_encontrado() {
		return "لم يتم العثور على الملف الداخلي";
	}

	@Override
	public String archivo_eliminado() {
		return "تم حذف الملف";
	}

	@Override
	public String error_al_eliminar_archivo() {
		return "خطأ في حذف الملف";
	}

	@Override
	public String archivo_externo_no_valido() {
		return "الملف الخارجي غير صالح";
	}

	@Override
	public String elemento_mod_eliminado() {
		return "تم حذف عنصر التعديل";
	}

	@Override
	public String error_al_reemplazar_jar_externo() {
		return "خطأ في استبدال ملف Jar الخارجي";
	}

	@Override
	public String error_al_eliminar_elemento_mod() {
		return "خطأ في حذف عنصر التعديل";
	}

	@Override
	public String error_al_eliminar_directorio() {
		return "خطأ في حذف المجلد";
	}

	@Override
	public String formato_invalido_para_jar_anidado() {
		return "صيغة غير صالحة لملف Jar المتداخل";
	}

	@Override
	public String jar_anidado_eliminado() {
		return "تم حذف ملف Jar المتداخل";
	}

	@Override
	public String error_al_limpiar_temporales() {
		return "خطأ في تنظيف الملفات المؤقتة";
	}

	@Override
	public String mensaje_de_trace_fatal_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>رسالة تتبع قاتلة أخيرة (غير مترجمة):</b> ";
	}

	@Override
	public String mensaje_de_trace_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>رسالة تتبع أخيرة (غير مترجمة):</b> ";
	}

	@Override
	public String solucionParaAdvertenciaFaltasClases() {
		return "يمكنك البحث في قاعدة بيانات WaifuNeoForge للعثور على المودات. اختر إصدار اللعبة، ومحمل المودات، واسم الفئة. استخدم أقرب تطابق ممكن. يمكنك البحث مرة واحدة كل دقيقة.";
	}

	@Override
	public String solucionFaltasClases() {
		return "يمكنك البحث في قاعدة بيانات WaifuNeoForge للعثور على المودات. اختر إصدار اللعبة، ومحمل المودات، واسم الفئة. استخدم أقرب تطابق ممكن. يمكنك البحث مرة واحدة كل دقيقة.";
	}

	@Override
	public String solucionParaJavaInstallar() {
		return "يحتوي كل من مشغّلي الألعاب على إصدارات صحيحة من جافا ولكن ليس جميعها؛ يمكنك تثبيت الإصدار الصحيح من جافا من مدير الحزم في نظامك أو باستخدام الأزرار.";
	}

	@Override
	public String error_animacion_no_encontrada() {
		return "<b style='color:#" + config.obtenerColorError() + "'>التعديل الذي يفتقر إلى الرسوم المتحركة: " + "</b>";
	}

	@Override
	public String nombre_de_error_animacion_minecraft() {
		return "NoSuchElementException (استثناء عدم وجود عنصر) الرسوم المتحركة مفقودة";
	}

	@Override
	public String no_se_encontraron_mods_para_eliminar() {
		return "لم يتم العثور على تعديلات لحذفها";
	}

	@Override
	public String opcionesGCInvalidas() {
		return "استبدال خيارات جمع القمامة المتعارضة بـ -XX:+UseG1GC";
	}

	@Override
	public String aumentarMemoriaHeap() {
		return "زيادة حجم ذاكرة الكومة باستخدام الخيار -Xmx.";
	}

	@Override
	public String aumentarMemoriaPermgen() {
		return "زيادة حجم ذاكرة permgen باستخدام الخيار -XX:MaxPermSize.";
	}

	@Override
	public String utilizarJVM64Bits() {
		return "استخدام ماchine الظاهرية جافا 64 بت لزيادة الذاكرة المتاحة.";
	}

	@Override
	public String optimizarCodigo() {
		return "تحسين الكود لتقليل استخدام الذاكرة وتحسين الأداء.";
	}

	@Override
	public String utilizarRecolectorBasuraEficiente() {
		return "استخدام جامع قمامة فعال لتقليل توقف التطبيق.";
	}

	@Override
	public String modulos() {
		return "وحدات";
	}

	@Override
	public String paquete() {
		return "حزمة";
	}

	@Override
	public String solucionRegistrosMalMapeados() {
		return "هناك بعض المعرفات الناقصة. الأسباب الشائعة هي تعديلات مفقودة أو بيانات عناصر مفقودة. المجلدات الشائعة للبيانات هي datafiedcontents/ و kubejs/ أو مجلدات أخرى خاصة بالتعديلات.";
	}

	@Override
	public String nombre_de_registros_mal_mapeados() {
		return "سجلات تم ربطها بشكل خاطئ";
	}

	public String mensajeCierreAuthMe() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>فشل تحميل الإضافة 'AuthMe' وأدت إلى إيقاف الخادم.</b> ";
	}

	public String nombreProblemaCierreAuthMe() {
		return "مشكلة إيقاف الخادم بسبب AuthMe";
	}

	public String solucionCierreAuthMe() {
		return "تغيرت القاعدة 'stopServer' إلى 'true'.";
	}

	public String solucionConfigurarPluginAuthMe() {
		return "قم بتكوين الإضافة AuthMe (plugins/AuthMe/config.yml)";
	}

	public String solucionInstalarVersionDiferenteAuthMe() {
		return "ثبت نسخة مختلفة من الإضافة 'AuthMe'";
	}

	public String solucionEliminarPluginAuthMe() {
		return "احذف الإضافة 'AuthMe'";
	}

	@Override
	public String mensajeProblemaCargaMultiverso(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>لم يمكن تحميل العالم '" + nombreMundo
				+ "' لأنه يحتوي على أخطاء وربما يكون مُهترئًا.</b> ";
	}

	@Override
	public String nombreProblemaCargaMultiverso() {
		return "مشكلة في تحميل عوالم Multiverse";
	}

	@Override
	public String solucionRepararMundo(String nombreMundo) {
		return "قم بإصلاح العالم '" + nombreMundo + "', على سبيل المثال باستخدام Minecraft Region Fixer أو MCEdit.";
	}

	@Override
	public String solucionEliminarCarpetaMundo(String nombreMundo) {
		return "احذف مجلد العالم '" + nombreMundo + "'.";
	}

	@Override
	public String mensajeConfiguracionPermissionsEx() {
		return "<b style='color:#" + config.obtenerColorError() + "'>إعدادات الإضافة 'PermissionsEx' غير صالحة.</b> ";
	}

	@Override
	public String nombreProblemaConfiguracionPermissionsEx() {
		return "مشكلة في إعدادات PermissionsEx";
	}

	@Override
	public String solucionConfigurarPermissionsEx() {
		return "قم بتكوين الإضافة PermissionsEx (plugins/PermissionsEx/permissions.yml)";
	}

	@Override
	public String solucionEliminarPluginPermissionsEx() {
		return "احذف الإضافة 'PermissionsEx'";
	}

	@Override
	public String mensajeNombrePluginAmbiguo(String nombrePlugin, String primerPath, String segundoPath) {
		return "<b style='color:#" + config.obtenerColorError() + "'>هناك عدة ملفات إضافات تحمل نفس الاسم '"
				+ nombrePlugin + "': '" + primerPath + "' و'" + segundoPath + "'.</b> ";
	}

	@Override
	public String nombreProblemaNombrePluginAmbiguo() {
		return "مشكلة اسم إضافة مُبهم";
	}

	@Override
	public String solucionEliminarPlugin(String nombrePlugin) {
		return "احذف الإضافة '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeCargaChunk() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>حدث استثناء أثناء تحميل الـ chunks من العالم. إذا كان متاحًا لمنصتك، فقد يتمكن FeatureRecycler من حل المشكلة. https://www.curseforge.com/minecraft/mc-mods/feature-recycler</b>";
	}

	@Override
	public String nombreProblemaCargaChunk() {
		return "خطأ عند تحميل الكتل";
	}

	@Override
	public String solucionEliminarChunk() {
		return "قم بإزالة الكتلة المشكلة من العالم، على سبيل المثال باستخدام MCEdit أو عن طريق حذف ملف المنطقة.";
	}

	@Override
	public String mensajeExcepcionComandoPlugin(String nombrePlugin, String comando) {
		return "<b style='color:#" + config.obtenerColorError() + "'>لا يمكن للإضافة '" + nombrePlugin
				+ "' تنفيذ الأمر '/" + comando + "'.</b> ";
	}

	@Override
	public String nombreProblemaExcepcionComandoPlugin() {
		return "استثناء أثناء تنفيذ أمر الإضافة";
	}

	@Override
	public String solucionInstalarVersionDiferentePlugin(String nombrePlugin) {
		return "ثبت نسخة مختلفة من الإضافة '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeDependenciaPluginUnica(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>تتطلب الإضافة '" + nombrePlugin
				+ "' الاعتماد على الإضافة '" + dependencia + "'.</b> ";
	}

	@Override
	public String mensajeDependenciaPluginMultiples(String nombrePlugin, List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0)
				deps.append(", ");
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError() + "'>تتطلب الإضافة '" + nombrePlugin
				+ "' الاعتماد على الإضافات التالية: " + deps.toString() + ".</b> ";
	}

	@Override
	public String nombreProblemaDependenciaPlugin() {
		return "الاعتماد على إضافة مفقودة";
	}

	@Override
	public String solucionInstalarPlugin(String nombrePlugin) {
		return "ثبت الإضافة '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeVersionAPIIncompatible(String nombrePlugin, String versionAPI) {
		return "<b style='color:#" + config.obtenerColorError() + "'>الإضافة '" + nombrePlugin
				+ "' تحتاج إلى إصدار واجهة برمجية '" + versionAPI + "' غير متوافق مع الخادم الحالي.</b> ";
	}

	@Override
	public String nombreProblemaVersionAPIIncompatible() {
		return "إصدار واجهة برمجية غير متوافق";
	}

	@Override
	public String solucionInstalarVersionServidor(String version) {
		return "ثبت الإصدار '" + version + "' من برنامج خادمك.";
	}

	@Override
	public String mensajeMundoDuplicado(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المعالم '" + nombreMundo
				+ "' هو نسخة مكررة من عالم آخر ولا يمكن تحميله.</b> ";
	}

	@Override
	public String nombreProblemaMundoDuplicado() {
		return "عالم مكرر";
	}

	@Override
	public String solucionEliminarUID(String nombreMundo) {
		return "احذف ملف 'uid.dat' من العالم '" + nombreMundo + "'";
	}

	@Override
	public String solucionEliminarMundo(String nombreMundo) {
		return "احذف مجلد العالم '" + nombreMundo + "'";
	}

	/**
	 * يُرجع رسالة الخطأ للكيانات أو كيانات الكتل المُشكِلة، مع تفصيل خطوات
	 * الاسترداد حسب المنصة.
	 */
	@Override
	public String mensajeTickingEntidadBloque(String nombre, String tipo, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		String color = config.obtenerColorError();

		// الرسالة الرئيسية: النص الوصفي فقط يحمل لون الخطأ
		String mensajeBase = "<span style='color:#" + color + "'>الكيان أو كيان الكتلة '</span>" + nombre
				+ "<span style='color:#" + color + "'>' من النوع '</span>" + tipo + "<span style='color:#" + color
				+ "'>' في الموقع </span>" + coords + "<span style='color:#" + color
				+ "'> يُسبب أخطاء ticking.</span><br><br>";

		// تعليمات الإصلاح
		String instrucciones = "<span style='color:#" + color + "'>" + "تعليمات الاسترداد:<br>"
				+ "1. **MCForge**: انتقل إلى '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: انتقل إلى 'config/neoforge-server.toml'.<br>"
				+ "   *(ملاحظة: في الألعاب المحلية/Singleplayer، توجد العوالم في مجلد 'saves')*.<br>"
				+ "3. غيّر **removeErroringBlockEntities** و **removeErroringEntities** إلى **true**.<br><br>"
				+ "خيارات أخرى:<br>" + "- **MCEdit**: استخدمه لحذف الكيان يدويًا عند الإحداثيات المُشار إليها.<br>"
				+ "- **Neruina (Mod)**: قد يمنع التعطّل، لكنه لا يعمل دائمًا وقد يُصعّب عملية التصحيح عند تثبيته."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreProblemaTickingEntidadBloque() {
		return "كيان كتلي مشكل";
	}

	@Override
	public String solucionEliminarEntidadBloque(String nombre, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		return "قم بإزالة الكيان '" + nombre + "' الموجود في الموقع " + coords
				+ " باستخدام MCEdit أو عن طريق تحرير العالم مباشرة.";
	}

	@Override
	public String mensajeModDuplicadoFabric(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>يحتوي المود '" + nombreMod
				+ "' على عدة إصدارات مثبتة.</b> ";
	}

	@Override
	public String nombreProblemaModDuplicadoFabric() {
		return "مود مكرر في Fabric";
	}

	@Override
	public String solucionEliminarModDuplicado(String rutaMod) {
		return "احذف ملف المود المكرر: " + rutaMod;
	}

	@Override
	public String mensajeModIncompatible(String primerMod, String segundoMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المودان '" + primerMod + "' و'" + segundoMod
				+ "' غير متوافقين مع بعضهما البعض.</b> ";
	}

	@Override
	public String nombreProblemaModIncompatibleFabric() {
		return "مود غير متوافق في Fabric";
	}

	@Override
	public String solucionEliminarMod(String nombreMod) {
		return "احذف المود '" + nombreMod + "'";
	}

	@Override
	public String mensajeModFatal(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>يحتوي المود '" + nombreMod
				+ "' على خطأ حرج ولا يمكن تنفيذه.</b> ";
	}

	@Override
	public String nombreProblemaModFatal() {
		return "مود يحتوي على خطأ جسيم";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>المودات التالية مطلوبة ولكن لم يتم تثبيتها: "
				+ deps.toString() + ".</b>";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod, String dependencia, String version) {
		if (version == null || version.isEmpty()) {
			return "<b style='color:#" + config.obtenerColorError() + "'>يحتاج المود '" + nombreMod + "' إلى المود '"
					+ dependencia + "' كاعتمادية.</b>";
		} else {
			return "<b style='color:#" + config.obtenerColorError() + "'>يحتاج المود '" + nombreMod + "' إلى المود '"
					+ dependencia + "' بالإصدار " + version + ".</b>";
		}
	}

	@Override
	public String nombreProblemaDependenciaMod() {
		return "الاعتماد على مود غير مثبت";
	}

	@Override
	public String solucionInstalarMod(String nombreMod) {
		return "ثبت المود '" + nombreMod + "'";
	}

	@Override
	public String solucionInstalarModConVersion(String nombreMod, String version) {
		return "ثبت المود '" + nombreMod + "' مع الإصدار " + version;
	}

	@Override
	public String mensajePluginTickingRegionalSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>الإضافة '" + nombrePlugin
				+ "' غير متوافقة مع التحديث الإقليمي في Folia.</b> ";
	}

	@Override
	public String mensajePluginTickingRegionalPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("الإضافات التالية غير متوافقة مع التحديث الإقليمي في Folia: ");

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
		return "إضافة غير متوافقة مع التحديث الإقليمي";
	}

	@Override
	public String solucionInstalarSoftwareSinTickingRegional(String software) {
		return "ثبت إصدارًا بدون تحديث إقليمي، مثل " + software;
	}

	@Override
	public String mensajeModFaltanteEnDatapackSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المود '" + nombreMod + "' مفقود من الحزمة.</b>";
	}

	@Override
	public String mensajeModFaltanteEnDatapackPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("المودات التالية مفقودة من الحزمة: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" و");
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
		return "مود مفقود من الحزمة";
	}

	@Override
	public String mensajeModExcepcionSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المود '" + nombreMod + "' تسبب في خطأ.</b>";
	}

	@Override
	public String mensajeModExcepcionPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("المودات التالية تسببت في أخطاء: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" و");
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
		return "مود Forge مع استثناء";
	}

	@Override
	public String solucionInstalarVersionDiferenteMod(String nombreMod) {
		return "ثبت نسخة مختلفة من المود '" + nombreMod + "'";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftSingular(String nombreMod, String versionMC) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المود '" + nombreMod
				+ "' غير متوافق مع إصدار ماينكرافت " + versionMC + ".</b>";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftPlural(List<String> mods, List<String> versionesMC) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("المودات التالية غير متوافقة مع إصدارات ماينكرافت: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				sb.append(", ");
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (ماينكرافت ").append(versionesMC.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaModIncompatibleConMinecraft() {
		return "مود غير متوافق مع ماينكرافت";
	}

	@Override
	public String solucionInstalarVersionForge(String versionMC) {
		return "ثبت إصدارًا متوافقًا من Forge مع ماينكرافت " + versionMC;
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>المود '" + nombreMod
				+ "' مفقود وهو مطلوب لتحميل العالم أو الإضافة.</b>";
	}

	@Override
	public String nombreProblemaDependenciaModFaltante() {
		return "مود مفقود";
	}

	@Override
	public String mensajeWorldModFaltanteSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>تم حفظ العالم مع المود '" + nombreMod
				+ "' الذي يبدو أنه مفقود.</b>";
	}

	@Override
	public String mensajeWorldModFaltantePlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("تم حفظ العالم مع المودات التالية التي تبدو مفقودة: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" و");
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
		return "مود مفقود في العالم";
	}

	@Override
	public String mensajeVersionModMundoSingular(String nombreMod, String versionEsperada, String versionActual) {
		return "<b style='color:#" + config.obtenerColorError() + "'>تم حفظ العالم باستخدام المود '" + nombreMod
				+ "' بالإصدار " + versionEsperada + "، وهو الآن يعمل بالإصدار " + versionActual + ".</b>";
	}

	@Override
	public String mensajeVersionModMundoPlural(List<String> mods, List<String> versionesEsperadas,
			List<String> versionesActuales) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("المودات التالية لديها تناقض في الإصدار في العالم المحفوظ: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" و");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (محفوظ: ").append(versionesEsperadas.get(i)).append(", حاليًا: ")
					.append(versionesActuales.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaVersionModMundo() {
		return "مود غير متوافق مع إصدار العالم";
	}

	@Override
	public String mensajeVersionDowngrade() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لقد حاولت تحميل عالم تم إنشاؤه بإصدار أحدث من ماينكرافت.</b>";
	}

	@Override
	public String nombreProblemaVersionDowngrade() {
		return "محاولة تحميل عالم من إصدار أحدث";
	}

	@Override
	public String solucionVersionDowngrade() {
		return "ثبت إصدارًا أحدث من ماينكرافت.";
	}

	@Override
	public String solucionGenerarNuevoMundo() {
		return "أنشئ عالمًا جديدًا.";
	}

	@Override
	public String mensajeDependenciaPluginFaltanteSingular(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>الإضافة '" + nombrePlugin
				+ "' تحتاج إلى الإضافة التالية كاعتماد: '" + dependencia + "'.</b>";
	}

	@Override
	public String mensajeDependenciaPluginFaltantePlural(List<String> plugins, List<String> dependencias) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("الإضافات التالية تحتاج إلى اعتمادات غير مثبتة: ");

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
		return "إضافة تحتوي على اعتماد مفقود";
	}

	@Override
	public String mensajePluginIncompatibleSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>الإضافة '" + nombrePlugin
				+ "' غير متوافقة مع إصدار الخادم الحالي.</b>";
	}

	@Override
	public String mensajePluginIncompatiblePlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("الإضافات التالية غير متوافقة مع إصدار الخادم الحالي: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" و");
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
		return "الإضافة غير متوافقة مع PocketMine-MP";
	}

	@Override
	public String mensajePluginEjecucionSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>الإضافة '" + nombrePlugin
				+ "' تسببت في خطأ أثناء التشغيل.</b>";
	}

	@Override
	public String mensajePluginEjecucionPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("الإضافات التالية تسببت في أخطاء أثناء التشغيل: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" و");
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
		return "إضافة تحتوي على خطأ في التنفيذ";
	}

	@Override
	public String nombreLegacyRandomSourceMultiHilos() {
		return "LegacyRandomSource متعدد الخيوط";
	}

	@Override
	public String mensajeLegacyRandomSourceMultiHilos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك مشكلة مع عدة خيوط تصل إلى فئة LegacyRandomSource. يمكنك الحصول على المزيد من المعلومات باستخدام تعديل 'Unsafe World Random Access Detector' أو التعديل 'C2ME'.</b>";
	}

	@Override
	public String desdeUltimoExito() {
		return "منذ آخر نجاح";
	}

	@Override
	public String noHayCambios() {
		return "لا تغييرات";
	}

	@Override
	public String desdeUltimoIntento() {
		return "منذ آخر محاولة";
	}

	@Override
	public String fallo() {
		return "فشل";
	}

	@Override
	public String diferentesDeLasMods() {
		return "مختلف عن المودات";
	}

	@Override
	public String historialDeMods() {
		return "سجل المودات";
	}

	@Override
	public String archivo0() {
		return "ملف0";
	}

	@Override
	public String archivo1() {
		return "ملف1";
	}

	@Override
	public String comparar() {
		return "مقارنة";
	}

	@Override
	public String seleccionarDosArchivos() {
		return "حدد ملفين";
	}

	@Override
	public String archivoExito() {
		return "ملف النجاح";
	}

	@Override
	public String archivoFalla() {
		return "ملف الفشل";
	}

	@Override
	public String errorComparandoArchivos() {
		return "خطأ في مقارنة الملفات";
	}

	@Override
	public String comparando() {
		return "يتم المقارنة";
	}

	@Override
	public String con() {
		return "مع";
	}

	@Override
	public String descripcionPanelHistoriaMods() {
		return "<html><body style='font-family: sans-serif; font-size: 12px;' dir='rtl'>"
				+ "<p><b>لوحة مقارنة سجل المودات</b></p>"
				+ "<p>تتيح لك هذه اللوحة مقارنة قائمتين من المودات من جلسات مختلفة. اختر ملفًا من العمود الأيسر وآخر من الأيمن لرؤية التغييرات بين الإصدارين.</p>"

				+ "<h3>كيفية الاستخدام:</h3>" + "<ol>"
				+ "<li><b>اختيار الملفات:</b> انقر على أزرار الاختيار بجانب أسماء الملفات. "
				+ "الملفات التي تنتهي بـ <span style='color: #4CAF50; font-weight: bold;'>.suceso</span> تشير إلى جلسات ناجحة، "
				+ "بينما تشير ملفات الـ <span style='color: #F44336; font-weight: bold;'>.falla</span> إلى فشل أو خطأ.</li>"

				+ "<li><b>المقارنة التلقائية:</b> عند الضغط على زر 'Compare'، سيقوم النظام بتحليل القوائم واكتشاف المودات المضافة (+) أو المحذوفة (-).</li>"

				+ "<li><b>عرض النتائج:</b> يتم عرض النتائج بصيغة HTML مع ترميز بالألوان: " + "<ul>"
				+ "<li><span style='color: green;'>+ مود مضاف</span></li>"
				+ "<li><span style='color: red;'>- مود محذوف</span></li>" + "</ul></li>" + "</ol>"

				+ "<h3>المميزات الرئيسية:</h3>" + "<ul>" + "<li>يدعم أي مزيج من الملفات (ناجحة/فاشلة).</li>"
				+ "<li>يُظهر الفروقات في كلا الاتجاهين للحصول على تعقب دقيق.</li>"
				+ "<li>يحتوي على إمكانية التمرير لقائمة طويلة من المودات.</li>"
				+ "<li>متكامل مع صور شارحة لتحسين الفهم البصري.</li>" + "</ul>"

				+ "<p>تم تطويره بـ 3> لمساعدتك على تتبع التعديلات في إعداداتك.</p>" + "</body></html>";
	}

	@Override
	public String tieneErrorIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "من المحتمل أنك تواجه مشكلة متعلقة بـ IPv6. "
				+ "توجد حلان: "
				+ "1) أضف المعامل <code>-Djava.net.preferIPv4Stack=true</code> إلى برنامج التشغيل الخاص بك، أو "
				+ "2) استخدم زر 'QuickFix' في " + Statics.nombre_cd.obtener()
				+ " لتثبيت إصلاح يفعّل هذا الإعداد تلقائيًا." + "</b>";
	}

	@Override
	public String parcheIPv4() {
		return "تصحيح IPv4/6";
	}

	@Override
	public String carpetaHMCL() {
		return "مجلد HMCL (لـ HelloMineCraftLauncher فقط)";
	}

	@Override
	public String descripcionCurseforge() {
		return "ملاحظة: لا يتم إنشاء سجل إذا كانت خاصية 'تخطي اللانشر' مفعلة في الإعدادات > ماينكرافت";
	}

	@Override
	public String descripcionPrism() {
		return "Prism/MultiMC/PolyMC/PollyMC/UltimMC/أو نسخ مشتقة منها: انقر بزر الماوس الأيمن على النسخة واختر \"تحرير النسخة\". في النافذة التي تفتح، ابحث عن قسم \"سجلات ماينكرافت\" أو ما شابه.<br>"
				+ "تحتوي هذه السجلات على الإخراج القياسي (STDOUT)، وهو ضروري لتشخيص الأخطاء.";
	}

	@Override
	public String descripcionHMCL() {
		return "HMCL (HelloMinecraftLauncher): يجب أن تختار المجلد الذي تم تثبيت HMCL فيه واختر المجلد \".hmcl\". تحتفظ HMCL بالسجلات هنا وتحتوي على معلومات مهمة عن الأخطاء.<br>";
	}

	@Override
	public String descripcionFenix() {
		return "LauncherFenix: يحتوي اللانشر على علامة تبويب للتطوير تعرض سجلات مفصلة. يمكنك العثور على هذه العلامة في قائمة إعدادات اللانشر.";
	}

	@Override
	public String descripcionATLauncher() {
		return "ATLauncher: يوجد نافذة منبثقة تحتوي على السجلات. بها أزرار لنسخ وتحميل السجلات. يتم إنشاء السجلات تلقائيًا عند بدء اللعبة وتتضمن معلومات حيوية للتشخيص.";
	}

	@Override
	public String descripcionGDLauncher() {
		return "GDLauncher: انقر بزر الماوس الأيمن على النسخة واختر \"إعدادات\". ثم انتقل إلى قسم السجلات لعرض المعلومات المهمة من الإخراج القياسي (STDOUT).";
	}

	@Override
	public String descripcionLinksMarkdown() {
		return "روابط Markdown: الصق أي روابط تحتوي على سجلات بصيغة Markdown هنا. سيحاول النظام استخراج الروابط الخاصة بالسجلات (latest.log, launcher_log.txt, debug.log، إلخ) وتحليلها.";
	}

	@Override
	public String noRegistroLauncherTitulo() {
		return "لم يتم العثور على سجل اللانشر";
	}

	@Override
	public String imagenNoEncontrada() {
		return "الصورة غير موجودة";
	}

	@Override
	public String faltar_de_clases_create() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف فئات مفقودة من Create. لقد تغير Create كثيرًا — تم إزالة العديد من الفئات. خاصةً منذ Create 6 (فبراير 2025)، الإضافات الخاصة بالإصدارات القديمة من Create لم تعد تعمل. لا يمكن لـ QuickFix حل هذه المشكلة. يجب تحديث إضافات Create، أو إزالة القديمة منها، أو استخدام الإصدار الصحيح من Create للإضافات التي ترغب في استخدامها.</b>";
	}

	@Override
	public String faltar_de_clases_epicfight() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف فئات مفقودة من EpicFight. لقد تغير EpicFight كثيرًا — تم إزالة العديد من الفئات. لا يمكن لـ QuickFix حل هذه المشكلة. يجب تحديث إضافات EpicFight، أو إزالة القديمة منها، أو استخدام الإصدار الصحيح من EpicFight للإضافات التي ترغب في استخدامها.</b>";
	}

	@Override
	public String openJ9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>أنت تستخدم OpenJ9، وهو غير مدعوم من قبل هذا التطبيق. العديد من التطبيقات، بما في ذلك هذا، لا تدعم OpenJ9 بسبب اختلافات في تنفيذ JVM. لا يمكن لـ QuickFix حل هذه المشكلة تلقائيًا. يجب عليك تثبيت JDK متوافق مثل Oracle JDK أو OpenJDK Hotspot أو بدائل موصى بها أخرى.</b>";
	}

	@Override
	public String necesitasJDK11() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تتطلب هذه النسخة من التطبيق Java 11 (JDK 11) للعمل بشكل صحيح. أنت تستخدم إصدارًا قديمًا وغير متوافق من Java. لا يمكن لـ QuickFix تحديث Java تلقائيًا. يجب تنزيل وتثبيت JDK 11 أو إصدار متوافق أحدث من الروابط المقدمة في الحل.</b>";
	}

	@Override
	public String memoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لقد خصصت ذاكرة زائدة، مما يؤدي إلى نقص الموارد في النظام. يحدث هذا غالبًا عند تحديد كمية ذاكرة أكبر من المتوفرة، أو عند استخدام JVM من نوع 32 بت لا يمكنه التعامل مع كميات كبيرة من الذاكرة.</b>";
	}

	@Override
	public String recomendacionMemoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>لحل هذه المشكلة، قم بتقليل كمية الذاكرة المخصصة للتطبيق. الحد الأقصى الموصى به يعتمد على نظامك، لكنه عادةً لا يجب أن يتجاوز 70-80٪ من إجمالي ذاكرة RAM. إذا كنت تستخدم JVM 32 بت، فإن الحد الأقصى هو حوالي 2-3 جيجابايت بغض النظر عن كمية الذاكرة الفعلية.</b>";
	}

	@Override
	public String disminuirMemoriaHeap() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>لتقليل ذاكرة heap المخصصة للتطبيق، افتح إعدادات اللانشر وابحث عن خيار الذاكرة. قلل القيمة القصوى (Xmx) إلى كمية مناسبة. على سبيل المثال، إذا كانت لديك 8 جيجابايت من RAM، خصص 3-4 جيجابايت للتطبيق. إذا كانت لديك 16 جيجابايت، يمكنك تخصيص 6-8 جيجابايت. تأكد من ترك ذاكرة كافية للنظام والبرامج الأخرى.</b>";
	}

	@Override
	public String forgeArchivosFaltantes(String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>مفقودة ملفات أساسية من Forge. الملف '" + archivo
				+ "' غير موجود في تثبيتك. يحدث هذا عادةً عند توقف تثبيت Forge أو حذف ملفات مهمة. لا يمكن لـ QuickFix استعادة هذه الملفات تلقائيًا. يجب عليك إعادة تثبيت Forge بشكل صحيح باستخدام المثبت الرسمي.</b>";
	}

	@Override
	public String forgeVersionNoEncontrada(String version, String archivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لا يمكن لـ Forge العثور على إصدار ماينكرافت المطلوب. الإصدار " + version
				+ " مطلوب لكنه غير موجود في الملف '" + archivo
				+ "'. يحدث هذا عند عدم التوافق بين إصدار ماينكرافت وإصدار Forge. تأكد من تحميل الإصدار الصحيح من Forge المطابق لإصدار ماينكرافت لديك.</b>";
	}

	@Override
	public String forgeTargetFmlclientNoEncontrado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تعذر العثور على الهدف 'fmlclient' اللازم لتشغيل Forge. هذا يشير إلى تثبيت غير مكتمل أو تالف. ربما لم تُثبت ملفات Forge الأساسية بشكل صحيح. يجب عليك إعادة تثبيت Forge باستخدام المثبت الرسمي.</b>";
	}

	@Override
	public String forgeClaseMinecraftFaltante() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تعذر العثور على الفئة الرئيسية لماينكرافت في محمل الفئات. هذا يشير عادةً إلى تثبيت Forge غير مكتمل أو تعارض مع مودات أخرى. قد تكون ملفات ماينكرافت تالفة بسبب تثبيت Forge. يجب إعادة تثبيت Forge بشكل صحيح.</b>";
	}

	@Override
	public String forgeInstallacionNoCompleta() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تثبيت Forge غير مكتمل. قد يكون بسبب تثبيت متوقف، أو ملفات محذوفة، أو عدم توافق مع إصدار ماينكرافت لديك. يحتاج Forge إلى ملفات محددة للعمل، وبعضها مفقود من التثبيت الحالي.</b>";
	}

	@Override
	public String nombre_de_forge_instalacion_no_completa() {
		return "تثبيت Forge غير مكتمل";
	}

	@Override
	public String solucion_para_forge_instalacion_no_completa() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>لحل هذه المشكلة، أعد تثبيت Forge بشكل صحيح. تأكد من تنزيل الإصدار المناسب لإصدار ماينكرافت الخاص بك، واتبع عملية التثبيت بالكامل دون مقاطعة.</b>";
	}

	@Override
	public String descargar_forge_oficial() {
		return "تنزيل Forge رسميًا";
	}

	@Override
	public String reinstalar_forge_correctamente() {
		return "كيفية إعادة تثبيت Forge بشكل صحيح";
	}

	@Override
	public String instrucciones_reinstalar_forge() {
		return "<html><body style='width: 500px;'>" + "<h3 style='color:#" + config.obtenerColorTitulo()
				+ "'>تعليمات لإعادة تثبيت Forge:</h3>" + "<ol>"
				+ "<li>قم بتنزيل مثبت Forge الصحيح من الموقع الرسمي (الإصدار الموصى به لإصدار ماينكرافت الخاص بك)</li>"
				+ "<li>أغلق بالكامل برنامج تشغيل ماينكرافت</li>" + "<li>شغّل مثبت Forge كمسؤول</li>"
				+ "<li>اختر خيار 'Installer' (وليس 'Installer (run client)')</li>"
				+ "<li>اختر مجلد ملف تعريف ماينكرافت في البرنامج</li>" + "<li>اضغط 'موافق' وانتظر اكتمال التثبيت</li>"
				+ "<li>أعد تشغيل البرنامج وتأكد من ظهور Forge في قائمة الملفات الشخصية</li>" + "</ol>"
				+ "<p><b>ملاحظة مهمة:</b> إذا كنت تستخدم برنامج تشغيل مخصصًا، تأكد من اختيار المجلد الصحيح للملف الشخصي.</p>"
				+ "</body></html>";
	}

	@Override
	public String titulo_instrucciones_reinstaler_mcforge() {
		return "تعليمات لإعادة تثبيت Forge";
	}

	@Override
	public String error_enlace_insatisfecho(String nombreBiblioteca) {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ في الربط: فشل في تحميل المكتبة "
				+ nombreBiblioteca + ". الحلول الممكنة:<br/><br/>"
				+ "أ) أضف الدليل الذي يحتوي على المكتبة المشتركة إلى -Djava.library.path أو -Dorg.lwjgl.librarypath.<br/>"
				+ "ب) أضف ملف JAR الذي يحتوي على المكتبة المشتركة إلى classpath.<br/><br/>"
				+ "يحدث هذا الخطأ عندما لا يستطيع ماينكرافت العثور على الملفات الأساسية للتشغيل. "
				+ "وهو ناتج عادةً عن تثبيت ماينكرافت غير مكتمل أو مشاكل في أذونات النظام.</b>";
	}

	@Override
	public String nombre_de_error_enlace_insatisfecho() {
		return "خطأ في الربط";
	}

	@Override
	public String solucion_para_error_enlace_insatisfecho() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>فشل في تحميل مكتبة. الحلول الممكنة:<br/><br/>"
				+ "أ) أضف الدليل الذي يحتوي على المكتبة المشتركة إلى -Djava.library.path أو -Dorg.lwjgl.librarypath.<br/>"
				+ "ب) أضف ملف JAR الذي يحتوي على المكتبة المشتركة إلى classpath.<br/><br/>"
				+ "هذه الحلول التقنية مخصصة للمستخدمين المتقدمين. معظم المستخدمين يجب أن يحاولوا "
				+ "إعادة تثبيت ماينكرافت قبل تعديل هذه المعلمات.</b>";
	}

	@Override
	public String problema_mesa_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم اكتشاف محرك التصيير البرمجي Mesa/llvmpipe</b><br/><br/>"
				+ "ماينكرافت يستخدم محرك التصيير البرمجي Mesa/llvmpipe بدلاً من التسريع المادي. "
				+ "هذا يسبب أخطاء LWJGL وهو شائع على Solaris/Illumos و SPARC والأنظمة بدون GPU متوافق.<br/><br/>"
				+ "<i>محرك التصيير البرمجي بطيء جداً ولا يدعم جميع ميزات OpenGL "
				+ "التي يحتاجها ماينكرافت. إذا كان لديك GPU متوافق، تأكد من تثبيت برامج التشغيل "
				+ "بشكل صحيح.</i>";
	}

	@Override
	public String nombre_problema_mesa() {
		return "محرك التصيير البرمجي Mesa/llvmpipe";
	}

	@Override
	public String solucion_para_problema_mesa_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>تم اكتشاف محرك التصيير البرمجي. الحلول الممكنة:<br/><br/>"
				+ "أ) قم بتثبيت برامج تشغيل GPU متوافقة مع OpenGL 3.2+.<br/>"
				+ "ب) إذا لم يكن لديك GPU متوافق، فكر في استخدام نظام بتسريع مادي.<br/>"
				+ "ج) على Solaris/Illumos، تحقق من أن Mesa و llvmpipe محدثان.<br/><br/>"
				+ "محرك التصيير البرمجي غير مناسب لماينكرافت.</b>";
	}

	@Override
	public String biblioteca_nativa_faltante(String metodoNativo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>مكتبة أصلية مفقودة: الطريقة الأصلية " + metodoNativo
				+ " لا يمكن ربطها. يحدث هذا عندما لا يحتوي LWJGL على مكتبات أصلية لمنصتك. "
				+ "شائع على Solaris/Illumos و SPARC والمنصات غير المدعومة من LWJGL.</b>";
	}

	@Override
	public String nombre_biblioteca_nativa_faltante() {
		return "مكتبة أصلية مفقودة";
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
		return "تعطل برنامج تشغيل تنقيط برنامج DRI";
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
		return "تكوين مخزن إطار OpenGL غير صالح";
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
		return "ملحق فولكان غير متوفر";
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
		return "لا توجد واجهة خلفية مدعومة للرسومات";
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
		return "المنصة غير مدعومة من قبل LWJGL";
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
		return "تعذر تحميل لودر فولكان";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>تضارب في المعرفات (IDs): المعرف <strong>" + id
				+ "</strong> مستخدم بالفعل بواسطة <strong>" + modOrigen + "</strong> عند محاولة إضافة <strong>"
				+ modDestino + "</strong>. يحدث هذا عندما يحاول مودان استخدام نفس المعرف لعناصر مختلفة.</b>";
	}

	@Override
	public String conflicto_id_maximo() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تم تجاوز الحد الأقصى المسموح به للمعرفات. يحدث هذا عندما يحاول المودات تسجيل كتل أو عناصر باستخدام معرفات خارج النطاق المدعوم من إصدار ماينكرافت الخاص بك.</b>";
	}

	@Override
	public String nombre_de_conflicto_ids() {
		return "تضارب في المعرفات";
	}

	@Override
	public String solucion_maximo_rango() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>لحل هذه المشكلة في ماينكرافت 1.12.2، قم بتثبيت <a href='https://www.curseforge.com/minecraft/mc-mods/justenoughids'>JustEnoughIDs</a>. أما في 1.7.10، استخدم <a href='https://www.curseforge.com/minecraft/mc-mods/endless-ids'>EndlessIDs</a>.</b>";
	}

	@Override
	public String solucion_colision_id() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>استخدم أدوات مثل <a href='https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/1291014-idfix-and-idfix-minus-mods-for-resolving-id'>IdFix Minus</a> أو <a href='https://github.com/SS111/Minecraft-ID-Resolver'>Minecraft-ID-Resolver</a> لحل تضارب المعرفات.</b>";
	}

	@Override
	public String instalar_justenoughids() {
		return "تثبيت JustEnoughIDs";
	}

	@Override
	public String instalar_endlessids() {
		return "تثبيت EndlessIDs";
	}

	@Override
	public String usar_idfix_minus() {
		return "استخدام IdFix Minus أو IdFix";
	}

	@Override
	public String usar_minecraft_id_resolver() {
		return "استخدام Minecraft-ID-Resolver";
	}

	@Override
	public String ver_documentacion_jp() {
		return "عرض الوثائق اليابانية";
	}

	@Override
	public String escanearDeMCreator() {
		return "مسح MCreator";
	}

	@Override
	public String tituloArbolDeMods() {
		return "شجرة الوحدات والطبقات";
	}

	@Override
	public String tipoBusqueda() {
		return "النوع";
	}

	@Override
	public String filtroTodos() {
		return "الكل";
	}

	@Override
	public String filtroPaquetes() {
		return "الحزم";
	}

	@Override
	public String filtroClases() {
		return "الطبقات";
	}

	@Override
	public String filtroMetodos() {
		return "الطرق";
	}

	@Override
	public String filtroCampos() {
		return "الحقول";
	}

	@Override
	public String filtroReferenciasCampo() {
		return "مراجع الحقول";
	}

	@Override
	public String filtroReferenciasMetodo() {
		return "مراجع الطرق";
	}

	@Override
	public String filtroReferenciasClase() {
		return "مراجع الطبقات";
	}

	@Override
	public String tipBuscar() {
		return "اكتب هنا للبحث في شجرة المودات";
	}

	@Override
	public String botonBuscar() {
		return "بحث";
	}

	@Override
	public String botonResetearArbol() {
		return "إعادة تعيين الشجرة";
	}

	@Override
	public String modsCargados() {
		return "المودات المحملة";
	}

	@Override
	public String clases() {
		return "الطبقات";
	}

	@Override
	public String metodos() {
		return "الطرق";
	}

	@Override
	public String campos() {
		return "الحقول";
	}

	@Override
	public String referencias() {
		return "المراجع";
	}

	@Override
	public String resultadosBusqueda() {
		return "نتائج البحث";
	}

	@Override
	public String buscarReferencias() {
		return "ابحث عن المراجع";
	}

	@Override
	public String referenciasMod() {
		return "مراجع المود";
	}

	@Override
	public String referenciasClase() {
		return "مراجع الطبقة";
	}

	@Override
	public String referenciasMetodo() {
		return "مراجع الطريقة";
	}

	@Override
	public String referenciasCampo() {
		return "مراجع الحقل";
	}

	@Override
	public String noSeEncontraronReferencias() {
		return "لم يتم العثور على مراجع";
	}

	@Override
	public String detalleMod() {
		return "تفاصيل المود:";
	}

	@Override
	public String ubicacion() {
		return "الموقع";
	}

	@Override
	public String nombres() {
		return "الأسماء";
	}

	@Override
	public String modulo() {
		return "الوحدة";
	}

	@Override
	public String detalleClase() {
		return "تفاصيل الطبقة:";
	}

	@Override
	public String detalleMetodo() {
		return "تفاصيل الطريقة:";
	}

	@Override
	public String detalleCampo() {
		return "تفاصيل الحقل:";
	}

	@Override
	public String clase() {
		return "الطبقة";
	}

	@Override
	public String tipo() {
		return "النوع";
	}

	@Override
	public String referenciasAMetodos() {
		return "مراجع إلى الطرق:";
	}

	@Override
	public String referenciasACampos() {
		return "مراجع إلى الحقول:";
	}

	@Override
	public String arbolDeMods() {
		return "شجرة المودات";
	}

	@Override
	public String metodo() {
		return "الطريقة";
	}

	@Override
	public String campo() {
		return "الحقل";
	}

	@Override
	public String descompilar() {
		return "فك التجميع";
	}

	@Override
	public String exportar() {
		return "تصدير";
	}

	@Override
	public String importar() {
		return "استيراد";
	}

	@Override
	public String errorImportar() {
		return "خطأ في الاستيراد";
	}

	@Override
	public String estructuraImportada() {
		return "الهيكلة المستوردة";
	}

	@Override
	public String estructuraExportada() {
		return "الهيكلة المصدرة";
	}

	@Override
	public String errorExportar() {
		return "خطأ في التصدير";
	}

	@Override
	public String exportando() {
		return "جاري التصدير";
	}

	@Override
	public String exportacionTardara() {
		return "قد يستغرق التصدير وقتًا";
	}

	@Override
	public String porFavorEspere() {
		return "الرجاء الانتظار";
	}

	@Override
	public String noTienesVLCBin() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>ليس لديك ملفات VLC الثنائية. WaterMedia يحتاج إلى ملفات VLC الثنائية. يجب تثبيتها يدويًا من https://www.videolan.org/vlc/.  </b>";
	}

	@Override
	public String descargar_vlc() {
		return "تنزيل VLC";
	}

	@Override
	public String errorCaracteresInvalidosEnNombre(String nombreModulo, String parteInvalida) {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج: اسم الوحدة '" + nombreModulo
				+ "' يحتوي على أحرف غير صالحة. الجزء '" + parteInvalida
				+ "' ليس معرفًا صالحًا في جافا. يحدث هذا عندما يستخدم مود كلمات محجوزة في جافا (مثل 'true', 'class') أو أحرف غير مسموح بها في الاسم.</b>";
	}

	@Override
	public String nombre_de_error_caracteres_invalidos() {
		return "أحرف غير صالحة في اسم المود";
	}

	@Override
	public String paso1_caracteres_invalidos(String nombreModulo, String parteInvalida) {
		return "اسم المود '" + nombreModulo + "' غير صالح لأنه يحتوي على '" + parteInvalida
				+ "', وهي كلمة محجوزة في جافا أو حرف غير مسموح به. "
				+ "ابحث في السجلات عن المود الذي يطابق هذا الاسم (عادةً اسم ملف JAR)";
	}

	@Override
	public String paso2_caracteres_invalidos(String nombreModulo) {
		return "اذهب إلى مجلد المود وقم بتحرير ملف <b>mods.toml</b> الموجود داخل مجلد <b>/META-INF/</b>. "
				+ "غيّر قيمة <b>modId</b> لاستخدام الحروف والأرقام والشرطات السفلية فقط، دون كلمات محجوزة في جافا";
	}

	@Override
	public String paso3_caracteres_invalidos() {
		return "مثال على اسم صالح: 'truemod_shot_enchantment' بدلاً من 'true.shot.enchantment'. "
				+ "تذكر أن أسماء المودات لا يمكن أن تحتوي على نقاط، شرطات، أو كلمات محجوزة في جافا مثل 'true'، 'false'، أو 'class'";
	}

	@Override
	public String errorDependenciaModFaltante(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج في المود: '" + nombreJar
				+ "'. يفتقد إلى الحقل الإلزامي 'mandatory' في تبعياته. يحدث هذا عندما لا يحدد ملف mods.toml ما إذا كانت التبعية إلزامية أم لا.</b>";
	}

	@Override
	public String nombre_de_error_dependencia_mod_faltante() {
		return "تبعية مود بدون حقل إلزامي";
	}

	@Override
	public String paso1_dependencia_mod_faltante(String nombreJar) {
		return "المود المسبب للمشكلة هو: <b>" + nombreJar + "</b>. هذا الملف يحتوي على خطأ في تهيئة التبعيات";
	}

	@Override
	public String paso2_dependencia_mod_faltante(String nombreJar) {
		return "افتح ملف <b>mods.toml</b> الموجود داخل مجلد <b>/META-INF/</b> الخاص بالمود <b>" + nombreJar + "</b>";
	}

	@Override
	public String paso3_dependencia_mod_faltante() {
		return "في قسم التبعيات، تأكد من أن كل إدخال يحتوي على <b>mandatory=true</b> أو <b>mandatory=false</b> (مثال: modId=\"forge\", mandatory=true, versionRange=\"[1.21.8,)\" )";
	}

	@Override
	public String errorAccessTransformerInvalido(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج في المود: '" + nombreJar
				+ "'. تهيئة غير صالحة لـ access transformer. يحدث هذا عندما يكون ملف التهيئة به بنية غير صحيحة أو يشير إلى فئات/طرق غير موجودة.</b>";
	}

	@Override
	public String nombre_de_error_access_transformer_invalido() {
		return "Access Transformer غير صالح";
	}

	@Override
	public String paso1_access_transformer_invalido(String nombreJar) {
		return "المود المسبب للمشكلة هو: <b>" + nombreJar
				+ "</b>. هذا المود يحتوي على تهيئة غير صالحة لـ access transformer";
	}

	@Override
	public String paso2_access_transformer_invalido(String nombreJar) {
		return "افتح ملف <b>accessTransformer.cfg</b> داخل المود <b>" + nombreJar
				+ "</b> (عادةً في المجلد الجذري لملف JAR)";
	}

	@Override
	public String paso3_access_transformer_invalido() {
		return "عدّل بنية access transformer. يجب أن تتبع الأسطر التنسيق التالي: <b>access class.method</b> (مثال: public net.minecraft.world.entity.Entity.func_200560_a). احذف الأسطر التي تشير إلى فئات أو طرق غير موجودة في إصدار ماينكرافت الخاص بك";
	}

	@Override
	public String errorDiscrepanciaModID(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>خطأ حرج: تناقض بين معرف المود في التعليق @Mod وملف mods.toml. لا يمكن تحميل المود '" + nombreMod
				+ "' لأن المعرفات غير متطابقة.</b>";
	}

	@Override
	public String nombre_de_error_discrepancia_mod_id() {
		return "تناقض بين @Mod و mods.toml";
	}

	@Override
	public String paso1_discrepancia_mod_id(String nombreMod) {
		return "المود قيد التطوير '" + nombreMod
				+ "' يحتوي على تناقض بين المعرف في التعليق <b>@Mod</b> والقيمة في <b>mods.toml</b>";
	}

	@Override
	public String paso2_discrepancia_mod_id() {
		return "تحقق من أن المعرف في فصلك الرئيسي مطابق لقيمة <b>modId</b> في ملف <b>/META-INF/mods.toml</b>. مثال: <b>@Mod(\"mymod\")</b> يجب أن يطابق <b>modId=\"mymod\"</b>";
	}

	@Override
	public String paso3_discrepancia_mod_id() {
		return "إذا كنت تستخدم Gradle، قم بتشغيل <b>clean</b> بعد التعديلات لضمان تحديث الموارد بشكل صحيح. أحيانًا تبقى الملفات القديمة في مجلد build";
	}

	@Override
	public String errorModEnPlataformaIncorrecta(String nombreClase, String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "العميل" : "الخادم";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "الخادم" : "العميل";

		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج: يتم محاولة تحميل الصنف '" + nombreClase
				+ "' في بيئة " + plataforma + "، لكنه مصمم لـ " + plataformaOpuesta
				+ ". <b>استخدم وظيفة 'شجرة المودات' في الشريط الجانبي للعثور على المود الذي يحاول تحميل هذا الصنف</b>. "
				+ "المودات مبنية خصيصًا لمنصة معينة ولا تعمل على الأخرى.</b>";
	}

	@Override
	public String nombre_de_error_mod_plataforma_incorrecta() {
		return "مود على منصة خاطئة";
	}

	@Override
	public String paso1_mod_plataforma_incorrecta(String nombreClase, String entornoInvalido) {
		return "في علامة تبويب <b>شجرة المودات</b> (على اليمين)، ابحث عن مراجع للصنف <b>" + nombreClase
				+ "</b> لتحديد المود المسبب للمشكلة";
	}

	@Override
	public String paso2_mod_plataforma_incorrecta(String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "العميل" : "الخادم";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "الخادم" : "العميل";

		return "المود المحدد هو مود لـ <b>" + plataformaOpuesta + "</b> ولا ينبغي استخدامه في بيئة " + plataforma + ".";
	}

	@Override
	public String paso3_mod_plataforma_incorrecta() {
		return "أزل المود المسبب للمشكلة من مجلد <b>المودات</b>. إذا كنت بحاجة لوظيفة مشابهة لهذه المنصة، "
				+ "ابحث عن مود بديل مصمم خصيصًا لـ <b>العميل</b> أو <b>الخادم</b> حسب الحاجة";
	}

	@Override
	public String errorMetadataModsTomlFaltante(String modIdFaltante, List<String> modsPotenciales) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("خطأ حرج: الميتاداتا مفقودة للـ modid '").append(modIdFaltante).append("'. ");

		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			mensaje.append("قد تكون المودات التالية هي المسببة للمشكلة: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				mensaje.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsPotenciales.size() > 3)
				mensaje.append(", وآخرين...");
			mensaje.append("</b>. ");
		}

		mensaje.append("يحدث هذا عندما يعتمد مود على مود آخر غير مثبت أو لديه ملف mods.toml غير صحيح.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_metadata_mods_toml_faltante() {
		return "ميتاداتا mods.toml مفقودة";
	}

	@Override
	public String paso1_metadata_mods_toml_faltante(String modIdFaltante, List<String> modsPotenciales) {
		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			StringBuilder paso = new StringBuilder("تعتمد المودات التالية على '").append(modIdFaltante)
					.append("': <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				paso.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsPotenciales.size() > 3)
				paso.append(", وآخرين...");
			paso.append("</b>. استخدم وظيفة <b>شجرة المودات</b> للتحقق من المود المسبب للمشكلة");
			return paso.toString();
		}
		return "مود يحاول الاعتماد على '" + modIdFaltante
				+ "'، لكن هذا المود غير مثبت. استخدم وظيفة <b>شجرة المودات</b> لتحديد المود المسبب للمشكلة";
	}

	@Override
	public String paso2_metadata_mods_toml_faltante(String modIdFaltante) {
		return "لديك خياران:<br/>" + "1. <b>ثبت المود المفقود</b>: ابحث وثبت المود ذا المعرف '" + modIdFaltante
				+ "'<br/>" + "2. <b>أزل المود المعتمد</b>: إذا لم تكن بحاجة للوظيفة، أزل المود الذي يعتمد على '"
				+ modIdFaltante + "'";
	}

	@Override
	public String paso3_metadata_mods_toml_faltante(String modIdFaltante) {
		return "إذا كان المود '" + modIdFaltante + "' مكتبة (مثل 'forge', 'minecraft', 'curios')، "
				+ "تأكد من أن إصدارات ماينكرافت و Forge صحيحة. "
				+ "إذا كان مودًا عاديًا، تحقق من صفحة التنزيل الخاصة به لمعرفة المتطلبات المسبقة";
	}

	@Override
	public String errorSistemaSonido() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>تحذير: فشل في تهيئة نظام الصوت. تم تعطيل الأصوات والموسيقى. يرتبط هذا الخطأ عادةً بتعديل SoundPhysicsMod وقد يكون ناتجًا عن تعارضات مع مكتبات صوتية أخرى.</b>";
	}

	@Override
	public String nombre_de_error_sistema_sonido() {
		return "خطأ في نظام الصوت";
	}

	@Override
	public String paso1_sistema_sonido() {
		return "الخطأ مرتبط عادةً بـ <b>SoundPhysicsMod</b>. تحقق مما إذا كنت تستخدم أحدث إصدار متوافق مع إصدار ماينكرافت الخاص بك";
	}

	@Override
	public String paso2_sistema_sonido() {
		return "إذا كنت تستخدم تعديلات صوت أخرى (مثل Sound Filters، Dynamic Surroundings، إلخ)، جرب إزالة SoundPhysicsMod مؤقتًا لمعرفة ما إذا كان ذلك يحل التعارض";
	}

	@Override
	public String paso3_sistema_sonido() {
		return "تحقق من مجلد <b>logs</b> للعثور على رسائل إضافية تتعلق بـ LWJGL أو OpenAL، والتي قد تشير إلى مشاكل في مكتبات الصوت الأساسية";
	}

	@Override
	public String errorSinListenersEnClase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("خطأ حرج: الصنف '").append(nombreClase)
				.append("' مسجل كـ listener للأحداث لكنه لا يحتوي على أساليب صالحة. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("يوجد هذا الصنف في التعديلات التالية: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", وآخرين...");
			mensaje.append("</b>. ");
		}

		mensaje.append("يحدث هذا عندما يتم تسجيل صنف للاستماع إلى الأحداث دون وجود أساليب معلمة بـ @SubscribeEvent.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_sin_listeners_en_clase() {
		return "صنف مسجل بدون مستمعي أحداث";
	}

	@Override
	public String paso1_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("الصنف المشكل موجود في هذه التعديلات: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", وآخرين...");
			paso.append("</b>. هذه التعديلات تحاول تسجيل أحداث دون أساليب صالحة");
			return paso.toString();
		}
		return "تم تسجيل الصنف <b>" + nombreClase
				+ "</b> للاستماع إلى الأحداث لكنه لا يحتوي على أساليب معلمة بـ <b>@SubscribeEvent</b>. استخدم وظيفة <b>شجرة المودات</b> لتحديد التعديل الذي يحتوي على هذا الصنف";
	}

	@Override
	public String paso2_sin_listeners_en_clase(String nombreClase) {
		return "في الكود المصدري، تأكد من أن الصنف <b>" + nombreClase + "</b> يحتوي على أسلوب واحد على الأقل بـ: "
				+ "<b>@SubscribeEvent public void اسم_الأسلوب(حدث_محدد حدث) { ... }</b>. "
				+ "إذا كان صنفًا داخليًا، تأكد أنه ليس ثابتًا (static)";
	}

	@Override
	public String paso3_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder paso = new StringBuilder();

		if (!modsUbicacion.isEmpty()) {
			paso.append("بالنسبة للتعديلات المعروفة (<b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 2); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 1)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 2)
				paso.append(", إلخ.");
			paso.append("</b>): ");

			if (modsUbicacion.size() == 1) {
				paso.append("اتصل بمطوّر هذا التعديل لإصلاح المشكلة. ");
			} else {
				paso.append("اتصل بمطوري هذه التعديلات لإصلاح المشكلة. ");
			}
		}

		paso.append("إذا كنت المطور، احذف تسجيل هذا الصنف في EventBus أو أضف أساليب @SubscribeEvent صالحة");

		return paso.toString();
	}

	@Override
	public String errorUnionFileSystemCorrupto(String nombreArchivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>خطأ حرج: حدث استثناء 'cpw.mods.niofs.union.UnionFileSystem$UncheckedIOException' أثناء معالجة الملف '"
				+ nombreArchivo
				+ "'. يشير هذا الخطأ إلى أن البرنامج المُشغل فشل في تنزيل أو استخراج ملفات الحزمة بشكل صحيح. "
				+ "الرسالة 'zip END header not found' تُظهر أن ملف JAR ناقص أو تالف، وهو أمر شائع جدًا في البرامج التي لا تُدار جيدًا عند تنزيل ملفات كبيرة. "
				+ "يؤثر هذا المشكلة بشكل رئيسي على مستخدمي Twitch/CurseForge، Technic Launcher، وخصوصًا مستخدمي Luna Pixel، لأن هذه البرامج غالبًا ما تفشل في التحقق من سلامة الملفات المحملة. "
				+ "ينبغي على مستخدمي Luna Pixel التفكير في استخدام ATLauncher كبديل أكثر استقرارًا، حيث يتعامل بشكل أفضل مع سلامة الملفات ويتجنب هذا الخطأ تحديدًا. "
				+ "لا يمكن للنظام تحميل التعديلات لأن تنسيق ZIP تالف، مما يمنع Forge من قراءة الموارد اللازمة لبدء اللعبة.</b>";
	}

	@Override
	public String nombre_de_error_union_filesystem_corrupto() {
		return "خطأ UnionFileSystem - ملف تالف";
	}

	@Override
	public String paso1_union_filesystem_corrupto(String nombreArchivo) {
		return "أعد تثبيت الحزمة بالكامل من البداية";
	}

	@Override
	public String paso2_union_filesystem_corrupto() {
		return "إذا كنت تستخدم Luna Pixel، فانتقل إلى ATLauncher";
	}

	@Override
	public String paso3_union_filesystem_corrupto() {
		return "تحقق من اتصال الإنترنت ومساحة القرص قبل إعادة التثبيت";
	}

	@Override
	public String habilitarProxySysOutSysErrMensaje() {
		return "هل ترغب في تمكين ProxySysOutSysErr؟\n\n" + "يمنح هذا الخيار برنامج " + Statics.nombre_cd.obtener()
				+ " وصولاً إلى System.out و System.err عندما لا يوفر المشغل سجلات.\n\n"
				+ "يجب تمكينه فقط عندما لا تتمكن من لصق السجل يدويًا.\n\n"
				+ "تحذير: قد يتسبب هذا في تداخل مع بعض التعديلات أو المشغلات.\n\n"
				+ "يجب إعادة تشغيل اللعبة/التطبيق لتصبح التغييرات سارية.";
	}

	@Override
	public String confirmacionTitulo() {
		return "تأكيد";
	}

	@Override
	public String proxyHabilitadoMensaje() {
		return "تم تمكين ProxySysOutSysErr بنجاح.\n\n" + "يجب إعادة تشغيل " + Statics.nombre_cd.obtener()
				+ " لتصبح التغييرات سارية.";
	}

	@Override
	public String informacionTitulo() {
		return "معلومات";
	}

	@Override
	public String errorAzureGeckoLibInicializoPronto(boolean azureLibError, boolean geckoLibError,
			boolean connectorPresente) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");

		if (azureLibError && geckoLibError) {
			mensaje.append("خطأ حرج: تم تهيئة AzureLib وGeckoLib مبكرًا جدًا! ");
		} else if (azureLibError) {
			mensaje.append("خطأ حرج: تم تهيئة AzureLib مبكرًا جدًا! ");
		} else if (geckoLibError) {
			mensaje.append("خطأ حرج: تم تهيئة GeckoLib مبكرًا جدًا! ");
		}

		mensaje.append("يحدث هذا الخطأ عند محاولة استخدام تعديلات Fabric مع إصدارات غير Fabric من هذه المكتبات. ");

		if (connectorPresente) {
			mensaje.append(
					"تم اكتشاف تعديل توافق (Sinytra Connector أو specialcompatibilityoperation)، مما يشير إلى أنك تحاول تشغيل تعديلات Fabric في بيئة Forge أو FeatureCreep. ");
			mensaje.append("تحقق من خطأ 'فشل تهيئة FabricMC' في السجلات لتحديد التعديل المسبب للمشكلة. ");
		}

		mensaje.append(
				"AzureLib وGeckoLib مكتبات أساسية لتعديلات الرسوم المتحركة، لكن يجب أن تتطابق مع النظام الأساسي الصحيح (Fabric أو Forge). ");
		mensaje.append("لا يمكن للعبة تحميل تعديلات الرسوم المتحركة بشكل صحيح بسبب هذا التعارض في التهيئة.");

		mensaje.append("</b>");
		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_azure_geckolib_inicializo_pronto() {
		return "تهيئة المكتبة مبكرًا جدًا";
	}

	@Override
	public String paso1_azure_geckolib_inicializo_pronto() {
		return "تحقق من خطأ 'فشل تهيئة FabricMC' في السجلات لتحديد التعديل المسبب للمشكلة";
	}

	@Override
	public String paso2_azure_geckolib_inicializo_pronto() {
		return "تأكد من استخدامك للإصدار الصحيح من AzureLib/GeckoLib لنظامك (Forge أو Fabric)";
	}

	@Override
	public String errorCompatibilidadC2ME() {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج: عدم التوافق بين C2ME وتعديلات الاتصال. "
				+ "يحدث هذا الخطأ لأن C2ME يحاول الوصول إلى مكونات داخلية في جافا مقيدة في البيئات التي تحتوي على "
				+ "Sinytra Connector أو specialcompatibilityoperation أو تعديلات توافق Fabric/Forge أخرى. "
				+ "<b>C2ME غير متوافق مع هذه البيئات، ولكن <a href='https://www.curseforge.com/minecraft/mc-mods/c3me'>C3ME</a> هو البديل الموصى به</b> الذي يعمل بشكل صحيح "
				+ "مع تعديلات الاتصال. لا يمكن للعبة البدء بسبب تعارض أذونات الأمان في جافا.</b>";
	}

	@Override
	public String nombre_de_error_compatibilidad_c2me() {
		return "عدم توافق C2ME مع تعديلات الاتصال";
	}

	@Override
	public String paso1_compatibilidad_c2me() {
		return "أزل C2ME من مجلد التعديلات";
	}

	@Override
	public String paso2_compatibilidad_c2me() {
		return "قم بتنزيل وتثبيت <a href='https://www.mcmod.cn/class/15818.html'>C3ME</a> بدلاً منه (متوافق مع Sinytra Connector)";
	}

	@Override
	public String paso3_compatibilidad_c2me() {
		return "تأكد من تحديث جميع تعديلات الاتصال (مثل Sinytra Connector) إلى أحدث إصدار";
	}

	@Override
	public String errorJEIPluginFallido(String nombreClase, String modId, String pluginId) {
		return "<b style='color:#" + config.obtenerColorError() + "'>خطأ حرج: فشل تحميل إضافة JEI للتعديل '" + modId
				+ "'. الفئة '" + nombreClase + "' (معرّف الإضافة: '" + pluginId
				+ "') تسببت في خطأ يؤدي إلى تعطل اللعبة أثناء البدء. "
				+ "تحدث هذه المشكلة عندما يكون لدى تعديل ما تكامل JEI غير متوافق أو معطوب يعطل عملية تهيئة اللعبة.</b>";
	}

	@Override
	public String nombre_de_error_jei_plugin_fallido() {
		return "إضافة JEI فاشلة - تسبب تعطّل";
	}

	@Override
	public String paso1_jei_plugin_fallido(String modId) {
		return "التعديل <b>" + modId
				+ "</b> يحتوي على إضافة JEI معطوبة تسبب التعطّل. استخدم وظيفة <b>شجرة التعديلات</b> لتأكيد التعديل المسبب للمشكلة";
	}

	@Override
	public String paso2_jei_plugin_fallido(String modId) {
		return "أزل مؤقتًا التعديل <b>" + modId + "</b> من مجلد التعديلات للتحقق مما إذا كان سيحل مشكلة التعطّل";
	}

	@Override
	public String paso3_jei_plugin_fallido(String modId) {
		return "ابحث عن تحديثات للتعديل <b>" + modId
				+ "</b> أو اتصل بمطوّره لتقديم تقرير عن المشكلة المتعلقة بإضافة JEI. "
				+ "في الوقت الحالي، يجب إزالة التعديل لتمكين بدء تشغيل اللعبة";
	}

	@Override
	public String tituloLectador() {
		return "قارئ السجلات - كاشف التوقف";
	}

	@Override
	public String obtenerTituloLeyenda() {
		return "أساطير الألوان";
	}

	@Override
	public String obtenerErrorEnLeyenda() {
		return "أخطاء حرجة";
	}

	@Override
	public String obtenerStacktraceEnLeyenda() {
		return "تتبعات المكدس";
	}

	@Override
	public String obtenerTituloError() {
		return "خطأ";
	}

	@Override
	public String obtenerErrorAlProcesarLinea() {
		return "حدث خطأ أثناء معالجة السطر المحدد";
	}

	@Override
	public String obtenerNombreError() {
		return "اسم الخطأ";
	}

	@Override
	public String obtenerDescripcionError() {
		return "وصف تفصيلي";
	}

	@Override
	public String obtenerSeleccionarConsola() {
		return "اختر السجل";
	}

	@Override
	public String obtenerNombreErrorPorDefecto() {
		return "خطأ غير معروف";
	}

	@Override
	public String obtenerDescripcionErrorPorDefecto() {
		return "تم اكتشاف خطأ حرج في السجلات. " + "تحقق من تتبع المكدس لتحديد السبب الجذري.";
	}

	@Override
	public String obtenerErrorLecturaArchivo() {
		return "تعذر قراءة ملف السجل. " + "تأكد من وجود الملف وامتلاك أذونات القراءة.";
	}

	@Override
	public String obtenerEtiquetaBotonLectador() {
		return "محلل السجلات";
	}

	@Override
	public String errorRegistroSuscriptoresAutomaticos(String modId, String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("خطأ حرج: فشل في تسجيل المشتركين التلقائيين للتعديل '").append(modId).append("'. ");

		mensaje.append("الصنف المشكل: <b>").append(nombreClase).append("</b>. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("يوجد هذا الصنف في: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", وآخرين...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"يحدث هذا الخطأ عندما يحاول تعديل تسجيل صنف كمشترك في الأحداث تلقائيًا، لكن لا يمكن تحميل الصنف. ");
		mensaje.append("<b>تحقق من أخطاء أخرى في السجل، فقد يكون السبب الحقيقي في تحميل سابق فاشل</b>.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_registro_suscriptores_automaticos() {
		return "فشل في تسجيل المشتركين التلقائيين";
	}

	@Override
	public String paso1_registro_suscriptores_automaticos(String modId, String nombreClase) {
		return "التعديل <b>" + modId + "</b> يحاول تسجيل الصنف <b>" + nombreClase
				+ "</b> كمشترك تلقائي، لكن العملية فشلت. تحقق من وجود هذا الصنف ووصوله";
	}

	@Override
	public String paso2_registro_suscriptores_automaticos(String modId, String nombreClase,
			List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("الصنف المشكل <b>" + nombreClase + "</b> موجود في هذه الملفات: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", وآخرين...");
			paso.append("</b>. ");
			paso.append("استخدم وظيفة <b>شجرة المودات</b> لتحديد الملف الدقيق الذي يحتوي الصنف المشكل");
			return paso.toString();
		}
		return "الصنف <b>" + nombreClase + "</b> غير موجود في أي ملف تعديل. تحقق من تثبيت التعديل <b>" + modId
				+ "</b> بشكل صحيح. استخدم وظيفة <b>شجرة المودات</b> للمساعدة في تحديد المشكلة";
	}

	@Override
	public String paso3_registro_suscriptores_automaticos(String modId) {
		return "حدث التعديل <b>" + modId + "</b> إلى أحدث إصدار متوافق مع إصدار ماينكرافت و Forge لديك. "
				+ "إذا استمرت المشكلة، اتصل بمطوّر التعديل وبلغه بالخطأ مع ذكر الصنف المشكل";
	}

	@Override
	public String paso4_registro_suscriptores_automaticos() {
		return "راجع <b>أخطاء أخرى في السجل</b> قبل هذه الرسالة، فقد يكون السبب الحقيقي في تحميل سابق فاشل. "
				+ "أحيانًا يمنع خطأ سابق تحميل الصنوف اللازمة لتسجيل الأحداث";
	}

	@Override
	public String limpiado() {
		// TODO Auto-generated method stub
		return "تم التنظيف";
	}

	@Override
	public String original() {
		// TODO Auto-generated method stub
		return "أصلي";
	}

	@Override
	public String verEnConsola() {
		// TODO Auto-generated method stub
		return "عرض في السجل";
	}

	@Override
	public String advertencia() {
		// TODO Auto-generated method stub
		return "تحذير";
	}

	@Override
	public String fatal() {
		// TODO Auto-generated method stub
		return "مortal";
	}

	@Override
	public String noRegistroDeBattly() {
		// TODO Auto-generated method stub
		return "BattlyLauncher no tiene un registro ni una consola para copiando. Puedes usar ProxySysOutSysErr para interceptar STDOUT y STDERR y reiniciar el juego pero ProxySysOutSysErr puede conflictar con mods modificando STDOUT o STDERR";
	}

	@Override
	public String noRegistroDeNightWorld() {
		// TODO Auto-generated method stub
		return "Necesitas hablicar modo de depuración en la configuracion de NightWorld para obtener un registro de lanzer. Es muy importante especialemente por que tiene STDOUT y STDERR";
	}

	@Override
	public String noRegistroDeMCServidor() {
		// TODO Auto-generated method stub
		return "Necesitas guardar o pegar el contenido de la Terminal de tu servidor porque tiene informacion no en otro registros incluyendo STDOUT, STDERR, y otras errores. Por favor pegar el contenido de la ultima sesion. Para la future, puedes guardar el contenido de la terminal al archivo cd_launcherlog Para evitar tener que pegarlo, añade >> cd_launcherlog después del comando, como se muestra en la imagen. Ten en cuenta que esto impedirá que se muestre en la terminal; solo aparecerá en ese archivo una vez hecho esto.";
	}

	@Override
	public String errorLexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		sb.append("خطأ حرج: تم اكتشاف محول LexForge في بيئة NeoForge. ");
		sb.append("</b>");

		sb.append("الصفحة المتورطة: <b>").append(claseReceptora).append("</b>. ");
		sb.append("الواجهة المتأثرة هي <b>").append(interfazObjetivo).append("</b> ");
		sb.append("ويتعذر العثور على الطريقة <b>").append(firmaMetodoFaltante).append("</b>. ");

		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("تم العثور على الصف في: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", وآخرين...");
			sb.append("</b>. ");
		} else {
			sb.append("لم يتم العثور على ملفات JAR تحتوي هذه الصفحة؛ قد تكون مُظلَّلة أو مضمنة كـ jar-in-jar. ");
		}

		sb.append("يحدث هذا الفشل عندما يتم تحميل محول/خدمة من ModLauncher تم تجميعها لـ MinecraftForge/LexForge ");
		sb.append("ضمن بيئة NeoForge باستخدام إصدار غير متوافق من واجهة برمجة تطبيقات ModLauncher. ");
		sb.append("قم بتحديث المكوّن أو استبدله بإصدار مخصص لـ NeoForge.");
		return sb.toString();
	}

	@Override
	public String nombre_de_LexForgeMLTransformerEnNeoForge() {
		return "محوّل LexForge مستخدم في NeoForge";
	}

	@Override
	public String paso1_LexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante) {
		return "حدد المحول غير المتوافق: <b>" + claseReceptora + "</b>. " + "الواجهة المتوقعة هي <b>" + interfazObjetivo
				+ "</b> ويتعذر العثور على الطريقة <b>" + firmaMetodoFaltante + "</b>. "
				+ "تحقق مما إذا كان التعديل يسجل هذه الصفحة في <b>META-INF/services</b>، ثم قم بحذفها أو تعطيلها في NeoForge.";
	}

	@Override
	public String paso2_LexForgeMLTransformerEnNeoForge(List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder();
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("موقع المود(التعديلات) المتورط(ة): <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", وآخرين...");
			sb.append("</b>. ");
		} else {
			sb.append(
					"لم يتم العثور على ملفات JAR تحتوي هذه الصفحة. تحقق من التبعيات المضمّنة (jar-in-jar) والمظللة. ");
		}
		sb.append("أزل مؤقتًا تلك الملفات أو استخدم إصدارات متوافقة مع NeoForge للتأكد من المصدر.");
		return sb.toString();
	}

	@Override
	public String paso3_LexForgeMLTransformerEnNeoForge() {
		return "استبدل المكوّن بإصدار مخصص لـ NeoForge أو أعد ترجمته باستخدام "
				+ "إصدار ModLauncher الذي يستخدمه NeoForge. تجنب الملفات الثنائية القديمة من LexForge/MinecraftForge.";
	}

	@Override
	public String paso4_LexForgeMLTransformerEnNeoForge() {
		return "نظّف مجلد التعديلات وأزل التكرارات من نوع jar-in-jar. امسح ذاكرة التخزين المؤقت للرامب إن لزم الأمر "
				+ "وأعد التشغيل للتحقق من عدم تحميل أي محولات من LexForge.";
	}

	@Override
	public String errorWaterMediaXenonIncompatible(String modNombre, String modId, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("لا يمكن لـ WaterMedia البدء: Xenon ");
		sb.append("(").append(modId).append(") ");
		if (modNombre != null && !modNombre.isEmpty())
			sb.append("[").append(modNombre).append("] ");
		sb.append("غير متوافق.</b> ");
		sb.append("أزل Xenon واستخدم Embeddium أو Sodium. ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("تم اكتشافه في: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", وآخرين...");
			sb.append("</b>.");
		}
		return sb.toString();
	}

	@Override
	public String nombreDeWaterMediaXenonIncompatible() {
		return "WaterMedia غير متوافق مع Xenon";
	}

	@Override
	public String paso1WaterMediaXenonIncompatible(String modNombre, String modId) {
		String label = "Xenon (" + modId + ")";
		if (modNombre != null && !modNombre.isEmpty())
			label += " [" + modNombre + "]";
		return "تم اكتشاف " + label + " غير متوافق مع WaterMedia. قم بإزالته من الملف الشخصي.";
	}

	@Override
	public String paso2WaterMediaXenonIncompatible(List<String> modsUbicacion) {
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			StringBuilder sb = new StringBuilder("المواقع: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", وآخرين...");
			sb.append("</b>. قم بحذف هذا الملف JAR.");
			return sb.toString();
		}
		return "لم يتم العثور على ملفات JAR. تحقق من مجلد التعديلات وأزل Xenon.";
	}

	@Override
	public String paso3WaterMediaXenonIncompatible() {
		return "ثبّت Embeddium أو Sodium كبديل وأعد تشغيل اللعبة.";
	}

	@Override
	public String nombreDeTaczDeflaterCerrado() {
		return "خطأ في الضغط (TACZ)";
	}

	@Override
	public String errorTaczDeflaterCerrado(java.util.List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b>تم إغلاق Deflater أثناء نسخ موارد TACZ.</b> ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("مرتبط بـ: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", وآخرين");
			sb.append("</b>. ");
		}
		sb.append("<br/><b>الحل:</b> في <code>tacz/tacz-pre.toml</code> عيّن <code>DefaultPackDebug=true</code>. ")
				.append("إذا لزم الأمر، قم أولاً بإنشاء خريطة ثم فعّلها.");
		return sb.toString();
	}

	@Override
	public String pasoTaczDeflaterCerrado() {
		return "في ملف tacz/tacz-pre.toml عيّن DefaultPackDebug=true. إذا لزم الأمر، قم بإنشاء خريطة أولاً ثم فعّلها.";
	}

	@Override
	public String nombreDeFuncionesDeDensidadNoVinculadas() {
		return "وظائف الكثافة غير المرتبطة";
	}

	@Override
	public String errorFuncionesDeDensidadNoVinculadas(java.util.List<String> claves) {
		StringBuilder sb = new StringBuilder("<b>تَنْصُر دوال الكثافة مفقودة في السجل.</b> ");
		if (claves != null && !claves.isEmpty()) {
			sb.append("المفقودة: ");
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
				"<br/><b>الحل:</b> قم بتثبيت أو تفعيل الـ mod/datapack الذي يُعرِّف تلك الدوال ثم أعد التشغيل. سبب آخر شائع لهذه المشكلة هو أنك تمتلك الـ mod المطلوب، لكنه يعاني من خلل أو تعارض مع mod آخر؛ على سبيل المثال، يعاني Terralith من مشاكل كثيرة ويمكن أن يسبب هذا الخطأ وغيره، بما في ذلك أخطاء JSON.");
		return sb.toString();
	}

	@Override
	public String pasoFuncionesDeDensidadNoVinculadas() {
		return "قم بتثبيت أو تفعيل المود/حزمة البيانات التي توفر هذه الوظائف وأعد تشغيل اللعبة.";
	}

	@Override
	public String errorRailwaysCreate6Alfa(String claveFaltante) {
		// رسالة قصيرة، بلون الخطأ، تشير صراحة إلى المود
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("مُدخل التسجيل غير موجود: ").append(claveFaltante).append(". ");
		sb.append("شائع مع إصدار ألفا من Steam & Railways لـ Create 6.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeRailwaysCreate6Alfa() {
		return "Create 6: Steam & Railways (ألفا)";
	}

	@Override
	public String pasoRailwaysCreate6Alfa() {
		return "أزل أو استبدل إصدار ألفا من Steam & Railways لـ Create 6 بإصدار متوافق.";
	}

	@Override
	public String errorConflictoMultiworldRendimiento() {
		// قصير، بلون الخطأ ونصيحة مباشرة
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("تضارب في التحميل: استخدام Multiworld مع Sodium/Embeddium/Rubidium يتسبب في ")
				.append("IncompatibleClassChangeError (FabricLoader.getInstance). ")
				.append("اقتراح: أزل Multiworld أو أحد تعديلات الأداء، أو استخدم إصدارات متوافقة.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeConflictoMultiworldRendimiento() {
		return "تضارب: Multiworld مع تعديلات الأداء";
	}

	@Override
	public String pasoConflictoMultiworldRendimiento() {
		return "أزل Multiworld أو Sodium/Embeddium/Rubidium، أو حدّث إلى إصدارات متوافقة مع بعضها.";
	}

	@Override
	public String problema_con_graficas_sodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "كشف Sodium عن برنامج تشغيل رسومي غير متوافق. "
				+ "قم بتحديث برنامج تشغيل وحدة معالجة الرسوميات (GPU) إلى الحد الأدنى المطلوب أو اتبع دليل Sodium."
				+ "</b>";
	}

	@Override
	public String nombreErrorContextoOpenGL() {
		return "خطأ في سياق OpenGL";
	}

	@Override
	public String errorContextoOpenGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "فشل OpenGL: لا يوجد سياق حالي أو أن الوظيفة غير متوفرة في هذا السياق. "
				+ "قد يكون أيضًا مشكلة في تعريفات بطاقة الفيديو." + "</b>";
	}

	@Override
	public String paso1ErrorContextoOpenGL() {
		return "قم بتحديث/إعادة تثبيت تعريفات وحدة معالجة الرسوميات (GPU) وأعد التشغيل؛ عطل أي طبقات علوية وجرب اللعب بدون تعديلات الأداء.";
	}

	@Override
	public String copiadoAlPortapapeles() {
		return "تم نسخ الرابط إلى الحافظة.";
	}

	@Override
	public String buscarDentroDeComprimidos() {
		return "البحث داخل الأرشيفات (.zip/.jar/.war/.ear/.fpm/.rar لـ Java*)";
	}

	@Override
	public String error_resolucion_textura(String recurso, String tamaño) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ في دقة الملمس: لا يمكن تحميل " + recurso
				+ " - الحجم: " + tamaño + "</b>";
	}

	@Override
	public String nombre_de_error_resolucion_textura() {
		return "خطأ في دقة الملمس";
	}

	@Override
	public String solucion_resolucion_textura() {
		return "يحدث هذا الخطأ عندما تكون الملمسات كبيرة جدًا أو عند وجود عدد كبير جدًا من حزم الموارد. "
				+ "حاول استخدام حزم موارد ذات دقة أقل أو قم بإزالة بعض حزم الموارد. "
				+ "تأكد من أنك لم تقم بإضافة ملمسات مخصصة بدقة أعلى من المسموح بها.";
	}

	@Override
	public String error_modlauncher_path() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "خطأ في خدمات ModLauncher: المسار يحتوي على أحرف غير صالحة. "
				+ "لا يمكن لخدمات ModLauncher معالجة المسارات التي تحتوي على أحرف غير ASCII أو أحرف خاصة. "
				+ "من الأحرف المسببة للمشاكل: ¡, !, مرحبا, Olá, سلام, Привет, 你好, Saluton, こんにちは, 안녕하세요، وخصوصًا الرمز '\"' عندما يكون في نهاية الاسم. "
				+ "تشمل مكونات الخدمات الشائعة في ModLauncher كلاً من " + Statics.nombre_cd.obtener() + "، "
				+ Config.obtenerInstancia().obtenerNombreCD()
				+ "، FeatureCreep، Vivicraft، Optifine، Sodium، clonos، Iris Shaders/Oculus، MixerLogger، CrashAssistant وSintrya Connector. "
				+ "يمكنك إزالة جميع الخدمات، لكن قد تظهر مشاكل أخرى بسبب اسم المسار. "
				+ "الحل: أعد تسمية المجلد ليحتوي فقط أحرف ASCII (a-z, A-Z, 0-9)، دون مسافات أو رموز خاصة.</b>";
	}

	@Override
	public String nombre_error_modlauncher_path() {
		return "خطأ في مسار ModLauncher";
	}

	@Override
	public String solucion_modlauncher_path() {
		return "يحدث هذا الخطأ عندما يحتوي مسار المثيل على أحرف غير ASCII أو رموز خاصة. "
				+ "لا يمكن لخدمات ModLauncher التعامل مع هذه المسارات. "
				+ "الحل: قم بإعادة تسمية المثيل باستخدام أحرف ASCII فقط (a-z, A-Z, 0-9)، وتجنب المسافات والرموز الخاصة. "
				+ "ولاحظ بعناية الرمز '\"' فهو مشكلة كبيرة، خصوصًا عند وضعه في نهاية الاسم.";
	}

	@Override
	public String tituloEditorCodice() {
		return "محرر كوديس";
	}

	@Override
	public String nuevo() {
		return "جديد";
	}

	@Override
	public String actualizarSeleccionado() {
		return "تحديث المحدد";
	}

	@Override
	public String eliminarSeleccionado() {
		return "حذف المحدد";
	}

	@Override
	public String exportarJSON() {
		return "تصدير JSON...";
	}

	@Override
	public String guardarTodo() {
		return "حفظ الكل";
	}

	@Override
	public String general() {
		return "عام";
	}

	@Override
	public String id() {
		return "المعرف";
	}

	@Override
	public String paraBuscar() {
		return "النص للبحث";
	}

	@Override
	public String filtro() {
		return "عامل التصفية (المعرف)";
	}

	@Override
	public String criticalidad() {
		return "الأهمية (تحذير/خطأ/مميت)";
	}

	@Override
	public String prioridad() {
		return "الأولوية";
	}

	@Override
	public String lista() {
		return "التحقق";
	}

	@Override
	public String colIdioma() {
		return "اللغة";
	}

	@Override
	public String colNombre() {
		return "الاسم";
	}

	@Override
	public String colResultado() {
		return "النتيجة";
	}

	@Override
	public String vistaJson() {
		return "معاينة JSON";
	}

	@Override
	public String idiomas() {
		return "اللغات (جميعها إلزامية)";
	}

	@Override
	public String elegirFiltro() {
		return "اختر...";
	}

	@Override
	public String eligeFiltroMsg() {
		return "اختر عامل تصفية";
	}

	@Override
	public String eligeFiltroTitulo() {
		return "عوامل التصفية المتاحة";
	}

	@Override
	public String faltanCampos() {
		return "أكمل جميع الحقول العامة الإلزامية.";
	}

	@Override
	public String critInvalida() {
		return "أهمية غير صالحة. استخدم: تحذير، خطأ أو مميت.";
	}

	@Override
	public String filtroNoExiste() {
		return "عامل التصفية المحدد غير موجود.";
	}

	@Override
	public String faltanIdiomas() {
		return "أكمل الاسم والنتيجة لكل اللغات:";
	}

	@Override
	public String verificacionInvalida() {
		return "فحص غير صالح. راجع الحقول.";
	}

	@Override
	public String guardadoOk() {
		return "تم الحفظ بنجاح.";
	}

	@Override
	public String editorCodiceBoton() {
		return "إضافة أسباب";
	}

	@Override
	public String descripcionEditorCodice() {
		return "يمكنك تسجيل الأسباب هنا. تحتاج إلى معرف (ID)، وهو نص بدون رموز خاصة أو أحرف مشوّهة أو فراغات. بالنسبة للمرشحات، يمكنك استخدام \"السطر يحتوي\" للبحث عن نص داخل سطر، و\"الكل يحتوي\" إذا كان السجل يحتوي على نص معين، و\"تعبير عادي في السطر\" إذا كان السطر يطابق تعبيرًا منتظمًا، و\"تعبير عادي في الكل\" (نُوصي باستخدام إصدارات السطر). يجب تحديد المستوى: FATAL (قاتلة)، ERROR (خطأ) أو ADVERTENCIA (تحذير) لتحديد الألوان. لكل لغة، يجب كتابة اسم ونتيجة ستظهر على الشاشة. يمكنك إضافة المزيد من عمليات التحقق أو حذف البعض. يتم الحفظ عند الإكمال.";
	}

	@Override
	public String descartarCambios() {
		return "هل تريد تجاهل التغييرات غير المحفوظة في التحقق الحالي؟";
	}

	@Override
	public String confirmacion() {
		return "تأكيد";
	}

	@Override
	public String guardarAntesDeSalir() {
		return "هل ترغب في حفظ التغييرات قبل الخروج؟";
	}

	@Override
	public String salirSinGuardar() {
		return "الخروج بدون حفظ";
	}

	@Override
	public String errorConfiguracionServicio(String clase, List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("خطأ حرج: فشل في تحميل خدمة من modlauncher (IDependencyLocator).<br>");
		sb.append("🔹 <b>الصف المسبب للمشكلة:</b> <code>").append(clase).append("</code><br>");

		if (mods != null && !mods.isEmpty()) {
			sb.append("🔸 <b>التعديل المتضرر:</b> ").append(String.join(", ", mods)).append("<br>");
		} else {
			sb.append(
					"🔸 <b>التعديل غير معروف.</b> راجع التعديلات المثبتة حديثًا أو الخاصة بالتطوير أو ذات الحزمة السيئة.<br>");
		}

		sb.append("🔸 <b>السبب:</b> ملف <code>META-INF/services/...</code> الخاص بالتعديل تالف، ");
		sb.append("أو غير متوافق مع إصدار Forge/NeoForge الحالي، أو أن التعديل مخصص لإصدار خاطئ.<br>");
		sb.append("🔸 <b>النتيجة:</b> لا يمكن لـ Forge/NeoForge تسجيل تبعيات التعديل، ");
		sb.append("مما يمنع بدء تشغيل اللعبة.<br>");
		sb.append("🔸 <b>الحل:</b> حدّث أو أعد تثبيت أو احذف التعديل المسبب للمشكلة. ");
		sb.append("إذا كنت تستخدم تعديلات قيد التطوير، فتأكد من أنها تم تجميعها للإصدار الدقيق من Forge/NeoForge.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombre_error_configuracion_servicio() {
		return "خطأ في تهيئة الخدمة (IDependencyLocator)";
	}

	@Override
	public String paso1_configuracion_servicio(List<String> mods) {
		if (mods == null || mods.isEmpty()) {
			return "1. حدّد التعديل المسبب: راجع التعديلات المثبتة مؤخرًا أو تلك الخاصة بالتطوير.";
		}
		return "1. التعديل المسبب هو: " + String.join(", ", mods);
	}

	@Override
	public String paso2_configuracion_servicio() {
		return "2. حدّث أو أعد تثبيت أو احذف التعديل. تأكد من استخدام إصدار متوافق مع إصدار Forge/NeoForge الخاص بك.";
	}

	@Override
	public String errorMetodoInexistente(String metodo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>خطأ حرج: طريقة غير موجودة.</b><br>"
				+ "حاول التعديل استدعاء الطريقة <b style='color:#" + colorCodigo + "'>" + metodo + "</b>، "
				+ "والتي لا توجد في هذا الإصدار من اللعبة أو تعديل آخر.<br>" + "<span style='color:#" + colorCodigo
				+ "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_metodo_inexistente() {
		return "طريقة غير موجودة (NoSuchMethodError)";
	}

	@Override
	public String paso1_metodo_inexistente() {
		return "1. يحدث هذا الخطأ عندما يكون التعديل غير متوافق مع إصدار اللعبة الحالي أو مع تعديل آخر.";
	}

	@Override
	public String paso2_metodo_inexistente() {
		return "2. حدّث جميع التعديلات المعنية. إذا استمر الخطأ، قم بالإبلاغ عنه لمطوّر التعديل المتأثر.";
	}

	@Override
	public String errorCampoInexistente(String campo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>خطأ حرج: حقل غير موجود.</b><br>"
				+ "حاول التعديل الوصول إلى الحقل <b style='color:#" + colorCodigo + "'>" + campo + "</b>، "
				+ "الذي لا يوجد في هذا الإصدار من اللعبة أو تعديل آخر.<br>" + "<span style='color:#" + colorCodigo
				+ "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_campo_inexistente() {
		return "حقل غير موجود (NoSuchFieldError)";
	}

	@Override
	public String paso1_campo_inexistente() {
		return "1. يحدث هذا الخطأ عادةً عندما يكون التعديل غير متوافق مع إصدار اللعبة الحالي أو مع تعديل آخر.";
	}

	@Override
	public String paso2_campo_inexistente() {
		return "2. حدّث جميع التعديلات المتضررة. إذا استمرت المشكلة، اتصل بمطوّر التعديل الذي تسبب في الخطأ.";
	}

	@Override
	public String mensajeAyudar() {
		String iconoCompartir = Statics.carpeta.resolve("imagenes").resolve("boton_compartir_icon.png").toAbsolutePath()
				.toUri().toString();

		String colorTexto = Config.obtenerInstancia().obtenerColorInfo();

		return "" + "<div style='color:" + colorTexto + ";'>" + "  <strong>هل تحتاج مساعدة؟</strong><br>"
				+ "  إذا كنت لا تعرف كيفية الإصلاح أو لم تُذكر المشكلة هنا، يمكنك الحصول على مساعدة عبر شبكاتنا الاجتماعية. "
				+ "  استخدم الزر <img src='" + iconoCompartir
				+ "' alt='مشاركة' style='height:12px;vertical-align:middle;'/> "
				+ "  <strong>مشاركة</strong> للحصول على روابط للسجلات ونتائج التحليل لفريق الدعم. "
				+ "  إذا كنت منشئ حزمة تعديلات أو شركة، فقم بتعديل <code>crash_detector/plantilla.htm</code> "
				+ "  لتخصيص الروابط الخاصة بفريقك." + "</div>";
	}

	@Override
	public String restablecerPlantilla() {
		return "إعادة تعيين القالب";
	}

	@Override
	public String restablecer() {
		return "إعادة تعيين";
	}

	@Override
	public String restablecerImagenMensjae(String nombreImagen) {
		return "هل تريد إعادة تعيين " + nombreImagen + " إلى الإعدادات الافتراضية؟";
	}

	@Override
	public String restablecerPlantillaMensaje() {
		return "هل تريد إعادة تعيين القالب إلى الإعدادات الافتراضية؟";
	}

	@Override
	public String faltar_de_clases_azurelib() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تتعذر العثور على بعض كلاسات AzureLib. إذا كنت تمتلك بالفعل AzureLib، يُرجى تثبيت إصدار سابق من AzureLib قبل 8 أكتوبر 2025. كان هذا شائعاً. إذا لم يكن لديك AzureLib، فثبّت الإصدار الحالي.</b>";
	}

	@Override
	public String errorHealightINT() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "التعديل <code>healight</code> يتسبب في خطأ حرج: <code>java.lang.NoSuchFieldError: INT</code>. "
				+ "يحدث هذا الخطأ لأن التعديل يحاول الوصول إلى حقل لم يعد موجودًا في إصدار MCForge 47.10 وما فوق من ماينكرافت 1.20. "
				+ "لا يمكن للعبة البدء بسبب هذه المشكلة.</b>";
	}

	@Override
	public String solucionHealightINT() {
		return "• احذف أو حدّث التعديل <code>healight</code>. "
				+ "الإصدار الحالي غير متوافق مع MinecraftForge 47.10 لإصدار 1.20.1. "
				+ "ابحث عن إصدار أحدث من التعديل أو فكّر في استخدام بديل.";
	}

	@Override
	public String nombreErrorHealightINT() {
		return "خطأ حرج: healight - الحقل 'INT' غير موجود";
	}

	@Override
	public String errorMetodoAbstractoNoImplementadoDetallado(String clase, String metodo, String interfaz,
			String origen) {
		String colorError = config.obtenerColorError();
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(colorError).append(";'>").append("الصف <code>").append(clase)
				.append("</code> لا يُنفذ الطريقة المطلوبة:<br>").append("<code>").append(metodo).append("</code><br>")
				.append("من الواجهة <code>").append(interfaz).append("</code>.");

		if (!origen.isEmpty()) {
			sb.append("<br><br>التعديل أو الملف المشبوه: <code>").append(origen).append("</code>.");
		}

		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String solucionMetodoAbstractoNoImplementado() {
		return "• يحدث هذا الخطأ عندما يُعدّل تعديلاً واجهة لكنه يتجاهل طريقة إلزامية. "
				+ "قم بتحديث <b>كلا التعديلين</b> المتورطين (الذي يعرّف الواجهة والذي يُنفّذها). "
				+ "إذا كنت لا تعرف أيهما، ابحث عن الأسماء الظاهرة في رسالة الخطأ.";
	}

	@Override
	public String nombreErrorMetodoAbstractoNoImplementado() {
		return "طريقة واجهة غير منفذة (AbstractMethodError)";
	}

	@Override
	public String errorMetadataAnimacionEnServidor() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "يحاول تعديل تحميل صنف من <b>جانب العميل</b> "
				+ "(<code>AnimationMetadataSection</code>) على <b>خادم مخصص</b>، وهو أمر غير ممكن. "
				+ "غالبًا ما يظهر هذا الخطأ عندما لا يقوم التعديل بفصل الكود بشكل صحيح بين العميل والخادم. "
				+ "قد يكشف وجود <code>ModernFix</code> عن هذه المشكلة، رغم أنه ليس السبب المباشر.</b>";
	}

	@Override
	public String solucionErrorMetadataAnimacionEnServidor() {
		return "• <b>حل سريع:</b> احذف مؤقتًا <code>ModernFix</code> للتأكد من أن الخادم يمكنه البدء. "
				+ "إذا نجح ذلك، فالمشكلة في تعديل آخر يقوم بتحميل أصناف العميل على الخادم.<br>"
				+ "• <b>الحل الدائم:</b> حدّد التعديل المسؤول (ابحث عن تعديلات تحتوي على موارد متحركة أو قوام مخصصة أو مكتبات رسومية) وحدّثه أو احذفه.<br>";
	}

	@Override
	public String nombreErrorMetadataAnimacionEnServidor() {
		return "تم تحميل كلاس عميل على الخادم (AnimationMetadataSection)";
	}

	@Override
	public String errorConfiguracionConnectorCorrupta() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "ملف تهيئة أحد تعديلات <code>Sinytra Connector</code> تالف. "
				+ "غالبًا ما يحدث هذا عندما يمتلئ الملف بحروف فارغة (<code>\\u0000</code>) "
				+ "نتيجة لإغلاق غير متوقع للعبة، أو أخطاء في الكتابة، أو تعارض بين التعديلات.</b>";
	}

	@Override
	public String solucionConfiguracionConnectorCorrupta() {
		return "• انتقل إلى مجلد <code>config/</code> في نسختك من ماينكرافت.<br>"
				+ "• ابحث عن ملفات تهيئة تعديلات connector واحذفها.<br>"
				+ "• أعد تشغيل اللعبة: سيقوم Sinytra Connector بإنشاء ملف تهيئة جديد ونظيف.";
	}

	@Override
	public String nombreErrorConfiguracionConnectorCorrupta() {
		return "تهيئة Sinytra Connector تالفة";
	}

	@Override
	public String errorJarCorruptoConNombre(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "الملف <code>" + nombreJar
				+ "</code> تالف أو ناقص.<br>" + "لا يمكن للنظام قراءة محتواه لأن رأس الملف النهائي لـ ZIP مفقود.<br>"
				+ "غالبًا ما يحدث هذا الخطأ بعد تنزيل متقطع أو فشل في عمل المُشغل.</b>";
	}

	@Override
	public String nombreErrorJarCorruptoConNombre() {
		return "ملف JAR تالف (مع اسم محدد)";
	}

	@Override
	public String solucionJarCorrupto() {
		return "• <b>احذف الملف التالف</b> وقم بتنزيله مرة أخرى من المصدر الرسمي (مثل CurseForge، MinecraftStorage، إلخ).<br>"
				+ "• إذا كنت تستخدم مشغلًا مثل CurseForge أو Technic أو Luna Pixel، ففكر في التحول إلى <b>ATLauncher</b> أو <b>Prism Launcher</b>، "
				+ "اللذين يقومان بالتحقق بشكل أفضل من سلامة الملفات.<br>"
				+ "• تأكد من أن اتصال الإنترنت لديك مستقر أثناء التنزيل.";
	}

	@Override
	public String errorCargaNBTMundoCorruptoConByte(String byteCorrupto) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "تعذر تحميل العالم لأن أحد ملفات NBT الخاصة به تالفة "
				+ "(مثلًا: <code>level.dat</code>, <code>playerdata/*.dat</code>، أو القطع).<br>"
				+ "الخطأ المحدد هو: <code>UTFDataFormatException: مدخل غير سليم حول البايت " + byteCorrupto
				+ "</code>.<br><br>" + "<b style='color:#" + config.obtenerColorAdvertencia() + ";'>"
				+ "⚠️ قبل محاولة أي إصلاح، قم بعمل نسخة احتياطية كاملة من مجلد العالم.</b><br><br>"
				+ "يمكنك محاولة إصلاح الملف التالف باستخدام <b>محرر NBT</b> مثل <a href='https://github.com/tryashtar/nbt-studio'>NBT Studio</a>.<br>"
				+ "إذا كان التلف شديدًا، استخدم <b>محررًا ثنائيًا</b> (مثل HxD) لفحص وتصحيح البايتات غير الصالحة "
				+ "(فقط إذا كنت لديك خبرة في تنسيق NBT).<br>"
				+ "كملاذ أخير، قم باستعادة النسخة الاحتياطية أو استخدم أداة إصلاح العوالم من تعديلات مثل <code>FTB Backup</code>.</b>";
	}

	@Override
	public String solucionErrorCargaNBTMundoCorrupto() {
		return "• <b>قم بعمل نسخة احتياطية كاملة من مجلد العالم</b> قبل محاولة أي إصلاح.<br>"
				+ "• استخدم محرر NBT (مثل NBT Studio) لفتح الملف التالف وإصلاحه.<br>"
				+ "• إذا فشل ذلك، فاحصل على الملف باستخدام محرر ثنائي عند موقع البايت التالف.<br>"
				+ "• إذا لم تكن لديك خبرة، قم باستعادة العالم من نسخة احتياطية حديثة.";
	}

	@Override
	public String nombreErrorCargaNBTMundoCorrupto() {
		return "عالم تالف: خطأ في تحميل بيانات NBT";
	}

	@Override
	public String problema_con_openAL() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>لديك مشكلة في OpenAL. أحيانًا يمكن أن تسببها تعريفات Nouveau، ولكن في بعض الأحيان تكون المشكلة هي أن إصدار OpenAL المضمن مع التطبيق غير متوافق مع الإصدار الموجود في توزيعتك، وتحتاج إلى استخدام الإصدار الخاص بتوزيعتك. هذا شائع بشكل خاص مع توزيعات Red Hat ومع تعديلات الصوت مثل Sound Physics Remastered. راجع هذا الدليل للحصول على مساعدة إضافية: <a href='https://www.reddit.com/r/linux_gaming/comments/15zrzcw/how_to_fix_minecraft_sound_problems_using/' target='_blank'>كيفية إصلاح مشاكل الصوت في ماينكرافت على لينكس</a>.</span>";
	}

	@Override
	public String errorArchivoBloqueadoPorOtroProceso() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "لا يمكن تشغيل الخادم لأن ملفًا من عالمه محجوب بواسطة عملية أخرى.<br>" + "عادةً ما يحدث هذا إذا:<br>"
				+ "• هناك بالفعل نسخة من الخادم قيد التشغيل.<br>"
				+ "• برنامج مكافحة فيروسات أو مستعرض ملفات لديه مجلد العالم مفتوحًا.<br>"
				+ "• العملية السابقة لم تُغلق بشكل صحيح وتركت ملفات محجوبة.</b>";
	}

	@Override
	public String solucionErrorArchivoBloqueadoPorOtroProceso() {
		return "• <b>أغلق جميع نسخ الخادم</b> (بما في ذلك العمليات في الخلفية مثل javaw.exe).<br>"
				+ "• إذا كنت تستخدم لوحة استضافة (مثل Multicraft)، أعد تشغيل الخادم تمامًا من خلال اللوحة.<br>"
				+ "• <b>عطّل مؤقتًا برنامج مكافحة الفيروسات</b> إذا شككت في أنه يحجب الملفات.<br>"
				+ "• على الأنظمة المحلية، أغلق أي نافذة مستعرض ملفات تعرض مجلد العالم.<br>"
				+ "• إذا استمرت المشكلة، احذف يدويًا ملف <code>session.lock</code> داخل مجلد العالم (فقط إذا كنت متأكدًا من عدم وجود خادم آخر يعمل).";
	}

	@Override
	public String nombreErrorArchivoBloqueadoPorOtroProceso() {
		return "ملف العالم محجوب بواسطة عملية أخرى";
	}

	@Override
	public String errorClaseFinalExtendida(String claseHija, String clasePadreFinal) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "حاول التعديل توسيع الصنف <code>"
				+ clasePadreFinal + "</code>، " + "لكن هذا الصنف أصبح الآن <b>نهائيًا</b> ولا يمكن الوراثة منه.<br>"
				+ "الصنف المسبب للمشكلة هو: <code>" + claseHija + "</code>.<br><br>"
				+ "يحدث هذا عادة عندما يكون التعديل مُجمَّع لإصدار سابق من ماينكرافت أو تعديل أساسي آخر "
				+ "قد قام بوضع وسم <code>final</code> على بعض الأصناف في الإصدارات الحديثة.</b>";
	}

	@Override
	public String solucionErrorClaseFinalExtendida() {
		return "• <b>حدّث جميع التعديلات المتورطة</b>، خاصة تلك التي قد تكون مرتبطة بالتعديل الأساسي المذكور.<br>"
				+ "• إذا استمرت المشكلة، ابحث عن إصدار من التعديل يتوافق مع إصدار ماينكرافت الحالي واعتمادياته.<br>"
				+ "• في بعض الحالات، قد يساعد حذف مؤقت للتعديل الذي يحتوي الصنف الفرعي في تأكيد السبب.";
	}

	@Override
	public String nombreErrorClaseFinalExtendida() {
		return "محاولة وراثة صنف نهائي";
	}

	@Override
	public String errorRubidiumObsoletoConIris() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "أنت تستخدم <b>Rubidium</b> (نسخة منسوخة قديمة من Sodium لنظام Forge) مع <b>Iris أو Oculus</b>.<br>"
				+ "في الإصدارات الحديثة من ماينكرافت (1.19.2 فما فوق)، "
				+ "لم يواصل Rubidium مواكبة Sodium، وظهرت مشكلات في التبعيات.<br><br>"
				+ "قد يحدث هذا الخطأ أيضًا بسبب تعارض بين تعديلات الأداء (Sodium، Rubidium، Embeddium، Bedium، Xeonium، إلخ) أو Iris Shaders وتعديل آخر.</b>";
	}

	@Override
	public String solucionRubidiumObsoletoConIris() {
		return "• <b>احذف Rubidium</b> من مجلد <code>mods</code> الخاص بك.<br>"
				+ "• <b>ثبّت <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a></b>, "
				+ "النسخة المطورة والمضمنة من Sodium لنظام Forge والتي تدعم Iris/Oculus في 1.20+.<br>"
				+ "• تأكد من عدم تثبيت أكثر من نسخة من Sodium في نفس الوقت (مثل: Rubidium + Embeddium).<br>"
				+ "• إذا كنت تستخدم Oculus بدلًا من Iris، تحقق من أنه متوافق مع إصدار Forge وEmbeddium لديك.";
	}

	@Override
	public String nombreErrorRubidiumObsoletoConIris() {
		return "Rubidium قديم مع Iris/Oculus (OptionInstance هو نهائي)";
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
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "عنصر الكتلة <code>" + nombreBlockItem
				+ "</code> يشير إلى كتلة فارغة.<br>"
				+ "يحدث هذا الخطأ عادة في <b>إضافات Create</b> (مثل <code>dndecor</code>, <code>createdeco</code>) "
				+ "عندما تكون هناك تعارضات مع <code>Amendments</code>، <code>Moonshine</code>، أو عند تهيئة الكتل بشكل خاطئ.<br>"
				+ "<b>ملاحظة:</b> هذا ليس خطأ من <code>Amendments</code> مباشرة، بل هو عرضة لمشكلة أعمق في تحميل السجلات.</b>";
	}

	@Override
	public String solucionErrorBlockItemNuloCreate() {
		return "• <b>حدّث جميع التعديلات المرتبطة:</b> Create و Ammendments و Moonshine وأي إضافة (خاصةً <code>dndecor</code> و <code>createdeco</code>).<br>"
				+ "• إذا استمرت المشكلة، <b>احذف مؤقتًا إضافات Create</b> واحدة تلو الأخرى لتحديد المسبب.<br>"
				+ "• تأكد من أن <b>Amendments و Moonshine متوافقان</b> مع إصدارك من Create و Forge.<br>"
				+ "• ابحث عن إصدارات تجريبية أو نسخ معدلة حديثة من الإضافات المعيبة.";
	}

	@Override
	public String nombreErrorBlockItemNuloCreate() {
		return "عنصر كتلة فارغ في إضافة Create";
	}

	@Override
	public String modIncompatibleConCargadorActivo(List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorAdvertencia()).append(";'>")
				.append("تم العثور على تعديلات لا تنتمي إلى أي منصة نشطة (Forge، Fabric، إلخ):<ul>");
		for (String mod : mods) {
			sb.append("<li><code>").append(mod).append("</code></li>");
		}
		sb.append("</ul>يحدث هذا عادة عندما:<br>").append("• يتم مزج تعديلات <b>Fabric و Forge</b> في نفس المجلد.<br>")
				.append("• يتم تثبيت تعديل لإصدار غير متوافق من ماينكرافت.<br>")
				.append("• التعديل تالف أو ليس ملف JAR صالحًا.</b>");
		return sb.toString();
	}

	@Override
	public String solucionModIncompatibleConCargadorActivo() {
		return "• <b>تحقق من أن جميع التعديلات مخصصة لنفس المنصة</b> (Forge <b>أو</b> Fabric، وليس كليهما).<br>"
				+ "• استخدم <b>هيكل التعديلات</b> لتحديد المنصة التي يكتشفها كل ملف.<br>"
				+ "• احذف أي تعديل لا تتعرف عليه أو يكون لمنصة مختلفة.<br>"
				+ "• إذا كنت تستخدم مشغلًا مثل CurseForge أو Prism، فتأكد من ضبط الملف الشخصي بشكل صحيح.";
	}

	@Override
	public String nombreModIncompatibleConCargadorActivo() {
		return "تعديل غير متوافق مع المحمل النشط";
	}

	@Override
	public String errorCreacionModeloFallida(String modid, String nombreModelo) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "تعذر إنشاء النموذج <code>" + modid + ":"
				+ nombreModelo + "</code>.<br>" + "هذا يشير إلى أن التعديل <code>" + modid
				+ "</code> يحتوي على موارد تالفة أو ناقصة " + "أو غير متوافقة مع إصدار ماينكرافت الخاص بك.</b>";
	}

	@Override
	public String solucionErrorCreacionModeloFallida() {
		return "• <b>حدّث التعديل</b> إلى أحدث إصدار متوافق مع بيئة اللعب الخاصة بك.<br>"
				+ "• إذا كنت تستخدم إصدارًا تجريبيًا أو معدلًا، فعد إلى الإصدار الرسمي.<br>"
				+ "• تأكد من أن ملف JAR ليس تالفًا (أعد تثبيته).<br>"
				+ "• إذا استمرت المشكلة، قم بالإبلاغ عن الخطأ لمطوّر التعديل مع تضمين هذا السجل.";
	}

	@Override
	public String nombreErrorCreacionModeloFallida() {
		return "فشل في إنشاء نموذج المورد";
	}

	@Override
	public String conflictoMoonlightIceberg() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "تم اكتشاف تعارض حرج بين التعديلات <code>Moonlight</code> و <code>Iceberg</code>.<br>"
				+ "كلاهما يحاول تسجيل أنظمة إعادة تحميل الموارد بشكل غير متوافق، "
				+ "مما يؤدي إلى فشل في OpenGL بسبب عدم وجود سياق رسومي صالح.<br>"
				+ "هذه المشكلة شائعة عند استخدام إصدارات من Forge تتضمن محولات لتعديلات Fabric.</b>";
	}

	@Override
	public String solucionConflictoMoonlightIceberg() {
		return "• <b>حدّث كلا التعديلين</b> إلى أحدث إصداراتهما المتوافقة مع إصدار Forge الخاص بك.<br>"
				+ "• إذا استمرت المشكلة، <b>احذف مؤقتًا Iceberg</b>، لأن Moonlight غالبًا ما يكون تبعية أساسية للعديد من التعديلات الأخرى.<br>"
				+ "• تأكد من عدم وجود نسخ مكررة أو مختلطة من Forge/Fabric لهذه التعديلات.<br>"
				+ "• تحقق مما إذا كان أي تعديل آخر (مثل Supplementaries أو Citadel) يتضمن بالفعل وظائف Iceberg داخليًا.";
	}

	@Override
	public String nombreConflictoMoonlightIceberg() {
		return "تعارض حرج: Moonlight مقابل Iceberg (فشل OpenGL - لا يوجد سياق)";
	}

	@Override
	public String instantanea() {
		return "لقطة";
	}

	@Override
	public Object desdeUltimaInstantanea() {
		return "من آخر لقطة";
	}

	@Override
	public String seleccionarUnArchivo() {
		return "اختر ملفًا";
	}

	@Override
	public String instantaneaCreadaCorrectamente() {
		return "تم إنشاء اللقطة بنجاح";
	}

	@Override
	public String errorCreandoInstantanea() {
		return "خطأ أثناء إنشاء اللقطة";
	}

	@Override
	public String consejo() {
		return "نصيحة";
	}

	@Override
	public String resultadoMuestra() {
		return "عرض النتيجة";
	}

	@Override
	public String historaDeModsDesc() {
		return "<html>" + "<body style='font-family: sans-serif; font-size: 12px;'>"
				+ "  <b>نصيحة:</b> اختر ملفين من السجل للمقارنة بين قائمة التعديلات. "
				+ "  يُظهر الناتج العناصر <span style='color:%s;'>المضافة (+)</span> و"
				+ "  <span style='color:%s;'>المحذوفة (&#8722;)</span> استنادًا إلى أسماء موحّدة. "
				+ "  استخدم زر 'لقطة' لإنشاء نسخة من ملف موجود بامتداد .instantanea." + "</body>" + "</html>";
	}

	@Override
	public String texto_de_boton_compartir_markdown() {
		return "الحصول على روابط السجلات كنص Markdown بدون تقرير";
	}

	@Override
	public String titulo_configuracion() {
		return "الإعدادات";
	}

	@Override
	public String columna_url() {
		return "الرابط";
	}

	@Override
	public String error_inesperado_al_compartir() {
		return "حدث خطأ غير متوقع أثناء المشاركة.";
	}

	@Override
	public String error_inesperado_al_generar_enlaces() {
		return "حدث خطأ غير متوقع أثناء إنشاء الروابط.";
	}

	@Override
	public String error_inesperado_al_procesar_boton() {
		return "حدث خطأ غير متوقع أثناء معالجة الزر.";
	}

	@Override
	public String sin_archivo_para_abrir() {
		return "لا يوجد ملف مرتبط للفتح.";
	}

	@Override
	public String archivo_no_existe_prefijo() {
		return "الملف غير موجود:\n";
	}

	@Override
	public String no_se_pudo_editar_se_copia_ruta() {
		return "تعذر فتح الملف في المحرر.\nسيتم نسخ المسار إلى الحافظة.";
	}

	@Override
	public String no_se_pudo_abrir_se_copia_ruta() {
		return "تعذر فتح الملف؛ تم نسخ المسار إلى الحافظة.";
	}

	@Override
	public String escritorio_no_soportado_se_copia_ruta() {
		return "سطح المكتب غير مدعوم؛ تم نسخ المسار إلى الحافظة.";
	}

	@Override
	public String limite_de_solicitudes() {
		return "تواجه حدًا على عدد الطلبات. حاول استخدام موقع تسجيل آخر أو واجهة برمجة تطبيقات (API) أخرى للتسجيل.";
	}

	@Override
	public String texto_de_boton_compartir_enlace() {
		return "مشاركة الرابط";
	}

	@Override
	public String infoDeTrazos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "إصلاح أجزاء قمم الجذوع هي الأولوية القصوى. "
				+ "التنسيق هو المستوى، السطر. " + "جميع السجلات لها نظام ترقيم. " + Verificaciones.nl_html
				+ "بشكل عام، تحتاج إلى البحث في المستويات الأدنى في جميع السجلات؛ فالمسارات ذات المستويات العالية تكون غالبًا إيجابيات زائفة. "
				+ "من المهم استخدام مهارتك في فهم وحدة التحكم، لأن تحليل المسارات ليس دقيقًا تمامًا عند وجود العديد من المسارات."
				+ "</b>";
	}

	// --- أداة بحث كاناري للطلب (Warrant Canary) ---
	/**
	 * نص الزر الخاص بأداة بحث كاناري للطلب. مثال: "أداة بحث كاناري للطلب"
	 */
	@Override
	public String buscador_canario_de_orden_label() {
		return "مُبحِث كاناري للطلب";
	}

	/**
	 * الرسالة المعروضة في مربع الحوار لإعلام أن الميزة ستكون متاحة قريبًا.
	 */
	@Override
	public String buscador_canario_de_orden_mensaje_proximamente() {
		return "ستصبح هذه الميزة متاحة قريبًا.";
	}

	/**
	 * عنوان مربع الحوار الذي يُعلم بتوفر أداة بحث كاناري للطلب في المستقبل.
	 */
	@Override
	public String buscador_canario_de_orden_titulo_proximamente() {
		return "قريبًا";
	}

	@Override
	public String nombre_de_mods_incompatibles_crash_assistant() {
		return "التعديلات غير المتوافقة مع Crash Assistant (خطأ)";
	}

	@Override
	public String nombre_de_modpack_incompatible_crash_assistant() {
		return "حزمة تعديلات غير متوافقة مع CrashAssistant";
	}

	@Override
	public String advertenciaCrashAssistantModpackIncompatibleFalso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يحتوي Crash Assistant على قائمة بتعديلات يقول إنها غير متوافقة، لكن ليس لدينا أدلة على ذلك، والخطأ باللغة الإنجليزية فقط. إذا أردت اللعب باستخدام هذه التعديلات، يمكنك تحرير الملف <code>config/crash_assistant/config.toml</code> وتغيير <code>enabled = true</code> في القسم [compatibility] إلى <code>enabled = false</code>.</b>";
	}

	@Override
	public String advertenciaCrashAssistantModsIncompatibles() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يمكن لـ Crash Assistant أن يُصنّف التعديلات على أنها غير متوافقة، لكن في بعض الأحيان يكون هذا التصنيف خاطئًا، والرسالة باللغة الإنجليزية فقط. إذا أردت استخدام هذه التعديلات، يمكنك تحرير الملف <code>config/crash_assistant/problematic_mods_config.json</code> وتغيير قيمة <code>should_crash_on_startup</code> من <code>true</code> إلى <code>false</code>.</b>";
	}

	@Override
	public String errorDependenciaSimple(String modId, String dependencia, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "خطأ: التعديل '" + modId
				+ "' يتطلب التعديل '" + dependencia + "'. حاليًا، " + actual + "." + "</span>";
	}

	@Override
	public String errorDependenciaNoInstalada(String modId, String dependencia, String requerido) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "خطأ: التعديل '" + modId
				+ "' يتطلب الإصدار '" + requerido + "' أو أحدث من '" + dependencia + "'، لكن التعديل غير مثبت."
				+ "</span>";
	}

	// في كلاس MonitorDePID.idioma (إضافة هذه الطريقة)
	public String errorSuperbWarfareIncompatible(String modId, String dependencia, String versionActual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "خطأ: التعديل '" + modId
				+ "' غير متوافق مع الإصدار الحالي من '" + dependencia + "'. "
				+ "يجب عليك حذف التعديل 'Iris/Oculus & GeckoLib Compat' لأنه غير متوافق مع Superb Warfare ولا يعمل مع أحدث إصدار من GeckoLib. "
				+ "الإصدار الحالي: " + versionActual + "</span>";
	}

	public String fallo_ejecucion_tarea_descripcion(String clase) {
		return "خطأ: تعذر تنفيذ المهمة للصنف '" + clase + "'. "
				+ "هذا الخطأ شائع مع التعديلات التي لا تكون متوافقة فيما بينها أو التي لديها تعارضات مع تعديلات أخرى مثبتة.";
	}

	public String nombre_fallos_ejecucion_tareas() {
		return "فشل تنفيذ المهام";
	}

	public String recomendacion_fallos_ejecucion() {
		return "يحدث هذا النوع من الأخطاء عادةً بسبب التعارضات بين التعديلات. "
				+ "وهو شائع بشكل خاص مع التعديلات التي لا تعمل بشكل صحيح مع ConnectorMod.";
	}

	public String info_clase_problematica() {
		return "الصنف المسبب للمشكلة:";
	}

	public String ver_en_log() {
		return "عرض في السجل";
	}

	public String no_se_encontraron_clases_problema() {
		return "لم يتم العثور على أصناف محددة تعاني من مشاكل في التنفيذ.";
	}

	@Override
	public String errorConflictoOptiFineEMF() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض حرج بين OptiFine وEntity Model Features (EMF). "
				+ "هذان التعديلان غير متوافقين ويؤديان إلى فشل في الإدخال يمنع بدء اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEMF() {
		return "تعارض بين OptiFine وEntity Model Features";
	}

	@Override
	public String pasoConflictoOptiFineEMF() {
		return "أزل إما OptiFine أو Entity Model Features، لأنهما غير متوافقين مع بعضهما البعض.";
	}

	@Override
	public String errorConflictoOptiFineFusion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تم اكتشاف تعارض حرج بين OptiFine وFusion. "
				+ "هذان التعديلان غير متوافقين ويؤديان إلى فشل في الإدخال يمنع بدء اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineFusion() {
		return "تعارض بين OptiFine وFusion";
	}

	@Override
	public String pasoConflictoOptiFineFusion() {
		return "أزل إما OptiFine أو Fusion، لأنهما غير متوافقين مع بعضهما البعض.";
	}

	@Override
	public String errorConflictoFlywheelSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يحتاج Flywheel (مطلوب من قبل Create) إلى Sodium 0.6.0-beta.2 أو أحدث. إصدار Rubidium هو 0.5.3. "
				+ "فكر في استخدام <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> كبديل."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFlywheelSodium() {
		return "تعارض Flywheel وإصدار Sodium";
	}

	@Override
	public String pasoConflictoFlywheelSodium() {
		return "حدّث Sodium إلى إصدار 0.6.0-beta.2 أو أحدث، أو قم بتثبيت <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> كبديل متوافق.";
	}

	@Override
	public String errorConflictoOptiFineEpicFight() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض حرج بين OptiFine وEpic Fight. "
				+ "هذان التعديلان غير متوافقين ويؤديان إلى فشل في الإدخال يمنع بدء اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEpicFight() {
		return "تعارض بين OptiFine وEpic Fight";
	}

	@Override
	public String pasoConflictoOptiFineEpicFight() {
		return "أزل إما OptiFine أو Epic Fight، لأنهما غير متوافقين مع بعضهما البعض.";
	}

	@Override
	public String errorConflictoOptiFineRubidium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تم اكتشاف تعارض حرج بين OptiFine و Rubidium. "
				+ "هذه الوحدات غير متوافقة وتسبب فشلاً في الحقن يمنع تشغيل اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineRubidium() {
		return "التعارض بين OptiFine و Rubidium";
	}

	@Override
	public String pasoConflictoOptiFineRubidium() {
		return "قم بإزالة OptiFine أو Rubidium، لأنهما غير متوافقين مع بعضهما.";
	}

	@Override
	public String errorFreeCamServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يحاول FreeCam التحميل على خادم مخصص، لكنه متوافق فقط مع العميل. "
				+ "أزل FreeCam من الخادم أو تأكد من أنه مثبت فقط على العميل." + "</b>";
	}

	@Override
	public String nombreDeErrorFreeCamServidor() {
		return "FreeCam على خادم مخصص";
	}

	@Override
	public String pasoErrorFreeCamServidor() {
		return "أزل FreeCam من الخادم المخصص، لأنه يجب تثبيته فقط على العميل.";
	}

	@Override
	public String errorEntityTextureFeaturesServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Entity Texture Features (ETF) يحاول التحميل على خادم مخصص، لكنه متوافق فقط مع العميل. "
				+ "أزل ETF من الخادم أو تأكد من أنه مثبت فقط على العميل." + "</b>";
	}

	@Override
	public String nombreDeErrorEntityTextureFeaturesServidor() {
		return "Entity Texture Features على خادم مخصص";
	}

	@Override
	public String pasoErrorEntityTextureFeaturesServidor() {
		return "أزل Entity Texture Features من الخادم المخصص، لأنه يجب تثبيته فقط على العميل.";
	}

	@Override
	public String errorEULANoAceptado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يجب قبول EULA الخاص بـ Minecraft لتشغيل الخادم. "
				+ "قم بتحرير ملف eula.txt وغيّر 'eula=false' إلى 'eula=true'." + "</b>";
	}

	@Override
	public String nombreDeErrorEULANoAceptado() {
		return "EULA الخاص بـ Minecraft غير مقبول";
	}

	@Override
	public String pasoErrorEULANoAceptado() {
		return "قم بتحرير ملف eula.txt في مجلد الخادم وغيّر 'eula=false' إلى 'eula=true'.";
	}

	@Override
	public String errorOptiFineServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OptiFine يحاول التحميل على خادم مخصص، لكنه متوافق فقط مع العميل. "
				+ "أزل OptiFine من الخادم أو تأكد من أنه مثبت فقط على العميل." + "</b>";
	}

	@Override
	public String nombreDeErrorOptiFineServidor() {
		return "OptiFine على خادم مخصص";
	}

	@Override
	public String pasoErrorOptiFineServidor() {
		return "أزل OptiFine من الخادم المخصص، إذ يجب تثبيته فقط على العميل. غالبًا ما ينتج هذا المشكل أيضًا عن تثبيت إصدار من OptiFine غير متوافق مع إصدار ماينكرافت، أو عن تعارض بين OptiFine وإضافة أخرى.";
	}

	@Override
	public String errorIronSpellbooksVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم تمييز Iron's Spellbooks بشكل خاطئ على أنه مخصص لـ 1.20.1 لكنه يستخدم طرق 1.21.1. "
				+ "المود يحاول استخدام ResourceLocation.fromNamespaceAndPath، وهو غير موجود في 1.20.1." + "</b>";
	}

	@Override
	public String nombreDeErrorIronSpellbooksVersion() {
		return "خطأ في إصدار Iron's Spellbooks";
	}

	@Override
	public String pasoErrorIronSpellbooksVersion() {
		return "تأكد من استخدامك للإصدار الصحيح من Iron's Spellbooks المتوافق مع إصدار ماينكرافت الخاص بك.";
	}

	@Override
	public String errorConflictoOptiFineEmbeddium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض حرج بين OptiFine و Embeddium. "
				+ "هذه الوحدات غير متوافقة وتسبب فشلاً في الحقن يمنع تشغيل اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEmbeddium() {
		return "التعارض بين OptiFine و Embeddium";
	}

	@Override
	public String pasoConflictoOptiFineEmbeddium() {
		return "قم بإزالة OptiFine أو Embeddium، لأنهما غير متوافقين مع بعضهما.";
	}

	@Override
	public String noPuedeAnalizarJSON() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>هذا شائع مع وحدات تعديل توليد العالم المتعارضة، خاصةً Terralinth وAmplifiedNether وNullscape وIncendium وغيرها من وحدات تعديل توليد العالم. قد تحتاج أيضًا إلى تثبيت وحدة تعديل مفقودة.</span>";
	}

	@Override
	public String errorControllableServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Controllable يحاول التحميل على خادم مخصص، لكنه متوافق فقط مع العميل. "
				+ "أزل Controllable من الخادم أو تأكد من أنه مثبت فقط على العميل." + "</b>";
	}

	@Override
	public String nombreDeErrorControllableServidor() {
		return "Controllable على خادم مخصص";
	}

	@Override
	public String pasoErrorControllableServidor() {
		return "أزل Controllable من الخادم المخصص، لأنه يجب تثبيته فقط على العميل.";
	}

	@Override
	public String errorSupplementariesCargaServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "ي causing Supplementaries خطأً يمنع تحميل الخادم. "
				+ "يواجه المود مشاكل في تسجيل سلوكيات النار تؤدي إلى فشل أثناء تحميل حزم البيانات (datapacks)."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorSupplementariesCargaServidor() {
		return "Supplementaries يمنع تحميل الخادم";
	}

	@Override
	public String pasoErrorSupplementariesCargaServidor() {
		return "حاول تحديث Supplementaries إلى أحدث إصدار أو قم بتعطيله مؤقتًا للسماح بتحميل الخادم.";
	}

	@Override
	public String errorGroovyModloaderModuloFaltante() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "واجه Groovy Modloader (GML) مشكلة بسبب وحدات Jackson المفقودة. "
				+ "قد يسبب بعض الوحدات مثل Valkyrien Skies هذا الخطأ لعدم تضمين جميع التبعيات المطلوبة." + "</b>";
	}

	@Override
	public String nombreDeErrorGroovyModloaderModuloFaltante() {
		return "وحدة Jackson مفقودة في Groovy Modloader";
	}

	@Override
	public String pasoErrorGroovyModloaderModuloFaltante() {
		return "قم بإزالة Groovy Modloader والوحدات المرتبطة مثل Valkyrien Skies التي قد تسبب تعارضات في التبعيات.";
	}

	@Override
	public String errorEveryCompatNombreInvalido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Every Compat وجد اسم كتلة خشب غير صالح. "
				+ "عادةً ما يعاني Every Compat من مشاكل كثيرة. لا تستخدمه!" + "</b>";
	}

	@Override
	public String nombreDeErrorEveryCompatNombreInvalido() {
		return "اسم غير صالح في Every Compat";
	}

	@Override
	public String pasoErrorEveryCompatNombreInvalido() {
		return "تحقق من حزم الموارد أو الوحدات التي تستخدم Every Compat، فقد تحتوي على أسماء كتل غير صالحة.";
	}

	@Override
	public String errorCodigo1073741819() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف رمز خطأ (-1073741819) قد يكون ناتجًا عن طبقات العرض (overlays) مثل GameCaster من Razer أو Discord أو OBS Studio أو مشاكل في تعريفات NVIDIA."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCodigo1073741819() {
		return "رمز الخطأ -1073741819";
	}

	@Override
	public String pasoErrorCodigo1073741819() {
		return "حاول تعطيل طبقات العرض مثل GameCaster أو Discord أو OBS Studio، وتأكد من أن تعريفات NVIDIA الخاصة بك محدثة.";
	}

	@Override
	public String errorImmersiveTooltipsSinDependencia() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Immersive Tooltips يتطلب Immersive Messages ك(dependencia) لكنه غير مثبت. "
				+ "قم بتثبيت Immersive Messages لكي يعمل Immersive Tooltips بشكل صحيح." + "</b>";
	}

	@Override
	public String nombreDeErrorImmersiveTooltipsSinDependencia() {
		return "Immersive Tooltips بدون dependencia";
	}

	@Override
	public String pasoErrorImmersiveTooltipsSinDependencia() {
		return "قم بتثبيت Immersive Messages، لأنه dependencia ضرورية لـ Immersive Tooltips.";
	}

	@Override
	public String errorMedievalOriginsCast() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Medieval Origins tiene un problema de compatibilidad con Apoli Mod donde ItemStack no puede ser casteado a EntityLinkedItemStack. "
				+ "Esto es común en versiones superiores a 6.6.0. Considera usar una versión anterior o cambiar entre versiones de Fabric y Forge."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorMedievalOriginsCast() {
		return "خطأ في الصب في أصول العصور الوسطى";
	}

	@Override
	public String pasoErrorMedievalOriginsCast() {
		return "Usa una versión de Medieval Origins 6.6.0 o anterior, o intenta cambiar entre versiones de Fabric y Forge del mod.";
	}

	@Override
	public String errorReignOfNetherMusicManager() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يسبب Reign of Nether خطأً مع Registry Object غير موجود في MusicManager. "
				+ "يرتبط هذا المشكل بمixin الخاص بـ MusicManager من Reign of Nether." + "</b>";
	}

	@Override
	public String nombreDeErrorReignOfNetherMusicManager() {
		return "خطأ MusicManager في Reign of Nether";
	}

	@Override
	public String pasoErrorReignOfNetherMusicManager() {
		return "حاول تحديث Reign of Nether أو إزالته مؤقتًا لحل هذا الخطأ.";
	}

	@Override
	public String errorYesSteveModelLinux() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يدعم YesSteveModel خادم YSM فقط على Linux أو Android. "
				+ "تم إصلاح هذه المشكلة في الإصدارات الأحدث منذ 23 نوفمبر 2025 على Modrinth." + "</b>";
	}

	@Override
	public String nombreDeErrorYesSteveModelLinux() {
		return "YesSteveModel غير متوافق مع Linux";
	}

	@Override
	public String pasoErrorYesSteveModelLinux() {
		return "قم بتحديث YesSteveModel إلى إصدار أحدث من Modrinth، حيث تم إصلاح المشكلة بعد 23 نوفمبر.";
	}

	@Override
	public String errorConflictoMovingElevatorsOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض حرج بين Moving Elevators و OptiFine. "
				+ "هذه الوحدات غير متوافقة وتسبب فشلاً في الحقن يمنع تشغيل اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoMovingElevatorsOptiFine() {
		return "التعارض بين Moving Elevators و OptiFine";
	}

	@Override
	public String pasoConflictoMovingElevatorsOptiFine() {
		return "قم بإزالة OptiFine أو Moving Elevators، لأنهما غير متوافقين مع بعضهما.";
	}

	@Override
	public String errorConflictoFabricAPIOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض حرج بين Fabric API (fabric-resource-loader-v0) و OptiFine. "
				+ "هذه الوحدات غير متوافقة وتسبب فشلاً في الحقن يمنع تشغيل اللعبة." + "</b>";
	}

	@Override
	public String nombreDeConflictoFabricAPIOptiFine() {
		return "التعارض بين Fabric API و OptiFine";
	}

	@Override
	public String pasoConflictoFabricAPIOptiFine() {
		return "قم بإزالة OptiFine أو حدّث Fabric API إلى إصدار متوافق.";
	}

	@Override
	public String errorModLauncherTransformationService(String claseProveedor) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يحتوي أحد الوحدات على ITransformationService معطوب لا يمكن إنشاؤه: " + claseProveedor + ". "
				+ "يجب إزالة هذا المود لتمكين تحميل اللعبة." + "</b>";
	}

	@Override
	public String nombreDeErrorModLauncherTransformationService() {
		return "ITransformationService معطوب";
	}

	@Override
	public String pasoErrorModLauncherTransformationService(String claseProveedor) {
		return "أزل المود الذي يحتوي على الصنف " + claseProveedor + "، لأنه يحتوي على ITransformationService معطوب.";
	}

	@Override
	public String errorVersionInvalidaMod(String version) {
		return "<span style='color:#" + config.obtenerColorError() + "'>يحتوي أحد الوحدات على مواصفات إصدار غير صالحة. "
				+ "يجب أن يكون الإصدار محاطًا بأقواس مربعة. "
				+ "يمكنك استخدام أداة grep/greprf من اللوحة الجانبية بالبحث عن الإصدار </span>" + version
				+ "<span style='color:#" + config.obtenerColorError() + "'> لتحديد الوحدة التي بها المشكلة.</span>";
	}

	@Override
	public String nombreDeErrorVersionInvalidaMod() {
		return "إصدار غير صالح في الوحدة";
	}

	@Override
	public String pasoErrorVersionInvalidaMod() {
		return "استخدم أداة grep/greprf من اللوحة الجانبية للبحث عن الإصدار المشكل وتحديد الوحدة التي تحتويه.";
	}

	@Override
	public String errorStackSmashingDetected() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ stack smashing أدى إلى إنهاء العملية. "
				+ "قد يكون هذا ناتجًا عن مشاكل في Early Window في Forge/NeoForge/PillowMC أو مع LWJGL 3.2.2 والإصدارات الأحدث."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorStackSmashingDetected() {
		return "تم اكتشاف Stack Smashing";
	}

	@Override
	public String pasoErrorStackSmashingDetected() {
		return "تحقق من إعدادات Early Window وفكّر في استخدام إصدار مختلف من LWJGL أو مراجعة الوحدات المرتبطة بالنوافذ المبكرة.";
	}

	@Override
	public String errorVersionClaseGregTechEasyCore() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GregTechEasyCore مخصص لـ modpack معين فقط ولا يجب استخدامه في تثبيتات عامة، لأنه يسبب مشكلة."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorVersionClaseGregTechEasyCore() {
		return "GregTechEasyCore بإصدار Java غير متوافق";
	}

	@Override
	public String pasoErrorVersionClaseGregTechEasyCore() {
		return "قم بإزالة GregTechEasyCore، لأنه مخصص لـ modpack معين فقط وغير متوافق مع تثبيتك العامة.";
	}

	@Override
	public String errorConflictoMoniLabsConnectorExtras() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض بين MoniLabs و Connector Extras متعلق بتعديلات KubeJS. "
				+ "هذه الوحدات غير متوافقة في تعديلاتها لـ KubeJS." + "</b>";
	}

	@Override
	public String nombreDeConflictoMoniLabsConnectorExtras() {
		return "تعارض بين MoniLabs و Connector Extras";
	}

	@Override
	public String pasoConflictoMoniLabsConnectorExtras() {
		return "حاول إزالة أحد الوحدات (MoniLabs أو Connector Extras) لأن لديهما تعارضات في تعديلات KubeJS.";
	}

	@Override
	public String errorCompatibilidadIrisDH() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "يتطلب Iris وجود Distant Horizons [2.0.4] أو DH API إصدار [1.1.0] أو أحدث. "
				+ "راجع دليل التوافق على https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e لحل المشكلة."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCompatibilidadIrisDH() {
		return "توافق Iris و Distant Horizons";
	}

	@Override
	public String pasoErrorCompatibilidadIrisDH() {
		return "راجع دليل التوافق على https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e وقم بتحديث Iris و Distant Horizons إلى إصدارات متوافقة.";
	}

	@Override
	public String errorConflictoChunkyDistantHorizons() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "حدث تعارض في تهيئة Chunky وDistant Horizons: حاول Distant Horizons استخدام Chunky قبل تحميله." + "</b>";
	}

	@Override
	public String nombreDeConflictoChunkyDistantHorizons() {
		return "تعارض تهيئة Chunky وDistant Horizons";
	}

	@Override
	public String pasoConflictoChunkyDistantHorizons() {
		return "حدّث Chunky وDistant Horizons إلى إصدارات متوافقة، أو تحقق من توافق ترتيب التحميل، أو أزل أحدهما.";
	}

	@Override
	public String faltar_de_clases_minecraft() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات (classes) مفقودة من Minecraft. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>لديك وحدات لversions أخرى من اللعبة. يمكنك استخدام <a href='https://wagyourtail.xyz/Projects/MinecraftMappingViewer' target='_blank'>MinecraftMappingViewer</a> للتحقق مما إذا كانت الفئة موجودة في إصدارك.</li>"
				+ "<li>لديك تثبيت تالف لـ Minecraft (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها من مشغّلات modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "<li>لديك coremod تالف (إذا فشل coremod، فقد يمنع تحميل الفئة).</li>" + "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_dangerzone() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من DangerZone. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>لديك وحدات لversions أخرى من اللعبة.</li>" + "<li>لديك coremods تالفة.</li>"
				+ "<li>لديك مشغّل أو تثبيت تالف.</li>" + "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_featurecreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من FeatureCreep. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>لديك وحدات لإصدارات مختلفة من FeatureCreep (مثال: ESR مقابل Nightly أو v4 مقابل v12).</li>"
				+ "<li>يمكنك تثبيت FeatureCreep من CurseForge أو MinecraftStorage.</li>" + "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_modlauncher() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من ModLauncher. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>وحداتك مخصصة لbuild مختلف من MinecraftForge أو PillowMC أو NeoForge (يُستخدم ModLauncher مع هذه المحملات).</li>"
				+ "<li>هناك العديد من تحديثات محملات الوحدات لكل إصدار من Minecraft.</li>"
				+ "<li>لديك تثبيت تالف للمشغل (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_minecraftforge() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من Minecraft Forge. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>وحداتك مخصصة لbuild مختلف من MinecraftForge.</li>"
				+ "<li>هناك العديد من تحديثات محملات الوحدات لكل إصدار من Minecraft.</li>"
				+ "<li>لديك تثبيت تالف (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_neoforged() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من NeoForge. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>وحداتك مخصصة لbuild مختلف من NeoForge.</li>"
				+ "<li>هناك العديد من تحديثات محملات الوحدات لكل إصدار من Minecraft.</li>"
				+ "<li>لديك تثبيت تالف (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_fabricloader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من Fabric Loader. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>وحداتك مخصصة لbuild مختلف من Fabric Loader.</li>"
				+ "<li>هناك العديد من تحديثات محملات الوحدات لكل إصدار من Minecraft.</li>"
				+ "<li>لديك تثبيت تالف (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "<li>العديد من الوحدات تتطلب Fabric API. الرجاء تثبيت Fabric API إذا لزم الأمر.</li>" + "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String faltar_de_clases_pillowmc() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لديك فئات مفقودة من PillowMC. الأسباب المحتملة:</b>" + "<ul>"
				+ "<li>وحداتك مخصصة لbuild مختلف من PillowMC.</li>"
				+ "<li>هناك العديد من تحديثات محملات الوحدات لكل إصدار من Minecraft.</li>"
				+ "<li>لديك تثبيت تالف (شائع مع تطبيق CurseForge وModrinthApp/Theseus/Astralrinth وغيرها). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>شاهد البرنامج التعليمي</a> لحل مشاكل CurseForge.</li>"
				+ "</ul>"
				+ "<p>ملاحظة: يمكنك استخدام أداة <b>grepr/fgrepr</b> في الشريط الجانبي للعثور على الوحدات التي تشير إلى الفئات المفقودة، طالما تستخدم '/' في الأسماء.</p>";
	}

	@Override
	public String uraniumLag() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "لديك وحدة تتسبب عمداً في التباطؤ (lag). Uranium هو وحدة تباطؤ. قد لا تسبب أعطالاً دائماً، لكنها قد تفعل ذلك في النهاية."
				+ "</b>";
	}

	@Override
	public String errorFallingAttackVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falling Attack está marcado como compatible con 1.19.* pero es para 1.20.*, lo que causa un error de clase no encontrada. "
				+ "El mod intenta usar DamageSources que no existen en la versión de Minecraft actual." + "</b>";
	}

	@Override
	public String nombreDeErrorFallingAttackVersion() {
		return "Error de versión en Falling Attack";
	}

	@Override
	public String pasoErrorFallingAttackVersion() {
		return "Asegúrate de usar la versión correcta de Falling Attack compatible con tu versión de Minecraft.";
	}

	@Override
	public String necesitasInstalarCfr() {
		String sistema = System.getProperty("os.name").toLowerCase();
		StringBuilder mensaje = new StringBuilder();
		mensaje.append("<html>").append("تحتاج إلى تثبيت CFR (Class File Reader) لاستخدام هذه الميزة.<br><br>");

		if (sistema.contains("linux") || sistema.contains("netbsd") || sistema.contains("freebsd")) {
			mensaje.append("في أنظمة Linux أو NetBSD أو FreeBSD، يمكنك تثبيت CFR من مدير الحزم الخاص بك.<br>").append(
					"ابحث عن الحزمة هنا: <a href=\"https://pkgs.org/search/?q=cfr\">https://pkgs.org/search/?q=cfr</a><br><br>");
		}

		mensaje.append("بدلاً من ذلك، يمكنك تنزيل النسخة المعدّلة التي يستخدمها FabricMC من:<br>")
				.append("<a href=\"https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar\">")
				.append("https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar</a><br><br>")
				.append("احفظه في المجلد التالي:<br>").append("<b>")
				.append(new java.io.File(com.asbestosstar.crashdetector.Statics.carpeta_mundial_como_archivo, "cfr/")
						.getAbsolutePath())
				.append("</b><br><br>")
				.append("⚠️ <b>مهم:</b> بعد تثبيت CFR، يجب إعادة تشغيل الـ mod ليتم التعرف عليه بشكل صحيح.")
				.append("</html>");
		return mensaje.toString();
	}

	@Override
	public String cfrNoHayRetrato() {
		return "لا يوجد صورة متاحة";
	}

	@Override
	public String cfrClaseNoEncontrada(String nombreClase) {
		return "تعذر العثور على الفئة: " + nombreClase;
	}

	@Override
	public String tituloCfrSakura() {
		return "مفكك CFR – Sakura Riddle (غير رسمي)";
	}

	@Override
	public String cfrClaseActual() {
		return "الفئة الحالية";
	}

	@Override
	public String cfrRetratoDeSakura() {
		return "صورة Sakura Riddle";
	}

	@Override
	public String cfrErrorCargarRetrato() {
		return "خطأ أثناء تحميل الصورة";
	}

	public String noticiaLegalCFR() {
		return "تم تصميم برنامج واجهة المستخدم الرسومية هذا (GUI) لتحليل تعديلات الألعاب (mods) بهدف مساعدة المستخدمين على تحديد أسباب أعطال البرمجيات. "
				+ "ومع ذلك، قد تكون عملية التفكيك (decompilation) ضرورية، ويجب على المستخدمين توخي الحذر بعدم استخدام الكود الناتج لانتهاك قانون حقوق الملكية الفكرية. "
				+ "يوصى بمراجعة ترخيص التعديل ذي الصلة قبل استخدام أي كود تم الحصول عليه. علاوةً على ذلك، غالبًا ما يوفّر المطورون مصدر الكود رسميًا، "
				+ "وهو عادةً أكثر وضوحًا وسهولة في الفهم مقارنةً بالكود المفكّك. تذكّر أن احترام الملكية الفكرية وشروط الترخيص أمر جوهري لمجتمع تطوير التعديلات. "
				+ "يمكنك الاطلاع على قانون حقوق المؤلف المكسيكي عبر هذا الرابط: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFDA.pdf\" target=\"_blank\">Ley Federal de Derechos de Autor (بالإسبانية)</a> "
				+ "والنسخة الإنجليزية هنا: <a href=\"https://www.indautor.gob.mx/documentos/marco-juridico/L_Fed_Derecho_de_Autor_(English).pdf\" target=\"_blank\">Copyright Law (بالإنجليزية)</a>. "
				+ "وبما أنك تستخدم CurseForge، فقد أضفنا أيضًا رابط قانون حقوق النشر الأمريكي: "
				+ "<a href=\"https://www.copyright.gov/title17/title17.pdf\" target=\"_blank\">U.S. Copyright Law</a>. "
				+ "نوصي كذلك بأن يُطلِع المستخدمون أنفسهم على القوانين السارية في بلد إقامتهم. "
				+ "تُعد واجهتنا أداة لفحوصات بسيطة فقط؛ ولتحليل متقدم، ننصح باستخدام نسخة FabricMC المعدّلة من Enigma المتوفرة على "
				+ "<a href=\"https://github.com/FabricMC/Enigma\" target=\"_blank\">GitHub</a>. إذا أردت تعديل ملفات JAR للتصحيح دون توفر الكود المصدري، يمكنك استخدام Recaf من "
				+ "<a href=\"https://recaf.coley.software/home.html\" target=\"_blank\">موقعه الرسمي</a>.";
	}

	@Override
	public String botonDescargarCfr() {
		return "تنزيل CFR";
	}

	@Override
	public String botonAbrirCarpetaCfr() {
		return "فتح مجلد التثبيت";
	}

	@Override
	public String colorFondoPrincipal() {
		return "لون الخلفية الرئيسي";
	}

	@Override
	public String colorTextoBotonReset() {
		return "لون نص زر إعادة التعيين";
	}

	@Override
	public String colorTextoCampoBuscar() {
		return "لون نص حقل البحث";
	}

	@Override
	public String colorTextoComboFiltro() {
		return "لون نص قائمة التصفية المنسدلة";
	}

	@Override
	public String colorTextoRenderer() {
		return "لون نص المُعَدِّل البصري (الرندرر)";
	}

	@Override
	public String colorTextoOverlayCarga() {
		return "لون نص طبقة التحميل (overlay)";
	}

	@Override
	public String colorBorde() {
		return "لون الحدود";
	}

	@Override
	public String colorFondoRetrato() {
		return "لون الخلفية في وضع الصورة الشخصية";
	}

	@Override
	public String colorEnlaceCompartir() {
		return "لون رابط المشاركة";
	}

	@Override
	public String colorFondoCampoCompartir() {
		return "لون خلفية حقل المشاركة";
	}

	@Override
	public String rosaFondo() {
		return "وردي الخلفية";
	}

	@Override
	public String rosaSuave() {
		return "وردي ناعم";
	}

	@Override
	public String moradoAcento() {
		return "بنفسجي التركيز";
	}

	@Override
	public String textoOscuro() {
		return "نص داكن";
	}

	@Override
	public String bordeSuave() {
		return "حافة ناعمة";
	}

	@Override
	public String fondoCampo() {
		return "خلفية الحقل";
	}

	@Override
	public String fondoVistaPrevia() {
		return "خلفية معاينة";
	}

	@Override
	public String sintaxisConstructor() {
		return "لون بناء الجملة: الباني (constructor)";
	}

	@Override
	public String sintaxisMensajeAyudar() {
		return "لون بناء الجملة: رسالة المساعدة";
	}

	@Override
	public String sintaxisEtiquetasHtml() {
		return "لون بناء الجملة: وسوم HTML";
	}

	@Override
	public String colorFondoVentana() {
		return "لون خلفية النافذة";
	}

	@Override
	public String colorPanel() {
		return "لون اللوحة";
	}

	@Override
	public String colorBotonTexto() {
		return "لون نص الزر";
	}

	@Override
	public String colorCampo() {
		return "لون الحقل";
	}

	@Override
	public String colorBordeDestacado() {
		return "لون الحدود المميزة";
	}

	@Override
	public String colorSeleccionTexto() {
		return "لون خلفية تحديد النص";
	}

	@Override
	public String colorTextoSeleccionado() {
		return "لون النص المحدد";
	}

	@Override
	public String colorEstadoExito() {
		return "لون الحالة: نجاح";
	}

	@Override
	public String colorEstadoFallo() {
		return "لون الحالة: فشل";
	}

	@Override
	public String colorEstadoInstantanea() {
		return "لون الحالة: فورية";
	}

	@Override
	public String colorResultadoAnadido() {
		return "لون النتيجة المضافة";
	}

	@Override
	public String colorResultadoEliminado() {
		return "لون النتيجة المحذوفة";
	}

	@Override
	public String colorBordeScroll() {
		return "لون حدود شريط التمرير";
	}

	@Override
	public String colorFondoPanel() {
		return "لون خلفية اللوحة";
	}

	@Override
	public String colorBeigeListas() {
		return "بيج القوائم";
	}

	@Override
	public String colorTextoListas() {
		return "لون نص القوائم";
	}

	@Override
	public String colorBordeListas() {
		return "لون حدود القوائم";
	}

	@Override
	public String colorBotonFondo() {
		return "لون خلفية الزر";
	}

	@Override
	public String colorBordeBoton() {
		return "لون حدود الزر";
	}

	@Override
	public String colorDoradoTexto() {
		return "لون النص الذهبي";
	}

	@Override
	public String colorPila() {
		return "لون تتبُّع المكدس (stack trace)";
	}

	@Override
	public String colorTextoPanel() {
		return "لون نص اللوحة";
	}

	@Override
	public String colorTextoNegro() {
		return "لون النص الأسود";
	}

	@Override
	public String colorTextoPrincipal() {
		return "لون النص الرئيسي";
	}

	@Override
	public String colorFondoResultados() {
		return "لون خلفية النتائج";
	}

	@Override
	public String colorEstado() {
		return "لون الحالة";
	}

	@Override
	public String colorTextoDescripcion() {
		return "لون نص الوصف";
	}

	@Override
	public String colorTextoEstado() {
		return "لون نص الحالة";
	}

	@Override
	public String colorTextoExtra() {
		return "لون النص الإضافي";
	}

	@Override
	public String colorSeparador() {
		return "لون الفاصل";
	}

	@Override
	public String problema_safe_fetch32_jdk17() {
		return "تم اكتشاف خطأ أصلي <code>StubRoutines::SafeFetch32</code>. "
				+ "يحدث هذا المشكل على macOS مع JDK 17.0.9 ويتم إصلاحه في JDK 17.0.10 أو أحدث. https://github.com/async-profiler/async-profiler/issues/747 https://www.minecraftforum.net/forums/support/java-edition-support/3192465-issues-with-jre-17-0-9-in-macos-sonoma-14-2-1";
	}

	@Override
	public String nombre_problema_safe_fetch32_jdk17() {
		return "خطأ أصلي SafeFetch32 في JDK 17.0.9 (macOS)";
	}

	@Override
	public String solucion_actualizar_jdk_macos() {
		return "قم بتحديث JDK إلى الإصدار 17.0.10 أو أحدث (مثل 17.0.15).";
	}

	@Override
	public String solucion_usar_lanzador_con_jdk_actualizado() {
		return "إذا كنت تستخدم مشغّلاً مثل MultiMC أو Prism Launcher أو TLauncher، فاضبطه لاستخدام إصدار أحدث من JDK. "
				+ "بعضها يتضمن بالفعل JDK 17.0.15 مدمجًا.";
	}

	@Override
	public String solucion_desactivar_spark_mod() {
		return "قد يسهم المود Spark أيضًا في هذا الخطأ. فكّر في تعطيله مؤقتًا. https://www.reddit.com/r/fabricmc/comments/17snlol/game_crashing_when_creating_world/";
	}

	@Override
	public String problema_mcef_inicializacion_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "وحدة MCEF (Chromium Embedded Framework) تسبب تجميدًا صامتًا.</b>" + "<ul>"
				+ "<li>يتم تهيئة MCEF في نهاية السجل (log)، وهو ما يعني عادةً أن اللعبة تجمدت أثناء التحميل.</li>"
				+ "<li>تُعرف هذه الوحدة بأنها تسبب أعطالاً في أنظمة Linux أو macOS أو مع بعض إصدارات Java.</li>"
				+ "<li>لا يظهر دائمًا خطأ صريح، لكن اللعبة لا تصل أبدًا إلى القائمة الرئيسية.</li>" + "</ul>"
				+ "<p>إذا لم تكن بحاجة إلى وظيفة متصفح داخل اللعبة (مثل خرائط الويب أو صفحات مدمجة)، فاحذف الوحدة.</p>";
	}

	@Override
	public String nombre_problema_mcef_inicializacion() {
		return "مشكلة تهيئة MCEF (وحدة المتصفح المضمن)";
	}

	@Override
	public String solucion_eliminar_mod_mcef() {
		return "احذف ملف وحدة MCEF (ابحث عن 'mcef' في اسم الملف) من مجلد 'mods'.";
	}

	@Override
	public String solucion_verificar_compatibilidad_mcef() {
		return "إذا كنت بحاجة ماسة إليها، فتأكد من استخدام إصدار متوافق مع نظام التشغيل الخاص بك وإصدار Minecraft.";
	}

	@Override
	public String conflicto_iris_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض بين <b>OptiFine</b> و <b>Iris/Oculus</b>.</b>" + "<ul>"
				+ "<li>يُعدّل OptiFine عرض Minecraft بطريقة غير متوافقة مع Iris أو Oculus.</li>"
				+ "<li>الخطأ <code>MixinLevelRenderer failed injection check</code> ينشأ من <code>mixins.iris.json</code> أو <code>mixins.oculus.json</code>.</li>"
				+ "</ul>"
				+ "<p>لا يمكن استخدام هذه الوحدات معًا. احذف OptiFine لاستخدام shaders مع Iris أو Oculus.</p>";
	}

	@Override
	public String nombre_conflicto_iris_optifine() {
		return "تعارض بين OptiFine و Iris/Oculus";
	}

	@Override
	public String solucion_eliminar_optifine() {
		return "احذف ملف OptiFine من مجلد 'mods'.";
	}

	@Override
	public String solucion_usar_iris_sin_optifine() {
		return "استخدم Iris أو Oculus بدون OptiFine للحصول على shaders حديثة.";
	}

	@Override
	public String conflicto_modernfix_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض بين <b>ModernFix</b> و <b>OptiFine</b>.</b>" + "<ul>"
				+ "<li>ModernFix غير متوافق مع OptiFine لأنه يُعطّل وظائف Forge ويُبطئ التشغيل.</li>"
				+ "<li>يُحذّر ModernFix نفسه: <i>\"Use of ModernFix with OptiFine is not supported\"</i>.</li>"
				+ "</ul>" + "<p>يجب إزالة أحد المودين لكي تعمل اللعبة بشكل صحيح.</p>";
	}

	@Override
	public String nombre_conflicto_modernfix_optifine() {
		return "تعارض بين ModernFix و OptiFine";
	}

	@Override
	public String solucion_eliminar_optifine_o_modernfix() {
		return "احذف OptiFine أو ModernFix من مجلد 'mods'. لا يمكن استخدامهما معًا.";
	}

	@Override
	public String solucion_usar_alternativa_modernfix() {
		return "إذا كنت بحاجة إلى تحسينات الأداء، فكّر في استخدام OptiFine وحده، أو استبدال ModernFix بوحدات أخف مثل FerriteCore أو EntityCulling.";
	}

	@Override
	public String error_clave_registro_mayusculas_html(String clave) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Error: clave de registro inválida con caracteres no permitidos.</b>" + "<ul>"
				+ "<li><b>Clave detectada:</b> <code>" + escapeHtml(clave) + "</code></li>"
				+ "<li>En Minecraft, todas las claves de registro (etiquetas, recetas, logros, etc.) deben estar en <b>minúsculas</b> y usar solo letras, números, guiones bajos, guiones y barras.</li>"
				+ "<li>Este error suele ser causado por un mod mal programado o un datapack defectuoso.</li>" + "</ul>"
				+ "<p><b>Consejo importante:</b> Usa la herramienta <b>grepr</b> o <b>fgrepr</b> en la barra lateral y activa la opción <b>\"Buscar en archivos JAR\"</b> para encontrar qué mod contiene esta clave incorrecta.</p>";
	}

	@Override
	public String nombre_error_clave_registro_mayusculas() {
		return "Clave de registro con mayúsculas o caracteres inválidos";
	}

	@Override
	public String solucion_buscar_clave_en_archivos() {
		return "Usa 'grepr' o 'fgrepr' con \"Buscar en archivos JAR\" para localizar el mod culpable.";
	}

	@Override
	public String solucion_eliminar_mod_reciente() {
		return "Si no puedes identificar el mod, elimina mods recientes, especialmente los que añaden bloques, items o herramientas.";
	}

	@Override
	public String error_entrypoint_fabric_html(String modNombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "خطأ أثناء تحميل الوحدة <b>"
				+ escapeHtml(modNombre) + "</b>.</b>" + "<ul>"
				+ "<li>فشلت الوحدة في تهيئة أحد مكوناتها (مثل قائمة الإعدادات).</li>"
				+ "<li>يحدث هذا عادةً بسبب عدم التوافق مع إصدار Minecraft أو Fabric أو مع وحدات أخرى.</li>" + "</ul>"
				+ "<p>إذا استمر الخطأ، احذف أو حدّث الوحدة <b>" + escapeHtml(modNombre) + "</b>.</p>";
	}

	@Override
	public String nombre_error_entrypoint_fabric() {
		return "خطأ تهيئة الوحدة (Fabric Entrypoint)";
	}

	@Override
	public String solucion_eliminar_mod(String modNombre) {
		return "احذف الوحدة '" + modNombre + "' من مجلد 'mods'.";
	}

	@Override
	public String solucion_actualizar_mod(String modNombre) {
		return "حدّث الوحدة '" + modNombre + "' إلى إصدار متوافق مع تثبيتك.";
	}

	@Override
	public String error_en_garde_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ مرتبط بالوحدة <b>En Garde!</b>.</b>" + "<ul>"
				+ "<li>تضيف هذه الوحدة آليات قتال قريب (مثل التصدى والحماية، إلخ).</li>"
				+ "<li>يحدث الخطأ عادةً بسبب عدم التوافق مع وحدات قتال أخرى (مثل Epic Fight، DualRiders، إلخ) أو استخدام إصدار غير مناسب لـ Minecraft الخاص بك.</li>"
				+ "</ul>" + "<p>إذا لم تستخدم قتالاً متقدمًا، ففكّر في إزالة En Garde! لتجنب التعارضات.</p>";
	}

	@Override
	public String nombre_error_en_garde() {
		return "خطأ في الوحدة En Garde!";
	}

	@Override
	public String solucion_actualizar_en_garde() {
		return "تأكد من استخدام إصدار En Garde! المتوافق مع إصدار Minecraft والمحمل (Fabric/Forge) الخاصين بك.";
	}

	@Override
	public String solucion_eliminar_conflicto_mod_combate() {
		return "إذا كنت تستخدم وحدات قتال أخرى (مثل Epic Fight، Caelus، إلخ)، فعطّلها أو احذف En Garde! لتجنب التعارضات.";
	}

	@Override
	public String error_idletweaks_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ ناتج عن الوحدة <b>IdleTweaks</b>.</b>" + "<ul>"
				+ "<li>حاول IdleTweaks تحرير قناة شبكة غير موجودة (<code>Tried to release unknown channel</code>).</li>"
				+ "<li>يحدث هذا الخطأ عادةً في إصدارات قديمة من الوحدة أو عند استخدامها على خوادم غير مضبوطة بشكل صحيح.</li>"
				+ "</ul>"
				+ "<p>IdleTweaks هو وحدة لتحسين جودة الحياة، لكنه قد يسبب عدم استقرار. فكّر في تحديثه أو إزالته.</p>";
	}

	@Override
	public String nombre_error_idletweaks() {
		return "خطأ في IdleTweaks (قناة شبكة غير معروفة)";
	}

	@Override
	public String solucion_actualizar_idletweaks() {
		return "حدّث IdleTweaks إلى أحدث إصدار متوافق مع Minecraft الخاص بك.";
	}

	@Override
	public String solucion_eliminar_idletweaks() {
		return "احذف IdleTweaks من مجلد 'mods' إذا لم تكن بحاجة إليه.";
	}

	@Override
	public String mensagjePirataMC() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ مصادقة (HTTP 401) أثناء محاولة تسجيل الدخول إلى Minecraft.</b>"
				+ "<p>نادرًا ما يكون هذا الخطأ <b>السبب المباشر للتحطيم</b>، لكنه يشير إلى أنك تستخدم حسابًا غير مصرح به (نسخة مقرصنة).</p>"
				+ "<p>قنوات الدعم الرسمية (المشاريع المؤسسية، VTubers، منشئو حزم التعديلات، إلخ) <b>لا يمكنها مساعدتك</b> إذا كنت تستخدم نسخة مقرصنة، "
				+ "بسبب قيود قواعد الدردشة الخاصة بهم، أو العقود، أو الاتفاقيات مع Mojang/Microsoft، أو سياسات السمعة.</p>"
				+ "<p>يمكنك <b>تعطيل هذا التحقق في الإعدادات المؤسسية</b> لكاشف الأخطاء. "
				+ "تحذير: إن كشف النسخ المقرصنة <b>ليس مثاليًا</b> وقد يُفعّل في بيئات التطوير، أو مع اتصال إنترنت غير مستقر، أو عند استخدام مشغّلات معدلة.</p>";
	}

	@Override
	public String infoDeDerechosMiranda() {
		return "<b>حقوق ميراندا إذا حاولت الانضمام للدعم رغم ذلك:</b>";
	}

	@Override
	public String nombrePirataMC() {
		return "ماينكرافت مقرصن";
	}

	@Override
	public String desactivarVerificacionPirata() {
		return "تعطيل التحقق من القرصنة";
	}

	@Override
	public String comprarMC() {
		return "شراء Minecraft";
	}

	// --- LanzerNoAnimado ---
	@Override
	public String lanzer_no_animado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "أنت تستخدم المشغّل <code>" + id
				+ "</code>، الذي <b>ليس في قائمة المشغّلات الموصى بها</b>.</b>";
	}

	@Override
	public String lanzer_no_animado_problemas_comunes() {
		return "<p>رغم أنه قد يعمل، إلا أن المشغّلات غير الموصى بها عادةً تسبب:</p>" + "<ul>"
				+ "<li>تثبيتات تالفة للوحدات أو التطبيق.</li>"
				+ "<li>فشل اللعبة في التشغيل أو تجمدها دون خطأ واضح.</li>"
				+ "<li>هيكل مجلدات غير معتاد (يُصعّب التشخيص).</li>"
				+ "<li>سلوك غير متوقع مع Java أو الذاكرة أو الوحدات.</li>" + "</ul>";
	}

	@Override
	public String lanzer_no_animado_usar_animados() {
		return "لتجربة أفضل، استخدم أحد المشغّلات الموصى بها التالية:";
	}

	@Override
	public String nombre_lanzer_no_animado() {
		return "مشغّل غير موصى به";
	}

	@Override
	public String lanzer_no_animado_cambiar_a_animado() {
		return "انتقل إلى مشغّل من القائمة الموصى بها.";
	}

	// --- LanzerDesAnimado ---
	@Override
	public String lanzer_desanimado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "أنت تستخدم <b>مشغّلًا مُنفَرَضًا ضده</b>: <code>" + id + "</code>.</b>";
	}

	@Override
	public String lanzer_desanimado_problemas_comunes() {
		return "<p>يمكن أن تسبب المشغّلات المُنفَرَضَة ضدها:</p>" + "<ul>"
				+ "<li>تثبيتات تالفة للتطبيق أو الوحدات.</li>" + "<li>فشل اللعبة في التشغيل أو تعطلها بصمت.</li>"
				+ "<li>تنظيم غير معتاد للملفات (صعب التصحيح).</li>"
				+ "<li>عدم وضوح في كيفية إدارتها للوحدات أو Java أو الذاكرة.</li>" + "</ul>";
	}

	@Override
	public String lanzer_desanimado_usar_animados() {
		return "يُوصى بشدة باستخدام أحد المشغّلات التالية:";
	}

	@Override
	public String nombre_lanzer_desanimado() {
		return "مشغّل مُنفَرَضٌ ضده";
	}

	@Override
	public String lanzer_desanimado_cambiar_lanzer() {
		return "انتقل إلى مشغّل موصى به لتلقّي الدعم.";
	}

	// --- FaltaModAnimado ---
	@Override
	public String falta_mod_animado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تَنْصُر وحدات موصى بها لهذا البيئة.</b>";
	}

	@Override
	public String nombre_falta_mod_animado() {
		return "وحدات موصى بها مفقودة";
	}

	@Override
	public String falta_mod_animado_instalar() {
		return "ثبّت الوحدات الموصى بها لتجربة مثالية.";
	}

	// --- TienesModDesAnimado ---
	@Override
	public String tienes_mod_desanimado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تم اكتشاف وحدات غير موصى بها في تثبيتك.</b>";
	}

	@Override
	public String nombre_tienes_mod_desanimado() {
		return "تم اكتشاف وحدات غير موصى بها";
	}

	@Override
	public String tienes_mod_desanimado_eliminar() {
		return "احذف الوحدات غير الموصى بها لتجنب المشاكل.";
	}

	@Override
	public String antimanipulacion_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "تم اكتشاف تعديل غير مصرح به في ملفات حرجة. إما أنك عدّلت الملفات أو أنك تستخدم مشغّلًا غير موثوق.</b>";
	}

	@Override
	public String nombre_antimanipulacion() {
		return "تم اكتشاف تعديل";
	}

	@Override
	public String antimanipulacion_reinstalar() {
		return "أعِد تثبيت الملفات الأصلية لاستعادة السلامة.";
	}

	@Override
	public String configuracionCorporativa() {
		return "الإعدادات المؤسسية";
	}

	@Override
	public String idiomaRespaldo() {
		return "لغة النسخة الاحتياطية";
	}

	@Override
	public String buscardorHabilitado() {
		return "تمكين أداة البحث";
	}

	@Override
	public String nombreHerramienta() {
		return "اسم الأداة";
	}

	@Override
	public String condenarPirateria() {
		return "إدانة القرصنة";
	}

	@Override
	public String lanzadoresRecomendados() {
		return "المشغلات الموصى بها";
	}

	@Override
	public String lanzadoresDesaconsejados() {
		return "المشغلات غير الموصى بها";
	}

	@Override
	public String modsRecomendados() {
		return "الوحدات الموصى بها";
	}

	@Override
	public String modsDesaconsejados() {
		return "الوحدات غير الموصى بها";
	}

	@Override
	public String antiTamper() {
		return "مكافحة التلاعب";
	}

	@Override
	public String proximamente() {
		return "قريباً";
	}

	@Override
	public String informacion() {
		return "معلومات";
	}

	@Override
	public String errorCargandoImagen() {
		return "خطأ أثناء تحميل الصورة";
	}

	@Override
	public String configuracionBasica() {
		return "الإعدادات الأساسية";
	}

	@Override
	public String funcionalidades() {
		return "الميزات";
	}

	@Override
	public String derechosMiranda() {
		return "حقوق ميراندا (مطلوبة بشدة)";
	}

	@Override
	public String gestionVerificaciones() {
		return "إدارة التحقق";
	}

	@Override
	public String idVerificacion() {
		return "المعرّف";
	}

	@Override
	public String nombreVerificacion() {
		return "الاسم";
	}

	@Override
	public String codigoVerificacion() {
		return "الكود";
	}

	@Override
	public String documentacionVerificacion() {
		return "الوثائق";
	}

	@Override
	public String verificacionesHabilitadas() {
		return "العمليات المفعّلة:";
	}

	@Override
	public String verificacionesDeshabilitadas() {
		return "العمليات المعطّلة:";
	}

	@Override
	public String deshabilitarNoCorporativas() {
		return "تعطيل جميع غير المؤسسية";
	}

	@Override
	public String verCodigo() {
		return "عرض الكود";
	}

	@Override
	public String verDocumentacion() {
		return "عرض الوثائق";
	}

	@Override
	public String seleccionaVerificacionDeshabilitar() {
		return "اختر عملية تحقق لتعطيلها.";
	}

	@Override
	public String seleccionaVerificacionHabilitar() {
		return "اختر عملية تحقق لتفعيلها.";
	}

	@Override
	public String verificacionesNoCorporativasDeshabilitadas() {
		return "تم تعطيل %d عمليات تحقق غير موصى بها للاستخدام المؤسسي.";
	}

	@Override
	public String noVerificacionesNoCorporativas() {
		return "لا توجد عمليات تحقق غير مؤسسية للتعطيل.";
	}

	@Override
	public String operacionCompletada() {
		return "اكتملت العملية";
	}

	@Override
	public String mensajeAmaneKanata() {
		return "نفتقِدك يا Amane Kanata";
	}

	@Override
	public String colorVerificacionCorporativa() {
		return "لون التحقق المؤسسي";
	}

	@Override
	public String nombreLanzador() {
		return "اسم المشغّل";
	}

	@Override
	public String motivo() {
		return "السبب";
	}

	@Override
	public String lanzadoresNoRecomendados() {
		return "المشغلات غير الموصى بها";
	}

	@Override
	public String moverADesaconsejados() {
		return "إبطال التوصية";
	}

	@Override
	public String moverARecomendados() {
		return "التوصية";
	}

	@Override
	public String guardarCambios() {
		return "حفظ التغييرات";
	}

	@Override
	public String cancelar() {
		return "إلغاء";
	}

	@Override
	public String seleccionaLanzadorMover() {
		return "يرجى اختيار مشغّل للنقل.";
	}

	@Override
	public String cambiosGuardadosExitosamente() {
		return "تم حفظ التغييرات بنجاح!";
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
		return "الأسباب";
	}

	@Override
	public String agregarLanzador() {
		return "إضافة مشغّل";
	}

	@Override
	public String quitarLanzador() {
		return "إزالة المشغّل";
	}

	@Override
	public String editarRazones() {
		return "تعديل الأسباب";
	}

	@Override
	public String seleccionaLanzadorQuitar() {
		return "اختر مشغّلاً لإزالته.";
	}

	@Override
	public String seleccionaLanzadorEditar() {
		return "اختر مشغّلاً لتعديله.";
	}

	@Override
	public String editarRazonesPara(String idLanzador) {
		return "تعديل الأسباب لـ " + idLanzador;
	}

	@Override
	public String agregarNuevoIdioma() {
		return "إضافة لغة جديدة";
	}

	@Override
	public String aceptar() {
		return "موافق";
	}

	@Override
	public String seleccionaCodigoIdioma() {
		return "اختر اللغة";
	}

	@Override
	public String lanzadoresRecomendadosAviso() {
		return "هذه المشغّلات هي التي يقترحها " + Statics.nombre_cd.obtener() + " كخيار جيد.";
	}

	@Override
	public String colorResultadoCorrecto() {
		return "النتيجة صحيحة";
	}

	public String modsNoRecomendados() {
		return "الوحدات غير الموصى بها";
	}

	public String agregarMod() {
		return "إضافة وحدة";
	}

	public String quitarMod() {
		return "إزالة وحدة";
	}

	public String modId() {
		return "معرّف الوحدة / اسم JBoss Modules";
	}

	public String rutaMod() {
		return "مسار / ملف الوحدة";
	}

	public String errorDebeIndicarMod() {
		return "يجب أن تُدخل معرّف الوحدة أو مسار الملف على الأقل.";
	}

	public String modsNoRecomendadosAviso() {
		return "هنا يمكنك تسجيل الوحدات غير الموصى بها ليكتشفها " + Statics.nombre_cd.obtener() + " إذا كانت مثبتة.";
	}

	@Override
	public String anularNormal() {
		return "إلغاء الوضع العادي";
	}

	@Override
	public String anularNormalDescripcion() {
		return "يجب أن يُحذّر " + Statics.nombre_cd.obtener() + " حتى لو لم يحدث تحطيم.";
	}

	@Override
	public String modsRecomendadosAviso() {
		return "سجّل الوحدات التي يوصي بها " + Statics.nombre_cd.obtener() + ". إذا كانت مفقودة، فقد يُحذّرك "
				+ Statics.nombre_cd.obtener() + ".";
	}

	@Override
	public String descripcionDerechosPirateria() {
		return ""
				+ "إذا قررت تفعيل تحذير مكافحة القرصنة، يُوصى بتحديد حقوق الشخص الذي يطلب الدعم هنا، كإجراء وقائي.\n\n"

				+ "خلافًا لاعتقاد شائع، فإن العديد من المجتمعات وقنوات الدعم الشهيرة "
				+ "لا تتطلب تفعيل تحذيرات مكافحة القرصنة لتقديم المساعدة. ومع ذلك، "
				+ "قد يكون توثيق هذه الحقوق مفيدًا في حال وصول شخص ما إلى قناة الدعم على أي حال.\n\n"

				+ "يمكنك الاعتماد على وثائق رسمية مثل كتيب الحقوق الأساسية للمعتقل " + "في المكسيك:\n"
				+ "https://www.gob.mx/cms/uploads/attachment/file/342687/Cartilla_Derechos_b_sicos_del_detenido.pdf\n\n"

				+ "وكذلك على مبادئ قانونية مماثلة مستخدمة في دول أخرى، بما في ذلك "
				+ "الولايات المتحدة، واتحاد روسيا، وجمهورية الصين الشعبية، والجمهورية الإسلامية "
				+ "الإيرانية، وجمهورية كوريا الشعبية الديمقراطية.\n\n"

				+ "ومن أمثلة الحقوق التي يمكن تضمينها:\n"
				+ "• الحق في عدم تقديم معلومات غير ضرورية للدعم، مثل المشغّل المستخدم، " + "أو اسم المستخدم أو UUID.\n"
				+ "• الحق في عدم التشهير بنفسك.\n" + "• الحق في رفض الإجابة عن أسئلة غير ضرورية لحل المشكلة.\n"
				+ "• الحق في تلقي التوجيه داخل الدردشة.\n" + "• الحق في استخدام أداة إخفاء الهوية المدمجة في "
				+ Statics.nombre_cd.obtener() + " للسجلات (logs).\n\n"

				+ "يقبل هذا النص محتوى HTML.";
	}

	@Override
	public String editar() {
		return "تعديل";
	}

	@Override
	public String advertenciaHashLento() {
		return "تحذير: إضافة العديد من الملفات الكبيرة قد يجعل التحقق يستغرق عدة دقائق. سيتعين على "
				+ Statics.nombre_cd.obtener() + " حساب الهاش لكل ملف قبل المتابعة. يُوصى بحماية الملفات الضرورية فقط.";
	}

	@Override
	public String agregarArchivo() {
		return "إضافة ملف";
	}

	@Override
	public String agregarCarpeta() {
		return "إضافة مجلد";
	}

	@Override
	public String quitar() {
		return "إزالة";
	}

	@Override
	public String rutaArchivo() {
		return "مسار الملف";
	}

	@Override
	public String errorRutaFueraDirectorio() {
		return "المسار المحدد خارج دليل اللعبة الحالي. يُسمح فقط بالملفات والمجلدات داخل الدليل الحالي أو مجلداته الفرعية.";
	}

	@Override
	public String mensajeDeSylentBell() {
		return "<html><div style='width:150px; text-align:center;'>"
				+ "آراء وتعليقات Sylent Bell لا تتطابق بالضرورة مع آرائنا؛ "
				+ "فقط اعتقدنا أنه سيكون مضحكًا وضعها هنا. " + Statics.nombre_cd.obtener() + " علماني."
				+ "</div></html>";
	}

	@Override
	public String gmlIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "الوحدة GML (Groovy ModLoader) تتطلب هذه التغييرات، وهي السبب الأكثر شيوعًا لهذه المشكلة.</b>";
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
				+ "تم اكتشاف استخدام <i> Flywheel</i>.</b>"
				+ "<p><b> Flywheel قديم (مُهمَل)</b> ولا يجب استخدامه في الإصدارات الحديثة.</p>"
				+ "<p>الإصدارات الحالية من <b>Create</b> <b>تتضمن Flywheel بالفعل</b>، لذا فإن تثبيته بشكل منفصل "
				+ "يؤدي إلى تعارضات توافقية وأخطاء تحميل.</p>" + "<p>بعض الوحدات التي تعتمد صراحةً على  Flywheel قد "
				+ "<b>لا تعمل</b> أو <b>تعمل بشكل غير مستقر</b>. "
				+ "في حالات متقدمة معينة، قد تعمل هذه الوحدات إذا تم "
				+ "<b>تعديل ملف <code>mods.toml</code> يدويًا</b> لضبط نطاقات الإصدار، "
				+ "رغم أن هذا <b>غير موصى به</b>.</p>"
				+ (mods.isEmpty() ? ""
						: "<p><b>الوحدات المكتشفة التي تشير إلى Flywheel:</b></p>" + "<ul>" + listaMods.toString()
								+ "</ul>")
				+ "<p>الحل الموصى به هو <b>إزالة  Flywheel</b> واستخدام " + "الإصدار المدمج مع Create فقط.</p>";

		return mensaje;
	}

	@Override
	public String nombreIndependenteFlywheel() {
		return "Flywheel المستقل";
	}

	@Override
	public String mensajeFloralEnchantments() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ مرتبط بالوحدة <i>Floral Enchantments</i>.</b>"
				+ "<p>التحطيم ناتج عن عطل داخلي في الوحدة أثناء معالجة بيانات اللعبة، "
				+ "مما يسبب <b>NullPointerException</b> أثناء التنفيذ.</p>"
				+ "<p>عادةً ما يُحل هذا المشكل بتحديث الوحدة أو إزالتها.</p>";
	}

	@Override
	public String nombreFloralEnchantments() {
		return "خطأ في Floral Enchantments";
	}

	@Override
	public String mixinExtrasDuplicados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "لديك إصدار NeoForge من MixinExtras والإصدار العادي. إذا كنت تستخدم MinecraftForge، يمكنك تثبيت <a href='https://www.curseforge.com/minecraft/mc-mods/mixin-extras-neoforge-on-forge-fix' style='color: inherit;'>هذا الرابط</a> للحل.</b>";
	}

	@Override
	public String mensajeIrisSombrasTerreno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في ظلال التضاريس مع الظلال (shaders) عبر Iris.</b>"
				+ "<p>يحدث المشكل أثناء عرض التضاريس.</p>"
				+ "<p>يُوصى بـ <b>تجربة اللعبة بدون shaders</b> أو خفض جودة الرسوميات، "
				+ "خاصةً في الإعدادات <b>Ultra</b>.</p>";
	}

	@Override
	public String nombreIrisSombrasTerreno() {
		return "ظلال التضاريس (Iris)";
	}

	@Override
	public String mensajeTickLargoServidor() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تيك (tick) خادم مفرط في الطول.</b>"
				+ "<p>هذا يشير إلى أن اللعبة توقفت لفترة طويلة جدًّا في تيك واحد.</p>"
				+ "<p>يُوصى بـ <b>مراجعة thread dump</b> المُنشأ في السجل (log) لتحديد السبب.</p>"
				+ "<p>يمكن أن يساعدك <b>تحليل Stack Trace</b> في تحديد مصدر التوقف.</p>"
				+ "<p>بالإضافة إلى ذلك، سيُبرز زر <b>عرض في السجل</b> باللون الأحمر الوحدات المحتملة المسؤولة، "
				+ "وكذلك الإدخالات المحاطة بـ <code>$modid$</code>، التي غالبًا ما تشير إلى مصدر المشكلة. وللمسح في الوقت الفعلي، نوصي باستخدام عيّن CPU في VisualVM. تأكد من أن خادمك أو جهازك قوي بما يكفي للتعامل مع الوحدات التي تستخدمها، فقد تعمل جميع وحداتك بشكل صحيح، لكنك قد تكون تستخدم عددًا كبيرًا منها.</p>";
	}

	@Override
	public String nombreTickLargoServidor() {
		return "تيك خادم طويل";
	}

	@Override
	public String tituloLFPDPPP() {
		return "القانون الفيدرالي لحماية البيانات الشخصية لدى الأفراد";
	}

	@Override
	public String aceptarPermanentemente() {
		return "الموافقة بشكل دائم";
	}

	public String mensajeAdvertenciaIdiomaCoreano() {
		return "تحتوي الترجمة الكورية على مصطلحات عامية من الجنوب يجب تجنبها للامتثال للقانون. "
				+ "يُحظَر استخدام اللغة الأجنبية، وخاصة القادمة من الجنوب، بشكل صارم "
				+ "وفقًا لقانون حماية اللغة الثقافية في بيونغ يانغ.";
	}

	public String enlaceDocumentacionIdiomaCoreano() {
		return "لمزيد من المعلومات، راجع الوثيقة الرسمية للقانون: "
				+ "<a href='https://www.dailynk.com/english/wp-content/uploads/sites/2/2023/03/Pyongyang-Cultural-Language-Protection-Act_English-and-Korean-Versions_Daily-NK.pdf'>قانون حماية اللغة الثقافية في بيونغ يانغ</a>";
	}

	public String leerLeyCompleta() {
		return "قراءة القانون الكامل";
	}

	public String errorAbriendoEnlace() {
		return "خطأ عند فتح الرابط";
	}

	public String actaProteccionIdiomaCultural() {
		return "قانون حماية اللغة الثقافية في بيونغ يانغ";
	}

	@Override
	public String canarioTitulo() {
		return "كناري أمر قضائي";
	}

	@Override
	public String canario1984Titulo() {
		return "1984 — جهاز مراقبة";
	}

	@Override
	public String revisar() {
		return "مراجعة";
	}

	@Override
	public String cerrar() {
		return "إغلاق";
	}

	@Override
	public String canarioTodoSeguro() {
		return "جميع الخدمات تُبلغ بحالة آمنة.";
	}

	@Override
	public String canarioComprometido(int c) {
		return "تنبيه: " + c + " خدمة(خدمات) تُبلغ بحالة غير آمنة.";
	}

	@Override
	public String colorAlerta() {
		return "لون التنبيه";
	}

	public String opcionesMunidiales() {
		return "خيارات منيدية";
	}

	public String consentimientoLFPDPPP() {
		return "موافقة LFPDPPP";
	}

	public String habilitarTokenAccesoEnEntregar() {
		return "تمكين نقل رمز الوصول في Handoff لـ ReLauncher (غير موصى به).";
	}

	public String consolaDesarrollo() {
		return "وحدة تحكم التطوير";
	}

	public String mundial() {
		return "عالمي";
	}

	public String ningun() {
		return "لا شيء";
	}

	// Consola del desarrollador
	public String consolaDesarrollador() {
		return "وحدة تحكم المطور";
	}

	public String bajar() {
		return "تنزيل";
	}

	public String logsSoporte() {
		return "سجلات الدعم";
	}

	public String detenerProceso() {
		return "إيقاف العملية";
	}

	// Menú contextual
	public String copiarSeleccion() {
		return "نسخ التحديد";
	}

	public String seleccionarTodo() {
		return "تحديد الكل";
	}

	public String copiarTodo() {
		return "نسخ الكل";
	}

	public String guardarTodoComoArchivo() {
		return "حفظ الكل كملف";
	}

	public String obtenerEnlaceSoporte() {
		return "الحصول على رابط الدعم";
	}

	public String borrarTodo() {
		return "حذف الكل";
	}

	// Colores configurables
	public String colorFondoConsola() {
		return "لون خلفية وحدة التحكم";
	}

	public String colorTextoConsola() {
		return "لون نص وحدة التحكم";
	}

	// Consentimiento / logs
	public String consentimientoConfirmadoPendienteImplementacion() {
		return "تم تأكيد الموافقة.\nسيتم تنفيذ ميزة مشاركة السجلات هنا.";
	}

	@Override
	public String usarSakuraOriginal() {
		return "استخدام صورة Sakura Riddle الأصلية";
	}

	@Override
	public String canario1984Descripcion() {
		return "" + "«كناري أمر قضائي» هو آلية شفافية.\n\n"
				+ "طالما أن هذه الرسالة موجودة وتظهر الخدمات على أنها آمنة، "
				+ "فهذا يعني أن المشروع لم يتلقَّ أي أوامر قضائية سرية، "
				+ "ولا طلبات رقابة، ولا طلبات قانونية للمراقبة.\n\n" + "إذا اختفى أحد الكناريّات أو ظهر كغير آمن، "
				+ "فذلك يشير إلى حدوث تغيير قانوني.\n\n"
				+ "تقوم هذه اللوحة بمراجعة جميع الكناريّات المسجّلة في النظام وعرض " + "حالتها الحالية.\n\n"
				+ "اضغط «مراجعة» لتحديث الحالات.";
	}

	@Override
	public String confirmacionReEstablarTodos() {
		return "هل تريد إعادة تعيين جميع الخيارات إلى قيمها الافتراضية؟";
	}

	@Override
	public String gui() {
		return "واجهة المستخدم الرسومية (GUI)";
	}

	@Override
	public String sinOpciones() {
		return "بدون خيارات";
	}

	@Override
	public String seleccionaColor() {
		return "اختيار اللون";
	}

	@Override
	public String botonMostrarGUI() {
		return "عرض واجهة المستخدم الرسومية";
	}

	@Override
	public String botonGuardarTodo() {
		return "حفظ الكل";
	}

	@Override
	public String botonRestablecerTodo() {
		return "إعادة تعيين الكل";
	}

	@Override
	public String nombreLuckPermsNoCargado() {
		return "لم يتم تحميل LuckPerms";
	}

	@Override
	public String mensajeLuckPermsNoCargado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ أثناء محاولة الوصول إلى واجهة برمجة تطبيقات LuckPerms.</b>"
				+ "<p>تشير الرسالة إلى أن <b>LuckPerms لم يكن محملًا</b> في اللحظة التي حاول فيها إضافةٌ أخرى استخدامه.</p>"
				+ "<p><b>الأسباب المحتملة:</b></p>" + "<ul>"
				+ "<li>إمّا أن الإضافة <b>LuckPerms غير مثبتة</b> أو <b>فشلت عند بدء التشغيل</b>.</li>"
				+ "<li>أو أن إضافةً أخرى تحاول الوصول إلى LuckPerms <b>مبكرًا جدًّا</b> أو <b>بطريقة غير صحيحة</b>.</li>"
				+ "</ul>" + "<p>نوصي بـ<b>مراجعة سجلّ الخادم (الكونسول)</b> عبر الرابط لتحديد "
				+ "الإضافة التي تستدعي LuckPerms والتحقق من توافقها.</p>";
	}

	@Override
	public String nombreIrisShaderpackNoEncontrado() {
		return "حزمة الظلال (Shaderpack) الخاصة بـ Iris غير محملة";
	}

	@Override
	public String mensajeIrisShaderpackNoEncontrado(String shaderpack) {
		String nombre = shaderpack == null || shaderpack.isEmpty() ? "غير معروف" : shaderpack;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ أثناء تحميل حزمة ظلال باستخدام Iris/Oculus.</b>" + "<p><b>حزمة الظلال المتأثرة:</b> "
				+ nombre + "</p>" + "<p>لم يتمكن ماينكرافت من فتح ملف حزمة الظلال (FileSystemNotFoundException).</p>"
				+ "<p><b>حلول ممكنة:</b></p>" + "<ul>"
				+ "<li>تأكد من أن حزمة الظلال مثبتة بشكل صحيح في مجلد <b>shaderpacks</b>.</li>"
				+ "<li>أعد تنزيل حزمة الظلال، فقد يكون الملف تالفًا.</li>"
				+ "<li>إذا استمرت المشكلة، احذف الملف <b>config/iris.properties</b> لإعادة تعيين إعدادات Iris.</li>"
				+ "</ul>" + "<p>بعد تطبيق التغييرات، أعد تشغيل اللعبة.</p>";
	}

	@Override
	public String nombreNightConfigNoSePuedeEscribir() {
		return "تعذّر كتابة ملف الإعدادات";
	}

	@Override
	public String mensajeNightConfigNoSePuedeEscribir(String ruta) {
		String archivo = ruta == null || ruta.isEmpty() ? "غير معروف" : ruta;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حدث خطأ أثناء حفظ ملف الإعدادات.</b>" + "<p><b>الملف المتأثر:</b> " + archivo + "</p>"
				+ "<p>لم يتمكن ماينكرافت من كتابة الملف باستخدام الكتابة الذرية (REPLACE_ATOMIC).</p>"
				+ "<p><b>هذا يحدث عادةً بسبب:</b></p>" + "<ul>" + "<li>أذونات غير صحيحة على المجلد أو الملف.</li>"
				+ "<li>الملف مُعلَّم كـ\"للقراءة فقط\".</li>"
				+ "<li>برنامج آخر (مضاد فيروسات، نسخ احتياطي، محرر) يمنع الوصول إلى الملف.</li>" + "</ul>"
				+ "<p><b>التوصيات:</b></p>" + "<ul>" + "<li>تأكد من أن لديك أذونات الكتابة في المجلد.</li>"
				+ "<li>أزل خاصية \"القراءة فقط\" من الملف.</li>"
				+ "<li>أغلق البرامج التي قد تكون تستخدم هذا الملف.</li>" + "</ul>";
	}

	@Override
	public String nombreAccesoDenegadoBackupConfig() {
		return "تم رفض الوصول عند إنشاء نسخة احتياطية";
	}

	@Override
	public String mensajeAccesoDenegadoBackupConfig(String origen, String backup) {
		String src = origen == null || origen.isEmpty() ? "غير معروف" : origen;
		String dst = backup == null || backup.isEmpty() ? "غير معروف" : backup;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حدث خطأ في الأذونات أثناء إنشاء نسخة احتياطية من ملف الإعدادات.</b>" + "<p><b>الملف الأصلي:</b> "
				+ src + "</p>" + "<p><b>ملف النسخة الاحتياطية:</b> " + dst + "</p>"
				+ "<p>لقد قام نظام التشغيل بحظر الوصول أثناء حفظ الملف.</p>" + "<p><b>هذا يحدث عادةً بسبب:</b></p>"
				+ "<ul>" + "<li>أذونات غير كافية في المجلد.</li>" + "<li>الملف مُعلَّم كـ\"للقراءة فقط\".</li>"
				+ "<li>برنامج آخر (مضاد فيروسات، مزامنة، محرر) يستخدم الملف حاليًا.</li>" + "</ul>"
				+ "<p><b>التوصيات:</b></p>" + "<ul>" + "<li>تحقق من أذونات المجلد <b>config</b>.</li>"
				+ "<li>أغلق البرامج التي قد تكون تصل إلى الملف.</li>"
				+ "<li>حاول تشغيل المشغّل أو ماينكرافت كمسؤول (administrator).</li>" + "</ul>";
	}

	@Override
	public String cdlauncherHabilitarConsola() {
		return "تمكين وحدة التحكم";
	}

	@Override
	public String cdlauncherDescripcionCompleta() {
		return "" + "<b>أدوات التصحيح</b><br><br>" + "هنا يمكنك تفعيل وظائف متقدمة لتصحيح "
				+ Statics.nombre_cd.obtener() + " وألعابك.<br><br>"
				+ "يُوصى بتمكين وحدة تحكم التطوير للحصول على معلومات مفصلة، وتتبعات، وتشخيصات أثناء التحليل.<br><br>"
				+ "إذا كنت بحاجة إلى اختبار خادم متعدد اللاعبين في الوضع عبر الإنترنت، فقد يكون من الضروري السماح بنقل رمز الوصول (token de acceso) إلى عملية "
				+ Statics.nombre_cd.obtener() + " من إعدادات الخصوصية. "
				+ "وهذا عادةً <b>غير موصى به</b> في الحالات الأخرى.<br><br>"
				+ "تعليمات كاملة: <a href='https://example.com'>رابط!</a>";
	}

	@Override
	public String nombreSimpleCloudsIncompatibilidadShaders() {
		return "عدم التوافق: Simple Clouds مقابل الظلال (Shaders)";
	}

	@Override
	public String mensajeSimpleCloudsIncompatibilidadShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف عدم توافق بين Simple Clouds وحزم الظلال (shaders).</b>"
				+ "<p>Simple Clouds غير متوافق مع إضافات الظلال (Iris/Oculus) عند تثبيت Distant Horizons.</p>"
				+ "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>"
				+ "<li>احذف <b>Simple Clouds</b> إذا كنت ترغب في استخدام الظلال.</li>"
				+ "<li>أو قم بإلغاء تثبيت <b>Iris أو Oculus</b> إذا كنت تفضل الاحتفاظ بـ Simple Clouds.</li>" + "</ul>"
				+ "<p>هذا القيد ناتج عن إضافة Simple Clouds نفسها ولا يمكن حله دون تعديل كودها.</p>";
	}

	@Override
	public String colorBotonBaraLateral() {
		return "لون زر الشريط الجانبي";
	}

	@Override
	public String profilerTitulo() {
		return "مُحلِّل الأداء (Profiler)";
	}

	@Override
	public String profilerDescripcion() {
		return "أداة تحليل الأداء مبنية على التلاؤم والعينة.";
	}

	@Override
	public String profilerIniciar() {
		return "ابدأ";
	}

	@Override
	public String profilerDetener() {
		return "أوقف";
	}

	@Override
	public String profilerLimpiar() {
		return "امسح";
	}

	@Override
	public String profilerEstadoIniciado() {
		return "تم تشغيل مُحلِّل الأداء.";
	}

	@Override
	public String profilerEstadoDetenido() {
		return "تم إيقاف مُحلِّل الأداء.";
	}

	@Override
	public String profilerMuestraHilo(String nombreHilo) {
		return "تم استلام عينة من الخيط: " + nombreHilo;
	}

	@Override
	public String samplerDescripcion() {
		return "أخذ عيّنات دورية من المكدسات (stacks) للكشف عن الاختناقات وحالات القفل.";
	}

	@Override
	public String entrarAlJuego() {
		return "الدخول إلى اللعبة";
	}

	@Override
	public String nombreRutaCaracteresInvalidos() {
		return "مسار غير صالح: أحرف غير مسموح بها";
	}

	@Override
	public String mensajeRutaCaracteresInvalidos() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في مسار النظام.</b>"
				+ "<p>تعذّر تشغيل ماينكرافت بسبب وجود أحرف غير قانونية في اسم مجلد.</p>"
				+ "<p>اكتشف النظام حرفًا غير صالح في المسار (مثل: ':' أو رموز خاصة أخرى).</p>"
				+ "<p><b>الحل الموصى به:</b></p>" + "<ul>" + "<li>غيّر اسم مجلد المثيل أو الملف الشخصي.</li>"
				+ "<li>استخدم فقط أحرف ASCII الأساسية (A-Z، a-z، 0-9).</li>"
				+ "<li>لا تستخدم علامات التشكيل، الرموز الخاصة، المسافات المشكوك فيها، أو الرموز التعبيرية (emojis).</li>"
				+ "</ul>" + "<p>مثال صحيح: <b>MiInstancia1</b></p>"
				+ "<p>مثال خاطئ: <b>Instancia🔥</b> أو <b>Instancia:Mod</b></p>";
	}

	@Override
	public String nombreTwilightForestIntelShaders() {
		return "تعطل: Twilight Forest + سواقات إنتل";
	}

	@Override
	public String mensajeTwilightForestIntelShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خلل في الظلال (shaders) الخاصة بـ Twilight Forest مع وحدات معالجة الرسومات من إنتل.</b>"
				+ "<p>يرتبط هذا الخطأ بسواقات الرسوميات من إنتل أثناء تحميل ظلال تعديل Twilight Forest.</p>"
				+ "<p>يحدث العطل داخل السواق (igxelpicd64) وليس مشكلة مباشرة في التعديل أو ماينكرافت.</p>"
				+ "<p><b>الحلول الموصى بها:</b></p>" + "<ul>" + "<li>قم بتحديث سواقات إنتل إلى أحدث إصدار متاح.</li>"
				+ "<li>جرّب تحديدًا الإصدارات 31.0.101.8331 أو 31.0.101.8247 WHQL، التي ذُكر أنها لا تعاني من هذه المشكلة.</li>"
				+ "</ul>" + "<p>المتابعة الرسمية للمشكلة:</p>"
				+ "<p><a href='https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273'>"
				+ "https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273</a></p>"
				+ "<p><b>ملاحظة:</b> قد لا تتلقى بعض وحدات معالجة الرسومات القديمة من إنتل تحديثات تحل هذه المشكلة.</p>";
	}

	@Override
	public String nombreForgeLanguageProviderNoCarga() {
		return "فورج: تعذّر تحميل مزوّد اللغة";
	}

	@Override
	public String mensajeForgeLanguageProviderNoCarga(String provider) {
		String providerTexto = (provider == null || provider.isEmpty()) ? "مزوّد غير معروف" : provider;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تعذّر على Forge تحميل مزوّد لغة.</b>" + "<p>حدث خطأ أثناء تهيئة IModLanguageProvider.</p>"
				+ "<p><b>المزوّد الذي فشل:</b> " + providerTexto + "</p>" + "<p>يحدث هذا المشكل عادةً عندما:</p>"
				+ "<ul>" + "<li>تنقص مكتبة مطلوبة (مثل Kotlin for Forge).</li>"
				+ "<li>لا تكون نسخة الإضافة متوافقة مع نسختك من Forge.</li>" + "<li>يكون ملف الإضافة تالفًا.</li>"
				+ "</ul>" + "<p><b>الحلول الموصى بها:</b></p>" + "<ul>" + "<li>أعد تثبيت الإضافة ذات الصلة.</li>"
				+ "<li>تأكد من تثبيت جميع التبعيات المطلوبة.</li>"
				+ "<li>تحقق من استخدام نسخ متوافقة مع إصدار Forge الحالي لديك.</li>" + "</ul>";
	}

	@Override
	public String nombreLetsDoCompatInterceptApply() {
		return "تعطل: Lets Do Compat (اعتراض RecipeManager)";
	}

	@Override
	public String mensajeLetsDoCompatInterceptApply() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعطل في Lets Do Compat (interceptApply).</b>" + "<p>يحدث الخطأ داخل تحويل طريقة "
				+ "<b>RecipeManager.interceptApply</b> الذي ينفذه Lets Do Compat.</p>" + "<p>هذا عادةً ما يشير إلى:</p>"
				+ "<ul>" + "<li>عدم توافق بين Lets Do Compat وإضافة أخرى تُعدّل الوصفات.</li>"
				+ "<li>استخدام إصدار غير متوافق مع نسخة ماينكرافت الخاصة بك.</li>"
				+ "<li>صراع بين المحولات (mixin/coremod).</li>" + "</ul>" + "<p><b>الحلول الموصى بها:</b></p>" + "<ul>"
				+ "<li>جرّب إزالة Lets Do Compat مؤقتًا لتأكيد وجود التعارض.</li>" + "</ul>";
	}

	@Override
	public String nombreJEIItemGroupCrash() {
		return "JEI: خلل في مجموعة العناصر (إضافة غير متوافقة)";
	}

	@Override
	public String mensajeJEIItemGroupCrash(java.util.Set<String> plugins) {
		String listaPlugins = (plugins == null || plugins.isEmpty()) ? "إضافة غير معروفة" : String.join(", ", plugins);
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "اكتشف JEI خللًا أثناء بناء مجموعة عناصر.</b>"
				+ "<p>تسبب أحد الإضافات أو أكثر في خطأ أثناء قيام JEI بإنشاء قائمة المكونات.</p>"
				+ "<p><b>المجموعات/الإضافات المتأثرة:</b> " + listaPlugins + "</p>" + "<p>هذا المشكل شائع عندما:</p>"
				+ "<ul>" + "<li>تكون إضافة JEI منفذة بشكل خاطئ أو قديمة.</li>"
				+ "<li>يوجد عدم توافق مع الإصدار الحالي من JEI.</li>"
				+ "<li>يتم استخدام Fabric API ويقوم أحد التعديلات بتسجيل Item Group الخاص به بشكل غير صحيح.</li>"
				+ "</ul>" + "<p><b>الحلول الموصى بها:</b></p>" + "<ul>" + "<li>قم بتحديث JEI والتعديلات المذكورة.</li>"
				+ "<li>احذف مؤقتًا الإضافات المتأثرة لتأكيد وجود التعارض.</li>"
				+ "<li>أبلغ مطوّر التعديل المعني عن الخطأ.</li>" + "</ul>"
				+ "<p>لن تظهر عناصر هذه المجموعات في قائمة المكونات حتى يتم حل المشكلة.</p>";
	}

	@Override
	public String nombreVersionInvalida() {
		return "نسخة تعديل غير صالحة (SemVer)";
	}

	@Override
	public String mensajeVersionInvalida(String version, String ubicacion) {
		String v = (version == null || version.isEmpty()) ? "غير معروفة" : version;
		String u = (ubicacion == null || ubicacion.isEmpty()) ? "تعذّر تحديد موقع التعديل" : ubicacion;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف نسخة غير صالحة من التعديل.</b>" + "<p>النسخة <b>" + v
				+ "</b> لا تتوافق مع تنسيق SemVer الصحيح.</p>"
				+ "<p>يشير الخطأ إلى إصدار تجريبي فارغ (ينتهي بـ '+').</p>" + "<p><b>التعديل المسؤول:</b><br>" + u
				+ "</p>" + "<p><b>الحل الموصى به:</b></p>" + "<ul>" + "<li>عدّل ملف التعديل وصحّح النسخة.</li>"
				+ "<li>احذف الرمز '+' النهائي إذا لم تكن هناك بيانات لاحقة.</li>"
				+ "<li>حدّث التعديل إلى نسخة مُصلَحة.</li>" + "</ul>";
	}

	@Override
	public String nombreJPMSIllegalAccess() {
		return "JPMS: وصول غير مصرّح به بين الوحدات";
	}

	@Override
	public String mensajeJPMSIllegalAccess(String claseOrigen, String moduloOrigen, String claseDestino,
			String moduloDestino) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف وصول غير مصرّح به بين الوحدات (JPMS).</b>"
				+ "<p>قام نظام وحدات جافا (JPMS) بحظر وصول بين صنفين.</p>" + "<p><b>الصنف الذي حاول الوصول:</b><br>"
				+ claseOrigen + " (وحدة: " + moduloOrigen + ")</p>" + "<p><b>الصنف المحظور:</b><br>" + claseDestino
				+ " (وحدة: " + moduloDestino + ")</p>" + "<p>يحدث هذا الخطأ عادةً عندما لا يُصرّح التعديل بشكل صحيح عن "
				+ "(exports أو opens) في ملفه module-info.java.</p>" + "<p><b>الأسباب المحتملة:</b></p>" + "<ul>"
				+ "<li>الوحدة لا تصدّر الحزمة المطلوبة.</li>"
				+ "<li>تفتقر التوجيهات إلى <b>opens</b> اللازمة للانعكاس (reflection).</li>"
				+ "<li>التعديل غير مهيأ بشكل صحيح لنظام JPMS.</li>" + "</ul>"
				+ "<p>يجب على مطوّر التعديل معالجة هذه المشكلة.</p>";
	}

	@Override
	public String nombreMixinClaseMalUbicada() {
		return "Mixin: صنف موضوع في حزمة mixin بشكل خاطئ";
	}

	@Override
	public String mensajeMixinClaseMalUbicada(String clase, String paquete, String archivoMixin) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم وضع صنف بشكل غير صحيح داخل حزمة Mixin.</b>" + "<p>وُضعت صنف عادي داخل حزمة مُعلَنة كـ mixin.</p>"
				+ "<p><b>الصنف المتعارض:</b><br>" + clase + "</p>" + "<p><b>حزمة الـ mixin المعلَنة:</b><br>" + paquete
				+ "</p>" + "<p><b>ملف الـ mixins المسؤول:</b><br>" + archivoMixin + "</p>"
				+ "<p>لا يجوز أن تكون الصنوف العادية داخل الحزمة المعرّفة في mixins.json.</p>"
				+ "<p>فقط الصنوف المُعلَّمة كـ mixin يجب أن توجد في تلك الحزمة.</p>"
				+ "<p><b>الحل للمطوّر:</b> انقل الصنوف العادية خارج حزمة الـ mixin "
				+ "أو صحّح إعدادات ملف mixins.json.</p>";
	}

	@Override
	public String problema_con_graficas_matrox() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف مشكلة مع سواقات GPU Matrox.</b>"
				+ "<p>يشير السجل إلى أن العطل حدث داخل مكتبة سواق Matrox.</p>"
				+ "<p>وحدات معالجة الرسومات Matrox (خاصة طرازي G200/G400 المستخدمين في الخوادم) "
				+ "ليست مصممة للعرض ثلاثي الأبعاد الحديث وقد لا تدعم إصدارات OpenGL المطلوبة من قبل ماينكرافت.</p>"
				+ "<p><b>الحلول الموصى بها:</b></p>" + "<ul>" + "<li>قم بتحديث سواق Matrox إلى أحدث إصدار متاح.</li>"
				+ "<li>ثبّت سواقات رسمية بدلًا من السواقات العامة التي يوفرها النظام.</li>"
				+ "<li>إذا كان الجهاز قديمًا، فاستخدم وحدة رسومات متوافقة مع OpenGL 3.2 أو أعلى.</li>" + "</ul>"
				+ "<p>في الخوادم، تُستخدم هذه الوحدات عادةً فقط لإخراج فيديو أساسي "
				+ "وليست للتطبيقات ثلاثية الأبعاد مثل ماينكرافت.</p>";
	}

	@Override
	public String nombreVulkanModNoEncuentraGPU() {
		return "VulkanMod: وحدة معالجة رسومات غير متوافقة";
	}

	@Override
	public String mensajeVulkanModNoEncuentraGPU() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "لم يتمكن VulkanMod من اكتشاف وحدة معالجة رسومات (GPU) متوافقة.</b>"
				+ "<p>حاول التعديل <b>VulkanMod</b> البدء باستخدام Vulkan، لكنه لم يعثر على وحدة رسومات تدعم Vulkan بشكل كافٍ.</p>"
				+ "<p>يحدث هذا عادةً عندما:</p>" + "<ul>" + "<li>لا تدعم وحدة الرسومات Vulkan.</li>"
				+ "<li>سواقات وحدة الرسومات قديمة أو مفقودة.</li>"
				+ "<li>يتم استخدام محول رسومات غير صحيح (مثل استخدام GPU مدمجة بدلًا من مخصصة).</li>" + "</ul>"
				+ "<p><b>الحلول الموصى بها:</b></p>" + "<ul>"
				+ "<li>قم بتحديث سواقات وحدة الرسومات إلى أحدث إصدار.</li>"
				+ "<li>تحقق من أن وحدة الرسومات الخاصة بك تدعم Vulkan.</li>"
				+ "<li>إذا كانت لديك وحدتا رسومات، فاجبر النظام على استخدام الوحدة المخصصة لتشغيل ماينكرافت.</li>"
				+ "<li>إذا كانت وحدتك لا تدعم Vulkan، فاحذف تعديل VulkanMod.</li>" + "</ul>";
	}

	@Override
	public String nombreRenderOutlineRendertypeInvalido() {
		return "نوع عرض غير صالح للإطار الخارجي (outline)";
	}

	@Override
	public String mensajeRenderOutlineRendertypeInvalido(boolean enchantDetectado) {
		String base = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حاول أحد التعديلات تطبيق إطار خارجي (outline) على نوع عرض (RenderType) غير متوافق.</b>"
				+ "<p>الخطأ كان:</p>" + "<code>Can't render an outline for this rendertype!</code>";

		if (enchantDetectado) {
			base += "<p><b>تم اكتشاف تعديل enchant-outline / better-enchants في التقرير.</b></p>"
					+ "<p>يُعرف هذا التعديل بأنه سبب لهذا المشكل في إصدارات ماينكرافت الحديثة.</p>"
					+ "<p><b>الحل الموصى به:</b> إزالة أو تحديث enchant-outline.</p>";
		} else {
			base += "<p>يرتبط هذا المشكل عادةً بالتعديلات التي تُعدّل العرض المرئي "
					+ "(مثل Entity Model Features، Entity Texture Features، Visuality أو تعارض مع Sodium).</p>"
					+ "<p><b>الحل الموصى به:</b> تحديث أو تعطيل تعديلات العرض واحدًا تلو الآخر.</p>";
		}

		return base;
	}

	@Override
	public String nombreDivineRPGDimensionalInventoryNPE() {
		return "DivineRPG – DimensionalInventory فارغ";
	}

	@Override
	public String mensajeDivineRPGDimensionalInventoryNPE() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حاول DivineRPG حفظ كائن DimensionalInventory فارغ.</b>" + "<p>أطلق اللعبة الخطأ التالي:</p>"
				+ "<code>Cannot invoke DimensionalInventory.saveInventory(...) because \"d\" is null</code>"
				+ "<p>هذا عبارة عن خلل معروف في DivineRPG مرتبط بنظام VetheanInventory.</p>"
				+ "<p><b>الحل الموصى به:</b></p>" + "<ul>" + "<li>انتقل إلى ملف إعدادات DivineRPG.</li>"
				+ "<li>عيّن <code>saferVetheanInventory=true</code></li>" + "<li>احفظ وأعد تشغيل اللعبة.</li>" + "</ul>"
				+ "<p>يوصى أيضًا بتحديث DivineRPG إذا كانت هناك نسخة أحدث متاحة.</p>";
	}

	@Override
	public String nombreRenderPassNoCerrado() {
		return "تعارض في Render Pass";
	}

	@Override
	public String mensajeRenderPassNoCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض في نظام العرض المرئي.</b>" + "<p>أطلق اللعبة الخطأ التالي:</p>"
				+ "<code>Close the existing render pass before performing additional commands</code>"
				+ "<p>يرتبط هذا الخطأ عادةً بتعارض بين إضافات العرض مثل "
				+ "Iris وOptiFine وVulkanMod أو غيرها التي تُعدّل مسار معالجة الرسوميات (graphics pipeline).</p>";
	}

	@Override
	public String nombreProblemaFeatherClient() {
		return "عطل داخلي في Feather Client";
	}

	@Override
	public String mensajeProblemaFeatherClientSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف عطل داخلي في Feather Client.</b>" + "<p>أطلق اللعبة الخطأ التالي:</p>"
				+ "<code>NoClassDefFoundError: feather/lib/sentry/Sentry</code>"
				+ "<p>هذا الخطأ ناتج عن Feather Client.</p>" + "<p>لا يُوصى باستخدام Feather للأسباب التالية:</p>"
				+ "<ul>" + "<li>يستخدم إصدارات مملوكة ومعدّلة من إضافات شهيرة.</li>"
				+ "<li>يُفسد التوافق مع Fabric القياسي.</li>"
				+ "<li>يعمل كحزمة إضافات جاهزة تحتوي على تعديلات داخلية.</li>"
				+ "<li>غالبًا ما يسبب تعارضات مع Sodium وتعديلات الأداء الأخرى.</li>" + "</ul>"
				+ "<p>يُوصى باستخدام تثبيت Fabric قياسي بدلًا من Feather.</p>";
	}

	@Override
	public String nombreConflictoIrisFlywheelCreate() {
		return "تعارض Iris + Flywheel (Create 6)";
	}

	@Override
	public String mensajeConflictoIrisFlywheelCreate() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض بين Iris وFlywheel في Create 6.</b>" + "<p>أطلق اللعبة الخطأ التالي:</p>"
				+ "<code>NoSuchFieldError: TESSELATION_SHADERS</code>"
				+ "<p>تم اكتشاف مراجع داخلية <code>$irisflw$</code>، " + "مما يشير إلى تعارض بين Iris وFlywheel.</p>"
				+ "<p>إن Iris Flywheel 2.0 لـ Create 6 متوافق رسميًا فقط مع NeoForge.</p>"
				+ "<p>إذا كنت تستخدم Forge أو Fabric، فقد تسبب هذه المجموعة هذا الخطأ.</p>";
	}

	@Override
	public String nombreModeloGeckoNoEncontrado() {
		return "نموذج GeckoLib غير موجود";
	}

	@Override
	public String mensajeModeloGeckoNoEncontrado(String modelo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "لم يتمكن أحد التعديلات من العثور على نموذج GeckoLib.</b>" + "<p>النموذج المتأثر:</p>" + "<code>"
				+ modelo + "</code>" + "<p>يحدث هذا الخطأ عندما لا يوجد ملف <code>.geo.json</code> "
				+ "أو كان مهيأً بشكل خاطئ داخل التعديل.</p>" + "<p>الأسباب المحتملة:</p>" + "<ul>"
				+ "<li>تم حذف النموذج لكنه لا يزال مُشارًا إليه.</li>" + "<li>خطأ في مسار الملف.</li>"
				+ "<li>الملف مفقود من داخل الـ JAR.</li>" + "<li>نسخة غير متوافقة من التعديل.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaAnimacionCobblemon() {
		return "Cobblemon – تحريك غير موجود";
	}

	@Override
	public String mensajeAnimacionCobblemon(String animacion, String grupo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حاول Cobblemon تشغيل تحريك غير موجود.</b>" + "<p>التحريك:</p>" + "<code>" + animacion + "</code>"
				+ "<p>المجموعة:</p>" + "<code>" + grupo + "</code>" + "<p>يحدث هذا الخطأ عادةً عندما:</p>" + "<ul>"
				+ "<li>تُمزج إصدارات غير متوافقة من Cobblemon.</li>"
				+ "<li>لا يتطابق الملحق (addon) مع الإصدار المثبّت.</li>" + "<li>تنقص موارد أو تحركات داخلية.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreProblemaLunarClient() {
		return "عطل داخلي في Lunar Client";
	}

	@Override
	public String mensajeProblemaLunarClient() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف عطل داخلي في Lunar Client.</b>"
				+ "<p>الخطأ ناتج عن العميل Lunar نفسه، وليس من اللعبة الأساسية ولا من الإضافات.</p>"
				+ "<p>يستخدم Lunar Client تعديلات داخلية ومخصصة قد تسبب "
				+ "عدم توافق مع الإضافات أو التهيئة المحددة.</p>" + "<p>يُوصى بتجربة تثبيت قياسي لماينكرافت "
				+ "لاستبعاد المشاكل الناتجة عن العميل نفسه.</p>";
	}

	@Override
	public String nombreAccesoIlegalMod() {
		return "وصول غير مصرّح به إلى طريقة أو حقل";
	}

	@Override
	public String mensajeAccesoIlegalMod(String clase, String miembro) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "حاول أحد التعديلات الوصول إلى طريقة أو حقل محمي/خاص.</b>" + "<p>الصنف المسؤول:</p>" + "<code>"
				+ clase + "</code>" + "<p>العضو الذي تم الوصول إليه:</p>" + "<code>" + miembro + "</code>"
				+ "<p>يحدث هذا الخطأ عادةً عندما:</p>" + "<ul>" + "<li>تم تجميع التعديل لإصدار آخر من ماينكرافت.</li>"
				+ "<li>يوجد خلط بين mappings غير متوافقة.</li>" + "<li>التعديل قديم.</li>"
				+ "<li>يتم استخدام محمل غير صحيح (Fabric/Forge/NeoForge).</li>" + "</ul>";
	}

	@Override
	public String mensajeErrorCargaFuncionDatapack(String nombreFuncion) {
		String funcion = nombreFuncion == null || nombreFuncion.isEmpty() ? ""
				: " <code>" + nombreFuncion + "</code>";
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia()
				+ "'>تعذر تحميل وظيفة datapack" + funcion + ".</b>";
	}

	@Override
	public String nombreErrorCargaFuncionDatapack() {
		return "خطأ في تحميل وظيفة datapack";
	}

	@Override
	public String nombreErrorParseoDataPack() {
		return "خطأ في تحميل datapack/resourcepack";
	}

	@Override
	public String mensajeErrorCargaDatapacks() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>تعذر على Minecraft تحميل حزم البيانات، ولا يمكن للخادم متابعة التشغيل.</b>";
	}

	@Override
	public String nombreErrorCargaDatapacks() {
		return "فشل تحميل حزم البيانات";
	}

	@Override
	public String mensajeErrorParseoDataPack(String archivo, String pack) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "فشل تحميل حزمة بيانات (datapack) أو حزمة موارد (resourcepack).</b>" + "<p>الملف المتعارض:</p>"
				+ "<code>" + archivo + "</code>" + "<p>الحزمة:</p>" + "<code>" + pack + "</code>"
				+ "<p>لم يتمكن اللعبة من تحليل هذا الملف، مما تسبب في أخطاء تحميل السجل (registry).</p>"
				+ "<p>يرجع هذا المشكل عادةً إلى:</p>" + "<ul>" + "<li>JSON غير صحيح التنسيق.</li>"
				+ "<li>نسخة الحزمة غير متوافقة.</li>" + "<li>الحزمة قديمة بالنسبة لإصدار اللعبة الحالي.</li>"
				+ "<li>تعارض بين حزم البيانات (datapacks).</li>" + "</ul>";
	}

	@Override
	public String nombreErrorCompilacionShader() {
		return "خطأ في تجميع الظلال (shader)";
	}

	@Override
	public String mensajeErrorCompilacionShader() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "فشل تجميع أحد الظلال (shader).</b>" + "<p>لم يتمكن اللعبة من تجميع أحد الظلال النشطة.</p>"
				+ "<p>يرتبط هذا المشكل عادةً بـ Sodium أو Iris أو حزم ظلال غير متوافقة.</p>" + "<p>التوصيات:</p>"
				+ "<ul>" + "<li>جرّب ظلًا مختلفًا.</li>" + "<li>عطّل الظلال مؤقتًا.</li>"
				+ "<li>حدّث سواقات وحدة معالجة الرسومات (GPU).</li>"
				+ "<li>إذا استمر المشكل، جرّب تشغيل اللعبة بدون Sodium.</li>" + "</ul>";
	}

	public String nombreErrorCreacionModelo() {
		return "خطأ في إنشاء أو تحميل نموذج";
	}

	public String mensajeErrorCreacionModelo(String modelo) {
		StringBuilder sb = new StringBuilder();
		sb.append("<p>حدث خطأ أثناء محاولة إنشاء أو تحميل نموذج من ماينكرافت.</p>");
		if (modelo != null && !modelo.isEmpty()) {
			sb.append("<p>النموذج المتأثر: <code>").append(modelo).append("</code></p>");
		}
		sb.append("<p>يحدث هذا النوع من الأخطاء عادةً عندما:</p>");
		sb.append("<ul>");
		sb.append("<li>يحتوي أحد التعديلات على نموذج مهيأ بشكل خاطئ.</li>");
		sb.append("<li>يكون نموذج JSON تالفًا أو غير مكتمل.</li>");
		sb.append("<li>يوجد تعارض بين تعديلات تُعدّل النماذج أو العرض المرئي.</li>");
		sb.append("<li>يحتوي حزمة موارد أو حزمة بيانات على نماذج غير متوافقة.</li>");
		sb.append("</ul>");
		sb.append("<p>حاول تحديد التعديل أو حزمة الموارد التي توفر النموذج المشار إليه.</p>");
		return sb.toString();
	}

	public String posibleConflictoCoolerAnimations() {
		StringBuilder sb = new StringBuilder();
		sb.append("<p><b>سبب محتمل تم اكتشافه:</b></p>");
		sb.append("<p>تم اكتشاف نشاط التعديل <b>Cooler Animations</b> في السجل.</p>");
		sb.append(
				"<p>يُعدّل هذا التعديل نظام الرسوم المتحركة والنماذج، وقد يسبب في بعض الحالات أخطاء في تحميل النماذج.</p>");
		sb.append("<p>إذا استمر المشكل، جرّب تشغيل اللعبة بدون Cooler Animations للتحقق مما إذا اختفى الخطأ.</p>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaStarlight() {
		return "مشكلة مع Starlight";
	}

	@Override
	public String problemaBlockStarlightEngineDetectado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ مرتبط بـ Starlight.</b>"
				+ "<p>حدث الخطأ داخل <code>BlockStarLightEngine.initNibble</code>.</p>"
				+ "<p>هذا يشير إلى خلل في محرك الإضاءة الخاص بالتعديل <b>Starlight</b>.</p>"
				+ "<p>Starlight هو تعديل يُعدّل نظام الإضاءة في ماينكرافت بالكامل، وهو معروف بأنه يسبب مشاكل متنوعة في بعض بيئات التعديلات.</p>"
				+ "<p>هذا مجرد واحد من عدة أخطاء معروفة مرتبطة بـ Starlight.</p>"
				+ "<p>إذا استمر المشكل، جرّب تشغيل اللعبة بدون Starlight.</p>";
	}

	@Override
	public String nombreProblemaAAAParticlesEffekseer() {
		return "مشكلة مع AAAParticles / Effekseer";
	}

	@Override
	public String problemaAAAParticlesEffekseer() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعطل أصلي مرتبط بـ Effekseer.</b>"
				+ "<p>حدث الخطأ داخل المكتبة الأصلية <code>EffekseerNativeForJava</code>.</p>"
				+ "<p>تُستخدم هذه المكتبة بواسطة التعديل <b>AAAParticles</b> المطور من قبل ChloePrime.</p>"
				+ "<p>عادةً ما تشير الأعطال في المكتبات الأصلية إلى مشاكل داخل التعديل نفسه أو في تبعياته الأصلية.</p>"
				+ "<p>إذا استمر المشكل، جرّب تشغيل اللعبة بدون AAAParticles.</p>";
	}

	// Arabic (العربية)
	@Override
	public String javaProblematica() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف انهيار أصلي في بيئة تشغيل Java (JVM).</b>"
				+ "<p>يحدث هذا النوع من الأخطاء داخل آلة Java الافتراضية نفسها (على سبيل المثال، في <code>jvm.dll</code> أو <code>libjvm.so</code>، إلخ)، "
				+ "ولا يسببه بالضرورة أحد الـ mods.</p>"
				+ "<p>على الرغم من أنه في حالات نادرة قد ينشأ عن mods تستخدم مكتبات أصلية غير متوافقة، "
				+ "<b>إلا أن الأرجح بكثير أنه يرجع إلى نسخة معيبة أو تالفة أو قديمة من JVM</b>.</p>"
				+ "<p>هذا شائع بشكل خاص إذا كنت تستخدم بناءً قديمًا أو غير رسمي لنسخة Java الخاصة بك (على سبيل المثال، إصدارات مجتمعية بدون دعم).</p>"
				+ "<p><b>نوصي باستخدام JVM موثوق ومُدار:</b></p>" + "<ul>"
				+ "<li><b>Red Hat Build of OpenJDK</b> (مستقر، مختبر جيدًا، مثالي لـ Windows/Linux)</li>"
				+ "<li><b>OpenLogic OpenJDK</b> (دعم متعدد المنصات، بما في ذلك macOS Intel)</li>"
				+ "<li><b>Azul Zulu</b> (معتمد، مع دعم LTS مجاني)</li>"
				+ "<li><b>Oracle JDK</b> (رسمي، مع تحديثات منتظمة)</li>" + "</ul>"
				+ "<p>تجنب الإصدارات غير المعروفة أو المخصصة أو القديمة جدًا، حيث قد تحتوي على أخطاء حرجة في محرك JVM.</p>"
				+ "<p><b>هل تستخدم Prism Launcher أو TLauncher؟</b> من السهل جدًا إعداد JVM مخصص: "
				+ "في Prism Launcher، اذهب إلى <i>Instalaciones</i> → <i>Editar instancia</i> → <i>Configuración de Java</i>; "
				+ "في TLauncher، اذهب إلى <i>Settings</i> → <i>Java Settings</i> وحدد مسار JDK/JRE الذي قمت بتنزيله. "
				+ "من الممكن أيضًا أن يعاني جامع القمامة الخاص بك من مشاكل؛ في هذه الحالة، يجب عليك التبديل إلى ZGC."

				+ "لست بحاجة إلى تغيير JVM الخاص بالنظام!</p>";
	}

	@Override
	public String nombreProblemaParanoiaC2ME() {
		return "تعارض بين Paranoia وC2ME";
	}

	@Override
	public String problemaParanoiaC2ME() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعارض بين تعديلي Paranoia وC2ME.</b>"
				+ "<p>يشير الخطأ إلى أن <code>ThreadLocalRandom</code> تم الوصول إليه من خيط غير صحيح.</p>"
				+ "<p>يحدث هذا عادةً عندما يُنفّذ التعديل <b>Paranoia</b> كودًا غير آمن للخيوط المتعددة، بينما يقوم <b>C2ME</b> بتحسينات متعددة الخيوط.</p>"
				+ "<p>هذا النوع من التعارض شائع مع التعديلات المصنوعة بـ MCreator.</p>"
				+ "<p>إذا استمر المشكل، جرّب تشغيل اللعبة بدون Paranoia أو عطّل C2ME.</p>";
	}

	@Override
	public String nombreProblemaAssetsDirFaltante() {
		return "مجلد assets الخاص بـ ماينكرافت مفقود";
	}

	@Override
	public String problemaAssetsDirFaltante() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "لم يتمكن ماينكرافت من تحديد موقع مجلد assets.</b>"
				+ "<p>حاول المشغّل بدء اللعبة باستخدام مسار assets غير صالح.</p>"
				+ "<p>يعني ذلك أن ملفات موارد اللعبة (assets) غير موجودة أو لم تُثبّت بشكل صحيح.</p>"
				+ "<p>يحدث هذا المشكل عادةً مع تنصيبات خاطئة لماينكرافت أو مشغّلات سيئة التهيئة.</p>"
				+ "<p>قد يحدث أيضًا عند استخدام مشغّلات غير رسمية تتعامل مع assets بشكل خاطئ، مثل FreshCraft.</p>"
				+ "<p>إذا استمر المشكل، جرّب إعادة تثبيت حزمة التعديلات أو ابدأ اللعبة من خلال مشغّل رسمي أو موثوق.</p>";
	}

	@Override
	public String dependenciaInstalar(String dependencia, String version) {
		return "تثبيت " + dependencia + " الإصدار " + version + " أو أحدث";
	}

	@Override
	public String dependenciaReemplazarRango(String dependencia, String min, String max) {
		return "استبدال " + dependencia + " بإصدار بين " + min + " و " + max;
	}

	@Override
	public String dependenciaFaltanteMinima(String mod, String dependencia, String version) {
		return "تعديل " + mod + " يتطلب " + dependencia + " الحد الأدنى للإصدار " + version;
	}

	@Override
	public String dependenciaFaltanteWildcard(String mod, String dependencia, String version) {
		return "تعديل " + mod + " يتطلب " + dependencia + " الإصدار " + version;
	}

	@Override
	public String dependenciaVersionIncorrecta(String mod, String dependencia, String min, String max, String actual) {

		return "تعديل " + mod + " يتطلب " + dependencia + " بين " + min + " و " + max + " (الحالي: " + actual + ")";
	}

	@Override
	public String nombreProblemaCupboardVersion() {
		return "إصدار غير متوافق من Cupboard";
	}

	@Override
	public String problemaCupboardVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف تعطل ناتج عن إصدار قديم من Cupboard.</b>"
				+ "<p>يحدث الخطأ داخل <code>ClientConfigCompat.setupNeoforge</code> لأن "
				+ "<code>ModList.get()</code> ترجع <code>null</code>.</p>"
				+ "<p>هذه مشكلة معروفة في الإصدارات القديمة من مود <b>Cupboard</b>.</p>"
				+ "<p>الإصدارات القديمة مثل <b>3.2</b> تحتوي على هذا الخلل.</p>"
				+ "<p><b>الحل:</b> قم بتحديث Cupboard إلى الإصدار <b>3.5</b> أو أحدث.</p>";
	}

	@Override
	public String fmlEarlyWindowMacOSOpenGL() {
		return "السبب هو أنك تستخدم macOS واللعبة تحاول استخدام OpenGL، وهو غير مدعوم في إصدارات macOS الحديثة. "
				+ "تحتاج إلى استخدام إصدار من Minecraft يدعم Metal أو استخدام Linux إذا كان لديك MacIntel أو M1 أو M2 ولكن ليس M3+ أو Neo.";
	}

	@Override
	public String nombreAnimacionGeckoNoEncontrada() {
		return "لم يتم العثور على حركة GeckoLib";
	}

	@Override
	public String mensajeAnimacionGeckoNoEncontrada(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "فشل مود في تحميل ملف حركة لـ GeckoLib.</b>" + "<p>الملف المتأثر:</p>" + "<code>" + archivo
				+ "</code>" + "<p>يحدث هذا الخطأ عندما لا يوجد ملف الحركة <code>.json</code>، "
				+ "أو يحتوي على أخطاء في الصياغة، أو أن المسار غير صحيح.</p>" + "<p>الأسباب المحتملة:</p>" + "<ul>"
				+ "<li>تم حذف الملف لكنه لا يزال مُشاراً إليه في الكود.</li>" + "<li>خطأ في الصياغة داخل ملف JSON.</li>"
				+ "<li>مسار غير صحيح مُعرّف في سجل المود.</li>" + "<li>تضارب في التبعيات أو إصدار غير متوافق.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreAnimacionGeckoInexiste() {
		return "لم يتم العثور على حركة GeckoLib";
	}

	@Override
	public String mensajeAnimacionGeckoInexiste(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "لم تتمكن إضافة من العثور على ملف حركة GeckoLib.</b>" + "<p>الملف المتأثر:</p>" + "<code>" + archivo
				+ "</code>" + "<p>يحدث هذا الخطأ عندما يحاول GeckoLib تحميل حركة غير موجودة في المسار المحدد. "
				+ "على عكس خطأ التحميل (بناء الجملة)، يشير هذا الخطأ إلى أن الملف مفقود فعليًا أو أن المسار خاطئ.</p>"
				+ "<p>الأسباب المحتملة:</p>" + "<ul>"
				+ "<li>تم حذف ملف <code>.json</code> أو لم يتم تضمينه في ملف JAR النهائي للإضافة.</li>"
				+ "<li>خطأ مطبعي في المسار المحدد في الكود (على سبيل المثال: 'animations' مقابل 'animaciones').</li>"
				+ "<li>تناقض بين الأحرف الكبيرة والصغيرة (نظام تشغيل الخادم هو Linux (حساس) والتطوير كان على Windows (غير حساس)).</li>"
				+ "<li>الإضافة غير محدثة بالكامل أو اعتمادياتها تالفة.</li>" + "</ul>";
	}

	@Override
	public String nombreRegistroDuplicadoObjeto() {
		return "تعارض في التسجيل المكرر";
	}

	@Override
	public String mensajeRegistroDuplicadoObjeto(String mod1, String mod2, String objeto) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية: النص الوصفي فقط يحمل لون الخطأ
		String mensajeBase = "<span style='color:#" + color + "'>تعارض حرج: تمت محاولة تسجيل كائن مرتين. "
				+ "الإضافتان </span>" + mod1 + "<span style='color:#" + color + "'> و </span>" + mod2
				+ "<span style='color:#" + color + "'> تحاولان تسجيل نفس الكائن. " + "الكائن المتعارض: </span>" + objeto
				+ "<br><br>";

		// تعليمات الإصلاح
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "يحدث هذا عادةً عندما تضيف إضافتان مختلفتان كائنًا بنفس الاسم "
				+ "في نفس namespace، أو عندما يكون هناك خطأ في كود إحدى الإضافات.<br><br>"
				+ "<b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>تحقق مما إذا كانت إحدى الإضافات تحديثًا أو فرعًا للأخرى.</li>"
				+ "<li>حاول حذف إحدى الإضافتين المتعارضتين.</li>"
				+ "<li>راجع ملفات تكوين كلتا الإضافتين لمعرفة ما إذا كان يمكنك تغيير معرف الكائن (ID).</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreFalloFabricRenderingAPI() {
		return "وحدة واجهة تقديم Fabric Rendering API مفقودة";
	}

	@Override
	public String mensajeFalloFabricRenderingAPI() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color
				+ "'>فشِل أحد الإضافات (عادةً Porting Lib أو الإضافات المعتمدة عليه) لأن </span>"
				+ "Fabric Rendering API<span style='color:#" + color + "'> غير متوفرة.</span><br><br>";

		// تعليمات الإصلاح (محدثة للإصدارات الحديثة حيث أصبح Indium قديماً)
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>الحل الموصى به:</b><br>"
				+ "تقترح الرسالة تثبيت Indium، لكن هذه الإضافة أصبحت قديمة في الإصدارات الحديثة من اللعبة.<br>" + "<ul>"
				+ "<li><b>حدّث Sodium</b> إلى الإصدار <b>0.6.0</b> أو أحدث (هذا الإصدار يتضمن الدعم اللازم).</li>"
				+ "<li>تأكد من تثبيت <b>Fabric API</b> إذا لم يكن مثبتًا بعد.</li>"
				+ "<li>إذا كنت تستخدم إصدارًا قديمًا من اللعبة (1.20.6 أو أقدم)، فقم بتثبيت Indium.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreRestriccionesDependenciaNoCumplidas() {
		return "قيود الاعتماديات غير مُستوفاة";
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad, List<String[]> conflictos) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>تم العثور على </span>" + cantidad
				+ "<span style='color:#" + color + "'> قيود اعتماديات غير مُستوفاة.</span><br><br>";

		// بناء قائمة التعارضات
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictos != null && !conflictos.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>تم اكتشاف تعارضات في الملفات التالية:</span><br><ul>");
			for (String[] par : conflictos) {
				String dep = par[0]; // الاعتمادية
				String jar = par[1]; // ملف JAR
				// المتغير باللون الافتراضي، النص الثابت بلون الخطأ
				listaDetalle.append("<li>").append("<span style='color:#").append(color).append("'>الملف: </span>")
						.append(jar).append("<br><span style='color:#").append(color).append("'>يتطلب: </span>")
						.append(dep).append("</li>");
			}
			listaDetalle.append("</ul><br>");
		}

		// تعليمات الإصلاح
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "يحدث هذا عندما تتطلب إضافتان أو أكثر إصدارات مختلفة وغير متوافقة من نفس المكتبة الداخلية.<br><br>"
				+ "<b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>حاول تحديث أو حذف الإضافات المدرجة أعلاه لحل عدم التوافق.</li>"
				+ "<li>إذا لم تجد إصدارًا متوافقًا، يمكنك محاولة تحرير ملف <code>mods.toml</code> يدويًا داخل ملف JAR للإضافة (باستخدام برنامج ضغط مثل WinRAR أو 7-Zip) لتغيير أو إزالة قيد الإصدار، على الرغم من أن هذا قد يتسبب في عدم الاستقرار.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad,
			Map<String, List<String>> conflictosPorMod) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>تم العثور على </span>" + cantidad
				+ "<span style='color:#" + color + "'> قيود اعتماديات غير مُستوفاة.</span><br><br>";

		// بناء القائمة المجمعة حسب الإضافة
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictosPorMod != null && !conflictosPorMod.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>الإضافات المتورطة والاعتماديات المطلوبة:</span><br><ul>");

			for (Map.Entry<String, List<String>> entry : conflictosPorMod.entrySet()) {
				String archivo = entry.getKey();
				List<String> dependencias = entry.getValue();

				// اسم الإضافة (اللون الافتراضي)
				listaDetalle.append("<li><b>").append(archivo).append("</b>");

				// قائمة الاعتماديات لهذه الإضافة
				listaDetalle.append("<ul>");
				for (String dep : dependencias) {
					// الاعتمادية (اللون الافتراضي)
					listaDetalle.append("<li>").append(dep).append("</li>");
				}
				listaDetalle.append("</ul></li>");
			}
			listaDetalle.append("</ul><br>");
		} else {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>تعذر تحديد الملفات المحددة من السجل.</span><br>");
		}

		// تعليمات الإصلاح
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "يحدث هذا الخطأ عندما تتضمن الإضافات إصدارات داخلية من المكتبات (JarInJar) غير متوافقة مع بعضها البعض.<br><br>"
				+ "<b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>راجع القائمة أعلاه لتحديد الإضافات التي تطلب إصدارات مختلفة من نفس المكتبة.</li>"
				+ "<li>حاول تحديث كلتا الإضافتين إلى أحدث إصداراتهما.</li>"
				+ "<li>كملاذ أخير، يمكنك فتح ملف <code>.jar</code> للإضافة باستخدام برنامج ضغط (مثل WinRAR)، وتحرير <code>META-INF/mods.toml</code> وتعديل نطاق إصدار الاعتمادية يدويًا، على الرغم من أن هذا محفوف بالمخاطر وقد يُعطل الإضافة.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String nombreNeruinaOcultaAdvertencia() {
		return "Neruina يمنع التصحيح";
	}

	@Override
	public String mensajeNeruinaOcultaAdvertencia() {
		String color = Config.obtenerInstancia().obtenerColorAdvertencia();

		// التحذير الرئيسي
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>تحذير:</b> الإضافة <b>Neruina</b> تفشل في محاولة التعامل مع خطأ، مما يخفي السبب الحقيقي للتعطّل.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "غالبًا لا يكون Neruina ضروريًا ويُصعّب معرفة ما الذي يفشل حقًا. يُوصى بإزالته لأغراض التصحيح.</span><br><br>";

		// تعليمات الاسترداد
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>تعليمات الاسترداد:</b><br>"
				+ "1. **MCForge**: انتقل إلى '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: انتقل إلى 'config/neoforge-server.toml'.<br>"
				+ "   *(ملاحظة: في الألعاب المحلية/Singleplayer، توجد العوالم في مجلد 'saves')*.<br>"
				+ "3. غيّر **removeErroringBlockEntities** و **removeErroringEntities** إلى **true**.<br><br>"
				+ "<b>خيارات أخرى:</b><br>"
				+ "- **MCEdit**: استخدمه لحذف الكيان يدويًا عند الإحداثيات المُشار إليها.<br>"
				+ "- إذا استمر هذا الخطأ، فمن الممكن أن Neruina لا يعمل بشكل صحيح ويُنتج أخطاءً جديدة فحسب."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreApothicAttributeSinDueño() {
		return "خطأ في Apothic Attributes";
	}

	@Override
	public String mensajeApothicAttributeSinDueño(boolean chestCavityDetectado) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "اكتشف <b>Apothic Attributes</b> تعارضًا: تم تعديل <b>AttributeMap</b> دون تعيين مالك له.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "يحدث هذا عادةً عندما تحاول إضافة تعديل سمات كيان (مثل الصحة، الضرر، السرعة) "
				+ "في وقت غير مناسب أو بطريقة غير صحيحة.</span><br><br>";

		// ملاحظة محددة حول Chest Cavity
		String notaChestCavity = "";
		if (chestCavityDetectado) {
			notaChestCavity = "<span style='color:#" + color + "'>" + "<b>تم اكتشاف إضافة Chest Cavity في السجل.</b> "
					+ "هذه الإضافة سبب شائع لهذا الخطأ المحدد بسبب طريقة تعاملها مع سمات الكيانات.</span><br><br>";
		}

		// تعليمات الإصلاح
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>إذا كانت Chest Cavity مثبتة، حاول تحديثها أو إزالتها مؤقتًا للتحقق مما إذا كانت هي السبب.</li>"
				+ "<li>راجع ما إذا كانت هناك إضافات أخرى تعدّل سمات الكائنات وحاول تعطيلها.</li>"
				+ "<li>ابحث عن تحديثات لـ <b>Apothic Attributes</b> حيث قد يكون هذا خطأً تم إصلاحه في الإصدارات الحديثة.</li>"
				+ "</ul></span>";

		return mensajeBase + notaChestCavity + instrucciones;
	}

	@Override
	public String nombreErrorPotBlockEntity() {
		return "خطأ في DecoratedPot (Cataclysm)";
	}

	@Override
	public String mensajeErrorPotBlockEntity() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "حدث خطأ عدم توافق مع <b>DecoratedPotBlockEntity</b>.</span><br><br>" + "<span style='color:#" + color
				+ "'>" + "هذه مشكلة معروفة في الإصدار 1.19.2 من إضافة <b>L_Enders_Cataclysm</b>, "
				+ "حيث ينقص تنفيذ مطلوب من قبل اللعبة.</span><br><br>";

		// الحل
		String solucion = "<span style='color:#" + color + "'>" + "<b>الحل الموصى به:</b><br>"
				+ "قم بتثبيت إضافة <b>PotFix (Cataclysm Patch)</b> لإصلاح هذا الخطأ.<br>"
				+ "يمكنك تنزيله من هنا: <a href='https://www.curseforge.com/minecraft/mc-mods/potfix-cataclysm-patch'>CurseForge - PotFix</a>"
				+ "</span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorPreloadingTricks() {
		return "خطأ في Preloading Tricks";
	}

	@Override
	public String mensajeErrorPreloadingTricks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "تم اكتشاف تعارض سببه <b>Preloading Tricks</b>.</span><br><br>" + "<span style='color:#" + color
				+ "'>" + "الخطأ <i>ClassCastException: String cannot be cast to ModuleDescriptor</i> "
				+ "يشير إلى أن الإضافة تتلاعب بفئات نظام وحدات Java بشكل غير صحيح.</span><br><br>";

		// الشرح والحل
		String explicacion = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> هي إضافة مصممة أساسًا لـ <b>المطورين</b>. "
				+ "تقوم بإجراء عمليات معقدة لتعديل الفئات (mixins) في مرحلة مبكرة جدًا من تحميل اللعبة، "
				+ "مما قد يكسر الاستقرار بسهولة إذا كانت هناك تفاعلات أخرى.</span><br><br>" + "<span style='color:#"
				+ color + "'><b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>أزل إضافة <b>Preloading Tricks</b>. عادةً لا تكون ضرورية للعب على الخوادم العامة أو الحزم المستقرة.</li>"
				+ "<li>إذا كنت مطورًا وتحتاجها للاختبار، راجع إعدادات بيئتك.</li>" + "</ul></span>";

		return mensajeBase + explicacion;
	}

	@Override
	public String nombreErrorSimpleRadioLexiconfig() {
		return "عدم توافق Simple Radio / Lexiconfig";
	}

	@Override
	public String mensajeErrorSimpleRadioLexiconfig() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "تم اكتشاف تعارض بين <b>Simple Radio</b> و <b>Lexiconfig</b>.</span><br><br>" + "<span style='color:#"
				+ color + "'>"
				+ "يحدث الخطأ أثناء عملية 'shelveLexicons'، مما يشير إلى عدم توافق ثنائي بين المكتبتين.</span><br><br>";

		// الحل المحدد
		String solucion = "<span style='color:#" + color + "'>" + "<b>سبب معروف:</b><br>"
				+ "عادةً ما يكون Simple Radio مصممًا لإصدارات قديمة من Lexiconfig، بينما لديك إصدار أحدث مثبت.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>حاول استخدام إصدار أقدم من <b>Lexiconfig</b>.</li>"
				+ "<li>يُوصى بتجربة الإصدار <b>1.3.11</b> أو الأقدم، والتي تكون متوافقة عادةً مع Simple Radio.</li>"
				+ "<li>إذا استمرت المشكلة، تحقق مما إذا كان هناك تحديث متاح لـ Simple Radio.</li>" + "</ul></span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorMobAITweaks() {
		return "خطأ في Mob AI Tweaks";
	}

	@Override
	public String mensajeErrorMobAITweaks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// الرسالة الرئيسية
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "تم اكتشاف خطأ مرتبط بـ <b>Mob AI Tweaks</b>.</span><br><br>" + "<span style='color:#" + color + "'>"
				+ "ينشأ الخطأ من Mixin (<code>$mob-ai-tweaks$onSpawned</code>) يتدخل "
				+ "عندما تظهر كيان (spawnea). يشير هذا عادةً إلى تعارض مع إضافة أخرى "
				+ "تعدّل أيضًا سلوك ظهور الكائنات.</span><br><br>";

		// الحل
		String solucion = "<span style='color:#" + color + "'><b>الحل الموصى به:</b><br>" + "<ul>"
				+ "<li>حاول إزالة <b>Mob AI Tweaks</b> للتحقق مما إذا كانت عدم الاستقرار تختفي.</li>" + "</ul></span>";

		return mensajeBase + solucion;
	}

	public String nombre_verificacion_gpu() {
		return "فحص وحدة معالجة الرسومات (OpenGL / اختيار وحدة معالجة الرسومات)";
	}

	public String desactivar_parche_gpu() {
		return "تعطيل فحص وحدة معالجة الرسومات";
	}

	// ==================== CRASH ====================

	public String gpu_crash_posible() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>من الممكن أن يكون فحص وحدة معالجة الرسومات قد تسبب في إغلاق اللعبة.</b>";
	}

	public String gpu_crash_causas() {
		return "بدأ الفحص لكنه لم ينتهِ. يشير هذا عادةً إلى عطل في OpenGL أو في تعريفات الرسوميات.<br><br>"
				+ "الأسباب المحتملة:<br>" + "- تعريفات قديمة أو غير مستقرة<br>" + "- مشاكل مع OpenGL<br>"
				+ "- وحدات معالجة رسومات قديمة أو تكوينات هجينة";
	}

	public String gpu_crash_recomendaciones() {
		return "التوصيات:<br>" + "- تحديث تعريفات وحدة معالجة الرسومات<br>"
				+ "- فرض استخدام وحدة معالجة الرسومات المخصصة<br>" + "- تجنب البيئات عن بُعد أو الافتراضية";
	}

	// ==================== NO ÓPTIMA ====================

	public String gpu_no_optima() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>اللعبة لا تستخدم أفضل وحدة معالجة رسومات متوفرة.</b>";
	}

	public String gpu_no_optima_detalles() {
		return "قد يقلل هذا من الأداء (انخفاض معدل الإطارات في الثانية)، لكنه عادةً لا يتسبب في تعطل اللعبة بمفرده.";
	}

	public String gpu_recomendaciones_rendimiento() {
		return "التوصيات:<br>" + "- فرض وحدة معالجة الرسومات المخصصة في لوحة التحكم<br>"
				+ "- تهيئة Java/Minecraft في وضع الأداء العالي";
	}

	// ==================== GENERALES ====================

	public String gpu_nota_precision() {
		return "<b>ملاحظة:</b> نظام الكشف هذا ليس دقيقًا بنسبة 100%.";
	}

	public String gpu_consumo_energia() {
		return "وحدات معالجة الرسومات الأقوى تستهلك طاقة أكثر وقد تقلل من عمر البطارية في أجهزة الكمبيوتر المحمولة.";
	}

	public String gpu_parche_info() {
		return "يمكنك تعطيل هذا الفحص باستخدام زر الحل السريع.";
	}

	@Override
	public String nombreVerificacionRaptorLake() {
		return "تحذير استقرار وحدة المعالجة المركزية Intel الجيل 13/14";
	}

	@Override
	public String advertenciaRaptorLakeTitulo() {
		return "عدم استقرار محتمل في معالج Intel Raptor Lake";
	}

	@Override
	public String advertenciaRaptorLakeDetalle(String cpu, String microcode, String targetMicrocode) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "تم اكتشاف معالج " + cpu
				+ " برمز ميكروي " + microcode + "." + "</b> "
				+ "عانت معالجات Intel من الجيلين 13 و 14 من مشاكل عدم استقرار بسبب طلب جهد زائد، "
				+ "مما قد يقصر من العمر الافتراضي للمعالج.<br><br>"
				+ "يُوصى بتحديث الرمز الميكروي أو الـ BIOS للوحة الأم إلى إصدار يتضمن الرمز الميكروي <b>"
				+ targetMicrocode + "</b> أو أحدث. "
				+ "<b>تحذير:</b> تحديث الـ BIOS ينطوي على مخاطر إذا لم يتم بشكل صحيح.<br><br>"
				+ "<i>ملاحظة: من شبه المؤكد أن هذا ليس سبب تعطلك الحالي، إنه مجرد تنبيه إعلامي حول صحة العتاد.</i>";
	}

	@Override
	public String desactivarVerificacionRaptorLake() {
		return "لا تذكرني بهذا مرة أخرى";
	}

	@Override
	public String verArticuloRaptorLake(String fuente) {
		return "اقرأ المقال على " + fuente;
	}

	@Override
	public String tituloMixins() {
		return "مستكشف Mixins";
	}

	@Override
	public String mixinsBotonLateral() {
		return "Mixins";
	}

	@Override
	public String mixinsRaiz() {
		return "Mixins التي تم العثور عليها";
	}

	@Override
	public String mixinsTodosLosMods() {
		return "الكل";
	}

	@Override
	public String mixinsModConMixin() {
		return "إضافة تحتوي على mixins";
	}

	@Override
	public String mixinsTooltipCombo() {
		return "تصفية حسب الإضافة التي تحتوي على mixins";
	}

	@Override
	public String mixinsRecargar() {
		return "إعادة تحميل";
	}

	@Override
	public String mixinsDescompilarSeleccion() {
		return "إلغاء تجميع التحديد";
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
		return "Targets للطريقة";
	}

	@Override
	public String mixinsMetodos() {
		return "الطرق";
	}

	@Override
	public String mixinsCampos() {
		return "الحقول";
	}

	@Override
	public String mixinsCantidad() {
		return "عدد mixins";
	}

	@Override
	public String mixinsDetalleMixin() {
		return "تفاصيل mixin";
	}

	@Override
	public String mixinsDetalleTarget() {
		return "تفاصيل target";
	}

	@Override
	public String mixinsDetalleMetodo() {
		return "تفاصيل طريقة mixin";
	}

	@Override
	public String mixinsDetalleCampo() {
		return "تفاصيل حقل mixin";
	}

	@Override
	public String mixinsDetalleConflicto() {
		return "تفاصيل التعارض";
	}

	@Override
	public String mixinsBuscarConflictos() {
		return "البحث عن تعارضات محتملة";
	}

	@Override
	public String mixinsResultadosConflictos() {
		return "نتائج التعارضات";
	}

	@Override
	public String mixinsConflictosPosibles() {
		return "تعارضات محتملة";
	}

	@Override
	public String mixinsErrorDescompilar() {
		return "خطأ في إلغاء التجميع";
	}

	@Override
	public String mixinsColorPanel() {
		return "لون لوحة mixins";
	}

	@Override
	public String mixinsColorTexto() {
		return "لون نص mixins";
	}

	@Override
	public String mixinsColorTextoSuave() {
		return "لون النص الثانوي لـ mixins";
	}

	@Override
	public String mixinsAyudaUso1() {
		return "تعرض هذه الأداة الإضافات التي تحتوي على mixins من SpongePowered وتسمح بفحص classes و targets و methods و fields الخاصة بها.";
	}

	@Override
	public String mixinsAyudaUso2() {
		return "استخدم المحدد العلوي للتصفية حسب إضافة معينة أو لعرض جميع الإضافات التي تحتوي على mixins.";
	}

	@Override
	public String mixinsAyudaUso3() {
		return "وسع الشجرة لرؤية كل mixin، و classes الهدف، و methods المعلقة، و fields shadow.";
	}

	@Override
	public String mixinsAyudaUso4() {
		return "انقر بزر الماوس الأيمن على إضافة أو mixin أو target أو method أو field للبحث عن تعارضات محتملة مع mixins أخرى.";
	}

	@Override
	public String mixinsAyudaUso5() {
		return "يمكنك إلغاء تجميع التحديد الحالي أو نتيجة تعارض لفحص الكود المرتبط.";
	}

	@Override
	public String mixinsColorComboFondo() {
		return "لون خلفية محدّد الإضافات";
	}

	@Override
	public String mixinsColorAreaContenidoFondo() {
		return "لون خلفية لوحة التفاصيل";
	}

	@Override
	public String mixinsColorSeleccionTexto() {
		return "لون تحديد النص";
	}

	@Override
	public String mixinsColorSeleccionTextoActivo() {
		return "لون النص المحدد";
	}

	@Override
	public String mixinsColorAyudaTexto() {
		return "لون نص المساعدة";
	}

	@Override
	public String mixinsColorArbolFondo() {
		return "لون خلفية الشجرة";
	}

	@Override
	public String mixinsColorRendererSeleccionTexto() {
		return "لون النص المحدد في الشجرة";
	}

	@Override
	public String mixinsColorRendererSeleccionFondo() {
		return "لون الخلفية المحددة في الشجرة";
	}

	@Override
	public String mixinsColorRendererBordeSeleccion() {
		return "لون حدود التحديد في الشجرة";
	}

	@Override
	public String depmapTitulo() {
		return "خريطة الاعتماديات";
	}

	@Override
	public String depmapBotonLateral() {
		return "DepMap";
	}

	@Override
	public String depmapPestanaMapa() {
		return "الخريطة";
	}

	@Override
	public String depmapPestanaDependientes() {
		return "التبعيات";
	}

	@Override
	public String depmapRecargar() {
		return "إعادة تحميل";
	}

	@Override
	public String depmapDescompilarSeleccion() {
		return "إلغاء تجميع التحديد";
	}

	@Override
	public String depmapVerReferencias() {
		return "عرض المراجع";
	}

	@Override
	public String depmapDependencias() {
		return "الاعتماديات";
	}

	@Override
	public String depmapDependientes() {
		return "التبعيات";
	}

	@Override
	public String depmapDependiente() {
		return "تابع";
	}

	@Override
	public String depmapSinDependencias() {
		return "لا توجد تبعيات";
	}

	@Override
	public String depmapSeleccionarMod() {
		return "اختر الإضافة";
	}

	@Override
	public String depmapSeleccionarModBase() {
		return "الإضافة الأساسية";
	}

	@Override
	public String depmapSeleccionarDependiente() {
		return "الإضافة التابعة";
	}

	@Override
	public String depmapSeleccionarPaquete() {
		return "الحزمة";
	}

	@Override
	public String depmapComprobarNoAlineadas() {
		return "فحص غير المحاذاة";
	}

	@Override
	public String depmapResultadoNoAlineadas() {
		return "نتائج الاعتماديات غير المحاذاة";
	}

	@Override
	public String depmapClaseInexistente() {
		return "فئة غير موجودة";
	}

	@Override
	public String depmapClaseReferenciada() {
		return "فئة مرجعية";
	}

	@Override
	public String depmapOrigen() {
		return "المصدر";
	}

	@Override
	public String depmapDestino() {
		return "الوجهة";
	}

	@Override
	public String depmapDependenciaDetalle() {
		return "تفاصيل الاعتمادية";
	}

	@Override
	public String depmapReferenciaDetalle() {
		return "تفاصيل المرجع";
	}

	@Override
	public String depmapMetodoOrigen() {
		return "طريقة المصدر";
	}

	@Override
	public String depmapModBase() {
		return "الإضافة الأساسية";
	}

	@Override
	public String depmapTodos() {
		return "الكل";
	}

	@Override
	public String depmapSeleccioneUnMod() {
		return "اختر إضافة";
	}

	@Override
	public String depmapSeleccioneParametrosNoAlineadas() {
		return "اختر الإضافة الأساسية، والتابعة، والحزمة";
	}

	@Override
	public String depmapSeleccioneClaseParaDescompilar() {
		return "اختر مرجعًا أو نتيجة لإلغاء التجميع";
	}

	@Override
	public String depmapErrorDescompilar() {
		return "خطأ في إلغاء التجميع";
	}

	@Override
	public String depmapAyuda1() {
		return "تبني هذه الأداة خريطة اعتماديات بين الإضافات باستخدام مراجع الفئات بينها.";
	}

	@Override
	public String depmapAyuda2() {
		return "تعرض تبويب الخريطة رسمًا بيانيًا فقاعيًا يربط كل إضافة بالاعتماديات التي تستخدمها.";
	}

	@Override
	public String depmapAyuda3() {
		return "يرتب تبويب التبعيات الإضافات من الأكثر تبعيات إلى الذي لا يملك أيًا منها.";
	}

	@Override
	public String depmapAyuda4() {
		return "يمكنك فحص مراجع محددة بين إضافة واعتمادياتها، وكذلك إلغاء تجميع الفئات المرتبطة.";
	}

	@Override
	public String depmapAyuda5() {
		return "يفحص فحص الاعتماديات غير المحاذاة المراجع إلى فئات غير موجودة داخل حزمة أو حزمة فرعية للإضافة الأساسية.";
	}

	@Override
	public String depmapColorPanel() {
		return "لون اللوحات";
	}

	@Override
	public String depmapColorTexto() {
		return "لون النص الرئيسي";
	}

	@Override
	public String depmapColorTextoSecundario() {
		return "لون النص الثانوي";
	}

	@Override
	public String depmapColorAyudaTexto() {
		return "لون نص المساعدة";
	}

	@Override
	public String depmapColorGrafoFondo() {
		return "لون خلفية الرسم البياني";
	}

	@Override
	public String depmapColorListaFondo() {
		return "لون خلفية القوائم";
	}

	@Override
	public String depmapColorArbolFondo() {
		return "لون خلفية الشجرة";
	}

	@Override
	public String depmapColorNodo() {
		return "لون عقد الرسم البياني";
	}

	@Override
	public String depmapColorEnlace() {
		return "لون روابط الرسم البياني";
	}

	@Override
	public String depmapColorSeleccion() {
		return "لون التحديد";
	}

	@Override
	public String depmapColorSeleccionTexto() {
		return "لون النص المحدد";
	}

	@Override
	public String nombreProblemaAzureLibAnimaciones() {
		return "مشكلة في إضافة لـ AzureLib";
	}

	@Override
	public String mensajeProblemaAzureLibAnimaciones() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في AzureLib أثناء تحميل الحركات.</b>"
				+ "<p>عثرت اللعبة على ملف JSON للحركات بتنسيق غير صحيح.</p>"
				+ "<p>عادةً ما يكون سبب هذه المشكلة أحد الإضافات أو الـ addons التي تستخدم <b>AzureLib</b>.</p>"
				+ "<p><b>التوصية:</b></p>" + "<ul>"
				+ "<li>استخدم <b>DepMap</b> في الشريط الجانبي لتحديد جميع الإضافات التي تعتمد على AzureLib.</li>"
				+ "<li>حاول بدء اللعبة بدون بعض من هذه الإضافات حتى تجد التي تسبب الخطأ.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaDecocraftNatureEssentialPartnerMod() {
		return "مشكلة في Decocraft Nature";
	}

	@Override
	public String mensajeProblemaDecocraftNatureEssentialPartnerMod() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف مشكلة سببها Decocraft Nature.</b>" + "<p>يحدث الخطأ عند تهيئة إعدادات mixin "
				+ "<code>com/razz/essentialpartnermod/mixins.json</code>.</p>"
				+ "<p>يمكن تصحيح هذه المشكلة عن طريق تحرير ملف JAR للإضافة.</p>" + "<p><b>الخطوات:</b></p>" + "<ul>"
				+ "<li>افتح ملف JAR باستخدام أداة أرشفة مثل File Roller أو Ark أو WinRAR أو 7-Zip أو WinZip.</li>"
				+ "<li>ادخل إلى <code>META-INF/MANIFEST.MF</code>.</li>" + "<li>احذف هذا السطر:</li>" + "</ul>"
				+ "<code>MixinConfigs: com/razz/essentialpartnermod/mixins.json</code>"
				+ "<p><b>مهم:</b> احتفظ بالسطر الفارغ الوحيد في نهاية الملف.</p>";
	}

	@Override
	public String mensajeTetraDeserializadorModeloEstatico() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في Tetra أو في إحدى الإضافات الخاصة به.</b>"
				+ "<p>يشير السجل إلى عدم العثور على أداة إلغاء التسلسل (deserializer) لنوع نموذج مستخدم بواسطة <b>Tetra</b> أو أحد ملحقاته.</p>"
				+ "<p><b>الخطوات الموصى بها:</b></p>" + "<ul>"
				+ "<li>أولاً، قم بإزالة أو تعطيل <b>إضافات Tetra</b> وحاول مرة أخرى.</li>"
				+ "<li>إذا استمر الخطأ، حاول إزالة <b>Tetra</b> أيضاً.</li>"
				+ "<li>يمكنك محاولة تحديد الإضافات المتعلقة بـ Tetra في <b>DepMap</b>، رغم أنها قد لا تظهر دائماً هناك.</li>"
				+ "</ul>"
				+ "<p>في بعض الحالات، تنشأ المشكلة من إضافة معينة، وفي حالات أخرى يسببها <b>Tetra</b> نفسه.</p>";
	}

	@Override
	public String nombreTetraDeserializadorModeloEstatico() {
		return "خطأ في إلغاء تسلسل النموذج في Tetra";
	}

	@Override
	public String mensajeSimpleEmotesSetupAnimTail() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في Simple Emotes.</b>"
				+ "<p>يحتوي السجل على السلسلة النصية <b>$simpleemotes$setupAnimTAIL</b>، والتي تشير مباشرة إلى мод <b>Simple Emotes</b>.</p>"
				+ "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>"
				+ "<li>أزل أو عطل <b>Simple Emotes</b> وحاول مرة أخرى.</li>"
				+ "<li>إذا كنت تستخدمMods تغير حركات اللاعب أو النموذج، تحقق من عدم التوافق المحتمل مع <b>Simple Emotes</b>.</li>"
				+ "<li>قم بتحديث <b>Simple Emotes</b> وأي Mods أخرى متعلقة بالحركات إلى إصدارات متوافقة.</li>" + "</ul>"
				+ "<p>غالباً ما يشير هذا الخطأ إلى أن <b>Simple Emotes</b> متورط بشكل مباشر في العطل.</p>";
	}

	@Override
	public String nombreSimpleEmotesSetupAnimTail() {
		return "خطأ في Simple Emotes";
	}

	@Override
	public String mensajeAdvertenciaSKLauncher() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "تحذير بشأن SKLauncher.</b>"
				+ "<p>خلال الأشهر الماضية، لوحظت عدة حالات من <b>الفساد</b> ومشاكل أخرى مرتبطة بـ <b>SKLauncher</b>.</p>"
				+ "<p>هذا لا يعني أن SKLauncher هو دائماً سبب الخطأ، لكنه قد يساهم في المشكلة.</p>"
				+ "<p><b>علامات الفساد المحتمل:</b></p>" + "<ul>"
				+ "<li>تنغلق اللعبة في مرحلة مبكرة جداً من الإقلاع.</li>"
				+ "<li>تتعطل اللعبة حتى <b>بدون وجود أي إضافات (mods) مثبتة</b>.</li>" + "</ul>"
				+ "<p>إذا حدثت أي من هذه الحالات، جرب استخدام <b>مشغل آخر (launcher)</b> للتحقق مما إذا كانت المشكلة ستختفي.</p>"
				+ "<p>راجع قائمة المشغلات الموصى بها هنا:</p>"
				+ "<p><a href='https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/docs/ingles/minecraft/Launchers.md'>عرض وثائق المشغلات</a></p>";
	}

	@Override
	public String nombreAdvertenciaSKLauncher() {
		return "تحذير: مشاكل محتملة مع SKLauncher";
	}

	@Override
	public String guardTitulo() {
		return "CD Guard";
	}

	@Override
	public String guardBotonLateral() {
		return "الحارس";
	}

	@Override
	public String guardEscanearTodo() {
		return "فحص الخوادم والبرمجيات الخبيثة";
	}

	@Override
	public String guardEscanearServidores() {
		return "البحث عن خوادم";
	}

	@Override
	public String guardEscanearMalware() {
		return "البحث عن برمجيات خبيثة";
	}

	@Override
	public String guardTablaServidores() {
		return "الخوادم المشكوك فيها";
	}

	@Override
	public String guardTablaMalware() {
		return "نتائج البرمجيات الخبيثة";
	}

	@Override
	public String guardColServidor() {
		return "الخادم";
	}

	@Override
	public String guardColDefinicion() {
		return "التعريف";
	}

	@Override
	public String guardColMensaje() {
		return "الرسالة";
	}

	@Override
	public String guardColUbicacion() {
		return "الموقع";
	}

	@Override
	public String guardColClase() {
		return "الفئة (Class)";
	}

	@Override
	public String guardColCfr() {
		return "CFR";
	}

	@Override
	public String guardCfr() {
		return "عكس الهندسة (Decompile)";
	}

	@Override
	public String guardCfrTitulo() {
		return "الكود المعكوس";
	}

	@Override
	public String guardDescripcion1() {
		return "تسمح هذه الأداة بالبحث عن الخوادم المشكوك فيها والاكتشافات المحتملة للبرمجيات الخبيثة في الإضافات (mods).";
	}

	@Override
	public String guardDescripcion2() {
		return "قد تكون هناك إيجابيات كاذبة، خاصة عندما تكون التعريفات الأخرى أو برامج فحص البرمجيات الخبيثة عدوانية.";
	}

	@Override
	public String guardDescripcion3() {
		return "يستخدم فحص الخوادم تعريفات خارجية. إذا لم تكن قد قمت بتنزيلها، فستحتاج إلى تنزيلها أولاً.";
	}

	@Override
	public String guardDescripcion4() {
		return "إذا كانت لديك تعريفات محلية بالفعل، ستتيح لك الأداة اختيار ما إذا كنت تريد إعادة استخدامها أو تحديثها.";
	}

	@Override
	public String guardDescripcion5() {
		return "في جدول البرمجيات الخبيثة، إذا كانت الفئة متاحة، يمكنك عكس هندستها باستخدام CFR لفحصها.";
	}

	@Override
	public String guardEstadoEscaneandoTodo() {
		return "جاري فحص الخوادم والبرمجيات الخبيثة...";
	}

	@Override
	public String guardEstadoEscaneandoServidores() {
		return "جاري البحث عن خوادم مشكوك فيها...";
	}

	@Override
	public String guardEstadoEscaneandoMalware() {
		return "جاري البحث عن برمجيات خبيثة...";
	}

	@Override
	public String guardEstadoListo() {
		return "جاهز";
	}

	@Override
	public String guardDefsNoEncontradasTitulo() {
		return "لم يتم العثور على التعريفات";
	}

	@Override
	public String guardDefsNoEncontradasMensaje() {
		return "لم يتم العثور على تعريفات الخوادم. هل تريد تنزيلها الآن؟";
	}

	@Override
	public String guardDefsDescargar() {
		return "تنزيل";
	}

	@Override
	public String guardDefsCancelar() {
		return "إلغاء";
	}

	@Override
	public String guardDefsActualizarTitulo() {
		return "تعريفات الخوادم";
	}

	@Override
	public String guardDefsActualizarMensaje() {
		return "توجد تعريفات محلية بالفعل. هل تريد استخدامها كما هي أم تحديثها؟";
	}

	@Override
	public String guardDefsUsarLocales() {
		return "استخدام المحلية";
	}

	@Override
	public String guardDefsActualizar() {
		return "تحديث";
	}

	@Override
	public String guardFuenteDefinicionesTLauncher() {
		return "قائمة TLauncher";
	}

	@Override
	public String guardErrorDescompilar() {
		return "خطأ في عكس الهندسة";
	}

	@Override
	public String guardColorPanel() {
		return "لون اللوحة";
	}

	@Override
	public String guardColorTexto() {
		return "لون النص";
	}

	@Override
	public String guardColorTextoSecundario() {
		return "لون النص الثانوي";
	}

	@Override
	public String guardColorTabla() {
		return "لون الجداول";
	}

	@Override
	public String guardColorSeleccion() {
		return "لون التحديد";
	}

	@Override
	public String guardColorSeleccionTexto() {
		return "لون النص المحدد";
	}

	@Override
	public String texto_de_boton_compartir_instancia_modpack() {
		return "مشاركة النسخة/حزمة التعديلات";
	}

	@Override
	public String popup_compartir_instancia_modpack() {
		return "خاصية مشاركة النسخة أو حزمة التعديلات لم يتم تنفيذها بعد.";
	}

	@Override
	public String colorBotonCompartirVerdeOscuro() {
		return "لون زر المشاركة الرئيسي";
	}

	@Override
	public String colorBotonCompartirVerdeClaro() {
		return "لون زر مشاركة الروابط";
	}

	@Override
	public String colorTextoBotonesCompartir() {
		return "لون نص أزرار المشاركة";
	}

	@Override
	public String compartirInstanciaTitulo() {
		return "مشاركة النسخة";
	}

	@Override
	public String compartirInstanciaBotonLateral() {
		return "مشاركة النسخة";
	}

	@Override
	public String compartirInstanciaFormato() {
		return "التنسيق";
	}

	@Override
	public String compartirInstanciaServicio() {
		return "خدمة الرفع";
	}

	@Override
	public String compartirInstanciaBotonCompartir() {
		return "حزم ومشاركة";
	}

	@Override
	public String compartirInstanciaBotonRefrescar() {
		return "تحديث";
	}

	@Override
	public String compartirInstanciaEstadoListo() {
		return "جاهز";
	}

	@Override
	public String compartirInstanciaEstadoEmpaquetando() {
		return "جاري حزم التحديد...";
	}

	@Override
	public String compartirInstanciaEstadoSubiendo() {
		return "جاري رفع الملف...";
	}

	@Override
	public String compartirInstanciaEstadoError() {
		return "خطأ";
	}

	@Override
	public String compartirInstanciaCodigo() {
		return "الرمز";
	}

	@Override
	public String compartirInstanciaEnlace() {
		return "الرابط";
	}

	@Override
	public String compartirInstanciaMantenerAbierto() {
		return "يجب إبقاء التطبيق مفتوحاً لكي تبقى عملية النقل متاحة.";
	}

	@Override
	public String compartirInstanciaSinSeleccion() {
		return "لا توجد مجلدات أو ملفات محددة.";
	}

	@Override
	public String compartirInstanciaFormatoNoSoportado() {
		return "هذا التنسيق غير مدعوم حالياً.";
	}

	@Override
	public String compartirInstanciaServicioNoDisponible() {
		return "الخدمة المحددة غير متاحة.";
	}

	@Override
	public String compartirInstanciaSubidaCompleta() {
		return "تم بدء عملية النقل بنجاح.";
	}

	@Override
	public String compartirInstanciaErrorSubir() {
		return "تعذر رفع الملف المحدد.";
	}

	@Override
	public String compartirInstanciaColorPanel() {
		return "لون اللوحة";
	}

	@Override
	public String compartirInstanciaColorTexto() {
		return "لون النص";
	}

	@Override
	public String compartirInstanciaPolitica1() {
		return "الأنواع الموصى بها: mods، configs، saves، worlds، datapacks، حزم الموارد وملفات الخيارات. تجنب تضمين المواد الخاصة غير الضرورية.";
	}

	@Override
	public String compartirInstanciaPolitica2() {
		return "يمكن للإضافات إضافة خدمات الرفع الخاصة بها. يجب عرض الخدمات المدمجة افتراضياً هنا.";
	}

	@Override
	public String compartirInstanciaPolitica3() {
		return "wormhole.app: حتى 5 جيجابايت كرفع عادي؛ بين 5 و 10 جيجابايت يتطلب إبقاء المرسل مفتوحاً. في التنفيذ الحالي للمشروع، التكامل الفعلي لا يزال معلقاً.";
	}

	@Override
	public String compartirInstanciaPolitica4() {
		return "limewire.com: مصمم كخدمة ذات احتفاظ مؤقت. لا يزال غير مدعوم من قبل هذا التنفيذ.";
	}

	@Override
	public String compartirInstanciaPolitica5() {
		return "bittorrent: الوضع الأكثر أماناً كونه توزيعاً مباشراً من نظير إلى نظير (P2P)، بدون استضافة مركزية. لا يزال غير مدعوم من قبل هذا التنفيذ.";
	}

	@Override
	public String compartirInstanciaPolitica6() {
		return "افتراضياً، يتم تحديد المجلدات والملفات الأكثر شيوعاً في النسخة لتسهيل الدعم الفني.";
	}

	@Override
	public String compartirInstanciaPolitica7() {
		return "إذا قمت بتضمين المجلد الداخلي لـ " + Statics.nombre_cd.obtener()
				+ "، فستنتقل أيضاً الإعدادات والسجلات والبيانات المساعدة، لذا يمكنك إلغاء تحديدها إذا لم تكن ضرورية.";
	}

	@Override
	public String malware_fracturiser_detectado() {
		return "تم اكتشاف Fracturiser محتمل. الأدلة:";
	}

	@Override
	public String malware_info_stealer_detectado() {
		return "تم اكتشاف سارق معلومات محتمل. الأدلة:";
	}

	@Override
	public String malware_evidencia_clase_sospechosa() {
		return "فئة مشبوهة:";
	}

	@Override
	public String malware_evidencia_archivo_sospechoso() {
		return "ملف مشبوه:";
	}

	@Override
	public String malware_brightsdk_detectado() {
		return "تم اكتشاف Bright SDK محتمل. الأدلة:";
	}

	@Override
	public String malware_evidencia_paquete_sospechoso() {
		return "حزمة مشبوهة:";
	}

	@Override
	public String docsTituloVentana() {
		return "قارئ المستندات";
	}

	@Override
	public String docsAyudaDeUso() {
		return "<b>كيفية استخدام هذا القارئ</b><br>" + "اختر لغة من الأسفل لعرض الوثائق المتاحة بتلك اللغة.<br>"
				+ "في اللوحة اليسرى، يمكنك التنقل بين المجلدات والمستندات.<br>"
				+ "عند النقر على مستند، سيظهر محتواه على اليمين.<br>"
				+ "الروابط الداخلية ذات البروتوكول <b>docs://</b> تفتح مستندات أخرى داخل نفس القارئ.";
	}

	@Override
	public String docsArbolTitulo() {
		return "المستندات";
	}

	@Override
	public String docsVisorTitulo() {
		return "المحتوى";
	}

	@Override
	public String docsNoHayDocumentos() {
		return "لا توجد مستندات لهذه اللغة.";
	}

	@Override
	public String docsNoHayMarkdown() {
		return "لم يتم العثور على ملفات Markdown في هذه اللغة.";
	}

	@Override
	public String docsDocumentoNoEncontrado() {
		return "لم يتم العثور على المستند المطلوب.";
	}

	@Override
	public String docsErrorAlAbrirDocumento() {
		return "خطأ عند فتح المستند:";
	}

	@Override
	public String docsCargando() {
		return "جاري تحميل المستندات...";
	}

	@Override
	public String docsImagenNoDisponible() {
		return "الصورة غير متاحة";
	}

	@Override
	public String colorPanelSecundario() {
		return "لون اللوحة الثانوية";
	}

	@Override
	public String colorTextoSuave() {
		return "لون النص الهادئ";
	}

	@Override
	public String colorSeleccion() {
		return "لون التحديد";
	}

	@Override
	public String colorFondoDocumento() {
		return "لون خلفية المستند";
	}

	@Override
	public String iaTituloVentana() {
		return "الذكاء الاصطناعي";
	}

	@Override
	public String iaTituloPrincipal() {
		return "التحليل بالذكاء الاصطناعي";
	}

	@Override
	public String iaDescripcionTitulo() {
		return "وكيل تحليل الأعطال";
	}

	@Override
	public String iaDescripcionCuerpo() {
		return "تفتح هذه الأداة وكيلاً خارجياً يمكنه مساعدتك في تحليل الأعطال والأخطاء والسجلات المتعلقة بـ Minecraft.";
	}

	@Override
	public String iaDescripcionUso() {
		return "لاستخدام هذا النظام، افتح الرابط، وسجل الدخول بحساب Baidu، ثم استخدم الوكيل لمراجعة تقرير العطل أو السجلات الخاصة بك.";
	}

	@Override
	public String iaAvisoCuentaBaidu() {
		return "ستحتاج إلى حساب Baidu للوصول إلى الوكيل.";
	}

	@Override
	public String iaCopiarEnlace() {
		return "نسخ الرابط";
	}

	@Override
	public String iaAbrirEnlace() {
		return "فتح الرابط";
	}

	@Override
	public String iaImagenNoDisponible() {
		return "الصورة غير متاحة";
	}

	@Override
	public String mensajeOculusIrisUnknownShaderVariable() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ محتمل في الظلال (Shaders) مع Oculus أو Iris.</b>"
				+ "<p>يحتوي سجل الأخطاء (Log) على كل من <b>kroppeb.stareval.resolver.ExpressionResolver.resolveExpressionInternal</b> "
				+ "و <b>java.lang.RuntimeException: Unknown variable:</b>.</p>"
				+ "<p>غالبًا ما يشير هذا المزيج إلى مشكلة في تقييم متغير داخل ظل (Shader)، "
				+ "والتي ترتبط عادةً بـ <b>Oculus</b>، أو <b>Iris</b>، أو حزمة الظلال (<b>shader pack</b>) المستخدمة.</p>"
				+ "<p><b>ترتيب الخطوات الموصى بها للاختبار:</b></p>" + "<ul>"
				+ "<li>أولاً، ابدأ اللعبة <b>دون تفعيل الظلال (Shaders)</b>.</li>"
				+ "<li>إذا استمرت المشكلة، جرب البدء <b>دون Oculus أو Iris</b>.</li>"
				+ "<li>قم بتحديث <b>Oculus/Iris</b>، وحزمة الظلال (<b>shader pack</b>)، وأي إضافات (mods) رسومية ذات صلة.</li>"
				+ "<li>إذا كنت تستخدم إضافات أخرى للعرض أو الرسومات، تحقق من وجود تعارضات بينها.</li>" + "</ul>"
				+ "<p>عمليًا، ينشأ هذا الخطأ عادةً من <b>حزمة الظلال</b> أو من تفاعلها مع <b>Oculus/Iris</b>.</p>";
	}

	@Override
	public String nombreOculusIrisUnknownShaderVariable() {
		return "خطأ محتمل في الظلال مع Oculus/Iris";
	}

	@Override
	public String mensajeItemNoExiste(String itemFaltante, String namespace) {
		String itemHtml = itemFaltante == null || itemFaltante.isEmpty() ? "(غير معروف)" : itemFaltante;
		String namespaceHtml = namespace == null || namespace.isEmpty() ? "(غير معروف)" : namespace;

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تمت محاولة استخدام عنصر غير موجود.</b>" + "<p>يحتوي السجل على السطر <b>Item: " + itemHtml
				+ " does not exist</b>.</p>"
				+ "<p>هذا يعني عادةً أن بعض <b>حزم البيانات (datapacks)</b>، أو <b>الإضافات (mods)</b>، أو <b>الإعدادات</b> "
				+ "تشير إلى عنصر غير موجود في اللعبة.</p>" + "<p><b>ما يجب التحقق منه:</b></p>" + "<ul>"
				+ "<li>تحقق مما إذا كنت قد قمت بتثبيت الإضافة التي من المفترض أن توفر العنصر <b>" + itemHtml
				+ "</b>.</li>"
				+ "<li>إذا كانت مثبتة، فقد يكون ذلك بسبب <b>نسخة غير صحيحة</b>، أو أن العنصر قد تم تغييره أو حذفه، "
				+ "أو أن هناك مشكلة في الإضافة وينبغي إزالتها.</li>"
				+ "<li>إذا لم تكن لديك هذه الإضافة، حاول <b>تثبيتها</b>.</li>" + "</ul>"
				+ "<p><b>لمعرفة أي إضافة أو حزمة بيانات تطلب هذا العنصر:</b></p>" + "<ul>"
				+ "<li>استخدم أداة <b>grepr</b> في الشريط الجانبي.</li>" + "<li><b>لا</b> تحدد مجلدًا.</li>"
				+ "<li>فعّل خيار <b>search in archives</b>.</li>"
				+ "<li>في نص البحث، اكتب <b>namespace</b>، أي الجزء قبل النقطتين: " + "<b>" + namespaceHtml
				+ "</b>.</li>" + "</ul>"
				+ "<p>عادةً ما يساعد ذلك في العثور على الملف أو الإضافة أو حزمة البيانات التي تقوم بالإشارة غير الصالحة.</p>";
	}

	@Override
	public String nombreItemNoExiste() {
		return "تمت الإشارة إلى عنصر غير موجود";
	}

	@Override
	public String mensajeCobblemonPinkanIslandsRhyhornModelo() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في النموذج الخاص بـ Rhyhorn.</b>"
				+ "<p>يحتوي السجل على السطر <b>Unable to load model cobblemon:rhyhorn_male.geo for cobblemon:rhyhorn</b>.</p>"
				+ "<p>على الرغم من أن النموذج يستخدم نطاق أسماء (namespace) <b>Cobblemon</b>، إلا أن هذا السطر عادةً ما يكون ناتجًا عن الإضافة "
				+ "<b>Cobblemon: Pinkan Islands</b>، والتي ينتمي إليها هذا الـ <b>Rhyhorn</b>.</p>"
				+ "<p><b>ما يجب تجربته:</b></p>" + "<ul>"
				+ "<li>قم بإزالة أو تعطيل <b>Cobblemon: Pinkan Islands</b> وحاول مرة أخرى.</li>"
				+ "<li>قم بتحديث <b>Cobblemon</b> و <b>Cobblemon: Pinkan Islands</b> إلى إصدارات متوافقة مع بعضها البعض.</li>"
				+ "<li>إذا بدأت المشكلة بعد تحديث إحدى هذه الإضافات، جرب مجموعة مختلفة من الإصدارات.</li>" + "</ul>"
				+ "<p>يشير هذا الخطأ عادةً إلى وجود نموذج مفقود، أو غير مسجل بشكل صحيح، أو غير متوافق داخل "
				+ "<b>Cobblemon: Pinkan Islands</b>.</p>";
	}

	@Override
	public String nombreCobblemonPinkanIslandsRhyhornModelo() {
		return "خطأ في نموذج Rhyhorn في Cobblemon: Pinkan Islands";
	}

	@Override
	public String mensajeColdSweatInitDynamicTags() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ في Cold Sweat.</b>" + "<p>يحتوي السجل على مؤشرات مثل <b>$cold_sweat$onBuildStart</b>، "
				+ "<b>InitDynamicTagsEvent.fillTag</b> و <b>NullPointerException</b> حيث "
				+ "يظهر السجل كقيمة خالية (null).</p>"
				+ "<p>يشير هذا عادةً إلى مشكلة في <b>Cold Sweat</b> أثناء بناء أو ملء "
				+ "<b>العلامات الديناميكية (dynamic tags)</b>، وغالبًا ما يكون بسبب عدم توافق، أو خطأ داخلي في الإضافة، "
				+ "أو تركيبة متضاربة مع إضافة أخرى أو حزمة بيانات (datapack).</p>" + "<p><b>ما يجب تجربته:</b></p>"
				+ "<ul>" + "<li>قم بإزالة أو تعطيل <b>Cold Sweat</b> وحاول مرة أخرى.</li>"
				+ "<li>قم بتحديث <b>Cold Sweat</b> إلى إصدار متوافق مع إصدار Minecraft وأداة التحميل (loader) الخاصة بك.</li>"
				+ "<li>إذا كنت تستخدم حزم بيانات أو إضافات تعدل <b>العلامات (tags)</b>، <b>المناطق الحيوية (biomes)</b>، <b>درجات الحرارة</b> أو السجلات ذات الصلة، قم بمراجعتها أيضًا.</li>"
				+ "<li>إذا بدأ الخطأ بعد تحديث الإضافات، جرب مجموعة مختلفة من الإصدارات.</li>" + "</ul>"
				+ "<p>في هذه الحالة، <b>Cold Sweat</b> متورط مباشرة في العطل.</p>";
	}

	@Override
	public String nombreColdSweatInitDynamicTags() {
		return "خطأ في Cold Sweat فيما يتعلق بالعلامات الديناميكية";
	}

	@Override
	public String mensajeClassCastExceptionGeneral(String lineaClassCast) {
		String detalle = lineaClassCast == null || lineaClassCast.isEmpty() ? ""
				: "<p><b>السطر المكتشف:</b></p><p><code>" + lineaClassCast + "</code></p>";

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف ClassCastException.</b>"
				+ "<p>هذا يعني أنه تم التعامل مع فئة (class) كما لو كانت فئة أو واجهة (interface) أخرى غير متوافقة.</p>"
				+ detalle + "<p>عادةً ما ينتج هذا النوع من الأخطاء عن أحد المواقف التالية:</p>" + "<ul>"
				+ "<li><b>إضافتان (mods) غير متوافقتين</b> مع بعضهما البعض.</li>"
				+ "<li><b>Mixins</b>، أو <b>transformers</b>، أو تصحيحات (patches) تعدّل فئةً ما وتجعل جزءًا آخر من اللعبة يتوقع نوعًا مختلفًا.</li>"
				+ "<li>إضافات أخرى موجودة في <b>stacktrace</b> تتسبب في التحويل الخاطئ (miscast).</li>" + "</ul>"
				+ "<p><b>ما يجب التحقق منه:</b></p>" + "<ul>"
				+ "<li>راجع الأسطر في <b>stacktrace</b> المرتبطة بهذا الخطأ.</li>"
				+ "<li>أولِ اهتمامًا خاصًا لأسماء الإضافات أو الفئات بالتنسيق <b>$modid$algo</b>، لأنها عادةً ما تشير إلى الإضافات المعنية.</li>"
				+ "<li>حاول تحديث، أو إزالة، أو فصل الإضافات التي يبدو أنها مرتبطة بالتحويل غير الصالح.</li>" + "</ul>"
				+ "<p>على الرغم من أن <b>ClassCastException</b> ليس دائمًا قاتلًا، إلا أنه غالبًا ما يكون كذلك.</p>";
	}

	@Override
	public String nombreClassCastExceptionGeneral() {
		return "تم اكتشاف ClassCastException";
	}

	@Override
	public String mensajeValkyrienSkiesTournamentLithiumPoiInjection() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف عدم توافق محتمل بين Valkyrien Skies Tournament و Lithium/Radium.</b>"
				+ "<p>يحتوي السجل على <b>InvalidInjectionException</b> حيث يظهر mixin من "
				+ "<b>Lithium</b> على <b>POI</b> مع <b>valkyrienskies-common.mixins.json:feature.poi.MixinPOIManager</b>.</p>"
				+ "<p>تحدث هذه المشكلة عادةً عند استخدام إصدار <b>قديم من Lithium</b> أو "
				+ "<b>fork يعتمد على Lithium قديم</b>، مثل <b>Radium Reforged</b>، مع " + "<b>VS Tournament</b>.</p>"
				+ "<p><b>ما يجب تجربته:</b></p>" + "<ul>" + "<li>قم بتحديث <b>Lithium</b> إلى إصدار أحدث ومتوافق.</li>"
				+ "<li>إذا كنت تستخدم <b>Forge/NeoForge</b> وتستخدم <b>Radium Reforged</b> أو fork قديم آخر، قم بإزالته.</li>"
				+ "<li>بدلاً من ذلك، جرب <b>Harium</b>، وهو fork حديث لـ Radium متزامن مع التحسينات الأخيرة لـ Lithium.</li>"
				+ "<li>إذا بدأت المشكلة بعد تحديث الإضافات، راجع المجموعة الدقيقة بين <b>VS Tournament</b> وإضافة تحسين الذكاء الاصطناعي/POI الخاصة بك.</li>"
				+ "</ul>"
				+ "<p>عمليًا، ينشأ هذا العطل عادةً من تنفيذ قديم لـ <b>Lithium/Radium</b> لا يتوافق بشكل جيد مع <b>VS Tournament</b>.</p>";
	}

	@Override
	public String nombreValkyrienSkiesTournamentLithiumPoiInjection() {
		return "عدم توافق VS Tournament مع Lithium/Radium";
	}

	@Override
	public String mensajeVSTournamentVSConfigClassNoExiste() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "يبدو أن VS Tournament قديم جدًا لإصدار Valkyrien Skies لديك.</b>"
				+ "<p>يحتوي السجل على خطأ <b>NoClassDefFoundError</b> لـ "
				+ "<b>org/valkyrienskies/core/impl/config/VSConfigClass</b> وكذلك سطر من "
				+ "<b>org.valkyrienskies.tournament.TournamentMod.init(...)</b>.</p>"
				+ "<p>يعني هذا عادةً أن لديك إصدارًا <b>قديمًا من VS Tournament</b> يحاول "
				+ "استخدام فئات داخلية قديمة من <b>Valkyrien Skies</b> لم تعد موجودة.</p>"
				+ "<p><b>ما يجب فعله:</b></p>" + "<ul>" + "<li>أزل <b>VS Tournament</b> القديم.</li>"
				+ "<li>استخدم <b>VS Tournament Reforged</b> بدلاً منه.</li>"
				+ "<li>تأكد أيضًا من أن إصدار <b>Valkyrien Skies</b> يتوافق مع الإصدار المدعوم من قبل الإضافة.</li>"
				+ "</ul>" + "<p>تتوافق توصية التحويل إلى <b>VS Tournament Reforged</b> مع الحالة الحالية للمشروع: "
				+ "لا تزال النسخة الأصلية من Tournament مدرجة كمود قديم لـ 1.18.2، بينما "
				+ "يتم نشر <b>VS Tournament Reforged</b> بشكل منفصل ويُعلن حاليًا عن دعمه لـ Valkyrien "
				+ "2.4.9+ على Forge 1.20.1.</p>";
	}

	@Override
	public String nombreVSTournamentVSConfigClassNoExiste() {
		return "VS Tournament القديم غير متوافق مع Valkyrien Skies";
	}

	public String curseForgeClaveApiMundial() {
		return "مفتاح API العالمي لـ CurseForge";
	}

	public String curseForgeEndpoint() {
		return "نقطة نهاية CurseForge";
	}

	public String tlmodsEndpoint() {
		return "نقطة نهاية TLMods";
	}

	public String minecraftStorageEndpoint() {
		return "نقطة نهاية MinecraftStorage";
	}

	public String autoBackupActivado() {
		return "تم تفعيل النسخ الاحتياطي التلقائي";
	}

	public String autoBackupFrecuencia() {
		return "تكرار النسخ الاحتياطي التلقائي";
	}

	public String autoBackupDiasConservar() {
		return "أيام الاحتفاظ بالنسخ الاحتياطية التلقائية";
	}

	public String autoBackupTamanoMaximoMB() {
		return "الحد الأقصى لحجم النسخ الاحتياطية التلقائية (MB)";
	}

	public String actualizadorModsTitulo() {
		return "أداة تحديث الإضافات";
	}

	public String actualizadorModsBotonSidebar() {
		return "المحدّث";
	}

	public String actualizadorModsDescripcion() {
		return "يبحث عن تحديثات متاحة لإضافات حزمة التعديل. يمكنك تحديث الكل أو تطبيق تحديثات فردية.";
	}

	public String actualizadorModsBotonEscanear() {
		return "البحث عن تحديثات";
	}

	public String actualizadorModsBotonActualizarTodo() {
		return "تحديث الكل";
	}

	public String actualizadorModsBotonActualizarUno() {
		return "تحديث";
	}

	public String actualizadorModsEstadoListo() {
		return "جاهز";
	}

	public String actualizadorModsEstadoEscaneando() {
		return "جاري البحث عن تحديثات...";
	}

	public String actualizadorModsEstadoActualizando() {
		return "جاري التحديث...";
	}

	public String actualizadorModsEstadoSinActualizaciones() {
		return "لا توجد تحديثات متاحة.";
	}

	public String actualizadorModsEstadoEncontradas(int n) {
		return "التحديثات المكتشفة: " + n;
	}

	public String actualizadorModsEstadoActualizadas(int n) {
		return "التحديثات المطبقة: " + n;
	}

	public String actualizadorModsEstadoError() {
		return "خطأ أثناء التحديث.";
	}

	public String actualizadorModsSinSeleccion() {
		return "لم يتم تحديد أي تحديثات.";
	}

	public String actualizadorModsColumnaMod() {
		return "الإضافة";
	}

	public String actualizadorModsColumnaActual() {
		return "الحالي";
	}

	public String actualizadorModsColumnaNueva() {
		return "الجديد";
	}

	public String actualizadorModsColumnaFuente() {
		return "المصدر";
	}

	public String actualizadorModsColumnaLoader() {
		return "أداة التحميل";
	}

	public String actualizadorModsColumnaRuta() {
		return "المسار";
	}

	public String actualizadorModsColumnaAccion() {
		return "الإجراء";
	}

	public String actualizadorModsColorFondo() {
		return "المحدّث: الخلفية";
	}

	public String actualizadorModsColorPanel() {
		return "المحدّث: اللوحة";
	}

	public String actualizadorModsColorTexto() {
		return "المحدّث: النص";
	}

	public String actualizadorModsColorTextoSuave() {
		return "المحدّث: النص الخافت";
	}

	public String actualizadorModsColorBoton() {
		return "المحدّث: الزر";
	}

	public String actualizadorModsColorBotonTexto() {
		return "المحدّث: نص الزر";
	}

	public String actualizadorModsColorTabla() {
		return "المحدّث: الجدول";
	}

	public String actualizadorModsColorSeleccion() {
		return "المحدّث: التحديد";
	}

	public String importadorYumeiriTeExtraniamos() {
		return "نشتاق إليك، يوميري ريو.";
	}

	public String importadorColorFondo() {
		return "المستورد: الخلفية";
	}

	public String importadorColorPanel() {
		return "المستورد: اللوحة";
	}

	public String importadorColorTexto() {
		return "المستورد: النص";
	}

	public String importadorColorTextoSuave() {
		return "المستورد: النص الخافت";
	}

	public String importadorColorBoton() {
		return "المستورد: الزر";
	}

	public String importadorColorBotonTexto() {
		return "المستورد: نص الزر";
	}

	public String importadorColorBorde() {
		return "المستورد: الإطار";
	}

	public String importadorConflictoTitulo() {
		return "تعارض أثناء الاستيراد";
	}

	public String importadorConflictoMensaje() {
		return "يوجد ملف بالفعل في الوجهة.";
	}

	public String importadorRuta() {
		return "المسار";
	}

	public String importadorArchivoExistente() {
		return "الملف الموجود";
	}

	public String importadorArchivoNuevo() {
		return "الملف المستورد";
	}

	public String importadorTamano() {
		return "الحجم";
	}

	public String importadorFecha() {
		return "آخر تعديل";
	}

	public String importadorInfoMod() {
		return "معلومات الإضافة";
	}

	public String importadorModImportadoMasNuevo() {
		return "يبدو أن الإضافة المستوردة أحدث.";
	}

	public String importadorModImportadoMasViejo() {
		return "يبدو أن الإضافة المستوردة أقدم.";
	}

	public String importadorBotonReemplazar() {
		return "استبدال";
	}

	public String importadorBotonSaltar() {
		return "تخطي";
	}

	public String importadorBotonRenombrar() {
		return "إعادة تسمية الجديد";
	}

	public String importadorModpackTitulo() {
		return "استيراد حزمة التعديل";
	}

	public String importadorModpackBotonSidebar() {
		return "استيراد";
	}

	public String importadorModpackDescripcion() {
		return "استورد حزمة تعديل إلى المثيل الحالي. يمكنك سحب ملف .zip أو .mrpack أو أي تنسيق مدعوم آخر، أو تحديده يدويًا.";
	}

	public String importadorModpackFormato() {
		return "التنسيق";
	}

	public String importadorModpackArrastraArchivo() {
		return "اسحب حزمة التعديل هنا أو اختر ملفًا";
	}

	public String importadorModpackBotonSeleccionar() {
		return "اختيار ملف";
	}

	public String importadorModpackBotonImportar() {
		return "استيراد";
	}

	public String importadorModpackSeleccionarArchivo() {
		return "اختيار حزمة التعديل";
	}

	public String importadorModpackEstadoListo() {
		return "جاهز";
	}

	public String importadorModpackEstadoImportando() {
		return "جاري الاستيراد...";
	}

	public String importadorModpackEstadoError() {
		return "خطأ أثناء الاستيراد.";
	}

	public String importadorModpackSinArchivo() {
		return "حدد ملف حزمة التعديل أولاً.";
	}

	public String importadorModpackFormatoNoSoportado() {
		return "هذا التنسيق لا يدعم الاستيراد.";
	}

	public String importadorModpackResultado(int copiados, int reemplazados, int saltados, int renombrados,
			int errores) {
		return "انتهى الاستيراد.\nتم النسخ: " + copiados + "\nتم الاستبدال: " + reemplazados + "\nتم التخطي: "
				+ saltados + "\nتمت إعادة التسمية: " + renombrados + "\nأخطاء: " + errores;
	}

	public String importadorModpackColorFondo() {
		return "مستورد حزم التعديل: الخلفية";
	}

	public String importadorModpackColorPanel() {
		return "مستورد حزم التعديل: اللوحة";
	}

	public String importadorModpackColorTexto() {
		return "مستورد حزم التعديل: النص";
	}

	public String importadorModpackColorTextoSuave() {
		return "مستورد حزم التعديل: النص الخافت";
	}

	public String importadorModpackColorBoton() {
		return "مستورد حزم التعديل: الزر";
	}

	public String importadorModpackColorBotonTexto() {
		return "مستورد حزم التعديل: نص الزر";
	}

	public String importadorModpackColorDrop() {
		return "مستورد حزم التعديل: منطقة السحب";
	}

	public String importadorModpackColorBorde() {
		return "مستورد حزم التعديل: الإطار";
	}

	public String jgitTituloIzzy() {
		return "مركز Git الخاص بـ Izzy";
	}

	public String jgitRetratoIzzy() {
		return "إيزي";
	}

	public String jgitNoHayRetratoIzzy() {
		return "لا توجد صورة لإيزي";
	}

	public String jgitSeccionInstalacion() {
		return "تثبيت JGit";
	}

	public String jgitAbrirCarpetaInstalacion() {
		return "فتح مجلد التثبيت";
	}

	public String jgitAbrirPaginaDescarga() {
		return "فتح صفحة JGit";
	}

	public String jgitSeccionRepositorio() {
		return "المستودع المحلي";
	}

	public String jgitCrearRepositorioLocal() {
		return "إنشاء مستودع Git هنا";
	}

	public String jgitCommitManual() {
		return "Commit يدوي";
	}

	public String jgitSeccionRemote() {
		return "Remote";
	}

	public String jgitForgeManual() {
		return "يدوي";
	}

	public String jgitForgePersonalizado() {
		return "Forge مخصص";
	}

	public String jgitEstablecerRemoteManual() {
		return "تعيين Remote يدويًا";
	}

	public String jgitCrearRemoteConAPI() {
		return "إنشاء Remote عبر API";
	}

	public String jgitPushManual() {
		return "Push يدوي";
	}

	public String jgitSeccionAutomaticos() {
		return "الأتمتة";
	}

	public String jgitAutoCommitDespuesBackup() {
		return "Commit تلقائي بعد النسخ الاحتياطي";
	}

	public String jgitAutoPushDespuesCommit() {
		return "Push تلقائي بعد الـ Commit";
	}

	public String jgitSeccionHerramientas() {
		return "الأدوات";
	}

	public String jgitAbrirGuiSwing() {
		return "فتح عارض Swing لـ JGit";
	}

	public String jgitEstado() {
		return "الحالة";
	}

	public String jgitClasspath() {
		return "JGit في Classpath";
	}

	public String jgitTodosLosArtefactos() {
		return "جميع عناصر JGit";
	}

	public String jgitRepositorio() {
		return "المستودع";
	}

	public String jgitRemote() {
		return "Remote";
	}

	public String jgitCarpetaActual() {
		return "المجلد الحالي";
	}

	public String jgitNoSePudoCrearRepo() {
		return "تعذر إنشاء المستودع.";
	}

	public String jgitEscribaRemote() {
		return "اكتب عنوان URL للـ Remote:";
	}

	public String jgitNoSePudoGuardarRemote() {
		return "تعذر حفظ الـ Remote.";
	}

	public String jgitApiForgeAunNoImplementada() {
		return "لم يتم تنفيذ API الخاصة بـ Forge بعد.";
	}

	public String jgitNoHayCambiosOError() {
		return "لا توجد تغييرات للـ Commit أو حدث خطأ.";
	}

	public String jgitNoSePudoPush() {
		return "تعذر إجراء Push.";
	}

	public String jgitTituloVentanaSwing() {
		return "عارض Git";
	}

	public String jgitNoHayRepositorio() {
		return "لا يوجد مستودع Git في هذا المجلد.";
	}

	public String jgitArchivosModificados() {
		return "الملفات المعدلة";
	}

	public String jgitArchivosNuevos() {
		return "ملفات جديدة";
	}

	public String jgitUltimosCommits() {
		return "آخر Commits";
	}

	public String jgitError() {
		return "خطأ في JGit";
	}

	public String si() {
		return "نعم";
	}

	public String no() {
		return "لا";
	}

	public String jgitDescargarDependenciasFaltantes() {
		return "تنزيل الاعتماديات المفقودة";
	}

	public String jgitNoFaltanDependencias() {
		return "لا توجد اعتماديات مفقودة لـ JGit.";
	}

	public String jgitConfirmarDescargaDependencias(int cantidad) {
		return "توجد " + cantidad + " اعتماديات مفقودة لـ JGit. هل تريد تنزيلها من Maven Central؟";
	}

	public String jgitDependenciasDescargadas(int cantidad) {
		return "تم تنزيل الاعتماديات: " + cantidad;
	}

	public String jgitErroresDescarga() {
		return "أخطاء في التنزيل";
	}

	public String jgitReiniciarParaCargarClasspath() {
		return "أعد تشغيل " + Statics.nombre_cd.obtener() + " لكي يتم تحميل ملفات JAR الجديدة إلى classpath.";
	}

	public String jgitArtefactosFaltantes() {
		return "الحزم (Artifacts) المفقودة";
	}

	public String jgitArtefactosFaltantesClasspath() {
		return "الحزم (Artifacts) المفقودة في classpath";
	}

	public String jgitArtefactosFaltantesCarpeta() {
		return "الحزم (Artifacts) المفقودة في مجلد التثبيت";
	}

	public String jgitDependenciasEnCarpeta() {
		return "الاعتماديات المثبتة في المجلد";
	}

	public String jgitForgeNoSeleccionada() {
		return "لم يتم اختيار forge.";
	}

	public String jgitForgeNoRegistrada(String id) {
		return "الـ forge غير مسجلة: " + id;
	}

	public String jgitEscribaUrlForge() {
		return "عنوان URL للـ forge:";
	}

	public String jgitEscribaNombreRepositorio() {
		return "اسم المستودع:";
	}

	public String jgitEscribaDescripcionRepositorio() {
		return "وصف المستودع:";
	}

	public String jgitEscribaNamespaceOpcional() {
		return "Namespace اختياري:";
	}

	public String jgitEscribaTokenForge() {
		return "رمز API للـ forge:";
	}

	public String jgitErrorCrearRemote() {
		return "خطأ في إنشاء الـ remote";
	}

	@Override
	public String mensajeControlifyRemoveReloadingScreen() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف عدم توافق بين Controlify و Remove Reloading Screen.</b>"
				+ "<p>يحتوي السجل على الأسطر <b>Attempted to fetch default config before DefaultConfigManager was ready!</b> "
				+ "و <b>$rrls$init</b>، مما يشير عادةً إلى وجود تعارض بين <b>Controlify</b> و "
				+ "<b>Remove Reloading Screen</b>.</p>"
				+ "<p><b>السبب المحتمل:</b> يقوم Remove Reloading Screen بتعديل أجزاء من شاشة التحميل أو عملية التحميل، "
				+ "بينما يحاول Controlify تهيئة إعداداته قبل أن يكون النظام جاهزًا تمامًا.</p>"
				+ "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>" + "<li>أزل <b>Remove Reloading Screen</b>.</li>"
				+ "<li>أو قم بتحديث <b>Controlify</b> و <b>Remove Reloading Screen</b> إذا كانت هناك إصدارات جديدة متاحة.</li>"
				+ "<li>إذا استمرت المشكلة، احتفظ بـ <b>Controlify</b> وأزل أي إضافة تعدل شاشة التحميل.</li>" + "</ul>"
				+ "<p>غالبًا ما تسبب الإضافات التي تعدل شاشة التحميل عدم توافق مع إضافات أخرى، "
				+ "وعادةً ما تقدم فائدة عملية قليلة مقارنة بالمشاكل التي قد تسببها.</p>";
	}

	@Override
	public String nombreControlifyRemoveReloadingScreen() {
		return "عدم توافق: Controlify مقابل Remove Reloading Screen";
	}

	@Override
	public String mensajeBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "مشكلة محتملة مع Biomes O' Plenty والسوائل المخصصة.</b>"
				+ "<p>يحتوي السجل على الخطأ <b>class org.joml.Vector4f cannot be cast to class "
				+ "net.minecraft.client.renderer.fog.FogData</b> بالإضافة إلى مرجع لـ <b>Biomes O' Plenty</b>.</p>"
				+ "<p>هذا ربما مرتبط بـ <b>Biomes O' Plenty</b>، خاصةً بالمناطق الحيوية (biomes)، الضباب، "
				+ "أو السوائل المخصصة. ومع ذلك، ليس من المؤكد تمامًا أن Biomes O' Plenty هو السبب الوحيد.</p>"
				+ "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>"
				+ "<li>حاول تعديل بيانات اللاعب لنقله إلى موقع آخر في العالم.</li>"
				+ "<li>جرب تحميل العالم بدون <b>Biomes O' Plenty</b>.</li>"
				+ "<li>إذا تم تحميل العالم بعد نقل اللاعب، فمن المرجح أن المشكلة تحدث في منطقة محددة، "
				+ "أو منطقة حيوية محددة، أو سائل مخصص قريب.</li>"
				+ "<li>يمكنك أيضًا تجربة تحديث <b>Biomes O' Plenty</b> والإضافات المتعلقة بالعرض، الضباب، "
				+ "الظلال (shaders)، أو الأبعاد.</li>" + "</ul>"
				+ "<p>إذا سمح إزالة Biomes O' Plenty بتشغيل اللعبة، تحقق مما إذا كان اللاعب داخل أو بالقرب من منطقة حيوية "
				+ "أو سائل أضيف بواسطة هذه الإضافة.</p>";
	}

	@Override
	public String nombreBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "مشكلة محتملة: Biomes O' Plenty و FogData";
	}

	@Override
	public String mensajeKotlinReflectionInternalErrorVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف خطأ داخلي في انعكاس Kotlin.</b>"
				+ "<p>يحتوي السجل على <b>kotlin.reflect.jvm.internal.KotlinReflectionInternalError</b> مع رسالة مشابهة لـ "
				+ "<b>Property 'none' not resolved</b>.</p>"
				+ "<p>هذا النوع من الأخطاء شائع مع إصدارات معينة من <b>Fabric Language Kotlin</b> / <b>Kotlin</b>. "
				+ "في هذه الحالة، تظهر فئة من <b>Inventory Profiles Next</b>، ولكن نفس المشكلة يمكن أن تحدث أيضًا "
				+ "مع إضافات أخرى تستخدم Kotlin.</p>" + "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>"
				+ "<li>قم بتحديث <b>Fabric Language Kotlin</b> إلى الإصدار <b>2.3.40</b>، إذا كان متاحًا لإصدار Minecraft الخاص بك.</li>"
				+ "<li>إذا لم ينجح التحديث، حاول خفض <b>Fabric Language Kotlin</b> إلى الإصدار <b>2.3.10</b>.</li>"
				+ "<li>قم أيضًا بتحديث <b>Inventory Profiles Next</b> إذا ذكر السجل فئات من هذه الإضافة.</li>"
				+ "<li>إذا ظهر الخطأ مع إضافة أخرى، تحقق مما إذا كانت تلك الإضافة تعتمد على Kotlin وحاول تغيير إصدار "
				+ "<b>Fabric Language Kotlin</b>.</li>" + "</ul>" + "<p>مرجع تقني ذو صلة: "
				+ "<a href='https://github.com/FabricMC/fabric-language-kotlin/issues/183'>مشكلة Fabric Language Kotlin #183</a>.</p>";
	}

	@Override
	public String nombreKotlinReflectionInternalErrorVersion() {
		return "خطأ Kotlin: انعكاس داخلي";
	}

	public String tituloEscanerMCreator() {
		return "ماسح MCreator";
	}

	public String escanerMCreatorEscaneandoMods() {
		return "جاري فحص الإضافات...";
	}

	public String escanerMCreatorPorFavorEspera() {
		return "يرجى الانتظار.";
	}

	public String escanerMCreatorResultadosAnalisis() {
		return "نتائج تحليل MCreator:";
	}

	public String escanerMCreatorNoSeEncontraronMods() {
		return "لم يتم العثور على إضافات MCreator.";
	}

	public String escanerMCreatorEscaneoCompletado() {
		return "اكتمل الفحص.";
	}

	public String escanerMCreatorErrorDuranteEscaneo() {
		return "خطأ أثناء الفحص:";
	}

	public String escanerMCreatorCargando() {
		return "جاري التحميل...";
	}

	public String escanerMCreatorCompletado() {
		return "مكتمل";
	}

	public String escanerMCreatorError() {
		return "خطأ";
	}

	// Arabic (العربية)
	@Override
	public String textoNormal() {
		return "نص عادي";
	}

	@Override
	public String noSeEncontroConsolaParaArchivo() {
		return "لم يتم العثور على وحدة التحكم للملف: ";
	}

	@Override
	public String lineaSeleccionadaEnLectador() {
		return "السطر المحدد في القارئ: ";
	}

	// Arabic (العربية)
	@Override
	public String mensajeMotionBlurBufferCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "مشكلة محتملة مع Motion Blur.</b>"
				+ "<p>يحتوي السجل على إشارة إلى <b>net.natural.motionblur.shader.FrameBlendingManager.writeBlendParamsUBO</b> "
				+ "وأيضاً الخطأ <b>java.lang.IllegalStateException: Buffer already closed</b>.</p>"
				+ "<p>قد تظهر هذه الأسطر منفصلة في السجل، ولكن وجودها معاً يشير عادةً إلى أن المشكلة مرتبطة "
				+ "بـ mod <b>Motion Blur</b> أو بإدارته للـ shaders/buffers الرسومية.</p>"
				+ "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>" + "<li>جرب بدء اللعبة بدون <b>Motion Blur</b>.</li>"
				+ "<li>إذا بدأت اللعبة بشكل صحيح بدون هذا الـ mod، احتفظ به غير مثبت أو ابحث عن إصدار أحدث.</li>"
				+ "<li>يمكنك أيضاً التجربة بدون shaders أو mods أخرى متعلقة بالتصيير إذا استمرت المشكلة.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreMotionBlurBufferCerrado() {
		return "مشكلة محتملة: Motion Blur";
	}

	// Arabic (العربية)
	@Override
	public String mensajeGeneratorAcceleratorOwoVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تضارب محتمل مع Generator Accelerator.</b>"
				+ "<p>يحتوي السجل على اختلاف بين التوقيعات <b>Found</b> و <b>Available</b>، جنباً إلى جنب مع فئات من "
				+ "<b>Generator Accelerator</b>، على سبيل المثال <b>dev/sixik/generator_accelerator/common/features/FastTarget</b>.</p>"
				+ "<p>هذا الخطأ ناتج على الأرجح عن <b>Generator Accelerator</b>. قد يكون أيضاً مرتبطاً "
				+ "بتعارض بين هذا الـ mod وإصدارات معينة من <b>owo-lib</b>.</p>" + "<p><b>الخيارات الموصى بها:</b></p>"
				+ "<ul>" + "<li>جرب بدء اللعبة بدون <b>Generator Accelerator</b>.</li>"
				+ "<li>إذا بدأت اللعبة بشكل صحيح، احتفظ بهذا الـ mod غير مثبت أو ابحث عن إصدار مختلف.</li>"
				+ "<li>جرب تحديث أو تغيير إصدار <b>owo-lib</b>، خاصة إذا كانت هناك mods أخرى تعتمد على owo.</li>"
				+ "<li>تحقق من توافق <b>Generator Accelerator</b> و <b>owo-lib</b> والـ loader وإصدار Minecraft مع بعضها البعض.</li>"
				+ "</ul>" + "<p>السبب الأكثر احتمالاً هو أن Generator Accelerator يحاول تطبيق تعديل بتوقيع "
				+ "لا يتطابق مع الإصدار الحالي لفئة أو تبعية.</p>";
	}

	@Override
	public String nombreGeneratorAcceleratorOwoVersion() {
		return "تضارب محتمل: Generator Accelerator و owo-lib";
	}

	// Arabic (العربية)
	@Override
	public String mensajeFabricRenderingApiFaltaIndium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "يافتقد إلى مصير متوافق مع Fabric Rendering API.</b>"
				+ "<p>يحتوي السجل على خطأ حيث يُرجع <b>RendererAccess.getRenderer()</b> قيمة <b>null</b>، "
				+ "مما يسبب فشلًا عند محاولة استخدام <b>Renderer.materialFinder()</b>.</p>"
				+ "<p>تحدث هذه المشكلة عادةً عندما لا يكون <b>Fabric Rendering API</b> متاحًا بشكل صحيح. "
				+ "سبب شائع هو استخدام <b>Sodium</b>، خاصة الإصدارات القديمة التي تستبدل أو تعطل أجزاء "
				+ "من نظام التصيير المتوقع من قبل mods الأخرى.</p>" + "<p><b>الحل الموصى به:</b></p>" + "<ul>"
				+ "<li>قم بتثبيت mod <b>Indium</b>.</li>"
				+ "<li>تأكد من أن <b>Indium</b> متوافق مع إصدار <b>Sodium</b> و Fabric Loader و Minecraft الخاص بك.</li>"
				+ "<li>إذا كان Indium مثبتًا بالفعل، قم بتحديث <b>Sodium</b> و <b>Indium</b> و <b>Fabric API</b>.</li>"
				+ "<li>إذا استمرت المشكلة، جرب اللعب مؤقتًا بدون Sodium لتأكيد أن الخطأ مرتبط بالمصير.</li>" + "</ul>"
				+ "<p>عادةً ما يعيد Indium التوافق مع Fabric Rendering API للـ mods التي تعتمد على هذا النظام "
				+ "أثناء تثبيت Sodium.</p>";
	}

	@Override
	public String nombreFabricRenderingApiFaltaIndium() {
		return "يافتقد إلى Indium / Fabric Rendering API";
	}

	// Arabic (العربية)
	@Override
	public String mensajeEntradaDuplicadaIdModerno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم اكتشاف إدخال مكرر في سجل Minecraft.</b>"
				+ "<p>يحتوي السجل على خطأ مشابه لـ <b>Duplicate entry on id</b>، على سبيل المثال "
				+ "<b>current=maroon, previous=mint</b>.</p>"
				+ "<p>في الإصدارات الحديثة من Minecraft، يحدث هذا النوع من الأخطاء عادةً عندما يحاول اثنان من الـ mods تسجيل "
				+ "إدخالات مختلفة باستخدام نفس المعرف الداخلي.</p>" + "<p><b>الخيارات الموصى بها:</b></p>" + "<ul>"
				+ "<li>احذف أحد الـ mods الذي يسجل الإدخال المكرر.</li>"
				+ "<li>إذا تعرفت على الأسماء المذكورة في الخطأ، راجع أي mod يضيف هذه الإدخالات وجرب اللعب بدون ذلك الـ mod.</li>"
				+ "<li>إذا لم تتعرف على الأسماء، استخدم أداة <b>grepr</b> في الشريط الجانبي.</li>"
				+ "<li>في <b>grepr</b>، فعّل البحث داخل الملفات المضغوطة <b>.jar</b> و <b>.zip</b> و <b>.fpm</b>.</li>"
				+ "<li>فعّل أيضاً البحث في <b>الملفات الثنائية</b>، لأن بعض الأسماء أو المعرفات قد تكون داخل فئات مترجمة.</li>"
				+ "</ul>"
				+ "<p>ابحث عن القيم المذكورة في الخطأ، مثل <b>maroon</b> أو <b>mint</b>، للعثور على الـ mod الذي يحتوي عليها.</p>";
	}

	@Override
	public String nombreEntradaDuplicadaIdModerno() {
		return "إدخال مكرر في معرف الـ mod";
	}

	// Arabic (العربية)
	@Override
	public String nombreOpenGLMemoriaInsuficiente() {
		return "OpenGL – ذاكرة فيديو غير كافية";
	}

	@Override
	public String mensajeOpenGLMemoriaInsuficiente() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "أنتج Minecraft خطأ OpenGL بسبب نقص في الذاكرة الرسومية.</b>" + "<p>أطلق اللعبة:</p>"
				+ "<code>GL_OUT_OF_MEMORY</code>"
				+ "<p>هذا يعني عادةً أن بطاقة الرسومات أو النظام لم يتمكنوا من حجز ذاكرة كافية للملمسات، الظلال، النماذج، المخازن المؤقتة أو المؤثرات البصرية.</p>"
				+ "<p><b>الأسباب الشائعة:</b></p>" + "<ul>" + "<li>ظلال (Shaders) ثقيلة جداً.</li>"
				+ "<li>حزم موارد (Resource packs) عالية الدقة.</li>"
				+ "<li>الكثير من mods البصرية أو المتعلقة بالتصيير.</li>" + "<li>مسافة التصيير عالية جداً.</li>"
				+ "<li>قلة ذاكرة VRAM المتاحة.</li>" + "<li>تعريفات فيديو قديمة أو غير مستقرة.</li>" + "</ul>"
				+ "<p><b>الحل الموصى به:</b></p>" + "<ul>" + "<li>تعطيل الظلال مؤقتاً.</li>"
				+ "<li>استخدام حزم موارد ذات دقة أقل.</li>" + "<li>خفض مسافة التصيير والمحاكاة.</li>"
				+ "<li>تقليل جودة الرسومات، الظلال، الجسيمات و Mipmaps.</li>" + "<li>تحديث تعريفات بطاقة الرسومات.</li>"
				+ "<li>إغلاق البرامج الأخرى التي تستخدم GPU أو ذاكرة كبيرة.</li>" + "</ul>"
				+ "<p>إذا بدأ الخطأ بعد تثبيت shader أو حزمة ملمسات أو mod بصري، فمن المرجح أن يكون هو السبب.</p>";
	}

	// Arabic (العربية)
	@Override
	public String nombreErrorVerificacionBytecode() {
		return "VerifyError – bytecode أو mixin غير صالح";
	}

	@Override
	public String mensajeErrorVerificacionBytecode(String ubicacion, String razon, String claseSospechosa) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "وجد Minecraft خطأ في التحقق من bytecode.</b>"
				+ "<p>تحدث هذه المشكلة عادةً عندما يفشل التلاعب بـ bytecode، أو المحول (transformer)، أو الـ mixin.</p>"
				+ "<p>أطلق اللعبة:</p>" + "<code>java.lang.VerifyError</code>"
				+ (ubicacion.length() > 0 ? "<p><b>الموقع:</b></p><code>" + ubicacion + "</code>" : "")
				+ (razon.length() > 0 ? "<p><b>السبب:</b></p><code>" + razon + "</code>" : "")
				+ "<p><b>ما يجب البحث عنه:</b></p>" + "<ul>" + "<li>البحث في موقع الخطأ.</li>"
				+ "<li>البحث عن النوع المذكور في <code>Reason</code>.</li>"
				+ "<li>مراجعة تتبع المكدس (stack trace) للبحث عن فئات mods مشبوهة.</li>"
				+ "<li>البحث عن أسماء فئات mods حول الخطأ للحصول على أفكار.</li>" + "</ul>"
				+ "<p><b>الاستخدام الموصى به لـ Grepr:</b></p>" + "<ul>"
				+ "<li>افتح <b>Grepr</b> في الشريط الجانبي.</li>"
				+ "<li>فعّل الخيار للبحث داخل ملفات <code>.jar</code>، <code>.zip</code>، أو <code>.fpm</code>.</li>"
				+ "<li>ابحث عن الاسم الأساسي للفئة، وليس بالضرورة الحزمة الكاملة.</li>" + "</ul>"
				+ "<p>مثال: إذا ظهر <code>paquete.Clase</code>، ابحث فقط عن:</p>" + "<code>"
				+ (claseSospechosa.length() > 0 ? claseSospechosa : "Clase") + "</code>"
				+ "<p>يمكن أن يساعد ذلك في العثور على mod الذي يحتوي على هذه الفئة أو يعدلها.</p>"
				+ "<p>الحلول الشائعة: تحديث mod المتأثر، إزالة mods غير المتوافقة، مراجعة إضافات mod الرئيسي، أو التجربة بدون mods التي تستخدم mixins/transformers على نفس الفئة.</p>";
	}

	// Arabic (العربية)
	@Override
	public String errorMetodoFinalSobrescrito(String claseQueSobrescribe, String metodoFinal) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "خطأ في التوافق: يحاول أحد الـ mods تجاوز أسلوب نهائي.</b>"
				+ "<p>يحتوي السجل على خطأ <b>IncompatibleClassChangeError</b> مع النص "
				+ "<b>overrides final method</b>.</p>" + "<p>الفئة المتأثرة: <code>" + claseQueSobrescribe
				+ "</code></p>" + "<p>الأسلوب النهائي المتأثر: <code>" + metodoFinal + "</code></p>"
				+ "<p>يحدث هذا الخطأ عادةً عندما يتم تجميع الـ mod لإصدار مختلف من Minecraft، "
				+ "Forge، NeoForge، Fabric، Quilt، أو مكتبة أساسية.</p>" + "<p><b>ما يجب تجربته:</b></p>" + "<ul>"
				+ "<li>قم بتحديث الـ mod الذي يحتوي على الفئة المحددة.</li>"
				+ "<li>إذا بدأت المشكلة بعد تحديث Minecraft أو المحمل (loader)، فجرب إصدارًا متوافقًا من الـ mod.</li>"
				+ "<li>إذا كانت الفئة تنتمي إلى <b>Immersive Portals</b>، فتأكد من أن <b>Immersive Portals</b> يتطابق تمامًا مع إصدار Minecraft والمحمل الخاص بك.</li>"
				+ "<li>تجنب خلط الـ mods المصممة لإصدارات مختلفة من المحمل أو Minecraft.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorMetodoFinalSobrescrito() {
		return "يحاول أحد الـ mods تجاوز أسلوب نهائي";
	}

	// Arabic (العربية)
	@Override
	public String errorCrashProvocadoPorComando(String comandoDetectado) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم إغلاق Minecraft بسبب أمر تسبب في انهيار اللعبة.</b>"
				+ "<p>يشير السجل إلى أنه تم تنفيذ الأمر <code>" + comandoDetectado + "</code>.</p>"
				+ "<p>هذا يعني عادةً أن اللعبة لم تغلق بسبب خطأ عادي في الـ mods، بل لأن شخصاً ما "
				+ "استخدم أمراً مصمماً لإحداث انهيار يدوياً.</p>" + "<p><b>ما يجب مراجعته:</b></p>" + "<ul>"
				+ "<li>راجع من نفذ الأمر في وحدة التحكم أو داخل اللعبة.</li>"
				+ "<li>إذا كان ذلك اختباراً، يمكنك تجاهل هذا الانهيار.</li>"
				+ "<li>إذا حدث دون قصد، راجع كتل الأوامر (command blocks)، النصوص البرمجية، حزم البيانات (datapacks)، mods الإدارة، أو صلاحيات المشغلين.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreCrashProvocadoPorComando() {
		return "انهيار ناتج عن أمر";
	}

	// Arabic (العربية)
	public String impactoAlto() {
		return "مرتفع";
	}

	public String impactoMedio() {
		return "متوسط";
	}

	public String impactoBajo() {
		return "منخفض";
	}

	public String impactoBajoMedio() {
		return "منخفض/متوسط";
	}

	public String riesgoAlto() {
		return "مرتفع";
	}

	public String riesgoMedio() {
		return "متوسط";
	}

	public String riesgoBajo() {
		return "منخفض";
	}

	public String riesgoMedioAlto() {
		return "متوسط/مرتفع";
	}

	public String tituloCrearConfigBBE() {
		return "إنشاء تكوين Better Block Entities";
	}

	public String descripcionCrearConfigBBE() {
		return "ملف BBEConfig.json غير موجود.";
	}

	public String sugerenciaCrearConfigBBE() {
		return "إنشاء BBEConfig.json مع تحسينات للصناديق، الشالكر، اللافتات، الأسرة، الأجراس، والأعلام.";
	}

	public String tituloActivarOptimizacionMaestraBBE() {
		return "تفعيل التحسين الرئيسي لـ BBE";
	}

	public String descripcionActivarOptimizacionMaestraBBE() {
		return "لا يبدو أن Better Block Entities لديه التحسين الرئيسي مفعلاً.";
	}

	public String sugerenciaActivarOptimizacionMaestraBBE() {
		return "إضافة {\"option\":\"optimize.master\",\"value\":true}";
	}

	public String tituloActivarCullingTextoCartelesBBE() {
		return "تفعيل إخفاء نص اللافتات (Culling)";
	}

	public String descripcionActivarCullingTextoCartelesBBE() {
		return "يقلل من عرض نص اللافتات عن بُعد.";
	}

	public String sugerenciaActivarCullingTextoCartelesBBE() {
		return "إضافة {\"option\":\"misc.sign_text_culling\",\"value\":true}";
	}

	public String tituloAumentarSleepDelayEntityCulling() {
		return "زيادة sleepDelay لـ EntityCulling";
	}

	public String descripcionAumentarSleepDelayEntityCulling() {
		return "سيقوم EntityCulling بمراجعة الكيانات بشكل أقل تكراراً.";
	}

	public String sugerenciaAumentarSleepDelayEntityCulling() {
		return "\"sleepDelay\": 153";
	}

	public String tituloSubirLimiteHitboxEntityCulling() {
		return "رفع حد صندوق التصادم (Hitbox)";
	}

	public String descripcionSubirLimiteHitboxEntityCulling() {
		return "يسمح بسلوك إخفاء أكثر عدوانية قبل الانتقال إلى مسارات أبطأ.";
	}

	public String sugerenciaSubirLimiteHitboxEntityCulling() {
		return "\"hitboxLimit\": 90";
	}

	public String tituloDesactivarDatosF3EntityCulling() {
		return "تعطيل بيانات F3 لـ EntityCulling";
	}

	public String descripcionDesactivarDatosF3EntityCulling() {
		return "يزيل معلومات التصحيح الإضافية من الـ mod.";
	}

	public String sugerenciaDesactivarDatosF3EntityCulling() {
		return "\"disableF3\": true";
	}

	public String tituloActivarBufferingSignsImmediatelyFast() {
		return "تفعيل التخزين المؤقت التجريبي للافتات";
	}

	public String descripcionActivarBufferingSignsImmediatelyFast() {
		return "قد يحسن الأداء عند وجود الكثير من اللافتات.";
	}

	public String sugerenciaActivarBufferingSignsImmediatelyFast() {
		return "\"experimental_sign_text_buffering\": true";
	}

	public String tituloReducirConflictosResourcePacksImmediatelyFast() {
		return "تقليل التعامل مع تعارضات حزم الموارد";
	}

	public String descripcionReducirConflictosResourcePacksImmediatelyFast() {
		return "قد يزيل العمل الإضافي، ولكنه قد يسبب أيضاً مشاكل بصرية مع حزم الموارد.";
	}

	public String sugerenciaReducirConflictosResourcePacksImmediatelyFast() {
		return "\"experimental_disable_resource_pack_conflict_handling\": true";
	}

	public String tituloOcultarBotonNCR() {
		return "إخفاء زر No Chat Reports";
	}

	public String descripcionOcultarBotonNCR() {
		return "تغيير في الواجهة؛ لا يحسن إطارات الشاشة كثيراً، لكنه ينظف الشاشة.";
	}

	public String sugerenciaOcultarBotonNCR() {
		return "\"showNCRButton\": false";
	}

	public String tituloActivarMixinsExperimentalesLithium() {
		return "تفعيل mixins التجريبية لـ Lithium";
	}

	public String descripcionActivarMixinsExperimentalesLithium() {
		return "يفعّل تحسينات تجريبية إضافية.";
	}

	public String sugerenciaActivarMixinsExperimentalesLithium() {
		return "mixin.experimental=true";
	}

	public String tituloUsarDetectorThreadingPequenoFerriteCore() {
		return "استخدام مكتشف التفرع الصغير (Small Threading Detector)";
	}

	public String descripcionUsarDetectorThreadingPequenoFerriteCore() {
		return "يقلل استهلاك الذاكرة، لكنه قد يكون أكثر خطورة.";
	}

	public String sugerenciaUsarDetectorThreadingPequenoFerriteCore() {
		return "useSmallThreadingDetector=true";
	}

	public String tituloModernFixRecursosDinamicos() {
		return "تفعيل الموارد الديناميكية لـ ModernFix";
	}

	public String descripcionModernFixRecursosDinamicos() {
		return "قد يقلل استخدام الذاكرة والعمل من خلال تحميل الموارد بشكل أكثر كفاءة.";
	}

	public String tituloModernFixRenderizadoresDinamicosEntidades() {
		return "تفعيل عارضات الكيانات الديناميكية";
	}

	public String descripcionModernFixRenderizadoresDinamicosEntidades() {
		return "قد يحسن الأداء من خلال التعامل مع عارضات الكيانات بشكل أكثر كفاءة.";
	}

	public String tituloModernFixRenderizadoItemsRapido() {
		return "تفعيل العرض السريع للعناصر";
	}

	public String descripcionModernFixRenderizadoItemsRapido() {
		return "قد يحسن الأداء عند عرض العناصر.";
	}

	public String tituloModernFixWorldgenAllocation() {
		return "تقليل التخصيصات في توليد العالم (Worldgen)";
	}

	public String descripcionModernFixWorldgenAllocation() {
		return "قد يقلل من نفايات الذاكرة أثناء توليد العالم.";
	}

	public String tituloModernFixDeduplicacionIngredientes() {
		return "تفعيل إزالة تكرار المكونات";
	}

	public String descripcionModernFixDeduplicacionIngredientes() {
		return "يقلل الكائنات المكررة المتعلقة بالوصفات والمكونات.";
	}

	public String tituloSodiumRenderCielo() {
		return "تفعيل تحسين/عرض السماء في Sodium";
	}

	public String descripcionSodiumRenderCielo() {
		return "قد يضبط سلوك عرض السماء.";
	}

	public String tituloActivarLightmapCaching() {
		return "تفعيل تخزين خريطة الإضاءة مؤقتاً";
	}

	public String descripcionActivarLightmapCaching() {
		return "يتجنب إعادة حساب الإضاءة عندما لا تكون ضرورية.";
	}

	public String sugerenciaActivarLightmapCaching() {
		return "enable_lightmap_caching: true";
	}

	public String tituloOcultarTextoF3BadOptimizations() {
		return "إخفاء نص F3 لـ BadOptimizations";
	}

	public String descripcionOcultarTextoF3BadOptimizations() {
		return "يقلل ضجيج التصحيح في شاشة F3.";
	}

	public String sugerenciaOcultarTextoF3BadOptimizations() {
		return "show_f3_text: false";
	}

	public String tituloDesactivarLogConfigBadOptimizations() {
		return "تعطيل سجل التكوين";
	}

	public String descripcionDesactivarLogConfigBadOptimizations() {
		return "يتجنب طباعة كامل التكوين عند البدء.";
	}

	public String sugerenciaDesactivarLogConfigBadOptimizations() {
		return "log_config: false";
	}

	public String tituloActivarSerializadorGCFreeC2ME() {
		return "تفعيل المسلسل الخالي من جامع القمامة لـ C2ME";
	}

	public String descripcionActivarSerializadorGCFreeC2ME() {
		return "يقلل تخصيصات الذاكرة عند تحميل أو حفظ القطع (chunks).";
	}

	public String sugerenciaActivarSerializadorGCFreeC2ME() {
		return "[ioSystem] gcFreeChunkSerializer = true";
	}

	public String tituloDesactivarSyncPlayerTicketsC2ME() {
		return "تعطيل syncPlayerTickets";
	}

	public String descripcionDesactivarSyncPlayerTicketsC2ME() {
		return "قد يحسن أداء القطع، لكنه قد يؤثر على الأجهزة التقنية (contraptions).";
	}

	public String sugerenciaDesactivarSyncPlayerTicketsC2ME() {
		return "[chunkSystem] syncPlayerTickets = false";
	}

	public String tituloUsarCullingHojasDepthMoreCulling() {
		return "استخدام إخفاء الأوراق بوضع DEPTH";
	}

	public String descripcionUsarCullingHojasDepthMoreCulling() {
		return "يستخدم وضع إخفاء أوراق أكثر عدوانية من الوضع العادي.";
	}

	public String sugerenciaUsarCullingHojasDepthMoreCulling() {
		return "leavesCullingMode = \"DEPTH\"";
	}

	public String tituloActivarEndGatewayCullingMoreCulling() {
		return "تفعيل إخفاء بوابة النهاية (End Gateway)";
	}

	public String descripcionActivarEndGatewayCullingMoreCulling() {
		return "يتجنب العرض غير الضروري لبوابات النهاية.";
	}

	public String sugerenciaActivarEndGatewayCullingMoreCulling() {
		return "endGatewayCulling = true";
	}

	public String tituloActivarActivationRangeServerCore() {
		return "تفعيل نطاق التنشيط (Activation Range)";
	}

	public String descripcionActivarActivationRangeServerCore() {
		return "يقلل تحديثات (ticks) الكيانات البعيدة عن اللاعب.";
	}

	public String sugerenciaActivarActivationRangeServerCore() {
		return "activation-range: enabled: true";
	}

	public String tituloActivarRangoVerticalServerCore() {
		return "تفعيل النطاق العمودي";
	}

	public String descripcionActivarRangoVerticalServerCore() {
		return "يقلل تحديثات الكيانات التي تكون عالية جداً أو منخفضة جداً عن اللاعب.";
	}

	public String sugerenciaActivarRangoVerticalServerCore() {
		return "use-vertical-range: true";
	}

	// Arabic (العربية)
	public String impactoNegativoAlto() {
		return "تأثير سلبي مرتفع";
	}

	public String advertenciaModsCulling() {
		return "قد تسبب مودات الإخفاء (culling) تعارضات مع بعض المودات، أو انهيار اللعبة، أو أخطاء توقف تحديث (tick) اللعبة بشكل صحيح، كما قد تعطل عمل المزارع الآلية أو المصانع.";
	}

	public String tituloModBadOptimizations() {
		return "إضافة BadOptimizations";
	}

	public String descripcionModBadOptimizations() {
		return "يضيف تحسينات مصغرة للعميل مثل تخزين خريطة الإضاءة مؤقتاً، وتخزين السماء مؤقتاً، وتقليل الاستدعاءات غير الضرورية.";
	}

	public String tituloModBBE() {
		return "إضافة Better Block Entities";
	}

	public String descripcionModBBE() {
		return "يحسن عرض الكيانات الكتلية (block entities) مثل الصناديق، الشالكر، الأسرة، الأجراس، الأعلام، واللافتات.";
	}

	public String tituloModC2ME() {
		return "إضافة Concurrent Chunk Management Engine";
	}

	public String descripcionModC2ME() {
		return "يحسن تحميل وتوليد وإدارة القطع (chunks) باستخدام المعالجة المتزامنة. قد يكون قوياً جداً، لكنه قد يسبب أيضاً تعارضات في حزم المودات الكبيرة.";
	}

	public String tituloModEntityCulling() {
		return "إضافة EntityCulling";
	}

	public String descripcionModEntityCulling() {
		return "يمنع عرض الكيانات غير المرئية. " + advertenciaModsCulling();
	}

	public String tituloModFerriteCore() {
		return "إضافة FerriteCore";
	}

	public String descripcionModFerriteCore() {
		return "يقلل استخدام الذاكرة من خلال إزالة التكرار وهياكل داخلية أكثر كفاءة.";
	}

	public String tituloModImmediatelyFast() {
		return "إضافة ImmediatelyFast";
	}

	public String descripcionModImmediatelyFast() {
		return "يحسن أجزاء مختلفة من العرض الفوري، النصوص، المخازن المؤقتة، الخرائط، والواجهة.";
	}

	public String tituloModLithium() {
		return "إضافة Lithium";
	}

	public String descripcionModLithium() {
		return "يحسن منطق اللعبة، الكيانات، الكتل، الفيزياء، وأنظمة أخرى دون تغيير سلوك اللعبة الأساسي (vanilla) كثيراً.";
	}

	public String tituloModModernFix() {
		return "إضافة ModernFix";
	}

	public String descripcionModModernFix() {
		return "يضيف العديد من تحسينات الذاكرة، التحميل، الموارد، والأداء العام. قد تتعارض أدواته المتعلقة بـ atlas مع المودات التي تصغر حجم atlas.";
	}

	public String tituloModMoreCulling() {
		return "إضافة More Culling";
	}

	public String descripcionModMoreCulling() {
		return "يضيف إخفاء (culling) للكتل، الأوراق، إطارات العناصر، اللوحات، المطر، المنارات، وعناصر أخرى. "
				+ advertenciaModsCulling();
	}

	public String tituloModScalableLux() {
		return "إضافة ScalableLux";
	}

	public String descripcionModScalableLux() {
		return "يحسن حسابات الإضاءة وقد يعزز الأداء في العوالم ذات التغييرات الكثيرة في الإضاءة.";
	}

	public String tituloModServerCore() {
		return "إضافة ServerCore";
	}

	public String descripcionModServerCore() {
		return "يضيف تحسينات من جانب الخادم، نطاق التنشيط، ضوابط حد المخلوقات (mobcaps)، تقليل التحديثات (ticks)، وتحسينات التحميل.";
	}

	public String tituloModSodium() {
		return "إضافة Sodium";
	}

	public String descripcionModSodium() {
		return "المود الرئيسي لتحسين العرض. عادةً ما يكون من أهم التحسينات لمعدل الإطارات (FPS).";
	}

	public String tituloModVMP() {
		return "إضافة Very Many Players";
	}

	public String descripcionModVMP() {
		return "يحسن أنظمة الخادم للتعامل مع عدد كبير من اللاعبين. معرف المود المتوقع هو vmp.";
	}

	public String tituloModMCMT() {
		return "إضافة MCMT";
	}

	public String descripcionModMCMT() {
		return "يحاول استخدام تعدد الأنوية (multi-threading) لأجزاء من خادم Minecraft. قد يحسن الأداء في بعض الحالات، لكنه يحمل خطراً عالياً للتعارضات، أخطاء التحديث، وسلوك غريب.";
	}

	public String tituloLiabilityUranium() {
		return "إزالة Uranium";
	}

	public String descripcionLiabilityUranium() {
		return "Uranium هو مود مصمم عمدًا لإبطاء اللعبة. لا ينبغي تثبيته إذا كنت تريد أداءً أفضل.";
	}

	// Arabic (العربية)
	public String tituloAmbientalSinXmx() {
		return "تعيين الحد الأقصى لذاكرة Java";
	}

	public String descripcionAmbientalSinXmx(int mods, String minimo, String maximoSeguro) {
		return "لم يتم اكتشاف -Xmx في الوسائط المقدمة. بالنسبة لـ " + mods + " مودات، الحد الأدنى المقترح هو " + minimo
				+ "، دون تجاوز حوالي " + maximoSeguro + ".";
	}

	public String sugerenciaAmbientalSinXmx(String minimo) {
		return "إضافة -Xmx" + minimo.replace(" ", "");
	}

	public String tituloAmbientalDemasiadaMemoria() {
		return "تقليل الذاكرة المخصصة";
	}

	public String descripcionAmbientalDemasiadaMemoria(String xmx, String total, String maximoSeguro) {
		return "تم تخصيص " + xmx + " من أصل " + total
				+ ". لا ينصح بتخصيص أكثر من 80% من ذاكرة الوصول العشوائي (RAM) المتاحة.";
	}

	public String sugerenciaAmbientalDemasiadaMemoria(String maximoSeguro) {
		return "تقليل -Xmx إلى " + maximoSeguro + " أو أقل.";
	}

	public String tituloAmbientalMemoriaInsuficiente() {
		return "زيادة الذاكرة المخصصة";
	}

	public String descripcionAmbientalMemoriaInsuficiente(int mods, String xmx, String minimo) {
		return "تم تخصيص " + xmx + " للنسخة. بالنسبة لـ " + mods + " مودات، الحد الأدنى المقترح هو " + minimo + ".";
	}

	public String sugerenciaAmbientalMemoriaInsuficiente(String minimo) {
		return "زيادة -Xmx إلى " + minimo + " على الأقل.";
	}

	public String tituloAmbientalJava8GC() {
		return "استخدام G1GC أو Shenandoah في Java 8";
	}

	public String descripcionAmbientalJava8GC() {
		return "في Java 8، يوصى باستخدام G1GC أو Shenandoah لتقليل فترات التوقف وتحسين الاستقرار.";
	}

	public String sugerenciaAmbientalJava8GC() {
		return "إضافة -XX:+UseG1GC أو -XX:+UseShenandoahGC.";
	}

	public String tituloAmbientalZGC() {
		return "استخدام ZGC";
	}

	public String descripcionAmbientalZGC(String ramTotal) {
		return "يحتوي الجهاز على أكثر من 12 جيجابايت من ذاكرة الوصول العشوائي (" + ramTotal
				+ "). إذا كانت توزيعة Java تدعم ذلك، يمكن لـ ZGC تقليل فترات توقف جامع القمامة.";
	}

	public String sugerenciaAmbientalZGC() {
		return "في Java 17 أو أعلى، جرب -XX:+UseZGC.";
	}

	public String tituloAmbientalAikar() {
		return "إضافة معلمات Aikar";
	}

	public String descripcionAmbientalAikar() {
		return "في Java 17 أو الإصدارات الأقدم، تحسن معلمات Aikar عادةً سلوك G1GC لمinecraft.";
	}

	public String sugerenciaAmbientalAikar() {
		return "استخدم معلمات Aikar، بما في ذلك -XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200.";
	}

	public String tituloAmbientalRedHatJDK() {
		return "استخدام Red Hat JDK";
	}

	public String descripcionAmbientalRedHatJDK(int javaMayor, String os) {
		return "بالنسبة لـ Java " + javaMayor + " على " + os + "، يوصى بـ Red Hat JDK للاستقرار والتوافق.";
	}

	public String sugerenciaAmbientalRedHatJDK() {
		return "تثبيت Red Hat JDK لـ Java 8 أو Java 11.";
	}

	public String tituloAmbientalAzulPrime() {
		return "النظر في Azul Prime";
	}

	public String descripcionAmbientalAzulPrime() {
		return "على Linux مع Java 16 أو أعلى وأكثر من 16 جيجابايت من ذاكرة الوصول العشوائي، قد يكون Azul Prime خياراً جيداً للأداء.";
	}

	public String sugerenciaAmbientalAzulPrime() {
		return "جرب Azul Prime إذا كان الجهاز يحتوي على أكثر من 16 جيجابايت من ذاكرة الوصول العشوائي.";
	}

	public String tituloAmbientalGraalVM() {
		return "النظر في GraalVM";
	}

	public String descripcionAmbientalGraalVM() {
		return "مع Java 16 أو أعلى وأكثر من 16 جيجابايت من ذاكرة الوصول العشوائي، يمكن أن يكون GraalVM بديلاً مفيداً خارج Linux.";
	}

	public String sugerenciaAmbientalGraalVM() {
		return "جرب GraalVM إذا كان الجهاز يحتوي على أكثر من 16 جيجابايت من ذاكرة الوصول العشوائي.";
	}

	public String tituloAmbientalDiscoBajo() {
		return "مراجعة المساحة الحرة على القرص";
	}

	public String descripcionAmbientalDiscoBajo(String libre) {
		return "القرص لديه مساحة حرة قليلة: " + libre
				+ ". قد يفشل Minecraft، أو يصبح الحفظ بطيئاً، أو تتلف البيانات إذا نفدت المساحة.";
	}

	public String sugerenciaAmbientalDiscoBajo() {
		return "تحرير مساحة حتى يتوفر 20 جيجابايت على الأقل.";
	}

	public String tituloAmbientalWindowsRHEL9() {
		return "النظر في RHEL 9 للاختبار";
	}

	public String descripcionAmbientalWindowsRHEL9() {
		return "على Windows، يوصى بالنظر في RHEL 9 لأنه يتضمن Red Hat JDK، وهو مستقر، ويمكن تنزيله مجاناً للأفراد، وهو حيث تتم معظم الاختبارات.";
	}

	public String sugerenciaAmbientalWindowsRHEL9() {
		return "جرب النسخة على RHEL 9 إذا كنت تبحث عن أقصى استقرار للاختبار.";
	}

	public String tituloAmbientalRaptorLake() {
		return "تحذير Intel Raptor Lake";
	}

	public String descripcionAmbientalRaptorLake() {
		return "تم اكتشاف مشكلة Raptor Lake المحددة بواسطة التحقق الحالي. قد يسبب هذا عدم استقرار، وانهيارات، وأخطاء تبدو وكأنها ناتجة عن حزمة المودات.";
	}

	public String sugerenciaAmbientalRaptorLake() {
		return "قم بتحديث BIOS/الكود الدقيق (microcode) وراجع تحذير Raptor Lake قبل إلقاء اللوم على حزمة المودات.";
	}

	// Arabic (العربية)
	@Override
	public String tituloAmbientalNeoForge1201Antiguo() {
		return "تم اكتشاف نسخة قديمة من NeoForge 1.20.1";
	}

	@Override
	public String descripcionAmbientalNeoForge1201Antiguo() {
		return "تم اكتشاف FancyModLoader 47 أو مسار متوافق مع NeoForge 1.20.1. "
				+ "كان NeoForge 1.20.1 تفرعاً من MinecraftForge 1.20.1 وعادة ما يكون متوافقاً على مستوى الثنائيات (binary)، "
				+ "لكن هذا الفرع تم التخلي عنه مبكراً وقد تفتقر إلى العديد من التحسينات المتاحة في Forge.";
	}

	@Override
	public String sugerenciaAmbientalNeoForge1201Antiguo() {
		return "بالنسبة للإصدار 1.20.1، إذا سمحت حزمة المودات بذلك، فكر في استخدام MinecraftForge 1.20.1 بدلاً من NeoForge 1.20.1.";
	}

	@Override
	public String tituloAmbientalGPU() {
		return "تم اكتشاف مشكلة في وحدة معالجة الرسومات (GPU)";
	}

	@Override
	public String descripcionAmbientalGPU() {
		return "كشف فحص آخر بالفعل عن مشكلة محتملة في وحدة معالجة الرسومات، أو OpenGL، أو اختيار بطاقة الرسومات.";
	}

	@Override
	public String sugerenciaAmbientalGPU() {
		return "تأكد من أن Minecraft يستخدم بطاقة الرسومات الصحيحة، وقم بتحديث التعريفات، وتجنب الإعدادات الهجينة غير المستقرة.";
	}

	// Arabic (العربية)
	@Override
	public String gpuFixTitulo() {
		return "إعدادات وحدة معالجة الرسومات (GPU)";
	}

	@Override
	public String gpuFixBotonSidebar() {
		return "وحدة معالجة الرسومات";
	}

	@Override
	public String gpuFixBotonAplicar() {
		return "تطبيق الإعدادات";
	}

	@Override
	public String gpuFixBotonFuenteTLauncher() {
		return "فتح دليل TLauncher";
	}

	@Override
	public String gpuFixBotonVirusTotal() {
		return "فتح تحليل VirusTotal";
	}

	@Override
	public String gpuFixBotonOptimusLinux() {
		return "فتح دليل NVIDIA Optimus";
	}

	@Override
	public String gpuFixTextoWindows() {
		return "اكتشف " + Statics.nombre_cd.obtener()
				+ " أن Minecraft قد لا يستخدم وحدة معالجة الرسومات عالية الأداء.\n\n"
				+ "في Windows، يمكن تعيين مفاتيح التسجيل في "
				+ "HKEY_CURRENT_USER\\\\Software\\\\Microsoft\\\\DirectX\\\\UserGpuPreferences "
				+ "لفرض استخدام javaw.exe لوحدة معالجة الرسومات المخصصة.\n\n"
				+ "GpuPreference=0 = قرار تلقائي من Windows.\n"
				+ "GpuPreference=1 = توفير الطاقة / وحدة معالجة رسومات مدمجة.\n"
				+ "GpuPreference=2 = وحدة معالجة رسومات عالية الأداء.\n\n"
				+ "تم الحصول على جزء من هذه المعلومات بفضل البحث المنشور بواسطة TLauncher والتحليل "
				+ "المتاح للسلوك في VirusTotal.";
	}

	@Override
	public String gpuFixTextoLinux() {
		return "اكتشف " + Statics.nombre_cd.obtener() + " مشكلة محتملة تتعلق بـ NVIDIA Optimus أو PRIME.\n\n"
				+ "اعتماداً على توزيعة Linux المستخدمة، قد يكون من الضروري إعداد NVIDIA Optimus، "
				+ "أو nvidia-prime، أو switcheroo-control، أو أنظمة هجينة أخرى.\n\n"
				+ "في Fedora/RHEL والمشتقات منها، يوصى عادةً باتباع وثائق RPMFusion.\n\n"
				+ "سيقوم الزر السفلي بفتح الوثائق الرسمية الموصى بها.";
	}

	@Override
	public String gpuFixTextoMac() {
		return "اكتشف " + Statics.nombre_cd.obtener() + " مشكلة محتملة في اختيار وحدة معالجة الرسومات.\n\n"
				+ "في بعض أنظمة macOS ذات الرسوميات الهجينة، من الممكن فرض استخدام وحدة معالجة الرسومات المخصصة "
				+ "من خلال إعدادات النظام المتقدمة.\n\n"
				+ "سيحاول زر التطبيق تنفيذ أمر لإعطاء الأولوية لوحدة معالجة الرسومات عالية الأداء.";
	}

	@Override
	public String gpuFixTextoOtroSistema() {
		return "اكتشف " + Statics.nombre_cd.obtener() + " مشكلة محتملة تتعلق بوحدة معالجة الرسومات، "
				+ "ولكن لا يوجد تنفيذ خاص لهذا النظام التشغيل.";
	}

	@Override
	public String gpuFixLinuxManual() {
		return "في Linux، عادةً ما يجب إجراء الإعداد يدوياً اعتماداً على التوزيعة، "
				+ "وتعريف NVIDIA، ونظام Optimus/PRIME المستخدم.";
	}

	@Override
	public String gpuFixSistemaNoSoportado() {
		return "نظام التشغيل غير مدعوم للإعداد التلقائي لوحدة معالجة الرسومات.";
	}

	@Override
	public String gpuFixJavaNoDetectado() {
		return "تعذر اكتشاف المسار الحالي لـ javaw.exe.";
	}

	@Override
	public String gpuFixWindowsAplicado(String ruta) {
		return "تم تطبيق إعدادات وحدة معالجة الرسومات بنجاح لـ:\n\n" + ruta + "\n\n"
				+ "تشير GpuPreference=2 إلى وحدة معالجة رسومات عالية الأداء.";
	}

	@Override
	public String gpuFixErrorAplicando() {
		return "حدث خطأ أثناء محاولة تطبيق إعدادات وحدة معالجة الرسومات";
	}

	@Override
	public String gpuFixMacAplicado() {
		return "تم تطبيق إعدادات وحدة معالجة الرسومات عالية الأداء.";
	}

	@Override
	public String gpuFixMacError() {
		return "تعذر تطبيق إعدادات وحدة معالجة الرسومات في macOS";
	}

	// Arabic (العربية)
	@Override
	public String rendimientoTitulo() {
		return "مدير الأداء";
	}

	@Override
	public String rendimientoBotonSidebar() {
		return "الأداء";
	}

	@Override
	public String rendimientoBotonAnalizar() {
		return "تحليل الأداء";
	}

	@Override
	public String rendimientoBotonAbrirGPU() {
		return "فتح إعدادات وحدة معالجة الرسومات (GPU)";
	}

	@Override
	public String rendimientoDescripcion() {
		return "تراجع هذه اللوحة المشكلات البيئية، والـ mods الموصى بها أو الخطرة، وخيارات التكوين التي يمكن أن تحسن الأداء. لا تعمل جميع الخيارات معاً، ولا تناسب جميع إصدارات Minecraft، وليست متوافقة مع كل محمل mods. هذا أمر طبيعي: لست بحاجة إلى درجة مثالية في التحسين.";
	}

	@Override
	public String rendimientoNotaCompatibilidad() {
		return "ملاحظة: هذه الاقتراحات هي احتمالات وليست أمراً بتطبيق كل شيء. قد تتعارض بعض الخيارات مع بعضها البعض أو لا تكون مناسبة لإصدارك، أو المشغل، أو محمل mods، أو حزمة mods الخاصة بك.";
	}

	@Override
	public String rendimientoPestanaResumen() {
		return "الملخص";
	}

	@Override
	public String rendimientoPestanaAmbiental() {
		return "المشكلات البيئية";
	}

	@Override
	public String rendimientoPestanaMods() {
		return "الـ mods الموصى بها والمخاطر";
	}

	@Override
	public String rendimientoPestanaConfigs() {
		return "خيارات التكوين";
	}

	@Override
	public String rendimientoResumenTitulo() {
		return "ملخص التحليل";
	}

	@Override
	public String rendimientoResumenAmbiental(int cantidad) {
		return "المشكلات البيئية المكتشفة: " + cantidad;
	}

	@Override
	public String rendimientoResumenMods(int cantidad) {
		return "الاقتراحات أو المخاطر المتعلقة بالـ mods المكتشفة: " + cantidad;
	}

	@Override
	public String rendimientoResumenConfigs(int cantidad) {
		return "اقتراحات التكوين المكتشفة: " + cantidad;
	}

	@Override
	public String rendimientoResumenGPU() {
		return "تم اكتشاف مشكلة في وحدة معالجة الرسومات (GPU). لذلك تم تفعيل الزر لفتح إعدادات GPU.";
	}

	@Override
	public String rendimientoSinHallazgos() {
		return "لم يتم العثور على اقتراحات في هذا القسم.";
	}

	@Override
	public String rendimientoSugerencia() {
		return "اقتراح";
	}

	@Override
	public String rendimientoColorFondo() {
		return "الأداء - الخلفية";
	}

	@Override
	public String rendimientoColorPanel() {
		return "الأداء - اللوحة";
	}

	@Override
	public String rendimientoColorTexto() {
		return "الأداء - النص";
	}

	@Override
	public String rendimientoColorTextoSecundario() {
		return "الأداء - النص الثانوي";
	}

	@Override
	public String rendimientoColorBoton() {
		return "الأداء - الزر";
	}

	@Override
	public String rendimientoColorBotonTexto() {
		return "الأداء - نص الزر";
	}

	@Override
	public String rendimientoColorSeleccion() {
		return "الأداء - التحديد";
	}

	// Arabic (العربية)
	@Override
	public String mensajeDialogoCompartirPrimitiva() {
		return "لقد تعرضت للانهيار. إذا لم تظهر نافذة منبثقة تحتوي على حل، يرجى إرسال السجلات إلى مركز الدعم.";
	}

	@Override
	public String irAModoNormalEstiloTL() {
		return "الانتقال إلى الوضع العادي";
	}

	@Override
	public String noHayEnlacesParaCopiar() {
		return "لا توجد روابط للنسخ.";
	}

	@Override
	public String error_inesperado() {
		return "خطأ غير متوقع";
	}

	@Override
	public String centroDeSoporte() {
		return "مركز الدعم";
	}

	@Override
	public String noHayCentroSoporteConfigurado() {
		return "لم يتم تكوين مركز دعم.";
	}

	// Arabic (العربية)
	public String historialMCLogs() {
		return "سجل MCLogs";
	}

	public String endpoint() {
		return "نقطة النهاية (Endpoint)";
	}

	public String slug() {
		return "المعرف (Slug)";
	}

	public String tokenEliminacion() {
		return "رمز الحذف";
	}

	public String enlace() {
		return "الرابط";
	}

	public String lineas() {
		return "الأسطر";
	}

	public String errores() {
		return "الأخطاء";
	}

	public String eliminarRegistroMCLogs() {
		return "حذف السجل";
	}

	public String faltanDatosParaEliminarMCLogs() {
		return "المعرف (slug) أو رمز الحذف مفقود.";
	}

	public String confirmarEliminarMCLogs() {
		return "هل أنت متأكد من رغبتك في حذف هذا السجل من MCLogs؟";
	}

	public String registroEliminadoMCLogs() {
		return "تم حذف السجل بنجاح.";
	}

	public String confirmar() {
		return "تأكيد";
	}

	public String colorCampoTexto() {
		return "لون حقل النص";
	}

	// Arabic (العربية)
	public String historialCDPaste() {
		return "سجل CDPaste";
	}

	public String enlaceRaw() {
		return "الرابط الخام (Raw)";
	}

	public String tamano() {
		return "الحجم";
	}

	public String eliminarRegistroCDPaste() {
		return "حذف سجل CDPaste";
	}

	public String faltanDatosParaEliminarCDPaste() {
		return "معرف السجل (slug) لـ CDPaste مفقود.";
	}

	public String confirmarEliminarCDPaste() {
		return "هل أنت متأكد من رغبتك في حذف هذا السجل من CDPaste؟";
	}

	public String registroEliminadoCDPaste() {
		return "تم حذف سجل CDPaste بنجاح.";
	}

	// Arabic (العربية)
	public String launcherGenerico() {
		return "عام";
	}

	public String launcherServidorMinecraft() {
		return "خادم Minecraft";
	}

	public String descargandoYPreparandoEnlaces() {
		return "جاري التنزيل وإعداد الروابط...";
	}

	public String seleccioneArchivoLog() {
		return "اختر ملف سجل";
	}

	public String archivoNoValido() {
		return "الملف غير صالح.";
	}

	public String archivoSeleccionado() {
		return "تم اختيار الملف:";
	}

	public String presioneGuardarParaAgregarAnalisis() {
		return "اضغط على حفظ وإغلاق لإضافته إلى التحليل.";
	}

	public String errorAlCargarArchivoArrastrado() {
		return "خطأ في تحميل الملف المسحوب";
	}

	public String errorAlAbrirArchivo() {
		return "خطأ في فتح الملف";
	}

	public String errorDosPuntos() {
		return "خطأ";
	}

	public String eliminarRegistros() {
		return "حذف السجلات";
	}

	// Arabic (العربية)
	public String editorConfigsMods() {
		return "محرر إعدادات المودات";
	}

	public String abrirConfig() {
		return "فتح الإعدادات";
	}

	public String guardarConfig() {
		return "حفظ الإعدادات";
	}

	public String recargarConfig() {
		return "إعادة تحميل";
	}

	public String rutaConfig() {
		return "المسار";
	}

	public String tipoConfig() {
		return "النوع";
	}

	public String claveConfig() {
		return "المفتاح";
	}

	public String valorConfig() {
		return "القيمة";
	}

	public String buscarConfig() {
		return "بحث";
	}

	public String sinArchivoSeleccionado() {
		return "لم يتم اختيار أي ملف";
	}

	public String archivoNoSoportado() {
		return "الملف غير مدعوم من قبل أي محرك متاح";
	}

	public String configGuardada() {
		return "تم حفظ الإعدادات بنجاح";
	}

	public String errorCargandoConfig() {
		return "خطأ في تحميل الإعدادات";
	}

	public String errorGuardandoConfig() {
		return "خطأ في حفظ الإعدادات";
	}

	public String seleccionarArchivoConfig() {
		return "اختر ملف الإعدادات";
	}

	// Arabic (العربية)
	public String suprimirConsolaCD() {
		return "إخفاء وحدة تحكم " + Statics.nombre_cd.obtener();
	}

	public String suprimirVerificacionDeStacktrazos() {
		return "إخفاء فحص تتبع المكدس (stacktrace)";
	}

	public String importadorBotonFusionar() {
		return "دمج";
	}

	// Arabic (العربية)
	@Override
	public String mod() {
		return "المود";
	}

	@Override
	public String version() {
		return "الإصدار";
	}

	@Override
	public String claseEncontrada() {
		return "تم العثور على الفئة";
	}

	@Override
	public String coincidencias() {
		return "التطابقات";
	}

	@Override
	public String resultadosDeBusqueda() {
		return "نتائج البحث";
	}

	@Override
	public String desconocido() {
		return "غير معروف";
	}

	@Override
	public String desconocida() {
		return "غير معروفة";
	}

	@Override
	public String curseForgeUrl() {
		return "رابط CurseForge";
	}

	@Override
	public String modrinthUrl() {
		return "رابط Modrinth";
	}

	@Override
	public String modsEncontradosPara(String clase) {
		return "المودات الموجودة لـ " + clase;
	}

	// Arabic (العربية)
	@Override
	public String entradaCarpetaInvalida(String ruta) {
		return "مدخل مجلد غير صالح: " + ruta;
	}

	@Override
	public String carpetaSinHashes(String ruta) {
		return "مجلد بدون تجزئات (hashes): " + ruta;
	}

	@Override
	public String noSePudoAccederCarpeta(String ruta) {
		return "تعذر الوصول إلى المجلد: " + ruta;
	}

	@Override
	public String archivoFaltanteEnCarpeta(String ruta, String subRuta) {
		return "ملف مفقود في المجلد: " + ruta + "/" + subRuta;
	}

	@Override
	public String hashIncorrectoEn(String ruta, String subRuta) {
		return "تجزئة (hash) غير صحيحة في: " + ruta + "/" + subRuta;
	}

	@Override
	public String archivoNoAutorizadoEnCarpeta(String ruta, String subRuta) {
		return "ملف غير مصرح به في المجلد: " + ruta + "/" + subRuta;
	}

	@Override
	public String entradaArchivoInvalida(String ruta) {
		return "مدخل ملف غير صالح: " + ruta;
	}

	@Override
	public String hashFaltanteParaArchivo(String ruta) {
		return "تجزئة (hash) مفقودة للملف: " + ruta;
	}

	@Override
	public String archivoFaltante(String ruta) {
		return "ملف مفقود: " + ruta;
	}

	@Override
	public String errorAlLeerArchivo(String ruta) {
		return "خطأ في قراءة الملف: " + ruta;
	}

	@Override
	public String hashIncorrectoParaArchivo(String ruta) {
		return "تجزئة (hash) غير صحيحة للملف: " + ruta;
	}

	// Arabic (العربية)
	@Override
	public String listo() {
		return "تم!";
	}

	public String error_al_cargar_plantilla_desde_disco() {
		return "خطأ في تحميل القالب من القرص: ";
	}

	public String no_se_encontro_plantilla_restablecer() {
		return "لم يتم العثور على القالب. يرجى إعادة التعيين باستخدام زر 'إعادة تعيين القالب'.";
	}

	public String plantilla_guardada_en() {
		return "تم حفظ القالب في: ";
	}

	public String plantilla_restablecida_correctamente() {
		return "تمت إعادة تعيين القالب بنجاح.";
	}

	public String error_al_guardar() {
		return "خطأ في الحفظ: ";
	}

	public String error_al_restablecer() {
		return "خطأ في إعادة التعيين: ";
	}

	public String error_al_restablecer_imagen() {
		return "خطأ في إعادة تعيين الصورة: ";
	}

	public String no_se_encontro_imagen_en_recurso() {
		return "لم يتم العثور على الصورة في المورد: ";
	}

	public String imagen_restablecida() {
		return "تمت إعادة تعيين الصورة: ";
	}

	public String editor_html() {
		return "محرر HTML";
	}

	public String vista_previa() {
		return "معاينة";
	}

	public String configuracion_colores_imagenes() {
		return "إعدادات الألوان والصور";
	}

	public String imagenes_con_ruta(String ruta) {
		return "الصور (" + ruta + ")";
	}

	public String enlaces_imagenes_reportes_compartidos() {
		return "روابط الصور (التقارير المشتركة)";
	}

	public String enlaces_imagenes_reporte_compartido() {
		return "روابط الصور (التقرير المشترك)";
	}

	public String url_usada_en_reportes_compartidos() {
		return "عنوان URL المستخدم في التقارير المشتركة";
	}

	public String error_creando_codice_json() {
		return "خطأ في إنشاء codice.json: ";
	}

	public String error_exportando() {
		return "خطأ في التصدير: ";
	}

	public String validacion() {
		return "التحقق من الصحة";
	}

	public String ver_codigo() {
		return "عرض الكود";
	}

	// Arabic (العربية)
	public String importar_instancia() {
		return "استيراد النسخة";
	}

	public String compartir_instancia() {
		return "مشاركة النسخة";
	}

	public String error_al_cargar_mods() {
		return "خطأ في تحميل المودات.";
	}

	public String instalar() {
		return "تثبيت";
	}

	public String mods_instalados() {
		return "المودات المثبتة";
	}

	public String guardar_como_archivo() {
		return "حفظ كملف";
	}

	public String exportando_modpack() {
		return "جاري تصدير حزمة المودات...";
	}

	public String modpack_exportado() {
		return "تم تصدير حزمة المودات:\n";
	}

	public String conectando() {
		return "جاري الاتصال...";
	}

	public String esperando_descarga() {
		return "في انتظار التنزيل...";
	}

	public String finalizado() {
		return "منتهي";
	}

	public String retener_dos_puntos() {
		return "الاحتفاظ بـ:";
	}

	public String descargar_deps() {
		return "تنزيل الاعتماديات";
	}

	public String no_faltan_dependencias() {
		return "لا توجد اعتماديات مفقودة.";
	}

	public String descargar_nbt_para_quests() {
		return "تنزيل NBT للمهام (Quests)";
	}

	public String descargar_nbt() {
		return "تنزيل NBT";
	}

	public String error_cargando_informe() {
		return "خطأ في تحميل التقرير: ";
	}

	@Override
	public String exportar_modpack() {
		return "تصدير حزمة المودات";
	}

	@Override
	public String error_exportando_modpack() {
		return "خطأ في تصدير حزمة المودات:\n";
	}

	@Override
	public String importador_confirmar_descargar_nbt_para_quests() {
		return "سيتم تنزيل اعتماديات NBT اللازمة لدمج المهام (quests).\n\n"
				+ "قد يكون من الضروري إعادة التشغيل afterward لكي تدخل في مسار الكلاس (classpath).";
	}

	@Override
	public String resultado_nulo() {
		return "نتيجة فارغة.";
	}

	@Override
	public String dependencia_nbt_descargada_reiniciar(String nombrePrograma) {
		return "تم تنزيل اعتمادية NBT.\n\n" + "أعد تشغيل " + nombrePrograma
				+ " إذا كان دمج SNBT لا يزال يشير إلى نقص محرك NBT.";
	}

	@Override
	public String no_se_pudo_descargar_dependencia_nbt() {
		return "تعذر تنزيل اعتمادية NBT.";
	}

	// Arabic (العربية)
	@Override
	public String profilerTituloRendimiento() {
		return "أداة تحليل الأداء";
	}

	@Override
	public String profilerEstadoActivo() {
		return "نشط";
	}

	@Override
	public String profilerAyudaMinaly() {
		return "تظهر الطرق الأبطأ في الأعلى. يعرض الشريط الوزن النسبي للوقت المتراكم.";
	}

	@Override
	public String profilerConfigColorPanel() {
		return "لون اللوحة";
	}

	@Override
	public String profilerConfigColorBarra() {
		return "لون الشريط";
	}

	@Override
	public String profilerConfigUsarModeloOriginal() {
		return "استخدام النموذج الأصلي";
	}

	@Override
	public String profilerColumnaClase() {
		return "الفئة";
	}

	@Override
	public String profilerColumnaMetodo() {
		return "الطريقة";
	}

	@Override
	public String profilerColumnaLlamadas() {
		return "الاستدعاءات";
	}

	@Override
	public String profilerColumnaTiempoTotal() {
		return "إجمالي الوقت";
	}

	@Override
	public String profilerEstadoResumen(String estado, int metodos, int top, String totalVisible) {
		return estado + " | طرق: " + metodos + " | أعلى: " + top + " | إجمالي المرئي: " + totalVisible;
	}

	// Arabic (العربية)
	@Override
	public String samplerTituloRendimiento() {
		return "أداة أخذ عينات الأداء";
	}

	@Override
	public String samplerAyudaEineLotta() {
		return "تظهر الطرق ذات أكبر وقت متراكم في الأعلى. يعرض الشريط بصرياً الوزن النسبي.";
	}

	@Override
	public String samplerColumnaMuestras() {
		return "العينات";
	}

	@Override
	public String samplerColumnaPromedio() {
		return "المتوسط";
	}

	@Override
	public String samplerEstadoResumen(String estado, int metodos, int top) {
		return estado + " | طرق: " + metodos + " | أعلى: " + top;
	}

	// Arabic (العربية)
	public String mostrarSelectorAplicacionPrincipal() {
		return "محدد التطبيق في الواجهة الرئيسية";
	}

	public String mostrarBotonCDLauncherPrincipal() {
		return "زر CDLauncher في الواجهة الرئيسية";
	}

	public String mostrarBotonCDModsPrincipal() {
		return "زر CDMods في الواجهة الرئيسية";
	}

	public String mostrarBotonIAPrincipal() {
		return "زر الذكاء الاصطناعي في الواجهة الرئيسية";
	}

	@Override
	public String modsInstalados() {
		return "المودات المثبتة";
	}

	// Arabic (العربية)
	@Override
	public String migradorLegacyBotonSidebar() {
		return "أداة الترحيل";
	}

	@Override
	public String migradorLegacyTitulo() {
		return "أداة ترحيل المحللات القديمة (Legacy)";
	}

	@Override
	public String migradorLegacyDescripcion() {
		return "يساعد هذا المعالج في نقل الإعدادات من محللات الأعطال القديمة والمغلقة المصدر إلى أنظمة حديثة ومفتوحة وقابلة للصيانة. يقلل ترحيل هذه القواعد من الاعتماد على الأدوات المغلقة المصدر، ويسهل التدقيق والتعاون والدعم المجتمعي. الشعارات المعروضة هنا ليست شعارات حقيقية؛ بل هي محاكاة ساخرة وجدناها مضحكة.";
	}

	@Override
	public String migradorLegacyCrashAssistant() {
		return "معالج Crash Assistant";
	}

	@Override
	public String migradorCrashAssistantDescripcion() {
		return "يستورد ملف problematic_mods.json من Crash Assistant ويدمجه مع تنسيق CrashDetector باستخدام معالج.";
	}

	@Override
	public String migradorEjecutar() {
		return "تشغيل المعالج";
	}

	@Override
	public String migradorCompletado() {
		return "اكتمل المعالج.";
	}

	@Override
	public String migradorNadaParaMigrar() {
		return "لم يتم العثور على أي شيء للترحيل.";
	}

	// Arabic (العربية)
	@Override
	public String migradorCAUsarPrimitiva() {
		return "استخدام الواجهة الرئيسية البدائية";
	}

	@Override
	public String migradorCADeshabilitarChecks() {
		return "تعطيل علامات الاختيار";
	}

	@Override
	public String migradorCAAvisoUrlSoporteWysiwyg() {
		return "لم يتم ترحيل رابط الدعم لأنك لا تستخدم الواجهة البدائية. لتغيير عنوان URL للدعم، استخدم محرر WYSIWYG في إعدادات CrashDetector.";
	}

	// Arabic (العربية)
	@Override
	public String migradorCAAvisoNoMigrado() {
		return "تنبيه: بسبب الاختلافات بين أنواع الإعدادات، لا يمكن ترحيل قائمة الرفض للتحقق تلقائياً. من هناك، يمكنك أيضاً تعطيل تحذيرات Intel و Dif في قائمة الـ Mods؛ كما هو الحال في CrashDetector، تُعتبر هذه تحققات عادية. إذا لم تقم بتمكين الوضع البدائي (primitive mode)، سيتعين عليك استخدام محرر HTML المرئي (WYSIWYG) في إعدادات CrashDetector لإدراج الروابط. إذا استخدمت الوضع البدائي، سيتم نسخ رابط المساعدة تلقائياً من Crash Assistant. لتغيير الألوان والإعدادات في واجهة المستخدم الرسومية (GUI)، يجب التوجه إلى إعدادات CrashDetectors، والدخول إلى منطقة CDSkinCape/GUI Editor وتحديد نوع واجهة المستخدم، بالإضافة إلى التنفيذ المحدد لها. يمكن تعديل الصور من الموقع التالي: "
				+ Statics.carpeta.resolve("imagenes").toString()
				+ ". لن يتم ترحيل نصوص JEXL أيضاً. إذا كنت تحتاج فقط إلى إجراء تحليلات أساسية عبر مطابقة السلاسل النصية أو التعبيرات النمطية، يمكنك استخدام وظيفة \"إضافة أسباب\" في إعدادات المؤسسة؛ وإذا كنت تتطلب وظائف أكثر تقدماً، ينبغي عليك إنشاء امتداد بلغة Java: https://github.com/FeatureCreepEAP/crashdetector-tutorial-extention-english";
	}

	// Arabic (العربية)
	@Override
	public String centroSoporteTituloCrash() {
		return "تم إغلاق التطبيق بشكل غير متوقع.";
	}

	@Override
	public String centroSoporteTextoSuperior() {
		return "لا يُنصح باستخدام واجهة المستخدم الرسومية هذه للمستخدمين المتقدمين (DIY)؛ إذا كنت مستخدمًا متقدمًا، يرجى الانتقال إلى ملف -> إعدادات -> إعدادات "
				+ Statics.nombre_cd.obtener()
				+ " وتغيير الواجهة الرئيسية من \"مركز الدعم\" إلى \"أسلوب المشغل\". إذا كنت مؤلف حزمة mods، يمكنك تغيير هذا النص هناك.";
	}

	@Override
	public String centroSoporteTextoBajoTitulo() {
		return "قدم تفاصيل حول ما حدث قبل العطل.";
	}

	@Override
	public String centroSoporteTextoAviso() {
		return "اقرأ النص أعلاه بعناية. لقطة شاشة لهذه النافذة لا تحتوي على معلومات كافية.";
	}

	@Override
	public String centroSoporteArchivosDisponibles() {
		return "ملفات السجل المتاحة";
	}

	@Override
	public String centroSoporteSubirTodoYCopiar() {
		return "رفع الكل ونسخ الرسالة مع الروابط";
	}

	@Override
	public String centroSoportePedirAyuda() {
		return "طلب المساعدة في مركز الدعم";
	}

	@Override
	public String mostrarEnExplorador() {
		return "إظهار في المستكشف";
	}

	@Override
	public String subirYCopiarEnlace() {
		return "رفع ونسخ الرابط";
	}

	@Override
	public String salir() {
		return "خروج";
	}

	@Override
	public String colorTextoAviso() {
		return "لون نص التنبيه";
	}

	@Override
	public String colorBotonPrincipal() {
		return "لون الزر الرئيسي";
	}

	@Override
	public String colorTextoBotonPrincipal() {
		return "لون نص الزر الرئيسي";
	}

	@Override
	public String anchoVentana() {
		return "عرض النافذة";
	}

	@Override
	public String altoVentana() {
		return "ارتفاع النافذة";
	}

	@Override
	public String textoSuperiorPersonalizado() {
		return "نص علوي مخصص";
	}

	@Override
	public String textoAvisoPersonalizado() {
		return "نص تنبيه مخصص";
	}

	@Override
	public String textoBajoTituloPersonalizado() {
		return "نص مخصص أسفل العنوان";
	}

	@Override
	public String urlSoporte() {
		return "رابط الدعم";
	}

	// Arabic (العربية)
	@Override
	public String leyProteccionDatosPersonales() {
		return "قانون حماية البيانات الشخصية";
	}

	@Override
	public String altoFilaLog() {
		return "ارتفاع صف السجل";
	}

	@Override
	public String anchoNombreArchivo() {
		return "عرض اسم الملف";
	}

	@Override
	public String anchoBotonAbrir() {
		return "عرض زر الفتح";
	}

	@Override
	public String anchoBotonExplorador() {
		return "عرض زر الإظهار في المستكشف";
	}

	@Override
	public String anchoBotonSubir() {
		return "عرض زر الرفع";
	}

	@Override
	public String tamanoFuenteBotonPrincipal() {
		return "حجم خط الزر الرئيسي";
	}

	// Arabic (العربية)
	@Override
	public String formatoBloqueLogs() {
		return "تنسيق كتلة السجلات";
	}

	@Override
	public String formatoHeaderMensaje() {
		return "تنسيق رأس الرسالة";
	}

	@Override
	public String formatoEstructuraMensaje() {
		return "تنسيق هيكل الرسالة";
	}

	@Override
	public String formatoLineaLog() {
		return "تنسيق سطر السجل";
	}

	@Override
	public String formatoSeparadorLogs() {
		return "الفاصل بين السجلات";
	}

	@Override
	public String formatoModlistDiff() {
		return "تنسيق فروق قائمة المودات";
	}

	@Override
	public String ocultarTextoAviso() {
		return "إخفاء نص التنبيه";
	}

	@Override
	public String mostrarLogoCuadrado() {
		return "عرض الشعار المربع";
	}

	@Override
	public String rutaLogoCuadrado() {
		return "مسار الشعار المربع";
	}

	@Override
	public String tamanoLogoCuadrado() {
		return "حجم الشعار المربع";
	}

	// Arabic (العربية)
	@Override
	public String migradorCAModoPrincipalAviso() {
		return "اختر كيفية ترحيل الواجهة الرئيسية. \"centro_soporte\" هو الأقرب إلى الواجهة الافتراضية لـ Crash Assistant، لكنه غير مستحسن، خاصة للاعبين الذين يقومون بالتعديل الذاتي (DIY)، لأنه يعاني من كثرة النوافذ المنبثقة وتصميم ضعيف؛ فهو موجود فقط لمساعدة بيئات Crash Assistant القديمة على الترحيل. \"primitiva\" هي واجهة بسيطة جداً تستخدم فقط للمشاركة؛ يُنصح بها فقط لحزم المودات (modpacks) وليس للمستخدمين الذين يعدلون بأنفسهم، وإذا قمت بتعطيل جميع عمليات التحقق غير الضرورية، فهي أيضاً تعاني من كثرة النوافذ المنبثقة. \"original\" يحافظ على واجهتك الرئيسية الحالية وهو عادة الخيار الموصى به لمعظم المستخدمين.";
	}

	@Override
	public String migradorCASitioLoggingAviso() {
		return "اختر ما إذا كنت تريد ترحيل موقع التسجيل (logging) من Crash Assistant أو الاحتفاظ بالموقع الحالي في CrashDetector. يستخدم Crash Assistant غالباً gnomebot.dev، وهو غير مستحسن مقارنة بـ SecureLogger أو PastesDev أو CDPaste. بالنسبة لمعظم المستخدمين، يُنصح بالاحتفاظ بالموقع الحالي.";
	}

	// Arabic (العربية)
	@Override
	public String ideScriptTitulo() {
		return "بيئة تطوير نصوص برمجية (IDE)";
	}

	@Override
	public String ideScriptBotonSidebar() {
		return "النصوص البرمجية";
	}

	@Override
	public String ideScriptProyecto() {
		return "المشروع:";
	}

	@Override
	public String ideScriptNuevo() {
		return "جديد";
	}

	@Override
	public String ideScriptAbrirCarpeta() {
		return "فتح مجلد";
	}

	@Override
	public String ideScriptAbrirArchivo() {
		return "فتح ملف";
	}

	@Override
	public String ideScriptGuardarComo() {
		return "حفظ باسم";
	}

	@Override
	public String ideScriptDescargarDeps() {
		return "تنزيل الاعتماديات";
	}

	@Override
	public String ideScriptCompletar() {
		return "الإكمال التلقائي (IntelliSense)";
	}

	@Override
	public String ideScriptExplorador() {
		return "مستكشف المشروع";
	}

	@Override
	public String ideScriptSinArchivo() {
		return "بدون ملف";
	}

	@Override
	public String ideScriptEstado(String proyecto, String archivo) {
		return proyecto + " | " + archivo;
	}

	@Override
	public String ideScriptProyectoDeshabilitadoAviso() {
		return "هذا النوع من المشاريع موجود بالفعل في الواجهة، لكنه معطل حتى يتم إضافة خادم اللغة أو المحلل الخاص به.";
	}

	@Override
	public String ideScriptDeshabilitadoCorto() {
		return "(معطل)";
	}

	@Override
	public String ideScriptNoFaltanDependencias() {
		return "لا توجد اعتماديات مفقودة.";
	}

	@Override
	public String ideScriptConfirmarDescargaDeps(int cantidad, String lista) {
		return "سيتم تنزيل " + cantidad + " اعتمادية لبيئة تطوير النصوص:\n\n" + lista
				+ "\nقد يكون من الضروري إعادة التشغيل afterward لكي تدخل في مسار الكلاس (classpath).";
	}

	@Override
	public String ideScriptDepsDescargadas(String mensaje) {
		return "نتيجة التنزيل:\n\n" + mensaje + "\n\nأعد تشغيل البرنامج إذا لم تظهر الفئات بعد في مسار الكلاس.";
	}

	@Override
	public String ideScriptErrorAbrirArchivo() {
		return "خطأ في فتح الملف";
	}

	@Override
	public String ideScriptErrorGuardarArchivo() {
		return "خطأ في حفظ الملف";
	}

	@Override
	public String ideScriptColorEditor() {
		return "لون المحرر";
	}

	@Override
	public String ideScriptColorKeyword() {
		return "لون الكلمات الرئيسية";
	}

	@Override
	public String ideScriptColorComentario() {
		return "لون التعليقات";
	}

	@Override
	public String ideScriptColorCadena() {
		return "لون السلاسل النصية";
	}

	@Override
	public String ideScriptProyectoFeatureCreep() {
		return "FeatureCreep Datafied Content (DMR/JSON)";
	}

	@Override
	public String ideScriptProyectoDatapackResourcepack() {
		return "حزم بيانات / حزم موارد Minecraft (JSON)";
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

	// Arabic (العربية)
	public String mcpBotonSidebar() {
		return "MCP";
	}

	public String iaAbrirMcp() {
		return "فتح MCP";
	}

	public String mcpTituloVentana() {
		return "CrashDetector MCP";
	}

	public String mcpTituloPrincipal() {
		return "خادم MCP للذكاء الاصطناعي المحلي";
	}

	public String mcpPuerto() {
		return "منفذ MCP:";
	}

	public String mcpDescargarDependencias() {
		return "تنزيل اعتماديات MCP/CFR";
	}

	public String mcpIniciarServidor() {
		return "بدء خادم MCP";
	}

	public String mcpEstadoDependenciasNoCargadas() {
		return "لم يتم تحميل اعتماديات MCP/CFR. قم بتنزيلها وأعد التشغيل إذا ظل الزر غير نشط.";
	}

	public String mcpEstadoDependenciasCargadas() {
		return "تم اكتشاف اعتماديات MCP/CFR. يمكن بدء خادم MCP.";
	}

	public String mcpDependenciasDescargadasReiniciar() {
		return "تم تنزيل الاعتماديات. إذا لم تظهر محملة بعد، أعد تشغيل CrashDetector.";
	}

	public String mcpErrorDescargandoDependencias(String error) {
		return "تعذر تنزيل اعتماديات MCP/CFR: " + error;
	}

	public String mcpServidorIniciado(int puerto) {
		return "تم بدء خادم MCP على 127.0.0.1:" + puerto + "/mcp";
	}

	public String mcpErrorIniciandoServidor(String error) {
		return "تعذر بدء خادم MCP: " + error;
	}

	public String mcpImagenNoDisponible() {
		return "صورة MCP غير متاحة";
	}

	public String colorAcento() {
		return "لون التمييز";
	}

	public String mcpDescripcionHtml() {
		return "<b>يبدأ هذا اللوحة خادم MCP محلي للمساعدات مثل Claude Desktop، Qwen Desktop Linux، Red Hat command-line-assistant أو Goose.</b>"
				+ "<br><br>"
				+ "أولاً، قم بتنزيل اعتماديات MCP/CFR. ثم أعد التشغيل إذا لم تظهر الفئات في مسار الكلاس (classpath)."
				+ "<br><br>" + "<b>Claude Desktop / Qwen Desktop Linux، مثال:</b>" + "<pre>{\n"
				+ "  \"mcpServers\": {\n" + "    \"crashdetector\": {\n"
				+ "      \"url\": \"http://127.0.0.1:8765/mcp\"\n" + "    }\n" + "  }\n" + "}</pre>"
				+ "<b>Goose / command-line-assistant:</b>" + "<pre>http://127.0.0.1:8765/mcp</pre>"
				+ "حالياً، هذا الخادم MCP أساسي. لاحقاً، يمكن إضافة أدوات حقيقية لقراءة السجلات، استشارة CFR، مراجعة المودات، البحث عن الفئات وشرح الأعطال.";
	}

	// Arabic (العربية)
	@Override
	public String mensajeErrorJvmDllCurseForgeG1(boolean conOverwolf) {
		String textoOverwolf = "";

		if (conOverwolf) {
			textoOverwolf = "<p>يظهر السجل أيضاً مؤشرات على وجود <b>Overwolf</b> أو ملفات DLL ذات صلة، مثل "
					+ "<b>OWClient.dll</b> أو <b>OWUtils.dll</b>. هذا لا يثبت بمفرده أن Overwolf هو السبب، "
					+ "لكنه يشير إلى أن عملية Minecraft كانت تعمل داخل بيئة أكثر تعديلاً "
					+ "من الإطلاق العادي (vanilla).</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم إغلاق Java بسبب فشل أصلي في jvm.dll أثناء عمل جامع القمامة G1 في CurseForge.</b>"
				+ "<p>يحتوي السجل على <b>EXCEPTION_ACCESS_VIOLATION</b> داخل <b>jvm.dll</b>، "
				+ "والخيط النشط هو <b>GCTaskThread</b>. هذا يعني أن Java فشلت بينما كان جامع القمامة "
				+ "<b>G1</b> يعمل.</p>" + "<p>توجد أيضاً مؤشرات على أن اللعبة تم إطلاقها من بيئة تديرها "
				+ "<b>CurseForge</b>، مثل مسارات CurseForge، أو <b>DCFInstanceId</b>، أو علامة launcher الخاصة بـ CurseForge.</p>"
				+ textoOverwolf + "<p>لا يمكن إثبات أن CurseForge أو Overwolf هما السبب الدقيق فقط من خلال السجل. "
				+ "ومع ذلك، يُرى هذا النمط بشكل متكرر في عمليات إطلاق CurseForge وقد يكون مرتبطاً "
				+ "بالجمع بين <b>G1 GC</b>، الذاكرة الأصلية، مكتبات Minecraft، تعريفات الرسومات، "
				+ "المجلدات الأصلية التي تديرها CurseForge، الطبقات العلوية (overlays) أو المكونات الخارجية للـ launcher.</p>"
				+ "<p><b>الحل الشائع:</b></p>" + "<ul>"
				+ "<li>غيّر جامع القمامة بإضافة وسيطة JVM هذه: <b>-XX:+UseShenandoahGC</b></li>"
				+ "<li>في CurseForge، عادةً ما تتم إضافة هذا في وسائط Java الإضافية للملف الشخصي أو للـ launcher.</li>"
				+ "<li>امسح ذاكرة التخزين المؤقت لـ natives/bin في ملف CurseForge الشخصي لإجبار استخراج المكتبات الأصلية مرة أخرى.</li>"
				+ "<li>قم بتحديث Java وتعريفات الرسومات.</li>"
				+ "<li>إذا كنت تستخدم overlays، أو برامج تسجيل، أو مضاد فيروسات عدواني، أو أدوات أخرى تُحقن في الألعاب، جرب إغلاقها مؤقتاً.</li>"
				+ "</ul>" + "<p>برنامج تعليمي موصى به باللغة الإنجليزية لتغيير الوسائط في CurseForge: "
				+ "<a href='https://youtu.be/UKFWBOZxB2o'>https://youtu.be/UKFWBOZxB2o</a></p>"
				+ "<p><b>ملاحظة لمinecraft 1.16.5 أو أقدم:</b> تلك الإصدارات تستخدم عادةً Java 8. "
				+ "إذا كنت تستخدم JDK 8 وتريد استخدام Shenandoah، قد تحتاج إلى استخدام "
				+ "<b>Red Hat Build of OpenJDK 8</b> وتوجيه CurseForge نحو تثبيت Java هذا.</p>"
				+ "<p>دليل Red Hat لتثبيت OpenJDK 8 على Windows: "
				+ "<a href='https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index'>"
				+ "https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index</a></p>";
	}

	@Override
	public String nombreErrorJvmDllCurseForgeG1() {
		return "فشل jvm.dll في CurseForge مع G1 GC";
	}

	@Override
	public String mensajeErrorFatalJVM() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>توقفت آلة جافا الافتراضية بسبب خطأ فادح؛ راجع تقرير التعطل الأصلي.</b>";
	}

	@Override
	public String nombreErrorFatalJVM() {
		return "خطأ فادح في آلة جافا الافتراضية";
	}

	@Override
	public String mensajeErrorJvmDllC2Sodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "تم إغلاق Java بسبب فشل أصلي في jvm.dll أثناء تجميع كود Sodium أو mod مشابه.</b>"
				+ "<p>يحتوي السجل على <b>EXCEPTION_ACCESS_VIOLATION</b> داخل <b>jvm.dll</b>، "
				+ "والخيط النشط هو <b>C2 CompilerThread</b>. هذا يعني أن الفشل حدث داخل "
				+ "مجمع JIT الخاص بـ Java، وليس كاستثناء عادي في Minecraft.</p>"
				+ "<p>في هذه الحالة، تذكر مهمة التجميع كوداً مرتبطاً بـ <b>Sodium</b>، "
				+ "<b>Embeddium</b>، <b>Rubidium</b>، أو فئة مشابهة مثل "
				+ "<b>ClonedChunkSectionCache::acquire</b>.</p>" + "<p><b>الحل الموصى به:</b></p>" + "<ul>"
				+ "<li>قم بتحديث <b>Sodium</b>، <b>Embeddium</b>، <b>Rubidium</b>، <b>Oculus</b>، أو أي mod_rendering ذي صلة.</li>"
				+ "<li>قم بتحديث Java 17. إذا كنت تستخدم بالفعل إصداراً حديثاً، جرب توزيعة أخرى مثل Temurin أو Zulu أو Microsoft OpenJDK.</li>"
				+ "<li>قم بتحديث تعريفات بطاقة الرسومات.</li>"
				+ "<li>جرب مؤقتاً بدون Sodium أو Embeddium أو Rubidium أو Oculus للتأكد من اختفاء الفشل.</li>"
				+ "<li>كاختبار متقدم، استخدم <b>-XX:TieredStopAtLevel=1</b> لتقليل استخدام مجمع C2. "
				+ "قد يقلل هذا من الأداء، لكنه يساعد في تأكيد ما إذا كان الفشل يأتي من مجمع JIT.</li>" + "</ul>"
				+ "<p>هذه المشكلة ليست نفس انهيار mod العادي. وهي أيضاً مختلفة عن الأعطال حيث "
				+ "يظهر <b>GCTaskThread</b> كخيط نشط. هنا يشير النمط أكثر إلى مجمع C2 الخاص بـ Java "
				+ "وهو يجمع كود rendering محسن.</p>";
	}

	@Override
	public String nombreConflictoOverridesOpcionesSodium() {
		return "خيارات الصوديوم المهيمنة على وزارة الدفاع";
	}

	@Override
	public String mensajeConflictoOverridesOpcionesSodium(String opcion, String fuentes) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "Dos o mas mods intentan anular la misma opcion de Sodium y el juego se cerro.</b>" + "<p>El registro contiene <b>java.lang.IllegalArgumentException</b> con <b>Multiple overrides for option</b>. Ocurre cuando dos mods asignan un valor a la misma opcion de configuracion de <b>Sodium</b>.</p>" + "<p>Opcion en conflicto: <b>" + opcion + "</b></p>" + "<p>Mods que la anulan: <b>" + fuentes + "</b></p>" + "<p><b>Solucion recomendada:</b></p><ul>" + "<li>Elimina uno de los mods listados arriba; normalmente basta con dejar solo uno que cambie opciones de Sodium.</li>" + "<li>Revisa los mods de optimizacion, ya que muchos (por ejemplo <b>Chloride</b>, <b>CWB</b>) tocan las mismas opciones.</li>" + "</ul>" + "<p>Esta comprobacion cubre cualquier mod que anule opciones de Sodium.</p>";
	}

	@Override
	public String nombreErrorJvmDllC2Sodium() {
		return "فشل أصلي في Java مع Sodium / Embeddium";
	}

	@Override
	public String mensajeErrorArchivoUsadoPorOtroProceso(String archivo) {
		String textoArchivo = "";

		if (archivo != null && archivo.length() > 0) {
			textoArchivo = "<p><b>ملف محظور:</b> " + archivo + "</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "ملف قيد الاستخدام بواسطة عملية أخرى.</b>"
				+ "<p>يحتوي السجل على خطأ <b>java.nio.file.FileSystemException</b> يشير إلى أن ويندوز لا يمكنه "
				+ "الوصول إلى ملف لأن برنامجاً آخر يستخدمه.</p>" + textoArchivo
				+ "<p>يحدث هذا عادةً عندما يكون ماينكرافت، أو CurseForge، أو محرر نصوص، أو برنامج مكافحة فيروسات، أو ون درايف (OneDrive)، "
				+ "أو برنامج مزامنة، أو حتى نسخة أخرى من اللعبة، قد فتح الملف.</p>" + "<p><b>الحل الموصى به:</b></p>"
				+ "<ul>" + "<li>أغلق ماينكرافت تماماً.</li>" + "<li>أغلق CurseForge وأعد فتحه.</li>"
				+ "<li>تحقق من مدير المهام وأنهِ العمليات المكررة لـ <b>javaw.exe</b>، <b>java.exe</b>، ماينكرافت أو CurseForge.</li>"
				+ "<li>أغلق محررات النصوص التي قد تكون مفتوحة على ملف الإعدادات.</li>"
				+ "<li>إذا كان الملف داخل ون درايف (OneDrive) أو دروبوكس (Dropbox) أو برنامج مشابه، أوقف المزامنة مؤقتاً.</li>"
				+ "<li>إذا استمرت المشكلة، أعد تشغيل الكمبيوتر لتحرير قفل الملف.</li>" + "</ul>"
				+ "<p>بعد تحرير الملف، أعد تشغيل حزمة التعديلات (modpack). إذا كان الملف المحظور هو ملف إعدادات، "
				+ "فقد يساعد أيضاً عمل نسخة احتياطية وإعادة إنشاء ذلك الملف.</p>";
	}

	@Override
	public String nombreErrorArchivoUsadoPorOtroProceso() {
		return "ملف مستخدم بواسطة عملية أخرى";
	}

	@Override
	public String nombreErrorBetterEndPaletaChunkAgua() {
		return "خطأ في لوحة ألوان chunk في BetterEnd";
	}

	@Override
	public String mensajeErrorBetterEndPaletaChunkAgua() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "يظهر BetterEnd في تعطل أثناء عرض الـ chunks.</b>" + "<p>أطلقت اللعبة الخطأ التالي:</p>"
				+ "<code>EntryMissingException: Missing Palette entry</code>"
				+ "<p>يحدث الخطأ أثناء بناء شبكات الـ chunks (meshes) ويتدخل BetterEnd "
				+ "في لون الماء عبر <code>betterend$be_getWaterColor</code>.</p>"
				+ "<p>يشير هذا عادةً إلى مشكلة في BetterEnd، أو BCLib/WorldWeaver، أو توليد العالم، "
				+ "أو تفاعل مع Sodium/عرض السوائل.</p>"
				+ "<p>جرب تحديث BetterEnd وملحقاته، أو الاختبار بدون BetterEnd مؤقتاً، "
				+ "وتحقق مما إذا كان التعطل يحدث فقط بالقرب منChunks أو حيويات (biomes) معينة.</p>";
	}

	@Override
	public String detectarAutomaticamente() {
		return "الكشف التلقائي";
	}

	/*
	 * النصوص الافتراضية للماسح الضوئي السحابي.
	 */

	public String guardAbrirEscanerNube() {
		return "VirusTotal و MetaDefender";
	}

	public String escanerNubeBotonLateral() {
		return "الماسح السحابي";
	}

	public String escanerNubeTitulo() {
		return "ماسح الإضافات باستخدام VirusTotal و MetaDefender";
	}

	public String escanerNubeMensajeRecuerdoParallelArtistProject() {
		return "نفتقدكم كثيراً. إبداعكم، طاقتكم، وكل ما شاركتموه مع المجتمع لا يزال حاضراً في هذا المشروع. تحافظ هذه الأداة بحب على ذكرى Parallel Artist Project.";
	}

	public String escanerNubeAvisoPrivacidad() {
		return "تنبيه: عندما لا يكون هناك تقرير للتجزئة (hash)، سيتم إرسال ملف JAR إلى المزود المحدد. قد تشارك العينات المرفوعة إلى الخدمات العامة مع شركاء الأمن. لا يزيد التوازي من حصة الحساب، وقد تؤدي الخيوط الكثيرة جداً إلى خطأ HTTP 429. لا ترسل إضافات خاصة أو سرية دون مراجعة شروط حسابك.";
	}

	public String escanerNubeClaveVirusTotal() {
		return "مفتاح API لـ VirusTotal:";
	}

	public String escanerNubeClaveMetaDefender() {
		return "مفتاح API لـ MetaDefender:";
	}

	public String escanerNubeNumeroHilos() {
		return "الخيوط المتزامنة:";
	}

	public String escanerNubeGuardarClaves() {
		return "حفظ المفاتيح العامة";
	}

	public String escanerNubeEscanearVirusTotal() {
		return "فحص باستخدام VirusTotal";
	}

	public String escanerNubeEscanearMetaDefender() {
		return "فحص باستخدام MetaDefender";
	}

	public String escanerNubeEscanearAmbos() {
		return "فحص باستخدام كليهما";
	}

	public String escanerNubeCancelar() {
		return "إلغاء";
	}

	public String escanerNubeSeccionClaves() {
		return "مفاتيح API والتشغيل";
	}

	public String escanerNubeSeccionResultados() {
		return "نتائج التحليل";
	}

	public String escanerNubeClavesGuardadas() {
		return "تم حفظ مفاتيح API العامة بنجاح.";
	}

	public String escanerNubeConfirmarSubidaTitulo() {
		return "تأكيد التحليل عن بُعد";
	}

	public String escanerNubeConfirmarSubidaMensaje() {
		return "سيتم أولاً الاستعلام عن تجزئة SHA-256. ستُرفع الملفات التي لا تحتوي على تقرير إلى المزود المحدد. هل ترغب في المتابعة؟";
	}

	public String escanerNubeFaltaClaveVirusTotal() {
		return "مفتاح API لـ VirusTotal مفقود.";
	}

	public String escanerNubeFaltaClaveMetaDefender() {
		return "مفتاح API لـ MetaDefender مفقود.";
	}

	public String escanerNubeSinArchivosJar() {
		return "لم يتم العثور على ملفات JAR قابلة للقراءة في مجلدات الإضافات المُعدة.";
	}

	public String escanerNubeArchivoNoLegible() {
		return "الملف غير موجود أو لا يمكن قراءته.";
	}

	public String escanerNubeImagenNoDisponible() {
		return "صورة Parallel Artist Project غير متاحة";
	}

	public String escanerNubeEstadoListo() {
		return "جاهز";
	}

	public String escanerNubeEstadoEscaneando(int completados, int total) {
		return "جاري التحليل: " + completados + " من " + total;
	}

	public String escanerNubeEstadoCompletado(int completados) {
		return "اكتمل التحليل. المهام المكتملة: " + completados;
	}

	public String escanerNubeEstadoCancelado() {
		return "تم إلغاء التحليل";
	}

	public String escanerNubeProveedorVirusTotal() {
		return "VirusTotal";
	}

	public String escanerNubeProveedorMetaDefender() {
		return "MetaDefender";
	}

	public String escanerNubeProveedorDesconocido() {
		return "مزود غير معروف";
	}

	public String escanerNubeResultadoSinDetecciones() {
		return "لا توجد اكتشافات";
	}

	public String escanerNubeResultadoMalicioso() {
		return "خبيث";
	}

	public String escanerNubeResultadoSospechoso() {
		return "مشبوه";
	}

	public String escanerNubeResultadoFallido() {
		return "فشل";
	}

	public String escanerNubeResultadoDesconocido() {
		return "غير معروف";
	}

	public String escanerNubeDetalleInformeExistente() {
		return "تم الحصول على النتيجة عبر استعلام التجزئة؛ لم تتم إعادة رفع الملف.";
	}

	public String escanerNubeDetalleArchivoSubido() {
		return "لم يكن للتجزئة تقرير، وتم رفع الملف للتحليل.";
	}

	public String escanerNubeDetalleSinEstadisticas() {
		return "أنهى المزود الطلب، لكنه لم يُرجع إحصائيات قابلة للاستخدام.";
	}

	public String escanerNubeErrorClaveRechazada(String proveedor) {
		return proveedor + " رفض مفتاح API أو أن الحساب ليس لديه إذن لهذه العملية.";
	}

	public String escanerNubeErrorLimite(String proveedor) {
		return proveedor + " رفض الطلب بسبب الوصول إلى الحد الأقصى أو التحكم في وتيرة الحساب.";
	}

	public String escanerNubeErrorHttp(String proveedor, int codigo, String detalle) {
		String sufijo = detalle == null || detalle.trim().isEmpty() ? "" : " التفاصيل: " + detalle;
		return proveedor + " أعاد رمز HTTP " + codigo + "." + sufijo;
	}

	public String escanerNubeErrorRespuestaJson(String proveedor) {
		return proveedor + " أعاد استجابة JSON غير صالحة.";
	}

	public String escanerNubeErrorTiempoEspera(String proveedor) {
		return "انتهت مهلة انتظار تحليل " + proveedor + ".";
	}

	public String escanerNubeErrorIdAnalisis() {
		return "لم يُرجع المزود معرفاً للتحليل.";
	}

	public String escanerNubeErrorUrlSubidaVirusTotal() {
		return "لم يُرجع VirusTotal عنوان URL لرفع الملف الكبير.";
	}

	public String escanerNubeErrorUrlSubidaNoSegura() {
		return "أعاد المزود عنوان URL للرفع لا يستخدم HTTPS.";
	}

	public String escanerNubeErrorDesconocido() {
		return "حدث خطأ غير معروف أثناء التحليل.";
	}

	public String escanerNubeColProveedor() {
		return "المزود";
	}

	public String escanerNubeColArchivo() {
		return "الملف";
	}

	public String escanerNubeColEstado() {
		return "الحالة";
	}

	public String escanerNubeColDetecciones() {
		return "الاكتشافات";
	}

	public String escanerNubeColMotores() {
		return "المحركات";
	}

	public String escanerNubeColSha256() {
		return "SHA-256";
	}

	public String escanerNubeColDetalle() {
		return "التفاصيل";
	}

	public String escanerNubeColorFondo() {
		return "الماسح السحابي: لون الخلفية";
	}

	public String escanerNubeColorPanel() {
		return "الماسح السحابي: لون اللوحة";
	}

	public String escanerNubeColorPanelClaro() {
		return "الماسح السحابي: لون اللوحة الفاتحة";
	}

	public String escanerNubeColorTexto() {
		return "الماسح السحابي: لون النص";
	}

	public String escanerNubeColorTextoSecundario() {
		return "الماسح السحابي: لون النص الثانوي";
	}

	public String escanerNubeColorCampo() {
		return "الماسح السحابي: لون الحقل";
	}

	public String escanerNubeColorCampoTexto() {
		return "الماسح السحابي: لون نص الحقل";
	}

	public String escanerNubeColorVirusTotal() {
		return "الماسح السحابي: لون تمييز VirusTotal";
	}

	public String escanerNubeColorMetaDefender() {
		return "الماسح السحابي: لون تمييز MetaDefender";
	}

	public String escanerNubeColorAmbos() {
		return "الماسح السحابي: اللون المميز المشترك";
	}

	public String escanerNubeColorAdvertencia() {
		return "الماسح السحابي: لون التحذير";
	}

	public String escanerNubeColorTabla() {
		return "الماسح السحابي: لون الجدول";
	}

	public String escanerNubeColorTablaTexto() {
		return "الماسح السحابي: لون نص الجدول";
	}

	public String escanerNubeColorSeleccion() {
		return "الماسح السحابي: لون التحديد";
	}

	public String escanerNubeColorSeleccionTexto() {
		return "الماسح السحابي: لون النص المحدد";
	}

	public String escanerNubeColorBorde() {
		return "الماسح السحابي: لون الحدود";
	}

	@Override
	public String controlJVMDisponible() {
		return "قناة التشخيص المحلية لـ JVM متاحة.";
	}

	@Override
	public String controlJVMGcAceptado() {
		return "تلقت JVM طلب جمع القمامة. System.gc() هو طلب بأفضل جهد، وقد تقرر JVM مقدار العمل الذي يجب القيام به.";
	}

	@Override
	public String controlJVMHeapDumpCreado(String ruta) {
		return "تم إنشاء تفريغ الكومة (Heap Dump) في:\n" + ruta;
	}

	@Override
	public String controlJVMCrashAceptado() {
		return "قبلت JVM طلب التعطل التشخيصي. ستغلق العملية وسيحاول HotSpot إنشاء ملف hs_err_pid.";
	}

	@Override
	public String controlJVMNoDisponible() {
		return "لم يتم الاتصال بقناة التشخيص المحلية لـ JVM المراقبة. هذه الوظيفة متاحة فقط عند تحميل CrashDetector داخل عملية اللعبة.";
	}

	@Override
	public String controlJVMNoAutorizado() {
		return "رفضت JVM طلب التشخيص لأن الرمز المحلي غير صالح.";
	}

	@Override
	public String controlJVMError(String detalle) {
		return detalle == null || detalle.trim().isEmpty() ? "فشلت عملية تشخيص JVM."
				: "فشلت عملية تشخيص JVM:\n" + detalle;
	}

	@Override
	public String consolaCrearHsErr() {
		return "إحداث تعطل وإنشاء hs_err";
	}

	@Override
	public String consolaEjecutarGc() {
		return "طلب جمع القمامة";
	}

	@Override
	public String consolaHeapDump() {
		return "تفريغ الكومة";
	}

	@Override
	public String consolaBajar() {
		return "الانتقال إلى نهاية وحدة التحكم";
	}

	@Override
	public String consolaCompartirLogs() {
		return "مشاركة السجلات";
	}

	@Override
	public String consolaDetenerProceso() {
		return "إيقاف العملية";
	}

	@Override
	public String consolaAdvertenciaCrashHsErr() {
		return "ستتسبب هذه العملية عمداً في حدوث خطأ أصلي قاتل في JVM اللعبة. ستنتهي العملية فوراً وستفقد أي تقدم غير محفوظ. سيحاول HotSpot كتابة ملف hs_err_pid في دليل العمل أو المجلد المؤقت. هل تريد المتابعة؟";
	}

	@Override
	public String consolaGenerarHeapDump() {
		return "إنشاء تفريغ للكومة";
	}

	@Override
	public String consolaAbrirVisorHeapDump() {
		return "فتح عارض تفريغ الكومة";
	}

	@Override
	public String consolaHeapDumpAccion() {
		return "يمكنك إنشاء تفريغ لكومة JVM المراقبة أو فتح العارض لاستيراد واحد موجود.";
	}

	@Override
	public String consolaAdvertenciaHeapDump() {
		return "يمكن أن يكون تفريغ الكومة كبيراً جداً وقد يوقف اللعبة أثناء الكتابة. قد يحتوي أيضاً على معلومات حساسة موجودة في الذاكرة، بما في ذلك أسماء المستخدمين والمسارات والرسائل والعناوين والمفاتيح وكلمات المرور أو رموز الوصول. احفظ وشارك الملف بحذر.";
	}

	@Override
	public String consolaHeapDumpSoloVivos() {
		return "تضمين الكائنات الحية والقابلة للوصول فقط";
	}

	@Override
	public String consolaGuardarHeapDump() {
		return "حفظ تفريغ الكومة";
	}

	@Override
	public String consolaHeapDumpSobrescribir(String ruta) {
		return "الملف موجود بالفعل ولا يمكن لـ HotSpot كتابته فوقه:\n" + ruta
				+ "\n\nهل تريد حذفه قبل إنشاء تفريغ الكومة الجديد؟";
	}

	@Override
	public String consolaHeapDumpAbrirDespues() {
		return "اكتمل تفريغ الكومة. هل تريد فتحه الآن في العارض؟";
	}

	@Override
	public String consolaDiagnosticoJVM() {
		return "تشخيص JVM";
	}

	@Override
	public String heapVisorTitulo() {
		return "عارض تفريغ الكومة";
	}

	@Override
	public String heapVisorDescripcion() {
		return "استورد ملف HPROF لعرض الفئات والحزم والإضافات التي تستهلك أكبر قدر من الذاكرة السطحية المقدرة. لا يحسب التحليل السريع الحجم المحتفظ به أو شجرة المسيطر، لكنه يسمح بتحديد المستهلكين الكبار دون تحميل كل كائن من التفريغ في الذاكرة.";
	}

	@Override
	public String heapVisorAyudaArbol() {
		return "sortيب التبويب الخاص بالفئات الأنواع حسب الذاكرة السطحية المقدرة. يتيح تبويب الإضافات والحزم توسيع عدة مستويات: JAR أو مكتبة، حزمة وفئة. ترتبط الفئات بملفات JAR في آخر مجلد للإضافات عند تفعيل خيار التعريف.";
	}

	@Override
	public String heapVisorSeleccionarArchivo() {
		return "تحديد تفريغ كومة HPROF";
	}

	@Override
	public String heapVisorAnalisisEnCurso() {
		return "يوجد بالفعل تحليل لتفريغ الكومة قيد التنفيذ.";
	}

	@Override
	public String heapVisorArchivoNoValido() {
		return "الملف المحدد غير موجود أو لا يمكن قراءته.";
	}

	@Override
	public String heapVisorAnalizando(String archivo) {
		return "جاري تحليل " + archivo + "...";
	}

	@Override
	public String heapVisorProgreso(int porcentaje, String detalle) {
		return "جاري تحليل تفريغ الكومة: " + porcentaje + "% — " + detalle;
	}

	@Override
	public String heapVisorListo(String memoria, long objetos) {
		return "جاهز: " + memoria + " سطحية مقدرة في " + objetos + " كائن أو مصفوفة.";
	}

	@Override
	public String heapVisorCancelado() {
		return "تم إلغاء التحليل.";
	}

	@Override
	public String heapVisorError() {
		return "فشل تحليل تفريغ الكومة.";
	}

	@Override
	public String heapVisorErrorDetalle(String detalle) {
		return "لم يتمكن من تحليل تفريغ الكومة:\n" + detalle;
	}

	@Override
	public String heapVisorRaiz() {
		return "الكومة";
	}

	@Override
	public String heapVisorSinMod() {
		return "لم يتم تحديد إضافة";
	}

	@Override
	public String heapVisorImportar() {
		return "استيراد HPROF";
	}

	@Override
	public String heapVisorCancelar() {
		return "إلغاء التحليل";
	}

	@Override
	public String heapVisorExpandir() {
		return "توسيع حتى 4 مستويات";
	}

	@Override
	public String heapVisorContraer() {
		return "طي الكل";
	}

	@Override
	public String heapVisorIdentificarMods() {
		return "ربط الفئات بملفات JAR للإضافات";
	}

	@Override
	public String heapVisorPestanaClases() {
		return "الفئات";
	}

	@Override
	public String heapVisorPestanaMods() {
		return "الإضافات والحزم";
	}

	@Override
	public String heapVisorColClase() {
		return "الفئة";
	}

	@Override
	public String heapVisorColMod() {
		return "الإضافة أو المكتبة";
	}

	@Override
	public String heapVisorColInstancias() {
		return "النسخ";
	}

	@Override
	public String heapVisorColMemoria() {
		return "البايتات المقدرة";
	}

	@Override
	public String heapVisorColPorcentaje() {
		return "النسبة المئوية";
	}

	@Override
	public String heapVisorDetalleNodo(long instancias, String memoria) {
		return instancias + " نسخ — " + memoria;
	}

	@Override
	public String heapVisorImagenAlternativa() {
		return "اختيار إيران";
	}

	@Override
	public String heapVisorColorTextoClaro() {
		return "نص فاتح لعارض الكومة";
	}

	@Override
	public String heapVisorColorVerde() {
		return "أخضر عارض الكومة";
	}

	@Override
	public String heapVisorColorRojo() {
		return "أحمر عارض الكومة";
	}

	@Override
	public String heapVisorColorTabla() {
		return "خلفية جدول عارض الكومة";
	}

	@Override
	public String heapVisorColorSeleccion() {
		return "تحديد عارض الكومة";
	}

	@Override
	public String heapVisorColorBorde() {
		return "حدود عارض الكومة";
	}

	@Override
	public String heapVisorGrupoMinecraft() {
		return "ماينكرافت";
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
		return "المصفوفات";
	}

	@Override
	public String heapVisorClaseDesconocida() {
		return "فئة غير معروفة";
	}

	@Override
	public String heapVisorClaseId(String idHexadecimal) {
		return "فئة 0x" + idHexadecimal;
	}

	@Override
	public String heapVisorTipoPrimitivoDesconocido() {
		return "نوع بدائي غير معروف";
	}

	@Override
	public String consolaCancelar() {
		return "إلغاء";
	}

	@Override
	public String bittorrentActualizar() {
		return "تحديث";
	}

	@Override
	public String bittorrentArchivoCompartirDebeSerZip() {
		return "يدعم BitTorrent فقط ملف ZIP الذي تم تصديره بواسطة وظيفة مشاركة المثيل.";
	}

	@Override
	public String bittorrentArchivoCompartirNoValido() {
		return "الملف الذي تمت محاولة مشاركته غير موجود أو لا يمكن قراءته.";
	}

	@Override
	public String bittorrentArchivoTorrent() {
		return "ملف .torrent";
	}

	@Override
	public String bittorrentArchivoTorrentSalida() {
		return "حفظ .torrent باسم";
	}

	@Override
	public String bittorrentColDescargado() {
		return "تم التنزيل";
	}

	@Override
	public String bittorrentColEstado() {
		return "الحالة";
	}

	@Override
	public String bittorrentColNombre() {
		return "الاسم";
	}

	@Override
	public String bittorrentColPares() {
		return "الأقران";
	}

	@Override
	public String bittorrentColProgreso() {
		return "التقدم";
	}

	@Override
	public String bittorrentColSubido() {
		return "تم الرفع";
	}

	@Override
	public String bittorrentColTipo() {
		return "النوع";
	}

	@Override
	public String bittorrentColorAcento() {
		return "لون تمييز عميل BitTorrent";
	}

	@Override
	public String bittorrentColorAcentoSecundario() {
		return "لون التمييز الثانوي لعميل BitTorrent";
	}

	@Override
	public String bittorrentColorBorde() {
		return "حدود عميل BitTorrent";
	}

	@Override
	public String bittorrentColorFondo() {
		return "خلفية عميل BitTorrent";
	}

	@Override
	public String bittorrentColorPanel() {
		return "لوحة عميل BitTorrent";
	}

	@Override
	public String bittorrentColorPanelClaro() {
		return "لوحة فاتحة لعميل BitTorrent";
	}

	@Override
	public String bittorrentColorSeleccion() {
		return "تحديد عميل BitTorrent";
	}

	@Override
	public String bittorrentColorTexto() {
		return "نص فاتح لعميل BitTorrent";
	}

	@Override
	public String bittorrentColorTextoOscuro() {
		return "نص داكن لعميل BitTorrent";
	}

	@Override
	public String bittorrentComentarioTorrent() {
		return "ملف مشترك لأغراض التشخيص والدعم الفني عبر CrashDetector.";
	}

	@Override
	public String bittorrentConfiguracionGuardada() {
		return "تم حفظ إعدادات BitTorrent. سيتم تطبيق تغييرات المنفذ و DHT و PEX والاكتشاف المحلي على جلسة عمل جديدة بعد إعادة تشغيل التطبيق.";
	}

	@Override
	public String bittorrentConfirmarPrivacidad() {
		return "أفهم تحذير الخصوصية وأوافق على هذه النقلية من نظير إلى نظير.";
	}

	@Override
	public String bittorrentCopiarMagnet() {
		return "نسخ الرابط المغناطيسي";
	}

	@Override
	public String bittorrentCrearCompartir() {
		return "إنشاء .torrent والبدء في المشاركة";
	}

	@Override
	public String bittorrentDebeAceptarPrivacidad() {
		return "يجب عليك قراءة وقبول تحذير الخصوصية قبل بدء نقل BitTorrent.";
	}

	@Override
	public String bittorrentDestino() {
		return "مجلد التنزيل";
	}

	@Override
	public String bittorrentDestinoNoValido() {
		return "حدد مجلد تنزيل صالح وقابل للكتابة.";
	}

	@Override
	public String bittorrentDetenerSeleccionada() {
		return "إيقاف النقل المحدد";
	}

	@Override
	public String bittorrentElegirDestino() {
		return "تحديد مجلد التنزيل";
	}

	@Override
	public String bittorrentElegirOrigen() {
		return "تحديد ملف أو مجلد للمشاركة";
	}

	@Override
	public String bittorrentElegirTorrent() {
		return "تحديد ملف .torrent";
	}

	@Override
	public String bittorrentErrorCrearComparticion() {
		return "تعذر إنشاء أو بدء مشاركة BitTorrent.";
	}

	@Override
	public String bittorrentErrorDetalle(String detalle) {
		return "تعذر إكمال عملية BitTorrent:\n" + detalle;
	}

	@Override
	public String bittorrentEstadoCompartiendo() {
		return "جاري المشاركة";
	}

	@Override
	public String bittorrentEstadoDescargando() {
		return "جاري التنزيل";
	}

	@Override
	public String bittorrentEstadoDetenido() {
		return "متوقف";
	}

	@Override
	public String bittorrentEstadoError() {
		return "خطأ";
	}

	@Override
	public String bittorrentEstadoIniciando() {
		return "جاري البدء";
	}

	@Override
	public String bittorrentEtiquetaTipo() {
		return "BitTorrent";
	}

	@Override
	public String bittorrentExaminar() {
		return "تصفح...";
	}

	@Override
	public String bittorrentFaltaTorrentOMagnet() {
		return "الصق رابطاً مغناطيسياً أو حدد ملف .torrent.";
	}

	@Override
	public String bittorrentGuardarConfiguracion() {
		return "حفظ المتعقبين والخيارات";
	}

	@Override
	public String bittorrentGuardarTorrent() {
		return "حفظ ملف .torrent";
	}

	@Override
	public String bittorrentHilosHash() {
		return "خيوط التحقق";
	}

	@Override
	public String bittorrentImagenAlternativa() {
		return "Holostars English";
	}

	@Override
	public String bittorrentIniciarDescarga() {
		return "بدء التنزيل";
	}

	@Override
	public String bittorrentMagnet() {
		return "الرابط المغناطيسي";
	}

	@Override
	public String bittorrentMagnetCopiado() {
		return "تم نسخ الرابط المغناطيسي إلى الحافظة.";
	}

	@Override
	public String bittorrentMagnetNoValido() {
		return "الرابط المغناطيسي غير صالح أو لا يحتوي على info-hash لـ BitTorrent.";
	}

	@Override
	public String bittorrentOrigen() {
		return "ملف أو مجلد المصدر";
	}

	@Override
	public String bittorrentOrigenNoValido() {
		return "حدد ملفاً أو مجلد مصدراً صالحاً.";
	}

	@Override
	public String bittorrentOrigenVacio() {
		return "الملف أو المجلد المحدد لا يحتوي على بيانات للمشاركة.";
	}

	@Override
	public String bittorrentPestanaAbrir() {
		return "فتح .torrent أو رابط مغناطيسي";
	}

	@Override
	public String bittorrentPestanaConfiguracion() {
		return "الخصوصية والمتعقبون";
	}

	@Override
	public String bittorrentPestanaCrear() {
		return "إنشاء ومشاركة";
	}

	@Override
	public String bittorrentPestanaTransferencias() {
		return "عمليات النقل";
	}

	@Override
	public String bittorrentPrivacidadAdvertencia() {
		return "تحذير الخصوصية: BitTorrent هي شبكة نظير إلى نظير وليست رفعاً خاصاً من طرف إلى طرف. عنوان IP العام الخاص بك مرئي للمتتبعين المكونين وللأقران المشاركين في النقل. أسماء الملفات والمجلدات والأحجام وهيكل .torrent قد تكون مرئية لأي شخص يتلقى ملف .torrent أو الرابط المغناطيسي. هذا الإصدار بدون تبعيات يستخدم فقط المتتبعين الذين تقوم بتكوينها؛ لا يقوم بتشغيل DHT أو PEX أو الاكتشاف المحلي. راجع المحتوى قبل المشاركة واحذف رموز الوصول وكلمات المرور وملفات تعريف الارتباط والمفاتيح والجلسات والبيانات الشخصية والسجلات الحساسة. شارك الرابط المغناطيسي أو .torrent فقط مع الدعم المصرح به واحتفظ بالتطبيق مفتوحاً طالما أنك الباذر الوحيد.";
	}

	@Override
	public String bittorrentPrivacidadTitulo() {
		return "خصوصية BitTorrent";
	}

	@Override
	public String bittorrentPuerto() {
		return "منفذ BitTorrent";
	}

	@Override
	public String bittorrentSeguirCompartiendo() {
		return "استمر في المشاركة بعد اكتمال التنزيل";
	}

	@Override
	public String bittorrentSobrescribirTorrent(String ruta) {
		return "ملف .torrent موجود بالفعل:\n" + ruta + "\n\nهل تريد استبداله؟";
	}

	@Override
	public String bittorrentTipoDescarga() {
		return "تنزيل";
	}

	@Override
	public String bittorrentTipoSemilla() {
		return "بذر";
	}

	@Override
	public String bittorrentTitulo() {
		return "عميل BitTorrent — Holostars EN";
	}

	@Override
	public String bittorrentTorrentCreado(String ruta) {
		return "تم إنشاء ملف .torrent وبدأ البذر:\n" + ruta
				+ "\n\nاحتفظ بـ CrashDetector مفتوحاً حتى ينتهي الدعم من التنزيل.";
	}

	@Override
	public String bittorrentTorrentNoValido() {
		return "ملف .torrent لا يحتوي على bencode صالح.";
	}

	@Override
	public String bittorrentTorrentSinInfo() {
		return "ملف .torrent لا يحتوي على قاموس info المطلوب.";
	}

	@Override
	public String bittorrentTrackerNoValido(String tracker) {
		return "متعقب غير صالح: " + tracker + "\nتقبل فقط عناوين URL من نوع http أو https أو udp.";
	}

	@Override
	public String bittorrentTrackers() {
		return "المتعقبون، واحد في كل سطر";
	}

	@Override
	public String bittorrentTrackersConfig() {
		return "متعقبو BitTorrent المخصصون";
	}

	@Override
	public String bittorrentTransferenciaIniciada() {
		return "تم بدء نقل BitTorrent.";
	}

	@Override
	public String bittorrentUsarDht() {
		return "استخدام DHT وأجهزة التوجيه العامة للعثور على الأقران";
	}

	@Override
	public String bittorrentUsarLsd() {
		return "استخدام اكتشاف الأقران المحلي في شبكة LAN";
	}

	@Override
	public String bittorrentUsarPex() {
		return "السماح بتبادل الأقران بين العملاء";
	}

	@Override
	public String bittorrentSinTrackersNiDht() {
		return "قم بتكوين متتبع HTTP أو HTTPS أو UDP واحد على الأقل قبل إنشاء أو فتح مشاركة BitTorrent تعتمد على الرابط المغناطيسي.";
	}

	@Override
	public String bittorrentNombreTorrentPorDefecto() {
		return "torrent";
	}

	@Override
	public String bittorrentNombreArchivoPorDefecto() {
		return "ملف";
	}

	@Override
	public String gitAvanzadoTipo() {
		return "عميل Git متقدم";
	}

	@Override
	public String jgitAbrirClienteAvanzado() {
		return "فتح عميل Git المتقدم";
	}

	@Override
	public String gitAvanzadoTitulo() {
		return "عميل Git المتقدم — Wendy Mizumi: Lost Media";
	}

	@Override
	public String gitAvanzadoSerieLostMedia() {
		return "Wendy Mizumi — Lost Media / أرشيف المستودع الحالي";
	}

	@Override
	public String gitAvanzadoRepositorio() {
		return "المستودع";
	}

	@Override
	public String gitAvanzadoRama() {
		return "الفرع";
	}

	@Override
	public String gitAvanzadoActualizar() {
		return "تحديث";
	}

	@Override
	public String gitAvanzadoFetch() {
		return "جلب";
	}

	@Override
	public String gitAvanzadoPull() {
		return "سحب";
	}

	@Override
	public String gitAvanzadoPush() {
		return "دفع";
	}

	@Override
	public String gitAvanzadoNuevaRama() {
		return "فرع جديد";
	}

	@Override
	public String gitAvanzadoHistorial() {
		return "سجل الالتزامات";
	}

	@Override
	public String gitAvanzadoNoPreparados() {
		return "تغييرات غير مُرحّلة";
	}

	@Override
	public String gitAvanzadoPreparados() {
		return "تغييرات مُرحّلة";
	}

	@Override
	public String gitAvanzadoPrepararSeleccion() {
		return "ترحيل المحدد";
	}

	@Override
	public String gitAvanzadoPrepararTodo() {
		return "ترحيل الكل";
	}

	@Override
	public String gitAvanzadoQuitarSeleccion() {
		return "إلغاء ترحيل المحدد";
	}

	@Override
	public String gitAvanzadoQuitarTodo() {
		return "إلغاء ترحيل الكل";
	}

	@Override
	public String gitAvanzadoVerDiff() {
		return "عرض الفروق";
	}

	@Override
	public String gitAvanzadoVerBlame() {
		return "عرض Blame";
	}

	@Override
	public String gitAvanzadoMensajeCommit() {
		return "رسالة الالتزام";
	}

	@Override
	public String gitAvanzadoCommit() {
		return "إنشاء التزام";
	}

	@Override
	public String gitAvanzadoDiff() {
		return "الفروق";
	}

	@Override
	public String gitAvanzadoBlame() {
		return "Blame";
	}

	@Override
	public String gitAvanzadoActividad() {
		return "النشاط";
	}

	@Override
	public String gitAvanzadoActualizando() {
		return "جارٍ تحديث المستودع الحالي...";
	}

	@Override
	public String gitAvanzadoJGitNoDisponible() {
		return "JGit غير متاح. ثبّت الاعتماديات من واجهة Git العادية ثم أعد تشغيل التطبيق.";
	}

	@Override
	public String gitAvanzadoRepositorioRequerido() {
		return "لا يمكن فتح العميل المتقدم إلا بعد إنشاء مستودع النسخة الحالية من واجهة Git العادية.";
	}

	@Override
	public String gitAvanzadoEstadoResumen(int noPreparados, int preparados, int commits) {
		return "غير مُرحّل: " + noPreparados + " | مُرحّل: " + preparados + " | الالتزامات المعروضة: " + commits;
	}

	@Override
	public String gitAvanzadoMensajeRequerido() {
		return "اكتب رسالة للالتزام.";
	}

	@Override
	public String gitAvanzadoNombreNuevaRama() {
		return "اسم الفرع الجديد:";
	}

	@Override
	public String gitAvanzadoConfirmarCambioRama(String rama) {
		return "هل تريد التبديل إلى الفرع «" + rama + "»؟ يجب أن تكون التغييرات المحلية متوافقة مع تبديل الفرع.";
	}

	@Override
	public String gitAvanzadoErrorOperacion() {
		return "تعذر إكمال عملية Git. راجع علامة تبويب النشاط وسجل CrashDetector.";
	}

	@Override
	public String gitAvanzadoOperacionCompletada() {
		return "اكتملت العملية.";
	}

	@Override
	public String gitAvanzadoOperacionFallida() {
		return "فشلت العملية.";
	}

	@Override
	public String gitAvanzadoActividadActualizado() {
		return "تم تحديث الحالة والسجل.";
	}

	@Override
	public String gitAvanzadoActividadFetch() {
		return "جارٍ جلب مراجع المستودع البعيد...";
	}

	@Override
	public String gitAvanzadoActividadPull() {
		return "جارٍ تنزيل التغييرات ودمجها...";
	}

	@Override
	public String gitAvanzadoActividadPush() {
		return "جارٍ دفع الالتزامات إلى المستودع البعيد...";
	}

	@Override
	public String gitAvanzadoActividadPreparar() {
		return "جارٍ ترحيل الملفات المحددة...";
	}

	@Override
	public String gitAvanzadoActividadPrepararTodo() {
		return "جارٍ ترحيل جميع التغييرات...";
	}

	@Override
	public String gitAvanzadoActividadQuitarPreparacion() {
		return "جارٍ إلغاء ترحيل الملفات المحددة...";
	}

	@Override
	public String gitAvanzadoActividadQuitarTodo() {
		return "جارٍ إفراغ منطقة الترحيل...";
	}

	@Override
	public String gitAvanzadoActividadCommit() {
		return "جارٍ إنشاء الالتزام...";
	}

	@Override
	public String gitAvanzadoActividadCrearRama(String rama) {
		return "جارٍ إنشاء الفرع «" + rama + "» والتبديل إليه...";
	}

	@Override
	public String gitAvanzadoActividadCambiarRama(String rama) {
		return "جارٍ التبديل إلى الفرع «" + rama + "»...";
	}

	@Override
	public String gitAvanzadoColEstado() {
		return "الحالة";
	}

	@Override
	public String gitAvanzadoColRuta() {
		return "المسار";
	}

	@Override
	public String gitAvanzadoColHash() {
		return "التجزئة";
	}

	@Override
	public String gitAvanzadoColFecha() {
		return "التاريخ";
	}

	@Override
	public String gitAvanzadoColAutor() {
		return "المؤلف";
	}

	@Override
	public String gitAvanzadoColMensaje() {
		return "الرسالة";
	}

	@Override
	public String gitAvanzadoEstadoAgregado() {
		return "مضاف";
	}

	@Override
	public String gitAvanzadoEstadoModificado() {
		return "معدّل";
	}

	@Override
	public String gitAvanzadoEstadoEliminado() {
		return "محذوف";
	}

	@Override
	public String gitAvanzadoEstadoNoRastreado() {
		return "غير متعقّب";
	}

	@Override
	public String gitAvanzadoEstadoConflicto() {
		return "تعارض";
	}

	@Override
	public String gitAvanzadoEstadoRenombrado() {
		return "أعيدت تسميته";
	}

	@Override
	public String gitAvanzadoWendyImagenAlternativa() {
		return "Wendy Mizumi — Lost Media";
	}

	@Override
	public String gitAvanzadoColorFondo() {
		return "Git المتقدم — خلفية Lost Media";
	}

	@Override
	public String gitAvanzadoColorPanel() {
		return "Git المتقدم — اللوحة";
	}

	@Override
	public String gitAvanzadoColorPanelSecundario() {
		return "Git المتقدم — اللوحة الثانوية";
	}

	@Override
	public String gitAvanzadoColorTexto() {
		return "Git المتقدم — النص";
	}

	@Override
	public String gitAvanzadoColorTextoSuave() {
		return "Git المتقدم — النص الخافت";
	}

	@Override
	public String gitAvanzadoColorAzul() {
		return "Git المتقدم — أزرق الأرشيف";
	}

	@Override
	public String gitAvanzadoColorRosa() {
		return "Git المتقدم — وردي الشريط";
	}

	@Override
	public String gitAvanzadoColorBorde() {
		return "Git المتقدم — الحدود";
	}

	@Override
	public String gitAvanzadoColorTabla() {
		return "Git المتقدم — الجدول";
	}

	@Override
	public String gitAvanzadoColorSeleccion() {
		return "Git المتقدم — التحديد";
	}

	@Override
	public String gitAvanzadoColorDiff() {
		return "Git المتقدم — خلفية الفروق";
	}

	@Override
	public String gitAvanzadoColorBoton() {
		return "Git المتقدم — الزر";
	}

	@Override
	public String transferidorClasesTitulo() {
		return "ناقل الفئات — Eon of Stars";
	}

	@Override
	public String transferidorClasesDescripcion() {
		return "اكتب اسم فئة محمّلة في العملية المراقبة باستخدام النقاط أو الشرطات المائلة. سيطلب CrashDetector بايتاتها الحالية من JVM، وسيستخدمها الباحث قبل بايتات ملف JAR. تبقى هذه النسخ في الذاكرة فقط وتُحذف تلقائيًا عند تغيّر العملية.";
	}

	@Override
	public String transferidorClasesNombreClase() {
		return "اسم الفئة";
	}

	@Override
	public String transferidorClasesTransferir() {
		return "نقل الفئة";
	}

	@Override
	public String transferidorClasesLimpiar() {
		return "مسح الفئات المنقولة";
	}

	@Override
	public String transferidorClasesSolicitando(String nombreClase) {
		return "جارٍ طلب " + nombreClase + " من JVM المراقبة...";
	}

	@Override
	public String transferidorClasesExito(String nombreClase, int bytes) {
		return "تم نقل الفئة: " + nombreClase + " ‏(" + bytes + " بايت).";
	}

	@Override
	public String transferidorClasesError(String detalle) {
		return "تعذر نقل الفئة: " + detalle;
	}

	@Override
	public String consolaAbrirTransferidorClases() {
		return "فتح ناقل الفئات";
	}

	@Override
	public String generadorParchesTitulo() {
		return "مولّد الرقع — JKT48V";
	}

	@Override
	public String generadorParchesBotonSidebar() {
		return "مولّد الرقع";
	}

	@Override
	public String generadorParchesDescripcion() {
		return "ينشئ مشروع Java لامتداد CrashDetector، ويتيح للذكاء الاصطناعي تعديل الرقعة عبر MCP، ثم يترجم ملف JAR باستخدام classpath الحالي.";
	}

	@Override
	public String generadorParchesDirectorio() {
		return "مجلد المشروع";
	}

	@Override
	public String generadorParchesNombre() {
		return "اسم المشروع";
	}

	@Override
	public String generadorParchesPaquete() {
		return "الحزمة الأساسية";
	}

	@Override
	public String generadorParchesClaseObjetivo() {
		return "الفئة المستهدفة";
	}

	@Override
	public String generadorParchesJdk() {
		return "مسار JDK";
	}

	@Override
	public String generadorParchesSeleccionar() {
		return "اختيار…";
	}

	@Override
	public String generadorParchesDescargarRedHat() {
		return "تنزيل Red Hat JDK";
	}

	@Override
	public String generadorParchesDescargarTribble() {
		return "تنزيل Tribble/Tribblix JDK";
	}

	@Override
	public String generadorParchesCrear() {
		return "إنشاء المشروع";
	}

	@Override
	public String generadorParchesCompilar() {
		return "ترجمة JAR";
	}

	@Override
	public String generadorParchesAbrirCarpeta() {
		return "فتح المجلد";
	}

	@Override
	public String generadorParchesListo() {
		return "جاهز.";
	}

	@Override
	public String generadorParchesCreando() {
		return "جارٍ إنشاء المشروع…";
	}

	@Override
	public String generadorParchesCompilando() {
		return "جارٍ ترجمة المشروع…";
	}

	@Override
	public String generadorParchesCreado(String ruta) {
		return "تم إنشاء المشروع في: " + ruta;
	}

	@Override
	public String generadorParchesCompilado(String ruta) {
		return "تم إنشاء JAR في: " + ruta;
	}

	@Override
	public String generadorParchesError(String detalle) {
		return "خطأ: " + detalle;
	}

	@Override
	public String generadorParchesJdkInvalido() {
		return "المسار المحدد لا يحتوي على JDK صالح يتضمن javac.";
	}

	@Override
	public String generadorParchesMcpInstruccion() {
		return "بعد إنشاء المشروع، انتقل إلى AI > MCP وشغّل خادم MCP ليتمكن الذكاء الاصطناعي من قراءة الرقعة وتعديلها وترجمتها.";
	}

	@Override
	public String generadorParchesSeleccionarDirectorioTitulo() {
		return "اختيار مجلد المشروع";
	}

	@Override
	public String generadorParchesSeleccionarJdkTitulo() {
		return "اختيار JDK";
	}

	@Override
	public String generadorParchesProyectoExiste() {
		return "المجلد مشروع رقعة بالفعل. هل تريد تحديث ملفات القالب؟";
	}

	@Override
	public String generadorParchesDescargaAbierta() {
		return "تم فتح صفحة تنزيل JDK.";
	}

	/* ======================== قارئ البريد الإلكتروني ======================== */

	@Override
	public String lectorCorreoTipo() {
		return "قارئ البريد";
	}

	@Override
	public String correoTitulo() {
		return "قارئ بريد Netscape";
	}

	@Override
	public String correoAgregarCuenta() {
		return "إضافة حساب";
	}

	@Override
	public String correoEditarCuenta() {
		return "تعديل الحساب";
	}

	@Override
	public String correoEliminarCuenta() {
		return "حذف الحساب";
	}

	@Override
	public String correoActualizar() {
		return "تحديث";
	}

	@Override
	public String correoActualizarTodas() {
		return "تحديث الكل";
	}

	@Override
	public String correoCerrar() {
		return "إغلاق وقفل";
	}

	@Override
	public String correoDescargarDependencias() {
		return "تنزيل تبعيات البريد";
	}

	@Override
	public String correoEstadoDependenciasCargadas(String diagnostico) {
		return "تم اكتشاف تبعيات البريد [" + diagnostico + "]";
	}

	@Override
	public String correoEstadoDependenciasNoCargadas(String diagnostico) {
		return "لم يتم تحميل تبعيات البريد [" + diagnostico
				+ "]. قم بتنزيلها وأعد تشغيل CrashDetector إذا استمرت في عدم الظهور.";
	}

	@Override
	public String correoDependenciasDescargadasReiniciar() {
		return "تم تنزيل تبعيات البريد. إذا لم تظهر محملة بعد، فأعد تشغيل CrashDetector.";
	}

	@Override
	public String correoErrorDescargandoDependencias(String error) {
		return "لا يمكن تنزيل تبعيات البريد: " + error;
	}

	@Override
	public String correoBuscar() {
		return "بحث:";
	}

	@Override
	public String correoBuscarAyuda() {
		return "يبحث في المرسل والمستلمين والموضوع والمحتوى المحلي المشفر.";
	}

	@Override
	public String correoCuentas() {
		return "الحسابات";
	}

	@Override
	public String correoCuentaServidor(String usuario, String servidor) {
		return usuario + " @ " + servidor;
	}

	@Override
	public String correoMensajes() {
		return "الرسائل";
	}

	@Override
	public String correoContenido() {
		return "محتوى النص";
	}

	@Override
	public String correoCitas() {
		return "قانون زاوينسكي";
	}

	@Override
	public String correoDe() {
		return "من:";
	}

	@Override
	public String correoPara() {
		return "إلى:";
	}

	@Override
	public String correoAsunto() {
		return "الموضوع:";
	}

	@Override
	public String correoFecha() {
		return "التاريخ:";
	}

	@Override
	public String correoColumnaEstado() {
		return "الحالة";
	}

	@Override
	public String correoColumnaDe() {
		return "من";
	}

	@Override
	public String correoColumnaAsunto() {
		return "الموضوع";
	}

	@Override
	public String correoColumnaFecha() {
		return "التاريخ";
	}

	@Override
	public String correoLeido() {
		return "مقروء";
	}

	@Override
	public String correoNoLeido() {
		return "جديد";
	}

	@Override
	public String correoSeleccioneMensaje() {
		return "حدد رسالة لقراءتها.";
	}

	@Override
	public String correoEstadoListo() {
		return "الخزنة مفتوحة. جاهز.";
	}

	@Override
	public String correoSinCuentas() {
		return "لا توجد حسابات مكونة.";
	}

	@Override
	public String correoConectando(String cuenta) {
		return "الاتصال الآمن بـ " + cuenta + "…";
	}

	@Override
	public String correoMensajesActualizados(int cantidad) {
		return "اكتمل التحديث: تمت قراءة " + cantidad + " رسائل من الخادم.";
	}

	@Override
	public String correoCuentaGuardada() {
		return "تم حفظ الحساب وذاكرة التخزين المؤقت في الخزنة المشفرة.";
	}

	@Override
	public String correoAdvertenciaPrivacidad() {
		return "تحذير الخصوصية والأمان: قد يحتوي البريد على بيانات شخصية، أسرار، روابط ضارة ومحتوى تتبع. لا يقوم هذا القارئ بتحميل HTML عن بُعد ويقوم بتشفير ذاكرة التخزين المؤقت وبيانات الاعتماد، لكن الرسائل وكلمات المرور موجودة مفككة التشفير في الذاكرة بينما تكون الخزنة مفتوحة. استخدم كلمة مرور فريدة للخزنة، وعندما يسمح المزود، استخدم كلمة مرور التطبيق بدلاً من كلمة المرور الرئيسية. هذا التنفيذ الأولي لا ينفذ تدفق OAuth التفاعلي. النسخ الاحتياطية، أو التبديل، أو تفريغ الذاكرة، أو الجهاز المخترق قد لا يزال يعرض البيانات.";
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
		return "كلمة مرور الخزنة:";
	}

	@Override
	public String correoConfirmarClave() {
		return "تأكيد كلمة المرور:";
	}

	@Override
	public String correoCrearBovedaTitulo() {
		return "إنشاء خزنة بريد مشفرة";
	}

	@Override
	public String correoDesbloquearBovedaTitulo() {
		return "فتح خزنة البريد";
	}

	@Override
	public String correoClaveCorta() {
		return "يجب أن تتكون كلمة مرور الخزنة من 12 حرفاً على الأقل.";
	}

	@Override
	public String correoClavesNoCoinciden() {
		return "كلمات مرور الخزنة غير متطابقة.";
	}

	@Override
	public String correoClaveBovedaIncorrecta() {
		return "كلمة مرور الخزنة غير صحيحة أو تم تعديل الملف.";
	}

	@Override
	public String correoNombreCuenta() {
		return "اسم الحساب:";
	}

	@Override
	public String correoServidorImap() {
		return "خادم IMAP:";
	}

	@Override
	public String correoPuerto() {
		return "منفذ IMAPS:";
	}

	@Override
	public String correoUsuario() {
		return "المستخدم أو العنوان:";
	}

	@Override
	public String correoSecreto() {
		return "كلمة مرور التطبيق:";
	}

	@Override
	public String correoSecretoAyuda() {
		return "في حساب موجود، اترك هذا الحقل فارغاً للحفاظ على السر المشفر الحالي.";
	}

	@Override
	public String correoCarpeta() {
		return "مجلد IMAP:";
	}

	@Override
	public String correoCarpetaPredeterminada() {
		return "INBOX";
	}

	@Override
	public String correoCuentaInvalida() {
		return "الحساب غير صالح. أكمل الاسم، الخادم، المنفذ، المستخدم، السر والمجلد.";
	}

	@Override
	public String correoPuertoInvalido() {
		return "يجب أن يكون منفذ IMAPS رقماً بين 1 و 65535.";
	}

	@Override
	public String correoConfirmarEliminar(String cuenta) {
		return "هل تريد حذف الحساب \"" + cuenta + "\" وجميع رسائله المحلية المشفرة؟";
	}

	@Override
	public String correoErrorTitulo() {
		return "خطأ في قارئ البريد";
	}

	@Override
	public String correoErrorConexion() {
		return "لا يمكن قراءة البريد عبر IMAPS. تحقق من الخادم، المنفذ، المستخدم، كلمة مرور التطبيق وصلاحيات IMAP.";
	}

	@Override
	public String correoErrorBoveda() {
		return "لا يمكن فتح أو حفظ خزنة البريد المشفرة.";
	}

	@Override
	public String correoColorFondo() {
		return "البريد: لون الخلفية";
	}

	@Override
	public String correoColorTexto() {
		return "البريد: لون النص";
	}

	@Override
	public String correoColorCabecera() {
		return "البريد: لون الرأس";
	}

	@Override
	public String correoColorTextoCabecera() {
		return "البريد: نص الرأس";
	}

	@Override
	public String correoColorBarra() {
		return "البريد: لون الشريط";
	}

	@Override
	public String correoColorBoton() {
		return "البريد: لون الزر";
	}

	@Override
	public String correoColorCaja() {
		return "البريد: لون الصناديق";
	}

	@Override
	public String correoColorSeleccion() {
		return "البريد: لون التحديد";
	}

	@Override
	public String correoColorTextoSeleccion() {
		return "البريد: النص المحدد";
	}

	@Override
	public String correoColorAviso() {
		return "البريد: خلفية التنبيه";
	}

	@Override
	public String correoColorTextoAviso() {
		return "البريد: نص التنبيه";
	}

	@Override
	public String correoColorBordeClaro() {
		return "البريد: حدود فاتحة";
	}

	@Override
	public String correoColorBordeOscuro() {
		return "البريد: حدود داكنة";
	}

	@Override
	public String correoColorCitas() {
		return "البريد: خلفية الاقتباسات";
	}

	// MÉTODOS AGREGADOS POR patch_idiomas_seguridad_cpu.py
	// Todas las cadenas visibles se resuelven mediante TraduccionesSeguridadCPU.

	@Override
	public String nombreVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("ar", "check_meltdown");
	}

	@Override
	public String nombreVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("ar", "check_spectre");
	}

	@Override
	public String desactivarVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("ar", "disable_meltdown");
	}

	@Override
	public String desactivarVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("ar", "disable_spectre");
	}

	@Override
	public String abrirDocumentacionOficialSeguridadCPU() {
		return TraduccionesSeguridadCPU.texto("ar", "open_docs");
	}

	@Override
	public String errorComprobacionSeguridadCPU(String verificacion, String detalle) {
		return TraduccionesSeguridadCPU.texto("ar", "check_error", verificacion, detalle);
	}

	@Override
	public String nombreVulnerabilidadMeltdown() {
		return "الانهيار (CVE -2017-5754)";
	}

	@Override
	public String nombreVulnerabilidadSpectre() {
		return "سبيكتر V1/V2 (CVE -2017-5753، CVE -2017-5715)";
	}

	@Override
	public String tituloProteccionProcesador(String vulnerabilidad) {
		return TraduccionesSeguridadCPU.texto("ar", "title_protection", vulnerabilidad);
	}

	@Override
	public String etiquetaSeguridadCpuCPU() {
		return TraduccionesSeguridadCPU.texto("ar", "label_cpu");
	}

	@Override
	public String etiquetaSeguridadCpuFabricante() {
		return TraduccionesSeguridadCPU.texto("ar", "label_vendor");
	}

	@Override
	public String etiquetaSeguridadCpuArquitectura() {
		return TraduccionesSeguridadCPU.texto("ar", "label_arch");
	}

	@Override
	public String etiquetaSeguridadCpuSistemaOperativo() {
		return TraduccionesSeguridadCPU.texto("ar", "label_os");
	}

	@Override
	public String etiquetaSeguridadCpuAfectado() {
		return TraduccionesSeguridadCPU.texto("ar", "label_affected");
	}

	@Override
	public String etiquetaSeguridadCpuEstadoGeneral() {
		return TraduccionesSeguridadCPU.texto("ar", "label_overall");
	}

	@Override
	public String etiquetaSeguridadCpuMitigacionSO() {
		return TraduccionesSeguridadCPU.texto("ar", "label_os_mitigation");
	}

	@Override
	public String etiquetaSeguridadCpuMicrocodigoFirmware() {
		return TraduccionesSeguridadCPU.texto("ar", "label_microcode");
	}

	@Override
	public String etiquetaSeguridadCpuRevisionDetectada() {
		return TraduccionesSeguridadCPU.texto("ar", "label_revision");
	}

	@Override
	public String etiquetaSeguridadCpuNota() {
		return TraduccionesSeguridadCPU.texto("ar", "label_note");
	}

	@Override
	public String etiquetaSeguridadCpuEvidencia() {
		return TraduccionesSeguridadCPU.texto("ar", "label_evidence");
	}

	@Override
	public String etiquetaSeguridadCpuAccionRecomendada() {
		return TraduccionesSeguridadCPU.texto("ar", "label_action");
	}

	@Override
	public String estadoAfectacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoAfectacion("ar", estado);
	}

	@Override
	public String estadoMitigacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoMitigacion("ar", estado);
	}

	@Override
	public String estadoComponenteSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoComponente("ar", estado);
	}

	@Override
	public String notaSeguridadCpuRegistroRemoto() {
		return TraduccionesSeguridadCPU.texto("ar", "remote_note");
	}

	@Override
	public String mensajeSeguridadCPU(String clave, String... argumentos) {
		return TraduccionesSeguridadCPU.mensaje("ar", clave, argumentos);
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
		return "<p><b>تم اكتشاف Windows 10 الإصدار 1903 مع التحديث KB4515384 ومن دون التصحيح المعروف. قد يتسبب KB4515384 في أن يكون صوت بعض الألعاب أخفض أو مختلفًا أو أن تختفي بعض القنوات الصوتية. صححت Microsoft هذه المشكلة في KB4517211. ثبّت تحديثًا تراكميًا أحدث لنظام Windows قبل تغيير التعديلات أو برامج تشغيل الصوت.</b></p>";
	}

	// IDIOMA_GUI_SIEMPRE_ENCIMA_INICIO
	@Override
	public String guiPrincipalSiempreEncima() {
		return "إبقاء النافذة الرئيسية دائمًا في المقدمة";
	}
	// IDIOMA_GUI_SIEMPRE_ENCIMA_FIN

	// CD_BINARY_SEARCH_TRANSLATIONS

	@Override
	public String busquedaBinariaModsBotonLateral() {
		return "البحث الثنائي عن المود";
	}

	@Override
	public String busquedaBinariaModsTitulo() {
		return "البحث الثنائي عن المودات — Anya Nyabyss";
	}

	@Override
	public String busquedaBinariaModsDescripcion() {
		return "يعطّل مؤقتًا نحو نصف المودات، ويعيد تشغيل اللعبة بواسطة CDLauncher، ثم يضيّق قائمة المودات المشتبه بها وفق نتيجة كل اختبار.";
	}

	@Override
	public String busquedaBinariaModsAdvertenciaVariosMods() {
		return "مهم: يفترض هذا البحث أن مودًا واحدًا يسبب المشكلة. لا تكون النتيجة موثوقة إذا سببت مودات متعددة المشكلة كلٌ على حدة، أو إذا كان العطل ناتجًا عن تفاعل عدة مودات.";
	}

	@Override
	public String busquedaBinariaModsProteccionDependencias() {
		return "حماية الاعتماديات: عند تعطيل اعتمادية تُعطّل المودات التي تعتمد عليها أيضًا. لن يفقد أي مود متروك مفعّلًا اعتمادية تم اكتشافها.";
	}

	@Override
	public String busquedaBinariaModsIniciar() {
		return "بدء البحث";
	}

	@Override
	public String busquedaBinariaModsProblemaPersiste() {
		return "المشكلة ما زالت موجودة";
	}

	@Override
	public String busquedaBinariaModsProblemaDesaparecio() {
		return "اختفت المشكلة";
	}

	@Override
	public String busquedaBinariaModsRestaurar() {
		return "استعادة جميع المودات";
	}

	@Override
	public String busquedaBinariaModsCandidatos() {
		return "المودات المرشحة";
	}

	@Override
	public String busquedaBinariaModsDesactivados() {
		return "المودات المعطلة في هذا الاختبار";
	}

	@Override
	public String busquedaBinariaModsHistorial() {
		return "سجل الاختبارات";
	}

	@Override
	public String busquedaBinariaModsEstado(String clave, int ronda, int candidatos, int desactivados, String detalle) {
		if (clave == null)
			return detalle == null ? "" : detalle;
		switch (clave) {
		case "sin_sesion":
			return "لا يوجد بحث نشط.";
		case "recuperacion":
			return "توجد جلسة منقطعة. استعد المودات قبل المتابعة.";
		case "escaneando":
			return "جارٍ تحليل المودات والاعتماديات…";
		case "juego_activo":
			return "هناك لعبة معاد تشغيلها تعمل بالفعل.";
		case "restaurando":
			return "جارٍ استعادة المودات…";
		case "preparando":
			return "جارٍ إعداد الجولة " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "lanzando":
			return "جارٍ إعادة تشغيل اللعبة للجولة " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "juego":
			return "اللعبة تعمل للجولة " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "esperando":
			return "انتهت اللعبة. حدد هل استمرت المشكلة أم اختفت.";
		case "ronda_persiste":
			return "نتيجة الجولة: المشكلة مستمرة.";
		case "ronda_desaparece":
			return "نتيجة الجولة: المشكلة اختفت.";
		case "restaurado":
			return "تمت استعادة جميع المودات.";
		case "sin_mods":
			return "يلزم وجود مودين نشطين على الأقل.";
		case "sin_division":
			return "لا يمكن تقسيم المجموعة المتبقية دون كسر الاعتماديات المكتشفة.";
		case "inconsistente":
			return "النتائج غير متسقة. غالبًا ما يعني ذلك وجود أسباب متعددة أو تفاعل بين المودات.";
		default:
			return detalle == null ? "" : detalle;
		}
	}

	@Override
	public String busquedaBinariaModsConfirmacion() {
		return "ستعيد الأداة تسمية ملفات المودات مؤقتًا وتعيد تشغيل اللعبة، وستنشئ بيان استعادة. هل تريد المتابعة؟";
	}

	@Override
	public String busquedaBinariaModsResultadoUnico(String mod) {
		return "تم عزل المود المشتبه به: " + mod;
	}

	@Override
	public String busquedaBinariaModsResultadoGrupo(String mods) {
		return "تعذر فصل مجموعة الاعتماديات هذه: " + mods;
	}

	@Override
	public String busquedaBinariaModsError(String detalle) {
		return "خطأ في البحث الثنائي: " + detalle;
	}

	@Override
	public String busquedaBinariaModsColor(String clave) {
		if (clave == null)
			return "";
		switch (clave) {
		case "fondo":
			return "لون الخلفية";
		case "panel":
			return "لون اللوحات";
		case "texto":
			return "لون النص";
		case "acento":
			return "لون التمييز";
		case "advertencia":
			return "لون التحذير";
		case "exito":
			return "لون النجاح";
		case "borde":
			return "لون الحدود";
		case "seleccion":
			return "لون التحديد";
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
		return "تساعد هذه الواجهة في العثور على التعديلات التي يُرجح أنها خاصة بالعميل لإزالتها من حزمة الخادم.";
	}

	@Override
	public String universalatorAdvertenciaSoloCliente() {
		return "الفحص إرشادي. راجع النتائج قبل إزالة أي تعديل.";
	}

	@Override
	public String universalatorMetodoUniversalator() {
		return "استخدام Universalator للعثور على تعديلات العميل المراد إزالتها";
	}

	@Override
	public String universalatorMetodoMetadatosLocales() {
		return "فحص البيانات الوصفية المحلية لملفات التعديل";
	}

	@Override
	public String universalatorMetodoMetadatosRemotos() {
		return "فحص بيانات ملفات Modrinth وCurseForge";
	}

	@Override
	public String universalatorNoImplementado() {
		return "غير مطبق بعد";
	}

	@Override
	public String universalatorMetodosTitulo() {
		return "طرق البحث";
	}

	@Override
	public String universalatorEscanear() {
		return "فحص تعديلات العميل";
	}

	@Override
	public String universalatorActualizar() {
		return "تحديث العرض";
	}

	@Override
	public String universalatorEstadoListo() {
		return "جاهز.";
	}

	@Override
	public String universalatorEstadoEscaneando() {
		return "جارٍ فحص التعديلات... يرجى الانتظار.";
	}

	@Override
	public String universalatorResultadoTitulo() {
		return "تعديلات عميل محتملة";
	}

	@Override
	public String universalatorReporteTitulo() {
		return "التقرير";
	}

	@Override
	public String universalatorSinResultados() {
		return "لم يتم العثور على تعديلات تبدو خاصة بالعميل فقط.";
	}

	@Override
	public String universalatorBotonElegirEliminar() {
		return "اختيار تعديلات لإزالتها...";
	}

	@Override
	public String universalatorDialogoElegirMods() {
		return "اختيار التعديلات المراد إزالتها";
	}

	@Override
	public String universalatorConfirmarEliminar() {
		return "اختر التعديلات التي تريد إزالتها من حزمة الخادم. ستُنقل إلى مجلد نسخ احتياطي بدل حذفها بصمت.";
	}

	@Override
	public String universalatorEliminadosExito() {
		return "تم نقل التعديلات إلى مجلد النسخ الاحتياطي";
	}

	@Override
	public String universalatorNadaSeleccionado() {
		return "لم يتم اختيار أي تعديل.";
	}

	@Override
	public String universalatorErrorEscaneo() {
		return "حدث خطأ أثناء فحص التعديلات.";
	}

	@Override
	public String universalatorErrorEliminar() {
		return "حدث خطأ أثناء إزالة التعديلات المحددة.";
	}

	@Override
	public String universalatorConfianza() {
		return "الثقة";
	}

	@Override
	public String universalatorRazones() {
		return "الأسباب";
	}

	@Override
	public String universalatorRazonEntornoCliente() {
		return "تعلن البيانات الوصفية عن بيئة عميل";
	}

	@Override
	public String universalatorRazonMetadatosCliente() {
		return "تشير البيانات الوصفية إلى استخدام خاص بالعميل";
	}

	@Override
	public String universalatorRazonHeuristicaNombre() {
		return "يتطابق الاسم مع مؤشرات تعديلات العميل";
	}

	@Override
	public String universalatorColor(String clave) {
		if ("fondo".equalsIgnoreCase(clave)) {
			return "لون الخلفية";
		}
		if ("panel".equalsIgnoreCase(clave)) {
			return "لون اللوحة";
		}
		if ("texto".equalsIgnoreCase(clave)) {
			return "لون النص";
		}
		if ("acento".equalsIgnoreCase(clave)) {
			return "لون التمييز";
		}
		if ("borde".equalsIgnoreCase(clave)) {
			return "لون الحدود";
		}
		if ("advertencia".equalsIgnoreCase(clave)) {
			return "لون التحذير";
		}
		if ("exito".equalsIgnoreCase(clave)) {
			return "لون النجاح";
		}
		if ("seleccion".equalsIgnoreCase(clave)) {
			return "لون التحديد";
		}
		return "لون";
	}

	@Override
	public String mensajeWatchdogCierreClientePostMain() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "استغرق Minecraft وقتاً طويلاً جداً للإغلاق.</b>" + "<p>أنشأت اللعبة:</p>"
				+ "<code>java.lang.Error: Watchdog (Client shutdown from post-main)</code>"
				+ "<p>يظهر هذا التقرير عندما تظل عملية Minecraft نشطة لمدة " + "15 ثانية تقريباً بعد بدء الإغلاق.</p>"
				+ "<p><b>هذا عادة لا يمثل مشكلة خطيرة بحد ذاته.</b> "
				+ "قد يعني أن إضافة أو خيطاً أو مهمة تنظيف استغرقت وقتاً طويلاً " + "للانتهاء أثناء الإغلاق.</p>"
				+ "<p>قد يكون أيضاً تقريراً ثانوياً تم إنشاؤه بينما كانت اللعبة " + "تغلق بالفعل بعد عطل آخر.</p>"
				+ "<p><b>ماذا تفعل:</b></p>" + "<ul>"
				+ "<li>إذا أغلقت اللعبة بشكل صحيح وحدث ذلك مرة واحدة فقط، يمكنك تجاهله.</li>"
				+ "<li>إذا تكرر حدوثه، راجع الأخطاء السابقة في " + "<code>latest.log</code>.</li>"
				+ "<li>ابحث عن الإضافات التي تبقي المهام أو الاتصالات أو العمليات نشطة أثناء الإغلاق.</li>"
				+ "<li>لا تفترض أن الخيط الأخير المعروض في التفريغ هو بالضرورة المسؤول.</li>" + "</ul>";
	}

	@Override
	public String nombreWatchdogCierreClientePostMain() {
		return "إغلاق بطيء للعميل (Watchdog post-main)";
	}

	@Override
	public String errorAccessTransformersTomlInvalido(String nombreJar) {
		return "خطأ حرج في المود <b>" + nombreJar
				+ "</b>. رفض Forge قسم <b>accessTransformers</b> في بيانات المود لأنه مُعرّف كقائمة متعددة الكائنات بينما كان يتوقع جدولاً واحداً.";
	}

	@Override
	public String nombre_de_error_access_transformers_toml_invalido() {
		return "بنية accessTransformers غير صالحة في mods.toml";
	}

	@Override
	public String paso1_access_transformers_toml_invalido(String nombreJar) {
		return "المود المسبب للمشكلة هو <b>" + nombreJar + "</b>.";
	}

	@Override
	public String paso2_access_transformers_toml_invalido(String nombreJar) {
		return "إذا كنت لاعباً فقط، حدّث أو أعد تثبيت <b>" + nombreJar
				+ "</b> أو استخدم إصداراً من المود مخصصاً تماماً لإصدار Minecraft وForge لديك.";
	}

	@Override
	public String paso3_access_transformers_toml_invalido() {
		return "إذا كنت مطور المود، افتح <b>META-INF/mods.toml</b> وراجع <b>accessTransformers</b>. يشير الخطأ إلى استخدام <b>[[accessTransformers]]</b> بينما يتوقع إصدار Forge هذا <b>[accessTransformers]</b>؛ احذف زوجاً واحداً من الأقواس المربعة كما توضح رسالة الاستثناء.";
	}

	@Override
	public String opcionInforme() {
		return "Informe";
	}

	@Override
	public String descripcionInforme() {
		return "الصق هنا رابط URL أو HTML لتقرير Crash Assistant أو CrashDetector. سيبحث CrashDetector داخل التقرير عن روابط السجلات المدعومة ويستوردها تلقائياً.";
	}

	@Override
	public String neoforgeWaifuTitulo() {
		return "NeoForge Waifu";
	}

	@Override
	public String neoforgeWaifuDescripcion() {
		return "استعلم عن فهرس NeoForge Waifu عبر GraphQL. تغطي الاستعلامات الجاهزة العمليات الرئيسية في المخطط، ويتيح المحرر المتقدم تنفيذ أي استعلام GraphQL صالح.";
	}

	@Override
	public String neoforgeWaifuSinMascota() {
		return "للأسف، لا توجد حتى الآن تميمة waifu خاصة بـ NeoForge Waifu.";
	}

	@Override
	public String neoforgeWaifuTipoConsulta() {
		return "نوع الاستعلام";
	}

	@Override
	public String neoforgeWaifuNombreOperacion() {
		return "اسم العملية";
	}

	@Override
	public String neoforgeWaifuVariablesJson() {
		return "متغيرات JSON";
	}

	@Override
	public String neoforgeWaifuConsultaGraphql() {
		return "استعلام GraphQL";
	}

	@Override
	public String neoforgeWaifuEjecutar() {
		return "تنفيذ الاستعلام";
	}

	@Override
	public String neoforgeWaifuMostrarEditorAvanzado() {
		return "إظهار محرر GraphQL المتقدم";
	}

	@Override
	public String neoforgeWaifuVersionSinActualizaciones() {
		return "لم يعد هذا الإصدار يتلقى تحديثات";
	}

	@Override
	public String neoforgeWaifuTodasLasVersiones() {
		return "جميع الإصدارات";
	}

	@Override
	public String neoforgeWaifuElegirVersion() {
		return "اختر إصدارًا ومحمّلًا";
	}

	@Override
	public String neoforgeWaifuTiempoAgotado() {
		return "لم يتمكن WAIFU من إكمال الاستعلام في الوقت المحدد. جرّب استخدام عوامل تصفية أكثر تحديدًا.";
	}

	@Override
	public String neoforgeWaifuLimiteDeSolicitudes() {
		return "تسمح خدمة NeoForge WAIFU بطلب واحد في الدقيقة (HTTP 429). انتظر دقيقة واحدة على الأقل قبل إعادة المحاولة.";
	}

	@Override
	public String neoforgeWaifuSoloLectura() {
		return "يسمح NeoForge Waifu في CrashDetector باستعلامات GraphQL للقراءة فقط.";
	}

	@Override
	public String mensajeErrorRenderSystemHiloIncorrectoSodium() {
		return "<b style='color:#Config.obtenerInstancia().obtenerColorError()'>فشل Sodium بسبب خطأ في الخيط في نظام عرض Minecraft.</b><p>يحتوي السجل على الخطأ:</p><code>java.lang.IllegalStateException: Rendersystem called from wrong thread</code><p>يحدث هذا عندما يحاول Sodium الوصول إلى نظام العرض من الخيط الخاطئ. شائع على SPARC/Solaris مع llvmpipe.</p>";
	}

	@Override
	public String nombreErrorRenderSystemHiloIncorrectoSodium() {
		return "خطأ في الخيط مع Sodium";
	}

	@Override
	public String mensajeConflictoIncompatibilidadBigWaterSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>واجهة عرض BigWater غير متوافقة مع واجهة Sodium المثبتة.</b>"
				+ "<p>يُظهر التتبع أن redirect من Mixin في BigWater يستدعي "
				+ "ModelQuadView.getTexU(int)، لكن هذا الأسلوب غير موجود في إصدار Sodium المحمّل. لذلك يحدث "
				+ "NoSuchMethodError أثناء إنشاء هندسة السوائل أو المقاطع، ويتعطل العرض.</p>"
				+ "<p>تحقق من ملاحظات الإصدار وإصدارات Minecraft المدعومة لكل من BigWater وSodium، ثم ثبّت إصدارين "
				+ "متوافقين مع بعضهما ومع إصدار لعبتك. لا يحدد السجل وحده أي المودين قديم؛ إذا لم تجد مجموعة متوافقة، "
				+ "اختبر اللعبة مؤقتًا دون BigWater وأرسل الإصدارين وخطأ getTexU(int) إلى المطورين.</p>";
	}

	@Override
	public String nombreConflictoIncompatibilidadBigWaterSodium() {
		return "عدم توافق واجهة العرض بين BigWater وSodium";
	}

	@Override
	public String mensajeErrorEnlazadorNoSoportado(String biblioteca) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" 
				+ "المنصة لا تدعم الرابط الأصلي لـ Java (FFM).</b>"
				+ "<p>حدث خطأ أثناء محاولة تحميل مكتبة أصلية:</p>"
				+ "<code>java.lang.UnsupportedOperationException: Platform does not support native linker</code>";
	}

	@Override
	public String nombreErrorEnlazadorNoSoportado() {
		return "الرابط الأصلي غير مدعوم من قبل المنصة";
	}

	@Override
	public String mensajeAdvertenciaHotSpotAttachFeatureCreep() {
		return "<b style='color:#FFAA00;'>لم يتمكن FeatureCreep من إرفاع عامل HotSpot مباشرة.</b><p>هذا نادراً ما يكون مشكلة لأن معظم التعديلات لا تتطلب Instrumentation. سيستمر FeatureCreep بدونه.</p>";
	}

	@Override
	public String nombreAdvertenciaHotSpotAttachFeatureCreep() {
		return "FeatureCreep: فشل إرفاق HotSpot (تحذير)";
	}

	@Override
	public String mensajeErrorDependenciaModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>لم يتمكن FeatureCreep من حل تبعيات الوحدات.</b><p>وحدة تعلن عن تبعية لا يمكن تلبيتها. قد لا يبدأ اللعبة بشكل صحيح.</p><p><b>الحل:</b> قم بتثبيت التبعيات المفقودة أو إزالة الوحدة غير المتوافقة.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloFeatureCreep() {
		return "FeatureCreep: تبعيات الوحدة غير محلولة";
	}

	@Override
	public String mensajeErrorVersionModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>اكتشف FeatureCreep عدم توافق في الإصدارات بين الوحدات.</b><p>وحدة تتطلب إصداراً مختلفاً من اللعبة أو وحدة أخرى. قد يسبب ذلك أعطاباً أو وظائف مفقودة.</p><p><b>الحل:</b> قم بتحديث جميع الوحدات إلى إصدارات متوافقة.</p>";
	}

	@Override
	public String nombreErrorVersionModuloFeatureCreep() {
		return "FeatureCreep: عدم توافق إصدار الوحدة";
	}

	@Override
	public String mensajeErrorMixinBootstrapFeatureCreep() {
		return "<b style='color:#FF4444;'>لم يتمكن FeatureCreep من تهيئة وقت تشغيل Mixin.</b><p>Mixin مطلوب لتحويلات الفئات. بدونه، ستفشل التعديلات التي تستخدم Mixin في التحميل وقد تتعطل اللعبة.</p><p><b>الحل:</b> تأكد من تثبيت FeatureCreep بشكل صحيح مع دعم Mixin.</p>";
	}

	@Override
	public String nombreErrorIndiceGameVacioFeatureCreep() {
		return "FeatureCreep: فهرس GAME فارغ";
	}

	@Override
	public String mensajeErrorIndiceGameVacioFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لا يحتوي الفهرس <code>META-INF/featurecreep/game.list</code> على أي ملفات JAR للعبة.</b>"
				+ "<br><br>نزّل الحزمة الكاملة لإصدار Minecraft الذي تستخدمه. إذا كنت تبني الحزمة، فأدرج ملفات JAR للعبة عند إنشاء الفهرس.";
	}

	@Override
	public String nombreErrorEntradaGameInvalidaFeatureCreep() {
		return "FeatureCreep: إدخال GAME غير صالح أو مكرر";
	}

	@Override
	public String mensajeErrorEntradaGameInvalidaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يتضمن فهرس GAME مسارًا غير صالح أو مكررًا.</b>"
				+ "<br><br>استعد الحزمة الأصلية. إذا أنشأت الفهرس بنفسك، فصحّح الإدخال المذكور في السجل وأعد إنشاءه بمسارات صالحة وفريدة.";
	}

	@Override
	public String nombreErrorCargaGameAusenteFeatureCreep() {
		return "FeatureCreep: ملف GAME مفقود";
	}

	@Override
	public String mensajeErrorCargaGameAusenteFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يشير فهرس GAME إلى ملف JAR غير موجود في الحزمة.</b>"
				+ "<br><br>نزّل الحزمة الكاملة مجددًا. إذا كنت تبنيها، فأدرج الملف المذكور في المسار المحدد في الفهرس.";
	}

	@Override
	public String nombreErrorEnvoltorioGameFeatureCreep() {
		return "FeatureCreep: غلاف متداخل في GAME";
	}

	@Override
	public String mensajeErrorEnvoltorioGameFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يشير إدخال GAME إلى غلاف تشغيل آخر بدلًا من ملف JAR الداخلي للعبة.</b>"
				+ "<br><br>استخدم التوزيعة المخصصة للمشغّل أو المحمّل لديك. إذا كنت تعدّ الحزمة، فوجّه الفهرس إلى ملف JAR الداخلي.";
	}

	@Override
	public String nombreErrorExtraccionFeatureCreep() {
		return "FeatureCreep: فشل الاستخراج";
	}

	@Override
	public String mensajeErrorExtraccionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تعذّر عند بدء التشغيل فك حزم ملف يحتاج إليه FeatureCreep.</b>"
				+ "<br><br>راجع أول سبب في السجل وتحقق من المساحة الحرة وصلاحية الكتابة في مجلد Java المؤقت. استبدل الأرشيف إذا كان تالفًا.";
	}

	@Override
	public String nombreErrorEntornoVanillaFeatureCreep() {
		return "FeatureCreep: بيئة vanilla مفقودة";
	}

	@Override
	public String mensajeErrorEntornoVanillaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لم يجد FeatureCreep بيئة تشغيل Minecraft الأصلية عند البدء.</b>"
				+ "<br><br>استعد التوزيعة الكاملة لإصدار Minecraft الصحيح. لا تستبدلها بملف JAR داخلي مستخرج.";
	}

	@Override
	public String nombreErrorMetadatosFeatureCreep() {
		return "FeatureCreep: بيانات وصفية غير مقروءة";
	}

	@Override
	public String mensajeErrorMetadatosFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تعذّر على FeatureCreep قراءة البيانات الوصفية لإحدى الوحدات أو التحقق منها.</b>"
				+ "<br><br>راجع الملف والسبب المذكورين في السجل، ثم أعد تنزيل التعديل. إذا كنت تصونه، فتحقق من توافق <code>module.xml</code> مع صيغة إصدار FeatureCreep لديك.";
	}

	@Override
	public String nombreErrorIdDuplicadoFeatureCreep() {
		return "FeatureCreep: معرف مكرر";
	}

	@Override
	public String mensajeErrorIdDuplicadoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>عثر FeatureCreep على أكثر من وحدة أو تعديل بالمعرّف نفسه.</b>"
				+ "<br><br>ابحث عن المعرّف في السجل، وتحقق أيضًا من النسخ المضمّنة في ملفات JAR أخرى. احتفظ بالنسخة المتوافقة مع نسختك من اللعبة فقط.";
	}

	@Override
	public String nombreErrorDescubrimientoFeatureCreep() {
		return "FeatureCreep: فشل اكتشاف التعديلات";
	}

	@Override
	public String mensajeErrorDescubrimientoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لم يتمكن FeatureCreep من إكمال اكتشاف التعديلات في هذه البيئة.</b>"
				+ "<br><br>اقرأ الاستثناء الأساسي وتحقق من إمكانية قراءة مجلد التعديلات والملفات المذكورة، واستبدل الأرشيفات التي يشير السجل إلى تلفها.";
	}

	@Override
	public String nombreErrorTransformacionFeatureCreep() {
		return "FeatureCreep: فشل التحويل";
	}

	@Override
	public String mensajeErrorTransformacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لم يتمكن أحد المحوّلات من معالجة الصنف المذكور في السجل.</b>"
				+ "<br><br>تحقق من توافق المحوّل مع إصداري Minecraft وFeatureCreep لديك. إذا لم يسمّه السجل، فأعد إنتاج العطل في نسخة من مثيل اللعبة قبل إزالة التعديلات.";
	}

	@Override
	public String nombreErrorClaseRenombradaFeatureCreep() {
		return "FeatureCreep: غير المحول اسم الصنف";
	}

	@Override
	public String mensajeErrorClaseRenombradaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>تحتوي البايتات المحوّلة على صنف يختلف اسمه الثنائي عن الاسم المتوقع.</b>"
				+ "<br><br>حدّث المحوّل المذكور أو أزله. إذا كنت تطوّره، فحافظ على الاسم الثنائي الأصلي في البايتات المعادة.";
	}

	@Override
	public String nombreErrorOpcionesInstalacionFeatureCreep() {
		return "FeatureCreep: خيارات تثبيت متعارضة";
	}

	@Override
	public String mensajeErrorOpcionesInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>طُلب تثبيت العميل والخادم في تشغيل واحد.</b>"
				+ "<br><br>شغّل المثبّت مجددًا باستخدام <code>--install-client</code> أو <code>--install-server</code> حسب الوجهة، لا الخيارين معًا.";
	}

	@Override
	public String nombreErrorInstalacionFeatureCreep() {
		return "FeatureCreep: فشل التثبيت";
	}

	@Override
	public String mensajeErrorInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لم يتمكن مثبّت FeatureCreep من إكمال التثبيت.</b>"
				+ "<br><br>راجع الاستثناء وتحقق من صلاحية الكتابة والمساحة الحرة في الوجهة وافحص أي ملف مذكور قبل المحاولة مجددًا.";
	}

	@Override
	public String nombreErrorProveedorMixinFeatureCreep() {
		return "FeatureCreep: عدد موفري Mixin غير صحيح";
	}

	@Override
	public String mensajeErrorProveedorMixinFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>يتطلب بدء FeatureCreep على Forge مزوّد Mixin واحدًا بالضبط، لكن العدد المكتشف مختلف.</b>"
				+ "<br><br>استعد مكتبات إصدار Forge المطلوب. تحقق من غياب المزوّد أو وجود نسخة أضيفت يدويًا، ولا تحذف المكتبات عشوائيًا.";
	}

	@Override
	public String nombreErrorIntegridadFeatureCreep() {
		return "FeatureCreep: عدم تطابق SHA256";
	}

	@Override
	public String mensajeErrorIntegridadFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>لا تطابق قيمة SHA-256 للملف المذكور القيمة التي يتوقّعها FeatureCreep.</b>"
				+ "<br><br>لا تشغّل اللعبة بهذا الملف. استبدله بنسخة موثوقة وطابقها مع قيمة التحقق المنشورة إن وجدت، ولا تعطّل التحقق.";
	}

	@Override
	public String nombreErrorMixinBootstrapFeatureCreep() {
		return "FeatureCreep: فشل تهيئة Mixin";
	}

	@Override
	public String mensajeErrorModDuplicadoRift() {
		return "<b style='color:#FF4444;'>وجد Rift تعديلاً مكرراً.</b><p>تعديلان يشتركان في نفس المعرف، وهو غير مسموح به. لا يمكن لـ Rift تحميل التعديلين.</p><p><b>الحل:</b> قم بإزالة أحد التعديلات المكررة.</p>";
	}

	@Override
	public String nombreErrorModDuplicadoRift() {
		return "Rift: معرف تعديل مكرر";
	}

	@Override
	public String mensajeErrorRiftModJSONRift() {
		return "<b style='color:#FF4444;'>لم يتمكن Rift من قراءة riftmod.json.</b><p>ملف بيان تعديل تالف أو مفقود. لا يمكن لـ Rift تحميل التعديل بدون بيان صالح.</p><p><b>الحل:</b> أعد تثبيت التعديل الذي يفتقر إلى ملف riftmod.json.</p>";
	}

	@Override
	public String nombreErrorRiftModJSONRift() {
		return "Rift: بيان تعديل تالف";
	}

	@Override
	public String mensajeErrorListenerRift() {
		return "<b style='color:#FF4444;'>لم يتمكن Rift من العثور على فئة المستمع.</b><p>تعديل يشير إلى فئة مستمع غير موجودة. عادة ما يكون سببه تعديل غير متوافق أو تالف.</p><p><b>الحل:</b> قم بتحديث أو إزالة التعديل الذي يشير إلى الفئة المفقودة.</p>";
	}

	@Override
	public String nombreErrorListenerRift() {
		return "Rift: لم يتم العثور على فئة المستمع";
	}

	@Override
	public String mensajeErrorTransformadorAccesoRift() {
		return "<b style='color:#FF4444;'>لم يتمكن Rift من تهيئة محولات الوصول.</b><p>محولات الوصول تعدل رؤية الفئات للتعديلات. بدونها، لا يمكن للتعديلات الوصول إلى الحقول والطرق الخاصة.</p><p><b>الحل:</b> أعد تثبيت Rift والتعديلات المتأثرة.</p>";
	}

	@Override
	public String nombreErrorTransformadorAccesoRift() {
		return "Rift: فشل محول الوصول";
	}

	@Override
	public String mensajeAdvertenciaJarNoValidoRift() {
		return "<b style='color:#FFAA00;'>وجد Rift ملف JAR غير صالح.</b><p>ملف في مجلد التعديلات ليس ملف JAR صالح. سيتخطاه Rift ويستمر في تحميل التعديلات الأخرى.</p><p><b>الحل:</b> قم بإزالة الملف التالف من مجلد التعديلات.</p>";
	}

	@Override
	public String nombreAdvertenciaJarNoValidoRift() {
		return "Rift: ملف JAR غير صالح (تحذير)";
	}

	@Override
	public String mensajeErrorJavaVersionM3L() {
		return "<b style='color:#FF4444;'>يتطلب M3L Java 7 أو أحدث.</b><p>إصدار Java الخاص بك قديم جداً لتشغيل M3L.</p><p><b>الحل:</b> قم بتحديث Java إلى إصدار أحدث.</p>";
	}

	@Override
	public String nombreErrorJavaVersionM3L() {
		return "M3L: إصدار Java قديم جداً";
	}

	@Override
	public String mensajeErrorMinecraftVersionNoInstaladaM3L() {
		return "<b style='color:#FF4444;'>يتطلب M3L تثبيت Minecraft أولاً.</b><p>قم بتثبيت إصدار Minecraft الأساسي قبل تثبيت M3L.</p>";
	}

	@Override
	public String nombreErrorMinecraftVersionNoInstaladaM3L() {
		return "M3L: Minecraft غير مثبت";
	}

	@Override
	public String mensajeErrorJSONLauncherM3L() {
		return "<b style='color:#FF4444;'>لم يتمكن M3L من قراءة إعدادات المشغل.</b><p>ملف launcher_profiles.json تالف أو غير قابل للوصول. لا يمكن لـ M3L البدء بدون إعدادات صالحة.</p><p><b>الحل:</b> استعد أو أعد إنشاء ملف launcher_profiles.json.</p>";
	}

	@Override
	public String nombreErrorJSONLauncherM3L() {
		return "M3L: إعدادات المشغل تالفة";
	}

	@Override
	public String mensajeAdvertenciaOSNoDetectadoM3L() {
		return "<b style='color:#FFAA00;'>لم يتمكن M3L من اكتشاف نظام التشغيل الخاص بك.</b><p>M3L يتعرف فقط على Windows وMac وLinux. قد يستخدم Linux كافتراضي، مما قد يسبب مشاكل في المسارات.</p>";
	}

	@Override
	public String nombreAdvertenciaOSNoDetectadoM3L() {
		return "M3L: لم يتم اكتشاف نظام التشغيل (تحذير)";
	}

	@Override
	public String mensajeErrorMySQLConexionHMod() {
		return "<b style='color:#FF4444;'>لم يتمكن HMod من الاتصال بـ MySQL.</b><p>فشل الاتصال بقاعدة بيانات الخادم. ستفشل جميع عمليات قاعدة البيانات.</p><p><b>الحل:</b> تحقق من أن خادم MySQL يعمل وأن إعدادات الاتصال صحيحة.</p>";
	}

	@Override
	public String nombreErrorMySQLConexionHMod() {
		return "HMod: فشل الاتصال بـ MySQL";
	}

	@Override
	public String mensajeErrorCargaPluginHMod() {
		return "<b style='color:#FF4444;'>فشل HMod في تحميل إضافة.</b><p>إضافة تالفة أو غير متوافقة أو مفقودة. لن يتم تحميلها.</p><p><b>الحل:</b> تحقق من أن جميع الإضافات متوافقة مع إصدار HMod الخاص بك.</p>";
	}

	@Override
	public String nombreErrorCargaPluginHMod() {
		return "HMod: فشل تحميل الإضافة";
	}

	@Override
	public String mensajeErrorGrupoPorDefectoHMod() {
		return "<b style='color:#FF4444;'>HMod ليس لديه مجموعة افتراضية محددة.</b><p>يجب تحديد مجموعة واحدة على الأقل كمجموعة افتراضية. بدونها، لا يمكن تعيين اللاعبين الجدد بشكل صحيح.</p><p><b>الحل:</b> حدد مجموعة كـ DefaultGroup في إعدادات HMod.</p>";
	}

	@Override
	public String nombreErrorGrupoPorDefectoHMod() {
		return "HMod: لا توجد مجموعة افتراضية";
	}

	@Override
	public String mensajeAdvertenciaPluginHookHMod() {
		return "<b style='color:#FFAA00;'>استثناء في وظيفة إضافة HMod.</b><p>أطلقت إضافة استثناءً أثناء استدعاء وظيفة. يستمر الخادم في العمل، لكن وظيفة الإضافة قد تكون معطلة.</p><p><b>الحل:</b> قم بتحديث أو استبدال الإضافة المتأثرة.</p>";
	}

	@Override
	public String nombreAdvertenciaPluginHookHMod() {
		return "HMod: استثناء في وظيفة الإضافة (تحذير)";
	}

	@Override
	public String mensajeErrorInicializacionModLoader() {
		return "<b style='color:#FF4444;'>فشل ModLoader في التهيئة.</b><p>لم يتمكن ModLoader من البدء بسبب أخطاء انعكاس أو عدم توافق إصدار أو تعديلات تالفة. لن تحمل اللعبة التعديلات.</p><p><b>الحل:</b> تحقق من أن ModLoader وجميع التعديلات متوافقة مع إصدار Minecraft الخاص بك.</p>";
	}

	@Override
	public String nombreErrorInicializacionModLoader() {
		return "ModLoader: فشل التهيئة";
	}

	@Override
	public String mensajeErrorCargaModModLoader() {
		return "<b style='color:#FF4444;'>فشل ModLoader في تحميل تعديل.</b><p>تعديل تالف أو غير متوافق أو يحتوي على أخطاء برمجة. لن يتم تحميله.</p><p><b>الحل:</b> قم بإزالة أو تحديث التعديل التالف.</p>";
	}

	@Override
	public String nombreErrorCargaModModLoader() {
		return "ModLoader: فشل تحميل التعديل";
	}

	@Override
	public String mensajeErrorDependenciaModuloModLoader() {
		return "<b style='color:#FF4444;'>ModLoader يفتقر إلى تبعية.</b><p>تعديل يتطلب تعديلاً آخر غير مثبت. لن يتم تحميله بدون تبعياته.</p><p><b>الحل:</b> قم بتثبيت التعديلات المطلوبة.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloModLoader() {
		return "ModLoader: تبعية مفقودة";
	}

	@Override
	public String mensajeErrorCargaModMeddle() {
		return "<b style='color:#FF4444;'>Meddle: تعذر تحميل أحد التعديلات.</b>"
				+ "<p>تعذر تحميل أو تهيئة فئة tweak أو transformer، أو توجد تبعيات مفقودة.</p>";
	}

	@Override
	public String nombreErrorCargaModMeddle() {
		return "Meddle: خطأ في تحميل التعديل";
	}

	@Override
	public String mensajeErrorCargaModSnapLoader() {
		return "<b style='color:#FF4444;'>SnapLoader: تعذر تحميل أحد التعديلات.</b>"
				+ "<p>تعذر تحميل أو تهيئة فئة tweak، أو توجد تبعيات مفقودة.</p>";
	}

	@Override
	public String nombreErrorCargaModSnapLoader() {
		return "SnapLoader: خطأ في تحميل التعديل";
	}

	@Override
	public String mensajeErrorFatalLaunchWrapper(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>فشل LaunchWrapper في بدء اللعبة.</b>"
				+ "<p>وصل استثناء غير معالج إلى مسار تشغيل LaunchWrapper، لذلك لم تكتمل تهيئة اللعبة ولم تظهر القائمة أو الخادم. افحص سبب الاستثناء أدناه، وابدأ بالتعديل أو التبعية التي يسميها؛ فالـ launcher قد يكون أبلغ عن المشكلة فقط.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الاستثناء: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalLaunchWrapper() {
		return "LaunchWrapper: خطأ بدء قاتل";
	}

	@Override
	public String mensajeErrorFatalModLauncher(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>توقف التشغيل بسبب استثناء وصل إلى ModLauncher.</b>"
				+ "<p>لم تتم معالجة استثناء في مسار بدء التشغيل الرئيسي، فتوقفت تهيئة اللعبة قبل تشغيل العميل أو الخادم. افحص السبب الأعمق وأول إطار تابع لتعديل أو Forge؛ قد يكون ModLauncher مجرد الناقل للاستثناء.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الاستثناء: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalModLauncher() {
		return "ModLauncher: خطأ بدء قاتل";
	}

	@Override
	public String mensajeErrorFatalNeoForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>أوقف NeoForge التشغيل لأن مرحلة اكتشاف التعديلات أو التحقق من تبعياتها أو تهيئتها فشلت.</b>"
				+ "<p>لم تكتمل عملية التحميل، لذلك لم يبدأ العميل أو الخادم. افحص اسم التعديل والتبعية أو بيانات التعريف المذكورة في التقرير؛ لا يحدد هذا الخطأ NeoForge نفسه كسبب تلقائياً.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>تفاصيل السجل: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicializacionModFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "اكتشف Fabric فشلاً قاتلاً أثناء تهيئة تعديل وأوقف بدء التشغيل. افحص السبب الأول؛ وإذا ذكر التقرير مزوداً فابدأ بذلك التعديل." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الأسطر ذات الصلة: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorOverridesDependenciasFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تعذر على Fabric تحليل إعدادات تجاوز التبعيات، لذلك أوقف تحميل التعديلات. صحح أو احذف الإدخالات غير الصالحة في fabric_loader_dependencies.json." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الأسطر ذات الصلة: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicioMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "تعذر على Fabric استدعاء نقطة بدء Minecraft. تكشف سلسلة الاستثناءات ما إذا كان السبب من المحمل أو تعديل أو البيئة؛ ولا يحدد هذا التنبيه المسؤول وحده." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الأسطر ذات الصلة: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorCrashMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "يفيد معالج أعطال Fabric بأن Minecraft تعطل أثناء التشغيل. افحص أعمق سبب وأول إطارات اللعبة أو التعديلات لتحديد العطل، وليس كخطأ إعداد للمحمل." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>الأسطر ذات الصلة: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorInicializacionModFabric() {
		return "Fabric: فشل قاتل في تهيئة تعديل";
	}

	@Override
	public String nombreErrorOverridesDependenciasFabric() {
		return "Fabric: تعذر تحليل تجاوزات التبعيات";
	}

	@Override
	public String nombreErrorInicioMinecraftFabric() {
		return "Fabric: فشل بدء Minecraft";
	}

	@Override
	public String nombreErrorCrashMinecraftFabric() {
		return "Fabric: تعطل Minecraft أثناء التشغيل";
	}

	@Override
	public String nombreErrorFatalNeoForge() {
		return "NeoForge: خطأ قاتل في تحميل التعديلات";
	}

	@Override
	public String mensajeErrorFatalMCForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>أوقف Forge التشغيل لأن تحميل التعديلات فشل قبل بدء اللعبة.</b>"
				+ "<p>قد يكون الفشل أثناء اكتشاف تعديل أو فحص تبعية أو إنشاء حاوية تعديل أو تنفيذ مرحلة من دورة الحياة. راجع التعديل والتبعية المحددين في التقرير؛ لا تفترض أن Forge نفسه هو السبب.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>تفاصيل السجل: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalMCForge() {
		return "Forge: خطأ قاتل في تحميل التعديلات";
	}

	@Override
	public String mensajeErrorCongelamientoVisceral(String duracion) {
		return "<b style='color:#" + config.obtenerColorError() + "'>سجّل مراقب Visceral عدم رسم أي إطار لمدة "
				+ (duracion == null || duracion.isEmpty() ? "فترة طويلة" : duracion)
				+ ". لم يتمكن العميل من تحديث الشاشة، لذلك قد تتوقف اللعبة عن الاستجابة؛ وإذا لم يتعافَ التوقف فقد تبقى اللعبة مجمدة أو تنتهي بإغلاق قسري أو تعطل.</b>"
				+ "<p>راجع لقطات خيوط التنفيذ في السجل الأصلي للعثور على استدعاءات متوقفة أو انتظار الأقفال. لا يثبت هذا التقرير وحده أن Visceral أو تعديلاً آخر هو السبب.</p>";
	}

	@Override
	public String nombreErrorCongelamientoVisceral() {
		return "Visceral: تجمد مطول للعبة (خطأ)";
	}

	@Override
	public String mensajeAdvertenciaCanalInvalidoModLoader() {
		return "<b style='color:#FFAA00;'>اسم قناة غير صالح في ModLoader.</b><p>سجل تعديل قناة حزم باسم طويل جداً (≥ 16 حرفاً). قد لا تعمل اتصالات الحزم لهذا التعديل بشكل صحيح.</p><p><b>الحل:</b> قم بتحديث التعديل لاستخدام اسم قناة أقصر.</p>";
	}

	@Override
	public String nombreAdvertenciaCanalInvalidoModLoader() {
		return "ModLoader: اسم قناة غير صالح (تحذير)";
	}

	@Override
	public String mensajeErrorRegistroPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>فشل تسجيل حزمة ModLoaderMP.</b><p>فشل تسجيل Packet230 عبر الانعكاس، عادة بسبب عدم توافق الإصدار. لن تعمل الشبكة متعددة اللاعبين.</p><p><b>الحل:</b> تأكد من أن ModLoaderMP يطابق إصدار Minecraft الخاص بك.</p>";
	}

	@Override
	public String nombreErrorRegistroPacketModLoaderMP() {
		return "ModLoaderMP: فشل تسجيل الحزمة";
	}

	@Override
	public String mensajeErrorEntidadPersonalizadaModLoaderMP() {
		return "<b style='color:#FF4444;'>فشل إنشاء كيان مخصص في ModLoaderMP.</b><p>لم يتمكن كيان مخصص من التهيئة أثناء اللعب متعدد اللاعبين. لن يظهر الكيان في اللعبة.</p><p><b>الحل:</b> تحقق من أن التعديل الذي يوفر الكيان متوافق.</p>";
	}

	@Override
	public String nombreErrorEntidadPersonalizadaModLoaderMP() {
		return "ModLoaderMP: فشل الكيان المخصص";
	}

	@Override
	public String mensajeErrorModNuloModLoaderMP() {
		return "<b style='color:#FF4444;'>مرجع تعديل فارغ في ModLoaderMP.</b><p>استدعى تعديل sendPacket أو sendKey بمراجع فارغ. هذا خطأ برمجي في التعديل.</p><p><b>الحل:</b> قم بتحديث أو استبدال التعديل الذي يحتوي على خطأ المرجع الفارغ.</p>";
	}

	@Override
	public String nombreErrorModNuloModLoaderMP() {
		return "ModLoaderMP: مرجع تعديل فارغ";
	}

	@Override
	public String mensajeErrorDatosPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>بيانات حزمة ModLoaderMP كبيرة جداً.</b><p>حزمة تحتوي على أكثر من 65535 عنصراً، تتجاوز الحجم الأقصى. لا يمكن إرسال الحزمة.</p><p><b>الحل:</b> قم بتحديث التعديل الذي يرسل حزم كبيرة.</p>";
	}

	@Override
	public String nombreErrorDatosPacketModLoaderMP() {
		return "ModLoaderMP: بيانات الحزمة كبيرة جداً";
	}

	@Override
	public String mensajeAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "<b style='color:#FFAA00;'>تسجيل مكرر في ModLoaderMP.</b><p>تم تسجيل نوع مخزون GUI أو معرف كيان مرتين. يتم تجاهل التسجيل الثاني.</p><p><b>الحل:</b> تحقق من التعديلات المتضاربة.</p>";
	}

	@Override
	public String nombreAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "ModLoaderMP: تسجيل مكرر (تحذير)";
	}

	@Override
	public String mensajeErrorPluginInvalidoCanary() {
		return "<b style='color:#FF4444;'>إضافة غير صالحة في Canary/Neptune.</b><p>فشل Canary في تحميل إضافة لأنها تالفة أو تحتوي على ملف Canary.inf غير صالح أو الفئة الرئيسية المحددة غير موجودة.</p><p><b>الحل:</b> تحقق من أن الإضافة متوافقة مع إصدار Canary/Neptune الخاص بك وليست تالفة.</p>";
	}

	@Override
	public String nombreErrorPluginInvalidoCanary() {
		return "Canary/Neptune: إضافة غير صالحة";
	}

	@Override
	public String mensajeErrorDependenciaPluginCanary() {
		return "<b style='color:#FF4444;'>تبعية إضافة مفقودة في Canary/Neptune.</b><p>إضافة تعلن عن تبعية غير مثبتة على الخادم. لا يمكن تحميل الإضافة بدون تبعياتها.</p><p><b>الحل:</b> قم بتثبيت التبعيات المطلوبة للإضافة.</p>";
	}

	@Override
	public String nombreErrorDependenciaPluginCanary() {
		return "Canary/Neptune: تبعية إضافة مفقودة";
	}

	@Override
	public String mensajeErrorConsistenciaHookCanary() {
		return "<b style='color:#FF4444;'>خطأ في توقيع Hook في Canary/Neptune.</b><p>سجل إضافة طريقة Hook بتوقيع غير صحيح. يجب أن تحتوي طرق @HookHandler على معلمة واحدة بالضبط تكون نوعاً فرعياً من Hook.</p><p><b>الحل:</b> قم بتحديث أو استبدال الإضافة التي تسبب هذا الخطأ.</p>";
	}

	@Override
	public String nombreErrorConsistenciaHookCanary() {
		return "Canary/Neptune: توقيع Hook غير صحيح";
	}

	@Override
	public String mensajeAdvertenciaEjecucionHookCanary() {
		return "<b style='color:#FFAA00;'>استثناء في Hook في Canary/Neptune.</b><p>أطلقت إضافة استثناءً أثناء معالجة حدث (Hook). يستمر الخادم في العمل، لكن وظيفة الإضافة المتأثرة قد تكون معطلة.</p><p><b>الحل:</b> قم بتحديث أو استبدال الإضافة التي تسبب هذا الاستثناء.</p>";
	}

	@Override
	public String nombreAdvertenciaEjecucionHookCanary() {
		return "Canary/Neptune: استثناء في Hook (تحذير)";
	}

	@Override
	public String mensajeErrorBaseDeDatosCanary() {
		return "<b style='color:#FF4444;'>خطأ في قاعدة البيانات في Canary/Neptune.</b><p>لم يتمكن Canary من الوصول إلى قاعدة البيانات. قد يكون سببه فشل الاتصال أو محول قاعدة بيانات تالف أو إعدادات غير صحيحة.</p><p><b>الحل:</b> تحقق من إعدادات قاعدة البيانات وأن المحول متوافق.</p>";
	}

	@Override
	public String nombreErrorBaseDeDatosCanary() {
		return "Canary/Neptune: خطأ في قاعدة البيانات";
	}

	@Override
	public String mensajeErrorComandoCanary() {
		return "<b style='color:#FF4444;'>خطأ في الأمر في Canary/Neptune.</b><p>فشل تسجيل أمر. قد يكون سببه أمر أبوي مفقود أو أمر مكرر مسجل بواسطة إضافة أخرى أو خطأ في نظام الأوامر.</p><p><b>الحل:</b> تحقق من تضارب الأوامر بين الإضافات.</p>";
	}

	@Override
	public String nombreErrorComandoCanary() {
		return "Canary/Neptune: خطأ في الأمر";
	}

	@Override
	public String nombreProblemaModFaltaCaracteristicaJava() {
		return "مود يتطلب إصدار جافا غير متوفر";
	}

	@Override
	public String problemaModFaltaCaracteristicaJava(String mod, String idMod, String caracteristica,
			String minimo, String maximo, String actual) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "المود '" + mod + "' (" + idMod + ") يتطلب الميزة '" + caracteristica + "': المطلوب "
				+ minimo + " أو أعلى وأقل من " + maximo + ", لكن الإصدار المتوفر هو " + actual + ".</b>"
				+ "<br><br>"
				+ "<b>الحل:</b> قم بتثبيت إصدار جافا يلبي المتطلبات أو قم بتحديث أو إزالة المود.";
	}

	@Override
	public String ejemplosConfig() {
		return "مثال";
	}

	@Override
	public String mostrarEjemplosConfig() {
		return "إظهار أمثلة الإعدادات في الشريط الجانبي";
	}

	@Override
	public String todosTiposConfig() {
		return "الكل";
	}

	@Override
	public String tipoBooleanoConfig() {
		return "منطقي";
	}

	@Override
	public String tipoEnteroConfig() {
		return "عدد صحيح";
	}

	@Override
	public String tipoEnteroLargoConfig() {
		return "عدد صحيح طويل";
	}

	@Override
	public String tipoDecimalConfig() {
		return "عدد عشري";
	}

	@Override
	public String tipoTextoConfig() {
		return "نص";
	}
	@Override
	public String claveSubnodoNoDisponible() {
		return "أدخل مفتاحًا جديدًا غير فارغ.";
	}

}
