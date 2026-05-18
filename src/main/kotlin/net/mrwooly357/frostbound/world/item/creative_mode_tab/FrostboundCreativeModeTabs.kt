package net.mrwooly357.frostbound.world.item.creative_mode_tab

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.mrwooly357.frostbound.world.item.FrostboundItems

object FrostboundCreativeModeTabs {

    @Suppress("unchecked_cast")
    val FROSTBOUND: Holder<CreativeModeTab> = register(
        FrostboundCreativeModeTabIds.FROSTBOUND
    ) {
        it
            .title(Component.translatable("creative_mode_tab.frostbound.frostbound"))
            .icon { ItemStack(FrostboundItems.PERMAFROST as Holder<Item>) }
            .displayItems { _, output ->
                output.accept(FrostboundItems.FROZEN_DIRT.value())
                output.accept(FrostboundItems.GRASSY_FROZEN_DIRT.value())
                output.accept(FrostboundItems.PERMAFROST.value())
                output.accept(FrostboundItems.GRASSY_PERMAFROST.value())
                output.accept(FrostboundItems.PERMAFROST_COAL_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_COPPER_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_IRON_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_GOLD_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_LAPIS_LAZULI_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_REDSTONE_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_EMERALD_ORE.value())
                output.accept(FrostboundItems.PERMAFROST_DIAMOND_ORE.value())
                output.accept(FrostboundItems.SNOWFIR_LOG.value())
                output.accept(FrostboundItems.SNOWFIR_WOOD.value())
                output.accept(FrostboundItems.STRIPPED_SNOWFIR_LOG.value())
                output.accept(FrostboundItems.STRIPPED_SNOWFIR_WOOD.value())
                output.accept(FrostboundItems.SNOWFIR_PLANKS.value())
                output.accept(FrostboundItems.SNOWFIR_STAIRS.value())
                output.accept(FrostboundItems.SNOWFIR_SLAB.value())
                output.accept(FrostboundItems.SNOWFIR_FENCE.value())
                output.accept(FrostboundItems.SNOWFIR_FENCE_GATE.value())
                output.accept(FrostboundItems.SNOWFIR_DOOR.value())
                output.accept(FrostboundItems.SNOWFIR_TRAPDOOR.value())
                output.accept(FrostboundItems.SNOWFIR_PRESSURE_PLATE.value())
                output.accept(FrostboundItems.SNOWFIR_BUTTON.value())
                output.accept(FrostboundItems.SNOWFIR_LEAVES.value())
            }
            .noScrollBar()
    }


    private fun register(id: ResourceKey<CreativeModeTab>, tab: (CreativeModeTab.Builder) -> CreativeModeTab.Builder): Holder<CreativeModeTab> =
        Registry.registerForHolder(BuiltInRegistries.CREATIVE_MODE_TAB, id, tab(FabricCreativeModeTab.builder()).build())
}
