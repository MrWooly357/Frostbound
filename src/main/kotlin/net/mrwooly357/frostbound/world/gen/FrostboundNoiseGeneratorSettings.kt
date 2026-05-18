package net.mrwooly357.frostbound.world.gen

import net.minecraft.core.Holder
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategory

interface FrostboundNoiseGeneratorSettings {


    fun frostbound_setSurfaceRuleCategory(category: Holder<SurfaceRuleCategory>)
}


interface FrostboundNoiseGeneratorSettingsMixinImpl : FrostboundNoiseGeneratorSettings {


    override fun frostbound_setSurfaceRuleCategory(category: Holder<SurfaceRuleCategory>) {
        throw AssertionError("Implemented in mixin.")
    }
}
