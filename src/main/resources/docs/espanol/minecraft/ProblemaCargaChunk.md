# Fallo al generar o cargar chunks

## Qué indica

Esta detección genérica reconoce errores de generación de chunks, incluidos `Exception generating new chunk` y la causa `Requested chunk unavailable during world generation`. No atribuye el fallo a un mod concreto.

En el registro investigado, Minecraft lanzó `IllegalStateException` desde `WorldGenRegion.getChunk` mientras `ChunkGenerator.createReferences` generaba referencias de estructuras durante la creación del mundo. Esto indica que una operación de generación intentó obtener un chunk que no estaba disponible en esa región; el stack trace por sí solo no identifica qué estructura o mod inició la operación.

## Cómo investigarlo

1. Revisa la excepción más profunda y las primeras líneas del stack trace para encontrar el paso de generación que falló.
2. Comprueba que Minecraft, el cargador, sus APIs y los mods de generación de mundo sean versiones compatibles.
3. En una copia de prueba y con un mundo nuevo, desactiva temporalmente los mods o conjuntos de estructuras de generación para aislar el disparador; conserva las dependencias necesarias.
4. Si el fallo se reproduce con un mod aislado, comparte el registro completo, las versiones y los datos de las estructuras afectados. No concluyas que el mundo existente está corrupto basándote únicamente en este mensaje.