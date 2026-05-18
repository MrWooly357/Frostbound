package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object TemperatureChangeTypes {

    val SET: Holder<Temperature.Change.Type<Temperature.Change.Set>> = register(
        TemperatureChangeTypeIds.SET,
        Temperature.Change.Set.MAP_CODEC,
        Temperature.Change.Set.STREAM_CODEC
    )
    val ADD: Holder<Temperature.Change.Type<Temperature.Change.Add>> = register(
        TemperatureChangeTypeIds.ADD,
        Temperature.Change.Add.MAP_CODEC,
        Temperature.Change.Add.STREAM_CODEC
    )
    val MULTIPLY: Holder<Temperature.Change.Type<Temperature.Change.Multiply>> = register(
        TemperatureChangeTypeIds.MULTIPLY,
        Temperature.Change.Multiply.MAP_CODEC,
        Temperature.Change.Multiply.STREAM_CODEC
    )
    val SEQUENCE: Holder<Temperature.Change.Type<Temperature.Change.Sequence>> = register(
        TemperatureChangeTypeIds.SEQUENCE,
        Temperature.Change.Sequence.MAP_CODEC,
        Temperature.Change.Sequence.STREAM_CODEC
    )


    @Suppress("unchecked_cast")
    private fun <C : Temperature.Change> register(
        id: ResourceKey<Temperature.Change.Type<C>>,
        codec: MapCodec<C>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, C>
    ): Holder<Temperature.Change.Type<C>> = Registry.registerForHolder(
        FrostboundRegistries.TEMPERATURE_CHANGE_TYPE as Registry<Temperature.Change.Type<Temperature.Change>>,
        id as ResourceKey<Temperature.Change.Type<Temperature.Change>>,
        Temperature.Change.Type(
            id = id,
            codec = codec,
            streamCodec = streamCodec
        ) as Temperature.Change.Type<Temperature.Change>
    ) as Holder<Temperature.Change.Type<C>>
}
