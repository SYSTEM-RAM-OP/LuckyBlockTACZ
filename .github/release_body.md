## LuckyBlock TACZ 1.0.2 — NeoForge 1.21.1 (Beta)

**Minecraft 1.21.1 · NeoForge 21.1**

Maintenance build on top of 1.0.1. No gameplay changes — the loot table, config, advancements and world generation are identical.

> **Beta.** The 1.21.1 NeoForge line still has not been playtested in a live instance. Back up your world before adding it to an existing save.

### Fixed

- **Removed two dependency entries that pointed nowhere.** `neoforge.mods.toml` still carried `lrtactical` and `delta_wt` as optional dependencies, inherited from the Forge 1.20.1 metadata. Neither mod has a NeoForge 1.21.1 build, so those entries only produced dead links on the file page. They are gone; the runtime soft-dependency check is unchanged, so the Green Grape consumables, melee weapons and the 11 Delta WT knives are still skipped cleanly when those mods are absent.

The remaining dependency list is now exactly what the mod actually needs:

| Mod | Type | Version |
| --- | --- | --- |
| NeoForge | required | `[21.1.0,)` |
| Minecraft | required | `[1.21.1]` |
| TaCZ | required | `[1.2.0,)` |

### Unchanged from 1.0.1

268 guaranteed drop sets (70 guns with matched ammo, 50 gun + ammo + attachment bundles, 117 attachments, 10 consumables, 3 melee, 11 Delta knives, 6 throwables, 1 flash shield) · five rarity tiers with two-layer weighting · config file with hot reload · `/lbtacz info|reload|stats|give|list` plus the `LuckyBlockApi` command-extension hook · multi-block jackpot · five advancements · block-entity renderer · chest loot injection · underground generation · shrine structure · 9-dirt recipe · English and Chinese localization.

### Requirements

- Minecraft **1.21.1**
- NeoForge **21.1.x** (built against 21.1.249)
- Java **21**
- **TaCZ 1.2.0 or newer** — `tacz-neoforge-1.21.1-1.2.0-hotfix.jar` is what this was built against

### Install

Drop the jar into `.minecraft/mods` next to TaCZ. No dependency on the original Lucky Block mod.

### Maven

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.2'
}
```

---

## 幸运方块 TACZ 1.0.2 — NeoForge 1.21.1（Beta）

**Minecraft 1.21.1 · NeoForge 21.1**

基于 1.0.1 的维护版本。玩法没有变化——掉落表、配置文件、进度与世界生成完全一致。

> **Beta。** 1.21.1 NeoForge 线仍未在实机环境中完整试玩。把它加进已有存档前请先备份。

### 修复

- **移除了两条指向空处的依赖声明。** `neoforge.mods.toml` 里仍保留着从 Forge 1.20.1 元数据带过来的 `lrtactical` 与 `delta_wt` 可选依赖。这两个模组没有 NeoForge 1.21.1 版本，留着只会在文件页面产生两个打不开的链接。现已删除；运行时的软依赖检测逻辑未动，因此在缺少这两个模组时，绿葡萄消耗品、近战武器与 11 把三角洲刀仍会被干净地跳过。

现在的依赖列表就是模组真正需要的东西：

| 模组 | 类型 | 版本 |
| --- | --- | --- |
| NeoForge | 必需 | `[21.1.0,)` |
| Minecraft | 必需 | `[1.21.1]` |
| TaCZ | 必需 | `[1.2.0,)` |

### 沿用 1.0.1

268 组必定成套的掉落（70 把枪配同口径弹药、50 组三件套、117 个配件、10 种消耗品、3 把近战、11 把三角洲刀、6 种投掷物、1 面闪盾）· 五档稀有度两层加权 · 配置文件与热重载 · `/lbtacz info|reload|stats|give|list` 与 `LuckyBlockApi` 命令扩展接口 · 多方块大奖 · 五个进度 · 方块实体渲染 · 箱子战利品注入 · 地下生成 · 神殿结构 · 9 泥土合成 · 中英双语。

### 前置要求

- Minecraft **1.21.1**
- NeoForge **21.1.x**（构建于 21.1.249）
- Java **21**
- **TaCZ 1.2.0 及以上** —— 本版本使用 `tacz-neoforge-1.21.1-1.2.0-hotfix.jar` 构建

### 安装

把 jar 放进 `.minecraft/mods`，与 TaCZ 放在一起。不依赖原版幸运方块模组。

### Maven

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.2'
}
```
