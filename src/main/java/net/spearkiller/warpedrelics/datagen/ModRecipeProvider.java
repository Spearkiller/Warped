package net.spearkiller.warpedrelics.datagen;

import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.spearkiller.warpedrelics.WarpedRelicsTags;
import net.spearkiller.warpedrelics.block.ModBlocks;
import net.spearkiller.warpedrelics.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.DUST_ARCANE)
                .requires(ModItems.DUST_ARCANE_SMALL)
                .requires(ModItems.DUST_ARCANE_SMALL)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput, "combine_arcane_dust_small");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.DUST_ARCANE_SMALL)
                .requires(ModItems.DUST_ARCANE_TINY)
                .requires(ModItems.DUST_ARCANE_TINY)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput, "combine_arcane_dust_tiny");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModBlocks.PORTSTONE_UNATTUNED)
                .pattern("#@#")
                .pattern("OXO")
                .pattern("OXO")
                .define('#', Blocks.CHISELED_STONE_BRICKS)
                .define('@', Blocks.LODESTONE)
                .define('O', Blocks.SMOOTH_STONE)
                .define('X', Blocks.CRYING_OBSIDIAN)
                .unlockedBy("has_tarnished_key", has(ModItems.TARNISHED_KEY))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WARP_SHARD)
                .pattern("O")
                .pattern("I")
                .pattern("O")
                .define('I', Items.ECHO_SHARD)
                .define('O', Items.ENDER_PEARL)
                .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.LOOT_BAG_COMMON)
                .pattern("~X~")
                .pattern("OXO")
                .pattern("OOO")
                .define('~', Items.STRING)
                .define('O', Items.LEATHER)
                .define('X', ModItems.DUST_ARCANE_TINY)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.LOOT_BAG_RARE)
                .pattern("~X~")
                .pattern("OXO")
                .pattern("OOO")
                .define('~', Items.STRING)
                .define('O', Items.LEATHER)
                .define('X', ModItems.DUST_ARCANE_SMALL)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.LOOT_BAG_EPIC)
                .pattern("~X~")
                .pattern("OXO")
                .pattern("OOO")
                .define('~', Items.STRING)
                .define('O', Items.LEATHER)
                .define('X', ModItems.DUST_ARCANE)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE, 2)
                .pattern("O#O")
                .pattern("OXO")
                .pattern("OOO")
                .define('#', ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE)
                .define('O', Items.IRON_INGOT)
                .define('X', ModItems.DUST_ARCANE_SMALL)
                .unlockedBy("has_arcane_upgrade", has(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE))
                .save(recipeOutput);

        SimpleCookingRecipeBuilder.smelting(
                Ingredient.of(WarpedRelicsTags.Items.RELIC_SCRAP_LOW),
                RecipeCategory.MISC,
                ModItems.DUST_ARCANE_TINY,
                0.1f,
                200)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput, "relic_recycling_low");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(WarpedRelicsTags.Items.RELIC_SCRAP_MED),
                        RecipeCategory.MISC,
                        ModItems.DUST_ARCANE_SMALL,
                        0.1f,
                        200)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput, "relic_recycling_med");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(WarpedRelicsTags.Items.RELIC_SCRAP_HIGH),
                        RecipeCategory.MISC,
                        ModItems.DUST_ARCANE,
                        0.1f,
                        200)
                .unlockedBy("has_arcane_dust", has(WarpedRelicsTags.Items.DUST_ARCANE))
                .save(recipeOutput, "relic_recycling_high");

        //Recipe for Magic Mirror
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_MIRROR.get()),
                        Ingredient.of(Items.GHAST_TEAR),
                        RecipeCategory.TOOLS,
                        ModItems.MAGIC_MIRROR.get())
                .unlocks("has_tarnished_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_MIRROR.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "magic_mirror_smithing"));

        //Recipe for Celestial Mirror
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.MAGIC_MIRROR.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.TOOLS,
                        ModItems.CELESTIAL_MIRROR.get())
                .unlocks("has_magic_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MAGIC_MIRROR.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "celestial_mirror_smithing"));

        //Recipe for Abyssal Mirror
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.CELESTIAL_MIRROR.get()),
                        Ingredient.of(Items.ECHO_SHARD),
                        RecipeCategory.TOOLS,
                        ModItems.ABYSSAL_MIRROR.get())
                .unlocks("has_celestial_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CELESTIAL_MIRROR.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "abyssal_mirror_smithing"));

        //Recipe for Totem of Ascension
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                Ingredient.of(ModItems.WITHERED_TOTEM.get()),
                Ingredient.of(Items.NETHERITE_INGOT),
                RecipeCategory.TOOLS,
                ModItems.TOTEM_OF_ASCENSION.get())
                .unlocks("has_withered_totem", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WITHERED_TOTEM.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "totem_of_ascension_smithing"));

        //Recipe for Golden Horseshoe
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_HORSESHOE.get()),
                        Ingredient.of(Items.GOLD_INGOT),
                        RecipeCategory.TOOLS,
                        ModItems.GOLDEN_HORSESHOE.get())
                .unlocks("has_tarnished_horseshoe", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_HORSESHOE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "golden_horseshoe_smithing"));

        //Recipe for Golden Breeze Boots
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.BREEZE_BOOTS.get()),
                        Ingredient.of(ModItems.GOLDEN_HORSESHOE.get()),
                        RecipeCategory.TOOLS,
                        ModItems.GOLDEN_BREEZE_BOOTS.get())
                .unlocks("has_arcane_upgrade", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "golden_breeze_boots_smithing"));

        //Recipe for Portkeys
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_KEY.get()),
                        Ingredient.of(Items.EMERALD_ORE),
                        RecipeCategory.TOOLS,
                        ModItems.PORTKEY_OVERWORLD.get())
                .unlocks("has_tarnished_key", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_KEY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "portkey_overworld_smithing"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_KEY.get()),
                        Ingredient.of(Items.SCULK_CATALYST),
                        RecipeCategory.TOOLS,
                        ModItems.PORTKEY_DEEP_DARK.get())
                .unlocks("has_tarnished_key", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_KEY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "portkey_deep_dark_smithing"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_KEY.get()),
                        Ingredient.of(Items.GILDED_BLACKSTONE),
                        RecipeCategory.TOOLS,
                        ModItems.PORTKEY_NETHER.get())
                .unlocks("has_tarnished_key", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_KEY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "portkey_nether_smithing"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.TARNISHED_KEY.get()),
                        Ingredient.of(Items.DRAGON_HEAD),
                        RecipeCategory.TOOLS,
                        ModItems.PORTKEY_END.get())
                .unlocks("has_tarnished_key", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_KEY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("warpedrelics", "portkey_end_smithing"));
    }
}
