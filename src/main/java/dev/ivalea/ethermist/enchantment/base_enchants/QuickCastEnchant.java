package dev.ivalea.ethermist.enchantment.base_enchants;

import dev.ivalea.ethermist.enchantment.IWandBaseEffect;
import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import com.mojang.serialization.MapCodec;

public class QuickCastEnchant implements IWandBaseEffect {

    public static final MapCodec<QuickCastEnchant> CODEC = MapCodec.unit(QuickCastEnchant::new);

    @Override
    public MapCodec<? extends IWandBaseEffect> codec() {
        return CODEC;
    }

    @Override
    public void modifyWandAttributes(WandAttributeState state, int level) {
        state.modifyExistingAttribute(EMAttributes.COOLDOWN, WandAttributeState.Operation.MULT, (float)(1 / Math.pow((level + 1), 0.3f)));
    }

}
