## 1.2.2-fork.17+26.4.1

NeoForge beta for Minecraft 26.4 and 26.4.1. One jar supports both versions.

### What's new

* NeoForge is back with the latest fixes for custom item models, armor, elytra and enchantment glints.
* Rules that match a name, lore or custom data can now override a server-supplied `item_model`. General rules still respect the server's model.
* Fixed a reload issue that could prevent add-ons from clearing old resource pack settings.

## 1.2.2-fork.16+26.4.1

### Fixed

* Fixed a crash ("Components not bound yet") when another mod draws an item before a world has loaded, such as on the title screen. Thanks to Wyvest for the fix.

## 1.2.2-fork.15+26.4.1

### What's New and Fixed

* Ported CIT Resewn Continuation to Minecraft 26.4 and 26.4.1 on Fabric. One jar supports both versions.
* Updated custom enchantment glints on items and worn armor for the reworked 26.4 rendering pipeline.
* Fixed a crash with Improved Transparency enabled when an item display in the world showed an item with a custom enchantment glint.

## 1.2.2-fork.14+26.3

### What's New and Fixed

* Ported CIT Resewn Continuation to Minecraft 26.3 on Fabric (Fabric Loader 0.20.1, Fabric API 0.165.2+26.3, Mod Menu 21.0.0, and Cloth Config 26.3.159).
* Restored custom enchantment glints on items and worn armor, including legacy blend modes.
* Added animation and state support for custom bows, crossbows (drawing, loaded arrow, and loaded firework), and blocking shields.
* Fixed relative model parents so custom models display and align properly in hands and item frames.
* Improved compatibility with older OptiFine CIT packs, including legacy texture paths, custom subfolders, uppercase or spaced filenames, older vanilla item and texture names, mislabeled JPEG textures, and models that mix vanilla item textures with custom CIT textures.
* Handled minor JSON formatting mistakes and out of bounds texture coordinates (including missing face UVs) that previously turned custom models into purple and black cubes.
* Isolated broken item models during resource reload so one bad model does not break the rest of a pack.

## 1.2.2-fork.13+26.2

### Fixed

- Ported the 26.1.x Fabric release line to Minecraft 26.2.
- Updated the 26.2 build toolchain to Fabric Loom 1.17.13, Gradle 9.5.1, Fabric Loader 0.19.3, Fabric API 0.154.2+26.2, Mod Menu 20.0.0-beta.4, and Cloth Config 26.2.155.
- Retargeted the chat config command mixin to the 26.2 `Gui.setScreen` call site.
- Kept the defaults module bundled inside the main jar.

## 1.2.2-fork.12+26.1.2

### Fixed

- Preserved Catharsis and SkyBlock API item model overrides when CIT item models are evaluated, fixing FurfSky Reborn skyblock textures on Minecraft 26.1.2.

## 1.2.2-fork.11+26.1.2

### Fixed

- Added compatibility for model-backed item CITs whose model JSON uses OptiFine-style relative texture references such as `./texture_name`.

## 1.2.2-fork.10+26.1.2

### Fixed

- Fixed texture-only item CITs that use enchantment conditions on Minecraft 26.1.2 by normalizing stack item model ids before generated model lookup.

## 1.2.2-fork.9+26.1.2

### Fixed

- Reduced item/name/lore matching lag by avoiding JSON parsing for plain-text NBT/component strings.
- Optimized simple regex/iregex NBT conditions by treating literal expressions as direct string matches.

## 1.2.2-fork.8+26.1.2

### Fixed

- Reduced resource-reload pressure from large CIT packs by suppressing repeated legacy NBT compatibility warnings after the first few entries per pack.
- Hardened item CIT model and asset reload hooks by snapshotting loaded item CITs before asynchronous model workers generate synthetic models.

## 1.2.2-fork.7+26.1.2

### Fixed

- Added support for `model.trident_throwing` item CIT overrides so renamed tridents use the pack-provided throwing pose model while being charged.

