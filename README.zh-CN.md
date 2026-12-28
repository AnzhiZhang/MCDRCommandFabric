# MCDR Command Bridge

[English](README.md) | **中文**

[![License](https://shields.io/github/license/AnzhiZhang/MCDRCommandBridge?label=License)](https://github.com/AnzhiZhang/MCDRCommandBridge/blob/main/LICENSE)
[![Build](https://img.shields.io/github/actions/workflow/status/AnzhiZhang/MCDRCommandBridge/release.yml?label=Build&branch=main)](https://github.com/AnzhiZhang/MCDRCommandBridge/actions/workflows/release.yml)
[![Modrinth](https://img.shields.io/modrinth/v/kV8qN2Aj?logo=modrinth&label=Modrinth&color=%2300AF5C)](https://modrinth.com/mod/mcdr-command-bridge)
[![CurseForge](https://cf.way2muchnoise.eu/short_811204_downloads.svg)](https://www.curseforge.com/minecraft/mc-mods/mcdr-command-bridge)
[![CurseForge Paper](https://img.shields.io/curseforge/dt/1913505?logo=curseforge&label=CurseForge%20Paper&color=%23F16436)](https://www.curseforge.com/minecraft/bukkit-plugins/mcdr-command-bridge-plugin)
[![Release](https://shields.io/github/v/release/AnzhiZhang/MCDRCommandBridge?display_name=tag&include_prereleases&label=Release)](https://github.com/AnzhiZhang/MCDRCommandBridge/releases/latest)

在 Minecraft 中注册 [MCDR](https://github.com/Fallen-Breath/MCDReforged) 指令以获得补全等功能。

例：`!!MCDR` 将被注册为 `/!!MCDR`、`!!qb` 将被注册为 `/!!qb`。

<https://user-images.githubusercontent.com/37402126/206166484-891245f2-d148-487d-b7be-1b79766144bd.mp4>

## 安装指南

安装对应平台的 MCDR Command Bridge，然后安装 MCDR 插件 [Minecraft Command Register](https://github.com/AnzhiZhang/MCDReforgedPlugins/tree/main/src/minecraft_command_register)。

从 [Modrinth](https://modrinth.com/mod/mcdr-command-bridge) 下载。

## Paper 服务端

Paper 需要在 `config/paper-global.yml` 中启用命令树同步：

```yaml
commands:
  tab-completion: true
```

否则服务端会向客户端发送空命令树，游戏内命令补全不会生效。
