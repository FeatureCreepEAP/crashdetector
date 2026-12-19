# Duplicate mods in ModLauncher

## What it indicates

ModLauncher found more than one mod with the same `modid`. The log or diagnostic may show the ID and involved files. Some duplicates, including a duplicate Crash Assistant, can stop startup.

## How to investigate

1. Compare the JAR names and reported `modid` to locate duplicate copies or two mods that collide.
2. Keep one compatible version of each mod and remove only the duplicate copies from the instance.
3. If distinct mods declare the same ID, report it to their authors; do not edit metadata inside a JAR manually.