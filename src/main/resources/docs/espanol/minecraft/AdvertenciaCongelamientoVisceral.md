# Error de congelamiento de Visceral

El vigilante de congelamientos de Visceral registró que Minecraft no dibujó ningún fotograma durante el intervalo indicado. Si el cliente no completa las actualizaciones de pantalla, el mundo parece congelado y puede dejar de responder a las entradas; si el bloqueo no se resuelve, el juego puede requerir un cierre forzado o terminar inesperadamente. Este diagnóstico comunica el fallo visible y su duración, no copia las pilas de hilos en el mensaje.

El registro original conserva la captura de los hilos tomada durante la pausa. Esa captura puede ayudar a localizar una llamada bloqueada o una espera por un bloqueo, pero por sí sola no demuestra qué mod causó el problema ni que Visceral sea responsable.

## Qué hacer

- Revisa los estados y las pilas de hilos de la captura en `latest.log`, en especial las operaciones repetidas, esperas prolongadas y bloqueos.
- Compara capturas de varios congelamientos. Una misma pila que vuelve a aparecer puede señalar dónde se detiene el trabajo, pero no prueba por sí sola que el mod nombrado sea culpable.
- Si vuelve a ocurrir, guarda y comparte el registro completo para incluir la captura original y el contexto anterior y posterior al bloqueo.
- Si el juego se recuperó, el registro confirma una pausa, no necesariamente un cierre inesperado. Si no responde, espera brevemente y luego cierra el cliente; actualiza o prueba los mods relacionados solo después de conservar el registro.