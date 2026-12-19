# Missing mod license in modern Forge

## What it indicates

Modern Forge rejected a mod file because it could not find the required license information. The message may include the affected JAR name.

## How to investigate

1. Check which file is named after `Missing License Information in file`.
2. Update the mod to a build that includes its license metadata.
3. If you develop the mod, fill in the `license` field in `META-INF/mods.toml` with the applicable license.

Do not invent a license for a third-party mod; ask its author for a corrected build.