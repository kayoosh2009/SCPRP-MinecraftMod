package kayooshscprp.block;

import kayooshscprp.SCPRPKayooshSMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBlocks {
    // Solid reinforced containment wall block
    public static final Block CONTAINMENT_BLOCK = registerBlock("containment_block",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, SCPRPKayooshSMod.id(name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, SCPRPKayooshSMod.id(name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        SCPRPKayooshSMod.LOGGER.info("Registering SCP containment blocks for " + SCPRPKayooshSMod.MOD_ID);

        // Put our new block into Building Blocks tab
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(CONTAINMENT_BLOCK);
        });
    }
}