package dev.ivalea.ethermist.util;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.item.WandAttributes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EMAttributes {

    public static final ResourceLocation BASE_WAND_COOLDOWN_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_cooldown");
    public static final ResourceLocation BASE_WAND_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_damage");
    public static final ResourceLocation BASE_WAND_PROJECTILE_SPEED_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_projectile_speed");
    public static final ResourceLocation BASE_WAND_KNOCKBACK_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_knockback");
    public static final ResourceLocation BASE_WAND_PROJECTILE_LIFESPAN_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_projectile_lifespan");
    public static final ResourceLocation BASE_WAND_ACCURACY_ID = ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "base_wand_accuracy");

    public static final DeferredRegister<Attribute> EM_ATTRIBUTES =
            DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, Ethermist.MODID);

    public static final DeferredHolder<Attribute, Attribute> WAND_DAMAGE = EM_ATTRIBUTES.register("wand.base_damage", () ->
            new WandAttributes("attribute.ethermist.wand.base_damage", 1.0F, 1.0F, 1024.0F).setSyncable(true).setSentiment(Attribute.Sentiment.POSITIVE));

    public static final DeferredHolder<Attribute, Attribute> COOLDOWN = EM_ATTRIBUTES.register("wand.cooldown", () ->
            new WandAttributes("attribute.ethermist.wand.cooldown", 0.25F, 0.25F, 1024.0F).setSyncable(true).setSentiment(Attribute.Sentiment.NEGATIVE));

    public static final DeferredHolder<Attribute, Attribute> PROJECTILE_SPEED = EM_ATTRIBUTES.register("wand.projectile_speed", () ->
            new WandAttributes("attribute.ethermist.wand.projectile_speed", 0.1F, 0.1F, 1024.0F).setSyncable(true).setSentiment(Attribute.Sentiment.POSITIVE));

    public static final DeferredHolder<Attribute, Attribute> WAND_KNOCKBACK = EM_ATTRIBUTES.register("wand.knockback", () ->
            new WandAttributes("attribute.ethermist.wand.knockback", 0.0F, 0.0F, 1024.0F).setSyncable(true).setSentiment(Attribute.Sentiment.POSITIVE));

    public static final DeferredHolder<Attribute, Attribute> LIFESPAN = EM_ATTRIBUTES.register("wand.lifespan", () ->
            new WandAttributes("attribute.ethermist.wand.lifespan", 0.25F, 0.25F, 1024.0F).setSyncable(true).setSentiment(Attribute.Sentiment.POSITIVE));

    public static final DeferredHolder<Attribute, Attribute> ACCURACY = EM_ATTRIBUTES.register("wand.wand_accuracy", () ->
            new WandAttributes("attribute.ethermist.wand.wand_accuracy", 0.0F, 0.0F, 1.0F).setSyncable(true).setSentiment(Attribute.Sentiment.POSITIVE));

    public static void register(IEventBus bus) {
        EM_ATTRIBUTES.register(bus);
    }

}
