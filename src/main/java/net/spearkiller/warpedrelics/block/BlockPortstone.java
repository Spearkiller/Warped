package net.spearkiller.warpedrelics.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.material.MapColor;

public class BlockPortstone extends Block {

    private final String KEY;
    private final int PARTICLE_COLOUR;
    private final ResourceKey<DimensionType> NATIVE_DIMENSION;

    public BlockPortstone(ResourceKey<DimensionType> nativeDimension, String key, int colour) {
        super(
                Properties.ofFullCopy(Blocks.LODESTONE)
                        .lightLevel(s -> 10)
        );
        this.NATIVE_DIMENSION = nativeDimension;
        this.KEY = key;
        this.PARTICLE_COLOUR = colour;
    }
}
