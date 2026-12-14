package dev.ivalea.ethermist;

import dev.ivalea.ethermist.block.EMBlocks;
import dev.ivalea.ethermist.component.EMDataComponents;
import dev.ivalea.ethermist.datagen.loot.predicates.EMSubPredicates;
import dev.ivalea.ethermist.datagen.recipes.EMRecipeRegistration;
import dev.ivalea.ethermist.effect.EMMobEffects;
import dev.ivalea.ethermist.effect.potion.EMPotions;
import dev.ivalea.ethermist.enchantment.EMEnchantComponents;
import dev.ivalea.ethermist.enchantment.enchant_registries.EMWandAugments;
import dev.ivalea.ethermist.enchantment.enchant_registries.EMWandBaseEnchants;
import dev.ivalea.ethermist.enchantment.enchant_registries.EMWandExclusionEnchants;
import dev.ivalea.ethermist.enchantment.enchant_registries.EMWandSpells;
import dev.ivalea.ethermist.entity.EMEntityTypes;
import dev.ivalea.ethermist.datagen.EMCreativeTab;
import dev.ivalea.ethermist.item.EMItems;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.EMWandHandles;
import dev.ivalea.ethermist.item.wands.wand_orb_effects.EMWandOrbs;
import dev.ivalea.ethermist.particle.*;
import dev.ivalea.ethermist.particle.EMParticleTypes;
import dev.ivalea.ethermist.screen.EMMenuTypes;
import dev.ivalea.ethermist.sound.EMSoundEvents;
import dev.ivalea.ethermist.util.EMAttributes;
import dev.ivalea.ethermist.util.EMCustomTasks;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.ethermist.worldgen.feature.EMFeatures;
import dev.ivalea.ethermist.worldgen.portal.EMPOIs;
import dev.ivalea.ethermist.worldgen.tree.EMFoliagePlacerType;
import dev.ivalea.ethermist.worldgen.tree.EMTreeDecorators;
import dev.ivalea.ethermist.worldgen.tree.EMTrunkPlacerType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Ethermist.MODID)
public class Ethermist {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "ethermist";

    public static final ResourceKey<Level> ETHERMIST = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "ethermist"));
    public static final EMCustomTasks SCHEDULER = new EMCustomTasks();

    public static final Logger LOGGER = LogUtils.getLogger();

    // Default Color
    public static final int WAND_COLOR = 9004839;

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Ethermist(IEventBus bus, ModContainer modContainer) {

        // Register the commonSetup method for modloading
        bus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register Custom Registries
        bus.addListener(this::newRegistry);
        EMRegistries.WAND_HANDLES.register(bus);
        EMRegistries.WAND_ORBS.register(bus);
        EMRegistries.WAND_BASE_EFFECT.register(bus);
        EMRegistries.WAND_AUGMENT_EFFECT.register(bus);
        EMRegistries.WAND_SPELL_EFFECT.register(bus);
        EMRegistries.WAND_EXCLUSION_EFFECT.register(bus);

        // Register custom content
        EMWandOrbs.register(bus);
        EMWandHandles.register(bus);
        EMCreativeTab.register(bus);
        EMBlocks.register(bus);
        EMItems.register(bus);
        EMMenuTypes.register(bus);
        EMDataComponents.register(bus);

        EMParticleTypes.register(bus);

        EMTrunkPlacerType.register(bus);
        EMFoliagePlacerType.register(bus);
        EMPOIs.register(bus);
        EMTreeDecorators.register(bus);
        EMFeatures.register(bus);

        EMRecipeRegistration.register(bus);
        EMSubPredicates.register(bus);

        EMEntityTypes.register(bus);

        EMAttributes.register(bus);

        EMEnchantComponents.register(bus);
        EMWandBaseEnchants.register(bus);
        EMWandAugments.register(bus);
        EMWandSpells.register(bus);
        EMWandExclusionEnchants.register(bus);

        EMMobEffects.register(bus);
        EMPotions.register(bus);

        EMSoundEvents.register(bus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, EMConfig.SPEC);

        LOGGER.info("The Ethermist awakens");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(EMBlocks.GLIMMERBUD.getId(), EMBlocks.GLIMMERBUD_FLOWER_POT);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(EMBlocks.NIGHTBELL.getId(), EMBlocks.NIGHTBELL_FLOWER_POT);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(EMBlocks.WITCH_LAVENDER.getId(), EMBlocks.WITCH_LAVENDER_FLOWER_POT);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(EMBlocks.DAWNING_HYACINTH.getId(), EMBlocks.DAWNING_HYACINTH_FLOWER_POT);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(EMBlocks.CHRONOTHORN.getId(), EMBlocks.CHRONOTHORN_FLOWER_POT);
        });

    }

    private void newRegistry(final NewRegistryEvent event) {

        event.create(new RegistryBuilder<>(EMRegistries.WAND_HANDLES_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(MODID, "wooden")));

        event.create(new RegistryBuilder<>(EMRegistries.WAND_ORBS_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(MODID, "empty")));

        event.create(new RegistryBuilder<>(EMRegistries.WAND_BASE_EFFECT_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "empty")));

        event.create(new RegistryBuilder<>(EMRegistries.WAND_AUGMENT_EFFECT_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "empty")));

        event.create(new RegistryBuilder<>(EMRegistries.WAND_EXCLUSION_EFFECT_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "empty")));

        event.create(new RegistryBuilder<>(EMRegistries.WAND_SPELL_EFFECT_REGISTRY_KEY)
                .sync(true)
                .defaultKey(ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "empty")));

    }

    @SubscribeEvent
    public void onServerTick(ServerTickEvent.Post event) {
        SCHEDULER.tick(event.getServer().getTickCount());
    }

}
