# Meddle mod loading error

## What it indicates

Meddle reports that it could not load a mod class or resolve the mod's dependencies. The affected mod may be disabled even if Minecraft continues starting.

The diagnostic recognizes these log errors:

- `is missing the following dependencies:` — the log identifies the mod and its missing dependencies.
- `Couldn't load tweak class` or `Couldn't load transformer class` — a class declared by the mod could not be found.
- `Couldn't initialize TweakClass` — the tweak class constructor threw an exception.

## How to investigate

1. Install the dependencies listed next to the mod name and verify their versions are compatible.
2. If a class is shown, locate the JAR that declares it and check its `TweakClass` or `TransformerClass` manifest entry.
3. For an initialization error, inspect the preceding exception and verify compatibility with Minecraft and Launchwrapper.
4. Meddle can print `null` for a failed transformer class because of an upstream logging bug; in that case, check `TransformerClass` in the JAR manifest manually.