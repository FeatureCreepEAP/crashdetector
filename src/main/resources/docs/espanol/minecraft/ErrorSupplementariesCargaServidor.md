# Fallo fatal de Supplementaries durante la carga del servidor

## Qué indica

Esta comprobación específica solo se activa cuando el stack trace incluye `FireBehaviorsManager.registerBehaviors` de Supplementaries. Un mensaje genérico de fallo al cargar datapacks no basta para atribuir la causa a este mod.

## Cómo investigarlo

1. Revisa la excepción más profunda y confirma que el frame de `FireBehaviorsManager.registerBehaviors` aparece en el mismo stack trace.
2. Comprueba la compatibilidad de Minecraft, el cargador, Supplementaries y sus dependencias.
3. En una copia de la instancia, prueba una versión compatible o desactiva temporalmente Supplementaries y vuelve a iniciar.
4. Si el frame específico no aparece, usa el mensaje de error genérico de carga de datapacks y no atribuyas el fallo a Supplementaries.