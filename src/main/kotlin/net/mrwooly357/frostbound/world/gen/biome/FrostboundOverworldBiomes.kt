package net.mrwooly357.frostbound.world.gen.biome

import net.minecraft.core.HolderGetter
import net.minecraft.data.worldgen.BiomeDefaultFeatures
import net.minecraft.data.worldgen.Carvers
import net.minecraft.data.worldgen.biome.OverworldBiomes
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements
import net.minecraft.util.ARGB
import net.minecraft.world.attribute.EnvironmentAttributes
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.biome.BiomeGenerationSettings
import net.minecraft.world.level.biome.BiomeSpecialEffects
import net.minecraft.world.level.biome.MobSpawnSettings
import net.minecraft.world.level.levelgen.GenerationStep
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import net.mrwooly357.frostbound.world.gen.feature.FrostboundFeatures
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundMiscPlacements
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundVegetationPlacements

object FrostboundOverworldBiomes {


    fun icyShore(placedFeatures: HolderGetter<PlacedFeature>, carvers: HolderGetter<ConfiguredWorldCarver<*>>): Biome {
        val temperature = -0.6925F
        val generation = BiomeGenerationSettings.Builder(placedFeatures, carvers)
        generation.addCarver(Carvers.CAVE)
        generation.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND)
        generation.addCarver(Carvers.CANYON)
        generation.addFeature(GenerationStep.Decoration.LAKES, MiscOverworldPlacements.LAKE_LAVA_UNDERGROUND)
        BiomeDefaultFeatures.addDefaultOres(generation, true)
        BiomeDefaultFeatures.addFrozenSprings(generation)
        generation.addFeature(GenerationStep.Decoration.TOP_LAYER_MODIFICATION, FrostboundMiscPlacements.FREEZE)

        return Biome.BiomeBuilder()
            .hasPrecipitation(true)
            .temperature(temperature)
            .downfall(0.7285F)
            .setAttribute(EnvironmentAttributes.WATER_FOG_COLOR, rgb(20, 57, 116))
            .setAttribute(EnvironmentAttributes.SKY_COLOR, skyColour(temperature))
            .setAttribute(EnvironmentAttributes.BLOCK_LIGHT_TINT, rgb(190, 200, 237))
            .specialEffects(
                BiomeSpecialEffects.Builder()
                    .waterColor(rgb(53, 99, 132))
                    .build()
            )
            .mobSpawnSettings(
                MobSpawnSettings.Builder()
                    .build()
            )
            .generationSettings(generation.build())
            .build()
    }

    fun snowyGrove(placedFeatures: HolderGetter<PlacedFeature>, carvers: HolderGetter<ConfiguredWorldCarver<*>>): Biome {
        val temperature = -0.7295F
        val generation = BiomeGenerationSettings.Builder(placedFeatures, carvers)
        generation.addCarver(Carvers.CAVE)
        generation.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND)
        generation.addCarver(Carvers.CANYON)
        generation.addFeature(GenerationStep.Decoration.LAKES, MiscOverworldPlacements.LAKE_LAVA_UNDERGROUND)
        BiomeDefaultFeatures.addDefaultOres(generation, false)
        BiomeDefaultFeatures.addFrozenSprings(generation)
        BiomeDefaultFeatures.addSurfaceFreezing(generation)
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, FrostboundVegetationPlacements.TREES_SNOWY_GROVE)

        return Biome.BiomeBuilder()
            .hasPrecipitation(true)
            .temperature(temperature)
            .downfall(0.645F)
            .setAttribute(EnvironmentAttributes.WATER_FOG_COLOR, rgb(20, 57, 93))
            .setAttribute(EnvironmentAttributes.SKY_COLOR, skyColour(temperature))
            .setAttribute(EnvironmentAttributes.BLOCK_LIGHT_TINT, rgb(180, 200, 244))
            .specialEffects(
                BiomeSpecialEffects.Builder()
                    .waterColor(rgb(53, 99, 117))
                    .build()
            )
            .mobSpawnSettings(
                MobSpawnSettings.Builder()
                    .build()
            )
            .generationSettings(generation.build())
            .build()
    }

    private fun skyColour(temperature: Float): Int = OverworldBiomes.calculateSkyColor(temperature)

    private fun rgb(red: Int, green: Int, blue: Int): Int = ARGB.color(red, green, blue)
}
