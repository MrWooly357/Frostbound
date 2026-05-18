package net.mrwooly357.frostbound.world.block.entity

import net.fabricmc.fabric.api.`object`.builder.v1.block.entity.FabricBlockEntityTypeBuilder
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import net.mrwooly357.frostbound.world.block.entity.alchemy.AlchemyCauldronBlockEntity

object FrostboundBlockEntityTypes {

    val ALCHEMY_CAULDRON: Holder<BlockEntityType<AlchemyCauldronBlockEntity>> = register(
        FrostboundBlockEntityTypeIds.ALCHEMY_CAULDRON,
        ::AlchemyCauldronBlockEntity,
        FrostboundBlocks.ALCHEMY_CAULDRON
    )


    @Suppress("unchecked_cast")
    private fun <BE : BlockEntity> register(
        id: ResourceKey<BlockEntityType<BE>>,
        factory: FabricBlockEntityTypeBuilder.Factory<BE>,
        vararg blocks: Holder<out Block>
    ): Holder<BlockEntityType<BE>> = Registry.registerForHolder(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        id as ResourceKey<BlockEntityType<*>>,
        FabricBlockEntityTypeBuilder.create(factory, *(blocks.map { holder -> holder.value() }.toTypedArray()))
            .build()
    )
}
