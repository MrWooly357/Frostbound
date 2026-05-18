package net.mrwooly357.frostbound.world.gen.feature

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration
import net.mrwooly357.frostbound.Frostbound

object FrostboundFeatureIds {

    val FREEZE: ResourceKey<FreezeFeature> = of("freeze")


    @Suppress("unchecked_cast")
    private fun <C : FeatureConfiguration, F : Feature<C>> of(id: String): ResourceKey<F> = ResourceKey.create(Registries.FEATURE, Frostbound.id(id)) as ResourceKey<F>
}
