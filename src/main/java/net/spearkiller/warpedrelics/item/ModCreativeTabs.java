package net.spearkiller.warpedrelics.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.block.ModBlocks;
import net.spearkiller.warpedrelics.events.ModBrewingRecipes;

import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WarpedRelics.MODID);

    public static final Supplier<CreativeModeTab> WARPED_ITEMS_TAB = CREATIVE_MODE_TABS.register("warped_items",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MAGIC_MIRROR.get()))
                    .title(Component.translatable("creativetab.warpedrelics_items"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModBlocks.PORTSTONE_UNATTUNED.get());
                        pOutput.accept(ModBlocks.PORTSTONE_OVERWORLD.get());
                        pOutput.accept(ModBlocks.PORTSTONE_DEEP_DARK.get());
                        pOutput.accept(ModBlocks.PORTSTONE_NETHER.get());
                        pOutput.accept(ModBlocks.PORTSTONE_END.get());

                        pOutput.accept(ModItems.TARNISHED_MIRROR.get());
                        pOutput.accept(ModItems.MAGIC_MIRROR.get());
                        pOutput.accept(ModItems.CELESTIAL_MIRROR.get());
                        pOutput.accept(ModItems.ABYSSAL_MIRROR.get());
                        pOutput.accept(ModItems.WITHERED_TOTEM.get());
                        pOutput.accept(ModItems.TOTEM_OF_ASCENSION.get());
                        pOutput.accept(ModItems.TARNISHED_HORSESHOE.get());
                        pOutput.accept(ModItems.GOLDEN_HORSESHOE.get());
                        pOutput.accept(ModItems.GOLDEN_RING.get());
                        pOutput.accept(ModItems.WITCHES_PURSE.get());
                        pOutput.accept(ModItems.WITCHES_HAT.get());
                        pOutput.accept(ModItems.BREEZE_BOOTS.get());
                        pOutput.accept(ModItems.GOLDEN_BREEZE_BOOTS.get());
                        pOutput.accept(ModItems.SPARE_SLOT.get());

                        pOutput.accept(ModItems.TARNISHED_KEY.get());
                        pOutput.accept(ModItems.PORTKEY_OVERWORLD.get());
                        pOutput.accept(ModItems.PORTKEY_DEEP_DARK.get());
                        pOutput.accept(ModItems.PORTKEY_NETHER.get());
                        pOutput.accept(ModItems.PORTKEY_END.get());

                        pOutput.accept(ModItems.WARP_SHARD.get());

                        pOutput.accept(ModItems.ARCANE_UPGRADE_SMITHING_TEMPLATE.get());
                        pOutput.accept(ModItems.DUST_ARCANE.get());
                        pOutput.accept(ModItems.DUST_ARCANE_SMALL.get());
                        pOutput.accept(ModItems.DUST_ARCANE_TINY.get());

                        pOutput.accept(ModItems.LOOT_BAG_COMMON.get());
                        pOutput.accept(ModItems.LOOT_BAG_RARE.get());
                        pOutput.accept(ModItems.LOOT_BAG_EPIC.get());

                        pOutput.accept(ModItems.POTION_RECALL_LESSER.get());
                        pOutput.accept(ModItems.POTION_RECALL_GREATER.get());
                        pOutput.accept(ModItems.POTION_REUNION_LESSER.get());
                        pOutput.accept(ModItems.POTION_REUNION_GREATER.get());
                        //pOutput.accept(ModItems.POTION_DISCORD_LESSER.get());
                        //pOutput.accept(ModItems.POTION_DISCORD_GREATER.get());
                        pOutput.accept(PotionContents.createItemStack(Items.POTION, ModBrewingRecipes.ASCENSION));
                        pOutput.accept(PotionContents.createItemStack(Items.POTION, ModBrewingRecipes.LONG_ASCENSION));

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
