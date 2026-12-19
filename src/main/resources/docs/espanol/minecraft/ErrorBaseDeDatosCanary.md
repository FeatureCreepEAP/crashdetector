# Error de base de datos en Canary/Neptune

## Qué indica

Canary o Neptune no pudo abrir o usar una base de datos. Funciones como grupos, jugadores, kits o baneos pueden fallar aunque el servidor siga activo.

## Cómo investigarlo

1. Comprueba el adaptador y la configuración de conexión; para SQLite, revisa que la ruta sea escribible y tenga espacio disponible.
2. Examina la excepción de base de datos para distinguir un problema de acceso, esquema o archivo dañado.
3. Haz una copia de seguridad antes de reparar o migrar datos y no publiques credenciales.