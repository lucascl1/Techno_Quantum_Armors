package com.technoquantumarmors.blocks;

import net.minecraft.block.FurnaceBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.material.Material;

public class IonizedFurnaceBlock extends FurnaceBlock {
    public IonizedFurnaceBlock() {
        super(AbstractBlock.Properties.create(Material.ROCK).hardnessAndResistance(3.5f));
    }
}
