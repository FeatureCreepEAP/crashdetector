# Error al leer el perfil JSON de M3L

## Qué indica

M3L no pudo leer o actualizar sus instalaciones en `launcher_profiles.json`. El archivo puede estar dañado, bloqueado o no ser accesible para el instalador.

## Cómo investigarlo

1. Cierra el launcher y cualquier proceso que pueda estar modificando el archivo.
2. Haz una copia de seguridad y valida el JSON antes de repararlo; comprueba también los permisos de lectura y escritura del directorio.
3. Reintenta M3L con la instalación correcta del launcher y consulta el registro completo si falla de nuevo.