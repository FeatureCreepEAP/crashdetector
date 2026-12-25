# Chunk generation or loading failure

## What it indicates

This generic check recognises chunk-generation failures, including `Exception generating new chunk`, `Requested chunk unavailable during world generation`, and `Feature order cycle found`. It does not attribute the failure to a specific mod.

The investigated logs show Minecraft throwing `IllegalStateException` during world generation, both when requesting an unavailable chunk and when detecting a biome feature-order cycle. These messages do not prove that an existing world is corrupt or identify which structure, biome, or mod initiated the problem.

## How to investigate

1. Review the deepest exception and the first stack-trace frames to identify the failing generation step.
2. Check that Minecraft, the loader, its APIs, and world-generation mods use compatible versions.
3. In a test copy with a new world, temporarily disable biome or world-generation mods to isolate the conflict; keep required dependencies in place.
4. Do not delete chunks or the world until saved data is confirmed as the cause; a feature-order cycle usually points to incompatible registrations during generation.