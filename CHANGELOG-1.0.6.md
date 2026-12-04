# LuckyBlock TACZ 1.0.6

**Minecraft 1.20.1 · Forge**

---

## English

### Overview

LuckyBlock TACZ is a lightweight lucky-block add-on for TaCZ. It does **not** require the original Lucky Block mod. Break the block to roll a random TaCZ firearm together with perfectly matched ammo, ready to fire — no mismatches.

### Fixed

- **Guns no longer spawn stuck in semi-auto.** Every dropped gun used to arrive in semi-auto mode regardless of its real fire mode, and only worked normally after you cycled the fire selector by hand. TaCZ keeps the fire mode in the `GunFireMode` tag and falls back to `UNKNOWN` — which it treats as semi-auto — when the tag is absent. Drops now write the gun's own default fire mode (the first entry of its `fire_mode` list from the gun pack data), so an AK47 arrives in full auto and a bolt-action rifle arrives in semi-auto. The result is cached per gun ID.
- **The floating item in the block no longer disappears.** The renderer relied on the default block-entity visibility of 64 blocks, so the spinning item could be culled while you were still looking straight at the block; toggling the render option off and on forced it back. The renderer now uses an explicit 256-block view distance with its own distance check.

### Added

- **`/lbtacz` command tree.** `info`, `reload` (op 2), `stats` (op 2), `give <targets> [sets]` (op 2) and `list [rarity]` (op 2). `/lbtacz reload` refreshes the cached loot table without a restart.
- **Command extension API for other mods.** `LuckyBlockApi.registerCommandExtension(String ownerModId, CommandExtension extension)` lets any mod attach its own subcommands under `/lbtacz`, and `LuckyBlockApi` also exposes loot-set counts, the rarity distribution, a reload hook and a random-drop giver. Registering twice under the same owner throws, so collisions are caught at startup instead of silently overwriting.

### Carried over from 1.0.5

Config file with hot reload, five rarity tiers with two-layer weighting, multi-block jackpot, five advancements, block-entity renderer.

### Carried over from earlier versions

70 guns with matched ammo, 129 attachments (117 individual plus 50 gun + ammo + attachment bundles), consumables and melee weapons from Green Grape Tactical Gear, the 11 Delta WT knives, underground ore generation (Y 60–120), roughly 24 chest loot tables at 10% chance, a 9-dirt crafting recipe, a stone-brick shrine structure, and Simplified Chinese localization.

### Requirements

- Minecraft 1.20.1
- Forge 47.1.3 or newer
- **TaCZ 1.2.0 or newer** (required)
- Green Grape Tactical Gear and Delta WT are optional — drops fall back gracefully when they are missing

### Installing

Drop the jar into your `mods` folder alongside TaCZ. On an existing world no reset is needed.

---

## 中文

### 简介

LuckyBlock TACZ 是一个轻量的 TaCZ 幸运方块附属模组，**不需要**原版幸运方块模组。挖掉方块即可随机掉落一把 TaCZ 枪械，连同完全匹配的弹药一起掉落，拿到就能开火，不会出现枪弹不匹配。

### 修复

- **枪械不再默认卡在单发。** 以前掉落的枪无论真实开火模式是什么，都表现为单发，必须手动切一次开火模式才恢复正常。TaCZ 把开火模式存在 `GunFireMode` 标签里，标签缺失时会退回 `UNKNOWN`，而它把 `UNKNOWN` 当成半自动处理。现在掉落时直接写入枪械自身的默认开火模式（取自枪包数据里 `fire_mode` 列表的第一项），所以 AK47 掉落即全自动、栓动步枪掉落即单发。结果按枪械 ID 缓存。
- **方块中间的悬浮物品不再消失。** 渲染器此前依赖方块实体默认的 64 格可见距离，导致你明明正对着方块，悬浮枪也可能被裁掉不画；把渲染选项关掉再打开就会强制恢复。现在渲染器改用显式的 256 格可见距离，并自带距离判定。

### 新增

- **`/lbtacz` 命令树。** 含 `info`、`reload`（权限 2）、`stats`（权限 2）、`give <目标> [组数]`（权限 2）、`list [稀有度]`（权限 2）。`/lbtacz reload` 可在不重启的情况下刷新掉落缓存。
- **给其他模组的命令注册 API。** `LuckyBlockApi.registerCommandExtension(String ownerModId, CommandExtension extension)` 允许任何模组在 `/lbtacz` 下挂载自己的子命令；`LuckyBlockApi` 另外开放了掉落组数量、稀有度分布、重载钩子和随机掉落发放。同一 owner 重复注册会直接抛异常，冲突在启动时就会暴露，而不是被静默覆盖。

### 沿用 1.0.5

带热重载的配置文件、五档稀有度两层加权、多方块大奖、五个进度、方块实体渲染。

### 沿用更早版本

70 把枪械与匹配弹药、129 个配件（117 个单件 + 50 组「枪 + 弹 + 配件」套装）、绿葡萄战术装备的消耗品与近战武器、11 把三角洲刀、地下矿脉生成（Y 60–120）、约 24 个箱子战利品表 10% 概率、9 个泥土的合成配方、石砖神殿结构、简体中文语言文件。

### 前置要求

- Minecraft 1.20.1
- Forge 47.1.3 或更高
- **TaCZ 1.2.0 或更高**（必需）
- 绿葡萄战术装备与三角洲为可选，缺失时对应掉落会自动跳过

### 安装

把 jar 与 TaCZ 一起放进 `mods` 文件夹即可。已有存档无需重置。
