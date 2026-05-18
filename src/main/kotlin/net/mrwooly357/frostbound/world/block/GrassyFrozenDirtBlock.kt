package net.mrwooly357.frostbound.world.block

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec

class GrassyFrozenDirtBlock(
    properties: Properties
) : GrassyBlock(properties, FrostboundBlockIds.FROZEN_DIRT) {


    companion object {

        val MAP_CODEC: MapCodec<GrassyFrozenDirtBlock> = simpleCodec(::GrassyFrozenDirtBlock)
        val CODEC: Codec<GrassyFrozenDirtBlock> = MAP_CODEC.codec()
    }


    override fun codec(): MapCodec<GrassyFrozenDirtBlock> = MAP_CODEC
}
