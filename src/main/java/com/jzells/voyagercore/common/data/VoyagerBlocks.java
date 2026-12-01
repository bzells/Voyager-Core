package com.jzells.voyagercore.common.data;

import com.gregtechceu.gtceu.common.data.models.GTModels;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.client.model.generators.loaders.ObjModelBuilder;

import com.jzells.voyagercore.VoyagerCore;
import com.jzells.voyagercore.common.block.ReflectorBlock;
import com.jzells.voyagercore.util.VoyagerConstants;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import com.tterrag.registrate.util.nullness.NonNullSupplier;

import java.util.function.Supplier;

import static com.jzells.voyagercore.VoyagerCore.VOYAGERCORE_REGISTRATE;

public class VoyagerBlocks {

    static {
        VOYAGERCORE_REGISTRATE.creativeModeTab(() -> VoyagerCreativeModTab.MAIN);
    }
    public static final BlockEntry<Block> CASING_RADIANT_TITANEX = createCasingBlock("radiant_titanex_casing",
            VoyagerCore.id("block/casing/radiant_titanex_casing"));

    public static final BlockEntry<Block> CASING_VENT_RADIANT_TITANEX = createCasingBlock(
            "radiant_titanite_vent_casing", VoyagerCore.id("block/casing/radiant_titanex_vent_casing"));

    public static final BlockEntry<Block> CASING_FOUNDRY = createCasingBlock(
            "foundry_casing", VoyagerCore.id("block/casing/foundry_casing"));

    public static final BlockEntry<Block> CASING_FROST_CONDUCTING = createCasingBlock(
            "frost_conducting_casing", VoyagerCore.id("block/casing/frost_conducting_casing"));

    public static final BlockEntry<Block> CASING_CHEM_PLANT = createCasingBlock(
            "chemical_plant_casing", VoyagerCore.id("block/casing/chemical_plant_casing"));

    public static final BlockEntry<Block> CASING_INDUSTRIAL_MACERATION = createCasingBlock(
            "industrial_maceration_casing", VoyagerCore.id("block/casing/industrial_maceration_casing"));

    public static final BlockEntry<Block> CASING_BEAM_CONTROL = createCasingBlock(
            "beam_control_casing", VoyagerCore.id("block/casing/beam_control_casing"));

    public static final BlockEntry<Block> CASING_TITANITE = createCasingBlock(
            "titanite_casing", VoyagerCore.id("block/casing/titanite_casing"));

    public static final BlockEntry<Block> CASING_SPACE_FARING = createCasingBlock(
            "space_faring_casing", VoyagerCore.id("block/casing/space_faring_casing"));

    public static final BlockEntry<Block> CASING_INDUSTRIAL_CONTROL = createCasingBlock(
            "industrial_control_casing", VoyagerCore.id("block/casing/industrial_control_casing"));

    public static final BlockEntry<Block> CASING_INDUSTRIAL_ASSEMBLY = createCasingBlock(
            "industrial_assembly_casing", VoyagerCore.id("block/casing/industrial_assembly_casing"));

    public static final BlockEntry<Block> CASING_INDUSTRIAL_SOLID = createCasingBlock(
            "solid_industrial_casing", VoyagerCore.id("block/casing/solid_industrial_casing"));

    public static final BlockEntry<Block> CASING_PLATINUM = createCasingBlock(
            "platinum_casing", VoyagerCore.id("block/casing/platinum_casing"));

    public static final BlockEntry<Block> CASING_CONDENSATION_RESISTANT_TUNGSTEN = createCasingBlock(
            "condensation_resistant_tungsten_casing",
            VoyagerCore.id("block/casing/condensation_resistant_tungsten_casing"));

    public static final BlockEntry<Block> CASING_HEATPROOF_HELPER = createCasingBlock(
            "heatproof_helper_casing",
            VoyagerCore.id("block/casing/heatproof_helper_casing"));

    public static final BlockEntry<Block> CASING_CLEAN_ASSEMBLY = createCasingBlock(
            "clean_assembly_casing",
            VoyagerCore.id("block/casing/clean_assembly_casing"));

