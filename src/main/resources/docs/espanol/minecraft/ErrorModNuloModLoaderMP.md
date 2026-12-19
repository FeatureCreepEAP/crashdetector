# Mod nulo al usar ModLoaderMP

## Qué indica

Una llamada de ModLoaderMP recibió `null` donde debía recibir una instancia de `BaseModMp`, normalmente al enviar un paquete o una tecla. Esto apunta a un error en el mod que realiza la llamada.

## Cómo investigarlo

1. Identifica el mod y la acción que preceden al mensaje `baseModMp cannot be null`.
2. Actualiza ese mod a una versión compatible con Minecraft y ModLoaderMP.
3. Si persiste, informa al autor del mod; no es necesario reinstalar todos los mods para corregir una referencia nula.