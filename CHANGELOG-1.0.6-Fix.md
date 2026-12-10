# LuckyBlock TACZ 1.0.6-Fix

**Minecraft 1.20.1 · Forge**

---

## English

### Overview

This is a bug-fix release for 1.0.6. No new features — just four real bugs closed. Everything from 1.0.6 and earlier carries over unchanged.

### Fixed

- **`/luckyblocktacz` was usable by anyone.** The giveaway command had no permission check, so any non-op player could run it and spawn 32 lucky blocks at will — an infinite loot exploit. It now requires op level 2, matching the `/lbtacz give` command. (Note: `/lbtacz info` stays open to everyone.)
- **Ammo no longer exceeds its real stacking limit.** Every gun drop wrote a hard-coded 60 rounds, but many calibers cap lower (e.g. .338 and .50 BMG hold 30, 12-gauge holds 36, .308/.357/.50 AE hold 48). Drops spawned a single oversized stack. They are now split into properly-sized stacks so you always get the full amount and every stack merges on pickup.
- **The villager trade was absurdly overpowered.** A librarian-level trade offered 64 lucky blocks for 64 grass blocks, usable 1000 times — every block always drops guns, so this printed infinite loot. It is now a balanced tier-4 trade: 32 emeralds for 1 lucky block, 4 uses.
- **Removed dead code and a 630 KB redundant dependency (Forge).** The main mod class carried leftover MCreator networking and server-tick boilerplate that nothing referenced, and the build unconditionally bundled the MixinExtras jar even though no mixins exist. The jar shrinks from ~719 KB to ~87 KB with identical behavior.

### Carried over from 1.0.6

Default fire-mode fix, 256-block renderer view distance, `/lbtacz` command tree, command extension API.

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

这是 1.0.6 的修复版本。不添加任何新功能，只修复四个真实存在的问题。1.0.6 及更早的全部内容原样保留。

### 修复

- **`/luckyblocktacz` 任何人都能执行。** 这个发放命令没有权限校验，任何非 OP 玩家都能运行，随意刷 32 个幸运方块，等于无限刷枪。现在它要求 OP 权限等级 2，与 `/lbtacz give` 一致。（注：`/lbtacz info` 保持所有人可用。）
- **弹药不再超过真实堆叠上限。** 之前每种枪的掉落都写死 60 发，但许多口径上限更低（例如 .338 和 .50 BMG 只有 30 发、12 号口径 36 发、.308/.357/.50 AE 48 发），会生成一个超大的堆叠。现在会按真实上限拆成多个正常堆叠，总数不丢，每堆捡起来都能合并。
- **村民交易过于离谱。** 原本一个四级交易用 64 个草方块换 64 个幸运方块、可用 1000 次——而每个幸运方块必掉枪，等于无限刷装备。现已改成合理的四级交易：32 个绿宝石换 1 个幸运方块，可用 4 次。
- **清理死代码与一个 630 KB 的冗余依赖（Forge）。** 主模组类里残留了无人引用的 MCreator 网络与服务器 tick 样板代码；构建脚本还无条件打入 MixinExtras 包，尽管模组根本没有 mixin。jar 从约 719 KB 缩小到约 87 KB，行为完全不变。

### 沿用 1.0.6

默认开火模式修复、256 格渲染可见距离、`/lbtacz` 命令树、命令扩展 API。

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
