package net.mrwooly357.frostbound.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.profiling.ProfilerFiller;
import net.mrwooly357.frostbound.client.renderer.fog.environment.BlizzardFogEnvironment;
import net.mrwooly357.frostbound.client.renderer.fog.environment.TransitionFogEnvironment;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Shadow
    @Nullable
    public ClientLevel level;
    @Shadow
    @Final
    public GameRenderer gameRenderer;
    @Shadow
    @Final
    public Options options;


    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;tickBlockEntities()V", shift = At.Shift.AFTER))
    private void injectTick(CallbackInfo ci, @Local(name = "profiler") ProfilerFiller profiler) {
        if (level != null) {
            profiler.popPush("frostbound:weather_manager");
            level.frostbound_weatherManager().tick(level);
            Camera camera = gameRenderer.getMainCamera();
            float renderDistance = options.renderDistance().get() * 16.0F;
            TransitionFogEnvironment.INSTANCE.tick(level, camera, renderDistance);
            BlizzardFogEnvironment.INSTANCE.tick(level, camera, renderDistance);
        }
    }
}
