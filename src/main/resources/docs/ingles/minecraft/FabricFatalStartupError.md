# Fatal Fabric startup error

Fabric reports `A mod crashed on startup!` when early mod initialization fails fatally and startup is aborted. This is a summary of the failure and does not identify a culprit by itself.

## What to do

- Review `latest.log` from the first `Caused by` line and locate the specific initialization failure.
- If CrashDetector displays a provider or mod, Fabric explicitly named it. If no mod is shown, the summary marker alone is not enough to assign blame.
- Check the named mod against Minecraft, Fabric Loader, and Fabric API; update or temporarily remove it to confirm.
- Detailed entrypoint failures have a dedicated diagnosis; share the complete log if the cause is not shown.