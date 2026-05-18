package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates
import net.minecraft.client.data.models.model.TextureMapping
import net.minecraft.client.data.models.model.TextureSlot
import net.minecraft.client.data.models.model.TexturedModel
import net.minecraft.core.Holder
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.data.BlockFamilies
import net.minecraft.world.level.block.Block
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.FrostboundBlocks

class FrostboundModelProvider(
    output: FabricPackOutput
): FabricModelProvider(output) {


    override fun generateBlockStateModels(generators: BlockModelGenerators) {
        generators.createTrivialCube(FrostboundBlocks.FROZEN_DIRT.value())
        createSnowy(generators, FrostboundBlocks.FROZEN_DIRT, FrostboundBlocks.GRASSY_FROZEN_DIRT)
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST.value())
        createSnowy(generators, FrostboundBlocks.PERMAFROST, FrostboundBlocks.GRASSY_PERMAFROST)
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_COAL_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_COPPER_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_IRON_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_GOLD_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_LAPIS_LAZULI_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_REDSTONE_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_EMERALD_ORE.value())
        generators.createTrivialCube(FrostboundBlocks.PERMAFROST_DIAMOND_ORE.value())
        generators.woodProvider(FrostboundBlocks.SNOWFIR_LOG.value())
            .wood(FrostboundBlocks.SNOWFIR_WOOD.value())
            .logWithHorizontal(FrostboundBlocks.SNOWFIR_LOG.value())
        generators.woodProvider(FrostboundBlocks.STRIPPED_SNOWFIR_LOG.value())
            .wood(FrostboundBlocks.STRIPPED_SNOWFIR_WOOD.value())
            .logWithHorizontal(FrostboundBlocks.STRIPPED_SNOWFIR_LOG.value())
        BlockFamilies.getAllFamilies()
            .filter { it.shouldGenerateModel() && BuiltInRegistries.BLOCK.getKey(it.baseBlock).toString().startsWith(Frostbound.MOD_ID) }
            .forEach { generators.family(it.baseBlock).generateFor(it) }
        generators.createTrivialCube(FrostboundBlocks.SNOWFIR_LEAVES.value())
    }

    private fun createSnowy(generators: BlockModelGenerators, base: Holder<out Block>, block: Holder<out Block>) {
        val blockx = block.value()
        val bottomTexture = TextureMapping.getBlockTexture(base.value())
        val output = generators.modelOutput
        generators.createGrassLikeBlock(
            blockx,
            BlockModelGenerators.plainVariant(
                TexturedModel.CUBE_TOP_BOTTOM
                    .get(blockx)
                    .updateTextures { mapping -> mapping.put(TextureSlot.BOTTOM, bottomTexture) }
                    .create(blockx, output)
            ),
            BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(
                    blockx,
                    "_snowy",
                    TextureMapping()
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(blockx, "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(blockx, "_side_snowy"))
                        .put(TextureSlot.BOTTOM, bottomTexture)
                        .copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE),
                    output
                ),
            )
        )
    }

    override fun generateItemModels(generators: ItemModelGenerators) {}

    override fun getName(): String = "FrostboundModelProvider"
}
