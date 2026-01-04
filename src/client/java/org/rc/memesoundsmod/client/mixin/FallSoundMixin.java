package org.rc.memesoundsmod.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.network.ClientPlayerEntity.class)
public class FallSoundMixin {

    @Inject(
            method = "playSound",
            at = @At("HEAD"),
            cancellable = true
    )
    private void cancelVanillaFallSounds(
            net.minecraft.sound.SoundEvent sound,
            float volume,
            float pitch,
            CallbackInfo ci
    ) {
        if (
                sound == net.minecraft.sound.SoundEvents.ENTITY_PLAYER_SMALL_FALL ||
                        sound == net.minecraft.sound.SoundEvents.ENTITY_PLAYER_BIG_FALL
        ) {
            ci.cancel();
        }
    }
}
