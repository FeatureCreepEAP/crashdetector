# Error fatal durante el arranque de LaunchWrapper

## Qué indica

Este diagnóstico solo se activa cuando el registro contiene el mensaje explícito `Unable to launch` de LaunchWrapper. Indica que LaunchWrapper abortó su flujo de inicio, por lo que Minecraft no llegó a completar el arranque.

Una traza que solo contiene `net.minecraft.launchwrapper.Launch` o una excepción de hilo principal no produce este diagnóstico específico; esos errores se muestran mediante el analizador general de trazas. El mensaje `Unable to launch` confirma el fallo del inicio, pero no identifica por sí solo la causa raíz: puede ser un mod, Minecraft o una incompatibilidad de Java.

## Cómo investigarlo

1. Revisa la excepción y los bloques `Caused by:` próximos al mensaje `Unable to launch` para encontrar el primer fallo y su causa más profunda.
2. Si la causa menciona una clase de mod, identifica el JAR que la proporciona y verifica su compatibilidad con Minecraft, Forge y Java.
3. Si la causa menciona `AppClassLoader` y `URLClassLoader`, confirma que la versión de Java sea compatible con esa versión antigua de Minecraft/LaunchWrapper; algunas versiones antiguas requieren Java 8.
4. Un mensaje aislado `A critical problem occurred registering the ASM transformer class` no se considera fatal por sí solo: LaunchWrapper captura esa excepción y continúa. Busca el mensaje explícito de fallo de inicio o usa el analizador general de trazas para el cierre posterior.