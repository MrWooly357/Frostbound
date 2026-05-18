package net.mrwooly357.frostbound.world.weather

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object WeatherTypeIds {

    val BLIZZARD: ResourceKey<Weather.Type<BlizzardWeather>> = of("blizzard")


    @Suppress("unchecked_cast")
    private fun <W : Weather> of(id: String): ResourceKey<Weather.Type<W>> = ResourceKey.create(
        FrostboundRegistryIds.WEATHER_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Weather.Type<W>>
}
