package com.jzells.voyagercore.common.data;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.sound.SoundEntry;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture;
import com.lowdragmc.lowdraglib.gui.texture.ResourceTexture;
import com.lowdragmc.lowdraglib.utils.LocalizationUtils;

import net.minecraft.client.resources.language.I18n;

import com.jzells.voyagercore.common.data.recipe.helper.HelperAssemblerRecipeLogic;
import com.jzells.voyagercore.common.machine.multiblock.electric.ElectricMultiMachines;
import com.jzells.voyagercore.util.VoyagerVoltageTierUtils;

public class VoyagerRecipeTypes {

    //
    // public static final GTRecipeType ADVANCED_CALORIE_CONVERSION1 = GTRecipeTypes
    // .register("advanced_calorie_conversion", GTRecipeTypes.MULTIBLOCK)
    // .setEUIO(IO.OUT)
    // .setMaxIOSize(4, 2, 2, 1)
    // .setProgressBar(GuiTextures.PROGRESS_BAR_RECYCLER, ProgressTexture.FillDirection.DOWN_TO_UP)
    // .setSlotOverlay(false, false, GuiTextures.ARROW_INPUT_OVERLAY)
    // .setSound(GTSoundEntries.BATH);
    public static final GTRecipeType FISH_NORMAL = voyagerRecipeType("fish_normal",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 1, 27, 0, 0,
            GuiTextures.PROGRESS_BAR_BATH, ProgressTexture.FillDirection.LEFT_TO_RIGHT, GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.BATH);

    public static final GTRecipeType SUPER_FLUID_HEATING = voyagerRecipeTypeTemperature("super_fluid_heating",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 1, 1, 1, 1,
            GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, ProgressTexture.FillDirection.LEFT_TO_RIGHT,
            GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.JET_ENGINE);

    public static final GTRecipeType SUPER_FLUID_HEATING_DUMMY = voyagerDummyRecipeTypeTemperature(
            "super_fluid_heating_fluid",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 0, 0, 1, 1,
            GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, ProgressTexture.FillDirection.LEFT_TO_RIGHT,
            GuiTextures.TURBINE_OVERLAY,
            GTSoundEntries.FURNACE);

    public static final GTRecipeType SUPER_CRITICAL_STEAM_TURBINE = voyagerRecipeType("supercritical_steam_turbine",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 0, 0, 2, 2,
            GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, ProgressTexture.FillDirection.LEFT_TO_RIGHT,
            GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.JET_ENGINE);

    public static final GTRecipeType HOMESTEAD_GARDEN = voyagerRecipeType("homestead_garden",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 1, 3, 1, 0,
            GuiTextures.PROGRESS_BAR_BATH, ProgressTexture.FillDirection.LEFT_TO_RIGHT, GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.CUT);

    public static final GTRecipeType FOREST_REGROWTH_CHAMBER = voyagerRecipeType("forest_regrowth_chamber",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 3, 9, 2, 2,
            GuiTextures.PROGRESS_BAR_EXTRACT, ProgressTexture.FillDirection.LEFT_TO_RIGHT, GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.BATH);

    public static final GTRecipeType ADVANCED_CALORIE_CONVERSION = voyagerRecipeType("advanced_calorie_conversion",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 1, 1, 0, 1,
            GuiTextures.PROGRESS_BAR_RECYCLER, ProgressTexture.FillDirection.DOWN_TO_UP, GuiTextures.DUST_OVERLAY,
            GTSoundEntries.CHEMICAL);

    public static final GTRecipeType LARGE_DEHUMIDIFIER = voyagerRecipeType("large_dehumidifier",
            GTRecipeTypes.MULTIBLOCK, IO.OUT, 1, 0, 0, 1,
            GuiTextures.PROGRESS_BAR_BATH, ProgressTexture.FillDirection.LEFT_TO_RIGHT, GuiTextures.EXTRACTOR_OVERLAY,
            GTSoundEntries.COOLING);

