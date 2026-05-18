package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider
import net.minecraft.core.HolderLookup
import net.minecraft.tags.BlockTags
import net.minecraft.world.level.block.Blocks
import net.mrwooly357.frostbound.util.FrostboundBlockTags
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import java.util.concurrent.CompletableFuture

class FrostboundTagProviders {


    class BlockTP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricTagsProvider.BlockTagsProvider(output, registryLookup) {


        override fun addTags(registryLookup: HolderLookup.Provider) {
            valueLookupBuilder(BlockTags.DIRT)
                .add(FrostboundBlocks.FROZEN_DIRT.value())
            valueLookupBuilder(BlockTags.GRASS_BLOCKS)
                .add(FrostboundBlocks.GRASSY_FROZEN_DIRT.value())
                .add(FrostboundBlocks.GRASSY_PERMAFROST.value())
            valueLookupBuilder(BlockTags.LOGS)
                .forceAddTag(FrostboundBlockTags.SNOWFIR_LOGS)
            valueLookupBuilder(BlockTags.LEAVES)
                .add(FrostboundBlocks.SNOWFIR_LEAVES.value())
            valueLookupBuilder(FrostboundBlockTags.SNOWFIR_LOGS)
                .add(FrostboundBlocks.SNOWFIR_LOG.value())
                .add(FrostboundBlocks.SNOWFIR_WOOD.value())
                .add(FrostboundBlocks.STRIPPED_SNOWFIR_LOG.value())
                .add(FrostboundBlocks.STRIPPED_SNOWFIR_WOOD.value())
            valueLookupBuilder(FrostboundBlockTags.DOES_NOT_DESTROY_GRASSY_BLOCKS)
                .forceAddTag(BlockTags.SNOW)
                .forceAddTag(BlockTags.WOOL_CARPETS)
                .forceAddTag(BlockTags.MOSS_BLOCKS)
                .add(Blocks.MOSS_CARPET)
                .add(Blocks.PALE_MOSS_CARPET)
                .forceAddTag(BlockTags.CAMPFIRES)
        }

        override fun getName(): String = "FrostboundTagProviders.Block"
    }


    class BlockEntityTypeTP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricTagsProvider.BlockEntityTypeTagsProvider(output, registryLookup) {


        override fun addTags(registryLookup: HolderLookup.Provider) {}

        override fun getName(): String = "FrostboundTagProviders.BlockEntityType"
    }


    class FluidTP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricTagsProvider.FluidTagsProvider(output, registryLookup) {


        override fun addTags(registryLookup: HolderLookup.Provider) {}

        override fun getName(): String = "FrostboundTagProviders.Fluid"
    }


    class ItemTP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricTagsProvider.ItemTagsProvider(output, registryLookup) {


        override fun addTags(registryLookup: HolderLookup.Provider) {}

        override fun getName(): String = "FrostboundTagProviders.Item"
    }


    class EntityTypeTP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricTagsProvider.BlockTagsProvider(output, registryLookup) {


        override fun addTags(registryLookup: HolderLookup.Provider) {}

        override fun getName(): String = "FrostboundTagProviders.EntityType"
    }
}
