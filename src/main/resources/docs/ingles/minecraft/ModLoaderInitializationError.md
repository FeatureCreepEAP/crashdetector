# ModLoader initialisation error

## What it indicates

ModLoader could not initialise, so the game may stop before loading mods. The log may identify a related mod, while the specific cause is usually in the preceding lines.

## How to investigate

1. Inspect the exception immediately before `ModLoader has failed to initialize`.
2. Check compatibility among Minecraft, ModLoader, and any mod named in the diagnostic.
3. Test with the correct version or temporarily remove only the identified mod; avoid changing several components at once.