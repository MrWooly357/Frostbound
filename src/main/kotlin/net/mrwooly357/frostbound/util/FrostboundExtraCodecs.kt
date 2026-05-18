package net.mrwooly357.frostbound.util

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage
import net.minecraft.core.Holder
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.util.ExtraCodecs
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.storage.loot.LootTable

object FrostboundExtraCodecs {

    val BLOCK_ENTITY_TYPE: Codec<Holder<BlockEntityType<*>>> = BuiltInRegistries.BLOCK_ENTITY_TYPE.holderByNameCodec()
    val LOOT_TABLE_ID: Codec<ResourceKey<LootTable>> = ResourceKey.codec(Registries.LOOT_TABLE)
    val BIOME_ID: Codec<ResourceKey<Biome>> = ResourceKey.codec(Registries.BIOME)


    fun singleFluidStorage(capacity: Long, onChange: () -> Unit): Codec<SingleFluidStorage> = RecordCodecBuilder.create {
        it.group(
            FluidVariant.CODEC.optionalFieldOf("fluid", FluidVariant.blank()).forGetter(SingleFluidStorage::variant),
            ExtraCodecs.NON_NEGATIVE_LONG.optionalFieldOf("amount", 0).forGetter(SingleFluidStorage::amount)
        )
            .apply(it) { fluid, amount ->
                SingleFluidStorage.withFixedCapacity(capacity, onChange).apply {
                    variant = fluid
                    this.amount = amount
                }
            }
    }
}
