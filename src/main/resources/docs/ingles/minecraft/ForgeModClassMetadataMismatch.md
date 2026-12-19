# Forge mod classes and metadata do not match

## What it indicates

Forge found mod classes or declarations that do not match `mods.toml`: a declared class may be missing, or mod classes may have no corresponding metadata. The log may include the affected classes or IDs.

## How to investigate

1. Review the classes and IDs listed after the error and locate the involved JAR.
2. Re-download or update that mod so the JAR and `META-INF/mods.toml` come from the same build.
3. If you develop the mod, verify that each `@Mod` class and declared ID match.

Do not combine files from different builds or rename classes inside the JAR.