package com.christofmeg.tinkersmossymodifier;

import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import com.christofmeg.tinkersmossymodifier.common.config.ModConfig;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(TinkersMossyModifier.MOD_ID)
public class TinkersMossyModifier {

    public static final String MOD_ID = "tinkersmossymodifier";
    public static final String MOD_NAME = "Tinkers Mossy Modifer";
    public static ResourceLocation rl(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public TinkersMossyModifier(IEventBus modEventBus, ModContainer modContainer) {
        ModRegistries.init(modEventBus);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, ModConfig.COMMON_CONFIG);
    }

}
