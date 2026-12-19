# Canary/Neptune database error

## What it indicates

Canary or Neptune could not open or use a database. Features such as groups, player data, kits, or bans may fail even if the server remains active.

## How to investigate

1. Check the adapter and connection settings; for SQLite, ensure the path is writable and has available space.
2. Review the database exception to distinguish an access, schema, or corrupted-file problem.
3. Back up data before repairing or migrating it, and do not publish credentials.