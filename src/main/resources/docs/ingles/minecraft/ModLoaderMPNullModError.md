# Null mod passed to ModLoaderMP

## What it indicates

A ModLoaderMP call received `null` where a `BaseModMp` instance was expected, usually while sending a packet or key. This points to a bug in the mod making the call.

## How to investigate

1. Identify the mod and action immediately before `baseModMp cannot be null`.
2. Update that mod to a version compatible with Minecraft and ModLoaderMP.
3. If it persists, report it to the mod author; reinstalling every mod is not needed to fix a null reference.