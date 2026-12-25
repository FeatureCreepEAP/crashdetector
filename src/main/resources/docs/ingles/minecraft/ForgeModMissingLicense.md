# Missing mod licence in modern Forge

## What it indicates

Modern Forge rejected a mod file because it could not find the required licence information. The message may include the affected JAR name.

## How to investigate

1. Check which file is named after `Missing License Information in file`.
2. Update the mod to a build that includes its licence metadata.
3. If you develop the mod, fill in the `license` field in `META-INF/mods.toml` with the applicable licence.

Do not invent a licence for a third-party mod; ask its author for a corrected build.