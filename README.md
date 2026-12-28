# MCDR Command Bridge

[![License](https://shields.io/github/license/AnzhiZhang/MCDRCommandBridge?label=License)](https://github.com/AnzhiZhang/MCDRCommandBridge/blob/main/LICENSE)
[![Build](https://img.shields.io/github/actions/workflow/status/AnzhiZhang/MCDRCommandBridge/fabric.yml?label=Build&branch=main)](https://github.com/AnzhiZhang/MCDRCommandBridge/actions/workflows/fabric.yml)
[![Modrith](https://img.shields.io/modrinth/v/kV8qN2Aj?logo=modrinth&label=Modrinth&color=%2300AF5C)](https://modrinth.com/mod/mcdr-command-bridge)
[![CurseForge](https://cf.way2muchnoise.eu/short_811204_downloads.svg)](https://www.curseforge.com/minecraft/mc-mods/mcdr-command-bridge)
[![Release](https://shields.io/github/v/release/AnzhiZhang/MCDRCommandBridge?display_name=tag&include_prereleases&label=Release)](https://github.com/AnzhiZhang/MCDRCommandBridge/releases/latest)
[![Gitmoji](https://img.shields.io/badge/gitmoji-%20😜%20😍-FFDD67.svg)](https://gitmoji.dev/)

Register  [MCDR](https://github.com/Fallen-Breath/MCDReforged)  commands in Minecraft for completion.

Example: `!!MCDR` will be registed as `/!!MCDR`, `!!qb` to `/!!qb`.

---

在 MC 中注册 [MCDR](https://github.com/Fallen-Breath/MCDReforged) 指令以获得补全等功能。

例：`!!MCDR` 将被注册为 `/!!MCDR`、`!!qb` 将被注册为 `/!!qb`。

<https://user-images.githubusercontent.com/37402126/206166484-891245f2-d148-487d-b7be-1b79766144bd.mp4>

## Installation | 安装指南

Install this mod and then install MCDReforged plugin [Minecraft Command Register](https://github.com/AnzhiZhang/MCDReforgedPlugins/tree/main/src/minecraft_command_register)

安装此模组，并安装 MCDR 插件 [Minecraft Command Register](https://github.com/AnzhiZhang/MCDReforgedPlugins/tree/main/src/minecraft_command_register)

## Paper Server | Paper 服务端

On Paper, enable command tree syncing in `config/paper-global.yml`:

```yaml
commands:
  tab-completion: true
```

Otherwise the server sends an empty command tree to clients and in-game command completion will not work.

Paper 需要在 `config/paper-global.yml` 中启用命令树同步：

```yaml
commands:
  tab-completion: true
```

否则服务端会向客户端发送空命令树，游戏内命令补全不会生效。
