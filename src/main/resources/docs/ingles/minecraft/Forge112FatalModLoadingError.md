# Fatal mod-loading error in Forge 1.12

## What it indicates

Forge 1.12 explicitly reported that a mod threw a custom exception and the game would halt. This identifies the failure type, but is not enough to determine which mod caused it.

## How to investigate

1. Inspect the exception and nearby `Caused by:` blocks to find the error thrown by the mod.
2. If the log identifies a mod, class, or JAR, check its compatibility with Minecraft, Forge, and the other mods.
3. Try removing or updating the identified component; keep the full log if its origin is unclear.

This check recognizes only the explicit custom-mod-exception message. Generic loading-failure or startup-event summaries do not activate this diagnosis.