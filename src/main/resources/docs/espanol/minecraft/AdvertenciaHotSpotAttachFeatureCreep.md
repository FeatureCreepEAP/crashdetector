# FeatureCreep no pudo adjuntar el agente HotSpot

## Qué indica

FeatureCreep no pudo adjuntar su agente a la JVM actual. Es una advertencia: el juego puede continuar, aunque las funciones de instrumentación y los mods que dependen de ellas podrían no funcionar.

## Cómo investigarlo

1. Comprueba las líneas del registro para conocer la plataforma y la excepción del intento de adjunción.
2. Verifica que la JVM admita la adjunción dinámica y que las restricciones del sistema o del contenedor no la bloqueen.
3. Si los mods cargan correctamente y no necesitan instrumentación, no es necesario tratar este aviso como un crash; informa al autor si una función requerida falta.

[Volver a la guía de detección de FeatureCreep](docs://es/minecraft/DeteccionFeatureCreep.md)
