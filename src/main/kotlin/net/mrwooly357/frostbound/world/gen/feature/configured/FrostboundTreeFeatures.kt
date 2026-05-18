package net.mrwooly357.frostbound.world.gen.feature.configured

import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.TreeFeature
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.block.FrostboundBlocks

object FrostboundTreeFeatures {

    val SNOWFIR: ResourceKey<ConfiguredFeature<TreeConfiguration, TreeFeature>> = register("snowfir")
    val MEGA_SNOWFIR: ResourceKey<ConfiguredFeature<TreeConfiguration, TreeFeature>> = register("mega_snowfir")


    fun snowfir(): ResourceKey<ConfiguredFeature<*, *>> = SNOWFIR.cast(Registries.CONFIGURED_FEATURE).orElseThrow()

    fun megaSnowfir(): ResourceKey<ConfiguredFeature<*, *>> = MEGA_SNOWFIR.cast(Registries.CONFIGURED_FEATURE).orElseThrow()

    @Suppress("unchecked_cast")
    private fun register(id: String): ResourceKey<ConfiguredFeature<TreeConfiguration, TreeFeature>> =
        ResourceKey.create(Registries.CONFIGURED_FEATURE, Frostbound.id(id)) as ResourceKey<ConfiguredFeature<TreeConfiguration, TreeFeature>>

    fun bootstrap(context: BootstrapContext<ConfiguredFeature<*, *>>) {
        val snowfirLog = BlockStateProvider.simple(FrostboundBlocks.SNOWFIR_LOG.value())
        val snowfirLeaves = BlockStateProvider.simple(FrostboundBlocks.SNOWFIR_LEAVES.value())
        val grassyPermafrost = BlockStateProvider.simple(FrostboundBlocks.FROZEN_DIRT.value())
        val grassyPermafrostDecorator = AlterGroundDecorator(
            RuleBasedStateProvider.ifTrueThenProvide(
                BlockPredicate.matchesBlocks(FrostboundBlocks.GRASSY_PERMAFROST.value()),
                FrostboundBlocks.GRASSY_FROZEN_DIRT.value()
            )
        )
        val snow = BlockStateProvider.simple(Blocks.SNOW.defaultBlockState())
        context.register(
            snowfir(),
            ConfiguredFeature(
                Feature.TREE,
                TreeConfiguration.TreeConfigurationBuilder(
                    snowfirLog,
                    StraightTrunkPlacer(8, 2, 2),
                    snowfirLeaves,
                    SpruceFoliagePlacer(UniformInt(2, 3), UniformInt(0, 1), UniformInt(1, 2)),
                    TwoLayersFeatureSize(1, 0, 2)
                )
                    .belowTrunkProvider(grassyPermafrost)
                    .decorators(
                        listOf(
                            grassyPermafrostDecorator,
                            PlaceOnGroundDecorator(256, 3, 2, snow)
                        )
                    )
                    .build()
            )
        )
        context.register(
            megaSnowfir(),
            ConfiguredFeature(
                Feature.TREE,
                TreeConfiguration.TreeConfigurationBuilder(
                    snowfirLog,
                    GiantTrunkPlacer(24, 4, 4),
                    snowfirLeaves,
                    MegaPineFoliagePlacer(UniformInt(0, 1), UniformInt(2, 3), UniformInt(16, 24)),
                    TwoLayersFeatureSize(1, 1, 4)
                )
                    .belowTrunkProvider(grassyPermafrost)
                    .decorators(
                        listOf(
                            grassyPermafrostDecorator,
                            PlaceOnGroundDecorator(512, 4, 2, snow)
                        )
                    )
                    .build()
            )
        )
    }
}
