# Nested wrapper instead of game JAR

A GAME entry points to another startup wrapper instead of the expected inner JAR.

**In the log:** `Nested host wrapper, expected GAME jar:`

## What to do

Use the distribution intended for your instance’s launcher or loader. If you package FeatureCreep, point the index to the inner JAR, not to another wrapper.

[Back to the FeatureCreep guide](docs://en/minecraft/FeatureCreepDetection.md)
