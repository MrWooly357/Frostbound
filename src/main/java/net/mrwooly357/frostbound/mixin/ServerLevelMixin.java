package net.mrwooly357.frostbound.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.Level;
import net.mrwooly357.frostbound.FrostboundExtensionsKt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {


    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal = 4, shift = At.Shift.AFTER))
    private void injectTick(BooleanSupplier haveTime, CallbackInfo ci, @Local(name = "profiler") ProfilerFiller profiler) {
        profiler.push("frostbound:weather_manager");
        Level casted = (ServerLevel) (Object) this;
        casted.frostbound_weatherManager().tick(casted);
        profiler.pop();
    }
}
