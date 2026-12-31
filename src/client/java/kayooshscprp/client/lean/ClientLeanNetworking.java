package kayooshscprp.client.lean;

import kayooshscprp.network.LeanNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.math.MathHelper;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class ClientLeanNetworking {
    private static final Map<UUID, Float> REMOTE_TARGETS = new HashMap<>();
    private static final Map<UUID, float[]> REMOTE_STATES = new HashMap<>();
    private static float lastSentTarget = 0.0f;

    public static void registerClient() {
        ClientPlayNetworking.registerGlobalReceiver(LeanNetworking.LEAN_S2C_ID, (client, handler, buf, responseSender) -> {
            UUID uuid = buf.readUuid();
            float target = buf.readFloat();
            client.execute(() -> {
                REMOTE_TARGETS.put(uuid, target);
                REMOTE_STATES.putIfAbsent(uuid, new float[]{0.0f, 0.0f});
            });
        });

        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            REMOTE_TARGETS.clear();
            REMOTE_STATES.clear();
            lastSentTarget = 0.0f;
        });
    }

    public static void sendIfChanged(float target) {
        if (Math.abs(target - lastSentTarget) < 0.001f) return;
        if (MinecraftClient.getInstance().getNetworkHandler() == null) return;

        lastSentTarget = target;
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeFloat(target);
        ClientPlayNetworking.send(LeanNetworking.LEAN_C2S_ID, buf);
    }

    public static void tick() {
        Iterator<Map.Entry<UUID, float[]>> it = REMOTE_STATES.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, float[]> entry = it.next();
            UUID uuid = entry.getKey();
            float[] state = entry.getValue();
            float target = REMOTE_TARGETS.getOrDefault(uuid, 0.0f);

            state[0] = state[1];
            state[1] = MathHelper.lerp(0.25f, state[1], target);

            if (Math.abs(target) < 0.001f && Math.abs(state[1]) < 0.001f) {
                REMOTE_TARGETS.remove(uuid);
                it.remove();
            }
        }
    }

    public static float getRemoteLean(UUID uuid, float tickDelta) {
        float[] state = REMOTE_STATES.get(uuid);
        if (state == null) return 0.0f;
        return MathHelper.lerp(tickDelta, state[0], state[1]);
    }
}