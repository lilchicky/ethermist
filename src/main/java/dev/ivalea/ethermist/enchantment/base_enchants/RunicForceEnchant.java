package dev.ivalea.ethermist.enchantment.base_enchants;

import dev.ivalea.ethermist.enchantment.IWandBaseEffect;
import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import com.mojang.serialization.MapCodec;

public class RunicForceEnchant implements IWandBaseEffect {

    public static final MapCodec<RunicForceEnchant> CODEC = MapCodec.unit(RunicForceEnchant::new);

    @Override
    public MapCodec<? extends IWandBaseEffect> codec() {
        return CODEC;
    }

    @Override
    public void modifyWandAttributes(WandAttributeState state, int level) {
        state.modifyExistingAttribute(EMAttributes.WAND_KNOCKBACK, WandAttributeState.Operation.ADDITION, (level * 1.75f));
    }

}
