package net.mrwooly357.frostbound.core.registries

import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategory
import net.mrwooly357.frostbound.world.temperature.Temperature
import net.mrwooly357.frostbound.world.weather.Weather

object FrostboundRegistryIds {

    val WEATHER_TYPE: ResourceKey<Registry<Weather.Type<*>>> = of("weather_type")
    val TEMPERATURE_TYPE: ResourceKey<Registry<Temperature.Type<*>>> = of("temperature_type")
    val TEMPERATURE_CHANGE_TYPE: ResourceKey<Registry<Temperature.Change.Type<*>>> = of("temperature_change_type")
    val TEMPERATURE_CHANGE_SOURCE_TYPE: ResourceKey<Registry<Temperature.Change.Source.Type<*>>> = of("temperature_change_source_type")
    val TEMPERATURE_CHANGE_FILTER_TYPE: ResourceKey<Registry<Temperature.Change.Filter.Type<*>>> = of("temperature_change_filter_type")
    val TEMPERATURE_CHANGE_PROCESSOR_TYPE: ResourceKey<Registry<Temperature.Change.Processor.Type<*>>> = of("temperature_change_processor_type")
    val SURFACE_RULE_CATEGORY: ResourceKey<Registry<SurfaceRuleCategory>> = of("surface_rule_category")


    private fun <T : Any> of(id: String): ResourceKey<Registry<T>> = ResourceKey.createRegistryKey(Frostbound.id(id))
}
