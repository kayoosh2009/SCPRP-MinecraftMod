package kayooshscprp.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    // Cancels rendering of vanilla hearts, hunger, and status bars
    @Inject(method = "renderStatusBars", at = @At("HEAD"), cancellable = true)
    private void suppressVanillaBars(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }

    // Cancels mount health bar when sitting on chairs or vehicles
    @Inject(method = "renderMountHealth", at = @At("HEAD"), cancellable = true)
    private void suppressMountHealth(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }
}