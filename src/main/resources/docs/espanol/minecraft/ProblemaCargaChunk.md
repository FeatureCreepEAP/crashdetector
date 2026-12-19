# Fallo al generar o cargar chunks

## Qué indica

Esta detección genérica reconoce errores de generación de chunks, incluidos `Exception generating new chunk`, `Requested chunk unavailable during world generation` y `Feature order cycle found`. No atribuye el fallo a un mod concreto.

En los registros investigados, Minecraft lanzó `IllegalStateException` durante la generación del mundo, tanto al solicitar un chunk no disponible como al detectar un ciclo en el orden de características de biomas. Estos mensajes no demuestran que el mundo existente esté corrupto ni identifican por sí solos qué estructura, bioma o mod inició el problema.

## Cómo investigarlo

1. Revisa la excepción más profunda y las primeras líneas del stack trace para encontrar el paso de generación que falló.
2. Comprueba que Minecraft, el cargador, sus APIs y los mods de generación de mundo sean versiones compatibles.
3. En una copia de prueba y con un mundo nuevo, desactiva temporalmente los mods de biomas o generación para aislar el conflicto; conserva las dependencias necesarias.
4. No borres chunks ni el mundo hasta confirmar que los datos guardados sean la causa; un ciclo de orden de características normalmente apunta a registros incompatibles durante la generación.