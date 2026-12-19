# Invalid plugin in Canary/Neptune

## What it indicates

Canary or Neptune could not load a plugin because its JAR or descriptor is invalid, or its main class cannot be found. The affected file may be named in the diagnostic.

## How to investigate

1. Check that the named JAR is complete and has a valid descriptor and main class for Canary/Neptune.
2. Verify that the plugin matches the server version and that its required dependencies are installed.
3. Obtain it again from an official source or contact its author with the full exception.