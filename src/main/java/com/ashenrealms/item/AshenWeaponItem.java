package com.ashenrealms.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class AshenWeaponItem extends SwordItem {
    public enum Style {
        COMBO, HEAVY, SLAM, REACH, RAPID, ARCANE, SWEEP, RANGED, PIERCE,
        RUNE, STAGGER, GUARD, PRECISION, BLEED, CONTROL, BURST, RETURN
    }

    private final Style style;

    public AshenWeaponItem(Tier tier, int damage, float speed, Properties properties, Style style) {
        super(tier, damage, speed, properties);
        this.style = style;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (attacker instanceof Player player && !player.level().isClientSide) {
            switch (style) {
                case COMBO -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 0));
                case HEAVY, SLAM, BURST -> target.knockback(1.15D, player.getX() - target.getX(), player.getZ() - target.getZ());
                case REACH, PRECISION -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 50, 0));
                case RAPID, RETURN -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 45, 0));
                case ARCANE, RUNE -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
                case SWEEP, CONTROL -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 55, 1));
                case RANGED, PIERCE -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 70, 0));
                case STAGGER -> target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 50, 1));
                case GUARD -> player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 45, 0));
                case BLEED -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 45, 0));
            }
        }
        return result;
    }

    public Style getStyle() {
        return style;
    }
}
