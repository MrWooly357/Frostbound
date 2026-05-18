package net.mrwooly357.frostbound.world.gen.surface_rule

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.util.KeyDispatchDataCodec
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.levelgen.SurfaceRules

data class NamespacedSurfaceRuleSource(
    val base: SurfaceRules.RuleSource,
    val sources: Map<String, SurfaceRules.RuleSource>
) : SurfaceRules.RuleSource {


    companion object {

        val CODEC: KeyDispatchDataCodec<NamespacedSurfaceRuleSource> = KeyDispatchDataCodec.of(
            RecordCodecBuilder.mapCodec { instance ->
                instance.group(
                    SurfaceRules.RuleSource.CODEC.fieldOf("base").forGetter(NamespacedSurfaceRuleSource::base),
                    Codec.unboundedMap(Codec.STRING, SurfaceRules.RuleSource.CODEC).fieldOf("sources").forGetter(NamespacedSurfaceRuleSource::sources)
                )
                    .apply(instance, ::NamespacedSurfaceRuleSource)
            }
        )
    }


    override fun codec(): KeyDispatchDataCodec<NamespacedSurfaceRuleSource> = CODEC

    override fun apply(context: SurfaceRules.Context): SurfaceRules.SurfaceRule {
        val rules = hashMapOf<String, SurfaceRules.SurfaceRule>()
        sources.entries.forEach { entry -> rules[entry.key] = entry.value.apply(context) }

        return NamespacedRule(context, base.apply(context), rules.toMap())
    }


    data class NamespacedRule(
        val context: SurfaceRules.Context,
        val base: SurfaceRules.SurfaceRule,
        val rules: Map<String, SurfaceRules.SurfaceRule>
    ) : SurfaceRules.SurfaceRule {


        override fun tryApply(x: Int, y: Int, z: Int): BlockState? {
            val biome = context.biome.get()
            var state: BlockState? = null

            if (biome.`is` { id -> rules.containsKey(id.identifier().namespace) })
                state = rules[biome.unwrapKey().get().identifier().namespace]?.tryApply(x, y, z)

            if (state == null)
                state = base.tryApply(x, y, z)

            return state
        }
    }
}
