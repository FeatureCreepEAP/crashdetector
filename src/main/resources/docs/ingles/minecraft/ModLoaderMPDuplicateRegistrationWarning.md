# Duplicate ModLoaderMP registration

## What it indicates

Two GUI or entity registrations use the same identifier, or an entity ID exceeds the supported range. ModLoaderMP may continue, but the duplicate or invalid registration will not work.

## How to investigate

1. Check the warning context to determine whether it concerns a GUI or entity and which mods register it.
2. Update the involved mods to compatible versions; if both are current, report the identifier conflict to their authors.
3. Treat this as a localized warning unless the log also shows a fatal failure.