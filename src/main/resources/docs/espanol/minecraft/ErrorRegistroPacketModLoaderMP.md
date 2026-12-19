# Error al registrar paquetes de ModLoaderMP

## Qué indica

ModLoaderMP no pudo registrar `Packet230ModLoader` mediante reflexión. Una API ausente o inaccesible suele señalar versiones incompatibles del juego, ModLoaderMP o un mod relacionado; la comunicación multijugador puede quedar inutilizable.

## Cómo investigarlo

1. Comprueba que el juego y todos los mods que usan ModLoaderMP correspondan a la misma versión.
2. Busca en el registro la excepción de reflexión completa para identificar el método o componente ausente.
3. Actualiza o retira el mod incompatible; evita mezclar JAR de distintas versiones de ModLoaderMP.