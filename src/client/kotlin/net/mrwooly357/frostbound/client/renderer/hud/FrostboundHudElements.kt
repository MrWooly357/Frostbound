package net.mrwooly357.frostbound.client.renderer.hud

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.resources.Identifier
import net.mrwooly357.frostbound.*
import net.mrwooly357.frostbound.client.world.temperature.TemperatureIconTextures

object FrostboundHudElements {

    val TEMPERATURE_INDICATOR = registerBefore(
        "temperature_indicator",
        VanillaHudElements.HOTBAR
    ) { graphics, _ ->
        val client = Minecraft.getInstance()
        client.player?.let { player ->
            val time = player.level().gameTime

            if (!player.isCreative) {
                val normal = player.normalTemperature()
                val temperature = player.clientTemperature()
                var sprite = TemperatureIconTextures.REGULAR
                val stepPos = ((temperature - normal) / (player.maxTemperature() - normal) * 8.0F).toInt()
                var xOffset = 0

                if (stepPos > 0) {
                    sprite = when (stepPos.coerceAtMost(8)) {
                        1 -> TemperatureIconTextures.WARM
                        2 -> TemperatureIconTextures.HOT
                        3 -> TemperatureIconTextures.SWELTERING
                        4 -> TemperatureIconTextures.SCORCHING
                        5 -> TemperatureIconTextures.SEARING
                        6 -> TemperatureIconTextures.BLISTERING
                        7 -> TemperatureIconTextures.INCINERATING
                        8 -> TemperatureIconTextures.INFERNAL
                        else -> TemperatureIconTextures.REGULAR
                    }

                    if (stepPos >= 6 && time % 3L == 0L)
                        xOffset = if (time % 2L == 0L)
                            2
                        else
                            -2
                } else {
                    val stepNeg = ((normal - temperature) / (normal - player.minTemperature()) * 8.0F).toInt()

                    if (stepNeg > 0) {
                        sprite = when (stepNeg.coerceAtMost(8)) {
                            else -> TemperatureIconTextures.REGULAR
                        }

                        if (stepNeg >= 6 && time % 3L == 0L)
                            xOffset = if (time % 2L == 0L)
                                2
                            else
                                -2
                    }
                }

                val width = sprite.width
                var height = sprite.height
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite.texture, graphics.guiWidth() / 2 - 3 - (width / 2 - 3) + xOffset, graphics.guiHeight() - 54 - (height / 2 - 6), width, height)
            }
        }
    }


    private fun registerBefore(id: String, before: Identifier, element: HudElement): Identifier {
        val idx = Frostbound.id(id)
        HudElementRegistry.attachElementBefore(before, idx, element)

        return idx
    }
}
