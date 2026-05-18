package net.mrwooly357.frostbound.world.temperature

import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.block.entity.BlockEntity
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds
import net.mrwooly357.frostbound.world.weather.Weather

object TemperatureChangeSourceTypeIds {

    val SIMPLE: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.Simple>> = of("simple")
    val ITEM: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfItem>> = of("item")
    val BLOCK: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<*>>> = of("block")
    val ENTITY: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<*>>> = of("entity")
    val MOB_EFFECT: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfMobEffect>> = of("mob_effect")
    val WEATHER: ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<*>>> = of("weather")


    @Suppress("unchecked_cast")
    fun <BE : BlockEntity> block(): ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<BE>>> = BLOCK as ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfBlock<BE>>>

    @Suppress("unchecked_cast")
    fun <E : Entity> entity(): ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<E>>> = ENTITY as ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfEntity<E>>>

    @Suppress("unchecked_cast")
    fun <W : Weather> weather(): ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<W>>> = WEATHER as ResourceKey<Temperature.Change.Source.Type<Temperature.Change.Source.OfWeather<W>>>

    @Suppress("unchecked_cast")
    private fun <S : Temperature.Change.Source> of(id: String): ResourceKey<Temperature.Change.Source.Type<S>> = ResourceKey.create(
        FrostboundRegistryIds.TEMPERATURE_CHANGE_SOURCE_TYPE,
        Frostbound.id(id)
    ) as ResourceKey<Temperature.Change.Source.Type<S>>
}
