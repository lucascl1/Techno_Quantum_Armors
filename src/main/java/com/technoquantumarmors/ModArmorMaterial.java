package com.technoquantumarmors;

import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.IArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;

import java.util.function.Supplier;

public enum ModArmorMaterial implements IArmorMaterial {
    MK1("mk1", 7, new int[]{2,5,6,2}, 9, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 0.0F, () -> Items.DIAMOND),
    MK2("mk2", 22, new int[]{3,6,8,3}, 15, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, 0.0F, () -> Items.NETHERITE_INGOT),
    QUANTUM("quantum", 999, new int[]{4,8,10,4}, 25, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, 4.0F, () -> Items.NETHERITE_INGOT);

    private final String name;
    private final int durabilityMultiplier;
    private final int[] armorValues;
    private final int enchantability;
    private final SoundEvent equipSound;
    private final float toughness;
    private final Supplier<Item> repairMaterial;

    ModArmorMaterial(String name, int durabilityMultiplier, int[] armorValues, int enchantability, SoundEvent equipSound, float toughness, Supplier<Item> repairMaterial) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.armorValues = armorValues;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.repairMaterial = repairMaterial;
    }

    private static final int[] BASE_DURABILITY = new int[]{13,15,16,11};

    @Override public int getDurability(EquipmentSlotType slotIn) { return BASE_DURABILITY[slotIn.getIndex()] * this.durabilityMultiplier; }
    @Override public int getDamageReductionAmount(EquipmentSlotType slotIn) { return this.armorValues[slotIn.getIndex()]; }
    @Override public int getEnchantability() { return this.enchantability; }
    @Override public SoundEvent getSoundEvent() { return this.equipSound; }
    @Override public Ingredient getRepairMaterial() { return Ingredient.fromItems(this.repairMaterial.get()); }
    @Override public String getName() { return "techno_quantum_armors:" + this.name; }
    @Override public float getToughness() { return this.toughness; }
    @Override public float getKnockbackResistance() { return 0; }
}
