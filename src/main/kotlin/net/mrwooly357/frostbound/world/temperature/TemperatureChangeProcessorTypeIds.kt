package net.mrwooly357.frostbound.world.temperature

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object TemperatureChangeProcessorTypeIds {


    @Suppress("unchecked_cast")
    private fun <P : Temperature.Change.Processor> of(id: String): ResourceKey<Temperature.Change.Processor.Type<P>> = ResourceKey.create(
        FrostboundRegistryIds.TEMPERATURE_CHANGE_PROCESSOR_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Temperature.Change.Processor.Type<P>>
}
