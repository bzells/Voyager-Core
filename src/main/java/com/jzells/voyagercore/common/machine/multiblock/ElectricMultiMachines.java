package com.jzells.voyagercore.common.machine.multiblock;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.api.recipe.OverclockingLogic;
import com.gregtechceu.gtceu.common.data.*;
import com.gregtechceu.gtceu.common.machine.multiblock.electric.FusionReactorMachine;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;

import com.jzells.voyagercore.VoyagerCore;
import com.jzells.voyagercore.client.renderer.VoyagerRenderHelper;
import com.jzells.voyagercore.common.data.VoyagerCoreRecipeModifiers;
import com.jzells.voyagercore.common.data.VoyagerMaterials;
import com.jzells.voyagercore.common.data.VoyagerRecipeTypes;
import com.jzells.voyagercore.common.machine.multiblock.electric.*;
import com.jzells.voyagercore.common.machine.multiblock.part.VoyagerPartAbilities;
import com.jzells.voyagercore.util.VoyagerPredicates;

import java.util.Objects;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.pattern.Predicates.any;
import static com.gregtechceu.gtceu.api.pattern.Predicates.blocks;
import static com.gregtechceu.gtceu.common.data.GCYMBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeModifiers.BATCH_MODE;
import static com.gregtechceu.gtceu.common.data.GTRecipeModifiers.PARALLEL_HATCH;
import static com.gregtechceu.gtceu.common.data.machines.GTMachineUtils.registerTieredMultis;
import static com.gregtechceu.gtceu.common.data.models.GTMachineModels.createWorkableCasingMachineModel;
import static com.gregtechceu.gtceu.utils.FormattingUtil.toRomanNumeral;
import static com.jzells.voyagercore.VoyagerCore.VOYAGERCORE_REGISTRATE;
import static com.jzells.voyagercore.common.data.VoyagerBlocks.*;

@SuppressWarnings("removal")

public class ElectricMultiMachines {

    // Multiblocks
    public static final MultiblockMachineDefinition MAGMATIC_FOUNDRY = VOYAGERCORE_REGISTRATE
            .multiblock("magmatic_foundry",
                    (holder) -> new FluidCoilMulti(holder, VoyagerMaterials.Pyrotheum.getFluid(10)))
            .rotationState(RotationState.ALL)
            .recipeType(GTRecipeTypes.BLAST_RECIPES)
            .recipeModifiers(FluidCoilMulti::recipeModifier, VoyagerCoreRecipeModifiers.HEAT_BOOSTING,
                    GTRecipeModifiers::ebfOverclock, VoyagerCoreRecipeModifiers.MAGMATIC_MODIFIER,
                    VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_FOUNDRY)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaa", "cdddc", "cdddc", "efefe", "cdddc", "cdddc", "aaaaa")
                    .aisle("aaaaa", "dgggd", "dhhhd", "fhhhf", "dhhhd", "dgggd", "aaaaa")
                    .aisle("aaaaa", "dgdgd", "dhdhd", "ehdhe", "dhdhd", "dgdgd", "aaaaa")
                    .aisle("aaaaa", "dgggd", "dhhhd", "fhhhf", "dhhhd", "dgggd", "aaaaa")
                    .aisle("aa@aa", "cdddc", "cdddc", "efefe", "cdddc", "cdddc", "aaaaa")

