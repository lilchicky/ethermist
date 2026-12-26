package dev.ivalea.ethermist.item.wands.wand_handle_effects;

import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.util.EMAttributes;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.ethermist.Ethermist;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public final class EMWandHandles {

    public static final DeferredRegister<WandHandle> EM_WAND_HANDLES =
            DeferredRegister.create(EMRegistries.WAND_HANDLES.getRegistryName(), Ethermist.MODID);

    // Default Wand Values
    public static final double DIAMOND_DURABILITY_MULT = 5.0;
    public static final double LAPIS_ENCHANTABILITY_MULT = 2.5;

    // WOODEN (default)
    public static final DeferredHolder<WandHandle, WandHandle> WOODEN =
            EM_WAND_HANDLES.register("wooden", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "wooden"),
                            "wooden",
                            List.of(),
                            new float[]{1f, 1f, 1f},
                            () -> Ingredient.of(ItemTags.PLANKS),
                            false,
                            false
                    )
            );

    // EMERALD: +2s lifespan
    public static final DeferredHolder<WandHandle, WandHandle> EMERALD =
            EM_WAND_HANDLES.register("emerald", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "emerald"),
                            "emerald",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_lifespan",
                                            EMAttributes.LIFESPAN,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "lifespan_handle"),
                                            2.0f,
                                            WandAttributeState.Operation.ADDITION
                                    )
                            ),
                            new float[]{0.086f, 0.839f, 0.380f},
                            () -> Ingredient.of(Tags.Items.GEMS_EMERALD),
                            true,
                            false
                    )
            );

    // GOLDEN: +3 damage
    public static final DeferredHolder<WandHandle, WandHandle> GOLDEN =
            EM_WAND_HANDLES.register("golden", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "golden"),
                            "golden",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_damage",
                                            EMAttributes.WAND_DAMAGE,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "damage_handle"),
                                            3.0f,
                                            WandAttributeState.Operation.ADDITION
                                    )
                            ),
                            new float[]{0.992f, 0.961f, 0.373f},
                            () -> Ingredient.of(Tags.Items.INGOTS_GOLD),
                            true,
                            false
                    )
            );

    // DIAMOND: Durability
    public static final DeferredHolder<WandHandle, WandHandle> DIAMOND =
            EM_WAND_HANDLES.register("diamond", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "diamond"),
                            "diamond",
                            List.of(),
                            new float[]{0.318f, 0.929f, 0.859f},
                            () -> Ingredient.of(Tags.Items.GEMS_DIAMOND),
                            true,
                            false,
                            DIAMOND_DURABILITY_MULT,
                            1.0
                    )
            );

    // LAPIS: Enchantability
    public static final DeferredHolder<WandHandle, WandHandle> LAPIS =
            EM_WAND_HANDLES.register("lapis", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "lapis"),
                            "lapis",
                            List.of(),
                            new float[]{0.196f, 0.357f, 0.741f},
                            () -> Ingredient.of(Tags.Items.GEMS_LAPIS),
                            true,
                            false,
                            1.0,
                            LAPIS_ENCHANTABILITY_MULT
                    )
            );

    // QUARTZ: +50% knockback
    public static final DeferredHolder<WandHandle, WandHandle> QUARTZ =
            EM_WAND_HANDLES.register("nether_quartz", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "nether_quartz"),
                            "nether_quartz",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_knockback",
                                            EMAttributes.WAND_KNOCKBACK,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "knockback_handle"),
                                            0.5f,
                                            WandAttributeState.Operation.PERCENT
                                    )
                            ),
                            new float[]{0.847f, 0.847f, 0.847f},
                            () -> Ingredient.of(Tags.Items.GEMS_QUARTZ),
                            true,
                            false
                    )
            );

    // REDSTONE: -2s cooldown
    public static final DeferredHolder<WandHandle, WandHandle> REDSTONE =
            EM_WAND_HANDLES.register("redstone", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "redstone"),
                            "redstone",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_cooldown",
                                            EMAttributes.COOLDOWN,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "cooldown_handle"),
                                            -2.0f,
                                            WandAttributeState.Operation.ADDITION
                                    )
                            ),
                            new float[]{0.965f, 0f, 0f},
                            () -> Ingredient.of(Tags.Items.DUSTS_REDSTONE),
                            true,
                            false
                    )
            );

    // GLOWSTONE: +25% projectile speed
    public static final DeferredHolder<WandHandle, WandHandle> GLOWSTONE =
            EM_WAND_HANDLES.register("glowstone", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "glowstone"),
                            "glowstone",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_projectile_speed",
                                            EMAttributes.PROJECTILE_SPEED,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "projectile_speed_handle"),
                                            0.25f,
                                            WandAttributeState.Operation.PERCENT
                                    )
                            ),
                            new float[]{1f, 0.737f, 0.369f},
                            () -> Ingredient.of(Tags.Items.DUSTS_GLOWSTONE),
                            true,
                            false
                    )
            );

    // PRISMARINE: +10% accuracy
    public static final DeferredHolder<WandHandle, WandHandle> PRISMARINE =
            EM_WAND_HANDLES.register("prismarine", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "prismarine"),
                            "prismarine",
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_accuracy",
                                            EMAttributes.ACCURACY,
                                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "accuracy_handle"),
                                            0.1f,
                                            WandAttributeState.Operation.PERCENT
                                    )
                            ),
                            new float[]{0.706f, 0.847f, 0.792f},
                            () -> Ingredient.of(Tags.Items.GEMS_PRISMARINE),
                            true,
                            false
                    )
            );

    // NETHERITE: Wand Buffs
    public static final DeferredHolder<WandHandle, WandHandle> NETHERITE =
            EM_WAND_HANDLES.register("netherite", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "netherite"),
                            "netherite",
                            List.of(),
                            new float[]{0.32f, 0.32f, 0.32f},
                            () -> Ingredient.of(Tags.Items.INGOTS_NETHERITE),
                            true,
                            true
                    )
            );

    public static final DeferredHolder<WandHandle, WandHandle> KARAKA =
            EM_WAND_HANDLES.register("karaka", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "karaka"),
                            "karaka",
                            List.of(
                                new WandAttributeState.WandAttributeHolder(
                                        "modify_movement_speed",
                                        Attributes.MOVEMENT_SPEED,
                                        ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "movement_speed"),
                                        0.1f,
                                        WandAttributeState.Operation.PERCENT
                                )
                            ),
                            new float[]{0.92f, 0.92f, 0.92f},
                            () -> Ingredient.of(Tags.Items.BONES),
                            true,
                            false
                    )
            );

    public static void register (IEventBus bus) {
        EM_WAND_HANDLES.register(bus);
    }

}
