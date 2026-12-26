# LuckyBlockTACZ 1.0.9 — NeoForge 1.21.1

## 概述
**提高 VPB 交叉掉落概率。** 新增 `cross_mod_weight` 配置（默认 3，范围 0~16，0=禁用）。装上 VPB 时，VPB 枪械/配件/方块/杂物在各自稀有度桶内**按权重抽取**（不再与原版条目等概率竞争），VPB 枪械组合的掉率约从 3.9% 提升到 ≈7%。

## 新增
- **`cross_mod_weight` 配置**：控制交叉模组条目（本模组掉落的 VPB 条目）在同一稀有度内的抽取权重。默认 3，设为 0 则退化为等概率（与 1.0.8 行为一致）。

## 修复
- 其他内容不变：TACZ 掉落池、掉落概率、原版物品池、配置、进度与渲染保持原样。

## 说明
- **LuckyBlockTACZ 与 Lucky Block VPB 二选一**，不要同时安装。
- 装 VPB 时自动并入 VPB 的枪械/配件/方块/杂物（61+50+2+4），未装 VPB 时这些条目自动跳过。

## 依赖
- NeoForge 21.1.x（基于 21.1.249 构建）、Minecraft 1.21.1
- TaCZ（永恒枪械工坊：零）1.2.0+
- Vic's Point Blank 2.2.0+（可选 —— 启用 VPB 掉落池）

---

# LuckyBlockTACZ 1.0.9 — NeoForge 1.21.1

## Overview
**Higher drop chance for the VPB cross content.** Added a new `cross_mod_weight` config (default 3,
range 0~16; 0 disables the boost). When VPB is installed, the VPB guns/attachments/blocks/misc are now
picked **weighted within their rarity bucket** (instead of competing evenly with vanilla entries), so the
VPB gun combo drop rate rises from ≈3.9% to ≈7% per block broken.

## Added
- **`cross_mod_weight` config**: controls the pick weight of cross-mod entries (the VPB entries this mod
  drops) inside the same rarity bucket. Default 3; set to 0 to fall back to uniform (1.0.8 behaviour).

## Fixed
- Nothing else changed: TACZ loot, drop chances, vanilla item pool, config, advancements and rendering
  stay the same.

## Notes
- Install **either** LuckyBlockTACZ **or** Lucky Block VPB — do not install both.
- With VPB installed, its firearms/attachments/blocks/misc are merged automatically (61+50+2+4); when
  VPB is absent these entries are skipped.

## Requirements
- NeoForge 21.1.x (built against 21.1.249), Minecraft 1.21.1
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+
- Vic's Point Blank 2.2.0+ (optional — enables the VPB loot pool)
