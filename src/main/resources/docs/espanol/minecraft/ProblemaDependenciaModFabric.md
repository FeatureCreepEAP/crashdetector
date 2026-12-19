# Dependencia incompatible de Fabric

## Qué indica

Fabric no puede completar el arranque cuando un mod declara una versión incompatible de Minecraft u otra dependencia obligatoria. Esta comprobación informa del requisito y de la versión presente sin asumir que un mod concreto siempre sea incompatible.

## Cómo investigarlo

1. Compara la versión requerida con la instalada y confirma qué componente nombra el informe.
2. Usa una versión del mod compatible con la versión exacta de Minecraft, o sustituye/desactiva el mod en una copia de la instancia.
3. Conserva las dependencias necesarias y vuelve a iniciar para confirmar que el resolvedor de Fabric ya no falla.