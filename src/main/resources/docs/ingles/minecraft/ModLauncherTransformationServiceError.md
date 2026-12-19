# ModLauncher transformation service provider failed to start

## What it indicates

ModLauncher could not instantiate an `ITransformationService` provider. The log may include the provider class name, which helps identify the mod or service to investigate; this can prevent startup.

## How to investigate

1. Check the displayed provider name and look for its underlying exception in the following lines.
2. Verify that the JAR containing it and its dependencies match the installed Forge/ModLauncher and Minecraft versions.
3. Update or remove the mod providing the service; if it still fails, report the class name and full stack trace to its author.