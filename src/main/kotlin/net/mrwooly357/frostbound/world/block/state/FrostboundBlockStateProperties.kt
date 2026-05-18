package net.mrwooly357.frostbound.world.block.state

import net.minecraft.world.level.block.state.properties.IntegerProperty

object FrostboundBlockStateProperties {

    val LIGHT_LEVEL: IntegerProperty = IntegerProperty.create("light_level", 0, 15)
}
