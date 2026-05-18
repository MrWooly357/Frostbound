package net.mrwooly357.frostbound.world.command.argument

import com.google.gson.JsonParser
import com.mojang.brigadier.StringReader
import com.mojang.brigadier.arguments.ArgumentType
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.exceptions.CommandSyntaxException
import com.mojang.brigadier.suggestion.Suggestions
import com.mojang.brigadier.suggestion.SuggestionsBuilder
import com.mojang.serialization.JsonOps
import net.minecraft.commands.CommandBuildContext
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.SharedSuggestionProvider
import net.minecraft.core.HolderLookup
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.mrwooly357.frostbound.core.registries.FrostboundRegistryIds
import net.mrwooly357.frostbound.world.weather.Weather
import java.util.concurrent.CompletableFuture

class WeatherArgumentType(
    private val registryLookup: HolderLookup<Weather.Type<*>>
) : ArgumentType<Weather> {

    constructor(
        context: CommandBuildContext
    ) : this(
        registryLookup = context.lookupOrThrow(FrostboundRegistryIds.WEATHER_TYPE)
    )


    companion object {


        fun get(context: CommandContext<CommandSourceStack>, id: String): Weather = context.getArgument(id, Weather::class.java)
    }


    override fun parse(reader: StringReader): Weather? {
        try {
            val id = Identifier.read(reader)
            reader.expect(' ')
            val weather = registryLookup.getOrThrow(
                ResourceKey.create(
                    FrostboundRegistryIds.WEATHER_TYPE,
                    id
                )
            )
                .value()
                .codec
                .codec()
                .parse(JsonOps.INSTANCE, JsonParser.parseString(reader.remaining))
                .resultOrPartial()
                .orElseThrow()
            reader.cursor = reader.totalLength

            return weather
        } catch (e : Exception) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException().create(e)
        }
    }

    override fun <S : Any> listSuggestions(context: CommandContext<S>, builder: SuggestionsBuilder): CompletableFuture<Suggestions> {
        return SharedSuggestionProvider.listSuggestions(context, builder, FrostboundRegistryIds.WEATHER_TYPE, SharedSuggestionProvider.ElementSuggestionType.ELEMENTS)
    }
}
