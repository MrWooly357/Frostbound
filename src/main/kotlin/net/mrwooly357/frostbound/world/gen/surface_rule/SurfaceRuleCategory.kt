package net.mrwooly357.frostbound.world.gen.surface_rule

import net.minecraft.resources.ResourceKey

data class SurfaceRuleCategory(
    val id: ResourceKey<SurfaceRuleCategory>
) {


    override fun toString(): String = id.identifier().toString()
}
