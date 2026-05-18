package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.item.creative_mode_tab.FrostboundCreativeModeTabIds
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import java.util.concurrent.CompletableFuture

class FrostboundLanguageProvider {


    class EnUK(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricLanguageProvider(
        output,
        "en_gb",
        registryLookup
    ) {


        override fun generateTranslations(registryLookup: HolderLookup.Provider, builder: TranslationBuilder) {
            generateBlockTranslations(builder)
            generateCreativeModeTabTranslations(builder)
            generateCommandTranslations(builder)
        }

        private fun generateBlockTranslations(builder: TranslationBuilder) {
            builder.add(FrostboundBlocks.FROZEN_DIRT.value(), "Frozen Dirt")
            builder.add(FrostboundBlocks.GRASSY_FROZEN_DIRT.value(), "Grassy Frozen Dirt")
            builder.add(FrostboundBlocks.PERMAFROST.value(), "Permafrost")
            builder.add(FrostboundBlocks.GRASSY_PERMAFROST.value(), "Grassy Permafrost")
            builder.add(FrostboundBlocks.PERMAFROST_COAL_ORE.value(), "Permafrost Coal Ore")
            builder.add(FrostboundBlocks.PERMAFROST_COPPER_ORE.value(), "Permafrost Copper Ore")
            builder.add(FrostboundBlocks.PERMAFROST_IRON_ORE.value(), "Permafrost Iron Ore")
            builder.add(FrostboundBlocks.PERMAFROST_GOLD_ORE.value(), "Permafrost Gold Ore")
            builder.add(FrostboundBlocks.PERMAFROST_LAPIS_LAZULI_ORE.value(), "Permafrost Lapis Lazuli Ore")
            builder.add(FrostboundBlocks.PERMAFROST_REDSTONE_ORE.value(), "Permafrost Redstone Ore")
            builder.add(FrostboundBlocks.PERMAFROST_EMERALD_ORE.value(), "Permafrost Emerald Ore")
            builder.add(FrostboundBlocks.PERMAFROST_DIAMOND_ORE.value(), "Permafrost Diamond Ore")
            builder.add(FrostboundBlocks.SNOWFIR_LOG.value(), "Snowfir Log")
            builder.add(FrostboundBlocks.SNOWFIR_WOOD.value(), "Snowfir Wood")
            builder.add(FrostboundBlocks.STRIPPED_SNOWFIR_LOG.value(), "Stripped Snowfir Log")
            builder.add(FrostboundBlocks.STRIPPED_SNOWFIR_WOOD.value(), "Stripped Snowfir Wood")
            builder.add(FrostboundBlocks.SNOWFIR_PLANKS.value(), "Snowfir Planks")
            builder.add(FrostboundBlocks.SNOWFIR_STAIRS.value(), "Snowfir Stairs")
            builder.add(FrostboundBlocks.SNOWFIR_SLAB.value(), "Snowfir Slab")
            builder.add(FrostboundBlocks.SNOWFIR_FENCE.value(), "Snowfir Fence")
            builder.add(FrostboundBlocks.SNOWFIR_FENCE_GATE.value(), "Snowfir Fence Gate")
            builder.add(FrostboundBlocks.SNOWFIR_DOOR.value(), "Snowfir Door")
            builder.add(FrostboundBlocks.SNOWFIR_TRAPDOOR.value(), "Snowfir Trapdoor")
            builder.add(FrostboundBlocks.SNOWFIR_PRESSURE_PLATE.value(), "Snowfir Pressure Plate")
            builder.add(FrostboundBlocks.SNOWFIR_BUTTON.value(), "Snowfir Button")
            builder.add(FrostboundBlocks.SNOWFIR_LEAVES.value(), "Snowfir Leaves")
            builder.add(FrostboundBlocks.ALCHEMY_CAULDRON.value(), "Alchemy Cauldron")
        }

        private fun generateCreativeModeTabTranslations(builder: TranslationBuilder) {
            builder.add(FrostboundCreativeModeTabIds.FROSTBOUND, "Frostbound")
        }

        private fun generateCommandTranslations(builder: TranslationBuilder) {
            builder.add("command.${Frostbound.MOD_ID}.weather.get", "%s.")
            builder.add("command.${Frostbound.MOD_ID}.weather.set", "Set weather in biome %s to %s.")
            builder.add("command.${Frostbound.MOD_ID}.weather.remove", "Removed weather in biome %s.")
        }

        override fun getName(): String = "FrostboundLanguageProvider.EnUK"
    }
}
