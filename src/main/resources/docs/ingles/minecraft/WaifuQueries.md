# NeoForge WAIFU queries

Choose a query type to see only the fields it needs. You can search for mods, classes, method and field references, annotations, mixins, recipes, tags, data maps and files, and enum extensions.

To find which mod contains a class mentioned in a log, choose **Find mods by class**. Enter a simple name such as `MyClass` or a fully qualified name such as `example.mod.MyClass`. For an inner class, use its binary name, for example `example/mod/Outer$Inner`.

Queries that accept both a version and a loader use a single selector populated from WAIFU's index catalogue. Each entry shows its loader icon. Versions marked ‘No longer updated’ are still selectable, but their index is no longer refreshed. If the version is optional, select all versions across loaders or all versions for one loader. If the catalogue is unavailable, the manual fields remain available. The form retrieves the first page for each version and loader group. The advanced GraphQL editor lets you write your own query and variables without changing the form fields.

The guided single-version lookup matches the exact version and loader in the index instead of calling the single-version resolver. In **Mods by ID**, enter mod IDs such as `emi` or `examplemod`, or internal numeric WAIFU IDs. Separate IDs with commas and do not mix the two kinds in one search. Mod listings omit the indexing timestamp because WAIFU can fail when that timestamp is missing.

If the service returns **HTTP 429**, you have reached the limit of one request per minute. Wait one minute before trying again.

## Results and MCP access

**Game Version** shows the Minecraft version and loader. If the response includes `gameVersion.mods`, the table also shows the mods and their metadata. **Mods** and **Mods by ID** use the same table. When WAIFU indicates that more results are available, the view displays a notice without requesting another page.

**Find mods by class** and **Find classes** show results in a visual view. Use the **JSON** tab to inspect the original response. For queries without a dedicated visual view, use the JSON tab.

In mod tables, the **DL** column groups the Modrinth, CurseForge, and TLMods icons. Click an icon to open its project page. TLMods appears only when the search finds a matching CurseForge project ID. Metadata and images load in the background without changing the JSON tab.

When the optional MCP server is enabled, clients can discover the `waifu_*` tools with `tools/list`. Use `waifu_mod_by_class` to find mods by class or `waifu_graphql` to send a read-only GraphQL query. The tools return WAIFU's JSON response and report the localised one-minute wait if the service responds with HTTP 429.

## Find missing dependencies

If the diagnostic identifies missing mod IDs, open **Quick Fixes** and choose the WAIFU dependency search. The IDs are already filled in. Select an indexed Minecraft version and loader before running the query. The search does not install or change any mods.

## Credits

[ChiefArug’s MinecraftDiscordHelperBot](https://github.com/ChiefArug/MinecraftDiscordHelperBot/tree/main) was the reference for the class-to-mod search and its GraphQL query. The index and official web interface are available at [NeoForge WAIFU](https://waifu.neoforged.net).
