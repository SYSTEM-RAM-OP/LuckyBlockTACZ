package net.mcreator.luckyblocktacz;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mojang.serialization.MapCodec;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import net.mcreator.luckyblocktacz.config.LuckyBlockConfig;
import net.mcreator.luckyblocktacz.init.LuckyBlockEntityTypes;
import net.mcreator.luckyblocktacz.init.LuckyblocktaczModBlocks;
import net.mcreator.luckyblocktacz.init.LuckyblocktaczModItems;
import net.mcreator.luckyblocktacz.init.LuckyblocktaczModTabs;
import net.mcreator.luckyblocktacz.loot.AddItemLootModifier;

@Mod(LuckyblocktaczMod.MODID)
public class LuckyblocktaczMod {
	public static final Logger LOGGER = LogManager.getLogger(LuckyblocktaczMod.class);
	public static final String MODID = "luckyblocktacz";
	public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLM = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

	static {
		GLM.register("add_item", () -> AddItemLootModifier.CODEC);
	}

	public LuckyblocktaczMod(IEventBus modEventBus, ModContainer modContainer) {
		modContainer.registerConfig(ModConfig.Type.COMMON, LuckyBlockConfig.SPEC);
		LuckyblocktaczModBlocks.REGISTRY.register(modEventBus);
		LuckyblocktaczModItems.REGISTRY.register(modEventBus);
		LuckyblocktaczModTabs.REGISTRY.register(modEventBus);
		GLM.register(modEventBus);
		LuckyBlockEntityTypes.REGISTRY.register(modEventBus);
		NeoForge.EVENT_BUS.register(this);
	}
}
