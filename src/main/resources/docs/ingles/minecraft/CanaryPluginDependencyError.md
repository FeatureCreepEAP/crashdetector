# Missing Canary/Neptune plugin dependency

## What it indicates

A plugin declares a dependency that Canary or Neptune cannot find. This may prevent the plugin from loading; the log may name both the plugin and the dependency.

## How to investigate

1. Install the named dependency in a compatible version in the server's plugin directory.
2. Check that its name or ID exactly matches the plugin declaration and that it is enabled.
3. If no compatible version is available, update or remove the plugin that requires it.