    // inert_ptfe_helper_casing
    public static final BlockEntry<Block> CASING_OSTRUM = createCasingBlock(
            "ostrum_casing", VoyagerCore.id("block/casing/ostrum_casing"));

    public static final BlockEntry<Block> CASING_LEAD = createCasingBlock(
            "radiation_proof_lead_casing", VoyagerCore.id("block/casing/radiation_proof_lead_casing"));

    public static final BlockEntry<ReflectorBlock> REFLECTOR_STANDARD = VOYAGERCORE_REGISTRATE
            .block("reflector", ReflectorBlock::new)
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .properties(p -> p.isValidSpawn((a, b, c, d) -> false)
                    .noOcclusion())
            .addLayer(() -> RenderType::solid)
            .exBlockstate((ctx, prov) -> {
                var model = prov.models().getBuilder("reflector")
                        .customLoader(ObjModelBuilder::begin)
                        .modelLocation(VoyagerCore.id("models/block/reflector/reflector.obj"))
                        .flipV(true)
                        .end()
                        .texture("reflector", VoyagerCore.id("block/reflector"))
                        .texture("particle", VoyagerCore.id("block/reflector"));

                prov.getVariantBuilder(ctx.getEntry()).forAllStates(state -> {
                    Direction dir = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
                    return ConfiguredModel.builder()
                            .modelFile(model)
                            .rotationY(dir.getAxis().isVertical() ? 0 : ((int) dir.toYRot() % 360))
                            .build();
                });
            })
            .item(BlockItem::new)
            .model((ctx, prov) -> {
                prov.blockItem(ctx.lazy()).transforms()
                        .transform(ItemDisplayContext.GUI)
                        .rotation(VoyagerConstants.ISO_PROJECTION_DEG, 45, 0).translation(0, 2, 0).scale(0.6f).end();
            })
            .build()
            .register();

    public static final BlockEntry<Block> CASING_ENERGETIC = createCasingBlock(
            "energetic_casing", VoyagerCore.id("block/casing/energetic_casing"));

    public static final BlockEntry<Block> CASING_AQUATIC = createCasingBlock(
            "aquatic_casing", VoyagerCore.id("block/casing/aquatic_casing"));

    public static final BlockEntry<Block> CASING_WOODLAND = createCasingBlock(
            "woodland_casing", VoyagerCore.id("block/casing/woodland_casing"));

    public static final BlockEntry<Block> CASING_SUPER_FLUID_HEATING = createCasingBlock(
            "super_fluid_heating_casing", VoyagerCore.id("block/casing/super_fluid_heating_casing"));

    public static final BlockEntry<Block> CASING_HIGH_PRESSURE = createCasingBlock(
            "high_pressure_casing", VoyagerCore.id("block/casing/high_pressure_casing"));

    public static final BlockEntry<Block> TITANITE_PIPE_CASING = fastCreatePipeCasingBlock("titanite");
    // super_fluid_heating_casing

    public static final BlockEntry<Block> ALUMINIUM_PIPE_CASING = fastCreatePipeCasingBlock("aluminium");
    public static final BlockEntry<Block> ALUMINIUM_GEARBOX_CASING = fastCreateGearboxBlock("aluminium");
    /// 0: Casing, 1: Gearbox, 2: Pipe Casing
    public static final BlockEntry<Block>[] STRUCTURE_ARRAY_RHODIUM_PLATED_PALLADIUM = fastBulkBlock(
            "rhodium_plated_palladium");

    /// 0: Casing, 1: Gearbox, 2: Pipe Casing
    public static final BlockEntry<Block>[] STRUCTURE_ARRAY_NAQUADAH_ALLOY = fastBulkBlock("naquadah_alloy");

    /// 0: Casing, 1: Gearbox, 2: Pipe Casing
    public static final BlockEntry<Block>[] STRUCTURE_ARRAY_DARMSTADTIUM = fastBulkBlock("darmstadtium");

    /// 0: Casing, 1: Gearbox, 2: Pipe Casing
    public static final BlockEntry<Block>[] STRUCTURE_ARRAY_NEUTRONIUM = fastBulkBlock("neutronium");

