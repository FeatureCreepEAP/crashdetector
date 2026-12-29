# Memoria del proyecto

- La recuperación de captura usa un vigilante daemon compartido con revisiones cada cinco segundos, fuera de la ruta de mensajes. `ProxyLog4j2` retiene el contexto resuelto durante la inicialización del juego, en lugar de resolverlo desde el hilo vigilante.
- Para verificar solo la recuperación: `mvn -Dtest=PruebaRecuperacionDeCaptura test`. En el estado actual, `Analizador.java` importa 15 clases `Error*FeatureCreep` ausentes; esto impide la compilación del repositorio antes de las pruebas o el empaquetado. Las seis pruebas de recuperación sí pasaron en un proyecto Maven aislado, con objetivo Java 8 y ejecución en JDK 25, con Log4j2 2.20.0, 2.22.1, 2.24.1 y 2.26.0. No se verificó Java 8 en ejecución ni Log4j2 anterior a 2.20.0.
- La recuperación automática se limita a Log4j2. `ProxySysOutSysErr` solo instala la captura al inicializarse; no vuelve a envolver flujos sustituidos después por mods ni exige que se registren. Si un mod reenvía al flujo de Crash Detector, la captura continúa; si no reenvía, sus escrituras directas no se capturan por esa vía. No reintroducir `FlujoDelegado` ni sondear flujos ajenos.
- La suite aislada actual tiene cuatro pruebas; pasó con las mismas cuatro versiones de Log4j2. La prueba de flujos arranca una JVM separada y comprueba que un proxy no registrado conserva su identidad, transformación y filtrado, y que cada línea reenviada llega una sola vez al destino en vivo simulado.

- Se restauraron las 15 clases Error*FeatureCreep que ya importaba y registraba Analizador.java; con ellas se resolvió el bloqueo de compilación anterior. La revisión local documentada es 1857cad77b862d7ce6d4fb2f8acdf91054a738ae, no el SHA con prefijo 0857 solicitado (ausente localmente).
- Registrar las guías bilingües con llamadas directas a copiarACarpetaDesdeJar en MonitorDePID, sin enum adicional. El visor abre enlaces internos con docs://es/minecraft/… y docs://en/minecraft/…; los enlaces relativos no se resuelven dentro del visor. El nombre inglés de CapturaDeConsola.md es ConsoleCapture.md.
- Los 15 diagnósticos de FeatureCreep implementan `Verificaciones` directamente; `FirmasFeatureCreep` comparte lógica de detección, no textos. Los cuatro diagnósticos fatales de Fabric conservan su lógica común de análisis, pero cada uno llama a sus métodos propios de `Idioma`, sin selección de texto por enum. La regla queda documentada en `AGENT.MD`.
- En la prosa de las guías y los mensajes traducidos al inglés, preferir las grafías de la Commonwealth (`colour`, `behaviour`, `analyse`, `initialise`, `licence` como sustantivo). No adaptar las citas literales de registros, marcas, comandos, opciones, claves, enlaces ni nombres de archivo.
- `AspectoTematico` centraliza el pintado de botones y pestañas con tema sin cambiar el aspecto global de Swing. Usar `CrashDetectorGUI.estilizarBoton` y `estilizarPestanas` para las variantes temáticas; conservar los encabezados de pestaña personalizados. `mvn -Dtest=PruebaContrasteGUI test` comprueba el pintado en imágenes, pero no sustituye una comprobación visual en macOS Aqua o Solaris GTK.

- Usar `CrashDetectorGUI.estilizarComboBoxTematico` para que los selectores con tema pinten también el valor cerrado sin depender del aspecto nativo; volver a aplicarlo al recargar el tema. `PropiedadDeDialogo.construir` transmite el propietario sin cambiar los proveedores registrados de GUI: limitar el alcance a construir la ventana y llamar a `init()` después.

- La variante `CorpoSAO` reúne ajustes y acciones en una sola vista desplazable, sin pestañas. La ilustración se pinta como fondo fijo del `JViewport`, sin ocupar espacio de diseño ni interceptar clics; usar `SIMPLE_SCROLL_MODE` para evitar que el desplazamiento arrastre el fondo.

