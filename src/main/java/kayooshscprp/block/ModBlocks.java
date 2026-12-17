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
    //Стена для первого сектора
    public static final Block SECTOR1_WALL = registerBlock("sector1_wall",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    public static final Block SECTOR1_WALL_BOTTOM = registerBlock("sector1_wall_bottom",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    public static final Block SECTOR1_FLOOR_TILE = registerBlock("sector1_floor_tile",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE).strength(3.0f, 6.0f).requiresTool()));

    public static final Block FACTILITY_LAMP = registerBlock("factility_lamp",
            new Block(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, SCPRPKayooshSMod.id(name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, SCPRPKayooshSMod.id(name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks(){
        SCPRPKayooshSMod.LOGGER.info("Registering mod blocks for " + SCPRPKayooshSMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(SECTOR1_WALL);
            entries.add(SECTOR1_WALL_BOTTOM);
            entries.add(SECTOR1_FLOOR_TILE);
            entries.add(FACTILITY_LAMP);
        });
    }
}
