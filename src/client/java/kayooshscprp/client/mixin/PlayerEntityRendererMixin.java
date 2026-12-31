package kayooshscprp.client.mixin;

import kayooshscprp.client.lean.ClientLeanNetworking;
import kayooshscprp.client.lean.LeanHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {

    @Inject(method = "setupTransforms", at = @At("TAIL"))
    private void applyBodyLean(AbstractClientPlayerEntity entity, MatrixStack matrices, float animationProgress, float bodyYaw, float tickDelta, CallbackInfo ci) {
        if (entity.isCreative() || entity.isSpectator()
                || entity.isSleeping() || entity.isFallFlying() || entity.isSwimming()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        float lean = (entity == client.player)
                ? LeanHandler.getLean(tickDelta)
                : ClientLeanNetworking.getRemoteLean(entity.getUuid(), tickDelta);

        if (Math.abs(lean) > 0.001f) {
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-lean * 18.0f));
        }
    }
}