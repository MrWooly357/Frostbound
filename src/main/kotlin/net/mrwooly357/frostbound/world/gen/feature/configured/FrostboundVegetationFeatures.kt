package net.mrwooly357.frostbound.world.gen.feature.configured

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundTreePlacements

object FrostboundVegetationFeatures {

    val TREES_SNOWY_GROVE: ResourceKey<ConfiguredFeature<RandomFeatureConfiguration, RandomSelectorFeature>> = register("trees_snowy_grove")


    fun treesSnowyGrove(): ResourceKey<ConfiguredFeature<*, *>> = TREES_SNOWY_GROVE.cast(Registries.CONFIGURED_FEATURE).orElseThrow()

    @Suppress("unchecked_cast")
    private fun <C : FeatureConfiguration, F : Feature<C>> register(id: String): ResourceKey<ConfiguredFeature<C, F>> =
        ResourceKey.create(Registries.CONFIGURED_FEATURE, Frostbound.id(id)) as ResourceKey<ConfiguredFeature<C, F>>

    fun bootstrap(context: BootstrapContext<ConfiguredFeature<*, *>>) {
        val placedFeatures = context.lookup(Registries.PLACED_FEATURE)
        val snowfir = placedFeatures.getOrThrow(FrostboundTreePlacements.SNOWFIR)
        val megaSnowfir = placedFeatures.getOrThrow(FrostboundTreePlacements.MEGA_SNOWFIR)
        context.register(
            treesSnowyGrove(),
            ConfiguredFeature(
                Feature.RANDOM_SELECTOR,
                RandomFeatureConfiguration(
                    listOf(
                        WeightedPlacedFeature(snowfir, 0.2F),
                        WeightedPlacedFeature(megaSnowfir, 0.4F)
                    ),
                    megaSnowfir
                )
            )
        )
    }
}
