package dev.ivalea.ethermist.worldgen.portal;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.block.EMBlocks;
import com.google.common.collect.ImmutableSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EMPOIs {

    public static final DeferredRegister<PoiType> EM_POI_TYPES = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, Ethermist.MODID);

    public static final DeferredHolder<PoiType, PoiType> ETHERMIST_PORTAL = EM_POI_TYPES.register("ethermist_portal",
            () -> new PoiType(
                    ImmutableSet.copyOf(
                            EMBlocks.ETHERMIST_PORTAL.get().getStateDefinition().getPossibleStates()
                    )
                    , 1
                    , 1
            )
    );

    public static void register (IEventBus bus) {
        EM_POI_TYPES.register(bus);
    }

}
