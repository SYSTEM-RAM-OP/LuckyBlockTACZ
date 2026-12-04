# LuckyBlockTACZ — 扩展计划 (PLAN)

> Stage A 产出。本文件只描述计划，不含实现代码。
> 目标 MC 1.20.1 / Forge 47.4.13 / Gradle plugin `net.neoforged.moddev.legacyforge` 2.0.121 / Java 17（现代 legacyforge 线，MCP→mojmap 命名，metadata 为 `META-INF/mods.toml`）。

---

## 0. 当前代码状态（recon 结论）

| 文件 | 作用 |
| --- | --- |
| `src/main/java/net/mcreator/luckyblocktacz/LuckyBlockLoot.java` (412 行) | 全部掉落逻辑。私有 `LootEntry{baseItem,nbtString,count,requiredMod}`、`LootSet{entries,requiredMod,secondaryMod}` + `isAvailable()`（`ModList.get().isLoaded`）。`private static final List<LootSet> LOOT_TABLE` 在 static 块（104–376 行）用 8 个工厂方法填充约 240 条：`gun`、`lrMelee`、`flashShield`、`deltaMelee`、`throwable`、`attachment`、`gunWithAttachment`、`consumable`。`dropRandomGunAndAmmo(Level,BlockPos)` 过滤 `isAvailable()` 后 `random.nextInt(size)` **均匀**抽 1 个 set，逐 entry 用 `spawnItem` 生成 `ItemEntity`（`stack.setTag(TagParser.parseTag(nbt))`，1.20.1 旧组件前 API）。 |
| `src/main/java/net/mcreator/luckyblocktacz/procedures/LuckyBlockDropProcedure.java` | `@Mod.EventBusSubscriber`（FORGE bus，双方）+ `@SubscribeEvent onBlockBreak(BlockEvent.BreakEvent)`：比较 `BuiltInRegistries.BLOCK.getKey(...)` == `luckyblocktacz:lucky_block_tacz` 后调用掉落。`execute()` 是空方法。 |
| `src/main/java/net/mcreator/luckyblocktacz/block/LuckyBlockTACZBlock.java` | `extends Block`（**未实现 EntityBlock**），`getLightBlock→15`、`getDrops→List.of()`、`onDestroyedByPlayer` 调空 `execute()`。 |
| `src/main/java/net/mcreator/luckyblocktacz/init/LuckyblocktaczModBlocks.java` | `RegistryObject<Block> LUCKY_BLOCK_TACZ`（注意类型是 `Block`，不是 `LuckyBlockTACZBlock`）；文件头标注 **MCreator 每次 build 会重新生成**。 |
| `src/main/java/net/mcreator/luckyblocktacz/command/LuckyBlockTACZCommandCommand.java` | 已有 `/luckyblocktacz` 命令注册（`RegisterCommandsEvent` + `@Mod.EventBusSubscriber` 静态方法），调用空 procedure。 |
| `src/main/java/net/mcreator/luckyblocktacz/LuckyblocktaczMod.java` | `@Mod("luckyblocktacz")`，`MODID`，`LOGGER`，注册 blocks/items/tabs/GLM，`PACKET_HANDLER`，`TickEvent.ServerTickEvent` 的工作队列。含 `// Start/End of user code block` 标记。 |
| `src/main/java/net/mcreator/luckyblocktacz/loot/AddItemLootModifier.java` + `data/luckyblocktacz/loot_modifiers/lucky_block_in_chests.json` | 箱子 GLM（chance 0.1）。 |
| `build.gradle` | `validateLootIds` 任务：正则扫描 `LuckyBlockLoot.java` 的 `LOOT_TABLE.add(gun("x", "y"));` 等**固定语句形状**，与 `tools/reference-ids.json` 比对，`check` 依赖它。 |
| 资源 | `assets/luckyblocktacz/{blockstates,models,textures,lang/*.json}`、`data/luckyblocktacz/{worldgen,structures,loot_tables,recipes,advancements/recipes/*}`、`META-INF/mods.toml`、`elements/LuckyBlockTACZ.mod.json`。 |

**硬约束（后续阶段必须遵守）**

1. **Java 代码零注释**：B/C 写入的任何 `.java` 不得出现 `//`、`/* */`、javadoc。MCreator 已存在的注释不要新增、也不必删。
2. **不得破坏 `validateLootIds`**：`LOOT_TABLE.add(gun("aa12", "12g"));` 这类调用语句的**字面形状不能改**（不能包一层 `LOOT_TABLE.add(rare(gun(...)))`，否则正则静默匹配 0 条并通过错误数据）。稀有度/分级信息必须在**工厂方法体内**记录（新增 `LootSet.key` / `LootSet.kind` 字段）或事后分类，不能改调用点。
3. **不新增外部依赖**：只用 Forge 1.20.1 核心 + 现有模板（已含 mixin/mixinextras，不用它）。
4. **不动 `guns/` 目录**（本地 gitignore 工作目录）、不动 `elements/`、不改 `mods.toml` 依赖。
5. 构建只走 `mc_gradle`，`gradlew.bat` 里的 JAVA_HOME/GRADLE_USER_HOME 绕过不要动。

---

## 1. 特性 4 — 配置文件（Forge `ForgeConfigSpec`，COMMON）

**新增文件**

