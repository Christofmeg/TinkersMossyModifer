package com.christofmeg.tinkersmossymodifier.client.data;

import com.christofmeg.tinkersmossymodifier.TinkersMossyModifier;
import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import org.jetbrains.annotations.NotNull;

public class ModItemModelProvider extends ModelProvider {

    public ModItemModelProvider(PackOutput output) {
        super(output, TinkersMossyModifier.MOD_ID);
    }

    @Override
    public @NotNull String getName() {
        return TinkersMossyModifier.MOD_NAME + " - ItemModel";
    }

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModRegistries.BALL_OF_MOSS.get(), ModelTemplates.FLAT_ITEM);
    }

}