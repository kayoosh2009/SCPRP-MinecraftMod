package kayooshscprp.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.server.world.ServerWorld;

public class SpawnBlock extends Block {
    public SpawnBlock(Settings settings) {
        super(settings);
    }

    // Automatically writes persistent spawn coordinates to the world file
    @Override
    public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            serverWorld.setSpawnPos(pos.up(), placer.getYaw());
            if (placer instanceof PlayerEntity player) {
                player.sendMessage(Text.literal("§a[SCP] Точка спавна игроков установлена!"), false);
            }
        }
        super.onPlaced(world, pos, state, placer, itemStack);
    }
}