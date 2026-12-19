# Error al inicializar una entidad de ModLoaderMP

## Qué indica

ModLoaderMP no pudo crear una entidad personalizada registrada por un mod. Puede faltar la clase o el constructor esperado, o fallar la reflexión; la entidad no podrá aparecer correctamente.

## Cómo investigarlo

1. Busca el tipo de entidad y el mod que lo registra en las líneas cercanas del registro.
2. Comprueba que la versión del mod coincida con Minecraft y ModLoaderMP, y que cliente y servidor tengan las mismas versiones necesarias.
3. Actualiza o retira el mod responsable y reporta el error con la excepción completa a su autor.