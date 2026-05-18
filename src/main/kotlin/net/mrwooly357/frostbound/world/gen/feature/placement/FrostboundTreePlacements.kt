package net.mrwooly357.frostbound.world.gen.feature.placement

import net.minecraft.core.BlockPos
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundTreeFeatures

object FrostboundTreePlacements {

    val SNOWFIR: ResourceKey<PlacedFeature> = register("snowfir")
    val MEGA_SNOWFIR: ResourceKey<PlacedFeature> = register("mega_snowfir")


    private fun register(id: String): ResourceKey<PlacedFeature> = ResourceKey.create(Registries.PLACED_FEATURE, Frostbound.id(id))

    fun bootstrap(context: BootstrapContext<PlacedFeature>) {
        val configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE)
        val snowfirPlacement = listOf(
            BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(FrostboundBlocks.SNOWFIR_SAPLING.value().defaultBlockState(), BlockPos.ZERO))
        )
        context.register(
            SNOWFIR,
            PlacedFeature(
                configuredFeatures.getOrThrow(FrostboundTreeFeatures.snowfir()),
                snowfirPlacement
            )
        )
        context.register(
            MEGA_SNOWFIR,
            PlacedFeature(
                configuredFeatures.getOrThrow(FrostboundTreeFeatures.megaSnowfir()),
                snowfirPlacement
            )
        )
    }
}
