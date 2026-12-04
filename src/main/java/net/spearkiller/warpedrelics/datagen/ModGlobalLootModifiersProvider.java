package net.spearkiller.warpedrelics.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.events.ModBrewingRecipes;
import net.spearkiller.warpedrelics.item.ModItems;
import net.spearkiller.warpedrelics.loot.AddItemModifier;
import net.spearkiller.warpedrelics.loot.AddSusItemModifier;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {

    public ModGlobalLootModifiersProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, WarpedRelics.MODID);
    }

    @Override
    protected void start() {
        this.add("withered_totem_from_wither_skeletons",
                new AddItemModifier(new LootItemCondition[]{
                    new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("entities/wither_skeleton")).build(),
                LootItemRandomChanceCondition.randomChance(0.01f).build()
        }, ModItems.WITHERED_TOTEM.toStack()));

        this.add("witches_hat_from_witch",
                new AddItemModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("entities/witch")).build(),
                        LootItemRandomChanceCondition.randomChance(0.01f).build()
                }, ModItems.WITCHES_HAT.toStack()));
        this.add("witches_purse_from_witch",
                new AddItemModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("entities/witch")).build(),
                        LootItemRandomChanceCondition.randomChance(0.01f).build()
                }, ModItems.WITCHES_PURSE.toStack()));


        this.add("withered_totem_from_nether_fortresses", new AddItemModifier(
                new LootItemCondition[]{
                    new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/nether_bridge")).build(),
                LootItemRandomChanceCondition.randomChance(0.1f).build()
        }, ModItems.WITHERED_TOTEM.toStack()));

        String[] recallLocations = {
                "abandoned_mineshaft",
                "simple_dungeon",
                "stronghold_corridor",
                "stronghold_crossing"
        };

        for (String l: recallLocations){
            this.add("recall_potion_from_" + l,
                    new AddItemModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/"+l)).build(),
                    LootItemRandomChanceCondition.randomChance(0.4f).build()

            }, ModItems.POTION_RECALL_LESSER.toStack()));
        }

        this.add("golden_ring_from_bastion_treasure", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/bastion_treasure")).build(),
                        LootItemRandomChanceCondition.randomChance(0.4f).build()
                }, ModItems.GOLDEN_RING.toStack()));

        this.add("golden_ring_from_bastion_other", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/bastion_other")).build(),
                        LootItemRandomChanceCondition.randomChance(0.4f).build()
                }, ModItems.GOLDEN_RING.toStack()));

        this.add("breeze_boots_from_trial_chamber", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/trial_chambers/reward")).build(),
                        LootItemRandomChanceCondition.randomChance(0.4f).build()
                }, ModItems.BREEZE_BOOTS.toStack()));

        this.add("witches_hat_from_woodland_mansion", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/woodland_mansion")).build(),
                        LootItemRandomChanceCondition.randomChance(0.4f).build()
                }, ModItems.WITCHES_HAT.toStack()));

        this.add("witches_purse_from_woodland_mansion", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/woodland_mansion")).build(),
                        LootItemRandomChanceCondition.randomChance(0.4f).build()
                }, ModItems.WITCHES_PURSE.toStack()));

        this.add("greater_recall_potion_from_end_city", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/end_city_treasure")).build(),
                        LootItemRandomChanceCondition.randomChance(0.5f).build()
                }, ModItems.POTION_RECALL_GREATER.toStack()));

        this.add("ascension_potion_from_end_city", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/end_city_treasure")).build(),
                        LootItemRandomChanceCondition.randomChance(0.35f).build()
                }, PotionContents.createItemStack(Items.POTION, ModBrewingRecipes.ASCENSION)));

        this.add("arcane_upgrade_from_end_city", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/end_city_treasure")).build(),
                        LootItemRandomChanceCondition.randomChance(0.3f).build()
                }, ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.toStack()));

        this.add("arcane_upgrade_from_stronghold", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/stronghold_corridor")).build(),
                        LootItemRandomChanceCondition.randomChance(0.3f).build()
                }, ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.toStack()));

        this.add("arcane_upgrade_from_deep_dark", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/ancient_city")).build(),
                        LootItemRandomChanceCondition.randomChance(0.3f).build()
                }, ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.toStack()));

        this.add("tarnished_mirror_from_trail_ruins", new AddSusItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("archaeology/trail_ruins_rare")).build()
        }, ModItems.TARNISHED_MIRROR.get()));

        this.add("tarnished_mirror_from_ocean_ruin", new AddSusItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("archaeology/ocean_ruin_cold")).build()
        }, ModItems.TARNISHED_MIRROR.get()));

        this.add("tarnished_key_from_trail_ruins", new AddSusItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("archaeology/trail_ruins_rare")).build()
        }, ModItems.TARNISHED_KEY.get()));

        this.add("tarnished_horseshoe_from_trail_ruins", new AddSusItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("archaeology/trail_ruins_rare")).build()
        }, ModItems.TARNISHED_HORSESHOE.get()));

        this.add("tarnished_horseshoe_from_desert_pyramid", new AddSusItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("archaeology/desert_pyramid")).build()
        }, ModItems.TARNISHED_HORSESHOE.get()));

        this.add("tarnished_key_from_shipwreck", new AddItemModifier(
                new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/shipwreck_treasure")).build(),
                        LootItemRandomChanceCondition.randomChance(0.25f).build()
                }, ModItems.TARNISHED_KEY.toStack()));

    }
}
