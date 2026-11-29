package com.exoticmoss.weaponseffect.util.render;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/// Gets an item ready to be drawn (see ItemStackRenderState).
public class ItemModelResolver {
    public void updateForNonLiving(ItemStackRenderState state, ItemStack stack, ItemDisplayContext context, Entity entity) {
        state.stack = stack;
        state.context = context;
        state.level = entity.level();
        state.seed = entity.getId();
    }
}
