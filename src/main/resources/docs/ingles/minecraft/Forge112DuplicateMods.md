# Duplicate mods in Forge 1.12

## What it indicates

Forge 1.12 found multiple files registering the same mod. The exception or report may show the mod ID, the duplicate JARs, or both.

## How to investigate

1. Search for every JAR with the reported ID in `mods` and inside other JAR files.
2. Keep one compatible build of each mod and remove stale or repeated copies.
3. Restart and review the log if the conflict remains.

Do not remove Forge or Minecraft; the conflict is between duplicate mod files.