                    .where("a",
                            Predicates.blocks(CASING_FOUNDRY.get())
                                    .setMinGlobalLimited(35)
                                    .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                                    .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1))
                                    .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1,
                                            1)))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("c",
                            Predicates.blocks(GTMaterialBlocks.MATERIAL_BLOCKS
                                    .get(TagPrefix.frameGt, GTMaterials.Tungsten).get()))
                    .where("d", any())
                    .where("e", Predicates.blocks(GTBlocks.FIREBOX_STEEL.get()))
                    .where("f", Predicates.blocks(GCYMBlocks.CASING_HIGH_TEMPERATURE_SMELTING.get()))
                    .where("g", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("h", Predicates.heatingCoils())
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/foundry_casing"),
                    VoyagerCore.id("block/multiblock/magmatic_foundry"))
            .register();

    public static final MultiblockMachineDefinition EVERFROST_CHILLER = VOYAGERCORE_REGISTRATE
            .multiblock("everfrost_chiller",
                    (holder) -> new FluidBasicMulti(holder, VoyagerMaterials.Cryotheum.getFluid(10)))
            .rotationState(RotationState.ALL)
            .recipeType(GTRecipeTypes.VACUUM_RECIPES)
            .recipeModifiers(FluidBasicMulti::recipeModifier, VoyagerCoreRecipeModifiers.BASIC_BOOSTING,
                    GTRecipeModifiers.OC_NON_PERFECT, VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_FROST_CONDUCTING)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaa", "bcccb", "bcccb", "deded", "bcccb", "bcccb", "aaaaa")
                    .aisle("aaaaa", "cfffc", "cgggc", "eggge", "cgggc", "cfffc", "aaaaa")
                    .aisle("aaaaa", "cfifc", "cgigc", "dgigd", "cgigc", "cfcfc", "aaaaa")
                    .aisle("aaaaa", "cfffc", "cgggc", "eggge", "cgggc", "cfffc", "aaaaa")
                    .aisle("aa@aa", "bcccb", "bcccb", "deded", "bcccb", "bcccb", "aaaaa")
                    .where("a", Predicates.blocks(CASING_FROST_CONDUCTING.get()).setMinGlobalLimited(35)
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1))
                            .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1, 1)))
                    .where("b", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Tungsten)).get()))
                    .where("c", any())
                    .where("d", Predicates.blocks(GTBlocks.FIREBOX_STEEL.get()))
                    .where("e", Predicates.blocks(GCYMBlocks.CASING_HIGH_TEMPERATURE_SMELTING.get()))
                    .where("f", Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                    .where("g", Predicates.blocks(CASING_ALUMINIUM_FROSTPROOF.get()))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("i", Predicates.blocks(CASING_TUNGSTENSTEEL_PIPE.get()))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/frost_conducting_casing"),
                    VoyagerCore.id("block/multiblock/everfrost_chiller"))
            .register();

    public static final MultiblockMachineDefinition CHEMICAL_PLANT = VOYAGERCORE_REGISTRATE
            .multiblock("chemical_plant",
                    ChemicalPlantMachine::new)
            .rotationState(RotationState.ALL)
            .recipeTypes(GTRecipeTypes.CHEMICAL_RECIPES, GTRecipeTypes.LARGE_CHEMICAL_RECIPES,
                    VoyagerRecipeTypes.CHEMICAL_PLANT)
            .recipeModifiers(VoyagerCoreRecipeModifiers.HEAT_BOOSTING,
                    GTRecipeModifiers.OC_PERFECT, ChemicalPlantMachine::recipeModifier,
                    VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_CHEM_PLANT)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaa", "cdddc", "cdddc", "cdddc", "aaaaa")
                    .aisle("aaaaa", "deeed", "dfffd", "deeed", "aaaaa")
                    .aisle("aaaaa", "deded", "dfdfd", "deded", "aaaaa")
                    .aisle("aaaaa", "deeed", "dfffd", "deeed", "aaaaa")
                    .aisle("aa@aa", "cdddc", "cdddc", "cdddc", "aaaaa")

                    .where("a",
                            Predicates.blocks(CASING_CHEM_PLANT.get())
                                    .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                                    .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1))
                                    .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER)))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("c", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Tungsten)).get()))
                    .where("d", any())
                    .where("e", Predicates.blocks(CASING_TUNGSTENSTEEL_PIPE.get()))
                    .where("f", Predicates.heatingCoils())
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/chemical_plant_casing"),
                    VoyagerCore.id("block/multiblock/magmatic_foundry"))
            .register();

    // public static final MultiblockMachineDefinition SUPER_DONUT_1 = VOYAGERCORE_REGISTRATE
    // .multiblock("super_donut_1",
    // (holder) -> new FusionReactorMachine(holder, 1))
    // .langValue("Supermassive Fusion Array Mk I (Super Donut)")
    // .rotationState(RotationState.ALL)
    // .recipeTypes(GTRecipeTypes.FUSION_RECIPES)
    // .recipeModifiers(VoyagerCoreRecipeModifiers.ADVANCED_BOOSTING,
    // FusionReactorMachine::recipeModifier, BATCH_MODE)
    // .appearanceBlock(FUSION_CASING)
    //// Wtf spotless 😂
    // .pattern(def -> FactoryBlockPattern.start()
    //
    //
    // .where("a", Predicates.any())
    // .where("b", Predicates.blocks(FUSION_CASING.get()))
    // .where("d", Predicates.blocks(FUSION_GLASS.get()))
    // .where("e", Predicates.blocks(SUPERCONDUCTING_COIL.get()))
    // .where("f", Predicates.abilities(PartAbility.INPUT_ENERGY))
    // .where("g", Predicates.abilities(PartAbility.IMPORT_FLUIDS))
    // .where("h", Predicates.abilities(PartAbility.EXPORT_FLUIDS))
    // .where("@", Predicates.controller(Predicates.blocks(def.get())))
    // .build())
    // .hasBER(true)
    // .workableCasingModel(GTCEu.id("block/casings/fusion/fusion_casing"),
    // GTCEu.id("block/multiblock/fusion_reactor/fusion"))
    // .register();

    public static final MultiblockMachineDefinition[] SUPER_DONUT = registerTieredMultis(VOYAGERCORE_REGISTRATE,
            "super_donut",
            FusionReactorMachine::new,
            (tier, builder) -> builder
                    .langValue("Supermassive Fusion Array Mk %s (Super Donut)"
                            .formatted(toRomanNumeral(tier - 5)))
                    .rotationState(RotationState.ALL)
                    .recipeType(GTRecipeTypes.FUSION_RECIPES)
                    .recipeModifiers(
                            VoyagerCoreRecipeModifiers.ADVANCED_BOOSTING_FUSION,
                            // FusionReactorMachine::recipeModifier,
                            BATCH_MODE)
                    .appearanceBlock(FUSION_CASING)
                    .pattern(def -> FactoryBlockPattern.start()
                            // spotless:off
                            .aisle("aaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaabbbaaaaaaaaaaa", "aaaaaaaaabbbbbbbaaaaaaaaa", "aaaaaaaaaaabbbaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaa")
                            .aisle("aaaaaaaaaaaaeaaaaaaaaaaaa", "aaaaaaaabbbbabbbbaaaaaaaa", "aaaaaaabbaaaaaaabbaaaaaaa", "aaaaaaaabbbbabbbbaaaaaaaa", "aaaaaaaaaaaaeaaaaaaaaaaaa")
                            .aisle("aaaaaaaaaeeeeeeeaaaaaaaaa", "aaaaaabbbaaaaaaabbbaaaaaa", "aaaaabbffaaaaaaaffbbaaaaa", "aaaaaabbbaaaaaaabbbaaaaaa", "aaaaaaaaaeeeeeeeaaaaaaaaa")
                            .aisle("aaaaaaaeeeeeeeeeeeaaaaaaa", "aaaaabbaaaaaaaaaaabbaaaaa", "aaaabffaaaaaaaaaaaffbaaaa", "aaaaabbaaaaaaaaaaabbaaaaa", "aaaaaaaeeeeeeeeeeeaaaaaaa")
                            .aisle("aaaaaaeeeaaaeaaeeeeaaaaaa", "aaaabbaaaabbabbaaaabbaaaa", "aaabfaaaaaaaaaaaaaaafbaaa", "aaaabbaaaabbabbaaaabbaaaa", "aaaaaaeeeeaaeaaeeeeaaaaaa")
                            .aisle("aaaaaeeeaaaaaaaaaeeeaaaaa", "aaabbaaabbabgbabbaaabbaaa", "aabfaaaaaabghgbaaaaaafbaa", "aaabbaaabbabgbabbaaabbaaa", "aaaaaeeeaaaaaaaaaeeeaaaaa")
                            .aisle("aaaaeeeaaaaaaaaaaaeeeaaaa", "aabbaaabaaaaaaaaabaaabbaa", "aabfaaaabbaaaaabbaaaafbaa", "aabbaaabaaaaaaaaabaaabbaa", "aaaaeeeaaaaaaaaaaaeeeaaaa")
                            .aisle("aaaeeeaaaaaaaaaaaaaeeeaaa", "aabaaabaaaaaaaaaaabaaabaa", "abfaaaabaaaaaaaaabaaaafba", "aabaaabaaaaaaaaaaabaaabaa", "aaaeeeaaaaaaaaaaaaaeeeaaa")
                            .aisle("aaaeeaaaaaaaaaaaaaaaeeaaa", "abbaabaaaaaaaaaaaaabaabba", "abfaaabaaaaaaaaaaabaaafba", "abbaabaaaaaaaaaaaaabaabba", "aaaeeaaaaaaaaaaaaaaaeeaaa")
                            .aisle("aaeeeaaaaaaaaaaaaaaaaeeaa", "abaaabaaaaaaaaaaaaabaaaba", "baaaaabaaaaaaaaaaabaaaaab", "abaaabaaaaaaaaaaaaabaaaba", "aaeeeaaaaaaaaaaaaaaaaeeaa")
                            .aisle("aaeeaaaaaaaaaaaaaaaaaeeaa", "abaabaaaaaaaaaaaaaaabaaba", "baaaabaaaaaaaaaaaaabaaaab", "abaabaaaaaaaaaaaaaaabaaba", "aaeeaaaaaaaaaaaaaaaaaeeaa")
                            .aisle("aaeeaaaaaaaaaaaaaaaaaeeaa", "bbaabbaaaaaaaaaaaaabbaabb", "baaaagaaaaaaaaaaaaagaaaab", "bbaabbaaaaaaaaaaaaabbaabb", "aaeeaaaaaaaaaaaaaaaaaeeaa")
                            .aisle("aeeeeaaaaaaaaaaaaaaaeeeea", "baaaagaaaaaaaaaaaaagaaaab", "baaaaiaaaaaaaaaaaaaiaaaab", "baaaagaaaaaaaaaaaaagaaaab", "aeeeeaaaaaaaaaaaaaaaeeeea")
                            .aisle("aaeeaaaaaaaaaaaaaaaaaeeaa", "bbaabbaaaaaaaaaaaaabbaabb", "baaaagaaaaaaaaaaaaagaaaab", "bbaabbaaaaaaaaaaaaabbaabb", "aaeeaaaaaaaaaaaaaaaaaeeaa")
                            .aisle("aaeeaaaaaaaaaaaaaaaaaeeaa", "abaabaaaaaaaaaaaaaaabaaba", "baaaabaaaaaaaaaaaaabaaaab", "abaabaaaaaaaaaaaaaaabaaba", "aaeeaaaaaaaaaaaaaaaaaeeaa")
                            .aisle("aaeeeaaaaaaaaaaaaaaaeeeaa", "abaaabaaaaaaaaaaaaabaaaba", "baaaaabaaaaaaaaaaabaaaaab", "abaaabaaaaaaaaaaaaabaaaba", "aaeeeaaaaaaaaaaaaaaaeeeaa")
                            .aisle("aaaeeaaaaaaaaaaaaaaaeeaaa", "abbaabaaaaaaaaaaaaabaabba", "abfaaabaaaaaaaaaaabaaafba", "abbaabaaaaaaaaaaaaabaabba", "aaaeeaaaaaaaaaaaaaaaeeaaa")
                            .aisle("aaaeeeaaaaaaaaaaaaaeeeaaa", "aabaaabaaaaaaaaaaabaaabaa", "abfaaaabaaaaaaaaabaaaafba", "aabaaabaaaaaaaaaaabaaabaa", "aaaeeeaaaaaaaaaaaaaeeeaaa")
                            .aisle("aaaaeeeaaaaaaaaaaaeeeaaaa", "aabbaaabaaaaaaaaabaaabbaa", "aabfaaaabbaaaaabbaaaafbaa", "aabbaaabaaaaaaaaabaaabbaa", "aaaaeeeaaaaaaaaaaaeeeaaaa")
                            .aisle("aaaaaeeeaaaaaaaaaeeeaaaaa", "aaabbaaabbabgbabbaaabbaaa", "aabfaaaaaabghgbaaaaaafbaa", "aaabbaaabbabgbabbaaabbaaa", "aaaaaeeeaaaaaaaaaeeeaaaaa")
                            .aisle("aaaaaaeeeeaaeaaeeeeaaaaaa", "aaaabbaaaabbabbaaaabbaaaa", "aaabfaaaaaaaaaaaaaaafbaaa", "aaaabbaaaabbabbaaaabbaaaa", "aaaaaaeeeeaaeaaeeeeaaaaaa")
                            .aisle("aaaaaaaeeeeeeeeeeeaaaaaaa", "aaaaabbaaaaaaaaaaabbaaaaa", "aaaabffaaaaaaaaaaaffbaaaa", "aaaaabbaaaaaaaaaaabbaaaaa", "aaaaaaaeeeeeeeeeeeaaaaaaa")
                            .aisle("aaaaaaaaaeeeeeeeaaaaaaaaa", "aaaaaabbbaaaaaaabbbaaaaaa", "aaaaabbffaaaaaaaffbbaaaaa", "aaaaaabbbaaaaaaabbbaaaaaa", "aaaaaaaaaeeeeeeeaaaaaaaaa")
                            .aisle("aaaaaaaaaaaaeaaaaaaaaaaaa", "aaaaaaaabbbbabbbbaaaaaaaa", "aaaaaaabbaaaaaaabbaaaaaaa", "aaaaaaaabbbbabbbbaaaaaaaa", "aaaaaaaaaaaaeaaaaaaaaaaaa")
                            .aisle("aaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaabbbaaaaaaaaaaa", "aaaaaaaaabbb@bbbaaaaaaaaa", "aaaaaaaaaaabbbaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaa")
                            //spotless:on

                            .where('a', Predicates.any())
                            .where('b', Predicates.blocks(FusionReactorMachine.getCasingState(tier)))
                            .where('e', Predicates.blocks(FUSION_GLASS.get()))
                            .where('f', Predicates.blocks(FusionReactorMachine.getCoilState(tier)))

                            .where('g',
                                    Predicates.blocks(FusionReactorMachine.getCasingState(tier)).or(
                                            Predicates.blocks(
                                                    PartAbility.INPUT_ENERGY
                                                            .getBlockRange(tier, UV)
                                                            .toArray(Block[]::new))
                                                    .setMinGlobalLimited(1)
                                                    .setPreviewCount(16)))

                            .where('h',
                                    Predicates.blocks(FusionReactorMachine.getCasingState(tier)).or(
                                            Predicates.abilities(PartAbility.IMPORT_FLUIDS)
                                                    .setMinGlobalLimited(1)))

                            .where('i',
                                    Predicates.blocks(FusionReactorMachine.getCasingState(tier)).or(
                                            Predicates.abilities(PartAbility.EXPORT_FLUIDS)
                                                    .setMinGlobalLimited(1)))

                            .where('@', Predicates.controller(Predicates.blocks(def.get())))
                            .build())

                    .modelProperty(GTMachineModelProperties.RECIPE_LOGIC_STATUS, RecipeLogic.Status.IDLE)
                    .model(createWorkableCasingMachineModel(
                            GTCEu.id(FusionReactorMachine.getCasingType(tier).getTexture().getPath()),
                            GTCEu.id("block/multiblock/fusion_reactor/fusion"))
                            .andThen(b -> b.addDynamicRenderer(VoyagerRenderHelper::createSuperDonutRender)))

                    .hasBER(true)
                    .register(),
            LuV, ZPM, UV);

    public static final MultiblockMachineDefinition BEAM_OF_TEUS = VOYAGERCORE_REGISTRATE
            .multiblock("beam_of_teus",
                    (holder) -> new BeamMachine(holder, .1f, .1f, 200))
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.BEAM_HEATING)
            .recipeModifiers(BeamMachine::recipeModifier, VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_FOUNDRY)
            .pattern(def -> FactoryBlockPattern.start()
                    // spotless:off
                .aisle("aaaabbbaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("aabbbbbbbaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("abeebbbeeba", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("abefffffeba", "aaaghhhgaaa", "aaaghhhgaaa", "aaaghhhgaaa", "aaagggggaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaiaaaaa", "aaaaaiaaaaa", "aaaaaiaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("bbbfbbbfbbb", "aaahaaahaaa", "aaahaaahaaa", "aaahaaahaaa", "aaagiiigaaa", "aaaajjjaaaa", "aaaaiiiaaaa", "aaaaaeaaaaa", "aaaacicaaaa", "aaaafifaaaa", "aaaacicaaaa", "aaaaaiaaaaa", "aaaaiiiaaaa")
                .aisle("bbbfbbbfbbb", "acahakahaca", "acahaaahaca", "acahaaahaca", "caagiligaac", "caaajkjaaac", "caaaikiaaac", "acaaekeaaca", "acaiikiiaca", "acciikiicca", "aaaiikiiaaa", "aaaaikiaaaa", "aaaaikiaaaa")
                .aisle("bbbfbbbfbbb", "aaahaaahaaa", "aaahaaahaaa", "aaahaaahaaa", "aaagiiigaaa", "aaaajjjaaaa", "aaaaiiiaaaa", "aaaaaeaaaaa", "aaaacicaaaa", "aaaafifaaaa", "aaaacicaaaa", "aaaaaiaaaaa", "aaaaiiiaaaa")
                .aisle("abefffffeba", "aaaghhhgaaa", "aaaghhhgaaa", "aaaghhhgaaa", "aaagggggaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaiaaaaa", "aaaaaiaaaaa", "aaaaaiaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("abeebbbeeba", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("aabbbbbbbaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                .aisle("aaaab@baaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaacaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa")
                    //spotless:on
                    .where("a", any())
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("b",
                            Predicates.blocks(CASING_TITANITE.get())
                                    .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                                    .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                                    .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2))
                                    .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1,
                                            1)))
                    .where("c", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, VoyagerMaterials.Calorite)).get()))
                    .where("e", Predicates.blocks(HEAT_VENT.get()))
                    .where("f", Predicates.blocks(MACHINE_CASING_LuV.get()))
                    .where("g", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Tungsten)).get()))
                    .where("h", Predicates.blocks(CASING_LAMINATED_GLASS.get()))
                    .where("i", Predicates.blocks(CASING_BEAM_CONTROL.get()))
                    .where("j", Predicates.blocks(COMPUTER_HEAT_VENT.get()))
                    .where("k", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.block, GTMaterials.NetherStar)).get()))
                    .where("l", Predicates.abilities(VoyagerPartAbilities.BEAM_LENS))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/titanite_casing"),
                    VoyagerCore.id("block/multiblock/magmatic_foundry"))
            .register();

    public static final MultiblockMachineDefinition PULVERIZER = VOYAGERCORE_REGISTRATE
            .multiblock("pulverizer",
                    (holder) -> new TieredPulverizerMachine(holder,
                            VoyagerMaterials.HIGH_STRESS_LUBRICANT.getFluid(250)))
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.PULVERIZING)
            .recipeModifiers(TieredPulverizerMachine::recipeModifier, PARALLEL_HATCH,
                    GTRecipeModifiers.OC_NON_PERFECT, BATCH_MODE, FluidBasicMulti::recipeModifier,
                    VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_INDUSTRIAL_MACERATION)
            .pattern(def -> FactoryBlockPattern.start()

                    .aisle("abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba")
                    .aisle("bbbbbbbbbbbbb", "bccdccdccdccb", "bccdccdccdccb", "beefccfccfeeb", "beefeefeefeeb")
                    .aisle("bbbbbbbbbbbbb", "bccdccdccdccb", "bccdccdccdccb", "beefccfccfeeb", "beefeefeefeeb")
                    .aisle("bbbbbbbbbbbbb", "bccdccdccdccb", "bccdccdccdccb", "beefccfccfeeb", "beefeefeefeeb")
                    .aisle("bbbbbbbbbbbbb", "bccdccdccdccb", "bccdccdccdccb", "beefccfccfeeb", "beefeefeefeeb")
                    .aisle("bbbbbbbbbbbbb", "bccdccdccdccb", "bccdccdccdccb", "beefccfccfeeb", "beefeefeefeeb")
                    .aisle("abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba", "abbbbbbbbbbba")
                    .aisle("eeeeabbbaeeee", "eeeeabbbaeeee", "eeeeab@baeeee", "eeeeabbbaeeee", "eeeeabbbaeeee")
                    .where("b", Predicates.blocks(CASING_INDUSTRIAL_MACERATION.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2))
                            .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1, 1)))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("a",
                            Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                                    .get(TagPrefix.frameGt, GTMaterials.Tungsten)).get()))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("c", Predicates.abilities(VoyagerPartAbilities.CRUSHING_WHEEL))
                    .where("d", Predicates.blocks(CASING_TUNGSTENSTEEL_PIPE.get()))
                    .where("e", any())
                    .where("f", Predicates.blocks(CASING_TUNGSTENSTEEL_ROBUST.get()))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/industrial_maceration_casing"),
                    VoyagerCore.id("block/multiblock/pulverizer"))
            .register();

    public static final MultiblockMachineDefinition INDUSTRIAL_APIARY = VOYAGERCORE_REGISTRATE
            .multiblock("industrial_apiary", ApiaryMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_FROST_CONDUCTING)
            .recipeTypes(GTRecipeTypes.DUMMY_RECIPES)
            .recipeModifier(GTRecipeModifiers.ELECTRIC_OVERCLOCK.apply(OverclockingLogic.create(1, 4, false)))
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("XXX", "XXX", "XXX")
                    .aisle("XXX", "XAX", "XXX")
                    .aisle("XXX", "XCX", "XXX")
                    .where("X", Predicates.blocks(CASING_FROST_CONDUCTING.get())
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(VoyagerPartAbilities.BEE_HOLDER).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2, 1)))
                    .where("A", Predicates.any())
                    .where("C", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/frost_conducting_casing"),
                    VoyagerCore.id("block/multiblock/magmatic_foundry"))
            .tooltips(Component.literal("Uses EU to boost the innate production of Bees"))
            .tooltipBuilder((stack, tooltip) -> {
                if (GTUtil.isCtrlDown()) {
                    tooltip.add(Component.empty());
                    tooltip.add(Component.literal("Each Queen inside will produce at base 1 Comb per second."));
                    tooltip.add(
                            Component.literal("For each overclock above HV, they will produce an additional comb."));
                    tooltip.add(Component.literal("Specialty products are not produced, nor effects")
                            .withStyle(ChatFormatting.RED));
                    tooltip.add(Component.empty());
                } else tooltip.add(Component.literal("Hold CTRL for a wall of text"));
            })
            .register();

    public static final MultiblockMachineDefinition MAGMAIC_MELTER = VOYAGERCORE_REGISTRATE
            .multiblock("magmaic_melter",
                    (holder) -> new FluidCoilMulti(holder, VoyagerMaterials.Pyrotheum.getFluid(100)))
            .rotationState(RotationState.ALL)
            .recipeTypes(GCYMRecipeTypes.ALLOY_BLAST_RECIPES)
            .recipeModifiers(FluidCoilMulti::recipeModifier, VoyagerCoreRecipeModifiers.HEAT_BOOSTING,
                    GTRecipeModifiers.OC_NON_PERFECT, BATCH_MODE, VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .appearanceBlock(CASING_INDUSTRIAL_MACERATION)
            .pattern(def -> FactoryBlockPattern.start()
                    // spotless:off
                    .aisle("aaabbbbbaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaabbbbbaaa")
                    .aisle("abbbbbbbbba", "aaaeeeeeaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaeeeeeaaa", "abbbbbbbbba")
                    .aisle("abbbbbbbbba", "aaefffffeaa", "aaagaaagaaa", "aaaeccceaaa", "aaagaaagaaa", "aaaeccceaaa", "aaagaaagaaa", "aaefffffeaa", "abbbbbbbbba")
                    .aisle("bbbbbbbbbbb", "cefffffffec", "cagfgggfgac", "caefgggfeac", "cagfgggfgac", "caefgggfeac", "cagfgggfgac", "cefffffffec", "bbbbbbbbbbb")
                    .aisle("bbbbbbbbbbb", "aefffffffea", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aefffffffea", "bbbbbbbbbbb")
                    .aisle("bbbbbbbbbbb", "aefffffffea", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aefffffffea", "bbbbbbbbbbb")
                    .aisle("bbbbbbbbbbb", "aefffffffea", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aacgaaagcaa", "aaagaaagaaa", "aefffffffea", "bbbbbbbbbbb")
                    .aisle("bbbbbbbbbbb", "cefffffffec", "cagfgggfgac", "caefgggfeac", "cagfgggfgac", "caefgggfeac", "cagfgggfgac", "cefffffffec", "bbbbbbbbbbb")
                    .aisle("abbbbbbbbba", "aaefffffeaa", "aaagaaagaaa", "aaaeccceaaa", "aaagaaagaaa", "aaaeccceaaa", "aaagaaagaaa", "aaefffffeaa", "abbbbbbbbba")
                    .aisle("abbbbbbbbba", "aaaeeeeeaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaaaaaaaaa", "aaaeeeeeaaa", "abbbbbbbbba")
                    .aisle("aaabb@bbaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaacaaacaaa", "aaabbbbbaaa")
                    //spotless:on
                    .where("b", Predicates.blocks(CASING_HIGH_TEMPERATURE_SMELTING.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1, 1)))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("c",
                            Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                                    .get(TagPrefix.frameGt, GTMaterials.NaquadahAlloy)).get()))
                    .where("d", Predicates.blocks(CASING_TUNGSTENSTEEL_PIPE.get()))
                    .where("a", any())
                    .where("e", Predicates.blocks(HEAT_VENT.get()))
                    .where("f", Predicates.blocks(CASING_FOUNDRY.get()))
                    .where("g", Predicates.heatingCoils())
                    .build())
            .workableCasingModel(GTCEu.id("block/casings/gcym/high_temperature_smelting_casing"),
                    VoyagerCore.id("block/multiblock/magmatic_foundry"))
            .register();

    public static final MultiblockMachineDefinition PLANET_EXTRACTOR_LUV = VOYAGERCORE_REGISTRATE
            .multiblock("luv_planet_extractor",
                    (holder) -> new FluidBasicMulti(holder,
                            VoyagerMaterials.HIGH_STRESS_LUBRICANT.getFluid(250)))
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.PLANET_EXTRACTING)
            .recipeModifiers(VoyagerCoreRecipeModifiers.BASIC_BOOSTING,
                    GTRecipeModifiers.OC_NON_PERFECT, FluidBasicMulti::recipeModifier)
            .appearanceBlock(CASING_SPACE_FARING)
            .pattern(def -> FactoryBlockPattern.start()

                    .aisle("bbb", "bbb", "bbb")
                    .aisle("bbb", "bbb", "bbb")
                    .aisle("bbb", "b@b", "bbb")
                    .where("b", Predicates.blocks(CASING_SPACE_FARING.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1))
                            .or(Predicates.abilities(PartAbility.PARALLEL_HATCH).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2)))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/space_faring_casing"),
                    VoyagerCore.id("block/multiblock/pulverizer"))
            .register();

    public static final MultiblockMachineDefinition HELPER_COILTRONICS_ASSEMBLY = VOYAGERCORE_REGISTRATE
            .multiblock("helper_coiltronics_assembly",
                    WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.PLANET_EXTRACTING)
            .recipeModifiers(
                    GTRecipeModifiers.OC_NON_PERFECT)
            .appearanceBlock(CASING_INDUSTRIAL_SOLID)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaa", "bbbbb", "aaaaa")
                    .aisle("cdddd", "eeeee", "bbbbb")
                    .aisle("aaaaa", "bbbbb", "@aaaa")

                    .where("a", Predicates.blocks(CASING_INDUSTRIAL_SOLID.get())
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2, 1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setPreviewCount(1)))
                    .where("b", Predicates.blocks(CASING_INDUSTRIAL_ASSEMBLY.get()))
                    .where("c", Predicates.abilities(PartAbility.EXPORT_ITEMS))
                    .where("d",
                            Predicates.blocks(PartAbility.IMPORT_ITEMS.getBlockRange(ULV, ULV).toArray(Block[]::new)))
                    .where("e", Predicates.blocks(CASING_INDUSTRIAL_CONTROL.get()))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/solid_industrial_casing"),
                    VoyagerCore.id("block/multiblock/helper_coiltronics_assembly"))
            .register();
    // ====================//
    // Spotless is disabled past this point
    // spotless:off
    // ====================//

    public static final MultiblockMachineDefinition HELPER_ASSEMBLER = VOYAGERCORE_REGISTRATE
            .multiblock("helper_assembler", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_PLATINUM)
            .recipeTypes(VoyagerRecipeTypes.HELPER_ASSEMBLY)
            .recipeModifier(GTRecipeModifiers.OC_NON_PERFECT)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("PXXXP", "PAAAP", "PXXXP")
                    .aisle("PAAAP", "IGGGO", "PAAAP")
                    .aisle("PXXXP", "PA@AP", "PXXXP")
                    .where("P", Predicates.blocks(CASING_PLATINUM.get())
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1).setPreviewCount(1)))
                    .where("A", Predicates.blocks(CASING_GRATE.get()))
                    .where("G", Predicates.blocks(CASING_TITANIUM_GEARBOX.get()))
                    .where("X", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Steel)).get()))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .where("I", Predicates.abilities(PartAbility.IMPORT_ITEMS))
                    .where("O", Predicates.abilities(PartAbility.EXPORT_ITEMS))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/platinum_casing"),
                    GTCEu.id("block/machines/assembler"))
            .register();

    public static final MultiblockMachineDefinition HELPER_FACTORY = VOYAGERCORE_REGISTRATE
            .multiblock("helper_factory", PreciseRobotArmMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_CONDENSATION_RESISTANT_TUNGSTEN)
            .recipeTypes(VoyagerRecipeTypes.HELPER_FACTORY)
            .recipeModifiers(PreciseRobotArmMachine::recipeModifier, GTRecipeModifiers.OC_PERFECT)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaaaa", "aaaaaaa", "aacccaa", "aacccaa", "aacccaa", "aaaaaaa", "aaaaaaa")
                    .aisle("aabbbaa", "abbbbba", "bbdddbb", "bbdddbb", "bbdddbb", "abbbbba", "aabbbaa")
                    .aisle("aaeeeaa", "aebfbea", "ebgbgbe", "efahafe", "ebgagbe", "aebfbea", "aaeeeaa")
                    .aisle("aaaaaaa", "aabfbaa", "abgagba", "afahafa", "abgagba", "aabfbaa", "aaaaaaa")
                    .aisle("aaaaaaa", "aabfbaa", "abgagba", "afahafa", "abgagba", "aabfbaa", "aaaaaaa")
                    .aisle("aaaaaaa", "abbfbba", "abgagba", "abahaba", "abgagba", "abbfbba", "aaaaaaa")
                    .aisle("aaaaaaa", "abbfbba", "abgagba", "afahafa", "abgagba", "abbfbba", "aaaaaaa")
                    .aisle("aaaaaaa", "abbfbba", "abgagba", "abahaba", "abgagba", "abbfbba", "aaaaaaa")
                    .aisle("aaaaaaa", "aabfbaa", "abgagba", "afahafa", "abgagba", "aabfbaa", "aaaaaaa")
                    .aisle("aaaaaaa", "aabfbaa", "abgagba", "afahafa", "abgagba", "aabfbaa", "aaaaaaa")
                    .aisle("aaeeeaa", "aebfbea", "ebgagbe", "efahafe", "ebgagbe", "aebfbea", "aaeeeaa")
                    .aisle("aabbbaa", "abbbbba", "bbdddbb", "bbdddbb", "bbdddbb", "abbbbba", "aabbbaa")
                    .aisle("aaaaaaa", "aaaaaaa", "aacccaa", "aac@caa", "aacccaa", "aaaaaaa", "aaaaaaa")

                    .where("b", Predicates.blocks(CASING_PLATINUM.get()))
                    .where("a", Predicates.any())
                    .where("c", Predicates.blocks(CASING_CONDENSATION_RESISTANT_TUNGSTEN.get())
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE)))
                    .where("d", Predicates.blocks(CASING_GRATE.get()))
                    .where("e", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.BlackSteel)).get()))
                    .where("f", Predicates.blocks(CASING_LAMINATED_GLASS.get()))
                    .where("g", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Tungsten)).get()))
                    .where("h", Predicates.abilities(VoyagerPartAbilities.PRECISE_ROBOT_ARM))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/condensation_resistant_tungsten_casing"),
                    VoyagerCore.id("block/multiblock/helper_factory"))
            .register();

    public static final MultiblockMachineDefinition MULTIBLOCK_OVEN = VOYAGERCORE_REGISTRATE
            .multiblock("large_industrial_oven", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_HEATPROOF_HELPER)
            .recipeTypes(VoyagerRecipeTypes.OVEN)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT, VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("PPPPP", "PPPPP", "PPPPP")
                    .aisle("PPPPP", "PXXXP", "PPPPP")
                    .aisle("PPPPP", "PP@PP", "PPPPP")
                    .where("P", Predicates.blocks(CASING_HEATPROOF_HELPER.get())
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS))
                            .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1, 1)))
                    .where("X", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.Steel)).get()))
                    .where("@", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/heatproof_helper_casing"),
                    GTCEu.id("block/machines/arc_furnace"))
            .register();

    public static final MultiblockMachineDefinition FISHING_PORT = VOYAGERCORE_REGISTRATE
            .multiblock("loch_ness_fishing_port", FishingPortMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_AQUATIC)
            .recipeTypes(VoyagerRecipeTypes.FISH_NORMAL)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT, FishingPortMachine::recipeModifier)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaabbbbbaaaaa", "aaaaabbbbbaaaaa", "aaaaabbbbbaaaaa", "aaaaabbbbbaaaaa",
                            "aaaaabbbbbaaaaa")
                    .aisle("aaabbbbbbbbbaaa", "aaabbcdcdcbbaaa", "aaabbcccccbbaaa", "aaabbcccccbbaaa",
                            "aaabbeeeeebbaaa")
                    .aisle("aabbbbbbbbbbbaa", "aabcccdcdcccbaa", "aabcccccccccbaa", "aabcccccccccbaa",
                            "aabeeaaaaaeebaa")
                    .aisle("abbbbbbbbbbbbba", "abccccdcdccccba", "abcccccccccccba", "abcccccccccccba",
                            "abeaaaaaaaaaeba")
                    .aisle("abbbbbbbbbbbbba", "abccccdcdccccba", "abcccccccccccba", "abcccccccccccba",
                            "abeaaaaaaaaaeba")
                    .aisle("bbbbbbbbbbbbbbb", "bcccccdcdcccccb", "bcccccccccccccb", "bcccccccccccccb",
                            "beaaaaaaaaaaaeb")
                    .aisle("bbbbbbbbbbbbbbb", "bdddddddddddddb", "bcccccccccccccb", "bcccccccccccccb",
                            "beaaaaaaaaaaaeb")
                    .aisle("bbbbbbbbbbbbbbb", "bcccccdcdcccccb", "bcccccccccccccb", "bcccccccccccccb",
                            "beaaaaaaaaaaaeb")
                    .aisle("bbbbbbbbbbbbbbb", "bdddddddddddddb", "bcccccccccccccb", "bcccccccccccccb",
                            "beaaaaaaaaaaaeb")
                    .aisle("bbbbbbbbbbbbbbb", "bcccccdcdcccccb", "bcccccccccccccb", "bcccccccccccccb",
                            "beaaaaaaaaaaaeb")
                    .aisle("abbbbbbbbbbbbba", "abccccdcdccccba", "abcccccccccccba", "abcccccccccccba",
                            "abeaaaaaaaaaeba")
                    .aisle("abbbbbbbbbbbbba", "abccccdcdccccba", "abcccccccccccba", "abcccccccccccba",
                            "abeaaaaaaaaaeba")
                    .aisle("aabbbbbbbbbbbaa", "aabcccdcdcccbaa", "aabcccccccccbaa", "aabcccccccccbaa",
                            "aabeeaaaaaeebaa")
                    .aisle("aaabbbbbbbbbaaa", "aaabbcdcdcbbaaa", "aaabbcccccbbaaa", "aaabbcccccbbaaa",
                            "aaabbeeeeebbaaa")
                    .aisle("aaaaabbbbbaaaaa", "aaaaabbbbbaaaaa", "aaaaabbfbbaaaaa", "aaaaabbbbbaaaaa",
                            "aaaaabbbbbaaaaa")

                    .where("a", Predicates.any())
                    .where("b", Predicates.blocks(CASING_AQUATIC.get())
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2, 1)
                                    .setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS)))
                    .where("c", Predicates.fluids(Fluids.WATER))
                    .where("d", VoyagerPredicates.pipeCasingTraceable())
                    .where("e", Predicates.blocks(Objects.requireNonNull(GTMaterialBlocks.MATERIAL_BLOCKS
                            .get(TagPrefix.frameGt, GTMaterials.WatertightSteel)).get()))
                    .where("f", Predicates.controller(Predicates.blocks(def.get())))

                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/aquatic_casing"),
                    GTCEu.id("block/machines/chemical_bath"))
            .register();

    public static final MultiblockMachineDefinition FOREST_REGROWTH_CHAMBER = VOYAGERCORE_REGISTRATE
            .multiblock("forest_regrowth_chamber", ForestRegrowthChamberMachine::new)
            .rotationState(RotationState.ALL)
            .appearanceBlock(CASING_WOODLAND)
            .recipeTypes(VoyagerRecipeTypes.FOREST_REGROWTH_CHAMBER)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT_SUBTICK, ForestRegrowthChamberMachine::recipeModifier)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaabaaabaaa", "aaabaaabaaa", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aeeeeeeeeea", "afabafabafa", "dbdbdbdbdbd", "dbdbdbdbdbd", "dbdbdbdbdbd",
                            "dbdbdbdbdbd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aeabaeabaea", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")
                    .aisle("bbbbbbbbbbb", "bebbbebbbeb", "bbbbbbbbbbb", "bbbbbbbbbbb", "bbbbbbbbbbb", "bbbbbbbbbbb",
                            "bbbbbbbbbbb", "bbbbbbbbbbb")
                    .aisle("aaabaaabaaa", "aeabaeabaea", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aeeeeeeeeea", "afabafabafa", "dbdbdbdbdbd", "dbdbdbdbdbd", "dbdbdbdbdbd",
                            "dbdbdbdbdbd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aeabaeabaea", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")
                    .aisle("bbbbbbbbbbb", "bebbbebbbeb", "bbbbbbbbbbb", "bbbbbbbbbbb", "bbbbbbbbbbb", "bbbbbbbbbbb",
                            "bbbbbbbbbbb", "bbbbbbbbbbb")
                    .aisle("aaabaaabaaa", "aeabaeabaea", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aeeeeeeeeea", "afabafabafa", "dbdbdbdbdbd", "dbdbdbdbdbd", "dbdbdbdbdbd",
                            "dbdbdbdbdbd", "dddbdddbddd")
                    .aisle("aaabaaabaaa", "aaabacabaaa", "aaabaaabaaa", "dddbdddbddd", "dddbdddbddd", "dddbdddbddd",
                            "dddbdddbddd", "dddbdddbddd")

                    .where("a", Predicates.blocks(CASING_WOODLAND.get())
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(2, 1)
                                    .setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setMaxGlobalLimited(4, 1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setMaxGlobalLimited(4, 1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setMaxGlobalLimited(4, 1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setMaxGlobalLimited(4, 1)))
                    .where("b", Predicates.any())
                    .where("c", Predicates.controller(Predicates.blocks(def.get())))
                    .where("d", Predicates.blocks(CASING_LAMINATED_GLASS.get()))
                    .where("e", VoyagerPredicates.pipeCasingTraceable())
                    .where("f", Predicates.blocks(Blocks.DIRT))

                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/woodland_casing"),
                    GTCEu.id("block/machines/cutter"))
            .register();

    public static final MultiblockMachineDefinition HOMESTEAD_GARDEN = VOYAGERCORE_REGISTRATE
            .multiblock("homestead_garden", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.HOMESTEAD_GARDEN)
            .appearanceBlock(() -> Blocks.SPRUCE_PLANKS)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT, VoyagerCoreRecipeModifiers.HELPER_COMPATABILITY)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaa", "aafaa", "cbbbc")
                    .aisle("addda", "aeeea", "ccccc")
                    .aisle("addda", "beeeb", "ccccc")
                    .aisle("abbba", "ccccc", "ccccc")

                    .where("a", Predicates.blocks(Blocks.SPRUCE_PLANKS))
                    .where("b", Predicates.blocks(Blocks.SPRUCE_SLAB)
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setExactLimit(1).setPreviewCount(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS))
                            .or(Predicates.abilities(VoyagerPartAbilities.HELPER_HOLDER).setMaxGlobalLimited(1, 1)))
                    .where("c", Predicates.any())
                    .where("d", Predicates.blocks(Blocks.COARSE_DIRT))
                    .where("e", Predicates.blocks(Blocks.FLOWER_POT))
                    .where("f", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(ResourceLocation.withDefaultNamespace("block/spruce_planks"),
                    GTCEu.id("block/machines/cutter"))
            .register();

    public static final MultiblockMachineDefinition SUPERHEATED_BOILER = VOYAGERCORE_REGISTRATE
            .multiblock("superheated_boiler", SteamFusionMachine::new)
            .rotationState(RotationState.ALL)
            .recipeTypes(VoyagerRecipeTypes.SUPER_FLUID_HEATING)
            .appearanceBlock(CASING_SUPER_FLUID_HEATING)
            .recipeModifiers(GTRecipeModifiers.OC_NON_PERFECT, SteamFusionMachine::recipeModifier)
            .pattern(def -> FactoryBlockPattern.start()
                    .aisle("aaaaaaaaaaaaaaa", "aaaaaabcbaaaaaa", "aaaaaaaaaaaaaaa")
                    .aisle("aaaaaadcdaaaaaa", "aaaaeeaaaeeaaaa", "aaaaaadcdaaaaaa")
                    .aisle("aaaaccaaaccaaaa", "aaafaabcbaafaaa", "aaaaccaaaccaaaa")
                    .aisle("aaacaaaaaaacaaa", "aafafcaaacfafaa", "aaacaaaaaaacaaa")
                    .aisle("aacaaaaaaaaacaa", "aeafaaaaaaafaea", "aacaaaaaaaaacaa")
                    .aisle("aacaaaaaaaaacaa", "aeacaaaaaaacaea", "aacaaaaaaaaacaa")
                    .aisle("adaaaaaaaaaaada", "babaaaaaaaaabab", "adaaaaaaaaaaada")
                    .aisle("acaaaaaaaaaaaca", "cacaaaaaaaaacac", "acaaaaaaaaaaaca")
                    .aisle("adaaaaaaaaaaada", "babaaaaaaaaabab", "adaaaaaaaaaaada")
                    .aisle("aacaaaaaaaaacaa", "aeacaaaaaaacaea", "aacaaaaaaaaacaa")
                    .aisle("aacaaaaaaaaacaa", "aeafaaaaaaafaea", "aacaaaaaaaaacaa")
                    .aisle("aaacaaaaaaacaaa", "aafafcaaacfafaa", "aaacaaaaaaacaaa")
                    .aisle("aaaaccaaaccaaaa", "aaafaabcbaafaaa", "aaaaccaaaccaaaa")
                    .aisle("aaaaaadcdaaaaaa", "aaaaeeaaaeeaaaa", "aaaaaadcdaaaaaa")
                    .aisle("aaaaaaaaaaaaaaa", "aaaaaabgbaaaaaa", "aaaaaaaaaaaaaaa")

                    .where("a", Predicates.any())
                    .where("b", Predicates.abilities(PartAbility.IMPORT_FLUIDS)
                            .or(Predicates.blocks(CASING_SUPER_FLUID_HEATING.get())))
                    .where("c", Predicates.blocks(CASING_SUPER_FLUID_HEATING.get()))
                    .where("d", Predicates.abilities(PartAbility.EXPORT_FLUIDS)
                            .or(Predicates.blocks(CASING_SUPER_FLUID_HEATING.get())))
                    .where("e", Predicates.blocks(CHEMICAL_RESISTANT_GLASS.get()))
                    .where("f", Predicates.abilities(PartAbility.INPUT_ENERGY)
                            .or(Predicates.blocks(CASING_SUPER_FLUID_HEATING.get())))
                    .where("g", Predicates.controller(Predicates.blocks(def.get())))
                    .build())
            .workableCasingModel(VoyagerCore.id("block/casing/super_fluid_heating_casing"),
                    VoyagerCore.id("block/multiblock/steam_fusion"))
            .register();

    public static void init() {}
}

// .aisle("aaa", "aea", "aaa")
// .aisle("aaa", "dca", "aaa")
// .aisle("aaa", "aca", "aaa")
// .aisle("aaa", "aba", "aaa")
//
// .where("a", Predicates.blocks("voyagercore:high_pressure_casing"))
// .where("b", Predicates.blocks("gtceu:ulv_energy_output_hatch"))
// .where("c", Predicates.blocks("voyagercore:titanite_pipe_casing"))
// .where("d", Predicates.blocks("gtceu:large_assembler"))
// .where("e", Predicates.blocks("gtceu:zpm_rotor_holder"))
