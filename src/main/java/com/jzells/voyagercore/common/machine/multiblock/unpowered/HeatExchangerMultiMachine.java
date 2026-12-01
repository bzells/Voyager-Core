package com.jzells.voyagercore.common.machine.multiblock.unpowered;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IDisplayUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.modifier.ModifierFunction;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;

import com.jzells.voyagercore.common.machine.multiblock.part.VoyagerPartAbilities;
import com.jzells.voyagercore.util.VoyagerVoltageTierUtils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HeatExchangerMultiMachine extends WorkableMultiblockMachine implements IDisplayUIMachine {

    private boolean counterflow;
    private int pipeTier = GTValues.ULV;

    // TODO: fix this so that the fluids come out the same pipe, probably needs custom recipe logic
    public HeatExchangerMultiMachine(IMachineBlockEntity holder) {
        super(holder);
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        this.counterflow = counterflowCheck();
        this.pipeTier = 1 + VoyagerVoltageTierUtils.getPipeCasingTier(
                getMultiblockState().getMatchContext().get(VoyagerPartAbilities.PIPE_CASING.getName()));
    }

    public static Comparator<IMultiPart> partSort(MultiblockControllerMachine mc) {
        return Comparator.comparing(p -> p.self().getPos(),
                RelativeDirection.UP.getSorter(mc.getFrontFacing(), mc.getUpwardsFacing(), mc.isFlipped()));
    }

    public static ModifierFunction recipeModifier(MetaMachine machine, GTRecipe recipe) {
        if (!(machine instanceof HeatExchangerMultiMachine heatEx)) {
            return RecipeModifier.nullWrongType(HeatExchangerMultiMachine.class, machine);
        }
        float durationDivisor = heatEx.pipeTier;
        if (heatEx.counterflow) durationDivisor *= 2;
        return ModifierFunction.builder().durationMultiplier(1 / durationDivisor).build();
    }

    public boolean counterflowCheck() {
        Map<FluidHatchPartMachine, IO> fluidHatchMap = new HashMap<>();
        for (var part : this.getParts()) {
            if (part instanceof FluidHatchPartMachine fpart) {
                fluidHatchMap.put(fpart, fpart.tank.handlerIO);
            }
        }
        List<FluidHatchPartMachine> keys = List.copyOf(fluidHatchMap.keySet());
        FluidHatchPartMachine first = keys.get(0);
        IO firstIO = fluidHatchMap.get(first);
        BlockPos pos1 = first.getPos();
        for (int i = 1; i < fluidHatchMap.size(); i++) {
            FluidHatchPartMachine second = keys.get(i);
            IO secondIO = fluidHatchMap.get(second);
            BlockPos pos2 = second.getPos();
            if (!firstIO.equals(secondIO)) {
                BlockPos vec = pos1.subtract(pos2);
                BlockPos cross = vec.cross(this.getFrontFacing().getNormal());
                if (cross.equals(Vec3i.ZERO)) return true;
            }
        }
        return false;
    }

    @Override
    public void addDisplayText(List<Component> textList) {
        IDisplayUIMachine.super.addDisplayText(textList);
        if (counterflow) {
            textList.add(Component.literal("Counterflow enabled"));
        }
        // textList.add(Component.literal("Blocks %s".formatted(String.join(" |
        // ",getParts().stream().map(p->p.self().getPos().toShortString()).toList()))));
        // textList.add(Component.literal("IO Map: %s".formatted(String.join(" | ",getParts().stream().map(p-> {
        // if (p instanceof FluidHatchPartMachine h) {
        // return h.tank.handlerIO.name();
        // } else return "NULL";
        // }).toList()))));
    }
}
