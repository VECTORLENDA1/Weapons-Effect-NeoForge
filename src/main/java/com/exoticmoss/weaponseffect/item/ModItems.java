package com.exoticmoss.weaponseffect.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.exoticmoss.weaponseffect.item.custom.*;

import static com.exoticmoss.weaponseffect.WeaponsEffect.MODID;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);



    //WEAPONS//
    // .sword(material, attack damage, attack speed) -> the damage shown in game is: attack damage + 1 (material) + 1 (hand)
    public static final DeferredItem<Item> FIRE_SWORD = ITEMS.register("fire_sword", () -> new FireSwordItem(ModToolTiers.FIRE_SWORD, new Item.Properties().fireResistant().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.FIRE_SWORD, 8, -2.2F))));
    public static final DeferredItem<Item> WITHER_SWORD = ITEMS.register("wither_sword", () -> new WitherSwordItem(ModToolTiers.WITHER_SWORD, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.WITHER_SWORD, 8, -2.2F))));
    public static final DeferredItem<Item> BLINDNESS_DAGGER = ITEMS.register("blindness_dagger", () -> new BlindnessDaggerItem(ModToolTiers.BLINDNESS_DAGGER, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.BLINDNESS_DAGGER, 4, -0.3F))));
    public static final DeferredItem<Item> DARKNESS_MACE = ITEMS.register("darkness_mace", () -> new DarknessMaceItem(ModToolTiers.DARKNESS_MACE, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.DARKNESS_MACE, 13, -2.8F))));
    public static final DeferredItem<Item> GIMLIS_AXE = ITEMS.register("gimlis_axe", () -> new GimlisAxeItem(ModToolTiers.GIMLIS_AXE, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.GIMLIS_AXE, 10, -2.6F))));
    public static final DeferredItem<Item> ICE_SWORD = ITEMS.register("ice_sword", () -> new IceSwordItem(ModToolTiers.ICE_SWORD, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.ICE_SWORD, 8, -2.2F))));
    public static final DeferredItem<Item> LANCE = ITEMS.register("lance", () -> new LanceItem(ModToolTiers.LANCE, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.LANCE, 6, -1.3F))));
    public static final DeferredItem<Item> POISON_SWORD = ITEMS.register("poison_sword", () -> new PoisonSwordItem(ModToolTiers.POISON_SWORD, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.POISON_SWORD, 8, -2.2F))));
    public static final DeferredItem<Item> HAMMER = ITEMS.register("hammer", () -> new HammerItem(ModToolTiers.HAMMER, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.HAMMER, 18, -3.0F))));
    public static final DeferredItem<Item> WINGS_OF_DOOM = ITEMS.register("wings_of_doom", () -> new WingsOfDoomItem(ModToolTiers.WINGS_OF_DOOM, new Item.Properties().fireResistant().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.WINGS_OF_DOOM, 48, -0F))));
    public static final DeferredItem<Item> SWIFTNESS_DAGGER = ITEMS.register("swiftness_dagger", () -> new SwiftnessDaggerItem(ModToolTiers.SWIFTNESS_DAGGER, new Item.Properties().attributes(net.minecraft.world.item.SwordItem.createAttributes(ModToolTiers.SWIFTNESS_DAGGER, 4, -0.3F))));


    //RITUAL//
    /// Damage the Soul Core dropped as an item never takes (fire, lava, explosions, lightning, cactus...).
    /// The list is in data/weaponseffect/tags/damage_type/soul_core_immune.json
    public static final TagKey<DamageType> SOUL_CORE_IMMUNE =
            TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(MODID, "soul_core_immune"));

    /// Spent in the Soul Ritual that raises the level of a weapon (see SoulRitualEntity).
    public static final DeferredItem<Item> SOUL_CORE = ITEMS.register("soul_core", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant()) {
                // (see SOUL_CORE_IMMUNE)
                @Override
                public boolean canBeHurtBy(ItemStack stack, net.minecraft.world.damagesource.DamageSource source) {
                    return !source.is(SOUL_CORE_IMMUNE);
                }
            });

    public static void Register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
