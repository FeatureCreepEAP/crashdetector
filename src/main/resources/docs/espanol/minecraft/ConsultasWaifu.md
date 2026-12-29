# Consultas de NeoForge WAIFU

Selecciona un tipo de consulta para ver solo los campos que necesita. Puedes buscar mods, clases, referencias a métodos y campos, anotaciones, mixins, recetas, etiquetas, mapas y archivos de datos, y extensiones de enumeraciones.

Para averiguar qué mod contiene una clase que aparece en un registro, elige **Buscar mods por clase**. Introduce un nombre simple como `MiClase` o un nombre completo como `ejemplo.mod.MiClase`. Si es una clase interna, usa el nombre binario, por ejemplo `ejemplo/mod/Exterior$Interior`.

Cuando la consulta admite versión y cargador, el selector los combina a partir del catálogo de WAIFU. Cada opción muestra el icono del cargador; las versiones marcadas como «Ya no se actualiza» siguen siendo consultables, pero su índice no se actualiza. Si la versión es opcional, puedes consultar todas las versiones o limitar la búsqueda a un cargador. Si el catálogo no está disponible, los campos manuales siguen disponibles. El formulario obtiene la primera página de cada grupo de versión y cargador. El editor avanzado de GraphQL permite escribir consultas y variables propias sin cambiar los campos del formulario.

La consulta guiada de una sola versión busca la coincidencia exacta de versión y cargador en el índice, sin llamar al resolvedor de versión individual. En **Mods por ID**, escribe IDs de mod como `emi` o `examplemod`, o bien IDs numéricos internos de WAIFU. Sepáralos con comas y no mezcles ambos tipos en una misma consulta. Las listas de mods no solicitan la fecha de indexación, porque WAIFU puede fallar cuando esa fecha no está disponible.

Si el servicio devuelve **HTTP 429**, has alcanzado el límite de una solicitud por minuto. Espera un minuto antes de volver a intentarlo.

## Resultados y acceso por MCP

**Versión del juego** muestra la versión y el cargador. Si la respuesta incluye `gameVersion.mods`, la tabla también muestra los mods y sus metadatos. **Mods** y **Mods por ID** usan la misma tabla. Si WAIFU indica que hay más resultados, la vista lo señala sin solicitar otra página.

**Buscar mods por clase** y **Buscar clases** muestran los resultados en una vista visual. La pestaña **JSON** permite consultar la respuesta original. Para las consultas sin vista visual propia, usa la pestaña JSON.

En las tablas de mods, la columna **DL** reúne los iconos de Modrinth, CurseForge y TLMods. Pulsa cada icono para abrir la página del proyecto. TLMods solo aparece cuando la búsqueda encuentra una coincidencia con el ID de CurseForge. Los metadatos y las imágenes se cargan en segundo plano sin modificar la pestaña JSON.

Cuando el servidor MCP opcional está activado, los clientes pueden descubrir las herramientas `waifu_*` mediante `tools/list`. Usa `waifu_mod_by_class` para buscar mods por clase o `waifu_graphql` para enviar una consulta GraphQL de solo lectura. Las herramientas devuelven la respuesta JSON de WAIFU y muestran el aviso localizado de un minuto si el servicio responde con HTTP 429.

## Buscar dependencias faltantes

Si el diagnóstico identifica los IDs de mods faltantes, abre **Soluciones rápidas** y elige la búsqueda de dependencias en WAIFU. Los IDs ya están rellenados. Selecciona una versión de Minecraft y un cargador del índice antes de ejecutar la consulta. La búsqueda no instala ni modifica mods.

## Créditos

La búsqueda de mods por clase y su consulta GraphQL toman como referencia [MinecraftDiscordHelperBot, de ChiefArug](https://github.com/ChiefArug/MinecraftDiscordHelperBot/tree/main). El índice y la interfaz web oficial se ofrecen en [NeoForge WAIFU](https://waifu.neoforged.net).
