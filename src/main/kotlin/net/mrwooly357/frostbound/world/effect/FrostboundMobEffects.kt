package net.mrwooly357.frostbound.world.effect

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.effect.MobEffect

object FrostboundMobEffects {

    val COLD_RESISTANCE: Holder<ColdResistanceMobEffect> = register(FrostboundMobEffectIds.COLD_RESISTANCE, ColdResistanceMobEffect())


    private fun <E : MobEffect> register(id: ResourceKey<E>, effect: E): Holder<E> = Registry.registerForHolder(
        BuiltInRegistries.MOB_EFFECT,
        id.cast(Registries.MOB_EFFECT).orElseThrow(),
        effect
    )
}
