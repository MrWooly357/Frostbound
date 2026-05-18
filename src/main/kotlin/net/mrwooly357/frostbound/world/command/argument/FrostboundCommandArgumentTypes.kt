package net.mrwooly357.frostbound.world.command.argument

import com.mojang.brigadier.arguments.ArgumentType
import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry
import net.minecraft.commands.synchronization.ArgumentTypeInfo
import net.minecraft.commands.synchronization.SingletonArgumentInfo
import net.mrwooly357.frostbound.Frostbound

object FrostboundCommandArgumentTypes {

    init {
        register("weather", WeatherArgumentType::class.java, SingletonArgumentInfo.contextAware(::WeatherArgumentType))
    }


    private fun <A : ArgumentType<*>, T : ArgumentTypeInfo.Template<A>> register(id: String, clazz: Class<out A>, serializer: ArgumentTypeInfo<A, T>) {
        ArgumentTypeRegistry.registerArgumentType(Frostbound.id(id), clazz, serializer)
    }
}
