# Mod with unmet Java requirement

## What it indicates

The mod loader stops startup when a virtual machine feature (usually `javaVersion`) is not
within the range the mod requires. The log shows two lines similar to these:

```
Cobblemon (cobblemon) is missing a feature it requires to run
It requires javaVersion 21 or above, and below 21.999999 but 25.0.5 is available
```

The check reads the mod name, its identifier, the feature, the minimum version, the
maximum version and the available version **directly from the console**: no values are
hardcoded, so it also works with different requirements (for example `javaVersion 17` or a
Java older than the requested one).

## How to investigate

1. Compare the available Java version with the range the mod requires.
2. Install a Java version inside the range (usually the stated minimum) or select that Java
   in the instance launcher.
3. If the mod has no build compatible with your Java, update it or remove it from the
   `mods` folder and start the game again.
4. Keep required mods and repeat startup to confirm the warning no longer appears.
