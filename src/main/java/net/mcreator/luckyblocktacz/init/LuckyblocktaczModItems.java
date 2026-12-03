package net.mcreator.luckyblocktacz.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import net.mcreator.luckyblocktacz.LuckyblocktaczMod;

public class LuckyblocktaczModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, LuckyblocktaczMod.MODID);
	public static final DeferredHolder<Item, Item> LUCKY_BLOCK_TACZ;

	static {
		LUCKY_BLOCK_TACZ = REGISTRY.register("lucky_block_tacz", () -> new BlockItem(LuckyblocktaczModBlocks.LUCKY_BLOCK_TACZ.get(), new Item.Properties().fireResistant()));
	}
}
