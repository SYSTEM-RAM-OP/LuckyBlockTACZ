## LuckyBlock TACZ 1.0.1 — NeoForge 1.21.1 (Beta)

**Minecraft 1.21.1 · NeoForge 21.1**

This is the first NeoForge build of LuckyBlock TACZ. It is not a reduced port: the Forge 1.20.1 line and this build share the same source tree, the same loot table and the same feature set — only the platform APIs differ.

> **Beta.** This is the first 1.21.1 NeoForge artifact and it has not been playtested in a live instance yet. Back up your world before adding it to an existing save.

### Features

- **268 guaranteed drop sets.** 70 guns each bundled with their exact ammo, 50 gun + ammo + attachment bundles, 117 individual attachments, 10 Green Grape consumables, the 3 Green Grape melee weapons, the 11 Delta WT knives, 6 throwables and a flash shield. Guns and their ammo always spawn together — never a gun without rounds.
- **Five rarity tiers with two-layer weighting.** Drops roll a tier first, then a rarity inside it. Defaults: Common 44.0%, Uncommon 32.1%, Rare 17.0%, Epic 5.9%, Legendary 1.0%. Every pool falls back gracefully instead of dropping nothing.
- **Config file with hot reload.** `config/luckyblocktacz-common.toml` exposes tier chances, per-rarity weights, sets per break, scatter radius, jackpot trigger and reward, advancement toggles and render options. Edit and it applies live, or run `/lbtacz reload`.
- **Commands and a public API.** `/lbtacz info|reload|stats|give|list`, all permission-gated where appropriate. Other mods can register their own subcommands through `LuckyBlockApi.registerCommandExtension(String ownerModId, CommandExtension extension)`.
- **Multi-block jackpot.** Breaking several blocks inside a small radius within a short window fires a jackpot: six top-tier sets, a server-wide announcement and a level-up sound.
- **Five advancements.** Root, First Gun, First Epic, Jackpot and Collector (100 blocks), fully localized in English and Chinese.
- **Block-entity renderer.** A client-side spinning, bobbing lucky block item floats inside the block.
- **World and loot integration.** Chest loot injection at 10% across ~24 vanilla loot tables, underground ore-style generation at Y 60–120, and a stone-brick shrine structure on the surface.
- **Crafting.** 9 dirt in a 3×3 grid.

### Requirements

- Minecraft **1.21.1**
- NeoForge **21.1.x** (built against 21.1.249)
- Java **21**
- **TaCZ 1.2.0 or newer** — `tacz-neoforge-1.21.1-1.2.0-hotfix.jar` is what this was built and validated against

Green Grape Tactical Gear and the Delta WT melee pack are **optional**. They have no NeoForge 1.21.1 builds, so their entries are skipped automatically at runtime and you still get the full TaCZ pool.

### Install

Drop the jar into `.minecraft/mods` next to TaCZ. No dependency on the original Lucky Block mod.

### Maven

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.1'
}
```

---

## 幸运方块 TACZ 1.0.1 — NeoForge 1.21.1（Beta）

**Minecraft 1.21.1 · NeoForge 21.1**

这是幸运方块 TACZ 的第一个 NeoForge 版本。它不是精简移植：Forge 1.20.1 版与这一版共用同一套源码树、同一张掉落表、同一份功能清单，区别只在平台 API。

> **Beta。** 这是第一个 1.21.1 NeoForge 产物，尚未在实机环境中完整试玩。把它加进已有存档前请先备份。

### 功能

- **268 组必定成套的掉落。** 70 把枪各自配对同口径弹药、50 组「枪 + 弹 + 配件」三件套、117 个单件配件、10 种绿葡萄战术装备消耗品、3 把绿葡萄近战、11 把三角洲近战、6 种投掷物与一面闪盾。枪与弹药永远同批生成，不会出现有枪没弹。
- **五档稀有度 + 两层加权。** 先抽梯度再抽稀有度，默认分布 普通 44.0%、罕见 32.1%、稀有 17.0%、史诗 5.9%、传说 1.0%。所有抽取桶都有空桶回退，不会掉出空气。
- **配置文件与热重载。** `config/luckyblocktacz-common.toml` 暴露梯度概率、各稀有度权重、单次掉落组数、散布半径、大奖触发与奖励、进度开关、渲染参数。改完即时生效，也可以 `/lbtacz reload` 手动刷新。
- **命令与公开 API。** `/lbtacz info|reload|stats|give|list`，需要权限的子命令已做权限门控。其他模组可以通过 `LuckyBlockApi.registerCommandExtension(String ownerModId, CommandExtension extension)` 注册自己的子命令。
- **多方块大奖。** 短时间内在小半径内连续破坏多块会触发大奖：六组顶级掉落、全服播报与升级音效。
- **五个进度。** 根节点、第一把枪、第一件史诗、大奖、收藏家（破坏 100 块），中英双语齐全。
- **方块实体渲染。** 纯客户端渲染，方块中心悬浮着一个缓慢自转并轻微浮动的幸运方块模型。
- **世界与战利品整合。** 约 24 个原版箱子战利品表按 10% 概率注入、Y 60–120 的地下矿脉式生成、地表石砖神殿结构。
- **合成。** 3×3 摆满 9 个泥土。

### 前置要求

- Minecraft **1.21.1**
- NeoForge **21.1.x**（构建于 21.1.249）
- Java **21**
- **TaCZ 1.2.0 及以上** —— 本版本使用 `tacz-neoforge-1.21.1-1.2.0-hotfix.jar` 构建与核对

绿葡萄战术装备与三角洲近战包为**可选**依赖。它们没有 NeoForge 1.21.1 版本，运行时会自动跳过对应条目，TaCZ 主体掉落不受影响。

### 安装

把 jar 放进 `.minecraft/mods`，与 TaCZ 放在一起。不依赖原版幸运方块模组。

### Maven

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.1'
}
```
