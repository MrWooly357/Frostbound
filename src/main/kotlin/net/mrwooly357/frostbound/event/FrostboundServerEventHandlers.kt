package net.mrwooly357.frostbound.event

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
import net.minecraft.core.registries.Registries
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.level.dimension.BuiltinDimensionTypes
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator
import net.mrwooly357.frostbound.setSurfaceRuleCategory
import net.mrwooly357.frostbound.temperatureManager
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategories

object FrostboundServerEventHandlers {


    init {
        ServerLifecycleEvents.SERVER_STARTED.register { server ->
            val registries = server.registryAccess()
            val levelStemRegistry = registries.lookupOrThrow(Registries.LEVEL_STEM)
            levelStemRegistry.stream().forEach { stem ->
                val chunkGenerator = stem.generator

                if (chunkGenerator is NoiseBasedChunkGenerator) {
                    val chunkGeneratorSettings = chunkGenerator.generatorSettings().value()

                    when (stem.type.unwrap().map({ id -> id }, { dimensionType -> registries.lookupOrThrow(Registries.DIMENSION_TYPE).getResourceKey(dimensionType).orElseThrow() })) {
                        BuiltinDimensionTypes.OVERWORLD, BuiltinDimensionTypes.OVERWORLD_CAVES -> chunkGeneratorSettings.setSurfaceRuleCategory(SurfaceRuleCategories.OVERWORLD)
                        BuiltinDimensionTypes.NETHER -> chunkGeneratorSettings.setSurfaceRuleCategory(SurfaceRuleCategories.NETHER)
                        BuiltinDimensionTypes.END -> chunkGeneratorSettings.setSurfaceRuleCategory(SurfaceRuleCategories.END)
                    }
                }
            }
        }
        ServerEntityEvents.ENTITY_LOAD.register { entity, _ -> if (entity is LivingEntity) entity.temperatureManager() }
    }
}
