package net.mrwooly357.frostbound.world.gen.surface_rule

import net.minecraft.core.Holder
import net.minecraft.world.level.levelgen.SurfaceRules

object SurfaceRuleManager {

    private val SOURCES: MutableMap<Holder<SurfaceRuleCategory>, MutableMap<String, MutableList<SurfaceRules.RuleSource>>> = mutableMapOf()


    fun add(holder: Holder<SurfaceRuleCategory>, namespace: String, source: SurfaceRules.RuleSource) {
        SOURCES.computeIfAbsent(holder) { mutableMapOf() }.computeIfAbsent(namespace) { mutableListOf() }.add(source)
    }

    fun remove(holder: Holder<SurfaceRuleCategory>, namespace: String, source: SurfaceRules.RuleSource) {
        SOURCES[holder]?.get(namespace)?.remove(source)
    }

    fun getNamespacedRuleSource(default: SurfaceRules.RuleSource, category: Holder<SurfaceRuleCategory>): NamespacedSurfaceRuleSource =
        NamespacedSurfaceRuleSource(default, SOURCES.computeIfAbsent(category) { mutableMapOf() }.mapValues { (_, value) -> SurfaceRules.sequence(*value.toTypedArray()) })
}
