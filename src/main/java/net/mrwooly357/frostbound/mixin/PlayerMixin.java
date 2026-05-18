package net.mrwooly357.frostbound.mixin;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.mrwooly357.frostbound.world.entity.attribute.FrostboundAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {


    @Inject(method = "createAttributes", at = @At("RETURN"), cancellable = true)
    private static void injectCreateLivingAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.setReturnValue(
                cir.getReturnValue()
                        .add(FrostboundAttributes.INSTANCE.getNORMAL_TEMPERATURE(), 36.6F)
                        .add(FrostboundAttributes.INSTANCE.getMIN_TEMPERATURE(), 25.0F)
                        .add(FrostboundAttributes.INSTANCE.getMAX_TEMPERATURE(), 45.0F)
        );
    }
}
