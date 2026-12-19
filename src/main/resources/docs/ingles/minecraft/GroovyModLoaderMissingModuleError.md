# Missing Jackson module in Groovy Modloader

## What it indicates

Groovy Modloader reports that `com.fasterxml.jackson.core` is missing even though another Jackson module requires it. Java cannot resolve the module graph, which may prevent Minecraft from starting; the log may associate it with a mod using Groovy, such as Valkyrien Skies.

## How to investigate

1. Check which mod or component provides the Jackson modules and confirm that all of its dependencies are present.
2. Update the mod and Groovy Modloader as a compatible set for the game version.
3. Use files from the official source or modpack; do not add arbitrary JARs to the classpath, as that can create module conflicts.