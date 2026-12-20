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
    //Блоки
    public static final Block SECTOR1_WALL = registerBlock("sector1_wall",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    public static final Block SECTOR1_WALL_BOTTOM = registerBlock("sector1_wall_bottom",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    public static final Block SECTOR1_FLOOR_TILE = registerBlock("sector1_floor_tile",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE).strength(3.0f, 6.0f).requiresTool()));

    public static final Block FACILITY_LAMP = registerBlock("facility_lamp",
            new RotatableBlock(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15).nonOpaque()));

    public static final Block FACTILITY_LAMP_RIGHT = registerBlock("facility_lamp_right",
            new RotatableBlock(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15).nonOpaque()));

    public static final Block FACTILITY_LAMP_LEFT = registerBlock("facility_lamp_left",
            new RotatableBlock(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15).nonOpaque()));

    public static final Block FACTILITY_LAMP_END_left = registerBlock("facility_lamp_end_left",
            new RotatableBlock(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15).nonOpaque()));

    public static final Block FACTILITY_LAMP_END_right = registerBlock("facility_lamp_end_right",
            new RotatableBlock(FabricBlockSettings.copyOf(Blocks.SEA_LANTERN).strength(1.5f).luminance(state -> 15).nonOpaque()));

    public static final Block BENCH = registerBlock("bench",
            new BenchBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(2.0f).nonOpaque()));

    public static final Block GUEST_SPAWN = registerBlock("guest_spawn",
            new SpawnBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(2.0f)));

    public static final Block SECTOR2_WALL_BOTTOM = registerBlock("sector2_wall_bottom",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresTool()));

    public static final Block COFFEE = registerBlock("coffee",
            new BenchBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(2.0f).nonOpaque()));

    public static final Block BOTLE = registerBlock("botle",
            new BotleBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(2.0f).nonOpaque()));



    //Регистрация блоков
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
    }
}
