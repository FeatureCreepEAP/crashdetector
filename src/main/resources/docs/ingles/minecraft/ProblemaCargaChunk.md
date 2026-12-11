# Chunk generation or loading failure

## What it indicates

This generic check recognizes chunk-generation failures, including `Exception generating new chunk` and the cause `Requested chunk unavailable during world generation`. It does not attribute the failure to a specific mod.

In the investigated log, Minecraft threw `IllegalStateException` from `WorldGenRegion.getChunk` while `ChunkGenerator.createReferences` generated structure references during world creation. This indicates that a generation operation requested a chunk unavailable in that region; the stack trace alone does not identify which structure or mod initiated the operation.

## How to investigate

1. Review the deepest exception and the first stack-trace frames to identify the failing generation step.
2. Check that Minecraft, the loader, its APIs, and world-generation mods use compatible versions.
3. In a test copy with a new world, temporarily disable world-generation mods or structure sets to isolate the trigger; keep required dependencies in place.
4. If the failure reproduces with one mod, share the full log, versions, and affected structure data. Do not conclude that an existing world is corrupt based only on this message.