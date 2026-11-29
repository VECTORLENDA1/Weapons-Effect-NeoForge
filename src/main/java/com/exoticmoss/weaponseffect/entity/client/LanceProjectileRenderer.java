package com.exoticmoss.weaponseffect.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.exoticmoss.weaponseffect.util.render.SubmitNodeCollector;
import com.exoticmoss.weaponseffect.util.render.StateEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import com.exoticmoss.weaponseffect.util.render.RenderTypes;
import com.exoticmoss.weaponseffect.util.render.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Unit;
import net.minecraft.world.phys.AABB;
import com.exoticmoss.weaponseffect.entity.custom.LanceProjectileEntity;

/// Draws the thrown Lance (same idea as the vanilla ThrownTridentRenderer).
public class LanceProjectileRenderer extends StateEntityRenderer<LanceProjectileEntity, LanceProjectileRenderer.State> {
    /// The render state of the trident, plus the size (the giant lance of level V is bigger).
    public static class State extends ThrownTridentRenderState {
        float scale = 1;
    }

    private final LanceProjectileModel model;

    public LanceProjectileRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
        this.model = new LanceProjectileModel(pContext.bakeLayer(LanceProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.scale(state.scale, state.scale, state.scale);
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot - 90.0F));
        collector.order(0).submitModel(this.model, Unit.INSTANCE, poseStack, LanceProjectileModel.TEXTURE,
                state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay) null);
        if (state.isFoil) {
            // Enchantment glint
            collector.order(1).submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entityGlint(),
                    state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay) null);
        }
        poseStack.popPose();
        super.submit(state, poseStack, collector, camera);
    }

    @Override
    protected AABB getBoundingBoxForCulling(LanceProjectileEntity entity) {
        return super.getBoundingBoxForCulling(entity).inflate(entity.isGiant() ? 2.5 * entity.giantScale() : 2.5);
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(LanceProjectileEntity entity, State state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.yRot = entity.getYRot(partialTicks);
        state.xRot = entity.getXRot(partialTicks);
        state.isFoil = entity.isFoil();
        state.scale = entity.isGiant() ? entity.giantScale() : 1;
    }
}
