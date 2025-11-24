package com.technoquantumarmors.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import net.minecraft.util.ResourceLocation;

@JeiPlugin
public class TechnoJEIPlugin implements IModPlugin {
    private static final ResourceLocation PLUGIN_ID = new ResourceLocation("techno_quantum_armors","jei_plugin");
    @Override public ResourceLocation getPluginUid() { return PLUGIN_ID; }
    @Override public void registerCategories(IRecipeCategoryRegistration registry) {}
    @Override public void registerRecipes(IRecipeRegistration registration) {}
    @Override public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {}
}
