package dev.ivalea.ethermist.enchantment.enchant_registries;

import dev.ivalea.ethermist.enchantment.augment_enchants.*;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.enchantment.IWandAugmentEffect;
import dev.ivalea.ethermist.enchantment.augment_enchants.*;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EMWandAugments {

    public static final DeferredRegister<MapCodec<? extends IWandAugmentEffect>> EM_WAND_AUGMENTS =
            DeferredRegister.create(EMRegistries.WAND_AUGMENT_EFFECT.getRegistryName(), Ethermist.MODID);
    // ----------

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_SPRAY =
            EM_WAND_AUGMENTS.register("augment_spray", () -> AugmentSprayEnchant.CODEC);

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_FOCUS =
            EM_WAND_AUGMENTS.register("augment_focus", () -> AugmentFocusEnchant.CODEC);

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_METEOR =
            EM_WAND_AUGMENTS.register("augment_meteor", () -> AugmentMeteorEnchant.CODEC);

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_SPLIT =
            EM_WAND_AUGMENTS.register("augment_split", () -> AugmentSplitEnchant.CODEC);

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_HOMING =
            EM_WAND_AUGMENTS.register("augment_homing", () -> AugmentHomingEnchant.CODEC);

    public static final DeferredHolder<MapCodec<? extends IWandAugmentEffect>, MapCodec<? extends IWandAugmentEffect>> AUGMENT_AOE =
            EM_WAND_AUGMENTS.register("augment_aoe", () -> AugmentAOEEnchant.CODEC);

    // ----------
    public static void register(IEventBus bus) {
        EM_WAND_AUGMENTS.register(bus);
    }

}
