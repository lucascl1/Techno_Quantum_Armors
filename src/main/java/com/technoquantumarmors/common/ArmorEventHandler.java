package com.technoquantumarmors.common;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ArmorEventHandler {
    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        PlayerEntity player = event.player;
        if (player == null || player.world.isRemote) return;
        if (player.getItemStackFromSlot(net.minecraft.inventory.EquipmentSlotType.HEAD).getItem() == com.technoquantumarmors.ModRegistry.ITEMS.get().getClass()) {
            player.addPotionEffect(new EffectInstance(Effects.NIGHT_VISION, 260, 0, false, false));
        }
    }
}
