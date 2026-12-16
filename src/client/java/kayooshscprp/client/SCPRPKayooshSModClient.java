package kayooshscprp.client;

import kayooshscprp.client.hud.ScpHudOverlay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class SCPRPKayooshSModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		HudRenderCallback.EVENT.register(new ScpHudOverlay());
	}
}