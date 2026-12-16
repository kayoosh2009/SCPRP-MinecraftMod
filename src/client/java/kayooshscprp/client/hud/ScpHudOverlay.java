package kayooshscprp.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;

public class ScpHudOverlay implements HudRenderCallback {

    @Override
    public void onHudRender( DrawContext drawContext, float tickDelta){
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || client.options.hudHidden){
            return;
        }

        PlayerEntity player = client.player;
        TextRenderer textRenderer = client.textRenderer;
        int screenHeight = client.getWindow().getScaledHeight();

        int x = 16;
        int y = screenHeight - 32;

        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        int healthPercent = Math.max(0, Math.round((health / maxHealth ) * 100.0f));

        int healthColor;
        if (healthPercent > 50){
            healthColor = 0x55FF55;
        } else if (healthPercent > 25) {
            healthColor = 0xFFAA00;
        }else {
            healthColor = 0xFF5555;
        }

        String hpText = "❤" + healthPercent + "%";
        drawContext.drawTextWithShadow(textRenderer, hpText, x, y, healthColor);

        int foodLevel = player.getHungerManager().getFoodLevel();
        int barWidth = 46;
        int barHeight = 4;
        int barY = y - 8;

        drawContext.fill( x - 1, barY - 1, x + barWidth, barY - barHeight + 1, 0x90000000);

        int progress = (int) ((foodLevel / 20.0f) * barWidth);
        drawContext.fill( x, barY, x + progress, barY + barHeight, 0xFFE08A1E);
    }
}