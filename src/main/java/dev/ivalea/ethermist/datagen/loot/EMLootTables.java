package dev.ivalea.ethermist.datagen.loot;

import dev.ivalea.ethermist.Ethermist;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class EMLootTables {

    private static final Set<ResourceKey<LootTable>> LOCATIONS = new HashSet<>();
    private static final Set<ResourceKey<LootTable>> IMMUTABLE_LOCATIONS = Collections.unmodifiableSet(LOCATIONS);

    // Chests
    public static final ResourceKey<LootTable> FORGEMASTER_COMMON = chest("forgemaster_common");
    public static final ResourceKey<LootTable> FORGEMASTER_UNCOMMON = chest("forgemaster_uncommon");
    public static final ResourceKey<LootTable> FORGEMASTER_RARE = chest("forgemaster_rare");
    public static final ResourceKey<LootTable> FORGEMASTER_FORGE = chest("forgemaster_forge");
    public static final ResourceKey<LootTable> FORGEMASTER_BATTLEMENTS = chest("forgemaster_battlements");
    public static final ResourceKey<LootTable> FORGEMASTER_KITCHEN = chest("forgemaster_kitchen");
    public static final ResourceKey<LootTable> FORGEMASTER_LIBRARY = chest("forgemaster_library");

    public static final ResourceKey<LootTable> STONE_RUINS_SIMPLE = chest("stone_ruins_simple");
    public static final ResourceKey<LootTable> STONE_RUINS_MEDIUM = chest("stone_ruins_medium");
    public static final ResourceKey<LootTable> STONE_RUINS_LARGE = chest("stone_ruins_large");
    public static final ResourceKey<LootTable> STONE_RUINS_END = chest("stone_ruins_end");

    public static final ResourceKey<LootTable> ANCIENT_STONE_PORTAL = chest("ancient_stone_portal");
    public static final ResourceKey<LootTable> STONE_PORTAL = chest("stone_portal");
    public static final ResourceKey<LootTable> TIMEWORN_PORTAL = chest("timeworn_portal");
    public static final ResourceKey<LootTable> SPARKLING_PORTAL = chest("sparkling_portal");

    public static final ResourceKey<LootTable> GLIMMERBUG_COMMON = chest("glimmerbug_common");

    public static final ResourceKey<LootTable> HOUSE_RUINS_COMMON = chest("house_ruins_common");
    public static final ResourceKey<LootTable> HOUSE_RUINS_UNCOMMON = chest("house_ruins_uncommon");
    public static final ResourceKey<LootTable> HOUSE_RUINS_RARE = chest("house_ruins_rare");

    // Injections
    public static final ResourceKey<LootTable> WITCH_ORB_TO_WITCH = inject("witch_orb/witch_orb_to_witch");
    public static final ResourceKey<LootTable> WITCH_ORB_TO_PILLAGER_OUTPOST = inject("witch_orb/witch_orb_to_pillager_outpost");

    public static final ResourceKey<LootTable> DULL_ORB_TO_SIMPLE_DUNGEON = inject("dull_orb/dull_orb_to_simple_dungeon");
    public static final ResourceKey<LootTable> DULL_ORB_TO_STRONGHOLD_CORRIDOR = inject("dull_orb/dull_orb_to_stronghold_corridor");
    public static final ResourceKey<LootTable> DULL_ORB_TO_STRONGHOLD_CROSSING = inject("dull_orb/dull_orb_to_stronghold_crossing");

    public static final ResourceKey<LootTable> FLAME_ORB_TO_NETHER_BRIDGE = inject("flame_orb/flame_orb_to_nether_bridge");
    public static final ResourceKey<LootTable> FLAME_ORB_TO_BASTION_OTHER = inject("flame_orb/flame_orb_to_bastion_other");

    public static final ResourceKey<LootTable> POISON_ORB_TO_CAVE_SPIDER = inject("poison_orb/poison_orb_to_cave_spider");
    public static final ResourceKey<LootTable> POISON_ORB_TO_JUNGLE_TEMPLE = inject("poison_orb/poison_orb_to_jungle_temple");
    public static final ResourceKey<LootTable> POISON_ORB_TO_MINESHAFT = inject("poison_orb/poison_orb_to_mineshaft");

    public static final ResourceKey<LootTable> LEVITATION_ORB_TO_END_CITY = inject("levitation_orb/levitation_orb_to_end_city");

    public static final ResourceKey<LootTable> FROZEN_ORB_TO_IGLOO = inject("frozen_orb/frozen_orb_to_igloo");

    public static final ResourceKey<LootTable> ANCIENT_ORB_TO_ANCIENT_CITY = inject("ancient_orb/ancient_orb_to_ancient_city");

    public EMLootTables() {}

    private static ResourceKey<LootTable> inject(String name) {
        return register("inject/" + name);
    }

    private static ResourceKey<LootTable> chest(String name) {
        return register("chests/" + name);
    }

    private static ResourceKey<LootTable> register(String name) {
        return register(ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, name)));
    }

    private static ResourceKey<LootTable> register(ResourceKey<LootTable> name) {
        if (LOCATIONS.add(name)) {
            return name;
        } else {
            throw new IllegalArgumentException(name.location() + " is already a registered built-in loot table");
        }
    }

    public static Set<ResourceKey<LootTable>> all() {
        return IMMUTABLE_LOCATIONS;
    }

}
