# Error de conexión MySQL en HMod

## Qué indica

HMod no pudo obtener una conexión con la base de datos MySQL configurada. Las funciones que dependen de esa base, como grupos y datos de jugadores, pueden fallar aunque el servidor siga ejecutándose.

## Cómo investigarlo

1. Confirma que el servidor MySQL esté disponible y que HMod apunte al host, puerto y base correctos.
2. Revisa las credenciales y el controlador JDBC configurado sin compartir contraseñas en registros o informes públicos.
3. Comprueba los detalles de `SQLException` en el registro; restaura la base desde una copia segura si también hay indicios de corrupción.