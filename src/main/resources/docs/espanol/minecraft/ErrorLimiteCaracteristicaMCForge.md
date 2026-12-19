# Requisito de característica de Forge no satisfecho

## Qué indica

Forge moderno rechazó uno o más mods porque el entorno no cumple una característica declarada como requisito. La lista puede identificar los mods y la característica o versión exigida.

## Cómo investigarlo

1. Revisa la lista de `Failed to validate feature bounds for mods:` y localiza cada ID y requisito.
2. Comprueba el valor disponible en el registro, como la versión de Java o las capacidades gráficas del cliente.
3. Usa un entorno compatible o actualiza/retira el mod que declara el requisito incompatible.

Este error aparece en la validación de Forge moderno y detiene la carga; no es una advertencia sobre una característica opcional.