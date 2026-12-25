# Universalator

Universalator helps identify potentially client-only mods when preparing an instance for a server. Scanning does not change any files.

1. Start a scan to check the JARs in the instance's mod folders.
2. Select one or more candidates. The report shows each file's path and why it was suggested. A client environment declaration in Fabric or Quilt metadata is a stronger signal than a filename match. Check the mod's documentation and dependencies before moving it. An empty list does not guarantee that all mods support servers.
3. If you want to remove the selected files, review them in the confirmation dialogue and confirm the move. The files are saved to `universalator_eliminados` inside Crash Detector's data folder without overwriting previous backups. To restore a file, return it to its original mod folder and restore its original filename if a numeric prefix was added.

In the Jelly Stara variant, the illustration stays fixed behind the report as you scroll through the text.
