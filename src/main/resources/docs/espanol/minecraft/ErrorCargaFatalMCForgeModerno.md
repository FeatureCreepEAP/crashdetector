# Error fatal de carga en Forge moderno

## Qué indica

Forge moderno informó que no pudo encontrar un mod de sistema requerido. Es una causa concreta de carga; el mensaje por sí solo no identifica el componente que falta.

## Cómo investigarlo

1. Comprueba que la instalación de Forge y sus bibliotecas esté completa y corresponda a la versión de Minecraft.
2. Revisa el informe y las excepciones cercanas para identificar el mod de sistema que falta.
3. Repara la instalación antes de cambiar mods de usuario; conserva el registro completo si el elemento no queda identificado.

La comprobación reconoce `Failed to find system mod:`. No interpreta los resúmenes de precarga, construcción de contenedores o eventos del ciclo de vida como causas concretas.