# ModLoaderMP packet exceeds the size limit

## What it indicates

A ModLoaderMP packet contains more data than the protocol allows (up to 65,535 elements or characters, depending on the field). Multiplayer communication may fail when the mod sends it.

## How to investigate

1. Check which mod was sending the packet and update it on both client and server to compatible versions.
2. If the issue continues, share the log with the mod author; the payload may need to be split or limited.
3. Do not try to raise the limit locally; both ends need to use a compatible packet format.