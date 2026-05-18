package net.mrwooly357.frostbound.world.gen.biome

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.biome.Biome
import net.mrwooly357.frostbound.Frostbound

object FrostboundBiomes {

    val ICY_SHORE = register("icy_shore")
    val SNOWY_GROVE = register("snowy_grove")


    private fun register(id: String): ResourceKey<Biome> = ResourceKey.create(Registries.BIOME, Frostbound.id(id))
}
