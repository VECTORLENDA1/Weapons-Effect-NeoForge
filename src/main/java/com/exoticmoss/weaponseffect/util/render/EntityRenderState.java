package com.exoticmoss.weaponseffect.util.render;

/// What a renderer reads from an entity before drawing it (the way later versions of Minecraft do it).
public class EntityRenderState {
    public double x, y, z;
    public float ageInTicks;
    public int lightCoords;
    public int outlineColor;
}
