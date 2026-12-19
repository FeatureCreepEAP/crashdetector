# Fallo fatal de la JVM

## Qué indica

El encabezado `A fatal error has been detected by the Java Runtime Environment` indica que la máquina virtual de Java terminó de forma fatal y puede haber generado un informe nativo. Este diagnóstico es genérico: no atribuye la causa a un mod.

El encabezado no identifica por sí solo si el origen fue la JVM, una biblioteca nativa, un controlador o una interacción con el juego. La sección `Problematic frame` y el stack trace del informe son necesarios para investigar la causa.

## Cómo investigarlo

1. Conserva el archivo de informe `hs_err_pid*.log` y revisa `Problematic frame`, el hilo actual y los argumentos de JVM.
2. Comprueba las versiones de Java, Minecraft, el cargador y las bibliotecas nativas implicadas.
3. En una copia de la instancia, repite el inicio sin cambiar varias partes a la vez y conserva el informe completo.
4. No atribuyas el fallo a un mod concreto basándote únicamente en este encabezado.