    // chemical_resistant_glass
    public static final BlockEntry<GlassBlock> CHEMICAL_RESISTANT_GLASS = createGlassCasingBlock(
            "chemical_resistant_glass", VoyagerCore.id("block/glass/chemical_resistant_glass"),
            () -> RenderType::translucent);

    private static BlockEntry<GlassBlock> createGlassCasingBlock(String name, ResourceLocation texture,
                                                                 Supplier<Supplier<RenderType>> type) {
        return VOYAGERCORE_REGISTRATE.block(name, GlassBlock::new)
                .initialProperties(() -> Blocks.GLASS)
                .properties(p -> p.isValidSpawn((state, level, pos, ent) -> false))
                .addLayer(type)
                .exBlockstate(GTModels.cubeAllModel(texture))
                .tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .item(BlockItem::new)
                .build()
                .register();
    }

    public static BlockEntry<Block>[] fastBulkBlock(String name) {
        @SuppressWarnings("unchecked") // I have no idea if this is safe or not.
        BlockEntry<Block>[] r = new BlockEntry[3];
        r[0] = fastCreateCasingBlock(name);
        r[1] = fastCreateGearboxBlock(name);
        r[2] = fastCreatePipeCasingBlock(name);
        return r;
    }

    public static BlockEntry<Block> fastCreateCasingBlock(String name) {
        String blockName = "%s_casing".formatted(name);
        // ResourceLocation resourceLocation = VoyagerCore.id("block/casing/industrial_assembly_casing");
        ResourceLocation resourceLocation = VoyagerCore.id("block/casing/solid/casing_%s".formatted(name));
        return createCasingBlock(blockName, resourceLocation);
    }

    public static BlockEntry<Block> fastCreatePipeCasingBlock(String name) {
        String blockName = "%s_pipe_casing".formatted(name);
        // ResourceLocation resourceLocation = VoyagerCore.id("block/casing/industrial_assembly_casing");
        ResourceLocation resourceLocation = VoyagerCore.id("block/casing/pipe/casing_pipe_%s".formatted(name));
        return createCasingBlock(blockName, resourceLocation);
    }

    public static BlockEntry<Block> fastCreateGearboxBlock(String name) {
        String blockName = "%s_gearbox".formatted(name);
        // ResourceLocation resourceLocation = VoyagerCore.id("block/casing/industrial_assembly_casing");
        ResourceLocation resourceLocation = VoyagerCore.id("block/casing/gearbox/casing_gearbox_%s".formatted(name));
        return createCasingBlock(blockName, resourceLocation);
    }

    public static final BlockEntry<Block> COOLING_LAMP = VOYAGERCORE_REGISTRATE.block("cooling_lamp", Block::new)
            .initialProperties(() -> Blocks.SEA_LANTERN)
            .properties(p -> p.isValidSpawn((state, level, pos, ent) -> false)
                    .sound(SoundType.GLASS)
                    .strength(0.3f, 8.0f))
            .addLayer(() -> RenderType::solid)
            .exBlockstate(GTModels.cubeAllModel(VoyagerCore.id("block/cooling_lamp")))
            .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
            .item(BlockItem::new)
            .build()
            .register();

    // Ripped Directly from GTCEu

    public static BlockEntry<Block> createCasingBlock(String name, ResourceLocation texture) {
        return createCasingBlock(name, Block::new, texture, () -> Blocks.IRON_BLOCK,
                () -> RenderType::solid);
    }

    public static BlockEntry<Block> createCasingBlock(String name,
                                                      NonNullFunction<BlockBehaviour.Properties, Block> blockSupplier,
                                                      ResourceLocation texture,
                                                      NonNullSupplier<? extends Block> properties,
                                                      Supplier<Supplier<RenderType>> type) {
        return VOYAGERCORE_REGISTRATE.block(name, blockSupplier)
                .initialProperties(properties)
                .properties(p -> p.isValidSpawn((state, level, pos, ent) -> false))
                .addLayer(type)
                .exBlockstate(GTModels.cubeAllModel(texture))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
    }

    public static void init() {};
}
