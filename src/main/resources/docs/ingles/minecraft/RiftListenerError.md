# Rift listener class not found

## What it indicates

Rift could not find the listener class declared by a mod. If the class is absent from the mod or the manifest names it incorrectly, Rift cannot initialise that mod.

## How to investigate

1. Find the fully qualified class name in the log and determine which mod owns it.
2. Check that the JAR is complete and that `riftmod.json` uses the correct name, including package and capitalization.
3. Reinstall a compatible official copy or report the message and stack trace to the author.