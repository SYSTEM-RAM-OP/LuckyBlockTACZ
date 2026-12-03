package net.mcreator.luckyblocktacz.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;

import net.mcreator.luckyblocktacz.block.LuckyBlockTACZBlock;
import net.mcreator.luckyblocktacz.LuckyblocktaczMod;

public class LuckyblocktaczModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, LuckyblocktaczMod.MODID);
	public static final DeferredHolder<Block, Block> LUCKY_BLOCK_TACZ;

	static {
		LUCKY_BLOCK_TACZ = REGISTRY.register("lucky_block_tacz", LuckyBlockTACZBlock::new);
	}
}
