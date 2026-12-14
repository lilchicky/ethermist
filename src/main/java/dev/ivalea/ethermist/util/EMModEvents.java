package dev.ivalea.ethermist.util;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.entity.EMEntityTypes;
import dev.ivalea.ethermist.entity.client.model.*;
import dev.ivalea.ethermist.entity.mobs.*;
import dev.ivalea.ethermist.entity.client.model.*;
import dev.ivalea.ethermist.entity.mobs.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = Ethermist.MODID)
public class EMModEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GloomieModel.LAYER_LOCATION, GloomieModel::createBodyLayer);
        event.registerLayerDefinition(GlimmerbugQueenModel.LAYER_LOCATION, GlimmerbugQueenModel::createBodyLayer);
        event.registerLayerDefinition(GlimmerbugModel.LAYER_LOCATION, GlimmerbugModel::createBodyLayer);
        event.registerLayerDefinition(ForgemasterModel.LAYER_LOCATION, ForgemasterModel::createBodyLayer);
        event.registerLayerDefinition(PylonModel.LAYER_LOCATION, PylonModel::createBodyLayer);
        event.registerLayerDefinition(RunicSkeletonModel.LAYER_LOCATION, RunicSkeletonModel::createBodyLayer);
        event.registerLayerDefinition(SiherekModel.LAYER_LOCATION, SiherekModel::createBodyLayer);
        event.registerLayerDefinition(KarakaModel.LAYER_LOCATION, KarakaModel::createBodyLayer);
        event.registerLayerDefinition(ZalkulModel.LAYER_LOCATION, ZalkulModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(EMEntityTypes.GLOOMIE.get(), GloomieEntity.createAttributes().build());
        event.put(EMEntityTypes.GLIMMERBUG_QUEEN.get(), GlimmerbugQueenEntity.createAttributes().build());
        event.put(EMEntityTypes.GLIMMERBUG.get(), GlimmerbugEntity.createAttributes().build());
        event.put(EMEntityTypes.FORGEMASTER.get(), ForgemasterEntity.createAttributes().build());
        event.put(EMEntityTypes.PYLON.get(), PylonEntity.createAttributes().build());
        event.put(EMEntityTypes.RUNIC_SKELETON.get(), RunicSkeletonEntity.createAttributes().build());
        event.put(EMEntityTypes.SIHEREK.get(), SiherekEntity.createAttributes().build());
        event.put(EMEntityTypes.KARAKA.get(), KarakaEntity.createAttributes().build());
        event.put(EMEntityTypes.ZALKUL.get(), ZalkulEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onAddEntityAttributes(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> entity : event.getTypes()) {
            event.add(entity, EMAttributes.COOLDOWN);
            event.add(entity, EMAttributes.WAND_DAMAGE);
            event.add(entity, EMAttributes.WAND_KNOCKBACK, 1.0);
            event.add(entity, EMAttributes.PROJECTILE_SPEED, 1.0);
            event.add(entity, EMAttributes.LIFESPAN);
            event.add(entity, EMAttributes.ACCURACY, 0.0);
        }
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {

        event.register(
                EMEntityTypes.GLIMMERBUG.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GlimmerbugEntity::checkSpawn,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                EMEntityTypes.KARAKA.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                KarakaEntity::checkSpawn,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                EMEntityTypes.GLOOMIE.get(),
                SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GloomieEntity::checkSpawn,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                EMEntityTypes.RUNIC_SKELETON.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                EMEntityTypes.SIHEREK.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

        event.register(
                EMEntityTypes.ZALKUL.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                ZalkulEntity::checkZalkulSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );

    }

}
