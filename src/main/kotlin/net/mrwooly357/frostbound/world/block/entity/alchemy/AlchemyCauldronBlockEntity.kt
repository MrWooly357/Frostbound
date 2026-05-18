package net.mrwooly357.frostbound.world.block.entity.alchemy

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage
import net.minecraft.core.BlockPos
import net.minecraft.core.NonNullList
import net.minecraft.resources.ResourceKey
import net.minecraft.util.ExtraCodecs
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.storage.loot.LootTable
import net.mrwooly357.frostbound.util.FrostboundExtraCodecs
import net.mrwooly357.frostbound.world.block.entity.FrostboundBlockEntityTypes
import net.mrwooly357.frostbound.world.block.entity.container.FluidContainer
import net.mrwooly357.frostbound.world.block.entity.container.SimpleBlockEntityContainer

class AlchemyCauldronBlockEntity(
    val pos: BlockPos,
    state: BlockState,
) : BlockEntity(
    FrostboundBlockEntityTypes.ALCHEMY_CAULDRON.value(),
    pos,
    state
), SimpleBlockEntityContainer, FluidContainer.OfSingle {

    private val data: Data = Data(
        fluid = SingleFluidStorage.withFixedCapacity(Data.MAX_FLUID_AMOUNT) { setChanged() }
    )


    override fun stacks(): NonNullList<ItemStack> = data.stacks

    override fun getLootTable(): ResourceKey<LootTable>? = data.lootTable

    override fun setLootTable(lootTable: ResourceKey<LootTable>?) {
        data.lootTable = lootTable
    }

    override fun getLootTableSeed(): Long = data.lootTableSeed

    override fun setLootTableSeed(lootTableSeed: Long) {
        data.lootTableSeed = lootTableSeed
    }

    override fun fluid(): SingleFluidStorage = data.fluid

    override fun clearContent() {
        super<SimpleBlockEntityContainer>.clearContent()
        super<FluidContainer.OfSingle>.clearContent()
    }


    class Data(
        var lootTable: ResourceKey<LootTable>? = null,
        var lootTableSeed: Long = 0L,
        val stacks: NonNullList<ItemStack> = NonNullList.withSize(MAX_STACKS, ItemStack.EMPTY),
        val fluid: SingleFluidStorage,
        var ticksBeforeBoiling: Int = 0,
        var brewingTicks: Int = 0
    ) {


        companion object {

            const val MAX_STACKS: Int = 16
            const val MAX_FLUID_AMOUNT: Long = FluidConstants.BLOCK


            fun codec(alchemyCauldron: AlchemyCauldronBlockEntity): Codec<Data> = RecordCodecBuilder.create {
                it.group(
                    FrostboundExtraCodecs.LOOT_TABLE_ID.optionalFieldOf("loot_table", null).forGetter(Data::lootTable),
                    Codec.LONG.optionalFieldOf("loot_table_seed", 0L).forGetter(Data::lootTableSeed),
                    ItemStack.OPTIONAL_CODEC
                        .listOf()
                        .xmap({ list -> NonNullList.of(ItemStack.EMPTY, *list.toTypedArray()) }, { list -> list })
                        .optionalFieldOf("stacks", NonNullList.withSize(MAX_STACKS, ItemStack.EMPTY))
                        .forGetter(Data::stacks),
                    FrostboundExtraCodecs.singleFluidStorage(MAX_FLUID_AMOUNT) { alchemyCauldron.setChanged() }.fieldOf("fluid").forGetter(Data::fluid),
                    ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("ticks_before_boiling", 0).forGetter(Data::ticksBeforeBoiling),
                    ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("brewing_ticks", 0).forGetter(Data::brewingTicks)
                )
                    .apply(it, ::Data)
            }
        }


        override fun toString(): String = "[$lootTable, $lootTableSeed, $stacks, $fluid, $ticksBeforeBoiling, $brewingTicks]"
    }
}
