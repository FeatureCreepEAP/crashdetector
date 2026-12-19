# Mods duplicados en ModLauncher

## Qué indica

ModLauncher detectó más de un mod con el mismo `modid`. El registro o el diagnóstico puede mostrar el ID y los archivos implicados. Algunas duplicaciones, incluida la de Crash Assistant, pueden detener el inicio.

## Cómo investigarlo

1. Compara los nombres de JAR y el `modid` indicado para localizar copias duplicadas o dos mods que colisionan.
2. Conserva una sola versión compatible de cada mod y elimina solo las copias duplicadas de la instancia.
3. Si mods distintos declaran el mismo ID, informa a sus autores; no edites los metadatos dentro del JAR manualmente.