package dev.ivalea.ethermist.item;

import dev.ivalea.ethermist.util.EMAttributes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.common.extensions.IAttributeExtension;
import org.jetbrains.annotations.Nullable;

public class WandAttributes extends RangedAttribute implements IAttributeExtension {

    public WandAttributes(String descriptionId, double defaultValue, double min, double max) {
        super(descriptionId, defaultValue, min, max);
    }

    @Override
    public @Nullable ResourceLocation getBaseId() {
        if (this == EMAttributes.COOLDOWN.value()) return EMAttributes.BASE_WAND_COOLDOWN_ID;
        else if (this == EMAttributes.WAND_DAMAGE.value()) return EMAttributes.BASE_WAND_DAMAGE_ID;
        else if (this == EMAttributes.LIFESPAN.value()) return EMAttributes.BASE_WAND_PROJECTILE_LIFESPAN_ID;
        else if (this == EMAttributes.ACCURACY.value()) return EMAttributes.BASE_WAND_ACCURACY_ID;
        else if (this == EMAttributes.WAND_KNOCKBACK.value()) return EMAttributes.BASE_WAND_KNOCKBACK_ID;
        else if (this == EMAttributes.PROJECTILE_SPEED.value()) return EMAttributes.BASE_WAND_PROJECTILE_SPEED_ID;
        return null;
    }
}
