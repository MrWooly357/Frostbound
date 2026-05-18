package net.mrwooly357.frostbound.world.gen.feature

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration

object FrostboundFeatures {

    val FREEZE: Holder<FreezeFeature> = register(FrostboundFeatureIds.FREEZE, FreezeFeature())


    private fun <C : FeatureConfiguration, F : Feature<C>> register(id: ResourceKey<F>, feature: F): Holder<F> =
        Registry.registerForHolder(BuiltInRegistries.FEATURE, id.cast(Registries.FEATURE).orElseThrow(), feature)
}
