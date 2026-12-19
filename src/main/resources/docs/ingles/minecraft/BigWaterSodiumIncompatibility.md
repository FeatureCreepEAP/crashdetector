### BigWater and Sodium version incompatibility

The `conflicto_incompatibilidad_bigwater_sodium` check detects this specific failure: Sodium's fluid renderer calls a method that does not exist in the loaded version of its API:

```text
java.lang.NoSuchMethodError: 'float net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView.getTexU(int)'
```

The trace also shows a BigWater Mixin redirect inside Sodium's `DefaultFluidRenderer`. This indicates that the installed versions disagree about the quad-rendering API; the game then fails while building fluid or chunk geometry. The log alone does not establish which mod is outdated or which version is responsible.

### What to do

1. Check the release notes and supported Minecraft versions for both **BigWater** and **Sodium**.
2. Install a pair of versions that explicitly support each other and your Minecraft version. It is not enough for each mod to work on its own.
3. If you cannot find a compatible pair, temporarily test without BigWater to confirm the conflict; then report the exact versions of both mods and the `getTexU(int)` error to their authors.
4. Do not download builds for a different Minecraft version or manually replace Sodium libraries.