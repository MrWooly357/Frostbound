package net.mrwooly357.frostbound.mixin;

import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.mrwooly357.frostbound.world.attachment.FrostboundAttachmentTypes;
import net.mrwooly357.frostbound.world.entity.attribute.FrostboundAttributes;
import net.mrwooly357.frostbound.world.temperature.Temperature;
import net.mrwooly357.frostbound.world.temperature.ClientTemperatureProviderMixinImpl;
import net.mrwooly357.frostbound.world.temperature.TemperatureManagerProviderMixinImpl;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements TemperatureManagerProviderMixinImpl, ClientTemperatureProviderMixinImpl {


    @Inject(method = "createLivingAttributes", at = @At("RETURN"), cancellable = true)
    private static void injectCreateLivingAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.setReturnValue(
                cir.getReturnValue()
                        .add(FrostboundAttributes.INSTANCE.getNORMAL_TEMPERATURE())
                        .add(FrostboundAttributes.INSTANCE.getMIN_TEMPERATURE())
                        .add(FrostboundAttributes.INSTANCE.getMAX_TEMPERATURE())
        );
    }

    @Override
    public Temperature.@NotNull Manager frostbound_temperatureManager() {
        return ((AttachmentTarget) this).getAttachedOrCreate(
                FrostboundAttachmentTypes.INSTANCE.getTEMPERATURE_MANAGER(),
                () -> new Temperature.Manager.Data(new Temperature.Manager(
                        frostbound_createTemperature(),
                        (float) getAttributeValue(FrostboundAttributes.INSTANCE.getMIN_TEMPERATURE()),
                        (float) getAttributeValue(FrostboundAttributes.INSTANCE.getMAX_TEMPERATURE()),
                        new HashMap<>(),
                        new HashMap<>()
                ))
        ).getValue();
    }

    @Override
    public @NotNull Temperature frostbound_createTemperature() {
        return new Temperature.Dynamic((float) getAttributeValue(FrostboundAttributes.INSTANCE.getNORMAL_TEMPERATURE()));
    }

    @Override
    public float frostbound_clientTemperature() {
        return ((AttachmentTarget) this).getAttachedOrCreate(
                FrostboundAttachmentTypes.INSTANCE.getCLIENT_TEMPERATURE(),
                () -> new Temperature.ClientData((float) getAttributeValue(FrostboundAttributes.INSTANCE.getNORMAL_TEMPERATURE()))
        ).getValue();
    }

    @Shadow
    public abstract double getAttributeValue(Holder<Attribute> attribute);

    @Override
    public void frostbound_setClientTemperature(float value) {
        ((AttachmentTarget) this).setAttached(FrostboundAttachmentTypes.INSTANCE.getCLIENT_TEMPERATURE(), new Temperature.ClientData(value));
    }
}
