# Data-pack function load failure

## What it indicates

This generic check recognizes `Failed to load function` when Minecraft cannot parse or register a function during resource loading. The named function may be unusable even if the server continues starting; the resource name alone does not establish which mod or data pack is responsible.

In a test log, a function failed because it referenced the predicate `ss_lib:is/descending`, which was not registered. This is an example of a missing reference, not a rule specific to that data pack.

## How to investigate

1. Review the `Caused by` lines and command-parsing message to identify the missing or invalid resource.
2. Check that the data packs and their dependencies support the exact Minecraft version and that required resources are loaded.
3. In a copy of the world, update or temporarily disable the data pack containing the function, then reload resources.
4. If the server starts, remember that the named function may still be unusable even without a complete shutdown.