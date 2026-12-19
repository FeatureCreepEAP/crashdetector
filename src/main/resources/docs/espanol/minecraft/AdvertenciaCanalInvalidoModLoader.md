# Nombre de canal no válido en ModLoader

## Qué indica

Un mod intenta registrar un canal de paquetes cuyo nombre supera el límite admitido (menos de 16 caracteres). Es una advertencia localizada: normalmente afecta la comunicación de ese mod, no toda la instalación.

## Cómo investigarlo

1. Busca en el registro el canal y el mod que lo registra.
2. Actualiza el mod a una versión compatible; si el aviso persiste, informa al autor para que acorte el nombre del canal.
3. Comprueba el efecto en multijugador antes de modificar otros mods o la configuración del servidor.