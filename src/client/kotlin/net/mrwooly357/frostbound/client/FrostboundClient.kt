package net.mrwooly357.frostbound.client

import net.fabricmc.api.ClientModInitializer
import net.mrwooly357.frostbound.client.renderer.fog.environment.FrostboundFogEnvironments
import net.mrwooly357.frostbound.client.renderer.hud.FrostboundHudElements

object FrostboundClient : ClientModInitializer {


	override fun onInitializeClient() {
		FrostboundFogEnvironments
		FrostboundHudElements
	}
}
