# LuckyBlockTACZ 1.0.7-Fix — Forge 1.20.1

## Overview
Community feedback: the surface Lucky Block shrine structure was far too common and too easy to find. This fix spreads its spawns out to a vanilla-pyramid-level rarity.

## Fixed
- **Structure spawn density** — the surface shrine (`luckyblocktacz:lucky_block_tacz_surface`) now uses `spacing: 32, separation: 8` instead of `spacing: 8, separation: 4`. That is roughly 16x fewer shrines per world (about one per 512x512 block area, in line with desert/jungle pyramids and villages) instead of one per 128x128 blocks.
- Everything else is unchanged: loot tables, drop chances, vanilla item pool, config keys, advancements, and rendering.

## Notes
- Existing worlds: already-generated chunks keep their old shrines; newly generated chunks use the new spacing.
- No config change needed.

## Requirements
- Forge 1.20.1 (47.x)
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+

---

# LuckyBlockTACZ 1.0.7-Fix — Forge 1.20.1

## 概述
社区反馈：地表的幸运方块神殿结构过于密集、太容易找到。本修复将其生成间距放宽到与原版金字塔相当的水平。

## 修复
- **结构生成密度** — 地表神殿（`luckyblocktacz:lucky_block_tacz_surface`）由 `spacing: 8, separation: 4` 改为 `spacing: 32, separation: 8`。世界中的神殿数量约减少 16 倍（约每 512×512 区块面积一座，与沙漠/丛林金字塔、村庄同级），不再是每 128×128 格就有一座。
- 其余内容不变：掉落表、掉落概率、原版物品池、配置项、进度与渲染均无改动。

## 说明
- 已有存档：已生成的区块保留原有神殿；新生成的区块采用新间距。
- 无需修改配置。

## 依赖
- Forge 1.20.1（47.x）
- TaCZ（永恒枪械工坊：零）1.2.0+
