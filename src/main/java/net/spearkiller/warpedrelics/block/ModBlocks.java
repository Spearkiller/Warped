package net.spearkiller.warpedrelics.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WarpedRelics.MODID);

    public static final DeferredBlock<Block> PORTSTONE_UNATTUNED = registerBlock("portstone_unattuned", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.LODESTONE)));

    public static final DeferredBlock<BlockPortstone> PORTSTONE_OVERWORLD = registerBlock("portstone_overworld", () -> new BlockPortstone(BuiltinDimensionTypes.OVERWORLD, "warpedrelics_portstone_overworld_location", 0x69CF37));
    public static final DeferredBlock<BlockPortstone> PORTSTONE_DEEP_DARK = registerBlock("portstone_deep_dark", () -> new BlockPortstone(BuiltinDimensionTypes.OVERWORLD,"warpedrelics_portstone_deep_dark_location", 0x00BCB9));
    public static final DeferredBlock<BlockPortstone> PORTSTONE_NETHER = registerBlock("portstone_nether", () -> new BlockPortstone(BuiltinDimensionTypes.NETHER,"warpedrelics_portstone_nether_location", 0xFF6556));
    public static final DeferredBlock<BlockPortstone> PORTSTONE_END = registerBlock("portstone_end", () -> new BlockPortstone(BuiltinDimensionTypes.END,"warpedrelics_portstone_end_location", 0xEA93E9));

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
