/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.luckyblocktacz.init;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.npc.VillagerProfession;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.GAME)
public class LuckyblocktaczModTrades {
	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.TOOLSMITH) {
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 32), new ItemStack(LuckyblocktaczModBlocks.LUCKY_BLOCK_TACZ.get(), 1), 4, 5, 0.05f));
		}
	}
}