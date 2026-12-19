# Fatal ModLauncher startup error

## What it indicates

A fatal exception reached `Launcher.run`, `Launcher.main`, or the ModLauncher constructor. This confirms that launch was interrupted, but not that ModLauncher is the root cause: the error may originate in a mod, Forge, Minecraft, or a loader service.

This diagnosis requires the log to contain both the exception and the corresponding ModLauncher frame. Specific service, path, and duplicate-mod failures may also have more targeted diagnostics.

## How to investigate

1. Inspect the first exception and every nearby `Caused by:` block at the linked log line; the deepest cause is often the most informative.
2. If the log names a mod, provider, or file, identify the JAR that contains it and verify compatibility with the installed versions.
3. Check that the required service or launch target is installed and compatible with Minecraft, ModLauncher, and the active loader.
4. If the log does not identify the cause, share the full log and crash report with the mod or loader author.