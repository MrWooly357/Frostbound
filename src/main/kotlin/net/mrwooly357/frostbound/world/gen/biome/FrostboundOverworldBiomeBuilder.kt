package net.mrwooly357.frostbound.world.gen.biome

import com.mojang.datafixers.util.Pair
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.biome.Climate
import java.util.function.Consumer

class FrostboundOverworldBiomeBuilder(
    private val biomes: Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>>
) {


    companion object {

        val POINT_ZERO: Climate.Parameter = point(0.0F)
        val POINT_ONE: Climate.Parameter = point(1.0F)
        val FULL_RANGE: Climate.Parameter = span(-1.0F, 1.0F)


        private fun point(point: Float): Climate.Parameter = Climate.Parameter.point(point)

        private fun span(min: Float, max: Float): Climate.Parameter = Climate.Parameter.span(min, max)
    }


    fun addBiomes() {
        addSurfaceBiome(
            span(-1.0F, -0.7205F),
            span(-0.525F, 0.685F),
            span(-0.2F, -0.135F),
            span(-0.5065F, 0.5445F),
            FULL_RANGE,
            0.0F,
            FrostboundBiomes.ICY_SHORE
        )
        addSurfaceBiome(
            span(-1.0F, -0.7805F),
            span(-0.425F, 0.3F),
            span(-0.135F, 0.3035F),
            span(-0.6065F, 0.6445F),
            FULL_RANGE,
            0.0F,
            FrostboundBiomes.SNOWY_GROVE
        )
    }

    private fun addSurfaceBiome(
        temperature: Climate.Parameter,
        humidity: Climate.Parameter,
        continentalness: Climate.Parameter,
        erosion: Climate.Parameter,
        weirdness: Climate.Parameter,
        offset: Float,
        biome: ResourceKey<Biome>
    ) {
        biomes.accept(Pair.of(
            Climate.parameters(
                temperature,
                humidity,
                continentalness,
                erosion,
                POINT_ZERO,
                weirdness,
                offset
            ),
            biome
        ))
        biomes.accept(Pair.of(
            Climate.parameters(
                temperature,
                humidity,
                continentalness,
                erosion,
                POINT_ONE,
                weirdness,
                offset
            ),
            biome
        ))
    }
}
