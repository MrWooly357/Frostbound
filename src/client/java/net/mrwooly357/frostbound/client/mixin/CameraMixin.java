package net.mrwooly357.frostbound.client.mixin;

import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FogType;
import net.mrwooly357.frostbound.FrostboundExtensionsKt;
import net.mrwooly357.frostbound.world.weather.Weather;
import net.mrwooly357.frostbound.world.weather.WeatherTypes;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow
    private boolean initialized;
    @Shadow
    private @Nullable Entity entity;
    @Shadow
    private @Nullable Level level;


    @Inject(method = "getFluidInCamera", at = @At("RETURN"), cancellable = true)
    private void injectGetFluidInCamera(CallbackInfoReturnable<FogType> cir) {
        if (initialized && cir.getReturnValue() == FogType.NONE && entity != null && level != null) {
            Weather weather = level.frostbound_clientWeatherIn(FrostboundExtensionsKt.biomeKey(level, entity.blockPosition()));

            if (weather != null && weather.type() == WeatherTypes.INSTANCE.getBLIZZARD())
                cir.setReturnValue(FogType.FROSTBOUND_BLIZZARD);
        }
    }
}
