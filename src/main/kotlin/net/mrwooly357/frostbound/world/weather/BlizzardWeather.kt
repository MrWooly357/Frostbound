package net.mrwooly357.frostbound.world.weather

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.Holder
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.Identifier
import net.minecraft.util.ExtraCodecs
import net.minecraft.world.level.Level
import net.minecraft.world.phys.Vec3
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.biomeKey
import net.mrwooly357.frostbound.weatherManager

class BlizzardWeather(
    var strength: Int = 1,
    var wind: Vec3
) : Weather {


    companion object {

        const val MAX_STRENGTH: Int = 4
        val MAP_CODEC: MapCodec<BlizzardWeather> = RecordCodecBuilder.mapCodec {
            it.group(
                ExtraCodecs.intRange(1, MAX_STRENGTH).optionalFieldOf("strength", 1).forGetter(BlizzardWeather::strength),
                Vec3.CODEC.fieldOf("wind").forGetter(BlizzardWeather::wind)
            )
                .apply(it, ::BlizzardWeather)
        }
        val CODEC: Codec<BlizzardWeather> = MAP_CODEC.codec()
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, BlizzardWeather> = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, BlizzardWeather::strength,
            Vec3.STREAM_CODEC, BlizzardWeather::wind,
            ::BlizzardWeather
        )
        val TEMPERATURE_CHANGE_SOURCE_ID: Identifier = Frostbound.id("blizzard")
    }


    override fun type(): Holder<Weather.Type<BlizzardWeather>> = WeatherTypes.BLIZZARD

    override fun tick(level: Level) {
        level.players().forEach { player ->
            if (level.isClientSide) {
            } else if (level.weatherManager().weatherIn(level.biomeKey(player.blockPosition())) is BlizzardWeather) {
            }
        }
    }
}
