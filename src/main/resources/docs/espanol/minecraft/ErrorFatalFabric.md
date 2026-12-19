# Error fatal de inicio de Fabric

Fabric muestra `A mod crashed on startup!` cuando falla fatalmente la inicialización temprana de un mod y detiene el arranque. Este mensaje es el resumen del fallo, no identifica por sí solo un culpable.

## Qué hacer

- Revisa `latest.log` desde el primer `Caused by` y localiza el fallo concreto de inicialización.
- Si CrashDetector muestra un proveedor o mod, Fabric lo nombró explícitamente. Si no muestra ninguno, el marcador general no basta para atribuir la causa.
- Comprueba la compatibilidad del mod identificado con Minecraft, Fabric Loader y Fabric API; actualízalo o retíralo temporalmente para confirmar.
- Los errores detallados de entrypoint tienen su propio diagnóstico; comparte el registro completo si la causa no aparece.