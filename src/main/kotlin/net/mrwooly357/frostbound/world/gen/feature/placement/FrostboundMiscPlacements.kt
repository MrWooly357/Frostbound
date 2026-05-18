package net.mrwooly357.frostbound.world.gen.feature.placement

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.placement.BiomeFilter
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundMiscFeatures

object FrostboundMiscPlacements {

    val FREEZE: ResourceKey<PlacedFeature> = register("freeze")


    private fun register(id: String): ResourceKey<PlacedFeature> = ResourceKey.create(Registries.PLACED_FEATURE, Frostbound.id(id))

    fun bootstrap(context: BootstrapContext<PlacedFeature>) {
        val configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE)
        context.register(
            FREEZE,
            PlacedFeature(
                configuredFeatures.getOrThrow(FrostboundMiscFeatures.freeze()),
                listOf(
                    BiomeFilter.biome()
                )
            )
        )
    }
}
