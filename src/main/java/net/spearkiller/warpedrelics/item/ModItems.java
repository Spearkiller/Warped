package net.spearkiller.warpedrelics.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.WarpedRelicsTags;
import net.spearkiller.warpedrelics.block.ModBlocks;

import java.util.List;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WarpedRelics.MODID);
    public static final DeferredItem<Item> TARNISHED_MIRROR = ITEMS.register(
            "tarnished_mirror",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ItemMagicMirror> MAGIC_MIRROR = ITEMS.register(
            "magic_mirror",
            () -> new ItemMagicMirror(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), false));

    public static final DeferredItem<ItemCelestialMirror> CELESTIAL_MIRROR = ITEMS.register(
            "celestial_mirror",
            () -> new ItemCelestialMirror(new Item.Properties().stacksTo(1).rarity(Rarity.RARE),  true));

    public static final DeferredItem<ItemAbyssalMirror> ABYSSAL_MIRROR = ITEMS.register(
            "abyssal_mirror",
            () -> new ItemAbyssalMirror(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC),  true));



    public static final DeferredItem<Item> POTION_RECALL_LESSER = ITEMS.register(
            "potion_recall_lesser",
            () -> new ItemPotionRecall(false));
    public static final DeferredItem<Item> POTION_RECALL_GREATER = ITEMS.register(
            "potion_recall_greater",
            () -> new ItemPotionRecall(true));
    public static final DeferredItem<Item> POTION_REUNION_LESSER = ITEMS.register(
            "potion_reunion_lesser",
            () -> new ItemPotionReunion(false));
    public static final DeferredItem<Item> POTION_REUNION_GREATER = ITEMS.register(
            "potion_reunion_greater",
            () -> new ItemPotionReunion(true));

    //Not adding these for now, because they're so inefficient and I don't know how to make them better.
    /*public static final RegistryObject<Item> POTION_DISCORD_LESSER = ITEMS.register(
            "potion_discord_lesser",
            () -> new ItemPotionDiscord(500,false));
    public static final RegistryObject<Item> POTION_DISCORD_GREATER = ITEMS.register(
            "potion_discord_greater",
            () -> new ItemPotionDiscord(1000,true));*/

    //Breeze Boots - Cause a Wind Charge shockwave when the player lands
    //Breeze in a Jar - Allows the user to double jump
    //Tarnished Horseshoe - Reduces incoming fall damage by some amount
    //Golden Horseshoe - Prevents fall damage

    //Tempest Treads - All of the above effects

    //Portkeys
    //Can be used with a Portstone to create three extra warp points (maybe four, if I add one for the deep dark?

    //Extendo-Grip - Increased interaction and placement range

    //Witches Purse - Increases the duration of positive potion effects when applied by 1.5x

    //Dreamcatcher - Sets the player's insomnia to 0. (Maybe gives a small boost to stats after sleeping?

    //Blaze Rods - reduces burn time by 200%

    //Extra Slot - Adds an extra curio slot

    //Shiny Ring - Pacifies nearby piglins.

    //Witches Hat - Amplifies all drunk potions by 1 level

    //Lunchbox - Food items heal a little more

    //Spider Legs - Allow the user to climb walls, like a spider

    //Body Armor - Reduced damage from Arrows and Explosions

    //Warp Drive (WILL NEED A RENAME) - Reduces damage taken from Ender Pearls. Allows the player to fire ender pearls at will, at the cost of XP.

    //Antivenom - Makes the player immune to the last negative potion they just drank.

    //Miracle Medicine - 10% chance to cancel an oncoming debug

    //Thumb Ring - Reduces the drawspeed of bows/crossbows

    //Blacksmith's Apron - Reduced costs when using an anvil.

    //Unstable Boots - Explode when taking fall damage

    //Warp Crystal - Crouch + Right Click to save a location. Hold right click to teleport there. Ignores Warp Sickness, but inflicts major warp sickness

    //??? - Halves the duration of Warp Sickness.

    public static final DeferredItem<Item> WITHERED_TOTEM = ITEMS.register(
            "withered_totem",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final DeferredItem<Item> TOTEM_OF_ASCENSION = ITEMS.register(
            "totem_of_ascension",
            () -> new ItemTotemOfAscension(new Item.Properties().rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemTarnishedHorseshoe> TARNISHED_HORSESHOE = ITEMS.register(
            "tarnished_horseshoe",
            () -> new ItemTarnishedHorseshoe(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ItemGoldenHorseshoe> GOLDEN_HORSESHOE = ITEMS.register(
            "golden_horseshoe",
            () -> new ItemGoldenHorseshoe(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static final DeferredItem<ItemWitchesHat> WITCHES_HAT = ITEMS.register(
            "witches_hat",
            () -> new ItemWitchesHat(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemWitchesPurse> WITCHES_PURSE = ITEMS.register(
            "witches_purse",
            () -> new ItemWitchesPurse(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemBreezeBoots> BREEZE_BOOTS = ITEMS.register(
            "breeze_boots",
            () -> new ItemBreezeBoots(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ItemBreezeBoots> GOLDEN_BREEZE_BOOTS = ITEMS.register(
            "golden_breeze_boots",
            () -> new ItemBreezeBoots(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> TARNISHED_KEY = ITEMS.register("tarnished_key",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<ItemPortkey> PORTKEY_OVERWORLD = ITEMS.register("portkey_overworld",
            () -> new ItemPortkey("warpedrelics_portkey_overworld", ModBlocks.PORTSTONE_OVERWORLD.get(), 0x69CF37));
    public static final DeferredItem<ItemPortkey> PORTKEY_DEEP_DARK = ITEMS.register("portkey_deep_dark",
            () -> new ItemPortkey("warpedrelics_portkey_deep_dark", ModBlocks.PORTSTONE_DEEP_DARK.get(), 0x00BCB9));
    public static final DeferredItem<ItemPortkey> PORTKEY_NETHER = ITEMS.register("portkey_nether",
            () -> new ItemPortkey("warpedrelics_portkey_nether", ModBlocks.PORTSTONE_NETHER.get(), 0xD81C33));
    public static final DeferredItem<ItemPortkey> PORTKEY_END = ITEMS.register("portkey_end",
            () -> new ItemPortkey("warpedrelics_portkey_end", ModBlocks.PORTSTONE_END.get(), 0xD565F7));

    public static final DeferredItem<ItemWarpShard> WARP_SHARD = ITEMS.register("warp_shard", () -> new ItemWarpShard());

    public static final DeferredItem<ItemGoldRing> GOLDEN_RING = ITEMS.register("golden_ring", () -> new ItemGoldRing(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<ItemSpareSlot> SPARE_SLOT = ITEMS.register("spare_slot", () -> new ItemSpareSlot(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<ItemLootBag> LOOT_BAG_COMMON = ITEMS.register(
            "loot_bag_common",
            () -> new ItemLootBag(Rarity.UNCOMMON, WarpedRelicsTags.Items.LOOT_COMMON, Items.COPPER_INGOT));
    public static final DeferredItem<ItemLootBag> LOOT_BAG_RARE = ITEMS.register(
            "loot_bag_rare",
            () -> new ItemLootBag(Rarity.RARE, WarpedRelicsTags.Items.LOOT_RARE, Items.IRON_INGOT));
    public static final DeferredItem<ItemLootBag> LOOT_BAG_EPIC = ITEMS.register(
            "loot_bag_epic",
            () -> new ItemLootBag(Rarity.EPIC, WarpedRelicsTags.Items.LOOT_EPIC, Items.GOLD_INGOT));

    public static final DeferredItem<Item> DUST_ARCANE = ITEMS.register(
            "dust_arcane",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> DUST_ARCANE_SMALL = ITEMS.register(
            "dust_arcane_small",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> DUST_ARCANE_TINY = ITEMS.register(
            "dust_arcane_tiny",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> ARCANE_UPGRADE_SMITHING_TEMPLATE = ITEMS.register(
            "arcane_upgrade_smithing_template",
            () -> new SmithingTemplateItem(
                    Component.translatable("tooltip.warpedrelics.arcane_upgrade_applies_to").withStyle(ChatFormatting.BLUE),
                    Component.translatable("tooltip.warpedrelics.arcane_upgrade_ingredients").withStyle(ChatFormatting.BLUE),
                    Component.translatable("tooltip.warpedrelics.arcane_upgrade_description").withStyle(ChatFormatting.GRAY),
                    Component.translatable("tooltip.warpedrelics.arcane_upgrade_base_slot_description"),
                    Component.translatable("tooltip.warpedrelics.arcane_upgrade_additions_slot_description"),
                    List.of(),
                    List.of()

            ));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
