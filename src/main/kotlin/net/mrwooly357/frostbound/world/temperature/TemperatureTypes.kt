package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object TemperatureTypes {

    val STATIC: Holder<Temperature.Type<Temperature.Static>> = register(
        TemperatureTypeIds.STATIC,
        Temperature.Static.MAP_CODEC,
        Temperature.Static.STREAM_CODEC
    )
    val DYNAMIC: Holder<Temperature.Type<Temperature.Dynamic>> = register(
        TemperatureTypeIds.DYNAMIC,
        Temperature.Dynamic.MAP_CODEC,
        Temperature.Dynamic.STREAM_CODEC
    )


    @Suppress("unchecked_cast")
    private fun <T : Temperature> register(
        id: ResourceKey<Temperature.Type<T>>,
        codec: MapCodec<T>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, T>
    ): Holder<Temperature.Type<T>> = Registry.registerForHolder(
        FrostboundRegistries.TEMPERATURE_TYPE as Registry<Temperature.Type<Temperature>>,
        id as ResourceKey<Temperature.Type<Temperature>>,
        Temperature.Type(
            id = id,
            codec = codec,
            streamCodec = streamCodec
        ) as Temperature.Type<Temperature>
    ) as Holder<Temperature.Type<T>>
}
