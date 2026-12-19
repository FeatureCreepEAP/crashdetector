# Error de comando en Canary/Neptune

## Qué indica

Canary/Neptune no pudo registrar o preparar un comando. Puede faltar el comando padre, existir un comando duplicado o fallar el registro de los comandos del sistema.

## Cómo investigarlo

1. Busca el nombre del comando y los plugins que lo registran en las líneas cercanas.
2. Revisa conflictos de nombres y dependencias de comandos; actualiza los plugins que usan la API de comandos.
3. Si es un comando del sistema, comprueba los plugins y la configuración del servidor antes de cambiar registros manualmente.