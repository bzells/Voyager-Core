package com.jzells.voyagercore.common.machine.multiblock.generator.electric;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.ITurbineMachine;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.TickableSubscription;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IRotorHolderMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.recipe.modifier.ModifierFunction;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;

import com.jzells.voyagercore.common.data.VoyagerMaterials;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class SuperCriticalSteamTurbineMachine extends WorkableElectricMultiblockMachine
                                              implements ITurbineMachine, ITieredMachine {

    public SuperCriticalSteamTurbineMachine(IMachineBlockEntity holder, Object... args) {
        super(holder, args);
    }

    private static final String SEMI_BOOSTED_TAG = "semi_boosted";
    private static final String BOOSTED_TAG = "boosted_time";

    private boolean semi_boosted = false;
    private boolean boosted = false;

    private int dt = 0;

    private TickableSubscription turbineTickSub;

    @Override
    public void saveCustomPersistedData(@NotNull CompoundTag tag, boolean forDrop) {
        super.saveCustomPersistedData(tag, forDrop);
        tag.putBoolean(SEMI_BOOSTED_TAG, semi_boosted);
        tag.putBoolean(BOOSTED_TAG, boosted);
    }

    @Override
    public void loadCustomPersistedData(@NotNull CompoundTag tag) {
        super.loadCustomPersistedData(tag);
        semi_boosted = tag.getBoolean(SEMI_BOOSTED_TAG);
        boosted = tag.getBoolean(BOOSTED_TAG);
    }

    public static ModifierFunction recipeModifier(@NotNull MetaMachine machine, @NotNull GTRecipe recipe) {
        if (!(machine instanceof SuperCriticalSteamTurbineMachine superCriticalSteamTurbineMachine))
            return ModifierFunction.cancel(Component.literal("Incorrect Multi Type"));

        if (!superCriticalSteamTurbineMachine.hasRotor())
            return ModifierFunction.cancel(Component.literal("No Rotor Installed"));
        // readable i think
        float multiplier = superCriticalSteamTurbineMachine.getRotorHolder().getHolderPowerMultiplier() *
                ((float) superCriticalSteamTurbineMachine.getRotorSpeed() /
                        (float) superCriticalSteamTurbineMachine.getMaxRotorHolderSpeed());
        double rotor_power_mult = superCriticalSteamTurbineMachine.getRotorHolder().getRotorPower() * .01;
        return ModifierFunction.builder()
                .durationMultiplier(
                        ((float) superCriticalSteamTurbineMachine.getTotalEfficiency() * 0.01))
                .eutMultiplier(
                        multiplier * rotor_power_mult * superCriticalSteamTurbineMachine.boostEUtMultiplier())
                .build();
    }

    private float boostEUtMultiplier() {
        if (boosted) return 1.3f;
        if (semi_boosted) return 1.1f;
        return 1f;
    }

    private void tick() // can this be private...? boutta find out!
    {
        if (dt == 0) {
            if (RecipeHelper.matchRecipe(this, hsLubricantRecipe()).isSuccess()) {
                consumeRecipe(hsLubricantRecipe());
                boosted = true;
            } else if (RecipeHelper.matchRecipe(this, lubricantRecipe()).isSuccess()) {
                consumeRecipe(lubricantRecipe());
                semi_boosted = true;
            } else {
                boosted = false;
                semi_boosted = false;
            }
        }
        dt++;
        dt %= 20;
    }

    private GTRecipe lubricantRecipe() {
        return GTRecipeBuilder.ofRaw().inputFluids(GTMaterials.Lubricant.getFluid(300)).buildRawRecipe();
    }

    private GTRecipe hsLubricantRecipe() {
        return GTRecipeBuilder.ofRaw().inputFluids(VoyagerMaterials.HIGH_STRESS_LUBRICANT.getFluid(100))
                .buildRawRecipe();
    }

    private void consumeRecipe(GTRecipe recipe) // this should be in a util file, but idgaf
    {
        RecipeHelper.handleRecipeIO(this, recipe, IO.IN, Collections.emptyMap());
    }

    @Override
    public void addDisplayText(List<Component> textList) {
        super.addDisplayText(textList);
        textList.add(Component
                .literal("Rotor Speed: %" + (float) this.getRotorSpeed() / (float) this.getMaxRotorHolderSpeed()));
        textList.add(Component.literal("Current EUt: " + this.getCurrentProduction()));
    }

    @Override
    public int getTier() {
        return GTValues.IV;
    }

    @Override
    public boolean hasRotor() {
        return this.getRotorHolder().hasRotor();
    }

    @Override
    public int getRotorSpeed() {
        return hasRotor() ? getRotorHolder().getRotorSpeed() : 0;
    }

    @Override
    public int getMaxRotorHolderSpeed() {
        return hasRotor() ? getRotorHolder().getMaxRotorHolderSpeed() : 0;
    }

    @Override
    public int getTotalEfficiency() {
        return hasRotor() ? getRotorHolder().getTotalEfficiency() : 0;
    }

    @Override
    public long getCurrentProduction() {
        return isActive() && recipeLogic.getLastRecipe() != null ?
                recipeLogic.getLastRecipe().getOutputEUt().voltage() : 0;
    }

    @Override
    public int getRotorDurabilityPercent() {
        return hasRotor() ? getRotorHolder().getRotorDurabilityPercent() : 0;
    }

    private IRotorHolderMachine getRotorHolder() {
        for (IMultiPart part : getParts()) {
            if (part instanceof IRotorHolderMachine rotorHolder) {
                return rotorHolder;
            }
        }
        return null;
    }

    @Override
    public void onLoad() {
        super.onLoad();

        if (!isRemote()) turbineTickSub = subscribeServerTick(this::tick);
    }

    @Override
    public void onUnload() {
        super.onUnload();
        if (turbineTickSub != null) {
            turbineTickSub.unsubscribe();
            turbineTickSub = null;
        }
    }
}
