# Incompatible Fabric dependency

## What it indicates

Fabric cannot complete startup when a mod declares an incompatible Minecraft version or another required dependency. This check reports the requirement and installed version without assuming that any particular mod is always incompatible.

## How to investigate

1. Compare the required version with the installed version and confirm which component the report names.
2. Use a mod version compatible with the exact Minecraft version, or replace/disable the mod in a copy of the instance.
3. Keep required dependencies and retry startup to confirm that Fabric's resolver no longer fails.