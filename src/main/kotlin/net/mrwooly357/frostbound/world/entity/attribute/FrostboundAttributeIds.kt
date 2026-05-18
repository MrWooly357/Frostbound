package net.mrwooly357.frostbound.world.entity.attribute

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.ai.attributes.Attribute
import net.mrwooly357.frostbound.Frostbound

object FrostboundAttributeIds {

    val NORMAL_TEMPERATURE: ResourceKey<Attribute> = of("normal_temperature")
    val MIN_TEMPERATURE: ResourceKey<Attribute> = of("min_temperature")
    val MAX_TEMPERATURE: ResourceKey<Attribute> = of("max_temperature")


    @Suppress("unchecked_cast")
    private fun <A : Attribute> of(id: String): ResourceKey<A> = ResourceKey.create(Registries.ATTRIBUTE, Frostbound.id(id)) as ResourceKey<A>
}
