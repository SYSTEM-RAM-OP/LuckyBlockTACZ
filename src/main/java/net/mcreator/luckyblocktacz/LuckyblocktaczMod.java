package net.mcreator.luckyblocktacz;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;

import net.mcreator.luckyblocktacz.init.LuckyblocktaczModTabs;
import net.mcreator.luckyblocktacz.init.LuckyblocktaczModItems;
import net.mcreator.luckyblocktacz.init.LuckyblocktaczModBlocks;
import net.mcreator.luckyblocktacz.loot.AddItemLootModifier;

import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod("luckyblocktacz")
public class LuckyblocktaczMod {
	public static final Logger LOGGER = LogManager.getLogger(LuckyblocktaczMod.class);
	public static final String MODID = "luckyblocktacz";
	public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLM = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

	static {
		GLM.register("add_item", () -> AddItemLootModifier.CODEC);
	}

	public LuckyblocktaczMod(FMLJavaModLoadingContext context) {
		// Start of user code block mod constructor
		net.minecraftforge.fml.ModLoadingContext.get().registerConfig(net.minecraftforge.fml.config.ModConfig.Type.COMMON, net.mcreator.luckyblocktacz.config.LuckyBlockConfig.SPEC, "luckyblocktacz-common.toml");
		// End of user code block mod constructor
		IEventBus bus = context.getModEventBus();
		LuckyblocktaczModBlocks.REGISTRY.register(bus);
		LuckyblocktaczModItems.REGISTRY.register(bus);
		LuckyblocktaczModTabs.REGISTRY.register(bus);
		GLM.register(bus);
		net.mcreator.luckyblocktacz.init.LuckyBlockEntityTypes.REGISTRY.register(bus);
		// Start of user code block mod init
		// End of user code block mod init
	}

	// Start of user code block mod methods
	// End of user code block mod methods
}