# Firma de hook incorrecta en Canary/Neptune

## Qué indica

Canary/Neptune encontró un método de hook con parámetros o tipos incompatibles. Los métodos anotados como manejadores deben ajustarse a la API de hooks de la versión instalada, de lo contrario el plugin puede no cargarse.

## Cómo investigarlo

1. Localiza la clase y el método del hook en el stacktrace del plugin.
2. Compara su firma con la documentación de la API de Canary/Neptune correspondiente a esa versión.
3. Actualiza el plugin o informa a su autor; no cambies la API del servidor para ocultar el error.