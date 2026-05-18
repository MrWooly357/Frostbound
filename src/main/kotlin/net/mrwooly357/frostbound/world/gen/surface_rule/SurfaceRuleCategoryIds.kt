package net.mrwooly357.frostbound.world.gen.surface_rule

import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds

object SurfaceRuleCategoryIds {

    val OVERWORLD = of("overworld")
    val NETHER = of("nether")
    val END = of("end")


    private fun of(id: String): ResourceKey<SurfaceRuleCategory> = ResourceKey.create(FrostboundRegistryIds.SURFACE_RULE_CATEGORY, Frostbound.id(id))
}
