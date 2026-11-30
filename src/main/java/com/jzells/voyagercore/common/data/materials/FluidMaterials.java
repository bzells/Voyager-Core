package com.jzells.voyagercore.common.data.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;

import com.jzells.voyagercore.VoyagerCore;

import static com.jzells.voyagercore.common.data.VoyagerMaterials.*;

public class FluidMaterials {

    public static void register() {
        Pyrotheum = new Material.Builder(VoyagerCore.id("pyrotheum"))
                .color(0xff5900, true)
                .liquid(new FluidBuilder().temperature(2000))
                .buildAndRegister();

        Cryotheum = new Material.Builder(VoyagerCore.id("cryotheum"))
                .color(0x00fffb, true)
                .liquid(new FluidBuilder().temperature(50))
                .buildAndRegister();

        HIGH_STRESS_LUBRICANT = new Material.Builder(VoyagerCore.id("high_stress_lubricant"))
                .color(0x9972a8, true)
                .liquid(new FluidBuilder().temperature(300))
                .buildAndRegister();

        Helperade_BR = new Material.Builder(VoyagerCore.id("helperade_br"))
                .color(0x00ffff, true)
                .liquid(new FluidBuilder().temperature(150))
                .langValue("Helperade (Blue Raspberry)")
                .buildAndRegister();

        Super_Heated_Steam = new Material.Builder(VoyagerCore.id("superheated_steam"))
                .color(0xffadb5, true)
                .liquid(new FluidBuilder().temperature(550))
                .langValue("Superheated Steam")
                .buildAndRegister();

        Super_Critical_Steam = new Material.Builder(VoyagerCore.id("super_critical_steam"))
                .color(0xe0727d, true)
                .liquid(new FluidBuilder().temperature(1100))
                .langValue("Super Critical Steam")
                .buildAndRegister();

        High_Pressure_Super_Critical_Steam = new Material.Builder(VoyagerCore.id("high_pressure_super_critical_steam"))
                .color(0xe0927d, true)
                .liquid(new FluidBuilder().temperature(3600))
                .langValue("High Pressure Super Critical Steam")
                .buildAndRegister();

        Liquid_Heating_Salt = new Material.Builder(VoyagerCore.id("heating_salt"))
                .color(0x9aa6ab, true)
                .liquid(new FluidBuilder().temperature(277))
                .langValue("Liquid Heating Salt")
                .buildAndRegister();

        Liquid_Heating_Salt_Heated = new Material.Builder(VoyagerCore.id("heating_salt_heated"))
                .color(0xad9090, true)
                .liquid(new FluidBuilder().temperature(650))
                .langValue("Liquid Heating Salt (Heated)")
                .buildAndRegister();

        Pyrotheum_Salt = new Material.Builder(VoyagerCore.id("pyrotheum_salt"))
                .color(0xf5b97d, true)
                .liquid(new FluidBuilder().temperature(277))
                .dust()
                .iconSet(MaterialIconSet.BRIGHT)
                .langValue("Pyrotheum Salt")
                .buildAndRegister();

        Liquid_Pyrotheum_Salt_Heated = new Material.Builder(VoyagerCore.id("pyrotheum_salt_heated"))
                .color(0xcf602d, true)
                .liquid(new FluidBuilder().temperature(2000))
                .langValue("Pyrotheum Salt (Heated)")
                .buildAndRegister();

        Liquid_Max_Heating_Salt = new Material.Builder(VoyagerCore.id("max_heating_salt"))
                .color(0x170411, true)
                .liquid(new FluidBuilder().temperature(277))
                .dust()
                .langValue("Naq Salt")
                .buildAndRegister();

        Liquid_Max_Heating_Salt_Heated = new Material.Builder(VoyagerCore.id("max_heating_salt_heated"))
                .color(0x300a24, true)
                .liquid(new FluidBuilder().temperature(8000))
                .langValue("Naq Salt (Heated)")
                .buildAndRegister();
    }
}
