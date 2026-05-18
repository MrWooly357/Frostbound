package net.mrwooly357.frostbound.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {


    @WrapOperation(method = "playMuffledStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void wrapPlayMuffledStepSoundPlaySound(Entity instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        Block block = instance.getBlockStateOn().getBlock();

        if (block.frostbound_hasCustomStepSound()) {
            SoundEvent sound1 = block.frostbound_customStepSound();

            if (sound1 != null)
                instance.playSound(sound1, volume, pitch);
        } else
            original.call(instance, sound, volume, pitch);
    }

    @WrapOperation(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void wrapPlayStepSoundPlaySound(Entity instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        Block block = instance.getBlockStateOn().getBlock();

        if (block.frostbound_hasCustomStepSound()) {
            SoundEvent sound1 = block.frostbound_customStepSound();

            if (sound1 != null)
                instance.playSound(sound1, volume, pitch);
        } else
            original.call(instance, sound, volume, pitch);
    }
}
