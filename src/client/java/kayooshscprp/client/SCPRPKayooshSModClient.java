package kayooshscprp.client;

import kayooshscprp.client.gui.RoleSelectScreen;
import kayooshscprp.client.hud.ScpHudOverlay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SCPRPKayooshSModClient implements ClientModInitializer {
	// Keybinding for SCP Tablet (Key M)
	public static KeyBinding openTabletKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key.scprp-kayooshs-mod.tablet",
			InputUtil.Type.KEYSYM,
			GLFW.GLFW_KEY_M,
			"category.scprp-kayooshs-mod.general"
	));

	@Override
	public void onInitializeClient() {
		// Hook our custom tactical HUD into the render loop
		HudRenderCallback.EVENT.register(new ScpHudOverlay());

		// Open tablet on 'M' key press & update tactical lean
		ClientTickEvents.START_CLIENT_TICK.register(client -> {
			kayooshscprp.client.lean.LeanHandler.update();

			while (openTabletKey.wasPressed()) {
				if (client.player != null && client.currentScreen == null) {
					client.setScreen(new RoleSelectScreen());
				}
			}
		});
	}
}