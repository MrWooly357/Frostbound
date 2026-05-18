package net.mrwooly357.frostbound

import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier
import net.mrwooly357.frostbound.core.registries.FrostboundRegistries
import net.mrwooly357.frostbound.event.FrostboundServerEventHandlers
import net.mrwooly357.frostbound.world.attachment.FrostboundAttachmentTypes
import net.mrwooly357.frostbound.world.command.FrostboundCommands
import net.mrwooly357.frostbound.world.command.argument.FrostboundCommandArgumentTypes
import net.mrwooly357.frostbound.world.effect.FrostboundMobEffects
import net.mrwooly357.frostbound.world.entity.attribute.FrostboundAttributes
import net.mrwooly357.frostbound.world.gen.surface_rule.FrostboundSurfaceRuleData
import net.mrwooly357.frostbound.world.gen.surface_rule.FrostboundSurfaceRuleSources
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategories
import net.mrwooly357.frostbound.world.item.FrostboundItems
import net.mrwooly357.frostbound.world.item.creative_mode_tab.FrostboundCreativeModeTabs
import net.mrwooly357.frostbound.world.block.FrostboundBlocks
import net.mrwooly357.frostbound.world.block.entity.FrostboundBlockEntityTypes
import net.mrwooly357.frostbound.world.gen.feature.FrostboundFeatures
import net.mrwooly357.frostbound.world.temperature.*
import net.mrwooly357.frostbound.world.weather.WeatherTypes
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object Frostbound : ModInitializer {

	const val MOD_ID = "frostbound"
    val LOGGER: Logger = LoggerFactory.getLogger("Frostbound")
	val EMPTY: Identifier = id("empty")


	override fun onInitialize() {
		FrostboundRegistries
		WeatherTypes
		TemperatureTypes
		TemperatureChangeTypes
		TemperatureChangeSourceTypes
		TemperatureChangeFilterTypes
		TemperatureChangeProcessorTypes
		FrostboundBlocks
		FrostboundBlockEntityTypes
		FrostboundItems
		FrostboundCreativeModeTabs
		FrostboundAttributes
		FrostboundMobEffects
		FrostboundSurfaceRuleSources
		FrostboundSurfaceRuleData
		SurfaceRuleCategories
		FrostboundFeatures
		FrostboundAttachmentTypes
		FrostboundServerEventHandlers
		FrostboundCommands
		FrostboundCommandArgumentTypes
	}

	fun id(id: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, id)
}
