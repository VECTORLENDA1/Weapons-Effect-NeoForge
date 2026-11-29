package com.exoticmoss.weaponseffect.item.custom;

import com.exoticmoss.weaponseffect.level.Abilities;
import com.exoticmoss.weaponseffect.level.AbilityWeapon;
import com.exoticmoss.weaponseffect.level.WeaponLevels;
import com.exoticmoss.weaponseffect.entity.custom.FlameWaveEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Random;
import java.util.function.Consumer;

public class FireSwordItem extends net.minecraft.world.item.SwordItem implements AbilityWeapon {
    /// Time between two uses of the ability for each level { I, II, III, IV, V } (ticks, 20 = 1 second).
    public static final int[] COOLDOWN_TICKS = {40, 35, 30, 25, 0};

    public FireSwordItem(net.minecraft.world.item.Tier tier, Properties pProperties) {
        super(tier, pProperties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        WeaponLevels.rewardNormalHit(stack, attacker);
        if (!target.fireImmune()) {
            target.setRemainingFireTicks(15 * 20);
            playFlamethrowerSound(target.level(), target.blockPosition());

            spawnParticles(target.level(), target.position(), 20, target.getBbWidth() * 2.5, target.getBbHeight());
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext pContext, java.util.List<Component> pTooltip, TooltipFlag pTooltipFlag) {
        pTooltip.add(Component.translatable("fire.sword.tooltip").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("fire.line.2"));
        pTooltip.add(Component.translatable("fire.immunities").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("fire.immunities.tooltip").withStyle(ChatFormatting.RED));
        pTooltip.add(Component.translatable("fire.line.3"));
        pTooltip.add(Component.translatable("fire.ability").withStyle(ChatFormatting.WHITE));
        pTooltip.add(Component.translatable("fire.ability.name").withStyle(ChatFormatting.RED));
        pTooltip.add(Component.translatable("fire.line.4"));
        pTooltip.add(Component.translatable("fire.ability.description").withStyle(ChatFormatting.WHITE));
        super.appendHoverText(pStack, pContext, pTooltip, pTooltipFlag);
    }

    // Right-click: the ability (a wave of flames, see FlameWaveEntity)
    @Override
    public net.minecraft.world.InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return com.exoticmoss.weaponseffect.level.Abilities.holder(useAbility(level, player, hand), player.getItemInHand(hand));
    }

    private InteractionResult useAbility(Level level, Player player, InteractionHand hand) {
        return Abilities.use(level, player, hand, COOLDOWN_TICKS, "item.fire.sword.cooldown",
                (server, user, weapon, weaponLevel) -> FlameWaveEntity.launch(server, user, weaponLevel));
    }

    private void spawnParticles(Level level, Vec3 position, int particleCount, double width, double height) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        Random rand = new Random();

        for (int i = 0; i < particleCount; i++) {
            double offsetX = (rand.nextDouble() - 0.5) * width;
            double offsetY = rand.nextDouble() * height;
            double offsetZ = (rand.nextDouble() - 0.5) * width;

            serverLevel.sendParticles(ParticleTypes.FLAME, position.x + offsetX, position.y + offsetY, position.z + offsetZ, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    // Played by the server: every player nearby hears it
    private void playFlamethrowerSound(Level level, BlockPos position) {
        if (!level.isClientSide()) {
            level.playSound(null, position, SoundEvents.FIRE_AMBIENT, SoundSource.PLAYERS, 4.0F, 1.0F);
        }
    }
}
