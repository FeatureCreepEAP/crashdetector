# AvoidLib dependency download failure

## What it indicates

AvoidLib could not download a Maven dependency required by a mod. If the log names the requesting mod, CrashDetector displays that name with the diagnostic.

## How to investigate

1. Check the connection and whether the named Maven repository is available.
2. Review which mod requested the dependency and confirm that version is compatible with AvoidLib.
3. Retry the download using a trusted connection; avoid installing dependency JARs from unverified sources.
4. If the problem persists, review the stack trace and network logs before changing other mods.