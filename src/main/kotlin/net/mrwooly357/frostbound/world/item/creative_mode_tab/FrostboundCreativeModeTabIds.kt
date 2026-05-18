package net.mrwooly357.frostbound.world.item.creative_mode_tab

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.mrwooly357.frostbound.Frostbound

object FrostboundCreativeModeTabIds {

    val FROSTBOUND: ResourceKey<CreativeModeTab> = of("frostbound")


    @Suppress("unchecked_cast")
    private fun <T : CreativeModeTab> of(id: String): ResourceKey<T> = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Frostbound.id(id)) as ResourceKey<T>
}
