package com.exoticmoss.weaponseffect.item.custom;

import com.exoticmoss.weaponseffect.entity.custom.DarknessSlamEntity;
import com.exoticmoss.weaponseffect.level.Abilities;
import com.exoticmoss.weaponseffect.level.AbilityWeapon;
import com.exoticmoss.weaponseffect.level.WeaponLevels;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class DarknessMaceItem extends net.minecraft.world.item.SwordItem implements AbilityWeapon {
    /// Time between two uses of the ability for each level { I, II, III, IV, V } (ticks, 20 = 1 second).
    public static final int[] COOLDOWN_TICKS = {200, 180, 160, 140, 0};

    public DarknessMaceItem(net.minecraft.world.item.Tier tier, Properties pProperties) {
        super(tier, pProperties);
    }

    @Override
    public boolean hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
        WeaponLevels.rewardNormalHit(pStack, pAttacker);
        pTarget.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 20), pAttacker);
        pTarget.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 2), pAttacker);
        return super.hurtEnemy(pStack, pTarget, pAttacker);
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext pContext, java.util.List<Component> pTooltip, TooltipFlag pTooltipFlag) {
        pTooltip.add(Component.translatable("darkness.mace.tooltip").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("darkness.line.2"));
        pTooltip.add(Component.translatable("darkness.immunities").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("darkness.immunities.tooltip").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("darkness.line.3"));
        pTooltip.add(Component.translatable("darkness.ability").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("darkness.ability.name").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("darkness.line.4"));
        pTooltip.add(Component.translatable("darkness.ability.description").withStyle(ChatFormatting.WHITE));
        super.appendHoverText(pStack, pContext, pTooltip, pTooltipFlag);
    }

    // Right-click: the ability (a leap and a slam that leaves a darkness zone, see DarknessSlamEntity)
    @Override
    public net.minecraft.world.InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return com.exoticmoss.weaponseffect.level.Abilities.holder(useAbility(level, player, hand), player.getItemInHand(hand));
    }

    private InteractionResult useAbility(Level level, Player player, InteractionHand hand) {
        // Only from the ground: no jumping again and again in the air to fly
        return Abilities.use(level, player, hand, COOLDOWN_TICKS, "item.darkness.mace.cooldown",
                (user, weaponLevel) -> user.onGround(), "weaponseffect.ability.ground",
                (server, user, weapon, weaponLevel) -> DarknessSlamEntity.leap(server, user, weaponLevel));
    }
}
