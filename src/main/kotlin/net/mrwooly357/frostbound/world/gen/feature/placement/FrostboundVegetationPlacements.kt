package net.mrwooly357.frostbound.world.gen.feature.placement

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.data.worldgen.placement.PlacementUtils
import net.minecraft.data.worldgen.placement.VegetationPlacements
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundVegetationFeatures

object FrostboundVegetationPlacements {

    val TREES_SNOWY_GROVE: ResourceKey<PlacedFeature> = register("trees_snowy_grove")


    private fun register(id: String): ResourceKey<PlacedFeature> = ResourceKey.create(Registries.PLACED_FEATURE, Frostbound.id(id))

    fun bootstrap(context: BootstrapContext<PlacedFeature>) {
        val configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE)
        context.register(
            TREES_SNOWY_GROVE,
            PlacedFeature(
                configuredFeatures.getOrThrow(FrostboundVegetationFeatures.treesSnowyGrove()),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(16, 0.2F, 1), FrostboundBlocks.SNOWFIR_SAPLING.value())
            )
        )
    }
}
