package net.mrwooly357.frostbound.world.gen.surface_rule

import com.mojang.serialization.MapCodec
import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.SurfaceRules

object FrostboundSurfaceRuleSources {

    val NAMESPACED: Holder<MapCodec<NamespacedSurfaceRuleSource>> = register(FrostboundSurfaceRuleSourceIds.NAMESPACED, NamespacedSurfaceRuleSource.CODEC.codec)


    @Suppress("unchecked_cast")
    private fun <S : SurfaceRules.RuleSource> register(id: ResourceKey<MapCodec<S>>, codec: MapCodec<S>): Holder<MapCodec<S>> =
        Registry.registerForHolder(BuiltInRegistries.MATERIAL_RULE, id.cast(Registries.MATERIAL_RULE).orElseThrow(), codec as MapCodec<out SurfaceRules.RuleSource>) as Holder<MapCodec<S>>
}
