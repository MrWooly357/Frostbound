package net.mrwooly357.frostbound.client.renderer.fog.environment

import net.minecraft.client.Camera
import net.minecraft.client.DeltaTracker
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.renderer.fog.FogData
import net.minecraft.client.renderer.fog.environment.FogEnvironment
import net.minecraft.util.ARGB
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.LightLayer
import net.minecraft.world.level.material.FogType
import net.mrwooly357.frostbound.biomeKey
import net.mrwooly357.frostbound.clientWeatherIn
import net.mrwooly357.frostbound.world.weather.BlizzardWeather

object BlizzardFogEnvironment : FogEnvironment() {

    private var PREV_MIN_DISTANCE: Float = 0.0F
    private var CURRENT_MIN_DISTANCE: Float = 0.0F
    private var PREV_MAX_DISTANCE: Float = 0.0F
    private var CURRENT_MAX_DISTANCE: Float = 0.0F
    var PREV_COLOUR_FACTOR = 1.0F
    var CURRENT_COLOUR_FACTOR = 1.0F
    private val COLOUR = ARGB.color(127, 161, 182, 210)


    fun tick(level: ClientLevel, camera: Camera, renderDistance: Float) {
        val entity = camera.entity()

        if (entity != null) {
            PREV_MIN_DISTANCE = CURRENT_MIN_DISTANCE
            PREV_MAX_DISTANCE = CURRENT_MAX_DISTANCE
            val pos = entity.blockPosition()
            val weather = level.clientWeatherIn(level.biomeKey(pos))
            val strength = if (weather is BlizzardWeather) weather.strength.toFloat() else 1.0F
            val targetMin: Float
            val targetMax: Float

            if (entity.isSpectator) {
                targetMin = 0.0F
                targetMax = renderDistance * 0.25F / strength
            } else {
                val light = level.getBrightness(LightLayer.BLOCK, pos)
                targetMin = 4.0F - strength + light
                targetMax = 16.0F / strength + light
            }

            CURRENT_MIN_DISTANCE += (targetMin - CURRENT_MIN_DISTANCE) * 0.05F
            CURRENT_MAX_DISTANCE += (targetMax - CURRENT_MAX_DISTANCE) * 0.05F
        }

        PREV_COLOUR_FACTOR = CURRENT_COLOUR_FACTOR
        CURRENT_COLOUR_FACTOR += (1.0F - level.skyDarken / 15.0F - CURRENT_COLOUR_FACTOR) * 0.05F
    }

    override fun setupFog(fog: FogData, camera: Camera, level: ClientLevel, renderDistance: Float, deltaTracker: DeltaTracker) {
        val delta = deltaTracker.getGameTimeDeltaPartialTick(false)
        fog.environmentalStart = PREV_MIN_DISTANCE + (CURRENT_MIN_DISTANCE - PREV_MIN_DISTANCE) * delta
        val max = PREV_MAX_DISTANCE + (CURRENT_MAX_DISTANCE - PREV_MAX_DISTANCE) * delta
        fog.environmentalEnd = max
        fog.skyEnd = max
        fog.cloudEnd = max
    }

    override fun isApplicable(type: FogType?, entity: Entity): Boolean = type == FogType.FROSTBOUND_BLIZZARD

    override fun getBaseColor(level: ClientLevel, camera: Camera, renderDistance: Int, partialTicks: Float): Int {
        val factor = PREV_COLOUR_FACTOR + (CURRENT_COLOUR_FACTOR - PREV_COLOUR_FACTOR) * partialTicks

        return ARGB.colorFromFloat(
            ARGB.alphaFloat(COLOUR),
            ARGB.redFloat(COLOUR) * factor,
            ARGB.greenFloat(COLOUR) * factor,
            ARGB.blueFloat(COLOUR) * factor
        )
    }
}
