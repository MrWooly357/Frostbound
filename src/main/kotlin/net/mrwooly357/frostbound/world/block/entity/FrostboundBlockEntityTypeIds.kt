package net.mrwooly357.frostbound.world.block.entity

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.entity.alchemy.AlchemyCauldronBlockEntity

object FrostboundBlockEntityTypeIds {

    val ALCHEMY_CAULDRON: ResourceKey<BlockEntityType<AlchemyCauldronBlockEntity>> = of("alchemy_cauldron")


    @Suppress("unchecked_cast")
    private fun <BE : BlockEntity> of(id: String): ResourceKey<BlockEntityType<BE>> = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE, Frostbound.id(id)) as ResourceKey<BlockEntityType<BE>>
}