## 1.2.2-fork.6+26.1.2

### Fixed

- Fixed model-backed item CITs with texture replacements sharing one generated model, which made rename textures overwrite each other between game launches.
- Avoided creating default item stacks while loading texture-only item CITs, preventing `Components not bound yet` load failures on Minecraft 26.1.2.

## 1.2.2-fork.6+1.21.11 NeoForge beta

### Fixed

- Added `model.trident_throwing` support on 1.21.11 so trident CITs can use the correct throwing model variant while the item is being used.
- Fixed generated item model selection to use the entity use-state for trident throwing overrides.

## 1.2.2-fork.5+1.21.11 NeoForge beta

### Fixed

- Ported the fork to Minecraft 1.21.10 and 1.21.11 on NeoForge.
- Switched the build to Architectury Loom with `loom.platform=neoforge`.
- Added NeoForge mod metadata and bundled defaults in the NeoForge jar.
- Added early-load guards around NeoForge `ModList` access during mixin setup.
- Updated 1.21.11 renderer, identifier, item-model, armor, elytra, and glint mappings.
- Added CIT texture loading to the Minecraft 1.21.11 item atlas path.
- Published the tested Minecraft 1.21.11 NeoForge build as beta.

## 1.2.2-fork.5+26.1.2

### Fixed

- Built a compatibility release for Minecraft 26.1, 26.1.1, and 26.1.2.
- Updated Fabric Loader/Fabric API targets for the 26.1.x line.
- Includes the 26.1 fixes for Barely Default elytras, damaged elytra priority, and material-prefixed item model names.

## 1.2.2-fork.5+26.1

### Fixed

- Ported CIT Resewn Continuation to Minecraft 26.1/Fabric.
- Restored Barely Default elytra CIT loading on 26.1.
- Fixed worn/damaged elytra variant priority so low-durability textures resolve correctly.
- Restored item model material-prefix fallback for names such as `Diamond Claymore` and `Golden Cutlass`.
- Kept the defaults module bundled inside the main jar; install only the main jar.

## 1.2.2-fork.5+1.21.11

### Fixed

- Restored legacy `nbt.Damage=...` condition support for Minecraft 1.21.11.
- Added support for item subtexture overrides such as `texture.layer1=...`.
- Added ISO-8859-1/Latin-1 fallback parsing for `.properties` files that are not valid UTF-8.
- Fixed armor CIT loading when packs contain invalid legacy item ids.
- Added a turtle shell armor compatibility alias for legacy `texture.turtle_layer_1=...` rules on modern `turtle_scute` equipment assets.
- Preserved sorted elytra CIT selection order so worn elytra variants respect weight/path priority.
- Updated the Fabric API dependency id from `fabric` to `fabric-api`.

## 1.2.2-fork.3+1.21.11

1. Fixed item CITs that use both `model` and `texture`.
2. The resolved `texture` value now replaces `layer0` in the custom model.
3. Legacy `nbt.display.Name` rules now also check the modern item name component.
4. Legacy name compatibility messages now log as warnings instead of errors.

## 1.2.2-fork.1+1.21.11

- Forked the abandoned CIT Resewn project into CIT Resewn Continuation
- Ported the project to Minecraft 1.21.11
- Updated the item model pipeline for the 1.21.11 client asset system
- Restored model-based item CITs
- Restored common texture-only item CITs
- Restored armor CIT support on the modern equipment renderer
- Restored elytra CIT support
- Added a first-pass enchantment glint implementation for 1.21.11
- Added a smoke-test resource pack and release packaging for the fork

## Earlier Upstream Changes

- Fixed enchantment glints not working
- Switched legacy Stonecutter out in favor of the newer [Stonecutter](https://stonecutter.kikugie.dev/)
- Fixed 1.19.4 port
- Fixed 1.20.1 port
- Fixed 1.20.4 port
