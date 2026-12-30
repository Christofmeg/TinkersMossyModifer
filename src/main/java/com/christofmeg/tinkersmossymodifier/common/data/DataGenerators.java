package com.christofmeg.tinkersmossymodifier.common.data;

import com.christofmeg.tinkersmossymodifier.TinkersMossyModifier;
import com.christofmeg.tinkersmossymodifier.client.data.ModItemModelProvider;
import com.christofmeg.tinkersmossymodifier.client.data.ModLanguageProvider;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = TinkersMossyModifier.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherRegistries(final GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        ResourceManager serverResources = event.getResourceManager(PackType.SERVER_DATA);
        event.createProvider(ModEnchantmentToModifierProvider::new);
        event.createProvider(output -> new ModModifierTagProvider(output, serverResources));
        event.createProvider(ModLanguageProvider::new);
        event.createProvider(ModItemModelProvider::new);
    }

}
