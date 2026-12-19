# HMod default group is missing

## What it indicates

HMod cannot find a permissions group marked as the default in its database. New players may be left without a group, causing permission or command operations to fail.

## How to investigate

1. Check HMod's configuration and group table; create or mark a default group using the supported format.
2. Confirm that HMod is connected to the intended database and can read its tables.
3. Back up the data before editing it; deleting the database is not a fix for a missing group.