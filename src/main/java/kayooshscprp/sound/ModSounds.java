package kayooshscprp.sound;

import kayooshscprp.SCPRPKayooshSMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final SoundEvent BOTTLE_SIT = registerSound("bottle_sit");

    private static SoundEvent registerSound(String name) {
        Identifier id = new Identifier(SCPRPKayooshSMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        SCPRPKayooshSMod.LOGGER.info("Registering sounds for " + SCPRPKayooshSMod.MOD_ID);
    }
}