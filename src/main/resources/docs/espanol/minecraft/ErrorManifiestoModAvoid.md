# Error en el manifiesto de un mod AvoidLib

## Qué indica

AvoidLib no pudo leer, validar o verificar el manifiesto de un mod. El archivo `.jar` aparece en el diagnóstico cuando el registro lo proporciona; esa es la primera pista para identificar el mod afectado.

## Cómo investigarlo

1. Comprueba que el archivo indicado sea un JAR válido y que no esté incompleto o dañado.
2. Verifica que el manifiesto use el esquema admitido por la versión instalada de AvoidLib.
3. Si falla la verificación de firmas, vuelve a obtener el mod desde su fuente oficial y no desactives la verificación como solución automática.
4. Actualiza o retira únicamente el archivo señalado y vuelve a probar el perfil.