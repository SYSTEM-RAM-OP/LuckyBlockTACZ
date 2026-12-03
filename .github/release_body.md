## LuckyBlock TACZ 1.0.3 — NeoForge 1.21.1 (Beta)

**Minecraft 1.21.1 · NeoForge 21.1**

### Fixed

- **Startup crash introduced in 1.0.2.** The mod constructor still called `NeoForge.EVENT_BUS.register(this)`, a leftover from the Forge build where that class also carried a tick handler. NeoForge's event bus rejects such a registration outright — `IllegalArgumentException: class net.mcreator.luckyblocktacz.LuckyblocktaczMod has no @SubscribeEvent methods, but register was called anyway.` — which aborted mod construction and took the whole game down at boot. The call and its now-unused import are gone.
- Audited every remaining event subscriber afterwards: each `@EventBusSubscriber` class owns at least one `@SubscribeEvent` method, so no other class can trip the same check.

### Verified

- Boots on a dedicated NeoForge 21.1.249 / Minecraft 1.21.1 server together with TaCZ 1.2.0-hotfix: mod list resolved, `config/luckyblocktacz-common.toml` generated with all six sections, 1508 recipes and 1428 advancements loaded, server reached `Done (1.445s)` with no mod errors.

### Notes

- Carries over 1.0.2: the `lrtactical` and `delta_wt` optional dependencies were removed from `neoforge.mods.toml` because neither mod has a NeoForge 1.21.1 build. Their loot entries still degrade gracefully through the runtime `ModList` check.
- No loot, config, advancement or world generation changes in this build.

### Requirements

- Minecraft 1.21.1
- NeoForge 21.1 or newer
- [TaCZ] Timeless and Classics Zero **1.2.0 or newer** (`tacz-neoforge-1.21.1-1.2.0-hotfix.jar`)

### Installation

Drop the jar into `.minecraft/mods` next to TaCZ. Break the lucky block to roll a random TaCZ firearm together with its matched ammo.

### Maven

```groovy
repositories { maven { url 'https://jitpack.io' } }
dependencies { modImplementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.3' }
```

---

## LuckyBlock TACZ 1.0.3 — NeoForge 1.21.1（Beta）

**Minecraft 1.21.1 · NeoForge 21.1**

### 修复

- **修复 1.0.2 引入的启动崩溃。** 模组构造器里仍留着 Forge 版的 `NeoForge.EVENT_BUS.register(this)`（Forge 版这个类还带一个 tick 处理器）。NeoForge 的事件总线会直接拒绝这种注册——`IllegalArgumentException: class net.mcreator.luckyblocktacz.LuckyblocktaczMod has no @SubscribeEvent methods, but register was called anyway.`——导致模组构造失败，游戏在启动阶段整体崩溃。该调用与随之失效的 import 已删除。
- 随后审计了全部事件订阅者：每个 `@EventBusSubscriber` 类都至少拥有一个 `@SubscribeEvent` 方法，不存在第二处会触发同样检查的类。

### 已验证

- 在 NeoForge 21.1.249 / Minecraft 1.21.1 专用服务器上搭配 TaCZ 1.2.0-hotfix 实跑通过：模组列表正常解析，`config/luckyblocktacz-common.toml` 六个配置段全部生成，1508 个配方与 1428 个进度加载成功，服务器输出 `Done (1.445s)`，无模组报错。

### 说明

- 沿用 1.0.2 的改动：`neoforge.mods.toml` 中移除了 `lrtactical` 与 `delta_wt` 两个可选依赖，因为它们都没有 NeoForge 1.21.1 构建。相关掉落仍通过运行期 `ModList` 检测优雅降级。
- 本版本没有改动掉落表、配置、进度或世界生成。

### 前置要求

- Minecraft 1.21.1
- NeoForge 21.1 或更高
- [TaCZ] Timeless and Classics Zero **1.2.0 或更高**（`tacz-neoforge-1.21.1-1.2.0-hotfix.jar`）

### 安装

把 jar 放进 `.minecraft/mods`，与 TaCZ 并列即可。挖掉幸运方块，随机掉出一把 TaCZ 枪械及配套弹药。

### Maven

```groovy
repositories { maven { url 'https://jitpack.io' } }
dependencies { modImplementation 'com.github.SYSTEM-RAM-OP:LuckyBlockTACZ:neoforge-1.0.3' }
```
