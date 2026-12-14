package dev.ivalea.ethermist.enchantment.base_enchants;

import dev.ivalea.ethermist.enchantment.IWandBaseEffect;
import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import com.mojang.serialization.MapCodec;

public class EnduringMagicEnchant implements IWandBaseEffect {

    public static final MapCodec<EnduringMagicEnchant> CODEC = MapCodec.unit(EnduringMagicEnchant::new);

    @Override
    public MapCodec<? extends IWandBaseEffect> codec() {
        return CODEC;
    }

    @Override
    public void modifyWandAttributes(WandAttributeState state, int level) {
        state.modifyExistingAttribute(EMAttributes.LIFESPAN, WandAttributeState.Operation.MULT, (level + 1));
    }

}
