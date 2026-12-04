package net.spearkiller.warpedrelics.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

import java.util.Optional;

//This class only exists because I want to be able to dynamically modify knockback amounts GRRRRRR
public class DynamicExplosionDamageCalculator extends SimpleExplosionDamageCalculator {

    private float knockbackMult;

    public DynamicExplosionDamageCalculator(boolean explodesBlocks, boolean damagesEntities, Optional<Float> knockbackMultiplier, Optional<HolderSet<Block>> immuneBlocks) {
        super(explodesBlocks, damagesEntities, knockbackMultiplier,immuneBlocks);
        this.knockbackMult = knockbackMultiplier.get();
    }

    public float getKnockbackMult() {
        return knockbackMult;
    }
    public void setKnockbackMult(float mult){
        this.knockbackMult = mult;
    }

    @Override
    public float getKnockbackMultiplier(Entity entity) {
        boolean flag1;
        if (entity instanceof Player player) {
            if (player.getAbilities().flying) {
                flag1 = true;
                return flag1 ? 0.0F : knockbackMult;
            }
        }

        flag1 = false;
        return flag1 ? 0.0F : knockbackMult;
    }
}
