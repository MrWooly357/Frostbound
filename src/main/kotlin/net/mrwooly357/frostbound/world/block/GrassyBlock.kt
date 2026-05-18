package net.mrwooly357.frostbound.world.block

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.util.RandomSource
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SnowyBlock
import net.minecraft.world.level.block.state.BlockState
import net.mrwooly357.frostbound.util.FrostboundBlockTags

abstract class GrassyBlock(
    properties: Properties,
    val baseBlock: ResourceKey<out Block>
) : SnowyBlock(properties) {


    abstract override fun codec(): MapCodec<out GrassyBlock>

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        val stateAbove = level.getBlockState(pos.above())

        if ((stateAbove.isFaceSturdy(level, pos, Direction.DOWN) && !stateAbove.`is`(FrostboundBlockTags.DOES_NOT_DESTROY_GRASSY_BLOCKS)) || stateAbove.fluidState.isFull)
            level.setBlockAndUpdate(pos, level.registryAccess().lookupOrThrow(Registries.BLOCK).get(baseBlock.cast(Registries.BLOCK).orElseThrow()).orElseThrow().value().defaultBlockState())
    }

    override fun frostbound_hasCustomStepSound(): Boolean = true

    override fun frostbound_customStepSound(): SoundEvent = SoundEvents.GRASS_STEP
}
