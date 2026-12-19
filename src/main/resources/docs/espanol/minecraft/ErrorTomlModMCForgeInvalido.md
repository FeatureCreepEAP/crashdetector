# Archivo `mods.toml` inválido en Forge

## Qué indica

Forge no pudo analizar el archivo `mods.toml` de un candidato a mod. El registro suele nombrar el JAR afectado y puede señalar un error de sintaxis o una configuración incorrecta.

## Cómo investigarlo

1. Identifica el JAR mencionado junto a `contains a corrupt or misconfigured toml` o `contains broken toml`.
2. Sustituye el archivo por una descarga íntegra y compatible con la versión instalada de Minecraft y Forge.
3. Si es un mod propio, valida la sintaxis TOML y los campos requeridos en `META-INF/mods.toml`.

No edites el archivo dentro del JAR de otro mod; informa el problema al autor si una copia limpia continúa fallando.