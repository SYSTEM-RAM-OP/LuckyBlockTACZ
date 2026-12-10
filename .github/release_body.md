# LuckyBlock TACZ 1.0.4-Fix

**Minecraft 1.21.1 · NeoForge**

---

## English

### Overview

This is a bug-fix release for 1.0.4. No new features — just three real bugs closed. Everything from 1.0.4 and earlier carries over unchanged.

### Fixed

- **`/luckyblocktacz` was usable by anyone.** The giveaway command had no permission check, so any non-op player could run it and spawn 32 lucky blocks at will — an infinite loot exploit. It now requires op level 2, matching the `/lbtacz give` command. (Note: `/lbtacz info` stays open to everyone.)
- **Ammo no longer exceeds its real stacking limit.** Every gun drop wrote a hard-coded 60 rounds, but many calibers cap lower (e.g. .338 and .50 BMG hold 30, 12-gauge holds 36, .308/.357/.50 AE hold 48). Drops spawned a single oversized stack. They are now split into properly-sized stacks so you always get the full amount and every stack merges on pickup. (This fixes the separate 1.21.1 bug where ammo dropped one round per stack and needed a double click to merge.)
- **The villager trade was absurdly overpowered.** A librarian-level trade offered 64 lucky blocks for 64 grass blocks, usable 1000 times — every block always drops guns, so this printed infinite loot. It is now a balanced tier-4 trade: 32 emeralds for 1 lucky block, 4 uses.

### Carried over from 1.0.4

Default fire-mode fix, 256-block renderer view distance, `/lbtacz` command tree, command extension API, ammo stacking fix.

### Carried over from 1.0.3

Config file with hot reload, five rarity tiers with two-layer weighting, multi-block jackpot, five advancements, block-entity renderer.

### Carried over from earlier versions

70 guns with matched ammo, 129 attachments (117 individual plus 50 gun + ammo + attachment bundles), consumables and melee weapons from Green Grape Tactical Gear, the 11 Delta WT knives, underground ore generation, chest loot tables, a 9-dirt crafting recipe, a stone-brick shrine structure, and Simplified Chinese localization.

### Requirements

- Minecraft 1.21.1
- NeoForge 21.1.0 or newer
- **TaCZ 1.2.0 or newer** (required)

### Installing

Drop the jar into your `mods` folder alongside TaCZ. On an existing world no reset is needed.

---

## 中文

### 简介

这是 1.0.4 的修复版本。不添加任何新功能，只修复三个真实存在的问题。1.0.4 及更早的全部内容原样保留。

### 修复

- **`/luckyblocktacz` 任何人都能执行。** 这个发放命令没有权限校验，任何非 OP 玩家都能运行，随意刷 32 个幸运方块，等于无限刷枪。现在它要求 OP 权限等级 2，与 `/lbtacz give` 一致。（注：`/lbtacz info` 保持所有人可用。）
- **弹药不再超过真实堆叠上限。** 之前每种枪的掉落都写死 60 发，但许多口径上限更低（例如 .338 和 .50 BMG 只有 30 发、12 号口径 36 发、.308/.357/.50 AE 48 发），会生成一个超大的堆叠。现在会按真实上限拆成多个正常堆叠，总数不丢，每堆捡起来都能合并。（这也顺带修复了 1.21.1 特有的「子弹一个一格、要点两下才能合并」问题。）
- **村民交易过于离谱。** 原本一个四级交易用 64 个草方块换 64 个幸运方块、可用 1000 次——而每个幸运方块必掉枪，等于无限刷装备。现已改成合理的四级交易：32 个绿宝石换 1 个幸运方块，可用 4 次。

### 沿用 1.0.4

默认开火模式修复、256 格渲染可见距离、`/lbtacz` 命令树、命令扩展 API、弹药堆叠修复。

### 沿用 1.0.3

带热重载的配置文件、五档稀有度两层加权、多方块大奖、五个进度、方块实体渲染。

### 沿用更早版本

70 把枪械与匹配弹药、129 个配件（117 个单件 + 50 组「枪 + 弹 + 配件」套装）、绿葡萄战术装备的消耗品与近战武器、11 把三角洲刀、地下矿脉生成、箱子战利品表、9 个泥土的合成配方、石砖神殿结构、简体中文语言文件。

### 前置要求

- Minecraft 1.21.1
- NeoForge 21.1.0 或更高
- **TaCZ 1.2.0 或更高**（必需）

### 安装

把 jar 与 TaCZ 一起放进 `mods` 文件夹即可。已有存档无需重置。
