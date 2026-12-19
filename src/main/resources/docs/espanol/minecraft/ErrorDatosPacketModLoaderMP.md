# Paquete de ModLoaderMP supera el tamaño permitido

## Qué indica

Un paquete de ModLoaderMP contiene más datos de los que permite el protocolo (límite de 65 535 elementos o caracteres, según el campo). La conexión multijugador puede fallar cuando el mod intenta enviarlo.

## Cómo investigarlo

1. Comprueba qué mod estaba enviando el paquete y actualízalo en cliente y servidor a versiones compatibles.
2. Si el problema continúa, comparte el registro con el autor del mod: el contenido enviado puede necesitar dividirse o limitarse.
3. No intentes aumentar el límite localmente; ambos extremos deben usar un formato de paquete compatible.