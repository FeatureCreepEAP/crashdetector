# Incompatible language-provider version in Forge

## What it indicates

A mod requested an FML language provider that is unavailable or whose version does not satisfy the required range. The log may name the provider, version, and requesting file.

## How to investigate

1. Check the requested provider and version range in the log.
2. Update Forge and the requesting mod to compatible builds.
3. If another mod supplies the language, install a compatible build or remove the mod that requires it.

A message saying the provider version is unknown but continuing in a development environment is informational and does not activate this diagnosis.