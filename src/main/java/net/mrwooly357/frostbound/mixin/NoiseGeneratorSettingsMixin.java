package net.mrwooly357.frostbound.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.mrwooly357.frostbound.world.gen.surface_rule.NamespacedSurfaceRuleSource;
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleCategory;
import net.mrwooly357.frostbound.world.gen.surface_rule.SurfaceRuleManager;
import net.mrwooly357.frostbound.world.gen.FrostboundNoiseGeneratorSettingsMixinImpl;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseGeneratorSettings.class)
public abstract class NoiseGeneratorSettingsMixin implements FrostboundNoiseGeneratorSettingsMixinImpl {

    private Holder<SurfaceRuleCategory> surfaceRuleCategory = null;
    private NamespacedSurfaceRuleSource namespacedSurfaceRuleSource = null;


    @Override
    public void frostbound_setSurfaceRuleCategory(@NotNull Holder<@NotNull SurfaceRuleCategory> category) {
        surfaceRuleCategory = category;
    }

    @Inject(method = "surfaceRule", at = @At("RETURN"), cancellable = true)
    private void injectSurfaceRule(CallbackInfoReturnable<SurfaceRules.RuleSource> cir) {
        if (surfaceRuleCategory != null) {
            if (namespacedSurfaceRuleSource == null)
                namespacedSurfaceRuleSource = SurfaceRuleManager.INSTANCE.getNamespacedRuleSource(cir.getReturnValue(), surfaceRuleCategory);

            cir.setReturnValue(namespacedSurfaceRuleSource);
        }
    }
}
