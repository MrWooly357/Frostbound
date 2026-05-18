package net.mrwooly357.frostbound.world.block

import net.minecraft.world.level.block.grower.TreeGrower
import net.mrwooly357.frostbound.Frostbound
import net.mrwooly357.frostbound.world.gen.feature.configured.FrostboundTreeFeatures
import java.util.*

object FrostboundTreeGrowers {

    val SNOWFIR: TreeGrower = TreeGrower(
        "${Frostbound.MOD_ID}:snowfir",
        Optional.of(FrostboundTreeFeatures.megaSnowfir()),
        Optional.of(FrostboundTreeFeatures.snowfir()),
        Optional.empty()
    )
}
