# LuckyBlockTACZ 1.0.7 — Forge 1.20.1

## Overview
This release adds two quality-of-life changes requested by the community on CurseForge: drops are no longer guaranteed, and the Lucky Block now also rewards vanilla Minecraft items alongside TaCZ gear. Everything is configurable from `luckyblocktacz-common.toml`.

## Added
- **Probabilistic drops** — breaking a Lucky Block now rolls how many item sets it drops. Default is 50% empty / 50% one set (was: always drop, up to 4 sets at once).
  - New config `[general] drop_chances = [50, 50, 0, 0]` (index = number of sets, value = weight).
- **Vanilla Minecraft items** — 104 new drop entries (food, ores/ingots/gems, tools, armor, enchanted books…) across all five rarities (Common → Legendary), sharing the same tiered weighting as TaCZ drops.
  - New config `[general] vanilla_items_enabled = true` and `vanilla_weight = 35` (chance, in %, that a roll draws from the vanilla pool of the rolled rarity).
- Loot id validation now also checks every vanilla drop entry against the authoritative 1.20.1 item registry.

## Fixed
- (Carried over) Guns spawn in their default fire mode instead of always semi-auto.
- (Carried over) The floating render box occasionally disappearing — view distance raised to 256.
- (Carried over) Ammo stacks now respect their real max stack size (NeoForge).

## Requirements
- Forge 1.20.1 (47.x)
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+

## Updating
Replace the old jar. If you already have `luckyblocktacz-common.toml`, the new keys are added automatically on first load.

---

# LuckyBlockTACZ 1.0.7 — Forge 1.20.1

## 概述
本版本根据 CurseForge 社区反馈新增两项体验优化：掉落不再必出，且幸运方块现在还会掉原版 Minecraft 物品。所有内容都可在 `luckyblocktacz-common.toml` 中配置。

## 新增
- **掉落概率化** — 破坏幸运方块现在会先掷"掉落几组物品"。默认 50% 空 / 50% 掉 1 组（原来为必掉、一次最多 4 组）。
  - 新配置项 `[general] drop_chances = [50, 50, 0, 0]`（数组下标=组数，值为权重）。
- **原版 Minecraft 物品** — 新增 104 条掉落（食物、矿石/锭/宝石、工具、装备、附魔书…），覆盖五档稀有度（普通→传说），与 TaCZ 掉落共用同一套分层加权。
  - 新配置项 `[general] vanilla_items_enabled = true` 与 `vanilla_weight = 35`（每次掷中该档稀有度时，从原版物品池抽取的概率百分比）。
- 掉落 ID 校验新增对全部原版物品条目的权威注册表核验。

## 修复
- （沿用）枪械以默认开火模式生成，不再恒为半自动。
- （沿用）悬浮渲染方块偶尔消失 —— 可视距离提升至 256。
- （沿用）弹药堆叠按真实堆叠上限（NeoForge）。

## 依赖
- Forge 1.20.1（47.x）
- TaCZ（永恒枪械工坊：零）1.2.0+

## 更新
替换旧 jar。如已有 `luckyblocktacz-common.toml`，新配置项会在首次加载时自动补上。
