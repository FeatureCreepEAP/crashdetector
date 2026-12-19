# Error al cargar la configuración de Forge

## Qué indica

Forge no pudo leer un archivo de configuración, por ejemplo por datos truncados, un archivo vacío o un fallo al analizarlo. Cuando el registro proporciona el archivo y el `modid`, el diagnóstico los muestra; también puede listar archivos vacíos dentro de `config/`.

## Cómo investigarlo

1. Haz una copia de seguridad y revisa primero el archivo y `modid` identificados, junto con la excepción original.
2. Si el archivo está vacío o mal formado, restaura una copia válida o mueve solo ese archivo para que el mod genere uno nuevo.
3. Comprueba los cambios de configuración recientes y la compatibilidad del mod; no borres toda la carpeta `config/` sin respaldarla.