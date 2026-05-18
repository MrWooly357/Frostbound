package net.mrwooly357.frostbound.world.block

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.block.*
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.alchemy.AlchemyCauldronBlock

object FrostboundBlockIds {

    val FROZEN_DIRT: ResourceKey<Block> = of("frozen_dirt")
    val GRASSY_FROZEN_DIRT: ResourceKey<GrassyFrozenDirtBlock> = of("grassy_frozen_dirt")
    val PERMAFROST: ResourceKey<Block> = of("permafrost")
    val GRASSY_PERMAFROST: ResourceKey<GrassyPermafrostBlock> = of("grassy_permafrost")
    val PERMAFROST_COAL_ORE: ResourceKey<DropExperienceBlock> = of("permafrost_coal_ore")
    val PERMAFROST_COPPER_ORE: ResourceKey<Block> = of("permafrost_copper_ore")
    val PERMAFROST_IRON_ORE: ResourceKey<Block> = of("permafrost_iron_ore")
    val PERMAFROST_GOLD_ORE: ResourceKey<Block> = of("permafrost_gold_ore")
    val PERMAFROST_LAPIS_LAZULI_ORE: ResourceKey<DropExperienceBlock> = of("permafrost_lapis_lazuli_ore")
    val PERMAFROST_REDSTONE_ORE: ResourceKey<RedStoneOreBlock> = of("permafrost_redstone_ore")
    val PERMAFROST_EMERALD_ORE: ResourceKey<DropExperienceBlock> = of("permafrost_emerald_ore")
    val PERMAFROST_DIAMOND_ORE: ResourceKey<DropExperienceBlock> = of("permafrost_diamond_ore")
    val SNOWFIR_LOG: ResourceKey<RotatedPillarBlock> = of("snowfir_log")
    val SNOWFIR_WOOD: ResourceKey<RotatedPillarBlock> = of("snowfir_wood")
    val STRIPPED_SNOWFIR_LOG: ResourceKey<RotatedPillarBlock> = of("stripped_snowfir_log")
    val STRIPPED_SNOWFIR_WOOD: ResourceKey<RotatedPillarBlock> = of("stripped_snowfir_wood")
    val SNOWFIR_PLANKS: ResourceKey<Block> = of("snowfir_planks")
    val SNOWFIR_STAIRS: ResourceKey<StairBlock> = of("snowfir_stairs")
    val SNOWFIR_SLAB: ResourceKey<SlabBlock> = of("snowfir_slab")
    val SNOWFIR_FENCE: ResourceKey<FenceBlock> = of("snowfir_fence")
    val SNOWFIR_FENCE_GATE: ResourceKey<FenceGateBlock> = of("snowfir_fence_gate")
    val SNOWFIR_DOOR: ResourceKey<DoorBlock> = of("snowfir_door")
    val SNOWFIR_TRAPDOOR: ResourceKey<TrapDoorBlock> = of("snowfir_trapdoor")
    val SNOWFIR_PRESSURE_PLATE: ResourceKey<PressurePlateBlock> = of("snowfir_pressure_plate")
    val SNOWFIR_BUTTON: ResourceKey<ButtonBlock> = of("snowfir_button")
    val SNOWFIR_LEAVES: ResourceKey<UntintedParticleLeavesBlock> = of("snowfir_leaves")
    val SNOWFIR_SAPLING: ResourceKey<SaplingBlock> = of("snowfir_sapling")
    val ALCHEMY_CAULDRON: ResourceKey<AlchemyCauldronBlock> = of("alchemy_cauldron")


    @Suppress("unchecked_cast")
    private fun <B : Block> of(id: String): ResourceKey<B> = ResourceKey.create(Registries.BLOCK, Frostbound.id(id)) as ResourceKey<B>
}
