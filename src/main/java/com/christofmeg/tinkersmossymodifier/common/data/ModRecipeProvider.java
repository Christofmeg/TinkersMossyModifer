package com.christofmeg.tinkersmossymodifier.common.data;

import com.christofmeg.tinkersmossymodifier.TinkersMossyModifier;
import com.christofmeg.tinkersmossymodifier.common.ModRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;
import slimeknights.mantle.recipe.data.IRecipeHelper;
import slimeknights.tconstruct.common.TinkerTags;
import slimeknights.tconstruct.library.json.predicate.modifier.ModifierPredicate;
import slimeknights.tconstruct.library.json.predicate.modifier.SlotTypeModifierPredicate;
import slimeknights.tconstruct.library.recipe.modifiers.adding.ModifierRecipeBuilder;
import slimeknights.tconstruct.library.tools.SlotType;
import slimeknights.tconstruct.tools.recipe.EnchantmentConvertingRecipeBuilder;
import slimeknights.tconstruct.world.TinkerWorld;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder, IRecipeHelper {

    public ModRecipeProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(packOutput, completableFuture);
    }

    @Override
    public void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        String upgradeSalvage = "tools/modifiers/salvage/upgrade/";
        String upgradeFolder = "tools/modifiers/upgrade/";

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModRegistries.BALL_OF_MOSS.get())
                .define('m', Tags.Items.COBBLESTONES_MOSSY)
                .pattern("mmm")
                .pattern("mmm")
                .pattern("mmm").unlockedBy("has_moss", has(Tags.Items.COBBLESTONES_MOSSY))
                .save(recipeOutput, TinkersMossyModifier.rl("ball_of_moss"));

        ModifierRecipeBuilder.modifier(ModRegistries.AUTO_REPAIR_MODIFIER)
                .setTools(TinkerTags.Items.DURABILITY)
                .addInput(ModRegistries.BALL_OF_MOSS.get())
                .setSlots(SlotType.UPGRADE, 1)
                .setMaxLevel(3)
                .saveSalvage(recipeOutput, prefix(ModRegistries.AUTO_REPAIR_MODIFIER, upgradeSalvage))
                .save(recipeOutput, prefix(ModRegistries.AUTO_REPAIR_MODIFIER, upgradeFolder));

        for (boolean matchBook : new boolean[]{false, true}) {
            String suffix = matchBook ? "_book" : "_tool";

            EnchantmentConvertingRecipeBuilder.converting("upgrades", matchBook)
                    .addInput(TinkerWorld.ichorGeode.asItem())
                    .addInput(Tags.Items.GEMS_DIAMOND)
                    .modifierPredicate(ModifierPredicate.and(
                            new SlotTypeModifierPredicate(SlotType.UPGRADE),
                            ModifierPredicate.tag(TinkerTags.Modifiers.EXTRACT_UPGRADE_BLACKLIST).inverted()
                    ))
                    .save(recipeOutput, TinkersMossyModifier.rl(
                            "worktable/enchantment_converting/auto_repair" + suffix
                    ));
        }
    }

    @Override
    public @NotNull String getModId() {
        return TinkersMossyModifier.MOD_ID;
    }
}
