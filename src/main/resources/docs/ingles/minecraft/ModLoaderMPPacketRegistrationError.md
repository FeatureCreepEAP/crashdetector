# ModLoaderMP packet registration error

## What it indicates

ModLoaderMP could not register `Packet230ModLoader` through reflection. A missing or inaccessible API usually points to incompatible game, ModLoaderMP, or related mod versions; multiplayer communication may be unavailable.

## How to investigate

1. Check that the game and all mods using ModLoaderMP target the same version.
2. Inspect the full reflection exception in the log to identify the missing method or component.
3. Update or remove the incompatible mod; avoid mixing JARs from different ModLoaderMP versions.