- `src/main/java/net/mcreator/luckyblocktacz/config/LuckyBlockConfig.java`（B 骨架）
  ```java
  public final class LuckyBlockConfig {
      public static final ForgeConfigSpec SPEC;
      public static final ForgeConfigSpec.BooleanValue DROP_ENABLED;
      public static final ForgeConfigSpec.IntValue DROP_SETS_PER_BREAK;
      public static final ForgeConfigSpec.DoubleValue SCATTER_RADIUS;
      public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> TIER_CHANCES;
      public static final ForgeConfigSpec.ConfigValue<List<? extends Integer>> TIER1_WEIGHTS;
      ... TIER2_WEIGHTS / TIER3_WEIGHTS / TIER4_WEIGHTS
      public static final ForgeConfigSpec.EnumValue<Rarity> GUN_RARITY;
      ... GUN_WITH_ATTACHMENT_RARITY / ATTACHMENT_RARITY / CONSUMABLE_RARITY
      ... MELEE_RARITY / THROWABLE_RARITY / SHIELD_RARITY
      public static final ForgeConfigSpec.ConfigValue<List<? extends String>> ID_OVERRIDES;
      public static final ForgeConfigSpec.BooleanValue JACKPOT_ENABLED;
      public static final ForgeConfigSpec.IntValue JACKPOT_MIN_BLOCKS;
      public static final ForgeConfigSpec.IntValue JACKPOT_RADIUS;
      public static final ForgeConfigSpec.IntValue JACKPOT_WINDOW_SECONDS;
      public static final ForgeConfigSpec.IntValue JACKPOT_REWARD_SETS;
      public static final ForgeConfigSpec.IntValue JACKPOT_REWARD_TIER;
      public static final ForgeConfigSpec.BooleanValue JACKPOT_ANNOUNCE;
      public static final ForgeConfigSpec.BooleanValue JACKPOT_SOUND;
      public static final ForgeConfigSpec.BooleanValue ADVANCEMENTS_ENABLED;
      public static final ForgeConfigSpec.BooleanValue RENDER_ENABLED;
      public static final ForgeConfigSpec.DoubleValue RENDER_SCALE;
      public static final ForgeConfigSpec.DoubleValue RENDER_SPIN;
      public static final ForgeConfigSpec.DoubleValue RENDER_BOB;
      static { /* build SPEC, 只赋值不注释 */ }
      private LuckyBlockConfig() {}
  }
  ```
- 注册在 `LuckyblocktaczMod` 构造器里（一行）：
  `ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, LuckyBlockConfig.SPEC, "luckyblocktacz-common.toml");`
  落地路径：客户端 `.minecraft/config/luckyblocktacz-common.toml`，服务端 `<server>/config/luckyblocktacz-common.toml`（COMMON 文件后缀 `-common`）。

**TOML 布局（最终用户看到的内容）**

```toml
[general]
  drop_enabled = true
  drop_sets_per_break = 1        # 1..4
  scatter_radius = 0.5           # 0.0..3.0
[tiers]
  tier_chances = [45, 30, 18, 7] # 4 个整数，和必须为 100
  tier1_weights = [100, 40, 8, 0, 0]   # [COMMON, UNCOMMON, RARE, EPIC, LEGENDARY]
  tier2_weights = [60, 70, 25, 5, 0]
  tier3_weights = [20, 50, 60, 20, 3]
  tier4_weights = [0, 15, 50, 45, 12]
[rarity]
  gun_rarity = "UNCOMMON"          # 8 个 defineEnum
  gun_with_attachment_rarity = "EPIC"
  attachment_rarity = "COMMON"
  consumable_rarity = "COMMON"
  melee_rarity = "RARE"
  throwable_rarity = "RARE"
  shield_rarity = "LEGENDARY"
  id_overrides = []                # 例: "gun:ak47=LEGENDARY", "attachment:muzzle_brake=COMMON"
[jackpot]
  jackpot_enabled = true
  min_blocks = 5
  radius = 16
  window_seconds = 10
  reward_sets = 6
  reward_tier = 4
  announce = true
  sound = true
[advancements]
  advancements_enabled = true
[rendering]
  render_enabled = true
  render_scale = 0.6
  render_spin = 90.0               # deg/s
  render_bob = 0.15
```

**已核验 API（来源：https://docs.minecraftforge.net/en/1.20.1/misc/config/ ，2026-11-24）**

- `new ForgeConfigSpec.Builder()`；`Builder#define(String,boolean)->BooleanValue`、`defineInRange(String,int,int,int)->IntValue`、`defineInRange(String,double,double,double)->DoubleValue`、`defineEnum(String,V)->EnumValue<V>`、`defineListAllowEmpty(String,List<? extends T>,Predicate<Object>)->ConfigValue<List<? extends T>>`、`comment(String...)`、`translation(String)`、`push/pop`、`build()`；`ConfigValue#get()`。
- 命令行/JVM 侧：`ModConfig.Type` 取值 `CLIENT/COMMON/SERVER`；`ModLoadingContext.get().registerConfig(Type, ForgeConfigSpec)`。

**设计决定**

- 用 **COMMON** 而不是 SERVER：服务端和客户端都要读（渲染开关在客户端读，掉落/大奖在服务端读），COMMON 两边都会加载。
- 配置**不**暴露 worldgen 结构/频率旋钮：`worldgen/*.json`（`configured_feature` / `placed_feature` / `structure_set` / `biome_modifier`）由数据包系统加载，`ForgeConfigSpec` 无法反写这些 JSON；硬塞一个没人读的键是假开关。频率现状记录在 `src/main/resources/data/luckyblocktacz/worldgen/`，如需调节走数据包覆盖（README 说明）。
- 箱子 GLM 的 0.1 概率同样写死在 `loot_modifiers/lucky_block_in_chests.json`，不在 config 里造重复开关。

**风险**：`ConfigValue#get()` 在 config 尚未加载时会抛 `IllegalStateException`（常见：top-level static 初始化早于 config load）。所有 config 读取必须集中在 `LuckyBlockLoot.private static Snapshot build()`（只由 `rebuildCache()` 触发）里，并对 `IllegalStateException` 兜底回落到内置默认值。

---

## 2. 特性 5 — 稀有度加权

**新增/修改**

- `src/main/java/net/mcreator/luckyblocktacz/loot/Rarity.java`（B）：`public enum Rarity { COMMON, UNCOMMON, RARE, EPIC, LEGENDARY }`，配 `public static final Rarity[] ORDERED = values();` 与 `public int index()`。
- `LuckyBlockLoot` 内的 `LootSet` 增加两个字段（**只改字段与方法体，不动 `LOOT_TABLE.add(...)` 调用行**）：
  - `String key`：`gun` → `"gun:" + gunId`，`gunWithAttachment` → `"gunatt:" + gunId`，`attachment` → `"attachment:" + id`，`consumable` → `"consumable:" + id`，`lrMelee` → `"melee:" + id`，`deltaMelee` → `"delta:" + id`，`throwable` → `"throwable:" + id`，`flashShield` → `"shield:flash"`。
  - `Kind kind`：内部 enum `GUN, GUN_WITH_ATTACHMENT, ATTACHMENT, CONSUMABLE, MELEE, THROWABLE, SHIELD`，由对应工厂方法写入。
