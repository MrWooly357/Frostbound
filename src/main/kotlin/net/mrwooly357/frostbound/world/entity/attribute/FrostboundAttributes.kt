package net.mrwooly357.frostbound.world.entity.attribute

import net.minecraft.core.Holder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.entity.ai.attributes.Attribute

object FrostboundAttributes {

    val NORMAL_TEMPERATURE: Holder<Attribute> = register(FrostboundAttributeIds.NORMAL_TEMPERATURE, 36.6, true)
    val MIN_TEMPERATURE: Holder<Attribute> = register(FrostboundAttributeIds.MIN_TEMPERATURE, Double.MIN_VALUE, true)
    val MAX_TEMPERATURE: Holder<Attribute> = register(FrostboundAttributeIds.MAX_TEMPERATURE, Double.MAX_VALUE, true)


    private fun register(id: ResourceKey<Attribute>, baseValue: Double, sync: Boolean): Holder<Attribute> = register(id, Attribute(id.identifier().toLanguageKey(), baseValue).setSyncable(sync))

    private fun <A : Attribute> register(id: ResourceKey<A>, attribute: A): Holder<A> =
        Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, id.cast(Registries.ATTRIBUTE).orElseThrow(), attribute) as Holder<A>
}
