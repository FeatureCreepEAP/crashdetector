# Rift cannot read `riftmod.json`

## What it indicates

Rift could not read a mod's `riftmod.json` manifest. The JAR may be named in the diagnostic. A missing, malformed, or incompatible manifest prevents Rift from loading that mod.

## How to investigate

1. Check that the named JAR is a complete download and contains a valid `riftmod.json`.
2. Verify that the JSON follows the format required by the Rift version and that its class names are correct.
3. Re-download the mod from its official source or contact its author if the manifest still fails.