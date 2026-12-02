package net.mcreator.luckyblocktacz.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.luckyblocktacz.LuckyBlockLoot;
import net.mcreator.luckyblocktacz.loot.Rarity;

public final class LuckyBlockApi {
	public static final String MODID = "luckyblocktacz";

	@FunctionalInterface
	public interface CommandExtension {
		void extend(LiteralArgumentBuilder<CommandSourceStack> root, CommandBuildContext buildContext);
	}

	private static final List<Extension> EXTENSIONS = new CopyOnWriteArrayList<>();

	public static void registerCommandExtension(String ownerModId, CommandExtension extension) {
		if (ownerModId == null || ownerModId.trim().isEmpty())
			throw new IllegalArgumentException("ownerModId must not be empty");
		if (extension == null)
			throw new IllegalArgumentException("extension must not be null");
		String owner = ownerModId.trim();
		for (Extension existing : EXTENSIONS) {
			if (existing.owner.equals(owner))
				throw new IllegalStateException("a command extension is already registered for " + owner);
		}
		EXTENSIONS.add(new Extension(owner, extension));
	}

	public static List<String> commandExtensionOwners() {
		List<String> owners = new ArrayList<>(EXTENSIONS.size());
		for (Extension extension : EXTENSIONS)
			owners.add(extension.owner);
		return Collections.unmodifiableList(owners);
	}

	public static int commandExtensionCount() {
		return EXTENSIONS.size();
	}

	public static int lootSetCount() {
		return LuckyBlockLoot.cachedSetCount();
	}

	public static Map<Rarity, Integer> lootRarityDistribution() {
		return LuckyBlockLoot.rarityDistribution();
	}

	public static void reloadLoot() {
		LuckyBlockLoot.rebuildCache();
	}

	public static void giveRandomDrops(ServerPlayer player, int sets) {
		LuckyBlockLoot.giveTo(player, sets);
	}

	public static void applyExtensions(LiteralArgumentBuilder<CommandSourceStack> root, CommandBuildContext buildContext) {
		for (Extension extension : EXTENSIONS) {
			try {
				extension.extension.extend(root, buildContext);
			} catch (RuntimeException error) {
				throw new IllegalStateException("command extension from " + extension.owner + " failed to register", error);
			}
		}
	}

	private static final class Extension {
		final String owner;
		final CommandExtension extension;

		Extension(String owner, CommandExtension extension) {
			this.owner = owner;
			this.extension = extension;
		}
	}

	private LuckyBlockApi() {
	}
}
