package net.mrwooly357.frostbound.world.gen.biome

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.biome.Biome

object FrostboundBiomeData {


    fun bootstrap(context: BootstrapContext<Biome>) {
        val placedFeatures = context.lookup(Registries.PLACED_FEATURE)
        val carvers = context.lookup(Registries.CONFIGURED_CARVER)
        context.register(FrostboundBiomes.ICY_SHORE, FrostboundOverworldBiomes.icyShore(placedFeatures, carvers))
        context.register(FrostboundBiomes.SNOWY_GROVE, FrostboundOverworldBiomes.snowyGrove(placedFeatures, carvers))
    }
}
