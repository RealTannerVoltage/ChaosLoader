# ChaosLoader

ChaosLoader is a manually configured multi-loader Minecraft mod project. Shared
Java code lives in `common/`; the loader-specific modules are `fabric/`, `forge/`,
and `neoforge/`. The common module does not depend on any loader API. A Lua
runtime is not included.

## Configured versions

| Target | Minecraft | Loader | Development plugin |
| --- | --- | --- | --- |
| Fabric | 26.3 | Fabric Loader 0.20.1 | Fabric Loom 1.20.0-alpha.31 |
| Forge | 26.3 | Forge 66.1.8 | ForgeGradle 7.0.17 |
| NeoForge | 26.3 | NeoForge 26.3.0.103 | ModDevGradle 2.0.148 |

All targets use Java 25. Minecraft 26.3 is the newest stable version verified
as available for all three loaders in this setup.

## Build validation

The Fabric target builds successfully. Forge and NeoForge are configured, but
their Minecraft artifact/decompilation steps did not complete in this
environment, so those combinations are not yet build-verified.

ForgeGradle resolves Forge's MCP configuration as part of its development
workspace. MCP configuration contains mappings and patches, not Java API
classes, so it is not added as a `compileOnly` or runtime library.

## Development

Install Java 25 and use the included Gradle 9.9 wrapper. Configure only the
requested loader when running an individual target:

```sh
./gradlew --configure-on-demand :fabric:runClient
./gradlew --configure-on-demand :forge:runClient
./gradlew --configure-on-demand :neoforge:runClient
```

The loader modules include the compiled `common` classes in their mod jars.

## Build

Build all three mod jars:

```sh
./gradlew build
```

Build an individual loader target:

```sh
./gradlew --configure-on-demand :fabric:build
./gradlew --configure-on-demand :forge:build
./gradlew --configure-on-demand :neoforge:build
```

The output jars are in each loader module's `build/libs/` directory.
