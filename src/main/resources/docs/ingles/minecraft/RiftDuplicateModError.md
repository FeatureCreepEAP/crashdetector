# Duplicate mod ID in Rift

## What it indicates

Rift found two mods with the same ID. The ID or JAR filenames may be shown in the diagnostic; Rift cannot load both mods under that ID and may stop startup.

## How to investigate

1. Check the displayed IDs and filenames to identify the two copies or mods involved.
2. Keep one compatible version for each ID and remove the duplicate copy from the mods folder.
3. If distinct mods share an ID, report it to their authors; do not edit the ID inside a JAR manually.