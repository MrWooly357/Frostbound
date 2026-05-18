package net.mrwooly357.frostbound.world.block

import net.minecraft.sounds.SoundEvent

interface FrostboundBlock {


    fun frostbound_hasCustomStepSound(): Boolean = false

    fun frostbound_customStepSound(): SoundEvent? = null
}
