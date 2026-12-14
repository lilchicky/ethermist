package dev.ivalea.ethermist.enchantment;

import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMRegistries;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.function.Function;

public interface IWandBaseEffect {

    Codec<IWandBaseEffect> CODEC = Codec.lazyInitialized(() ->
            EMRegistries.WAND_BASE_EFFECT.getRegistry().get()
                    .byNameCodec()
                    .dispatch(IWandBaseEffect::codec, Function.identity())
    );

    MapCodec<? extends IWandBaseEffect> codec();

    void modifyWandAttributes(WandAttributeState state, int level);
    default void addGenericAttributes(ItemAttributeModifiers.Builder builder) {}

}
