# FeatureCreep detection and troubleshooting

## Loader detection and mods directory

Crash Detector looks for FeatureCreep class resources in its own class loader and the thread’s context class loader without initialising those classes. When the legacy bridge and JBoss Modules are available, it tries to ask the bridge for mod paths. If the bridge is missing or cannot be queried because of a reflection or class linking failure, it uses `mods` in the instance directory. The inventory therefore does not depend on the legacy bridge on Forge, NeoForge, or vanilla launchers.

## Mod inventory and version

- In ZIP/JAR archives, the `FeatureCreep-Mod-Id` manifest attribute is enough to identify a mod declared only through its manifest. Other recognised markers include loader resources, module descriptors, `modules.xml`, `.mod` files, `fcflat.properties`, and `META-INF/featurecreep/game.list`.
- Archives without recognised markers are no longer automatically classified as FeatureCreep mods. For unpacked mods, a root-level `fcflat.properties` supplies the version and ID (`FeatureCreep-Mod-Id`, or `modid` if the first key is absent); HOI4 `.mod` descriptors use the version reader for that format.
- To determine the loader version, Crash Detector consults `META-INF/featurecreep/game.list`, then the `pom.properties` for `com.asbestosstar:featurecreep-loader` if the index did not supply a version. The index lists game JARs, not the `vanilla.bin` installer. If neither metadata source supplies a usable version, Crash Detector can fall back to the JAR name. When text includes several recognised names, an explicit `featurecreep-loader` name takes priority over a module, bootstrap, or FPM package name. The loader version is separate from the Minecraft version and classifiers such as `forge` and `neoforge`.

## Recognised failures

Open the matching guide to learn what the error means and what to do. If the log names a file, ID, or class, check that detail before changing your installation.

- [Empty GAME index](docs://en/minecraft/FeatureCreepEmptyGameIndexError.md)
- [Invalid or duplicate GAME entry](docs://en/minecraft/FeatureCreepInvalidGameEntryError.md)
- [Missing game JAR](docs://en/minecraft/FeatureCreepMissingGamePayloadError.md)
- [Nested wrapper instead of game JAR](docs://en/minecraft/FeatureCreepNestedGameWrapperError.md)
- [FeatureCreep extraction failed](docs://en/minecraft/FeatureCreepExtractionError.md)
- [Missing vanilla runtime](docs://en/minecraft/FeatureCreepMissingVanillaRuntimeError.md)
- [Invalid or unreadable module metadata](docs://en/minecraft/FeatureCreepMetadataError.md)
- [Duplicate mod ID](docs://en/minecraft/FeatureCreepDuplicateIdError.md)
- [Mod discovery failed](docs://en/minecraft/FeatureCreepDiscoveryError.md)
- [Class transformation failed](docs://en/minecraft/FeatureCreepTransformationError.md)
- [Transformer renamed a class](docs://en/minecraft/FeatureCreepRenamedClassError.md)
- [Conflicting installation options](docs://en/minecraft/FeatureCreepInstallationOptionsError.md)
- [Installation failed](docs://en/minecraft/FeatureCreepInstallationError.md)
- [Wrong number of Mixin providers](docs://en/minecraft/FeatureCreepMixinProviderError.md)
- [Checksum mismatch](docs://en/minecraft/FeatureCreepIntegrityError.md)
- [HotSpot attach warning](docs://en/minecraft/FeatureCreepHotSpotAttachWarning.md)
- [Module dependency error](docs://en/minecraft/FeatureCreepModuleDependencyError.md)
- [Module version error](docs://en/minecraft/FeatureCreepModuleVersionError.md)
- [Mixin bootstrap error](docs://en/minecraft/FeatureCreepMixinBootstrapError.md)
