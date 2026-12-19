# Plugin no válido en Canary/Neptune

## Qué indica

Canary o Neptune no pudo cargar un plugin por un JAR o descriptor inválido, o porque no encuentra su clase principal. El archivo afectado puede aparecer en el diagnóstico.

## Cómo investigarlo

1. Comprueba que el JAR indicado sea completo y tenga un descriptor y una clase principal válidos para Canary/Neptune.
2. Verifica que el plugin sea compatible con la versión del servidor y que estén instaladas sus dependencias requeridas.
3. Vuelve a obtenerlo de una fuente oficial o consulta al autor con la excepción completa.