# AvoidLib mod loading failure

## What it indicates

AvoidLib could not enable a mod or load one of its classes. The log may include the affected `.jar` file or class; when present, CrashDetector displays it with the diagnostic. If it is absent, that line alone cannot identify a specific mod as the cause.

## How to investigate

1. Review the deepest `Caused by` exception and the first non-game classes in the stack trace.
2. If a file or class is identified, check that mod's version and compatibility with AvoidLib and Minecraft.
3. In a copy of the profile, try updating or removing only that mod while keeping its required dependencies.
4. If the log does not identify a mod, do not attribute the failure to AvoidLib or a specific mod without reviewing the full stack trace.