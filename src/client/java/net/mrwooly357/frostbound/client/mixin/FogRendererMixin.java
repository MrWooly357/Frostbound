package net.mrwooly357.frostbound.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import net.mrwooly357.frostbound.client.renderer.fog.environment.TransitionFogEnvironment;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Shadow
    @Final
    public static List<FogEnvironment> FOG_ENVIRONMENTS;
    @Unique
    private FogType prevType = FogType.ATMOSPHERIC;
    @Unique
    private FogType currentType = FogType.ATMOSPHERIC;
    @Unique
    private boolean typeChanged = false;
    @Unique
    private boolean transitionFinished = true;
    @Unique
    private FogEnvironment prevEnvironment = findEnvironment(AtmosphericFogEnvironment.class);
    @Unique
    private FogEnvironment currentEnvironment = findEnvironment(AtmosphericFogEnvironment.class);


    @Unique
    private static FogEnvironment findEnvironment(Class<? extends FogEnvironment> clazz) {
        return FOG_ENVIRONMENTS.stream()
                .filter(environment -> environment.getClass() == clazz)
                .findFirst()
                .orElseThrow();
    }

    @Inject(method = "computeFogColor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/fog/environment/FogEnvironment;isApplicable(Lnet/minecraft/world/level/material/FogType;Lnet/minecraft/world/entity/Entity;)Z"))
    private void injectComputeFogColor(
            Camera camera,
            float partialTicks,
            ClientLevel level,
            int renderDistance,
            float darkenWorldAmount,
            Vector4f dest,
            CallbackInfo ci,
            @Local(name = "entity") Entity entity,
            @Local(name = "fogEnvironment") FogEnvironment fogEnvironment,
            @Local(name = "colorSourceEnvironment") LocalRef<FogEnvironment> colorSourceEnvironment
    ) {
        if (fogEnvironment.isApplicable(currentType, entity) && (currentType == FogType.FROSTBOUND_BLIZZARD || prevType == FogType.FROSTBOUND_BLIZZARD)) {
            if (currentEnvironment != fogEnvironment) {
                prevEnvironment = currentEnvironment;
                currentEnvironment = fogEnvironment;
            }

            if (!transitionFinished) {
                if (typeChanged) {
                    typeChanged = false;
                    TransitionFogEnvironment.INSTANCE.setFROM(prevEnvironment);
                    TransitionFogEnvironment.INSTANCE.setTO(fogEnvironment);
                }

                colorSourceEnvironment.set(TransitionFogEnvironment.INSTANCE);
            }
        }
    }

    @WrapOperation(method = "setupFog", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/fog/environment/FogEnvironment;setupFog(Lnet/minecraft/client/renderer/fog/FogData;Lnet/minecraft/client/Camera;Lnet/minecraft/client/multiplayer/ClientLevel;FLnet/minecraft/client/DeltaTracker;)V"))
    private void wrapSetupFogSetupFog(
            FogEnvironment instance,
            FogData fog,
            Camera camera,
            ClientLevel level,
            float renderDistance,
            DeltaTracker deltaTracker,
            Operation<Void> original
    ) {
        if (!transitionFinished && (currentType == FogType.FROSTBOUND_BLIZZARD || prevType == FogType.FROSTBOUND_BLIZZARD)) {
            int renderDistanceInBlocks = (int) (renderDistance * 16);
            TransitionFogEnvironment.INSTANCE.setupFog(fog, camera, level, renderDistanceInBlocks, deltaTracker);

            if (TransitionFogEnvironment.INSTANCE.transitionFinished(camera, level, renderDistanceInBlocks, renderDistance))
                transitionFinished = true;
        } else
            original.call(instance, fog, camera, level, renderDistance, deltaTracker);
    }

    @Inject(method = "getFogType", at = @At("RETURN"))
    private void injectGetFogType(Camera camera, CallbackInfoReturnable<FogType> cir) {
        FogType type = cir.getReturnValue();

        if (type != currentType) {
            prevType = currentType;
            currentType = type;

            if (currentType == FogType.FROSTBOUND_BLIZZARD || prevType == FogType.FROSTBOUND_BLIZZARD) {
                typeChanged = true;
                transitionFinished = false;
            }
        }
    }
}
