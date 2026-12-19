# Falta el grupo predeterminado de HMod

## Qué indica

HMod no encuentra un grupo de permisos marcado como predeterminado en su base de datos. Los jugadores nuevos podrían quedar sin grupo y fallar operaciones de permisos o comandos.

## Cómo investigarlo

1. Revisa la configuración y la tabla de grupos que usa HMod; crea o marca un grupo predeterminado siguiendo el formato admitido.
2. Confirma que HMod esté conectado a la base de datos correcta y que pueda leer sus tablas.
3. Haz una copia de seguridad antes de modificar datos; no borres la base para resolver la ausencia del grupo.