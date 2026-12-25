# Envoltorio anidado en lugar del JAR del juego

Una entrada GAME señala a otro envoltorio de arranque en lugar del JAR interno esperado.

**En el registro:** `Nested host wrapper, expected GAME jar:`

## Qué hacer

Usa la distribución correcta para el lanzador o cargador de tu instancia. Si empaquetas FeatureCreep, corrige el índice para apuntar al JAR interno y no a otro envoltorio.

[Volver a la guía de FeatureCreep](docs://es/minecraft/DeteccionFeatureCreep.md)
