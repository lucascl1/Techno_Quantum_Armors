package com.technoquantumarmors;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TechnoQuantumArmors.MODID)
public class TechnoQuantumArmors {
    public static final String MODID = "techno_quantum_armors";

    public TechnoQuantumArmors() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModRegistry.ITEMS.register(bus);
        ModRegistry.BLOCKS.register(bus);
        ModRegistry.TILE_TYPES.register(bus);
        ModRegistry.RECIPE_SERIALIZERS.register(bus);
        ModRegistry.CONTAINERS.register(bus);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new com.technoquantumarmors.common.ArmorEventHandler());
    }
}
