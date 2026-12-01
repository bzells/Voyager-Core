package com.jzells.voyagercore.common.data.recipe.recipes;

import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

public class VoyagerRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        ChemicalPlantRecipes.init(provider);
        PulverizerRecipes.init(provider);
        HelperSpecialRecipes.init(provider);
        DummyRecipes.init(provider);
        FishingPortRecipes.init(provider);
        ForestRegrowthChamberRecipes.init(provider);
        SolarTowerRecipes.init(provider);
        HeatExchangerRecipes.init(provider);
    }
}
