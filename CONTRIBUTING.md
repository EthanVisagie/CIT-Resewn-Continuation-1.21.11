# Contributing to CIT Resewn Continuation

## Choose a branch

- Target `main` for current Minecraft development, shared fixes and documentation. Fabric and NeoForge use the same core and Defaults sources.
- Target `port/26.3`, `port/26.2` or `port/26.1.x` for fixes specific to those versions. Mention any other affected versions so maintainers can backport the change.
- Use `legacy/1.21.x` for Fabric 1.21.10 and 1.21.11, or `port/1.21.8` for 1.21.8. The earlier NeoForge source is preserved at [archive/neoforge-1.21.x](https://github.com/EthanVisagie/CIT-Resewn-Continuation/tree/archive/neoforge-1.21.x).

When starting a new Minecraft series, preserve the previous series on a maintenance branch before updating `main`. Use release tags to reproduce the exact source of a published jar.

## Build the current version

Use JDK 25. Run the Gradle wrapper from the repository root.

```sh
./gradlew buildActive :neoforge:build
```

On Windows use `.\gradlew.bat buildActive :neoforge:build`. Fabric jars appear in `versions/26.4.1/build/libs/` and NeoForge jars in `neoforge/build/libs/`. Install the main jar for one loader. The sources and standalone Defaults jars are development artifacts.

## Submit a change

Create a short-lived branch from the target above. Open a pull request against [this continuation](https://github.com/EthanVisagie/CIT-Resewn-Continuation/pulls) and check the base branch before submitting.

Describe the problem, the change and how you tested it. Include the Minecraft and loader versions, any renderer mods and the relevant pack or a minimal example. For visual changes, compare a matching item with a vanilla control before and after reloading packs. Test shared changes on both loaders where possible and list any combinations you could not check.

The [historical format proposal](docs/development/modern-cit-format.md) records earlier design work. Use the [CIT documentation](https://citresewn.shcm.io/) for pack syntax.
