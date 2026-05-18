package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object TemperatureChangeFilterTypes {

    val NEGATIVE: Holder<Temperature.Change.Filter.Type<Temperature.Change.Filter.Negative>> = register(
        TemperatureChangeFilterTypeIds.NEGATIVE,
        Temperature.Change.Filter.Negative.MAP_CODEC,
        Temperature.Change.Filter.Negative.STREAM_CODEC
    )
    val POSITIVE: Holder<Temperature.Change.Filter.Type<Temperature.Change.Filter.Positive>> = register(
        TemperatureChangeFilterTypeIds.POSITIVE,
        Temperature.Change.Filter.Positive.MAP_CODEC,
        Temperature.Change.Filter.Positive.STREAM_CODEC
    )


    @Suppress("unchecked_cast")
    private fun <F : Temperature.Change.Filter> register(
        id: ResourceKey<Temperature.Change.Filter.Type<F>>,
        codec: MapCodec<F>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, F>
    ): Holder<Temperature.Change.Filter.Type<F>> = Registry.registerForHolder(
        FrostboundRegistries.TEMPERATURE_CHANGE_FILTER_TYPE as Registry<Temperature.Change.Filter.Type<Temperature.Change.Filter>>,
        id as ResourceKey<Temperature.Change.Filter.Type<Temperature.Change.Filter>>,
        Temperature.Change.Filter.Type(id, codec, streamCodec) as Temperature.Change.Filter.Type<Temperature.Change.Filter>
    ) as Holder<Temperature.Change.Filter.Type<F>>
}
