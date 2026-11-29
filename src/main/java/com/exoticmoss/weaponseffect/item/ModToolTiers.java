package com.exoticmoss.weaponseffect.item;

import com.exoticmoss.weaponseffect.util.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;

/// Materials of the weapons (durability, extra damage and enchantability).
/// Each weapon is repaired with itself: the "repair" tag of each material
/// (data/weaponseffect/tags/item/<weapon>.json) only contains that weapon.
public class ModToolTiers {
    //                                                                       incorrect blocks for drops                  uses  speed  damage  enchant  repair item
    public static final net.minecraft.world.item.Tier FIRE_SWORD = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1200, 1.0F, 1.0F, 12, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.FIRE_SWORD));
    public static final net.minecraft.world.item.Tier WITHER_SWORD = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1200, 1.0F, 1.0F, 15, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.WITHER_SWORD));
    public static final net.minecraft.world.item.Tier BLINDNESS_DAGGER = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1000, 1.0F, 1.0F, 8, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.BLINDNESS_DAGGER));
    public static final net.minecraft.world.item.Tier DARKNESS_MACE = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1800, 1.0F, 1.0F, 18, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.DARKNESS_MACE));
    public static final net.minecraft.world.item.Tier GIMLIS_AXE = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1600, 1.0F, 1.0F, 20, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.GIMLIS_AXE));
    public static final net.minecraft.world.item.Tier ICE_SWORD = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1100, 1.0F, 1.0F, 13, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.ICE_SWORD));
    public static final net.minecraft.world.item.Tier LANCE = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1200, 1.0F, 1.0F, 10, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.LANCE));
    public static final net.minecraft.world.item.Tier POISON_SWORD = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1000, 1.0F, 1.0F, 11, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.POISON_SWORD));
    public static final net.minecraft.world.item.Tier HAMMER = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4000, 1.0F, 1.0F, 7, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.HAMMER));
    public static final net.minecraft.world.item.Tier WINGS_OF_DOOM = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 8000, 1.0F, 1.0F, 30, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.WINGS_OF_DOOM));
    public static final net.minecraft.world.item.Tier SWIFTNESS_DAGGER = new net.neoforged.neoforge.common.SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 700, 1.0F, 1.0F, 8, () -> net.minecraft.world.item.crafting.Ingredient.of(ModTags.Items.SWIFTNESS_DAGGER));
}
