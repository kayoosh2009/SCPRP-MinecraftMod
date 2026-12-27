package kayooshscprp.client;

import kayooshscprp.client.gui.RoleSelectScreen;
import kayooshscprp.client.hud.ScpHudOverlay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class SCPRPKayooshSModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Hook our custom tactical HUD into the render loop
		HudRenderCallback.EVENT.register(new ScpHudOverlay());

		// Intercept 'E' key for non-creative players
		ClientTickEvents.START_CLIENT_TICK.register(client -> {
			while (client.options.inventoryKey.wasPressed()) {
				if (client.player != null && !client.player.isCreative() && client.currentScreen == null) {
					client.setScreen(new RoleSelectScreen());
				}
			}
		});
	}
}