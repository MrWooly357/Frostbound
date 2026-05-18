package net.mrwooly357.frostbound.world.weather

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object WeatherTypes {

    val BLIZZARD: Holder<Weather.Type<BlizzardWeather>> = register(
        WeatherTypeIds.BLIZZARD,
        BlizzardWeather.MAP_CODEC,
        BlizzardWeather.STREAM_CODEC
    )


    @Suppress("unchecked_cast")
    private fun <W : Weather> register(
        id: ResourceKey<Weather.Type<W>>,
        codec: MapCodec<W>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, W>
    ): Holder<Weather.Type<W>> = Registry.registerForHolder(
        FrostboundRegistries.WEATHER_TYPE as Registry<Weather.Type<Weather>>,
        id as ResourceKey<Weather.Type<Weather>>,
        Weather.Type(
            id = id,
            codec = codec,
            streamCodec = streamCodec
        ) as Weather.Type<Weather>
    ) as Holder<Weather.Type<W>>
}
