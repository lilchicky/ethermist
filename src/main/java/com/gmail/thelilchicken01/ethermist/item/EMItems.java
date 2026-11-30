package com.gmail.thelilchicken01.ethermist.item;

import com.gmail.thelilchicken01.ethermist.Ethermist;
import com.gmail.thelilchicken01.ethermist.block.EMBlocks;
import com.gmail.thelilchicken01.ethermist.entity.EMEntityTypes;
import com.gmail.thelilchicken01.ethermist.item.wands.*;
import com.gmail.thelilchicken01.ethermist.item.wands.wand_orb_effects.EMWandOrbs;
import com.gmail.thelilchicken01.ethermist.item.wands.wand_projectile.WandShotItem;
import com.gmail.thelilchicken01.ethermist.item.wands.wand_handle_effects.EMWandHandles;
import net.minecraft.world.item.BookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EMItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Ethermist.MODID);

    public static final DeferredItem<WandShotItem> GENERIC_SHOT = ITEMS.register("generic_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> FLAME_SHOT = ITEMS.register("flame_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> POISON_SHOT = ITEMS.register("poison_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> LEVITATION_SHOT = ITEMS.register("levitation_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> WITHER_SHOT = ITEMS.register("wither_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> WITCH_SHOT = ITEMS.register("witch_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> HEAVY_SHOT = ITEMS.register("heavy_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> FROZEN_SHOT = ITEMS.register("frozen_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> GLASS_SHOT = ITEMS.register("glass_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> GLIMMERBUG_SHOT = ITEMS.register("glimmerbug_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> MECHANICAL_SHOT = ITEMS.register("mechanical_shot", WandShotItem::new);
    public static final DeferredItem<WandShotItem> ANCIENT_SHOT = ITEMS.register("ancient_shot", WandShotItem::new);

    public static final DeferredItem<WandShotItem> FORGEMASTER_SHOT = ITEMS.register("forgemaster_shot", WandShotItem::new);

    /*
    ---------- Orbs ----------
     */

    public static final DeferredItem<OrbItem> DULL_ORB = ITEMS.register("dull_orb", () -> new OrbItem(EMWandOrbs.DULL));
    public static final DeferredItem<OrbItem> FLAME_ORB = ITEMS.register("flame_orb", () -> new OrbItem(EMWandOrbs.FLAME));
    public static final DeferredItem<OrbItem> POISON_ORB = ITEMS.register("poison_orb", () -> new OrbItem(EMWandOrbs.POISON));
    public static final DeferredItem<OrbItem> LEVITATION_ORB = ITEMS.register("levitation_orb", () -> new OrbItem(EMWandOrbs.LEVITATION));
    public static final DeferredItem<OrbItem> WITHER_ORB = ITEMS.register("wither_orb", () -> new OrbItem(EMWandOrbs.WITHER));
    public static final DeferredItem<OrbItem> WITCH_ORB = ITEMS.register("witch_orb", () -> new OrbItem(EMWandOrbs.WITCH));
    public static final DeferredItem<OrbItem> FROZEN_ORB = ITEMS.register("frozen_orb", () -> new OrbItem(EMWandOrbs.FROZEN));
    public static final DeferredItem<OrbItem> GLASS_ORB = ITEMS.register("glass_orb", () -> new OrbItem(EMWandOrbs.GLASS));
    public static final DeferredItem<OrbItem> GLIMMERBUG_ORB = ITEMS.register("glimmerbug_orb", () -> new OrbItem(EMWandOrbs.GLIMMERBUG));
    public static final DeferredItem<OrbItem> MECHANICAL_ORB = ITEMS.register("mechanical_orb", () -> new OrbItem(EMWandOrbs.MECHANICAL_ORB));
    public static final DeferredItem<OrbItem> ANCIENT_ORB = ITEMS.register("ancient_orb", () -> new OrbItem(EMWandOrbs.ANCIENT));

    /*
    ---------- Wands ----------
    */
    public static final DeferredItem<WandItem> DULL_WAND = ITEMS.register("dull_wand", () -> new WandItem(EMWandOrbs.DULL, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> FLAME_WAND = ITEMS.register("flame_wand", () -> new WandItem(EMWandOrbs.FLAME, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> POISON_WAND = ITEMS.register("poison_wand", () -> new WandItem(EMWandOrbs.POISON, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> LEVITATION_WAND = ITEMS.register("levitation_wand", () -> new WandItem(EMWandOrbs.LEVITATION, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> WITHER_WAND = ITEMS.register("wither_wand", () -> new WandItem(EMWandOrbs.WITHER, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> WITCH_WAND = ITEMS.register("witch_wand", () -> new WandItem(EMWandOrbs.WITCH, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> HEAVY_WAND = ITEMS.register("heavy_wand", () -> new MaceWandItem(EMWandOrbs.HEAVY, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> FROZEN_WAND = ITEMS.register("frozen_wand", () -> new WandItem(EMWandOrbs.FROZEN, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> GLASS_WAND = ITEMS.register("glass_wand", () -> new WandItem(EMWandOrbs.GLASS, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> GLIMMERBUG_WAND = ITEMS.register("glimmerbug_wand", () -> new WandItem(EMWandOrbs.GLIMMERBUG, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> MECHANICAL_WAND = ITEMS.register("mechanical_wand", () -> new WandItem(EMWandOrbs.MECHANICAL_ORB, EMWandHandles.WOODEN));
    public static final DeferredItem<WandItem> ANCIENT_WAND = ITEMS.register("ancient_wand", () -> new WandItem(EMWandOrbs.ANCIENT, EMWandHandles.WOODEN));

     /*
    ---------- Handles ----------
     */

    public static final DeferredItem<Item> WOODEN_WAND_HANDLE = ITEMS.register("wooden_wand_handle", () -> new HandleItem(EMWandHandles.WOODEN));
    public static final DeferredItem<Item> EMERALD_WAND_HANDLE = ITEMS.register("emerald_wand_handle", () -> new HandleItem(EMWandHandles.EMERALD));
    public static final DeferredItem<Item> DIAMOND_WAND_HANDLE = ITEMS.register("diamond_wand_handle", () -> new HandleItem(EMWandHandles.DIAMOND));
    public static final DeferredItem<Item> GOLDEN_WAND_HANDLE = ITEMS.register("golden_wand_handle", () -> new HandleItem(EMWandHandles.GOLDEN));
    public static final DeferredItem<Item> LAPIS_WAND_HANDLE = ITEMS.register("lapis_wand_handle", () -> new HandleItem(EMWandHandles.LAPIS));
    public static final DeferredItem<Item> QUARTZ_WAND_HANDLE = ITEMS.register("quartz_wand_handle", () -> new HandleItem(EMWandHandles.QUARTZ));
    public static final DeferredItem<Item> REDSTONE_WAND_HANDLE = ITEMS.register("redstone_wand_handle", () -> new HandleItem(EMWandHandles.REDSTONE));
    public static final DeferredItem<Item> GLOWSTONE_WAND_HANDLE = ITEMS.register("glowstone_wand_handle", () -> new HandleItem(EMWandHandles.GLOWSTONE));
    public static final DeferredItem<Item> PRISMARINE_WAND_HANDLE = ITEMS.register("prismarine_wand_handle", () -> new HandleItem(EMWandHandles.PRISMARINE));
    public static final DeferredItem<Item> NETHERITE_WAND_HANDLE = ITEMS.register("netherite_wand_handle", () -> new HandleItem(EMWandHandles.NETHERITE));
    public static final DeferredItem<Item> KARAKA_ANTLER_WAND_HANDLE = ITEMS.register("karaka_antler_wand_handle", () -> new HandleItem(EMWandHandles.KARAKA));

    /*
    ---------- Tomes ----------
     */

    public static final DeferredItem<BookItem> EXCLUSION_TOME = ITEMS.register("exclusion_spell_tome", TomeItem::new);
    public static final DeferredItem<BookItem> WAND_TOME = ITEMS.register("wand_spell_tome", TomeItem::new);
    public static final DeferredItem<BookItem> AUGMENT_TOME = ITEMS.register("augment_spell_tome", TomeItem::new);
    public static final DeferredItem<BookItem> MAIN_SPELL_TOME = ITEMS.register("main_spell_tome", TomeItem::new);
    public static final DeferredItem<BookItem> BASE_SPELL_TOME = ITEMS.register("base_spell_tome", TomeItem::new);

    /*
    ---------- Foods ----------
     */

    public static final DeferredItem<Item> SHROOM_CLUSTER = ITEMS.register("shroom_cluster", () -> new Item(new Item.Properties().food(EMFoods.SHROOM_CLUSTER)));
    public static final DeferredItem<Item> TOASTED_SHROOM_CLUSTER = ITEMS.register("toasted_shroom_cluster", () -> new Item(new Item.Properties().food(EMFoods.TOASTED_SHROOM_CLUSTER)));
    public static final DeferredItem<Item> GLIMMERBUG_ABDOMEN = ITEMS.register("glimmerbug_abdomen", () -> new Item(new Item.Properties().food(EMFoods.GLIMMERBUG_ABDOMEN)));
    public static final DeferredItem<Item> COOKED_GLIMMERBUG_ABDOMEN = ITEMS.register("cooked_glimmerbug_abdomen", () -> new Item(new Item.Properties().food(EMFoods.COOKED_GLIMMERBUG_ABDOMEN)));
    public static final DeferredItem<Item> SOURDEW_SLICE = ITEMS.register("sourdew_slice", () -> new Item(new Item.Properties().food(EMFoods.SOURDEW_SLICE)));
    public static final DeferredItem<Item> SOURDEW_SMOOTHIE = ITEMS.register("sourdew_smoothie", () -> new SmoothieItem(new Item.Properties().food(EMFoods.SOURDEW_SMOOTHIE).stacksTo(16)));
    public static final DeferredItem<Item> RAW_KARAKA_STEAK = ITEMS.register("raw_karaka_steak", () -> new Item(new Item.Properties().food(EMFoods.RAW_KARAKA_STEAK)));
    public static final DeferredItem<Item> COOKED_KARAKA_STEAK = ITEMS.register("cooked_karaka_steak", () -> new Item(new Item.Properties().food(EMFoods.COOKED_KARAKA_STEAK)));

    public static final DeferredItem<Item> SOURDEW_SEEDS = ITEMS.register("sourdew_seeds", () -> new ItemNameBlockItem(EMBlocks.SOURDEW_STEM.get(), new Item.Properties()));

    /*
    ---------- Spawn Eggs ----------
     */

    public static final DeferredItem<Item> GLOOMIE_SPAWN_EGG = ITEMS.register("gloomie_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.GLOOMIE, 0x211b52, 0x804617, new Item.Properties()));
    public static final DeferredItem<Item> GLIMMERBUG_QUEEN_SPAWN_EGG = ITEMS.register("glimmerbug_queen_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.GLIMMERBUG_QUEEN, 0xd47958, 0xc85a32, new Item.Properties()));
    public static final DeferredItem<Item> GLIMMERBUG_SPAWN_EGG = ITEMS.register("glimmerbug_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.GLIMMERBUG, 0xc85a32, 0x276c22, new Item.Properties()));
    public static final DeferredItem<Item> FORGEMASTER_SPAWN_EGG = ITEMS.register("forgemaster_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.FORGEMASTER, 0x7F7F7F, 0xA64DFF, new Item.Properties()));
    public static final DeferredItem<Item> PYLON_SPAWN_EGG = ITEMS.register("pylon_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.PYLON, 0xFF3B3B, 0x7F7F7F, new Item.Properties()));
    public static final DeferredItem<Item> RUNIC_SKELETON_SPAWN_EGG = ITEMS.register("runic_skeleton_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.RUNIC_SKELETON, 0xaf815e, 0x832387, new Item.Properties()));
    public static final DeferredItem<Item> SIHEREK_SPAWN_EGG = ITEMS.register("siherek_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.SIHEREK, 0x1f1628, 0x8b7867, new Item.Properties()));
    public static final DeferredItem<Item> KARAKA_SPAWN_EGG = ITEMS.register("karaka_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.KARAKA, 0x442a1f, 0xe4e0d9, new Item.Properties()));
    public static final DeferredItem<Item> ZALKUL_SPAWN_EGG = ITEMS.register("zalkul_spawn_egg",
            () -> new DeferredSpawnEggItem(EMEntityTypes.ZALKUL, 0xbd0a00, 0x564541, new Item.Properties()));

    /*
    ---------- Miscellaneous ----------
     */

    public static final DeferredItem<Item> GLIMMERBUG_PARTS = ITEMS.register("glimmerbug_parts", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> KARAKA_ANTLER = ITEMS.register("karaka_antler", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FORGEMASTER_EYE = ITEMS.register("forgemaster_eye", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

}