- Universalator separa los candidatos del informe; el escaneo no modifica archivos y los traslados confirmados se guardan en `universalator_eliminados` sin sobrescribir respaldos. Jelly Stara se pinta en el fondo fijo del visor del informe. Verificar con `mvn -Dtest=PruebaUniversalatorGUI,PruebaEscanerUniversalator,PruebaContrasteGUI test`; la prueba de ventana requiere un entorno gráfico.

- `EditorPorFormato` selecciona la navegación por familia de configuración; JSON usa objetos y arreglos, YAML bloques y listas, y los demás formatos conservan su estructura propia. Yunenoms se pinta en el fondo fijo del `JViewport`. Verificar la selección de vistas, el fondo y el contraste con `mvn -Dtest='PruebaConfigsMods*,PruebaContrasteGUI' test`.

- `EjemplosConfigMods` centraliza los ejemplos en español del editor en memoria. `editor_configs_mods.mostrar_ejemplos` está desactivada por defecto; al activarla, la barra lateral muestra los ejemplos, agrupados por extensiones equivalentes. Recargar actualiza la lista y restaura el ejemplo activo sin escribir archivos. El ejemplo NBT se convierte a binario desde SNBT en memoria; las propiedades del catálogo se leen en UTF-8 sin cambiar la codificación de los archivos del usuario.

- La navegación de subnodos de Configs Mods usa `GrupoConfig` con padre e hijos ordenados: las entradas escalares y los grupos conservan su orden dentro de cada lista. `EditorPorFormato.rutaRelativa` presenta los nombres del nivel seleccionado sin cambiar las rutas de serialización. `PruebaNavegacionConfigMods` cubre el orden y las rutas relativas de JSON y YAML.

- El editor de listas de Configs Mods añade valores al final y quita la fila seleccionada previa confirmación; conserva el orden y reconstruye los índices tras cada cambio. Los botones + Nuevo y − Eliminar ocupan una fila propia encima de la tabla de valores; se mantienen visibles aunque estén deshabilitados. DMR debe comprobar el tipo de arreglo con ModelNode.getType(), no asType(). Verificar con mvn -Dtest="PruebaConfigsMods*,PruebaNavegacionConfigMods,PruebaContrasteGUI" test.

- En Yunenoms, «+ Nuevo» crea objetos o listas con nombre dentro de contenedores compatibles; no sobrescribe claves existentes y los cambios requieren Guardar. Para añadir elementos, abrir primero la lista. En HOCON, inicializar la raíz vacía como mapa y asignar mapas y listas con raw para conservar los contenedores vacíos al guardar.

- En CorpoSAO, el botón de derechos Miranda es una fila directa de GridBagLayout justo después de la casilla antipiratería. Al cambiar su visibilidad, revalidar y repintar el panel para actualizar la disposición sin reabrir el diálogo.

- WAIFU usa `ConsultasGuiadasWaifu` para generar variables tipadas sin modificar el editor avanzado. Cuando la versión es opcional, una sola consulta `gameVersions` devuelve grupos por versión y cargador; no compartir cursores entre grupos. La excepción `LimiteDeSolicitudes` se propaga desde el transporte HTTP al analizador y a la GUI con el aviso localizado de un minuto. Para verificar sin peticiones reales: `mvn -o '-Dtest=PruebaConsultasGuiadasWaifu,PruebaLimiteWaifu,PruebaWaifuAPI#*,!PruebaWaifuAPI#*_red_*' test`; `-o` por sí solo no impide las conexiones de las pruebas.

- Las búsquedas WAIFU por clase y de mods por clase tienen una vista visual y conservan el JSON original en su propia pestaña. El MCP opcional genera las herramientas `waifu_*` a partir del catálogo guiado y ofrece además `waifu_graphql` de solo lectura; ambos reutilizan el transporte y el aviso localizado de HTTP 429. Las pruebas sin red incluyen `PruebaResultadosVisualesWaifu` y `PruebaMcpWaifu`.

- WAIFU: la búsqueda guiada de una versión filtra `gameVersions` localmente por versión y cargador en una sola solicitud. Los IDs textuales usan `ModPredicate.modId.isIn` y los IDs internos usan `modsById`. No pedir `indexedOn` en las listas de mods: el servidor puede lanzar una excepción si la fecha es nula.

