# Minecraft crashed during runtime

`Minecraft has crashed!` is Fabric's report that Minecraft encountered a fatal exception while running. Fabric reports the failure, but this message does not prove that the loader caused it.

## What to do

- Review the crash report, starting with the deepest cause and the first Minecraft or mod frames.
- If a mod or JAR is named, check its version and dependencies before temporarily removing it as a test.
- Compare with `latest.log` to see what the game was doing when the failure occurred.
- Share the full crash report and log if the cause is unclear.