# Invalid `mods.toml` file in Forge

## What it indicates

Forge could not parse a mod candidate's `mods.toml` file. The log usually names the affected JAR and may point to a syntax error or invalid configuration.

## How to investigate

1. Identify the JAR named next to `contains a corrupt or misconfigured toml` or `contains broken toml`.
2. Replace it with an intact download compatible with the installed Minecraft and Forge versions.
3. For your own mod, validate TOML syntax and required fields in `META-INF/mods.toml`.

Do not edit another mod's JAR in place; report the issue to its author if a clean copy still fails.