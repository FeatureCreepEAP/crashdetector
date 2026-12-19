# Módulo Jackson faltante en Groovy Modloader

## Qué indica

Groovy Modloader informa que falta `com.fasterxml.jackson.core`, aunque otro módulo de Jackson lo requiere. El grafo de módulos de Java no puede resolverse y Minecraft puede no iniciar; el registro suele asociarlo con un mod que usa Groovy, como Valkyrien Skies.

## Cómo investigarlo

1. Revisa qué mod o componente aporta los módulos Jackson y confirma que todas sus dependencias estén presentes.
2. Actualiza el mod y Groovy Modloader como parte de un conjunto compatible con la versión del juego.
3. Usa archivos de la fuente oficial o del modpack; no añadas JAR aleatorios al classpath, porque pueden crear conflictos de módulos.