package com.gmail.thelilchicken01.ethermist.datagen;

import com.gmail.thelilchicken01.ethermist.Ethermist;
import com.gmail.thelilchicken01.ethermist.block.EMBlocks;
import com.gmail.thelilchicken01.ethermist.datagen.tags.EMTags;
import com.gmail.thelilchicken01.ethermist.entity.EMEntityTypes;
import com.gmail.thelilchicken01.ethermist.item.EMItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class EMAdvancements extends AdvancementProvider {
    /**
     * Constructs an advancement provider using the generators to write the
     * advancements to a file.
     *
     * @param output             the target directory of the data generator
     * @param registries         a future of a lookup for registries and their objects
     * @param existingFileHelper a helper used to find whether a file exists
     */
    public EMAdvancements(PackOutput output, CompletableFuture<HolderLookup.Provider> registries,
                          ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new EMAdvancementGenerator()));
    }

    private static final class EMAdvancementGenerator implements AdvancementProvider.AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {

            // Root (get orb)
            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(
                            EMBlocks.RICH_GRASS_BLOCK,
                            title("root"),
                            description("root"),
                            mod("textures/block/ancient_etherstone/ancient_etherstone.png"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false
                    )
                    .addCriterion("orb", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(EMTags.Items.ORBS)
                    ))
                    .save(saver, mod("root"), existingFileHelper);

            // Get handle
            AdvancementHolder has_handle = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            EMItems.WOODEN_WAND_HANDLE,
                            title("has_handle"),
                            description("has_handle"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("handle", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(EMTags.Items.HANDLES)
                    ))
                    .save(saver, mod("has_handle"), existingFileHelper);

            // Get wand
            AdvancementHolder has_wand = Advancement.Builder.advancement()
                    .parent(has_handle)
                    .display(
                            EMItems.DULL_WAND,
                            title("has_wand"),
                            description("has_wand"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_wand", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(EMTags.Items.WANDS)
                    ))
                    .save(saver, mod("has_wand"), existingFileHelper);

            // Enter ethermist
            AdvancementHolder enter_ethermist = Advancement.Builder.advancement()
                    .parent(has_wand)
                    .display(
                            new ItemStack(EMBlocks.ETHERSTONE_BRICKS.asItem()),
                            title("enter_ethermist"),
                            description("enter_ethermist"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion(
                            "enter_ethermist",
                            ChangeDimensionTrigger.TriggerInstance.changedDimensionTo(Ethermist.ETHERMIST)
                    )
                    .save(saver, mod("enter_ethermist"), existingFileHelper);

            // Kill Forgemaster
            AdvancementHolder kill_forgemaster = Advancement.Builder.advancement()
                    .parent(enter_ethermist)
                    .display(
                            new ItemStack(EMItems.FORGEMASTER_EYE.get()),
                            title("kill_forgemaster"),
                            description("kill_forgemaster"),
                            null,
                            AdvancementType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .addCriterion(
                            "kill_forgemaster",
                            KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(EMEntityTypes.FORGEMASTER.get()))
                    )
                    .save(saver, mod("kill_forgemaster"), existingFileHelper);

            // Kill Glimmerbug Queen
            AdvancementHolder kill_glimmerbug_queen = Advancement.Builder.advancement()
                    .parent(enter_ethermist)
                    .display(
                            new ItemStack(EMItems.GLIMMERBUG_PARTS.get()),
                            title("kill_glimmerbug_queen"),
                            description("kill_glimmerbug_queen"),
                            null,
                            AdvancementType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .addCriterion(
                            "kill_glimmerbug_queen",
                            KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(EMEntityTypes.GLIMMERBUG_QUEEN.get()))
                    )
                    .save(saver, mod("kill_glimmerbug_queen"), existingFileHelper);

        }

        private ResourceLocation mod(String key) {
            return ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, key);
        }

        private Component title(String key) {
            return Component.translatable("advancements.ethermist." + key + ".title");
        }

        private Component description(String key) {
            return Component.translatable("advancements.ethermist." + key + ".description");
        }
    }
}
