package net.mrwooly357.frostbound.world.block.state.property

import net.fabricmc.fabric.api.`object`.builder.v1.block.type.BlockSetTypeBuilder
import net.minecraft.world.level.block.state.properties.BlockSetType
import net.mrwooly357.frostbound.Frostbound

object FrostboundBlockSetTypes {

    val SNOWFIR: BlockSetType = register(
        "snowfir",
        BlockSetTypeBuilder.copyOf(BlockSetType.SPRUCE)
    )


    private fun register(id: String, builder: (BlockSetTypeBuilder) -> BlockSetTypeBuilder): BlockSetType = register(id, builder(BlockSetTypeBuilder()))

    private fun register(id: String, builder: BlockSetTypeBuilder): BlockSetType = builder.register(Frostbound.id(id))
}
