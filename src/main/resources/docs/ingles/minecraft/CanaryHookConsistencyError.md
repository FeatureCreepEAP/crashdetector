# Invalid hook signature in Canary/Neptune

## What it indicates

Canary/Neptune found a hook method with incompatible parameters or types. Handler methods must match the hook API for the installed version, or the plugin may fail to load.

## How to investigate

1. Locate the hook class and method in the plugin stack trace.
2. Compare its signature with the Canary/Neptune API documentation for that version.
3. Update the plugin or report it to its author; do not change the server API to hide the error.