package kayooshscprp.block;

import kayooshscprp.sound.ModSounds;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BotleBlock extends BenchBlock {
    public BotleBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ActionResult result = super.onUse(state, world, pos, player, hand, hit);

        // Play sound when player sits on the bottle
        if (!world.isClient && result.isAccepted()) {
            world.playSound(null, pos, ModSounds.BOTTLE_SIT, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
        return result;
    }
}