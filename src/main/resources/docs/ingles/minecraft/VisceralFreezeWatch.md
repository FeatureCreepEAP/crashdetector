# Visceral game-freeze error

Visceral's freeze watchdog recorded that Minecraft rendered no frame for the reported interval. When the client cannot complete screen updates, the world appears frozen and input may stop responding; if the hang does not recover, the game may need to be force-closed or may terminate unexpectedly. This diagnostic explains the visible failure and its duration without copying thread stacks into the message.

The original log retains Visceral's thread snapshot from the stall. It can help identify a blocked call or lock wait, but the snapshot alone does not prove which mod caused the issue or that Visceral itself is responsible.

## What to do

- Review the thread states and stacks in the snapshot in `latest.log`, especially repeated operations, long waits, and lock contention.
- Compare snapshots from multiple freezes. A repeated stack can point to where work stops, but it does not by itself prove that the mod named there is responsible.
- If it happens again, save and share the complete log so the original snapshot and the context around the stall are available.
- If the game recovered, the log confirms a stall, not necessarily a crash. If the client remains unresponsive, wait briefly and then close it; update or test related mods after preserving the log.