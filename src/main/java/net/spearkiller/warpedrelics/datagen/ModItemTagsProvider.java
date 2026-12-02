package net.spearkiller.warpedrelics.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.WarpedRelicsTags;
import net.spearkiller.warpedrelics.events.ModBrewingRecipes;
import net.spearkiller.warpedrelics.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTagProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTagProvider, WarpedRelics.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(WarpedRelicsTags.Items.DUST_ARCANE)
                .add(ModItems.DUST_ARCANE.get())
                .add(ModItems.DUST_ARCANE_SMALL.get())
                .add(ModItems.DUST_ARCANE_TINY.get());

        tag(WarpedRelicsTags.Items.LOOT_COMMON)
                .add(Items.OMINOUS_BOTTLE)
                .add(Items.WITHER_SKELETON_SKULL)
                .add(Items.NAUTILUS_SHELL)
                .add(ModItems.GOLDEN_RING.get())
                .add(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get())
                .add(ModItems.POTION_RECALL_LESSER.get());

        tag(WarpedRelicsTags.Items.LOOT_RARE)
                .add(Items.DIAMOND)
                .add(Items.EMERALD)
                .add(Items.ECHO_SHARD)
                .add(Items.SHULKER_SHELL)
                .add(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get());

        tag(WarpedRelicsTags.Items.LOOT_EPIC)
                .add(Items.TOTEM_OF_UNDYING)
                .add(Items.HEART_OF_THE_SEA)
                .add(ModItems.SPARE_SLOT.get())
                .add(Items.NETHER_STAR);

        tag(WarpedRelicsTags.Items.RELIC_SCRAP_LOW)
                .add(Items.TOTEM_OF_UNDYING)
                .add(ModItems.WITHERED_TOTEM.get())
                .add(ModItems.TARNISHED_HORSESHOE.get())
                .add(ModItems.TARNISHED_KEY.get())
                .add(ModItems.GOLDEN_RING.get())
                .add(ModItems.TARNISHED_MIRROR.get());

        tag(WarpedRelicsTags.Items.RELIC_SCRAP_MED)
                .add(Items.ELYTRA)
                .add(ModItems.MAGIC_MIRROR.get())
                .add(ModItems.GOLDEN_HORSESHOE.get())
                .add(ModItems.TOTEM_OF_ASCENSION.get())
                .add(ModItems.PORTKEY_OVERWORLD.get())
                .add(ModItems.PORTKEY_NETHER.get())
                .add(ModItems.PORTKEY_DEEP_DARK.get())
                .add(ModItems.PORTKEY_END.get());

        tag(WarpedRelicsTags.Items.RELIC_SCRAP_HIGH)
                .add(ModItems.SPARE_SLOT.get())
                .add(ModItems.CELESTIAL_MIRROR.get())
                .add(ModItems.ABYSSAL_MIRROR.get());
    }
}
