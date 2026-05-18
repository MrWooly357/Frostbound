package net.mrwooly357.frostbound.client

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.minecraft.core.RegistrySetBuilder
import net.minecraft.core.registries.Registries
import net.mrwooly357.frostbound.client.datagen.*
import net.mrwooly357.frostbound.world.gen.biome.FrostboundBiomeData
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundMiscFeatures
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundTreeFeatures
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundTreePlacements
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundVegetationFeatures
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundMiscPlacements
import net.mrwooly357.frostbound.world.gen.feature.placement.FrostboundVegetationPlacements

object FrostboundDataGenerator : DataGeneratorEntrypoint {


	override fun onInitializeDataGenerator(generator: FabricDataGenerator) {
		val pack: FabricDataGenerator.Pack = generator.createPack()
		pack.addProvider(FrostboundLanguageProvider::EnUK)
		pack.addProvider(::FrostboundModelProvider)
		pack.addProvider(::FrostboundAdvancementProvider)
		pack.addProvider(FrostboundLootProvider::BlockLP)
		pack.addProvider(FrostboundTagProviders::BlockTP)
		pack.addProvider(FrostboundTagProviders::BlockEntityTypeTP)
		pack.addProvider(FrostboundTagProviders::FluidTP)
		pack.addProvider(FrostboundTagProviders::ItemTP)
		pack.addProvider(FrostboundTagProviders::EntityTypeTP)
		pack.addProvider(::FrostboundWorldgenProvider)
	}

	override fun buildRegistry(builder: RegistrySetBuilder) {
		builder.add(Registries.BIOME, FrostboundBiomeData::bootstrap)
		builder.add(Registries.CONFIGURED_FEATURE) { context ->
            FrostboundTreeFeatures.bootstrap(context)
            FrostboundVegetationFeatures.bootstrap(context)
			FrostboundMiscFeatures.bootstrap(context)
        }
        builder.add(Registries.PLACED_FEATURE) { context ->
            FrostboundTreePlacements.bootstrap(context)
			FrostboundVegetationPlacements.bootstrap(context)
			FrostboundMiscPlacements.bootstrap(context)
        }
    }
}