    public static final GTRecipeType GRANDMAS_BAKING = voyagerRecipeType("grandmas_baking",
            GTRecipeTypes.MULTIBLOCK, IO.IN, 9, 9, 0, 0,
            GuiTextures.PRIMITIVE_FURNACE_OVERLAY, ProgressTexture.FillDirection.LEFT_TO_RIGHT,
            GuiTextures.BOXED_OVERLAY,
            GTSoundEntries.FURNACE);

    public static final GTRecipeType CELESTIAL_POST_BOX = voyagerRecipeType("celestial_post_box",
            GTRecipeTypes.MULTIBLOCK, IO.IN, 9, 9, 0, 0,
            GuiTextures.PROGRESS_BAR_CANNER, ProgressTexture.FillDirection.UP_TO_DOWN, GuiTextures.BOX_OVERLAY,
            GTSoundEntries.PORTABLE_SCANNER);

    public static final GTRecipeType CHEMICAL_PLANT = GTRecipeTypes
            .register("chemical_plant", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(6, 6, 6, 6)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.VIAL_OVERLAY_1)
            .addDataInfo(tag -> {
                if (tag.contains("ebf_temp")) {
                    return "Required Temperature: " + tag.getInt("ebf_temp") + " K";
                }
                return "";
            })
            .addDataInfo(data -> {
                int temp = data.getInt("ebf_temp");
                ICoilType requiredCoil = ICoilType.getMinRequiredType(temp);

                if (requiredCoil != null && !requiredCoil.getMaterial().isNull()) {
                    return LocalizationUtils.format("gtceu.recipe.coil.tier",
                            I18n.get(requiredCoil.getMaterial().getUnlocalizedName()));
                }
                return "";
            })
            .addDataInfo(data -> {
                String specialized = (data.contains("specialized")) ? data.getString("specialized") : "none";
                return (specialized.equals("none")) ? "" :
                        "Helper Specialization: §6" + VoyagerVoltageTierUtils.helperSpecializationFromData(specialized);
            })
            .addDataInfo(tag -> {
                if (tag.contains("paramount")) {
                    return "Paramount Application Required: " +
                            VoyagerVoltageTierUtils.paramountApplicationFromData(tag.getString("paramount")) +
                            "\nParamount Level Required: " + tag.getInt("paramount_level");
                }
                return "";
            })
            .setSound(GTSoundEntries.CHEMICAL);

