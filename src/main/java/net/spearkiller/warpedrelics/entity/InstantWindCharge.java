package net.spearkiller.warpedrelics.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.windcharge.WindCharge;
import net.minecraft.world.level.Level;

//Used for the breeze boots just to make them explode instantly.
//I ain't having none of that 'spawn a falling projectile' nonsense
public class InstantWindCharge extends WindCharge {

    public final Player SPAWNER;
    public final float KNOCKBACK_AMOUNT;

    public InstantWindCharge(Player spawner, Level level) {
        super(spawner, level, spawner.getX(), spawner.getY(), spawner.getZ());
        this.SPAWNER = spawner;
        this.KNOCKBACK_AMOUNT = 1;
    }

    public void burst(){
        if (this.level().isClientSide()) return;
        this.explode(this.position());
        this.discard();
    }
}