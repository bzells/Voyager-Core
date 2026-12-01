package com.jzells.voyagercore.common.machine.multiblock.electric;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.TickableSubscription;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.recipe.content.ContentModifier;
import com.gregtechceu.gtceu.api.recipe.modifier.ModifierFunction;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;

import com.jzells.voyagercore.common.data.VoyagerMaterials;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SteamFusionMachine extends WorkableElectricMultiblockMachine {

    public SteamFusionMachine(IMachineBlockEntity holder, Object... args) {
        super(holder, args);
    }

    private TickableSubscription tickSubscription;
    int temperature = 200;
    int dt = 0;
    int boosted_runtime;
    boolean isBoosted = false;
    private final String TAG = "STEAM_FUSION_TAG";
    private final String RUNTIME_TAG = "RUNTIME_TAG";

    @Override
    public boolean onWorking() {
        return super.onWorking();
    }

    public static ModifierFunction recipeModifier(@NotNull MetaMachine machine, @NotNull GTRecipe recipe) {
        if (!(machine instanceof SteamFusionMachine steamFusionMachine)) {
            return RecipeModifier.nullWrongType(SteamFusionMachine.class, machine);
        }

        if (!(recipe.data.contains("temperature")))
            return ModifierFunction.cancel(Component.literal("Not a valid recipe"));
        int recipe_temp = recipe.data.getInt("temperature");

        if (steamFusionMachine.temperature < recipe_temp) {
            return ModifierFunction.cancel(Component.literal("Temperature is too low!"));
        } else {
            if (steamFusionMachine.isTemperatureInBoostBounds(steamFusionMachine.temperature, recipe_temp)) {
                steamFusionMachine.boosted_runtime++;
                System.out.println(steamFusionMachine.boosted_runtime);
            } else {
                steamFusionMachine.boosted_runtime = 0;
            }
            return ModifierFunction.builder()
                    .outputModifier(ContentModifier.multiplier(steamFusionMachine.getOutputMultiplier())).build();
        }
    }

    private boolean isTemperatureInBoostBounds(int temp, int target) {
        int lowerBound = (int) (0.97f * target);
        int upperBound = (int) (1.03f * target);



        return (temp > lowerBound) && (temp < upperBound);
    }

    private float getOutputMultiplier() {
        if (isBoosted) return 2f;
        return 1f;
    }

    private void doHeatWork() {
        double rate = 0.25;
        if (RecipeHelper.matchRecipe(this, getHeatingSaltRecipe()).isSuccess()) {
            consumeFluid(getHeatingSaltRecipe());
            outputFluid(matchHeatingFluidToOutput(getHeatingSaltRecipe()));
            temperature = Math.min(650, temperature + (int) (rate * Math.exp(-temperature / 650.0)));
        }
        else if (RecipeHelper.matchRecipe(this, getPyrotheumSaltRecipe()).isSuccess()) {
            consumeFluid(getPyrotheumSaltRecipe());
            outputFluid(matchHeatingFluidToOutput(getPyrotheumSaltRecipe()));
            temperature = Math.min(2000, temperature + (int) (rate * Math.exp(-temperature / 2000.0)));
        }
        else if (RecipeHelper.matchRecipe(this, getMaxSaltRecipe()).isSuccess()) {
            consumeFluid(getMaxSaltRecipe());
            outputFluid(matchHeatingFluidToOutput(getMaxSaltRecipe()));
            temperature = Math.min(8000, temperature + (int) (rate * Math.exp(-temperature / 8000.0)));
        }
        temperature = Math.max(temperature - 1, 200);
    }

    @Nullable
    private GTRecipe matchHeatingFluidToOutput(GTRecipe heating_fluid_recipe)
    {
        if(heating_fluid_recipe.equals(getHeatingSaltRecipe())) return GTRecipeBuilder.ofRaw().outputFluids(VoyagerMaterials.Liquid_Heating_Salt.getFluid(20)).buildRawRecipe();
        if(heating_fluid_recipe.equals(getPyrotheumSaltRecipe())) return GTRecipeBuilder.ofRaw().outputFluids(VoyagerMaterials.Pyrotheum_Salt.getFluid(15)).buildRawRecipe();
        if(heating_fluid_recipe.equals(getMaxSaltRecipe())) return GTRecipeBuilder.ofRaw().outputFluids(VoyagerMaterials.Liquid_Max_Heating_Salt.getFluid(18)).buildRawRecipe();
        else
        {
            return null;
        }
    }

    private void consumeFluid(GTRecipe recipe) {
        RecipeHelper.handleRecipeIO(this, recipe, IO.IN, this.recipeLogic.getChanceCaches());
    }
    private void outputFluid(GTRecipe recipe)
    {
        RecipeHelper.handleRecipeIO(this, recipe, IO.OUT, this.recipeLogic.getChanceCaches());
    }

    private void tick() {
        if (dt == 0) {

            doHeatWork();
            if (boosted_runtime >= 10) {
                isBoosted = true;
                boosted_runtime = 20 * 60 * 60 + 1; // so i dont deal with integer overflow
            } else isBoosted = false;
        }
        dt++;
        dt %= 20;
    }

    @Override
    public void addDisplayText(List<Component> textList) {
        textList.add(Component.literal("Temperature: " + temperature));
        textList.add(Component.literal("Boosted: " + isBoosted));
        super.addDisplayText(textList);
    }

    private GTRecipe getHeatingSaltRecipe() {
        return GTRecipeBuilder.ofRaw().inputFluids(
                VoyagerMaterials.Liquid_Heating_Salt_Heated.getFluid(20)).buildRawRecipe();
    }

    private GTRecipe getPyrotheumSaltRecipe() {
        return GTRecipeBuilder.ofRaw().inputFluids(
                VoyagerMaterials.Liquid_Pyrotheum_Salt_Heated.getFluid(20)).buildRawRecipe();
    }

    private GTRecipe getMaxSaltRecipe() {
        return GTRecipeBuilder.ofRaw().inputFluids(
                VoyagerMaterials.Liquid_Max_Heating_Salt_Heated.getFluid(20)).buildRawRecipe();
    }

    @Override
    public void saveCustomPersistedData(@NotNull CompoundTag tag, boolean forDrop) {
        super.saveCustomPersistedData(tag, forDrop);

        tag.putInt(TAG, temperature);
        tag.putInt(RUNTIME_TAG, boosted_runtime);
    }

    @Override
    public void loadCustomPersistedData(@NotNull CompoundTag tag) {
        super.loadCustomPersistedData(tag);
        if (tag.contains(TAG)) temperature = tag.getInt(TAG);
        if (tag.contains(RUNTIME_TAG)) boosted_runtime = tag.getInt(RUNTIME_TAG);
    }

    @Override
    public void onLoad() {
        super.onLoad();
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        if (!isRemote()) tickSubscription = subscribeServerTick(this::tick);
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        if (!isRemote() && tickSubscription != null) {
            tickSubscription.unsubscribe();
            tickSubscription = null;
        }
    }
}
