package net.mrwooly357.frostbound.world.gen.surface_rule

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries

object SurfaceRuleCategories {

    val OVERWORLD: Holder<SurfaceRuleCategory> = register(SurfaceRuleCategoryIds.OVERWORLD)
    val NETHER: Holder<SurfaceRuleCategory> = register(SurfaceRuleCategoryIds.NETHER)
    val END: Holder<SurfaceRuleCategory> = register(SurfaceRuleCategoryIds.END)


    private fun register(id: ResourceKey<SurfaceRuleCategory>): Holder<SurfaceRuleCategory> =
        Registry.registerForHolder(FrostboundRegistries.SURFACE_RULE_CATEGORY, id, SurfaceRuleCategory(id))
}
