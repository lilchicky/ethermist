package dev.ivalea.ethermist.enchantment.augment_enchants;

import dev.ivalea.ethermist.enchantment.IWandAugmentEffect;
import com.mojang.serialization.MapCodec;

public class AugmentHomingEnchant implements IWandAugmentEffect {

    public static final MapCodec<AugmentHomingEnchant> CODEC = MapCodec.unit(AugmentHomingEnchant::new);

    @Override
    public MapCodec<? extends IWandAugmentEffect> codec() {
        return CODEC;
    }

    @Override
    public boolean doesProjectileHome() {
        return true;
    }
}
