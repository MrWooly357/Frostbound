package net.mrwooly357.frostbound.world.weather

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.Level
import net.minecraft.world.level.biome.Biome
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds
import net.mrwooly357.frostbound.removeClientWeatherIn
import net.mrwooly357.frostbound.setClientWeatherIn
import net.mrwooly357.frostbound.util.FrostboundExtraCodecs
import net.mrwooly357.frostbound.util.FrostboundExtraStreamCodecs

interface Weather {


    companion object {

        @Suppress("unchecked_cast")
        val CODEC: Codec<Weather> = Type.CODEC
            .dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
        @Suppress("unchecked_cast")
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Weather> = Type.STREAM_CODEC
            .dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
    }


    fun type(): Holder<out Type<out Weather>>

    fun start(level: Level) {}

    fun tick(level: Level) {}

    fun end(level: Level) {}


    data class Type<W : Weather>(
        val id: ResourceKey<Type<W>>,
        val codec: MapCodec<W>,
        val streamCodec: StreamCodec<RegistryFriendlyByteBuf, W>
    ) {


        companion object {

            val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.WEATHER_TYPE)
            val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.WEATHER_TYPE)
                .cast()
            val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.WEATHER_TYPE.holderByNameCodec()
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.WEATHER_TYPE)


            @Suppress("unchecked_cast")
            fun <W : Weather> idCodec(): Codec<ResourceKey<Type<W>>> = ID_CODEC as Codec<ResourceKey<Type<W>>>

            @Suppress("unchecked_cast")
            fun <W : Weather> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<W>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<W>>>

            @Suppress("unchecked_cast")
            fun <W : Weather> codec(): Codec<Holder<Type<W>>> = CODEC as Codec<Holder<Type<W>>>

            @Suppress("unchecked_cast")
            fun <W : Weather> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<W>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<W>>>
        }


        override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                && id.identifier() == other.id.identifier())

        override fun hashCode(): Int = id.identifier().hashCode()

        override fun toString(): String = id.identifier().toString()
    }


    class Manager(
        private val map: HashMap<ResourceKey<Biome>, Weather> = HashMap()
    ) {


        companion object {

            val CODEC: Codec<Manager> = Codec
                .unboundedMap(FrostboundExtraCodecs.BIOME_ID, Weather.CODEC)
                .xmap(::HashMap) { it.toMap() }
                .xmap(::Manager, Manager::map)
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Manager> = ByteBufCodecs
                .map(::HashMap, FrostboundExtraStreamCodecs.BIOME_ID, Weather.STREAM_CODEC)
                .map(::Manager, Manager::map)
        }


        fun weatherIn(biome: ResourceKey<Biome>): Weather? = map[biome]

        fun hasWeatherIn(biome: ResourceKey<Biome>): Boolean = map.containsKey(biome)

        fun setWeatherIn(biome: ResourceKey<Biome>, weather: Weather, level: Level, clientProvider: ClientProvider? = null) {
            map[biome] = weather
            weather.start(level)
            clientProvider?.setClientWeatherIn(biome, weather)
        }

        fun removeWeatherIn(biome: ResourceKey<Biome>, level: Level, clientProvider: ClientProvider? = null) {
            map.remove(biome)?.end(level)
            clientProvider?.removeClientWeatherIn(biome)
        }

        fun tick(level: Level) {
            map.forEach { (_, weather) -> weather.tick(level) }
        }

        override fun equals(other: Any?): Boolean = (this === other) || (other is Manager
                && map == other.map)

        override fun hashCode(): Int = map.hashCode()

        override fun toString(): String = map.toString()


        interface Provider {


            fun frostbound_weatherManager(): Manager
        }


        data class Data(
            val manager: Manager
        ) {

            companion object {

                val CODEC: Codec<Data> = Manager.CODEC
                    .xmap(::Data, Data::manager)
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Data> = Manager.STREAM_CODEC
                    .map(::Data, Data::manager)


                fun default(): Data = Data(
                    manager = Manager()
                )
            }


            override fun toString(): String = "$manager"
        }
    }


    interface ClientProvider {


        fun frostbound_clientWeatherIn(biome: ResourceKey<Biome>): Weather?

        fun frostbound_hasClientWeatherIn(biome: ResourceKey<Biome>): Boolean

        fun frostbound_setClientWeatherIn(biome: ResourceKey<Biome>, weather: Weather)

        fun frostbound_removeClientWeatherIn(biome: ResourceKey<Biome>)
    }


    data class ClientData(
        val map: HashMap<ResourceKey<Biome>, Weather> = HashMap()
    ) {


        companion object {

            val CODEC: Codec<ClientData> = Codec
                .unboundedMap(FrostboundExtraCodecs.BIOME_ID, Weather.CODEC)
                .xmap(::HashMap) { it.toMap() }
                .xmap(::ClientData, ClientData::map)
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ClientData> = ByteBufCodecs
                .map(::HashMap, FrostboundExtraStreamCodecs.BIOME_ID, Weather.STREAM_CODEC)
                .map(::ClientData, ClientData::map)


            fun default(): ClientData = ClientData()
        }


        override fun toString(): String = "$map"
    }
}


interface WeatherManagerProviderMixinImpl : Weather.Manager.Provider {


    override fun frostbound_weatherManager(): Weather.Manager {
        throw AssertionError("Implemented in mixin.")
    }
}


interface ClientWeatherProviderMixinImpl : Weather.ClientProvider {


    override fun frostbound_clientWeatherIn(biome: ResourceKey<Biome>): Weather? {
        throw AssertionError("Implemented in mixin.")
    }

    override fun frostbound_hasClientWeatherIn(biome: ResourceKey<Biome>): Boolean {
        throw AssertionError("Implemented in mixin.")
    }

    override fun frostbound_setClientWeatherIn(biome: ResourceKey<Biome>, weather: Weather) {
        throw AssertionError("Implemented in mixin.")
    }

    override fun frostbound_removeClientWeatherIn(biome: ResourceKey<Biome>) {
        throw AssertionError("Implemented in mixin.")
    }
}
