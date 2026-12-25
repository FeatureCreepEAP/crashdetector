# Dependencias de módulos no resueltas en FeatureCreep

## Qué indica

FeatureCreep no pudo resolver las dependencias entre módulos: puede faltar un requisito o existir una dependencia cíclica. Los IDs de módulos que aparezcan en el diagnóstico ayudan a localizar el conjunto afectado.

## Cómo investigarlo

1. Comprueba los módulos nombrados y verifica que estén instalados en versiones compatibles con el juego y entre sí.
2. Actualiza o retira el módulo que declara el requisito faltante; para ciclos, consulta a los autores sobre el orden o la compatibilidad necesaria.
3. No añadas dependencias al azar: usa las versiones y fuentes oficiales indicadas por el modpack o sus autores.

[Volver a la guía de detección de FeatureCreep](docs://es/minecraft/DeteccionFeatureCreep.md)
