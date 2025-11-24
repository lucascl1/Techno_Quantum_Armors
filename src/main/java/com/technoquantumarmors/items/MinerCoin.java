package com.technoquantumarmors.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.util.text.StringTextComponent;

public class MinerCoin extends Item {
    public MinerCoin(Properties props) { super(props); }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        if (!world.isRemote) {
            player.sendMessage(new StringTextComponent("Miner coin GUI not implemented yet."), player.getUniqueID());
        }
        return new ActionResult<>(ActionResultType.SUCCESS, player.getHeldItem(hand));
    }
}
