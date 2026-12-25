<p align="center">
  <img src="https://citresewn.shcm.io/img/project_description/logo_shadow.png" width="200px">
</p>

CIT Resewn Continuation is an unofficial community fork of CIT Resewn aimed at keeping the mod working on newer Minecraft versions with Fabric and NeoForge.

The main module serves as an API to add types and conditions while the Defaults module provides the standard CIT behavior used by most packs.

Fork repository: https://github.com/EthanVisagie/CIT-Resewn-Continuation-1.21.11

## Status

This fork currently targets Minecraft 26.4 and 26.4.1 on Fabric and NeoForge.

Current state:
- base mod and defaults build successfully
- item model CITs work
- common texture-only item CITs work
- armor CITs work
- elytra CITs work
- enchantment CITs have a first modern implementation

## Downloads

Download release artifacts from the fork repository releases page:

https://github.com/EthanVisagie/CIT-Resewn-Continuation-1.21.11/releases

For Minecraft `26.4` or `26.4.1`, choose one jar for your loader.

- NeoForge beta - `citresewn-continuation-neoforge-1.2.2-fork.17+26.4.1.jar`
- Fabric beta - `citresewn-continuation-1.2.2-fork.16+26.4.1.jar`

Both jars include Defaults.

## Installation

1. Install NeoForge or Fabric Loader for your Minecraft version.
2. Put the matching jar in your client's `mods` folder.
3. Launch the game once.
4. Put any CIT-compatible resource pack in `resourcepacks`.
5. Enable the resource pack in-game.

## Pack Compatibility

This fork is intended to keep existing CIT Resewn and OptiFine-style CIT packs usable on Minecraft 26.4 and 26.4.1 with Fabric or NeoForge.

Known working areas in this fork:
- item model CITs
- common texture-only item CITs
- armor CITs
- elytra CITs
- first-pass enchantment glint CITs

Known limits:
- some edge-case OptiFine CIT properties are still incomplete.

## CIT Docs

Most existing CIT Resewn pack and API docs still apply. The original docs site is at https://citresewn.shcm.io

## API

The API surface is still based on the original CIT Resewn project. If this fork is published to a Maven repository later, the coordinates and examples should be updated to match the fork project.

## Contributing

Bug fixes and feature implementations are welcome once verified.

The original docs site is also open source, and the upstream docs branch remains a useful reference point for pack behavior and API expectations.
