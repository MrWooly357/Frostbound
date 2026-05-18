package net.mrwooly357.frostbound.mixin;

import net.minecraft.world.level.block.Block;
import net.mrwooly357.frostbound.world.block.FrostboundBlock;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Block.class)
public abstract class BlockMixin implements FrostboundBlock {}