- **关键结构约束**：`LootEntry` / `LootSet` 是 `LuckyBlockLoot` 的 `private static` 内部类，外部类无法引用。因此**不**拆出 `LootSnapshot.java` / `LootClassifier.java` 独立文件，加权与分类全部留在 `LuckyBlockLoot` 内部：
  ```java
  private static final class Snapshot {                 /* 不可变快照 */
      final Map<Rarity, List<LootSet>> byRarity;
      final int[] tierChances;
      final int[][] tierWeights;
  }
  private static volatile Snapshot SNAPSHOT;
  private static Snapshot snapshot();
  public  static synchronized void rebuildCache();      /* 重读 config → 过滤 → 分类 → 建表 → 发布 */
  private static Rarity classify(LootSet set);          /* ①ID_OVERRIDES ②kind 默认 ③COMMON */
  private static LootSet pick(Snapshot s, RandomSource random, int forcedTier);
  ```
  只有 `Rarity` 需要独立文件（config 的 `defineEnum` 要引用它，且它不依赖内部类）。对外只暴露 `rebuildCache()` / `dropRandomGunAndAmmo(...)` / `spawnJackpot(...)`。

**算法（两层加权，可解释）**

1. 按 `tier_chances` 抽 tier（索引 0..3，和必须 100，校验不过则回落默认）。
2. 取该 tier 的 5 元权重向量；把所有 `weight>0 && byRarity 非空` 的稀有度按权重抽一个。
3. 在该稀有度内**均匀**抽一个 set（沿用现有语义）。
4. `drop_sets_per_break` 循环重复 1–3（同一次 break 内不重复抽同一个 set；不足则提前结束）。

`equal-weight` 的旧行为被完全替换；`isAvailable()` 过滤仍在构建快照时做一次（`ModList` 在 config reload 时重新评估）。

**风险**：稀有度按 `kind` 默认值时，117 个 attachment 全落 COMMON → COMMON 内部单个 attachment 的命中率极低（0.44/117 ≈ 0.38%），这是预期行为（附件本来就是凑数），README 里写清楚。

---

## 3. 特性 8 — 掉落分级（tier）

与特性 5 合并实现（同一个 `dropRandomGunAndAmmo` 重写），但概念上分离：

- **稀有度** = 物品质量等级（5 级，由一个 set 的物品类别/ID 覆盖表决定，静态）。
- **分级/tier** = 一次掉落的“运气档位”（1..4），只决定**用哪条稀有度权重向量**，不直接决定物品。

**默认分布（可核对）**

`tier_chances = [45,30,18,7]`，权重向量见表。设某 tier 的权重和为 S，则

`P(rarity) = Σ_t P(t) · (w_t(rarity) / S_t)`

代入默认值：

| rarity | P | 计算 |
| --- | --- | --- |
| COMMON | 44.01% | .45·100/148 + .30·60/160 + .18·20/153 + .07·0 |
| UNCOMMON | 32.03% | .45·40/148 + .30·70/160 + .18·50/153 + .07·15/122 |
| RARE | 17.05% | .45·8/148 + .30·25/160 + .18·60/153 + .07·50/122 |
| EPIC | 5.87% | .30·5/160 + .18·20/153 + .07·45/122 |
| LEGENDARY | 1.04% | .18·3/153 + .07·12/122 |

单个具体物品：`P(item) = P(rarity) / |该稀有度可用 set 数|`。档位内对比：tier1 只有 8/148 = 5.4% 出 RARE 以上，tier4 是 (50+45+12)/122 = 87.7% 出 RARE 以上，这就是“分级”的可见效果。

**风险**：`TIER*_WEIGHTS` 是长度 5 的整数列表，用户写错长度/和不为 100 时行为必须确定（回落默认 + `LOGGER.warn`），不能抛异常把服务器初始化打断。

---

## 4. 特性 6 — 进度（advancements）

**新增 JSON（C 负责，1.20.1 数据包格式，已对照真实 vanilla `story/root.json` 核验）**

- `src/main/resources/data/luckyblocktacz/advancements/root.json` — 根（属性 `background`）
  ```json
  {
    "display": {
      "background": "minecraft:textures/gui/advancements/backgrounds/stone.png",
      "icon": { "item": "luckyblocktacz:lucky_block_tacz" },
      "title": { "translate": "advancements.luckyblocktacz.root.title" },
      "description": { "translate": "advancements.luckyblocktacz.root.description" },
      "frame": "task", "show_toast": true, "announce_to_chat": false, "hidden": false
    },
    "criteria": { "code": { "trigger": "minecraft:impossible" } },
    "requirements": [ ["code"] ]
  }
  ```
- `first_lucky_block.json` — parent `luckyblocktacz:root`（砸开幸运方块）
- `armed.json` — parent `luckyblocktacz:first_lucky_block`（获得枪）
- `fully_armed.json` — parent `luckyblocktacz:armed`（获得带配件的枪）
- `jackpot.json` — parent `luckyblocktacz:armed`，`"frame": "challenge"`，`"announce_to_chat": true`

除 `root.json` 外的四个子节点文件 `criteria` 都是 `{"code":{"trigger":"minecraft:impossible"}}` + `"requirements":[["code"]]`，`parent` 分别指向上一级。

**新增代码**

- `src/main/java/net/mcreator/luckyblocktacz/advancement/LuckyAdvancements.java`（B 骨架 / C 体）：
  ```java
  public static void award(ServerPlayer player, String path) {
      MinecraftServer server = player.getServer();
      if (server == null) return;
      Advancement adv = server.getAdvancements().getAdvancement(new ResourceLocation(LuckyblocktaczMod.MODID, path));
      if (adv != null) player.getAdvancements().award(adv, "code");
  }
  ```
- 挂钩点：`first_lucky_block` 在 `LuckyBlockDropProcedure.onBlockBreak`（`event.getPlayer() instanceof ServerPlayer sp`）；`armed` / `fully_armed` 在 `LuckyBlockLoot` 掉落成功后按被抽中 set 的 `kind` 判定（`GUN`→armed，`GUN_WITH_ATTACHMENT`→fully_armed）；`jackpot` 在 `JackpotTracker` 触发成功时。
- `assets/luckyblocktacz/lang/en_us.json` 与 `zh_cn.json` 各加 10 个 key：`advancements.luckyblocktacz.{root,first_lucky_block,armed,fully_armed,jackpot}.{title,description}`。

