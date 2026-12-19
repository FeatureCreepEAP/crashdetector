# Error al cargar un plugin de HMod

## Qué indica

HMod no pudo encontrar el archivo JAR de un plugin o se produjo una excepción al cargarlo. El nombre del plugin o del archivo puede aparecer en el diagnóstico; ese plugin puede quedar desactivado aunque el servidor continúe.

## Cómo investigarlo

1. Comprueba que el JAR indicado exista en `plugins/`, sea legible y proceda de una fuente confiable.
2. Revisa la excepción asociada para detectar una clase o dependencia faltante y confirma la compatibilidad con la versión de HMod y del servidor.
3. Actualiza o retira únicamente el plugin afectado y reinicia para comprobar el resultado.