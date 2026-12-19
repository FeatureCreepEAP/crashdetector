# SnapLoader mod loading error

## What it indicates

SnapLoader reports that it could not load a tweak class or resolve a mod's dependencies. The affected mod may be disabled even if Minecraft continues starting.

The diagnostic recognizes these log errors:

- `is missing the following dependencies:` — the log identifies the mod and its missing dependencies.
- `Couldn't load tweak class` — the tweak class declared by the mod could not be found.
- `Couldn't initialize TweakClass` — the tweak class constructor threw an exception.

## How to investigate

1. Install the dependencies listed next to the mod name and verify their versions are compatible.
2. Check that the mod JARs are in the `snapmod/` directory used by SnapLoader.
3. If a class is shown, check the JAR manifest and confirm that the tweak class exists and is compatible with Minecraft and Launchwrapper.
4. For an initialization error, inspect the preceding exceptions to find the original cause.