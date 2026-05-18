package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.Holder
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityReference
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.entity.BlockEntity
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds
import net.mrwooly357.frostbound.setClientTemperature
import net.mrwooly357.frostbound.world.block.entity.BlockEntityReference
import net.mrwooly357.frostbound.world.block.state.BlockStateReference
import net.mrwooly357.frostbound.world.weather.Weather
import java.util.*

interface Temperature {

    val value: Float


    companion object {

        @Suppress("unchecked_cast")
        val CODEC: Codec<Temperature> = Type.CODEC.dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
        @Suppress("unchecked_cast")
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Temperature> = Type.STREAM_CODEC.dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
    }


    fun type(): Holder<out Type<out Temperature>>

    fun change(change: Change.Entry)


    data class Type<T : Temperature>(
        val id: ResourceKey<Type<T>>,
        val codec: MapCodec<T>,
        val streamCodec: StreamCodec<RegistryFriendlyByteBuf, T>
    ) {


        companion object {

            val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.TEMPERATURE_TYPE)
            val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.TEMPERATURE_TYPE)
                .cast()
            val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.TEMPERATURE_TYPE.holderByNameCodec()
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.TEMPERATURE_TYPE)


            @Suppress("unchecked_cast")
            fun <T : Temperature> idCodec(): Codec<ResourceKey<Type<T>>> = ID_CODEC as Codec<ResourceKey<Type<T>>>

            @Suppress("unchecked_cast")
            fun <T : Temperature> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<T>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<T>>>

            @Suppress("unchecked_cast")
            fun <T : Temperature> codec(): Codec<Holder<Type<T>>> = CODEC as Codec<Holder<Type<T>>>

            @Suppress("unchecked_cast")
            fun <T : Temperature> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<T>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<T>>>
        }


        override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                && other.id.identifier() == this.id.identifier())

        override fun hashCode(): Int = id.identifier().hashCode()

        override fun toString(): String = id.identifier().toString()
    }


    data class Static(
        override val value: Float
    ) : Temperature {


        companion object {

            val MAP_CODEC: MapCodec<Static> = RecordCodecBuilder.mapCodec {
                it.group(
                    Codec.FLOAT.fieldOf("entry").forGetter(Static::value)
                )
                    .apply(it, ::Static)
            }
            val CODEC: Codec<Static> = MAP_CODEC.codec()
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Static> = StreamCodec.composite(
                ByteBufCodecs.FLOAT, Static::value,
                ::Static
            )
        }


        override fun type(): Holder<Type<Static>> = TemperatureTypes.STATIC

        override fun change(change: Change.Entry) {}

        override fun equals(other: Any?): Boolean = super.equals(other) || (other is Static
                && value.compareTo(other.value) == 0)

        override fun hashCode(): Int = value.hashCode()

        override fun toString(): String = value.toString()
    }


    class Dynamic(
        override var value: Float
    ) : Temperature {


        companion object {

            val MAP_CODEC: MapCodec<Dynamic> = RecordCodecBuilder.mapCodec {
                it.group(
                    Codec.FLOAT.fieldOf("entry").forGetter(Dynamic::value)
                )
                    .apply(it, ::Dynamic)
            }
            val CODEC: Codec<Dynamic> = MAP_CODEC.codec()
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Dynamic> = StreamCodec.composite(
                ByteBufCodecs.FLOAT, Dynamic::value,
                ::Dynamic
            )
        }


        override fun type(): Holder<Type<Dynamic>> = TemperatureTypes.DYNAMIC

        override fun change(change: Change.Entry) {
            value = change.apply(value)
        }

        override fun equals(other: Any?): Boolean = super.equals(other) || (other is Dynamic
                && value.compareTo(other.value) == 0)

        override fun hashCode(): Int = value.hashCode()

        override fun toString(): String = value.toString()
    }


    interface Change {


        companion object {

            @Suppress("unchecked_cast")
            val CODEC: Codec<Change> = Type.CODEC.dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
            @Suppress("unchecked_cast")
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Change> = Type.STREAM_CODEC.dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
        }


        fun type(): Holder<out Type<out Change>>

        fun apply(t: Float): Float

        fun negative(): Boolean

        fun positive(): Boolean

        fun testFilter(filter: Filter, change: Entry): Boolean

        fun applyProcessor(processor: Processor, change: Entry?): Entry?


        data class Type<C : Change>(
            val id: ResourceKey<Type<C>>,
            val codec: MapCodec<C>,
            val streamCodec: StreamCodec<RegistryFriendlyByteBuf, C>
        ) {


            companion object {

                val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.TEMPERATURE_CHANGE_TYPE)
                val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.TEMPERATURE_CHANGE_TYPE)
                    .cast()
                val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.TEMPERATURE_CHANGE_TYPE.holderByNameCodec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.TEMPERATURE_CHANGE_TYPE)


                @Suppress("unchecked_cast")
                fun <C : Change> idCodec(): Codec<ResourceKey<Type<C>>> = ID_CODEC as Codec<ResourceKey<Type<C>>>

                @Suppress("unchecked_cast")
                fun <C : Change> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<C>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<C>>>

                @Suppress("unchecked_cast")
                fun <C : Change> codec(): Codec<Holder<Type<C>>> = CODEC as Codec<Holder<Type<C>>>

                @Suppress("unchecked_cast")
                fun <C : Change> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<C>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<C>>>
            }


            override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                    && id.identifier() == other.id.identifier())

            override fun hashCode(): Int = id.identifier().hashCode()

            override fun toString(): String = id.identifier().toString()
        }


        data class Set(
            val value: Float
        ) : Change {


            companion object {

                val MAP_CODEC: MapCodec<Set> = RecordCodecBuilder.mapCodec {
                    it.group(
                        Codec.FLOAT.fieldOf("entry").forGetter(Set::value)
                    )
                        .apply(it, ::Set)
                }
                val CODEC: Codec<Set> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Set> = ByteBufCodecs.FLOAT
                    .map(::Set, Set::value)
                    .cast()
            }


            override fun type(): Holder<Type<Set>> = TemperatureChangeTypes.SET

            override fun apply(t: Float): Float = value

            override fun negative(): Boolean = value < 0.0F

            override fun positive(): Boolean = value > 0.0F

            override fun testFilter(filter: Filter, change: Entry): Boolean = filter.test(change)

            override fun applyProcessor(processor: Processor, change: Entry?): Entry? = processor.apply(change)

            override fun toString(): String = value.toString()
        }


        data class Add(
            val value: Float
        ) : Change {


            companion object {

                val MAP_CODEC: MapCodec<Add> = RecordCodecBuilder.mapCodec {
                    it.group(
                        Codec.FLOAT.fieldOf("entry").forGetter(Add::value)
                    )
                        .apply(it, ::Add)
                }
                val CODEC: Codec<Add> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Add> = ByteBufCodecs.FLOAT
                    .map(::Add, Add::value)
                    .cast()
            }


            override fun type(): Holder<Type<Add>> = TemperatureChangeTypes.ADD

            override fun apply(t: Float): Float = t + value

            override fun negative(): Boolean = value < 0.0F

            override fun positive(): Boolean = value > 0.0F

            override fun testFilter(filter: Filter, change: Entry): Boolean = filter.test(change)

            override fun applyProcessor(processor: Processor, change: Entry?): Entry? = processor.apply(change)

            override fun toString(): String = when {
                value > 0.0F -> "+$value"
                value == 0.0F -> "none"
                value < 0.0F -> "$value"
                else -> "unknown"
            }
        }


        data class Multiply(
            val value: Float
        ) : Change {


            companion object {

                val MAP_CODEC: MapCodec<Multiply> = RecordCodecBuilder.mapCodec {
                    it.group(
                        Codec.FLOAT.fieldOf("entry").forGetter(Multiply::value)
                    )
                        .apply(it, ::Multiply)
                }
                val CODEC: Codec<Multiply> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Multiply> = ByteBufCodecs.FLOAT
                    .map(::Multiply, Multiply::value)
                    .cast()
            }


            override fun type(): Holder<Type<Multiply>> = TemperatureChangeTypes.MULTIPLY

            override fun apply(t: Float): Float = t * value

            override fun negative(): Boolean = value > 0.0F

            override fun positive(): Boolean = value < 0.0F

            override fun testFilter(filter: Filter, change: Entry): Boolean = filter.test(change)

            override fun applyProcessor(processor: Processor, change: Entry?): Entry? = processor.apply(change)

            override fun toString(): String = when {
                value == 1.0F -> "none"
                value == -1.0F -> "inverse"
                value > 1.0F || value == 0.0F || value < -1.0F -> "*$value"
                value < 1.0F && value > -1.0F -> "/${1.0F / value}"
                else -> "unknown"
            }
        }


        data class Sequence(
            val changes: List<Entry>
        ) : Change {


            companion object {

                val MAP_CODEC: MapCodec<Sequence> = RecordCodecBuilder.mapCodec {
                    it.group(
                        Entry.CODEC.listOf().optionalFieldOf("changes", listOf()).forGetter(Sequence::changes)
                    )
                        .apply(it, ::Sequence)
                }
                val CODEC: Codec<Sequence> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Sequence> = ByteBufCodecs
                    .collection(::ArrayList, Entry.STREAM_CODEC)
                    .map({ changes -> Sequence(changes) }, { ArrayList(it.changes) })
            }


            override fun type(): Holder<Type<Sequence>> = TemperatureChangeTypes.SEQUENCE

            override fun apply(t: Float): Float {
                var result = t

                for (change in changes)
                    result = change.apply(result)

                return result
            }

            override fun negative(): Boolean = false

            override fun positive(): Boolean = false

            override fun testFilter(filter: Filter, change: Entry): Boolean {
                if (!filter.test(change))
                    return false
                else
                    for (change in changes)
                        if (!change.testFilter(filter))
                            return false

                return true
            }

            override fun applyProcessor(processor: Processor, change: Entry?): Entry? {
                val changex = change?.applyProcessor(processor)

                if (changex != null) {
                    val value = changex.value

                    if (value is Sequence) {
                        val list = arrayListOf<Entry>()

                        for (c in value.changes) {
                            val cx = c.applyProcessor(processor)

                            if (cx != null)
                                list.add(cx)
                        }

                        return Entry(changex.source, Sequence(list.toList()))
                    } else
                        return changex
                } else
                    return null
            }

            override fun toString(): String = changes.toString()
        }


        interface Source {

            val id: Identifier


            companion object {

                @Suppress("unchecked_cast")
                val CODEC: Codec<Source> = Type.CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
                @Suppress("unchecked_cast")
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Source> = Type.STREAM_CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
            }


            fun type(): Holder<out Type<out Source>>


            data class Type<S : Source>(
                val id: ResourceKey<Type<S>>,
                val codec: MapCodec<S>,
                val streamCodec: StreamCodec<RegistryFriendlyByteBuf, S>
            ) {


                companion object {

                    val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.TEMPERATURE_CHANGE_SOURCE_TYPE)
                    val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.TEMPERATURE_CHANGE_SOURCE_TYPE)
                        .cast()
                    val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.TEMPERATURE_CHANGE_SOURCE_TYPE.holderByNameCodec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.TEMPERATURE_CHANGE_SOURCE_TYPE)


                    @Suppress("unchecked_cast")
                    fun <S : Source> idCodec(): Codec<ResourceKey<Type<S>>> = ID_CODEC as Codec<ResourceKey<Type<S>>>

                    @Suppress("unchecked_cast")
                    fun <S : Source> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<S>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<S>>>

                    @Suppress("unchecked_cast")
                    fun <S : Source> codec(): Codec<Holder<Type<S>>> = CODEC as Codec<Holder<Type<S>>>

                    @Suppress("unchecked_cast")
                    fun <S : Source> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<S>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<S>>>
                }


                override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                        && id.identifier() == other.id.identifier())

                override fun hashCode(): Int = id.identifier().hashCode()

                override fun toString(): String = id.identifier().toString()
            }


            data class Simple(
                override val id: Identifier
            ) : Source {


                companion object {

                    val MAP_CODEC: MapCodec<Simple> = RecordCodecBuilder.mapCodec {
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter(Simple::id)
                        )
                            .apply(it, ::Simple)
                    }
                    val CODEC: Codec<Simple> = MAP_CODEC.codec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Simple> = Identifier.STREAM_CODEC
                        .map(::Simple, Simple::id)
                        .cast()
                }


                override fun type(): Holder<Type<Simple>> = TemperatureChangeSourceTypes.SIMPLE

                override fun equals(other: Any?): Boolean = this === other || (other is Simple
                        && id == other.id)

                override fun hashCode(): Int = id.hashCode()

                override fun toString(): String = "$id"
            }


            data class OfItem(
                override val id: Identifier,
                val stack: ItemStack
            ) : Source {


                companion object {


                    val MAP_CODEC: MapCodec<OfItem> = RecordCodecBuilder.mapCodec {
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter(OfItem::id),
                            ItemStack.CODEC.optionalFieldOf("stack", ItemStack.EMPTY).forGetter(OfItem::stack)
                        )
                            .apply(it, ::OfItem)
                    }
                    val CODEC: Codec<OfItem> = MAP_CODEC.codec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, OfItem> = StreamCodec.composite(
                        Identifier.STREAM_CODEC, OfItem::id,
                        ItemStack.OPTIONAL_STREAM_CODEC, OfItem::stack,
                        ::OfItem
                    )
                }


                override fun type(): Holder<Type<OfItem>> = TemperatureChangeSourceTypes.ITEM

                override fun equals(other: Any?): Boolean = (this === other) || (other is OfItem
                        && id == other.id
                        && ItemStack.matches(stack, other.stack))

                override fun hashCode(): Int {
                    var result = id.hashCode()
                    result = 31 * result + stack.hashCode()

                    return result
                }

                override fun toString(): String = "Item[$id, $stack]"
            }


            data class OfBlock<BE : BlockEntity>(
                override val id: Identifier,
                val state: BlockStateReference,
                val entity: BlockEntityReference<BE>? = null
            ) : Source {


                companion object {


                    val MAP_CODEC: MapCodec<OfBlock<*>> = RecordCodecBuilder.mapCodec { it ->
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter { it.id },
                            BlockStateReference.CODEC.fieldOf("state").forGetter { it.state },
                            BlockEntityReference.CODEC.optionalFieldOf("entity", null).forGetter { it.entity }
                        )
                            .apply(it) { id, state, entity ->
                                OfBlock(
                                    id = id,
                                    state = state,
                                    entity = entity
                                )
                            }
                    }
                    val CODEC: Codec<OfBlock<*>> = MAP_CODEC.codec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, OfBlock<*>> = StreamCodec.composite(
                        Identifier.STREAM_CODEC, { it.id },
                        BlockStateReference.STREAM_CODEC, { it.state },
                        ByteBufCodecs.optional(BlockEntityReference.STREAM_CODEC), { Optional.ofNullable(it.entity) },
                        { id, state, entity ->
                            OfBlock(
                                id = id,
                                state = state,
                                entity = entity.orElse(null)
                            )
                        }
                    )


                    @Suppress("unchecked_cast")
                    fun <BE : BlockEntity> mapCodec(): MapCodec<OfBlock<BE>> = MAP_CODEC as MapCodec<OfBlock<BE>>

                    @Suppress("unchecked_cast")
                    fun <BE : BlockEntity> codec(): Codec<OfBlock<BE>> = CODEC as Codec<OfBlock<BE>>

                    @Suppress("unchecked_cast")
                    fun <BE : BlockEntity> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, OfBlock<BE>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, OfBlock<BE>>
                }


                override fun type(): Holder<Type<OfBlock<BE>>> = TemperatureChangeSourceTypes.block()

                override fun equals(other: Any?): Boolean = (this === other) || (other is OfBlock<*>
                        && id == other.id
                        && state == other.state
                        && entity == other.entity)

                override fun hashCode(): Int {
                    var result = id.hashCode()
                    result = 31 * result + state.hashCode()
                    result = 31 * result + entity.hashCode()

                    return result
                }

                override fun toString(): String = "Block[$id, $state, $entity]"
            }


            data class OfEntity<E : Entity>(
                override val id: Identifier,
                val entity: EntityReference<E>
            ) : Source {


                companion object {


                    @Suppress("unchecked_cast")
                    val MAP_CODEC: MapCodec<OfEntity<*>> = RecordCodecBuilder.mapCodec { it ->
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter{ it.id },
                            EntityReference.codec<Entity>().fieldOf("entity").forGetter{ it.entity as EntityReference<Entity> }
                        )
                            .apply(it, ::OfEntity)
                    }
                    val CODEC: Codec<OfEntity<*>> = MAP_CODEC.codec()
                    @Suppress("unchecked_cast")
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, OfEntity<*>> = StreamCodec.composite(
                        Identifier.STREAM_CODEC, { it.id },
                        EntityReference.streamCodec(), { it.entity as EntityReference<Entity> },
                        { id, entity ->
                            OfEntity(
                                id = id,
                                entity = entity
                            )
                        }
                    )


                    @Suppress("unchecked_cast")
                    fun <E : Entity> mapCodec(): MapCodec<OfEntity<E>> = MAP_CODEC as MapCodec<OfEntity<E>>

                    @Suppress("unchecked_cast")
                    fun <E : Entity> codec(): Codec<OfEntity<E>> = CODEC as Codec<OfEntity<E>>

                    @Suppress("unchecked_cast")
                    fun <E : Entity> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, OfEntity<E>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, OfEntity<E>>
                }


                override fun type(): Holder<Type<OfEntity<E>>> = TemperatureChangeSourceTypes.entity()

                override fun toString(): String = "Entity[$id, ${entity.uuid}]"
            }


            data class OfMobEffect(
                override val id: Identifier,
                val effect: MobEffectInstance
            ) : Source {


                companion object {

                    val MAP_CODEC: MapCodec<OfMobEffect> = RecordCodecBuilder.mapCodec {
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter(OfMobEffect::id),
                            MobEffectInstance.CODEC.fieldOf("effect").forGetter(OfMobEffect::effect)
                        )
                            .apply(it, ::OfMobEffect)
                    }
                    val CODEC: Codec<OfMobEffect> = MAP_CODEC.codec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, OfMobEffect> = StreamCodec.composite(
                        Identifier.STREAM_CODEC, OfMobEffect::id,
                        MobEffectInstance.STREAM_CODEC, OfMobEffect::effect,
                        ::OfMobEffect
                    )
                }


                override fun type(): Holder<Type<OfMobEffect>> = TemperatureChangeSourceTypes.MOB_EFFECT

                override fun toString(): String = "MobEffect[$id, $effect]"
            }


            data class OfWeather<W : Weather>(
                override val id: Identifier,
                val weather: W
            ) : Source {


                companion object {


                    @Suppress("unchecked_cast")
                    val MAP_CODEC: MapCodec<OfWeather<*>> = RecordCodecBuilder.mapCodec { it ->
                        it.group(
                            Identifier.CODEC.fieldOf("id").forGetter{ it.id },
                            Weather.CODEC.fieldOf("weather").forGetter{ it.weather }
                        )
                            .apply(it, ::OfWeather)
                    }
                    val CODEC: Codec<OfWeather<*>> = MAP_CODEC.codec()
                    @Suppress("unchecked_cast")
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, OfWeather<*>> = StreamCodec.composite(
                        Identifier.STREAM_CODEC, { it.id },
                        Weather.STREAM_CODEC, { it.weather },
                        { id, weather ->
                            OfWeather(
                                id = id,
                                weather = weather
                            )
                        }
                    )


                    @Suppress("unchecked_cast")
                    fun <W : Weather> mapCodec(): MapCodec<OfWeather<W>> = MAP_CODEC as MapCodec<OfWeather<W>>

                    @Suppress("unchecked_cast")
                    fun <W : Weather> codec(): Codec<OfWeather<W>> = CODEC as Codec<OfWeather<W>>

                    @Suppress("unchecked_cast")
                    fun <W : Weather> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, OfWeather<W>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, OfWeather<W>>
                }


                override fun type(): Holder<Type<OfWeather<W>>> = TemperatureChangeSourceTypes.weather()

                override fun equals(other: Any?): Boolean = (this === other) || (other is OfWeather<*>
                        && id == other.id
                        && weather == other.weather)

                override fun hashCode(): Int {
                    var result = id.hashCode()
                    result = 31 * result + weather.hashCode()

                    return result
                }

                override fun toString(): String = "Weather[$id, $weather]"
            }
        }


        data class Entry(
            val source: Source,
            val value: Change
        ) {


            companion object {

                val CODEC: Codec<Entry> = RecordCodecBuilder.create {
                    it.group(
                        Source.CODEC.fieldOf("source").forGetter(Entry::source),
                        Change.CODEC.fieldOf("entry").forGetter(Entry::value)
                    )
                        .apply(it, ::Entry)
                }
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Entry> = StreamCodec.composite(
                    Source.STREAM_CODEC, Entry::source,
                    Change.STREAM_CODEC, Entry::value,
                    ::Entry
                )
            }


            fun apply(t: Float): Float = value.apply(t)

            fun negative(): Boolean = value.negative()

            fun positive(): Boolean = value.positive()

            fun testFilter(filter: Filter): Boolean = value.testFilter(filter, this)

            fun applyProcessor(processor: Processor): Entry? = value.applyProcessor(processor, this)

            override fun toString(): String = "[$source, $value]"
        }


        interface Filter {


            companion object {

                @Suppress("unchecked_cast")
                val CODEC: Codec<Filter> = Type.CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
                @Suppress("unchecked_cast")
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Filter> = Type.STREAM_CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
            }


            fun type(): Holder<out Type<out Filter>>

            fun test(change: Entry): Boolean


            data class Type<F : Filter>(
                val id: ResourceKey<Type<F>>,
                val codec: MapCodec<F>,
                val streamCodec: StreamCodec<RegistryFriendlyByteBuf, F>
            ) {


                companion object {

                    val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.TEMPERATURE_CHANGE_FILTER_TYPE)
                    val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.TEMPERATURE_CHANGE_FILTER_TYPE)
                        .cast()
                    val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.TEMPERATURE_CHANGE_FILTER_TYPE.holderByNameCodec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.TEMPERATURE_CHANGE_FILTER_TYPE)


                    @Suppress("unchecked_cast")
                    fun <F : Filter> idCodec(): Codec<ResourceKey<Type<F>>> = ID_CODEC as Codec<ResourceKey<Type<F>>>

                    @Suppress("unchecked_cast")
                    fun <F : Filter> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<F>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<F>>>

                    @Suppress("unchecked_cast")
                    fun <F : Filter> codec(): Codec<Holder<Type<F>>> = CODEC as Codec<Holder<Type<F>>>

                    @Suppress("unchecked_cast")
                    fun <F : Filter> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<F>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<F>>>
                }


                override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                        && id.identifier() == other.id.identifier())

                override fun hashCode(): Int = id.identifier().hashCode()

                override fun toString(): String = id.identifier().toString()
            }


            object Negative : Filter {

                val MAP_CODEC: MapCodec<Negative> = MapCodec.unit(Negative)
                val CODEC: Codec<Negative> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Negative> = StreamCodec.unit(Negative)


                override fun type(): Holder<Type<Negative>> = TemperatureChangeFilterTypes.NEGATIVE

                override fun test(change: Entry): Boolean = change.positive()

                override fun toString(): String = "Negative"
            }


            object Positive : Filter {

                val MAP_CODEC: MapCodec<Positive> = MapCodec.unit(Positive)
                val CODEC: Codec<Positive> = MAP_CODEC.codec()
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Positive> = StreamCodec.unit(Positive)


                override fun type(): Holder<Type<Positive>> = TemperatureChangeFilterTypes.POSITIVE

                override fun test(change: Entry): Boolean = change.negative()

                override fun toString(): String = "Positive"
            }
        }


        interface Processor {


            companion object {

                @Suppress("unchecked_cast")
                val CODEC: Codec<Processor> = Type.CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().codec })
                @Suppress("unchecked_cast")
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Processor> = Type.STREAM_CODEC
                    .dispatch({ it.type() as Holder<Type<*>> }, { it.value().streamCodec })
            }


            fun type(): Holder<out Type<out Processor>>

            fun apply(change: Entry?): Entry?


            data class Type<P : Processor>(
                val id: ResourceKey<Type<P>>,
                val codec: MapCodec<P>,
                val streamCodec: StreamCodec<RegistryFriendlyByteBuf, P>
            ) {


                companion object {

                    val ID_CODEC: Codec<ResourceKey<Type<*>>> = ResourceKey.codec(FrostboundRegistryIds.TEMPERATURE_CHANGE_PROCESSOR_TYPE)
                    val ID_STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<*>>> = ResourceKey.streamCodec(FrostboundRegistryIds.TEMPERATURE_CHANGE_PROCESSOR_TYPE)
                        .cast()
                    val CODEC: Codec<Holder<Type<*>>> = FrostboundRegistries.TEMPERATURE_CHANGE_PROCESSOR_TYPE.holderByNameCodec()
                    val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Holder<Type<*>>> = ByteBufCodecs.holderRegistry(FrostboundRegistryIds.TEMPERATURE_CHANGE_PROCESSOR_TYPE)


                    @Suppress("unchecked_cast")
                    fun <P : Processor> idCodec(): Codec<ResourceKey<Type<P>>> = ID_CODEC as Codec<ResourceKey<Type<P>>>

                    @Suppress("unchecked_cast")
                    fun <P : Processor> idStreamCodec(): StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<P>>> = ID_STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Type<P>>>

                    @Suppress("unchecked_cast")
                    fun <P : Processor> codec(): Codec<Holder<Type<P>>> = CODEC as Codec<Holder<Type<P>>>

                    @Suppress("unchecked_cast")
                    fun <P : Processor> streamCodec(): StreamCodec<RegistryFriendlyByteBuf, Holder<Type<P>>> = STREAM_CODEC as StreamCodec<RegistryFriendlyByteBuf, Holder<Type<P>>>
                }


                override fun equals(other: Any?): Boolean = (this === other) || (other is Type<*>
                        && id.identifier() == other.id.identifier())

                override fun hashCode(): Int = id.identifier().hashCode()

                override fun toString(): String = id.identifier().toString()
            }
        }
    }


    data class Manager(
        private val temperature: Temperature,
        var min: Float = Float.MIN_VALUE,
        var max: Float = Float.MAX_VALUE,
        private val filters: HashMap<Change.Source, HashMap<Identifier, Change.Filter>>,
        private val processors: HashMap<Change.Source, HashMap<Identifier, Change.Processor>>
    ) {


        companion object {

            val CODEC: Codec<Manager> = RecordCodecBuilder.create { it ->
                it.group(
                    Temperature.CODEC.fieldOf("temperature").forGetter(Manager::temperature),
                    Codec.FLOAT.optionalFieldOf("min", Float.MIN_VALUE).forGetter(Manager::min),
                    Codec.FLOAT.optionalFieldOf("max", Float.MAX_VALUE).forGetter(Manager::max),
                    Codec.unboundedMap(
                        Change.Source.CODEC,
                        Codec.unboundedMap(Identifier.CODEC, Change.Filter.CODEC)
                            .xmap(::HashMap) { it.toMap() })
                        .xmap(::HashMap) { it.toMap() }
                            .fieldOf("filters").forGetter(Manager::filters),
                    Codec.unboundedMap(
                        Change.Source.CODEC,
                        Codec.unboundedMap(Identifier.CODEC, Change.Processor.CODEC)
                            .xmap(::HashMap) { it })
                        .xmap(::HashMap) { it.toMap() }
                        .fieldOf("processors").forGetter(Manager::processors)
                )
                    .apply(it, ::Manager)
            }
            val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Manager> = StreamCodec.composite(
                Temperature.STREAM_CODEC, Manager::temperature,
                ByteBufCodecs.FLOAT, Manager::min,
                ByteBufCodecs.FLOAT, Manager::max,
                ByteBufCodecs.map(
                    ::HashMap,
                    Change.Source.STREAM_CODEC,
                    ByteBufCodecs.map(
                        ::HashMap,
                        Identifier.STREAM_CODEC,
                        Change.Filter.STREAM_CODEC
                    )
                ), Manager::filters,
                ByteBufCodecs.map(
                    ::HashMap,
                    Change.Source.STREAM_CODEC,
                    ByteBufCodecs.map(
                        ::HashMap,
                        Identifier.STREAM_CODEC,
                        Change.Processor.STREAM_CODEC
                    )
                ), Manager::processors,
                ::Manager
            )
            private val SOURCE: Change.Source.Simple = Change.Source.Simple(
                id = Frostbound.id("manager_clamp")
            )
        }


        fun temperature(): Float = temperature.value

        fun change(change: Change.Entry, clientProvider: ClientProvider? = null) {
            for (entry in filters)
                for (filter in entry.value)
                    if (!change.testFilter(filter.value))
                        return

            var processed: Change.Entry? = change

            for (entry in processors)
                for (processor in entry.value)
                    processed = processed?.applyProcessor(processor.value)

            processed?.let { temperature.change(it) }
            val new = temperature()

            if (new < min)
                temperature.change(Change.Entry(SOURCE, Change.Set(min)))
            else if (new > max)
                temperature.change(Change.Entry(SOURCE, Change.Set(max)))

            clientProvider?.setClientTemperature(temperature())
        }

        fun addFilter(source: Change.Source, id: Identifier, filter: Change.Filter) {
            filters[source]?.put(id, filter)
        }

        fun addFilters(source: Change.Source, filters: HashMap<Identifier, Change.Filter>) {
            this.filters[source] = filters
        }

        fun removeFilter(source: Change.Source, id: Identifier) {
            filters[source]?.remove(id)
        }

        fun removeFilters(source: Change.Source) {
            filters.remove(source)
        }

        fun hasFilter(source: Change.Source, id: Identifier): Boolean = filters[source]?.containsKey(id) ?: false

        fun hasFilters(source: Change.Source): Boolean = filters.containsKey(source)

        fun addProcessor(source: Change.Source, id: Identifier, processor: Change.Processor) {
            processors[source]?.put(id, processor)
        }

        fun addProcessors(source: Change.Source, processors: HashMap<Identifier, Change.Processor>) {
            this.processors[source] = processors
        }

        fun hasProcessor(source: Change.Source, id: Identifier): Boolean = processors[source]?.containsKey(id) ?: false

        fun hasProcessors(source: Change.Source): Boolean = processors.containsKey(source)

        fun removeProcessor(source: Change.Source, id: Identifier) {
            processors[source]?.remove(id)
        }

        fun removeProcessors(source: Change.Source) {
            processors.remove(source)
        }

        override fun equals(other: Any?): Boolean = (this === other) || (other is Manager
                && temperature == other.temperature
                && min == other.min
                && max == other.max
                && filters == other.filters
                && processors == other.processors)

        override fun hashCode(): Int {
            var result = temperature.hashCode()
            result = 31 * result + min.hashCode()
            result = 31 * result + max.hashCode()
            result = 31 * result + filters.hashCode()
            result = 31 * result + processors.hashCode()

            return result
        }

        override fun toString(): String = "[$temperature, $min, $max, $filters, $processors]"


        interface Provider {


            fun frostbound_temperatureManager(): Manager

            fun frostbound_createTemperature(): Temperature
        }


        data class Data(
            val value: Manager
        ) {


            companion object {

                val CODEC: Codec<Data> = Manager.CODEC
                    .xmap(::Data, Data::value)
                val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, Data> = Manager.STREAM_CODEC
                    .map(::Data, Data::value)
            }


            override fun toString(): String = value.toString()
        }
    }


    interface ClientProvider {


        fun frostbound_clientTemperature(): Float

        fun frostbound_setClientTemperature(value: Float)
    }


    data class ClientData(
        val value: Float
    ) {


        companion object {

            val DEFAULT = ClientData(0.0F)
            val CODEC: Codec<ClientData> = Codec.FLOAT
                .xmap(::ClientData, ClientData::value)
            val STREAM_CODEC: StreamCodec<FriendlyByteBuf, ClientData> = ByteBufCodecs.FLOAT
                .map(::ClientData, ClientData::value)
                .cast()
        }


        override fun toString(): String = "$value"
    }
}


interface TemperatureManagerProviderMixinImpl : Temperature.Manager.Provider {


    override fun frostbound_temperatureManager(): Temperature.Manager {
        throw AssertionError("Implemented in mixin.")
    }

    override fun frostbound_createTemperature(): Temperature {
        throw AssertionError("Implemented in mixin.")
    }
}


interface ClientTemperatureProviderMixinImpl : Temperature.ClientProvider {


    override fun frostbound_clientTemperature(): Float {
        throw AssertionError("Implemented in mixin.")
    }

    override fun frostbound_setClientTemperature(value: Float) {
        throw AssertionError("Implemented in mixin.")
    }
}