    public static final GTRecipeType BEAM_HEATING = GTRecipeTypes
            .register("beam_heating", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(2, 1, 1, 1)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARC_FURNACE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(false, false, GuiTextures.LENS_OVERLAY)
            .setSound(GTSoundEntries.ARC)
            .addDataInfo(tag -> {
                if (tag.contains("beam_concentration")) {
                    return "Beam Concentration: " + (tag.getFloat("beam_concentration") * 100) + "%%";
                }
                return "";
            });

    public static final GTRecipeType PULVERIZING = GTRecipeTypes
            .register("pulverizing", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(1, 6, 1, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_MACERATE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.CRUSHED_ORE_OVERLAY)
            .addDataInfo(tag -> {
                if (tag.contains("crushing_wheel_tier")) {
                    return "Crushing Wheel Tier: " + GTValues.ALL_TIERS[tag.getInt("crushing_wheel_tier")];
                }
                return "";
            })
            .setSound(GTSoundEntries.MACERATOR);

    public static final GTRecipeType PLANET_EXTRACTING = GTRecipeTypes
            .register("planet_extracting", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(1, 6, 1, 6)
            .setProgressBar(GuiTextures.PROGRESS_BAR_EXTRACT, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.CRUSHED_ORE_OVERLAY)

            .setSound(GTSoundEntries.JET_ENGINE);

    public static final GTRecipeType COILTRONICS_ASSEMBLY = GTRecipeTypes
            .register("coiltronics_assembly", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(5, 1, 0, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ASSEMBLY_LINE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.BOX_OVERLAY)

            .setSound(GTSoundEntries.ASSEMBLER);

    public static final GTRecipeType HELPER_FACTORY = GTRecipeTypes
            .register("helper_factory", GTRecipeTypes.ELECTRIC)
            .setEUIO(IO.IN)
            .setMaxIOSize(9, 1, 1, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ASSEMBLY_LINE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.BOX_OVERLAY)

            .setSound(GTSoundEntries.ASSEMBLER);

    public static final GTRecipeType HELPER_ASSEMBLY = GTRecipeTypes
            .register("helper_assembly", GTRecipeTypes.ELECTRIC)
            .setEUIO(IO.IN)
            .setMaxIOSize(3, 1, 0, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_BENDING, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSound(GTSoundEntries.ASSEMBLER)
            .addCustomRecipeLogic(new HelperAssemblerRecipeLogic());

    public static final GTRecipeType HELPER_ASSEMBLY_JEI = GTRecipeTypes
            .register("helper_assembly_jei", GTRecipeTypes.DUMMY)
            .setEUIO(IO.IN)
            .setMaxIOSize(2, 1, 0, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_BENDING, ProgressTexture.FillDirection.LEFT_TO_RIGHT);

    public static final GTRecipeType SMD_ASSEMBLY = voyagerRecipeType("smd_assembly", GTRecipeTypes.MULTIBLOCK, IO.IN,
            6, 1, 1, 0,
            GuiTextures.PROGRESS_BAR_BENDING, ProgressTexture.FillDirection.LEFT_TO_RIGHT, GuiTextures.BOX_OVERLAY,
            GTSoundEntries.ASSEMBLER);

    public static final GTRecipeType OVEN = GTRecipeTypes
            .register("oven", GTRecipeTypes.MULTIBLOCK)
            .setEUIO(IO.IN)
            .setMaxIOSize(9, 9, 0, 0)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARC_FURNACE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSlotOverlay(true, false, GuiTextures.BOX_OVERLAY)
            .setMaxTooltips(5)
            .addDataInfo(tag -> {
                if (tag.contains("paramount")) {
                    return "Paramount Application Required: \n" +
                            VoyagerVoltageTierUtils.paramountApplicationFromData(tag.getString("paramount")) +
                            "\nParamount Level Required: " + tag.getInt("paramount_level");
                }
                return "";
            })
            .setSound(GTSoundEntries.ASSEMBLER);

    public static final GTRecipeType SOLAR_TOWER = GTRecipeTypes
            .register("solar_tower", GTRecipeTypes.MULTIBLOCK)
            .setMaxIOSize(0, 0, 1, 1)
            .setProgressBar(GuiTextures.PROGRESS_BAR_BOILER_HEAT, ProgressTexture.FillDirection.DOWN_TO_UP)
            .addDataInfo(tag -> {
                if (tag.contains("reflector")) {
                    return "Minimum Reflectors: " + tag.getInt("reflector");
                }
                return "";
            })
            .setSound(GTSoundEntries.BOILER);

    public static final GTRecipeType HEAT_EXCHANGER = GTRecipeTypes
            .register("heat_exchanger", GTRecipeTypes.MULTIBLOCK)
            .setMaxIOSize(0, 0, 2, 2)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSound(GTSoundEntries.BOILER);

    public static void init() {}

    public static GTRecipeType voyagerRecipeType(String id, String type, IO io, int maxInputs, int maxOutputs,
                                                 int fluidInputs, int fluidOutputs, ResourceTexture pBar,
                                                 ProgressTexture.FillDirection fillDir,
                                                 ResourceTexture guiOutputOverlay, SoundEntry sound) {
        return GTRecipeTypes
                .register(id, type)
                .setEUIO(io)
                .setMaxIOSize(maxInputs, maxOutputs, fluidInputs, fluidOutputs)
                .setProgressBar(pBar, fillDir)
                .setSlotOverlay(true, false, guiOutputOverlay)
                .setMaxTooltips(5)
                .addDataInfo(tag -> {
                    if (tag.contains("paramount")) {
                        return "Paramount Application Required: \n" +
                                VoyagerVoltageTierUtils.paramountApplicationFromData(tag.getString("paramount")) +
                                "\nParamount Level Required: " + tag.getInt("paramount_level");
                    }
                    return "";
                })
                .addDataInfo(data -> {
                    String specialized = (data.contains("specialized")) ? data.getString("specialized") : "none";
                    return (specialized.equals("none")) ? "" :
                            "Helper Specialization: §6" +
                                    VoyagerVoltageTierUtils.helperSpecializationFromData(specialized);
                })
                .setSound(sound);
    }

    public static GTRecipeType voyagerRecipeTypeTemperature(String id, String type, IO io, int maxInputs,
                                                            int maxOutputs,
                                                            int fluidInputs, int fluidOutputs, ResourceTexture pBar,
                                                            ProgressTexture.FillDirection fillDir,
                                                            ResourceTexture guiOutputOverlay, SoundEntry sound) {
        return GTRecipeTypes
                .register(id, type)
                .setEUIO(io)
                .setMaxIOSize(maxInputs, maxOutputs, fluidInputs, fluidOutputs)
                .setProgressBar(pBar, fillDir)
                .setSlotOverlay(true, false, guiOutputOverlay)
                .setMaxTooltips(5)
                .addDataInfo(tag -> {
                    if (tag.contains("temperature")) {
                        return "Temperature Required: \n" + tag.getInt("temperature");
                    }
                    return "";
                })
                .setSound(sound);
    }

    public static GTRecipeType voyagerDummyRecipeTypeTemperature(String id, String type, IO io, int maxInputs,
                                                                 int maxOutputs,
                                                                 int fluidInputs, int fluidOutputs,
                                                                 ResourceTexture pBar,
                                                                 ProgressTexture.FillDirection fillDir,
                                                                 ResourceTexture guiOutputOverlay, SoundEntry sound) {
        return GTRecipeTypes
                .register(id, type)
                .setEUIO(io)
                .setMaxIOSize(maxInputs, maxOutputs, fluidInputs, fluidOutputs)
                .setProgressBar(pBar, fillDir)
                .setSlotOverlay(true, true, guiOutputOverlay)
                .setMaxTooltips(3)
                .addDataInfo(tag -> {
                    if (tag.contains("temperature")) {
                        return "Temperature Maximum: \n" + tag.getInt("temperature");
                    }
                    return "";
                })
                .setIconSupplier(() -> ElectricMultiMachines.SUPERHEATED_BOILER.asStack())
                .setSound(sound);
    }

    public static GTRecipeType voyagerRecipeType(String id, String type, IO io, int maxInputs, int maxOutputs,
                                                 int fluidInputs, int fluidOutputs, ResourceTexture pBar,
                                                 ProgressTexture.FillDirection fillDir,
                                                 ResourceTexture guiOutputOverlay, SoundEntry sound,
                                                 GTRecipeType.ICustomRecipeLogic customRecipeLogic) {
        return GTRecipeTypes
                .register(id, type)
                .setEUIO(io)
                .setMaxIOSize(maxInputs, maxOutputs, fluidInputs, fluidOutputs)
                .setProgressBar(pBar, fillDir)
                .setSlotOverlay(true, false, guiOutputOverlay)
                .setMaxTooltips(5)
                .addCustomRecipeLogic(customRecipeLogic)
                .addDataInfo(tag -> {
                    if (tag.contains("paramount")) {
                        return "Paramount Application Required: \n" +
                                VoyagerVoltageTierUtils.paramountApplicationFromData(tag.getString("paramount")) +
                                "\nParamount Level Required: " + tag.getInt("paramount_level");
                    }
                    return "";
                })
                .addDataInfo(data -> {
                    String specialized = (data.contains("specialized")) ? data.getString("specialized") : "none";
                    return (specialized.equals("none")) ? "" :
                            "Helper Specialization: §6" +
                                    VoyagerVoltageTierUtils.helperSpecializationFromData(specialized);
                })
                .setSound(sound);
    }
}