**已核验 API（2026-11-24）**

- `net.minecraft.server.PlayerAdvancements#award(net.minecraft.advancements.Advancement, String)`（https://lexxie.dev/forge/1.20.1/net/minecraft/server/PlayerAdvancements.html）
- `ServerPlayer#getAdvancements() -> PlayerAdvancements`（https://lexxie.dev/forge/1.20.1/net/minecraft/server/level/ServerPlayer.html，方法摘要第 469 行）
- `MinecraftServer#getAdvancements() -> ServerAdvancementManager`；`ServerAdvancementManager#getAdvancement(ResourceLocation) -> @Nullable Advancement`（https://lexxie.dev/forge/1.20.1/net/minecraft/server/ServerAdvancementManager.html）
- `minecraft:impossible` 触发器存在：`net.minecraft.advancements.critereon.ImpossibleTrigger implements CriterionTrigger<ImpossibleTrigger.TriggerInstance>`（https://lexxie.dev/forge/1.20.1/net/minecraft/advancements/critereon/ImpossibleTrigger.html）
- 1.20.1 advancement JSON 键：`criteria` / `display{announce_to_chat,background,description{translate},frame,hidden,icon{item},show_toast,title}` / `requirements` / `parent` / `rewards` / `sends_telemetry_event`（真实 vanilla `story/root.json`：https://cdn.jsdelivr.net/gh/InventivetalentDev/minecraft-assets@1.20.1/data/minecraft/advancements/story/root.json）

**设计决定**：全部用 `minecraft:impossible` + 代码 `award`，不依赖 vanilla 触发器（`inventory_changed` 需要精确 NBT 匹配 TACZ 枪械，跨模组不稳定）。

**风险**：advancement `id` 必须与 `ResourceLocation` 完全一致（`luckyblocktacz:first_lucky_block` ↔ `data/luckyblocktacz/advancements/first_lucky_block.json`）；`display` 缺失 = 隐形进度，`background` 缺失 = 根节点不显示。

---

## 5. 多方块大奖（multi-block jackpot）

**新增文件**

- `src/main/java/net/mcreator/luckyblocktacz/jackpot/JackpotTracker.java`（B 骨架 / C 逻辑）
  ```java
  public final class JackpotTracker {
      public static void onLuckyBlockBroken(ServerLevel level, BlockPos pos, @Nullable ServerPlayer player)
      public static void reset()
      @Mod.EventBusSubscriber(modid = LuckyblocktaczMod.MODID)
      public static final class Events {
          @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event)
          @SubscribeEvent public static void onServerStopping(net.minecraftforge.event.server.ServerStoppingEvent event)
      }
  }
  ```
  内部：`private static long tick; private static final Map<ResourceKey<Level>, List<Break>> RECENT = new HashMap<>(); private record/class Break { BlockPos pos; long tick; }`（record 可用，Java 17；为省事用 `static final class`）。

**设计决定**

- **时钟用服务端 tick 计数**（在 `TickEvent.ServerTickEvent` 的 `Phase.END` 里 `tick++`），不用 `System.currentTimeMillis()`，也不用 `Level#getGameTime()`（后者本次未能 javap 核验）。窗口 = `window_seconds * 20` ticks。
- **不新增 ticker**：不在 BlockEntity 上做 tick，避免服务端每方块一次调度。
- 触发判定：把 `pos` 加入该维度的列表 → 剔除 `tick - entry.tick > windowTicks` 的旧条目 → 统计与 `pos` 的**三维欧氏距离** `<= radius` 的条目数（手写 `dx*dx+dy*dy+dz*dz`，不调 `BlockPos#distSqr`） → `>= min_blocks` 则触发并把该维度列表清空（防连爆刷屏）。
- 奖励：调用新公开入口 `LuckyBlockLoot.spawnJackpot(ServerLevel, BlockPos, @Nullable ServerPlayer)`（`LootSet` 是私有内部类，`JackpotTracker` 无法自己抽 set）：该方法内部 `reward_sets` 次用 `pick(snapshot(), random, reward_tier - 1)`（默认 tier 4）抽 set，再 `spawnItem` 在方块周围 `±0.5` 随机散布；返回实际抽到的 set 数量供播报/进度使用。
- 通告：`level.getServer().getPlayerList().getPlayers()` 里每个 `ServerPlayer#sendSystemMessage(Component.literal(...))`（默认仅同维度 64 格内）；`level.playSound(null, pos, SoundEvents.PLAYER_LEVELUP, SoundSource.MASTER, 1.0f, 1.0f)` 受 `[jackpot] sound` 控制。
- 线程安全：break 事件与 ServerTick 都在服务端主线程；仍把 `onLuckyBlockBroken` 声明 `synchronized`，`tick` 用 `volatile long`，`RECENT` 只在同步块内访问 —— 因为 `ModConfigEvent.Reloading` 可能在别的线程触发快照重建，两者不共享状态。

**已核验 API**

- `BlockEvent.BreakEvent#getLevel()/getState()/getPos()/getPlayer()` — 现有代码已编译通过（`net.minecraftforge.event.level.BlockEvent`）。
- `ServerPlayer#sendSystemMessage(Component)`、`#displayClientMessage(Component, boolean)`（ServerPlayer javadoc）。
- `MinecraftServer#getAdvancements()`；`PlayerList` 由 `MinecraftServer#getPlayerList()` 提供（方法摘要中 `PlayerList getPlayerList()` 已见于官方/lexxie 文档，见 §8 核验清单）。
- `Level#playSound(@Nullable Player, BlockPos, SoundEvent, SoundSource, float, float)` — **待 javap 确认**（§8）。

**风险**

- 大奖可能把 ~20 个 `ItemEntity` 一次性丢在地上，`item` 合并/超时无风险，但同一 tick 内大量生成在极低配服务端会瞬时卡顿 → `reward_sets` 上限设 16。
- 若服务端 `/reload` 或世界卸载，`RECENT` 必须清空（`ServerStoppingEvent` 订阅 + `reset()`）。

---

## 6. 特性 06 — 配置热重载

**机制（双通道，均不需要重启游戏）**

