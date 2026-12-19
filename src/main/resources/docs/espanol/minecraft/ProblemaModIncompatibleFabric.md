# Mods incompatibles en Fabric

## Qué indica

Esta comprobación detecta las incompatibilidades fatales que Fabric informa durante la resolución de dependencias, incluidas las líneas modernas que muestran el nombre legible del mod y su ID entre paréntesis. El error impide que el servidor complete el arranque.

## Cómo investigarlo

1. Revisa los IDs de ambos mods y las restricciones o versiones incompatibles indicadas por Fabric.
2. Actualiza, reemplaza o desactiva uno de los mods en una copia de la instancia; conserva las dependencias requeridas.
3. Vuelve a iniciar y confirma que Fabric ya no informa del conflicto.

El diagnóstico es genérico: no asume que un mod concreto sea siempre incompatible con otro.