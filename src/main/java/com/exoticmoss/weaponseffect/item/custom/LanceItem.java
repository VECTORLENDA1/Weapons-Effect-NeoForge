package com.exoticmoss.weaponseffect.item.custom;

import com.exoticmoss.weaponseffect.level.AbilityWeapon;
import com.exoticmoss.weaponseffect.level.WeaponLevels;
import com.exoticmoss.weaponseffect.entity.custom.LanceProjectileEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/// Lance. Thrown like a trident: hold right-click to pull it back, release to throw.
/// Ability "Rain of Lances": when the thrown lance hits something, lances fall from the sky around it
/// (amount, damage and size in LanceProjectileEntity).
public class LanceItem extends net.minecraft.world.item.SwordItem implements AbilityWeapon {
    /// How long right-click must be held before the lance can be thrown (ticks, the same as the trident).
    private static final int CHARGE_TICKS = 10;
    /// How fast the lance is thrown (the trident is 2.5).
    private static final float THROW_SPEED = 3.0F;

    public LanceItem(net.minecraft.world.item.Tier tier, Properties properties) {
        super(tier, properties);
    }

    // Right-click: start pulling the lance back (the trident animation)
    // Normal hit: a little experience for the weapon
    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        WeaponLevels.rewardNormalHit(stack, attacker);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public net.minecraft.world.InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return com.exoticmoss.weaponseffect.level.Abilities.holder(useAbility(level, player, hand), player.getItemInHand(hand));
    }

    private InteractionResult useAbility(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public net.minecraft.world.item.UseAnim getUseAnimation(ItemStack stack) {
        return net.minecraft.world.item.UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return 72000;
    }

    // Right-click released: throw the lance (if it was pulled back long enough)
    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity user, int remainingTime) {
        if (!(user instanceof Player player) || getUseDuration(stack, user) - remainingTime < CHARGE_TICKS) return;

        if (level instanceof ServerLevel serverLevel) {
            ItemStack thrown = stack.split(1);
            LanceProjectileEntity lance = new LanceProjectileEntity(serverLevel, player, thrown);
            lance.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, THROW_SPEED, 1.0F);
            // (in creative the lance stays in the hand)
            if (player.hasInfiniteMaterials()) stack.grow(1);
            if (player.hasInfiniteMaterials()) lance.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
            serverLevel.addFreshEntity(lance);
            serverLevel.playSound(null, lance, SoundEvents.TRIDENT_THROW.value(), SoundSource.PLAYERS, 1.0F, 0.8F);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, java.util.List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("lance.tooltip").withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("lance.line.2"));
        tooltip.add(Component.translatable("lance.immunities").withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("lance.immunities.tooltip").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("lance.line.3"));
        tooltip.add(Component.translatable("lance.ability").withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("lance.ability.name").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("lance.line.4"));
        tooltip.add(Component.translatable("lance.ability.description").withStyle(ChatFormatting.WHITE));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
