# FeatureCreep Mixin bootstrap error

## What it indicates

FeatureCreep could not initialise or run the Mixin runtime. Mods relying on its transformations may fail to load; some configurations require instrumentation available when the JVM starts.

## How to investigate

1. Review the first Mixin error and any mod or configuration named in the stack trace.
2. Verify that the mods, their Mixin configurations, and FeatureCreep are compatible with each other and with the Minecraft version.
3. Use the launch method recommended by the modpack if startup instrumentation is required; avoid undocumented agents or arguments.

[Back to the FeatureCreep detection guide](docs://en/minecraft/FeatureCreepDetection.md)