1. **自动（主通道）**：`src/main/java/net/mcreator/luckyblocktacz/LuckyBlockConfigEvents.java`（B）
   ```java
   @Mod.EventBusSubscriber(modid = LuckyblocktaczMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
   public final class LuckyBlockConfigEvents {
       @SubscribeEvent public static void onLoading(ModConfigEvent.Loading event)   { handle(event); }
       @SubscribeEvent public static void onReloading(ModConfigEvent.Reloading event) { handle(event); }
       private static void handle(ModConfigEvent event) {
           if (event.getConfig().getSpec() != LuckyBlockConfig.SPEC) return;
           LuckyBlockLoot.rebuildCache();
       }
   }
   ```
2. **手动（保险通道）**：`src/main/java/net/mcreator/luckyblocktacz/command/LuckyBlockReloadCommand.java`（B）
   `@Mod.EventBusSubscriber(modid = LuckyblocktaczMod.MODID)`（FORGE bus）+ `@SubscribeEvent register(RegisterCommandsEvent)`
   → `dispatcher.register(Commands.literal("lbtacz").then(Commands.literal("reload").requires(s -> s.hasPermission(2)).executes(ctx -> { LuckyBlockLoot.rebuildCache(); ctx.getSource().sendSuccess(() -> Component.literal("LuckyBlockTACZ loot cache rebuilt"), true); return 1; })))`
   **不复用** MCreator 生成的 `/luckyblocktacz`（那个文件会随生成器重写，且已被占用）。

**可变单例设计**

`LuckyBlockLoot` 内（`Snapshot` 是私有静态内部类，见 §2）：
```java
private static volatile Snapshot SNAPSHOT;
private static Snapshot snapshot() { Snapshot s = SNAPSHOT; return s != null ? s : build(); }
public static synchronized void rebuildCache() { SNAPSHOT = build(); }
private static Snapshot build() { /* 读 config、过滤 isAvailable、分类、算权重 */ }
```
`dropRandomGunAndAmmo` 每次掉落只调 `snapshot()` 后取 `pick(...)`，不缓存跨 tick 的 config 值。`rebuildCache()` **返回 void**（返回类型是私有内部类，公开方法不能暴露它）；命令和 `ModConfigEvent` 处理器把它当**语句**调用即可。

**已核验 API（2026-11-24）**

- `net.minecraftforge.fml.event.config.ModConfigEvent.Reloading`：`public static class ModConfigEvent.Reloading extends ModConfigEvent`，ctor `Reloading(ModConfig config)`，实现 `IConfigEvent` + `IModBusEvent`（**mod event bus**），继承 `getConfig()`；javadoc 明确：「Fired when the configuration is changed. This can be caused by a change to the config from a UI or from editing the file itself. IMPORTANT: this can fire at any time and may not even be on the server or client threads. Ensure you properly synchronize any resultant changes.」→ https://lexxie.dev/forge/1.20.1/net/minecraftforge/fml/event/config/ModConfigEvent.Reloading.html
- Forge 1.20.1 config 文档要求 `ModConfigEvent$Loading` / `$Reloading` 注册在 mod bus，且对**所有** config 触发，所以必须比较 `getConfig().getSpec()`：https://docs.minecraftforge.net/en/1.20.1/misc/config/
- `RegisterCommandsEvent`：在 `MinecraftForge.EVENT_BUS`；`getDispatcher() -> CommandDispatcher<CommandSourceStack>`；`getCommandSelection() -> Commands.CommandSelection`；`getBuildContext() -> CommandBuildContext` → https://lexxie.dev/forge/1.20.1/net/minecraftforge/event/RegisterCommandsEvent.html
- `CommandSourceStack#hasPermission(int)->boolean`、`#sendSuccess(java.util.function.Supplier<Component>, boolean)`、`#sendFailure(Component)`、`#getServer() -> MinecraftServer` → https://lexxie.dev/forge/1.20.1/net/minecraft/commands/CommandSourceStack.html

**诚实说明（写进 README）**：1.20.1 没有公开 API 可以强制“从磁盘重新读 config 文件”；文件编辑由 Forge 的 watcher 触发 `ModConfigEvent.Reloading` 自动生效，`/lbtacz reload` 只重建**派生缓存**（稀有度表、权重表、可用性过滤），不重读文件。watcher 的具体实现类本次未能核验（UNVERIFIED），因此手动命令作为兜底路径保留。

**风险**：`Reloading` 可能不在主线程 → `rebuildCache()` 必须 `synchronized` + `volatile` 发布，且内部不接触 `Level`/`Server`。

---

## 7. 特性 07 — 方块实体 + 自定义渲染

**新增文件**

- `src/main/java/net/mcreator/luckyblocktacz/init/LuckyBlockEntityTypes.java`（B，**不要放进 `LuckyblocktaczModBlocks`，那个文件会被 MCreator 重写**）
  ```java
  public class LuckyBlockEntityTypes {
      public static final DeferredRegister<BlockEntityType<?>> REGISTRY =
          DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, LuckyblocktaczMod.MODID);
      public static final RegistryObject<BlockEntityType<LuckyBlockEntity>> LUCKY_BLOCK =
          REGISTRY.register("lucky_block_tacz", () -> BlockEntityType.Builder.of(LuckyBlockEntity::new, LuckyblocktaczModBlocks.LUCKY_BLOCK_TACZ.get()).build(null));
  }
  ```
- `src/main/java/net/mcreator/luckyblocktacz/block/entity/LuckyBlockEntity.java`（B）
  ```java
  public class LuckyBlockEntity extends BlockEntity {
      public LuckyBlockEntity(BlockPos pos, BlockState state) { super(LuckyBlockEntityTypes.LUCKY_BLOCK.get(), pos, state); }
  }
  ```
  （无 ticker、无 NBT：纯渲染用，`saveAdditional`/`load` 不必重写）
- `src/main/java/net/mcreator/luckyblocktacz/client/LuckyBlockRenderer.java`（B 骨架 / C 视觉）
  ```java
  public class LuckyBlockRenderer implements BlockEntityRenderer<LuckyBlockEntity> {
      private final ItemRenderer itemRenderer;
      public LuckyBlockRenderer(ItemRenderer itemRenderer) { this.itemRenderer = itemRenderer; }
      @Override public void render(LuckyBlockEntity be, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) { ... }
  }
  ```
  视觉：方块中心上方浮着一个**旋转 + 上下浮动**的幸运方块物品——`pose.translate(0.5, 1.15 + bob, 0.5)`、`pose.scale(s,s,s)`、绕 Y 轴按 `(ticks * spin) % 360` 旋转、bob 用 `net.minecraft.util.Mth.sin`，然后 `itemRenderer.renderStatic(stack, ItemDisplayContext.GROUND, light, overlay, pose, buffers, be.getLevel(), 0)`。**不写自定义 `RenderType`/手写几何**（零新贴图、零兼容风险，肉眼已明显区别于原版方块）。
