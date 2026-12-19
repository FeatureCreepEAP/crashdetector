# Error fatal al cargar mods en NeoForge

Este diagnóstico solo se activa ante una sección de informe `Mod loading issue for: <id>`, que identifica explícitamente el mod al que NeoForge atribuye un problema de carga. No convierte los resúmenes generales de `ModLoadingException` en diagnósticos específicos.

## Qué hacer

- Revisa `latest.log` y el informe `crash-reports/*-fml.txt` para ver el mensaje de fallo y la sección de cada mod.
- Si CrashDetector muestra uno o más IDs, esos son los mods que NeoForge identificó explícitamente; si no muestra ninguno, el registro no proporcionó un ID atribuible.
- Actualiza o retira temporalmente los mods identificados y comprueba que sus versiones coincidan con Minecraft y NeoForge.
- Los resúmenes `Mod loading has failed` o `Mod loading failures have occurred` no bastan para activar este diagnóstico; revisa el informe completo para localizar una sección de mod concreta.