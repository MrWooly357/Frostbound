package net.mrwooly357.frostbound.world.block.state

import com.mojang.serialization.Codec
import net.minecraft.core.BlockPos
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.state.BlockState

class BlockStateReference(
    val pos: BlockPos
) {

    private var cache: BlockState? = null

    constructor(
        pos: BlockPos,
        state: BlockState
    ) : this(
        pos = pos
    ) {
        cache = state
    }


    companion object {

        val CODEC: Codec<BlockStateReference> = BlockPos.CODEC
            .xmap(::BlockStateReference, BlockStateReference::pos)
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, BlockStateReference> = BlockPos.STREAM_CODEC
            .map(::BlockStateReference, BlockStateReference::pos)
            .cast()
    }


    fun get(level: Level): BlockState {
        if (cache == null)
            cache = level.getBlockState(pos)

        return cache!!
    }

    fun clearCache() {
        cache = null
    }

    override fun equals(other: Any?): Boolean = (this === other) || (other is BlockStateReference
            && pos == other.pos)

    override fun hashCode(): Int = pos.hashCode()

    override fun toString(): String = "BlockState[$pos]"
}
