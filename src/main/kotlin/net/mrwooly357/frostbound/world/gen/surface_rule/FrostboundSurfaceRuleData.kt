package net.mrwooly357.frostbound.world.gen.surface_rule

import net.minecraft.core.Holder
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.levelgen.Noises
import net.minecraft.world.level.levelgen.SurfaceRules
import net.minecraft.world.level.levelgen.placement.CaveSurface
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.biome.FrostboundBiomes
import net.mrwooly357.frostbound.world.block.FrostboundBlocks

object FrostboundSurfaceRuleData {

    val GRASSY_FROZEN_DIRT: SurfaceRules.RuleSource = makeStateRule(FrostboundBlocks.GRASSY_FROZEN_DIRT)
    val FROZEN_DIRT: SurfaceRules.RuleSource = makeStateRule(FrostboundBlocks.FROZEN_DIRT)
    val GRASSY_PERMAFROST: SurfaceRules.RuleSource = makeStateRule(FrostboundBlocks.GRASSY_PERMAFROST)
    val PERMAFROST: SurfaceRules.RuleSource = makeStateRule(FrostboundBlocks.PERMAFROST)

    init {
        val primaryPermafrostPatchCondition = SurfaceRules.noiseCondition(Noises.PATCH, 0.4595)
        val aboveWaterCondition = SurfaceRules.waterBlockCheck(0, 0)
        addToOverworld(
            ifTrue(
                SurfaceRules.abovePreliminarySurface(),
                sequence(
                    ifTrue(
                        isBiome(FrostboundBiomes.ICY_SHORE),
                        sequence(
                            ifTrue(
                                SurfaceRules.ON_FLOOR,
                                sequence(
                                    ifTrue(
                                        aboveWaterCondition,
                                        sequence(
                                            ifTrue(
                                                primaryPermafrostPatchCondition,
                                                FROZEN_DIRT
                                            ),
                                            PERMAFROST
                                        )
                                    ),
                                    ifTrue(
                                        primaryPermafrostPatchCondition,
                                        FROZEN_DIRT
                                    ),
                                    PERMAFROST
                                )
                            ),
                            ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                sequence(
                                    ifTrue(
                                        SurfaceRules.noiseCondition(Noises.PATCH, 0.443975),
                                        FROZEN_DIRT
                                    ),
                                    PERMAFROST
                                )
                            ),
                            ifTrue(
                                SurfaceRules.DEEP_UNDER_FLOOR,
                                sequence(
                                    ifTrue(
                                        SurfaceRules.noiseCondition(Noises.PATCH, 0.43615),
                                        FROZEN_DIRT
                                    ),
                                    PERMAFROST
                                )
                            ),
                            ifTrue(
                                SurfaceRules.VERY_DEEP_UNDER_FLOOR,
                                PERMAFROST
                            )
                        )
                    ),
                    ifTrue(
                        isBiome(FrostboundBiomes.SNOWY_GROVE),
                        sequence(
                            ifTrue(
                                SurfaceRules.ON_FLOOR,
                                sequence(
                                    ifTrue(
                                        aboveWaterCondition,
                                        sequence(
                                            ifTrue(
                                                primaryPermafrostPatchCondition,
                                                GRASSY_PERMAFROST
                                            ),
                                            GRASSY_FROZEN_DIRT
                                        )
                                    ),
                                    ifTrue(
                                        primaryPermafrostPatchCondition,
                                        PERMAFROST
                                    ),
                                    FROZEN_DIRT
                                )
                            ),
                            ifTrue(
                                SurfaceRules.UNDER_FLOOR,
                                sequence(
                                    ifTrue(
                                        SurfaceRules.noiseCondition(Noises.PATCH, 0.44285),
                                        PERMAFROST
                                    ),
                                    FROZEN_DIRT
                                )
                            ),
                            ifTrue(
                                SurfaceRules.DEEP_UNDER_FLOOR,
                                sequence(
                                    ifTrue(
                                        SurfaceRules.noiseCondition(Noises.PATCH, 0.42215),
                                        PERMAFROST
                                    ),
                                    FROZEN_DIRT
                                )
                            ),
                            ifTrue(
                                SurfaceRules.VERY_DEEP_UNDER_FLOOR,
                                PERMAFROST
                            )
                        )
                    )
                )
            )
        )
    }


    private fun makeStateRule(block: Holder<out Block>): SurfaceRules.RuleSource = makeStateRule(block.value())

    private fun makeStateRule(block: Block): SurfaceRules.RuleSource = SurfaceRules.state(block.defaultBlockState())

    private fun addToOverworld(source: SurfaceRules.RuleSource) {
        add(SurfaceRuleCategories.OVERWORLD, source)
    }

    private fun add(holder: Holder<SurfaceRuleCategory>, source: SurfaceRules.RuleSource) {
        SurfaceRuleManager.add(holder, Frostbound.MOD_ID, source)
    }

    private fun ifTrue(condition: SurfaceRules.ConditionSource, rule: SurfaceRules.RuleSource): SurfaceRules.RuleSource = SurfaceRules.ifTrue(condition, rule)

    private fun isBiome(id: ResourceKey<Biome>): SurfaceRules.ConditionSource = SurfaceRules.isBiome(id)

    private fun sequence(vararg rules: SurfaceRules.RuleSource): SurfaceRules.RuleSource = SurfaceRules.sequence(*rules)
}
