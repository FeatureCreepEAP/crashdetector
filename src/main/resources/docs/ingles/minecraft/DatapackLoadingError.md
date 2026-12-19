# Fatal data-pack loading failure

## What it indicates

The message `Failed to load datapacks, can't proceed with server load` means Minecraft aborted startup while loading data packs. This check is generic and does not attribute the cause to any mod.

The message is only the wrapper; the deepest exception and its first stack frames contain the specific cause. Possibilities include a missing tag reference, a recipe codec that cannot encode a result, or incompatible world-generation registrations.

## How to investigate

1. Review the first `Caused by` exception and the first non-Minecraft classes in the stack trace.
2. Check resources, data packs, and mod versions involved in that registry.
3. In a test copy, disable or update only candidates identified by the stack trace; keep required dependencies in place.
4. Do not attribute the failure to a specific mod based only on the wrapper message.