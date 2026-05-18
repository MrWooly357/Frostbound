package net.mrwooly357.frostbound.util

import net.minecraft.core.Holder
import net.minecraft.core.registries.Registries
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.block.entity.BlockEntityType

object FrostboundExtraStreamCodecs {

    val BLOCK_ENTITY_TYPE: StreamCodec<RegistryFriendlyByteBuf, Holder<BlockEntityType<*>>> = ByteBufCodecs.holderRegistry(Registries.BLOCK_ENTITY_TYPE)
    val BIOME_ID: StreamCodec<RegistryFriendlyByteBuf, ResourceKey<Biome>> = ResourceKey.streamCodec(Registries.BIOME)
        .cast()
}
