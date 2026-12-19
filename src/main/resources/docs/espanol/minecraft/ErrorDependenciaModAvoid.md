# Error al descargar dependencias de AvoidLib

## Qué indica

AvoidLib no pudo descargar una dependencia Maven necesaria para un mod. Si el log nombra el mod solicitante, CrashDetector muestra ese nombre junto al diagnóstico.

## Cómo investigarlo

1. Comprueba la conexión y si el repositorio Maven indicado está disponible.
2. Revisa qué mod solicitó la dependencia y confirma que esa versión sea compatible con AvoidLib.
3. Reintenta la descarga desde una conexión confiable; evita instalar JAR de dependencias de fuentes no verificadas.
4. Si el problema continúa, consulta el stack trace y los registros de red antes de cambiar otros mods.