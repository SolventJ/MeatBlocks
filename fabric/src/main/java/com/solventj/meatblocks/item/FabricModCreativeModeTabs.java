package com.solventj.meatblocks.item;

import com.solventj.meatblocks.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class FabricModCreativeModeTabs {
    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, ModCreativeModeTabs.MAIN_MOD_TAB_ID),
                ModCreativeModeTabs.createMainModTab());
    }
}
