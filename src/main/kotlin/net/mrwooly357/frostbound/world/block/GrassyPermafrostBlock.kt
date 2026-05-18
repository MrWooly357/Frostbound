package net.mrwooly357.frostbound.world.block

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec

class GrassyPermafrostBlock(
    properties: Properties
) : GrassyBlock(properties, FrostboundBlockIds.PERMAFROST) {


    companion object {

        val MAP_CODEC: MapCodec<GrassyPermafrostBlock> = simpleCodec(::GrassyPermafrostBlock)
        val CODEC: Codec<GrassyPermafrostBlock> = MAP_CODEC.codec()
    }


    override fun codec(): MapCodec<GrassyPermafrostBlock> = MAP_CODEC
}
