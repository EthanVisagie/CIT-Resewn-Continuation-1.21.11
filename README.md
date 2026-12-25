<p align="center">
  <img src="https://cdn.modrinth.com/data/cached_images/234986ff6803e76844666ecccec7870001878a7e_0.webp" alt="CIT Resewn Continuation Banner">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Loader-Fabric-f16436?style=for-the-badge&logo=fabric&logoColor=white" alt="Fabric">
  <img src="https://img.shields.io/badge/Loader-NeoForge-f28c28?style=for-the-badge" alt="NeoForge">
  <img src="https://img.shields.io/badge/Status-Actively%20Maintained-brightgreen?style=for-the-badge" alt="Actively Maintained">
  <img src="https://img.shields.io/badge/Modpack%20Use-Welcome-brightgreen?style=for-the-badge" alt="Modpack Use Welcome">
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" alt="MIT License">
</p>

<p align="center">
  <a href="https://modrinth.com/mod/cit-resewn-continuation">
    <img src="https://img.shields.io/modrinth/dt/cit-resewn-continuation?style=for-the-badge&logo=modrinth&logoColor=white&color=00AF5C&label=Modrinth%20Downloads" alt="Modrinth Downloads">
  </a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/cit-resewn-continuation">
    <img src="https://img.shields.io/curseforge/dt/1547171?style=for-the-badge&logo=curseforge&logoColor=white&color=f16436&label=CurseForge%20Downloads" alt="CurseForge Downloads">
  </a>
  <a href="https://github.com/EthanVisagie/CIT-Resewn-Continuation">
    <img src="https://img.shields.io/badge/Source-GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">
  </a>
  <a href="https://github.com/EthanVisagie/CIT-Resewn-Continuation/issues">
    <img src="https://img.shields.io/badge/Report-Issues-red?style=for-the-badge&logo=github" alt="Issues">
  </a>
</p>

<p align="center">
  <strong>Unofficial continuation of CIT Resewn for modern Minecraft versions on Fabric and NeoForge.</strong>
</p>

# CIT Resewn Continuation

Use classic MCPatcher and OptiFine resource packs to change how items look in Minecraft. For example, a pack can give a sword a new model when you rename it at an anvil. The mod also supports custom armor, elytra and enchantment effects.

## Downloads

**Minecraft 26.4 and 26.4.1** · [Fabric beta (fork.16)](https://modrinth.com/mod/cit-resewn-continuation/version/3oJgqfpg) · [NeoForge beta (fork.17)](https://modrinth.com/mod/cit-resewn-continuation/version/Kgod7Zjj)

Choose the file for your loader. Each link below opens the corresponding version on Modrinth. You can also browse [CurseForge](https://www.curseforge.com/minecraft/mc-mods/cit-resewn-continuation) or [GitHub Releases](https://github.com/EthanVisagie/CIT-Resewn-Continuation/releases), where newer betas appear as pre-releases.

| Minecraft | Fabric | NeoForge | Development |
| --- | --- | --- | --- |
| 26.4, 26.4.1 | [Beta](https://modrinth.com/mod/cit-resewn-continuation/version/3oJgqfpg) | [Beta](https://modrinth.com/mod/cit-resewn-continuation/version/Kgod7Zjj) | Current · `main` |
| 26.3 | [Beta](https://modrinth.com/mod/cit-resewn-continuation/version/iBhWTHTr) | — | Maintenance · `port/26.3` |
| 26.2 | [Release](https://modrinth.com/mod/cit-resewn-continuation/version/VftogBGR) | — | Maintenance · `port/26.2` |
| 26.1 – 26.1.2 | [Release](https://modrinth.com/mod/cit-resewn-continuation/version/wwFXSCaw) | — | Maintenance · `port/26.1.x` |
| 1.21.11 | [Release](https://modrinth.com/mod/cit-resewn-continuation/version/euCUBM7p) | [Beta](https://modrinth.com/mod/cit-resewn-continuation/version/5uqgGJWW) | Legacy |
| 1.21.10 | [Release](https://modrinth.com/mod/cit-resewn-continuation/version/jp0YyIYD) | [Beta](https://modrinth.com/mod/cit-resewn-continuation/version/ckHqh4WI) | Legacy |
| 1.21.8 | Source only | — | Legacy · `port/1.21.8` |

A dash means there is no published build for that combination. Older branches receive fixes as needed. See the [changelog](CHANGELOG.md) for the changes in each version.

## Installation

1. Install Fabric Loader and Fabric API, or install NeoForge, for your version of Minecraft.
2. Put one matching CIT Resewn Continuation jar in your client's `mods` folder. Defaults are bundled. Cloth Config is optional for the settings screen on 26.4.
3. Add your pack to `resourcepacks` and enable it in Minecraft. Follow the pack's instructions for names or other item conditions.

## Pack compatibility

Most classic item rules work, including name and component matching, texture replacements, relative model paths and bow draw stages. Custom glints have limited support on held items. Some models that mix block and item textures can fail to load.

Modpack use is welcome. Test beta builds with your packs and renderer before distributing them. For pack syntax, see the [original CIT Resewn documentation](https://citresewn.shcm.io/).

## Reporting problems

[Open an issue](https://github.com/EthanVisagie/CIT-Resewn-Continuation/issues/new/choose) with your Minecraft, loader and mod versions, pack name, steps to reproduce and relevant log. A small example pack or the affected `.properties` file helps us reproduce rendering problems.

## Contributing

[Build instructions and branch guide](CONTRIBUTING.md) · [Release notes](docs/releases) · [Custom model data notes](docs/compatibility/custom-model-data.md)

## Credits

CIT Resewn Continuation is an unofficial continuation of [CIT Resewn](https://modrinth.com/mod/cit-resewn) by SHsuperCM.

CIT Resewn is an implementation of MCPatcher's Custom Item Textures. This project would not exist without SHsuperCM's work.

NeoForge support also builds on work from [CIT Reforged](https://modrinth.com/mod/cit-reforged), which helped bring CIT Resewn-style functionality to the Forge ecosystem.

Thank you to the original CIT Resewn, CIT Reforged, MCPatcher, and OptiFine CIT communities for creating and preserving the custom item texture format that so many resource packs still rely on.

## License

Released under the [MIT License](LICENSE).
