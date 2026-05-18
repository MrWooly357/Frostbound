package net.mrwooly357.frostbound.client.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider
import net.minecraft.advancements.AdvancementHolder
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class FrostboundAdvancementProvider(
    output: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricAdvancementProvider(output, registryLookup) {


    override fun generateAdvancement(
        registryLookup: HolderLookup.Provider, consumer: Consumer<AdvancementHolder>
    ) {}

    override fun getName(): String = "FrostboundAdvancementProvider"
}
