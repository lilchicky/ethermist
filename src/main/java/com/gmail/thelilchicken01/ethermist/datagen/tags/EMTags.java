package com.gmail.thelilchicken01.ethermist.datagen.tags;

import com.gmail.thelilchicken01.ethermist.Ethermist;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class EMTags {

    public static final class Blocks {

        public static final TagKey<Block> PORTAL_FRAME_BLOCKS = mod("portal_frame_blocks");
        public static final TagKey<Block> CAN_GROW_ICICLE = mod("can_grow_icicle");
        public static final TagKey<Block> CAN_SUPPORT_CHARRED_TREE = mod("can_support_charred_tree");
        public static final TagKey<Block> ETHERSTONE_ORE_REPLACEABLES = mod("etherstone_ore_replaceables");
        public static final TagKey<Block> ANCIENT_ETHERSTONE_ORE_REPLACEABLES = mod("ancient_etherstone_ore_replaceables");
        public static final TagKey<Block> ETHERMIST_STONES = mod("ethermist_stones");
        public static final TagKey<Block> CAN_SUPPORT_FORGEMASTER_PYLON = mod("can_support_forgemaster_pylon");
        public static final TagKey<Block> ETHERMIST_SURFACE_BLOCKS = mod("ethermist_surface_block");

        private static TagKey<Block> mod(String path) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }

    }

    public static final class Items {

        public static final TagKey<Item> WANDS = mod("wands");
        public static final TagKey<Item> ENCHANTABLE_BASE = mod("enchantable_base");
        public static final TagKey<Item> ENCHANTABLE_AUGMENTS = mod("enchantable_augments");
        public static final TagKey<Item> ENCHANTABLE_EXCLUSIONS = mod("enchantable_exclusions");
        public static final TagKey<Item> ENCHANTABLE_MAIN_SPELLS = mod("enchantable_main_spells");
        public static final TagKey<Item> DYEABLE_WANDS = mod("dyeable_wands");
        public static final TagKey<Item> MAGIC_ENCHANTABLE = mod("magic_enchantable");
        public static final TagKey<Item> TOMES = mod("tomes");
        public static final TagKey<Item> ORBS = mod("orbs");
        public static final TagKey<Item> WAND_BASE = mod("wand_base");
        public static final TagKey<Item> HANDLES = mod("handles");
        public static final TagKey<Item> SIHEREK_CAN_SPAWN_WITH = mod("siherek_can_spawn_with");
        public static final TagKey<Item> IS_KARAKA_FOOD = mod("is_karaka_food");

        private static TagKey<Item> mod(String path) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }

    }

    public static final class Enchantments {

        public static final TagKey<Enchantment> WAND_ENCHANTMENTS = mod("wand_enchantments");

        public static final TagKey<Enchantment> MAIN_DAMAGE_SPELLS = mod("main_damage_spells");
        public static final TagKey<Enchantment> AUGMENT_SPELLS = mod("augment_spells");
        public static final TagKey<Enchantment> EXCLUDE_SPELLS = mod("focus_spells");

        public static final TagKey<Enchantment> SIHEREK_WAND_CAN_HAVE = mod("siherek_wand_can_have");

        private static TagKey<Enchantment> mod(String path) {
            return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }

    }

    public static final class Biomes {
        public static final TagKey<Biome> HAS_FORGEMASTER_CASTLE = mod("has_structure/has_forgemaster_castle");
        public static final TagKey<Biome> HAS_GENERIC_RUINS = mod("has_structure/has_generic_ruins");
        public static final TagKey<Biome> HAS_GLIMMERBUG_CAVE = mod("has_structure/has_glimmerbug_cave");
        public static final TagKey<Biome> HAS_SPARKLING_PORTAL = mod("has_structure/has_sparkling_portal");
        public static final TagKey<Biome> HAS_STONE_PORTAL = mod("has_structure/has_stone_portal");
        public static final TagKey<Biome> HAS_TIMEWORN_PORTAL = mod("has_structure/has_timeworn_portal");
        public static final TagKey<Biome> HAS_ANCIENT_STONE_PORTAL = mod("has_structure/has_ancient_stone_portal");
        public static final TagKey<Biome> IS_ETHERMIST = mod("is_ethermist");

        private static TagKey<Biome> mod(String path) {
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }
    }

    public static final class EntityTypes {
        public static final TagKey<EntityType<?>> IGNORED_BY_WAND_TARGETING = mod("ignored_by_wand_targetting");

        private static TagKey<EntityType<?>> mod(String path) {
            return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }
    }

    public static final class DamageTypes {
        private static TagKey<DamageType> mod(String path) {
            return TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, path));
        }
    }

}
