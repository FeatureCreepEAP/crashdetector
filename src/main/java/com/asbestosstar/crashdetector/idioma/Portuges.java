package com.asbestosstar.crashdetector.idioma;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.Verificaciones;

public class Portuges implements Idioma {
	private final Config config = Config.obtenerInstancia();

	@Override
	public String codigo() {
		// TODO Auto-generated method stub
		return "pt";
	}

	@Override
	public String nombre_del_idioma_espanol_minusculas_ascii() {
		return "portugues";
	}

	@Override
	public String nombre_del_idioma() {
		return "Português";
	}

	@Override
	public Path imagen_bandera() {
		return Statics.carpeta.resolve("imagenes").resolve("bandera_brasil.png");
	}

	@Override
	public String carpeta_de_mods_no_valido() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Pasta de mods inválida</span>";
	}

	@Override
	public String no_se_donde_esta_jar() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Não foi possível encontrar o JAR do "
				+ Statics.nombre_cd.obtener() + "</span>";
	}

	@Override
	public String buscando_para_pid(long pid) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Procurando pelo PID: " + pid + "</span>";
	}

	@Override
	public String pid_esta_muerto(long pid) {
		return "<span style='color:#" + config.obtenerColorAdvertencia() + "'>(PID: " + pid
				+ ") foi finalizado!</span>";
	}

	@Override
	public String no_tenemos_jvm() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Sem JVM disponível</span>";
	}

	@Override
	public String problema_con_graficas_ati() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Atualizar seus drivers ATI/AMD pode ajudar. Leia este guia para corrigir: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace()
				+ "'>Guia de atualização de drivers</a> https://www.amd.com/pt/support/download/drivers.html Baixar </span>";
	}

	@Override
	public String problema_con_graficas_nouveau() {
		return "<span style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Algumas versões antigas apresentam problemas com a interface de inicialização do Nouveau.</span>";
	}

	@Override
	public String problema_con_graficas_general() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Problema detectado com seus drivers de vídeo. Usuários de AMD/ATI devem atualizar os drivers. Usuários de NVIDIA devem garantir que todos os processos javaw.exe estejam usando a GPU dedicada. Leia este guia: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Guia de Atualização de Drivers</a></span>";
	}

	@Override
	public String fmlEarlyWindow() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Falha ao carregar janela inicial do FML. Para corrigi-lo, vá para (.minecraft/config/fml.toml) e defina earlyWindowProvider para \"none\". Usuários de Mac M1 devem usar Java ARM. Este problema também pode ocorrer com drivers desatualizados. Se usar Windows e a configuração não funcionar, consulte: <a href='https://forums.minecraftforge.net/topic/125488-rules-and-frequently-asked-questions-faq/#:~:text=How%20do%20I%20update%20my%20drivers%3F' style='color:#"
				+ config.obtenerColorEnlace() + "'>Guia de Atualização de Drivers</a></span>";
	}

	@Override
	public String no_tienes_las_dependencias_necesarias() {
		return "<span style='color:#" + config.obtenerColorError() + "'>Dependências faltando:</span>";
	}

	@Override
	public String linea_de_dependencia(String linea) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>"
				+ linea.replace("Requested by", "Solicitado por").replace("Expected range", "Intervalo esperado")
				+ "</span>";
	}

	@Override
	public String local_headless(String archivo) {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Seu relatório do " + Statics.nombre_cd.obtener()
				+ " está aqui: <a href='" + archivo + "' style='color:#" + config.obtenerColorEnlace()
				+ "'>Visualizar Relatório</a></span>";
	}

	@Override
	public String texto_de_gui() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Esta é a interface gráfica do "
				+ Statics.nombre_cd.obtener() + ". Ignore-a se o jogo fechar normalmente.</span>";
	}

	@Override
	public String texto_de_boton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorBoton() + "'>Visualizar Relatório</span>";
	}

	@Override
	public String texto_debajo_de_buton_local_enlace() {
		return "<span style='color:#" + config.obtenerColorInfo() + "'>Visualizar relatório local no navegador.</span>";
	}

	@Override
	public String texto_de_buton_compartir_enlace() {
		return "Compartilhar Relatório";
	}

	@Override
	public String texto_debajo_de_buton_compartir_enlace() {
		return "Compartilhar relatório. Seus logs serão enviados para securelogger.net e o relatório para outros sites.";
	}

	@Override
	public String problematico_jar() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>JAR problemático detectado (prioridade: FATAL > Alta > Baixa):</b>";
	}

	@Override
	public String nivel() {
		return "<b style='color:#" + config.obtenerColorError() + "'> Nível:</b> ";
	}

	@Override
	public String posibilidad_fatal() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Potencialmente fatal:</b> ";
	}

	@Override
	public String modids_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>ModIDs problemáticos detectados (prioridade: FATAL > Alta > Baixa):</b>";
	}

	@Override
	public String packages_problematicos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Pacotes problemáticos detectados (prioridade: FATAL > Alta > Baixa):</b>";
	}

	@Override
	public String falta_de_clases_fatales() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você tem classes fatais (FATAL), isso é muito grave. Causas comuns são CoreMods defeituosos ou dependências fatais. Use o QuickFix para procurar mods com classes fatais. Classes fatais ausentes detectadas:</b>";
	}

	@Override
	public String corchetes_ondulados() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Conteúdo entre chaves (mais importantes no topo, mostrando primeiros 20):</b>";
	}

	@Override
	public String config_spongemixin_problematico() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Configuração problemática do SpongeMixin detectada: </b>";
	}

	@Override
	public String module_resolution_exception() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Você tem mods com pacotes duplicados. Você pode resolver isso removendo o pacote (pasta) duplicado do arquivo JAR. Você pode abrir o JAR em um programa de arquivamento como WinRAR ou 7z, ou também pode alterar a extensão do arquivo de .jar para .zip, excluir a pasta e depois renomeá-lo novamente para um arquivo .jar.</span>";
	}

	@Override
	public String modlauncher_mods_duplicado(String linea) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Mods duplicados detectados</b> "
				+ linea.replace("from mod files", "de arquivos de mod");
	}

	@Override
	public String mcforge_mod_sospechoso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>MinecraftForge detectou mod suspeito:</b> ";
	}

	@Override
	public String lithostichctov() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>CTOV requer lithostitched. Instale aqui: <a href='https://www.curseforge.com/minecraft/mc-mods/lithostitched' style='color:#"
				+ config.obtenerColorEnlace() + "'>Lithostitched</a></b>";
	}

	@Override
	public String necesitasSodiumParaIris() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Para usar shaders Iris/Oculus, você precisa do SODIUM ou outro loader compatível (Rubidium, Embedium, Bedium)</b>";
	}

	@Override
	public String kubeJSResourcePack(String mod_nombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Problema com expansão KubeJS </b>" + mod_nombre;
	}

	@Override
	public String problema_con_graficas_nvidia_windows_viejo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Problemas detectados com drivers NVIDIA em versões anteriores ao Windows 11." + "</span><br/><br/>"
				+ "Para garantir que o Minecraft (e a JVM atual) use a GPU dedicada NVIDIA, siga estes passos:<br/><br/>"
				+ "1. <strong>Identifique o executável do Java:</strong><br/>"
				+ "   - Este programa está usando o seguinte executável do Java: " + obtenerRutaJava() + "<br/>"
				+ "   - Se você não vir um caminho específico, pode encontrar o executável do Java pesquisando por 'java.exe' no sistema.<br/><br/>"
				+ "2. <strong>Abra o Painel de Controle da NVIDIA:</strong><br/>"
				+ "   - Clique com o botão direito na área de trabalho e selecione 'Painel de Controle da NVIDIA'.<br/><br/>"
				+ "3. <strong>Configure a GPU preferida:</strong><br/>"
				+ "   - No Painel de Controle da NVIDIA, vá para 'Gerenciar configurações 3D'.<br/>"
				+ "   - Selecione a opção 'Programa específico'.<br/>"
				+ "   - Clique em 'Adicionar' e localize o executável do Java identificado anteriormente (ex.: 'java.exe').<br/>"
				+ "   - Certifique-se de que esteja configurado para usar o 'Processador de alto desempenho (NVIDIA)'.<br/><br/>"
				+ "4. <strong>Salve as alterações:</strong><br/>"
				+ "   - Aplique as alterações e feche o Painel de Controle da NVIDIA.<br/><br/>"
				+ "5. <strong>Reinicie o Minecraft:</strong><br/>"
				+ "   - Reinicie o Minecraft para que as alterações tenham efeito.<br/><br/>"
				+ "Se você usa Windows Server 2022 ou Windows 10, esses passos são válidos desde que tenha os drivers NVIDIA mais recentes instalados.<br/><br/>"
				+ "Nota: Se você não encontrar o Painel de Controle da NVIDIA, certifique-se de que os drivers NVIDIA estão corretamente instalados.";
	}

	@Override
	public String problema_con_graficas_nvidia_windows_nuevo() {
		return "<span style='color:#" + config.obtenerColorError() + "'>"
				+ "Problemas detectados com drivers NVIDIA no Windows 11/Server 2025 ou posterior."
				+ "</span><br/><br/>"
				+ "Para garantir que o Minecraft (e a JVM atual) use a GPU dedicada NVIDIA, siga estes passos:<br/><br/>"
				+ "1. <strong>Identifique o executável do Java:</strong><br/>"
				+ "   - Este programa está usando o seguinte executável do Java: " + obtenerRutaJava() + "<br/>"
				+ "   - Se você não vir um caminho específico, pode encontrar o executável do Java pesquisando por 'java.exe' no sistema.<br/><br/>"
				+ "2. <strong>Abra o aplicativo Configurações:</strong><br/>"
				+ "   - Pressione as teclas <code>Win + I</code> para abrir o aplicativo Configurações.<br/>"
				+ "   - Navegue até <strong>Sistema > Tela > Gráficos</strong>.<br/><br/>"
				+ "3. <strong>Configure a GPU preferida:</strong><br/>"
				+ "   - Na seção 'Gráficos', clique em 'Configurações de gráficos padrão'.<br/>"
				+ "   - Selecione 'Aplicativos de desktop' e depois clique em 'Procurar'.<br/>"
				+ "   - Localize e selecione o executável do Java identificado anteriormente (ex.: 'java.exe').<br/>"
				+ "   - Uma vez adicionado, selecione o aplicativo Java na lista e configure-o para usar 'Alto desempenho (NVIDIA)'.<br/><br/>"
				+ "4. <strong>Salve as alterações:</strong><br/>"
				+ "   - Aplique as alterações e feche o aplicativo Configurações.<br/><br/>"
				+ "5. <strong>Reinicie o Minecraft:</strong><br/>"
				+ "   - Reinicie o Minecraft para que as alterações tenham efeito.<br/><br/>"
				+ "Se você usa Windows 11 ou Windows Server 2025+, esses passos são válidos desde que tenha os drivers NVIDIA mais recentes instalados.<br/><br/>"
				+ "Nota: Se você não encontrar a opção de configuração de gráficos, certifique-se de que os drivers NVIDIA estão corretamente instalados.";
	}

	@Override
	public String segundo60Tick() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Seu Servidor ou Mundo tem ticks de mais de 60 segundos. Isso pode ser devido a mods tornando o servidor mais lento ou ao hardware ser muito fraco.</b>";
	}

	@Override
	public String noTieneMemoria() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você não tem RAM/Memória suficiente. Você precisa alocar mais.</b>";
	}

	@Override
	public String theseus() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>O Theseus também tem mais problemas, incluindo falhas ao remover mods quando você tenta. Se você precisa jogar com arquivos mrpack, pode usar outros lançadores, como Prism Launcher (apenas para modrinth.com), ATLauncher (apenas para modrinth.com) ou Hello Minecraft Launcher (compatível com modrinth.com e bbsmc.net).</b>";
	}

	@Override
	public String noTieneConsolaDeLauncherCursedForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Você está usando \"Ignorar Início do Launcher\" (App CurseForge). Às vezes isso causa problemas difíceis de detectar. Isso ocorre devido à opção \"Ignorar Início do Launcher\" em versões antigas do App CurseForge ou na versão nova. Desative-a e use a opção \"Mojang Launcher\" nas configurações do CurseForge. Você pode assistir a este vídeo em inglês de Claws of Berk (vá para 1:11) "
				+ "<a href='https://youtu.be/g847O_2LjoE?si=8Y_oj3zyyhYTrSkv&t=71' style='color: inherit;'>aqui</a>.</b>";
	}

	@Override
	public String faltar_de_clases_advertencia() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Aviso: Classes ausentes detectadas (nível de aviso). Geralmente não é grave, mas pode causar problemas — diferente de erros fatais. Causas comuns incluem CoreMods defeituosos ou dependências ausentes. Use o QuickFix para verificar mods com classes faltantes. Classes ausentes detectadas:</b>";
	}

	@Override
	public String noResultados() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Sem Resultados</b>";
	}

	@Override
	public String ubicacionesDeLogs() {
		return "<b style='color:#" + config.obtenerColorInfo() + "'>Locações dos Logs:</b>";
	}

	@Override
	public String infoDeVerificaciones() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Aqui estão os resultados das suas verificações. Faça com calma; geralmente, a causa correta está na verificação 1 ou 2. O resto (erros 3 e acima) pode ser usado para confirmação, mas geralmente são erros em cascata que você pode ignorar. As falhas ocorrem em camadas, então corrigir o problema principal resolverá esse erro específico. No entanto, amanhã pode aparecer um novo erro não relacionado ao atual, pois muitas vezes um erro impede que outro apareça no console.</b>";
	}

	@Override
	public String versionDeJava() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Por favor, use o Java 17 para as versões 1.17-1.20.4 e o Java 21 para qualquer versão mais recente. Use o Java 8 para versões mais antigas. [Guia](https://mikumikudance.jp/index.php?title=Installing_Java_For_Minecraft). Se você ainda tiver problemas, pode ser porque algum mod tem arquivos muito novos ou antigos.</b>";
	}

	@Override
	public String java22() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O Java 22 e superior não funciona em versões do Minecraft abaixo de 1.20.5 para a maioria dos modloaders devido ao ASM estar desatualizado.</b>"
				+ versionDeJava();
	}

	@Override
	public String javaObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>O Java está obsoleto </b>" + versionDeJava();
	}

	@Override
	public String jpms_modules_faltas(String mod_necesitas, String submod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Você precisa do módulo JPMS " + mod_necesitas
				+ " de " + submod + "</b>";
	}

	@Override
	public String null_pointer_error(String metodo, String objeto) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Não é possível invocar " + metodo + " porque "
				+ objeto + " é nulo</b>";
	}

	@Override
	public String analisisAvanzado() {
		return "Análise Avançada";
	}

	@Override
	public String seleccionarCarpeta() {
		return "Selecionar Pasta";
	}

	@Override
	public String cadenaBusqueda() {
		return "String de Busca";
	}

	@Override
	public String usarRegex() {
		return "Usar Regex";
	}

	@Override
	public String ignorarMayusculas() {
		return "Ignorar Maiúsculas";
	}

	@Override
	public String buscar() {
		return "Buscar";
	}

	@Override
	public String busquedaEnProgreso() {
		return "Busca em Andamento";
	}

	@Override
	public String noSeEncontraronResultados() {
		return "Nenhum Resultado Encontrado";
	}

	@Override
	public String errorBusqueda() {
		return "Erro na Busca";
	}

	@Override
	public String omitirYCerrar() {
		return "Ignorar e Fechar";
	}

	@Override
	public String guardarYCerrar() {
		return "Salvar e Fechar";
	}

	@Override
	public String pegaLosRegistrosAqui() {
		return "Cole os registros aqui";
	}

	@Override
	public String archivo() {
		return "Arquivo";
	}

	@Override
	public String incluir() {
		return "Incluir";
	}

	@Override
	public String abrir() {
		return "Abrir";
	}

	@Override
	public String endpointDeInforme() {
		return "Ponto Final do Relatório";
	}

	@Override
	public String sitoDeLogging() {
		return "Site de Registro:";
	}

	@Override
	public String apiDeLogging() {
		return "API de Registro:";
	}

	@Override
	public String anonimizarRegistros() {
		return "Anonimizar registros";
	}

	@Override
	public String botonDeCompartirInforme() {
		return "Compartilhar Relatório e todos os registros selecionados";
	}

	@Override
	public String arco() {
		return "Esta caixa de diálogo permite que você compartilhe logs usando a API do SecureLogger "
				+ "em <a href=\"https://securelogger.net\">securelogger.net</a>. Ao clicar no botão para compartilhar o relatório, "
				+ "seu relatório é enviado ao endpoint selecionado (padrão: asbestosstar.egoism.jp) (pode ser alterado na parte inferior). "
				+ "Você pode compartilhar todos os logs selecionados junto com o relatório. Se não quiser fazer upload, não use esta caixa de diálogo! "
				+ "Não processamos seu relatório no endpoint oficial (<a href=\"https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb\">https://asbestosstar.egoism.jp/crash_detector/crash_detector_servidor.rb</a>); "
				+ "apenas removemos links não permitidos. O código está aqui: <a href=\"https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/crash_detector_servidor.rb\">código-fonte</a>. "
				+ "Isso é usado apenas para exibir informações sobre sua falha e o link para os logs. No entanto, é possível usar um endpoint personalizado que pode não usar os mesmos métodos. "
				+ "Você está usando o site de relatórios " + Config.obtenerInstancia().obtenerSitoDeInformes()
				+ " e o site de logs " + Config.obtenerInstancia().obtenerSitioDeRegistrosSeleccionado() + ". "
				+ "Você também pode compartilhar logs individuais sem um relatório clicando nos botões de compartilhamento ao lado dos nomes dos logs individuais; "
				+ "os logs serão enviados ao site de logs selecionado. O " + Statics.nombre_cd.obtener()
				+ " possui anonimização padrão de logs, que tenta remover nomes de usuário, UUIDs, "
				+ "tokens de acesso, IDs de sessão, endereços IP e outros dados. No entanto, não é perfeita. Ainda assim, o autor do modpack pode desativá-la. "
				+ "Ela pode ser ativada ou desativada pela caixa de seleção na parte inferior desta tela. Você é o controlador dos seus próprios dados; cabe a você decidir onde enviar seus dados. "
				+ "Os sites de logs são de propriedade de terceiros cuja titularidade muitas vezes é ocultada por motivos de privacidade. Você assume total responsabilidade pela gestão dos seus dados e pelos riscos envolvidos. "
				+ "A Caixa de Diálogo de Compartilhamento do " + Statics.nombre_cd.obtener()
				+ " é apenas uma interface que permite gerenciar isso. "
				+ "É importante que você esteja ciente do GDPR e ARCO. "
				+ "Se você estiver na Europa, pode usar o <a href=\"https://securelogger.top\">securelogger.top</a> hospedado na Alemanha pela Hetzner. "
				+ "Para mais informações legais, consulte os seguintes links: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf\">LFPDPPP</a>, "
				+ "<a href=\"https://eur-lex.europa.eu/legal-content/EN/TXT/PDF/?uri=CELEX:32016R0679\">GDPR</a>, "
				+ "<a href=\"https://www.ppc.go.jp/files/pdf/20220401_personal_basicpolicy.pdf\">Política Básica de Proteção de Dados Pessoais no Japão</a>.";
	}

	@Override
	public String enlaceDelReporte() {
		return "Link do Relatório:";
	}

	@Override
	public String resumenCompartirMomoseNina() {
		return "Pode partilhar um relatório de suporte, enviar registos individuais ou partilhar uma instância. Temos saudades da Momose Nina.";
	}

	@Override
	public String registrosIndividualesCompartir() {
		return "Registos individuais";
	}

	@Override
	public String privacidadConfiguracionCompartir() {
		return "Privacidade e definições";
	}

	@Override
	public String ultimoResultadoCompartir() {
		return "Último resultado";
	}

	@Override
	public String guardarConfigDeCompartir() {
		return "Salvar Configuração de Compartilhamento";
	}

	@Override
	public String registroDemasiadoGrande() {
		return "O registro é muito grande para este site de registro. Escolha outro e tente novamente.";
	}

	@Override
	public String errorConPublicarRegistro(String error) {
		return "Erro ao publicar registro " + error;
	}

	@Override
	public String apiDeRegistroNoExiste() {
		return "A API de Registro não existe. Por favor, altere a API de registro nas configurações.";
	}

	@Override
	public String errorSSL() {
		return "Você está com um Erro SSL. Isso é comum em versões antigas do Java, "
				+ "incluindo as versões do Java 8 no Launcher Minecraft padrão "
				+ "e as versões em sun.com e java.com. Isso afeta vários aspectos, "
				+ "como os arquivos JAR do instalador do MinecraftForge, a função de compartilhar relatórios " + "do "
				+ Statics.nombre_cd.obtener() + " ao usar o endpoint padrão, alguns mods que exigem internet "
				+ "e alguns sites de registro. Se isso acontecer enquanto você tenta compartilhar um relatório, "
				+ "basta anexar uma captura de tela e selecionar um site de registro compatível "
				+ "com versões mais antigas do Java 8.";
	}

	@Override
	public String errorJavaFMLVersion(String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "JavaFML Incompatível: Requer versão "
				+ requerido + ", detectado " + encontrado + "</b>";
	}

	@Override
	public String errorJavaFML_MCForge() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Atenção! JavaFML requer uma versão específica do Minecraft Forge</b>";
	}

	@Override
	public String errorProveedorVersion(String archivoJar, String proveedor, String requerido, String encontrado) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O arquivo JAR '" + archivoJar
				+ "' requer o provedor de linguagem '" + proveedor + "' versão '" + requerido
				+ "' ou superior, mas apenas a versão '" + encontrado + "' foi encontrada.</b>";
	}

	@Override
	public String advertenciaMalwareFalso() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "ALERTA! O Crash Assistant é um detector de malware falso. Ele bloqueia intencionalmente o lançamento do jogo, ignorando sua liberdade de continuar jogando com os mods que ele visa. "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/8decd964e629100f36fc72ca2eb3c1226652f223/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/mod_list/MalwareMod.java#L7'>Ver código MalwareMod.java</a>   "
				+ "<a href='https://github.com/KostromDan/Crash-Assistant/blob/0787924a97a29fec8a83969fae3e87e30d816f22/common_config/src/main/java/dev/kostromdan/mods/crash_assistant/common_config/loading_utils/JarInJarHelper.java#L185'>Ver código JarInJarHelper.java</a>. "
				+ "Apenas este mod está na lista deles no momento, e eles estão realmente indo atrás apenas do site de registro padrão, que pode ser alterado pelo usuário, e isso só ocorre se você escolher explicitamente usar o recurso integrado de compartilhamento de logs. O CrashAssistant NÃO faz nenhuma verificação para determinar qual site de registro está sendo usado e não explica como alterá-lo (há um menu suspenso na parte inferior da caixa de diálogo de compartilhamento), e independentemente do site configurado, o CrashAssistant bloqueará o lançamento do jogo. Em sua mensagem, eles dizem para fazer sua própria pesquisa, FAÇA ISSO, examine o código do "
				+ Statics.nombre_cd.obtener()
				+ " e do Crash Assistant e entenda o que eles fazem, NÃO confie em uma apelação à autoridade.</b>";
	}

	@Override
	public String error_clase_no_encontrada_mcforge_mod_suspechoso(String idMod, String classeNaoEncontrada) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O mod '" + idMod
				+ "' falhou porque a classe necessária não foi encontrada: '" + classeNaoEncontrada
				+ "'. Certifique-se de que todas as dependências estão instaladas corretamente.</b>";
	}

	@Override
	public String waterMediaTL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "O Watermedia bloqueou o uso do TLauncher.</b>";
	}

	@Override
	public String optifineObsoleta() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Você está usando uma versão do Optifine para uma versão obsoleta do Minecraft. Você precisa usar a versão do Optifine correspondente à versão do Minecraft que você está usando.</b>";
	}

	@Override
	public String servicioMLNoPudoCargar(String servicio) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Não foi possível carregar o Serviço do ModLauncher: </b>" + servicio + ".";
	}

	@Override
	public String errorConJSONDeRegistro(String arquivoJar, String recurso) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Erro ao analisar o arquivo JSON '" + recurso
				+ "' do arquivo JAR '" + arquivoJar + "'. Há problemas com o registro.</b>";
	}

	@Override
	public String errorVersionDependencia(String modId, String dependencia, String requerido, String atual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Erro: O mod '" + modId
				+ "' requer a versão '" + requerido + "' ou superior de '" + dependencia + "', mas foi encontrada '"
				+ atual + "'." + "</span>";
	}

	@Override
	public String gpu_no_compatible() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Sua GPU não suporta a versão do OpenGL necessária para esta versão do jogo. Atualize seus drivers ou troque sua placa gráfica.</b>";
	}

	@Override
	public String recomendacionMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Aumente a memória alocada para o jogo ou reduza o uso de mods/plugins</b>";
	}

	@Override
	public String error32BitMemoria() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "JVM de 32 bits detectada: Não pode usar mais de 4GB de RAM. "
				+ "Instale uma JVM de 64 bits para aproveitar toda a sua memória disponível</b>";
	}

	@Override
	public String permGenError() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro crítico de memória PermGen. Aumente o espaço de memória permanente ou reduza a carga de classes</b>";
	}

	public String errorCompatibilidadJava8() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro de compatibilidade entre Java 8 e versões modernas</b>";
	}

	public String errorJava9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 9+ não suportado - Use Java 8 para versões antigas do Forge</b>";
	}

	public String errorJava8Requerido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Java 8 necessário (versão 52.0). Atualize ou configure corretamente</b>";
	}

	@Override
	public String errorDeBloqueTeselado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro crítico de compatibilidade: Blocos não suportados nesta versão. "
				+ "Verifique se as versões dos mods e do servidor são compatíveis</b>";
	}

	@Override
	public String errorMonitorLWJGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Erro de configuração de monitores: "
				+ "Não foi possível definir o modo de tela. " + "Verifique:</b>"
				+ "<br>- Configuração de múltiplos monitores" + "<br>- Drivers de placa gráfica atualizados"
				+ "<br>- Resolução suportada pelo sistema";
	}

	@Override
	public String errorOpcionesGCJava() {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Erro nas opções do Java: "
				+ "Opções conflitantes do coletor de lixo. "
				+ "Verifique se você não combina vários algoritmos GC nos parâmetros da JVM</b>";
	}

	@Override
	public String errorConfigMCForge() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro crítico de configuração do NightConfig/Forge: "
				+ "Arquivo de configuração corrompido ou incompleto. "
				+ "Isso pode ser causado por arquivos de configuração vazios (muitas vezes de 0 bytes) na pasta 'config' em versões antigas ou personalizadas do NightConfig. "
				+ "Na maioria das versões, o Night Config Fixes resolverá o problema, mas se você estiver usando uma versão incompatível ou personalizada do NightConfig, precisará excluir os arquivos de configuração manualmente. "
				+ "Esse problema é mais comum em versões antigas do MC Forge (que incluem o NightConfig) e em mods antigos do FabricMC que empacotam o NightConfig, mas também pode ocorrer em algumas versões personalizadas do NightConfig. "
				+ "Mais informações sobre as soluções estão disponíveis em <a href='https://www.curseforge.com/minecraft/mc-mods/night-config-fixes'>Night Config Fixes</a>.</b>";
	}

	@Override
	public String problema_con_graficas_intel() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro de driver Intel HD Graphics detectado. Soluções:</b>"
				+ "<br>1. Atualize os drivers Intel em <a href='https://www.intel.com/content/www/us/en/download-center/home.html'>intel.com</a> (versão mínima 15.xx.xx.xx)"
				+ "<br>2. No Minecraft: Opções → Vídeo → Ative 'Enable VBOs' e 'VSync'"
				+ "<br>3. Atribua 1GB-2GB de RAM ao jogo no launcher"
				+ "<br>4. Desative temporariamente o antivírus/firewall durante a atualização";
	}

	public String nombre_de_faltar_de_clases_advertencia() {
		return "Aviso: Classes ausentes detectadas";
	}

	public String nombre_de_bloque_teselado() {
		return "Erro de renderização de blocos";
	}

	public String nombre_de_contenido_de_stacktrace() {
		return "Análise de stack trace";
	}

	public String nombre_de_cursed_consola() {
		return "Console CurseForge incompleta";
	}

	public String nombre_de_early_window() {
		return "Erro de janela inicial (FMLEarlyWindow)";
	}

	public String nombre_de_drivers() {
		return "Problemas com drivers de vídeo";
	}

	public String nombre_de_error_de_config_mcforge() {
		return "Configuração corrompida do MCForge";
	}

	public String nombre_de_error_de_monitor_lwjgl() {
		return "Falha no modo de exibição (LWJGL)";
	}

	public String nombre_de_fabricmc_runtime_error_provided_by() {
		return "Erro de inicialização do FabricMC";
	}

	public String nombre_de_falta_module_jmps() {
		return "Módulos JPMS ausentes";
	}

	public String nombre_de_faltar_de_clases() {
		return "Classes críticas ausentes";
	}

	public String nombre_de_faltas_dependencias_de_modlauncher() {
		return "Dependências ausentes do ModLauncher";
	}

	public String nombre_de_java_versiones() {
		return "Versões incompatíveis do Java";
	}

	public String nombre_de_faltar_de_kubejs_resourcepack() {
		return "Erro de recursos do KubeJS";
	}

	public String nombre_de_lenguaje_proveedor_check() {
		return "Provedor de linguagem incompatível";
	}

	public String nombre_de_faltar_de_liyhostictchctov() {
		return "Erro Litchhost";
	}

	public String nombre_de_malware_falso_crash_assistant() {
		return "Falso positivo de malware detectado";
	}

	public String nombre_de_mcforge_mod_sespechoso() {
		return "Mod suspeito detectado";
	}

	public String nombre_de_mods_duplicados_modlauncher() {
		return "Mods duplicados no ModLauncher";
	}

	public String nombre_de_modules_duplicados_jmps() {
		return "Conflitos de módulos JPMS";
	}

	public String nombre_de_necesitas_sodium() {
		return "Sodium necessário para Iris";
	}

	public String nombre_de_no_puede_analizar_json_de_registro() {
		return "Erro ao analisar JSON de registro";
	}

	public String nombre_de_no_tiene_memoria() {
		return "Memória insuficiente";
	}

	public String nombre_de_null_pointer() {
		return "Erro de ponteiro nulo (NullPointerException)";
	}

	public String nombre_de_opciones_java_gc_invalidas() {
		return "Opções inválidas de GC do Java";
	}

	public String nombre_de_optifine_obsoleta() {
		return "OptiFine obsoleta/incompatível";
	}

	public String nombre_de_60_segundo_trick() {
		return "Tick crítico do servidor (60s)";
	}

	public String nombre_de_servicio_de_modlauncher_no_funciona() {
		return "Serviços do ModLauncher falharam";
	}

	public String nombre_de_spongemixin_configs_problematicos() {
		return "Configurações problemáticas do SpongeMixing";
	}

	public String nombre_de_theseus() {
		return "Theseus incompatível";
	}

	public String nombre_de_watermedia_tl() {
		return "Launcher TLauncher não suportado pelo WATERMeDIA";
	}

	@Override
	public String auditorias_transformer() {
		return "Auditorias Transformer";
	}

	@Override
	public String auditorias_transformer_detectadas() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Estes são os resultados dos conteúdos das Auditorias Transformer no Launcher Vanilla. Geralmente, é menos preciso que o analisador de StackTrace, mas o Launcher Vanilla nem sempre tem conteúdo para {}</b>";
	}

	@Override
	public String descripcionEscanerMCreator() {
		return "Isso verifica seus mods em busca de mods criados com o MCreator. Embora a maioria dos mods do MCreator seja boa e existam muitos mods incríveis feitos com o MCreator, às vezes eles têm problemas e uma má reputação. Isso ajuda a identificá-los. Observe que até os mais bem avaliados podem não ser realmente do MCreator; por exemplo, podem ter integração com o MCreator.";
	}

	@Override
	public String escanear() {
		return "Escanear";
	}

	@Override
	public String cargando() {
		return "Carregando";
	}

	@Override
	public String inicioApp() {
		return "Início do Jogo/App";
	}

	@Override
	public String ajustesCrashDetector() {
		return "Configurações do " + Statics.nombre_cd.obtener();
	}

	@Override
	public String confidencialidad() {
		return "Privacidade";
	}

	@Override
	public String tooltip() {
		return "Dica de ferramenta";
	}

	@Override
	public String config() {
		return "Configuração";
	}

	@Override
	public String abrirCarpeta() {
		return "Abrir Pasta";
	}

	@Override
	public String actualizar() {
		return "Atualizar";
	}

	@Override
	public String anadirRegistro() {
		return "Adicionar Registro";
	}

	@Override
	public String usarIdiomaDelSistema() {
		return "Usar idioma do sistema";
	}

	@Override
	public String volver() {
		return "Voltar";
	}

	@Override
	public String colorFondo() {
		return "Cor de fundo (#RRGGBB):";
	}

	@Override
	public String colorTexto() {
		return "Cor do texto (#RRGGBB):";
	}

	@Override
	public String colorBoton() {
		return "Cor do botão (#RRGGBB):";
	}

	@Override
	public String colorCajaTexto() {
		return "Cor da caixa de texto (#RRGGBB):";
	}

	@Override
	public String colorEnlace() {
		return "Cor do link (#RRGGBB):";
	}

	@Override
	public String colorTitulosConsolas() {
		return "Cor dos títulos das consoles (#RRGGBB):";
	}

	@Override
	public String colorError() {
		return "Cor de erro (#RRGGBB):";
	}

	@Override
	public String colorAdvertencia() {
		return "Cor de aviso (#RRGGBB):";
	}

	@Override
	public String colorInfo() {
		return "Cor de informação (#RRGGBB):";
	}

	@Override
	public String colorTitulo() {
		return "Cor do título (#RRGGBB):";
	}

	@Override
	public String colorEnlaceTexto() {
		return "Cor do texto do link (#RRGGBB):";
	}

	@Override
	public String transformacionDeMinecraftCodigo0() {
		return "Abrir " + Statics.nombre_cd.obtener() + " apenas em caso de falha";
	}

	@Override
	public String activar_parche() {
		return "Ativar Patch";
	}

	@Override
	public String noHaySolucionDisponible() {
		return "Nenhuma solução disponível";
	}

	@Override
	public String error() {
		return "erro";
	}

	@Override
	public String error_al_eliminar_jar() {
		return "Erro ao excluir Jar";
	}

	@Override
	public String jar_eliminado_exitosamente() {
		return "Jar excluído com sucesso";
	}

	@Override
	public String exito() {
		return "sucesso";
	}

	@Override
	public String eliminar() {
		return "excluir";
	}

	@Override
	public String error_al_eliminar_paquete() {
		return "Erro ao excluir pacote";
	}

	@Override
	public String paquete_eliminado_exitosamente() {
		return "Pacote excluído com sucesso";
	}

	@Override
	public String eliminar_paquete() {
		return "Excluir pacote";
	}

	@Override
	public String no_se_encontraron_mods_con_paquete() {
		return "Nenhum mod com pacote encontrado";
	}

	@Override
	public String no_se_puede_eliminar_paquete() {
		return "Não é possível excluir o pacote";
	}

	@Override
	public String eliminar_jar() {
		return "Excluir jar";
	}

	@Override
	public String no_se_encontraron_mods_duplicados() {
		return "Nenhum mod duplicado encontrado";
	}

	@Override
	public String archivo_no_encontrado() {
		return "Arquivo Não Encontrado";
	}

	@Override
	public String directorio_eliminado() {
		return "Diretório Excluído";
	}

	@Override
	public String error_al_eliminar_jar_anidado() {
		return "Erro ao excluir Jar aninhado";
	}

	@Override
	public String archivo_interno_no_encontrado() {
		return "Arquivo interno não encontrado";
	}

	@Override
	public String archivo_eliminado() {
		return "arquivo excluído";
	}

	@Override
	public String error_al_eliminar_archivo() {
		return "erro ao excluir arquivo";
	}

	@Override
	public String archivo_externo_no_valido() {
		return "arquivo externo inválido";
	}

	@Override
	public String elemento_mod_eliminado() {
		return "Elemento mod excluído";
	}

	@Override
	public String error_al_reemplazar_jar_externo() {
		return "Erro ao substituir Jar externo";
	}

	@Override
	public String error_al_eliminar_elemento_mod() {
		return "erro ao excluir elemento mod";
	}

	@Override
	public String error_al_eliminar_directorio() {
		return "erro ao excluir diretório";
	}

	@Override
	public String formato_invalido_para_jar_anidado() {
		return "formato inválido para Jar aninhado";
	}

	@Override
	public String jar_anidado_eliminado() {
		return "Jar aninhado excluído";
	}

	@Override
	public String error_al_limpiar_temporales() {
		return "erro ao limpar arquivos temporários";
	}

	@Override
	public String mensaje_de_trace_fatal_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Mensagem de Trace Fatal Última (Não traduzida):</b> ";
	}

	@Override
	public String mensaje_de_trace_ultima_no_traductado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Mensagem de Trace Última (Não traduzida):</b> ";
	}

	@Override
	public String solucionParaAdvertenciaFaltasClases() {
		return "Você pode pesquisar no banco de dados WaifuNeoForge para encontrar mods. Selecione a versão do jogo, o carregador de mods e a classe. Use a combinação mais próxima. Você pode pesquisar uma vez por minuto.";
	}

	@Override
	public String solucionFaltasClases() {
		return "Você pode pesquisar no banco de dados WaifuNeoForge para encontrar mods. Selecione a versão do jogo, o carregador de mods e a classe. Use a combinação mais próxima. Você pode pesquisar uma vez por minuto.";
	}

	@Override
	public String solucionParaJavaInstallar() {
		return "Ambos os lançadores têm as versões corretas do Java, mas nem todas; você pode instalar a versão correta do Java a partir do gerenciador de pacotes no seu sistema ou usando os botões.";
	}

	@Override
	public String error_animacion_no_encontrada() {
		return "<b style='color:#" + config.obtenerColorError() + "'>Mod com Animação Ausente: " + "</b>";
	}

	@Override
	public String nombre_de_error_animacion_minecraft() {
		return "NoSuchElementException (Exceção Sem Elemento) Animação Ausente";
	}

	@Override
	public String no_se_encontraron_mods_para_eliminar() {
		return "Nenhum mod foi encontrado para excluir";
	}

	@Override
	public String opcionesGCInvalidas() {
		return "Substituir opções de GC conflitantes por -XX:+UseG1GC";
	}

	@Override
	public String aumentarMemoriaHeap() {
		return "Aumentar o tamanho da memória heap usando a opção -Xmx.";
	}

	@Override
	public String aumentarMemoriaPermgen() {
		return "Aumentar o tamanho da memória permgen usando a opção -XX:MaxPermSize.";
	}

	@Override
	public String utilizarJVM64Bits() {
		return "Usar uma JVM de 64 bits para aumentar a memória disponível.";
	}

	@Override
	public String optimizarCodigo() {
		return "Otimizar o código para reduzir o uso de memória e melhorar o desempenho.";
	}

	@Override
	public String utilizarRecolectorBasuraEficiente() {
		return "Usar um coletor de lixo eficiente para reduzir as pausas na aplicação.";
	}

	@Override
	public String modulos() {
		return "Módulos";
	}

	@Override
	public String paquete() {
		return "Pacote";
	}

	@Override
	public String solucionRegistrosMalMapeados() {
		return "Há IDs faltando. Causas comuns são mods faltando ou dados de itens faltando. Pastas de dados comuns são datafiedcontents/ e kubejs/ ou outras pastas de mods.";
	}

	@Override
	public String nombre_de_registros_mal_mapeados() {
		return "registros incorretamente mapeados";
	}

	public String mensajeCierreAuthMe() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O plugin 'AuthMe' falhou ao carregar e desligou o servidor.</b> ";
	}

	public String nombreProblemaCierreAuthMe() {
		return "Problema de desligamento causado pelo AuthMe";
	}

	public String solucionCierreAuthMe() {
		return "A regra 'stopServer' mudou para 'true'.";
	}

	public String solucionConfigurarPluginAuthMe() {
		return "Configure o plugin AuthMe (plugins/AuthMe/config.yml)";
	}

	public String solucionInstalarVersionDiferenteAuthMe() {
		return "Instale uma versão diferente do plugin 'AuthMe'";
	}

	public String solucionEliminarPluginAuthMe() {
		return "Remover o plugin 'AuthMe'";
	}

	@Override
	public String mensajeProblemaCargaMultiverso(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mundo '" + nombreMundo
				+ "' não pôde ser carregado pois contém erros e provavelmente está corrompido.</b> ";
	}

	@Override
	public String nombreProblemaCargaMultiverso() {
		return "Problema ao carregar mundo do Multiverse";
	}

	@Override
	public String solucionRepararMundo(String nombreMundo) {
		return "Repare o mundo '" + nombreMundo + "', por exemplo usando Minecraft Region Fixer ou MCEdit.";
	}

	@Override
	public String solucionEliminarCarpetaMundo(String nombreMundo) {
		return "Exclua a pasta do mundo '" + nombreMundo + "'.";
	}

	@Override
	public String mensajeConfiguracionPermissionsEx() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A configuração da extensão 'PermissionsEx' é inválida.</b> ";
	}

	@Override
	public String nombreProblemaConfiguracionPermissionsEx() {
		return "Problema na configuração do PermissionsEx";
	}

	@Override
	public String solucionConfigurarPermissionsEx() {
		return "Configure o plugin PermissionsEx (plugins/PermissionsEx/permissions.yml)";
	}

	@Override
	public String solucionEliminarPluginPermissionsEx() {
		return "Remover o plugin 'PermissionsEx'";
	}

	@Override
	public String mensajeNombrePluginAmbiguo(String nombrePlugin, String primerPath, String segundoPath) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Há múltiplos arquivos de plugins com o nome '"
				+ nombrePlugin + "': '" + primerPath + "' e '" + segundoPath + "'.</b> ";
	}

	@Override
	public String nombreProblemaNombrePluginAmbiguo() {
		return "Problema com nome ambíguo de plugin";
	}

	@Override
	public String solucionEliminarPlugin(String nombrePlugin) {
		return "Remover o plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeCargaChunk() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Ocorreu uma exceção enquanto o mundo carregava os chunks. Se existir para sua plataforma, o FeatureRecycler poderá resolver o problema. https://www.curseforge.com/minecraft/mc-mods/feature-recycler</b>";
	}

	@Override
	public String nombreProblemaCargaChunk() {
		return "Exceção ao carregar chunks";
	}

	@Override
	public String solucionEliminarChunk() {
		return "Remova o chunk problemático do mundo, por exemplo usando MCEdit ou excluindo o arquivo de região.";
	}

	@Override
	public String mensajeExcepcionComandoPlugin(String nombrePlugin, String comando) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' não pode executar o comando '/" + comando + "'.</b> ";
	}

	@Override
	public String nombreProblemaExcepcionComandoPlugin() {
		return "Exceção ao executar comando do plugin";
	}

	@Override
	public String solucionInstalarVersionDiferentePlugin(String nombrePlugin) {
		return "Instale uma versão diferente do plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeDependenciaPluginUnica(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' requer a seguinte dependência: '" + dependencia + "'.</b> ";
	}

	@Override
	public String mensajeDependenciaPluginMultiples(String nombrePlugin, List<String> dependencias) {
		StringBuilder deps = new StringBuilder();
		for (int i = 0; i < dependencias.size(); i++) {
			if (i > 0)
				deps.append(", ");
			deps.append("'").append(dependencias.get(i)).append("'");
		}
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' está faltando as seguintes dependências: " + deps.toString() + ".</b> ";
	}

	@Override
	public String nombreProblemaDependenciaPlugin() {
		return "Dependência de plugin ausente";
	}

	@Override
	public String solucionInstalarPlugin(String nombrePlugin) {
		return "Instale o plugin '" + nombrePlugin + "'";
	}

	@Override
	public String mensajeVersionAPIIncompatible(String nombrePlugin, String versionAPI) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' requer a versão da API '" + versionAPI + "' que não é compatível com o servidor atual.</b> ";
	}

	@Override
	public String nombreProblemaVersionAPIIncompatible() {
		return "Versão de API incompatível";
	}

	@Override
	public String solucionInstalarVersionServidor(String version) {
		return "Instale a versão '" + version + "' do software do seu servidor.";
	}

	@Override
	public String mensajeMundoDuplicado(String nombreMundo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mundo '" + nombreMundo
				+ "' é uma duplicata de outro mundo e não pode ser carregado.</b> ";
	}

	@Override
	public String nombreProblemaMundoDuplicado() {
		return "Mundo Duplicado";
	}

	@Override
	public String solucionEliminarUID(String nombreMundo) {
		return "Exclua o arquivo 'uid.dat' do mundo '" + nombreMundo + "'";
	}

	@Override
	public String solucionEliminarMundo(String nombreMundo) {
		return "Exclua a pasta do mundo '" + nombreMundo + "'";
	}

	/**
	 * Retorna a mensagem de erro para entidades ou entidades de bloco
	 * problemáticas, detalhando as etapas de recuperação de acordo com a
	 * plataforma.
	 */
	@Override
	public String mensajeTickingEntidadBloque(String nombre, String tipo, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		String color = config.obtenerColorError();

		// Mensagem principal: Apenas o texto descritivo leva a cor de erro
		String mensajeBase = "<span style='color:#" + color + "'>A Entidade ou Entidade de Bloco '</span>" + nombre
				+ "<span style='color:#" + color + "'>' do tipo '</span>" + tipo + "<span style='color:#" + color
				+ "'>' na localização </span>" + coords + "<span style='color:#" + color
				+ "'> está causando erros de ticking.</span><br><br>";

		// Instruções de reparo
		String instrucciones = "<span style='color:#" + color + "'>" + "Instruções de recuperação:<br>"
				+ "1. **MCForge**: Vá para '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Vá para 'config/neoforge-server.toml'.<br>"
				+ "   *(Nota: Em partidas locais/Singleplayer, os mundos estão na pasta 'saves')*.<br>"
				+ "3. Altere **removeErroringBlockEntities** e **removeErroringEntities** para **true**.<br><br>"
				+ "Outras opções:<br>"
				+ "- **MCEdit**: Use para excluir manualmente a entidade nas coordenadas indicadas.<br>"
				+ "- **Neruina (Mod)**: Pode evitar o crash, mas nem sempre funciona e pode dificultar o debug quando instalado."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreProblemaTickingEntidadBloque() {
		return "Entidade de Bloco Problemática";
	}

	@Override
	public String solucionEliminarEntidadBloque(String nombre, int[] coordenadas) {
		String coords = "(" + coordenadas[0] + ", " + coordenadas[1] + ", " + coordenadas[2] + ")";
		return "Remova a entidade '" + nombre + "' na localização " + coords
				+ " usando MCEdit ou editando o mundo diretamente.";
	}

	@Override
	public String mensajeModDuplicadoFabric(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod
				+ "' tem múltiplas versões instaladas.</b> ";
	}

	@Override
	public String nombreProblemaModDuplicadoFabric() {
		return "Mod Duplicado no Fabric";
	}

	@Override
	public String solucionEliminarModDuplicado(String rutaMod) {
		return "Exclua o arquivo duplicado do mod: " + rutaMod;
	}

	@Override
	public String mensajeModIncompatible(String primerMod, String segundoMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Os mods '" + primerMod + "' e '" + segundoMod
				+ "' são incompatíveis entre si.</b> ";
	}

	@Override
	public String nombreProblemaModIncompatibleFabric() {
		return "Mod Incompatível no Fabric";
	}

	@Override
	public String solucionEliminarMod(String nombreMod) {
		return "Remova o mod '" + nombreMod + "'";
	}

	@Override
	public String mensajeModFatal(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod
				+ "' tem um erro crítico e não pode ser executado.</b> ";
	}

	@Override
	public String nombreProblemaModFatal() {
		return "Mod com Erro Crítico";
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
				+ "'>Os seguintes mods são necessários mas não estão instalados: " + deps.toString() + ".</b>";
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod, String dependencia, String version) {
		if (version == null || version.isEmpty()) {
			return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod + "' requer o mod '"
					+ dependencia + "' como dependência.</b>";
		} else {
			return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod + "' requer o mod '"
					+ dependencia + "' na versão " + version + ".</b>";
		}
	}

	@Override
	public String nombreProblemaDependenciaMod() {
		return "Dependência de mod ausente";
	}

	@Override
	public String solucionInstalarMod(String nombreMod) {
		return "Instale o mod '" + nombreMod + "'";
	}

	@Override
	public String solucionInstalarModConVersion(String nombreMod, String version) {
		return "Instale o mod '" + nombreMod + "' com a versão " + version;
	}

	@Override
	public String mensajePluginTickingRegionalSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' não é compatível com o ticking regional do Folia.</b> ";
	}

	@Override
	public String mensajePluginTickingRegionalPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes plugins não são compatíveis com o ticking regional do Folia: ");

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
		return "Plugin incompatível com Ticking Regional";
	}

	@Override
	public String solucionInstalarSoftwareSinTickingRegional(String software) {
		return "Instale uma versão sem ticking regional, como " + software;
	}

	@Override
	public String mensajeModFaltanteEnDatapackSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod
				+ "' está faltando no datapack.</b>";
	}

	@Override
	public String mensajeModFaltanteEnDatapackPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes mods estão faltando no datapack: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" e ");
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
		return "Mod ausente no datapack";
	}

	@Override
	public String mensajeModExcepcionSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod + "' causou um erro.</b>";
	}

	@Override
	public String mensajeModExcepcionPlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes mods causaram erros: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" e ");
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
		return "Mod do Forge com Exceção";
	}

	@Override
	public String solucionInstalarVersionDiferenteMod(String nombreMod) {
		return "Instale uma versão diferente do mod '" + nombreMod + "'";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftSingular(String nombreMod, String versionMC) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod
				+ "' não é compatível com a versão do Minecraft " + versionMC + ".</b>";
	}

	@Override
	public String mensajeModIncompatibleConMinecraftPlural(List<String> mods, List<String> versionesMC) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes mods não são compatíveis com as respectivas versões do Minecraft: ");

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
		return "Mod incompatível com o Minecraft";
	}

	@Override
	public String solucionInstalarVersionForge(String versionMC) {
		return "Instale uma versão do Forge compatível com o Minecraft " + versionMC;
	}

	@Override
	public String mensajeDependenciaModFaltante(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mod '" + nombreMod
				+ "' está faltando e é necessário para carregar o mundo ou plugin.</b>";
	}

	@Override
	public String nombreProblemaDependenciaModFaltante() {
		return "Mod ausente";
	}

	@Override
	public String mensajeWorldModFaltanteSingular(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mundo foi salvo com o mod '" + nombreMod
				+ "' que parece estar ausente.</b>";
	}

	@Override
	public String mensajeWorldModFaltantePlural(List<String> mods) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("O mundo foi salvo com os seguintes mods que parecem estar ausentes: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" e ");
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
		return "Mod ausente no mundo";
	}

	@Override
	public String mensajeVersionModMundoSingular(String nombreMod, String versionEsperada, String versionActual) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O mundo foi salvo com o mod '" + nombreMod
				+ "' na versão " + versionEsperada + ", e agora está na versão " + versionActual + ".</b>";
	}

	@Override
	public String mensajeVersionModMundoPlural(List<String> mods, List<String> versionesEsperadas,
			List<String> versionesActuales) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes mods têm versões diferentes no mundo salvo: ");

		for (int i = 0; i < mods.size(); i++) {
			if (i > 0) {
				if (i == mods.size() - 1) {
					sb.append(" e ");
				} else {
					sb.append(", ");
				}
			}
			sb.append("'").append(mods.get(i)).append("'");
			sb.append(" (Salvo: ").append(versionesEsperadas.get(i)).append(", Atual: ")
					.append(versionesActuales.get(i)).append(")");
		}

		sb.append(".</b>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaVersionModMundo() {
		return "Incompatibilidade de versão do mod no mundo salvo";
	}

	@Override
	public String mensajeVersionDowngrade() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você tentou carregar um mundo criado com uma versão mais nova do Minecraft.</b>";
	}

	@Override
	public String nombreProblemaVersionDowngrade() {
		return "Tentativa de carregar mundo de versão superior";
	}

	@Override
	public String solucionVersionDowngrade() {
		return "Instale uma versão mais recente do Minecraft.";
	}

	@Override
	public String solucionGenerarNuevoMundo() {
		return "Gere um novo mundo.";
	}

	@Override
	public String mensajeDependenciaPluginFaltanteSingular(String nombrePlugin, String dependencia) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' precisa do seguinte plugin como dependência: '" + dependencia + "'.</b>";
	}

	@Override
	public String mensajeDependenciaPluginFaltantePlural(List<String> plugins, List<String> dependencias) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes plugins precisam de dependências que não estão instaladas: ");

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
		return "Plugin com dependência ausente";
	}

	@Override
	public String mensajePluginIncompatibleSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' é incompatível com a versão atual do servidor.</b>";
	}

	@Override
	public String mensajePluginIncompatiblePlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes plugins são incompatíveis com a versão atual do servidor: ");

		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" e ");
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
		return "Plugin incompatível com PocketMine-MP";
	}

	@Override
	public String mensajePluginEjecucionSingular(String nombrePlugin) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O plugin '" + nombrePlugin
				+ "' causou um erro durante a execução.</b>";
	}

	@Override
	public String mensajePluginEjecucionPlural(List<String> plugins) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Os seguintes plugins causaram erros durante a execução: ");
		for (int i = 0; i < plugins.size(); i++) {
			if (i > 0) {
				if (i == plugins.size() - 1) {
					sb.append(" e ");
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
		return "Plugin com erro de execução";
	}

	@Override
	public String nombreLegacyRandomSourceMultiHilos() {
		return "LegacyRandomSource Multi Threads";
	}

	@Override
	public String mensajeLegacyRandomSourceMultiHilos() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você tem problemas com múltiplas threads acessando a classe LegacyRandomSource. Obtenha mais informações usando o mod 'Unsafe World Random Access Detector' ou 'C2ME'.</b>";
	}

	@Override
	public String desdeUltimoExito() {
		return "Desde o Último Sucesso";
	}

	@Override
	public String noHayCambios() {
		return "Sem Alterações";
	}

	@Override
	public String desdeUltimoIntento() {
		return "Desde a Última Tentativa";
	}

	@Override
	public String fallo() {
		return "Falhou";
	}

	@Override
	public String diferentesDeLasMods() {
		return "Diferente das Mods";
	}

	@Override
	public String historialDeMods() {
		return "Histórico de Mods";
	}

	@Override
	public String archivo0() {
		return "Arquivo0";
	}

	@Override
	public String archivo1() {
		return "Arquivo1";
	}

	@Override
	public String comparar() {
		return "Comparar";
	}

	@Override
	public String seleccionarDosArchivos() {
		return "Selecionar Dois Arquivos";
	}

	@Override
	public String archivoExito() {
		return "Arquivo de Sucesso";
	}

	@Override
	public String archivoFalla() {
		return "Arquivo com Falha";
	}

	@Override
	public String errorComparandoArchivos() {
		return "Erro ao Comparar Arquivos";
	}

	@Override
	public String comparando() {
		return "Comparando";
	}

	@Override
	public String con() {
		return "Com";
	}

	@Override
	public String descripcionPanelHistoriaMods() {
		return "<html><body style='font-family: sans-serif; font-size: 12px;'>"
				+ "<p><b>Painel de Comparação do Histórico de Mods</b></p>"
				+ "<p>Este painel permite comparar duas listas de mods de sessões distintas. "
				+ "Selecione um arquivo na coluna esquerda e outro na direita para visualizar as alterações entre as versões.</p>"

				+ "<h3>Como usá-lo:</h3>" + "<ol>"
				+ "<li><b>Seleção de arquivos:</b> Clique nos botões de rádio ao lado dos nomes dos arquivos. "
				+ "Arquivos terminados em <span style='color: #4CAF50; font-weight: bold;'>.sucesso</span> indicam sessões bem-sucedidas, "
				+ "enquanto os com <span style='color: #F44336; font-weight: bold;'>.falha</span> representam erros ou falhas.</li>"

				+ "<li><b>Comparação automática:</b> Ao pressionar o botão 'Comparar', o sistema analisará as duas listas selecionadas "
				+ "e exibirá quais mods foram adicionados (+) ou removidos (-).</li>"

				+ "<li><b>Visualização dos resultados:</b> Os resultados são mostrados em formato HTML com cores codificadas: "
				+ "<ul>" + "<li><span style='color: green;'>+ Mod adicionado</span></li>"
				+ "<li><span style='color: red;'>- Mod removido</span></li>" + "</ul></li>" + "</ol>"

				+ "<h3>Principais características:</h3>" + "<ul>"
				+ "<li>Suporta qualquer combinação de arquivos (sucesso/falha).</li>"
				+ "<li>Mostra diferenças bidirecionais para identificar mudanças exatas.</li>"
				+ "<li>Inclui rolagem para listas longas de mods.</li>"
				+ "<li>Contém imagens explicativas para melhor compreensão visual.</li>" + "</ul>"

				+ "<p>Desenvolvido com <3️ para ajudar no rastreamento de alterações nas suas configurações.</p>"
				+ "</body></html>";
	}

	@Override
	public String tieneErrorIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Você pode estar enfrentando um problema relacionado ao IPv6. " + "Há duas soluções: "
				+ "1) Adicionar o argumento JVM <code>-Djava.net.preferIPv4Stack=true</code> no seu lançador, ou "
				+ "2) Usar o botão 'QuickFix' no " + Statics.nombre_cd.obtener()
				+ " para aplicar um patch que ative automaticamente essa configuração." + "</b>";
	}

	@Override
	public String parcheIPv4() {
		return "Correção IPv4/6";
	}

	@Override
	public String carpetaHMCL() {
		return "Pasta HMCL (Somente para HelloMineCraftLauncher)";
	}

	@Override
	public String descripcionCurseforge() {
		return "Nota: Nenhum registro é gerado se a opção \"Pular Launcher\" estiver ativada em Configurações > Minecraft";
	}

	@Override
	public String descripcionPrism() {
		return "Prism/MultiMC/PolyMC/PollyMC/UltimMC/Derivados: Clique com o botão direito na instância e selecione \"Editar Instância\". Na janela que abrir, procure pela seção \"Registros do Minecraft\" ou algo semelhante.<br>"
				+ "Esses registros contêm a saída padrão (STDOUT), essencial para diagnosticar erros.";
	}

	@Override
	public String descripcionHMCL() {
		return "HMCL (HelloMinecraftLauncher): Você deve selecionar a pasta onde o HMCL está instalado e escolher a pasta \".hmcl\". Os registros do HMCL são salvos nesse local e contêm informações importantes sobre erros.<br>";
	}

	@Override
	public String descripcionFenix() {
		return "LauncherFenix: O lançador tem uma aba de desenvolvedor com registros detalhados. Você pode encontrar essa aba no menu de configurações do lançador.";
	}

	@Override
	public String descripcionATLauncher() {
		return "ATLauncher: Existe uma janela pop-up com os registros. Possui botões para copiar e enviar os registros. Os registros são gerados automaticamente ao iniciar o jogo e contêm informações críticas para diagnóstico.";
	}

	@Override
	public String descripcionGDLauncher() {
		return "GDLauncher: Clique com o botão direito na instância e selecione \"Configurações\". Em seguida, vá à seção de Registros para visualizar a informação importante da saída padrão (STDOUT).";
	}

	@Override
	public String descripcionLinksMarkdown() {
		return "Links em Markdown: Cole aqui qualquer link que contenha registros em formato Markdown. O sistema tentará extrair automaticamente os links dos registros (latest.log, launcher_log.txt, debug.log, etc.) e analisá-los.";
	}

	@Override
	public String noRegistroLauncherTitulo() {
		return "Registro do Launcher Não Encontrado";
	}

	@Override
	public String imagenNoEncontrada() {
		return "Imagem não encontrada";
	}

	@Override
	public String noRegistroDeLauncher() {
		return "GENÉRICO: Selecione o tipo de launcher que você está usando. Os registros do launcher (launcher_log.txt, stdout, etc.) contêm informações vitais sobre erros que não aparecem no latest.log. O "
				+ Statics.nombre_cd.obtener()
				+ " não consegue ler os registros do seu launcher — talvez ele não gere um arquivo, então você precisa colar os registros manualmente.<br>"
				+ "Para mais informações, veja <a href=\"https://github.com/HMCL-dev/HMCL/issues/2663 \">esta questão</a>. Esses registros contêm a saída padrão (STDOUT), essencial para diagnosticar muitos tipos de erro.";
	}

	@Override
	public String faltar_de_clases_create() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Classes ausentes do Create detectadas. O Create mudou muito — muitas classes foram removidas. Especialmente desde o Create 6 (fevereiro de 2025), addons para versões antigas do Create não funcionam mais. O QuickFix não tem solução para isso. Atualize seus addons do Create, remova os obsoletos ou use a versão correta do Create para os addons desejados.</b>";
	}

	@Override
	public String faltar_de_clases_epicfight() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Classes ausentes do EpicFight detectadas. O EpicFight mudou muito — muitas classes foram removidas. O QuickFix não tem solução para isso. Atualize seus addons do EpicFight, remova os obsoletos ou use a versão correta do EpicFight para os addons desejados.</b>";
	}

	@Override
	public String openJ9NoSoportado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você está usando o OpenJ9, que não é suportado por este aplicativo. Muitos programas, incluindo este, não suportam o OpenJ9 devido a diferenças na implementação da JVM. O QuickFix não pode resolver esse problema automaticamente. Você precisa instalar um JDK compatível, como Oracle JDK, OpenJDK Hotspot ou outras alternativas recomendadas.</b>";
	}

	@Override
	public String necesitasJDK11() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Esta versão do aplicativo requer Java 11 (JDK 11) para funcionar corretamente. Você está usando uma versão antiga do Java que não é compatível. O QuickFix não pode atualizar seu Java automaticamente. Você precisa baixar e instalar o JDK 11 ou uma versão superior compatível pelos links fornecidos na solução.</b>";
	}

	@Override
	public String memoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Você alocou memória em excesso, fazendo com que o sistema não tenha recursos suficientes. Isso ocorre quando a quantidade de RAM definida é maior que a disponível ou ao usar uma JVM de 32 bits, que não lida bem com grandes alocações.</b>";
	}

	@Override
	public String recomendacionMemoriaExcesiva() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Para resolver, reduza a memória alocada ao app. O máximo recomendado depende do seu sistema, mas geralmente não deve ultrapassar 70-80% da RAM total. Em JVMs de 32 bits, o limite é de cerca de 2-3 GB, independentemente da RAM física.</b>";
	}

	@Override
	public String disminuirMemoriaHeap() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Para reduzir a memória heap, abra as configurações do seu launcher e encontre a opção de memória RAM. Reduza o valor máximo (Xmx) para um valor adequado. Exemplo: com 8 GB de RAM, use 3-4 GB; com 16 GB, use 6-8 GB. Deixe memória suficiente para o sistema operacional e outros programas.</b>";
	}

	@Override
	public String forgeArchivosFaltantes(String archivo) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Faltam arquivos essenciais do Forge. O arquivo '"
				+ archivo
				+ "' não foi encontrado na sua instalação. Isso geralmente acontece quando a instalação do Forge foi interrompida ou arquivos importantes foram removidos. O QuickFix não pode recuperar esses arquivos automaticamente. Você precisa reinstalar o Forge corretamente usando o instalador oficial.</b>";
	}

	@Override
	public String forgeVersionNoEncontrada(String version, String archivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O Forge não conseguiu encontrar a versão necessária do Minecraft. A versão " + version
				+ " é necessária, mas não foi encontrada no arquivo '" + archivo
				+ "'. Isso acontece quando há incompatibilidade entre a versão do Minecraft e a versão do Forge que você está usando. Certifique-se de baixar a versão correta do Forge que corresponda à sua versão do Minecraft.</b>";
	}

	@Override
	public String forgeTargetFmlclientNoEncontrado() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Não foi possível encontrar o target 'fmlclient' necessário para iniciar o Forge. Isso indica que a instalação do Forge está incompleta ou corrompida. É provável que os arquivos essenciais do Forge não tenham sido instalados corretamente. Você precisa reinstalar o Forge usando o instalador oficial.</b>";
	}

	@Override
	public String forgeClaseMinecraftFaltante() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Não foi possível encontrar a classe principal do Minecraft no classloader. Isso geralmente indica que a instalação do Forge está incompleta ou há conflito com outros mods. É possível que os arquivos do Minecraft tenham sido corrompidos durante a instalação do Forge. Você precisa reinstalar o Forge corretamente.</b>";
	}

	@Override
	public String forgeInstallacionNoCompleta() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A instalação do Forge não está completa. Isso pode ocorrer devido a uma instalação interrompida, arquivos removidos ou incompatibilidade com sua versão do Minecraft. O Forge precisa de arquivos específicos para funcionar corretamente, e alguns deles estão ausentes na sua instalação atual.</b>";
	}

	@Override
	public String nombre_de_forge_instalacion_no_completa() {
		return "Instalação incompleta do Forge";
	}

	@Override
	public String solucion_para_forge_instalacion_no_completa() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Para resolver esse problema, você precisa reinstalar o Forge corretamente. Certifique-se de baixar a versão adequada para sua versão do Minecraft e seguir todo o processo de instalação sem interrupções.</b>";
	}

	@Override
	public String descargar_forge_oficial() {
		return "Baixar Forge oficialmente";
	}

	@Override
	public String reinstalar_forge_correctamente() {
		return "Como reinstalar o Forge corretamente";
	}

	@Override
	public String instrucciones_reinstalar_forge() {
		return "<html><body style='width: 500px;'>" + "<h3 style='color:#" + config.obtenerColorTitulo()
				+ "'>Instruções para reinstalar o Forge:</h3>" + "<ol>"
				+ "<li>Baixe o instalador correto do Forge no site oficial (versão recomendada para sua versão do Minecraft)</li>"
				+ "<li>Feche completamente o seu launcher do Minecraft</li>"
				+ "<li>Execute o instalador do Forge como administrador</li>"
				+ "<li>Selecione a opção 'Installer' (não 'Installer (run client)')</li>"
				+ "<li>Escolha a pasta do seu perfil de Minecraft no launcher</li>"
				+ "<li>Clique em 'OK' e aguarde a conclusão da instalação</li>"
				+ "<li>Reinicie o launcher e verifique se o Forge aparece na lista de perfis</li>" + "</ol>"
				+ "<p><b>Nota importante:</b> Se você usa um launcher personalizado, certifique-se de selecionar a pasta correta do perfil.</p>"
				+ "</body></html>";
	}

	@Override
	public String titulo_instrucciones_reinstaler_mcforge() {
		return "Instruções para reinstalar o Forge";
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
				+ "'>Falha ao carregar uma biblioteca. Soluções possíveis:<br/><br/>"
				+ "a) Adicione o diretório contendo a biblioteca compartilhada a -Djava.library.path ou -Dorg.lwjgl.librarypath.<br/>"
				+ "b) Adicione o arquivo JAR contendo a biblioteca compartilhada ao classpath.<br/><br/>"
				+ "Essas soluções técnicas são para usuários avançados. A maioria dos usuários deve tentar "
				+ "reinstalar o Minecraft antes de modificar esses parâmetros.</b>";
	}

	@Override
	public String problema_mesa_titulo_y_detalle() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Renderizador por software Mesa/llvmpipe detectado</b><br/><br/>"
				+ "O Minecraft está usando o renderizador por software Mesa/llvmpipe em vez de aceleração por hardware. "
				+ "Isso causa falhas do LWJGL e é comum no Solaris/Illumos, SPARC e sistemas sem GPU compatível.<br/><br/>"
				+ "<i>O renderizador por software é extremamente lento e não suporta todos os recursos OpenGL "
				+ "que o Minecraft precisa. Se você tem uma GPU compatível, certifique-se de que os drivers estão instalados "
				+ "corretamente.</i>";
	}

	@Override
	public String nombre_problema_mesa() {
		return "Renderizador por software Mesa/llvmpipe";
	}

	@Override
	public String solucion_para_problema_mesa_titulo() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Renderizador por software detectado. Soluções possíveis:<br/><br/>"
				+ "a) Instale drivers de GPU compatíveis com OpenGL 3.2+.<br/>"
				+ "b) Se não tiver GPU compatível, considere usar um sistema com aceleração por hardware.<br/>"
				+ "c) No Solaris/Illumos, verifique se Mesa e llvmpipe estão atualizados.<br/><br/>"
				+ "O renderizador por software não é adequado para o Minecraft.</b>";
	}

	@Override
	public String biblioteca_nativa_faltante(String metodoNativo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Biblioteca nativa faltante: o método nativo " + metodoNativo
				+ " não pode ser vinculado. Isso ocorre quando o LWJGL não tem bibliotecas nativas para sua plataforma. "
				+ "Comum no Solaris/Illumos, SPARC e plataformas não suportadas pelo LWJGL.</b>";
	}

	@Override
	public String nombre_biblioteca_nativa_faltante() {
		return "Biblioteca nativa faltante";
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
		return "<b style='color:#" + config.obtenerColorError() + "'>Conflito de ID: O ID <strong>" + id
				+ "</strong> já está em uso pelo <strong>" + modOrigen + "</strong> ao tentar adicionar <strong>"
				+ modDestino
				+ "</strong>. Isso ocorre quando dois mods tentam usar o mesmo ID para elementos diferentes.</b>";
	}

	@Override
	public String conflicto_id_maximo() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O limite máximo de IDs permitidos foi excedido. Isso acontece quando mods tentam registrar blocos ou itens com IDs fora do intervalo suportado pela sua versão do Minecraft.</b>";
	}

	@Override
	public String nombre_de_conflicto_ids() {
		return "Conflito de ID";
	}

	@Override
	public String solucion_maximo_rango() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Para resolver isso no Minecraft 1.12.2, instale <a href='https://www.curseforge.com/minecraft/mc-mods/justenoughids'>JustEnoughIDs</a>. Para 1.7.10, use <a href='https://www.curseforge.com/minecraft/mc-mods/endless-ids'>EndlessIDs</a>.</b>";
	}

	@Override
	public String solucion_colision_id() {
		return "<b style='color:#" + config.obtenerColorInfo()
				+ "'>Use ferramentas como <a href='https://www.minecraftforum.net/forums/mapping-and-modding-java-edition/minecraft-mods/1291014-idfix-and-idfix-minus-mods-for-resolving-id'>IdFix Minus</a> ou <a href='https://github.com/SS111/Minecraft-ID-Resolver'>Minecraft-ID-Resolver</a> para resolver conflitos de ID.</b>";
	}

	@Override
	public String instalar_justenoughids() {
		return "Instalar JustEnoughIDs";
	}

	@Override
	public String instalar_endlessids() {
		return "Instalar EndlessIDs";
	}

	@Override
	public String usar_idfix_minus() {
		return "Usar IdFix Minus ou IdFix";
	}

	@Override
	public String usar_minecraft_id_resolver() {
		return "Usar Minecraft-ID-Resolver";
	}

	@Override
	public String ver_documentacion_jp() {
		return "Ver documentação em japonês";
	}

	@Override
	public String escanearDeMCreator() {
		return "Escanear MCreator";
	}

	@Override
	public String tituloArbolDeMods() {
		return "Árvore de Módulos e Classes";
	}

	@Override
	public String tipoBusqueda() {
		return "Tipo";
	}

	@Override
	public String filtroTodos() {
		return "Todos";
	}

	@Override
	public String filtroPaquetes() {
		return "Pacotes";
	}

	@Override
	public String filtroClases() {
		return "Classes";
	}

	@Override
	public String filtroMetodos() {
		return "Métodos";
	}

	@Override
	public String filtroCampos() {
		return "Campos";
	}

	@Override
	public String filtroReferenciasCampo() {
		return "Referências de Campo";
	}

	@Override
	public String filtroReferenciasMetodo() {
		return "Referências de Método";
	}

	@Override
	public String filtroReferenciasClase() {
		return "Referências de Classe";
	}

	@Override
	public String tipBuscar() {
		return "Digite aqui para pesquisar na árvore de mods";
	}

	@Override
	public String botonBuscar() {
		return "Pesquisar";
	}

	@Override
	public String botonResetearArbol() {
		return "Redefinir Árvore";
	}

	@Override
	public String modsCargados() {
		return "Mods Carregados";
	}

	@Override
	public String clases() {
		return "Classes";
	}

	@Override
	public String metodos() {
		return "Métodos";
	}

	@Override
	public String campos() {
		return "Campos";
	}

	@Override
	public String referencias() {
		return "Referências";
	}

	@Override
	public String resultadosBusqueda() {
		return "Resultados da Pesquisa";
	}

	@Override
	public String buscarReferencias() {
		return "Buscar Referências";
	}

	@Override
	public String referenciasMod() {
		return "Referências do Mod";
	}

	@Override
	public String referenciasClase() {
		return "Referências da Classe";
	}

	@Override
	public String referenciasMetodo() {
		return "Referências do Método";
	}

	@Override
	public String referenciasCampo() {
		return "Referências do Campo";
	}

	@Override
	public String noSeEncontraronReferencias() {
		return "Nenhuma referência encontrada";
	}

	@Override
	public String detalleMod() {
		return "Detalhes do Mod:";
	}

	@Override
	public String ubicacion() {
		return "Localização";
	}

	@Override
	public String nombres() {
		return "Nomes";
	}

	@Override
	public String modulo() {
		return "Módulo";
	}

	@Override
	public String detalleClase() {
		return "Detalhes da Classe:";
	}

	@Override
	public String detalleMetodo() {
		return "Detalhes do Método:";
	}

	@Override
	public String detalleCampo() {
		return "Detalhes do Campo:";
	}

	@Override
	public String clase() {
		return "Classe";
	}

	@Override
	public String tipo() {
		return "Tipo";
	}

	@Override
	public String referenciasAMetodos() {
		return "Referências para Métodos:";
	}

	@Override
	public String referenciasACampos() {
		return "Referências para Campos:";
	}

	@Override
	public String arbolDeMods() {
		return "Árvore de Mods";
	}

	@Override
	public String metodo() {
		return "Método";
	}

	@Override
	public String campo() {
		return "Campo";
	}

	@Override
	public String descompilar() {
		return "Descompilar";
	}

	@Override
	public String exportar() {
		return "Exportar";
	}

	@Override
	public String importar() {
		return "Importar";
	}

	@Override
	public String errorImportar() {
		return "Erro ao Importar";
	}

	@Override
	public String estructuraImportada() {
		return "Estrutura Importada";
	}

	@Override
	public String estructuraExportada() {
		return "Estrutura Exportada";
	}

	@Override
	public String errorExportar() {
		return "Erro ao Exportar";
	}

	@Override
	public String exportando() {
		return "Exportando";
	}

	@Override
	public String exportacionTardara() {
		return "A exportação pode demorar";
	}

	@Override
	public String porFavorEspere() {
		return "Aguarde";
	}

	@Override
	public String noTienesVLCBin() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Você não possui os binários do VLC. O WaterMedia requer os binários do VLC. Instale manualmente em https://www.videolan.org/vlc/.  </b>";
	}

	@Override
	public String descargar_vlc() {
		return "Baixar VLC";
	}

	@Override
	public String errorCaracteresInvalidosEnNombre(String nombreModulo, String parteInvalida) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Erro crítico: O nome do módulo '" + nombreModulo
				+ "' contém caracteres inválidos. A parte '" + parteInvalida
				+ "' não é um identificador Java válido. Isso ocorre quando um mod usa palavras reservadas do Java (como 'true', 'class') ou caracteres não permitidos em seu nome.</b>";
	}

	@Override
	public String nombre_de_error_caracteres_invalidos() {
		return "Caracteres Inválidos no Nome do Mod";
	}

	@Override
	public String paso1_caracteres_invalidos(String nombreModulo, String parteInvalida) {
		return "O nome do mod '" + nombreModulo + "' é inválido porque contém '" + parteInvalida
				+ "', que é uma palavra reservada do Java ou um caractere inválido. "
				+ "Procure nos logs qual mod corresponde a esse nome (geralmente o nome do arquivo JAR)";
	}

	@Override
	public String paso2_caracteres_invalidos(String nombreModulo) {
		return "Acesse a pasta do mod e edite o arquivo <b>mods.toml</b> dentro da pasta <b>/META-INF/</b>. "
				+ "Altere o valor de <b>modId</b> para usar apenas letras, números e sublinhados, sem palavras reservadas do Java";
	}

	@Override
	public String paso3_caracteres_invalidos() {
		return "Exemplo de nome válido: 'truemod_shot_enchantment' em vez de 'true.shot.enchantment'. "
				+ "Lembre-se que nomes de mods não podem conter pontos, hífens ou palavras reservadas do Java como 'true', 'false' ou 'class'";
	}

	@Override
	public String errorDependenciaModFaltante(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Erro crítico com o mod: '" + nombreJar
				+ "'. Falta o campo obrigatório 'mandatory' em suas dependências. Isso ocorre quando o arquivo mods.toml não especifica se a dependência é obrigatória.</b>";
	}

	@Override
	public String nombre_de_error_dependencia_mod_faltante() {
		return "Dependência de Mod com Campo 'mandatory' Ausente";
	}

	@Override
	public String paso1_dependencia_mod_faltante(String nombreJar) {
		return "O mod problemático é: <b>" + nombreJar
				+ "</b>. Este arquivo tem um erro na configuração de dependências";
	}

	@Override
	public String paso2_dependencia_mod_faltante(String nombreJar) {
		return "Abra o arquivo <b>mods.toml</b> dentro da pasta <b>/META-INF/</b> do mod <b>" + nombreJar + "</b>";
	}

	@Override
	public String paso3_dependencia_mod_faltante() {
		return "Na seção de dependências, certifique-se de que cada entrada inclua <b>mandatory=true</b> ou <b>mandatory=false</b> (ex: modId=\"forge\", mandatory=true, versionRange=\"[1.21.8,)\" )";
	}

	@Override
	public String errorAccessTransformerInvalido(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + "'>Erro crítico com o mod: '" + nombreJar
				+ "'. Configuração inválida de access transformer. Isso ocorre quando o arquivo de configuração tem sintaxe incorreta ou referências a classes/métodos inexistentes.</b>";
	}

	@Override
	public String nombre_de_error_access_transformer_invalido() {
		return "Access Transformer Inválido";
	}

	@Override
	public String paso1_access_transformer_invalido(String nombreJar) {
		return "O mod problemático é: <b>" + nombreJar
				+ "</b>. Este mod contém uma configuração inválida de access transformer";
	}

	@Override
	public String paso2_access_transformer_invalido(String nombreJar) {
		return "Abra o arquivo <b>accessTransformer.cfg</b> dentro do mod <b>" + nombreJar
				+ "</b> (normalmente na pasta raiz do arquivo JAR)";
	}

	@Override
	public String paso3_access_transformer_invalido() {
		return "Corrija a sintaxe do access transformer. As linhas devem seguir o formato: <b>access class.method</b> (ex: public net.minecraft.world.entity.Entity.func_200560_a). Remova linhas com referências a classes ou métodos que não existam na sua versão do Minecraft";
	}

	@Override
	public String errorDiscrepanciaModID(String nombreMod) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Erro crítico: Discrepância entre o ID do mod na anotação @Mod e o arquivo mods.toml. O mod '"
				+ nombreMod + "' não pode ser carregado porque os IDs não coincidem.</b>";
	}

	@Override
	public String nombre_de_error_discrepancia_mod_id() {
		return "Discrepância entre @Mod e mods.toml";
	}

	@Override
	public String paso1_discrepancia_mod_id(String nombreMod) {
		return "O mod em desenvolvimento '" + nombreMod
				+ "' tem uma discrepância entre o ID na anotação <b>@Mod</b> e o valor em <b>mods.toml</b>";
	}

	@Override
	public String paso2_discrepancia_mod_id() {
		return "Verifique se o ID na sua classe principal coincide com o valor <b>modId</b> no arquivo <b>/META-INF/mods.toml</b>. Exemplo: <b>@Mod(\"meumod\")</b> deve coincidir com <b>modId=\"meumod\"</b>";
	}

	@Override
	public String paso3_discrepancia_mod_id() {
		return "Se estiver usando Gradle, execute <b>clean</b> após alterações para garantir que os recursos sejam atualizados corretamente. Às vezes, arquivos antigos permanecem na pasta build";
	}

	@Override
	public String errorModEnPlataformaIncorrecta(String nombreClase, String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "cliente" : "servidor";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "servidor" : "cliente";

		return "<b style='color:#" + config.obtenerColorError() + "'>Erro crítico: Tentando carregar a classe '"
				+ nombreClase + "' no ambiente de " + plataforma + ", mas ela foi feita para " + plataformaOpuesta
				+ ". <b>Use a função 'Árvore de Mods' na barra lateral para descobrir qual mod está tentando carregar esta classe</b>. "
				+ "Mods são feitos especificamente para uma plataforma e não funcionam na outra.</b>";
	}

	@Override
	public String nombre_de_error_mod_plataforma_incorrecta() {
		return "Mod em Plataforma Incorreta";
	}

	@Override
	public String paso1_mod_plataforma_incorrecta(String nombreClase, String entornoInvalido) {
		return "Na aba <b>Árvore de Mods</b> (à direita), busque referências à classe <b>" + nombreClase
				+ "</b> para identificar qual mod está causando o problema";
	}

	@Override
	public String paso2_mod_plataforma_incorrecta(String entornoInvalido) {
		String plataforma = entornoInvalido.equals("CLIENT") ? "cliente" : "servidor";
		String plataformaOpuesta = entornoInvalido.equals("CLIENT") ? "servidor" : "cliente";

		return "O mod identificado é um mod de <b>" + plataformaOpuesta
				+ "</b> e não deve ser usado em seu ambiente de " + plataforma + ".";
	}

	@Override
	public String paso3_mod_plataforma_incorrecta() {
		return "Remova o mod problemático da pasta <b>mods</b>. Se precisar de funcionalidade semelhante nesta plataforma, "
				+ "procure um mod alternativo feito especificamente para <b>cliente</b> ou <b>servidor</b>, conforme necessário";
	}

	@Override
	public String errorMetadataModsTomlFaltante(String modIdFaltante, List<String> modsPotenciales) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Erro crítico: Falta metadados para o modid '").append(modIdFaltante).append("'. ");

		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			mensaje.append("Os seguintes mods podem estar causando o problema: <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				mensaje.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsPotenciales.size() > 3)
				mensaje.append(", e outros...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"Isso ocorre quando um mod depende de outro que não está instalado ou tem um arquivo mods.toml incorreto.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_metadata_mods_toml_faltante() {
		return "Metadados mods.toml Ausentes";
	}

	@Override
	public String paso1_metadata_mods_toml_faltante(String modIdFaltante, List<String> modsPotenciales) {
		if (modsPotenciales != null && !modsPotenciales.isEmpty()) {
			StringBuilder paso = new StringBuilder("Os seguintes mods dependem de '").append(modIdFaltante)
					.append("': <b>");
			for (int i = 0; i < Math.min(modsPotenciales.size(), 3); i++) {
				paso.append(modsPotenciales.get(i));
				if (i < modsPotenciales.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsPotenciales.size() > 3)
				paso.append(", e outros...");
			paso.append("</b>. Use a função <b>Árvore de Mods</b> para confirmar qual mod está causando o problema");
			return paso.toString();
		}
		return "Um mod está tentando depender de '" + modIdFaltante
				+ "', mas este mod não está instalado. Use a função <b>Árvore de Mods</b> para identificar qual mod está causando o problema";
	}

	@Override
	public String paso2_metadata_mods_toml_faltante(String modIdFaltante) {
		return "Você tem duas opções:<br/>" + "1. <b>Instale o mod ausente</b>: Encontre e instale o mod com ID '"
				+ modIdFaltante + "'<br/>"
				+ "2. <b>Remova o mod dependente</b>: Se não precisar da funcionalidade, remova o mod que depende de '"
				+ modIdFaltante + "'";
	}

	@Override
	public String paso3_metadata_mods_toml_faltante(String modIdFaltante) {
		return "Se o mod '" + modIdFaltante + "' for uma biblioteca (como 'forge', 'minecraft', 'curios'), "
				+ "certifique-se de ter as versões corretas do Minecraft e do Forge instaladas. "
				+ "Se for um mod comum, verifique na página de download os pré-requisitos necessários";
	}

	@Override
	public String errorSistemaSonido() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>Aviso: Falha ao iniciar o sistema de som. Sons e música foram desativados. Esse erro está comumente associado ao mod SoundPhysicsMod e pode ser causado por conflitos com outras bibliotecas de áudio.</b>";
	}

	@Override
	public String nombre_de_error_sistema_sonido() {
		return "Erro no Sistema de Som";
	}

	@Override
	public String paso1_sistema_sonido() {
		return "O erro está comumente relacionado ao <b>SoundPhysicsMod</b>. Verifique se você tem a versão mais recente compatível com sua versão do Minecraft";
	}

	@Override
	public String paso2_sistema_sonido() {
		return "Se você usa outros mods de som (como Sound Filters, Dynamic Surroundings, etc.), tente remover temporariamente o SoundPhysicsMod para ver se resolve o conflito";
	}

	@Override
	public String paso3_sistema_sonido() {
		return "Verifique a pasta <b>logs</b> para mensagens adicionais relacionadas a LWJGL ou OpenAL, que podem indicar problemas com as bibliotecas de som subjacentes";
	}

	@Override
	public String errorSinListenersEnClase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Erro crítico: A classe '").append(nombreClase)
				.append("' está registrada como ouvinte de eventos, mas não possui métodos válidos. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("Esta classe está presente nos seguintes mods: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", e outros...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"Isso ocorre quando uma classe é registrada para escutar eventos sem ter métodos anotados com @SubscribeEvent.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_sin_listeners_en_clase() {
		return "Classe Registrada sem Ouvintes de Eventos";
	}

	@Override
	public String paso1_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder("A classe problemática está nestes mods: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", e outros...");
			paso.append("</b>. Esses mods estão tentando registrar eventos sem métodos válidos");
			return paso.toString();
		}
		return "A classe <b>" + nombreClase
				+ "</b> foi registrada para escutar eventos, mas não possui métodos com a anotação <b>@SubscribeEvent</b>. Use a função <b>Árvore de Mods</b> para identificar qual mod contém esta classe";
	}

	@Override
	public String paso2_sin_listeners_en_clase(String nombreClase) {
		return "No código-fonte, verifique que a classe <b>" + nombreClase + "</b> contenha pelo menos um método com: "
				+ "<b>@SubscribeEvent public void nomeMetodo(EventoEspecifico evento) { ... }</b>. "
				+ "Se for uma classe interna, certifique-se de que não esteja marcada como estática";
	}

	@Override
	public String paso3_sin_listeners_en_clase(String nombreClase, List<String> modsUbicacion) {
		StringBuilder paso = new StringBuilder();

		if (!modsUbicacion.isEmpty()) {
			paso.append("Para os mods identificados (<b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 2); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 1)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 2)
				paso.append(", etc.");
			paso.append("</b>): ");

			if (modsUbicacion.size() == 1) {
				paso.append("contate o desenvolvedor desse mod para corrigir o problema. ");
			} else {
				paso.append("contate os desenvolvedores desses mods para corrigir o problema. ");
			}
		}

		paso.append(
				"Se você for o desenvolvedor, remova o registro dessa classe no EventBus ou adicione métodos @SubscribeEvent válidos");

		return paso.toString();
	}

	@Override
	public String errorUnionFileSystemCorrupto(String nombreArchivo) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Erro crítico: Ocorreu uma exceção 'cpw.mods.niofs.union.UnionFileSystem$UncheckedIOException' ao processar o arquivo '"
				+ nombreArchivo
				+ "'. Este erro específico indica que o launcher não baixou ou extraiu corretamente os arquivos do modpack. "
				+ "A mensagem 'zip END header not found' revela que o arquivo JAR está incompleto ou corrompido, o que é extremamente comum em launchers que gerenciam mal o download de arquivos grandes. "
				+ "Este problema afeta principalmente usuários do Twitch/CurseForge, Technic Launcher e especialmente usuários do Luna Pixel, pois esses launchers muitas vezes falham em verificar a integridade completa dos arquivos baixados. "
				+ "Usuários do Luna Pixel deveriam considerar o ATLauncher como uma alternativa mais estável, pois ele lida melhor com a integridade dos arquivos e evita esse erro específico. "
				+ "O sistema não pode carregar os mods porque o formato ZIP está danificado, impedindo que o Forge leia os recursos necessários para iniciar o jogo.</b>";
	}

	@Override
	public String nombre_de_error_union_filesystem_corrupto() {
		return "Erro UnionFileSystem - Arquivo Corrompido";
	}

	@Override
	public String paso1_union_filesystem_corrupto(String nombreArchivo) {
		return "Reinstale completamente o modpack do zero";
	}

	@Override
	public String paso2_union_filesystem_corrupto() {
		return "Se você usa Luna Pixel, mude para o ATLauncher";
	}

	@Override
	public String paso3_union_filesystem_corrupto() {
		return "Verifique sua conexão com a internet e espaço em disco antes de reinstalar";
	}

	@Override
	public String habilitarProxySysOutSysErrMensaje() {
		return "Habilitar ProxySysOutSysErr?\n\n" + "Esta opção dá ao " + Statics.nombre_cd.obtener()
				+ " acesso ao System.out e System.err quando o launcher não fornece registros.\n\n"
				+ "Deve ser habilitada apenas quando você não conseguir colar um log manualmente.\n\n"
				+ "Aviso: Isso pode interferir com alguns mods ou launchers.\n\n"
				+ "É necessário reiniciar o jogo/aplicativo para que as alterações tenham efeito.";
	}

	@Override
	public String confirmacionTitulo() {
		return "Confirmação";
	}

	@Override
	public String proxyHabilitadoMensaje() {
		return "ProxySysOutSysErr habilitado com sucesso.\n\n" + "É necessário reiniciar o "
				+ Statics.nombre_cd.obtener() + " para que as alterações tenham efeito.";
	}

	@Override
	public String informacionTitulo() {
		return "Informação";
	}

	@Override
	public String errorAzureGeckoLibInicializoPronto(boolean azureLibError, boolean geckoLibError,
			boolean connectorPresente) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");

		if (azureLibError && geckoLibError) {
			mensaje.append("Erro crítico: AzureLib e GeckoLib foram inicializados muito cedo! ");
		} else if (azureLibError) {
			mensaje.append("Erro crítico: AzureLib foi inicializado muito cedo! ");
		} else if (geckoLibError) {
			mensaje.append("Erro crítico: GeckoLib foi inicializado muito cedo! ");
		}

		mensaje.append("Esse erro ocorre ao tentar usar mods Fabric com versões não-Fabric dessas bibliotecas. ");

		if (connectorPresente) {
			mensaje.append(
					"Um mod de compatibilidade (Sinytra Connector ou specialcompatibilityoperation) foi detectado, indicando que você está tentando usar mods Fabric em um ambiente Forge ou FeatureCreep. ");
			mensaje.append(
					"Verifique o erro 'Erro de inicialização do FabricMC' nos logs para identificar qual mod específico está causando o problema. ");
		}

		mensaje.append(
				"AzureLib e GeckoLib são bibliotecas essenciais para mods de animação, mas devem corresponder à plataforma correta (Fabric ou Forge). ");
		mensaje.append(
				"O jogo não pode carregar corretamente os mods de animação devido a esse conflito de inicialização.");

		mensaje.append("</b>");
		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_azure_geckolib_inicializo_pronto() {
		return "Biblioteca Inicializada Muito Cedo";
	}

	@Override
	public String paso1_azure_geckolib_inicializo_pronto() {
		return "Verifique o erro 'Erro de inicialização do FabricMC' nos logs para identificar o mod problemático";
	}

	@Override
	public String paso2_azure_geckolib_inicializo_pronto() {
		return "Verifique se está usando a versão correta do AzureLib/GeckoLib para sua plataforma (Forge ou Fabric)";
	}

	@Override
	public String errorCompatibilidadC2ME() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Erro crítico: Incompatibilidade entre C2ME e mods de conexão. "
				+ "Este erro ocorre porque o C2ME tenta acessar componentes internos do Java que são restritos em ambientes com "
				+ "Sinytra Connector ou specialcompatibilityoperation ou outros mods de compatibilidade Fabric/Forge. "
				+ "<b>O C2ME não é compatível com esses ambientes, mas <a href='https://www.curseforge.com/minecraft/mc-mods/c3me'>C3ME</a> é a alternativa recomendada</b> que funciona corretamente "
				+ "com mods de conexão. O jogo não pode iniciar devido a conflitos de permissão de segurança do Java.</b>";
	}

	@Override
	public String nombre_de_error_compatibilidad_c2me() {
		return "Incompatibilidade do C2ME com Mods de Conexão";
	}

	@Override
	public String paso1_compatibilidad_c2me() {
		return "Remova o C2ME da pasta de mods";
	}

	@Override
	public String paso2_compatibilidad_c2me() {
		return "Baixe e instale <a href='https://www.mcmod.cn/class/15818.html'>C3ME</a> no lugar (compatível com Sinytra Connector)";
	}

	@Override
	public String paso3_compatibilidad_c2me() {
		return "Verifique se todos os mods de conexão (como Sinytra Connector) estão atualizados para a versão mais recente";
	}

	@Override
	public String errorJEIPluginFallido(String nombreClase, String modId, String pluginId) {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Erro crítico: Falha ao carregar o plugin JEI para o mod '" + modId + "'. A classe '" + nombreClase
				+ "' (ID do plugin: '" + pluginId
				+ "') gerou um erro que está fazendo o jogo crashar durante a inicialização. "
				+ "Esse problema ocorre quando um mod possui uma integração JEI incompatível ou corrompida que interrompe a inicialização do jogo.</b>";
	}

	@Override
	public String nombre_de_error_jei_plugin_fallido() {
		return "Plugin JEI Falhou - Causa Crash";
	}

	@Override
	public String paso1_jei_plugin_fallido(String modId) {
		return "O mod <b>" + modId
				+ "</b> contém um plugin JEI corrompido que está causando o crash. Use a função <b>Árvore de Mods</b> para confirmar qual mod está gerando o problema";
	}

	@Override
	public String paso2_jei_plugin_fallido(String modId) {
		return "Remova temporariamente o mod <b>" + modId
				+ "</b> da pasta de mods para verificar se isso resolve o crash";
	}

	@Override
	public String paso3_jei_plugin_fallido(String modId) {
		return "Procure por atualizações do mod <b>" + modId
				+ "</b> ou entre em contato com seu desenvolvedor relatando o problema com o plugin JEI. "
				+ "Enquanto isso, o mod deve ser removido para conseguir iniciar o jogo";
	}

	@Override
	public String tituloLectador() {
		return "Leitor de Logs - Crash Detector";
	}

	@Override
	public String obtenerTituloLeyenda() {
		return "LEGENDA DE CORES";
	}

	@Override
	public String obtenerErrorEnLeyenda() {
		return "Erros críticos";
	}

	@Override
	public String obtenerStacktraceEnLeyenda() {
		return "Rastros de pilha";
	}

	@Override
	public String obtenerTituloError() {
		return "Erro";
	}

	@Override
	public String obtenerErrorAlProcesarLinea() {
		return "Ocorreu um erro ao processar a linha selecionada";
	}

	@Override
	public String obtenerNombreError() {
		return "NOME DO ERRO";
	}

	@Override
	public String obtenerDescripcionError() {
		return "DESCRIÇÃO DETALHADA";
	}

	@Override
	public String obtenerSeleccionarConsola() {
		return "SELECIONAR LOG";
	}

	@Override
	public String obtenerNombreErrorPorDefecto() {
		return "Erro não identificado";
	}

	@Override
	public String obtenerDescripcionErrorPorDefecto() {
		return "Um erro crítico foi detectado nos logs. "
				+ "Verifique o rastro de pilha para identificar a causa raiz.";
	}

	@Override
	public String obtenerErrorLecturaArchivo() {
		return "Não foi possível ler o arquivo de log. " + "Verifique se o arquivo existe e tem permissões de leitura.";
	}

	@Override
	public String obtenerEtiquetaBotonLectador() {
		return "Analisador de Logs";
	}

	@Override
	public String errorRegistroSuscriptoresAutomaticos(String modId, String nombreClase, List<String> modsUbicacion) {
		StringBuilder mensaje = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		mensaje.append("Erro crítico: Falha ao registrar assinantes automáticos para o mod '").append(modId)
				.append("'. ");

		mensaje.append("Classe problemática: <b>").append(nombreClase).append("</b>. ");

		if (!modsUbicacion.isEmpty()) {
			mensaje.append("Esta classe está localizada em: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				mensaje.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					mensaje.append(", ");
			}
			if (modsUbicacion.size() > 3)
				mensaje.append(", e outros...");
			mensaje.append("</b>. ");
		}

		mensaje.append(
				"Este erro ocorre quando um mod tenta registrar uma classe como assinante de eventos automaticamente, mas a classe não pode ser carregada. ");
		mensaje.append(
				"<b>Verifique outros erros no log, pois a causa real pode estar em um carregamento anterior falho</b>.");
		mensaje.append("</b>");

		return mensaje.toString();
	}

	@Override
	public String nombre_de_error_registro_suscriptores_automaticos() {
		return "Falha no Registro de Assinantes Automáticos";
	}

	@Override
	public String paso1_registro_suscriptores_automaticos(String modId, String nombreClase) {
		return "O mod <b>" + modId + "</b> está tentando registrar a classe <b>" + nombreClase
				+ "</b> como assinante automático, mas falhou. Verifique se esta classe existe e é acessível";
	}

	@Override
	public String paso2_registro_suscriptores_automaticos(String modId, String nombreClase,
			List<String> modsUbicacion) {
		if (!modsUbicacion.isEmpty()) {
			StringBuilder paso = new StringBuilder(
					"A classe problemática <b>" + nombreClase + "</b> está nestes arquivos: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				paso.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					paso.append(", ");
			}
			if (modsUbicacion.size() > 3)
				paso.append(", e outros...");
			paso.append("</b>. ");
			paso.append("Use a função <b>Árvore de Mods</b> para confirmar qual arquivo contém a classe problemática");
			return paso.toString();
		}
		return "A classe <b>" + nombreClase + "</b> não foi encontrada em nenhum arquivo de mod. Verifique se o mod <b>"
				+ modId
				+ "</b> está instalado corretamente. Use a função <b>Árvore de Mods</b> para ajudar a identificar o problema";
	}

	@Override
	public String paso3_registro_suscriptores_automaticos(String modId) {
		return "Atualize o mod <b>" + modId
				+ "</b> para a última versão compatível com sua versão do Minecraft e Forge. "
				+ "Se o problema persistir, contate o desenvolvedor do mod relatando o erro com a classe problemática";
	}

	@Override
	public String paso4_registro_suscriptores_automaticos() {
		return "Verifique <b>outros erros no log</b> antes desta mensagem, pois o problema real pode estar em um carregamento anterior falhado. "
				+ "Às vezes um erro anterior impede o carregamento das classes necessárias para o registro de eventos";
	}

	@Override
	public String limpiado() {
		// TODO Auto-generated method stub
		return "Limpo";
	}

	@Override
	public String original() {
		// TODO Auto-generated method stub
		return "Original";
	}

	@Override
	public String verEnConsola() {
		// TODO Auto-generated method stub
		return "Ver no Log";
	}

	@Override
	public String advertencia() {
		// TODO Auto-generated method stub
		return "Aviso";
	}

	@Override
	public String fatal() {
		// TODO Auto-generated method stub
		return "Fatal";
	}

	@Override
	public String noRegistroDeBattly() {
		// TODO Auto-generated method stub
		return "O BattlyLauncher não possui um log ou console disponível para copiar. Você pode usar o ProxySysOutSysErr para interceptar STDOUT e STDERR reiniciando o jogo, mas o ProxySysOutSysErr pode entrar em conflito com mods que modificam STDOUT ou STDERR";
	}

	@Override
	public String noRegistroDeNightWorld() {
		// TODO Auto-generated method stub
		return "Você precisa habilitar o modo de depuração nas configurações do NightWorld para obter um log do launcher. Isso é muito importante, especialmente porque inclui STDOUT e STDERR";
	}

	@Override
	public String noRegistroDeMCServidor() {
		// TODO Auto-generated method stub
		return "Você precisa salvar ou colar o conteúdo do Terminal do seu servidor, pois ele contém informações não presentes em outros logs, incluindo STDOUT, STDERR e outros erros. Por favor, cole o conteúdo da sua última sessão. Para o futuro, você pode salvar a saída do terminal em um arquivo chamado cd_launcherlog. Para evitar ter que colar, adicione >> cd_launcherlog após o comando de inicialização, conforme mostrado na imagem. Observe que isso impedirá a exibição no terminal; a saída só aparecerá nesse arquivo a partir de então.";
	}

	@Override
	public String errorLexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#" + config.obtenerColorError() + "'>");
		sb.append("Erro crítico: transformador do LexForge detectado em um ambiente NeoForge. ");
		sb.append("</b>");

		sb.append("Classe envolvida: <b>").append(claseReceptora).append("</b>. ");
		sb.append("A interface afetada é <b>").append(interfazObjetivo).append("</b> ");
		sb.append("e o método ausente é <b>").append(firmaMetodoFaltante).append("</b>. ");

		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("A classe foi encontrada em: <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", e outros...");
			sb.append("</b>. ");
		} else {
			sb.append(
					"Nenhum JAR contendo essa classe foi localizado; pode estar ofuscado ou embutido como jar-em-jar. ");
		}

		sb.append(
				"Essa falha ocorre quando um transformador/serviço do ModLauncher compilado para MinecraftForge/LexForge ");
		sb.append("é carregado no NeoForge com uma versão incompatível da API do ModLauncher. ");
		sb.append("Atualize ou substitua o componente para NeoForge.");
		return sb.toString();
	}

	@Override
	public String nombre_de_LexForgeMLTransformerEnNeoForge() {
		return "Transformador do LexForge usado no NeoForge";
	}

	@Override
	public String paso1_LexForgeMLTransformerEnNeoForge(String claseReceptora, String interfazObjetivo,
			String firmaMetodoFaltante) {
		return "Identifique o transformador incompatível: <b>" + claseReceptora + "</b>. " + "A API esperada é <b>"
				+ interfazObjetivo + "</b> e o método ausente é <b>" + firmaMetodoFaltante + "</b>. "
				+ "Verifique se o mod registra essa classe em <b>META-INF/services</b> e remova ou desative-a no NeoForge.";
	}

	@Override
	public String paso2_LexForgeMLTransformerEnNeoForge(List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder();
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Localização do(s) mod(s) envolvido(s): <b>");
			for (int i = 0; i < Math.min(modsUbicacion.size(), 3); i++) {
				sb.append(modsUbicacion.get(i));
				if (i < modsUbicacion.size() - 1 && i < 2)
					sb.append(", ");
			}
			if (modsUbicacion.size() > 3)
				sb.append(", e outros...");
			sb.append("</b>. ");
		} else {
			sb.append(
					"Nenhum JAR contendo a classe foi encontrado. Verifique dependências embutidas (jar-em-jar) e ofuscadas. ");
		}
		sb.append("Remova temporariamente esses JARs ou use versões compatíveis com NeoForge para confirmar a origem.");
		return sb.toString();
	}

	@Override
	public String paso3_LexForgeMLTransformerEnNeoForge() {
		return "Substitua o componente por uma versão específica para NeoForge ou recompile-o contra a "
				+ "versão do ModLauncher usada pelo NeoForge. Evite binários antigos do LexForge/MinecraftForge.";
	}

	@Override
	public String paso4_LexForgeMLTransformerEnNeoForge() {
		return "Limpe sua pasta de mods e remova duplicatas jar-em-jar. Limpe o cache do launcher se necessário "
				+ "e reinicie para garantir que nenhum transformador do LexForge esteja sendo carregado.";
	}

	@Override
	public String errorWaterMediaXenonIncompatible(String modNombre, String modId, List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("WaterMedia não pode iniciar: Xenon ");
		sb.append("(").append(modId).append(") ");
		if (modNombre != null && !modNombre.isEmpty())
			sb.append("[").append(modNombre).append("] ");
		sb.append("é incompatível.</b> ");
		sb.append("Remova o Xenon e use Embeddium ou Sodium. ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Detectado em: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", e outros...");
			sb.append("</b>.");
		}
		return sb.toString();
	}

	@Override
	public String nombreDeWaterMediaXenonIncompatible() {
		return "WaterMedia incompatível com Xenon";
	}

	@Override
	public String paso1WaterMediaXenonIncompatible(String modNombre, String modId) {
		String label = "Xenon (" + modId + ")";
		if (modNombre != null && !modNombre.isEmpty())
			label += " [" + modNombre + "]";
		return "Detectado " + label + " incompatível com WaterMedia. Remova-o do seu perfil.";
	}

	@Override
	public String paso2WaterMediaXenonIncompatible(List<String> modsUbicacion) {
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			StringBuilder sb = new StringBuilder("Localizações: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", e outros...");
			sb.append("</b>. Exclua esse JAR.");
			return sb.toString();
		}
		return "Nenhum JAR encontrado. Verifique a pasta de mods e remova o Xenon.";
	}

	@Override
	public String paso3WaterMediaXenonIncompatible() {
		return "Instale Embeddium ou Sodium como substituto e reinicie o jogo.";
	}

	@Override
	public String nombreDeTaczDeflaterCerrado() {
		return "Erro ao comprimir (TACZ)";
	}

	@Override
	public String errorTaczDeflaterCerrado(java.util.List<String> modsUbicacion) {
		StringBuilder sb = new StringBuilder("<b>Deflater fechado durante cópia de recursos do TACZ.</b> ");
		if (modsUbicacion != null && !modsUbicacion.isEmpty()) {
			sb.append("Relacionado a: <b>");
			for (int i = 0; i < Math.min(3, modsUbicacion.size()); i++) {
				if (i > 0)
					sb.append(", ");
				sb.append(modsUbicacion.get(i));
			}
			if (modsUbicacion.size() > 3)
				sb.append(", e outros");
			sb.append("</b>. ");
		}
		sb.append(
				"<br/><b>Solução:</b> em <code>tacz/tacz-pre.toml</code>, defina <code>DefaultPackDebug=true</code>. ")
				.append("Se necessário, gere um mapa primeiro e depois ative-o.");
		return sb.toString();
	}

	@Override
	public String pasoTaczDeflaterCerrado() {
		return "Em tacz/tacz-pre.toml, defina DefaultPackDebug=true. Se necessário, gere um mapa primeiro e depois ative-o.";
	}

	@Override
	public String nombreDeFuncionesDeDensidadNoVinculadas() {
		return "Funções de densidade não vinculadas";
	}

	@Override
	public String errorFuncionesDeDensidadNoVinculadas(java.util.List<String> claves) {
		StringBuilder sb = new StringBuilder("<b>Faltam funções de densidade no registro.</b> ");
		if (claves != null && !claves.isEmpty()) {
			sb.append("Faltando: ");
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
				"<br/><b>Solução:</b> instale ou ative o mod/datapack que define essas funções e reinicie. Outra causa comum desse problema é quando você tem o mod necessário, mas ele apresenta um problema ou conflito com outro mod; por exemplo, o Terralith tem muitos problemas e pode causar este erro e outros, incluindo erros com JSON.");
		return sb.toString();
	}

	@Override
	public String pasoFuncionesDeDensidadNoVinculadas() {
		return "Instale ou ative o mod/pacote de dados que fornece essas funções e reinicie o jogo.";
	}

	@Override
	public String errorRailwaysCreate6Alfa(String claveFaltante) {
		// Mensagem curta, em cor de erro, mencionando explicitamente o mod
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Entrada de registro não encontrada: ").append(claveFaltante).append(". ");
		sb.append("Comum com a versão alfa do Steam & Railways para Create 6.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeRailwaysCreate6Alfa() {
		return "Create 6: Steam & Railways (alfa)";
	}

	@Override
	public String pasoRailwaysCreate6Alfa() {
		return "Remova ou substitua a versão alfa do Steam & Railways para Create 6 por uma versão compatível.";
	}

	@Override
	public String errorConflictoMultiworldRendimiento() {
		// Curto, com cor de erro e recomendação direta
		StringBuilder sb = new StringBuilder("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Conflito de carregamento: Multiworld junto com Sodium/Embeddium/Rubidium causa ")
				.append("IncompatibleClassChangeError (FabricLoader.getInstance). ")
				.append("Sugestão: remova o Multiworld ou o mod de desempenho, ou use versões compatíveis.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombreDeConflictoMultiworldRendimiento() {
		return "Conflito: Multiworld com mods de desempenho";
	}

	@Override
	public String pasoConflictoMultiworldRendimiento() {
		return "Desinstale o Multiworld ou o Sodium/Embeddium/Rubidium, ou atualize para versões mutuamente compatíveis.";
	}

	@Override
	public String problema_con_graficas_sodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Sodium detectou um driver gráfico incompatível. "
				+ "Atualize o driver da sua GPU para o mínimo exigido ou siga o guia do Sodium." + "</b>";
	}

	@Override
	public String nombreErrorContextoOpenGL() {
		return "Erro de Contexto OpenGL";
	}

	@Override
	public String errorContextoOpenGL() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falha no OpenGL: sem contexto atual ou função não disponível neste contexto. "
				+ "Pode também ser um problema com os drivers de vídeo." + "</b>";
	}

	@Override
	public String paso1ErrorContextoOpenGL() {
		return "Atualize/reinstale os drivers da GPU e reinicie; desative sobreposições e teste sem mods de desempenho.";
	}

	@Override
	public String copiadoAlPortapapeles() {
		return "Link copiado para a área de transferência.";
	}

	@Override
	public String buscarDentroDeComprimidos() {
		return "Pesquisar dentro de arquivos compactados (.zip/.jar/.war/.ear/.fpm/.rar para Java*)";
	}

	@Override
	public String error_resolucion_textura(String recurso, String tamaño) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro de resolução de textura: Não foi possível carregar " + recurso + " - tamanho: " + tamaño
				+ "</b>";
	}

	@Override
	public String nombre_de_error_resolucion_textura() {
		return "Erro de Resolução de Textura";
	}

	@Override
	public String solucion_resolucion_textura() {
		return "Esse erro ocorre quando as texturas são muito grandes ou há muitos pacotes de recursos. "
				+ "Tente usar pacotes de recursos de resolução mais baixa ou remova alguns pacotes. "
				+ "Verifique se você não adicionou texturas personalizadas com resolução acima do limite permitido.";
	}

	@Override
	public String error_modlauncher_path() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro nos serviços do ModLauncher: caminho com caracteres inválidos. "
				+ "Os serviços do ModLauncher não conseguem processar caminhos que contenham caracteres não ASCII ou caracteres especiais. "
				+ "Caracteres problemáticos incluem: ¡, !, مرحبا, Olá, سلام, Привет, 你好, Saluton, こんにちは, 안녕하세요, e especialmente o caractere '\"' quando no final do nome. "
				+ "Componentes comuns de serviço no ModLauncher incluem " + Statics.nombre_cd.obtener() + ", "
				+ Config.obtenerInstancia().obtenerNombreCD()
				+ ", FeatureCreep, Vivicraft, Optifine, Sodium, clonos, Iris Shaders/Oculus, MixerLogger, CrashAssistant e Sintrya Connector. "
				+ "Você pode remover todos os serviços, mas outros problemas podem surgir devido ao nome do caminho. "
				+ "Solução: renomeie a instância para usar apenas caracteres ASCII (a-z, A-Z, 0-9), sem espaços ou caracteres especiais.</b>";
	}

	@Override
	public String nombre_error_modlauncher_path() {
		return "Erro de Caminho no ModLauncher";
	}

	@Override
	public String solucion_modlauncher_path() {
		return "Este erro ocorre quando o caminho da instância contém caracteres não ASCII ou caracteres especiais. "
				+ "Os serviços do ModLauncher não conseguem lidar com esses caminhos. "
				+ "Solução: renomeie a instância para usar apenas caracteres ASCII (a-z, A-Z, 0-9) e evite espaços e caracteres especiais. "
				+ "Preste atenção especial ao caractere '\"', que é altamente problemático, especialmente quando no final do nome.";
	}

	@Override
	public String tituloEditorCodice() {
		return "Editor de Codice";
	}

	@Override
	public String nuevo() {
		return "Novo";
	}

	@Override
	public String actualizarSeleccionado() {
		return "Atualizar selecionado";
	}

	@Override
	public String eliminarSeleccionado() {
		return "Excluir selecionado";
	}

	@Override
	public String exportarJSON() {
		return "Exportar JSON...";
	}

	@Override
	public String guardarTodo() {
		return "Salvar tudo";
	}

	@Override
	public String general() {
		return "Geral";
	}

	@Override
	public String id() {
		return "ID";
	}

	@Override
	public String paraBuscar() {
		return "Texto a pesquisar";
	}

	@Override
	public String filtro() {
		return "Filtro (id)";
	}

	@Override
	public String criticalidad() {
		return "Critérios (AVISO/ERRO/FATAL)";
	}

	@Override
	public String prioridad() {
		return "Prioridade";
	}

	@Override
	public String lista() {
		return "Verificações";
	}

	@Override
	public String colIdioma() {
		return "Idioma";
	}

	@Override
	public String colNombre() {
		return "Nome";
	}

	@Override
	public String colResultado() {
		return "Resultado";
	}

	@Override
	public String vistaJson() {
		return "Visualização JSON";
	}

	@Override
	public String idiomas() {
		return "Idiomas (todos obrigatórios)";
	}

	@Override
	public String elegirFiltro() {
		return "Escolher...";
	}

	@Override
	public String eligeFiltroMsg() {
		return "Selecione um filtro";
	}

	@Override
	public String eligeFiltroTitulo() {
		return "Filtros disponíveis";
	}

	@Override
	public String faltanCampos() {
		return "Preencha todos os campos gerais obrigatórios.";
	}

	@Override
	public String critInvalida() {
		return "Critério inválido. Use AVISO, ERRO ou FATAL.";
	}

	@Override
	public String filtroNoExiste() {
		return "O filtro especificado não existe.";
	}

	@Override
	public String faltanIdiomas() {
		return "Preencha nome e resultado para todos os idiomas:";
	}

	@Override
	public String verificacionInvalida() {
		return "Uma verificação é inválida. Verifique os campos.";
	}

	@Override
	public String guardadoOk() {
		return "Salvo com sucesso.";
	}

	@Override
	public String editorCodiceBoton() {
		return "Adicionar razões";
	}

	@Override
	public String descripcionEditorCodice() {
		return "Você pode registrar razões aqui. Você precisa de um ID, uma string sem caracteres especiais, acentos ou espaços. Para filtros, você pode usar \"linha contém\" para procurar uma string em uma linha, \"tudo contém\" se o log tem uma string, \"regex linha\" se uma linha corresponde a uma expressão regular, e \"regex tudo\" (sugerimos usar as versões de linha). Você precisa definir a criticidade: FATAL, ERRO ou ADVERTÊNCIA para as cores. Para todos os idiomas, é necessário escrever um nome e um resultado que aparecerá na tela. Você pode adicionar mais verificações ou remover outras. Salvo ao concluir.";
	}

	@Override
	public String descartarCambios() {
		return "Descartar as alterações não salvas na verificação atual?";
	}

	@Override
	public String confirmacion() {
		return "Confirmação";
	}

	@Override
	public String guardarAntesDeSalir() {
		return "Deseja salvar as alterações antes de sair?";
	}

	@Override
	public String salirSinGuardar() {
		return "Sair sem salvar";
	}

	@Override
	public String errorConfiguracionServicio(String clase, List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorError()).append("'>");
		sb.append("Erro crítico: Falha ao carregar um serviço do modlauncher (IDependencyLocator).<br>");
		sb.append("🔹 <b>Classe problemática:</b> <code>").append(clase).append("</code><br>");

		if (mods != null && !mods.isEmpty()) {
			sb.append("🔸 <b>Mod afetado:</b> ").append(String.join(", ", mods)).append("<br>");
		} else {
			sb.append(
					"🔸 <b>Mod não identificado.</b> Verifique mods recentemente instalados, de desenvolvimento ou mal empacotados.<br>");
		}

		sb.append("🔸 <b>Causa:</b> O arquivo <code>META-INF/services/...</code> do mod está corrompido, ");
		sb.append("é incompatível com esta versão do Forge/NeoForge, ou o mod é para uma versão incorreta.<br>");
		sb.append("🔸 <b>Consequência:</b> O Forge/NeoForge não pode registrar as dependências do mod, ");
		sb.append("impedindo o início do jogo.<br>");
		sb.append("🔸 <b>Solução:</b> Atualize, reinstale ou remova o mod problemático. ");
		sb.append(
				"Se estiver usando mods de desenvolvimento, certifique-se de que foram compilados para a sua versão exata do Forge/NeoForge.");
		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String nombre_error_configuracion_servicio() {
		return "Erro de Configuração de Serviço (IDependencyLocator)";
	}

	@Override
	public String paso1_configuracion_servicio(List<String> mods) {
		if (mods == null || mods.isEmpty()) {
			return "1. Identifique o mod causador: verifique mods instalados recentemente ou em desenvolvimento.";
		}
		return "1. O mod problemático é: " + String.join(", ", mods);
	}

	@Override
	public String paso2_configuracion_servicio() {
		return "2. Atualize, reinstale ou remova o mod. Certifique-se de usar uma versão compatível com seu Forge/NeoForge.";
	}

	@Override
	public String errorMetodoInexistente(String metodo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Erro crítico: Método inexistente.</b><br>"
				+ "O mod tentou chamar o método <b style='color:#" + colorCodigo + "'>" + metodo + "</b>, "
				+ "que não existe nesta versão do jogo ou de outro mod.<br>" + "<span style='color:#" + colorCodigo
				+ "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_metodo_inexistente() {
		return "Método Inexistente (NoSuchMethodError)";
	}

	@Override
	public String paso1_metodo_inexistente() {
		return "1. Este erro ocorre quando um mod é incompatível com a versão atual do jogo ou de outro mod.";
	}

	@Override
	public String paso2_metodo_inexistente() {
		return "2. Atualize todos os mods envolvidos. Se persistir, reporte o erro ao autor do mod afetado.";
	}

	@Override
	public String errorCampoInexistente(String campo, String lineaCompleta) {
		String colorError = config.obtenerColorError();
		String colorCodigo = "888888";

		return "<b style='color:#" + colorError + "'>Erro crítico: Campo inexistente.</b><br>"
				+ "O mod tentou acessar o campo <b style='color:#" + colorCodigo + "'>" + campo + "</b>, "
				+ "que não existe nesta versão do jogo ou de outro mod.<br>" + "<span style='color:#" + colorCodigo
				+ "; font-family:monospace;'>" + escapeHtml(lineaCompleta) + "</span>";
	}

	@Override
	public String nombre_error_campo_inexistente() {
		return "Campo Inexistente (NoSuchFieldError)";
	}

	@Override
	public String paso1_campo_inexistente() {
		return "1. Este erro geralmente ocorre quando um mod é incompatível com a versão atual do jogo ou de outro mod.";
	}

	@Override
	public String paso2_campo_inexistente() {
		return "2. Atualize todos os mods afetados. Se o problema persistir, entre em contato com o autor do mod que gerou o erro.";
	}

	@Override
	public String mensajeAyudar() {
		String iconoCompartir = Statics.carpeta.resolve("imagenes").resolve("boton_compartir_icon.png").toAbsolutePath()
				.toUri().toString();

		String colorTexto = Config.obtenerInstancia().obtenerColorInfo();

		return "" + "<div style='color:" + colorTexto + ";'>" + "  <strong>Precisa de ajuda?</strong><br>"
				+ "  Se você não sabe como corrigir ou a razão não está aqui, pode obter ajuda em nossas redes sociais. "
				+ "  Use o botão <img src='" + iconoCompartir
				+ "' alt='Compartilhar' style='height:12px;vertical-align:middle;'/> "
				+ "  <strong>Compartilhar</strong> para obter links dos registros e resultados para nossa equipe. "
				+ "  Se você é criador de modpack ou uma corporação, edite <code>crash_detector/plantilla.htm</code> "
				+ "  para personalizar os links da sua equipe." + "</div>";
	}

	@Override
	public String restablecerPlantilla() {
		return "Redefinir Modelo";
	}

	@Override
	public String restablecer() {
		return "Redefinir";
	}

	@Override
	public String restablecerImagenMensjae(String nombreImagen) {
		return "Redefinir " + nombreImagen + " para os valores padrão?";
	}

	@Override
	public String restablecerPlantillaMensaje() {
		return "Redefinir modelo para os valores padrão?";
	}

	@Override
	public String faltar_de_clases_azurelib() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Faltando classes do AzureLib. Se você já tem o AzureLib, por favor instale uma versão anterior a 8 de outubro de 2025. Era comum. Se você não tem o AzureLib, instale a versão atual.</b>";
	}

	@Override
	public String errorHealightINT() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "O mod <code>healight</code> está causando um erro crítico: <code>java.lang.NoSuchFieldError: INT</code>. "
				+ "Esse erro ocorre porque o mod tenta acessar um campo que já não existe na versão MCForge 47.10 do Minecraft 1.20+. "
				+ "O jogo não pode iniciar devido a esse problema.</b>";
	}

	@Override
	public String solucionHealightINT() {
		return "• Remova ou atualize o mod <code>healight</code>. "
				+ "A versão atual não é compatível com o MinecraftForge 47.10 para 1.20.1. "
				+ "Procure uma versão mais recente do mod ou considere usar uma alternativa.";
	}

	@Override
	public String nombreErrorHealightINT() {
		return "Erro crítico: healight - Campo 'INT' não encontrado";
	}

	@Override
	public String errorMetodoAbstractoNoImplementadoDetallado(String clase, String metodo, String interfaz,
			String origen) {
		String colorError = config.obtenerColorError();
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(colorError).append(";'>").append("A classe <code>").append(clase)
				.append("</code> não implementa o método necessário:<br>").append("<code>").append(metodo)
				.append("</code><br>").append("da interface <code>").append(interfaz).append("</code>.");

		if (!origen.isEmpty()) {
			sb.append("<br><br>Mod ou arquivo suspeito: <code>").append(origen).append("</code>.");
		}

		sb.append("</b>");
		return sb.toString();
	}

	@Override
	public String solucionMetodoAbstractoNoImplementado() {
		return "• Esse erro ocorre quando um mod implementa uma interface mas omite um método obrigatório. "
				+ "Atualize <b>ambos os mods</b> envolvidos (o que define a interface e o que a implementa). "
				+ "Se você não sabe quais são, procure pelos nomes mostrados na mensagem de erro.";
	}

	@Override
	public String nombreErrorMetodoAbstractoNoImplementado() {
		return "Método de Interface Não Implementado (AbstractMethodError)";
	}

	@Override
	public String errorMetadataAnimacionEnServidor() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Um mod está tentando carregar uma classe do <b>lado do cliente</b> "
				+ "(<code>AnimationMetadataSection</code>) em um <b>servidor dedicado</b>, o que é impossível. "
				+ "Esse erro geralmente ocorre quando um mod não separa corretamente seu código entre cliente e servidor. "
				+ "A presença do <code>ModernFix</code> pode expor esse problema, embora não seja a causa direta.</b>";
	}

	@Override
	public String solucionErrorMetadataAnimacionEnServidor() {
		return "• <b>Solução rápida:</b> Remova temporariamente o <code>ModernFix</code> para confirmar se o servidor inicia. "
				+ "Se funcionar, o problema está em outro mod que carrega classes do cliente no servidor.<br>"
				+ "• <b>Solução permanente:</b> Identifique o mod culpado (procure mods com recursos animados, texturas personalizadas ou bibliotecas gráficas) e atualize-o ou remova-o.<br>";
	}

	@Override
	public String nombreErrorMetadataAnimacionEnServidor() {
		return "Classe do cliente carregada no servidor (AnimationMetadataSection)";
	}

	@Override
	public String errorConfiguracionConnectorCorrupta() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "O arquivo de configuração de um mod do <code>Sinytra Connector</code> está corrompido. "
				+ "Isso geralmente ocorre quando o arquivo é preenchido com caracteres nulos (<code>\\u0000</code>) "
				+ "devido a um encerramento inesperado do jogo, falhas na gravação ou conflitos de mods.</b>";
	}

	@Override
	public String solucionConfiguracionConnectorCorrupta() {
		return "• Navegue até a pasta <code>config/</code> da sua instância do Minecraft.<br>"
				+ "• Localize e exclua os arquivos de configuração dos mods do connector.<br>"
				+ "• Reinicie o jogo: o Sinytra Connector gerará um novo arquivo de configuração limpo.";
	}

	@Override
	public String nombreErrorConfiguracionConnectorCorrupta() {
		return "Configuração do Sinytra Connector Corrompida";
	}

	@Override
	public String errorJarCorruptoConNombre(String nombreJar) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "O arquivo <code>" + nombreJar
				+ "</code> está corrompido ou incompleto.<br>"
				+ "O sistema não pode ler seu conteúdo porque o cabeçalho final do arquivo ZIP está faltando.<br>"
				+ "Esse erro geralmente ocorre após um download interrompido ou falha do launcher.</b>";
	}

	@Override
	public String nombreErrorJarCorruptoConNombre() {
		return "Arquivo JAR corrompido (com nome específico)";
	}

	@Override
	public String solucionJarCorrupto() {
		return "• <b>Exclua o arquivo corrompido</b> e baixe-o novamente da fonte oficial (CurseForge, MinecraftStorage, etc.).<br>"
				+ "• Se você usa um launcher como CurseForge, Technic ou Luna Pixel, considere mudar para <b>ATLauncher</b> ou <b>Prism Launcher</b>, "
				+ "que verificam melhor a integridade dos arquivos.<br>"
				+ "• Certifique-se de que sua conexão com a internet esteja estável durante o download.";
	}

	@Override
	public String errorCargaNBTMundoCorruptoConByte(String byteCorrupto) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Não foi possível carregar o mundo porque um de seus arquivos NBT está corrompido "
				+ "(por exemplo: <code>level.dat</code>, <code>playerdata/*.dat</code> ou chunks).<br>"
				+ "O erro específico é: <code>UTFDataFormatException: entrada malformada em torno do byte "
				+ byteCorrupto + "</code>.<br><br>" + "<b style='color:#" + config.obtenerColorAdvertencia() + ";'>"
				+ "⚠️ Antes de tentar qualquer reparo, faça um backup completo da pasta do mundo.</b><br><br>"
				+ "Você pode tentar reparar o arquivo corrompido usando um <b>editor NBT</b> como <a href='https://github.com/tryashtar/nbt-studio'>NBT Studio</a>.<br>"
				+ "Se o dano for grave, use um <b>editor hexadecimal</b> (como HxD) para inspecionar e corrigir bytes inválidos "
				+ "(somente se você tiver experiência com o formato NBT).<br>"
				+ "Como último recurso, restaure a partir de um backup ou use a função <i>reparar mundo</i> de mods como <code>FTB Backup</code>.</b>";
	}

	@Override
	public String solucionErrorCargaNBTMundoCorrupto() {
		return "• <b>Faça um backup completo da pasta do mundo</b> antes de tentar qualquer reparo.<br>"
				+ "• Use um editor NBT (como o NBT Studio) para abrir e corrigir o arquivo corrompido.<br>"
				+ "• Se falhar, inspecione o arquivo com um editor hexadecimal na posição do byte corrompido.<br>"
				+ "• Se não tiver experiência, restaure a partir de um backup recente.";
	}

	@Override
	public String nombreErrorCargaNBTMundoCorrupto() {
		return "Mundo corrompido: erro ao carregar dados NBT";
	}

	@Override
	public String problema_con_openAL() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Você tem um problema com o OpenAL. Às vezes os drivers Nouveau podem causar isso, mas às vezes a versão do OpenAL incluída na aplicação não é compatível com a versão da sua distribuição e você precisa usar a versão da sua distro. Isso é especialmente comum em distribuições baseadas em Red Hat e com mods de som como o Sound Physics Remastered. Veja este guia para mais ajuda: <a href='https://www.reddit.com/r/linux_gaming/comments/15zrzcw/how_to_fix_minecraft_sound_problems_using/' target='_blank'>Como corrigir problemas de som no Minecraft usando Linux</a>.</span>";
	}

	@Override
	public String errorArchivoBloqueadoPorOtroProceso() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "O servidor não pode iniciar porque um arquivo do mundo está bloqueado por outro processo.<br>"
				+ "Isso geralmente acontece se:<br>" + "• Já existe uma instância do servidor em execução.<br>"
				+ "• Um antivírus ou explorador de arquivos tem a pasta do mundo aberta.<br>"
				+ "• O processo anterior não foi fechado corretamente e deixou arquivos bloqueados.</b>";
	}

	@Override
	public String solucionErrorArchivoBloqueadoPorOtroProceso() {
		return "• <b>Feche todas as instâncias do servidor</b> (incluindo processos em segundo plano como javaw.exe).<br>"
				+ "• Se você usa um painel de hospedagem (como Multicraft), reinicie completamente o servidor pelo painel.<br>"
				+ "• <b>Desative temporariamente seu antivírus</b> se suspeitar que ele esteja bloqueando os arquivos.<br>"
				+ "• Em sistemas locais, feche qualquer janela do Explorador de Arquivos que mostre a pasta do mundo.<br>"
				+ "• Se o problema persistir, exclua manualmente o arquivo <code>session.lock</code> dentro da pasta do mundo (somente se tiver certeza de que não há outro servidor ativo).";
	}

	@Override
	public String nombreErrorArchivoBloqueadoPorOtroProceso() {
		return "Arquivo do mundo bloqueado por outro processo";
	}

	@Override
	public String errorClaseFinalExtendida(String claseHija, String clasePadreFinal) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "O mod tentou estender a classe <code>"
				+ clasePadreFinal + "</code>, " + "mas essa classe agora é <b>final</b> e não pode ser herdada.<br>"
				+ "A classe problemática é: <code>" + claseHija + "</code>.<br><br>"
				+ "Isso geralmente ocorre quando um mod foi compilado para uma versão anterior do Minecraft ou de outro mod base, "
				+ "que marcou classes como <code>final</code> em versões recentes.</b>";
	}

	@Override
	public String solucionErrorClaseFinalExtendida() {
		return "• <b>Atualize todos os mods envolvidos</b>, especialmente aqueles que possam estar relacionados ao mod base mencionado.<br>"
				+ "• Se o problema persistir, procure uma versão do mod compatível com sua versão atual do Minecraft e suas dependências.<br>"
				+ "• Em alguns casos, remover temporariamente o mod que contém a classe filha pode ajudar a confirmar a causa.";
	}

	@Override
	public String nombreErrorClaseFinalExtendida() {
		return "Tentativa de herdar de uma classe final";
	}

	@Override
	public String errorRubidiumObsoletoConIris() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Você está usando <b>Rubidium</b> (um fork obsoleto do Sodium para Forge) junto com <b>Iris ou Oculus</b>.<br>"
				+ "Em versões recentes do Minecraft (1.19.2+), "
				+ "o Rubidium não acompanhou as atualizações do Sodium e suas dependências apresentaram problemas.<br><br>"
				+ "Este erro também pode ocorrer se houver um conflito entre mods de desempenho (Sodium, Rubidium, Embeddium, Bedium, Xeonium, etc.) ou Iris Shaders com outro mod.</b>";
	}

	@Override
	public String solucionRubidiumObsoletoConIris() {
		return "• <b>Remova o Rubidium</b> da sua pasta <code>mods</code>.<br>"
				+ "• <b>Instale o <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a></b>, "
				+ "o fork ativo e compatível do Sodium para Forge que suporta Iris/Oculus em 1.20+.<br>"
				+ "• Certifique-se de não ter mais de um fork do Sodium instalado ao mesmo tempo (ex: Rubidium + Embeddium).<br>"
				+ "• Se você estiver usando Oculus em vez de Iris, verifique se ele também é compatível com sua versão de Forge e Embeddium.";
	}

	@Override
	public String nombreErrorRubidiumObsoletoConIris() {
		return "Rubidium obsoleto com Iris/Oculus (OptionInstance é final)";
	}

	@Override
	public String errorVoiceChatPuertoOcupado() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "O mod <code>Simple Voice Chat</code> não consegue iniciar seu servidor de voz porque "
				+ "a porta UDP já está em uso ou o endereço IP configurado é inválido.<br>"
				+ "Isso não impede o jogo de iniciar, mas desativa a funcionalidade de chat de voz.</b>";
	}

	@Override
	public String solucionErrorVoiceChatPuertoOcupado() {
		return "• <b>Feche qualquer outra instância do Minecraft</b> ou aplicativo que esteja usando a porta UDP 24454.<br>"
				+ "• Se você estiver em um servidor, certifique-se de que <b>nenhum outro serviço</b> esteja usando essa porta.<br>"
				+ "• Nas configurações do mod (<code>config/voicechat/</code>), mude a porta UDP para uma livre (por exemplo, 24455).<br>"
				+ "• Se estiver usando um endereço IP personalizado, verifique se está correto ou deixe em branco para usar o padrão.";
	}

	@Override
	public String nombreErrorVoiceChatPuertoOcupado() {
		return "Chat de Voz: porta UDP ocupada ou IP inválido";
	}

	@Override
	public String errorBlockItemNuloCreate(String nombreBlockItem) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "O BlockItem <code>" + nombreBlockItem
				+ "</code> tem um bloco nulo.<br>"
				+ "Esse erro geralmente ocorre em <b>addons do Create</b> (como <code>dndecor</code>, <code>createdeco</code>) "
				+ "quando há conflitos com <code>Amendments</code>, <code>Moonshine</code> ou inicialização incorreta de blocos.<br>"
				+ "<b>Nota:</b> Esse não é um erro direto do Amendments, mas um sintoma de um problema mais profundo no carregamento do registro.</b>";
	}

	@Override
	public String solucionErrorBlockItemNuloCreate() {
		return "• <b>Atualize todos os mods relacionados:</b> Create, Amendments, Moonshine e qualquer addon (especialmente <code>dndecor</code> e <code>createdeco</code>).<br>"
				+ "• Se o problema persistir, <b>remova temporariamente os addons do Create</b> um por um para identificar o culpado.<br>"
				+ "• Certifique-se de que <b>Amendments e Moonshine sejam compatíveis</b> com sua versão do Create e do Forge.<br>"
				+ "• Verifique se há versões beta ou forks atualizados dos addons problemáticos.";
	}

	@Override
	public String nombreErrorBlockItemNuloCreate() {
		return "BlockItem nulo em addon do Create";
	}

	@Override
	public String modIncompatibleConCargadorActivo(List<String> mods) {
		StringBuilder sb = new StringBuilder();
		sb.append("<b style='color:#").append(config.obtenerColorAdvertencia()).append(";'>").append(
				"Foram encontrados mods que não pertencem a nenhuma plataforma ativa (Forge, Fabric, etc.):<ul>");
		for (String mod : mods) {
			sb.append("<li><code>").append(mod).append("</code></li>");
		}
		sb.append("</ul>Isto geralmente ocorre quando:<br>")
				.append("• Mods de <b>Fabric e Forge</b> são misturados na mesma pasta.<br>")
				.append("• Um mod é instalado para uma versão incompatível do Minecraft.<br>")
				.append("• O mod está corrompido ou não é um arquivo JAR válido.</b>");
		return sb.toString();
	}

	@Override
	public String solucionModIncompatibleConCargadorActivo() {
		return "• <b>Verifique se todos os mods são para a mesma plataforma</b> (Forge <b>ou</b> Fabric, não ambos).<br>"
				+ "• Use a <b>árvore de mods</b> para identificar qual plataforma cada arquivo é detectado.<br>"
				+ "• Remova qualquer mod que você não reconheça ou que seja de uma plataforma diferente.<br>"
				+ "• Se você usa um launcher como CurseForge ou Prism, certifique-se de que o perfil esteja configurado corretamente.";
	}

	@Override
	public String nombreModIncompatibleConCargadorActivo() {
		return "Mod incompatível com carregador ativo";
	}

	@Override
	public String errorCreacionModeloFallida(String modid, String nombreModelo) {
		return "<b style='color:#" + config.obtenerColorError() + ";'>" + "Falha ao criar o modelo <code>" + modid + ":"
				+ nombreModelo + "</code>.<br>" + "Isso indica que o mod <code>" + modid
				+ "</code> possui recursos corrompidos, ausentes "
				+ "ou incompatíveis com sua versão do Minecraft.</b>";
	}

	@Override
	public String solucionErrorCreacionModeloFallida() {
		return "• <b>Atualize o mod</b> para a versão mais recente compatível com sua instância.<br>"
				+ "• Se estiver usando uma versão de desenvolvimento ou personalizada, volte para a versão oficial.<br>"
				+ "• Verifique se o arquivo JAR não está corrompido (reinstale-o).<br>"
				+ "• Se o problema persistir, relate o erro ao autor do mod incluindo este log.";
	}

	@Override
	public String nombreErrorCreacionModeloFallida() {
		return "Falha ao criar modelo de recurso";
	}

	@Override
	public String conflictoMoonlightIceberg() {
		return "<b style='color:#" + config.obtenerColorError() + ";'>"
				+ "Foi detectado um conflito crítico entre os mods <code>Moonlight</code> e <code>Iceberg</code>.<br>"
				+ "Ambos tentam registrar sistemas de recarga de recursos de forma incompatível, "
				+ "o que causa uma falha do OpenGL por falta de um contexto gráfico válido.<br>"
				+ "Esse problema é comum ao usar versões do Forge que incluem adaptadores para mods do Fabric.</b>";
	}

	@Override
	public String solucionConflictoMoonlightIceberg() {
		return "• <b>Atualize ambos os mods</b> para as últimas versões compatíveis com sua versão do Forge.<br>"
				+ "• Se o problema persistir, <b>remova temporariamente o Iceberg</b>, pois o Moonlight geralmente é uma dependência mais crítica para outros mods.<br>"
				+ "• Certifique-se de não ter versões duplicadas ou misturadas do Forge/Fabric desses mods.<br>"
				+ "• Verifique se algum outro mod (como Supplementaries, Citadel, etc.) já inclui funcionalidade do Iceberg internamente.";
	}

	@Override
	public String nombreConflictoMoonlightIceberg() {
		return "Conflito crítico: Moonlight vs Iceberg (OpenGL sem contexto)";
	}

	@Override
	public String instantanea() {
		return "Instantâneo";
	}

	@Override
	public Object desdeUltimaInstantanea() {
		return "Desde o último instantâneo";
	}

	@Override
	public String seleccionarUnArchivo() {
		return "Selecionar um arquivo";
	}

	@Override
	public String instantaneaCreadaCorrectamente() {
		return "Instantâneo criado com sucesso";
	}

	@Override
	public String errorCreandoInstantanea() {
		return "Erro ao criar o instantâneo";
	}

	@Override
	public String consejo() {
		return "Dica";
	}

	@Override
	public String resultadoMuestra() {
		return "Mostrar Resultado";
	}

	@Override
	public String historaDeModsDesc() {
		return "<html>" + "<body style='font-family: sans-serif; font-size: 12px;'>"
				+ "  <b>Dica:</b> Selecione dois arquivos de histórico para comparar a lista de mods. "
				+ "  O resultado mostra <span style='color:%s;'>adicionados (+)</span> e "
				+ "  <span style='color:%s;'>removidos (&#8722;)</span> com base em nomes normalizados. "
				+ "  Use o botão 'Instantâneo' para criar uma cópia de um arquivo existente com a extensão .instantanea."
				+ "</body>" + "</html>";
	}

	@Override
	public String texto_de_boton_compartir_markdown() {
		return "Obter Links de Logs como Markdown sem Relatório";
	}

	@Override
	public String titulo_configuracion() {
		return "Configuração";
	}

	@Override
	public String columna_url() {
		return "URL";
	}

	@Override
	public String error_inesperado_al_compartir() {
		return "Erro inesperado ao compartilhar.";
	}

	@Override
	public String error_inesperado_al_generar_enlaces() {
		return "Erro inesperado ao gerar links.";
	}

	@Override
	public String error_inesperado_al_procesar_boton() {
		return "Erro inesperado ao processar botão.";
	}

	@Override
	public String sin_archivo_para_abrir() {
		return "Nenhum arquivo associado para abrir.";
	}

	@Override
	public String archivo_no_existe_prefijo() {
		return "O arquivo não existe:\n";
	}

	@Override
	public String no_se_pudo_editar_se_copia_ruta() {
		return "Não foi possível abrir no editor.\nO caminho será copiado para a área de transferência.";
	}

	@Override
	public String no_se_pudo_abrir_se_copia_ruta() {
		return "Não foi possível abrir o arquivo; o caminho foi copiado para a área de transferência.";
	}

	@Override
	public String escritorio_no_soportado_se_copia_ruta() {
		return "Área de trabalho não suportada; o caminho foi copiado para a área de transferência.";
	}

	@Override
	public String limite_de_solicitudes() {
		return "Você está enfrentando um limite de solicitações. Tente usar outro site de registro ou outra API de registro.";
	}

	@Override
	public String texto_de_boton_compartir_enlace() {
		return "Compartilhar Link";
	}

	@Override
	public String infoDeTrazos() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Corrigir as partes superiores dos troncos é a principal prioridade. " + "O formato é Nível, Linha. "
				+ "Todos os registros têm um sistema de numeração. " + Verificaciones.nl_html
				+ "Geralmente, você precisa procurar nos níveis mais baixos em todos os registros; rastros com níveis altos geralmente são falsos positivos. "
				+ "É importante usar sua habilidade de ler na console, pois a análise de rastros não é perfeita quando há muitos rastros."
				+ "</b>";
	}

	// --- Localizador de Canary de Mandado (Warrant Canary) ---
	/**
	 * Texto do botão para o localizador de canary de mandado. Exemplo: "Localizador
	 * de canary de mandado"
	 */
	@Override
	public String buscador_canario_de_orden_label() {
		return "Localizador de Canary de Mandado";
	}

	/**
	 * Mensagem exibida na caixa de diálogo informando que o recurso estará
	 * disponível em breve.
	 */
	@Override
	public String buscador_canario_de_orden_mensaje_proximamente() {
		return "Este recurso estará disponível em breve.";
	}

	/**
	 * Título da caixa de diálogo que informa sobre a disponibilidade futura do
	 * localizador de canary de mandado.
	 */
	@Override
	public String buscador_canario_de_orden_titulo_proximamente() {
		return "Em Breve";
	}

	@Override
	public String nombre_de_mods_incompatibles_crash_assistant() {
		return "Mods Incompatíveis com o Crash Assistant (Falso)";
	}

	@Override
	public String nombre_de_modpack_incompatible_crash_assistant() {
		return "Mod Incompatível com Modpack usando CrashAssistant";
	}

	@Override
	public String advertenciaCrashAssistantModpackIncompatibleFalso() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O Crash Assistant possui uma lista de mods que ele diz serem incompatíveis, mas não temos evidências disso e o erro está apenas em inglês. Se você quiser jogar com esses mods, pode editar o arquivo <code>config/crash_assistant/config.toml</code> e alterar <code>enabled = true</code> na seção [compatibility] para <code>enabled = false</code>.</b>";
	}

	@Override
	public String advertenciaCrashAssistantModsIncompatibles() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O Crash Assistant tem a capacidade de dizer que mods são incompatíveis, mas às vezes isso é incorreto e a mensagem de erro está apenas em um idioma. Se você quiser usar esses mods, pode editar o arquivo <code>config/crash_assistant/problematic_mods_config.json</code> e mudar <code>should_crash_on_startup</code> de <code>true</code> para <code>false</code>.</b>";
	}

	@Override
	public String errorDependenciaSimple(String modId, String dependencia, String actual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Erro: O mod '" + modId + "' requer o mod '"
				+ dependencia + "'. Atualmente, " + actual + "." + "</span>";
	}

	@Override
	public String errorDependenciaNoInstalada(String modId, String dependencia, String requerido) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Erro: O mod '" + modId
				+ "' requer a versão '" + requerido + "' ou superior do '" + dependencia
				+ "', mas o mod não está instalado." + "</span>";
	}

	// Na classe MonitorDePID.idioma (adicione este método)
	public String errorSuperbWarfareIncompatible(String modId, String dependencia, String versionActual) {
		return "<span style='color:#" + config.obtenerColorError() + "'>" + "Erro: O mod '" + modId
				+ "' é incompatível com a versão atual de '" + dependencia + "'. "
				+ "Você deve remover o mod 'Iris/Oculus & GeckoLib Compat', pois ele é incompatível com o Superb Warfare e não funciona com a versão mais recente do GeckoLib. "
				+ "Versão atual: " + versionActual + "</span>";
	}

	public String fallo_ejecucion_tarea_descripcion(String clase) {
		return "Erro: Falha ao executar a tarefa para a classe '" + clase + "'. "
				+ "Esse erro é comum com mods que não são compatíveis entre si ou que têm conflitos com outros mods instalados.";
	}

	public String nombre_fallos_ejecucion_tareas() {
		return "Falhas na execução de tarefas";
	}

	public String recomendacion_fallos_ejecucion() {
		return "Esse tipo de erro geralmente ocorre quando há incompatibilidades entre mods. "
				+ "Especialmente comum com mods que não funcionam corretamente com o ConnectorMod.";
	}

	public String info_clase_problematica() {
		return "Classe problemática:";
	}

	public String ver_en_log() {
		return "Ver no Log";
	}

	public String no_se_encontraron_clases_problema() {
		return "Nenhuma classe específica com problemas de execução foi encontrada.";
	}

	@Override
	public String errorConflictoOptiFineEMF() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre OptiFine e Entity Model Features (EMF). "
				+ "Esses mods não são compatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEMF() {
		return "Conflito entre OptiFine e Entity Model Features";
	}

	@Override
	public String pasoConflictoOptiFineEMF() {
		return "Desinstale o OptiFine ou o Entity Model Features, pois eles não são compatíveis entre si.";
	}

	@Override
	public String errorConflictoOptiFineFusion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre OptiFine e Fusion. "
				+ "Esses mods não são compatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineFusion() {
		return "Conflito entre OptiFine e Fusion";
	}

	@Override
	public String pasoConflictoOptiFineFusion() {
		return "Desinstale o OptiFine ou o Fusion, pois eles não são compatíveis entre si.";
	}

	@Override
	public String errorConflictoFlywheelSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "O Flywheel (necessário pelo Create) precisa do Sodium 0.6.0-beta.2 ou superior. O Rubidium é 0.5.3. "
				+ "Considere usar o <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> como alternativa."
				+ "</b>";
	}

	@Override
	public String nombreDeConflictoFlywheelSodium() {
		return "Conflito entre Flywheel e versão do Sodium";
	}

	@Override
	public String pasoConflictoFlywheelSodium() {
		return "Atualize o Sodium para 0.6.0-beta.2 ou superior, ou instale o <a href='https://www.curseforge.com/minecraft/mc-mods/embeddium'>Embeddium</a> como uma alternativa compatível.";
	}

	@Override
	public String errorConflictoOptiFineEpicFight() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre OptiFine e Epic Fight. "
				+ "Esses mods não são compatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEpicFight() {
		return "Conflito entre OptiFine e Epic Fight";
	}

	@Override
	public String pasoConflictoOptiFineEpicFight() {
		return "Desinstale o OptiFine ou o Epic Fight, pois eles não são compatíveis entre si.";
	}

	@Override
	public String errorConflictoOptiFineRubidium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre OptiFine e Rubidium. "
				+ "Esses mods são incompatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineRubidium() {
		return "Conflito entre OptiFine e Rubidium";
	}

	@Override
	public String pasoConflictoOptiFineRubidium() {
		return "Desinstale OptiFine ou Rubidium, pois eles são incompatíveis entre si.";
	}

	@Override
	public String errorFreeCamServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "FreeCam está tentando carregar em um servidor dedicado, mas é compatível apenas com o cliente. "
				+ "Remova FreeCam do servidor ou certifique-se de que ele está instalado apenas no cliente." + "</b>";
	}

	@Override
	public String nombreDeErrorFreeCamServidor() {
		return "FreeCam em servidor dedicado";
	}

	@Override
	public String pasoErrorFreeCamServidor() {
		return "Remova FreeCam do servidor dedicado, pois ele deve ser instalado apenas no cliente.";
	}

	@Override
	public String errorEntityTextureFeaturesServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Entity Texture Features (ETF) está tentando carregar em um servidor dedicado, mas é compatível apenas com o cliente. "
				+ "Remova ETF do servidor ou certifique-se de que ele está instalado apenas no cliente." + "</b>";
	}

	@Override
	public String nombreDeErrorEntityTextureFeaturesServidor() {
		return "Entity Texture Features em servidor dedicado";
	}

	@Override
	public String pasoErrorEntityTextureFeaturesServidor() {
		return "Remova Entity Texture Features do servidor dedicado, pois ele deve ser instalado apenas no cliente.";
	}

	@Override
	public String errorEULANoAceptado() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Você deve aceitar o EULA do Minecraft para executar o servidor. "
				+ "Edite o arquivo eula.txt e mude 'eula=false' para 'eula=true'." + "</b>";
	}

	@Override
	public String nombreDeErrorEULANoAceptado() {
		return "EULA do Minecraft não aceito";
	}

	@Override
	public String pasoErrorEULANoAceptado() {
		return "Edite o arquivo eula.txt na pasta do servidor e mude 'eula=false' para 'eula=true'.";
	}

	@Override
	public String errorOptiFineServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "OptiFine está tentando carregar em um servidor dedicado, mas é compatível apenas com o cliente. "
				+ "Remova OptiFine do servidor ou certifique-se de que ele está instalado apenas no cliente." + "</b>";
	}

	@Override
	public String nombreDeErrorOptiFineServidor() {
		return "OptiFine em servidor dedicado";
	}

	@Override
	public String pasoErrorOptiFineServidor() {
		return "Remova o OptiFine do servidor dedicado, pois ele deve ser instalado apenas no cliente. Esse problema também costuma ocorrer devido à instalação de uma versão do OptiFine para a versão incorreta do Minecraft ou a um conflito entre outro mod e o OptiFine.";
	}

	@Override
	public String errorIronSpellbooksVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Iron's Spellbooks está marcado incorretamente para 1.20.1, mas usa métodos do 1.21.1. "
				+ "O mod está tentando usar ResourceLocation.fromNamespaceAndPath, que não existe no 1.20.1." + "</b>";
	}

	@Override
	public String nombreDeErrorIronSpellbooksVersion() {
		return "Erro de versão no Iron's Spellbooks";
	}

	@Override
	public String pasoErrorIronSpellbooksVersion() {
		return "Certifique-se de estar usando a versão correta do Iron's Spellbooks compatível com sua versão do Minecraft.";
	}

	@Override
	public String errorConflictoOptiFineEmbeddium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre OptiFine e Embeddium. "
				+ "Esses mods são incompatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoOptiFineEmbeddium() {
		return "Conflito entre OptiFine e Embeddium";
	}

	@Override
	public String pasoConflictoOptiFineEmbeddium() {
		return "Desinstale OptiFine ou Embeddium, pois eles são incompatíveis entre si.";
	}

	@Override
	public String noPuedeAnalizarJSON() {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>É comum com mods conflitantes de geração de mundo, especialmente Terralinth, AmplifiedNether, Nullscape e Incendium, e outros mods de geração de mundo. Também pode ser necessário instalar um mod ausente.</span>";
	}

	@Override
	public String errorControllableServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Controllable está tentando carregar em um servidor dedicado, mas é compatível apenas com o cliente. "
				+ "Remova Controllable do servidor ou certifique-se de que ele está instalado apenas no cliente."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorControllableServidor() {
		return "Controllable em servidor dedicado";
	}

	@Override
	public String pasoErrorControllableServidor() {
		return "Remova Controllable do servidor dedicado, pois ele deve ser instalado apenas no cliente.";
	}

	@Override
	public String errorSupplementariesCargaServidor() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Supplementaries está causando um erro que impede a inicialização do servidor. "
				+ "O mod tem problemas com o registro de comportamentos de fogo que causam uma falha durante o carregamento dos datapacks."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorSupplementariesCargaServidor() {
		return "Supplementaries impede a inicialização do servidor";
	}

	@Override
	public String pasoErrorSupplementariesCargaServidor() {
		return "Tente atualizar o Supplementaries para a versão mais recente ou desative-o temporariamente para permitir a inicialização do servidor.";
	}

	@Override
	public String errorGroovyModloaderModuloFaltante() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Groovy Modloader (GML) encontrou um problema com módulos Jackson ausentes. "
				+ "Alguns mods, como Valkyrien Skies, podem causar este erro por não incluírem todas as dependências necessárias."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorGroovyModloaderModuloFaltante() {
		return "Módulo Jackson ausente no Groovy Modloader";
	}

	@Override
	public String pasoErrorGroovyModloaderModuloFaltante() {
		return "Remova o Groovy Modloader e mods relacionados, como Valkyrien Skies, que possam causar conflitos de dependências.";
	}

	@Override
	public String errorEveryCompatNombreInvalido() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Every Compat encontrou um nome inválido de bloco de madeira. "
				+ "Every Compat geralmente tem muitos problemas. Não o use!" + "</b>";
	}

	@Override
	public String nombreDeErrorEveryCompatNombreInvalido() {
		return "Nome inválido no Every Compat";
	}

	@Override
	public String pasoErrorEveryCompatNombreInvalido() {
		return "Verifique os pacotes de recursos ou mods que usam Every Compat, pois podem conter nomes de blocos inválidos.";
	}

	@Override
	public String errorCodigo1073741819() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um código de erro (-1073741819) que pode ser causado por overlays como GameCaster da Razer, Discord, OBS Studio ou problemas com drivers da NVIDIA."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCodigo1073741819() {
		return "Código de erro -1073741819";
	}

	@Override
	public String pasoErrorCodigo1073741819() {
		return "Tente desativar overlays como GameCaster, Discord ou OBS Studio e verifique se seus drivers da NVIDIA estão atualizados.";
	}

	@Override
	public String errorImmersiveTooltipsSinDependencia() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Immersive Tooltips requer Immersive Messages como dependência, mas não está instalado. "
				+ "Instale Immersive Messages para que Immersive Tooltips funcione corretamente." + "</b>";
	}

	@Override
	public String nombreDeErrorImmersiveTooltipsSinDependencia() {
		return "Immersive Tooltips sem dependência";
	}

	@Override
	public String pasoErrorImmersiveTooltipsSinDependencia() {
		return "Instale Immersive Messages, pois é uma dependência necessária para o Immersive Tooltips.";
	}

	@Override
	public String errorMedievalOriginsCast() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Medieval Origins tem um problema de compatibilidade com Apoli Mod onde ItemStack não pode ser convertido (cast) para EntityLinkedItemStack. "
				+ "Isso é comum em versões posteriores à 6.6.0. Considere usar uma versão anterior ou alternar entre versões do Fabric e Forge."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorMedievalOriginsCast() {
		return "Erro de conversão (cast) no Medieval Origins";
	}

	@Override
	public String pasoErrorMedievalOriginsCast() {
		return "Use uma versão do Medieval Origins 6.6.0 ou anterior, ou tente alternar entre as versões Fabric e Forge do mod.";
	}

	@Override
	public String errorReignOfNetherMusicManager() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Reign of Nether está causando um erro com um Registry Object ausente no MusicManager. "
				+ "Esse problema está relacionado ao mixin do MusicManager do Reign of Nether." + "</b>";
	}

	@Override
	public String nombreDeErrorReignOfNetherMusicManager() {
		return "Erro do MusicManager no Reign of Nether";
	}

	@Override
	public String pasoErrorReignOfNetherMusicManager() {
		return "Tente atualizar o Reign of Nether ou removê-lo temporariamente para resolver o erro.";
	}

	@Override
	public String errorYesSteveModelLinux() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "YesSteveModel suporta o servidor YSM apenas no Linux ou Android. "
				+ "Esse problema foi corrigido em versões mais recentes a partir de 23 de novembro de 2025 no Modrinth."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorYesSteveModelLinux() {
		return "YesSteveModel incompatível com Linux";
	}

	@Override
	public String pasoErrorYesSteveModelLinux() {
		return "Atualize o YesSteveModel para uma versão mais recente no Modrinth, pois o problema foi corrigido após 23 de novembro.";
	}

	@Override
	public String errorConflictoMovingElevatorsOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre Moving Elevators e OptiFine. "
				+ "Esses mods são incompatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoMovingElevatorsOptiFine() {
		return "Conflito entre Moving Elevators e OptiFine";
	}

	@Override
	public String pasoConflictoMovingElevatorsOptiFine() {
		return "Desinstale OptiFine ou Moving Elevators, pois eles são incompatíveis entre si.";
	}

	@Override
	public String errorConflictoFabricAPIOptiFine() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito crítico entre Fabric API (fabric-resource-loader-v0) e OptiFine. "
				+ "Esses mods são incompatíveis e causam uma falha de injeção que impede o início do jogo." + "</b>";
	}

	@Override
	public String nombreDeConflictoFabricAPIOptiFine() {
		return "Conflito entre Fabric API e OptiFine";
	}

	@Override
	public String pasoConflictoFabricAPIOptiFine() {
		return "Desinstale o OptiFine ou atualize o Fabric API para uma versão compatível.";
	}

	@Override
	public String errorModLauncherTransformationService(String claseProveedor) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Um mod possui um ITransformationService defeituoso que não pode ser instanciado: " + claseProveedor
				+ ". " + "Esse mod deve ser removido para permitir a inicialização do jogo." + "</b>";
	}

	@Override
	public String nombreDeErrorModLauncherTransformationService() {
		return "ITransformationService defeituoso";
	}

	@Override
	public String pasoErrorModLauncherTransformationService(String claseProveedor) {
		return "Remova o mod que contém a classe " + claseProveedor
				+ ", pois ele possui um ITransformationService defeituoso.";
	}

	@Override
	public String errorVersionInvalidaMod(String version) {
		return "<span style='color:#" + config.obtenerColorError()
				+ "'>Um mod possui uma especificação de versão inválida. "
				+ "A versão deve estar envolvida por colchetes. "
				+ "Você pode usar o utilitário grep/greprf do painel lateral buscando a versão </span>" + version
				+ "<span style='color:#" + config.obtenerColorError()
				+ "'> para identificar qual mod tem o problema.</span>";
	}

	@Override
	public String nombreDeErrorVersionInvalidaMod() {
		return "Versão inválida no mod";
	}

	@Override
	public String pasoErrorVersionInvalidaMod() {
		return "Use o utilitário grep/greprf do painel lateral para buscar a versão problemática e encontrar o mod que a contém.";
	}

	@Override
	public String errorStackSmashingDetected() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um erro de stack smashing que encerrou o processo. "
				+ "Isso pode ser causado por problemas com Early Window no Forge/NeoForge/PillowMC ou com LWJGL 3.2.2 e versões mais recentes."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorStackSmashingDetected() {
		return "Stack Smashing Detectado";
	}

	@Override
	public String pasoErrorStackSmashingDetected() {
		return "Verifique as configurações do Early Window e considere usar uma versão diferente do LWJGL ou revisar os mods relacionados à janela inicial.";
	}

	@Override
	public String errorVersionClaseGregTechEasyCore() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "GregTechEasyCore é apenas para um modpack específico e não deve ser usado em instalações gerais, pois causa um problema."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorVersionClaseGregTechEasyCore() {
		return "GregTechEasyCore com versão incompatível do Java";
	}

	@Override
	public String pasoErrorVersionClaseGregTechEasyCore() {
		return "Remova o GregTechEasyCore, pois ele é apenas para um modpack específico e não é compatível com sua instalação geral.";
	}

	@Override
	public String errorConflictoMoniLabsConnectorExtras() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito entre MoniLabs e Connector Extras relacionado às modificações do KubeJS. "
				+ "Esses mods são incompatíveis em suas modificações do KubeJS." + "</b>";
	}

	@Override
	public String nombreDeConflictoMoniLabsConnectorExtras() {
		return "Conflito entre MoniLabs e Connector Extras";
	}

	@Override
	public String pasoConflictoMoniLabsConnectorExtras() {
		return "Tente desinstalar um dos mods (MoniLabs ou Connector Extras), pois há conflito em suas modificações do KubeJS.";
	}

	@Override
	public String errorCompatibilidadIrisDH() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "O Iris requer o Distant Horizons [2.0.4] ou a DH API versão [1.1.0] ou superior. "
				+ "Consulte o guia de compatibilidade em https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e para resolver o problema."
				+ "</b>";
	}

	@Override
	public String nombreDeErrorCompatibilidadIrisDH() {
		return "Compatibilidade entre Iris e Distant Horizons";
	}

	@Override
	public String pasoErrorCompatibilidadIrisDH() {
		return "Consulte o guia de compatibilidade em https://gist.github.com/Steveplays28/52db568f297ded527da56dbe6deeec0e e atualize o Iris e o Distant Horizons para versões compatíveis.";
	}

	@Override
	public String errorConflictoChunkyDistantHorizons() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito de inicialização entre Chunky e Distant Horizons: Distant Horizons tentou usar Chunky antes de ele terminar de carregar." + "</b>";
	}

	@Override
	public String nombreDeConflictoChunkyDistantHorizons() {
		return "Conflito de inicialização entre Chunky e Distant Horizons";
	}

	@Override
	public String pasoConflictoChunkyDistantHorizons() {
		return "Atualize Chunky e Distant Horizons para versões compatíveis. Se o problema persistir, verifique a compatibilidade da ordem de carregamento ou remova um dos mods.";
	}

	@Override
	public String faltar_de_clases_minecraft() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do Minecraft. Possíveis razões:</b>" + "<ul>"
				+ "<li>Você tem mods para outras versões do jogo. Você pode usar o <a href='https://wagyourtail.xyz/Projects/MinecraftMappingViewer' target='_blank'>MinecraftMappingViewer</a> para verificar se a classe existe na sua versão.</li>"
				+ "<li>Você tem uma instalação corrompida do Minecraft (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "<li>Você tem um coremod defeituoso (se um coremod falhar, pode bloquear o carregamento da classe).</li>"
				+ "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_dangerzone() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do DangerZone. Possíveis razões:</b>" + "<ul>"
				+ "<li>Você tem mods para outras versões do jogo.</li>" + "<li>Você tem coremods defeituosos.</li>"
				+ "<li>Você tem um launcher ou instalação corrompida.</li>" + "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_featurecreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do FeatureCreep. Possíveis razões:</b>" + "<ul>"
				+ "<li>Você tem mods para outras versões do FeatureCreep (ex.: ESR vs Nightly ou v4 vs v12).</li>"
				+ "<li>Você pode instalar o FeatureCreep pelo CurseForge ou MinecraftStorage.</li>" + "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_modlauncher() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do ModLauncher. Possíveis razões:</b>" + "<ul>"
				+ "<li>Seus mods são para uma build diferente do MinecraftForge, PillowMC ou NeoForge (o ModLauncher é usado com esses carregadores).</li>"
				+ "<li>Existem muitas atualizações de modloaders para uma única versão do Minecraft.</li>"
				+ "<li>Você tem uma instalação corrompida do seu launcher (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_minecraftforge() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do Minecraft Forge. Possíveis razões:</b>" + "<ul>"
				+ "<li>Seus mods são para uma build diferente do MinecraftForge.</li>"
				+ "<li>Existem muitas atualizações de modloaders para uma única versão do Minecraft.</li>"
				+ "<li>Você tem uma instalação corrompida (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_neoforged() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do NeoForge. Possíveis razões:</b>" + "<ul>"
				+ "<li>Seus mods são para uma build diferente do NeoForge.</li>"
				+ "<li>Existem muitas atualizações de modloaders para uma única versão do Minecraft.</li>"
				+ "<li>Você tem uma instalação corrompida (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_fabricloader() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do Fabric Loader. Possíveis razões:</b>" + "<ul>"
				+ "<li>Seus mods são para uma build diferente do Fabric Loader.</li>"
				+ "<li>Existem muitas atualizações de modloaders para uma única versão do Minecraft.</li>"
				+ "<li>Você tem uma instalação corrompida (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "<li>Muitos mods exigem o Fabric API. Por favor, instale o Fabric API se necessário.</li>" + "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String faltar_de_clases_pillowmc() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Estão faltando classes do PillowMC. Possíveis razões:</b>" + "<ul>"
				+ "<li>Seus mods são para uma build diferente do PillowMC.</li>"
				+ "<li>Existem muitas atualizações de modloaders para uma única versão do Minecraft.</li>"
				+ "<li>Você tem uma instalação corrompida (comum com CurseForge App, ModrinthApp/Theseus/Astralrinth e outros launchers de modpacks). <a href='https://www.youtube.com/watch?v=EeAf_PKXl8c' target='_blank'>Veja o tutorial</a> para resolver problemas com o CurseForge.</li>"
				+ "</ul>"
				+ "<p>Observação: você pode usar a ferramenta <b>grepr/fgrepr</b> na barra lateral para encontrar os mods que fazem referência às classes ausentes, desde que use '/' nos nomes.</p>";
	}

	@Override
	public String uraniumLag() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Você tem um mod que está intencionalmente causando lag. Uranium é um mod de lag. Ele nem sempre causa falhas, mas eventualmente pode causar."
				+ "</b>";
	}

	@Override
	public String errorFallingAttackVersion() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Falling Attack está marcado como compatível com 1.19.*, mas é para 1.20.*, o que causa um erro de 'classe não encontrada'. "
				+ "O mod tenta usar DamageSources que não existem na versão atual do Minecraft." + "</b>";
	}

	@Override
	public String nombreDeErrorFallingAttackVersion() {
		return "Erro de versão do Falling Attack";
	}

	@Override
	public String pasoErrorFallingAttackVersion() {
		return "Certifique-se de estar usando a versão correta do Falling Attack compatível com sua versão do Minecraft.";
	}

	@Override
	public String necesitasInstalarCfr() {
		String sistema = System.getProperty("os.name").toLowerCase();
		StringBuilder mensaje = new StringBuilder();
		mensaje.append("<html>")
				.append("Você precisa instalar o CFR (Class File Reader) para usar este recurso.<br><br>");

		if (sistema.contains("linux") || sistema.contains("netbsd") || sistema.contains("freebsd")) {
			mensaje.append(
					"Em sistemas Linux, NetBSD ou FreeBSD, você pode instalar o CFR pelo gerenciador de pacotes.<br>")
					.append("Procure o pacote em: <a href=\"https://pkgs.org/search/?q=cfr\">https://pkgs.org/search/?q=cfr</a><br><br>");
		}

		mensaje.append("Alternativamente, você pode baixar a versão modificada usada pelo FabricMC em:<br>")
				.append("<a href=\"https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar\">")
				.append("https://maven.fabricmc.net/net/fabricmc/cfr/0.2.2/cfr-0.2.2.jar</a><br><br>")
				.append("Salve-o na seguinte pasta:<br>").append("<b>")
				.append(new java.io.File(com.asbestosstar.crashdetector.Statics.carpeta_mundial_como_archivo, "cfr/")
						.getAbsolutePath())
				.append("</b><br><br>")
				.append("⚠️ <b>Importante:</b> após instalar o CFR, reinicie o mod para que ele seja reconhecido corretamente.")
				.append("</html>");
		return mensaje.toString();
	}

	@Override
	public String cfrNoHayRetrato() {
		return "Sem retrato disponível";
	}

	@Override
	public String cfrClaseNoEncontrada(String nombreClase) {
		return "Não foi possível encontrar a classe: " + nombreClase;
	}

	@Override
	public String tituloCfrSakura() {
		return "Descompilador CFR – Sakura Riddle (Não Oficial)";
	}

	@Override
	public String cfrClaseActual() {
		return "Classe atual";
	}

	@Override
	public String cfrRetratoDeSakura() {
		return "Retrato de Sakura Riddle";
	}

	@Override
	public String cfrErrorCargarRetrato() {
		return "Erro ao carregar o retrato";
	}

	public String noticiaLegalCFR() {
		return "Este programa com interface gráfica (GUI) para descompilar mods foi projetado para ajudar os usuários a identificar as causas de falhas no software. "
				+ "No entanto, a descompilação de mods pode ser necessária, e os usuários devem ter cuidado para não usar o código gerado para infringir a Lei Federal de Direitos Autorais. "
				+ "Recomenda-se verificar a licença do mod correspondente antes de usar qualquer código obtido. Além disso, muitos mods disponibilizam oficialmente seu código-fonte, "
				+ "que geralmente é mais limpo e fácil de entender do que o código descompilado. Lembre-se de que o respeito à propriedade intelectual e às licenças de uso é fundamental para "
				+ "a comunidade de desenvolvedores de mods. Você pode consultar a Lei Federal de Direitos Autorais do México no seguinte link: "
				+ "<a href=\"https://www.diputados.gob.mx/LeyesBiblio/pdf/LFDA.pdf\" target=\"_blank\">Ley Federal de Derechos de Autor (Espanhol)</a> "
				+ "e a versão em inglês aqui: <a href=\"https://www.indautor.gob.mx/documentos/marco-juridico/L_Fed_Derecho_de_Autor_(English).pdf\" target=\"_blank\">Copyright Law (English)</a>. "
				+ "Como você está no CurseForge, também fornecemos o link para a Lei de Direitos Autorais dos EUA em inglês: "
				+ "<a href=\"https://www.copyright.gov/title17/title17.pdf\" target=\"_blank\">U.S. Copyright Law</a>. "
				+ "Além disso, recomenda-se que os usuários pesquisem as leis aplicáveis em sua localização. "
				+ "Nossa GUI é apenas para verificações simples; para análise avançada, use o fork Enigma da FabricMC disponível em "
				+ "<a href=\"https://github.com/FabricMC/Enigma\" target=\"_blank\">GitHub</a>. Se desejar editar arquivos JAR para criar patches quando o código-fonte não estiver disponível, use o Recaf em "
				+ "<a href=\"https://recaf.coley.software/home.html\" target=\"_blank\">seu site</a>.";
	}

	@Override
	public String botonDescargarCfr() {
		return "Baixar CFR";
	}

	@Override
	public String botonAbrirCarpetaCfr() {
		return "Abrir pasta de instalação";
	}

	@Override
	public String colorFondoPrincipal() {
		return "Cor de fundo principal";
	}

	@Override
	public String colorTextoBotonReset() {
		return "Cor do texto do botão de reiniciar";
	}

	@Override
	public String colorTextoCampoBuscar() {
		return "Cor do texto do campo de busca";
	}

	@Override
	public String colorTextoComboFiltro() {
		return "Cor do texto do menu suspenso de filtro";
	}

	@Override
	public String colorTextoRenderer() {
		return "Cor do texto do renderizador";
	}

	@Override
	public String colorTextoOverlayCarga() {
		return "Cor do texto da sobreposição de carregamento";
	}

	@Override
	public String colorBorde() {
		return "Cor da borda";
	}

	@Override
	public String colorFondoRetrato() {
		return "Cor de fundo no modo retrato";
	}

	@Override
	public String colorEnlaceCompartir() {
		return "Cor do link de compartilhamento";
	}

	@Override
	public String colorFondoCampoCompartir() {
		return "Cor de fundo do campo de compartilhamento";
	}

	@Override
	public String rosaFondo() {
		return "Rosa de fundo";
	}

	@Override
	public String rosaSuave() {
		return "Rosa suave";
	}

	@Override
	public String moradoAcento() {
		return "Roxo de destaque";
	}

	@Override
	public String textoOscuro() {
		return "Texto escuro";
	}

	@Override
	public String bordeSuave() {
		return "Borda suave";
	}

	@Override
	public String fondoCampo() {
		return "Fundo do campo";
	}

	@Override
	public String fondoVistaPrevia() {
		return "Fundo da visualização prévia";
	}

	@Override
	public String sintaxisConstructor() {
		return "Cor de sintaxe: construtor";
	}

	@Override
	public String sintaxisMensajeAyudar() {
		return "Cor de sintaxe: mensagem de ajuda";
	}

	@Override
	public String sintaxisEtiquetasHtml() {
		return "Cor de sintaxe: tags HTML";
	}

	@Override
	public String colorFondoVentana() {
		return "Cor de fundo da janela";
	}

	@Override
	public String colorPanel() {
		return "Cor do painel";
	}

	@Override
	public String colorBotonTexto() {
		return "Cor do texto do botão";
	}

	@Override
	public String colorCampo() {
		return "Cor do campo";
	}

	@Override
	public String colorBordeDestacado() {
		return "Cor da borda destacada";
	}

	@Override
	public String colorSeleccionTexto() {
		return "Cor de fundo da seleção de texto";
	}

	@Override
	public String colorTextoSeleccionado() {
		return "Cor do texto selecionado";
	}

	@Override
	public String colorEstadoExito() {
		return "Cor de estado: sucesso";
	}

	@Override
	public String colorEstadoFallo() {
		return "Cor de estado: falha";
	}

	@Override
	public String colorEstadoInstantanea() {
		return "Cor de estado: instantânea";
	}

	@Override
	public String colorResultadoAnadido() {
		return "Cor de resultado adicionado";
	}

	@Override
	public String colorResultadoEliminado() {
		return "Cor de resultado removido";
	}

	@Override
	public String colorBordeScroll() {
		return "Cor da borda da barra de rolagem";
	}

	@Override
	public String colorFondoPanel() {
		return "Cor de fundo do painel";
	}

	@Override
	public String colorBeigeListas() {
		return "Bege das listas";
	}

	@Override
	public String colorTextoListas() {
		return "Cor do texto nas listas";
	}

	@Override
	public String colorBordeListas() {
		return "Cor da borda das listas";
	}

	@Override
	public String colorBotonFondo() {
		return "Cor de fundo do botão";
	}

	@Override
	public String colorBordeBoton() {
		return "Cor da borda do botão";
	}

	@Override
	public String colorDoradoTexto() {
		return "Cor dourada do texto";
	}

	@Override
	public String colorPila() {
		return "Cor do rastro de pilha (stack trace)";
	}

	@Override
	public String colorTextoPanel() {
		return "Cor do texto do painel";
	}

	@Override
	public String colorTextoNegro() {
		return "Cor de texto preto";
	}

	@Override
	public String colorTextoPrincipal() {
		return "Cor do texto principal";
	}

	@Override
	public String colorFondoResultados() {
		return "Cor de fundo dos resultados";
	}

	@Override
	public String colorEstado() {
		return "Cor de estado";
	}

	@Override
	public String colorTextoDescripcion() {
		return "Cor do texto de descrição";
	}

	@Override
	public String colorTextoEstado() {
		return "Cor do texto de estado";
	}

	@Override
	public String colorTextoExtra() {
		return "Cor do texto extra";
	}

	@Override
	public String colorSeparador() {
		return "Cor do separador";
	}

	@Override
	public String problema_safe_fetch32_jdk17() {
		return "Foi detectado um erro nativo <code>StubRoutines::SafeFetch32</code>. "
				+ "Esse problema ocorre no macOS com o JDK 17.0.9 e foi corrigido no JDK 17.0.10 ou posterior. https://github.com/async-profiler/async-profiler/issues/747 https://www.minecraftforum.net/forums/support/java-edition-support/3192465-issues-with-jre-17-0-9-in-macos-sonoma-14-2-1";
	}

	@Override
	public String nombre_problema_safe_fetch32_jdk17() {
		return "Erro nativo SafeFetch32 no JDK 17.0.9 (macOS)";
	}

	@Override
	public String solucion_actualizar_jdk_macos() {
		return "Atualize seu JDK para a versão 17.0.10 ou superior (por exemplo, 17.0.15).";
	}

	@Override
	public String solucion_usar_lanzador_con_jdk_actualizado() {
		return "Se você usa um launcher como MultiMC, Prism Launcher ou TLauncher, configure-o para usar um JDK mais recente. "
				+ "Alguns já incluem o JDK 17.0.15 integrado.";
	}

	@Override
	public String solucion_desactivar_spark_mod() {
		return "O mod Spark também pode contribuir para esse erro. Considere desativá-lo temporariamente. https://www.reddit.com/r/fabricmc/comments/17snlol/game_crashing_when_creating_world/";
	}

	@Override
	public String problema_mcef_inicializacion_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "O mod MCEF (Chromium Embedded Framework) está causando um travamento silencioso.</b>" + "<ul>"
				+ "<li>O MCEF está sendo inicializado no final do log, o que normalmente indica que o jogo travou durante o carregamento.</li>"
				+ "<li>Este mod é conhecido por causar falhas em sistemas Linux, macOS ou com certas versões do Java.</li>"
				+ "<li>Nem sempre aparece um erro explícito, mas o jogo nunca chega ao menu principal.</li>" + "</ul>"
				+ "<p>Se você não precisa da funcionalidade de navegador no jogo (como mapas web ou páginas embutidas), remova o mod.</p>";
	}

	@Override
	public String nombre_problema_mcef_inicializacion() {
		return "Problema de inicialização do MCEF (mod de navegador embutido)";
	}

	@Override
	public String solucion_eliminar_mod_mcef() {
		return "Remova o arquivo do mod MCEF (procure por 'mcef' no nome do arquivo) da pasta 'mods'.";
	}

	@Override
	public String solucion_verificar_compatibilidad_mcef() {
		return "Se realmente precisar dele, certifique-se de usar uma versão compatível com seu sistema operacional e versão do Minecraft.";
	}

	@Override
	public String conflicto_iris_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito entre <b>OptiFine</b> e <b>Iris/Oculus</b>.</b>" + "<ul>"
				+ "<li>O OptiFine modifica a renderização do Minecraft de forma incompatível com o Iris ou Oculus.</li>"
				+ "<li>O erro <code>MixinLevelRenderer failed injection check</code> vem de <code>mixins.iris.json</code> ou <code>mixins.oculus.json</code>.</li>"
				+ "</ul>"
				+ "<p>Esses mods não podem ser usados juntos. Remova o OptiFine para usar shaders com Iris ou Oculus.</p>";
	}

	@Override
	public String nombre_conflicto_iris_optifine() {
		return "Conflito entre OptiFine e Iris/Oculus";
	}

	@Override
	public String solucion_eliminar_optifine() {
		return "Remova o arquivo do OptiFine da pasta 'mods'.";
	}

	@Override
	public String solucion_usar_iris_sin_optifine() {
		return "Use o Iris ou Oculus sem o OptiFine para shaders modernos.";
	}

	@Override
	public String conflicto_modernfix_optifine_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um conflito entre <b>ModernFix</b> e <b>OptiFine</b>.</b>" + "<ul>"
				+ "<li>ModernFix não é compatível com OptiFine porque quebra funcionalidades do Forge e deixa a inicialização mais lenta.</li>"
				+ "<li>O próprio ModernFix avisa: <i>\"Use of ModernFix with OptiFine is not supported\"</i>.</li>"
				+ "</ul>" + "<p>Você deve remover um dos dois mods para que o jogo funcione corretamente.</p>";
	}

	@Override
	public String nombre_conflicto_modernfix_optifine() {
		return "Conflito entre ModernFix e OptiFine";
	}

	@Override
	public String solucion_eliminar_optifine_o_modernfix() {
		return "Remova o OptiFinite ou o ModernFix da pasta 'mods'. Eles não podem ser usados juntos.";
	}

	@Override
	public String solucion_usar_alternativa_modernfix() {
		return "Se precisar de otimizações, considere usar apenas o OptiFine ou substituir o ModernFix por mods mais leves, como FerriteCore ou EntityCulling.";
	}

	@Override
	public String error_clave_registro_mayusculas_html(String clave) {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Erro: chave de registro inválida com caracteres não permitidos.</b>" + "<ul>"
				+ "<li><b>Chave detectada:</b> <code>" + escapeHtml(clave) + "</code></li>"
				+ "<li>No Minecraft, todas as chaves de registro (tags, receitas, conquistas, etc.) devem estar em <b>letras minúsculas</b> e usar apenas letras, números, sublinhados, hifens e barras.</li>"
				+ "<li>Esse erro geralmente é causado por um mod mal programado ou um datapack defeituoso.</li>"
				+ "</ul>"
				+ "<p><b>Dica importante:</b> Use a ferramenta <b>grepr</b> ou <b>fgrepr</b> na barra lateral e ative a opção <b>\"Buscar em arquivos JAR\"</b> para identificar qual mod contém essa chave inválida.</p>";
	}

	@Override
	public String nombre_error_clave_registro_mayusculas() {
		return "Chave de registro com maiúsculas ou caracteres inválidos";
	}

	@Override
	public String solucion_buscar_clave_en_archivos() {
		return "Use 'grepr' ou 'fgrepr' com \"Buscar em arquivos JAR\" para localizar o mod causador.";
	}

	@Override
	public String solucion_eliminar_mod_reciente() {
		return "Se não conseguir identificar o mod, remova mods recentes, especialmente os que adicionam blocos, itens ou ferramentas.";
	}

	@Override
	public String error_entrypoint_fabric_html(String modNombre) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "Erro ao carregar o mod <b>"
				+ escapeHtml(modNombre) + "</b>.</b>" + "<ul>"
				+ "<li>O mod falhou ao inicializar um de seus componentes (por exemplo, o menu de configurações).</li>"
				+ "<li>Isso geralmente ocorre por incompatibilidade com a versão do Minecraft, Fabric ou com outros mods.</li>"
				+ "</ul>" + "<p>Se o erro persistir, remova ou atualize o mod <b>" + escapeHtml(modNombre)
				+ "</b>.</p>";
	}

	@Override
	public String nombre_error_entrypoint_fabric() {
		return "Erro de inicialização de mod (Fabric Entrypoint)";
	}

	@Override
	public String solucion_eliminar_mod(String modNombre) {
		return "Remova o mod '" + modNombre + "' da pasta 'mods'.";
	}

	@Override
	public String solucion_actualizar_mod(String modNombre) {
		return "Atualize o mod '" + modNombre + "' para uma versão compatível com sua instalação.";
	}

	@Override
	public String error_en_garde_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um erro relacionado ao mod <b>En Garde!</b>.</b>" + "<ul>"
				+ "<li>Este mod adiciona mecânicas de combate corpo a corpo (parry, bloqueio, etc.).</li>"
				+ "<li>O erro geralmente ocorre por incompatibilidade com outros mods de combate (como Epic Fight, DualRiders, etc.) ou por usar uma versão incorreta para o seu Minecraft.</li>"
				+ "</ul>"
				+ "<p>Se você não usa combate avançado, considere remover o En Garde! para evitar conflitos.</p>";
	}

	@Override
	public String nombre_error_en_garde() {
		return "Erro no mod En Garde!";
	}

	@Override
	public String solucion_actualizar_en_garde() {
		return "Certifique-se de usar a versão do En Garde! compatível com sua versão do Minecraft e seu carregador (Fabric/Forge).";
	}

	@Override
	public String solucion_eliminar_conflicto_mod_combate() {
		return "Se você usa outros mods de combate (Epic Fight, Caelus, etc.), desative-os ou remova o En Garde! para evitar conflitos.";
	}

	@Override
	public String error_idletweaks_html() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um erro causado pelo mod <b>IdleTweaks</b>.</b>" + "<ul>"
				+ "<li>O IdleTweaks tentou liberar um canal de rede que já não existe (<code>Tried to release unknown channel</code>).</li>"
				+ "<li>Esse erro geralmente ocorre em versões antigas do mod ou ao usá-lo em servidores mal configurados.</li>"
				+ "</ul>"
				+ "<p>IdleTweaks é um mod de qualidade de vida, mas pode causar instabilidade. Considere atualizá-lo ou removê-lo.</p>";
	}

	@Override
	public String nombre_error_idletweaks() {
		return "Erro no IdleTweaks (canal de rede desconhecido)";
	}

	@Override
	public String solucion_actualizar_idletweaks() {
		return "Atualize o IdleTweaks para a versão mais recente compatível com seu Minecraft.";
	}

	@Override
	public String solucion_eliminar_idletweaks() {
		return "Remova o IdleTweaks da pasta 'mods' se não for necessário.";
	}

	@Override
	public String mensagjePirataMC() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foi detectado um erro de autenticação (HTTP 401) ao tentar fazer login no Minecraft.</b>"
				+ "<p>Esse erro <b>raramente é a causa direta da falha</b>, mas indica que você está usando uma conta não autenticada (pirata).</p>"
				+ "<p>Canais oficiais de suporte (projetos corporativos, VTubers, criadores de modpacks, etc.) <b>não podem ajudá-lo</b> se você usar uma cópia pirata, "
				+ "devido a restrições em suas regras de chat, contratos, acordos com Mojang/Microsoft ou políticas de reputação.</p>"
				+ "<p>Essa verificação pode ser <b>desativada nas configurações corporativas</b> do detector. "
				+ "Aviso: a detecção antipirataria <b>não é perfeita</b> e pode ser acionada em ambientes de desenvolvimento, com internet instável ou ao usar launchers modificados.</p>";
	}

	@Override
	public String infoDeDerechosMiranda() {
		return "<b>Direitos Miranda se você tentar entrar no suporte mesmo assim:</b>";
	}

	@Override
	public String nombrePirataMC() {
		return "Minecraft pirata";
	}

	@Override
	public String desactivarVerificacionPirata() {
		return "Desativar verificação antipirataria";
	}

	@Override
	public String comprarMC() {
		return "Comprar Minecraft";
	}

	// --- LanzerNoAnimado ---
	@Override
	public String lanzer_no_animado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Você está usando o launcher <code>" + id
				+ "</code>, que <b>não está na lista de launchers recomendados</b>.</b>";
	}

	@Override
	public String lanzer_no_animado_problemas_comunes() {
		return "<p>Embora possa funcionar, launchers não recomendados costumam causar:</p>" + "<ul>"
				+ "<li>Instalações corrompidas de mods ou do aplicativo.</li>"
				+ "<li>O jogo não inicia ou trava sem erro claro.</li>"
				+ "<li>Estrutura de pastas incomum (dificulta o diagnóstico).</li>"
				+ "<li>Comportamento imprevisível com Java, memória ou mods.</li>" + "</ul>";
	}

	@Override
	public String lanzer_no_animado_usar_animados() {
		return "Para uma melhor experiência, use um dos seguintes launchers recomendados:";
	}

	@Override
	public String nombre_lanzer_no_animado() {
		return "Launcher não recomendado";
	}

	@Override
	public String lanzer_no_animado_cambiar_a_animado() {
		return "Mude para um launcher da lista recomendada.";
	}

	// --- LanzerDesAnimado ---
	@Override
	public String lanzer_desanimado_titulo(String id) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "Você está usando um <b>launcher desaconselhado</b>: <code>" + id + "</code>.</b>";
	}

	@Override
	public String lanzer_desanimado_problemas_comunes() {
		return "<p>Launchers desaconselhados podem causar:</p>" + "<ul>"
				+ "<li>Instalações corrompidas do aplicativo ou mods.</li>"
				+ "<li>O jogo não inicia ou falha silenciosamente.</li>"
				+ "<li>Organização incomum de arquivos (difícil depurar).</li>"
				+ "<li>Incerteza sobre como ele gerencia mods, Java ou memória.</li>" + "</ul>";
	}

	@Override
	public String lanzer_desanimado_usar_animados() {
		return "Recomenda-se vivamente usar um dos seguintes launchers:";
	}

	@Override
	public String nombre_lanzer_desanimado() {
		return "Launcher desaconselhado";
	}

	@Override
	public String lanzer_desanimado_cambiar_lanzer() {
		return "Mude para um launcher recomendado para receber suporte.";
	}

	// --- FaltaModAnimado ---
	@Override
	public String falta_mod_animado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Faltam mods recomendados para este ambiente.</b>";
	}

	@Override
	public String nombre_falta_mod_animado() {
		return "Mods recomendados ausentes";
	}

	@Override
	public String falta_mod_animado_instalar() {
		return "Instale os mods recomendados para uma experiência ideal.";
	}

	// --- TienesModDesAnimado ---
	@Override
	public String tienes_mod_desanimado_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Foram detectados mods desaconselhados na sua instalação.</b>";
	}

	@Override
	public String nombre_tienes_mod_desanimado() {
		return "Mods desaconselhados detectados";
	}

	@Override
	public String tienes_mod_desanimado_eliminar() {
		return "Remova os mods desaconselhados para evitar problemas.";
	}

	@Override
	public String antimanipulacion_titulo() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "Modificação não autorizada detectada em arquivos críticos. Você editou arquivos manualmente ou está usando um launcher não confiável.</b>";
	}

	@Override
	public String nombre_antimanipulacion() {
		return "Manipulação detectada";
	}

	@Override
	public String antimanipulacion_reinstalar() {
		return "Reinstale os arquivos originais para restaurar a integridade.";
	}

	@Override
	public String configuracionCorporativa() {
		return "تنظیمات شرکتی";
	}

	@Override
	public String idiomaRespaldo() {
		return "زبان پشتیبان";
	}

	@Override
	public String buscardorHabilitado() {
		return "فعال‌سازی جستجوگر";
	}

	@Override
	public String nombreHerramienta() {
		return "نام ابزار";
	}

	@Override
	public String condenarPirateria() {
		return "محکومیت دزدی نرم‌افزاری";
	}

	@Override
	public String lanzadoresRecomendados() {
		return "راه‌اندازهای توصیه‌شده";
	}

	@Override
	public String lanzadoresDesaconsejados() {
		return "راه‌اندازهای نامناسب";
	}

	@Override
	public String modsRecomendados() {
		return "افزونه‌های توصیه‌شده";
	}

	@Override
	public String modsDesaconsejados() {
		return "افزونه‌های نامناسب";
	}

	@Override
	public String antiTamper() {
		return "ضد دستکاری";
	}

	@Override
	public String proximamente() {
		return "به زودی";
	}

	@Override
	public String informacion() {
		return "اطلاعات";
	}

	@Override
	public String errorCargandoImagen() {
		return "خطا در بارگذاری تصویر";
	}

	@Override
	public String configuracionBasica() {
		return "Configurações Básicas";
	}

	@Override
	public String funcionalidades() {
		return "Funcionalidades";
	}

	@Override
	public String derechosMiranda() {
		return "Direitos Miranda (ALTAMENTE recomendados)";
	}

	@Override
	public String gestionVerificaciones() {
		return "Gestão de Verificações";
	}

	@Override
	public String idVerificacion() {
		return "ID";
	}

	@Override
	public String nombreVerificacion() {
		return "Nome";
	}

	@Override
	public String codigoVerificacion() {
		return "Código";
	}

	@Override
	public String documentacionVerificacion() {
		return "Documentação";
	}

	@Override
	public String verificacionesHabilitadas() {
		return "Verificações Habilitadas:";
	}

	@Override
	public String verificacionesDeshabilitadas() {
		return "Verificações Desabilitadas:";
	}

	@Override
	public String deshabilitarNoCorporativas() {
		return "Desabilitar todas as não corporativas";
	}

	@Override
	public String verCodigo() {
		return "Ver Código";
	}

	@Override
	public String verDocumentacion() {
		return "Ver Documentação";
	}

	@Override
	public String seleccionaVerificacionDeshabilitar() {
		return "Selecione uma verificação para desabilitar.";
	}

	@Override
	public String seleccionaVerificacionHabilitar() {
		return "Selecione uma verificação para habilitar.";
	}

	@Override
	public String verificacionesNoCorporativasDeshabilitadas() {
		return "%d verificações não recomendadas para uso corporativo foram desabilitadas.";
	}

	@Override
	public String noVerificacionesNoCorporativas() {
		return "Não há verificações não corporativas para desabilitar.";
	}

	@Override
	public String operacionCompletada() {
		return "Operação concluída";
	}

	@Override
	public String mensajeAmaneKanata() {
		return "Sentimos sua falta, Amane Kanata";
	}

	@Override
	public String colorVerificacionCorporativa() {
		return "Cor de Verificação Corporativa";
	}

	@Override
	public String nombreLanzador() {
		return "Nome do Launcher";
	}

	@Override
	public String motivo() {
		return "Motivo";
	}

	@Override
	public String lanzadoresNoRecomendados() {
		return "Launchers Desaconselhados";
	}

	@Override
	public String moverADesaconsejados() {
		return "Desaconselhar";
	}

	@Override
	public String moverARecomendados() {
		return "Recomendar";
	}

	@Override
	public String guardarCambios() {
		return "Salvar Alterações";
	}

	@Override
	public String cancelar() {
		return "Cancelar";
	}

	@Override
	public String seleccionaLanzadorMover() {
		return "Por favor, selecione um launcher para mover.";
	}

	@Override
	public String cambiosGuardadosExitosamente() {
		return "As alterações foram salvas com sucesso!";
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
		return "Motivos";
	}

	@Override
	public String agregarLanzador() {
		return "Adicionar launcher";
	}

	@Override
	public String quitarLanzador() {
		return "Remover launcher";
	}

	@Override
	public String editarRazones() {
		return "Editar motivos";
	}

	@Override
	public String seleccionaLanzadorQuitar() {
		return "Selecione um launcher para remover.";
	}

	@Override
	public String seleccionaLanzadorEditar() {
		return "Selecione um launcher para editar.";
	}

	@Override
	public String editarRazonesPara(String idLanzador) {
		return "Editar motivos para " + idLanzador;
	}

	@Override
	public String agregarNuevoIdioma() {
		return "Adicionar novo idioma";
	}

	@Override
	public String aceptar() {
		return "Aceitar";
	}

	@Override
	public String seleccionaCodigoIdioma() {
		return "Selecione o idioma";
	}

	@Override
	public String lanzadoresRecomendadosAviso() {
		return "Esses são os launchers que o " + Statics.nombre_cd.obtener() + " recomenda como bons.";
	}

	@Override
	public String colorResultadoCorrecto() {
		return "Resultado correto";
	}

	public String modsNoRecomendados() {
		return "Mods Desaconselhados";
	}

	public String agregarMod() {
		return "Adicionar mod";
	}

	public String quitarMod() {
		return "Remover mod";
	}

	public String modId() {
		return "ID do mod / Nome do JBoss Modules";
	}

	public String rutaMod() {
		return "Caminho / arquivo do mod";
	}

	public String errorDebeIndicarMod() {
		return "Você deve informar pelo menos o modid ou o caminho do mod.";
	}

	public String modsNoRecomendadosAviso() {
		return "Aqui você pode registrar mods desaconselhados para que o " + Statics.nombre_cd.obtener()
				+ " os detecte caso estejam instalados.";
	}

	@Override
	public String anularNormal() {
		return "Desativar Normal";
	}

	@Override
	public String anularNormalDescripcion() {
		return "O " + Statics.nombre_cd.obtener() + " deve avisar mesmo que não ocorra um crash real.";
	}

	@Override
	public String modsRecomendadosAviso() {
		return "Registre os mods que o " + Statics.nombre_cd.obtener() + " recomenda. Se estiverem ausentes, o "
				+ Statics.nombre_cd.obtener() + " poderá avisar.";
	}

	@Override
	public String descripcionDerechosPirateria() {
		return "" + "Se você decidir ativar o aviso antipirataria, recomenda-se definir aqui "
				+ "os direitos da pessoa que solicita suporte, como medida preventiva.\n\n"

				+ "Ao contrário do que se acredita comumente, muitas comunidades e canais de suporte populares "
				+ "NÃO exigem que avisos antipirataria estejam ativados para fornecer ajuda. No entanto, "
				+ "documentar esses direitos pode ser útil caso alguém acesse o canal de suporte mesmo assim.\n\n"

				+ "Você pode se basear em documentos oficiais, como o Manual de Direitos Básicos do Preso "
				+ "no México:\n"
				+ "https://www.gob.mx/cms/uploads/attachment/file/342687/Cartilla_Derechos_b_sicos_del_detenido.pdf\n\n"

				+ "Assim como em princípios legais comparáveis usados em outros países, incluindo "
				+ "Estados Unidos, Federação Russa, República Popular da China, República Islâmica "
				+ "do Irã e República Popular Democrática da Coreia.\n\n"

				+ "Alguns exemplos de direitos que podem ser incluídos são:\n"
				+ "• O direito de não fornecer informações desnecessárias para o suporte, como o launcher usado, "
				+ "nome de usuário ou UUID.\n" + "• O direito de não se autoincriminar.\n"
				+ "• O direito de recusar responder perguntas que não sejam necessárias para resolver o problema.\n"
				+ "• O direito de receber orientação dentro do chat.\n"
				+ "• O direito de usar o recurso integrado de anonimização de logs do " + Statics.nombre_cd.obtener()
				+ ".\n\n"

				+ "Este texto aceita conteúdo HTML.";
	}

	@Override
	public String editar() {
		return "Editar";
	}

	@Override
	public String advertenciaHashLento() {
		return "Aviso: adicionar muitos arquivos grandes pode fazer com que a verificação leve vários minutos. O "
				+ Statics.nombre_cd.obtener()
				+ " precisará calcular o hash de cada arquivo antes de continuar. Recomenda-se proteger apenas os arquivos estritamente necessários.";
	}

	@Override
	public String agregarArchivo() {
		return "Adicionar arquivo";
	}

	@Override
	public String agregarCarpeta() {
		return "Adicionar pasta";
	}

	@Override
	public String quitar() {
		return "Remover";
	}

	@Override
	public String rutaArchivo() {
		return "Caminho do arquivo";
	}

	@Override
	public String errorRutaFueraDirectorio() {
		return "O caminho selecionado está fora do diretório atual do jogo. Apenas arquivos e pastas dentro do diretório atual ou seus subdiretórios são permitidos.";
	}

	@Override
	public String mensajeDeSylentBell() {
		return "<html><div style='width:150px; text-align:center;'>"
				+ "As opiniões e comentários de Sylent Bell não refletem necessariamente as nossas; "
				+ "achamos apenas que seria engraçado colocá-la aqui. " + Statics.nombre_cd.obtener() + " é secular."
				+ "</div></html>";
	}

	@Override
	public String gmlIPV6() {
		return "<b style='color:#" + config.obtenerColorError() + "'>"
				+ "O mod GML (Groovy ModLoader) requer essas alterações e é a causa mais comum deste problema.</b>";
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
				+ "Foi detectado o uso do <i>Independente Flywheel</i>.</b>"
				+ "<p><b>O Independente Flywheel está obsoleto (descontinuado)</b> e não deve ser usado em versões modernas.</p>"
				+ "<p>As versões atuais do <b>Create</b> <b>já incluem o Flywheel</b>, então instalá-lo separadamente "
				+ "causa conflitos de compatibilidade e erros de carregamento.</p>"
				+ "<p>Alguns mods que dependem explicitamente do Independent Flywheel podem "
				+ "<b>não funcionar</b> ou <b>funcionar de forma instável</b>. "
				+ "Em certos casos avançados, esses mods podem funcionar se você "
				+ "<b>editar manualmente o arquivo <code>mods.toml</code></b> para ajustar os intervalos de versão, "
				+ "embora isso <b>não seja recomendado</b>.</p>"
				+ (mods.isEmpty() ? ""
						: "<p><b>Mods detectados que fazem referência ao Flywheel:</b></p>" + "<ul>"
								+ listaMods.toString() + "</ul>")
				+ "<p>A solução recomendada é <b>remover o Independente Flywheel</b> e usar apenas "
				+ "a versão incluída no Create.</p>";

		return mensaje;
	}

	@Override
	public String nombreIndependenteFlywheel() {
		return "Flywheel Independente";
	}

	@Override
	public String mensajeFloralEnchantments() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro relacionado ao mod <i>Floral Enchantments</i>.</b>"
				+ "<p>O crash é causado por uma falha interna do mod ao manipular dados do jogo, "
				+ "o que gera uma <b>NullPointerException</b> durante a execução.</p>"
				+ "<p>Esse problema geralmente é resolvido atualizando ou removendo o mod.</p>";
	}

	@Override
	public String nombreFloralEnchantments() {
		return "Erro do Floral Enchantments";
	}

	@Override
	public String mixinExtrasDuplicados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "Você tem a versão NeoForge e a versão normal do MixinExtras instaladas. Se estiver usando MinecraftForge, pode instalar a correção em <a href='https://www.curseforge.com/minecraft/mc-mods/mixin-extras-neoforge-on-forge-fix' style='color: inherit;'>este link</a>.</b>";
	}

	@Override
	public String mensajeIrisSombrasTerreno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro nas sombras do terreno com shaders (Iris).</b>"
				+ "<p>O problema ocorre durante a renderização do terreno.</p>"
				+ "<p>Recomenda-se <b>tentar jogar sem shaders</b> ou reduzir a qualidade gráfica, "
				+ "especialmente em configurações <b>Ultra</b>.</p>";
	}

	@Override
	public String nombreIrisSombrasTerreno() {
		return "Sombras do terreno (Iris)";
	}

	@Override
	public String mensajeTickLargoServidor() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um tick do servidor excessivamente longo foi detectado.</b>"
				+ "<p>Isso indica que o jogo ficou travado por muito tempo em um único tick.</p>"
				+ "<p>Recomenda-se <b>verificar o thread dump</b> gerado no log para identificar a causa.</p>"
				+ "<p>A <b>Análise de Stack Trace</b> pode ajudá-lo a localizar a origem do travamento.</p>"
				+ "<p>Além disso, o botão <b>Ver no log</b> destacará em vermelho os mods possivelmente responsáveis, "
				+ "bem como entradas cercadas por <code>$modid$</code>, que geralmente indicam a origem do problema. Para análise em tempo real, recomendamos usar o amostrador de CPU no VisualVM. Certifique-se de que seu servidor ou computador seja potente o suficiente para lidar com os mods que você está usando — é possível que todos os seus mods funcionem corretamente, mas você tenha muitos deles.</p>";
	}

	@Override
	public String nombreTickLargoServidor() {
		return "Tick longo do servidor";
	}

	@Override
	public String tituloLFPDPPP() {
		return "Lei Federal de Proteção de Dados Pessoais em Posse de Particulares";
	}

	@Override
	public String aceptarPermanentemente() {
		return "Aceitar permanentemente";
	}

	public String mensajeAdvertenciaIdiomaCoreano() {
		return "A tradução coreana contém gírias do sul que devem ser evitadas para cumprir a lei. "
				+ "O uso de linguagem estrangeira, especialmente proveniente do Sul, é estritamente proibido "
				+ "pela Lei de Proteção da Língua Cultural de Pyongyang.";
	}

	public String enlaceDocumentacionIdiomaCoreano() {
		return "Para mais informações, consulte o documento oficial da lei: "
				+ "<a href='https://www.dailynk.com/english/wp-content/uploads/sites/2/2023/03/Pyongyang-Cultural-Language-Protection-Act_English-and-Korean-Versions_Daily-NK.pdf'>Lei de Proteção da Língua Cultural de Pyongyang</a>";
	}

	public String leerLeyCompleta() {
		return "Ler Lei Completa";
	}

	public String errorAbriendoEnlace() {
		return "Erro ao abrir o link";
	}

	public String actaProteccionIdiomaCultural() {
		return "Lei de Proteção da Língua Cultural de Pyongyang";
	}

	@Override
	public String canarioTitulo() {
		return "Canário de Ordem Judicial";
	}

	@Override
	public String canario1984Titulo() {
		return "1984 — Monitor de Vigilância";
	}

	@Override
	public String revisar() {
		return "Verificar";
	}

	@Override
	public String cerrar() {
		return "Fechar";
	}

	@Override
	public String canarioTodoSeguro() {
		return "Todos os serviços relatam status seguro.";
	}

	@Override
	public String canarioComprometido(int c) {
		return "ALERTA: " + c + " serviço(s) relatam status inseguro.";
	}

	@Override
	public String colorAlerta() {
		return "Cor de alerta";
	}

	public String opcionesMunidiales() {
		return "Opções Munidial";
	}

	public String consentimientoLFPDPPP() {
		return "Consentimento LFPDPPP";
	}

	public String habilitarTokenAccesoEnEntregar() {
		return "Habilitar handoff do token de acesso em Handoff para ReLauncher (desaconselhado).";
	}

	public String consolaDesarrollo() {
		return "Console de desenvolvimento";
	}

	public String mundial() {
		return "Global";
	}

	public String ningun() {
		return "Nenhum";
	}

	// Consola del desarrollador
	public String consolaDesarrollador() {
		return "Console do desenvolvedor";
	}

	public String bajar() {
		return "Baixar";
	}

	public String logsSoporte() {
		return "Logs de suporte";
	}

	public String detenerProceso() {
		return "Parar processo";
	}

	// Menú contextual
	public String copiarSeleccion() {
		return "Copiar seleção";
	}

	public String seleccionarTodo() {
		return "Selecionar tudo";
	}

	public String copiarTodo() {
		return "Copiar tudo";
	}

	public String guardarTodoComoArchivo() {
		return "Salvar tudo como arquivo";
	}

	public String obtenerEnlaceSoporte() {
		return "Obter link de suporte";
	}

	public String borrarTodo() {
		return "Limpar tudo";
	}

	// Colores configurables
	public String colorFondoConsola() {
		return "Cor de fundo do console";
	}

	public String colorTextoConsola() {
		return "Cor do texto do console";
	}

	// Consentimiento / logs
	public String consentimientoConfirmadoPendienteImplementacion() {
		return "Consentimento confirmado.\nA integração para compartilhar logs será implementada aqui.";
	}

	@Override
	public String usarSakuraOriginal() {
		return "Usar a imagem original do Sakura Riddle";
	}

	@Override
	public String canario1984Descripcion() {
		return "" + "Um \"warrant canary\" é um mecanismo de transparência.\n\n"
				+ "Enquanto esta mensagem existir e os serviços aparecerem como seguros, "
				+ "significa que o projeto NÃO recebeu ordens judiciais secretas, "
				+ "solicitações de censura nem pedidos legais de vigilância.\n\n"
				+ "Se algum canário desaparecer ou for marcado como inseguro, "
				+ "isso indica que houve uma mudança legal.\n\n"
				+ "Este painel verifica todos os canários registrados no sistema e exibe " + "seu estado atual.\n\n"
				+ "Clique em \"Verificar\" para atualizar os estados.";
	}

	@Override
	public String confirmacionReEstablarTodos() {
		return "Redefinir todas as opções para os valores padrão?";
	}

	@Override
	public String gui() {
		return "GUI";
	}

	@Override
	public String sinOpciones() {
		return "Sem opções";
	}

	@Override
	public String seleccionaColor() {
		return "Selecionar cor";
	}

	@Override
	public String botonMostrarGUI() {
		return "Mostrar GUI";
	}

	@Override
	public String botonGuardarTodo() {
		return "Salvar tudo";
	}

	@Override
	public String botonRestablecerTodo() {
		return "Redefinir tudo";
	}

	@Override
	public String nombreLuckPermsNoCargado() {
		return "LuckPerms não carregado";
	}

	@Override
	public String mensajeLuckPermsNoCargado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro ao acessar a API do LuckPerms.</b>"
				+ "<p>A mensagem indica que o <b>LuckPerms não estava carregado</b> no momento em que outro plugin tentou usá-lo.</p>"
				+ "<p><b>Causas possíveis:</b></p>" + "<ul>"
				+ "<li>O plugin <b>LuckPerms não está instalado</b> ou <b>falhou ao iniciar</b>.</li>"
				+ "<li>Outro plugin está tentando acessar o LuckPerms <b>muito cedo</b> ou de <b>forma incorreta</b>.</li>"
				+ "</ul>" + "<p>Recomenda-se <b>verificar o console</b> usando o link para identificar "
				+ "o plugin que está chamando o LuckPerms e verificar sua compatibilidade.</p>";
	}

	@Override
	public String nombreIrisShaderpackNoEncontrado() {
		return "Shaderpack do Iris não carregado";
	}

	@Override
	public String mensajeIrisShaderpackNoEncontrado(String shaderpack) {
		String nombre = shaderpack == null || shaderpack.isEmpty() ? "desconhecido" : shaderpack;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro ao carregar um shaderpack com Iris/Oculus.</b>"
				+ "<p><b>Shaderpack afetado:</b> " + nombre + "</p>"
				+ "<p>O Minecraft não conseguiu abrir o arquivo do shaderpack (FileSystemNotFoundException).</p>"
				+ "<p><b>Soluções possíveis:</b></p>" + "<ul>"
				+ "<li>Verifique se o shaderpack está corretamente instalado na pasta <b>shaderpacks</b>.</li>"
				+ "<li>Baixe novamente o shaderpack, pois o arquivo pode estar corrompido.</li>"
				+ "<li>Se o problema persistir, exclua o arquivo <b>config/iris.properties</b> para redefinir a configuração do Iris.</li>"
				+ "</ul>" + "<p>Após aplicar as alterações, reinicie o jogo.</p>";
	}

	@Override
	public String nombreNightConfigNoSePuedeEscribir() {
		return "Não foi possível escrever o arquivo de configuração";
	}

	@Override
	public String mensajeNightConfigNoSePuedeEscribir(String ruta) {
		String archivo = ruta == null || ruta.isEmpty() ? "desconhecido" : ruta;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ocorreu um erro ao salvar um arquivo de configuração.</b>" + "<p><b>Arquivo afetado:</b> " + archivo
				+ "</p>" + "<p>O Minecraft não pôde escrever o arquivo usando gravação atômica (REPLACE_ATOMIC).</p>"
				+ "<p><b>Isso geralmente ocorre por:</b></p>" + "<ul>"
				+ "<li>Permissões incorretas na pasta ou no arquivo.</li>"
				+ "<li>O arquivo está marcado como somente leitura.</li>"
				+ "<li>Outro programa (antivírus, backup, editor) está bloqueando o arquivo.</li>" + "</ul>"
				+ "<p><b>Recomendações:</b></p>" + "<ul>"
				+ "<li>Verifique se você tem permissões de escrita na pasta.</li>"
				+ "<li>Remova o atributo de somente leitura do arquivo.</li>"
				+ "<li>Feche programas que possam estar usando esse arquivo.</li>" + "</ul>";
	}

	@Override
	public String nombreAccesoDenegadoBackupConfig() {
		return "Acesso negado ao criar backup";
	}

	@Override
	public String mensajeAccesoDenegadoBackupConfig(String origen, String backup) {
		String src = origen == null || origen.isEmpty() ? "desconhecido" : origen;
		String dst = backup == null || backup.isEmpty() ? "desconhecido" : backup;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Ocorreu um erro de permissões ao criar um backup do arquivo de configuração.</b>"
				+ "<p><b>Arquivo original:</b> " + src + "</p>" + "<p><b>Arquivo de backup:</b> " + dst + "</p>"
				+ "<p>O sistema operacional bloqueou o acesso durante o salvamento do arquivo.</p>"
				+ "<p><b>Isso geralmente ocorre por:</b></p>" + "<ul>" + "<li>Permissões insuficientes na pasta.</li>"
				+ "<li>O arquivo está marcado como somente leitura.</li>"
				+ "<li>Outro programa (antivírus, ferramenta de sincronização, editor) está usando o arquivo.</li>"
				+ "</ul>" + "<p><b>Recomendações:</b></p>" + "<ul>"
				+ "<li>Verifique as permissões da pasta <b>config</b>.</li>"
				+ "<li>Feche programas que possam estar acessando o arquivo.</li>"
				+ "<li>Tente iniciar o launcher ou o Minecraft como administrador.</li>" + "</ul>";
	}

	@Override
	public String cdlauncherHabilitarConsola() {
		return "Habilitar Console";
	}

	@Override
	public String cdlauncherDescripcionCompleta() {
		return "" + "<b>Ferramentas de Depuração</b><br><br>"
				+ "Aqui você pode ativar recursos avançados para depurar o " + Statics.nombre_cd.obtener()
				+ " e seus jogos.<br><br>"
				+ "Recomenda-se habilitar o console de desenvolvimento para obter informações detalhadas, rastros e diagnósticos durante a análise.<br><br>"
				+ "Se você precisar testar um servidor multiplayer no modo online, pode ser necessário permitir a transferência do token de acesso ao processo do "
				+ Statics.nombre_cd.obtener() + " nas configurações de privacidade. "
				+ "Isso geralmente <b>não é recomendado</b> em outros casos.<br><br>"
				+ "Instruções completas: <a href='https://example.com'>Link!</a>";
	}

	@Override
	public String nombreSimpleCloudsIncompatibilidadShaders() {
		return "Incompatibilidade: Simple Clouds vs Shaders";
	}

	@Override
	public String mensajeSimpleCloudsIncompatibilidadShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Incompatibilidade detectada entre Simple Clouds e os shaders.</b>"
				+ "<p>O Simple Clouds não é compatível com mods de sombra (Iris/Oculus) quando o Distant Horizons está instalado.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Remova o <b>Simple Clouds</b> se quiser usar shaders.</li>"
				+ "<li>Ou então, desinstale o <b>Iris ou Oculus</b> se preferir manter o Simple Clouds.</li>" + "</ul>"
				+ "<p>Essa limitação vem do próprio mod Simple Clouds e não pode ser resolvida sem modificar seu código.</p>";
	}

	@Override
	public String colorBotonBaraLateral() {
		return "Cor do botão da barra lateral";
	}

	@Override
	public String profilerTitulo() {
		return "Analisador de Desempenho";
	}

	@Override
	public String profilerDescripcion() {
		return "Ferramenta de análise de desempenho baseada em instrumentação e amostragem.";
	}

	@Override
	public String profilerIniciar() {
		return "Iniciar";
	}

	@Override
	public String profilerDetener() {
		return "Parar";
	}

	@Override
	public String profilerLimpiar() {
		return "Limpar";
	}

	@Override
	public String profilerEstadoIniciado() {
		return "Analisador de desempenho iniciado.";
	}

	@Override
	public String profilerEstadoDetenido() {
		return "Analisador de desempenho parado.";
	}

	@Override
	public String profilerMuestraHilo(String nombreHilo) {
		return "Amostra recebida da thread: " + nombreHilo;
	}

	@Override
	public String samplerDescripcion() {
		return "Amostragem periódica de pilhas para detectar gargalos e travamentos.";
	}

	@Override
	public String entrarAlJuego() {
		return "Entrar no Jogo";
	}

	@Override
	public String nombreRutaCaracteresInvalidos() {
		return "Caminho inválido: caracteres não permitidos";
	}

	@Override
	public String mensajeRutaCaracteresInvalidos() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro no caminho do sistema detectado.</b>"
				+ "<p>O Minecraft não pôde iniciar devido a caracteres ilegais no nome de uma pasta.</p>"
				+ "<p>O sistema detectou um caractere inválido no caminho (por exemplo: ':' ou outros símbolos especiais).</p>"
				+ "<p><b>Solução recomendada:</b></p>" + "<ul>" + "<li>Renomeie a pasta da instância ou do perfil.</li>"
				+ "<li>Use apenas caracteres ASCII básicos (A-Z, a-z, 0-9).</li>"
				+ "<li>Não use acentos, símbolos especiais, espaços problemáticos nem emojis.</li>" + "</ul>"
				+ "<p>Exemplo válido: <b>MiInstancia1</b></p>"
				+ "<p>Exemplo inválido: <b>Instancia🔥</b> ou <b>Instancia:Mod</b></p>";
	}

	@Override
	public String nombreTwilightForestIntelShaders() {
		return "Travamento: Twilight Forest + Drivers da Intel";
	}

	@Override
	public String mensajeTwilightForestIntelShaders() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Falha detectada nos shaders do Twilight Forest com GPU Intel.</b>"
				+ "<p>Esse erro está relacionado aos drivers gráficos da Intel ao carregar os shaders do mod Twilight Forest.</p>"
				+ "<p>A falha ocorre dentro do driver (igxelpicd64) e não é um problema direto do mod nem do Minecraft.</p>"
				+ "<p><b>Soluções recomendadas:</b></p>" + "<ul>"
				+ "<li>Atualize os drivers da Intel para a versão mais recente disponível.</li>"
				+ "<li>Teste especificamente as versões 31.0.101.8331 ou 31.0.101.8247 WHQL, que segundo relatos não apresentam esse problema.</li>"
				+ "</ul>" + "<p>Acompanhamento oficial do problema:</p>"
				+ "<p><a href='https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273'>"
				+ "https://github.com/IGCIT/Intel-GPU-Community-Issue-Tracker-IGCIT/issues/1273</a></p>"
				+ "<p><b>Observação:</b> Algumas GPUs Intel mais antigas podem não receber atualizações que resolvam esse problema.</p>";
	}

	@Override
	public String nombreForgeLanguageProviderNoCarga() {
		return "Forge: provedor de idioma não pôde ser carregado";
	}

	@Override
	public String mensajeForgeLanguageProviderNoCarga(String provider) {
		String providerTexto = (provider == null || provider.isEmpty()) ? "Provedor desconhecido" : provider;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Forge não conseguiu carregar um provedor de idioma.</b>"
				+ "<p>Ocorreu um erro ao inicializar um IModLanguageProvider.</p>" + "<p><b>Provedor que falhou:</b> "
				+ providerTexto + "</p>" + "<p>Esse problema geralmente ocorre quando:</p>" + "<ul>"
				+ "<li>Falta uma dependência necessária (por exemplo, Kotlin for Forge).</li>"
				+ "<li>A versão do mod não é compatível com sua versão do Forge.</li>"
				+ "<li>O arquivo do mod está corrompido.</li>" + "</ul>" + "<p><b>Soluções recomendadas:</b></p>"
				+ "<ul>" + "<li>Reinstale o mod correspondente.</li>"
				+ "<li>Verifique se todas as suas dependências estão instaladas.</li>"
				+ "<li>Certifique-se de usar versões compatíveis com seu Forge atual.</li>" + "</ul>";
	}

	@Override
	public String nombreLetsDoCompatInterceptApply() {
		return "Travamento: Lets Do Compat (interceptação do RecipeManager)";
	}

	@Override
	public String mensajeLetsDoCompatInterceptApply() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Travamento detectado no Lets Do Compat (interceptApply).</b>"
				+ "<p>O erro ocorre dentro de uma transformação do método "
				+ "<b>RecipeManager.interceptApply</b> realizada pelo Lets Do Compat.</p>"
				+ "<p>Isso geralmente indica:</p>" + "<ul>"
				+ "<li>Incompatibilidade entre o Lets Do Compat e outro mod que modifica receitas.</li>"
				+ "<li>Versão incorreta para sua versão do Minecraft.</li>"
				+ "<li>Conflito entre transformadores (mixin/coremod).</li>" + "</ul>"
				+ "<p><b>Soluções recomendadas:</b></p>" + "<ul>"
				+ "<li>Tente remover temporariamente o Lets Do Compat para confirmar o conflito.</li>" + "</ul>";
	}

	@Override
	public String nombreJEIItemGroupCrash() {
		return "JEI: falha em Item Group (plugin incompatível)";
	}

	@Override
	public String mensajeJEIItemGroupCrash(java.util.Set<String> plugins) {
		String listaPlugins = (plugins == null || plugins.isEmpty()) ? "Plugin desconhecido"
				: String.join(", ", plugins);
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O JEI detectou uma falha ao construir um grupo de itens.</b>"
				+ "<p>Um ou mais plugins causaram um erro enquanto o JEI gerava a lista de ingredientes.</p>"
				+ "<p><b>Grupos/Plugins afetados:</b> " + listaPlugins + "</p>" + "<p>Esse problema é comum quando:</p>"
				+ "<ul>" + "<li>Um plugin do JEI está mal implementado ou desatualizado.</li>"
				+ "<li>Há incompatibilidade com a versão atual do JEI.</li>"
				+ "<li>O Fabric API está sendo usado e algum mod registra incorretamente seu Item Group.</li>" + "</ul>"
				+ "<p><b>Soluções recomendadas:</b></p>" + "<ul>" + "<li>Atualize o JEI e os mods listados.</li>"
				+ "<li>Remova temporariamente os plugins afetados para confirmar o conflito.</li>"
				+ "<li>Relate o erro ao desenvolvedor do mod correspondente.</li>" + "</ul>"
				+ "<p>Os itens desses grupos não aparecerão na lista de ingredientes até que o problema seja corrigido.</p>";
	}

	@Override
	public String nombreVersionInvalida() {
		return "Versão inválida do mod (SemVer)";
	}

	@Override
	public String mensajeVersionInvalida(String version, String ubicacion) {
		String v = (version == null || version.isEmpty()) ? "Desconhecida" : version;
		String u = (ubicacion == null || ubicacion.isEmpty()) ? "Não foi possível localizar o mod" : ubicacion;
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Versão inválida do mod detectada.</b>" + "<p>A versão <b>" + v
				+ "</b> não está em conformidade com o formato SemVer válido.</p>"
				+ "<p>O erro indica um pré-lançamento vazio (termina com '+').</p>" + "<p><b>Mod responsável:</b><br>"
				+ u + "</p>" + "<p><b>Solução recomendada:</b></p>" + "<ul>"
				+ "<li>Edite o arquivo do mod e corrija a versão.</li>"
				+ "<li>Remova o '+' final se não houver metadados subsequentes.</li>"
				+ "<li>Atualize o mod para uma versão corrigida.</li>" + "</ul>";
	}

	@Override
	public String nombreJPMSIllegalAccess() {
		return "JPMS: Acesso ilegal entre módulos";
	}

	@Override
	public String mensajeJPMSIllegalAccess(String claseOrigen, String moduloOrigen, String claseDestino,
			String moduloDestino) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Acesso ilegal entre módulos (JPMS) detectado.</b>"
				+ "<p>O Sistema de Módulos do Java (JPMS) bloqueou um acesso entre classes.</p>"
				+ "<p><b>Classe que tentou acessar:</b><br>" + claseOrigen + " (módulo: " + moduloOrigen + ")</p>"
				+ "<p><b>Classe bloqueada:</b><br>" + claseDestino + " (módulo: " + moduloDestino + ")</p>"
				+ "<p>Esse erro ocorre quando um mod não declara corretamente "
				+ "exports ou opens em seu module-info.java.</p>" + "<p><b>Causas possíveis:</b></p>" + "<ul>"
				+ "<li>O módulo não exporta o pacote necessário.</li>"
				+ "<li>Falta a diretiva <b>opens</b> para reflexão.</li>"
				+ "<li>O mod não está configurado corretamente para o JPMS.</li>" + "</ul>"
				+ "<p>Esse problema deve ser corrigido pelo desenvolvedor do mod.</p>";
	}

	@Override
	public String nombreMixinClaseMalUbicada() {
		return "Mixin: classe mal posicionada no pacote mixin";
	}

	@Override
	public String mensajeMixinClaseMalUbicada(String clase, String paquete, String archivoMixin) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Classe incorretamente localizada no pacote Mixin.</b>"
				+ "<p>Uma classe comum foi colocada dentro de um pacote declarado como mixin.</p>"
				+ "<p><b>Classe conflitante:</b><br>" + clase + "</p>" + "<p><b>Pacote mixin declarado:</b><br>"
				+ paquete + "</p>" + "<p><b>Arquivo mixins responsável:</b><br>" + archivoMixin + "</p>"
				+ "<p>Classes comuns não devem estar dentro do pacote definido em mixins.json.</p>"
				+ "<p>Apenas classes anotadas como mixin devem existir nesse pacote.</p>"
				+ "<p><b>Solução para devs:</b> Mova as classes comuns para fora do pacote mixin "
				+ "ou corrija a configuração do arquivo mixins.json.</p>";
	}

	@Override
	public String problema_con_graficas_matrox() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Problema detectado com drivers de GPU Matrox.</b>"
				+ "<p>O log indica que a falha ocorreu dentro de uma biblioteca do driver Matrox.</p>"
				+ "<p>As GPUs Matrox (especialmente os modelos G200/G400 usados em servidores) "
				+ "não foram projetadas para renderização 3D moderna e podem não suportar "
				+ "as versões do OpenGL exigidas pelo Minecraft.</p>" + "<p><b>Soluções recomendadas:</b></p>" + "<ul>"
				+ "<li>Atualize o driver Matrox para a versão mais recente disponível.</li>"
				+ "<li>Instale drivers oficiais em vez de drivers genéricos do sistema.</li>"
				+ "<li>Se o hardware for antigo, use uma GPU compatível com OpenGL 3.2 ou superior.</li>" + "</ul>"
				+ "<p>Em servidores, essas GPUs geralmente são apenas para saída básica de vídeo "
				+ "e não para aplicações 3D como o Minecraft.</p>";
	}

	@Override
	public String nombreVulkanModNoEncuentraGPU() {
		return "VulkanMod: GPU incompatível";
	}

	@Override
	public String mensajeVulkanModNoEncuentraGPU() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O VulkanMod não conseguiu detectar uma GPU compatível.</b>"
				+ "<p>O mod <b>VulkanMod</b> tentou iniciar usando Vulkan, mas não encontrou uma GPU com suporte adequado a Vulkan.</p>"
				+ "<p>Isso geralmente ocorre quando:</p>" + "<ul>" + "<li>A GPU não oferece suporte a Vulkan.</li>"
				+ "<li>Os drivers da GPU estão desatualizados ou ausentes.</li>"
				+ "<li>Está sendo usado um adaptador gráfico incorreto (por exemplo, GPU integrada em vez de dedicada).</li>"
				+ "</ul>" + "<p><b>Soluções recomendadas:</b></p>" + "<ul>"
				+ "<li>Atualize os drivers da GPU para a versão mais recente.</li>"
				+ "<li>Verifique se sua GPU oferece suporte a Vulkan.</li>"
				+ "<li>Se você tiver duas GPUs, force o uso da dedicada no Minecraft.</li>"
				+ "<li>Se sua GPU não suportar Vulkan, desinstale o VulkanMod.</li>" + "</ul>";
	}

	@Override
	public String nombreRenderOutlineRendertypeInvalido() {
		return "RenderType inválido para contorno";
	}

	@Override
	public String mensajeRenderOutlineRendertypeInvalido(boolean enchantDetectado) {
		String base = "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um mod tentou aplicar um contorno a um RenderType incompatível.</b>" + "<p>O erro foi:</p>"
				+ "<code>Can't render an outline for this rendertype!</code>";

		if (enchantDetectado) {
			base += "<p><b>O mod enchant-outline / better-enchants foi detectado no relatório.</b></p>"
					+ "<p>Esse mod é conhecido por causar esse problema em versões recentes do Minecraft.</p>"
					+ "<p><b>Solução recomendada:</b> remova ou atualize o enchant-outline.</p>";
		} else {
			base += "<p>Esse problema geralmente está relacionado a mods que modificam a renderização "
					+ "(Entity Model Features, Entity Texture Features, Visuality ou conflitos com o Sodium).</p>"
					+ "<p><b>Solução recomendada:</b> atualize ou desative os mods de renderização um por um.</p>";
		}

		return base;
	}

	@Override
	public String nombreDivineRPGDimensionalInventoryNPE() {
		return "DivineRPG – DimensionalInventory nulo";
	}

	@Override
	public String mensajeDivineRPGDimensionalInventoryNPE() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O DivineRPG tentou salvar um DimensionalInventory nulo.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>Cannot invoke DimensionalInventory.saveInventory(...) because \"d\" is null</code>"
				+ "<p>Esse é um bug conhecido do DivineRPG relacionado ao sistema de inventário Vethean.</p>"
				+ "<p><b>Solução recomendada:</b></p>" + "<ul>"
				+ "<li>Acesse o arquivo de configuração do DivineRPG.</li>"
				+ "<li>Defina <code>saferVetheanInventory=true</code></li>" + "<li>Salve e reinicie o jogo.</li>"
				+ "</ul>"
				+ "<p>Também é recomendável atualizar o DivineRPG se houver uma versão mais recente disponível.</p>";
	}

	@Override
	public String nombreRenderPassNoCerrado() {
		return "Conflito em Render Pass";
	}

	@Override
	public String mensajeRenderPassNoCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um conflito no sistema de renderização.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>Close the existing render pass before performing additional commands</code>"
				+ "<p>Esse erro geralmente está relacionado a conflitos entre mods de renderização "
				+ "como Iris, OptiFine, VulkanMod ou outros que modificam o pipeline gráfico.</p>";
	}

	@Override
	public String nombreProblemaFeatherClient() {
		return "Falha interna do Feather Client";
	}

	@Override
	public String mensajeProblemaFeatherClientSodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectada uma falha interna do Feather Client.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>NoClassDefFoundError: feather/lib/sentry/Sentry</code>"
				+ "<p>Esse erro é causado pelo Feather Client.</p>" + "<p>O Feather não é recomendado porque:</p>"
				+ "<ul>" + "<li>Utiliza versões proprietárias e modificadas de mods populares.</li>"
				+ "<li>Quebra a compatibilidade com o Fabric padrão.</li>"
				+ "<li>Funciona como um modpack pré-montado com modificações internas.</li>"
				+ "<li>Costuma causar conflitos com o Sodium e outros mods de desempenho.</li>" + "</ul>"
				+ "<p>Recomenda-se usar uma instalação padrão do Fabric em vez do Feather.</p>";
	}

	@Override
	public String nombreConflictoIrisFlywheelCreate() {
		return "Conflito Iris + Flywheel (Create 6)";
	}

	@Override
	public String mensajeConflictoIrisFlywheelCreate() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Conflito detectado entre Iris e Flywheel no Create 6.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>NoSuchFieldError: TESSELATION_SHADERS</code>"
				+ "<p>Foram detectadas referências internas <code>$irisflw$</code>, "
				+ "o que indica um conflito entre Iris e Flywheel.</p>"
				+ "<p>O Iris Flywheel 2.0 para Create 6 é compatível oficialmente apenas com NeoForge.</p>"
				+ "<p>Se você estiver usando Forge ou Fabric, essa combinação pode causar esse erro.</p>";
	}

	@Override
	public String nombreModeloGeckoNoEncontrado() {
		return "Modelo GeckoLib não encontrado";
	}

	@Override
	public String mensajeModeloGeckoNoEncontrado(String modelo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um mod não conseguiu encontrar um modelo do GeckoLib.</b>" + "<p>Modelo afetado:</p>" + "<code>"
				+ modelo + "</code>" + "<p>Esse erro ocorre quando um arquivo <code>.geo.json</code> não existe "
				+ "ou está mal configurado dentro do mod.</p>" + "<p>Causas possíveis:</p>" + "<ul>"
				+ "<li>O modelo foi excluído, mas ainda é referenciado.</li>" + "<li>Erro no caminho do arquivo.</li>"
				+ "<li>Arquivo ausente dentro do JAR.</li>" + "<li>Versão incompatível do mod.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaAnimacionCobblemon() {
		return "Cobblemon – Animação inexistente";
	}

	@Override
	public String mensajeAnimacionCobblemon(String animacion, String grupo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Cobblemon tentou reproduzir uma animação inexistente.</b>" + "<p>Animação:</p>" + "<code>"
				+ animacion + "</code>" + "<p>Grupo:</p>" + "<code>" + grupo + "</code>"
				+ "<p>Esse erro geralmente ocorre quando:</p>" + "<ul>"
				+ "<li>Versões incompatíveis do Cobblemon são misturadas.</li>"
				+ "<li>Um addon não corresponde à versão instalada.</li>"
				+ "<li>Recursos ou animações internas estão faltando.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaLunarClient() {
		return "Falha interna do Lunar Client";
	}

	@Override
	public String mensajeProblemaLunarClient() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectada uma falha interna do Lunar Client.</b>"
				+ "<p>O erro vem do próprio cliente Lunar e não do jogo base nem dos mods.</p>"
				+ "<p>O Lunar Client usa modificações internas e personalizadas que podem "
				+ "causar incompatibilidades com mods ou configurações específicas.</p>"
				+ "<p>Recomenda-se testar com uma instalação padrão do Minecraft "
				+ "para descartar problemas causados pelo próprio cliente.</p>";
	}

	@Override
	public String nombreAccesoIlegalMod() {
		return "Acesso ilegal a método ou campo";
	}

	@Override
	public String mensajeAccesoIlegalMod(String clase, String miembro) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um mod tentou acessar um método ou campo protegido/privado.</b>" + "<p>Classe responsável:</p>"
				+ "<code>" + clase + "</code>" + "<p>Membro acessado:</p>" + "<code>" + miembro + "</code>"
				+ "<p>Esse erro geralmente ocorre quando:</p>" + "<ul>"
				+ "<li>O mod foi compilado para outra versão do Minecraft.</li>"
				+ "<li>Há uma mistura de mappings incompatíveis.</li>" + "<li>O mod está desatualizado.</li>"
				+ "<li>O carregador incorreto está sendo usado (Fabric/Forge/NeoForge).</li>" + "</ul>";
	}

	@Override
	public String mensajeErrorCargaFuncionDatapack(String nombreFuncion) {
		String funcion = nombreFuncion == null || nombreFuncion.isEmpty() ? ""
				: " <code>" + nombreFuncion + "</code>";
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia()
				+ "'>Não foi possível carregar uma função do datapack" + funcion + ".</b>";
	}

	@Override
	public String nombreErrorCargaFuncionDatapack() {
		return "Falha ao carregar uma função do datapack";
	}

	@Override
	public String nombreErrorParseoDataPack() {
		return "Erro ao carregar datapack/resourcepack";
	}

	@Override
	public String mensajeErrorCargaDatapacks() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>O Minecraft não conseguiu carregar os datapacks; a inicialização do servidor foi interrompida.</b>";
	}

	@Override
	public String nombreErrorCargaDatapacks() {
		return "Falha fatal ao carregar datapacks";
	}

	@Override
	public String mensajeErrorParseoDataPack(String archivo, String pack) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um datapack ou resourcepack falhou ao carregar.</b>" + "<p>Arquivo problemático:</p>" + "<code>"
				+ archivo + "</code>" + "<p>Pacote:</p>" + "<code>" + pack + "</code>"
				+ "<p>O jogo não conseguiu analisar este arquivo, causando erros no carregamento do registro (registry).</p>"
				+ "<p>Esse problema geralmente se deve a:</p>" + "<ul>" + "<li>JSON malformado.</li>"
				+ "<li>Versão incompatível do pacote.</li>"
				+ "<li>Pacote desatualizado para a versão atual do jogo.</li>" + "<li>Conflito entre datapacks.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreErrorCompilacionShader() {
		return "Erro de compilação de shader";
	}

	@Override
	public String mensajeErrorCompilacionShader() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Falha na compilação de um shader.</b>"
				+ "<p>O jogo não conseguiu compilar um dos shaders ativos.</p>"
				+ "<p>Esse problema geralmente está relacionado ao Sodium, Iris ou shaderpacks incompatíveis.</p>"
				+ "<p>Recomendações:</p>" + "<ul>" + "<li>Tente um shader diferente.</li>"
				+ "<li>Desative temporariamente os shaders.</li>" + "<li>Atualize os drivers da GPU.</li>"
				+ "<li>Se o problema persistir, tente iniciar o jogo sem o Sodium.</li>" + "</ul>";
	}

	public String nombreErrorCreacionModelo() {
		return "Erro ao criar ou carregar um modelo";
	}

	public String mensajeErrorCreacionModelo(String modelo) {
		StringBuilder sb = new StringBuilder();
		sb.append("<p>Ocorreu um erro ao tentar criar ou carregar um modelo do Minecraft.</p>");
		if (modelo != null && !modelo.isEmpty()) {
			sb.append("<p>Modelo afetado: <code>").append(modelo).append("</code></p>");
		}
		sb.append("<p>Esse tipo de erro geralmente ocorre quando:</p>");
		sb.append("<ul>");
		sb.append("<li>Um mod tem um modelo mal configurado.</li>");
		sb.append("<li>Um modelo JSON está corrompido ou incompleto.</li>");
		sb.append("<li>Há um conflito entre mods que modificam modelos ou renderização.</li>");
		sb.append("<li>Um resource pack ou datapack contém modelos incompatíveis.</li>");
		sb.append("</ul>");
		sb.append("<p>Tente identificar qual mod ou pacote de recursos fornece o modelo indicado.</p>");
		return sb.toString();
	}

	public String posibleConflictoCoolerAnimations() {
		StringBuilder sb = new StringBuilder();
		sb.append("<p><b>Causa possível detectada:</b></p>");
		sb.append("<p>Foi detectada atividade do mod <b>Cooler Animations</b> no registro.</p>");
		sb.append(
				"<p>Esse mod modifica o sistema de animações e modelos e, em alguns casos, pode causar erros de carregamento de modelos.</p>");
		sb.append(
				"<p>Se o problema persistir, tente iniciar o jogo sem o Cooler Animations para verificar se o erro desaparece.</p>");
		return sb.toString();
	}

	@Override
	public String nombreProblemaStarlight() {
		return "Problema com Starlight";
	}

	@Override
	public String problemaBlockStarlightEngineDetectado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro relacionado ao Starlight.</b>"
				+ "<p>O erro ocorreu dentro de <code>BlockStarLightEngine.initNibble</code>.</p>"
				+ "<p>Isso indica uma falha no mecanismo de iluminação do mod <b>Starlight</b>.</p>"
				+ "<p>Starlight é um mod que modifica completamente o sistema de iluminação do Minecraft e é conhecido por causar diversos problemas em certos ambientes de mods.</p>"
				+ "<p>Este é apenas um dos vários erros conhecidos associados ao Starlight.</p>"
				+ "<p>Se o problema persistir, tente iniciar o jogo sem o Starlight.</p>";
	}

	@Override
	public String nombreProblemaAAAParticlesEffekseer() {
		return "Problema com AAAParticles / Effekseer";
	}

	@Override
	public String problemaAAAParticlesEffekseer() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um travamento nativo relacionado ao Effekseer.</b>"
				+ "<p>O erro ocorreu dentro da biblioteca nativa <code>EffekseerNativeForJava</code>.</p>"
				+ "<p>Essa biblioteca é usada pelo mod <b>AAAParticles</b>, desenvolvido por ChloePrime.</p>"
				+ "<p>Travamentos em bibliotecas nativas geralmente indicam problemas no próprio mod ou em suas dependências nativas.</p>"
				+ "<p>Se o problema persistir, tente iniciar o jogo sem o AAAParticles.</p>";
	}

	@Override
	public String javaProblematica() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um crash nativo do ambiente de execução Java (JVM).</b>"
				+ "<p>Este tipo de erro ocorre dentro da própria Máquina Virtual Java (por exemplo, em <code>jvm.dll</code>, <code>libjvm.so</code>, etc.), "
				+ "e não é necessariamente causado por um mod.</p>"
				+ "<p>Embora em raras ocasiões possa ser originado por mods que usam bibliotecas nativas incompatíveis, "
				+ "<b>é muito mais provável que se deva a uma versão defeituosa, corrompida ou desatualizada da JVM</b>.</p>"
				+ "<p>Isso é especialmente comum se você estiver usando uma compilação antiga ou não oficial da sua versão de Java (por exemplo, builds comunitárias sem suporte).</p>"
				+ "<p><b>Recomendamos usar uma JVM confiável e mantida:</b></p>" + "<ul>"
				+ "<li><b>Red Hat Build of OpenJDK</b> (estável, bem testada, ideal para Windows/Linux)</li>"
				+ "<li><b>OpenLogic OpenJDK</b> (suporte multiplataforma, incluindo macOS Intel)</li>"
				+ "<li><b>Azul Zulu</b> (certificada, com suporte LTS gratuito)</li>"
				+ "<li><b>Oracle JDK</b> (oficial, com atualizações regulares)</li>" + "</ul>"
				+ "<p>Evite builds desconhecidas, personalizadas ou muito antigas, pois podem conter erros críticos no motor da JVM.</p>"
				+ "<p><b>Usa Prism Launcher ou TLauncher?</b> É muito fácil configurar uma JVM personalizada: "
				+ "no Prism Launcher, vá para <i>Installations</i> → <i>Edit Instance</i> → <i>Java Settings</i>; "
				+ "no TLauncher, vá para <i>Settings</i> → <i>Java Settings</i> e selecione o caminho do seu JDK/JRE baixado. "
				+ "Também é possível que seu coletor de lixo esteja enfrentando problemas; nesse caso, você deve mudar para ZGC."

				+ "Você não precisa mudar a JVM do sistema!</p>";
	}

	@Override
	public String nombreProblemaParanoiaC2ME() {
		return "Conflito entre Paranoia e C2ME";
	}

	@Override
	public String problemaParanoiaC2ME() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um conflito entre os mods Paranoia e C2ME.</b>"
				+ "<p>O erro indica que <code>ThreadLocalRandom</code> foi acessado a partir de uma thread incorreta.</p>"
				+ "<p>Isso geralmente ocorre quando o mod <b>Paranoia</b> executa código não seguro para threads enquanto o <b>C2ME</b> realiza otimizações de multithreading.</p>"
				+ "<p>Esse tipo de conflito é comum em mods criados com o MCreator.</p>"
				+ "<p>Se o problema persistir, tente iniciar o jogo sem o Paranoia ou desative o C2ME.</p>";
	}

	@Override
	public String nombreProblemaAssetsDirFaltante() {
		return "Diretório de assets do Minecraft ausente";
	}

	@Override
	public String problemaAssetsDirFaltante() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Minecraft não conseguiu localizar o diretório de assets.</b>"
				+ "<p>O launcher tentou iniciar o jogo com um caminho de assets inválido.</p>"
				+ "<p>Isso significa que os arquivos de recursos do jogo (assets) estão ausentes ou não foram instalados corretamente.</p>"
				+ "<p>Esse problema geralmente ocorre com instalações incorretas do Minecraft ou launchers mal configurados.</p>"
				+ "<p>Também pode ocorrer ao usar launchers não oficiais que manipulam incorretamente os assets, como o FreshCraft.</p>"
				+ "<p>Se o problema persistir, tente reinstalar o modpack ou iniciar o jogo por meio de um launcher oficial ou confiável.</p>";
	}

	@Override
	public String dependenciaInstalar(String dependencia, String version) {
		return "Instalar " + dependencia + " versão " + version + " ou superior";
	}

	@Override
	public String dependenciaReemplazarRango(String dependencia, String min, String max) {
		return "Substituir " + dependencia + " por uma versão entre " + min + " e " + max;
	}

	@Override
	public String dependenciaFaltanteMinima(String mod, String dependencia, String version) {
		return "O mod " + mod + " requer " + dependencia + " versão mínima " + version;
	}

	@Override
	public String dependenciaFaltanteWildcard(String mod, String dependencia, String version) {
		return "O mod " + mod + " requer " + dependencia + " versão " + version;
	}

	@Override
	public String dependenciaVersionIncorrecta(String mod, String dependencia, String min, String max, String actual) {

		return "O mod " + mod + " requer " + dependencia + " entre " + min + " e " + max + " (atual: " + actual + ")";
	}

	@Override
	public String nombreProblemaCupboardVersion() {
		return "Versão incompatível do Cupboard";
	}

	@Override
	public String problemaCupboardVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um crash causado por uma versão antiga do Cupboard.</b>"
				+ "<p>O erro ocorre dentro de <code>ClientConfigCompat.setupNeoforge</code> porque "
				+ "<code>ModList.get()</code> retorna <code>null</code>.</p>"
				+ "<p>Este é um problema conhecido em versões antigas do mod <b>Cupboard</b>.</p>"
				+ "<p>Versões antigas como <b>3.2</b> contêm este bug.</p>"
				+ "<p><b>Solução:</b> atualize o Cupboard para a versão <b>3.5</b> ou superior.</p>";
	}

	@Override
	public String fmlEarlyWindowMacOSOpenGL() {
		return "É porque você está no macOS e o jogo está tentando usar OpenGL, o que não é compatível com as versões mais recentes do macOS. "
				+ "Você precisa usar uma versão do Minecraft que suporte Metal ou usar Linux se tiver um Mac Intel, M1 ou M2, mas não M3+ ou Neo.";
	}

	@Override
	public String nombreAnimacionGeckoNoEncontrada() {
		return "Animação GeckoLib não encontrada";
	}

	@Override
	public String mensajeAnimacionGeckoNoEncontrada(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um mod não conseguiu carregar um arquivo de animação do GeckoLib.</b>" + "<p>Arquivo afetado:</p>"
				+ "<code>" + archivo + "</code>"
				+ "<p>Este erro ocorre quando um arquivo de animação <code>.json</code> não existe, "
				+ "possui erros de sintaxe ou o caminho está incorreto.</p>" + "<p>Causas possíveis:</p>" + "<ul>"
				+ "<li>O arquivo foi excluído, mas ainda é referenciado no código.</li>"
				+ "<li>Erro de sintaxe dentro do arquivo JSON.</li>"
				+ "<li>Caminho incorreto definido no registro do mod.</li>"
				+ "<li>Conflitos de dependências ou versão incompatível.</li>" + "</ul>";
	}

	@Override
	public String nombreAnimacionGeckoInexiste() {
		return "Animação GeckoLib não encontrada";
	}

	@Override
	public String mensajeAnimacionGeckoInexiste(String archivo) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um mod não conseguiu encontrar um arquivo de animação do GeckoLib.</b>" + "<p>Arquivo afetado:</p>"
				+ "<code>" + archivo + "</code>"
				+ "<p>Este erro ocorre quando o GeckoLib tenta carregar uma animação que não existe no caminho especificado. "
				+ "Diferente de um erro de carregamento (sintaxe), este erro indica que o arquivo está fisicamente ausente ou o caminho está errado.</p>"
				+ "<p>Causas possíveis:</p>" + "<ul>"
				+ "<li>O arquivo <code>.json</code> foi excluído ou não foi incluído no JAR final do mod.</li>"
				+ "<li>Erro de digitação no caminho definido no código (por exemplo: 'animations' vs 'animaciones').</li>"
				+ "<li>Discrepância entre maiúsculas e minúsculas (o sistema operacional do servidor é Linux (sensível) e o desenvolvimento foi no Windows (insensível)).</li>"
				+ "<li>O mod não está totalmente atualizado ou suas dependências estão quebradas.</li>" + "</ul>";
	}

	@Override
	public String nombreRegistroDuplicadoObjeto() {
		return "Conflito de Registro Duplicado";
	}

	@Override
	public String mensajeRegistroDuplicadoObjeto(String mod1, String mod2, String objeto) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal: Apenas o texto descritivo leva a cor de erro
		String mensajeBase = "<span style='color:#" + color
				+ "'>Conflito crítico: Foi tentado registrar um objeto duas vezes. " + "Os mods </span>" + mod1
				+ "<span style='color:#" + color + "'> e </span>" + mod2 + "<span style='color:#" + color
				+ "'> estão tentando registrar o mesmo objeto. " + "Objeto em conflito: </span>" + objeto + "<br><br>";

		// Instruções de reparo
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Isso geralmente ocorre quando dois mods diferentes adicionam um objeto com o mesmo nome "
				+ "no mesmo namespace, ou quando há um erro no código de um dos mods.<br><br>"
				+ "<b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Verifique se um dos mods é uma atualização ou bifurcação do outro.</li>"
				+ "<li>Tente remover um dos dois mods conflitantes.</li>"
				+ "<li>Revise os arquivos de configuração de ambos os mods para ver se você pode alterar o ID do objeto.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreFalloFabricRenderingAPI() {
		return "Fabric Rendering API Ausente";
	}

	@Override
	public String mensajeFalloFabricRenderingAPI() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color
				+ "'>Um mod (geralmente Porting Lib ou seus dependentes) falhou porque a </span>"
				+ "Fabric Rendering API<span style='color:#" + color + "'> não está disponível.</span><br><br>";

		// Instruções de reparo (Atualizadas para versões modernas onde Indium é
		// obsoleto)
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Solução recomendada:</b><br>"
				+ "A mensagem sugere instalar Indium, mas este mod está obsoleto em versões modernas do jogo.<br>"
				+ "<ul>"
				+ "<li><b>Atualize o Sodium</b> para a versão <b>0.6.0</b> ou superior (esta versão inclui o suporte necessário).</li>"
				+ "<li>Certifique-se de ter o <b>Fabric API</b> instalado, caso ainda não o tenha.</li>"
				+ "<li>Se você estiver usando uma versão antiga do jogo (1.20.6 ou inferior), então instale o Indium.</li>"
				+ "</ul></span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreRestriccionesDependenciaNoCumplidas() {
		return "Restrições de dependências não atendidas";
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad, List<String[]> conflictos) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>Foram encontradas </span>" + cantidad
				+ "<span style='color:#" + color + "'> restrições de dependências não atendidas.</span><br><br>";

		// Construção da lista de conflitos
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictos != null && !conflictos.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Conflitos detectados nos seguintes arquivos:</span><br><ul>");
			for (String[] par : conflictos) {
				String dep = par[0]; // Dependência
				String jar = par[1]; // Arquivo JAR
				// Variável na cor padrão, texto fixo na cor de erro
				listaDetalle.append("<li>").append("<span style='color:#").append(color).append("'>Arquivo: </span>")
						.append(jar).append("<br><span style='color:#").append(color).append("'>Requer: </span>")
						.append(dep).append("</li>");
			}
			listaDetalle.append("</ul><br>");
		}

		// Instruções de reparo
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Isso ocorre quando dois ou mais mods requerem versões diferentes e incompatíveis da mesma biblioteca interna.<br><br>"
				+ "<b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Tente atualizar ou remover os mods listados acima para resolver a incompatibilidade.</li>"
				+ "<li>Se não encontrar uma versão compatível, você pode tentar editar manualmente o arquivo <code>mods.toml</code> dentro do arquivo JAR do mod (usando um compactador como WinRAR ou 7-Zip) para alterar ou remover a restrição de versão, embora isso possa causar instabilidade.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String mensajeRestriccionesDependenciaNoCumplidas(String cantidad,
			Map<String, List<String>> conflictosPorMod) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>Foram encontradas </span>" + cantidad
				+ "<span style='color:#" + color + "'> restrições de dependências não atendidas.</span><br><br>";

		// Construção da lista agrupada por Mod
		StringBuilder listaDetalle = new StringBuilder();
		if (conflictosPorMod != null && !conflictosPorMod.isEmpty()) {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Mods envolvidos e dependências solicitadas:</span><br><ul>");

			for (Map.Entry<String, List<String>> entry : conflictosPorMod.entrySet()) {
				String archivo = entry.getKey();
				List<String> dependencias = entry.getValue();

				// Nome do Mod (cor padrão)
				listaDetalle.append("<li><b>").append(archivo).append("</b>");

				// Lista de dependências para este mod
				listaDetalle.append("<ul>");
				for (String dep : dependencias) {
					// Dependência (cor padrão)
					listaDetalle.append("<li>").append(dep).append("</li>");
				}
				listaDetalle.append("</ul></li>");
			}
			listaDetalle.append("</ul><br>");
		} else {
			listaDetalle.append("<span style='color:#").append(color)
					.append("'>Não foi possível determinar os arquivos específicos a partir do log.</span><br>");
		}

		// Instruções de reparo
		String instrucciones = "<span style='color:#" + color + "'>"
				+ "Este erro ocorre quando os mods incluem versões internas de bibliotecas (JarInJar) que são incompatíveis entre si.<br><br>"
				+ "<b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Revise a lista acima para identificar quais mods solicitam versões diferentes da mesma biblioteca.</li>"
				+ "<li>Tente atualizar ambos os mods para suas versões mais recentes.</li>"
				+ "<li>Como último recurso, você pode abrir o arquivo <code>.jar</code> do mod com um compactador (como WinRAR), editar <code>META-INF/mods.toml</code> e modificar manualmente o intervalo de versão da dependência, embora isso seja arriscado e possa quebrar o mod.</li>"
				+ "</ul></span>";

		return mensajeBase + listaDetalle.toString() + instrucciones;
	}

	@Override
	public String nombreNeruinaOcultaAdvertencia() {
		return "Neruina impede a depuração";
	}

	@Override
	public String mensajeNeruinaOcultaAdvertencia() {
		String color = Config.obtenerInstancia().obtenerColorAdvertencia();

		// Aviso principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Aviso:</b> O mod <b>Neruina</b> está falhando ao tentar lidar com um erro, o que oculta a verdadeira causa do crash.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Neruina frequentemente não é necessário e dificulta saber o que está realmente falhando. Recomenda-se removê-lo para depuração.</span><br><br>";

		// Instruções de recuperação
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Instruções de recuperação:</b><br>"
				+ "1. **MCForge**: Vá para '[nombre_del_mundo]/serverconfig/forge-server.toml'.<br>"
				+ "2. **NeoForge**: Vá para 'config/neoforge-server.toml'.<br>"
				+ "   *(Nota: Em partidas locais/Singleplayer, os mundos estão na pasta 'saves')*.<br>"
				+ "3. Altere **removeErroringBlockEntities** e **removeErroringEntities** para **true**.<br><br>"
				+ "<b>Outras opções:</b><br>"
				+ "- **MCEdit**: Use para excluir manualmente a entidade nas coordenadas indicadas.<br>"
				+ "- Se este erro persistir, é possível que o Neruina não esteja funcionando corretamente e esteja apenas gerando novos erros."
				+ "</span>";

		return mensajeBase + instrucciones;
	}

	@Override
	public String nombreApothicAttributeSinDueño() {
		return "Erro de Apothic Attributes";
	}

	@Override
	public String mensajeApothicAttributeSinDueño(boolean chestCavityDetectado) {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "<b>Apothic Attributes</b> detectou um conflito: Um <b>AttributeMap</b> foi modificado sem ter um proprietário atribuído.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Isso geralmente ocorre quando um mod tenta modificar atributos de uma entidade (como vida, dano, velocidade) "
				+ "em um momento inadequado ou de forma incorreta.</span><br><br>";

		// Nota específica sobre Chest Cavity
		String notaChestCavity = "";
		if (chestCavityDetectado) {
			notaChestCavity = "<span style='color:#" + color + "'>" + "<b>O mod Chest Cavity foi detectado no log.</b> "
					+ "Este mod é uma causa comum deste erro específico devido à forma como lida com os atributos das entidades.</span><br><br>";
		}

		// Instruções de reparo
		String instrucciones = "<span style='color:#" + color + "'>" + "<b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Se o Chest Cavity estiver instalado, tente atualizá-lo ou removê-lo temporariamente para verificar se é a causa.</li>"
				+ "<li>Verifique se há outros mods que modificam atributos de mobs e tente desativá-los.</li>"
				+ "<li>Procure por atualizações do <b>Apothic Attributes</b>, pois este pode ser um erro corrigido em versões recentes.</li>"
				+ "</ul></span>";

		return mensajeBase + notaChestCavity + instrucciones;
	}

	@Override
	public String nombreErrorPotBlockEntity() {
		return "Erro de DecoratedPot (Cataclysm)";
	}

	@Override
	public String mensajeErrorPotBlockEntity() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Ocorreu um erro de incompatibilidade com <b>DecoratedPotBlockEntity</b>.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "Este é um problema conhecido na versão 1.19.2 do mod <b>L_Enders_Cataclysm</b>, "
				+ "onde falta uma implementação exigida pelo jogo.</span><br><br>";

		// Solução
		String solucion = "<span style='color:#" + color + "'>" + "<b>Solução recomendada:</b><br>"
				+ "Instale o mod <b>PotFix (Cataclysm Patch)</b> para corrigir este erro.<br>"
				+ "Você pode baixá-lo aqui: <a href='https://www.curseforge.com/minecraft/mc-mods/potfix-cataclysm-patch'>CurseForge - PotFix</a>"
				+ "</span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorPreloadingTricks() {
		return "Erro de Preloading Tricks";
	}

	@Override
	public String mensajeErrorPreloadingTricks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Foi detectado um conflito causado por <b>Preloading Tricks</b>.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "O erro <i>ClassCastException: String cannot be cast to ModuleDescriptor</i> "
				+ "indica que o mod está manipulando classes do sistema de módulos do Java de forma incorreta.</span><br><br>";

		// Explicação e Solução
		String explicacion = "<span style='color:#" + color + "'>"
				+ "<b>Preloading Tricks</b> é um mod projetado principalmente para <b>desenvolvedores</b>. "
				+ "Ele realiza operações complexas de modificação de classes (mixins) em um estágio muito inicial de carregamento do jogo, "
				+ "o que pode facilmente quebrar a estabilidade se houver outras interações.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Remova o mod <b>Preloading Tricks</b>. Geralmente não é necessário para jogar em servidores públicos ou packs estáveis.</li>"
				+ "<li>Se você é desenvolvedor e precisa dele para testes, revise sua configuração de ambiente.</li>"
				+ "</ul></span>";

		return mensajeBase + explicacion;
	}

	@Override
	public String nombreErrorSimpleRadioLexiconfig() {
		return "Incompatibilidade Simple Radio / Lexiconfig";
	}

	@Override
	public String mensajeErrorSimpleRadioLexiconfig() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Foi detectado um conflito entre <b>Simple Radio</b> e <b>Lexiconfig</b>.</span><br><br>"
				+ "<span style='color:#" + color + "'>"
				+ "O erro ocorre durante o processo 'shelveLexicons', indicando uma incompatibilidade binária entre ambas as bibliotecas.</span><br><br>";

		// Solução específica
		String solucion = "<span style='color:#" + color + "'>" + "<b>Causa conhecida:</b><br>"
				+ "O Simple Radio geralmente é projetado para versões antigas do Lexiconfig, enquanto você tem uma versão mais recente instalada.</span><br><br>"
				+ "<span style='color:#" + color + "'><b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Tente usar uma versão mais antiga do <b>Lexiconfig</b>.</li>"
				+ "<li>Recomenda-se testar a versão <b>1.3.11</b> ou anteriores, que geralmente são compatíveis com o Simple Radio.</li>"
				+ "<li>Se o problema persistir, verifique se há uma atualização disponível para o Simple Radio.</li>"
				+ "</ul></span>";

		return mensajeBase + solucion;
	}

	@Override
	public String nombreErrorMobAITweaks() {
		return "Erro de Mob AI Tweaks";
	}

	@Override
	public String mensajeErrorMobAITweaks() {
		String color = Config.obtenerInstancia().obtenerColorError();

		// Mensagem principal
		String mensajeBase = "<span style='color:#" + color + "'>"
				+ "Foi detectado um erro relacionado ao <b>Mob AI Tweaks</b>.</span><br><br>" + "<span style='color:#"
				+ color + "'>" + "O erro provém de um Mixin (<code>$mob-ai-tweaks$onSpawned</code>) que intervém "
				+ "quando uma entidade aparece (spawnea). Isso geralmente indica um conflito com outro mod "
				+ "que também modifica o comportamento de aparecimento de mobs.</span><br><br>";

		// Solução
		String solucion = "<span style='color:#" + color + "'><b>Solução recomendada:</b><br>" + "<ul>"
				+ "<li>Tente remover o <b>Mob AI Tweaks</b> para verificar se a instabilidade desaparece.</li>"
				+ "</ul></span>";

		return mensajeBase + solucion;
	}

	public String nombre_verificacion_gpu() {
		return "Verificação de GPU (OpenGL / Seleção de GPU)";
	}

	public String desactivar_parche_gpu() {
		return "Desativar verificação de GPU";
	}

	// ==================== CRASH ====================

	public String gpu_crash_posible() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O verificador de GPU pode ter causado o fechamento do jogo.</b>";
	}

	public String gpu_crash_causas() {
		return "A verificação começou mas não terminou. Isso geralmente indica uma falha no OpenGL ou nos drivers gráficos.<br><br>"
				+ "Causas possíveis:<br>" + "- Drivers desatualizados ou instáveis<br>" + "- Problemas com OpenGL<br>"
				+ "- GPUs antigas ou configurações híbridas";
	}

	public String gpu_crash_recomendaciones() {
		return "Recomendações:<br>" + "- Atualizar drivers da GPU<br>" + "- Forçar uso de GPU dedicada<br>"
				+ "- Evitar ambientes remotos ou virtualizados";
	}

	// ==================== NO ÓPTIMA ====================

	public String gpu_no_optima() {
		return "<b style='color:#" + config.obtenerColorAdvertencia()
				+ "'>O jogo não está usando a melhor GPU disponível.</b>";
	}

	public String gpu_no_optima_detalles() {
		return "Isso pode reduzir o desempenho (FPS baixos), mas normalmente não causa crashes por si só.";
	}

	public String gpu_recomendaciones_rendimiento() {
		return "Recomendações:<br>" + "- Forçar GPU dedicada no painel de controle<br>"
				+ "- Configurar Java/Minecraft em modo de alto desempenho";
	}

	// ==================== GENERALES ====================

	public String gpu_nota_precision() {
		return "<b>Nota:</b> Este sistema de detecção não é 100% perfeito.";
	}

	public String gpu_consumo_energia() {
		return "GPUs mais potentes consomem mais energia e podem reduzir a duração da bateria em laptops.";
	}

	public String gpu_parche_info() {
		return "Você pode desativar esta verificação usando o botão de solução rápida.";
	}

	@Override
	public String nombreVerificacionRaptorLake() {
		return "Aviso de Estabilidade da CPU Intel 13ª/14ª Geração";
	}

	@Override
	public String advertenciaRaptorLakeTitulo() {
		return "Possível instabilidade no processador Intel Raptor Lake";
	}

	@Override
	public String advertenciaRaptorLakeDetalle(String cpu, String microcode, String targetMicrocode) {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>" + "Foi detectado um processador " + cpu
				+ " com microcódigo " + microcode + "." + "</b> "
				+ "Processadores Intel de 13ª e 14ª gerações apresentaram problemas de instabilidade devido a um excesso de voltagem solicitado, "
				+ "o que pode encurtar a vida útil do processador.<br><br>"
				+ "Recomenda-se atualizar o microcódigo ou a BIOS da sua placa-mãe para uma versão que inclua o microcódigo <b>"
				+ targetMicrocode + "</b> ou superior. "
				+ "<b>Aviso:</b> Atualizar a BIOS envolve riscos se não for feito corretamente.<br><br>"
				+ "<i>Nota: Quase com certeza isso NÃO é a causa do seu crash atual, é apenas um aviso informativo sobre a saúde do hardware.</i>";
	}

	@Override
	public String desactivarVerificacionRaptorLake() {
		return "Não me avisar sobre isso novamente";
	}

	@Override
	public String verArticuloRaptorLake(String fuente) {
		return "Ler artigo em " + fuente;
	}

	@Override
	public String tituloMixins() {
		return "Explorador de Mixins";
	}

	@Override
	public String mixinsBotonLateral() {
		return "Mixins";
	}

	@Override
	public String mixinsRaiz() {
		return "Mixins encontrados";
	}

	@Override
	public String mixinsTodosLosMods() {
		return "Todos";
	}

	@Override
	public String mixinsModConMixin() {
		return "Mod com mixins";
	}

	@Override
	public String mixinsTooltipCombo() {
		return "Filtrar por mod que contenha mixins";
	}

	@Override
	public String mixinsRecargar() {
		return "Recarregar";
	}

	@Override
	public String mixinsDescompilarSeleccion() {
		return "Descompilar seleção";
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
		return "Targets do método";
	}

	@Override
	public String mixinsMetodos() {
		return "Métodos";
	}

	@Override
	public String mixinsCampos() {
		return "Campos";
	}

	@Override
	public String mixinsCantidad() {
		return "Quantidade de mixins";
	}

	@Override
	public String mixinsDetalleMixin() {
		return "Detalhes do mixin";
	}

	@Override
	public String mixinsDetalleTarget() {
		return "Detalhes do target";
	}

	@Override
	public String mixinsDetalleMetodo() {
		return "Detalhes do método mixin";
	}

	@Override
	public String mixinsDetalleCampo() {
		return "Detalhes do campo mixin";
	}

	@Override
	public String mixinsDetalleConflicto() {
		return "Detalhes do conflito";
	}

	@Override
	public String mixinsBuscarConflictos() {
		return "Buscar possíveis conflitos";
	}

	@Override
	public String mixinsResultadosConflictos() {
		return "Resultados de conflitos";
	}

	@Override
	public String mixinsConflictosPosibles() {
		return "Possíveis conflitos";
	}

	@Override
	public String mixinsErrorDescompilar() {
		return "Erro ao descompilar";
	}

	@Override
	public String mixinsColorPanel() {
		return "Cor do painel de mixins";
	}

	@Override
	public String mixinsColorTexto() {
		return "Cor do texto de mixins";
	}

	@Override
	public String mixinsColorTextoSuave() {
		return "Cor do texto secundário de mixins";
	}

	@Override
	public String mixinsAyudaUso1() {
		return "Esta ferramenta mostra mods com mixins do SpongePowered e permite inspecionar suas classes, targets, métodos e campos.";
	}

	@Override
	public String mixinsAyudaUso2() {
		return "Use o seletor superior para filtrar por um mod específico ou mostrar todos os mods com mixins.";
	}

	@Override
	public String mixinsAyudaUso3() {
		return "Expanda a árvore para ver cada mixin, suas classes alvo, os métodos anotados e os campos shadow.";
	}

	@Override
	public String mixinsAyudaUso4() {
		return "Clique com o botão direito em um mod, mixin, target, método ou campo para buscar possíveis conflitos com outros mixins.";
	}

	@Override
	public String mixinsAyudaUso5() {
		return "Você pode descompilar a seleção atual ou um resultado de conflito para inspecionar o código relacionado.";
	}

	@Override
	public String mixinsColorComboFondo() {
		return "Cor de fundo do seletor de mods";
	}

	@Override
	public String mixinsColorAreaContenidoFondo() {
		return "Cor de fundo do painel de detalhes";
	}

	@Override
	public String mixinsColorSeleccionTexto() {
		return "Cor de seleção de texto";
	}

	@Override
	public String mixinsColorSeleccionTextoActivo() {
		return "Cor do texto selecionado";
	}

	@Override
	public String mixinsColorAyudaTexto() {
		return "Cor do texto de ajuda";
	}

	@Override
	public String mixinsColorArbolFondo() {
		return "Cor de fundo da árvore";
	}

	@Override
	public String mixinsColorRendererSeleccionTexto() {
		return "Cor do texto selecionado na árvore";
	}

	@Override
	public String mixinsColorRendererSeleccionFondo() {
		return "Cor de fundo selecionada na árvore";
	}

	@Override
	public String mixinsColorRendererBordeSeleccion() {
		return "Cor da borda de seleção na árvore";
	}

	@Override
	public String depmapTitulo() {
		return "Mapa de Dependências";
	}

	@Override
	public String depmapBotonLateral() {
		return "DepMap";
	}

	@Override
	public String depmapPestanaMapa() {
		return "Mapa";
	}

	@Override
	public String depmapPestanaDependientes() {
		return "Dependentes";
	}

	@Override
	public String depmapRecargar() {
		return "Recarregar";
	}

	@Override
	public String depmapDescompilarSeleccion() {
		return "Descompilar seleção";
	}

	@Override
	public String depmapVerReferencias() {
		return "Ver referências";
	}

	@Override
	public String depmapDependencias() {
		return "Dependências";
	}

	@Override
	public String depmapDependientes() {
		return "Dependentes";
	}

	@Override
	public String depmapDependiente() {
		return "Dependente";
	}

	@Override
	public String depmapSinDependencias() {
		return "Sem dependentes";
	}

	@Override
	public String depmapSeleccionarMod() {
		return "Selecionar mod";
	}

	@Override
	public String depmapSeleccionarModBase() {
		return "Mod base";
	}

	@Override
	public String depmapSeleccionarDependiente() {
		return "Mod dependente";
	}

	@Override
	public String depmapSeleccionarPaquete() {
		return "Pacote";
	}

	@Override
	public String depmapComprobarNoAlineadas() {
		return "Verificar desalinhados";
	}

	@Override
	public String depmapResultadoNoAlineadas() {
		return "Resultados de dependências desalinhadas";
	}

	@Override
	public String depmapClaseInexistente() {
		return "Classe inexistente";
	}

	@Override
	public String depmapClaseReferenciada() {
		return "Classe referenciada";
	}

	@Override
	public String depmapOrigen() {
		return "Origem";
	}

	@Override
	public String depmapDestino() {
		return "Destino";
	}

	@Override
	public String depmapDependenciaDetalle() {
		return "Detalhes da dependência";
	}

	@Override
	public String depmapReferenciaDetalle() {
		return "Detalhes da referência";
	}

	@Override
	public String depmapMetodoOrigen() {
		return "Método de origem";
	}

	@Override
	public String depmapModBase() {
		return "Mod base";
	}

	@Override
	public String depmapTodos() {
		return "Todos";
	}

	@Override
	public String depmapSeleccioneUnMod() {
		return "Selecione um mod";
	}

	@Override
	public String depmapSeleccioneParametrosNoAlineadas() {
		return "Selecione o mod base, o dependente e o pacote";
	}

	@Override
	public String depmapSeleccioneClaseParaDescompilar() {
		return "Selecione uma referência ou descoberta para descompilar";
	}

	@Override
	public String depmapErrorDescompilar() {
		return "Erro ao descompilar";
	}

	@Override
	public String depmapAyuda1() {
		return "Esta ferramenta constrói um mapa de dependências entre mods usando referências de classes entre eles.";
	}

	@Override
	public String depmapAyuda2() {
		return "A aba de mapa mostra um gráfico de bolhas com cada mod ligado às dependências que usa.";
	}

	@Override
	public String depmapAyuda3() {
		return "A aba de dependentes ordena os mods do que tem mais dependentes até o que não tem nenhum.";
	}

	@Override
	public String depmapAyuda4() {
		return "Você pode inspecionar referências específicas entre um mod e suas dependências, bem como descompilar classes relacionadas.";
	}

	@Override
	public String depmapAyuda5() {
		return "A verificação de dependências desalinhadas procura referências a classes inexistentes dentro de um pacote ou subpacote do mod base.";
	}

	@Override
	public String depmapColorPanel() {
		return "Cor dos painéis";
	}

	@Override
	public String depmapColorTexto() {
		return "Cor do texto principal";
	}

	@Override
	public String depmapColorTextoSecundario() {
		return "Cor do texto secundário";
	}

	@Override
	public String depmapColorAyudaTexto() {
		return "Cor do texto de ajuda";
	}

	@Override
	public String depmapColorGrafoFondo() {
		return "Cor de fundo do gráfico";
	}

	@Override
	public String depmapColorListaFondo() {
		return "Cor de fundo das listas";
	}

	@Override
	public String depmapColorArbolFondo() {
		return "Cor de fundo da árvore";
	}

	@Override
	public String depmapColorNodo() {
		return "Cor dos nós do gráfico";
	}

	@Override
	public String depmapColorEnlace() {
		return "Cor dos links do gráfico";
	}

	@Override
	public String depmapColorSeleccion() {
		return "Cor de seleção";
	}

	@Override
	public String depmapColorSeleccionTexto() {
		return "Cor do texto selecionado";
	}

	@Override
	public String nombreProblemaAzureLibAnimaciones() {
		return "Problema com um addon do AzureLib";
	}

	@Override
	public String mensajeProblemaAzureLibAnimaciones() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um erro do AzureLib ao carregar animações.</b>"
				+ "<p>O jogo encontrou um JSON de animações com um formato incorreto.</p>"
				+ "<p>Este problema geralmente é causado por um dos mods ou addons que usam <b>AzureLib</b>.</p>"
				+ "<p><b>Recomendação:</b></p>" + "<ul>"
				+ "<li>Use o <b>DepMap</b> na barra lateral para localizar todos os addons que dependem do AzureLib.</li>"
				+ "<li>Tente iniciar o jogo sem alguns desses addons até encontrar o que está falhando.</li>" + "</ul>";
	}

	@Override
	public String nombreProblemaDecocraftNatureEssentialPartnerMod() {
		return "Problema com Decocraft Nature";
	}

	@Override
	public String mensajeProblemaDecocraftNatureEssentialPartnerMod() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Foi detectado um problema causado por Decocraft Nature.</b>"
				+ "<p>O erro ocorre ao inicializar a configuração de mixin "
				+ "<code>com/razz/essentialpartnermod/mixins.json</code>.</p>"
				+ "<p>Este problema pode ser corrigido editando o arquivo JAR do mod.</p>" + "<p><b>Passos:</b></p>"
				+ "<ul>"
				+ "<li>Abra o arquivo JAR com um compactador como File Roller, Ark, WinRAR, 7-Zip ou WinZip.</li>"
				+ "<li>Vá para <code>META-INF/MANIFEST.MF</code>.</li>" + "<li>Exclua esta linha:</li>" + "</ul>"
				+ "<code>MixinConfigs: com/razz/essentialpartnermod/mixins.json</code>"
				+ "<p><b>Importante:</b> mantenha a única linha vazia no final do arquivo.</p>";
	}

	@Override
	public String mensajeTetraDeserializadorModeloEstatico() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro detectado no Tetra ou em um de seus addons.</b>"
				+ "<p>O log indica que não foi encontrado um desserializador para um tipo de modelo usado pelo <b>Tetra</b> ou por algum de seus complementos.</p>"
				+ "<p><b>Passos recomendados:</b></p>" + "<ul>"
				+ "<li>Primeiro, remova ou desative os <b>addons do Tetra</b> e tente novamente.</li>"
				+ "<li>Se o erro persistir, tente remover também o <b>Tetra</b>.</li>"
				+ "<li>Você pode tentar localizar addons relacionados ao Tetra no <b>DepMap</b>, embora nem sempre apareçam lá.</li>"
				+ "</ul>"
				+ "<p>Em alguns casos, o problema provém de um addon, mas em outros é causado pelo próprio <b>Tetra</b>.</p>";
	}

	@Override
	public String nombreTetraDeserializadorModeloEstatico() {
		return "Erro de desserialização de modelo no Tetra";
	}

	@Override
	public String mensajeSimpleEmotesSetupAnimTail() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro detectado no Simple Emotes.</b>"
				+ "<p>O log contém a string <b>$simpleemotes$setupAnimTAIL</b>, a qual aponta diretamente para o mod <b>Simple Emotes</b>.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Remova ou desative o <b>Simple Emotes</b> e tente novamente.</li>"
				+ "<li>Se você usa mods que alteram animações do jogador ou do modelo, verifique possíveis incompatibilidades com o <b>Simple Emotes</b>.</li>"
				+ "<li>Atualize o <b>Simple Emotes</b> e qualquer mod relacionado a animações para versões compatíveis.</li>"
				+ "</ul>"
				+ "<p>Este erro geralmente indica que o <b>Simple Emotes</b> está diretamente envolvido na falha.</p>";
	}

	@Override
	public String nombreSimpleEmotesSetupAnimTail() {
		return "Erro no Simple Emotes";
	}

	@Override
	public String mensajeAdvertenciaSKLauncher() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorAdvertencia() + "'>"
				+ "Aviso sobre o SKLauncher.</b>"
				+ "<p>Nos últimos meses, foram observados vários casos de <b>corrupção</b> e outros problemas relacionados ao <b>SKLauncher</b>.</p>"
				+ "<p>Isso não significa que o SKLauncher seja sempre a causa do erro, mas pode estar contribuindo para o problema.</p>"
				+ "<p><b>Sinais de possível corrupção:</b></p>" + "<ul>"
				+ "<li>O jogo fecha muito cedo durante a inicialização.</li>"
				+ "<li>O jogo também falha mesmo <b>sem mods instalados</b>.</li>" + "</ul>"
				+ "<p>Se ocorrer algum desses casos, tente usar <b>outro launcher</b> para verificar se o problema desaparece.</p>"
				+ "<p>Consulte a lista de launchers recomendados aqui:</p>"
				+ "<p><a href='https://pagure.io/CrashDetectorMC/blob/main/f/src/main/resources/docs/ingles/minecraft/Launchers.md'>Ver documentação de launchers</a></p>";
	}

	@Override
	public String nombreAdvertenciaSKLauncher() {
		return "Aviso: possíveis problemas com o SKLauncher";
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
		return "Escanear servidores e malware";
	}

	@Override
	public String guardEscanearServidores() {
		return "Buscar servidores";
	}

	@Override
	public String guardEscanearMalware() {
		return "Buscar malware";
	}

	@Override
	public String guardTablaServidores() {
		return "Servidores problemáticos";
	}

	@Override
	public String guardTablaMalware() {
		return "Descobertas de malware";
	}

	@Override
	public String guardColServidor() {
		return "Servidor";
	}

	@Override
	public String guardColDefinicion() {
		return "Definição";
	}

	@Override
	public String guardColMensaje() {
		return "Mensagem";
	}

	@Override
	public String guardColUbicacion() {
		return "Localização";
	}

	@Override
	public String guardColClase() {
		return "Classe";
	}

	@Override
	public String guardColCfr() {
		return "CFR";
	}

	@Override
	public String guardCfr() {
		return "Descompilar";
	}

	@Override
	public String guardCfrTitulo() {
		return "Código descompilado";
	}

	@Override
	public String guardDescripcion1() {
		return "Esta ferramenta permite buscar servidores problemáticos e possíveis descobertas de malware em mods.";
	}

	@Override
	public String guardDescripcion2() {
		return "Pode haver falsos positivos, especialmente quando outras definições ou scanners de malware são agressivos.";
	}

	@Override
	public String guardDescripcion3() {
		return "A verificação de servidores usa definições externas. Se você não as tiver baixado, precisará baixá-las primeiro.";
	}

	@Override
	public String guardDescripcion4() {
		return "Se você já tiver definições locais, a ferramenta permitirá decidir se deseja reutilizá-las ou atualizá-las.";
	}

	@Override
	public String guardDescripcion5() {
		return "Na tabela de malware, se uma classe estiver disponível, você poderá descompilá-la com CFR para inspecioná-la.";
	}

	@Override
	public String guardEstadoEscaneandoTodo() {
		return "Escaneando servidores e malware...";
	}

	@Override
	public String guardEstadoEscaneandoServidores() {
		return "Buscando servidores problemáticos...";
	}

	@Override
	public String guardEstadoEscaneandoMalware() {
		return "Buscando malware...";
	}

	@Override
	public String guardEstadoListo() {
		return "Pronto";
	}

	@Override
	public String guardDefsNoEncontradasTitulo() {
		return "Definições não encontradas";
	}

	@Override
	public String guardDefsNoEncontradasMensaje() {
		return "Definições de servidor não encontradas. Deseja baixá-las agora?";
	}

	@Override
	public String guardDefsDescargar() {
		return "Baixar";
	}

	@Override
	public String guardDefsCancelar() {
		return "Cancelar";
	}

	@Override
	public String guardDefsActualizarTitulo() {
		return "Definições de servidor";
	}

	@Override
	public String guardDefsActualizarMensaje() {
		return "Já existem definições locais. Você deseja usá-las como estão ou atualizá-las?";
	}

	@Override
	public String guardDefsUsarLocales() {
		return "Usar locais";
	}

	@Override
	public String guardDefsActualizar() {
		return "Atualizar";
	}

	@Override
	public String guardFuenteDefinicionesTLauncher() {
		return "Lista do TLauncher";
	}

	@Override
	public String guardErrorDescompilar() {
		return "Erro ao descompilar";
	}

	@Override
	public String guardColorPanel() {
		return "Cor do painel";
	}

	@Override
	public String guardColorTexto() {
		return "Cor do texto";
	}

	@Override
	public String guardColorTextoSecundario() {
		return "Cor do texto secundário";
	}

	@Override
	public String guardColorTabla() {
		return "Cor das tabelas";
	}

	@Override
	public String guardColorSeleccion() {
		return "Cor da seleção";
	}

	@Override
	public String guardColorSeleccionTexto() {
		return "Cor do texto selecionado";
	}

	@Override
	public String texto_de_boton_compartir_instancia_modpack() {
		return "Compartilhar instância/modpack";
	}

	@Override
	public String popup_compartir_instancia_modpack() {
		return "A função para compartilhar a instância ou o modpack ainda não está implementada.";
	}

	@Override
	public String colorBotonCompartirVerdeOscuro() {
		return "Cor do botão principal de compartilhamento";
	}

	@Override
	public String colorBotonCompartirVerdeClaro() {
		return "Cor do botão de compartilhamento de links";
	}

	@Override
	public String colorTextoBotonesCompartir() {
		return "Cor do texto dos botões de compartilhamento";
	}

	@Override
	public String compartirInstanciaTitulo() {
		return "Compartilhar instância";
	}

	@Override
	public String compartirInstanciaBotonLateral() {
		return "Compartilhar instância";
	}

	@Override
	public String compartirInstanciaFormato() {
		return "Formato";
	}

	@Override
	public String compartirInstanciaServicio() {
		return "Serviço de upload";
	}

	@Override
	public String compartirInstanciaBotonCompartir() {
		return "Empacotar e compartilhar";
	}

	@Override
	public String compartirInstanciaBotonRefrescar() {
		return "Atualizar";
	}

	@Override
	public String compartirInstanciaEstadoListo() {
		return "Pronto";
	}

	@Override
	public String compartirInstanciaEstadoEmpaquetando() {
		return "Empacotando seleção...";
	}

	@Override
	public String compartirInstanciaEstadoSubiendo() {
		return "Enviando arquivo...";
	}

	@Override
	public String compartirInstanciaEstadoError() {
		return "Erro";
	}

	@Override
	public String compartirInstanciaCodigo() {
		return "Código";
	}

	@Override
	public String compartirInstanciaEnlace() {
		return "Link";
	}

	@Override
	public String compartirInstanciaMantenerAbierto() {
		return "Você deve manter o aplicativo aberto para que a transferência permaneça disponível.";
	}

	@Override
	public String compartirInstanciaSinSeleccion() {
		return "Nenhuma pasta ou arquivo selecionado.";
	}

	@Override
	public String compartirInstanciaFormatoNoSoportado() {
		return "Esse formato ainda não é suportado.";
	}

	@Override
	public String compartirInstanciaServicioNoDisponible() {
		return "O serviço selecionado não está disponível.";
	}

	@Override
	public String compartirInstanciaSubidaCompleta() {
		return "Transferência iniciada com sucesso.";
	}

	@Override
	public String compartirInstanciaErrorSubir() {
		return "Não foi possível enviar o arquivo selecionado.";
	}

	@Override
	public String compartirInstanciaColorPanel() {
		return "Cor do painel";
	}

	@Override
	public String compartirInstanciaColorTexto() {
		return "Cor do texto";
	}

	@Override
	public String compartirInstanciaPolitica1() {
		return "Tipos recomendados: mods, configs, saves, worlds, datapacks, pacotes de recursos e arquivos de opções. Evite incluir material privado desnecessário.";
	}

	@Override
	public String compartirInstanciaPolitica2() {
		return "Extensões podem adicionar seus próprios serviços de upload. Os serviços integrados por padrão devem ser mostrados aqui.";
	}

	@Override
	public String compartirInstanciaPolitica3() {
		return "wormhole.app: até 5 GiB como upload normal; entre 5 e 10 GiB requer manter o remetente aberto. Na implementação atual do projeto, a integração real ainda está pendente.";
	}

	@Override
	public String compartirInstanciaPolitica4() {
		return "limewire.com: destinado como um serviço com retenção temporária. Ainda não é suportado por esta implementação.";
	}

	@Override
	public String compartirInstanciaPolitica5() {
		return "bittorrent: modo mais seguro por ser distribuição P2P direta, sem hospedagem central. Ainda não é suportado por esta implementação.";
	}

	@Override
	public String compartirInstanciaPolitica6() {
		return "Por padrão, as pastas e arquivos mais comuns de uma instância são selecionados para facilitar o suporte técnico.";
	}

	@Override
	public String compartirInstanciaPolitica7() {
		return "Se você incluir a pasta interna do " + Statics.nombre_cd.obtener()
				+ ", configurações, logs e dados auxiliares também serão enviados, então você pode desmarcá-la se não for necessário.";
	}

	@Override
	public String malware_fracturiser_detectado() {
		return "Possível Fracturiser detectado. Evidências:";
	}

	@Override
	public String malware_info_stealer_detectado() {
		return "Possível ladrão de informações detectado. Evidências:";
	}

	@Override
	public String malware_evidencia_clase_sospechosa() {
		return "Classe suspeita:";
	}

	@Override
	public String malware_evidencia_archivo_sospechoso() {
		return "Arquivo suspeito:";
	}

	@Override
	public String malware_brightsdk_detectado() {
		return "Possível Bright SDK detectado. Evidências:";
	}

	@Override
	public String malware_evidencia_paquete_sospechoso() {
		return "Pacote suspeito:";
	}

	@Override
	public String docsTituloVentana() {
		return "Leitor de documentos";
	}

	@Override
	public String docsAyudaDeUso() {
		return "<b>Como usar este leitor</b><br>"
				+ "Selecione um idioma na parte inferior para ver a documentação disponível nesse idioma.<br>"
				+ "No painel esquerdo, você pode navegar por pastas e documentos.<br>"
				+ "Ao clicar em um documento, seu conteúdo aparecerá à direita.<br>"
				+ "Links internos com o protocolo <b>docs://</b> abrem outros documentos dentro deste mesmo leitor.";
	}

	@Override
	public String docsArbolTitulo() {
		return "Documentos";
	}

	@Override
	public String docsVisorTitulo() {
		return "Conteúdo";
	}

	@Override
	public String docsNoHayDocumentos() {
		return "Não há documentos para este idioma.";
	}

	@Override
	public String docsNoHayMarkdown() {
		return "Nenhum arquivo Markdown encontrado neste idioma.";
	}

	@Override
	public String docsDocumentoNoEncontrado() {
		return "O documento solicitado não foi encontrado.";
	}

	@Override
	public String docsErrorAlAbrirDocumento() {
		return "Erro ao abrir o documento:";
	}

	@Override
	public String docsCargando() {
		return "Carregando documentos...";
	}

	@Override
	public String docsImagenNoDisponible() {
		return "Ilustração não disponível";
	}

	@Override
	public String colorPanelSecundario() {
		return "Cor do painel secundário";
	}

	@Override
	public String colorTextoSuave() {
		return "Cor do texto suave";
	}

	@Override
	public String colorSeleccion() {
		return "Cor da seleção";
	}

	@Override
	public String colorFondoDocumento() {
		return "Cor de fundo do documento";
	}

	@Override
	public String iaTituloVentana() {
		return "IA";
	}

	@Override
	public String iaTituloPrincipal() {
		return "Análise com IA";
	}

	@Override
	public String iaDescripcionTitulo() {
		return "Agente de análise de crashes";
	}

	@Override
	public String iaDescripcionCuerpo() {
		return "Esta ferramenta abre um agente externo que pode ajudar você a analisar crashes, erros e registros relacionados ao Minecraft.";
	}

	@Override
	public String iaDescripcionUso() {
		return "Para usar este sistema, abra o link, faça login com uma conta do Baidu e depois use o agente para revisar seu crash ou seus logs.";
	}

	@Override
	public String iaAvisoCuentaBaidu() {
		return "Você precisará de uma conta do Baidu para acessar o agente.";
	}

	@Override
	public String iaCopiarEnlace() {
		return "Copiar link";
	}

	@Override
	public String iaAbrirEnlace() {
		return "Abrir link";
	}

	@Override
	public String iaImagenNoDisponible() {
		return "Imagem não disponível";
	}

	@Override
	public String mensajeOculusIrisUnknownShaderVariable() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possível erro de shaders com Oculus ou Iris detectado.</b>"
				+ "<p>O log contém tanto <b>kroppeb.stareval.resolver.ExpressionResolver.resolveExpressionInternal</b> "
				+ "quanto <b>java.lang.RuntimeException: Unknown variable:</b>.</p>"
				+ "<p>Esta combinação geralmente indica um problema ao avaliar uma variável dentro de um shader, "
				+ "frequentemente relacionado ao <b>Oculus</b>, <b>Iris</b> ou ao <b>pacote de shaders</b> em uso.</p>"
				+ "<p><b>Ordem recomendada de teste:</b></p>" + "<ul>"
				+ "<li>Primeiro, inicie o jogo <b>sem shaders ativados</b>.</li>"
				+ "<li>Se o problema persistir, tente iniciar <b>sem Oculus ou Iris</b>.</li>"
				+ "<li>Atualize o <b>Oculus/Iris</b>, o <b>pacote de shaders</b> e os mods gráficos relacionados.</li>"
				+ "<li>Se você usa outros mods de renderização ou gráficos, verifique incompatibilidades entre eles.</li>"
				+ "</ul>"
				+ "<p>Na prática, essa falha geralmente vem do <b>pacote de shaders</b> ou de sua interação com o <b>Oculus/Iris</b>.</p>";
	}

	@Override
	public String nombreOculusIrisUnknownShaderVariable() {
		return "Possível erro de shaders com Oculus/Iris";
	}

	@Override
	public String mensajeItemNoExiste(String itemFaltante, String namespace) {
		String itemHtml = itemFaltante == null || itemFaltante.isEmpty() ? "(desconhecido)" : itemFaltante;
		String namespaceHtml = namespace == null || namespace.isEmpty() ? "(desconhecido)" : namespace;

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Tentativa de usar um item que não existe.</b>" + "<p>O log contém a linha <b>Item: " + itemHtml
				+ " does not exist</b>.</p>"
				+ "<p>Isso normalmente significa que algum <b>datapack</b>, <b>mod</b> ou <b>configuração</b> "
				+ "está referenciando um item que não está presente no jogo.</p>" + "<p><b>O que verificar:</b></p>"
				+ "<ul>" + "<li>Verifique se você tem instalado o mod que deveria fornecer o item <b>" + itemHtml
				+ "</b>.</li>"
				+ "<li>Se já tiver, pode ser a <b>versão incorreta</b>, o item foi alterado ou removido, "
				+ "ou o mod está com problemas e deve ser removido.</li>"
				+ "<li>Se não tiver esse mod, tente <b>instalá-lo</b>.</li>" + "</ul>"
				+ "<p><b>Para descobrir qual mod ou datapack está pedindo esse item:</b></p>" + "<ul>"
				+ "<li>Use a utilidade <b>grepr</b> na barra lateral.</li>" + "<li><b>Não</b> selecione uma pasta.</li>"
				+ "<li>Ative a opção <b>search in archives</b>.</li>"
				+ "<li>No texto de busca, escreva o <b>namespace</b>, ou seja, a parte antes dos dois pontos: " + "<b>"
				+ namespaceHtml + "</b>.</li>" + "</ul>"
				+ "<p>Isso geralmente ajuda a encontrar qual arquivo, mod ou datapack está fazendo a referência inválida.</p>";
	}

	@Override
	public String nombreItemNoExiste() {
		return "Item inexistente referenciado";
	}

	@Override
	public String mensajeCobblemonPinkanIslandsRhyhornModelo() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro de modelo detectado para Rhyhorn.</b>"
				+ "<p>O log contém a linha <b>Unable to load model cobblemon:rhyhorn_male.geo for cobblemon:rhyhorn</b>.</p>"
				+ "<p>Embora o modelo use o namespace do <b>Cobblemon</b>, esta linha geralmente é causada pelo mod "
				+ "<b>Cobblemon: Pinkan Islands</b>, de onde provém esse <b>Rhyhorn</b>.</p>"
				+ "<p><b>O que tentar:</b></p>" + "<ul>"
				+ "<li>Remova ou desative o <b>Cobblemon: Pinkan Islands</b> e tente novamente.</li>"
				+ "<li>Atualize o <b>Cobblemon</b> e o <b>Cobblemon: Pinkan Islands</b> para versões compatíveis entre si.</li>"
				+ "<li>Se o problema começou após atualizar um desses mods, tente uma combinação de versões diferente.</li>"
				+ "</ul>"
				+ "<p>Esta falha normalmente indica um modelo faltante, mal registrado ou incompatível dentro do "
				+ "<b>Cobblemon: Pinkan Islands</b>.</p>";
	}

	@Override
	public String nombreCobblemonPinkanIslandsRhyhornModelo() {
		return "Erro de modelo do Rhyhorn no Cobblemon: Pinkan Islands";
	}

	@Override
	public String mensajeColdSweatInitDynamicTags() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro detectado no Cold Sweat.</b>"
				+ "<p>O log contém indícios como <b>$cold_sweat$onBuildStart</b>, "
				+ "<b>InitDynamicTagsEvent.fillTag</b> e um <b>NullPointerException</b> onde "
				+ "o registro aparece como nulo.</p>"
				+ "<p>Isso geralmente indica um problema do <b>Cold Sweat</b> ao construir ou preencher "
				+ "<b>tags dinâmicas</b>, normalmente por incompatibilidade, erro interno do mod "
				+ "ou uma combinação conflituosa com outro mod ou datapack.</p>" + "<p><b>O que tentar:</b></p>"
				+ "<ul>" + "<li>Remova ou desative o <b>Cold Sweat</b> e tente novamente.</li>"
				+ "<li>Atualize o <b>Cold Sweat</b> para uma versão compatível com sua versão do Minecraft e seu loader.</li>"
				+ "<li>Se você usa datapacks ou mods que alteram <b>tags</b>, <b>biomas</b>, <b>temperaturas</b> ou registros relacionados, verifique-os também.</li>"
				+ "<li>Se o erro começou após atualizar mods, tente uma combinação de versões diferente.</li>" + "</ul>"
				+ "<p>Neste caso, o <b>Cold Sweat</b> está diretamente envolvido na falha.</p>";
	}

	@Override
	public String nombreColdSweatInitDynamicTags() {
		return "Erro do Cold Sweat em tags dinâmicas";
	}

	@Override
	public String mensajeClassCastExceptionGeneral(String lineaClassCast) {
		String detalle = lineaClassCast == null || lineaClassCast.isEmpty() ? ""
				: "<p><b>Linha detectada:</b></p><p><code>" + lineaClassCast + "</code></p>";

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Detectado um ClassCastException.</b>"
				+ "<p>Isso significa que uma classe foi tratada como se fosse outra classe ou interface incompatível.</p>"
				+ detalle + "<p>Esse tipo de erro geralmente é causado por uma das seguintes situações:</p>" + "<ul>"
				+ "<li><b>Dois mods incompatíveis</b> entre si.</li>"
				+ "<li><b>Mixins</b>, <b>transformers</b> ou patches que modificam uma classe e fazem com que outra parte do jogo espere um tipo diferente.</li>"
				+ "<li>Outros mods presentes no <b>stacktrace</b> que estão causando a conversão de tipo incorreta.</li>"
				+ "</ul>" + "<p><b>O que verificar:</b></p>" + "<ul>"
				+ "<li>Verifique as linhas do <b>stacktrace</b> relacionadas a este erro.</li>"
				+ "<li>Preste atenção especial aos nomes de mods ou classes no formato <b>$modid$algo</b>, pois costumam indicar os mods envolvidos.</li>"
				+ "<li>Tente atualizar, remover ou isolar mods que pareçam estar relacionados à conversão inválida.</li>"
				+ "</ul>"
				+ "<p>Embora um <b>ClassCastException</b> nem sempre seja fatal, na maioria das vezes ele é.</p>";
	}

	@Override
	public String nombreClassCastExceptionGeneral() {
		return "ClassCastException detectado";
	}

	@Override
	public String mensajeValkyrienSkiesTournamentLithiumPoiInjection() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possível incompatibilidade entre Valkyrien Skies Tournament e Lithium/Radium detectada.</b>"
				+ "<p>O log contém uma <b>InvalidInjectionException</b> onde aparece um mixin do "
				+ "<b>Lithium</b> sobre <b>POI</b> junto com <b>valkyrienskies-common.mixins.json:feature.poi.MixinPOIManager</b>.</p>"
				+ "<p>Esse problema geralmente ocorre ao usar uma <b>versão antiga do Lithium</b> ou um "
				+ "<b>fork baseado em Lithium antigo</b>, como <b>Radium Reforged</b>, junto com "
				+ "<b>VS Tournament</b>.</p>" + "<p><b>O que tentar:</b></p>" + "<ul>"
				+ "<li>Atualize o <b>Lithium</b> para uma versão mais nova e compatível.</li>"
				+ "<li>Se estiver no <b>Forge/NeoForge</b> e usar <b>Radium Reforged</b> ou outro fork antigo, remova-o.</li>"
				+ "<li>Em vez disso, teste o <b>Harium</b>, que é um fork moderno do Radium sincronizado com melhorias recentes do Lithium.</li>"
				+ "<li>Se o problema começou após atualizar mods, verifique a combinação exata entre <b>VS Tournament</b> e seu mod de otimização AI/POI.</li>"
				+ "</ul>"
				+ "<p>Na prática, essa falha geralmente vem de uma implementação antiga de <b>Lithium/Radium</b> que não funciona bem com <b>VS Tournament</b>.</p>";
	}

	@Override
	public String nombreValkyrienSkiesTournamentLithiumPoiInjection() {
		return "Incompatibilidade do VS Tournament com Lithium/Radium";
	}

	@Override
	public String mensajeVSTournamentVSConfigClassNoExiste() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O VS Tournament parece ser muito antigo para sua versão do Valkyrien Skies.</b>"
				+ "<p>O log contém um <b>NoClassDefFoundError</b> para "
				+ "<b>org/valkyrienskies/core/impl/config/VSConfigClass</b> e também uma linha de "
				+ "<b>org.valkyrienskies.tournament.TournamentMod.init(...)</b>.</p>"
				+ "<p>Isso geralmente significa que você tem uma <b>versão antiga do VS Tournament</b> que tenta "
				+ "usar classes internas antigas do <b>Valkyrien Skies</b> que não existem mais.</p>"
				+ "<p><b>O que fazer:</b></p>" + "<ul>" + "<li>Remova o <b>VS Tournament</b> antigo.</li>"
				+ "<li>Use o <b>VS Tournament Reforged</b> no lugar.</li>"
				+ "<li>Verifique também se a versão do <b>Valkyrien Skies</b> corresponde à versão suportada pelo addon.</li>"
				+ "</ul>"
				+ "<p>A recomendação de mudar para o <b>VS Tournament Reforged</b> se alinha ao estado atual do projeto: "
				+ "a versão original do Tournament ainda está listada como mod antigo para 1.18.2, enquanto o "
				+ "<b>VS Tournament Reforged</b> é publicado separadamente e atualmente anuncia suporte para Valkyrien "
				+ "2.4.9+ no Forge 1.20.1.</p>";
	}

	@Override
	public String nombreVSTournamentVSConfigClassNoExiste() {
		return "VS Tournament antigo incompatível com Valkyrien Skies";
	}

	public String curseForgeClaveApiMundial() {
		return "Chave de API Global do CurseForge";
	}

	public String curseForgeEndpoint() {
		return "Endpoint do CurseForge";
	}

	public String tlmodsEndpoint() {
		return "Endpoint do TLMods";
	}

	public String minecraftStorageEndpoint() {
		return "Endpoint do MinecraftStorage";
	}

	public String autoBackupActivado() {
		return "Backup automático ativado";
	}

	public String autoBackupFrecuencia() {
		return "Frequência do backup automático";
	}

	public String autoBackupDiasConservar() {
		return "Dias para manter backups automáticos";
	}

	public String autoBackupTamanoMaximoMB() {
		return "Tamanho máximo dos backups automáticos (MB)";
	}

	public String actualizadorModsTitulo() {
		return "Atualizador de mods";
	}

	public String actualizadorModsBotonSidebar() {
		return "Atualizador";
	}

	public String actualizadorModsDescripcion() {
		return "Verifica atualizações disponíveis para os mods do modpack. Você pode atualizar todos ou aplicar atualizações individuais.";
	}

	public String actualizadorModsBotonEscanear() {
		return "Buscar atualizações";
	}

	public String actualizadorModsBotonActualizarTodo() {
		return "Atualizar tudo";
	}

	public String actualizadorModsBotonActualizarUno() {
		return "Atualizar";
	}

	public String actualizadorModsEstadoListo() {
		return "Pronto";
	}

	public String actualizadorModsEstadoEscaneando() {
		return "Buscando atualizações...";
	}

	public String actualizadorModsEstadoActualizando() {
		return "Atualizando...";
	}

	public String actualizadorModsEstadoSinActualizaciones() {
		return "Não há atualizações disponíveis.";
	}

	public String actualizadorModsEstadoEncontradas(int n) {
		return "Atualizações encontradas: " + n;
	}

	public String actualizadorModsEstadoActualizadas(int n) {
		return "Atualizações aplicadas: " + n;
	}

	public String actualizadorModsEstadoError() {
		return "Erro ao atualizar.";
	}

	public String actualizadorModsSinSeleccion() {
		return "Nenhuma atualização selecionada.";
	}

	public String actualizadorModsColumnaMod() {
		return "Mod";
	}

	public String actualizadorModsColumnaActual() {
		return "Atual";
	}

	public String actualizadorModsColumnaNueva() {
		return "Nova";
	}

	public String actualizadorModsColumnaFuente() {
		return "Fonte";
	}

	public String actualizadorModsColumnaLoader() {
		return "Loader";
	}

	public String actualizadorModsColumnaRuta() {
		return "Caminho";
	}

	public String actualizadorModsColumnaAccion() {
		return "Ação";
	}

	public String actualizadorModsColorFondo() {
		return "Atualizador: fundo";
	}

	public String actualizadorModsColorPanel() {
		return "Atualizador: painel";
	}

	public String actualizadorModsColorTexto() {
		return "Atualizador: texto";
	}

	public String actualizadorModsColorTextoSuave() {
		return "Atualizador: texto suave";
	}

	public String actualizadorModsColorBoton() {
		return "Atualizador: botão";
	}

	public String actualizadorModsColorBotonTexto() {
		return "Atualizador: texto do botão";
	}

	public String actualizadorModsColorTabla() {
		return "Atualizador: tabela";
	}

	public String actualizadorModsColorSeleccion() {
		return "Atualizador: seleção";
	}

	public String importadorYumeiriTeExtraniamos() {
		return "Sentimos sua falta, Yumeiri Reyu.";
	}

	public String importadorColorFondo() {
		return "Importador: fundo";
	}

	public String importadorColorPanel() {
		return "Importador: painel";
	}

	public String importadorColorTexto() {
		return "Importador: texto";
	}

	public String importadorColorTextoSuave() {
		return "Importador: texto suave";
	}

	public String importadorColorBoton() {
		return "Importador: botão";
	}

	public String importadorColorBotonTexto() {
		return "Importador: texto do botão";
	}

	public String importadorColorBorde() {
		return "Importador: borda";
	}

	public String importadorConflictoTitulo() {
		return "Conflito ao importar";
	}

	public String importadorConflictoMensaje() {
		return "Já existe um arquivo no destino.";
	}

	public String importadorRuta() {
		return "Caminho";
	}

	public String importadorArchivoExistente() {
		return "Arquivo existente";
	}

	public String importadorArchivoNuevo() {
		return "Arquivo importado";
	}

	public String importadorTamano() {
		return "Tamanho";
	}

	public String importadorFecha() {
		return "Última modificação";
	}

	public String importadorInfoMod() {
		return "Informações do mod";
	}

	public String importadorModImportadoMasNuevo() {
		return "O mod importado parece ser mais novo.";
	}

	public String importadorModImportadoMasViejo() {
		return "O mod importado parece ser mais antigo.";
	}

	public String importadorBotonReemplazar() {
		return "Substituir";
	}

	public String importadorBotonSaltar() {
		return "Ignorar";
	}

	public String importadorBotonRenombrar() {
		return "Renomear novo";
	}

	public String importadorModpackTitulo() {
		return "Importar modpack";
	}

	public String importadorModpackBotonSidebar() {
		return "Importar";
	}

	public String importadorModpackDescripcion() {
		return "Importa um modpack para a instância atual. Você pode arrastar um arquivo .zip, .mrpack ou outro formato suportado, ou selecioná-lo manualmente.";
	}

	public String importadorModpackFormato() {
		return "Formato";
	}

	public String importadorModpackArrastraArchivo() {
		return "Arraste seu modpack aqui ou selecione um arquivo";
	}

	public String importadorModpackBotonSeleccionar() {
		return "Selecionar arquivo";
	}

	public String importadorModpackBotonImportar() {
		return "Importar";
	}

	public String importadorModpackSeleccionarArchivo() {
		return "Selecionar modpack";
	}

	public String importadorModpackEstadoListo() {
		return "Pronto";
	}

	public String importadorModpackEstadoImportando() {
		return "Importando...";
	}

	public String importadorModpackEstadoError() {
		return "Erro ao importar.";
	}

	public String importadorModpackSinArchivo() {
		return "Selecione um arquivo de modpack primeiro.";
	}

	public String importadorModpackFormatoNoSoportado() {
		return "Este formato não suporta importação.";
	}

	public String importadorModpackResultado(int copiados, int reemplazados, int saltados, int renombrados,
			int errores) {
		return "Importação concluída.\nCopiados: " + copiados + "\nSubstituídos: " + reemplazados + "\nIgnorados: "
				+ saltados + "\nRenomeados: " + renombrados + "\nErros: " + errores;
	}

	public String importadorModpackColorFondo() {
		return "Importador de modpacks: fundo";
	}

	public String importadorModpackColorPanel() {
		return "Importador de modpacks: painel";
	}

	public String importadorModpackColorTexto() {
		return "Importador de modpacks: texto";
	}

	public String importadorModpackColorTextoSuave() {
		return "Importador de modpacks: texto suave";
	}

	public String importadorModpackColorBoton() {
		return "Importador de modpacks: botão";
	}

	public String importadorModpackColorBotonTexto() {
		return "Importador de modpacks: texto do botão";
	}

	public String importadorModpackColorDrop() {
		return "Importador de modpacks: área de arrastar";
	}

	public String importadorModpackColorBorde() {
		return "Importador de modpacks: borda";
	}

	public String jgitTituloIzzy() {
		return "Centro Git da Izzy";
	}

	public String jgitRetratoIzzy() {
		return "Izzy";
	}

	public String jgitNoHayRetratoIzzy() {
		return "Sem retrato da Izzy";
	}

	public String jgitSeccionInstalacion() {
		return "Instalação do JGit";
	}

	public String jgitAbrirCarpetaInstalacion() {
		return "Abrir pasta de instalação";
	}

	public String jgitAbrirPaginaDescarga() {
		return "Abrir página de download do JGit";
	}

	public String jgitSeccionRepositorio() {
		return "Repositório local";
	}

	public String jgitCrearRepositorioLocal() {
		return "Criar repositório Git aqui";
	}

	public String jgitCommitManual() {
		return "Commit manual";
	}

	public String jgitSeccionRemote() {
		return "Remoto";
	}

	public String jgitForgeManual() {
		return "Manual do Forge";
	}

	public String jgitForgePersonalizado() {
		return "Forge personalizado";
	}

	public String jgitEstablecerRemoteManual() {
		return "Definir remoto manual";
	}

	public String jgitCrearRemoteConAPI() {
		return "Criar remoto com API";
	}

	public String jgitPushManual() {
		return "Push manual";
	}

	public String jgitSeccionAutomaticos() {
		return "Automação";
	}

	public String jgitAutoCommitDespuesBackup() {
		return "Commit automático após backup";
	}

	public String jgitAutoPushDespuesCommit() {
		return "Push automático após commit";
	}

	public String jgitSeccionHerramientas() {
		return "Ferramentas";
	}

	public String jgitAbrirGuiSwing() {
		return "Abrir visualizador Swing do JGit";
	}

	public String jgitEstado() {
		return "Status";
	}

	public String jgitClasspath() {
		return "JGit no classpath";
	}

	public String jgitTodosLosArtefactos() {
		return "Todos os artefatos JGit";
	}

	public String jgitRepositorio() {
		return "Repositório";
	}

	public String jgitRemote() {
		return "Remoto";
	}

	public String jgitCarpetaActual() {
		return "Pasta atual";
	}

	public String jgitNoSePudoCrearRepo() {
		return "Não foi possível criar o repositório.";
	}

	public String jgitEscribaRemote() {
		return "Digite a URL do remoto:";
	}

	public String jgitNoSePudoGuardarRemote() {
		return "Não foi possível salvar o remoto.";
	}

	public String jgitApiForgeAunNoImplementada() {
		return "A API do Forge ainda não está implementada.";
	}

	public String jgitNoHayCambiosOError() {
		return "Não há alterações para commit ou ocorreu um erro.";
	}

	public String jgitNoSePudoPush() {
		return "Não foi possível fazer push.";
	}

	public String jgitTituloVentanaSwing() {
		return "Visualizador Git";
	}

	public String jgitNoHayRepositorio() {
		return "Não há repositório Git nesta pasta.";
	}

	public String jgitArchivosModificados() {
		return "Arquivos modificados";
	}

	public String jgitArchivosNuevos() {
		return "Novos arquivos";
	}

	public String jgitUltimosCommits() {
		return "Últimos commits";
	}

	public String jgitError() {
		return "Erro do JGit";
	}

	public String si() {
		return "Sim";
	}

	public String no() {
		return "Não";
	}

	public String jgitDescargarDependenciasFaltantes() {
		return "Baixar dependências faltantes";
	}

	public String jgitNoFaltanDependencias() {
		return "Não há dependências do JGit faltando.";
	}

	public String jgitConfirmarDescargaDependencias(int cantidad) {
		return "Faltam " + cantidad + " dependências do JGit. Deseja baixá-las do Maven Central?";
	}

	public String jgitDependenciasDescargadas(int cantidad) {
		return "Dependências baixadas: " + cantidad;
	}

	public String jgitErroresDescarga() {
		return "Erros de download";
	}

	public String jgitReiniciarParaCargarClasspath() {
		return "Reinicie o " + Statics.nombre_cd.obtener() + " para que os novos JARs entrem no classpath.";
	}

	public String jgitArtefactosFaltantes() {
		return "Artefatos faltantes";
	}

	public String jgitArtefactosFaltantesClasspath() {
		return "Artefatos faltantes no classpath";
	}

	public String jgitArtefactosFaltantesCarpeta() {
		return "Artefatos faltantes na pasta de instalação";
	}

	public String jgitDependenciasEnCarpeta() {
		return "Dependências instaladas na pasta";
	}

	public String jgitForgeNoSeleccionada() {
		return "Nenhuma forge selecionada.";
	}

	public String jgitForgeNoRegistrada(String id) {
		return "A forge não está registrada: " + id;
	}

	public String jgitEscribaUrlForge() {
		return "URL da forge:";
	}

	public String jgitEscribaNombreRepositorio() {
		return "Nome do repositório:";
	}

	public String jgitEscribaDescripcionRepositorio() {
		return "Descrição do repositório:";
	}

	public String jgitEscribaNamespaceOpcional() {
		return "Namespace opcional:";
	}

	public String jgitEscribaTokenForge() {
		return "Token API da forge:";
	}

	public String jgitErrorCrearRemote() {
		return "Erro ao criar remote";
	}

	@Override
	public String mensajeControlifyRemoveReloadingScreen() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Incompatibilidade detectada entre Controlify e Remove Reloading Screen.</b>"
				+ "<p>O log contém as linhas <b>Attempted to fetch default config before DefaultConfigManager was ready!</b> "
				+ "e <b>$rrls$init</b>, o que normalmente indica um conflito entre <b>Controlify</b> e "
				+ "<b>Remove Reloading Screen</b>.</p>"
				+ "<p><b>Causa provável:</b> O Remove Reloading Screen modifica partes da tela de carregamento ou do processo de carga, "
				+ "enquanto o Controlify tenta inicializar sua configuração antes que o sistema esteja completamente pronto.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>" + "<li>Remova o <b>Remove Reloading Screen</b>.</li>"
				+ "<li>Ou atualize o <b>Controlify</b> e o <b>Remove Reloading Screen</b> se houver novas versões disponíveis.</li>"
				+ "<li>Se o problema persistir, mantenha o <b>Controlify</b> e remova qualquer mod que altere a tela de carregamento.</li>"
				+ "</ul>"
				+ "<p>Mods que modificam a tela de carregamento costumam causar incompatibilidades com outros mods, "
				+ "e geralmente oferecem pouco benefício prático em comparação aos problemas que podem provocar.</p>";
	}

	@Override
	public String nombreControlifyRemoveReloadingScreen() {
		return "Incompatibilidade: Controlify vs Remove Reloading Screen";
	}

	@Override
	public String mensajeBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possível problema com Biomes O' Plenty e líquidos personalizados.</b>"
				+ "<p>O log contém o erro <b>class org.joml.Vector4f cannot be cast to class "
				+ "net.minecraft.client.renderer.fog.FogData</b> junto com uma referência ao <b>Biomes O' Plenty</b>.</p>"
				+ "<p>Isso possivelmente está relacionado ao <b>Biomes O' Plenty</b>, especialmente com biomas, névoa "
				+ "ou líquidos personalizados. No entanto, não é completamente certo que o Biomes O' Plenty seja a única causa.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Tente editar os dados do jogador para movê-lo para outra localização no mundo.</li>"
				+ "<li>Tente carregar o mundo sem o <b>Biomes O' Plenty</b>.</li>"
				+ "<li>Se o mundo carregar após mover o jogador, o problema provavelmente ocorre em uma zona específica, "
				+ "bioma específico ou líquido personalizado próximo.</li>"
				+ "<li>Você também pode tentar atualizar o <b>Biomes O' Plenty</b> e os mods relacionados a renderização, névoa, "
				+ "shaders ou dimensões.</li>" + "</ul>"
				+ "<p>Se remover o Biomes O' Plenty permitir iniciar o jogo, verifique se o jogador estava dentro ou perto de um bioma "
				+ "ou fluido adicionado por esse mod.</p>";
	}

	@Override
	public String nombreBiomesOPlentyFogDataLiquidosPersonalizados() {
		return "Possível problema: Biomes O' Plenty e FogData";
	}

	@Override
	public String mensajeKotlinReflectionInternalErrorVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro interno de reflexão do Kotlin detectado.</b>"
				+ "<p>O log contém <b>kotlin.reflect.jvm.internal.KotlinReflectionInternalError</b> com uma mensagem semelhante a "
				+ "<b>Property 'none' not resolved</b>.</p>"
				+ "<p>Este tipo de erro é comum com certas versões do <b>Fabric Language Kotlin</b> / <b>Kotlin</b>. "
				+ "Neste caso, aparece uma classe do <b>Inventory Profiles Next</b>, mas o mesmo problema também pode ocorrer "
				+ "com outros mods que usam Kotlin.</p>" + "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Atualize o <b>Fabric Language Kotlin</b> para a versão <b>2.3.40</b>, se estiver disponível para sua versão do Minecraft.</li>"
				+ "<li>Se atualizar não funcionar, tente reduzir o <b>Fabric Language Kotlin</b> para a versão <b>2.3.10</b>.</li>"
				+ "<li>Atualize também o <b>Inventory Profiles Next</b> se o log mencionar classes desse mod.</li>"
				+ "<li>Se o erro aparecer com outro mod, verifique se esse mod depende do Kotlin e tente alterar a versão do "
				+ "<b>Fabric Language Kotlin</b>.</li>" + "</ul>" + "<p>Referência técnica relacionada: "
				+ "<a href='https://github.com/FabricMC/fabric-language-kotlin/issues/183'>Problema #183 do Fabric Language Kotlin</a>.</p>";
	}

	@Override
	public String nombreKotlinReflectionInternalErrorVersion() {
		return "Erro do Kotlin: reflexão interna";
	}

	public String tituloEscanerMCreator() {
		return "Scanner MCreator";
	}

	public String escanerMCreatorEscaneandoMods() {
		return "Escaneando mods...";
	}

	public String escanerMCreatorPorFavorEspera() {
		return "Por favor, aguarde.";
	}

	public String escanerMCreatorResultadosAnalisis() {
		return "Resultados da análise MCreator:";
	}

	public String escanerMCreatorNoSeEncontraronMods() {
		return "Nenhum mod do MCreator encontrado.";
	}

	public String escanerMCreatorEscaneoCompletado() {
		return "Escaneamento concluído.";
	}

	public String escanerMCreatorErrorDuranteEscaneo() {
		return "Erro durante o escaneamento:";
	}

	public String escanerMCreatorCargando() {
		return "Carregando...";
	}

	public String escanerMCreatorCompletado() {
		return "Concluído";
	}

	public String escanerMCreatorError() {
		return "Erro";
	}

	@Override
	public String textoNormal() {
		return "Texto normal";
	}

	@Override
	public String noSeEncontroConsolaParaArchivo() {
		return "Não foi encontrado o console para o arquivo: ";
	}

	@Override
	public String lineaSeleccionadaEnLectador() {
		return "linha selecionada no leitor: ";
	}

	@Override
	public String mensajeMotionBlurBufferCerrado() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possível problema com Motion Blur.</b>"
				+ "<p>O log contém uma referência a <b>net.natural.motionblur.shader.FrameBlendingManager.writeBlendParamsUBO</b> "
				+ "e também o erro <b>java.lang.IllegalStateException: Buffer already closed</b>.</p>"
				+ "<p>Essas linhas podem aparecer separadas no log, mas juntas geralmente indicam que o problema está relacionado "
				+ "ao mod <b>Motion Blur</b> ou ao seu gerenciamento de shaders/buffers gráficos.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Tente iniciar o jogo sem <b>Motion Blur</b>.</li>"
				+ "<li>Se o jogo iniciar corretamente sem esse mod, mantenha-o desinstalado ou procure uma versão mais recente.</li>"
				+ "<li>Você também pode tentar sem shaders ou outros mods de renderização se o problema persistir.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreMotionBlurBufferCerrado() {
		return "Possível problema: Motion Blur";
	}

	@Override
	public String mensajeGeneratorAcceleratorOwoVersion() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Possível conflito com Generator Accelerator.</b>"
				+ "<p>O log contém uma diferença entre as assinaturas <b>Found</b> e <b>Available</b>, junto com classes de "
				+ "<b>Generator Accelerator</b>, por exemplo <b>dev/sixik/generator_accelerator/common/features/FastTarget</b>.</p>"
				+ "<p>Este erro provavelmente é causado por <b>Generator Accelerator</b>. Também pode estar relacionado "
				+ "a uma incompatibilidade entre esse mod e certas versões de <b>owo-lib</b>.</p>"
				+ "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Tente iniciar o jogo sem <b>Generator Accelerator</b>.</li>"
				+ "<li>Se o jogo iniciar corretamente, mantenha esse mod desinstalado ou procure uma versão diferente.</li>"
				+ "<li>Tente atualizar ou alterar a versão de <b>owo-lib</b>, especialmente se outros mods também dependerem de owo.</li>"
				+ "<li>Verifique se <b>Generator Accelerator</b>, <b>owo-lib</b>, o loader e a versão do Minecraft são compatíveis entre si.</li>"
				+ "</ul>"
				+ "<p>A causa mais provável é que o Generator Accelerator esteja tentando aplicar uma modificação com uma assinatura "
				+ "que não corresponde à versão atual de uma classe ou dependência.</p>";
	}

	@Override
	public String nombreGeneratorAcceleratorOwoVersion() {
		return "Possível conflito: Generator Accelerator e owo-lib";
	}

	@Override
	public String mensajeFabricRenderingApiFaltaIndium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Falta um renderizador compatível com a Fabric Rendering API.</b>"
				+ "<p>O log contém um erro onde <b>RendererAccess.getRenderer()</b> retorna <b>null</b>, "
				+ "causando uma falha ao tentar usar <b>Renderer.materialFinder()</b>.</p>"
				+ "<p>Este problema geralmente ocorre quando a <b>Fabric Rendering API</b> não está disponível corretamente. "
				+ "Uma causa comum é usar <b>Sodium</b>, especialmente versões antigas que substituem ou desativam partes "
				+ "do sistema de renderização esperado por outros mods.</p>" + "<p><b>Solução recomendada:</b></p>"
				+ "<ul>" + "<li>Instale o mod <b>Indium</b>.</li>"
				+ "<li>Certifique-se de que o <b>Indium</b> seja compatível com sua versão do <b>Sodium</b>, Fabric Loader e Minecraft.</li>"
				+ "<li>Se você já tiver o Indium instalado, atualize o <b>Sodium</b>, <b>Indium</b> e a <b>Fabric API</b>.</li>"
				+ "<li>Se o problema continuar, teste temporariamente sem o Sodium para confirmar que a falha está relacionada ao renderizador.</li>"
				+ "</ul>"
				+ "<p>O Indium normalmente restaura a compatibilidade com a Fabric Rendering API para mods que dependem desse sistema "
				+ "enquanto o Sodium estiver instalado.</p>";
	}

	@Override
	public String nombreFabricRenderingApiFaltaIndium() {
		return "Falta Indium / Fabric Rendering API";
	}

	@Override
	public String mensajeEntradaDuplicadaIdModerno() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Entrada duplicada detectada em um registro do Minecraft.</b>"
				+ "<p>O log contém um erro semelhante a <b>Duplicate entry on id</b>, por exemplo "
				+ "<b>current=maroon, previous=mint</b>.</p>"
				+ "<p>Em versões modernas do Minecraft, esse tipo de erro geralmente ocorre quando dois mods tentam registrar "
				+ "entradas distintas usando o mesmo ID interno.</p>" + "<p><b>Opções recomendadas:</b></p>" + "<ul>"
				+ "<li>Remova um dos mods que está registrando a entrada duplicada.</li>"
				+ "<li>Se você reconhecer os nomes mencionados no erro, verifique qual mod adiciona essas entradas e teste sem esse mod.</li>"
				+ "<li>Se não reconhecer os nomes, use a utilidade <b>grepr</b> na barra lateral.</li>"
				+ "<li>No <b>grepr</b>, ative a busca dentro de arquivos compactados <b>.jar</b>, <b>.zip</b> e <b>.fpm</b>.</li>"
				+ "<li>Ative também a busca em <b>arquivos binários</b>, pois alguns nomes ou IDs podem estar dentro de classes compiladas.</li>"
				+ "</ul>"
				+ "<p>Procure pelos valores mencionados no erro, como <b>maroon</b> ou <b>mint</b>, para encontrar qual mod os contém.</p>";
	}

	@Override
	public String nombreEntradaDuplicadaIdModerno() {
		return "Entrada duplicada no ID do mod";
	}

	@Override
	public String nombreOpenGLMemoriaInsuficiente() {
		return "OpenGL – memória de vídeo insuficiente";
	}

	@Override
	public String mensajeOpenGLMemoriaInsuficiente() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Minecraft gerou um erro OpenGL por falta de memória gráfica.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>GL_OUT_OF_MEMORY</code>"
				+ "<p>Isso normalmente significa que a placa de vídeo ou o sistema não conseguiram reservar memória suficiente para texturas, shaders, modelos, buffers ou efeitos visuais.</p>"
				+ "<p><b>Causas comuns:</b></p>" + "<ul>" + "<li>Shaders muito pesados.</li>"
				+ "<li>Pacotes de recursos (Resource packs) de alta resolução.</li>"
				+ "<li>Muitos mods visuais ou de renderização.</li>" + "<li>Distância de renderização muito alta.</li>"
				+ "<li>Pouca VRAM disponível.</li>" + "<li>Drivers de vídeo desatualizados ou instáveis.</li>" + "</ul>"
				+ "<p><b>Solução recomendada:</b></p>" + "<ul>" + "<li>Desativar shaders temporariamente.</li>"
				+ "<li>Usar pacotes de recursos de menor resolução.</li>"
				+ "<li>Reduzir a distância de renderização e simulação.</li>"
				+ "<li>Reduzir qualidade gráfica, sombras, partículas e mipmaps.</li>"
				+ "<li>Atualizar os drivers da placa de vídeo.</li>"
				+ "<li>Fechar outros programas que usem GPU ou muita memória.</li>" + "</ul>"
				+ "<p>Se o erro começou após instalar um shader, pacote de texturas ou mod visual, é mais provável que esse seja o causador.</p>";
	}

	@Override
	public String nombreErrorVerificacionBytecode() {
		return "VerifyError – bytecode ou mixin inválido";
	}

	@Override
	public String mensajeErrorVerificacionBytecode(String ubicacion, String razon, String claseSospechosa) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Minecraft encontrou um erro de verificação de bytecode.</b>"
				+ "<p>Este problema normalmente ocorre quando uma manipulação de bytecode, transformer ou mixin falha.</p>"
				+ "<p>O jogo lançou:</p>" + "<code>java.lang.VerifyError</code>"
				+ (ubicacion.length() > 0 ? "<p><b>Localização:</b></p><code>" + ubicacion + "</code>" : "")
				+ (razon.length() > 0 ? "<p><b>Razão:</b></p><code>" + razon + "</code>" : "")
				+ "<p><b>O que procurar:</b></p>" + "<ul>" + "<li>Procurar na localização do erro.</li>"
				+ "<li>Procurar o tipo mencionado em <code>Reason</code>.</li>"
				+ "<li>Revisar o stack trace para classes de mods suspeitas.</li>"
				+ "<li>Procurar nomes de classes de mods ao redor do erro para obter ideias.</li>" + "</ul>"
				+ "<p><b>Uso recomendado do Grepr:</b></p>" + "<ul>" + "<li>Abrir <b>Grepr</b> na barra lateral.</li>"
				+ "<li>Ativar a opção para buscar dentro de arquivos <code>.jar</code>, <code>.zip</code> ou <code>.fpm</code>.</li>"
				+ "<li>Buscar o nome básico da classe, não necessariamente o pacote completo.</li>" + "</ul>"
				+ "<p>Exemplo: se aparecer <code>paquete.Clase</code>, buscar somente:</p>" + "<code>"
				+ (claseSospechosa.length() > 0 ? claseSospechosa : "Clase") + "</code>"
				+ "<p>Isso pode ajudar a encontrar qual mod contém ou modifica essa classe.</p>"
				+ "<p>Soluções comuns: atualizar o mod afetado, remover mods incompatíveis, revisar addons do mod principal ou testar sem mods que usam mixins/transformers na mesma classe.</p>";
	}

	@Override
	public String errorMetodoFinalSobrescrito(String claseQueSobrescribe, String metodoFinal) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Erro de compatibilidade: um mod tenta sobrescrever um método final.</b>"
				+ "<p>O log contém um erro <b>IncompatibleClassChangeError</b> com o texto "
				+ "<b>overrides final method</b>.</p>" + "<p>Classe afetada: <code>" + claseQueSobrescribe
				+ "</code></p>" + "<p>Método final afetado: <code>" + metodoFinal + "</code></p>"
				+ "<p>Esse erro normalmente ocorre quando um mod foi compilado para uma versão diferente do Minecraft, "
				+ "Forge, NeoForge, Fabric, Quilt ou uma biblioteca base.</p>" + "<p><b>O que testar:</b></p>" + "<ul>"
				+ "<li>Atualize o mod que contém a classe indicada.</li>"
				+ "<li>Se o problema começou após atualizar o Minecraft ou o loader, teste uma versão compatível do mod.</li>"
				+ "<li>Se a classe pertencer ao <b>Immersive Portals</b>, verifique se o <b>Immersive Portals</b> corresponde exatamente à sua versão do Minecraft e do loader.</li>"
				+ "<li>Evite misturar mods feitos para versões diferentes do loader ou do Minecraft.</li>" + "</ul>";
	}

	@Override
	public String nombreErrorMetodoFinalSobrescrito() {
		return "Um mod tenta sobrescrever um método final";
	}

	@Override
	public String errorCrashProvocadoPorComando(String comandoDetectado) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Minecraft foi fechado por um comando de crash.</b>" + "<p>O log indica que o comando <code>"
				+ comandoDetectado + "</code> foi executado.</p>"
				+ "<p>Isso normalmente significa que o jogo não fechou devido a um erro normal de mods, mas porque alguém "
				+ "usou um comando projetado para provocar um crash manualmente.</p>" + "<p><b>O que verificar:</b></p>"
				+ "<ul>" + "<li>Verifique quem executou o comando no console ou dentro do jogo.</li>"
				+ "<li>Se foi um teste, você pode ignorar este crash.</li>"
				+ "<li>Se ocorreu sem intenção, verifique command blocks, scripts, datapacks, mods de administração ou permissões de operadores.</li>"
				+ "</ul>";
	}

	@Override
	public String nombreCrashProvocadoPorComando() {
		return "Crash provocado por comando";
	}

	public String impactoAlto() {
		return "Alto";
	}

	public String impactoMedio() {
		return "Médio";
	}

	public String impactoBajo() {
		return "Baixo";
	}

	public String impactoBajoMedio() {
		return "Baixo/Médio";
	}

	public String riesgoAlto() {
		return "Alto";
	}

	public String riesgoMedio() {
		return "Médio";
	}

	public String riesgoBajo() {
		return "Baixo";
	}

	public String riesgoMedioAlto() {
		return "Médio/Alto";
	}

	public String tituloCrearConfigBBE() {
		return "Criar configuração do Better Block Entities";
	}

	public String descripcionCrearConfigBBE() {
		return "O arquivo BBEConfig.json não existe.";
	}

	public String sugerenciaCrearConfigBBE() {
		return "Criar BBEConfig.json com otimizações para baús, shulkers, placas, camas, sinos e estandartes.";
	}

	public String tituloActivarOptimizacionMaestraBBE() {
		return "Ativar otimização mestre do BBE";
	}

	public String descripcionActivarOptimizacionMaestraBBE() {
		return "O Better Block Entities não parece ter a otimização principal ativada.";
	}

	public String sugerenciaActivarOptimizacionMaestraBBE() {
		return "Adicionar {\"option\":\"optimize.master\",\"value\":true}";
	}

	public String tituloActivarCullingTextoCartelesBBE() {
		return "Ativar culling de texto de placas";
	}

	public String descripcionActivarCullingTextoCartelesBBE() {
		return "Reduz a renderização de texto de placas à distância.";
	}

	public String sugerenciaActivarCullingTextoCartelesBBE() {
		return "Adicionar {\"option\":\"misc.sign_text_culling\",\"value\":true}";
	}

	public String tituloAumentarSleepDelayEntityCulling() {
		return "Aumentar o sleepDelay do EntityCulling";
	}

	public String descripcionAumentarSleepDelayEntityCulling() {
		return "O EntityCulling verificará entidades com menos frequência.";
	}

	public String sugerenciaAumentarSleepDelayEntityCulling() {
		return "\"sleepDelay\": 153";
	}

	public String tituloSubirLimiteHitboxEntityCulling() {
		return "Aumentar o limite de hitbox";
	}

	public String descripcionSubirLimiteHitboxEntityCulling() {
		return "Permite um comportamento de culling mais agressivo antes de cair em rotas mais lentas.";
	}

	public String sugerenciaSubirLimiteHitboxEntityCulling() {
		return "\"hitboxLimit\": 90";
	}

	public String tituloDesactivarDatosF3EntityCulling() {
		return "Desativar dados F3 do EntityCulling";
	}

	public String descripcionDesactivarDatosF3EntityCulling() {
		return "Remove informações extras de depuração do mod.";
	}

	public String sugerenciaDesactivarDatosF3EntityCulling() {
		return "\"disableF3\": true";
	}

	public String tituloActivarBufferingSignsImmediatelyFast() {
		return "Ativar buffering experimental de placas";
	}

	public String descripcionActivarBufferingSignsImmediatelyFast() {
		return "Pode melhorar o desempenho quando há muitas placas.";
	}

	public String sugerenciaActivarBufferingSignsImmediatelyFast() {
		return "\"experimental_sign_text_buffering\": true";
	}

	public String tituloReducirConflictosResourcePacksImmediatelyFast() {
		return "Reduzir o gerenciamento de conflitos de resource packs";
	}

	public String descripcionReducirConflictosResourcePacksImmediatelyFast() {
		return "Pode remover trabalho extra, mas também pode causar problemas visuais com resource packs.";
	}

	public String sugerenciaReducirConflictosResourcePacksImmediatelyFast() {
		return "\"experimental_disable_resource_pack_conflict_handling\": true";
	}

	public String tituloOcultarBotonNCR() {
		return "Ocultar botão do No Chat Reports";
	}

	public String descripcionOcultarBotonNCR() {
		return "Mudança de interface; não melhora muito os FPS, mas limpa a tela.";
	}

	public String sugerenciaOcultarBotonNCR() {
		return "\"showNCRButton\": false";
	}

	public String tituloActivarMixinsExperimentalesLithium() {
		return "Ativar mixins experimentais do Lithium";
	}

	public String descripcionActivarMixinsExperimentalesLithium() {
		return "Habilita otimizações experimentais adicionais.";
	}

	public String sugerenciaActivarMixinsExperimentalesLithium() {
		return "mixin.experimental=true";
	}

	public String tituloUsarDetectorThreadingPequenoFerriteCore() {
		return "Usar detector de threading pequeno";
	}

	public String descripcionUsarDetectorThreadingPequenoFerriteCore() {
		return "Reduz memória, mas pode ser mais arriscado.";
	}

	public String sugerenciaUsarDetectorThreadingPequenoFerriteCore() {
		return "useSmallThreadingDetector=true";
	}

	public String tituloModernFixRecursosDinamicos() {
		return "Ativar recursos dinâmicos do ModernFix";
	}

	public String descripcionModernFixRecursosDinamicos() {
		return "Pode reduzir o uso de memória e trabalho carregando recursos de forma mais eficiente.";
	}

	public String tituloModernFixRenderizadoresDinamicosEntidades() {
		return "Ativar renderizadores dinâmicos de entidades";
	}

	public String descripcionModernFixRenderizadoresDinamicosEntidades() {
		return "Pode melhorar o desempenho ao gerenciar renderizadores de entidades de forma mais eficiente.";
	}

	public String tituloModernFixRenderizadoItemsRapido() {
		return "Ativar renderização rápida de itens";
	}

	public String descripcionModernFixRenderizadoItemsRapido() {
		return "Pode melhorar o desempenho ao renderizar itens.";
	}

	public String tituloModernFixWorldgenAllocation() {
		return "Reduzir alocações no worldgen";
	}

	public String descripcionModernFixWorldgenAllocation() {
		return "Pode reduzir lixo de memória durante a geração de mundo.";
	}

	public String tituloModernFixDeduplicacionIngredientes() {
		return "Ativar deduplicação de ingredientes";
	}

	public String descripcionModernFixDeduplicacionIngredientes() {
		return "Reduz objetos duplicados relacionados a receitas e ingredientes.";
	}

	public String tituloSodiumRenderCielo() {
		return "Ativar otimização/render de céu no Sodium";
	}

	public String descripcionSodiumRenderCielo() {
		return "Pode ajustar o comportamento de renderização do céu.";
	}

	public String tituloActivarLightmapCaching() {
		return "Ativar cache do lightmap";
	}

	public String descripcionActivarLightmapCaching() {
		return "Evita recalcular iluminação quando não é necessário.";
	}

	public String sugerenciaActivarLightmapCaching() {
		return "enable_lightmap_caching: true";
	}

	public String tituloOcultarTextoF3BadOptimizations() {
		return "Ocultar texto F3 do BadOptimizations";
	}

	public String descripcionOcultarTextoF3BadOptimizations() {
		return "Reduz ruído de depuração na tela F3.";
	}

	public String sugerenciaOcultarTextoF3BadOptimizations() {
		return "show_f3_text: false";
	}

	public String tituloDesactivarLogConfigBadOptimizations() {
		return "Desativar log de configuração";
	}

	public String descripcionDesactivarLogConfigBadOptimizations() {
		return "Evita imprimir toda a configuração ao iniciar.";
	}

	public String sugerenciaDesactivarLogConfigBadOptimizations() {
		return "log_config: false";
	}

	public String tituloActivarSerializadorGCFreeC2ME() {
		return "Ativar serializador GC-free do C2ME";
	}

	public String descripcionActivarSerializadorGCFreeC2ME() {
		return "Reduz alocações de memória ao carregar ou salvar chunks.";
	}

	public String sugerenciaActivarSerializadorGCFreeC2ME() {
		return "[ioSystem] gcFreeChunkSerializer = true";
	}

	public String tituloDesactivarSyncPlayerTicketsC2ME() {
		return "Desativar syncPlayerTickets";
	}

	public String descripcionDesactivarSyncPlayerTicketsC2ME() {
		return "Pode melhorar o desempenho de chunks, mas pode afetar contraptions técnicas.";
	}

	public String sugerenciaDesactivarSyncPlayerTicketsC2ME() {
		return "[chunkSystem] syncPlayerTickets = false";
	}

	public String tituloUsarCullingHojasDepthMoreCulling() {
		return "Usar culling de folhas DEPTH";
	}

	public String descripcionUsarCullingHojasDepthMoreCulling() {
		return "Usa um modo de culling de folhas mais agressivo que o modo normal.";
	}

	public String sugerenciaUsarCullingHojasDepthMoreCulling() {
		return "leavesCullingMode = \"DEPTH\"";
	}

	public String tituloActivarEndGatewayCullingMoreCulling() {
		return "Ativar culling de End Gateway";
	}

	public String descripcionActivarEndGatewayCullingMoreCulling() {
		return "Evita renderização desnecessária de End Gateways.";
	}

	public String sugerenciaActivarEndGatewayCullingMoreCulling() {
		return "endGatewayCulling = true";
	}

	public String tituloActivarActivationRangeServerCore() {
		return "Ativar activation range";
	}

	public String descripcionActivarActivationRangeServerCore() {
		return "Reduz ticks de entidades longe do jogador.";
	}

	public String sugerenciaActivarActivationRangeServerCore() {
		return "activation-range: enabled: true";
	}

	public String tituloActivarRangoVerticalServerCore() {
		return "Ativar alcance vertical";
	}

	public String descripcionActivarRangoVerticalServerCore() {
		return "Reduz ticks de entidades que estão muito acima ou abaixo do jogador.";
	}

	public String sugerenciaActivarRangoVerticalServerCore() {
		return "use-vertical-range: true";
	}

	public String impactoNegativoAlto() {
		return "Impacto negativo alto";
	}

	public String advertenciaModsCulling() {
		return "Mods de culling podem causar incompatibilidades com alguns mods, crashes, erros onde o jogo para de ticar corretamente e também podem fazer com que fazendas automáticas ou fábricas parem de funcionar.";
	}

	public String tituloModBadOptimizations() {
		return "Adicionar BadOptimizations";
	}

	public String descripcionModBadOptimizations() {
		return "Adiciona micro-otimizações do cliente como cache de lightmap, cache de céu e redução de chamadas desnecessárias.";
	}

	public String tituloModBBE() {
		return "Adicionar Better Block Entities";
	}

	public String descripcionModBBE() {
		return "Otimiza a renderização de block entities como baús, shulkers, camas, sinos, estandartes e placas.";
	}

	public String tituloModC2ME() {
		return "Adicionar Concurrent Chunk Management Engine";
	}

	public String descripcionModC2ME() {
		return "Melhora o carregamento, geração e gerenciamento de chunks usando processamento concorrente. Pode ser muito poderoso, mas também pode causar incompatibilidades em modpacks grandes.";
	}

	public String tituloModEntityCulling() {
		return "Adicionar EntityCulling";
	}

	public String descripcionModEntityCulling() {
		return "Evita renderizar entidades que não estão visíveis. " + advertenciaModsCulling();
	}

	public String tituloModFerriteCore() {
		return "Adicionar FerriteCore";
	}

	public String descripcionModFerriteCore() {
		return "Reduz o uso de memória por meio de deduplicação e estruturas internas mais eficientes.";
	}

	public String tituloModImmediatelyFast() {
		return "Adicionar ImmediatelyFast";
	}

	public String descripcionModImmediatelyFast() {
		return "Otimiza várias partes da renderização imediata, texto, buffers, mapas e interface.";
	}

	public String tituloModLithium() {
		return "Adicionar Lithium";
	}

	public String descripcionModLithium() {
		return "Otimiza a lógica do jogo, entidades, blocos, física e outros sistemas sem alterar muito o comportamento vanilla.";
	}

	public String tituloModModernFix() {
		return "Adicionar ModernFix";
	}

	public String descripcionModModernFix() {
		return "Adiciona muitas otimizações de memória, carregamento, recursos e desempenho geral. Suas ferramentas relacionadas ao atlas podem entrar em conflito com mods que deixam o atlas menor.";
	}

	public String tituloModMoreCulling() {
		return "Adicionar More Culling";
	}

	public String descripcionModMoreCulling() {
		return "Adiciona culling para blocos, folhas, molduras de itens, pinturas, chuva, beacons e outros elementos. "
				+ advertenciaModsCulling();
	}

	public String tituloModScalableLux() {
		return "Adicionar ScalableLux";
	}

	public String descripcionModScalableLux() {
		return "Otimiza cálculos relacionados à iluminação e pode melhorar o desempenho em mundos com muitas mudanças de luz.";
	}

	public String tituloModServerCore() {
		return "Adicionar ServerCore";
	}

	public String descripcionModServerCore() {
		return "Adiciona otimizações do lado do servidor, activation range, controles de mobcaps, redução de ticks e melhorias de carregamento.";
	}

	public String tituloModSodium() {
		return "Adicionar Sodium";
	}

	public String descripcionModSodium() {
		return "Mod principal de otimização de renderização. Normalmente é uma das melhorias mais importantes para o FPS.";
	}

	public String tituloModVMP() {
		return "Adicionar Very Many Players";
	}

	public String descripcionModVMP() {
		return "Otimiza sistemas do servidor para lidar com muitos jogadores. O mod id esperado é vmp.";
	}

	public String tituloModMCMT() {
		return "Adicionar MCMT";
	}

	public String descripcionModMCMT() {
		return "Tenta multithrear partes do servidor do Minecraft. Pode melhorar o desempenho em alguns casos, mas tem alto risco de incompatibilidades, erros de ticking e comportamento estranho.";
	}

	public String tituloLiabilityUranium() {
		return "Remover Uranium";
	}

	public String descripcionLiabilityUranium() {
		return "Uranium é um mod projetado para lagar intencionalmente o jogo. Não deve ser instalado se o objetivo é desempenho.";
	}

	public String tituloAmbientalSinXmx() {
		return "Configurar memória máxima do Java";
	}

	public String descripcionAmbientalSinXmx(int mods, String minimo, String maximoSeguro) {
		return "-Xmx não foi detectado nos argumentos fornecidos. Para " + mods + " mods, o mínimo sugerido é " + minimo
				+ ", sem ultrapassar aproximadamente " + maximoSeguro + ".";
	}

	public String sugerenciaAmbientalSinXmx(String minimo) {
		return "Adicionar -Xmx" + minimo.replace(" ", "");
	}

	public String tituloAmbientalDemasiadaMemoria() {
		return "Reduzir memória alocada";
	}

	public String descripcionAmbientalDemasiadaMemoria(String xmx, String total, String maximoSeguro) {
		return "A instância tem " + xmx + " alocados de " + total
				+ ". Não é recomendado alocar mais de 80% da RAM disponível.";
	}

	public String sugerenciaAmbientalDemasiadaMemoria(String maximoSeguro) {
		return "Reduzir -Xmx para " + maximoSeguro + " ou menos.";
	}

	public String tituloAmbientalMemoriaInsuficiente() {
		return "Aumentar memória alocada";
	}

	public String descripcionAmbientalMemoriaInsuficiente(int mods, String xmx, String minimo) {
		return "A instância tem " + xmx + " alocados. Para " + mods + " mods, o mínimo sugerido é " + minimo + ".";
	}

	public String sugerenciaAmbientalMemoriaInsuficiente(String minimo) {
		return "Aumentar -Xmx para pelo menos " + minimo + ".";
	}

	public String tituloAmbientalJava8GC() {
		return "Usar G1GC ou Shenandoah no Java 8";
	}

	public String descripcionAmbientalJava8GC() {
		return "No Java 8, recomenda-se usar G1GC ou Shenandoah para reduzir pausas e melhorar a estabilidade.";
	}

	public String sugerenciaAmbientalJava8GC() {
		return "Adicionar -XX:+UseG1GC ou -XX:+UseShenandoahGC.";
	}

	public String tituloAmbientalZGC() {
		return "Usar ZGC";
	}

	public String descripcionAmbientalZGC(String ramTotal) {
		return "O equipamento tem mais de 12 GB de RAM (" + ramTotal
				+ "). Se a distribuição Java suportar, o ZGC pode reduzir as pausas do coletor de lixo.";
	}

	public String sugerenciaAmbientalZGC() {
		return "No Java 17 ou superior, tente -XX:+UseZGC.";
	}

	public String tituloAmbientalAikar() {
		return "Adicionar flags do Aikar";
	}

	public String descripcionAmbientalAikar() {
		return "No Java 17 ou anterior, as flags do Aikar geralmente melhoram o comportamento do G1GC para o Minecraft.";
	}

	public String sugerenciaAmbientalAikar() {
		return "Usar flags do Aikar, incluindo -XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200.";
	}

	public String tituloAmbientalRedHatJDK() {
		return "Usar Red Hat JDK";
	}

	public String descripcionAmbientalRedHatJDK(int javaMayor, String os) {
		return "Para Java " + javaMayor + " no " + os
				+ ", recomenda-se o Red Hat JDK pela estabilidade e compatibilidade.";
	}

	public String sugerenciaAmbientalRedHatJDK() {
		return "Instalar Red Hat JDK para Java 8 ou Java 11.";
	}

	public String tituloAmbientalAzulPrime() {
		return "Considerar Azul Prime";
	}

	public String descripcionAmbientalAzulPrime() {
		return "No Linux com Java 16 ou superior e mais de 16 GB de RAM, o Azul Prime pode ser uma boa opção de desempenho.";
	}

	public String sugerenciaAmbientalAzulPrime() {
		return "Testar o Azul Prime se o equipamento tiver mais de 16 GB de RAM.";
	}

	public String tituloAmbientalGraalVM() {
		return "Considerar GraalVM";
	}

	public String descripcionAmbientalGraalVM() {
		return "Com Java 16 ou superior e mais de 16 GB de RAM, o GraalVM pode ser uma alternativa útil fora do Linux.";
	}

	public String sugerenciaAmbientalGraalVM() {
		return "Testar o GraalVM se o equipamento tiver mais de 16 GB de RAM.";
	}

	public String tituloAmbientalDiscoBajo() {
		return "Verificar espaço livre em disco";
	}

	public String descripcionAmbientalDiscoBajo(String libre) {
		return "O disco tem pouco espaço livre: " + libre
				+ ". O Minecraft pode falhar, salvar lentamente ou corromper dados se ficar sem espaço.";
	}

	public String sugerenciaAmbientalDiscoBajo() {
		return "Liberar espaço até ter pelo menos 20 GB disponíveis.";
	}

	public String tituloAmbientalWindowsRHEL9() {
		return "Considerar RHEL 9 para testes";
	}

	public String descripcionAmbientalWindowsRHEL9() {
		return "No Windows, recomenda-se considerar o RHEL 9 porque inclui o Red Hat JDK, é estável, pode ser baixado gratuitamente por indivíduos e é onde a maioria dos testes é feita.";
	}

	public String sugerenciaAmbientalWindowsRHEL9() {
		return "Testar a instância no RHEL 9 se buscar máxima estabilidade de teste.";
	}

	public String tituloAmbientalRaptorLake() {
		return "Aviso do Intel Raptor Lake";
	}

	public String descripcionAmbientalRaptorLake() {
		return "Foi detectado o problema do Raptor Lake marcado pela verificação existente. Isso pode causar instabilidade, crashes e erros que parecem ser do modpack.";
	}

	public String sugerenciaAmbientalRaptorLake() {
		return "Atualizar BIOS/microcódigo e revisar o aviso do Raptor Lake antes de culpar o modpack.";
	}

	@Override
	public String tituloAmbientalNeoForge1201Antiguo() {
		return "NeoForge 1.20.1 antigo detectado";
	}

	@Override
	public String descripcionAmbientalNeoForge1201Antiguo() {
		return "Foi detectado o FancyModLoader 47 ou um caminho compatível com o NeoForge 1.20.1. "
				+ "O NeoForge 1.20.1 foi uma bifurcação do MinecraftForge 1.20.1 e geralmente é compatível a nível binário, "
				+ "mas essa linha foi abandonada mais cedo e pode faltar várias otimizações disponíveis no Forge.";
	}

	@Override
	public String sugerenciaAmbientalNeoForge1201Antiguo() {
		return "Para a versão 1.20.1, se o modpack permitir, considere usar o MinecraftForge 1.20.1 em vez do NeoForge 1.20.1.";
	}

	@Override
	public String tituloAmbientalGPU() {
		return "Problema de GPU detectado";
	}

	@Override
	public String descripcionAmbientalGPU() {
		return "Outra verificação já detectou um possível problema de GPU, OpenGL ou seleção de placa gráfica.";
	}

	@Override
	public String sugerenciaAmbientalGPU() {
		return "Verifique se o Minecraft está usando a GPU correta, atualize os drivers e evite configurações híbridas instáveis.";
	}

	@Override
	public String gpuFixTitulo() {
		return "Configuração de GPU";
	}

	@Override
	public String gpuFixBotonSidebar() {
		return "GPU";
	}

	@Override
	public String gpuFixBotonAplicar() {
		return "Aplicar configuração";
	}

	@Override
	public String gpuFixBotonFuenteTLauncher() {
		return "Abrir guia do TLauncher";
	}

	@Override
	public String gpuFixBotonVirusTotal() {
		return "Abrir análise do VirusTotal";
	}

	@Override
	public String gpuFixBotonOptimusLinux() {
		return "Abrir guia NVIDIA Optimus";
	}

	@Override
	public String gpuFixTextoWindows() {
		return "O " + Statics.nombre_cd.obtener()
				+ " detectou que o Minecraft pode não estar usando a GPU de alto desempenho.\n\n"
				+ "No Windows, é possível definir chaves de registro em "
				+ "HKEY_CURRENT_USER\\\\Software\\\\Microsoft\\\\DirectX\\\\UserGpuPreferences "
				+ "para forçar o javaw.exe a usar a GPU dedicada.\n\n"
				+ "GpuPreference=0 = decisão automática do Windows.\n"
				+ "GpuPreference=1 = economia de energia / GPU integrada.\n"
				+ "GpuPreference=2 = GPU de alto desempenho.\n\n"
				+ "Parte dessas informações foi obtida graças à pesquisa publicada pelo TLauncher e à análise "
				+ "de comportamento disponível no VirusTotal.";
	}

	@Override
	public String gpuFixTextoLinux() {
		return "O " + Statics.nombre_cd.obtener()
				+ " detectou um possível problema relacionado ao NVIDIA Optimus ou PRIME.\n\n"
				+ "Dependendo da distribuição Linux utilizada, pode ser necessário configurar o NVIDIA Optimus, "
				+ "nvidia-prime, switcheroo-control ou outros sistemas híbridos.\n\n"
				+ "No Fedora/RHEL e derivados, geralmente é recomendado seguir a documentação do RPMFusion.\n\n"
				+ "O botão inferior abrirá a documentação oficial recomendada.";
	}

	@Override
	public String gpuFixTextoMac() {
		return "O " + Statics.nombre_cd.obtener() + " detectou um possível problema de seleção de GPU.\n\n"
				+ "Em alguns sistemas macOS com GPU híbrida, é possível forçar o uso da GPU dedicada "
				+ "por meio de configurações avançadas do sistema.\n\n"
				+ "O botão de aplicar tentará executar um comando para priorizar a GPU de alto desempenho.";
	}

	@Override
	public String gpuFixTextoOtroSistema() {
		return "O " + Statics.nombre_cd.obtener() + " detectou um possível problema relacionado à GPU, "
				+ "mas não há uma implementação específica para este sistema operacional.";
	}

	@Override
	public String gpuFixLinuxManual() {
		return "No Linux, normalmente a configuração deve ser feita manualmente dependendo da distribuição, "
				+ "driver NVIDIA e sistema Optimus/PRIME utilizado.";
	}

	@Override
	public String gpuFixSistemaNoSoportado() {
		return "Sistema operacional não suportado para a configuração automática de GPU.";
	}

	@Override
	public String gpuFixJavaNoDetectado() {
		return "Não foi possível detectar o caminho atual do javaw.exe.";
	}

	@Override
	public String gpuFixWindowsAplicado(String ruta) {
		return "A configuração de GPU foi aplicada corretamente para:\n\n" + ruta + "\n\n"
				+ "GpuPreference=2 indica GPU de alto desempenho.";
	}

	@Override
	public String gpuFixErrorAplicando() {
		return "Ocorreu um erro ao tentar aplicar a configuração de GPU";
	}

	@Override
	public String gpuFixMacAplicado() {
		return "A configuração de GPU de alto desempenho foi aplicada.";
	}

	@Override
	public String gpuFixMacError() {
		return "Não foi possível aplicar a configuração de GPU no macOS";
	}

	@Override
	public String rendimientoTitulo() {
		return "Gerenciador de desempenho";
	}

	@Override
	public String rendimientoBotonSidebar() {
		return "Desempenho";
	}

	@Override
	public String rendimientoBotonAnalizar() {
		return "Analisar desempenho";
	}

	@Override
	public String rendimientoBotonAbrirGPU() {
		return "Abrir configuração de GPU";
	}

	@Override
	public String rendimientoDescripcion() {
		return "Este painel verifica problemas ambientais, mods recomendados ou arriscados e opções de configuração "
				+ "que podem melhorar o desempenho. Nem todas as opções funcionam juntas, nem todas servem para cada "
				+ "versão do Minecraft e nem todas são compatíveis com cada modloader. Tudo bem: você não precisa de uma "
				+ "pontuação perfeita de otimização.";
	}

	@Override
	public String rendimientoNotaCompatibilidad() {
		return "Nota: estas sugestões são possibilidades, não uma ordem para aplicar tudo. Algumas opções podem conflitar "
				+ "entre si ou não serem adequadas para sua versão, launcher, modloader ou modpack.";
	}

	@Override
	public String rendimientoPestanaResumen() {
		return "Resumo";
	}

	@Override
	public String rendimientoPestanaAmbiental() {
		return "Problemas ambientais";
	}

	@Override
	public String rendimientoPestanaMods() {
		return "Mods recomendados e riscos";
	}

	@Override
	public String rendimientoPestanaConfigs() {
		return "Opções de config";
	}

	@Override
	public String rendimientoResumenTitulo() {
		return "Resumo da análise";
	}

	@Override
	public String rendimientoResumenAmbiental(int cantidad) {
		return "Problemas ambientais encontrados: " + cantidad;
	}

	@Override
	public String rendimientoResumenMods(int cantidad) {
		return "Sugestões ou riscos de mods encontrados: " + cantidad;
	}

	@Override
	public String rendimientoResumenConfigs(int cantidad) {
		return "Sugestões de configuração encontradas: " + cantidad;
	}

	@Override
	public String rendimientoResumenGPU() {
		return "Foi detectado um problema de GPU. Por isso, o botão para abrir a configuração de GPU foi habilitado.";
	}

	@Override
	public String rendimientoSinHallazgos() {
		return "Nenhuma sugestão foi encontrada nesta seção.";
	}

	@Override
	public String rendimientoSugerencia() {
		return "Sugestão";
	}

	@Override
	public String rendimientoColorFondo() {
		return "Desempenho - fundo";
	}

	@Override
	public String rendimientoColorPanel() {
		return "Desempenho - painel";
	}

	@Override
	public String rendimientoColorTexto() {
		return "Desempenho - texto";
	}

	@Override
	public String rendimientoColorTextoSecundario() {
		return "Desempenho - texto secundário";
	}

	@Override
	public String rendimientoColorBoton() {
		return "Desempenho - botão";
	}

	@Override
	public String rendimientoColorBotonTexto() {
		return "Desempenho - texto do botão";
	}

	@Override
	public String rendimientoColorSeleccion() {
		return "Desempenho - seleção";
	}

	@Override
	public String mensajeDialogoCompartirPrimitiva() {
		return "O jogo sofreu um crash. Se não aparecer uma janela pop-up com uma solução, por favor, envie os logs para a central de suporte.";
	}

	@Override
	public String irAModoNormalEstiloTL() {
		return "Ir para o modo normal";
	}

	@Override
	public String noHayEnlacesParaCopiar() {
		return "Não há links para copiar.";
	}

	@Override
	public String error_inesperado() {
		return "Erro inesperado";
	}

	@Override
	public String centroDeSoporte() {
		return "Central de suporte";
	}

	@Override
	public String noHayCentroSoporteConfigurado() {
		return "Não há uma central de suporte configurada.";
	}

	public String historialMCLogs() {
		return "Histórico de MCLogs";
	}

	public String endpoint() {
		return "Endpoint";
	}

	public String slug() {
		return "Slug";
	}

	public String tokenEliminacion() {
		return "Token de exclusão";
	}

	public String enlace() {
		return "Link";
	}

	public String lineas() {
		return "Linhas";
	}

	public String errores() {
		return "Erros";
	}

	public String eliminarRegistroMCLogs() {
		return "Excluir registro";
	}

	public String faltanDatosParaEliminarMCLogs() {
		return "Faltam o slug ou o token de exclusão.";
	}

	public String confirmarEliminarMCLogs() {
		return "Tem certeza de que deseja excluir este registro do MCLogs?";
	}

	public String registroEliminadoMCLogs() {
		return "Registro excluído com sucesso.";
	}

	public String confirmar() {
		return "Confirmar";
	}

	public String colorCampoTexto() {
		return "Cor do campo de texto";
	}

	public String historialCDPaste() {
		return "Histórico de CDPaste";
	}

	public String enlaceRaw() {
		return "Link raw";
	}

	public String tamano() {
		return "Tamanho";
	}

	public String eliminarRegistroCDPaste() {
		return "Excluir registro CDPaste";
	}

	public String faltanDatosParaEliminarCDPaste() {
		return "Falta o slug do registro CDPaste.";
	}

	public String confirmarEliminarCDPaste() {
		return "Tem certeza de que deseja excluir este registro do CDPaste?";
	}

	public String registroEliminadoCDPaste() {
		return "Registro CDPaste excluído com sucesso.";
	}

	public String launcherGenerico() {
		return "Genérico";
	}

	public String launcherServidorMinecraft() {
		return "Servidor de Minecraft";
	}

	public String descargandoYPreparandoEnlaces() {
		return "Baixando e preparando links...";
	}

	public String seleccioneArchivoLog() {
		return "Selecione um arquivo de log";
	}

	public String archivoNoValido() {
		return "O arquivo não é válido.";
	}

	public String archivoSeleccionado() {
		return "Arquivo selecionado:";
	}

	public String presioneGuardarParaAgregarAnalisis() {
		return "Pressione 'Salvar e fechar' para adicioná-lo à análise.";
	}

	public String errorAlCargarArchivoArrastrado() {
		return "Erro ao carregar arquivo arrastado";
	}

	public String errorAlAbrirArchivo() {
		return "Erro ao abrir o arquivo";
	}

	public String errorDosPuntos() {
		return "Erro";
	}

	public String eliminarRegistros() {
		return "Excluir registros";
	}

	public String editorConfigsMods() {
		return "Editor de Configurações de Mods";
	}

	public String abrirConfig() {
		return "Abrir Config";
	}

	public String guardarConfig() {
		return "Salvar Config";
	}

	public String recargarConfig() {
		return "Recarregar";
	}

	public String rutaConfig() {
		return "Caminho";
	}

	public String tipoConfig() {
		return "Tipo";
	}

	public String claveConfig() {
		return "Chave";
	}

	public String valorConfig() {
		return "Valor";
	}

	public String buscarConfig() {
		return "Buscar";
	}

	public String sinArchivoSeleccionado() {
		return "Nenhum arquivo foi selecionado";
	}

	public String archivoNoSoportado() {
		return "O arquivo não é suportado por nenhum motor disponível";
	}

	public String configGuardada() {
		return "A configuração foi salva corretamente";
	}

	public String errorCargandoConfig() {
		return "Erro ao carregar configuração";
	}

	public String errorGuardandoConfig() {
		return "Erro ao salvar configuração";
	}

	public String seleccionarArchivoConfig() {
		return "Selecionar arquivo de configuração";
	}

	public String suprimirConsolaCD() {
		return "Suprimir console do " + Statics.nombre_cd.obtener();
	}

	public String suprimirVerificacionDeStacktrazos() {
		return "Suprimir verificação de stacktraces";
	}

	public String importadorBotonFusionar() {
		return "Mesclar";
	}

	@Override
	public String mod() {
		return "Mod";
	}

	@Override
	public String version() {
		return "Versão";
	}

	@Override
	public String claseEncontrada() {
		return "Classe encontrada";
	}

	@Override
	public String coincidencias() {
		return "Correspondências";
	}

	@Override
	public String resultadosDeBusqueda() {
		return "Resultados da busca";
	}

	@Override
	public String desconocido() {
		return "desconhecido";
	}

	@Override
	public String desconocida() {
		return "desconhecida";
	}

	@Override
	public String curseForgeUrl() {
		return "URL do CurseForge";
	}

	@Override
	public String modrinthUrl() {
		return "URL do Modrinth";
	}

	@Override
	public String modsEncontradosPara(String clase) {
		return "Mods encontrados para " + clase;
	}

	@Override
	public String entradaCarpetaInvalida(String ruta) {
		return "Entrada de pasta inválida: " + ruta;
	}

	@Override
	public String carpetaSinHashes(String ruta) {
		return "Pasta sem hashes: " + ruta;
	}

	@Override
	public String noSePudoAccederCarpeta(String ruta) {
		return "Não foi possível acessar a pasta: " + ruta;
	}

	@Override
	public String archivoFaltanteEnCarpeta(String ruta, String subRuta) {
		return "Arquivo faltando na pasta: " + ruta + "/" + subRuta;
	}

	@Override
	public String hashIncorrectoEn(String ruta, String subRuta) {
		return "Hash incorreto em: " + ruta + "/" + subRuta;
	}

	@Override
	public String archivoNoAutorizadoEnCarpeta(String ruta, String subRuta) {
		return "Arquivo não autorizado na pasta: " + ruta + "/" + subRuta;
	}

	@Override
	public String entradaArchivoInvalida(String ruta) {
		return "Entrada de arquivo inválida: " + ruta;
	}

	@Override
	public String hashFaltanteParaArchivo(String ruta) {
		return "Hash faltando para o arquivo: " + ruta;
	}

	@Override
	public String archivoFaltante(String ruta) {
		return "Arquivo faltando: " + ruta;
	}

	@Override
	public String errorAlLeerArchivo(String ruta) {
		return "Erro ao ler o arquivo: " + ruta;
	}

	@Override
	public String hashIncorrectoParaArchivo(String ruta) {
		return "Hash incorreto para o arquivo: " + ruta;
	}

	@Override
	public String listo() {
		return "Pronto!";
	}

	public String error_al_cargar_plantilla_desde_disco() {
		return "Erro ao carregar o modelo do disco: ";
	}

	public String no_se_encontro_plantilla_restablecer() {
		return "Modelo não encontrado. Restaura usando o botão 'Restablecer Plantilla'.";
	}

	public String plantilla_guardada_en() {
		return "Modelo salvo em: ";
	}

	public String plantilla_restablecida_correctamente() {
		return "Modelo restaurado com sucesso.";
	}

	public String error_al_guardar() {
		return "Erro ao salvar: ";
	}

	public String error_al_restablecer() {
		return "Erro ao restaurar: ";
	}

	public String error_al_restablecer_imagen() {
		return "Erro ao restaurar a imagem: ";
	}

	public String no_se_encontro_imagen_en_recurso() {
		return "Imagem não encontrada no recurso: ";
	}

	public String imagen_restablecida() {
		return "Imagem restaurada: ";
	}

	public String editor_html() {
		return "Editor HTML";
	}

	public String vista_previa() {
		return "Visualização";
	}

	public String configuracion_colores_imagenes() {
		return "Configuração de Cores e Imagens";
	}

	public String imagenes_con_ruta(String ruta) {
		return "Imagens (" + ruta + ")";
	}

	public String enlaces_imagenes_reportes_compartidos() {
		return "Links de imagens (relatórios compartilhados)";
	}

	public String enlaces_imagenes_reporte_compartido() {
		return "Links de imagens (relatório compartilhado)";
	}

	public String url_usada_en_reportes_compartidos() {
		return "URL usada em relatórios compartilhados";
	}

	public String error_creando_codice_json() {
		return "Erro ao criar codice.json: ";
	}

	public String error_exportando() {
		return "Erro ao exportar: ";
	}

	public String validacion() {
		return "Validação";
	}

	public String ver_codigo() {
		return "Ver Código";
	}

	public String importar_instancia() {
		return "Importar instância";
	}

	public String compartir_instancia() {
		return "Compartilhar instância";
	}

	public String error_al_cargar_mods() {
		return "Erro ao carregar mods.";
	}

	public String instalar() {
		return "Instalar";
	}

	public String mods_instalados() {
		return "Mods Instalados";
	}

	public String guardar_como_archivo() {
		return "Salvar como arquivo";
	}

	public String exportando_modpack() {
		return "Exportando modpack...";
	}

	public String modpack_exportado() {
		return "Modpack exportado:\n";
	}

	public String conectando() {
		return "Conectando...";
	}

	public String esperando_descarga() {
		return "Aguardando download...";
	}

	public String finalizado() {
		return "Finalizado";
	}

	public String retener_dos_puntos() {
		return "Manter:";
	}

	public String descargar_deps() {
		return "Baixar deps";
	}

	public String no_faltan_dependencias() {
		return "Não faltam dependências.";
	}

	public String descargar_nbt_para_quests() {
		return "Baixar NBT PARA QUESTS";
	}

	public String descargar_nbt() {
		return "Baixar NBT";
	}

	public String error_cargando_informe() {
		return "Erro ao carregar relatório: ";
	}

	@Override
	public String exportar_modpack() {
		return "Exportar modpack";
	}

	@Override
	public String error_exportando_modpack() {
		return "Erro ao exportar modpack:\n";
	}

	@Override
	public String importador_confirmar_descargar_nbt_para_quests() {
		return "As dependências NBT necessárias para mesclar quests serão baixadas.\n\n"
				+ "Depois disso, pode ser necessário reiniciar para que entrem no classpath.";
	}

	@Override
	public String resultado_nulo() {
		return "Resultado nulo.";
	}

	@Override
	public String dependencia_nbt_descargada_reiniciar(String nombrePrograma) {
		return "Dependência NBT baixada.\n\n" + "Reinicie o " + nombrePrograma
				+ " se a fusão de SNBT ainda disser que falta o motor NBT.";
	}

	@Override
	public String no_se_pudo_descargar_dependencia_nbt() {
		return "Não foi possível baixar a dependência NBT.";
	}

	@Override
	public String profilerTituloRendimiento() {
		return "Profiler de desempenho";
	}

	@Override
	public String profilerEstadoActivo() {
		return "Ativo";
	}

	@Override
	public String profilerAyudaMinaly() {
		return "Os métodos mais lentos aparecem no topo. A barra mostra o peso relativo do tempo acumulado.";
	}

	@Override
	public String profilerConfigColorPanel() {
		return "Cor do painel";
	}

	@Override
	public String profilerConfigColorBarra() {
		return "Cor da barra";
	}

	@Override
	public String profilerConfigUsarModeloOriginal() {
		return "Usar modelo original";
	}

	@Override
	public String profilerColumnaClase() {
		return "Classe";
	}

	@Override
	public String profilerColumnaMetodo() {
		return "Método";
	}

	@Override
	public String profilerColumnaLlamadas() {
		return "Chamadas";
	}

	@Override
	public String profilerColumnaTiempoTotal() {
		return "Tempo total";
	}

	@Override
	public String profilerEstadoResumen(String estado, int metodos, int top, String totalVisible) {
		return estado + " | métodos: " + metodos + " | top: " + top + " | total visível: " + totalVisible;
	}

	@Override
	public String samplerTituloRendimiento() {
		return "Sampler de desempenho";
	}

	@Override
	public String samplerAyudaEineLotta() {
		return "Os métodos com mais tempo acumulado aparecem no topo. A barra mostra visualmente o peso relativo.";
	}

	@Override
	public String samplerColumnaMuestras() {
		return "Amostras";
	}

	@Override
	public String samplerColumnaPromedio() {
		return "Média";
	}

	@Override
	public String samplerEstadoResumen(String estado, int metodos, int top) {
		return estado + " | métodos: " + metodos + " | top: " + top;
	}

	public String mostrarSelectorAplicacionPrincipal() {
		return "Seletor de aplicativo na GUI principal";
	}

	public String mostrarBotonCDLauncherPrincipal() {
		return "Botão CDLauncher na GUI principal";
	}

	public String mostrarBotonCDModsPrincipal() {
		return "Botão CDMods na GUI principal";
	}

	public String mostrarBotonIAPrincipal() {
		return "Botão IA na GUI principal";
	}

	@Override
	public String modsInstalados() {
		return "Mods Instalados";
	}

	@Override
	public String migradorLegacyBotonSidebar() {
		return "Migrador";
	}

	@Override
	public String migradorLegacyTitulo() {
		return "Migrador de analisadores legados";
	}

	@Override
	public String migradorLegacyDescripcion() {
		return "Este assistente ajuda a mover configurações de analisadores de crashes legados e proprietários para sistemas modernos, abertos e sustentáveis. Migrar essas regras reduz a dependência de ferramentas fechadas e facilita auditoria, colaboração e suporte da comunidade. Os logotipos mostrados aqui não são os reais; são paródias que achamos engraçadas.";
	}

	@Override
	public String migradorLegacyCrashAssistant() {
		return "Assistente do Crash Assistant";
	}

	@Override
	public String migradorCrashAssistantDescripcion() {
		return "Importa o problematic_mods.json do Crash Assistant e o combina com o formato do CrashDetector através de um assistente.";
	}

	@Override
	public String migradorEjecutar() {
		return "Executar assistente";
	}

	@Override
	public String migradorCompletado() {
		return "Assistente concluído.";
	}

	@Override
	public String migradorNadaParaMigrar() {
		return "Nada encontrado para migrar.";
	}

	@Override
	public String migradorCAUsarPrimitiva() {
		return "Usar GUI principal primitiva";
	}

	@Override
	public String migradorCADeshabilitarChecks() {
		return "Desabilitar verificações";
	}

	@Override
	public String migradorCAAvisoUrlSoporteWysiwyg() {
		return "O link de suporte não foi migrado porque você não está usando a GUI primitiva. Para alterar a URL de suporte, use o editor WYSIWYG nas configurações do CrashDetector.";
	}

	@Override
	public String migradorCAAvisoNoMigrado() {
		return "Aviso: devido a diferenças entre os tipos de configuração, a lista de negação (denylist) de verificações não pode ser migrada automaticamente. A partir daí, você também pode desativar os avisos da Intel e do Mod List Diff; assim como no CrashDetector, estes são considerados verificações normais. Se você não habilitar o modo primitivo, deverá usar o editor HTML WYSIWYG nas configurações do CrashDetector para inserir os links. Se utilizar o modo primitivo, o link de ajuda será copiado automaticamente do Crash Assistant. Para alterar as cores e configurações na interface gráfica (GUI), você deve acessar as configurações do CrashDetector, entrar na área do CDSkinCape/GUI Editor e selecionar o tipo de GUI, bem como a implementação específica dela. As imagens podem ser editadas a partir do seguinte local: "
				+ Statics.carpeta.resolve("imagenes").toString()
				+ ". Os scripts JEXL também não serão migrados. Se você precisar apenas realizar análises básicas por meio de correspondência de strings ou expressões regulares, pode usar a função 'Agregar Razones' na configuração corporativa; se precisar de funcionalidades mais avançadas, deverá criar uma extensão em Java: https://github.com/FeatureCreepEAP/crashdetector-tutorial-extention-english";
	}

	@Override
	public String centroSoporteTituloCrash() {
		return "O aplicativo fechou inesperadamente.";
	}

	@Override
	public String centroSoporteTextoSuperior() {
		return "Esta interface gráfica não é recomendada para usuários avançados (DIY); se você é um usuário avançado, por favor, vá para Arquivo -> Configurações -> Configurações de "
				+ Statics.nombre_cd.obtener()
				+ " e altere a Interface Principal de \"centro de suporte\" para \"estilo launcher\". Se você é o autor de um modpack, pode alterar este texto lá.";
	}

	@Override
	public String centroSoporteTextoBajoTitulo() {
		return "Forneça detalhes sobre o que ocorreu antes da falha.";
	}

	@Override
	public String centroSoporteTextoAviso() {
		return "Leia o texto acima com cuidado. Uma captura de tela desta janela não contém informações suficientes.";
	}

	@Override
	public String centroSoporteArchivosDisponibles() {
		return "Arquivos de log disponíveis";
	}

	@Override
	public String centroSoporteSubirTodoYCopiar() {
		return "Enviar tudo e copiar mensagem com links";
	}

	@Override
	public String centroSoportePedirAyuda() {
		return "Pedir ajuda no centro de suporte";
	}

	@Override
	public String mostrarEnExplorador() {
		return "Mostrar no explorador";
	}

	@Override
	public String subirYCopiarEnlace() {
		return "Enviar e copiar link";
	}

	@Override
	public String salir() {
		return "Sair";
	}

	@Override
	public String colorTextoAviso() {
		return "Cor do texto do aviso";
	}

	@Override
	public String colorBotonPrincipal() {
		return "Cor do botão principal";
	}

	@Override
	public String colorTextoBotonPrincipal() {
		return "Cor do texto do botão principal";
	}

	@Override
	public String anchoVentana() {
		return "Largura da janela";
	}

	@Override
	public String altoVentana() {
		return "Altura da janela";
	}

	@Override
	public String textoSuperiorPersonalizado() {
		return "Texto superior personalizado";
	}

	@Override
	public String textoAvisoPersonalizado() {
		return "Texto de aviso personalizado";
	}

	@Override
	public String textoBajoTituloPersonalizado() {
		return "Texto abaixo do título personalizado";
	}

	@Override
	public String urlSoporte() {
		return "URL de suporte";
	}

	@Override
	public String leyProteccionDatosPersonales() {
		return "Lei de proteção de dados pessoais";
	}

	@Override
	public String altoFilaLog() {
		return "Altura da linha de log";
	}

	@Override
	public String anchoNombreArchivo() {
		return "Largura do nome do arquivo";
	}

	@Override
	public String anchoBotonAbrir() {
		return "Largura do botão abrir";
	}

	@Override
	public String anchoBotonExplorador() {
		return "Largura do botão mostrar no explorador";
	}

	@Override
	public String anchoBotonSubir() {
		return "Largura do botão enviar";
	}

	@Override
	public String tamanoFuenteBotonPrincipal() {
		return "Tamanho da fonte do botão principal";
	}

	@Override
	public String formatoBloqueLogs() {
		return "Formato do bloco de logs";
	}

	@Override
	public String formatoHeaderMensaje() {
		return "Formato do cabeçalho da mensagem";
	}

	@Override
	public String formatoEstructuraMensaje() {
		return "Formato da estrutura da mensagem";
	}

	@Override
	public String formatoLineaLog() {
		return "Formato da linha de registro";
	}

	@Override
	public String formatoSeparadorLogs() {
		return "Separador entre registros";
	}

	@Override
	public String formatoModlistDiff() {
		return "Formato das diferenças de mods";
	}

	@Override
	public String ocultarTextoAviso() {
		return "Ocultar texto de aviso";
	}

	@Override
	public String mostrarLogoCuadrado() {
		return "Mostrar logo quadrado";
	}

	@Override
	public String rutaLogoCuadrado() {
		return "Caminho do logo quadrado";
	}

	@Override
	public String tamanoLogoCuadrado() {
		return "Tamanho do logo quadrado";
	}

	@Override
	public String migradorCAModoPrincipalAviso() {
		return "Escolha como migrar a GUI principal. 'centro_soporte' é o mais parecido com a GUI padrão do Crash Assistant, mas não é recomendado, especialmente para jogadores DIY, porque tem muitas janelas pop-up e um design pobre; existe apenas para ajudar a migrar ambientes legados do Crash Assistant. 'primitiva' é uma GUI muito simples usada apenas para compartilhar; só é sugerida para modpacks, não para usuários DIY, se você desabilitar todas as verificações desnecessárias, e também sofre com muitas janelas pop-up. 'original' mantém sua GUI principal atual e geralmente é a opção recomendada para a maioria dos usuários.";
	}

	@Override
	public String migradorCASitioLoggingAviso() {
		return "Escolha se deseja migrar o site de logging do Crash Assistant ou manter o atual do CrashDetector. O Crash Assistant usa frequentemente o gnomebot.dev, que não é recomendado em comparação com SecureLogger, PastesDev ou CDPaste. Para a maioria dos usuários, recomenda-se manter o site atual.";
	}

	@Override
	public String ideScriptTitulo() {
		return "IDE de Scripting";
	}

	@Override
	public String ideScriptBotonSidebar() {
		return "Scripting";
	}

	@Override
	public String ideScriptProyecto() {
		return "Projeto:";
	}

	@Override
	public String ideScriptNuevo() {
		return "Novo";
	}

	@Override
	public String ideScriptAbrirCarpeta() {
		return "Abrir pasta";
	}

	@Override
	public String ideScriptAbrirArchivo() {
		return "Abrir arquivo";
	}

	@Override
	public String ideScriptGuardarComo() {
		return "Salvar como";
	}

	@Override
	public String ideScriptDescargarDeps() {
		return "Baixar deps";
	}

	@Override
	public String ideScriptCompletar() {
		return "IntelliSense";
	}

	@Override
	public String ideScriptExplorador() {
		return "Explorador de projeto";
	}

	@Override
	public String ideScriptSinArchivo() {
		return "sem arquivo";
	}

	@Override
	public String ideScriptEstado(String proyecto, String archivo) {
		return proyecto + " | " + archivo;
	}

	@Override
	public String ideScriptProyectoDeshabilitadoAviso() {
		return "Este tipo de projeto já existe na GUI, mas está desabilitado até que seu servidor de linguagem ou analisador seja adicionado.";
	}

	@Override
	public String ideScriptDeshabilitadoCorto() {
		return "(desabilitado)";
	}

	@Override
	public String ideScriptNoFaltanDependencias() {
		return "Não faltam dependências.";
	}

	@Override
	public String ideScriptConfirmarDescargaDeps(int cantidad, String lista) {
		return "Serão baixadas " + cantidad + " dependências para o IDE de scripts:\n\n" + lista
				+ "\nDepois disso, pode ser necessário reiniciar para que entrem no classpath.";
	}

	@Override
	public String ideScriptDepsDescargadas(String mensaje) {
		return "Resultado do download:\n\n" + mensaje
				+ "\n\nReinicie o programa se as classes ainda não aparecerem no classpath.";
	}

	@Override
	public String ideScriptErrorAbrirArchivo() {
		return "Erro ao abrir arquivo";
	}

	@Override
	public String ideScriptErrorGuardarArchivo() {
		return "Erro ao salvar arquivo";
	}

	@Override
	public String ideScriptColorEditor() {
		return "Cor do editor";
	}

	@Override
	public String ideScriptColorKeyword() {
		return "Cor das palavras-chave";
	}

	@Override
	public String ideScriptColorComentario() {
		return "Cor dos comentários";
	}

	@Override
	public String ideScriptColorCadena() {
		return "Cor das strings";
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

	public String mcpBotonSidebar() {
		return "MCP";
	}

	public String iaAbrirMcp() {
		return "Abrir MCP";
	}

	public String mcpTituloVentana() {
		return "CrashDetector MCP";
	}

	public String mcpTituloPrincipal() {
		return "Servidor MCP para IA local";
	}

	public String mcpPuerto() {
		return "Porta MCP:";
	}

	public String mcpDescargarDependencias() {
		return "Baixar dependências MCP/CFR";
	}

	public String mcpIniciarServidor() {
		return "Iniciar servidor MCP";
	}

	public String mcpEstadoDependenciasNoCargadas() {
		return "Dependências MCP/CFR não carregadas. Baixe-as e reinicie se o botão continuar desativado.";
	}

	public String mcpEstadoDependenciasCargadas() {
		return "Dependências MCP/CFR detectadas. O servidor MCP pode ser iniciado.";
	}

	public String mcpDependenciasDescargadasReiniciar() {
		return "Dependências baixadas. Se ainda não aparecerem carregadas, reinicie o CrashDetector.";
	}

	public String mcpErrorDescargandoDependencias(String error) {
		return "Não foi possível baixar as dependências MCP/CFR: " + error;
	}

	public String mcpServidorIniciado(int puerto) {
		return "Servidor MCP iniciado em 127.0.0.1:" + puerto + "/mcp";
	}

	public String mcpErrorIniciandoServidor(String error) {
		return "Não foi possível iniciar o servidor MCP: " + error;
	}

	public String mcpImagenNoDisponible() {
		return "Imagem MCP não disponível";
	}

	public String colorAcento() {
		return "Cor de destaque";
	}

	public String mcpDescripcionHtml() {
		return "<b>Este painel inicia um servidor MCP local para assistentes como Claude Desktop, Qwen Desktop Linux, Red Hat command-line-assistant ou Goose.</b>"
				+ "<br><br>"
				+ "Primeiro, baixe as dependências MCP/CFR. Depois, reinicie se as classes não aparecerem no classpath."
				+ "<br><br>" + "<b>Claude Desktop / Qwen Desktop Linux, exemplo:</b>" + "<pre>{\n"
				+ "  \"mcpServers\": {\n" + "    \"crashdetector\": {\n"
				+ "      \"url\": \"http://127.0.0.1:8765/mcp\"\n" + "    }\n" + "  }\n" + "}</pre>"
				+ "<b>Goose / command-line-assistant:</b>" + "<pre>http://127.0.0.1:8765/mcp</pre>"
				+ "Por enquanto, este servidor MCP é básico. Posteriormente, podem ser adicionadas ferramentas reais para ler logs, consultar CFR, revisar mods, buscar classes e explicar crashes.";
	}

	@Override
	public String mensajeErrorJvmDllCurseForgeG1(boolean conOverwolf) {
		String textoOverwolf = "";

		if (conOverwolf) {
			textoOverwolf = "<p>O log também mostra indícios de <b>Overwolf</b> ou DLLs relacionadas, como "
					+ "<b>OWClient.dll</b> ou <b>OWUtils.dll</b>. Isso não prova por si só que o Overwolf seja a causa, "
					+ "mas indica que o processo do Minecraft estava executando dentro de um ambiente mais modificado "
					+ "do que um lançamento vanilla normal.</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Java fechou devido a uma falha nativa no jvm.dll durante o coletor G1 no CurseForge.</b>"
				+ "<p>O log contém um <b>EXCEPTION_ACCESS_VIOLATION</b> dentro de <b>jvm.dll</b>, "
				+ "e a thread ativa é uma <b>GCTaskThread</b>. Isso significa que o Java falhou enquanto o coletor "
				+ "de lixo <b>G1</b> estava trabalhando.</p>"
				+ "<p>Também há indícios de que o jogo foi iniciado a partir de um ambiente gerenciado pelo "
				+ "<b>CurseForge</b>, por exemplo, caminhos do CurseForge, <b>DCFInstanceId</b> ou marca do launcher do CurseForge.</p>"
				+ textoOverwolf
				+ "<p>Não se pode provar apenas pelo log que o CurseForge ou o Overwolf sejam a causa exata. "
				+ "No entanto, esse padrão é visto com frequência em lançamentos do CurseForge e pode estar relacionado "
				+ "à combinação de <b>G1 GC</b>, memória nativa, bibliotecas do Minecraft, drivers gráficos, "
				+ "pastas nativas gerenciadas pelo CurseForge, overlays ou componentes externos do launcher.</p>"
				+ "<p><b>Solução comum:</b></p>" + "<ul>"
				+ "<li>Mude o coletor de lixo adicionando este argumento JVM: <b>-XX:+UseShenandoahGC</b></li>"
				+ "<li>No CurseForge, isso normalmente é adicionado nos argumentos adicionais de Java do perfil ou do launcher.</li>"
				+ "<li>Limpe o cache de natives/bin do perfil do CurseForge para forçar que as bibliotecas nativas sejam extraídas novamente.</li>"
				+ "<li>Atualize o Java e os drivers gráficos.</li>"
				+ "<li>Se você usa overlays, gravadores, antivírus agressivo ou outras ferramentas que se injetam em jogos, tente fechá-los temporariamente.</li>"
				+ "</ul>" + "<p>Tutorial recomendado em inglês para mudar os argumentos no CurseForge: "
				+ "<a href='https://youtu.be/UKFWBOZxB2o'>https://youtu.be/UKFWBOZxB2o</a></p>"
				+ "<p><b>Nota para Minecraft 1.16.5 ou anterior:</b> essas versões normalmente usam Java 8. "
				+ "Se você está no JDK 8 e quer usar Shenandoah, pode precisar usar o "
				+ "<b>Red Hat Build of OpenJDK 8</b> e apontar o CurseForge para essa instalação do Java.</p>"
				+ "<p>Guia da Red Hat para instalar o OpenJDK 8 no Windows: "
				+ "<a href='https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index'>"
				+ "https://docs.redhat.com/en/documentation/red_hat_build_of_openjdk/8/html-single/installing_and_using_red_hat_build_of_openjdk_8_for_windows/index</a></p>";
	}

	@Override
	public String nombreErrorJvmDllCurseForgeG1() {
		return "Falha jvm.dll do CurseForge com G1 GC";
	}

	@Override
	public String mensajeErrorFatalJVM() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError()
				+ "'>A JVM foi encerrada por um erro fatal; consulte o relatório de falha nativa.</b>";
	}

	@Override
	public String nombreErrorFatalJVM() {
		return "Erro fatal da JVM";
	}

	@Override
	public String mensajeErrorJvmDllC2Sodium() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O Java fechou devido a uma falha nativa no jvm.dll enquanto compilava código do Sodium ou mod similar.</b>"
				+ "<p>O log contém um <b>EXCEPTION_ACCESS_VIOLATION</b> dentro de <b>jvm.dll</b>, "
				+ "e a thread ativa é uma <b>C2 CompilerThread</b>. Isso significa que a falha ocorreu dentro do "
				+ "compilador JIT do Java, não como uma exceção normal do Minecraft.</p>"
				+ "<p>Neste caso, a tarefa de compilação menciona código relacionado ao <b>Sodium</b>, "
				+ "<b>Embeddium</b>, <b>Rubidium</b> ou uma classe similar como "
				+ "<b>ClonedChunkSectionCache::acquire</b>.</p>" + "<p><b>Solução recomendada:</b></p>" + "<ul>"
				+ "<li>Atualize <b>Sodium</b>, <b>Embeddium</b>, <b>Rubidium</b>, <b>Oculus</b> ou qualquer mod de renderização relacionado.</li>"
				+ "<li>Atualize o Java 17. Se já estiver usando uma versão moderna, tente outra distribuição como Temurin, Zulu ou Microsoft OpenJDK.</li>"
				+ "<li>Atualize os drivers da placa gráfica.</li>"
				+ "<li>Teste temporariamente sem Sodium, Embeddium, Rubidium ou Oculus para confirmar se a falha desaparece.</li>"
				+ "<li>Como teste avançado, use <b>-XX:TieredStopAtLevel=1</b> para reduzir o uso do compilador C2. "
				+ "Isso pode diminuir o desempenho, mas ajuda a confirmar se a falha vem do compilador JIT.</li>"
				+ "</ul>"
				+ "<p>Este problema não é o mesmo que um crash normal de um mod. Também é distinto das falhas onde "
				+ "<b>GCTaskThread</b> aparece como thread ativa. Aqui o padrão aponta mais para o compilador C2 do Java "
				+ "compilando código de renderização otimizado.</p>";
	}

	@Override
	public String nombreConflictoOverridesOpcionesSodium() {
		return "Mods que substituem opcoes do Sodium";
	}

	@Override
	public String mensajeConflictoOverridesOpcionesSodium(String opcion, String fuentes) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" + "Dois ou mais mods estao tentando substituir a mesma opcao do Sodium e o jogo fechou.</b>" + "<p>O log contem um <b>java.lang.IllegalArgumentException</b> com <b>Multiple overrides for option</b>. Isso acontece quando dois mods definem um valor para a mesma opcao de configuracao do <b>Sodium</b> (ou de mods relacionados como <b>Embeddium</b>, <b>Rubidium</b> ou <b>Chloride</b>).</p>" + "<p>Opcao em conflito: <b>" + opcion + "</b></p>" + "<p>Mods que a substituem: <b>" + fuentes + "</b></p>" + "<p><b>Solucao recomendada:</b></p><ul>" + "<li>Remova um dos mods indicados acima; geralmente basta manter apenas um dos que alteram opcoes do Sodium.</li>" + "<li>Revise os mods de otimizacao, pois muitos deles (por exemplo <b>Chloride</b>, <b>CWB</b>) alteram as mesmas opcoes.</li>" + "</ul>" + "<p>Esta verificacao cobre qualquer mod que substitua opcoes do Sodium.</p>";
	}

	@Override
	public String nombreErrorJvmDllC2Sodium() {
		return "Falha nativa do Java com Sodium / Embeddium";
	}

	@Override
	public String mensajeErrorArchivoUsadoPorOtroProceso(String archivo) {
		String textoArchivo = "";

		if (archivo != null && archivo.length() > 0) {
			textoArchivo = "<p><b>Arquivo bloqueado:</b> " + archivo + "</p>";
		}

		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "Um arquivo está sendo usado por outro processo.</b>"
				+ "<p>O log contém um erro <b>java.nio.file.FileSystemException</b> indicando que o Windows não pode "
				+ "acessar um arquivo porque outro programa o está usando.</p>" + textoArchivo
				+ "<p>Isso geralmente acontece quando o Minecraft, CurseForge, um editor de texto, um antivírus, OneDrive, "
				+ "um programa de sincronização ou até mesmo outra instância do jogo está com o arquivo aberto.</p>"
				+ "<p><b>Solução recomendada:</b></p>" + "<ul>" + "<li>Feche o Minecraft completamente.</li>"
				+ "<li>Feche o CurseForge e abra-o novamente.</li>"
				+ "<li>Verifique o Gerenciador de Tarefas e encerre processos duplicados de <b>javaw.exe</b>, <b>java.exe</b>, Minecraft ou CurseForge.</li>"
				+ "<li>Feche editores de texto que possam estar com o arquivo de configuração aberto.</li>"
				+ "<li>Se o arquivo estiver dentro do OneDrive, Dropbox ou programa similar, pause a sincronização temporariamente.</li>"
				+ "<li>Se o problema persistir, reinicie o computador para liberar o bloqueio do arquivo.</li>"
				+ "</ul>"
				+ "<p>Após liberar o arquivo, inicie o modpack novamente. Se o arquivo bloqueado for uma configuração, "
				+ "fazer um backup e regenerar esse arquivo também pode ajudar.</p>";
	}

	@Override
	public String nombreErrorArchivoUsadoPorOtroProceso() {
		return "Arquivo em uso por outro processo";
	}

	@Override
	public String nombreErrorBetterEndPaletaChunkAgua() {
		return "Erro de paleta de chunk no BetterEnd";
	}

	@Override
	public String mensajeErrorBetterEndPaletaChunkAgua() {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O BetterEnd aparece em um crash de renderização de chunks.</b>" + "<p>O jogo lançou:</p>"
				+ "<code>EntryMissingException: Missing Palette entry</code>"
				+ "<p>O erro ocorre enquanto as malhas (meshes) dos chunks estão sendo construídas e o BetterEnd interfere "
				+ "na cor da água através de <code>betterend$be_getWaterColor</code>.</p>"
				+ "<p>Isso geralmente aponta para um problema com o BetterEnd, BCLib/WorldWeaver, geração de mundo, "
				+ "ou uma interação com o Sodium/renderização de fluidos.</p>"
				+ "<p>Tente atualizar o BetterEnd e suas dependências, testar sem o BetterEnd temporariamente, "
				+ "e verificar se o crash ocorre apenas perto de certos chunks ou biomas.</p>";
	}

	@Override
	public String detectarAutomaticamente() {
		// TODO Auto-generated method stub
		return "Detectar automaticamente";
	}

	public String guardAbrirEscanerNube() {
		return "VirusTotal e MetaDefender";
	}

	public String escanerNubeBotonLateral() {
		return "Scanner na nuvem";
	}

	public String escanerNubeTitulo() {
		return "Scanner de mods com VirusTotal e MetaDefender";
	}

	public String escanerNubeMensajeRecuerdoParallelArtistProject() {
		return "Sentimos muita falta de vocês. Sua criatividade, energia e tudo o que compartilharam com a comunidade continuam presentes neste projeto. Esta ferramenta preserva com carinho a lembrança do Parallel Artist Project.";
	}

	public String escanerNubeAvisoPrivacidad() {
		return "Aviso: quando um hash não tiver relatório, o arquivo JAR será enviado ao provedor selecionado. Amostras enviadas a serviços públicos podem ser compartilhadas com parceiros de segurança. O paralelismo não aumenta a cota da conta e muitos threads podem gerar HTTP 429. Não envie mods privados ou confidenciais sem revisar as condições da sua conta.";
	}

	public String escanerNubeClaveVirusTotal() {
		return "Chave API do VirusTotal:";
	}

	public String escanerNubeClaveMetaDefender() {
		return "Chave API do MetaDefender:";
	}

	public String escanerNubeNumeroHilos() {
		return "Threads simultâneos:";
	}

	public String escanerNubeGuardarClaves() {
		return "Salvar chaves globais";
	}

	public String escanerNubeEscanearVirusTotal() {
		return "Escanear com VirusTotal";
	}

	public String escanerNubeEscanearMetaDefender() {
		return "Escanear com MetaDefender";
	}

	public String escanerNubeEscanearAmbos() {
		return "Escanear com ambos";
	}

	public String escanerNubeCancelar() {
		return "Cancelar";
	}

	public String escanerNubeSeccionClaves() {
		return "Chaves API e execução";
	}

	public String escanerNubeSeccionResultados() {
		return "Resultados da análise";
	}

	public String escanerNubeClavesGuardadas() {
		return "As chaves API globais foram salvas com sucesso.";
	}

	public String escanerNubeConfirmarSubidaTitulo() {
		return "Confirmar análise remota";
	}

	public String escanerNubeConfirmarSubidaMensaje() {
		return "Primeiro será consultado o SHA-256. Arquivos sem relatório serão enviados ao provedor selecionado. Deseja continuar?";
	}

	public String escanerNubeFaltaClaveVirusTotal() {
		return "Falta a chave API do VirusTotal.";
	}

	public String escanerNubeFaltaClaveMetaDefender() {
		return "Falta a chave API do MetaDefender.";
	}

	public String escanerNubeSinArchivosJar() {
		return "Não foram encontrados arquivos JAR legíveis nas pastas de mods configuradas.";
	}

	public String escanerNubeArchivoNoLegible() {
		return "O arquivo não existe ou não pode ser lido.";
	}

	public String escanerNubeImagenNoDisponible() {
		return "Imagem do Parallel Artist Project não disponível";
	}

	public String escanerNubeEstadoListo() {
		return "Pronto";
	}

	public String escanerNubeEstadoEscaneando(int completados, int total) {
		return "Analisando: " + completados + " de " + total;
	}

	public String escanerNubeEstadoCompletado(int completados) {
		return "Análise concluída. Tarefas completadas: " + completados;
	}

	public String escanerNubeEstadoCancelado() {
		return "Análise cancelada";
	}

	public String escanerNubeProveedorVirusTotal() {
		return "VirusTotal";
	}

	public String escanerNubeProveedorMetaDefender() {
		return "MetaDefender";
	}

	public String escanerNubeProveedorDesconocido() {
		return "Provedor desconhecido";
	}

	public String escanerNubeResultadoSinDetecciones() {
		return "Sem detecções";
	}

	public String escanerNubeResultadoMalicioso() {
		return "Malicioso";
	}

	public String escanerNubeResultadoSospechoso() {
		return "Suspeito";
	}

	public String escanerNubeResultadoFallido() {
		return "Falhou";
	}

	public String escanerNubeResultadoDesconocido() {
		return "Desconhecido";
	}

	public String escanerNubeDetalleInformeExistente() {
		return "Resultado obtido mediante consulta de hash; o arquivo não foi enviado novamente.";
	}

	public String escanerNubeDetalleArchivoSubido() {
		return "O hash não tinha relatório e o arquivo foi enviado para análise.";
	}

	public String escanerNubeDetalleSinEstadisticas() {
		return "O provedor concluiu a solicitação, mas não retornou estatísticas utilizáveis.";
	}

	public String escanerNubeErrorClaveRechazada(String proveedor) {
		return proveedor + " rejeitou a chave API ou a conta não tem permissão para esta operação.";
	}

	public String escanerNubeErrorLimite(String proveedor) {
		return proveedor + " rejeitou a solicitação porque o limite ou o controle de frequência da conta foi atingido.";
	}

	public String escanerNubeErrorHttp(String proveedor, int codigo, String detalle) {
		String sufijo = detalle == null || detalle.trim().isEmpty() ? "" : " Detalhe: " + detalle;
		return proveedor + " retornou o código HTTP " + codigo + "." + sufijo;
	}

	public String escanerNubeErrorRespuestaJson(String proveedor) {
		return proveedor + " retornou uma resposta JSON inválida.";
	}

	public String escanerNubeErrorTiempoEspera(String proveedor) {
		return "O tempo de espera da análise de " + proveedor + " expirou.";
	}

	public String escanerNubeErrorIdAnalisis() {
		return "O provedor não retornou um identificador de análise.";
	}

	public String escanerNubeErrorUrlSubidaVirusTotal() {
		return "VirusTotal não retornou uma URL para enviar o arquivo grande.";
	}

	public String escanerNubeErrorUrlSubidaNoSegura() {
		return "O provedor retornou uma URL de envio que não usa HTTPS.";
	}

	public String escanerNubeErrorDesconocido() {
		return "Ocorreu um erro desconhecido durante a análise.";
	}

	public String escanerNubeColProveedor() {
		return "Provedor";
	}

	public String escanerNubeColArchivo() {
		return "Arquivo";
	}

	public String escanerNubeColEstado() {
		return "Status";
	}

	public String escanerNubeColDetecciones() {
		return "Detecções";
	}

	public String escanerNubeColMotores() {
		return "Motores";
	}

	public String escanerNubeColSha256() {
		return "SHA-256";
	}

	public String escanerNubeColDetalle() {
		return "Detalhe";
	}

	public String escanerNubeColorFondo() {
		return "Scanner na nuvem: cor de fundo";
	}

	public String escanerNubeColorPanel() {
		return "Scanner na nuvem: cor do painel";
	}

	public String escanerNubeColorPanelClaro() {
		return "Scanner na nuvem: cor do painel claro";
	}

	public String escanerNubeColorTexto() {
		return "Scanner na nuvem: cor do texto";
	}

	public String escanerNubeColorTextoSecundario() {
		return "Scanner na nuvem: cor do texto secundário";
	}

	public String escanerNubeColorCampo() {
		return "Scanner na nuvem: cor do campo";
	}

	public String escanerNubeColorCampoTexto() {
		return "Scanner na nuvem: cor do texto do campo";
	}

	public String escanerNubeColorVirusTotal() {
		return "Scanner na nuvem: destaque do VirusTotal";
	}

	public String escanerNubeColorMetaDefender() {
		return "Scanner na nuvem: destaque do MetaDefender";
	}

	public String escanerNubeColorAmbos() {
		return "Scanner na nuvem: destaque combinado";
	}

	public String escanerNubeColorAdvertencia() {
		return "Scanner na nuvem: cor de aviso";
	}

	public String escanerNubeColorTabla() {
		return "Scanner na nuvem: cor da tabela";
	}

	public String escanerNubeColorTablaTexto() {
		return "Scanner na nuvem: cor do texto da tabela";
	}

	public String escanerNubeColorSeleccion() {
		return "Scanner na nuvem: cor de seleção";
	}

	public String escanerNubeColorSeleccionTexto() {
		return "Scanner na nuvem: cor do texto selecionado";
	}

	public String escanerNubeColorBorde() {
		return "Scanner na nuvem: cor da borda";
	}

	public String controlJVMDisponible() {
		return "O canal local de diagnóstico da JVM está disponível.";
	}

	public String controlJVMGcAceptado() {
		return "A JVM recebeu a solicitação de coleta de lixo. System.gc() é uma solicitação de melhor esforço e a JVM pode decidir quanto trabalho realizar.";
	}

	public String controlJVMHeapDumpCreado(String ruta) {
		return "O heap dump foi criado em:\n" + ruta;
	}

	public String controlJVMCrashAceptado() {
		return "A JVM aceitou a solicitação de crash diagnóstico. O processo será encerrado e o HotSpot tentará criar um arquivo hs_err_pid.";
	}

	public String controlJVMNoDisponible() {
		return "Não foi possível conectar ao canal local de diagnóstico da JVM observada. A função só está disponível quando o CrashDetector foi carregado dentro do processo do jogo.";
	}

	public String controlJVMNoAutorizado() {
		return "A JVM rejeitou a solicitação de diagnóstico porque o token local não é válido.";
	}

	public String controlJVMError(String detalle) {
		return detalle == null || detalle.trim().isEmpty() ? "A operação de diagnóstico da JVM falhou."
				: "A operação de diagnóstico da JVM falhou:\n" + detalle;
	}

	public String consolaCrearHsErr() {
		return "Provocar crash e criar hs_err";
	}

	public String consolaEjecutarGc() {
		return "Solicitar coleta de lixo";
	}

	public String consolaHeapDump() {
		return "Heap dump";
	}

	public String consolaBajar() {
		return "Ir para o final do console";
	}

	public String consolaCompartirLogs() {
		return "Compartilhar registros";
	}

	public String consolaDetenerProceso() {
		return "Parar processo";
	}

	public String consolaAdvertenciaCrashHsErr() {
		return "Esta operação provocará deliberadamente um erro nativo fatal na JVM do jogo. O processo terminará imediatamente e qualquer progresso não salvo será perdido. O HotSpot tentará escrever um arquivo hs_err_pid no diretório de trabalho ou na pasta temporária. Continuar?";
	}

	public String consolaGenerarHeapDump() {
		return "Gerar heap dump";
	}

	public String consolaAbrirVisorHeapDump() {
		return "Abrir visualizador de heap dump";
	}

	public String consolaHeapDumpAccion() {
		return "Você pode criar um heap dump da JVM observada ou abrir o visualizador para importar um existente.";
	}

	public String consolaAdvertenciaHeapDump() {
		return "Um heap dump pode ser muito grande e pode pausar o jogo enquanto é escrito. Também pode conter informações sensíveis presentes na memória, incluindo nomes de usuário, caminhos, mensagens, endereços, chaves, senhas ou tokens de acesso. Salve e compartilhe o arquivo com cuidado.";
	}

	public String consolaHeapDumpSoloVivos() {
		return "Incluir somente objetos vivos e alcançáveis";
	}

	public String consolaGuardarHeapDump() {
		return "Salvar heap dump";
	}

	public String consolaHeapDumpSobrescribir(String ruta) {
		return "O arquivo já existe e o HotSpot não pode sobrescrevê-lo:\n" + ruta
				+ "\n\nExcluir antes de criar o novo heap dump?";
	}

	public String consolaHeapDumpAbrirDespues() {
		return "O heap dump terminou. Abrir agora no visualizador?";
	}

	public String consolaDiagnosticoJVM() {
		return "Diagnóstico de JVM";
	}

	public String heapVisorTitulo() {
		return "Visualizador de heap dump";
	}

	public String heapVisorDescripcion() {
		return "Importe um arquivo HPROF para ver quais classes, pacotes e mods ocupam mais memória superficial estimada. A análise rápida não calcula tamanho retido nem uma árvore de dominadores, mas permite localizar grandes consumidores sem carregar cada objeto do dump na memória.";
	}

	public String heapVisorAyudaArbol() {
		return "A aba de classes ordena os tipos por memória superficial estimada. A aba de mods e pacotes permite expandir vários níveis: JAR ou biblioteca, pacote e classe. As classes são relacionadas aos JARs da última pasta de mods quando a opção de identificação está ativada.";
	}

	public String heapVisorSeleccionarArchivo() {
		return "Selecionar heap dump HPROF";
	}

	public String heapVisorAnalisisEnCurso() {
		return "Já há uma análise de heap dump em andamento.";
	}

	public String heapVisorArchivoNoValido() {
		return "O arquivo selecionado não existe ou não pode ser lido.";
	}

	public String heapVisorAnalizando(String archivo) {
		return "Analisando " + archivo + "...";
	}

	public String heapVisorProgreso(int porcentaje, String detalle) {
		return "Analisando heap dump: " + porcentaje + "% — " + detalle;
	}

	public String heapVisorListo(String memoria, long objetos) {
		return "Pronto: " + memoria + " superficiais estimados em " + objetos + " objetos ou arrays.";
	}

	public String heapVisorCancelado() {
		return "Análise cancelada.";
	}

	public String heapVisorError() {
		return "A análise do heap dump falhou.";
	}

	public String heapVisorErrorDetalle(String detalle) {
		return "Não foi possível analisar o heap dump:\n" + detalle;
	}

	public String heapVisorRaiz() {
		return "Heap";
	}

	public String heapVisorSinMod() {
		return "Sem mod identificado";
	}

	public String heapVisorImportar() {
		return "Importar HPROF";
	}

	public String heapVisorCancelar() {
		return "Cancelar análise";
	}

	public String heapVisorExpandir() {
		return "Expandir até 4 níveis";
	}

	public String heapVisorContraer() {
		return "Recolher tudo";
	}

	public String heapVisorIdentificarMods() {
		return "Relacionar classes com JARs de mods";
	}

	public String heapVisorPestanaClases() {
		return "Classes";
	}

	public String heapVisorPestanaMods() {
		return "Mods e pacotes";
	}

	public String heapVisorColClase() {
		return "Classe";
	}

	public String heapVisorColMod() {
		return "Mod ou biblioteca";
	}

	public String heapVisorColInstancias() {
		return "Instâncias";
	}

	public String heapVisorColMemoria() {
		return "Bytes estimados";
	}

	public String heapVisorColPorcentaje() {
		return "Porcentagem";
	}

	public String heapVisorDetalleNodo(long instancias, String memoria) {
		return instancias + " instâncias — " + memoria;
	}

	public String heapVisorImagenAlternativa() {
		return "Seleção do Irã";
	}

	public String heapVisorColorTextoClaro() {
		return "Texto claro do visualizador de heap";
	}

	public String heapVisorColorVerde() {
		return "Verde do visualizador de heap";
	}

	public String heapVisorColorRojo() {
		return "Vermelho do visualizador de heap";
	}

	public String heapVisorColorTabla() {
		return "Fundo da tabela do visualizador de heap";
	}

	public String heapVisorColorSeleccion() {
		return "Seleção do visualizador de heap";
	}

	public String heapVisorColorBorde() {
		return "Borda do visualizador de heap";
	}

	public String heapVisorGrupoMinecraft() {
		return "Minecraft";
	}

	public String heapVisorGrupoForge() {
		return "Minecraft Forge";
	}

	public String heapVisorGrupoFabric() {
		return "Fabric";
	}

	public String heapVisorGrupoLwjgl() {
		return "LWJGL";
	}

	public String heapVisorGrupoJava() {
		return "Java";
	}

	public String heapVisorGrupoArreglos() {
		return "Arrays";
	}

	public String heapVisorClaseDesconocida() {
		return "Classe desconhecida";
	}

	public String heapVisorClaseId(String idHexadecimal) {
		return "Classe 0x" + idHexadecimal;
	}

	public String heapVisorTipoPrimitivoDesconocido() {
		return "Primitivo desconhecido";
	}

	public String consolaCancelar() {
		return "Cancelar";
	}

	public String bittorrentActualizar() {
		return "Atualizar";
	}

	public String bittorrentArchivoCompartirDebeSerZip() {
		return "O BitTorrent suporta apenas o arquivo ZIP exportado pela função de compartilhar instância.";
	}

	public String bittorrentArchivoCompartirNoValido() {
		return "O arquivo que se tentou compartilhar não existe ou não pode ser lido.";
	}

	public String bittorrentArchivoTorrent() {
		return "Arquivo .torrent";
	}

	public String bittorrentArchivoTorrentSalida() {
		return "Salvar .torrent como";
	}

	public String bittorrentColDescargado() {
		return "Baixado";
	}

	public String bittorrentColEstado() {
		return "Status";
	}

	public String bittorrentColNombre() {
		return "Nome";
	}

	public String bittorrentColPares() {
		return "Pares";
	}

	public String bittorrentColProgreso() {
		return "Progresso";
	}

	public String bittorrentColSubido() {
		return "Enviado";
	}

	public String bittorrentColTipo() {
		return "Tipo";
	}

	public String bittorrentColorAcento() {
		return "Destaque do cliente BitTorrent";
	}

	public String bittorrentColorAcentoSecundario() {
		return "Destaque secundário do cliente BitTorrent";
	}

	public String bittorrentColorBorde() {
		return "Borda do cliente BitTorrent";
	}

	public String bittorrentColorFondo() {
		return "Fundo do cliente BitTorrent";
	}

	public String bittorrentColorPanel() {
		return "Painel do cliente BitTorrent";
	}

	public String bittorrentColorPanelClaro() {
		return "Painel claro do cliente BitTorrent";
	}

	public String bittorrentColorSeleccion() {
		return "Seleção do cliente BitTorrent";
	}

	public String bittorrentColorTexto() {
		return "Texto claro do cliente BitTorrent";
	}

	public String bittorrentColorTextoOscuro() {
		return "Texto escuro do cliente BitTorrent";
	}

	public String bittorrentComentarioTorrent() {
		return "Arquivo compartilhado para diagnóstico e suporte técnico via CrashDetector.";
	}

	public String bittorrentConfiguracionGuardada() {
		return "A configuração do BitTorrent foi salva. As alterações de porta, DHT, PEX e descoberta local serão aplicadas a um novo runtime após reiniciar o aplicativo.";
	}

	public String bittorrentConfirmarPrivacidad() {
		return "Entendo o aviso de privacidade e autorizo esta transferência P2P.";
	}

	public String bittorrentCopiarMagnet() {
		return "Copiar magnet";
	}

	public String bittorrentCrearCompartir() {
		return "Criar .torrent e começar a compartilhar";
	}

	public String bittorrentDebeAceptarPrivacidad() {
		return "Você deve ler e aceitar o aviso de privacidade antes de iniciar uma transferência BitTorrent.";
	}

	public String bittorrentDestino() {
		return "Pasta de download";
	}

	public String bittorrentDestinoNoValido() {
		return "Selecione uma pasta de download válida e gravável.";
	}

	public String bittorrentDetenerSeleccionada() {
		return "Parar transferência selecionada";
	}

	public String bittorrentElegirDestino() {
		return "Selecionar pasta de download";
	}

	public String bittorrentElegirOrigen() {
		return "Selecionar arquivo ou pasta para compartilhar";
	}

	public String bittorrentElegirTorrent() {
		return "Selecionar arquivo .torrent";
	}

	public String bittorrentErrorCrearComparticion() {
		return "Não foi possível criar ou iniciar o compartilhamento BitTorrent.";
	}

	public String bittorrentErrorDetalle(String detalle) {
		return "Não foi possível concluir a operação BitTorrent:\n" + detalle;
	}

	public String bittorrentEstadoCompartiendo() {
		return "Compartilhando";
	}

	public String bittorrentEstadoDescargando() {
		return "Baixando";
	}

	public String bittorrentEstadoDetenido() {
		return "Parado";
	}

	public String bittorrentEstadoError() {
		return "Erro";
	}

	public String bittorrentEstadoIniciando() {
		return "Iniciando";
	}

	public String bittorrentEtiquetaTipo() {
		return "BitTorrent";
	}

	public String bittorrentExaminar() {
		return "Navegar...";
	}

	public String bittorrentFaltaTorrentOMagnet() {
		return "Cole um magnet ou selecione um arquivo .torrent.";
	}

	public String bittorrentGuardarConfiguracion() {
		return "Salvar trackers e opções";
	}

	public String bittorrentGuardarTorrent() {
		return "Salvar arquivo .torrent";
	}

	public String bittorrentHilosHash() {
		return "Threads de verificação";
	}

	public String bittorrentImagenAlternativa() {
		return "Holostars English";
	}

	public String bittorrentIniciarDescarga() {
		return "Iniciar download";
	}

	public String bittorrentMagnet() {
		return "Magnet";
	}

	public String bittorrentMagnetCopiado() {
		return "O magnet foi copiado para a área de transferência.";
	}

	public String bittorrentMagnetNoValido() {
		return "O magnet não é válido ou não contém um info-hash BitTorrent.";
	}

	public String bittorrentOrigen() {
		return "Arquivo ou pasta de origem";
	}

	public String bittorrentOrigenNoValido() {
		return "Selecione um arquivo ou uma pasta de origem válida.";
	}

	public String bittorrentOrigenVacio() {
		return "O arquivo ou a pasta selecionada não contém dados para compartilhar.";
	}

	public String bittorrentPestanaAbrir() {
		return "Abrir .torrent ou magnet";
	}

	public String bittorrentPestanaConfiguracion() {
		return "Privacidade e trackers";
	}

	public String bittorrentPestanaCrear() {
		return "Criar e compartilhar";
	}

	public String bittorrentPestanaTransferencias() {
		return "Transferências";
	}

	public String bittorrentPrivacidadAdvertencia() {
		return "AVISO DE PRIVACIDADE: O BitTorrent é uma rede peer-to-peer e não um upload privado de ponta a ponta. Seu endereço IP público é visível para os trackers configurados e para os pares que participam da transferência. Os nomes de arquivos e pastas, tamanhos e estrutura do .torrent podem ser visíveis para qualquer pessoa que receba o .torrent ou o magnet. Esta versão sem dependências usa apenas os trackers que você configurar; não ativa DHT, PEX nem descoberta local. Revise o conteúdo antes de compartilhar e exclua tokens de acesso, senhas, cookies, chaves, sessões, dados pessoais e logs sensíveis. Compartilhe o magnet ou .torrent apenas com o suporte autorizado e mantenha o aplicativo aberto enquanto for o único seeder.";
	}

	public String bittorrentPrivacidadTitulo() {
		return "Privacidade do BitTorrent";
	}

	public String bittorrentPuerto() {
		return "Porta BitTorrent";
	}

	public String bittorrentSeguirCompartiendo() {
		return "Continuar compartilhando após concluir o download";
	}

	public String bittorrentSobrescribirTorrent(String ruta) {
		return "O arquivo .torrent já existe:\n" + ruta + "\n\nSobrescrevê-lo?";
	}

	public String bittorrentTipoDescarga() {
		return "Download";
	}

	public String bittorrentTipoSemilla() {
		return "Seed";
	}

	public String bittorrentTitulo() {
		return "Cliente BitTorrent — Holostars EN";
	}

	public String bittorrentTorrentCreado(String ruta) {
		return "O arquivo .torrent foi criado e o seeding começou:\n" + ruta
				+ "\n\nMantenha o CrashDetector aberto até que o suporte termine de baixar.";
	}

	public String bittorrentTorrentNoValido() {
		return "O arquivo .torrent não contém bencode válido.";
	}

	public String bittorrentTorrentSinInfo() {
		return "O arquivo .torrent não contém o dicionário info necessário.";
	}

	public String bittorrentTrackerNoValido(String tracker) {
		return "Tracker inválido: " + tracker + "\nApenas URLs http, https ou udp são aceitas.";
	}

	public String bittorrentTrackers() {
		return "Trackers, um por linha";
	}

	public String bittorrentTrackersConfig() {
		return "Trackers BitTorrent personalizados";
	}

	public String bittorrentTransferenciaIniciada() {
		return "A transferência BitTorrent foi iniciada.";
	}

	public String bittorrentUsarDht() {
		return "Usar DHT e roteadores públicos para encontrar pares";
	}

	public String bittorrentUsarLsd() {
		return "Usar descoberta local de pares na rede LAN";
	}

	public String bittorrentUsarPex() {
		return "Permitir troca de pares entre clientes";
	}

	public String bittorrentSinTrackersNiDht() {
		return "Configure pelo menos um tracker HTTP, HTTPS ou UDP antes de criar ou abrir um compartilhamento BitTorrent baseado em magnet.";
	}

	public String bittorrentNombreTorrentPorDefecto() {
		return "torrent";
	}

	public String bittorrentNombreArchivoPorDefecto() {
		return "arquivo";
	}

	@Override
	public String gitAvanzadoTipo() {
		return "Cliente Git avançado";
	}

	@Override
	public String jgitAbrirClienteAvanzado() {
		return "Abrir cliente Git avançado";
	}

	@Override
	public String gitAvanzadoTitulo() {
		return "Cliente Git avançado — Wendy Mizumi: Lost Media";
	}

	@Override
	public String gitAvanzadoSerieLostMedia() {
		return "Wendy Mizumi — Lost Media / arquivo do repositório atual";
	}

	@Override
	public String gitAvanzadoRepositorio() {
		return "Repositório";
	}

	@Override
	public String gitAvanzadoRama() {
		return "Branch";
	}

	@Override
	public String gitAvanzadoActualizar() {
		return "Atualizar";
	}

	@Override
	public String gitAvanzadoFetch() {
		return "Buscar";
	}

	@Override
	public String gitAvanzadoPull() {
		return "Puxar";
	}

	@Override
	public String gitAvanzadoPush() {
		return "Enviar";
	}

	@Override
	public String gitAvanzadoNuevaRama() {
		return "Nova branch";
	}

	@Override
	public String gitAvanzadoHistorial() {
		return "Histórico de commits";
	}

	@Override
	public String gitAvanzadoNoPreparados() {
		return "Alterações não preparadas";
	}

	@Override
	public String gitAvanzadoPreparados() {
		return "Alterações preparadas";
	}

	@Override
	public String gitAvanzadoPrepararSeleccion() {
		return "Preparar seleção";
	}

	@Override
	public String gitAvanzadoPrepararTodo() {
		return "Preparar tudo";
	}

	@Override
	public String gitAvanzadoQuitarSeleccion() {
		return "Remover seleção do stage";
	}

	@Override
	public String gitAvanzadoQuitarTodo() {
		return "Remover tudo do stage";
	}

	@Override
	public String gitAvanzadoVerDiff() {
		return "Ver diferenças";
	}

	@Override
	public String gitAvanzadoVerBlame() {
		return "Ver blame";
	}

	@Override
	public String gitAvanzadoMensajeCommit() {
		return "Mensagem do commit";
	}

	@Override
	public String gitAvanzadoCommit() {
		return "Criar commit";
	}

	@Override
	public String gitAvanzadoDiff() {
		return "Diferenças";
	}

	@Override
	public String gitAvanzadoBlame() {
		return "Blame";
	}

	@Override
	public String gitAvanzadoActividad() {
		return "Atividade";
	}

	@Override
	public String gitAvanzadoActualizando() {
		return "Atualizando o repositório atual...";
	}

	@Override
	public String gitAvanzadoJGitNoDisponible() {
		return "O JGit não está disponível. Instale as dependências pela interface Git normal e reinicie o aplicativo.";
	}

	@Override
	public String gitAvanzadoRepositorioRequerido() {
		return "O cliente avançado só pode ser aberto após criar o repositório da instância atual pela interface Git normal.";
	}

	@Override
	public String gitAvanzadoEstadoResumen(int noPreparados, int preparados, int commits) {
		return "Não preparadas: " + noPreparados + " | Preparadas: " + preparados + " | Commits exibidos: " + commits;
	}

	@Override
	public String gitAvanzadoMensajeRequerido() {
		return "Digite uma mensagem para o commit.";
	}

	@Override
	public String gitAvanzadoNombreNuevaRama() {
		return "Nome da nova branch:";
	}

	@Override
	public String gitAvanzadoConfirmarCambioRama(String rama) {
		return "Mudar para a branch '" + rama
				+ "'? As alterações locais precisam ser compatíveis com a mudança de branch.";
	}

	@Override
	public String gitAvanzadoErrorOperacion() {
		return "Não foi possível concluir a operação Git. Verifique a aba Atividade e o log do CrashDetector.";
	}

	@Override
	public String gitAvanzadoOperacionCompletada() {
		return "Operação concluída.";
	}

	@Override
	public String gitAvanzadoOperacionFallida() {
		return "A operação falhou.";
	}

	@Override
	public String gitAvanzadoActividadActualizado() {
		return "Status e histórico atualizados.";
	}

	@Override
	public String gitAvanzadoActividadFetch() {
		return "Buscando referências do repositório remoto...";
	}

	@Override
	public String gitAvanzadoActividadPull() {
		return "Baixando e integrando alterações...";
	}

	@Override
	public String gitAvanzadoActividadPush() {
		return "Enviando commits ao repositório remoto...";
	}

	@Override
	public String gitAvanzadoActividadPreparar() {
		return "Preparando os arquivos selecionados...";
	}

	@Override
	public String gitAvanzadoActividadPrepararTodo() {
		return "Preparando todas as alterações...";
	}

	@Override
	public String gitAvanzadoActividadQuitarPreparacion() {
		return "Removendo os arquivos selecionados do stage...";
	}

	@Override
	public String gitAvanzadoActividadQuitarTodo() {
		return "Limpando a área de stage...";
	}

	@Override
	public String gitAvanzadoActividadCommit() {
		return "Criando commit...";
	}

	@Override
	public String gitAvanzadoActividadCrearRama(String rama) {
		return "Criando e mudando para a branch '" + rama + "'...";
	}

	@Override
	public String gitAvanzadoActividadCambiarRama(String rama) {
		return "Mudando para a branch '" + rama + "'...";
	}

	@Override
	public String gitAvanzadoColEstado() {
		return "Status";
	}

	@Override
	public String gitAvanzadoColRuta() {
		return "Caminho";
	}

	@Override
	public String gitAvanzadoColHash() {
		return "Hash";
	}

	@Override
	public String gitAvanzadoColFecha() {
		return "Data";
	}

	@Override
	public String gitAvanzadoColAutor() {
		return "Autor";
	}

	@Override
	public String gitAvanzadoColMensaje() {
		return "Mensagem";
	}

	@Override
	public String gitAvanzadoEstadoAgregado() {
		return "Adicionado";
	}

	@Override
	public String gitAvanzadoEstadoModificado() {
		return "Modificado";
	}

	@Override
	public String gitAvanzadoEstadoEliminado() {
		return "Excluído";
	}

	@Override
	public String gitAvanzadoEstadoNoRastreado() {
		return "Não rastreado";
	}

	@Override
	public String gitAvanzadoEstadoConflicto() {
		return "Conflito";
	}

	@Override
	public String gitAvanzadoEstadoRenombrado() {
		return "Renomeado";
	}

	@Override
	public String gitAvanzadoWendyImagenAlternativa() {
		return "Wendy Mizumi — Lost Media";
	}

	@Override
	public String gitAvanzadoColorFondo() {
		return "Git avançado — fundo Lost Media";
	}

	@Override
	public String gitAvanzadoColorPanel() {
		return "Git avançado — painel";
	}

	@Override
	public String gitAvanzadoColorPanelSecundario() {
		return "Git avançado — painel secundário";
	}

	@Override
	public String gitAvanzadoColorTexto() {
		return "Git avançado — texto";
	}

	@Override
	public String gitAvanzadoColorTextoSuave() {
		return "Git avançado — texto suave";
	}

	@Override
	public String gitAvanzadoColorAzul() {
		return "Git avançado — azul de arquivo";
	}

	@Override
	public String gitAvanzadoColorRosa() {
		return "Git avançado — rosa de fita";
	}

	@Override
	public String gitAvanzadoColorBorde() {
		return "Git avançado — borda";
	}

	@Override
	public String gitAvanzadoColorTabla() {
		return "Git avançado — tabela";
	}

	@Override
	public String gitAvanzadoColorSeleccion() {
		return "Git avançado — seleção";
	}

	@Override
	public String gitAvanzadoColorDiff() {
		return "Git avançado — fundo das diferenças";
	}

	@Override
	public String gitAvanzadoColorBoton() {
		return "Git avançado — botão";
	}

	@Override
	public String transferidorClasesTitulo() {
		return "Transferidor de classes — Eon of Stars";
	}

	@Override
	public String transferidorClasesDescripcion() {
		return "Digite o nome de uma classe carregada no processo observado usando pontos ou barras. O CrashDetector solicitará os bytes atuais à JVM, e o Buscador os usará antes dos bytes do JAR. Essas cópias existem apenas na memória e são removidas automaticamente quando o processo muda.";
	}

	@Override
	public String transferidorClasesNombreClase() {
		return "Nome da classe";
	}

	@Override
	public String transferidorClasesTransferir() {
		return "Transferir classe";
	}

	@Override
	public String transferidorClasesLimpiar() {
		return "Limpar classes transferidas";
	}

	@Override
	public String transferidorClasesSolicitando(String nombreClase) {
		return "Solicitando " + nombreClase + " à JVM observada...";
	}

	@Override
	public String transferidorClasesExito(String nombreClase, int bytes) {
		return "Classe transferida: " + nombreClase + " (" + bytes + " bytes).";
	}

	@Override
	public String transferidorClasesError(String detalle) {
		return "Não foi possível transferir a classe: " + detalle;
	}

	@Override
	public String consolaAbrirTransferidorClases() {
		return "Abrir transferidor de classes";
	}

	@Override
	public String generadorParchesTitulo() {
		return "Gerador de patches — JKT48V";
	}

	@Override
	public String generadorParchesBotonSidebar() {
		return "Gerador de patches";
	}

	@Override
	public String generadorParchesDescripcion() {
		return "Cria um projeto Java para uma extensão do CrashDetector, permite que uma IA edite o patch por MCP e compila o JAR com o classpath atual.";
	}

	@Override
	public String generadorParchesDirectorio() {
		return "Pasta do projeto";
	}

	@Override
	public String generadorParchesNombre() {
		return "Nome do projeto";
	}

	@Override
	public String generadorParchesPaquete() {
		return "Pacote base";
	}

	@Override
	public String generadorParchesClaseObjetivo() {
		return "Classe alvo";
	}

	@Override
	public String generadorParchesJdk() {
		return "Caminho do JDK";
	}

	@Override
	public String generadorParchesSeleccionar() {
		return "Selecionar…";
	}

	@Override
	public String generadorParchesDescargarRedHat() {
		return "Baixar Red Hat JDK";
	}

	@Override
	public String generadorParchesDescargarTribble() {
		return "Baixar Tribble/Tribblix JDK";
	}

	@Override
	public String generadorParchesCrear() {
		return "Criar projeto";
	}

	@Override
	public String generadorParchesCompilar() {
		return "Compilar JAR";
	}

	@Override
	public String generadorParchesAbrirCarpeta() {
		return "Abrir pasta";
	}

	@Override
	public String generadorParchesListo() {
		return "Pronto.";
	}

	@Override
	public String generadorParchesCreando() {
		return "Criando o projeto…";
	}

	@Override
	public String generadorParchesCompilando() {
		return "Compilando o projeto…";
	}

	@Override
	public String generadorParchesCreado(String ruta) {
		return "Projeto criado em: " + ruta;
	}

	@Override
	public String generadorParchesCompilado(String ruta) {
		return "JAR compilado em: " + ruta;
	}

	@Override
	public String generadorParchesError(String detalle) {
		return "Erro: " + detalle;
	}

	@Override
	public String generadorParchesJdkInvalido() {
		return "O caminho selecionado não contém um JDK válido com javac.";
	}

	@Override
	public String generadorParchesMcpInstruccion() {
		return "Depois de criar o projeto, vá para AI > MCP e inicie o servidor MCP para que a IA possa ler, editar e compilar o patch.";
	}

	@Override
	public String generadorParchesSeleccionarDirectorioTitulo() {
		return "Selecionar pasta do projeto";
	}

	@Override
	public String generadorParchesSeleccionarJdkTitulo() {
		return "Selecionar JDK";
	}

	@Override
	public String generadorParchesProyectoExiste() {
		return "A pasta já é um projeto de patch. Atualizar os arquivos do modelo?";
	}

	@Override
	public String generadorParchesDescargaAbierta() {
		return "A página de download do JDK foi aberta.";
	}

	public String lectorCorreoTipo() {
		return "Leitor de e-mail";
	}

	public String correoTitulo() {
		return "Netscape Mail Reader";
	}

	public String correoAgregarCuenta() {
		return "Adicionar conta";
	}

	public String correoEditarCuenta() {
		return "Editar conta";
	}

	public String correoEliminarCuenta() {
		return "Excluir conta";
	}

	public String correoActualizar() {
		return "Atualizar";
	}

	public String correoActualizarTodas() {
		return "Atualizar todas";
	}

	public String correoCerrar() {
		return "Fechar e bloquear";
	}

	public String correoDescargarDependencias() {
		return "Baixar dependências de e-mail";
	}

	public String correoEstadoDependenciasCargadas(String diagnostico) {
		return "Dependências de e-mail detectadas [" + diagnostico + "]";
	}

	public String correoEstadoDependenciasNoCargadas(String diagnostico) {
		return "Dependências de e-mail não carregadas [" + diagnostico
				+ "]. Baixe-as e reinicie o CrashDetector se continuarem sem aparecer.";
	}

	public String correoDependenciasDescargadasReiniciar() {
		return "Dependências de e-mail baixadas. Se ainda não aparecerem carregadas, reinicie o CrashDetector.";
	}

	public String correoErrorDescargandoDependencias(String error) {
		return "Não foi possível baixar as dependências de e-mail: " + error;
	}

	public String correoBuscar() {
		return "Buscar:";
	}

	public String correoBuscarAyuda() {
		return "Busca no remetente, destinatários, assunto e conteúdo local criptografado.";
	}

	public String correoCuentas() {
		return "Contas";
	}

	public String correoCuentaServidor(String usuario, String servidor) {
		return usuario + " @ " + servidor;
	}

	public String correoMensajes() {
		return "Mensagens";
	}

	public String correoContenido() {
		return "Conteúdo de texto";
	}

	public String correoCitas() {
		return "Lei de Zawinski";
	}

	public String correoDe() {
		return "De:";
	}

	public String correoPara() {
		return "Para:";
	}

	public String correoAsunto() {
		return "Assunto:";
	}

	public String correoFecha() {
		return "Data:";
	}

	public String correoColumnaEstado() {
		return "Status";
	}

	public String correoColumnaDe() {
		return "De";
	}

	public String correoColumnaAsunto() {
		return "Assunto";
	}

	public String correoColumnaFecha() {
		return "Data";
	}

	public String correoLeido() {
		return "Lido";
	}

	public String correoNoLeido() {
		return "Novo";
	}

	public String correoSeleccioneMensaje() {
		return "Selecione uma mensagem para lê-la.";
	}

	public String correoEstadoListo() {
		return "Cofre desbloqueado. Pronto.";
	}

	public String correoSinCuentas() {
		return "Não há contas configuradas.";
	}

	public String correoConectando(String cuenta) {
		return "Conectando com segurança a " + cuenta + "…";
	}

	public String correoMensajesActualizados(int cantidad) {
		return "Atualização concluída: " + cantidad + " mensagens lidas do servidor.";
	}

	public String correoCuentaGuardada() {
		return "Conta e cache salvos no cofre criptografado.";
	}

	public String correoAdvertenciaPrivacidad() {
		return "Aviso de privacidade e segurança: o e-mail pode conter dados pessoais, segredos, links maliciosos e conteúdo de rastreamento. Este leitor não carrega HTML remoto e criptografa o cache e as credenciais, mas as mensagens e senhas existem descriptografadas na memória enquanto o cofre está aberto. Use uma senha de cofre única e, quando o provedor permitir, uma senha de aplicativo em vez da sua senha principal. Esta implementação inicial não realiza o fluxo interativo do OAuth. Backups, swap, dumps de memória ou uma máquina comprometida ainda podem expor dados.";
	}

	public String correoCitaUno() {
		return "Every program attempts to expand until it can read mail. Those programs which cannot so expand are replaced by ones which can. -jwz";
	}

	public String correoCitaDos() {
		return "My point was not about copycats, it was about platformization. Apps that you \"live in\" all day have pressure to become everything and do everything. An app for editing text becomes an IDE, then an OS. An app for displaying hypertext documents becomes a mail reader, then an OS.-jwz";
	}

	public String correoClaveBoveda() {
		return "Senha do cofre:";
	}

	public String correoConfirmarClave() {
		return "Confirmar senha:";
	}

	public String correoCrearBovedaTitulo() {
		return "Criar cofre de e-mail criptografado";
	}

	public String correoDesbloquearBovedaTitulo() {
		return "Desbloquear cofre de e-mail";
	}

	public String correoClaveCorta() {
		return "A senha do cofre deve ter pelo menos 12 caracteres.";
	}

	public String correoClavesNoCoinciden() {
		return "As senhas do cofre não coincidem.";
	}

	public String correoClaveBovedaIncorrecta() {
		return "A senha do cofre está incorreta ou o arquivo foi alterado.";
	}

	public String correoNombreCuenta() {
		return "Nome da conta:";
	}

	public String correoServidorImap() {
		return "Servidor IMAP:";
	}

	public String correoPuerto() {
		return "Porta IMAPS:";
	}

	public String correoUsuario() {
		return "Usuário ou endereço:";
	}

	public String correoSecreto() {
		return "Senha de aplicativo:";
	}

	public String correoSecretoAyuda() {
		return "Em uma conta existente, deixe este campo vazio para manter o segredo criptografado atual.";
	}

	public String correoCarpeta() {
		return "Pasta IMAP:";
	}

	public String correoCarpetaPredeterminada() {
		return "INBOX";
	}

	public String correoCuentaInvalida() {
		return "A conta não é válida. Preencha nome, servidor, porta, usuário, segredo e pasta.";
	}

	public String correoPuertoInvalido() {
		return "A porta IMAPS deve ser um número entre 1 e 65535.";
	}

	public String correoConfirmarEliminar(String cuenta) {
		return "Excluir a conta \"" + cuenta + "\" e todas as suas mensagens locais criptografadas?";
	}

	public String correoErrorTitulo() {
		return "Erro do leitor de e-mail";
	}

	public String correoErrorConexion() {
		return "Não foi possível ler o e-mail via IMAPS. Verifique o servidor, porta, usuário, senha de aplicativo e permissões IMAP.";
	}

	public String correoErrorBoveda() {
		return "Não foi possível abrir ou salvar o cofre de e-mail criptografado.";
	}

	public String correoColorFondo() {
		return "E-mail: cor de fundo";
	}

	public String correoColorTexto() {
		return "E-mail: cor do texto";
	}

	public String correoColorCabecera() {
		return "E-mail: cor do cabeçalho";
	}

	public String correoColorTextoCabecera() {
		return "E-mail: texto do cabeçalho";
	}

	public String correoColorBarra() {
		return "E-mail: cor da barra";
	}

	public String correoColorBoton() {
		return "E-mail: cor do botão";
	}

	public String correoColorCaja() {
		return "E-mail: cor das caixas";
	}

	public String correoColorSeleccion() {
		return "E-mail: cor de seleção";
	}

	public String correoColorTextoSeleccion() {
		return "E-mail: texto selecionado";
	}

	public String correoColorAviso() {
		return "E-mail: fundo do aviso";
	}

	public String correoColorTextoAviso() {
		return "E-mail: texto do aviso";
	}

	public String correoColorBordeClaro() {
		return "E-mail: borda clara";
	}

	public String correoColorBordeOscuro() {
		return "E-mail: borda escura";
	}

	public String correoColorCitas() {
		return "E-mail: fundo das citações";
	}

	// MÉTODOS AGREGADOS POR patch_idiomas_seguridad_cpu.py
	// Todas las cadenas visibles se resuelven mediante TraduccionesSeguridadCPU.

	@Override
	public String nombreVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("pt", "check_meltdown");
	}

	@Override
	public String nombreVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("pt", "check_spectre");
	}

	@Override
	public String desactivarVerificacionMeltdown() {
		return TraduccionesSeguridadCPU.texto("pt", "disable_meltdown");
	}

	@Override
	public String desactivarVerificacionSpectre() {
		return TraduccionesSeguridadCPU.texto("pt", "disable_spectre");
	}

	@Override
	public String abrirDocumentacionOficialSeguridadCPU() {
		return TraduccionesSeguridadCPU.texto("pt", "open_docs");
	}

	@Override
	public String errorComprobacionSeguridadCPU(String verificacion, String detalle) {
		return TraduccionesSeguridadCPU.texto("pt", "check_error", verificacion, detalle);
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
		return TraduccionesSeguridadCPU.texto("pt", "title_protection", vulnerabilidad);
	}

	@Override
	public String etiquetaSeguridadCpuCPU() {
		return TraduccionesSeguridadCPU.texto("pt", "label_cpu");
	}

	@Override
	public String etiquetaSeguridadCpuFabricante() {
		return TraduccionesSeguridadCPU.texto("pt", "label_vendor");
	}

	@Override
	public String etiquetaSeguridadCpuArquitectura() {
		return TraduccionesSeguridadCPU.texto("pt", "label_arch");
	}

	@Override
	public String etiquetaSeguridadCpuSistemaOperativo() {
		return TraduccionesSeguridadCPU.texto("pt", "label_os");
	}

	@Override
	public String etiquetaSeguridadCpuAfectado() {
		return TraduccionesSeguridadCPU.texto("pt", "label_affected");
	}

	@Override
	public String etiquetaSeguridadCpuEstadoGeneral() {
		return TraduccionesSeguridadCPU.texto("pt", "label_overall");
	}

	@Override
	public String etiquetaSeguridadCpuMitigacionSO() {
		return TraduccionesSeguridadCPU.texto("pt", "label_os_mitigation");
	}

	@Override
	public String etiquetaSeguridadCpuMicrocodigoFirmware() {
		return TraduccionesSeguridadCPU.texto("pt", "label_microcode");
	}

	@Override
	public String etiquetaSeguridadCpuRevisionDetectada() {
		return TraduccionesSeguridadCPU.texto("pt", "label_revision");
	}

	@Override
	public String etiquetaSeguridadCpuNota() {
		return TraduccionesSeguridadCPU.texto("pt", "label_note");
	}

	@Override
	public String etiquetaSeguridadCpuEvidencia() {
		return TraduccionesSeguridadCPU.texto("pt", "label_evidence");
	}

	@Override
	public String etiquetaSeguridadCpuAccionRecomendada() {
		return TraduccionesSeguridadCPU.texto("pt", "label_action");
	}

	@Override
	public String estadoAfectacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoAfectacion("pt", estado);
	}

	@Override
	public String estadoMitigacionSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoMitigacion("pt", estado);
	}

	@Override
	public String estadoComponenteSeguridadCPU(String estado) {
		return TraduccionesSeguridadCPU.estadoComponente("pt", estado);
	}

	@Override
	public String notaSeguridadCpuRegistroRemoto() {
		return TraduccionesSeguridadCPU.texto("pt", "remote_note");
	}

	@Override
	public String mensajeSeguridadCPU(String clave, String... argumentos) {
		return TraduccionesSeguridadCPU.mensaje("pt", clave, argumentos);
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
		return "<p><b>Foi detectado o Windows 10 versão 1903 com a atualização KB4515384 e sem a correção conhecida. A KB4515384 pode fazer com que o áudio de alguns jogos fique mais baixo, diferente ou com canais ausentes. A Microsoft corrigiu esse problema na KB4517211. Instale uma atualização cumulativa mais recente do Windows antes de alterar mods ou drivers de áudio.</b></p>";
	}

	// IDIOMA_GUI_SIEMPRE_ENCIMA_INICIO
	@Override
	public String guiPrincipalSiempreEncima() {
		return "Manter a janela principal sempre no topo";
	}
	// IDIOMA_GUI_SIEMPRE_ENCIMA_FIN

	// CD_BINARY_SEARCH_TRANSLATIONS

	@Override
	public String busquedaBinariaModsBotonLateral() {
		return "Busca binária de mods";
	}

	@Override
	public String busquedaBinariaModsTitulo() {
		return "Busca binária de mods — Anya Nyabyss";
	}

	@Override
	public String busquedaBinariaModsDescripcion() {
		return "Desativa temporariamente aproximadamente metade dos mods, reinicia o jogo com o CDLauncher e reduz o conjunto de suspeitos conforme o resultado de cada teste.";
	}

	@Override
	public String busquedaBinariaModsAdvertenciaVariosMods() {
		return "Importante: esta busca pressupõe que um único mod causa o problema. Ela não é confiável quando dois ou mais mods causam o problema separadamente ou quando a falha depende da interação entre vários mods.";
	}

	@Override
	public String busquedaBinariaModsProteccionDependencias() {
		return "Proteção de dependências: se uma dependência for desativada, seus dependentes também serão desativados. Nenhum mod que permanecer ativo perderá uma dependência detectada.";
	}

	@Override
	public String busquedaBinariaModsIniciar() {
		return "Iniciar busca";
	}

	@Override
	public String busquedaBinariaModsProblemaPersiste() {
		return "O problema persiste";
	}

	@Override
	public String busquedaBinariaModsProblemaDesaparecio() {
		return "O problema desapareceu";
	}

	@Override
	public String busquedaBinariaModsRestaurar() {
		return "Restaurar todos os mods";
	}

	@Override
	public String busquedaBinariaModsCandidatos() {
		return "Mods candidatos";
	}

	@Override
	public String busquedaBinariaModsDesactivados() {
		return "Mods desativados neste teste";
	}

	@Override
	public String busquedaBinariaModsHistorial() {
		return "Histórico de testes";
	}

	@Override
	public String busquedaBinariaModsEstado(String clave, int ronda, int candidatos, int desactivados, String detalle) {
		if (clave == null)
			return detalle == null ? "" : detalle;
		switch (clave) {
		case "sin_sesion":
			return "Nenhuma busca está ativa.";
		case "recuperacion":
			return "Existe uma sessão interrompida. Restaure os mods antes de continuar.";
		case "escaneando":
			return "Analisando mods e dependências…";
		case "juego_activo":
			return "Já existe um jogo reiniciado em execução.";
		case "restaurando":
			return "Restaurando os mods…";
		case "preparando":
			return "Preparando a rodada " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "lanzando":
			return "Reiniciando o jogo para a rodada " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "juego":
			return "Jogo em execução na rodada " + ronda + " (" + candidatos + " / " + desactivados + ")";
		case "esperando":
			return "O jogo terminou. Informe se o problema persistiu ou desapareceu.";
		case "ronda_persiste":
			return "Rodada marcada: o problema persiste.";
		case "ronda_desaparece":
			return "Rodada marcada: o problema desapareceu.";
		case "restaurado":
			return "Todos os mods foram restaurados.";
		case "sin_mods":
			return "São necessários pelo menos dois mods ativos.";
		case "sin_division":
			return "O conjunto restante não pode ser dividido sem quebrar dependências detectadas.";
		case "inconsistente":
			return "Os resultados são inconsistentes. Isso geralmente indica várias causas ou uma interação entre mods.";
		default:
			return detalle == null ? "" : detalle;
		}
	}

	@Override
	public String busquedaBinariaModsConfirmacion() {
		return "A ferramenta renomeará temporariamente arquivos de mods e reiniciará o jogo. Um manifesto de recuperação será criado. Continuar?";
	}

	@Override
	public String busquedaBinariaModsResultadoUnico(String mod) {
		return "Mod suspeito isolado: " + mod;
	}

	@Override
	public String busquedaBinariaModsResultadoGrupo(String mods) {
		return "Não foi possível separar este grupo de dependências: " + mods;
	}

	@Override
	public String busquedaBinariaModsError(String detalle) {
		return "Erro na busca binária: " + detalle;
	}

	@Override
	public String busquedaBinariaModsColor(String clave) {
		if (clave == null)
			return "";
		switch (clave) {
		case "fondo":
			return "Cor de fundo";
		case "panel":
			return "Cor dos painéis";
		case "texto":
			return "Cor do texto";
		case "acento":
			return "Cor de destaque";
		case "advertencia":
			return "Cor de aviso";
		case "exito":
			return "Cor de sucesso";
		case "borde":
			return "Cor das bordas";
		case "seleccion":
			return "Cor de seleção";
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
		return "Esta interface ajuda a encontrar mods que provavelmente são apenas do cliente para removê-los de um pacote de servidor.";
	}

	@Override
	public String universalatorAdvertenciaSoloCliente() {
		return "A análise é apenas orientativa. Revise o resultado antes de remover um mod.";
	}

	@Override
	public String universalatorMetodoUniversalator() {
		return "Usar o Universalator para encontrar mods do cliente para remover";
	}

	@Override
	public String universalatorMetodoMetadatosLocales() {
		return "Examinar os metadados locais dos arquivos de mod";
	}

	@Override
	public String universalatorMetodoMetadatosRemotos() {
		return "Examinar os metadados de arquivos do Modrinth e CurseForge";
	}

	@Override
	public String universalatorNoImplementado() {
		return "ainda não implementado";
	}

	@Override
	public String universalatorMetodosTitulo() {
		return "Métodos de pesquisa";
	}

	@Override
	public String universalatorEscanear() {
		return "Examinar mods do cliente";
	}

	@Override
	public String universalatorActualizar() {
		return "Atualizar visualização";
	}

	@Override
	public String universalatorEstadoListo() {
		return "Pronto.";
	}

	@Override
	public String universalatorEstadoEscaneando() {
		return "Examinando mods... aguarde.";
	}

	@Override
	public String universalatorResultadoTitulo() {
		return "Prováveis mods do cliente";
	}

	@Override
	public String universalatorReporteTitulo() {
		return "Relatório";
	}

	@Override
	public String universalatorSinResultados() {
		return "Nenhum mod que pareça ser apenas do cliente foi encontrado.";
	}

	@Override
	public String universalatorBotonElegirEliminar() {
		return "Escolher mods para remover...";
	}

	@Override
	public String universalatorDialogoElegirMods() {
		return "Escolher mods para remover";
	}

	@Override
	public String universalatorConfirmarEliminar() {
		return "Selecione os mods que deseja remover do pacote do servidor. Por segurança, eles serão movidos para uma pasta de backup em vez de serem apagados silenciosamente.";
	}

	@Override
	public String universalatorEliminadosExito() {
		return "Mods movidos para a pasta de backup";
	}

	@Override
	public String universalatorNadaSeleccionado() {
		return "Nenhum mod foi selecionado.";
	}

	@Override
	public String universalatorErrorEscaneo() {
		return "Erro ao examinar os mods.";
	}

	@Override
	public String universalatorErrorEliminar() {
		return "Erro ao remover os mods selecionados.";
	}

	@Override
	public String universalatorConfianza() {
		return "Confiança";
	}

	@Override
	public String universalatorRazones() {
		return "Motivos";
	}

	@Override
	public String universalatorRazonEntornoCliente() {
		return "os metadados declaram ambiente de cliente";
	}

	@Override
	public String universalatorRazonMetadatosCliente() {
		return "os metadados indicam uso no lado do cliente";
	}

	@Override
	public String universalatorRazonHeuristicaNombre() {
		return "o nome corresponde às heurísticas de mods do cliente";
	}

	@Override
	public String universalatorColor(String clave) {
		if ("fondo".equalsIgnoreCase(clave)) {
			return "Cor de fundo";
		}
		if ("panel".equalsIgnoreCase(clave)) {
			return "Cor do painel";
		}
		if ("texto".equalsIgnoreCase(clave)) {
			return "Cor do texto";
		}
		if ("acento".equalsIgnoreCase(clave)) {
			return "Cor de destaque";
		}
		if ("borde".equalsIgnoreCase(clave)) {
			return "Cor da borda";
		}
		if ("advertencia".equalsIgnoreCase(clave)) {
			return "Cor de aviso";
		}
		if ("exito".equalsIgnoreCase(clave)) {
			return "Cor de sucesso";
		}
		if ("seleccion".equalsIgnoreCase(clave)) {
			return "Cor de seleção";
		}
		return "Cor";
	}

	public String mensajeWatchdogCierreClientePostMain() {
		return "<b style='color:#" + config.obtenerColorAdvertencia() + "'>"
				+ "O Minecraft demorou demais para fechar.</b>" + "<p>O jogo gerou:</p>"
				+ "<code>java.lang.Error: Watchdog (Client shutdown from post-main)</code>"
				+ "<p>Este relatório aparece quando o processo do Minecraft continua ativo por aproximadamente "
				+ "15 segundos após iniciar o fechamento.</p>"
				+ "<p><b>Isso normalmente não representa um problema grave por si só.</b> "
				+ "Pode significar que um mod, uma thread ou uma tarefa de limpeza demorou demais "
				+ "para finalizar durante o fechamento.</p>"
				+ "<p>Também pode ser um relatório secundário gerado enquanto o jogo já estava "
				+ "fechando após outra falha.</p>" + "<p><b>O que fazer:</b></p>" + "<ul>"
				+ "<li>Se o jogo fechou corretamente e ocorreu apenas uma vez, você pode ignorar.</li>"
				+ "<li>Se ocorrer repetidamente, verifique os erros anteriores em " + "<code>latest.log</code>.</li>"
				+ "<li>Procure mods que mantenham tarefas, conexões ou processos ativos durante o fechamento.</li>"
				+ "<li>Não assuma que a última thread mostrada no dump é necessariamente a responsável.</li>" + "</ul>";
	}

	public String nombreWatchdogCierreClientePostMain() {
		return "Fechamento lento do cliente (Watchdog post-main)";
	}

	@Override
	public String errorAccessTransformersTomlInvalido(String nombreJar) {
		return "Erro crítico no mod <b>" + nombreJar
				+ "</b>. O Forge rejeitou a seção <b>accessTransformers</b> dos metadados do mod porque ela foi declarada como uma lista de múltiplos objetos onde era esperada uma única tabela.";
	}

	@Override
	public String nombre_de_error_access_transformers_toml_invalido() {
		return "Estrutura inválida de accessTransformers no mods.toml";
	}

	@Override
	public String paso1_access_transformers_toml_invalido(String nombreJar) {
		return "O mod problemático é <b>" + nombreJar + "</b>.";
	}

	@Override
	public String paso2_access_transformers_toml_invalido(String nombreJar) {
		return "Se você apenas joga, atualize ou reinstale <b>" + nombreJar
				+ "</b>, ou use uma versão feita para a sua versão exata do Minecraft e Forge.";
	}

	@Override
	public String paso3_access_transformers_toml_invalido() {
		return "Se você desenvolve o mod, abra <b>META-INF/mods.toml</b> e revise <b>accessTransformers</b>. O erro indica que foi usado <b>[[accessTransformers]]</b> quando esta versão do Forge espera <b>[accessTransformers]</b>; remova um par de colchetes, como a própria exceção informa.";
	}

	@Override
	public String opcionInforme() {
		return "Informe";
	}

	@Override
	public String descripcionInforme() {
		return "Cole aqui a URL ou o HTML de um relatório do Crash Assistant ou CrashDetector. O CrashDetector localizará os links de registros compatíveis dentro do relatório e os importará automaticamente.";
	}

	@Override
	public String neoforgeWaifuTitulo() {
		return "NeoForge Waifu";
	}

	@Override
	public String neoforgeWaifuDescripcion() {
		return "Consulte o índice do NeoForge Waifu por GraphQL. As consultas predefinidas cobrem as principais operações do esquema, e o editor avançado permite executar qualquer consulta GraphQL válida.";
	}

	@Override
	public String neoforgeWaifuSinMascota() {
		return "Infelizmente, ainda não existe uma mascote waifu para o NeoForge Waifu.";
	}

	@Override
	public String neoforgeWaifuTipoConsulta() {
		return "Tipo de consulta";
	}

	@Override
	public String neoforgeWaifuNombreOperacion() {
		return "Nome da operação";
	}

	@Override
	public String neoforgeWaifuVariablesJson() {
		return "Variáveis JSON";
	}

	@Override
	public String neoforgeWaifuConsultaGraphql() {
		return "Consulta GraphQL";
	}

	@Override
	public String neoforgeWaifuEjecutar() {
		return "Executar consulta";
	}

	@Override
	public String neoforgeWaifuMostrarEditorAvanzado() {
		return "Mostrar editor GraphQL avançado";
	}

	@Override
	public String neoforgeWaifuVersionSinActualizaciones() {
		return "Esta versão já não é atualizada";
	}

	@Override
	public String neoforgeWaifuTodasLasVersiones() {
		return "Todas as versões";
	}

	@Override
	public String neoforgeWaifuElegirVersion() {
		return "Selecione uma versão e um carregador";
	}

	@Override
	public String neoforgeWaifuTiempoAgotado() {
		return "O WAIFU não conseguiu concluir a consulta a tempo. Use filtros mais específicos.";
	}

	@Override
	public String neoforgeWaifuLimiteDeSolicitudes() {
		return "O NeoForge WAIFU permite uma solicitação por minuto (HTTP 429). Aguarde pelo menos um minuto antes de tentar novamente.";
	}

	@Override
	public String neoforgeWaifuSoloLectura() {
		return "O NeoForge Waifu no CrashDetector permite apenas consultas GraphQL somente de leitura.";
	}

	@Override
	public String mensajeErrorRenderSystemHiloIncorrectoSodium() {
		return "<b style='color:#Config.obtenerInstancia().obtenerColorError()'>Sodium causou um erro de thread no sistema de renderização do Minecraft.</b><p>O log contém o erro:</p><code>java.lang.IllegalStateException: Rendersystem called from wrong thread</code><p>Isso ocorre quando o Sodium tenta acessar o sistema de renderização da thread errada. Comum em SPARC/Solaris com llvmpipe.</p>";
	}

	@Override
	public String nombreErrorRenderSystemHiloIncorrectoSodium() {
		return "Erro de thread com Sodium";
	}

	@Override
	public String mensajeConflictoIncompatibilidadBigWaterSodium() {
		return "<b style='color:#" + config.obtenerColorError() + "'>A injeção de renderização do BigWater é incompatível com a API do Sodium instalado.</b>"
				+ "<p>O rastreamento mostra um redirect Mixin do BigWater chamando ModelQuadView.getTexU(int), mas esse método não existe na versão carregada do Sodium. "
				+ "Isso causa um NoSuchMethodError ao construir a geometria de fluidos ou chunks e interrompe a renderização.</p>"
				+ "<p>Confira as notas de versão e as versões do Minecraft compatíveis com BigWater e Sodium, e instale um par compatível entre si e com o seu jogo. "
				+ "O log não indica qual mod está desatualizado. Se não houver um par compatível documentado, teste temporariamente sem BigWater e informe aos autores as versões exatas e o erro getTexU(int).</p>";
	}

	@Override
	public String nombreConflictoIncompatibilidadBigWaterSodium() {
		return "Incompatibilidade da API de renderização entre BigWater e Sodium";
	}

	@Override
	public String mensajeErrorEnlazadorNoSoportado(String biblioteca) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>" 
				+ "A plataforma não suporta o linker nativo do Java (FFM).</b>"
				+ "<p>Ocorreu um erro ao tentar carregar uma biblioteca nativa:</p>"
				+ "<code>java.lang.UnsupportedOperationException: Platform does not support native linker</code>";
	}

	@Override
	public String nombreErrorEnlazadorNoSoportado() {
		return "Linker nativo não suportado pela plataforma";
	}

	@Override
	public String mensajeAdvertenciaHotSpotAttachFeatureCreep() {
		return "<b style='color:#FFAA00;'>FeatureCreep não conseguiu anexar o agente HotSpot diretamente.</b><p>Raramente é um problema porque a maioria dos mods não requer Instrumentation. FeatureCreep continuará sem ele.</p>";
	}

	@Override
	public String nombreAdvertenciaHotSpotAttachFeatureCreep() {
		return "FeatureCreep: falha na anexação HotSpot (aviso)";
	}

	@Override
	public String mensajeErrorDependenciaModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep não conseguiu resolver as dependências dos módulos.</b><p>Um módulo declara uma dependência que não pode ser satisfeita. O jogo pode não iniciar corretamente.</p><p><b>Solução:</b> Instale as dependências faltantes ou remova o módulo incompatível.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloFeatureCreep() {
		return "FeatureCreep: dependências de módulo não resolvidas";
	}

	@Override
	public String mensajeErrorVersionModuloFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep detectou uma incompatibilidade de versão entre módulos.</b><p>Um módulo requer uma versão diferente do jogo ou de outro módulo. Isso pode causar falhas ou funcionalidade ausente.</p><p><b>Solução:</b> Atualize todos os módulos para versões compatíveis.</p>";
	}

	@Override
	public String nombreErrorVersionModuloFeatureCreep() {
		return "FeatureCreep: incompatibilidade de versão de módulo";
	}

	@Override
	public String mensajeErrorMixinBootstrapFeatureCreep() {
		return "<b style='color:#FF4444;'>FeatureCreep não conseguiu inicializar o runtime Mixin.</b><p>Mixin é necessário para transformações de classes. Sem ele, mods que usam Mixin não carregarão e o jogo pode falhar.</p><p><b>Solução:</b> Certifique-se de que o FeatureCreep está instalado corretamente com suporte Mixin.</p>";
	}

	@Override
	public String nombreErrorIndiceGameVacioFeatureCreep() {
		return "FeatureCreep: Índice GAME vazio";
	}

	@Override
	public String mensajeErrorIndiceGameVacioFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O índice <code>META-INF/featurecreep/game.list</code> não contém nenhum JAR do jogo.</b>"
				+ "<br><br>Baixe novamente o pacote completo para sua versão do Minecraft. Se você compila o pacote, inclua os JARs do jogo na geração do índice.";
	}

	@Override
	public String nombreErrorEntradaGameInvalidaFeatureCreep() {
		return "FeatureCreep: Entrada GAME inválida ou repetida";
	}

	@Override
	public String mensajeErrorEntradaGameInvalidaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Um caminho do índice GAME é inválido ou aparece mais de uma vez.</b>"
				+ "<br><br>Restaure o pacote original. Se você gera o índice, corrija a entrada indicada no registro e gere o índice com caminhos válidos e exclusivos.";
	}

	@Override
	public String nombreErrorCargaGameAusenteFeatureCreep() {
		return "FeatureCreep: Falta um JAR de GAME";
	}

	@Override
	public String mensajeErrorCargaGameAusenteFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O índice GAME aponta para um JAR ausente no pacote.</b>"
				+ "<br><br>Baixe o pacote completo novamente. Se você o compila, inclua o arquivo indicado no mesmo caminho registrado no índice.";
	}

	@Override
	public String nombreErrorEnvoltorioGameFeatureCreep() {
		return "FeatureCreep: Invólucro aninhado em GAME";
	}

	@Override
	public String mensajeErrorEnvoltorioGameFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Uma entrada GAME aponta para outro invólucro de inicialização em vez do JAR interno do jogo.</b>"
				+ "<br><br>Use a distribuição para seu inicializador ou carregador. Se você monta o pacote, aponte o índice para o JAR interno.";
	}

	@Override
	public String nombreErrorExtraccionFeatureCreep() {
		return "FeatureCreep: Falha na extração";
	}

	@Override
	public String mensajeErrorExtraccionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A inicialização não conseguiu extrair um arquivo exigido pelo FeatureCreep.</b>"
				+ "<br><br>Leia a primeira causa no registro. Verifique o espaço livre e a permissão de gravação na pasta temporária do Java. Substitua o arquivo se estiver danificado.";
	}

	@Override
	public String nombreErrorEntornoVanillaFeatureCreep() {
		return "FeatureCreep: Ambiente vanilla ausente";
	}

	@Override
	public String mensajeErrorEntornoVanillaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O FeatureCreep não encontrou o ambiente original do Minecraft ao iniciar.</b>"
				+ "<br><br>Restaure a distribuição completa da versão correta do Minecraft. Não a substitua por um JAR interno extraído.";
	}

	@Override
	public String nombreErrorMetadatosFeatureCreep() {
		return "FeatureCreep: Metadados ilegíveis";
	}

	@Override
	public String mensajeErrorMetadatosFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O FeatureCreep não conseguiu ler ou validar os metadados de um módulo.</b>"
				+ "<br><br>Confira o arquivo e a causa indicados e baixe o mod novamente. Se você mantém o mod, confira o formato de <code>module.xml</code> exigido pela sua versão do FeatureCreep.";
	}

	@Override
	public String nombreErrorIdDuplicadoFeatureCreep() {
		return "FeatureCreep: Identificador duplicado";
	}

	@Override
	public String mensajeErrorIdDuplicadoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O FeatureCreep encontrou mais de um módulo ou mod com o mesmo identificador.</b>"
				+ "<br><br>Procure o ID no registro e verifique cópias, inclusive as incluídas em outros JARs. Mantenha apenas a cópia compatível com sua instância.";
	}

	@Override
	public String nombreErrorDescubrimientoFeatureCreep() {
		return "FeatureCreep: Falha na busca de mods";
	}

	@Override
	public String mensajeErrorDescubrimientoFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O FeatureCreep não conseguiu concluir a busca por mods neste ambiente.</b>"
				+ "<br><br>Leia a exceção, verifique se a pasta de mods e os arquivos indicados podem ser lidos e substitua os arquivos que o registro indicar como danificados.";
	}

	@Override
	public String nombreErrorTransformacionFeatureCreep() {
		return "FeatureCreep: Falha na transformação";
	}

	@Override
	public String mensajeErrorTransformacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Um transformador não conseguiu processar a classe indicada no registro.</b>"
				+ "<br><br>Verifique a compatibilidade do transformador com as versões instaladas do Minecraft e do FeatureCreep. Se ele não for identificado, reproduza o problema em uma cópia da instância antes de remover mods.";
	}

	@Override
	public String nombreErrorClaseRenombradaFeatureCreep() {
		return "FeatureCreep: O transformador renomeou a classe";
	}

	@Override
	public String mensajeErrorClaseRenombradaFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>Os bytes transformados contêm uma classe cujo nome binário não é o esperado.</b>"
				+ "<br><br>Atualize ou remova o transformador indicado. Se você o desenvolve, preserve o nome binário original nos bytes devolvidos.";
	}

	@Override
	public String nombreErrorOpcionesInstalacionFeatureCreep() {
		return "FeatureCreep: Opções incompatíveis";
	}

	@Override
	public String mensajeErrorOpcionesInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>As instalações de cliente e servidor foram solicitadas na mesma execução.</b>"
				+ "<br><br>Execute o instalador com <code>--install-client</code> ou <code>--install-server</code>, dependendo do destino, mas não com ambos.";
	}

	@Override
	public String nombreErrorInstalacionFeatureCreep() {
		return "FeatureCreep: Falha na instalação";
	}

	@Override
	public String mensajeErrorInstalacionFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O instalador do FeatureCreep não conseguiu concluir a instalação.</b>"
				+ "<br><br>Leia a exceção, confira o espaço livre e a permissão de gravação no destino e verifique qualquer arquivo mencionado antes de tentar novamente.";
	}

	@Override
	public String nombreErrorProveedorMixinFeatureCreep() {
		return "FeatureCreep: Número incorreto de provedores Mixin";
	}

	@Override
	public String mensajeErrorProveedorMixinFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>A inicialização do FeatureCreep para Forge exige exatamente um provedor Mixin, mas encontrou outra quantidade.</b>"
				+ "<br><br>Restaure as bibliotecas da versão exigida do Forge. Verifique se falta um provedor ou se existe uma cópia adicionada manualmente; não remova bibliotecas ao acaso.";
	}

	@Override
	public String nombreErrorIntegridadFeatureCreep() {
		return "FeatureCreep: SHA256 incorreto";
	}

	@Override
	public String mensajeErrorIntegridadFeatureCreep() {
		return "<b style='color:#" + config.obtenerColorError()
				+ "'>O SHA-256 do arquivo indicado não corresponde ao valor esperado pelo FeatureCreep.</b>"
				+ "<br><br>Não inicie a instância com esse arquivo. Substitua-o por uma cópia confiável e compare com o valor publicado, se houver; não desative a verificação.";
	}

	@Override
	public String nombreErrorMixinBootstrapFeatureCreep() {
		return "FeatureCreep: falha na inicialização do Mixin";
	}

	@Override
	public String mensajeErrorModDuplicadoRift() {
		return "<b style='color:#FF4444;'>Rift encontrou um mod duplicado.</b><p>Dois mods compartilham o mesmo ID, o que não é permitido. Rift não pode carregar ambos os mods.</p><p><b>Solução:</b> Remova um dos mods duplicados.</p>";
	}

	@Override
	public String nombreErrorModDuplicadoRift() {
		return "Rift: ID de mod duplicado";
	}

	@Override
	public String mensajeErrorRiftModJSONRift() {
		return "<b style='color:#FF4444;'>Rift não conseguiu ler riftmod.json.</b><p>O arquivo de manifesto de um mod está corrompido ou ausente. Rift não pode carregar o mod sem um manifesto válido.</p><p><b>Solução:</b> Reinstale o mod que está sem o arquivo riftmod.json.</p>";
	}

	@Override
	public String nombreErrorRiftModJSONRift() {
		return "Rift: manifesto de mod corrompido";
	}

	@Override
	public String mensajeErrorListenerRift() {
		return "<b style='color:#FF4444;'>Rift não conseguiu encontrar uma classe de ouvinte.</b><p>Um mod referencia uma classe de ouvinte que não existe. Isso geralmente é causado por um mod incompatível ou corrompido.</p><p><b>Solução:</b> Atualize ou remova o mod que referencia a classe ausente.</p>";
	}

	@Override
	public String nombreErrorListenerRift() {
		return "Rift: classe de ouvinte não encontrada";
	}

	@Override
	public String mensajeErrorTransformadorAccesoRift() {
		return "<b style='color:#FF4444;'>Rift não conseguiu inicializar os transformadores de acesso.</b><p>Transformadores de acesso modificam a visibilidade de classes para mods. Sem eles, os mods não podem acessar campos e métodos privados.</p><p><b>Solução:</b> Reinstale o Rift e os mods afetados.</p>";
	}

	@Override
	public String nombreErrorTransformadorAccesoRift() {
		return "Rift: falha no transformador de acesso";
	}

	@Override
	public String mensajeAdvertenciaJarNoValidoRift() {
		return "<b style='color:#FFAA00;'>Rift encontrou um arquivo JAR inválido.</b><p>Um arquivo na pasta de mods não é um JAR válido. Rift o ignorará e continuará carregando outros mods.</p><p><b>Solução:</b> Remova o arquivo corrompido da pasta de mods.</p>";
	}

	@Override
	public String nombreAdvertenciaJarNoValidoRift() {
		return "Rift: arquivo JAR inválido (aviso)";
	}

	@Override
	public String mensajeErrorJavaVersionM3L() {
		return "<b style='color:#FF4444;'>M3L requer Java 7 ou posterior.</b><p>Sua versão do Java é muito antiga para executar o lançador M3L.</p><p><b>Solução:</b> Atualize para uma versão mais recente do Java.</p>";
	}

	@Override
	public String nombreErrorJavaVersionM3L() {
		return "M3L: versão do Java muito antiga";
	}

	@Override
	public String mensajeErrorMinecraftVersionNoInstaladaM3L() {
		return "<b style='color:#FF4444;'>M3L requer que o Minecraft esteja instalado primeiro.</b><p>Instale a versão base do Minecraft antes de instalar o M3L.</p>";
	}

	@Override
	public String nombreErrorMinecraftVersionNoInstaladaM3L() {
		return "M3L: Minecraft não instalado";
	}

	@Override
	public String mensajeErrorJSONLauncherM3L() {
		return "<b style='color:#FF4444;'>M3L não conseguiu ler a configuração do lançador.</b><p>O arquivo launcher_profiles.json está corrompido ou inacessível. M3L não pode iniciar sem uma configuração válida.</p><p><b>Solução:</b> Restaure ou recrie o arquivo launcher_profiles.json.</p>";
	}

	@Override
	public String nombreErrorJSONLauncherM3L() {
		return "M3L: configuração do lançador corrompida";
	}

	@Override
	public String mensajeAdvertenciaOSNoDetectadoM3L() {
		return "<b style='color:#FFAA00;'>M3L não conseguiu detectar seu sistema operacional.</b><p>M3L só reconhece Windows, Mac e Linux. Pode usar Linux como padrão, o que pode causar problemas de caminho.</p>";
	}

	@Override
	public String nombreAdvertenciaOSNoDetectadoM3L() {
		return "M3L: sistema operacional não detectado (aviso)";
	}

	@Override
	public String mensajeErrorMySQLConexionHMod() {
		return "<b style='color:#FF4444;'>HMod não conseguiu conectar ao MySQL.</b><p>A conexão com o banco de dados do servidor falhou. Todas as operações de banco de dados falharão.</p><p><b>Solução:</b> Verifique se o servidor MySQL está em execução e as configurações de conexão estão corretas.</p>";
	}

	@Override
	public String nombreErrorMySQLConexionHMod() {
		return "HMod: falha na conexão MySQL";
	}

	@Override
	public String mensajeErrorCargaPluginHMod() {
		return "<b style='color:#FF4444;'>HMod não conseguiu carregar um plugin.</b><p>Um plugin está corrompido, incompatível ou ausente. O plugin não será carregado.</p><p><b>Solução:</b> Verifique se todos os plugins são compatíveis com sua versão do HMod.</p>";
	}

	@Override
	public String nombreErrorCargaPluginHMod() {
		return "HMod: falha ao carregar plugin";
	}

	@Override
	public String mensajeErrorGrupoPorDefectoHMod() {
		return "<b style='color:#FF4444;'>HMod não tem um grupo padrão configurado.</b><p>Pelo menos um grupo deve ser marcado como grupo padrão. Sem ele, novos jogadores não podem ser atribuídos corretamente.</p><p><b>Solução:</b> Marque um grupo como DefaultGroup na configuração do HMod.</p>";
	}

	@Override
	public String nombreErrorGrupoPorDefectoHMod() {
		return "HMod: sem grupo padrão";
	}

	@Override
	public String mensajeAdvertenciaPluginHookHMod() {
		return "<b style='color:#FFAA00;'>Exceção no hook do plugin HMod.</b><p>Um plugin lançou uma exceção durante uma chamada de hook. O servidor continua funcionando, mas a funcionalidade do plugin afetado pode estar quebrada.</p><p><b>Solução:</b> Atualize ou substitua o plugin afetado.</p>";
	}

	@Override
	public String nombreAdvertenciaPluginHookHMod() {
		return "HMod: exceção no hook do plugin (aviso)";
	}

	@Override
	public String mensajeErrorInicializacionModLoader() {
		return "<b style='color:#FF4444;'>ModLoader não conseguiu inicializar.</b><p>ModLoader não pôde iniciar devido a erros de reflexão, incompatibilidade de versão ou mods corrompidos. O jogo não carregará mods.</p><p><b>Solução:</b> Verifique se o ModLoader e todos os mods são compatíveis com sua versão do Minecraft.</p>";
	}

	@Override
	public String nombreErrorInicializacionModLoader() {
		return "ModLoader: falha na inicialização";
	}

	@Override
	public String mensajeErrorCargaModModLoader() {
		return "<b style='color:#FF4444;'>ModLoader não conseguiu carregar um mod.</b><p>Um mod está corrompido, incompatível ou tem erros de código. Ele não será carregado.</p><p><b>Solução:</b> Remova ou atualize o mod corrompido.</p>";
	}

	@Override
	public String nombreErrorCargaModModLoader() {
		return "ModLoader: falha ao carregar mod";
	}

	@Override
	public String mensajeErrorDependenciaModuloModLoader() {
		return "<b style='color:#FF4444;'>ModLoader tem uma dependência faltante.</b><p>Um mod requer outro mod que não está instalado. O mod não será carregado sem suas dependências.</p><p><b>Solução:</b> Instale os mods de dependência necessários.</p>";
	}

	@Override
	public String nombreErrorDependenciaModuloModLoader() {
		return "ModLoader: dependência faltante";
	}

	@Override
	public String mensajeErrorCargaModMeddle() {
		return "<b style='color:#FF4444;'>Meddle não conseguiu carregar um mod.</b>"
				+ "<p>Uma classe tweak ou transformer não pôde ser carregada ou inicializada, ou faltam dependências necessárias.</p>";
	}

	@Override
	public String nombreErrorCargaModMeddle() {
		return "Meddle: erro ao carregar mod";
	}

	@Override
	public String mensajeErrorCargaModSnapLoader() {
		return "<b style='color:#FF4444;'>SnapLoader não conseguiu carregar um mod.</b>"
				+ "<p>Uma classe tweak não pôde ser carregada ou inicializada, ou faltam dependências necessárias.</p>";
	}

	@Override
	public String nombreErrorCargaModSnapLoader() {
		return "SnapLoader: erro ao carregar mod";
	}

	@Override
	public String mensajeErrorFatalLaunchWrapper(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O LaunchWrapper não conseguiu iniciar o jogo.</b>"
				+ "<p>Uma exceção não tratada chegou ao caminho de inicialização do LaunchWrapper, por isso a inicialização do jogo não terminou e o menu ou servidor não arrancou. Verifique a causa mais profunda e o mod ou dependência indicados; o launcher pode estar apenas a comunicar a falha.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Exceção: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalLaunchWrapper() {
		return "LaunchWrapper: erro fatal de arranque";
	}

	@Override
	public String mensajeErrorFatalModLauncher(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>A inicialização foi interrompida por uma exceção fatal que chegou ao ModLauncher.</b>"
				+ "<p>Uma exceção não tratada no caminho principal interrompeu a inicialização antes de o cliente ou servidor arrancar. Verifique a causa mais profunda e as primeiras chamadas de um mod ou do Forge; o ModLauncher pode apenas ter propagado a exceção.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Exceção: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalModLauncher() {
		return "ModLauncher: erro fatal de arranque";
	}

	@Override
	public String mensajeErrorFatalNeoForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O NeoForge interrompeu a inicialização após uma falha fatal ao descobrir mods, verificar dependências ou inicializar um mod.</b>"
				+ "<p>O carregamento não terminou, por isso o cliente ou servidor não pode arrancar. Verifique o mod, dependência ou metadados indicados no relatório; isto não prova, por si só, que o NeoForge seja a causa.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Detalhe do log: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicializacionModFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O Fabric encontrou uma falha fatal ao inicializar um mod e interrompeu a inicialização. Verifique a primeira causa e o mod provedor indicado no relatório." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Linhas relevantes do log: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorOverridesDependenciasFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O Fabric não conseguiu analisar a configuração de substituições de dependências e parou de carregar mods. Corrija ou remova entradas inválidas de fabric_loader_dependencies.json." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Linhas relevantes do log: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorInicioMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O Fabric não conseguiu chamar o ponto de entrada do Minecraft. A cadeia de exceções pode apontar para o carregador, um mod ou o ambiente; esta mensagem não atribui a culpa sozinha." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Linhas relevantes do log: " + detalle + "</p>");
	}

	@Override
	public String mensajeErrorCrashMinecraftFabric(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>" + "O tratador de falhas do Fabric informa que o Minecraft falhou durante a execução. Verifique a causa mais profunda e os primeiros frames do jogo ou dos mods; não é necessariamente uma configuração do carregador." + "</b>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Linhas relevantes do log: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorInicializacionModFabric() {
		return "Fabric: falha fatal ao inicializar um mod";
	}

	@Override
	public String nombreErrorOverridesDependenciasFabric() {
		return "Fabric: erro ao analisar substituições de dependências";
	}

	@Override
	public String nombreErrorInicioMinecraftFabric() {
		return "Fabric: falha ao iniciar o Minecraft";
	}

	@Override
	public String nombreErrorCrashMinecraftFabric() {
		return "Fabric: falha do Minecraft durante a execução";
	}

	@Override
	public String nombreErrorFatalNeoForge() {
		return "NeoForge: erro fatal ao carregar mods";
	}

	@Override
	public String mensajeErrorFatalMCForge(String detalle) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O Forge interrompeu a inicialização após uma falha fatal durante o carregamento de mods.</b>"
				+ "<p>A falha pode ocorrer na descoberta de mods, verificação de dependências, criação de contentores ou num evento do ciclo de vida. Verifique primeiro os mods e dependências indicados, sem presumir que o Forge é o culpado.</p>"
				+ (detalle == null || detalle.isEmpty() ? "" : "<p>Detalhe do log: " + detalle + "</p>");
	}

	@Override
	public String nombreErrorFatalMCForge() {
		return "Forge: erro fatal ao carregar mods";
	}

	@Override
	public String mensajeErrorCongelamientoVisceral(String duracion) {
		return "<b style='color:#" + config.obtenerColorError() + "'>O monitor de congelamento do Visceral registrou que o Minecraft não renderizou nenhum quadro por "
				+ (duracion == null || duracion.isEmpty() ? "um período prolongado" : duracion)
				+ ". O cliente não conseguiu atualizar a tela e o jogo pode parar de responder; se o bloqueio não se recuperar, o jogo pode continuar congelado, exigir encerramento forçado ou falhar.</b>"
				+ "<p>Consulte as capturas das threads no log original para procurar chamadas bloqueadas ou espera por bloqueios. Este relatório, por si só, não prova que o Visceral ou outro mod causou o problema.</p>";
	}

	@Override
	public String nombreErrorCongelamientoVisceral() {
		return "Visceral: congelamento prolongado do jogo (erro)";
	}

	@Override
	public String mensajeAdvertenciaCanalInvalidoModLoader() {
		return "<b style='color:#FFAA00;'>Nome de canal inválido no ModLoader.</b><p>Um mod registrou um canal de pacote com um nome muito longo (≥ 16 caracteres). A comunicação de pacotes deste mod pode não funcionar corretamente.</p><p><b>Solução:</b> Atualize o mod para usar um nome de canal mais curto.</p>";
	}

	@Override
	public String nombreAdvertenciaCanalInvalidoModLoader() {
		return "ModLoader: nome de canal inválido (aviso)";
	}

	@Override
	public String mensajeErrorRegistroPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>Falha no registro de pacote do ModLoaderMP.</b><p>O registro de Packet230 via reflexão falhou, geralmente devido a incompatibilidade de versão. A rede multiplayer não funcionará.</p><p><b>Solução:</b> Certifique-se de que o ModLoaderMP corresponde à sua versão do Minecraft.</p>";
	}

	@Override
	public String nombreErrorRegistroPacketModLoaderMP() {
		return "ModLoaderMP: falha no registro de pacote";
	}

	@Override
	public String mensajeErrorEntidadPersonalizadaModLoaderMP() {
		return "<b style='color:#FF4444;'>Falha na geração de entidade personalizada do ModLoaderMP.</b><p>Uma entidade personalizada não pôde ser inicializada durante o multiplayer. A entidade não aparecerá no jogo.</p><p><b>Solução:</b> Verifique se o mod que fornece a entidade é compatível.</p>";
	}

	@Override
	public String nombreErrorEntidadPersonalizadaModLoaderMP() {
		return "ModLoaderMP: falha na entidade personalizada";
	}

	@Override
	public String mensajeErrorModNuloModLoaderMP() {
		return "<b style='color:#FF4444;'>Referência nula de mod no ModLoaderMP.</b><p>Um mod chamou sendPacket ou sendKey com uma referência nula. Este é um erro de programação no mod.</p><p><b>Solução:</b> Atualize ou substitua o mod com o erro de referência nula.</p>";
	}

	@Override
	public String nombreErrorModNuloModLoaderMP() {
		return "ModLoaderMP: referência nula de mod";
	}

	@Override
	public String mensajeErrorDatosPacketModLoaderMP() {
		return "<b style='color:#FF4444;'>Dados de pacote do ModLoaderMP muito grandes.</b><p>Um pacote contém mais de 65535 elementos, excedendo o tamanho máximo. O pacote não pode ser enviado.</p><p><b>Solução:</b> Atualize o mod que envia pacotes muito grandes.</p>";
	}

	@Override
	public String nombreErrorDatosPacketModLoaderMP() {
		return "ModLoaderMP: dados de pacote muito grandes";
	}

	@Override
	public String mensajeAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "<b style='color:#FFAA00;'>Registro duplicado no ModLoaderMP.</b><p>Um tipo de inventário GUI ou ID de entidade foi registrado duas vezes. O segundo registro é ignorado.</p><p><b>Solução:</b> Verifique se há mods em conflito.</p>";
	}

	@Override
	public String nombreAdvertenciaRegistroDuplicadoModLoaderMP() {
		return "ModLoaderMP: registro duplicado (aviso)";
	}

	@Override
	public String mensajeErrorPluginInvalidoCanary() {
		return "<b style='color:#FF4444;'>Plugin inválido no Canary/Neptune.</b><p>Canary não conseguiu carregar um plugin porque está corrompido, tem um arquivo Canary.inf malformado ou a classe principal especificada não existe.</p><p><b>Solução:</b> Verifique se o plugin é compatível com sua versão do Canary/Neptune e não está corrompido.</p>";
	}

	@Override
	public String nombreErrorPluginInvalidoCanary() {
		return "Canary/Neptune: plugin inválido";
	}

	@Override
	public String mensajeErrorDependenciaPluginCanary() {
		return "<b style='color:#FF4444;'>Dependência de plugin faltante no Canary/Neptune.</b><p>Um plugin declara uma dependência que não está instalada no servidor. O plugin não pode carregar sem suas dependências.</p><p><b>Solução:</b> Instale as dependências necessárias para o plugin.</p>";
	}

	@Override
	public String nombreErrorDependenciaPluginCanary() {
		return "Canary/Neptune: dependência de plugin faltante";
	}

	@Override
	public String mensajeErrorConsistenciaHookCanary() {
		return "<b style='color:#FF4444;'>Erro de assinatura de hook no Canary/Neptune.</b><p>Um plugin registrou um método de hook com assinatura incorreta. Métodos @HookHandler devem ter exatamente 1 parâmetro que seja um subtipo de Hook.</p><p><b>Solução:</b> Atualize ou substitua o plugin que causa este erro.</p>";
	}

	@Override
	public String nombreErrorConsistenciaHookCanary() {
		return "Canary/Neptune: assinatura de hook incorreta";
	}

	@Override
	public String mensajeAdvertenciaEjecucionHookCanary() {
		return "<b style='color:#FFAA00;'>Exceção no hook do Canary/Neptune.</b><p>Um plugin lançou uma exceção enquanto manipulava um evento (hook). O servidor continua funcionando, mas a funcionalidade do plugin afetado pode estar quebrada.</p><p><b>Solução:</b> Atualize ou substitua o plugin que causa esta exceção.</p>";
	}

	@Override
	public String nombreAdvertenciaEjecucionHookCanary() {
		return "Canary/Neptune: exceção no hook (aviso)";
	}

	@Override
	public String mensajeErrorBaseDeDatosCanary() {
		return "<b style='color:#FF4444;'>Erro de banco de dados no Canary/Neptune.</b><p>Canary não conseguiu acessar o banco de dados. Isso pode ser causado por uma conexão falhada, um adaptador de banco de dados corrompido ou configuração incorreta.</p><p><b>Solução:</b> Verifique a configuração do banco de dados e que o adaptador seja compatível.</p>";
	}

	@Override
	public String nombreErrorBaseDeDatosCanary() {
		return "Canary/Neptune: erro de banco de dados";
	}

	@Override
	public String mensajeErrorComandoCanary() {
		return "<b style='color:#FF4444;'>Erro de comando no Canary/Neptune.</b><p>Um comando não pôde ser registrado. Isso pode ser causado por um comando pai faltante, um comando duplicado registrado por outro plugin ou um erro no sistema de comandos.</p><p><b>Solução:</b> Verifique se não há conflitos de comandos entre plugins.</p>";
	}

	@Override
	public String nombreErrorComandoCanary() {
		return "Canary/Neptune: erro de comando";
	}

	@Override
	public String nombreProblemaModFaltaCaracteristicaJava() {
		return "Mod com requisito de Java nao cumprido";
	}

	@Override
	public String problemaModFaltaCaracteristicaJava(String mod, String idMod, String caracteristica,
			String minimo, String maximo, String actual) {
		return "<b style='color:#" + Config.obtenerInstancia().obtenerColorError() + "'>"
				+ "O mod '" + mod + "' (" + idMod + ") requer o recurso '" + caracteristica + "': e necessario "
				+ minimo + " ou superior e abaixo de " + maximo + ", mas a versao disponivel e " + actual + ".</b>"
				+ "<br><br>"
				+ "<b>Solucao:</b> instale uma versao do Java que cumpra o requisito ou atualize/remova o mod.";
	}

	@Override
	public String ejemplosConfig() {
		return "Exemplo";
	}

	@Override
	public String mostrarEjemplosConfig() {
		return "Mostrar exemplos de configuração na barra lateral";
	}

	@Override
	public String todosTiposConfig() {
		return "Todos";
	}

	@Override
	public String tipoBooleanoConfig() {
		return "Booleano";
	}

	@Override
	public String tipoEnteroConfig() {
		return "Inteiro";
	}

	@Override
	public String tipoEnteroLargoConfig() {
		return "Inteiro longo";
	}

	@Override
	public String tipoDecimalConfig() {
		return "Decimal";
	}

	@Override
	public String tipoTextoConfig() {
		return "Texto";
	}
	@Override
	public String claveSubnodoNoDisponible() {
		return "Introduza uma chave nova que não esteja vazia.";
	}

}
