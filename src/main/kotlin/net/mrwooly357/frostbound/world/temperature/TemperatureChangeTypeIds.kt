package net.mrwooly357.frostbound.world.temperature

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object TemperatureChangeTypeIds {

    val SET: ResourceKey<Temperature.Change.Type<Temperature.Change.Set>> = of("set")
    val ADD: ResourceKey<Temperature.Change.Type<Temperature.Change.Add>> = of("add")
    val MULTIPLY: ResourceKey<Temperature.Change.Type<Temperature.Change.Multiply>> = of("multiply")
    val SEQUENCE: ResourceKey<Temperature.Change.Type<Temperature.Change.Sequence>> = of("sequence")


    @Suppress("unchecked_cast")
    private fun <C : Temperature.Change> of(id: String): ResourceKey<Temperature.Change.Type<C>> = ResourceKey.create(
        FrostboundRegistryIds.TEMPERATURE_CHANGE_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Temperature.Change.Type<C>>
}
