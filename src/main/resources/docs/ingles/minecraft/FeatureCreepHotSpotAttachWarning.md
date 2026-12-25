# FeatureCreep could not attach the HotSpot agent

## What it indicates

FeatureCreep could not attach its agent to the current JVM. This is a warning: the game may continue, although instrumentation features and mods that rely on them may not work.

## How to investigate

1. Check the log for the platform and exception from the attach attempt.
2. Verify that the JVM supports dynamic attach and that system or container restrictions do not block it.
3. If mods load and do not need instrumentation, this warning alone does not mean the game crashed; contact the author if a required feature is unavailable.

[Back to the FeatureCreep detection guide](docs://en/minecraft/FeatureCreepDetection.md)
