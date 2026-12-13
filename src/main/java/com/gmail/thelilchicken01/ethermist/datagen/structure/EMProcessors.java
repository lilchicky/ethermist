package com.gmail.thelilchicken01.ethermist.datagen.structure;

import com.gmail.thelilchicken01.ethermist.Ethermist;
import com.gmail.thelilchicken01.ethermist.block.EMBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EMProcessors {

    public static final ResourceKey<StructureProcessorList> FORGEMASTER_GENERAL = create("forgemaster_general");
    public static final ResourceKey<StructureProcessorList> STONE_RUINS = create("stone_ruins");
    public static final ResourceKey<StructureProcessorList> GLIMMERBUG_CAVE = create("glimmerbug_cave");

    public static final ResourceKey<StructureProcessorList> ANCIENT_STONE_PORTAL = create("ancient_stone_portal");
    public static final ResourceKey<StructureProcessorList> STONE_PORTAL = create("stone_portal");
    public static final ResourceKey<StructureProcessorList> TIMEWORN_PORTAL = create("timeworn_portal");
    public static final ResourceKey<StructureProcessorList> SPARKLING_PORTAL = create("sparkling_portal");

    public EMProcessors() {}

    private static ResourceKey<StructureProcessorList> create(String name) {
        return ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, name));
    }

    private static void register(BootstrapContext<StructureProcessorList> context, ResourceKey<StructureProcessorList> key, List<StructureProcessor> processors) {
        context.register(key, new StructureProcessorList(processors));
    }

    public static void bootstrap(BootstrapContext<StructureProcessorList> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

        register(context, FORGEMASTER_GENERAL, List.of(
                etherstoneBrickRot(0.15f, 0.05f),
                defaultTreasureMound(Blocks.RAW_IRON_BLOCK, 0.2f),
                new RuleProcessor(
                        List.of(
                                replace(EMBlocks.ANCIENT_ETHERSTONE.get(), EMBlocks.RICH_DIRT.get(), 0.25f),
                                replace(EMBlocks.ANCIENT_ETHERSTONE.get(), EMBlocks.CRUMBLING_ETHERSTONE.get(), 0.25f)
                        )
                ),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, GLIMMERBUG_CAVE, List.of(
                new RuleProcessor(
                        List.of(
                                replace(EMBlocks.RICH_DIRT.get(), EMBlocks.GLIMMERBUG_HIVE.get(), 0.01f),
                                replace(EMBlocks.RICH_GRASS_BLOCK.get(), EMBlocks.RICH_DIRT.get(), 0.5f),
                                replace(EMBlocks.RICH_GRASS.get(), Blocks.AIR, 0.5f)
                        )
                ),
                defaultTreasureMound(Blocks.RAW_IRON_BLOCK, 0.1f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, STONE_RUINS, List.of(
                etherstoneBrickRot(0.25f, 0.2f),
                defaultTreasureMound(Blocks.RAW_IRON_BLOCK, 0.1f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, ANCIENT_STONE_PORTAL, List.of(
                new RuleProcessor(
                        List.of(replace(EMBlocks.CRUMBLING_ETHERSTONE.get(), Blocks.PACKED_ICE, 0.25f))
                ),
                rotSingleBlock(EMBlocks.CRUMBLING_ETHERSTONE.get(), 0.5f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, STONE_PORTAL, List.of(
                etherstoneBrickRot(0.2f, 0.0f),
                rotSingleBlock(EMBlocks.RICH_GRASS_BLOCK.get(), 0.5f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, TIMEWORN_PORTAL, List.of(
                rotSingleBlock(EMBlocks.TIMEWORN_SAND.get(), 0.5f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));

        register(context, SPARKLING_PORTAL, List.of(
                rotSingleBlock(EMBlocks.SPARKLING_SAND.get(), 0.5f),
                new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));
    }

    public static ProcessorRule replace(Block fromBlock, Block toBlock, float probability) {
        return new ProcessorRule(
                new RandomBlockMatchTest(fromBlock, probability),
                AlwaysTrueTest.INSTANCE,
                toBlock.defaultBlockState()
        );
    }

    public static RuleProcessor treasureMound(Block fromBlock, List<Block> toBlocks, float chanceToUpgrade) {
        List<ProcessorRule> rules = new ArrayList<>();

        for (Block block : toBlocks) {
            rules.add(
                    replace(fromBlock, block, chanceToUpgrade)
            );
        }

        return new RuleProcessor(rules);
    }

    public static RuleProcessor defaultTreasureMound(Block fromBlock, float chanceToUpgrade) {
        return treasureMound(
                fromBlock,
                List.of(
                        EMBlocks.ETHERSTONE_COAL_ORE.get(),
                        EMBlocks.ETHERSTONE_COPPER_ORE.get(),
                        Blocks.RAW_COPPER_BLOCK,
                        EMBlocks.ETHERSTONE_GOLD_ORE.get(),
                        Blocks.RAW_GOLD_BLOCK,
                        EMBlocks.ETHERSTONE_IRON_ORE.get(),
                        EMBlocks.ETHERSTONE_DIAMOND_ORE.get(),
                        Blocks.IRON_BLOCK,
                        Blocks.GOLD_BLOCK
                ),
                chanceToUpgrade
        );
    }

    public static RuleProcessor etherstoneBrickRot(float brickChance, float cobbleChance) {
        return new RuleProcessor(
                List.of(
                        replace(EMBlocks.ETHERSTONE_BRICKS.get(), EMBlocks.CRACKED_ETHERSTONE_BRICKS.get(), brickChance),
                        replace(EMBlocks.ETHERSTONE_BRICKS.get(), EMBlocks.MOSSY_ETHERSTONE_BRICKS.get(), brickChance),
                        replace(EMBlocks.ETHERSTONE_BRICKS.get(), EMBlocks.COBBLED_ETHERSTONE.get(), cobbleChance),
                        replace(EMBlocks.ETHERSTONE_BRICKS.get(), EMBlocks.MOSSY_COBBLED_ETHERSTONE.get(), cobbleChance)
                )
        );
    }

    public static BlockRotProcessor rotSingleBlock(Block block, float chance) {
        return new BlockRotProcessor(HolderSet.direct(
                BuiltInRegistries.BLOCK.getHolderOrThrow(
                        BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow()
                )),
                1.0f - chance
        );
    }

}
