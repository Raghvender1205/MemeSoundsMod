package org.rc.memesoundsmod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class MemesoundsmodClient implements ClientModInitializer {

    private float lastFallDistance = 0f;
    private boolean fallSoundPlayed = false;

    @Override
    public void onInitializeClient() {
        ModSounds.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                return;
            }

            var player = client.player;

            // Ignore creative / flying
            if (player.getAbilities().flying) {
                return;
            }

            float fallDistance = (float) player.fallDistance;
            // Player is falling
            if (fallDistance > 3f && !player.isOnGround()) {
                lastFallDistance = fallDistance;
            }

            // Player landed after a fall
            if (player.isOnGround() && lastFallDistance > 3f && !fallSoundPlayed) {
                player.playSound(ModSounds.FALL, 1f, 1f);
                fallSoundPlayed = true;
            }

            // Reset once fully grounded
            if (player.isOnGround()) {
                lastFallDistance = 0f;
                fallSoundPlayed = false;
            }
        });
    }
}
