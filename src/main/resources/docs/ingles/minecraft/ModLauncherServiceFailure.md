# ModLauncher service failed to load

## What it indicates

ModLauncher reported that a service could not be loaded. The service name or identifier appears in the diagnostic and helps locate its provider or the responsible mod.

## How to investigate

1. Find the named service and its associated exception in the full log.
2. Check that its provider is installed and compatible with Minecraft, ModLauncher, and the active loader.
3. Update or remove the mod providing that service; if the cause is unclear, share the log with its author.