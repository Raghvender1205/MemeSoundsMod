package org.rc.memesoundsmod.client;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final SoundEvent FALL = SoundEvent.of(
            Identifier.of("memesoundsmod", "fall")
    );

    public static void register() {
        Registry.register(
                Registries.SOUND_EVENT,
                Identifier.of("memesoundsmod", "fall"),
                FALL
        );
    }
}
