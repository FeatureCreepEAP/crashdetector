# Fatal mod-loading error in modern Forge

## What it indicates

Modern Forge reported that it could not find a required system mod. This is a concrete loading cause, although the message alone may not identify which component is missing.

## How to investigate

1. Verify that the Forge installation and its libraries are complete and match the Minecraft version.
2. Review the report and nearby exceptions to identify the missing system mod.
3. Repair the installation before changing user mods; keep the full log if the missing component is unclear.

This check recognizes `Failed to find system mod:`. It does not treat pre-loading, container-construction, or lifecycle-event summaries as concrete causes.