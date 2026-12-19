# M3L launcher profile JSON error

## What it indicates

M3L could not read or update its installations in `launcher_profiles.json`. The file may be damaged, locked, or inaccessible to the installer.

## How to investigate

1. Close the launcher and any process that may be modifying the file.
2. Back up and validate the JSON before repairing it; also check read and write permissions on the directory.
3. Retry M3L with the launcher's correct game directory and review the full log if it fails again.