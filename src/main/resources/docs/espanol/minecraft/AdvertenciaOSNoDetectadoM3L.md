# M3L no reconoce el sistema operativo

## Qué indica

El registro del instalador identifica una plataforma que M3L no reconoce. Es una advertencia: el instalador podría continuar, pero elegir rutas o archivos nativos incorrectos puede causar problemas en ese sistema.

## Cómo investigarlo

1. Comprueba el valor de sistema operativo que aparece en el registro y confirma que corresponda a tu plataforma.
2. Busca una versión o guía de M3L que declare soporte para ese sistema; informa al proyecto si no lo reconoce.
3. No fuerces `os.name` como solución general: puede hacer que Java seleccione bibliotecas nativas incompatibles.