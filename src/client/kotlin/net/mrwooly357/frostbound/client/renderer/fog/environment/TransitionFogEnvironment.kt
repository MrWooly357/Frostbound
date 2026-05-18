package net.mrwooly357.frostbound.client.renderer.fog.environment

import net.minecraft.client.Camera
import net.minecraft.client.DeltaTracker
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.renderer.fog.FogData
import net.minecraft.client.renderer.fog.environment.FogEnvironment
import net.minecraft.util.ARGB
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.material.FogType
import kotlin.math.abs

object TransitionFogEnvironment : FogEnvironment() {

    var FROM: FogEnvironment? = null
        set(value) {
            field = value
            updateCurrents = true
        }
    private var updateCurrents: Boolean = false
    var TO: FogEnvironment? = null
    var SPEED: Float = 0.025F
    private var PREV_RENDER_DISTANCE_START: Float = 0.0F
    private var CURRENT_RENDER_DISTANCE_START: Float = 0.0F
    private var PREV_RENDER_DISTANCE_END: Float = 0.0F
    private var CURRENT_RENDER_DISTANCE_END: Float = 0.0F
    private var PREV_ENVIRONMENTAL_START: Float = 0.0F
    private var CURRENT_ENVIRONMENTAL_START: Float = 0.0F
    private var PREV_ENVIRONMENTAL_END: Float = 0.0F
    private var CURRENT_ENVIRONMENTAL_END: Float = 0.0F
    private var PREV_SKY_END: Float = 0.0F
    private var CURRENT_SKY_END: Float = 0.0F
    private var PREV_CLOUD_END: Float = 0.0F
    private var CURRENT_CLOUD_END: Float = 0.0F
    private var PREV_ALPHA: Float = 0.0F
    private var CURRENT_ALPHA: Float = 0.0F
    private var PREV_RED: Float = 0.0F
    private var CURRENT_RED: Float = 0.0F
    private var PREV_GREEN: Float = 0.0F
    private var CURRENT_GREEN: Float = 0.0F
    private var PREV_BLUE: Float = 0.0F
    private var CURRENT_BLUE: Float = 0.0F


    fun tick(level: ClientLevel, camera: Camera, renderDistance: Float) {
        if (FROM != null && TO != null) {
            updatePrev()
            val toData = FogData()
            TO!!.setupFog(toData, camera, level, renderDistance, DeltaTracker.ONE)
            CURRENT_RENDER_DISTANCE_START += updatedCurrent(toData.renderDistanceStart, CURRENT_RENDER_DISTANCE_START)
            CURRENT_RENDER_DISTANCE_END += updatedCurrent(toData.renderDistanceEnd, CURRENT_RENDER_DISTANCE_END)
            CURRENT_ENVIRONMENTAL_START += updatedCurrent(toData.environmentalStart, CURRENT_ENVIRONMENTAL_START)
            CURRENT_ENVIRONMENTAL_END += updatedCurrent(toData.environmentalEnd, CURRENT_ENVIRONMENTAL_END)
            CURRENT_SKY_END += updatedCurrent(toData.skyEnd, CURRENT_SKY_END)
            CURRENT_CLOUD_END += updatedCurrent(toData.cloudEnd, CURRENT_CLOUD_END)
            val toColour = TO!!.getBaseColor(level, camera, renderDistance.toInt() / 16, DeltaTracker.ONE.getGameTimeDeltaPartialTick(false))
            CURRENT_ALPHA += updatedCurrent(ARGB.alphaFloat(toColour), CURRENT_ALPHA, true)
            CURRENT_RED += updatedCurrent(ARGB.redFloat(toColour), CURRENT_RED, true)
            CURRENT_GREEN += updatedCurrent(ARGB.greenFloat(toColour), CURRENT_GREEN, true)
            CURRENT_BLUE += updatedCurrent(ARGB.blueFloat(toColour), CURRENT_BLUE, true)
        }
    }

    private fun updatedCurrent(target: Float, current: Float, colour: Boolean = false): Float {
        val diff = target - current

        if (abs(diff) < 0.001F)
            return 0.0F
        else {
            var multiplier = SPEED

            if (!colour && target > current)
                multiplier *= 0.05F

            return diff * multiplier
        }
    }

    override fun setupFog(fog: FogData, camera: Camera, level: ClientLevel, renderDistance: Float, deltaTracker: DeltaTracker) {
        val delta = deltaTracker.getGameTimeDeltaPartialTick(false)
        fog.renderDistanceStart = lerp(PREV_RENDER_DISTANCE_START, CURRENT_RENDER_DISTANCE_START, delta)
        fog.renderDistanceEnd = lerp(PREV_RENDER_DISTANCE_END, CURRENT_RENDER_DISTANCE_END, delta)
        fog.environmentalStart = lerp(PREV_ENVIRONMENTAL_START, CURRENT_ENVIRONMENTAL_START, delta)
        fog.environmentalEnd = lerp(PREV_ENVIRONMENTAL_END, CURRENT_ENVIRONMENTAL_END, delta)
        fog.skyEnd = lerp(PREV_SKY_END, CURRENT_SKY_END, delta)
        fog.cloudEnd = lerp(PREV_CLOUD_END, CURRENT_CLOUD_END, delta)
    }

