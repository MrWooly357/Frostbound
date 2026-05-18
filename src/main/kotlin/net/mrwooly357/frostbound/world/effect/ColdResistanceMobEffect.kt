package net.mrwooly357.frostbound.world.effect

import net.minecraft.resources.Identifier
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectCategory
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.entity.LivingEntity
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.temperatureManager
import net.mrwooly357.frostbound.world.temperature.Temperature

class ColdResistanceMobEffect() : MobEffect(MobEffectCategory.BENEFICIAL, 0xe07f26) {


    companion object {

        val TEMPERATURE_FILTER_SOURCE_ID: Identifier = Frostbound.id("cold_resistance")
        val TEMPERATURE_FILTER_ID: Identifier = Frostbound.id("mob_effect/cold_resistance")
    }


    override fun onEffectStarted(effect: MobEffectInstance, entity: LivingEntity) {
        entity.temperatureManager().addFilter(
            Temperature.Change.Source.OfMobEffect(TEMPERATURE_FILTER_SOURCE_ID, effect),
            TEMPERATURE_FILTER_ID,
            Temperature.Change.Filter.Negative
        )
    }

    override fun onEffectRemoved(effect: MobEffectInstance, entity: LivingEntity) {
        entity.temperatureManager().removeFilter(
            Temperature.Change.Source.OfMobEffect(TEMPERATURE_FILTER_SOURCE_ID, effect),
            TEMPERATURE_FILTER_ID
        )
    }
}