- El selector guiado de WAIFU combina cargador y versión a partir de `/api/internal/indexed-versions`. `activelyIndexed: false` marca un par histórico que sigue disponible en el selector. Si el catálogo no carga, se conservan los campos manuales. `PruebaVersionesIndexadasWaifu` verifica que el estado distingue los pares y requiere un valor booleano.

- En la GUI de WAIFU, los errores de validación se muestran junto a Ejecutar y en el panel de resultados. La barra de progreso se activa solo después de validar; Ejecutar se rehabilita tanto al recibir una respuesta como al fallar la solicitud. Para la suite sin red usar `mvn -o '-Dtest=*Waifu*,PruebaContrasteGUI,!PruebaWaifuAPI#*_red_*' test`.

- WAIFU debe consumir `config.json.Json`, no Gson directamente: Gson puede faltar en ejecución. Para probar los componentes guiados, visuales, de versiones y MCP sin motores externos, excluir `com.google.code.gson:gson,org.jboss:jboss-dmr,com.googlecode.json-simple:json-simple` con `-Dsurefire.classpathDependencyExcludes`. El resultado de una versión sin coincidencia conserva explícitamente `gameVersion: null`.

- La GUI de WAIFU usa `ElementoOverlayCarga` como panel de cristal para consultas válidas y conserva el aviso de validación en el pie. Los selectores fijos y dinámicos se pintan con el tema de Crash Detector, sin depender del fondo nativo de Aqua. La variante sin mascota usa todo el ancho y muestra la nota junto a los botones del pie; la paleta del formulario no se aplica a los resultados.

- La vista visual de WAIFU distingue los resultados de versión sin mods de las tablas con metadatos de mods. Puede leer `gameVersion.mods` si la respuesta lo incluye; la consulta guiada de una versión sigue usando el índice sin pedir ese campo. El aviso de más resultados no dispara peticiones adicionales y la pestaña JSON conserva la respuesta recibida por la vista.

- Las tablas de mods de WAIFU construyen los enlaces de Modrinth y CurseForge directamente desde los IDs, sin peticiones previas. El navegador resuelve la redirección de CurseForge al abrir `https://waifu.neoforged.net/api/mod_url/<id>`; el subdominio `api.waifu.neoforged.net` devolvió HTTP 404 para esa ruta. Los iconos se cargan en segundo plano con caché acotada y no alteran el JSON.

- En WAIFU, la columna DL reúne los enlaces de los proveedores. TLMods reutiliza la búsqueda de modpacks y solo enlaza coincidencias por ID de CurseForge con una ruta pública validada; un ID de CurseForge por sí solo no garantiza una página en TLMods.

- WAIFU detecta «Execution timed out» solo en `errors[].message` del JSON GraphQL. La GUI muestra un aviso localizado sin sustituir el JSON original ni ocultar datos parciales. Los logotipos de proveedores en DL son recursos locales, independientes de la carga de iconos de mods.

- La solución rápida de dependencias ausentes reutiliza el formulario WAIFU de búsqueda por IDs en Fabric, ModLauncher, Forge clásico, ModLoader, Meddle, SnapLoader y diagnósticos de mundos o datapacks. Recoge IDs del registro, excluye plataformas y exige elegir un par indexado de versión y cargador antes de enviar la consulta. Si Forge 1.12 aporta filas de detalle, solo busca las dependencias marcadas como ausentes. Para pruebas sin red, excluir `PruebaWaifuAPI#*_red_*` del selector de Surefire.

- FeatureCreep solo ofrece la solución rápida WAIFU cuando el registro identifica el requisito con «Unmet dependency: module … requires module …». Busca el ID requerido, no el módulo solicitante; los ciclos, errores de listeners e IDs ambiguos no generan búsquedas. Una coincidencia en otro cargador no confirma compatibilidad.

- La ventana DemonSlayers de soluciones rápidas limita su tamaño inicial al área útil de la pantalla. La ilustración se pinta detrás de la lista en un visor transparente con SIMPLE_SCROLL_MODE; no volver a poner la imagen en el pie porque ocuparía espacio de desplazamiento.

- Las ventanas independientes de soluciones rápidas usan un JScrollPane en QuickFixGUI; DemonSlayers reutiliza el visor con ilustración fija de la lista general detrás del contenido transparente. Las ventanas individuales se ajustan al contenido con límites compactos al abrirse; la lista general conserva su tamaño mayor.

