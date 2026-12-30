package com.christofmeg.tinkersmossymodifier.client.data;

import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import com.christofmeg.tinkersmossymodifier.TinkersMossyModifier;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {

    public ModLanguageProvider(PackOutput output) {
        super(output, TinkersMossyModifier.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("modifier.tinkersmossymodifier.auto_repair", "Auto Repair");
        add("modifier.tinkersmossymodifier.auto_repair.description", "Slowly repairs itself");
        add("modifier.tinkersmossymodifier.auto_repair.flavor", "Repairs like the old days.");
        add("itemGroup." + TinkersMossyModifier.MOD_ID + ".items", "Tinkers Mossy Modifier");
        addItem(ModRegistries.BALL_OF_MOSS, "Ball Of Moss");
    }

}