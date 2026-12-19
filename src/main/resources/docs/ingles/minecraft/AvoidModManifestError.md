# AvoidLib mod manifest error

## What it indicates

AvoidLib could not read, validate, or verify a mod manifest. The `.jar` file is shown in the diagnostic when the log provides it; use it as the first clue to identify the affected mod.

## How to investigate

1. Check that the named file is a valid JAR and is not incomplete or corrupted.
2. Verify that its manifest uses a schema supported by the installed AvoidLib version.
3. If signature verification fails, obtain the mod again from its official source; do not disable verification as an automatic workaround.
4. Update or remove only the named file, then test the profile again.