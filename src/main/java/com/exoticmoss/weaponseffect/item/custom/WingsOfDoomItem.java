package com.exoticmoss.weaponseffect.item.custom;

import com.exoticmoss.weaponseffect.level.AbilityWeapon;
import com.exoticmoss.weaponseffect.level.WeaponLevels;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import com.exoticmoss.weaponseffect.entity.BlackHoleEntity;

import java.util.function.Consumer;


public class WingsOfDoomItem extends net.minecraft.world.item.SwordItem implements AbilityWeapon {
    /// Cooldown of the black hole ability (in ticks, 20 = 1 second)
    /// Time between two black holes for each level { I, II, III, IV, V } (ticks, 20 = 1 second).
    public static final int[] COOLDOWN_TICKS = {300, 225, 150, 75, 0};

    public WingsOfDoomItem(net.minecraft.world.item.Tier tier, Properties pProperties) {
        super(tier, pProperties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        WeaponLevels.rewardNormalHit(stack, attacker);
        target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 4), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 4), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 3), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 4), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 4), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 5), attacker);
        target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 3), attacker);

        if (target.level() instanceof ServerLevel serverLevel) {
            if (!target.fireImmune()) {
                target.igniteForSeconds(20);
            } else {
                // Can't burn: show some flames instead
                serverLevel.sendParticles(ParticleTypes.FLAME, target.getX(), target.getY() + target.getBbHeight() / 2, target.getZ(),
                        20, target.getBbWidth() / 2, target.getBbHeight() / 2, target.getBbWidth() / 2, 0.02);
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext pContext, java.util.List<Component> pTooltip, TooltipFlag pTooltipFlag) {
        pTooltip.add(Component.translatable("wings.of.doom.tooltip").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.tooltip.2").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.tooltip.3").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.line.2"));
        pTooltip.add(Component.translatable("wings.of.doom.immunities").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.2").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.3").withStyle(ChatFormatting.GREEN));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.4").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.5").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.6").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("wings.of.doom.immunities.tooltip.7").withStyle(ChatFormatting.RED));
        pTooltip.add(Component.translatable("wings.of.doom.line.3"));
        pTooltip.add(Component.translatable("wings.of.doom.abilitys").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("wings.of.doom.abilitys.name").withStyle(ChatFormatting.DARK_GRAY));
        pTooltip.add(Component.translatable("wings.of.doom.line.4"));
        pTooltip.add(Component.translatable("wings.of.doom.ability.description").withStyle(ChatFormatting.WHITE));
        super.appendHoverText(pStack, pContext, pTooltip, pTooltipFlag);
    }

    // Right-click: creates a Black Hole where the player is looking
    @Override
    public net.minecraft.world.InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        return com.exoticmoss.weaponseffect.level.Abilities.holder(useAbility(world, player, hand), player.getItemInHand(hand));
    }

    private InteractionResult useAbility(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack.getItem())) {
            return InteractionResult.FAIL;
        }
        int weaponLevel = WeaponLevels.level(stack);

        if (!world.isClientSide()) {
            Vec3 lookVec = player.getLookAngle();
            Vec3 eyePosition = player.getEyePosition(1.0f);

            HitResult hitResult = player.pick(20.0, 1.0f, false);
            Vec3 spawnPosition;

            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockHitResult blockHit = (BlockHitResult) hitResult;
                spawnPosition = new Vec3(blockHit.getBlockPos().getX() + 0.5,
                        blockHit.getBlockPos().getY() + 0.5,
                        blockHit.getBlockPos().getZ() + 0.5);
            } else {
                spawnPosition = eyePosition.add(lookVec.scale(5.0));
            }


            BlackHoleEntity blackHole = new BlackHoleEntity(world, spawnPosition.x, spawnPosition.y, spawnPosition.z, weaponLevel, player.getUUID());

            world.addFreshEntity(blackHole);

            //Cooldown of the black hole ability
            int cooldown = WeaponLevels.pick(COOLDOWN_TICKS, weaponLevel);
            if (cooldown > 0) player.getCooldowns().addCooldown(stack.getItem(), cooldown);
        }
        return InteractionResult.SUCCESS;
    }
}
