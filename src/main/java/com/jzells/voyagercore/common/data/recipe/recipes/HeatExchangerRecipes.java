package com.jzells.voyagercore.common.data.recipe.recipes;

import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraftforge.fluids.FluidStack;

import com.jzells.voyagercore.common.data.VoyagerRecipeTypes;
import com.jzells.voyagercore.util.VoyagerConstants;

import java.util.function.Consumer;

public class HeatExchangerRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        heatExchangerRecipes(provider);
    }

    public static void heatExchangerRecipes(Consumer<FinishedRecipe> provider) {
        heatExchangerRecipe(provider, "molten_salt_distilled_water",
                GTMaterials.Salt.getFluid(FluidStorageKeys.MOLTEN, 10),
                GTMaterials.DistilledWater.getFluid(200),
                GTMaterials.Salt.getFluid(FluidStorageKeys.LIQUID, 9),
                GTMaterials.Steam.getFluid(200 * VoyagerConstants.WATER_STEAM_CONVERSION),
                20 * 5);
    }

    private static void heatExchangerRecipe(Consumer<FinishedRecipe> provider, String recipeName,
                                            FluidStack heatFluidInput, FluidStack coolantFluidInput,
                                            FluidStack cooledFluidOutput, FluidStack heatedFluidOutput, int duration) {
        VoyagerRecipeTypes.HEAT_EXCHANGER
                .recipeBuilder(recipeName)
                .inputFluids(heatFluidInput, coolantFluidInput)
                .outputFluids(cooledFluidOutput, heatedFluidOutput)
                .duration(duration)
                .save(provider);
    }
}
