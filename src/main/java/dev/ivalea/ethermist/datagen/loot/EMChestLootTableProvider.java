package dev.ivalea.ethermist.datagen.loot;

import dev.ivalea.ethermist.block.EMBlocks;
import dev.ivalea.ethermist.effect.potion.EMPotions;
import dev.ivalea.ethermist.item.EMItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class EMChestLootTableProvider implements LootTableSubProvider {

    private final HolderLookup.Provider registries;

    public EMChestLootTableProvider(HolderLookup.Provider registries) {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> writer) {
        writer.accept(
                EMLootTables.FORGEMASTER_COMMON,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.CHAIN, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.CANDLE, 1, 2, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 3,1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 2, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLD_INGOT, 1))
                                .add(EMLootTableUtil.potion(EMPotions.ARCANE_AMPLIFICATION_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.FASTER_CASTING_POTION, true, 1))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_UNCOMMON,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.CHAIN, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.CANDLE, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_NUGGET, 1, 2, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 3,1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_NUGGET, 1, 3, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.EMERALD, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 1))
                                .add(EMLootTableUtil.potion(EMPotions.ARCANE_AMPLIFICATION_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.FASTER_CASTING_POTION, true, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_RARE,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.CHAIN, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.CANDLE, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 3,1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_NUGGET, 1, 2, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.EMERALD, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.DIAMOND, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 1))
                                .add(EMLootTableUtil.potion(EMPotions.STRONG_ARCANE_AMPLIFICATION_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.STRONG_FASTER_CASTING_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.LONG_ARCANE_AMPLIFICATION_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.LONG_FASTER_CASTING_POTION, true, 1))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries, 1, 2))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_BATTLEMENTS,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.CANDLE, 1, 3, 1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.SPECTRAL_ARROW, 1, 4, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 4, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.ARROW, 3, 5, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_NUGGET, 1, 3, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.potion(EMPotions.ARCANE_AMPLIFICATION_POTION, true, 1))
                                .add(EMLootTableUtil.potion(EMPotions.FASTER_CASTING_POTION, true, 1))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_FORGE,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.CHAIN, 1, 3, 1))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 3, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.IRON_PICKAXE, 1, registries))
                                .add(EMLootTableUtil.singleDrop(Items.ANVIL, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 2, 5, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_NUGGET, 1, 4, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 2, 4, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.enchantedItem(Items.DIAMOND_PICKAXE, 1, registries))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 2, 1))
                                .add(EMLootTableUtil.singleDrop(Items.EMERALD, 1))
                                .add(EMLootTableUtil.singleDrop(Items.DIAMOND, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.FLAME_ORB, 1))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_KITCHEN,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLDEN_APPLE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GLASS_BOTTLE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.FLINT, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.COOKED_KARAKA_STEAK, 1, 2, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.CHARCOAL, 1,  3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.RAW_KARAKA_STEAK, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.GLIMMERBUG_ABDOMEN, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.SOURDEW_SLICE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.SOURDEW_SEEDS, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.SMALL_ABYSSAL_MUSHROOM, 1, 3, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.KARAKA_ANTLER, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.SOURDEW_SMOOTHIE, 1, 2, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries))
                )
        );

        writer.accept(
                EMLootTables.FORGEMASTER_LIBRARY,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.singleDrop(Items.WRITABLE_BOOK, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.EXPERIENCE_BOTTLE, 1, 2, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.LAPIS_LAZULI, 2, 5, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries, 1, 2))
                                .add(EMLootTableUtil.singleDrop(EMItems.WAND_TOME, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.PAPER, 2, 4, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.BOOK, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 4, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.singleDrop(Items.SPYGLASS, 1))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, registries, 1, 2))
                                .add(EMLootTableUtil.singleDrop(Items.NAME_TAG, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.WITCH_ORB, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.GLASS_ORB, 1))
                )
        );

        writer.accept(
                EMLootTables.GLIMMERBUG_COMMON,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.rangedDrop(EMItems.GLIMMERBUG_ABDOMEN, 3, 7, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GLOWSTONE_DUST, 3, 6, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 5, 1))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(3.0f, 6.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 5, 9, 1))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.RICH_DIRT, 3, 10, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_NUGGET, 2, 12, 1))
                                .add(EMLootTableUtil.rangedDrop(EMItems.GLIMMERBUG_ABDOMEN, 3, 7, 2))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLDEN_APPLE, 1, 2, 20))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 20, registries))
                                .add(EMLootTableUtil.singleDrop(Items.GOLD_BLOCK, 20))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                )
        );

        writer.accept(
                EMLootTables.HOUSE_RUINS_COMMON,
                LootTable.lootTable()
        );

        writer.accept(
                EMLootTables.HOUSE_RUINS_UNCOMMON,
                LootTable.lootTable()
        );

        writer.accept(
                EMLootTables.HOUSE_RUINS_RARE,
                LootTable.lootTable()
        );

        writer.accept(
                EMLootTables.STONE_RUINS_SIMPLE,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(2.0f, 5.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 3, 5, 4))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 3, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.STICK, 1, 4, 3))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 2, 2))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.ANCIENT_LOG, 4, 8, 3))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.ETHERSTONE_BRICKS, 2, 7, 2))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0f))
                                .add(EMLootTableUtil.empty(3))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 1))
                )
        );

        writer.accept(
                EMLootTables.STONE_RUINS_MEDIUM,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(3.0f, 6.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 3, 5, 4))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 3, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 3, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.DIAMOND, 1, 3, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 2, 6, 3))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.ETHERSTONE_BRICKS, 8, 24, 3))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.ANCIENT_LOG, 8, 24, 3))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.FLAME_ORB, 1))
                                .add(EMLootTableUtil.singleDrop(EMItems.WITCH_ORB, 1))
                                .add(EMLootTableUtil.potion(EMPotions.ARCANE_AMPLIFICATION_POTION, true, 2))
                                .add(EMLootTableUtil.potion(Potions.SWIFTNESS, true, 2))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, this.registries))
                )
        );

        writer.accept(
                EMLootTables.STONE_RUINS_LARGE,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(4.0f, 8.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 5, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 2, 5, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 6, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.DIAMOND, 2, 4, 1))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 2, 6, 3))
                                .add(EMLootTableUtil.enchantedItem(EMItems.WITHER_WAND, 1, this.registries))
                                .add(EMLootTableUtil.enchantedItem(EMItems.GLASS_WAND, 1, this.registries))
                                .add(EMLootTableUtil.potion(EMPotions.ARCANE_AMPLIFICATION_POTION, true, 2))
                                .add(EMLootTableUtil.potion(EMPotions.FASTER_CASTING_POTION, true, 2))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 1, this.registries, 1.0f, 3.0f))
                )
        );

        writer.accept(
                EMLootTables.STONE_RUINS_END,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(2.0f, 5.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 5, 3))
                                .add(EMLootTableUtil.rangedDrop(Items.END_STONE, 4, 12, 3))
                                .add(EMLootTableUtil.rangedDrop(Items.CHORUS_FRUIT, 1, 4, 2))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 2, 5, 2))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 3, this.registries, 2.0f, 4.0f))
                )
        );

        writer.accept(
                EMLootTables.ANCIENT_STONE_PORTAL,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 10))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.singleDrop(Items.NAME_TAG, 10))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 20, this.registries))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 4, 5))
                                .add(EMLootTableUtil.rangedDrop(Items.SNOWBALL, 2, 6, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.PACKED_ICE, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 10))
                                .add(EMLootTableUtil.singleDrop(EMItems.WOODEN_WAND_HANDLE, 5))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.singleDrop(EMItems.FROZEN_ORB, 20))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.SMALL_ABYSSAL_MUSHROOM, 1, 3, 10))
                )
        );

        writer.accept(
                EMLootTables.STONE_PORTAL,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 20))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 10))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.singleDrop(Items.NAME_TAG, 10))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 20, this.registries))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 4, 5))
                                .add(EMLootTableUtil.rangedDrop(Items.STICK, 2, 6, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE_MEAL, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.WHEAT_SEEDS, 1, 3, 10))
                                .add(EMLootTableUtil.singleDrop(EMItems.WOODEN_WAND_HANDLE, 5))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 8, 20))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.SMALL_ABYSSAL_MUSHROOM, 1, 3, 10))
                )
        );

        writer.accept(
                EMLootTables.TIMEWORN_PORTAL,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.singleDrop(EMItems.FLAME_ORB, 20))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 10))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.singleDrop(Items.NAME_TAG, 10))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 20, this.registries))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 4, 5))
                                .add(EMLootTableUtil.rangedDrop(Items.CACTUS, 2, 6, 10))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.TIMEWORN_SAND, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.WHEAT_SEEDS, 1, 3, 10))
                                .add(EMLootTableUtil.singleDrop(EMItems.WOODEN_WAND_HANDLE, 5))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 8, 20))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.SMALL_ABYSSAL_MUSHROOM, 1, 3, 10))
                )
        );

        writer.accept(
                EMLootTables.SPARKLING_PORTAL,
                LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 3.0f))
                                .add(EMLootTableUtil.singleDrop(EMItems.DULL_ORB, 20))
                                .add(EMLootTableUtil.singleDrop(Items.GOLDEN_APPLE, 10))
                                .add(EMLootTableUtil.singleDrop(Items.ENCHANTED_GOLDEN_APPLE, 1))
                                .add(EMLootTableUtil.singleDrop(Items.NAME_TAG, 10))
                                .add(EMLootTableUtil.enchantedItem(Items.BOOK, 20, this.registries))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0f, 4.0f))
                                .add(EMLootTableUtil.rangedDrop(Items.IRON_INGOT, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GOLD_INGOT, 1, 4, 5))
                                .add(EMLootTableUtil.rangedDrop(Items.SUGAR_CANE, 2, 6, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.PACKED_ICE, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.COAL, 1, 3, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.WHEAT_SEEDS, 1, 3, 10))
                                .add(EMLootTableUtil.singleDrop(EMItems.WOODEN_WAND_HANDLE, 5))
                ).withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(EMLootTableUtil.rangedDrop(Items.BONE, 1, 8, 20))
                                .add(EMLootTableUtil.rangedDrop(Items.AMETHYST_SHARD, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.GUNPOWDER, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(Items.STRING, 1, 4, 10))
                                .add(EMLootTableUtil.rangedDrop(EMBlocks.SMALL_ABYSSAL_MUSHROOM, 1, 3, 10))
                )
        );
    }
}
