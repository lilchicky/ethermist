package com.gmail.thelilchicken01.ethermist.datagen.tags;

import com.gmail.thelilchicken01.ethermist.Ethermist;
import com.gmail.thelilchicken01.ethermist.entity.EMEntityTypes;
import com.gmail.thelilchicken01.ethermist.util.EMDamageTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class EMDamageTypeTagProvider extends DamageTypeTagsProvider {

    public EMDamageTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Ethermist.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        addAllEMDamageTypes(Tags.DamageTypes.IS_MAGIC);
        addAllEMDamageTypes(DamageTypeTags.BYPASSES_COOLDOWN);

        tag(DamageTypeTags.IS_FIRE)
                .add(EMDamageTypes.FLAME_MAGIC);

        tag(DamageTypeTags.IS_FREEZING)
                .add(EMDamageTypes.FROZEN_MAGIC);

        tag(Tags.DamageTypes.IS_PHYSICAL)
                .add(EMDamageTypes.FORGEMASTER_KNOCKUP);

        tag(Tags.DamageTypes.IS_ENVIRONMENT)
                .add(EMDamageTypes.ICICLE);

    }

    private void addAllEMDamageTypes(TagKey<DamageType> tagKey) {
        tag(tagKey)
                .add(EMDamageTypes.GENERIC_MAGIC)
                .add(EMDamageTypes.POISON_MAGIC)
                .add(EMDamageTypes.FLAME_MAGIC)
                .add(EMDamageTypes.WITHER_MAGIC)
                .add(EMDamageTypes.LEVITATION_MAGIC)
                .add(EMDamageTypes.WITCH_MAGIC)
                .add(EMDamageTypes.HEAVY_MAGIC)
                .add(EMDamageTypes.FROZEN_MAGIC)
                .add(EMDamageTypes.GLASS_MAGIC)
                .add(EMDamageTypes.GLIMMERBUG_MAGIC)
                .add(EMDamageTypes.FORGEMASTER_MAGIC)
                .add(EMDamageTypes.FORGEMASTER_SHOT);
    }

}
