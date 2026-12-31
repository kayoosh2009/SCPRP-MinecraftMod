package kayooshscprp.client.mixin;

import kayooshscprp.client.lean.LeanHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Shadow @Final MinecraftClient client;

    @Inject(method = "tiltViewWhenHurt", at = @At("TAIL"))
    private void applyLeanRoll(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        if (!this.client.options.getPerspective().isFirstPerson()) return;

        float lean = LeanHandler.getLean(tickDelta);
        if (Math.abs(lean) > 0.001f) {
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(lean * 12.0f));
        }
    }
}