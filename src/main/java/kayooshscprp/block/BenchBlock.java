package kayooshscprp.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

import java.util.List;

public class BenchBlock extends RotatableBlock {
    // Half-block hitbox (height of 9 pixels)
    protected static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);

    public BenchBlock(Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    // Right-click to sit down
    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!world.isClient) {
            // Check if already occupied
            List<ArmorStandEntity> seats = world.getEntitiesByClass(ArmorStandEntity.class, new Box(pos), e -> true);
            if (!seats.isEmpty()) {
                return ActionResult.PASS;
            }

            // Spawn invisible seat
            ArmorStandEntity seat = new ArmorStandEntity(world, pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5);
            seat.setInvisible(true);
            seat.setNoGravity(true);
            seat.setInvulnerable(true);
            world.spawnEntity(seat);

            player.startRiding(seat);
        }
        return ActionResult.SUCCESS;
    }
}