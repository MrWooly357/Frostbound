package net.mrwooly357.frostbound.client.renderer.fog.environment

import net.minecraft.client.Camera
import net.minecraft.client.DeltaTracker
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.renderer.fog.FogData
import net.minecraft.client.renderer.fog.environment.FogEnvironment
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.material.FogType

object NoneFogEnvironment : FogEnvironment() {


    override fun setupFog(fog: FogData, camera: Camera, level: ClientLevel, renderDistance: Float, deltaTracker: DeltaTracker) {}

    override fun isApplicable(type: FogType?, entity: Entity): Boolean = type == FogType.NONE

    override fun providesColor(): Boolean = false
}
