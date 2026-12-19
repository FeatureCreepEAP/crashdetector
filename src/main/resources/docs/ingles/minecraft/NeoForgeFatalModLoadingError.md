# Fatal NeoForge mod-loading error

This diagnosis only activates on a `Mod loading issue for: <id>` report section, which explicitly identifies the mod NeoForge associates with a loading issue. It does not turn generic `ModLoadingException` summaries into specific diagnoses.

## What to do

- Review `latest.log` and the `crash-reports/*-fml.txt` report for the failure message and each mod section.
- If CrashDetector displays one or more IDs, those are the mods NeoForge explicitly identified; if none are shown, the log did not provide an attributable ID.
- Update or temporarily remove the identified mods, and verify that their versions match Minecraft and NeoForge.
- The summaries `Mod loading has failed` and `Mod loading failures have occurred` are not enough to activate this diagnosis; review the full report for a specific mod section.