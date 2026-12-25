# Fatal LaunchWrapper startup error

## What it indicates

This diagnostic activates only when the log contains LaunchWrapper's explicit `Unable to launch` message. It means LaunchWrapper aborted its launch flow, so Minecraft did not complete startup.

A trace that merely contains `net.minecraft.launchwrapper.Launch` or a main-thread exception does not trigger this loader-specific diagnosis; the general stack-trace analyser handles those failures. `Unable to launch` confirms startup failed, but does not identify the root cause by itself: it may be a mod, Minecraft, or a Java incompatibility.

## How to investigate

1. Inspect the exception and nearby `Caused by:` blocks next to `Unable to launch` to find the first failure and its deepest cause.
2. If a cause names a mod class, identify its JAR and verify its compatibility with Minecraft, Forge, and Java.
3. If the cause mentions `AppClassLoader` and `URLClassLoader`, confirm that Java is supported by that older Minecraft/LaunchWrapper version; some older versions require Java 8.
4. An isolated `A critical problem occurred registering the ASM transformer class` message is not fatal by itself: LaunchWrapper catches it and continues. Look for the explicit startup-failure message or use the general stack-trace analyser for a later crash.