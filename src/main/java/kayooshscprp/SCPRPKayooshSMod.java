package kayooshscprp;

import kayooshscprp.item.ModItemGroups;
import kayooshscprp.sound.ModSounds;
import net.fabricmc.api.ModInitializer;

import kayooshscprp.block.ModBlocks;
import kayooshscprp.item.ModItemGroups;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameMode;

public class SCPRPKayooshSMod implements ModInitializer {
	public static final String MOD_ID = "scprp-kayooshs-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Initialize creative tab and blocks
		ModItemGroups.registerItemGroups();
		ModBlocks.registerModBlocks();
		ModSounds.registerSounds();

		// Handle player spawn and join message
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayerEntity player = handler.getPlayer();

			if (player.interactionManager.getGameMode() == GameMode.SURVIVAL) {
				ServerWorld world = player.getServerWorld();
				BlockPos spawn = world.getSpawnPos();

				// Teleport exactly on top of spawn block
				player.teleport(world, spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, world.getSpawnAngle(), 0.0f);

				// Actionbar prompt
				player.sendMessage(Text.literal("§eНажми §6[E]§e, чтобы открыть меню"), true);
			}
		});

		LOGGER.info("Hello Fabric world!");
	}



	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
