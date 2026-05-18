package net.mrwooly357.frostbound.util

import net.minecraft.core.registries.Registries
import net.minecraft.tags.TagKey
import net.minecraft.world.level.block.Block
import net.mrwooly357.frostbound.Frostbound

object FrostboundBlockTags {

    val SNOWFIR_LOGS: TagKey<Block> = of("snowfir_logs")
    val DOES_NOT_DESTROY_GRASSY_BLOCKS: TagKey<Block> = of("does_not_destroy_grassy_blocks")


    @Suppress("unchecked_cast")
    private fun <B : Block> of(id: String): TagKey<B> = TagKey.create(Registries.BLOCK, Frostbound.id(id)) as TagKey<B>
}
