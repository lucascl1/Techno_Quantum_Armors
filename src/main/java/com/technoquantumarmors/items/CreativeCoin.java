package com.technoquantumarmors.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.GameType;
import net.minecraft.util.text.StringTextComponent;

public class CreativeCoin extends Item {
    public CreativeCoin(Properties props) { super(props); }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!world.isRemote && player instanceof ServerPlayerEntity) {
            ServerPlayerEntity sp = (ServerPlayerEntity) player;
            if (sp.interactionManager.getGameType() == GameType.CREATIVE) {
                sp.setGameType(GameType.SURVIVAL);
                sp.sendMessage(new StringTextComponent("Game mode -> Survival"), sp.getUniqueID());
            } else {
                sp.setGameType(GameType.CREATIVE);
                sp.sendMessage(new StringTextComponent("Game mode -> Creative"), sp.getUniqueID());
            }
            stack.setDamage(stack.getDamage() + 1);
            if (stack.getDamage() >= stack.getMaxDamage()) stack.shrink(1);
        }
        return new ActionResult<>(ActionResultType.SUCCESS, stack);
    }
}
