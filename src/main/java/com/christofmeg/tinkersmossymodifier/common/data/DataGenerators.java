package com.christofmeg.tinkersmossymodifier.common.data;

import com.christofmeg.tinkersmossymodifier.TinkersMossyModifier;
import com.christofmeg.tinkersmossymodifier.client.data.ModItemModelProvider;
import com.christofmeg.tinkersmossymodifier.client.data.ModLanguageProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = TinkersMossyModifier.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput packOutput = gen.getPackOutput();

        gen.addProvider(event.includeServer(), new ModRecipeProvider(packOutput, event.getLookupProvider()));
        gen.addProvider(event.includeServer(), new ModEnchantmentToModifierProvider(packOutput));
        gen.addProvider(event.includeServer(), new ModModifierTagProvider(packOutput, event.getExistingFileHelper()));

        gen.addProvider(event.includeClient(), new ModItemModelProvider(packOutput, event.getExistingFileHelper()));
        gen.addProvider(event.includeClient(), new ModLanguageProvider(packOutput));
    }
}
