# ModLoaderMP custom entity initialisation error

## What it indicates

ModLoaderMP could not create a custom entity registered by a mod. The class or expected constructor may be missing, or reflection may have failed; the entity will not spawn correctly.

## How to investigate

1. Look for the entity type and the registering mod in the surrounding log lines.
2. Check that the mod matches Minecraft and ModLoaderMP, and that client and server have the same required versions.
3. Update or remove the responsible mod and report the full exception to its author.