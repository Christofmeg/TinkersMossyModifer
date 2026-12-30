package com.christofmeg.tinkersmossymodifier;

import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import com.christofmeg.tinkersmossymodifier.common.config.ModConfig;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(TinkersMossyModifier.MOD_ID)
public class TinkersMossyModifier {

    public static final String MOD_ID = "tinkersmossymodifier";
    public static final String MOD_NAME = "Tinkers Mossy Modifer";
    public static Identifier rl(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    public TinkersMossyModifier(IEventBus modEventBus, ModContainer modContainer) {
        ModRegistries.init(modEventBus);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.LOCAL, ModConfig.COMMON_CONFIG);
    }

}
