# Clase listener faltante en Rift

## Qué indica

Rift no pudo encontrar la clase listener que un mod declara. Si la clase no está dentro del mod o el nombre del manifiesto es incorrecto, Rift no podrá inicializar el mod.

## Cómo investigarlo

1. Busca el nombre completo de la clase en el registro y confirma a qué mod pertenece.
2. Comprueba que el JAR esté completo y que el manifiesto `riftmod.json` use el nombre correcto, incluidas mayúsculas y paquetes.
3. Reinstala una copia oficial compatible o informa al autor con el mensaje y el stacktrace.