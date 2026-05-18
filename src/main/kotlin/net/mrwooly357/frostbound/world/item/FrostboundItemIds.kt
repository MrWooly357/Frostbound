package net.mrwooly357.frostbound.world.item

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.DoubleHighBlockItem
import net.minecraft.world.item.Item
import net.mrwooly357.frostbound.Frostbound

object FrostboundItemIds {

    val FROZEN_DIRT: ResourceKey<BlockItem> = of("frozen_dirt")
    val GRASSY_FROZEN_DIRT: ResourceKey<BlockItem> = of("grassy_frozen_dirt")
    val PERMAFROST: ResourceKey<BlockItem> = of("permafrost")
    val GRASSY_PERMAFROST: ResourceKey<BlockItem> = of("grassy_permafrost")
    val PERMAFROST_COAL_ORE: ResourceKey<BlockItem> = of("permafrost_coal_ore")
    val PERMAFROST_COPPER_ORE: ResourceKey<BlockItem> = of("permafrost_copper_ore")
    val PERMAFROST_IRON_ORE: ResourceKey<BlockItem> = of("permafrost_iron_ore")
    val PERMAFROST_GOLD_ORE: ResourceKey<BlockItem> = of("permafrost_gold_ore")
    val PERMAFROST_LAPIS_LAZULI_ORE: ResourceKey<BlockItem> = of("permafrost_lapis_lazuli_ore")
    val PERMAFROST_REDSTONE_ORE: ResourceKey<BlockItem> = of("permafrost_redstone_ore")
    val PERMAFROST_EMERALD_ORE: ResourceKey<BlockItem> = of("permafrost_emerald_ore")
    val PERMAFROST_DIAMOND_ORE: ResourceKey<BlockItem> = of("permafrost_diamond_ore")
    val SNOWFIR_LOG: ResourceKey<BlockItem> = of("snowfir_log")
    val SNOWFIR_WOOD: ResourceKey<BlockItem> = of("snowfir_wood")
    val STRIPPED_SNOWFIR_LOG: ResourceKey<BlockItem> = of("stripped_snowfir_log")
    val STRIPPED_SNOWFIR_WOOD: ResourceKey<BlockItem> = of("stripped_snowfir_wood")
    val SNOWFIR_PLANKS: ResourceKey<BlockItem> = of("snowfir_planks")
    val SNOWFIR_STAIRS: ResourceKey<BlockItem> = of("snowfir_stairs")
    val SNOWFIR_SLAB: ResourceKey<BlockItem> = of("snowfir_slab")
    val SNOWFIR_FENCE: ResourceKey<BlockItem> = of("snowfir_fence")
    val SNOWFIR_FENCE_GATE: ResourceKey<BlockItem> = of("snowfir_fence_gate")
    val SNOWFIR_DOOR: ResourceKey<DoubleHighBlockItem> = of("snowfir_door")
    val SNOWFIR_TRAPDOOR: ResourceKey<BlockItem> = of("snowfir_trapdoor")
    val SNOWFIR_PRESSURE_PLATE: ResourceKey<BlockItem> = of("snowfir_pressure_plate")
    val SNOWFIR_BUTTON: ResourceKey<BlockItem> = of("snowfir_button")
    val SNOWFIR_LEAVES: ResourceKey<BlockItem> = of("snowfir_leaves")
    val ALCHEMY_CAULDRON: ResourceKey<BlockItem> = of("alchemy_cauldron")


    @Suppress("unchecked_cast")
    private fun <I : Item> of(id: String): ResourceKey<I> = ResourceKey.create(Registries.ITEM, Frostbound.id(id)) as ResourceKey<I>
}
