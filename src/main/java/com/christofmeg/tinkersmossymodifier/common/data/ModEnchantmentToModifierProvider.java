package com.christofmeg.tinkersmossymodifier.common.data;

import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.NotNull;
import slimeknights.tconstruct.tools.data.EnchantmentToModifierProvider;

public class ModEnchantmentToModifierProvider extends EnchantmentToModifierProvider {

    public ModEnchantmentToModifierProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void addEnchantmentMappings() {
        add(Enchantments.MENDING, ModRegistries.AUTO_REPAIR_MODIFIER.getId());
    }

    @Override
    public @NotNull String getName() {
        return "Tinkers Mossy Modifier Enchantment to Modifier Mapping";
    }
}