- `src/main/java/net/mcreator/luckyblocktacz/client/ClientEvents.java`（B）
  ```java
  @Mod.EventBusSubscriber(modid = LuckyblocktaczMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
  public final class ClientEvents {
      @SubscribeEvent public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
          if (!LuckyBlockConfig.RENDER_ENABLED.get()) return;
          event.registerBlockEntityRenderer(LuckyBlockEntityTypes.LUCKY_BLOCK.get(), ctx -> new LuckyBlockRenderer(ctx.getItemRenderer()));
      }
  }
  ```

**修改**

- `block/LuckyBlockTACZBlock.java`：`implements EntityBlock`，加
  ```java
  @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new LuckyBlockEntity(pos, state); }
  ```
  不重写 `getTicker`（默认返回 null，无服务端 tick 开销）。
- `LuckyblocktaczMod.java`：构造器里 `LuckyBlockEntityTypes.REGISTRY.register(bus);`（放在 `LuckyblocktaczModBlocks.REGISTRY` 之后，保证 `builder.of(...)` 拿到已注册方块）+ 上面 §1 的 `registerConfig` 一行。若文件里有 `// Start of user code block ...` / `// End of user code block ...` 区域，代码写在该区域内。

**已核验 API（2026-11-24）**

- 1.20.1 方块实体不需要 `hasBlockEntity()`（那是 NeoForge 1.21+ 的 API，`Block` 上没有这个方法），必须实现 `EntityBlock`：`@Nullable BlockEntity newBlockEntity(BlockPos, BlockState)`、`@Nullable default <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level, BlockState, BlockEntityType<T>)`、`@Nullable default <T extends BlockEntity> GameEventListener getListener(ServerLevel, T)` → https://lexxie.dev/forge/1.20.1/net/minecraft/world/level/block/EntityBlock.html 与 https://docs.minecraftforge.net/en/1.20.1/blockentities/
- `BlockEntityType.Builder.of(BlockEntityType.BlockEntitySupplier<? extends T>, Block...)->Builder<T>`、`build(com.mojang.datafixers.types.Type<?>)->BlockEntityType<T>` → https://lexxie.dev/forge/1.20.1/net/minecraft/world/level/block/entity/BlockEntityType.Builder.html
- `ForgeRegistries.BLOCK_ENTITY_TYPES` = `public static final IForgeRegistry<BlockEntityType<?>>` → https://lexxie.dev/forge/1.20.1/net/minecraftforge/registries/ForgeRegistries.html
- `BlockEntityRenderer<T extends BlockEntity>`：唯一抽象方法 `void render(T, float partialTick, com.mojang.blaze3d.vertex.PoseStack, net.minecraft.client.renderer.MultiBufferSource, int combinedLight, int combinedOverlay)`；默认方法 `shouldRenderOffScreen(T)`、`getViewDistance()`、`shouldRender(T, Vec3)` → https://lexxie.dev/forge/1.20.1/net/minecraft/client/renderer/blockentity/BlockEntityRenderer.html
- `BlockEntityRendererProvider` 是函数式接口：`BlockEntityRenderer<T> create(BlockEntityRendererProvider.Context)`；`Context#getItemRenderer() -> net.minecraft.client.renderer.entity.ItemRenderer` → https://lexxie.dev/forge/1.20.1/net/minecraft/client/renderer/blockentity/BlockEntityRendererProvider.Context.html
- `EntityRenderersEvent.RegisterRenderers#registerBlockEntityRenderer(BlockEntityType<? extends T>, BlockEntityRendererProvider<T>)`，`IModBusEvent`，仅在逻辑客户端触发 → https://lexxie.dev/forge/1.20.1/net/minecraftforge/client/event/EntityRenderersEvent.RegisterRenderers.html
- `ItemRenderer#renderStatic(ItemStack, ItemDisplayContext, int combinedLight, int combinedOverlay, PoseStack, MultiBufferSource, @Nullable Level, int seed)`；`ItemDisplayContext` = `net.minecraft.world.item.ItemDisplayContext` → https://lexxie.dev/forge/1.20.1/net/minecraft/client/renderer/entity/ItemRenderer.html
- `BlockEntityRenderDispatcher` 在 1.20.1 **没有**公开 `register(...)`，注册只走 `EntityRenderersEvent.RegisterRenderers`（因此任务里提到的 `getBlockEntityRenderDispatcher().register(...)` 方案不可用，已改用正确 API）。

**设计决定**

- 渲染物用**物品模型**（`new ItemStack(LuckyblocktaczModBlocks.LUCKY_BLOCK_TACZ.get().asItem())`）而不是自定义 `RenderType`/`VertexConsumer` 手写几何：零新贴图、零 `RenderType` 兼容风险，同时肉眼上明显不是原版方块（悬浮 + 自转 + 浮动）。
- 渲染类只在 `Dist.CLIENT` 类簇中加载（`value = Dist.CLIENT` 的 `@Mod.EventBusSubscriber`），专用服务端不会加载 `LuckyBlockRenderer`，天然无“客户端类在服务端被加载”的崩溃风险；不要给渲染类加 `@OnlyIn`（不需要，也避免多一层混淆/工具链坑）。
- `ClientEvents` 里读 `RENDER_ENABLED.get()`：该事件只在客户端触发，config 已加载，安全。
- `RENDER_ENABLED=false` 时**不注册**渲染器（而不是渲染时返回），保证纯服务端/低配场景零开销。

**风险**

