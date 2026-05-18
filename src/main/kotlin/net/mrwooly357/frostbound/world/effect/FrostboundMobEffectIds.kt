package net.mrwooly357.frostbound.world.effect

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.effect.MobEffect
import net.mrwooly357.frostbound.Frostbound

object FrostboundMobEffectIds {

    val COLD_RESISTANCE: ResourceKey<ColdResistanceMobEffect> = of("cold_resistance")


    @Suppress("unchecked_cast")
    private fun <E : MobEffect> of(id: String): ResourceKey<E> = ResourceKey.create(Registries.MOB_EFFECT, Frostbound.id(id)) as ResourceKey<E>
}
