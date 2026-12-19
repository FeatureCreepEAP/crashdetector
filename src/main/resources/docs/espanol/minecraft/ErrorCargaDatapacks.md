# Fallo fatal al cargar datapacks

## Qué indica

El mensaje `Failed to load datapacks, can't proceed with server load` indica que Minecraft abortó el arranque durante la carga de datapacks. La comprobación es genérica y no atribuye la causa a ningún mod.

El mensaje es solo el envoltorio del fallo; la excepción más profunda y sus primeras líneas de stack trace contienen la causa concreta. Entre las posibilidades están una referencia de tag ausente, un codec de receta que no puede codificar un resultado o registros de mundo incompatibles.

## Cómo investigarlo

1. Revisa la primera excepción `Caused by` y las primeras clases ajenas a Minecraft en el stack trace.
2. Comprueba los recursos, datapacks y versiones de mods que participan en ese registro.
3. En una copia de prueba, desactiva o actualiza solo los candidatos indicados por el stack trace; conserva las dependencias necesarias.
4. No atribuyas el error a un mod concreto basándote únicamente en el mensaje envolvente.