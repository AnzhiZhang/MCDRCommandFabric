# MCDR Command Bridge

**English** | [中文](README.zh-CN.md)

[![License](https://shields.io/github/license/AnzhiZhang/MCDRCommandBridge?label=License)](https://github.com/AnzhiZhang/MCDRCommandBridge/blob/main/LICENSE)
[![Build](https://img.shields.io/github/actions/workflow/status/AnzhiZhang/MCDRCommandBridge/release.yml?label=Build&branch=main)](https://github.com/AnzhiZhang/MCDRCommandBridge/actions/workflows/release.yml)
[![Modrinth](https://img.shields.io/modrinth/v/kV8qN2Aj?logo=modrinth&label=Modrinth&color=%2300AF5C)](https://modrinth.com/mod/mcdr-command-bridge)
[![CurseForge](https://cf.way2muchnoise.eu/short_811204_downloads.svg)](https://www.curseforge.com/minecraft/mc-mods/mcdr-command-bridge)
[![CurseForge Paper](https://img.shields.io/curseforge/dt/1913505?logo=curseforge&label=CurseForge%20Paper&color=%23F16436)](https://www.curseforge.com/minecraft/bukkit-plugins/mcdr-command-bridge-plugin)
[![Release](https://shields.io/github/v/release/AnzhiZhang/MCDRCommandBridge?display_name=tag&include_prereleases&label=Release)](https://github.com/AnzhiZhang/MCDRCommandBridge/releases/latest)

Register [MCDR](https://github.com/Fallen-Breath/MCDReforged) commands in Minecraft for completion.

Example: `!!MCDR` will be registered as `/!!MCDR`, `!!qb` to `/!!qb`.

<https://user-images.githubusercontent.com/37402126/206166484-891245f2-d148-487d-b7be-1b79766144bd.mp4>

## Installation

Install MCDR Command Bridge for your platform, then install the MCDReforged plugin [Minecraft Command Register](https://github.com/AnzhiZhang/MCDReforgedPlugins/tree/main/src/minecraft_command_register).

Download from [Modrinth](https://modrinth.com/mod/mcdr-command-bridge).

## Paper Server

On Paper, enable command tree syncing in `config/paper-global.yml`:

```yaml
commands:
  tab-completion: true
```

Otherwise the server sends an empty command tree to clients and in-game command completion will not work.