- `LuckyBlockTACZBlock.java` 与 `LuckyblocktaczMod.java` 由 MCreator 生成：若用户回到 MCreator 点 “Regenerate code”，这两处手改会丢。缓解：改动最小化（各 1–2 行），并在 README 记录需要手工恢复的两处；不要动 `elements/LuckyBlockTACZ.mod.json`（那是生成器输入，改了可能反而让生成器写出 `hasBlockEntity` 的错误结构）。
- 注册顺序：`LuckyBlockEntityTypes` 必须在 `LuckyblocktaczModBlocks.REGISTRY` 已 `register(bus)` 之后才 `register(bus)`，否则 `LUCKY_BLOCK_TACZ.get()` 会在 `RegisterEvent` 早期返回 null。
- 方块现在是 `EntityBlock`：旧存档里的原方块没有 BE，读取时会就地创建新 BE，无 NBT → 安全；但**不要**给 BE 加需要 NBT 的逻辑，否则旧存档首读会缺字段。

---

## 8. UNVERIFIED 清单（本阶段无 shell，无法 `javap`；D 必须在写代码前/构建失败时核对）

核验命令模板（`JAVA_HOME` = `C:\Program Files\Zulu\zulu-17`，jar 已存在于 `build/moddev/artifacts/forge-1.20.1-47.4.13-merged.jar`）：

```bat
"C:\Program Files\Zulu\zulu-17\bin\javap.exe" -p -cp "D:\MCreatorWorkspaces\luckyblocktacz\build\moddev\artifacts\forge-1.20.1-47.4.13-merged.jar" <FQCN>
```

| # | 项 | 需要的精确签名 | 核验方式 |
| --- | --- | --- | --- |
| 1 | 玩家列表 | `MinecraftServer#getPlayerList() -> net.minecraft.server.players.PlayerList`，`PlayerList#getPlayers() -> List<ServerPlayer>` | javap 两个类 |
| 2 | 播音 | `net.minecraft.world.level.Level#playSound(net.minecraft.world.entity.player.Player, net.minecraft.core.BlockPos, net.minecraft.sounds.SoundEvent, net.minecraft.sounds.SoundSource, float, float)` | javap `net.minecraft.world.level.Level` |
| 3 | 音效常量 | `net.minecraft.sounds.SoundEvents#PLAYER_LEVELUP`（`SoundEvent` 静态字段） | javap `net.minecraft.sounds.SoundEvents` |
| 4 | 服务端停止事件 | `net.minecraftforge.event.server.ServerStoppingEvent`（FORGE bus；无法确认则退化为 `ServerStoppedEvent` 或干脆只在 tick 里惰性清理） | javap 该类是否存在 |
| 5 | 玩家所属服务端/世界 | `net.minecraft.world.entity.Entity#getServer() -> @Nullable MinecraftServer`、`ServerPlayer#serverLevel() -> ServerLevel` | javap `Entity`/`ServerPlayer` |
| 6 | config spec 访问 | `net.minecraftforge.fml.config.ModConfig#getSpec() -> ForgeConfigSpec` | javap `ModConfig` |
| 7 | config 注册 | `net.minecraftforge.fml.ModLoadingContext#registerConfig(net.minecraftforge.fml.config.ModConfig.Type, ForgeConfigSpec, String)` | javap `ModLoadingContext`（两参重载亦可） |
| 8 | BE 持久化 | `net.minecraft.world.level.block.entity.BlockEntity#saveAdditional(net.minecraft.nbt.CompoundTag)`、`#load(net.minecraft.nbt.CompoundTag)`（本计划不重写，仅备查） | javap `BlockEntity` |
| 9 | 配置事件类名 | `net.minecraftforge.fml.event.config.ModConfigEvent$Loading` | javap `ModConfigEvent$Loading` |
| 10 | tick 事件 | `net.minecraftforge.event.TickEvent.ServerTickEvent` + `Phase.END`（现有代码已用，可信） | 现有代码即证据 |

任何一项 javap 结果与上表不符：**以 javap 为准**，就地改签名并在 PLAN.md 追加一行修正记录，不要发明 API。

---

## 9. 文件归属表（B = 骨架，C = 内容，D = 审查/构建）

| 文件 | 归属 | 说明 |
| --- | --- | --- |
| `config/LuckyBlockConfig.java` | B（骨架+SPEC 结构）/ C（默认值、注释性 `comment()` 文案、校验） | 新 |
| `loot/Rarity.java` | B | 新 |
| `jackpot/JackpotTracker.java` | B（签名 + 事件壳）/ C（追踪与奖励算法） | 新 |
| `advancement/LuckyAdvancements.java` | B | 新 |
| `init/LuckyBlockEntityTypes.java` | B | 新 |
| `block/entity/LuckyBlockEntity.java` | B | 新 |
| `client/LuckyBlockRenderer.java` | B（类壳）/ C（视觉实现） | 新 |
| `client/ClientEvents.java` | B | 新 |
| `command/LuckyBlockReloadCommand.java` | B | 新 |
| `LuckyBlockConfigEvents.java` | B | 新 |
| `data/luckyblocktacz/advancements/{root,first_lucky_block,armed,fully_armed,jackpot}.json` | C | 新 |
| `assets/luckyblocktacz/lang/en_us.json` / `zh_cn.json` | C | 改（各 +10 key） |
| `LuckyBlockLoot.java` | C | 改：`LootSet.key/kind`、内部 `Snapshot` 类、`rebuildCache()`、私有 `classify`/`pick`、重写 `dropRandomGunAndAmmo`、新增公开 `spawnSet`/`spawnJackpot`。**`LOOT_TABLE.add(...)` 调用行一个字不能改** |
| `procedures/LuckyBlockDropProcedure.java` | B（传 player 的最小改动）/ C（jackpot + advancement 挂钩） | 改 |
| `block/LuckyBlockTACZBlock.java` | B | 改：`implements EntityBlock` + `newBlockEntity` |
| `LuckyblocktaczMod.java` | B | 改：`LuckyBlockEntityTypes.REGISTRY.register(bus)` + `registerConfig(...)` 各一行 |
| `README.md` | C | 改：config 键、`/lbtacz reload`、worldgen 走数据包说明 |
| `build.gradle` / `gradle.properties` / `gradlew.bat` / `elements/` / `guns/` / `META-INF/mods.toml` | — | **不改** |
| `PLAN.md` | A | 本文件 |

---

## 10. 实施顺序（依赖关系）

