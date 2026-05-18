package net.mrwooly357.frostbound.world.temperature

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object TemperatureChangeFilterTypeIds {

    val NEGATIVE: ResourceKey<Temperature.Change.Filter.Type<Temperature.Change.Filter.Negative>> = of("negative")
    val POSITIVE: ResourceKey<Temperature.Change.Filter.Type<Temperature.Change.Filter.Positive>> = of("positive")


    @Suppress("unchecked_cast")
    private fun <F : Temperature.Change.Filter> of(id: String): ResourceKey<Temperature.Change.Filter.Type<F>> = ResourceKey.create(
        FrostboundRegistryIds.TEMPERATURE_CHANGE_FILTER_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Temperature.Change.Filter.Type<F>>
}
