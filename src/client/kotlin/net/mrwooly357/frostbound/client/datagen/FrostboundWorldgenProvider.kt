package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.placement.PlacedFeature
import net.mrwooly357.frostbound.world.gen.biome.FrostboundBiomes
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundMiscFeatures
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundTreeFeatures
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundTreePlacements
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundVegetationFeatures
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundMiscPlacements
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundVegetationPlacements
import java.util.concurrent.CompletableFuture

class FrostboundWorldgenProvider(
    output: FabricPackOutput,
    registriesFuture: CompletableFuture<HolderLookup.Provider>
): FabricDynamicRegistryProvider(output, registriesFuture) {


    override fun configure(registries: HolderLookup.Provider, entries: Entries) {
        configureBiomes(registries, entries, registries.lookupOrThrow(Registries.BIOME))
        configureFeatures(registries, entries, registries.lookupOrThrow(Registries.CONFIGURED_FEATURE))
        configurePlacements(registries, entries, registries.lookupOrThrow(Registries.PLACED_FEATURE))
    }

    private fun configureBiomes(registries: HolderLookup.Provider, entries: Entries, registry: HolderLookup.RegistryLookup<Biome>) {
        entries.add(registry, FrostboundBiomes.ICY_SHORE)
        entries.add(registry, FrostboundBiomes.SNOWY_GROVE)
    }

    private fun configureFeatures(registries: HolderLookup.Provider, entries: Entries, registry: HolderLookup.RegistryLookup<ConfiguredFeature<*, *>>) {
        entries.add(registry, FrostboundTreeFeatures.snowfir())
        entries.add(registry, FrostboundTreeFeatures.megaSnowfir())
        entries.add(registry, FrostboundVegetationFeatures.treesSnowyGrove())
        entries.add(registry, FrostboundMiscFeatures.freeze())
    }

    private fun configurePlacements(registries: HolderLookup.Provider, entries: Entries, registry: HolderLookup.RegistryLookup<PlacedFeature>) {
        entries.add(registry, FrostboundTreePlacements.SNOWFIR)
        entries.add(registry, FrostboundTreePlacements.MEGA_SNOWFIR)
        entries.add(registry, FrostboundVegetationPlacements.TREES_SNOWY_GROVE)
        entries.add(registry, FrostboundMiscPlacements.FREEZE)
    }

    override fun getName(): String = "FrostboundWorldgenProvider"
}
