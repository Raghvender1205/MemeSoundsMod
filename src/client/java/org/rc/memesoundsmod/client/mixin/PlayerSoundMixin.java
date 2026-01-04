package org.rc.memesoundsmod.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class PlayerSoundMixin {

    @Inject(
            method = "playSound",
            at = @At("HEAD"),
            cancellable = true
    )
    private void cancelVanillaSounds(
            net.minecraft.sound.SoundEvent sound,
            float volume,
            float pitch,
            CallbackInfo ci
    ) {
        // Cancel vanilla fall sounds
        if (
                sound == net.minecraft.sound.SoundEvents.ENTITY_PLAYER_SMALL_FALL ||
                        sound == net.minecraft.sound.SoundEvents.ENTITY_PLAYER_BIG_FALL
        ) {
            ci.cancel();
        }

        // Cancel vanill fire sounds
        if (
                sound == SoundEvents.BLOCK_FIRE_AMBIENT ||
                        sound == SoundEvents.ENTITY_GENERIC_BURN
        ) {
            ci.cancel();
        }
    }
}
