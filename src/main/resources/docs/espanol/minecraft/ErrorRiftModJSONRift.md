# Rift no puede leer `riftmod.json`

## Qué indica

Rift no pudo leer el manifiesto `riftmod.json` de un mod. El archivo JAR puede mostrarse en el diagnóstico. Un manifiesto ausente, mal formado o incompatible impide que Rift cargue ese mod.

## Cómo investigarlo

1. Comprueba que el JAR indicado sea una descarga completa y que contenga un `riftmod.json` válido.
2. Verifica que el JSON respete el formato exigido por la versión de Rift y que sus nombres de clases sean correctos.
3. Obtén de nuevo el mod desde su fuente oficial o consulta al autor si el manifiesto sigue fallando.