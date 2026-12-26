package dev.ivalea.ethermist.item.wands;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.util.EMAttributes;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.ArrayList;
import java.util.List;

import static dev.ivalea.ethermist.item.wands.WandAttributeState.Operation.*;
import static net.neoforged.neoforge.common.extensions.IAttributeExtension.FORMAT;

public class WandAttributeState {

    private final List<WandAttributeHolder> modifiers = new ArrayList<>();

    public WandAttributeState() {}

    // Used to modify an attribute if it exists, and add it if it doesn't.
    public void modifyState(WandAttributeHolder modifyingHolder) {
        for (WandAttributeHolder holder : modifiers) {
            if (holder.getAttributeId() != modifyingHolder.getAttributeId()) continue;

            holder.modifyAmount(modifyingHolder.getOperation(), modifyingHolder.getAmount());
            return;
        }

        modifiers.add(modifyingHolder);
    }

    // Used when a set operation is being done on an existing attribute.
    public void modifyExistingAttribute(Holder<Attribute> attribute, Operation operation, float amount) {
        for (WandAttributeHolder holder : modifiers) {
            if (holder.attribute != attribute) continue;

            holder.modifyAmount(operation, amount);
            return;
        }
        Ethermist.LOGGER.warn("Attempted to update value of attribute {}, but it could not be found on itemstack.", attribute.getRegisteredName());
    }

    // Used when the value of an existing attribute is being outright replaced.
    public void modifyExistingAttribute(Holder<Attribute> attribute, float amount) {
        for (WandAttributeHolder holder : modifiers) {
            if (holder.attribute != attribute) continue;

            holder.amount = amount;
            return;
        }
        Ethermist.LOGGER.warn("Attempted to set value of attribute {}, but it could not be found on itemstack.", attribute.getRegisteredName());
    }

    public float getAttributeModifierAmount(Holder<Attribute> attribute) {
        for (WandAttributeHolder holder : modifiers) {
            if (holder.attribute != attribute) continue;
            return holder.amount;
        }
        Ethermist.LOGGER.warn("Attempted to get the value of attribute {}, but it could not be found on itemstack.", attribute.getRegisteredName());
        return 0.0f;
    }

    public void addAttribute(WandAttributeHolder attribute) {
        for (WandAttributeHolder holder : modifiers) {
            if (attribute.attribute == holder.attribute) {
                Ethermist.LOGGER.warn("Attempted to add attribute {} to itemstack, but it already exists. New value will be ignored.", attribute.attribute.getRegisteredName());
                return;
            }
        }

        modifiers.add(attribute);
    }

    public WandAttributeState seed(
            int baseCooldownTicks,
            float baseDamage,
            float baseLifespanSeconds,
            float baseProjectileSpeed,
            float baseKnockback,
            float baseInaccuracy
    ) {
        modifiers.add(new WandAttributeHolder("bonus_cooldown", EMAttributes.COOLDOWN, EMAttributes.BASE_WAND_COOLDOWN_ID, baseCooldownTicks / 20.0f, ADDITION));
        modifiers.add(new WandAttributeHolder("bonus_damage", EMAttributes.WAND_DAMAGE, EMAttributes.BASE_WAND_DAMAGE_ID, baseDamage, ADDITION));
        modifiers.add(new WandAttributeHolder("bonus_lifespan", EMAttributes.LIFESPAN, EMAttributes.BASE_WAND_PROJECTILE_LIFESPAN_ID, baseLifespanSeconds, ADDITION));
        modifiers.add(new WandAttributeHolder("bonus_projectile_speed", EMAttributes.PROJECTILE_SPEED, EMAttributes.BASE_WAND_PROJECTILE_SPEED_ID, baseProjectileSpeed, ADDITION));
        modifiers.add(new WandAttributeHolder("bonus_knockback", EMAttributes.WAND_KNOCKBACK, EMAttributes.BASE_WAND_KNOCKBACK_ID, baseKnockback, ADDITION));
        modifiers.add(new WandAttributeHolder("bonus_accuracy", EMAttributes.ACCURACY, EMAttributes.BASE_WAND_ACCURACY_ID, 1.0f - (baseInaccuracy / 100), ADDITION));
        return this;
    }

    public void addAllAttributesToBuilder(ItemAttributeModifiers.Builder builder) {
        for (WandAttributeHolder holder : modifiers) holder.addToBuilder(builder, EquipmentSlotGroup.MAINHAND);
    }

    public static class WandAttributeHolder {

        private final String id;
        private final Holder<Attribute> attribute;
        private final ResourceLocation attributeId;
        private float amount;
        private final Operation operation;

        public WandAttributeHolder(String id, Holder<Attribute> attribute, ResourceLocation attributeId, float amount,
                                   Operation operation) {
            this.id = id;
            this.attribute = attribute;
            this.attributeId = attributeId;
            this.amount = amount;
            this.operation = operation;
        }

        public void addToBuilder(ItemAttributeModifiers.Builder builder, EquipmentSlotGroup slot) {
            builder.add(
                    attribute,
                    new AttributeModifier(
                            attributeId,
                            amount,
                            operation == MULT || operation == PERCENT ?
                                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE :
                                    AttributeModifier.Operation.ADD_VALUE
                    ),
                    slot
            );
        }

        public boolean apply(WandAttributeState state) {
            for (WandAttributeHolder holder : state.modifiers) {
                if (holder.attribute != attribute) continue;

                modifyAmount(holder.operation, holder.amount);

                return true;
            }
            return false;
        }

        public void modifyAmount(Operation operation, float amount) {
            switch(operation) {
                case ADDITION -> this.amount += amount;
                case MULT -> this.amount *= amount;
                case PERCENT -> this.amount *= 1.0f + amount;
            }
        }

        public float getAmount() {
            return this.amount;
        }

        public Holder<Attribute> getAttribute() {
            return this.attribute;
        }

        public ResourceLocation getAttributeId() {
            return this.attributeId;
        }

        public Operation getOperation() {
            return this.operation;
        }

        public Component getAttributeComponent() {
            final int color = 0xAAAAAA;
            String formattedAmount = "";

            switch (this.operation) {
                case ADDITION -> formattedAmount = (amount > 0 ? "+" : "") + FORMAT.format(amount);
                case PERCENT -> {
                    double pct = amount * 100.0f;
                    formattedAmount = (pct > 0 ? "+" : "") + FORMAT.format(pct) + "%";
                }
                case MULT -> formattedAmount = "x" + FORMAT.format(amount);
            }
            return Component.translatable(
                    "item.ethermist.wand_handle.attribute",
                    formattedAmount,
                    Component.translatable(attribute.value().getDescriptionId())
            ).withColor(color);
        }

    }

    public enum Operation {
        ADDITION,
        MULT,
        PERCENT
    }

}
