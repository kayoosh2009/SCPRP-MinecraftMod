package kayooshscprp.network;

import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class LeanNetworking {
    public static final Identifier LEAN_C2S_ID = new Identifier("scprp-kayooshs-mod", "lean_c2s");
    public static final Identifier LEAN_S2C_ID = new Identifier("scprp-kayooshs-mod", "lean_s2c");

    private static final Map<UUID, Float> SERVER_LEANS = new ConcurrentHashMap<>();

    public static void registerServer() {
        ServerPlayNetworking.registerGlobalReceiver(LEAN_C2S_ID, (server, player, handler, buf, responseSender) -> {
            float lean = buf.readFloat();
            float clamped = Math.max(-1.0f, Math.min(1.0f, lean));

            server.execute(() -> {
                if (player.isCreative() || player.isSpectator()) {
                    if (Math.abs(SERVER_LEANS.getOrDefault(player.getUuid(), 0.0f)) > 0.001f) {
                        SERVER_LEANS.put(player.getUuid(), 0.0f);
                        broadcastLean(player, 0.0f);
                    }
                    return;
                }
                SERVER_LEANS.put(player.getUuid(), clamped);
                broadcastLean(player, clamped);
            });
        });

        EntityTrackingEvents.START_TRACKING.register((trackedEntity, player) -> {
            if (trackedEntity instanceof ServerPlayerEntity target) {
                float lean = SERVER_LEANS.getOrDefault(target.getUuid(), 0.0f);
                if (Math.abs(lean) > 0.001f) {
                    sendToPlayer(player, target.getUuid(), lean);
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            SERVER_LEANS.remove(handler.player.getUuid());
        });
    }

    private static void broadcastLean(ServerPlayerEntity source, float lean) {
        for (ServerPlayerEntity tracker : PlayerLookup.tracking(source)) {
            sendToPlayer(tracker, source.getUuid(), lean);
        }
    }

    private static void sendToPlayer(ServerPlayerEntity receiver, UUID targetUuid, float lean) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeUuid(targetUuid);
        buf.writeFloat(lean);
        ServerPlayNetworking.send(receiver, LEAN_S2C_ID, buf);
    }
}