package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.block.entity.BlockEntity
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries
import net.mrwooly357.frostbound.world.weather.Weather

object TemperatureChangeSourceTypes {

    val SIMPLE: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.Simple>> = register(
        TemperatureChangeSourceTypeIds.SIMPLE,
        Temperature.Change.Source.Simple.MAP_CODEC,
        Temperature.Change.Source.Simple.STREAM_CODEC
    )
    val ITEM: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfItem>> = register(
        TemperatureChangeSourceTypeIds.ITEM,
        Temperature.Change.Source.OfItem.MAP_CODEC,
        Temperature.Change.Source.OfItem.STREAM_CODEC
    )
    val BLOCK: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<*>>> = register(
        TemperatureChangeSourceTypeIds.BLOCK,
        Temperature.Change.Source.OfBlock.MAP_CODEC,
        Temperature.Change.Source.OfBlock.STREAM_CODEC
    )
    val ENTITY: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<*>>> = register(
        TemperatureChangeSourceTypeIds.ENTITY,
        Temperature.Change.Source.OfEntity.MAP_CODEC,
        Temperature.Change.Source.OfEntity.STREAM_CODEC
    )
    val MOB_EFFECT: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfMobEffect>> = register(
        TemperatureChangeSourceTypeIds.MOB_EFFECT,
        Temperature.Change.Source.OfMobEffect.MAP_CODEC,
        Temperature.Change.Source.OfMobEffect.STREAM_CODEC
    )
    val WEATHER: Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<*>>> = register(
        TemperatureChangeSourceTypeIds.WEATHER,
        Temperature.Change.Source.OfWeather.MAP_CODEC,
        Temperature.Change.Source.OfWeather.STREAM_CODEC
    )


    @Suppress("unchecked_cast")
    fun <BE : BlockEntity> block(): Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<BE>>> = BLOCK as Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<BE>>>

    @Suppress("unchecked_cast")
    fun <E : Entity> entity(): Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<E>>> = ENTITY as Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<E>>>

    @Suppress("unchecked_cast")
    fun <W : Weather> weather(): Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<W>>> = WEATHER as Holder<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<W>>>

    @Suppress("unchecked_cast")
    private fun <S : Temperature.Change.Source> register(
        id: ResourceKey<Temperature.Change.Source.Type<S>>,
        codec: MapCodec<S>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, S>
    ): Holder<Temperature.Change.Source.Type<S>> = Registry.registerForHolder(
        FrostboundRegistries.TEMPERATURE_CHANGE_SOURCE_TYPE as Registry<Temperature.Change.Source.Type<Temperature.Change.Source>>,
        id as ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source>>,
        Temperature.Change.Source.Type(id, codec, streamCodec) as Temperature.Change.Source.Type<Temperature.Change.Source>
    ) as Holder<Temperature.Change.Source.Type<S>>
}
