# Incompatible mods in Fabric

## What it indicates

This check detects fatal incompatibilities reported by Fabric during dependency resolution, including modern lines that show a readable mod name and its ID in parentheses. The error prevents the server from completing startup.

## How to investigate

1. Review both mod IDs and the incompatible constraints or versions reported by Fabric.
2. Update, replace, or disable one of the mods in a copy of the instance; keep required dependencies in place.
3. Retry startup and confirm that Fabric no longer reports the conflict.

The diagnosis is generic; it does not assume that any particular mod is always incompatible with another.