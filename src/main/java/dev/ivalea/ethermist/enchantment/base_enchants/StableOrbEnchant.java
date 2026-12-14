package dev.ivalea.ethermist.enchantment.base_enchants;

import dev.ivalea.ethermist.enchantment.IWandBaseEffect;
import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import com.mojang.serialization.MapCodec;

public class StableOrbEnchant implements IWandBaseEffect {

    public static final MapCodec<StableOrbEnchant> CODEC = MapCodec.unit(StableOrbEnchant::new);

    @Override
    public MapCodec<? extends IWandBaseEffect> codec() {
        return CODEC;
    }

    @Override
    public void modifyWandAttributes(WandAttributeState state, int level) {
        state.modifyExistingAttribute(EMAttributes.ACCURACY, WandAttributeState.Operation.MULT, 1.0f + (float)(1 / Math.pow((level + 1), 0.95f)));
    }

}
