package net.mrwooly357.frostbound.world.gen.feature.configured

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.feature.FreezeFeature
import net.mrwooly357.frostbound.world.gen.feature.FrostboundFeatures

object FrostboundMiscFeatures {

    val FREEZE: ResourceKey<ConfiguredFeature<NoneFeatureConfiguration, FreezeFeature>> = register("freeze")


    fun freeze(): ResourceKey<ConfiguredFeature<*, *>> = FREEZE.cast(Registries.CONFIGURED_FEATURE).orElseThrow()

    @Suppress("unchecked_cast")
    private fun <C : FeatureConfiguration, F : Feature<C>> register(id: String): ResourceKey<ConfiguredFeature<C, F>> =
        ResourceKey.create(Registries.CONFIGURED_FEATURE, Frostbound.id(id)) as ResourceKey<ConfiguredFeature<C, F>>

    fun bootstrap(context: BootstrapContext<ConfiguredFeature<*, *>>) {
        context.register(
            freeze(),
            ConfiguredFeature(
                FrostboundFeatures.FREEZE.value(),
                NoneFeatureConfiguration.INSTANCE
            )
        )
    }
}
