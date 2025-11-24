package com.technoquantumarmors.tools;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.IItemTier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class QuantumPickaxe extends PickaxeItem {

    public QuantumPickaxe(IItemTier tier, int atk, float speed, Item.Properties props) {
        super(tier, atk, speed, props);
    }

    @Override
    public boolean onBlockDestroyed(ItemStack stack, World world, BlockState state, BlockPos pos, Entity entity) {
        if (world.isRemote || !(entity instanceof PlayerEntity)) return true;

        Block block = state.getBlock();

        boolean isIndestructible =
                block == Blocks.BEDROCK ||
                block == Blocks.END_PORTAL_FRAME ||
                block == Blocks.SPAWNER;

        if (isIndestructible) {
            world.destroyBlock(pos, true);
            return true;
        }

        int radius = 2; // 5x5
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                BlockPos target = pos.add(dx, 0, dz);
                BlockState targetState = world.getBlockState(target);
                Block targetBlock = targetState.getBlock();
                if (targetState.isAir(world, target)) continue;
                boolean targetIndestructible =
                        targetBlock == Blocks.BEDROCK ||
                        targetBlock == Blocks.END_PORTAL_FRAME ||
                        targetBlock == Blocks.SPAWNER;
                if (targetIndestructible) continue;
                world.destroyBlock(target, true);
            }
        }
        return true;
    }

    @Override public boolean isDamageable() { return false; }
    @Override public boolean isDamaged(ItemStack stack) { return false; }
}
