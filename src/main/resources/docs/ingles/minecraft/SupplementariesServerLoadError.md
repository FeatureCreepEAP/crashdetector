# Fatal Supplementaries server-load failure

## What it indicates

This specific check activates only when the stack trace includes Supplementaries' `FireBehaviorsManager.registerBehaviors`. A generic data-pack loading failure is not enough to attribute the cause to this mod.

## How to investigate

1. Review the deepest exception and confirm that the `FireBehaviorsManager.registerBehaviors` frame appears in the same stack trace.
2. Check compatibility between Minecraft, the loader, Supplementaries, and its dependencies.
3. In a copy of the instance, try a compatible version or temporarily disable Supplementaries and retry startup.
4. If the specific frame is absent, use the generic data-pack loading error and do not attribute the failure to Supplementaries.