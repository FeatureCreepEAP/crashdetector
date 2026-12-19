# Forge 1.12 Minecraft version mismatch

## What it indicates

Forge 1.12 found that a mod does not support the installed Minecraft version. The log may include the responsible mod ID or name.

## How to investigate

1. Check which Minecraft and Forge versions the named mod requires.
2. Install a mod build compatible with this instance or remove that mod.
3. Do not mix mod files intended for different Minecraft versions.

Detection requires Forge's version exception in the log; it does not determine by itself whether the mod or instance was configured incorrectly.