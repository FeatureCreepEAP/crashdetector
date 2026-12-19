# Runtime hook exception in Canary/Neptune

## What it indicates

A plugin threw an exception while a hook was running. The server may continue, but the action associated with that event or hook can fail; this is not necessarily a global Canary failure.

## How to investigate

1. Review the stack trace to identify the plugin and method handling the hook.
2. Check whether the failure repeats for a particular action and update the plugin to a compatible version.
3. Share the stack trace with the author; temporarily disable the plugin only if the error affects service stability.