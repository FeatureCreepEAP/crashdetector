# Ciclo de dependencias de mods en Forge

## Qué indica

Forge detectó un ciclo en el orden de carga: un grupo de mods depende directa o indirectamente de sí mismo. La versión moderna puede listar los IDs y las relaciones de orden que forman el ciclo.

## Cómo investigarlo

1. Revisa las líneas `Mod:` que siguen a `Mod Sorting failed - Detected Cycles:` y anota los IDs nombrados.
2. Actualiza los mods implicados; una versión nueva puede corregir sus declaraciones de dependencias.
3. Si el ciclo persiste, retira o sustituye uno de los mods del grupo y vuelve a probar.

El detector también reconoce la excepción de ordenamiento de Forge 1.12. La solución requiere cambiar el conjunto de mods, no solo el orden manual de los JAR.