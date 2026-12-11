# Error al cargar una función de datapack

## Qué indica

Esta detección genérica reconoce `Failed to load function` cuando Minecraft no puede analizar o registrar una función durante la carga de recursos. La función indicada puede quedar inutilizable aunque el servidor continúe iniciando; el nombre del recurso no demuestra por sí solo qué mod o datapack es responsable.

En un registro de prueba, una función falló porque hacía referencia al predicado `ss_lib:is/descending`, que no estaba registrado. Esto es un ejemplo de referencia ausente, no una regla específica para ese datapack.

## Cómo investigarlo

1. Revisa las líneas `Caused by` y el mensaje de análisis de comando para identificar el recurso que falta o no es válido.
2. Comprueba que los datapacks y sus dependencias sean compatibles con la versión exacta de Minecraft y que los recursos requeridos estén cargados.
3. En una copia del mundo, actualiza o desactiva temporalmente el datapack que contiene la función y vuelve a cargar los recursos.
4. Si el servidor inicia, recuerda que la función indicada puede seguir sin funcionar aunque no haya un cierre completo.