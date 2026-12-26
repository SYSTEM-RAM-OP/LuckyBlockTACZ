# LuckyBlockTACZ — NeoForge 1.21.1

A Lucky Block add-on for [Timeless and Classics Zero (TACZ)](https://modrinth.com/mod/timeless-and-classics-zero).
Break the block and it drops a random TACZ firearm together with its **perfectly matched ammo**, plus
optional attachments, lrtactical consumables and delta_wt melee weapons.

This is the native NeoForge 1.21.1 build, not a wrapper around the Forge 1.20.1 jar.

## Requirements

| Component | Version |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x (built against 21.1.249) |
| Java | 21 |
| TACZ | `tacz-neoforge-1.21.1-1.2.0-hotfix` or newer (required) |
| lrtactical | optional — adds consumables, throwables, flash shield |
| delta_wt (DeltaForce Melee Pack) | optional — adds 11 melee weapons |
| VPB (Vic's Point Blank) | optional — adds 117 VPB loot entries (61 guns, each paired with its matching ammo, plus 50 attachments, 2 blocks, 4 misc) |

Optional mods are detected at runtime; their entries are silently skipped when the mod is absent,
so you never get an empty or broken item.

## VPB Compatibility / VPB 兼容

When **[VPB] Vic's Point Blank** (`pointblank`) is installed, the loot pool is automatically extended with VPB content: **61 firearms, 50 attachments, 2 blocks (printer / workstation) and 4 misc items**. No LuckyBlockVPB needed — if VPB is absent these entries are skipped and the loot pool stays unchanged (TACZ-only). Each VPB gun drops together with its **matching VPB ammo**.

> **Important: install either LuckyBlockTACZ or Lucky Block VPB, not both.** They are separate Lucky Block mods for TACZ and VPB.

安装 **[VPB] Vic's Point Blank**（`pointblank`）后，掉落池会自动并入 VPB 的内容：**61 把枪械、50 种配件、2 个方块（printer / workstation）与 4 种杂物**，无需安装 Lucky Block VPB。未安装 VPB 时这些条目自动跳过，掉落池保持原样（仅 TACZ）。每把 VPB 枪械掉落时都会**同时附带其对应的 VPB 弹药**。

> **重要：LuckyBlockTACZ 与 Lucky Block VPB 二选一，不要同时安装。** 两者分别是 TACZ 与 VPB 的独立幸运方块。

## Build

```sh
gradlew.bat build        # Windows
./gradlew build          # Linux / macOS
```

Output: `build/libs/luckyblocktacz-1.0.5.jar`. Drop it into `mods/` next to TACZ.

`runClient` / `runServer` / `runData` are available. `runClient` will **not** work with TACZ installed
because TACZ ships its own mixins that conflict with the dev environment — always test in a real
NeoForge 1.21.1 client.

## What the block does

* 70 TACZ guns, each paired with the correct ammo, so a drop is always usable.
* 5 rarity tiers (COMMON / UNCOMMON / RARE / EPIC / LEGENDARY) across 4 drop tiers, combined by
  two-layer weighted rolls — see `[tiers]` and `[rarity]` in the config.
* Multi-block jackpot: breaking several lucky blocks close together in a short window triggers a
  bonus drop, a server-wide message and a level-up sound.
* 5 advancements: root, first gun, first epic, jackpot, collector (100 blocks).
* Low-chance injection into 24 vanilla chest loot tables via a global loot modifier.
* Surface shrine structure with a chest, generated in the overworld.
* Block entity renderer that shows a spinning, bobbing lucky block item above the block.

## Commands

`/lbtacz` requires permission level 2 except for `info`.

| Command | Description |
| --- | --- |
| `/lbtacz info` | mod version, loot set count, registered command extensions |
| `/lbtacz stats` | rarity distribution of the current loot cache |
| `/lbtacz list [rarity]` | list loot set keys, optionally filtered by rarity |
| `/lbtacz give <targets> [sets]` | give `sets` (1–64) random drops to players |
| `/lbtacz reload` | rebuild the loot cache after editing the config |

## Config

`config/luckyblocktacz-common.toml`, reloaded on `/lbtacz reload` or on config reload:

* `[general]` — `drop_enabled`, `drop_sets_per_break`, `drop_chances`, `scatter_radius`, `vanilla_items_enabled`, `vanilla_weight`, `cross_mod_weight`
* `[tiers]` — `tier_chances` (4 weights), `tier_weights` (4 × 5 rarity weights)
* `[rarity]` — per-rarity overrides
* `[jackpot]` — `enabled`, `min_blocks`, `radius`, `window_seconds`, `reward_sets`
* `[advancements]` — `enabled`, `collector_target`
* `[rendering]` — `enabled`, `spin_speed`, `bob_height`, `scale`

`cross_mod_weight`（默认 3，范围 0~16，0=禁用）控制 VPB 交叉条目在各自稀有度桶内的抽取权重。装了 VPB 时，VPB 枪械组合掉率约从 3.9% 提升到 ≈7%；设为 0 则退化为等概率。 / `cross_mod_weight` (default 3, range 0~16, 0=off) controls the pick weight of VPB cross-mod entries inside each rarity bucket. With VPB installed, the VPB gun combo drop rate rises from ≈3.9% to ≈7%; set to 0 to fall back to uniform.

## API for other mods

Add LuckyBlockTACZ as a `compileOnly` / `implementation` dependency and register a command extension
from your mod constructor. The extension runs inside `/lbtacz`, so your subcommands appear under it.

```java
LuckyBlockApi.registerCommandExtension("yourmodid", (root, buildContext) -> {
    root.then(Commands.literal("yourcommand")
        .executes(ctx -> {
            ServerPlayer player = ctx.getSource().getPlayerOrException();
            LuckyBlockApi.giveRandomDrops(player, 3);
            return 1;
        }));
});
```

Register exactly once per owner id — a second registration for the same owner throws
`IllegalStateException`, which surfaces immediately instead of silently overwriting.

Other public entry points in `net.mcreator.luckyblocktacz.api.LuckyBlockApi`:

| Method | Purpose |
| --- | --- |
| `registerCommandExtension(String owner, CommandExtension ext)` | add subcommands under `/lbtacz` |
| `commandExtensionOwners()` / `commandExtensionCount()` | inspect what is registered |
| `lootSetCount()` | number of loaded loot sets |
| `lootRarityDistribution()` | `Map<Rarity, Integer>` of the current cache |
| `reloadLoot()` | rebuild the loot cache |
| `giveRandomDrops(ServerPlayer, int sets)` | hand random drops to a player |

## 1.21 data layout notes

NeoForge 1.21 singularises data directories, so this build uses `data/<ns>/advancement`,
`loot_table`, `recipe`, `structure`, and `data/neoforge/loot_modifiers/global_loot_modifiers.json`.
The loot condition namespace is `neoforge:loot_table_id` (it was `forge:loot_table_id` on 1.20.1),
and TACZ item data lives in `DataComponents.CUSTOM_DATA` with the same NBT keys as before.

## License

MIT + NO CLAUDE License (MITNC-1.0) (SPDX: `LicenseRef-MITNC-1.0`).

Copyright © 2026 The Shop

See [LICENSE](LICENSE) for the full text.
