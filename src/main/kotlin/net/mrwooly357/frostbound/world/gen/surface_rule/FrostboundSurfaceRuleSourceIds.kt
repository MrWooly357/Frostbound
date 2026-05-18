package net.mrwooly357.frostbound.world.gen.surface_rule

import com.mojang.serialization.MapCodec
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.SurfaceRules
import net.mrwooly357.frostbound.Frostbound

object FrostboundSurfaceRuleSourceIds {

    val NAMESPACED: ResourceKey<MapCodec<NamespacedSurfaceRuleSource>> = of("namespaced")


    @Suppress("unchecked_cast")
    private fun <S : SurfaceRules.RuleSource> of(id: String): ResourceKey<MapCodec<S>> =
        ResourceKey.create(Registries.MATERIAL_RULE, Frostbound.id(id)) as ResourceKey<MapCodec<S>>
}
