package dev.ivalea.ethermist.item.wands.wand_orb_effects;

import dev.ivalea.ethermist.item.wands.wand_projectile.WandProjectile;
import dev.ivalea.ethermist.item.wands.wand_projectile.WandShotItem;
import net.minecraft.world.entity.Entity;

public interface IWandOrbEffect {
    void apply(WandShotItem shotItem, Entity target, Entity shooter, WandProjectile shot);
}
