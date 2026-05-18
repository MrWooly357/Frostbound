package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class FrostboundLootProvider {


    class BlockLP(
        output: FabricPackOutput,
        registryLookup: CompletableFuture<HolderLookup.Provider>
    ) : FabricBlockLootSubProvider(
        output,
        registryLookup
    ) {


        override fun generate() {}

        override fun getName(): String = "FrostboundLootProvider.Block"
    }
}
