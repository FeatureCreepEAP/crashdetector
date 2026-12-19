# Excepción de hook en tiempo de ejecución en Canary/Neptune

## Qué indica

Un plugin lanzó una excepción mientras se ejecutaba un hook. El servidor puede continuar, pero la acción asociada a ese evento o hook puede fallar; no es necesariamente un fallo global de Canary.

## Cómo investigarlo

1. Revisa el stacktrace para identificar el plugin y el método que atendía el hook.
2. Comprueba si el fallo se repite con una acción concreta y actualiza el plugin a una versión compatible.
3. Comparte el stacktrace con el autor; desactiva temporalmente el plugin solo si el error compromete el servicio.