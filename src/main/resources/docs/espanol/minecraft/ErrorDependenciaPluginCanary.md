# Dependencia faltante de un plugin Canary/Neptune

## Qué indica

Un plugin declara una dependencia que Canary o Neptune no encuentra. Puede impedir que el plugin se cargue; el registro puede nombrar el plugin y la dependencia.

## Cómo investigarlo

1. Instala la dependencia indicada en una versión compatible y en el directorio de plugins del servidor.
2. Comprueba que su nombre o ID coincida exactamente con lo que declara el plugin y que no esté deshabilitada.
3. Si no hay una versión compatible, actualiza o retira el plugin que la requiere.