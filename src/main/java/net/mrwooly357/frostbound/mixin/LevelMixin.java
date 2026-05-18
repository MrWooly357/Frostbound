package net.mrwooly357.frostbound.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.mrwooly357.frostbound.world.FrostboundLevel;
import net.mrwooly357.frostbound.world.attachment.FrostboundAttachmentTypes;
import net.mrwooly357.frostbound.world.weather.Weather;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

import java.util.HashMap;

@Mixin(Level.class)
public abstract class LevelMixin implements FrostboundLevel {


    @Override
    public Weather.@NotNull Manager frostbound_weatherManager() {
        return ((Level) (Object) this).getAttachedOrCreate(FrostboundAttachmentTypes.INSTANCE.getWEATHER_MANAGER()).getManager();
    }

    @Override
    public @NotNull Weather frostbound_clientWeatherIn(@NotNull ResourceKey<@NotNull Biome> biome) {
        return ((Level) (Object) this).getAttachedOrCreate(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER()).getMap().get(biome);
    }

    @Override
    public boolean frostbound_hasClientWeatherIn(@NotNull ResourceKey<@NotNull Biome> biome) {
        return ((Level) (Object) this).getAttachedOrCreate(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER()).getMap().containsKey(biome);
    }

    @Override
    public void frostbound_setClientWeatherIn(@NotNull ResourceKey<@NotNull Biome> biome, @NotNull Weather weather) {
        Level casted = (Level) (Object) this;
        HashMap<ResourceKey<Biome>, Weather> map = casted.getAttachedOrCreate(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER()).getMap();
        HashMap<ResourceKey<Biome>, Weather> newMap = new HashMap<>(map);
        newMap.put(biome, weather);
        casted.setAttached(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER(), new Weather.ClientData(newMap));
    }

    @Override
    public void frostbound_removeClientWeatherIn(@NotNull ResourceKey<@NotNull Biome> biome) {
        Level casted = (Level) (Object) this;
        HashMap<ResourceKey<Biome>, Weather> map = casted.getAttachedOrCreate(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER()).getMap();
        HashMap<ResourceKey<Biome>, Weather> newMap = new HashMap<>(map);
        newMap.remove(biome);
        casted.setAttached(FrostboundAttachmentTypes.INSTANCE.getCLIENT_WEATHER(), new Weather.ClientData(newMap));
    }
}
