package net.mrwooly357.frostbound.world.attachment

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate
import net.fabricmc.fabric.api.attachment.v1.AttachmentType
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.temperature.Temperature
import net.mrwooly357.frostbound.world.weather.Weather

object FrostboundAttachmentTypes {

    val WEATHER_MANAGER: AttachmentType<Weather.Manager.Data> = register(
        "weather_manager"
    ) {
        builder ->
        builder
            .initializer(Weather.Manager.Data::default)
            .persistent(Weather.Manager.Data.CODEC)
    }
    val CLIENT_WEATHER: AttachmentType<Weather.ClientData> = register(
        "client_weather"
    ) { builder ->
        builder
            .initializer(Weather.ClientData::default)
            .persistent(Weather.ClientData.CODEC)
            .syncWith(Weather.ClientData.STREAM_CODEC, AttachmentSyncPredicate.all())
    }
    val TEMPERATURE_MANAGER: AttachmentType<Temperature.Manager.Data> = register(
        "temperature_manager"
    ) { builder ->
        builder
            .persistent(Temperature.Manager.Data.CODEC)
    }
    val CLIENT_TEMPERATURE: AttachmentType<Temperature.ClientData> = register(
        "client_temperature"
    ) {
        builder ->
        builder
            .initializer { Temperature.ClientData.DEFAULT }
            .persistent(Temperature.ClientData.CODEC)
            .syncWith(Temperature.ClientData.STREAM_CODEC, AttachmentSyncPredicate.all())
    }


    private fun <A : Any> register(id: String, builderFactory: (builder: AttachmentRegistry.Builder<A>) -> AttachmentRegistry.Builder<A>): AttachmentType<A> =
        AttachmentRegistry.create(Frostbound.id(id)) { builderFactory(it) }
}
