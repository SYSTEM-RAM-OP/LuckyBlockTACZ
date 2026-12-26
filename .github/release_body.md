# LuckyBlockTACZ 1.0.8 — Forge 1.20.1

## Overview
**VPB compatibility.** When Vic's Point Blank (`pointblank`) is installed, the Lucky Block loot pool
is extended with VPB firearms, ammo, attachments, blocks and misc items. You do **not** need to
install LuckyBlockVPB for this to work — LuckyBlockTACZ detects VPB at runtime.

## Added
- **VPB loot pool (133 entries)** — added when `pointblank` is loaded:
  - 61 VPB firearms (`pointblank:<gun>`), rare weapons raised to RARE / EPIC rarity
  - 20 VPB ammo stacks (2–60 rounds)
  - 50 VPB attachments
  - 2 VPB blocks (`printer`, `workstation`)
  - 4 VPB misc items (`guninternals`, `gunmetal_mesh`, `gunmetal_nugget`, `processor`)
- **Optional runtime gating** — every VPB entry has `requiredMod=pointblank`; if VPB is not installed
  the entries are skipped and the loot pool is unchanged (TACZ-only).
- **VPB entries are bare items** — VPB guns need no NBT, so they drop as plain `pointblank:*` items.
- **Loot ID validation** — `validateLootIds` now also cross-checks the VPB entries against
  `tools/vpb-reference-ids.json`.

## Notes
- Install **either** LuckyBlockTACZ **or** Lucky Block VPB — do not install both. They are separate
  Lucky Block mods for TACZ and VPB; this release makes LuckyBlockTACZ optionally include VPB loot.
- TACZ loot, drop chances, vanilla item pool, config keys, advancements and rendering are unchanged.

## Requirements
- Forge 1.20.1 (47.x)
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+
- Vic's Point Blank 2.2.0+ (optional — enables the VPB loot pool)

---

# LuckyBlockTACZ 1.0.8 — Forge 1.20.1

## 概述
**VPB 兼容。** 安装 Vic's Point Blank（`pointblank`）后，幸运方块的掉落池会并入 VPB 的枪械、弹药、
配件、方块与杂物。**无需**安装 LuckyBlockVPB —— LuckyBlockTACZ 会在运行时自动探测 VPB。

## 新增
- **VPB 掉落池（133 条）** —— 检测到 `pointblank` 时加入：
  - 61 把 VPB 枪械（`pointblank:<枪>`），重武器/狙击升为 RARE / EPIC
  - 20 种 VPB 弹药（2–60 发）
  - 50 种 VPB 配件
  - 2 个 VPB 方块（`printer`、`workstation`）
  - 4 种 VPB 杂物（`guninternals`、`gunmetal_mesh`、`gunmetal_nugget`、`processor`）
- **可选运行时开关** —— 每条 VPB 条目都带 `requiredMod=pointblank`；未装 VPB 时这些条目被跳过，
  掉落池保持原样（仅 TACZ）。
- **VPB 条目为裸物品** —— VPB 枪械无需 NBT，直接以 `pointblank:*` 物品形式掉落。
- **掉落 ID 校验** —— `validateLootIds` 现在也会对照 `tools/vpb-reference-ids.json` 校验 VPB 条目。

## 说明
- **LuckyBlockTACZ 与 Lucky Block VPB 二选一**，不要同时安装。两者分别是 TACZ 与 VPB 的独立幸运方块；
  本版本让 LuckyBlockTACZ 在装了 VPB 时可选地并入 VPB 掉落。
- TACZ 掉落、掉落概率、原版物品池、配置项、进度与渲染均无改动。

## 依赖
- Forge 1.20.1（47.x）
- TaCZ（永恒枪械工坊：零）1.2.0+
- Vic's Point Blank 2.2.0+（可选 —— 启用 VPB 掉落池）
