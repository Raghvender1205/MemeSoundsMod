package org.rc.memesoundsmod.client;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ModSounds {

    public static final String MOD_ID = "memesoundsmod";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // ---- Fall Sound ---
    public static final Identifier FALL_ID = Identifier.of(MOD_ID, "fall");
    public static final SoundEvent FALL = SoundEvent.of(FALL_ID);

    // ---- Fire Sound ---
    public static final Identifier FIRE_ID = Identifier.of(MOD_ID, "fire");
    public static final SoundEvent FIRE = SoundEvent.of(FIRE_ID);

    public static void register() {
        LOGGER.info("Registering sounds");

        Registry.register(
                Registries.SOUND_EVENT,
                FALL_ID,
                FALL
        );

        Registry.register(
                Registries.SOUND_EVENT,
                FIRE_ID,
                FIRE
        );

        LOGGER.info("Sounds registered");
    }
}
