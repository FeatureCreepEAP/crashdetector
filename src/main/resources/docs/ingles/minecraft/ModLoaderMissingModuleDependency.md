# Missing ModLoader dependency

## What it indicates

A mod declares that it requires another mod that is not available. ModLoader cannot satisfy the dependency and may stop startup.

## How to investigate

1. The log usually names the mod requesting the dependency and the missing requirement; install that requirement for the same game version.
2. Check that the dependency is not disabled, duplicated, or installed in the wrong directory.
3. If no compatible requirement exists, update or remove the mod that depends on it.