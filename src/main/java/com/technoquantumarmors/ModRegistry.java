package com.technoquantumarmors;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntityType;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.item.crafting.IRecipeSerializer;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TechnoQuantumArmors.MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TechnoQuantumArmors.MODID);
    public static final DeferredRegister<TileEntityType<?>> TILE_TYPES = DeferredRegister.create(ForgeRegistries.TILE_ENTITIES, TechnoQuantumArmors.MODID);
    public static final DeferredRegister<IRecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, TechnoQuantumArmors.MODID);
    public static final DeferredRegister<ContainerType<?>> CONTAINERS = DeferredRegister.create(ForgeRegistries.CONTAINERS, TechnoQuantumArmors.MODID);

    // Blocks
    public static final RegistryObject<Block> IONIZED_FURNACE = BLOCKS.register("ionized_furnace", () -> new com.technoquantumarmors.blocks.IonizedFurnaceBlock());
    public static final RegistryObject<Block> TECH_WORKTABLE = BLOCKS.register("tech_worktable", () -> new com.technoquantumarmors.blocks.TechWorktableBlock());

    // Items
    public static final RegistryObject<Item> CRYSTAL = ITEMS.register("crystal", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IDIUM = ITEMS.register("idium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IONIZED_CRYSTAL = ITEMS.register("ionized_crystal", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COIN_CREATIVE = ITEMS.register("coin_creative", () -> new com.technoquantumarmors.items.CreativeCoin(new Item.Properties().maxStackSize(1).maxDamage(15)));
    public static final RegistryObject<Item> COIN_MINER = ITEMS.register("coin_miner", () -> new com.technoquantumarmors.items.MinerCoin(new Item.Properties().maxStackSize(1)));
    public static final RegistryObject<Item> BEDROCK_FRAGMENT = ITEMS.register("bedrock_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPAWNER_FRAGMENT = ITEMS.register("spawner_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> END_FRAME_FRAGMENT = ITEMS.register("end_frame_fragment", () -> new Item(new Item.Properties()));

    // Recipe serializer registration (Ionized Furnace)
    public static final RegistryObject<IRecipeSerializer<?>> IONIZED_FURNACE_SERIALIZER =
            RECIPE_SERIALIZERS.register("ionized_furnace", () -> com.technoquantumarmors.recipe.IonizedFurnaceSerializer.INSTANCE);

    // TileEntityType (associate with block)
    public static final RegistryObject<TileEntityType<com.technoquantumarmors.tile.IonizedFurnaceTileEntity>> IONIZED_FURNACE_TILE =
            TILE_TYPES.register("ionized_furnace_tile", () -> TileEntityType.Builder.create(com.technoquantumarmors.tile.IonizedFurnaceTileEntity::new, IONIZED_FURNACE.get()).build(null));

    // Container type
    public static final RegistryObject<ContainerType<com.technoquantumarmors.container.IonizedFurnaceContainer>> IONIZED_FURNACE_CONTAINER =
            CONTAINERS.register("ionized_furnace", () -> new ContainerType<>(com.technoquantumarmors.container.IonizedFurnaceContainer::new));
}
