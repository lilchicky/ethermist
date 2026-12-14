package dev.ivalea.ethermist.datagen;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.datagen.structure.EMProcessors;
import dev.ivalea.ethermist.datagen.structure.EMStructureSets;
import dev.ivalea.ethermist.datagen.structure.EMStructures;
import dev.ivalea.ethermist.datagen.structure.pools.EMTemplatePoolsProvider;
import dev.ivalea.ethermist.enchantment.EMEnchantments;
import dev.ivalea.ethermist.worldgen.*;
import dev.ivalea.ethermist.worldgen.EMConfiguredFeatures;
import dev.ivalea.ethermist.worldgen.EMPlacedFeatures;
import dev.ivalea.ethermist.worldgen.biome.EMBiomes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class EMDatapackProvider extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, EMConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, EMPlacedFeatures::bootstrap)
            .add(Registries.BIOME, EMBiomes::bootstrap)
            .add(Registries.DAMAGE_TYPE, EMDamageTypesProvider::bootstrap)
            .add(Registries.ENCHANTMENT, EMEnchantments::bootstrap)
            .add(Registries.PROCESSOR_LIST, EMProcessors::bootstrap)
            .add(Registries.TEMPLATE_POOL, EMTemplatePoolsProvider::bootstrap)
            .add(Registries.STRUCTURE_SET, EMStructureSets::bootstrap)
            .add(Registries.STRUCTURE, EMStructures::bootstrap);

    public EMDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Ethermist.MODID));
    }

}
