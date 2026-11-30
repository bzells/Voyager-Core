package com.jzells.voyagercore.common.data.recipe.recipes;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import com.gregtechceu.gtceu.utils.GTUtil;
import com.jzells.voyagercore.common.data.VoyagerMaterials;
import com.jzells.voyagercore.common.machine.multiblock.electric.ElectricMultiMachines;
import net.minecraft.data.recipes.FinishedRecipe;

import com.jzells.voyagercore.common.data.VoyagerRecipeTypes;

import java.util.function.Consumer;

public class ChemicalPlantRecipes {

    public static final void init(Consumer<FinishedRecipe> provider) {
        chemPlantRecipes(provider);
    }

    public static void chemPlantRecipes(Consumer<FinishedRecipe> provider) {
        VoyagerRecipeTypes.CHEMICAL_PLANT.recipeBuilder("nitrobenzene")
                .inputFluids(GTMaterials.Benzene.getFluid(5000), GTMaterials.NitrationMixture.getFluid(2000),
                        GTMaterials.DistilledWater.getFluid(2000))
                .outputFluids(GTMaterials.Nitrobenzene.getFluid(8000), GTMaterials.DilutedSulfuricAcid.getFluid(1000))
                .EUt(480)
                .addData("specialized", "chemist")
                .duration(8 * 20)
                .blastFurnaceTemp(3600)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING.recipeBuilder("steam")
                .perTick(true)
                .inputFluids(GTMaterials.Water.getFluid(8000))
                .outputFluids(GTMaterials.Steam.getFluid(64000))
                .EUt(480)
                .addData("temperature", 400)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING.recipeBuilder("steam_distilled")
                .perTick(true)
                .inputFluids(GTMaterials.DistilledWater.getFluid(6000))
                .outputFluids(GTMaterials.Steam.getFluid(92000))
                .EUt(400)
                .addData("temperature", 373)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING.recipeBuilder("super_heated_steam")
                .perTick(true)
                .inputFluids(GTMaterials.Steam.getFluid(30200))
                .outputFluids(VoyagerMaterials.Super_Heated_Steam.getFluid(92000))
                .EUt(GTValues.VA[GTValues.IV])
                .addData("temperature", 1477)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING.recipeBuilder("super_critical_steam")
                .perTick(true)
                .inputFluids(VoyagerMaterials.Super_Heated_Steam.getFluid(30200))
                .outputFluids(VoyagerMaterials.Super_Critical_Steam.getFluid(92000))
                .EUt(GTValues.VA[GTValues.LuV])
                .addData("temperature", 1744)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING.recipeBuilder("super_heated_critical_steam")
                .perTick(true)
                .inputFluids(VoyagerMaterials.Super_Heated_Steam.getFluid(30200))
                .outputFluids(VoyagerMaterials.Super_Critical_Steam.getFluid(92000))
                .EUt(GTValues.VA[GTValues.LuV])
                .addData("temperature", 1744)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING_DUMMY.recipeBuilder("heating_salt")
                .inputFluids(VoyagerMaterials.Liquid_Heating_Salt_Heated.getFluid(20))
                .outputFluids(VoyagerMaterials.Liquid_Heating_Salt.getFluid(20))
                .EUt(0)
                .addData("temperature", 650)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING_DUMMY.recipeBuilder("pyrotheum_heating_salt")
                .inputFluids(VoyagerMaterials.Liquid_Pyrotheum_Salt_Heated.getFluid(20))
                .outputFluids(VoyagerMaterials.Pyrotheum_Salt.getFluid(15))
                .EUt(0)
                .addData("temperature", 2000)
                .duration(20)
                .save(provider);

        VoyagerRecipeTypes.SUPER_FLUID_HEATING_DUMMY.recipeBuilder("max_heating_salt")
                .inputFluids(VoyagerMaterials.Liquid_Max_Heating_Salt_Heated.getFluid(20))
                .outputFluids(VoyagerMaterials.Liquid_Max_Heating_Salt.getFluid(18))
                .EUt(0)
                .addData("temperature", 8000)
                .duration(20)
                .save(provider);

    }
}
