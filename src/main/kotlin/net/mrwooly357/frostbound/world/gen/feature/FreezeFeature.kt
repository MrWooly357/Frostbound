package net.mrwooly357.frostbound.world.gen.feature

import net.minecraft.core.BlockPos.MutableBlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.levelgen.Heightmap
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration

class FreezeFeature : Feature<NoneFeatureConfiguration>(NoneFeatureConfiguration.CODEC) {


    override fun place(context: FeaturePlaceContext<NoneFeatureConfiguration>): Boolean {
        val level = context.level()
        val origin = context.origin()
        val topPos = MutableBlockPos()
        val belowPos = MutableBlockPos()

        for (dx in 0..15) {
            for (dz in 0..15) {
                val x = origin.x + dx
                val z = origin.z + dz
                topPos.set(x, level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z), z)
                belowPos.set(topPos).move(Direction.DOWN, 1)

                if (level.getBiome(topPos).value().shouldFreeze(level, belowPos, false))
                    level.setBlock(belowPos, Blocks.ICE.defaultBlockState(), Block.UPDATE_CLIENTS)
            }
        }

        return true
    }
}
