# Error al cargar un mod con AvoidLib

## Qué indica

AvoidLib no pudo habilitar el mod o cargar una de sus clases. El registro puede incluir el archivo `.jar` o la clase afectada; si aparece, CrashDetector la muestra junto al diagnóstico. Si no aparece, no se puede atribuir el fallo a un mod concreto solo con esa línea.

## Cómo investigarlo

1. Revisa la causa más profunda (`Caused by`) y las primeras clases ajenas al juego en el stack trace.
2. Si se identifica un archivo o una clase, comprueba la versión y compatibilidad de ese mod con AvoidLib y Minecraft.
3. Prueba a actualizar o retirar únicamente ese mod en una copia del perfil y conserva sus dependencias requeridas.
4. Si el log no identifica el mod, no atribuyas el error a AvoidLib ni a un mod concreto sin revisar el stack trace completo.