package net.mrwooly357.frostbound.world.temperature

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object TemperatureChangeProcessorTypes {


    @Suppress("unchecked_cast")
    private fun <P : Temperature.Change.Processor> register(
        id: ResourceKey<Temperature.Change.Processor.Type<P>>,
        codec: MapCodec<P>,
        streamCodec: StreamCodec<RegistryFriendlyByteBuf, P>
    ): Holder<Temperature.Change.Processor.Type<P>> = Registry.registerForHolder(
        FrostboundRegistries.TEMPERATURE_CHANGE_PROCESSOR_TYPE as Registry<Temperature.Change.Processor.Type<Temperature.Change.Processor>>,
        id as ResourceKey<Temperature.Change.Processor.Type<Temperature.Change.Processor>>,
        Temperature.Change.Processor.Type(
            id = id,
            codec = codec,
            streamCodec = streamCodec
        ) as Temperature.Change.Processor.Type<Temperature.Change.Processor>
    ) as Holder<Temperature.Change.Processor.Type<P>>
}
