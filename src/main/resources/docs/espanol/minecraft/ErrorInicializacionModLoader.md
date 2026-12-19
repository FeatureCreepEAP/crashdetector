# Error de inicialización de ModLoader

## Qué indica

ModLoader no pudo inicializarse y el juego puede detenerse antes de cargar los mods. El registro puede identificar el mod relacionado, pero la causa concreta suele aparecer en las líneas anteriores.

## Cómo investigarlo

1. Examina la excepción inmediatamente anterior a `ModLoader has failed to initialize`.
2. Comprueba la compatibilidad de Minecraft, ModLoader y el mod nombrado en el diagnóstico.
3. Prueba con la versión correcta o retira temporalmente solo el mod identificado; evita cambiar varios componentes a la vez.