- `DifDeMods.patronesRapidos()` se ejecuta al iniciar el análisis en vivo incluso sin historial. La instantánea se compara por separado; solo un éxito más reciente que la última falla descarta esa falla. `mvn -Dtest=PruebaContenidoDeTrazosYDifDeMods test` cubre el inicio sin historial y la comparación con una sola instantánea.

- El diálogo predeterminado de compartir registros (Momose Nina) limita el ancho de los selectores sin limitar el campo de destino; el valor completo aparece como ayuda emergente. La ilustración se pinta sin ocupar espacio ni recibir eventos en el visor con SIMPLE_SCROLL_MODE, independientemente de la superposición de carga.

- El diálogo de compartir registros Momose Nina ajusta su altura al contenido visible al expandir o plegar secciones, con desplazamiento limitado al área útil de la pantalla. Los selectores cerrados se ajustan al texto seleccionado y la paleta predeterminada usa malva oscuro.
- En el diálogo Momose Nina, la ilustración de la zona de acciones se pinta sin reservar una columna propia; las secciones plegables toman sus rótulos de `Idioma` y se vuelven a tematizar al recargar la apariencia.

- Momose Nina vuelve a pintarse en el visor fijo con `SIMPLE_SCROLL_MODE`, detrás de los paneles transparentes y sin reservar espacio. Las acciones principales usan `GridBagLayout` con anclaje al inicio y sin margen lateral exterior. La paleta predeterminada ahora es rosa, blanco y verde té con texto oscuro; se conservan las claves de color existentes.

- En el diálogo Momose Nina, mantener no opacos los paneles que cubren el visor de la ilustración. Los selectores temáticos admiten `estilizarComboBoxTematico(..., true)` para transparentar solo el valor cerrado; el menú emergente conserva su fondo opaco.

- El CGI de informes vive en `src/main/resources/crash_detector_servidor.rb`, separado del endpoint `/paste/`. Permite el enlace exacto de la sala de Matrix de `pantilla.htm` antes de `URI.parse`, que rechaza el segundo `#`; QQ pasa por la regla normal de dominio o subdominio de `qq.com`. Verificar con un POST CGI local en un directorio temporal; cambiar el código no modifica informes ya guardados.

- El selector de lanzadores MaidMint abre las guías integradas en español e inglés. El visor es un JFrame: usar exclusión modal de aplicación para mantenerlo interactivo sin cerrar el selector ni perder cambios pendientes.

- Los selectores corporativos Maid Mint y Sylent Bell comparten `FondoSelectorDeLanzadores`: el visor pinta la mascota fija detrás de la tabla y conserva opacas las filas seleccionadas. Ambos usan `EnlacesSelectorDeLanzadores` debajo de la introducción: guía integrada en español e inglés, y comparador de 9Minecraft solo en inglés.

- Los diálogos corporativos de mods recomendados (Rei Bubbles), mods desaconsejados (Rima Evenstar) y antimanipulación (Komachi Panko) reutilizan `FondoSelectorDeLanzadores` para colocar la ilustración detrás de la tabla y el texto ajustable en el encabezado. El pintor de celdas estándar deja transparentes las filas no seleccionadas sin sustituir pintores personalizados.

- La gestión corporativa de verificaciones (Amane Kanata) usa FondoSelectorDeLanzadores en la tabla de habilitadas; las celdas normales dejan ver el fondo y las seleccionadas o corporativas mantienen su relleno. La dedicatoria traducida queda al pie del diálogo.

- El Centro Git de Izzy usa el mismo fondo fijo que los selectores corporativos: `FondoSelectorDeLanzadores.crear(JComponent, ...)` monta contenido transparente en un viewport con `SIMPLE_SCROLL_MODE`. Para que Aqua no oculte el texto, usar `CrashDetectorGUI.estilizarBoton` al crear y recargar los botones.
- JGit es opcional en ejecución, pero sus dos clases de operaciones directas (básicas y avanzadas) necesitan el artefacto principal al compilar. Los seis complementos con alcance `provided` son candidatos a salir del POM tras verificar el visor Swing y los transportes; el catálogo de instalación se mantiene por separado.

- Chiarru y Niwa se pintan detrás del texto en los visores de código del explorador de mixins y del editor de scripts. Se usa el fondo temático del editor en el propio viewport; Chiarru conserva la selección entre sus dos imágenes al recargar el tema.
