package net.mrwooly357.frostbound.world.item

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.DoubleHighBlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.mrwooly357.frostbound.world.block.FrostboundBlocks

object FrostboundItems {

    val FROZEN_DIRT: Holder<BlockItem> = registerBlock(FrostboundItemIds.FROZEN_DIRT, FrostboundBlocks.FROZEN_DIRT)
    val GRASSY_FROZEN_DIRT: Holder<BlockItem> = registerBlock(FrostboundItemIds.GRASSY_FROZEN_DIRT, FrostboundBlocks.GRASSY_FROZEN_DIRT)
    val PERMAFROST: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST, FrostboundBlocks.PERMAFROST)
    val GRASSY_PERMAFROST: Holder<BlockItem> = registerBlock(FrostboundItemIds.GRASSY_PERMAFROST, FrostboundBlocks.GRASSY_PERMAFROST)
    val PERMAFROST_COAL_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_COAL_ORE, FrostboundBlocks.PERMAFROST_COAL_ORE)
    val PERMAFROST_COPPER_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_COPPER_ORE, FrostboundBlocks.PERMAFROST_COPPER_ORE)
    val PERMAFROST_IRON_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_IRON_ORE, FrostboundBlocks.PERMAFROST_IRON_ORE)
    val PERMAFROST_GOLD_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_GOLD_ORE, FrostboundBlocks.PERMAFROST_GOLD_ORE)
    val PERMAFROST_LAPIS_LAZULI_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_LAPIS_LAZULI_ORE, FrostboundBlocks.PERMAFROST_LAPIS_LAZULI_ORE)
    val PERMAFROST_REDSTONE_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_REDSTONE_ORE, FrostboundBlocks.PERMAFROST_REDSTONE_ORE)
    val PERMAFROST_EMERALD_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_EMERALD_ORE, FrostboundBlocks.PERMAFROST_EMERALD_ORE)
    val PERMAFROST_DIAMOND_ORE: Holder<BlockItem> = registerBlock(FrostboundItemIds.PERMAFROST_DIAMOND_ORE, FrostboundBlocks.PERMAFROST_DIAMOND_ORE)
    val SNOWFIR_LOG: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_LOG, FrostboundBlocks.SNOWFIR_LOG)
    val SNOWFIR_WOOD: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_WOOD, FrostboundBlocks.SNOWFIR_WOOD)
    val STRIPPED_SNOWFIR_LOG: Holder<BlockItem> = registerBlock(FrostboundItemIds.STRIPPED_SNOWFIR_LOG, FrostboundBlocks.STRIPPED_SNOWFIR_LOG)
    val STRIPPED_SNOWFIR_WOOD: Holder<BlockItem> = registerBlock(FrostboundItemIds.STRIPPED_SNOWFIR_WOOD, FrostboundBlocks.STRIPPED_SNOWFIR_WOOD)
    val SNOWFIR_PLANKS: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_PLANKS, FrostboundBlocks.SNOWFIR_PLANKS)
    val SNOWFIR_STAIRS: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_STAIRS, FrostboundBlocks.SNOWFIR_STAIRS)
    val SNOWFIR_SLAB: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_SLAB, FrostboundBlocks.SNOWFIR_SLAB)
    val SNOWFIR_FENCE: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_FENCE, FrostboundBlocks.SNOWFIR_FENCE)
    val SNOWFIR_FENCE_GATE: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_FENCE_GATE, FrostboundBlocks.SNOWFIR_FENCE_GATE)
    val SNOWFIR_DOOR: Holder<DoubleHighBlockItem> = registerDoubleHighBlock(FrostboundItemIds.SNOWFIR_DOOR, FrostboundBlocks.SNOWFIR_DOOR)
    val SNOWFIR_TRAPDOOR: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_TRAPDOOR, FrostboundBlocks.SNOWFIR_TRAPDOOR)
    val SNOWFIR_PRESSURE_PLATE: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_PRESSURE_PLATE, FrostboundBlocks.SNOWFIR_PRESSURE_PLATE)
    val SNOWFIR_BUTTON: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_BUTTON, FrostboundBlocks.SNOWFIR_BUTTON)
    val SNOWFIR_LEAVES: Holder<BlockItem> = registerBlock(FrostboundItemIds.SNOWFIR_LEAVES, FrostboundBlocks.SNOWFIR_LEAVES)
    val ALCHEMY_CAULDRON: Holder<BlockItem> = registerBlock(FrostboundItemIds.ALCHEMY_CAULDRON, FrostboundBlocks.ALCHEMY_CAULDRON)


    private fun <B : Block> registerBlock(id: ResourceKey<BlockItem>, block: Holder<B>): Holder<BlockItem> = registerBlock(id, block, ::BlockItem, Item.Properties().useBlockDescriptionPrefix())

    private fun <B : Block> registerDoubleHighBlock(id: ResourceKey<DoubleHighBlockItem>, block: Holder<B>): Holder<DoubleHighBlockItem> =
        registerBlock(id, block, ::DoubleHighBlockItem, Item.Properties().useBlockDescriptionPrefix())

    private fun <I : BlockItem, B : Block> registerBlock(id: ResourceKey<I>, block: Holder<B>, factory: (block: B, properties: Item.Properties) -> I, properties: Item.Properties): Holder<I> =
        register(id, { properties -> factory(block.value(), properties) }, properties)

    @Suppress("unchecked_cast")
    private fun <I : Item> register(id: ResourceKey<I>, factory: (properties: Item.Properties) -> I, properties: Item.Properties): Holder<I> =
        Registry.registerForHolder(BuiltInRegistries.ITEM, id as ResourceKey<Item>, factory(properties.setId(id)))
}
