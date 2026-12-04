package net.spearkiller.warpedrelics.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, WarpedRelics.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.TARNISHED_MIRROR.get());
        basicItem(ModItems.MAGIC_MIRROR.get());
        basicItem(ModItems.CELESTIAL_MIRROR.get());
        basicItem(ModItems.ABYSSAL_MIRROR.get());

        basicItem(ModItems.WITHERED_TOTEM.get());
        basicItem(ModItems.TOTEM_OF_ASCENSION.get());
        basicItem(ModItems.TARNISHED_HORSESHOE.get());
        basicItem(ModItems.GOLDEN_HORSESHOE.get());
        basicItem(ModItems.GOLDEN_RING.get());
        basicItem(ModItems.SPARE_SLOT.get());
        basicItem(ModItems.WITCHES_HAT.get());
        basicItem(ModItems.WITCHES_PURSE.get());
        basicItem(ModItems.BREEZE_BOOTS.get());
        basicItem(ModItems.GOLDEN_BREEZE_BOOTS.get());

        basicItem(ModItems.TARNISHED_KEY.get());
        basicItem(ModItems.PORTKEY_OVERWORLD.get());
        basicItem(ModItems.PORTKEY_DEEP_DARK.get());
        basicItem(ModItems.PORTKEY_NETHER.get());
        basicItem(ModItems.PORTKEY_END.get());

        basicItem(ModItems.WARP_SHARD.get());

        basicItem(ModItems.DUST_ARCANE.get());
        basicItem(ModItems.DUST_ARCANE_SMALL.get());
        basicItem(ModItems.DUST_ARCANE_TINY.get());

        basicItem(ModItems.LOOT_BAG_COMMON.get());
        basicItem(ModItems.LOOT_BAG_RARE.get());
        basicItem(ModItems.LOOT_BAG_EPIC.get());

        basicItem(ModItems.POTION_RECALL_GREATER.get());
        basicItem(ModItems.POTION_RECALL_LESSER.get());
        basicItem(ModItems.POTION_REUNION_GREATER.get());
        basicItem(ModItems.POTION_REUNION_LESSER.get());

        basicItem(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get());
    }
}
