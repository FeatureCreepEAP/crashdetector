# Missing mod dependencies in Forge 1.12

## What it indicates

Forge 1.12 could not load one or more mods because required dependencies are missing. The log usually identifies the dependent mod and what it needs.

## How to investigate

1. Review the `Missing Mods:` entries and note the requested IDs and versions.
2. Install the dependency built for the same Minecraft and Forge versions.
3. If no compatible dependency exists, update or remove the mod that requires it.

Do not install multiple versions of the same dependency; that can cause a duplicate-mod conflict.