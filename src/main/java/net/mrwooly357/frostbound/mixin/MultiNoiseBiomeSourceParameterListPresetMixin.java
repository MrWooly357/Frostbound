package net.mrwooly357.frostbound.mixin;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.mrwooly357.frostbound.world.gen.biome.FrostboundOverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Mixin(MultiNoiseBiomeSourceParameterList.Preset.class)
public abstract class MultiNoiseBiomeSourceParameterListPresetMixin {


    @Inject(method = "generateOverworldBiomes", at = @At("RETURN"), cancellable = true)
    private static <T> void injectGenerateOverworldBiomes(Function<ResourceKey<Biome>, T> lookup, CallbackInfoReturnable<Climate.ParameterList<T>> cir) {
        List<Pair<Climate.ParameterPoint, T>> entries = new ArrayList<>(cir.getReturnValue().values());
        new FrostboundOverworldBiomeBuilder(pair -> entries.add(pair.mapSecond(lookup))).addBiomes();
        cir.setReturnValue(new Climate.ParameterList<>(List.copyOf(entries)));
    }
}
