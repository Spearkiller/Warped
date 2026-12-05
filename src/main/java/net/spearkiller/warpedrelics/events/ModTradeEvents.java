package net.spearkiller.warpedrelics.events;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.item.ModItems;

import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = WarpedRelics.MODID)
public class ModTradeEvents {

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event){

        if (event.getType() == VillagerProfession.CLERIC) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
            trades.get(5).add(((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 4),
                    new ItemStack(ModItems.POTION_RECALL_LESSER.get()),
                    1, 8, 0.02f
            )));
        }

    }

    @SubscribeEvent
    public static void addCustomWanderingTrades(WandererTradesEvent event){
        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();

        genericTrades.add(((pTrader, pRandom) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 8),
                Optional.of(new ItemCost(ModItems.DUST_ARCANE_TINY.get(), 1)),
                new ItemStack(ModItems.LOOT_BAG_COMMON.get()),
                1, 8, 0.12f
        )));

        genericTrades.add(((pTrader, pRandom) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 14),
                Optional.of(new ItemCost(ModItems.DUST_ARCANE_SMALL.get(), 1)),
                new ItemStack(ModItems.LOOT_BAG_RARE.get()),
                1, 8, 0.12f
        )));

        rareTrades.add(((pTrader, pRandom) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 36),
                Optional.of(new ItemCost(ModItems.DUST_ARCANE.get(), 1)),
                new ItemStack(ModItems.LOOT_BAG_EPIC.get()),
                1, 8, 0.12f
        )));

        rareTrades.add(((pTrader, pRandom) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 4),
                new ItemStack(ModItems.POTION_RECALL_LESSER.get()),
                1, 8, 0.02f
        )));

    }
}
