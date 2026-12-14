package dev.ivalea.ethermist.enchantment.base_enchants;

import dev.ivalea.ethermist.enchantment.IWandBaseEffect;
import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import com.mojang.serialization.MapCodec;

public class ArcaneVelocityEnchant implements IWandBaseEffect {

    public static final MapCodec<ArcaneVelocityEnchant> CODEC = MapCodec.unit(ArcaneVelocityEnchant::new);

    @Override
    public MapCodec<? extends IWandBaseEffect> codec() {
        return CODEC;
    }

    @Override
    public void modifyWandAttributes(WandAttributeState state, int level) {
        state.modifyExistingAttribute(EMAttributes.PROJECTILE_SPEED, WandAttributeState.Operation.ADDITION, ((level + 1) * 0.25f));
    }

}
