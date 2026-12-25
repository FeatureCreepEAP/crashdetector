# Invalid ModLoader channel name

## What it indicates

A mod is registering a packet channel whose name exceeds the supported limit (fewer than 16 characters). This is a localised warning: it usually affects that mod's communication, not the entire installation.

## How to investigate

1. Look in the log for the channel and the mod registering it.
2. Update the mod to a compatible version; if the warning remains, report it to the author so the channel name can be shortened.
3. Check its multiplayer impact before changing other mods or server configuration.