1. **配置（§1）** — 其余 5 个特性的开关与数值都从这里读；先落地 `LuckyBlockConfig` + `registerConfig`，保证 `build` 绿。
2. **稀有度加权 + 掉落分级（§2+§3）一起做** — 两者都重写 `dropRandomGunAndAmmo`；`LootSet.key/kind` 字段必须先加（否则 `validateLootIds` 与分类器都没法对齐）。做完这里跑一次 `build` 验证 `validateLootIds: OK` 且 240 条语句未被破坏。
3. **大奖（§5）** — 依赖步骤 2（`spawnJackpot` 复用 tier 权重表与 `spawnItem`）；给 `LuckyBlockDropProcedure` 加 `JackpotTracker.onLuckyBlockBroken(...)` 挂钩。
4. **进度（§4）** — 依赖步骤 2（掉落路径能判定抽中 set 的 `kind`）与步骤 3（`JackpotTracker` 触发点才能发 `jackpot`）；5 个 JSON + lang 键 + `LuckyAdvancements` 四个挂钩点一起收尾。
5. **热重载（§6）** — 依赖步骤 1（`SPEC` 引用）与步骤 2（`rebuildCache`）；`LuckyBlockConfigEvents` 与命令只是薄壳，最后接。
6. **方块实体 + 渲染（§7）** — 与 1–5 零耦合，放最后，因为它动的是方块类与 mod 主类，出问题最容易污染整个构建；做完单独跑一次 `build` + `runClient` 目视。

---

## 11. 构建 / 验证步骤（D 执行）

1. **编译**
   `mc_gradle` → `projectDir = D:\MCreatorWorkspaces\luckyblocktacz`，`task = build`，`timeoutMs = 900000`（首次会下载/反编译，`gradle.properties` 里 `-Xmx1G` 可能偏紧；若 OOM 由 host 决定是否调大，不要私改 wrapper）。
   通过标准：`BUILD SUCCESSFUL`，产物 `build/libs/LuckyBlockTACZ-1.0.4.jar`。
2. **loot id 校验**
   `build` 会经由 `check` 跑 `validateLootIds`。日志里必须是 `validateLootIds: OK (guns=70, attachments=129, consumables=10)`（改动前基线实测值；这三个数字来自 `tools/reference-ids.json` 的总量，不是调用点计数）。若报 `validateLootIds failed:`，说明有 `LOOT_TABLE.add(...)` 调用行被改形或 ID 被改 → 逐条对照 `tools/reference-ids.json`。
   也可单独跑：`mc_gradle task=check`。**禁止**用 `-PskipLootIdValidation=true` 掩盖失败。
3. **注释零容忍检查**（对 B/C 新写/改写的 Java）
   `grep` 新文件：`^\s*//`、`/\*`、`^\s*\*` 必须 0 命中（字符串字面量里的 `//` 不算）。MCreator 既有注释不算违规。
4. **元数据/资源完整性**
   解开 jar 确认存在：`data/luckyblocktacz/advancements/{root,first_lucky_block,armed,fully_armed,jackpot}.json`、`assets/luckyblocktacz/lang/*.json`、`META-INF/mods.toml`。用 `gradle` 的 `jar` 任务输出或 `jar tf build/libs/*.jar`。
5. **运行期冒烟（可选但建议）**
   `mc_gradle task=runClient`（需要 TACZ/lrtactical 依赖时按现有 `run/` 目录做法）：
   - 放置并破坏幸运方块 → 掉落出现，无 `NullPointerException`；
   - 进度界面出现 `luckyblocktacz:first_lucky_block`（以及其父节点 `luckyblocktacz:root`）；
   - 连续在 16 格内 10 秒内破坏 5 个 → 聊天栏出现大奖播报 + 音效 + 多件物品；
   - 改 `config/luckyblocktacz-common.toml` 的 `tier1_weights` 保存 → 日志无异常，掉落概率显著变化（验证 `ModConfigEvent.Reloading` 通道）；
   - `/lbtacz reload` → 提示 `LuckyBlockTACZ loot cache rebuilt`（op 等级）；
   - 悬浮旋转物品可见（`[rendering] render_enabled = false` 后消失）。
6. **服务端专用冒烟**
   `mc_gradle task=runServer`（或实际服务端）：确认无客户端类被加载（`LuckyBlockRenderer`/`ItemRenderer` 不在服务端栈里），破坏幸运方块正常掉落、大奖播报正常。这是 §7 最主要的“专服安全”验证点。
7. **回归**
   原 `/luckyblocktacz` 命令仍可执行；箱子 GLM（`lucky_block_in_chests.json`）仍生效；`mods.toml` 未变更。

---

## 12. 风险汇总

| 风险 | 影响 | 缓解 |
| --- | --- | --- |
| MCreator 重新生成覆盖 `LuckyblocktaczMod.java` / `LuckyBlockTACZBlock.java` / `LuckyBlockDropProcedure.java` | 手改丢失 | 改动最小化（各 1–3 行）、README 记录、不碰 `elements/*.mod.json` |
| `validateLootIds` 正则极端脆弱（固定语句形状） | 校验静默失效或误报 | 只改工厂方法体与 `LootSet` 字段；调用行逐字节保留；`build` 即校验 |
| `ConfigValue#get()` 在 config 未加载时抛异常 | 类初始化崩溃 | 所有读取集中在 `rebuildCache()`，`try/catch IllegalStateException` 回落默认值 |
| `ModConfigEvent.Reloading` 可能非主线程 | 数据竞争 / 半初始化快照 | `synchronized rebuildCache()` + `volatile` 快照发布，快照不可变 |
| Forge 文件 watcher 行为 UNVERIFIED | 编辑 toml 后不自动生效 | `/lbtacz reload` 兜底 + README 说明 |
| BE 注册顺序晚于方块使用 | `LUCKY_BLOCK_TACZ.get()` 为 null → `BlockEntityType.Builder.of` NPE | 模块注册顺序固定：blocks → BE types |
| `gradle.properties` 只有 `-Xmx1G` | moddev legacyforge 首次构建 OOM | 交给 host 决定是否调大，D 不擅改 |
| 大奖一次生成大量实体 | 瞬时卡顿 | `reward_sets` 上限 16，默认 6 |
| 依赖 TACZ 版本 NBT 结构（`GunId`/`AmmoId`/`AttachmentId`） | 上游改 NBT 键则物品为空壳 | 不改现有 NBT 字符串，风险与当前版本一致 |
| 本次无 shell，§8 十项未 `javap` | 个别签名写错 → 编译失败 | D 先跑 §8 的 javap 清单，再动手；编译错误按 javap 结果修正 |
