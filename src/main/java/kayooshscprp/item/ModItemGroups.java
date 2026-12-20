package kayooshscprp.item;

import kayooshscprp.SCPRPKayooshSMod;
import kayooshscprp.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    // Dedicated SCP creative tab with facility lamp icon
    public static final ItemGroup SCP_FACILITY_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            new Identifier(SCPRPKayooshSMod.MOD_ID, "scp_facility_group"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModBlocks.FACILITY_LAMP))
                    .displayName(Text.translatable("itemgroup.scprp-kayooshs-mod.scp_facility_group"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.SECTOR1_WALL);
                        entries.add(ModBlocks.SECTOR1_WALL_BOTTOM);
                        entries.add(ModBlocks.SECTOR1_FLOOR_TILE);
                        entries.add(ModBlocks.FACILITY_LAMP);
                        entries.add(ModBlocks.FACTILITY_LAMP_RIGHT);
                        entries.add(ModBlocks.FACTILITY_LAMP_LEFT);
                        entries.add(ModBlocks.FACTILITY_LAMP_END_left);
                        entries.add(ModBlocks.FACTILITY_LAMP_END_right);
                        entries.add(ModBlocks.BENCH);
                        entries.add(ModBlocks.GUEST_SPAWN);
                        entries.add(ModBlocks.SECTOR2_WALL_BOTTOM);
                        entries.add(ModBlocks.COFFEE);
                        entries.add(ModBlocks.BOTLE);
                    })
                    .build()
    );

    public static void registerItemGroups() {
        SCPRPKayooshSMod.LOGGER.info("Registering SCP creative tabs for " + SCPRPKayooshSMod.MOD_ID);
    }
}