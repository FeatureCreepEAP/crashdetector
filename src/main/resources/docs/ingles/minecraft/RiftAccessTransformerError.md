# Rift access transformer error

## What it indicates

Rift could not initialize its access transformers. Mods that rely on those transformations may fail during startup or class loading.

## How to investigate

1. Review the preceding lines to find the configuration file or transformer that caused the error.
2. Check that the mods and their transformers are compatible with the installed Rift version.
3. Update or remove the mod providing the faulty configuration; do not manually change class access without understanding the impact.