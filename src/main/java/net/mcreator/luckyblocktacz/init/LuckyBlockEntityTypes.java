package net.mcreator.luckyblocktacz.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.mcreator.luckyblocktacz.block.entity.LuckyBlockEntity;
import net.mcreator.luckyblocktacz.LuckyblocktaczMod;

public class LuckyBlockEntityTypes {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, LuckyblocktaczMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LuckyBlockEntity>> LUCKY_BLOCK = REGISTRY.register("lucky_block_tacz",
			() -> BlockEntityType.Builder.of(LuckyBlockEntity::new, LuckyblocktaczModBlocks.LUCKY_BLOCK_TACZ.get()).build(null));
}
