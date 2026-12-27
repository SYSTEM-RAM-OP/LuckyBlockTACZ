# LuckyBlockTACZ 1.0.12 — Forge 1.20.1

## 概述
**改为"共存 + 共享标签页"策略：各管各的掉落池。** LuckyBlockTACZ 只负责原版 + TACZ 内容，移除全部 VPB 交叉掉落条目；与 Lucky Block VPB 可同时安装。

## 变更
- **移除 VPB 交叉掉落**：掉落池不再并入 VPB 枪械/弹药/配件/方块/杂物（移除 61 把 VPB 枪 + 50 个 VPB 配件 + 2 个 VPB 方块 + 4 个 VPB 杂物），也不再加载 `tools/vpb-reference-ids.json`。本模组的掉落池只包含：原版物品、TACZ 枪械与对应弹药、TACZ 配件、LRTactical 战术装备、DeltaForce 近战刀皮。
- **移除 `cross_mod_weight` 配置**：交叉模组概率加权已无意义，配置项删除。
- **共存共享标签页**：LuckyBlockTACZ 始终创建 `luckyblocktacz:lucky_block_tacz_tab` 标签页；同时安装 Lucky Block VPB 时，Lucky Block VPB 会把它的幸运方块挂到这个共享标签页（不另建标签页）。
- **依赖清理**：发布流程中不再声明 VPB 为可选前置。
- 掉落概率、配置段、命令、进度与渲染保持原样。

## 说明
- LuckyBlockTACZ 与 Lucky Block VPB **可以同时安装**，各管各的掉落池，互不交叉也不会重复掉落。
- 只装 LuckyBlockTACZ 时掉落池只有原版 + TACZ 内容；想要 VPB 掉落请另外安装 Lucky Block VPB。

## 依赖
- Forge 1.20.1（47.x）
- TaCZ（永恒枪械工坊：零）1.2.0+
- LRTactical（可选）、DeltaForce Melee Pack（可选）

---

# LuckyBlockTACZ 1.0.12 — Forge 1.20.1

## Overview
**Switched to the "coexist + shared creative tab" model: each mod owns its own loot pool.** LuckyBlockTACZ now only manages vanilla + TACZ content; all VPB cross-mod loot entries are removed, and it can run alongside Lucky Block VPB.

## Changed
- **Removed VPB cross-mod loot**: the loot pool no longer merges VPB guns/ammo/attachments/blocks/misc (61 VPB guns, 50 VPB attachments, 2 VPB blocks, 4 VPB misc removed) and `tools/vpb-reference-ids.json` is no longer loaded. The pool now contains only: vanilla items, TACZ guns with matching ammo, TACZ attachments, LRTactical gear and DeltaForce melee skins.
- **Removed the `cross_mod_weight` config**: cross-mod weighting no longer applies.
- **Coexistence & shared creative tab**: LuckyBlockTACZ always registers `luckyblocktacz:lucky_block_tacz_tab`; when Lucky Block VPB is also installed it appends its lucky block to this shared tab instead of creating another tab.
- **Dependency cleanup**: the release flow no longer lists VPB as an optional dependency.
- Drop chances, config sections, commands, advancements and rendering are unchanged.

## Notes
- LuckyBlockTACZ and Lucky Block VPB **can be installed together**; each manages its own loot pool with no cross entries and no duplicate drops.
- With only LuckyBlockTACZ installed the pool is vanilla + TACZ content; install Lucky Block VPB separately for VPB drops.

## Requirements
- Forge 1.20.1 (47.x)
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+
- LRTactical (optional), DeltaForce Melee Pack (optional)
