package net.mrwooly357.frostbound.client.renderer.fog.environment

import net.minecraft.client.renderer.fog.FogRenderer
import net.minecraft.client.renderer.fog.environment.FogEnvironment

object FrostboundFogEnvironments {

    init {
        add(NoneFogEnvironment)
        add(TransitionFogEnvironment)
        add(BlizzardFogEnvironment)
    }


    private fun add(environment: FogEnvironment) {
        FogRenderer.FOG_ENVIRONMENTS.add(environment)
    }
}
