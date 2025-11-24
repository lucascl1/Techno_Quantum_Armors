package com.technoquantumarmors.tools;

import net.minecraft.item.SwordItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.DamageSource;

public class QuantumSword extends SwordItem {
    public QuantumSword(net.minecraft.item.IItemTier tier, int attackDamageIn, float attackSpeedIn, Item.Properties props) {
        super(tier, attackDamageIn, attackSpeedIn, props);
    }

    @Override
    public boolean hitEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.world.isRemote) {
            if (target instanceof PlayerEntity) {
                PlayerEntity p = (PlayerEntity) target;
                boolean wearingQuantum = p.getItemStackFromSlot(net.minecraft.inventory.EquipmentSlotType.CHEST).getItem() == com.technoquantumarmors.ModRegistry.ITEMS.get().getClass();
                if (!wearingQuantum) {
                    target.attackEntityFrom(DamageSource.causePlayerDamage((PlayerEntity) attacker), Float.MAX_VALUE/2f);
                }
            } else {
                target.attackEntityFrom(DamageSource.causePlayerDamage((PlayerEntity) attacker), 1000.0F);
            }
        }
        return super.hitEntity(stack, target, attacker);
    }
}
