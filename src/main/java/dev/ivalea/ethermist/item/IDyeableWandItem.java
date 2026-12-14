package dev.ivalea.ethermist.item;

import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.ethermist.component.EMDataComponents;
import dev.ivalea.ethermist.component.WandHandleEntry;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.EMWandHandles;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.WandHandle;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public interface IDyeableWandItem {

    default WandHandle getHandle(ItemStack stack) {
        WandHandleEntry entry = stack.get(EMDataComponents.WAND_HANDLE.get());
        if (entry == null) return EMWandHandles.WOODEN.get();

        String id = entry.handle();

        ResourceLocation location = ResourceLocation.tryParse(id);
        if (location == null) return EMWandHandles.WOODEN.get();

        Registry<WandHandle> registry = EMRegistries.WAND_HANDLES.getRegistry().get();
        WandHandle handle = registry.get(location);
        return handle != null ? handle : EMWandHandles.WOODEN.get();
    }

    default float[] getTrailColor(ItemStack stack) {
        return new float[] {1.0F, 1.0F, 1.0F};
    }

}
