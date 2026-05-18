package net.mrwooly357.frostbound.core.registries

import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder
import net.fabricmc.fabric.api.event.registry.RegistryAttribute
import net.minecraft.core.MappedRegistry
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategory
import net.mrwooly357.frostbound.world.temperature.Temperature
import net.mrwooly357.frostbound.world.weather.Weather

object FrostboundRegistries {

    val WEATHER_TYPE: MappedRegistry<Weather.Type<*>> = of(FrostboundRegistryIds.WEATHER_TYPE)
    val TEMPERATURE_TYPE: MappedRegistry<Temperature.Type<*>> = of(FrostboundRegistryIds.TEMPERATURE_TYPE)
    val TEMPERATURE_CHANGE_TYPE: MappedRegistry<Temperature.Change.Type<*>> = of(FrostboundRegistryIds.TEMPERATURE_CHANGE_TYPE)
    val TEMPERATURE_CHANGE_SOURCE_TYPE: MappedRegistry<Temperature.Change.Source.Type<*>> = of(FrostboundRegistryIds.TEMPERATURE_CHANGE_SOURCE_TYPE)
    val TEMPERATURE_CHANGE_FILTER_TYPE: MappedRegistry<Temperature.Change.Filter.Type<*>> = of(FrostboundRegistryIds.TEMPERATURE_CHANGE_FILTER_TYPE)
    val TEMPERATURE_CHANGE_PROCESSOR_TYPE: MappedRegistry<Temperature.Change.Processor.Type<*>> = of(FrostboundRegistryIds.TEMPERATURE_CHANGE_PROCESSOR_TYPE)
    val SURFACE_RULE_CATEGORY: MappedRegistry<SurfaceRuleCategory> = of(FrostboundRegistryIds.SURFACE_RULE_CATEGORY)


    private fun <T : Any> of(id: ResourceKey<Registry<T>>): MappedRegistry<T> = FabricRegistryBuilder.create(id)
        .attribute(RegistryAttribute.SYNCED)
        .buildAndRegister()
}
