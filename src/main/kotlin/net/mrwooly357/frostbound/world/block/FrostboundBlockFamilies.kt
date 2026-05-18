package net.mrwooly357.frostbound.world.block

import net.minecraft.core.Holder
import net.minecraft.data.BlockFamilies
import net.minecraft.data.BlockFamily
import net.minecraft.world.level.block.Block

object FrostboundBlockFamilies {

    val SNOWFIR_PLANKS: BlockFamily = register(
        FrostboundBlocks.SNOWFIR_PLANKS,
        {
            it
                .button(FrostboundBlocks.SNOWFIR_BUTTON.value())
                .door(FrostboundBlocks.SNOWFIR_DOOR.value())
                .fence(FrostboundBlocks.SNOWFIR_FENCE.value())
                .fenceGate(FrostboundBlocks.SNOWFIR_FENCE_GATE.value())
                .slab(FrostboundBlocks.SNOWFIR_SLAB.value())
                .stairs(FrostboundBlocks.SNOWFIR_STAIRS.value())
                .pressurePlate(FrostboundBlocks.SNOWFIR_PRESSURE_PLATE.value())
                .trapdoor(FrostboundBlocks.SNOWFIR_TRAPDOOR.value())
                .recipeGroupPrefix("wooden")
                .recipeUnlockedBy("has_planks")
        }
    )


    private fun register(block: Holder<out Block>, builder: (BlockFamily.Builder) -> BlockFamily.Builder): BlockFamily = builder(BlockFamilies.familyBuilder(block.value())).family
}
