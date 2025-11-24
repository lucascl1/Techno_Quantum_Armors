package com.technoquantumarmors;

import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.fml.RegistryObject;

public class ModArmor {
    public static final RegistryObject<Item> MK1_HELMET = ModRegistry.ITEMS.register("mk1_helmet",
            () -> new ArmorItem(ModArmorMaterial.MK1, EquipmentSlotType.HEAD, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK1_CHEST = ModRegistry.ITEMS.register("mk1_chestplate",
            () -> new ArmorItem(ModArmorMaterial.MK1, EquipmentSlotType.CHEST, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK1_LEGS = ModRegistry.ITEMS.register("mk1_leggings",
            () -> new ArmorItem(ModArmorMaterial.MK1, EquipmentSlotType.LEGS, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK1_BOOTS = ModRegistry.ITEMS.register("mk1_boots",
            () -> new ArmorItem(ModArmorMaterial.MK1, EquipmentSlotType.FEET, new Item.Properties().group(ItemGroup.COMBAT)));

    public static final RegistryObject<Item> MK2_HELMET = ModRegistry.ITEMS.register("mk2_helmet",
            () -> new ArmorItem(ModArmorMaterial.MK2, EquipmentSlotType.HEAD, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK2_CHEST = ModRegistry.ITEMS.register("mk2_chestplate",
            () -> new ArmorItem(ModArmorMaterial.MK2, EquipmentSlotType.CHEST, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK2_LEGS = ModRegistry.ITEMS.register("mk2_leggings",
            () -> new ArmorItem(ModArmorMaterial.MK2, EquipmentSlotType.LEGS, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> MK2_BOOTS = ModRegistry.ITEMS.register("mk2_boots",
            () -> new ArmorItem(ModArmorMaterial.MK2, EquipmentSlotType.FEET, new Item.Properties().group(ItemGroup.COMBAT)));

    public static final RegistryObject<Item> QUANTUM_HELMET = ModRegistry.ITEMS.register("quantum_helmet",
            () -> new ArmorItem(ModArmorMaterial.QUANTUM, EquipmentSlotType.HEAD, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> QUANTUM_CHEST = ModRegistry.ITEMS.register("quantum_chestplate",
            () -> new ArmorItem(ModArmorMaterial.QUANTUM, EquipmentSlotType.CHEST, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> QUANTUM_LEGS = ModRegistry.ITEMS.register("quantum_leggings",
            () -> new ArmorItem(ModArmorMaterial.QUANTUM, EquipmentSlotType.LEGS, new Item.Properties().group(ItemGroup.COMBAT)));
    public static final RegistryObject<Item> QUANTUM_BOOTS = ModRegistry.ITEMS.register("quantum_boots",
            () -> new ArmorItem(ModArmorMaterial.QUANTUM, EquipmentSlotType.FEET, new Item.Properties().group(ItemGroup.COMBAT)));
}
