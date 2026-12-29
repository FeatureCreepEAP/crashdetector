# Unresolved module dependencies in FeatureCreep

## What it indicates

FeatureCreep could not resolve the module dependencies: a requirement may be missing or dependencies may form a cycle. Module IDs shown in the diagnostic help identify the affected set.

## How to investigate

1. Check the named modules and verify that they are installed in versions compatible with the game and with each other.
2. Update or remove the module that declares the missing requirement; for cycles, ask the authors about required ordering or compatibility.
3. Do not add arbitrary dependencies; use the versions and sources specified by the modpack or authors.

If the log identifies the missing dependency by ID, open **Find missing mods with WAIFU** in Quick Fixes and choose an indexed Minecraft version and loader. The search does not install anything. A match for another loader does not guarantee compatibility with FeatureCreep.

[Back to the FeatureCreep detection guide](docs://en/minecraft/FeatureCreepDetection.md)
