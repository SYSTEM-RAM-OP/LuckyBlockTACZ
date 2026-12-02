package net.mcreator.luckyblocktacz.command;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

import net.mcreator.luckyblocktacz.LuckyBlockLoot;
import net.mcreator.luckyblocktacz.LuckyblocktaczMod;
import net.mcreator.luckyblocktacz.api.LuckyBlockApi;
import net.mcreator.luckyblocktacz.loot.Rarity;

@Mod.EventBusSubscriber(modid = LuckyblocktaczMod.MODID)
public final class LuckyBlockCommand {

	@SubscribeEvent
	public static void register(RegisterCommandsEvent event) {
		LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal("lbtacz");
		root.executes(context -> info(context.getSource()));
		root.then(Commands.literal("info").executes(context -> info(context.getSource())));
		root.then(Commands.literal("reload").requires(source -> source.hasPermission(2)).executes(context -> reload(context.getSource())));
		root.then(Commands.literal("stats").requires(source -> source.hasPermission(2)).executes(context -> stats(context.getSource())));
		root.then(Commands.literal("give").requires(source -> source.hasPermission(2))
				.then(Commands.argument("targets", EntityArgument.players())
						.executes(context -> give(context, 1))
						.then(Commands.argument("sets", IntegerArgumentType.integer(1, 64))
								.executes(context -> give(context, IntegerArgumentType.getInteger(context, "sets"))))));
		root.then(Commands.literal("list").requires(source -> source.hasPermission(2))
				.executes(context -> list(context.getSource(), null))
				.then(Commands.argument("rarity", StringArgumentType.word())
						.executes(context -> list(context.getSource(), StringArgumentType.getString(context, "rarity")))));
		LuckyBlockApi.applyExtensions(root, event.getBuildContext());
		event.getDispatcher().register(root);
	}

	private static int info(CommandSourceStack source) {
		String version = ModList.get().getModContainerById(LuckyblocktaczMod.MODID)
				.map(container -> container.getModInfo().getVersion().toString())
				.orElse("unknown");
		source.sendSuccess(() -> Component.literal("LuckyBlockTACZ " + version + " | loot sets: " + LuckyBlockLoot.cachedSetCount()), false);
		List<String> owners = LuckyBlockApi.commandExtensionOwners();
		if (owners.isEmpty()) {
			source.sendSuccess(() -> Component.literal("Command extensions: none"), false);
		} else {
			source.sendSuccess(() -> Component.literal("Command extensions: " + String.join(", ", owners)), false);
		}
		return 1;
	}

	private static int reload(CommandSourceStack source) {
		LuckyBlockLoot.rebuildCache();
		int sets = LuckyBlockLoot.cachedSetCount();
		source.sendSuccess(() -> Component.literal("LuckyBlockTACZ loot cache rebuilt (" + sets + " sets)"), true);
		return sets;
	}

	private static int stats(CommandSourceStack source) {
		Map<Rarity, Integer> distribution = LuckyBlockLoot.rarityDistribution();
		int total = 0;
		for (int count : distribution.values())
			total += count;
		int sum = total;
		source.sendSuccess(() -> Component.literal("LuckyBlockTACZ loot sets: " + sum), false);
		for (Rarity rarity : Rarity.ORDERED) {
			int count = distribution.getOrDefault(rarity, 0);
			double share = sum > 0 ? (count * 100.0D / sum) : 0.0D;
			String line = String.format(Locale.ROOT, "  %s: %d (%.2f%%)", rarity.name(), count, share);
			source.sendSuccess(() -> Component.literal(line), false);
		}
		return total;
	}

	private static int give(CommandContext<CommandSourceStack> context, int sets) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
		Collection<ServerPlayer> targets = EntityArgument.getPlayers(context, "targets");
		for (ServerPlayer player : targets)
			LuckyBlockLoot.giveTo(player, sets);
		int count = targets.size();
		context.getSource().sendSuccess(() -> Component.literal("Gave " + count + " player(s) " + sets + " random lucky drop set(s)"), true);
		return count;
	}

	private static int list(CommandSourceStack source, String rarityName) {
		Rarity filter = null;
		if (rarityName != null) {
			try {
				filter = Rarity.valueOf(rarityName.toUpperCase(Locale.ROOT));
			} catch (IllegalArgumentException error) {
				source.sendFailure(Component.literal("Unknown rarity: " + rarityName));
				return 0;
			}
		}
		List<String> keys = LuckyBlockLoot.keys(filter);
		source.sendSuccess(() -> Component.literal("Loot set keys: " + keys.size()), false);
		int limit = Math.min(keys.size(), 60);
		for (int i = 0; i < limit; i++) {
			String key = keys.get(i);
			source.sendSuccess(() -> Component.literal("  " + key), false);
		}
		if (keys.size() > limit) {
			int remaining = keys.size() - limit;
			source.sendSuccess(() -> Component.literal("  ... and " + remaining + " more"), false);
		}
		return keys.size();
	}

	private LuckyBlockCommand() {
	}
}
