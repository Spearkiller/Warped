package net.spearkiller.warpedrelics.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.spearkiller.warpedrelics.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

//This code is based off of my work from Forestry. And by that I mean it's mostly based off TheDarkColour's work.
public class ModAdvancementProvider extends AdvancementProvider {

    public ModAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper, List<AdvancementGenerator> subProviders) {
        super(output, registries, existingFileHelper, subProviders);
    }

    public static class Advancements implements AdvancementProvider.AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> writer, ExistingFileHelper existingFileHelper) {

            //Mirror, Mirror
            AdvancementHolder tarnishedMirror = Advancement.Builder.advancement()
                    .parent(ResourceLocation.fromNamespaceAndPath("minecraft", "adventure/salvage_sherd"))
                    .display(
                            ModItems.TARNISHED_MIRROR.get(),
                            Component.translatable("advancement.warpedrelics.tarnished_mirror"),
                            Component.translatable("advancement.warpedrelics.tarnished_mirror.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_tarnished_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_MIRROR.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_tarnished_mirror"), existingFileHelper);

            //Upon reflection...
            AdvancementHolder magicMirror = Advancement.Builder.advancement()
                    .parent(tarnishedMirror)
                    .display(
                            ModItems.MAGIC_MIRROR.get(),
                            Component.translatable("advancement.warpedrelics.magic_mirror"),
                            Component.translatable("advancement.warpedrelics.magic_mirror.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_magic_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MAGIC_MIRROR.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_magic_mirror"), existingFileHelper);

            //Seeing stars
            AdvancementHolder celestialMirror = Advancement.Builder.advancement()
                    .parent(magicMirror)
                    .display(
                            ModItems.CELESTIAL_MIRROR.get(),
                            Component.translatable("advancement.warpedrelics.celestial_mirror"),
                            Component.translatable("advancement.warpedrelics.celestial_mirror.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_celestial_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CELESTIAL_MIRROR.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_celestial_mirror"), existingFileHelper);

            //It stares back
            AdvancementHolder abyssalMirror = Advancement.Builder.advancement()
                    .parent(celestialMirror)
                    .display(
                            ModItems.ABYSSAL_MIRROR.get(),
                            Component.translatable("advancement.warpedrelics.abyssal_mirror"),
                            Component.translatable("advancement.warpedrelics.abyssal_mirror.desc"),
                            null,
                            AdvancementType.GOAL,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_abyssal_mirror", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ABYSSAL_MIRROR.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_abyssal_mirror"), existingFileHelper);

            //Withered Totem
            AdvancementHolder witheredTotem = Advancement.Builder.advancement()
                    .parent(ResourceLocation.fromNamespaceAndPath("minecraft", "nether/find_fortress"))
                    .display(
                            ModItems.WITHERED_TOTEM.get(),
                            Component.translatable("advancement.warpedrelics.withered_totem"),
                            Component.translatable("advancement.warpedrelics.withered_totem.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_withered_totem", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WITHERED_TOTEM.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_withered_totem"), existingFileHelper);

            //Totem of Ascension
            AdvancementHolder totemOfAscension = Advancement.Builder.advancement()
                    .parent(witheredTotem)
                    .display(
                            ModItems.TOTEM_OF_ASCENSION.get(),
                            Component.translatable("advancement.warpedrelics.totem_of_ascension"),
                            Component.translatable("advancement.warpedrelics.totem_of_ascension.desc"),
                            null,
                            AdvancementType.GOAL,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_totem_of_ascension", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TOTEM_OF_ASCENSION.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_totem_of_ascension"), existingFileHelper);

            //One Man's Trash
            AdvancementHolder arcaneDust = Advancement.Builder.advancement()
                    .parent(magicMirror)
                    .display(
                            ModItems.DUST_ARCANE.get(),
                            Component.translatable("advancement.warpedrelics.arcane_dust"),
                            Component.translatable("advancement.warpedrelics.arcane_dust.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_arcane_dust", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ModItems.DUST_ARCANE.get(), ModItems.DUST_ARCANE_SMALL.get(), ModItems.DUST_ARCANE_TINY.get())) //TODO: use tags?
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_arcane_dust"), existingFileHelper);

            //???
            AdvancementHolder arcaneUpgrade = Advancement.Builder.advancement()
                    .parent(arcaneDust)
                    .display(
                            ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get(),
                            Component.translatable("advancement.warpedrelics.arcane_upgrade"),
                            Component.translatable("advancement.warpedrelics.arcane_upgrade.desc"),
                            null,
                            AdvancementType.GOAL,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_arcane_upgrade", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_arcane_upgrade"), existingFileHelper);

            //A Boat's a Boat...
            AdvancementHolder lootBag = Advancement.Builder.advancement()
                    .parent(arcaneDust)
                    .display(
                            ModItems.LOOT_BAG_COMMON.get(),
                            Component.translatable("advancement.warpedrelics.loot_bag"),
                            Component.translatable("advancement.warpedrelics.loot_bag.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_loot_bag", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ModItems.LOOT_BAG_COMMON.get(), ModItems.LOOT_BAG_RARE.get(), ModItems.LOOT_BAG_EPIC.get())) //TODO: use tags?
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_loot_bag"), existingFileHelper);

            //Try Not To Think About It
            AdvancementHolder spareSlot = Advancement.Builder.advancement()
                    .parent(lootBag)
                    .display(
                            ModItems.SPARE_SLOT.get(),
                            Component.translatable("advancement.warpedrelics.spare_slot"),
                            Component.translatable("advancement.warpedrelics.spare_slot.desc"),
                            null,
                            AdvancementType.GOAL,
                            true, true, true
                    )
                    .addCriterion("warpedrelics:has_spare_Slot", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SPARE_SLOT.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_spare_slot"), existingFileHelper);

            //Key Concepts
            AdvancementHolder tarnishedKey = Advancement.Builder.advancement()
                    .parent(tarnishedMirror)
                    .display(
                            ModItems.TARNISHED_KEY.get(),
                            Component.translatable("advancement.warpedrelics.tarnished_key"),
                            Component.translatable("advancement.warpedrelics.tarnished_key.desc"),
                            null,
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_tarnished_key", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TARNISHED_KEY.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_tarnished_key"), existingFileHelper);

            //Any Portkey In A Storm
            AdvancementHolder portkey = Advancement.Builder.advancement()
                    .parent(tarnishedKey)
                    .display(
                            ModItems.PORTKEY_OVERWORLD.get(),
                            Component.translatable("advancement.warpedrelics.portkey"),
                            Component.translatable("advancement.warpedrelics.portkey.desc"),
                            null,
                            AdvancementType.GOAL,
                            true, true, false
                    )
                    .addCriterion("warpedrelics:has_portkey", InventoryChangeTrigger.TriggerInstance.hasItems(
                            ModItems.PORTKEY_OVERWORLD.get(),
                            ModItems.PORTKEY_DEEP_DARK.get(),
                            ModItems.PORTKEY_NETHER.get(),
                            ModItems.PORTKEY_END.get()
                    ))
                    .save(writer, ResourceLocation.fromNamespaceAndPath("warpedrelics", "get_portkey"), existingFileHelper);


            //Homecoming - Use a magic mirror or potion of recall.
            //Far From Home - Use a Potion of Discord
            //No Way Home - try to use a magic mirror or potion of recall with Warp Sickness

            //
            //Advancement usePotionOfRecall;

            //Reunited
            //Advancement usePotionOfReunion;

            //Guess who's back?
            //Advancement usePotionOfReturn;
        }
    }
}
