# Dependencia faltante en ModLoader

## Qué indica

Un mod declara que necesita otro mod que no está disponible. ModLoader no puede satisfacer la dependencia y puede detener el inicio.

## Cómo investigarlo

1. El registro suele indicar el mod que solicita la dependencia y el nombre que falta; instala ese requisito para la misma versión del juego.
2. Comprueba que la dependencia no esté deshabilitada, duplicada o instalada en una carpeta incorrecta.
3. Si no existe una versión compatible del requisito, actualiza o retira el mod que lo exige.