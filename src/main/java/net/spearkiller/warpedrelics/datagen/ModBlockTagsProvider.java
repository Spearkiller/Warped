package net.spearkiller.warpedrelics.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.block.ModBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, WarpedRelics.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.PORTSTONE_UNATTUNED.get())
                .add(ModBlocks.PORTSTONE_OVERWORLD.get())
                .add(ModBlocks.PORTSTONE_DEEP_DARK.get())
                .add(ModBlocks.PORTSTONE_NETHER.get())
                .add(ModBlocks.PORTSTONE_END.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.PORTSTONE_UNATTUNED.get())
                .add(ModBlocks.PORTSTONE_OVERWORLD.get())
                .add(ModBlocks.PORTSTONE_DEEP_DARK.get())
                .add(ModBlocks.PORTSTONE_NETHER.get())
                .add(ModBlocks.PORTSTONE_END.get());
    }
}
