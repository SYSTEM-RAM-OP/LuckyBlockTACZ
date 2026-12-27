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

Optional mods are detected at runtime; their entries are silently skipped when the mod is absent,
so you never get an empty or broken item.

## Compatibility & Coexistence / 兼容与共存

This mod **only manages the vanilla + TACZ loot pool** (TACZ guns with matching ammo, TACZ attachments, lrtactical gear, delta_wt melee skins, vanilla items and the lucky block). VPB items are not mixed into it.

* **Coexists with Lucky Block VPB**: the two mods **can be installed together**, each managing its own loot pool — LuckyBlockTACZ only drops vanilla + TACZ content, [Lucky Block VPB](https://github.com/SYSTEM-RAM-OP/LuckyBlockVPB) only drops vanilla + VPB content. No cross entries, no duplicate drops.
* **Shared creative tab**: there is one lucky block tab (`luckyblocktacz:lucky_block_tacz_tab`, created by this mod). When Lucky Block VPB is also installed it does not create a second tab; it appends its lucky block to this shared tab instead.
* **Different dependencies**: this mod requires TACZ; Lucky Block VPB requires VPB. Install whichever set of drops you actually own.

本模组**只负责原版 + TACZ 的掉落池**（TACZ 枪械与对应弹药、TACZ 配件、lrtactical 战术装备、delta_wt 近战刀皮、原版物品与幸运方块），不并入 VPB 物品。

* **与 Lucky Block VPB 共存**：两个模组**可以同时安装**，各管各的掉落池——LuckyBlockTACZ 只掉原版 + TACZ 内容，[Lucky Block VPB](https://github.com/SYSTEM-RAM-OP/LuckyBlockVPB) 只掉原版 + VPB 内容，互不交叉、不会重复掉落。
* **共享标签页**：创造模式物品栏只有一个幸运方块标签页（`luckyblocktacz:lucky_block_tacz_tab`，由本模组创建）。同时安装 Lucky Block VPB 时，它不会另建标签页，而是把它的幸运方块挂到这个共享标签页里。
* **依赖不同**：本模组前置为 TACZ，Lucky Block VPB 前置为 VPB；只需要装你实际拥有的那套掉落池对应的模组即可。

## Build

```sh
gradlew.bat build        # Windows
./gradlew build          # Linux / macOS
```

Output: `build/libs/luckyblocktacz-1.0.10.jar`. Drop it into `mods/` next to TACZ.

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

* `[general]` — `drop_enabled`, `drop_sets_per_break`, `drop_chances`, `scatter_radius`, `vanilla_items_enabled`, `vanilla_weight`
* `[tiers]` — `tier_chances` (4 weights), `tier_weights` (4 × 5 rarity weights)
* `[rarity]` — per-rarity overrides
* `[jackpot]` — `enabled`, `min_blocks`, `radius`, `window_seconds`, `reward_sets`
* `[advancements]` — `enabled`, `collector_target`
* `[rendering]` — `enabled`, `spin_speed`, `bob_height`, `scale`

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
