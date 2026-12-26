# LuckyBlockTACZ 1.0.10 — Forge 1.20.1

## 概述
**VPB 兼容修正：枪械与弹药成对掉落。** 每个 VPB 枪械掉落现在都会**同时附带其对应的 VPB 弹药**（与 TACZ 枪械一致），不需要单独抽弹药。

## 修复
- **VPB 枪械与对应弹药配对掉落**：61 把 VPB 枪械各自附带其兼容弹药（共 20 种 VPB 弹药，数量沿用 1.0.8 的取值，如 9mm 60 发、12 号霰弹 48 发、火箭弹 2 发等）。
- 移除了上一版"不加入 VPB 弹药"的限制；独立 VPB 弹药条目仍不单独进入掉落池，弹药只随枪械配对掉落。
- 其他内容不变：TACZ 掉落池、掉落概率、原版物品池、配置、进度与渲染保持原样。

## 说明
- **LuckyBlockTACZ 与 Lucky Block VPB 二选一**，不要同时安装。
- 装 VPB 时自动并入 VPB 的枪械/配件/方块/杂物（61+50+2+4），未装 VPB 时这些条目自动跳过。

## 依赖
- Forge 1.20.1（47.x）
- TaCZ（永恒枪械工坊：零）1.2.0+
- Vic's Point Blank 2.2.0+（可选 —— 启用 VPB 掉落池）

---

# LuckyBlockTACZ 1.0.10 — Forge 1.20.1

## Overview
**VPB compatibility fix: guns now drop paired with their ammo.** Every VPB gun drop now comes
together with its **matching VPB ammo** (just like TACZ guns), so you no longer need to roll for ammo
separately.

## Fixed
- **VPB guns drop together with their matching ammo**: each of the 61 VPB guns now includes its
  compatible VPB ammo (20 ammo types, using the 1.0.8 amounts — e.g. 60 rounds of 9mm, 48 of 12 gauge,
  2 rockets, etc.).
- Removed the previous "no VPB ammo" restriction; standalone VPB ammo entries still do not appear in
  the loot pool — ammo only drops paired with its gun.
- Nothing else changed: TACZ loot, drop chances, vanilla item pool, config, advancements and rendering
  stay the same.

## Notes
- Install **either** LuckyBlockTACZ **or** Lucky Block VPB — do not install both.
- With VPB installed, its firearms/attachments/blocks/misc are merged automatically (61+50+2+4); when
  VPB is absent these entries are skipped.

## Requirements
- Forge 1.20.1 (47.x)
- TaCZ (Timeless & Classics Guns: Zero) 1.2.0+
- Vic's Point Blank 2.2.0+ (optional — enables the VPB loot pool)
