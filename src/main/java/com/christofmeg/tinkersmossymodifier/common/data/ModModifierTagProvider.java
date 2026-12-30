package com.christofmeg.tinkersmossymodifier.common.data;

import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import slimeknights.tconstruct.common.TinkerTags;
import slimeknights.tconstruct.common.data.tags.ModifierTagProvider;

public class ModModifierTagProvider extends ModifierTagProvider {

    public ModModifierTagProvider(PackOutput packOutput, ExistingFileHelper existingFileHelper) {
        super(packOutput, existingFileHelper);
    }

    @Override
    protected void addTags() {
        this.tag(TinkerTags.Modifiers.UPGRADES).add(ModRegistries.AUTO_REPAIR_MODIFIER.getId());
    }

    @Override
    public @NotNull String getName() {
        return "Tinkers Mossy Modifer - Modifier Tag Provider";
    }
}
