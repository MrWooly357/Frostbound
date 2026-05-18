package net.mrwooly357.frostbound.client.world.temperature

import net.minecraft.resources.Identifier
import net.mrwooly357.frostbound.Frostbound

object TemperatureIconTextures {

    val REGULAR: Sprite = of("regular", 6, 12)
    val WARM: Sprite = of("warm", 6, 12)
    val HOT: Sprite = of("hot", 6, 12)
    val SWELTERING: Sprite = of("sweltering", 6, 12)
    val SCORCHING: Sprite = of("scorching", 6, 12)
    val SEARING: Sprite = of("searing", 6, 12)
    val BLISTERING: Sprite = of("blistering", 10, 16)
    val INCINERATING: Sprite = of("incinerating", 10, 16)
    val INFERNAL: Sprite = of("infernal", 12, 18)


    private fun of(id: String, width: Int, height: Int): Sprite = Sprite(
        texture = Frostbound.id("hud/temperature_icon/$id"),
        width = width,
        height = height
    )


    data class Sprite(
        val texture: Identifier,
        val width: Int,
        val height: Int
    ) {


        override fun equals(other: Any?): Boolean = (this === other) || (other is Sprite
                && texture == other.texture)

        override fun hashCode(): Int = texture.hashCode()

        override fun toString(): String = "[$texture, ${width}x$height]"
    }
}
