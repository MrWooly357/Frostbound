package net.mrwooly357.frostbound.world.block.alchemy

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.util.RandomSource
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.ScheduledTickAccess
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SimpleWaterloggedBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.level.material.FluidState
import net.minecraft.world.level.material.Fluids
import net.mrwooly357.frostbound.world.block.entity.alchemy.AlchemyCauldronBlockEntity
import net.mrwooly357.frostbound.world.block.state.FrostboundBlockStateProperties

class AlchemyCauldronBlock(
    properties: Properties
) : BaseEntityBlock(properties), SimpleWaterloggedBlock {

    init {
        registerDefaultState(
            defaultBlockState()
                .setValue(LIGHT_LEVEL, 0)
                .setValue(WATERLOGGED, false)
        )
    }


    companion object {

        val MAP_CODEC: MapCodec<AlchemyCauldronBlock> = simpleCodec(::AlchemyCauldronBlock)
        val LIGHT_LEVEL: IntegerProperty = FrostboundBlockStateProperties.LIGHT_LEVEL
        val WATERLOGGED: BooleanProperty = BlockStateProperties.WATERLOGGED


        fun lightLevel(state: BlockState): Int = state.getValue(LIGHT_LEVEL)
    }


    override fun codec(): MapCodec<AlchemyCauldronBlock> = MAP_CODEC

    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
        AlchemyCauldronBlockEntity(
            pos = pos,
            state = state
        )

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        super.createBlockStateDefinition(builder)

        builder.add(LIGHT_LEVEL, WATERLOGGED)
    }

    override fun getStateForPlacement(context: BlockPlaceContext): BlockState? {
        return super.getStateForPlacement(context)
            ?.setValue(WATERLOGGED, context.level.getFluidState(context.clickedPos).`is`(Fluids.WATER))
    }

    override fun updateShape(
        state: BlockState,
        level: LevelReader,
        ticks: ScheduledTickAccess,
        pos: BlockPos,
        directionToNeighbour: Direction,
        neighbourPos: BlockPos,
        neighbourState: BlockState,
        random: RandomSource
    ): BlockState {
        if (state.getValue(WATERLOGGED))
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level))

        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random)
    }

    override fun getFluidState(state: BlockState): FluidState {
        return if (state.getValue(WATERLOGGED))
            Fluids.WATER.getSource(false)
        else
            super.getFluidState(state)
    }
}
