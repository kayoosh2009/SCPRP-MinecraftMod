package kayooshscprp.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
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
import net.minecraft.util.math.Direction;

import java.util.List;

public class BenchBlock extends RotatableBlock {
    protected static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);

    public BenchBlock(Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!world.isClient) {
            List<ArmorStandEntity> seats = world.getEntitiesByClass(ArmorStandEntity.class, new Box(pos), e -> true);

            // Clean up empty seats and check if occupied
            for (ArmorStandEntity s : seats) {
                if (s.getPassengerList().isEmpty()) {
                    s.discard();
                } else {
                    return ActionResult.PASS;
                }
            }

            // 0.0f = default, change to 90.0f or 180.0f if model faces sideways
            float ROTATION_OFFSET = 180.0f;

            Direction facing = state.get(FACING);
            float yaw = facing.asRotation() + ROTATION_OFFSET;

            ArmorStandEntity seat = new ArmorStandEntity(world, pos.getX() + 0.5, pos.getY() - 1.15, pos.getZ() + 0.5);
            seat.setYaw(yaw);
            seat.setBodyYaw(yaw);
            seat.setHeadYaw(yaw);
            seat.setInvisible(true);
            seat.setNoGravity(true);
            seat.setInvulnerable(true);
            seat.noClip = true;
            world.spawnEntity(seat);

            // Snap player's body and look direction straight forward
            player.setYaw(yaw);
            player.setPitch(0.0f);
            player.setHeadYaw(yaw);
            player.setBodyYaw(yaw);
            player.startRiding(seat);

            player.startRiding(seat);
        }
        return ActionResult.SUCCESS;
    }

    // Delete invisible seat when the bench is destroyed
    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.isOf(newState.getBlock())) {
            List<ArmorStandEntity> seats = world.getEntitiesByClass(ArmorStandEntity.class, new Box(pos), e -> true);
            seats.forEach(Entity::discard);
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }
}