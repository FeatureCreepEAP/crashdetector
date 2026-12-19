# Forge configuration load error

## What it indicates

Forge could not read a configuration file, for example because its data is truncated, the file is empty, or parsing failed. When the log provides a filename and `modid`, the diagnostic shows them; it may also list empty files under `config/`.

## How to investigate

1. Back up the configuration and inspect the named file and `modid` first, along with the original exception.
2. If the file is empty or malformed, restore a valid copy or move only that file so the mod can generate a fresh one.
3. Check recent configuration changes and mod compatibility; do not delete the whole `config/` directory without a backup.