package com.gmail.thelilchicken01.ethermist.datagen.loot.predicates;

import com.gmail.thelilchicken01.ethermist.entity.mobs.KarakaEntity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public record KarakaPredicate(boolean antler) implements EntitySubPredicate {

    public static final MapCodec<KarakaPredicate> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Codec.BOOL.optionalFieldOf("has_antler", false)
                            .forGetter(KarakaPredicate::antler)
            ).apply(instance, KarakaPredicate::new)
    );

    public static KarakaPredicate hasAntlers(boolean antler) {
        return new KarakaPredicate(antler);
    }

    public boolean matches(Entity entity, ServerLevel level, @Nullable Vec3 position) {
        return entity instanceof KarakaEntity karaka && karaka.hasAntlers() == antler;
    }

    public MapCodec<KarakaPredicate> codec() {
        return EMSubPredicates.KARAKA.get();
    }
}
