package kayooshscprp.client.mixin;

import kayooshscprp.client.lean.LeanHandler;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow @Final private Quaternionf rotation;
    @Shadow protected abstract void moveBy(double x, double y, double z);

    @Inject(method = "update", at = @At("TAIL"))
    private void applyTacticalLean(BlockView area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (thirdPerson) return; // наклон только от первого лица

        float lean = LeanHandler.getLean(tickDelta);
        if (Math.abs(lean) > 0.001f) {
            // Сдвигаем камеру вбок по оси Z (если стороны перепутаны, добавь минус перед lean)
            this.moveBy(0.0, 0.0, lean * 0.4);
        }
    }
}