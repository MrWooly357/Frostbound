package net.mrwooly357.frostbound.world

import net.mrwooly357.frostbound.world.weather.ClientWeatherProviderMixinImpl
import net.mrwooly357.frostbound.world.weather.WeatherManagerProviderMixinImpl

interface FrostboundLevel : WeatherManagerProviderMixinImpl, ClientWeatherProviderMixinImpl {}
