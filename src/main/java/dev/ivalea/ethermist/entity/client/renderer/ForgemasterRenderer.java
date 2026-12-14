package dev.ivalea.ethermist.entity.client.renderer;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.entity.client.model.ForgemasterModel;
import dev.ivalea.ethermist.entity.mobs.ForgemasterEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ForgemasterRenderer extends MobRenderer<ForgemasterEntity, ForgemasterModel<ForgemasterEntity>> {

    public ForgemasterRenderer(EntityRendererProvider.Context context) {
        super(context, new ForgemasterModel<>(context.bakeLayer(ForgemasterModel.LAYER_LOCATION)), 0.35f);
    }

    @Override
    public void render(ForgemasterEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        if (entity.isBaby()) {
            poseStack.scale(0.35f, 0.35f, 0.35f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(ForgemasterEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "textures/entity/forgemaster/forgemaster.png");
    }

}