    override fun isApplicable(type: FogType?, entity: Entity): Boolean = false

    override fun getBaseColor(level: ClientLevel, camera: Camera, renderDistance: Int, partialTicks: Float): Int {
        if (FROM != null && TO != null) {
            if (updateCurrents) {
                val fromData = FogData()
                FROM!!.setupFog(fromData, camera, level, renderDistance * 16.0F, DeltaTracker.ONE)
                CURRENT_RENDER_DISTANCE_START = fromData.renderDistanceStart
                CURRENT_RENDER_DISTANCE_END = fromData.renderDistanceEnd
                CURRENT_ENVIRONMENTAL_START = fromData.environmentalStart
                CURRENT_ENVIRONMENTAL_END = fromData.environmentalEnd
                CURRENT_SKY_END = fromData.skyEnd
                CURRENT_CLOUD_END = fromData.cloudEnd
                val fromColour = FROM!!.getBaseColor(level, camera, renderDistance, DeltaTracker.ZERO.getGameTimeDeltaPartialTick(false))
                CURRENT_ALPHA = ARGB.alphaFloat(fromColour)
                CURRENT_RED = ARGB.redFloat(fromColour)
                CURRENT_GREEN = ARGB.greenFloat(fromColour)
                CURRENT_BLUE = ARGB.blueFloat(fromColour)
                updatePrev()
                updateCurrents = false
            }

            return ARGB.colorFromFloat(
                lerp(PREV_ALPHA, CURRENT_ALPHA, partialTicks),
                lerp(PREV_RED, CURRENT_RED, partialTicks),
                lerp(PREV_GREEN, CURRENT_GREEN, partialTicks),
                lerp(PREV_BLUE, CURRENT_BLUE, partialTicks)
            )
        } else
            return super.getBaseColor(level, camera, renderDistance, partialTicks)
    }

    private fun updatePrev() {
        PREV_RENDER_DISTANCE_START = CURRENT_RENDER_DISTANCE_START
        PREV_RENDER_DISTANCE_END = CURRENT_RENDER_DISTANCE_END
        PREV_ENVIRONMENTAL_START = CURRENT_ENVIRONMENTAL_START
        PREV_ENVIRONMENTAL_END = CURRENT_ENVIRONMENTAL_END
        PREV_SKY_END = CURRENT_SKY_END
        PREV_CLOUD_END = CURRENT_CLOUD_END
        PREV_ALPHA = CURRENT_ALPHA
        PREV_RED = CURRENT_RED
        PREV_GREEN = CURRENT_GREEN
        PREV_BLUE = CURRENT_BLUE
    }

    private fun lerp(a: Float, b: Float, t: Float): Float = a + (b - a) * t

    fun transitionFinished(camera: Camera, level: ClientLevel, renderDistanceInBlocks: Float, renderDistanceInChunks: Float): Boolean {
        val toData = FogData()
        TO?.setupFog(toData, camera, level, renderDistanceInBlocks, DeltaTracker.ONE)
        val partialTicks = DeltaTracker.ONE.getGameTimeDeltaPartialTick(false)
        val i = renderDistanceInChunks.toInt()
        val toColour = TO?.getBaseColor(level, camera, i, partialTicks) ?: NoneFogEnvironment.getBaseColor(level, camera, i, partialTicks)

        return closeEnough(CURRENT_RENDER_DISTANCE_START, toData.renderDistanceStart)
                && closeEnough(CURRENT_RENDER_DISTANCE_END, toData.renderDistanceEnd)
                && closeEnough(CURRENT_ENVIRONMENTAL_START, toData.environmentalStart)
                && closeEnough(CURRENT_ENVIRONMENTAL_END, toData.environmentalEnd)
                && closeEnough(CURRENT_SKY_END, toData.skyEnd)
                && closeEnough(CURRENT_CLOUD_END, toData.cloudEnd)
                && closeEnough(CURRENT_ALPHA, ARGB.alphaFloat(toColour), 0.001F)
                && closeEnough(CURRENT_RED, ARGB.redFloat(toColour), 0.001F)
                && closeEnough(CURRENT_GREEN, ARGB.greenFloat(toColour), 0.001F)
                && closeEnough(CURRENT_BLUE, ARGB.blueFloat(toColour), 0.001F)
    }

    private fun closeEnough(a: Float, b: Float, epsilon: Float = 0.01F): Boolean = abs(a - b) < epsilon
}
