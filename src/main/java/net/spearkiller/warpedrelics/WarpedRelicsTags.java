package net.spearkiller.warpedrelics;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class WarpedRelicsTags {
    public static class Blocks{

        public static final TagKey<Block> PORTSTONES = tag("portstones"); //Includes ALL portstones
        public static final TagKey<Block> ACTIVE_PORTSTONES = tag("active_portstones"); //Only includes portstones that players can warp to

        private static final TagKey<Block> neoTag(String name){
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
        }
        private static final TagKey<Block> tag(String name){
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(WarpedRelics.MODID, name));
        }
    }
    public static class Items{

        //Used for loot bags
        public static final TagKey<Item> LOOT_COMMON = tag("relics_common");
        public static final TagKey<Item> LOOT_RARE = tag("relics_rare");
        public static final TagKey<Item> LOOT_EPIC = tag("relics_epic");

        //Used for relic recycling
        public static final TagKey<Item> RELIC_SCRAP_LOW = tag("relic_scrap_low");
        public static final TagKey<Item> RELIC_SCRAP_MED = tag("relic_scrap_med");
        public static final TagKey<Item> RELIC_SCRAP_HIGH = tag("relic_scrap_high");

        //Contains all three types of arcane dust. Don't use for crafting.
        public static final TagKey<Item> DUST_ARCANE = tag("dust_arcane");

        private static final TagKey<Item> neoTag(String name){
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
        }
        private static final TagKey<Item> tag(String name){
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(WarpedRelics.MODID, name));
        }
    }
}
