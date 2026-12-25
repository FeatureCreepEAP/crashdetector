# Detección y diagnóstico de FeatureCreep

## Detección del cargador y carpeta de mods

Crash Detector busca los recursos de las clases de FeatureCreep en su propio cargador de clases y en el cargador de contexto del hilo, sin inicializar esas clases. Si el puente histórico y JBoss Modules están disponibles, intenta consultar al puente sus rutas de mods. Si el puente no existe o no se puede consultar por un problema de reflexión o vinculación de clases, usa `mods` en el directorio de la instancia. Así, el inventario no depende del puente histórico en Forge, NeoForge ni en los lanzadores vanilla.

## Inventario de mods y versión

- En archivos ZIP/JAR, el atributo de manifiesto `FeatureCreep-Mod-Id` basta para reconocer un mod que se declara solo de esa forma. También se reconocen recursos del cargador, descriptores de módulo, `modules.xml`, archivos `.mod`, `fcflat.properties` y el índice `META-INF/featurecreep/game.list`.
- Un archivo sin marcadores reconocidos ya no se clasifica automáticamente como mod de FeatureCreep. En mods desempaquetados, `fcflat.properties` en la raíz aporta la versión y el identificador (`FeatureCreep-Mod-Id`, o `modid` si la primera clave no existe); para los descriptores `.mod` de HOI4 se usa el lector de versión de ese formato.
- Para determinar la versión del cargador, Crash Detector consulta el índice `META-INF/featurecreep/game.list` y, si no obtiene una versión de él, el `pom.properties` de `com.asbestosstar:featurecreep-loader`. El índice enumera JAR del juego, no el instalador `vanilla.bin`. Si no hay una versión utilizable en los metadatos, puede recurrir al nombre del JAR. Cuando un texto contiene varios nombres reconocidos, se prioriza el nombre explícito de `featurecreep-loader` frente al de un módulo, un bootstrap o un paquete FPM. La versión del cargador no es la de Minecraft ni el clasificador `forge` o `neoforge`.

## Fallos reconocidos

Abre el diagnóstico para ver qué significa el mensaje y cómo actuar. Cuando el registro incluye un archivo, identificador o clase, consúltalo antes de cambiar la instalación.

- [Índice GAME vacío](docs://es/minecraft/ErrorIndiceGameVacioFeatureCreep.md)
- [Entrada GAME inválida o duplicada](docs://es/minecraft/ErrorEntradaGameInvalidaFeatureCreep.md)
- [Falta un JAR del juego](docs://es/minecraft/ErrorCargaGameAusenteFeatureCreep.md)
- [Envoltorio anidado en lugar del JAR del juego](docs://es/minecraft/ErrorEnvoltorioGameFeatureCreep.md)
- [No se pudo extraer FeatureCreep](docs://es/minecraft/ErrorExtraccionFeatureCreep.md)
- [Falta el entorno vanilla](docs://es/minecraft/ErrorEntornoVanillaFeatureCreep.md)
- [Metadatos de módulo inválidos o ilegibles](docs://es/minecraft/ErrorMetadatosFeatureCreep.md)
- [Identificador de mod duplicado](docs://es/minecraft/ErrorIdDuplicadoFeatureCreep.md)
- [Falló la búsqueda de mods](docs://es/minecraft/ErrorDescubrimientoFeatureCreep.md)
- [Falló la transformación de una clase](docs://es/minecraft/ErrorTransformacionFeatureCreep.md)
- [El transformador renombró una clase](docs://es/minecraft/ErrorClaseRenombradaFeatureCreep.md)
- [Opciones de instalación incompatibles](docs://es/minecraft/ErrorOpcionesInstalacionFeatureCreep.md)
- [Falló la instalación](docs://es/minecraft/ErrorInstalacionFeatureCreep.md)
- [Cantidad incorrecta de proveedores de Mixin](docs://es/minecraft/ErrorProveedorMixinFeatureCreep.md)
- [No coincide la suma de comprobación](docs://es/minecraft/ErrorIntegridadFeatureCreep.md)
- [Advertencia de conexión a HotSpot](docs://es/minecraft/AdvertenciaHotSpotAttachFeatureCreep.md)
- [Error de dependencia](docs://es/minecraft/ErrorDependenciaModuloFeatureCreep.md)
- [Error de versión](docs://es/minecraft/ErrorVersionModuloFeatureCreep.md)
- [Error de inicialización de Mixin](docs://es/minecraft/ErrorMixinBootstrapFeatureCreep.md)
