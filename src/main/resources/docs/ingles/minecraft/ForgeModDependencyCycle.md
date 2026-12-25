# Forge mod dependency cycle

## What it indicates

Forge found a cycle in mod load ordering: a group of mods depends directly or indirectly on itself. Modern Forge may list the IDs and ordering relationships that form the cycle.

## How to investigate

1. Review the `Mod:` lines following `Mod Sorting failed - Detected Cycles:` and note the reported IDs.
2. Update the involved mods; a newer build may correct their dependency declarations.
3. If the cycle remains, remove or replace one mod in the group and try again.

This check also recognises Forge 1.12's sorting exception. Resolving it requires changing the mod set, not just manually reordering JAR files.