package net.mrwooly357.frostbound

import net.minecraft.core.BlockPos
import net.minecraft.core.Holder
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.level.Level
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings
import net.mrwooly357.frostbound.world.entity.attribute.FrostboundAttributes
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategory
import net.mrwooly357.frostbound.world.temperature.Temperature
import net.mrwooly357.frostbound.world.weather.Weather

fun NoiseGeneratorSettings.setSurfaceRuleCategory(category: Holder<SurfaceRuleCategory>) {
    frostbound_setSurfaceRuleCategory(category)
}

fun Weather.Manager.Provider.weatherManager(): Weather.Manager = frostbound_weatherManager()

fun Weather.ClientProvider.clientWeatherIn(biome: ResourceKey<Biome>): Weather? = frostbound_clientWeatherIn(biome)

fun Weather.ClientProvider.hasClientWeatherIn(biome: ResourceKey<Biome>): Boolean = frostbound_hasClientWeatherIn(biome)

fun Weather.ClientProvider.setClientWeatherIn(biome: ResourceKey<Biome>, weather: Weather) = frostbound_setClientWeatherIn(biome, weather)

fun Weather.ClientProvider.removeClientWeatherIn(biome: ResourceKey<Biome>) = frostbound_removeClientWeatherIn(biome)

fun Temperature.Manager.Provider.temperatureManager(): Temperature.Manager = frostbound_temperatureManager()

fun Temperature.ClientProvider.clientTemperature(): Float = frostbound_clientTemperature()

fun Temperature.ClientProvider.setClientTemperature(value: Float) = frostbound_setClientTemperature(value)

fun LivingEntity.normalTemperature(): Float = getAttributeValue(FrostboundAttributes.NORMAL_TEMPERATURE).toFloat()

fun LivingEntity.minTemperature(): Float = getAttributeValue(FrostboundAttributes.MIN_TEMPERATURE).toFloat()

fun LivingEntity.maxTemperature(): Float = getAttributeValue(FrostboundAttributes.MAX_TEMPERATURE).toFloat()

fun Entity.inBiome(id: ResourceKey<Biome>): Boolean = level().biomeEqualTo(blockPosition(), id)

fun Level.biomeEqualTo(pos: BlockPos, id: ResourceKey<Biome>): Boolean = biomeKey(pos).identifier() == id.identifier()

fun Level.biomeKey(pos: BlockPos): ResourceKey<Biome> = getBiome(pos).unwrap().map({ it }, { registryAccess().lookupOrThrow(Registries.BIOME).getResourceKey(it).orElseThrow() })
