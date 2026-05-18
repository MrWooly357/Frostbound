package net.mrwooly357.frostbound.world.temperature

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object TemperatureTypeIds {

    val STATIC: ResourceKey<Temperature.Type<Temperature.Static>> = of("static")
    val DYNAMIC: ResourceKey<Temperature.Type<Temperature.Dynamic>> = of("dynamic")


    @Suppress("unchecked_cast")
    private fun <T : Temperature> of(id: String): ResourceKey<Temperature.Type<T>> = ResourceKey.create(
        FrostboundRegistryIds.TEMPERATURE_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Temperature.Type<T>>
}
