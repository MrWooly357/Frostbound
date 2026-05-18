package net.mrwooly357.frostbound.world.block.entity

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.BlockPos
import net.minecraft.core.Holder
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType
import net.mrwooly357.frostbound.util.FrostboundExtraCodecs
import net.mrwooly357.frostbound.util.FrostboundExtraStreamCodecs

class BlockEntityReference<BE : BlockEntity>(
    val pos: BlockPos,
    val type: Holder<BlockEntityType<BE>>
) {

    private var cache: BE? = null

    @Suppress("unchecked_cast")
    constructor(
        pos: BlockPos,
        entity: BE
    ) : this(
        pos = pos,
        type = entity.typeHolder() as Holder<BlockEntityType<BE>>
    ) {
        cache = entity
    }


    companion object {


        @Suppress("unchecked_cast")
        val CODEC: Codec<BlockEntityReference<*>> = RecordCodecBuilder.create { it ->
            it.group(
                BlockPos.CODEC.fieldOf("pos").forGetter { it.pos },
                FrostboundExtraCodecs.BLOCK_ENTITY_TYPE.fieldOf("type").forGetter { it.type as Holder<BlockEntityType<*>> }
            )
                .apply(it) { pos, type -> BlockEntityReference(pos, type as Holder<BlockEntityType<BlockEntity>>) }
        }
        @Suppress("unchecked_cast")
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, BlockEntityReference<*>> = StreamCodec.composite(
            BlockPos.STREAM_CODEC, { it.pos },
            FrostboundExtraStreamCodecs.BLOCK_ENTITY_TYPE, { it.type as Holder<BlockEntityType<*>> },
            { pos, type -> BlockEntityReference(pos, type as Holder<BlockEntityType<BlockEntity>>) }
        )
    }


    fun get(level: Level): BE {
        if (cache == null)
            cache = level.getBlockEntity(pos, type.value()).orElseThrow()

        return cache!!
    }

    fun clearCache() {
        cache = null
    }

    override fun equals(
        other: Any?
    ): Boolean = (this === other) || (other is BlockEntityReference<*>
            && pos == other.pos
            && type.unwrapKey() == other.type.unwrapKey())

    override fun hashCode(): Int {
        var result = pos.hashCode()
        result = 31 * result + type.hashCode()

        return result
    }

    override fun toString(): String = "BlockEntity[$pos, $type]"
}
