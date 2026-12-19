package kayooshscprp;

import kayooshscprp.item.ModItemGroups;
import net.fabricmc.api.ModInitializer;

import kayooshscprp.block.ModBlocks;
import kayooshscprp.item.ModItemGroups;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SCPRPKayooshSMod implements ModInitializer {
	public static final String MOD_ID = "scprp-kayooshs-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();

		LOGGER.info("Hello Fabric world!");
	}



	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
