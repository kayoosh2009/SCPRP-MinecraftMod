package kayooshscprp.client.lean;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

public class LeanHandler {
    public static float currentLean = 0.0f;
    public static float prevLean = 0.0f;
    private static boolean iWasDown = false;

    public static void update() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            targetLean(0.0f);
            return;
        }
        ClientLeanNetworking.tick();

        if (client.currentScreen != null
                || client.player.isCreative() || client.player.isSpectator()) {
            iWasDown = false;
            targetLean(0.0f);
            return;
        }

        long window = client.getWindow().getHandle();
        boolean qHeld = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_Q);
        boolean eHeld = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_E);
        boolean iHeld = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_I);

        // Открытие инвентаря на I в выживании
        if (iHeld && !iWasDown) {
            client.setScreen(new InventoryScreen(client.player));
        }
        iWasDown = iHeld;

        // Глушим выброс (Q) и инвентарь (E) в выживании
        if (qHeld) {
            while (client.options.dropKey.wasPressed()) {}
        }
        if (eHeld) {
            while (client.options.inventoryKey.wasPressed()) {}
        }

        float target = 0.0f;
        if (qHeld && !eHeld) {
            target = -1.0f; // Влево
        } else if (eHeld && !qHeld) {
            target = 1.0f;  // Вправо
        }

        targetLean(target);
    }

    private static void targetLean(float target) {
        ClientLeanNetworking.sendIfChanged(target);
        prevLean = currentLean;
        currentLean = MathHelper.lerp(0.25f, currentLean, target);
    }

    public static float getLean(float tickDelta) {
        return MathHelper.lerp(tickDelta, prevLean, currentLean);
    }
}