package kayooshscprp.client.lean;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class LeanHandler {
    public static float currentLean = 0.0f;
    public static float prevLean = 0.0f;

    public static void update() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.currentScreen != null) {
            targetLean(0.0f);
            return;
        }

        long window = client.getWindow().getHandle();
        boolean qHeld = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_Q);
        boolean eHeld = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_E);

        // Mute item dropping and inventory open while leaning
        if (qHeld) {
            while (client.options.dropKey.wasPressed()) {}
        }
        if (eHeld) {
            while (client.options.inventoryKey.wasPressed()) {}
        }

        float target = 0.0f;
        if (qHeld && !eHeld) {
            target = -1.0f; // Lean left
        } else if (eHeld && !qHeld) {
            target = 1.0f;  // Lean right
        }

        prevLean = currentLean;
        currentLean = MathHelper.lerp(0.25f, currentLean, target);
    }

    private static void targetLean(float target) {
        prevLean = currentLean;
        currentLean = MathHelper.lerp(0.25f, currentLean, target);
    }

    public static float getLean(float tickDelta) {
        return MathHelper.lerp(tickDelta, prevLean, currentLean);
    }
}