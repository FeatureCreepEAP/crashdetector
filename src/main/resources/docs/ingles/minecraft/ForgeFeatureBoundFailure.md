# Forge feature requirement not satisfied

## What it indicates

Modern Forge rejected one or more mods because the environment does not meet a declared feature requirement. The list may identify the mods and the required feature or version.

## How to investigate

1. Review the `Failed to validate feature bounds for mods:` list and locate each mod ID and requirement.
2. Check the available value in the log, such as the Java version or the client's graphics capabilities.
3. Use a compatible environment or update/remove the mod that declares the incompatible requirement.

This failure occurs during modern Forge validation and stops loading; it is not a warning about an optional feature.