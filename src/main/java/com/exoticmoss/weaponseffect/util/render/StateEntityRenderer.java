package com.exoticmoss.weaponseffect.util.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

/// An entity renderer the way later versions of Minecraft do it: first it reads what it needs from the entity
/// (extractRenderState), then it draws only from that (submit).
public abstract class StateEntityRenderer<T extends Entity, S extends EntityRenderState> extends EntityRenderer<T> {
    /// Gets the items ready to be drawn (see ItemStackRenderState).
    private final ItemModelResolver itemModelResolver = new ItemModelResolver();

    protected StateEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public ItemModelResolver itemModelResolver() {
        return itemModelResolver;
    }

    public abstract S createRenderState();

    public void extractRenderState(T entity, S state, float partialTicks) {
        state.x = Mth.lerp(partialTicks, entity.xOld, entity.getX());
        state.y = Mth.lerp(partialTicks, entity.yOld, entity.getY());
        state.z = Mth.lerp(partialTicks, entity.zOld, entity.getZ());
        state.ageInTicks = entity.tickCount + partialTicks;
        state.outlineColor = 0;
    }

    public void submit(S state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
    }

    /// The box that must be on screen for the entity to be drawn.
    protected AABB getBoundingBoxForCulling(T entity) {
        return entity.getBoundingBoxForCulling();
    }

    @Override
    public boolean shouldRender(T entity, Frustum frustum, double camX, double camY, double camZ) {
        if (!entity.shouldRender(camX, camY, camZ)) return false;
        if (entity.noCulling) return true;
        AABB box = getBoundingBoxForCulling(entity).inflate(0.5);
        if (box.hasNaN() || box.getSize() == 0) box = new AABB(entity.getX() - 2, entity.getY() - 2, entity.getZ() - 2,
                entity.getX() + 2, entity.getY() + 2, entity.getZ() + 2);
        return frustum.isVisible(box);
    }

    @Override
    public void render(T entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int packedLight) {
        S state = createRenderState();
        extractRenderState(entity, state, partialTick);
        state.lightCoords = packedLight;
        submit(state, poseStack, new SubmitNodeCollector(buffers),
                new CameraRenderState(Minecraft.getInstance().gameRenderer.getMainCamera().getPosition()));
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
