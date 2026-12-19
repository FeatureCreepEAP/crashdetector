# Fabric could not start Minecraft

`Failed to start Minecraft!` means Fabric could not invoke the game's entry point successfully. Startup has failed; the deepest cause may come from Minecraft, a mod, the loader, or the Java environment.

## What to do

- Follow the exception chain to its deepest cause and review the first non-Java frames.
- If the log names a mod, check its compatibility with the installed versions; do not blame Fabric solely because it appears in the trace.
- Verify that the Java version matches Minecraft's requirements and that Fabric dependencies are present.
- Share the complete `latest.log` and error report if the cause is not identified.