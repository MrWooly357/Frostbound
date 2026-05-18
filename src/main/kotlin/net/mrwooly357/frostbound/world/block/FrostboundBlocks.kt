package net.mrwooly357.frostbound.world.block

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.particles.ColorParticleOption
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.util.ARGB
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.entity.EntityType
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument
import net.minecraft.world.level.material.MapColor
import net.minecraft.world.level.material.PushReaction
import net.mrwooly357.frostbound.world.block.alchemy.AlchemyCauldronBlock
import net.mrwooly357.frostbound.world.block.state.property.FrostboundBlockSetTypes
import net.mrwooly357.frostbound.world.block.state.property.FrostboundWoodTypes
import java.util.function.ToIntFunction

object FrostboundBlocks {

    val FROZEN_DIRT: Holder<Block> = register(
        FrostboundBlockIds.FROZEN_DIRT,
        ::Block,
        BlockBehaviour.Properties.of()
                .mapColor(MapColor.TERRACOTTA_BROWN)
            .sound(SoundType.GRAVEL)
            .requiresCorrectToolForDrops()
            .destroyTime(1.0F)
            .explosionResistance(1.0F)
    )
    val GRASSY_FROZEN_DIRT: Holder<GrassyFrozenDirtBlock> = register(
        FrostboundBlockIds.GRASSY_FROZEN_DIRT,
        ::GrassyFrozenDirtBlock,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.GRASS)
            .sound(SoundType.GRAVEL)
            .randomTicks()
            .requiresCorrectToolForDrops()
            .destroyTime(1.0F)
            .explosionResistance(1.0F)
    )
    val PERMAFROST: Holder<Block> = register(
        FrostboundBlockIds.PERMAFROST,
        ::Block,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .sound(SoundType.TUFF)
            .requiresCorrectToolForDrops()
            .destroyTime(2.5F)
            .explosionResistance(2.5F)
            .instrument(NoteBlockInstrument.BASEDRUM)
    )
    val GRASSY_PERMAFROST: Holder<GrassyPermafrostBlock> = register(
        FrostboundBlockIds.GRASSY_PERMAFROST,
        ::GrassyPermafrostBlock,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.GRASS)
            .sound(SoundType.TUFF)
            .randomTicks()
            .requiresCorrectToolForDrops()
            .destroyTime(2.5F)
            .explosionResistance(2.5F)
    )
    val PERMAFROST_COAL_ORE: Holder<DropExperienceBlock> = register(
        FrostboundBlockIds.PERMAFROST_COAL_ORE,
        { DropExperienceBlock(UniformInt.of(0, 2), it) },
        permafrostOreProperties()
    )
    val PERMAFROST_COPPER_ORE: Holder<Block> = register(
        FrostboundBlockIds.PERMAFROST_COPPER_ORE,
        ::Block,
        permafrostOreProperties()
    )
    val PERMAFROST_IRON_ORE: Holder<Block> = register(
        FrostboundBlockIds.PERMAFROST_IRON_ORE,
        ::Block,
        permafrostOreProperties()
    )
    val PERMAFROST_GOLD_ORE: Holder<Block> = register(
        FrostboundBlockIds.PERMAFROST_GOLD_ORE,
        ::Block,
        permafrostOreProperties()
    )
    val PERMAFROST_LAPIS_LAZULI_ORE: Holder<DropExperienceBlock> = register(
        FrostboundBlockIds.PERMAFROST_LAPIS_LAZULI_ORE,
        { DropExperienceBlock(UniformInt.of(2, 5), it) },
        permafrostOreProperties()
    )
    val PERMAFROST_REDSTONE_ORE: Holder<RedStoneOreBlock> = register(
        FrostboundBlockIds.PERMAFROST_REDSTONE_ORE,
        ::RedStoneOreBlock,
        permafrostOreProperties()
            .lightLevel(light(9))
            .randomTicks()
    )
    val PERMAFROST_EMERALD_ORE: Holder<DropExperienceBlock> = register(
        FrostboundBlockIds.PERMAFROST_EMERALD_ORE,
        { DropExperienceBlock(UniformInt.of(3, 7), it) },
        permafrostOreProperties()
    )
    val PERMAFROST_DIAMOND_ORE: Holder<DropExperienceBlock> = register(
        FrostboundBlockIds.PERMAFROST_DIAMOND_ORE,
        { DropExperienceBlock(UniformInt.of(3, 7), it) },
        permafrostOreProperties()
    )
    val SNOWFIR_LOG: Holder<RotatedPillarBlock> = register(
        FrostboundBlockIds.SNOWFIR_LOG,
        ::RotatedPillarBlock,
        BlockBehaviour.Properties.of()
            .mapColor { state -> if (state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y) MapColor.COLOR_LIGHT_BLUE else MapColor.COLOR_LIGHT_GRAY }
            .sound(SoundType.WOOD)
            .destroyTime(3.0F)
            .explosionResistance(3.0F)
            .instrument(NoteBlockInstrument.BASS)
    )
    val SNOWFIR_WOOD: Holder<RotatedPillarBlock> = register(
        FrostboundBlockIds.SNOWFIR_WOOD,
        ::RotatedPillarBlock,
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_LOG.value())
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
    )
    val STRIPPED_SNOWFIR_LOG: Holder<RotatedPillarBlock> = register(
        FrostboundBlockIds.STRIPPED_SNOWFIR_LOG,
        ::RotatedPillarBlock,
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_LOG.value())
            .mapColor(MapColor.COLOR_LIGHT_BLUE)
    )
    val STRIPPED_SNOWFIR_WOOD: Holder<RotatedPillarBlock> = register(
        FrostboundBlockIds.STRIPPED_SNOWFIR_WOOD,
        ::RotatedPillarBlock,
        BlockBehaviour.Properties.ofFullCopy(STRIPPED_SNOWFIR_LOG.value())
    )
    val SNOWFIR_PLANKS: Holder<Block> = register(
        FrostboundBlockIds.SNOWFIR_PLANKS,
        ::Block,
        BlockBehaviour.Properties.of()
            .mapColor(STRIPPED_SNOWFIR_LOG.value().defaultMapColor())
            .sound(SoundType.WOOD)
            .destroyTime(3.0F)
            .explosionResistance(4.0F)
            .instrument(NoteBlockInstrument.BASS)
    )
    val SNOWFIR_STAIRS: Holder<StairBlock> = register(
        FrostboundBlockIds.SNOWFIR_STAIRS,
        { StairBlock(SNOWFIR_PLANKS.value().defaultBlockState(), it) },
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_PLANKS.value())
    )
    val SNOWFIR_SLAB: Holder<SlabBlock> = register(
        FrostboundBlockIds.SNOWFIR_SLAB,
        ::SlabBlock,
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_PLANKS.value())
    )
    val SNOWFIR_FENCE: Holder<FenceBlock> = register(
        FrostboundBlockIds.SNOWFIR_FENCE,
        ::FenceBlock,
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_PLANKS.value())
            .forceSolidOn()
    )
    val SNOWFIR_FENCE_GATE: Holder<FenceGateBlock> = register(
        FrostboundBlockIds.SNOWFIR_FENCE_GATE,
        { FenceGateBlock(FrostboundWoodTypes.SNOWFIR, it) },
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_FENCE.value())
    )
    val SNOWFIR_DOOR: Holder<DoorBlock> = register(
        FrostboundBlockIds.SNOWFIR_DOOR,
        { DoorBlock(FrostboundBlockSetTypes.SNOWFIR, it) },
        BlockBehaviour.Properties.of()
            .mapColor(SNOWFIR_PLANKS.value().defaultMapColor())
            .noOcclusion()
            .sound(SoundType.WOOD)
            .pushReaction(PushReaction.DESTROY)
            .destroyTime(4.0F)
            .explosionResistance(4.0F)
            .instrument(NoteBlockInstrument.BASS)
    )
    val SNOWFIR_TRAPDOOR: Holder<TrapDoorBlock> = register(
        FrostboundBlockIds.SNOWFIR_TRAPDOOR,
        { TrapDoorBlock(FrostboundBlockSetTypes.SNOWFIR, it) },
        BlockBehaviour.Properties.ofFullCopy(SNOWFIR_DOOR.value())
            .isValidSpawn(::never)
    )
    val SNOWFIR_PRESSURE_PLATE: Holder<PressurePlateBlock> = register(
        FrostboundBlockIds.SNOWFIR_PRESSURE_PLATE,
        { PressurePlateBlock(FrostboundBlockSetTypes.SNOWFIR, it) },
        BlockBehaviour.Properties.of()
            .mapColor(SNOWFIR_PLANKS.value().defaultMapColor())
            .noCollision()
            .sound(SoundType.WOOD)
            .forceSolidOn()
            .pushReaction(PushReaction.DESTROY)
            .destroyTime(1.0F)
            .explosionResistance(1.0F)
    )
    val SNOWFIR_BUTTON: Holder<ButtonBlock> = register(
        FrostboundBlockIds.SNOWFIR_BUTTON,
        { ButtonBlock(FrostboundBlockSetTypes.SNOWFIR, 30, it) },
        BlockBehaviour.Properties.of()
            .sound(SoundType.WOOD)
            .noCollision()
            .pushReaction(PushReaction.DESTROY)
            .destroyTime(1.0F)
            .explosionResistance(1.0F)
    )
    val SNOWFIR_LEAVES: Holder<UntintedParticleLeavesBlock> = register(
        FrostboundBlockIds.SNOWFIR_LEAVES,
        { properties ->
            UntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, ARGB.color(140, 200, 202)), properties)
        },
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.SNOW)
            .noOcclusion()
            .sound(SoundType.GRASS)
            .destroyTime(0.3F)
            .explosionResistance(0.3F)
            .randomTicks()
            .pushReaction(PushReaction.DESTROY)
            .isValidSpawn(::never)
            .isRedstoneConductor(::never)
            .isSuffocating(::never)
            .isViewBlocking(::never)
    )
    val SNOWFIR_SAPLING: Holder<SaplingBlock> = register(
        FrostboundBlockIds.SNOWFIR_SAPLING,
        { properties -> SaplingBlock(FrostboundTreeGrowers.SNOWFIR, properties) },
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollision()
            .sound(SoundType.GRASS)
            .instabreak()
            .randomTicks()
            .pushReaction(PushReaction.DESTROY)
    )
    val ALCHEMY_CAULDRON: Holder<AlchemyCauldronBlock> = register(
        FrostboundBlockIds.ALCHEMY_CAULDRON,
        ::AlchemyCauldronBlock,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .lightLevel(AlchemyCauldronBlock::lightLevel)
            .sound(SoundType.METAL)
            .strength(4.0F, 8.0F)
    )

    init {
        FrostboundBlockFamilies
    }


    @Suppress("unchecked_cast")
    private fun <B : Block> register(
        id: ResourceKey<B>,
        factory: (properties: BlockBehaviour.Properties) -> B,
        properties: BlockBehaviour.Properties
    ): Holder<B> = Registry.registerForHolder(BuiltInRegistries.BLOCK, id as ResourceKey<Block>, factory(properties.setId(id)))

    private fun permafrostOreProperties(): BlockBehaviour.Properties = BlockBehaviour.Properties.of()
        .mapColor(MapColor.COLOR_LIGHT_GRAY)
        .sound(SoundType.METAL)
        .requiresCorrectToolForDrops()
        .destroyTime(4.0F)
        .explosionResistance(4.0F)
        .instrument(NoteBlockInstrument.BASEDRUM)

    private fun light(light: Int): ToIntFunction<BlockState> = Blocks.litBlockEmission(light)

    private fun never(state: BlockState, getter: BlockGetter, pos: BlockPos): Boolean = Blocks.never(state, getter, pos)

    private fun never(state: BlockState, getter: BlockGetter, pos: BlockPos, type: EntityType<*>): Boolean = Blocks.never(state, getter, pos, type)
}
