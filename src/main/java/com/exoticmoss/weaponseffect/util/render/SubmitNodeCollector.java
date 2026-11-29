package com.exoticmoss.weaponseffect.util.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiConsumer;

/// Where the renderers of this mod draw (the way later versions of Minecraft do it): shapes made of vertices
/// with a render type, and models, drawn right away in the buffers of this frame.
public record SubmitNodeCollector(MultiBufferSource buffers) {
    public void submitCustomGeometry(PoseStack pose, RenderType type, BiConsumer<PoseStack.Pose, VertexConsumer> drawing) {
        drawing.accept(pose.last(), buffers.getBuffer(type));
    }

    /// (later versions draw in layers; here everything is drawn right away)
    public SubmitNodeCollector order(int order) {
        return this;
    }

    /// A model with its texture.
    public void submitModel(Model model, PoseStack pose, ResourceLocation texture, int light, int overlay) {
        model.renderToBuffer(pose, buffers.getBuffer(model.renderType(texture)), light, overlay);
    }

    /// A model with a render type (like the enchantment glint).
    public void submitModel(Model model, PoseStack pose, RenderType type, int light, int overlay) {
        model.renderToBuffer(pose, buffers.getBuffer(type), light, overlay);
    }
}
