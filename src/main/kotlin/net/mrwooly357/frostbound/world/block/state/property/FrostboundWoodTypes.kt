package net.mrwooly357.frostbound.world.block.state.property

import net.fabricmc.fabric.api.`object`.builder.v1.block.type.WoodTypeBuilder
import net.minecraft.world.level.block.state.properties.BlockSetType
import net.minecraft.world.level.block.state.properties.WoodType
import net.mrwooly357.frostbound.Frostbound

object FrostboundWoodTypes {

    val SNOWFIR: WoodType = register(
        "snowfir",
        WoodTypeBuilder.copyOf(WoodType.SPRUCE),
        FrostboundBlockSetTypes.SNOWFIR
    )


    fun register(id: String, builder: (WoodTypeBuilder) -> WoodTypeBuilder, setType: BlockSetType): WoodType = register(id, builder(WoodTypeBuilder()), setType)

    fun register(id: String, builder: WoodTypeBuilder, setType: BlockSetType): WoodType = builder.register(Frostbound.id(id), setType)
}
