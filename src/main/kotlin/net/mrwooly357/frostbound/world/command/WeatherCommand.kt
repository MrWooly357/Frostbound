package net.mrwooly357.frostbound.world.command

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.commands.arguments.ResourceArgument
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.server.permissions.Permissions
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.weatherManager
import net.mrwooly357.frostbound.world.command.argument.WeatherArgumentType

object WeatherCommand {

    const val GET_MESSAGE_KEY = "command.${Frostbound.MOD_ID}.weather.get"
    const val SET_MESSAGE_KEY = "command.${Frostbound.MOD_ID}.weather.set"
    const val REMOVE_MESSAGE_KEY = "command.${Frostbound.MOD_ID}.weather.remove"


    fun register() {
        CommandRegistrationCallback.EVENT.register { dispatcher, context, _ ->
            dispatcher.register(
                Commands.literal("frostbound_weather")
                    .requires(::canExecute)
                    .then(
                        Commands.literal("get")
                            .then(
                                Commands.argument("biome", ResourceArgument.resource(context, Registries.BIOME))
                                    .executes(::executeGet)
                            )
                    )
                    .then(
                        Commands.literal("set")
                            .then(
                                Commands.argument("biome", ResourceArgument.resource(context, Registries.BIOME))
                                    .then(
                                        Commands.argument("weather", WeatherArgumentType(context = context))
                                            .executes(::executeSet)
                                    )
                            )
                    )
                    .then(
                        Commands.literal("remove")
                            .then(
                                Commands.argument("biome", ResourceArgument.resource(context, Registries.BIOME))
                                    .executes(::executeRemove)
                            )
                    )
            )
        }
    }

    private fun canExecute(sourceStack: CommandSourceStack): Boolean = sourceStack.permissions().hasPermission(Permissions.COMMANDS_MODERATOR)

    private fun executeGet(context: CommandContext<CommandSourceStack>): Int {
        val source = context.source
        source.sendSuccess(
            {
                Component.translatable(
                    GET_MESSAGE_KEY,
                    (source.level.weatherManager().weatherIn(ResourceArgument.getResource(context, "biome", Registries.BIOME).key())?.type()?.value()?.id?.identifier() ?: Frostbound.EMPTY).toString()
                )
            },
            false
        )

        return Command.SINGLE_SUCCESS
    }

    private fun executeSet(context: CommandContext<CommandSourceStack>): Int {
        val source = context.source
        val level = source.level
        val biomeId = ResourceArgument.getResource(context, "biome", Registries.BIOME).key()
        val weather = WeatherArgumentType.get(context, "weather")
        level.weatherManager().setWeatherIn(biomeId, weather, level, level)
        source.sendSuccess(
            {
                Component.translatable(
                    SET_MESSAGE_KEY,
                    biomeId.identifier().toString(),
                    weather.type().value().id.identifier().toString()
                )
            },
            true
        )

        return Command.SINGLE_SUCCESS
    }

    private fun executeRemove(context: CommandContext<CommandSourceStack>): Int {
        val source = context.source
        val level = source.level
        val biomeId = ResourceArgument.getResource(context, "biome", Registries.BIOME).key()
        level.weatherManager().removeWeatherIn(biomeId, level, level)
        source.sendSuccess(
            {
                Component.translatable(
                    REMOVE_MESSAGE_KEY,
                    biomeId.identifier().toString()
                )
            },
            true
        )

        return Command.SINGLE_SUCCESS
    }
}
