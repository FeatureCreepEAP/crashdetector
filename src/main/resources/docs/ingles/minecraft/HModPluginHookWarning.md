# HMod plugin exception during a hook

## What it indicates

A plugin threw an exception while handling a hook or event. HMod catches the failure and the server may continue, but the affected plugin function may not run correctly.

## How to investigate

1. Use the hook name and exception in the log to locate the responsible method and plugin.
2. Update the plugin to a version compatible with HMod and the server; send the author the stack trace if the error recurs.
3. Consider temporarily disabling only that plugin if the failure affects server stability or functionality.