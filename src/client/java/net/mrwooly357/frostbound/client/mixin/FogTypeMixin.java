package net.mrwooly357.frostbound.client.mixin;

import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FogType.class)
public enum FogTypeMixin {

    FROSTBOUND_BLIZZARD
}
